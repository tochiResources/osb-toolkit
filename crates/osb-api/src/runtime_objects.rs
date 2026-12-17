//! Wire models and request shapes for the runtime object hierarchy:
//! beatmaps, scenes, cameras, nodes and sprite-like leaves.
//!
//! These value classes carry identity (`*Info`), sampled state (`*State`) and
//! mutation requests. The generated SDKs expose them as runtime clients whose
//! class tree mirrors the contract tags (`Line/Triangle/Mesh -> Sprite -> Node
//! -> Object`; `Camera -> Node`; `Scene -> Object`).

use std::collections::BTreeMap;

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::{EasingValue, OsbLayer, OsbOrigin};
use crate::math::{Color4, Quaternion, Vector2, Vector3, Vector4};
use crate::model::AnimationMeta;
use crate::storyboarding2d::{Channel2d, Node2d, Node2dChild, Scene2d, TransformTimeline2d};
use crate::storyboarding3d::{
    BakeOptions, Camera3dKind, Keyframe1, Keyframe3, MeshFace, Node3d, Node3dChild, Scene3d,
    SorterType, TransformTimeline3d,
};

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

impl From<Object2d> for Node2d {
    fn from(object: Object2d) -> Self {
        object.node
    }
}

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

impl From<Object3d> for Node3d {
    fn from(object: Object3d) -> Self {
        object.node
    }
}

/// Depth-of-field fallback sprite metadata.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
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

/// Level-of-detail fallback sprite metadata.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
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

fn one() -> f64 {
    1.0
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

fn one_vector2() -> Vector2 {
    Vector2::ONE
}

fn one_vector3() -> Vector3 {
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
    /// The sprite index in its layer.
    #[serde(default)]
    pub sprite: usize,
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
    /// The sprite index in its layer.
    #[serde(default)]
    pub sprite: usize,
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

/// Identity information for a 2D camera.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dInfo {
    /// Shared node identity and transform information.
    #[serde(flatten)]
    pub node: Node2dInfo,
    /// The camera selection index.
    #[serde(default)]
    pub camera_index: Option<i64>,
    /// The sampled zoom.
    #[serde(default = "one_vector2")]
    pub zoom: Vector2,
    /// The camera timeline.
    #[serde(default)]
    pub timeline: Option<TransformTimeline2d>,
}

/// Identity information for a 3D camera.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dInfo {
    /// Shared node identity and transform information.
    #[serde(flatten)]
    pub node: Node3dInfo,
    /// The camera selection index.
    #[serde(default)]
    pub camera_index: Option<i64>,
    /// The projection kind.
    #[serde(default)]
    pub kind: Option<Camera3dKind>,
    /// The camera target.
    #[serde(default)]
    pub target: Vector3,
    /// The camera up vector.
    #[serde(default)]
    pub up: Vector3,
    /// The vertical field of view in degrees.
    #[serde(default)]
    pub vertical_fov: f64,
    /// The horizontal field of view in degrees.
    #[serde(default)]
    pub horizontal_fov: f64,
    /// The near clip plane.
    #[serde(default)]
    pub near_clip: f64,
    /// The near fade distance.
    #[serde(default)]
    pub near_fade: f64,
    /// The far fade distance.
    #[serde(default)]
    pub far_fade: f64,
    /// The far clip plane.
    #[serde(default)]
    pub far_clip: f64,
    /// The orthographic view height.
    #[serde(default)]
    pub view_height: f64,
    /// The camera roll in radians.
    #[serde(default)]
    pub roll: f64,
    /// The depth-of-field focus distance.
    #[serde(default)]
    pub dof_focus: f64,
    /// The depth-of-field range.
    #[serde(default)]
    pub dof_range: f64,
    /// The depth-of-field maximum blur.
    #[serde(default)]
    pub dof_max_blur: f64,
    /// The output resolution `[width, height]`.
    #[serde(default)]
    pub resolution: Option<[f64; 2]>,
    /// The camera timeline.
    #[serde(default)]
    pub timeline: Option<TransformTimeline3d>,
}

/// Identity information for a 2D scene.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dInfo {
    /// Shared object identity and hierarchy information.
    #[serde(flatten)]
    pub object: Object2dInfo,
    /// The scene selection index.
    #[serde(default)]
    pub scene_index: Option<i64>,
    /// The root node information.
    #[serde(default)]
    #[schema(no_recursion)]
    pub root: Option<Box<Node2dInfo>>,
    /// The number of hosted timelines.
    #[serde(default)]
    pub timeline_count: usize,
    /// The bake start time in milliseconds.
    #[serde(default)]
    pub start_time: Option<f64>,
    /// The bake end time in milliseconds.
    #[serde(default)]
    pub end_time: Option<f64>,
}

