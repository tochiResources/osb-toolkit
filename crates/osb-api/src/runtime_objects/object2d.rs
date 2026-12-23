#[allow(unused_imports)]
use super::*;

/// The base wire value for every 2D scene object.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(transparent)]
pub struct Object2d {
    #[serde(flatten)]
    pub node: Node2d,
}

impl From<Node2d> for Object2d {
    fn from(node: Node2d) -> Self {
        Object2d { node }
    }
}

/// Shared identity and hierarchy information for a 2D object.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object2dInfo {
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
    pub children: Vec<Object2dInfo>,
}

/// Sampled state of a 2D object.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object2dState {
    /// Sampled translation.
    #[serde(default)]
    pub position: Vector2,
    /// Sampled per-axis scale.
    #[serde(default = "one_vector2")]
    pub scale: Vector2,
    /// Sampled rotation in radians.
    #[serde(default)]
    pub rotation: f64,
    /// Sampled opacity.
    #[serde(default = "one")]
    pub opacity: f64,
    /// Sampled tint.
    #[serde(default)]
    pub color: Color4,
    /// Sampled anchor offset.
    #[serde(default)]
    pub anchor: Vector2,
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

impl Default for Object2dState {
    fn default() -> Self {
        Object2dState {
            position: Vector2::ZERO,
            scale: Vector2::ONE,
            rotation: 0.0,
            opacity: 1.0,
            color: Color4::WHITE,
            anchor: Vector2::ZERO,
            dof_level: 0,
            dof_disabled: false,
            lod_level: 0,
            lod_disabled: false,
        }
    }
}

/// A request targeting a 2D object value.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object2dRequest {
    /// The 2D object value.
    #[serde(alias = "node")]
    pub object: Object2d,
}

/// Append a child to a 2D object.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object2dAddChildRequest {
    /// The 2D object to update.
    #[serde(alias = "node")]
    pub object: Object2d,
    /// The child node, storyboard sprite or storyboard layer/group to append.
    pub child: Node2dChild,
}

/// Append several children to a 2D object.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object2dAddChildrenRequest {
    /// The 2D object to update.
    #[serde(alias = "node")]
    pub object: Object2d,
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    pub children: Vec<Node2dChild>,
}

/// Look up a child of a 2D object by index.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object2dGetChildRequest {
    /// The 2D parent object.
    #[serde(alias = "node")]
    pub object: Object2d,
    /// The zero-based child index.
    pub index: usize,
}

/// Remove a child from a 2D object by index.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object2dRemoveChildRequest {
    /// The 2D object to update.
    #[serde(alias = "node")]
    pub object: Object2d,
    /// The zero-based child index.
    pub index: usize,
}

/// Remove several children from a 2D object by index.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object2dRemoveChildrenRequest {
    /// The 2D object to update.
    #[serde(alias = "node")]
    pub object: Object2d,
    /// The zero-based child indexes.
    pub indexes: Vec<usize>,
}

/// A 2D object time-range query.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object2dTimeRangeRequest {
    /// The 2D object to inspect.
    #[serde(alias = "node")]
    pub object: Object2d,
}

/// The static (non-animated) configuration shared by every 2D object and scene.
///
/// Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object2dConfiguration {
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

/// Set a 2D object's static configuration and return its information.
///
/// Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object2dConfigureRequest {
    /// The 2D object to update.
    #[serde(default)]
    pub object: Option<Object2d>,
    /// The shared 2D object configuration.
    #[serde(flatten)]
    pub configuration: Object2dConfiguration,
}

/// A 2D object fade-opacity mutation request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object2dFadeRequest {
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

/// A 2D object color mutation request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object2dColorRequest {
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

/// An additive-blend mutation request for a 2D sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object2dAdditiveRequest {
    /// The 2D sprite to update.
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
    /// Whether additive blending is enabled.
    #[serde(default)]
    pub additive: Option<bool>,
}

/// A 2D object exclusion mutation request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object2dExcludeRequest {
    /// The 2D object to update.
    #[serde(alias = "node")]
    pub object: Object2d,
    /// Whether the object is excluded from output.
    pub exclude: bool,
}

/// An active-state query for a 2D object.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object2dTimeRequest {
    /// The 2D object to inspect.
    #[serde(alias = "node")]
    pub object: Object2d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A `.osb` write request for a 2D object.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object2dWriteOsbRequest {
    /// The 2D object to write.
    #[serde(default, alias = "node")]
    pub object: Option<Object2d>,
    /// Optional writer/export settings.
    #[serde(default)]
    pub export_settings: Option<crate::optimize::ExportSettings>,
}
