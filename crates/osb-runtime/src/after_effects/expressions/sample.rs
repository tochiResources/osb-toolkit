//! Expression sampling and deterministic baking into normalized channels.

use crate::after_effects::{AeChannel, AeDiagnostic, AeExpression, AeKeyframe, AeLayer, AeProject};
use crate::animations::OsbEasing;

use super::project_host::{canonical_property, evaluate_property, ExprSession};
use super::random::property_seed;
use super::value::Value;
use super::{ExprContext, ExprError, ExprLimits, ExprResult};

/// How evaluation errors should behave when baking.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum ExpressionErrorPolicy {
    /// Record a diagnostic and keep the keyed values.
    #[default]
    Fallback,
    /// Keep the keyed values without adding an error diagnostic.
    Ignore,
}

/// Options controlling expression sampling during storyboard baking.
#[derive(Debug, Clone, PartialEq)]
pub struct ExpressionOptions {
    pub enabled: bool,
    pub sample_step_ms: f64,
    pub max_steps: u32,
    pub error_policy: ExpressionErrorPolicy,
    pub limits: ExprLimits,
}

impl Default for ExpressionOptions {
    fn default() -> Self {
        ExpressionOptions {
            enabled: true,
            sample_step_ms: 1000.0 / 60.0,
            max_steps: 10_000,
            error_policy: ExpressionErrorPolicy::Fallback,
            limits: ExprLimits::default(),
        }
    }
}

/// Sample a normalized AE keyframe list at a time in milliseconds.
pub fn sample_channel_keyframes(
    keys: &[AeKeyframe],
    time_ms: f64,
) -> Option<(f64, Option<String>)> {
    let first = keys.first()?;
    if keys.len() == 1 || time_ms <= first.time {
        return Some((first.value, first.text.clone()));
    }
    let last = keys.last()?;
    if time_ms >= last.time {
        return Some((last.value, last.text.clone()));
    }
    let index = keys
        .partition_point(|key| key.time <= time_ms)
        .saturating_sub(1)
        .min(keys.len() - 2);
    let a = &keys[index];
    let b = &keys[index + 1];
    if a.hold {
        return Some((a.value, a.text.clone()));
    }
    let duration = (b.time - a.time).max(1e-12);
    let progress = ((time_ms - a.time) / duration).clamp(0.0, 1.0);
    let eased = match a.bezier {
        Some(bezier) => bezier.apply(progress),
        None => f64::from(a.easing.apply(progress as f32)),
    };
    let value = a.value + (b.value - a.value) * eased;
    let text = match (&a.text, &b.text) {
        (Some(a_text), Some(b_text)) => blend_hex(a_text, b_text, eased),
        (Some(a_text), None) => Some(a_text.clone()),
        (None, Some(b_text)) => Some(b_text.clone()),
        (None, None) => None,
    };
    Some((value, text))
}

fn parse_hex(text: &str) -> [f64; 3] {
    let hex = text.trim().trim_start_matches('#');
    let byte = |index: usize| -> f64 {
        hex.get(index..index + 2)
            .and_then(|digits| u8::from_str_radix(digits, 16).ok())
            .map_or(255.0, f64::from)
    };
    [byte(0), byte(2), byte(4)]
}

fn blend_hex(a: &str, b: &str, t: f64) -> Option<String> {
    if !a
        .trim_start_matches('#')
        .chars()
        .all(|c| c.is_ascii_hexdigit())
        || !b
            .trim_start_matches('#')
            .chars()
            .all(|c| c.is_ascii_hexdigit())
    {
        return None;
    }
    let (a, b) = (parse_hex(a), parse_hex(b));
    let channel = |index: usize| -> u8 {
        (a[index] + (b[index] - a[index]) * t)
            .round()
            .clamp(0.0, 255.0) as u8
    };
    Some(format!(
        "#{:02x}{:02x}{:02x}",
        channel(0),
        channel(1),
        channel(2)
    ))
}

