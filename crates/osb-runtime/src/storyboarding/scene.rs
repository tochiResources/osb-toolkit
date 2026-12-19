//! The 2D scene graph: a trait-based object hierarchy mirroring the 3D engine.
//!
//! `Object2d` is the base trait every 2D scene object implements: children, a
//! transform contribution (position/scale/rotation/opacity/color/anchor), and an
//! optional sprite leaf. `Node2d` is the transform-carrying node; `Sprite2d`
//! derives from it, adding the texture. The scene tree is a
//! `Vec<Box<dyn Object2d>>`, so [`Scene2d::resolve`] walks any mix of objects
//! polymorphically and samples the composed transforms into per-sprite `.osb`
//! command sets - the 2D counterpart of the 3D bake.

use std::collections::BTreeMap;

use crate::animations::keyframes::{Axis, Channel, FlattenMode};
use crate::animations::sampling::{is_uniform, position_axes, PositionAxes};
use crate::animations::{ChannelReducers, Keyframe, KeyframedValue, OsbEasing, SceneSampling};

#[cfg(test)]
use crate::animations::timeline::Timeline;
use crate::math::{Color4, Vec2};

use super::helpers::apply_command_channel;
use super::spans::{ActiveSpan, Activity};
use super::{
    CommandType, KindedCommand, OsbLayer, OsbOrigin, ParameterTypeValue, SpriteTarget, Storyboard,
};

/// The base of every 2D scene object.
///
/// Every built-in 2D object (the [`Node2d`] transform node and the sprite,
/// line, triangle and mesh leaves) delegates its shared object behaviour to an
/// embedded [`Node2d`]. Implementors only provide their base-node accessors,
/// clone hook and leaf-specific accessors; all transform, hierarchy and range
/// forwarding lives here once instead of being repeated per leaf class.
pub trait Object2d: std::fmt::Debug + Send + Sync {
    /// The transform node this object is built on.
    fn base_node(&self) -> &Node2d;
    /// Mutable access to the transform node this object is built on.
    fn base_node_mut(&mut self) -> &mut Node2d;
    /// A boxed clone (so `Box<dyn Object2d>: Clone`).
    fn clone_box(&self) -> Box<dyn Object2d>;

    /// A label for debugging.
    fn name(&self) -> &str {
        &self.base_node().name
    }
    /// The osu! layer this object's sprites are written to, if any.
    fn layer(&self) -> Option<OsbLayer> {
        self.base_node().layer
    }
    /// The object's children.
    fn children(&self) -> &[Box<dyn Object2d>] {
        &self.base_node().children
    }
    /// Mutable access to the children.
    fn children_mut(&mut self) -> &mut Vec<Box<dyn Object2d>> {
        &mut self.base_node_mut().children
    }

    /// Adds a child object.
    fn add(&mut self, child: Box<dyn Object2d>) {
        self.children_mut().push(child);
    }

    /// Adds several child objects in one call (mirrors the reference toolkit's
    /// bulk `Add(children)` node API).
    fn add_children(&mut self, children: Vec<Box<dyn Object2d>>) {
        self.children_mut().extend(children);
    }

    /// The sprite leaf attached to this object, if any.
    fn sprite(&self) -> Option<&Sprite2d> {
        None
    }

    /// The line leaf attached to this object, if any.
    fn line(&self) -> Option<&Line2d> {
        None
    }

    /// The triangle leaf attached to this object, if any.
    fn triangle(&self) -> Option<&Triangle2d> {
        None
    }

    /// The mesh leaf attached to this object, if any.
    fn mesh(&self) -> Option<&Mesh2d> {
        None
    }

    /// This object's transform node.
    fn node(&self) -> Option<&Node2d> {
        Some(self.base_node())
    }

    /// Mutable access to this object's transform node.
    fn node_mut(&mut self) -> Option<&mut Node2d> {
        Some(self.base_node_mut())
    }

    // -- transform contributions delegated to the base node -----------------

    /// The sampled translation in storyboard pixels.
    fn position_at(&self, time: f64) -> Vec2 {
        self.base_node()
            .position
            .vec2_at(time)
            .unwrap_or(Vec2::ZERO)
    }
    /// The sampled per-axis scale.
    fn scale_at(&self, time: f64) -> Vec2 {
        self.base_node().scale.vec2_at(time).unwrap_or(Vec2::ONE)
    }
    /// The sampled rotation in radians.
    fn rotation_at(&self, time: f64) -> f64 {
        self.base_node().rotation.scalar_at(time).unwrap_or(0.0)
    }
    /// The sampled opacity in `0..=1`.
    fn opacity_at(&self, time: f64) -> f64 {
        let node = self.base_node();
        let opacity = node.opacity.scalar_at(time).unwrap_or(1.0);
        match &node.timeline {
            Some(timeline) => opacity * timeline.opacity_at(time),
            None => opacity,
        }
    }
    /// The sampled tint.
    fn color_at(&self, time: f64) -> Color4 {
        let node = self.base_node();
        let color = node.color.color_at(time).unwrap_or(Color4::WHITE);
        match &node.timeline {
            Some(timeline) => multiply_color(color, timeline.color_at(time)),
            None => color,
        }
    }
    /// The sampled rotation/scale pivot, in local pixels.
    fn anchor_at(&self, time: f64) -> Vec2 {
        self.base_node().anchor.vec2_at(time).unwrap_or(Vec2::ZERO)
    }
    /// Whether children inherit this object's transform.
    fn inherits_transform(&self) -> bool {
        self.base_node().inherits_transform
    }
    /// Whether children inherit this object's opacity.
    fn inherits_opacity(&self) -> bool {
        self.base_node().inherits_opacity
    }
    /// Whether children inherit this object's tint.
    fn inherits_color(&self) -> bool {
        self.base_node().inherits_color
    }

    /// The object's occupied `[start, end]` range (its transform, sprite and
    /// descendants), or `None` when empty.
    fn time_range(&self) -> Option<(f64, f64)> {
        let mut range = self.transform_range();
        if let Some(sprite) = self.sprite() {
            if let Some((start, end)) = sprite.transform_range() {
                range = Some(match range {
                    Some((lo, hi)) => (lo.min(start), hi.max(end)),
                    None => (start, end),
                });
            }
        }
        for child in self.children() {
            if let Some((start, end)) = child.time_range() {
                range = Some(match range {
                    Some((lo, hi)) => (lo.min(start), hi.max(end)),
                    None => (start, end),
                });
            }
        }
        range
    }

    /// Leaf-specific channel range (beyond the base node transform).
    fn leaf_time_range(&self) -> Option<(f64, f64)> {
        None
    }

    /// This object's own transform range (without children).
    fn transform_range(&self) -> Option<(f64, f64)> {
        merge_range(self.base_node().own_time_range(), self.leaf_time_range())
    }
}

fn merge_range(a: Option<(f64, f64)>, b: Option<(f64, f64)>) -> Option<(f64, f64)> {
    match (a, b) {
        (Some((a0, a1)), Some((b0, b1))) => Some((a0.min(b0), a1.max(b1))),
        (Some(range), None) | (None, Some(range)) => Some(range),
        (None, None) => None,
    }
}

impl Clone for Box<dyn Object2d> {
    fn clone(&self) -> Self {
        self.clone_box()
    }
}

pub use crate::common::transform::TransformTimeline2d;

impl TransformTimeline2d {
    /// The extra local affine at `time`: `T(pos) * R * S * T(-anchor)`.
    pub fn local_at(&self, time: f64) -> Affine2 {
        Affine2::translation(self.position_at(time))
            .mul(&Affine2::rotation(self.rotation_at(time)))
            .mul(&Affine2::scaling(self.scale_at(time)))
            .mul(&Affine2::translation(-self.anchor_at(time)))
    }
}

/// A transform-carrying node: keyframe channels for position/scale/rotation/
/// opacity/color/anchor plus children (the base of every visual object).
#[derive(Debug, Clone)]
pub struct Node2d {
    /// A label for debugging.
    pub name: String,
    /// The osu! layer this node's sprites are written to when the scene is baked;
    /// `None` inherits the nearest ancestor's layer (or `Pass`).
    pub layer: Option<OsbLayer>,
    /// Translation in storyboard pixels (a 2-vector channel).
    pub position: Channel,
    /// Per-axis scale (a 2-vector channel).
    pub scale: Channel,
    /// Rotation in radians (a scalar channel).
    pub rotation: Channel,
    /// Opacity in `0..=1` (a scalar channel).
    pub opacity: Channel,
    /// Tint color (a color channel).
    pub color: Channel,
    /// The rotation/scale pivot, in local pixels (a 2-vector channel).
    pub anchor: Channel,
    /// The node's per-field timeline, composed as an extra local transform.
    pub timeline: Option<TransformTimeline2d>,
    /// The node's children (any mix of object types).
    pub children: Vec<Box<dyn Object2d>>,
    /// Whether children inherit this node's transform.
    pub inherits_transform: bool,
    /// Whether children inherit this node's opacity.
    pub inherits_opacity: bool,
    /// Whether children inherit this node's tint.
    pub inherits_color: bool,
    /// The in/out point pairs the node is active in (see [`ActiveSpan`]): its
    /// sprites are sampled inside each resolved span, one sprite per span, so
    /// they start and end exactly there (like an After Effects layer). Children
    /// inherit them.
    pub active_spans: Vec<ActiveSpan>,
}

impl Default for Node2d {
    fn default() -> Self {
        Node2d {
            name: String::new(),
            layer: None,
            position: constant_vec2(Vec2::ZERO),
            scale: constant_vec2(Vec2::ONE),
            rotation: constant_scalar(0.0),
            opacity: constant_scalar(1.0),
            color: constant_color(Color4::WHITE),
            anchor: constant_vec2(Vec2::ZERO),
            timeline: None,
            children: Vec::new(),
            inherits_transform: true,
            inherits_opacity: true,
            inherits_color: true,
            active_spans: Vec::new(),
        }
    }
}

