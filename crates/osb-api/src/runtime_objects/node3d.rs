#[allow(unused_imports)]
use super::*;

impl From<Object3d> for Node3d {
    fn from(object: Object3d) -> Self {
        object.node
    }
}

/// Depth-of-field fallback sprite metadata.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct DOFSpriteInfo {
    /// The fallback texture path.
    #[serde(default)]
    pub texture_path: String,
    /// The minimum LOD/detail level at which the fallback applies.
    #[serde(default)]
    pub level: usize,
    /// The fallback opacity multiplier.
    #[serde(default = "one")]
    pub opacity: f64,
}

impl Default for DOFSpriteInfo {
    fn default() -> Self {
        DOFSpriteInfo {
            texture_path: String::new(),
            level: 0,
            opacity: 1.0,
        }
    }
}

/// Level-of-detail fallback sprite metadata.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LODSpriteInfo {
    /// The fallback texture path.
    #[serde(default)]
    pub texture_path: String,
    /// The LOD level at which the fallback applies.
    #[serde(default)]
    pub level: usize,
    /// The fallback opacity multiplier.
    #[serde(default = "one")]
    pub opacity: f64,
}

impl Default for LODSpriteInfo {
    fn default() -> Self {
        LODSpriteInfo {
            texture_path: String::new(),
            level: 0,
            opacity: 1.0,
        }
    }
}

pub(super) fn one() -> f64 {
    1.0
}

pub(super) fn one_vector2() -> Vector2 {
    Vector2::ONE
}

pub(super) fn one_vector3() -> Vector3 {
    Vector3::ONE
}

/// Identity and transform information for a 3D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dInfo {
    /// Shared object identity and hierarchy information.
    #[serde(flatten)]
    pub object: Object3dInfo,
    /// The texture path or sprite path.
    #[serde(default)]
    pub texture_path: String,
    /// The sprite anchor origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// The initial position.
    #[serde(default)]
    pub position: Vector3,
    /// The initial scale.
    #[serde(default = "one_vector3")]
    pub scale: Vector3,
    /// The initial Euler rotation in radians.
    #[serde(default)]
    pub rotation: Vector3,
    /// Independent X-axis rotation in radians.
    #[serde(default)]
    pub rotation_x: f64,
    /// Independent Y-axis rotation in radians.
    #[serde(default)]
    pub rotation_y: f64,
    /// Independent Z-axis rotation in radians.
    #[serde(default)]
    pub rotation_z: f64,
    /// Quaternion rotation `[x, y, z, w]`.
    #[serde(default)]
    pub orientation: Vector4,
    /// The local pivot.
    #[serde(default)]
    pub pivot: Vector3,
    /// The painter's-algorithm depth.
    #[serde(default)]
    pub z_depth: f64,
    /// The object dimensions.
    #[serde(default = "one_vector3")]
    pub dimensions: Vector3,
    /// The initial opacity in `0..=1`.
    #[serde(default = "one")]
    pub opacity: f64,
    /// The child ordering strategy.
    #[serde(default)]
    pub sorter: Option<SorterType>,
    /// The sort key used by index sorters.
    #[serde(default)]
    pub sort_index: Option<f64>,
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

/// Sampled state of a 3D node.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Node3dState {
    // (Default implemented manually below.)
    /// Shared object state.
    #[serde(flatten)]
    pub object: Object3dState,
    /// The sampled anchor origin id.
    #[serde(default)]
    pub origin: Option<u8>,
    /// The object dimensions.
    #[serde(default = "one_vector3")]
    pub dimensions: Vector3,
    /// The world-space position.
    #[serde(default)]
    pub world_position: Vector3,
    /// The world-space scale.
    #[serde(default = "one_vector3")]
    pub world_scale: Vector3,
    /// The world-space rotation.
    #[serde(default)]
    pub world_rotation: Vector3,
    /// The child ordering strategy.
    #[serde(default)]
    pub sorter: Option<SorterType>,
    /// The sort key used by index sorters.
    #[serde(default)]
    pub sort_index: Option<f64>,
}

/// Set a 3D node's static configuration (the shared object configuration plus origin, pivot, depth and sorting).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dConfigureRequest {
    /// The shared 3D object configuration.
    #[serde(flatten)]
    pub base: Object3dConfigureRequest,
    /// The sprite anchor origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// The local pivot.
    #[serde(default)]
    pub pivot: Option<Vector3>,
    /// The painter's-algorithm depth.
    #[serde(default)]
    pub z_depth: Option<f64>,
    /// The child ordering strategy.
    #[serde(default)]
    pub sorter: Option<SorterType>,
    /// The sort key used by index sorters.
    #[serde(default)]
    pub sort_index: Option<f64>,
}

/// A 3D node command request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dCommandRequest {
    /// The 3D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object3d>,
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

/// An orientation command request for a 3D node using quaternion interpolation.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dOrientationRequest {
    /// The 3D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object3d>,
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

/// A scalar command request for a 3D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dScalarCommandRequest {
    /// The 3D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object3d>,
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

/// A vector command request for a 3D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dVectorCommandRequest {
    /// The 3D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object3d>,
    /// The command start time in milliseconds.
    pub start_time: f64,
    /// The command end time in milliseconds.
    #[serde(default)]
    pub end_time: f64,
    /// The easing function.
    #[serde(default)]
    pub easing: EasingValue,
    /// The starting vector value.
    pub start: Vector3,
    /// The ending vector value.
    #[serde(default)]
    pub end: Vector3,
}

/// A toggle command request (additive, flipH, flipV) for a 3D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dToggleCommandRequest {
    /// The 3D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object3d>,
    /// The time the toggle starts in milliseconds.
    pub start_time: f64,
    /// The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
    #[serde(default)]
    pub end_time: f64,
}

/// A parameter command request for a 3D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dParameterCommandRequest {
    /// The 3D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object3d>,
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

/// A 3D node loop-group start request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dLoopRequest {
    /// The 3D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object3d>,
    /// The loop start time in milliseconds.
    #[serde(default)]
    pub start_time: f64,
    /// The number of iterations.
    #[serde(default)]
    pub count: f64,
}

/// A 3D node trigger-group start request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dTriggerRequest {
    /// The 3D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object3d>,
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

/// A 3D node command-clear request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dClearRequest {
    /// The 3D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object3d>,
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

/// A node screen-bounds query in 3D.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Node3dBoundsRequest {
    /// The 3D object to inspect.
    #[serde(alias = "node")]
    pub object: Object3d,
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

/// A 3D node name update request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dNameRequest {
    /// The 3D object to update.
    #[serde(default, alias = "node")]
    pub object: Option<Object3d>,
    /// The new display name.
    #[serde(default)]
    pub name: String,
}

/// A 3D node request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Node3dRequest {
    /// The 3D object to inspect.
    #[serde(alias = "node")]
    pub object: Object3d,
}

impl Default for Node3dState {
    fn default() -> Self {
        Node3dState {
            object: Object3dState::default(),
            origin: None,
            dimensions: Vector3::ONE,
            world_position: Vector3::ZERO,
            world_scale: Vector3::ONE,
            world_rotation: Vector3::ZERO,
            sorter: None,
            sort_index: None,
        }
    }
}
