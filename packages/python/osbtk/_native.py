"""osb native bindings: a thin `ctypes` facade over the `crates/osb-native`
C ABI ().

The shared library is located from ``OSBTK_NATIVE_LIB``, in a wheel-installed
``osbtk/native/`` directory, or by walking up to the cargo
``target/{debug,release}`` directory. When none of those match, the platform
loader search path is tried so system-installed libraries work as well.
"""

from __future__ import annotations

import ctypes
import json
import os
import platform
import sys
from pathlib import Path
from typing import Any

__all__ = [
    "version",
    "exec",
    "exec_value",
    "exec_binary",
    "call_open",
    "call_next",
    "call_close",
    "exec_blob",
    "parse_osu",
    "parse_osb",
    "fft",
    "Runtime",
]


def _library_names() -> list[str]:
    if sys.platform == "win32":
        return ["osb_native.dll"]
    if sys.platform == "darwin":
        return ["libosb_native.dylib"]
    return ["libosb_native.so"]


def _platform_tag() -> str:
    system = "windows" if sys.platform == "win32" else "macos" if sys.platform == "darwin" else "linux"
    machine = platform.machine().lower()
    machine = {
        "amd64": "x64",
        "x86_64": "x64",
        "x86": "x86",
        "i386": "x86",
        "i686": "x86",
        "arm64": "arm64",
        "aarch64": "arm64",
        "armv7l": "arm",
        "armv8l": "arm",
        "armhf": "arm",
    }.get(machine, machine)
    # `platform.machine()` names the OS's architecture; a 32-bit interpreter on a
    # 64-bit OS needs the 32-bit library of that architecture.
    if ctypes.sizeof(ctypes.c_void_p) == 4:
        machine = {"x64": "x86", "arm64": "arm"}.get(machine, machine)
    return f"{system}-{machine}"


def _candidate_libraries() -> list[Path]:
    override = os.environ.get("OSBTK_NATIVE_LIB")
    if override and Path(override).is_file():
        return [Path(override)]
    names = _library_names()
    package_directory = Path(__file__).resolve().parent
    candidates: list[Path] = []
    for name in names:
        candidates.append(package_directory / "native" / _platform_tag() / name)
        candidates.append(package_directory / "native" / name)
    directory = package_directory
    while True:
        for name in names:
            for profile in ("debug", "release"):
                candidates.append(directory / "target" / profile / name)
        if directory.parent == directory:
            break
        directory = directory.parent
    return candidates


def _load_library() -> ctypes.CDLL:
    for candidate in _candidate_libraries():
        if candidate.is_file():
            return ctypes.CDLL(str(candidate))
    try:
        return ctypes.CDLL(_library_names()[0])
    except OSError as error:
        raise FileNotFoundError(
            "osb_native shared library not found; build with `cargo build -p osb-native`, "
            "install a wheel with bundled native libraries, or set `OSBTK_NATIVE_LIB`"
        ) from error


_lib = _load_library()
_lib.osbtk_version.restype = ctypes.c_void_p
_lib.osbtk_exec.argtypes = [ctypes.c_char_p]
_lib.osbtk_exec.restype = ctypes.c_void_p
_lib.osbtk_exec_blob.argtypes = [
    ctypes.c_char_p,
    ctypes.POINTER(ctypes.c_ubyte),
    ctypes.c_size_t,
    ctypes.POINTER(ctypes.c_void_p),
    ctypes.POINTER(ctypes.c_void_p),
    ctypes.POINTER(ctypes.c_size_t),
]
_lib.osbtk_exec_blob.restype = ctypes.c_int
_lib.osbtk_exec_binary.argtypes = [
    ctypes.c_char_p,
    ctypes.c_size_t,
    ctypes.POINTER(ctypes.c_void_p),
    ctypes.POINTER(ctypes.c_size_t),
]
_lib.osbtk_exec_binary.restype = ctypes.c_int
_lib.osbtk_call_open.argtypes = [
    ctypes.c_char_p,
    ctypes.c_size_t,
    ctypes.POINTER(ctypes.c_void_p),
    ctypes.POINTER(ctypes.c_size_t),
]
_lib.osbtk_call_open.restype = ctypes.c_int
_lib.osbtk_call_next.argtypes = [
    ctypes.c_uint32,
    ctypes.POINTER(ctypes.c_void_p),
    ctypes.POINTER(ctypes.c_size_t),
]
_lib.osbtk_call_next.restype = ctypes.c_int
_lib.osbtk_call_close.argtypes = [
    ctypes.c_uint32,
    ctypes.POINTER(ctypes.c_void_p),
    ctypes.POINTER(ctypes.c_size_t),
]
_lib.osbtk_call_close.restype = ctypes.c_int
_lib.osbtk_bytes_free.argtypes = [ctypes.c_void_p, ctypes.c_size_t]
_lib.osbtk_string_free.argtypes = [ctypes.c_void_p]
_lib.osbtk_runtime_new.argtypes = [ctypes.c_double, ctypes.c_double]
_lib.osbtk_runtime_new.restype = ctypes.c_void_p
_lib.osbtk_runtime_free.argtypes = [ctypes.c_void_p]
_lib.osbtk_runtime_exec.argtypes = [ctypes.c_void_p, ctypes.c_char_p]
_lib.osbtk_runtime_exec.restype = ctypes.c_void_p
_lib.osbtk_runtime_exec_binary.argtypes = [
    ctypes.c_void_p,
    ctypes.c_char_p,
    ctypes.c_size_t,
    ctypes.POINTER(ctypes.c_void_p),
    ctypes.POINTER(ctypes.c_size_t),
]
_lib.osbtk_runtime_exec_binary.restype = ctypes.c_int


