#[allow(unused_imports)]
use super::*;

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
