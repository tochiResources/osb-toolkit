//! Camera-owned depth-of-field and LOD sampling helpers.

use crate::storyboarding3d::DofSample;

/// The normalized LOD thresholds relative to a camera's extent.
pub const DEFAULT_LOD_RATIOS: [f64; 4] = [0.1, 0.25, 0.5, 1.0];

/// A selected LOD level for a distance.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct LodSample {
    pub level: usize,
    pub distance: f64,
    pub ratio: f64,
    pub detail_scale: f64,
    pub distance_to_next: Option<f64>,
}

/// Selects the LOD level for a distance relative to a camera-controlled extent.
pub fn lod_at_distance(distance: f64, extent: f64) -> LodSample {
    let distance = distance.max(0.0);
    let thresholds: Vec<f64> = DEFAULT_LOD_RATIOS
        .iter()
        .map(|ratio| extent.max(1.0) * ratio)
        .collect();
    let level = thresholds
        .iter()
        .filter(|threshold| distance >= **threshold)
        .count();
    let detail_scale = 0.5_f64.powi(level as i32);
    LodSample {
        level,
        distance,
        ratio: distance / extent.max(1.0),
        detail_scale,
        distance_to_next: thresholds.get(level).copied(),
    }
}

/// Samples depth-of-field at a distance for an explicit focus, range and max blur.
pub fn dof_at_distance(distance: f64, focus: f64, range: f64, max_blur: f64) -> DofSample {
    if range <= 0.0 {
        return DofSample {
            opacity: 1.0,
            blur_px: 0.0,
        };
    }
    let t = ((distance - focus).abs() / range).clamp(0.0, 1.0);
    DofSample {
        opacity: 1.0 - t,
        blur_px: max_blur * t,
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn lod_and_dof_use_explicit_camera_parameters() {
        let near = lod_at_distance(0.0, 100.0);
        let far = lod_at_distance(150.0, 100.0);
        assert_eq!(near.level, 0);
        assert!(far.level > near.level);
        assert!(far.detail_scale < near.detail_scale);
        let sharp = dof_at_distance(5.0, 5.0, 2.0, 8.0);
        assert_eq!(sharp.opacity, 1.0);
        let blurred = dof_at_distance(9.0, 5.0, 2.0, 8.0);
        assert!(blurred.opacity < 1.0 && blurred.blur_px > 0.0);
    }
}
