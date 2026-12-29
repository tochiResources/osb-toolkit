#[allow(unused_imports)]
use super::*;

/// Identity and sprite information for a 2D sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Sprite2dInfo {
    /// Shared node identity and transform information.
    #[serde(flatten)]
    pub node: Node2dInfo,
    /// The sprite texture path.
    #[serde(default)]
    pub texture_path: String,
    /// The sprite tint color.
    #[serde(default)]
    pub color: Color4,
    /// Whether the sprite starts additive.
    #[serde(default)]
    pub additive: bool,
    /// Depth-of-field fallback sprites.
    #[serde(default)]
    pub dof_sprites: Vec<DOFSpriteInfo>,
    /// Level-of-detail fallback sprites.
    #[serde(default)]
    pub lod_sprites: Vec<LODSpriteInfo>,
}

/// Identity and animation information for a 2D animation sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Animation2dInfo {
    /// Shared sprite identity information.
    #[serde(flatten)]
    pub sprite: Sprite2dInfo,
    /// Animation metadata, or `null` for a still sprite.
    #[serde(default)]
    pub animation: Option<AnimationMeta>,
}

/// Identity information for a 2D line leaf.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Line2dInfo {
    /// Shared sprite identity information.
    #[serde(flatten)]
    pub sprite: Sprite2dInfo,
    /// The line start channel.
    #[serde(default)]
    pub start: Option<Channel2d>,
    /// The line end channel.
    #[serde(default)]
    pub end: Option<Channel2d>,
    /// The line thickness channel.
    #[serde(default)]
    pub thickness: Option<Channel2d>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Identity information for a 2D triangle leaf.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Triangle2dInfo {
    /// Shared sprite identity information.
    #[serde(flatten)]
    pub sprite: Sprite2dInfo,
    /// The triangle point channels.
    #[serde(default)]
    pub points: Vec<Channel2d>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Identity information for a 2D mesh leaf.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Mesh2dInfo {
    /// Shared sprite identity information.
    #[serde(flatten)]
    pub sprite: Sprite2dInfo,
    /// The mesh vertices.
    #[serde(default)]
    pub vertices: Vec<Vector2>,
    /// The mesh points.
    #[serde(default)]
    pub points: Vec<Channel2d>,
    /// The mesh faces.
    #[serde(default)]
    pub faces: Vec<MeshFace>,
    /// Material name to sprite path.
    #[serde(default)]
    pub materials: BTreeMap<String, String>,
    /// The textures/maps used by the mesh.
    #[serde(default)]
    pub textures: Vec<String>,
    /// The shaders used by the mesh.
    #[serde(default)]
    pub shaders: Vec<String>,
    /// The texture maps used by the mesh.
    #[serde(default)]
    pub maps: Vec<String>,
    /// The source file type.
    #[serde(default)]
    pub file_type: String,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Sampled state of a 2D sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Sprite2dState {
    /// Shared node state.
    #[serde(flatten)]
    pub node: Node2dState,
    /// The active texture path.
    #[serde(default)]
    pub texture_path: String,
    /// Whether the sprite composites additively.
    #[serde(default)]
    pub additive: bool,
    /// The depth-of-field fallback sprite state.
    #[serde(default)]
    pub dof: DOFSpriteInfo,
    /// The level-of-detail fallback sprite state.
    #[serde(default)]
    pub lod: LODSpriteInfo,
}

/// Sampled state of a 2D animation sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Animation2dState {
    /// Shared sprite state.
    #[serde(flatten)]
    pub sprite: Sprite2dState,
    /// The active animation frame, when animated.
    #[serde(default)]
    pub animation_frame: Option<usize>,
    /// The active animation frame texture path, when animated.
    #[serde(default)]
    pub animation_frame_texture_path: Option<String>,
}

/// Sampled state of a 2D line.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Line2dState {
    /// Shared sprite state.
    #[serde(flatten)]
    pub sprite: Sprite2dState,
    /// The sampled start point.
    #[serde(default)]
    pub start: Vector2,
    /// The sampled end point.
    #[serde(default)]
    pub end: Vector2,
    /// The sampled thickness.
    #[serde(default)]
    pub thickness: f64,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Sampled state of a 2D triangle.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Triangle2dState {
    /// Shared sprite state.
    #[serde(flatten)]
    pub sprite: Sprite2dState,
    /// The sampled triangle points.
    #[serde(default)]
    pub points: Vec<Vector2>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Sampled state of a 2D mesh.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Mesh2dState {
    /// Shared sprite state.
    #[serde(flatten)]
    pub sprite: Sprite2dState,
    /// The mesh vertices.
    #[serde(default)]
    pub vertices: Vec<Vector2>,
    /// The mesh points.
    #[serde(default)]
    pub points: Vec<Vector2>,
    /// The mesh faces.
    #[serde(default)]
    pub faces: Vec<MeshFace>,
    /// Material name to sprite path.
    #[serde(default)]
    pub materials: BTreeMap<String, String>,
    /// The textures/maps used by the mesh.
    #[serde(default)]
    pub textures: Vec<String>,
    /// The shaders used by the mesh.
    #[serde(default)]
    pub shaders: Vec<String>,
    /// The texture maps used by the mesh.
    #[serde(default)]
    pub maps: Vec<String>,
    /// The source file type.
    #[serde(default)]
    pub file_type: String,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Set a 2D sprite's static configuration (the node configuration plus its texture).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Sprite2dConfigureRequest {
    /// The shared 2D node configuration.
    #[serde(flatten)]
    pub base: Node2dConfigureRequest,
    /// The sprite texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
}

/// Set a 2D animation's static configuration.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Animation2dConfigureRequest {
    /// The shared 2D sprite configuration.
    #[serde(flatten)]
    pub base: Sprite2dConfigureRequest,
}

/// Set a 2D line's static configuration and geometry.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Line2dConfigureRequest {
    /// The shared 2D sprite configuration.
    #[serde(flatten)]
    pub base: Sprite2dConfigureRequest,
    /// The line start channel.
    #[serde(default)]
    pub start: Option<Channel2d>,
    /// The line end channel.
    #[serde(default)]
    pub end: Option<Channel2d>,
    /// The line thickness channel.
    #[serde(default)]
    pub thickness: Option<Channel2d>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Set a 2D triangle's static configuration and geometry.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Triangle2dConfigureRequest {
    /// The shared 2D sprite configuration.
    #[serde(flatten)]
    pub base: Sprite2dConfigureRequest,
    /// The triangle point channels.
    #[serde(default)]
    pub points: Vec<Channel2d>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Set a 2D mesh's static configuration and geometry.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Mesh2dConfigureRequest {
    /// The shared 2D sprite configuration.
    #[serde(flatten)]
    pub base: Sprite2dConfigureRequest,
    /// The mesh vertices.
    #[serde(default)]
    pub vertices: Vec<Vector2>,
    /// The mesh point channels.
    #[serde(default)]
    pub points: Vec<Channel2d>,
    /// The mesh faces.
    #[serde(default)]
    pub faces: Vec<MeshFace>,
    /// Material name to sprite path.
    #[serde(default)]
    pub materials: BTreeMap<String, String>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// A request to reflect a 2D mesh state across its local axes.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Mesh2dRotationFlipRequest {
    /// The state to update.
    pub state: Object2dState,
    /// Whether to negate the rotation.
    #[serde(default)]
    pub flip: Option<bool>,
}
