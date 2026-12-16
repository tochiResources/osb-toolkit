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
from osbtk.models.scene.node3d import Node3d
from osbtk.models.scene.scene import Scene
from osbtk.models.scene.scene_camera_value import SceneCameraValue
from osbtk.models.storyboard.storyboard import Storyboard
from osbtk.models.api.timeline.time_range_result import TimeRangeResult
from osbtk.models.timeline.timeline_context import TimelineContext
from osbtk.models.scene.transform_timeline3d import TransformTimeline3d
from osbtk.models.scene.world import World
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
from osbtk.client.options import WorldAddCameraOptions, WorldAddSceneOptions, WorldAddTimelineOptions, WorldCreateOptions, WorldDistanceOptions, WorldGenerateOptions, WorldOptions, WorldTimeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class World(ABC):
    """The stateless osb_client `World` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `World` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> WorldAPI:
        """Returns the generated `World` API bound to the stateless native bridge."""
        return WorldAPI(cls._configuration())

    @overload
    @classmethod
    def active_camera(cls, world: World) -> ActiveItemResult:
        """Select the active world camera: the active-command camera with the largest index.

        Args:
            world: The world to inspect.

        Returns:
            The active world camera selection
        """
        ...

    @overload
    @classmethod
    def active_camera(cls, world: World, time: Optional[float]) -> ActiveItemResult:
        """Select the active world camera: the active-command camera with the largest index.

        Args:
            world: The world to inspect.
            time: The query time in milliseconds (any time when omitted).

        Returns:
            The active world camera selection
        """
        ...

    @overload
    @classmethod
    def active_camera(cls, options: WorldTimeOptions) -> ActiveItemResult:
        """Select the active world camera: the active-command camera with the largest index.

        Args:
            options: A world active-selection query at a time.

        Returns:
            The active world camera selection
        """
        ...

    @classmethod
    def active_camera(cls, *args: object, **kwargs: object) -> ActiveItemResult:
        """Select the active world camera: the active-command camera with the largest index.

        Returns:
            The active world camera selection
        """
        options = args[0] if args and isinstance(args[0], WorldTimeOptions) else WorldTimeOptions(*args, **kwargs)
        return WorldAPI(cls._configuration()).active_camera(WorldTimeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def active_scene(cls, world: World) -> ActiveItemResult:
        """Select the active world scene: the active-command scene with the largest index.

        Args:
            world: The world to inspect.

        Returns:
            The active world scene selection
        """
        ...

    @overload
    @classmethod
    def active_scene(cls, world: World, time: Optional[float]) -> ActiveItemResult:
        """Select the active world scene: the active-command scene with the largest index.

        Args:
            world: The world to inspect.
            time: The query time in milliseconds (any time when omitted).

        Returns:
            The active world scene selection
        """
        ...

    @overload
    @classmethod
    def active_scene(cls, options: WorldTimeOptions) -> ActiveItemResult:
        """Select the active world scene: the active-command scene with the largest index.

        Args:
            options: A world active-selection query at a time.

        Returns:
            The active world scene selection
        """
        ...

    @classmethod
    def active_scene(cls, *args: object, **kwargs: object) -> ActiveItemResult:
        """Select the active world scene: the active-command scene with the largest index.

        Returns:
            The active world scene selection
        """
        options = args[0] if args and isinstance(args[0], WorldTimeOptions) else WorldTimeOptions(*args, **kwargs)
        return WorldAPI(cls._configuration()).active_scene(WorldTimeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def active_timeline(cls, world: World) -> ActiveItemResult:
        """Select the active world timeline: the active-command timeline with the largest index.

        Args:
            world: The world to inspect.

        Returns:
            The active world timeline selection
        """
        ...

    @overload
    @classmethod
    def active_timeline(cls, world: World, time: Optional[float]) -> ActiveItemResult:
        """Select the active world timeline: the active-command timeline with the largest index.

        Args:
            world: The world to inspect.
            time: The query time in milliseconds (any time when omitted).

        Returns:
            The active world timeline selection
        """
        ...

    @overload
    @classmethod
    def active_timeline(cls, options: WorldTimeOptions) -> ActiveItemResult:
        """Select the active world timeline: the active-command timeline with the largest index.

        Args:
            options: A world active-selection query at a time.

        Returns:
            The active world timeline selection
        """
        ...

    @classmethod
    def active_timeline(cls, *args: object, **kwargs: object) -> ActiveItemResult:
        """Select the active world timeline: the active-command timeline with the largest index.

        Returns:
            The active world timeline selection
        """
        options = args[0] if args and isinstance(args[0], WorldTimeOptions) else WorldTimeOptions(*args, **kwargs)
        return WorldAPI(cls._configuration()).active_timeline(WorldTimeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_camera(cls, camera: SceneCameraValue, world: World) -> World:
        """Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.

        Args:
            camera: The camera to add.
            world: The world to update.

        Returns:
            The world with the camera added
        """
        ...

    @overload
    @classmethod
    def add_camera(cls, options: WorldAddCameraOptions) -> World:
        """Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.

        Args:
            options: Wire request for `World.addCamera` with its payload fields.

        Returns:
            The world with the camera added
        """
        ...

    @classmethod
    def add_camera(cls, *args: object, **kwargs: object) -> World:
        """Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.

        Returns:
            The world with the camera added
        """
        options = args[0] if args and isinstance(args[0], WorldAddCameraOptions) else WorldAddCameraOptions(*args, **kwargs)
        return WorldAPI(cls._configuration()).add_camera(WorldAddCameraRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_scene(cls, scene: Scene, world: World) -> World:
        """Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.

        Args:
            scene: The scene to add.
            world: The world to update.

        Returns:
            The world with the scene added
        """
        ...

    @overload
    @classmethod
    def add_scene(cls, options: WorldAddSceneOptions) -> World:
        """Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.

        Args:
            options: Wire request for `World.addScene` with its payload fields.

        Returns:
            The world with the scene added
        """
        ...

    @classmethod
    def add_scene(cls, *args: object, **kwargs: object) -> World:
        """Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.

        Returns:
            The world with the scene added
        """
        options = args[0] if args and isinstance(args[0], WorldAddSceneOptions) else WorldAddSceneOptions(*args, **kwargs)
        return WorldAPI(cls._configuration()).add_scene(WorldAddSceneRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_timeline(cls, timeline: TimelineContext, world: World) -> World:
        """Add a timeline context to a world; timelines may only belong to worlds and scenes.

        Args:
            timeline: The timeline to add.
            world: The world to update.

        Returns:
            The world with the timeline added
        """
        ...

    @overload
    @classmethod
    def add_timeline(cls, options: WorldAddTimelineOptions) -> World:
        """Add a timeline context to a world; timelines may only belong to worlds and scenes.

        Args:
            options: Wire request for `World.addTimeline` with its payload fields.

        Returns:
            The world with the timeline added
        """
        ...

    @classmethod
    def add_timeline(cls, *args: object, **kwargs: object) -> World:
        """Add a timeline context to a world; timelines may only belong to worlds and scenes.

        Returns:
            The world with the timeline added
        """
        options = args[0] if args and isinstance(args[0], WorldAddTimelineOptions) else WorldAddTimelineOptions(*args, **kwargs)
        return WorldAPI(cls._configuration()).add_timeline(WorldAddTimelineRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create(cls) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    @classmethod
    def create(cls, children: Optional[List[Node3d]]) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.

        Returns:
            The new world value
        """
        ...

    @overload
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]]) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind]) -> World:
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
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str]) -> World:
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
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]]) -> World:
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
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]]) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]]) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]]) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]]) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]], rotationX: Optional[List[Keyframe1]]) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]]) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]]) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.
            rotationZ: World-root Z-axis rotation keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]], scale: Optional[List[Keyframe3]]) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
            rotationX: World-root X-axis rotation keyframes applied to elements in the world.
            rotationY: World-root Y-axis rotation keyframes applied to elements in the world.
            rotationZ: World-root Z-axis rotation keyframes applied to elements in the world.
            scale: World-root scale keyframes applied to elements in the world.

        Returns:
            The new world value
        """
        ...

    @overload
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]], scale: Optional[List[Keyframe3]], space: Optional[WorldSpace]) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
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
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]], scale: Optional[List[Keyframe3]], space: Optional[WorldSpace], timeline: Optional[TransformTimeline3d]) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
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
    @classmethod
    def create(cls, children: Optional[List[Node3d]], color: Optional[List[Keyframe4]], kind: Optional[DimensionKind], name: Optional[str], opacity: Optional[List[Keyframe1]], pivot: Optional[List[Keyframe3]], position: Optional[List[Keyframe3]], rotation: Optional[List[Keyframe3]], rotationQuaternion: Optional[List[Keyframe4]], rotationX: Optional[List[Keyframe1]], rotationY: Optional[List[Keyframe1]], rotationZ: Optional[List[Keyframe1]], scale: Optional[List[Keyframe3]], space: Optional[WorldSpace], timeline: Optional[TransformTimeline3d], zDepth: Optional[List[Keyframe1]]) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            children: Top-level nodes hosted by the world; they inherit the world node transform.
            color: World-root tint keyframes applied to elements in the world.
            kind: Optionally create an initial empty scene of this dimension in the world.
            name: An optional label for the world.
            opacity: World-root opacity keyframes applied to elements in the world.
            pivot: World-root pivot keyframes applied to elements in the world.
            position: World-root position keyframes applied to elements in the world.
            rotation: World-root Euler rotation keyframes in radians applied to elements in the world.
            rotationQuaternion: World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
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
    @classmethod
    def create(cls, options: WorldCreateOptions) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Args:
            options: Wire request for `World.create` / `Generator.createWorld` with its payload fields.

        Returns:
            The new world value
        """
        ...

    @classmethod
    def create(cls, *args: object, **kwargs: object) -> World:
        """Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.

        Returns:
            The new world value
        """
        options = args[0] if args and isinstance(args[0], WorldCreateOptions) else WorldCreateOptions(*args, **kwargs)
        return WorldAPI(cls._configuration()).create(WorldCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def dof_at(cls, distance: float, world: World) -> WorldDofResult:
        """Sample world-space depth-of-field opacity and blur for a camera distance.

        Args:
            distance: The distance in world units.
            world: The world to inspect.

        Returns:
            The world-space DOF sample
        """
        ...

    @overload
    @classmethod
    def dof_at(cls, options: WorldDistanceOptions) -> WorldDofResult:
        """Sample world-space depth-of-field opacity and blur for a camera distance.

        Args:
            options: A world distance query (LOD/DOF).

        Returns:
            The world-space DOF sample
        """
        ...

    @classmethod
    def dof_at(cls, *args: object, **kwargs: object) -> WorldDofResult:
        """Sample world-space depth-of-field opacity and blur for a camera distance.

        Returns:
            The world-space DOF sample
        """
        options = args[0] if args and isinstance(args[0], WorldDistanceOptions) else WorldDistanceOptions(*args, **kwargs)
        return WorldAPI(cls._configuration()).dof_at(WorldDistanceRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def generate(cls, world: World) -> Storyboard:
        """Bake a world's active scene or world elements through its active camera and world space into a storyboard model.

        Args:
            world: The world to bake.

        Returns:
            The baked storyboard model
        """
        ...

    @overload
    @classmethod
    def generate(cls, world: World, options: Optional[BakeOptions]) -> Storyboard:
        """Bake a world's active scene or world elements through its active camera and world space into a storyboard model.

        Args:
            world: The world to bake.
            options: The bake options.

        Returns:
            The baked storyboard model
        """
        ...

    @overload
    @classmethod
    def generate(cls, options: WorldGenerateOptions) -> Storyboard:
        """Bake a world's active scene or world elements through its active camera and world space into a storyboard model.

        Args:
            options: Wire request for `World.generate` with its payload fields.

        Returns:
            The baked storyboard model
        """
        ...

    @classmethod
    def generate(cls, *args: object, **kwargs: object) -> Storyboard:
        """Bake a world's active scene or world elements through its active camera and world space into a storyboard model.

        Returns:
            The baked storyboard model
        """
        options = args[0] if args and isinstance(args[0], WorldGenerateOptions) else WorldGenerateOptions(*args, **kwargs)
        return WorldAPI(cls._configuration()).generate(WorldGenerateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def lod_at(cls, distance: float, world: World) -> LodSampleResult:
        """Select the world-space LOD level for a distance in world units.

        Args:
            distance: The distance in world units.
            world: The world to inspect.

        Returns:
            The selected LOD level and detail scale
        """
        ...

    @overload
    @classmethod
    def lod_at(cls, options: WorldDistanceOptions) -> LodSampleResult:
        """Select the world-space LOD level for a distance in world units.

        Args:
            options: A world distance query (LOD/DOF).

        Returns:
            The selected LOD level and detail scale
        """
        ...

    @classmethod
    def lod_at(cls, *args: object, **kwargs: object) -> LodSampleResult:
        """Select the world-space LOD level for a distance in world units.

        Returns:
            The selected LOD level and detail scale
        """
        options = args[0] if args and isinstance(args[0], WorldDistanceOptions) else WorldDistanceOptions(*args, **kwargs)
        return WorldAPI(cls._configuration()).lod_at(WorldDistanceRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def space(cls, world: World) -> WorldSpaceResult:
        """Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.

        Args:
            world: The world to inspect.

        Returns:
            The resolved world space
        """
        ...

    @overload
    @classmethod
    def space(cls, options: WorldOptions) -> WorldSpaceResult:
        """Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.

        Args:
            options: A world inspection request.

        Returns:
            The resolved world space
        """
        ...

    @classmethod
    def space(cls, *args: object, **kwargs: object) -> WorldSpaceResult:
        """Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.

        Returns:
            The resolved world space
        """
        options = args[0] if args and isinstance(args[0], WorldOptions) else WorldOptions(*args, **kwargs)
        return WorldAPI(cls._configuration()).space(WorldRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def time_range(cls, world: World) -> TimeRangeResult:
        """Return the keyframed time span across a world's scenes, cameras, timelines and world elements.

        Args:
            world: The world to inspect.

        Returns:
            The world's keyframed span
        """
        ...

    @overload
    @classmethod
    def time_range(cls, options: WorldOptions) -> TimeRangeResult:
        """Return the keyframed time span across a world's scenes, cameras, timelines and world elements.

        Args:
            options: A world inspection request.

        Returns:
            The world's keyframed span
        """
        ...

    @classmethod
    def time_range(cls, *args: object, **kwargs: object) -> TimeRangeResult:
        """Return the keyframed time span across a world's scenes, cameras, timelines and world elements.

        Returns:
            The world's keyframed span
        """
        options = args[0] if args and isinstance(args[0], WorldOptions) else WorldOptions(*args, **kwargs)
        return WorldAPI(cls._configuration()).time_range(WorldRequest(**to_kwargs(options)))
