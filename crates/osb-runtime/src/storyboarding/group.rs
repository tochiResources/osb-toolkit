//! Group transforms: a lightweight, vector-math-only transform graph for
//! sprite groups.
//!
//! Groups can carry the same transform commands as sprites (move, scale,
//! rotate, fade, color and anchor) and resolve them down to their descendant
//! sprites using 2D vector math. Unlike the 2D/3D scene nodes they have no
//! depth, camera or matrix-based scene pipeline.

use crate::math::{Color4, Vec2};

use super::sprite::OsbSprite;

/// A 2D affine transform stored as two basis vectors and a translation vector.
///
/// This is deliberately vector-based (no matrices) so group transforms stay a
/// small, self-contained 2D operation.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct VectorTransform2d {
    /// The transformed local X axis.
    pub x_axis: Vec2,
    /// The transformed local Y axis.
    pub y_axis: Vec2,
    /// The transformed local origin.
    pub translation: Vec2,
}

impl Default for VectorTransform2d {
    fn default() -> Self {
        Self::identity()
    }
}

impl VectorTransform2d {
    /// The identity transform.
    pub fn identity() -> Self {
        VectorTransform2d {
            x_axis: Vec2::UNIT_X,
            y_axis: Vec2::UNIT_Y,
            translation: Vec2::ZERO,
        }
    }

    /// Translation by `offset`.
    pub fn translation(offset: Vec2) -> Self {
        VectorTransform2d {
            x_axis: Vec2::UNIT_X,
            y_axis: Vec2::UNIT_Y,
            translation: offset,
        }
    }

    /// Rotation by `radians`.
    pub fn rotation(radians: f64) -> Self {
        let (sin, cos) = radians.sin_cos();
        VectorTransform2d {
            x_axis: Vec2::new(cos, sin),
            y_axis: Vec2::new(-sin, cos),
            translation: Vec2::ZERO,
        }
    }

    /// Axis scaling.
    pub fn scaling(scale: Vec2) -> Self {
        VectorTransform2d {
            x_axis: Vec2::new(scale.x, 0.0),
            y_axis: Vec2::new(0.0, scale.y),
            translation: Vec2::ZERO,
        }
    }

    /// Applies this transform's linear part to a vector.
    pub fn apply_vector(self, vector: Vec2) -> Vec2 {
        self.x_axis * vector.x + self.y_axis * vector.y
    }

    /// Applies this transform to a point.
    pub fn apply(self, point: Vec2) -> Vec2 {
        self.apply_vector(point) + self.translation
    }

    /// Composes `self` after `other` (`self * other`).
    pub fn compose(self, other: Self) -> Self {
        VectorTransform2d {
            x_axis: self.apply_vector(other.x_axis),
            y_axis: self.apply_vector(other.y_axis),
            translation: self.apply(other.translation),
        }
    }

    /// Extracts a `(rotation, scale)` pair from the basis vectors, dropping
    /// residual shear the same way the 2D scene resolver does.
    pub fn decompose(self) -> (f64, Vec2) {
        let len_x = self.x_axis.length();
        let len_y = self.y_axis.length();
        let determinant = self.x_axis.x * self.y_axis.y - self.y_axis.x * self.x_axis.y;
        if len_x >= len_y && len_x > 1e-12 {
            let rotation = self.x_axis.y.atan2(self.x_axis.x);
            (rotation, Vec2::new(len_x, determinant / len_x))
        } else if len_y > 1e-12 {
            let rotation = self.y_axis.y.atan2(self.y_axis.x) - std::f64::consts::FRAC_PI_2;
            (rotation, Vec2::new(determinant / len_y, len_y))
        } else {
            (0.0, Vec2::new(len_x, len_y))
        }
    }
}

/// A sprite or group transform state sampled at a point in time.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct ResolvedSpriteState {
    /// The sampled position in storyboard pixels.
    pub position: Vec2,
    /// The sampled per-axis scale.
    pub scale: Vec2,
    /// The sampled rotation in radians.
    pub rotation: f64,
    /// The sampled opacity in `0.0..=1.0`.
    pub opacity: f64,
    /// The sampled color tint.
    pub color: Color4,
    /// The sampled origin anchor offset.
    pub anchor: Vec2,
    /// Whether the sprite or group is additive.
    pub additive: bool,
    /// Whether the sprite or group is horizontally flipped.
    pub flip_h: bool,
    /// Whether the sprite or group is vertically flipped.
    pub flip_v: bool,
}

impl ResolvedSpriteState {
    /// Samples an [`OsbSprite`]'s local transform state at `time`.
    pub fn from_sprite(sprite: &OsbSprite, time: f64) -> Self {
        ResolvedSpriteState {
            position: sprite.position_at(time),
            scale: sprite.scale_at(time),
            rotation: sprite.rotation_at(time),
            opacity: sprite.opacity_at(time),
            color: sprite.color_at(time),
            anchor: sprite.anchor_at(time),
            additive: sprite.additive_at(time),
            flip_h: sprite.flip_h_at(time),
            flip_v: sprite.flip_v_at(time),
        }
    }

    /// The local vector transform for a sprite/group at `time`.
    pub fn local_transform(&self) -> VectorTransform2d {
        VectorTransform2d::translation(self.position)
            .compose(VectorTransform2d::rotation(self.rotation))
            .compose(VectorTransform2d::scaling(self.scale))
            .compose(VectorTransform2d::translation(-self.anchor))
    }
}

/// Multiplies two RGBA tints component-wise.
pub fn multiply_color(a: Color4, b: Color4) -> Color4 {
    Color4::new(a.r * b.r, a.g * b.g, a.b * b.b, a.a * b.a)
}

/// Whether an [`OsbSprite`] transform is completely identity (no initial
/// transform changes and no commands/loops/triggers).
pub fn is_identity_transform(sprite: &OsbSprite) -> bool {
    sprite.initial_position == Vec2::ZERO
        && sprite.initial_scale == Vec2::ONE
        && sprite.initial_rotation == 0.0
        && sprite.initial_opacity == 1.0
        && sprite.initial_color == Color4::WHITE
        && sprite.anchor_point == Vec2::ZERO
        && !sprite.additive
        && !sprite.flip_h
        && !sprite.flip_v
        && sprite.commands().is_empty()
        && sprite.loops().is_empty()
        && sprite.triggers().is_empty()
}
