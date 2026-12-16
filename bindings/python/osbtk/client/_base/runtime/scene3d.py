from __future__ import annotations

from ....api.scene3d_api import Scene3dAPI
from ....models.active_item_result import ActiveItemResult
from ....models.baked_storyboard import BakedStoryboard
from ....models.camera3d import Camera3d
from ....models.camera3d_create_request import Camera3dCreateRequest
from ....models.camera3d_kind import Camera3dKind
from ....models.line3d_create_request import Line3dCreateRequest
from ....models.mesh3d_create_request import Mesh3dCreateRequest
from ....models.node3d import Node3d
from ....models.node3d_create_request import Node3dCreateRequest
from ....models.osb_layer import OsbLayer
from ....models.scene3d import Scene3d
from ....models.scene3d_active_camera_request import Scene3dActiveCameraRequest
from ....models.scene3d_add_camera_request import Scene3dAddCameraRequest
from ....models.scene3d_add_child_request import Scene3dAddChildRequest
from ....models.scene3d_add_timeline_request import Scene3dAddTimelineRequest
from ....models.scene3d_generate_request import Scene3dGenerateRequest
from ....models.scene3d_time_range_request import Scene3dTimeRangeRequest
from ....models.scene3d_time_range_result import Scene3dTimeRangeResult
from ....models.sprite3d_create_request import Sprite3dCreateRequest
from ....models.timeline_context import TimelineContext
from ....models.triangle3d_create_request import Triangle3dCreateRequest
from ...options import Camera3dCreateOptions, Line3dCreateOptions, Mesh3dCreateOptions, Node3dCreateOptions, Scene3dActiveCameraOptions, Scene3dAddCameraOptions, Scene3dAddChildOptions, Scene3dAddTimelineOptions, Scene3dGenerateOptions, Scene3dTimeRangeOptions, Sprite3dCreateOptions, Triangle3dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Scene3d:
    """The stateless osb_client `Scene3d` base client."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Scene3d` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> Scene3dAPI:
        """Returns the generated `Scene3d` API bound to the stateless native bridge."""
        return Scene3dAPI(cls._configuration())

    @overload
    @classmethod
    def active_camera(cls, scene: Scene3d) -> ActiveItemResult:
        """Select a 3D scene's active camera: the active-command camera with the largest index.

        Args:
            scene: The scene to inspect.

        Returns:
            The active 3D scene camera selection
        """
        ...

    @overload
    @classmethod
    def active_camera(cls, scene: Scene3d, time: Optional[float]) -> ActiveItemResult:
        """Select a 3D scene's active camera: the active-command camera with the largest index.

        Args:
            scene: The scene to inspect.
            time: The query time in milliseconds (any time when omitted).

        Returns:
            The active 3D scene camera selection
        """
        ...

    @overload
    @classmethod
    def active_camera(cls, options: Scene3dActiveCameraOptions) -> ActiveItemResult:
        """Select a 3D scene's active camera: the active-command camera with the largest index.

        Args:
            options: Wire request for `Scene3d.activeCamera` with its payload fields.

        Returns:
            The active 3D scene camera selection
        """
        ...

    @classmethod
    def active_camera(cls, *args: object, **kwargs: object) -> ActiveItemResult:
        """Select a 3D scene's active camera: the active-command camera with the largest index.

        Returns:
            The active 3D scene camera selection
        """
        options = args[0] if args and isinstance(args[0], Scene3dActiveCameraOptions) else Scene3dActiveCameraOptions(*args, **kwargs)
        return cls._api().active_camera(Scene3dActiveCameraRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_camera(cls, camera: Camera3d, scene: Scene3d) -> Scene3d:
        """Add a 3D camera node to a scene and return the updated scene.

        Args:
            camera: The camera to add.
            scene: The scene to update.

        Returns:
            The scene with the camera added
        """
        ...

    @overload
    @classmethod
    def add_camera(cls, options: Scene3dAddCameraOptions) -> Scene3d:
        """Add a 3D camera node to a scene and return the updated scene.

        Args:
            options: Wire request for `Scene3d.addCamera` with its payload fields.

        Returns:
            The scene with the camera added
        """
        ...

    @classmethod
    def add_camera(cls, *args: object, **kwargs: object) -> Scene3d:
        """Add a 3D camera node to a scene and return the updated scene.

        Returns:
            The scene with the camera added
        """
        options = args[0] if args and isinstance(args[0], Scene3dAddCameraOptions) else Scene3dAddCameraOptions(*args, **kwargs)
        return cls._api().add_camera(Scene3dAddCameraRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_child(cls, child: Node3d, scene: Scene3d) -> Scene3d:
        """Append a child node to a 3D scene and return the updated scene.

        Args:
            child: The node to append.
            scene: The scene to update.

        Returns:
            The updated scene
        """
        ...

    @overload
    @classmethod
    def add_child(cls, options: Scene3dAddChildOptions) -> Scene3d:
        """Append a child node to a 3D scene and return the updated scene.

        Args:
            options: A `Scene3d.addChild` request: append a node to a scene's root list.

        Returns:
            The updated scene
        """
        ...

    @classmethod
    def add_child(cls, *args: object, **kwargs: object) -> Scene3d:
        """Append a child node to a 3D scene and return the updated scene.

        Returns:
            The updated scene
        """
        options = args[0] if args and isinstance(args[0], Scene3dAddChildOptions) else Scene3dAddChildOptions(*args, **kwargs)
        return cls._api().add_child(Scene3dAddChildRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_timeline(cls, scene: Scene3d, timeline: TimelineContext) -> Scene3d:
        """Add a timeline context to a 3D scene and return the updated scene.

        Args:
            scene: The scene to update.
            timeline: The timeline to add.

        Returns:
            The scene with the timeline added
        """
        ...

    @overload
    @classmethod
    def add_timeline(cls, options: Scene3dAddTimelineOptions) -> Scene3d:
        """Add a timeline context to a 3D scene and return the updated scene.

        Args:
            options: Wire request for `Scene3d.addTimeline` with its payload fields.

        Returns:
            The scene with the timeline added
        """
        ...

    @classmethod
    def add_timeline(cls, *args: object, **kwargs: object) -> Scene3d:
        """Add a timeline context to a 3D scene and return the updated scene.

        Returns:
            The scene with the timeline added
        """
        options = args[0] if args and isinstance(args[0], Scene3dAddTimelineOptions) else Scene3dAddTimelineOptions(*args, **kwargs)
        return cls._api().add_timeline(Scene3dAddTimelineRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_camera(cls) -> Camera3d:
        """Create an empty 3D camera value of the requested kind.

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    @classmethod
    def create_camera(cls, kind: Optional[Camera3dKind]) -> Camera3d:
        """Create an empty 3D camera value of the requested kind.

        Args:
            kind: The camera projection (default perspective).

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    @classmethod
    def create_camera(cls, options: Camera3dCreateOptions) -> Camera3d:
        """Create an empty 3D camera value of the requested kind.

        Args:
            options: Create an empty 3D camera value of the requested kind.

        Returns:
            A new 3D camera value
        """
        ...

    @classmethod
    def create_camera(cls, *args: object, **kwargs: object) -> Camera3d:
        """Create an empty 3D camera value of the requested kind.

        Returns:
            A new 3D camera value
        """
        options = args[0] if args and isinstance(args[0], Camera3dCreateOptions) else Camera3dCreateOptions(*args, **kwargs)
        return cls._api().create_camera(Camera3dCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_line(cls, texturePath: str) -> Node3d:
        """Create a 3D line node for a scene with optional thickness and bitmap size.

        Args:
            texturePath: The line texture path.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    @classmethod
    def create_line(cls, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3d:
        """Create a 3D line node for a scene with optional thickness and bitmap size.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    @classmethod
    def create_line(cls, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str]) -> Node3d:
        """Create a 3D line node for a scene with optional thickness and bitmap size.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            name: An optional line node name for generator lookups.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    @classmethod
    def create_line(cls, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[int]) -> Node3d:
        """Create a 3D line node for a scene with optional thickness and bitmap size.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            name: An optional line node name for generator lookups.
            origin: The line anchor origin id (`0..8`).

        Returns:
            A new 3D line node
        """
        ...

    @overload
    @classmethod
    def create_line(cls, options: Line3dCreateOptions) -> Node3d:
        """Create a 3D line node for a scene with optional thickness and bitmap size.

        Args:
            options: Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            A new 3D line node
        """
        ...

    @classmethod
    def create_line(cls, *args: object, **kwargs: object) -> Node3d:
        """Create a 3D line node for a scene with optional thickness and bitmap size.

        Returns:
            A new 3D line node
        """
        options = args[0] if args and isinstance(args[0], Line3dCreateOptions) else Line3dCreateOptions(*args, **kwargs)
        return cls._api().create_line(Line3dCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_mesh(cls) -> Node3d:
        """Create a 3D mesh node for a scene with optional texture and bitmap size.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    @classmethod
    def create_mesh(cls, name: Optional[str]) -> Node3d:
        """Create a 3D mesh node for a scene with optional texture and bitmap size.

        Args:
            name: A label for debugging.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    @classmethod
    def create_mesh(cls, options: Mesh3dCreateOptions) -> Node3d:
        """Create a 3D mesh node for a scene with optional texture and bitmap size.

        Args:
            options: Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Returns:
            A new 3D mesh node
        """
        ...

    @classmethod
    def create_mesh(cls, *args: object, **kwargs: object) -> Node3d:
        """Create a 3D mesh node for a scene with optional texture and bitmap size.

        Returns:
            A new 3D mesh node
        """
        options = args[0] if args and isinstance(args[0], Mesh3dCreateOptions) else Mesh3dCreateOptions(*args, **kwargs)
        return cls._api().create_mesh(Mesh3dCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_node(cls) -> Node3d:
        """Create an empty 3D group node for a scene with optional layer and name.

        Returns:
            A new 3D node
        """
        ...

    @overload
    @classmethod
    def create_node(cls, layer: Optional[OsbLayer]) -> Node3d:
        """Create an empty 3D group node for a scene with optional layer and name.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.

        Returns:
            A new 3D node
        """
        ...

    @overload
    @classmethod
    def create_node(cls, layer: Optional[OsbLayer], name: Optional[str]) -> Node3d:
        """Create an empty 3D group node for a scene with optional layer and name.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.
            name: A label for debugging.

        Returns:
            A new 3D node
        """
        ...

    @overload
    @classmethod
    def create_node(cls, options: Node3dCreateOptions) -> Node3d:
        """Create an empty 3D group node for a scene with optional layer and name.

        Args:
            options: A `Node3d.create` request: an empty group node.

        Returns:
            A new 3D node
        """
        ...

    @classmethod
    def create_node(cls, *args: object, **kwargs: object) -> Node3d:
        """Create an empty 3D group node for a scene with optional layer and name.

        Returns:
            A new 3D node
        """
        options = args[0] if args and isinstance(args[0], Node3dCreateOptions) else Node3dCreateOptions(*args, **kwargs)
        return cls._api().create_node(Node3dCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_sprite(cls, texturePath: str) -> Node3d:
        """Create a 3D sprite node value with a texture path, origin and optional name.

        Args:
            texturePath: The sprite texture path.

        Returns:
            A new 3D sprite node
        """
        ...

    @overload
    @classmethod
    def create_sprite(cls, texturePath: str, additive: Optional[bool]) -> Node3d:
        """Create a 3D sprite node value with a texture path, origin and optional name.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.

        Returns:
            A new 3D sprite node
        """
        ...

    @overload
    @classmethod
    def create_sprite(cls, texturePath: str, additive: Optional[bool], name: Optional[str]) -> Node3d:
        """Create a 3D sprite node value with a texture path, origin and optional name.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            name: An optional sprite node name for generator lookups.

        Returns:
            A new 3D sprite node
        """
        ...

    @overload
    @classmethod
    def create_sprite(cls, texturePath: str, additive: Optional[bool], name: Optional[str], origin: Optional[int]) -> Node3d:
        """Create a 3D sprite node value with a texture path, origin and optional name.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            name: An optional sprite node name for generator lookups.
            origin: The 3D anchor origin id (`0..8`).

        Returns:
            A new 3D sprite node
        """
        ...

    @overload
    @classmethod
    def create_sprite(cls, options: Sprite3dCreateOptions) -> Node3d:
        """Create a 3D sprite node value with a texture path, origin and optional name.

        Args:
            options: Create a 3D sprite node value.

        Returns:
            A new 3D sprite node
        """
        ...

    @classmethod
    def create_sprite(cls, *args: object, **kwargs: object) -> Node3d:
        """Create a 3D sprite node value with a texture path, origin and optional name.

        Returns:
            A new 3D sprite node
        """
        options = args[0] if args and isinstance(args[0], Sprite3dCreateOptions) else Sprite3dCreateOptions(*args, **kwargs)
        return cls._api().create_sprite(Sprite3dCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create_triangle(cls, texturePath: str) -> Node3d:
        """Create a 3D triangle node for a scene with a texture path and optional origin.

        Args:
            texturePath: The triangle texture path.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    @classmethod
    def create_triangle(cls, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3d:
        """Create a 3D triangle node for a scene with a texture path and optional origin.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    @classmethod
    def create_triangle(cls, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str]) -> Node3d:
        """Create a 3D triangle node for a scene with a texture path and optional origin.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            name: An optional triangle node name for generator lookups.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    @classmethod
    def create_triangle(cls, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[int]) -> Node3d:
        """Create a 3D triangle node for a scene with a texture path and optional origin.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            name: An optional triangle node name for generator lookups.
            origin: The triangle anchor origin id (`0..8`).

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    @classmethod
    def create_triangle(cls, options: Triangle3dCreateOptions) -> Node3d:
        """Create a 3D triangle node for a scene with a texture path and optional origin.

        Args:
            options: Create a 3D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 3D triangle node
        """
        ...

    @classmethod
    def create_triangle(cls, *args: object, **kwargs: object) -> Node3d:
        """Create a 3D triangle node for a scene with a texture path and optional origin.

        Returns:
            A new 3D triangle node
        """
        options = args[0] if args and isinstance(args[0], Triangle3dCreateOptions) else Triangle3dCreateOptions(*args, **kwargs)
        return cls._api().create_triangle(Triangle3dCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def generate(cls, input: Scene3d) -> BakedStoryboard:
        """Bake a 3D scene into a storyboard model with resolved command spans.

        Args:
            input: The 3D scene.

        Returns:
            Baked command spans
        """
        ...

    @overload
    @classmethod
    def generate(cls, options: Scene3dGenerateOptions) -> BakedStoryboard:
        """Bake a 3D scene into a storyboard model with resolved command spans.

        Args:
            options: A `Scene3d.generate` request: a plain 3D scene.

        Returns:
            Baked command spans
        """
        ...

    @classmethod
    def generate(cls, *args: object, **kwargs: object) -> BakedStoryboard:
        """Bake a 3D scene into a storyboard model with resolved command spans.

        Returns:
            Baked command spans
        """
        options = args[0] if args and isinstance(args[0], Scene3dGenerateOptions) else Scene3dGenerateOptions(*args, **kwargs)
        return cls._api().generate(Scene3dGenerateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def time_range(cls, scene: Scene3d) -> Scene3dTimeRangeResult:
        """Return the 3D scene's keyframed time span.

        Args:
            scene: The scene to inspect.

        Returns:
            The scene's keyframed span
        """
        ...

    @overload
    @classmethod
    def time_range(cls, options: Scene3dTimeRangeOptions) -> Scene3dTimeRangeResult:
        """Return the 3D scene's keyframed time span.

        Args:
            options: A `Scene3d.timeRange` request: read a scene's keyframed span.

        Returns:
            The scene's keyframed span
        """
        ...

    @classmethod
    def time_range(cls, *args: object, **kwargs: object) -> Scene3dTimeRangeResult:
        """Return the 3D scene's keyframed time span.

        Returns:
            The scene's keyframed span
        """
        options = args[0] if args and isinstance(args[0], Scene3dTimeRangeOptions) else Scene3dTimeRangeOptions(*args, **kwargs)
        return cls._api().time_range(Scene3dTimeRangeRequest(**to_kwargs(options)))
