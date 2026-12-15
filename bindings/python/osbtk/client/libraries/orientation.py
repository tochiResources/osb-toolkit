from __future__ import annotations

from ...api.orientation_api import OrientationAPI
from ...models.orientation_resolve_request import OrientationResolveRequest
from ...models.projection_context_input import ProjectionContextInput
from ...models.resolved_sprite_output import ResolvedSpriteOutput
from ...models.sprite_orientation_input import SpriteOrientationInput
from ..options import OrientationResolveOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Orientation:
    """The osb_client `Orientation` client."""

    def __init__(self, api: OrientationAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Orientation` client."""
        return isinstance(value, Orientation)

    @overload
    def resolve(self, context: ProjectionContextInput, orientation: SpriteOrientationInput) -> ResolvedSpriteOutput:
        """Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

        Args:
            context: The projected sprite context.
            orientation: The orientation algorithm.

        Returns:
            The resolved screen rotation and scale
        """
        ...

    @overload
    def resolve(self, options: OrientationResolveOptions) -> ResolvedSpriteOutput:
        """Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

        Args:
            options: Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

        Returns:
            The resolved screen rotation and scale
        """
        ...

    def resolve(self, *args: object, **kwargs: object) -> ResolvedSpriteOutput:
        """Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

        Returns:
            The resolved screen rotation and scale
        """
        options = args[0] if args and isinstance(args[0], OrientationResolveOptions) else OrientationResolveOptions(*args, **kwargs)
        return self._api.resolve(OrientationResolveRequest(**to_kwargs(options)))
