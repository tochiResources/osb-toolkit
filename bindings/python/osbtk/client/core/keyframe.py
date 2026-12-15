from __future__ import annotations

from ...api.keyframe_api import KeyframeAPI
from ...models.channel2d import Channel2d
from ...models.easing import Easing
from ...models.helper_request import HelperRequest
from ...models.keyframe_align_keyframes_request import KeyframeAlignKeyframesRequest
from ...models.keyframe_ease_keyframes_request import KeyframeEaseKeyframesRequest
from ...models.keyframe_flatten_request import KeyframeFlattenRequest
from ...models.keyframe_loop_keyframes_request import KeyframeLoopKeyframesRequest
from ...models.keyframe_merge_keyframes_request import KeyframeMergeKeyframesRequest
from ...models.keyframe_mirror_request import KeyframeMirrorRequest
from ...models.keyframe_offset_keyframes_request import KeyframeOffsetKeyframesRequest
from ...models.keyframe_pulse_request import KeyframePulseRequest
from ...models.keyframe_randomize_request import KeyframeRandomizeRequest
from ...models.keyframe_repeat_keyframes_request import KeyframeRepeatKeyframesRequest
from ...models.keyframe_resample_keyframes_request import KeyframeResampleKeyframesRequest
from ...models.keyframe_reverse_keyframes_request import KeyframeReverseKeyframesRequest
from ...models.keyframe_scale_keyframes_request import KeyframeScaleKeyframesRequest
from ...models.keyframe_scatter_request import KeyframeScatterRequest
from ...models.keyframe_simplify_keyframes_request import KeyframeSimplifyKeyframesRequest
from ...models.keyframe_smooth_keyframes_request import KeyframeSmoothKeyframesRequest
from ...models.keyframe_stagger_request import KeyframeStaggerRequest
from ...models.keyframe_transform_value import KeyframeTransformValue
from ...models.storyboard_command import StoryboardCommand
from ...models.storyboard_command_kind import StoryboardCommandKind
from ...models.vector3 import Vector3
from ..options import HelperOptions, KeyframeAlignKeyframesOptions, KeyframeEaseKeyframesOptions, KeyframeFlattenOptions, KeyframeLoopKeyframesOptions, KeyframeMergeKeyframesOptions, KeyframeMirrorOptions, KeyframeOffsetKeyframesOptions, KeyframePulseOptions, KeyframeRandomizeOptions, KeyframeRepeatKeyframesOptions, KeyframeResampleKeyframesOptions, KeyframeReverseKeyframesOptions, KeyframeScaleKeyframesOptions, KeyframeScatterOptions, KeyframeSimplifyKeyframesOptions, KeyframeSmoothKeyframesOptions, KeyframeStaggerOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Keyframe:
    """The osb_client `Keyframe` client."""

    def __init__(self, api: KeyframeAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Keyframe` client."""
        return isinstance(value, Keyframe)

    @overload
    def align_keyframes(self) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, beat: Optional[float]) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            beat: The alignment beat duration.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, beat: Optional[float], channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            beat: The alignment beat duration.
            channel: The `channel` value.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, beat: Optional[float], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            beat: The alignment beat duration.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, beat: Optional[float], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            beat: The alignment beat duration.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, beat: Optional[float], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], offset: Optional[float]) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            beat: The alignment beat duration.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.
            offset: The alignment offset.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, beat: Optional[float], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], offset: Optional[float], subdivision: Optional[int]) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            beat: The alignment beat duration.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.
            offset: The alignment offset.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, options: KeyframeAlignKeyframesOptions) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            options: A `Keyframe.alignKeyframes` request.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    def align_keyframes(self, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeAlignKeyframesOptions) else KeyframeAlignKeyframesOptions(*args, **kwargs)
        return self._api.align_keyframes(KeyframeAlignKeyframesRequest(**to_kwargs(options))).value

    @overload
    def call(self, name: str) -> Any:
        """Dispatch a raw keyframe helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The keyframe helper result
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """Dispatch a raw keyframe helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The keyframe helper result
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """Dispatch a raw keyframe helper by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The keyframe helper result
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """Dispatch a raw keyframe helper by name.

        Returns:
            The keyframe helper result
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def ease_keyframes(self, easing: Easing) -> KeyframeTransformValue:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            easing: The easing function.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, easing: Easing, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            easing: The easing function.
            channel: The `channel` value.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, easing: Easing, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            easing: The easing function.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, easing: Easing, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            easing: The easing function.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, easing: Easing, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], samples: Optional[int]) -> KeyframeTransformValue:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            easing: The easing function.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.
            samples: The sample count.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, options: KeyframeEaseKeyframesOptions) -> KeyframeTransformValue:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            options: A `Keyframe.easeKeyframes` request.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    def ease_keyframes(self, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeEaseKeyframesOptions) else KeyframeEaseKeyframesOptions(*args, **kwargs)
        return self._api.ease_keyframes(KeyframeEaseKeyframesRequest(**to_kwargs(options))).value

    @overload
    def flatten(self) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, axis: Optional[str]) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            axis: The channel axis.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, axis: Optional[str], channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            axis: The channel axis.
            channel: The `channel` value.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, axis: Optional[str], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            axis: The channel axis.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, axis: Optional[str], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            axis: The channel axis.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, axis: Optional[str], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], mode: Optional[str]) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            axis: The channel axis.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.
            mode: The flatten mode.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, axis: Optional[str], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], mode: Optional[str], value: Optional[float]) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            axis: The channel axis.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.
            mode: The flatten mode.
            value: The constant value when `mode` is `value`.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, options: KeyframeFlattenOptions) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            options: A `Keyframe.flatten` request.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    def flatten(self, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Returns:
            The Keyframe.flatten helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeFlattenOptions) else KeyframeFlattenOptions(*args, **kwargs)
        return self._api.flatten(KeyframeFlattenRequest(**to_kwargs(options))).value

    @overload
    def loop_keyframes(self) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            channel: The `channel` value.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.
            kind: The `kind` value.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float], kind: Optional[StoryboardCommandKind], pingPong: Optional[bool]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.
            kind: The `kind` value.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float], kind: Optional[StoryboardCommandKind], pingPong: Optional[bool], start: Optional[float]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.
            kind: The `kind` value.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, options: KeyframeLoopKeyframesOptions) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            options: A `Keyframe.loopKeyframes` request.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    def loop_keyframes(self, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeLoopKeyframesOptions) else KeyframeLoopKeyframesOptions(*args, **kwargs)
        return self._api.loop_keyframes(KeyframeLoopKeyframesRequest(**to_kwargs(options))).value

    @overload
    def merge_keyframes(self, other: Channel2d) -> KeyframeTransformValue:
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            other: The second keyframe channel.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, other: Channel2d, amount: Optional[float]) -> KeyframeTransformValue:
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            other: The second keyframe channel.
            amount: The merge amount.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, other: Channel2d, amount: Optional[float], channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            other: The second keyframe channel.
            amount: The merge amount.
            channel: The `channel` value.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, other: Channel2d, amount: Optional[float], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            other: The second keyframe channel.
            amount: The merge amount.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, other: Channel2d, amount: Optional[float], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            other: The second keyframe channel.
            amount: The merge amount.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, options: KeyframeMergeKeyframesOptions) -> KeyframeTransformValue:
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            options: A `Keyframe.mergeKeyframes` request.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    def merge_keyframes(self, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Blend a second keyframe channel into the first by the requested amount.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeMergeKeyframesOptions) else KeyframeMergeKeyframesOptions(*args, **kwargs)
        return self._api.merge_keyframes(KeyframeMergeKeyframesRequest(**to_kwargs(options))).value

    @overload
    def mirror(self) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, axis: Optional[str]) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Args:
            axis: The channel axis.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, axis: Optional[str], channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Args:
            axis: The channel axis.
            channel: The `channel` value.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, axis: Optional[str], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Args:
            axis: The channel axis.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, axis: Optional[str], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Args:
            axis: The channel axis.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, axis: Optional[str], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], pivot: Optional[float]) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Args:
            axis: The channel axis.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, options: KeyframeMirrorOptions) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Args:
            options: A `Keyframe.mirror` request.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    def mirror(self, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Returns:
            The Keyframe.mirror helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeMirrorOptions) else KeyframeMirrorOptions(*args, **kwargs)
        return self._api.mirror(KeyframeMirrorRequest(**to_kwargs(options))).value

    @overload
    def offset_keyframes(self) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            channel: The `channel` value.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], delta: Optional[float]) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            delta: The offset delta.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], delta: Optional[float], deltaChannel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            delta: The offset delta.
            deltaChannel: The `deltaChannel` value.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], delta: Optional[float], deltaChannel: Optional[Channel2d], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            delta: The offset delta.
            deltaChannel: The `deltaChannel` value.
            kind: The `kind` value.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, options: KeyframeOffsetKeyframesOptions) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            options: A `Keyframe.offsetKeyframes` request.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    def offset_keyframes(self, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOffsetKeyframesOptions) else KeyframeOffsetKeyframesOptions(*args, **kwargs)
        return self._api.offset_keyframes(KeyframeOffsetKeyframesRequest(**to_kwargs(options))).value

    @overload
    def pulse(self) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amplitude: Optional[float]) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amplitude: Optional[float], base: Optional[float]) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amplitude: The pulse amplitude.
            base: The pulse base value.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amplitude: Optional[float], base: Optional[float], duration: Optional[float]) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amplitude: The pulse amplitude.
            base: The pulse base value.
            duration: The pulse duration.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amplitude: Optional[float], base: Optional[float], duration: Optional[float], frequency: Optional[float]) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amplitude: The pulse amplitude.
            base: The pulse base value.
            duration: The pulse duration.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amplitude: Optional[float], base: Optional[float], duration: Optional[float], frequency: Optional[float], phase: Optional[float]) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amplitude: The pulse amplitude.
            base: The pulse base value.
            duration: The pulse duration.
            frequency: The pulse frequency.
            phase: The pulse phase.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amplitude: Optional[float], base: Optional[float], duration: Optional[float], frequency: Optional[float], phase: Optional[float], step: Optional[float]) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amplitude: The pulse amplitude.
            base: The pulse base value.
            duration: The pulse duration.
            frequency: The pulse frequency.
            phase: The pulse phase.
            step: The sample step.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, options: KeyframePulseOptions) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            options: A `Keyframe.pulse` request.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    def pulse(self, *args: object, **kwargs: object) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Returns:
            The Keyframe.pulse helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframePulseOptions) else KeyframePulseOptions(*args, **kwargs)
        return self._api.pulse(KeyframePulseRequest(**to_kwargs(options))).value

    @overload
    def randomize(self) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, axis: Optional[str]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, axis: Optional[str], channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.
            channel: The `channel` value.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, axis: Optional[str], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, axis: Optional[str], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, axis: Optional[str], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.
            max: The randomization maximum.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, axis: Optional[str], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, axis: Optional[str], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], seed: Optional[int]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, axis: Optional[str], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], seed: Optional[int], step: Optional[float]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.
            max: The randomization maximum.
            min: The randomization minimum.
            seed: The deterministic randomization seed.
            step: The sample step.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, options: KeyframeRandomizeOptions) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            options: A `Keyframe.randomize` request.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    def randomize(self, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Returns:
            The Keyframe.randomize helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeRandomizeOptions) else KeyframeRandomizeOptions(*args, **kwargs)
        return self._api.randomize(KeyframeRandomizeRequest(**to_kwargs(options))).value

    @overload
    def repeat_keyframes(self) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            channel: The `channel` value.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.
            kind: The `kind` value.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float], kind: Optional[StoryboardCommandKind], pingPong: Optional[bool]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.
            kind: The `kind` value.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float], kind: Optional[StoryboardCommandKind], pingPong: Optional[bool], start: Optional[float]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.
            kind: The `kind` value.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, options: KeyframeRepeatKeyframesOptions) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            options: A `Keyframe.repeatKeyframes` request.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    def repeat_keyframes(self, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeRepeatKeyframesOptions) else KeyframeRepeatKeyframesOptions(*args, **kwargs)
        return self._api.repeat_keyframes(KeyframeRepeatKeyframesRequest(**to_kwargs(options))).value

    @overload
    def resample_keyframes(self) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            channel: The `channel` value.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            count: The sample count.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            count: The sample count.
            kind: The `kind` value.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], kind: Optional[StoryboardCommandKind], step: Optional[float]) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            count: The sample count.
            kind: The `kind` value.
            step: The sample step.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, options: KeyframeResampleKeyframesOptions) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            options: A `Keyframe.resampleKeyframes` request.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    def resample_keyframes(self, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeResampleKeyframesOptions) else KeyframeResampleKeyframesOptions(*args, **kwargs)
        return self._api.resample_keyframes(KeyframeResampleKeyframesRequest(**to_kwargs(options))).value

    @overload
    def reverse_keyframes(self) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            channel: The `channel` value.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], end: Optional[float]) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            end: The range end time.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], end: Optional[float], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            end: The range end time.
            kind: The `kind` value.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], end: Optional[float], kind: Optional[StoryboardCommandKind], start: Optional[float]) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            end: The range end time.
            kind: The `kind` value.
            start: The range start time.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, options: KeyframeReverseKeyframesOptions) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            options: A `Keyframe.reverseKeyframes` request.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    def reverse_keyframes(self, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeReverseKeyframesOptions) else KeyframeReverseKeyframesOptions(*args, **kwargs)
        return self._api.reverse_keyframes(KeyframeReverseKeyframesRequest(**to_kwargs(options))).value

    @overload
    def scale_keyframes(self, factor: float) -> KeyframeTransformValue:
        """Multiply keyframe values by a scaling factor.

        Args:
            factor: The scaling factor.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, factor: float, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Multiply keyframe values by a scaling factor.

        Args:
            factor: The scaling factor.
            channel: The `channel` value.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, factor: float, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Multiply keyframe values by a scaling factor.

        Args:
            factor: The scaling factor.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, factor: float, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Multiply keyframe values by a scaling factor.

        Args:
            factor: The scaling factor.
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, options: KeyframeScaleKeyframesOptions) -> KeyframeTransformValue:
        """Multiply keyframe values by a scaling factor.

        Args:
            options: A `Keyframe.scaleKeyframes` request.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    def scale_keyframes(self, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Multiply keyframe values by a scaling factor.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeScaleKeyframesOptions) else KeyframeScaleKeyframesOptions(*args, **kwargs)
        return self._api.scale_keyframes(KeyframeScaleKeyframesRequest(**to_kwargs(options))).value

    @overload
    def scatter(self) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, count: Optional[int]) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            count: The point count.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, count: Optional[int], max: Optional[List[float]]) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            count: The point count.
            max: The maximum corner.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, count: Optional[int], max: Optional[List[float]], min: Optional[List[float]]) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            count: The point count.
            max: The maximum corner.
            min: The minimum corner.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, count: Optional[int], max: Optional[List[float]], min: Optional[List[float]], seed: Optional[int]) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            count: The point count.
            max: The maximum corner.
            min: The minimum corner.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, count: Optional[int], max: Optional[List[float]], min: Optional[List[float]], seed: Optional[int], spread: Optional[float]) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            count: The point count.
            max: The maximum corner.
            min: The minimum corner.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, options: KeyframeScatterOptions) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            options: A `Keyframe.scatter` request.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    def scatter(self, *args: object, **kwargs: object) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Returns:
            The Keyframe.scatter helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeScatterOptions) else KeyframeScatterOptions(*args, **kwargs)
        return self._api.scatter(KeyframeScatterRequest(**to_kwargs(options))).value

    @overload
    def simplify_keyframes(self) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            channel: The `channel` value.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], decimals: Optional[int]) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            decimals: The decimal precision.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], decimals: Optional[int], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            decimals: The decimal precision.
            kind: The `kind` value.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], decimals: Optional[int], kind: Optional[StoryboardCommandKind], tolerance: Optional[float]) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            decimals: The decimal precision.
            kind: The `kind` value.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, options: KeyframeSimplifyKeyframesOptions) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            options: A `Keyframe.simplifyKeyframes` request.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    def simplify_keyframes(self, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeSimplifyKeyframesOptions) else KeyframeSimplifyKeyframesOptions(*args, **kwargs)
        return self._api.simplify_keyframes(KeyframeSimplifyKeyframesRequest(**to_kwargs(options))).value

    @overload
    def smooth_keyframes(self) -> KeyframeTransformValue:
        """Smooth keyframe values with a moving-average window.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Smooth keyframe values with a moving-average window.

        Args:
            channel: The `channel` value.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Smooth keyframe values with a moving-average window.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Smooth keyframe values with a moving-average window.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], window: Optional[int]) -> KeyframeTransformValue:
        """Smooth keyframe values with a moving-average window.

        Args:
            channel: The `channel` value.
            commands: A command list to transform through its keyframe channel.
            kind: The `kind` value.
            window: The smoothing window size.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, options: KeyframeSmoothKeyframesOptions) -> KeyframeTransformValue:
        """Smooth keyframe values with a moving-average window.

        Args:
            options: A `Keyframe.smoothKeyframes` request.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    def smooth_keyframes(self, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Smooth keyframe values with a moving-average window.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeSmoothKeyframesOptions) else KeyframeSmoothKeyframesOptions(*args, **kwargs)
        return self._api.smooth_keyframes(KeyframeSmoothKeyframesRequest(**to_kwargs(options))).value

    @overload
    def stagger(self, index: int, step: float) -> float:
        """Return the stagger offset for an element index and step.

        Args:
            index: The stagger index.
            step: The stagger step.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, options: KeyframeStaggerOptions) -> float:
        """Return the stagger offset for an element index and step.

        Args:
            options: A `Keyframe.stagger` request.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    def stagger(self, *args: object, **kwargs: object) -> float:
        """Return the stagger offset for an element index and step.

        Returns:
            The Keyframe.stagger helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeStaggerOptions) else KeyframeStaggerOptions(*args, **kwargs)
        return self._api.stagger(KeyframeStaggerRequest(**to_kwargs(options))).value