/// Identity information for a 3D scene.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dInfo {
    /// Shared object identity and hierarchy information.
    #[serde(flatten)]
    pub object: Object3dInfo,
    /// The scene selection index.
    #[serde(default)]
    pub scene_index: Option<i64>,
    /// The root node information.
    #[serde(default)]
    #[schema(no_recursion)]
    pub nodes: Vec<Node3dInfo>,
    /// The number of hosted timelines.
    #[serde(default)]
    pub timeline_count: usize,
    /// The bake options.
    #[serde(default)]
    pub options: BakeOptions,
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

/// Sampled state of a 2D camera.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dState {
    /// Shared node state.
    #[serde(flatten)]
    pub node: Node2dState,
    /// Sampled zoom.
    #[serde(default = "one_vector2")]
    pub zoom: Vector2,
}

/// Sampled state of a 3D camera.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dState {
    /// Shared node state.
    #[serde(flatten)]
    pub node: Node3dState,
    /// The camera view-projection matrix.
    #[serde(default)]
    pub view_projection: crate::math::Matrix4,
    /// The camera aspect ratio.
    #[serde(default)]
    pub aspect_ratio: f64,
    /// The focus distance.
    #[serde(default)]
    pub focus_distance: f64,
    /// Screen pixels per world unit.
    #[serde(default)]
    pub resolution_scale: f64,
    /// Near clip.
    #[serde(default)]
    pub near_clip: f64,
    /// Near fade.
    #[serde(default)]
    pub near_fade: f64,
    /// Far fade.
    #[serde(default)]
    pub far_fade: f64,
    /// Far clip.
    #[serde(default)]
    pub far_clip: f64,
    /// DOF focus.
    #[serde(default)]
    pub dof_focus: f64,
    /// DOF range.
    #[serde(default)]
    pub dof_range: f64,
    /// DOF max blur.
    #[serde(default)]
    pub dof_max_blur: f64,
}

/// Sampled state of a 2D scene.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dState {
    /// Shared object state.
    #[serde(flatten)]
    pub object: Object2dState,
}

/// Sampled state of a 3D scene.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dState {
    /// Shared object state.
    #[serde(flatten)]
    pub object: Object3dState,
}

/// A request targeting a 2D object value.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object2dRequest {
    /// The 2D object value.
    #[serde(alias = "node")]
    pub object: Object2d,
}

/// A request targeting a 3D object value.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object3dRequest {
    /// The 3D object value.
    #[serde(alias = "node")]
    pub object: Object3d,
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

/// A 2D object time-range query.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object2dTimeRangeRequest {
    /// The 2D object to inspect.
    #[serde(alias = "node")]
    pub object: Object2d,
}

/// A 3D object time-range query.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object3dTimeRangeRequest {
    /// The 3D object to inspect.
    #[serde(alias = "node")]
    pub object: Object3d,
}

/// Update a 2D object's initial state and flags.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object2dConfigureRequest {
    /// The 2D object to update.
    #[serde(default)]
    pub object: Option<Object2d>,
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
}

/// Update a 2D node's state and flags.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dConfigureRequest {
    /// The 2D object to update.
    #[serde(default)]
    pub object: Option<Object2d>,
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
    /// The sprite anchor origin.
    #[serde(default)]
    pub origin: Option<OsbOrigin>,
    /// The initial position.
    #[serde(default)]
    pub position: Option<Vector2>,
    /// The initial scale.
    #[serde(default)]
    pub scale: Option<Vector2>,
    /// The initial rotation in radians.
    #[serde(default)]
    pub rotation: Option<f64>,
    /// The initial opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<f64>,
    /// The initial anchor offset.
    #[serde(default)]
    pub anchor: Option<Vector2>,
    /// Whether the object starts horizontally flipped.
    #[serde(default)]
    pub flip_h: Option<bool>,
    /// Whether the object starts vertically flipped.
    #[serde(default)]
    pub flip_v: Option<bool>,
}

/// Update a 2D sprite's state, flags and texture.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Sprite2dConfigureRequest {
    /// The 2D object to update.
    #[serde(default)]
    pub object: Option<Object2d>,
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
    /// The sprite anchor origin.
    #[serde(default)]
    pub origin: Option<OsbOrigin>,
    /// The initial position.
    #[serde(default)]
    pub position: Option<Vector2>,
    /// The initial scale.
    #[serde(default)]
    pub scale: Option<Vector2>,
    /// The initial rotation in radians.
    #[serde(default)]
    pub rotation: Option<f64>,
    /// The initial opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<f64>,
    /// The initial anchor offset.
    #[serde(default)]
    pub anchor: Option<Vector2>,
    /// Whether the object starts horizontally flipped.
    #[serde(default)]
    pub flip_h: Option<bool>,
    /// Whether the object starts vertically flipped.
    #[serde(default)]
    pub flip_v: Option<bool>,
    /// The sprite texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
    /// The initial tint color.
    #[serde(default)]
    pub color: Option<Color4>,
    /// Whether the sprite starts additive.
    #[serde(default)]
    pub additive: Option<bool>,
}

