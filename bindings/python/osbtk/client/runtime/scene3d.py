from __future__ import annotations

from ...api.scene3d_api import Scene3dAPI
from ...models.baked_storyboard import BakedStoryboard
from ...models.node3d_input import Node3dInput
from ...models.scene3d_add_child_request import Scene3dAddChildRequest
from ...models.scene3d_create_sprite_request import Scene3dCreateSpriteRequest
from ...models.scene3d_generate_request import Scene3dGenerateRequest
from ...models.scene3d_input import Scene3dInput
from ...models.scene3d_time_range_request import Scene3dTimeRangeRequest
from ...models.scene3d_time_range_result import Scene3dTimeRangeResult
from ..options import Scene3dAddChildOptions, Scene3dCreateSpriteOptions, Scene3dGenerateOptions, Scene3dTimeRangeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Scene3d:
    """The clean `Scene3d` client."""

    def __init__(self, api: Scene3dAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Scene3d)

    @overload
    def add_child(self, child: Node3dInput, scene: Scene3dInput) -> Scene3dInput:
        """A `Scene3d.addChild` request: append a node to a scene's root list.

        Args:
            child: The node to append.
            scene: The scene to update.

        Returns:
            The updated scene
        """
        ...

    @overload
    def add_child(self, options: Scene3dAddChildOptions) -> Scene3dInput:
        """A `Scene3d.addChild` request: append a node to a scene's root list.

        Args:
            options: A `Scene3d.addChild` request: append a node to a scene's root list.

        Returns:
            The updated scene
        """
        ...

    def add_child(self, *args: object, **kwargs: object) -> Scene3dInput:
        """A `Scene3d.addChild` request: append a node to a scene's root list.

        Returns:
            The updated scene
        """
        options = args[0] if args and isinstance(args[0], Scene3dAddChildOptions) else Scene3dAddChildOptions(*args, **kwargs)
        return self._api.add_child(Scene3dAddChildRequest(**to_kwargs(options)))

    def create_node(self) -> Node3dInput:
        """Calls the Scene3d.createNode bridge operation.

        Returns:
            A new 3D node
        """
        return self._api.create_node()

    @overload
    def create_sprite(self, texturePath: str) -> Node3dInput:
        """A `Scene3d.createSprite` request: a sprite node.

        Args:
            texturePath: The sprite texture path.

        Returns:
            A new 3D sprite node
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, additive: Optional[bool]) -> Node3dInput:
        """A `Scene3d.createSprite` request: a sprite node.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.

        Returns:
            A new 3D sprite node
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, additive: Optional[bool], origin: Optional[int]) -> Node3dInput:
        """A `Scene3d.createSprite` request: a sprite node.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            origin: The sprite anchor origin id (`0..8`).

        Returns:
            A new 3D sprite node
        """
        ...

    @overload
    def create_sprite(self, options: Scene3dCreateSpriteOptions) -> Node3dInput:
        """A `Scene3d.createSprite` request: a sprite node.

        Args:
            options: A `Scene3d.createSprite` request: a sprite node.

        Returns:
            A new 3D sprite node
        """
        ...

    def create_sprite(self, *args: object, **kwargs: object) -> Node3dInput:
        """A `Scene3d.createSprite` request: a sprite node.

        Returns:
            A new 3D sprite node
        """
        options = args[0] if args and isinstance(args[0], Scene3dCreateSpriteOptions) else Scene3dCreateSpriteOptions(*args, **kwargs)
        return self._api.create_sprite(Scene3dCreateSpriteRequest(**to_kwargs(options)))

    @overload
    def generate(self, input: Scene3dInput) -> BakedStoryboard:
        """A `Scene3d.generate` request: a plain 3D scene.

        Args:
            input: The 3D scene.

        Returns:
            Baked command spans
        """
        ...

    @overload
    def generate(self, options: Scene3dGenerateOptions) -> BakedStoryboard:
        """A `Scene3d.generate` request: a plain 3D scene.

        Args:
            options: A `Scene3d.generate` request: a plain 3D scene.

        Returns:
            Baked command spans
        """
        ...

    def generate(self, *args: object, **kwargs: object) -> BakedStoryboard:
        """A `Scene3d.generate` request: a plain 3D scene.

        Returns:
            Baked command spans
        """
        options = args[0] if args and isinstance(args[0], Scene3dGenerateOptions) else Scene3dGenerateOptions(*args, **kwargs)
        return self._api.generate(Scene3dGenerateRequest(**to_kwargs(options)))

    @overload
    def time_range(self, scene: Scene3dInput) -> Scene3dTimeRangeResult:
        """A `Scene3d.timeRange` request: read a scene's keyframed span.

        Args:
            scene: The scene to inspect.

        Returns:
            The scene's keyframed span
        """
        ...

    @overload
    def time_range(self, options: Scene3dTimeRangeOptions) -> Scene3dTimeRangeResult:
        """A `Scene3d.timeRange` request: read a scene's keyframed span.

        Args:
            options: A `Scene3d.timeRange` request: read a scene's keyframed span.

        Returns:
            The scene's keyframed span
        """
        ...

    def time_range(self, *args: object, **kwargs: object) -> Scene3dTimeRangeResult:
        """A `Scene3d.timeRange` request: read a scene's keyframed span.

        Returns:
            The scene's keyframed span
        """
        options = args[0] if args and isinstance(args[0], Scene3dTimeRangeOptions) else Scene3dTimeRangeOptions(*args, **kwargs)
        return self._api.time_range(Scene3dTimeRangeRequest(**to_kwargs(options)))
