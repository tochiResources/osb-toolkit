//! Reading generator effect parameters and mapping layer pixels to the
//! storyboard field.
//!
//! Effect parameters arrive in three shapes: friendly camelCase keys (effect
//! factories and the static `.aep` extractor), After Effects match-name keys
//! with `paramDefinitions` naming them (typed `.aep` parsing), and
//! `<match name>-<index>` keys for built-in effects. [`Params`] looks a value up
//! through all three and samples keyframed values at a time.

use serde_json::Value;

use crate::after_effects::{AeEffect, AeItem, AeLayer};
use crate::math::{Color4, Vec2};

/// Lowercase alphanumerics of `name` with parenthesised parts dropped, so
/// `Longevity (sec)`, `longevity` and `LONGEVITY` compare equal.
pub(super) fn normalize_name(name: &str) -> String {
    let mut out = String::new();
    let mut depth = 0usize;
    for ch in name.chars() {
        match ch {
            '(' => depth += 1,
            ')' => depth = depth.saturating_sub(1),
            _ if depth == 0 && ch.is_ascii_alphanumeric() => out.push(ch.to_ascii_lowercase()),
            _ => {}
        }
    }
    out
}

/// One effect's parameters.
pub(super) struct Params<'a> {
    effect: &'a AeEffect,
}

fn non_null(value: Option<&Value>) -> Option<&Value> {
    value.filter(|value| !value.is_null())
}

impl<'a> Params<'a> {
    pub(super) fn new(effect: &'a AeEffect) -> Self {
        Params { effect }
    }

    fn maps(&self) -> impl Iterator<Item = &'a serde_json::Map<String, Value>> {
        [self.effect.params.as_ref(), self.effect.defaults.as_ref()]
            .into_iter()
            .flatten()
            .filter_map(Value::as_object)
    }

    /// The raw value of the first alias found; `suffix` is the built-in
    /// effect's 1-based parameter index (`ADBE AudSpect-0008`).
    pub(super) fn raw(&self, aliases: &[&str], suffix: Option<u32>) -> Option<&'a Value> {
        for map in self.maps() {
            for alias in aliases {
                if let Some(value) = non_null(map.get(*alias)) {
                    return Some(value);
                }
            }
            for alias in aliases {
                let wanted = normalize_name(alias);
                for (key, value) in map {
                    if normalize_name(key) == wanted && !value.is_null() {
                        return Some(value);
                    }
                }
            }
            if let Some(index) = suffix {
                let key = format!("{}-{index:04}", self.effect.match_name);
                if let Some(value) = non_null(map.get(&key)) {
                    return Some(value);
                }
            }
        }
        let definitions = self
            .effect
            .param_definitions
            .as_ref()
            .and_then(Value::as_array)?;
        for alias in aliases {
            let wanted = normalize_name(alias);
            for definition in definitions {
                let named = definition
                    .get("name")
                    .and_then(Value::as_str)
                    .is_some_and(|name| normalize_name(name) == wanted);
                if !named {
                    continue;
                }
                if let Some(match_name) = definition.get("matchName").and_then(Value::as_str) {
                    for map in self.maps() {
                        if let Some(value) = non_null(map.get(match_name)) {
                            return Some(value);
                        }
                    }
                }
                for field in ["value", "default"] {
                    if let Some(value) = non_null(definition.get(field)) {
                        return Some(value);
                    }
                }
            }
        }
        None
    }

    /// The numeric components of a parameter at `time` (milliseconds).
    pub(super) fn components(
        &self,
        aliases: &[&str],
        suffix: Option<u32>,
        time: f64,
    ) -> Option<Vec<f64>> {
        sample_value(self.raw(aliases, suffix)?, time)
    }

    pub(super) fn number(
        &self,
        aliases: &[&str],
        suffix: Option<u32>,
        time: f64,
        default: f64,
    ) -> f64 {
        self.components(aliases, suffix, time)
            .and_then(|values| values.first().copied())
            .filter(|value| value.is_finite())
            .unwrap_or(default)
    }

    pub(super) fn flag(&self, aliases: &[&str], suffix: Option<u32>, default: bool) -> bool {
        self.components(aliases, suffix, 0.0)
            .and_then(|values| values.first().copied())
            .map_or(default, |value| value != 0.0)
    }

    /// A 0-based popup index. Typed `.aep` parameters (those with
    /// `paramDefinitions`) store popups 1-based as After Effects does; factory
    /// and static-extractor parameters are 0-based.
    pub(super) fn choice(&self, aliases: &[&str], suffix: Option<u32>, default: i64) -> i64 {
        let Some(raw) = self.raw(aliases, suffix) else {
            return default;
        };
        let value = sample_value(raw, 0.0)
            .and_then(|values| values.first().copied())
            .unwrap_or(default as f64)
            .round() as i64;
        if self.effect.param_definitions.is_some() && value >= 1 {
            value - 1
        } else {
            value
        }
    }

    pub(super) fn color(
        &self,
        aliases: &[&str],
        suffix: Option<u32>,
        time: f64,
        default: Color4,
    ) -> Color4 {
        match self.components(aliases, suffix, time).as_deref() {
            Some([r, g, b, rest @ ..]) => {
                let scaled = [*r, *g, *b].iter().any(|value| *value > 1.000_001);
                let unit = |value: f64| if scaled { value / 255.0 } else { value }.clamp(0.0, 1.0);
                let alpha = rest.first().copied().map_or(1.0, unit);
                Color4::new(unit(*r), unit(*g), unit(*b), alpha)
            }
            _ => default,
        }
    }

    /// A point in layer pixels. Object points whose coordinates all lie in
    /// `-1.5..=1.5` are fractions of the layer size (the effect factories'
    /// convention); arrays are pixels.
    pub(super) fn point(
        &self,
        aliases: &[&str],
        suffix: Option<u32>,
        time: f64,
        size: Vec2,
        default_fraction: Vec2,
    ) -> Vec2 {
        let fallback = Vec2::new(default_fraction.x * size.x, default_fraction.y * size.y);
        let Some(raw) = self.raw(aliases, suffix) else {
            return fallback;
        };
        let fractional = first_static(raw).is_some_and(|value| {
            value.is_object()
                && sample_value(value, time)
                    .is_some_and(|values| values.iter().take(2).all(|v| v.abs() <= 1.5))
        });
        match sample_value(raw, time).as_deref() {
            Some([x, y, ..]) if fractional => Vec2::new(x * size.x, y * size.y),
            Some([x, y, ..]) => Vec2::new(*x, *y),
            _ => fallback,
        }
    }
}