/// Update a 2D line's state, flags and geometry.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Line2dConfigureRequest {
    /// The 2D object to update.
    #[serde(default)]
    pub object: Option<Object2d>,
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
    /// The sprite anchor origin.
    #[serde(default)]
    pub origin: Option<OsbOrigin>,
    /// The initial position.
    #[serde(default)]
    pub position: Option<Vector2>,
    /// The initial scale.
    #[serde(default)]
    pub scale: Option<Vector2>,
    /// The initial rotation in radians.
    #[serde(default)]
    pub rotation: Option<f64>,
    /// The initial opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<f64>,
    /// The initial anchor offset.
    #[serde(default)]
    pub anchor: Option<Vector2>,
    /// Whether the object starts horizontally flipped.
    #[serde(default)]
    pub flip_h: Option<bool>,
    /// Whether the object starts vertically flipped.
    #[serde(default)]
    pub flip_v: Option<bool>,
    /// The sprite texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
    /// The initial tint color.
    #[serde(default)]
    pub color: Option<Color4>,
    /// Whether the sprite starts additive.
    #[serde(default)]
    pub additive: Option<bool>,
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

/// Update a 2D triangle's state, flags and geometry.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Triangle2dConfigureRequest {
    /// The 2D object to update.
    #[serde(default)]
    pub object: Option<Object2d>,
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
    /// The sprite anchor origin.
    #[serde(default)]
    pub origin: Option<OsbOrigin>,
    /// The initial position.
    #[serde(default)]
    pub position: Option<Vector2>,
    /// The initial scale.
    #[serde(default)]
    pub scale: Option<Vector2>,
    /// The initial rotation in radians.
    #[serde(default)]
    pub rotation: Option<f64>,
    /// The initial opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<f64>,
    /// The initial anchor offset.
    #[serde(default)]
    pub anchor: Option<Vector2>,
    /// Whether the object starts horizontally flipped.
    #[serde(default)]
    pub flip_h: Option<bool>,
    /// Whether the object starts vertically flipped.
    #[serde(default)]
    pub flip_v: Option<bool>,
    /// The sprite texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
    /// The initial tint color.
    #[serde(default)]
    pub color: Option<Color4>,
    /// Whether the sprite starts additive.
    #[serde(default)]
    pub additive: Option<bool>,
    /// The triangle point channels.
    #[serde(default)]
    pub points: Vec<Channel2d>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Update a 2D mesh's state, flags and geometry.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Mesh2dConfigureRequest {
    /// The 2D object to update.
    #[serde(default)]
    pub object: Option<Object2d>,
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
    /// The sprite anchor origin.
    #[serde(default)]
    pub origin: Option<OsbOrigin>,
    /// The initial position.
    #[serde(default)]
    pub position: Option<Vector2>,
    /// The initial scale.
    #[serde(default)]
    pub scale: Option<Vector2>,
    /// The initial rotation in radians.
    #[serde(default)]
    pub rotation: Option<f64>,
    /// The initial opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<f64>,
    /// The initial anchor offset.
    #[serde(default)]
    pub anchor: Option<Vector2>,
    /// Whether the object starts horizontally flipped.
    #[serde(default)]
    pub flip_h: Option<bool>,
    /// Whether the object starts vertically flipped.
    #[serde(default)]
    pub flip_v: Option<bool>,
    /// The sprite texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
    /// The initial tint color.
    #[serde(default)]
    pub color: Option<Color4>,
    /// Whether the sprite starts additive.
    #[serde(default)]
    pub additive: Option<bool>,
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

/// Update a 2D animation sprite's state, flags and texture.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Animation2dConfigureRequest {
    /// The 2D object to update.
    #[serde(default)]
    pub object: Option<Object2d>,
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
    /// The sprite anchor origin.
    #[serde(default)]
    pub origin: Option<OsbOrigin>,
    /// The initial position.
    #[serde(default)]
    pub position: Option<Vector2>,
    /// The initial scale.
    #[serde(default)]
    pub scale: Option<Vector2>,
    /// The initial rotation in radians.
    #[serde(default)]
    pub rotation: Option<f64>,
    /// The initial opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<f64>,
    /// The initial anchor offset.
    #[serde(default)]
    pub anchor: Option<Vector2>,
    /// Whether the object starts horizontally flipped.
    #[serde(default)]
    pub flip_h: Option<bool>,
    /// Whether the object starts vertically flipped.
    #[serde(default)]
    pub flip_v: Option<bool>,
    /// The sprite texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
    /// The initial tint color.
    #[serde(default)]
    pub color: Option<Color4>,
    /// Whether the sprite starts additive.
    #[serde(default)]
    pub additive: Option<bool>,
}

