//! Shared transform timelines and inherited object state.
//!
//! The 2D and 3D scene layers project the same composed-timeline model: every
//! animated field is a [`Timeline`], and the timeline as a whole contributes an
//! extra local transform on top of a node's static transform. Keeping the type
//! and the composition helpers here makes `storyboarding`/`storyboarding3d`
//! thin projections over the common model.

use crate::animations::timeline::{
    is_empty_all, reverse_all, scale_time_all, shift_all, time_range_of, Timeline,
};
use crate::math::{Color4, Matrix4, Quaternion, Vec2, Vec3};

/// A 2D node's per-field timeline (position/scale/rotation/opacity/color/anchor).
#[derive(Debug, Clone, PartialEq, Default)]
pub struct TransformTimeline2d {
    /// Sequenced translation clips (2-vector channels).
    pub position: Timeline,
    /// Sequenced per-axis scale clips (2-vector channels).
    pub scale: Timeline,
    /// Sequenced rotation clips in radians (scalar channels).
    pub rotation: Timeline,
    /// Sequenced opacity clips (scalar channels).
    pub opacity: Timeline,
    /// Sequenced tint clips (color channels).
    pub color: Timeline,
    /// Sequenced pivot clips (2-vector channels).
    pub anchor: Timeline,
}

impl TransformTimeline2d {
    /// An empty transform timeline (every field contributes identity).
    pub fn new() -> Self {
        TransformTimeline2d::default()
    }

    /// The sampled translation at `time` (zero when no clip is active).
    pub fn position_at(&self, time: f64) -> Vec2 {
        self.position
            .channel_at(time)
            .and_then(|channel| channel.vec2_at(time))
            .unwrap_or(Vec2::ZERO)
    }

    /// The sampled scale at `time` (unit when no clip is active).
    pub fn scale_at(&self, time: f64) -> Vec2 {
        self.scale
            .channel_at(time)
            .and_then(|channel| channel.vec2_at(time))
            .unwrap_or(Vec2::ONE)
    }

    /// The sampled rotation at `time` in radians (zero when no clip is active).
    pub fn rotation_at(&self, time: f64) -> f64 {
        self.rotation
            .channel_at(time)
            .and_then(|channel| channel.scalar_at(time))
            .unwrap_or(0.0)
    }

    /// The sampled opacity at `time` (one when no clip is active).
    pub fn opacity_at(&self, time: f64) -> f64 {
        self.opacity
            .channel_at(time)
            .and_then(|channel| channel.scalar_at(time))
            .unwrap_or(1.0)
    }

    /// The sampled tint at `time` (white when no clip is active).
    pub fn color_at(&self, time: f64) -> Color4 {
        self.color
            .channel_at(time)
            .and_then(|channel| channel.color_at(time))
            .unwrap_or(Color4::WHITE)
    }

    /// The sampled pivot at `time` (zero when no clip is active).
    pub fn anchor_at(&self, time: f64) -> Vec2 {
        self.anchor
            .channel_at(time)
            .and_then(|channel| channel.vec2_at(time))
            .unwrap_or(Vec2::ZERO)
    }

    /// The timeline's occupied `[start, end]` range across its fields.
    pub fn time_range(&self) -> Option<(f64, f64)> {
        time_range_of(&[
            &self.position,
            &self.scale,
            &self.rotation,
            &self.opacity,
            &self.color,
            &self.anchor,
        ])
    }

    /// The timeline's natural duration (last time minus first time).
    pub fn duration(&self) -> f64 {
        self.time_range().map(|(a, b)| b - a).unwrap_or(0.0)
    }

    /// Whether every field is empty.
    pub fn is_empty(&self) -> bool {
        is_empty_all(&[
            &self.position,
            &self.scale,
            &self.rotation,
            &self.opacity,
            &self.color,
            &self.anchor,
        ])
    }

    /// Shifts every field in time.
    pub fn shift(&mut self, delta: f64) -> &mut Self {
        shift_all(
            &mut [
                &mut self.position,
                &mut self.scale,
                &mut self.rotation,
                &mut self.opacity,
                &mut self.color,
                &mut self.anchor,
            ],
            delta,
        );
        self
    }

    /// Scales every field in time about `anchor`.
    pub fn scale_time(&mut self, factor: f64, anchor: f64) -> &mut Self {
        scale_time_all(
            &mut [
                &mut self.position,
                &mut self.scale,
                &mut self.rotation,
                &mut self.opacity,
                &mut self.color,
                &mut self.anchor,
            ],
            factor,
            anchor,
        );
        self
    }

    /// Reverses every field in time about `[start, end]`.
    pub fn reverse(&mut self, start: f64, end: f64) -> &mut Self {
        reverse_all(
            &mut [
                &mut self.position,
                &mut self.scale,
                &mut self.rotation,
                &mut self.opacity,
                &mut self.color,
                &mut self.anchor,
            ],
            start,
            end,
        );
        self
    }
}

