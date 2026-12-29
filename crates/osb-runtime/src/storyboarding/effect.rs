//! Unified storyboard effect model.
//!
//! An effect is a named, parameterised image/compositing operation attached to
//! a layer (an *effect layer*, like an After Effects adjustment layer) or an
//! individual sprite. The same model represents After Effects effects read from
//! an `.aep` project and image-generation/library effects.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::after_effects::AeEffect;

use super::spans::ActiveSpan;

fn default_true() -> bool {
    true
}

/// One configured effect (an effect instance with its parameters).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct StoryboardEffect {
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

impl Default for StoryboardEffect {
    fn default() -> Self {
        StoryboardEffect {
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

impl StoryboardEffect {
    /// A named effect with default parameters.
    pub fn new(id: impl Into<String>, name: impl Into<String>) -> Self {
        StoryboardEffect {
            id: id.into(),
            name: name.into(),
            ..StoryboardEffect::default()
        }
    }

    /// Sets a parameter value in the effect's parameter map.
    pub fn with_param(
        mut self,
        key: impl Into<String>,
        value: impl Into<serde_json::Value>,
    ) -> Self {
        self.set_param(key, value);
        self
    }

    /// Sets (or replaces) a parameter value.
    pub fn set_param(&mut self, key: impl Into<String>, value: impl Into<serde_json::Value>) {
        let mut object = match self.params.take() {
            Some(serde_json::Value::Object(object)) => object,
            _ => serde_json::Map::new(),
        };
        object.insert(key.into(), value.into());
        self.params = Some(serde_json::Value::Object(object));
    }

    /// A parameter value by key/name, when present.
    pub fn param(&self, key: &str) -> Option<&serde_json::Value> {
        self.params.as_ref()?.get(key)
    }

    /// Whether the effect is active at `time` according to its active spans.
    pub fn is_active_at(&self, time: f64) -> bool {
        if self.active_spans.is_empty() {
            return true;
        }
        crate::storyboarding::spans::resolve(&self.active_spans)
            .iter()
            .any(|span| span.contains(time))
    }

    /// Converts an After Effects effect into the unified model.
    pub fn from_ae_effect(effect: &AeEffect) -> Self {
        let display = effect
            .display_name
            .clone()
            .filter(|name| !name.is_empty())
            .unwrap_or_else(|| {
                if effect.effect_type.is_empty() {
                    effect.match_name.clone()
                } else {
                    effect.effect_type.clone()
                }
            });
        let slug = if effect.effect_type.is_empty() {
            slugify(&effect.name_or_match())
        } else {
            slugify(&effect.effect_type)
        };
        let id = if effect.match_name.is_empty() {
            format!(
                "ae.{}.{}",
                if effect.category.is_some() {
                    slugify(effect.category.as_deref().unwrap_or(""))
                } else {
                    "effect".to_string()
                },
                slug
            )
        } else {
            effect.match_name.clone()
        };
        let params = match (&effect.params, &effect.defaults) {
            (
                Some(serde_json::Value::Object(values)),
                Some(serde_json::Value::Object(defaults)),
            ) => {
                let mut merged = defaults.clone();
                for (key, value) in values {
                    merged.insert(key.clone(), value.clone());
                }
                Some(serde_json::Value::Object(merged))
            }
            (Some(values), _) => Some(values.clone()),
            (None, Some(defaults)) => Some(defaults.clone()),
            (None, None) => None,
        };
        StoryboardEffect {
            id,
            name: display,
            category: effect.category.clone().unwrap_or_default(),
            effect_type: effect.effect_type.clone(),
            match_name: effect.match_name.clone(),
            enabled: effect.enabled,
            params,
            active_spans: Vec::new(),
        }
    }

    /// Converts the unified model to an After Effects effect instance.
    pub fn to_ae_effect(&self, effect_index: u32) -> AeEffect {
        let match_name = if self.match_name.is_empty() {
            if self.id.starts_with("ec.") && self.effect_type.is_empty() {
                self.name.clone()
            } else {
                self.id.clone()
            }
        } else {
            self.match_name.clone()
        };
        let effect_type = if self.effect_type.is_empty() {
            slugify(&self.name)
        } else {
            self.effect_type.clone()
        };
        AeEffect {
            effect_index,
            match_name,
            effect_type,
            params: self.params.clone(),
            display_name: Some(self.name.clone()),
            category: (!self.category.is_empty()).then(|| self.category.clone()),
            enabled: self.enabled,
            ..Default::default()
        }
    }
}

impl From<&AeEffect> for StoryboardEffect {
    fn from(effect: &AeEffect) -> Self {
        StoryboardEffect::from_ae_effect(effect)
    }
}

impl From<&StoryboardEffect> for AeEffect {
    fn from(effect: &StoryboardEffect) -> Self {
        effect.to_ae_effect(1)
    }
}

fn slugify(value: &str) -> String {
    let mut out = String::new();
    let mut upper_next = false;
    for ch in value.chars() {
        if ch.is_ascii_alphanumeric() {
            if out.is_empty() {
                out.push(ch.to_ascii_lowercase());
            } else if upper_next {
                out.push(ch.to_ascii_uppercase());
            } else {
                out.push(ch.to_ascii_lowercase());
            }
            upper_next = false;
        } else {
            upper_next = !out.is_empty();
        }
    }
    if out.is_empty() {
        "effect".to_string()
    } else {
        out
    }
}

trait AeEffectName {
    fn name_or_match(&self) -> String;
}

impl AeEffectName for AeEffect {
    fn name_or_match(&self) -> String {
        self.display_name
            .clone()
            .filter(|name| !name.is_empty())
            .unwrap_or_else(|| self.match_name.clone())
    }
}