/// Update a 2D camera node's state and flags.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dConfigureRequest {
    /// The 2D object to update.
    #[serde(default)]
    pub object: Option<Object2d>,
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
    /// The sprite anchor origin.
    #[serde(default)]
    pub origin: Option<OsbOrigin>,
    /// The initial position.
    #[serde(default)]
    pub position: Option<Vector2>,
    /// The initial scale.
    #[serde(default)]
    pub scale: Option<Vector2>,
    /// The initial rotation in radians.
    #[serde(default)]
    pub rotation: Option<f64>,
    /// The initial opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<f64>,
    /// The initial anchor offset.
    #[serde(default)]
    pub anchor: Option<Vector2>,
    /// Whether the object starts horizontally flipped.
    #[serde(default)]
    pub flip_h: Option<bool>,
    /// Whether the object starts vertically flipped.
    #[serde(default)]
    pub flip_v: Option<bool>,
}

/// Update a 2D scene's state and flags.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dConfigureRequest {
    /// The 2D scene to update.
    #[serde(default)]
    pub scene: Option<Scene2d>,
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
}

/// Update a 3D object's initial state and flags.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object3dConfigureRequest {
    /// The 3D object to update.
    #[serde(default)]
    pub object: Option<Object3d>,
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
}

/// Update a 3D node's state and flags.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dConfigureRequest {
    /// The 3D object to update.
    #[serde(default)]
    pub object: Option<Object3d>,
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
    /// The texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
    /// The sprite anchor origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// The initial position.
    #[serde(default)]
    pub position: Option<Vector3>,
    /// The initial scale.
    #[serde(default)]
    pub scale: Option<Vector3>,
    /// The initial rotation.
    #[serde(default)]
    pub rotation: Option<Vector3>,
    /// The independent X rotation.
    #[serde(default)]
    pub rotation_x: Option<f64>,
    /// The independent Y rotation.
    #[serde(default)]
    pub rotation_y: Option<f64>,
    /// The independent Z rotation.
    #[serde(default)]
    pub rotation_z: Option<f64>,
    /// The orientation quaternion.
    #[serde(default)]
    pub orientation: Option<Vector4>,
    /// The local pivot.
    #[serde(default)]
    pub pivot: Option<Vector3>,
    /// The painter's-algorithm depth.
    #[serde(default)]
    pub z_depth: Option<f64>,
    /// The object dimensions.
    #[serde(default)]
    pub dimensions: Option<Vector3>,
    /// The initial opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<f64>,
    /// The child ordering strategy.
    #[serde(default)]
    pub sorter: Option<SorterType>,
    /// The sort key used by index sorters.
    #[serde(default)]
    pub sort_index: Option<f64>,
}

/// Update a 3D sprite's state, flags and texture.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Sprite3dConfigureRequest {
    /// The 3D object to update.
    #[serde(default)]
    pub object: Option<Object3d>,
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
    /// The texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
    /// The sprite anchor origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// The initial position.
    #[serde(default)]
    pub position: Option<Vector3>,
    /// The initial scale.
    #[serde(default)]
    pub scale: Option<Vector3>,
    /// The initial rotation.
    #[serde(default)]
    pub rotation: Option<Vector3>,
    /// The independent X rotation.
    #[serde(default)]
    pub rotation_x: Option<f64>,
    /// The independent Y rotation.
    #[serde(default)]
    pub rotation_y: Option<f64>,
    /// The independent Z rotation.
    #[serde(default)]
    pub rotation_z: Option<f64>,
    /// The orientation quaternion.
    #[serde(default)]
    pub orientation: Option<Vector4>,
    /// The local pivot.
    #[serde(default)]
    pub pivot: Option<Vector3>,
    /// The painter's-algorithm depth.
    #[serde(default)]
    pub z_depth: Option<f64>,
    /// The object dimensions.
    #[serde(default)]
    pub dimensions: Option<Vector3>,
    /// The initial opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<f64>,
    /// The child ordering strategy.
    #[serde(default)]
    pub sorter: Option<SorterType>,
    /// The sort key used by index sorters.
    #[serde(default)]
    pub sort_index: Option<f64>,
    /// The initial tint color.
    #[serde(default)]
    pub color: Option<Color4>,
    /// Whether the sprite starts additive.
    #[serde(default)]
    pub additive: Option<bool>,
}