fn color_to_hex(value: &Value) -> Option<String> {
    if let Value::String(text) = value.unboxed() {
        return Some(text.clone());
    }
    let values = value.as_numeric_array()?;
    let [r, g, b] = values.as_slice() else {
        return None;
    };
    let scale = if values.iter().any(|value| *value > 1.000_001) {
        1.0
    } else {
        255.0
    };
    let byte = |value: f64| (value * scale).round().clamp(0.0, 255.0) as u8;
    Some(format!("#{:02x}{:02x}{:02x}", byte(*r), byte(*g), byte(*b)))
}

fn component_index(axis: &str) -> usize {
    match axis {
        "y" => 1,
        "z" => 2,
        _ => 0,
    }
}

fn result_to_keyframe(
    result: &Value,
    canonical: &str,
    axis: &str,
    time_ms: f64,
) -> ExprResult<AeKeyframe> {
    if matches!(canonical, "fillcolor" | "strokecolor") {
        let Some(text) = color_to_hex(result) else {
            return Err(ExprError::Type(
                "color expression must return a hex string or RGB array".into(),
            ));
        };
        return Ok(AeKeyframe {
            time: time_ms,
            value: 0.0,
            text: Some(text),
            ..AeKeyframe::default()
        });
    }
    let unboxed = result.unboxed();
    let value = match unboxed {
        Value::Number(number) => *number,
        Value::Bool(flag) => f64::from(u8::from(*flag)),
        Value::Null => 0.0,
        Value::Array(items) => items
            .get(component_index(axis))
            .map(Value::to_number)
            .unwrap_or(0.0),
        Value::String(text) => text.trim().parse::<f64>().map_err(|_| {
            ExprError::Type("numeric expression returned a non-numeric string".into())
        })?,
        Value::Undefined => return Err(ExprError::Type("expression returned undefined".into())),
        Value::Object(_) => {
            return Err(ExprError::Type(
                "expression returned an object where a number was expected".into(),
            ))
        }
    };
    if value.is_nan() {
        return Err(ExprError::Type("expression returned NaN".into()));
    }
    Ok(AeKeyframe {
        time: time_ms,
        value,
        text: None,
        easing: OsbEasing::None,
        bezier: None,
        hold: false,
    })
}

fn channel_property_name(canonical: &str) -> String {
    match canonical {
        "fillcolor" => "fillColor".to_string(),
        "strokecolor" => "strokeColor".to_string(),
        other => other.to_string(),
    }
}

fn channel_axis(channel: &AeChannel) -> String {
    if !channel.axis.is_empty() {
        channel.axis.clone()
    } else {
        canonical_property(&channel.property).1.unwrap_or_default()
    }
}

fn find_channel_index(layer: &AeLayer, canonical: &str, axis: &str) -> Option<usize> {
    layer.channels.iter().position(|channel| {
        canonical_property(&channel.property).0 == canonical && channel_axis(channel) == axis
    })
}

struct TargetChannel {
    canonical: String,
    axis: String,
    vector_expression: bool,
}

