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
        """The Timeline.add helper result

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float]) -> Any:
        """The Timeline.add helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.add helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.add helper result
        """
        ...

    @overload
    def add(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.add helper result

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
        """The Timeline.add helper result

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
        """The Timeline.add helper result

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
        """The Timeline.add helper result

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
        """The Timeline.add helper result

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
        """The Timeline.add helper result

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
        """The Timeline.add helper result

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
        """The Timeline.add helper result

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
        """The Timeline.add helper result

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
        """The Timeline.add helper result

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
        """The Timeline.add helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.add helper result
        """
        ...

    def add(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.add helper result

        Returns:
            The Timeline.add helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.add(TimelineRequest(**to_kwargs(options))).value

    @overload
    def all_clips(self) -> Any:
        """The Timeline.allClips helper result

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float]) -> Any:
        """The Timeline.allClips helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.allClips helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    @overload
    def all_clips(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.allClips helper result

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
        """The Timeline.allClips helper result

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
        """The Timeline.allClips helper result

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
        """The Timeline.allClips helper result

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
        """The Timeline.allClips helper result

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
        """The Timeline.allClips helper result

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
        """The Timeline.allClips helper result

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
        """The Timeline.allClips helper result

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
        """The Timeline.allClips helper result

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
        """The Timeline.allClips helper result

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
        """The Timeline.allClips helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.allClips helper result
        """
        ...

    def all_clips(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.allClips helper result

        Returns:
            The Timeline.allClips helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.all_clips(TimelineRequest(**to_kwargs(options))).value

    @overload
    def call(self, name: str) -> Any:
        """The timeline helper result

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The timeline helper result
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """The timeline helper result

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The timeline helper result
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """The timeline helper result

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The timeline helper result
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """The timeline helper result

        Returns:
            The timeline helper result
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def child_count(self) -> Any:
        """The Timeline.childCount helper result

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float]) -> Any:
        """The Timeline.childCount helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.childCount helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    @overload
    def child_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.childCount helper result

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
        """The Timeline.childCount helper result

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
        """The Timeline.childCount helper result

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
        """The Timeline.childCount helper result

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
        """The Timeline.childCount helper result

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
        """The Timeline.childCount helper result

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
        """The Timeline.childCount helper result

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
        """The Timeline.childCount helper result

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
        """The Timeline.childCount helper result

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
        """The Timeline.childCount helper result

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
        """The Timeline.childCount helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.childCount helper result
        """
        ...

    def child_count(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.childCount helper result

        Returns:
            The Timeline.childCount helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.child_count(TimelineRequest(**to_kwargs(options))).value

    @overload
    def clip_count(self) -> Any:
        """The Timeline.clipCount helper result

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float]) -> Any:
        """The Timeline.clipCount helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.clipCount helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    @overload
    def clip_count(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.clipCount helper result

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
        """The Timeline.clipCount helper result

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
        """The Timeline.clipCount helper result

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
        """The Timeline.clipCount helper result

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
        """The Timeline.clipCount helper result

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
        """The Timeline.clipCount helper result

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
        """The Timeline.clipCount helper result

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
        """The Timeline.clipCount helper result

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
        """The Timeline.clipCount helper result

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
        """The Timeline.clipCount helper result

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
        """The Timeline.clipCount helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.clipCount helper result
        """
        ...

    def clip_count(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.clipCount helper result

        Returns:
            The Timeline.clipCount helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.clip_count(TimelineRequest(**to_kwargs(options))).value

    @overload
    def duration(self) -> Any:
        """The Timeline.duration helper result

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float]) -> Any:
        """The Timeline.duration helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.duration helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.duration helper result
        """
        ...

    @overload
    def duration(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.duration helper result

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
        """The Timeline.duration helper result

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
        """The Timeline.duration helper result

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
        """The Timeline.duration helper result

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
        """The Timeline.duration helper result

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
        """The Timeline.duration helper result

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
        """The Timeline.duration helper result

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
        """The Timeline.duration helper result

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
        """The Timeline.duration helper result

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
        """The Timeline.duration helper result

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
        """The Timeline.duration helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.duration helper result
        """
        ...

    def duration(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.duration helper result

        Returns:
            The Timeline.duration helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.duration(TimelineRequest(**to_kwargs(options))).value

    @overload
    def flush(self) -> Any:
        """The Timeline.flush helper result

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float]) -> Any:
        """The Timeline.flush helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.flush helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.flush helper result
        """
        ...

    @overload
    def flush(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.flush helper result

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
        """The Timeline.flush helper result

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
        """The Timeline.flush helper result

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
        """The Timeline.flush helper result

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
        """The Timeline.flush helper result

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
        """The Timeline.flush helper result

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
        """The Timeline.flush helper result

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
        """The Timeline.flush helper result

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
        """The Timeline.flush helper result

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
        """The Timeline.flush helper result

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
        """The Timeline.flush helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.flush helper result
        """
        ...

    def flush(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.flush helper result

        Returns:
            The Timeline.flush helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.flush(TimelineRequest(**to_kwargs(options))).value

    @overload
    def group(self) -> Any:
        """The Timeline.group helper result

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float]) -> Any:
        """The Timeline.group helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.group helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.group helper result
        """
        ...

    @overload
    def group(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.group helper result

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
        """The Timeline.group helper result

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
        """The Timeline.group helper result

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
        """The Timeline.group helper result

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
        """The Timeline.group helper result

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
        """The Timeline.group helper result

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
        """The Timeline.group helper result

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
        """The Timeline.group helper result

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
        """The Timeline.group helper result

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
        """The Timeline.group helper result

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
        """The Timeline.group helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.group helper result
        """
        ...

    def group(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.group helper result

        Returns:
            The Timeline.group helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.group(TimelineRequest(**to_kwargs(options))).value

    @overload
    def merge(self) -> Any:
        """The Timeline.merge helper result

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float]) -> Any:
        """The Timeline.merge helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.merge helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.merge helper result
        """
        ...

    @overload
    def merge(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.merge helper result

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
        """The Timeline.merge helper result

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
        """The Timeline.merge helper result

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
        """The Timeline.merge helper result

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
        """The Timeline.merge helper result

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
        """The Timeline.merge helper result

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
        """The Timeline.merge helper result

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
        """The Timeline.merge helper result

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
        """The Timeline.merge helper result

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
        """The Timeline.merge helper result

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
        """The Timeline.merge helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.merge helper result
        """
        ...

    def merge(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.merge helper result

        Returns:
            The Timeline.merge helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.merge(TimelineRequest(**to_kwargs(options))).value

    @overload
    def new(self) -> Any:
        """The Timeline.new helper result

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float]) -> Any:
        """The Timeline.new helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.new helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.new helper result
        """
        ...

    @overload
    def new(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.new helper result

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
        """The Timeline.new helper result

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
        """The Timeline.new helper result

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
        """The Timeline.new helper result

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
        """The Timeline.new helper result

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
        """The Timeline.new helper result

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
        """The Timeline.new helper result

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
        """The Timeline.new helper result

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
        """The Timeline.new helper result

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
        """The Timeline.new helper result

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
        """The Timeline.new helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.new helper result
        """
        ...

    def new(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.new helper result

        Returns:
            The Timeline.new helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.new(TimelineRequest(**to_kwargs(options))).value

    @overload
    def repeat(self) -> Any:
        """The Timeline.repeat helper result

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float]) -> Any:
        """The Timeline.repeat helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.repeat helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    @overload
    def repeat(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.repeat helper result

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
        """The Timeline.repeat helper result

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
        """The Timeline.repeat helper result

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
        """The Timeline.repeat helper result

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
        """The Timeline.repeat helper result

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
        """The Timeline.repeat helper result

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
        """The Timeline.repeat helper result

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
        """The Timeline.repeat helper result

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
        """The Timeline.repeat helper result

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
        """The Timeline.repeat helper result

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
        """The Timeline.repeat helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.repeat helper result
        """
        ...

    def repeat(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.repeat helper result

        Returns:
            The Timeline.repeat helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.repeat(TimelineRequest(**to_kwargs(options))).value

    @overload
    def reverse(self) -> Any:
        """The Timeline.reverse helper result

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float]) -> Any:
        """The Timeline.reverse helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.reverse helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    @overload
    def reverse(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.reverse helper result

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
        """The Timeline.reverse helper result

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
        """The Timeline.reverse helper result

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
        """The Timeline.reverse helper result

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
        """The Timeline.reverse helper result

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
        """The Timeline.reverse helper result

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
        """The Timeline.reverse helper result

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
        """The Timeline.reverse helper result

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
        """The Timeline.reverse helper result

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
        """The Timeline.reverse helper result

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
        """The Timeline.reverse helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.reverse helper result
        """
        ...

    def reverse(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.reverse helper result

        Returns:
            The Timeline.reverse helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.reverse(TimelineRequest(**to_kwargs(options))).value

    @overload
    def scale(self) -> Any:
        """The Timeline.scale helper result

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float]) -> Any:
        """The Timeline.scale helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.scale helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.scale helper result
        """
        ...

    @overload
    def scale(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.scale helper result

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
        """The Timeline.scale helper result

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
        """The Timeline.scale helper result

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
        """The Timeline.scale helper result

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
        """The Timeline.scale helper result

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
        """The Timeline.scale helper result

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
        """The Timeline.scale helper result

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
        """The Timeline.scale helper result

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
        """The Timeline.scale helper result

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
        """The Timeline.scale helper result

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
        """The Timeline.scale helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.scale helper result
        """
        ...

    def scale(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.scale helper result

        Returns:
            The Timeline.scale helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.scale(TimelineRequest(**to_kwargs(options))).value

    @overload
    def shift(self) -> Any:
        """The Timeline.shift helper result

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float]) -> Any:
        """The Timeline.shift helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.shift helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.shift helper result
        """
        ...

    @overload
    def shift(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.shift helper result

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
        """The Timeline.shift helper result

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
        """The Timeline.shift helper result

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
        """The Timeline.shift helper result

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
        """The Timeline.shift helper result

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
        """The Timeline.shift helper result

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
        """The Timeline.shift helper result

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
        """The Timeline.shift helper result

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
        """The Timeline.shift helper result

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
        """The Timeline.shift helper result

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
        """The Timeline.shift helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.shift helper result
        """
        ...

    def shift(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.shift helper result

        Returns:
            The Timeline.shift helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.shift(TimelineRequest(**to_kwargs(options))).value

    @overload
    def slice(self) -> Any:
        """The Timeline.slice helper result

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float]) -> Any:
        """The Timeline.slice helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.slice helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.slice helper result
        """
        ...

    @overload
    def slice(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.slice helper result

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
        """The Timeline.slice helper result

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
        """The Timeline.slice helper result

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
        """The Timeline.slice helper result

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
        """The Timeline.slice helper result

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
        """The Timeline.slice helper result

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
        """The Timeline.slice helper result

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
        """The Timeline.slice helper result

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
        """The Timeline.slice helper result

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
        """The Timeline.slice helper result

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
        """The Timeline.slice helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.slice helper result
        """
        ...

    def slice(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.slice helper result

        Returns:
            The Timeline.slice helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.slice(TimelineRequest(**to_kwargs(options))).value

    @overload
    def stagger(self) -> Any:
        """The Timeline.stagger helper result

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float]) -> Any:
        """The Timeline.stagger helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.stagger helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    @overload
    def stagger(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.stagger helper result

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
        """The Timeline.stagger helper result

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
        """The Timeline.stagger helper result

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
        """The Timeline.stagger helper result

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
        """The Timeline.stagger helper result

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
        """The Timeline.stagger helper result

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
        """The Timeline.stagger helper result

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
        """The Timeline.stagger helper result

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
        """The Timeline.stagger helper result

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
        """The Timeline.stagger helper result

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
        """The Timeline.stagger helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.stagger helper result
        """
        ...

    def stagger(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.stagger helper result

        Returns:
            The Timeline.stagger helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.stagger(TimelineRequest(**to_kwargs(options))).value

    @overload
    def time_range(self) -> Any:
        """The Timeline.timeRange helper result

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float]) -> Any:
        """The Timeline.timeRange helper result

        Args:
            anchor: The scaling anchor time.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float], channel: Optional[Any]) -> Any:
        """The Timeline.timeRange helper result

        Args:
            anchor: The scaling anchor time.
            channel: A channel to add as a clip.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    @overload
    def time_range(self, anchor: Optional[float], channel: Optional[Any], child: Optional[Any]) -> Any:
        """The Timeline.timeRange helper result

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
        """The Timeline.timeRange helper result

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
        """The Timeline.timeRange helper result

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
        """The Timeline.timeRange helper result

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
        """The Timeline.timeRange helper result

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
        """The Timeline.timeRange helper result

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
        """The Timeline.timeRange helper result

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
        """The Timeline.timeRange helper result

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
        """The Timeline.timeRange helper result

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
        """The Timeline.timeRange helper result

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
        """The Timeline.timeRange helper result

        Args:
            options: A timeline helper's typed input.

        Returns:
            The Timeline.timeRange helper result
        """
        ...

    def time_range(self, *args: object, **kwargs: object) -> Any:
        """The Timeline.timeRange helper result

        Returns:
            The Timeline.timeRange helper result
        """
        options = args[0] if args and isinstance(args[0], TimelineOptions) else TimelineOptions(*args, **kwargs)
        return self._api.time_range(TimelineRequest(**to_kwargs(options))).value