/// Update a 3D line's state, flags and geometry.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Line3dConfigureRequest {
    /// The 3D object to update.
    #[serde(default)]
    pub object: Option<Object3d>,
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
    /// The texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
    /// The sprite anchor origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// The initial position.
    #[serde(default)]
    pub position: Option<Vector3>,
    /// The initial scale.
    #[serde(default)]
    pub scale: Option<Vector3>,
    /// The initial rotation.
    #[serde(default)]
    pub rotation: Option<Vector3>,
    /// The independent X rotation.
    #[serde(default)]
    pub rotation_x: Option<f64>,
    /// The independent Y rotation.
    #[serde(default)]
    pub rotation_y: Option<f64>,
    /// The independent Z rotation.
    #[serde(default)]
    pub rotation_z: Option<f64>,
    /// The orientation quaternion.
    #[serde(default)]
    pub orientation: Option<Vector4>,
    /// The local pivot.
    #[serde(default)]
    pub pivot: Option<Vector3>,
    /// The painter's-algorithm depth.
    #[serde(default)]
    pub z_depth: Option<f64>,
    /// The object dimensions.
    #[serde(default)]
    pub dimensions: Option<Vector3>,
    /// The initial opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<f64>,
    /// The child ordering strategy.
    #[serde(default)]
    pub sorter: Option<SorterType>,
    /// The sort key used by index sorters.
    #[serde(default)]
    pub sort_index: Option<f64>,
    /// The initial tint color.
    #[serde(default)]
    pub color: Option<Color4>,
    /// Whether the sprite starts additive.
    #[serde(default)]
    pub additive: Option<bool>,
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

/// Update a 3D triangle's state, flags and geometry.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Triangle3dConfigureRequest {
    /// The 3D object to update.
    #[serde(default)]
    pub object: Option<Object3d>,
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
    /// The texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
    /// The sprite anchor origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// The initial position.
    #[serde(default)]
    pub position: Option<Vector3>,
    /// The initial scale.
    #[serde(default)]
    pub scale: Option<Vector3>,
    /// The initial rotation.
    #[serde(default)]
    pub rotation: Option<Vector3>,
    /// The independent X rotation.
    #[serde(default)]
    pub rotation_x: Option<f64>,
    /// The independent Y rotation.
    #[serde(default)]
    pub rotation_y: Option<f64>,
    /// The independent Z rotation.
    #[serde(default)]
    pub rotation_z: Option<f64>,
    /// The orientation quaternion.
    #[serde(default)]
    pub orientation: Option<Vector4>,
    /// The local pivot.
    #[serde(default)]
    pub pivot: Option<Vector3>,
    /// The painter's-algorithm depth.
    #[serde(default)]
    pub z_depth: Option<f64>,
    /// The object dimensions.
    #[serde(default)]
    pub dimensions: Option<Vector3>,
    /// The initial opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<f64>,
    /// The child ordering strategy.
    #[serde(default)]
    pub sorter: Option<SorterType>,
    /// The sort key used by index sorters.
    #[serde(default)]
    pub sort_index: Option<f64>,
    /// The initial tint color.
    #[serde(default)]
    pub color: Option<Color4>,
    /// Whether the sprite starts additive.
    #[serde(default)]
    pub additive: Option<bool>,
    /// The triangle point channels.
    #[serde(default)]
    pub points: Vec<Vec<Keyframe3>>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Update a 3D mesh's state, flags and geometry.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Mesh3dConfigureRequest {
    /// The 3D object to update.
    #[serde(default)]
    pub object: Option<Object3d>,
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
    /// The texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
    /// The sprite anchor origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// The initial position.
    #[serde(default)]
    pub position: Option<Vector3>,
    /// The initial scale.
    #[serde(default)]
    pub scale: Option<Vector3>,
    /// The initial rotation.
    #[serde(default)]
    pub rotation: Option<Vector3>,
    /// The independent X rotation.
    #[serde(default)]
    pub rotation_x: Option<f64>,
    /// The independent Y rotation.
    #[serde(default)]
    pub rotation_y: Option<f64>,
    /// The independent Z rotation.
    #[serde(default)]
    pub rotation_z: Option<f64>,
    /// The orientation quaternion.
    #[serde(default)]
    pub orientation: Option<Vector4>,
    /// The local pivot.
    #[serde(default)]
    pub pivot: Option<Vector3>,
    /// The painter's-algorithm depth.
    #[serde(default)]
    pub z_depth: Option<f64>,
    /// The object dimensions.
    #[serde(default)]
    pub dimensions: Option<Vector3>,
    /// The initial opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<f64>,
    /// The child ordering strategy.
    #[serde(default)]
    pub sorter: Option<SorterType>,
    /// The sort key used by index sorters.
    #[serde(default)]
    pub sort_index: Option<f64>,
    /// The initial tint color.
    #[serde(default)]
    pub color: Option<Color4>,
    /// Whether the sprite starts additive.
    #[serde(default)]
    pub additive: Option<bool>,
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

