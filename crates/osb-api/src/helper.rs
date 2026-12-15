//! The generic motion-graphics helper operations and their typed request/result
//! models.
//!
//! The generic `Helpers.*` and `*.call` bridge ops dispatch by `name` to the
//! canonical Rust helper libraries. Each named helper operation has its own
//! dedicated request/options model and a typed result instead of sharing one
//! untyped option bag and `HelperResult`.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::{Easing, OsbOrigin};
use crate::math::{Color4, Vector2, Vector3};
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

/// The result of a generic motion-graphics helper call.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct HelperResult {
    /// The result value.
    pub value: serde_json::Value,
}

/// A gradient stop input for color helpers.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorStopInput {
    /// The stop offset in `0..=1`.
    pub offset: f64,
    /// The stop color.
    pub color: Color4,
}

/// A piecewise easing remap segment.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingSegmentInput {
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
    pub easing: Option<Easing>,
}
/// A `Easing.stretchEasing` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingStretchEasingRequest {
    /// The easing function.
    pub easing: Easing,
    /// The normalized time.
    pub t: f64,
    /// The remap range start.
    pub from: f64,
    /// The remap range end.
    pub to: f64,
}

/// A `Easing.amplifyEasing` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingAmplifyEasingRequest {
    /// The easing function.
    pub easing: Easing,
    /// The normalized time.
    pub t: f64,
    /// The amplification amount.
    pub amount: f64,
}

/// A `Easing.reverseEasing` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingReverseEasingRequest {
    /// The easing function.
    pub easing: Easing,
    /// The normalized time.
    pub t: f64,
}

/// A `Easing.mirrorEasing` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingMirrorEasingRequest {
    /// The easing function.
    pub easing: Easing,
    /// The normalized time.
    pub t: f64,
}

/// A `Easing.pingPongEasing` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingPingPongEasingRequest {
    /// The easing function.
    pub easing: Easing,
    /// The normalized time.
    pub t: f64,
}

/// A `Easing.repeatEasing` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingRepeatEasingRequest {
    /// The easing function.
    pub easing: Easing,
    /// The normalized time.
    pub t: f64,
    /// The repeat count (default `2`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
}

/// A `Easing.composeEasing` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingComposeEasingRequest {
    /// The outer easing.
    pub outer: Easing,
    /// The inner easing.
    pub inner: Easing,
    /// The normalized time.
    pub t: f64,
}

/// A `Easing.blendEasing` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingBlendEasingRequest {
    /// The first easing.
    pub a: Easing,
    /// The second easing.
    pub b: Easing,
    /// The normalized time.
    pub t: f64,
    /// The blend amount (default `0.5`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
}

/// A `Easing.bezierValue` request.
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

/// A `Easing.amplifyBezier` request.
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

/// A `Easing.sampleEasing` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingSampleEasingRequest {
    /// The easing function.
    pub easing: Easing,
    /// The sample count (default `8`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
}

/// A `Easing.sampleBezier` request.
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

/// A `Easing.staggerEasing` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingStaggerEasingRequest {
    /// The stagger index.
    pub index: usize,
    /// The stagger step.
    pub step: f64,
}

/// A `Easing.remapEasing` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingRemapEasingRequest {
    /// The piecewise remap segments.
    pub segments: Vec<EasingSegmentInput>,
    /// The normalized time.
    pub t: f64,
}

/// An `Origin.getOriginVector` request.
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

/// An `Origin.resolveAnchor` request.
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

/// An `Origin.resolveAnchor3d` request.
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

/// An `Origin.inScreenBounds` request.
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

/// A `Color.lighten` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorLightenRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// A `Color.darken` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorDarkenRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// A `Color.saturate` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorSaturateRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// A `Color.desaturate` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorDesaturateRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// A `Color.adjustHue` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorAdjustHueRequest {
    /// The input color.
    pub color: Color4,
    /// The hue rotation in degrees.
    pub degrees: f64,
}

/// A `Color.rotateHue` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorRotateHueRequest {
    /// The input color.
    pub color: Color4,
    /// The hue rotation in degrees.
    pub degrees: f64,
}

