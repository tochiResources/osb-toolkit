//! Scene and object value operations: the class-scoped factories/operations for
//! the 2D/3D object hierarchy, plus the generator's scene and transaction
//! surface. These are value-in/value-out requests; the runtime remains the
//! source of truth for construction and baking.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::{OsbLayer, OsbOrigin};
use crate::math::{Matrix4, Vector3};
use crate::storyboarding2d::{Camera2d, Node2d, Node2dChild, Scene2d};
use crate::storyboarding3d::{Camera3d, Node3d, Node3dChild, Scene3d};

/// The dimension of a scene, camera or node value.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum DimensionKind {
    /// A 2D value.
    #[serde(rename = "2d")]
    TwoD,
    /// A 3D value.
    #[serde(rename = "3d")]
    ThreeD,
}

/// A 2D-or-3D scene value. Exactly one field is expected.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Scene {
    /// A 2D scene.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub scene2d: Option<Scene2d>,
    /// A 3D scene.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub scene3d: Option<Scene3d>,
}

impl Scene {
    /// Reassigns indices inside any hosted 2D/3D scene.
    pub fn reindex_nodes(&mut self) {
        if let Some(scene2d) = self.scene2d.as_mut() {
            scene2d.reindex_nodes();
        }
        if let Some(scene3d) = self.scene3d.as_mut() {
            scene3d.reindex_nodes();
        }
    }
}

/// A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneCreateRequest {
    /// An optional scene name for generator lookups.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// An optional scene selection index.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<i64>,
}

/// A `Generator.generateScene` request: the scene to bake.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SceneGenerateRequest {
    /// The 2D or 3D scene.
    pub scene: Scene,
    /// The generate options (time step, sampling, filters, easing intensities,
    /// offsets and loops), from `Generator.createGenerateOptions`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<crate::sampling::GenerateOptions>,
}

impl SceneGenerateRequest {
    /// The generate options this request describes.
    pub fn resolve(&self) -> crate::sampling::GenerateOptions {
        self.options.clone().unwrap_or_default()
    }
}

/// A 2D-or-3D camera value.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneCameraValue {
    /// A 2D camera.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub camera2d: Option<Camera2d>,
    /// A 3D camera.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub camera3d: Option<Camera3d>,
}

impl SceneCameraValue {
    /// Reassigns child node indices inside any hosted 2D/3D camera.
    pub fn reindex_nodes(&mut self) {
        if let Some(camera2d) = self.camera2d.as_mut() {
            camera2d.reindex_nodes();
        }
        if let Some(camera3d) = self.camera3d.as_mut() {
            camera3d.reindex_nodes();
        }
    }
}

/// Create a 3D sprite node value.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Sprite3dCreateRequest {
    /// An optional sprite node name for generator lookups.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The sprite texture path.
    pub texture_path: String,
    /// The 3D anchor origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// Whether the sprite composites additively.
    #[serde(default)]
    pub additive: Option<bool>,
    /// Optional animation frame count.
    #[serde(default)]
    pub frames: Option<i32>,
    /// Optional animation frame delay in milliseconds.
    #[serde(default)]
    pub frame_delay: Option<f64>,
    /// Optional animation loop mode.
    #[serde(default)]
    pub loop_type: Option<crate::enums::OsbLoopType>,
    /// Depth-of-field fallback textures.
    #[serde(default)]
    pub dof_sprites: Vec<crate::runtime_objects::DOFSpriteInfo>,
    /// Level-of-detail fallback textures.
    #[serde(default)]
    pub lod_sprites: Vec<crate::runtime_objects::LODSpriteInfo>,
    /// Whether depth-of-field fallbacks are disabled.
    #[serde(default)]
    pub dof_disabled: bool,
    /// Whether level-of-detail fallbacks are disabled.
    #[serde(default)]
    pub lod_disabled: bool,
    /// The active depth-of-field level.
    #[serde(default)]
    pub dof_level: usize,
    /// The active level-of-detail level.
    #[serde(default)]
    pub lod_level: usize,
}