/// Update a 3D animation sprite's state, flags and texture.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Animation3dConfigureRequest {
    /// The 3D object to update.
    #[serde(default)]
    pub object: Option<Object3d>,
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
    /// The texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
    /// The sprite anchor origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// The initial position.
    #[serde(default)]
    pub position: Option<Vector3>,
    /// The initial scale.
    #[serde(default)]
    pub scale: Option<Vector3>,
    /// The initial rotation.
    #[serde(default)]
    pub rotation: Option<Vector3>,
    /// The independent X rotation.
    #[serde(default)]
    pub rotation_x: Option<f64>,
    /// The independent Y rotation.
    #[serde(default)]
    pub rotation_y: Option<f64>,
    /// The independent Z rotation.
    #[serde(default)]
    pub rotation_z: Option<f64>,
    /// The orientation quaternion.
    #[serde(default)]
    pub orientation: Option<Vector4>,
    /// The local pivot.
    #[serde(default)]
    pub pivot: Option<Vector3>,
    /// The painter's-algorithm depth.
    #[serde(default)]
    pub z_depth: Option<f64>,
    /// The object dimensions.
    #[serde(default)]
    pub dimensions: Option<Vector3>,
    /// The initial opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<f64>,
    /// The child ordering strategy.
    #[serde(default)]
    pub sorter: Option<SorterType>,
    /// The sort key used by index sorters.
    #[serde(default)]
    pub sort_index: Option<f64>,
    /// The initial tint color.
    #[serde(default)]
    pub color: Option<Color4>,
    /// Whether the sprite starts additive.
    #[serde(default)]
    pub additive: Option<bool>,
}

/// Update a 3D camera node's state and flags.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dConfigureRequest {
    /// The 3D object to update.
    #[serde(default)]
    pub object: Option<Object3d>,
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
    /// The texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
    /// The sprite anchor origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// The initial position.
    #[serde(default)]
    pub position: Option<Vector3>,
    /// The initial scale.
    #[serde(default)]
    pub scale: Option<Vector3>,
    /// The initial rotation.
    #[serde(default)]
    pub rotation: Option<Vector3>,
    /// The independent X rotation.
    #[serde(default)]
    pub rotation_x: Option<f64>,
    /// The independent Y rotation.
    #[serde(default)]
    pub rotation_y: Option<f64>,
    /// The independent Z rotation.
    #[serde(default)]
    pub rotation_z: Option<f64>,
    /// The orientation quaternion.
    #[serde(default)]
    pub orientation: Option<Vector4>,
    /// The local pivot.
    #[serde(default)]
    pub pivot: Option<Vector3>,
    /// The painter's-algorithm depth.
    #[serde(default)]
    pub z_depth: Option<f64>,
    /// The object dimensions.
    #[serde(default)]
    pub dimensions: Option<Vector3>,
    /// The initial opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<f64>,
    /// The child ordering strategy.
    #[serde(default)]
    pub sorter: Option<SorterType>,
    /// The sort key used by index sorters.
    #[serde(default)]
    pub sort_index: Option<f64>,
}

/// Update a 3D scene's state and flags.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dConfigureRequest {
    /// The 3D scene to update.
    #[serde(default)]
    pub scene: Option<Scene3d>,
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
}

/// A 2D object fade-opacity mutation request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object2dFadeRequest {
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

/// A 3D object fade-opacity mutation request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object3dFadeRequest {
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
    #[serde(default)]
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

/// A 3D object color mutation request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Object3dColorRequest {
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

/// An optional 2D object result.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct OptionalObject2dResult {
    /// The matched parent object, if any.
    #[serde(default)]
    pub object: Option<Object2d>,
}

/// An optional 3D object result.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct OptionalObject3dResult {
    /// The matched parent object, if any.
    #[serde(default)]
    pub object: Option<Object3d>,
}

/// An optional string result.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
pub struct OptionalStringResult {
    /// The optional string value.
    #[serde(default)]
    pub value: Option<String>,
}

/// A 2D scene sampling request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dStateRequest {
    /// The 2D scene to sample.
    pub scene: Scene2d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A 3D scene sampling request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dStateRequest {
    /// The 3D scene to sample.
    pub scene: Scene3d,
    /// The sample time in milliseconds.
    pub time: f64,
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

/// A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapCreateRequest {
    /// The `.osu` format version.
    #[serde(default)]
    pub format_version: u32,
    /// The beatmap id.
    #[serde(default)]
    pub id: i64,
    /// The audio filename.
    #[serde(default)]
    pub audio_filename: String,
    /// The map title.
    #[serde(default)]
    pub title: String,
    /// The map artist.
    #[serde(default)]
    pub artist: String,
    /// The map creator.
    #[serde(default)]
    pub creator: String,
    /// The difficulty name.
    #[serde(default)]
    pub version: String,
    /// The ruleset mode.
    #[serde(default)]
    pub mode: u32,
    /// Approach rate.
    #[serde(default)]
    pub approach_rate: f64,
    /// Circle size.
    #[serde(default)]
    pub circle_size: f64,
    /// Overall difficulty.
    #[serde(default)]
    pub overall_difficulty: f64,
    /// HP drain rate.
    #[serde(default)]
    pub hp_drain_rate: f64,
    /// Slider velocity multiplier.
    #[serde(default)]
    pub slider_multiplier: f64,
    /// Slider tick rate.
    #[serde(default)]
    pub slider_tick_rate: f64,
    /// Stack leniency.
    #[serde(default)]
    pub stack_leniency: f64,
    /// The mapset background filename.
    #[serde(default)]
    pub background_path: Option<String>,
    /// Editor bookmark timestamps.
    #[serde(default)]
    pub bookmarks: Vec<f64>,
    /// Break intervals.
    #[serde(default)]
    pub breaks: Vec<crate::mapset::BeatmapBreak>,
    /// Combo colors.
    #[serde(default)]
    pub combo_colors: Vec<Color4>,
    /// Timing points.
    #[serde(default)]
    pub timing_points: Vec<crate::mapset::ControlPoint>,
    /// Hit objects.
    #[serde(default)]
    pub hit_objects: Vec<crate::mapset::HitObject>,
}

