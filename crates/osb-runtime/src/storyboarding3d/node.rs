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
use crate::storyboarding::{Node2d, OsbLayer, OsbOrigin};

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
#[derive(Debug, Clone, Copy)]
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
}

/// A sprite leaf's identity, stable across time (so the bake can group its
/// per-time samples into one output sprite).
#[derive(Debug, Clone, PartialEq, Eq)]
pub struct LeafMeta {
    pub sprite_path: String,
    pub origin: OsbOrigin,
    pub osb_layer: Option<OsbLayer>,
    pub additive: bool,
    /// Whether the leaf is drawn mirrored horizontally (mesh faces from behind).
    pub flip_h: bool,
}

/// The base of every 3D scene object.
pub trait Object3d: std::fmt::Debug + Send + Sync {
    /// A label for debugging.
    fn name(&self) -> &str;
    /// The osu! layer this object's sprites are written to, if any.
    fn layer(&self) -> Option<OsbLayer>;
    /// The object's children.
    fn children(&self) -> &[Box<dyn Object3d>];
    /// Mutable access to the children.
    fn children_mut(&mut self) -> &mut Vec<Box<dyn Object3d>>;
    /// A boxed clone (so `Box<dyn Object3d>: Clone`).
    fn clone_box(&self) -> Box<dyn Object3d>;

    /// Adds a child object.
    fn add(&mut self, child: Box<dyn Object3d>) {
        self.children_mut().push(child);
    }

    /// Adds several child objects in one call (mirrors the reference toolkit's
    /// bulk `Add(children)` node API).
    fn add_children(&mut self, children: Vec<Box<dyn Object3d>>) {
        self.children_mut().extend(children);
    }

    // -- transform contributions (identity by default; `Node3d` overrides) --

    /// This object's local transform at `time`.
    fn local_transform_at(&self, _time: f64) -> Matrix4 {
        Matrix4::identity()
    }
    /// This object's local tint at `time`.
    fn color_at(&self, _time: f64) -> Color4 {
        Color4::WHITE
    }
    /// This object's local opacity at `time`.
    fn opacity_at(&self, _time: f64) -> f64 {
        1.0
    }
    /// This object's local Euler rotation at `time` (radians).
    fn rotation_at(&self, _time: f64) -> Vec3 {
        Vec3::ZERO
    }
    /// This object's local painter's-algorithm depth offset at `time`.
    fn z_depth_at(&self, _time: f64) -> f64 {
        0.0
    }
    /// Whether children inherit this object's color.
    fn inherits_color(&self) -> bool {
        true
    }
    /// Whether children inherit this object's opacity.
    fn inherits_opacity(&self) -> bool {
        true
    }
    /// Whether children add this object's Euler rotation.
    fn inherits_rotation(&self) -> bool {
        true
    }
    /// Whether children add this object's `z_depth`.
    fn inherits_z_depth(&self) -> bool {
        true
    }

    /// The child sorting strategy for this object.
    fn sorter_type(&self) -> SorterType {
        SorterType::Default
    }

    /// This object's sort key.
    fn sort_index(&self) -> f64 {
        0.0
    }

    /// Whether this object draws below its parent's sprite.
    fn draws_below_parent(&self) -> bool {
        false
    }

    /// Whether this object was 3D (used by sorter strategies).
    fn was_3d(&self) -> bool {
        false
    }

    /// Whether this object's children inherit its osu! layer.
    fn children_inherit_layer(&self) -> bool {
        false
    }

    /// Whether this object is part of a composition group.
    fn within_composition(&self) -> bool {
        false
    }

    /// Whether this object is a scene root (not itself drawn).
    fn is_scene(&self) -> bool {
        false
    }

    /// Whether this object is a camera (not itself drawn).
    fn is_camera(&self) -> bool {
        false
    }

    /// Whether this object carries 3D content.
    fn has_3d(&self) -> bool {
        false
    }

    /// A 2D subtree drawn in this object's local space, if any (3D is the superset).
    fn scene2d(&self) -> Option<&Node2d> {
        None
    }

    /// Mutable access to the 2D subtree slot, if this object has one.
    fn scene2d_mut(&mut self) -> Option<&mut Option<Box<Node2d>>> {
        None
    }

    /// Appends this object's projected sprite leaves at `time`. The order and
    /// count must match [`Object3d::leaves`]; a culled leaf is pushed with
    /// opacity `0` so the bake's channels stay aligned.
    fn sample(
        &self,
        _time: f64,
        _animation_start: f64,
        _camera: &CameraState,
        _state: &Object3dState,
        _out: &mut Vec<SpriteState>,
    ) {
    }

    /// Appends the identity of each leaf `sample` produces, in the same order.
    fn leaves(&self, _out: &mut Vec<LeafMeta>) {}
}

impl Clone for Box<dyn Object3d> {
    fn clone(&self) -> Self {
        self.clone_box()
    }
}

pub use crate::common::transform::Object3dState;

/// Composes a child's inherited state from its parent's.
pub fn state_of(object: &dyn Object3d, time: f64, parent: &Object3dState) -> Object3dState {
    let local = object.local_transform_at(time);
    let color = object.color_at(time);
    let opacity = object.opacity_at(time);
    let rotation = object.rotation_at(time);
    let z_depth = object.z_depth_at(time);
    Object3dState {
        world_transform: parent.world_transform.mul(&local),
        color: if object.inherits_color() {
            multiply_color(color, parent.color)
        } else {
            color
        },
        opacity: if object.inherits_opacity() {
            opacity * parent.opacity
        } else {
            opacity
        },
        rotation_xyz: if object.inherits_rotation() {
            rotation + parent.rotation_xyz
        } else {
            rotation
        },
        z_depth: if object.inherits_z_depth() {
            z_depth + parent.z_depth
        } else {
            z_depth
        },
        rotation_before: if object.inherits_rotation() {
            object.rotation_at(time - 33.3) + parent.rotation_before
        } else {
            object.rotation_at(time - 33.3)
        },
        time,
        determinant: parent.determinant * determinant3(&local),
    }
}

pub use crate::common::transform::TransformTimeline3d;

