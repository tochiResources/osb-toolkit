from __future__ import annotations

from ...api.color_api import ColorAPI
from ...models.channel2d import Channel2d
from ...models.color4 import Color4
from ...models.color_adjust_hue_request import ColorAdjustHueRequest
from ...models.color_apply_channel_request import ColorApplyChannelRequest
from ...models.color_apply_request import ColorApplyRequest
from ...models.color_complement_request import ColorComplementRequest
from ...models.color_darken_request import ColorDarkenRequest
from ...models.color_desaturate_request import ColorDesaturateRequest
from ...models.color_fade_in_request import ColorFadeInRequest
from ...models.color_fade_out_request import ColorFadeOutRequest
from ...models.color_fade_request import ColorFadeRequest
from ...models.color_from_space_request import ColorFromSpaceRequest
from ...models.color_gradient_channel_request import ColorGradientChannelRequest
from ...models.color_gradient_request import ColorGradientRequest
from ...models.color_grayscale_request import ColorGrayscaleRequest
from ...models.color_invert_request import ColorInvertRequest
from ...models.color_lighten_request import ColorLightenRequest
from ...models.color_mix_request import ColorMixRequest
from ...models.color_offset_channel_request import ColorOffsetChannelRequest
from ...models.color_offset_request import ColorOffsetRequest
from ...models.color_opacify_request import ColorOpacifyRequest
from ...models.color_randomize_channel_request import ColorRandomizeChannelRequest
from ...models.color_randomize_request import ColorRandomizeRequest
from ...models.color_rotate_hue_request import ColorRotateHueRequest
from ...models.color_saturate_request import ColorSaturateRequest
from ...models.color_scale_channel_request import ColorScaleChannelRequest
from ...models.color_scale_request import ColorScaleRequest
from ...models.color_set_component_request import ColorSetComponentRequest
from ...models.color_shade_request import ColorShadeRequest
from ...models.color_stop_input import ColorStopInput
from ...models.color_tint_request import ColorTintRequest
from ...models.color_to_space_request import ColorToSpaceRequest
from ...models.color_transparentize_request import ColorTransparentizeRequest
from ...models.color_with_alpha_request import ColorWithAlphaRequest
from ...models.helper_request import HelperRequest
from ..options import ColorAdjustHueOptions, ColorApplyChannelOptions, ColorApplyOptions, ColorComplementOptions, ColorDarkenOptions, ColorDesaturateOptions, ColorFadeInOptions, ColorFadeOptions, ColorFadeOutOptions, ColorFromSpaceOptions, ColorGradientChannelOptions, ColorGradientOptions, ColorGrayscaleOptions, ColorInvertOptions, ColorLightenOptions, ColorMixOptions, ColorOffsetChannelOptions, ColorOffsetOptions, ColorOpacifyOptions, ColorRandomizeChannelOptions, ColorRandomizeOptions, ColorRotateHueOptions, ColorSaturateOptions, ColorScaleChannelOptions, ColorScaleOptions, ColorSetComponentOptions, ColorShadeOptions, ColorTintOptions, ColorToSpaceOptions, ColorTransparentizeOptions, ColorWithAlphaOptions, HelperOptions, to_kwargs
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
    def adjust_hue(self, color: Color4, degrees: float) -> Color4:
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            color: The input color.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    @overload
    def adjust_hue(self, options: ColorAdjustHueOptions) -> Color4:
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            options: A `Color.adjustHue` request.

        Returns:
            The Color.adjustHue helper result
        """
        ...

    def adjust_hue(self, *args: object, **kwargs: object) -> Color4:
        """Rotate a color's HSL hue by the given angle in degrees.

        Returns:
            The Color.adjustHue helper result
        """
        options = args[0] if args and isinstance(args[0], ColorAdjustHueOptions) else ColorAdjustHueOptions(*args, **kwargs)
        return self._api.adjust_hue(ColorAdjustHueRequest(**to_kwargs(options))).value

    @overload
    def apply(self, color: Color4, op: str) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, color: Color4, op: str, alpha: Optional[float]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, color: Color4, op: str, alpha: Optional[float], amount: Optional[float]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, color: Color4, op: str, alpha: Optional[float], amount: Optional[float], component: Optional[int]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, color: Color4, op: str, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, color: Color4, op: str, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The `other` value.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, color: Color4, op: str, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4], space: Optional[str]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The `other` value.
            space: The color space.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, color: Color4, op: str, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4], space: Optional[str], value: Optional[float]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The `other` value.
            space: The color space.
            value: The component value.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, color: Color4, op: str, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4], space: Optional[str], value: Optional[float], weight: Optional[float]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The `other` value.
            space: The color space.
            value: The component value.
            weight: The mixing weight.

        Returns:
            The Color.apply helper result
        """
        ...

    @overload
    def apply(self, options: ColorApplyOptions) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            options: A `Color.apply` request.

        Returns:
            The Color.apply helper result
        """
        ...

    def apply(self, *args: object, **kwargs: object) -> Color4:
        """Apply a named color operation to a single color.

        Returns:
            The Color.apply helper result
        """
        options = args[0] if args and isinstance(args[0], ColorApplyOptions) else ColorApplyOptions(*args, **kwargs)
        return self._api.apply(ColorApplyRequest(**to_kwargs(options))).value

    @overload
    def apply_channel(self, channel: Channel2d, op: str) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, channel: Channel2d, op: str, alpha: Optional[float]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, channel: Channel2d, op: str, alpha: Optional[float], amount: Optional[float]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, channel: Channel2d, op: str, alpha: Optional[float], amount: Optional[float], component: Optional[int]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, channel: Channel2d, op: str, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, channel: Channel2d, op: str, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The `other` value.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, channel: Channel2d, op: str, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4], space: Optional[str]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The `other` value.
            space: The color space.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, channel: Channel2d, op: str, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4], space: Optional[str], value: Optional[float]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The `other` value.
            space: The color space.
            value: The component value.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, channel: Channel2d, op: str, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4], space: Optional[str], value: Optional[float], weight: Optional[float]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The `other` value.
            space: The color space.
            value: The component value.
            weight: The mixing weight.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    @overload
    def apply_channel(self, options: ColorApplyChannelOptions) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            options: A `Color.applyChannel` request.

        Returns:
            The Color.applyChannel helper result
        """
        ...

    def apply_channel(self, *args: object, **kwargs: object) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Returns:
            The Color.applyChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorApplyChannelOptions) else ColorApplyChannelOptions(*args, **kwargs)
        return self._api.apply_channel(ColorApplyChannelRequest(**to_kwargs(options))).value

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
    def complement(self, color: Color4) -> Color4:
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            color: The input color.

        Returns:
            The Color.complement helper result
        """
        ...

    @overload
    def complement(self, options: ColorComplementOptions) -> Color4:
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            options: A `Color.complement` request.

        Returns:
            The Color.complement helper result
        """
        ...

    def complement(self, *args: object, **kwargs: object) -> Color4:
        """Return the color with its HSL hue rotated by 180 degrees.

        Returns:
            The Color.complement helper result
        """
        options = args[0] if args and isinstance(args[0], ColorComplementOptions) else ColorComplementOptions(*args, **kwargs)
        return self._api.complement(ColorComplementRequest(**to_kwargs(options))).value

    @overload
    def darken(self, amount: float, color: Color4) -> Color4:
        """Reduce a color's HSL lightness by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The Color.darken helper result
        """
        ...

    @overload
    def darken(self, options: ColorDarkenOptions) -> Color4:
        """Reduce a color's HSL lightness by the given amount.

        Args:
            options: A `Color.darken` request.

        Returns:
            The Color.darken helper result
        """
        ...

    def darken(self, *args: object, **kwargs: object) -> Color4:
        """Reduce a color's HSL lightness by the given amount.

        Returns:
            The Color.darken helper result
        """
        options = args[0] if args and isinstance(args[0], ColorDarkenOptions) else ColorDarkenOptions(*args, **kwargs)
        return self._api.darken(ColorDarkenRequest(**to_kwargs(options))).value

    @overload
    def desaturate(self, amount: float, color: Color4) -> Color4:
        """Reduce a color's HSL saturation by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The Color.desaturate helper result
        """
        ...

    @overload
    def desaturate(self, options: ColorDesaturateOptions) -> Color4:
        """Reduce a color's HSL saturation by the given amount.

        Args:
            options: A `Color.desaturate` request.

        Returns:
            The Color.desaturate helper result
        """
        ...

    def desaturate(self, *args: object, **kwargs: object) -> Color4:
        """Reduce a color's HSL saturation by the given amount.

        Returns:
            The Color.desaturate helper result
        """
        options = args[0] if args and isinstance(args[0], ColorDesaturateOptions) else ColorDesaturateOptions(*args, **kwargs)
        return self._api.desaturate(ColorDesaturateRequest(**to_kwargs(options))).value

    @overload
    def fade(self, alpha: float, color: Color4) -> Color4:
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            color: The input color.

        Returns:
            The Color.fade helper result
        """
        ...

    @overload
    def fade(self, options: ColorFadeOptions) -> Color4:
        """Set a color's alpha channel to the given alpha value.

        Args:
            options: A `Color.fade` request.

        Returns:
            The Color.fade helper result
        """
        ...

    def fade(self, *args: object, **kwargs: object) -> Color4:
        """Set a color's alpha channel to the given alpha value.

        Returns:
            The Color.fade helper result
        """
        options = args[0] if args and isinstance(args[0], ColorFadeOptions) else ColorFadeOptions(*args, **kwargs)
        return self._api.fade(ColorFadeRequest(**to_kwargs(options))).value

    @overload
    def fade_in(self, amount: float, color: Color4) -> Color4:
        """Raise a color's alpha channel by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    @overload
    def fade_in(self, options: ColorFadeInOptions) -> Color4:
        """Raise a color's alpha channel by the given amount.

        Args:
            options: A `Color.fadeIn` request.

        Returns:
            The Color.fadeIn helper result
        """
        ...

    def fade_in(self, *args: object, **kwargs: object) -> Color4:
        """Raise a color's alpha channel by the given amount.

        Returns:
            The Color.fadeIn helper result
        """
        options = args[0] if args and isinstance(args[0], ColorFadeInOptions) else ColorFadeInOptions(*args, **kwargs)
        return self._api.fade_in(ColorFadeInRequest(**to_kwargs(options))).value

    @overload
    def fade_out(self, amount: float, color: Color4) -> Color4:
        """Lower a color's alpha channel by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    @overload
    def fade_out(self, options: ColorFadeOutOptions) -> Color4:
        """Lower a color's alpha channel by the given amount.

        Args:
            options: A `Color.fadeOut` request.

        Returns:
            The Color.fadeOut helper result
        """
        ...

    def fade_out(self, *args: object, **kwargs: object) -> Color4:
        """Lower a color's alpha channel by the given amount.

        Returns:
            The Color.fadeOut helper result
        """
        options = args[0] if args and isinstance(args[0], ColorFadeOutOptions) else ColorFadeOutOptions(*args, **kwargs)
        return self._api.fade_out(ColorFadeOutRequest(**to_kwargs(options))).value

    @overload
    def from_space(self, value: List[float]) -> Color4:
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            value: The color components in the source space.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, value: List[float], space: Optional[str]) -> Color4:
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            value: The color components in the source space.
            space: The color space (default `rgb`).

        Returns:
            The Color.fromSpace helper result
        """
        ...

    @overload
    def from_space(self, options: ColorFromSpaceOptions) -> Color4:
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            options: A `Color.fromSpace` request.

        Returns:
            The Color.fromSpace helper result
        """
        ...

    def from_space(self, *args: object, **kwargs: object) -> Color4:
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Returns:
            The Color.fromSpace helper result
        """
        options = args[0] if args and isinstance(args[0], ColorFromSpaceOptions) else ColorFromSpaceOptions(*args, **kwargs)
        return self._api.from_space(ColorFromSpaceRequest(**to_kwargs(options))).value

    @overload
    def gradient(self, stops: List[ColorStopInput], t: float) -> Color4:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            stops: The gradient stops.
            t: The sample time.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, stops: List[ColorStopInput], t: float, repeat: Optional[bool]) -> Color4:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            stops: The gradient stops.
            t: The sample time.
            repeat: Whether the gradient repeats.

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, stops: List[ColorStopInput], t: float, repeat: Optional[bool], space: Optional[str]) -> Color4:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            stops: The gradient stops.
            t: The sample time.
            repeat: Whether the gradient repeats.
            space: The color space (default `rgb`).

        Returns:
            The Color.gradient helper result
        """
        ...

    @overload
    def gradient(self, options: ColorGradientOptions) -> Color4:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            options: A `Color.gradient` request.

        Returns:
            The Color.gradient helper result
        """
        ...

    def gradient(self, *args: object, **kwargs: object) -> Color4:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Returns:
            The Color.gradient helper result
        """
        options = args[0] if args and isinstance(args[0], ColorGradientOptions) else ColorGradientOptions(*args, **kwargs)
        return self._api.gradient(ColorGradientRequest(**to_kwargs(options))).value

    @overload
    def gradient_channel(self, stops: List[ColorStopInput]) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            stops: The gradient stops.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, stops: List[ColorStopInput], count: Optional[int]) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            stops: The gradient stops.
            count: The sample count (default `16`).

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, stops: List[ColorStopInput], count: Optional[int], end: Optional[float]) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            stops: The gradient stops.
            count: The sample count (default `16`).
            end: The range end.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, stops: List[ColorStopInput], count: Optional[int], end: Optional[float], repeat: Optional[bool]) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            stops: The gradient stops.
            count: The sample count (default `16`).
            end: The range end.
            repeat: Whether the gradient repeats.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, stops: List[ColorStopInput], count: Optional[int], end: Optional[float], repeat: Optional[bool], space: Optional[str]) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            stops: The gradient stops.
            count: The sample count (default `16`).
            end: The range end.
            repeat: Whether the gradient repeats.
            space: The color space (default `rgb`).

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, stops: List[ColorStopInput], count: Optional[int], end: Optional[float], repeat: Optional[bool], space: Optional[str], start: Optional[float]) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            stops: The gradient stops.
            count: The sample count (default `16`).
            end: The range end.
            repeat: Whether the gradient repeats.
            space: The color space (default `rgb`).
            start: The range start.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    @overload
    def gradient_channel(self, options: ColorGradientChannelOptions) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            options: A `Color.gradientChannel` request.

        Returns:
            The Color.gradientChannel helper result
        """
        ...

    def gradient_channel(self, *args: object, **kwargs: object) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Returns:
            The Color.gradientChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorGradientChannelOptions) else ColorGradientChannelOptions(*args, **kwargs)
        return self._api.gradient_channel(ColorGradientChannelRequest(**to_kwargs(options))).value

    @overload
    def grayscale(self, color: Color4) -> Color4:
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            color: The input color.

        Returns:
            The Color.grayscale helper result
        """
        ...

    @overload
    def grayscale(self, options: ColorGrayscaleOptions) -> Color4:
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            options: A `Color.grayscale` request.

        Returns:
            The Color.grayscale helper result
        """
        ...

    def grayscale(self, *args: object, **kwargs: object) -> Color4:
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Returns:
            The Color.grayscale helper result
        """
        options = args[0] if args and isinstance(args[0], ColorGrayscaleOptions) else ColorGrayscaleOptions(*args, **kwargs)
        return self._api.grayscale(ColorGrayscaleRequest(**to_kwargs(options))).value

    @overload
    def invert(self, color: Color4) -> Color4:
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            color: The input color.

        Returns:
            The Color.invert helper result
        """
        ...

    @overload
    def invert(self, options: ColorInvertOptions) -> Color4:
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            options: A `Color.invert` request.

        Returns:
            The Color.invert helper result
        """
        ...

    def invert(self, *args: object, **kwargs: object) -> Color4:
        """Invert RGB channels while keeping alpha unchanged.

        Returns:
            The Color.invert helper result
        """
        options = args[0] if args and isinstance(args[0], ColorInvertOptions) else ColorInvertOptions(*args, **kwargs)
        return self._api.invert(ColorInvertRequest(**to_kwargs(options))).value

    @overload
    def lighten(self, amount: float, color: Color4) -> Color4:
        """Raise a color's HSL lightness by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The Color.lighten helper result
        """
        ...

    @overload
    def lighten(self, options: ColorLightenOptions) -> Color4:
        """Raise a color's HSL lightness by the given amount.

        Args:
            options: A `Color.lighten` request.

        Returns:
            The Color.lighten helper result
        """
        ...

    def lighten(self, *args: object, **kwargs: object) -> Color4:
        """Raise a color's HSL lightness by the given amount.

        Returns:
            The Color.lighten helper result
        """
        options = args[0] if args and isinstance(args[0], ColorLightenOptions) else ColorLightenOptions(*args, **kwargs)
        return self._api.lighten(ColorLightenRequest(**to_kwargs(options))).value

    @overload
    def mix(self, color: Color4, other: Color4) -> Color4:
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            color: The input color.
            other: The second color.

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, color: Color4, other: Color4, space: Optional[str]) -> Color4:
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            color: The input color.
            other: The second color.
            space: The color space (default `rgb`).

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, color: Color4, other: Color4, space: Optional[str], weight: Optional[float]) -> Color4:
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            color: The input color.
            other: The second color.
            space: The color space (default `rgb`).
            weight: The mixing weight (default `0.5`).

        Returns:
            The Color.mix helper result
        """
        ...

    @overload
    def mix(self, options: ColorMixOptions) -> Color4:
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            options: A `Color.mix` request.

        Returns:
            The Color.mix helper result
        """
        ...

    def mix(self, *args: object, **kwargs: object) -> Color4:
        """Blend two colors using a weighted mix that accounts for alpha.

        Returns:
            The Color.mix helper result
        """
        options = args[0] if args and isinstance(args[0], ColorMixOptions) else ColorMixOptions(*args, **kwargs)
        return self._api.mix(ColorMixRequest(**to_kwargs(options))).value

    @overload
    def offset(self, color: Color4, delta: List[float]) -> Color4:
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            color: The input color.
            delta: The per-component delta.

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, color: Color4, delta: List[float], space: Optional[str]) -> Color4:
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            color: The input color.
            delta: The per-component delta.
            space: The color space (default `rgb`).

        Returns:
            The Color.offset helper result
        """
        ...

    @overload
    def offset(self, options: ColorOffsetOptions) -> Color4:
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            options: A `Color.offset` request.

        Returns:
            The Color.offset helper result
        """
        ...

    def offset(self, *args: object, **kwargs: object) -> Color4:
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Returns:
            The Color.offset helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOffsetOptions) else ColorOffsetOptions(*args, **kwargs)
        return self._api.offset(ColorOffsetRequest(**to_kwargs(options))).value

    @overload
    def offset_channel(self, channel: Channel2d, delta: List[float]) -> Channel2d:
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            channel: The color keyframe channel.
            delta: The per-component delta.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, channel: Channel2d, delta: List[float], space: Optional[str]) -> Channel2d:
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            channel: The color keyframe channel.
            delta: The per-component delta.
            space: The color space (default `rgb`).

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    @overload
    def offset_channel(self, options: ColorOffsetChannelOptions) -> Channel2d:
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            options: A `Color.offsetChannel` request.

        Returns:
            The Color.offsetChannel helper result
        """
        ...

    def offset_channel(self, *args: object, **kwargs: object) -> Channel2d:
        """Offset every keyframe in a color channel by a per-component delta.

        Returns:
            The Color.offsetChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOffsetChannelOptions) else ColorOffsetChannelOptions(*args, **kwargs)
        return self._api.offset_channel(ColorOffsetChannelRequest(**to_kwargs(options))).value

    @overload
    def opacify(self, amount: float, color: Color4) -> Color4:
        """Increase a color's alpha channel by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The Color.opacify helper result
        """
        ...

    @overload
    def opacify(self, options: ColorOpacifyOptions) -> Color4:
        """Increase a color's alpha channel by the given amount.

        Args:
            options: A `Color.opacify` request.

        Returns:
            The Color.opacify helper result
        """
        ...

    def opacify(self, *args: object, **kwargs: object) -> Color4:
        """Increase a color's alpha channel by the given amount.

        Returns:
            The Color.opacify helper result
        """
        options = args[0] if args and isinstance(args[0], ColorOpacifyOptions) else ColorOpacifyOptions(*args, **kwargs)
        return self._api.opacify(ColorOpacifyRequest(**to_kwargs(options))).value

    @overload
    def randomize(self, color: Color4) -> Color4:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            color: The input color.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, color: Color4, max: Optional[List[float]]) -> Color4:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            color: The input color.
            max: The maximum component offset.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, color: Color4, max: Optional[List[float]], min: Optional[List[float]]) -> Color4:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            color: The input color.
            max: The maximum component offset.
            min: The minimum component offset.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, color: Color4, max: Optional[List[float]], min: Optional[List[float]], seed: Optional[int]) -> Color4:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            color: The input color.
            max: The maximum component offset.
            min: The minimum component offset.
            seed: The deterministic randomization seed.

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, color: Color4, max: Optional[List[float]], min: Optional[List[float]], seed: Optional[int], space: Optional[str]) -> Color4:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            color: The input color.
            max: The maximum component offset.
            min: The minimum component offset.
            seed: The deterministic randomization seed.
            space: The color space (default `rgb`).

        Returns:
            The Color.randomize helper result
        """
        ...

    @overload
    def randomize(self, options: ColorRandomizeOptions) -> Color4:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            options: A `Color.randomize` request.

        Returns:
            The Color.randomize helper result
        """
        ...

    def randomize(self, *args: object, **kwargs: object) -> Color4:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Returns:
            The Color.randomize helper result
        """
        options = args[0] if args and isinstance(args[0], ColorRandomizeOptions) else ColorRandomizeOptions(*args, **kwargs)
        return self._api.randomize(ColorRandomizeRequest(**to_kwargs(options))).value

    @overload
    def randomize_channel(self, channel: Channel2d) -> Channel2d:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            channel: The color keyframe channel.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, channel: Channel2d, max: Optional[List[float]]) -> Channel2d:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            channel: The color keyframe channel.
            max: The maximum component offset.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, channel: Channel2d, max: Optional[List[float]], min: Optional[List[float]]) -> Channel2d:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            channel: The color keyframe channel.
            max: The maximum component offset.
            min: The minimum component offset.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, channel: Channel2d, max: Optional[List[float]], min: Optional[List[float]], seed: Optional[int]) -> Channel2d:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            channel: The color keyframe channel.
            max: The maximum component offset.
            min: The minimum component offset.
            seed: The deterministic randomization seed.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, channel: Channel2d, max: Optional[List[float]], min: Optional[List[float]], seed: Optional[int], space: Optional[str]) -> Channel2d:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            channel: The color keyframe channel.
            max: The maximum component offset.
            min: The minimum component offset.
            seed: The deterministic randomization seed.
            space: The color space (default `rgb`).

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    @overload
    def randomize_channel(self, options: ColorRandomizeChannelOptions) -> Channel2d:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            options: A `Color.randomizeChannel` request.

        Returns:
            The Color.randomizeChannel helper result
        """
        ...

    def randomize_channel(self, *args: object, **kwargs: object) -> Channel2d:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Returns:
            The Color.randomizeChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorRandomizeChannelOptions) else ColorRandomizeChannelOptions(*args, **kwargs)
        return self._api.randomize_channel(ColorRandomizeChannelRequest(**to_kwargs(options))).value

    @overload
    def rotate_hue(self, color: Color4, degrees: float) -> Color4:
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            color: The input color.
            degrees: The hue rotation in degrees.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    @overload
    def rotate_hue(self, options: ColorRotateHueOptions) -> Color4:
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            options: A `Color.rotateHue` request.

        Returns:
            The Color.rotateHue helper result
        """
        ...

    def rotate_hue(self, *args: object, **kwargs: object) -> Color4:
        """Rotate a color's HSL hue by the given angle in degrees.

        Returns:
            The Color.rotateHue helper result
        """
        options = args[0] if args and isinstance(args[0], ColorRotateHueOptions) else ColorRotateHueOptions(*args, **kwargs)
        return self._api.rotate_hue(ColorRotateHueRequest(**to_kwargs(options))).value

    @overload
    def saturate(self, amount: float, color: Color4) -> Color4:
        """Raise a color's HSL saturation by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The Color.saturate helper result
        """
        ...

    @overload
    def saturate(self, options: ColorSaturateOptions) -> Color4:
        """Raise a color's HSL saturation by the given amount.

        Args:
            options: A `Color.saturate` request.

        Returns:
            The Color.saturate helper result
        """
        ...

    def saturate(self, *args: object, **kwargs: object) -> Color4:
        """Raise a color's HSL saturation by the given amount.

        Returns:
            The Color.saturate helper result
        """
        options = args[0] if args and isinstance(args[0], ColorSaturateOptions) else ColorSaturateOptions(*args, **kwargs)
        return self._api.saturate(ColorSaturateRequest(**to_kwargs(options))).value

    @overload
    def scale(self, color: Color4, factor: List[float]) -> Color4:
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            color: The input color.
            factor: The per-component factor.

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, color: Color4, factor: List[float], space: Optional[str]) -> Color4:
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            color: The input color.
            factor: The per-component factor.
            space: The color space (default `rgb`).

        Returns:
            The Color.scale helper result
        """
        ...

    @overload
    def scale(self, options: ColorScaleOptions) -> Color4:
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            options: A `Color.scale` request.

        Returns:
            The Color.scale helper result
        """
        ...

    def scale(self, *args: object, **kwargs: object) -> Color4:
        """Multiply a color's components by a per-component factor in the chosen color space.

        Returns:
            The Color.scale helper result
        """
        options = args[0] if args and isinstance(args[0], ColorScaleOptions) else ColorScaleOptions(*args, **kwargs)
        return self._api.scale(ColorScaleRequest(**to_kwargs(options))).value

    @overload
    def scale_channel(self, channel: Channel2d, factor: List[float]) -> Channel2d:
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            channel: The color keyframe channel.
            factor: The per-component factor.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, channel: Channel2d, factor: List[float], space: Optional[str]) -> Channel2d:
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            channel: The color keyframe channel.
            factor: The per-component factor.
            space: The color space (default `rgb`).

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    @overload
    def scale_channel(self, options: ColorScaleChannelOptions) -> Channel2d:
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            options: A `Color.scaleChannel` request.

        Returns:
            The Color.scaleChannel helper result
        """
        ...

    def scale_channel(self, *args: object, **kwargs: object) -> Channel2d:
        """Multiply every keyframe of a color channel by a per-component factor.

        Returns:
            The Color.scaleChannel helper result
        """
        options = args[0] if args and isinstance(args[0], ColorScaleChannelOptions) else ColorScaleChannelOptions(*args, **kwargs)
        return self._api.scale_channel(ColorScaleChannelRequest(**to_kwargs(options))).value

    @overload
    def set_component(self, color: Color4, component: int, value: float) -> Color4:
        """Replace one component of a color in the chosen color space.

        Args:
            color: The input color.
            component: The component index.
            value: The new component value.

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, color: Color4, component: int, value: float, space: Optional[str]) -> Color4:
        """Replace one component of a color in the chosen color space.

        Args:
            color: The input color.
            component: The component index.
            value: The new component value.
            space: The color space (default `rgb`).

        Returns:
            The Color.setComponent helper result
        """
        ...

    @overload
    def set_component(self, options: ColorSetComponentOptions) -> Color4:
        """Replace one component of a color in the chosen color space.

        Args:
            options: A `Color.setComponent` request.

        Returns:
            The Color.setComponent helper result
        """
        ...

    def set_component(self, *args: object, **kwargs: object) -> Color4:
        """Replace one component of a color in the chosen color space.

        Returns:
            The Color.setComponent helper result
        """
        options = args[0] if args and isinstance(args[0], ColorSetComponentOptions) else ColorSetComponentOptions(*args, **kwargs)
        return self._api.set_component(ColorSetComponentRequest(**to_kwargs(options))).value

    @overload
    def shade(self, color: Color4) -> Color4:
        """Mix a color toward black by the given weight.

        Args:
            color: The input color.

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, color: Color4, space: Optional[str]) -> Color4:
        """Mix a color toward black by the given weight.

        Args:
            color: The input color.
            space: The color space (default `rgb`).

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, color: Color4, space: Optional[str], weight: Optional[float]) -> Color4:
        """Mix a color toward black by the given weight.

        Args:
            color: The input color.
            space: The color space (default `rgb`).
            weight: The shade weight (default `0.5`).

        Returns:
            The Color.shade helper result
        """
        ...

    @overload
    def shade(self, options: ColorShadeOptions) -> Color4:
        """Mix a color toward black by the given weight.

        Args:
            options: A `Color.shade` request.

        Returns:
            The Color.shade helper result
        """
        ...

    def shade(self, *args: object, **kwargs: object) -> Color4:
        """Mix a color toward black by the given weight.

        Returns:
            The Color.shade helper result
        """
        options = args[0] if args and isinstance(args[0], ColorShadeOptions) else ColorShadeOptions(*args, **kwargs)
        return self._api.shade(ColorShadeRequest(**to_kwargs(options))).value

    @overload
    def tint(self, color: Color4) -> Color4:
        """Mix a color toward white by the given weight.

        Args:
            color: The input color.

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, color: Color4, space: Optional[str]) -> Color4:
        """Mix a color toward white by the given weight.

        Args:
            color: The input color.
            space: The color space (default `rgb`).

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, color: Color4, space: Optional[str], weight: Optional[float]) -> Color4:
        """Mix a color toward white by the given weight.

        Args:
            color: The input color.
            space: The color space (default `rgb`).
            weight: The tint weight (default `0.5`).

        Returns:
            The Color.tint helper result
        """
        ...

    @overload
    def tint(self, options: ColorTintOptions) -> Color4:
        """Mix a color toward white by the given weight.

        Args:
            options: A `Color.tint` request.

        Returns:
            The Color.tint helper result
        """
        ...

    def tint(self, *args: object, **kwargs: object) -> Color4:
        """Mix a color toward white by the given weight.

        Returns:
            The Color.tint helper result
        """
        options = args[0] if args and isinstance(args[0], ColorTintOptions) else ColorTintOptions(*args, **kwargs)
        return self._api.tint(ColorTintRequest(**to_kwargs(options))).value

    @overload
    def to_space(self, color: Color4) -> List[float]:
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            color: The input color.

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, color: Color4, space: Optional[str]) -> List[float]:
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            color: The input color.
            space: The color space (default `rgb`).

        Returns:
            The Color.toSpace helper result
        """
        ...

    @overload
    def to_space(self, options: ColorToSpaceOptions) -> List[float]:
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            options: A `Color.toSpace` request.

        Returns:
            The Color.toSpace helper result
        """
        ...

    def to_space(self, *args: object, **kwargs: object) -> List[float]:
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Returns:
            The Color.toSpace helper result
        """
        options = args[0] if args and isinstance(args[0], ColorToSpaceOptions) else ColorToSpaceOptions(*args, **kwargs)
        return self._api.to_space(ColorToSpaceRequest(**to_kwargs(options))).value

    @overload
    def transparentize(self, amount: float, color: Color4) -> Color4:
        """Decrease a color's alpha channel by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The Color.transparentize helper result
        """
        ...

    @overload
    def transparentize(self, options: ColorTransparentizeOptions) -> Color4:
        """Decrease a color's alpha channel by the given amount.

        Args:
            options: A `Color.transparentize` request.

        Returns:
            The Color.transparentize helper result
        """
        ...

    def transparentize(self, *args: object, **kwargs: object) -> Color4:
        """Decrease a color's alpha channel by the given amount.

        Returns:
            The Color.transparentize helper result
        """
        options = args[0] if args and isinstance(args[0], ColorTransparentizeOptions) else ColorTransparentizeOptions(*args, **kwargs)
        return self._api.transparentize(ColorTransparentizeRequest(**to_kwargs(options))).value

    @overload
    def with_alpha(self, alpha: float, color: Color4) -> Color4:
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            color: The input color.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    @overload
    def with_alpha(self, options: ColorWithAlphaOptions) -> Color4:
        """Return a color with its alpha channel set to the given value.

        Args:
            options: A `Color.withAlpha` request.

        Returns:
            The Color.withAlpha helper result
        """
        ...

    def with_alpha(self, *args: object, **kwargs: object) -> Color4:
        """Return a color with its alpha channel set to the given value.

        Returns:
            The Color.withAlpha helper result
        """
        options = args[0] if args and isinstance(args[0], ColorWithAlphaOptions) else ColorWithAlphaOptions(*args, **kwargs)
        return self._api.with_alpha(ColorWithAlphaRequest(**to_kwargs(options))).value
