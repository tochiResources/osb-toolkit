from __future__ import annotations

from abc import ABC, abstractmethod

from ....api.timeline_api import TimelineAPI
from ....models.channel2d import Channel2d
from ....models.helper_request import HelperRequest
from ....models.time_range_result import TimeRangeResult
from ....models.timeline_add_request import TimelineAddRequest
from ....models.timeline_all_clips_request import TimelineAllClipsRequest
from ....models.timeline_child_count_request import TimelineChildCountRequest
from ....models.timeline_clip_count_request import TimelineClipCountRequest
from ....models.timeline_clip_item import TimelineClipItem
from ....models.timeline_duration_request import TimelineDurationRequest
from ....models.timeline_flush_request import TimelineFlushRequest
from ....models.timeline_group_request import TimelineGroupRequest
from ....models.timeline_merge_request import TimelineMergeRequest
from ....models.timeline_repeat_request import TimelineRepeatRequest
from ....models.timeline_reverse_request import TimelineReverseRequest
from ....models.timeline_scale_request import TimelineScaleRequest
from ....models.timeline_shift_request import TimelineShiftRequest
from ....models.timeline_slice_request import TimelineSliceRequest
from ....models.timeline_stagger_request import TimelineStaggerRequest
from ....models.timeline_time_range_request import TimelineTimeRangeRequest
from ....models.timeline_tree import TimelineTree
from ....client_support import Disposable
from ...options import HelperOptions, TimelineAddOptions, TimelineAllClipsOptions, TimelineChildCountOptions, TimelineClipCountOptions, TimelineDurationOptions, TimelineFlushOptions, TimelineGroupOptions, TimelineMergeOptions, TimelineRepeatOptions, TimelineReverseOptions, TimelineScaleOptions, TimelineShiftOptions, TimelineSliceOptions, TimelineStaggerOptions, TimelineTimeRangeOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Timeline(Disposable, ABC):
    """The osb_client `Timeline` abstract base client."""

    def __init__(self, api: TimelineAPI) -> None:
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

    def __enter__(self) -> "Timeline":
        """Enters the client context."""
        return self

    def __exit__(self, *_: object) -> None:
        """Closes the client on context exit."""
        self.close()

    @abstractmethod
    def _client_kind(self) -> str:
        """The concrete superset client kind."""

    @overload
    def add(self, channel: Channel2d, timeline: TimelineTree) -> TimelineTree:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            channel: The channel to add as a clip.
            timeline: The timeline tree.

        Returns:
            The timeline with the clip added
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
            The timeline with the clip added
        """
        ...

    @overload
    def add(self, options: TimelineAddOptions) -> TimelineTree:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            options: Add a keyframe channel clip to a timeline at a start time.

        Returns:
            The timeline with the clip added
        """
        ...

    def add(self, *args: object, **kwargs: object) -> TimelineTree:
        """Add a keyframe channel clip to a timeline at a start time.

        Returns:
            The timeline with the clip added
        """
        options = args[0] if args and isinstance(args[0], TimelineAddOptions) else TimelineAddOptions(*args, **kwargs)
        return self._api.add(TimelineAddRequest(**to_kwargs(options))).value

    @overload
    def all_clips(self, timeline: TimelineTree) -> List[TimelineClipItem]:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            timeline: The timeline tree.

        Returns:
            Every timeline clip in shared time coordinates
        """
        ...

    @overload
    def all_clips(self, options: TimelineAllClipsOptions) -> List[TimelineClipItem]:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            options: Return every clip in a timeline tree in shared time coordinates.

        Returns:
            Every timeline clip in shared time coordinates
        """
        ...

    def all_clips(self, *args: object, **kwargs: object) -> List[TimelineClipItem]:
        """Return every clip in a timeline tree in shared time coordinates.

        Returns:
            Every timeline clip in shared time coordinates
        """
        options = args[0] if args and isinstance(args[0], TimelineAllClipsOptions) else TimelineAllClipsOptions(*args, **kwargs)
        return self._api.all_clips(TimelineAllClipsRequest(**to_kwargs(options))).value

    @overload
    def call(self, name: str) -> Any:
        """Dispatch a raw timeline helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """Dispatch a raw timeline helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """Dispatch a raw timeline helper by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """Dispatch a raw timeline helper by name.

        Returns:
            The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def child_count(self, timeline: TimelineTree) -> float:
        """Return the number of direct child timelines.

        Args:
            timeline: The timeline tree.

        Returns:
            The number of direct child timelines
        """
        ...

    @overload
    def child_count(self, options: TimelineChildCountOptions) -> float:
        """Return the number of direct child timelines.

        Args:
            options: Return the number of direct child timelines.

        Returns:
            The number of direct child timelines
        """
        ...

    def child_count(self, *args: object, **kwargs: object) -> float:
        """Return the number of direct child timelines.

        Returns:
            The number of direct child timelines
        """
        options = args[0] if args and isinstance(args[0], TimelineChildCountOptions) else TimelineChildCountOptions(*args, **kwargs)
        return self._api.child_count(TimelineChildCountRequest(**to_kwargs(options))).value

    @overload
    def clip_count(self, timeline: TimelineTree) -> float:
        """Return the total number of clips across a timeline tree.

        Args:
            timeline: The timeline tree.

        Returns:
            The total number of clips in the timeline tree
        """
        ...

    @overload
    def clip_count(self, options: TimelineClipCountOptions) -> float:
        """Return the total number of clips across a timeline tree.

        Args:
            options: Return the total number of clips across a timeline tree.

        Returns:
            The total number of clips in the timeline tree
        """
        ...

    def clip_count(self, *args: object, **kwargs: object) -> float:
        """Return the total number of clips across a timeline tree.

        Returns:
            The total number of clips in the timeline tree
        """
        options = args[0] if args and isinstance(args[0], TimelineClipCountOptions) else TimelineClipCountOptions(*args, **kwargs)
        return self._api.clip_count(TimelineClipCountRequest(**to_kwargs(options))).value

    @overload
    def duration(self, timeline: TimelineTree) -> float:
        """Return a timeline tree's latest clip end time.

        Args:
            timeline: The timeline tree.

        Returns:
            The latest clip end time in milliseconds
        """
        ...

    @overload
    def duration(self, options: TimelineDurationOptions) -> float:
        """Return a timeline tree's latest clip end time.

        Args:
            options: Return a timeline tree's latest clip end time.

        Returns:
            The latest clip end time in milliseconds
        """
        ...

    def duration(self, *args: object, **kwargs: object) -> float:
        """Return a timeline tree's latest clip end time.

        Returns:
            The latest clip end time in milliseconds
        """
        options = args[0] if args and isinstance(args[0], TimelineDurationOptions) else TimelineDurationOptions(*args, **kwargs)
        return self._api.duration(TimelineDurationRequest(**to_kwargs(options))).value

    @overload
    def flush(self, timeline: TimelineTree) -> TimelineTree:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            timeline: The timeline tree.

        Returns:
            The flattened timeline tree with absolute clip times
        """
        ...

    @overload
    def flush(self, options: TimelineFlushOptions) -> TimelineTree:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            options: Flatten a timeline tree and resolve every clip to absolute time.

        Returns:
            The flattened timeline tree with absolute clip times
        """
        ...

    def flush(self, *args: object, **kwargs: object) -> TimelineTree:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Returns:
            The flattened timeline tree with absolute clip times
        """
        options = args[0] if args and isinstance(args[0], TimelineFlushOptions) else TimelineFlushOptions(*args, **kwargs)
        return self._api.flush(TimelineFlushRequest(**to_kwargs(options))).value

    @overload
    def group(self, timeline: TimelineTree) -> TimelineTree:
        """Add a child timeline group and return the updated timeline.

        Args:
            timeline: The timeline tree.

        Returns:
            The timeline with the child group added
        """
        ...

    @overload
    def group(self, timeline: TimelineTree, child: Optional[TimelineTree]) -> TimelineTree:
        """Add a child timeline group and return the updated timeline.

        Args:
            timeline: The timeline tree.
            child: The child timeline to group.

        Returns:
            The timeline with the child group added
        """
        ...

    @overload
    def group(self, options: TimelineGroupOptions) -> TimelineTree:
        """Add a child timeline group and return the updated timeline.

        Args:
            options: Add a child timeline group and return the updated timeline.

        Returns:
            The timeline with the child group added
        """
        ...

    def group(self, *args: object, **kwargs: object) -> TimelineTree:
        """Add a child timeline group and return the updated timeline.

        Returns:
            The timeline with the child group added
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
            The timeline with the other tree overlaid
        """
        ...

    @overload
    def merge(self, options: TimelineMergeOptions) -> TimelineTree:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            options: Overlay another timeline's clips and children onto a timeline.

        Returns:
            The timeline with the other tree overlaid
        """
        ...

    def merge(self, *args: object, **kwargs: object) -> TimelineTree:
        """Overlay another timeline's clips and children onto a timeline.

        Returns:
            The timeline with the other tree overlaid
        """
        options = args[0] if args and isinstance(args[0], TimelineMergeOptions) else TimelineMergeOptions(*args, **kwargs)
        return self._api.merge(TimelineMergeRequest(**to_kwargs(options))).value

    def new(self) -> TimelineTree:
        """Create an empty timeline model.

        Returns:
            An empty timeline tree
        """
        return self._api.new({}).value

    @overload
    def repeat(self, timeline: TimelineTree) -> TimelineTree:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            timeline: The timeline tree.

        Returns:
            The repeated timeline tree
        """
        ...

    @overload
    def repeat(self, timeline: TimelineTree, count: Optional[int]) -> TimelineTree:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            timeline: The timeline tree.
            count: The repeat count.

        Returns:
            The repeated timeline tree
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
            The repeated timeline tree
        """
        ...

    @overload
    def repeat(self, options: TimelineRepeatOptions) -> TimelineTree:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            options: Tile a timeline several times, optionally ping-ponging alternate copies.

        Returns:
            The repeated timeline tree
        """
        ...

    def repeat(self, *args: object, **kwargs: object) -> TimelineTree:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Returns:
            The repeated timeline tree
        """
        options = args[0] if args and isinstance(args[0], TimelineRepeatOptions) else TimelineRepeatOptions(*args, **kwargs)
        return self._api.repeat(TimelineRepeatRequest(**to_kwargs(options))).value

    @overload
    def reverse(self, timeline: TimelineTree) -> TimelineTree:
        """Reverse a timeline in time about a start and end time.

        Args:
            timeline: The timeline tree.

        Returns:
            The time-reversed timeline tree
        """
        ...

    @overload
    def reverse(self, timeline: TimelineTree, end: Optional[float]) -> TimelineTree:
        """Reverse a timeline in time about a start and end time.

        Args:
            timeline: The timeline tree.
            end: The range end.

        Returns:
            The time-reversed timeline tree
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
            The time-reversed timeline tree
        """
        ...

    @overload
    def reverse(self, options: TimelineReverseOptions) -> TimelineTree:
        """Reverse a timeline in time about a start and end time.

        Args:
            options: Reverse a timeline in time about a start and end time.

        Returns:
            The time-reversed timeline tree
        """
        ...

    def reverse(self, *args: object, **kwargs: object) -> TimelineTree:
        """Reverse a timeline in time about a start and end time.

        Returns:
            The time-reversed timeline tree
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
            The time-scaled timeline tree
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
            The time-scaled timeline tree
        """
        ...

    @overload
    def scale(self, options: TimelineScaleOptions) -> TimelineTree:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            options: Scale a timeline in time about an anchor by a factor.

        Returns:
            The time-scaled timeline tree
        """
        ...

    def scale(self, *args: object, **kwargs: object) -> TimelineTree:
        """Scale a timeline in time about an anchor by a factor.

        Returns:
            The time-scaled timeline tree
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
            The shifted timeline tree
        """
        ...

    @overload
    def shift(self, options: TimelineShiftOptions) -> TimelineTree:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            options: Shift a timeline and its children by a delta in milliseconds.

        Returns:
            The shifted timeline tree
        """
        ...

    def shift(self, *args: object, **kwargs: object) -> TimelineTree:
        """Shift a timeline and its children by a delta in milliseconds.

        Returns:
            The shifted timeline tree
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
            The sliced sub-timeline rebased to zero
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
            The sliced sub-timeline rebased to zero
        """
        ...

    @overload
    def slice(self, options: TimelineSliceOptions) -> TimelineTree:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            options: Extract a sub-timeline over a time range and rebase it to zero.

        Returns:
            The sliced sub-timeline rebased to zero
        """
        ...

    def slice(self, *args: object, **kwargs: object) -> TimelineTree:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Returns:
            The sliced sub-timeline rebased to zero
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
            The staggered timeline tree
        """
        ...

    @overload
    def stagger(self, options: TimelineStaggerOptions) -> TimelineTree:
        """Offset each clip in a timeline by an index times a step.

        Args:
            options: Offset each clip in a timeline by an index times a step.

        Returns:
            The staggered timeline tree
        """
        ...

    def stagger(self, *args: object, **kwargs: object) -> TimelineTree:
        """Offset each clip in a timeline by an index times a step.

        Returns:
            The staggered timeline tree
        """
        options = args[0] if args and isinstance(args[0], TimelineStaggerOptions) else TimelineStaggerOptions(*args, **kwargs)
        return self._api.stagger(TimelineStaggerRequest(**to_kwargs(options))).value

    @overload
    def time_range(self, timeline: TimelineTree) -> TimeRangeResult | None:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            timeline: The timeline tree.

        Returns:
            The occupied start and end time, or `null` when empty
        """
        ...

    @overload
    def time_range(self, options: TimelineTimeRangeOptions) -> TimeRangeResult | None:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            options: Return a timeline's occupied start and end time, or null when empty.

        Returns:
            The occupied start and end time, or `null` when empty
        """
        ...

    def time_range(self, *args: object, **kwargs: object) -> TimeRangeResult | None:
        """Return a timeline's occupied start and end time, or null when empty.

        Returns:
            The occupied start and end time, or `null` when empty
        """
        options = args[0] if args and isinstance(args[0], TimelineTimeRangeOptions) else TimelineTimeRangeOptions(*args, **kwargs)
        return self._api.time_range(TimelineTimeRangeRequest(**to_kwargs(options))).value
