//! World-space configuration shared by cameras, depth-of-field and LODs.
//!
//! A storyboard has one world. Its initial space is deliberately much larger
//! than a scene (default 20x, configurable and clamped to 10x-50x) so 3D
//! cameras, depth-of-field ranges and level-of-detail thresholds are expressed
//! in stable world units rather than per-scene pixels. An explicit world `size`
//! is not capped, and a resolved world space always covers the clip range of
//! every camera hosted by the world: its near clip is never larger than a
//! camera's near clip and its far clip is never smaller than a camera's far
//! clip, so camera clipping cannot produce a world-space black hole.

use crate::math::{Vec2, Vec3};
use crate::storyboarding3d::DofSample;

/// The reference scene extent `(width, height, depth)` in scene units.
pub const SCENE_SPACE_SIZE: (f64, f64, f64) = (
    crate::common::StoryboardField::SIZE_WIDESCREEN.x,
    crate::common::StoryboardField::SIZE_WIDESCREEN.y,
    crate::common::StoryboardField::HEIGHT,
);
/// The default world/scene scale factor.
pub const DEFAULT_WORLD_SCALE: f64 = 20.0;
/// The minimum world/scene scale factor.
pub const MIN_WORLD_SCALE: f64 = 10.0;
/// The maximum world/scene scale factor.
pub const MAX_WORLD_SCALE: f64 = 50.0;
/// The normalized LOD thresholds relative to the world's largest extent.
pub const DEFAULT_LOD_RATIOS: [f64; 4] = [0.1, 0.25, 0.5, 1.0];

/// Configuration overrides for a world space.
#[derive(Debug, Clone, Default, PartialEq)]
pub struct WorldSpaceConfig {
    pub scale: Option<f64>,
    pub size: Option<Vec3>,
    pub near_clip: Option<f64>,
    pub far_clip: Option<f64>,
    pub dof_focus: Option<f64>,
    pub dof_range: Option<f64>,
    pub dof_max_blur: Option<f64>,
    pub lod_distances: Option<Vec<f64>>,
}

/// A resolved world space.
#[derive(Debug, Clone, PartialEq)]
pub struct WorldSpace {
    /// The world extent in world units.
    pub size: Vec3,
    /// The reference scene extent in scene units.
    pub scene_size: Vec3,
    /// The uniform world/scene scale factor.
    pub scale: f64,
    pub near_clip: f64,
    pub far_clip: f64,
    pub dof_focus: f64,
    pub dof_range: f64,
    pub dof_max_blur: f64,
    /// Ascending LOD distance thresholds in world units.
    pub lod_distances: Vec<f64>,
}

/// A selected LOD level for a distance.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct LodSample {
    pub level: usize,
    pub distance: f64,
    pub ratio: f64,
    pub detail_scale: f64,
    pub distance_to_next: Option<f64>,
}

impl Default for WorldSpace {
    fn default() -> Self {
        WorldSpace::from_config(&WorldSpaceConfig::default())
    }
}

impl WorldSpace {
    /// Resolves a configuration into concrete world-space defaults.
    pub fn from_config(config: &WorldSpaceConfig) -> Self {
        let scene_size = Vec3::new(SCENE_SPACE_SIZE.0, SCENE_SPACE_SIZE.1, SCENE_SPACE_SIZE.2);
        let scale = config
            .scale
            .unwrap_or(DEFAULT_WORLD_SCALE)
            .clamp(MIN_WORLD_SCALE, MAX_WORLD_SCALE);
        let size = config
            .size
            .map(|size| Vec3::new(size.x.max(1.0), size.y.max(1.0), size.z.max(1.0)))
            .unwrap_or(Vec3::new(
                scene_size.x * scale,
                scene_size.y * scale,
                scene_size.z * scale,
            ));
        let max_extent = size.x.max(size.y).max(size.z);
        let default_near = (max_extent * 0.0005).max(1.0);
        let default_far = (max_extent * 2.0).max(default_near + 1.0);
        let near_clip = config.near_clip.unwrap_or(default_near).max(1e-6);
        let far_clip = config.far_clip.unwrap_or(default_far).max(near_clip + 1e-6);
        let dof_focus = config.dof_focus.unwrap_or(max_extent * 0.25);
        let dof_range = config.dof_range.unwrap_or(max_extent * 0.1);
        let dof_max_blur = config.dof_max_blur.unwrap_or(8.0);
        let mut lod_distances = config.lod_distances.clone().unwrap_or_else(|| {
            DEFAULT_LOD_RATIOS
                .iter()
                .map(|ratio| max_extent * ratio)
                .collect()
        });
        lod_distances.sort_by(f64::total_cmp);
        WorldSpace {
            size,
            scene_size,
            scale,
            near_clip,
            far_clip,
            dof_focus,
            dof_range,
            dof_max_blur,
            lod_distances,
        }
    }

    /// Expands the resolved clip range so it covers the given camera clips.
    ///
    /// The near clip is lowered to `camera_near` when the camera sees closer
    /// than the world default, and the far clip is raised to `camera_far` when
    /// the camera sees farther than the world default. In other words the
    /// world's visible depth range never clips inside a hosted camera's range.
    pub fn cover_camera_clips(mut self, camera_near: Option<f64>, camera_far: Option<f64>) -> Self {
        if let Some(near) = camera_near.filter(|value| value.is_finite()) {
            self.near_clip = self.near_clip.min(near.max(1e-6));
        }
        if let Some(far) = camera_far.filter(|value| value.is_finite()) {
            self.far_clip = self.far_clip.max(far.max(self.near_clip + 1e-6));
        }
        self
    }

