from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.timeline_context_api import TimelineContextAPI
from ....models.beatmap import Beatmap
from ....models.mapset_input import MapsetInput
from ....models.optional_beatmap_result import OptionalBeatmapResult
from ....models.scene_camera_value import SceneCameraValue
from ....models.scene_input import SceneInput
from ....models.timeline_context_add_camera_request import TimelineContextAddCameraRequest
from ....models.timeline_context_add_scene_request import TimelineContextAddSceneRequest
from ....models.timeline_context_assign_difficulty_request import TimelineContextAssignDifficultyRequest
from ....models.timeline_context_assign_mapset_request import TimelineContextAssignMapsetRequest
from ....models.timeline_context_create_request import TimelineContextCreateRequest
from ....models.timeline_context_info import TimelineContextInfo
from ....models.timeline_context_input import TimelineContextInput
from ....models.timeline_context_request import TimelineContextRequest
from ....models.timeline_context_select_difficulty_request import TimelineContextSelectDifficultyRequest
from ....models.timeline_context_select_mapset_request import TimelineContextSelectMapsetRequest
from ....models.timeline_context_time_request import TimelineContextTimeRequest
from ....client_support import Disposable
from ...options import TimelineContextAddCameraOptions, TimelineContextAddSceneOptions, TimelineContextAssignDifficultyOptions, TimelineContextAssignMapsetOptions, TimelineContextCreateOptions, TimelineContextOptions, TimelineContextSelectDifficultyOptions, TimelineContextSelectMapsetOptions, TimelineContextTimeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class TimelineContext(Disposable, ABC):
    """The osb_client `TimelineContext` abstract base client."""

    def __init__(self, api: TimelineContextAPI) -> None:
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

    def __enter__(self) -> "TimelineContext":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def active_beatmap(self, timeline: TimelineContextInput) -> OptionalBeatmapResult:
        """Return the active .osu beatmap selected by a timeline's mapset and difficulty context.

        Args:
            timeline: The timeline to inspect.

        Returns:
            The active beatmap selected by the timeline context
        """
        ...

    @overload
    def active_beatmap(self, options: TimelineContextOptions) -> OptionalBeatmapResult:
        """Return the active .osu beatmap selected by a timeline's mapset and difficulty context.

        Args:
            options: A timeline inspection request.

        Returns:
            The active beatmap selected by the timeline context
        """
        ...

    def active_beatmap(self, *args: object, **kwargs: object) -> OptionalBeatmapResult:
        """Return the active .osu beatmap selected by a timeline's mapset and difficulty context.

        Returns:
            The active beatmap selected by the timeline context
        """
        options = args[0] if args and isinstance(args[0], TimelineContextOptions) else TimelineContextOptions(*args, **kwargs)
        return self._api.active_beatmap(TimelineContextRequest(**to_kwargs(options)))

    @overload
    def add_camera(self, camera: SceneCameraValue, timeline: TimelineContextInput) -> TimelineContextInput:
        """Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.

        Args:
            camera: The camera to add.
            timeline: The timeline to update.

        Returns:
            The timeline with the camera added
        """
        ...

    @overload
    def add_camera(self, options: TimelineContextAddCameraOptions) -> TimelineContextInput:
        """Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.

        Args:
            options: Wire request for `TimelineContext.addCamera` with its payload fields.

        Returns:
            The timeline with the camera added
        """
        ...

    def add_camera(self, *args: object, **kwargs: object) -> TimelineContextInput:
        """Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.

        Returns:
            The timeline with the camera added
        """
        options = args[0] if args and isinstance(args[0], TimelineContextAddCameraOptions) else TimelineContextAddCameraOptions(*args, **kwargs)
        return self._api.add_camera(TimelineContextAddCameraRequest(**to_kwargs(options)))

    @overload
    def add_scene(self, scene: SceneInput, timeline: TimelineContextInput) -> TimelineContextInput:
        """Add a scene to a timeline context; scenes may belong to worlds and timelines.

        Args:
            scene: The scene to add.
            timeline: The timeline to update.

        Returns:
            The timeline with the scene added
        """
        ...

    @overload
    def add_scene(self, options: TimelineContextAddSceneOptions) -> TimelineContextInput:
        """Add a scene to a timeline context; scenes may belong to worlds and timelines.

        Args:
            options: Wire request for `TimelineContext.addScene` with its payload fields.

        Returns:
            The timeline with the scene added
        """
        ...

    def add_scene(self, *args: object, **kwargs: object) -> TimelineContextInput:
        """Add a scene to a timeline context; scenes may belong to worlds and timelines.

        Returns:
            The timeline with the scene added
        """
        options = args[0] if args and isinstance(args[0], TimelineContextAddSceneOptions) else TimelineContextAddSceneOptions(*args, **kwargs)
        return self._api.add_scene(TimelineContextAddSceneRequest(**to_kwargs(options)))

    @overload
    def assign_difficulty(self, beatmap: Beatmap, timeline: TimelineContextInput) -> TimelineContextInput:
        """Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.

        Args:
            beatmap: The `.osu` beatmap to assign as a difficulty.
            timeline: The timeline to update.

        Returns:
            The timeline with the difficulty assigned
        """
        ...

    @overload
    def assign_difficulty(self, beatmap: Beatmap, timeline: TimelineContextInput, mapset: Optional[str]) -> TimelineContextInput:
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
    def assign_difficulty(self, beatmap: Beatmap, timeline: TimelineContextInput, mapset: Optional[str], select: Optional[bool]) -> TimelineContextInput:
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
    def assign_difficulty(self, options: TimelineContextAssignDifficultyOptions) -> TimelineContextInput:
        """Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.

        Args:
            options: Wire request for `TimelineContext.assignDifficulty` with its payload fields.

        Returns:
            The timeline with the difficulty assigned
        """
        ...

    def assign_difficulty(self, *args: object, **kwargs: object) -> TimelineContextInput:
        """Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.

        Returns:
            The timeline with the difficulty assigned
        """
        options = args[0] if args and isinstance(args[0], TimelineContextAssignDifficultyOptions) else TimelineContextAssignDifficultyOptions(*args, **kwargs)
        return self._api.assign_difficulty(TimelineContextAssignDifficultyRequest(**to_kwargs(options)))

    @overload
    def assign_mapset(self, mapset: MapsetInput, timeline: TimelineContextInput) -> TimelineContextInput:
        """Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.

        Args:
            mapset: The mapset to assign (replaces a same-named mapset).
            timeline: The timeline to update.

        Returns:
            The timeline with the mapset assigned
        """
        ...

    @overload
    def assign_mapset(self, mapset: MapsetInput, timeline: TimelineContextInput, select: Optional[bool]) -> TimelineContextInput:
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
    def assign_mapset(self, options: TimelineContextAssignMapsetOptions) -> TimelineContextInput:
        """Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.

        Args:
            options: Wire request for `TimelineContext.assignMapset` with its payload fields.

        Returns:
            The timeline with the mapset assigned
        """
        ...

    def assign_mapset(self, *args: object, **kwargs: object) -> TimelineContextInput:
        """Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.

        Returns:
            The timeline with the mapset assigned
        """
        options = args[0] if args and isinstance(args[0], TimelineContextAssignMapsetOptions) else TimelineContextAssignMapsetOptions(*args, **kwargs)
        return self._api.assign_mapset(TimelineContextAssignMapsetRequest(**to_kwargs(options)))

    @overload
    def context_info(self, timeline: TimelineContextInput) -> TimelineContextInfo:
        """Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.

        Args:
            timeline: The timeline to inspect.

        Returns:
            The timeline context information
        """
        ...

    @overload
    def context_info(self, timeline: TimelineContextInput, time: Optional[float]) -> TimelineContextInfo:
        """Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.

        Args:
            timeline: The timeline to inspect.
            time: The time in milliseconds used for the BPM sample (default `0`).

        Returns:
            The timeline context information
        """
        ...

    @overload
    def context_info(self, options: TimelineContextTimeOptions) -> TimelineContextInfo:
        """Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.

        Args:
            options: A timeline context info query at a time.

        Returns:
            The timeline context information
        """
        ...

    def context_info(self, *args: object, **kwargs: object) -> TimelineContextInfo:
        """Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.

        Returns:
            The timeline context information
        """
        options = args[0] if args and isinstance(args[0], TimelineContextTimeOptions) else TimelineContextTimeOptions(*args, **kwargs)
        return self._api.context_info(TimelineContextTimeRequest(**to_kwargs(options)))

    @overload
    def create(self) -> TimelineContextInput:
        """Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.

        Returns:
            The new timeline context
        """
        ...

    @overload
    def create(self, endTime: Optional[float]) -> TimelineContextInput:
        """Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.

        Args:
            endTime: The timeline's end time in milliseconds.

        Returns:
            The new timeline context
        """
        ...

    @overload
    def create(self, endTime: Optional[float], index: Optional[int]) -> TimelineContextInput:
        """Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.

        Args:
            endTime: The timeline's end time in milliseconds.
            index: The timeline's selection index.

        Returns:
            The new timeline context
        """
        ...

    @overload
    def create(self, endTime: Optional[float], index: Optional[int], name: Optional[str]) -> TimelineContextInput:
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
    def create(self, endTime: Optional[float], index: Optional[int], name: Optional[str], startTime: Optional[float]) -> TimelineContextInput:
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
    def create(self, options: TimelineContextCreateOptions) -> TimelineContextInput:
        """Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.

        Args:
            options: Wire request for `TimelineContext.create` with its payload fields.

        Returns:
            The new timeline context
        """
        ...

    def create(self, *args: object, **kwargs: object) -> TimelineContextInput:
        """Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.

        Returns:
            The new timeline context
        """
        options = args[0] if args and isinstance(args[0], TimelineContextCreateOptions) else TimelineContextCreateOptions(*args, **kwargs)
        return self._api.create(TimelineContextCreateRequest(**to_kwargs(options)))

    @overload
    def select_difficulty(self, difficulty: str, timeline: TimelineContextInput) -> TimelineContextInput:
        """Switch a timeline's active .osu difficulty by name.

        Args:
            difficulty: The difficulty name (`.osu` `version`) to activate.
            timeline: The timeline to update.

        Returns:
            The timeline with the difficulty selected
        """
        ...

    @overload
    def select_difficulty(self, difficulty: str, timeline: TimelineContextInput, mapset: Optional[str]) -> TimelineContextInput:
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
    def select_difficulty(self, options: TimelineContextSelectDifficultyOptions) -> TimelineContextInput:
        """Switch a timeline's active .osu difficulty by name.

        Args:
            options: Wire request for `TimelineContext.selectDifficulty` with its payload fields.

        Returns:
            The timeline with the difficulty selected
        """
        ...

    def select_difficulty(self, *args: object, **kwargs: object) -> TimelineContextInput:
        """Switch a timeline's active .osu difficulty by name.

        Returns:
            The timeline with the difficulty selected
        """
        options = args[0] if args and isinstance(args[0], TimelineContextSelectDifficultyOptions) else TimelineContextSelectDifficultyOptions(*args, **kwargs)
        return self._api.select_difficulty(TimelineContextSelectDifficultyRequest(**to_kwargs(options)))

    @overload
    def select_mapset(self, name: str, timeline: TimelineContextInput) -> TimelineContextInput:
        """Switch a timeline's active mapset by name.

        Args:
            name: The mapset name to activate.
            timeline: The timeline to update.

        Returns:
            The timeline with the mapset selected
        """
        ...

    @overload
    def select_mapset(self, options: TimelineContextSelectMapsetOptions) -> TimelineContextInput:
        """Switch a timeline's active mapset by name.

        Args:
            options: Wire request for `TimelineContext.selectMapset` with its payload fields.

        Returns:
            The timeline with the mapset selected
        """
        ...

    def select_mapset(self, *args: object, **kwargs: object) -> TimelineContextInput:
        """Switch a timeline's active mapset by name.

        Returns:
            The timeline with the mapset selected
        """
        options = args[0] if args and isinstance(args[0], TimelineContextSelectMapsetOptions) else TimelineContextSelectMapsetOptions(*args, **kwargs)
        return self._api.select_mapset(TimelineContextSelectMapsetRequest(**to_kwargs(options)))
