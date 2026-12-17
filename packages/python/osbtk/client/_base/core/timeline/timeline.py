from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.timeline.timeline_api import TimelineAPI
from osbtk.models.keyframe.channel2d import Channel2d
from osbtk.models.api.core.helper_request import HelperRequest
from osbtk.models.api.timeline.time_range_result import TimeRangeResult
from osbtk.models.api.timeline.timeline_add_request import TimelineAddRequest
from osbtk.models.api.timeline.timeline_all_clips_request import TimelineAllClipsRequest
from osbtk.models.api.timeline.timeline_child_count_request import TimelineChildCountRequest
from osbtk.models.api.timeline.timeline_clip_count_request import TimelineClipCountRequest
from osbtk.models.timeline.timeline_clip_item import TimelineClipItem
from osbtk.models.api.timeline.timeline_duration_request import TimelineDurationRequest
from osbtk.models.api.timeline.timeline_flush_request import TimelineFlushRequest
from osbtk.models.api.timeline.timeline_group_request import TimelineGroupRequest
from osbtk.models.api.timeline.timeline_merge_request import TimelineMergeRequest
from osbtk.models.api.timeline.timeline_repeat_request import TimelineRepeatRequest
from osbtk.models.api.timeline.timeline_reverse_request import TimelineReverseRequest
from osbtk.models.api.timeline.timeline_scale_request import TimelineScaleRequest
from osbtk.models.api.timeline.timeline_shift_request import TimelineShiftRequest
from osbtk.models.api.timeline.timeline_slice_request import TimelineSliceRequest
from osbtk.models.api.timeline.timeline_stagger_request import TimelineStaggerRequest
from osbtk.models.api.timeline.timeline_time_range_request import TimelineTimeRangeRequest
from osbtk.models.timeline.timeline_tree import TimelineTree
from osbtk.client.options import HelperOptions, TimelineAddOptions, TimelineAllClipsOptions, TimelineChildCountOptions, TimelineClipCountOptions, TimelineDurationOptions, TimelineFlushOptions, TimelineGroupOptions, TimelineMergeOptions, TimelineRepeatOptions, TimelineReverseOptions, TimelineScaleOptions, TimelineShiftOptions, TimelineSliceOptions, TimelineStaggerOptions, TimelineTimeRangeOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Timeline(ABC):
    """The stateless osb_client `Timeline` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Timeline` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> TimelineAPI:
        """Returns the generated `Timeline` API bound to the stateless native bridge."""
        return TimelineAPI(cls._configuration())

    @overload
    @classmethod
    def add(cls, channel: Channel2d, timeline: TimelineTree) -> TimelineTree:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            channel: The channel to add as a clip.
            timeline: The timeline tree.

        Returns:
            The timeline with the clip added
        """
        ...

    @overload
    @classmethod
    def add(cls, channel: Channel2d, timeline: TimelineTree, start: Optional[float]) -> TimelineTree:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            channel: The channel to add as a clip.
            timeline: The timeline tree.
            start: The clip start time.

        Returns:
            The timeline with the clip added
        """
        ...

    @overload
    @classmethod
    def add(cls, options: TimelineAddOptions) -> TimelineTree:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            options: Add a keyframe channel clip to a timeline at a start time.

        Returns:
            The timeline with the clip added
        """
        ...

    @classmethod
    def add(cls, *args: object, **kwargs: object) -> TimelineTree:
        """Add a keyframe channel clip to a timeline at a start time.

        Returns:
            The timeline with the clip added
        """
        options = args[0] if args and isinstance(args[0], TimelineAddOptions) else TimelineAddOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).add(TimelineAddRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def all_clips(cls, timeline: TimelineTree) -> List[TimelineClipItem]:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            timeline: The timeline tree.

        Returns:
            Every timeline clip in shared time coordinates
        """
        ...

    @overload
    @classmethod
    def all_clips(cls, options: TimelineAllClipsOptions) -> List[TimelineClipItem]:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            options: Return every clip in a timeline tree in shared time coordinates.

        Returns:
            Every timeline clip in shared time coordinates
        """
        ...

    @classmethod
    def all_clips(cls, *args: object, **kwargs: object) -> List[TimelineClipItem]:
        """Return every clip in a timeline tree in shared time coordinates.

        Returns:
            Every timeline clip in shared time coordinates
        """
        options = args[0] if args and isinstance(args[0], TimelineAllClipsOptions) else TimelineAllClipsOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).all_clips(TimelineAllClipsRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def call(cls, name: str) -> Any:
        """Dispatch a raw timeline helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
        """
        ...

    @overload
    @classmethod
    def call(cls, name: str, input: Optional[Any]) -> Any:
        """Dispatch a raw timeline helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
        """
        ...

    @overload
    @classmethod
    def call(cls, options: HelperOptions) -> Any:
        """Dispatch a raw timeline helper by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
        """
        ...

    @classmethod
    def call(cls, *args: object, **kwargs: object) -> Any:
        """Dispatch a raw timeline helper by name.

        Returns:
            The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).call(HelperRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def child_count(cls, timeline: TimelineTree) -> float:
        """Return the number of direct child timelines.

        Args:
            timeline: The timeline tree.

        Returns:
            The number of direct child timelines
        """
        ...

    @overload
    @classmethod
    def child_count(cls, options: TimelineChildCountOptions) -> float:
        """Return the number of direct child timelines.

        Args:
            options: Return the number of direct child timelines.

        Returns:
            The number of direct child timelines
        """
        ...

    @classmethod
    def child_count(cls, *args: object, **kwargs: object) -> float:
        """Return the number of direct child timelines.

        Returns:
            The number of direct child timelines
        """
        options = args[0] if args and isinstance(args[0], TimelineChildCountOptions) else TimelineChildCountOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).child_count(TimelineChildCountRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def clip_count(cls, timeline: TimelineTree) -> float:
        """Return the total number of clips across a timeline tree.

        Args:
            timeline: The timeline tree.

        Returns:
            The total number of clips in the timeline tree
        """
        ...

    @overload
    @classmethod
    def clip_count(cls, options: TimelineClipCountOptions) -> float:
        """Return the total number of clips across a timeline tree.

        Args:
            options: Return the total number of clips across a timeline tree.

        Returns:
            The total number of clips in the timeline tree
        """
        ...

    @classmethod
    def clip_count(cls, *args: object, **kwargs: object) -> float:
        """Return the total number of clips across a timeline tree.

        Returns:
            The total number of clips in the timeline tree
        """
        options = args[0] if args and isinstance(args[0], TimelineClipCountOptions) else TimelineClipCountOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).clip_count(TimelineClipCountRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def duration(cls, timeline: TimelineTree) -> float:
        """Return a timeline tree's latest clip end time.

        Args:
            timeline: The timeline tree.

        Returns:
            The latest clip end time in milliseconds
        """
        ...

    @overload
    @classmethod
    def duration(cls, options: TimelineDurationOptions) -> float:
        """Return a timeline tree's latest clip end time.

        Args:
            options: Return a timeline tree's latest clip end time.

        Returns:
            The latest clip end time in milliseconds
        """
        ...

    @classmethod
    def duration(cls, *args: object, **kwargs: object) -> float:
        """Return a timeline tree's latest clip end time.

        Returns:
            The latest clip end time in milliseconds
        """
        options = args[0] if args and isinstance(args[0], TimelineDurationOptions) else TimelineDurationOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).duration(TimelineDurationRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def flush(cls, timeline: TimelineTree) -> TimelineTree:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            timeline: The timeline tree.

        Returns:
            The flattened timeline tree with absolute clip times
        """
        ...

    @overload
    @classmethod
    def flush(cls, options: TimelineFlushOptions) -> TimelineTree:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            options: Flatten a timeline tree and resolve every clip to absolute time.

        Returns:
            The flattened timeline tree with absolute clip times
        """
        ...

    @classmethod
    def flush(cls, *args: object, **kwargs: object) -> TimelineTree:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Returns:
            The flattened timeline tree with absolute clip times
        """
        options = args[0] if args and isinstance(args[0], TimelineFlushOptions) else TimelineFlushOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).flush(TimelineFlushRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def group(cls, timeline: TimelineTree) -> TimelineTree:
        """Add a child timeline group and return the updated timeline.

        Args:
            timeline: The timeline tree.

        Returns:
            The timeline with the child group added
        """
        ...

    @overload
    @classmethod
    def group(cls, timeline: TimelineTree, child: Optional[TimelineTree]) -> TimelineTree:
        """Add a child timeline group and return the updated timeline.

        Args:
            timeline: The timeline tree.
            child: The child timeline to group.

        Returns:
            The timeline with the child group added
        """
        ...

    @overload
    @classmethod
    def group(cls, options: TimelineGroupOptions) -> TimelineTree:
        """Add a child timeline group and return the updated timeline.

        Args:
            options: Add a child timeline group and return the updated timeline.

        Returns:
            The timeline with the child group added
        """
        ...

    @classmethod
    def group(cls, *args: object, **kwargs: object) -> TimelineTree:
        """Add a child timeline group and return the updated timeline.

        Returns:
            The timeline with the child group added
        """
        options = args[0] if args and isinstance(args[0], TimelineGroupOptions) else TimelineGroupOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).group(TimelineGroupRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def merge(cls, other: TimelineTree, timeline: TimelineTree) -> TimelineTree:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            other: The other timeline.
            timeline: The timeline tree.

        Returns:
            The timeline with the other tree overlaid
        """
        ...

    @overload
    @classmethod
    def merge(cls, options: TimelineMergeOptions) -> TimelineTree:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            options: Overlay another timeline's clips and children onto a timeline.

        Returns:
            The timeline with the other tree overlaid
        """
        ...

    @classmethod
    def merge(cls, *args: object, **kwargs: object) -> TimelineTree:
        """Overlay another timeline's clips and children onto a timeline.

        Returns:
            The timeline with the other tree overlaid
        """
        options = args[0] if args and isinstance(args[0], TimelineMergeOptions) else TimelineMergeOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).merge(TimelineMergeRequest(**to_kwargs(options))).value

    @classmethod
    def new(cls) -> TimelineTree:
        """Create an empty timeline model.

        Returns:
            An empty timeline tree
        """
        return TimelineAPI(cls._configuration()).new({}).value

    @overload
    @classmethod
    def repeat(cls, timeline: TimelineTree) -> TimelineTree:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            timeline: The timeline tree.

        Returns:
            The repeated timeline tree
        """
        ...

    @overload
    @classmethod
    def repeat(cls, timeline: TimelineTree, count: Optional[int]) -> TimelineTree:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            timeline: The timeline tree.
            count: The repeat count.

        Returns:
            The repeated timeline tree
        """
        ...

    @overload
    @classmethod
    def repeat(cls, timeline: TimelineTree, count: Optional[int], pingPong: Optional[bool]) -> TimelineTree:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            timeline: The timeline tree.
            count: The repeat count.
            pingPong: Whether alternating copies ping-pong.

        Returns:
            The repeated timeline tree
        """
        ...

    @overload
    @classmethod
    def repeat(cls, options: TimelineRepeatOptions) -> TimelineTree:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            options: Tile a timeline several times, optionally ping-ponging alternate copies.

        Returns:
            The repeated timeline tree
        """
        ...

    @classmethod
    def repeat(cls, *args: object, **kwargs: object) -> TimelineTree:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Returns:
            The repeated timeline tree
        """
        options = args[0] if args and isinstance(args[0], TimelineRepeatOptions) else TimelineRepeatOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).repeat(TimelineRepeatRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def reverse(cls, timeline: TimelineTree) -> TimelineTree:
        """Reverse a timeline in time about a start and end time.

        Args:
            timeline: The timeline tree.

        Returns:
            The time-reversed timeline tree
        """
        ...

    @overload
    @classmethod
    def reverse(cls, timeline: TimelineTree, end: Optional[float]) -> TimelineTree:
        """Reverse a timeline in time about a start and end time.

        Args:
            timeline: The timeline tree.
            end: The range end.

        Returns:
            The time-reversed timeline tree
        """
        ...

    @overload
    @classmethod
    def reverse(cls, timeline: TimelineTree, end: Optional[float], start: Optional[float]) -> TimelineTree:
        """Reverse a timeline in time about a start and end time.

        Args:
            timeline: The timeline tree.
            end: The range end.
            start: The range start.

        Returns:
            The time-reversed timeline tree
        """
        ...

    @overload
    @classmethod
    def reverse(cls, options: TimelineReverseOptions) -> TimelineTree:
        """Reverse a timeline in time about a start and end time.

        Args:
            options: Reverse a timeline in time about a start and end time.

        Returns:
            The time-reversed timeline tree
        """
        ...

    @classmethod
    def reverse(cls, *args: object, **kwargs: object) -> TimelineTree:
        """Reverse a timeline in time about a start and end time.

        Returns:
            The time-reversed timeline tree
        """
        options = args[0] if args and isinstance(args[0], TimelineReverseOptions) else TimelineReverseOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).reverse(TimelineReverseRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def scale(cls, factor: float, timeline: TimelineTree) -> TimelineTree:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            factor: The scaling factor.
            timeline: The timeline tree.

        Returns:
            The time-scaled timeline tree
        """
        ...

    @overload
    @classmethod
    def scale(cls, factor: float, timeline: TimelineTree, anchor: Optional[float]) -> TimelineTree:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            factor: The scaling factor.
            timeline: The timeline tree.
            anchor: The scaling anchor time.

        Returns:
            The time-scaled timeline tree
        """
        ...

    @overload
    @classmethod
    def scale(cls, options: TimelineScaleOptions) -> TimelineTree:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            options: Scale a timeline in time about an anchor by a factor.

        Returns:
            The time-scaled timeline tree
        """
        ...

    @classmethod
    def scale(cls, *args: object, **kwargs: object) -> TimelineTree:
        """Scale a timeline in time about an anchor by a factor.

        Returns:
            The time-scaled timeline tree
        """
        options = args[0] if args and isinstance(args[0], TimelineScaleOptions) else TimelineScaleOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).scale(TimelineScaleRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def shift(cls, delta: float, timeline: TimelineTree) -> TimelineTree:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            delta: The shift delta.
            timeline: The timeline tree.

        Returns:
            The shifted timeline tree
        """
        ...

    @overload
    @classmethod
    def shift(cls, options: TimelineShiftOptions) -> TimelineTree:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            options: Shift a timeline and its children by a delta in milliseconds.

        Returns:
            The shifted timeline tree
        """
        ...

    @classmethod
    def shift(cls, *args: object, **kwargs: object) -> TimelineTree:
        """Shift a timeline and its children by a delta in milliseconds.

        Returns:
            The shifted timeline tree
        """
        options = args[0] if args and isinstance(args[0], TimelineShiftOptions) else TimelineShiftOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).shift(TimelineShiftRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def slice(cls, start: float, timeline: TimelineTree) -> TimelineTree:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            start: The slice start.
            timeline: The timeline tree.

        Returns:
            The sliced sub-timeline rebased to zero
        """
        ...

    @overload
    @classmethod
    def slice(cls, start: float, timeline: TimelineTree, end: Optional[float]) -> TimelineTree:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            start: The slice start.
            timeline: The timeline tree.
            end: The slice end.

        Returns:
            The sliced sub-timeline rebased to zero
        """
        ...

    @overload
    @classmethod
    def slice(cls, options: TimelineSliceOptions) -> TimelineTree:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            options: Extract a sub-timeline over a time range and rebase it to zero.

        Returns:
            The sliced sub-timeline rebased to zero
        """
        ...

    @classmethod
    def slice(cls, *args: object, **kwargs: object) -> TimelineTree:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Returns:
            The sliced sub-timeline rebased to zero
        """
        options = args[0] if args and isinstance(args[0], TimelineSliceOptions) else TimelineSliceOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).slice(TimelineSliceRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def stagger(cls, step: float, timeline: TimelineTree) -> TimelineTree:
        """Offset each clip in a timeline by an index times a step.

        Args:
            step: The stagger step.
            timeline: The timeline tree.

        Returns:
            The staggered timeline tree
        """
        ...

    @overload
    @classmethod
    def stagger(cls, options: TimelineStaggerOptions) -> TimelineTree:
        """Offset each clip in a timeline by an index times a step.

        Args:
            options: Offset each clip in a timeline by an index times a step.

        Returns:
            The staggered timeline tree
        """
        ...

    @classmethod
    def stagger(cls, *args: object, **kwargs: object) -> TimelineTree:
        """Offset each clip in a timeline by an index times a step.

        Returns:
            The staggered timeline tree
        """
        options = args[0] if args and isinstance(args[0], TimelineStaggerOptions) else TimelineStaggerOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).stagger(TimelineStaggerRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def time_range(cls, timeline: TimelineTree) -> TimeRangeResult | None:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            timeline: The timeline tree.

        Returns:
            The occupied start and end time, or `null` when empty
        """
        ...

    @overload
    @classmethod
    def time_range(cls, options: TimelineTimeRangeOptions) -> TimeRangeResult | None:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            options: Return a timeline's occupied start and end time, or null when empty.

        Returns:
            The occupied start and end time, or `null` when empty
        """
        ...

    @classmethod
    def time_range(cls, *args: object, **kwargs: object) -> TimeRangeResult | None:
        """Return a timeline's occupied start and end time, or null when empty.

        Returns:
            The occupied start and end time, or `null` when empty
        """
        options = args[0] if args and isinstance(args[0], TimelineTimeRangeOptions) else TimelineTimeRangeOptions(*args, **kwargs)
        return TimelineAPI(cls._configuration()).time_range(TimelineTimeRangeRequest(**to_kwargs(options))).value
