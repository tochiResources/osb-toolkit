from __future__ import annotations

from ....api.timeline_context_api import TimelineContextAPI
from ....models.beatmap import Beatmap
from ....models.mapset import Mapset
from ....models.optional_beatmap_result import OptionalBeatmapResult
from ....models.scene import Scene
from ....models.scene_camera_value import SceneCameraValue
from ....models.timeline_context import TimelineContext
from ....models.timeline_context_add_camera_request import TimelineContextAddCameraRequest
from ....models.timeline_context_add_scene_request import TimelineContextAddSceneRequest
from ....models.timeline_context_assign_difficulty_request import TimelineContextAssignDifficultyRequest
from ....models.timeline_context_assign_mapset_request import TimelineContextAssignMapsetRequest
from ....models.timeline_context_create_request import TimelineContextCreateRequest
from ....models.timeline_context_info import TimelineContextInfo
from ....models.timeline_context_request import TimelineContextRequest
from ....models.timeline_context_select_difficulty_request import TimelineContextSelectDifficultyRequest
from ....models.timeline_context_select_mapset_request import TimelineContextSelectMapsetRequest
from ....models.timeline_context_time_request import TimelineContextTimeRequest
from ...options import TimelineContextAddCameraOptions, TimelineContextAddSceneOptions, TimelineContextAssignDifficultyOptions, TimelineContextAssignMapsetOptions, TimelineContextCreateOptions, TimelineContextOptions, TimelineContextSelectDifficultyOptions, TimelineContextSelectMapsetOptions, TimelineContextTimeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class TimelineContext:
    """The stateless osb_client `TimelineContext` base client."""

    @classmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `TimelineContext` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> TimelineContextAPI:
        """Returns the generated `TimelineContext` API bound to the stateless native bridge."""
        return TimelineContextAPI(cls._configuration())

    @overload
    @classmethod
    def active_beatmap(cls, timeline: TimelineContext) -> OptionalBeatmapResult:
        """Return the active .osu beatmap selected by a timeline's mapset and difficulty context.

        Args:
            timeline: The timeline to inspect.

        Returns:
            The active beatmap selected by the timeline context
        """
        ...

    @overload
    @classmethod
    def active_beatmap(cls, options: TimelineContextOptions) -> OptionalBeatmapResult:
        """Return the active .osu beatmap selected by a timeline's mapset and difficulty context.

        Args:
            options: A timeline inspection request.

        Returns:
            The active beatmap selected by the timeline context
        """
        ...

    @classmethod
    def active_beatmap(cls, *args: object, **kwargs: object) -> OptionalBeatmapResult:
        """Return the active .osu beatmap selected by a timeline's mapset and difficulty context.

        Returns:
            The active beatmap selected by the timeline context
        """
        options = args[0] if args and isinstance(args[0], TimelineContextOptions) else TimelineContextOptions(*args, **kwargs)
        return cls._api().active_beatmap(TimelineContextRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_camera(cls, camera: SceneCameraValue, timeline: TimelineContext) -> TimelineContext:
        """Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.

        Args:
            camera: The camera to add.
            timeline: The timeline to update.

        Returns:
            The timeline with the camera added
        """
        ...

    @overload
    @classmethod
    def add_camera(cls, options: TimelineContextAddCameraOptions) -> TimelineContext:
        """Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.

        Args:
            options: Wire request for `TimelineContext.addCamera` with its payload fields.

        Returns:
            The timeline with the camera added
        """
        ...

    @classmethod
    def add_camera(cls, *args: object, **kwargs: object) -> TimelineContext:
        """Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.

        Returns:
            The timeline with the camera added
        """
        options = args[0] if args and isinstance(args[0], TimelineContextAddCameraOptions) else TimelineContextAddCameraOptions(*args, **kwargs)
        return cls._api().add_camera(TimelineContextAddCameraRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def add_scene(cls, scene: Scene, timeline: TimelineContext) -> TimelineContext:
        """Add a scene to a timeline context; scenes may belong to worlds and timelines.

        Args:
            scene: The scene to add.
            timeline: The timeline to update.

        Returns:
            The timeline with the scene added
        """
        ...

    @overload
    @classmethod
    def add_scene(cls, options: TimelineContextAddSceneOptions) -> TimelineContext:
        """Add a scene to a timeline context; scenes may belong to worlds and timelines.

        Args:
            options: Wire request for `TimelineContext.addScene` with its payload fields.

        Returns:
            The timeline with the scene added
        """
        ...

    @classmethod
    def add_scene(cls, *args: object, **kwargs: object) -> TimelineContext:
        """Add a scene to a timeline context; scenes may belong to worlds and timelines.

        Returns:
            The timeline with the scene added
        """
        options = args[0] if args and isinstance(args[0], TimelineContextAddSceneOptions) else TimelineContextAddSceneOptions(*args, **kwargs)
        return cls._api().add_scene(TimelineContextAddSceneRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def assign_difficulty(cls, beatmap: Beatmap, timeline: TimelineContext) -> TimelineContext:
        """Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.

        Args:
            beatmap: The `.osu` beatmap to assign as a difficulty.
            timeline: The timeline to update.

        Returns:
            The timeline with the difficulty assigned
        """
        ...

    @overload
    @classmethod
    def assign_difficulty(cls, beatmap: Beatmap, timeline: TimelineContext, mapset: Optional[str]) -> TimelineContext:
        """Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.

        Args:
            beatmap: The `.osu` beatmap to assign as a difficulty.
            timeline: The timeline to update.
            mapset: The target mapset name (defaults to the active mapset).

        Returns:
            The timeline with the difficulty assigned
        """
        ...

    @overload
    @classmethod
    def assign_difficulty(cls, beatmap: Beatmap, timeline: TimelineContext, mapset: Optional[str], select: Optional[bool]) -> TimelineContext:
        """Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.

        Args:
            beatmap: The `.osu` beatmap to assign as a difficulty.
            timeline: The timeline to update.
            mapset: The target mapset name (defaults to the active mapset).
            select: Whether to select the newly assigned difficulty (default `true`).

        Returns:
            The timeline with the difficulty assigned
        """
        ...

    @overload
    @classmethod
    def assign_difficulty(cls, options: TimelineContextAssignDifficultyOptions) -> TimelineContext:
        """Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.

        Args:
            options: Wire request for `TimelineContext.assignDifficulty` with its payload fields.

        Returns:
            The timeline with the difficulty assigned
        """
        ...

    @classmethod
    def assign_difficulty(cls, *args: object, **kwargs: object) -> TimelineContext:
        """Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.

        Returns:
            The timeline with the difficulty assigned
        """
        options = args[0] if args and isinstance(args[0], TimelineContextAssignDifficultyOptions) else TimelineContextAssignDifficultyOptions(*args, **kwargs)
        return cls._api().assign_difficulty(TimelineContextAssignDifficultyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def assign_mapset(cls, mapset: Mapset, timeline: TimelineContext) -> TimelineContext:
        """Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.

        Args:
            mapset: The mapset to assign (replaces a same-named mapset).
            timeline: The timeline to update.

        Returns:
            The timeline with the mapset assigned
        """
        ...

    @overload
    @classmethod
    def assign_mapset(cls, mapset: Mapset, timeline: TimelineContext, select: Optional[bool]) -> TimelineContext:
        """Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.

        Args:
            mapset: The mapset to assign (replaces a same-named mapset).
            timeline: The timeline to update.
            select: Whether to select the newly assigned mapset (default `true`).

        Returns:
            The timeline with the mapset assigned
        """
        ...

    @overload
    @classmethod
    def assign_mapset(cls, options: TimelineContextAssignMapsetOptions) -> TimelineContext:
        """Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.

        Args:
            options: Wire request for `TimelineContext.assignMapset` with its payload fields.

        Returns:
            The timeline with the mapset assigned
        """
        ...

    @classmethod
    def assign_mapset(cls, *args: object, **kwargs: object) -> TimelineContext:
        """Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.

        Returns:
            The timeline with the mapset assigned
        """
        options = args[0] if args and isinstance(args[0], TimelineContextAssignMapsetOptions) else TimelineContextAssignMapsetOptions(*args, **kwargs)
        return cls._api().assign_mapset(TimelineContextAssignMapsetRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def context_info(cls, timeline: TimelineContext) -> TimelineContextInfo:
        """Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.

        Args:
            timeline: The timeline to inspect.

        Returns:
            The timeline context information
        """
        ...

    @overload
    @classmethod
    def context_info(cls, timeline: TimelineContext, time: Optional[float]) -> TimelineContextInfo:
        """Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.

        Args:
            timeline: The timeline to inspect.
            time: The time in milliseconds used for the BPM sample (default `0`).

        Returns:
            The timeline context information
        """
        ...

    @overload
    @classmethod
    def context_info(cls, options: TimelineContextTimeOptions) -> TimelineContextInfo:
        """Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.

        Args:
            options: A timeline context info query at a time.

        Returns:
            The timeline context information
        """
        ...

    @classmethod
    def context_info(cls, *args: object, **kwargs: object) -> TimelineContextInfo:
        """Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.

        Returns:
            The timeline context information
        """
        options = args[0] if args and isinstance(args[0], TimelineContextTimeOptions) else TimelineContextTimeOptions(*args, **kwargs)
        return cls._api().context_info(TimelineContextTimeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def create(cls) -> TimelineContext:
        """Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.

        Returns:
            The new timeline context
        """
        ...

    @overload
    @classmethod
    def create(cls, endTime: Optional[float]) -> TimelineContext:
        """Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.

        Args:
            endTime: The timeline's end time in milliseconds.

        Returns:
            The new timeline context
        """
        ...

    @overload
    @classmethod
    def create(cls, endTime: Optional[float], index: Optional[int]) -> TimelineContext:
        """Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.

        Args:
            endTime: The timeline's end time in milliseconds.
            index: The timeline's selection index.

        Returns:
            The new timeline context
        """
        ...

    @overload
    @classmethod
    def create(cls, endTime: Optional[float], index: Optional[int], name: Optional[str]) -> TimelineContext:
        """Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.

        Args:
            endTime: The timeline's end time in milliseconds.
            index: The timeline's selection index.
            name: An optional label for the timeline.

        Returns:
            The new timeline context
        """
        ...

    @overload
    @classmethod
    def create(cls, endTime: Optional[float], index: Optional[int], name: Optional[str], startTime: Optional[float]) -> TimelineContext:
        """Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.

        Args:
            endTime: The timeline's end time in milliseconds.
            index: The timeline's selection index.
            name: An optional label for the timeline.
            startTime: The timeline's start time in milliseconds.

        Returns:
            The new timeline context
        """
        ...

    @overload
    @classmethod
    def create(cls, options: TimelineContextCreateOptions) -> TimelineContext:
        """Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.

        Args:
            options: Wire request for `TimelineContext.create` with its payload fields.

        Returns:
            The new timeline context
        """
        ...

    @classmethod
    def create(cls, *args: object, **kwargs: object) -> TimelineContext:
        """Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.

        Returns:
            The new timeline context
        """
        options = args[0] if args and isinstance(args[0], TimelineContextCreateOptions) else TimelineContextCreateOptions(*args, **kwargs)
        return cls._api().create(TimelineContextCreateRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def select_difficulty(cls, difficulty: str, timeline: TimelineContext) -> TimelineContext:
        """Switch a timeline's active .osu difficulty by name.

        Args:
            difficulty: The difficulty name (`.osu` `version`) to activate.
            timeline: The timeline to update.

        Returns:
            The timeline with the difficulty selected
        """
        ...

    @overload
    @classmethod
    def select_difficulty(cls, difficulty: str, timeline: TimelineContext, mapset: Optional[str]) -> TimelineContext:
        """Switch a timeline's active .osu difficulty by name.

        Args:
            difficulty: The difficulty name (`.osu` `version`) to activate.
            timeline: The timeline to update.
            mapset: The mapset name (defaults to the active mapset).

        Returns:
            The timeline with the difficulty selected
        """
        ...

    @overload
    @classmethod
    def select_difficulty(cls, options: TimelineContextSelectDifficultyOptions) -> TimelineContext:
        """Switch a timeline's active .osu difficulty by name.

        Args:
            options: Wire request for `TimelineContext.selectDifficulty` with its payload fields.

        Returns:
            The timeline with the difficulty selected
        """
        ...

    @classmethod
    def select_difficulty(cls, *args: object, **kwargs: object) -> TimelineContext:
        """Switch a timeline's active .osu difficulty by name.

        Returns:
            The timeline with the difficulty selected
        """
        options = args[0] if args and isinstance(args[0], TimelineContextSelectDifficultyOptions) else TimelineContextSelectDifficultyOptions(*args, **kwargs)
        return cls._api().select_difficulty(TimelineContextSelectDifficultyRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def select_mapset(cls, name: str, timeline: TimelineContext) -> TimelineContext:
        """Switch a timeline's active mapset by name.

        Args:
            name: The mapset name to activate.
            timeline: The timeline to update.

        Returns:
            The timeline with the mapset selected
        """
        ...

    @overload
    @classmethod
    def select_mapset(cls, options: TimelineContextSelectMapsetOptions) -> TimelineContext:
        """Switch a timeline's active mapset by name.

        Args:
            options: Wire request for `TimelineContext.selectMapset` with its payload fields.

        Returns:
            The timeline with the mapset selected
        """
        ...

    @classmethod
    def select_mapset(cls, *args: object, **kwargs: object) -> TimelineContext:
        """Switch a timeline's active mapset by name.

        Returns:
            The timeline with the mapset selected
        """
        options = args[0] if args and isinstance(args[0], TimelineContextSelectMapsetOptions) else TimelineContextSelectMapsetOptions(*args, **kwargs)
        return cls._api().select_mapset(TimelineContextSelectMapsetRequest(**to_kwargs(options)))