/// A `Color.complement` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorComplementRequest {
    /// The input color.
    pub color: Color4,
}

/// A `Color.grayscale` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorGrayscaleRequest {
    /// The input color.
    pub color: Color4,
}

/// A `Color.invert` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorInvertRequest {
    /// The input color.
    pub color: Color4,
}

/// A `Color.mix` request.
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
    pub space: Option<String>,
}

/// A `Color.tint` request.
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
    pub space: Option<String>,
}

/// A `Color.shade` request.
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
    pub space: Option<String>,
}

/// A `Color.opacify` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorOpacifyRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// A `Color.fadeIn` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorFadeInRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// A `Color.transparentize` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorTransparentizeRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// A `Color.fadeOut` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorFadeOutRequest {
    /// The input color.
    pub color: Color4,
    /// The operation amount.
    pub amount: f64,
}

/// A `Color.withAlpha` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorWithAlphaRequest {
    /// The input color.
    pub color: Color4,
    /// The target alpha.
    pub alpha: f64,
}

/// A `Color.fade` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorFadeRequest {
    /// The input color.
    pub color: Color4,
    /// The target alpha.
    pub alpha: f64,
}

/// A `Color.setComponent` request.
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
    pub space: Option<String>,
}

/// A `Color.toSpace` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorToSpaceRequest {
    /// The input color.
    pub color: Color4,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// A `Color.fromSpace` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorFromSpaceRequest {
    /// The color components in the source space.
    pub value: Vec<f64>,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// A `Color.offset` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorOffsetRequest {
    /// The input color.
    pub color: Color4,
    /// The per-component delta.
    pub delta: Vec<f64>,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// A `Color.scale` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorScaleRequest {
    /// The input color.
    pub color: Color4,
    /// The per-component factor.
    pub factor: Vec<f64>,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// A `Color.randomize` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorRandomizeRequest {
    /// The input color.
    pub color: Color4,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
    /// The deterministic randomization seed.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub seed: Option<u64>,
    /// The minimum component offset.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub min: Option<Vec<f64>>,
    /// The maximum component offset.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max: Option<Vec<f64>>,
}

/// A `Color.apply` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorApplyRequest {
    /// The input color.
    pub color: Color4,
    /// The named color operation.
    pub op: String,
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
    pub space: Option<String>,
    /// The component index.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub component: Option<usize>,
    /// The component value.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
}

/// A `Color.gradient` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorGradientRequest {
    /// The gradient stops.
    pub stops: Vec<ColorStopInput>,
    /// The sample time.
    pub t: f64,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
    /// Whether the gradient repeats.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub repeat: Option<bool>,
}

/// A `Color.gradientChannel` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorGradientChannelRequest {
    /// The gradient stops.
    pub stops: Vec<ColorStopInput>,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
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

/// A `Color.offsetChannel` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorOffsetChannelRequest {
    /// The color keyframe channel.
    pub channel: Channel2d,
    /// The per-component delta.
    pub delta: Vec<f64>,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// A `Color.scaleChannel` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorScaleChannelRequest {
    /// The color keyframe channel.
    pub channel: Channel2d,
    /// The per-component factor.
    pub factor: Vec<f64>,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// A `Color.randomizeChannel` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorRandomizeChannelRequest {
    /// The color keyframe channel.
    pub channel: Channel2d,
    /// The color space (default `rgb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
    /// The deterministic randomization seed.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub seed: Option<u64>,
    /// The minimum component offset.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub min: Option<Vec<f64>>,
    /// The maximum component offset.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max: Option<Vec<f64>>,
}

/// A `Color.applyChannel` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorApplyChannelRequest {
    /// The color keyframe channel.
    pub channel: Channel2d,
    /// The named color operation.
    pub op: String,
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
    pub space: Option<String>,
    /// The component index.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub component: Option<usize>,
    /// The component value.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
}

/// A `Command.selectCommands` request.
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

/// A `Command.shiftCommands` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandShiftCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The shift delta.
    pub delta: f64,
}