fn resolve_targets(layer: &AeLayer, expression: &AeExpression) -> Vec<TargetChannel> {
    let property = if !expression.property.is_empty() {
        expression.property.as_str()
    } else {
        expression.match_name.as_deref().unwrap_or_default()
    };
    let (canonical, property_axis_hint) = canonical_property(property);
    let expression_axis = if !expression.axis.is_empty() {
        expression.axis.clone()
    } else {
        property_axis_hint.unwrap_or_default()
    };
    if matches!(canonical.as_str(), "position" | "scale" | "anchorpoint") {
        if !expression_axis.is_empty() {
            return vec![TargetChannel {
                canonical,
                axis: expression_axis,
                vector_expression: false,
            }];
        }
        let mut axes: Vec<String> = layer
            .channels
            .iter()
            .filter(|channel| canonical_property(&channel.property).0 == canonical)
            .map(channel_axis)
            .filter(|axis| !axis.is_empty())
            .collect();
        axes.sort_by_key(|axis| match axis.as_str() {
            "x" => 0,
            "y" => 1,
            "z" => 2,
            _ => 3,
        });
        axes.dedup();
        if axes.is_empty() {
            axes = vec!["x".to_string(), "y".to_string()];
        }
        return axes
            .into_iter()
            .map(|axis| TargetChannel {
                canonical: canonical.clone(),
                axis,
                vector_expression: true,
            })
            .collect();
    }
    let existing_axis = find_channel_index(layer, &canonical, "")
        .map(|index| channel_axis(&layer.channels[index]))
        .unwrap_or_default();
    let axis = if !expression_axis.is_empty() {
        expression_axis
    } else {
        existing_axis
    };
    vec![TargetChannel {
        canonical,
        axis,
        vector_expression: false,
    }]
}

fn sample_times(start_ms: f64, end_ms: f64, options: &ExpressionOptions) -> ExprResult<Vec<f64>> {
    let start = start_ms;
    let mut end = end_ms.max(start_ms);
    if end - start < 1e-9 {
        end = start + 1000.0;
    }
    let step = options.sample_step_ms.max(0.001);
    let segments = ((end - start) / step).ceil() as u64;
    let count = segments + 1;
    let max_steps = u64::from(options.max_steps.max(2));
    if count > max_steps {
        return Err(ExprError::Budget(format!(
            "expression sampling needs {count} steps (limit {max_steps})"
        )));
    }
    let mut times = Vec::with_capacity(count as usize);
    for index in 0..count {
        let time = if index + 1 == count {
            end
        } else {
            (start + index as f64 * step).min(end)
        };
        times.push(time);
    }
    Ok(times)
}

fn json_number(value: &serde_json::Value) -> Option<f64> {
    match value {
        serde_json::Value::Number(number) => number.as_f64(),
        serde_json::Value::Array(items) => items.first().and_then(json_number),
        serde_json::Value::String(text) => text.trim().parse::<f64>().ok(),
        _ => None,
    }
}

fn sample_json_value(value: &serde_json::Value, time_ms: f64) -> serde_json::Value {
    let serde_json::Value::Array(items) = value else {
        return value.clone();
    };
    let keyed = !items.is_empty()
        && items.iter().all(|item| {
            item.as_object()
                .is_some_and(|map| map.contains_key("time") && map.contains_key("value"))
        });
    if !keyed {
        return value.clone();
    }
    let keys: Vec<(f64, &serde_json::Value)> = items
        .iter()
        .filter_map(|item| Some((item.get("time")?.as_f64()?, item.get("value")?)))
        .collect();
    if keys.is_empty() {
        return serde_json::Value::Null;
    }
    if time_ms <= keys[0].0 {
        return keys[0].1.clone();
    }
    if let Some(last) = keys.last().filter(|last| time_ms >= last.0) {
        return last.1.clone();
    }
    for pair in keys.windows(2) {
        if time_ms <= pair[1].0 {
            let span = (pair[1].0 - pair[0].0).max(1e-9);
            let t = ((time_ms - pair[0].0) / span).clamp(0.0, 1.0);
            let a = json_number(pair[0].1);
            let b = json_number(pair[1].1);
            if let (Some(a), Some(b)) = (a, b) {
                return serde_json::json!(a + (b - a) * t);
            }
            return if t < 0.5 {
                pair[0].1.clone()
            } else {
                pair[1].1.clone()
            };
        }
    }
    keys.last()
        .map(|last| last.1.clone())
        .unwrap_or(serde_json::Value::Null)
}

