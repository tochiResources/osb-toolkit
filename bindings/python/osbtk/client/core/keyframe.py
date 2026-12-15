from __future__ import annotations

from ...api.keyframe_api import KeyframeAPI
from ...models.easing import Easing
from ...models.helper_request import HelperRequest
from ...models.keyframe_request import KeyframeRequest
from ...models.storyboard_command import StoryboardCommand
from ...models.storyboard_command_kind import StoryboardCommandKind
from ..options import HelperOptions, KeyframeOptions, to_kwargs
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
    def align_keyframes(self) -> Any:
        """The Keyframe.alignKeyframes helper result

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, options: KeyframeOptions) -> Any:
        """The Keyframe.alignKeyframes helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    def align_keyframes(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.alignKeyframes helper result

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.align_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def call(self, name: str) -> Any:
        """The keyframe helper result

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The keyframe helper result
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """The keyframe helper result

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The keyframe helper result
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """The keyframe helper result

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The keyframe helper result
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """The keyframe helper result

        Returns:
            The keyframe helper result
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def ease_keyframes(self) -> Any:
        """The Keyframe.easeKeyframes helper result

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, options: KeyframeOptions) -> Any:
        """The Keyframe.easeKeyframes helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    def ease_keyframes(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.easeKeyframes helper result

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.ease_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def flatten(self) -> Any:
        """The Keyframe.flatten helper result

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.flatten helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, options: KeyframeOptions) -> Any:
        """The Keyframe.flatten helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    def flatten(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.flatten helper result

        Returns:
            The Keyframe.flatten helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.flatten(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def loop_keyframes(self) -> Any:
        """The Keyframe.loopKeyframes helper result

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, options: KeyframeOptions) -> Any:
        """The Keyframe.loopKeyframes helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    def loop_keyframes(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.loopKeyframes helper result

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.loop_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def merge_keyframes(self) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, options: KeyframeOptions) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    def merge_keyframes(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.mergeKeyframes helper result

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.merge_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def mirror(self) -> Any:
        """The Keyframe.mirror helper result

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.mirror helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, options: KeyframeOptions) -> Any:
        """The Keyframe.mirror helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    def mirror(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.mirror helper result

        Returns:
            The Keyframe.mirror helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.mirror(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def offset_keyframes(self) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, options: KeyframeOptions) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    def offset_keyframes(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.offsetKeyframes helper result

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.offset_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def pulse(self) -> Any:
        """The Keyframe.pulse helper result

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.pulse helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, options: KeyframeOptions) -> Any:
        """The Keyframe.pulse helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    def pulse(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.pulse helper result

        Returns:
            The Keyframe.pulse helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.pulse(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def randomize(self) -> Any:
        """The Keyframe.randomize helper result

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.randomize helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, options: KeyframeOptions) -> Any:
        """The Keyframe.randomize helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    def randomize(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.randomize helper result

        Returns:
            The Keyframe.randomize helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.randomize(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def repeat_keyframes(self) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, options: KeyframeOptions) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    def repeat_keyframes(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.repeatKeyframes helper result

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.repeat_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def resample_keyframes(self) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, options: KeyframeOptions) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    def resample_keyframes(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.resampleKeyframes helper result

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.resample_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def reverse_keyframes(self) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, options: KeyframeOptions) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    def reverse_keyframes(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.reverseKeyframes helper result

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.reverse_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def scale_keyframes(self) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, options: KeyframeOptions) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    def scale_keyframes(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.scaleKeyframes helper result

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.scale_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def scatter(self) -> Any:
        """The Keyframe.scatter helper result

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.scatter helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, options: KeyframeOptions) -> Any:
        """The Keyframe.scatter helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    def scatter(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.scatter helper result

        Returns:
            The Keyframe.scatter helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.scatter(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def simplify_keyframes(self) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, options: KeyframeOptions) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    def simplify_keyframes(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.simplifyKeyframes helper result

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.simplify_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def smooth_keyframes(self) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, options: KeyframeOptions) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    def smooth_keyframes(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.smoothKeyframes helper result

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.smooth_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def stagger(self) -> Any:
        """The Keyframe.stagger helper result

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str], base: Optional[float], beat: Optional[float], channel: Optional[Any], commands: Optional[List[StoryboardCommand]], count: Optional[int], decimals: Optional[int], delta: Optional[float], deltaChannel: Optional[Any], duration: Optional[float], easing: Optional[Easing], end: Optional[float], factor: Optional[float], frequency: Optional[float], index: Optional[int], kind: Optional[StoryboardCommandKind], max: Optional[Any], min: Optional[Any], mode: Optional[str], offset: Optional[float], other: Optional[Any], phase: Optional[float], pingPong: Optional[bool], pivot: Optional[float], samples: Optional[int], seed: Optional[int], spread: Optional[float], start: Optional[float], step: Optional[float], subdivision: Optional[int], tolerance: Optional[float], value: Optional[float], window: Optional[int]) -> Any:
        """The Keyframe.stagger helper result

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
            duration: The pulse duration.
            easing: The `easing` value.
            end: The range end time.
            factor: The scaling factor.
            frequency: The pulse frequency.
            index: The stagger index.
            kind: The `kind` value.
            max: The maximum randomization value (number or vec3 array depending on op).
            min: The minimum randomization value (number or vec3 array depending on op).
            mode: The flatten mode (`mean`, `first`, `last` or `value`).
            offset: The alignment offset.
            other: A second channel for mergeKeyframes.
            phase: The pulse phase.
            pingPong: Whether repeats ping-pong.
            pivot: The mirror pivot value.
            samples: The easing sample count.
            seed: The deterministic randomization seed.
            spread: The scatter spread.
            start: The range start time.
            step: The time/randomization step.
            subdivision: The alignment subdivision.
            tolerance: The simplification tolerance.
            value: The flatten value when `mode` is `value`.
            window: The smoothing window size.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, options: KeyframeOptions) -> Any:
        """The Keyframe.stagger helper result

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    def stagger(self, *args: object, **kwargs: object) -> Any:
        """The Keyframe.stagger helper result

        Returns:
            The Keyframe.stagger helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.stagger(KeyframeRequest(**to_kwargs(options))).value
