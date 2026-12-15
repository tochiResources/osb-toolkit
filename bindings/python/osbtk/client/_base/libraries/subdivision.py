from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.subdivision_api import SubdivisionAPI
from ....models.projection_context_input import ProjectionContextInput
from ....models.sprite_projection_input import SpriteProjectionInput
from ....models.subdivision_request import SubdivisionRequest
from ....models.subdivision_result import SubdivisionResult
from ....models.vector2 import Vector2
from ....client_support import Disposable
from ...options import SubdivisionOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Subdivision(Disposable, ABC):
    """The osb_client `Subdivision` abstract base client."""

    def __init__(self, api: SubdivisionAPI) -> None:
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

    def __enter__(self) -> "Subdivision":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def sprite(self, anchor: List[float], bitmapSize: Vector2, context: ProjectionContextInput, projection: SpriteProjectionInput) -> SubdivisionResult:
        """Subdivide a sprite into cells across a grid for rendering or spatial indexing.

        Args:
            anchor: The sprite anchor in local `0..1` space.
            bitmapSize: The source bitmap size.
            context: The projected sprite context.
            projection: The subdivision strategy.

        Returns:
            The subdivision cells
        """
        ...

    @overload
    def sprite(self, options: SubdivisionOptions) -> SubdivisionResult:
        """Subdivide a sprite into cells across a grid for rendering or spatial indexing.

        Args:
            options: Subdivide a sprite into cells across a grid for rendering or spatial indexing.

        Returns:
            The subdivision cells
        """
        ...

    def sprite(self, *args: object, **kwargs: object) -> SubdivisionResult:
        """Subdivide a sprite into cells across a grid for rendering or spatial indexing.

        Returns:
            The subdivision cells
        """
        options = args[0] if args and isinstance(args[0], SubdivisionOptions) else SubdivisionOptions(*args, **kwargs)
        return self._api.sprite(SubdivisionRequest(**to_kwargs(options)))
