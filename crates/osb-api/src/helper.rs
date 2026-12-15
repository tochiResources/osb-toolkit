//! The generic motion-graphics helper operations.
//!
//! Two bridge ops - `storyboarding3dHelper` and `storyboardHelper` - dispatch by
//! `name` to the canonical Rust helper libraries
//! (`osb_runtime::storyboarding3d::helpers` and
//! `osb_runtime::storyboarding::helpers`), so the whole set can grow without a
//! new wire op per helper. `input` and `value` are shape-typed JSON: a keyframe
//! `channel` (`{ keys: [{ time, value: [...] }] }`) for the 3D helpers, and a
//! `commands` list (`StoryboardCommand[]`) for the 2D helpers.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::{Easing, OsbOrigin};
use crate::math::{Color4, Vector2, Vector3};
use crate::storyboard::{StoryboardCommand, StoryboardCommandKind};

/// A motion-graphics helper call: a helper `name` plus its input.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct HelperRequest {
    /// The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
    pub name: String,
    /// The helper's input (a keyframe channel, a command list, or its parameters).
    #[serde(default)]
    pub input: serde_json::Value,
}

/// The result of a motion-graphics helper (a keyframe channel, a command list,
/// a list of vectors, or a scalar).
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct HelperResult {
    /// The result value.
    pub value: serde_json::Value,
}

/// A keyframe helper's typed input (channel/command transforms and constructors).
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeRequest {
    /// A keyframe channel (`{ keys: [{ time, value: [...] }] }`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<serde_json::Value>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The channel axis (`x`, `y` or `z`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub axis: Option<String>,
    /// The flatten mode (`mean`, `first`, `last` or `value`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mode: Option<String>,
    /// The flatten value when `mode` is `value`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
    /// The scaling factor.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub factor: Option<f64>,
    /// The offset delta.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub delta: Option<f64>,
    /// A delta channel for offsetKeyframes.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub delta_channel: Option<serde_json::Value>,
    /// The mirror pivot value.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pivot: Option<f64>,
    /// The minimum randomization value (number or vec3 array depending on op).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub min: Option<serde_json::Value>,
    /// The maximum randomization value (number or vec3 array depending on op).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max: Option<serde_json::Value>,
    /// The deterministic randomization seed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub seed: Option<u64>,
    /// The time/randomization step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub step: Option<f64>,
    /// The range start time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The range end time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The repeat/resample/scatter count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
    /// Whether repeats ping-pong.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ping_pong: Option<bool>,
    /// The smoothing window size.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub window: Option<usize>,
    /// The simplification tolerance.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tolerance: Option<f64>,
    /// The simplification decimal precision.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub decimals: Option<u32>,
    /// The alignment beat duration.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub beat: Option<f64>,
    /// The alignment offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub offset: Option<f64>,
    /// The alignment subdivision.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub subdivision: Option<u32>,
    /// The easing function.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub easing: Option<Easing>,
    /// The easing sample count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub samples: Option<usize>,
    /// A second channel for mergeKeyframes.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub other: Option<serde_json::Value>,
    /// The merge/blend amount.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
    /// The pulse base value.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub base: Option<f64>,
    /// The pulse amplitude.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amplitude: Option<f64>,
    /// The pulse frequency.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub frequency: Option<f64>,
    /// The pulse phase.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<f64>,
    /// The pulse duration.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub duration: Option<f64>,
    /// The stagger index.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub index: Option<usize>,
    /// The scatter spread.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub spread: Option<f64>,
}

/// A timeline helper's typed input.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineRequest {
    /// The timeline model (`{ clips, children }`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub timeline: Option<serde_json::Value>,
    /// The shift delta.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub delta: Option<f64>,
    /// The scaling factor.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub factor: Option<f64>,
    /// The scaling anchor time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub anchor: Option<f64>,
    /// The range start time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The range end time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The repeat count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
    /// Whether repeats ping-pong.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ping_pong: Option<bool>,
    /// The stagger step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub step: Option<f64>,
    /// Another timeline for merge.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub other: Option<serde_json::Value>,
    /// A channel to add as a clip.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<serde_json::Value>,
    /// A child timeline to group.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub child: Option<serde_json::Value>,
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

