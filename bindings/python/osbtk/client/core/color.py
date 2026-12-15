from __future__ import annotations

from ...api.color_api import ColorAPI
from ...models.color4 import Color4
from ...models.color_request import ColorRequest
from ...models.color_stop_input import ColorStopInput
from ...models.helper_request import HelperRequest
from ..options import ColorOptions, HelperOptions, to_kwargs
from typing import Any, Dict, List, Optional
from typing import overload


class Color:
    """The osb_client `Color` client."""

    def __init__(self, api: ColorAPI) -> None:
        """Binds this client to its generated API client."""
        self._api = api

    @staticmethod
    def instance_of(value: object) -> bool:
        """Whether `value` is a `Color` client."""
        return isinstance(value, Color)

    @overload
    def adjust_hue(self) -> Any:
        """The Color.adjustHue helper result

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.adjustHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, options: ColorOptions) -> Any:
        """The Color.adjustHue helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    def adjust_hue(self, *args: object, **kwargs: object) -> Any:
        """The Color.adjustHue helper result

        Returns:
            The Color.adjustHue helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.adjust_hue(ColorRequest(**to_kwargs(options))).value

    @overload
    def apply(self) -> Any:
        """The Color.apply helper result

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.apply helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, options: ColorOptions) -> Any:
        """The Color.apply helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.apply helper result
        """
        ...

    def apply(self, *args: object, **kwargs: object) -> Any:
        """The Color.apply helper result

        Returns:
            The Color.apply helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.apply(ColorRequest(**to_kwargs(options))).value

    @overload
    def apply_channel(self) -> Any:
        """The Color.applyChannel helper result

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.applyChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, options: ColorOptions) -> Any:
        """The Color.applyChannel helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    def apply_channel(self, *args: object, **kwargs: object) -> Any:
        """The Color.applyChannel helper result

        Returns:
            The Color.applyChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.apply_channel(ColorRequest(**to_kwargs(options))).value

    @overload
    def call(self, name: str) -> Any:
        """The color helper result

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The color helper result
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """The color helper result

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The color helper result
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """The color helper result

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The color helper result
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """The color helper result

        Returns:
            The color helper result
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def complement(self) -> Any:
        """The Color.complement helper result

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.complement helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, options: ColorOptions) -> Any:
        """The Color.complement helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.complement helper result
        """
        ...

    def complement(self, *args: object, **kwargs: object) -> Any:
        """The Color.complement helper result

        Returns:
            The Color.complement helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.complement(ColorRequest(**to_kwargs(options))).value

    @overload
    def darken(self) -> Any:
        """The Color.darken helper result

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.darken helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, options: ColorOptions) -> Any:
        """The Color.darken helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.darken helper result
        """
        ...

    def darken(self, *args: object, **kwargs: object) -> Any:
        """The Color.darken helper result

        Returns:
            The Color.darken helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.darken(ColorRequest(**to_kwargs(options))).value

    @overload
    def desaturate(self) -> Any:
        """The Color.desaturate helper result

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.desaturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, options: ColorOptions) -> Any:
        """The Color.desaturate helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.desaturate helper result
        """
        ...

    def desaturate(self, *args: object, **kwargs: object) -> Any:
        """The Color.desaturate helper result

        Returns:
            The Color.desaturate helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.desaturate(ColorRequest(**to_kwargs(options))).value

    @overload
    def fade(self) -> Any:
        """The Color.fade helper result

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.fade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, options: ColorOptions) -> Any:
        """The Color.fade helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.fade helper result
        """
        ...

    def fade(self, *args: object, **kwargs: object) -> Any:
        """The Color.fade helper result

        Returns:
            The Color.fade helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.fade(ColorRequest(**to_kwargs(options))).value

    @overload
    def fade_in(self) -> Any:
        """The Color.fadeIn helper result

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.fadeIn helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, options: ColorOptions) -> Any:
        """The Color.fadeIn helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    def fade_in(self, *args: object, **kwargs: object) -> Any:
        """The Color.fadeIn helper result

        Returns:
            The Color.fadeIn helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.fade_in(ColorRequest(**to_kwargs(options))).value

    @overload
    def fade_out(self) -> Any:
        """The Color.fadeOut helper result

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.fadeOut helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, options: ColorOptions) -> Any:
        """The Color.fadeOut helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    def fade_out(self, *args: object, **kwargs: object) -> Any:
        """The Color.fadeOut helper result

        Returns:
            The Color.fadeOut helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.fade_out(ColorRequest(**to_kwargs(options))).value

    @overload
    def from_space(self) -> Any:
        """The Color.fromSpace helper result

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.fromSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, options: ColorOptions) -> Any:
        """The Color.fromSpace helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    def from_space(self, *args: object, **kwargs: object) -> Any:
        """The Color.fromSpace helper result

        Returns:
            The Color.fromSpace helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.from_space(ColorRequest(**to_kwargs(options))).value

    @overload
    def gradient(self) -> Any:
        """The Color.gradient helper result

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.gradient helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, options: ColorOptions) -> Any:
        """The Color.gradient helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.gradient helper result
        """
        ...

    def gradient(self, *args: object, **kwargs: object) -> Any:
        """The Color.gradient helper result

        Returns:
            The Color.gradient helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.gradient(ColorRequest(**to_kwargs(options))).value

    @overload
    def gradient_channel(self) -> Any:
        """The Color.gradientChannel helper result

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.gradientChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, options: ColorOptions) -> Any:
        """The Color.gradientChannel helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    def gradient_channel(self, *args: object, **kwargs: object) -> Any:
        """The Color.gradientChannel helper result

        Returns:
            The Color.gradientChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.gradient_channel(ColorRequest(**to_kwargs(options))).value

    @overload
    def grayscale(self) -> Any:
        """The Color.grayscale helper result

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.grayscale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, options: ColorOptions) -> Any:
        """The Color.grayscale helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.grayscale helper result
        """
        ...

    def grayscale(self, *args: object, **kwargs: object) -> Any:
        """The Color.grayscale helper result

        Returns:
            The Color.grayscale helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.grayscale(ColorRequest(**to_kwargs(options))).value

    @overload
    def invert(self) -> Any:
        """The Color.invert helper result

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.invert helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, options: ColorOptions) -> Any:
        """The Color.invert helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.invert helper result
        """
        ...

    def invert(self, *args: object, **kwargs: object) -> Any:
        """The Color.invert helper result

        Returns:
            The Color.invert helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.invert(ColorRequest(**to_kwargs(options))).value

    @overload
    def lighten(self) -> Any:
        """The Color.lighten helper result

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.lighten helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, options: ColorOptions) -> Any:
        """The Color.lighten helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.lighten helper result
        """
        ...

    def lighten(self, *args: object, **kwargs: object) -> Any:
        """The Color.lighten helper result

        Returns:
            The Color.lighten helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.lighten(ColorRequest(**to_kwargs(options))).value

    @overload
    def mix(self) -> Any:
        """The Color.mix helper result

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.mix helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, options: ColorOptions) -> Any:
        """The Color.mix helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.mix helper result
        """
        ...

    def mix(self, *args: object, **kwargs: object) -> Any:
        """The Color.mix helper result

        Returns:
            The Color.mix helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.mix(ColorRequest(**to_kwargs(options))).value

    @overload
    def offset(self) -> Any:
        """The Color.offset helper result

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.offset helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, options: ColorOptions) -> Any:
        """The Color.offset helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.offset helper result
        """
        ...

    def offset(self, *args: object, **kwargs: object) -> Any:
        """The Color.offset helper result

        Returns:
            The Color.offset helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.offset(ColorRequest(**to_kwargs(options))).value

    @overload
    def offset_channel(self) -> Any:
        """The Color.offsetChannel helper result

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.offsetChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, options: ColorOptions) -> Any:
        """The Color.offsetChannel helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    def offset_channel(self, *args: object, **kwargs: object) -> Any:
        """The Color.offsetChannel helper result

        Returns:
            The Color.offsetChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.offset_channel(ColorRequest(**to_kwargs(options))).value

    @overload
    def opacify(self) -> Any:
        """The Color.opacify helper result

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.opacify helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, options: ColorOptions) -> Any:
        """The Color.opacify helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.opacify helper result
        """
        ...

    def opacify(self, *args: object, **kwargs: object) -> Any:
        """The Color.opacify helper result

        Returns:
            The Color.opacify helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.opacify(ColorRequest(**to_kwargs(options))).value

    @overload
    def randomize(self) -> Any:
        """The Color.randomize helper result

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.randomize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, options: ColorOptions) -> Any:
        """The Color.randomize helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.randomize helper result
        """
        ...

    def randomize(self, *args: object, **kwargs: object) -> Any:
        """The Color.randomize helper result

        Returns:
            The Color.randomize helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.randomize(ColorRequest(**to_kwargs(options))).value

    @overload
    def randomize_channel(self) -> Any:
        """The Color.randomizeChannel helper result

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, options: ColorOptions) -> Any:
        """The Color.randomizeChannel helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    def randomize_channel(self, *args: object, **kwargs: object) -> Any:
        """The Color.randomizeChannel helper result

        Returns:
            The Color.randomizeChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.randomize_channel(ColorRequest(**to_kwargs(options))).value

    @overload
    def rotate_hue(self) -> Any:
        """The Color.rotateHue helper result

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.rotateHue helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, options: ColorOptions) -> Any:
        """The Color.rotateHue helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    def rotate_hue(self, *args: object, **kwargs: object) -> Any:
        """The Color.rotateHue helper result

        Returns:
            The Color.rotateHue helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.rotate_hue(ColorRequest(**to_kwargs(options))).value

    @overload
    def saturate(self) -> Any:
        """The Color.saturate helper result

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.saturate helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, options: ColorOptions) -> Any:
        """The Color.saturate helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.saturate helper result
        """
        ...

    def saturate(self, *args: object, **kwargs: object) -> Any:
        """The Color.saturate helper result

        Returns:
            The Color.saturate helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.saturate(ColorRequest(**to_kwargs(options))).value

    @overload
    def scale(self) -> Any:
        """The Color.scale helper result

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.scale helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, options: ColorOptions) -> Any:
        """The Color.scale helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.scale helper result
        """
        ...

    def scale(self, *args: object, **kwargs: object) -> Any:
        """The Color.scale helper result

        Returns:
            The Color.scale helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.scale(ColorRequest(**to_kwargs(options))).value

    @overload
    def scale_channel(self) -> Any:
        """The Color.scaleChannel helper result

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.scaleChannel helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, options: ColorOptions) -> Any:
        """The Color.scaleChannel helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    def scale_channel(self, *args: object, **kwargs: object) -> Any:
        """The Color.scaleChannel helper result

        Returns:
            The Color.scaleChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.scale_channel(ColorRequest(**to_kwargs(options))).value

    @overload
    def set_component(self) -> Any:
        """The Color.setComponent helper result

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.setComponent helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, options: ColorOptions) -> Any:
        """The Color.setComponent helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.setComponent helper result
        """
        ...

    def set_component(self, *args: object, **kwargs: object) -> Any:
        """The Color.setComponent helper result

        Returns:
            The Color.setComponent helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.set_component(ColorRequest(**to_kwargs(options))).value

    @overload
    def shade(self) -> Any:
        """The Color.shade helper result

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.shade helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, options: ColorOptions) -> Any:
        """The Color.shade helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.shade helper result
        """
        ...

    def shade(self, *args: object, **kwargs: object) -> Any:
        """The Color.shade helper result

        Returns:
            The Color.shade helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.shade(ColorRequest(**to_kwargs(options))).value

    @overload
    def tint(self) -> Any:
        """The Color.tint helper result

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.tint helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, options: ColorOptions) -> Any:
        """The Color.tint helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.tint helper result
        """
        ...

    def tint(self, *args: object, **kwargs: object) -> Any:
        """The Color.tint helper result

        Returns:
            The Color.tint helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.tint(ColorRequest(**to_kwargs(options))).value

    @overload
    def to_space(self) -> Any:
        """The Color.toSpace helper result

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.toSpace helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, options: ColorOptions) -> Any:
        """The Color.toSpace helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.toSpace helper result
        """
        ...

    def to_space(self, *args: object, **kwargs: object) -> Any:
        """The Color.toSpace helper result

        Returns:
            The Color.toSpace helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.to_space(ColorRequest(**to_kwargs(options))).value

    @overload
    def transparentize(self) -> Any:
        """The Color.transparentize helper result

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.transparentize helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, options: ColorOptions) -> Any:
        """The Color.transparentize helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.transparentize helper result
        """
        ...

    def transparentize(self, *args: object, **kwargs: object) -> Any:
        """The Color.transparentize helper result

        Returns:
            The Color.transparentize helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.transparentize(ColorRequest(**to_kwargs(options))).value

    @overload
    def with_alpha(self) -> Any:
        """The Color.withAlpha helper result

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any], color: Optional[Color4], component: Optional[int], count: Optional[int], degrees: Optional[float], delta: Optional[Any], end: Optional[float], factor: Optional[Any], max: Optional[Any], min: Optional[Any], op: Optional[str], other: Optional[Color4], repeat: Optional[bool], seed: Optional[int], space: Optional[str], start: Optional[float], stops: Optional[List[ColorStopInput]], t: Optional[float], value: Optional[Any], weight: Optional[float]) -> Any:
        """The Color.withAlpha helper result

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
            count: The gradient channel sample count.
            degrees: The hue rotation in degrees.
            delta: A vec4 delta for offset/offsetChannel/randomize.
            end: The gradient channel range end.
            factor: A vec4 factor for scale/scaleChannel.
            max: The maximum vec4 for randomize.
            min: The minimum vec4 for randomize.
            op: The named color operation for `apply`/`applyChannel`.
            other: The `other` value.
            repeat: Whether gradients repeat.
            seed: The randomization seed.
            space: The color space (`rgb`, `hsl`, `hsv`, `oklab`).
            start: The gradient channel range start.
            stops: Gradient stops.
            t: The gradient sample time.
            value: A numeric value (setComponent/fromSpace vector).
            weight: The mixing/tint weight.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, options: ColorOptions) -> Any:
        """The Color.withAlpha helper result

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    def with_alpha(self, *args: object, **kwargs: object) -> Any:
        """The Color.withAlpha helper result

        Returns:
            The Color.withAlpha helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.with_alpha(ColorRequest(**to_kwargs(options))).value
