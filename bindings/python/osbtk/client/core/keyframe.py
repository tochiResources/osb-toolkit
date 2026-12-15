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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float]) -> Any:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    @overload
    def align_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        ...

    def align_keyframes(self, *args: object, **kwargs: object) -> Any:
        """Snap keyframe times to a beat grid with optional offset and subdivision.

        Returns:
            The Keyframe.alignKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.align_keyframes(KeyframeRequest(**to_kwargs(options))).value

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
    def ease_keyframes(self) -> Any:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float]) -> Any:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    @overload
    def ease_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        ...

    def ease_keyframes(self, *args: object, **kwargs: object) -> Any:
        """Re-ease keyframe spans by inserting intermediate samples for the requested easing.

        Returns:
            The Keyframe.easeKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.ease_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def flatten(self) -> Any:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float]) -> Any:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    @overload
    def flatten(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Collapse a keyframe channel to a constant value using the chosen mode.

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
        """Collapse a keyframe channel to a constant value using the chosen mode.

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
        """Collapse a keyframe channel to a constant value using the chosen mode.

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
        """Collapse a keyframe channel to a constant value using the chosen mode.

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
        """Collapse a keyframe channel to a constant value using the chosen mode.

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
        """Collapse a keyframe channel to a constant value using the chosen mode.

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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.flatten helper result
        """
        ...

    def flatten(self, *args: object, **kwargs: object) -> Any:
        """Collapse a keyframe channel to a constant value using the chosen mode.

        Returns:
            The Keyframe.flatten helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.flatten(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def loop_keyframes(self) -> Any:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float]) -> Any:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    @overload
    def loop_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        ...

    def loop_keyframes(self, *args: object, **kwargs: object) -> Any:
        """Repeat a keyframe channel several times, optionally ping-ponging copies.

        Returns:
            The Keyframe.loopKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.loop_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def merge_keyframes(self) -> Any:
        """Blend a second keyframe channel into the first by the requested amount.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float]) -> Any:
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    @overload
    def merge_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Blend a second keyframe channel into the first by the requested amount.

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
        """Blend a second keyframe channel into the first by the requested amount.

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
        """Blend a second keyframe channel into the first by the requested amount.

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
        """Blend a second keyframe channel into the first by the requested amount.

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
        """Blend a second keyframe channel into the first by the requested amount.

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
        """Blend a second keyframe channel into the first by the requested amount.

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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Blend a second keyframe channel into the first by the requested amount.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        ...

    def merge_keyframes(self, *args: object, **kwargs: object) -> Any:
        """Blend a second keyframe channel into the first by the requested amount.

        Returns:
            The Keyframe.mergeKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.merge_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def mirror(self) -> Any:
        """Reflect keyframe values about a pivot value.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float]) -> Any:
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    @overload
    def mirror(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Reflect keyframe values about a pivot value.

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
        """Reflect keyframe values about a pivot value.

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
        """Reflect keyframe values about a pivot value.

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
        """Reflect keyframe values about a pivot value.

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
        """Reflect keyframe values about a pivot value.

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
        """Reflect keyframe values about a pivot value.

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
        """Reflect keyframe values about a pivot value.

        Args:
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reflect keyframe values about a pivot value.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.mirror helper result
        """
        ...

    def mirror(self, *args: object, **kwargs: object) -> Any:
        """Reflect keyframe values about a pivot value.

        Returns:
            The Keyframe.mirror helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.mirror(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def offset_keyframes(self) -> Any:
        """Offset keyframe values by a scalar delta or a delta channel.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float]) -> Any:
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    @overload
    def offset_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Offset keyframe values by a scalar delta or a delta channel.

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
        """Offset keyframe values by a scalar delta or a delta channel.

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
        """Offset keyframe values by a scalar delta or a delta channel.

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
        """Offset keyframe values by a scalar delta or a delta channel.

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
        """Offset keyframe values by a scalar delta or a delta channel.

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
        """Offset keyframe values by a scalar delta or a delta channel.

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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Offset keyframe values by a scalar delta or a delta channel.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        ...

    def offset_keyframes(self, *args: object, **kwargs: object) -> Any:
        """Offset keyframe values by a scalar delta or a delta channel.

        Returns:
            The Keyframe.offsetKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.offset_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def pulse(self) -> Any:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float]) -> Any:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    @overload
    def pulse(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.pulse helper result
        """
        ...

    def pulse(self, *args: object, **kwargs: object) -> Any:
        """Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

        Returns:
            The Keyframe.pulse helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.pulse(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def randomize(self) -> Any:
        """Add seeded jitter to keyframe values within the requested range and step.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float]) -> Any:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    @overload
    def randomize(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Add seeded jitter to keyframe values within the requested range and step.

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
        """Add seeded jitter to keyframe values within the requested range and step.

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
        """Add seeded jitter to keyframe values within the requested range and step.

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
        """Add seeded jitter to keyframe values within the requested range and step.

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
        """Add seeded jitter to keyframe values within the requested range and step.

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
        """Add seeded jitter to keyframe values within the requested range and step.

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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Add seeded jitter to keyframe values within the requested range and step.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.randomize helper result
        """
        ...

    def randomize(self, *args: object, **kwargs: object) -> Any:
        """Add seeded jitter to keyframe values within the requested range and step.

        Returns:
            The Keyframe.randomize helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.randomize(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def repeat_keyframes(self) -> Any:
        """Repeat a keyframe channel several times across a time span.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float]) -> Any:
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    @overload
    def repeat_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Repeat a keyframe channel several times across a time span.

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
        """Repeat a keyframe channel several times across a time span.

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
        """Repeat a keyframe channel several times across a time span.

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
        """Repeat a keyframe channel several times across a time span.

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
        """Repeat a keyframe channel several times across a time span.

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
        """Repeat a keyframe channel several times across a time span.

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
        """Repeat a keyframe channel several times across a time span.

        Args:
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Repeat a keyframe channel several times across a time span.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        ...

    def repeat_keyframes(self, *args: object, **kwargs: object) -> Any:
        """Repeat a keyframe channel several times across a time span.

        Returns:
            The Keyframe.repeatKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.repeat_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def resample_keyframes(self) -> Any:
        """Resample a keyframe channel to a fixed time step or sample count.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float]) -> Any:
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    @overload
    def resample_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Resample a keyframe channel to a fixed time step or sample count.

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
        """Resample a keyframe channel to a fixed time step or sample count.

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
        """Resample a keyframe channel to a fixed time step or sample count.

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
        """Resample a keyframe channel to a fixed time step or sample count.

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
        """Resample a keyframe channel to a fixed time step or sample count.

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
        """Resample a keyframe channel to a fixed time step or sample count.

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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Resample a keyframe channel to a fixed time step or sample count.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        ...

    def resample_keyframes(self, *args: object, **kwargs: object) -> Any:
        """Resample a keyframe channel to a fixed time step or sample count.

        Returns:
            The Keyframe.resampleKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.resample_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def reverse_keyframes(self) -> Any:
        """Reverse keyframe timing within a time range while preserving values.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float]) -> Any:
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    @overload
    def reverse_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Reverse keyframe timing within a time range while preserving values.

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
        """Reverse keyframe timing within a time range while preserving values.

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
        """Reverse keyframe timing within a time range while preserving values.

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
        """Reverse keyframe timing within a time range while preserving values.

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
        """Reverse keyframe timing within a time range while preserving values.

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
        """Reverse keyframe timing within a time range while preserving values.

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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Reverse keyframe timing within a time range while preserving values.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        ...

    def reverse_keyframes(self, *args: object, **kwargs: object) -> Any:
        """Reverse keyframe timing within a time range while preserving values.

        Returns:
            The Keyframe.reverseKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.reverse_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def scale_keyframes(self) -> Any:
        """Multiply keyframe values by a scaling factor.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float]) -> Any:
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    @overload
    def scale_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Multiply keyframe values by a scaling factor.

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
        """Multiply keyframe values by a scaling factor.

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
        """Multiply keyframe values by a scaling factor.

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
        """Multiply keyframe values by a scaling factor.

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
        """Multiply keyframe values by a scaling factor.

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
        """Multiply keyframe values by a scaling factor.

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
        """Multiply keyframe values by a scaling factor.

        Args:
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Multiply keyframe values by a scaling factor.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        ...

    def scale_keyframes(self, *args: object, **kwargs: object) -> Any:
        """Multiply keyframe values by a scaling factor.

        Returns:
            The Keyframe.scaleKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.scale_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def scatter(self) -> Any:
        """Generate seeded scattered 3D points around a center with a spread.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float]) -> Any:
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    @overload
    def scatter(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Generate seeded scattered 3D points around a center with a spread.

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
        """Generate seeded scattered 3D points around a center with a spread.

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
        """Generate seeded scattered 3D points around a center with a spread.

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
        """Generate seeded scattered 3D points around a center with a spread.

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
        """Generate seeded scattered 3D points around a center with a spread.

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
        """Generate seeded scattered 3D points around a center with a spread.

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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Generate seeded scattered 3D points around a center with a spread.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.scatter helper result
        """
        ...

    def scatter(self, *args: object, **kwargs: object) -> Any:
        """Generate seeded scattered 3D points around a center with a spread.

        Returns:
            The Keyframe.scatter helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.scatter(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def simplify_keyframes(self) -> Any:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float]) -> Any:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    @overload
    def simplify_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        ...

    def simplify_keyframes(self, *args: object, **kwargs: object) -> Any:
        """Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

        Returns:
            The Keyframe.simplifyKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.simplify_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def smooth_keyframes(self) -> Any:
        """Smooth keyframe values with a moving-average window.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float]) -> Any:
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    @overload
    def smooth_keyframes(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Smooth keyframe values with a moving-average window.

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
        """Smooth keyframe values with a moving-average window.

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
        """Smooth keyframe values with a moving-average window.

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
        """Smooth keyframe values with a moving-average window.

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
        """Smooth keyframe values with a moving-average window.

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
        """Smooth keyframe values with a moving-average window.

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
        """Smooth keyframe values with a moving-average window.

        Args:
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Smooth keyframe values with a moving-average window.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        ...

    def smooth_keyframes(self, *args: object, **kwargs: object) -> Any:
        """Smooth keyframe values with a moving-average window.

        Returns:
            The Keyframe.smoothKeyframes helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.smooth_keyframes(KeyframeRequest(**to_kwargs(options))).value

    @overload
    def stagger(self) -> Any:
        """Return the stagger offset for an element index and step.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float]) -> Any:
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    @overload
    def stagger(self, amount: Optional[float], amplitude: Optional[float], axis: Optional[str]) -> Any:
        """Return the stagger offset for an element index and step.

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
        """Return the stagger offset for an element index and step.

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
        """Return the stagger offset for an element index and step.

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
        """Return the stagger offset for an element index and step.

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
        """Return the stagger offset for an element index and step.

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
        """Return the stagger offset for an element index and step.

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
        """Return the stagger offset for an element index and step.

        Args:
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            amount: The merge/blend amount.
            amplitude: The pulse amplitude.
            axis: The channel axis (`x`, `y` or `z`).
            base: The pulse base value.
            beat: The alignment beat duration.
            channel: A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
            commands: A command list to transform through its keyframe channel.
            count: The repeat/resample/scatter count.
            decimals: The simplification decimal precision.
            delta: The offset delta.
            deltaChannel: A delta channel for offsetKeyframes.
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
        """Return the stagger offset for an element index and step.

        Args:
            options: A keyframe helper's typed input (channel/command transforms and constructors).

        Returns:
            The Keyframe.stagger helper result
        """
        ...

    def stagger(self, *args: object, **kwargs: object) -> Any:
        """Return the stagger offset for an element index and step.

        Returns:
            The Keyframe.stagger helper result
        """
        options = args[0] if args and isinstance(args[0], KeyframeOptions) else KeyframeOptions(*args, **kwargs)
        return self._api.stagger(KeyframeRequest(**to_kwargs(options))).value
