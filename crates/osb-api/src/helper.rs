//! The generic motion-graphics helper operations and their typed request/result
//! models.
//!
//! The generic `Helpers.*` and `*.call` bridge ops dispatch by `name` to the
//! canonical Rust helper libraries. Each named helper operation has its own
//! dedicated request/options model and a typed result instead of sharing one
//! untyped option bag and `HelperResult`.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::{
    ChannelAxis, ColorApplyOp, ColorSpace, EasingValue, FlattenMode, OsbEasing, OsbOrigin,
};
use crate::math::{Color4, Vector2, Vector3, Vector4};
use crate::scene_ops::TimeRangeResult;
use crate::storyboard::{StoryboardCommand, StoryboardCommandKind};
use crate::storyboarding2d::Channel2d;

/// A motion-graphics helper call: a helper `name` plus its input.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct HelperRequest {
    /// The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
    pub name: String,
    /// The helper's input (a keyframe channel, a command list, or its parameters).
    #[serde(default)]
    pub input: serde_json::Value,
}

/// A dynamic motion-graphics helper result whose shape depends on the invoked helper.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct HelperResult {
    /// The raw JSON result value returned by the invoked helper.
    pub value: serde_json::Value,
}

/// A gradient stop input for color helpers.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorStop {
    /// The stop offset in `0..=1`.
    pub offset: f64,
    /// The stop color.
    pub color: Color4,
}

/// A piecewise easing remap segment.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingSegment {
    /// The segment start in normalized time.
    pub start: f64,
    /// The segment end in normalized time.
    pub end: f64,
    /// The output value at start.
    pub from: f64,
    /// The output value at end.
    pub to: f64,
    /// The easing applied inside the segment.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub easing: Option<OsbEasing>,
}
/// Evaluate an easing over a subrange by remapping normalized time before applying it.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingStretchEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The normalized time.
    pub t: f64,
    /// The remap range start.
    pub from: f64,
    /// The remap range end.
    pub to: f64,
}

/// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingAmplifyEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The normalized time.
    pub t: f64,
    /// The amplification amount.
    pub amount: f64,
}

/// Time-reverse an easing function while keeping the endpoints fixed.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingReverseEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The normalized time.
    pub t: f64,
}

/// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingMirrorEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The normalized time.
    pub t: f64,
}

/// Run an easing forward over the first half and backward over the second.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingPingPongEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The normalized time.
    pub t: f64,
}

/// Tile an easing function a number of times across normalized time.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingRepeatEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The normalized time.
    pub t: f64,
    /// The repeat count (default `2`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
}

/// Compose two easing functions as outer(inner(t)).
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingComposeEasingRequest {
    /// The outer easing.
    pub outer: OsbEasing,
    /// The inner easing.
    pub inner: OsbEasing,
    /// The normalized time.
    pub t: f64,
}

/// Blend the outputs of two easing functions by an amount in 0..1.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingBlendEasingRequest {
    /// The first easing.
    pub a: OsbEasing,
    /// The second easing.
    pub b: OsbEasing,
    /// The normalized time.
    pub t: f64,
    /// The blend amount (default `0.5`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
}

/// Evaluate a cubic-bezier easing curve at normalized time t.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingBezierValueRequest {
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
    /// The normalized time.
    pub t: f64,
}

/// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingAmplifyBezierRequest {
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
    /// The normalized time.
    pub t: f64,
    /// The amplification amount (default `2`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
}

/// Sample a named easing function into a list of evenly spaced values.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingSampleEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The sample count (default `8`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
}

/// Sample a cubic-bezier easing curve into a list of values.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingSampleBezierRequest {
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
    /// The sample count (default `8`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
}

/// Return the stagger offset for an element index and step.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingStaggerEasingRequest {
    /// The stagger index.
    pub index: usize,
    /// The stagger step.
    pub step: f64,
}

/// Evaluate a piecewise easing remap defined by segments.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingRemapEasingRequest {
    /// The piecewise remap segments.
    pub segments: Vec<EasingSegment>,
    /// The normalized time.
    pub t: f64,
}

/// Return an anchor origin's offset vector for an image size.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OriginGetOriginVectorRequest {
    /// The anchor origin.
    pub origin: OsbOrigin,
    /// The image width.
    pub width: f64,
    /// The image height.
    pub height: f64,
}

