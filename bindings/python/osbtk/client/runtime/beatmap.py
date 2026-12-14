from __future__ import annotations

from ...api.beatmap_api import BeatmapAPI
from ...models.beatmap import Beatmap
from ...models.beatmap_time_request import BeatmapTimeRequest
from ...models.beatmap_value_request import BeatmapValueRequest
from ...models.control_point import ControlPoint
from ...models.optional_control_point_result import OptionalControlPointResult
from ..options import BeatmapTimeOptions, BeatmapValueOptions, to_kwargs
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
