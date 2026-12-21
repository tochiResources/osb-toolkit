//! Project-backed expression host over the normalized [`AeProject`] model.

use std::cell::RefCell;
use std::collections::HashMap;
use std::rc::Rc;

use crate::after_effects::{AeChannel, AeExpression, AeLayer, AeProject};

use super::host::MemoHost;
use super::parser::Program;
use super::project_host_ops::AeHost;
use super::random::property_seed;
use super::sample::sample_channel_keyframes;
use super::value::Value;
use super::{evaluate_program, ExprContext, ExprError, ExprLimits, ExprResult};

/// A parsed-program cache and cycle guard shared by one bake/evaluation run.
pub struct ExprSession<'p> {
    pub project: &'p AeProject,
    pub limits: ExprLimits,
    programs: RefCell<HashMap<String, Rc<Program>>>,
    stack: RefCell<Vec<String>>,
}

impl<'p> ExprSession<'p> {
    pub fn new(project: &'p AeProject, limits: ExprLimits) -> Self {
        ExprSession {
            project,
            limits,
            programs: RefCell::new(HashMap::new()),
            stack: RefCell::new(Vec::new()),
        }
    }

    pub fn parse(&self, source: &str) -> ExprResult<Rc<Program>> {
        if let Some(program) = self.programs.borrow().get(source) {
            return Ok(Rc::clone(program));
        }
        let program = Rc::new(super::parse_program(source)?);
        self.programs
            .borrow_mut()
            .insert(source.to_string(), Rc::clone(&program));
        Ok(program)
    }

    pub fn evaluate_source(
        &self,
        source: &str,
        ctx: &ExprContext,
        comp_idx: usize,
        layer_idx: usize,
    ) -> ExprResult<Value> {
        let program = self.parse(source)?;
        let mut host = MemoHost::new(AeHost::new(self, comp_idx, layer_idx));
        evaluate_program(&program, ctx, &mut host, &self.limits)
    }

    fn in_cycle(&self, key: &str) -> bool {
        self.stack.borrow().iter().any(|current| current == key)
    }

    fn enter_cycle(&self, key: String) {
        self.stack.borrow_mut().push(key);
    }

    fn leave_cycle(&self) {
        self.stack.borrow_mut().pop();
    }

    #[allow(clippy::too_many_arguments)]
    fn evaluate_property_expression(
        &self,
        comp_idx: usize,
        layer_idx: usize,
        canonical: &str,
        axis: &str,
        expression: &AeExpression,
        time_seconds: f64,
        base: Value,
    ) -> ExprResult<Value> {
        let key = format!("{comp_idx}:{layer_idx}:{canonical}:{axis}");
        if self.in_cycle(&key) {
            return Err(ExprError::Cycle(key));
        }
        let comp_name = self
            .project
            .items
            .get(comp_idx)
            .map(|item| item.name.clone())
            .unwrap_or_default();
        let layer = self
            .project
            .items
            .get(comp_idx)
            .and_then(|item| item.layers.get(layer_idx));
        let layer_name = layer.map(|layer| layer.name.clone()).unwrap_or_default();
        let dim = match axis {
            "x" => 0,
            "y" => 1,
            "z" => 2,
            _ => 0,
        };
        let seed = property_seed(&layer_name, canonical, dim);
        let ctx = ExprContext {
            time_seconds,
            layer: layer_name,
            comp: comp_name,
            property: canonical.to_string(),
            axis: axis.to_string(),
            value: base,
            seed,
        };
        self.enter_cycle(key);
        let result = self.parse(&expression.source).and_then(|program| {
            let mut host = MemoHost::new(AeHost::new(self, comp_idx, layer_idx));
            evaluate_program(&program, &ctx, &mut host, &self.limits)
        });
        self.leave_cycle();
        result
    }
}

pub(crate) fn canonical_property(name: &str) -> (String, Option<String>) {
    let lower = name.trim().to_ascii_lowercase();
    let compact: String = lower
        .chars()
        .filter(|ch| *ch != ' ' && *ch != '_' && *ch != '-')
        .collect();
    let mapped: (&str, Option<&str>) = match compact.as_str() {
        "opacity" | "adbeopacity" => ("opacity", None),
        "position" | "adbeposition" => ("position", None),
        "adbeposition0" | "position0" | "xposition" | "x" => ("position", Some("x")),
        "adbeposition1" | "position1" | "yposition" | "y" => ("position", Some("y")),
        "adbeposition2" | "position2" | "zposition" | "z" => ("position", Some("z")),
        "scale" | "adbescale" => ("scale", None),
        "rotation" | "rotatez" | "adberotatez" => ("rotation", None),
        "anchorpoint" | "anchor" | "adbeanchorpoint" => ("anchorpoint", None),
        "fillcolor" | "adbefill" | "adbefill0002" | "color" => ("fillcolor", None),
        "strokecolor" | "adbestroke0002" => ("strokecolor", None),
        "sourcetext" | "adbetextdocument" | "adbetextproperties" => ("sourcetext", None),
        other => (other.strip_prefix("adbe").unwrap_or(other), None),
    };
    (mapped.0.to_string(), mapped.1.map(str::to_string))
}

