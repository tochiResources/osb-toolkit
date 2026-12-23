#[allow(unused_imports)]
use super::*;

/// The base wire value for every 3D scene object.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(transparent)]
pub struct Object3d {
    #[serde(flatten)]
    pub node: Node3d,
}

impl From<Node3d> for Object3d {
    fn from(node: Node3d) -> Self {
        Object3d { node }
    }
}

/// Shared identity and hierarchy information for a 3D object.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object3dInfo {
    /// The object's zero-based index among its siblings.
    #[serde(default)]
    #[schema(read_only, required = true, default = 0)]
    pub index: usize,
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The osu! layer this object writes to.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
    /// Whether the object is excluded from output.
    #[serde(default)]
    pub exclude: bool,
    /// Whether depth-of-field processing is disabled for this object.
    #[serde(default)]
    pub dof_disabled: bool,
    /// Whether level-of-detail processing is disabled for this object.
    #[serde(default)]
    pub lod_disabled: bool,
    /// The command split threshold for `.osb` export (`0` disables splitting).
    #[serde(default)]
    pub command_split_threshold: f64,
    /// The child objects.
    #[serde(default)]
    #[schema(no_recursion)]
    pub children: Vec<Object3dInfo>,
}

/// Sampled state of a 3D object.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object3dState {
    /// The accumulated world transform.
    #[serde(default)]
    pub world_transform: crate::math::Matrix4,
    /// Sampled local position.
    #[serde(default)]
    pub position: Vector3,
    /// Sampled local scale.
    #[serde(default = "one_vector3")]
    pub scale: Vector3,
    /// Sampled local Euler rotation.
    #[serde(default)]
    pub rotation: Vector3,
    /// The inherited tint.
    #[serde(default)]
    pub color: Color4,
    /// The inherited opacity.
    #[serde(default = "one")]
    pub opacity: f64,
    /// Accumulated Euler rotation in radians.
    #[serde(default)]
    pub rotation_xyz: Vector3,
    /// Accumulated painter's-algorithm depth.
    #[serde(default)]
    pub z_depth: f64,
    /// Accumulated Euler rotation sampled one frame earlier (`time - 33.3`).
    #[serde(default)]
    pub rotation_before: Vector3,
    /// The sample time in milliseconds.
    #[serde(default)]
    pub time: f64,
    /// The world-transform determinant (negative means mirrored).
    #[serde(default = "one")]
    pub determinant: f64,
    /// The active depth-of-field level.
    #[serde(default)]
    pub dof_level: usize,
    /// Whether depth-of-field processing is disabled.
    #[serde(default)]
    pub dof_disabled: bool,
    /// The active level-of-detail level.
    #[serde(default)]
    pub lod_level: usize,
    /// Whether level-of-detail processing is disabled.
    #[serde(default)]
    pub lod_disabled: bool,
}

impl Default for Object3dState {
    fn default() -> Self {
        Object3dState {
            world_transform: crate::math::Matrix4::default(),
            position: Vector3::ZERO,
            scale: Vector3::ONE,
            rotation: Vector3::ZERO,
            color: Color4::WHITE,
            opacity: 1.0,
            rotation_xyz: Vector3::ZERO,
            z_depth: 0.0,
            rotation_before: Vector3::ZERO,
            time: 0.0,
            determinant: 1.0,
            dof_level: 0,
            dof_disabled: false,
            lod_level: 0,
            lod_disabled: false,
        }
    }
}

/// A request targeting a 3D object value.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object3dRequest {
    /// The 3D object value.
    #[serde(alias = "node")]
    pub object: Object3d,
}

/// Look up a child of a 3D object by index.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object3dGetChildRequest {
    /// The 3D parent object.
    #[serde(alias = "node")]
    pub object: Object3d,
    /// The zero-based child index.
    pub index: usize,
}

/// Append a child to a 3D object.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object3dAddChildRequest {
    /// The 3D object to update.
    #[serde(alias = "node")]
    pub object: Object3d,
    /// The child node, storyboard sprite or storyboard layer/group to append.
    pub child: Node3dChild,
}