/// A transform-carrying node: position/scale/rotation/pivot keyframes plus
/// inherited color/opacity/depth and children (the base of every visual object).
#[derive(Debug, Clone)]
pub struct Node3d {
    /// A label for debugging.
    pub name: String,
    /// The osu! layer this node's sprites are written to; `None` uses the bake's
    /// depth bucket.
    pub layer: Option<OsbLayer>,
    pub position: KeyframedValue<Vec3>,
    pub scale: KeyframedValue<Vec3>,
    /// Euler rotation in radians (X/Y/Z).
    pub rotation: KeyframedValue<Vec3>,
    /// The pivot the node's rotation/scale act about, in local space.
    pub pivot: KeyframedValue<Vec3>,
    /// Painter's-algorithm depth offset, accumulated down the tree.
    pub z_depth: KeyframedValue<f64>,
    /// Independent per-axis rotation channels (override the matching Euler axis).
    pub rotation_x: KeyframedValue<f64>,
    pub rotation_y: KeyframedValue<f64>,
    pub rotation_z: KeyframedValue<f64>,
    /// Optional quaternion rotation channel (`[x, y, z, w]`); when non-empty it
    /// replaces the Euler/per-axis rotation for the local transform.
    pub rotation_quaternion: KeyframedValue<Quaternion>,
    pub color: KeyframedValue<Color4>,
    pub opacity: KeyframedValue<f64>,
    /// Child ordering strategy (`Default` keeps insertion order).
    pub sorter_type: SorterType,
    /// The node's sort key used by index sorters.
    pub sort_index: f64,
    /// Draw this object below its parent sprite.
    pub draw_below_parent: bool,
    /// Whether children inherit this object's osu! layer.
    pub children_inherit_layer: bool,
    /// Whether this object is part of a composition group.
    pub within_composition: bool,
    /// Whether this node is a scene root/camera/metadata flags.
    pub is_scene: bool,
    pub is_camera: bool,
    pub has_3d: bool,
    pub was_3d: bool,
    /// The node's per-field timeline, composed as an extra local transform.
    pub timeline: Option<TransformTimeline3d>,
    /// The node's children (any mix of object types).
    pub children: Vec<Box<dyn Object3d>>,
    pub inherits_color: bool,
    pub inherits_opacity: bool,
    pub inherits_rotation: bool,
    pub inherits_z_depth: bool,
    /// A 2D subtree drawn in this node's local space (2D content in a 3D scene).
    pub scene2d: Option<Box<Node2d>>,
}

impl Default for Node3d {
    fn default() -> Self {
        Node3d {
            name: String::new(),
            layer: None,
            position: KeyframedValue::new(),
            scale: KeyframedValue::new(),
            rotation: KeyframedValue::new(),
            pivot: KeyframedValue::new(),
            z_depth: KeyframedValue::new(),
            rotation_x: KeyframedValue::new(),
            rotation_y: KeyframedValue::new(),
            rotation_z: KeyframedValue::new(),
            rotation_quaternion: KeyframedValue::new(),
            color: KeyframedValue::new(),
            opacity: KeyframedValue::new(),
            sorter_type: SorterType::Default,
            sort_index: 0.0,
            draw_below_parent: false,
            children_inherit_layer: false,
            within_composition: false,
            is_scene: false,
            is_camera: false,
            has_3d: false,
            was_3d: false,
            timeline: None,
            children: Vec::new(),
            inherits_color: true,
            inherits_opacity: true,
            inherits_rotation: true,
            inherits_z_depth: true,
            scene2d: None,
        }
    }
}

impl Node3d {
    /// A named empty node.
    pub fn new(name: impl Into<String>) -> Self {
        Node3d {
            name: name.into(),
            ..Node3d::default()
        }
    }

    /// The pivot at `time`, or the local origin when unset.
    pub fn pivot_at(&self, time: f64) -> Vec3 {
        self.pivot.value_at(time).unwrap_or(Vec3::ZERO)
    }

    /// The node's Euler rotation including independent per-axis channels.
    pub fn euler_rotation_at(&self, time: f64) -> Vec3 {
        let base = self.rotation.value_at(time).unwrap_or(Vec3::ZERO);
        Vec3::new(
            if self.rotation_x.is_empty() {
                base.x
            } else {
                self.rotation_x.value_at(time).unwrap_or(base.x)
            },
            if self.rotation_y.is_empty() {
                base.y
            } else {
                self.rotation_y.value_at(time).unwrap_or(base.y)
            },
            if self.rotation_z.is_empty() {
                base.z
            } else {
                self.rotation_z.value_at(time).unwrap_or(base.z)
            },
        )
    }

    /// The node's rotation quaternion at `time` (from the quaternion channel
    /// when present, otherwise from the Euler/per-axis channels).
    pub fn rotation_quaternion_at(&self, time: f64) -> Quaternion {
        if !self.rotation_quaternion.is_empty() {
            return self
                .rotation_quaternion
                .value_at(time)
                .unwrap_or(Quaternion::IDENTITY);
        }
        let rotation = self.euler_rotation_at(time);
        Quaternion::from_euler_angles(rotation.x, rotation.y, rotation.z)
    }

    /// The node's local transform at `time` (its keyframes composed with its
    /// timeline): `T(pos) * R * S * T(-pivot)`.
    pub fn transform_at(&self, time: f64) -> Matrix4 {
        let scale = self.scale.value_at(time).unwrap_or(Vec3::ONE);
        let position = self.position.value_at(time).unwrap_or(Vec3::ZERO);
        let pivot = self.pivot_at(time);
        let base = Matrix4::translation(position)
            .mul(&self.rotation_quaternion_at(time).to_matrix())
            .mul(&Matrix4::scale(scale))
            .mul(&Matrix4::translation(-pivot));
        match &self.timeline {
            Some(timeline) => base.mul(&timeline.local_at(time)),
            None => base,
        }
    }

    /// The node's local tint at `time` (keyframes multiplied by its timeline).
    pub fn color_with_timeline(&self, time: f64) -> Color4 {
        let color = self.color.value_at(time).unwrap_or(Color4::WHITE);
        match &self.timeline {
            Some(timeline) => multiply_color(color, timeline.color_at(time)),
            None => color,
        }
    }

    /// The node's local opacity at `time` (keyframes times its timeline).
    pub fn opacity_with_timeline(&self, time: f64) -> f64 {
        let opacity = self.opacity.value_at(time).unwrap_or(1.0);
        match &self.timeline {
            Some(timeline) => opacity * timeline.opacity_at(time),
            None => opacity,
        }
    }

    /// The node's local `z_depth` at `time` (keyframes plus its timeline).
    pub fn z_depth_with_timeline(&self, time: f64) -> f64 {
        let z = self.z_depth.value_at(time).unwrap_or(0.0);
        match &self.timeline {
            Some(timeline) => z + timeline.z_depth_at(time),
            None => z,
        }
    }
}

impl Object3d for Node3d {
    fn name(&self) -> &str {
        &self.name
    }

    fn layer(&self) -> Option<OsbLayer> {
        self.layer
    }

