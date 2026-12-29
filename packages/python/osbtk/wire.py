"""Binary wire codec and raw pull transport for the osbTK native bridge.

Value tags match ``crates/osb-native/src/wire.rs``:
0 null, 1 false, 2 true, 3 i64, 4 u64, 5 f64, 6 string, 7 bytes,
8 array, 9 map. Frames are ``[kind u8][payload_len u32 LE][payload]``.
"""

from __future__ import annotations

import struct
from dataclasses import dataclass
from typing import Any, Iterator

WIRE_PROTOCOL_VERSION = 1
WIRE_SCHEMA_HASH = "osbtk-wire-v1"

TAG_NULL = 0
TAG_FALSE = 1
TAG_TRUE = 2
TAG_I64 = 3
TAG_U64 = 4
TAG_F64 = 5
TAG_STR = 6
TAG_BYTES = 7
TAG_ARRAY = 8
TAG_MAP = 9

FRAME_RESULT = 0
FRAME_PROGRESS = 1
FRAME_ERROR = 2
FRAME_END = 3


def wire_op_id(name: str) -> int:
    """Stable FNV-1a 32-bit operation id matching ``op_ids.rs``."""
    value = 0x811C9DC5
    for byte in name.encode("utf-8"):
        value ^= byte
        value = (value * 0x01000193) & 0xFFFFFFFF
    return value


def _write_len(out: bytearray, length: int) -> None:
    if length < 0 or length > 0xFFFFFFFF:
        raise ValueError("wire value is too large")
    out.extend(struct.pack("<I", length))


_PACK_LEN = struct.Struct("<I").pack
_PACK_TAG_LEN = struct.Struct("<BI").pack
_PACK_I64 = struct.Struct("<Bq").pack
_PACK_U64 = struct.Struct("<BQ").pack
_PACK_F64 = struct.Struct("<Bd").pack
_I64_MIN = -(1 << 63)
_I64_END = 1 << 63
_U64_END = 1 << 64
_INFINITY = float("inf")
# Encoded `len + utf8` for map keys, which repeat across every record.
_KEY_CACHE: dict[str, bytes] = {}


def _encoded_key(key: str) -> bytes:
    cached = _KEY_CACHE.get(key)
    if cached is None:
        encoded = key.encode("utf-8")
        cached = _PACK_LEN(len(encoded)) + encoded
        if len(_KEY_CACHE) < 4096:
            _KEY_CACHE[key] = cached
    return cached


def _encode_into(value: Any, out: bytearray) -> None:
    kind = type(value)
    # Exact-type fast paths first; subclasses fall through to the checks below.
    if kind is float:
        if value != value or value == _INFINITY or value == -_INFINITY:
            out.append(TAG_NULL)
        else:
            out += _PACK_F64(TAG_F64, value)
        return
    if kind is int:
        if _I64_MIN <= value < _I64_END:
            out += _PACK_I64(TAG_I64, value)
        elif 0 <= value < _U64_END:
            out += _PACK_U64(TAG_U64, value)
        else:
            raise ValueError("integer is outside the wire 64-bit range")
        return
    if kind is dict:
        _encode_map(value, out)
        return
    if kind is list:
        _encode_list(value, out)
        return
    if kind is str:
        encoded = value.encode("utf-8")
        if len(encoded) > 0xFFFFFFFF:
            raise ValueError("wire value is too large")
        out += _PACK_TAG_LEN(TAG_STR, len(encoded))
        out += encoded
        return
    if value is None:
        out.append(TAG_NULL)
        return
    if kind is bool:
        out.append(TAG_TRUE if value else TAG_FALSE)
        return
    _encode_other(value, out)


def _encode_map(value: dict[Any, Any], out: bytearray) -> None:
    out += _PACK_TAG_LEN(TAG_MAP, len(value))
    encode = _encode_into
    encoded_key = _encoded_key
    for key, item in value.items():
        if type(key) is not str and not isinstance(key, str):
            raise TypeError("wire map keys must be strings")
        out += encoded_key(key)
        encode(item, out)


