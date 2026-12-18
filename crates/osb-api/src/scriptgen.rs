//! Script generation (`Scriptgen` tag).

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

pub use osb_scriptgen::{
    AeBrewComposition, AeBrewScriptOptions, GeneratedFile, SdkLanguage, StorybrewScriptOptions,
};

use crate::after_effects::AeProject;
use crate::import_plan::AeStoryboardOptions;
use crate::sampling::GenerateOptions;
use crate::Storyboard;

/// `Scriptgen.storybrew`: the objects come from `storyboard` (one `Storyboard`
/// composition) or from baking `project` (one source file per composition).
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ScriptgenStorybrewRequest {
    /// The storyboard to mirror.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub storyboard: Option<Storyboard>,
    /// The After Effects project to bake (used when `storyboard` is omitted).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub project: Option<AeProject>,
    /// The baking options for `project`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub bake: Option<AeStoryboardOptions>,
    /// Generate options applied to `project`'s keyframes before baking.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub generate: Option<GenerateOptions>,
    /// The script options.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<StorybrewScriptOptions>,
}

/// `Scriptgen.aebrew`: the objects come from `storyboard` or from baking `project`.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ScriptgenAeBrewRequest {
    /// The storyboard to mirror.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub storyboard: Option<Storyboard>,
    /// The After Effects project to bake (used when `storyboard` is omitted).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub project: Option<AeProject>,
    /// The baking options for `project`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub bake: Option<AeStoryboardOptions>,
    /// Generate options applied to `project`'s keyframes before baking.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub generate: Option<GenerateOptions>,
    /// The script options.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<AeBrewScriptOptions>,
}

/// `Scriptgen.sdk`.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ScriptgenSdkRequest {
    /// The After Effects project.
    pub project: AeProject,
    /// The language to emit.
    #[serde(default)]
    pub language: SdkLanguage,
    /// The module (class/constant) name (`AeProject` by default).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub module: Option<String>,
}

/// Generated source files.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratedFiles {
    /// The files.
    pub files: Vec<GeneratedFile>,
}
