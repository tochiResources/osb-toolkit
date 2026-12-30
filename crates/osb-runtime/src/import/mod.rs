//! Storyboard import planning and After Effects project baking.
//!
//! - [`plan`] turns a storyboard into an [`ImportPlan`]: the layers a host (After
//!   Effects) materializes, with clean command lists, each layer's visibility
//!   window, sprite reuse, the widescreen x shift, the negative-time shift and
//!   one composition per osu! layer ([`structure`]).
//! - [`estimate`] models how long a host takes to materialize a plan.
//! - [`from_ae_project`] bakes an [`AeProject`] into a storyboard: one sprite,
//!   animation or sample per supported layer, commands from its keyframes.

use std::collections::HashMap;

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::after_effects::{AeChannel, AeKeyframe, AeLayer, AeLayerType, AeProject};
use crate::animations::OsbEasing;
use crate::math::{Color4, Vec2};
use crate::storyboarding::{
    Command, CommandType, CommandValue, ExportItemOwned, OsbLayer, OsbLoopType, OsbSample,
    OsbSprite, ParameterType, Storyboard,
};

/// osu!'s widescreen storyboard width.
pub const OSB_WIDTH: f64 = 854.0;
/// osu!'s storyboard height.
pub const OSB_HEIGHT: f64 = 480.0;
/// The 4:3 playfield width storyboard coordinates are authored in.
pub const OSB_PLAYFIELD_WIDTH: f64 = 640.0;

/// The osu! storyboard layers, back (drawn first) to front.
pub const OSB_LAYER_ORDER: [OsbLayer; 5] = [
    OsbLayer::Background,
    OsbLayer::Fail,
    OsbLayer::Pass,
    OsbLayer::Foreground,
    OsbLayer::Overlay,
];

/// Options for [`plan`].
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct ImportPlanOptions {
    /// The composition (base) name; `Storyboard Import` by default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub composition: Option<String>,
    /// The composition width; 854 by default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub width: Option<f64>,
    /// The composition height; 480 by default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub height: Option<f64>,
    /// Prefix each layer name with its storyboard layer (`[Background] bg`).
    pub prefix_layer: bool,
    /// Place the mapset audio so the storyboard can be synced.
    pub include_audio: bool,
    /// The audio path (relative to the mapset), used with `includeAudio`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub audio_path: Option<String>,
    /// Merge layers that share a sprite when their active intervals do not overlap.
    pub reuse_sprites: bool,
    /// Detect consistently repeating commands and turn them into loop groups
    /// before materializing the plan (default `true`).
    pub detect_loops: bool,
    /// Mapset folder used to resolve relative sprite paths and read their
    /// dimensions for default per-layer sampling.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mapset_path: Option<String>,
    /// Explicit sampling mode for every rendered sprite; when unset, each layer
    /// defaults by sprite size (`draft` below 50x50 px, otherwise `bilinear`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub sampling: Option<SamplingMode>,
}

/// Sampling mode for a rendered sprite in After Effects.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum SamplingMode {
    /// Draft quality (nearest-neighbour sampling).
    #[default]
    Draft,
    /// Bilinear filtering (After Effects Best quality).
    Bilinear,
    /// Bicubic filtering (After Effects Best quality).
    Bicubic,
}

impl Default for ImportPlanOptions {
    fn default() -> Self {
        ImportPlanOptions {
            composition: None,
            width: None,
            height: None,
            prefix_layer: false,
            include_audio: false,
            audio_path: None,
            reuse_sprites: false,
            detect_loops: true,
            mapset_path: None,
            sampling: None,
        }
    }
}

/// What an import layer is.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum ImportLayerKind {
    /// A sprite.
    #[default]
    Sprite,
    /// An animation.
    Animation,
    /// A sound sample.
    Sample,
}

