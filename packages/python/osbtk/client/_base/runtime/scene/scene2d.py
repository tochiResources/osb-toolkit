from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.scene2d_api import Scene2dAPI
from osbtk.client._base.runtime.scene.storyboard_object_scene2d import StoryboardObjectScene2d as StoryboardObjectScene2dBase
from osbtk.models.storyboard.active_span import ActiveSpan
from osbtk.models.scene.camera3d_kind import Camera3dKind
from osbtk.models.color.color4 import Color4
from osbtk.models.storyboard.dof_sprite_info import DOFSpriteInfo
from osbtk.models.effects.effect import Effect
from osbtk.models.storyboard.lod_sprite_info import LODSpriteInfo
from osbtk.models.api.storyboard.node2d_create_request import Node2dCreateRequest
from osbtk.models.scene.occlusion_options import OcclusionOptions
from osbtk.models.core.osb_layer import OsbLayer
from osbtk.models.api.storyboard.runtime_object_lookup_request import RuntimeObjectLookupRequest
from osbtk.models.scene.scene2d import Scene2d as Scene2dModel
from osbtk.models.api.scene.scene2d_add_timeline_request import Scene2dAddTimelineRequest
from osbtk.models.api.scene.scene2d_configure_request import Scene2dConfigureRequest
from osbtk.models.scene.scene2d_info import Scene2dInfo
from osbtk.models.api.scene.scene2d_request import Scene2dRequest
from osbtk.models.scene.scene2d_state import Scene2dState
from osbtk.models.api.scene.scene2d_state_request import Scene2dStateRequest
from osbtk.models.api.scene.scene_camera3d_create_request import SceneCamera3dCreateRequest
from osbtk.models.api.scene.scene_camera_create_request import SceneCameraCreateRequest
from osbtk.models.api.scene.scene_camera_lookup_request import SceneCameraLookupRequest
from osbtk.models.timeline.timeline_context import TimelineContext
from osbtk.models.core.vector2 import Vector2
from osbtk.api_client import ApiClient
from osbtk.client.options import Node2dCreateOptions, RuntimeObjectLookupOptions, Scene2dAddTimelineOptions, Scene2dConfigureOptions, Scene2dStateOptions, SceneCamera3dCreateOptions, SceneCameraCreateOptions, SceneCameraLookupOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Scene2d(StoryboardObjectScene2dBase, ABC):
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

    def configure(self, options: Scene2dConfigureOptions) -> Scene2dInfo:
        """Set the 2d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

        Returns:
            Set the 2d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
        """
        return Scene2dAPI(self._configuration).configure(Scene2dConfigureRequest(**to_kwargs(options), scene=self._bind_value(Scene2dModel, self._value)))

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
    def create_camera2d(self, index: Optional[int], *, name: Optional[str] = None) -> Camera2d:
        """Create a 2D camera value for the 2d scene.

        Args:
            index: An optional camera selection index.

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
    def create_camera3d(self, index: Optional[int], *, kind: Optional[Camera3dKind] = None, name: Optional[str] = None, occlusion: Optional[OcclusionOptions] = None) -> Camera3d:
        """Create a 3D camera value for the 2d scene.

        Args:
            index: An optional camera selection index.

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
    def get_camera(self, index: Optional[int], *, name: Optional[str] = None) -> Union[Camera2d, Camera3d]:
        """Find a camera attached to the 2d scene by index or name.

        Args:
            index: The camera index to look up.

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
    def get_camera2d(self, index: Optional[int], *, name: Optional[str] = None) -> Camera2d:
        """Find a 2D camera attached to the 2d scene by index or name.

        Args:
            index: The camera index to look up.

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
    def get_camera3d(self, index: Optional[int], *, name: Optional[str] = None) -> Camera3d:
        """Find a 3D camera attached to the 2d scene by index or name.

        Args:
            index: The camera index to look up.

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
    def get_node(self, index: Optional[int], *, name: Optional[str] = None) -> Node2d:
        """Find a node in the 2d scene by index or name.

        Args:
            index: The object index to look up.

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
