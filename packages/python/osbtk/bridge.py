"""Bridge transport: routes the generated clients to the native ctypes bridge.

The SDK talks to the C ABI, not HTTP. This ``RESTClientObject`` replaces the
generated urllib3 transport: the operation is the last path segment (which is
exactly the native ``op``) and the request body is merged with it.
"""

from __future__ import annotations

import json
from typing import Any, Callable

from osbtk import rest

Bridge = Callable[[str], dict[str, Any]]
BlobBridge = Callable[[str, bytes], tuple[dict[str, Any], bytes]]

_RAW_IO_OPS = {
    "IO.read", "IO.readSync", "IO.readBuffer", "IO.readBufferSync",
    "IO.readBlob", "IO.readBlobSync",
    "IO.write", "IO.writeSync", "IO.writeBuffer", "IO.writeBufferSync",
    "IO.writeBlob", "IO.writeBlobSync",
    "IO.append", "IO.appendSync", "IO.appendBuffer", "IO.appendBufferSync",
    "IO.appendBlob", "IO.appendBlobSync",
    "IO.readStreamChunk", "IO.readStreamChunkSync",
    "IO.writeStreamChunk", "IO.writeStreamChunkSync",
    "IO.closeWriteStream", "IO.closeWriteStreamSync",
}

_filesystem_context = "native"


def set_filesystem_context(value: str | None) -> None:
    """Selects the global filesystem context attached to bridge requests."""
    global _filesystem_context
    _filesystem_context = value or "native"


def filesystem_context() -> str:
    """Returns the global filesystem context attached to bridge requests."""
    return _filesystem_context


class _BridgeResponse:
    """The minimal urllib3 response shape ``RESTResponse`` reads."""

    def __init__(self, data: bytes, status: int, headers: dict[str, str]) -> None:
        self.data = data
        self.status = status
        self.reason = "OK"
        self.headers = headers


class BridgeRestClient(rest.RESTClientObject):
    """A ``RESTClientObject`` that calls the native JSON bridge instead of HTTP."""

    def __init__(self, bridge: Bridge, blob_bridge: BlobBridge | None = None) -> None:
        self._bridge = bridge
        self._blob_bridge = blob_bridge

    def request(
        self,
        method: str,
        url: str,
        headers: dict[str, str] | None = None,
        body: Any = None,
        post_params: list[tuple[str, Any]] | None = None,
        _request_timeout: Any = None,
    ) -> rest.RESTResponse:
        del method, headers, post_params, _request_timeout
        op = url.rstrip("/").split("/")[-1]
        if isinstance(body, str):
            request: dict[str, Any] = json.loads(body) if body else {}
        elif isinstance(body, dict):
            request = dict(body)
        else:
            request = {}
        request["op"] = op
        request.setdefault("filesystem", _filesystem_context)
        if op in _RAW_IO_OPS and self._blob_bridge is not None:
            input_bytes = b""
            content = request.get("content")
            if isinstance(content, (list, tuple)):
                input_bytes = bytes(content)
                request.pop("content", None)
            elif isinstance(content, (bytes, bytearray, memoryview)):
                input_bytes = bytes(content)
                request.pop("content", None)
            buffer = request.get("buffer")
            if isinstance(buffer, dict):
                buffer_content = buffer.get("content")
                if isinstance(buffer_content, (list, tuple, bytes, bytearray, memoryview)):
                    input_bytes = bytes(buffer_content)
                request.pop("buffer", None)
            blob = request.get("blob")
            if isinstance(blob, dict):
                blob_content = blob.get("content")
                if isinstance(blob_content, (list, tuple, bytes, bytearray, memoryview)):
                    input_bytes = bytes(blob_content)
                if "mimeType" not in request and isinstance(blob.get("mimeType"), str):
                    request["mimeType"] = blob["mimeType"]
                request.pop("blob", None)
            meta, output_bytes = self._blob_bridge(json.dumps(request), input_bytes)
            result = dict(meta) if isinstance(meta, dict) else {}
            if (
                "read" in op
                or "write" in op
                or op.startswith("IO.closeWriteStream")
            ):
                result["content"] = list(output_bytes)
        else:
            result = self._bridge(json.dumps(request))
        status = 400 if isinstance(result, dict) and "error" in result else 200
        data = json.dumps(result).encode("utf-8")
        return rest.RESTResponse(_BridgeResponse(data, status, {"Content-Type": "application/json"}))
