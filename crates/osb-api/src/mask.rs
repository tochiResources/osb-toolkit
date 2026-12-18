//! Sprite masking (`Mask` tag) and render-bake planning (`Render` tag).

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

pub use osb_runtime::render::bakes::{
    BakeFormat, BakeOutput, BakePlan, BakePlanLayer, BakePlanOptions, LayerTreatment,
};
pub use osb_runtime::storyboarding::mask::{
    Mask, MaskKind, MaskOptions, MaskPoint, MaskReport, MaskTest,
};

use crate::after_effects::AeProject;
use crate::{Storyboard, StoryboardSprite};

/// `Mask.sprite`.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MaskSpriteRequest {
    /// The sprite to mask.
    pub sprite: StoryboardSprite,
    /// The mask.
    pub mask: Mask,
    /// The masking options.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<MaskOptions>,
}

/// A masked sprite.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MaskSpriteResult {
    /// The sprite with its fades rewritten.
    pub sprite: StoryboardSprite,
    /// What masking did.
    pub report: MaskReport,
}

/// `Mask.layer`.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MaskLayerRequest {
    /// The storyboard.
    pub storyboard: Storyboard,
    /// The identifier of the layer whose sprites are masked.
    pub layer: String,
    /// The mask.
    pub mask: Mask,
    /// The masking options.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<MaskOptions>,
}

/// A storyboard with one layer masked.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MaskLayerResult {
    /// The storyboard.
    pub storyboard: Storyboard,
    /// One report per sprite of the layer, in sprite order.
    pub reports: Vec<MaskReport>,
}

/// `Render.planBakes`.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct RenderPlanBakesRequest {
    /// The After Effects project.
    pub project: AeProject,
    /// The planning options.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<BakePlanOptions>,
}