    /// Builds a world space from optional scale/size and explicit overrides.
    pub fn new(scale: Option<f64>, size: Option<Vec3>) -> Self {
        WorldSpace::from_config(&WorldSpaceConfig {
            scale,
            size,
            ..WorldSpaceConfig::default()
        })
    }

    /// The maximum world extent along any axis.
    pub fn max_extent(&self) -> f64 {
        self.size.x.max(self.size.y).max(self.size.z)
    }

    /// The number of LOD levels (the closest level plus one per threshold).
    pub fn lod_levels(&self) -> usize {
        self.lod_distances.len() + 1
    }

    /// Selects the LOD level for a world-space distance.
    pub fn lod_at(&self, distance: f64) -> LodSample {
        let distance = distance.max(0.0);
        let level = self
            .lod_distances
            .iter()
            .filter(|threshold| distance >= **threshold)
            .count();
        let detail_scale = 0.5_f64.powi(level as i32);
        LodSample {
            level,
            distance,
            ratio: distance / self.max_extent().max(1.0),
            detail_scale,
            distance_to_next: self.lod_distances.get(level).copied(),
        }
    }

    /// Samples world-space depth-of-field at a camera distance.
    pub fn dof_at(&self, distance: f64) -> DofSample {
        if self.dof_range <= 0.0 {
            return DofSample {
                opacity: 1.0,
                blur_px: 0.0,
            };
        }
        let t = ((distance - self.dof_focus).abs() / self.dof_range).clamp(0.0, 1.0);
        DofSample {
            opacity: 1.0 - t,
            blur_px: self.dof_max_blur * t,
        }
    }

    /// Scales a scene-space point into world space.
    pub fn scene_to_world(&self, point: Vec3) -> Vec3 {
        Vec3::new(
            point.x * self.scale,
            point.y * self.scale,
            point.z * self.scale,
        )
    }

    /// Scales a world-space point into scene space.
    pub fn world_to_scene(&self, point: Vec3) -> Vec3 {
        let scale = self.scale.max(1e-9);
        Vec3::new(point.x / scale, point.y / scale, point.z / scale)
    }

    /// A 2D viewport extent derived from the world space aspect.
    pub fn viewport(&self) -> Vec2 {
        Vec2::new(self.size.x, self.size.y)
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn default_world_is_much_larger_than_a_scene() {
        let space = WorldSpace::default();
        assert!((space.scale - 20.0).abs() < 1e-9);
        assert!(space.size.x >= space.scene_size.x * 10.0);
        assert!(space.size.x <= space.scene_size.x * 50.0);
        assert!(space.far_clip > space.near_clip);
    }

    #[test]
    fn lod_and_dof_depend_on_world_space() {
        let space = WorldSpace::default();
        let near = space.lod_at(0.0);
        let far = space.lod_at(space.max_extent() * 2.0);
        assert_eq!(near.level, 0);
        assert_eq!(far.level, space.lod_distances.len());
        assert!(far.detail_scale < near.detail_scale);
        let sharp = space.dof_at(space.dof_focus);
        assert_eq!(sharp.opacity, 1.0);
        let blurred = space.dof_at(space.dof_focus + space.dof_range * 2.0);
        assert!(blurred.opacity < 1.0 && blurred.blur_px > 0.0);
    }

    #[test]
    fn scale_is_clamped_to_the_large_world_range() {
        let small = WorldSpace::from_config(&WorldSpaceConfig {
            scale: Some(2.0),
            ..Default::default()
        });
        assert_eq!(small.scale, MIN_WORLD_SCALE);
        let large = WorldSpace::from_config(&WorldSpaceConfig {
            scale: Some(500.0),
            ..Default::default()
        });
        assert_eq!(large.scale, MAX_WORLD_SCALE);
    }

    #[test]
    fn explicit_world_size_has_no_upper_bound() {
        let huge = Vec3::new(1_000_000.0, 2_000_000.0, 3_000_000.0);
        let space = WorldSpace::from_config(&WorldSpaceConfig {
            size: Some(huge),
            ..Default::default()
        });
        assert_eq!(space.size, huge);
        assert_eq!(space.max_extent(), 3_000_000.0);
    }

    #[test]
    fn world_space_clip_range_covers_hosted_camera_clips() {
        let space = WorldSpace::default();
        // An explicit camera that sees much closer and much farther than the
        // world defaults expands the resolved world clip range around it.
        let covered = space
            .clone()
            .cover_camera_clips(Some(0.01), Some(500_000.0));
        assert!(covered.near_clip <= 0.01);
        assert!(covered.far_clip >= 500_000.0);
        assert!(covered.far_clip > covered.near_clip);

        // A tighter explicit world clip range is widened to the camera's range
        // instead of clipping its view.
        let tight = WorldSpace::from_config(&WorldSpaceConfig {
            near_clip: Some(50.0),
            far_clip: Some(100.0),
            ..Default::default()
        })
        .cover_camera_clips(Some(1.0), Some(1000.0));
        assert!(tight.near_clip <= 1.0);
        assert!(tight.far_clip >= 1000.0);

        // Camera clips inside the world default range leave the world defaults
        // unchanged.
        let unchanged = space
            .clone()
            .cover_camera_clips(Some(space.near_clip * 2.0), Some(space.far_clip * 0.5));
        assert_eq!(unchanged.near_clip, space.near_clip);
        assert_eq!(unchanged.far_clip, space.far_clip);
    }
}
