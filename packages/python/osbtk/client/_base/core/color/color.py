from __future__ import annotations

from abc import ABC, abstractmethod

from osbtk.api.color.color_api import ColorAPI
from osbtk.models.keyframe.channel2d import Channel2d
from osbtk.models.color.color4 import Color4
from osbtk.models.api.color.color_adjust_hue_request import ColorAdjustHueRequest
from osbtk.models.api.color.color_apply_channel_request import ColorApplyChannelRequest
from osbtk.models.color.color_apply_op import ColorApplyOp
from osbtk.models.api.color.color_apply_request import ColorApplyRequest
from osbtk.models.api.color.color_complement_request import ColorComplementRequest
from osbtk.models.api.color.color_darken_request import ColorDarkenRequest
from osbtk.models.api.color.color_desaturate_request import ColorDesaturateRequest
from osbtk.models.api.color.color_fade_in_request import ColorFadeInRequest
from osbtk.models.api.color.color_fade_out_request import ColorFadeOutRequest
from osbtk.models.api.color.color_fade_request import ColorFadeRequest
from osbtk.models.api.color.color_from_space_request import ColorFromSpaceRequest
from osbtk.models.api.color.color_gradient_channel_request import ColorGradientChannelRequest
from osbtk.models.api.color.color_gradient_request import ColorGradientRequest
from osbtk.models.api.color.color_grayscale_request import ColorGrayscaleRequest
from osbtk.models.api.color.color_invert_request import ColorInvertRequest
from osbtk.models.api.color.color_lighten_request import ColorLightenRequest
from osbtk.models.api.color.color_mix_request import ColorMixRequest
from osbtk.models.api.color.color_offset_channel_request import ColorOffsetChannelRequest
from osbtk.models.api.color.color_offset_request import ColorOffsetRequest
from osbtk.models.api.color.color_opacify_request import ColorOpacifyRequest
from osbtk.models.api.color.color_randomize_channel_request import ColorRandomizeChannelRequest
from osbtk.models.api.color.color_randomize_request import ColorRandomizeRequest
from osbtk.models.api.color.color_rotate_hue_request import ColorRotateHueRequest
from osbtk.models.api.color.color_saturate_request import ColorSaturateRequest
from osbtk.models.api.color.color_scale_channel_request import ColorScaleChannelRequest
from osbtk.models.api.color.color_scale_request import ColorScaleRequest
from osbtk.models.api.color.color_set_component_request import ColorSetComponentRequest
from osbtk.models.api.color.color_shade_request import ColorShadeRequest
from osbtk.models.color.color_space import ColorSpace
from osbtk.models.color.color_stop import ColorStop
from osbtk.models.api.color.color_tint_request import ColorTintRequest
from osbtk.models.api.color.color_to_space_request import ColorToSpaceRequest
from osbtk.models.api.color.color_transparentize_request import ColorTransparentizeRequest
from osbtk.models.api.color.color_with_alpha_request import ColorWithAlphaRequest
from osbtk.models.api.core.helper_request import HelperRequest
from osbtk.models.core.vector4 import Vector4
from osbtk.client.options import ColorAdjustHueOptions, ColorApplyChannelOptions, ColorApplyOptions, ColorComplementOptions, ColorDarkenOptions, ColorDesaturateOptions, ColorFadeInOptions, ColorFadeOptions, ColorFadeOutOptions, ColorFromSpaceOptions, ColorGradientChannelOptions, ColorGradientOptions, ColorGrayscaleOptions, ColorInvertOptions, ColorLightenOptions, ColorMixOptions, ColorOffsetChannelOptions, ColorOffsetOptions, ColorOpacifyOptions, ColorRandomizeChannelOptions, ColorRandomizeOptions, ColorRotateHueOptions, ColorSaturateOptions, ColorScaleChannelOptions, ColorScaleOptions, ColorSetComponentOptions, ColorShadeOptions, ColorTintOptions, ColorToSpaceOptions, ColorTransparentizeOptions, ColorWithAlphaOptions, HelperOptions, to_kwargs
from typing import Any, Dict, List, Optional, Union
from typing import overload


