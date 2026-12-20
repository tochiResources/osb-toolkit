//! After Effects project parsing (`AfterEffects` tag).

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

pub use osb_runtime::after_effects::{
    AeChannel, AeCompositionRow, AeEffect, AeEffectRow, AeItem, AeItemKind, AeKeyframe,
    AeKeyframeRow, AeLayer, AeLayerRow, AeLayerType, AeLiveSnapshot, AeMarker, AeMarkerRow,
    AeParseOptions, AeProject, AeShape, AeShapeRow, AeSolid, AeSolidRow, AeText, AeTextRow,
    AE_EASING_INTENSITY,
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