    fn children(&self) -> &[Box<dyn Object3d>] {
        &self.children
    }

    fn children_mut(&mut self) -> &mut Vec<Box<dyn Object3d>> {
        &mut self.children
    }

    fn clone_box(&self) -> Box<dyn Object3d> {
        Box::new(self.clone())
    }

    fn local_transform_at(&self, time: f64) -> Matrix4 {
        self.transform_at(time)
    }

    fn color_at(&self, time: f64) -> Color4 {
        self.color_with_timeline(time)
    }

    fn opacity_at(&self, time: f64) -> f64 {
        self.opacity_with_timeline(time)
    }

    fn rotation_at(&self, time: f64) -> Vec3 {
        self.euler_rotation_at(time)
    }

    fn z_depth_at(&self, time: f64) -> f64 {
        self.z_depth_with_timeline(time)
    }

    fn sorter_type(&self) -> SorterType {
        self.sorter_type
    }

    fn sort_index(&self) -> f64 {
        self.sort_index
    }

    fn draws_below_parent(&self) -> bool {
        self.draw_below_parent
    }

    fn was_3d(&self) -> bool {
        self.was_3d
    }

    fn children_inherit_layer(&self) -> bool {
        self.children_inherit_layer
    }

    fn within_composition(&self) -> bool {
        self.within_composition
    }

    fn is_scene(&self) -> bool {
        self.is_scene
    }

    fn is_camera(&self) -> bool {
        self.is_camera
    }

    fn has_3d(&self) -> bool {
        self.has_3d
    }

    fn inherits_color(&self) -> bool {
        self.inherits_color
    }

    fn inherits_opacity(&self) -> bool {
        self.inherits_opacity
    }

    fn inherits_rotation(&self) -> bool {
        self.inherits_rotation
    }

    fn inherits_z_depth(&self) -> bool {
        self.inherits_z_depth
    }

    fn scene2d(&self) -> Option<&Node2d> {
        self.scene2d.as_deref()
    }

    fn scene2d_mut(&mut self) -> Option<&mut Option<Box<Node2d>>> {
        Some(&mut self.scene2d)
    }
}

/// A sprite: a [`Node3d`] with a texture path, origin and screen-space scale/
/// rotation.
#[derive(Debug, Clone)]
pub struct Sprite3d {
    pub node: Node3d,
    pub sprite_path: String,
    pub origin: OsbOrigin,
    pub additive: bool,
    pub rotation_mode: RotationMode,
    pub sprite_scale: KeyframedValue<Vec2>,
    /// Additional screen-space rotation in radians.
    pub sprite_rotation: KeyframedValue<f64>,
    pub use_distance_fade: bool,
    /// Frame sprite paths for an animation plane (empty = a still sprite).
    pub frames: Vec<String>,
    /// Frame delay in ms; required (> 0) for `frames` to animate.
    pub frame_delay: f64,
}

impl Sprite3d {
    pub fn new(sprite_path: impl Into<String>, origin: OsbOrigin) -> Self {
        Sprite3d {
            node: Node3d::default(),
            sprite_path: sprite_path.into(),
            origin,
            additive: false,
            rotation_mode: RotationMode::UnitX,
            sprite_scale: KeyframedValue::new(),
            sprite_rotation: KeyframedValue::new(),
            use_distance_fade: true,
            frames: Vec::new(),
            frame_delay: 0.0,
        }
    }

    /// Whether this sprite plays a frame sequence.
    pub fn is_animated(&self) -> bool {
        self.frames.len() > 1 && self.frame_delay > 0.0
    }

    /// The active frame index at `time`, anchored on `start`.
    pub fn frame_index_at(&self, time: f64, start: f64) -> usize {
        if !self.is_animated() {
            return 0;
        }
        let elapsed = (time - start).max(0.0);
        ((elapsed / self.frame_delay).floor() as usize) % self.frames.len()
    }

    fn leaf_meta(&self, sprite_path: &str) -> LeafMeta {
        LeafMeta {
            sprite_path: sprite_path.to_string(),
            origin: self.origin,
            osb_layer: self.node.layer,
            additive: self.additive,
            flip_h: false,
        }
    }

    /// Projects the sprite (and its animation frames) at `time`.
    fn sprite_state(
        &self,
        time: f64,
        camera: &CameraState,
        object_state: &Object3dState,
    ) -> SpriteState {
        let wvp = camera.view_projection.mul(&object_state.world_transform);
        let screen = camera.to_screen(&wvp, Vec3::ZERO);

        let base_angle = match self.rotation_mode {
            RotationMode::Fixed => 0.0,
            RotationMode::UnitX => {
                let unit = camera.to_screen(&wvp, Vec3::new(1.0, 0.0, 0.0));
                (unit.y - screen.y).atan2(unit.x - screen.x)
            }
            RotationMode::UnitY => {
                let unit = camera.to_screen(&wvp, Vec3::new(0.0, 1.0, 0.0));
                (unit.y - screen.y).atan2(unit.x - screen.x) - std::f64::consts::FRAC_PI_2
            }
        };
        let rotation = base_angle + self.sprite_rotation.value_at(time).unwrap_or(0.0);

        let world_scale = extract_scale(&object_state.world_transform);
        let sprite_scale = self.sprite_scale.value_at(time).unwrap_or(Vec2::ONE);
        let perspective = if screen.w.abs() < f64::EPSILON {
            0.0
        } else {
            camera.focus_distance / screen.w
        };
        let scale = Vec2::new(
            sprite_scale.x * world_scale.x * perspective * camera.resolution_scale,
            sprite_scale.y * world_scale.y * perspective * camera.resolution_scale,
        );

        let mut opacity = if screen.w < 0.0 {
            0.0
        } else {
            object_state.opacity
        };
        if self.use_distance_fade {
            opacity *= camera.opacity_at(screen.w);
        }
        let dof = if screen.w < 0.0 {
            crate::storyboarding3d::camera::DofSample {
                opacity: 1.0,
                blur_px: 0.0,
            }
        } else {
            camera.dof_at(screen.w)
        };
        opacity *= dof.opacity;

        SpriteState {
            position: Vec2::new(screen.x, screen.y),
            scale,
            rotation,
            color: object_state.color,
            opacity,
            additive: self.additive,
            depth: screen.z,
            z_depth: object_state.z_depth,
            blur: dof.blur_px,
        }
    }
}

impl Object3d for Sprite3d {
    fn name(&self) -> &str {
        &self.node.name
    }

    fn layer(&self) -> Option<OsbLayer> {
        self.node.layer
    }