impl Node2d {
    /// A named empty node.
    pub fn new(name: impl Into<String>) -> Self {
        Node2d {
            name: name.into(),
            ..Node2d::default()
        }
    }

    /// Sets this node's per-field timeline and returns it.
    pub fn with_timeline(mut self, timeline: TransformTimeline2d) -> Self {
        self.timeline = Some(timeline);
        self
    }

    /// Mutable access to this node's timeline, inserting an empty one if absent.
    pub fn timeline_mut(&mut self) -> &mut TransformTimeline2d {
        self.timeline.get_or_insert_with(TransformTimeline2d::new)
    }

    // -- top-down value ops (cascade through a node) ------------------------

    /// Translates the node by `delta` pixels.
    pub fn translate(&mut self, delta: Vec2) -> &mut Self {
        self.position = self.position.translate(delta);
        self
    }

    /// Scales the node about its origin by `factor` (position, scale and anchor
    /// all scale, so a group spreads out).
    pub fn scale_by(&mut self, factor: f64) -> &mut Self {
        self.scale = self.scale.scale(factor);
        self.position = self.position.scale(factor);
        self.anchor = self.anchor.scale(factor);
        self
    }

    /// Adds `radians` to the rotation.
    pub fn rotate(&mut self, radians: f64) -> &mut Self {
        self.rotation = self.rotation.offset(radians);
        self
    }

    /// Sets a constant opacity.
    pub fn set_opacity(&mut self, value: f64) -> &mut Self {
        self.opacity = constant_scalar(value);
        self
    }

    /// Sets a constant tint color.
    pub fn set_color(&mut self, color: Color4) -> &mut Self {
        self.color = constant_color(color);
        self
    }

    /// Flattens every field (or one axis) to a constant, and every descendant.
    pub fn flatten(&mut self, axis: Option<Axis>, mode: FlattenMode) -> &mut Self {
        self.position = self.position.flatten(axis, mode);
        self.scale = self.scale.flatten(axis, mode);
        self.rotation = self.rotation.flatten(axis, mode);
        self.opacity = self.opacity.flatten(axis, mode);
        self.color = self.color.flatten(axis, mode);
        self.anchor = self.anchor.flatten(axis, mode);
        for child in &mut self.children {
            child_flatten(child.as_mut(), axis, mode);
        }
        self
    }

    /// Re-eases every field, and every descendant.
    pub fn ease(&mut self, easing: OsbEasing, samples: usize) -> &mut Self {
        self.position = self.position.ease(easing, samples);
        self.scale = self.scale.ease(easing, samples);
        self.rotation = self.rotation.ease(easing, samples);
        self.opacity = self.opacity.ease(easing, samples);
        self.color = self.color.ease(easing, samples);
        self.anchor = self.anchor.ease(easing, samples);
        for child in &mut self.children {
            child_ease(child.as_mut(), easing, samples);
        }
        self
    }

    /// Seeded jitter of every field.
    pub fn randomize(&mut self, seed: u64, min: f64, max: f64) -> &mut Self {
        let jitter = |channel: &Channel| channel.randomize(None, min, max, seed, 0.0);
        self.position = jitter(&self.position);
        self.scale = jitter(&self.scale);
        self.rotation = jitter(&self.rotation);
        self.opacity = jitter(&self.opacity);
        self.color = jitter(&self.color);
        self.anchor = jitter(&self.anchor);
        self
    }

    // -- time ops -----------------------------------------------------------

    /// Shifts this node and every descendant in time.
    pub fn shift(&mut self, delta: f64) -> &mut Self {
        self.position = self.position.shift(delta);
        self.scale = self.scale.shift(delta);
        self.rotation = self.rotation.shift(delta);
        self.opacity = self.opacity.shift(delta);
        self.color = self.color.shift(delta);
        self.anchor = self.anchor.shift(delta);
        if let Some(timeline) = &mut self.timeline {
            timeline.shift(delta);
        }
        for child in &mut self.children {
            child_shift(child.as_mut(), delta);
        }
        self
    }

    /// Scales this node and every descendant in time.
    pub fn scale_time(&mut self, factor: f64, anchor: f64) -> &mut Self {
        self.position = self.position.scale_time(factor, anchor);
        self.scale = self.scale.scale_time(factor, anchor);
        self.rotation = self.rotation.scale_time(factor, anchor);
        self.opacity = self.opacity.scale_time(factor, anchor);
        self.color = self.color.scale_time(factor, anchor);
        self.anchor = self.anchor.scale_time(factor, anchor);
        if let Some(timeline) = &mut self.timeline {
            timeline.scale_time(factor, anchor);
        }
        for child in &mut self.children {
            child_scale_time(child.as_mut(), factor, anchor);
        }
        self
    }

    /// Reverses this node and every descendant in time.
    pub fn reverse(&mut self, start: f64, end: f64) -> &mut Self {
        self.position = self.position.reverse(start, end);
        self.scale = self.scale.reverse(start, end);
        self.rotation = self.rotation.reverse(start, end);
        self.opacity = self.opacity.reverse(start, end);
        self.color = self.color.reverse(start, end);
        self.anchor = self.anchor.reverse(start, end);
        if let Some(timeline) = &mut self.timeline {
            timeline.reverse(start, end);
        }
        for child in &mut self.children {
            child_reverse(child.as_mut(), start, end);
        }
        self
    }

    /// The node's local affine at `time` (its channels composed with its timeline).
    pub fn local_at(&self, time: f64) -> Affine2 {
        let base = Affine2::translation(self.position_at(time))
            .mul(&Affine2::rotation(self.rotation_at(time)))
            .mul(&Affine2::scaling(self.scale_at(time)))
            .mul(&Affine2::translation(-self.anchor_at(time)));
        match &self.timeline {
            Some(timeline) => base.mul(&timeline.local_at(time)),
            None => base,
        }
    }

    /// The node's own transform range (without children).
    pub fn own_time_range(&self) -> Option<(f64, f64)> {
        let mut range: Option<(f64, f64)> = None;
        for channel in [
            &self.position,
            &self.scale,
            &self.rotation,
            &self.opacity,
            &self.color,
            &self.anchor,
        ] {
            if let Some((start, end)) = channel.time_range() {
                range = Some(match range {
                    Some((lo, hi)) => (lo.min(start), hi.max(end)),
                    None => (start, end),
                });
            }
        }
        if let Some(timeline) = &self.timeline {
            if let Some((start, end)) = timeline.time_range() {
                range = Some(match range {
                    Some((lo, hi)) => (lo.min(start), hi.max(end)),
                    None => (start, end),
                });
            }
        }
        range
    }
}

impl Object2d for Node2d {
    fn base_node(&self) -> &Node2d {
        self
    }
    fn base_node_mut(&mut self) -> &mut Node2d {
        self
    }
    fn clone_box(&self) -> Box<dyn Object2d> {
        Box::new(self.clone())
    }
}

/// A sprite leaf: a [`Node2d`] with a texture path, origin and additive flag.
#[derive(Debug, Clone)]
pub struct Sprite2d {
    /// The sprite's transform node.
    pub node: Node2d,
    /// The sprite texture path (relative to the mapset).
    pub texture_path: String,
    /// The sprite anchor origin.
    pub origin: OsbOrigin,
    /// Whether the sprite starts additive.
    pub additive: bool,
    /// Extra non-transform commands appended verbatim to the resolved output.
    pub commands: Vec<KindedCommand>,
}

impl Sprite2d {
    /// A sprite at the identity transform.
    pub fn new(texture_path: impl Into<String>, origin: OsbOrigin) -> Self {
        Sprite2d {
            node: Node2d::default(),
            texture_path: texture_path.into(),
            origin,
            additive: false,
            commands: Vec::new(),
        }
    }
}

impl Object2d for Sprite2d {
    fn base_node(&self) -> &Node2d {
        &self.node
    }
    fn base_node_mut(&mut self) -> &mut Node2d {
        &mut self.node
    }
    fn clone_box(&self) -> Box<dyn Object2d> {
        Box::new(self.clone())
    }
    fn sprite(&self) -> Option<&Sprite2d> {
        Some(self)
    }
}

/// A line/capsule leaf: a [`Node2d`] plus animated start/end/thickness.
#[derive(Debug, Clone)]
pub struct Line2d {
    /// The line's transform node.
    pub node: Node2d,
    /// The line texture path (relative to the mapset).
    pub texture_path: String,
    /// The texture anchor origin.
    pub origin: OsbOrigin,
    /// The line start point in local coordinates.
    pub start: Channel,
    /// The line end point in local coordinates.
    pub end: Channel,
    /// The line thickness in pixels.
    pub thickness: Channel,
    /// The texture size the line's length/thickness scale against.
    pub bitmap_size: Vec2,
}

impl Line2d {
    /// A line from `(0, 0)` to `(1, 0)` with unit thickness.
    pub fn new(texture_path: impl Into<String>, origin: OsbOrigin) -> Self {
        Line2d {
            node: Node2d::default(),
            texture_path: texture_path.into(),
            origin,
            start: constant_vec2(Vec2::ZERO),
            end: constant_vec2(Vec2::new(1.0, 0.0)),
            thickness: constant_scalar(1.0),
            bitmap_size: Vec2::new(1.0, 1.0),
        }
    }
}

impl Object2d for Line2d {
    fn base_node(&self) -> &Node2d {
        &self.node
    }
    fn base_node_mut(&mut self) -> &mut Node2d {
        &mut self.node
    }
    fn clone_box(&self) -> Box<dyn Object2d> {
        Box::new(self.clone())
    }
    fn line(&self) -> Option<&Line2d> {
        Some(self)
    }
    fn leaf_time_range(&self) -> Option<(f64, f64)> {
        let mut range = None;
        for channel in [&self.start, &self.end, &self.thickness] {
            if let Some((start, end)) = channel.time_range() {
                range = merge_range(range, Some((start, end)));
            }
        }
        range
    }
}

