//! The osb_client high-level Rust clients: one class per contract tag with
//! `<X>Options` inputs, mirroring the generated osb_client clients in the other SDKs.
//!
//! The stateless classes wrap `crate::Client`; the superset [`Generator`] owns a
//! live runtime and exposes the handle-bound `Layer`, `Group`, `Sprite`,
//! `Animation` and `Sample` clients.

use serde::Serialize;
use serde_json::{json, Value};

use crate::error::Error;
use crate::models;

/// An easing evaluation request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ApplyEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The normalized time in `0.0..=1.0`.
    pub t: f64,
}

/// A circular-arc sampling request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ArcOptions {
    /// The arc centre.
    pub center: models::Vector2,
    /// The radius.
    pub radius: f64,
    /// The start angle in degrees.
    pub start_angle: f64,
    /// The sweep angle in degrees.
    pub sweep_angle: f64,
    /// The number of points (default `64`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
}

/// A sprite-atlas packing request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct AtlasOptions {
    /// The maximum atlas width in pixels.
    pub max_width: i32,
    /// The atlas output path.
    pub output: String,
    /// The frame image paths.
    pub paths: Vec<String>,
    /// The padding between frames in pixels (default `0`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub padding: Option<i32>,
}

/// A timing query against a beatmap model.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapTimeOptions {
    /// The beatmap model whose timing is queried.
    pub beatmap: models::Beatmap,
    /// The query time in milliseconds.
    pub time: f64,
}

/// A request that carries a beatmap model for property inspection.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapValueOptions {
    /// The beatmap model.
    pub beatmap: models::Beatmap,
}

/// A polygon boolean request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct BooleanOptions {
    /// The clip polygon.
    pub clip: Vec<models::Vector2>,
    /// The operation to apply.
    pub operation: models::BooleanOperation,
    /// The subject polygon.
    pub subject: Vec<models::Vector2>,
}

/// A request to sample a 2D camera.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dStateOptions {
    /// The camera to sample.
    pub camera: models::Camera2d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// Create an empty 3D camera value of the requested kind.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dCreateOptions {
    /// The camera projection (default perspective).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::Camera3dKind>,
}

/// Linearize a normalized device depth value through the camera's clip planes.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dLinearizeZOptions {
    /// The sampled camera state.
    pub camera: models::Camera3dState,
    /// The normalized device depth.
    pub z: f64,
}

/// Evaluate the camera's near/far distance fade opacity at a depth.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dOpacityAtOptions {
    /// The sampled camera state.
    pub camera: models::Camera3dState,
    /// The projected `w` distance.
    pub distance: f64,
}

/// A request to sample a 3D camera.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dStateOptions {
    /// The camera to sample.
    pub camera: models::Camera3d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// Project a 3D point through the camera into screen-space x, y, depth and w.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dToScreenSpaceOptions {
    /// The sampled camera state.
    pub camera: models::Camera3dState,
    /// The world-space point to project.
    pub point: models::Vector3,
    /// The world-view-projection transform.
    pub transform: models::Matrix4,
}

/// Rotate a color's HSL hue by the given angle in degrees.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorAdjustHueOptions {
    /// The input color.
    pub color: models::Color4,
    /// The hue rotation in degrees.
    pub degrees: f64,
}

/// Apply a named color operation to every keyframe in a color channel.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorApplyChannelOptions {
    /// The color keyframe channel.
    pub channel: models::Channel2d,
    /// The named color operation.
    pub op: String,
    /// The target alpha.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub alpha: Option<f64>,
    /// The operation amount.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
    /// The component index.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub component: Option<i32>,
    /// The hue rotation in degrees.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub degrees: Option<f64>,
    /// The second color for `mix`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub other: Option<models::Color4>,
    /// The color space.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
    /// The numeric component operand applied to each channel keyframe.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
    /// The mixing weight.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
}

/// Apply a named color operation to a single color.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorApplyOptions {
    /// The input color.
    pub color: models::Color4,
    /// The named color operation.
    pub op: String,
    /// The target alpha.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub alpha: Option<f64>,
    /// The operation amount.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
    /// The component index.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub component: Option<i32>,
    /// The hue rotation in degrees.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub degrees: Option<f64>,
    /// The second color for `mix`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub other: Option<models::Color4>,
    /// The color space.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
    /// The numeric component operand for the color operation.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
    /// The mixing weight.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
}

/// Return the color with its HSL hue rotated by 180 degrees.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorComplementOptions {
    /// The input color.
    pub color: models::Color4,
}

/// Reduce a color's HSL lightness by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorDarkenOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

/// Reduce a color's HSL saturation by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorDesaturateOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

/// Raise a color's alpha channel by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorFadeInOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

/// Set a color's alpha channel to the given alpha value.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorFadeOptions {
    /// The target alpha.
    pub alpha: f64,
    /// The input color.
    pub color: models::Color4,
}

/// Lower a color's alpha channel by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorFadeOutOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

/// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorFromSpaceOptions {
    /// The color components in the source space.
    pub value: Vec<f64>,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// Build a color keyframe channel by sampling a gradient across a time range.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorGradientChannelOptions {
    /// The gradient stops.
    pub stops: Vec<models::ColorStop>,
    /// The sample count (default `16`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// The range end.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// Whether the gradient repeats.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub repeat: Option<bool>,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
    /// The range start.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

/// Sample a multi-stop gradient at a normalized time in the chosen color space.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorGradientOptions {
    /// The gradient stops.
    pub stops: Vec<models::ColorStop>,
    /// The sample time.
    pub t: f64,
    /// Whether the gradient repeats.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub repeat: Option<bool>,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// Drop HSL saturation to zero while preserving lightness and alpha.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorGrayscaleOptions {
    /// The input color.
    pub color: models::Color4,
}

/// Invert RGB channels while keeping alpha unchanged.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorInvertOptions {
    /// The input color.
    pub color: models::Color4,
}

/// Raise a color's HSL lightness by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorLightenOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

/// Blend two colors using a weighted mix that accounts for alpha.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorMixOptions {
    /// The input color.
    pub color: models::Color4,
    /// The second color.
    pub other: models::Color4,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
    /// The mixing weight (default `0.5`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
}

/// Offset every keyframe in a color channel by a per-component delta.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorOffsetChannelOptions {
    /// The color keyframe channel.
    pub channel: models::Channel2d,
    /// The per-component delta.
    pub delta: Vec<f64>,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorOffsetOptions {
    /// The input color.
    pub color: models::Color4,
    /// The per-component delta.
    pub delta: Vec<f64>,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// Increase a color's alpha channel by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorOpacifyOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

/// Jitter every keyframe of a color channel within seeded per-component ranges.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorRandomizeChannelOptions {
    /// The color keyframe channel.
    pub channel: models::Channel2d,
    /// The maximum component offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max: Option<Vec<f64>>,
    /// The minimum component offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub min: Option<Vec<f64>>,
    /// The deterministic randomization seed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub seed: Option<i32>,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// Jitter a color's components within seeded per-component ranges in the chosen space.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorRandomizeOptions {
    /// The input color.
    pub color: models::Color4,
    /// The maximum component offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max: Option<Vec<f64>>,
    /// The minimum component offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub min: Option<Vec<f64>>,
    /// The deterministic randomization seed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub seed: Option<i32>,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// Rotate a color's HSL hue by the given angle in degrees.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorRotateHueOptions {
    /// The input color.
    pub color: models::Color4,
    /// The hue rotation in degrees.
    pub degrees: f64,
}

/// Raise a color's HSL saturation by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorSaturateOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

/// Multiply every keyframe of a color channel by a per-component factor.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorScaleChannelOptions {
    /// The color keyframe channel.
    pub channel: models::Channel2d,
    /// The per-component factor.
    pub factor: Vec<f64>,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// Multiply a color's components by a per-component factor in the chosen color space.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorScaleOptions {
    /// The input color.
    pub color: models::Color4,
    /// The per-component factor.
    pub factor: Vec<f64>,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// Replace one component of a color in the chosen color space.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorSetComponentOptions {
    /// The input color.
    pub color: models::Color4,
    /// The component index.
    pub component: i32,
    /// The new component value.
    pub value: f64,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// Mix a color toward black by the given weight.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorShadeOptions {
    /// The input color.
    pub color: models::Color4,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
    /// The shade weight (default `0.5`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
}

/// Mix a color toward white by the given weight.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorTintOptions {
    /// The input color.
    pub color: models::Color4,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
    /// The tint weight (default `0.5`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
}

/// Convert a color to an (x, y, z, w) tuple in the chosen color space.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorToSpaceOptions {
    /// The input color.
    pub color: models::Color4,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
}

/// Decrease a color's alpha channel by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorTransparentizeOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

/// Return a color with its alpha channel set to the given value.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorWithAlphaOptions {
    /// The target alpha.
    pub alpha: f64,
    /// The input color.
    pub color: models::Color4,
}

/// Snap command times to a beat grid and quantize scalar values to a step.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandAlignCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The beat duration.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub beat: Option<f64>,
    /// The alignment offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub offset: Option<f64>,
    /// The alignment subdivision.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub subdivision: Option<i32>,
    /// The value quantization step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value_step: Option<f64>,
}

/// Re-ease command spans using a cubic-bezier control curve.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandApplyBezierOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The command kind.
    pub kind: models::StoryboardCommandKind,
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
    /// The sample count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub samples: Option<i32>,
}

/// Re-ease command spans using the requested easing function.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandApplyEasingOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The easing function.
    pub easing: models::Easing,
    /// The command kind.
    pub kind: models::StoryboardCommandKind,
    /// The sample count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub samples: Option<i32>,
}

/// Clone a command set several times, shifting each copy by an offset in milliseconds.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandDuplicateCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The duplication count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// The duplication time offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub offset: Option<f64>,
}

/// Keep only commands matching the kind or time range.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandFilterCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The range end.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// A command kind filter.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The range start.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

/// Collapse commands to a single constant span using the chosen flatten mode.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandFlattenCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// A command kind filter.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The flatten mode.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mode: Option<String>,
    /// The constant value when `mode` is `value`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
}

/// Map scalar command values through a scale and offset transform.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandMapCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The value offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value_offset: Option<f64>,
    /// The value scale.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value_scale: Option<f64>,
}

/// Merge adjacent continuous commands of the same kind within a tolerance.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandMergeCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The merge tolerance.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tolerance: Option<f64>,
}

/// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandOptions {
    /// The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
    pub kind: String,
    /// The command start time in milliseconds.
    pub start_time: f64,
    /// The command end time in milliseconds.
    pub end_time: f64,
    /// The easing function.
    pub easing: models::Easing,
    /// The start value (scalar, point or color).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<serde_json::Value>,
    /// The end value (scalar, point or color).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<serde_json::Value>,
    /// The parameter kind for a `parameter` command.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parameter: Option<models::ParameterType>,
    /// An optional CSS-style cubic-bezier custom easing.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cubic_bezier: Option<models::CubicBezierEasing>,
    /// A typed end value (preferred over the legacy raw `end` field).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end_value: Option<models::CommandValue>,
    /// A typed start value (preferred over the legacy raw `start` field).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start_value: Option<models::CommandValue>,
}

/// Round command times and scalar values to the requested steps.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandQuantizeCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The time quantization step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub time_step: Option<f64>,
    /// The value quantization step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value_step: Option<f64>,
}

/// Add seeded jitter to command endpoint values within a range.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandRandomizeCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The randomization maximum.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max: Option<f64>,
    /// The randomization minimum.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub min: Option<f64>,
    /// The deterministic randomization seed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub seed: Option<i32>,
}

/// Remove commands matching the kind or time range.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandRemoveCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The range end.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// A command kind filter.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The range start.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

/// Reverse command order and values in time about a span.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandReverseCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The range end.
    pub end: f64,
    /// The range start.
    pub start: f64,
}

/// Scale command times about an anchor by a factor.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandScaleCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The scaling factor.
    pub factor: f64,
    /// The scaling anchor time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub anchor: Option<f64>,
}

/// Select commands matching a kind and/or time range without mutating the input.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandSelectCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The range end.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// A command kind filter.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The range start.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

/// Set the easing function on every command in the set.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandSetEasingOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The easing function.
    pub easing: models::Easing,
}

/// Shift every command's start and end time by a delta in milliseconds.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandShiftCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The shift delta.
    pub delta: f64,
}

/// Split commands spanning a time into two linear pieces.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandSplitCommandsOptions {
    /// The split time.
    pub at: f64,
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
}

/// A property query against a control point.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ControlPointValueOptions {
    /// The control point whose properties are queried.
    pub control_point: models::ControlPoint,
}

/// Create an animation sprite.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CreateAnimationOptions {
    /// The texture path (relative to the mapset).
    pub path: String,
    /// The number of frames.
    pub frames: i32,
    /// Delay between frames, in milliseconds.
    pub frame_delay: f64,
    /// How the animation loops.
    pub loop_type: models::OsbLoopType,
    /// The sprite anchor origin.
    pub origin: models::OsbOrigin,
    /// The initial position.
    pub position: models::Vector2,
    /// The target layer name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<String>,
}

/// Create a sound sample on a layer.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CreateSampleOptions {
    /// The sample path (relative to the mapset).
    pub path: String,
    /// The sample time in milliseconds.
    pub time: f64,
    /// The sample volume (`0..=100`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub volume: Option<f64>,
    /// The target layer name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<String>,
}

/// Create a sprite.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CreateSpriteOptions {
    /// The texture path (relative to the mapset).
    pub path: String,
    /// The sprite anchor origin.
    pub origin: models::OsbOrigin,
    /// The initial position; omitted means the sprite's default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub position: Option<models::Vector2>,
    /// The target layer name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<String>,
}

/// A curve hit-test request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CurveDistanceOptions {
    /// The curve.
    pub curve: models::CurveSpec,
    /// The query point.
    pub point: models::Vector2,
}

/// A curve offset request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CurveOffsetOptions {
    /// The curve.
    pub curve: models::CurveSpec,
    /// The signed offset along the curve's local normal.
    pub distance: f64,
}

/// A curve query.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CurveOptions {
    /// The curve.
    pub curve: models::CurveSpec,
}

/// A curve query at a parametric or arc-length position.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CurvePointOptions {
    /// The curve.
    pub curve: models::CurveSpec,
    /// The position in `0.0..=1.0`.
    pub t: f64,
    /// Sample by arc length instead of the raw parameter (default `false`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub by_arc_length: Option<bool>,
}

/// A curve sampling request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CurveSampleOptions {
    /// The number of points to sample.
    pub count: i32,
    /// The curve.
    pub curve: models::CurveSpec,
    /// Sample by arc length instead of the raw parameter (default `false`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub by_arc_length: Option<bool>,
}

/// A diagnostics request for the beatmap model.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct DiagnoseBeatmapOptions {
    /// The beatmap model.
    pub beatmap: models::Beatmap,
}

/// A diagnostics request for the storyboard model.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct DiagnoseStoryboardOptions {
    /// The storyboard model.
    pub storyboard: models::Storyboard,
}

/// Scale a difficulty setting between min, mid and max across difficulty 0..10.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct DifficultyRangeOptions {
    /// The difficulty setting value in `0..=10`.
    pub difficulty: f64,
    /// The output value at difficulty `10`.
    pub max: f64,
    /// The output value at difficulty `5`.
    pub mid: f64,
    /// The output value at difficulty `0`.
    pub min: f64,
}

/// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingAmplifyBezierOptions {
    /// The normalized time.
    pub t: f64,
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
    /// The amplification amount (default `2`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
}

/// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingAmplifyEasingOptions {
    /// The amplification amount.
    pub amount: f64,
    /// The easing function.
    pub easing: models::Easing,
    /// The normalized time.
    pub t: f64,
}

/// Evaluate a cubic-bezier easing curve at normalized time t.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingBezierValueOptions {
    /// The normalized time.
    pub t: f64,
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
}

/// Blend the outputs of two easing functions by an amount in 0..1.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingBlendEasingOptions {
    /// The first easing.
    pub a: models::Easing,
    /// The second easing.
    pub b: models::Easing,
    /// The normalized time.
    pub t: f64,
    /// The blend amount (default `0.5`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
}

/// Compose two easing functions as outer(inner(t)).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingComposeEasingOptions {
    /// The inner easing.
    pub inner: models::Easing,
    /// The outer easing.
    pub outer: models::Easing,
    /// The normalized time.
    pub t: f64,
}

/// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingMirrorEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The normalized time.
    pub t: f64,
}

/// Run an easing forward over the first half and backward over the second.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingPingPongEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The normalized time.
    pub t: f64,
}

/// Evaluate a piecewise easing remap defined by segments.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingRemapEasingOptions {
    /// The piecewise remap segments.
    pub segments: Vec<models::EasingSegment>,
    /// The normalized time.
    pub t: f64,
}

/// Tile an easing function a number of times across normalized time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingRepeatEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The normalized time.
    pub t: f64,
    /// The repeat count (default `2`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
}

/// Time-reverse an easing function while keeping the endpoints fixed.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingReverseEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The normalized time.
    pub t: f64,
}

/// Sample a cubic-bezier easing curve into a list of values.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingSampleBezierOptions {
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
    /// The sample count (default `8`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
}

/// Sample a named easing function into a list of evenly spaced values.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingSampleEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The sample count (default `8`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
}

/// Return the stagger offset for an element index and step.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingStaggerEasingOptions {
    /// The stagger index.
    pub index: i32,
    /// The stagger step.
    pub step: f64,
}

/// Evaluate an easing over a subrange by remapping normalized time before applying it.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingStretchEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The remap range start.
    pub from: f64,
    /// The normalized time.
    pub t: f64,
    /// The remap range end.
    pub to: f64,
}

/// A named-or-custom easing evaluation request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingValueOptions {
    /// The normalized time in `0.0..=1.0`.
    pub t: f64,
    /// A named easing (used when `cubicBezier` is absent).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub easing: Option<models::Easing>,
    /// A CSS-style cubic-bezier easing.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cubic_bezier: Option<models::CubicBezierEasing>,
}

/// An ellipse sampling request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EllipseOptions {
    /// The ellipse centre.
    pub center: models::Vector2,
    /// The horizontal radius.
    pub radius_x: f64,
    /// The vertical radius.
    pub radius_y: f64,
    /// The number of points (default `64`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
}

