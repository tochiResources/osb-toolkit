//! Normalization of engine metadata (3D primitives and Puppet pins) from
//! layer types, effects and JSON data.

use super::{AeEffect, AeLayer, AeLayerType, AePrimitive3d, AeProject, AePuppet, AePuppetPin};

fn primitive_kind(name: &str) -> &'static str {
    let lower = name.to_ascii_lowercase();
    ["cylinder", "sphere", "plane", "torus", "cone", "cube"]
        .iter()
        .copied()
        .find(|kind| lower.contains(kind))
        .unwrap_or("cube")
}

fn infer_primitive(layer: &AeLayer) -> Option<AePrimitive3d> {
    if let Some(primitive) = &layer.primitive {
        return Some(primitive.clone());
    }
    if layer.layer_type != AeLayerType::ThreeD {
        return None;
    }
    Some(AePrimitive3d {
        kind: primitive_kind(&layer.name).to_string(),
        ..AePrimitive3d::default()
    })
}

fn number(value: &serde_json::Value) -> Option<f64> {
    value
        .as_f64()
        .or_else(|| value.as_array()?.first()?.as_f64())
        .or_else(|| value.as_str()?.trim().parse::<f64>().ok())
}

fn point(value: &serde_json::Value) -> Option<Vec<f64>> {
    let array = value.as_array()?;
    let values: Vec<f64> = array
        .iter()
        .filter_map(|item| item.as_f64().or_else(|| item.as_array()?.first()?.as_f64()))
        .collect();
    (values.len() >= 2).then_some(values)
}

fn object_lookup<'a>(
    value: &'a serde_json::Value,
    hints: &[&str],
) -> Option<&'a serde_json::Value> {
    let map = value.as_object()?;
    map.iter().find_map(|(key, value)| {
        let lower = key.to_ascii_lowercase();
        hints
            .iter()
            .any(|hint| lower == *hint || lower.contains(hint))
            .then_some(value)
    })
}

fn parse_pin(value: &serde_json::Value) -> Option<AePuppetPin> {
    let position = object_lookup(value, &["position", "pos"])
        .and_then(point)
        .or_else(|| point(value))?;
    let rest_position = object_lookup(value, &["restposition", "rest_position", "rest"])
        .and_then(point)
        .or_else(|| Some(position.clone()));
    let name = object_lookup(value, &["name"])
        .and_then(serde_json::Value::as_str)
        .map(str::to_string);
    let starch = object_lookup(value, &["starch"])
        .and_then(number)
        .unwrap_or(0.0);
    let bend = object_lookup(value, &["bend"])
        .and_then(number)
        .unwrap_or(0.0);
    Some(AePuppetPin {
        name,
        position,
        rest_position,
        starch,
        bend,
        advanced: object_lookup(value, &["advanced"]).cloned(),
        overlap: object_lookup(value, &["overlap"]).cloned(),
    })
}

fn collect_pins(value: &serde_json::Value, out: &mut Vec<AePuppetPin>) {
    match value {
        serde_json::Value::Object(map) => {
            for (key, child) in map {
                let lower = key.to_ascii_lowercase();
                if lower == "pins" || lower.ends_with("pins") {
                    if let Some(items) = child.as_array() {
                        for item in items {
                            if let Some(pin) = parse_pin(item) {
                                if !out.iter().any(|existing| existing.name == pin.name) {
                                    out.push(pin);
                                }
                            }
                        }
                        continue;
                    }
                }
                collect_pins(child, out);
            }
        }
        serde_json::Value::Array(items) => {
            for item in items {
                collect_pins(item, out);
            }
        }
        _ => {}
    }
}

fn infer_puppet(effects: &[AeEffect]) -> Option<AePuppet> {
    for effect in effects {
        let label = format!(
            "{} {} {}",
            effect.match_name,
            effect.effect_type,
            effect.display_name.clone().unwrap_or_default()
        )
        .to_ascii_lowercase();
        if !(label.contains("puppet") || label.contains("freepin")) {
            continue;
        }
        let mut pins = Vec::new();
        for value in [
            effect.arbitrary.as_ref(),
            effect.params.as_ref(),
            effect.defaults.as_ref(),
        ]
        .into_iter()
        .flatten()
        {
            collect_pins(value, &mut pins);
        }
        let mesh = effect.arbitrary.clone().or_else(|| effect.params.clone());
        if !pins.is_empty() || mesh.is_some() {
            return Some(AePuppet {
                enabled: effect.enabled,
                pins,
                mesh,
            });
        }
    }
    None
}

pub(super) fn normalize_engine_extras(project: &mut AeProject) {
    for item in &mut project.items {
        for layer in &mut item.layers {
            if layer.primitive.is_none() {
                layer.primitive = infer_primitive(layer);
            }
            if layer.puppet.is_none() {
                layer.puppet = infer_puppet(&layer.effects);
            }
        }
    }
}
