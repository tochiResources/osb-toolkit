#[allow(unused_imports)]
use super::*;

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