/// An image-sequence encoding request (frames -> video).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EncodeVideoOptions {
    /// The input filename pattern (e.g. `frames/frame_%04d.png`).
    pub input_pattern: String,
    /// The output video path.
    pub output: String,
    /// The frame rate.
    pub fps: f64,
    /// The video codec (default `libx264`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub codec: Option<String>,
    /// The constant-rate-factor quality (`0`-`51`; lower is better).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub crf: Option<i32>,
    /// The output pixel format (default `yuv420p`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pixel_format: Option<String>,
}

/// A direct `.osb` export request from raw text.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ExportOsbOptions {
    /// The `.osb` storyboard text to re-export.
    pub text: String,
    /// Optional writer/export settings.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<models::ExportSettings>,
}

/// A request to export a beatmap as `.osu` text.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ExportOsuOptions {
    /// The beatmap to serialize.
    pub beatmap: models::Beatmap,
}

/// A direct `.osb` export request from a storyboard model.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ExportStoryboardOptions {
    /// The storyboard model to export.
    pub storyboard: models::Storyboard,
    /// Optional writer/export settings.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<models::ExportSettings>,
}

/// An audio-extraction request (media -> audio file).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ExtractAudioOptions {
    /// The input media path.
    pub input: String,
    /// The output audio path (its extension selects the format).
    pub output: String,
}

/// A frame-extraction request (video -> image sequence).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ExtractFramesOptions {
    /// The input media path.
    pub input: String,
    /// The directory to write frames into.
    pub output_dir: String,
    /// The maximum number of frames to extract.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// The end time in seconds (exclusive).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The sampling rate (frames per second); defaults to the source rate.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fps: Option<f64>,
    /// Scale frames to this height.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub height: Option<i32>,
    /// The output pixel format (default `png` for frames).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pixel_format: Option<String>,
    /// The start time in seconds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// Scale frames to this width.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub width: Option<i32>,
}

/// Query the FFT frequency for an audio path or custom override.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct FftFrequencyOptions {
    /// A positive custom frequency override in hertz.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub custom_frequency: Option<f64>,
    /// Optional audio path (relative to the mapset root) to inspect.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
}

/// An FFT request against a `.wav` file.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct FftOptions {
    /// Path to the audio file.
    pub path: String,
    /// A normalization cut-off fraction in `0..=1`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cutoff: Option<f64>,
    /// The easing applied across the bins.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub easing: Option<models::Easing>,
    /// Number of raw FFT floating-point values (default 1024).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub floating_point_values: Option<i32>,
    /// A frequency cut-off in hertz.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub frequency_cutoff: Option<f64>,
    /// Output length multiplier (source default 10 for advanced sampling).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub length_multiplier: Option<i32>,
    /// Number of frequency bins.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub magnitudes: Option<i32>,
    /// Whether to duplicate each bin into separate channel values.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub split_channels: Option<bool>,
    /// Spectrum stretch factor (1.0 by default).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stretch: Option<f64>,
    /// Sample time in milliseconds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub time: Option<f64>,
}

/// A curve-fitting request: approximate a polyline with cubic Béziers.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct FitOptions {
    /// The points to fit.
    pub points: Vec<models::Vector2>,
    /// The maximum allowed deviation.
    pub tolerance: f64,
}

/// Configure generator context paths and metadata.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorContextOptions {
    /// The script base identifier.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub base_name: Option<String>,
    /// The filesystem context (`native` or `memory`; default `native`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub filesystem: Option<String>,
    /// The storyboard height in pixels (default `480`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub height: Option<f64>,
    /// The mapset root directory.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mapset_path: Option<String>,
    /// Whether the effect is marked multithreaded.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub multithreaded: Option<bool>,
    /// The script name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The project root directory.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub project_path: Option<String>,
    /// Optionally reseed the deterministic RNG.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub random_seed: Option<i32>,
    /// The storyboard folder name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub storyboard_folder: Option<String>,
    /// The storyboard width in pixels (default `640`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub width: Option<f64>,
}

/// An FFT request against the runtime's loaded audio.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GetFftOptions {
    /// Sample time in milliseconds.
    pub time: f64,
    /// Number of frequency bins.
    pub magnitudes: i32,
    /// A normalization cut-off fraction in `0..=1`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cutoff: Option<f64>,
    /// The easing applied across the bins.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub easing: Option<models::Easing>,
    /// Number of raw FFT floating-point values (default 1024).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub floating_point_values: Option<i32>,
    /// A frequency cut-off in hertz (enables advanced spectrum sampling).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub frequency_cutoff: Option<f64>,
    /// Output length multiplier (source default 10 for advanced sampling).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub length_multiplier: Option<i32>,
    /// Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// Whether to duplicate each bin into separate channel values.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub split_channels: Option<bool>,
    /// Spectrum stretch factor (1.0 by default).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stretch: Option<f64>,
}

/// The anchor offset for an origin.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GetOriginVectorOptions {
    /// The sprite anchor origin.
    pub origin: models::OsbOrigin,
    /// The sprite width.
    pub width: f64,
    /// The sprite height.
    pub height: f64,
}

/// Record a depth index on a group.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupAddIndexOptions {
    /// The index to record.
    pub index: f64,
}

/// Check whether a group's sampled bounds intersect the screen.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupBoundsOptions {
    /// The group bitmap size in pixels.
    pub size: models::Vector2,
    /// The sample time in milliseconds.
    pub time: f64,
    /// A custom storyboard bounds rectangle (defaults to the widescreen area).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bounds: Option<models::Box2>,
    /// An additional origin offset in texture pixels.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin_offset: Option<models::Vector2>,
}

/// Move a group to another osu! layer (`ChangePosition`).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupChangePositionOptions {
    /// The destination osu! layer.
    pub osb_layer: models::OsbLayer,
}

/// Clear commands of one kind on a group, optionally within a time range.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupClearCommandsOptions {
    /// The command kind to clear.
    pub kind: models::StoryboardCommandKind,
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub clean_cut: Option<bool>,
    /// The range start in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub from_time: Option<f64>,
    /// The range end in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub to_time: Option<f64>,
}

/// Clear all commands on a group, optionally within a time range.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupClearOptions {
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub clean_cut: Option<bool>,
    /// The range start in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub from_time: Option<f64>,
    /// The range end in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub to_time: Option<f64>,
}

/// Append a transform command to a group.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupCommandOptions {
    /// The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
    pub kind: String,
    /// The command start time in milliseconds.
    pub start_time: f64,
    /// The command end time in milliseconds.
    pub end_time: f64,
    /// The easing function.
    pub easing: models::Easing,
    /// The start value (scalar, point or color).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<serde_json::Value>,
    /// The end value (scalar, point or color).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<serde_json::Value>,
    /// The parameter kind for a `parameter` command.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parameter: Option<models::ParameterType>,
    /// An optional CSS-style cubic-bezier custom easing.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cubic_bezier: Option<models::CubicBezierEasing>,
    /// A typed end value (preferred over the legacy raw `end` field).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end_value: Option<models::CommandValue>,
    /// A typed start value (preferred over the legacy raw `start` field).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start_value: Option<models::CommandValue>,
}

/// Update a group's initial transform state.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupInitialStateOptions {
    /// The new initial additive flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub additive: Option<bool>,
    /// The new initial origin anchor offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub anchor: Option<models::Vector2>,
    /// The new initial color tint.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub color: Option<models::Color4>,
    /// The new initial horizontal-flip flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flip_h: Option<bool>,
    /// The new initial vertical-flip flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flip_v: Option<bool>,
    /// The new initial opacity in `0..=1`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub opacity: Option<f64>,
    /// The new initial position.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub position: Option<models::Vector2>,
    /// The new initial rotation in radians.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rotation: Option<f64>,
    /// The new initial scale.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub scale: Option<models::Vector2>,
}

/// Set a group's reverse-depth flag.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupReverseDepthOptions {
    /// Whether children are emitted in reverse order.
    pub value: bool,
}

/// Sample a group's transform at a time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupTimeOptions {
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A motion-graphics helper call: a helper `name` plus its input.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct HelperOptions {
    /// The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
    pub name: String,
    /// The helper's input (a keyframe channel, a command list, or its parameters).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub input: Option<serde_json::Value>,
}

/// An image processing request: read `path`, apply `options`, write `output`.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ImageProcessOptions {
    /// The processing options.
    pub options: models::ImageOptions,
    /// The output file path (its extension selects the format).
    pub output: String,
    /// The input file path.
    pub path: String,
}

/// Whether a rotated sprite's bounding box intersects the widescreen storyboard area.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct InScreenBoundsOptions {
    /// The sprite centre position.
    pub position: models::Vector2,
    /// The sprite size.
    pub size: models::Vector2,
    /// The rotation in radians.
    pub rotation: f64,
    /// The anchor offset (from `GetOriginVector`).
    pub origin: models::Vector2,
}

/// A request to copy or rename a path.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct IoTransferOptions {
    /// The source path.
    pub from: String,
    /// The destination path.
    pub to: String,
}

/// A request to write raw bytes to a file.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct IoWriteOptions {
    /// The bytes to write.
    pub content: Vec<i32>,
    /// The destination file path.
    pub path: String,
}

/// A request to write UTF-8 text to a file.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct IoWriteTextOptions {
    /// The UTF-8 text to write.
    pub content: String,
    /// The destination file path.
    pub path: String,
}

/// Snap keyframe times to a beat grid with optional offset and subdivision.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeAlignKeyframesOptions {
    /// The alignment beat duration.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub beat: Option<f64>,
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The alignment offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub offset: Option<f64>,
    /// The alignment subdivision.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub subdivision: Option<i32>,
}

/// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeEaseKeyframesOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The sample count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub samples: Option<i32>,
}

/// Collapse a keyframe channel to a constant value using the chosen mode.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeFlattenOptions {
    /// The channel axis.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub axis: Option<String>,
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The flatten mode.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mode: Option<String>,
    /// The constant value when `mode` is `value`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
}

/// Repeat a keyframe channel several times, optionally ping-ponging copies.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeLoopKeyframesOptions {
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The repeat count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// The range end time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// Whether repeats ping-pong.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ping_pong: Option<bool>,
    /// The range start time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

/// Blend a second keyframe channel into the first by the requested amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeMergeKeyframesOptions {
    /// The second keyframe channel.
    pub other: models::Channel2d,
    /// The merge amount.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
}

/// Reflect keyframe values about a pivot value.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeMirrorOptions {
    /// The channel axis.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub axis: Option<String>,
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The mirror pivot value.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pivot: Option<f64>,
}

/// Offset keyframe values by a scalar delta or a delta channel.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeOffsetKeyframesOptions {
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The offset delta.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub delta: Option<f64>,
    /// A delta channel for offsetting.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub delta_channel: Option<models::Channel2d>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
}

/// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframePulseOptions {
    /// The pulse amplitude.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amplitude: Option<f64>,
    /// The pulse base value.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub base: Option<f64>,
    /// The pulse duration.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub duration: Option<f64>,
    /// The pulse frequency.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub frequency: Option<f64>,
    /// The pulse phase.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<f64>,
    /// The sample step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub step: Option<f64>,
}

/// Add seeded jitter to keyframe values within the requested range and step.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeRandomizeOptions {
    /// The channel axis.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub axis: Option<String>,
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The randomization maximum.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max: Option<f64>,
    /// The randomization minimum.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub min: Option<f64>,
    /// The deterministic randomization seed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub seed: Option<i32>,
    /// The sample step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub step: Option<f64>,
}

/// Repeat a keyframe channel several times across a time span.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeRepeatKeyframesOptions {
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The repeat count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// The range end time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// Whether repeats ping-pong.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ping_pong: Option<bool>,
    /// The range start time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

/// Resample a keyframe channel to a fixed time step or sample count.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeResampleKeyframesOptions {
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The sample count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The sample step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub step: Option<f64>,
}

/// Reverse keyframe timing within a time range while preserving values.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeReverseKeyframesOptions {
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The range end time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The range start time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

/// Multiply keyframe values by a scaling factor.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeScaleKeyframesOptions {
    /// The scaling factor.
    pub factor: f64,
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
}

/// Generate seeded scattered 3D points around a center with a spread.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeScatterOptions {
    /// The point count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// The maximum corner.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max: Option<Vec<f64>>,
    /// The minimum corner.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub min: Option<Vec<f64>>,
    /// The deterministic randomization seed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub seed: Option<i32>,
    /// The scatter spread.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub spread: Option<f64>,
}

/// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeSimplifyKeyframesOptions {
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The decimal precision.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub decimals: Option<i32>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The simplification tolerance.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tolerance: Option<f64>,
}

/// Smooth keyframe values with a moving-average window.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeSmoothKeyframesOptions {
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The smoothing window size.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub window: Option<i32>,
}

/// Return the stagger offset for an element index and step.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeStaggerOptions {
    /// The stagger index.
    pub index: i32,
    /// The stagger step.
    pub step: f64,
}

/// Resolve or create a layer by name or index.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct LayerHandleOptions {
    /// The layer name. When supplied without an index, the layer is created on first use.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub osb_layer: Option<models::OsbLayer>,
    /// The layer index to look up, optionally constrained by `osbLayer`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub index: Option<i32>,
}

/// Create a 2D line node referencing a line texture with optional origin and bitmap size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Line2dCreateOptions {
    /// The line texture path.
    pub texture_path: String,
    /// The texture size used for scale conversion.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bitmap_size: Option<Vec<f64>>,
    /// The line anchor origin.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<models::OsbOrigin>,
    /// An optional line node name for generator lookups.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

/// Create a 3D line node referencing a line texture with optional origin and bitmap size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Line3dCreateOptions {
    /// The line texture path.
    pub texture_path: String,
    /// The texture size used for scale conversion.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bitmap_size: Option<Vec<f64>>,
    /// An optional line node name for generator lookups.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The line anchor origin id (`0..8`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<i32>,
}

/// A `Line3d.createEx` request (extended line with separate start/end thickness).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Line3dExCreateOptions {
    /// The body texture path.
    pub texture_path: String,
    /// The texture size used for scale conversion.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bitmap_size: Option<Vec<f64>>,
    /// Cap overlap distance.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cap_overlap: Option<f64>,
    /// Optional cap texture path.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cap_sprite: Option<String>,
    /// Minimum visible edge height.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub edge_overlap: Option<f64>,
    /// Optional edge texture path.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub edge_sprite: Option<String>,
    /// Whether the end cap is enabled.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub enable_end_cap: Option<bool>,
    /// Whether the start cap is enabled.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub enable_start_cap: Option<bool>,
    /// Initial end thickness multiplier.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end_thickness: Option<f64>,
    /// Whether caps rotate with the line direction.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub oriented_caps: Option<bool>,
    /// The line anchor origin id (`0..8`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<i32>,
    /// Initial start thickness multiplier.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start_thickness: Option<f64>,
}

/// A line-segment intersection request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct LineIntersectOptions {
    /// The first segment's start.
    pub a1: models::Vector2,
    /// The first segment's end.
    pub a2: models::Vector2,
    /// The second segment's start.
    pub b1: models::Vector2,
    /// The second segment's end.
    pub b2: models::Vector2,
}

/// Detect a repeating loop period in a channel or sample sequence.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct LoopDetectOptions {
    /// Maximum candidate period.
    pub max_period: f64,
    /// Minimum candidate period.
    pub min_period: f64,
    /// The sampled signal.
    pub samples: Vec<models::LoopSample>,
    /// Maximum allowed mismatch.
    pub tolerance: f64,
}

/// A stateless math operation: a function name plus its positional arguments.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathOptions {
    /// The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
    pub name: String,
    /// The positional arguments (numbers, vectors, matrices, quaternions, ...).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub args: Option<Vec<serde_json::Value>>,
}

/// Create a 2D mesh node with optional texture, origin and bitmap size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Mesh2dCreateOptions {
    /// The texture size used for scale conversion.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bitmap_size: Option<Vec<f64>>,
    /// A label for debugging.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The texture anchor origin.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<models::OsbOrigin>,
    /// The default texture path.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub texture_path: Option<String>,
}

/// Create a 3D mesh node with optional name, texture, origin and bitmap size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Mesh3dCreateOptions {
    /// A label for debugging.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

/// Append a child node to a 2D group node and return the updated node.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Node2dAddChildOptions {
    /// The child to append.
    pub child: models::Node2d,
    /// The node to update.
    pub node: models::Node2d,
}

/// Create an empty 2D group node with an optional name and layer.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Node2dCreateOptions {
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<models::OsbLayer>,
    /// A label for debugging.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

/// Return the 2D node subtree's keyframed time span.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Node2dTimeRangeOptions {
    /// The node to inspect.
    pub node: models::Node2d,
}

/// Append a child node to a 3D group node and return the updated node.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Node3dAddChildOptions {
    /// The child to append.
    pub child: models::Node3d,
    /// The node to update.
    pub node: models::Node3d,
}

/// A `Node3d.create` request: an empty group node.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Node3dCreateOptions {
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<models::OsbLayer>,
    /// A label for debugging.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

/// Return the 3D node subtree's keyframed time span.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Node3dTimeRangeOptions {
    /// The node to inspect.
    pub node: models::Node3d,
}

/// A request to sample a 2D node.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Object2dStateOptions {
    /// The node to sample.
    pub node: models::Node2d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// An `Object3d.rotationFlip` request: optionally negates a state's rotation.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Object3dRotationFlipOptions {
    /// The state to update.
    pub state: models::Object3dState,
    /// Whether to negate the rotation.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flip: Option<bool>,
}

/// A request to sample a 3D node.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Object3dStateOptions {
    /// The node to sample.
    pub node: models::Node3d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// An `.osu` optimization request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OptimizeOsuOptions {
    /// The `.osu` beatmap text.
    pub text: String,
}

/// An `.osb` optimization request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OptimizeRequestOptions {
    /// The optimization options.
    pub options: models::OptimizeOptions,
    /// The `.osb` storyboard text.
    pub text: String,
    /// Optional writer/export settings for the optimized `.osb` text.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<models::ExportSettings>,
}

