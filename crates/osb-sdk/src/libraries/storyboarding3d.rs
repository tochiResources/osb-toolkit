//! The 3D storyboard library: a sibling that reuses the whole
//! [`storyboarding`](super::storyboarding) surface and adds the motion-graphics
//! helpers, so the 3D API is exposed alongside `Storyboarding`.

use crate::error::Error;
use crate::models::Scene3dInput;

/// `.osu`/`.osb` parsing, re-exported from the storyboarding library.
pub use super::storyboarding::{parse_osb, parse_osu};

/// The motion-graphics keyframe helpers. These now live in the shared
/// [`crate::helpers`] surface so 2D and 3D use the same code; this module is a
/// convenience re-export kept for `Storyboarding3d` continuity.
pub mod helpers {
    /// The shared keyframe channel transforms (2D and 3D; Z is optional).
    pub use crate::helpers::keyframe::*;
    /// The strictly 3D constructors (`orbit`/`spin`/`tumble`/`pathFollow`).
    pub use crate::helpers::scene3d::*;
    /// The shared channel types.
    pub use crate::helpers::{Channel, ChannelKey};
}

/// Bakes a 3D scene into a 2D storyboard (`Scene3d.generate`).
pub fn generate_scene3d(scene: Scene3dInput) -> Result<crate::models::BakedStoryboard, Error> {
    crate::Client::generate_scene3d(scene)
}
