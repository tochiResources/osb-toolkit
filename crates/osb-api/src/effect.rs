//! Unified effect model and effect-layer operations.
//!
//! One [`Effect`] model represents both After Effects effects imported from an
//! `.aep` project and image-generation/library effects created through the
//! `<category>Effects` factory classes. Effects can be attached to sprites,
//! 2D/3D nodes and layers; an effect layer behaves like an After Effects
//! adjustment layer: its effects apply recursively to every sprite, group and
//! node beneath it.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::layers::{Layer2d, Layer3d};
use crate::model::ActiveSpan;

fn default_true() -> bool {
    true
}

/// One configured effect (an effect instance with its parameters).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct Effect {
    /// The stable effect id (`ec.<category>.<slug>` or an After Effects match
    /// name when the effect came from an After Effects project).
    #[serde(default)]
    pub id: String,
    /// The display name (for example `Gaussian Blur` or `Fill`).
    #[serde(default)]
    pub name: String,
    /// The effect category (the Effects & Presets group, for example
    /// `Blur & Sharpen`, `Color Correction` or `Generate`).
    #[serde(default)]
    pub category: String,
    /// The effect family/type slug (for example `gaussianBlur` or `fill`).
    #[serde(default)]
    pub effect_type: String,
    /// The After Effects match name (for example `ADBE Fill`), when known.
    #[serde(default)]
    pub match_name: String,
    /// Whether the effect is enabled.
    #[serde(default = "default_true")]
    pub enabled: bool,
    /// Configured parameters keyed by parameter id or name.
    #[serde(default, skip_serializing_if = "Option::is_none", alias = "parameters")]
    #[schema(value_type = Option<Object>)]
    pub params: Option<serde_json::Value>,
    /// The time spans the effect is active in (empty means always active).
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub active_spans: Vec<ActiveSpan>,
}

impl Default for Effect {
    fn default() -> Self {
        Effect {
            id: String::new(),
            name: String::new(),
            category: String::new(),
            effect_type: String::new(),
            match_name: String::new(),
            enabled: true,
            params: None,
            active_spans: Vec::new(),
        }
    }
}

impl From<&osb_runtime::storyboarding::StoryboardEffect> for Effect {
    fn from(effect: &osb_runtime::storyboarding::StoryboardEffect) -> Self {
        Effect {
            id: effect.id.clone(),
            name: effect.name.clone(),
            category: effect.category.clone(),
            effect_type: effect.effect_type.clone(),
            match_name: effect.match_name.clone(),
            enabled: effect.enabled,
            params: effect.params.clone(),
            active_spans: effect.active_spans.clone(),
        }
    }
}

impl From<Effect> for osb_runtime::storyboarding::StoryboardEffect {
    fn from(effect: Effect) -> Self {
        osb_runtime::storyboarding::StoryboardEffect {
            id: effect.id,
            name: effect.name,
            category: effect.category,
            effect_type: effect.effect_type,
            match_name: effect.match_name,
            enabled: effect.enabled,
            params: effect.params,
            active_spans: effect.active_spans,
        }
    }
}

impl From<&Effect> for osb_runtime::storyboarding::StoryboardEffect {
    fn from(effect: &Effect) -> Self {
        effect.clone().into()
    }
}

/// A list of configured effects.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EffectsResult {
    /// The effects in attachment order.
    #[serde(default)]
    pub effects: Vec<Effect>,
}

/// A layer bound to the effect-layer model (raw storyboard layer handle).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer {
    /// The storyboard layer handle.
    pub layer: usize,
    /// The layer name.
    #[serde(default)]
    pub name: String,
    /// The osu! layer the layer's objects are written to.
    #[serde(default)]
    pub osb_layer: crate::OsbLayer,
    /// The effects attached to the layer.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub effects: Vec<Effect>,
}

/// A storyboard layer bound to the 2D effect-layer model.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer2d {
    /// The storyboard layer value.
    pub layer: Layer2d,
    /// The effects attached to the layer.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub effects: Vec<Effect>,
}

/// A storyboard layer bound to the 3D effect-layer model.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer3d {
    /// The storyboard layer value.
    pub layer: Layer3d,
    /// The effects attached to the layer.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub effects: Vec<Effect>,
}

/// Add one effect to a layer handle (`EffectLayer.addEffect`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayerAddRequest {
    /// The target layer handle.
    #[serde(default)]
    pub layer: usize,
    /// The effect to add.
    pub effect: Effect,
    /// An optional insertion index (appends when omitted).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<usize>,
}

