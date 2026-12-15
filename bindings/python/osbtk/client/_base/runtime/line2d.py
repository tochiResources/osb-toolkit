from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.line2d_api import Line2dAPI
from ....models.line2d_create_request import Line2dCreateRequest
from ....models.node2d_input import Node2dInput
from ....models.osb_origin import OsbOrigin
from ....client_support import Disposable
from ...options import Line2dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Line2d(Disposable, ABC):
    """The osb_client `Line2d` abstract base client."""

    def __init__(self, api: Line2dAPI) -> None:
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

    def __enter__(self) -> "Line2d":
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
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.

        Returns:
            A new 2D line node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node2dInput:
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 2D line node
        """
        ...

    @overload
    def create(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin]) -> Node2dInput:
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin.

        Returns:
            A new 2D line node
        """
        ...

    @overload
    def create(self, options: Line2dCreateOptions) -> Node2dInput:
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Args:
            options: Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            A new 2D line node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node2dInput:
        """Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            A new 2D line node
        """
        options = args[0] if args and isinstance(args[0], Line2dCreateOptions) else Line2dCreateOptions(*args, **kwargs)
        return self._api.create(Line2dCreateRequest(**to_kwargs(options)))
