//! The 3D scene object hierarchy.
//!
//! `Object3d` is the base trait every scene object implements: it holds children,
//! contributes an optional local transform and inherited color/opacity/depth, and
//! projects zero or more sprite leaves. `Node3d` is the transform-carrying node;
//! `Sprite3d`, `Line3d`, `Triangle3d` and `Mesh3d` derive from it, adding the
//! visual. The scene tree is a `Vec<Box<dyn Object3d>>`, so the bake walks any mix
//! of objects polymorphically - the same shape as the reference toolkit's
//! `Object3d` / `Node3d` / `Sprite3d` class tree, expressed with a trait plus
//! composition (Rust has no classical inheritance).

use std::collections::BTreeMap;

use crate::animations::KeyframedValue;

use crate::math::{Color4, Matrix4, Quaternion, Vec2, Vec3};
use crate::storyboarding::{ActiveSpan, Activity, Node2d, OsbLayer, OsbOrigin};

use super::camera::CameraState;
use super::mesh::{Face, LineSegment, Quad, Triangle};

/// How a node's children are sorted during traversal.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, serde::Serialize, serde::Deserialize)]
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

/// How a sprite orients itself in screenspace.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum RotationMode {
    /// No automatic rotation; the sprite keeps its `sprite_rotation`.
    Fixed,
    /// Aligns the sprite's X axis with the node's projected X axis.
    #[default]
    UnitX,
    /// Aligns the sprite's Y axis with the node's projected Y axis.
    UnitY,
}

/// The projected state of one sprite leaf at one time.
#[derive(Debug, Clone)]
pub struct SpriteState {
    pub position: Vec2,
    pub scale: Vec2,
    pub rotation: f64,
    pub color: Color4,
    pub opacity: f64,
    pub additive: bool,
    pub depth: f64,
    /// Accumulated `z_depth`, used for depth buckets and painter sorting.
    pub z_depth: f64,
    /// Approximate depth-of-field blur radius in pixels.
    pub blur: f64,
    /// Active DOF/LOD fallback texture path; empty uses the leaf's texture.
    pub texture_path: String,
}

/// A sprite leaf's identity, stable across time (so the bake can group its
/// per-time samples into one output sprite).
#[derive(Debug, Clone, PartialEq)]
pub struct LeafMeta {
    pub sprite_path: String,
    pub origin: OsbOrigin,
    pub osb_layer: Option<OsbLayer>,
    pub additive: bool,
    /// Whether the leaf is drawn mirrored horizontally (mesh faces from behind).
    pub flip_h: bool,
    /// When the leaf is active, intersected along its ancestors.
    pub activity: Activity,
}

pub use crate::common::transform::Object3dState;

pub use crate::common::transform::TransformTimeline3d;

// Leaves expose their embedded base node transparently, so `node.field` and
// node methods are available directly on `Sprite3d`, `Line3d`, `Line3dEx`,
// `Triangle3d` and `Mesh3d` like inherited members.
macro_rules! deref_to_node3d {
    ($($ty:ident),+ $(,)?) => {
        $(
            impl std::ops::Deref for $ty {
                type Target = Node3d;
                fn deref(&self) -> &Self::Target {
                    &self.node
                }
            }
            impl std::ops::DerefMut for $ty {
                fn deref_mut(&mut self) -> &mut Self::Target {
                    &mut self.node
                }
            }
        )+
    };
}
deref_to_node3d!(Sprite3d, Line3d, Line3dEx, Triangle3d, Mesh3d);

const ORIGIN_TOP_LEFT: u8 = 0;
const ORIGIN_CENTRE_LEFT: u8 = 3;

/// The signed determinant of the transform's upper-left 3x3.
fn determinant3(m: &Matrix4) -> f64 {
    let a = m.m[0];
    let b = m.m[4];
    let c = m.m[8];
    let d = m.m[1];
    let e = m.m[5];
    let f = m.m[9];
    let g = m.m[2];
    let h = m.m[6];
    let i = m.m[10];
    a * (e * i - f * h) - b * (d * i - f * g) + c * (d * h - e * g)
}

/// The per-axis scale of an affine transform (column lengths).
pub(crate) fn extract_scale(m: &Matrix4) -> Vec3 {
    let column = |c: usize| {
        let (x, y, z) = (m.m[c * 4], m.m[c * 4 + 1], m.m[c * 4 + 2]);
        (x * x + y * y + z * z).sqrt()
    };
    Vec3::new(column(0), column(1), column(2))
}

/// Component-wise color multiply (inherited color), matching `CommandColor *`.
fn multiply_color(a: Color4, b: Color4) -> Color4 {
    Color4::new(a.r * b.r, a.g * b.g, a.b * b.b, a.a * b.a)
}

#[cfg(test)]
mod tests;

mod object;
pub use object::*;
mod graph;
pub use graph::*;
mod sprite;
pub use sprite::*;
mod line;
pub use line::*;
mod shapes;
pub use shapes::*;
