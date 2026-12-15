from __future__ import annotations

from ...api.timeline_api import TimelineAPI
from ...models.helper_request import HelperRequest
from ...models.timeline_request import TimelineRequest
from ..options import HelperOptions, TimelineOptions, to_kwargs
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
    def add(self) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float]) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, options: TimelineOptions) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.add helper result
        """
        ...

    def add(self, *args: object, **kwargs: object) -> Any:
        """Add a keyframe channel clip to a timeline at a start time.

        Returns:
            The Timeline.add helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.add(TimelineRequest(**to_kwargs(options))).value

    @overload
    def all_clips(self) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float]) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, options: TimelineOptions) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    def all_clips(self, *args: object, **kwargs: object) -> Any:
        """Return every clip in a timeline tree in shared time coordinates.

        Returns:
            The Timeline.allClips helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.all_clips(TimelineRequest(**to_kwargs(options))).value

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
    def child_count(self) -> Any:
        """Return the number of direct child timelines.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float]) -> Any:
        """Return the number of direct child timelines.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Return the number of direct child timelines.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Return the number of direct child timelines.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Return the number of direct child timelines.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Return the number of direct child timelines.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Return the number of direct child timelines.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Return the number of direct child timelines.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Return the number of direct child timelines.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Return the number of direct child timelines.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Return the number of direct child timelines.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Return the number of direct child timelines.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Return the number of direct child timelines.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, options: TimelineOptions) -> Any:
        """Return the number of direct child timelines.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    def child_count(self, *args: object, **kwargs: object) -> Any:
        """Return the number of direct child timelines.

        Returns:
            The Timeline.childCount helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.child_count(TimelineRequest(**to_kwargs(options))).value

    @overload
    def clip_count(self) -> Any:
        """Return the total number of clips across a timeline tree.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float]) -> Any:
        """Return the total number of clips across a timeline tree.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Return the total number of clips across a timeline tree.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Return the total number of clips across a timeline tree.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Return the total number of clips across a timeline tree.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Return the total number of clips across a timeline tree.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Return the total number of clips across a timeline tree.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Return the total number of clips across a timeline tree.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Return the total number of clips across a timeline tree.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Return the total number of clips across a timeline tree.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Return the total number of clips across a timeline tree.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Return the total number of clips across a timeline tree.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Return the total number of clips across a timeline tree.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, options: TimelineOptions) -> Any:
        """Return the total number of clips across a timeline tree.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    def clip_count(self, *args: object, **kwargs: object) -> Any:
        """Return the total number of clips across a timeline tree.

        Returns:
            The Timeline.clipCount helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.clip_count(TimelineRequest(**to_kwargs(options))).value

    @overload
    def duration(self) -> Any:
        """Return a timeline tree's latest clip end time.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float]) -> Any:
        """Return a timeline tree's latest clip end time.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Return a timeline tree's latest clip end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Return a timeline tree's latest clip end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Return a timeline tree's latest clip end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Return a timeline tree's latest clip end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Return a timeline tree's latest clip end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Return a timeline tree's latest clip end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Return a timeline tree's latest clip end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Return a timeline tree's latest clip end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Return a timeline tree's latest clip end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Return a timeline tree's latest clip end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Return a timeline tree's latest clip end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, options: TimelineOptions) -> Any:
        """Return a timeline tree's latest clip end time.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.duration helper result
        """
        ...

    def duration(self, *args: object, **kwargs: object) -> Any:
        """Return a timeline tree's latest clip end time.

        Returns:
            The Timeline.duration helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.duration(TimelineRequest(**to_kwargs(options))).value

    @overload
    def flush(self) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float]) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, options: TimelineOptions) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.flush helper result
        """
        ...

    def flush(self, *args: object, **kwargs: object) -> Any:
        """Flatten a timeline tree and resolve every clip to absolute time.

        Returns:
            The Timeline.flush helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.flush(TimelineRequest(**to_kwargs(options))).value

    @overload
    def group(self) -> Any:
        """Add a child timeline group and return the updated timeline.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float]) -> Any:
        """Add a child timeline group and return the updated timeline.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Add a child timeline group and return the updated timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Add a child timeline group and return the updated timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Add a child timeline group and return the updated timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Add a child timeline group and return the updated timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Add a child timeline group and return the updated timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Add a child timeline group and return the updated timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Add a child timeline group and return the updated timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Add a child timeline group and return the updated timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Add a child timeline group and return the updated timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Add a child timeline group and return the updated timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Add a child timeline group and return the updated timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, options: TimelineOptions) -> Any:
        """Add a child timeline group and return the updated timeline.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.group helper result
        """
        ...

    def group(self, *args: object, **kwargs: object) -> Any:
        """Add a child timeline group and return the updated timeline.

        Returns:
            The Timeline.group helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.group(TimelineRequest(**to_kwargs(options))).value

    @overload
    def merge(self) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float]) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, options: TimelineOptions) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.merge helper result
        """
        ...

    def merge(self, *args: object, **kwargs: object) -> Any:
        """Overlay another timeline's clips and children onto a timeline.

        Returns:
            The Timeline.merge helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.merge(TimelineRequest(**to_kwargs(options))).value

    @overload
    def new(self) -> Any:
        """Create an empty timeline model.

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float]) -> Any:
        """Create an empty timeline model.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Create an empty timeline model.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Create an empty timeline model.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Create an empty timeline model.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Create an empty timeline model.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Create an empty timeline model.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Create an empty timeline model.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Create an empty timeline model.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Create an empty timeline model.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Create an empty timeline model.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Create an empty timeline model.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Create an empty timeline model.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, options: TimelineOptions) -> Any:
        """Create an empty timeline model.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.new helper result
        """
        ...

    def new(self, *args: object, **kwargs: object) -> Any:
        """Create an empty timeline model.

        Returns:
            The Timeline.new helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.new(TimelineRequest(**to_kwargs(options))).value

    @overload
    def repeat(self) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float]) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, options: TimelineOptions) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    def repeat(self, *args: object, **kwargs: object) -> Any:
        """Tile a timeline several times, optionally ping-ponging alternate copies.

        Returns:
            The Timeline.repeat helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.repeat(TimelineRequest(**to_kwargs(options))).value

    @overload
    def reverse(self) -> Any:
        """Reverse a timeline in time about a start and end time.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float]) -> Any:
        """Reverse a timeline in time about a start and end time.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Reverse a timeline in time about a start and end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Reverse a timeline in time about a start and end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Reverse a timeline in time about a start and end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Reverse a timeline in time about a start and end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Reverse a timeline in time about a start and end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Reverse a timeline in time about a start and end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Reverse a timeline in time about a start and end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Reverse a timeline in time about a start and end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Reverse a timeline in time about a start and end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Reverse a timeline in time about a start and end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Reverse a timeline in time about a start and end time.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, options: TimelineOptions) -> Any:
        """Reverse a timeline in time about a start and end time.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    def reverse(self, *args: object, **kwargs: object) -> Any:
        """Reverse a timeline in time about a start and end time.

        Returns:
            The Timeline.reverse helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.reverse(TimelineRequest(**to_kwargs(options))).value

    @overload
    def scale(self) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float]) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, options: TimelineOptions) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.scale helper result
        """
        ...

    def scale(self, *args: object, **kwargs: object) -> Any:
        """Scale a timeline in time about an anchor by a factor.

        Returns:
            The Timeline.scale helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.scale(TimelineRequest(**to_kwargs(options))).value

    @overload
    def shift(self) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float]) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, options: TimelineOptions) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.shift helper result
        """
        ...

    def shift(self, *args: object, **kwargs: object) -> Any:
        """Shift a timeline and its children by a delta in milliseconds.

        Returns:
            The Timeline.shift helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.shift(TimelineRequest(**to_kwargs(options))).value

    @overload
    def slice(self) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float]) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, options: TimelineOptions) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.slice helper result
        """
        ...

    def slice(self, *args: object, **kwargs: object) -> Any:
        """Extract a sub-timeline over a time range and rebase it to zero.

        Returns:
            The Timeline.slice helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.slice(TimelineRequest(**to_kwargs(options))).value

    @overload
    def stagger(self) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float]) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, options: TimelineOptions) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    def stagger(self, *args: object, **kwargs: object) -> Any:
        """Offset each clip in a timeline by an index times a step.

        Returns:
            The Timeline.stagger helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.stagger(TimelineRequest(**to_kwargs(options))).value

    @overload
    def time_range(self) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float]) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int]) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float]) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float]) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float]) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any]) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool]) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float]) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float]) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any], count: Optional[int], delta: Optional[float], end: Optional[float], factor: Optional[float], other: Optional[Any], pingPong: Optional[bool], start: Optional[float], step: Optional[float], timeline: Optional[Any]) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.
            child: A child timeline to group.
            count: The repeat count.
            delta: The shift delta.
            end: The range end time.
            factor: The scaling factor.
            other: Another timeline for merge.
            pingPong: Whether repeats ping-pong.
            start: The range start time.
            step: The stagger step.
            timeline: The timeline model (`{ clips, children }`).

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, options: TimelineOptions) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    def time_range(self, *args: object, **kwargs: object) -> Any:
        """Return a timeline's occupied start and end time, or null when empty.

        Returns:
            The Timeline.timeRange helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.time_range(TimelineRequest(**to_kwargs(options))).value
