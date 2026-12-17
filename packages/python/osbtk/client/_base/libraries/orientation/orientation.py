from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.orientation.orientation_api import OrientationAPI
from osbtk.models.api.orientation.orientation_resolve_request import OrientationResolveRequest
from osbtk.models.orientation.projection_context import ProjectionContext
from osbtk.models.procedural.resolved_sprite_output import ResolvedSpriteOutput
from osbtk.models.orientation.sprite_orientation import SpriteOrientation
from osbtk.client.options import OrientationResolveOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Orientation(ABC):
    """The stateless osb_client `Orientation` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Orientation` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> OrientationAPI:
        """Returns the generated `Orientation` API bound to the stateless native bridge."""
        return OrientationAPI(cls._configuration())

    @overload
    @classmethod
    def resolve(cls, context: ProjectionContext, orientation: SpriteOrientation) -> ResolvedSpriteOutput:
        """Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

        Args:
            context: The projected sprite context.
            orientation: The orientation algorithm.

        Returns:
            The resolved screen rotation and scale
        """
        ...

    @overload
    @classmethod
    def resolve(cls, options: OrientationResolveOptions) -> ResolvedSpriteOutput:
        """Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

        Args:
            options: Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

        Returns:
            The resolved screen rotation and scale
        """
        ...

    @classmethod
    def resolve(cls, *args: object, **kwargs: object) -> ResolvedSpriteOutput:
        """Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

        Returns:
            The resolved screen rotation and scale
        """
        options = args[0] if args and isinstance(args[0], OrientationResolveOptions) else OrientationResolveOptions(*args, **kwargs)
        return OrientationAPI(cls._configuration()).resolve(OrientationResolveRequest(**to_kwargs(options)))