    fn children(&self) -> &[Box<dyn Object3d>] {
        &self.node.children
    }

    fn children_mut(&mut self) -> &mut Vec<Box<dyn Object3d>> {
        &mut self.node.children
    }

    fn clone_box(&self) -> Box<dyn Object3d> {
        Box::new(self.clone())
    }

    fn local_transform_at(&self, time: f64) -> Matrix4 {
        self.node.transform_at(time)
    }

    fn color_at(&self, time: f64) -> Color4 {
        self.node.color_with_timeline(time)
    }

    fn opacity_at(&self, time: f64) -> f64 {
        self.node.opacity_with_timeline(time)
    }

    fn rotation_at(&self, time: f64) -> Vec3 {
        self.node.euler_rotation_at(time)
    }

    fn z_depth_at(&self, time: f64) -> f64 {
        self.node.z_depth_with_timeline(time)
    }

    fn sorter_type(&self) -> SorterType {
        self.node.sorter_type
    }

    fn sort_index(&self) -> f64 {
        self.node.sort_index
    }

    fn draws_below_parent(&self) -> bool {
        self.node.draw_below_parent
    }

    fn was_3d(&self) -> bool {
        self.node.was_3d
    }

    fn children_inherit_layer(&self) -> bool {
        self.node.children_inherit_layer
    }

    fn within_composition(&self) -> bool {
        self.node.within_composition
    }

    fn is_scene(&self) -> bool {
        self.node.is_scene
    }

    fn is_camera(&self) -> bool {
        self.node.is_camera
    }

    fn has_3d(&self) -> bool {
        self.node.has_3d
    }

    fn inherits_color(&self) -> bool {
        self.node.inherits_color
    }

    fn inherits_opacity(&self) -> bool {
        self.node.inherits_opacity
    }

    fn inherits_rotation(&self) -> bool {
        self.node.inherits_rotation
    }

    fn inherits_z_depth(&self) -> bool {
        self.node.inherits_z_depth
    }

    fn scene2d(&self) -> Option<&Node2d> {
        self.node.scene2d.as_deref()
    }

    fn scene2d_mut(&mut self) -> Option<&mut Option<Box<Node2d>>> {
        Some(&mut self.node.scene2d)
    }

    fn leaves(&self, out: &mut Vec<LeafMeta>) {
        if self.is_animated() {
            for frame in &self.frames {
                out.push(self.leaf_meta(frame));
            }
        } else {
            out.push(self.leaf_meta(&self.sprite_path));
        }
    }

    fn sample(
        &self,
        time: f64,
        animation_start: f64,
        camera: &CameraState,
        state: &Object3dState,
        out: &mut Vec<SpriteState>,
    ) {
        let base = self.sprite_state(time, camera, state);
        if self.is_animated() {
            let current = self.frame_index_at(time, animation_start);
            for index in 0..self.frames.len() {
                let mut frame_state = base;
                if index != current {
                    frame_state.opacity = 0.0;
                }
                out.push(frame_state);
            }
        } else {
            out.push(base);
        }
    }
}

/// A line/capsule object: a [`Node3d`] plus animated start/end/thickness.
#[derive(Debug, Clone)]
pub struct Line3d {
    pub node: Node3d,
    pub sprite_path: String,
    pub origin: OsbOrigin,
    pub start: KeyframedValue<Vec3>,
    pub end: KeyframedValue<Vec3>,
    pub thickness: KeyframedValue<f64>,
    pub use_distance_fade: bool,
    /// The texture size the line's length/thickness scale against.
    pub bitmap_size: Vec2,
}

impl Line3d {
    pub fn new(sprite_path: impl Into<String>, origin: OsbOrigin) -> Self {
        Line3d {
            node: Node3d::default(),
            sprite_path: sprite_path.into(),
            origin,
            start: KeyframedValue::new(),
            end: KeyframedValue::new(),
            thickness: KeyframedValue::new(),
            use_distance_fade: true,
            bitmap_size: Vec2::new(1.0, 1.0),
        }
    }
}

impl Object3d for Line3d {
    fn name(&self) -> &str {
        &self.node.name
    }
    fn layer(&self) -> Option<OsbLayer> {
        self.node.layer
    }
    fn children(&self) -> &[Box<dyn Object3d>] {
        &self.node.children
    }
    fn children_mut(&mut self) -> &mut Vec<Box<dyn Object3d>> {
        &mut self.node.children
    }
    fn clone_box(&self) -> Box<dyn Object3d> {
        Box::new(self.clone())
    }
    fn local_transform_at(&self, time: f64) -> Matrix4 {
        self.node.transform_at(time)
    }
    fn color_at(&self, time: f64) -> Color4 {
        self.node.color_with_timeline(time)
    }
    fn opacity_at(&self, time: f64) -> f64 {
        self.node.opacity_with_timeline(time)
    }
    fn rotation_at(&self, time: f64) -> Vec3 {
        self.node.euler_rotation_at(time)
    }
    fn z_depth_at(&self, time: f64) -> f64 {
        self.node.z_depth_with_timeline(time)
    }
    fn sorter_type(&self) -> SorterType {
        self.node.sorter_type
    }

    fn sort_index(&self) -> f64 {
        self.node.sort_index
    }

    fn draws_below_parent(&self) -> bool {
        self.node.draw_below_parent
    }

    fn was_3d(&self) -> bool {
        self.node.was_3d
    }

    fn children_inherit_layer(&self) -> bool {
        self.node.children_inherit_layer
    }

    fn within_composition(&self) -> bool {
        self.node.within_composition
    }

    fn is_scene(&self) -> bool {
        self.node.is_scene
    }

    fn is_camera(&self) -> bool {
        self.node.is_camera
    }

    fn has_3d(&self) -> bool {
        self.node.has_3d
    }

    fn inherits_color(&self) -> bool {
        self.node.inherits_color
    }
    fn inherits_opacity(&self) -> bool {
        self.node.inherits_opacity
    }
    fn inherits_rotation(&self) -> bool {
        self.node.inherits_rotation
    }
    fn inherits_z_depth(&self) -> bool {
        self.node.inherits_z_depth
    }
    fn scene2d(&self) -> Option<&Node2d> {
        self.node.scene2d.as_deref()
    }

    fn scene2d_mut(&mut self) -> Option<&mut Option<Box<Node2d>>> {
        Some(&mut self.node.scene2d)
    }

    fn leaves(&self, out: &mut Vec<LeafMeta>) {
        out.push(LeafMeta {
            sprite_path: self.sprite_path.clone(),
            origin: OsbOrigin::from_index(ORIGIN_CENTRE_LEFT as usize),
            osb_layer: self.node.layer,
            additive: false,
            flip_h: false,
        });
    }

