from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.world_api import WorldAPI
from ....models.active_item_result import ActiveItemResult
from ....models.bake_options_input import BakeOptionsInput
from ....models.lod_sample_result import LodSampleResult
from ....models.scene_camera_value import SceneCameraValue
from ....models.scene_input import SceneInput
from ....models.scene_kind import SceneKind
from ....models.storyboard import Storyboard
from ....models.time_range_result import TimeRangeResult
from ....models.timeline_context_input import TimelineContextInput
from ....models.world_add_camera_request import WorldAddCameraRequest
from ....models.world_add_scene_request import WorldAddSceneRequest
from ....models.world_add_timeline_request import WorldAddTimelineRequest
from ....models.world_create_request import WorldCreateRequest
from ....models.world_distance_request import WorldDistanceRequest
from ....models.world_dof_result import WorldDofResult
from ....models.world_generate_request import WorldGenerateRequest
from ....models.world_input import WorldInput
from ....models.world_request import WorldRequest
from ....models.world_space_input import WorldSpaceInput
from ....models.world_space_result import WorldSpaceResult
from ....models.world_time_request import WorldTimeRequest
from ....client_support import Disposable
from ...options import WorldAddCameraOptions, WorldAddSceneOptions, WorldAddTimelineOptions, WorldCreateOptions, WorldDistanceOptions, WorldGenerateOptions, WorldOptions, WorldTimeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class World(Disposable, ABC):
    """The osb_client `World` abstract base client."""

    def __init__(self, api: WorldAPI) -> None:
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

    def __enter__(self) -> "World":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def active_camera(self, world: WorldInput) -> ActiveItemResult:
        """Select the active world camera: the active-command camera with the largest index.

        Args:
            world: The world to inspect.

        Returns:
            The active world camera selection
        """
        ...

    @overload
    def active_camera(self, world: WorldInput, time: Optional[float]) -> ActiveItemResult:
        """Select the active world camera: the active-command camera with the largest index.

        Args:
            world: The world to inspect.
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
        return self._api.active_camera(WorldTimeRequest(**to_kwargs(options)))

    @overload
    def active_scene(self, world: WorldInput) -> ActiveItemResult:
        """Select the active world scene: the active-command scene with the largest index.

        Args:
            world: The world to inspect.

        Returns:
            The active world scene selection
        """
        ...

    @overload
    def active_scene(self, world: WorldInput, time: Optional[float]) -> ActiveItemResult:
        """Select the active world scene: the active-command scene with the largest index.

        Args:
            world: The world to inspect.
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
        return self._api.active_scene(WorldTimeRequest(**to_kwargs(options)))

    @overload
    def active_timeline(self, world: WorldInput) -> ActiveItemResult:
        """Select the active world timeline: the active-command timeline with the largest index.

        Args:
            world: The world to inspect.

        Returns:
            The active world timeline selection
        """
        ...

    @overload
    def active_timeline(self, world: WorldInput, time: Optional[float]) -> ActiveItemResult:
        """Select the active world timeline: the active-command timeline with the largest index.

        Args:
            world: The world to inspect.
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
        return self._api.active_timeline(WorldTimeRequest(**to_kwargs(options)))

    @overload
    def add_camera(self, camera: SceneCameraValue, world: WorldInput) -> WorldInput:
        """Add a 2D or 3D camera node to a world; cameras may only belong to worlds, scenes and timelines.

        Args:
            camera: The camera to add.
            world: The world to update.

        Returns:
            The world with the camera added
        """
        ...

    @overload
    def add_camera(self, options: WorldAddCameraOptions) -> WorldInput:
        """Add a 2D or 3D camera node to a world; cameras may only belong to worlds, scenes and timelines.

        Args:
            options: Wire request for `World.addCamera` with its payload fields.

        Returns:
            The world with the camera added
        """
        ...

    def add_camera(self, *args: object, **kwargs: object) -> WorldInput:
        """Add a 2D or 3D camera node to a world; cameras may only belong to worlds, scenes and timelines.

        Returns:
            The world with the camera added
        """
        options = args[0] if args and isinstance(args[0], WorldAddCameraOptions) else WorldAddCameraOptions(*args, **kwargs)
        return self._api.add_camera(WorldAddCameraRequest(**to_kwargs(options)))

    @overload
    def add_scene(self, scene: SceneInput, world: WorldInput) -> WorldInput:
        """Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.

        Args:
            scene: The scene to add.
            world: The world to update.

        Returns:
            The world with the scene added
        """
        ...

    @overload
    def add_scene(self, options: WorldAddSceneOptions) -> WorldInput:
        """Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.

        Args:
            options: Wire request for `World.addScene` with its payload fields.

        Returns:
            The world with the scene added
        """
        ...

    def add_scene(self, *args: object, **kwargs: object) -> WorldInput:
        """Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.

        Returns:
            The world with the scene added
        """
        options = args[0] if args and isinstance(args[0], WorldAddSceneOptions) else WorldAddSceneOptions(*args, **kwargs)
        return self._api.add_scene(WorldAddSceneRequest(**to_kwargs(options)))

    @overload
    def add_timeline(self, timeline: TimelineContextInput, world: WorldInput) -> WorldInput:
        """Add a timeline context to a world; timelines may only belong to worlds and scenes.

        Args:
            timeline: The timeline to add.
            world: The world to update.

        Returns:
            The world with the timeline added
        """
        ...

    @overload
    def add_timeline(self, options: WorldAddTimelineOptions) -> WorldInput:
        """Add a timeline context to a world; timelines may only belong to worlds and scenes.

        Args:
            options: Wire request for `World.addTimeline` with its payload fields.

        Returns:
            The world with the timeline added
        """
        ...

    def add_timeline(self, *args: object, **kwargs: object) -> WorldInput:
        """Add a timeline context to a world; timelines may only belong to worlds and scenes.

        Returns:
            The world with the timeline added
        """
        options = args[0] if args and isinstance(args[0], WorldAddTimelineOptions) else WorldAddTimelineOptions(*args, **kwargs)
        return self._api.add_timeline(WorldAddTimelineRequest(**to_kwargs(options)))

    @overload
    def create(self) -> WorldInput:
        """Create an empty world value with its default 10x-50x scene-space configuration.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, kind: Optional[SceneKind]) -> WorldInput:
        """Create an empty world value with its default 10x-50x scene-space configuration.

        Args:
            kind: Optionally create an initial empty scene of this dimension in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, kind: Optional[SceneKind], name: Optional[str]) -> WorldInput:
        """Create an empty world value with its default 10x-50x scene-space configuration.

        Args:
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, kind: Optional[SceneKind], name: Optional[str], space: Optional[WorldSpaceInput]) -> WorldInput:
        """Create an empty world value with its default 10x-50x scene-space configuration.

        Args:
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            space: The world space configuration.

        Returns:
            The new world value
        """
        ...

    @overload
    def create(self, options: WorldCreateOptions) -> WorldInput:
        """Create an empty world value with its default 10x-50x scene-space configuration.

        Args:
            options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.

        Returns:
            The new world value
        """
        ...

    def create(self, *args: object, **kwargs: object) -> WorldInput:
        """Create an empty world value with its default 10x-50x scene-space configuration.

        Returns:
            The new world value
        """
        options = args[0] if args and isinstance(args[0], WorldCreateOptions) else WorldCreateOptions(*args, **kwargs)
        return self._api.create(WorldCreateRequest(**to_kwargs(options)))

    @overload
    def dof_at(self, distance: float, world: WorldInput) -> WorldDofResult:
        """Sample world-space depth-of-field opacity and blur for a camera distance.

        Args:
            distance: The distance in world units.
            world: The world to inspect.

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
        return self._api.dof_at(WorldDistanceRequest(**to_kwargs(options)))

    @overload
    def generate(self, world: WorldInput) -> Storyboard:
        """Bake a world's active scenes and cameras through its world space into a storyboard model.

        Args:
            world: The world to bake.

        Returns:
            The baked storyboard model
        """
        ...

    @overload
    def generate(self, world: WorldInput, options: Optional[BakeOptionsInput]) -> Storyboard:
        """Bake a world's active scenes and cameras through its world space into a storyboard model.

        Args:
            world: The world to bake.
            options: The bake options.

        Returns:
            The baked storyboard model
        """
        ...

    @overload
    def generate(self, options: WorldGenerateOptions) -> Storyboard:
        """Bake a world's active scenes and cameras through its world space into a storyboard model.

        Args:
            options: Wire request for `World.generate` with its payload fields.

        Returns:
            The baked storyboard model
        """
        ...

    def generate(self, *args: object, **kwargs: object) -> Storyboard:
        """Bake a world's active scenes and cameras through its world space into a storyboard model.

        Returns:
            The baked storyboard model
        """
        options = args[0] if args and isinstance(args[0], WorldGenerateOptions) else WorldGenerateOptions(*args, **kwargs)
        return self._api.generate(WorldGenerateRequest(**to_kwargs(options)))

    @overload
    def lod_at(self, distance: float, world: WorldInput) -> LodSampleResult:
        """Select the world-space LOD level for a distance in world units.

        Args:
            distance: The distance in world units.
            world: The world to inspect.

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
        return self._api.lod_at(WorldDistanceRequest(**to_kwargs(options)))

    @overload
    def space(self, world: WorldInput) -> WorldSpaceResult:
        """Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.

        Args:
            world: The world to inspect.

        Returns:
            The resolved world space
        """
        ...

    @overload
    def space(self, options: WorldOptions) -> WorldSpaceResult:
        """Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.

        Args:
            options: A world inspection request.

        Returns:
            The resolved world space
        """
        ...

    def space(self, *args: object, **kwargs: object) -> WorldSpaceResult:
        """Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.

        Returns:
            The resolved world space
        """
        options = args[0] if args and isinstance(args[0], WorldOptions) else WorldOptions(*args, **kwargs)
        return self._api.space(WorldRequest(**to_kwargs(options)))

    @overload
    def time_range(self, world: WorldInput) -> TimeRangeResult:
        """Return the keyframed time span across a world's scenes, cameras and timelines.

        Args:
            world: The world to inspect.

        Returns:
            The world's keyframed span
        """
        ...

    @overload
    def time_range(self, options: WorldOptions) -> TimeRangeResult:
        """Return the keyframed time span across a world's scenes, cameras and timelines.

        Args:
            options: A world inspection request.

        Returns:
            The world's keyframed span
        """
        ...

    def time_range(self, *args: object, **kwargs: object) -> TimeRangeResult:
        """Return the keyframed time span across a world's scenes, cameras and timelines.

        Returns:
            The world's keyframed span
        """
        options = args[0] if args and isinstance(args[0], WorldOptions) else WorldOptions(*args, **kwargs)
        return self._api.time_range(WorldRequest(**to_kwargs(options)))