/// A filled triangle leaf: a [`Node2d`] plus three animated points.
#[derive(Debug, Clone)]
pub struct Triangle2d {
    /// The triangle's transform node.
    pub node: Node2d,
    /// The triangle texture path (relative to the mapset).
    pub texture_path: String,
    /// The texture anchor origin.
    pub origin: OsbOrigin,
    /// The three triangle points in local coordinates.
    pub points: [Channel; 3],
    /// The texture size the triangle scales against.
    pub bitmap_size: Vec2,
}

impl Triangle2d {
    /// A triangle covering the local unit square.
    pub fn new(texture_path: impl Into<String>, origin: OsbOrigin) -> Self {
        Triangle2d {
            node: Node2d::default(),
            texture_path: texture_path.into(),
            origin,
            points: [
                constant_vec2(Vec2::ZERO),
                constant_vec2(Vec2::new(1.0, 0.0)),
                constant_vec2(Vec2::new(0.0, 1.0)),
            ],
            bitmap_size: Vec2::new(1.0, 1.0),
        }
    }
}

impl Object2d for Triangle2d {
    fn base_node(&self) -> &Node2d {
        &self.node
    }
    fn base_node_mut(&mut self) -> &mut Node2d {
        &mut self.node
    }
    fn clone_box(&self) -> Box<dyn Object2d> {
        Box::new(self.clone())
    }
    fn triangle(&self) -> Option<&Triangle2d> {
        Some(self)
    }
    fn leaf_time_range(&self) -> Option<(f64, f64)> {
        let mut range = None;
        for channel in &self.points {
            if let Some((start, end)) = channel.time_range() {
                range = merge_range(range, Some((start, end)));
            }
        }
        range
    }
}

/// One face in a 2D mesh: three or four vertex indices plus an optional material.
#[derive(Debug, Clone, Default)]
pub struct MeshFace2d {
    /// The triangle/quad vertex indices.
    pub indices: Vec<u32>,
    /// The material name, resolved via [`Mesh2d::materials`].
    pub material: Option<String>,
}

/// An indexed 2D mesh leaf. Each face projects to one or two filled sprites.
#[derive(Debug, Clone)]
pub struct Mesh2d {
    /// The mesh's transform node.
    pub node: Node2d,
    /// The default texture path (used when a face has no material).
    pub texture_path: String,
    /// The texture anchor origin.
    pub origin: OsbOrigin,
    /// The mesh vertices.
    pub vertices: Vec<Vec2>,
    /// The mesh faces.
    pub faces: Vec<MeshFace2d>,
    /// The texture size the faces scale against.
    pub bitmap_size: Vec2,
    /// Material name -> sprite path.
    pub materials: BTreeMap<String, String>,
}

impl Mesh2d {
    /// An empty mesh.
    pub fn new() -> Self {
        Mesh2d {
            node: Node2d::default(),
            texture_path: String::new(),
            origin: OsbOrigin::TopLeft,
            vertices: Vec::new(),
            faces: Vec::new(),
            bitmap_size: Vec2::new(1.0, 1.0),
            materials: BTreeMap::new(),
        }
    }
}

impl Default for Mesh2d {
    fn default() -> Self {
        Mesh2d::new()
    }
}

impl Object2d for Mesh2d {
    fn base_node(&self) -> &Node2d {
        &self.node
    }
    fn base_node_mut(&mut self) -> &mut Node2d {
        &mut self.node
    }
    fn clone_box(&self) -> Box<dyn Object2d> {
        Box::new(self.clone())
    }
    fn mesh(&self) -> Option<&Mesh2d> {
        Some(self)
    }
}

