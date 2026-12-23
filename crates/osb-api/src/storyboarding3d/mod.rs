//! Wire shapes for the 3D storyboard scene (`Scene3d`) and the 3D -> 2D bake,
//! mirroring `osb-runtime`'s `storyboarding3d::{input,scene,optimize}`.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::OsbLayer;
use crate::math::{Color4, Vector2, Vector3};
use crate::model::ActiveSpan;
use crate::object3d::LegacyAxis;
use crate::storyboard::{StoryboardLayer, StoryboardSprite};
use crate::storyboarding2d::{Scene2d, Timeline};
pub use osb_runtime::storyboarding3d::{OcclusionMethod, OcclusionOptions};

/// A keyframed RGBA colour.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Keyframe4 {
    /// The keyframe time in milliseconds.
    pub time: f64,
    /// The value `[r, g, b, a]`.
    pub value: [f64; 4],
}

/// The kind of object in a plain 3D scene tree.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum Node3dKind {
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

/// How a 3D node's children are sorted during traversal.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub enum SorterType {
    /// Keep insertion order.
    #[default]
    Default,
    /// Sort by descending `sortIndex`.
    ByIndex,
    /// Sort by ascending `sortIndex`.
    ByIndexReversed,
    /// Draw 2D children before 3D children.
    First2dThen3d,
    /// Draw 3D children before 2D children.
    First3dThen2d,
}

/// Which projection a 3D camera uses.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum Camera3dKind {
    /// A perspective projection.
    Perspective,
    /// An orthographic/axonometric projection.
    Orthographic,
}

/// One face in a plain mesh input.
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct MeshFace {
    /// The triangle/quad vertex indices.
    #[serde(default)]
    pub indices: Vec<u32>,
    /// The material name (mapped by the node's `materials`).
    #[serde(default)]
    pub material: Option<String>,
}

/// A keyframed scalar.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Keyframe1 {
    /// The keyframe time in milliseconds.
    pub time: f64,
    /// The scalar keyframe value.
    pub value: f64,
}

/// A keyframed 2D value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Keyframe2 {
    /// The keyframe time in milliseconds.
    pub time: f64,
    /// The value `[x, y]`.
    pub value: [f64; 2],
}

/// A keyframed 3D value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Keyframe3 {
    /// The keyframe time in milliseconds.
    pub time: f64,
    /// The value `[x, y, z]`.
    pub value: [f64; 3],
}

/// A 3D node's per-field transform timeline.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct TransformTimeline3d {
    /// Position offset over time.
    #[serde(default)]
    pub position: Timeline,
    /// Additional scale over time.
    #[serde(default)]
    pub scale: Timeline,
    /// Additional rotation over time.
    #[serde(default)]
    pub rotation: Timeline,
    /// Additional per-axis X rotation over time (overrides `rotation.x`).
    #[serde(default)]
    pub rotation_x: Timeline,
    /// Additional per-axis Y rotation over time (overrides `rotation.y`).
    #[serde(default)]
    pub rotation_y: Timeline,
    /// Additional per-axis Z rotation over time (overrides `rotation.z`).
    #[serde(default)]
    pub rotation_z: Timeline,
    /// Additional quaternion rotation over time (4 components `[x, y, z, w]`).
    #[serde(default)]
    pub orientation: Timeline,
    /// Pivot offset over time.
    #[serde(default)]
    pub pivot: Timeline,
    /// Depth offset over time.
    #[serde(default)]
    pub z_depth: Timeline,
    /// Colour multiplier over time.
    #[serde(default)]
    pub color: Timeline,
    /// Opacity multiplier over time.
    #[serde(default)]
    pub opacity: Timeline,
}

mod node;
pub use node::*;
mod scene;
pub use scene::*;