/// A live-model optimization/export request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OptimizeStoryboardOptions {
    /// The optimization options.
    pub options: models::OptimizeOptions,
    /// The storyboard model (`Generator.storyboard` shape).
    pub storyboard: models::Storyboard,
    /// Optional writer/export settings for the optimized `.osb` text.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<models::ExportSettings>,
}

/// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OrientationResolveOptions {
    /// The projected sprite context.
    pub context: models::ProjectionContext,
    /// The orientation algorithm.
    pub orientation: models::SpriteOrientation,
}

/// Return an anchor origin's offset vector for an image size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OriginGetOriginVectorOptions {
    /// The image height.
    pub height: f64,
    /// The anchor origin.
    pub origin: models::OsbOrigin,
    /// The image width.
    pub width: f64,
}

/// Check whether a rotated sprite's bounds intersect the screen.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OriginInScreenBoundsOptions {
    /// The resolved origin offset.
    pub origin: models::Vector2,
    /// The sprite centre.
    pub position: models::Vector2,
    /// The rotation in radians.
    pub rotation: f64,
    /// The sprite size.
    pub size: models::Vector2,
}

/// Resolve a 3D anchor point relative to an image size and origin.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OriginResolveAnchor3dOptions {
    /// The anchor offset in texture pixels.
    pub anchor: models::Vector3,
    /// The image height.
    pub height: f64,
    /// The anchor origin.
    pub origin: models::OsbOrigin,
    /// The image width.
    pub width: f64,
}

/// Resolve a 2D anchor point relative to an image size and origin.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OriginResolveAnchorOptions {
    /// The anchor offset in texture pixels.
    pub anchor: models::Vector2,
    /// The image height.
    pub height: f64,
    /// The anchor origin.
    pub origin: models::OsbOrigin,
    /// The image width.
    pub width: f64,
}

/// An `.osz` export request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OszExportOptions {
    /// The files to pack (they are stored under their base names).
    pub files: Vec<String>,
    /// The output `.osz` path.
    pub output: String,
}

/// An `.osz` import request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OszImportOptions {
    /// The directory to extract into.
    pub output_dir: String,
    /// The `.osz` path.
    pub path: String,
}

/// A binary STL/GLB parsing request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ParseBytesOptions {
    /// The file bytes.
    pub bytes: Vec<i32>,
    /// Parsing/material options.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parse_options: Option<models::ObjParseOptions>,
}

/// A text-based OBJ parsing request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ParseObjOptions {
    /// The OBJ text.
    pub text: String,
    /// Parsing/material options.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parse_options: Option<models::ObjParseOptions>,
}

/// A request carrying a single file path.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct PathOptions {
    /// The input file path.
    pub path: String,
}

/// A deterministic random request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct RandomOptions {
    /// The exclusive upper bound.
    pub max: f64,
    /// The inclusive lower bound.
    pub min: f64,
}

/// A shape-rendering request: a canvas, a background and a shape list.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct RenderShapesOptions {
    /// The canvas width in pixels.
    pub width: i32,
    /// The canvas height in pixels.
    pub height: i32,
    /// The shapes to draw, in order.
    pub shapes: Vec<models::Shape>,
    /// The output file path (its extension selects the format).
    pub output: String,
    /// The background colour (default transparent).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub background: Option<models::RgbaColor>,
    /// Render at `n`x and downsample for anti-aliasing (default `1`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub supersample: Option<i32>,
}

/// Set a sample's excluded flag.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SampleExcludeOptions {
    /// Whether the sample is excluded from output.
    pub exclude: bool,
}

/// Write one sample to its `.osb` text line with writer settings.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SampleWriteOsbOptions {
    /// Optional writer/export settings.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<models::ExportSettings>,
}

/// Wire request for `Scene2d.activeCamera` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dActiveCameraOptions {
    /// The scene to inspect.
    pub scene: models::Scene2d,
    /// The query time in milliseconds (any time when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub time: Option<f64>,
}

/// Wire request for `Scene2d.addCamera` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dAddCameraOptions {
    /// The camera to add.
    pub camera: models::Camera2d,
    /// The scene to update.
    pub scene: models::Scene2d,
}

/// A `Scene2d.addChild` request: append a node to a scene's root.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dAddChildOptions {
    /// The node to append.
    pub child: models::Node2d,
    /// The scene to update.
    pub scene: models::Scene2d,
}

/// Wire request for `Scene2d.addTimeline` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dAddTimelineOptions {
    /// The scene to update.
    pub scene: models::Scene2d,
    /// The timeline to add.
    pub timeline: models::TimelineContext,
}

/// A `Scene2d.createNode` request: an empty group node.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dCreateNodeOptions {
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<models::OsbLayer>,
    /// A label for debugging.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

/// A `Scene2d.generate` request: a plain 2D scene.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dGenerateOptions {
    /// The 2D scene.
    pub input: models::Scene2d,
}

/// A `Scene2d.timeRange` request: read a scene's keyframed span.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dTimeRangeOptions {
    /// The scene to inspect.
    pub scene: models::Scene2d,
}

/// Wire request for `Scene3d.activeCamera` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dActiveCameraOptions {
    /// The scene to inspect.
    pub scene: models::Scene3d,
    /// The query time in milliseconds (any time when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub time: Option<f64>,
}

/// Wire request for `Scene3d.addCamera` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dAddCameraOptions {
    /// The camera to add.
    pub camera: models::Camera3d,
    /// The scene to update.
    pub scene: models::Scene3d,
}

/// A `Scene3d.addChild` request: append a node to a scene's root list.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dAddChildOptions {
    /// The node to append.
    pub child: models::Node3d,
    /// The scene to update.
    pub scene: models::Scene3d,
}

/// Wire request for `Scene3d.addTimeline` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dAddTimelineOptions {
    /// The scene to update.
    pub scene: models::Scene3d,
    /// The timeline to add.
    pub timeline: models::TimelineContext,
}

/// A `Scene3d.generate` request: a plain 3D scene.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dGenerateOptions {
    /// The 3D scene.
    pub input: models::Scene3d,
}

/// A `Scene3d.timeRange` request: read a scene's keyframed span.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dTimeRangeOptions {
    /// The scene to inspect.
    pub scene: models::Scene3d,
}

/// A Douglas-Peucker simplification request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SimplifyOptions {
    /// The polyline to simplify.
    pub points: Vec<models::Vector2>,
    /// The maximum deviation to allow.
    pub tolerance: f64,
}

/// Create a 2D sprite node value.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Sprite2dCreateOptions {
    /// The sprite texture path.
    pub texture_path: String,
    /// Whether the sprite composites additively.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub additive: Option<bool>,
    /// An optional sprite node name for generator lookups.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The 2D anchor origin.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<models::OsbOrigin>,
}

/// Create a 3D sprite node value.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Sprite3dCreateOptions {
    /// The sprite texture path.
    pub texture_path: String,
    /// Whether the sprite composites additively.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub additive: Option<bool>,
    /// An optional sprite node name for generator lookups.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The 3D anchor origin id (`0..8`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<i32>,
}

/// Generate procedural sprite resources and return the manifest of written files.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SpriteGenerateOptions {
    /// The sprite anchor in local `0..1` space.
    pub anchor: Vec<f64>,
    /// The source bitmap size.
    pub bitmap_size: models::Vector2,
    /// The projected sprite context.
    pub context: models::ProjectionContext,
    /// The output directory.
    pub out_dir: String,
    /// The subdivision strategy.
    pub projection: models::SpriteProjection,
    /// The source sprite path.
    pub source_path: String,
}

/// A sprite handle pair plus a sample time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SpriteTimeOptions {
    /// The sample time in milliseconds.
    pub time: f64,
}

/// Start a loop group.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct StartLoopGroupOptions {
    /// The loop start time in milliseconds.
    pub start_time: f64,
    /// The number of iterations.
    pub count: f64,
}

/// Start a trigger group.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct StartTriggerGroupOptions {
    /// The trigger name (matches a hit object).
    pub name: String,
    /// The trigger start time in milliseconds.
    pub start_time: f64,
    /// The trigger end time in milliseconds.
    pub end_time: f64,
    /// The trigger group index.
    pub group: i32,
}

/// A storyboard-to-video export request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct StoryboardVideoOptions {
    /// The output height in pixels.
    pub height: i32,
    /// The output video path.
    pub output: String,
    /// The directory textures are resolved against.
    pub resource_dir: String,
    /// The `.osb` storyboard text.
    pub text: String,
    /// The output width in pixels.
    pub width: i32,
    /// An optional audio track to mux.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub audio_path: Option<String>,
    /// The constant-rate-factor quality (`0`-`51`; lower is better).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub crf: Option<i32>,
    /// The end time in seconds (defaults to the storyboard's duration).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The frame rate (default `60`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fps: Option<f64>,
    /// The output pixel format (default `yuv420p`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pixel_format: Option<String>,
    /// The storyboard playfield width (default `640`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resolution_x: Option<f64>,
    /// The storyboard playfield height (default `480`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resolution_y: Option<f64>,
    /// The start time in seconds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

/// A polyline stroking request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct StrokeOptions {
    /// The centreline points.
    pub points: Vec<models::Vector2>,
    /// The total stroke width.
    pub width: f64,
    /// Whether the centreline is closed (default `false`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub closed: Option<bool>,
}

/// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SubdivisionOptions {
    /// The sprite anchor in local `0..1` space.
    pub anchor: Vec<f64>,
    /// The source bitmap size.
    pub bitmap_size: models::Vector2,
    /// The projected sprite context.
    pub context: models::ProjectionContext,
    /// The subdivision strategy.
    pub projection: models::SpriteProjection,
}

/// A text layout/plane request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TextLayoutOptions {
    /// The glyph atlas.
    pub atlas: models::GlyphAtlas,
    /// The text.
    pub text: String,
    /// The layout options.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layout_options: Option<models::TextOptions>,
}

/// A request carrying a block of text (an effect script, `.osu` or `.osb`).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TextRequestOptions {
    /// The text payload.
    pub text: String,
}

/// Add a keyframe channel clip to a timeline at a start time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineAddOptions {
    /// The channel to add as a clip.
    pub channel: models::Channel2d,
    /// The timeline tree.
    pub timeline: models::TimelineTree,
    /// The clip start time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

/// Return every clip in a timeline tree in shared time coordinates.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineAllClipsOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

/// Return the number of direct child timelines.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineChildCountOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

/// Return the total number of clips across a timeline tree.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineClipCountOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

/// Wire request for `TimelineContext.addCamera` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextAddCameraOptions {
    /// The camera to add.
    pub camera: models::SceneCameraValue,
    /// The timeline to update.
    pub timeline: models::TimelineContext,
}

/// Wire request for `TimelineContext.addScene` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextAddSceneOptions {
    /// The scene to add.
    pub scene: models::Scene,
    /// The timeline to update.
    pub timeline: models::TimelineContext,
}

/// Wire request for `TimelineContext.assignDifficulty` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextAssignDifficultyOptions {
    /// The `.osu` beatmap to assign as a difficulty.
    pub beatmap: models::Beatmap,
    /// The timeline to update.
    pub timeline: models::TimelineContext,
    /// The target mapset name (defaults to the active mapset).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mapset: Option<String>,
    /// Whether to select the newly assigned difficulty (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub select: Option<bool>,
}

/// Wire request for `TimelineContext.assignMapset` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextAssignMapsetOptions {
    /// The mapset to assign (replaces a same-named mapset).
    pub mapset: models::Mapset,
    /// The timeline to update.
    pub timeline: models::TimelineContext,
    /// Whether to select the newly assigned mapset (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub select: Option<bool>,
}

/// Wire request for `TimelineContext.create` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextCreateOptions {
    /// The timeline's end time in milliseconds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end_time: Option<f64>,
    /// The timeline's selection index.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub index: Option<i32>,
    /// An optional label for the timeline.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The timeline's start time in milliseconds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start_time: Option<f64>,
}

/// A timeline inspection request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextOptions {
    /// The timeline to inspect.
    pub timeline: models::TimelineContext,
}

/// Wire request for `TimelineContext.selectDifficulty` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextSelectDifficultyOptions {
    /// The difficulty name (`.osu` `version`) to activate.
    pub difficulty: String,
    /// The timeline to update.
    pub timeline: models::TimelineContext,
    /// The mapset name (defaults to the active mapset).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mapset: Option<String>,
}

/// Wire request for `TimelineContext.selectMapset` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextSelectMapsetOptions {
    /// The mapset name to activate.
    pub name: String,
    /// The timeline to update.
    pub timeline: models::TimelineContext,
}

/// A timeline context info query at a time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextTimeOptions {
    /// The timeline to inspect.
    pub timeline: models::TimelineContext,
    /// The time in milliseconds used for the BPM sample (default `0`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub time: Option<f64>,
}

/// Return a timeline tree's latest clip end time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineDurationOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

/// Flatten a timeline tree and resolve every clip to absolute time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineFlushOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

/// Add a child timeline group and return the updated timeline.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineGroupOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
    /// The child timeline to group.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub child: Option<models::TimelineTree>,
}

/// Overlay another timeline's clips and children onto a timeline.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineMergeOptions {
    /// The other timeline.
    pub other: models::TimelineTree,
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

/// Tile a timeline several times, optionally ping-ponging alternate copies.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineRepeatOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
    /// The repeat count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// Whether alternating copies ping-pong.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ping_pong: Option<bool>,
}

/// Reverse a timeline in time about a start and end time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineReverseOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
    /// The range end.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The range start.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

/// Scale a timeline in time about an anchor by a factor.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineScaleOptions {
    /// The scaling factor.
    pub factor: f64,
    /// The timeline tree.
    pub timeline: models::TimelineTree,
    /// The scaling anchor time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub anchor: Option<f64>,
}

/// Shift a timeline and its children by a delta in milliseconds.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineShiftOptions {
    /// The shift delta.
    pub delta: f64,
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

/// Extract a sub-timeline over a time range and rebase it to zero.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineSliceOptions {
    /// The slice start.
    pub start: f64,
    /// The timeline tree.
    pub timeline: models::TimelineTree,
    /// The slice end.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
}

/// Offset each clip in a timeline by an index times a step.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineStaggerOptions {
    /// The stagger step.
    pub step: f64,
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

/// Return a timeline's occupied start and end time, or null when empty.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineTimeRangeOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

/// A time query.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimeOptions {
    /// The time in milliseconds.
    pub time: f64,
}

/// A stateless `Beatmap.timingTicks` request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimingTickOptions {
    /// The beatmap model.
    pub beatmap: models::Beatmap,
    /// The range end time in milliseconds.
    pub end_time: f64,
    /// The subdivision count per beat (for example `4` for quarter beats).
    pub snap_divisor: i32,
    /// The range start time in milliseconds.
    pub start_time: f64,
}

/// Create a 2D triangle node with optional texture, origin and bitmap size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Triangle2dCreateOptions {
    /// The triangle texture path.
    pub texture_path: String,
    /// The texture size used for scale conversion.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bitmap_size: Option<Vec<f64>>,
    /// The triangle anchor origin.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<models::OsbOrigin>,
    /// An optional triangle node name for generator lookups.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

/// Create a 3D triangle node with optional texture, origin and bitmap size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Triangle3dCreateOptions {
    /// The triangle texture path.
    pub texture_path: String,
    /// The texture size used for scale conversion.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bitmap_size: Option<Vec<f64>>,
    /// An optional triangle node name for generator lookups.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The triangle anchor origin id (`0..8`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<i32>,
}

/// Wire request for `World.addCamera` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldAddCameraOptions {
    /// The camera to add.
    pub camera: models::SceneCameraValue,
    /// The world to update.
    pub world: models::World,
}

/// Wire request for `World.addScene` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldAddSceneOptions {
    /// The scene to add.
    pub scene: models::Scene,
    /// The world to update.
    pub world: models::World,
}

/// Wire request for `World.addTimeline` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldAddTimelineOptions {
    /// The timeline to add.
    pub timeline: models::TimelineContext,
    /// The world to update.
    pub world: models::World,
}

/// Wire request for `World.create` / `Generator.createWorld` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldCreateOptions {
    /// Optionally create an initial empty scene of this dimension in the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::DimensionKind>,
    /// An optional label for the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The world space configuration.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::WorldSpace>,
}

/// A world distance query (LOD/DOF).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldDistanceOptions {
    /// The distance in world units.
    pub distance: f64,
    /// The world to inspect.
    pub world: models::World,
}

/// Wire request for `World.generate` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldGenerateOptions {
    /// The world to bake.
    pub world: models::World,
    /// The bake options.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub options: Option<models::BakeOptions>,
}

/// A world inspection request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldOptions {
    /// The world to inspect.
    pub world: models::World,
}

/// A world active-selection query at a time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldTimeOptions {
    /// The world to inspect.
    pub world: models::World,
    /// The query time in milliseconds (any time when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub time: Option<f64>,
}

/// Global options for a Generator runtime.
#[derive(Clone, Debug, Default, Serialize)]
pub struct GeneratorOptions {
    /// The shared generator context options.
    #[serde(flatten)]
    pub context: GeneratorContextOptions,
    /// Optional transport configuration value.
    #[serde(skip)]
    pub configuration: Option<serde_json::Value>,
}

impl GeneratorOptions {
    /// Creates generator options with the given storyboard resolution.
    pub fn with_size(width: f64, height: f64) -> Self {
        let mut options = Self::default();
        options.context.width = Some(width);
        options.context.height = Some(height);
        options
    }
}

impl From<f64> for GeneratorOptions {
    fn from(width: f64) -> Self {
        Self::with_size(width, 480.0)
    }
}

impl From<(f64, f64)> for GeneratorOptions {
    fn from((width, height): (f64, f64)) -> Self {
        Self::with_size(width, height)
    }
}

impl From<GeneratorContextOptions> for GeneratorOptions {
    fn from(context: GeneratorContextOptions) -> Self {
        Self {
            context,
            configuration: None,
        }
    }
}

/// The stateless osb_client `Beatmap` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Beatmap;