fn json_to_value(value: &serde_json::Value) -> Value {
    match value {
        serde_json::Value::Null => Value::Null,
        serde_json::Value::Bool(flag) => Value::Bool(*flag),
        serde_json::Value::Number(number) => Value::Number(number.as_f64().unwrap_or(0.0)),
        serde_json::Value::String(text) => Value::String(text.clone()),
        serde_json::Value::Array(items) => Value::Array(items.iter().map(json_to_value).collect()),
        serde_json::Value::Object(map) => Value::Object(
            map.iter()
                .map(|(key, value)| (key.clone(), json_to_value(value)))
                .collect(),
        ),
    }
}

fn value_to_json(value: &Value) -> serde_json::Value {
    match value.unboxed() {
        Value::Undefined | Value::Null => serde_json::Value::Null,
        Value::Bool(flag) => serde_json::json!(flag),
        Value::Number(number) => serde_json::json!(number),
        Value::String(text) => serde_json::json!(text),
        Value::Array(items) => serde_json::Value::Array(items.iter().map(value_to_json).collect()),
        Value::Object(map) => serde_json::Value::Object(
            map.iter()
                .filter(|(key, _)| key.as_str() != Value::BOXED_VALUE)
                .map(|(key, value)| (key.clone(), value_to_json(value)))
                .collect(),
        ),
    }
}

fn effect_param_lookup(
    effect: &crate::after_effects::AeEffect,
    expression: &AeExpression,
) -> Option<(String, serde_json::Value)> {
    let wanted = if !expression.property.is_empty() {
        expression.property.as_str()
    } else {
        expression.match_name.as_deref().unwrap_or_default()
    };
    let compact = |text: &str| -> String {
        text.chars()
            .filter(|ch| !matches!(ch, ' ' | '_' | '-'))
            .flat_map(char::to_lowercase)
            .collect()
    };
    let wanted_compact = compact(wanted);
    let matches = |name: &str| {
        name.eq_ignore_ascii_case(wanted)
            || compact(name) == wanted_compact
            || expression
                .match_name
                .as_deref()
                .is_some_and(|match_name| name.eq_ignore_ascii_case(match_name))
    };
    if let Some(map) = effect
        .params
        .as_ref()
        .and_then(serde_json::Value::as_object)
    {
        if let Some((key, value)) = map.iter().find(|(key, _)| matches(key)) {
            return Some((key.clone(), value.clone()));
        }
    }
    if let Some(definitions) = effect
        .param_definitions
        .as_ref()
        .and_then(serde_json::Value::as_array)
    {
        for definition in definitions {
            let match_name = definition
                .get("matchName")
                .and_then(serde_json::Value::as_str);
            let name = definition.get("name").and_then(serde_json::Value::as_str);
            if match_name.is_some_and(matches) || name.is_some_and(matches) {
                let key = match_name.or(name).unwrap_or(wanted).to_string();
                let value = definition
                    .get("value")
                    .or_else(|| definition.get("default"))
                    .cloned()
                    .unwrap_or(serde_json::Value::Null);
                return Some((key, value));
            }
        }
    }
    if let Some(map) = effect
        .defaults
        .as_ref()
        .and_then(serde_json::Value::as_object)
    {
        if let Some((key, value)) = map.iter().find(|(key, _)| matches(key)) {
            return Some((key.clone(), value.clone()));
        }
    }
    (!wanted.is_empty()).then(|| (wanted.to_string(), serde_json::Value::Null))
}

fn path_json_from_value(value: &Value) -> Option<serde_json::Value> {
    let json = value_to_json(value);
    let object = json.as_object()?;
    let closed = object
        .get("closed")
        .and_then(serde_json::Value::as_bool)
        .unwrap_or(false);
    let points = object
        .get("vertices")
        .or_else(|| object.get("points"))?
        .as_array()?;
    let mut vertices = Vec::new();
    for point in points {
        if let Some(array) = point.as_array() {
            let x = array.first().and_then(json_number)?;
            let y = array.get(1).and_then(json_number)?;
            vertices.push(serde_json::json!({
                "position": [x, y],
                "inHandle": [x, y],
                "outHandle": [x, y],
            }));
        } else if point.is_object() {
            vertices.push(point.clone());
        }
    }
    (!vertices.is_empty()).then(|| {
        serde_json::json!({
            "closed": closed,
            "vertices": vertices,
        })
    })
}

