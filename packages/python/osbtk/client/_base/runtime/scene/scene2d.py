from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.scene2d_api import Scene2dAPI
from osbtk.client._base.runtime.storyboard.object2d import Object2d as Object2dBase
from osbtk.models.scene.camera3d_kind import Camera3dKind
from osbtk.models.keyframe.channel2d import Channel2d
from osbtk.models.color.color4 import Color4
from osbtk.models.api.storyboard.line2d_create_request import Line2dCreateRequest
from osbtk.models.api.storyboard.mesh2d_create_request import Mesh2dCreateRequest
from osbtk.models.storyboard.mesh_face import MeshFace
from osbtk.models.api.storyboard.node2d_create_request import Node2dCreateRequest
from osbtk.models.storyboard.object2d import Object2d
from osbtk.models.api.storyboard.object2d_configure_request import Object2dConfigureRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.core.osb_loop_type import OsbLoopType
from osbtk.models.core.osb_origin import OsbOrigin
from osbtk.models.api.storyboard.runtime_object_lookup_request import RuntimeObjectLookupRequest
from osbtk.models.scene.scene2d import Scene2d as Scene2dModel
from osbtk.models.api.scene.scene2d_add_timeline_request import Scene2dAddTimelineRequest
from osbtk.models.scene.scene2d_info import Scene2dInfo
from osbtk.models.api.scene.scene2d_request import Scene2dRequest
from osbtk.models.scene.scene2d_state import Scene2dState
from osbtk.models.api.scene.scene2d_state_request import Scene2dStateRequest
from osbtk.models.api.scene.scene_camera3d_create_request import SceneCamera3dCreateRequest
from osbtk.models.api.scene.scene_camera_create_request import SceneCameraCreateRequest
from osbtk.models.api.scene.scene_camera_lookup_request import SceneCameraLookupRequest
from osbtk.models.api.storyboard.sprite2d_create_request import Sprite2dCreateRequest
from osbtk.models.timeline.timeline_context import TimelineContext
from osbtk.models.api.storyboard.triangle2d_create_request import Triangle2dCreateRequest
from osbtk.models.core.vector2 import Vector2
from osbtk.api_client import ApiClient
from osbtk.client.options import Line2dCreateOptions, Mesh2dCreateOptions, Node2dCreateOptions, Object2dConfigureOptions, RuntimeObjectLookupOptions, Scene2dAddTimelineOptions, Scene2dStateOptions, SceneCamera3dCreateOptions, SceneCameraCreateOptions, SceneCameraLookupOptions, Sprite2dCreateOptions, Triangle2dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Scene2d(Object2dBase, ABC):
    """The osb_client `Scene2d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Scene2dAPI) -> None:
        """Binds this client to its generated API client and runtime value."""
        super().__init__(configuration, value, api)
        self._configuration = configuration
        self._value = value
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

    def __enter__(self) -> "Scene2d":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    def _create_value_client(self, tag: str, value: Any) -> Any:
        """Wraps an operation result as its public runtime value client."""
        raise RuntimeError(f"Unsupported runtime value client: {tag}")

    @overload
    def add_timeline(self, timeline: TimelineContext) -> Scene2dRuntime:
        """Add a timeline context to a 2D scene and return the updated scene.

        Args:
            timeline: The timeline to add.

        Returns:
            The scene with the timeline added
        """
        ...

    @overload
    def add_timeline(self, options: Scene2dAddTimelineOptions) -> Scene2dRuntime:
        """Add a timeline context to a 2D scene and return the updated scene.

        Args:
            options: Wire request for `Scene2d.addTimeline` with its payload fields.

        Returns:
            The scene with the timeline added
        """
        ...

    def add_timeline(self, *args: object, **kwargs: object) -> Scene2dRuntime:
        """Add a timeline context to a 2D scene and return the updated scene.

        Returns:
            The scene with the timeline added
        """
        options = args[0] if args and isinstance(args[0], Scene2dAddTimelineOptions) else Scene2dAddTimelineOptions(*args, **kwargs)
        return self._create_value_client("Scene2d", Scene2dAPI(self._configuration).add_timeline(Scene2dAddTimelineRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))))

    @overload
    def color_at(self, time: float) -> Color4:
        """Sample the 2d scene's color at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d scene's color at a time.
        """
        ...

    @overload
    def color_at(self, options: Scene2dStateOptions) -> Color4:
        """Sample the 2d scene's color at a time.

        Args:
            options: A 2D scene sampling request.

        Returns:
            Sample the 2d scene's color at a time.
        """
        ...

    def color_at(self, *args: object, **kwargs: object) -> Color4:
        """Sample the 2d scene's color at a time.

        Returns:
            Sample the 2d scene's color at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene2dStateOptions) else Scene2dStateOptions(*args, **kwargs)
        return Scene2dAPI(self._configuration).color_at(Scene2dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))).value

    def configure(self, options: Object2dConfigureOptions) -> Scene2dInfo:
        """Configure the 2d scene's state and return its information.

        Returns:
            Configure the 2d scene's state and return its information.
        """
        return Scene2dAPI(self._configuration).configure(Object2dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def create_animation(self, texturePath: str) -> Animation2d:
        """Create an animation object in the 2d scene.

        Args:
            texturePath: The sprite texture path.

        Returns:
            Create an animation object in the 2d scene.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, additive: Optional[bool]) -> Animation2d:
        """Create an animation object in the 2d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.

        Returns:
            Create an animation object in the 2d scene.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float]) -> Animation2d:
        """Create an animation object in the 2d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.

        Returns:
            Create an animation object in the 2d scene.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int]) -> Animation2d:
        """Create an animation object in the 2d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.

        Returns:
            Create an animation object in the 2d scene.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int], loopType: Optional[OsbLoopType]) -> Animation2d:
        """Create an animation object in the 2d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.
            loopType: Optional animation loop mode.

        Returns:
            Create an animation object in the 2d scene.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int], loopType: Optional[OsbLoopType], name: Optional[str]) -> Animation2d:
        """Create an animation object in the 2d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.
            loopType: Optional animation loop mode.
            name: An optional sprite node name for generator lookups.

        Returns:
            Create an animation object in the 2d scene.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int], loopType: Optional[OsbLoopType], name: Optional[str], origin: Optional[OsbOrigin]) -> Animation2d:
        """Create an animation object in the 2d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.
            loopType: Optional animation loop mode.
            name: An optional sprite node name for generator lookups.
            origin: The 2D anchor origin.

        Returns:
            Create an animation object in the 2d scene.
        """
        ...

    @overload
    def create_animation(self, options: Sprite2dCreateOptions) -> Animation2d:
        """Create an animation object in the 2d scene.

        Args:
            options: Create a 2D sprite node value.

        Returns:
            Create an animation object in the 2d scene.
        """
        ...

    def create_animation(self, *args: object, **kwargs: object) -> Animation2d:
        """Create an animation object in the 2d scene.

        Returns:
            Create an animation object in the 2d scene.
        """
        options = args[0] if args and isinstance(args[0], Sprite2dCreateOptions) else Sprite2dCreateOptions(*args, **kwargs)
        return self._create_value_client("Animation2d", Scene2dAPI(self._configuration).create_animation(Sprite2dCreateRequest(**to_kwargs(options))))

    @overload
    def create_camera2d(self) -> Camera2d:
        """Create a 2D camera value for the 2d scene.

        Returns:
            Create a 2D camera value for the 2d scene.
        """
        ...

    @overload
    def create_camera2d(self, index: Optional[int]) -> Camera2d:
        """Create a 2D camera value for the 2d scene.

        Args:
            index: An optional camera selection index.

        Returns:
            Create a 2D camera value for the 2d scene.
        """
        ...

    @overload
    def create_camera2d(self, index: Optional[int], name: Optional[str]) -> Camera2d:
        """Create a 2D camera value for the 2d scene.

        Args:
            index: An optional camera selection index.
            name: An optional camera name.

        Returns:
            Create a 2D camera value for the 2d scene.
        """
        ...

    @overload
    def create_camera2d(self, options: SceneCameraCreateOptions) -> Camera2d:
        """Create a 2D camera value for the 2d scene.

        Args:
            options: A 2D scene camera factory request.

        Returns:
            Create a 2D camera value for the 2d scene.
        """
        ...

    def create_camera2d(self, *args: object, **kwargs: object) -> Camera2d:
        """Create a 2D camera value for the 2d scene.

        Returns:
            Create a 2D camera value for the 2d scene.
        """
        options = args[0] if args and isinstance(args[0], SceneCameraCreateOptions) else SceneCameraCreateOptions(*args, **kwargs)
        return self._create_value_client("Camera2d", Scene2dAPI(self._configuration).create_camera2d(SceneCameraCreateRequest(**to_kwargs(options))))

    @overload
    def create_camera3d(self) -> Camera3d:
        """Create a 3D camera value for the 2d scene.

        Returns:
            Create a 3D camera value for the 2d scene.
        """
        ...

    @overload
    def create_camera3d(self, index: Optional[int]) -> Camera3d:
        """Create a 3D camera value for the 2d scene.

        Args:
            index: An optional camera selection index.

        Returns:
            Create a 3D camera value for the 2d scene.
        """
        ...

    @overload
    def create_camera3d(self, index: Optional[int], kind: Optional[Camera3dKind]) -> Camera3d:
        """Create a 3D camera value for the 2d scene.

        Args:
            index: An optional camera selection index.
            kind: The 3D projection kind.

        Returns:
            Create a 3D camera value for the 2d scene.
        """
        ...

    @overload
    def create_camera3d(self, index: Optional[int], kind: Optional[Camera3dKind], name: Optional[str]) -> Camera3d:
        """Create a 3D camera value for the 2d scene.

        Args:
            index: An optional camera selection index.
            kind: The 3D projection kind.
            name: An optional camera name.

        Returns:
            Create a 3D camera value for the 2d scene.
        """
        ...

    @overload
    def create_camera3d(self, options: SceneCamera3dCreateOptions) -> Camera3d:
        """Create a 3D camera value for the 2d scene.

        Args:
            options: A 3D scene camera factory request.

        Returns:
            Create a 3D camera value for the 2d scene.
        """
        ...

    def create_camera3d(self, *args: object, **kwargs: object) -> Camera3d:
        """Create a 3D camera value for the 2d scene.

        Returns:
            Create a 3D camera value for the 2d scene.
        """
        options = args[0] if args and isinstance(args[0], SceneCamera3dCreateOptions) else SceneCamera3dCreateOptions(*args, **kwargs)
        return self._create_value_client("Camera3d", Scene2dAPI(self._configuration).create_camera3d(SceneCamera3dCreateRequest(**to_kwargs(options))))

    @overload
    def create_line(self, texturePath: str) -> Line2d:
        """Create a line object in the 2d scene.

        Args:
            texturePath: The line texture path.

        Returns:
            Create a line object in the 2d scene.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Line2d:
        """Create a line object in the 2d scene.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Create a line object in the 2d scene.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin]) -> Line2d:
        """Create a line object in the 2d scene.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin.

        Returns:
            Create a line object in the 2d scene.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin], name: Optional[str]) -> Line2d:
        """Create a line object in the 2d scene.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The line anchor origin.
            name: An optional line node name for generator lookups.

        Returns:
            Create a line object in the 2d scene.
        """
        ...

    @overload
    def create_line(self, options: Line2dCreateOptions) -> Line2d:
        """Create a line object in the 2d scene.

        Args:
            options: Create a 2D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            Create a line object in the 2d scene.
        """
        ...

    def create_line(self, *args: object, **kwargs: object) -> Line2d:
        """Create a line object in the 2d scene.

        Returns:
            Create a line object in the 2d scene.
        """
        options = args[0] if args and isinstance(args[0], Line2dCreateOptions) else Line2dCreateOptions(*args, **kwargs)
        return self._create_value_client("Line2d", Scene2dAPI(self._configuration).create_line(Line2dCreateRequest(**to_kwargs(options))))

    @overload
    def create_mesh(self) -> Mesh2d:
        """Create a mesh object in the 2d scene.

        Returns:
            Create a mesh object in the 2d scene.
        """
        ...

    @overload
    def create_mesh(self, bitmapSize: Optional[List[float]]) -> Mesh2d:
        """Create a mesh object in the 2d scene.

        Args:
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Create a mesh object in the 2d scene.
        """
        ...

    @overload
    def create_mesh(self, bitmapSize: Optional[List[float]], name: Optional[str]) -> Mesh2d:
        """Create a mesh object in the 2d scene.

        Args:
            bitmapSize: The texture size used for scale conversion.
            name: A label for debugging.

        Returns:
            Create a mesh object in the 2d scene.
        """
        ...

    @overload
    def create_mesh(self, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[OsbOrigin]) -> Mesh2d:
        """Create a mesh object in the 2d scene.

        Args:
            bitmapSize: The texture size used for scale conversion.
            name: A label for debugging.
            origin: The texture anchor origin.

        Returns:
            Create a mesh object in the 2d scene.
        """
        ...

    @overload
    def create_mesh(self, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[OsbOrigin], texturePath: Optional[str]) -> Mesh2d:
        """Create a mesh object in the 2d scene.

        Args:
            bitmapSize: The texture size used for scale conversion.
            name: A label for debugging.
            origin: The texture anchor origin.
            texturePath: The default texture path.

        Returns:
            Create a mesh object in the 2d scene.
        """
        ...

    @overload
    def create_mesh(self, options: Mesh2dCreateOptions) -> Mesh2d:
        """Create a mesh object in the 2d scene.

        Args:
            options: Create a 2D mesh node with optional texture, origin and bitmap size.

        Returns:
            Create a mesh object in the 2d scene.
        """
        ...

    def create_mesh(self, *args: object, **kwargs: object) -> Mesh2d:
        """Create a mesh object in the 2d scene.

        Returns:
            Create a mesh object in the 2d scene.
        """
        options = args[0] if args and isinstance(args[0], Mesh2dCreateOptions) else Mesh2dCreateOptions(*args, **kwargs)
        return self._create_value_client("Mesh2d", Scene2dAPI(self._configuration).create_mesh(Mesh2dCreateRequest(**to_kwargs(options))))

    @overload
    def create_node(self) -> Node2d:
        """Create a group node in the 2d scene.

        Returns:
            Create a group node in the 2d scene.
        """
        ...

    @overload
    def create_node(self, layer: Optional[OsbLayer]) -> Node2d:
        """Create a group node in the 2d scene.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.

        Returns:
            Create a group node in the 2d scene.
        """
        ...

    @overload
    def create_node(self, layer: Optional[OsbLayer], name: Optional[str]) -> Node2d:
        """Create a group node in the 2d scene.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.
            name: A label for debugging.

        Returns:
            Create a group node in the 2d scene.
        """
        ...

    @overload
    def create_node(self, options: Node2dCreateOptions) -> Node2d:
        """Create a group node in the 2d scene.

        Args:
            options: Create an empty 2D group node with an optional name and layer.

        Returns:
            Create a group node in the 2d scene.
        """
        ...

    def create_node(self, *args: object, **kwargs: object) -> Node2d:
        """Create a group node in the 2d scene.

        Returns:
            Create a group node in the 2d scene.
        """
        options = args[0] if args and isinstance(args[0], Node2dCreateOptions) else Node2dCreateOptions(*args, **kwargs)
        return self._create_value_client("Node2d", Scene2dAPI(self._configuration).create_node(Node2dCreateRequest(**to_kwargs(options))))

    @overload
    def create_sprite(self, texturePath: str) -> Sprite2d:
        """Create a sprite object in the 2d scene.

        Args:
            texturePath: The sprite texture path.

        Returns:
            Create a sprite object in the 2d scene.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, additive: Optional[bool]) -> Sprite2d:
        """Create a sprite object in the 2d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.

        Returns:
            Create a sprite object in the 2d scene.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float]) -> Sprite2d:
        """Create a sprite object in the 2d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.

        Returns:
            Create a sprite object in the 2d scene.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int]) -> Sprite2d:
        """Create a sprite object in the 2d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.

        Returns:
            Create a sprite object in the 2d scene.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int], loopType: Optional[OsbLoopType]) -> Sprite2d:
        """Create a sprite object in the 2d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.
            loopType: Optional animation loop mode.

        Returns:
            Create a sprite object in the 2d scene.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int], loopType: Optional[OsbLoopType], name: Optional[str]) -> Sprite2d:
        """Create a sprite object in the 2d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.
            loopType: Optional animation loop mode.
            name: An optional sprite node name for generator lookups.

        Returns:
            Create a sprite object in the 2d scene.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int], loopType: Optional[OsbLoopType], name: Optional[str], origin: Optional[OsbOrigin]) -> Sprite2d:
        """Create a sprite object in the 2d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.
            loopType: Optional animation loop mode.
            name: An optional sprite node name for generator lookups.
            origin: The 2D anchor origin.

        Returns:
            Create a sprite object in the 2d scene.
        """
        ...

    @overload
    def create_sprite(self, options: Sprite2dCreateOptions) -> Sprite2d:
        """Create a sprite object in the 2d scene.

        Args:
            options: Create a 2D sprite node value.

        Returns:
            Create a sprite object in the 2d scene.
        """
        ...

    def create_sprite(self, *args: object, **kwargs: object) -> Sprite2d:
        """Create a sprite object in the 2d scene.

        Returns:
            Create a sprite object in the 2d scene.
        """
        options = args[0] if args and isinstance(args[0], Sprite2dCreateOptions) else Sprite2dCreateOptions(*args, **kwargs)
        return self._create_value_client("Sprite2d", Scene2dAPI(self._configuration).create_sprite(Sprite2dCreateRequest(**to_kwargs(options))))

    @overload
    def create_triangle(self, texturePath: str) -> Triangle2d:
        """Create a triangle object in the 2d scene.

        Args:
            texturePath: The triangle texture path.

        Returns:
            Create a triangle object in the 2d scene.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Triangle2d:
        """Create a triangle object in the 2d scene.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Create a triangle object in the 2d scene.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin]) -> Triangle2d:
        """Create a triangle object in the 2d scene.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin.

        Returns:
            Create a triangle object in the 2d scene.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], origin: Optional[OsbOrigin], name: Optional[str]) -> Triangle2d:
        """Create a triangle object in the 2d scene.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            origin: The triangle anchor origin.
            name: An optional triangle node name for generator lookups.

        Returns:
            Create a triangle object in the 2d scene.
        """
        ...

    @overload
    def create_triangle(self, options: Triangle2dCreateOptions) -> Triangle2d:
        """Create a triangle object in the 2d scene.

        Args:
            options: Create a 2D triangle node with optional texture, origin and bitmap size.

        Returns:
            Create a triangle object in the 2d scene.
        """
        ...

    def create_triangle(self, *args: object, **kwargs: object) -> Triangle2d:
        """Create a triangle object in the 2d scene.

        Returns:
            Create a triangle object in the 2d scene.
        """
        options = args[0] if args and isinstance(args[0], Triangle2dCreateOptions) else Triangle2dCreateOptions(*args, **kwargs)
        return self._create_value_client("Triangle2d", Scene2dAPI(self._configuration).create_triangle(Triangle2dCreateRequest(**to_kwargs(options))))

    @overload
    def get_animation(self) -> Animation2d:
        """Find an animation node in the 2d scene by index or name.

        Returns:
            Find an animation node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_animation(self, index: Optional[int]) -> Animation2d:
        """Find an animation node in the 2d scene by index or name.

        Args:
            index: The object index to look up.

        Returns:
            Find an animation node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_animation(self, index: Optional[int], name: Optional[str]) -> Animation2d:
        """Find an animation node in the 2d scene by index or name.

        Args:
            index: The object index to look up.
            name: The object name to look up.

        Returns:
            Find an animation node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_animation(self, options: RuntimeObjectLookupOptions) -> Animation2d:
        """Find an animation node in the 2d scene by index or name.

        Args:
            options: A generic object lookup request against a scene or the generator runtime.

        Returns:
            Find an animation node in the 2d scene by index or name.
        """
        ...

    def get_animation(self, *args: object, **kwargs: object) -> Animation2d:
        """Find an animation node in the 2d scene by index or name.

        Returns:
            Find an animation node in the 2d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], RuntimeObjectLookupOptions) else RuntimeObjectLookupOptions(*args, **kwargs)
        return self._create_value_client("Animation2d", Scene2dAPI(self._configuration).get_animation(RuntimeObjectLookupRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))))

    @overload
    def get_camera(self) -> Union[Camera2d, Camera3d]:
        """Find a camera attached to the 2d scene by index or name.

        Returns:
            Find a camera attached to the 2d scene by index or name.
        """
        ...

    @overload
    def get_camera(self, index: Optional[int]) -> Union[Camera2d, Camera3d]:
        """Find a camera attached to the 2d scene by index or name.

        Args:
            index: The camera index to look up.

        Returns:
            Find a camera attached to the 2d scene by index or name.
        """
        ...

    @overload
    def get_camera(self, index: Optional[int], name: Optional[str]) -> Union[Camera2d, Camera3d]:
        """Find a camera attached to the 2d scene by index or name.

        Args:
            index: The camera index to look up.
            name: The camera name to look up.

        Returns:
            Find a camera attached to the 2d scene by index or name.
        """
        ...

    @overload
    def get_camera(self, options: SceneCameraLookupOptions) -> Union[Camera2d, Camera3d]:
        """Find a camera attached to the 2d scene by index or name.

        Args:
            options: A scene camera lookup request.

        Returns:
            Find a camera attached to the 2d scene by index or name.
        """
        ...

    def get_camera(self, *args: object, **kwargs: object) -> Union[Camera2d, Camera3d]:
        """Find a camera attached to the 2d scene by index or name.

        Returns:
            Find a camera attached to the 2d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], SceneCameraLookupOptions) else SceneCameraLookupOptions(*args, **kwargs)
        value = Scene2dAPI(self._configuration).get_camera(SceneCameraLookupRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value)))
        if getattr(value, "camera2d", None) is not None:
            return self._create_value_client("Camera2d", value.camera2d)
        return self._create_value_client("Camera3d", getattr(value, "camera3d", None))

    @overload
    def get_camera2d(self) -> Camera2d:
        """Find a 2D camera attached to the 2d scene by index or name.

        Returns:
            Find a 2D camera attached to the 2d scene by index or name.
        """
        ...

    @overload
    def get_camera2d(self, index: Optional[int]) -> Camera2d:
        """Find a 2D camera attached to the 2d scene by index or name.

        Args:
            index: The camera index to look up.

        Returns:
            Find a 2D camera attached to the 2d scene by index or name.
        """
        ...

    @overload
    def get_camera2d(self, index: Optional[int], name: Optional[str]) -> Camera2d:
        """Find a 2D camera attached to the 2d scene by index or name.

        Args:
            index: The camera index to look up.
            name: The camera name to look up.

        Returns:
            Find a 2D camera attached to the 2d scene by index or name.
        """
        ...

    @overload
    def get_camera2d(self, options: SceneCameraLookupOptions) -> Camera2d:
        """Find a 2D camera attached to the 2d scene by index or name.

        Args:
            options: A scene camera lookup request.

        Returns:
            Find a 2D camera attached to the 2d scene by index or name.
        """
        ...

    def get_camera2d(self, *args: object, **kwargs: object) -> Camera2d:
        """Find a 2D camera attached to the 2d scene by index or name.

        Returns:
            Find a 2D camera attached to the 2d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], SceneCameraLookupOptions) else SceneCameraLookupOptions(*args, **kwargs)
        return self._create_value_client("Camera2d", Scene2dAPI(self._configuration).get_camera2d(SceneCameraLookupRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))))

    @overload
    def get_camera3d(self) -> Camera3d:
        """Find a 3D camera attached to the 2d scene by index or name.

        Returns:
            Find a 3D camera attached to the 2d scene by index or name.
        """
        ...

    @overload
    def get_camera3d(self, index: Optional[int]) -> Camera3d:
        """Find a 3D camera attached to the 2d scene by index or name.

        Args:
            index: The camera index to look up.

        Returns:
            Find a 3D camera attached to the 2d scene by index or name.
        """
        ...

    @overload
    def get_camera3d(self, index: Optional[int], name: Optional[str]) -> Camera3d:
        """Find a 3D camera attached to the 2d scene by index or name.

        Args:
            index: The camera index to look up.
            name: The camera name to look up.

        Returns:
            Find a 3D camera attached to the 2d scene by index or name.
        """
        ...

    @overload
    def get_camera3d(self, options: SceneCameraLookupOptions) -> Camera3d:
        """Find a 3D camera attached to the 2d scene by index or name.

        Args:
            options: A scene camera lookup request.

        Returns:
            Find a 3D camera attached to the 2d scene by index or name.
        """
        ...

    def get_camera3d(self, *args: object, **kwargs: object) -> Camera3d:
        """Find a 3D camera attached to the 2d scene by index or name.

        Returns:
            Find a 3D camera attached to the 2d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], SceneCameraLookupOptions) else SceneCameraLookupOptions(*args, **kwargs)
        return self._create_value_client("Camera3d", Scene2dAPI(self._configuration).get_camera3d(SceneCameraLookupRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))))

    @overload
    def get_line(self) -> Line2d:
        """Find a line node in the 2d scene by index or name.

        Returns:
            Find a line node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_line(self, index: Optional[int]) -> Line2d:
        """Find a line node in the 2d scene by index or name.

        Args:
            index: The object index to look up.

        Returns:
            Find a line node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_line(self, index: Optional[int], name: Optional[str]) -> Line2d:
        """Find a line node in the 2d scene by index or name.

        Args:
            index: The object index to look up.
            name: The object name to look up.

        Returns:
            Find a line node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_line(self, options: RuntimeObjectLookupOptions) -> Line2d:
        """Find a line node in the 2d scene by index or name.

        Args:
            options: A generic object lookup request against a scene or the generator runtime.

        Returns:
            Find a line node in the 2d scene by index or name.
        """
        ...

    def get_line(self, *args: object, **kwargs: object) -> Line2d:
        """Find a line node in the 2d scene by index or name.

        Returns:
            Find a line node in the 2d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], RuntimeObjectLookupOptions) else RuntimeObjectLookupOptions(*args, **kwargs)
        return self._create_value_client("Line2d", Scene2dAPI(self._configuration).get_line(RuntimeObjectLookupRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))))

    @overload
    def get_mesh(self) -> Mesh2d:
        """Find a mesh node in the 2d scene by index or name.

        Returns:
            Find a mesh node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_mesh(self, index: Optional[int]) -> Mesh2d:
        """Find a mesh node in the 2d scene by index or name.

        Args:
            index: The object index to look up.

        Returns:
            Find a mesh node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_mesh(self, index: Optional[int], name: Optional[str]) -> Mesh2d:
        """Find a mesh node in the 2d scene by index or name.

        Args:
            index: The object index to look up.
            name: The object name to look up.

        Returns:
            Find a mesh node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_mesh(self, options: RuntimeObjectLookupOptions) -> Mesh2d:
        """Find a mesh node in the 2d scene by index or name.

        Args:
            options: A generic object lookup request against a scene or the generator runtime.

        Returns:
            Find a mesh node in the 2d scene by index or name.
        """
        ...

    def get_mesh(self, *args: object, **kwargs: object) -> Mesh2d:
        """Find a mesh node in the 2d scene by index or name.

        Returns:
            Find a mesh node in the 2d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], RuntimeObjectLookupOptions) else RuntimeObjectLookupOptions(*args, **kwargs)
        return self._create_value_client("Mesh2d", Scene2dAPI(self._configuration).get_mesh(RuntimeObjectLookupRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))))

    @overload
    def get_node(self) -> Node2d:
        """Find a node in the 2d scene by index or name.

        Returns:
            Find a node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_node(self, index: Optional[int]) -> Node2d:
        """Find a node in the 2d scene by index or name.

        Args:
            index: The object index to look up.

        Returns:
            Find a node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_node(self, index: Optional[int], name: Optional[str]) -> Node2d:
        """Find a node in the 2d scene by index or name.

        Args:
            index: The object index to look up.
            name: The object name to look up.

        Returns:
            Find a node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_node(self, options: RuntimeObjectLookupOptions) -> Node2d:
        """Find a node in the 2d scene by index or name.

        Args:
            options: A generic object lookup request against a scene or the generator runtime.

        Returns:
            Find a node in the 2d scene by index or name.
        """
        ...

    def get_node(self, *args: object, **kwargs: object) -> Node2d:
        """Find a node in the 2d scene by index or name.

        Returns:
            Find a node in the 2d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], RuntimeObjectLookupOptions) else RuntimeObjectLookupOptions(*args, **kwargs)
        return self._create_value_client("Node2d", Scene2dAPI(self._configuration).get_node(RuntimeObjectLookupRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))))

    @overload
    def get_sprite(self) -> Sprite2d:
        """Find a sprite node in the 2d scene by index or name.

        Returns:
            Find a sprite node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_sprite(self, index: Optional[int]) -> Sprite2d:
        """Find a sprite node in the 2d scene by index or name.

        Args:
            index: The object index to look up.

        Returns:
            Find a sprite node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_sprite(self, index: Optional[int], name: Optional[str]) -> Sprite2d:
        """Find a sprite node in the 2d scene by index or name.

        Args:
            index: The object index to look up.
            name: The object name to look up.

        Returns:
            Find a sprite node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_sprite(self, options: RuntimeObjectLookupOptions) -> Sprite2d:
        """Find a sprite node in the 2d scene by index or name.

        Args:
            options: A generic object lookup request against a scene or the generator runtime.

        Returns:
            Find a sprite node in the 2d scene by index or name.
        """
        ...

    def get_sprite(self, *args: object, **kwargs: object) -> Sprite2d:
        """Find a sprite node in the 2d scene by index or name.

        Returns:
            Find a sprite node in the 2d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], RuntimeObjectLookupOptions) else RuntimeObjectLookupOptions(*args, **kwargs)
        return self._create_value_client("Sprite2d", Scene2dAPI(self._configuration).get_sprite(RuntimeObjectLookupRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))))

    @overload
    def get_triangle(self) -> Triangle2d:
        """Find a triangle node in the 2d scene by index or name.

        Returns:
            Find a triangle node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_triangle(self, index: Optional[int]) -> Triangle2d:
        """Find a triangle node in the 2d scene by index or name.

        Args:
            index: The object index to look up.

        Returns:
            Find a triangle node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_triangle(self, index: Optional[int], name: Optional[str]) -> Triangle2d:
        """Find a triangle node in the 2d scene by index or name.

        Args:
            index: The object index to look up.
            name: The object name to look up.

        Returns:
            Find a triangle node in the 2d scene by index or name.
        """
        ...

    @overload
    def get_triangle(self, options: RuntimeObjectLookupOptions) -> Triangle2d:
        """Find a triangle node in the 2d scene by index or name.

        Args:
            options: A generic object lookup request against a scene or the generator runtime.

        Returns:
            Find a triangle node in the 2d scene by index or name.
        """
        ...

    def get_triangle(self, *args: object, **kwargs: object) -> Triangle2d:
        """Find a triangle node in the 2d scene by index or name.

        Returns:
            Find a triangle node in the 2d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], RuntimeObjectLookupOptions) else RuntimeObjectLookupOptions(*args, **kwargs)
        return self._create_value_client("Triangle2d", Scene2dAPI(self._configuration).get_triangle(RuntimeObjectLookupRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))))

    def info(self) -> Scene2dInfo:
        """Return the 2d scene's identity, root, timeline and bake information.

        Returns:
            Return the 2d scene's identity, root, timeline and bake information.
        """
        return Scene2dAPI(self._configuration).info(Scene2dRequest(scene=self._bind_value(Scene2dModel, self._value)))

    @overload
    def opacity_at(self, time: float) -> float:
        """Sample the 2d scene's opacity at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d scene's opacity at a time.
        """
        ...

    @overload
    def opacity_at(self, options: Scene2dStateOptions) -> float:
        """Sample the 2d scene's opacity at a time.

        Args:
            options: A 2D scene sampling request.

        Returns:
            Sample the 2d scene's opacity at a time.
        """
        ...

    def opacity_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2d scene's opacity at a time.

        Returns:
            Sample the 2d scene's opacity at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene2dStateOptions) else Scene2dStateOptions(*args, **kwargs)
        return Scene2dAPI(self._configuration).opacity_at(Scene2dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))).value

    @overload
    def position_at(self, time: float) -> Vector2:
        """Sample the 2d scene's position at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d scene's position at a time.
        """
        ...

    @overload
    def position_at(self, options: Scene2dStateOptions) -> Vector2:
        """Sample the 2d scene's position at a time.

        Args:
            options: A 2D scene sampling request.

        Returns:
            Sample the 2d scene's position at a time.
        """
        ...

    def position_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2d scene's position at a time.

        Returns:
            Sample the 2d scene's position at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene2dStateOptions) else Scene2dStateOptions(*args, **kwargs)
        return Scene2dAPI(self._configuration).position_at(Scene2dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))).value

    @overload
    def rotation_at(self, time: float) -> float:
        """Sample the 2d scene's rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d scene's rotation at a time.
        """
        ...

    @overload
    def rotation_at(self, options: Scene2dStateOptions) -> float:
        """Sample the 2d scene's rotation at a time.

        Args:
            options: A 2D scene sampling request.

        Returns:
            Sample the 2d scene's rotation at a time.
        """
        ...

    def rotation_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2d scene's rotation at a time.

        Returns:
            Sample the 2d scene's rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene2dStateOptions) else Scene2dStateOptions(*args, **kwargs)
        return Scene2dAPI(self._configuration).rotation_at(Scene2dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))).value

    @overload
    def scale_at(self, time: float) -> Vector2:
        """Sample the 2d scene's scale at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d scene's scale at a time.
        """
        ...

    @overload
    def scale_at(self, options: Scene2dStateOptions) -> Vector2:
        """Sample the 2d scene's scale at a time.

        Args:
            options: A 2D scene sampling request.

        Returns:
            Sample the 2d scene's scale at a time.
        """
        ...

    def scale_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2d scene's scale at a time.

        Returns:
            Sample the 2d scene's scale at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene2dStateOptions) else Scene2dStateOptions(*args, **kwargs)
        return Scene2dAPI(self._configuration).scale_at(Scene2dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))).value

    @overload
    def set_initial_state(self) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.
            start: The line start channel.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d], texturePath: Optional[str]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.
            start: The line start channel.
            texturePath: The texture path.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d], texturePath: Optional[str], thickness: Optional[Channel2d]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.
            start: The line start channel.
            texturePath: The texture path.
            thickness: The line thickness channel.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], anchor: Optional[Vector2], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[Channel2d], exclude: Optional[bool], faces: Optional[List[MeshFace]], flipH: Optional[bool], flipV: Optional[bool], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], origin: Optional[OsbOrigin], points: Optional[List[Channel2d]], position: Optional[Vector2], rotation: Optional[float], scale: Optional[Vector2], start: Optional[Channel2d], texturePath: Optional[str], thickness: Optional[Channel2d], vertices: Optional[List[Vector2]]) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            additive: Whether the sprite starts additive.
            anchor: The initial anchor offset.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end channel.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            flipH: Whether the object starts horizontally flipped.
            flipV: Whether the object starts vertically flipped.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            origin: The sprite anchor origin.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation in radians.
            scale: The initial scale.
            start: The line start channel.
            texturePath: The texture path.
            thickness: The line thickness channel.
            vertices: The mesh vertices.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, options: Object2dConfigureOptions) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Args:
            options: Update a 2D object's initial state and flags.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        ...

    def set_initial_state(self, *args: object, **kwargs: object) -> Scene2dInfo:
        """Update the 2d scene's initial state and return its information.

        Returns:
            Update the 2d scene's initial state and return its information.
        """
        options = args[0] if args and isinstance(args[0], Object2dConfigureOptions) else Object2dConfigureOptions(*args, **kwargs)
        return Scene2dAPI(self._configuration).set_initial_state(Object2dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object2d, self._value)))

    @overload
    def state_at(self, time: float) -> Scene2dState:
        """Sample the 2d scene's state at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d scene's state at a time.
        """
        ...

    @overload
    def state_at(self, options: Scene2dStateOptions) -> Scene2dState:
        """Sample the 2d scene's state at a time.

        Args:
            options: A 2D scene sampling request.

        Returns:
            Sample the 2d scene's state at a time.
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Scene2dState:
        """Sample the 2d scene's state at a time.

        Returns:
            Sample the 2d scene's state at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene2dStateOptions) else Scene2dStateOptions(*args, **kwargs)
        return Scene2dAPI(self._configuration).state_at(Scene2dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value)))

    @overload
    def world_color_at(self, time: float) -> Color4:
        """Sample the 2d scene's world color at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d scene's world color at a time.
        """
        ...

    @overload
    def world_color_at(self, options: Scene2dStateOptions) -> Color4:
        """Sample the 2d scene's world color at a time.

        Args:
            options: A 2D scene sampling request.

        Returns:
            Sample the 2d scene's world color at a time.
        """
        ...

    def world_color_at(self, *args: object, **kwargs: object) -> Color4:
        """Sample the 2d scene's world color at a time.

        Returns:
            Sample the 2d scene's world color at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene2dStateOptions) else Scene2dStateOptions(*args, **kwargs)
        return Scene2dAPI(self._configuration).world_color_at(Scene2dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))).value

    @overload
    def world_opacity_at(self, time: float) -> float:
        """Sample the 2d scene's world opacity at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d scene's world opacity at a time.
        """
        ...

    @overload
    def world_opacity_at(self, options: Scene2dStateOptions) -> float:
        """Sample the 2d scene's world opacity at a time.

        Args:
            options: A 2D scene sampling request.

        Returns:
            Sample the 2d scene's world opacity at a time.
        """
        ...

    def world_opacity_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2d scene's world opacity at a time.

        Returns:
            Sample the 2d scene's world opacity at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene2dStateOptions) else Scene2dStateOptions(*args, **kwargs)
        return Scene2dAPI(self._configuration).world_opacity_at(Scene2dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))).value

    @overload
    def world_position_at(self, time: float) -> Vector2:
        """Sample the 2d scene's world position at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d scene's world position at a time.
        """
        ...

    @overload
    def world_position_at(self, options: Scene2dStateOptions) -> Vector2:
        """Sample the 2d scene's world position at a time.

        Args:
            options: A 2D scene sampling request.

        Returns:
            Sample the 2d scene's world position at a time.
        """
        ...

    def world_position_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2d scene's world position at a time.

        Returns:
            Sample the 2d scene's world position at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene2dStateOptions) else Scene2dStateOptions(*args, **kwargs)
        return Scene2dAPI(self._configuration).world_position_at(Scene2dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))).value

    @overload
    def world_rotation_at(self, time: float) -> float:
        """Sample the 2d scene's world rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d scene's world rotation at a time.
        """
        ...

    @overload
    def world_rotation_at(self, options: Scene2dStateOptions) -> float:
        """Sample the 2d scene's world rotation at a time.

        Args:
            options: A 2D scene sampling request.

        Returns:
            Sample the 2d scene's world rotation at a time.
        """
        ...

    def world_rotation_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 2d scene's world rotation at a time.

        Returns:
            Sample the 2d scene's world rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene2dStateOptions) else Scene2dStateOptions(*args, **kwargs)
        return Scene2dAPI(self._configuration).world_rotation_at(Scene2dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))).value

    @overload
    def world_scale_at(self, time: float) -> Vector2:
        """Sample the 2d scene's world scale at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 2d scene's world scale at a time.
        """
        ...

    @overload
    def world_scale_at(self, options: Scene2dStateOptions) -> Vector2:
        """Sample the 2d scene's world scale at a time.

        Args:
            options: A 2D scene sampling request.

        Returns:
            Sample the 2d scene's world scale at a time.
        """
        ...

    def world_scale_at(self, *args: object, **kwargs: object) -> Vector2:
        """Sample the 2d scene's world scale at a time.

        Returns:
            Sample the 2d scene's world scale at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene2dStateOptions) else Scene2dStateOptions(*args, **kwargs)
        return Scene2dAPI(self._configuration).world_scale_at(Scene2dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value))).value
