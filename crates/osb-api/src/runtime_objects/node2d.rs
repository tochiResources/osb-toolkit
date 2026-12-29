#[allow(unused_imports)]
use super::*;

impl From<Object2d> for Node2d {
    fn from(object: Object2d) -> Self {
        object.node
    }
}

/// Identity and transform information for a 2D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dInfo {
    /// Shared object identity and hierarchy information.
    #[serde(flatten)]
    pub object: Object2dInfo,
    /// The sprite anchor origin.
    #[serde(default)]
    pub origin: OsbOrigin,
    /// The initial position.
    #[serde(default)]
    pub position: Vector2,
    /// The initial scale.
    #[serde(default = "one_vector2")]
    pub scale: Vector2,
    /// The initial rotation in radians.
    #[serde(default)]
    pub rotation: f64,
    /// The initial opacity in `0..=1`.
    #[serde(default = "one")]
    pub opacity: f64,
    /// The initial anchor offset.
    #[serde(default)]
    pub anchor: Vector2,
    /// Whether the initial sprite is horizontally flipped.
    #[serde(default)]
    pub flip_h: bool,
    /// Whether the initial sprite is vertically flipped.
    #[serde(default)]
    pub flip_v: bool,
    /// The earliest command time, or `0` when the object has none.
    #[serde(default)]
    pub start_time: f64,
    /// The latest command time, or `0` when the object has none.
    #[serde(default)]
    pub end_time: f64,
    /// The number of loop groups.
    #[serde(default)]
    pub loop_count: usize,
    /// The number of trigger groups.
    #[serde(default)]
    pub trigger_count: usize,
}

/// Sampled state of a 2D node.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Node2dState {
    // (Default implemented manually below.)
    /// Shared object state.
    #[serde(flatten)]
    pub object: Object2dState,
    /// The sampled origin anchor.
    #[serde(default)]
    pub origin: OsbOrigin,
    /// The world-space position.
    #[serde(default)]
    pub world_position: Vector2,
    /// The world-space scale.
    #[serde(default = "one_vector2")]
    pub world_scale: Vector2,
    /// The world-space rotation in radians.
    #[serde(default)]
    pub world_rotation: f64,
    /// The world-space opacity.
    #[serde(default = "one")]
    pub world_opacity: f64,
    /// The world-space tint.
    #[serde(default)]
    pub world_color: Color4,
    /// The world-space anchor offset.
    #[serde(default)]
    pub world_anchor: Vector2,
}

/// Set a 2D node's static configuration (the shared object configuration plus its origin).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dConfigureRequest {
    /// The shared 2D object configuration.
    #[serde(flatten)]
    pub base: Object2dConfigureRequest,
    /// The sprite anchor origin.
    #[serde(default)]
    pub origin: Option<OsbOrigin>,
}

/// A 2D node command request (also used by scene-embedded nodes).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dCommandRequest {
    /// The 2D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object2d>,
    /// The command kind.
    #[serde(default)]
    pub kind: crate::storyboard::StoryboardCommandKind,
    /// The command start time in milliseconds.
    #[serde(default)]
    pub start_time: f64,
    /// The command end time in milliseconds.
    #[serde(default)]
    pub end_time: f64,
    /// The easing function.
    #[serde(default)]
    pub easing: EasingValue,
    /// The command's start value payload.
    #[serde(default)]
    pub start: Option<crate::storyboard::CommandValue>,
    /// The command's end value payload.
    #[serde(default)]
    pub end: Option<crate::storyboard::CommandValue>,
    /// The parameter kind for a parameter command.
    #[serde(default)]
    pub parameter: Option<crate::enums::ParameterType>,
}

/// An orientation command request for a 2D node using quaternion interpolation.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dOrientationRequest {
    /// The 2D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object2d>,
    /// The command start time in milliseconds.
    #[serde(default)]
    pub start_time: f64,
    /// The command end time in milliseconds.
    #[serde(default)]
    pub end_time: f64,
    /// The easing function.
    #[serde(default)]
    pub easing: EasingValue,
    /// The starting orientation quaternion.
    #[serde(default)]
    pub start: Vector4,
    /// The ending orientation quaternion.
    #[serde(default)]
    pub end: Vector4,
    /// The axes locked during quaternion interpolation.
    #[serde(default)]
    pub locked_axes: Vec<crate::enums::ChannelAxis>,
}