// Leaves expose their embedded base node transparently, so `node.field` and
// node methods are available directly on `Sprite2d`, `Line2d`, `Triangle2d`
// and `Mesh2d` like inherited members.
macro_rules! deref_to_node2d {
    ($($ty:ident),+ $(,)?) => {
        $(
            impl std::ops::Deref for $ty {
                type Target = Node2d;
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
deref_to_node2d!(Sprite2d, Line2d, Triangle2d, Mesh2d);

fn child_flatten(object: &mut dyn Object2d, axis: Option<Axis>, mode: FlattenMode) {
    if let Some(node) = object.node_mut() {
        node.flatten(axis, mode);
    }
}

fn child_ease(object: &mut dyn Object2d, easing: OsbEasing, samples: usize) {
    if let Some(node) = object.node_mut() {
        node.ease(easing, samples);
    }
}

fn child_shift(object: &mut dyn Object2d, delta: f64) {
    if let Some(node) = object.node_mut() {
        node.shift(delta);
    }
}

fn child_scale_time(object: &mut dyn Object2d, factor: f64, anchor: f64) {
    if let Some(node) = object.node_mut() {
        node.scale_time(factor, anchor);
    }
}

fn child_reverse(object: &mut dyn Object2d, start: f64, end: f64) {
    if let Some(node) = object.node_mut() {
        node.reverse(start, end);
    }
}

/// A 2D camera node: a keyframed view transform mapping world coordinates to
/// screen plus node animation, opacity, tint, timeline and children.
///
/// The view at `time` is `screen = anchor + R(rotation) * (zoom * (world -
/// position))`, so a sprite's resolved transform is the camera view composed with
/// the scene's node transforms (the camera is the root of the scene). Cameras
/// extend nodes: their transform timeline adds to the view channels and child
/// nodes attach to the camera node.
#[derive(Debug, Clone)]
pub struct Camera2d {
    /// A label for debugging.
    pub name: String,
    /// The camera's explicit selection index (largest active index wins).
    pub index: Option<i64>,
    /// The world point that maps to `anchor`.
    pub position: Channel,
    /// Per-axis zoom (a scalar broadcasts).
    pub zoom: Channel,
    /// Rotation in radians.
    pub rotation: Channel,
    /// The screen point the camera position maps to.
    pub anchor: Channel,
    /// Node opacity channel.
    pub opacity: Channel,
    /// Node tint channel.
    pub color: Channel,
    /// The camera node's per-field transform timeline.
    pub timeline: Option<TransformTimeline2d>,
    /// Child nodes attached to the camera node.
    pub children: Vec<Box<dyn Object2d>>,
}

impl Default for Camera2d {
    fn default() -> Self {
        Camera2d::identity()
    }
}

impl Camera2d {
    /// A camera at the origin with unit zoom and no rotation.
    pub fn identity() -> Self {
        Camera2d {
            name: String::new(),
            index: None,
            position: constant_vec2(Vec2::ZERO),
            zoom: constant_vec2(Vec2::ONE),
            rotation: constant_scalar(0.0),
            anchor: constant_vec2(Vec2::ZERO),
            opacity: constant_scalar(1.0),
            color: constant_color(Color4::WHITE),
            timeline: None,
            children: Vec::new(),
        }
    }

    /// The world -> screen view transform at `time`, including the camera node's
    /// timeline contribution.
    pub fn view_at(&self, time: f64) -> Affine2 {
        let base_position = self.position.vec2_at(time).unwrap_or(Vec2::ZERO);
        let base_zoom = self.zoom.vec2_at(time).unwrap_or(Vec2::ONE);
        let base_rotation = self.rotation.scalar_at(time).unwrap_or(0.0);
        let base_anchor = self.anchor.vec2_at(time).unwrap_or(Vec2::ZERO);
        let (position, zoom, rotation, anchor) = match &self.timeline {
            Some(timeline) => (
                base_position + timeline.position_at(time),
                Vec2::new(
                    base_zoom.x * timeline.scale_at(time).x,
                    base_zoom.y * timeline.scale_at(time).y,
                ),
                base_rotation + timeline.rotation_at(time),
                base_anchor + timeline.anchor_at(time),
            ),
            None => (base_position, base_zoom, base_rotation, base_anchor),
        };
        Affine2::translation(anchor)
            .mul(&Affine2::rotation(rotation))
            .mul(&Affine2::scaling(zoom))
            .mul(&Affine2::translation(-position))
    }

    /// The camera's local node opacity at `time`.
    pub fn opacity_at(&self, time: f64) -> f64 {
        let base = self.opacity.scalar_at(time).unwrap_or(1.0);
        match &self.timeline {
            Some(timeline) => base * timeline.opacity_at(time),
            None => base,
        }
    }

    /// The camera's local node tint at `time`.
    pub fn color_at(&self, time: f64) -> Color4 {
        let base = self.color.color_at(time).unwrap_or(Color4::WHITE);
        match &self.timeline {
            Some(timeline) => multiply_color(base, timeline.color_at(time)),
            None => base,
        }
    }

    /// Whether a channel carries an animated command overlapping `time`.
    fn channel_active(channel: &Channel, time: Option<f64>) -> bool {
        let keyframes = match channel {
            Channel::Scalar(kv) => kv.len(),
            Channel::Vector2(kv) => kv.len(),
            Channel::Vector3(kv) => kv.len(),
            Channel::Color(kv) => kv.len(),
        };
        if keyframes < 2 {
            return false;
        }
        match (channel.time_range(), time) {
            (Some((start, end)), Some(time)) => time >= start && time <= end,
            (Some(_), None) => true,
            _ => false,
        }
    }

    /// Whether this camera has active commands overlapping `time`.
    pub fn has_active_commands_at(&self, time: Option<f64>) -> bool {
        for channel in [
            &self.position,
            &self.zoom,
            &self.rotation,
            &self.anchor,
            &self.opacity,
            &self.color,
        ] {
            if Self::channel_active(channel, time) {
                return true;
            }
        }
        if let Some(timeline) = &self.timeline {
            if timeline
                .time_range()
                .is_some_and(|(start, end)| match time {
                    Some(time) => time >= start && time <= end,
                    None => true,
                })
            {
                return true;
            }
        }
        self.children.iter().any(|child| {
            child.time_range().is_some_and(|(start, end)| match time {
                Some(time) => time >= start && time <= end,
                None => true,
            })
        })
    }

    /// The camera's occupied `[start, end]` range across its channels/timeline.
    pub fn time_range(&self) -> Option<(f64, f64)> {
        let mut range: Option<(f64, f64)> = None;
        for channel in [
            &self.position,
            &self.zoom,
            &self.rotation,
            &self.anchor,
            &self.opacity,
            &self.color,
        ] {
            if let Some((start, end)) = channel.time_range() {
                range = Some(match range {
                    Some((lo, hi)) => (lo.min(start), hi.max(end)),
                    None => (start, end),
                });
            }
        }
        if let Some(timeline) = &self.timeline {
            if let Some((start, end)) = timeline.time_range() {
                range = Some(match range {
                    Some((lo, hi)) => (lo.min(start), hi.max(end)),
                    None => (start, end),
                });
            }
        }
        range
    }
}

/// Options controlling the 2D scene resolution.
#[derive(Debug, Clone)]
pub struct Scene2dOptions {
    /// The sample range start; when `end_time <= start_time` the scene's natural
    /// range is used instead.
    pub start_time: f64,
    /// The sample range end.
    pub end_time: f64,
    /// The fixed sampling step in milliseconds.
    pub time_step: f64,
    /// Douglas-Peucker tolerance for position/scale, in pixels.
    pub tolerance_2d: f64,
    /// Tolerance for rotation/opacity.
    pub tolerance_1d: f64,
    /// Decimal places each simplified value is rounded to.
    pub decimals: u32,
    /// Per-command-kind sampling; unset kinds use the tolerances above with
    /// Douglas-Peucker.
    pub sampling: SceneSampling,
}

impl Scene2dOptions {
    /// The channel reducers these options describe.
    pub fn reducers(&self) -> ChannelReducers {
        ChannelReducers {
            tolerance_2d: self.tolerance_2d,
            tolerance_1d: self.tolerance_1d,
            decimals: self.decimals,
            sampling: self.sampling,
        }
    }
}

impl Default for Scene2dOptions {
    fn default() -> Self {
        Scene2dOptions {
            start_time: 0.0,
            end_time: 0.0,
            time_step: 16.0,
            tolerance_2d: 0.1,
            tolerance_1d: 0.001,
            decimals: 3,
            sampling: SceneSampling::default(),
        }
    }
}

/// A sprite resolved from the scene: its texture, origin, layer and command set.
#[derive(Debug, Clone, PartialEq)]
pub struct ResolvedSprite2d {
    /// The sprite texture path.
    pub texture_path: String,
    /// The sprite anchor origin.
    pub origin: OsbOrigin,
    /// The osu! layer the sprite is written to.
    pub layer: OsbLayer,
    /// Whether the sprite is additive.
    pub additive: bool,
    /// Whether the sprite is horizontally flipped.
    pub flip_h: bool,
    /// The resolved commands, in time order.
    pub commands: Vec<KindedCommand>,
    /// The resolved `[start, end]` time range.
    pub time_range: (f64, f64),
}

/// A sprite resolved from the scene as keyframe **channels** (before they are
/// flattened to commands). This is what the 3D embed consumes, so a 2D sprite can
/// be placed in a 3D scene with its motion intact.
#[derive(Debug, Clone)]
pub struct ResolvedChannels2d {
    /// The sprite texture path.
    pub texture_path: String,
    /// The sprite anchor origin.
    pub origin: OsbOrigin,
    /// The osu! layer the sprite is written to.
    pub layer: OsbLayer,
    /// Whether the sprite is additive.
    pub additive: bool,
    /// Whether the sprite is horizontally flipped.
    pub flip_h: bool,
    /// Resolved position.
    pub position: KeyframedValue<Vec2>,
    /// Resolved scale.
    pub scale: KeyframedValue<Vec2>,
    /// Resolved rotation (radians).
    pub rotation: KeyframedValue<f64>,
    /// Resolved opacity.
    pub opacity: KeyframedValue<f64>,
    /// Resolved tint.
    pub color: KeyframedValue<Color4>,
    /// Extra non-transform commands (e.g. additive parameters).
    pub extra_commands: Vec<KindedCommand>,
    /// The resolved `[start, end]` time range.
    pub time_range: (f64, f64),
}

/// A 2D scene: a root [`Node2d`] and a time range. Cameras belong to worlds
/// (`see crate::storyboarding3d::World3d`) rather than scenes.
#[derive(Debug, Clone)]
pub struct Scene2d {
    /// A label for the scene.
    pub name: String,
    /// The scene's selection index (largest active index wins among scenes).
    pub index: Option<i64>,
    /// The scene's root node.
    pub root: Node2d,
    /// The scene's start time (used when the options leave the range open).
    pub start_time: f64,
    /// The scene's end time.
    pub end_time: f64,
}

impl Default for Scene2d {
    fn default() -> Self {
        Scene2d::new()
    }
}

/// A named 2D scene value (scenes are hosted by a world or timeline).
pub type SceneGraph2d = Scene2d;

impl Scene2d {
    /// An empty scene with an identity root.
    pub fn new() -> Self {
        Scene2d {
            name: String::new(),
            index: None,
            root: Node2d::default(),
            start_time: 0.0,
            end_time: 0.0,
        }
    }

    /// Whether the scene has active commands (nodes or children).
    pub fn has_active_commands_at(&self, time: Option<f64>) -> bool {
        let in_range = |range: Option<(f64, f64)>| match (range, time) {
            (Some((start, end)), Some(time)) => time >= start && time <= end,
            (Some(_), None) => true,
            _ => false,
        };
        let node_range = self.root.time_range();
        match time {
            Some(time) => in_range(node_range) && node_has_animated_commands(&self.root, time),
            None => in_range(node_range) && node_has_any_commands(&self.root),
        }
    }

    /// A scene rooted at `root`.
    pub fn from_root(root: Node2d) -> Self {
        Scene2d {
            root,
            ..Scene2d::new()
        }
    }

    /// A named scene/world.
    pub fn named(name: impl Into<String>) -> Self {
        Scene2d {
            name: name.into(),
            ..Scene2d::new()
        }
    }

    /// Adds a child to the root.
    pub fn add(&mut self, child: Box<dyn Object2d>) -> &mut Self {
        self.root.add(child);
        self
    }

    /// The scene's occupied `[start, end]` range (nodes).
    pub fn time_range(&self) -> Option<(f64, f64)> {
        self.root.time_range()
    }

    /// Resolves the scene into per-sprite command sets by sampling the composed
    /// node transforms over the sample range.
    pub fn resolve(&self, options: &Scene2dOptions) -> Vec<ResolvedSprite2d> {
        self.resolve_channels(options)
            .iter()
            .map(channels_to_resolved_sprite)
            .collect()
    }

    /// Resolves the scene into per-sprite keyframe channels with an identity camera.
    pub fn resolve_channels(&self, options: &Scene2dOptions) -> Vec<ResolvedChannels2d> {
        self.resolve_channels_with(&Camera2d::identity(), options)
    }

    /// Resolves the scene into per-sprite keyframe channels with an explicit
    /// camera (the 3D embed uses an identity camera to get local transforms).
    pub fn resolve_channels_with(
        &self,
        camera: &Camera2d,
        options: &Scene2dOptions,
    ) -> Vec<ResolvedChannels2d> {
        let times = self.sample_times(options);
        let mut leaves = Vec::new();
        collect_leaves(&self.root, None, &mut Vec::new(), &mut leaves);
        for child in &camera.children {
            collect_leaves(child.as_ref(), None, &mut Vec::new(), &mut leaves);
        }
        leaves
            .into_iter()
            .flat_map(|(chain, leaf, layer)| {
                // One sprite per active span, sampled exactly inside it.
                span_times(&times, &chain_activity(&chain))
                    .into_iter()
                    .flat_map(|times| resolve_leaf(camera, &chain, leaf, layer, &times, options))
                    .collect::<Vec<_>>()
            })
            .collect()
    }

    /// The sample times for `options` (the scene's range when the options are open).
    pub fn sample_times(&self, options: &Scene2dOptions) -> Vec<f64> {
        let (start, end) = if options.end_time > options.start_time {
            (options.start_time, options.end_time)
        } else if self.end_time > self.start_time {
            (self.start_time, self.end_time)
        } else {
            self.time_range().unwrap_or((0.0, 0.0))
        };
        let step = options.time_step.max(1.0);
        let mut times = Vec::new();
        if end > start {
            let mut t = start;
            while t < end {
                times.push(t);
                t += step;
            }
            times.push(end);
        } else {
            times.push(start);
            times.push(start + step);
        }
        times
    }

    /// Bakes the scene into a fresh [`Storyboard`], writing each sprite onto the
    /// osu! layer of the node it came from.
    pub fn bake(&self, options: &Scene2dOptions) -> Storyboard {
        let mut storyboard = Storyboard::new();
        self.bake_into(&mut storyboard, options);
        storyboard
    }

    /// Bakes the scene into an existing [`Storyboard`] (so several worlds compose).
    pub fn bake_into(&self, storyboard: &mut Storyboard, options: &Scene2dOptions) {
        self.bake_into_with_camera(storyboard, &Camera2d::identity(), options);
    }

    /// Bakes the scene into an existing [`Storyboard`] using an explicit camera
    /// supplied by the hosting world.
    pub fn bake_into_with_camera(
        &self,
        storyboard: &mut Storyboard,
        camera: &Camera2d,
        options: &Scene2dOptions,
    ) {
        for resolved in self
            .resolve_channels_with(camera, options)
            .iter()
            .map(channels_to_resolved_sprite)
        {
            let handle =
                storyboard.create_sprite(resolved.layer, resolved.texture_path, resolved.origin);
            let sprite = storyboard.sprite_mut(handle);
            sprite.additive = resolved.additive;
            sprite.flip_h = resolved.flip_h;
            let commands = sprite.commands_mut();
            for (kind, command) in resolved.commands {
                commands.entry(kind).or_default().push(command);
            }
        }
    }

    /// Resolves the scene and writes each sprite onto `target` in `storyboard`,
    /// overriding the per-node layers.
    pub fn write_to<S: SpriteTarget + Copy>(
        &self,
        storyboard: &mut Storyboard,
        target: S,
        options: &Scene2dOptions,
    ) {
        for resolved in self.resolve(options) {
            let handle = storyboard.create_sprite(target, resolved.texture_path, resolved.origin);
            let sprite = storyboard.sprite_mut(handle);
            sprite.additive = resolved.additive;
            sprite.flip_h = resolved.flip_h;
            let commands = sprite.commands_mut();
            for (kind, command) in resolved.commands {
                commands.entry(kind).or_default().push(command);
            }
        }
    }
}

/// A leaf: a sprite or line, plus its object chain and inherited osu! layer.
#[derive(Clone, Copy)]
enum Leaf2d<'a> {
    Sprite(&'a Sprite2d),
    Line(&'a Line2d),
    Triangle(&'a Triangle2d),
    Mesh(&'a Mesh2d),
}

type Leaf<'a> = (Vec<&'a dyn Object2d>, Leaf2d<'a>, OsbLayer);

fn node_has_any_animation(node: &Node2d) -> bool {
    [
        &node.position,
        &node.scale,
        &node.rotation,
        &node.opacity,
        &node.color,
        &node.anchor,
    ]
    .iter()
    .any(|channel| channel.len() > 1)
        || node
            .timeline
            .as_ref()
            .is_some_and(|timeline| !timeline.is_empty())
        || node
            .children
            .iter()
            .any(|child| child.node().is_some_and(node_has_any_animation))
}

fn node_has_any_commands(node: &Node2d) -> bool {
    node_has_any_animation(node)
}

fn node_has_animated_commands(node: &Node2d, time: f64) -> bool {
    let active = |channel: &Channel| {
        channel.len() > 1
            && channel
                .time_range()
                .is_some_and(|(start, end)| time >= start && time <= end)
    };
    active(&node.position)
        || active(&node.scale)
        || active(&node.rotation)
        || active(&node.opacity)
        || active(&node.color)
        || active(&node.anchor)
        || node.timeline.as_ref().is_some_and(|timeline| {
            timeline
                .time_range()
                .is_some_and(|(start, end)| time >= start && time <= end)
        })
        || node.children.iter().any(|child| {
            child
                .node()
                .is_some_and(|child_node| node_has_animated_commands(child_node, time))
        })
}

fn collect_leaves<'a>(
    object: &'a dyn Object2d,
    inherited_layer: Option<OsbLayer>,
    chain: &mut Vec<&'a dyn Object2d>,
    out: &mut Vec<Leaf<'a>>,
) {
    let layer = object.layer().or(inherited_layer);
    chain.push(object);
    if let Some(sprite) = object.sprite() {
        out.push((
            chain.clone(),
            Leaf2d::Sprite(sprite),
            layer.unwrap_or_default(),
        ));
    } else if let Some(line) = object.line() {
        out.push((chain.clone(), Leaf2d::Line(line), layer.unwrap_or_default()));
    } else if let Some(triangle) = object.triangle() {
        out.push((
            chain.clone(),
            Leaf2d::Triangle(triangle),
            layer.unwrap_or_default(),
        ));
    } else if let Some(mesh) = object.mesh() {
        out.push((chain.clone(), Leaf2d::Mesh(mesh), layer.unwrap_or_default()));
    }
    for child in object.children() {
        collect_leaves(child.as_ref(), layer, chain, out);
    }
    chain.pop();
}

/// When a leaf is active: the active spans intersected along `chain`.
fn chain_activity(chain: &[&dyn Object2d]) -> Activity {
    chain.iter().fold(Activity::Always, |activity, object| {
        activity.within(&object.base_node().active_spans)
    })
}

/// The sample times of each active span (all of `times` when always active;
/// nothing when never active).
pub(crate) fn span_times(times: &[f64], activity: &Activity) -> Vec<Vec<f64>> {
    match activity.spans() {
        None => vec![times.to_vec()],
        Some(spans) => spans
            .iter()
            .map(|span| clip_times(times, (span.in_point, span.out_point)))
            .filter(|times| !times.is_empty())
            .collect(),
    }
}

/// The sample times inside `[start, end]`, with the in and out points added
/// when they fall inside the sampled range.
pub(crate) fn clip_times(times: &[f64], (start, end): (Option<f64>, Option<f64>)) -> Vec<f64> {
    if start.is_none() && end.is_none() {
        return times.to_vec();
    }
    let (Some(&first), Some(&last)) = (times.first(), times.last()) else {
        return Vec::new();
    };
    let low = start.unwrap_or(f64::NEG_INFINITY);
    let high = end.unwrap_or(f64::INFINITY);
    if low > high {
        return Vec::new();
    }
    let mut out = Vec::with_capacity(times.len() + 2);
    if low > first && low <= last {
        out.push(low);
    }
    for &time in times {
        if time >= low && time <= high && out.last().is_none_or(|previous| time > *previous) {
            out.push(time);
        }
    }
    if high >= first && high < last && out.last().is_none_or(|previous| high > *previous) {
        out.push(high);
    }
    out
}

fn compose_chain(camera: &Camera2d, chain: &[&dyn Object2d], time: f64) -> (Affine2, f64, Color4) {
    // The camera is the root of the scene; then the chain of node transforms
    // (each composed with its timeline), ending at the leaf's own node. A
    // node's inherits-* flags control whether its own contribution is passed on
    // to its children.
    let mut parent_world = camera.view_at(time);
    let mut parent_opacity = 1.0;
    let mut parent_color = Color4::WHITE;
    let mut final_world = parent_world;
    let mut final_opacity = parent_opacity;
    let mut final_color = parent_color;
    let last = chain.len().saturating_sub(1);
    for (index, object) in chain.iter().enumerate() {
        let own_world = parent_world.mul(&local_of(*object, time));
        let own_opacity = parent_opacity * object.opacity_at(time);
        let own_color = multiply_color(parent_color, object.color_at(time));
        if index == last {
            final_world = own_world;
            final_opacity = own_opacity;
            final_color = own_color;
        }
        parent_world = if object.inherits_transform() {
            own_world
        } else {
            parent_world
        };
        parent_opacity = if object.inherits_opacity() {
            own_opacity
        } else {
            parent_opacity
        };
        parent_color = if object.inherits_color() {
            own_color
        } else {
            parent_color
        };
    }
    (final_world, final_opacity, final_color)
}

fn resolve_leaf(
    camera: &Camera2d,
    chain: &[&dyn Object2d],
    leaf: Leaf2d,
    layer: OsbLayer,
    times: &[f64],
    options: &Scene2dOptions,
) -> Vec<ResolvedChannels2d> {
    let sprite = match leaf {
        Leaf2d::Sprite(sprite) => sprite,
        Leaf2d::Line(line) => {
            return vec![resolve_line(camera, chain, line, layer, times, options)];
        }
        Leaf2d::Triangle(triangle) => {
            return resolve_triangle(camera, chain, triangle, layer, times, options);
        }
        Leaf2d::Mesh(mesh) => {
            return resolve_mesh(camera, chain, mesh, layer, times, options);
        }
    };
    let mut position = KeyframedValue::new();
    let mut scale = KeyframedValue::new();
    let mut rotation = KeyframedValue::new();
    let mut opacity = KeyframedValue::new();
    let mut color = KeyframedValue::new();

    for &time in times {
        let (final_world, final_opacity, final_color) = compose_chain(camera, chain, time);
        // The sprite's local origin (its pivot) is at the sprite's `anchor`, which
        // the renderer resolves as `origin + anchor`; the resolved position is that
        // pivot in world space.
        let sprite_anchor = sprite.node.anchor_at(time);
        let (sprite_rotation, sprite_scale) = decompose(final_world.m);
        position.add(time, final_world.apply(sprite_anchor));
        scale.add(time, sprite_scale);
        rotation.add(time, sprite_rotation);
        opacity.add(time, final_opacity);
        color.add(time, final_color);
    }

    options.reducers().reduce(
        &mut position,
        &mut scale,
        &mut rotation,
        &mut opacity,
        &mut color,
    );

    let mut extra_commands: Vec<KindedCommand> = Vec::new();
    if sprite.additive {
        extra_commands.push((
            CommandType::Parameter,
            super::Command::new(
                times.first().copied().unwrap_or(0.0),
                times.last().copied().unwrap_or(0.0),
                OsbEasing::None,
                super::CommandValue::Parameter(ParameterTypeValue::Additive(1.0)),
                super::CommandValue::Parameter(ParameterTypeValue::Additive(1.0)),
            ),
        ));
    }
    extra_commands.extend(sprite.commands.iter().copied());

    let time_range = (
        times.first().copied().unwrap_or(0.0),
        times.last().copied().unwrap_or(0.0),
    );
    vec![ResolvedChannels2d {
        texture_path: sprite.texture_path.clone(),
        origin: sprite.origin,
        layer,
        additive: sprite.additive,
        flip_h: false,
        position,
        scale,
        rotation,
        opacity,
        color,
        extra_commands,
        time_range,
    }]
}

fn resolve_line(
    camera: &Camera2d,
    chain: &[&dyn Object2d],
    line: &Line2d,
    layer: OsbLayer,
    times: &[f64],
    options: &Scene2dOptions,
) -> ResolvedChannels2d {
    let mut position = KeyframedValue::new();
    let mut scale = KeyframedValue::new();
    let mut rotation = KeyframedValue::new();
    let mut opacity = KeyframedValue::new();
    let mut color = KeyframedValue::new();

    for &time in times {
        let (final_world, final_opacity, final_color) = compose_chain(camera, chain, time);
        let start = final_world.apply(line.start.vec2_at(time).unwrap_or(Vec2::ZERO));
        let end = final_world.apply(line.end.vec2_at(time).unwrap_or(Vec2::ZERO));
        let delta = end - start;
        let length = delta.length().max(f64::EPSILON);
        let thickness = line.thickness.scalar_at(time).unwrap_or(1.0);
        position.add(time, start);
        scale.add(
            time,
            Vec2::new(length / line.bitmap_size.x.max(1.0), thickness),
        );
        rotation.add(time, delta.y.atan2(delta.x));
        opacity.add(time, final_opacity);
        color.add(time, final_color);
    }

    options.reducers().reduce(
        &mut position,
        &mut scale,
        &mut rotation,
        &mut opacity,
        &mut color,
    );

    ResolvedChannels2d {
        texture_path: line.texture_path.clone(),
        origin: line.origin,
        layer,
        additive: false,
        flip_h: false,
        position,
        scale,
        rotation,
        opacity,
        color,
        extra_commands: Vec::new(),
        time_range: (
            times.first().copied().unwrap_or(0.0),
            times.last().copied().unwrap_or(0.0),
        ),
    }
}

#[allow(clippy::too_many_arguments)]
fn triangle_sprite(
    texture_path: &str,
    origin: OsbOrigin,
    layer: OsbLayer,
    flip_h: bool,
    position: KeyframedValue<Vec2>,
    scale: KeyframedValue<Vec2>,
    rotation: KeyframedValue<f64>,
    opacity: KeyframedValue<f64>,
    color: KeyframedValue<Color4>,
    options: &Scene2dOptions,
    times: &[f64],
) -> ResolvedChannels2d {
    let mut position = position;
    let mut scale = scale;
    let mut rotation = rotation;
    let mut opacity = opacity;
    let mut color = color;
    options.reducers().reduce(
        &mut position,
        &mut scale,
        &mut rotation,
        &mut opacity,
        &mut color,
    );
    ResolvedChannels2d {
        texture_path: texture_path.to_string(),
        origin,
        layer,
        additive: false,
        flip_h,
        position,
        scale,
        rotation,
        opacity,
        color,
        extra_commands: Vec::new(),
        time_range: (
            times.first().copied().unwrap_or(0.0),
            times.last().copied().unwrap_or(0.0),
        ),
    }
}

fn resolve_triangle(
    camera: &Camera2d,
    chain: &[&dyn Object2d],
    triangle: &Triangle2d,
    layer: OsbLayer,
    times: &[f64],
    options: &Scene2dOptions,
) -> Vec<ResolvedChannels2d> {
    let mut left_position = KeyframedValue::new();
    let mut left_scale = KeyframedValue::new();
    let mut right_position = KeyframedValue::new();
    let mut right_scale = KeyframedValue::new();
    let mut rotation = KeyframedValue::new();
    let mut opacity = KeyframedValue::new();
    let mut color = KeyframedValue::new();

    for &time in times {
        let (world, final_opacity, final_color) = compose_chain(camera, chain, time);
        let points = triangle
            .points
            .clone()
            .map(|channel| world.apply(channel.vec2_at(time).unwrap_or(Vec2::ZERO)));
        let base = points[2] - points[0];
        let base_len = base.length();
        let dir = if base_len > f64::EPSILON {
            Vec2::new(base.x / base_len, base.y / base_len)
        } else {
            Vec2::new(1.0, 0.0)
        };
        let to_apex = points[1] - points[0];
        let dot = dir.x * to_apex.x + dir.y * to_apex.y;
        let foot = Vec2::new(points[0].x + dir.x * dot, points[0].y + dir.y * dot);
        let apex_h = (points[1] - foot).length();
        let rot = base.y.atan2(base.x);
        let bitmap = Vec2::new(
            triangle.bitmap_size.x.max(1.0),
            triangle.bitmap_size.y.max(1.0),
        );
        left_position.add(time, foot);
        left_scale.add(
            time,
            Vec2::new((base_len - dot) / bitmap.x, apex_h / bitmap.y),
        );
        right_position.add(time, foot);
        right_scale.add(time, Vec2::new(dot / bitmap.x, apex_h / bitmap.y));
        rotation.add(time, rot);
        opacity.add(time, final_opacity);
        color.add(time, final_color);
    }

    vec![
        triangle_sprite(
            &triangle.texture_path,
            triangle.origin,
            layer,
            false,
            left_position,
            left_scale,
            rotation.clone(),
            opacity.clone(),
            color.clone(),
            options,
            times,
        ),
        triangle_sprite(
            &triangle.texture_path,
            triangle.origin,
            layer,
            true,
            right_position,
            right_scale,
            rotation,
            opacity,
            color,
            options,
            times,
        ),
    ]
}

#[derive(Clone, Copy)]
struct ProjectedPart {
    position: Vec2,
    scale: Vec2,
    rotation: f64,
}

fn project_triangle(points: [Vec2; 3], bitmap: Vec2) -> [ProjectedPart; 2] {
    let base = points[2] - points[0];
    let base_len = base.length();
    let dir = if base_len > f64::EPSILON {
        Vec2::new(base.x / base_len, base.y / base_len)
    } else {
        Vec2::new(1.0, 0.0)
    };
    let to_apex = points[1] - points[0];
    let dot = dir.x * to_apex.x + dir.y * to_apex.y;
    let foot = Vec2::new(points[0].x + dir.x * dot, points[0].y + dir.y * dot);
    let apex_h = (points[1] - foot).length();
    let rotation = base.y.atan2(base.x);
    let bitmap = Vec2::new(bitmap.x.max(1.0), bitmap.y.max(1.0));
    [
        ProjectedPart {
            position: foot,
            scale: Vec2::new((base_len - dot) / bitmap.x, apex_h / bitmap.y),
            rotation,
        },
        ProjectedPart {
            position: foot,
            scale: Vec2::new(dot / bitmap.x, apex_h / bitmap.y),
            rotation,
        },
    ]
}

fn project_quad(points: [Vec2; 4], bitmap: Vec2) -> ProjectedPart {
    let a = points[1] - points[0];
    let b = points[3] - points[0];
    let bitmap = Vec2::new(bitmap.x.max(1.0), bitmap.y.max(1.0));
    ProjectedPart {
        position: points[0],
        scale: Vec2::new(a.length() / bitmap.x, b.length() / bitmap.y),
        rotation: a.y.atan2(a.x),
    }
}

struct MeshPart {
    texture_path: String,
    flip_h: bool,
    position: KeyframedValue<Vec2>,
    scale: KeyframedValue<Vec2>,
    rotation: KeyframedValue<f64>,
    opacity: KeyframedValue<f64>,
    color: KeyframedValue<Color4>,
}

fn resolve_mesh(
    camera: &Camera2d,
    chain: &[&dyn Object2d],
    mesh: &Mesh2d,
    layer: OsbLayer,
    times: &[f64],
    options: &Scene2dOptions,
) -> Vec<ResolvedChannels2d> {
    let mut parts: Vec<MeshPart> = Vec::new();
    for face in &mesh.faces {
        let texture_path = face
            .material
            .as_ref()
            .and_then(|name| mesh.materials.get(name))
            .cloned()
            .unwrap_or_else(|| mesh.texture_path.clone());
        match face.indices.len() {
            3 => {
                for flip_h in [false, true] {
                    parts.push(MeshPart {
                        texture_path: texture_path.clone(),
                        flip_h,
                        position: KeyframedValue::new(),
                        scale: KeyframedValue::new(),
                        rotation: KeyframedValue::new(),
                        opacity: KeyframedValue::new(),
                        color: KeyframedValue::new(),
                    });
                }
            }
            4.. => parts.push(MeshPart {
                texture_path,
                flip_h: false,
                position: KeyframedValue::new(),
                scale: KeyframedValue::new(),
                rotation: KeyframedValue::new(),
                opacity: KeyframedValue::new(),
                color: KeyframedValue::new(),
            }),
            _ => {}
        }
    }

    for &time in times {
        let (world, final_opacity, final_color) = compose_chain(camera, chain, time);
        let mut cursor = 0;
        for face in &mesh.faces {
            let points: Vec<Vec2> = face
                .indices
                .iter()
                .filter_map(|index| mesh.vertices.get(*index as usize))
                .map(|point| world.apply(*point))
                .collect();
            let projected: Vec<ProjectedPart> = match points.len() {
                3 => project_triangle([points[0], points[1], points[2]], mesh.bitmap_size).to_vec(),
                4.. => vec![project_quad(
                    [points[0], points[1], points[2], points[3]],
                    mesh.bitmap_size,
                )],
                _ => Vec::new(),
            };
            for part in projected {
                let target = &mut parts[cursor];
                target.position.add(time, part.position);
                target.scale.add(time, part.scale);
                target.rotation.add(time, part.rotation);
                target.opacity.add(time, final_opacity);
                target.color.add(time, final_color);
                cursor += 1;
            }
        }
    }

    parts
        .into_iter()
        .map(|part| {
            triangle_sprite(
                &part.texture_path,
                mesh.origin,
                layer,
                part.flip_h,
                part.position,
                part.scale,
                part.rotation,
                part.opacity,
                part.color,
                options,
                times,
            )
        })
        .collect()
}

/// The local affine of an object at `time` (a node's channels + timeline).
fn local_of(object: &dyn Object2d, time: f64) -> Affine2 {
    let base = Affine2::translation(object.position_at(time))
        .mul(&Affine2::rotation(object.rotation_at(time)))
        .mul(&Affine2::scaling(object.scale_at(time)))
        .mul(&Affine2::translation(-object.anchor_at(time)));
    match object.node() {
        Some(node) => match &node.timeline {
            Some(timeline) => base.mul(&timeline.local_at(time)),
            None => base,
        },
        None => base,
    }
}

/// Flattens a resolved channel set into `.osb`-compatible commands.
/// One axis of a vector channel, keeping each keyframe's easing.
fn axis_channel(value: &KeyframedValue<Vec2>, pick: fn(Vec2) -> f64) -> Channel {
    Channel::Scalar(KeyframedValue::from_keyframes(
        value
            .keyframes()
            .iter()
            .map(|key| Keyframe {
                time: key.time,
                value: pick(key.value),
                easing: key.easing,
            })
            .collect(),
    ))
}

/// A position channel as `move` commands, or as `moveX`/`moveY` commands plus
/// one instant command holding the constant axis.
fn position_commands(position: &KeyframedValue<Vec2>) -> Vec<KindedCommand> {
    let Some(first) = position.keyframes().first() else {
        return Vec::new();
    };
    let (kind, pick, held_kind, held): (CommandType, fn(Vec2) -> f64, CommandType, f64) =
        match position_axes(position) {
            PositionAxes::Both => {
                return apply_command_channel(
                    &[],
                    CommandType::Move,
                    &Channel::Vector2(position.clone()),
                );
            }
            PositionAxes::X => (
                CommandType::MoveX,
                |v| v.x,
                CommandType::MoveY,
                first.value.y,
            ),
            PositionAxes::Y => (
                CommandType::MoveY,
                |v| v.y,
                CommandType::MoveX,
                first.value.x,
            ),
        };
    let mut commands = apply_command_channel(&[], kind, &axis_channel(position, pick));
    commands.push((
        held_kind,
        super::Command::new(
            first.time,
            first.time,
            OsbEasing::None,
            super::CommandValue::Scalar(held),
            super::CommandValue::Scalar(held),
        ),
    ));
    commands
}

/// A scale channel as `scale` commands when uniform, else `scaleVec` commands.
fn scale_commands(scale: &KeyframedValue<Vec2>) -> Vec<KindedCommand> {
    if is_uniform(scale) {
        apply_command_channel(&[], CommandType::Scale, &axis_channel(scale, |v| v.x))
    } else {
        apply_command_channel(&[], CommandType::ScaleVec, &Channel::Vector2(scale.clone()))
    }
}

pub fn channels_to_resolved_sprite(resolved: &ResolvedChannels2d) -> ResolvedSprite2d {
    let mut commands: Vec<KindedCommand> = Vec::new();
    commands.extend(position_commands(&resolved.position));
    commands.extend(scale_commands(&resolved.scale));
    commands.extend(apply_command_channel(
        &[],
        CommandType::Rotate,
        &Channel::Scalar(resolved.rotation.clone()),
    ));
    commands.extend(apply_command_channel(
        &[],
        CommandType::Fade,
        &Channel::Scalar(resolved.opacity.clone()),
    ));
    commands.extend(apply_command_channel(
        &[],
        CommandType::Color,
        &Channel::Color(resolved.color.clone()),
    ));
    commands.extend(resolved.extra_commands.iter().copied());
    commands.sort_by(|a, b| a.1.start_time.total_cmp(&b.1.start_time));
    ResolvedSprite2d {
        texture_path: resolved.texture_path.clone(),
        origin: resolved.origin,
        layer: resolved.layer,
        additive: resolved.additive,
        flip_h: resolved.flip_h,
        commands,
        time_range: resolved.time_range,
    }
}

/// A 2D affine transform: a 2x2 matrix `m` (column-major: `[m00, m01, m10, m11]`)
/// plus a translation `t`. `apply(p) = m * p + t`.
#[derive(Debug, Clone, Copy)]
pub struct Affine2 {
    m: [f64; 4],
    t: Vec2,
}

impl Affine2 {
    fn translation(t: Vec2) -> Self {
        Affine2 {
            m: [1.0, 0.0, 0.0, 1.0],
            t,
        }
    }

    fn rotation(theta: f64) -> Self {
        let (sin, cos) = theta.sin_cos();
        Affine2 {
            m: [cos, -sin, sin, cos],
            t: Vec2::ZERO,
        }
    }

    fn scaling(scale: Vec2) -> Self {
        Affine2 {
            m: [scale.x, 0.0, 0.0, scale.y],
            t: Vec2::ZERO,
        }
    }

    /// `self ∘ other` (apply `other` first, then `self`).
    fn mul(self, other: &Affine2) -> Self {
        let a = self.m;
        let b = other.m;
        let m = [
            a[0] * b[0] + a[1] * b[2],
            a[0] * b[1] + a[1] * b[3],
            a[2] * b[0] + a[3] * b[2],
            a[2] * b[1] + a[3] * b[3],
        ];
        let t = Vec2::new(
            a[0] * other.t.x + a[1] * other.t.y + self.t.x,
            a[2] * other.t.x + a[3] * other.t.y + self.t.y,
        );
        Affine2 { m, t }
    }

    fn apply(&self, point: Vec2) -> Vec2 {
        Vec2::new(
            self.m[0] * point.x + self.m[1] * point.y + self.t.x,
            self.m[2] * point.x + self.m[3] * point.y + self.t.y,
        )
    }
}

/// Decomposes a 2x2 matrix into `(rotation, scale)`, anchoring on the longer
/// projected axis and dropping any residual shear.
fn decompose(m: [f64; 4]) -> (f64, Vec2) {
    let column_x = Vec2::new(m[0], m[2]);
    let column_y = Vec2::new(m[1], m[3]);
    let len_x = column_x.length();
    let len_y = column_y.length();
    let determinant = m[0] * m[3] - m[1] * m[2];
    if len_x >= len_y && len_x > 1e-12 {
        let rotation = column_x.y.atan2(column_x.x);
        (rotation, Vec2::new(len_x, determinant / len_x))
    } else if len_y > 1e-12 {
        let rotation = column_y.y.atan2(column_y.x) - std::f64::consts::FRAC_PI_2;
        (rotation, Vec2::new(determinant / len_y, len_y))
    } else {
        (0.0, Vec2::new(len_x, len_y))
    }
}

/// Component-wise color multiply (inherited tint).
fn multiply_color(a: Color4, b: Color4) -> Color4 {
    Color4::new(a.r * b.r, a.g * b.g, a.b * b.b, a.a * b.a)
}

fn constant_scalar(value: f64) -> Channel {
    let mut kv = KeyframedValue::new();
    kv.add(0.0, value);
    Channel::Scalar(kv)
}

fn constant_vec2(value: Vec2) -> Channel {
    let mut kv = KeyframedValue::new();
    kv.add(0.0, value);
    Channel::Vector2(kv)
}

fn constant_color(value: Color4) -> Channel {
    let mut kv = KeyframedValue::new();
    kv.add(0.0, value);
    Channel::Color(kv)
}

#[cfg(test)]
mod tests {
    use super::*;

    fn ramp_position(from: Vec2, to: Vec2, end: f64) -> Channel {
        let mut kv = KeyframedValue::new();
        kv.add(0.0, from);
        kv.add(end, to);
        Channel::Vector2(kv)
    }

    /// The position at `time` from `move` or split `moveX`/`moveY` commands.
    fn sample_move(commands: &[KindedCommand], time: f64) -> Vec2 {
        let at = |kind: CommandType| {
            let matching: Vec<&crate::storyboarding::Command> = commands
                .iter()
                .filter(|(command_kind, _)| *command_kind == kind)
                .map(|(_, command)| command)
                .collect();
            matching
                .iter()
                .rev()
                .find(|command| command.start_time <= time)
                .or(matching.first())
                .map(|command| command.value_at(time))
        };
        if let Some(value) = at(CommandType::Move) {
            return value.as_vec2();
        }
        Vec2::new(
            at(CommandType::MoveX).expect("a move command").as_scalar(),
            at(CommandType::MoveY).expect("a move command").as_scalar(),
        )
    }

    fn sprite_with_position(texture: &str, from: Vec2, to: Vec2, end: f64) -> Box<dyn Object2d> {
        let mut sprite = Sprite2d::new(texture, OsbOrigin::Centre);
        sprite.node.position = ramp_position(from, to, end);
        Box::new(sprite)
    }

    #[test]
    fn bulk_add_children_appends_in_order() {
        let mut root = Node2d::new("root");
        root.add_children(vec![
            Box::new(Node2d::new("first")) as Box<dyn Object2d>,
            Box::new(Node2d::new("second")) as Box<dyn Object2d>,
        ]);
        assert_eq!(root.children.len(), 2);
        assert_eq!(root.children[0].name(), "first");
        assert_eq!(root.children[1].name(), "second");
    }

    #[test]
    fn a_leaf_sprite_resolves_to_move_scale_and_fade() {
        let mut root = Node2d::default();
        root.add(sprite_with_position(
            "sb/dot.png",
            Vec2::ZERO,
            Vec2::new(100.0, 0.0),
            100.0,
        ));
        let scene = Scene2d::from_root(root);
        let resolved = scene.resolve(&Scene2dOptions::default());
        assert_eq!(resolved.len(), 1);
        let start = sample_move(&resolved[0].commands, 0.0);
        let end = sample_move(&resolved[0].commands, 100.0);
        assert!((end.x - 100.0).abs() < 1e-6, "end = {end:?}");
        assert!(start.x.abs() < 1e-6);
    }

    #[test]
    fn a_parent_translate_cascades_into_children() {
        let mut root = Node2d::new("root");
        root.position = ramp_position(Vec2::ZERO, Vec2::new(0.0, 50.0), 100.0);
        root.add(sprite_with_position(
            "sb/dot.png",
            Vec2::ZERO,
            Vec2::new(100.0, 0.0),
            100.0,
        ));

        let scene = Scene2d::from_root(root);
        let resolved = scene.resolve(&Scene2dOptions::default());
        let end = sample_move(&resolved[0].commands, 100.0);
        // Child moves +100x locally; the parent adds +50y.
        assert!((end.x - 100.0).abs() < 1e-4, "end = {end:?}");
        assert!((end.y - 50.0).abs() < 1e-4, "end = {end:?}");
    }

    #[test]
    fn parent_scale_composes_into_child_scale() {
        let mut root = Node2d::new("root");
        {
            let mut kv = KeyframedValue::new();
            kv.add(0.0, Vec2::new(1.0, 1.0));
            kv.add(100.0, Vec2::new(2.0, 2.0));
            root.scale = Channel::Vector2(kv);
        }
        root.add(Box::new(Sprite2d::new("sb/dot.png", OsbOrigin::Centre)));
        let scene = Scene2d::from_root(root);
        let resolved = scene.resolve(&Scene2dOptions::default());
        let command = resolved[0]
            .commands
            .iter()
            .find(|(kind, _)| *kind == CommandType::Scale)
            .map(|(_, command)| command)
            .unwrap();
        assert!((command.value_at(100.0).as_scalar() - 2.0).abs() < 1e-4);
    }

    #[test]
    fn top_down_control_reaches_every_descendant() {
        let mut root = Node2d::new("root");
        root.add(Box::new(Sprite2d::new("sb/a.png", OsbOrigin::Centre)));
        let mut child = Node2d::new("child");
        child.add(Box::new(Sprite2d::new("sb/b.png", OsbOrigin::Centre)));
        root.add(Box::new(child));
        // Translating the root shifts both leaves' resolved positions.
        root.translate(Vec2::new(20.0, 10.0));
        let scene = Scene2d::from_root(root);
        let resolved = scene.resolve(&Scene2dOptions::default());
        assert_eq!(resolved.len(), 2);
        for sprite in &resolved {
            let start = sample_move(&sprite.commands, 0.0);
            assert!((start.x - 20.0).abs() < 1e-6);
            assert!((start.y - 10.0).abs() < 1e-6);
        }
    }

    #[test]
    fn flatten_collapses_the_whole_scene() {
        let mut root = Node2d::default();
        root.add(sprite_with_position(
            "sb/dot.png",
            Vec2::ZERO,
            Vec2::new(100.0, 0.0),
            100.0,
        ));
        root.flatten(None, FlattenMode::Last);
        let scene = Scene2d::from_root(root);
        let resolved = scene.resolve(&Scene2dOptions::default());
        let moves = resolved[0]
            .commands
            .iter()
            .filter(|(kind, _)| *kind == CommandType::Move)
            .count();
        assert_eq!(moves, 1);
    }

    fn ramp_timeline(from: Vec2, to: Vec2, end: f64) -> Timeline {
        let mut timeline = Timeline::new();
        timeline.add(ramp_position(from, to, end), 0.0);
        timeline
    }

    #[test]
    fn a_node_timeline_composes_an_extra_local_transform() {
        let mut root = Node2d {
            position: ramp_position(Vec2::ZERO, Vec2::new(50.0, 0.0), 100.0),
            ..Node2d::default()
        };
        let mut timeline = TransformTimeline2d::new();
        timeline.position = ramp_timeline(Vec2::ZERO, Vec2::new(30.0, 0.0), 100.0);
        root.timeline = Some(timeline);
        root.add(Box::new(Sprite2d::new("sb/dot.png", OsbOrigin::Centre)));

        let scene = Scene2d::from_root(root);
        let resolved = scene.resolve(&Scene2dOptions::default());
        // The node moves +50 and its timeline adds +30 in the node's local space.
        let end = sample_move(&resolved[0].commands, 100.0);
        assert!((end.x - 80.0).abs() < 1e-4, "end = {end:?}");
    }

    #[test]
    fn node_in_and_out_points_clip_the_sampled_range() {
        let mut root = Node2d {
            position: ramp_position(Vec2::ZERO, Vec2::new(100.0, 0.0), 100.0),
            active_spans: vec![ActiveSpan::new(Some(25.0), None)],
            ..Node2d::default()
        };
        let mut child = Sprite2d::new("sb/dot.png", OsbOrigin::Centre);
        child.node.active_spans = vec![ActiveSpan::new(None, Some(75.0))];
        root.add(Box::new(child));
        let scene = Scene2d::from_root(root);
        let resolved = scene.resolve(&Scene2dOptions::default());
        let start = resolved[0]
            .commands
            .iter()
            .map(|(_, command)| command.start_time)
            .fold(f64::INFINITY, f64::min);
        let end = resolved[0]
            .commands
            .iter()
            .map(|(_, command)| command.end_time)
            .fold(f64::NEG_INFINITY, f64::max);
        assert_eq!((start, end), (25.0, 75.0));
        // The cut keeps the motion: the position at the in point is the ramp's.
        assert!((sample_move(&resolved[0].commands, 25.0).x - 25.0).abs() < 1e-3);
    }

    #[test]
    fn several_node_spans_resolve_to_one_sprite_each() {
        let mut root = Node2d {
            position: ramp_position(Vec2::ZERO, Vec2::new(100.0, 0.0), 100.0),
            active_spans: vec![
                ActiveSpan::between(60.0, 90.0),
                ActiveSpan::between(10.0, 30.0),
            ],
            ..Node2d::default()
        };
        root.add(Box::new(Sprite2d::new("sb/dot.png", OsbOrigin::Centre)));
        let resolved = Scene2d::from_root(root).resolve(&Scene2dOptions::default());
        let ranges: Vec<(f64, f64)> = resolved
            .iter()
            .map(|sprite| {
                let start = sprite
                    .commands
                    .iter()
                    .map(|(_, c)| c.start_time)
                    .fold(f64::INFINITY, f64::min);
                let end = sprite
                    .commands
                    .iter()
                    .map(|(_, c)| c.end_time)
                    .fold(f64::NEG_INFINITY, f64::max);
                (start, end)
            })
            .collect();
        assert_eq!(ranges, vec![(10.0, 30.0), (60.0, 90.0)]);
    }

    #[test]
    fn a_line_leaf_resolves_to_a_stretched_sprite() {
        let mut line = Line2d::new("sb/line.png", OsbOrigin::CentreLeft);
        line.start = constant_vec2(Vec2::new(10.0, 20.0));
        line.end = constant_vec2(Vec2::new(110.0, 20.0));
        line.thickness = constant_scalar(4.0);
        line.bitmap_size = Vec2::new(100.0, 100.0);

        let mut root = Node2d::default();
        root.add(Box::new(line));
        let scene = Scene2d::from_root(root);
        let resolved = scene.resolve(&Scene2dOptions::default());
        assert_eq!(resolved.len(), 1);
        assert_eq!(resolved[0].texture_path, "sb/line.png");
        assert_eq!(resolved[0].origin, OsbOrigin::CentreLeft);
        let start = sample_move(&resolved[0].commands, 0.0);
        assert!((start.x - 10.0).abs() < 1e-6);
        assert!((start.y - 20.0).abs() < 1e-6);
        let scale = resolved[0]
            .commands
            .iter()
            .find(|(kind, _)| *kind == CommandType::ScaleVec)
            .map(|(_, command)| command.value_at(0.0).as_vec2())
            .expect("a scale command");
        assert!((scale.x - 1.0).abs() < 1e-6);
        assert!((scale.y - 4.0).abs() < 1e-6);
    }

    #[test]
    fn a_triangle_leaf_resolves_to_two_filled_sprites() {
        let mut triangle = Triangle2d::new("sb/tri.png", OsbOrigin::TopLeft);
        triangle.points = [
            constant_vec2(Vec2::new(0.0, 0.0)),
            constant_vec2(Vec2::new(100.0, 0.0)),
            constant_vec2(Vec2::new(0.0, 100.0)),
        ];
        triangle.bitmap_size = Vec2::new(100.0, 100.0);

        let mut root = Node2d::default();
        root.add(Box::new(triangle));
        let scene = Scene2d::from_root(root);
        let resolved = scene.resolve(&Scene2dOptions::default());
        assert_eq!(resolved.len(), 2);
        assert!(resolved
            .iter()
            .all(|sprite| sprite.texture_path == "sb/tri.png"));
        assert!(resolved.iter().any(|sprite| sprite.flip_h));
        assert!(resolved.iter().any(|sprite| !sprite.flip_h));
    }

    #[test]
    fn a_mesh_leaf_resolves_per_face() {
        let mut mesh = Mesh2d::new();
        mesh.texture_path = "sb/mesh.png".to_string();
        mesh.bitmap_size = Vec2::new(100.0, 100.0);
        mesh.vertices = vec![
            Vec2::new(0.0, 0.0),
            Vec2::new(100.0, 0.0),
            Vec2::new(0.0, 100.0),
            Vec2::new(100.0, 100.0),
        ];
        mesh.faces = vec![
            MeshFace2d {
                indices: vec![0, 1, 2],
                material: None,
            },
            MeshFace2d {
                indices: vec![1, 3, 2, 0],
                material: None,
            },
        ];

        let mut root = Node2d::default();
        root.add(Box::new(mesh));
        let scene = Scene2d::from_root(root);
        let resolved = scene.resolve(&Scene2dOptions::default());
        assert_eq!(resolved.len(), 3);
        assert!(resolved
            .iter()
            .all(|sprite| sprite.texture_path == "sb/mesh.png"));
    }

    #[test]
    fn a_node_timeline_multiplies_opacity() {
        let mut root = Node2d::default();
        root.set_opacity(0.5);
        let mut timeline = TransformTimeline2d::new();
        let mut opacity = KeyframedValue::new();
        opacity.add(0.0, 0.5);
        timeline.opacity.add(Channel::Scalar(opacity), 0.0);
        root.timeline = Some(timeline);
        root.add(Box::new(Sprite2d::new("sb/dot.png", OsbOrigin::Centre)));

        let scene = Scene2d::from_root(root);
        let resolved = scene.resolve(&Scene2dOptions::default());
        let fade = resolved[0]
            .commands
            .iter()
            .find(|(kind, _)| *kind == CommandType::Fade)
            .map(|(_, command)| command)
            .expect("a fade command");
        assert!((fade.value_at(0.0).as_scalar() - 0.25).abs() < 1e-6);
    }
}
