//! After Effects project parsing (`AfterEffects` tag).

use std::collections::BTreeMap;

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

pub use osb_runtime::after_effects::{
    AeAdobeCache, AeAdobeCacheFrame, AeCamera, AeCameraRow, AeChannel, AeCompositionRow,
    AeCryptomatte, AeCurvePoint, AeCurves, AeDiagnostic, AeEffect, AeEffectRow, AeExpression,
    AeExpressionRow, AeExtractor, AeHueSaturation, AeHueSaturationRange, AeItem, AeItemKind,
    AeKernRun, AeKeyframe, AeKeyframeRow, AeLayer, AeLayerRow, AeLayerStyle, AeLayerType, AeLevels,
    AeLight, AeLightRow, AeLiveEnrichment, AeLiveSnapshot, AeMarker, AeMarkerRow, AeMask,
    AeMaskPathKey, AeMaskRow, AeMatteRow, AeMeshVertex, AeMeshWarp, AeParseOptions, AePrimitive3d,
    AeProject, AePuppet, AePuppetPin, AeShape, AeShapeRow, AeSolid, AeSolidRow, AeStaticFormat,
    AeText, AeTextAnimator, AeTextBox, AeTextParagraphRun, AeTextRow, AeTextSelector,
    AeTextStyleRun, AeTrackMatte, AE_EASING_INTENSITY,
};

/// `AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeParseAepRequest {
    /// The `.aep` file path (used when `bytes` is empty).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// The `.aep` file bytes.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    #[serde(with = "crate::binary")]
    pub bytes: Vec<u8>,
    /// How keyframes are parsed (custom easing intensity, ...).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<AeParseOptions>,
}

/// `AfterEffects.parseLive`: the live-extraction rows of a project database.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeParseLiveRequest {
    /// The rows (from `Project.snapshotAe` or a live extraction).
    pub snapshot: AeLiveSnapshot,
    /// How keyframes are parsed (custom easing intensity, ...).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<AeParseOptions>,
    /// An optional static `.aep`/`.aepx` project used to fill missing structural
    /// metadata and act as a differential oracle; live values and timing win.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub enrichment: Option<AeLiveEnrichment>,
}

/// `AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeParseAepxRequest {
    /// The `.aepx` file path (used when `text` is absent).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// The `.aepx` document text.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub text: Option<String>,
    /// How keyframes are parsed (custom easing intensity, ...).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<AeParseOptions>,
}

/// The on-disk form of a document request (`aep` or `aepx`).
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "lowercase")]
pub enum AeDocumentFormat {
    /// Binary RIFX `.aep`.
    Aep,
    /// XML `.aepx`.
    Aepx,
}

/// `AfterEffects.parseDocument`: parse a lossless `.aep`/`.aepx` chunk tree.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeDocumentParseRequest {
    /// The file path (used when `bytes` is empty).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// The file bytes.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    #[serde(with = "crate::binary")]
    pub bytes: Vec<u8>,
    /// The format; inferred from the path extension or content when absent.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub format: Option<AeDocumentFormat>,
}

/// A lossless chunk of an [`AeDocument`].
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeDocumentChunk {
    /// The four-character chunk id (trailing spaces trimmed).
    pub id: String,
    /// Raw body bytes of a data chunk, or bytes after a list type of an opaque list.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    #[serde(with = "crate::binary")]
    pub data: Vec<u8>,
    /// The `LIST` list type, when this is a parsed or opaque list.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub list_type: Option<String>,
    /// Child chunks of a parsed list or nested chunk.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    #[schema(no_recursion)]
    pub children: Vec<AeDocumentChunk>,
    /// True when this is an opaque list whose body could not be parsed as chunks.
    #[serde(default)]
    pub opaque: bool,
    /// True when this is a non-`LIST` chunk whose body is a chunk sequence (`tdsn`/`pdnm`/`fnam`).
    #[serde(default)]
    pub nested: bool,
    /// The optional odd-size pad byte.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub pad: Option<u8>,
}

/// An owned, lossless After Effects project document.
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeDocument {
    /// The top-level chunks (`nhed`, `Fold`, ...).
    pub chunks: Vec<AeDocumentChunk>,
    /// Bytes after the declared container end (usually the XMP packet).
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    #[serde(with = "crate::binary")]
    pub trailer: Vec<u8>,
}

/// One loss or limitation in an [`AeReport`].
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeReportLoss {
    /// A stable short category (`pad-byte`, `opaque-list`, ...).
    pub category: String,
    /// A human-readable detail.
    pub detail: String,
}

