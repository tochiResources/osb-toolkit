from __future__ import annotations

from ...api.sprite2d_api import Sprite2dAPI
from ...models.node2d_input import Node2dInput
from ...models.osb_origin import OsbOrigin
from ...models.scene2d_create_sprite_request import Scene2dCreateSpriteRequest
from ..options import Scene2dCreateSpriteOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Sprite2d:
    """The osb_client `Sprite2d` client."""

    def __init__(self, api: Sprite2dAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Sprite2d` client."""
        return isinstance(value, Sprite2d)

    @overload
    def create(self, origin: OsbOrigin, texturePath: str) -> Node2dInput:
        """Create a 2D sprite node with a texture path, origin and optional position.

        Args:
            origin: The sprite anchor origin.
            texturePath: The texture path (relative to the mapset).

        Returns:
            A new 2D sprite node
        """
        ...

    @overload
    def create(self, origin: OsbOrigin, texturePath: str, additive: Optional[bool]) -> Node2dInput:
        """Create a 2D sprite node with a texture path, origin and optional position.

        Args:
            origin: The sprite anchor origin.
            texturePath: The texture path (relative to the mapset).
            additive: Whether the sprite composites additively.

        Returns:
            A new 2D sprite node
        """
        ...

    @overload
    def create(self, options: Scene2dCreateSpriteOptions) -> Node2dInput:
        """Create a 2D sprite node with a texture path, origin and optional position.

        Args:
            options: A `Scene2d.createSprite` request: a sprite leaf.

        Returns:
            A new 2D sprite node
        """
        ...

    def create(self, *args: object, **kwargs: object) -> Node2dInput:
        """Create a 2D sprite node with a texture path, origin and optional position.

        Returns:
            A new 2D sprite node
        """
        options = args[0] if args and isinstance(args[0], Scene2dCreateSpriteOptions) else Scene2dCreateSpriteOptions(*args, **kwargs)
        return self._api.create(Scene2dCreateSpriteRequest(**to_kwargs(options)))