    fn sample(
        &self,
        time: f64,
        _animation_start: f64,
        camera: &CameraState,
        state: &Object3dState,
        out: &mut Vec<SpriteState>,
    ) {
        let wvp = camera.view_projection.mul(&state.world_transform);
        let mut opacity = state.opacity;
        if self.use_distance_fade {
            let origin = wvp.transform_vec4(crate::math::Vec4::new(0.0, 0.0, 0.0, 1.0));
            opacity *= camera.opacity_at(origin.w);
        }
        let segment = LineSegment {
            start: self.start.value_at(time).unwrap_or(Vec3::ZERO),
            end: self.end.value_at(time).unwrap_or(Vec3::ZERO),
            thickness: self.thickness.value_at(time).unwrap_or(1.0),
        };
        match segment.project(camera, &wvp, self.bitmap_size.x, opacity) {
            Some(sprite) => out.push(mesh_sprite_state(sprite, state, false)),
            None => out.push(culled_state(state)),
        }
    }
}

/// An extended line/capsule object with separate start/end thickness and optional
/// edge and cap sprites (the `Line3dEx` equivalent).
#[derive(Debug, Clone)]
pub struct Line3dEx {
    pub node: Node3d,
    pub body_path: String,
    pub edge_path: Option<String>,
    pub cap_path: Option<String>,
    pub oriented_caps: bool,
    pub edge_overlap: f64,
    pub cap_overlap: f64,
    pub enable_start_cap: bool,
    pub enable_end_cap: bool,
    pub start: KeyframedValue<Vec3>,
    pub end: KeyframedValue<Vec3>,
    pub thickness: KeyframedValue<f64>,
    pub start_thickness: KeyframedValue<f64>,
    pub end_thickness: KeyframedValue<f64>,
    pub use_distance_fade: bool,
    /// The texture size the line's length/thickness scale against.
    pub bitmap_size: Vec2,
}

impl Line3dEx {
    pub fn new(body_path: impl Into<String>) -> Self {
        Line3dEx {
            node: Node3d::default(),
            body_path: body_path.into(),
            edge_path: None,
            cap_path: None,
            oriented_caps: false,
            edge_overlap: 0.5,
            cap_overlap: 0.2,
            enable_start_cap: true,
            enable_end_cap: true,
            start: KeyframedValue::new(),
            end: KeyframedValue::new(),
            thickness: KeyframedValue::new(),
            start_thickness: KeyframedValue::new(),
            end_thickness: KeyframedValue::new(),
            use_distance_fade: true,
            bitmap_size: Vec2::new(1.0, 1.0),
        }
    }

    fn has_edges(&self) -> bool {
        self.edge_path.is_some()
    }

    fn cap_count(&self) -> usize {
        if self.cap_path.is_none() {
            return 0;
        }
        usize::from(self.enable_start_cap) + usize::from(self.enable_end_cap)
    }

    fn leaf_count(&self) -> usize {
        1 + if self.has_edges() { 2 } else { 0 } + self.cap_count()
    }
}