#[allow(clippy::too_many_arguments)]
fn bake_effect_expression(
    original: &AeProject,
    project: &mut AeProject,
    session: &ExprSession<'_>,
    options: &ExpressionOptions,
    comp_idx: usize,
    layer_idx: usize,
    expression: &AeExpression,
    diagnostics: &mut Vec<AeDiagnostic>,
) {
    let comp = &original.items[comp_idx];
    let layer_info = &comp.layers[layer_idx];
    let Some(effect_index) = layer_info
        .effects
        .iter()
        .position(|effect| Some(effect.effect_index) == expression.effect_index)
        .or_else(|| {
            expression
                .effect_index
                .and_then(|index| index.checked_sub(1))
                .map(|index| index as usize)
                .filter(|index| *index < layer_info.effects.len())
        })
    else {
        if options.error_policy == ExpressionErrorPolicy::Fallback {
            diagnostics.push(diagnostic(
                comp,
                layer_info,
                &expression.property,
                "expression-unsupported",
                "effect parameter expression references a missing effect",
            ));
        }
        return;
    };
    let effect = &layer_info.effects[effect_index];
    let Some((param_key, base_param)) = effect_param_lookup(effect, expression) else {
        return;
    };
    if let Err(error) = session.parse(&expression.source) {
        if options.error_policy == ExpressionErrorPolicy::Fallback {
            diagnostics.push(diagnostic(
                comp,
                layer_info,
                &expression.property,
                &format!("expression-{}", error.kind()),
                &error.to_string(),
            ));
        }
        return;
    }
    let times = match sample_times(layer_info.start_time, layer_info.end_time, options) {
        Ok(times) => times,
        Err(error) => {
            if options.error_policy == ExpressionErrorPolicy::Fallback {
                diagnostics.push(diagnostic(
                    comp,
                    layer_info,
                    &expression.property,
                    "expression-budget",
                    &error.to_string(),
                ));
            }
            return;
        }
    };
    let mut samples = Vec::with_capacity(times.len());
    for time_ms in times {
        let base_json = sample_json_value(&base_param, time_ms);
        let ctx = ExprContext {
            time_seconds: time_ms / 1000.0,
            layer: layer_info.name.clone(),
            comp: comp.name.clone(),
            property: param_key.clone(),
            axis: expression.axis.clone(),
            value: json_to_value(&base_json),
            seed: property_seed(&layer_info.name, &param_key, 0),
        };
        let result = session
            .evaluate_source(&expression.source, &ctx, comp_idx, layer_idx)
            .map(|value| value_to_json(&value));
        match result {
            Ok(value) => samples.push(serde_json::json!({
                "time": time_ms,
                "value": value,
            })),
            Err(error) => {
                if options.error_policy == ExpressionErrorPolicy::Fallback {
                    diagnostics.push(diagnostic(
                        comp,
                        layer_info,
                        &expression.property,
                        &format!("expression-{}", error.kind()),
                        &error.to_string(),
                    ));
                }
                return;
            }
        }
    }
    let sampled = serde_json::Value::Array(samples);
    let effect = &mut project.items[comp_idx].layers[layer_idx].effects[effect_index];
    if !effect
        .params
        .as_ref()
        .is_some_and(serde_json::Value::is_object)
    {
        effect.params = Some(serde_json::Value::Object(serde_json::Map::new()));
    }
    if let Some(map) = effect
        .params
        .as_mut()
        .and_then(serde_json::Value::as_object_mut)
    {
        map.insert(param_key.clone(), sampled.clone());
    }
    if let Some(definitions) = effect
        .param_definitions
        .as_mut()
        .and_then(serde_json::Value::as_array_mut)
    {
        for definition in definitions {
            let matches = definition
                .get("matchName")
                .and_then(serde_json::Value::as_str)
                .is_some_and(|name| name == param_key)
                || definition
                    .get("name")
                    .and_then(serde_json::Value::as_str)
                    .is_some_and(|name| name.eq_ignore_ascii_case(&param_key));
            if matches {
                if let Some(object) = definition.as_object_mut() {
                    object.insert("value".to_string(), sampled.clone());
                    object.insert("animated".to_string(), serde_json::json!(true));
                }
            }
        }
    }
}