/// The first non-keyframe value: the value itself, or the first key's value.
fn first_static(value: &Value) -> Option<&Value> {
    match value {
        Value::Array(items) if items.first().is_some_and(|item| item.get("time").is_some()) => {
            items.first()?.get("value")
        }
        other => Some(other),
    }
}

fn parse_hex(text: &str) -> Option<Vec<f64>> {
    let hex = text.trim().trim_start_matches('#');
    let byte = |index: usize| -> Option<f64> {
        u8::from_str_radix(hex.get(index..index + 2)?, 16)
            .ok()
            .map(|value| f64::from(value) / 255.0)
    };
    match hex.len() {
        6 => Some(vec![byte(0)?, byte(2)?, byte(4)?, 1.0]),
        8 => Some(vec![byte(2)?, byte(4)?, byte(6)?, byte(0)?]),
        _ => None,
    }
}

/// The numeric components of a JSON parameter value at `time`: numbers,
/// booleans, `#rrggbb` colors, arrays, `{x, y, z}` / `{r, g, b, a}` objects and
/// `[{time, value, hold}]` keyframe lists (sampled linearly).
pub(super) fn sample_value(value: &Value, time: f64) -> Option<Vec<f64>> {
    match value {
        Value::Number(number) => number.as_f64().map(|value| vec![value]),
        Value::Bool(flag) => Some(vec![if *flag { 1.0 } else { 0.0 }]),
        Value::String(text) => {
            parse_hex(text).or_else(|| text.trim().parse().ok().map(|v| vec![v]))
        }
        Value::Array(items) if items.first().is_some_and(|item| item.get("time").is_some()) => {
            sample_keys(items, time)
        }
        Value::Array(items) => items
            .iter()
            .map(|item| item.as_f64())
            .collect::<Option<Vec<f64>>>(),
        Value::Object(map) => {
            if let Some(inner) = map.get("value") {
                return sample_value(inner, time);
            }
            let pick = |keys: &[&str]| -> Option<Vec<f64>> {
                let mut out = Vec::new();
                for key in keys {
                    match map.get(*key).and_then(Value::as_f64) {
                        Some(value) => out.push(value),
                        None if out.len() >= 2 => break,
                        None => return None,
                    }
                }
                Some(out)
            };
            pick(&["r", "g", "b", "a"]).or_else(|| pick(&["x", "y", "z"]))
        }
        Value::Null => None,
    }
}