/// What a document conversion or write would change or drop.
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeReport {
    /// True when there are no losses.
    pub lossless: bool,
    /// The total number of losses.
    pub total: usize,
    /// Loss counts by category.
    #[serde(default, skip_serializing_if = "BTreeMap::is_empty")]
    pub categories: BTreeMap<String, usize>,
    /// Every loss in discovery order.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub losses: Vec<AeReportLoss>,
    /// Standing limitations of the writer (not losses of this document).
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub limitations: Vec<String>,
}

/// Options for `AfterEffects.buildAep`: converting a storyboard or import plan
/// into an editable `.aep` document tree.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct AeBuildOptions {
    /// Plan options used when `storyboard` is converted to an import plan
    /// (ignored when `plan` is given directly).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub plan_options: Option<crate::import_plan::ImportPlanOptions>,
    /// Mapset folder used to resolve relative footage, audio and sample paths
    /// and read their dimensions. Paths stay as written when unset.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub mapset_path: Option<String>,
    /// Project folder used for generated `.aetoosb` cache sidecars (for
    /// example WAV audio converted for After Effects). Falls back to the
    /// mapset folder only when unset.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub project_path: Option<String>,
    /// Composition frame rate in frames per second (default `60`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub fps: Option<f64>,
    /// Cap layers per composition; overflow layers are placed in nested
    /// sub-compositions (`0`/unset = no cap).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_layers_per_comp: Option<usize>,
    /// Milliseconds to pull a key back before a value discontinuity at a
    /// shared command boundary so both keys survive frame snapping (default `0.5`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub keyframe_offset_ms: Option<f64>,
    /// Keep storyboard loops (`L` groups) as loops (default `true`): the first
    /// iteration is keyed and a property expression tagged
    /// `// AeToOsb.loop` repeats it, so baking the project back restores the
    /// `L` group. Loops that share a channel with other commands in their time
    /// range, or that hold `P`/colour commands, are always expanded into
    /// keyframes. `false` expands every loop.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub loop_expressions: Option<bool>,
    /// The beatmap (`.osu`) whose hit objects give the `AeToOsb.start` (first
    /// hit object) and `AeToOsb.end` (last hit object end) composition markers.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub beatmap_path: Option<String>,
    /// Add the `beatmapPath` beatmap's editor bookmarks as comment-less
    /// markers on every composition, for segmenting the timeline (default
    /// `false`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub bookmark_markers: Option<bool>,
    /// Extra cue-point parameters for the `AeToOsb.imported` marker on the
    /// storyboard's main composition (for example `artist`, `title`). The marker
    /// always carries `mapset` (the mapset folder) when `mapsetPath` is set.
    #[serde(default, skip_serializing_if = "BTreeMap::is_empty")]
    pub marker_params: BTreeMap<String, String>,
}

/// `AfterEffects.buildAep`: build an executable `.aep` document from a
/// storyboard or an import plan.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeBuildAepRequest {
    /// The storyboard model to plan and convert (alternative to `plan`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub storyboard: Option<crate::storyboard::Storyboard>,
    /// An already planned import (alternative to `storyboard`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub plan: Option<crate::import_plan::ImportPlan>,
    /// Build options.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<AeBuildOptions>,
}

/// `AfterEffects.buildAepFile`: build an `.aep` from a storyboard or an import
/// plan and write it to `path` in one call, without returning the document.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeBuildAepFileRequest {
    /// The storyboard model to plan and convert (alternative to `plan`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub storyboard: Option<crate::storyboard::Storyboard>,
    /// An already planned import (alternative to `storyboard`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub plan: Option<crate::import_plan::ImportPlan>,
    /// Build options.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<AeBuildOptions>,
    /// The `.aep` file to write. Missing parent folders are created.
    pub path: String,
}

/// The result of `AfterEffects.buildAepFile`.
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeBuildAepFileResult {
    /// The written file.
    pub path: String,
    /// The size of the written file in bytes.
    pub byte_length: u64,
    /// What the write changed, dropped or could not represent.
    pub report: AeReport,
}

/// `AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeWriteDocumentRequest {
    /// The document to serialise.
    pub document: AeDocument,
    /// Optional file path to write the bytes to as well.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// Write even when the target format reports losses (default false).
    #[serde(default)]
    pub allow_losses: bool,
}

/// The result of writing an [`AeDocument`].
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AeWriteResult {
    /// The written bytes.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    #[serde(with = "crate::binary")]
    pub bytes: Vec<u8>,
    /// What the write changed, dropped or could not represent.
    pub report: AeReport,
}
