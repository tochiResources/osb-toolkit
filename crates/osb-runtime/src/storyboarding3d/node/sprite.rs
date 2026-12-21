#[allow(unused_imports)]
use super::*;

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

    pub(super) fn leaf_meta(&self, sprite_path: &str) -> LeafMeta {
        LeafMeta {
            sprite_path: sprite_path.to_string(),
            origin: self.origin,
            osb_layer: self.node.layer,
            additive: self.additive,
            flip_h: false,
            activity: Activity::Always,
        }
    }

    /// Projects the sprite (and its animation frames) at `time`.
    pub(super) fn sprite_state(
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
        let extent = (camera.far_clip - camera.near_clip).max(1e-6);
        let camera_lod = if screen.w > 0.0 {
            crate::storyboarding3d::lod_at_distance(screen.w, extent).level
        } else {
            0
        };
        let lod_level = if self.node.lod_level > 0 {
            self.node.lod_level
        } else {
            camera_lod
        };
        let dof_level = if self.node.dof_level > 0 {
            self.node.dof_level
        } else if camera.dof_range > 0.0 && camera.dof_max_blur > 0.0 && dof.blur_px > 1e-6 {
            let t = (dof.blur_px / camera.dof_max_blur).clamp(0.0, 1.0);
            ((t * 4.0).ceil() as usize).clamp(1, 4)
        } else {
            0
        };
        let fallback = self.node.fallback_for_levels(dof_level, lod_level);
        let mut fallback_texture = String::new();
        if let Some(active) = fallback {
            if !active.sprite.texture_path.is_empty() {
                fallback_texture = active.sprite.texture_path.clone();
                opacity *= crate::storyboarding::fallback_opacity(active.sprite);
            }
        }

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
            texture_path: fallback_texture,
        }
    }
}

impl Object3d for Sprite3d {
    fn base_node(&self) -> &Node3d {
        &self.node
    }
    fn base_node_mut(&mut self) -> &mut Node3d {
        &mut self.node
    }
    fn clone_box(&self) -> Box<dyn Object3d> {
        Box::new(self.clone())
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
                let mut frame_state = base.clone();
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