impl Object3d for Line3dEx {
    fn name(&self) -> &str {
        &self.node.name
    }
    fn layer(&self) -> Option<OsbLayer> {
        self.node.layer
    }
    fn children(&self) -> &[Box<dyn Object3d>] {
        &self.node.children
    }
    fn children_mut(&mut self) -> &mut Vec<Box<dyn Object3d>> {
        &mut self.node.children
    }
    fn clone_box(&self) -> Box<dyn Object3d> {
        Box::new(self.clone())
    }
    fn local_transform_at(&self, time: f64) -> Matrix4 {
        self.node.transform_at(time)
    }
    fn color_at(&self, time: f64) -> Color4 {
        self.node.color_with_timeline(time)
    }
    fn opacity_at(&self, time: f64) -> f64 {
        self.node.opacity_with_timeline(time)
    }
    fn rotation_at(&self, time: f64) -> Vec3 {
        self.node.euler_rotation_at(time)
    }
    fn z_depth_at(&self, time: f64) -> f64 {
        self.node.z_depth_with_timeline(time)
    }
    fn inherits_color(&self) -> bool {
        self.node.inherits_color
    }
    fn inherits_opacity(&self) -> bool {
        self.node.inherits_opacity
    }
    fn inherits_rotation(&self) -> bool {
        self.node.inherits_rotation
    }
    fn inherits_z_depth(&self) -> bool {
        self.node.inherits_z_depth
    }
    fn sorter_type(&self) -> SorterType {
        self.node.sorter_type
    }
    fn sort_index(&self) -> f64 {
        self.node.sort_index
    }
    fn draws_below_parent(&self) -> bool {
        self.node.draw_below_parent
    }
    fn was_3d(&self) -> bool {
        self.node.was_3d
    }
    fn children_inherit_layer(&self) -> bool {
        self.node.children_inherit_layer
    }
    fn within_composition(&self) -> bool {
        self.node.within_composition
    }
    fn is_scene(&self) -> bool {
        self.node.is_scene
    }
    fn is_camera(&self) -> bool {
        self.node.is_camera
    }
    fn has_3d(&self) -> bool {
        self.node.has_3d
    }
    fn scene2d(&self) -> Option<&Node2d> {
        self.node.scene2d.as_deref()
    }
    fn scene2d_mut(&mut self) -> Option<&mut Option<Box<Node2d>>> {
        Some(&mut self.node.scene2d)
    }
    fn leaves(&self, out: &mut Vec<LeafMeta>) {
        let meta = |path: String, flip_h: bool| LeafMeta {
            sprite_path: path,
            origin: OsbOrigin::Centre,
            osb_layer: self.node.layer,
            additive: false,
            flip_h,
        };
        out.push(meta(self.body_path.clone(), false));
        if let Some(edge) = &self.edge_path {
            out.push(meta(edge.clone(), false));
            out.push(meta(edge.clone(), true));
        }
        if let Some(cap) = &self.cap_path {
            if self.enable_start_cap {
                out.push(meta(cap.clone(), false));
            }
            if self.enable_end_cap {
                out.push(meta(cap.clone(), true));
            }
        }
    }
    fn sample(
        &self,
        time: f64,
        _animation_start: f64,
        camera: &CameraState,
        state: &Object3dState,
        out: &mut Vec<SpriteState>,
    ) {
        let wvp = camera.view_projection.mul(&state.world_transform);
        let start = self.start.value_at(time).unwrap_or(Vec3::ZERO);
        let end = self.end.value_at(time).unwrap_or(Vec3::ZERO);
        let sa = camera.to_screen(&wvp, start);
        let sb = camera.to_screen(&wvp, end);
        let delta = Vec2::new(sb.x - sa.x, sb.y - sa.y);
        let length = delta.length();
        let bw = self.bitmap_size.x.max(1.0);
        let bh = self.bitmap_size.y.max(1.0);
        let base = self.thickness.value_at(time).unwrap_or(1.0);
        let start_h = base * self.start_thickness.value_at(time).unwrap_or(1.0);
        let end_h = base * self.end_thickness.value_at(time).unwrap_or(1.0);
        let total_h = start_h.max(end_h);
        let body_h = start_h.min(end_h);
        let edge_h = (total_h - body_h) * 0.5;
        let flip = start_h < end_h;
        let angle = delta.y.atan2(delta.x);
        let mid = Vec2::new((sa.x + sb.x) * 0.5, (sa.y + sb.y) * 0.5);
        let mut opacity = if sa.w < 0.0 && sb.w < 0.0 {
            0.0
        } else {
            state.opacity
        };
        if self.use_distance_fade {
            opacity *= camera.opacity_at(sa.w).max(camera.opacity_at(sb.w));
        }
        let culled = length <= f64::EPSILON || sa.w < 0.0 || sb.w < 0.0;
        let make = |position: Vec2, scale: Vec2, rotation: f64, opacity: f64| SpriteState {
            position,
            scale,
            rotation,
            color: state.color,
            opacity,
            additive: false,
            depth: sa.z,
            z_depth: state.z_depth,
            blur: 0.0,
        };
        if culled {
            for _ in 0..self.leaf_count() {
                out.push(culled_state(state));
            }
            return;
        }
        // Body.
        out.push(make(
            mid,
            Vec2::new(length / bw, body_h / bh),
            angle,
            opacity,
        ));
        // Edges (top and bottom wedges filling the taper).
        if self.has_edges() {
            let perp = Vec2::new(
                (angle - std::f64::consts::FRAC_PI_2).cos(),
                (angle - std::f64::consts::FRAC_PI_2).sin(),
            );
            let offset = body_h * 0.5 + edge_h * 0.5;
            let edge_opacity = if edge_h < self.edge_overlap {
                0.0
            } else {
                opacity
            };
            let scale = Vec2::new(length / bw, edge_h / bh);
            out.push(make(
                Vec2::new(mid.x + perp.x * offset, mid.y + perp.y * offset),
                scale,
                angle,
                edge_opacity,
            ));
            out.push(make(
                Vec2::new(mid.x - perp.x * offset, mid.y - perp.y * offset),
                scale,
                angle,
                edge_opacity,
            ));
        }
        // Caps.
        if self.cap_path.is_some() {
            let dir = Vec2::new(angle.cos(), angle.sin());
            let cap_rotation = if self.oriented_caps { angle } else { 0.0 };
            if self.enable_start_cap {
                let offset = if self.oriented_caps {
                    Vec2::new(dir.x * self.cap_overlap, dir.y * self.cap_overlap)
                } else {
                    Vec2::ZERO
                };
                let scale_h = if self.oriented_caps {
                    start_h * 0.5
                } else {
                    start_h
                };
                out.push(make(
                    Vec2::new(sa.x + offset.x, sa.y + offset.y),
                    Vec2::new(start_h / bw, scale_h / bh),
                    if self.oriented_caps {
                        cap_rotation + std::f64::consts::PI
                    } else {
                        cap_rotation
                    },
                    if start_h > 0.5 { opacity } else { 0.0 },
                ));
            }
            if self.enable_end_cap {
                let offset = if self.oriented_caps {
                    Vec2::new(dir.x * self.cap_overlap, dir.y * self.cap_overlap)
                } else {
                    Vec2::ZERO
                };
                let scale_h = if self.oriented_caps {
                    end_h * 0.5
                } else {
                    end_h
                };
                out.push(make(
                    Vec2::new(sb.x - offset.x, sb.y - offset.y),
                    Vec2::new(end_h / bw, scale_h / bh),
                    cap_rotation,
                    if end_h > 0.5 { opacity } else { 0.0 },
                ));
            }
        }
        let _ = flip;
    }
}

/// A filled triangle object: a [`Node3d`] plus three animated points.
#[derive(Debug, Clone)]
pub struct Triangle3d {
    pub node: Node3d,
    pub sprite_path: String,
    pub origin: OsbOrigin,
    pub points: [KeyframedValue<Vec3>; 3],
    /// The texture size the triangle scales against.
    pub bitmap_size: Vec2,
}

impl Triangle3d {
    pub fn new(sprite_path: impl Into<String>, origin: OsbOrigin) -> Self {
        Triangle3d {
            node: Node3d::default(),
            sprite_path: sprite_path.into(),
            origin,
            points: [
                KeyframedValue::new(),
                KeyframedValue::new(),
                KeyframedValue::new(),
            ],
            bitmap_size: Vec2::new(1.0, 1.0),
        }
    }
}

impl Object3d for Triangle3d {
    fn name(&self) -> &str {
        &self.node.name
    }
    fn layer(&self) -> Option<OsbLayer> {
        self.node.layer
    }
    fn children(&self) -> &[Box<dyn Object3d>] {
        &self.node.children
    }
    fn children_mut(&mut self) -> &mut Vec<Box<dyn Object3d>> {
        &mut self.node.children
    }
    fn clone_box(&self) -> Box<dyn Object3d> {
        Box::new(self.clone())
    }
    fn local_transform_at(&self, time: f64) -> Matrix4 {
        self.node.transform_at(time)
    }
    fn color_at(&self, time: f64) -> Color4 {
        self.node.color_with_timeline(time)
    }
    fn opacity_at(&self, time: f64) -> f64 {
        self.node.opacity_with_timeline(time)
    }
    fn rotation_at(&self, time: f64) -> Vec3 {
        self.node.euler_rotation_at(time)
    }
    fn z_depth_at(&self, time: f64) -> f64 {
        self.node.z_depth_with_timeline(time)
    }
    fn sorter_type(&self) -> SorterType {
        self.node.sorter_type
    }

    fn sort_index(&self) -> f64 {
        self.node.sort_index
    }

    fn draws_below_parent(&self) -> bool {
        self.node.draw_below_parent
    }

    fn was_3d(&self) -> bool {
        self.node.was_3d
    }

    fn children_inherit_layer(&self) -> bool {
        self.node.children_inherit_layer
    }

    fn within_composition(&self) -> bool {
        self.node.within_composition
    }

