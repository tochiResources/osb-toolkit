#[allow(unused_imports)]
use super::*;

/// A sound-sample handle pair.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SampleHandleRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sample handle.
    pub sample: usize,
}

/// Write one sample to its `.osb` text line with writer settings.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SampleWriteOsbRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sample handle.
    pub sample: usize,
    /// Optional writer/export settings.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<crate::optimize::ExportSettings>,
}

/// Set a sample's excluded flag.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SampleExcludeRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sample handle.
    pub sample: usize,
    /// Whether the sample is excluded from output.
    pub exclude: bool,
}

/// Create a sound sample on a layer.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct CreateSampleRequest {
    /// The target layer name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<String>,
    /// The target group handle (takes precedence over `layer`).
    #[serde(rename = "layerHandle", skip_serializing_if = "Option::is_none")]
    pub layer_handle: Option<usize>,
    /// The sample path (relative to the mapset).
    pub path: String,
    /// The sample time in milliseconds.
    pub time: f64,
    /// The sample volume (`0..=100`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub volume: Option<f64>,
}
