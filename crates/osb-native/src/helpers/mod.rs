//! The shared motion-graphics `helper` bridge.
//!
//! One op, `helper`, dispatches by a namespaced `name` to the canonical Rust
//! libraries:
//!
//! - `keyframe.*` - the shared keyframe transforms in
//!   `osb_runtime::animations::keyframes`. They accept **either** a `channel`
//!   (`{ keys: [{ time, value: [...] }] }`, 1/2/3 components, so Z is optional)
//!   **or** a 2D command set (`{ commands, kind }`), which is bridged to a
//!   channel and back - so the same helpers work for 2D commands and 3D nodes.
//! - `scene3d.*` - the strictly 3D constructors (`orbit`/`spin`/`tumble`/`pathFollow`).
//! - `command.*` - the 2D command-list utilities.
//! - `origin.*` - the shared origin/anchor helpers.
//!
//! The legacy `storyboarding3dHelper`/`storyboardHelper` ops are aliases that
//! prefix an unprefixed name for the matching library.

use osb_api::helper::{HelperRequest, HelperResult};
use osb_api::storyboard::{
    CommandValue as ApiCommandValue, StoryboardCommand, StoryboardCommandKind,
};
use osb_runtime::animations::easing_ops;
use osb_runtime::animations::keyframes::Channel;
use osb_runtime::animations::timeline::{Timeline, TimelineClip};
use osb_runtime::animations::{color_ops, ColorSpace, ColorStop, KeyframedValue, OsbEasing};
use osb_runtime::context::Rng;
use osb_runtime::math::{Color4, Vec2, Vec3, Vec4};
use osb_runtime::storyboarding::helpers as sb;
use osb_runtime::storyboarding::{
    Camera2d, Command, CommandType, CommandValue, Line2d, Mesh2d, MeshFace2d, Node2d, Object2d,
    ParameterTypeValue, ResolvedSprite2d, Scene2d, Scene2dOptions, Sprite2d, TransformTimeline2d,
    Triangle2d,
};
use osb_runtime::storyboarding3d::helpers as h3;
use osb_runtime::storyboarding3d::helpers::{Axis, FlattenMode};
use osb_runtime::storyboarding3d::{layout_text, GlyphAtlas, TextOptions};
use serde_json::{json, Value};

use crate::{error_json, to_json};

/// Whether `op` is one of the typed per-namespace helper operations.
pub fn is_typed_helper_op(op: &str) -> bool {
    let Some((tag, name)) = op.split_once('.') else {
        return false;
    };
    matches!(
        tag,
        "Keyframe" | "Timeline" | "Color" | "Command" | "Origin" | "Easing"
    ) && name != "call"
}

/// Runs a typed helper operation (`Keyframe.flatten`, `Color.lighten`, ...).
pub fn typed_helper_op(op: &str, value: &Value) -> String {
    let Some((tag, name)) = op.split_once('.') else {
        return error_json(&format!("unknown op: {op}"));
    };
    let mut input = value.clone();
    if let Some(object) = input.as_object_mut() {
        object.remove("op");
    }
    let normalized = format!("{}.{}", tag.to_ascii_lowercase(), name);
    match dispatch(&normalized, &input) {
        Ok(result) => to_json(&HelperResult { value: result }),
        Err(message) => error_json(&message),
    }
}

/// Runs a typed helper request decoded directly from the binary wire.
pub fn helper_request(request: HelperRequest) -> String {
    match dispatch(&normalize(&request.name), &request.input) {
        Ok(result) => to_json(&HelperResult { value: result }),
        Err(message) => error_json(&message),
    }
}

/// Runs a typed helper request scoped to a namespace when `name` is unprefixed.
pub fn namespace_helper_request(mut request: HelperRequest, prefix: &str) -> String {
    if !request.name.is_empty() && !request.name.contains('.') {
        request.name = format!("{prefix}.{}", request.name);
    }
    helper_request(request)
}

/// Runs the legacy storyboard helper: unprefixed names map to `command.*`.
pub fn storyboard_helper_request(mut request: HelperRequest) -> String {
    if !request.name.contains('.') {
        request.name = format!("command.{}", request.name);
    }
    helper_request(request)
}

/// Runs a shared `helper` request.
pub fn helper(value: &Value) -> String {
    let request: HelperRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    match dispatch(&normalize(&request.name), &request.input) {
        Ok(result) => to_json(&HelperResult { value: result }),
        Err(message) => error_json(&message),
    }
}

/// The legacy `storyboarding3dHelper` op: an unprefixed name is treated as a
/// `keyframe.*`/`scene3d.*` helper.
pub fn storyboarding3d_helper(value: &Value) -> String {
    helper(value)
}

/// Runs a helper through a specific namespace. An unprefixed `name` is scoped to
/// `prefix`; an already-scoped name is passed through unchanged.
pub fn namespace_helper(value: &Value, prefix: &str) -> String {
    let mut request = value.clone();
    if let Some(object) = request.as_object_mut() {
        let name = object
            .get("name")
            .and_then(Value::as_str)
            .unwrap_or_default()
            .to_string();
        if !name.is_empty() && !name.contains('.') {
            object.insert("name".to_string(), json!(format!("{prefix}.{name}")));
        }
    }
    helper(&request)
}