def _encode_list(value: list[Any] | tuple[Any, ...], out: bytearray) -> None:
    out += _PACK_TAG_LEN(TAG_ARRAY, len(value))
    encode = _encode_into
    for item in value:
        encode(item, out)


def _encode_other(value: Any, out: bytearray) -> None:
    if isinstance(value, bool):
        out.append(TAG_TRUE if value else TAG_FALSE)
        return
    if isinstance(value, int):
        _encode_into(int(value), out)
        return
    if isinstance(value, float):
        _encode_into(float(value), out)
        return
    if isinstance(value, str):
        # `str` subclasses (such as string enums) encode their underlying text.
        encoded = str.encode(value, "utf-8")
        out.append(TAG_STR)
        _write_len(out, len(encoded))
        out.extend(encoded)
        return
    if isinstance(value, (bytes, bytearray, memoryview)):
        encoded = bytes(value)
        out.append(TAG_BYTES)
        _write_len(out, len(encoded))
        out.extend(encoded)
        return
    if isinstance(value, (list, tuple)):
        _encode_list(value, out)
        return
    if isinstance(value, dict):
        _encode_map(value, out)
        return
    # Model-like objects (e.g. pydantic models or option dataclasses) encode via to_dict.
    to_dict = getattr(value, "to_dict", None)
    if callable(to_dict):
        _encode_into(to_dict(), out)
        return
    if hasattr(value, "value") and isinstance(getattr(value, "value"), (str, int, float, bool)):
        _encode_into(getattr(value, "value"), out)
        return
    raise TypeError(f"cannot encode value of type {type(value).__name__} on the wire")


def encode_wire_value(value: Any) -> bytes:
    out = bytearray()
    _encode_into(value, out)
    return bytes(out)


_UNPACK_U32 = struct.Struct("<I").unpack_from
_UNPACK_I64 = struct.Struct("<q").unpack_from
_UNPACK_U64 = struct.Struct("<Q").unpack_from
_UNPACK_F64 = struct.Struct("<d").unpack_from
# Decoded map keys, which repeat across every record.
_DECODED_KEYS: dict[bytes, str] = {}


def _read(data: bytes, offset: int) -> tuple[Any, int]:
    """Decodes one value at ``offset``; returns it and the offset after it."""
    tag = data[offset]
    offset += 1
    if tag == TAG_F64:
        return _UNPACK_F64(data, offset)[0], offset + 8
    if tag == TAG_MAP:
        count = _UNPACK_U32(data, offset)[0]
        offset += 4
        result: dict[str, Any] = {}
        keys = _DECODED_KEYS
        for _ in range(count):
            length = _UNPACK_U32(data, offset)[0]
            offset += 4
            end = offset + length
            raw = data[offset:end]
            if len(raw) != length:
                raise ValueError("truncated wire value")
            key = keys.get(raw)
            if key is None:
                key = raw.decode("utf-8")
                if len(keys) < 4096:
                    keys[raw] = key
            result[key], offset = _read(data, end)
        return result, offset
    if tag == TAG_I64:
        return _UNPACK_I64(data, offset)[0], offset + 8
    if tag == TAG_STR:
        length = _UNPACK_U32(data, offset)[0]
        offset += 4
        end = offset + length
        if end > len(data):
            raise ValueError("truncated wire value")
        return data[offset:end].decode("utf-8"), end
    if tag == TAG_ARRAY:
        count = _UNPACK_U32(data, offset)[0]
        offset += 4
        items = []
        append = items.append
        for _ in range(count):
            item, offset = _read(data, offset)
            append(item)
        return items, offset
    if tag == TAG_NULL:
        return None, offset
    if tag == TAG_FALSE:
        return False, offset
    if tag == TAG_TRUE:
        return True, offset
    if tag == TAG_U64:
        return _UNPACK_U64(data, offset)[0], offset + 8
    if tag == TAG_BYTES:
        length = _UNPACK_U32(data, offset)[0]
        offset += 4
        end = offset + length
        if end > len(data):
            raise ValueError("truncated wire value")
        return bytes(data[offset:end]), end
    raise ValueError(f"unknown wire value tag: {tag}")


