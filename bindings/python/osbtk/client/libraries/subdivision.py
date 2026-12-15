from __future__ import annotations

from ...api.subdivision_api import SubdivisionAPI
from ...models.projection_context_input import ProjectionContextInput
from ...models.sprite_projection_input import SpriteProjectionInput
from ...models.subdivision_request import SubdivisionRequest
from ...models.subdivision_result import SubdivisionResult
from ...models.vector2 import Vector2
from ..options import SubdivisionOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Subdivision:
    """The osb_client `Subdivision` client."""

    def __init__(self, api: SubdivisionAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Subdivision` client."""
        return isinstance(value, Subdivision)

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