/// When a layer is visible: from its first command time to its last command
/// time (a command's end defaults to its start; loops span all their
/// iterations). A layer with no span is never visible.
#[derive(Debug, Clone, Copy, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct VisibilityWindow {
    /// The first command time in milliseconds.
    pub start: f64,
    /// The last command time in milliseconds.
    pub end: f64,
    /// Whether the span is non-empty.
    pub visible: bool,
}

/// The mapset audio placed in every composition.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportAudio {
    /// The audio path (relative to the mapset).
    pub path: String,
    /// The volume (`0..=100`).
    pub volume: f64,
    /// The time the audio starts at, in composition milliseconds.
    pub time: f64,
}

/// One composition per non-empty osu! layer, in z-order.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportLayerGroup {
    /// The osu! layer.
    pub osb_layer: OsbLayer,
    /// The composition name, e.g. `(Background) 37292 Chata - Remind`.
    pub name: String,
    /// Indices into the plan's layers, in plan order (samples excluded).
    pub layers: Vec<usize>,
}

/// The composition structure of a plan.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportStructure {
    /// The base name.
    pub base: String,
    /// The main composition name, e.g. `(Main) <base>`.
    pub main: String,
    /// The project bin the layer compositions live in, e.g. `<base> (Layers)`.
    pub layers_bin: String,
    /// One group per non-empty osu! layer, back to front.
    pub groups: Vec<ImportLayerGroup>,
    /// Indices of the sample layers.
    pub samples: Vec<usize>,
    /// The samples composition name, e.g. `(Samples) <base>`.
    pub samples_name: String,
}

/// One planned host layer.
#[derive(Debug, Clone, PartialEq)]
pub struct ImportLayer {
    /// The host layer name.
    pub name: String,
    /// What the layer is.
    pub kind: ImportLayerKind,
    /// The osu! layer it came from.
    pub osb_layer: OsbLayer,
    /// The sprite or animation (with its cleaned commands), for those kinds.
    pub sprite: Option<OsbSprite>,
    /// The sample, for samples.
    pub sample: Option<OsbSample>,
    /// The layer's visibility window.
    pub visibility: VisibilityWindow,
    /// The layer's sampling mode; overrides the composition's.
    pub sampling: Option<SamplingMode>,
}

/// A storyboard import plan.
#[derive(Debug, Clone, PartialEq)]
pub struct ImportPlan {
    /// The composition (base) name.
    pub composition: String,
    /// The composition width.
    pub width: f64,
    /// The composition height.
    pub height: f64,
    /// The planned layers, in storyboard draw order.
    pub layers: Vec<ImportLayer>,
    /// The audio, when requested.
    pub audio: Option<ImportAudio>,
    /// The content duration in milliseconds.
    pub duration: f64,
    /// The shift applied so no command is before 0 (the audio starts here).
    pub time_offset: f64,
    /// One composition per osu! layer.
    pub structure: ImportStructure,
    /// The composition's explicit sampling mode, when set; unset means per-layer defaults.
    pub sampling: Option<SamplingMode>,
}

#[cfg(test)]
mod tests;

mod plan;
pub use plan::*;
mod reuse;
use reuse::*;
mod estimate;
pub use estimate::*;
mod ae_bake;
mod ae_bake_frames;
mod ae_bake_support;
#[cfg(test)]
mod ae_bake_tests;
mod ae_bake_transform;
pub use ae_bake::*;
mod ae_raster;
pub use ae_raster::*;
mod adobe_cache;
mod ae_camera;
mod ae_filter;
mod ae_frames;
mod ae_generators;
mod ae_loops;
#[cfg(test)]
mod ae_loops_tests;
mod ae_paths;
pub use ae_generators::AeGeneratorEffectMode;
mod ae_projection;
mod ae_warp;
mod after_effects;
pub use ae_loops::{
    is_cycle_loop_out, is_loop_expression, loop_expression_windows, LOOP_EXPRESSION_TAG,
};
pub use ae_projection::AeProjectionMode;
pub use after_effects::*;