/// A 3D node's per-field timeline (position/scale/rotation/pivot/z-depth/color/opacity).
#[derive(Debug, Clone, Default)]
pub struct TransformTimeline3d {
    /// Sequenced translation clips (3-vector channels).
    pub position: Timeline,
    /// Sequenced per-axis scale clips (3-vector channels).
    pub scale: Timeline,
    /// Sequenced Euler rotation clips in radians (3-vector channels).
    pub rotation: Timeline,
    /// Sequenced pivot clips (3-vector channels).
    pub pivot: Timeline,
    /// Sequenced `z_depth` clips (scalar channels).
    pub z_depth: Timeline,
    /// Sequenced tint clips (color channels).
    pub color: Timeline,
    /// Sequenced opacity clips (scalar channels).
    pub opacity: Timeline,
    /// Sequenced per-axis X rotation clips in radians (overrides `rotation.x`).
    pub rotation_x: Timeline,
    /// Sequenced per-axis Y rotation clips in radians (overrides `rotation.y`).
    pub rotation_y: Timeline,
    /// Sequenced per-axis Z rotation clips in radians (overrides `rotation.z`).
    pub rotation_z: Timeline,
    /// Sequenced quaternion rotation clips (4-component channels; overrides Euler).
    pub rotation_quaternion: Timeline,
}

impl TransformTimeline3d {
    /// An empty transform timeline (every field contributes identity).
    pub fn new() -> Self {
        TransformTimeline3d::default()
    }

    /// The sampled translation at `time` (zero when no clip is active).
    pub fn position_at(&self, time: f64) -> Vec3 {
        self.position
            .channel_at(time)
            .and_then(|channel| channel.vec3_at(time))
            .unwrap_or(Vec3::ZERO)
    }

    /// The sampled scale at `time` (unit when no clip is active).
    pub fn scale_at(&self, time: f64) -> Vec3 {
        self.scale
            .channel_at(time)
            .and_then(|channel| channel.vec3_at(time))
            .unwrap_or(Vec3::ONE)
    }

    /// The sampled Euler rotation at `time` in radians (zero when no clip is active).
    pub fn rotation_at(&self, time: f64) -> Vec3 {
        self.rotation
            .channel_at(time)
            .and_then(|channel| channel.vec3_at(time))
            .unwrap_or(Vec3::ZERO)
    }

    /// The sampled pivot at `time` (zero when no clip is active).
    pub fn pivot_at(&self, time: f64) -> Vec3 {
        self.pivot
            .channel_at(time)
            .and_then(|channel| channel.vec3_at(time))
            .unwrap_or(Vec3::ZERO)
    }

    /// The sampled `z_depth` at `time` (zero when no clip is active).
    pub fn z_depth_at(&self, time: f64) -> f64 {
        self.z_depth
            .channel_at(time)
            .and_then(|channel| channel.scalar_at(time))
            .unwrap_or(0.0)
    }

    /// The sampled tint at `time` (white when no clip is active).
    pub fn color_at(&self, time: f64) -> Color4 {
        self.color
            .channel_at(time)
            .and_then(|channel| channel.color_at(time))
            .unwrap_or(Color4::WHITE)
    }

    /// The sampled opacity at `time` (one when no clip is active).
    pub fn opacity_at(&self, time: f64) -> f64 {
        self.opacity
            .channel_at(time)
            .and_then(|channel| channel.scalar_at(time))
            .unwrap_or(1.0)
    }

    /// The sampled per-axis X rotation override, if active.
    pub fn rotation_x_at(&self, time: f64) -> Option<f64> {
        self.rotation_x
            .channel_at(time)
            .and_then(|channel| channel.scalar_at(time))
    }

    /// The sampled per-axis Y rotation override, if active.
    pub fn rotation_y_at(&self, time: f64) -> Option<f64> {
        self.rotation_y
            .channel_at(time)
            .and_then(|channel| channel.scalar_at(time))
    }

    /// The sampled per-axis Z rotation override, if active.
    pub fn rotation_z_at(&self, time: f64) -> Option<f64> {
        self.rotation_z
            .channel_at(time)
            .and_then(|channel| channel.scalar_at(time))
    }

    /// The sampled Euler rotation with per-axis overrides applied.
    pub fn euler_rotation_at(&self, time: f64) -> Vec3 {
        let mut rotation = self.rotation_at(time);
        if let Some(x) = self.rotation_x_at(time) {
            rotation.x = x;
        }
        if let Some(y) = self.rotation_y_at(time) {
            rotation.y = y;
        }
        if let Some(z) = self.rotation_z_at(time) {
            rotation.z = z;
        }
        rotation
    }

    /// The sampled quaternion rotation, if a quaternion clip is active.
    pub fn rotation_quaternion_at(&self, time: f64) -> Option<Quaternion> {
        let channel = self.rotation_quaternion.channel_at(time)?;
        match channel {
            crate::animations::keyframes::Channel::Color(kv) => kv
                .value_at(time)
                .map(|c| Quaternion::new(c.r, c.g, c.b, c.a).normalized()),
            crate::animations::keyframes::Channel::Vector3(kv) => kv
                .value_at(time)
                .map(|v| Quaternion::new(v.x, v.y, v.z, 1.0).normalized()),
            _ => None,
        }
    }