    fn is_scene(&self) -> bool {
        self.node.is_scene
    }

    fn is_camera(&self) -> bool {
        self.node.is_camera
    }

    fn has_3d(&self) -> bool {
        self.node.has_3d
    }

    fn inherits_color(&self) -> bool {
        self.node.inherits_color
    }
    fn inherits_opacity(&self) -> bool {
        self.node.inherits_opacity
    }
    fn inherits_rotation(&self) -> bool {
        self.node.inherits_rotation
    }
    fn inherits_z_depth(&self) -> bool {
        self.node.inherits_z_depth
    }
    fn scene2d(&self) -> Option<&Node2d> {
        self.node.scene2d.as_deref()
    }

    fn scene2d_mut(&mut self) -> Option<&mut Option<Box<Node2d>>> {
        Some(&mut self.node.scene2d)
    }

    fn leaves(&self, out: &mut Vec<LeafMeta>) {
        for flip_h in [false, true] {
            out.push(LeafMeta {
                sprite_path: self.sprite_path.clone(),
                origin: OsbOrigin::from_index(ORIGIN_TOP_LEFT as usize),
                osb_layer: self.node.layer,
                additive: false,
                flip_h,
            });
        }
    }

    fn sample(
        &self,
        time: f64,
        _animation_start: f64,
        camera: &CameraState,
        state: &Object3dState,
        out: &mut Vec<SpriteState>,
    ) {
        let wvp = camera.view_projection.mul(&state.world_transform);
        let triangle = Triangle {
            points: [
                self.points[0].value_at(time).unwrap_or(Vec3::ZERO),
                self.points[1].value_at(time).unwrap_or(Vec3::ZERO),
                self.points[2].value_at(time).unwrap_or(Vec3::ZERO),
            ],
        };
        match triangle.project(
            camera,
            &wvp,
            self.bitmap_size,
            state.opacity,
            state.determinant < 0.0,
        ) {
            Some(pair) => {
                for sprite in pair {
                    out.push(mesh_sprite_state(sprite, state, false));
                }
            }
            None => {
                out.push(culled_state(state));
                out.push(culled_state(state));
            }
        }
    }
}

/// An indexed mesh object: a [`Node3d`] plus faces, vertices and materials.
#[derive(Debug, Clone)]
pub struct Mesh3d {
    pub node: Node3d,
    pub vertices: Vec<Vec3>,
    pub faces: Vec<Face>,
    pub bitmap_size: Vec2,
    /// Material name -> sprite path, used to resolve each face's `material`.
    pub materials: BTreeMap<String, String>,
}

impl Mesh3d {
    pub fn new() -> Self {
        Mesh3d {
            node: Node3d::default(),
            vertices: Vec::new(),
            faces: Vec::new(),
            bitmap_size: Vec2::new(1.0, 1.0),
            materials: BTreeMap::new(),
        }
    }
}

impl Default for Mesh3d {
    fn default() -> Self {
        Mesh3d::new()
    }
}

impl Object3d for Mesh3d {
    fn name(&self) -> &str {
        &self.node.name
    }
    fn layer(&self) -> Option<OsbLayer> {
        self.node.layer
    }
    fn children(&self) -> &[Box<dyn Object3d>] {
        &self.node.children
    }
    fn children_mut(&mut self) -> &mut Vec<Box<dyn Object3d>> {
        &mut self.node.children
    }
    fn clone_box(&self) -> Box<dyn Object3d> {
        Box::new(self.clone())
    }
    fn local_transform_at(&self, time: f64) -> Matrix4 {
        self.node.transform_at(time)
    }
    fn color_at(&self, time: f64) -> Color4 {
        self.node.color_with_timeline(time)
    }
    fn opacity_at(&self, time: f64) -> f64 {
        self.node.opacity_with_timeline(time)
    }
    fn rotation_at(&self, time: f64) -> Vec3 {
        self.node.euler_rotation_at(time)
    }
    fn z_depth_at(&self, time: f64) -> f64 {
        self.node.z_depth_with_timeline(time)
    }
    fn sorter_type(&self) -> SorterType {
        self.node.sorter_type
    }

    fn sort_index(&self) -> f64 {
        self.node.sort_index
    }

    fn draws_below_parent(&self) -> bool {
        self.node.draw_below_parent
    }

    fn was_3d(&self) -> bool {
        self.node.was_3d
    }

    fn children_inherit_layer(&self) -> bool {
        self.node.children_inherit_layer
    }

    fn within_composition(&self) -> bool {
        self.node.within_composition
    }

    fn is_scene(&self) -> bool {
        self.node.is_scene
    }

    fn is_camera(&self) -> bool {
        self.node.is_camera
    }

    fn has_3d(&self) -> bool {
        self.node.has_3d
    }

    fn inherits_color(&self) -> bool {
        self.node.inherits_color
    }
    fn inherits_opacity(&self) -> bool {
        self.node.inherits_opacity
    }
    fn inherits_rotation(&self) -> bool {
        self.node.inherits_rotation
    }
    fn inherits_z_depth(&self) -> bool {
        self.node.inherits_z_depth
    }
    fn scene2d(&self) -> Option<&Node2d> {
        self.node.scene2d.as_deref()
    }

    fn scene2d_mut(&mut self) -> Option<&mut Option<Box<Node2d>>> {
        Some(&mut self.node.scene2d)
    }

    fn leaves(&self, out: &mut Vec<LeafMeta>) {
        for face in &self.faces {
            let path = face
                .material
                .as_ref()
                .and_then(|name| self.materials.get(name))
                .cloned()
                .unwrap_or_default();
            let count = match self.face_point_count(face) {
                3 => 2,
                4.. => 1,
                _ => 0,
            };
            for index in 0..count {
                out.push(LeafMeta {
                    sprite_path: path.clone(),
                    origin: OsbOrigin::from_index(ORIGIN_TOP_LEFT as usize),
                    osb_layer: self.node.layer,
                    additive: false,
                    flip_h: index == 1,
                });
            }
        }
    }

