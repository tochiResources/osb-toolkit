from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.scene3d_api import Scene3dAPI
from osbtk.client._base.runtime.storyboard.object3d import Object3d as Object3dBase
from osbtk.models.scene.camera3d_kind import Camera3dKind
from osbtk.models.color.color4 import Color4
from osbtk.models.keyframe.keyframe1 import Keyframe1
from osbtk.models.keyframe.keyframe3 import Keyframe3
from osbtk.models.api.storyboard.line3d_create_request import Line3dCreateRequest
from osbtk.models.api.storyboard.mesh3d_create_request import Mesh3dCreateRequest
from osbtk.models.storyboard.mesh_face import MeshFace
from osbtk.models.api.storyboard.node3d_create_request import Node3dCreateRequest
from osbtk.models.storyboard.object3d import Object3d
from osbtk.models.api.storyboard.object3d_configure_request import Object3dConfigureRequest
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.core.osb_loop_type import OsbLoopType
from osbtk.models.api.storyboard.runtime_object_lookup_request import RuntimeObjectLookupRequest
from osbtk.models.scene.scene3d import Scene3d as Scene3dModel
from osbtk.models.api.scene.scene3d_add_timeline_request import Scene3dAddTimelineRequest
from osbtk.models.scene.scene3d_info import Scene3dInfo
from osbtk.models.api.scene.scene3d_request import Scene3dRequest
from osbtk.models.scene.scene3d_state import Scene3dState
from osbtk.models.api.scene.scene3d_state_request import Scene3dStateRequest
from osbtk.models.api.scene.scene_camera3d_create_request import SceneCamera3dCreateRequest
from osbtk.models.api.scene.scene_camera_create_request import SceneCameraCreateRequest
from osbtk.models.api.scene.scene_camera_lookup_request import SceneCameraLookupRequest
from osbtk.models.api.storyboard.sprite3d_create_request import Sprite3dCreateRequest
from osbtk.models.timeline.timeline_context import TimelineContext
from osbtk.models.api.storyboard.triangle3d_create_request import Triangle3dCreateRequest
from osbtk.models.core.vector3 import Vector3
from osbtk.models.core.vector4 import Vector4
from osbtk.api_client import ApiClient
from osbtk.client.options import Line3dCreateOptions, Mesh3dCreateOptions, Node3dCreateOptions, Object3dConfigureOptions, RuntimeObjectLookupOptions, Scene3dAddTimelineOptions, Scene3dStateOptions, SceneCamera3dCreateOptions, SceneCameraCreateOptions, SceneCameraLookupOptions, Sprite3dCreateOptions, Triangle3dCreateOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Scene3d(Object3dBase, ABC):
    """The osb_client `Scene3d` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: Scene3dAPI) -> None:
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

    def __enter__(self) -> "Scene3d":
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
    def add_timeline(self, timeline: TimelineContext) -> Scene3dRuntime:
        """Add a timeline context to a 3D scene and return the updated scene.

        Args:
            timeline: The timeline to add.

        Returns:
            The scene with the timeline added
        """
        ...

    @overload
    def add_timeline(self, options: Scene3dAddTimelineOptions) -> Scene3dRuntime:
        """Add a timeline context to a 3D scene and return the updated scene.

        Args:
            options: Wire request for `Scene3d.addTimeline` with its payload fields.

        Returns:
            The scene with the timeline added
        """
        ...

    def add_timeline(self, *args: object, **kwargs: object) -> Scene3dRuntime:
        """Add a timeline context to a 3D scene and return the updated scene.

        Returns:
            The scene with the timeline added
        """
        options = args[0] if args and isinstance(args[0], Scene3dAddTimelineOptions) else Scene3dAddTimelineOptions(*args, **kwargs)
        return self._create_value_client("Scene3d", Scene3dAPI(self._configuration).add_timeline(Scene3dAddTimelineRequest(**to_kwargs(options), scene=self._bind_value(Scene3dModel, self._value))))

    @overload
    def color_at(self, time: float) -> Color4:
        """Sample the 3d scene's color at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d scene's color at a time.
        """
        ...

    @overload
    def color_at(self, options: Scene3dStateOptions) -> Color4:
        """Sample the 3d scene's color at a time.

        Args:
            options: A 3D scene sampling request.

        Returns:
            Sample the 3d scene's color at a time.
        """
        ...

    def color_at(self, *args: object, **kwargs: object) -> Color4:
        """Sample the 3d scene's color at a time.

        Returns:
            Sample the 3d scene's color at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene3dStateOptions) else Scene3dStateOptions(*args, **kwargs)
        return Scene3dAPI(self._configuration).color_at(Scene3dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene3dModel, self._value))).value

    def configure(self, options: Object3dConfigureOptions) -> Scene3dInfo:
        """Configure the 3d scene's state and return its information.

        Returns:
            Configure the 3d scene's state and return its information.
        """
        return Scene3dAPI(self._configuration).configure(Object3dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def create_animation(self, texturePath: str) -> Animation3d:
        """Create an animation object in the 3d scene.

        Args:
            texturePath: The sprite texture path.

        Returns:
            Create an animation object in the 3d scene.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, additive: Optional[bool]) -> Animation3d:
        """Create an animation object in the 3d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.

        Returns:
            Create an animation object in the 3d scene.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float]) -> Animation3d:
        """Create an animation object in the 3d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.

        Returns:
            Create an animation object in the 3d scene.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int]) -> Animation3d:
        """Create an animation object in the 3d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.

        Returns:
            Create an animation object in the 3d scene.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int], loopType: Optional[OsbLoopType]) -> Animation3d:
        """Create an animation object in the 3d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.
            loopType: Optional animation loop mode.

        Returns:
            Create an animation object in the 3d scene.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int], loopType: Optional[OsbLoopType], name: Optional[str]) -> Animation3d:
        """Create an animation object in the 3d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.
            loopType: Optional animation loop mode.
            name: An optional sprite node name for generator lookups.

        Returns:
            Create an animation object in the 3d scene.
        """
        ...

    @overload
    def create_animation(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int], loopType: Optional[OsbLoopType], name: Optional[str], origin: Optional[int]) -> Animation3d:
        """Create an animation object in the 3d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.
            loopType: Optional animation loop mode.
            name: An optional sprite node name for generator lookups.
            origin: The 3D anchor origin id (`0..8`).

        Returns:
            Create an animation object in the 3d scene.
        """
        ...

    @overload
    def create_animation(self, options: Sprite3dCreateOptions) -> Animation3d:
        """Create an animation object in the 3d scene.

        Args:
            options: Create a 3D sprite node value.

        Returns:
            Create an animation object in the 3d scene.
        """
        ...

    def create_animation(self, *args: object, **kwargs: object) -> Animation3d:
        """Create an animation object in the 3d scene.

        Returns:
            Create an animation object in the 3d scene.
        """
        options = args[0] if args and isinstance(args[0], Sprite3dCreateOptions) else Sprite3dCreateOptions(*args, **kwargs)
        return self._create_value_client("Animation3d", Scene3dAPI(self._configuration).create_animation(Sprite3dCreateRequest(**to_kwargs(options))))

    @overload
    def create_camera2d(self) -> Camera2d:
        """Create a 2D camera value for the 3d scene.

        Returns:
            Create a 2D camera value for the 3d scene.
        """
        ...

    @overload
    def create_camera2d(self, index: Optional[int]) -> Camera2d:
        """Create a 2D camera value for the 3d scene.

        Args:
            index: An optional camera selection index.

        Returns:
            Create a 2D camera value for the 3d scene.
        """
        ...

    @overload
    def create_camera2d(self, index: Optional[int], name: Optional[str]) -> Camera2d:
        """Create a 2D camera value for the 3d scene.

        Args:
            index: An optional camera selection index.
            name: An optional camera name.

        Returns:
            Create a 2D camera value for the 3d scene.
        """
        ...

    @overload
    def create_camera2d(self, options: SceneCameraCreateOptions) -> Camera2d:
        """Create a 2D camera value for the 3d scene.

        Args:
            options: A 2D scene camera factory request.

        Returns:
            Create a 2D camera value for the 3d scene.
        """
        ...

    def create_camera2d(self, *args: object, **kwargs: object) -> Camera2d:
        """Create a 2D camera value for the 3d scene.

        Returns:
            Create a 2D camera value for the 3d scene.
        """
        options = args[0] if args and isinstance(args[0], SceneCameraCreateOptions) else SceneCameraCreateOptions(*args, **kwargs)
        return self._create_value_client("Camera2d", Scene3dAPI(self._configuration).create_camera2d(SceneCameraCreateRequest(**to_kwargs(options))))

    @overload
    def create_camera3d(self) -> Camera3d:
        """Create a 3D camera value for the 3d scene.

        Returns:
            Create a 3D camera value for the 3d scene.
        """
        ...

    @overload
    def create_camera3d(self, index: Optional[int]) -> Camera3d:
        """Create a 3D camera value for the 3d scene.

        Args:
            index: An optional camera selection index.

        Returns:
            Create a 3D camera value for the 3d scene.
        """
        ...

    @overload
    def create_camera3d(self, index: Optional[int], kind: Optional[Camera3dKind]) -> Camera3d:
        """Create a 3D camera value for the 3d scene.

        Args:
            index: An optional camera selection index.
            kind: The 3D projection kind.

        Returns:
            Create a 3D camera value for the 3d scene.
        """
        ...

    @overload
    def create_camera3d(self, index: Optional[int], kind: Optional[Camera3dKind], name: Optional[str]) -> Camera3d:
        """Create a 3D camera value for the 3d scene.

        Args:
            index: An optional camera selection index.
            kind: The 3D projection kind.
            name: An optional camera name.

        Returns:
            Create a 3D camera value for the 3d scene.
        """
        ...

    @overload
    def create_camera3d(self, options: SceneCamera3dCreateOptions) -> Camera3d:
        """Create a 3D camera value for the 3d scene.

        Args:
            options: A 3D scene camera factory request.

        Returns:
            Create a 3D camera value for the 3d scene.
        """
        ...

    def create_camera3d(self, *args: object, **kwargs: object) -> Camera3d:
        """Create a 3D camera value for the 3d scene.

        Returns:
            Create a 3D camera value for the 3d scene.
        """
        options = args[0] if args and isinstance(args[0], SceneCamera3dCreateOptions) else SceneCamera3dCreateOptions(*args, **kwargs)
        return self._create_value_client("Camera3d", Scene3dAPI(self._configuration).create_camera3d(SceneCamera3dCreateRequest(**to_kwargs(options))))

    @overload
    def create_line(self, texturePath: str) -> Line3d:
        """Create a line object in the 3d scene.

        Args:
            texturePath: The line texture path.

        Returns:
            Create a line object in the 3d scene.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Line3d:
        """Create a line object in the 3d scene.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Create a line object in the 3d scene.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str]) -> Line3d:
        """Create a line object in the 3d scene.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            name: An optional line node name for generator lookups.

        Returns:
            Create a line object in the 3d scene.
        """
        ...

    @overload
    def create_line(self, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[int]) -> Line3d:
        """Create a line object in the 3d scene.

        Args:
            texturePath: The line texture path.
            bitmapSize: The texture size used for scale conversion.
            name: An optional line node name for generator lookups.
            origin: The line anchor origin id (`0..8`).

        Returns:
            Create a line object in the 3d scene.
        """
        ...

    @overload
    def create_line(self, options: Line3dCreateOptions) -> Line3d:
        """Create a line object in the 3d scene.

        Args:
            options: Create a 3D line node referencing a line texture with optional origin and bitmap size.

        Returns:
            Create a line object in the 3d scene.
        """
        ...

    def create_line(self, *args: object, **kwargs: object) -> Line3d:
        """Create a line object in the 3d scene.

        Returns:
            Create a line object in the 3d scene.
        """
        options = args[0] if args and isinstance(args[0], Line3dCreateOptions) else Line3dCreateOptions(*args, **kwargs)
        return self._create_value_client("Line3d", Scene3dAPI(self._configuration).create_line(Line3dCreateRequest(**to_kwargs(options))))

    @overload
    def create_mesh(self) -> Mesh3d:
        """Create a mesh object in the 3d scene.

        Returns:
            Create a mesh object in the 3d scene.
        """
        ...

    @overload
    def create_mesh(self, name: Optional[str]) -> Mesh3d:
        """Create a mesh object in the 3d scene.

        Args:
            name: A label for debugging.

        Returns:
            Create a mesh object in the 3d scene.
        """
        ...

    @overload
    def create_mesh(self, options: Mesh3dCreateOptions) -> Mesh3d:
        """Create a mesh object in the 3d scene.

        Args:
            options: Create a 3D mesh node with optional name, texture, origin and bitmap size.

        Returns:
            Create a mesh object in the 3d scene.
        """
        ...

    def create_mesh(self, *args: object, **kwargs: object) -> Mesh3d:
        """Create a mesh object in the 3d scene.

        Returns:
            Create a mesh object in the 3d scene.
        """
        options = args[0] if args and isinstance(args[0], Mesh3dCreateOptions) else Mesh3dCreateOptions(*args, **kwargs)
        return self._create_value_client("Mesh3d", Scene3dAPI(self._configuration).create_mesh(Mesh3dCreateRequest(**to_kwargs(options))))

    @overload
    def create_node(self) -> Node3d:
        """Create a group node in the 3d scene.

        Returns:
            Create a group node in the 3d scene.
        """
        ...

    @overload
    def create_node(self, layer: Optional[OsbLayer]) -> Node3d:
        """Create a group node in the 3d scene.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.

        Returns:
            Create a group node in the 3d scene.
        """
        ...

    @overload
    def create_node(self, layer: Optional[OsbLayer], name: Optional[str]) -> Node3d:
        """Create a group node in the 3d scene.

        Args:
            layer: The target layer: an osu! layer assignment or a storyboard layer handle.
            name: A label for debugging.

        Returns:
            Create a group node in the 3d scene.
        """
        ...

    @overload
    def create_node(self, options: Node3dCreateOptions) -> Node3d:
        """Create a group node in the 3d scene.

        Args:
            options: A `Node3d.create` request: an empty group node.

        Returns:
            Create a group node in the 3d scene.
        """
        ...

    def create_node(self, *args: object, **kwargs: object) -> Node3d:
        """Create a group node in the 3d scene.

        Returns:
            Create a group node in the 3d scene.
        """
        options = args[0] if args and isinstance(args[0], Node3dCreateOptions) else Node3dCreateOptions(*args, **kwargs)
        return self._create_value_client("Node3d", Scene3dAPI(self._configuration).create_node(Node3dCreateRequest(**to_kwargs(options))))

    @overload
    def create_sprite(self, texturePath: str) -> Sprite3d:
        """Create a sprite object in the 3d scene.

        Args:
            texturePath: The sprite texture path.

        Returns:
            Create a sprite object in the 3d scene.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, additive: Optional[bool]) -> Sprite3d:
        """Create a sprite object in the 3d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.

        Returns:
            Create a sprite object in the 3d scene.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float]) -> Sprite3d:
        """Create a sprite object in the 3d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.

        Returns:
            Create a sprite object in the 3d scene.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int]) -> Sprite3d:
        """Create a sprite object in the 3d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.

        Returns:
            Create a sprite object in the 3d scene.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int], loopType: Optional[OsbLoopType]) -> Sprite3d:
        """Create a sprite object in the 3d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.
            loopType: Optional animation loop mode.

        Returns:
            Create a sprite object in the 3d scene.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int], loopType: Optional[OsbLoopType], name: Optional[str]) -> Sprite3d:
        """Create a sprite object in the 3d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.
            loopType: Optional animation loop mode.
            name: An optional sprite node name for generator lookups.

        Returns:
            Create a sprite object in the 3d scene.
        """
        ...

    @overload
    def create_sprite(self, texturePath: str, additive: Optional[bool], frameDelay: Optional[float], frames: Optional[int], loopType: Optional[OsbLoopType], name: Optional[str], origin: Optional[int]) -> Sprite3d:
        """Create a sprite object in the 3d scene.

        Args:
            texturePath: The sprite texture path.
            additive: Whether the sprite composites additively.
            frameDelay: Optional animation frame delay in milliseconds.
            frames: Optional animation frame count.
            loopType: Optional animation loop mode.
            name: An optional sprite node name for generator lookups.
            origin: The 3D anchor origin id (`0..8`).

        Returns:
            Create a sprite object in the 3d scene.
        """
        ...

    @overload
    def create_sprite(self, options: Sprite3dCreateOptions) -> Sprite3d:
        """Create a sprite object in the 3d scene.

        Args:
            options: Create a 3D sprite node value.

        Returns:
            Create a sprite object in the 3d scene.
        """
        ...

    def create_sprite(self, *args: object, **kwargs: object) -> Sprite3d:
        """Create a sprite object in the 3d scene.

        Returns:
            Create a sprite object in the 3d scene.
        """
        options = args[0] if args and isinstance(args[0], Sprite3dCreateOptions) else Sprite3dCreateOptions(*args, **kwargs)
        return self._create_value_client("Sprite3d", Scene3dAPI(self._configuration).create_sprite(Sprite3dCreateRequest(**to_kwargs(options))))

    @overload
    def create_triangle(self, texturePath: str) -> Triangle3d:
        """Create a triangle object in the 3d scene.

        Args:
            texturePath: The triangle texture path.

        Returns:
            Create a triangle object in the 3d scene.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]]) -> Triangle3d:
        """Create a triangle object in the 3d scene.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Create a triangle object in the 3d scene.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str]) -> Triangle3d:
        """Create a triangle object in the 3d scene.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            name: An optional triangle node name for generator lookups.

        Returns:
            Create a triangle object in the 3d scene.
        """
        ...

    @overload
    def create_triangle(self, texturePath: str, bitmapSize: Optional[List[float]], name: Optional[str], origin: Optional[int]) -> Triangle3d:
        """Create a triangle object in the 3d scene.

        Args:
            texturePath: The triangle texture path.
            bitmapSize: The texture size used for scale conversion.
            name: An optional triangle node name for generator lookups.
            origin: The triangle anchor origin id (`0..8`).

        Returns:
            Create a triangle object in the 3d scene.
        """
        ...

    @overload
    def create_triangle(self, options: Triangle3dCreateOptions) -> Triangle3d:
        """Create a triangle object in the 3d scene.

        Args:
            options: Create a 3D triangle node with optional texture, origin and bitmap size.

        Returns:
            Create a triangle object in the 3d scene.
        """
        ...

    def create_triangle(self, *args: object, **kwargs: object) -> Triangle3d:
        """Create a triangle object in the 3d scene.

        Returns:
            Create a triangle object in the 3d scene.
        """
        options = args[0] if args and isinstance(args[0], Triangle3dCreateOptions) else Triangle3dCreateOptions(*args, **kwargs)
        return self._create_value_client("Triangle3d", Scene3dAPI(self._configuration).create_triangle(Triangle3dCreateRequest(**to_kwargs(options))))

    @overload
    def get_animation(self) -> Animation3d:
        """Find an animation node in the 3d scene by index or name.

        Returns:
            Find an animation node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_animation(self, index: Optional[int]) -> Animation3d:
        """Find an animation node in the 3d scene by index or name.

        Args:
            index: The object index to look up.

        Returns:
            Find an animation node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_animation(self, index: Optional[int], name: Optional[str]) -> Animation3d:
        """Find an animation node in the 3d scene by index or name.

        Args:
            index: The object index to look up.
            name: The object name to look up.

        Returns:
            Find an animation node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_animation(self, options: RuntimeObjectLookupOptions) -> Animation3d:
        """Find an animation node in the 3d scene by index or name.

        Args:
            options: A generic object lookup request against a scene or the generator runtime.

        Returns:
            Find an animation node in the 3d scene by index or name.
        """
        ...

    def get_animation(self, *args: object, **kwargs: object) -> Animation3d:
        """Find an animation node in the 3d scene by index or name.

        Returns:
            Find an animation node in the 3d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], RuntimeObjectLookupOptions) else RuntimeObjectLookupOptions(*args, **kwargs)
        return self._create_value_client("Animation3d", Scene3dAPI(self._configuration).get_animation(RuntimeObjectLookupRequest(**to_kwargs(options), scene3d=self._bind_value(Scene3dModel, self._value))))

    @overload
    def get_camera(self) -> Union[Camera2d, Camera3d]:
        """Find a camera attached to the 3d scene by index or name.

        Returns:
            Find a camera attached to the 3d scene by index or name.
        """
        ...

    @overload
    def get_camera(self, index: Optional[int]) -> Union[Camera2d, Camera3d]:
        """Find a camera attached to the 3d scene by index or name.

        Args:
            index: The camera index to look up.

        Returns:
            Find a camera attached to the 3d scene by index or name.
        """
        ...

    @overload
    def get_camera(self, index: Optional[int], name: Optional[str]) -> Union[Camera2d, Camera3d]:
        """Find a camera attached to the 3d scene by index or name.

        Args:
            index: The camera index to look up.
            name: The camera name to look up.

        Returns:
            Find a camera attached to the 3d scene by index or name.
        """
        ...

    @overload
    def get_camera(self, options: SceneCameraLookupOptions) -> Union[Camera2d, Camera3d]:
        """Find a camera attached to the 3d scene by index or name.

        Args:
            options: A scene camera lookup request.

        Returns:
            Find a camera attached to the 3d scene by index or name.
        """
        ...

    def get_camera(self, *args: object, **kwargs: object) -> Union[Camera2d, Camera3d]:
        """Find a camera attached to the 3d scene by index or name.

        Returns:
            Find a camera attached to the 3d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], SceneCameraLookupOptions) else SceneCameraLookupOptions(*args, **kwargs)
        value = Scene3dAPI(self._configuration).get_camera(SceneCameraLookupRequest(**to_kwargs(options), scene3d=self._bind_value(Scene3dModel, self._value)))
        if getattr(value, "camera2d", None) is not None:
            return self._create_value_client("Camera2d", value.camera2d)
        return self._create_value_client("Camera3d", getattr(value, "camera3d", None))

    @overload
    def get_camera2d(self) -> Camera2d:
        """Find a 2D camera attached to the 3d scene by index or name.

        Returns:
            Find a 2D camera attached to the 3d scene by index or name.
        """
        ...

    @overload
    def get_camera2d(self, index: Optional[int]) -> Camera2d:
        """Find a 2D camera attached to the 3d scene by index or name.

        Args:
            index: The camera index to look up.

        Returns:
            Find a 2D camera attached to the 3d scene by index or name.
        """
        ...

    @overload
    def get_camera2d(self, index: Optional[int], name: Optional[str]) -> Camera2d:
        """Find a 2D camera attached to the 3d scene by index or name.

        Args:
            index: The camera index to look up.
            name: The camera name to look up.

        Returns:
            Find a 2D camera attached to the 3d scene by index or name.
        """
        ...

    @overload
    def get_camera2d(self, options: SceneCameraLookupOptions) -> Camera2d:
        """Find a 2D camera attached to the 3d scene by index or name.

        Args:
            options: A scene camera lookup request.

        Returns:
            Find a 2D camera attached to the 3d scene by index or name.
        """
        ...

    def get_camera2d(self, *args: object, **kwargs: object) -> Camera2d:
        """Find a 2D camera attached to the 3d scene by index or name.

        Returns:
            Find a 2D camera attached to the 3d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], SceneCameraLookupOptions) else SceneCameraLookupOptions(*args, **kwargs)
        return self._create_value_client("Camera2d", Scene3dAPI(self._configuration).get_camera2d(SceneCameraLookupRequest(**to_kwargs(options), scene3d=self._bind_value(Scene3dModel, self._value))))

    @overload
    def get_camera3d(self) -> Camera3d:
        """Find a 3D camera attached to the 3d scene by index or name.

        Returns:
            Find a 3D camera attached to the 3d scene by index or name.
        """
        ...

    @overload
    def get_camera3d(self, index: Optional[int]) -> Camera3d:
        """Find a 3D camera attached to the 3d scene by index or name.

        Args:
            index: The camera index to look up.

        Returns:
            Find a 3D camera attached to the 3d scene by index or name.
        """
        ...

    @overload
    def get_camera3d(self, index: Optional[int], name: Optional[str]) -> Camera3d:
        """Find a 3D camera attached to the 3d scene by index or name.

        Args:
            index: The camera index to look up.
            name: The camera name to look up.

        Returns:
            Find a 3D camera attached to the 3d scene by index or name.
        """
        ...

    @overload
    def get_camera3d(self, options: SceneCameraLookupOptions) -> Camera3d:
        """Find a 3D camera attached to the 3d scene by index or name.

        Args:
            options: A scene camera lookup request.

        Returns:
            Find a 3D camera attached to the 3d scene by index or name.
        """
        ...

    def get_camera3d(self, *args: object, **kwargs: object) -> Camera3d:
        """Find a 3D camera attached to the 3d scene by index or name.

        Returns:
            Find a 3D camera attached to the 3d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], SceneCameraLookupOptions) else SceneCameraLookupOptions(*args, **kwargs)
        return self._create_value_client("Camera3d", Scene3dAPI(self._configuration).get_camera3d(SceneCameraLookupRequest(**to_kwargs(options), scene3d=self._bind_value(Scene3dModel, self._value))))

    @overload
    def get_line(self) -> Line3d:
        """Find a line node in the 3d scene by index or name.

        Returns:
            Find a line node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_line(self, index: Optional[int]) -> Line3d:
        """Find a line node in the 3d scene by index or name.

        Args:
            index: The object index to look up.

        Returns:
            Find a line node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_line(self, index: Optional[int], name: Optional[str]) -> Line3d:
        """Find a line node in the 3d scene by index or name.

        Args:
            index: The object index to look up.
            name: The object name to look up.

        Returns:
            Find a line node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_line(self, options: RuntimeObjectLookupOptions) -> Line3d:
        """Find a line node in the 3d scene by index or name.

        Args:
            options: A generic object lookup request against a scene or the generator runtime.

        Returns:
            Find a line node in the 3d scene by index or name.
        """
        ...

    def get_line(self, *args: object, **kwargs: object) -> Line3d:
        """Find a line node in the 3d scene by index or name.

        Returns:
            Find a line node in the 3d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], RuntimeObjectLookupOptions) else RuntimeObjectLookupOptions(*args, **kwargs)
        return self._create_value_client("Line3d", Scene3dAPI(self._configuration).get_line(RuntimeObjectLookupRequest(**to_kwargs(options), scene3d=self._bind_value(Scene3dModel, self._value))))

    @overload
    def get_mesh(self) -> Mesh3d:
        """Find a mesh node in the 3d scene by index or name.

        Returns:
            Find a mesh node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_mesh(self, index: Optional[int]) -> Mesh3d:
        """Find a mesh node in the 3d scene by index or name.

        Args:
            index: The object index to look up.

        Returns:
            Find a mesh node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_mesh(self, index: Optional[int], name: Optional[str]) -> Mesh3d:
        """Find a mesh node in the 3d scene by index or name.

        Args:
            index: The object index to look up.
            name: The object name to look up.

        Returns:
            Find a mesh node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_mesh(self, options: RuntimeObjectLookupOptions) -> Mesh3d:
        """Find a mesh node in the 3d scene by index or name.

        Args:
            options: A generic object lookup request against a scene or the generator runtime.

        Returns:
            Find a mesh node in the 3d scene by index or name.
        """
        ...

    def get_mesh(self, *args: object, **kwargs: object) -> Mesh3d:
        """Find a mesh node in the 3d scene by index or name.

        Returns:
            Find a mesh node in the 3d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], RuntimeObjectLookupOptions) else RuntimeObjectLookupOptions(*args, **kwargs)
        return self._create_value_client("Mesh3d", Scene3dAPI(self._configuration).get_mesh(RuntimeObjectLookupRequest(**to_kwargs(options), scene3d=self._bind_value(Scene3dModel, self._value))))

    @overload
    def get_node(self) -> Node3d:
        """Find a node in the 3d scene by index or name.

        Returns:
            Find a node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_node(self, index: Optional[int]) -> Node3d:
        """Find a node in the 3d scene by index or name.

        Args:
            index: The object index to look up.

        Returns:
            Find a node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_node(self, index: Optional[int], name: Optional[str]) -> Node3d:
        """Find a node in the 3d scene by index or name.

        Args:
            index: The object index to look up.
            name: The object name to look up.

        Returns:
            Find a node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_node(self, options: RuntimeObjectLookupOptions) -> Node3d:
        """Find a node in the 3d scene by index or name.

        Args:
            options: A generic object lookup request against a scene or the generator runtime.

        Returns:
            Find a node in the 3d scene by index or name.
        """
        ...

    def get_node(self, *args: object, **kwargs: object) -> Node3d:
        """Find a node in the 3d scene by index or name.

        Returns:
            Find a node in the 3d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], RuntimeObjectLookupOptions) else RuntimeObjectLookupOptions(*args, **kwargs)
        return self._create_value_client("Node3d", Scene3dAPI(self._configuration).get_node(RuntimeObjectLookupRequest(**to_kwargs(options), scene3d=self._bind_value(Scene3dModel, self._value))))

    @overload
    def get_sprite(self) -> Sprite3d:
        """Find a sprite node in the 3d scene by index or name.

        Returns:
            Find a sprite node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_sprite(self, index: Optional[int]) -> Sprite3d:
        """Find a sprite node in the 3d scene by index or name.

        Args:
            index: The object index to look up.

        Returns:
            Find a sprite node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_sprite(self, index: Optional[int], name: Optional[str]) -> Sprite3d:
        """Find a sprite node in the 3d scene by index or name.

        Args:
            index: The object index to look up.
            name: The object name to look up.

        Returns:
            Find a sprite node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_sprite(self, options: RuntimeObjectLookupOptions) -> Sprite3d:
        """Find a sprite node in the 3d scene by index or name.

        Args:
            options: A generic object lookup request against a scene or the generator runtime.

        Returns:
            Find a sprite node in the 3d scene by index or name.
        """
        ...

    def get_sprite(self, *args: object, **kwargs: object) -> Sprite3d:
        """Find a sprite node in the 3d scene by index or name.

        Returns:
            Find a sprite node in the 3d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], RuntimeObjectLookupOptions) else RuntimeObjectLookupOptions(*args, **kwargs)
        return self._create_value_client("Sprite3d", Scene3dAPI(self._configuration).get_sprite(RuntimeObjectLookupRequest(**to_kwargs(options), scene3d=self._bind_value(Scene3dModel, self._value))))

    @overload
    def get_triangle(self) -> Triangle3d:
        """Find a triangle node in the 3d scene by index or name.

        Returns:
            Find a triangle node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_triangle(self, index: Optional[int]) -> Triangle3d:
        """Find a triangle node in the 3d scene by index or name.

        Args:
            index: The object index to look up.

        Returns:
            Find a triangle node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_triangle(self, index: Optional[int], name: Optional[str]) -> Triangle3d:
        """Find a triangle node in the 3d scene by index or name.

        Args:
            index: The object index to look up.
            name: The object name to look up.

        Returns:
            Find a triangle node in the 3d scene by index or name.
        """
        ...

    @overload
    def get_triangle(self, options: RuntimeObjectLookupOptions) -> Triangle3d:
        """Find a triangle node in the 3d scene by index or name.

        Args:
            options: A generic object lookup request against a scene or the generator runtime.

        Returns:
            Find a triangle node in the 3d scene by index or name.
        """
        ...

    def get_triangle(self, *args: object, **kwargs: object) -> Triangle3d:
        """Find a triangle node in the 3d scene by index or name.

        Returns:
            Find a triangle node in the 3d scene by index or name.
        """
        options = args[0] if args and isinstance(args[0], RuntimeObjectLookupOptions) else RuntimeObjectLookupOptions(*args, **kwargs)
        return self._create_value_client("Triangle3d", Scene3dAPI(self._configuration).get_triangle(RuntimeObjectLookupRequest(**to_kwargs(options), scene3d=self._bind_value(Scene3dModel, self._value))))

    def info(self) -> Scene3dInfo:
        """Return the 3d scene's identity, root, timeline and bake information.

        Returns:
            Return the 3d scene's identity, root, timeline and bake information.
        """
        return Scene3dAPI(self._configuration).info(Scene3dRequest(scene=self._bind_value(Scene3dModel, self._value)))

    @overload
    def opacity_at(self, time: float) -> float:
        """Sample the 3d scene's opacity at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d scene's opacity at a time.
        """
        ...

    @overload
    def opacity_at(self, options: Scene3dStateOptions) -> float:
        """Sample the 3d scene's opacity at a time.

        Args:
            options: A 3D scene sampling request.

        Returns:
            Sample the 3d scene's opacity at a time.
        """
        ...

    def opacity_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 3d scene's opacity at a time.

        Returns:
            Sample the 3d scene's opacity at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene3dStateOptions) else Scene3dStateOptions(*args, **kwargs)
        return Scene3dAPI(self._configuration).opacity_at(Scene3dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene3dModel, self._value))).value

    @overload
    def position_at(self, time: float) -> Vector3:
        """Sample the 3d scene's position at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d scene's position at a time.
        """
        ...

    @overload
    def position_at(self, options: Scene3dStateOptions) -> Vector3:
        """Sample the 3d scene's position at a time.

        Args:
            options: A 3D scene sampling request.

        Returns:
            Sample the 3d scene's position at a time.
        """
        ...

    def position_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 3d scene's position at a time.

        Returns:
            Sample the 3d scene's position at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene3dStateOptions) else Scene3dStateOptions(*args, **kwargs)
        return Scene3dAPI(self._configuration).position_at(Scene3dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene3dModel, self._value))).value

    @overload
    def rotation_at(self, time: float) -> float:
        """Sample the 3d scene's rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d scene's rotation at a time.
        """
        ...

    @overload
    def rotation_at(self, options: Scene3dStateOptions) -> float:
        """Sample the 3d scene's rotation at a time.

        Args:
            options: A 3D scene sampling request.

        Returns:
            Sample the 3d scene's rotation at a time.
        """
        ...

    def rotation_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 3d scene's rotation at a time.

        Returns:
            Sample the 3d scene's rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene3dStateOptions) else Scene3dStateOptions(*args, **kwargs)
        return Scene3dAPI(self._configuration).rotation_at(Scene3dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene3dModel, self._value))).value

    @overload
    def scale_at(self, time: float) -> Vector3:
        """Sample the 3d scene's scale at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d scene's scale at a time.
        """
        ...

    @overload
    def scale_at(self, options: Scene3dStateOptions) -> Vector3:
        """Sample the 3d scene's scale at a time.

        Args:
            options: A 3D scene sampling request.

        Returns:
            Sample the 3d scene's scale at a time.
        """
        ...

    def scale_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 3d scene's scale at a time.

        Returns:
            Sample the 3d scene's scale at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene3dStateOptions) else Scene3dStateOptions(*args, **kwargs)
        return Scene3dAPI(self._configuration).scale_at(Scene3dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene3dModel, self._value))).value

    @overload
    def set_initial_state(self) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.
            texturePath: The texture path.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str], thickness: Optional[List[Keyframe1]]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.
            texturePath: The texture path.
            thickness: The line thickness keyframes.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str], thickness: Optional[List[Keyframe1]], vertices: Optional[List[Vector3]]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.
            texturePath: The texture path.
            thickness: The line thickness keyframes.
            vertices: The mesh vertices.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, additive: Optional[bool], bitmapSize: Optional[List[float]], color: Optional[Color4], commandSplitThreshold: Optional[float], dimensions: Optional[Vector3], dofDisabled: Optional[bool], dofLevel: Optional[int], end: Optional[List[Keyframe3]], exclude: Optional[bool], faces: Optional[List[MeshFace]], layer: Optional[OsbLayer], lodDisabled: Optional[bool], lodLevel: Optional[int], materials: Optional[Any], name: Optional[str], opacity: Optional[float], orientation: Optional[Vector4], origin: Optional[int], pivot: Optional[Vector3], points: Optional[List[List[Keyframe3]]], position: Optional[Vector3], rotation: Optional[Vector3], rotationX: Optional[float], rotationY: Optional[float], rotationZ: Optional[float], scale: Optional[Vector3], start: Optional[List[Keyframe3]], texturePath: Optional[str], thickness: Optional[List[Keyframe1]], vertices: Optional[List[Vector3]], zDepth: Optional[float]) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            additive: Whether the object starts additive.
            bitmapSize: The texture size used for scale conversion.
            color: The initial tint color.
            commandSplitThreshold: The command split threshold for `.osb` export.
            dimensions: The object dimensions.
            dofDisabled: Whether depth-of-field processing is disabled.
            dofLevel: The active depth-of-field level.
            end: The line end keyframes.
            exclude: Whether the object is excluded from output.
            faces: The mesh faces.
            layer: The osu! layer assignment.
            lodDisabled: Whether level-of-detail processing is disabled.
            lodLevel: The active level-of-detail level.
            materials: Material name to sprite path.
            name: A label for debugging.
            opacity: The initial opacity in `0..=1`.
            orientation: The orientation quaternion.
            origin: The sprite anchor origin id (`0..8`).
            pivot: The local pivot.
            points: The triangle point channels.
            position: The initial position.
            rotation: The initial rotation.
            rotationX: The independent X rotation.
            rotationY: The independent Y rotation.
            rotationZ: The independent Z rotation.
            scale: The initial scale.
            start: The line start keyframes.
            texturePath: The texture path.
            thickness: The line thickness keyframes.
            vertices: The mesh vertices.
            zDepth: The painter's-algorithm depth.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    @overload
    def set_initial_state(self, options: Object3dConfigureOptions) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Args:
            options: Update a 3D object's initial state and flags.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        ...

    def set_initial_state(self, *args: object, **kwargs: object) -> Scene3dInfo:
        """Update the 3d scene's initial state and return its information.

        Returns:
            Update the 3d scene's initial state and return its information.
        """
        options = args[0] if args and isinstance(args[0], Object3dConfigureOptions) else Object3dConfigureOptions(*args, **kwargs)
        return Scene3dAPI(self._configuration).set_initial_state(Object3dConfigureRequest(**to_kwargs(options), object=self._bind_value(Object3d, self._value)))

    @overload
    def state_at(self, time: float) -> Scene3dState:
        """Sample the 3d scene's state at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d scene's state at a time.
        """
        ...

    @overload
    def state_at(self, options: Scene3dStateOptions) -> Scene3dState:
        """Sample the 3d scene's state at a time.

        Args:
            options: A 3D scene sampling request.

        Returns:
            Sample the 3d scene's state at a time.
        """
        ...

    def state_at(self, *args: object, **kwargs: object) -> Scene3dState:
        """Sample the 3d scene's state at a time.

        Returns:
            Sample the 3d scene's state at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene3dStateOptions) else Scene3dStateOptions(*args, **kwargs)
        return Scene3dAPI(self._configuration).state_at(Scene3dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene3dModel, self._value)))

    @overload
    def world_color_at(self, time: float) -> Color4:
        """Sample the 3d scene's world color at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d scene's world color at a time.
        """
        ...

    @overload
    def world_color_at(self, options: Scene3dStateOptions) -> Color4:
        """Sample the 3d scene's world color at a time.

        Args:
            options: A 3D scene sampling request.

        Returns:
            Sample the 3d scene's world color at a time.
        """
        ...

    def world_color_at(self, *args: object, **kwargs: object) -> Color4:
        """Sample the 3d scene's world color at a time.

        Returns:
            Sample the 3d scene's world color at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene3dStateOptions) else Scene3dStateOptions(*args, **kwargs)
        return Scene3dAPI(self._configuration).world_color_at(Scene3dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene3dModel, self._value))).value

    @overload
    def world_opacity_at(self, time: float) -> float:
        """Sample the 3d scene's world opacity at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d scene's world opacity at a time.
        """
        ...

    @overload
    def world_opacity_at(self, options: Scene3dStateOptions) -> float:
        """Sample the 3d scene's world opacity at a time.

        Args:
            options: A 3D scene sampling request.

        Returns:
            Sample the 3d scene's world opacity at a time.
        """
        ...

    def world_opacity_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 3d scene's world opacity at a time.

        Returns:
            Sample the 3d scene's world opacity at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene3dStateOptions) else Scene3dStateOptions(*args, **kwargs)
        return Scene3dAPI(self._configuration).world_opacity_at(Scene3dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene3dModel, self._value))).value

    @overload
    def world_position_at(self, time: float) -> Vector3:
        """Sample the 3d scene's world position at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d scene's world position at a time.
        """
        ...

    @overload
    def world_position_at(self, options: Scene3dStateOptions) -> Vector3:
        """Sample the 3d scene's world position at a time.

        Args:
            options: A 3D scene sampling request.

        Returns:
            Sample the 3d scene's world position at a time.
        """
        ...

    def world_position_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 3d scene's world position at a time.

        Returns:
            Sample the 3d scene's world position at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene3dStateOptions) else Scene3dStateOptions(*args, **kwargs)
        return Scene3dAPI(self._configuration).world_position_at(Scene3dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene3dModel, self._value))).value

    @overload
    def world_rotation_at(self, time: float) -> float:
        """Sample the 3d scene's world rotation at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d scene's world rotation at a time.
        """
        ...

    @overload
    def world_rotation_at(self, options: Scene3dStateOptions) -> float:
        """Sample the 3d scene's world rotation at a time.

        Args:
            options: A 3D scene sampling request.

        Returns:
            Sample the 3d scene's world rotation at a time.
        """
        ...

    def world_rotation_at(self, *args: object, **kwargs: object) -> float:
        """Sample the 3d scene's world rotation at a time.

        Returns:
            Sample the 3d scene's world rotation at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene3dStateOptions) else Scene3dStateOptions(*args, **kwargs)
        return Scene3dAPI(self._configuration).world_rotation_at(Scene3dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene3dModel, self._value))).value

    @overload
    def world_scale_at(self, time: float) -> Vector3:
        """Sample the 3d scene's world scale at a time.

        Args:
            time: The sample time in milliseconds.

        Returns:
            Sample the 3d scene's world scale at a time.
        """
        ...

    @overload
    def world_scale_at(self, options: Scene3dStateOptions) -> Vector3:
        """Sample the 3d scene's world scale at a time.

        Args:
            options: A 3D scene sampling request.

        Returns:
            Sample the 3d scene's world scale at a time.
        """
        ...

    def world_scale_at(self, *args: object, **kwargs: object) -> Vector3:
        """Sample the 3d scene's world scale at a time.

        Returns:
            Sample the 3d scene's world scale at a time.
        """
        options = args[0] if args and isinstance(args[0], Scene3dStateOptions) else Scene3dStateOptions(*args, **kwargs)
        return Scene3dAPI(self._configuration).world_scale_at(Scene3dStateRequest(**to_kwargs(options), scene=self._bind_value(Scene3dModel, self._value))).value
