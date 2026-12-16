from __future__ import annotations

from ....api.scene2d_api import Scene2dAPI
from ....models.active_item_result import ActiveItemResult
from ....models.camera2d import Camera2d
from ....models.line2d_create_request import Line2dCreateRequest
from ....models.mesh2d_create_request import Mesh2dCreateRequest
from ....models.node2d import Node2d
from ....models.osb_layer import OsbLayer
from ....models.osb_origin import OsbOrigin
from ....models.scene2d import Scene2d
from ....models.scene2d_active_camera_request import Scene2dActiveCameraRequest
from ....models.scene2d_add_camera_request import Scene2dAddCameraRequest
from ....models.scene2d_add_child_request import Scene2dAddChildRequest
from ....models.scene2d_add_timeline_request import Scene2dAddTimelineRequest
from ....models.scene2d_create_node_request import Scene2dCreateNodeRequest
from ....models.scene2d_generate_request import Scene2dGenerateRequest
from ....models.scene2d_time_range_request import Scene2dTimeRangeRequest
from ....models.scene2d_time_range_result import Scene2dTimeRangeResult
from ....models.sprite2d_create_request import Sprite2dCreateRequest
from ....models.storyboard import Storyboard
from ....models.timeline_context import TimelineContext
from ....models.triangle2d_create_request import Triangle2dCreateRequest
from ...options import Line2dCreateOptions, Mesh2dCreateOptions, Scene2dActiveCameraOptions, Scene2dAddCameraOptions, Scene2dAddChildOptions, Scene2dAddTimelineOptions, Scene2dCreateNodeOptions, Scene2dGenerateOptions, Scene2dTimeRangeOptions, Sprite2dCreateOptions, Triangle2dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Scene2d:
    """The stateless osb_client `Scene2d` base client."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Scene2d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Scene2dAPI:
        """Returns the generated `Scene2d` API bound to the stateless native bridge."""
        return Scene2dAPI(cls._configuration())

    @overload
    @classmethod
    def active_camera(cls, scene: Scene2d) -> ActiveItemResult:
        """Select a 2D scene's active camera: the active-command camera with the largest index.

        Args:
            scene: The scene to inspect.

        Returns:
            The active 2D scene camera selection
        """
        ...

    @overload
    @classmethod
    def active_camera(cls, scene: Scene2d, time: Optional[float]) -> ActiveItemResult:
        """Select a 2D scene's active camera: the active-command camera with the largest index.

        Args:
            scene: The scene to inspect.
            time: The query time in milliseconds (any time when omitted).

        Returns:
            The active 2D scene camera selection
        """
        ...

    @overload
    @classmethod
    def active_camera(cls, options: Scene2dActiveCameraOptions) -> ActiveItemResult:
        """Select a 2D scene's active camera: the active-command camera with the largest index.

        Args:
            options: Wire request for `Scene2d.activeCamera` with its payload fields.

        Returns:
            The active 2D scene camera selection
        """
        ...

    @classmethod
    def active_camera(cls, *args: object, **kwargs: object) -> ActiveItemResult:
        """Select a 2D scene's active camera: the active-command camera with the largest index.

        Returns:
            The active 2D scene camera selection
        """
        options = args[0] if args and isinstance(args[0], Scene2dActiveCameraOptions) else Scene2dActiveCameraOptions(*args, **kwargs)
        return cls._api().active_camera(Scene2dActiveCameraRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_camera(cls, camera: Camera2d, scene: Scene2d) -> Scene2d:
        """Add a 2D camera node to a scene and return the updated scene.

        Args:
            camera: The camera to add.
            scene: The scene to update.

        Returns:
            The scene with the camera added
        """
        ...

    @overload
    @classmethod
    def add_camera(cls, options: Scene2dAddCameraOptions) -> Scene2d:
        """Add a 2D camera node to a scene and return the updated scene.

        Args:
            options: Wire request for `Scene2d.addCamera` with its payload fields.

        Returns:
            The scene with the camera added
        """
        ...

    @classmethod
    def add_camera(cls, *args: object, **kwargs: object) -> Scene2d:
        """Add a 2D camera node to a scene and return the updated scene.

        Returns:
            The scene with the camera added
        """
        options = args[0] if args and isinstance(args[0], Scene2dAddCameraOptions) else Scene2dAddCameraOptions(*args, **kwargs)
        return cls._api().add_camera(Scene2dAddCameraRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_child(cls, child: Node2d, scene: Scene2d) -> Scene2d:
        """Append a child node to a 2D scene and return the updated scene.

        Args:
            child: The node to append.
            scene: The scene to update.

        Returns:
            The updated scene
        """
        ...

    @overload
    @classmethod
    def add_child(cls, options: Scene2dAddChildOptions) -> Scene2d:
        """Append a child node to a 2D scene and return the updated scene.

        Args:
            options: A `Scene2d.addChild` request: append a node to a scene's root.

        Returns:
            The updated scene
        """
        ...

    @classmethod
    def add_child(cls, *args: object, **kwargs: object) -> Scene2d:
        """Append a child node to a 2D scene and return the updated scene.

        Returns:
            The updated scene
        """
        options = args[0] if args and isinstance(args[0], Scene2dAddChildOptions) else Scene2dAddChildOptions(*args, **kwargs)
        return cls._api().add_child(Scene2dAddChildRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_timeline(cls, scene: Scene2d, timeline: TimelineContext) -> Scene2d:
        """Add a timeline context to a 2D scene and return the updated scene.

        Args:
            scene: The scene to update.
            timeline: The timeline to add.

        Returns:
            The scene with the timeline added
        """
        ...

    @overload
    @classmethod
    def add_timeline(cls, options: Scene2dAddTimelineOptions) -> Scene2d:
        """Add a timeline context to a 2D scene and return the updated scene.

        Args:
            options: Wire request for `Scene2d.addTimeline` with its payload fields.

        Returns:
            The scene with the timeline added
        """
        ...

    @classmethod
    def add_timeline(cls, *args: object, **kwargs: object) -> Scene2d:
        """Add a timeline context to a 2D scene and return the updated scene.

        Returns:
            The scene with the timeline added
        """
        options = args[0] if args and isinstance(args[0], Scene2dAddTimelineOptions) else Scene2dAddTimelineOptions(*args, **kwargs)
        return cls._api().add_timeline(Scene2dAddTimelineRequest(**to_kwargs(options)))

    @classmethod
    def create_camera(cls) -> Camera2d:
        """Create an empty 2D camera value for a 2D scene.

        Returns:
            A new 2D camera value
        """
        return cls._api().create_camera()

    @overload
    @classmethod
    def create_line(cls, texturePath: str) -> Node2d:
        """Create a 2D line node value referencing a line texture.

        Args:
            texturePath: The line texture path.

        Returns:
            A new 2D line node
        """
        ...

    @overload
    @classmethod
    def create_line(cls, texturePath: str, bitmapSize: Optional[List[float]]) -> Node2d:
        """Create a 2D line node value referencing a line texture.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 2D line node
        """
        ...

    @overload
    @classmethod
    def create_line(cls, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin]) -> Node2d:
        """Create a 2D line node value referencing a line texture.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin.

        Returns:
            A new 2D line node
        """
        ...

    @overload
    @classmethod
    def create_line(cls, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin], name: Optional[str]) -> Node2d:
        """Create a 2D line node value referencing a line texture.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin.
            name: An optional line node name for generator lookups.

        Returns:
            A new 2D line node
        """
        ...

    @overload
    @classmethod
    def create_line(cls, options: Line2dCreateOptions) -> Node2d:
        """Create a 2D line node value referencing a line texture.

        Args:
            options: Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            A new 2D line node
        """
        ...

    @classmethod
    def create_line(cls, *args: object, **kwargs: object) -> Node2d:
        """Create a 2D line node value referencing a line texture.

        Returns:
            A new 2D line node
        """
        options = args[0] if args and isinstance(args[0], Line2dCreateOptions) else Line2dCreateOptions(*args, **kwargs)
        return cls._api().create_line(Line2dCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_mesh(cls) -> Node2d:
        """Create a 2D mesh node value with an optional texture, origin and bitmap size.

        Returns:
            A new 2D mesh node
        """
        ...

    @overload
    @classmethod
    def create_mesh(cls, bitmapSize: Optional[List[float]]) -> Node2d:
        """Create a 2D mesh node value with an optional texture, origin and bitmap size.

        Args:
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 2D mesh node
        """
        ...

    @overload
    @classmethod
    def create_mesh(cls, bitmapSize: Optional[List[float]], name: Optional[str]) -> Node2d:
        """Create a 2D mesh node value with an optional texture, origin and bitmap size.

        Args:
            bitmapSize: The texture size used for scale conversion.
            name: A label for debugging.

        Returns:
            A new 2D mesh node
        """
        ...

    @overload
    @classmethod
    def create_mesh(cls, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[OsbOrigin]) -> Node2d:
        """Create a 2D mesh node value with an optional texture, origin and bitmap size.

        Args:
            bitmapSize: The texture size used for scale conversion.
            name: A label for debugging.
            origin: The texture anchor origin.

        Returns:
            A new 2D mesh node
        """
        ...

    @overload
    @classmethod
    def create_mesh(cls, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[OsbOrigin], texturePath: Optional[str]) -> Node2d:
        """Create a 2D mesh node value with an optional texture, origin and bitmap size.

        Args:
            bitmapSize: The texture size used for scale conversion.
            name: A label for debugging.
            origin: The texture anchor origin.
            texturePath: The default texture path.

        Returns:
            A new 2D mesh node
        """
        ...

    @overload
    @classmethod
    def create_mesh(cls, options: Mesh2dCreateOptions) -> Node2d:
        """Create a 2D mesh node value with an optional texture, origin and bitmap size.

        Args:
            options: Create a 2D mesh node with optional texture, origin and bitmap size.

        Returns:
            A new 2D mesh node
        """
        ...

    @classmethod
    def create_mesh(cls, *args: object, **kwargs: object) -> Node2d:
        """Create a 2D mesh node value with an optional texture, origin and bitmap size.

        Returns:
            A new 2D mesh node
        """
        options = args[0] if args and isinstance(args[0], Mesh2dCreateOptions) else Mesh2dCreateOptions(*args, **kwargs)
        return cls._api().create_mesh(Mesh2dCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_node(cls) -> Node2d:
        """Create a 2D group node for a scene with an optional layer and name.

        Returns:
            A new group node
        """
        ...

    @overload
    @classmethod
    def create_node(cls, layer: Optional[OsbLayer]) -> Node2d:
        """Create a 2D group node for a scene with an optional layer and name.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.

        Returns:
            A new group node
        """
        ...

    @overload
    @classmethod
    def create_node(cls, layer: Optional[OsbLayer], name: Optional[str]) -> Node2d:
        """Create a 2D group node for a scene with an optional layer and name.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.
            name: A label for debugging.

        Returns:
            A new group node
        """
        ...

    @overload
    @classmethod
    def create_node(cls, options: Scene2dCreateNodeOptions) -> Node2d:
        """Create a 2D group node for a scene with an optional layer and name.

        Args:
            options: A `Scene2d.createNode` request: an empty group node.

        Returns:
            A new group node
        """
        ...

    @classmethod
    def create_node(cls, *args: object, **kwargs: object) -> Node2d:
        """Create a 2D group node for a scene with an optional layer and name.

        Returns:
            A new group node
        """
        options = args[0] if args and isinstance(args[0], Scene2dCreateNodeOptions) else Scene2dCreateNodeOptions(*args, **kwargs)
        return cls._api().create_node(Scene2dCreateNodeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_sprite(cls, texturePath: str) -> Node2d:
        """Create a 2D sprite node value with a texture path, origin and optional name.

        Args:
            texturePath: The sprite texture path.

        Returns:
            A new 2D sprite node
        """
        ...

    @overload
    @classmethod
    def create_sprite(cls, texturePath: str, additive: Optional[bool]) -> Node2d:
        """Create a 2D sprite node value with a texture path, origin and optional name.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.

        Returns:
            A new 2D sprite node
        """
        ...

    @overload
    @classmethod
    def create_sprite(cls, texturePath: str, additive: Optional[bool], name: Optional[str]) -> Node2d:
        """Create a 2D sprite node value with a texture path, origin and optional name.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            name: An optional sprite node name for generator lookups.

        Returns:
            A new 2D sprite node
        """
        ...

    @overload
    @classmethod
    def create_sprite(cls, texturePath: str, additive: Optional[bool], name: Optional[str], origin: Optional[OsbOrigin]) -> Node2d:
        """Create a 2D sprite node value with a texture path, origin and optional name.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            name: An optional sprite node name for generator lookups.
            origin: The 2D anchor origin.

        Returns:
            A new 2D sprite node
        """
        ...

    @overload
    @classmethod
    def create_sprite(cls, options: Sprite2dCreateOptions) -> Node2d:
        """Create a 2D sprite node value with a texture path, origin and optional name.

        Args:
            options: Create a 2D sprite node value.

        Returns:
            A new 2D sprite node
        """
        ...

    @classmethod
    def create_sprite(cls, *args: object, **kwargs: object) -> Node2d:
        """Create a 2D sprite node value with a texture path, origin and optional name.

        Returns:
            A new 2D sprite node
        """
        options = args[0] if args and isinstance(args[0], Sprite2dCreateOptions) else Sprite2dCreateOptions(*args, **kwargs)
        return cls._api().create_sprite(Sprite2dCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_triangle(cls, texturePath: str) -> Node2d:
        """Create a 2D triangle node value referencing a triangle texture.

        Args:
            texturePath: The triangle texture path.

        Returns:
            A new 2D triangle node
        """
        ...

    @overload
    @classmethod
    def create_triangle(cls, texturePath: str, bitmapSize: Optional[List[float]]) -> Node2d:
        """Create a 2D triangle node value referencing a triangle texture.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 2D triangle node
        """
        ...

    @overload
    @classmethod
    def create_triangle(cls, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin]) -> Node2d:
        """Create a 2D triangle node value referencing a triangle texture.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin.

        Returns:
            A new 2D triangle node
        """
        ...

    @overload
    @classmethod
    def create_triangle(cls, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin], name: Optional[str]) -> Node2d:
        """Create a 2D triangle node value referencing a triangle texture.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin.
            name: An optional triangle node name for generator lookups.

        Returns:
            A new 2D triangle node
        """
        ...

    @overload
    @classmethod
    def create_triangle(cls, options: Triangle2dCreateOptions) -> Node2d:
        """Create a 2D triangle node value referencing a triangle texture.

        Args:
            options: Create a 2D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 2D triangle node
        """
        ...

    @classmethod
    def create_triangle(cls, *args: object, **kwargs: object) -> Node2d:
        """Create a 2D triangle node value referencing a triangle texture.

        Returns:
            A new 2D triangle node
        """
        options = args[0] if args and isinstance(args[0], Triangle2dCreateOptions) else Triangle2dCreateOptions(*args, **kwargs)
        return cls._api().create_triangle(Triangle2dCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def generate(cls, input: Scene2d) -> Storyboard:
        """Bake a 2D scene of animated nodes into a storyboard model.

        Args:
            input: The 2D scene.

        Returns:
            The baked 2D storyboard
        """
        ...

    @overload
    @classmethod
    def generate(cls, options: Scene2dGenerateOptions) -> Storyboard:
        """Bake a 2D scene of animated nodes into a storyboard model.

        Args:
            options: A `Scene2d.generate` request: a plain 2D scene.

        Returns:
            The baked 2D storyboard
        """
        ...

    @classmethod
    def generate(cls, *args: object, **kwargs: object) -> Storyboard:
        """Bake a 2D scene of animated nodes into a storyboard model.

        Returns:
            The baked 2D storyboard
        """
        options = args[0] if args and isinstance(args[0], Scene2dGenerateOptions) else Scene2dGenerateOptions(*args, **kwargs)
        return cls._api().generate(Scene2dGenerateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def time_range(cls, scene: Scene2d) -> Scene2dTimeRangeResult:
        """Return the 2D scene's keyframed time span.

        Args:
            scene: The scene to inspect.

        Returns:
            The scene's keyframed span
        """
        ...

    @overload
    @classmethod
    def time_range(cls, options: Scene2dTimeRangeOptions) -> Scene2dTimeRangeResult:
        """Return the 2D scene's keyframed time span.

        Args:
            options: A `Scene2d.timeRange` request: read a scene's keyframed span.

        Returns:
            The scene's keyframed span
        """
        ...

    @classmethod
    def time_range(cls, *args: object, **kwargs: object) -> Scene2dTimeRangeResult:
        """Return the 2D scene's keyframed time span.

        Returns:
            The scene's keyframed span
        """
        options = args[0] if args and isinstance(args[0], Scene2dTimeRangeOptions) else Scene2dTimeRangeOptions(*args, **kwargs)
        return cls._api().time_range(Scene2dTimeRangeRequest(**to_kwargs(options)))
