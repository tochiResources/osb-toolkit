//! Parameter parsing and curve helpers for Lumetri Color.

use osb_api::after_effects::AeEffect;

use super::effects::{find_param, hex_rgba, number_vec, sample_param};

pub(super) fn scoped_value(
    effect: &AeEffect,
    hints: &[&str],
    time_ms: f64,
) -> Option<serde_json::Value> {
    let params: Vec<(String, &serde_json::Value)> = effect
        .params
        .as_ref()
        .and_then(serde_json::Value::as_object)
        .map(|map| {
            map.iter()
                .map(|(key, value)| (key.to_ascii_lowercase(), value))
                .collect()
        })
        .unwrap_or_default();
    if !params.is_empty() {
        let sample = |value: &serde_json::Value| {
            let sampled = sample_param(value, time_ms);
            (!sampled.is_null()).then_some(sampled)
        };
        // Exact keys first, then path suffixes (`.../whiteBalance/temperature`),
        // then numeric parameter ids (`ADBE Lumetri-0011`).
        for hint in hints {
            let hint = hint.to_ascii_lowercase();
            if let Some((_, value)) = params.iter().find(|(key, _)| key == &hint) {
                if let Some(sampled) = sample(value) {
                    return Some(sampled);
                }
            }
        }
        for hint in hints {
            let hint = hint.to_ascii_lowercase();
            let suffix = format!("/{hint}");
            if let Some((_, value)) = params
                .iter()
                .find(|(key, _)| key.ends_with(&suffix) || key.ends_with(&format!("-{hint}")))
            {
                if let Some(sampled) = sample(value) {
                    return Some(sampled);
                }
            }
        }
        for hint in hints {
            let hint = hint.to_ascii_lowercase();
            if hint.chars().all(|ch| ch.is_ascii_digit()) {
                if let Some((_, value)) = params
                    .iter()
                    .find(|(key, _)| key.ends_with(&hint) || key.contains(&format!("-{hint}")))
                {
                    if let Some(sampled) = sample(value) {
                        return Some(sampled);
                    }
                }
            }
        }
        // Finally parameter definitions/defaults (display names such as "Hue Center").
        return scoped_value_from_definitions(effect, hints, time_ms);
    }
    find_param(effect, hints, None, time_ms)
}

pub(super) fn scoped_value_from_definitions(
    effect: &AeEffect,
    hints: &[&str],
    time_ms: f64,
) -> Option<serde_json::Value> {
    let sample = |value: &serde_json::Value| {
        let sampled = sample_param(value, time_ms);
        (!sampled.is_null()).then_some(sampled)
    };
    if let Some(definitions) = effect
        .param_definitions
        .as_ref()
        .and_then(serde_json::Value::as_array)
    {
        for hint in hints {
            let hint = hint.to_ascii_lowercase();
            for definition in definitions {
                let match_name = definition
                    .get("matchName")
                    .and_then(serde_json::Value::as_str)
                    .map(str::to_ascii_lowercase);
                let name = definition
                    .get("name")
                    .and_then(serde_json::Value::as_str)
                    .map(str::to_ascii_lowercase);
                let matched = match_name
                    .as_deref()
                    .is_some_and(|value| value == hint || value.ends_with(&format!("/{hint}")))
                    || name.as_deref().is_some_and(|value| value == hint);
                if !matched {
                    continue;
                }
                if let Some(sampled) = definition
                    .get("value")
                    .and_then(sample)
                    .or_else(|| definition.get("default").and_then(sample))
                {
                    return Some(sampled);
                }
            }
        }
    }
    if let Some(defaults) = effect
        .defaults
        .as_ref()
        .and_then(serde_json::Value::as_object)
    {
        for hint in hints {
            let hint = hint.to_ascii_lowercase();
            for (key, value) in defaults {
                let key = key.to_ascii_lowercase();
                if key == hint || key.ends_with(&format!("/{hint}")) {
                    if let Some(sampled) = sample(value) {
                        return Some(sampled);
                    }
                }
            }
        }
    }
    find_param(effect, hints, None, time_ms)
}

pub(super) fn tint_offset(color: [f64; 4]) -> [f32; 3] {
    let [r, g, b] = [color[0], color[1], color[2]];
    let scale = if r > 1.0001 || g > 1.0001 || b > 1.0001 {
        1.0 / 255.0
    } else {
        1.0
    };
    let (r, g, b) = ((r * scale) as f32, (g * scale) as f32, (b * scale) as f32);
    let l = (r + g + b) / 3.0;
    [r - l, g - l, b - l]
}

pub(super) fn parse_color(value: &serde_json::Value, default: [f64; 4]) -> [f64; 4] {
    if let Some(text) = value.as_str() {
        return hex_rgba(text).unwrap_or(default);
    }
    let values = number_vec(value);
    if values.len() < 3 {
        return default;
    }
    let scaled = values.iter().any(|channel| *channel > 1.000_001);
    let norm = |channel: f64| {
        if scaled {
            (channel / 255.0).clamp(0.0, 1.0)
        } else {
            channel.clamp(0.0, 1.0)
        }
    };
    [
        norm(values[0]),
        norm(values[1]),
        norm(values[2]),
        values.get(3).map_or(1.0, |alpha| norm(*alpha)),
    ]
}

pub(super) fn parse_points(text: &str) -> Vec<(f32, f32)> {
    let mut points: Vec<(f32, f32)> = text
        .split(|ch: char| ch.is_whitespace() || ch == ';')
        .filter_map(|token| {
            let (x, y) = token.split_once(',')?;
            let x = x.trim().parse::<f32>().ok()?;
            let y = y.trim().parse::<f32>().ok()?;
            (x.is_finite() && y.is_finite()).then_some((x, y))
        })
        .collect();
    points.sort_by(|a, b| a.0.total_cmp(&b.0));
    points.dedup_by(|a, b| (a.0 - b.0).abs() < 1e-5);
    points
}

pub(super) fn curve_lut(text: Option<&str>) -> Option<Vec<f32>> {
    let points = parse_points(text.unwrap_or_default());
    if points.len() < 2 || points.iter().all(|(x, y)| (x - y).abs() < 1e-5) {
        return None;
    }
    let mut lut = Vec::with_capacity(256);
    for index in 0..256 {
        let x = index as f32 / 255.0;
        let y = if x <= points[0].0 {
            points[0].1
        } else if x >= points[points.len() - 1].0 {
            points[points.len() - 1].1
        } else {
            points
                .windows(2)
                .find(|pair| x <= pair[1].0)
                .map(|pair| {
                    let span = (pair[1].0 - pair[0].0).max(1e-6);
                    let t = ((x - pair[0].0) / span).clamp(0.0, 1.0);
                    let t = t * t * (3.0 - 2.0 * t);
                    pair[0].1 + (pair[1].1 - pair[0].1) * t
                })
                .unwrap_or(points[points.len() - 1].1)
        };
        lut.push(y.clamp(0.0, 1.0));
    }
    Some(lut)
}
