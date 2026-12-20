#[allow(unused_imports)]
use super::*;

/// A group (or layer) handle request.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct GroupRequest {
    /// The group handle.
    pub layer: usize,
}

/// Look up a sprite, animation or sample on a layer or group by index.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct LayerObjectRequest {
    /// The layer or group handle.
    pub layer: usize,
    /// The index among the layer's sprites, animations or samples.
    pub index: usize,
}

/// Set a group's reverse-depth flag.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct GroupReverseDepthRequest {
    /// The group handle.
    pub layer: usize,
    /// Whether children are emitted in reverse order.
    pub value: bool,
}

/// Record a depth index on a group.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct GroupAddIndexRequest {
    /// The group handle.
    pub layer: usize,
    /// The index to record.
    pub index: f64,
}

/// Move a group to another osu! layer (`ChangePosition`).
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupChangePositionRequest {
    /// The group handle.
    pub layer: usize,
    /// The destination osu! layer.
    pub osb_layer: OsbLayer,
}

/// Append a transform command to a group.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupCommandRequest {
    /// The group handle.
    pub layer: usize,
    /// The command kind.
    pub kind: CommandRequestKind,
    /// The command start time in milliseconds.
    pub start_time: f64,
    /// The command end time in milliseconds.
    pub end_time: f64,
    /// The easing function or custom cubic-bezier curve.
    #[serde(default)]
    pub easing: EasingValue,
    /// The typed start value (scalar, point, color or parameter).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<CommandValue>,
    /// The typed end value (scalar, point, color or parameter).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<CommandValue>,
    /// The parameter kind for a `parameter` command.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parameter: Option<ParameterType>,
}

/// Sample a group's transform at a time.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct GroupTimeRequest {
    /// The group handle.
    pub layer: usize,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// Clear all commands on a group, optionally within a time range.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupClearRequest {
    /// The group handle.
    pub layer: usize,
    /// The range start in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub from_time: Option<f64>,
    /// The range end in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub to_time: Option<f64>,
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub clean_cut: Option<bool>,
}

/// Clear commands of one kind on a group, optionally within a time range.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupClearCommandsRequest {
    /// The group handle.
    pub layer: usize,
    /// The command kind to clear.
    pub kind: StoryboardCommandKind,
    /// The range start in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub from_time: Option<f64>,
    /// The range end in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub to_time: Option<f64>,
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub clean_cut: Option<bool>,
}

/// Update a group's initial transform state.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupInitialStateRequest {
    /// The group handle.
    pub layer: usize,
    /// The new initial position.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub position: Option<Vector2>,
    /// The new initial scale.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub scale: Option<Vector2>,
    /// The new initial rotation in radians.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rotation: Option<f64>,
    /// The new initial opacity in `0..=1`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub opacity: Option<f64>,
    /// The new initial color tint.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub color: Option<Color4>,
    /// The new initial origin anchor offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub anchor: Option<Vector2>,
    /// The new initial additive flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub additive: Option<bool>,
    /// The new initial horizontal-flip flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flip_h: Option<bool>,
    /// The new initial vertical-flip flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flip_v: Option<bool>,
}

/// Check whether a group's sampled bounds intersect the screen.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GroupBoundsRequest {
    /// The group handle.
    pub layer: usize,
    /// The sample time in milliseconds.
    pub time: f64,
    /// The group bitmap size in pixels.
    pub size: Vector2,
    /// A custom storyboard bounds rectangle (defaults to the widescreen area).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bounds: Option<Box2>,
    /// An additional origin offset in texture pixels.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin_offset: Option<Vector2>,
}