/// Append several children to a 3D object.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object3dAddChildrenRequest {
    /// The 3D object to update.
    #[serde(alias = "node")]
    pub object: Object3d,
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    pub children: Vec<Node3dChild>,
}

/// Remove a child from a 3D object by index.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object3dRemoveChildRequest {
    /// The 3D object to update.
    #[serde(alias = "node")]
    pub object: Object3d,
    /// The zero-based child index.
    pub index: usize,
}

/// Remove several children from a 3D object by index.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object3dRemoveChildrenRequest {
    /// The 3D object to update.
    #[serde(alias = "node")]
    pub object: Object3d,
    /// The zero-based child indexes.
    pub indexes: Vec<usize>,
}

/// A 3D object time-range query.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object3dTimeRangeRequest {
    /// The 3D object to inspect.
    #[serde(alias = "node")]
    pub object: Object3d,
}

/// The static (non-animated) configuration shared by every 3D object and scene.
///
/// Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object3dConfiguration {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The osu! layer assignment.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
    /// Whether the object is excluded from output.
    #[serde(default)]
    pub exclude: Option<bool>,
    /// Whether depth-of-field processing is disabled.
    #[serde(default)]
    pub dof_disabled: Option<bool>,
    /// Whether level-of-detail processing is disabled.
    #[serde(default)]
    pub lod_disabled: Option<bool>,
    /// The command split threshold for `.osb` export.
    #[serde(default)]
    pub command_split_threshold: Option<f64>,
    /// The active depth-of-field level.
    #[serde(default)]
    pub dof_level: Option<usize>,
    /// The active level-of-detail level.
    #[serde(default)]
    pub lod_level: Option<usize>,
    /// The in/out point pairs the object is active in, replacing the current
    /// ones (an empty list clears them): its sprites start and end exactly at
    /// each resolved span, one sprite per span, like an After Effects layer.
    /// Children inherit them.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub active_spans: Option<Vec<ActiveSpan>>,
    /// The effects applied to this object and its descendants.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub effects: Option<Vec<crate::effect::Effect>>,
    /// Depth-of-field fallback textures.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub dof_sprites: Option<Vec<crate::runtime_objects::DOFSpriteInfo>>,
    /// Level-of-detail fallback textures.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub lod_sprites: Option<Vec<crate::runtime_objects::LODSpriteInfo>>,
}

/// Set a 3D object's static configuration and return its information.
///
/// Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object3dConfigureRequest {
    /// The 3D object to update.
    #[serde(default)]
    pub object: Option<Object3d>,
    /// The shared 3D object configuration.
    #[serde(flatten)]
    pub configuration: Object3dConfiguration,
}

/// A 3D object fade-opacity mutation request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object3dFadeRequest {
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
    /// The opacity at the start.
    #[serde(default)]
    pub start: Option<f64>,
    /// The opacity at the end.
    #[serde(default)]
    pub end: Option<f64>,
    /// A constant opacity value.
    #[serde(default)]
    pub opacity: Option<f64>,
}

/// A 3D object color mutation request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object3dColorRequest {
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
    /// The color at the start.
    #[serde(default)]
    pub start: Option<Color4>,
    /// The color at the end.
    #[serde(default)]
    pub end: Option<Color4>,
    /// A constant color value.
    #[serde(default)]
    pub color: Option<Color4>,
}

/// An additive-blend mutation request for a 3D sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object3dAdditiveRequest {
    /// The 3D sprite to update.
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
    /// Whether additive blending is enabled.
    #[serde(default)]
    pub additive: Option<bool>,
}

/// A 3D object exclusion mutation request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object3dExcludeRequest {
    /// The 3D object to update.
    #[serde(alias = "node")]
    pub object: Object3d,
    /// Whether the object is excluded from output.
    pub exclude: bool,
}

/// An active-state query for a 3D object.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object3dTimeRequest {
    /// The 3D object to inspect.
    #[serde(alias = "node")]
    pub object: Object3d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A `.osb` write request for a 3D object.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object3dWriteOsbRequest {
    /// The 3D object to write.
    #[serde(default, alias = "node")]
    pub object: Option<Object3d>,
    /// Optional writer/export settings.
    #[serde(default)]
    pub export_settings: Option<crate::optimize::ExportSettings>,
}