impl Beatmap {
    /// Return the beat duration in milliseconds from the timing point active at a time.
    pub fn beat_duration_at(options: BeatmapTimeOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.beatDurationAt"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the beats per minute from the timing point active at a time.
    pub fn bpm_at(options: BeatmapTimeOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.bpmAt"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the control point active at a time, or no result when none applies.
    pub fn control_point_at(
        options: BeatmapTimeOptions,
    ) -> Result<models::OptionalControlPointResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.controlPointAt"));
        }
        crate::client::call::<models::OptionalControlPointResult>(request)
    }

    /// Return every timing and inherited control point in playback order.
    pub fn control_points(
        options: BeatmapValueOptions,
    ) -> Result<models::ControlPointsResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.controlPoints"));
        }
        crate::client::call::<models::ControlPointsResult>(request)
    }

    /// Scale a difficulty setting between min, mid and max across difficulty 0..10.
    pub fn difficulty_range(options: DifficultyRangeOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.difficultyRange"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the number of hit objects in the beatmap.
    pub fn hit_object_count(options: BeatmapValueOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.hitObjectCount"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the beatmap's hit objects with their geometry, timing and sample data.
    pub fn hit_objects(options: BeatmapValueOptions) -> Result<models::HitObjectsResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.hitObjects"));
        }
        crate::client::call::<models::HitObjectsResult>(request)
    }

    /// Return the beatmap's metadata, timing points and hit objects.
    pub fn info(options: BeatmapValueOptions) -> Result<models::Beatmap, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.info"));
        }
        crate::client::call::<models::Beatmap>(request)
    }

    /// Return the red (uninherited) timing point active at a time.
    pub fn timing_point_at(options: BeatmapTimeOptions) -> Result<models::ControlPoint, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.timingPointAt"));
        }
        crate::client::call::<models::ControlPoint>(request)
    }

    /// Return all red timing points in the beatmap.
    pub fn timing_points(
        options: BeatmapValueOptions,
    ) -> Result<models::TimingPointsResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.timingPoints"));
        }
        crate::client::call::<models::TimingPointsResult>(request)
    }

    /// Generate snap ticks across a time range using the beatmap's timing points.
    pub fn timing_ticks(options: TimingTickOptions) -> Result<models::TimingTicksResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.timingTicks"));
        }
        crate::client::call::<models::TimingTicksResult>(request)
    }
}

/// The stateless osb_client `Camera2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Camera2d;

impl Camera2d {
    /// Create an empty 2D camera value to keyframe in a scene.
    pub fn create() -> Result<models::Camera2d, Error> {
        let request = json!({ "op": "Camera2d.create" });
        crate::client::call::<models::Camera2d>(request)
    }

    /// Sample a 2D camera's position, zoom and rotation at a time.
    pub fn state_at(options: Camera2dStateOptions) -> Result<models::Camera2dState, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Camera2d.stateAt"));
        }
        crate::client::call::<models::Camera2dState>(request)
    }
}

/// The stateless osb_client `Camera3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Camera3d;

impl Camera3d {
    /// Create an empty 3D camera value of the requested kind.
    pub fn create(options: Camera3dCreateOptions) -> Result<models::Camera3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Camera3d.create"));
        }
        crate::client::call::<models::Camera3d>(request)
    }

    /// Linearize a normalized device depth value through the camera's clip planes.
    pub fn linearize_z(options: Camera3dLinearizeZOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Camera3d.linearizeZ"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Evaluate the camera's near/far distance fade opacity at a depth.
    pub fn opacity_at(options: Camera3dOpacityAtOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Camera3d.opacityAt"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Sample a 3D camera's projection and view state at a time.
    pub fn state_at(options: Camera3dStateOptions) -> Result<models::Camera3dState, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Camera3d.stateAt"));
        }
        crate::client::call::<models::Camera3dState>(request)
    }

    /// Project a 3D point through the camera into screen-space x, y, depth and w.
    pub fn to_screen_space(
        options: Camera3dToScreenSpaceOptions,
    ) -> Result<models::Vector4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Camera3d.toScreenSpace"));
        }
        crate::client::call::<models::Vector4>(request)
    }
}

/// The stateless osb_client `Color` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Color;

