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
    pub bytes: Vec<u8>,
    /// What the write changed, dropped or could not represent.
    pub report: AeReport,
}
