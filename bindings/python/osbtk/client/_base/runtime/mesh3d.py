from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.mesh3d_api import Mesh3dAPI
from ....models.mesh3d_create_request import Mesh3dCreateRequest
from ....models.node3d_input import Node3dInput
from ....client_support import Disposable
from ...options import Mesh3dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Mesh3d(Disposable, ABC):
    """The osb_client `Mesh3d` abstract base client."""

    def __init__(self, api: Mesh3dAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api
        self._client_closed = False
        self._client_lease = None

    def close(self) -> None:
        """Releases this client's native bridge, if it owns one."""
        if self._client_closed:
            return
        self._client_closed = True
        lease = getattr(self, "_client_lease", None)
        if lease is not None:
            lease.close()

    def dispose(self) -> None:
        """Disposes this client. Alias for :meth:`close`."""
        self.close()

    @property
    def closed(self) -> bool:
        """Whether this client has been closed."""
        return self._client_closed

    def __enter__(self) -> "Mesh3d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def create(self) -> Node3dInput:
        """Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    def create(self, name: Optional[str]) -> Node3dInput:
        """Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Args:
            name: A label for debugging.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    def create(self, options: Mesh3dCreateOptions) -> Node3dInput:
        """Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Args:
            options: Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Returns:
            A new 3D mesh node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Returns:
            A new 3D mesh node
        """
        options = args[0] if args and isinstance(args[0], Mesh3dCreateOptions) else Mesh3dCreateOptions(*args, **kwargs)
        return self._api.create(Mesh3dCreateRequest(**to_kwargs(options)))