impl Color {
    /// Rotate a color's HSL hue by the given angle in degrees.
    pub fn adjust_hue(options: ColorAdjustHueOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.adjustHue"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Apply a named color operation to a single color.
    pub fn apply(options: ColorApplyOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.apply"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Apply a named color operation to every keyframe in a color channel.
    pub fn apply_channel(options: ColorApplyChannelOptions) -> Result<models::Channel2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.applyChannel"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Channel2d>(value)?)
    }

    /// Dispatch a raw color helper by name.
    pub fn call(options: HelperOptions) -> Result<serde_json::Value, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.call"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Return the color with its HSL hue rotated by 180 degrees.
    pub fn complement(options: ColorComplementOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.complement"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Reduce a color's HSL lightness by the given amount.
    pub fn darken(options: ColorDarkenOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.darken"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Reduce a color's HSL saturation by the given amount.
    pub fn desaturate(options: ColorDesaturateOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.desaturate"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Set a color's alpha channel to the given alpha value.
    pub fn fade(options: ColorFadeOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.fade"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Raise a color's alpha channel by the given amount.
    pub fn fade_in(options: ColorFadeInOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.fadeIn"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Lower a color's alpha channel by the given amount.
    pub fn fade_out(options: ColorFadeOutOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.fadeOut"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
    pub fn from_space(options: ColorFromSpaceOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.fromSpace"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Sample a multi-stop gradient at a normalized time in the chosen color space.
    pub fn gradient(options: ColorGradientOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.gradient"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Build a color keyframe channel by sampling a gradient across a time range.
    pub fn gradient_channel(
        options: ColorGradientChannelOptions,
    ) -> Result<models::Channel2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.gradientChannel"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Channel2d>(value)?)
    }

    /// Drop HSL saturation to zero while preserving lightness and alpha.
    pub fn grayscale(options: ColorGrayscaleOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.grayscale"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Invert RGB channels while keeping alpha unchanged.
    pub fn invert(options: ColorInvertOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.invert"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Raise a color's HSL lightness by the given amount.
    pub fn lighten(options: ColorLightenOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.lighten"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Blend two colors using a weighted mix that accounts for alpha.
    pub fn mix(options: ColorMixOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.mix"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
    pub fn offset(options: ColorOffsetOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.offset"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Offset every keyframe in a color channel by a per-component delta.
    pub fn offset_channel(options: ColorOffsetChannelOptions) -> Result<models::Channel2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.offsetChannel"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Channel2d>(value)?)
    }

    /// Increase a color's alpha channel by the given amount.
    pub fn opacify(options: ColorOpacifyOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.opacify"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    pub fn randomize(options: ColorRandomizeOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.randomize"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    pub fn randomize_channel(
        options: ColorRandomizeChannelOptions,
    ) -> Result<models::Channel2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.randomizeChannel"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Channel2d>(value)?)
    }

    /// Rotate a color's HSL hue by the given angle in degrees.
    pub fn rotate_hue(options: ColorRotateHueOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.rotateHue"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Raise a color's HSL saturation by the given amount.
    pub fn saturate(options: ColorSaturateOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.saturate"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Multiply a color's components by a per-component factor in the chosen color space.
    pub fn scale(options: ColorScaleOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.scale"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Multiply every keyframe of a color channel by a per-component factor.
    pub fn scale_channel(options: ColorScaleChannelOptions) -> Result<models::Channel2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.scaleChannel"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Channel2d>(value)?)
    }

    /// Replace one component of a color in the chosen color space.
    pub fn set_component(options: ColorSetComponentOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.setComponent"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Mix a color toward black by the given weight.
    pub fn shade(options: ColorShadeOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.shade"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Mix a color toward white by the given weight.
    pub fn tint(options: ColorTintOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.tint"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Convert a color to an (x, y, z, w) tuple in the chosen color space.
    pub fn to_space(options: ColorToSpaceOptions) -> Result<serde_json::Value, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.toSpace"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Decrease a color's alpha channel by the given amount.
    pub fn transparentize(options: ColorTransparentizeOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.transparentize"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Return a color with its alpha channel set to the given value.
    pub fn with_alpha(options: ColorWithAlphaOptions) -> Result<models::Color4, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.withAlpha"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }
}

/// The stateless osb_client `Command` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Command;

impl Command {
    /// Snap command times to a beat grid and quantize scalar values to a step.
    pub fn align_commands(
        options: CommandAlignCommandsOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.alignCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Re-ease command spans using a cubic-bezier control curve.
    pub fn apply_bezier(
        options: CommandApplyBezierOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.applyBezier"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Re-ease command spans using the requested easing function.
    pub fn apply_easing(
        options: CommandApplyEasingOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.applyEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Dispatch a raw storyboard command helper by name.
    pub fn call(options: HelperOptions) -> Result<Vec<models::StoryboardCommand>, Error> {
        helper_command_list("Command.call", options)
    }

    /// Clone a command set several times, shifting each copy by an offset in milliseconds.
    pub fn duplicate_commands(
        options: CommandDuplicateCommandsOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.duplicateCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Keep only commands matching the kind or time range.
    pub fn filter_commands(
        options: CommandFilterCommandsOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.filterCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Collapse commands to a single constant span using the chosen flatten mode.
    pub fn flatten_commands(
        options: CommandFlattenCommandsOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.flattenCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Map scalar command values through a scale and offset transform.
    pub fn map_commands(
        options: CommandMapCommandsOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.mapCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Merge adjacent continuous commands of the same kind within a tolerance.
    pub fn merge_commands(
        options: CommandMergeCommandsOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.mergeCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Round command times and scalar values to the requested steps.
    pub fn quantize_commands(
        options: CommandQuantizeCommandsOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.quantizeCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Add seeded jitter to command endpoint values within a range.
    pub fn randomize_commands(
        options: CommandRandomizeCommandsOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.randomizeCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Remove commands matching the kind or time range.
    pub fn remove_commands(
        options: CommandRemoveCommandsOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.removeCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Reverse command order and values in time about a span.
    pub fn reverse_commands(
        options: CommandReverseCommandsOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.reverseCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Scale command times about an anchor by a factor.
    pub fn scale_commands(
        options: CommandScaleCommandsOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.scaleCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Select commands matching a kind and/or time range without mutating the input.
    pub fn select_commands(
        options: CommandSelectCommandsOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.selectCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Set the easing function on every command in the set.
    pub fn set_easing(
        options: CommandSetEasingOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.setEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Shift every command's start and end time by a delta in milliseconds.
    pub fn shift_commands(
        options: CommandShiftCommandsOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.shiftCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Split commands spanning a time into two linear pieces.
    pub fn split_commands(
        options: CommandSplitCommandsOptions,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.splitCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }
}

/// The stateless osb_client `ControlPoint` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct ControlPoint;

impl ControlPoint {
    /// Return the control point's effective beats per minute.
    pub fn bpm(options: ControlPointValueOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("ControlPoint.bpm"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return whether the control point is inherited rather than a red timing point.
    pub fn is_inherited(options: ControlPointValueOptions) -> Result<bool, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("ControlPoint.isInherited"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<bool>(value)?)
    }
}

/// The stateless osb_client `Core` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Core;

impl Core {
    /// Evaluate a named easing function at a normalized time in 0..1.
    pub fn apply_easing(options: ApplyEasingOptions) -> Result<f64, Error> {
        crate::Client::apply_easing(options.easing, options.t)
    }

    /// Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
    pub fn easing_value(options: EasingValueOptions) -> Result<f64, Error> {
        crate::Client::easing_value(options.t, options.easing, options.cubic_bezier)
    }

    /// Return the anchor offset vector for an osu! origin at the given image size.
    pub fn get_origin_vector(options: GetOriginVectorOptions) -> Result<models::Vector2, Error> {
        crate::Client::get_origin_vector(options.origin, options.width, options.height)
    }

    /// Check whether a rotated sprite's bounds intersect the screen.
    pub fn in_screen_bounds(options: InScreenBoundsOptions) -> Result<bool, Error> {
        crate::Client::in_screen_bounds(
            options.position,
            options.size,
            options.rotation,
            options.origin,
        )
    }

    /// Evaluate a scalar or vector math operation through the stateless math surface.
    pub fn math(options: MathOptions) -> Result<models::MathResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Core.math"));
        }
        crate::client::call::<models::MathResult>(request)
    }

    /// Return the native osbTK engine version string.
    pub fn version() -> Result<String, Error> {
        crate::Client::version()
    }
}

/// The stateless osb_client `Curve` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Curve;

impl Curve {
    /// Sample points along a circular arc defined by center, radius and sweep angle.
    pub fn arc(options: ArcOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_arc(
            options.center,
            options.radius,
            options.start_angle,
            options.sweep_angle,
            options.count.unwrap_or(64).max(0) as usize,
        )
    }

    /// Combine two closed contours with a boolean polygon operation.
    pub fn boolean(options: BooleanOptions) -> Result<models::ContourListResult, Error> {
        crate::Client::curve_boolean(options.subject, options.clip, options.operation)
    }

    /// Return the axis-aligned bounding box of a curve or polyline.
    pub fn bounding_box(options: CurveOptions) -> Result<models::Box2, Error> {
        crate::Client::curve_bounding_box(options.curve)
    }

    /// Return the signed curvature of the curve at parameter t.
    pub fn curvature(options: CurvePointOptions) -> Result<f64, Error> {
        crate::Client::curve_curvature(options.curve, options.t)
    }

    /// Return the shortest distance from a point to the curve.
    pub fn distance_to(options: CurveDistanceOptions) -> Result<f64, Error> {
        crate::Client::curve_distance_to(options.curve, options.point)
    }

    /// Sample points around an ellipse defined by center and radii.
    pub fn ellipse(options: EllipseOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_ellipse(
            options.center,
            options.radius_x,
            options.radius_y,
            options.count.unwrap_or(64).max(0) as usize,
        )
    }

    /// Fit cubic Bezier segments to a polyline within a tolerance.
    pub fn fit(options: FitOptions) -> Result<models::FitResult, Error> {
        crate::Client::curve_fit(options.points, options.tolerance)
    }

    /// Flatten a curve into a polyline of points.
    pub fn flatten(options: CurveOptions) -> Result<models::PointListResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Curve.flatten"));
        }
        crate::client::call::<models::PointListResult>(request)
    }

    /// Return the arc length of the curve.
    pub fn length(options: CurveOptions) -> Result<f64, Error> {
        crate::Client::curve_length(options.curve)
    }

    /// Return the intersection of two line segments, or null when they do not cross.
    pub fn line_intersect(
        options: LineIntersectOptions,
    ) -> Result<models::OptionalPointResult, Error> {
        crate::Client::line_intersect(options.a1, options.a2, options.b1, options.b2)
    }

    /// Return the unit normal vector at parameter t.
    pub fn normal(options: CurvePointOptions) -> Result<models::Vector2, Error> {
        crate::Client::curve_normal(options.curve, options.t)
    }

    /// Offset a curve along its normal by a distance.
    pub fn offset(options: CurveOffsetOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_offset(options.curve, options.distance)
    }

    /// Evaluate the curve at t parametrically or by arc length.
    pub fn point(options: CurvePointOptions) -> Result<models::Vector2, Error> {
        crate::Client::curve_point(
            options.curve,
            options.t,
            options.by_arc_length.unwrap_or(false),
        )
    }

    /// Sample evenly spaced points along the curve.
    pub fn sample(options: CurveSampleOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_sample(
            options.curve,
            options.count as usize,
            options.by_arc_length.unwrap_or(false),
        )
    }

    /// Build the closed outline of a stroked polyline with the given width.
    pub fn stroke(options: StrokeOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_stroke(
            options.points,
            options.width,
            options.closed.unwrap_or(false),
        )
    }

    /// Return the unit tangent vector at parameter t.
    pub fn tangent(options: CurvePointOptions) -> Result<models::Vector2, Error> {
        crate::Client::curve_tangent(options.curve, options.t)
    }
}

/// The stateless osb_client `Diagnostics` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Diagnostics;

impl Diagnostics {
    /// Diagnose a beatmap model for timing, structure and metadata issues.
    pub fn diagnose_beatmap(
        options: DiagnoseBeatmapOptions,
    ) -> Result<models::DiagnosticReport, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Diagnostics.diagnoseBeatmap"));
        }
        crate::client::call::<models::DiagnosticReport>(request)
    }

    /// Diagnose .osb storyboard text for parse and authoring issues.
    pub fn diagnose_osb(options: TextRequestOptions) -> Result<models::DiagnosticReport, Error> {
        crate::Client::diagnose_osb(&options.text)
    }

    /// Diagnose .osu beatmap text for timing and structure issues.
    pub fn diagnose_osu(options: TextRequestOptions) -> Result<models::DiagnosticReport, Error> {
        crate::Client::diagnose_osu(&options.text)
    }

    /// Diagnose a storyboard model for command, timing and overlap issues.
    pub fn diagnose_storyboard(
        options: DiagnoseStoryboardOptions,
    ) -> Result<models::DiagnosticReport, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Diagnostics.diagnoseStoryboard"));
        }
        crate::client::call::<models::DiagnosticReport>(request)
    }
}

/// The stateless osb_client `Easing` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Easing;

impl Easing {
    /// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
    pub fn amplify_bezier(options: EasingAmplifyBezierOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.amplifyBezier"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
    pub fn amplify_easing(options: EasingAmplifyEasingOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.amplifyEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Evaluate a cubic-bezier easing curve at normalized time t.
    pub fn bezier_value(options: EasingBezierValueOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.bezierValue"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Blend the outputs of two easing functions by an amount in 0..1.
    pub fn blend_easing(options: EasingBlendEasingOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.blendEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Dispatch a raw easing helper by name.
    pub fn call(options: HelperOptions) -> Result<serde_json::Value, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.call"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Compose two easing functions as outer(inner(t)).
    pub fn compose_easing(options: EasingComposeEasingOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.composeEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
    pub fn mirror_easing(options: EasingMirrorEasingOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.mirrorEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Run an easing forward over the first half and backward over the second.
    pub fn ping_pong_easing(options: EasingPingPongEasingOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.pingPongEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Evaluate a piecewise easing remap defined by segments.
    pub fn remap_easing(options: EasingRemapEasingOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.remapEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Tile an easing function a number of times across normalized time.
    pub fn repeat_easing(options: EasingRepeatEasingOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.repeatEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Time-reverse an easing function while keeping the endpoints fixed.
    pub fn reverse_easing(options: EasingReverseEasingOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.reverseEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Sample a cubic-bezier easing curve into a list of values.
    pub fn sample_bezier(options: EasingSampleBezierOptions) -> Result<serde_json::Value, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.sampleBezier"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Sample a named easing function into a list of evenly spaced values.
    pub fn sample_easing(options: EasingSampleEasingOptions) -> Result<serde_json::Value, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.sampleEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Return the stagger offset for an element index and step.
    pub fn stagger_easing(options: EasingStaggerEasingOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.staggerEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Evaluate an easing over a subrange by remapping normalized time before applying it.
    pub fn stretch_easing(options: EasingStretchEasingOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.stretchEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }
}

/// The stateless osb_client `Helpers` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Helpers;

impl Helpers {
    /// Dispatch a shared motion-graphics helper by name with a raw input object.
    pub fn call(options: HelperOptions) -> Result<serde_json::Value, Error> {
        helper("Helpers.call", options)
    }

    /// Dispatch a storyboard command helper such as select, shift or merge by name.
    pub fn commands(options: HelperOptions) -> Result<Vec<models::StoryboardCommand>, Error> {
        helper_command_list("Helpers.commands", options)
    }

    /// Dispatch a keyframe channel helper such as flatten, scale or align by name.
    pub fn keyframes(options: HelperOptions) -> Result<serde_json::Value, Error> {
        helper("Helpers.keyframes", options)
    }
}

/// The stateless osb_client `IO` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct IO;

impl IO {
    /// Copy a file from one path to another.
    pub fn copy(options: IoTransferOptions) -> Result<(), Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.copy"));
        }
        let _ = crate::client::call::<serde_json::Value>(request)?;
        Ok(())
    }

    /// Create a directory and any missing parents.
    pub fn create_dir_all(options: PathOptions) -> Result<(), Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.createDirAll"));
        }
        let _ = crate::client::call::<serde_json::Value>(request)?;
        Ok(())
    }

    /// Detect the host environment the filesystem bridge is running in.
    pub fn environment() -> Result<String, Error> {
        let request = json!({ "op": "IO.environment" });
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<String>(value)?)
    }

    /// Whether a path exists.
    pub fn exists(options: PathOptions) -> Result<bool, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.exists"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<bool>(value)?)
    }

    /// Return the size of a file in bytes.
    pub fn file_size(options: PathOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.fileSize"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.
    pub fn install_global_host() -> Result<String, Error> {
        let request = json!({ "op": "IO.installGlobalHost" });
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<String>(value)?)
    }

    /// Whether a path is a directory.
    pub fn is_dir(options: PathOptions) -> Result<bool, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.isDir"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<bool>(value)?)
    }

    /// Whether a path is a regular file.
    pub fn is_file(options: PathOptions) -> Result<bool, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.isFile"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<bool>(value)?)
    }

    /// List a directory's entry names, sorted.
    pub fn list(options: PathOptions) -> Result<models::IoListResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.list"));
        }
        crate::client::call::<models::IoListResult>(request)
    }

    /// Read a file into a byte array.
    pub fn read(options: PathOptions) -> Result<models::IoReadResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.read"));
        }
        crate::client::call::<models::IoReadResult>(request)
    }

    /// Read a file into a UTF-8 string.
    pub fn read_string(options: PathOptions) -> Result<String, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.readString"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<String>(value)?)
    }

    /// Remove a directory and everything inside it.
    pub fn remove_dir_all(options: PathOptions) -> Result<(), Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.removeDirAll"));
        }
        let _ = crate::client::call::<serde_json::Value>(request)?;
        Ok(())
    }

    /// Remove a file.
    pub fn remove_file(options: PathOptions) -> Result<(), Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.removeFile"));
        }
        let _ = crate::client::call::<serde_json::Value>(request)?;
        Ok(())
    }

    /// Rename or move a file from one path to another.
    pub fn rename(options: IoTransferOptions) -> Result<(), Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.rename"));
        }
        let _ = crate::client::call::<serde_json::Value>(request)?;
        Ok(())
    }

    /// Write bytes to a file and return whether the content was written, the written content and resolved path.
    pub fn write(options: IoWriteOptions) -> Result<models::IoWriteResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.write"));
        }
        crate::client::call::<models::IoWriteResult>(request)
    }

    /// Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
    pub fn write_string(options: IoWriteTextOptions) -> Result<models::IoWriteTextResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.writeString"));
        }
        crate::client::call::<models::IoWriteTextResult>(request)
    }
}

/// The stateless osb_client `Image` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Image;

impl Image {
    /// Read an image's dimensions and format metadata from a file path.
    pub fn info(options: PathOptions) -> Result<models::ImageInfo, Error> {
        crate::Client::image_info(&options.path)
    }

    /// Apply image filters, transforms and effects and write the result to an output path.
    pub fn process(options: ImageProcessOptions) -> Result<models::ImageInfo, Error> {
        crate::Client::image_process(&options.path, &options.output, options.options)
    }
}

/// The stateless osb_client `ImageGen` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct ImageGen;

impl ImageGen {
    /// Pack frame images into a sprite atlas and return its frames and output metadata.
    pub fn pack_atlas(options: AtlasOptions) -> Result<models::AtlasResult, Error> {
        crate::Client::pack_atlas(models::AtlasRequest {
            max_width: options.max_width,
            output: options.output,
            padding: options.padding.map(Some),
            paths: options.paths,
        })
    }

    /// Render vector shapes into an image and return its dimensions and metadata.
    pub fn render_shapes(options: RenderShapesOptions) -> Result<models::ImageInfo, Error> {
        crate::Client::render_shapes(models::RenderShapesRequest {
            background: options.background.map(|value| Some(Box::new(value))),
            height: options.height,
            output: options.output,
            shapes: options.shapes,
            supersample: options.supersample.map(Some),
            width: options.width,
        })
    }
}

/// The stateless osb_client `Keyframe` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Keyframe;

impl Keyframe {
    /// Snap keyframe times to a beat grid with optional offset and subdivision.
    pub fn align_keyframes(
        options: KeyframeAlignKeyframesOptions,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.alignKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Dispatch a raw keyframe helper by name.
    pub fn call(options: HelperOptions) -> Result<serde_json::Value, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.call"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
    pub fn ease_keyframes(
        options: KeyframeEaseKeyframesOptions,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.easeKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Collapse a keyframe channel to a constant value using the chosen mode.
    pub fn flatten(
        options: KeyframeFlattenOptions,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.flatten"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    pub fn loop_keyframes(
        options: KeyframeLoopKeyframesOptions,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.loopKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Blend a second keyframe channel into the first by the requested amount.
    pub fn merge_keyframes(
        options: KeyframeMergeKeyframesOptions,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.mergeKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Reflect keyframe values about a pivot value.
    pub fn mirror(options: KeyframeMirrorOptions) -> Result<models::KeyframeTransformValue, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.mirror"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Offset keyframe values by a scalar delta or a delta channel.
    pub fn offset_keyframes(
        options: KeyframeOffsetKeyframesOptions,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.offsetKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    pub fn pulse(options: KeyframePulseOptions) -> Result<models::Channel2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.pulse"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Channel2d>(value)?)
    }

    /// Add seeded jitter to keyframe values within the requested range and step.
    pub fn randomize(
        options: KeyframeRandomizeOptions,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.randomize"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Repeat a keyframe channel several times across a time span.
    pub fn repeat_keyframes(
        options: KeyframeRepeatKeyframesOptions,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.repeatKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Resample a keyframe channel to a fixed time step or sample count.
    pub fn resample_keyframes(
        options: KeyframeResampleKeyframesOptions,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.resampleKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Reverse keyframe timing within a time range while preserving values.
    pub fn reverse_keyframes(
        options: KeyframeReverseKeyframesOptions,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.reverseKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Multiply keyframe values by a scaling factor.
    pub fn scale_keyframes(
        options: KeyframeScaleKeyframesOptions,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.scaleKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Generate seeded scattered 3D points around a center with a spread.
    pub fn scatter(options: KeyframeScatterOptions) -> Result<Vec<models::Vector3>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.scatter"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::Vector3>>(value)?)
    }

    /// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
    pub fn simplify_keyframes(
        options: KeyframeSimplifyKeyframesOptions,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.simplifyKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Smooth keyframe values with a moving-average window.
    pub fn smooth_keyframes(
        options: KeyframeSmoothKeyframesOptions,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.smoothKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Return the stagger offset for an element index and step.
    pub fn stagger(options: KeyframeStaggerOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.stagger"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }
}

/// The stateless osb_client `Line2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Line2d;

impl Line2d {
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    pub fn create(options: Line2dCreateOptions) -> Result<models::Node2d, Error> {
        crate::Client::line2d_create(models::Line2dCreateRequest {
            texture_path: options.texture_path,
            origin: options.origin.map(Some),
            bitmap_size: options.bitmap_size.map(Some),
            name: Some(options.name),
        })
    }
}

/// The stateless osb_client `Line3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Line3d;

impl Line3d {
    /// Create a 3D line node referencing a line texture with optional origin and bitmap size.
    pub fn create(options: Line3dCreateOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Line3d.create"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    pub fn create_ex(options: Line3dExCreateOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Line3d.createEx"));
        }
        crate::client::call::<models::Node3d>(request)
    }
}

/// The stateless osb_client `Loop` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Loop;

impl Loop {
    /// Detect a repeating loop period in a channel or sample sequence.
    pub fn detect(options: LoopDetectOptions) -> Result<models::LoopDetectResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Loop.detect"));
        }
        crate::client::call::<models::LoopDetectResult>(request)
    }
}

/// The stateless osb_client `Media` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Media;

impl Media {
    /// Encode an image sequence into a video file and return its media metadata.
    pub fn encode_video(options: EncodeVideoOptions) -> Result<models::MediaInfo, Error> {
        crate::Client::encode_video(models::EncodeVideoRequest {
            codec: options.codec.map(Some),
            crf: options.crf.map(Some),
            fps: options.fps,
            input_pattern: options.input_pattern,
            output: options.output,
            pixel_format: options.pixel_format.map(Some),
        })
    }

    /// Render storyboard text or a model into a video file and return its media metadata.
    pub fn export_storyboard(options: StoryboardVideoOptions) -> Result<models::MediaInfo, Error> {
        crate::Client::export_storyboard_video(models::StoryboardVideoRequest {
            audio_path: options.audio_path.map(Some),
            crf: options.crf.map(Some),
            end: options.end.map(Some),
            fps: options.fps.map(Some),
            height: options.height,
            output: options.output,
            pixel_format: options.pixel_format.map(Some),
            resolution_x: options.resolution_x.map(Some),
            resolution_y: options.resolution_y.map(Some),
            resource_dir: options.resource_dir,
            start: options.start.map(Some),
            text: options.text,
            width: options.width,
        })
    }

    /// Extract the audio track from a media file to the requested output path.
    pub fn extract_audio(options: ExtractAudioOptions) -> Result<(), Error> {
        crate::Client::extract_audio(&options.input, &options.output)
    }

    /// Extract image frames from a video file and return the frame count.
    pub fn extract_frames(options: ExtractFramesOptions) -> Result<models::FrameResult, Error> {
        crate::Client::extract_frames(models::ExtractFramesRequest {
            count: options.count.map(Some),
            end: options.end.map(Some),
            fps: options.fps.map(Some),
            height: options.height.map(Some),
            input: options.input,
            output_dir: options.output_dir,
            pixel_format: options.pixel_format.map(Some),
            start: options.start.map(Some),
            width: options.width.map(Some),
        })
    }

    /// Read a media file's container, stream and duration metadata.
    pub fn info(options: PathOptions) -> Result<models::MediaInfo, Error> {
        crate::Client::media_info(&options.path)
    }
}

/// The stateless osb_client `Mesh2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Mesh2d;

impl Mesh2d {
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    pub fn create(options: Mesh2dCreateOptions) -> Result<models::Node2d, Error> {
        crate::Client::mesh2d_create(models::Mesh2dCreateRequest {
            name: options.name.map(Some),
            texture_path: options.texture_path.map(Some),
            origin: options.origin.map(Some),
            bitmap_size: options.bitmap_size.map(Some),
        })
    }
}

/// The stateless osb_client `Mesh3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Mesh3d;

impl Mesh3d {
    /// Create a 3D mesh node with optional name, texture, origin and bitmap size.
    pub fn create(options: Mesh3dCreateOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Mesh3d.create"));
        }
        crate::client::call::<models::Node3d>(request)
    }
}

/// The stateless osb_client `Node2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Node2d;

impl Node2d {
    /// Append a child node to a 2D group node and return the updated node.
    pub fn add_child(options: Node2dAddChildOptions) -> Result<models::Node2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Node2d.addChild"));
        }
        crate::client::call::<models::Node2d>(request)
    }

    /// Create an empty 2D group node with an optional name and layer.
    pub fn create(options: Node2dCreateOptions) -> Result<models::Node2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Node2d.create"));
        }
        crate::client::call::<models::Node2d>(request)
    }

    /// Return the 2D node subtree's keyframed time span.
    pub fn time_range(options: Node2dTimeRangeOptions) -> Result<models::TimeRangeResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Node2d.timeRange"));
        }
        crate::client::call::<models::TimeRangeResult>(request)
    }
}

/// The stateless osb_client `Node3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Node3d;

impl Node3d {
    /// Append a child node to a 3D group node and return the updated node.
    pub fn add_child(options: Node3dAddChildOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Node3d.addChild"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Create an empty 3D group node with an optional name and layer.
    pub fn create(options: Node3dCreateOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Node3d.create"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Return the 3D node subtree's keyframed time span.
    pub fn time_range(options: Node3dTimeRangeOptions) -> Result<models::TimeRangeResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Node3d.timeRange"));
        }
        crate::client::call::<models::TimeRangeResult>(request)
    }
}

/// The stateless osb_client `Object2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Object2d;

impl Object2d {
    /// Append a child to a 2D object node and return the updated node.
    pub fn add_child(options: Node2dAddChildOptions) -> Result<models::Node2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object2d.addChild"));
        }
        crate::client::call::<models::Node2d>(request)
    }

    /// Sample a 2D object node's transform, opacity and color state at a time.
    pub fn state_at(options: Object2dStateOptions) -> Result<models::Object2dState, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object2d.stateAt"));
        }
        crate::client::call::<models::Object2dState>(request)
    }
}

/// The stateless osb_client `Object3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Object3d;

impl Object3d {
    /// Append a child to a 3D object node and return the updated node.
    pub fn add_child(options: Node3dAddChildOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object3d.addChild"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Parse a glTF binary or text mesh into a 3D mesh node.
    pub fn parse_gltf(options: ParseBytesOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object3d.parseGltf"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Parse Wavefront OBJ text into a 3D mesh node.
    pub fn parse_obj(options: ParseObjOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object3d.parseObj"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Parse binary or text STL mesh data into a 3D mesh node.
    pub fn parse_stl(options: ParseBytesOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object3d.parseStl"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Apply a rotation-flip operation to a sampled 3D object state.
    pub fn rotation_flip(
        options: Object3dRotationFlipOptions,
    ) -> Result<models::Object3dState, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object3d.rotationFlip"));
        }
        crate::client::call::<models::Object3dState>(request)
    }

    /// Sample a 3D object node's world transform, opacity and depth state at a time.
    pub fn state_at(options: Object3dStateOptions) -> Result<models::Object3dState, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object3d.stateAt"));
        }
        crate::client::call::<models::Object3dState>(request)
    }
}

/// The stateless osb_client `Optimize` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Optimize;

impl Optimize {
    /// Re-export .osb storyboard text using the requested writer settings.
    pub fn export_osb(options: ExportOsbOptions) -> Result<String, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Optimize.exportOsb"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<String>(value)?)
    }

    /// Export a storyboard model to .osb text using the requested writer settings.
    pub fn export_storyboard(options: ExportStoryboardOptions) -> Result<String, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Optimize.exportStoryboard"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<String>(value)?)
    }

    /// Optimize .osb storyboard text and return the rewritten text with statistics.
    pub fn optimize_osb(options: OptimizeRequestOptions) -> Result<models::OptimizeResult, Error> {
        crate::Client::optimize_osb(&options.text, options.options)
    }

    /// Remove duplicate or unnecessary timing points from .osu text and return statistics.
    pub fn optimize_osu(options: OptimizeOsuOptions) -> Result<models::OptimizeOsuResult, Error> {
        crate::Client::optimize_osu(&options.text)
    }

    /// Optimize a storyboard model and return the rewritten .osb text with statistics.
    pub fn optimize_storyboard(
        options: OptimizeStoryboardOptions,
    ) -> Result<models::OptimizeResult, Error> {
        crate::Client::optimize_storyboard(options.storyboard, options.options)
    }
}

/// The stateless osb_client `Orientation` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Orientation;

impl Orientation {
    /// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
    pub fn resolve(
        options: OrientationResolveOptions,
    ) -> Result<models::ResolvedSpriteOutput, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Orientation.resolve"));
        }
        crate::client::call::<models::ResolvedSpriteOutput>(request)
    }
}

/// The stateless osb_client `Origin` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Origin;

impl Origin {
    /// Dispatch a raw origin helper by name.
    pub fn call(options: HelperOptions) -> Result<serde_json::Value, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Origin.call"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Return an anchor origin's offset vector for an image size.
    pub fn get_origin_vector(
        options: OriginGetOriginVectorOptions,
    ) -> Result<models::Vector2, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Origin.getOriginVector"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Check whether a rotated sprite's bounds intersect the screen.
    pub fn in_screen_bounds(options: OriginInScreenBoundsOptions) -> Result<bool, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Origin.inScreenBounds"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<bool>(value)?)
    }

    /// Resolve a 2D anchor point relative to an image size and origin.
    pub fn resolve_anchor(options: OriginResolveAnchorOptions) -> Result<models::Vector2, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Origin.resolveAnchor"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Resolve a 3D anchor point relative to an image size and origin.
    pub fn resolve_anchor3d(
        options: OriginResolveAnchor3dOptions,
    ) -> Result<models::Vector3, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Origin.resolveAnchor3d"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }
}

/// The stateless osb_client `Parsing` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Parsing;

impl Parsing {
    /// Serialize a beatmap model back to .osu text.
    pub fn export_osu(options: ExportOsuOptions) -> Result<models::ExportOsuResult, Error> {
        crate::Client::export_osu(options.beatmap)
    }

    /// Pack the listed files into an .osz archive and return its manifest.
    pub fn export_osz(options: OszExportOptions) -> Result<models::OszManifest, Error> {
        crate::Client::export_osz(&options.output, options.files)
    }

    /// Extract an .osz archive into a directory and return its manifest.
    pub fn import_osz(options: OszImportOptions) -> Result<models::OszManifest, Error> {
        crate::Client::import_osz(&options.path, &options.output_dir)
    }

    /// Parse .osb storyboard text into a sprite-count summary.
    pub fn parse_osb(options: TextRequestOptions) -> Result<models::ParseOsbResult, Error> {
        crate::Client::parse_osb(&options.text)
    }

    /// Parse .osu beatmap text into the typed beatmap model.
    pub fn parse_osu(options: TextRequestOptions) -> Result<models::Beatmap, Error> {
        crate::Client::parse_beatmap(&options.text)
    }

    /// Parse a .osu beatmap file into the typed beatmap model.
    pub fn parse_osu_file(options: PathOptions) -> Result<models::Beatmap, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Parsing.parseOsuFile"));
        }
        crate::client::call::<models::Beatmap>(request)
    }

    /// Simplify a polyline with Douglas-Peucker tolerance.
    pub fn simplify(options: SimplifyOptions) -> Result<models::PointListResult, Error> {
        crate::Client::simplify(options.points, options.tolerance)
    }
}

/// The stateless osb_client `Procedural` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Procedural;

impl Procedural {
    /// Generate procedural sprite resources and return the manifest of written files.
    pub fn generate(options: SpriteGenerateOptions) -> Result<models::SpriteManifestResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Procedural.generate"));
        }
        crate::client::call::<models::SpriteManifestResult>(request)
    }
}

/// The stateless osb_client `Scene2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Scene2d;

impl Scene2d {
    /// Select a 2D scene's active camera: the active-command camera with the largest index.
    pub fn active_camera(
        options: Scene2dActiveCameraOptions,
    ) -> Result<models::ActiveItemResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene2d.activeCamera"));
        }
        crate::client::call::<models::ActiveItemResult>(request)
    }

    /// Add a 2D camera node to a scene and return the updated scene.
    pub fn add_camera(options: Scene2dAddCameraOptions) -> Result<models::Scene2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene2d.addCamera"));
        }
        crate::client::call::<models::Scene2d>(request)
    }

    /// Append a child node to a 2D scene and return the updated scene.
    pub fn add_child(options: Scene2dAddChildOptions) -> Result<models::Scene2d, Error> {
        crate::Client::scene2d_add_child(models::Scene2dAddChildRequest {
            child: Box::new(options.child),
            scene: Box::new(options.scene),
        })
    }

    /// Add a timeline context to a 2D scene and return the updated scene.
    pub fn add_timeline(options: Scene2dAddTimelineOptions) -> Result<models::Scene2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene2d.addTimeline"));
        }
        crate::client::call::<models::Scene2d>(request)
    }

    /// Create an empty 2D camera value for a 2D scene.
    pub fn create_camera() -> Result<models::Camera2d, Error> {
        let request = json!({ "op": "Scene2d.createCamera" });
        crate::client::call::<models::Camera2d>(request)
    }

    /// Create a 2D line node value referencing a line texture.
    pub fn create_line(options: Line2dCreateOptions) -> Result<models::Node2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene2d.createLine"));
        }
        crate::client::call::<models::Node2d>(request)
    }

    /// Create a 2D mesh node value with an optional texture, origin and bitmap size.
    pub fn create_mesh(options: Mesh2dCreateOptions) -> Result<models::Node2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene2d.createMesh"));
        }
        crate::client::call::<models::Node2d>(request)
    }

    /// Create a 2D group node for a scene with an optional layer and name.
    pub fn create_node(options: Scene2dCreateNodeOptions) -> Result<models::Node2d, Error> {
        crate::Client::scene2d_create_node(models::Scene2dCreateNodeRequest {
            layer: Some(options.layer),
            layer_handle: None,
            name: Some(options.name),
        })
    }

    /// Create a 2D sprite node value with a texture path, origin and optional name.
    pub fn create_sprite(options: Sprite2dCreateOptions) -> Result<models::Node2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene2d.createSprite"));
        }
        crate::client::call::<models::Node2d>(request)
    }

    /// Create a 2D triangle node value referencing a triangle texture.
    pub fn create_triangle(options: Triangle2dCreateOptions) -> Result<models::Node2d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene2d.createTriangle"));
        }
        crate::client::call::<models::Node2d>(request)
    }

    /// Bake a 2D scene of animated nodes into a storyboard model.
    pub fn generate(options: Scene2dGenerateOptions) -> Result<models::Storyboard, Error> {
        crate::Client::generate_scene2d(options.input)
    }

    /// Return the 2D scene's keyframed time span.
    pub fn time_range(
        options: Scene2dTimeRangeOptions,
    ) -> Result<models::Scene2dTimeRangeResult, Error> {
        crate::Client::scene2d_time_range(models::Scene2dTimeRangeRequest {
            scene: Box::new(options.scene),
        })
    }
}