#[allow(clippy::too_many_arguments)]
fn bake_path_expression(
    original: &AeProject,
    project: &mut AeProject,
    session: &ExprSession<'_>,
    options: &ExpressionOptions,
    comp_idx: usize,
    layer_idx: usize,
    expression: &AeExpression,
    diagnostics: &mut Vec<AeDiagnostic>,
) -> bool {
    let comp = &original.items[comp_idx];
    let layer_info = &comp.layers[layer_idx];
    let lower = expression.property.to_ascii_lowercase();
    let match_lower = expression
        .match_name
        .as_deref()
        .unwrap_or_default()
        .to_ascii_lowercase();
    if !(lower.contains("mask")
        || lower.contains("path")
        || lower.contains("shape")
        || match_lower.contains("mask shape")
        || match_lower.contains("vector shape"))
    {
        return false;
    }
    if !layer_info.masks.is_empty() && !lower.contains("shape") && !lower.contains("vector") {
        // Mask path expression.
    } else if layer_info.masks.is_empty()
        && !layer_info
            .shapes
            .iter()
            .any(|shape| matches!(shape.shape_type.as_str(), "path" | "operator"))
    {
        return false;
    }
    if let Err(error) = session.parse(&expression.source) {
        if options.error_policy == ExpressionErrorPolicy::Fallback {
            diagnostics.push(diagnostic(
                comp,
                layer_info,
                &expression.property,
                &format!("expression-{}", error.kind()),
                &error.to_string(),
            ));
        }
        return true;
    }
    let times = match sample_times(layer_info.start_time, layer_info.end_time, options) {
        Ok(times) => times,
        Err(error) => {
            if options.error_policy == ExpressionErrorPolicy::Fallback {
                diagnostics.push(diagnostic(
                    comp,
                    layer_info,
                    &expression.property,
                    "expression-budget",
                    &error.to_string(),
                ));
            }
            return true;
        }
    };
    let mut samples: Vec<crate::after_effects::AeMaskPathKey> = Vec::new();
    for time_ms in times {
        let ctx = ExprContext {
            time_seconds: time_ms / 1000.0,
            layer: layer_info.name.clone(),
            comp: comp.name.clone(),
            property: expression.property.clone(),
            axis: expression.axis.clone(),
            value: Value::Null,
            seed: property_seed(&layer_info.name, &expression.property, 0),
        };
        let result = session.evaluate_source(&expression.source, &ctx, comp_idx, layer_idx);
        match result.ok().as_ref().and_then(path_json_from_value) {
            Some(path) => samples.push(crate::after_effects::AeMaskPathKey {
                time: time_ms,
                value: Some(path),
                easing: OsbEasing::None,
                hold: false,
            }),
            None => {
                if options.error_policy == ExpressionErrorPolicy::Fallback {
                    diagnostics.push(diagnostic(
                        comp,
                        layer_info,
                        &expression.property,
                        "expression-type",
                        "path expression did not return a path value",
                    ));
                }
                return true;
            }
        }
    }
    let layer = &mut project.items[comp_idx].layers[layer_idx];
    if let Some(mask) = layer.masks.first_mut() {
        mask.path_keys = samples.clone();
        if let Some(path) = mask.path_keys.first().and_then(|key| key.value.clone()) {
            mask.path = Some(path);
        }
    } else if let Some(shape) = layer
        .shapes
        .iter_mut()
        .find(|shape| matches!(shape.shape_type.as_str(), "path" | "operator"))
    {
        if let Some(path) = samples.first().and_then(|key| key.value.clone()) {
            shape.vertices_json = Some(serde_json::to_string(&path).unwrap_or_default());
            shape.shape_type = "path".to_string();
        }
        if samples.len() > 1 {
            let animated: Vec<serde_json::Value> = samples
                .iter()
                .filter_map(|key| {
                    Some(serde_json::json!({
                        "time": key.time,
                        "value": key.value.clone()?,
                    }))
                })
                .collect();
            let mut map = shape
                .operators
                .take()
                .and_then(|value| value.as_object().cloned())
                .unwrap_or_default();
            map.insert("pathKeys".to_string(), serde_json::Value::Array(animated));
            shape.operators = Some(serde_json::Value::Object(map));
        }
    }
    true
}