/// A `Command.scaleCommands` request.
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

/// A `Command.reverseCommands` request.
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

/// A `Command.mergeCommands` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandMergeCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The merge tolerance.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub tolerance: Option<f64>,
}

/// A `Command.splitCommands` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandSplitCommandsRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The split time.
    pub at: f64,
}

/// A `Command.flattenCommands` request.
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
    pub mode: Option<String>,
    /// The constant value when `mode` is `value`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
}

/// A `Command.randomizeCommands` request.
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

/// A `Command.filterCommands` request.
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

/// A `Command.removeCommands` request.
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

/// A `Command.mapCommands` request.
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

/// A `Command.duplicateCommands` request.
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

/// A `Command.alignCommands` request.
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

/// A `Command.quantizeCommands` request.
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

/// A `Command.setEasing` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandSetEasingRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The easing function.
    pub easing: Easing,
}

/// A `Command.applyEasing` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandApplyEasingRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// The command kind.
    pub kind: StoryboardCommandKind,
    /// The easing function.
    pub easing: Easing,
    /// The sample count.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub samples: Option<usize>,
}

/// A `Command.applyBezier` request.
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

/// A `Timeline.new` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineNewRequest {}

/// A `Timeline.duration` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineDurationRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
}

/// A `Timeline.timeRange` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineTimeRangeRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
}

/// A `Timeline.shift` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineShiftRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
    /// The shift delta.
    pub delta: f64,
}

/// A `Timeline.scale` request.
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

/// A `Timeline.reverse` request.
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

/// A `Timeline.repeat` request.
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

/// A `Timeline.stagger` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineStaggerRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
    /// The stagger step.
    pub step: f64,
}

/// A `Timeline.slice` request.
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

/// A `Timeline.flush` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineFlushRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
}

/// A `Timeline.merge` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineMergeRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
    /// The other timeline.
    pub other: TimelineTree,
}

/// A `Timeline.add` request.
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

/// A `Timeline.group` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineGroupRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
    /// The child timeline to group.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub child: Option<TimelineTree>,
}

/// A `Timeline.allClips` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineAllClipsRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
}

/// A `Timeline.childCount` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineChildCountRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
}

/// A `Timeline.clipCount` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineClipCountRequest {
    /// The timeline tree.
    pub timeline: TimelineTree,
}

/// A `Keyframe.stagger` request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeStaggerRequest {
    /// The stagger index.
    pub index: usize,
    /// The stagger step.
    pub step: f64,
}

/// A `Keyframe.pulse` request.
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

/// A `Keyframe.scatter` request.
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
    pub min: Option<Vec<f64>>,
    /// The maximum corner.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max: Option<Vec<f64>>,
    /// The scatter spread.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub spread: Option<f64>,
}

/// A `Keyframe.flatten` request.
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
    pub axis: Option<String>,
    /// The flatten mode.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub mode: Option<String>,
    /// The constant value when `mode` is `value`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
}

/// A `Keyframe.scaleKeyframes` request.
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

/// A `Keyframe.offsetKeyframes` request.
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

/// A `Keyframe.mirror` request.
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
    pub axis: Option<String>,
    /// The mirror pivot value.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub pivot: Option<f64>,
}

/// A `Keyframe.randomize` request.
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
    pub axis: Option<String>,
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

/// A `Keyframe.reverseKeyframes` request.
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

/// A `Keyframe.repeatKeyframes` request.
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

/// A `Keyframe.loopKeyframes` request.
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

/// A `Keyframe.resampleKeyframes` request.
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

/// A `Keyframe.smoothKeyframes` request.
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

/// A `Keyframe.simplifyKeyframes` request.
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

/// A `Keyframe.alignKeyframes` request.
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

/// A `Keyframe.easeKeyframes` request.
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
    pub easing: Easing,
    /// The sample count.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub samples: Option<usize>,
}

/// A `Keyframe.mergeKeyframes` request.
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
    /// The vector value.
    pub value: Vector2,
}

/// A single 3D vector value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Vector3Result {
    /// The vector value.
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
    /// The color value.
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
