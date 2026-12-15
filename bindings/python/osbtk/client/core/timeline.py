from __future__ import annotations

from ...api.timeline_api import TimelineAPI
from ...models.channel2d import Channel2d
from ...models.helper_request import HelperRequest
from ...models.time_range_result import TimeRangeResult
from ...models.timeline_add_request import TimelineAddRequest
from ...models.timeline_all_clips_request import TimelineAllClipsRequest
from ...models.timeline_child_count_request import TimelineChildCountRequest
from ...models.timeline_clip_count_request import TimelineClipCountRequest
from ...models.timeline_clip_item import TimelineClipItem
from ...models.timeline_duration_request import TimelineDurationRequest
from ...models.timeline_flush_request import TimelineFlushRequest
from ...models.timeline_group_request import TimelineGroupRequest
from ...models.timeline_merge_request import TimelineMergeRequest
from ...models.timeline_repeat_request import TimelineRepeatRequest
from ...models.timeline_reverse_request import TimelineReverseRequest
from ...models.timeline_scale_request import TimelineScaleRequest
from ...models.timeline_shift_request import TimelineShiftRequest
from ...models.timeline_slice_request import TimelineSliceRequest
from ...models.timeline_stagger_request import TimelineStaggerRequest
from ...models.timeline_time_range_request import TimelineTimeRangeRequest
from ...models.timeline_tree import TimelineTree
from ..options import HelperOptions, TimelineAddOptions, TimelineAllClipsOptions, TimelineChildCountOptions, TimelineClipCountOptions, TimelineDurationOptions, TimelineFlushOptions, TimelineGroupOptions, TimelineMergeOptions, TimelineRepeatOptions, TimelineReverseOptions, TimelineScaleOptions, TimelineShiftOptions, TimelineSliceOptions, TimelineStaggerOptions, TimelineTimeRangeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Timeline:
    """The osb_client `Timeline` client."""

    def __init__(self, api: TimelineAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Timeline` client."""
        return isinstance(value, Timeline)

    @overload
    def add(self, channel: Channel2d, timeline: TimelineTree) -> TimelineTree:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            channel: The channel to add as a clip.
            timeline: The timeline tree.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, channel: Channel2d, timeline: TimelineTree, start: Optional[float]) -> TimelineTree:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            channel: The channel to add as a clip.
            timeline: The timeline tree.
            start: The clip start time.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, options: TimelineAddOptions) -> TimelineTree:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            options: A `Timeline.add` request.

        Returns:
            The Timeline.add helper result
        """
        ...

    def add(self, *args: object, **kwargs: object) -> TimelineTree:
        """Add a keyframe channel clip to a timeline at a start time.

        Returns:
            The Timeline.add helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineAddOptions) else TimelineAddOptions(*args, **kwargs)
        return self._api.add(TimelineAddRequest(**to_kwargs(options))).value

    @overload
    def all_clips(self, timeline: TimelineTree) -> List[TimelineClipItem]:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            timeline: The timeline tree.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, options: TimelineAllClipsOptions) -> List[TimelineClipItem]:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            options: A `Timeline.allClips` request.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    def all_clips(self, *args: object, **kwargs: object) -> List[TimelineClipItem]:
        """Return every clip in a timeline tree in shared time coordinates.

        Returns:
            The Timeline.allClips helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineAllClipsOptions) else TimelineAllClipsOptions(*args, **kwargs)
        return self._api.all_clips(TimelineAllClipsRequest(**to_kwargs(options))).value

    @overload
    def call(self, name: str) -> Any:
        """Dispatch a raw timeline helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The timeline helper result
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """Dispatch a raw timeline helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The timeline helper result
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """Dispatch a raw timeline helper by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The timeline helper result
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """Dispatch a raw timeline helper by name.

        Returns:
            The timeline helper result
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def child_count(self, timeline: TimelineTree) -> float:
        """Return the number of direct child timelines.

        Args:
            timeline: The timeline tree.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, options: TimelineChildCountOptions) -> float:
        """Return the number of direct child timelines.

        Args:
            options: A `Timeline.childCount` request.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    def child_count(self, *args: object, **kwargs: object) -> float:
        """Return the number of direct child timelines.

        Returns:
            The Timeline.childCount helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineChildCountOptions) else TimelineChildCountOptions(*args, **kwargs)
        return self._api.child_count(TimelineChildCountRequest(**to_kwargs(options))).value

    @overload
    def clip_count(self, timeline: TimelineTree) -> float:
        """Return the total number of clips across a timeline tree.

        Args:
            timeline: The timeline tree.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, options: TimelineClipCountOptions) -> float:
        """Return the total number of clips across a timeline tree.

        Args:
            options: A `Timeline.clipCount` request.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    def clip_count(self, *args: object, **kwargs: object) -> float:
        """Return the total number of clips across a timeline tree.

        Returns:
            The Timeline.clipCount helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineClipCountOptions) else TimelineClipCountOptions(*args, **kwargs)
        return self._api.clip_count(TimelineClipCountRequest(**to_kwargs(options))).value

    @overload
    def duration(self, timeline: TimelineTree) -> float:
        """Return a timeline tree's latest clip end time.

        Args:
            timeline: The timeline tree.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, options: TimelineDurationOptions) -> float:
        """Return a timeline tree's latest clip end time.

        Args:
            options: A `Timeline.duration` request.

        Returns:
            The Timeline.duration helper result
        """
        ...

    def duration(self, *args: object, **kwargs: object) -> float:
        """Return a timeline tree's latest clip end time.

        Returns:
            The Timeline.duration helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineDurationOptions) else TimelineDurationOptions(*args, **kwargs)
        return self._api.duration(TimelineDurationRequest(**to_kwargs(options))).value

    @overload
    def flush(self, timeline: TimelineTree) -> TimelineTree:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            timeline: The timeline tree.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, options: TimelineFlushOptions) -> TimelineTree:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            options: A `Timeline.flush` request.

        Returns:
            The Timeline.flush helper result
        """
        ...

    def flush(self, *args: object, **kwargs: object) -> TimelineTree:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Returns:
            The Timeline.flush helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineFlushOptions) else TimelineFlushOptions(*args, **kwargs)
        return self._api.flush(TimelineFlushRequest(**to_kwargs(options))).value

    @overload
    def group(self, timeline: TimelineTree) -> TimelineTree:
        """Add a child timeline group and return the updated timeline.

        Args:
            timeline: The timeline tree.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, timeline: TimelineTree, child: Optional[TimelineTree]) -> TimelineTree:
        """Add a child timeline group and return the updated timeline.

        Args:
            timeline: The timeline tree.
            child: The `child` value.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, options: TimelineGroupOptions) -> TimelineTree:
        """Add a child timeline group and return the updated timeline.

        Args:
            options: A `Timeline.group` request.

        Returns:
            The Timeline.group helper result
        """
        ...

    def group(self, *args: object, **kwargs: object) -> TimelineTree:
        """Add a child timeline group and return the updated timeline.

        Returns:
            The Timeline.group helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineGroupOptions) else TimelineGroupOptions(*args, **kwargs)
        return self._api.group(TimelineGroupRequest(**to_kwargs(options))).value

    @overload
    def merge(self, other: TimelineTree, timeline: TimelineTree) -> TimelineTree:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            other: The other timeline.
            timeline: The timeline tree.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, options: TimelineMergeOptions) -> TimelineTree:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            options: A `Timeline.merge` request.

        Returns:
            The Timeline.merge helper result
        """
        ...

    def merge(self, *args: object, **kwargs: object) -> TimelineTree:
        """Overlay another timeline's clips and children onto a timeline.

        Returns:
            The Timeline.merge helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineMergeOptions) else TimelineMergeOptions(*args, **kwargs)
        return self._api.merge(TimelineMergeRequest(**to_kwargs(options))).value

    def new(self) -> TimelineTree:
        """Create an empty timeline model.

        Returns:
            The Timeline.new helper result
        """
        return self._api.new({}).value

    @overload
    def repeat(self, timeline: TimelineTree) -> TimelineTree:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            timeline: The timeline tree.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, timeline: TimelineTree, count: Optional[int]) -> TimelineTree:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            timeline: The timeline tree.
            count: The repeat count.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, timeline: TimelineTree, count: Optional[int], pingPong: Optional[bool]) -> TimelineTree:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            timeline: The timeline tree.
            count: The repeat count.
            pingPong: Whether alternating copies ping-pong.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, options: TimelineRepeatOptions) -> TimelineTree:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            options: A `Timeline.repeat` request.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    def repeat(self, *args: object, **kwargs: object) -> TimelineTree:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Returns:
            The Timeline.repeat helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineRepeatOptions) else TimelineRepeatOptions(*args, **kwargs)
        return self._api.repeat(TimelineRepeatRequest(**to_kwargs(options))).value

    @overload
    def reverse(self, timeline: TimelineTree) -> TimelineTree:
        """Reverse a timeline in time about a start and end time.

        Args:
            timeline: The timeline tree.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, timeline: TimelineTree, end: Optional[float]) -> TimelineTree:
        """Reverse a timeline in time about a start and end time.

        Args:
            timeline: The timeline tree.
            end: The range end.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, timeline: TimelineTree, end: Optional[float], start: Optional[float]) -> TimelineTree:
        """Reverse a timeline in time about a start and end time.

        Args:
            timeline: The timeline tree.
            end: The range end.
            start: The range start.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, options: TimelineReverseOptions) -> TimelineTree:
        """Reverse a timeline in time about a start and end time.

        Args:
            options: A `Timeline.reverse` request.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    def reverse(self, *args: object, **kwargs: object) -> TimelineTree:
        """Reverse a timeline in time about a start and end time.

        Returns:
            The Timeline.reverse helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineReverseOptions) else TimelineReverseOptions(*args, **kwargs)
        return self._api.reverse(TimelineReverseRequest(**to_kwargs(options))).value

    @overload
    def scale(self, factor: float, timeline: TimelineTree) -> TimelineTree:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            factor: The scaling factor.
            timeline: The timeline tree.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, factor: float, timeline: TimelineTree, anchor: Optional[float]) -> TimelineTree:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            factor: The scaling factor.
            timeline: The timeline tree.
            anchor: The scaling anchor time.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, options: TimelineScaleOptions) -> TimelineTree:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            options: A `Timeline.scale` request.

        Returns:
            The Timeline.scale helper result
        """
        ...

    def scale(self, *args: object, **kwargs: object) -> TimelineTree:
        """Scale a timeline in time about an anchor by a factor.

        Returns:
            The Timeline.scale helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineScaleOptions) else TimelineScaleOptions(*args, **kwargs)
        return self._api.scale(TimelineScaleRequest(**to_kwargs(options))).value

    @overload
    def shift(self, delta: float, timeline: TimelineTree) -> TimelineTree:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            delta: The shift delta.
            timeline: The timeline tree.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, options: TimelineShiftOptions) -> TimelineTree:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            options: A `Timeline.shift` request.

        Returns:
            The Timeline.shift helper result
        """
        ...

    def shift(self, *args: object, **kwargs: object) -> TimelineTree:
        """Shift a timeline and its children by a delta in milliseconds.

        Returns:
            The Timeline.shift helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineShiftOptions) else TimelineShiftOptions(*args, **kwargs)
        return self._api.shift(TimelineShiftRequest(**to_kwargs(options))).value

    @overload
    def slice(self, start: float, timeline: TimelineTree) -> TimelineTree:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            start: The slice start.
            timeline: The timeline tree.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, start: float, timeline: TimelineTree, end: Optional[float]) -> TimelineTree:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            start: The slice start.
            timeline: The timeline tree.
            end: The slice end.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, options: TimelineSliceOptions) -> TimelineTree:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            options: A `Timeline.slice` request.

        Returns:
            The Timeline.slice helper result
        """
        ...

    def slice(self, *args: object, **kwargs: object) -> TimelineTree:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Returns:
            The Timeline.slice helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineSliceOptions) else TimelineSliceOptions(*args, **kwargs)
        return self._api.slice(TimelineSliceRequest(**to_kwargs(options))).value

    @overload
    def stagger(self, step: float, timeline: TimelineTree) -> TimelineTree:
        """Offset each clip in a timeline by an index times a step.

        Args:
            step: The stagger step.
            timeline: The timeline tree.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, options: TimelineStaggerOptions) -> TimelineTree:
        """Offset each clip in a timeline by an index times a step.

        Args:
            options: A `Timeline.stagger` request.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    def stagger(self, *args: object, **kwargs: object) -> TimelineTree:
        """Offset each clip in a timeline by an index times a step.

        Returns:
            The Timeline.stagger helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineStaggerOptions) else TimelineStaggerOptions(*args, **kwargs)
        return self._api.stagger(TimelineStaggerRequest(**to_kwargs(options))).value

    @overload
    def time_range(self, timeline: TimelineTree) -> TimeRangeResult | None:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            timeline: The timeline tree.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, options: TimelineTimeRangeOptions) -> TimeRangeResult | None:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            options: A `Timeline.timeRange` request.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    def time_range(self, *args: object, **kwargs: object) -> TimeRangeResult | None:
        """Return a timeline's occupied start and end time, or null when empty.

        Returns:
            The Timeline.timeRange helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineTimeRangeOptions) else TimelineTimeRangeOptions(*args, **kwargs)
        return self._api.time_range(TimelineTimeRangeRequest(**to_kwargs(options))).value