class Color(ABC):
    """The stateless osb_client `Color` base client."""

    @classmethod
    @abstractmethod
    def _configuration(cls) -> Any:
        """Returns the stateless native bridge configuration resolved by the superset."""
        raise RuntimeError("osb_client `Color` must be bound to a stateless native bridge.")

    @classmethod
    def _api(cls) -> ColorAPI:
        """Returns the generated `Color` API bound to the stateless native bridge."""
        return ColorAPI(cls._configuration())

    @overload
    @classmethod
    def adjust_hue(cls, color: Color4, degrees: float) -> Color4:
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            color: The input color.
            degrees: The hue rotation in degrees.

        Returns:
            The color with its HSL hue rotated
        """
        ...

    @overload
    @classmethod
    def adjust_hue(cls, options: ColorAdjustHueOptions) -> Color4:
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            options: Rotate a color's HSL hue by the given angle in degrees.

        Returns:
            The color with its HSL hue rotated
        """
        ...

    @classmethod
    def adjust_hue(cls, *args: object, **kwargs: object) -> Color4:
        """Rotate a color's HSL hue by the given angle in degrees.

        Returns:
            The color with its HSL hue rotated
        """
        options = args[0] if args and isinstance(args[0], ColorAdjustHueOptions) else ColorAdjustHueOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).adjust_hue(ColorAdjustHueRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def apply(cls, color: Color4, op: ColorApplyOp) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.

        Returns:
            The color after applying the named operation
        """
        ...

    @overload
    @classmethod
    def apply(cls, color: Color4, op: ColorApplyOp, alpha: Optional[float]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.

        Returns:
            The color after applying the named operation
        """
        ...

    @overload
    @classmethod
    def apply(cls, color: Color4, op: ColorApplyOp, alpha: Optional[float], amount: Optional[float]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.

        Returns:
            The color after applying the named operation
        """
        ...

    @overload
    @classmethod
    def apply(cls, color: Color4, op: ColorApplyOp, alpha: Optional[float], amount: Optional[float], component: Optional[int]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.

        Returns:
            The color after applying the named operation
        """
        ...

    @overload
    @classmethod
    def apply(cls, color: Color4, op: ColorApplyOp, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.

        Returns:
            The color after applying the named operation
        """
        ...

    @overload
    @classmethod
    def apply(cls, color: Color4, op: ColorApplyOp, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The second color for `mix`.

        Returns:
            The color after applying the named operation
        """
        ...

    @overload
    @classmethod
    def apply(cls, color: Color4, op: ColorApplyOp, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4], space: Optional[ColorSpace]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The second color for `mix`.
            space: The color space.

        Returns:
            The color after applying the named operation
        """
        ...

    @overload
    @classmethod
    def apply(cls, color: Color4, op: ColorApplyOp, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4], space: Optional[ColorSpace], value: Optional[float]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The second color for `mix`.
            space: The color space.
            value: The numeric component operand for the color operation.

        Returns:
            The color after applying the named operation
        """
        ...

    @overload
    @classmethod
    def apply(cls, color: Color4, op: ColorApplyOp, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4], space: Optional[ColorSpace], value: Optional[float], weight: Optional[float]) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            color: The input color.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The second color for `mix`.
            space: The color space.
            value: The numeric component operand for the color operation.
            weight: The mixing weight.

        Returns:
            The color after applying the named operation
        """
        ...

    @overload
    @classmethod
    def apply(cls, options: ColorApplyOptions) -> Color4:
        """Apply a named color operation to a single color.

        Args:
            options: Apply a named color operation to a single color.

        Returns:
            The color after applying the named operation
        """
        ...

    @classmethod
    def apply(cls, *args: object, **kwargs: object) -> Color4:
        """Apply a named color operation to a single color.

        Returns:
            The color after applying the named operation
        """
        options = args[0] if args and isinstance(args[0], ColorApplyOptions) else ColorApplyOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).apply(ColorApplyRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def apply_channel(cls, channel: Channel2d, op: ColorApplyOp) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.

        Returns:
            The color channel after applying the named operation to every keyframe
        """
        ...

    @overload
    @classmethod
    def apply_channel(cls, channel: Channel2d, op: ColorApplyOp, alpha: Optional[float]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.

        Returns:
            The color channel after applying the named operation to every keyframe
        """
        ...

    @overload
    @classmethod
    def apply_channel(cls, channel: Channel2d, op: ColorApplyOp, alpha: Optional[float], amount: Optional[float]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.

        Returns:
            The color channel after applying the named operation to every keyframe
        """
        ...

    @overload
    @classmethod
    def apply_channel(cls, channel: Channel2d, op: ColorApplyOp, alpha: Optional[float], amount: Optional[float], component: Optional[int]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.

        Returns:
            The color channel after applying the named operation to every keyframe
        """
        ...

    @overload
    @classmethod
    def apply_channel(cls, channel: Channel2d, op: ColorApplyOp, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.

        Returns:
            The color channel after applying the named operation to every keyframe
        """
        ...

    @overload
    @classmethod
    def apply_channel(cls, channel: Channel2d, op: ColorApplyOp, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The second color for `mix`.

        Returns:
            The color channel after applying the named operation to every keyframe
        """
        ...

    @overload
    @classmethod
    def apply_channel(cls, channel: Channel2d, op: ColorApplyOp, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4], space: Optional[ColorSpace]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The second color for `mix`.
            space: The color space.

        Returns:
            The color channel after applying the named operation to every keyframe
        """
        ...

    @overload
    @classmethod
    def apply_channel(cls, channel: Channel2d, op: ColorApplyOp, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4], space: Optional[ColorSpace], value: Optional[float]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The second color for `mix`.
            space: The color space.
            value: The numeric component operand applied to each channel keyframe.

        Returns:
            The color channel after applying the named operation to every keyframe
        """
        ...

    @overload
    @classmethod
    def apply_channel(cls, channel: Channel2d, op: ColorApplyOp, alpha: Optional[float], amount: Optional[float], component: Optional[int], degrees: Optional[float], other: Optional[Color4], space: Optional[ColorSpace], value: Optional[float], weight: Optional[float]) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            channel: The color keyframe channel.
            op: The named color operation.
            alpha: The target alpha.
            amount: The operation amount.
            component: The component index.
            degrees: The hue rotation in degrees.
            other: The second color for `mix`.
            space: The color space.
            value: The numeric component operand applied to each channel keyframe.
            weight: The mixing weight.

        Returns:
            The color channel after applying the named operation to every keyframe
        """
        ...

    @overload
    @classmethod
    def apply_channel(cls, options: ColorApplyChannelOptions) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Args:
            options: Apply a named color operation to every keyframe in a color channel.

        Returns:
            The color channel after applying the named operation to every keyframe
        """
        ...

    @classmethod
    def apply_channel(cls, *args: object, **kwargs: object) -> Channel2d:
        """Apply a named color operation to every keyframe in a color channel.

        Returns:
            The color channel after applying the named operation to every keyframe
        """
        options = args[0] if args and isinstance(args[0], ColorApplyChannelOptions) else ColorApplyChannelOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).apply_channel(ColorApplyChannelRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def call(cls, name: str) -> Any:
        """Dispatch a raw color helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.

        Returns:
            The color, color channel, or component tuple returned by the invoked color helper
        """
        ...

    @overload
    @classmethod
    def call(cls, name: str, input: Optional[Any]) -> Any:
        """Dispatch a raw color helper by name.

        Args:
            name: The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
            input: The helper's input (a keyframe channel, a command list, or its parameters).

        Returns:
            The color, color channel, or component tuple returned by the invoked color helper
        """
        ...

    @overload
    @classmethod
    def call(cls, options: HelperOptions) -> Any:
        """Dispatch a raw color helper by name.

        Args:
            options: A motion-graphics helper call: a helper `name` plus its input.

        Returns:
            The color, color channel, or component tuple returned by the invoked color helper
        """
        ...

    @classmethod
    def call(cls, *args: object, **kwargs: object) -> Any:
        """Dispatch a raw color helper by name.

        Returns:
            The color, color channel, or component tuple returned by the invoked color helper
        """
        options = args[0] if args and isinstance(args[0], HelperOptions) else HelperOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).call(HelperRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def complement(cls, color: Color4) -> Color4:
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            color: The input color.

        Returns:
            The complementary color, 180 degrees around the hue wheel
        """
        ...

    @overload
    @classmethod
    def complement(cls, options: ColorComplementOptions) -> Color4:
        """Return the color with its HSL hue rotated by 180 degrees.

        Args:
            options: Return the color with its HSL hue rotated by 180 degrees.

        Returns:
            The complementary color, 180 degrees around the hue wheel
        """
        ...

    @classmethod
    def complement(cls, *args: object, **kwargs: object) -> Color4:
        """Return the color with its HSL hue rotated by 180 degrees.

        Returns:
            The complementary color, 180 degrees around the hue wheel
        """
        options = args[0] if args and isinstance(args[0], ColorComplementOptions) else ColorComplementOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).complement(ColorComplementRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def darken(cls, amount: float, color: Color4) -> Color4:
        """Reduce a color's HSL lightness by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The color with its HSL lightness reduced
        """
        ...

    @overload
    @classmethod
    def darken(cls, options: ColorDarkenOptions) -> Color4:
        """Reduce a color's HSL lightness by the given amount.

        Args:
            options: Reduce a color's HSL lightness by the given amount.

        Returns:
            The color with its HSL lightness reduced
        """
        ...

    @classmethod
    def darken(cls, *args: object, **kwargs: object) -> Color4:
        """Reduce a color's HSL lightness by the given amount.

        Returns:
            The color with its HSL lightness reduced
        """
        options = args[0] if args and isinstance(args[0], ColorDarkenOptions) else ColorDarkenOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).darken(ColorDarkenRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def desaturate(cls, amount: float, color: Color4) -> Color4:
        """Reduce a color's HSL saturation by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The color with its HSL saturation reduced
        """
        ...

    @overload
    @classmethod
    def desaturate(cls, options: ColorDesaturateOptions) -> Color4:
        """Reduce a color's HSL saturation by the given amount.

        Args:
            options: Reduce a color's HSL saturation by the given amount.

        Returns:
            The color with its HSL saturation reduced
        """
        ...

    @classmethod
    def desaturate(cls, *args: object, **kwargs: object) -> Color4:
        """Reduce a color's HSL saturation by the given amount.

        Returns:
            The color with its HSL saturation reduced
        """
        options = args[0] if args and isinstance(args[0], ColorDesaturateOptions) else ColorDesaturateOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).desaturate(ColorDesaturateRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def fade(cls, alpha: float, color: Color4) -> Color4:
        """Set a color's alpha channel to the given alpha value.

        Args:
            alpha: The target alpha.
            color: The input color.

        Returns:
            The color with alpha set to the requested value
        """
        ...

    @overload
    @classmethod
    def fade(cls, options: ColorFadeOptions) -> Color4:
        """Set a color's alpha channel to the given alpha value.

        Args:
            options: Set a color's alpha channel to the given alpha value.

        Returns:
            The color with alpha set to the requested value
        """
        ...

    @classmethod
    def fade(cls, *args: object, **kwargs: object) -> Color4:
        """Set a color's alpha channel to the given alpha value.

        Returns:
            The color with alpha set to the requested value
        """
        options = args[0] if args and isinstance(args[0], ColorFadeOptions) else ColorFadeOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).fade(ColorFadeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def fade_in(cls, amount: float, color: Color4) -> Color4:
        """Raise a color's alpha channel by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The color with raised alpha
        """
        ...

    @overload
    @classmethod
    def fade_in(cls, options: ColorFadeInOptions) -> Color4:
        """Raise a color's alpha channel by the given amount.

        Args:
            options: Raise a color's alpha channel by the given amount.

        Returns:
            The color with raised alpha
        """
        ...

    @classmethod
    def fade_in(cls, *args: object, **kwargs: object) -> Color4:
        """Raise a color's alpha channel by the given amount.

        Returns:
            The color with raised alpha
        """
        options = args[0] if args and isinstance(args[0], ColorFadeInOptions) else ColorFadeInOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).fade_in(ColorFadeInRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def fade_out(cls, amount: float, color: Color4) -> Color4:
        """Lower a color's alpha channel by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The color with lowered alpha
        """
        ...

    @overload
    @classmethod
    def fade_out(cls, options: ColorFadeOutOptions) -> Color4:
        """Lower a color's alpha channel by the given amount.

        Args:
            options: Lower a color's alpha channel by the given amount.

        Returns:
            The color with lowered alpha
        """
        ...

    @classmethod
    def fade_out(cls, *args: object, **kwargs: object) -> Color4:
        """Lower a color's alpha channel by the given amount.

        Returns:
            The color with lowered alpha
        """
        options = args[0] if args and isinstance(args[0], ColorFadeOutOptions) else ColorFadeOutOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).fade_out(ColorFadeOutRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def from_space(cls, value: Vector4) -> Color4:
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            value: The color components in the source space.

        Returns:
            The color converted from the requested color space
        """
        ...

    @overload
    @classmethod
    def from_space(cls, value: Vector4, space: Optional[ColorSpace]) -> Color4:
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            value: The color components in the source space.
            space: The color space (default `rgb`).

        Returns:
            The color converted from the requested color space
        """
        ...

    @overload
    @classmethod
    def from_space(cls, options: ColorFromSpaceOptions) -> Color4:
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Args:
            options: Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Returns:
            The color converted from the requested color space
        """
        ...

    @classmethod
    def from_space(cls, *args: object, **kwargs: object) -> Color4:
        """Convert an (x, y, z, w) tuple from the chosen color space back to a color.

        Returns:
            The color converted from the requested color space
        """
        options = args[0] if args and isinstance(args[0], ColorFromSpaceOptions) else ColorFromSpaceOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).from_space(ColorFromSpaceRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def gradient(cls, stops: List[ColorStop], t: float) -> Color4:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            stops: The gradient stops.
            t: The sample time.

        Returns:
            The color sampled from the gradient at the requested time
        """
        ...

    @overload
    @classmethod
    def gradient(cls, stops: List[ColorStop], t: float, repeat: Optional[bool]) -> Color4:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            stops: The gradient stops.
            t: The sample time.
            repeat: Whether the gradient repeats.

        Returns:
            The color sampled from the gradient at the requested time
        """
        ...

    @overload
    @classmethod
    def gradient(cls, stops: List[ColorStop], t: float, repeat: Optional[bool], space: Optional[ColorSpace]) -> Color4:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            stops: The gradient stops.
            t: The sample time.
            repeat: Whether the gradient repeats.
            space: The color space (default `rgb`).

        Returns:
            The color sampled from the gradient at the requested time
        """
        ...

    @overload
    @classmethod
    def gradient(cls, options: ColorGradientOptions) -> Color4:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Args:
            options: Sample a multi-stop gradient at a normalized time in the chosen color space.

        Returns:
            The color sampled from the gradient at the requested time
        """
        ...

    @classmethod
    def gradient(cls, *args: object, **kwargs: object) -> Color4:
        """Sample a multi-stop gradient at a normalized time in the chosen color space.

        Returns:
            The color sampled from the gradient at the requested time
        """
        options = args[0] if args and isinstance(args[0], ColorGradientOptions) else ColorGradientOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).gradient(ColorGradientRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def gradient_channel(cls, stops: List[ColorStop]) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            stops: The gradient stops.

        Returns:
            The color channel sampled from the gradient over the requested range
        """
        ...

    @overload
    @classmethod
    def gradient_channel(cls, stops: List[ColorStop], count: Optional[int]) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            stops: The gradient stops.
            count: The sample count (default `16`).

        Returns:
            The color channel sampled from the gradient over the requested range
        """
        ...

    @overload
    @classmethod
    def gradient_channel(cls, stops: List[ColorStop], count: Optional[int], end: Optional[float]) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            stops: The gradient stops.
            count: The sample count (default `16`).
            end: The range end.

        Returns:
            The color channel sampled from the gradient over the requested range
        """
        ...

    @overload
    @classmethod
    def gradient_channel(cls, stops: List[ColorStop], count: Optional[int], end: Optional[float], repeat: Optional[bool]) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            stops: The gradient stops.
            count: The sample count (default `16`).
            end: The range end.
            repeat: Whether the gradient repeats.

        Returns:
            The color channel sampled from the gradient over the requested range
        """
        ...

    @overload
    @classmethod
    def gradient_channel(cls, stops: List[ColorStop], count: Optional[int], end: Optional[float], repeat: Optional[bool], space: Optional[ColorSpace]) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            stops: The gradient stops.
            count: The sample count (default `16`).
            end: The range end.
            repeat: Whether the gradient repeats.
            space: The color space (default `rgb`).

        Returns:
            The color channel sampled from the gradient over the requested range
        """
        ...

    @overload
    @classmethod
    def gradient_channel(cls, stops: List[ColorStop], count: Optional[int], end: Optional[float], repeat: Optional[bool], space: Optional[ColorSpace], start: Optional[float]) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            stops: The gradient stops.
            count: The sample count (default `16`).
            end: The range end.
            repeat: Whether the gradient repeats.
            space: The color space (default `rgb`).
            start: The range start.

        Returns:
            The color channel sampled from the gradient over the requested range
        """
        ...

    @overload
    @classmethod
    def gradient_channel(cls, options: ColorGradientChannelOptions) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Args:
            options: Build a color keyframe channel by sampling a gradient across a time range.

        Returns:
            The color channel sampled from the gradient over the requested range
        """
        ...

    @classmethod
    def gradient_channel(cls, *args: object, **kwargs: object) -> Channel2d:
        """Build a color keyframe channel by sampling a gradient across a time range.

        Returns:
            The color channel sampled from the gradient over the requested range
        """
        options = args[0] if args and isinstance(args[0], ColorGradientChannelOptions) else ColorGradientChannelOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).gradient_channel(ColorGradientChannelRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def grayscale(cls, color: Color4) -> Color4:
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            color: The input color.

        Returns:
            The color with HSL saturation removed
        """
        ...

    @overload
    @classmethod
    def grayscale(cls, options: ColorGrayscaleOptions) -> Color4:
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Args:
            options: Drop HSL saturation to zero while preserving lightness and alpha.

        Returns:
            The color with HSL saturation removed
        """
        ...

    @classmethod
    def grayscale(cls, *args: object, **kwargs: object) -> Color4:
        """Drop HSL saturation to zero while preserving lightness and alpha.

        Returns:
            The color with HSL saturation removed
        """
        options = args[0] if args and isinstance(args[0], ColorGrayscaleOptions) else ColorGrayscaleOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).grayscale(ColorGrayscaleRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def invert(cls, color: Color4) -> Color4:
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            color: The input color.

        Returns:
            The color with RGB channels inverted
        """
        ...

    @overload
    @classmethod
    def invert(cls, options: ColorInvertOptions) -> Color4:
        """Invert RGB channels while keeping alpha unchanged.

        Args:
            options: Invert RGB channels while keeping alpha unchanged.

        Returns:
            The color with RGB channels inverted
        """
        ...

    @classmethod
    def invert(cls, *args: object, **kwargs: object) -> Color4:
        """Invert RGB channels while keeping alpha unchanged.

        Returns:
            The color with RGB channels inverted
        """
        options = args[0] if args and isinstance(args[0], ColorInvertOptions) else ColorInvertOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).invert(ColorInvertRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def lighten(cls, amount: float, color: Color4) -> Color4:
        """Raise a color's HSL lightness by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The color with its HSL lightness raised
        """
        ...

    @overload
    @classmethod
    def lighten(cls, options: ColorLightenOptions) -> Color4:
        """Raise a color's HSL lightness by the given amount.

        Args:
            options: Raise a color's HSL lightness by the given amount.

        Returns:
            The color with its HSL lightness raised
        """
        ...

    @classmethod
    def lighten(cls, *args: object, **kwargs: object) -> Color4:
        """Raise a color's HSL lightness by the given amount.

        Returns:
            The color with its HSL lightness raised
        """
        options = args[0] if args and isinstance(args[0], ColorLightenOptions) else ColorLightenOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).lighten(ColorLightenRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def mix(cls, color: Color4, other: Color4) -> Color4:
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            color: The input color.
            other: The second color.

        Returns:
            The blended color
        """
        ...

    @overload
    @classmethod
    def mix(cls, color: Color4, other: Color4, space: Optional[ColorSpace]) -> Color4:
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            color: The input color.
            other: The second color.
            space: The color space (default `rgb`).

        Returns:
            The blended color
        """
        ...

    @overload
    @classmethod
    def mix(cls, color: Color4, other: Color4, space: Optional[ColorSpace], weight: Optional[float]) -> Color4:
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            color: The input color.
            other: The second color.
            space: The color space (default `rgb`).
            weight: The mixing weight (default `0.5`).

        Returns:
            The blended color
        """
        ...

    @overload
    @classmethod
    def mix(cls, options: ColorMixOptions) -> Color4:
        """Blend two colors using a weighted mix that accounts for alpha.

        Args:
            options: Blend two colors using a weighted mix that accounts for alpha.

        Returns:
            The blended color
        """
        ...

    @classmethod
    def mix(cls, *args: object, **kwargs: object) -> Color4:
        """Blend two colors using a weighted mix that accounts for alpha.

        Returns:
            The blended color
        """
        options = args[0] if args and isinstance(args[0], ColorMixOptions) else ColorMixOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).mix(ColorMixRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def offset(cls, color: Color4, delta: Vector4) -> Color4:
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            color: The input color.
            delta: The per-component delta.

        Returns:
            The color with the component delta applied
        """
        ...

    @overload
    @classmethod
    def offset(cls, color: Color4, delta: Vector4, space: Optional[ColorSpace]) -> Color4:
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            color: The input color.
            delta: The per-component delta.
            space: The color space (default `rgb`).

        Returns:
            The color with the component delta applied
        """
        ...

    @overload
    @classmethod
    def offset(cls, options: ColorOffsetOptions) -> Color4:
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Args:
            options: Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Returns:
            The color with the component delta applied
        """
        ...

    @classmethod
    def offset(cls, *args: object, **kwargs: object) -> Color4:
        """Add a per-component (x, y, z, w) delta to a color in the chosen color space.

        Returns:
            The color with the component delta applied
        """
        options = args[0] if args and isinstance(args[0], ColorOffsetOptions) else ColorOffsetOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).offset(ColorOffsetRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def offset_channel(cls, channel: Channel2d, delta: Vector4) -> Channel2d:
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            channel: The color keyframe channel.
            delta: The per-component delta.

        Returns:
            The color channel with the delta applied to every keyframe
        """
        ...

    @overload
    @classmethod
    def offset_channel(cls, channel: Channel2d, delta: Vector4, space: Optional[ColorSpace]) -> Channel2d:
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            channel: The color keyframe channel.
            delta: The per-component delta.
            space: The color space (default `rgb`).

        Returns:
            The color channel with the delta applied to every keyframe
        """
        ...

    @overload
    @classmethod
    def offset_channel(cls, options: ColorOffsetChannelOptions) -> Channel2d:
        """Offset every keyframe in a color channel by a per-component delta.

        Args:
            options: Offset every keyframe in a color channel by a per-component delta.

        Returns:
            The color channel with the delta applied to every keyframe
        """
        ...

    @classmethod
    def offset_channel(cls, *args: object, **kwargs: object) -> Channel2d:
        """Offset every keyframe in a color channel by a per-component delta.

        Returns:
            The color channel with the delta applied to every keyframe
        """
        options = args[0] if args and isinstance(args[0], ColorOffsetChannelOptions) else ColorOffsetChannelOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).offset_channel(ColorOffsetChannelRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def opacify(cls, amount: float, color: Color4) -> Color4:
        """Increase a color's alpha channel by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The color with increased alpha
        """
        ...

    @overload
    @classmethod
    def opacify(cls, options: ColorOpacifyOptions) -> Color4:
        """Increase a color's alpha channel by the given amount.

        Args:
            options: Increase a color's alpha channel by the given amount.

        Returns:
            The color with increased alpha
        """
        ...

    @classmethod
    def opacify(cls, *args: object, **kwargs: object) -> Color4:
        """Increase a color's alpha channel by the given amount.

        Returns:
            The color with increased alpha
        """
        options = args[0] if args and isinstance(args[0], ColorOpacifyOptions) else ColorOpacifyOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).opacify(ColorOpacifyRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def randomize(cls, color: Color4) -> Color4:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            color: The input color.

        Returns:
            The color with seeded jitter applied
        """
        ...

    @overload
    @classmethod
    def randomize(cls, color: Color4, max: Optional[Vector4]) -> Color4:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            color: The input color.
            max: The maximum component offset.

        Returns:
            The color with seeded jitter applied
        """
        ...

    @overload
    @classmethod
    def randomize(cls, color: Color4, max: Optional[Vector4], min: Optional[Vector4]) -> Color4:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            color: The input color.
            max: The maximum component offset.
            min: The minimum component offset.

        Returns:
            The color with seeded jitter applied
        """
        ...

    @overload
    @classmethod
    def randomize(cls, color: Color4, max: Optional[Vector4], min: Optional[Vector4], seed: Optional[int]) -> Color4:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            color: The input color.
            max: The maximum component offset.
            min: The minimum component offset.
            seed: The deterministic randomization seed.

        Returns:
            The color with seeded jitter applied
        """
        ...

    @overload
    @classmethod
    def randomize(cls, color: Color4, max: Optional[Vector4], min: Optional[Vector4], seed: Optional[int], space: Optional[ColorSpace]) -> Color4:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            color: The input color.
            max: The maximum component offset.
            min: The minimum component offset.
            seed: The deterministic randomization seed.
            space: The color space (default `rgb`).

        Returns:
            The color with seeded jitter applied
        """
        ...

    @overload
    @classmethod
    def randomize(cls, options: ColorRandomizeOptions) -> Color4:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Args:
            options: Jitter a color's components within seeded per-component ranges in the chosen space.

        Returns:
            The color with seeded jitter applied
        """
        ...

    @classmethod
    def randomize(cls, *args: object, **kwargs: object) -> Color4:
        """Jitter a color's components within seeded per-component ranges in the chosen space.

        Returns:
            The color with seeded jitter applied
        """
        options = args[0] if args and isinstance(args[0], ColorRandomizeOptions) else ColorRandomizeOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).randomize(ColorRandomizeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def randomize_channel(cls, channel: Channel2d) -> Channel2d:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            channel: The color keyframe channel.

        Returns:
            The color channel with seeded jitter applied to every keyframe
        """
        ...

    @overload
    @classmethod
    def randomize_channel(cls, channel: Channel2d, max: Optional[Vector4]) -> Channel2d:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            channel: The color keyframe channel.
            max: The maximum component offset.

        Returns:
            The color channel with seeded jitter applied to every keyframe
        """
        ...

    @overload
    @classmethod
    def randomize_channel(cls, channel: Channel2d, max: Optional[Vector4], min: Optional[Vector4]) -> Channel2d:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            channel: The color keyframe channel.
            max: The maximum component offset.
            min: The minimum component offset.

        Returns:
            The color channel with seeded jitter applied to every keyframe
        """
        ...

    @overload
    @classmethod
    def randomize_channel(cls, channel: Channel2d, max: Optional[Vector4], min: Optional[Vector4], seed: Optional[int]) -> Channel2d:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            channel: The color keyframe channel.
            max: The maximum component offset.
            min: The minimum component offset.
            seed: The deterministic randomization seed.

        Returns:
            The color channel with seeded jitter applied to every keyframe
        """
        ...

    @overload
    @classmethod
    def randomize_channel(cls, channel: Channel2d, max: Optional[Vector4], min: Optional[Vector4], seed: Optional[int], space: Optional[ColorSpace]) -> Channel2d:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            channel: The color keyframe channel.
            max: The maximum component offset.
            min: The minimum component offset.
            seed: The deterministic randomization seed.
            space: The color space (default `rgb`).

        Returns:
            The color channel with seeded jitter applied to every keyframe
        """
        ...

    @overload
    @classmethod
    def randomize_channel(cls, options: ColorRandomizeChannelOptions) -> Channel2d:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Args:
            options: Jitter every keyframe of a color channel within seeded per-component ranges.

        Returns:
            The color channel with seeded jitter applied to every keyframe
        """
        ...

    @classmethod
    def randomize_channel(cls, *args: object, **kwargs: object) -> Channel2d:
        """Jitter every keyframe of a color channel within seeded per-component ranges.

        Returns:
            The color channel with seeded jitter applied to every keyframe
        """
        options = args[0] if args and isinstance(args[0], ColorRandomizeChannelOptions) else ColorRandomizeChannelOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).randomize_channel(ColorRandomizeChannelRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def rotate_hue(cls, color: Color4, degrees: float) -> Color4:
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            color: The input color.
            degrees: The hue rotation in degrees.

        Returns:
            The color with its HSL hue rotated
        """
        ...

    @overload
    @classmethod
    def rotate_hue(cls, options: ColorRotateHueOptions) -> Color4:
        """Rotate a color's HSL hue by the given angle in degrees.

        Args:
            options: Rotate a color's HSL hue by the given angle in degrees.

        Returns:
            The color with its HSL hue rotated
        """
        ...

    @classmethod
    def rotate_hue(cls, *args: object, **kwargs: object) -> Color4:
        """Rotate a color's HSL hue by the given angle in degrees.

        Returns:
            The color with its HSL hue rotated
        """
        options = args[0] if args and isinstance(args[0], ColorRotateHueOptions) else ColorRotateHueOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).rotate_hue(ColorRotateHueRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def saturate(cls, amount: float, color: Color4) -> Color4:
        """Raise a color's HSL saturation by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The color with its HSL saturation raised
        """
        ...

    @overload
    @classmethod
    def saturate(cls, options: ColorSaturateOptions) -> Color4:
        """Raise a color's HSL saturation by the given amount.

        Args:
            options: Raise a color's HSL saturation by the given amount.

        Returns:
            The color with its HSL saturation raised
        """
        ...

    @classmethod
    def saturate(cls, *args: object, **kwargs: object) -> Color4:
        """Raise a color's HSL saturation by the given amount.

        Returns:
            The color with its HSL saturation raised
        """
        options = args[0] if args and isinstance(args[0], ColorSaturateOptions) else ColorSaturateOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).saturate(ColorSaturateRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def scale(cls, color: Color4, factor: Vector4) -> Color4:
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            color: The input color.
            factor: The per-component factor.

        Returns:
            The color with the component factors applied
        """
        ...

    @overload
    @classmethod
    def scale(cls, color: Color4, factor: Vector4, space: Optional[ColorSpace]) -> Color4:
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            color: The input color.
            factor: The per-component factor.
            space: The color space (default `rgb`).

        Returns:
            The color with the component factors applied
        """
        ...

    @overload
    @classmethod
    def scale(cls, options: ColorScaleOptions) -> Color4:
        """Multiply a color's components by a per-component factor in the chosen color space.

        Args:
            options: Multiply a color's components by a per-component factor in the chosen color space.

        Returns:
            The color with the component factors applied
        """
        ...

    @classmethod
    def scale(cls, *args: object, **kwargs: object) -> Color4:
        """Multiply a color's components by a per-component factor in the chosen color space.

        Returns:
            The color with the component factors applied
        """
        options = args[0] if args and isinstance(args[0], ColorScaleOptions) else ColorScaleOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).scale(ColorScaleRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def scale_channel(cls, channel: Channel2d, factor: Vector4) -> Channel2d:
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            channel: The color keyframe channel.
            factor: The per-component factor.

        Returns:
            The color channel with the factors applied to every keyframe
        """
        ...

    @overload
    @classmethod
    def scale_channel(cls, channel: Channel2d, factor: Vector4, space: Optional[ColorSpace]) -> Channel2d:
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            channel: The color keyframe channel.
            factor: The per-component factor.
            space: The color space (default `rgb`).

        Returns:
            The color channel with the factors applied to every keyframe
        """
        ...

    @overload
    @classmethod
    def scale_channel(cls, options: ColorScaleChannelOptions) -> Channel2d:
        """Multiply every keyframe of a color channel by a per-component factor.

        Args:
            options: Multiply every keyframe of a color channel by a per-component factor.

        Returns:
            The color channel with the factors applied to every keyframe
        """
        ...

    @classmethod
    def scale_channel(cls, *args: object, **kwargs: object) -> Channel2d:
        """Multiply every keyframe of a color channel by a per-component factor.

        Returns:
            The color channel with the factors applied to every keyframe
        """
        options = args[0] if args and isinstance(args[0], ColorScaleChannelOptions) else ColorScaleChannelOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).scale_channel(ColorScaleChannelRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def set_component(cls, color: Color4, component: int, value: float) -> Color4:
        """Replace one component of a color in the chosen color space.

        Args:
            color: The input color.
            component: The component index.
            value: The new component value.

        Returns:
            The color with the selected component replaced
        """
        ...

    @overload
    @classmethod
    def set_component(cls, color: Color4, component: int, value: float, space: Optional[ColorSpace]) -> Color4:
        """Replace one component of a color in the chosen color space.

        Args:
            color: The input color.
            component: The component index.
            value: The new component value.
            space: The color space (default `rgb`).

        Returns:
            The color with the selected component replaced
        """
        ...

    @overload
    @classmethod
    def set_component(cls, options: ColorSetComponentOptions) -> Color4:
        """Replace one component of a color in the chosen color space.

        Args:
            options: Replace one component of a color in the chosen color space.

        Returns:
            The color with the selected component replaced
        """
        ...

    @classmethod
    def set_component(cls, *args: object, **kwargs: object) -> Color4:
        """Replace one component of a color in the chosen color space.

        Returns:
            The color with the selected component replaced
        """
        options = args[0] if args and isinstance(args[0], ColorSetComponentOptions) else ColorSetComponentOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).set_component(ColorSetComponentRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def shade(cls, color: Color4) -> Color4:
        """Mix a color toward black by the given weight.

        Args:
            color: The input color.

        Returns:
            The color mixed toward black
        """
        ...

    @overload
    @classmethod
    def shade(cls, color: Color4, space: Optional[ColorSpace]) -> Color4:
        """Mix a color toward black by the given weight.

        Args:
            color: The input color.
            space: The color space (default `rgb`).

        Returns:
            The color mixed toward black
        """
        ...

    @overload
    @classmethod
    def shade(cls, color: Color4, space: Optional[ColorSpace], weight: Optional[float]) -> Color4:
        """Mix a color toward black by the given weight.

        Args:
            color: The input color.
            space: The color space (default `rgb`).
            weight: The shade weight (default `0.5`).

        Returns:
            The color mixed toward black
        """
        ...

    @overload
    @classmethod
    def shade(cls, options: ColorShadeOptions) -> Color4:
        """Mix a color toward black by the given weight.

        Args:
            options: Mix a color toward black by the given weight.

        Returns:
            The color mixed toward black
        """
        ...

    @classmethod
    def shade(cls, *args: object, **kwargs: object) -> Color4:
        """Mix a color toward black by the given weight.

        Returns:
            The color mixed toward black
        """
        options = args[0] if args and isinstance(args[0], ColorShadeOptions) else ColorShadeOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).shade(ColorShadeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def tint(cls, color: Color4) -> Color4:
        """Mix a color toward white by the given weight.

        Args:
            color: The input color.

        Returns:
            The color mixed toward white
        """
        ...

    @overload
    @classmethod
    def tint(cls, color: Color4, space: Optional[ColorSpace]) -> Color4:
        """Mix a color toward white by the given weight.

        Args:
            color: The input color.
            space: The color space (default `rgb`).

        Returns:
            The color mixed toward white
        """
        ...

    @overload
    @classmethod
    def tint(cls, color: Color4, space: Optional[ColorSpace], weight: Optional[float]) -> Color4:
        """Mix a color toward white by the given weight.

        Args:
            color: The input color.
            space: The color space (default `rgb`).
            weight: The tint weight (default `0.5`).

        Returns:
            The color mixed toward white
        """
        ...

    @overload
    @classmethod
    def tint(cls, options: ColorTintOptions) -> Color4:
        """Mix a color toward white by the given weight.

        Args:
            options: Mix a color toward white by the given weight.

        Returns:
            The color mixed toward white
        """
        ...

    @classmethod
    def tint(cls, *args: object, **kwargs: object) -> Color4:
        """Mix a color toward white by the given weight.

        Returns:
            The color mixed toward white
        """
        options = args[0] if args and isinstance(args[0], ColorTintOptions) else ColorTintOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).tint(ColorTintRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def to_space(cls, color: Color4) -> List[float]:
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            color: The input color.

        Returns:
            The color components in the requested color space
        """
        ...

    @overload
    @classmethod
    def to_space(cls, color: Color4, space: Optional[ColorSpace]) -> List[float]:
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            color: The input color.
            space: The color space (default `rgb`).

        Returns:
            The color components in the requested color space
        """
        ...

    @overload
    @classmethod
    def to_space(cls, options: ColorToSpaceOptions) -> List[float]:
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Args:
            options: Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Returns:
            The color components in the requested color space
        """
        ...

    @classmethod
    def to_space(cls, *args: object, **kwargs: object) -> List[float]:
        """Convert a color to an (x, y, z, w) tuple in the chosen color space.

        Returns:
            The color components in the requested color space
        """
        options = args[0] if args and isinstance(args[0], ColorToSpaceOptions) else ColorToSpaceOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).to_space(ColorToSpaceRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def transparentize(cls, amount: float, color: Color4) -> Color4:
        """Decrease a color's alpha channel by the given amount.

        Args:
            amount: The operation amount.
            color: The input color.

        Returns:
            The color with decreased alpha
        """
        ...

    @overload
    @classmethod
    def transparentize(cls, options: ColorTransparentizeOptions) -> Color4:
        """Decrease a color's alpha channel by the given amount.

        Args:
            options: Decrease a color's alpha channel by the given amount.

        Returns:
            The color with decreased alpha
        """
        ...

    @classmethod
    def transparentize(cls, *args: object, **kwargs: object) -> Color4:
        """Decrease a color's alpha channel by the given amount.

        Returns:
            The color with decreased alpha
        """
        options = args[0] if args and isinstance(args[0], ColorTransparentizeOptions) else ColorTransparentizeOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).transparentize(ColorTransparentizeRequest(**to_kwargs(options))).value

    @overload
    @classmethod
    def with_alpha(cls, alpha: float, color: Color4) -> Color4:
        """Return a color with its alpha channel set to the given value.

        Args:
            alpha: The target alpha.
            color: The input color.

        Returns:
            The color with alpha set to the requested value
        """
        ...

    @overload
    @classmethod
    def with_alpha(cls, options: ColorWithAlphaOptions) -> Color4:
        """Return a color with its alpha channel set to the given value.

        Args:
            options: Return a color with its alpha channel set to the given value.

        Returns:
            The color with alpha set to the requested value
        """
        ...

    @classmethod
    def with_alpha(cls, *args: object, **kwargs: object) -> Color4:
        """Return a color with its alpha channel set to the given value.

        Returns:
            The color with alpha set to the requested value
        """
        options = args[0] if args and isinstance(args[0], ColorWithAlphaOptions) else ColorWithAlphaOptions(*args, **kwargs)
        return ColorAPI(cls._configuration()).with_alpha(ColorWithAlphaRequest(**to_kwargs(options))).value