pub(super) fn is_vector_property(canonical: &str) -> bool {
    matches!(canonical, "position" | "scale" | "anchorpoint")
}

pub(super) fn vector_axis_order(layer: Option<&AeLayer>) -> Vec<&'static str> {
    if layer.is_some_and(|layer| layer.channels.iter().any(|channel| channel.axis == "z")) {
        vec!["x", "y", "z"]
    } else {
        vec!["x", "y"]
    }
}

pub(super) fn default_for_property(canonical: &str, axis: &str) -> Option<Value> {
    match canonical {
        "opacity" | "rotation" => Some(Value::Number(if canonical == "opacity" {
            1.0
        } else {
            0.0
        })),
        "position" | "anchorpoint" => {
            if axis.is_empty() {
                Some(Value::Array(vec![Value::Number(0.0), Value::Number(0.0)]))
            } else {
                Some(Value::Number(0.0))
            }
        }
        "scale" => {
            if axis.is_empty() {
                Some(Value::Array(vec![Value::Number(1.0), Value::Number(1.0)]))
            } else {
                Some(Value::Number(1.0))
            }
        }
        "fillcolor" | "strokecolor" => Some(Value::Array(vec![
            Value::Number(1.0),
            Value::Number(1.0),
            Value::Number(1.0),
        ])),
        "sourcetext" => Some(Value::String(String::new())),
        _ => None,
    }
}

pub(super) fn color_text_to_value(text: &str) -> Value {
    let hex = text.trim().trim_start_matches('#');
    let byte = |index: usize| -> f64 {
        hex.get(index..index + 2)
            .and_then(|digits| u8::from_str_radix(digits, 16).ok())
            .map_or(255.0, f64::from)
            / 255.0
    };
    Value::Array(vec![
        Value::Number(byte(0)),
        Value::Number(byte(2)),
        Value::Number(byte(4)),
    ])
}

pub(super) fn text_color_to_hex(value: &Value) -> Option<String> {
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

pub(super) fn channel_value_at(channel: &AeChannel, time_ms: f64) -> Option<Value> {
    let (value, text) = sample_channel_keyframes(&channel.keyframes, time_ms)?;
    if let Some(text) = text {
        return Some(color_text_to_value(&text));
    }
    let canonical = canonical_property(&channel.property).0;
    if matches!(canonical.as_str(), "fillcolor" | "strokecolor") {
        return text_color_to_hex(&Value::Number(value)).map(Value::String);
    }
    Some(Value::Number(value))
}

pub(super) fn channel_matches(channel: &AeChannel, canonical: &str, axis: &str) -> bool {
    let (channel_prop, channel_axis_hint) = canonical_property(&channel.property);
    if channel_prop != canonical {
        return false;
    }
    let channel_axis = if !channel.axis.is_empty() {
        channel.axis.as_str()
    } else {
        channel_axis_hint.as_deref().unwrap_or("")
    };
    axis.is_empty() || channel_axis == axis || channel_axis.is_empty()
}

pub(super) fn keyed_property_value(
    project: &AeProject,
    comp_idx: usize,
    layer_idx: usize,
    property: &str,
    axis: &str,
    time_ms: f64,
) -> Option<Value> {
    let layer = project.items.get(comp_idx)?.layers.get(layer_idx)?;
    let (canonical, axis_hint) = canonical_property(property);
    let axis = if axis.is_empty() {
        axis_hint.unwrap_or_default()
    } else {
        axis.to_string()
    };
    if canonical == "sourcetext" {
        return layer
            .text
            .as_ref()
            .map(|text| Value::String(text.input.clone()))
            .or_else(|| Some(Value::String(String::new())));
    }
    if is_vector_property(&canonical) && axis.is_empty() {
        let channels: Vec<&AeChannel> = layer
            .channels
            .iter()
            .filter(|channel| channel_matches(channel, &canonical, ""))
            .filter(|channel| !channel.axis.is_empty())
            .collect();
        if channels.is_empty() {
            return default_for_property(&canonical, "");
        }
        let mut values = Vec::new();
        for axis in vector_axis_order(Some(layer)) {
            if let Some(channel) = channels.iter().find(|channel| channel.axis == axis) {
                if let Some(value) = channel_value_at(channel, time_ms) {
                    values.push(value);
                }
            } else if !values.is_empty() {
                let default = default_for_property(&canonical, axis);
                values.push(default.unwrap_or(Value::Number(0.0)));
            }
        }
        return Some(Value::Array(values));
    }
    let channel = layer
        .channels
        .iter()
        .find(|channel| channel_matches(channel, &canonical, &axis));
    if let Some(channel) = channel {
        let mut value = channel_value_at(channel, time_ms)?;
        if !axis.is_empty() {
            if let Value::Array(items) = value {
                let dimension = match axis.as_str() {
                    "x" => 0,
                    "y" => 1,
                    "z" => 2,
                    _ => 0,
                };
                value = items.get(dimension).cloned().unwrap_or(Value::Number(0.0));
            }
        }
        return Some(value);
    }
    default_for_property(&canonical, &axis)
}

pub(super) fn expression_matches(expression: &AeExpression, canonical: &str, axis: &str) -> bool {
    if !expression.enabled || expression.disabled || expression.effect_index.is_some() {
        return false;
    }
    let expr_prop = canonical_property(&expression.property).0;
    let match_prop = expression
        .match_name
        .as_deref()
        .map(|name| canonical_property(name).0);
    if expr_prop != canonical && match_prop.as_deref() != Some(canonical) {
        return false;
    }
    expression.axis.is_empty() || axis.is_empty() || expression.axis == axis
}

pub(super) fn find_expression<'a>(
    layer: &'a AeLayer,
    canonical: &str,
    axis: &str,
) -> Option<&'a AeExpression> {
    layer
        .expressions
        .iter()
        .find(|expression| expression_matches(expression, canonical, axis))
}

