#[allow(unused_imports)]
use super::*;
use crate::storyboarding::{select_fallback, ActiveFallback, FallbackKind, SpriteFallback};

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
    pub orientation: KeyframedValue<Quaternion>,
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
    /// The in/out point pairs the node is active in (see [`ActiveSpan`]): its
    /// sprites are written inside each resolved span, one sprite per span.
    /// Children inherit them.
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
            orientation: KeyframedValue::new(),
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

impl Node3d {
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
    pub fn orientation_at(&self, time: f64) -> Quaternion {
        if !self.orientation.is_empty() {
            return self
                .orientation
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
            .mul(&self.orientation_at(time).to_matrix())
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
    fn base_node(&self) -> &Node3d {
        self
    }
    fn base_node_mut(&mut self) -> &mut Node3d {
        self
    }
    fn clone_box(&self) -> Box<dyn Object3d> {
        Box::new(self.clone())
    }
}