def _take(pointer: int) -> str:
    if not pointer:
        return ""
    try:
        return ctypes.cast(pointer, ctypes.c_char_p).value.decode("utf-8")  # type: ignore[union-attr]
    finally:
        _lib.osbtk_string_free(pointer)


def version() -> str:
    """The native runtime version string."""
    return _take(_lib.osbtk_version())


def _with_filesystem(request_json: str) -> str:
    """Attaches the active filesystem context to a JSON bridge request."""
    try:
        request = json.loads(request_json)
    except ValueError:
        return request_json
    if isinstance(request, dict) and "filesystem" not in request:
        from osbtk.bridge import filesystem_context

        request["filesystem"] = filesystem_context()
    return json.dumps(request)


def _take_bytes(pointer: ctypes.c_void_p, length: int) -> bytes:
    if not pointer.value or not length:
        return b""
    try:
        return ctypes.string_at(pointer.value, length)
    finally:
        _lib.osbtk_bytes_free(pointer.value, length)


def _binary_result(function: Any, *args: Any) -> bytes:
    out_data = ctypes.c_void_p()
    out_len = ctypes.c_size_t()
    function(*args, ctypes.byref(out_data), ctypes.byref(out_len))
    return _take_bytes(out_data, out_len.value or 0)


def exec_binary(request: bytes) -> bytes:
    """Runs one binary wire request and returns framed response bytes."""
    return _binary_result(_lib.osbtk_exec_binary, request, len(request))


def call_open(request: bytes) -> bytes:
    """Opens a raw pull session for a binary request."""
    return _binary_result(_lib.osbtk_call_open, request, len(request))


def call_next(session: int) -> bytes:
    """Pulls the next raw frame from a session."""
    return _binary_result(_lib.osbtk_call_next, session)


def call_close(session: int) -> bytes:
    """Releases a raw session."""
    return _binary_result(_lib.osbtk_call_close, session)


def _request_bytes(request: dict[str, Any]) -> bytes:
    """Encodes a request dict, attaching the active filesystem context."""
    from osbtk import wire

    if isinstance(request, dict) and "filesystem" not in request:
        from osbtk.bridge import filesystem_context

        request = {**request, "filesystem": filesystem_context()}
    return wire.encode_wire_value(request)


def _frame_result(response: bytes) -> dict[str, Any]:
    """Returns the result carried by binary response frames."""
    from osbtk import wire

    for frame in wire.decode_wire_frames(response):
        if frame.kind == wire.FRAME_PROGRESS:
            continue
        if frame.kind == wire.FRAME_ERROR:
            message = frame.value.get("error") if isinstance(frame.value, dict) else frame.value
            raise RuntimeError(str(message or "binary bridge operation failed"))
        if frame.kind == wire.FRAME_RESULT:
            value = frame.value
            if isinstance(value, dict):
                return value
            return {"value": value}
    raise RuntimeError("binary bridge operation returned no result frame")


def exec_value(request: dict[str, Any]) -> dict[str, Any]:
    """Runs a request dict over the binary frame transport."""
    return _frame_result(exec_binary(_request_bytes(request)))