/// A `ControlPoint` create request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct ControlPointCreateRequest {
    /// The point's start time in milliseconds.
    #[serde(default)]
    pub time: f64,
    /// Beat duration in milliseconds.
    #[serde(default)]
    pub beat_duration: f64,
    /// Slider velocity multiplier.
    #[serde(default)]
    pub speed_multiplier: f64,
    /// Beats per measure.
    #[serde(default)]
    pub beat_per_measure: i32,
    /// The sample set.
    #[serde(default)]
    pub sample_set: crate::mapset::SampleSet,
    /// The custom sample-set index.
    #[serde(default)]
    pub custom_sample_set: i32,
    /// The default sample volume.
    #[serde(default)]
    pub volume: f64,
    /// Whether this is a red line.
    #[serde(default)]
    pub timing_change: bool,
    /// Whether kiai time is active.
    #[serde(default)]
    pub is_kiai: bool,
    /// Whether the first bar line is omitted.
    #[serde(default)]
    pub omit_first_bar_line: bool,
    /// The osu! effect flags bitfield.
    #[serde(default)]
    pub effect_flags: i32,
}

/// A 2D scene camera factory request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneCameraCreateRequest {
    /// An optional camera name.
    #[serde(default)]
    pub name: Option<String>,
    /// An optional camera selection index.
    #[serde(default)]
    pub index: Option<i64>,
}

/// A 3D scene camera factory request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneCamera3dCreateRequest {
    /// An optional camera name.
    #[serde(default)]
    pub name: Option<String>,
    /// An optional camera selection index.
    #[serde(default)]
    pub index: Option<i64>,
    /// The 3D projection kind.
    #[serde(default)]
    pub kind: Option<Camera3dKind>,
}

/// A scene object factory request with a target scene.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneTargetRequest {
    /// The target scene.
    #[serde(default)]
    pub scene: Option<Scene2d>,
    /// The target 3D scene.
    #[serde(default)]
    pub scene3d: Option<Scene3d>,
    /// An optional object name.
    #[serde(default)]
    pub name: Option<String>,
    /// An optional layer.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
}

/// A scene camera lookup request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneCameraLookupRequest {
    /// The target scene.
    #[serde(default)]
    pub scene: Option<Scene2d>,
    /// The target 3D scene.
    #[serde(default)]
    pub scene3d: Option<Scene3d>,
    /// The camera index to look up.
    #[serde(default)]
    pub index: Option<usize>,
    /// The camera name to look up.
    #[serde(default)]
    pub name: Option<String>,
}

/// A generic object lookup request against a scene or the generator runtime.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct RuntimeObjectLookupRequest {
    /// The target scene, when looking inside a scene value.
    #[serde(default)]
    pub scene: Option<Scene2d>,
    /// The target 3D scene, when looking inside a scene value.
    #[serde(default)]
    pub scene3d: Option<Scene3d>,
    /// The object index to look up.
    #[serde(default)]
    pub index: Option<usize>,
    /// The object name to look up.
    #[serde(default)]
    pub name: Option<String>,
}

/// A beatmap update request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapConfigureRequest {
    /// The beatmap to update.
    #[serde(default)]
    pub beatmap: Option<crate::mapset::Beatmap>,
    /// The audio filename.
    #[serde(default)]
    pub audio_filename: Option<String>,
    /// The map title.
    #[serde(default)]
    pub title: Option<String>,
    /// The map artist.
    #[serde(default)]
    pub artist: Option<String>,
    /// The map creator.
    #[serde(default)]
    pub creator: Option<String>,
    /// The difficulty name.
    #[serde(default)]
    pub version: Option<String>,
}

/// A control-point update request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct ControlPointConfigureRequest {
    /// The control point to update.
    #[serde(default)]
    pub control_point: Option<crate::mapset::ControlPoint>,
    /// The point's start time in milliseconds.
    #[serde(default)]
    pub time: Option<f64>,
    /// The default sample volume.
    #[serde(default)]
    pub volume: Option<f64>,
    /// Whether kiai time is active.
    #[serde(default)]
    pub is_kiai: Option<bool>,
}

