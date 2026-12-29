//! Storyboard optimization.
//!
//! Operates on the runtime storyboard model with fine-grained options:
//! **redundant (no-op) command removal**, **de-duplication**, **adjacent
//! merging** (when a command's end matches the next command's start, value and
//! easing) and **command splitting** (into `split_threshold`-millisecond
//! pieces). Also provides a lossless `.osb` **exporter** so optimized
//! storyboards round-trip back to `.osb` text.

use std::cmp::Ordering;
use std::collections::HashMap;

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::animations::OsbEasing;
use crate::math::Color4;
use crate::storyboarding::{
    Command, CommandType, CommandValue, Loop, OsbLayer, OsbSprite, ParameterTypeValue, Storyboard,
    Trigger,
};

/// The knobs controlling an optimization pass.
#[derive(Debug, Clone, Copy, PartialEq, Default)]
pub struct OptimizeOptions {
    /// Remove zero-duration commands whose value does not change.
    pub remove_redundant: bool,
    /// Remove commands identical to an earlier command of the same type.
    pub deduplicate: bool,
    /// Merge a command with the next when they are continuous.
    pub merge_adjacent: bool,
    /// Split commands longer than this many milliseconds (into linear pieces).
    pub split_threshold: Option<f64>,
    /// Expand loop groups into repeated top-level commands and remove the loops.
    pub flatten_loops: bool,
    /// Detect consistently repeating command timelines and turn them into loop groups.
    pub detect_loops: bool,
    /// Expand trigger groups into top-level commands and remove the triggers.
    pub flatten_triggers: bool,
    /// Remove sprites identical to an earlier sprite on the same layer.
    pub deduplicate_sprites: bool,
    /// Stable-sort each layer's sprites by their earliest command time.
    pub sort_sprites: bool,
    /// Remove sprites that are never drawn (see [`OsbSprite::is_never_drawn`]).
    pub remove_invisible_sprites: bool,
}

/// The effect of an optimization pass.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OptimizeStats {
    /// The command count before optimizing.
    pub commands_before: usize,
    /// The command count after optimizing.
    pub commands_after: usize,
    /// Commands removed as redundant.
    pub removed: usize,
    /// Commands removed as duplicates.
    pub deduplicated: usize,
    /// Commands merged into a neighbour.
    pub merged: usize,
    /// Extra commands introduced by splitting.
    pub split: usize,
    /// Loop groups flattened into top-level commands.
    pub loops_flattened: usize,
    /// Repeating command runs detected and turned into loop groups.
    pub loops_detected: usize,
    /// Trigger groups flattened into top-level commands.
    pub triggers_flattened: usize,
    /// Sprites removed as duplicates.
    pub sprites_deduplicated: usize,
    /// Sprites reordered by their earliest command time.
    pub sprites_sorted: usize,
    /// Sprites removed because they are never drawn.
    pub sprites_invisible: usize,
}

#[cfg(test)]
mod tests;
#[cfg(test)]
mod tests_export;

mod loops;
pub use loops::*;
mod passes;
pub use passes::*;
mod holds;
pub use holds::*;
mod format;
pub use format::*;
mod export;
pub use export::*;
mod fragment;
pub use fragment::*;