/// Resolve a 2D anchor point relative to an image size and origin.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OriginResolveAnchorRequest {
    /// The anchor origin.
    pub origin: OsbOrigin,
    /// The anchor offset in texture pixels.
    pub anchor: Vector2,
    /// The image width.
    pub width: f64,
    /// The image height.
    pub height: f64,
}

/// Resolve a 3D anchor point relative to an image size and origin.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OriginResolveAnchor3dRequest {
    /// The anchor origin.
    pub origin: OsbOrigin,
    /// The anchor offset in texture pixels.
    pub anchor: Vector3,
    /// The image width.
    pub width: f64,
    /// The image height.
    pub height: f64,
}

/// Check whether a rotated sprite's bounds intersect the screen.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OriginInScreenBoundsRequest {
    /// The sprite centre.
    pub position: Vector2,
    /// The sprite size.
    pub size: Vector2,
    /// The rotation in radians.
    pub rotation: f64,
    /// The resolved origin offset.
    pub origin: Vector2,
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

/// Select commands matching a kind and/or time range without mutating the input.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandSelectCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// A command kind filter.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The range start.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The range end.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
}

/// Shift every command's start and end time by a delta in milliseconds.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandShiftCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The shift delta.
    pub delta: f64,
}

/// Scale command times about an anchor by a factor.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandScaleCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The scaling factor.
    pub factor: f64,
    /// The scaling anchor time.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub anchor: Option<f64>,
}

/// Reverse command order and values in time about a span.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandReverseCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The range start.
    pub start: f64,
    /// The range end.
    pub end: f64,
}

/// Merge adjacent continuous commands of the same kind within a tolerance.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandMergeCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The merge tolerance.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub tolerance: Option<f64>,
}

/// Split commands spanning a time into two linear pieces.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandSplitCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The split time.
    pub at: f64,
}

/// Collapse commands to a single constant span using the chosen flatten mode.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandFlattenCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// A command kind filter.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The flatten mode.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub mode: Option<FlattenMode>,
    /// The constant value when `mode` is `value`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
}

/// Add seeded jitter to command endpoint values within a range.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandRandomizeCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The randomization minimum.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub min: Option<f64>,
    /// The randomization maximum.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max: Option<f64>,
    /// The deterministic randomization seed.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub seed: Option<u64>,
}

/// Keep only commands matching the kind or time range.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandFilterCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// A command kind filter.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The range start.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The range end.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
}

/// Remove commands matching the kind or time range.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandRemoveCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// A command kind filter.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The range start.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The range end.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
}

/// Map scalar command values through a scale and offset transform.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandMapCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The value scale.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub value_scale: Option<f64>,
    /// The value offset.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub value_offset: Option<f64>,
}

/// Clone a command set several times, shifting each copy by an offset in milliseconds.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandDuplicateCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The duplication time offset.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub offset: Option<f64>,
    /// The duplication count.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
}

/// Snap command times to a beat grid and quantize scalar values to a step.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandAlignCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The beat duration.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub beat: Option<f64>,
    /// The alignment offset.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub offset: Option<f64>,
    /// The alignment subdivision.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub subdivision: Option<u32>,
    /// The value quantization step.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub value_step: Option<f64>,
}

/// Round command times and scalar values to the requested steps.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandQuantizeCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The time quantization step.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub time_step: Option<f64>,
    /// The value quantization step.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub value_step: Option<f64>,
}

/// Set the easing function on every command in the set.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandSetEasingRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The easing function.
    pub easing: EasingValue,
}

/// Re-ease command spans using the requested easing function.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandApplyEasingRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The command kind.
    pub kind: StoryboardCommandKind,
    /// The easing function.
    pub easing: EasingValue,
    /// The sample count.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub samples: Option<usize>,
}

/// Re-ease command spans using a cubic-bezier control curve.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandApplyBezierRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The command kind.
    pub kind: StoryboardCommandKind,
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
    /// The sample count.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub samples: Option<usize>,
}

/// Create an empty timeline model.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineNewRequest {}

/// Return a timeline tree's latest clip end time.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineDurationRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
}

/// Return a timeline's occupied start and end time, or null when empty.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineTimeRangeRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
}

/// Shift a timeline and its children by a delta in milliseconds.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineShiftRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
    /// The shift delta.
    pub delta: f64,
}