/// Bake all enabled layer expressions into sampled channels.
///
/// The project is cloned for cross-property queries so evaluation stays
/// deterministic and independent of traversal order. Applied expressions are
/// marked disabled to keep the bake idempotent.
pub fn bake_ae_expressions(
    project: &mut AeProject,
    options: &ExpressionOptions,
) -> Vec<AeDiagnostic> {
    if !options.enabled {
        return Vec::new();
    }
    let original = project.clone();
    let session = ExprSession::new(&original, options.limits);
    let mut diagnostics = Vec::new();
    let comp_count = original.items.len();
    for comp_idx in 0..comp_count {
        let layer_count = original.items[comp_idx].layers.len();
        for layer_idx in 0..layer_count {
            let expressions = original.items[comp_idx].layers[layer_idx]
                .expressions
                .clone();
            for (expression_idx, expression) in expressions.iter().enumerate() {
                if !expression.enabled || expression.disabled || expression.source.trim().is_empty()
                {
                    continue;
                }
                // Loop replays fold back into `L` groups when the layer bakes.
                if crate::import::loop_expression_windows(&expression.source).is_some() {
                    continue;
                }
                let mut mark_disabled = true;
                if expression.effect_index.is_some() {
                    bake_effect_expression(
                        &original,
                        project,
                        &session,
                        options,
                        comp_idx,
                        layer_idx,
                        expression,
                        &mut diagnostics,
                    );
                    mark_disabled = true;
                } else if bake_path_expression(
                    &original,
                    project,
                    &session,
                    options,
                    comp_idx,
                    layer_idx,
                    expression,
                    &mut diagnostics,
                ) {
                    // Path expressions populate mask path keys / shape paths.
                } else {
                    let targets =
                        resolve_targets(&original.items[comp_idx].layers[layer_idx], expression);
                    if targets.is_empty() {
                        let layer = &original.items[comp_idx].layers[layer_idx];
                        diagnostics.push(diagnostic(
                            &original.items[comp_idx],
                            layer,
                            &expression.property,
                            "expression-unsupported",
                            "expression property has no sampleable channel",
                        ));
                    } else if let Err(error) = session.parse(&expression.source) {
                        if options.error_policy == ExpressionErrorPolicy::Fallback {
                            let layer = &original.items[comp_idx].layers[layer_idx];
                            diagnostics.push(diagnostic(
                                &original.items[comp_idx],
                                layer,
                                &expression.property,
                                &format!("expression-{}", error.kind()),
                                &error.to_string(),
                            ));
                        }
                    } else {
                        let layer_info = &original.items[comp_idx].layers[layer_idx];
                        for target in &targets {
                            let times = match sample_times(
                                layer_info.start_time,
                                layer_info.end_time,
                                options,
                            ) {
                                Ok(times) => times,
                                Err(error) => {
                                    if options.error_policy == ExpressionErrorPolicy::Fallback {
                                        diagnostics.push(diagnostic(
                                            &original.items[comp_idx],
                                            layer_info,
                                            &expression.property,
                                            "expression-budget",
                                            &error.to_string(),
                                        ));
                                    }
                                    continue;
                                }
                            };
                            let base_axis = if target.vector_expression {
                                String::new()
                            } else if super::project_host::is_vector_property(&target.canonical) {
                                target.axis.clone()
                            } else {
                                String::new()
                            };
                            let context_axis = if target.vector_expression {
                                String::new()
                            } else if !expression.axis.is_empty() {
                                expression.axis.clone()
                            } else if super::project_host::is_vector_property(&target.canonical) {
                                target.axis.clone()
                            } else {
                                String::new()
                            };
                            let mut sampled = Vec::with_capacity(times.len());
                            let mut failed = None;
                            for time_ms in times {
                                let base = evaluate_property(
                                    &session,
                                    comp_idx,
                                    layer_idx,
                                    &target.canonical,
                                    &base_axis,
                                    time_ms / 1000.0,
                                    true,
                                )
                                .ok()
                                .flatten()
                                .unwrap_or_else(|| {
                                    Value::Number(
                                        if target.canonical == "opacity"
                                            || target.canonical == "scale"
                                        {
                                            1.0
                                        } else {
                                            0.0
                                        },
                                    )
                                });
                                let ctx = ExprContext {
                                    time_seconds: time_ms / 1000.0,
                                    layer: layer_info.name.clone(),
                                    comp: original.items[comp_idx].name.clone(),
                                    property: target.canonical.clone(),
                                    axis: context_axis.clone(),
                                    value: base,
                                    seed: property_seed(
                                        &layer_info.name,
                                        &target.canonical,
                                        component_index(&target.axis),
                                    ),
                                };
                                let result = session.evaluate_source(
                                    &expression.source,
                                    &ctx,
                                    comp_idx,
                                    layer_idx,
                                );
                                match result.and_then(|value| {
                                    result_to_keyframe(
                                        &value,
                                        &target.canonical,
                                        &target.axis,
                                        time_ms,
                                    )
                                }) {
                                    Ok(keyframe) => sampled.push(keyframe),
                                    Err(error) => {
                                        failed = Some(error);
                                        break;
                                    }
                                }
                            }
                            if let Some(error) = failed {
                                if options.error_policy == ExpressionErrorPolicy::Fallback {
                                    diagnostics.push(diagnostic(
                                        &original.items[comp_idx],
                                        layer_info,
                                        &expression.property,
                                        &format!("expression-{}", error.kind()),
                                        &error.to_string(),
                                    ));
                                }
                                continue;
                            }
                            let layer = &mut project.items[comp_idx].layers[layer_idx];
                            if let Some(index) =
                                find_channel_index(layer, &target.canonical, &target.axis)
                            {
                                layer.channels[index].keyframes = sampled;
                            } else {
                                let property = channel_property_name(&target.canonical);
                                layer.channels.push(AeChannel {
                                    property,
                                    axis: target.axis.clone(),
                                    keyframes: sampled,
                                });
                            }
                        }
                    }
                }
                let _ = mark_disabled;
                if let Some(expression) = project.items[comp_idx].layers[layer_idx]
                    .expressions
                    .get_mut(expression_idx)
                {
                    expression.enabled = false;
                    expression.disabled = true;
                    mark_disabled = false;
                }
                let _ = mark_disabled;
            }
        }
    }
    project.diagnostics.extend(diagnostics.clone());
    diagnostics
}

fn diagnostic(
    item: &crate::after_effects::AeItem,
    layer: &AeLayer,
    property: &str,
    kind: &str,
    message: &str,
) -> AeDiagnostic {
    AeDiagnostic {
        kind: kind.to_string(),
        message: format!("layer `{}` property `{property}`: {message}", layer.name),
        comp_id: item.ae_item_id,
        ae_layer_id: layer.ae_layer_id,
    }
}