    /// The timeline's local transform at `time`.
    pub fn local_at(&self, time: f64) -> Matrix4 {
        let rotation = self.euler_rotation_at(time);
        let quaternion = self
            .rotation_quaternion_at(time)
            .unwrap_or_else(|| Quaternion::from_euler_angles(rotation.x, rotation.y, rotation.z));
        Matrix4::translation(self.position_at(time))
            .mul(&quaternion.to_matrix())
            .mul(&Matrix4::scale(self.scale_at(time)))
            .mul(&Matrix4::translation(-self.pivot_at(time)))
    }

    /// The timeline's occupied `[start, end]` range across its fields.
    pub fn time_range(&self) -> Option<(f64, f64)> {
        time_range_of(&[
            &self.position,
            &self.scale,
            &self.rotation,
            &self.pivot,
            &self.z_depth,
            &self.color,
            &self.opacity,
            &self.rotation_x,
            &self.rotation_y,
            &self.rotation_z,
            &self.rotation_quaternion,
        ])
    }

    /// The timeline's natural duration (last time minus first time).
    pub fn duration(&self) -> f64 {
        self.time_range().map(|(a, b)| b - a).unwrap_or(0.0)
    }

    /// Whether every field is empty.
    pub fn is_empty(&self) -> bool {
        is_empty_all(&[
            &self.position,
            &self.scale,
            &self.rotation,
            &self.pivot,
            &self.z_depth,
            &self.color,
            &self.opacity,
            &self.rotation_x,
            &self.rotation_y,
            &self.rotation_z,
            &self.rotation_quaternion,
        ])
    }

    /// Shifts every field in time.
    pub fn shift(&mut self, delta: f64) -> &mut Self {
        shift_all(
            &mut [
                &mut self.position,
                &mut self.scale,
                &mut self.rotation,
                &mut self.pivot,
                &mut self.z_depth,
                &mut self.color,
                &mut self.opacity,
                &mut self.rotation_x,
                &mut self.rotation_y,
                &mut self.rotation_z,
                &mut self.rotation_quaternion,
            ],
            delta,
        );
        self
    }

    /// Scales every field in time about `anchor`.
    pub fn scale_time(&mut self, factor: f64, anchor: f64) -> &mut Self {
        scale_time_all(
            &mut [
                &mut self.position,
                &mut self.scale,
                &mut self.rotation,
                &mut self.pivot,
                &mut self.z_depth,
                &mut self.color,
                &mut self.opacity,
                &mut self.rotation_x,
                &mut self.rotation_y,
                &mut self.rotation_z,
                &mut self.rotation_quaternion,
            ],
            factor,
            anchor,
        );
        self
    }

    /// Reverses every field in time about `[start, end]`.
    pub fn reverse(&mut self, start: f64, end: f64) -> &mut Self {
        reverse_all(
            &mut [
                &mut self.position,
                &mut self.scale,
                &mut self.rotation,
                &mut self.pivot,
                &mut self.z_depth,
                &mut self.color,
                &mut self.opacity,
                &mut self.rotation_x,
                &mut self.rotation_y,
                &mut self.rotation_z,
                &mut self.rotation_quaternion,
            ],
            start,
            end,
        );
        self
    }
}

/// The inherited transform/color/opacity of a 3D node at one time.
#[derive(Debug, Clone, Copy)]
pub struct Object3dState {
    /// The accumulated world transform.
    pub world_transform: Matrix4,
    /// The inherited tint.
    pub color: Color4,
    /// The inherited opacity.
    pub opacity: f64,
    /// Accumulated Euler rotation in radians (X/Y/Z).
    pub rotation_xyz: Vec3,
    /// Accumulated painter's-algorithm depth offset.
    pub z_depth: f64,
    /// Accumulated Euler rotation sampled one frame earlier (ms `-33.3`).
    pub rotation_before: Vec3,
    /// The sample time in milliseconds.
    pub time: f64,
    /// Determinant of the world transform's 3x3 part; negative means mirrored.
    pub determinant: f64,
}

impl Object3dState {
    /// The identity state.
    pub fn initial() -> Self {
        Object3dState {
            world_transform: Matrix4::identity(),
            color: Color4::WHITE,
            opacity: 1.0,
            rotation_xyz: Vec3::ZERO,
            z_depth: 0.0,
            rotation_before: Vec3::ZERO,
            time: 0.0,
            determinant: 1.0,
        }
    }

    /// Negates the accumulated Euler rotation in place and returns the state.
    pub fn rotation_flip(&mut self, flip: bool) -> &mut Self {
        if flip {
            self.rotation_xyz = -self.rotation_xyz;
        }
        self
    }
}
