//! Wire requests: the bodies each bridge operation accepts.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::curve::CurveSpec;
use crate::enums::{
    CommandRequestKind, EasingValue, FilesystemContext, OsbEasing, OsbLayer, OsbLoopType,
    OsbOrigin, ParameterType,
};
use crate::math::{Box2, Color4, Vector2};
use crate::model::ActiveSpan;
use crate::storyboard::{CommandValue, StoryboardCommandKind};
use crate::storyboarding3d::Scene3d;

/// A `Scene3d.generate` request: a plain 3D scene.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct Scene3dGenerateRequest {
    /// The 3D scene.
    pub input: Scene3d,
}

/// A request carrying a block of text (an effect script, `.osu` or `.osb`).
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct TextRequest {
    /// The text payload.
    pub text: String,
}

/// A request parsing storyboard text into the storyboard model.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct ParseStoryboardRequest {
    /// The `.osb` or `.osu [Events]` text payload.
    pub text: String,
    /// Detect consistently repeating commands and turn them into loop groups
    /// (default `true`; `false` keeps the authored command layout).
    #[serde(
        default,
        rename = "detectLoops",
        alias = "detect_loops",
        skip_serializing_if = "Option::is_none"
    )]
    pub detect_loops: Option<bool>,
}

/// A request importing an `.osb` file from disk.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct ImportOsbRequest {
    /// The `.osb` file path.
    pub path: String,
    /// Detect consistently repeating commands and turn them into loop groups
    /// (default `true`; `false` keeps the authored command layout).
    #[serde(
        default,
        rename = "detectLoops",
        alias = "detect_loops",
        skip_serializing_if = "Option::is_none"
    )]
    pub detect_loops: Option<bool>,
}

/// An FFT request against a `.wav` file.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct FftRequest {
    /// Path to the audio file.
    pub path: String,
    /// Sample time in milliseconds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub time: Option<f64>,
    /// Number of frequency bins.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub magnitudes: Option<usize>,
    /// The easing applied across the bins.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub easing: Option<OsbEasing>,
    /// A normalization cut-off fraction in `0..=1`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cutoff: Option<f64>,
    /// A frequency cut-off in hertz.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub frequency_cutoff: Option<f64>,
    /// Whether to duplicate each bin into separate channel values.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub split_channels: Option<bool>,
    /// Spectrum stretch factor (1.0 by default).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stretch: Option<f64>,
    /// Number of raw FFT floating-point values (default 1024).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub floating_point_values: Option<usize>,
    /// Output length multiplier (source default 10 for advanced sampling).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub length_multiplier: Option<usize>,
}

/// Resolve or create a layer by name or index.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LayerHandleRequest {
    /// The layer name. When supplied without an index, the layer is created on
    /// first use.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The layer index to look up, optionally constrained by `osbLayer`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<usize>,
    /// The standard osu! layer to assign when creating a custom layer, or to
    /// constrain an index lookup to layers on that osu! layer. When omitted,
    /// standard layer names keep their matching layer and custom names default
    /// to `Foreground`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub osb_layer: Option<OsbLayer>,
    /// An already-resolved layer handle supplied by clients when binding a layer value.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub layer_handle: Option<usize>,
}

/// Locate a generator layer, sprite, node, scene or camera by index or name.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorObjectRequest {
    /// The object index to look up.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<usize>,
    /// The object name to look up. Objects without a name never match.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

/// An integer random request (`min..max` with an exclusive upper bound).
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct RandomIntRequest {
    /// The inclusive lower bound.
    pub min: i64,
    /// The exclusive upper bound.
    pub max: i64,
}

/// Set the deterministic RNG seed.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct RandomSeedRequest {
    /// The new RNG seed.
    pub seed: i64,
}

/// Query the FFT frequency for an audio path or custom override.
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct FftFrequencyRequest {
    /// Optional audio path (relative to the mapset root) to inspect.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// A positive custom frequency override in hertz.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub custom_frequency: Option<f64>,
}

/// Configure generator context paths and metadata.
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorContextRequest {
    /// The script name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The script base identifier.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub base_name: Option<String>,
    /// The project root directory.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub project_path: Option<String>,
    /// The mapset root directory.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mapset_path: Option<String>,
    /// The storyboard folder name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub storyboard_folder: Option<String>,
    /// Whether the effect is marked multithreaded (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub multithreaded: Option<bool>,
    /// Optionally reseed the deterministic RNG.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub random_seed: Option<i64>,
    /// The storyboard width in pixels (default `640`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub width: Option<f64>,
    /// The storyboard height in pixels (default `480`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub height: Option<f64>,
    /// The filesystem context (`native` or `memory`; default `native`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub filesystem: Option<FilesystemContext>,
}

/// A time query.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct TimeRequest {
    /// The time in milliseconds.
    pub time: f64,
}

/// A deterministic random request.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct RandomRequest {
    /// The inclusive lower bound.
    pub min: f64,
    /// The exclusive upper bound.
    pub max: f64,
}

/// An easing evaluation request.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct ApplyEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The normalized time in `0.0..=1.0`.
    pub t: f64,
}

/// A named-or-custom easing evaluation request.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingValueRequest {
    /// The easing function or custom cubic-bezier curve.
    #[serde(default)]
    pub easing: EasingValue,
    /// The normalized time in `0.0..=1.0`.
    pub t: f64,
}

mod sprite;
pub use sprite::*;
mod sample;
pub use sample::*;
mod group;
pub use group::*;
mod curve;
pub use curve::*;
