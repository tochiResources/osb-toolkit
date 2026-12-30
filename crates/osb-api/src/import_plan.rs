//! Storyboard import planning and After Effects baking (`ImportPlan` tag).

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

pub use osb_runtime::import::{
    AeBakeFilter, AeBakeReport, AeExpressionErrorMode, AeGeneratorEffectMode, AeStoryboardOptions,
    ImportAudio, ImportEstimate, ImportEstimateComposition, ImportLayerGroup, ImportLayerKind,
    ImportPlanOptions, ImportStructure, SamplingMode, VisibilityWindow,
};

use crate::after_effects::AeProject;
use crate::sampling::GenerateOptions;
use crate::storyboard::{Storyboard, StoryboardSample, StoryboardSprite};
pub use crate::OsbLayer;
pub use osb_runtime::import::AeProjectionMode;
pub use osb_runtime::processing::ProcessingBackend;

/// One planned host layer.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportPlanLayer {
    /// The host layer name.
    pub name: String,
    /// What the layer is.
    pub kind: ImportLayerKind,
    /// The osu! layer it came from.
    pub osb_layer: OsbLayer,
    /// The sprite or animation with its cleaned commands (sprites and animations).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub sprite: Option<StoryboardSprite>,
    /// The sample (samples).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub sample: Option<StoryboardSample>,
    /// When the layer is visible.
    pub visibility: VisibilityWindow,
    /// The layer's sampling mode; falls back to the composition's.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub sampling: Option<SamplingMode>,
}

/// A storyboard import plan: the layers a host materializes, in draw order,
/// with the composition structure (one composition per osu! layer).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportPlan {
    /// The composition (base) name.
    pub composition: String,
    /// The composition width.
    pub width: f64,
    /// The composition height.
    pub height: f64,
    /// The planned layers.
    pub layers: Vec<ImportPlanLayer>,
    /// The mapset audio, when requested.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub audio: Option<ImportAudio>,
    /// The content duration in milliseconds.
    pub duration: f64,
    /// The shift (ms) applied so no command is before 0; the audio starts here.
    pub time_offset: f64,
    /// The composition structure.
    pub structure: ImportStructure,
    /// The composition's sampling mode for rendered sprites (`draft` when planned with defaults).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub sampling: Option<SamplingMode>,
}

impl From<&osb_runtime::import::ImportPlan> for ImportPlan {
    fn from(plan: &osb_runtime::import::ImportPlan) -> Self {
        ImportPlan {
            composition: plan.composition.clone(),
            width: plan.width,
            height: plan.height,
            layers: plan
                .layers
                .iter()
                .map(|layer| ImportPlanLayer {
                    name: layer.name.clone(),
                    kind: layer.kind,
                    osb_layer: layer.osb_layer,
                    sprite: layer.sprite.as_ref().map(StoryboardSprite::from),
                    sample: layer.sample.as_ref().map(|sample| StoryboardSample {
                        path: sample.path.clone(),
                        time: sample.time,
                        volume: sample.volume,
                        exclude: sample.exclude,
                    }),
                    visibility: layer.visibility,
                    sampling: layer.sampling,
                })
                .collect(),
            audio: plan.audio.clone(),
            duration: plan.duration,
            time_offset: plan.time_offset,
            structure: plan.structure.clone(),
            sampling: plan.sampling,
        }
    }
}

/// `ImportPlan.create`.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportPlanCreateRequest {
    /// The storyboard to import (e.g. from `Parsing.parseStoryboard`). Give
    /// `text` instead to parse and plan in one call.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub storyboard: Option<Storyboard>,
    /// The `.osb` or `.osu` text to parse and plan (alternative to
    /// `storyboard`), honouring `options.detectLoops`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub text: Option<String>,
    /// The plan options.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<ImportPlanOptions>,
}

/// `ImportPlan.estimate`.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportPlanEstimateRequest {
    /// The plan to estimate.
    pub plan: ImportPlan,
    /// At most this many layers per composition (`0`/absent = no cap).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_layers_per_comp: Option<usize>,
}

/// `ImportPlan.baseName`.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportPlanBaseNameRequest {
    /// The mapset folder name (e.g. `37292 Chata - Remind`).
    pub mapset: String,
    /// The beatmap artist.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub artist: Option<String>,
    /// The beatmap title.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub title: Option<String>,
}

/// `ImportPlan.fromAeProject`.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ImportPlanFromAeProjectRequest {
    /// The After Effects project (from `AfterEffects.parseAep`/`parseAepx`/`parseLive`).
    /// Give `snapshot` instead to parse a live snapshot and bake in one call.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub project: Option<AeProject>,
    /// Live After Effects rows to parse with the default parse options
    /// (alternative to `project`, as `AfterEffects.parseLive` would).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub snapshot: Option<crate::after_effects::AeLiveSnapshot>,
    /// `ImportPlan.bakeAeProject` only: also export the baked storyboard as
    /// `.osb` text with these settings and return `osb` instead of `storyboard`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<crate::optimize::ExportSettings>,
    /// The baking options.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<AeStoryboardOptions>,
    /// Generate options applied to the layers' keyframes before baking: per-kind
    /// sampling, kind filters, easing intensities, offsets and loops.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub generate: Option<GenerateOptions>,
}

/// The result of `ImportPlan.bakeAeProject`: the storyboard plus the bake report.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeBakeResult {
    /// The baked storyboard (absent when `exportSettings` asked for `osb`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub storyboard: Option<Storyboard>,
    /// The baked storyboard as `.osb` text, when `exportSettings` was given.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub osb: Option<String>,
    /// Generated textures, unsupported features, loops and mapped markers.
    pub report: AeBakeReport,
}
