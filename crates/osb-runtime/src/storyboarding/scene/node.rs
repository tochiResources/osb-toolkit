#[allow(unused_imports)]
use super::*;
use crate::storyboarding::{select_fallback, ActiveFallback, FallbackKind, SpriteFallback};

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
    /// Whether depth-of-field fallbacks are disabled for this node.
    pub dof_disabled: bool,
    /// Whether level-of-detail fallbacks are disabled for this node.
    pub lod_disabled: bool,
    /// The active depth-of-field level used to select fallbacks.
    pub dof_level: usize,
    /// The active level-of-detail level used to select fallbacks.
    pub lod_level: usize,
    /// Depth-of-field fallback textures, ordered by level.
    pub dof_sprites: Vec<SpriteFallback>,
    /// Level-of-detail fallback textures, ordered by level.
    pub lod_sprites: Vec<SpriteFallback>,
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
            dof_disabled: false,
            lod_disabled: false,
            dof_level: 0,
            lod_level: 0,
            dof_sprites: Vec::new(),
            lod_sprites: Vec::new(),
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

    /// The active DOF fallback for this node's configured level.
    pub fn dof_fallback(&self) -> Option<&SpriteFallback> {
        if self.dof_disabled {
            return None;
        }
        select_fallback(&self.dof_sprites, self.dof_level)
    }

    /// The active LOD fallback for this node's configured level.
    pub fn lod_fallback(&self) -> Option<&SpriteFallback> {
        if self.lod_disabled {
            return None;
        }
        select_fallback(&self.lod_sprites, self.lod_level)
    }

    /// The active fallback for explicit sampled levels (DOF wins over LOD).
    pub fn fallback_for_levels(
        &self,
        dof_level: usize,
        lod_level: usize,
    ) -> Option<ActiveFallback<'_>> {
        if !self.dof_disabled {
            if let Some(sprite) = select_fallback(&self.dof_sprites, dof_level) {
                return Some(ActiveFallback {
                    kind: FallbackKind::Dof,
                    sprite,
                });
            }
        }
        if !self.lod_disabled {
            if let Some(sprite) = select_fallback(&self.lod_sprites, lod_level) {
                return Some(ActiveFallback {
                    kind: FallbackKind::Lod,
                    sprite,
                });
            }
        }
        None
    }

    /// The active fallback using this node's configured levels.
    pub fn active_fallback(&self) -> Option<ActiveFallback<'_>> {
        self.fallback_for_levels(self.dof_level, self.lod_level)
    }

    /// The texture path drawn by this node: the active fallback texture, or
    /// `base` when no fallback applies.
    pub fn active_texture_path<'a>(&'a self, base: &'a str) -> &'a str {
        self.active_fallback()
            .map(|active| active.sprite.texture_path.as_str())
            .filter(|path| !path.is_empty())
            .unwrap_or(base)
    }

    /// The opacity multiplier of the active fallback (1.0 when none applies).
    pub fn active_fallback_opacity(&self) -> f64 {
        self.active_fallback()
            .map(|active| crate::storyboarding::fallback_opacity(active.sprite))
            .filter(|value| value.is_finite())
            .unwrap_or(1.0)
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