/// Scale a timeline in time about an anchor by a factor.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineScaleRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
    /// The scaling factor.
    pub factor: f64,
    /// The scaling anchor time.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub anchor: Option<f64>,
}

/// Reverse a timeline in time about a start and end time.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineReverseRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
    /// The range start.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The range end.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
}

/// Tile a timeline several times, optionally ping-ponging alternate copies.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineRepeatRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
    /// The repeat count.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
    /// Whether alternating copies ping-pong.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ping_pong: Option<bool>,
}

/// Offset each clip in a timeline by an index times a step.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineStaggerRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
    /// The stagger step.
    pub step: f64,
}

/// Extract a sub-timeline over a time range and rebase it to zero.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineSliceRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
    /// The slice start.
    pub start: f64,
    /// The slice end.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
}

/// Flatten a timeline tree and resolve every clip to absolute time.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineFlushRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
}

/// Overlay another timeline's clips and children onto a timeline.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineMergeRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
    /// The other timeline.
    pub other: TimelineTree,
}

/// Add a keyframe channel clip to a timeline at a start time.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineAddRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
    /// The channel to add as a clip.
    pub channel: Channel2d,
    /// The clip start time.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

/// Add a child timeline group and return the updated timeline.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineGroupRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
    /// The child timeline to group.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub child: Option<TimelineTree>,
}

/// Return every clip in a timeline tree in shared time coordinates.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineAllClipsRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
}

/// Return the number of direct child timelines.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineChildCountRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
}

/// Return the total number of clips across a timeline tree.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineClipCountRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
}

/// Return the stagger offset for an element index and step.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeStaggerRequest {
    /// The stagger index.
    pub index: usize,
    /// The stagger step.
    pub step: f64,
}

/// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframePulseRequest {
    /// The pulse base value.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub base: Option<f64>,
    /// The pulse amplitude.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub amplitude: Option<f64>,
    /// The pulse frequency.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub frequency: Option<f64>,
    /// The pulse phase.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub phase: Option<f64>,
    /// The sample step.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub step: Option<f64>,
    /// The pulse duration.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub duration: Option<f64>,
}

/// Generate seeded scattered 3D points around a center with a spread.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeScatterRequest {
    /// The deterministic randomization seed.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub seed: Option<u64>,
    /// The point count.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
    /// The minimum corner.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub min: Option<Vector4>,
    /// The maximum corner.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max: Option<Vector4>,
    /// The scatter spread.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub spread: Option<f64>,
}

/// Collapse a keyframe channel to a constant value using the chosen mode.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeFlattenRequest {
    /// The keyframe channel to transform.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub channel: Option<Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The channel axis.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub axis: Option<ChannelAxis>,
    /// The flatten mode.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub mode: Option<FlattenMode>,
    /// The constant value when `mode` is `value`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
}

/// Multiply keyframe values by a scaling factor.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeScaleKeyframesRequest {
    /// The keyframe channel to transform.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub channel: Option<Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The scaling factor.
    pub factor: f64,
}

/// Offset keyframe values by a scalar delta or a delta channel.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeOffsetKeyframesRequest {
    /// The keyframe channel to transform.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub channel: Option<Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The offset delta.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub delta: Option<f64>,
    /// A delta channel for offsetting.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub delta_channel: Option<Channel2d>,
}

/// Reflect keyframe values about a pivot value.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeMirrorRequest {
    /// The keyframe channel to transform.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub channel: Option<Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The channel axis.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub axis: Option<ChannelAxis>,
    /// The mirror pivot value.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub pivot: Option<f64>,
}

/// Add seeded jitter to keyframe values within the requested range and step.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeRandomizeRequest {
    /// The keyframe channel to transform.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub channel: Option<Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The channel axis.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub axis: Option<ChannelAxis>,
    /// The randomization minimum.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub min: Option<f64>,
    /// The randomization maximum.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max: Option<f64>,
    /// The deterministic randomization seed.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub seed: Option<u64>,
    /// The sample step.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub step: Option<f64>,
}

/// Reverse keyframe timing within a time range while preserving values.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeReverseKeyframesRequest {
    /// The keyframe channel to transform.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub channel: Option<Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The range start time.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The range end time.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
}

