//! Storyboard asset manifests (`Assets` tag).

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

pub use osb_runtime::assets::manifest::{
    AssetCopyEntry, AssetKind, AssetManifestEntry, AssetSource,
};

/// `Assets.manifest`.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AssetManifestRequest {
    /// The project assets.
    pub assets: Vec<AssetSource>,
    /// The storyboard folder inside the mapset (`sb/` by default).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub sb_prefix: Option<String>,
}

/// Where each asset goes, sorted by target.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AssetManifest {
    /// The entries, one per distinct target.
    pub entries: Vec<AssetManifestEntry>,
}

/// `Assets.copyPlan`.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AssetCopyPlanRequest {
    /// The manifest entries.
    pub entries: Vec<AssetManifestEntry>,
    /// The absolute project root.
    pub project_root: String,
    /// The absolute mapset root.
    pub mapset_root: String,
}

/// `Assets.copy`.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AssetCopyRequest {
    /// The copies to run (from `Assets.copyPlan`).
    pub entries: Vec<AssetCopyEntry>,
}

/// Absolute file copies.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AssetCopyPlan {
    /// The copies.
    pub entries: Vec<AssetCopyEntry>,
}