fn sample_keys(items: &[Value], time: f64) -> Option<Vec<f64>> {
    let keys: Vec<(f64, Vec<f64>, bool)> = items
        .iter()
        .filter_map(|item| {
            let at = item.get("time")?.as_f64()?;
            let values = sample_value(item.get("value")?, at)?;
            let hold = item.get("hold").and_then(Value::as_bool).unwrap_or(false);
            Some((at, values, hold))
        })
        .collect();
    let first = keys.first()?;
    if time <= first.0 {
        return Some(first.1.clone());
    }
    for pair in keys.windows(2) {
        let (start, end) = (&pair[0], &pair[1]);
        if time < end.0 {
            if start.2 || end.0 <= start.0 {
                return Some(start.1.clone());
            }
            let t = (time - start.0) / (end.0 - start.0);
            return Some(
                start
                    .1
                    .iter()
                    .zip(&end.1)
                    .map(|(a, b)| a + (b - a) * t)
                    .collect(),
            );
        }
    }
    keys.last().map(|key| key.1.clone())
}

/// The layer's transform at its in point, mapping layer pixels to storyboard
/// coordinates (see `crate::after_effects` for the units).
#[derive(Debug, Clone, Copy)]
pub(super) struct LayerSpace {
    pub(super) position: Vec2,
    pub(super) anchor: Vec2,
    pub(super) scale: Vec2,
    pub(super) rotation: f64,
    /// The layer size in pixels.
    pub(super) size: Vec2,
}

fn channel_at(layer: &AeLayer, property: &str, axis: &str, time: f64) -> Option<f64> {
    let keys = super::super::after_effects::channel(layer, property, axis);
    crate::after_effects::sample_channel_keyframes(keys, time).map(|(value, _)| value)
}

impl LayerSpace {
    pub(super) fn of(comp: &AeItem, layer: &AeLayer) -> Self {
        let time = layer.start_time;
        let size = layer
            .solid
            .as_ref()
            .filter(|solid| solid.bitmap_width > 0 && solid.bitmap_height > 0)
            .map(|solid| {
                Vec2::new(
                    f64::from(solid.bitmap_width),
                    f64::from(solid.bitmap_height),
                )
            })
            .unwrap_or_else(|| {
                Vec2::new(f64::from(comp.width.max(1)), f64::from(comp.height.max(1)))
            });
        let field = if comp.height == 0 {
            1.0
        } else {
            480.0 / f64::from(comp.height)
        };
        LayerSpace {
            position: Vec2::new(
                channel_at(layer, "position", "x", time).unwrap_or(320.0),
                channel_at(layer, "position", "y", time).unwrap_or(240.0),
            ),
            anchor: Vec2::new(
                channel_at(layer, "anchorPoint", "x", time).unwrap_or(size.x / 2.0),
                channel_at(layer, "anchorPoint", "y", time).unwrap_or(size.y / 2.0),
            ),
            scale: Vec2::new(
                channel_at(layer, "scale", "x", time).unwrap_or(field),
                channel_at(layer, "scale", "y", time).unwrap_or(field),
            ),
            rotation: channel_at(layer, "rotation", "", time).unwrap_or(0.0),
            size,
        }
    }

    /// A layer-pixel offset in storyboard units (scaled and rotated).
    pub(super) fn vector(&self, offset: Vec2) -> Vec2 {
        let scaled = Vec2::new(offset.x * self.scale.x, offset.y * self.scale.y);
        let (sin, cos) = self.rotation.sin_cos();
        Vec2::new(
            scaled.x * cos - scaled.y * sin,
            scaled.x * sin + scaled.y * cos,
        )
    }

    /// A layer-pixel point in storyboard coordinates.
    pub(super) fn point(&self, point: Vec2) -> Vec2 {
        self.position + self.vector(point - self.anchor)
    }

    /// A layer-pixel length in storyboard units.
    pub(super) fn length(&self, pixels: f64) -> f64 {
        pixels * (self.scale.x.abs() + self.scale.y.abs()) / 2.0
    }
}
