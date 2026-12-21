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
                let mut mark_disabled = true;
                if expression.effect_index.is_some() {
                    if options.error_policy == ExpressionErrorPolicy::Fallback {
                        let layer = &original.items[comp_idx].layers[layer_idx];
                        diagnostics.push(diagnostic(
                            &original.items[comp_idx],
                            layer,
                            &expression.property,
                            "expression-unsupported",
                            "effect parameter expressions are baked with effects",
                        ));
                    }
                    mark_disabled = true;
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