/// The stateless osb_client `Scene3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Scene3d;

impl Scene3d {
    /// Select a 3D scene's active camera: the active-command camera with the largest index.
    pub fn active_camera(
        options: Scene3dActiveCameraOptions,
    ) -> Result<models::ActiveItemResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene3d.activeCamera"));
        }
        crate::client::call::<models::ActiveItemResult>(request)
    }

    /// Add a 3D camera node to a scene and return the updated scene.
    pub fn add_camera(options: Scene3dAddCameraOptions) -> Result<models::Scene3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene3d.addCamera"));
        }
        crate::client::call::<models::Scene3d>(request)
    }

    /// Append a child node to a 3D scene and return the updated scene.
    pub fn add_child(options: Scene3dAddChildOptions) -> Result<models::Scene3d, Error> {
        crate::Client::scene3d_add_child(models::Scene3dAddChildRequest {
            child: Box::new(options.child),
            scene: Box::new(options.scene),
        })
    }

    /// Add a timeline context to a 3D scene and return the updated scene.
    pub fn add_timeline(options: Scene3dAddTimelineOptions) -> Result<models::Scene3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene3d.addTimeline"));
        }
        crate::client::call::<models::Scene3d>(request)
    }

    /// Create an empty 3D camera value of the requested kind.
    pub fn create_camera(options: Camera3dCreateOptions) -> Result<models::Camera3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene3d.createCamera"));
        }
        crate::client::call::<models::Camera3d>(request)
    }

    /// Create a 3D line node for a scene with optional thickness and bitmap size.
    pub fn create_line(options: Line3dCreateOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene3d.createLine"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Create a 3D mesh node for a scene with optional texture and bitmap size.
    pub fn create_mesh(options: Mesh3dCreateOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene3d.createMesh"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Create an empty 3D group node for a scene with optional layer and name.
    pub fn create_node(options: Node3dCreateOptions) -> Result<models::Node3d, Error> {
        crate::Client::scene3d_create_node(models::Node3dCreateRequest {
            layer: options.layer.map(Some),
            layer_handle: None,
            name: options.name.map(Some),
        })
    }

    /// Create a 3D sprite node value with a texture path, origin and optional name.
    pub fn create_sprite(options: Sprite3dCreateOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene3d.createSprite"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Create a 3D triangle node for a scene with a texture path and optional origin.
    pub fn create_triangle(options: Triangle3dCreateOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene3d.createTriangle"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Bake a 3D scene into a storyboard model with resolved command spans.
    pub fn generate(options: Scene3dGenerateOptions) -> Result<models::BakedStoryboard, Error> {
        crate::Client::generate_scene3d(options.input)
    }

    /// Return the 3D scene's keyframed time span.
    pub fn time_range(
        options: Scene3dTimeRangeOptions,
    ) -> Result<models::Scene3dTimeRangeResult, Error> {
        crate::Client::scene3d_time_range(models::Scene3dTimeRangeRequest {
            scene: Box::new(options.scene),
        })
    }
}

/// The stateless osb_client `Subdivision` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Subdivision;

impl Subdivision {
    /// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
    pub fn sprite(options: SubdivisionOptions) -> Result<models::SubdivisionResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Subdivision.sprite"));
        }
        crate::client::call::<models::SubdivisionResult>(request)
    }
}

/// The stateless osb_client `Text` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Text;

impl Text {
    /// Lay out text against a bitmap glyph atlas and return positioned glyphs.
    pub fn layout(options: TextLayoutOptions) -> Result<models::TextLayoutResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Text.layout"));
        }
        crate::client::call::<models::TextLayoutResult>(request)
    }

    /// Create a 3D text node ready to add to a scene from laid-out glyphs.
    pub fn plane(options: TextLayoutOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Text.plane"));
        }
        crate::client::call::<models::Node3d>(request)
    }
}

/// The stateless osb_client `Timeline` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Timeline;

impl Timeline {
    /// Add a keyframe channel clip to a timeline at a start time.
    pub fn add(options: TimelineAddOptions) -> Result<models::TimelineTree, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.add"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Return every clip in a timeline tree in shared time coordinates.
    pub fn all_clips(
        options: TimelineAllClipsOptions,
    ) -> Result<Vec<models::TimelineClipItem>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.allClips"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::TimelineClipItem>>(
            value,
        )?)
    }

    /// Dispatch a raw timeline helper by name.
    pub fn call(options: HelperOptions) -> Result<serde_json::Value, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.call"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Return the number of direct child timelines.
    pub fn child_count(options: TimelineChildCountOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.childCount"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the total number of clips across a timeline tree.
    pub fn clip_count(options: TimelineClipCountOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.clipCount"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return a timeline tree's latest clip end time.
    pub fn duration(options: TimelineDurationOptions) -> Result<f64, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.duration"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Flatten a timeline tree and resolve every clip to absolute time.
    pub fn flush(options: TimelineFlushOptions) -> Result<models::TimelineTree, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.flush"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Add a child timeline group and return the updated timeline.
    pub fn group(options: TimelineGroupOptions) -> Result<models::TimelineTree, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.group"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Overlay another timeline's clips and children onto a timeline.
    pub fn merge(options: TimelineMergeOptions) -> Result<models::TimelineTree, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.merge"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Create an empty timeline model.
    #[allow(clippy::new_ret_no_self)]
    pub fn new() -> Result<models::TimelineTree, Error> {
        let request = json!({ "op": "Timeline.new" });
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Tile a timeline several times, optionally ping-ponging alternate copies.
    pub fn repeat(options: TimelineRepeatOptions) -> Result<models::TimelineTree, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.repeat"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Reverse a timeline in time about a start and end time.
    pub fn reverse(options: TimelineReverseOptions) -> Result<models::TimelineTree, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.reverse"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Scale a timeline in time about an anchor by a factor.
    pub fn scale(options: TimelineScaleOptions) -> Result<models::TimelineTree, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.scale"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Shift a timeline and its children by a delta in milliseconds.
    pub fn shift(options: TimelineShiftOptions) -> Result<models::TimelineTree, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.shift"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Extract a sub-timeline over a time range and rebase it to zero.
    pub fn slice(options: TimelineSliceOptions) -> Result<models::TimelineTree, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.slice"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Offset each clip in a timeline by an index times a step.
    pub fn stagger(options: TimelineStaggerOptions) -> Result<models::TimelineTree, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.stagger"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Return a timeline's occupied start and end time, or null when empty.
    pub fn time_range(
        options: TimelineTimeRangeOptions,
    ) -> Result<Option<models::TimeRangeResult>, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.timeRange"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Option<models::TimeRangeResult>>(
            value,
        )?)
    }
}

/// The stateless osb_client `TimelineContext` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct TimelineContext;

impl TimelineContext {
    /// Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
    pub fn active_beatmap(
        options: TimelineContextOptions,
    ) -> Result<models::OptionalBeatmapResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.activeBeatmap"));
        }
        crate::client::call::<models::OptionalBeatmapResult>(request)
    }

    /// Add a camera node to a timeline context; cameras may belong to worlds, scenes and timelines.
    pub fn add_camera(
        options: TimelineContextAddCameraOptions,
    ) -> Result<models::TimelineContext, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.addCamera"));
        }
        crate::client::call::<models::TimelineContext>(request)
    }

    /// Add a scene to a timeline context; scenes may belong to worlds and timelines.
    pub fn add_scene(
        options: TimelineContextAddSceneOptions,
    ) -> Result<models::TimelineContext, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.addScene"));
        }
        crate::client::call::<models::TimelineContext>(request)
    }

    /// Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
    pub fn assign_difficulty(
        options: TimelineContextAssignDifficultyOptions,
    ) -> Result<models::TimelineContext, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.assignDifficulty"));
        }
        crate::client::call::<models::TimelineContext>(request)
    }

    /// Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
    pub fn assign_mapset(
        options: TimelineContextAssignMapsetOptions,
    ) -> Result<models::TimelineContext, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.assignMapset"));
        }
        crate::client::call::<models::TimelineContext>(request)
    }

    /// Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
    pub fn context_info(
        options: TimelineContextTimeOptions,
    ) -> Result<models::TimelineContextInfo, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.contextInfo"));
        }
        crate::client::call::<models::TimelineContextInfo>(request)
    }

    /// Create an empty timeline context that can host cameras, scenes, mapsets and difficulties.
    pub fn create(options: TimelineContextCreateOptions) -> Result<models::TimelineContext, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.create"));
        }
        crate::client::call::<models::TimelineContext>(request)
    }

    /// Switch a timeline's active .osu difficulty by name.
    pub fn select_difficulty(
        options: TimelineContextSelectDifficultyOptions,
    ) -> Result<models::TimelineContext, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.selectDifficulty"));
        }
        crate::client::call::<models::TimelineContext>(request)
    }

    /// Switch a timeline's active mapset by name.
    pub fn select_mapset(
        options: TimelineContextSelectMapsetOptions,
    ) -> Result<models::TimelineContext, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.selectMapset"));
        }
        crate::client::call::<models::TimelineContext>(request)
    }
}

/// The stateless osb_client `Triangle2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Triangle2d;

impl Triangle2d {
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    pub fn create(options: Triangle2dCreateOptions) -> Result<models::Node2d, Error> {
        crate::Client::triangle2d_create(models::Triangle2dCreateRequest {
            texture_path: options.texture_path,
            origin: options.origin.map(Some),
            bitmap_size: options.bitmap_size.map(Some),
            name: Some(options.name),
        })
    }
}

/// The stateless osb_client `Triangle3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Triangle3d;

impl Triangle3d {
    /// Create a 3D triangle node with optional texture, origin and bitmap size.
    pub fn create(options: Triangle3dCreateOptions) -> Result<models::Node3d, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Triangle3d.create"));
        }
        crate::client::call::<models::Node3d>(request)
    }
}

/// The stateless osb_client `World` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct World;

impl World {
    /// Select the active world camera: the active-command camera with the largest index.
    pub fn active_camera(options: WorldTimeOptions) -> Result<models::ActiveItemResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.activeCamera"));
        }
        crate::client::call::<models::ActiveItemResult>(request)
    }

    /// Select the active world scene: the active-command scene with the largest index.
    pub fn active_scene(options: WorldTimeOptions) -> Result<models::ActiveItemResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.activeScene"));
        }
        crate::client::call::<models::ActiveItemResult>(request)
    }

    /// Select the active world timeline: the active-command timeline with the largest index.
    pub fn active_timeline(options: WorldTimeOptions) -> Result<models::ActiveItemResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.activeTimeline"));
        }
        crate::client::call::<models::ActiveItemResult>(request)
    }

    /// Add a 2D or 3D camera node to a world; cameras may only belong to worlds, scenes and timelines.
    pub fn add_camera(options: WorldAddCameraOptions) -> Result<models::World, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.addCamera"));
        }
        crate::client::call::<models::World>(request)
    }

    /// Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
    pub fn add_scene(options: WorldAddSceneOptions) -> Result<models::World, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.addScene"));
        }
        crate::client::call::<models::World>(request)
    }

    /// Add a timeline context to a world; timelines may only belong to worlds and scenes.
    pub fn add_timeline(options: WorldAddTimelineOptions) -> Result<models::World, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.addTimeline"));
        }
        crate::client::call::<models::World>(request)
    }

    /// Create an empty world value with its default 10x-50x scene-space configuration.
    pub fn create(options: WorldCreateOptions) -> Result<models::World, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.create"));
        }
        crate::client::call::<models::World>(request)
    }

    /// Sample world-space depth-of-field opacity and blur for a camera distance.
    pub fn dof_at(options: WorldDistanceOptions) -> Result<models::WorldDofResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.dofAt"));
        }
        crate::client::call::<models::WorldDofResult>(request)
    }

    /// Bake a world's active scenes and cameras through its world space into a storyboard model.
    pub fn generate(options: WorldGenerateOptions) -> Result<models::Storyboard, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.generate"));
        }
        crate::client::call::<models::Storyboard>(request)
    }

    /// Select the world-space LOD level for a distance in world units.
    pub fn lod_at(options: WorldDistanceOptions) -> Result<models::LodSampleResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.lodAt"));
        }
        crate::client::call::<models::LodSampleResult>(request)
    }

    /// Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds.
    pub fn space(options: WorldOptions) -> Result<models::WorldSpaceResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.space"));
        }
        crate::client::call::<models::WorldSpaceResult>(request)
    }

    /// Return the keyframed time span across a world's scenes, cameras and timelines.
    pub fn time_range(options: WorldOptions) -> Result<models::TimeRangeResult, Error> {
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.timeRange"));
        }
        crate::client::call::<models::TimeRangeResult>(request)
    }
}

/// The osb_client `Audio` client. `fft` is stateless; `get_fft` and
/// `audio_duration` need a live runtime.
pub struct Audio<'a> {
    sb: Option<&'a mut crate::Runtime>,
}

impl<'a> Audio<'a> {
    /// Return the duration of the runtime's loaded audio in milliseconds.
    pub fn audio_duration(&mut self) -> Result<f64, Error> {
        let sb = self
            .sb
            .as_mut()
            .ok_or_else(|| Error::Bridge("Audio.audioDuration needs a runtime".to_string()))?;
        let result: models::AudioDurationResult = sb.exec(json!({
            "op": "Audio.audioDuration"
        }))?;
        Ok(result.audio_duration)
    }

