# coding: utf-8

# flake8: noqa
from importlib import import_module

_EXPORTS = {
    "ColorAdjustHueRequest": "color_adjust_hue_request",
    "ColorApplyChannelRequest": "color_apply_channel_request",
    "ColorApplyRequest": "color_apply_request",
    "ColorComplementRequest": "color_complement_request",
    "ColorDarkenRequest": "color_darken_request",
    "ColorDesaturateRequest": "color_desaturate_request",
    "ColorFadeInRequest": "color_fade_in_request",
    "ColorFadeOutRequest": "color_fade_out_request",
    "ColorFadeRequest": "color_fade_request",
    "ColorFromHsbRequest": "color_from_hsb_request",
    "ColorFromHslRequest": "color_from_hsl_request",
    "ColorFromSpaceRequest": "color_from_space_request",
    "ColorGradientChannelRequest": "color_gradient_channel_request",
    "ColorGradientRequest": "color_gradient_request",
    "ColorGrayscaleRequest": "color_grayscale_request",
    "ColorInvertRequest": "color_invert_request",
    "ColorLerpRequest": "color_lerp_request",
    "ColorLightenRequest": "color_lighten_request",
    "ColorMixRequest": "color_mix_request",
    "ColorMultiplyRgbRequest": "color_multiply_rgb_request",
    "ColorNamedRequest": "color_named_request",
    "ColorOffsetChannelRequest": "color_offset_channel_request",
    "ColorOffsetRequest": "color_offset_request",
    "ColorOpacifyRequest": "color_opacify_request",
    "ColorRandomizeChannelRequest": "color_randomize_channel_request",
    "ColorRandomizeRequest": "color_randomize_request",
    "ColorResult": "color_result",
    "ColorRotateHueRequest": "color_rotate_hue_request",
    "ColorSaturateRequest": "color_saturate_request",
    "ColorScaleChannelRequest": "color_scale_channel_request",
    "ColorScaleRequest": "color_scale_request",
    "ColorSetComponentRequest": "color_set_component_request",
    "ColorShadeRequest": "color_shade_request",
    "ColorTintRequest": "color_tint_request",
    "ColorToHslRequest": "color_to_hsl_request",
    "ColorToRgba8Request": "color_to_rgba8_request",
    "ColorToSpaceRequest": "color_to_space_request",
    "ColorTransparentizeRequest": "color_transparentize_request",
    "ColorWithAlphaRequest": "color_with_alpha_request",
    "RgbaColorResult": "rgba_color_result",
}


def __getattr__(name: str):
    module = _EXPORTS.get(name)
    if module is None:
        raise AttributeError(f"module {__name__!r} has no attribute {name!r}")
    return getattr(import_module(f".{module}", __name__), name)
