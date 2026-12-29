//! Descriptor constructors and selectors for the project expression host.

use super::project_host::ExprSession;
use super::value::Value;
use crate::after_effects::{AeItem, AeLayer, AeProject};

pub(super) fn object_field<'a>(value: &'a Value, key: &str) -> Option<&'a Value> {
    value.as_object()?.get(key)
}

pub(super) fn object_kind(value: &Value) -> Option<&str> {
    object_field(value, "__kind").and_then(Value::as_str)
}

pub(super) fn string_field(value: &Value, key: &str) -> Option<String> {
    object_field(value, key).map(Value::to_string_value)
}

pub(super) fn number_field(value: &Value, key: &str) -> Option<usize> {
    object_field(value, key)
        .map(Value::to_number)
        .filter(|value| value.is_finite() && *value >= 1.0)
        .map(|value| value as usize - 1)
}

pub(super) fn comp_descriptor(name: &str) -> Value {
    Value::object([
        ("__kind", Value::String("comp".into())),
        ("name", Value::String(name.into())),
    ])
}

pub(super) fn layer_descriptor(comp: &str, layer_pos: usize, layer: &AeLayer) -> Value {
    Value::object([
        ("__kind", Value::String("layer".into())),
        ("comp", Value::String(comp.into())),
        ("layer_pos", Value::Number((layer_pos + 1) as f64)),
        ("name", Value::String(layer.name.clone())),
    ])
}

pub(super) fn transform_descriptor(comp: &str, layer_pos: usize) -> Value {
    Value::object([
        ("__kind", Value::String("transform".into())),
        ("comp", Value::String(comp.into())),
        ("layer_pos", Value::Number((layer_pos + 1) as f64)),
    ])
}

pub(super) fn property_descriptor(
    comp: &str,
    layer_pos: usize,
    property: &str,
    axis: &str,
    value: Value,
) -> Value {
    let mut map = std::collections::BTreeMap::new();
    map.insert("__kind".into(), Value::String("property".into()));
    map.insert("comp".into(), Value::String(comp.into()));
    map.insert("layer_pos".into(), Value::Number((layer_pos + 1) as f64));
    map.insert("property".into(), Value::String(property.into()));
    map.insert("axis".into(), Value::String(axis.into()));
    map.insert(Value::BOXED_VALUE.into(), value.unboxed().clone());
    Value::Object(map)
}

pub(super) fn markers_descriptor(comp: &str, layer_pos: Option<usize>) -> Value {
    let mut map = std::collections::BTreeMap::new();
    map.insert("__kind".into(), Value::String("markers".into()));
    map.insert("comp".into(), Value::String(comp.into()));
    if let Some(pos) = layer_pos {
        map.insert("layer_pos".into(), Value::Number((pos + 1) as f64));
    }
    Value::Object(map)
}

pub(super) fn text_descriptor(comp: &str, layer_pos: usize) -> Value {
    Value::object([
        ("__kind", Value::String("text".into())),
        ("comp", Value::String(comp.into())),
        ("layer_pos", Value::Number((layer_pos + 1) as f64)),
    ])
}

pub(super) fn source_text_descriptor(comp: &str, layer_pos: usize, input: String) -> Value {
    let mut map = std::collections::BTreeMap::new();
    map.insert("__kind".into(), Value::String("textSource".into()));
    map.insert("comp".into(), Value::String(comp.into()));
    map.insert("layer_pos".into(), Value::Number((layer_pos + 1) as f64));
    map.insert(Value::BOXED_VALUE.into(), Value::String(input));
    Value::Object(map)
}

pub(super) fn footage_descriptor(item: &AeItem) -> Value {
    Value::object([
        ("__kind", Value::String("footage".into())),
        ("name", Value::String(item.name.clone())),
        ("width", Value::Number(f64::from(item.width))),
        ("height", Value::Number(f64::from(item.height))),
        ("duration", Value::Number(item.duration / 1000.0)),
        ("frameRate", Value::Number(item.frame_rate)),
        ("path", Value::String(item.path.clone().unwrap_or_default())),
    ])
}

pub(super) fn find_comp(project: &AeProject, selector: &Value) -> Option<usize> {
    match selector.unboxed() {
        Value::Number(number) => project
            .items
            .iter()
            .enumerate()
            .find(|(_, item)| item.id == *number as u32)
            .map(|(index, _)| index)
            .or_else(|| {
                project.items.iter().enumerate().find_map(|(index, item)| {
                    (item.kind == crate::after_effects::AeItemKind::Composition
                        && item.id == *number as u32)
                        .then_some(index)
                })
            }),
        other => {
            let name = other.to_string_value();
            project
                .items
                .iter()
                .enumerate()
                .find(|(_, item)| item.name == name)
                .map(|(index, _)| index)
        }
    }
}

pub(super) fn find_layer(comp: &AeItem, selector: &Value) -> Option<usize> {
    match selector.unboxed() {
        Value::Number(number) => {
            let wanted = number.round() as u32;
            comp.layers
                .iter()
                .position(|layer| layer.index == wanted)
                .or_else(|| {
                    let pos = number.round().max(1.0) as usize;
                    (pos >= 1 && pos <= comp.layers.len()).then_some(pos - 1)
                })
        }
        other => {
            let name = other.to_string_value();
            comp.layers.iter().position(|layer| layer.name == name)
        }
    }
}

pub(super) fn descriptor_comp_layer(
    session: &ExprSession<'_>,
    receiver: &Value,
) -> Option<(usize, usize)> {
    let comp_name = string_field(receiver, "comp")?;
    let comp_idx = session
        .project
        .items
        .iter()
        .position(|item| item.name == comp_name)?;
    let layer_pos = number_field(receiver, "layer_pos")?;
    Some((comp_idx, layer_pos))
}
