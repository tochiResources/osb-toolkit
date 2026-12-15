from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.scene3d_api import Scene3dAPI
from ....models.active_item_result import ActiveItemResult
from ....models.baked_storyboard import BakedStoryboard
from ....models.camera3d_create_request import Camera3dCreateRequest
from ....models.camera3d_input import Camera3dInput
from ....models.camera3d_kind import Camera3dKind
from ....models.line3d_create_request import Line3dCreateRequest
from ....models.mesh3d_create_request import Mesh3dCreateRequest
from ....models.node3d_create_request import Node3dCreateRequest
from ....models.node3d_input import Node3dInput
from ....models.osb_layer import OsbLayer
from ....models.scene3d_active_camera_request import Scene3dActiveCameraRequest
from ....models.scene3d_add_camera_request import Scene3dAddCameraRequest
from ....models.scene3d_add_child_request import Scene3dAddChildRequest
from ....models.scene3d_add_timeline_request import Scene3dAddTimelineRequest
from ....models.scene3d_generate_request import Scene3dGenerateRequest
from ....models.scene3d_input import Scene3dInput
from ....models.scene3d_time_range_request import Scene3dTimeRangeRequest
from ....models.scene3d_time_range_result import Scene3dTimeRangeResult
from ....models.timeline_context_input import TimelineContextInput
from ....models.triangle3d_create_request import Triangle3dCreateRequest
from ....client_support import Disposable
from ...options import Camera3dCreateOptions, Line3dCreateOptions, Mesh3dCreateOptions, Node3dCreateOptions, Scene3dActiveCameraOptions, Scene3dAddCameraOptions, Scene3dAddChildOptions, Scene3dAddTimelineOptions, Scene3dGenerateOptions, Scene3dTimeRangeOptions, Triangle3dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Scene3d(Disposable, ABC):
    """The osb_client `Scene3d` abstract base client."""

    def __init__(self, api: Scene3dAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api
        self._client_closed = False
        self._client_lease = None

    def close(self) -> None:
        """Releases this client's native bridge, if it owns one."""
        if self._client_closed:
            return
        self._client_closed = True
        lease = getattr(self, "_client_lease", None)
        if lease is not None:
            lease.close()

    def dispose(self) -> None:
        """Disposes this client. Alias for :meth:`close`."""
        self.close()

    @property
    def closed(self) -> bool:
        """Whether this client has been closed."""
        return self._client_closed

    def __enter__(self) -> "Scene3d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def active_camera(self, scene: Scene3dInput) -> ActiveItemResult:
        """Select a 3D scene's active camera: the active-command camera with the largest index.

        Args:
            scene: The scene to inspect.

        Returns:
            The active 3D scene camera selection
        """
        ...

    @overload
    def active_camera(self, scene: Scene3dInput, time: Optional[float]) -> ActiveItemResult:
        """Select a 3D scene's active camera: the active-command camera with the largest index.

        Args:
            scene: The scene to inspect.
            time: The query time in milliseconds (any time when omitted).

        Returns:
            The active 3D scene camera selection
        """
        ...

    @overload
    def active_camera(self, options: Scene3dActiveCameraOptions) -> ActiveItemResult:
        """Select a 3D scene's active camera: the active-command camera with the largest index.

        Args:
            options: Wire request for `Scene3d.activeCamera` with its payload fields.

        Returns:
            The active 3D scene camera selection
        """
        ...

    def active_camera(self, *args: object, **kwargs: object) -> ActiveItemResult:
        """Select a 3D scene's active camera: the active-command camera with the largest index.

        Returns:
            The active 3D scene camera selection
        """
        options = args[0] if args and isinstance(args[0], Scene3dActiveCameraOptions) else Scene3dActiveCameraOptions(*args, **kwargs)
        return self._api.active_camera(Scene3dActiveCameraRequest(**to_kwargs(options)))

    @overload
    def add_camera(self, camera: Camera3dInput, scene: Scene3dInput) -> Scene3dInput:
        """Add a 3D camera node to a scene and return the updated scene.

        Args:
            camera: The camera to add.
            scene: The scene to update.

        Returns:
            The scene with the camera added
        """
        ...

    @overload
    def add_camera(self, options: Scene3dAddCameraOptions) -> Scene3dInput:
        """Add a 3D camera node to a scene and return the updated scene.

        Args:
            options: Wire request for `Scene3d.addCamera` with its payload fields.

        Returns:
            The scene with the camera added
        """
        ...

    def add_camera(self, *args: object, **kwargs: object) -> Scene3dInput:
        """Add a 3D camera node to a scene and return the updated scene.

        Returns:
            The scene with the camera added
        """
        options = args[0] if args and isinstance(args[0], Scene3dAddCameraOptions) else Scene3dAddCameraOptions(*args, **kwargs)
        return self._api.add_camera(Scene3dAddCameraRequest(**to_kwargs(options)))

    @overload
    def add_child(self, child: Node3dInput, scene: Scene3dInput) -> Scene3dInput:
        """Append a child node to a 3D scene and return the updated scene.

        Args:
            child: The node to append.
            scene: The scene to update.

        Returns:
            The updated scene
        """
        ...

    @overload
    def add_child(self, options: Scene3dAddChildOptions) -> Scene3dInput:
        """Append a child node to a 3D scene and return the updated scene.

        Args:
            options: A `Scene3d.addChild` request: append a node to a scene's root list.

        Returns:
            The updated scene
        """
        ...

    def add_child(self, *args: object, **kwargs: object) -> Scene3dInput:
        """Append a child node to a 3D scene and return the updated scene.

        Returns:
            The updated scene
        """
        options = args[0] if args and isinstance(args[0], Scene3dAddChildOptions) else Scene3dAddChildOptions(*args, **kwargs)
        return self._api.add_child(Scene3dAddChildRequest(**to_kwargs(options)))

    @overload
    def add_timeline(self, scene: Scene3dInput, timeline: TimelineContextInput) -> Scene3dInput:
        """Add a timeline context to a 3D scene and return the updated scene.

        Args:
            scene: The scene to update.
            timeline: The timeline to add.

        Returns:
            The scene with the timeline added
        """
        ...

    @overload
    def add_timeline(self, options: Scene3dAddTimelineOptions) -> Scene3dInput:
        """Add a timeline context to a 3D scene and return the updated scene.

        Args:
            options: Wire request for `Scene3d.addTimeline` with its payload fields.

        Returns:
            The scene with the timeline added
        """
        ...

    def add_timeline(self, *args: object, **kwargs: object) -> Scene3dInput:
        """Add a timeline context to a 3D scene and return the updated scene.

        Returns:
            The scene with the timeline added
        """
        options = args[0] if args and isinstance(args[0], Scene3dAddTimelineOptions) else Scene3dAddTimelineOptions(*args, **kwargs)
        return self._api.add_timeline(Scene3dAddTimelineRequest(**to_kwargs(options)))

    @overload
    def create_camera(self) -> Camera3dInput:
        """Create an empty 3D camera value of the requested kind.

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    def create_camera(self, kind: Optional[Camera3dKind]) -> Camera3dInput:
        """Create an empty 3D camera value of the requested kind.

        Args:
            kind: The camera projection (default perspective).

        Returns:
            A new 3D camera value
        """
        ...

    @overload
    def create_camera(self, options: Camera3dCreateOptions) -> Camera3dInput:
        """Create an empty 3D camera value of the requested kind.

        Args:
            options: Create an empty 3D camera value of the requested kind.

        Returns:
            A new 3D camera value
        """
        ...

    def create_camera(self, *args: object, **kwargs: object) -> Camera3dInput:
        """Create an empty 3D camera value of the requested kind.

        Returns:
            A new 3D camera value
        """
        options = args[0] if args and isinstance(args[0], Camera3dCreateOptions) else Camera3dCreateOptions(*args, **kwargs)
        return self._api.create_camera(Camera3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_line(self, texturePath: str) -> Node3dInput:
        """Create a 3D line node for a scene with optional thickness and bitmap size.

        Args:
            texturePath: The line texture path.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """Create a 3D line node for a scene with optional thickness and bitmap size.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D line node
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str]) -> Node3dInput:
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
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[int]) -> Node3dInput:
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
    def create_line(self, options: Line3dCreateOptions) -> Node3dInput:
        """Create a 3D line node for a scene with optional thickness and bitmap size.

        Args:
            options: Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            A new 3D line node
        """
        ...

    def create_line(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D line node for a scene with optional thickness and bitmap size.

        Returns:
            A new 3D line node
        """
        options = args[0] if args and isinstance(args[0], Line3dCreateOptions) else Line3dCreateOptions(*args, **kwargs)
        return self._api.create_line(Line3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_mesh(self) -> Node3dInput:
        """Create a 3D mesh node for a scene with optional texture and bitmap size.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    def create_mesh(self, name: Optional[str]) -> Node3dInput:
        """Create a 3D mesh node for a scene with optional texture and bitmap size.

        Args:
            name: A label for debugging.

        Returns:
            A new 3D mesh node
        """
        ...

    @overload
    def create_mesh(self, options: Mesh3dCreateOptions) -> Node3dInput:
        """Create a 3D mesh node for a scene with optional texture and bitmap size.

        Args:
            options: Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Returns:
            A new 3D mesh node
        """
        ...

    def create_mesh(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D mesh node for a scene with optional texture and bitmap size.

        Returns:
            A new 3D mesh node
        """
        options = args[0] if args and isinstance(args[0], Mesh3dCreateOptions) else Mesh3dCreateOptions(*args, **kwargs)
        return self._api.create_mesh(Mesh3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_node(self) -> Node3dInput:
        """Create an empty 3D group node for a scene with optional layer and name.

        Returns:
            A new 3D node
        """
        ...

    @overload
    def create_node(self, layer: Optional[OsbLayer]) -> Node3dInput:
        """Create an empty 3D group node for a scene with optional layer and name.

        Args:
            layer: The osu! layer this node writes to.

        Returns:
            A new 3D node
        """
        ...

    @overload
    def create_node(self, layer: Optional[OsbLayer], name: Optional[str]) -> Node3dInput:
        """Create an empty 3D group node for a scene with optional layer and name.

        Args:
            layer: The osu! layer this node writes to.
            name: A label for debugging.

        Returns:
            A new 3D node
        """
        ...

    @overload
    def create_node(self, options: Node3dCreateOptions) -> Node3dInput:
        """Create an empty 3D group node for a scene with optional layer and name.

        Args:
            options: A `Node3d.create` request: an empty group node.

        Returns:
            A new 3D node
        """
        ...

    def create_node(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create an empty 3D group node for a scene with optional layer and name.

        Returns:
            A new 3D node
        """
        options = args[0] if args and isinstance(args[0], Node3dCreateOptions) else Node3dCreateOptions(*args, **kwargs)
        return self._api.create_node(Node3dCreateRequest(**to_kwargs(options)))

    @overload
    def create_triangle(self, texturePath: str) -> Node3dInput:
        """Create a 3D triangle node for a scene with a texture path and optional origin.

        Args:
            texturePath: The triangle texture path.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Node3dInput:
        """Create a 3D triangle node for a scene with a texture path and optional origin.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            A new 3D triangle node
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str]) -> Node3dInput:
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
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[int]) -> Node3dInput:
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
    def create_triangle(self, options: Triangle3dCreateOptions) -> Node3dInput:
        """Create a 3D triangle node for a scene with a texture path and optional origin.

        Args:
            options: Create a 3D triangle node with optional texture, origin and bitmap size.

        Returns:
            A new 3D triangle node
        """
        ...

    def create_triangle(self, *args: object, **kwargs: object) -> Node3dInput:
        """Create a 3D triangle node for a scene with a texture path and optional origin.

        Returns:
            A new 3D triangle node
        """
        options = args[0] if args and isinstance(args[0], Triangle3dCreateOptions) else Triangle3dCreateOptions(*args, **kwargs)
        return self._api.create_triangle(Triangle3dCreateRequest(**to_kwargs(options)))

    @overload
    def generate(self, input: Scene3dInput) -> BakedStoryboard:
        """Bake a 3D scene into a storyboard model with resolved command spans.

        Args:
            input: The 3D scene.

        Returns:
            Baked command spans
        """
        ...

    @overload
    def generate(self, options: Scene3dGenerateOptions) -> BakedStoryboard:
        """Bake a 3D scene into a storyboard model with resolved command spans.

        Args:
            options: A `Scene3d.generate` request: a plain 3D scene.

        Returns:
            Baked command spans
        """
        ...

    def generate(self, *args: object, **kwargs: object) -> BakedStoryboard:
        """Bake a 3D scene into a storyboard model with resolved command spans.

        Returns:
            Baked command spans
        """
        options = args[0] if args and isinstance(args[0], Scene3dGenerateOptions) else Scene3dGenerateOptions(*args, **kwargs)
        return self._api.generate(Scene3dGenerateRequest(**to_kwargs(options)))

    @overload
    def time_range(self, scene: Scene3dInput) -> Scene3dTimeRangeResult:
        """Return the 3D scene's keyframed time span.

        Args:
            scene: The scene to inspect.

        Returns:
            The scene's keyframed span
        """
        ...

    @overload
    def time_range(self, options: Scene3dTimeRangeOptions) -> Scene3dTimeRangeResult:
        """Return the 3D scene's keyframed time span.

        Args:
            options: A `Scene3d.timeRange` request: read a scene's keyframed span.

        Returns:
            The scene's keyframed span
        """
        ...

    def time_range(self, *args: object, **kwargs: object) -> Scene3dTimeRangeResult:
        """Return the 3D scene's keyframed time span.

        Returns:
            The scene's keyframed span
        """
        options = args[0] if args and isinstance(args[0], Scene3dTimeRangeOptions) else Scene3dTimeRangeOptions(*args, **kwargs)
        return self._api.time_range(Scene3dTimeRangeRequest(**to_kwargs(options)))