def decode_wire_value(data: bytes) -> Any:
    try:
        value, offset = _read(data, 0)
    except (IndexError, struct.error) as error:
        raise ValueError("truncated wire value") from error
    if offset != len(data):
        raise ValueError("wire value has trailing bytes")
    return value


def encode_wire_frame(kind: int, value: Any) -> bytes:
    payload = encode_wire_value(value)
    return struct.pack("<BI", kind & 0xFF, len(payload)) + payload


@dataclass
class RawFrame:
    """One decoded operation frame."""

    kind: int
    value: Any


def decode_wire_frames(data: bytes) -> list[RawFrame]:
    frames: list[RawFrame] = []
    offset = 0
    while offset < len(data):
        if offset + 5 > len(data):
            raise ValueError("truncated wire frame header")
        kind, length = struct.unpack_from("<BI", data, offset)
        start = offset + 5
        end = start + length
        if end > len(data):
            raise ValueError("truncated wire frame payload")
        frames.append(RawFrame(kind=kind, value=decode_wire_value(data[start:end])))
        offset = end
    return frames


def _error_message(value: Any) -> str:
    if isinstance(value, dict) and isinstance(value.get("error"), str):
        return value["error"]
    return str(value) if value else "binary bridge operation failed"


class RawGenerator(Iterator[RawFrame]):
    """Pull iterator over a buffered raw binary session."""

    def __init__(self, session: int) -> None:
        self._session: int | None = session
        self._closed = False

    @classmethod
    def open(cls, request: dict[str, Any]) -> "RawGenerator":
        from osbtk import _native

        encoded = encode_wire_value(request)
        response = _native.call_open(encoded)
        for frame in decode_wire_frames(response):
            if frame.kind == FRAME_ERROR:
                raise RuntimeError(_error_message(frame.value))
            if frame.kind == FRAME_RESULT:
                if isinstance(frame.value, dict) and isinstance(frame.value.get("error"), str):
                    raise RuntimeError(frame.value["error"])
                session = frame.value.get("session") if isinstance(frame.value, dict) else None
                if not isinstance(session, int):
                    raise RuntimeError("raw session open returned no session id")
                return cls(session)
        raise RuntimeError("raw session open returned no result frame")

    def __iter__(self) -> "RawGenerator":
        return self

    def __next__(self) -> RawFrame:
        if self._closed or self._session is None:
            raise StopIteration
        from osbtk import _native

        data = _native.call_next(self._session)
        if not data:
            self.close()
            raise StopIteration
        frames = decode_wire_frames(data)
        if not frames:
            self.close()
            raise StopIteration
        frame = frames[0]
        if frame.kind == FRAME_END:
            self.close()
            raise StopIteration
        if frame.kind in (FRAME_RESULT, FRAME_ERROR):
            self.close()
        return frame

    def close(self) -> None:
        if self._closed:
            return
        self._closed = True
        session = self._session
        self._session = None
        if session is not None:
            try:
                from osbtk import _native

                _native.call_close(session)
            except Exception:
                pass

    def __enter__(self) -> "RawGenerator":
        return self

    def __exit__(self, *_: Any) -> None:
        self.close()


# Alias matching the JS runtime naming.
RawSession = RawGenerator


class RawClient:
    """Raw binary bridge client: operations return frame generators/iterators."""

    def __init__(self, base_request: dict[str, Any] | None = None) -> None:
        self.base_request = dict(base_request or {})

    def _merged(self, request: dict[str, Any]) -> dict[str, Any]:
        from osbtk.bridge import filesystem_context

        merged = dict(self.base_request)
        merged.update(request)
        merged.setdefault("filesystem", filesystem_context())
        op = merged.pop("op", None)
        if isinstance(op, str) and op and not op.startswith("call."):
            merged.setdefault("opId", wire_op_id(op))
        elif isinstance(op, str) and op:
            merged["op"] = op
        return merged

    def open(self, request: dict[str, Any]) -> RawGenerator:
        return RawGenerator.open(self._merged(request))

    def call(self, request: dict[str, Any]) -> list[RawFrame]:
        return list(self.open(request))