/// Create a 2D sprite node value.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Sprite2dCreateRequest {
    /// An optional sprite node name for generator lookups.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The sprite texture path.
    pub texture_path: String,
    /// The 2D anchor origin.
    #[serde(default)]
    pub origin: Option<OsbOrigin>,
    /// Whether the sprite composites additively.
    #[serde(default)]
    pub additive: Option<bool>,
    /// Optional animation frame count.
    #[serde(default)]
    pub frames: Option<i32>,
    /// Optional animation frame delay in milliseconds.
    #[serde(default)]
    pub frame_delay: Option<f64>,
    /// Optional animation loop mode.
    #[serde(default)]
    pub loop_type: Option<crate::enums::OsbLoopType>,
    /// Depth-of-field fallback textures.
    #[serde(default)]
    pub dof_sprites: Vec<crate::runtime_objects::DOFSpriteInfo>,
    /// Level-of-detail fallback textures.
    #[serde(default)]
    pub lod_sprites: Vec<crate::runtime_objects::LODSpriteInfo>,
    /// Whether depth-of-field fallbacks are disabled.
    #[serde(default)]
    pub dof_disabled: bool,
    /// Whether level-of-detail fallbacks are disabled.
    #[serde(default)]
    pub lod_disabled: bool,
    /// The active depth-of-field level.
    #[serde(default)]
    pub dof_level: usize,
    /// The active level-of-detail level.
    #[serde(default)]
    pub lod_level: usize,
}

/// Create a 2D camera value for a generator runtime.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorCamera2dCreateRequest {
    /// An optional camera name for generator lookups.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// An optional camera selection index.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<i64>,
}

/// Create a 3D camera value for a generator runtime.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorCamera3dCreateRequest {
    /// An optional camera name for generator lookups.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// An optional camera selection index.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<i64>,
    /// The 3D projection kind (default perspective).
    #[serde(default)]
    pub kind: Option<crate::storyboarding3d::Camera3dKind>,
    /// Occlusion culling / hidden-surface removal options.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub occlusion: Option<crate::storyboarding3d::OcclusionOptions>,
}

/// A `Node3d.create` request: an empty group node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3dCreateRequest {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
    /// An existing storyboard layer handle to bind the node to.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub layer_handle: Option<usize>,
}

/// Append a child node, sprite or sprite group to a 3D group node and return
/// the updated node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Node3dAddChildRequest {
    /// The node to update.
    #[serde(alias = "object")]
    pub node: Node3d,
    /// The child node, storyboard sprite or storyboard layer/group to append.
    pub child: Node3dChild,
}

/// Append several child nodes, sprites and sprite groups to a 3D group node and
/// return the updated node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Node3dAddChildrenRequest {
    /// The node to update.
    #[serde(alias = "object")]
    pub node: Node3d,
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    pub children: Vec<Node3dChild>,
}

/// Return the 3D node subtree's keyframed time span.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Node3dTimeRangeRequest {
    /// The node to inspect.
    pub node: Node3d,
}

/// A keyframed span (`None` when a node has no keys).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema, Default)]
pub struct TimeRangeResult {
    /// The earliest keyframe time.
    #[serde(default)]
    pub start: Option<f64>,
    /// The latest keyframe time.
    #[serde(default)]
    pub end: Option<f64>,
}

pub use crate::runtime_objects::{Camera2dState, Object2dState, Object3dState};

