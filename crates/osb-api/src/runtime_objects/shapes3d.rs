#[allow(unused_imports)]
use super::*;

/// Identity and sprite information for a 3D sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Sprite3dInfo {
    /// Shared node identity and transform information.
    #[serde(flatten)]
    pub node: Node3dInfo,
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

/// Identity and animation information for a 3D animation sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Animation3dInfo {
    /// Shared sprite identity information.
    #[serde(flatten)]
    pub sprite: Sprite3dInfo,
    /// Animation metadata, or `null` for a still sprite.
    #[serde(default)]
    pub animation: Option<AnimationMeta>,
}

/// Identity information for a 3D line leaf.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Line3dInfo {
    /// Shared sprite identity information.
    #[serde(flatten)]
    pub sprite: Sprite3dInfo,
    /// The line start keyframes.
    #[serde(default)]
    pub start: Vec<Keyframe3>,
    /// The line end keyframes.
    #[serde(default)]
    pub end: Vec<Keyframe3>,
    /// The line thickness keyframes.
    #[serde(default)]
    pub thickness: Vec<Keyframe1>,
    /// Extended-line start thickness keyframes.
    #[serde(default)]
    pub start_thickness: Vec<Keyframe1>,
    /// Extended-line end thickness keyframes.
    #[serde(default)]
    pub end_thickness: Vec<Keyframe1>,
    /// The optional extended-line edge sprite.
    #[serde(default)]
    pub edge_sprite: Option<String>,
    /// The optional extended-line cap sprite.
    #[serde(default)]
    pub cap_sprite: Option<String>,
    /// Whether extended-line caps rotate with the line direction.
    #[serde(default)]
    pub oriented_caps: Option<bool>,
    /// The extended-line edge overlap.
    #[serde(default)]
    pub edge_overlap: Option<f64>,
    /// The extended-line cap overlap.
    #[serde(default)]
    pub cap_overlap: Option<f64>,
    /// Whether the extended-line start cap is enabled.
    #[serde(default)]
    pub enable_start_cap: Option<bool>,
    /// Whether the extended-line end cap is enabled.
    #[serde(default)]
    pub enable_end_cap: Option<bool>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Identity information for a 3D triangle leaf.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Triangle3dInfo {
    /// Shared sprite identity information.
    #[serde(flatten)]
    pub sprite: Sprite3dInfo,
    /// The three triangle point keyframe channels.
    #[serde(default)]
    pub points: Vec<Vec<Keyframe3>>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Identity information for a 3D mesh leaf, including parsed 3D source data.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Mesh3dInfo {
    /// Shared sprite identity information.
    #[serde(flatten)]
    pub sprite: Sprite3dInfo,
    /// The mesh vertices.
    #[serde(default)]
    pub vertices: Vec<Vector3>,
    /// The mesh point keyframe channels.
    #[serde(default)]
    pub points: Vec<Vec<Keyframe3>>,
    /// The mesh faces.
    #[serde(default)]
    pub faces: Vec<MeshFace>,
    /// Material name to sprite path.
    #[serde(default)]
    pub materials: BTreeMap<String, String>,
    /// The textures used by the mesh.
    #[serde(default)]
    pub textures: Vec<String>,
    /// The shaders used by the mesh.
    #[serde(default)]
    pub shaders: Vec<String>,
    /// The texture maps used by the mesh.
    #[serde(default)]
    pub maps: Vec<String>,
    /// The parsed source file type (`obj`, `stl`, `gltf`, ...).
    #[serde(default)]
    pub file_type: String,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Sampled state of a 3D sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Sprite3dState {
    /// Shared node state.
    #[serde(flatten)]
    pub node: Node3dState,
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

/// Sampled state of a 3D animation sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Animation3dState {
    /// Shared sprite state.
    #[serde(flatten)]
    pub sprite: Sprite3dState,
    /// The active animation frame, when animated.
    #[serde(default)]
    pub animation_frame: Option<usize>,
    /// The active animation frame texture path, when animated.
    #[serde(default)]
    pub animation_frame_texture_path: Option<String>,
}

/// Sampled state of a 3D line.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Line3dState {
    /// Shared sprite state.
    #[serde(flatten)]
    pub sprite: Sprite3dState,
    /// The sampled start point.
    #[serde(default)]
    pub start: Vector3,
    /// The sampled end point.
    #[serde(default)]
    pub end: Vector3,
    /// The sampled thickness.
    #[serde(default)]
    pub thickness: f64,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Sampled state of a 3D triangle.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Triangle3dState {
    /// Shared sprite state.
    #[serde(flatten)]
    pub sprite: Sprite3dState,
    /// The sampled triangle points.
    #[serde(default)]
    pub points: Vec<Vector3>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Sampled state of a 3D mesh.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Mesh3dState {
    /// Shared sprite state.
    #[serde(flatten)]
    pub sprite: Sprite3dState,
    /// The mesh vertices.
    #[serde(default)]
    pub vertices: Vec<Vector3>,
    /// The mesh points.
    #[serde(default)]
    pub points: Vec<Vector3>,
    /// The mesh faces.
    #[serde(default)]
    pub faces: Vec<MeshFace>,
    /// Material name to sprite path.
    #[serde(default)]
    pub materials: BTreeMap<String, String>,
    /// The textures used by the mesh.
    #[serde(default)]
    pub textures: Vec<String>,
    /// The shaders used by the mesh.
    #[serde(default)]
    pub shaders: Vec<String>,
    /// The texture maps used by the mesh.
    #[serde(default)]
    pub maps: Vec<String>,
    /// The parsed source file type.
    #[serde(default)]
    pub file_type: String,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Set a 3D sprite's static configuration (the node configuration plus its texture).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Sprite3dConfigureRequest {
    /// The shared 3D node configuration.
    #[serde(flatten)]
    pub base: Node3dConfigureRequest,
    /// The texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
}

/// Set a 3D animation's static configuration.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Animation3dConfigureRequest {
    /// The shared 3D sprite configuration.
    #[serde(flatten)]
    pub base: Sprite3dConfigureRequest,
}

/// Set a 3D line's static configuration and geometry.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Line3dConfigureRequest {
    /// The shared 3D sprite configuration.
    #[serde(flatten)]
    pub base: Sprite3dConfigureRequest,
    /// The line start keyframes.
    #[serde(default)]
    pub start: Vec<Keyframe3>,
    /// The line end keyframes.
    #[serde(default)]
    pub end: Vec<Keyframe3>,
    /// The line thickness keyframes.
    #[serde(default)]
    pub thickness: Vec<Keyframe1>,
    /// Extended-line start thickness keyframes.
    #[serde(default)]
    pub start_thickness: Vec<Keyframe1>,
    /// Extended-line end thickness keyframes.
    #[serde(default)]
    pub end_thickness: Vec<Keyframe1>,
    /// The optional extended-line edge sprite.
    #[serde(default)]
    pub edge_sprite: Option<String>,
    /// The optional extended-line cap sprite.
    #[serde(default)]
    pub cap_sprite: Option<String>,
    /// Whether extended-line caps rotate with the line direction.
    #[serde(default)]
    pub oriented_caps: Option<bool>,
    /// The extended-line edge overlap.
    #[serde(default)]
    pub edge_overlap: Option<f64>,
    /// The extended-line cap overlap.
    #[serde(default)]
    pub cap_overlap: Option<f64>,
    /// Whether the extended-line start cap is enabled.
    #[serde(default)]
    pub enable_start_cap: Option<bool>,
    /// Whether the extended-line end cap is enabled.
    #[serde(default)]
    pub enable_end_cap: Option<bool>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Set a 3D triangle's static configuration and geometry.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Triangle3dConfigureRequest {
    /// The shared 3D sprite configuration.
    #[serde(flatten)]
    pub base: Sprite3dConfigureRequest,
    /// The triangle point channels.
    #[serde(default)]
    pub points: Vec<Vec<Keyframe3>>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Set a 3D mesh's static configuration and geometry.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Mesh3dConfigureRequest {
    /// The shared 3D sprite configuration.
    #[serde(flatten)]
    pub base: Sprite3dConfigureRequest,
    /// The mesh vertices.
    #[serde(default)]
    pub vertices: Vec<Vector3>,
    /// The mesh point channels.
    #[serde(default)]
    pub points: Vec<Vec<Keyframe3>>,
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

/// A request to reflect a 3D mesh state across its local axes.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Mesh3dRotationFlipRequest {
    /// The state to update.
    pub state: Object3dState,
    /// Whether to negate the rotation.
    #[serde(default)]
    pub flip: Option<bool>,
}

/// A generic 2D state result wrapper alias used by world-state operations.
pub type QuaternionState = Quaternion;

/// A list of mesh faces.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MeshFacesResult {
    /// The mesh faces.
    pub faces: Vec<MeshFace>,
}

/// A map of mesh material names to sprite paths.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MeshMaterialsResult {
    /// Material name to sprite path.
    pub materials: BTreeMap<String, String>,
}
