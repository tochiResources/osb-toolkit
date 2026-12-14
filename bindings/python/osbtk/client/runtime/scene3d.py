from __future__ import annotations

from ...api.scene3d_api import Scene3dAPI
from ...models.baked_storyboard import BakedStoryboard
from ...models.camera3d_create_request import Camera3dCreateRequest
from ...models.camera3d_input import Camera3dInput
from ...models.camera3d_kind import Camera3dKind
from ...models.line3d_create_request import Line3dCreateRequest
from ...models.mesh3d_create_request import Mesh3dCreateRequest
from ...models.node3d_create_request import Node3dCreateRequest
from ...models.node3d_input import Node3dInput
from ...models.osb_layer import OsbLayer
from ...models.scene3d_add_child_request import Scene3dAddChildRequest
from ...models.scene3d_create_sprite_request import Scene3dCreateSpriteRequest
from ...models.scene3d_generate_request import Scene3dGenerateRequest
from ...models.scene3d_input import Scene3dInput
from ...models.scene3d_time_range_request import Scene3dTimeRangeRequest
from ...models.scene3d_time_range_result import Scene3dTimeRangeResult
from ...models.triangle3d_create_request import Triangle3dCreateRequest
from ..options import Camera3dCreateOptions, Line3dCreateOptions, Mesh3dCreateOptions, Node3dCreateOptions, Scene3dAddChildOptions, Scene3dCreateSpriteOptions, Scene3dGenerateOptions, Scene3dTimeRangeOptions, Triangle3dCreateOptions, to_kwargs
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

    @overload
    def create_camera(self) -> Camera3dInput:
        """A `Camera3d.create` request.

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    def create_camera(self, kind: Optional[Camera3dKind]) -> Camera3dInput:
        """A `Camera3d.create` request.

        Args:
            kind: The camera projection (default perspective).

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    def create_camera(self, options: Camera3dCreateOptions) -> Camera3dInput:
        """A `Camera3d.create` request.

        Args:
            options: A `Camera3d.create` request.

        Returns:
            A new 3D camera value
        """
        ...

    def create_camera(self, *args: object, **kwargs: object) -> Camera3dInput:
        """A `Camera3d.create` request.

        Returns:
            A new 3D camera value
        """
        options = args[0] if args and isinstance(args[0], Camera3dCreateOptions) else Camera3dCreateOptions(*args, **kwargs)
        return self._api.create_camera(Camera3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_line(self, texturePath: str) -> Node3dInput:
        """A `Line3d.create` request.

        Args:
            texturePath: The line texture path.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """A `Line3d.create` request.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[int]) -> Node3dInput:
        """A `Line3d.create` request.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin id (`0..8`).

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create_line(self, options: Line3dCreateOptions) -> Node3dInput:
        """A `Line3d.create` request.

        Args:
            options: A `Line3d.create` request.

        Returns:
            A new 3D line node
        """
        ...

    def create_line(self, *args: object, **kwargs: object) -> Node3dInput:
        """A `Line3d.create` request.

        Returns:
            A new 3D line node
        """
        options = args[0] if args and isinstance(args[0], Line3dCreateOptions) else Line3dCreateOptions(*args, **kwargs)
        return self._api.create_line(Line3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_mesh(self) -> Node3dInput:
        """A `Mesh3d.create` request.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    def create_mesh(self, name: Optional[str]) -> Node3dInput:
        """A `Mesh3d.create` request.

        Args:
            name: A label for debugging.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    def create_mesh(self, options: Mesh3dCreateOptions) -> Node3dInput:
        """A `Mesh3d.create` request.

        Args:
            options: A `Mesh3d.create` request.

        Returns:
            A new 3D mesh node
        """
        ...

    def create_mesh(self, *args: object, **kwargs: object) -> Node3dInput:
        """A `Mesh3d.create` request.

        Returns:
            A new 3D mesh node
        """
        options = args[0] if args and isinstance(args[0], Mesh3dCreateOptions) else Mesh3dCreateOptions(*args, **kwargs)
        return self._api.create_mesh(Mesh3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_node(self) -> Node3dInput:
        """A `Node3d.create` request: an empty group node.

        Returns:
            A new 3D node
        """
        ...

    @overload
    def create_node(self, layer: Optional[OsbLayer]) -> Node3dInput:
        """A `Node3d.create` request: an empty group node.

        Args:
            layer: The osu! layer this node writes to.

        Returns:
            A new 3D node
        """
        ...

    @overload
    def create_node(self, layer: Optional[OsbLayer], name: Optional[str]) -> Node3dInput:
        """A `Node3d.create` request: an empty group node.

        Args:
            layer: The osu! layer this node writes to.
            name: A label for debugging.

        Returns:
            A new 3D node
        """
        ...

    @overload
    def create_node(self, options: Node3dCreateOptions) -> Node3dInput:
        """A `Node3d.create` request: an empty group node.

        Args:
            options: A `Node3d.create` request: an empty group node.

        Returns:
            A new 3D node
        """
        ...

    def create_node(self, *args: object, **kwargs: object) -> Node3dInput:
        """A `Node3d.create` request: an empty group node.

        Returns:
            A new 3D node
        """
        options = args[0] if args and isinstance(args[0], Node3dCreateOptions) else Node3dCreateOptions(*args, **kwargs)
        return self._api.create_node(Node3dCreateRequest(**to_kwargs(options)))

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
    def create_triangle(self, texturePath: str) -> Node3dInput:
        """A `Triangle3d.create` request.

        Args:
            texturePath: The triangle texture path.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """A `Triangle3d.create` request.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[int]) -> Node3dInput:
        """A `Triangle3d.create` request.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin id (`0..8`).

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create_triangle(self, options: Triangle3dCreateOptions) -> Node3dInput:
        """A `Triangle3d.create` request.

        Args:
            options: A `Triangle3d.create` request.

        Returns:
            A new 3D triangle node
        """
        ...

    def create_triangle(self, *args: object, **kwargs: object) -> Node3dInput:
        """A `Triangle3d.create` request.

        Returns:
            A new 3D triangle node
        """
        options = args[0] if args and isinstance(args[0], Triangle3dCreateOptions) else Triangle3dCreateOptions(*args, **kwargs)
        return self._api.create_triangle(Triangle3dCreateRequest(**to_kwargs(options)))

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