def exec(request_json: str) -> dict[str, Any]:
    """Runs a JSON request (``{"op": "..."}``) over the binary transport."""
    try:
        request = json.loads(request_json)
    except ValueError as error:
        return {"error": f"invalid JSON request: {error}"}
    if not isinstance(request, dict):
        return {"error": "bridge request must be a JSON object"}
    return exec_value(request)


def exec_blob(request_json: str, input_bytes: bytes) -> tuple[dict[str, Any], bytes]:
    """Runs a byte-carrying IO request and returns metadata and raw output bytes."""
    payload = input_bytes or b""
    if payload:
        buffer = (ctypes.c_ubyte * len(payload)).from_buffer_copy(payload)
        pointer = buffer
    else:
        pointer = None
    out_json = ctypes.c_void_p()
    out_data = ctypes.c_void_p()
    out_len = ctypes.c_size_t()
    _lib.osbtk_exec_blob(
        _with_filesystem(request_json).encode("utf-8"),
        pointer,
        len(payload),
        ctypes.byref(out_json),
        ctypes.byref(out_data),
        ctypes.byref(out_len),
    )
    meta = json.loads(_take(out_json.value))
    length = out_len.value or 0
    if out_data.value and length:
        try:
            data = ctypes.string_at(out_data.value, length)
        finally:
            _lib.osbtk_bytes_free(out_data.value, length)
    else:
        data = b""
    return meta, data


def parse_osu(text: str) -> dict[str, Any]:
    """Parses a `.osu` beatmap into a summary."""
    return exec(json.dumps({"op": "Parsing.parseOsu", "text": text}))


def parse_osb(text: str) -> dict[str, Any]:
    """Parses a `.osb` storyboard into a summary."""
    return exec(json.dumps({"op": "Parsing.parseOsb", "text": text}))


def fft(path: str, time: float = 0.0, magnitudes: int = 64) -> list[float]:
    """FFT magnitudes for a WAV file at ``time`` (ms)."""
    return exec(json.dumps({"op": "Audio.fft", "path": path, "time": time, "magnitudes": magnitudes}))[
        "magnitudes"
    ]


class Runtime:
    """A live osb runtime (storyboard + context) - the storyboard API."""

    def __init__(self, width: float = 640, height: float = 480) -> None:
        self._handle = _lib.osbtk_runtime_new(width, height)

    def exec(self, request_json: str) -> dict[str, Any]:
        """Runs a JSON request against this runtime."""
        return json.loads(
            _take(_lib.osbtk_runtime_exec(self._handle, _with_filesystem(request_json).encode("utf-8")))
        )

    def exec_value(self, request: dict[str, Any]) -> dict[str, Any]:
        """Runs a request dict against this runtime over the binary transport.

        Operations the runtime does not handle itself (such as ``Beatmap``
        queries) skip the runtime's JSON value tree.
        """
        encoded = _request_bytes(request)
        return _frame_result(
            _binary_result(_lib.osbtk_runtime_exec_binary, self._handle, encoded, len(encoded))
        )

    def exec_blob(self, request_json: str, input_bytes: bytes) -> tuple[dict[str, Any], bytes]:
        """Runs a runtime byte-carrying request against the stateless surface."""
        # Runtime handles share the stateless native bridge for IO operations.
        return exec_blob(request_json, input_bytes)

    def create_sprite(self, layer: str, path: str, origin: int = 4) -> dict[str, Any]:
        return self.exec(json.dumps({"op": "Layer.createSprite", "layer": layer, "path": path, "origin": origin}))

    def command(self, handle: dict[str, Any], kind: str, start_time: float, end_time: float, **values: Any) -> dict[str, Any]:
        request = {
            "op": "Sprite.command",
            "kind": kind,
            "layer": handle["layer"],
            "sprite": handle["sprite"],
            "startTime": start_time,
            "endTime": end_time,
        }
        request.update(values)
        return self.exec(json.dumps(request))

    def sprite_state_at(self, handle: dict[str, Any], time: float) -> dict[str, Any]:
        return self.exec(
            json.dumps(
                {
                    "op": "Sprite.stateAt",
                    "layer": handle["layer"],
                    "sprite": handle["sprite"],
                    "time": time,
                }
            )
        )

    def import_osb(self, text: str) -> dict[str, Any]:
        return self.exec(json.dumps({"op": "Generator.importOsb", "text": text}))

    def close(self) -> None:
        if self._handle:
            _lib.osbtk_runtime_free(self._handle)
            self._handle = None

    def __del__(self) -> None:
        self.close()