    fn sample(
        &self,
        _time: f64,
        _animation_start: f64,
        camera: &CameraState,
        state: &Object3dState,
        out: &mut Vec<SpriteState>,
    ) {
        let wvp = camera.view_projection.mul(&state.world_transform);
        let mirrored = state.determinant < 0.0;
        for face in &self.faces {
            let points: Vec<Vec3> = face
                .indices
                .iter()
                .filter_map(|index| self.vertices.get(*index as usize).copied())
                .collect();
            if points.len() == 3 {
                let triangle = Triangle {
                    points: [points[0], points[1], points[2]],
                };
                match triangle.project(camera, &wvp, self.bitmap_size, state.opacity, mirrored) {
                    Some(pair) => {
                        for sprite in pair {
                            out.push(mesh_sprite_state(sprite, state, false));
                        }
                    }
                    None => {
                        out.push(culled_state(state));
                        out.push(culled_state(state));
                    }
                }
            } else if points.len() >= 4 {
                let quad = Quad {
                    corners: [points[0], points[1], points[2], points[3]],
                };
                match quad.project(camera, &wvp, self.bitmap_size, state.opacity) {
                    Some(sprite) => out.push(mesh_sprite_state(sprite, state, false)),
                    None => out.push(culled_state(state)),
                }
            }
        }
    }
}

impl Mesh3d {
    /// The number of valid vertices a face resolves to; `leaves` and `sample`
    /// use the same count so culled/degenerate faces stay aligned.
    fn face_point_count(&self, face: &Face) -> usize {
        face.indices
            .iter()
            .filter(|index| (**index as usize) < self.vertices.len())
            .count()
    }
}

/// A zero-opacity state for a culled leaf (keeps the bake's channels aligned).
fn culled_state(state: &Object3dState) -> SpriteState {
    SpriteState {
        position: Vec2::ZERO,
        scale: Vec2::ZERO,
        rotation: 0.0,
        color: state.color,
        opacity: 0.0,
        additive: false,
        depth: 0.0,
        z_depth: state.z_depth,
        blur: 0.0,
    }
}

/// Converts a projected [`super::mesh::MeshSprite`] to a [`SpriteState`].
fn mesh_sprite_state(
    sprite: super::mesh::MeshSprite,
    state: &Object3dState,
    additive: bool,
) -> SpriteState {
    SpriteState {
        position: sprite.position,
        scale: sprite.scale,
        rotation: sprite.rotation,
        color: state.color,
        opacity: sprite.opacity,
        additive,
        depth: sprite.depth,
        z_depth: state.z_depth,
        blur: 0.0,
    }
}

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
mod tests {
    use super::*;
    use crate::math::Vec4;

    fn point_at(node: &Node3d, point: Vec3) -> Vec3 {
        let v = node
            .transform_at(0.0)
            .transform_vec4(Vec4::new(point.x, point.y, point.z, 1.0));
        Vec3::new(v.x, v.y, v.z)
    }

    #[test]
    fn bulk_add_children_appends_in_order() {
        let mut root = Node3d::default();
        root.add_children(vec![
            Box::new(Node3d {
                name: "first".to_string(),
                ..Node3d::default()
            }) as Box<dyn Object3d>,
            Box::new(Sprite3d::new("sb/dot.png", OsbOrigin::Centre)) as Box<dyn Object3d>,
        ]);
        assert_eq!(root.children.len(), 2);
        assert_eq!(root.children[0].name(), "first");
        let mut leaves = Vec::new();
        root.children[1].leaves(&mut leaves);
        assert_eq!(leaves.len(), 1);
        assert_eq!(leaves[0].sprite_path, "sb/dot.png");
    }

    #[test]
    fn pivot_scales_about_a_local_point() {
        let mut node = Node3d::default();
        node.scale.add(0.0, Vec3::new(2.0, 2.0, 2.0));
        // Without a pivot, the local origin maps to the node position (origin).
        assert!(point_at(&node, Vec3::ZERO).length() < 1e-9);
        node.pivot.add(0.0, Vec3::new(1.0, 0.0, 0.0));
        // The pivot point itself is invariant under rotation/scale.
        assert!(point_at(&node, Vec3::new(1.0, 0.0, 0.0)).length() < 1e-9);
        // The origin now maps to -(pivot * scale).
        assert!((point_at(&node, Vec3::ZERO).x + 2.0).abs() < 1e-9);
    }

    #[test]
    fn timeline_composes_an_extra_local_transform() {
        let mut node = Node3d::default();
        let mut timeline = TransformTimeline3d::new();
        let mut position = KeyframedValue::new();
        position.add(0.0, Vec3::new(2.0, 0.0, 0.0));
        timeline.position.add(
            crate::animations::keyframes::Channel::Vector3(position),
            0.0,
        );
        let mut opacity = KeyframedValue::new();
        opacity.add(0.0, 0.5);
        timeline
            .opacity
            .add(crate::animations::keyframes::Channel::Scalar(opacity), 0.0);
        node.timeline = Some(timeline);

        let state = state_of(&node, 0.0, &Object3dState::initial());
        let origin = state
            .world_transform
            .transform_vec4(Vec4::new(0.0, 0.0, 0.0, 1.0));
        assert!((origin.x - 2.0).abs() < 1e-9, "origin = {origin:?}");
        assert!((state.opacity - 0.5).abs() < 1e-9);
    }

    #[test]
    fn per_axis_and_quaternion_rotation_override_euler() {
        let mut node = Node3d::default();
        node.rotation.add(0.0, Vec3::new(1.0, 2.0, 3.0));
        node.rotation_x.add(0.0, 0.5);
        node.rotation_y.add(0.0, 0.0);
        node.rotation_z.add(0.0, 0.0);
        let rotation = node.euler_rotation_at(0.0);
        assert!((rotation.x - 0.5).abs() < 1e-9);
        assert!((rotation.y).abs() < 1e-9);
        assert!((rotation.z).abs() < 1e-9);

        node.rotation_quaternion.add(
            0.0,
            Quaternion::from_euler_angles(0.0, 0.0, std::f64::consts::FRAC_PI_2),
        );
        let point = point_at(&node, Vec3::new(1.0, 0.0, 0.0));
        assert!(point.x.abs() < 1e-9, "point = {point:?}");
        assert!((point.y - 1.0).abs() < 1e-9, "point = {point:?}");
    }

    #[test]
    fn object_state_tracks_previous_rotation_time_and_flip() {
        let mut node = Node3d::default();
        node.rotation_x.add(0.0, 0.0);
        node.rotation_x.add(1000.0, 1.0);
        let state = state_of(&node, 500.0, &Object3dState::initial());
        assert_eq!(state.time, 500.0);
        assert!((state.rotation_xyz.x - 0.5).abs() < 1e-9);
        assert!((state.rotation_before.x - (500.0 - 33.3) / 1000.0).abs() < 1e-6);

        let mut flipped = state;
        flipped.rotation_flip(true);
        assert!((flipped.rotation_xyz.x + 0.5).abs() < 1e-9);
        flipped.rotation_flip(false);
        assert!((flipped.rotation_xyz.x + 0.5).abs() < 1e-9);
    }
}