/// A request to sample a 3D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Object3dStateRequest {
    /// The node to sample.
    pub node: Node3d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A request to sample a 2D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Object2dStateRequest {
    /// The node to sample.
    pub node: Node2d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A request to sample a 3D camera.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Camera3dStateRequest {
    /// The camera to sample.
    pub camera: Camera3d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A request to sample a 2D camera.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Camera2dStateRequest {
    /// The camera to sample.
    pub camera: Camera2d,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// Create a 3D line node referencing a line texture with optional origin and bitmap size.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Line3dCreateRequest {
    /// An optional line node name for generator lookups.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The line texture path.
    pub texture_path: String,
    /// The line anchor origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// A `Line3d.createEx` request (extended line with separate start/end thickness).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Line3dExCreateRequest {
    /// The body texture path.
    pub texture_path: String,
    /// The line anchor origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
    /// Optional edge texture path.
    #[serde(default)]
    pub edge_sprite: Option<String>,
    /// Optional cap texture path.
    #[serde(default)]
    pub cap_sprite: Option<String>,
    /// Whether caps rotate with the line direction.
    #[serde(default)]
    pub oriented_caps: Option<bool>,
    /// Minimum visible edge height.
    #[serde(default)]
    pub edge_overlap: Option<f64>,
    /// Cap overlap distance.
    #[serde(default)]
    pub cap_overlap: Option<f64>,
    /// Whether the start cap is enabled.
    #[serde(default)]
    pub enable_start_cap: Option<bool>,
    /// Whether the end cap is enabled.
    #[serde(default)]
    pub enable_end_cap: Option<bool>,
    /// Initial start thickness multiplier.
    #[serde(default)]
    pub start_thickness: Option<f64>,
    /// Initial end thickness multiplier.
    #[serde(default)]
    pub end_thickness: Option<f64>,
}

/// An `Object3d.rotationFlip` request: optionally negates a state's rotation.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object3dRotationFlipRequest {
    /// The state to update.
    pub state: Object3dState,
    /// Whether to negate the rotation.
    #[serde(default)]
    pub flip: Option<bool>,
}

/// Project a 3D point through the camera into screen-space x, y, depth and w.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dToScreenSpaceRequest {
    /// The sampled camera state.
    pub camera: crate::object3d::Camera3dState,
    /// The world-view-projection transform.
    pub transform: Matrix4,
    /// The world-space point to project.
    pub point: Vector3,
}

/// Linearize a normalized device depth value through the camera's clip planes.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dLinearizeZRequest {
    /// The sampled camera state.
    pub camera: crate::object3d::Camera3dState,
    /// The normalized device depth.
    pub z: f64,
}

/// Evaluate the camera's near/far distance fade opacity at a depth.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dOpacityAtRequest {
    /// The sampled camera state.
    pub camera: crate::object3d::Camera3dState,
    /// The projected `w` distance.
    pub distance: f64,
}

/// Create a 2D line node referencing a line texture with optional origin and bitmap size.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Line2dCreateRequest {
    /// An optional line node name for generator lookups.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The line texture path.
    pub texture_path: String,
    /// The line anchor origin.
    #[serde(default)]
    pub origin: Option<OsbOrigin>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Create a 2D triangle node with optional texture, origin and bitmap size.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Triangle2dCreateRequest {
    /// An optional triangle node name for generator lookups.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The triangle texture path.
    pub texture_path: String,
    /// The triangle anchor origin.
    #[serde(default)]
    pub origin: Option<OsbOrigin>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Create a 3D triangle node with optional texture, origin and bitmap size.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Triangle3dCreateRequest {
    /// An optional triangle node name for generator lookups.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The triangle texture path.
    pub texture_path: String,
    /// The triangle anchor origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Create a 3D mesh node with optional name, texture, origin and bitmap size.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
pub struct Mesh3dCreateRequest {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
}

/// Create a 2D mesh node with optional texture, origin and bitmap size.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Mesh2dCreateRequest {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The default texture path.
    #[serde(default)]
    pub texture_path: Option<String>,
    /// The texture anchor origin.
    #[serde(default)]
    pub origin: Option<OsbOrigin>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// Create an empty 3D camera value of the requested kind.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
pub struct Camera3dCreateRequest {
    /// The camera projection (default perspective).
    #[serde(default)]
    pub kind: Option<crate::storyboarding3d::Camera3dKind>,
}

/// Create an empty 2D group node with an optional name and layer.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dCreateRequest {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
    /// An existing storyboard layer handle to bind the node to.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub layer_handle: Option<usize>,
}

/// Append a child node, sprite or sprite group to a 2D group node and return
/// the updated node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Node2dAddChildRequest {
    /// The node to update.
    #[serde(alias = "object")]
    pub node: Node2d,
    /// The child node, storyboard sprite or storyboard layer/group to append.
    pub child: Node2dChild,
}

/// Append several child nodes, sprites and sprite groups to a 2D group node and
/// return the updated node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Node2dAddChildrenRequest {
    /// The node to update.
    #[serde(alias = "object")]
    pub node: Node2d,
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    pub children: Vec<Node2dChild>,
}

/// Return the 2D node subtree's keyframed time span.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Node2dTimeRangeRequest {
    /// The node to inspect.
    pub node: Node2d,
}
