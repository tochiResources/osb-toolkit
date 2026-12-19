#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/Color.fromHsl",
    tag = "Color",
    operation_id = "Color.fromHsl",
    description = "Build a color from an HSL vector `[h, s, l, a]`.",
    request_body = ColorFromHslRequest,
    responses((status = 200, description = "Build a color from an HSL vector `[h, s, l, a]`.", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_from_hsl() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fromHsb",
    tag = "Color",
    operation_id = "Color.fromHsb",
    description = "Build a color from hue/saturation/brightness/alpha components.",
    request_body = ColorFromHsbRequest,
    responses((status = 200, description = "Build a color from hue/saturation/brightness/alpha components.", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_from_hsb() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.toHsl",
    tag = "Color",
    operation_id = "Color.toHsl",
    description = "Convert a color to its HSL vector `[h, s, l, a]`.",
    request_body = ColorToHslRequest,
    responses((status = 200, description = "Convert a color to its HSL vector `[h, s, l, a]`.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn color_to_hsl() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.lerp",
    tag = "Color",
    operation_id = "Color.lerp",
    description = "Linearly interpolate between two colors.",
    request_body = ColorLerpRequest,
    responses((status = 200, description = "Linearly interpolate between two colors.", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_lerp() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.multiplyRgb",
    tag = "Color",
    operation_id = "Color.multiplyRgb",
    description = "Multiply a color RGB channels by a factor, preserving alpha.",
    request_body = ColorMultiplyRgbRequest,
    responses((status = 200, description = "Multiply a color RGB channels by a factor, preserving alpha.", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_multiply_rgb() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.toRgba8",
    tag = "Color",
    operation_id = "Color.toRgba8",
    description = "Convert a color to 8-bit RGBA channels.",
    request_body = ColorToRgba8Request,
    responses((status = 200, description = "Convert a color to 8-bit RGBA channels.", body = RgbaColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_to_rgba8() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.named",
    tag = "Color",
    operation_id = "Color.named",
    description = "Return a named color from the OpenTK palette.",
    request_body = ColorNamedRequest,
    responses((status = 200, description = "Return a named color from the OpenTK palette.", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_named() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.call",
    tag = "Color",
    operation_id = "Color.call",
    description = "Dispatch a raw color helper by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The color, color channel, or component tuple returned by the invoked color helper", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn color_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.lighten",
    tag = "Color",
    operation_id = "Color.lighten",
    description = "Raise a color's HSL lightness by the given amount.",
    request_body = ColorLightenRequest,
    responses((status = 200, description = "The color with its HSL lightness raised", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_lighten() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.darken",
    tag = "Color",
    operation_id = "Color.darken",
    description = "Reduce a color's HSL lightness by the given amount.",
    request_body = ColorDarkenRequest,
    responses((status = 200, description = "The color with its HSL lightness reduced", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_darken() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.saturate",
    tag = "Color",
    operation_id = "Color.saturate",
    description = "Raise a color's HSL saturation by the given amount.",
    request_body = ColorSaturateRequest,
    responses((status = 200, description = "The color with its HSL saturation raised", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_saturate() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.desaturate",
    tag = "Color",
    operation_id = "Color.desaturate",
    description = "Reduce a color's HSL saturation by the given amount.",
    request_body = ColorDesaturateRequest,
    responses((status = 200, description = "The color with its HSL saturation reduced", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_desaturate() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.adjustHue",
    tag = "Color",
    operation_id = "Color.adjustHue",
    description = "Rotate a color's HSL hue by the given angle in degrees.",
    request_body = ColorAdjustHueRequest,
    responses((status = 200, description = "The color with its HSL hue rotated", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_adjust_hue() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.rotateHue",
    tag = "Color",
    operation_id = "Color.rotateHue",
    description = "Rotate a color's HSL hue by the given angle in degrees.",
    request_body = ColorRotateHueRequest,
    responses((status = 200, description = "The color with its HSL hue rotated", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_rotate_hue() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.complement",
    tag = "Color",
    operation_id = "Color.complement",
    description = "Return the color with its HSL hue rotated by 180 degrees.",
    request_body = ColorComplementRequest,
    responses((status = 200, description = "The complementary color, 180 degrees around the hue wheel", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_complement() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.grayscale",
    tag = "Color",
    operation_id = "Color.grayscale",
    description = "Drop HSL saturation to zero while preserving lightness and alpha.",
    request_body = ColorGrayscaleRequest,
    responses((status = 200, description = "The color with HSL saturation removed", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_grayscale() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.invert",
    tag = "Color",
    operation_id = "Color.invert",
    description = "Invert RGB channels while keeping alpha unchanged.",
    request_body = ColorInvertRequest,
    responses((status = 200, description = "The color with RGB channels inverted", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_invert() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.mix",
    tag = "Color",
    operation_id = "Color.mix",
    description = "Blend two colors using a weighted mix that accounts for alpha.",
    request_body = ColorMixRequest,
    responses((status = 200, description = "The blended color", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_mix() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.tint",
    tag = "Color",
    operation_id = "Color.tint",
    description = "Mix a color toward white by the given weight.",
    request_body = ColorTintRequest,
    responses((status = 200, description = "The color mixed toward white", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_tint() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.shade",
    tag = "Color",
    operation_id = "Color.shade",
    description = "Mix a color toward black by the given weight.",
    request_body = ColorShadeRequest,
    responses((status = 200, description = "The color mixed toward black", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_shade() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.opacify",
    tag = "Color",
    operation_id = "Color.opacify",
    description = "Increase a color's alpha channel by the given amount.",
    request_body = ColorOpacifyRequest,
    responses((status = 200, description = "The color with increased alpha", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_opacify() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fadeIn",
    tag = "Color",
    operation_id = "Color.fadeIn",
    description = "Raise a color's alpha channel by the given amount.",
    request_body = ColorFadeInRequest,
    responses((status = 200, description = "The color with raised alpha", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_fade_in() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.transparentize",
    tag = "Color",
    operation_id = "Color.transparentize",
    description = "Decrease a color's alpha channel by the given amount.",
    request_body = ColorTransparentizeRequest,
    responses((status = 200, description = "The color with decreased alpha", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_transparentize() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fadeOut",
    tag = "Color",
    operation_id = "Color.fadeOut",
    description = "Lower a color's alpha channel by the given amount.",
    request_body = ColorFadeOutRequest,
    responses((status = 200, description = "The color with lowered alpha", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_fade_out() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.withAlpha",
    tag = "Color",
    operation_id = "Color.withAlpha",
    description = "Return a color with its alpha channel set to the given value.",
    request_body = ColorWithAlphaRequest,
    responses((status = 200, description = "The color with alpha set to the requested value", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_with_alpha() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fade",
    tag = "Color",
    operation_id = "Color.fade",
    description = "Set a color's alpha channel to the given alpha value.",
    request_body = ColorFadeRequest,
    responses((status = 200, description = "The color with alpha set to the requested value", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_fade() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.setComponent",
    tag = "Color",
    operation_id = "Color.setComponent",
    description = "Replace one component of a color in the chosen color space.",
    request_body = ColorSetComponentRequest,
    responses((status = 200, description = "The color with the selected component replaced", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_set_component() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.toSpace",
    tag = "Color",
    operation_id = "Color.toSpace",
    description = "Convert a color to an (x, y, z, w) tuple in the chosen color space.",
    request_body = ColorToSpaceRequest,
    responses((status = 200, description = "The color components in the requested color space", body = NumberListResult))
)]
#[allow(dead_code)]
pub(crate) fn color_to_space() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.fromSpace",
    tag = "Color",
    operation_id = "Color.fromSpace",
    description = "Convert an (x, y, z, w) tuple from the chosen color space back to a color.",
    request_body = ColorFromSpaceRequest,
    responses((status = 200, description = "The color converted from the requested color space", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_from_space() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.offset",
    tag = "Color",
    operation_id = "Color.offset",
    description = "Add a per-component (x, y, z, w) delta to a color in the chosen color space.",
    request_body = ColorOffsetRequest,
    responses((status = 200, description = "The color with the component delta applied", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_offset() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.scale",
    tag = "Color",
    operation_id = "Color.scale",
    description = "Multiply a color's components by a per-component factor in the chosen color space.",
    request_body = ColorScaleRequest,
    responses((status = 200, description = "The color with the component factors applied", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.randomize",
    tag = "Color",
    operation_id = "Color.randomize",
    description = "Jitter a color's components within seeded per-component ranges in the chosen space.",
    request_body = ColorRandomizeRequest,
    responses((status = 200, description = "The color with seeded jitter applied", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_randomize() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.apply",
    tag = "Color",
    operation_id = "Color.apply",
    description = "Apply a named color operation to a single color.",
    request_body = ColorApplyRequest,
    responses((status = 200, description = "The color after applying the named operation", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_apply() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.gradient",
    tag = "Color",
    operation_id = "Color.gradient",
    description = "Sample a multi-stop gradient at a normalized time in the chosen color space.",
    request_body = ColorGradientRequest,
    responses((status = 200, description = "The color sampled from the gradient at the requested time", body = ColorResult))
)]
#[allow(dead_code)]
pub(crate) fn color_gradient() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.gradientChannel",
    tag = "Color",
    operation_id = "Color.gradientChannel",
    description = "Build a color keyframe channel by sampling a gradient across a time range.",
    request_body = ColorGradientChannelRequest,
    responses((status = 200, description = "The color channel sampled from the gradient over the requested range", body = ChannelResult))
)]
#[allow(dead_code)]
pub(crate) fn color_gradient_channel() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.offsetChannel",
    tag = "Color",
    operation_id = "Color.offsetChannel",
    description = "Offset every keyframe in a color channel by a per-component delta.",
    request_body = ColorOffsetChannelRequest,
    responses((status = 200, description = "The color channel with the delta applied to every keyframe", body = ChannelResult))
)]
#[allow(dead_code)]
pub(crate) fn color_offset_channel() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.scaleChannel",
    tag = "Color",
    operation_id = "Color.scaleChannel",
    description = "Multiply every keyframe of a color channel by a per-component factor.",
    request_body = ColorScaleChannelRequest,
    responses((status = 200, description = "The color channel with the factors applied to every keyframe", body = ChannelResult))
)]
#[allow(dead_code)]
pub(crate) fn color_scale_channel() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.randomizeChannel",
    tag = "Color",
    operation_id = "Color.randomizeChannel",
    description = "Jitter every keyframe of a color channel within seeded per-component ranges.",
    request_body = ColorRandomizeChannelRequest,
    responses((status = 200, description = "The color channel with seeded jitter applied to every keyframe", body = ChannelResult))
)]
#[allow(dead_code)]
pub(crate) fn color_randomize_channel() {}

#[utoipa::path(
    post,
    path = "/bridge/Color.applyChannel",
    tag = "Color",
    operation_id = "Color.applyChannel",
    description = "Apply a named color operation to every keyframe in a color channel.",
    request_body = ColorApplyChannelRequest,
    responses((status = 200, description = "The color channel after applying the named operation to every keyframe", body = ChannelResult))
)]
#[allow(dead_code)]
pub(crate) fn color_apply_channel() {}
