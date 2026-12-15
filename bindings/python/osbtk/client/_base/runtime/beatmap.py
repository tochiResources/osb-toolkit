from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.beatmap_api import BeatmapAPI
from ....models.beatmap import Beatmap
from ....models.beatmap_time_request import BeatmapTimeRequest
from ....models.beatmap_value_request import BeatmapValueRequest
from ....models.control_point import ControlPoint
from ....models.control_points_result import ControlPointsResult
from ....models.difficulty_range_request import DifficultyRangeRequest
from ....models.hit_objects_result import HitObjectsResult
from ....models.optional_control_point_result import OptionalControlPointResult
from ....models.timing_points_result import TimingPointsResult
from ....models.timing_tick_request import TimingTickRequest
from ....models.timing_ticks_result import TimingTicksResult
from ....client_support import Disposable
from ...options import BeatmapTimeOptions, BeatmapValueOptions, DifficultyRangeOptions, TimingTickOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Beatmap(Disposable, ABC):
    """The osb_client `Beatmap` abstract base client."""

    def __init__(self, api: BeatmapAPI) -> None:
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

    def __enter__(self) -> "Beatmap":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def beat_duration_at(self, beatmap: Beatmap, time: float) -> float:
        """Return the beat duration in milliseconds from the timing point active at a time.

        Args:
            beatmap: The beatmap model whose timing is queried.
            time: The query time in milliseconds.

        Returns:
            The beat duration at the time
        """
        ...

    @overload
    def beat_duration_at(self, options: BeatmapTimeOptions) -> float:
        """Return the beat duration in milliseconds from the timing point active at a time.

        Args:
            options: A timing query against a beatmap model.

        Returns:
            The beat duration at the time
        """
        ...

    def beat_duration_at(self, *args: object, **kwargs: object) -> float:
        """Return the beat duration in milliseconds from the timing point active at a time.

        Returns:
            The beat duration at the time
        """
        options = args[0] if args and isinstance(args[0], BeatmapTimeOptions) else BeatmapTimeOptions(*args, **kwargs)
        return self._api.beat_duration_at(BeatmapTimeRequest(**to_kwargs(options))).value

    @overload
    def bpm_at(self, beatmap: Beatmap, time: float) -> float:
        """Return the beats per minute from the timing point active at a time.

        Args:
            beatmap: The beatmap model whose timing is queried.
            time: The query time in milliseconds.

        Returns:
            The BPM at the time
        """
        ...

    @overload
    def bpm_at(self, options: BeatmapTimeOptions) -> float:
        """Return the beats per minute from the timing point active at a time.

        Args:
            options: A timing query against a beatmap model.

        Returns:
            The BPM at the time
        """
        ...

    def bpm_at(self, *args: object, **kwargs: object) -> float:
        """Return the beats per minute from the timing point active at a time.

        Returns:
            The BPM at the time
        """
        options = args[0] if args and isinstance(args[0], BeatmapTimeOptions) else BeatmapTimeOptions(*args, **kwargs)
        return self._api.bpm_at(BeatmapTimeRequest(**to_kwargs(options))).value

    @overload
    def control_point_at(self, beatmap: Beatmap, time: float) -> OptionalControlPointResult:
        """Return the control point active at a time, or no result when none applies.

        Args:
            beatmap: The beatmap model whose timing is queried.
            time: The query time in milliseconds.

        Returns:
            The active control point, if any
        """
        ...

    @overload
    def control_point_at(self, options: BeatmapTimeOptions) -> OptionalControlPointResult:
        """Return the control point active at a time, or no result when none applies.

        Args:
            options: A timing query against a beatmap model.

        Returns:
            The active control point, if any
        """
        ...

    def control_point_at(self, *args: object, **kwargs: object) -> OptionalControlPointResult:
        """Return the control point active at a time, or no result when none applies.

        Returns:
            The active control point, if any
        """
        options = args[0] if args and isinstance(args[0], BeatmapTimeOptions) else BeatmapTimeOptions(*args, **kwargs)
        return self._api.control_point_at(BeatmapTimeRequest(**to_kwargs(options)))

    @overload
    def control_points(self, beatmap: Beatmap) -> ControlPointsResult:
        """Return every timing and inherited control point in playback order.

        Args:
            beatmap: The beatmap model.

        Returns:
            The beatmap's control points
        """
        ...

    @overload
    def control_points(self, options: BeatmapValueOptions) -> ControlPointsResult:
        """Return every timing and inherited control point in playback order.

        Args:
            options: A request that carries a beatmap model for property inspection.

        Returns:
            The beatmap's control points
        """
        ...

    def control_points(self, *args: object, **kwargs: object) -> ControlPointsResult:
        """Return every timing and inherited control point in playback order.

        Returns:
            The beatmap's control points
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return self._api.control_points(BeatmapValueRequest(**to_kwargs(options)))

    @overload
    def difficulty_range(self, difficulty: float, max: float, mid: float, min: float) -> float:
        """Scale a difficulty setting between min, mid and max across difficulty 0..10.

        Args:
            difficulty: The difficulty setting value in `0..=10`.
            max: The output value at difficulty `10`.
            mid: The output value at difficulty `5`.
            min: The output value at difficulty `0`.

        Returns:
            The scaled difficulty value
        """
        ...

    @overload
    def difficulty_range(self, options: DifficultyRangeOptions) -> float:
        """Scale a difficulty setting between min, mid and max across difficulty 0..10.

        Args:
            options: Scale a difficulty setting between min, mid and max across difficulty 0..10.

        Returns:
            The scaled difficulty value
        """
        ...

    def difficulty_range(self, *args: object, **kwargs: object) -> float:
        """Scale a difficulty setting between min, mid and max across difficulty 0..10.

        Returns:
            The scaled difficulty value
        """
        options = args[0] if args and isinstance(args[0], DifficultyRangeOptions) else DifficultyRangeOptions(*args, **kwargs)
        return self._api.difficulty_range(DifficultyRangeRequest(**to_kwargs(options))).value

    @overload
    def hit_object_count(self, beatmap: Beatmap) -> float:
        """Return the number of hit objects in the beatmap.

        Args:
            beatmap: The beatmap model.

        Returns:
            The number of hit objects
        """
        ...

    @overload
    def hit_object_count(self, options: BeatmapValueOptions) -> float:
        """Return the number of hit objects in the beatmap.

        Args:
            options: A request that carries a beatmap model for property inspection.

        Returns:
            The number of hit objects
        """
        ...

    def hit_object_count(self, *args: object, **kwargs: object) -> float:
        """Return the number of hit objects in the beatmap.

        Returns:
            The number of hit objects
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return self._api.hit_object_count(BeatmapValueRequest(**to_kwargs(options))).value

    @overload
    def hit_objects(self, beatmap: Beatmap) -> HitObjectsResult:
        """Return the beatmap's hit objects with their geometry, timing and sample data.

        Args:
            beatmap: The beatmap model.

        Returns:
            The beatmap's hit objects
        """
        ...

    @overload
    def hit_objects(self, options: BeatmapValueOptions) -> HitObjectsResult:
        """Return the beatmap's hit objects with their geometry, timing and sample data.

        Args:
            options: A request that carries a beatmap model for property inspection.

        Returns:
            The beatmap's hit objects
        """
        ...

    def hit_objects(self, *args: object, **kwargs: object) -> HitObjectsResult:
        """Return the beatmap's hit objects with their geometry, timing and sample data.

        Returns:
            The beatmap's hit objects
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return self._api.hit_objects(BeatmapValueRequest(**to_kwargs(options)))

    @overload
    def info(self, beatmap: Beatmap) -> Beatmap:
        """Return the beatmap's metadata, timing points and hit objects.

        Args:
            beatmap: The beatmap model.

        Returns:
            The beatmap model
        """
        ...

    @overload
    def info(self, options: BeatmapValueOptions) -> Beatmap:
        """Return the beatmap's metadata, timing points and hit objects.

        Args:
            options: A request that carries a beatmap model for property inspection.

        Returns:
            The beatmap model
        """
        ...

    def info(self, *args: object, **kwargs: object) -> Beatmap:
        """Return the beatmap's metadata, timing points and hit objects.

        Returns:
            The beatmap model
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return self._api.info(BeatmapValueRequest(**to_kwargs(options)))

    @overload
    def timing_point_at(self, beatmap: Beatmap, time: float) -> ControlPoint:
        """Return the red (uninherited) timing point active at a time.

        Args:
            beatmap: The beatmap model whose timing is queried.
            time: The query time in milliseconds.

        Returns:
            The active red timing point
        """
        ...

    @overload
    def timing_point_at(self, options: BeatmapTimeOptions) -> ControlPoint:
        """Return the red (uninherited) timing point active at a time.

        Args:
            options: A timing query against a beatmap model.

        Returns:
            The active red timing point
        """
        ...

    def timing_point_at(self, *args: object, **kwargs: object) -> ControlPoint:
        """Return the red (uninherited) timing point active at a time.

        Returns:
            The active red timing point
        """
        options = args[0] if args and isinstance(args[0], BeatmapTimeOptions) else BeatmapTimeOptions(*args, **kwargs)
        return self._api.timing_point_at(BeatmapTimeRequest(**to_kwargs(options)))

    @overload
    def timing_points(self, beatmap: Beatmap) -> TimingPointsResult:
        """Return all red timing points in the beatmap.

        Args:
            beatmap: The beatmap model.

        Returns:
            The beatmap's red timing points
        """
        ...

    @overload
    def timing_points(self, options: BeatmapValueOptions) -> TimingPointsResult:
        """Return all red timing points in the beatmap.

        Args:
            options: A request that carries a beatmap model for property inspection.

        Returns:
            The beatmap's red timing points
        """
        ...

    def timing_points(self, *args: object, **kwargs: object) -> TimingPointsResult:
        """Return all red timing points in the beatmap.

        Returns:
            The beatmap's red timing points
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return self._api.timing_points(BeatmapValueRequest(**to_kwargs(options)))

    @overload
    def timing_ticks(self, beatmap: Beatmap, endTime: float, snapDivisor: int, startTime: float) -> TimingTicksResult:
        """Generate snap ticks across a time range using the beatmap's timing points.

        Args:
            beatmap: The beatmap model.
            endTime: The range end time in milliseconds.
            snapDivisor: The subdivision count per beat (for example `4` for quarter beats).
            startTime: The range start time in milliseconds.

        Returns:
            The timing ticks in the requested range
        """
        ...

    @overload
    def timing_ticks(self, options: TimingTickOptions) -> TimingTicksResult:
        """Generate snap ticks across a time range using the beatmap's timing points.

        Args:
            options: A stateless `Beatmap.timingTicks` request.

        Returns:
            The timing ticks in the requested range
        """
        ...

    def timing_ticks(self, *args: object, **kwargs: object) -> TimingTicksResult:
        """Generate snap ticks across a time range using the beatmap's timing points.

        Returns:
            The timing ticks in the requested range
        """
        options = args[0] if args and isinstance(args[0], TimingTickOptions) else TimingTickOptions(*args, **kwargs)
        return self._api.timing_ticks(TimingTickRequest(**to_kwargs(options)))