/// A request for the current object's parent in a tree.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct ParentRequest {
    /// The child object.
    #[serde(default)]
    pub child: Option<Object2d>,
    /// The child 3D object.
    #[serde(default)]
    pub child3d: Option<Object3d>,
    /// The root scene, when resolving a scene child parent.
    #[serde(default)]
    pub scene: Option<Scene2d>,
    /// The root 3D scene, when resolving a scene child parent.
    #[serde(default)]
    pub scene3d: Option<Scene3d>,
}

/// A generic 2D state result wrapper alias used by world-state operations.
pub type QuaternionState = Quaternion;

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

/// A scalar command request for a 2D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dScalarCommandRequest {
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
    /// The starting scalar value.
    #[serde(default)]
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
    #[serde(default)]
    pub start_time: f64,
    /// The command end time in milliseconds.
    #[serde(default)]
    pub end_time: f64,
    /// The easing function.
    #[serde(default)]
    pub easing: EasingValue,
    /// The starting vector value.
    #[serde(default)]
    pub start: Vector2,
    /// The ending vector value.
    #[serde(default)]
    pub end: Vector2,
}

/// A parameter command request for a 2D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dParameterCommandRequest {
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
    /// The parameter kind.
    #[serde(default)]
    pub parameter: Option<crate::enums::ParameterType>,
    /// The starting scalar amount.
    #[serde(default)]
    pub start: f64,
    /// The ending scalar amount.
    #[serde(default)]
    pub end: f64,
}

/// A scalar command request for a 3D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dScalarCommandRequest {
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
    /// The starting scalar value.
    #[serde(default)]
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
    #[serde(default)]
    pub start_time: f64,
    /// The command end time in milliseconds.
    #[serde(default)]
    pub end_time: f64,
    /// The easing function.
    #[serde(default)]
    pub easing: EasingValue,
    /// The starting vector value.
    #[serde(default)]
    pub start: Vector3,
    /// The ending vector value.
    #[serde(default)]
    pub end: Vector3,
}

/// A parameter command request for a 3D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dParameterCommandRequest {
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
    /// The parameter kind.
    #[serde(default)]
    pub parameter: Option<crate::enums::ParameterType>,
    /// The starting scalar amount.
    #[serde(default)]
    pub start: f64,
    /// The ending scalar amount.
    #[serde(default)]
    pub end: f64,
}

/// A 2D camera distance query for DOF/LOD sampling.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dDistanceRequest {
    /// The 2D camera to query.
    pub camera: crate::storyboarding2d::Camera2d,
    /// The distance in world units.
    pub distance: f64,
}

/// A 3D camera distance query for DOF/LOD sampling.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dDistanceRequest {
    /// The 3D camera to query.
    pub camera: crate::storyboarding3d::Camera3d,
    /// The distance in world units.
    pub distance: f64,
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

/// A node command-list request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Node2dRequest {
    /// The 2D object to inspect.
    #[serde(alias = "node")]
    pub object: Object2d,
}

/// A 3D node request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Node3dRequest {
    /// The 3D object to inspect.
    #[serde(alias = "node")]
    pub object: Object3d,
}

/// A camera value request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dRequest {
    /// The 2D camera to inspect.
    pub camera: crate::storyboarding2d::Camera2d,
}

/// A 3D camera value request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dRequest {
    /// The 3D camera to inspect.
    pub camera: crate::storyboarding3d::Camera3d,
}

/// A 2D camera time request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dTimeRequest {
    /// The 2D camera to sample.
    pub camera: crate::storyboarding2d::Camera2d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A 3D camera time request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dTimeRequest {
    /// The 3D camera to sample.
    pub camera: crate::storyboarding3d::Camera3d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A 2D scene value request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dRequest {
    /// The 2D scene to inspect.
    pub scene: Scene2d,
}

/// A 3D scene value request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dRequest {
    /// The 3D scene to inspect.
    pub scene: Scene3d,
}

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

impl Default for Camera2dState {
    fn default() -> Self {
        Camera2dState {
            node: Node2dState::default(),
            zoom: Vector2::ONE,
        }
    }
}

impl Default for Camera3dState {
    fn default() -> Self {
        Camera3dState {
            node: Node3dState::default(),
            view_projection: crate::math::Matrix4::default(),
            aspect_ratio: 0.0,
            focus_distance: 0.0,
            resolution_scale: 0.0,
            near_clip: 0.0,
            near_fade: 0.0,
            far_fade: 0.0,
            far_clip: 0.0,
            dof_focus: 0.0,
            dof_range: 0.0,
            dof_max_blur: 0.0,
        }
    }
}
