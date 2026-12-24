"""Native bridge configuration and lifecycle for generated osbClient supersets.

Generated abstract base clients own the generated API clients; the public
superset clients acquire a bridge session through this module. Stateless
clients share the stateless native bridge. Runtime-bound clients own a native
runtime and share its bridge with the child clients they create.
"""

from __future__ import annotations

import weakref
from abc import ABC, abstractmethod
from typing import Any, Optional


class Disposable(ABC):
    """An SDK object that owns native resources and releases them on close."""

    @abstractmethod
    def close(self) -> None:
        """Releases the object's native resources."""


class _Session:
    """A native runtime handle and the ApiClient wired to its bridge."""

    def __init__(self, api_client: Any, native: Any) -> None:
        self.api_client = api_client
        self.native = native
        self.closed = False

    def close(self) -> None:
        """Releases the native runtime. Safe to call more than once."""
        if self.closed:
            return
        self.closed = True
        self.native.close()


class ClientLease:
    """A client's reference to a bridge session and its ownership flag."""

    def __init__(
        self,
        api_client: Any,
        session: Optional[_Session] = None,
        owned: bool = False,
    ) -> None:
        self.api_client = api_client
        self._session = session
        self._owned = owned

    @property
    def closed(self) -> bool:
        """Whether the owned session has been closed."""
        return self._session.closed if self._session is not None else False

    def close(self) -> None:
        """Closes the owned session; shared leases are a no-op."""
        if self._owned and self._session is not None:
            self._session.close()


class ClientSessions:
    """Creates and resolves native bridge sessions for generated clients."""

    _runtime_sessions: "weakref.WeakKeyDictionary[Any, _Session]" = (
        weakref.WeakKeyDictionary()
    )

    _stateless_configuration: Any = None

    @staticmethod
    def stateless_configuration() -> Any:
        """Returns the shared stateless native bridge configuration."""
        if ClientSessions._stateless_configuration is None:
            from osbtk._native import (
                exec as native_exec,
                exec_blob as native_exec_blob,
                exec_value as native_exec_value,
            )
            from osbtk.api_client import ApiClient
            from osbtk.bridge import BridgeRestClient

            client = ApiClient()
            client.rest_client = BridgeRestClient(native_exec, native_exec_blob, native_exec_value)
            ClientSessions._stateless_configuration = client
        return ClientSessions._stateless_configuration

    @staticmethod
    def stateless(api_client: Any = None) -> ClientLease:
        """Returns a stateless bridge lease, creating a native client if needed."""
        if api_client is not None:
            return ClientLease(api_client)
        return ClientLease(ClientSessions.stateless_configuration())

    @staticmethod
    def runtime(
        api_client: Any = None,
        width: float = 640.0,
        height: float = 480.0,
    ) -> ClientLease:
        """Returns a live runtime bridge lease.

        When no client is supplied a native runtime is created and owned by the
        returned lease. A supplied client that is already registered to a
        runtime is shared without ownership; any other supplied client is used
        as-is (for example a stateless ApiClient configured by the caller).
        """
        if api_client is not None:
            session = ClientSessions._runtime_sessions.get(api_client)
            if session is not None:
                return ClientLease(api_client, session, False)
            return ClientLease(api_client)
        from osbtk._native import Runtime as _NativeRuntime
        from osbtk.api_client import ApiClient
        from osbtk.bridge import BridgeRestClient

        native = _NativeRuntime(width, height)
        client = ApiClient()
        client.rest_client = BridgeRestClient(
            native.exec, native.exec_blob, native.exec_value
        )
        session = _Session(client, native)
        ClientSessions._runtime_sessions[client] = session
        return ClientLease(client, session, True)