/// Repeat a keyframe channel several times across a time span.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeRepeatKeyframesRequest {
    /// The keyframe channel to transform.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub channel: Option<Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The repeat count.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
    /// Whether repeats ping-pong.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ping_pong: Option<bool>,
    /// The range start time.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The range end time.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
}

/// Repeat a keyframe channel several times, optionally ping-ponging copies.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeLoopKeyframesRequest {
    /// The keyframe channel to transform.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub channel: Option<Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The repeat count.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
    /// Whether repeats ping-pong.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ping_pong: Option<bool>,
    /// The range start time.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The range end time.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
}

/// Resample a keyframe channel to a fixed time step or sample count.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeResampleKeyframesRequest {
    /// The keyframe channel to transform.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub channel: Option<Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The sample step.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub step: Option<f64>,
    /// The sample count.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
}

/// Smooth keyframe values with a moving-average window.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeSmoothKeyframesRequest {
    /// The keyframe channel to transform.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub channel: Option<Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The smoothing window size.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub window: Option<usize>,
}

/// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeSimplifyKeyframesRequest {
    /// The keyframe channel to transform.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub channel: Option<Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The simplification tolerance.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub tolerance: Option<f64>,
    /// The decimal precision.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub decimals: Option<u32>,
}

/// Snap keyframe times to a beat grid with optional offset and subdivision.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeAlignKeyframesRequest {
    /// The keyframe channel to transform.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub channel: Option<Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The alignment beat duration.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub beat: Option<f64>,
    /// The alignment offset.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub offset: Option<f64>,
    /// The alignment subdivision.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub subdivision: Option<u32>,
}

/// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeEaseKeyframesRequest {
    /// The keyframe channel to transform.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub channel: Option<Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The easing function.
    pub easing: EasingValue,
    /// The sample count.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub samples: Option<usize>,
}

/// Blend a second keyframe channel into the first by the requested amount.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeMergeKeyframesRequest {
    /// The keyframe channel to transform.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub channel: Option<Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The second keyframe channel.
    pub other: Channel2d,
    /// The merge amount.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
}

/// A list of scalar numbers.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct NumberListResult {
    /// The numeric values.
    pub value: Vec<f64>,
}

/// A single 2D vector value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Vector2Result {
    /// The evaluated 2D vector.
    pub value: Vector2,
}

/// A single 3D vector value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Vector3Result {
    /// The evaluated 3D vector.
    pub value: Vector3,
}

/// A list of 3D vectors.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Vector3ListResult {
    /// The vector values.
    pub value: Vec<Vector3>,
}

/// A single color value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct ColorResult {
    /// The evaluated RGBA color.
    pub value: Color4,
}

/// A keyframe channel value.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct ChannelResult {
    /// The keyframe channel.
    pub value: Channel2d,
}

/// A transformed keyframe channel or command list.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(untagged)]
pub enum KeyframeTransformValue {
    /// A transformed keyframe channel.
    Channel(Channel2d),
    /// A transformed command list.
    Commands(Vec<StoryboardCommand>),
}

/// The result of a keyframe transform.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct KeyframeTransformResult {
    /// The transformed channel or command list.
    pub value: KeyframeTransformValue,
}

/// A list of storyboard commands.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct CommandListResult {
    /// The transformed commands.
    pub value: Vec<StoryboardCommand>,
}

/// A keyframe channel clip placed at a start time.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineClipItem {
    /// The clip start time in milliseconds.
    pub start: f64,
    /// The clip's keyframe channel.
    pub channel: Channel2d,
}

/// A timeline tree of clips and nested child timelines.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct TimelineTree {
    /// The timeline clips.
    #[serde(default)]
    pub clips: Vec<TimelineClipItem>,
    /// The nested child timelines.
    #[serde(default)]
    #[schema(no_recursion)]
    pub children: Vec<TimelineTree>,
}

/// A timeline tree value.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct TimelineResult {
    /// The timeline tree.
    pub value: TimelineTree,
}

/// A list of timeline clips.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct TimelineClipListResult {
    /// The flattened clips.
    pub value: Vec<TimelineClipItem>,
}

/// An optional occupied time range.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct OptionalTimeRangeResult {
    /// The occupied time range, or null when empty.
    pub value: Option<TimeRangeResult>,
}
