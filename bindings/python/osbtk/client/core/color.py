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
        """Rotate a color's HSL hue by the given angle in degrees.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float]) -> Any:
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Rotate a color's HSL hue by the given angle in degrees.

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
        """Rotate a color's HSL hue by the given angle in degrees.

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
        """Rotate a color's HSL hue by the given angle in degrees.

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
        """Rotate a color's HSL hue by the given angle in degrees.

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
        """Rotate a color's HSL hue by the given angle in degrees.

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
        """Rotate a color's HSL hue by the given angle in degrees.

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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    def adjust_hue(self, *args: object, **kwargs: object) -> Any:
        """Rotate a color's HSL hue by the given angle in degrees.

        Returns:
            The Color.adjustHue helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.adjust_hue(ColorRequest(**to_kwargs(options))).value

    @overload
    def apply(self) -> Any:
        """Apply a named color operation to a single color.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float]) -> Any:
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Apply a named color operation to a single color.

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
        """Apply a named color operation to a single color.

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
        """Apply a named color operation to a single color.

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
        """Apply a named color operation to a single color.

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
        """Apply a named color operation to a single color.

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
        """Apply a named color operation to a single color.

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
        """Apply a named color operation to a single color.

        Args:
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
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.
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
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to a single color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to a single color.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.apply helper result
        """
        ...

    def apply(self, *args: object, **kwargs: object) -> Any:
        """Apply a named color operation to a single color.

        Returns:
            The Color.apply helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.apply(ColorRequest(**to_kwargs(options))).value

    @overload
    def apply_channel(self) -> Any:
        """Apply a named color operation to every keyframe in a color channel.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float]) -> Any:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Apply a named color operation to every keyframe in a color channel.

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
        """Apply a named color operation to every keyframe in a color channel.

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
        """Apply a named color operation to every keyframe in a color channel.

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
        """Apply a named color operation to every keyframe in a color channel.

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
        """Apply a named color operation to every keyframe in a color channel.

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
        """Apply a named color operation to every keyframe in a color channel.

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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.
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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    def apply_channel(self, *args: object, **kwargs: object) -> Any:
        """Apply a named color operation to every keyframe in a color channel.

        Returns:
            The Color.applyChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.apply_channel(ColorRequest(**to_kwargs(options))).value

    @overload
    def call(self, name: str) -> Any:
        """Dispatch a raw color helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The color helper result
        """
        ...

    @overload
    def call(self, name: str, input: Optional[Any]) -> Any:
        """Dispatch a raw color helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The color helper result
        """
        ...

    @overload
    def call(self, options: HelperOptions) -> Any:
        """Dispatch a raw color helper by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The color helper result
        """
        ...

    def call(self, *args: object, **kwargs: object) -> Any:
        """Dispatch a raw color helper by name.

        Returns:
            The color helper result
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return self._api.call(HelperRequest(**to_kwargs(options))).value

    @overload
    def complement(self) -> Any:
        """Return the color with its HSL hue rotated by 180 degrees.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float]) -> Any:
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Return the color with its HSL hue rotated by 180 degrees.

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
        """Return the color with its HSL hue rotated by 180 degrees.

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
        """Return the color with its HSL hue rotated by 180 degrees.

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
        """Return the color with its HSL hue rotated by 180 degrees.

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
        """Return the color with its HSL hue rotated by 180 degrees.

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
        """Return the color with its HSL hue rotated by 180 degrees.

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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.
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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.complement helper result
        """
        ...

    def complement(self, *args: object, **kwargs: object) -> Any:
        """Return the color with its HSL hue rotated by 180 degrees.

        Returns:
            The Color.complement helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.complement(ColorRequest(**to_kwargs(options))).value

    @overload
    def darken(self) -> Any:
        """Reduce a color's HSL lightness by the given amount.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float]) -> Any:
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Reduce a color's HSL lightness by the given amount.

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
        """Reduce a color's HSL lightness by the given amount.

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
        """Reduce a color's HSL lightness by the given amount.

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
        """Reduce a color's HSL lightness by the given amount.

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
        """Reduce a color's HSL lightness by the given amount.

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
        """Reduce a color's HSL lightness by the given amount.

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
        """Reduce a color's HSL lightness by the given amount.

        Args:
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
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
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
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL lightness by the given amount.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.darken helper result
        """
        ...

    def darken(self, *args: object, **kwargs: object) -> Any:
        """Reduce a color's HSL lightness by the given amount.

        Returns:
            The Color.darken helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.darken(ColorRequest(**to_kwargs(options))).value

    @overload
    def desaturate(self) -> Any:
        """Reduce a color's HSL saturation by the given amount.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float]) -> Any:
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Reduce a color's HSL saturation by the given amount.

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
        """Reduce a color's HSL saturation by the given amount.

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
        """Reduce a color's HSL saturation by the given amount.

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
        """Reduce a color's HSL saturation by the given amount.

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
        """Reduce a color's HSL saturation by the given amount.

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
        """Reduce a color's HSL saturation by the given amount.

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
        """Reduce a color's HSL saturation by the given amount.

        Args:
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
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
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
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Reduce a color's HSL saturation by the given amount.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.desaturate helper result
        """
        ...

    def desaturate(self, *args: object, **kwargs: object) -> Any:
        """Reduce a color's HSL saturation by the given amount.

        Returns:
            The Color.desaturate helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.desaturate(ColorRequest(**to_kwargs(options))).value

    @overload
    def fade(self) -> Any:
        """Set a color's alpha channel to the given alpha value.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float]) -> Any:
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Set a color's alpha channel to the given alpha value.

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
        """Set a color's alpha channel to the given alpha value.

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
        """Set a color's alpha channel to the given alpha value.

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
        """Set a color's alpha channel to the given alpha value.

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
        """Set a color's alpha channel to the given alpha value.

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
        """Set a color's alpha channel to the given alpha value.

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
        """Set a color's alpha channel to the given alpha value.

        Args:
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
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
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
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Set a color's alpha channel to the given alpha value.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.fade helper result
        """
        ...

    def fade(self, *args: object, **kwargs: object) -> Any:
        """Set a color's alpha channel to the given alpha value.

        Returns:
            The Color.fade helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.fade(ColorRequest(**to_kwargs(options))).value

    @overload
    def fade_in(self) -> Any:
        """Raise a color's alpha channel by the given amount.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float]) -> Any:
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Raise a color's alpha channel by the given amount.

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
        """Raise a color's alpha channel by the given amount.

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
        """Raise a color's alpha channel by the given amount.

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
        """Raise a color's alpha channel by the given amount.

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
        """Raise a color's alpha channel by the given amount.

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
        """Raise a color's alpha channel by the given amount.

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
        """Raise a color's alpha channel by the given amount.

        Args:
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
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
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
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's alpha channel by the given amount.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    def fade_in(self, *args: object, **kwargs: object) -> Any:
        """Raise a color's alpha channel by the given amount.

        Returns:
            The Color.fadeIn helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.fade_in(ColorRequest(**to_kwargs(options))).value

    @overload
    def fade_out(self) -> Any:
        """Lower a color's alpha channel by the given amount.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float]) -> Any:
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Lower a color's alpha channel by the given amount.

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
        """Lower a color's alpha channel by the given amount.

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
        """Lower a color's alpha channel by the given amount.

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
        """Lower a color's alpha channel by the given amount.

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
        """Lower a color's alpha channel by the given amount.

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
        """Lower a color's alpha channel by the given amount.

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
        """Lower a color's alpha channel by the given amount.

        Args:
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
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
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
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Lower a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Lower a color's alpha channel by the given amount.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    def fade_out(self, *args: object, **kwargs: object) -> Any:
        """Lower a color's alpha channel by the given amount.

        Returns:
            The Color.fadeOut helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.fade_out(ColorRequest(**to_kwargs(options))).value

    @overload
    def from_space(self) -> Any:
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float]) -> Any:
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.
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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    def from_space(self, *args: object, **kwargs: object) -> Any:
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Returns:
            The Color.fromSpace helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.from_space(ColorRequest(**to_kwargs(options))).value

    @overload
    def gradient(self) -> Any:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float]) -> Any:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.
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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.gradient helper result
        """
        ...

    def gradient(self, *args: object, **kwargs: object) -> Any:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Returns:
            The Color.gradient helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.gradient(ColorRequest(**to_kwargs(options))).value

    @overload
    def gradient_channel(self) -> Any:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float]) -> Any:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Build a color keyframe channel by sampling a gradient across a time range.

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
        """Build a color keyframe channel by sampling a gradient across a time range.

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
        """Build a color keyframe channel by sampling a gradient across a time range.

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
        """Build a color keyframe channel by sampling a gradient across a time range.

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
        """Build a color keyframe channel by sampling a gradient across a time range.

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
        """Build a color keyframe channel by sampling a gradient across a time range.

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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.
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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    def gradient_channel(self, *args: object, **kwargs: object) -> Any:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Returns:
            The Color.gradientChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.gradient_channel(ColorRequest(**to_kwargs(options))).value

    @overload
    def grayscale(self) -> Any:
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float]) -> Any:
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Drop HSL saturation to zero while preserving lightness and alpha.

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
        """Drop HSL saturation to zero while preserving lightness and alpha.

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
        """Drop HSL saturation to zero while preserving lightness and alpha.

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
        """Drop HSL saturation to zero while preserving lightness and alpha.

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
        """Drop HSL saturation to zero while preserving lightness and alpha.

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
        """Drop HSL saturation to zero while preserving lightness and alpha.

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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.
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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.grayscale helper result
        """
        ...

    def grayscale(self, *args: object, **kwargs: object) -> Any:
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Returns:
            The Color.grayscale helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.grayscale(ColorRequest(**to_kwargs(options))).value

    @overload
    def invert(self) -> Any:
        """Invert RGB channels while keeping alpha unchanged.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float]) -> Any:
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Invert RGB channels while keeping alpha unchanged.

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
        """Invert RGB channels while keeping alpha unchanged.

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
        """Invert RGB channels while keeping alpha unchanged.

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
        """Invert RGB channels while keeping alpha unchanged.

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
        """Invert RGB channels while keeping alpha unchanged.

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
        """Invert RGB channels while keeping alpha unchanged.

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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.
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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.invert helper result
        """
        ...

    def invert(self, *args: object, **kwargs: object) -> Any:
        """Invert RGB channels while keeping alpha unchanged.

        Returns:
            The Color.invert helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.invert(ColorRequest(**to_kwargs(options))).value

    @overload
    def lighten(self) -> Any:
        """Raise a color's HSL lightness by the given amount.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float]) -> Any:
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Raise a color's HSL lightness by the given amount.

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
        """Raise a color's HSL lightness by the given amount.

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
        """Raise a color's HSL lightness by the given amount.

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
        """Raise a color's HSL lightness by the given amount.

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
        """Raise a color's HSL lightness by the given amount.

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
        """Raise a color's HSL lightness by the given amount.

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
        """Raise a color's HSL lightness by the given amount.

        Args:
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
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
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
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL lightness by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL lightness by the given amount.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.lighten helper result
        """
        ...

    def lighten(self, *args: object, **kwargs: object) -> Any:
        """Raise a color's HSL lightness by the given amount.

        Returns:
            The Color.lighten helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.lighten(ColorRequest(**to_kwargs(options))).value

    @overload
    def mix(self) -> Any:
        """Blend two colors using a weighted mix that accounts for alpha.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float]) -> Any:
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Blend two colors using a weighted mix that accounts for alpha.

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
        """Blend two colors using a weighted mix that accounts for alpha.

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
        """Blend two colors using a weighted mix that accounts for alpha.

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
        """Blend two colors using a weighted mix that accounts for alpha.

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
        """Blend two colors using a weighted mix that accounts for alpha.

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
        """Blend two colors using a weighted mix that accounts for alpha.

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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.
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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.mix helper result
        """
        ...

    def mix(self, *args: object, **kwargs: object) -> Any:
        """Blend two colors using a weighted mix that accounts for alpha.

        Returns:
            The Color.mix helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.mix(ColorRequest(**to_kwargs(options))).value

    @overload
    def offset(self) -> Any:
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float]) -> Any:
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.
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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.offset helper result
        """
        ...

    def offset(self, *args: object, **kwargs: object) -> Any:
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Returns:
            The Color.offset helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.offset(ColorRequest(**to_kwargs(options))).value

    @overload
    def offset_channel(self) -> Any:
        """Offset every keyframe in a color channel by a per-component delta.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float]) -> Any:
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Offset every keyframe in a color channel by a per-component delta.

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
        """Offset every keyframe in a color channel by a per-component delta.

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
        """Offset every keyframe in a color channel by a per-component delta.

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
        """Offset every keyframe in a color channel by a per-component delta.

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
        """Offset every keyframe in a color channel by a per-component delta.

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
        """Offset every keyframe in a color channel by a per-component delta.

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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.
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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    def offset_channel(self, *args: object, **kwargs: object) -> Any:
        """Offset every keyframe in a color channel by a per-component delta.

        Returns:
            The Color.offsetChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.offset_channel(ColorRequest(**to_kwargs(options))).value

    @overload
    def opacify(self) -> Any:
        """Increase a color's alpha channel by the given amount.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float]) -> Any:
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Increase a color's alpha channel by the given amount.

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
        """Increase a color's alpha channel by the given amount.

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
        """Increase a color's alpha channel by the given amount.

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
        """Increase a color's alpha channel by the given amount.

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
        """Increase a color's alpha channel by the given amount.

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
        """Increase a color's alpha channel by the given amount.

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
        """Increase a color's alpha channel by the given amount.

        Args:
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
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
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
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Increase a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Increase a color's alpha channel by the given amount.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.opacify helper result
        """
        ...

    def opacify(self, *args: object, **kwargs: object) -> Any:
        """Increase a color's alpha channel by the given amount.

        Returns:
            The Color.opacify helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.opacify(ColorRequest(**to_kwargs(options))).value

    @overload
    def randomize(self) -> Any:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float]) -> Any:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.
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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.randomize helper result
        """
        ...

    def randomize(self, *args: object, **kwargs: object) -> Any:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Returns:
            The Color.randomize helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.randomize(ColorRequest(**to_kwargs(options))).value

    @overload
    def randomize_channel(self) -> Any:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float]) -> Any:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.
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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    def randomize_channel(self, *args: object, **kwargs: object) -> Any:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Returns:
            The Color.randomizeChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.randomize_channel(ColorRequest(**to_kwargs(options))).value

    @overload
    def rotate_hue(self) -> Any:
        """Rotate a color's HSL hue by the given angle in degrees.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float]) -> Any:
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Rotate a color's HSL hue by the given angle in degrees.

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
        """Rotate a color's HSL hue by the given angle in degrees.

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
        """Rotate a color's HSL hue by the given angle in degrees.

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
        """Rotate a color's HSL hue by the given angle in degrees.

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
        """Rotate a color's HSL hue by the given angle in degrees.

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
        """Rotate a color's HSL hue by the given angle in degrees.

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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    def rotate_hue(self, *args: object, **kwargs: object) -> Any:
        """Rotate a color's HSL hue by the given angle in degrees.

        Returns:
            The Color.rotateHue helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.rotate_hue(ColorRequest(**to_kwargs(options))).value

    @overload
    def saturate(self) -> Any:
        """Raise a color's HSL saturation by the given amount.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float]) -> Any:
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Raise a color's HSL saturation by the given amount.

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
        """Raise a color's HSL saturation by the given amount.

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
        """Raise a color's HSL saturation by the given amount.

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
        """Raise a color's HSL saturation by the given amount.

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
        """Raise a color's HSL saturation by the given amount.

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
        """Raise a color's HSL saturation by the given amount.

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
        """Raise a color's HSL saturation by the given amount.

        Args:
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
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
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
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL saturation by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Raise a color's HSL saturation by the given amount.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.saturate helper result
        """
        ...

    def saturate(self, *args: object, **kwargs: object) -> Any:
        """Raise a color's HSL saturation by the given amount.

        Returns:
            The Color.saturate helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.saturate(ColorRequest(**to_kwargs(options))).value

    @overload
    def scale(self) -> Any:
        """Multiply a color's components by a per-component factor in the chosen color space.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float]) -> Any:
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Multiply a color's components by a per-component factor in the chosen color space.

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
        """Multiply a color's components by a per-component factor in the chosen color space.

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
        """Multiply a color's components by a per-component factor in the chosen color space.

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
        """Multiply a color's components by a per-component factor in the chosen color space.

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
        """Multiply a color's components by a per-component factor in the chosen color space.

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
        """Multiply a color's components by a per-component factor in the chosen color space.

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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.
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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.scale helper result
        """
        ...

    def scale(self, *args: object, **kwargs: object) -> Any:
        """Multiply a color's components by a per-component factor in the chosen color space.

        Returns:
            The Color.scale helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.scale(ColorRequest(**to_kwargs(options))).value

    @overload
    def scale_channel(self) -> Any:
        """Multiply every keyframe of a color channel by a per-component factor.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float]) -> Any:
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Multiply every keyframe of a color channel by a per-component factor.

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
        """Multiply every keyframe of a color channel by a per-component factor.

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
        """Multiply every keyframe of a color channel by a per-component factor.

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
        """Multiply every keyframe of a color channel by a per-component factor.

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
        """Multiply every keyframe of a color channel by a per-component factor.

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
        """Multiply every keyframe of a color channel by a per-component factor.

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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.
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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    def scale_channel(self, *args: object, **kwargs: object) -> Any:
        """Multiply every keyframe of a color channel by a per-component factor.

        Returns:
            The Color.scaleChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.scale_channel(ColorRequest(**to_kwargs(options))).value

    @overload
    def set_component(self) -> Any:
        """Replace one component of a color in the chosen color space.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float]) -> Any:
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Replace one component of a color in the chosen color space.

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
        """Replace one component of a color in the chosen color space.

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
        """Replace one component of a color in the chosen color space.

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
        """Replace one component of a color in the chosen color space.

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
        """Replace one component of a color in the chosen color space.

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
        """Replace one component of a color in the chosen color space.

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
        """Replace one component of a color in the chosen color space.

        Args:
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
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.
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
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Replace one component of a color in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Replace one component of a color in the chosen color space.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.setComponent helper result
        """
        ...

    def set_component(self, *args: object, **kwargs: object) -> Any:
        """Replace one component of a color in the chosen color space.

        Returns:
            The Color.setComponent helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.set_component(ColorRequest(**to_kwargs(options))).value

    @overload
    def shade(self) -> Any:
        """Mix a color toward black by the given weight.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float]) -> Any:
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Mix a color toward black by the given weight.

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
        """Mix a color toward black by the given weight.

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
        """Mix a color toward black by the given weight.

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
        """Mix a color toward black by the given weight.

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
        """Mix a color toward black by the given weight.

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
        """Mix a color toward black by the given weight.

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
        """Mix a color toward black by the given weight.

        Args:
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
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.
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
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward black by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward black by the given weight.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.shade helper result
        """
        ...

    def shade(self, *args: object, **kwargs: object) -> Any:
        """Mix a color toward black by the given weight.

        Returns:
            The Color.shade helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.shade(ColorRequest(**to_kwargs(options))).value

    @overload
    def tint(self) -> Any:
        """Mix a color toward white by the given weight.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float]) -> Any:
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Mix a color toward white by the given weight.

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
        """Mix a color toward white by the given weight.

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
        """Mix a color toward white by the given weight.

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
        """Mix a color toward white by the given weight.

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
        """Mix a color toward white by the given weight.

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
        """Mix a color toward white by the given weight.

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
        """Mix a color toward white by the given weight.

        Args:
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
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.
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
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward white by the given weight.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Mix a color toward white by the given weight.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.tint helper result
        """
        ...

    def tint(self, *args: object, **kwargs: object) -> Any:
        """Mix a color toward white by the given weight.

        Returns:
            The Color.tint helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.tint(ColorRequest(**to_kwargs(options))).value

    @overload
    def to_space(self) -> Any:
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float]) -> Any:
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.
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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.toSpace helper result
        """
        ...

    def to_space(self, *args: object, **kwargs: object) -> Any:
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Returns:
            The Color.toSpace helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.to_space(ColorRequest(**to_kwargs(options))).value

    @overload
    def transparentize(self) -> Any:
        """Decrease a color's alpha channel by the given amount.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float]) -> Any:
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Decrease a color's alpha channel by the given amount.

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
        """Decrease a color's alpha channel by the given amount.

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
        """Decrease a color's alpha channel by the given amount.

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
        """Decrease a color's alpha channel by the given amount.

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
        """Decrease a color's alpha channel by the given amount.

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
        """Decrease a color's alpha channel by the given amount.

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
        """Decrease a color's alpha channel by the given amount.

        Args:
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
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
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
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Decrease a color's alpha channel by the given amount.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Decrease a color's alpha channel by the given amount.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.transparentize helper result
        """
        ...

    def transparentize(self, *args: object, **kwargs: object) -> Any:
        """Decrease a color's alpha channel by the given amount.

        Returns:
            The Color.transparentize helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.transparentize(ColorRequest(**to_kwargs(options))).value

    @overload
    def with_alpha(self) -> Any:
        """Return a color with its alpha channel set to the given value.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float]) -> Any:
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float]) -> Any:
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, alpha: Optional[float], amount: Optional[float], channel: Optional[Any]) -> Any:
        """Return a color with its alpha channel set to the given value.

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
        """Return a color with its alpha channel set to the given value.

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
        """Return a color with its alpha channel set to the given value.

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
        """Return a color with its alpha channel set to the given value.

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
        """Return a color with its alpha channel set to the given value.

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
        """Return a color with its alpha channel set to the given value.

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
        """Return a color with its alpha channel set to the given value.

        Args:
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
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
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
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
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
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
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
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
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
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            amount: The operation amount/weight.
            channel: A color keyframe channel.
            color: The `color` value.
            component: The component index for setComponent.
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
        """Return a color with its alpha channel set to the given value.

        Args:
            options: A color helper's typed input.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    def with_alpha(self, *args: object, **kwargs: object) -> Any:
        """Return a color with its alpha channel set to the given value.

        Returns:
            The Color.withAlpha helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOptions) else ColorOptions(*args, **kwargs)
        return self._api.with_alpha(ColorRequest(**to_kwargs(options))).value