    /// Sample FFT magnitudes from a WAV file at a time with the requested bin count.
    pub fn fft(&self, options: FftOptions) -> Result<models::FftResult, Error> {
        crate::Client::fft(
            &options.path,
            options.time.unwrap_or(0.0),
            options.magnitudes.unwrap_or(64).max(0) as usize,
        )
    }

    /// Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
    pub fn get_fft(&mut self, options: GetFftOptions) -> Result<models::FftResult, Error> {
        let sb = self
            .sb
            .as_mut()
            .ok_or_else(|| Error::Bridge("Audio.getFft needs a runtime".to_string()))?;
        let mut request = json!({
            "op": "Audio.getFft",
            "time": options.time,
            "magnitudes": options.magnitudes,
        });
        if let Some(cutoff) = options.cutoff {
            request["cutoff"] = json!(cutoff);
        }
        if let Some(easing) = options.easing {
            request["easing"] = json!(easing);
        }
        sb.exec(request)
    }

    /// Return the dominant or custom FFT frequency in hertz.
    pub fn get_fft_frequency(&mut self, options: FftFrequencyOptions) -> Result<f64, Error> {
        let sb = self
            .sb
            .as_mut()
            .ok_or_else(|| Error::Bridge("Audio.getFftFrequency needs a runtime".to_string()))?;
        let mut request = json!({ "op": "Audio.getFftFrequency" });
        if let Some(path) = options.path {
            request["path"] = json!(path);
        }
        if let Some(custom) = options.custom_frequency {
            request["customFrequency"] = json!(custom);
        }
        let result: models::ScalarResult = sb.exec(request)?;
        Ok(result.value)
    }
}

impl crate::Disposable for Audio<'_> {
    fn dispose(self) {
        let _ = self;
    }
}

/// The osb_client `Generator` client owning a live storyboard runtime.
///
/// This is the only runtime client initialized explicitly. Remember to call
/// `dispose` or drop it after use to release its native runtime.
pub struct Generator {
    sb: crate::Runtime,
}

impl Default for Generator {
    fn default() -> Self {
        Self::new(GeneratorOptions::default())
    }
}

impl Generator {
    /// Creates a generator runtime with the given options or storyboard resolution.
    pub fn new(options: impl Into<GeneratorOptions>) -> Self {
        let options = options.into();
        crate::client::set_filesystem(options.context.filesystem.as_deref());
        let width = options.context.width.unwrap_or(640.0);
        let height = options.context.height.unwrap_or(480.0);
        Generator {
            sb: crate::Runtime::new(width as f32, height as f32),
        }
    }

    /// Return the duration of the runtime's loaded audio in milliseconds.
    pub fn audio_duration(&mut self) -> Result<f64, Error> {
        let result: models::AudioDurationResult =
            self.sb.exec(json!({ "op": "Generator.audioDuration" }))?;
        Ok(result.audio_duration)
    }

    /// Return the currently selected beatmap, or null when none is loaded.
    pub fn beatmap(&mut self) -> Result<Option<models::Beatmap>, Error> {
        self.sb.exec(json!({ "op": "Generator.beatmap" }))
    }

    /// Snapshot the current storyboard so later changes can be rolled back.
    pub fn begin_transaction(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self
            .sb
            .exec(json!({ "op": "Generator.beginTransaction" }))?;
        Ok(())
    }

    /// Accept the most recent transaction snapshot and keep its changes.
    pub fn commit_transaction(&mut self) -> Result<bool, Error> {
        let result: models::BoolResult = self
            .sb
            .exec(json!({ "op": "Generator.commitTransaction" }))?;
        Ok(result.value)
    }

    /// Return the control point active in the loaded beatmap at a time.
    pub fn control_point_at(
        &mut self,
        options: TimeOptions,
    ) -> Result<Option<models::ControlPoint>, Error> {
        self.sb
            .exec(json!({ "op": "Generator.controlPointAt", "time": options.time }))
    }

    /// Create an audio client bound to this generator's runtime.
    pub fn create_audio(&mut self) -> Result<Audio<'_>, Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Generator.createAudio" }))?;
        Ok(Audio {
            sb: Some(&mut self.sb),
        })
    }

    /// Create an anonymous nested child group beneath a layer selected like getLayer.
    pub fn create_group(&mut self, options: LayerHandleOptions) -> Result<Group<'_>, Error> {
        let mut request = json!({ "op": "Generator.createGroup" });
        if let Some(name) = options.name {
            request["name"] = json!(name);
        }
        if let Some(index) = options.index {
            request["index"] = json!(index);
        }
        if let Some(osb_layer) = options.osb_layer {
            request["osbLayer"] = json!(osb_layer);
        }
        let result: models::LayerHandle = self.sb.exec(request)?;
        Ok(Group {
            sb: &mut self.sb,
            handle: result,
        })
    }

    /// Find a generator or scene camera by index or name.
    pub fn get_camera(
        &mut self,
        key: impl crate::IntoObjectLookup,
    ) -> Result<models::SceneCameraValue, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getCamera" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Find a 2D generator or scene camera by index or name.
    pub fn get_camera2d(
        &mut self,
        key: impl crate::IntoObjectLookup,
    ) -> Result<models::Camera2d, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getCamera2d" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Find a 3D generator or scene camera by index or name.
    pub fn get_camera3d(
        &mut self,
        key: impl crate::IntoObjectLookup,
    ) -> Result<models::Camera3d, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getCamera3d" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Find a storyboard group by index or name.
    pub fn get_group(&mut self, key: impl crate::IntoObjectLookup) -> Result<Group<'_>, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getGroup" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        let handle: models::LayerHandle = self.sb.exec(request)?;
        Ok(Group {
            sb: &mut self.sb,
            handle,
        })
    }

    /// Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
    pub fn get_layer(&mut self, options: LayerHandleOptions) -> Result<Layer<'_>, Error> {
        let mut request = json!({ "op": "Generator.getLayer" });
        if let Some(name) = options.name {
            request["name"] = json!(name);
        }
        if let Some(index) = options.index {
            request["index"] = json!(index);
        }
        if let Some(osb_layer) = options.osb_layer {
            request["osbLayer"] = json!(osb_layer);
        }
        let result: models::LayerHandle = self.sb.exec(request)?;
        Ok(Layer {
            sb: &mut self.sb,
            handle: result,
        })
    }

    /// Find a generator or scene node by index or name.
    pub fn get_node(&mut self, key: impl crate::IntoObjectLookup) -> Result<models::Node3d, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getNode" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Find a generator or 2D scene node by index or name.
    pub fn get_node2d(
        &mut self,
        key: impl crate::IntoObjectLookup,
    ) -> Result<models::Node2d, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getNode2d" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Find a generator or 3D scene node by index or name.
    pub fn get_node3d(
        &mut self,
        key: impl crate::IntoObjectLookup,
    ) -> Result<models::Node3d, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getNode3d" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Find a generator scene by index or name.
    pub fn get_scene(&mut self, key: impl crate::IntoObjectLookup) -> Result<models::Scene, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getScene" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Find the generator runtime's world by index or name.
    pub fn get_world(&mut self, key: impl crate::IntoObjectLookup) -> Result<models::World, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getWorld" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Import .osb storyboard text into the active storyboard and return its sprite count.
    pub fn import_osb(&mut self, options: TextRequestOptions) -> Result<i32, Error> {
        let result: models::ImportOsbResult = self
            .sb
            .exec(json!({ "op": "Generator.importOsb", "text": options.text }))?;
        Ok(result.sprite_count)
    }

    /// Parse .osu text and make it the active beatmap.
    pub fn load_beatmap(
        &mut self,
        options: TextRequestOptions,
    ) -> Result<models::LoadBeatmapResult, Error> {
        self.sb
            .exec(json!({ "op": "Generator.loadBeatmap", "text": options.text }))
    }

    /// Return a deterministic random number in the requested range.
    pub fn random(&mut self, options: RandomOptions) -> Result<f64, Error> {
        let result: models::RandomResult = self
            .sb
            .exec(json!({ "op": "Generator.random", "max": options.max, "min": options.min }))?;
        Ok(result.value)
    }

    /// Restore the storyboard to the most recent transaction snapshot.
    pub fn rollback_transaction(&mut self) -> Result<bool, Error> {
        let result: models::BoolResult = self
            .sb
            .exec(json!({ "op": "Generator.rollbackTransaction" }))?;
        Ok(result.value)
    }

    /// Return the number of sprites in the generated storyboard.
    pub fn sprite_count(&mut self) -> Result<i32, Error> {
        let result: models::SpriteCountResult =
            self.sb.exec(json!({ "op": "Generator.spriteCount" }))?;
        Ok(result.sprite_count)
    }

    /// Return the current storyboard model built by the generator.
    pub fn storyboard(&mut self) -> Result<models::Storyboard, Error> {
        self.sb.exec(json!({ "op": "Generator.storyboard" }))
    }

    /// Return the red timing point active in the loaded beatmap at a time.
    pub fn timing_point_at(&mut self, options: TimeOptions) -> Result<models::ControlPoint, Error> {
        self.sb
            .exec(json!({ "op": "Generator.timingPointAt", "time": options.time }))
    }
}

impl crate::Disposable for Generator {
    fn dispose(self) {
        let _ = self;
    }
}

impl Drop for Generator {
    fn drop(&mut self) {
        let _ = &mut self.sb;
    }
}

/// The osb_client `Layer` client bound to a live runtime.
pub struct Layer<'a> {
    sb: &'a mut crate::Runtime,
    handle: models::LayerHandle,
}

impl<'a> Layer<'a> {
    /// The layer's handle.
    pub fn handle(&self) -> models::LayerHandle {
        self.handle.clone()
    }

    /// Record a depth index on the layer or group for ordering diagnostics and exports.
    pub fn add_index(&mut self, options: GroupAddIndexOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(
            json!({ "op": "Layer.addIndex", "layer": self.handle.layer, "index": options.index }),
        )?;
        Ok(())
    }

    /// Move the layer or group to a different standard osu! layer.
    pub fn change_position(&mut self, options: GroupChangePositionOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Layer.changePosition", "layer": self.handle.layer, "osbLayer": options.osb_layer }))?;
        Ok(())
    }

    /// Create an animation sprite on a layer or group and return its layer/sprite handle.
    pub fn create_animation(
        &mut self,
        options: CreateAnimationOptions,
    ) -> Result<Animation<'_>, Error> {
        let handle: models::Handle = self.sb.exec(json!({
            "op": "Layer.createAnimation",
            "layerHandle": self.handle.layer,
            "path": options.path,
            "frames": options.frames,
            "frameDelay": options.frame_delay,
            "loopType": options.loop_type,
            "origin": options.origin,
            "position": options.position,
        }))?;
        Ok(Animation {
            sb: &mut *self.sb,
            handle,
        })
    }

    /// Create a nested child group under this layer or group and return its handle.
    pub fn create_group(&mut self) -> Result<Group<'_>, Error> {
        let handle: models::LayerHandle = self
            .sb
            .exec(json!({ "op": "Layer.createGroup", "layer": self.handle.layer }))?;
        Ok(Group {
            sb: &mut *self.sb,
            handle,
        })
    }

    /// Create a sound sample on a layer or group and return its layer/sample handle.
    pub fn create_sample(&mut self, options: CreateSampleOptions) -> Result<Sample<'_>, Error> {
        let mut request = json!({
            "op": "Layer.createSample",
            "layerHandle": self.handle.layer,
            "path": options.path,
            "time": options.time,
            "volume": options.volume.unwrap_or(100.0),
        });
        if let Some(layer) = options.layer {
            request["layer"] = json!(layer);
        }
        let handle: models::SampleHandle = self.sb.exec(request)?;
        Ok(Sample {
            sb: &mut *self.sb,
            layer: handle.layer,
            sample: handle.sample,
        })
    }

    /// Create a sprite on a layer or group and return its layer/sprite handle.
    pub fn create_sprite(&mut self, options: CreateSpriteOptions) -> Result<Sprite<'_>, Error> {
        let mut request = json!({
            "op": "Layer.createSprite",
            "layerHandle": self.handle.layer,
            "path": options.path,
            "origin": options.origin,
        });
        if let Some(position) = options.position {
            request["position"] = json!(position);
        }
        if let Some(layer) = options.layer {
            request["layer"] = json!(layer);
        }
        let handle: models::Handle = self.sb.exec(request)?;
        Ok(Sprite {
            sb: &mut *self.sb,
            handle,
        })
    }

    /// Discard the layer or group and its contents from the storyboard, returning the top-level layer count.
    pub fn discard(&mut self) -> Result<i32, Error> {
        let result: models::GroupDiscardResult = self
            .sb
            .exec(json!({ "op": "Layer.discard", "layer": self.handle.layer }))?;
        Ok(result.layer_count)
    }

    /// Exclude a sprite from storyboard output and report whether it existed.
    pub fn discard_sprite(&mut self, sprite: i32) -> Result<bool, Error> {
        let result: models::BoolResult = self.sb.exec(
            json!({ "op": "Layer.discardSprite", "layer": self.handle.layer, "sprite": sprite }),
        )?;
        Ok(result.value)
    }

    /// Flush zero-duration sprites from the layer or group and return the removed count.
    pub fn flush(&mut self) -> Result<i32, Error> {
        let result: models::GroupFlushResult = self
            .sb
            .exec(json!({ "op": "Layer.flush", "layer": self.handle.layer }))?;
        Ok(result.removed)
    }

    /// Return the layer or group's recorded depth indexes with their lowest and highest bounds.
    pub fn indexes(&mut self) -> Result<models::GroupIndexesResult, Error> {
        self.sb
            .exec(json!({ "op": "Layer.indexes", "layer": self.handle.layer }))
    }

    /// Move the layer or group first among its siblings so it draws below them.
    pub fn move_to_bottom(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self
            .sb
            .exec(json!({ "op": "Layer.moveToBottom", "layer": self.handle.layer }))?;
        Ok(())
    }

    /// Move the layer or group last among its siblings so it draws above them.
    pub fn move_to_top(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self
            .sb
            .exec(json!({ "op": "Layer.moveToTop", "layer": self.handle.layer }))?;
        Ok(())
    }

    /// Set whether the layer or group emits its children in reverse depth order.
    pub fn reverse_depth(&mut self, options: GroupReverseDepthOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Layer.reverseDepth", "layer": self.handle.layer, "value": options.value }))?;
        Ok(())
    }
}

impl crate::Disposable for Layer<'_> {
    fn dispose(self) {
        let _ = self;
    }
}

/// The osb_client `Group` client bound to a live runtime.
pub struct Group<'a> {
    sb: &'a mut crate::Runtime,
    handle: models::LayerHandle,
}

impl<'a> Group<'a> {
    /// The group's handle.
    pub fn handle(&self) -> models::LayerHandle {
        self.handle.clone()
    }

    /// Record a depth index on the group for ordering diagnostics and exports.
    pub fn add_index(&mut self, options: GroupAddIndexOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(
            json!({ "op": "Group.addIndex", "layer": self.handle.layer, "index": options.index }),
        )?;
        Ok(())
    }

    /// Move the group to a different standard osu! layer.
    pub fn change_position(&mut self, options: GroupChangePositionOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Group.changePosition", "layer": self.handle.layer, "osbLayer": options.osb_layer }))?;
        Ok(())
    }

    /// Remove all transform commands from the group and report whether any were cleared.
    pub fn clear_all_commands(&mut self, options: GroupClearOptions) -> Result<bool, Error> {
        let mut request = json!({ "op": "Group.clearAllCommands", "layer": self.handle.layer });
        if let Some(from_time) = options.from_time {
            request["fromTime"] = json!(from_time);
        }
        if let Some(to_time) = options.to_time {
            request["toTime"] = json!(to_time);
        }
        if let Some(clean_cut) = options.clean_cut {
            request["cleanCut"] = json!(clean_cut);
        }
        let result: models::BoolResult = self.sb.exec(request)?;
        Ok(result.value)
    }

    /// Clear group transform commands matching a kind or time range.
    pub fn clear_commands(&mut self, options: GroupClearCommandsOptions) -> Result<bool, Error> {
        let mut request = json!({ "op": "Group.clearCommands", "layer": self.handle.layer, "kind": options.kind });
        if let Some(from_time) = options.from_time {
            request["fromTime"] = json!(from_time);
        }
        if let Some(to_time) = options.to_time {
            request["toTime"] = json!(to_time);
        }
        if let Some(clean_cut) = options.clean_cut {
            request["cleanCut"] = json!(clean_cut);
        }
        let result: models::BoolResult = self.sb.exec(request)?;
        Ok(result.value)
    }

    /// Append a transform command to the group that applies vector math to all descendant sprites.
    pub fn command(&mut self, options: GroupCommandOptions) -> Result<(), Error> {
        let mut request = json!({
            "op": "Group.command",
            "layer": self.handle.layer,
            "kind": options.kind,
            "startTime": options.start_time,
            "endTime": options.end_time,
            "easing": options.easing,
        });
        if let Some(start) = options.start {
            request["start"] = start;
        }
        if let Some(end) = options.end {
            request["end"] = end;
        }
        if let Some(parameter) = options.parameter {
            request["parameter"] = json!(parameter);
        }
        if let Some(cubic_bezier) = options.cubic_bezier {
            request["cubicBezier"] = json!(cubic_bezier);
        }
        let _: models::OkResult = self.sb.exec(request)?;
        Ok(())
    }

    /// Return command counts, costs, bounds and diagnostics for the group transform.
    pub fn command_stats(&mut self) -> Result<models::SpriteCommandStats, Error> {
        self.sb
            .exec(json!({ "op": "Group.commandStats", "layer": self.handle.layer }))
    }

    /// Return the group's transform commands, loops and triggers.
    pub fn commands(&mut self) -> Result<models::SpriteCommandsResult, Error> {
        self.sb
            .exec(json!({ "op": "Group.commands", "layer": self.handle.layer }))
    }

