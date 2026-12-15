//! Scene and object value operations: the class-scoped factories/operations for
//! the 2D/3D object hierarchy, plus the generator's scene and transaction
//! surface. These are value-in/value-out requests; the runtime remains the
//! source of truth for construction and baking.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::{OsbLayer, OsbOrigin};
use crate::math::{Color4, Matrix4, Vector2, Vector3};
use crate::model::LayerHandle;
use crate::storyboarding2d::{Camera2dInput, Node2dInput, Scene2dInput};
use crate::storyboarding3d::{Camera3dInput, Node3dInput, Scene3dInput};

/// The dimension of an empty scene created by the generator.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum SceneKind {
    /// A 2D scene.
    Scene2d,
    /// A 3D scene.
    Scene3d,
}

/// A 2D-or-3D scene value. Exactly one field is expected.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneInput {
    /// A 2D scene.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub scene2d: Option<Scene2dInput>,
    /// A 3D scene.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub scene3d: Option<Scene3dInput>,
}

/// Create an anonymous nested child group beneath the specified parent layer or group.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct GeneratorGroupRequest {
    /// The parent layer or group handle.
    pub parent: LayerHandle,
}

/// A `Generator.createScene` request: the scene dimension and optional metadata.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SceneCreateRequest {
    /// The dimension of the empty scene.
    pub kind: SceneKind,
    /// An optional scene name for generator lookups.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// An optional scene selection index.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<i64>,
}

/// A `Generator.generateScene` request: the scene to bake.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct SceneGenerateRequest {
    /// The 2D or 3D scene.
    pub scene: SceneInput,
}

/// A 2D-or-3D node value returned by the common generator factories.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneNodeValue {
    /// A 2D node.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub node2d: Option<Node2dInput>,
    /// A 3D node.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub node3d: Option<Node3dInput>,
}

/// A 2D-or-3D camera value returned by the common generator factories.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneCameraValue {
    /// A 2D camera.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub camera2d: Option<Camera2dInput>,
    /// A 3D camera.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub camera3d: Option<Camera3dInput>,
}

/// Create a 2D or 3D scene node value of the requested dimension.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorNodeCreateRequest {
    /// The scene dimension.
    pub dimension: SceneKind,
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The osu! layer.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
}

/// Create a 2D or 3D sprite node value of the requested dimension.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorSpriteCreateRequest {
    /// The scene dimension.
    pub dimension: SceneKind,
    /// An optional sprite node name for generator lookups.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The sprite texture path.
    pub texture_path: String,
    /// The 2D anchor origin (used for `scene2d`).
    #[serde(default)]
    pub origin: Option<OsbOrigin>,
    /// The 3D anchor origin id (used for `scene3d`).
    #[serde(default)]
    pub origin3d: Option<u8>,
    /// Whether the sprite composites additively.
    #[serde(default)]
    pub additive: Option<bool>,
}

/// Create a 2D or 3D camera reference value for use in a scene.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorCameraCreateRequest {
    /// The scene dimension.
    pub dimension: SceneKind,
    /// An optional camera name for generator lookups.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// An optional camera selection index.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<i64>,
    /// The 3D projection kind (ignored for 2D cameras).
    #[serde(default)]
    pub kind: Option<crate::storyboarding3d::Camera3dKind>,
}

/// A `Node3d.create` request: an empty group node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
pub struct Node3dCreateRequest {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The osu! layer this node writes to.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
}

/// Append a child node to a 3D group node and return the updated node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Node3dAddChildRequest {
    /// The node to update.
    pub node: Node3dInput,
    /// The child to append.
    pub child: Node3dInput,
}

/// Return the 3D node subtree's keyframed time span.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Node3dTimeRangeRequest {
    /// The node to inspect.
    pub node: Node3dInput,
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

/// A sampled 3D object state.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object3dState {
    /// The accumulated world transform.
    pub world_transform: Matrix4,
    /// The inherited tint.
    pub color: Color4,
    /// The inherited opacity.
    pub opacity: f64,
    /// Accumulated Euler rotation in radians.
    pub rotation_xyz: Vector3,
    /// Accumulated painter's-algorithm depth.
    pub z_depth: f64,
    /// Accumulated Euler rotation sampled one frame earlier (`time - 33.3`).
    pub rotation_before: Vector3,
    /// The sample time in milliseconds.
    pub time: f64,
    /// The world-transform determinant (negative means mirrored).
    pub determinant: f64,
}

/// A sampled 2D object state.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Object2dState {
    /// Sampled translation.
    pub position: Vector2,
    /// Sampled per-axis scale.
    pub scale: Vector2,
    /// Sampled rotation in radians.
    pub rotation: f64,
    /// Sampled opacity.
    pub opacity: f64,
    /// Sampled tint.
    pub color: Color4,
    /// Sampled anchor offset.
    pub anchor: Vector2,
}

/// A sampled 2D camera state.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dState {
    /// Sampled camera position.
    pub position: Vector2,
    /// Sampled zoom.
    pub zoom: Vector2,
    /// Sampled roll.
    pub rotation: f64,
    /// Sampled anchor.
    pub anchor: Vector2,
}

/// A request to sample a 3D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Object3dStateRequest {
    /// The node to sample.
    pub node: Node3dInput,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A request to sample a 2D node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Object2dStateRequest {
    /// The node to sample.
    pub node: Node2dInput,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A request to sample a 3D camera.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Camera3dStateRequest {
    /// The camera to sample.
    pub camera: Camera3dInput,
    /// The sample time in milliseconds.
    pub time: f64,
}

/// A request to sample a 2D camera.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Camera2dStateRequest {
    /// The camera to sample.
    pub camera: Camera2dInput,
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
pub struct Node2dCreateRequest {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The osu! layer this node writes to.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
}

/// Append a child node to a 2D group node and return the updated node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Node2dAddChildRequest {
    /// The node to update.
    pub node: Node2dInput,
    /// The child to append.
    pub child: Node2dInput,
}

/// Return the 2D node subtree's keyframed time span.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Node2dTimeRangeRequest {
    /// The node to inspect.
    pub node: Node2dInput,
}