pub(super) fn evaluate_property(
    session: &ExprSession<'_>,
    comp_idx: usize,
    layer_idx: usize,
    property: &str,
    axis: &str,
    time_seconds: f64,
    pre: bool,
) -> ExprResult<Option<Value>> {
    let project = session.project;
    let Some(layer) = project
        .items
        .get(comp_idx)
        .and_then(|item| item.layers.get(layer_idx))
    else {
        return Ok(None);
    };
    let (canonical, axis_hint) = canonical_property(property);
    let axis = if axis.is_empty() {
        axis_hint.unwrap_or_default()
    } else {
        axis.to_string()
    };
    if pre {
        return Ok(keyed_property_value(
            project,
            comp_idx,
            layer_idx,
            &canonical,
            &axis,
            time_seconds * 1000.0,
        ));
    }
    if is_vector_property(&canonical) && axis.is_empty() {
        if let Some(expression) = find_expression(layer, &canonical, "") {
            let base = keyed_property_value(
                project,
                comp_idx,
                layer_idx,
                &canonical,
                "",
                time_seconds * 1000.0,
            )
            .unwrap_or(Value::Undefined);
            return session
                .evaluate_property_expression(
                    comp_idx,
                    layer_idx,
                    &canonical,
                    "",
                    expression,
                    time_seconds,
                    base,
                )
                .map(Some);
        }
        let mut values = Vec::new();
        let axes = vector_axis_order(Some(layer));
        let mut any = false;
        for axis in axes {
            let scalar = evaluate_property(
                session,
                comp_idx,
                layer_idx,
                &canonical,
                axis,
                time_seconds,
                false,
            )?;
            if let Some(value) = scalar {
                any = true;
                values.push(value);
            } else if any {
                values.push(default_for_property(&canonical, axis).unwrap_or(Value::Number(0.0)));
            }
        }
        if any {
            return Ok(Some(Value::Array(values)));
        }
        return Ok(keyed_property_value(
            project,
            comp_idx,
            layer_idx,
            &canonical,
            "",
            time_seconds * 1000.0,
        ));
    }
    if let Some(expression) = find_expression(layer, &canonical, &axis) {
        let base = keyed_property_value(
            project,
            comp_idx,
            layer_idx,
            &canonical,
            &axis,
            time_seconds * 1000.0,
        )
        .unwrap_or(Value::Undefined);
        let value = session.evaluate_property_expression(
            comp_idx,
            layer_idx,
            &canonical,
            &axis,
            expression,
            time_seconds,
            base,
        )?;
        if is_vector_property(&canonical) && !axis.is_empty() {
            return Ok(Some(match value {
                Value::Array(items) => items
                    .get(match axis.as_str() {
                        "y" => 1,
                        "z" => 2,
                        _ => 0,
                    })
                    .cloned()
                    .unwrap_or(Value::Number(0.0)),
                other => other,
            }));
        }
        return Ok(Some(value));
    }
    Ok(keyed_property_value(
        project,
        comp_idx,
        layer_idx,
        &canonical,
        &axis,
        time_seconds * 1000.0,
    ))
}
