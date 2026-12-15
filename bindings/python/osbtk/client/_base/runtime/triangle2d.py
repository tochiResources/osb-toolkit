from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.triangle2d_api import Triangle2dAPI
from ....models.node2d_input import Node2dInput
from ....models.osb_origin import OsbOrigin
from ....models.triangle2d_create_request import Triangle2dCreateRequest
from ....client_support import Disposable
from ...options import Triangle2dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Triangle2d(Disposable, ABC):
    """The osb_client `Triangle2d` abstract base client."""

    def __init__(self, api: Triangle2dAPI) -> None:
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

    def __enter__(self) -> "Triangle2d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def create(self, texturePath: str) -> Node2dInput:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.

        Returns:
            A new 2D triangle node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node2dInput:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 2D triangle node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin]) -> Node2dInput:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin.

        Returns:
            A new 2D triangle node
        """
        ...

    @overload
    def create(self, options: Triangle2dCreateOptions) -> Node2dInput:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Args:
            options: Create a 2D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 2D triangle node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node2dInput:
        """Create a 2D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 2D triangle node
        """
        options = args[0] if args and isinstance(args[0], Triangle2dCreateOptions) else Triangle2dCreateOptions(*args, **kwargs)
        return self._api.create(Triangle2dCreateRequest(**to_kwargs(options)))
