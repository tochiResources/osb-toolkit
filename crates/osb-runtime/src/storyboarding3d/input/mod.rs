//! Plain, serializable 3D input for the bake, shared by Rust, TypeScript and
//! C# via the golden-vector corpus (of the plan). It is the same
//! shape that the built-in 3D object parser (§5.12) and the procedural sprite
//! service consume.

use serde::{Deserialize, Serialize};

use crate::animations::keyframes::Channel;
use crate::animations::timeline::Timeline;
use crate::animations::{KeyframedValue, OsbEasing};
use crate::math::{Color4, Quaternion, Vec2, Vec3};
use crate::storyboarding::{ActiveSpan, OsbLayer, OsbOrigin, SpriteFallback};

use super::camera::{Camera3d, OrthographicCamera, PerspectiveCamera};
use super::mesh::Face;
use super::node::{
    Line3d, Line3dEx, Mesh3d, Node3d, Object3d, RotationMode, SorterType, Sprite3d,
    TransformTimeline3d, Triangle3d,
};
use super::occlusion::OcclusionOptions;
use super::scene::{bake, BakeOptions, BakedStoryboard};

#[derive(Debug, Clone, Copy, Serialize, Deserialize)]
pub struct Keyframe4 {
    pub time: f64,
    pub value: [f64; 4],
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct Keyframe3 {
    pub time: f64,
    pub value: [f64; 3],
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct Keyframe2 {
    pub time: f64,
    pub value: [f64; 2],
}

#[derive(Debug, Clone, Serialize, Deserialize)]
pub struct Keyframe1 {
    pub time: f64,
    pub value: f64,
}

/// The kind of object in a plain 3D input tree.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub enum NodeKind {
    /// A transform-only group node.
    Group,
    /// A textured sprite leaf.
    Sprite,
    /// A line/capsule.
    Line,
    /// An extended line with separate start/end thickness and optional edge/cap sprites.
    LineEx,
    /// A filled triangle.
    Triangle,
    /// An indexed mesh.
    Mesh,
}

/// One face in a plain mesh input.
#[derive(Debug, Clone, Default, Serialize, Deserialize)]
pub struct MeshFaceInput {
    #[serde(default)]
    pub indices: Vec<u32>,
    #[serde(default)]
    pub material: Option<String>,
}

/// An object node in a plain 3D input tree.
///
/// `sprite`-only nodes remain supported for compatibility. New callers set
/// `kind` (or the corresponding object fields) to build a group, sprite, line,
/// triangle or mesh.
#[derive(Debug, Clone, Serialize, Deserialize, Default)]
#[serde(rename_all = "camelCase")]
pub struct NodeInput {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The osu! layer this object's sprites are written to.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
    /// The object kind; omitted inputs are inferred from their fields.
    #[serde(default)]
    pub kind: Option<NodeKind>,
    /// The sprite texture path (required for a sprite, optional otherwise).
    #[serde(default)]
    pub sprite: String,
    #[serde(default)]
    pub origin: Option<u8>,
    #[serde(default)]
    pub additive: Option<bool>,
    #[serde(default)]
    pub position: Vec<Keyframe3>,
    #[serde(default)]
    pub scale: Vec<Keyframe3>,
    /// Euler rotation in radians (X/Y/Z).
    #[serde(default)]
    pub rotation: Vec<Keyframe3>,
    /// Independent X-axis rotation keyframes in radians (overrides `rotation.x`).
    #[serde(default)]
    pub rotation_x: Vec<Keyframe1>,
    /// Independent Y-axis rotation keyframes in radians (overrides `rotation.y`).
    #[serde(default)]
    pub rotation_y: Vec<Keyframe1>,
    /// Independent Z-axis rotation keyframes in radians (overrides `rotation.z`).
    #[serde(default)]
    pub rotation_z: Vec<Keyframe1>,
    /// Quaternion rotation keyframes `[x, y, z, w]` (replaces Euler rotation when non-empty).
    #[serde(default)]
    pub orientation: Vec<Keyframe4>,
    /// The local pivot rotation/scale act about.
    #[serde(default)]
    pub pivot: Vec<Keyframe3>,
    #[serde(default)]
    pub sprite_scale: Vec<Keyframe2>,
    #[serde(default)]
    pub sprite_rotation: Vec<Keyframe1>,
    #[serde(default)]
    pub rotation_mode: Option<String>,
    /// Frame sprite paths for an animation plane (empty = a still sprite).
    #[serde(default)]
    pub frames: Vec<String>,
    #[serde(default)]
    pub frame_delay: Option<f64>,
    /// Painter's-algorithm depth offset (accumulated down the tree).
    #[serde(default)]
    pub z_depth: Vec<Keyframe1>,
    #[serde(default)]
    pub color: Vec<Keyframe4>,
    #[serde(default)]
    pub opacity: Vec<Keyframe1>,
    #[serde(default)]
    pub inherits_color: Option<bool>,
    #[serde(default)]
    pub inherits_opacity: Option<bool>,
    #[serde(default)]
    pub inherits_rotation: Option<bool>,
    #[serde(default)]
    pub inherits_z_depth: Option<bool>,
    #[serde(default)]
    pub use_distance_fade: Option<bool>,
    /// The child ordering strategy (`default`, `byIndex`, `byIndexReversed`,
    /// `first2dThen3d`, `first3dThen2d`).
    #[serde(default)]
    pub sorter: Option<SorterType>,
    /// The node's sort key used by index sorters.
    #[serde(default)]
    pub sort_index: Option<f64>,
    /// Whether this object draws below its parent sprite.
    #[serde(default)]
    pub draw_below_parent: Option<bool>,
    /// The in/out point pairs the object is active in.
    #[serde(default)]
    pub active_spans: Vec<ActiveSpan>,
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
    /// Depth-of-field fallback textures.
    #[serde(default)]
    pub dof_sprites: Vec<SpriteFallback>,
    /// Level-of-detail fallback textures.
    #[serde(default)]
    pub lod_sprites: Vec<SpriteFallback>,
    /// Whether this object's children inherit its osu! layer.
    #[serde(default)]
    pub children_inherit_layer: Option<bool>,
    /// Whether this object belongs to a composition group.
    #[serde(default)]
    pub within_composition: Option<bool>,
    /// Whether this node is a scene root (not itself drawn).
    #[serde(default)]
    pub is_scene: Option<bool>,
    /// Whether this node is a camera (not itself drawn).
    #[serde(default)]
    pub is_camera: Option<bool>,
    /// Whether this node carries 3D content.
    #[serde(default)]
    pub has_3d: Option<bool>,
    /// Whether this node was authored as 3D (used by sorter strategies).
    #[serde(default)]
    pub was_3d: Option<bool>,
    /// The line start point.
    #[serde(default)]
    pub start: Vec<Keyframe3>,
    /// The line end point.
    #[serde(default)]
    pub end: Vec<Keyframe3>,
    /// The line thickness.
    #[serde(default)]
    pub thickness: Vec<Keyframe1>,
    /// Line3dEx start-end thickness multiplier near the start.
    #[serde(default)]
    pub start_thickness: Vec<Keyframe1>,
    /// Line3dEx start-end thickness multiplier near the end.
    #[serde(default)]
    pub end_thickness: Vec<Keyframe1>,
    /// Optional Line3dEx edge sprite path.
    #[serde(default)]
    pub edge_sprite: Option<String>,
    /// Optional Line3dEx cap sprite path.
    #[serde(default)]
    pub cap_sprite: Option<String>,
    /// Whether Line3dEx caps rotate with the line direction.
    #[serde(default)]
    pub oriented_caps: Option<bool>,
    /// Minimum visible edge height for Line3dEx.
    #[serde(default)]
    pub edge_overlap: Option<f64>,
    /// Cap overlap distance in Line3dEx.
    #[serde(default)]
    pub cap_overlap: Option<f64>,
    /// Whether the Line3dEx start cap is enabled.
    #[serde(default)]
    pub enable_start_cap: Option<bool>,
    /// Whether the Line3dEx end cap is enabled.
    #[serde(default)]
    pub enable_end_cap: Option<bool>,
    /// The triangle points `[p0, p1, p2]`.
    #[serde(default)]
    pub points: Vec<Vec<Keyframe3>>,
    /// Mesh vertices.
    #[serde(default)]
    pub vertices: Vec<crate::math::Vec3>,
    /// Mesh faces.
    #[serde(default)]
    pub faces: Vec<MeshFaceInput>,
    /// Material name -> sprite path.
    #[serde(default)]
    pub materials: std::collections::BTreeMap<String, String>,
    /// The sprite bitmap size used for primitive scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
    /// An optional per-field timeline, composed as an extra local transform.
    #[serde(default)]
    pub timeline: Option<TransformTimeline3dInput>,
    /// A 2D scene drawn in this node's local space.
    #[serde(default)]
    pub scene2d: Option<serde_json::Value>,
    #[serde(default)]
    pub children: Vec<NodeInput>,
}

/// Which projection a 3D camera uses.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, Default)]
#[serde(rename_all = "camelCase")]
pub enum CameraKind {
    /// A perspective projection.
    #[default]
    Perspective,
    /// An orthographic/axonometric projection.
    Orthographic,
}

/// A plain keyframe in a timeline clip's channel: its component count (the
/// `value` length) selects the channel shape (1/2/3/4), and `easing` is the
/// [`OsbEasing`] id of the segment from this key to the next (omitted = linear).
#[derive(Debug, Clone, Serialize, Deserialize, Default)]
pub struct TimelineKeyInput {
    pub time: f64,
    #[serde(default)]
    pub value: Vec<f64>,
    #[serde(default)]
    pub easing: Option<u8>,
}

/// A plain timeline clip: a channel placed at `start` (keyframe times are
/// clip-relative).
#[derive(Debug, Clone, Serialize, Deserialize, Default)]
pub struct TimelineClipInput {
    #[serde(default)]
    pub start: f64,
    #[serde(default)]
    pub keys: Vec<TimelineKeyInput>,
}

/// A plain timeline: clips plus nested groups (all sharing the time coordinate).
#[derive(Debug, Clone, Serialize, Deserialize, Default)]
pub struct TimelineInput {
    #[serde(default)]
    pub clips: Vec<TimelineClipInput>,
    #[serde(default)]
    pub children: Vec<TimelineInput>,
}

/// A plain per-field 3D transform timeline (each field is a [`TimelineInput`]).
#[derive(Debug, Clone, Serialize, Deserialize, Default)]
#[serde(rename_all = "camelCase")]
pub struct TransformTimeline3dInput {
    #[serde(default)]
    pub position: TimelineInput,
    #[serde(default)]
    pub scale: TimelineInput,
    #[serde(default)]
    pub rotation: TimelineInput,
    #[serde(default)]
    pub rotation_x: TimelineInput,
    #[serde(default)]
    pub rotation_y: TimelineInput,
    #[serde(default)]
    pub rotation_z: TimelineInput,
    #[serde(default)]
    pub orientation: TimelineInput,
    #[serde(default)]
    pub pivot: TimelineInput,
    #[serde(default)]
    pub z_depth: TimelineInput,
    #[serde(default)]
    pub color: TimelineInput,
    #[serde(default)]
    pub opacity: TimelineInput,
}

/// A keyframed 3D camera node in a plain 3D input.
#[derive(Debug, Clone, Serialize, Deserialize, Default)]
#[serde(rename_all = "camelCase")]
pub struct CameraInput {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The camera's explicit selection index.
    #[serde(default)]
    pub index: Option<i64>,
    /// The projection kind (default perspective).
    #[serde(default)]
    pub kind: Option<CameraKind>,
    #[serde(default)]
    pub position: Vec<Keyframe3>,
    #[serde(default)]
    pub target: Vec<Keyframe3>,
    #[serde(default)]
    pub up: Vec<Keyframe3>,
    #[serde(default)]
    pub vertical_fov: Vec<Keyframe1>,
    #[serde(default)]
    pub horizontal_fov: Vec<Keyframe1>,
    #[serde(default)]
    pub near_clip: Vec<Keyframe1>,
    #[serde(default)]
    pub near_fade: Vec<Keyframe1>,
    #[serde(default)]
    pub far_fade: Vec<Keyframe1>,
    #[serde(default)]
    pub far_clip: Vec<Keyframe1>,
    /// The orthographic view height in world units.
    #[serde(default)]
    pub view_height: Vec<Keyframe1>,
    /// Camera roll about the view direction, in radians.
    #[serde(default)]
    pub roll: Vec<Keyframe1>,
    #[serde(default)]
    pub dof_focus: Vec<Keyframe1>,
    #[serde(default)]
    pub dof_range: Vec<Keyframe1>,
    #[serde(default)]
    pub dof_max_blur: Vec<Keyframe1>,
    #[serde(default)]
    pub resolution: Option<[f64; 2]>,
    /// Node-local scale keyframes.
    #[serde(default)]
    pub scale: Vec<Keyframe3>,
    /// Node-local depth offset keyframes.
    #[serde(default)]
    pub z_depth: Vec<Keyframe1>,
    /// Node-local tint keyframes.
    #[serde(default)]
    pub color: Vec<Keyframe4>,
    /// Node-local opacity keyframes.
    #[serde(default)]
    pub opacity: Vec<Keyframe1>,
    /// The camera node's per-field transform timeline.
    #[serde(default)]
    pub timeline: Option<TransformTimeline3dInput>,
    /// Child nodes attached to the camera node.
    #[serde(default)]
    pub children: Vec<NodeInput>,
    /// Occlusion culling / hidden-surface removal options for this camera.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub occlusion: Option<OcclusionOptions>,
}

#[derive(Debug, Clone, Serialize, Deserialize, Default)]
#[serde(rename_all = "camelCase")]
pub struct OptionsInput {
    #[serde(default)]
    pub start_time: Option<f64>,
    #[serde(default)]
    pub end_time: Option<f64>,
    #[serde(default)]
    pub time_step: Option<f64>,
    #[serde(default)]
    pub tolerance_2d: Option<f64>,
    #[serde(default)]
    pub tolerance_1d: Option<f64>,
    #[serde(default)]
    pub decimals: Option<u32>,
    #[serde(default)]
    pub multithreaded: Option<bool>,
    #[serde(default)]
    pub adaptive_sampling: Option<bool>,
    #[serde(default)]
    pub adaptive_tolerance_px: Option<f64>,
    #[serde(default)]
    pub depth_sort: Option<bool>,
    #[serde(default)]
    pub depth_buckets: Option<u8>,
    #[serde(default)]
    pub occlusion: Option<OcclusionOptions>,
}

/// Plain 3D input for the bake.
#[derive(Debug, Clone, Serialize, Deserialize, Default)]
pub struct Bake3dInput {
    pub nodes: Vec<NodeInput>,
    #[serde(default)]
    pub camera: CameraInput,
    #[serde(default)]
    pub options: OptionsInput,
}

#[cfg(test)]
mod tests;

mod channel;
use channel::*;
mod build;
mod camera;
pub use build::*;
pub use camera::*;
