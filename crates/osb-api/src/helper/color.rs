#[allow(unused_imports)]
use super::*;

/// A gradient stop input for color helpers.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorStop {
    /// The stop offset in `0..=1`.
    pub offset: f64,
    /// The stop color.
    pub color: Color4,
}

/// Raise a color's HSL lightness by the given amount.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorLightenRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// Reduce a color's HSL lightness by the given amount.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorDarkenRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// Raise a color's HSL saturation by the given amount.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorSaturateRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// Reduce a color's HSL saturation by the given amount.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorDesaturateRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// Rotate a color's HSL hue by the given angle in degrees.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorAdjustHueRequest {
    /// The input color.
    pub color: Color4,
    /// The hue rotation in degrees.
    pub degrees: f64,
}

/// Rotate a color's HSL hue by the given angle in degrees.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorRotateHueRequest {
    /// The input color.
    pub color: Color4,
    /// The hue rotation in degrees.
    pub degrees: f64,
}

/// Return the color with its HSL hue rotated by 180 degrees.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorComplementRequest {
    /// The input color.
    pub color: Color4,
}

/// Drop HSL saturation to zero while preserving lightness and alpha.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorGrayscaleRequest {
    /// The input color.
    pub color: Color4,
}

/// Invert RGB channels while keeping alpha unchanged.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorInvertRequest {
    /// The input color.
    pub color: Color4,
}

/// Blend two colors using a weighted mix that accounts for alpha.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorMixRequest {
    /// The input color.
    pub color: Color4,
    /// The second color.
    pub other: Color4,
    /// The mixing weight (default `0.5`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
}

/// Mix a color toward white by the given weight.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorTintRequest {
    /// The input color.
    pub color: Color4,
    /// The tint weight (default `0.5`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
}

/// Mix a color toward black by the given weight.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorShadeRequest {
    /// The input color.
    pub color: Color4,
    /// The shade weight (default `0.5`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
}

/// Increase a color's alpha channel by the given amount.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorOpacifyRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// Raise a color's alpha channel by the given amount.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorFadeInRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// Decrease a color's alpha channel by the given amount.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorTransparentizeRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// Lower a color's alpha channel by the given amount.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorFadeOutRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// Return a color with its alpha channel set to the given value.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorWithAlphaRequest {
    /// The input color.
    pub color: Color4,
    /// The target alpha.
    pub alpha: f64,
}

/// Set a color's alpha channel to the given alpha value.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorFadeRequest {
    /// The input color.
    pub color: Color4,
    /// The target alpha.
    pub alpha: f64,
}

/// Replace one component of a color in the chosen color space.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorSetComponentRequest {
    /// The input color.
    pub color: Color4,
    /// The component index.
    pub component: usize,
    /// The new component value.
    pub value: f64,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
}

/// Convert a color to an (x, y, z, w) tuple in the chosen color space.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorToSpaceRequest {
    /// The input color.
    pub color: Color4,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
}

/// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorFromSpaceRequest {
    /// The color components in the source space.
    pub value: Vector4,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
}

/// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorOffsetRequest {
    /// The input color.
    pub color: Color4,
    /// The per-component delta.
    pub delta: Vector4,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
}

/// Multiply a color's components by a per-component factor in the chosen color space.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorScaleRequest {
    /// The input color.
    pub color: Color4,
    /// The per-component factor.
    pub factor: Vector4,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
}

/// Jitter a color's components within seeded per-component ranges in the chosen space.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorRandomizeRequest {
    /// The input color.
    pub color: Color4,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
    /// The deterministic randomization seed.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub seed: Option<u64>,
    /// The minimum component offset.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub min: Option<Vector4>,
    /// The maximum component offset.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max: Option<Vector4>,
}

/// Apply a named color operation to a single color.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorApplyRequest {
    /// The input color.
    pub color: Color4,
    /// The named color operation.
    pub op: ColorApplyOp,
    /// The second color for `mix`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub other: Option<Color4>,
    /// The operation amount.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
    /// The hue rotation in degrees.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub degrees: Option<f64>,
    /// The mixing weight.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
    /// The target alpha.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub alpha: Option<f64>,
    /// The color space.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
    /// The component index.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub component: Option<usize>,
    /// The numeric component operand for the color operation.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
}

/// Sample a multi-stop gradient at a normalized time in the chosen color space.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorGradientRequest {
    /// The gradient stops.
    pub stops: Vec<ColorStop>,
    /// The sample time.
    pub t: f64,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
    /// Whether the gradient repeats.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub repeat: Option<bool>,
}

/// Build a color keyframe channel by sampling a gradient across a time range.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorGradientChannelRequest {
    /// The gradient stops.
    pub stops: Vec<ColorStop>,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
    /// The sample count (default `16`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
    /// The range start.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The range end.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// Whether the gradient repeats.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub repeat: Option<bool>,
}

/// Offset every keyframe in a color channel by a per-component delta.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorOffsetChannelRequest {
    /// The color keyframe channel.
    pub channel: Channel2d,
    /// The per-component delta.
    pub delta: Vector4,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
}

/// Multiply every keyframe of a color channel by a per-component factor.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorScaleChannelRequest {
    /// The color keyframe channel.
    pub channel: Channel2d,
    /// The per-component factor.
    pub factor: Vector4,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
}

/// Jitter every keyframe of a color channel within seeded per-component ranges.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorRandomizeChannelRequest {
    /// The color keyframe channel.
    pub channel: Channel2d,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
    /// The deterministic randomization seed.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub seed: Option<u64>,
    /// The minimum component offset.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub min: Option<Vector4>,
    /// The maximum component offset.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max: Option<Vector4>,
}

/// Apply a named color operation to every keyframe in a color channel.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorApplyChannelRequest {
    /// The color keyframe channel.
    pub channel: Channel2d,
    /// The named color operation.
    pub op: ColorApplyOp,
    /// The second color for `mix`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub other: Option<Color4>,
    /// The operation amount.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
    /// The hue rotation in degrees.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub degrees: Option<f64>,
    /// The mixing weight.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
    /// The target alpha.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub alpha: Option<f64>,
    /// The color space.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<ColorSpace>,
    /// The component index.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub component: Option<usize>,
    /// The numeric component operand applied to each channel keyframe.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
}