/// The legacy `storyboardHelper` op: an unprefixed name is treated as a
/// `command.*` helper.
pub fn storyboard_helper(value: &Value) -> String {
    let request: HelperRequest = match serde_json::from_value(value.clone()) {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    let name = if request.name.contains('.') {
        request.name.clone()
    } else {
        format!("command.{}", request.name)
    };
    match dispatch(&name, &request.input) {
        Ok(result) => to_json(&HelperResult { value: result }),
        Err(message) => error_json(&message),
    }
}

/// Adds the library prefix to an unprefixed (legacy) helper name.
fn normalize(name: &str) -> String {
    if name.contains('.') {
        return name.to_string();
    }
    const SCENE3D: [&str; 4] = ["orbit", "spin", "tumble", "pathFollow"];
    const COMMAND: [&str; 14] = [
        "selectCommands",
        "shiftCommands",
        "scaleCommands",
        "reverseCommands",
        "mergeCommands",
        "splitCommands",
        "flattenCommands",
        "randomizeCommands",
        "filterCommands",
        "removeCommands",
        "mapCommands",
        "duplicateCommands",
        "alignCommands",
        "quantizeCommands",
    ];
    if SCENE3D.contains(&name) {
        format!("scene3d.{name}")
    } else if COMMAND.contains(&name) {
        format!("command.{name}")
    } else {
        format!("keyframe.{name}")
    }
}

fn dispatch(name: &str, input: &Value) -> Result<Value, String> {
    let (library, function) = name
        .split_once('.')
        .ok_or_else(|| format!("helper name needs a `library.function` form: {name}"))?;
    match library {
        "keyframe" => dispatch_keyframe(function, input),
        "scene3d" => dispatch_scene3d(function, input),
        "command" => dispatch_command(function, input),
        "origin" => dispatch_origin(function, input),
        "easing" => dispatch_easing(function, input),
        "timeline" => dispatch_timeline(function, input),
        "color" => dispatch_color(function, input),
        "scene2d" => dispatch_scene2d(function, input),
        other => Err(format!("unknown helper library: {other}")),
    }
}

// -- argument helpers -------------------------------------------------------

/// Converts integral floating-point JSON numbers to integers so generic JSON
/// round-trips through SDKs that represent every number as a double (for
/// example Java's Gson) still deserialize into Rust integer fields.
fn canonical_numbers(value: Value) -> Value {
    match value {
        Value::Number(number) => {
            if number.as_i64().is_some() || number.as_u64().is_some() {
                Value::Number(number)
            } else if let Some(float) = number.as_f64() {
                if float.is_finite()
                    && float.fract() == 0.0
                    && float >= i64::MIN as f64
                    && float <= i64::MAX as f64
                {
                    json!(float as i64)
                } else {
                    Value::Number(number)
                }
            } else {
                Value::Number(number)
            }
        }
        Value::Array(items) => Value::Array(items.into_iter().map(canonical_numbers).collect()),
        Value::Object(map) => Value::Object(
            map.into_iter()
                .map(|(key, item)| (key, canonical_numbers(item)))
                .collect(),
        ),
        other => other,
    }
}

fn number(input: &Value, key: &str, default: f64) -> f64 {
    input.get(key).and_then(Value::as_f64).unwrap_or(default)
}

fn opt_number(input: &Value, key: &str) -> Option<f64> {
    input.get(key).and_then(Value::as_f64)
}

fn usize_field(input: &Value, key: &str, default: usize) -> usize {
    input
        .get(key)
        .and_then(Value::as_u64)
        .unwrap_or(default as u64) as usize
}

fn bool_field(input: &Value, key: &str, default: bool) -> bool {
    input.get(key).and_then(Value::as_bool).unwrap_or(default)
}

fn axis_field(input: &Value) -> Option<Axis> {
    input
        .get("axis")
        .and_then(Value::as_str)
        .and_then(Axis::parse)
}

fn flatten_mode(input: &Value) -> FlattenMode {
    match input.get("mode").and_then(Value::as_str).unwrap_or("") {
        "first" => FlattenMode::First,
        "last" => FlattenMode::Last,
        "value" => FlattenMode::Value(number(input, "value", 0.0)),
        _ => FlattenMode::Mean,
    }
}

fn vec3_field(input: &Value, key: &str, default: Vec3) -> Vec3 {
    let Some(values) = input.get(key).and_then(Value::as_array) else {
        return default;
    };
    let component = |index: usize, fallback: f64| {
        values
            .get(index)
            .and_then(Value::as_f64)
            .unwrap_or(fallback)
    };
    Vec3::new(
        component(0, default.x),
        component(1, default.y),
        component(2, default.z),
    )
}

fn vec3_json(value: Vec3) -> Value {
    json!([value.x, value.y, value.z])
}

#[cfg(test)]
mod tests;

mod keyframe;
use keyframe::*;
mod scene3d;
pub(crate) use scene3d::*;
mod color;
use color::*;
mod transform;
use transform::*;
mod scene2d;
pub(crate) use scene2d::*;
mod command;
use command::*;
mod timeline;
use timeline::*;
mod typed_ops;
pub(crate) use typed_ops::*;
