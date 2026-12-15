from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.triangle3d_api import Triangle3dAPI
from ....models.node3d_input import Node3dInput
from ....models.triangle3d_create_request import Triangle3dCreateRequest
from ....client_support import Disposable
from ...options import Triangle3dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Triangle3d(Disposable, ABC):
    """The osb_client `Triangle3d` abstract base client."""

    def __init__(self, api: Triangle3dAPI) -> None:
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

    def __enter__(self) -> "Triangle3d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def create(self, texturePath: str) -> Node3dInput:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str]) -> Node3dInput:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            name: An optional triangle node name for generator lookups.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[int]) -> Node3dInput:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            name: An optional triangle node name for generator lookups.
            origin: The triangle anchor origin id (`0..8`).

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create(self, options: Triangle3dCreateOptions) -> Node3dInput:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Args:
            options: Create a 3D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 3D triangle node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 3D triangle node
        """
        options = args[0] if args and isinstance(args[0], Triangle3dCreateOptions) else Triangle3dCreateOptions(*args, **kwargs)
        return self._api.create(Triangle3dCreateRequest(**to_kwargs(options)))
