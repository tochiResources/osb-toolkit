#[allow(unused_imports)]
use super::*;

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

/// A list of storyboard commands.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct CommandListResult {
    /// The transformed commands.
    pub value: Vec<StoryboardCommand>,
}
