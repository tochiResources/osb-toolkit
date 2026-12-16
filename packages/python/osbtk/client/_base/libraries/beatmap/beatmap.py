from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.beatmap.beatmap_api import BeatmapAPI
from osbtk.models.beatmap.beatmap import Beatmap
from osbtk.models.api.beatmap.beatmap_time_request import BeatmapTimeRequest
from osbtk.models.api.beatmap.beatmap_value_request import BeatmapValueRequest
from osbtk.models.beatmap.control_point import ControlPoint
from osbtk.models.api.beatmap.control_points_result import ControlPointsResult
from osbtk.models.api.beatmap.difficulty_range_request import DifficultyRangeRequest
from osbtk.models.api.beatmap.hit_objects_result import HitObjectsResult
from osbtk.models.api.beatmap.optional_control_point_result import OptionalControlPointResult
from osbtk.models.api.beatmap.timing_points_result import TimingPointsResult
from osbtk.models.api.beatmap.timing_tick_request import TimingTickRequest
from osbtk.models.api.beatmap.timing_ticks_result import TimingTicksResult
from osbtk.client.options import BeatmapTimeOptions, BeatmapValueOptions, DifficultyRangeOptions, TimingTickOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Beatmap(ABC):
    """The stateless osb_client `Beatmap` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Beatmap` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> BeatmapAPI:
        """Returns the generated `Beatmap` API bound to the stateless native bridge."""
        return BeatmapAPI(cls._configuration())

    @overload
    @classmethod
    def beat_duration_at(cls, beatmap: Beatmap, time: float) -> float:
        """Return the beat duration in milliseconds from the timing point active at a time.

        Args:
            beatmap: The beatmap model whose timing is queried.
            time: The query time in milliseconds.

        Returns:
            The beat duration at the time
        """
        ...

    @overload
    @classmethod
    def beat_duration_at(cls, options: BeatmapTimeOptions) -> float:
        """Return the beat duration in milliseconds from the timing point active at a time.

        Args:
            options: A timing query against a beatmap model.

        Returns:
            The beat duration at the time
        """
        ...

    @classmethod
    def beat_duration_at(cls, *args: object, **kwargs: object) -> float:
        """Return the beat duration in milliseconds from the timing point active at a time.

        Returns:
            The beat duration at the time
        """
        options = args[0] if args and isinstance(args[0], BeatmapTimeOptions) else BeatmapTimeOptions(*args, **kwargs)
        return BeatmapAPI(cls._configuration()).beat_duration_at(BeatmapTimeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def bpm_at(cls, beatmap: Beatmap, time: float) -> float:
        """Return the beats per minute from the timing point active at a time.

        Args:
            beatmap: The beatmap model whose timing is queried.
            time: The query time in milliseconds.

        Returns:
            The BPM at the time
        """
        ...

    @overload
    @classmethod
    def bpm_at(cls, options: BeatmapTimeOptions) -> float:
        """Return the beats per minute from the timing point active at a time.

        Args:
            options: A timing query against a beatmap model.

        Returns:
            The BPM at the time
        """
        ...

    @classmethod
    def bpm_at(cls, *args: object, **kwargs: object) -> float:
        """Return the beats per minute from the timing point active at a time.

        Returns:
            The BPM at the time
        """
        options = args[0] if args and isinstance(args[0], BeatmapTimeOptions) else BeatmapTimeOptions(*args, **kwargs)
        return BeatmapAPI(cls._configuration()).bpm_at(BeatmapTimeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def control_point_at(cls, beatmap: Beatmap, time: float) -> OptionalControlPointResult:
        """Return the control point active at a time, or no result when none applies.

        Args:
            beatmap: The beatmap model whose timing is queried.
            time: The query time in milliseconds.

        Returns:
            The active control point, if any
        """
        ...

    @overload
    @classmethod
    def control_point_at(cls, options: BeatmapTimeOptions) -> OptionalControlPointResult:
        """Return the control point active at a time, or no result when none applies.

        Args:
            options: A timing query against a beatmap model.

        Returns:
            The active control point, if any
        """
        ...

    @classmethod
    def control_point_at(cls, *args: object, **kwargs: object) -> OptionalControlPointResult:
        """Return the control point active at a time, or no result when none applies.

        Returns:
            The active control point, if any
        """
        options = args[0] if args and isinstance(args[0], BeatmapTimeOptions) else BeatmapTimeOptions(*args, **kwargs)
        return BeatmapAPI(cls._configuration()).control_point_at(BeatmapTimeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def control_points(cls, beatmap: Beatmap) -> ControlPointsResult:
        """Return every timing and inherited control point in playback order.

        Args:
            beatmap: The beatmap model.

        Returns:
            The beatmap's control points
        """
        ...

    @overload
    @classmethod
    def control_points(cls, options: BeatmapValueOptions) -> ControlPointsResult:
        """Return every timing and inherited control point in playback order.

        Args:
            options: A request that carries a beatmap model for property inspection.

        Returns:
            The beatmap's control points
        """
        ...

    @classmethod
    def control_points(cls, *args: object, **kwargs: object) -> ControlPointsResult:
        """Return every timing and inherited control point in playback order.

        Returns:
            The beatmap's control points
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return BeatmapAPI(cls._configuration()).control_points(BeatmapValueRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def difficulty_range(cls, difficulty: float, max: float, mid: float, min: float) -> float:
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
    @classmethod
    def difficulty_range(cls, options: DifficultyRangeOptions) -> float:
        """Scale a difficulty setting between min, mid and max across difficulty 0..10.

        Args:
            options: Scale a difficulty setting between min, mid and max across difficulty 0..10.

        Returns:
            The scaled difficulty value
        """
        ...

    @classmethod
    def difficulty_range(cls, *args: object, **kwargs: object) -> float:
        """Scale a difficulty setting between min, mid and max across difficulty 0..10.

        Returns:
            The scaled difficulty value
        """
        options = args[0] if args and isinstance(args[0], DifficultyRangeOptions) else DifficultyRangeOptions(*args, **kwargs)
        return BeatmapAPI(cls._configuration()).difficulty_range(DifficultyRangeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def hit_object_count(cls, beatmap: Beatmap) -> float:
        """Return the number of hit objects in the beatmap.

        Args:
            beatmap: The beatmap model.

        Returns:
            The number of hit objects
        """
        ...

    @overload
    @classmethod
    def hit_object_count(cls, options: BeatmapValueOptions) -> float:
        """Return the number of hit objects in the beatmap.

        Args:
            options: A request that carries a beatmap model for property inspection.

        Returns:
            The number of hit objects
        """
        ...

    @classmethod
    def hit_object_count(cls, *args: object, **kwargs: object) -> float:
        """Return the number of hit objects in the beatmap.

        Returns:
            The number of hit objects
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return BeatmapAPI(cls._configuration()).hit_object_count(BeatmapValueRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def hit_objects(cls, beatmap: Beatmap) -> HitObjectsResult:
        """Return the beatmap's hit objects with their geometry, timing and sample data.

        Args:
            beatmap: The beatmap model.

        Returns:
            The beatmap's hit objects
        """
        ...

    @overload
    @classmethod
    def hit_objects(cls, options: BeatmapValueOptions) -> HitObjectsResult:
        """Return the beatmap's hit objects with their geometry, timing and sample data.

        Args:
            options: A request that carries a beatmap model for property inspection.

        Returns:
            The beatmap's hit objects
        """
        ...

    @classmethod
    def hit_objects(cls, *args: object, **kwargs: object) -> HitObjectsResult:
        """Return the beatmap's hit objects with their geometry, timing and sample data.

        Returns:
            The beatmap's hit objects
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return BeatmapAPI(cls._configuration()).hit_objects(BeatmapValueRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def info(cls, beatmap: Beatmap) -> Beatmap:
        """Return the beatmap's metadata, timing points and hit objects.

        Args:
            beatmap: The beatmap model.

        Returns:
            The beatmap model
        """
        ...

    @overload
    @classmethod
    def info(cls, options: BeatmapValueOptions) -> Beatmap:
        """Return the beatmap's metadata, timing points and hit objects.

        Args:
            options: A request that carries a beatmap model for property inspection.

        Returns:
            The beatmap model
        """
        ...

    @classmethod
    def info(cls, *args: object, **kwargs: object) -> Beatmap:
        """Return the beatmap's metadata, timing points and hit objects.

        Returns:
            The beatmap model
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return BeatmapAPI(cls._configuration()).info(BeatmapValueRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def timing_point_at(cls, beatmap: Beatmap, time: float) -> ControlPoint:
        """Return the red (uninherited) timing point active at a time.

        Args:
            beatmap: The beatmap model whose timing is queried.
            time: The query time in milliseconds.

        Returns:
            The active red timing point
        """
        ...

    @overload
    @classmethod
    def timing_point_at(cls, options: BeatmapTimeOptions) -> ControlPoint:
        """Return the red (uninherited) timing point active at a time.

        Args:
            options: A timing query against a beatmap model.

        Returns:
            The active red timing point
        """
        ...

    @classmethod
    def timing_point_at(cls, *args: object, **kwargs: object) -> ControlPoint:
        """Return the red (uninherited) timing point active at a time.

        Returns:
            The active red timing point
        """
        options = args[0] if args and isinstance(args[0], BeatmapTimeOptions) else BeatmapTimeOptions(*args, **kwargs)
        return BeatmapAPI(cls._configuration()).timing_point_at(BeatmapTimeRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def timing_points(cls, beatmap: Beatmap) -> TimingPointsResult:
        """Return all red timing points in the beatmap.

        Args:
            beatmap: The beatmap model.

        Returns:
            The beatmap's red timing points
        """
        ...

    @overload
    @classmethod
    def timing_points(cls, options: BeatmapValueOptions) -> TimingPointsResult:
        """Return all red timing points in the beatmap.

        Args:
            options: A request that carries a beatmap model for property inspection.

        Returns:
            The beatmap's red timing points
        """
        ...

    @classmethod
    def timing_points(cls, *args: object, **kwargs: object) -> TimingPointsResult:
        """Return all red timing points in the beatmap.

        Returns:
            The beatmap's red timing points
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return BeatmapAPI(cls._configuration()).timing_points(BeatmapValueRequest(**to_kwargs(options)))

    @overload
    @classmethod
    def timing_ticks(cls, beatmap: Beatmap, endTime: float, snapDivisor: int, startTime: float) -> TimingTicksResult:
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
    @classmethod
    def timing_ticks(cls, options: TimingTickOptions) -> TimingTicksResult:
        """Generate snap ticks across a time range using the beatmap's timing points.

        Args:
            options: A stateless `Beatmap.timingTicks` request.

        Returns:
            The timing ticks in the requested range
        """
        ...

    @classmethod
    def timing_ticks(cls, *args: object, **kwargs: object) -> TimingTicksResult:
        """Generate snap ticks across a time range using the beatmap's timing points.

        Returns:
            The timing ticks in the requested range
        """
        options = args[0] if args and isinstance(args[0], TimingTickOptions) else TimingTickOptions(*args, **kwargs)
        return BeatmapAPI(cls._configuration()).timing_ticks(TimingTickRequest(**to_kwargs(options)))
