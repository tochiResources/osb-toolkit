//! The optimization library wire types: the knobs for an optimization
//! pass, the resulting stats, and the optimized `.osb` text. `OptimizeStats`
//! lives in `osb-runtime` (the source of truth) and is re-exported here.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::storyboard::Storyboard;

pub use osb_runtime::optimize::OptimizeStats;

/// Writer/export controls for `.osb` text output.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct ExportSettings {
    /// Emit move coordinates as floats (`false` rounds them to integers).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub use_float_for_move: Option<bool>,
    /// Emit command/sample times as floats (`false` truncates to whole ms).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub use_float_for_time: Option<bool>,
    /// Split sprites whose command count exceeds `commandSplitThreshold`
    /// (default `true`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub optimise_sprites: Option<bool>,
    /// Maximum decimal places for formatted numbers.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub number_precision: Option<u32>,
    /// Optional number format pattern (`F2` or `0.###`-style).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub number_format: Option<String>,
}

impl ExportSettings {
    /// Converts these wire settings into the runtime writer settings, using the
    /// backwards-compatible lossless defaults for omitted fields.
    pub fn to_runtime(&self) -> osb_runtime::optimize::ExportSettings {
        osb_runtime::optimize::ExportSettings {
            use_float_for_move: self.use_float_for_move.unwrap_or(true),
            use_float_for_time: self.use_float_for_time.unwrap_or(true),
            optimise_sprites: self.optimise_sprites.unwrap_or(true),
            number_precision: self.number_precision,
            number_format: self.number_format.clone(),
        }
    }
}

/// An `.osb` optimization request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OptimizeRequest {
    /// The `.osb` storyboard text.
    pub text: String,
    /// The optimization options.
    pub options: OptimizeOptions,
    /// Optional writer/export settings for the optimized `.osb` text.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<ExportSettings>,
}

/// A live-model optimization/export request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OptimizeStoryboardRequest {
    /// The storyboard model (`Generator.storyboard` shape).
    pub storyboard: Storyboard,
    /// The optimization options.
    pub options: OptimizeOptions,
    /// Optional writer/export settings for the optimized `.osb` text.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<ExportSettings>,
}

/// A direct `.osb` export request from raw text.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ExportOsbRequest {
    /// The `.osb` storyboard text to re-export.
    pub text: String,
    /// Optional writer/export settings.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<ExportSettings>,
}

/// A direct `.osb` export request from a storyboard model.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ExportStoryboardRequest {
    /// The storyboard model to export.
    pub storyboard: Storyboard,
    /// Optional writer/export settings.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<ExportSettings>,
}

/// `IO.injectOsuEvents`: write a storyboard's events into a `.osu` file.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct InjectOsuEventsRequest {
    /// The `.osu` file text.
    pub osu: String,
    /// The storyboard whose events are written.
    pub storyboard: Storyboard,
    /// Only the objects on these osu! layers (difficulty-specific layers); every
    /// layer when empty.
    #[serde(default)]
    pub layers: Vec<crate::OsbLayer>,
    /// Optional writer/export settings.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<ExportSettings>,
}

/// The knobs controlling an optimization pass (all default to `false`/none).
#[derive(Debug, Clone, Copy, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OptimizeOptions {
    /// Remove zero-duration commands whose value does not change.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub remove_redundant: Option<bool>,
    /// Remove commands identical to an earlier command of the same type.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub deduplicate: Option<bool>,
    /// Merge a command with the next when they are continuous.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub merge_adjacent: Option<bool>,
    /// Split commands longer than this many milliseconds (into linear pieces).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub split_threshold: Option<f64>,
    /// Expand loop groups into repeated top-level commands.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flatten_loops: Option<bool>,
    /// Expand trigger groups into top-level commands.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flatten_triggers: Option<bool>,
    /// Remove sprites identical to an earlier sprite on the same layer.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub deduplicate_sprites: Option<bool>,
    /// Stable-sort each layer's sprites by their earliest command time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub sort_sprites: Option<bool>,
    /// Remove sprites that are never drawn (always transparent, zero-scaled or
    /// additive black; see `osb.sprite.invisible`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub remove_invisible_sprites: Option<bool>,
}

/// The optimized `.osb` text plus the stats.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OptimizeResult {
    /// The optimized `.osb` storyboard text.
    pub osb: String,
    /// The effect of the pass.
    pub stats: OptimizeStats,
}

/// An `.osu` optimization request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct OptimizeOsuRequest {
    /// The `.osu` beatmap text.
    pub text: String,
}

/// The effect of an `.osu` optimization pass.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OptimizeOsuStats {
    /// Timing points before optimizing.
    pub timing_points_before: usize,
    /// Timing points after optimizing.
    pub timing_points_after: usize,
    /// Duplicate timing points removed.
    pub timing_points_removed: usize,
}

/// The optimized `.osu` text plus the stats.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OptimizeOsuResult {
    /// The optimized `.osu` text.
    pub text: String,
    /// The effect of the pass.
    pub stats: OptimizeOsuStats,
}
