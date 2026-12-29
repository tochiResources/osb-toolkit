//! Converting command easings into sampled linear commands.

use serde::de::{self, Deserializer};
use serde::{Deserialize, Serialize};
use serde_json::Value;
use utoipa::ToSchema;

use crate::enums::OsbEasing;
use crate::storyboard::StoryboardCommandKind;

/// Which easing kinds [`EasingBake`] converts into sampled linear commands.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub enum EasingBakeMode {
    /// Only named osu! easings (including non-unit easing intensity).
    #[serde(alias = "namedEasings", alias = "name", alias = "osb")]
    Named,
    /// Only cubic-bezier easings.
    #[serde(alias = "cubic-bezier", alias = "bezier", alias = "cubic")]
    CubicBezier,
    /// Both named and cubic-bezier easings.
    #[default]
    #[serde(alias = "all", alias = "any")]
    Both,
}

/// Converts selected command easings into plain linear commands sampled along
/// their easing curve, so output no longer depends on runtime easing evaluation.
#[derive(Debug, Clone, PartialEq, Default, Serialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingBake {
    /// Whether the conversion is enabled (default `true`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub enabled: Option<bool>,
    /// Command kinds to convert; empty converts every command kind.
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
    /// Which easing kinds to convert (default `both`).
    #[serde(
        default,
        alias = "type",
        alias = "source",
        skip_serializing_if = "Option::is_none"
    )]
    pub mode: Option<EasingBakeMode>,
    /// Restrict named-easing conversion to these named easings (empty: all).
    #[serde(default, alias = "easings", alias = "onlyNamed")]
    pub named_easings: Vec<OsbEasing>,
    /// Sample step in milliseconds for the baked commands.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub time_step: Option<f64>,
    /// Decimal places each sampled value is rounded to.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub decimals: Option<u32>,
}

impl EasingBake {
    /// Whether the conversion is enabled (default `true`).
    pub fn enabled(&self) -> bool {
        self.enabled.unwrap_or(true)
    }

    /// The runtime easing bake options, or `None` when disabled.
    pub fn to_runtime(&self) -> Option<osb_runtime::storyboarding::EasingBakeOptions> {
        if !self.enabled() {
            return None;
        }
        let mode = self.mode.unwrap_or_default();
        Some(osb_runtime::storyboarding::EasingBakeOptions {
            named: matches!(mode, EasingBakeMode::Named | EasingBakeMode::Both),
            cubic_bezier: matches!(mode, EasingBakeMode::CubicBezier | EasingBakeMode::Both),
            named_easings: self.named_easings.clone(),
            kinds: if self.kinds.is_empty() {
                None
            } else {
                Some(self.kinds.iter().map(|kind| kind.to_runtime()).collect())
            },
            time_step: self.time_step,
            decimals: self.decimals,
        })
    }
}

fn parse_mode(text: &str) -> Option<EasingBakeMode> {
    serde_json::from_value::<EasingBakeMode>(Value::String(text.to_string())).ok()
}

fn parse_named(value: &Value) -> Option<Vec<OsbEasing>> {
    serde_json::from_value(value.clone()).ok()
}

impl<'de> Deserialize<'de> for EasingBake {
    fn deserialize<D>(deserializer: D) -> Result<Self, D::Error>
    where
        D: Deserializer<'de>,
    {
        let value = Value::deserialize(deserializer)?;
        let mut out = EasingBake::default();
        match value {
            Value::Null => return Ok(out),
            Value::Bool(enabled) => {
                out.enabled = Some(enabled);
                return Ok(out);
            }
            Value::String(text) => {
                out.mode = Some(parse_mode(&text).ok_or_else(|| {
                    de::Error::custom(format!("unknown easing bake mode `{text}`"))
                })?);
                return Ok(out);
            }
            Value::Array(_) => {
                out.mode = Some(EasingBakeMode::Named);
                out.named_easings = parse_named(&value).ok_or_else(|| {
                    de::Error::custom("easing bake array must contain named easings")
                })?;
                return Ok(out);
            }
            Value::Number(_) => {
                return Err(de::Error::custom("invalid easing bake option"));
            }
            Value::Object(map) => {
                if let Some(enabled) = map.get("enabled").and_then(Value::as_bool) {
                    out.enabled = Some(enabled);
                }
                if let Some(kinds) = map.get("kinds") {
                    out.kinds = serde_json::from_value(kinds.clone()).map_err(de::Error::custom)?;
                }
                let mode_value = map
                    .get("mode")
                    .or_else(|| map.get("type"))
                    .or_else(|| map.get("source"));
                if let Some(mode) = mode_value {
                    out.mode =
                        Some(serde_json::from_value(mode.clone()).map_err(de::Error::custom)?);
                }
                for key in ["namedEasings", "onlyNamed", "onlyNamedEasings"] {
                    if let Some(list) = map.get(key) {
                        out.named_easings = parse_named(list).ok_or_else(|| {
                            de::Error::custom("namedEasings must contain named easings")
                        })?;
                    }
                }
                if let Some(easings) = map.get("easings") {
                    if let Some(list) = parse_named(easings) {
                        out.named_easings = list;
                    } else if let Some(text) = easings.as_str() {
                        if let Some(mode) = parse_mode(text) {
                            out.mode = Some(mode);
                        }
                    }
                }
                if map.get("named").and_then(Value::as_bool) == Some(false)
                    && map
                        .get("cubicBezier")
                        .or_else(|| map.get("bezier"))
                        .and_then(Value::as_bool)
                        == Some(true)
                {
                    out.mode = Some(EasingBakeMode::CubicBezier);
                } else if map.get("cubicBezier").and_then(Value::as_bool) == Some(false)
                    && map.get("named").and_then(Value::as_bool) == Some(true)
                {
                    out.mode = Some(EasingBakeMode::Named);
                }
                if let Some(step) = map.get("timeStep").and_then(Value::as_f64) {
                    out.time_step = Some(step);
                }
                if let Some(decimals) = map.get("decimals").and_then(Value::as_u64) {
                    out.decimals = Some(decimals as u32);
                }
            }
        }
        Ok(out)
    }
}