    /// Create an animation sprite inside this group and return its layer/sprite handle.
    pub fn create_animation(
        &mut self,
        options: CreateAnimationOptions,
    ) -> Result<Animation<'_>, Error> {
        let handle: models::Handle = self.sb.exec(json!({
            "op": "Group.createAnimation",
            "layerHandle": self.handle.layer,
            "path": options.path,
            "frames": options.frames,
            "frameDelay": options.frame_delay,
            "loopType": options.loop_type,
            "origin": options.origin,
            "position": options.position,
        }))?;
        Ok(Animation {
            sb: &mut *self.sb,
            handle,
        })
    }

    /// Create a nested child group inside this group and return its handle.
    pub fn create_group(&mut self) -> Result<Group<'_>, Error> {
        let handle: models::LayerHandle = self
            .sb
            .exec(json!({ "op": "Group.createGroup", "layer": self.handle.layer }))?;
        Ok(Group {
            sb: &mut *self.sb,
            handle,
        })
    }

    /// Create a sound sample inside this group and return its layer/sample handle.
    pub fn create_sample(&mut self, options: CreateSampleOptions) -> Result<Sample<'_>, Error> {
        let handle: models::SampleHandle = self.sb.exec(json!({
            "op": "Group.createSample",
            "layerHandle": self.handle.layer,
            "path": options.path,
            "time": options.time,
            "volume": options.volume.unwrap_or(100.0),
        }))?;
        Ok(Sample {
            sb: &mut *self.sb,
            layer: handle.layer,
            sample: handle.sample,
        })
    }

    /// Create a sprite inside this group and return its layer/sprite handle.
    pub fn create_sprite(&mut self, options: CreateSpriteOptions) -> Result<Sprite<'_>, Error> {
        let mut request = json!({
            "op": "Group.createSprite",
            "layerHandle": self.handle.layer,
            "path": options.path,
            "origin": options.origin,
        });
        if let Some(position) = options.position {
            request["position"] = json!(position);
        }
        let handle: models::Handle = self.sb.exec(request)?;
        Ok(Sprite {
            sb: &mut *self.sb,
            handle,
        })
    }

    /// Discard the group and its contents from the storyboard, returning the top-level layer count.
    pub fn discard(&mut self) -> Result<i32, Error> {
        let result: models::GroupDiscardResult = self
            .sb
            .exec(json!({ "op": "Group.discard", "layer": self.handle.layer }))?;
        Ok(result.layer_count)
    }

    /// Exclude a direct child sprite of the group from output and report whether it existed.
    pub fn discard_sprite(&mut self, sprite: i32) -> Result<bool, Error> {
        let result: models::BoolResult = self.sb.exec(
            json!({ "op": "Group.discardSprite", "layer": self.handle.layer, "sprite": sprite }),
        )?;
        Ok(result.value)
    }

    /// Flush zero-duration sprites from the group and return the removed count.
    pub fn flush(&mut self) -> Result<i32, Error> {
        let result: models::GroupFlushResult = self
            .sb
            .exec(json!({ "op": "Group.flush", "layer": self.handle.layer }))?;
        Ok(result.removed)
    }

    /// Check whether the group's sampled bounds intersect the screen at a time.
    pub fn in_screen_bounds(&mut self, options: GroupBoundsOptions) -> Result<bool, Error> {
        let mut request = json!({
            "op": "Group.inScreenBounds",
            "layer": self.handle.layer,
            "time": options.time,
            "size": options.size,
        });
        if let Some(bounds) = options.bounds {
            request["bounds"] = json!(bounds);
        }
        if let Some(origin_offset) = options.origin_offset {
            request["originOffset"] = json!(origin_offset);
        }
        let result: models::BoolResult = self.sb.exec(request)?;
        Ok(result.value)
    }

    /// Return the group's recorded depth indexes with their lowest and highest bounds.
    pub fn indexes(&mut self) -> Result<models::GroupIndexesResult, Error> {
        self.sb
            .exec(json!({ "op": "Group.indexes", "layer": self.handle.layer }))
    }

    /// Return whether any group transform command is active at the requested time.
    pub fn is_active(&mut self, options: GroupTimeOptions) -> Result<bool, Error> {
        let result: models::BoolResult = self.sb.exec(
            json!({ "op": "Group.isActive", "layer": self.handle.layer, "time": options.time }),
        )?;
        Ok(result.value)
    }

    /// Move the group first among its siblings so it draws below them.
    pub fn move_to_bottom(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self
            .sb
            .exec(json!({ "op": "Group.moveToBottom", "layer": self.handle.layer }))?;
        Ok(())
    }

    /// Move the group last among its siblings so it draws above them.
    pub fn move_to_top(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self
            .sb
            .exec(json!({ "op": "Group.moveToTop", "layer": self.handle.layer }))?;
        Ok(())
    }

    /// Set whether the group's children are emitted in reverse depth order.
    pub fn reverse_depth(&mut self, options: GroupReverseDepthOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Group.reverseDepth", "layer": self.handle.layer, "value": options.value }))?;
        Ok(())
    }

    /// Return the sound samples directly attached to this group.
    pub fn samples(&mut self) -> Result<models::SamplesResult, Error> {
        self.sb
            .exec(json!({ "op": "Group.samples", "layer": self.handle.layer }))
    }

    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    pub fn set_initial_state(
        &mut self,
        options: GroupInitialStateOptions,
    ) -> Result<models::SpriteState, Error> {
        let mut request = json!({ "op": "Group.setInitialState", "layer": self.handle.layer });
        if let Some(position) = options.position {
            request["position"] = json!(position);
        }
        if let Some(scale) = options.scale {
            request["scale"] = json!(scale);
        }
        if let Some(rotation) = options.rotation {
            request["rotation"] = json!(rotation);
        }
        if let Some(opacity) = options.opacity {
            request["opacity"] = json!(opacity);
        }
        if let Some(color) = options.color {
            request["color"] = json!(color);
        }
        if let Some(anchor) = options.anchor {
            request["anchor"] = json!(anchor);
        }
        if let Some(additive) = options.additive {
            request["additive"] = json!(additive);
        }
        if let Some(flip_h) = options.flip_h {
            request["flipH"] = json!(flip_h);
        }
        if let Some(flip_v) = options.flip_v {
            request["flipV"] = json!(flip_v);
        }
        self.sb.exec(request)
    }

    /// Return the sprites directly attached to this group.
    pub fn sprites(&mut self) -> Result<models::SpritesResult, Error> {
        self.sb
            .exec(json!({ "op": "Group.sprites", "layer": self.handle.layer }))
    }

    /// Sample the group's transform state at a time.
    pub fn state_at(&mut self, options: GroupTimeOptions) -> Result<models::SpriteState, Error> {
        self.sb.exec(
            json!({ "op": "Group.stateAt", "layer": self.handle.layer, "time": options.time }),
        )
    }

    /// Return the group's transform command time span.
    pub fn time_range(&mut self) -> Result<models::TimeRangeResult, Error> {
        self.sb
            .exec(json!({ "op": "Group.timeRange", "layer": self.handle.layer }))
    }
}

impl crate::Disposable for Group<'_> {
    fn dispose(self) {
        let _ = self;
    }
}

/// The osb_client `Sprite` client bound to a live runtime.
pub struct Sprite<'a> {
    sb: &'a mut crate::Runtime,
    handle: models::Handle,
}

impl<'a> Sprite<'a> {
    /// The sprite's layer handle.
    pub fn layer(&self) -> i32 {
        self.handle.layer
    }

    /// The sprite's index within its layer.
    pub fn sprite(&self) -> i32 {
        self.handle.sprite
    }

    /// Append a typed sprite command such as move, scale, fade or parameter.
    pub fn command(&mut self, options: CommandOptions) -> Result<(), Error> {
        let mut request = json!({
            "op": "Sprite.command",
            "kind": options.kind,
            "layer": self.handle.layer,
            "sprite": self.handle.sprite,
            "startTime": options.start_time,
            "endTime": options.end_time,
            "easing": options.easing,
        });
        if let Some(start) = options.start {
            request["start"] = start;
        }
        if let Some(end) = options.end {
            request["end"] = end;
        }
        if let Some(parameter) = options.parameter {
            request["parameter"] = json!(parameter);
        }
        let _: models::OkResult = self.sb.exec(request)?;
        Ok(())
    }

    /// Close the most recent loop or trigger command group on the sprite.
    pub fn end_group(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Sprite.endGroup", "layer": self.handle.layer, "sprite": self.handle.sprite }))?;
        Ok(())
    }

    /// Return the sprite's identifier, texture, origin and initial state.
    pub fn info(&mut self) -> Result<models::SpriteInfo, Error> {
        self.sb.exec(json!({ "op": "Sprite.info", "layer": self.handle.layer, "sprite": self.handle.sprite }))
    }

    /// Start a loop command group on the sprite with a count and start time.
    pub fn start_loop_group(&mut self, options: StartLoopGroupOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Sprite.startLoopGroup", "layer": self.handle.layer, "sprite": self.handle.sprite, "startTime": options.start_time, "count": options.count }))?;
        Ok(())
    }

    /// Start a trigger command group on the sprite with a name, time span and group id.
    pub fn start_trigger_group(&mut self, options: StartTriggerGroupOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Sprite.startTriggerGroup", "layer": self.handle.layer, "sprite": self.handle.sprite, "name": options.name, "startTime": options.start_time, "endTime": options.end_time, "group": options.group }))?;
        Ok(())
    }

    /// Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
    pub fn state_at(&mut self, options: SpriteTimeOptions) -> Result<models::SpriteState, Error> {
        self.sb.exec(json!({ "op": "Sprite.stateAt", "layer": self.handle.layer, "sprite": self.handle.sprite, "time": options.time }))
    }
}

impl crate::Disposable for Sprite<'_> {
    fn dispose(self) {
        let _ = self;
    }
}

/// The osb_client `Animation` client bound to a live runtime.
pub struct Animation<'a> {
    sb: &'a mut crate::Runtime,
    handle: models::Handle,
}

impl<'a> Animation<'a> {
    /// The animation's layer handle.
    pub fn layer(&self) -> i32 {
        self.handle.layer
    }

    /// The animation's index within its layer.
    pub fn sprite(&self) -> i32 {
        self.handle.sprite
    }

    /// Return the effective end time of the animation sprite in milliseconds.
    pub fn end_time(&mut self) -> Result<f64, Error> {
        let result: models::ScalarResult = self.sb.exec(json!({ "op": "Animation.endTime", "layer": self.handle.layer, "sprite": self.handle.sprite }))?;
        Ok(result.value)
    }

    /// Return the frame index active at the requested time.
    pub fn frame_at(
        &mut self,
        options: SpriteTimeOptions,
    ) -> Result<models::FrameIndexResult, Error> {
        self.sb.exec(json!({ "op": "Animation.frameAt", "layer": self.handle.layer, "sprite": self.handle.sprite, "time": options.time }))
    }

    /// Return the animation sprite's initial state and frame metadata.
    pub fn info(&mut self) -> Result<models::SpriteInfo, Error> {
        self.sb.exec(json!({ "op": "Animation.info", "layer": self.handle.layer, "sprite": self.handle.sprite }))
    }

    /// Return the duration of one complete animation loop in milliseconds.
    pub fn loop_duration(&mut self) -> Result<f64, Error> {
        let result: models::ScalarResult = self.sb.exec(json!({ "op": "Animation.loopDuration", "layer": self.handle.layer, "sprite": self.handle.sprite }))?;
        Ok(result.value)
    }

    /// Return the frame-numbered texture path active at the requested time.
    pub fn texture_path_at(&mut self, options: SpriteTimeOptions) -> Result<String, Error> {
        let result: models::StringResult = self.sb.exec(json!({ "op": "Animation.texturePathAt", "layer": self.handle.layer, "sprite": self.handle.sprite, "time": options.time }))?;
        Ok(result.value)
    }
}

impl crate::Disposable for Animation<'_> {
    fn dispose(self) {
        let _ = self;
    }
}

/// The osb_client `Sample` client bound to a live runtime.
pub struct Sample<'a> {
    sb: &'a mut crate::Runtime,
    layer: i32,
    sample: i32,
}

impl<'a> Sample<'a> {
    /// The sample's layer handle.
    pub fn layer(&self) -> i32 {
        self.layer
    }

    /// The sample's index within its layer.
    pub fn sample(&self) -> i32 {
        self.sample
    }

    /// Create a sound sample on a target layer and return its handle.
    pub fn create(&mut self, options: CreateSampleOptions) -> Result<Sample<'_>, Error> {
        let mut request = json!({ "op": "Sample.create", "path": options.path, "time": options.time, "volume": options.volume.unwrap_or(100.0) });
        if let Some(layer) = options.layer {
            request["layer"] = json!(layer);
        }
        let handle: models::SampleHandle = self.sb.exec(request)?;
        Ok(Sample {
            sb: &mut *self.sb,
            layer: handle.layer,
            sample: handle.sample,
        })
    }

    /// Return a sample's path, time, volume and exclusion state.
    pub fn info(&mut self) -> Result<models::SampleInfo, Error> {
        self.sb
            .exec(json!({ "op": "Sample.info", "layer": self.layer, "sample": self.sample }))
    }

    /// Set whether a sample is excluded from storyboard output.
    pub fn set_exclude(&mut self, options: SampleExcludeOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Sample.setExclude", "layer": self.layer, "sample": self.sample, "exclude": options.exclude }))?;
        Ok(())
    }

    /// Write a sample as its .osb line with optional export settings.
    pub fn write_osb(&mut self, options: SampleWriteOsbOptions) -> Result<String, Error> {
        let _ = &options;
        let result: models::StringResult = self
            .sb
            .exec(json!({ "op": "Sample.writeOsb", "layer": self.layer, "sample": self.sample }))?;
        Ok(result.value)
    }
}

impl crate::Disposable for Sample<'_> {
    fn dispose(self) {
        let _ = self;
    }
}

struct StoryboardRuntimeGuard {
    runtime: Option<Generator>,
    dispose: bool,
}

impl Drop for StoryboardRuntimeGuard {
    fn drop(&mut self) {
        if let Some(runtime) = self.runtime.take() {
            if self.dispose {
                drop(runtime);
            } else {
                std::mem::forget(runtime);
            }
        }
    }
}

/// Creates an osb_client generator, runs `callback` with it and drops the runtime
/// afterwards, including when the callback returns an error or panics.
pub fn create_storyboard<T, E, F>(callback: F) -> Result<T, E>
where
    E: From<Error>,
    F: FnOnce(&mut Generator) -> Result<T, E>,
{
    create_storyboard_with(crate::StoryboardOptions::default(), callback)
}

/// Creates an osb_client generator with `options`, runs `callback` with it and
/// drops the runtime afterwards unless `options.dispose` is false, including
/// when the callback returns an error or panics.
pub fn create_storyboard_with<T, E, F>(
    options: crate::StoryboardOptions,
    callback: F,
) -> Result<T, E>
where
    E: From<Error>,
    F: FnOnce(&mut Generator) -> Result<T, E>,
{
    let mut guard = StoryboardRuntimeGuard {
        runtime: Some(Generator::new(GeneratorOptions::from(options.context))),
        dispose: options.dispose,
    };
    callback(guard.runtime.as_mut().expect("osb_client generator"))
}

fn helper(op: &str, options: HelperOptions) -> Result<Value, Error> {
    let result: models::HelperResult = crate::client::call(json!({
        "op": op,
        "name": options.name,
        "input": options.input.unwrap_or(Value::Object(Default::default())),
    }))?;
    Ok(result.value.unwrap_or(Value::Null))
}

fn helper_command_list(
    op: &str,
    options: HelperOptions,
) -> Result<Vec<models::StoryboardCommand>, Error> {
    let result: models::CommandListResult = crate::client::call(json!({
        "op": op,
        "name": options.name,
        "input": options.input.unwrap_or(Value::Object(Default::default())),
    }))?;
    Ok(result.value)
}

/// The composed stateless osb_client, mirroring the other SDKs' entry points.
pub struct Client {
    pub beatmap: Beatmap,
    pub camera2d: Camera2d,
    pub camera3d: Camera3d,
    pub color: Color,
    pub command: Command,
    pub control_point: ControlPoint,
    pub core: Core,
    pub curve: Curve,
    pub diagnostics: Diagnostics,
    pub easing: Easing,
    pub helpers: Helpers,
    pub io: IO,
    pub image: Image,
    pub image_gen: ImageGen,
    pub keyframe: Keyframe,
    pub line2d: Line2d,
    pub line3d: Line3d,
    pub r#loop: Loop,
    pub media: Media,
    pub mesh2d: Mesh2d,
    pub mesh3d: Mesh3d,
    pub node2d: Node2d,
    pub node3d: Node3d,
    pub object2d: Object2d,
    pub object3d: Object3d,
    pub optimize: Optimize,
    pub orientation: Orientation,
    pub origin: Origin,
    pub parsing: Parsing,
    pub procedural: Procedural,
    pub scene2d: Scene2d,
    pub scene3d: Scene3d,
    pub subdivision: Subdivision,
    pub text: Text,
    pub timeline: Timeline,
    pub timeline_context: TimelineContext,
    pub triangle2d: Triangle2d,
    pub triangle3d: Triangle3d,
    pub world: World,
}

impl Default for Client {
    fn default() -> Self {
        Self::new()
    }
}

impl Client {
    pub fn new() -> Self {
        Client {
            beatmap: Beatmap,
            camera2d: Camera2d,
            camera3d: Camera3d,
            color: Color,
            command: Command,
            control_point: ControlPoint,
            core: Core,
            curve: Curve,
            diagnostics: Diagnostics,
            easing: Easing,
            helpers: Helpers,
            io: IO,
            image: Image,
            image_gen: ImageGen,
            keyframe: Keyframe,
            line2d: Line2d,
            line3d: Line3d,
            r#loop: Loop,
            media: Media,
            mesh2d: Mesh2d,
            mesh3d: Mesh3d,
            node2d: Node2d,
            node3d: Node3d,
            object2d: Object2d,
            object3d: Object3d,
            optimize: Optimize,
            orientation: Orientation,
            origin: Origin,
            parsing: Parsing,
            procedural: Procedural,
            scene2d: Scene2d,
            scene3d: Scene3d,
            subdivision: Subdivision,
            text: Text,
            timeline: Timeline,
            timeline_context: TimelineContext,
            triangle2d: Triangle2d,
            triangle3d: Triangle3d,
            world: World,
        }
    }
}
