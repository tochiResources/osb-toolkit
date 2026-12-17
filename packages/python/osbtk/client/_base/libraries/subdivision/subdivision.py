from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.subdivision.subdivision_api import SubdivisionAPI
from osbtk.models.orientation.projection_context import ProjectionContext
from osbtk.models.orientation.sprite_projection import SpriteProjection
from osbtk.models.api.subdivision.subdivision_request import SubdivisionRequest
from osbtk.models.api.subdivision.subdivision_result import SubdivisionResult
from osbtk.models.core.vector2 import Vector2
from osbtk.client.options import SubdivisionOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Subdivision(ABC):
    """The stateless osb_client `Subdivision` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Subdivision` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> SubdivisionAPI:
        """Returns the generated `Subdivision` API bound to the stateless native bridge."""
        return SubdivisionAPI(cls._configuration())

    @overload
    @classmethod
    def sprite(cls, anchor: List[float], bitmapSize: Vector2, context: ProjectionContext, projection: SpriteProjection) -> SubdivisionResult:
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
    @classmethod
    def sprite(cls, options: SubdivisionOptions) -> SubdivisionResult:
        """Subdivide a sprite into cells across a grid for rendering or spatial indexing.

        Args:
            options: Subdivide a sprite into cells across a grid for rendering or spatial indexing.

        Returns:
            The subdivision cells
        """
        ...

    @classmethod
    def sprite(cls, *args: object, **kwargs: object) -> SubdivisionResult:
        """Subdivide a sprite into cells across a grid for rendering or spatial indexing.

        Returns:
            The subdivision cells
        """
        options = args[0] if args and isinstance(args[0], SubdivisionOptions) else SubdivisionOptions(*args, **kwargs)
        return SubdivisionAPI(cls._configuration()).sprite(SubdivisionRequest(**to_kwargs(options)))
