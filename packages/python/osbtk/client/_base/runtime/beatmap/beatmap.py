from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.beatmap.beatmap_api import BeatmapAPI
from osbtk.models.beatmap.beatmap import Beatmap as BeatmapModel
from osbtk.models.api.beatmap.beatmap_configure_request import BeatmapConfigureRequest
from osbtk.models.api.beatmap.beatmap_hitsound_request import BeatmapHitsoundRequest
from osbtk.models.api.beatmap.beatmap_time_request import BeatmapTimeRequest
from osbtk.models.api.beatmap.beatmap_value_request import BeatmapValueRequest
from osbtk.models.api.beatmap.control_points_result import ControlPointsResult
from osbtk.models.api.beatmap.difficulty_range_request import DifficultyRangeRequest
from osbtk.models.api.beatmap.hit_objects_result import HitObjectsResult
from osbtk.models.api.beatmap.hitsounds_result import HitsoundsResult
from osbtk.models.api.beatmap.optional_control_point_result import OptionalControlPointResult
from osbtk.models.api.beatmap.timing_points_result import TimingPointsResult
from osbtk.models.api.beatmap.timing_tick_request import TimingTickRequest
from osbtk.models.api.beatmap.timing_ticks_result import TimingTicksResult
from osbtk.client_support import Disposable
from osbtk.api_client import ApiClient
from osbtk.client.options import BeatmapConfigureOptions, BeatmapHitsoundOptions, BeatmapTimeOptions, DifficultyRangeOptions, TimingTickOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Beatmap(Disposable, ABC):
    """The osb_client `Beatmap` abstract base client."""

    def __init__(self, configuration: ApiClient, value: Any, api: BeatmapAPI) -> None:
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

    def __enter__(self) -> "Beatmap":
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
    def beat_duration_at(self, time: float) -> float:
        """Return the beat duration in milliseconds from the timing point active at a time.

        Args:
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
        return BeatmapAPI(self._configuration).beat_duration_at(BeatmapTimeRequest(**to_kwargs(options), beatmap=self._bind_value(BeatmapModel, self._value))).value

    @overload
    def bpm_at(self, time: float) -> float:
        """Return the beats per minute from the timing point active at a time.

        Args:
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
        return BeatmapAPI(self._configuration).bpm_at(BeatmapTimeRequest(**to_kwargs(options), beatmap=self._bind_value(BeatmapModel, self._value))).value

    @overload
    def control_point_at(self, time: float) -> OptionalControlPointResult:
        """Return the control point active at a time, or no result when none applies.

        Args:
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
        return BeatmapAPI(self._configuration).control_point_at(BeatmapTimeRequest(**to_kwargs(options), beatmap=self._bind_value(BeatmapModel, self._value)))

    def control_points(self) -> ControlPointsResult:
        """Return every timing and inherited control point in playback order.

        Returns:
            The beatmap's control points
        """
        return BeatmapAPI(self._configuration).control_points(BeatmapValueRequest(beatmap=self._bind_value(BeatmapModel, self._value)))

    @overload
    def difficulty_range(self, difficulty: float, min: float, mid: float, max: float) -> float:
        """Scale a difficulty setting between min, mid and max across difficulty 0..10.

        Args:
            difficulty: The difficulty setting value in `0..=10`.
            min: The output value at difficulty `0`.
            mid: The output value at difficulty `5`.
            max: The output value at difficulty `10`.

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
        return BeatmapAPI(self._configuration).difficulty_range(DifficultyRangeRequest(**to_kwargs(options))).value

    def hit_object_count(self) -> float:
        """Return the number of hit objects in the beatmap.

        Returns:
            The number of hit objects
        """
        return BeatmapAPI(self._configuration).hit_object_count(BeatmapValueRequest(beatmap=self._bind_value(BeatmapModel, self._value))).value

    def hit_objects(self) -> HitObjectsResult:
        """Return the beatmap's hit objects with their geometry, timing and sample data.

        Returns:
            The beatmap's hit objects
        """
        return BeatmapAPI(self._configuration).hit_objects(BeatmapValueRequest(beatmap=self._bind_value(BeatmapModel, self._value)))

    @overload
    def hitsounds(self) -> HitsoundsResult:
        """Resolve a beatmap's hitsound sample bank and scheduled events from its hit objects, control points and optional skin or mapset.

        Returns:
            The resolved hitsound timeline
        """
        ...

    @overload
    def hitsounds(self, audioOffset: Optional[float]) -> HitsoundsResult:
        """Resolve a beatmap's hitsound sample bank and scheduled events from its hit objects, control points and optional skin or mapset.

        Args:
            audioOffset: osu!'s audio offset in milliseconds: a positive value moves every event that much earlier relative to the music.

        Returns:
            The resolved hitsound timeline
        """
        ...

    @overload
    def hitsounds(self, audioOffset: Optional[float], *, mapsetPath: Optional[str] = None, skinHitsounds: Optional[bool] = None, skinPath: Optional[str] = None) -> HitsoundsResult:
        """Resolve a beatmap's hitsound sample bank and scheduled events from its hit objects, control points and optional skin or mapset.

        Args:
            audioOffset: osu!'s audio offset in milliseconds: a positive value moves every event that much earlier relative to the music.

        Returns:
            The resolved hitsound timeline
        """
        ...

    @overload
    def hitsounds(self, options: BeatmapHitsoundOptions) -> HitsoundsResult:
        """Resolve a beatmap's hitsound sample bank and scheduled events from its hit objects, control points and optional skin or mapset.

        Args:
            options: A request to resolve a beatmap's hitsound timeline.

        Returns:
            The resolved hitsound timeline
        """
        ...

    def hitsounds(self, *args: object, **kwargs: object) -> HitsoundsResult:
        """Resolve a beatmap's hitsound sample bank and scheduled events from its hit objects, control points and optional skin or mapset.

        Returns:
            The resolved hitsound timeline
        """
        options = args[0] if args and isinstance(args[0], BeatmapHitsoundOptions) else BeatmapHitsoundOptions(*args, **kwargs)
        return BeatmapAPI(self._configuration).hitsounds(BeatmapHitsoundRequest(**to_kwargs(options), beatmap=self._bind_value(BeatmapModel, self._value)))

    def info(self) -> BeatmapRuntime:
        """Return the beatmap's metadata, timing points and hit objects.

        Returns:
            The beatmap model
        """
        return self._create_value_client("Beatmap", BeatmapAPI(self._configuration).info(BeatmapValueRequest(beatmap=self._bind_value(BeatmapModel, self._value))))

    @overload
    def timing_point_at(self, time: float) -> ControlPoint:
        """Return the red (uninherited) timing point active at a time.

        Args:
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
        return self._create_value_client("ControlPoint", BeatmapAPI(self._configuration).timing_point_at(BeatmapTimeRequest(**to_kwargs(options), beatmap=self._bind_value(BeatmapModel, self._value))))

    def timing_points(self) -> TimingPointsResult:
        """Return all red timing points in the beatmap.

        Returns:
            The beatmap's red timing points
        """
        return BeatmapAPI(self._configuration).timing_points(BeatmapValueRequest(beatmap=self._bind_value(BeatmapModel, self._value)))

    @overload
    def timing_ticks(self, startTime: float, endTime: float, snapDivisor: int) -> TimingTicksResult:
        """Generate snap ticks across a time range using the beatmap's timing points.

        Args:
            startTime: The range start time in milliseconds.
            endTime: The range end time in milliseconds.
            snapDivisor: The subdivision count per beat (for example `4` for quarter beats).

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
        return BeatmapAPI(self._configuration).timing_ticks(TimingTickRequest(**to_kwargs(options), beatmap=self._bind_value(BeatmapModel, self._value)))

    def configure(self, options: BeatmapConfigureOptions) -> BeatmapRuntime:
        """Update the beatmap runtime value's metadata fields and return it.

        Returns:
            Update the beatmap runtime value's metadata fields and return it.
        """
        return self._create_value_client("Beatmap", BeatmapAPI(self._configuration).configure(BeatmapConfigureRequest(**to_kwargs(options), beatmap=self._bind_value(BeatmapModel, self._value))))
