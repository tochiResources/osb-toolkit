//! Depth-of-field and level-of-detail sprite fallbacks.
//!
//! A sprite leaf may carry a base texture and ordered fallback textures keyed
//! by the active DOF/LOD level. When a fallback applies, the sprite is drawn
//! with the fallback texture and its opacity multiplied by the fallback's
//! multiplier; during baking each texture change becomes a texture swap cut.

use serde::{Deserialize, Serialize};

fn default_one() -> f64 {
    1.0
}

/// A DOF/LOD fallback texture entry.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct SpriteFallback {
    /// The fallback texture path.
    #[serde(default)]
    pub texture_path: String,
    /// The minimum level at which the fallback applies.
    #[serde(default)]
    pub level: usize,
    /// The opacity multiplier applied while the fallback is active.
    #[serde(default = "default_one")]
    pub opacity: f64,
}

impl Default for SpriteFallback {
    fn default() -> Self {
        SpriteFallback {
            texture_path: String::new(),
            level: 0,
            opacity: 1.0,
        }
    }
}

/// Which fallback family produced an active fallback.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum FallbackKind {
    /// Depth-of-field fallback.
    Dof,
    /// Level-of-detail fallback.
    Lod,
}

/// The fallback active on a sprite at a sampled level.
#[derive(Debug, Clone, Copy)]
pub struct ActiveFallback<'a> {
    pub kind: FallbackKind,
    pub sprite: &'a SpriteFallback,
}

/// Selects the best fallback for `level`: the highest entry whose level is
/// at most `level`. Entries with an empty texture path are ignored.
pub fn select_fallback(list: &[SpriteFallback], level: usize) -> Option<&SpriteFallback> {
    list.iter()
        .filter(|fallback| !fallback.texture_path.is_empty() && fallback.level <= level)
        .max_by_key(|fallback| fallback.level)
}

/// The clamped opacity multiplier of a fallback entry.
pub fn fallback_opacity(fallback: &SpriteFallback) -> f64 {
    if fallback.opacity.is_finite() {
        fallback.opacity.max(0.0)
    } else {
        1.0
    }
}

/// A hard texture switch at `time` produced while baking DOF/LOD fallbacks.
#[derive(Debug, Clone, PartialEq)]
pub struct TextureSwap {
    /// The time the active texture changes.
    pub time: f64,
    /// The texture path active from `time` on.
    pub texture_path: String,
}
