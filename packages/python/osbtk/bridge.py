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

    def __init__(
        self,
        data: bytes,
        status: int,
        headers: dict[str, str],
        payload: Any = None,
        has_payload: bool = False,
    ) -> None:
        self.data = data
        self.status = status
        self.reason = "OK" if status < 400 else "Error"
        self.headers = headers
        self.payload = payload
        self.has_payload = has_payload


class BridgeRestClient(rest.RESTClientObject):
    """A ``RESTClientObject`` that calls the native JSON bridge instead of HTTP."""

    def __init__(
        self,
        bridge: Bridge,
        blob_bridge: BlobBridge | None = None,
        value_bridge: Bridge | None = None,
    ) -> None:
        self._bridge = bridge
        self._blob_bridge = blob_bridge
        self._value_bridge = value_bridge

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
        elif body is not None:
            to_dict = getattr(body, "to_dict", None)
            request = dict(to_dict()) if callable(to_dict) else {}
        else:
            request = {}
        request["op"] = op
        request.setdefault("filesystem", _filesystem_context)
        if self._value_bridge is not None:
            result = self._value_bridge(request)
        else:
            result = self._bridge(json.dumps(request))
        status = 400 if isinstance(result, dict) and "error" in result else 200
        return rest.RESTResponse(
            _BridgeResponse(
                b"",
                status,
                {"Content-Type": "application/json"},
                payload=result,
                has_payload=True,
            )
        )
