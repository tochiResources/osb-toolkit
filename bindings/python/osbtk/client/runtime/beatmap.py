from __future__ import annotations

from ...api.beatmap_api import BeatmapAPI
from ...models.beatmap import Beatmap
from ...models.beatmap_time_request import BeatmapTimeRequest
from ...models.beatmap_value_request import BeatmapValueRequest
from ...models.control_point import ControlPoint
from ...models.control_points_result import ControlPointsResult
from ...models.difficulty_range_request import DifficultyRangeRequest
from ...models.hit_objects_result import HitObjectsResult
from ...models.optional_control_point_result import OptionalControlPointResult
from ...models.timing_points_result import TimingPointsResult
from ...models.timing_tick_request import TimingTickRequest
from ...models.timing_ticks_result import TimingTicksResult
from ..options import BeatmapTimeOptions, BeatmapValueOptions, DifficultyRangeOptions, TimingTickOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Beatmap:
    """The clean `Beatmap` client."""

    def __init__(self, api: BeatmapAPI) -> None:
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        return isinstance(value, Beatmap)

    @overload
    def beat_duration_at(self, beatmap: Beatmap, time: float) -> float:
        """A `Beatmap.*` value query.

        Args:
            beatmap: The beatmap value.
            time: The query time in milliseconds.

        Returns:
            The beat duration at the time
        """
        ...

    @overload
    def beat_duration_at(self, options: BeatmapTimeOptions) -> float:
        """A `Beatmap.*` value query.

        Args:
            options: A `Beatmap.*` value query.

        Returns:
            The beat duration at the time
        """
        ...

    def beat_duration_at(self, *args: object, **kwargs: object) -> float:
        """A `Beatmap.*` value query.

        Returns:
            The beat duration at the time
        """
        options = args[0] if args and isinstance(args[0], BeatmapTimeOptions) else BeatmapTimeOptions(*args, **kwargs)
        return self._api.beat_duration_at(BeatmapTimeRequest(**to_kwargs(options))).value

    @overload
    def bpm_at(self, beatmap: Beatmap, time: float) -> float:
        """A `Beatmap.*` value query.

        Args:
            beatmap: The beatmap value.
            time: The query time in milliseconds.

        Returns:
            The BPM at the time
        """
        ...

    @overload
    def bpm_at(self, options: BeatmapTimeOptions) -> float:
        """A `Beatmap.*` value query.

        Args:
            options: A `Beatmap.*` value query.

        Returns:
            The BPM at the time
        """
        ...

    def bpm_at(self, *args: object, **kwargs: object) -> float:
        """A `Beatmap.*` value query.

        Returns:
            The BPM at the time
        """
        options = args[0] if args and isinstance(args[0], BeatmapTimeOptions) else BeatmapTimeOptions(*args, **kwargs)
        return self._api.bpm_at(BeatmapTimeRequest(**to_kwargs(options))).value

    @overload
    def control_point_at(self, beatmap: Beatmap, time: float) -> OptionalControlPointResult:
        """A `Beatmap.*` value query.

        Args:
            beatmap: The beatmap value.
            time: The query time in milliseconds.

        Returns:
            The active control point, if any
        """
        ...

    @overload
    def control_point_at(self, options: BeatmapTimeOptions) -> OptionalControlPointResult:
        """A `Beatmap.*` value query.

        Args:
            options: A `Beatmap.*` value query.

        Returns:
            The active control point, if any
        """
        ...

    def control_point_at(self, *args: object, **kwargs: object) -> OptionalControlPointResult:
        """A `Beatmap.*` value query.

        Returns:
            The active control point, if any
        """
        options = args[0] if args and isinstance(args[0], BeatmapTimeOptions) else BeatmapTimeOptions(*args, **kwargs)
        return self._api.control_point_at(BeatmapTimeRequest(**to_kwargs(options)))

    @overload
    def control_points(self, beatmap: Beatmap) -> ControlPointsResult:
        """A value request carrying a beatmap.

        Args:
            beatmap: The beatmap model.

        Returns:
            The beatmap's control points
        """
        ...

    @overload
    def control_points(self, options: BeatmapValueOptions) -> ControlPointsResult:
        """A value request carrying a beatmap.

        Args:
            options: A value request carrying a beatmap.

        Returns:
            The beatmap's control points
        """
        ...

    def control_points(self, *args: object, **kwargs: object) -> ControlPointsResult:
        """A value request carrying a beatmap.

        Returns:
            The beatmap's control points
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return self._api.control_points(BeatmapValueRequest(**to_kwargs(options)))

    @overload
    def difficulty_range(self, difficulty: float, max: float, mid: float, min: float) -> float:
        """A `Beatmap.difficultyRange` request.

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
        """A `Beatmap.difficultyRange` request.

        Args:
            options: A `Beatmap.difficultyRange` request.

        Returns:
            The scaled difficulty value
        """
        ...

    def difficulty_range(self, *args: object, **kwargs: object) -> float:
        """A `Beatmap.difficultyRange` request.

        Returns:
            The scaled difficulty value
        """
        options = args[0] if args and isinstance(args[0], DifficultyRangeOptions) else DifficultyRangeOptions(*args, **kwargs)
        return self._api.difficulty_range(DifficultyRangeRequest(**to_kwargs(options))).value

    @overload
    def hit_object_count(self, beatmap: Beatmap) -> float:
        """A value request carrying a beatmap.

        Args:
            beatmap: The beatmap model.

        Returns:
            The number of hit objects
        """
        ...

    @overload
    def hit_object_count(self, options: BeatmapValueOptions) -> float:
        """A value request carrying a beatmap.

        Args:
            options: A value request carrying a beatmap.

        Returns:
            The number of hit objects
        """
        ...

    def hit_object_count(self, *args: object, **kwargs: object) -> float:
        """A value request carrying a beatmap.

        Returns:
            The number of hit objects
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return self._api.hit_object_count(BeatmapValueRequest(**to_kwargs(options))).value

    @overload
    def hit_objects(self, beatmap: Beatmap) -> HitObjectsResult:
        """A value request carrying a beatmap.

        Args:
            beatmap: The beatmap model.

        Returns:
            The beatmap's hit objects
        """
        ...

    @overload
    def hit_objects(self, options: BeatmapValueOptions) -> HitObjectsResult:
        """A value request carrying a beatmap.

        Args:
            options: A value request carrying a beatmap.

        Returns:
            The beatmap's hit objects
        """
        ...

    def hit_objects(self, *args: object, **kwargs: object) -> HitObjectsResult:
        """A value request carrying a beatmap.

        Returns:
            The beatmap's hit objects
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return self._api.hit_objects(BeatmapValueRequest(**to_kwargs(options)))

    @overload
    def info(self, beatmap: Beatmap) -> Beatmap:
        """A value request carrying a beatmap.

        Args:
            beatmap: The beatmap model.

        Returns:
            The beatmap model
        """
        ...

    @overload
    def info(self, options: BeatmapValueOptions) -> Beatmap:
        """A value request carrying a beatmap.

        Args:
            options: A value request carrying a beatmap.

        Returns:
            The beatmap model
        """
        ...

    def info(self, *args: object, **kwargs: object) -> Beatmap:
        """A value request carrying a beatmap.

        Returns:
            The beatmap model
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return self._api.info(BeatmapValueRequest(**to_kwargs(options)))

    @overload
    def timing_point_at(self, beatmap: Beatmap, time: float) -> ControlPoint:
        """A `Beatmap.*` value query.

        Args:
            beatmap: The beatmap value.
            time: The query time in milliseconds.

        Returns:
            The active red timing point
        """
        ...

    @overload
    def timing_point_at(self, options: BeatmapTimeOptions) -> ControlPoint:
        """A `Beatmap.*` value query.

        Args:
            options: A `Beatmap.*` value query.

        Returns:
            The active red timing point
        """
        ...

    def timing_point_at(self, *args: object, **kwargs: object) -> ControlPoint:
        """A `Beatmap.*` value query.

        Returns:
            The active red timing point
        """
        options = args[0] if args and isinstance(args[0], BeatmapTimeOptions) else BeatmapTimeOptions(*args, **kwargs)
        return self._api.timing_point_at(BeatmapTimeRequest(**to_kwargs(options)))

    @overload
    def timing_points(self, beatmap: Beatmap) -> TimingPointsResult:
        """A value request carrying a beatmap.

        Args:
            beatmap: The beatmap model.

        Returns:
            The beatmap's red timing points
        """
        ...

    @overload
    def timing_points(self, options: BeatmapValueOptions) -> TimingPointsResult:
        """A value request carrying a beatmap.

        Args:
            options: A value request carrying a beatmap.

        Returns:
            The beatmap's red timing points
        """
        ...

    def timing_points(self, *args: object, **kwargs: object) -> TimingPointsResult:
        """A value request carrying a beatmap.

        Returns:
            The beatmap's red timing points
        """
        options = args[0] if args and isinstance(args[0], BeatmapValueOptions) else BeatmapValueOptions(*args, **kwargs)
        return self._api.timing_points(BeatmapValueRequest(**to_kwargs(options)))

    @overload
    def timing_ticks(self, beatmap: Beatmap, endTime: float, snapDivisor: int, startTime: float) -> TimingTicksResult:
        """A stateless `Beatmap.timingTicks` request.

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
        """A stateless `Beatmap.timingTicks` request.

        Args:
            options: A stateless `Beatmap.timingTicks` request.

        Returns:
            The timing ticks in the requested range
        """
        ...

    def timing_ticks(self, *args: object, **kwargs: object) -> TimingTicksResult:
        """A stateless `Beatmap.timingTicks` request.

        Returns:
            The timing ticks in the requested range
        """
        options = args[0] if args and isinstance(args[0], TimingTickOptions) else TimingTickOptions(*args, **kwargs)
        return self._api.timing_ticks(TimingTickRequest(**to_kwargs(options)))
