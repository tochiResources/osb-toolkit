from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.scene.world_api import WorldAPI
from osbtk.models.api.timeline.active_item_result import ActiveItemResult
from osbtk.models.scene.bake_options import BakeOptions
from osbtk.models.scene.dimension_kind import DimensionKind
from osbtk.models.keyframe.keyframe1 import Keyframe1
from osbtk.models.keyframe.keyframe3 import Keyframe3
from osbtk.models.keyframe.keyframe4 import Keyframe4
from osbtk.models.api.media.lod_sample_result import LodSampleResult
from osbtk.models.storyboard.node3d import Node3d
from osbtk.models.scene.scene import Scene
from osbtk.models.scene.scene_camera_value import SceneCameraValue
from osbtk.models.storyboard.storyboard import Storyboard
from osbtk.models.api.timeline.time_range_result import TimeRangeResult
from osbtk.models.timeline.timeline_context import TimelineContext
from osbtk.models.storyboard.transform_timeline3d import TransformTimeline3d
from osbtk.models.scene.world import World as WorldModel
from osbtk.models.api.scene.world_add_camera_request import WorldAddCameraRequest
from osbtk.models.api.scene.world_add_scene_request import WorldAddSceneRequest
from osbtk.models.api.scene.world_add_timeline_request import WorldAddTimelineRequest
from osbtk.models.api.scene.world_create_request import WorldCreateRequest
from osbtk.models.api.scene.world_distance_request import WorldDistanceRequest
from osbtk.models.api.scene.world_dof_result import WorldDofResult
from osbtk.models.api.scene.world_generate_request import WorldGenerateRequest
from osbtk.models.api.scene.world_request import WorldRequest
from osbtk.models.scene.world_space import WorldSpace
from osbtk.models.api.scene.world_space_result import WorldSpaceResult
from osbtk.models.api.scene.world_time_request import WorldTimeRequest
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import WorldAddCameraOptions, WorldAddSceneOptions, WorldAddTimelineOptions, WorldCreateOptions, WorldDistanceOptions, WorldGenerateOptions, WorldTimeOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class World(Disposable, ABC):
    """The osb_client `World` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: WorldAPI) -> None:
        """Binds this client to its generated API client and runtime value."""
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

    def __enter__(self) -> "World":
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

    @staticmethod
    def _bind_value(model: Any, value: Any) -> Any:
        """Coerces the bound runtime value model to a request property model."""
        if isinstance(value, model):
            return value
        data = value.to_dict() if hasattr(value, "to_dict") else value
        return model.from_dict(data)

    @overload
    def active_camera(self) -> ActiveItemResult:
        """Select the active world camera: the active-command camera with the largest index.

        Returns:
            The active world camera selection
        """
        ...

    @overload
    def active_camera(self, time: Optional[float]) -> ActiveItemResult:
        """Select the active world camera: the active-command camera with the largest index.

        Args:
            time: The query time in milliseconds (any time when omitted).

        Returns:
            The active world camera selection
        """
        ...

    @overload
    def active_camera(self, options: WorldTimeOptions) -> ActiveItemResult:
        """Select the active world camera: the active-command camera with the largest index.

        Args:
            options: A world active-selection query at a time.

        Returns:
            The active world camera selection
        """
        ...

    def active_camera(self, *args: object, **kwargs: object) -> ActiveItemResult:
        """Select the active world camera: the active-command camera with the largest index.

        Returns:
            The active world camera selection
        """
        options = args[0] if args and isinstance(args[0], WorldTimeOptions) else WorldTimeOptions(*args, **kwargs)
        return WorldAPI(self._configuration).active_camera(WorldTimeRequest(**to_kwargs(options), world=self._bind_value(WorldModel, self._value)))

    @overload
    def active_scene(self) -> ActiveItemResult:
        """Select the active world scene: the active-command scene with the largest index.

        Returns:
            The active world scene selection
        """
        ...

    @overload
    def active_scene(self, time: Optional[float]) -> ActiveItemResult:
        """Select the active world scene: the active-command scene with the largest index.

        Args:
            time: The query time in milliseconds (any time when omitted).

        Returns:
            The active world scene selection
        """
        ...

    @overload
    def active_scene(self, options: WorldTimeOptions) -> ActiveItemResult:
        """Select the active world scene: the active-command scene with the largest index.

        Args:
            options: A world active-selection query at a time.

        Returns:
            The active world scene selection
        """
        ...

    def active_scene(self, *args: object, **kwargs: object) -> ActiveItemResult:
        """Select the active world scene: the active-command scene with the largest index.

        Returns:
            The active world scene selection
        """
        options = args[0] if args and isinstance(args[0], WorldTimeOptions) else WorldTimeOptions(*args, **kwargs)
        return WorldAPI(self._configuration).active_scene(WorldTimeRequest(**to_kwargs(options), world=self._bind_value(WorldModel, self._value)))

    @overload
    def active_timeline(self) -> ActiveItemResult:
        """Select the active world timeline: the active-command timeline with the largest index.

        Returns:
            The active world timeline selection
        """
        ...

    @overload
    def active_timeline(self, time: Optional[float]) -> ActiveItemResult:
        """Select the active world timeline: the active-command timeline with the largest index.

        Args:
            time: The query time in milliseconds (any time when omitted).

        Returns:
            The active world timeline selection
        """
        ...

    @overload
    def active_timeline(self, options: WorldTimeOptions) -> ActiveItemResult:
        """Select the active world timeline: the active-command timeline with the largest index.

        Args:
            options: A world active-selection query at a time.

        Returns:
            The active world timeline selection
        """
        ...

    def active_timeline(self, *args: object, **kwargs: object) -> ActiveItemResult:
        """Select the active world timeline: the active-command timeline with the largest index.

        Returns:
            The active world timeline selection
        """
        options = args[0] if args and isinstance(args[0], WorldTimeOptions) else WorldTimeOptions(*args, **kwargs)
        return WorldAPI(self._configuration).active_timeline(WorldTimeRequest(**to_kwargs(options), world=self._bind_value(WorldModel, self._value)))

    @overload
    def add_camera(self, camera: SceneCameraValue) -> WorldRuntime:
        """Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.

        Args:
            camera: The camera to add.

        Returns:
            The world with the camera added
        """
        ...

    @overload
    def add_camera(self, options: WorldAddCameraOptions) -> WorldRuntime:
        """Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.

        Args:
            options: Wire request for `World.addCamera` with its payload fields.

        Returns:
            The world with the camera added
        """
        ...

    def add_camera(self, *args: object, **kwargs: object) -> WorldRuntime:
        """Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.

        Returns:
            The world with the camera added
        """
        options = args[0] if args and isinstance(args[0], WorldAddCameraOptions) else WorldAddCameraOptions(*args, **kwargs)
        return self._create_value_client("World", WorldAPI(self._configuration).add_camera(WorldAddCameraRequest(**to_kwargs(options), world=self._bind_value(WorldModel, self._value))))

    @overload
    def add_scene(self, scene: Scene) -> WorldRuntime:
        """Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.

        Args:
            scene: The scene to add.

        Returns:
            The world with the scene added
        """
        ...

    @overload
    def add_scene(self, options: WorldAddSceneOptions) -> WorldRuntime:
        """Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.

        Args:
            options: Wire request for `World.addScene` with its payload fields.

        Returns:
            The world with the scene added
        """
        ...

    def add_scene(self, *args: object, **kwargs: object) -> WorldRuntime:
        """Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.

        Returns:
            The world with the scene added
        """
        options = args[0] if args and isinstance(args[0], WorldAddSceneOptions) else WorldAddSceneOptions(*args, **kwargs)
        return self._create_value_client("World", WorldAPI(self._configuration).add_scene(WorldAddSceneRequest(**to_kwargs(options), world=self._bind_value(WorldModel, self._value))))

    @overload
    def add_timeline(self, timeline: TimelineContext) -> WorldRuntime:
        """Add a timeline context to a world; timelines may only belong to worlds and scenes.

        Args:
            timeline: The timeline to add.

        Returns:
            The world with the timeline added
        """
        ...

    @overload
    def add_timeline(self, options: WorldAddTimelineOptions) -> WorldRuntime:
        """Add a timeline context to a world; timelines may only belong to worlds and scenes.

        Args:
            options: Wire request for `World.addTimeline` with its payload fields.

        Returns:
            The world with the timeline added
        """
        ...

    def add_timeline(self, *args: object, **kwargs: object) -> WorldRuntime:
        """Add a timeline context to a world; timelines may only belong to worlds and scenes.

        Returns:
            The world with the timeline added
        """
        options = args[0] if args and isinstance(args[0], WorldAddTimelineOptions) else WorldAddTimelineOptions(*args, **kwargs)
        return self._create_value_client("World", WorldAPI(self._configuration).add_timeline(WorldAddTimelineRequest(**to_kwargs(options), world=self._bind_value(WorldModel, self._value))))

    @overload
    def create(self) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], orientation: Optional[List[Keyframe4]]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            orientation: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], orientation: Optional[List[Keyframe4]], pivot: Optional[List[Keyframe3]]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            orientation: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], orientation: Optional[List[Keyframe4]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            orientation: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], orientation: Optional[List[Keyframe4]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            orientation: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], orientation: Optional[List[Keyframe4]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationX: Optional[List[Keyframe1]]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            orientation: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], orientation: Optional[List[Keyframe4]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            orientation: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], orientation: Optional[List[Keyframe4]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            orientation: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.
            rotationZ: World-root Z-axis rotation keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], orientation: Optional[List[Keyframe4]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]], scale: Optional[List[Keyframe3]]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            orientation: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.
            rotationZ: World-root Z-axis rotation keyframes applied to elements in the world.
            scale: World-root scale keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], orientation: Optional[List[Keyframe4]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]], scale: Optional[List[Keyframe3]], space: Optional[WorldSpace]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            orientation: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.
            rotationZ: World-root Z-axis rotation keyframes applied to elements in the world.
            scale: World-root scale keyframes applied to elements in the world.
            space: The world space configuration.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], orientation: Optional[List[Keyframe4]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]], scale: Optional[List[Keyframe3]], space: Optional[WorldSpace], timeline: Optional[TransformTimeline3d]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            orientation: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.
            rotationZ: World-root Z-axis rotation keyframes applied to elements in the world.
            scale: World-root scale keyframes applied to elements in the world.
            space: The world space configuration.
            timeline: The world node's per-field transform timeline applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], orientation: Optional[List[Keyframe4]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]], scale: Optional[List[Keyframe3]], space: Optional[WorldSpace], timeline: Optional[TransformTimeline3d], zDepth: Optional[List[Keyframe1]]) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            orientation: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.
            rotationZ: World-root Z-axis rotation keyframes applied to elements in the world.
            scale: World-root scale keyframes applied to elements in the world.
            space: The world space configuration.
            timeline: The world node's per-field transform timeline applied to elements in the world.
            zDepth: World-root depth-offset keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, options: WorldCreateOptions) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.

        Returns:
            The new world value
        """
        ...

    def create(self, *args: object, **kwargs: object) -> WorldRuntime:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Returns:
            The new world value
        """
        options = args[0] if args and isinstance(args[0], WorldCreateOptions) else WorldCreateOptions(*args, **kwargs)
        return self._create_value_client("World", WorldAPI(self._configuration).create(WorldCreateRequest(**to_kwargs(options))))

    @overload
    def dof_at(self, distance: float) -> WorldDofResult:
        """Sample world-space depth-of-field opacity and blur for a camera distance.

        Args:
            distance: The distance in world units.

        Returns:
            The world-space DOF sample
        """
        ...

    @overload
    def dof_at(self, options: WorldDistanceOptions) -> WorldDofResult:
        """Sample world-space depth-of-field opacity and blur for a camera distance.

        Args:
            options: A world distance query (LOD/DOF).

        Returns:
            The world-space DOF sample
        """
        ...

    def dof_at(self, *args: object, **kwargs: object) -> WorldDofResult:
        """Sample world-space depth-of-field opacity and blur for a camera distance.

        Returns:
            The world-space DOF sample
        """
        options = args[0] if args and isinstance(args[0], WorldDistanceOptions) else WorldDistanceOptions(*args, **kwargs)
        return WorldAPI(self._configuration).dof_at(WorldDistanceRequest(**to_kwargs(options), world=self._bind_value(WorldModel, self._value)))

    @overload
    def generate(self) -> Storyboard:
        """Bake a world's active scene or world elements through its active camera and world space into a storyboard model.

        Returns:
            The baked storyboard model
        """
        ...

    @overload
    def generate(self, options: Optional[BakeOptions]) -> Storyboard:
        """Bake a world's active scene or world elements through its active camera and world space into a storyboard model.

        Args:
            options: The bake options.

        Returns:
            The baked storyboard model
        """
        ...

    @overload
    def generate(self, options: WorldGenerateOptions) -> Storyboard:
        """Bake a world's active scene or world elements through its active camera and world space into a storyboard model.

        Args:
            options: Wire request for `World.generate` with its payload fields.

        Returns:
            The baked storyboard model
        """
        ...

    def generate(self, *args: object, **kwargs: object) -> Storyboard:
        """Bake a world's active scene or world elements through its active camera and world space into a storyboard model.

        Returns:
            The baked storyboard model
        """
        options = args[0] if args and isinstance(args[0], WorldGenerateOptions) else WorldGenerateOptions(*args, **kwargs)
        return WorldAPI(self._configuration).generate(WorldGenerateRequest(**to_kwargs(options), world=self._bind_value(WorldModel, self._value)))

    @overload
    def lod_at(self, distance: float) -> LodSampleResult:
        """Select the world-space LOD level for a distance in world units.

        Args:
            distance: The distance in world units.

        Returns:
            The selected LOD level and detail scale
        """
        ...

    @overload
    def lod_at(self, options: WorldDistanceOptions) -> LodSampleResult:
        """Select the world-space LOD level for a distance in world units.

        Args:
            options: A world distance query (LOD/DOF).

        Returns:
            The selected LOD level and detail scale
        """
        ...

    def lod_at(self, *args: object, **kwargs: object) -> LodSampleResult:
        """Select the world-space LOD level for a distance in world units.

        Returns:
            The selected LOD level and detail scale
        """
        options = args[0] if args and isinstance(args[0], WorldDistanceOptions) else WorldDistanceOptions(*args, **kwargs)
        return WorldAPI(self._configuration).lod_at(WorldDistanceRequest(**to_kwargs(options), world=self._bind_value(WorldModel, self._value)))

    def space(self) -> WorldSpaceResult:
        """Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.

        Returns:
            The resolved world space
        """
        return WorldAPI(self._configuration).space(WorldRequest(world=self._bind_value(WorldModel, self._value)))

    def time_range(self) -> TimeRangeResult:
        """Return the keyframed time span across a world's scenes, cameras, timelines and world elements.

        Returns:
            The world's keyframed span
        """
        return WorldAPI(self._configuration).time_range(WorldRequest(world=self._bind_value(WorldModel, self._value)))