/// A color helper's typed input.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorRequest {
    /// The input color.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub color: Option<Color4>,
    /// The second color for mixing.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub other: Option<Color4>,
    /// The operation amount/weight.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
    /// The hue rotation in degrees.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub degrees: Option<f64>,
    /// The mixing/tint weight.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
    /// The target alpha.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub alpha: Option<f64>,
    /// The color space (`rgb`, `hsl`, `hsv`, `oklab`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<String>,
    /// The component index for setComponent.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub component: Option<usize>,
    /// A numeric value (setComponent/fromSpace vector).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value: Option<serde_json::Value>,
    /// A color keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<serde_json::Value>,
    /// A vec4 delta for offset/offsetChannel/randomize.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub delta: Option<serde_json::Value>,
    /// A vec4 factor for scale/scaleChannel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub factor: Option<serde_json::Value>,
    /// The minimum vec4 for randomize.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub min: Option<serde_json::Value>,
    /// The maximum vec4 for randomize.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max: Option<serde_json::Value>,
    /// The randomization seed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub seed: Option<u64>,
    /// The named color operation for `apply`/`applyChannel`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub op: Option<String>,
    /// Gradient stops.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stops: Option<Vec<ColorStopInput>>,
    /// The gradient sample time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub t: Option<f64>,
    /// Whether gradients repeat.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub repeat: Option<bool>,
    /// The gradient channel sample count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
    /// The gradient channel range start.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The gradient channel range end.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
}

/// A 2D command helper's typed input.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandHelperRequest {
    /// The input commands.
    pub commands: Vec<StoryboardCommand>,
    /// A command kind filter or target.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<StoryboardCommandKind>,
    /// The range start time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The range end time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The shift delta.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub delta: Option<f64>,
    /// The scaling factor.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub factor: Option<f64>,
    /// The scaling anchor time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub anchor: Option<f64>,
    /// The merge tolerance.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tolerance: Option<f64>,
    /// The split time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub at: Option<f64>,
    /// The flatten mode.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mode: Option<String>,
    /// The randomization minimum.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub min: Option<f64>,
    /// The randomization maximum.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max: Option<f64>,
    /// The randomization seed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub seed: Option<u64>,
    /// The value scale for mapCommands.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value_scale: Option<f64>,
    /// The value offset for mapCommands.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value_offset: Option<f64>,
    /// The duplication time offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub offset: Option<f64>,
    /// The duplication count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
    /// The alignment beat duration.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub beat: Option<f64>,
    /// The alignment subdivision.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub subdivision: Option<u32>,
    /// The alignment/quantize value step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value_step: Option<f64>,
    /// The quantize time step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub time_step: Option<f64>,
    /// The easing function.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub easing: Option<Easing>,
    /// The easing sample count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub samples: Option<usize>,
    /// The cubic-bezier x1 control point.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub x1: Option<f64>,
    /// The cubic-bezier y1 control point.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub y1: Option<f64>,
    /// The cubic-bezier x2 control point.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub x2: Option<f64>,
    /// The cubic-bezier y2 control point.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub y2: Option<f64>,
}

/// An origin helper's typed input.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OriginHelperRequest {
    /// The anchor origin enum.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<OsbOrigin>,
    /// The image width.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub width: Option<f64>,
    /// The image height.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub height: Option<f64>,
    /// The anchor offset (2D or 3D) in texture pixels.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub anchor: Option<Vector3>,
    /// The sprite centre for inScreenBounds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub position: Option<Vector2>,
    /// The sprite size for inScreenBounds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub size: Option<Vector2>,
    /// The rotation in radians for inScreenBounds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rotation: Option<f64>,
    /// The resolved origin vector for inScreenBounds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin_offset: Option<Vector2>,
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
    #[serde(skip_serializing_if = "Option::is_none")]
    pub easing: Option<Easing>,
}

/// An easing helper's typed input.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingHelperRequest {
    /// The primary easing function.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub easing: Option<Easing>,
    /// The normalized time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub t: Option<f64>,
    /// The remap range start.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub from: Option<f64>,
    /// The remap range end.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub to: Option<f64>,
    /// The amplification amount.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
    /// The repeat/sample count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
    /// The outer easing for composeEasing.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub outer: Option<Easing>,
    /// The inner easing for composeEasing.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub inner: Option<Easing>,
    /// The first easing for blendEasing.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub a: Option<Easing>,
    /// The second easing for blendEasing.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub b: Option<Easing>,
    /// The cubic-bezier x1 control point.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub x1: Option<f64>,
    /// The cubic-bezier y1 control point.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub y1: Option<f64>,
    /// The cubic-bezier x2 control point.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub x2: Option<f64>,
    /// The cubic-bezier y2 control point.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub y2: Option<f64>,
    /// The stagger index.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub index: Option<usize>,
    /// The stagger step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub step: Option<f64>,
    /// The piecewise remap segments.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub segments: Option<Vec<EasingSegmentInput>>,
}