/// A scalar command request for a 2D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dScalarCommandRequest {
    /// The 2D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object2d>,
    /// The command start time in milliseconds.
    pub start_time: f64,
    /// The command end time in milliseconds.
    #[serde(default)]
    pub end_time: f64,
    /// The easing function.
    #[serde(default)]
    pub easing: EasingValue,
    /// The starting scalar value.
    pub start: f64,
    /// The ending scalar value.
    #[serde(default)]
    pub end: f64,
}

/// A vector command request for a 2D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dVectorCommandRequest {
    /// The 2D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object2d>,
    /// The command start time in milliseconds.
    pub start_time: f64,
    /// The command end time in milliseconds.
    #[serde(default)]
    pub end_time: f64,
    /// The easing function.
    #[serde(default)]
    pub easing: EasingValue,
    /// The starting vector value.
    pub start: Vector2,
    /// The ending vector value.
    #[serde(default)]
    pub end: Vector2,
}

/// A toggle command request (additive, flipH, flipV) for a 2D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dToggleCommandRequest {
    /// The 2D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object2d>,
    /// The time the toggle starts in milliseconds.
    pub start_time: f64,
    /// The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
    #[serde(default)]
    pub end_time: f64,
}

/// A parameter command request for a 2D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dParameterCommandRequest {
    /// The 2D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object2d>,
    /// The command start time in milliseconds.
    pub start_time: f64,
    /// The command end time in milliseconds.
    #[serde(default)]
    pub end_time: f64,
    /// The easing function.
    #[serde(default)]
    pub easing: EasingValue,
    /// The parameter kind.
    pub parameter: Option<crate::enums::ParameterType>,
    /// The starting scalar amount.
    #[serde(default)]
    pub start: f64,
    /// The ending scalar amount.
    #[serde(default)]
    pub end: f64,
}

/// A node loop-group start request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dLoopRequest {
    /// The 2D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object2d>,
    /// The loop start time in milliseconds.
    #[serde(default)]
    pub start_time: f64,
    /// The number of iterations.
    #[serde(default)]
    pub count: f64,
}

/// A node trigger-group start request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dTriggerRequest {
    /// The 2D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object2d>,
    /// The trigger name.
    #[serde(default)]
    pub name: String,
    /// The trigger start time in milliseconds.
    #[serde(default)]
    pub start_time: f64,
    /// The trigger end time in milliseconds.
    #[serde(default)]
    pub end_time: f64,
    /// The trigger group index.
    #[serde(default)]
    pub group: i32,
}

/// A node command-clear request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dClearRequest {
    /// The 2D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object2d>,
    /// The optional command kind to clear.
    #[serde(default)]
    pub kind: Option<crate::storyboard::StoryboardCommandKind>,
    /// The range start in milliseconds.
    #[serde(default)]
    pub from_time: Option<f64>,
    /// The range end in milliseconds.
    #[serde(default)]
    pub to_time: Option<f64>,
    /// Whether overlapping commands are trimmed.
    #[serde(default)]
    pub clean_cut: Option<bool>,
}

/// A node screen-bounds query.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Node2dBoundsRequest {
    /// The 2D object to inspect.
    #[serde(alias = "node")]
    pub object: Object2d,
    /// The sample time in milliseconds.
    pub time: f64,
    /// The sprite size including depth.
    pub size: Vector3,
    /// A custom bounds rectangle.
    #[serde(default)]
    pub bounds: Option<crate::math::Box2>,
    /// An additional origin offset.
    #[serde(default)]
    pub origin_offset: Option<Vector2>,
}

/// A node name update request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dNameRequest {
    /// The 2D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object2d>,
    /// The new display name.
    #[serde(default)]
    pub name: String,
}

/// A node command-list request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Node2dRequest {
    /// The 2D object to inspect.
    #[serde(alias = "node")]
    pub object: Object2d,
}

impl Default for Node2dState {
    fn default() -> Self {
        Node2dState {
            object: Object2dState::default(),
            origin: OsbOrigin::default(),
            world_position: Vector2::ZERO,
            world_scale: Vector2::ONE,
            world_rotation: 0.0,
            world_opacity: 1.0,
            world_color: Color4::WHITE,
            world_anchor: Vector2::ZERO,
        }
    }
}
