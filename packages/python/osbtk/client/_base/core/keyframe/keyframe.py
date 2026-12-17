from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.keyframe.keyframe_api import KeyframeAPI
from osbtk.models.keyframe.channel2d import Channel2d
from osbtk.models.keyframe.channel_axis import ChannelAxis
from osbtk.models.easing.easing_value import EasingValue
from osbtk.models.keyframe.flatten_mode import FlattenMode
from osbtk.models.api.core.helper_request import HelperRequest
from osbtk.models.api.keyframe.keyframe_align_keyframes_request import KeyframeAlignKeyframesRequest
from osbtk.models.api.keyframe.keyframe_ease_keyframes_request import KeyframeEaseKeyframesRequest
from osbtk.models.api.keyframe.keyframe_flatten_request import KeyframeFlattenRequest
from osbtk.models.api.keyframe.keyframe_loop_keyframes_request import KeyframeLoopKeyframesRequest
from osbtk.models.api.keyframe.keyframe_merge_keyframes_request import KeyframeMergeKeyframesRequest
from osbtk.models.api.keyframe.keyframe_mirror_request import KeyframeMirrorRequest
from osbtk.models.api.keyframe.keyframe_offset_keyframes_request import KeyframeOffsetKeyframesRequest
from osbtk.models.api.keyframe.keyframe_pulse_request import KeyframePulseRequest
from osbtk.models.api.keyframe.keyframe_randomize_request import KeyframeRandomizeRequest
from osbtk.models.api.keyframe.keyframe_repeat_keyframes_request import KeyframeRepeatKeyframesRequest
from osbtk.models.api.keyframe.keyframe_resample_keyframes_request import KeyframeResampleKeyframesRequest
from osbtk.models.api.keyframe.keyframe_reverse_keyframes_request import KeyframeReverseKeyframesRequest
from osbtk.models.api.keyframe.keyframe_scale_keyframes_request import KeyframeScaleKeyframesRequest
from osbtk.models.api.keyframe.keyframe_scatter_request import KeyframeScatterRequest
from osbtk.models.api.keyframe.keyframe_simplify_keyframes_request import KeyframeSimplifyKeyframesRequest
from osbtk.models.api.keyframe.keyframe_smooth_keyframes_request import KeyframeSmoothKeyframesRequest
from osbtk.models.api.keyframe.keyframe_stagger_request import KeyframeStaggerRequest
from osbtk.models.keyframe.keyframe_transform_value import KeyframeTransformValue
from osbtk.models.command.storyboard_command import StoryboardCommand
from osbtk.models.command.storyboard_command_kind import StoryboardCommandKind
from osbtk.models.core.vector3 import Vector3
from osbtk.models.core.vector4 import Vector4
from osbtk.client.options import HelperOptions, KeyframeAlignKeyframesOptions, KeyframeEaseKeyframesOptions, KeyframeFlattenOptions, KeyframeLoopKeyframesOptions, KeyframeMergeKeyframesOptions, KeyframeMirrorOptions, KeyframeOffsetKeyframesOptions, KeyframePulseOptions, KeyframeRandomizeOptions, KeyframeRepeatKeyframesOptions, KeyframeResampleKeyframesOptions, KeyframeReverseKeyframesOptions, KeyframeScaleKeyframesOptions, KeyframeScatterOptions, KeyframeSimplifyKeyframesOptions, KeyframeSmoothKeyframesOptions, KeyframeStaggerOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Keyframe(ABC):
    """The stateless osb_client `Keyframe` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Keyframe` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> KeyframeAPI:
        """Returns the generated `Keyframe` API bound to the stateless native bridge."""
        return KeyframeAPI(cls._configuration())

    @overload
    @classmethod
    def align_keyframes(cls) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Returns:
            The aligned keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def align_keyframes(cls, beat: Optional[float]) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            beat: The alignment beat duration.

        Returns:
            The aligned keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def align_keyframes(cls, beat: Optional[float], channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            beat: The alignment beat duration.
            channel: The keyframe channel to transform.

        Returns:
            The aligned keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def align_keyframes(cls, beat: Optional[float], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            beat: The alignment beat duration.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The aligned keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def align_keyframes(cls, beat: Optional[float], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            beat: The alignment beat duration.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.

        Returns:
            The aligned keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def align_keyframes(cls, beat: Optional[float], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], offset: Optional[float]) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            beat: The alignment beat duration.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.
            offset: The alignment offset.

        Returns:
            The aligned keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def align_keyframes(cls, beat: Optional[float], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], offset: Optional[float], subdivision: Optional[int]) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            beat: The alignment beat duration.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.
            offset: The alignment offset.
            subdivision: The alignment subdivision.

        Returns:
            The aligned keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def align_keyframes(cls, options: KeyframeAlignKeyframesOptions) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            options: Snap keyframe times to a beat grid with optional offset and subdivision.

        Returns:
            The aligned keyframe channel or command list
        """
        ...

    @classmethod
    def align_keyframes(cls, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Returns:
            The aligned keyframe channel or command list
        """
        options = args[0] if args and isinstance(args[0], KeyframeAlignKeyframesOptions) else KeyframeAlignKeyframesOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).align_keyframes(KeyframeAlignKeyframesRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def call(cls, name: str) -> Any:
        """Dispatch a raw keyframe helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
        """
        ...

    @overload
    @classmethod
    def call(cls, name: str, input: Optional[Any]) -> Any:
        """Dispatch a raw keyframe helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
        """
        ...

    @overload
    @classmethod
    def call(cls, options: HelperOptions) -> Any:
        """Dispatch a raw keyframe helper by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
        """
        ...

    @classmethod
    def call(cls, *args: object, **kwargs: object) -> Any:
        """Dispatch a raw keyframe helper by name.

        Returns:
            The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).call(HelperRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def ease_keyframes(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing]) -> KeyframeTransformValue:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            easing: The easing function.

        Returns:
            The re-eased keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def ease_keyframes(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            easing: The easing function.
            channel: The keyframe channel to transform.

        Returns:
            The re-eased keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def ease_keyframes(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            easing: The easing function.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The re-eased keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def ease_keyframes(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            easing: The easing function.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.

        Returns:
            The re-eased keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def ease_keyframes(cls, easing: Union[OsbEasing, CubicBezierEasing, Easing], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], samples: Optional[int]) -> KeyframeTransformValue:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            easing: The easing function.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.
            samples: The sample count.

        Returns:
            The re-eased keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def ease_keyframes(cls, options: KeyframeEaseKeyframesOptions) -> KeyframeTransformValue:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            options: Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Returns:
            The re-eased keyframe channel or command list
        """
        ...

    @classmethod
    def ease_keyframes(cls, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Returns:
            The re-eased keyframe channel or command list
        """
        options = args[0] if args and isinstance(args[0], KeyframeEaseKeyframesOptions) else KeyframeEaseKeyframesOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).ease_keyframes(KeyframeEaseKeyframesRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def flatten(cls) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Returns:
            The flattened keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def flatten(cls, axis: Optional[ChannelAxis]) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            axis: The channel axis.

        Returns:
            The flattened keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def flatten(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.

        Returns:
            The flattened keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def flatten(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The flattened keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def flatten(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.

        Returns:
            The flattened keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def flatten(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], mode: Optional[FlattenMode]) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.
            mode: The flatten mode.

        Returns:
            The flattened keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def flatten(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], mode: Optional[FlattenMode], value: Optional[float]) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.
            mode: The flatten mode.
            value: The constant value when `mode` is `value`.

        Returns:
            The flattened keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def flatten(cls, options: KeyframeFlattenOptions) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            options: Collapse a keyframe channel to a constant value using the chosen mode.

        Returns:
            The flattened keyframe channel or command list
        """
        ...

    @classmethod
    def flatten(cls, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Returns:
            The flattened keyframe channel or command list
        """
        options = args[0] if args and isinstance(args[0], KeyframeFlattenOptions) else KeyframeFlattenOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).flatten(KeyframeFlattenRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def loop_keyframes(cls) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Returns:
            The looped keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def loop_keyframes(cls, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            channel: The keyframe channel to transform.

        Returns:
            The looped keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def loop_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The looped keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def loop_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.

        Returns:
            The looped keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def loop_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.

        Returns:
            The looped keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def loop_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.
            kind: The command kind for command-based transforms.

        Returns:
            The looped keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def loop_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float], kind: Optional[StoryboardCommandKind], pingPong: Optional[bool]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.
            kind: The command kind for command-based transforms.
            pingPong: Whether repeats ping-pong.

        Returns:
            The looped keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def loop_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float], kind: Optional[StoryboardCommandKind], pingPong: Optional[bool], start: Optional[float]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.
            kind: The command kind for command-based transforms.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The looped keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def loop_keyframes(cls, options: KeyframeLoopKeyframesOptions) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            options: Repeat a keyframe channel several times, optionally ping-ponging copies.

        Returns:
            The looped keyframe channel or command list
        """
        ...

    @classmethod
    def loop_keyframes(cls, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Returns:
            The looped keyframe channel or command list
        """
        options = args[0] if args and isinstance(args[0], KeyframeLoopKeyframesOptions) else KeyframeLoopKeyframesOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).loop_keyframes(KeyframeLoopKeyframesRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def merge_keyframes(cls, other: Channel2d) -> KeyframeTransformValue:
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            other: The second keyframe channel.

        Returns:
            The merged keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def merge_keyframes(cls, other: Channel2d, amount: Optional[float]) -> KeyframeTransformValue:
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            other: The second keyframe channel.
            amount: The merge amount.

        Returns:
            The merged keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def merge_keyframes(cls, other: Channel2d, amount: Optional[float], channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            other: The second keyframe channel.
            amount: The merge amount.
            channel: The keyframe channel to transform.

        Returns:
            The merged keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def merge_keyframes(cls, other: Channel2d, amount: Optional[float], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            other: The second keyframe channel.
            amount: The merge amount.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The merged keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def merge_keyframes(cls, other: Channel2d, amount: Optional[float], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            other: The second keyframe channel.
            amount: The merge amount.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.

        Returns:
            The merged keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def merge_keyframes(cls, options: KeyframeMergeKeyframesOptions) -> KeyframeTransformValue:
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            options: Blend a second keyframe channel into the first by the requested amount.

        Returns:
            The merged keyframe channel or command list
        """
        ...

    @classmethod
    def merge_keyframes(cls, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Blend a second keyframe channel into the first by the requested amount.

        Returns:
            The merged keyframe channel or command list
        """
        options = args[0] if args and isinstance(args[0], KeyframeMergeKeyframesOptions) else KeyframeMergeKeyframesOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).merge_keyframes(KeyframeMergeKeyframesRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def mirror(cls) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Returns:
            The mirrored keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def mirror(cls, axis: Optional[ChannelAxis]) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Args:
            axis: The channel axis.

        Returns:
            The mirrored keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def mirror(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.

        Returns:
            The mirrored keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def mirror(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The mirrored keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def mirror(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.

        Returns:
            The mirrored keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def mirror(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], pivot: Optional[float]) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.
            pivot: The mirror pivot value.

        Returns:
            The mirrored keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def mirror(cls, options: KeyframeMirrorOptions) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Args:
            options: Reflect keyframe values about a pivot value.

        Returns:
            The mirrored keyframe channel or command list
        """
        ...

    @classmethod
    def mirror(cls, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Reflect keyframe values about a pivot value.

        Returns:
            The mirrored keyframe channel or command list
        """
        options = args[0] if args and isinstance(args[0], KeyframeMirrorOptions) else KeyframeMirrorOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).mirror(KeyframeMirrorRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def offset_keyframes(cls) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Returns:
            The offset keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def offset_keyframes(cls, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            channel: The keyframe channel to transform.

        Returns:
            The offset keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def offset_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The offset keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def offset_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], delta: Optional[float]) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            delta: The offset delta.

        Returns:
            The offset keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def offset_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], delta: Optional[float], deltaChannel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetting.

        Returns:
            The offset keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def offset_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], delta: Optional[float], deltaChannel: Optional[Channel2d], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetting.
            kind: The command kind for command-based transforms.

        Returns:
            The offset keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def offset_keyframes(cls, options: KeyframeOffsetKeyframesOptions) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            options: Offset keyframe values by a scalar delta or a delta channel.

        Returns:
            The offset keyframe channel or command list
        """
        ...

    @classmethod
    def offset_keyframes(cls, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Offset keyframe values by a scalar delta or a delta channel.

        Returns:
            The offset keyframe channel or command list
        """
        options = args[0] if args and isinstance(args[0], KeyframeOffsetKeyframesOptions) else KeyframeOffsetKeyframesOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).offset_keyframes(KeyframeOffsetKeyframesRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def pulse(cls) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Returns:
            The generated pulse channel
        """
        ...

    @overload
    @classmethod
    def pulse(cls, amplitude: Optional[float]) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amplitude: The pulse amplitude.

        Returns:
            The generated pulse channel
        """
        ...

    @overload
    @classmethod
    def pulse(cls, amplitude: Optional[float], base: Optional[float]) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amplitude: The pulse amplitude.
            base: The pulse base value.

        Returns:
            The generated pulse channel
        """
        ...

    @overload
    @classmethod
    def pulse(cls, amplitude: Optional[float], base: Optional[float], duration: Optional[float]) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amplitude: The pulse amplitude.
            base: The pulse base value.
            duration: The pulse duration.

        Returns:
            The generated pulse channel
        """
        ...

    @overload
    @classmethod
    def pulse(cls, amplitude: Optional[float], base: Optional[float], duration: Optional[float], frequency: Optional[float]) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amplitude: The pulse amplitude.
            base: The pulse base value.
            duration: The pulse duration.
            frequency: The pulse frequency.

        Returns:
            The generated pulse channel
        """
        ...

    @overload
    @classmethod
    def pulse(cls, amplitude: Optional[float], base: Optional[float], duration: Optional[float], frequency: Optional[float], phase: Optional[float]) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amplitude: The pulse amplitude.
            base: The pulse base value.
            duration: The pulse duration.
            frequency: The pulse frequency.
            phase: The pulse phase.

        Returns:
            The generated pulse channel
        """
        ...

    @overload
    @classmethod
    def pulse(cls, amplitude: Optional[float], base: Optional[float], duration: Optional[float], frequency: Optional[float], phase: Optional[float], step: Optional[float]) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amplitude: The pulse amplitude.
            base: The pulse base value.
            duration: The pulse duration.
            frequency: The pulse frequency.
            phase: The pulse phase.
            step: The sample step.

        Returns:
            The generated pulse channel
        """
        ...

    @overload
    @classmethod
    def pulse(cls, options: KeyframePulseOptions) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            options: Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Returns:
            The generated pulse channel
        """
        ...

    @classmethod
    def pulse(cls, *args: object, **kwargs: object) -> Channel2d:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Returns:
            The generated pulse channel
        """
        options = args[0] if args and isinstance(args[0], KeyframePulseOptions) else KeyframePulseOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).pulse(KeyframePulseRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def randomize(cls) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Returns:
            The randomized keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def randomize(cls, axis: Optional[ChannelAxis]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.

        Returns:
            The randomized keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def randomize(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.

        Returns:
            The randomized keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def randomize(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The randomized keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def randomize(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.

        Returns:
            The randomized keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def randomize(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], max: Optional[float]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.
            max: The randomization maximum.

        Returns:
            The randomized keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def randomize(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.
            max: The randomization maximum.
            min: The randomization minimum.

        Returns:
            The randomized keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def randomize(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], seed: Optional[int]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.
            max: The randomization maximum.
            min: The randomization minimum.
            seed: The deterministic randomization seed.

        Returns:
            The randomized keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def randomize(cls, axis: Optional[ChannelAxis], channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], max: Optional[float], min: Optional[float], seed: Optional[int], step: Optional[float]) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            axis: The channel axis.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.
            max: The randomization maximum.
            min: The randomization minimum.
            seed: The deterministic randomization seed.
            step: The sample step.

        Returns:
            The randomized keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def randomize(cls, options: KeyframeRandomizeOptions) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            options: Add seeded jitter to keyframe values within the requested range and step.

        Returns:
            The randomized keyframe channel or command list
        """
        ...

    @classmethod
    def randomize(cls, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Add seeded jitter to keyframe values within the requested range and step.

        Returns:
            The randomized keyframe channel or command list
        """
        options = args[0] if args and isinstance(args[0], KeyframeRandomizeOptions) else KeyframeRandomizeOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).randomize(KeyframeRandomizeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def repeat_keyframes(cls) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Returns:
            The repeated keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def repeat_keyframes(cls, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            channel: The keyframe channel to transform.

        Returns:
            The repeated keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def repeat_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The repeated keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def repeat_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.

        Returns:
            The repeated keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def repeat_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.

        Returns:
            The repeated keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def repeat_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.
            kind: The command kind for command-based transforms.

        Returns:
            The repeated keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def repeat_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float], kind: Optional[StoryboardCommandKind], pingPong: Optional[bool]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.
            kind: The command kind for command-based transforms.
            pingPong: Whether repeats ping-pong.

        Returns:
            The repeated keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def repeat_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], end: Optional[float], kind: Optional[StoryboardCommandKind], pingPong: Optional[bool], start: Optional[float]) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            count: The repeat count.
            end: The range end time.
            kind: The command kind for command-based transforms.
            pingPong: Whether repeats ping-pong.
            start: The range start time.

        Returns:
            The repeated keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def repeat_keyframes(cls, options: KeyframeRepeatKeyframesOptions) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Args:
            options: Repeat a keyframe channel several times across a time span.

        Returns:
            The repeated keyframe channel or command list
        """
        ...

    @classmethod
    def repeat_keyframes(cls, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Repeat a keyframe channel several times across a time span.

        Returns:
            The repeated keyframe channel or command list
        """
        options = args[0] if args and isinstance(args[0], KeyframeRepeatKeyframesOptions) else KeyframeRepeatKeyframesOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).repeat_keyframes(KeyframeRepeatKeyframesRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def resample_keyframes(cls) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Returns:
            The resampled keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def resample_keyframes(cls, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            channel: The keyframe channel to transform.

        Returns:
            The resampled keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def resample_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The resampled keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def resample_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            count: The sample count.

        Returns:
            The resampled keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def resample_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            count: The sample count.
            kind: The command kind for command-based transforms.

        Returns:
            The resampled keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def resample_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], count: Optional[int], kind: Optional[StoryboardCommandKind], step: Optional[float]) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            count: The sample count.
            kind: The command kind for command-based transforms.
            step: The sample step.

        Returns:
            The resampled keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def resample_keyframes(cls, options: KeyframeResampleKeyframesOptions) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            options: Resample a keyframe channel to a fixed time step or sample count.

        Returns:
            The resampled keyframe channel or command list
        """
        ...

    @classmethod
    def resample_keyframes(cls, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Resample a keyframe channel to a fixed time step or sample count.

        Returns:
            The resampled keyframe channel or command list
        """
        options = args[0] if args and isinstance(args[0], KeyframeResampleKeyframesOptions) else KeyframeResampleKeyframesOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).resample_keyframes(KeyframeResampleKeyframesRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def reverse_keyframes(cls) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Returns:
            The reversed keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def reverse_keyframes(cls, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            channel: The keyframe channel to transform.

        Returns:
            The reversed keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def reverse_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The reversed keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def reverse_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], end: Optional[float]) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            end: The range end time.

        Returns:
            The reversed keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def reverse_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], end: Optional[float], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            end: The range end time.
            kind: The command kind for command-based transforms.

        Returns:
            The reversed keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def reverse_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], end: Optional[float], kind: Optional[StoryboardCommandKind], start: Optional[float]) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            end: The range end time.
            kind: The command kind for command-based transforms.
            start: The range start time.

        Returns:
            The reversed keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def reverse_keyframes(cls, options: KeyframeReverseKeyframesOptions) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            options: Reverse keyframe timing within a time range while preserving values.

        Returns:
            The reversed keyframe channel or command list
        """
        ...

    @classmethod
    def reverse_keyframes(cls, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Reverse keyframe timing within a time range while preserving values.

        Returns:
            The reversed keyframe channel or command list
        """
        options = args[0] if args and isinstance(args[0], KeyframeReverseKeyframesOptions) else KeyframeReverseKeyframesOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).reverse_keyframes(KeyframeReverseKeyframesRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def scale_keyframes(cls, factor: float) -> KeyframeTransformValue:
        """Multiply keyframe values by a scaling factor.

        Args:
            factor: The scaling factor.

        Returns:
            The scaled keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def scale_keyframes(cls, factor: float, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Multiply keyframe values by a scaling factor.

        Args:
            factor: The scaling factor.
            channel: The keyframe channel to transform.

        Returns:
            The scaled keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def scale_keyframes(cls, factor: float, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Multiply keyframe values by a scaling factor.

        Args:
            factor: The scaling factor.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The scaled keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def scale_keyframes(cls, factor: float, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Multiply keyframe values by a scaling factor.

        Args:
            factor: The scaling factor.
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.

        Returns:
            The scaled keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def scale_keyframes(cls, options: KeyframeScaleKeyframesOptions) -> KeyframeTransformValue:
        """Multiply keyframe values by a scaling factor.

        Args:
            options: Multiply keyframe values by a scaling factor.

        Returns:
            The scaled keyframe channel or command list
        """
        ...

    @classmethod
    def scale_keyframes(cls, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Multiply keyframe values by a scaling factor.

        Returns:
            The scaled keyframe channel or command list
        """
        options = args[0] if args and isinstance(args[0], KeyframeScaleKeyframesOptions) else KeyframeScaleKeyframesOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).scale_keyframes(KeyframeScaleKeyframesRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def scatter(cls) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Returns:
            The seeded scattered 3D points
        """
        ...

    @overload
    @classmethod
    def scatter(cls, count: Optional[int]) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            count: The point count.

        Returns:
            The seeded scattered 3D points
        """
        ...

    @overload
    @classmethod
    def scatter(cls, count: Optional[int], max: Optional[Vector4]) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            count: The point count.
            max: The maximum corner.

        Returns:
            The seeded scattered 3D points
        """
        ...

    @overload
    @classmethod
    def scatter(cls, count: Optional[int], max: Optional[Vector4], min: Optional[Vector4]) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            count: The point count.
            max: The maximum corner.
            min: The minimum corner.

        Returns:
            The seeded scattered 3D points
        """
        ...

    @overload
    @classmethod
    def scatter(cls, count: Optional[int], max: Optional[Vector4], min: Optional[Vector4], seed: Optional[int]) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            count: The point count.
            max: The maximum corner.
            min: The minimum corner.
            seed: The deterministic randomization seed.

        Returns:
            The seeded scattered 3D points
        """
        ...

    @overload
    @classmethod
    def scatter(cls, count: Optional[int], max: Optional[Vector4], min: Optional[Vector4], seed: Optional[int], spread: Optional[float]) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            count: The point count.
            max: The maximum corner.
            min: The minimum corner.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The seeded scattered 3D points
        """
        ...

    @overload
    @classmethod
    def scatter(cls, options: KeyframeScatterOptions) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            options: Generate seeded scattered 3D points around a center with a spread.

        Returns:
            The seeded scattered 3D points
        """
        ...

    @classmethod
    def scatter(cls, *args: object, **kwargs: object) -> List[Vector3]:
        """Generate seeded scattered 3D points around a center with a spread.

        Returns:
            The seeded scattered 3D points
        """
        options = args[0] if args and isinstance(args[0], KeyframeScatterOptions) else KeyframeScatterOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).scatter(KeyframeScatterRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def simplify_keyframes(cls) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Returns:
            The simplified keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def simplify_keyframes(cls, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            channel: The keyframe channel to transform.

        Returns:
            The simplified keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def simplify_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The simplified keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def simplify_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], decimals: Optional[int]) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            decimals: The decimal precision.

        Returns:
            The simplified keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def simplify_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], decimals: Optional[int], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            decimals: The decimal precision.
            kind: The command kind for command-based transforms.

        Returns:
            The simplified keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def simplify_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], decimals: Optional[int], kind: Optional[StoryboardCommandKind], tolerance: Optional[float]) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            decimals: The decimal precision.
            kind: The command kind for command-based transforms.
            tolerance: The simplification tolerance.

        Returns:
            The simplified keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def simplify_keyframes(cls, options: KeyframeSimplifyKeyframesOptions) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            options: Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Returns:
            The simplified keyframe channel or command list
        """
        ...

    @classmethod
    def simplify_keyframes(cls, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Returns:
            The simplified keyframe channel or command list
        """
        options = args[0] if args and isinstance(args[0], KeyframeSimplifyKeyframesOptions) else KeyframeSimplifyKeyframesOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).simplify_keyframes(KeyframeSimplifyKeyframesRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def smooth_keyframes(cls) -> KeyframeTransformValue:
        """Smooth keyframe values with a moving-average window.

        Returns:
            The smoothed keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def smooth_keyframes(cls, channel: Optional[Channel2d]) -> KeyframeTransformValue:
        """Smooth keyframe values with a moving-average window.

        Args:
            channel: The keyframe channel to transform.

        Returns:
            The smoothed keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def smooth_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]]) -> KeyframeTransformValue:
        """Smooth keyframe values with a moving-average window.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.

        Returns:
            The smoothed keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def smooth_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind]) -> KeyframeTransformValue:
        """Smooth keyframe values with a moving-average window.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.

        Returns:
            The smoothed keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def smooth_keyframes(cls, channel: Optional[Channel2d], commands: Optional[List[StoryboardCommand]], kind: Optional[StoryboardCommandKind], window: Optional[int]) -> KeyframeTransformValue:
        """Smooth keyframe values with a moving-average window.

        Args:
            channel: The keyframe channel to transform.
            commands: A command list to transform through its keyframe channel.
            kind: The command kind for command-based transforms.
            window: The smoothing window size.

        Returns:
            The smoothed keyframe channel or command list
        """
        ...

    @overload
    @classmethod
    def smooth_keyframes(cls, options: KeyframeSmoothKeyframesOptions) -> KeyframeTransformValue:
        """Smooth keyframe values with a moving-average window.

        Args:
            options: Smooth keyframe values with a moving-average window.

        Returns:
            The smoothed keyframe channel or command list
        """
        ...

    @classmethod
    def smooth_keyframes(cls, *args: object, **kwargs: object) -> KeyframeTransformValue:
        """Smooth keyframe values with a moving-average window.

        Returns:
            The smoothed keyframe channel or command list
        """
        options = args[0] if args and isinstance(args[0], KeyframeSmoothKeyframesOptions) else KeyframeSmoothKeyframesOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).smooth_keyframes(KeyframeSmoothKeyframesRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def stagger(cls, index: int, step: float) -> float:
        """Return the stagger offset for an element index and step.

        Args:
            index: The stagger index.
            step: The stagger step.

        Returns:
            The stagger offset in milliseconds
        """
        ...

    @overload
    @classmethod
    def stagger(cls, options: KeyframeStaggerOptions) -> float:
        """Return the stagger offset for an element index and step.

        Args:
            options: Return the stagger offset for an element index and step.

        Returns:
            The stagger offset in milliseconds
        """
        ...

    @classmethod
    def stagger(cls, *args: object, **kwargs: object) -> float:
        """Return the stagger offset for an element index and step.

        Returns:
            The stagger offset in milliseconds
        """
        options = args[0] if args and isinstance(args[0], KeyframeStaggerOptions) else KeyframeStaggerOptions(*args, **kwargs)
        return KeyframeAPI(cls._configuration()).stagger(KeyframeStaggerRequest(**to_kwargs(options))).value