/// Add several effects to a layer handle (`EffectLayer.addEffects`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayerAddEffectsRequest {
    /// The target layer handle.
    #[serde(default)]
    pub layer: usize,
    /// The effects to add.
    pub effects: Vec<Effect>,
}

/// Remove one effect from a layer handle (`EffectLayer.removeEffect`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayerRemoveRequest {
    /// The target layer handle.
    #[serde(default)]
    pub layer: usize,
    /// The effect index to remove.
    pub index: usize,
}

/// Remove several effects from a layer handle (`EffectLayer.removeEffects`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayerRemoveEffectsRequest {
    /// The target layer handle.
    #[serde(default)]
    pub layer: usize,
    /// The effect indexes to remove.
    pub indexes: Vec<usize>,
}

/// Look up one effect on a layer handle (`EffectLayer.getEffect`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayerGetRequest {
    /// The target layer handle.
    #[serde(default)]
    pub layer: usize,
    /// The effect index to look up.
    pub index: usize,
}

/// Read the effects on a layer handle (`EffectLayer.getEffects`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayerGetEffectsRequest {
    /// The target layer handle.
    #[serde(default)]
    pub layer: usize,
}

/// Add one effect to a 2D layer (`EffectLayer2d.addEffect`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer2dAddRequest {
    /// The target layer value.
    pub layer: Layer2d,
    /// The effect to add.
    pub effect: Effect,
    /// An optional insertion index (appends when omitted).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<usize>,
}

/// Add several effects to a 2D layer (`EffectLayer2d.addEffects`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer2dAddEffectsRequest {
    /// The target layer value.
    pub layer: Layer2d,
    /// The effects to add.
    pub effects: Vec<Effect>,
}

/// Remove one effect from a 2D layer (`EffectLayer2d.removeEffect`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer2dRemoveRequest {
    /// The target layer value.
    pub layer: Layer2d,
    /// The effect index to remove.
    pub index: usize,
}

/// Remove several effects from a 2D layer (`EffectLayer2d.removeEffects`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer2dRemoveEffectsRequest {
    /// The target layer value.
    pub layer: Layer2d,
    /// The effect indexes to remove.
    pub indexes: Vec<usize>,
}

/// Look up one effect on a 2D layer (`EffectLayer2d.getEffect`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer2dGetRequest {
    /// The target layer value.
    pub layer: Layer2d,
    /// The effect index to look up.
    pub index: usize,
}

/// Read the effects on a 2D layer (`EffectLayer2d.getEffects`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer2dGetEffectsRequest {
    /// The target layer value.
    pub layer: Layer2d,
}

/// Add one effect to a 3D layer (`EffectLayer3d.addEffect`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer3dAddRequest {
    /// The target layer value.
    pub layer: Layer3d,
    /// The effect to add.
    pub effect: Effect,
    /// An optional insertion index (appends when omitted).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<usize>,
}

/// Add several effects to a 3D layer (`EffectLayer3d.addEffects`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer3dAddEffectsRequest {
    /// The target layer value.
    pub layer: Layer3d,
    /// The effects to add.
    pub effects: Vec<Effect>,
}

/// Remove one effect from a 3D layer (`EffectLayer3d.removeEffect`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer3dRemoveRequest {
    /// The target layer value.
    pub layer: Layer3d,
    /// The effect index to remove.
    pub index: usize,
}

/// Remove several effects from a 3D layer (`EffectLayer3d.removeEffects`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer3dRemoveEffectsRequest {
    /// The target layer value.
    pub layer: Layer3d,
    /// The effect indexes to remove.
    pub indexes: Vec<usize>,
}

/// Look up one effect on a 3D layer (`EffectLayer3d.getEffect`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer3dGetRequest {
    /// The target layer value.
    pub layer: Layer3d,
    /// The effect index to look up.
    pub index: usize,
}

/// Read the effects on a 3D layer (`EffectLayer3d.getEffects`).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayer3dGetEffectsRequest {
    /// The target layer value.
    pub layer: Layer3d,
}

/// Create an effect layer (or resolve an existing layer bound to the
/// effect-layer model).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EffectLayerCreateRequest {
    /// The layer name. When supplied without an index, the layer is created on
    /// first use.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The layer index to look up.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub index: Option<usize>,
    /// The standard osu! layer to assign when creating a custom layer.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub osb_layer: Option<crate::OsbLayer>,
    /// An already-resolved layer handle supplied by clients.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub layer_handle: Option<usize>,
}
