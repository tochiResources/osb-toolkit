//! World-space configuration for mapping scene space into world coordinates.
//!
//! A storyboard has one world. Its initial space is deliberately much larger
//! than a scene (default 20x, configurable and clamped to 10x-50x) so 3D scenes
//! are authored in stable world units rather than per-scene pixels. An explicit
//! world `size` is not capped. Camera clipping, depth-of-field and LOD are
//! controlled by cameras, never by world space.

use crate::math::{Matrix4, Vec2, Vec3};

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

/// Configuration overrides for a world space.
#[derive(Debug, Clone, Default, PartialEq)]
pub struct WorldSpaceConfig {
    pub scale: Option<f64>,
    pub size: Option<Vec3>,
    pub identity: Option<Matrix4>,
    pub matrix: Option<Matrix4>,
}

/// A resolved world space.
#[derive(Debug, Clone, PartialEq)]
pub struct WorldSpace {
    /// The uniform world/scene scale factor.
    pub scale: f64,
    /// The world extent in world units.
    pub size: Vec3,
    /// The world space identity matrix.
    pub identity: Matrix4,
    /// The world space scene-to-world transform matrix.
    pub matrix: Matrix4,
}

impl Default for WorldSpace {
    fn default() -> Self {
        WorldSpace::from_config(&WorldSpaceConfig::default())
    }
}

impl WorldSpace {
    /// Resolves a configuration into concrete world-space values.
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
        let identity = config.identity.unwrap_or_else(Matrix4::identity);
        let matrix = config
            .matrix
            .unwrap_or_else(|| Matrix4::scale(Vec3::new(scale, scale, scale)));
        WorldSpace {
            scale,
            size,
            identity,
            matrix,
        }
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
        assert!(space.size.x >= SCENE_SPACE_SIZE.0 * 10.0);
        assert!(space.size.x <= SCENE_SPACE_SIZE.0 * 50.0);
        assert_eq!(space.identity, Matrix4::identity());
        assert_eq!(
            space.matrix,
            Matrix4::scale(Vec3::new(space.scale, space.scale, space.scale))
        );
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
    fn explicit_identity_and_matrix_are_preserved() {
        let custom = Matrix4::translation(Vec3::new(1.0, 2.0, 3.0));
        let space = WorldSpace::from_config(&WorldSpaceConfig {
            identity: Some(custom),
            matrix: Some(custom),
            ..Default::default()
        });
        assert_eq!(space.identity, custom);
        assert_eq!(space.matrix, custom);
    }
}
