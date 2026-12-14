from __future__ import annotations

from ...api.scene2d_api import Scene2dAPI
from ...models.camera2d_input import Camera2dInput
from ...models.node2d_input import Node2dInput
from ...models.osb_layer import OsbLayer
from ...models.osb_origin import OsbOrigin
from ...models.scene2d_add_child_request import Scene2dAddChildRequest
from ...models.scene2d_create_node_request import Scene2dCreateNodeRequest
from ...models.scene2d_create_sprite_request import Scene2dCreateSpriteRequest
from ...models.scene2d_generate_request import Scene2dGenerateRequest
from ...models.scene2d_input import Scene2dInput
from ...models.scene2d_time_range_request import Scene2dTimeRangeRequest
from ...models.scene2d_time_range_result import Scene2dTimeRangeResult
from ...models.storyboard import Storyboard
from ..options import Scene2dAddChildOptions, Scene2dCreateNodeOptions, Scene2dCreateSpriteOptions, Scene2dGenerateOptions, Scene2dTimeRangeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Scene2d:
    """The clean `Scene2d` client."""

    def __init__(self, api: Scene2dAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Scene2d)

    @overload
    def add_child(self, child: Node2dInput, scene: Scene2dInput) -> Scene2dInput:
        """A `Scene2d.addChild` request: append a node to a scene's root.

        Args:
            child: The node to append.
            scene: The scene to update.

        Returns:
            The updated scene
        """
        ...

    @overload
    def add_child(self, options: Scene2dAddChildOptions) -> Scene2dInput:
        """A `Scene2d.addChild` request: append a node to a scene's root.

        Args:
            options: A `Scene2d.addChild` request: append a node to a scene's root.

        Returns:
            The updated scene
        """
        ...

    def add_child(self, *args: object, **kwargs: object) -> Scene2dInput:
        """A `Scene2d.addChild` request: append a node to a scene's root.

        Returns:
            The updated scene
        """
        options = args[0] if args and isinstance(args[0], Scene2dAddChildOptions) else Scene2dAddChildOptions(*args, **kwargs)
        return self._api.add_child(Scene2dAddChildRequest(**to_kwargs(options)))

    def create_camera(self) -> Camera2dInput:
        """Calls the Scene2d.createCamera bridge operation.

        Returns:
            A new 2D camera value
        """
        return self._api.create_camera()

    @overload
    def create_node(self) -> Node2dInput:
        """A `Scene2d.createNode` request: an empty group node.

        Returns:
            A new group node
        """
        ...

    @overload
    def create_node(self, layer: Optional[OsbLayer]) -> Node2dInput:
        """A `Scene2d.createNode` request: an empty group node.

        Args:
            layer: The osu! layer this node writes to.

        Returns:
            A new group node
        """
        ...

    @overload
    def create_node(self, layer: Optional[OsbLayer], name: Optional[str]) -> Node2dInput:
        """A `Scene2d.createNode` request: an empty group node.

        Args:
            layer: The osu! layer this node writes to.
            name: A label for debugging.

        Returns:
            A new group node
        """
        ...

    @overload
    def create_node(self, options: Scene2dCreateNodeOptions) -> Node2dInput:
        """A `Scene2d.createNode` request: an empty group node.

        Args:
            options: A `Scene2d.createNode` request: an empty group node.

        Returns:
            A new group node
        """
        ...

    def create_node(self, *args: object, **kwargs: object) -> Node2dInput:
        """A `Scene2d.createNode` request: an empty group node.

        Returns:
            A new group node
        """
        options = args[0] if args and isinstance(args[0], Scene2dCreateNodeOptions) else Scene2dCreateNodeOptions(*args, **kwargs)
        return self._api.create_node(Scene2dCreateNodeRequest(**to_kwargs(options)))

    @overload
    def create_sprite(self, origin: OsbOrigin, texturePath: str) -> Node2dInput:
        """A `Scene2d.createSprite` request: a sprite leaf.

        Args:
            origin: The sprite anchor origin.
            texturePath: The texture path (relative to the mapset).

        Returns:
            A new sprite node
        """
        ...

    @overload
    def create_sprite(self, origin: OsbOrigin, texturePath: str, additive: Optional[bool]) -> Node2dInput:
        """A `Scene2d.createSprite` request: a sprite leaf.

        Args:
            origin: The sprite anchor origin.
            texturePath: The texture path (relative to the mapset).
            additive: Whether the sprite composites additively.

        Returns:
            A new sprite node
        """
        ...

    @overload
    def create_sprite(self, options: Scene2dCreateSpriteOptions) -> Node2dInput:
        """A `Scene2d.createSprite` request: a sprite leaf.

        Args:
            options: A `Scene2d.createSprite` request: a sprite leaf.

        Returns:
            A new sprite node
        """
        ...

    def create_sprite(self, *args: object, **kwargs: object) -> Node2dInput:
        """A `Scene2d.createSprite` request: a sprite leaf.

        Returns:
            A new sprite node
        """
        options = args[0] if args and isinstance(args[0], Scene2dCreateSpriteOptions) else Scene2dCreateSpriteOptions(*args, **kwargs)
        return self._api.create_sprite(Scene2dCreateSpriteRequest(**to_kwargs(options)))

    @overload
    def generate(self, input: Scene2dInput) -> Storyboard:
        """A `Scene2d.generate` request: a plain 2D scene.

        Args:
            input: The 2D scene.

        Returns:
            The baked 2D storyboard
        """
        ...

    @overload
    def generate(self, options: Scene2dGenerateOptions) -> Storyboard:
        """A `Scene2d.generate` request: a plain 2D scene.

        Args:
            options: A `Scene2d.generate` request: a plain 2D scene.

        Returns:
            The baked 2D storyboard
        """
        ...

    def generate(self, *args: object, **kwargs: object) -> Storyboard:
        """A `Scene2d.generate` request: a plain 2D scene.

        Returns:
            The baked 2D storyboard
        """
        options = args[0] if args and isinstance(args[0], Scene2dGenerateOptions) else Scene2dGenerateOptions(*args, **kwargs)
        return self._api.generate(Scene2dGenerateRequest(**to_kwargs(options)))

    @overload
    def time_range(self, scene: Scene2dInput) -> Scene2dTimeRangeResult:
        """A `Scene2d.timeRange` request: read a scene's keyframed span.

        Args:
            scene: The scene to inspect.

        Returns:
            The scene's keyframed span
        """
        ...

    @overload
    def time_range(self, options: Scene2dTimeRangeOptions) -> Scene2dTimeRangeResult:
        """A `Scene2d.timeRange` request: read a scene's keyframed span.

        Args:
            options: A `Scene2d.timeRange` request: read a scene's keyframed span.

        Returns:
            The scene's keyframed span
        """
        ...

    def time_range(self, *args: object, **kwargs: object) -> Scene2dTimeRangeResult:
        """A `Scene2d.timeRange` request: read a scene's keyframed span.

        Returns:
            The scene's keyframed span
        """
        options = args[0] if args and isinstance(args[0], Scene2dTimeRangeOptions) else Scene2dTimeRangeOptions(*args, **kwargs)
        return self._api.time_range(Scene2dTimeRangeRequest(**to_kwargs(options)))
