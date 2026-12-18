//! Objects stored by a live runtime: the values `Layer2d`/`Layer3d` factories (and
//! the generator's value factories) create.
//!
//! Every stored object and each of its children gets an `id`. An operation on a
//! value with an id reads and updates the stored object, so a client never has to
//! refresh its copy:
//!
//! - a plain 2D sprite or animation created on a `Layer2d` is backed by a real
//!   storyboard sprite on that layer, so its commands (loops and triggers included)
//!   are written exactly like `OsbSprite` commands;
//! - every other layer object (groups such as texts, lines, triangles, meshes and
//!   all 3D objects) records its commands as keyframes and is baked onto its layer
//!   whenever the storyboard is read.

use std::borrow::Cow;
use std::collections::HashMap;

use osb_api::storyboarding2d::{Channel2d, ChannelKeyframe, Node2d, Scene2d as ApiScene2d};
use osb_api::storyboarding3d::{Keyframe1, Keyframe3, Keyframe4, Node3d, Scene3d as ApiScene3d};
use osb_api::{
    BoolResult, EasingValue, GenerateOptions, OkResult, OsbEasing, StoryboardCommandKind,
};
use osb_runtime::storyboarding::{
    Command, CommandValue as RuntimeValue, LayerHandle as RuntimeLayerHandle, OsbSprite,
    SpriteHandle, Storyboard,
};
use serde_json::{json, Value};

use super::{apply_sprite_command, command_value_to_raw, OsbTKRuntime};
use crate::{error_json, to_json};

/// A stored object created on a storyboard layer.
#[derive(Debug, Clone, Copy)]
pub(super) struct LayerObject {
    /// The storyboard layer handle the object was created on.
    pub layer: usize,
    /// The object's index in the runtime's stored 2D or 3D values.
    pub index: usize,
    /// The storyboard sprite backing a plain 2D sprite or animation.
    pub sprite: Option<SpriteHandle>,
    /// The layer's sprite count when the object was created: a baked object's
    /// sprites are written there, between the sprites created before and after.
    pub slot: usize,
    /// The object's creation order among every layer object.
    pub order: usize,
}

/// The sample step, in milliseconds, used to turn easings keyframes cannot carry
/// into linear keyframes.
const EASING_STEP: f64 = 16.0;

// -- storing ---------------------------------------------------------------

fn assign_ids2d(node: &mut Node2d, next: &mut u64) {
    *next += 1;
    node.id = Some(*next);
    for child in &mut node.children {
        assign_ids2d(child, next);
    }
}

fn assign_ids3d(node: &mut Node3d, next: &mut u64) {
    *next += 1;
    node.id = Some(*next);
    for child in &mut node.children {
        assign_ids3d(child, next);
    }
}

/// Stores a 2D value (not bound to a layer) and returns it with its ids and index.
pub(super) fn store_value2d(runtime: &mut OsbTKRuntime, mut node: Node2d) -> Node2d {
    assign_ids2d(&mut node, &mut runtime.next_object_id);
    node.reindex(runtime.generator_nodes2d.len());
    runtime.generator_nodes2d.push(node.clone());
    node
}

/// Stores a 3D value (not bound to a layer) and returns it with its ids and index.
pub(super) fn store_value3d(runtime: &mut OsbTKRuntime, mut node: Node3d) -> Node3d {
    assign_ids3d(&mut node, &mut runtime.next_object_id);
    node.reindex(runtime.generator_nodes3d.len());
    runtime.generator_nodes3d.push(node.clone());
    node
}

/// Whether a 2D node is a plain sprite or animation: a sprite leaf with no
/// transform, timeline or children.
fn is_plain_sprite(node: &Node2d) -> bool {
    node.sprite.is_some()
        && node.transform.is_none()
        && node.timeline.is_none()
        && node.children.is_empty()
}

fn layer_sprite_count(runtime: &OsbTKRuntime, layer: usize) -> usize {
    runtime
        .storyboard
        .layer_by_handle(RuntimeLayerHandle(layer))
        .map(|layer| layer.sprites().len())
        .unwrap_or(0)
}

/// Stores a 2D object created on storyboard layer `layer`.
pub(super) fn store_layer_object2d(
    runtime: &mut OsbTKRuntime,
    layer: usize,
    node: Node2d,
) -> Node2d {
    let node = store_value2d(runtime, node);
    let slot = layer_sprite_count(runtime, layer);
    let order = runtime.layer_nodes2d.len() + runtime.layer_nodes3d.len();
    let sprite = if is_plain_sprite(&node) {
        node.sprite.as_ref().map(|sprite| {
            let target = RuntimeLayerHandle(layer);
            let handle = match sprite.frames {
                Some(frames) => runtime.storyboard.create_animation(
                    target,
                    sprite.texture_path.clone(),
                    frames,
                    sprite.frame_delay.unwrap_or(0.0),
                    sprite.loop_type.unwrap_or_default(),
                    sprite.origin,
                    osb_runtime::math::Vec2::new(320.0, 240.0),
                ),
                None => runtime.storyboard.create_sprite(
                    target,
                    sprite.texture_path.clone(),
                    sprite.origin,
                ),
            };
            if sprite.additive == Some(true) {
                runtime.storyboard.sprite_mut(handle).additive = true;
            }
            handle
        })
    } else {
        None
    };
    runtime.layer_nodes2d.push(LayerObject {
        layer,
        index: node.index,
        sprite,
        slot,
        order,
    });
    node
}

/// Stores a 3D object created on storyboard layer `layer`.
pub(super) fn store_layer_object3d(
    runtime: &mut OsbTKRuntime,
    layer: usize,
    node: Node3d,
) -> Node3d {
    let node = store_value3d(runtime, node);
    let slot = layer_sprite_count(runtime, layer);
    let order = runtime.layer_nodes2d.len() + runtime.layer_nodes3d.len();
    runtime.layer_nodes3d.push(LayerObject {
        layer,
        index: node.index,
        sprite: None,
        slot,
        order,
    });
    node
}

// -- lookup ----------------------------------------------------------------

fn find2d(node: &mut Node2d, id: u64) -> Option<&mut Node2d> {
    if node.id == Some(id) {
        return Some(node);
    }
    for child in node.children.iter_mut() {
        if let Some(found) = find2d(child, id) {
            return Some(found);
        }
    }
    None
}

fn stored2d(runtime: &mut OsbTKRuntime, id: u64) -> Option<&mut Node2d> {
    runtime
        .generator_nodes2d
        .iter_mut()
        .find_map(|node| find2d(node, id))
}

fn find3d(node: &mut Node3d, id: u64) -> Option<&mut Node3d> {
    if node.id == Some(id) {
        return Some(node);
    }
    for child in node.children.iter_mut() {
        if let Some(found) = find3d(child, id) {
            return Some(found);
        }
    }
    None
}

fn stored3d(runtime: &mut OsbTKRuntime, id: u64) -> Option<&mut Node3d> {
    runtime
        .generator_nodes3d
        .iter_mut()
        .find_map(|node| find3d(node, id))
}

/// The storyboard sprite backing the stored 2D object `id`, when it is a plain sprite.
fn backing_sprite(runtime: &OsbTKRuntime, id: u64) -> Option<SpriteHandle> {
    runtime.layer_nodes2d.iter().find_map(|object| {
        let node = runtime.generator_nodes2d.get(object.index)?;
        (node.id == Some(id)).then_some(object.sprite).flatten()
    })
}

/// `2` or `3` for the object tags a stored value can be passed to.
fn object_dimension(tag: &str) -> Option<u8> {
    match tag {
        "Object2d" | "Node2d" | "Sprite2d" | "Animation2d" | "Line2d" | "Triangle2d" | "Mesh2d" => {
            Some(2)
        }
        "Object3d" | "Node3d" | "Sprite3d" | "Animation3d" | "Line3d" | "Triangle3d" | "Mesh3d" => {
            Some(3)
        }
        _ => None,
    }
}

/// The field holding the object value (`object`, or `node` for state queries).
fn object_field(value: &Value) -> Option<&'static str> {
    ["object", "node"]
        .into_iter()
        .find(|field| value.get(*field).is_some_and(Value::is_object))
}

fn object_id(value: &Value) -> Option<u64> {
    value.get(object_field(value)?)?.get("id")?.as_u64()
}

/// What [`route`] did with a request.
pub(super) enum Routed {
    /// The request was answered from the stored object.
    Done(String),
    /// The request continues to the regular operations (with the stored object
    /// substituted for a stale client value).
    Continue(Value),
}

/// Routes an object operation on a stored value: commands update the stored
/// object; every other operation reads the stored object instead of the client's copy.
pub(super) fn route(runtime: &mut OsbTKRuntime, op: &str, value: Value) -> Routed {
    let Some((tag, name)) = op.split_once('.') else {
        return Routed::Continue(value);
    };
    let Some(dimension) = object_dimension(tag) else {
        return Routed::Continue(value);
    };
    let Some(id) = object_id(&value) else {
        return Routed::Continue(value);
    };
    let stored = if dimension == 2 {
        stored2d(runtime, id).map(|node| serde_json::to_value(&*node))
    } else {
        stored3d(runtime, id).map(|node| serde_json::to_value(&*node))
    };
    let Some(Ok(stored)) = stored else {
        return Routed::Continue(value);
    };
    let mut value = value;
    if let Some(field) = object_field(&value) {
        value[field] = stored;
    }
    if is_command(name) {
        let result = if dimension == 2 {
            command2d(runtime, id, name, &value)
        } else {
            command3d(runtime, id, name, &value)
        };
        return Routed::Done(match result {
            Ok(()) => to_json(&OkResult { ok: true }),
            Err(error) => error_json(&format!("{op}: {error}")),
        });
    }
    match name {
        "setName" => {
            let name = value
                .get("name")
                .and_then(Value::as_str)
                .map(str::to_string);
            if dimension == 2 {
                if let Some(node) = stored2d(runtime, id) {
                    node.name = name;
                }
            } else if let Some(node) = stored3d(runtime, id) {
                node.name = name;
            }
            Routed::Done(to_json(&OkResult { ok: true }))
        }
        "startLoopGroup" | "startTriggerGroup" | "endGroup" | "commands" | "commandStats"
        | "clearAllCommands" | "clearCommands" => {
            Routed::Done(sprite_operation(runtime, dimension, id, op, name, &value))
        }
        "addChild" | "addChildren" | "removeChild" | "removeChildren" => {
            Routed::Done(update_children(runtime, dimension, id, op, &value))
        }
        "configure" => match configure_stored(runtime, dimension, id, &value) {
            Ok(value) => Routed::Continue(value),
            Err(error) => Routed::Done(error_json(&format!("{op}: {error}"))),
        },
        _ => Routed::Continue(value),
    }
}

/// Applies a `configure` request to the stored object `id` (and to the sprite
/// backing a plain layer sprite), returning the request with the updated object
/// so the operation answers with its information.
fn configure_stored(
    runtime: &mut OsbTKRuntime,
    dimension: u8,
    id: u64,
    value: &Value,
) -> Result<Value, String> {
    let mut value = value.clone();
    if dimension == 2 {
        let configured: Node2d =
            serde_json::from_value(crate::runtime_object_ops::configure_2d(&value)?)
                .map_err(|error| error.to_string())?;
        if let Some(handle) = backing_sprite(runtime, id) {
            let sprite = runtime.storyboard.sprite_mut(handle);
            sprite.in_point = configured.in_point;
            sprite.out_point = configured.out_point;
            sprite.name = configured.name.clone().unwrap_or_default();
        }
        let stored = stored2d(runtime, id).ok_or("unknown object id")?;
        *stored = configured;
        if let Some(field) = object_field(&value) {
            value[field] = serde_json::to_value(&*stored).map_err(|error| error.to_string())?;
        }
    } else {
        let configured: Node3d =
            serde_json::from_value(crate::runtime_object_ops::configure_3d(&value)?)
                .map_err(|error| error.to_string())?;
        let stored = stored3d(runtime, id).ok_or("unknown object id")?;
        *stored = configured;
        if let Some(field) = object_field(&value) {
            value[field] = serde_json::to_value(&*stored).map_err(|error| error.to_string())?;
        }
    }
    Ok(value)
}

fn is_command(name: &str) -> bool {
    matches!(
        name,
        "command"
            | "move"
            | "moveX"
            | "moveY"
            | "moveZ"
            | "scale"
            | "scaleVec"
            | "scaleX"
            | "scaleY"
            | "scaleZ"
            | "rotate"
            | "rotateX"
            | "rotateY"
            | "rotateZ"
            | "orientation"
            | "anchor"
            | "anchorX"
            | "anchorY"
            | "anchorZ"
            | "fade"
            | "color"
            | "colorHsb"
            | "parameter"
            | "additive"
            | "flipH"
            | "flipV"
    )
}

/// Loop/trigger groups, command lists and clearing, which only a plain sprite
/// (backed by a storyboard sprite) has.
fn sprite_operation(
    runtime: &mut OsbTKRuntime,
    dimension: u8,
    id: u64,
    op: &str,
    name: &str,
    value: &Value,
) -> String {
    let sprite = if dimension == 2 {
        backing_sprite(runtime, id)
    } else {
        None
    };
    let Some(handle) = sprite else {
        return match name {
            "commands" | "commandStats" => error_json(&format!(
                "{op}: only a plain sprite or animation created on a layer has storyboard commands"
            )),
            "clearAllCommands" | "clearCommands" => to_json(&BoolResult { value: false }),
            _ => error_json(&format!(
                "{op}: loop and trigger groups need a plain sprite or animation created on a `Layer2d`"
            )),
        };
    };
    let mut request = value.clone();
    request["layer"] = json!(handle.layer);
    request["sprite"] = json!(handle.sprite);
    let response = match name {
        "startLoopGroup" => super::start_loop_group(runtime, &request),
        "startTriggerGroup" => super::start_trigger_group(runtime, &request),
        "endGroup" => super::end_group(runtime, &request),
        "commands" => super::sprite_commands(runtime, &request),
        "commandStats" => super::sprite_command_stats(runtime, &request),
        "clearAllCommands" => super::sprite_clear_all_commands(runtime, &request),
        _ => super::sprite_clear_commands(runtime, &request),
    };
    mirror_sprite_commands(runtime, id, handle);
    response
}

/// Copies a backing sprite's commands onto its stored node, so value queries see them.
fn mirror_sprite_commands(runtime: &mut OsbTKRuntime, id: u64, handle: SpriteHandle) {
    let commands =
        osb_api::storyboard::commands_to_wire(runtime.storyboard.sprite(handle).commands());
    if let Some(sprite) = stored2d(runtime, id).and_then(|node| node.sprite.as_mut()) {
        sprite.commands = commands;
    }
}

/// `addChild`/`removeChild` on a stored object: the regular operation's result
/// replaces the stored object, keeping its id; new children get ids.
fn update_children(
    runtime: &mut OsbTKRuntime,
    dimension: u8,
    id: u64,
    op: &str,
    value: &Value,
) -> String {
    let response = match crate::runtime_object_ops::dispatch(op, value) {
        Some(response) => response,
        None => return error_json(&format!("{op}: unsupported operation")),
    };
    if dimension == 2 {
        if let Ok(mut updated) = serde_json::from_str::<Node2d>(&response) {
            let mut next = runtime.next_object_id;
            for child in &mut updated.children {
                if child.id.is_none() {
                    assign_ids2d(child, &mut next);
                }
            }
            runtime.next_object_id = next;
            if let Some(node) = stored2d(runtime, id) {
                let index = node.index;
                updated.id = Some(id);
                updated.index = index;
                updated.reindex_children();
                *node = updated.clone();
                return to_json(&updated);
            }
        }
    } else if let Ok(mut updated) = serde_json::from_str::<Node3d>(&response) {
        let mut next = runtime.next_object_id;
        for child in &mut updated.children {
            if child.id.is_none() {
                assign_ids3d(child, &mut next);
            }
        }
        runtime.next_object_id = next;
        if let Some(node) = stored3d(runtime, id) {
            updated.id = Some(id);
            updated.index = node.index;
            *node = updated.clone();
            return to_json(&updated);
        }
    }
    response
}

// -- commands --------------------------------------------------------------

/// A command request normalized from any of the command operation shapes.
struct Command2 {
    kind: String,
    easing: EasingValue,
    start_time: f64,
    end_time: f64,
    start: Value,
    end: Value,
    parameter: Value,
}

fn raw_value(value: Option<&Value>) -> Option<Value> {
    let value = value.filter(|value| !value.is_null())?;
    // Typed `CommandValue` payloads (`{ kind, value }`) become raw values.
    if value.get("kind").is_some() {
        if let Ok(parsed) = serde_json::from_value::<osb_api::CommandValue>(value.clone()) {
            return Some(command_value_to_raw(&parsed));
        }
    }
    Some(value.clone())
}

fn parse_command(name: &str, value: &Value) -> Result<Command2, String> {
    let kind = if name == "command" {
        let kind: StoryboardCommandKind = value
            .get("kind")
            .cloned()
            .map(serde_json::from_value)
            .transpose()
            .map_err(|error| format!("invalid command kind: {error}"))?
            .ok_or_else(|| "a command needs a `kind`".to_string())?;
        serde_json::to_value(kind)
            .ok()
            .and_then(|kind| kind.as_str().map(str::to_string))
            .unwrap_or_default()
    } else {
        name.to_string()
    };
    let start_time = value
        .get("startTime")
        .and_then(Value::as_f64)
        .unwrap_or(0.0);
    let end_time = value
        .get("endTime")
        .and_then(Value::as_f64)
        .unwrap_or(start_time);
    let toggle = matches!(kind.as_str(), "additive" | "flipH" | "flipV");
    let start = if toggle {
        json!(1.0)
    } else {
        raw_value(value.get("start"))
            .or_else(|| raw_value(value.get("opacity")))
            .or_else(|| raw_value(value.get("color")))
            .ok_or_else(|| format!("`{kind}` needs a start value"))?
    };
    let end = if toggle {
        json!(1.0)
    } else {
        raw_value(value.get("end")).unwrap_or_else(|| start.clone())
    };
    Ok(Command2 {
        kind,
        easing: crate::json::easing_value(value),
        start_time,
        end_time,
        start,
        end,
        parameter: value.get("parameter").cloned().unwrap_or(Value::Null),
    })
}

fn number(value: &Value) -> f64 {
    value.as_f64().unwrap_or(0.0)
}

fn component(value: &Value, key: &str, default: f64) -> f64 {
    value.get(key).and_then(Value::as_f64).unwrap_or(default)
}

fn vector2(value: &Value) -> [f64; 2] {
    match value.as_f64() {
        Some(uniform) => [uniform, uniform],
        None => [component(value, "x", 0.0), component(value, "y", 0.0)],
    }
}

fn vector3(value: &Value) -> [f64; 3] {
    match value.as_f64() {
        Some(uniform) => [uniform, uniform, uniform],
        None => [
            component(value, "x", 0.0),
            component(value, "y", 0.0),
            component(value, "z", 0.0),
        ],
    }
}

fn vector4(value: &Value) -> [f64; 4] {
    [
        component(value, "x", 0.0),
        component(value, "y", 0.0),
        component(value, "z", 0.0),
        component(value, "w", 1.0),
    ]
}

fn rgba(value: &Value) -> [f64; 4] {
    [
        component(value, "r", 1.0),
        component(value, "g", 1.0),
        component(value, "b", 1.0),
        component(value, "a", 1.0),
    ]
}

/// An HSB(A) color (`r` = hue in degrees, `g` = saturation, `b` = brightness) as RGBA.
fn hsba(value: &Value) -> [f64; 4] {
    let [hue, saturation, brightness, alpha] = rgba(value);
    let hue = hue.rem_euclid(360.0) / 60.0;
    let chroma = brightness * saturation;
    let x = chroma * (1.0 - (hue % 2.0 - 1.0).abs());
    let (r, g, b) = match hue as u32 {
        0 => (chroma, x, 0.0),
        1 => (x, chroma, 0.0),
        2 => (0.0, chroma, x),
        3 => (0.0, x, chroma),
        4 => (x, 0.0, chroma),
        _ => (chroma, 0.0, x),
    };
    let m = brightness - chroma;
    [r + m, g + m, b + m, alpha]
}

/// The eased progress of `easing` at linear progress `t`.
fn eased(easing: &EasingValue, t: f64) -> f64 {
    let (easing, easing_intensity, cubic_bezier) = (*easing).to_runtime();
    Command {
        start_time: 0.0,
        end_time: 1.0,
        easing,
        easing_intensity,
        cubic_bezier,
        start_value: RuntimeValue::Scalar(0.0),
        end_value: RuntimeValue::Scalar(1.0),
    }
    .value_at(t)
    .as_scalar()
}

/// The `(time, progress, easing)` keys a command becomes: its two ends when the
/// easing is a plain named easing (`named` is whether the keys can carry it),
/// otherwise linear samples of the eased curve.
fn command_keys(command: &Command2, named: bool) -> Vec<(f64, f64, Option<OsbEasing>)> {
    let span = command.end_time - command.start_time;
    let plain = match &command.easing {
        EasingValue::OsbEasing(easing) if named || *easing == OsbEasing::None => Some(*easing),
        _ => None,
    };
    match plain {
        Some(easing) => vec![
            (command.start_time, 0.0, Some(easing)),
            (command.end_time, 1.0, None),
        ],
        None if span <= 0.0 => vec![
            (command.start_time, 0.0, None),
            (command.end_time, 1.0, None),
        ],
        None => {
            let steps = (span / EASING_STEP).ceil().max(2.0) as usize;
            (0..=steps)
                .map(|step| {
                    let t = step as f64 / steps as f64;
                    (
                        command.start_time + span * t,
                        eased(&command.easing, t),
                        None,
                    )
                })
                .collect()
        }
    }
}

fn lerp(a: &[f64], b: &[f64], t: f64) -> Vec<f64> {
    a.iter().zip(b).map(|(a, b)| a + (b - a) * t).collect()
}

/// Appends keys for `command` to a keyframe list, holding the previous value until
/// the command starts (a storyboard value does not change between commands).
#[allow(clippy::too_many_arguments)]
fn push_keys<K>(
    keys: &mut Vec<K>,
    command: &Command2,
    named: bool,
    start: &[f64],
    end: &[f64],
    time_of: impl Fn(&K) -> f64,
    value_of: impl Fn(&K) -> Vec<f64>,
    make: impl Fn(f64, Vec<f64>, Option<OsbEasing>) -> K,
) {
    if let Some(last) = keys.last() {
        if time_of(last) < command.start_time {
            let held = value_of(last);
            keys.push(make(command.start_time, held, None));
        }
    }
    for (time, progress, easing) in command_keys(command, named) {
        keys.push(make(time, lerp(start, end, progress), easing));
    }
    keys.sort_by(|a, b| time_of(a).total_cmp(&time_of(b)));
}

/// A keyframe list's value at `time` (the latest key at or before it).
fn value_at<K>(
    keys: &[K],
    time: f64,
    default: &[f64],
    time_of: impl Fn(&K) -> f64,
    value_of: impl Fn(&K) -> Vec<f64>,
) -> Vec<f64> {
    keys.iter()
        .rev()
        .find(|key| time_of(key) <= time)
        .or_else(|| keys.first())
        .map(value_of)
        .unwrap_or_else(|| default.to_vec())
}

// 2D --------------------------------------------------------------------------

fn command2d(runtime: &mut OsbTKRuntime, id: u64, name: &str, value: &Value) -> Result<(), String> {
    let command = parse_command(name, value)?;
    if let Some(handle) = backing_sprite(runtime, id) {
        sprite_command(runtime, handle, &command)?;
        mirror_sprite_commands(runtime, id, handle);
        return Ok(());
    }
    let node = stored2d(runtime, id).ok_or("the stored object no longer exists")?;
    channel_command(node, &command)
}

/// Applies a command to the storyboard sprite backing a plain sprite, exactly as
/// `Sprite.command` does; per-axis commands become their vector command with the
/// other axis held.
fn sprite_command(
    runtime: &mut OsbTKRuntime,
    handle: SpriteHandle,
    command: &Command2,
) -> Result<(), String> {
    let state = runtime.storyboard.sprite_state(handle, command.start_time);
    let axis = |vector: osb_runtime::math::Vec2, x: bool, value: &Value| {
        if x {
            json!({ "x": number(value), "y": vector.y })
        } else {
            json!({ "x": vector.x, "y": number(value) })
        }
    };
    let (kind, start, end) = match command.kind.as_str() {
        "scaleX" | "scaleY" => {
            let x = command.kind == "scaleX";
            (
                "scaleVec",
                axis(state.scale, x, &command.start),
                axis(state.scale, x, &command.end),
            )
        }
        "anchorX" | "anchorY" => {
            let x = command.kind == "anchorX";
            (
                "anchor",
                axis(state.anchor, x, &command.start),
                axis(state.anchor, x, &command.end),
            )
        }
        "rotateX" | "rotateY" | "orientation" => {
            return Err(format!(
                "a plain 2D sprite has no `{}`; create the object on a `Layer3d` instead",
                command.kind
            ))
        }
        kind => (kind, command.start.clone(), command.end.clone()),
    };
    let request = json!({
        "kind": kind,
        "easing": command.easing,
        "startTime": command.start_time,
        "endTime": command.end_time,
        "start": start,
        "end": end,
        "parameter": command.parameter,
    });
    apply_sprite_command(runtime.storyboard.sprite_mut(handle), &request)
}

fn channel_keys(channel: &mut Option<Channel2d>) -> &mut Vec<ChannelKeyframe> {
    &mut channel
        .get_or_insert_with(|| Channel2d { keys: Vec::new() })
        .keys
}

fn push_channel(channel: &mut Option<Channel2d>, command: &Command2, start: &[f64], end: &[f64]) {
    push_keys(
        channel_keys(channel),
        command,
        true,
        start,
        end,
        |key| key.time,
        |key| key.value.clone(),
        |time, value, easing| ChannelKeyframe {
            time,
            value,
            easing,
        },
    );
}

fn channel_value(channel: &Option<Channel2d>, time: f64, default: &[f64]) -> Vec<f64> {
    let keys = channel
        .as_ref()
        .map(|channel| channel.keys.as_slice())
        .unwrap_or(&[]);
    value_at(keys, time, default, |key| key.time, |key| key.value.clone())
}

/// Records a command on a 2D object's transform channels.
fn channel_command(node: &mut Node2d, command: &Command2) -> Result<(), String> {
    let (start, end) = (&command.start, &command.end);
    if matches!(
        command.kind.as_str(),
        "additive" | "flipH" | "flipV" | "parameter"
    ) {
        return parameter_command(node, command);
    }
    let transform = node.transform.get_or_insert_with(Default::default);
    let time = command.start_time;
    let held = |channel: &Option<Channel2d>, default: [f64; 2], x: bool, value: &Value| {
        let current = channel_value(channel, time, &default);
        if x {
            vec![number(value), current.get(1).copied().unwrap_or(default[1])]
        } else {
            vec![
                current.first().copied().unwrap_or(default[0]),
                number(value),
            ]
        }
    };
    match command.kind.as_str() {
        "move" => push_channel(
            &mut transform.position,
            command,
            &vector2(start),
            &vector2(end),
        ),
        "moveX" | "moveY" => {
            let x = command.kind == "moveX";
            let (a, b) = (
                held(&transform.position, [0.0, 0.0], x, start),
                held(&transform.position, [0.0, 0.0], x, end),
            );
            push_channel(&mut transform.position, command, &a, &b);
        }
        "scale" | "scaleVec" => push_channel(
            &mut transform.scale,
            command,
            &vector2(start),
            &vector2(end),
        ),
        "scaleX" | "scaleY" => {
            let x = command.kind == "scaleX";
            let (a, b) = (
                held(&transform.scale, [1.0, 1.0], x, start),
                held(&transform.scale, [1.0, 1.0], x, end),
            );
            push_channel(&mut transform.scale, command, &a, &b);
        }
        "rotate" => push_channel(
            &mut transform.rotation,
            command,
            &[number(start)],
            &[number(end)],
        ),
        "fade" => push_channel(
            &mut transform.opacity,
            command,
            &[number(start)],
            &[number(end)],
        ),
        "color" => push_channel(&mut transform.color, command, &rgba(start), &rgba(end)),
        "colorHsb" => push_channel(&mut transform.color, command, &hsba(start), &hsba(end)),
        "anchor" => push_channel(
            &mut transform.anchor,
            command,
            &vector2(start),
            &vector2(end),
        ),
        "anchorX" | "anchorY" => {
            let x = command.kind == "anchorX";
            let (a, b) = (
                held(&transform.anchor, [0.0, 0.0], x, start),
                held(&transform.anchor, [0.0, 0.0], x, end),
            );
            push_channel(&mut transform.anchor, command, &a, &b);
        }
        other => {
            return Err(format!(
                "a 2D object has no `{other}`; create the object on a `Layer3d` instead"
            ))
        }
    }
    Ok(())
}

/// A parameter command (additive, flips) on every sprite of a 2D object.
fn parameter_command(node: &mut Node2d, command: &Command2) -> Result<(), String> {
    let parameter = match command.kind.as_str() {
        "additive" => "additive".to_string(),
        "flipH" => "flipHorizontal".to_string(),
        "flipV" => "flipVertical".to_string(),
        _ => command
            .parameter
            .as_str()
            .map(str::to_string)
            .ok_or("`parameter` needs a parameter kind")?,
    };
    let wire = |amount: f64| -> Result<osb_api::CommandValue, String> {
        serde_json::from_value(
            json!({ "kind": "parameter", "value": { parameter.as_str(): amount } }),
        )
        .map_err(|error| format!("invalid parameter `{parameter}`: {error}"))
    };
    let start = wire(number(&command.start))?;
    let end = wire(number(&command.end))?;
    let entry = osb_api::StoryboardCommand {
        kind: StoryboardCommandKind::Parameter,
        start_time: command.start_time,
        end_time: command.end_time,
        easing: command.easing,
        start,
        end,
    };
    let mut count = 0;
    add_parameter(node, &entry, &mut count);
    if count == 0 {
        return Err("the object has no sprites to apply a parameter to".to_string());
    }
    Ok(())
}

fn add_parameter(node: &mut Node2d, entry: &osb_api::StoryboardCommand, count: &mut usize) {
    if let Some(sprite) = node.sprite.as_mut() {
        sprite.commands.push(*entry);
        *count += 1;
    }
    for child in &mut node.children {
        add_parameter(child, entry, count);
    }
}

// 3D --------------------------------------------------------------------------

fn command3d(runtime: &mut OsbTKRuntime, id: u64, name: &str, value: &Value) -> Result<(), String> {
    let command = parse_command(name, value)?;
    let node = stored3d(runtime, id).ok_or("the stored object no longer exists")?;
    let (start, end) = (&command.start, &command.end);
    let time = command.start_time;
    let k1 = |keys: &mut Vec<Keyframe1>, a: f64, b: f64| {
        push_keys(
            keys,
            &command,
            false,
            &[a],
            &[b],
            |key| key.time,
            |key| vec![key.value],
            |time, value, _| Keyframe1 {
                time,
                value: value[0],
            },
        )
    };
    let k3 = |keys: &mut Vec<Keyframe3>, a: [f64; 3], b: [f64; 3]| {
        push_keys(
            keys,
            &command,
            false,
            &a,
            &b,
            |key| key.time,
            |key| key.value.to_vec(),
            |time, value, _| Keyframe3 {
                time,
                value: [value[0], value[1], value[2]],
            },
        )
    };
    let k4 = |keys: &mut Vec<Keyframe4>, a: [f64; 4], b: [f64; 4]| {
        push_keys(
            keys,
            &command,
            false,
            &a,
            &b,
            |key| key.time,
            |key| key.value.to_vec(),
            |time, value, _| Keyframe4 {
                time,
                value: [value[0], value[1], value[2], value[3]],
            },
        )
    };
    // One axis of a 3-vector list, the other axes held at their current value.
    let axis = |keys: &[Keyframe3], default: [f64; 3], index: usize, value: &Value| {
        let current = value_at(
            keys,
            time,
            &default,
            |key| key.time,
            |key| key.value.to_vec(),
        );
        let mut out = [current[0], current[1], current[2]];
        out[index] = number(value);
        out
    };
    let axis_index = |kind: &str| match kind.chars().last() {
        Some('X') => 0,
        Some('Y') => 1,
        _ => 2,
    };
    match command.kind.as_str() {
        "move" => k3(&mut node.position, vector3(start), vector3(end)),
        "moveX" | "moveY" | "moveZ" => {
            let index = axis_index(&command.kind);
            let (a, b) = (
                axis(&node.position, [0.0; 3], index, start),
                axis(&node.position, [0.0; 3], index, end),
            );
            k3(&mut node.position, a, b);
        }
        "scale" | "scaleVec" => k3(&mut node.scale, vector3(start), vector3(end)),
        "scaleX" | "scaleY" | "scaleZ" => {
            let index = axis_index(&command.kind);
            let (a, b) = (
                axis(&node.scale, [1.0; 3], index, start),
                axis(&node.scale, [1.0; 3], index, end),
            );
            k3(&mut node.scale, a, b);
        }
        "rotate" => k1(&mut node.sprite_rotation, number(start), number(end)),
        "rotateX" => k1(&mut node.rotation_x, number(start), number(end)),
        "rotateY" => k1(&mut node.rotation_y, number(start), number(end)),
        "rotateZ" => k1(&mut node.rotation_z, number(start), number(end)),
        "orientation" => k4(&mut node.orientation, vector4(start), vector4(end)),
        "anchor" => k3(&mut node.pivot, vector3(start), vector3(end)),
        "anchorX" | "anchorY" | "anchorZ" => {
            let index = axis_index(&command.kind);
            let (a, b) = (
                axis(&node.pivot, [0.0; 3], index, start),
                axis(&node.pivot, [0.0; 3], index, end),
            );
            k3(&mut node.pivot, a, b);
        }
        "fade" => k1(&mut node.opacity, number(start), number(end)),
        "color" => k4(&mut node.color, rgba(start), rgba(end)),
        "colorHsb" => k4(&mut node.color, hsba(start), hsba(end)),
        "additive" => node.additive = Some(true),
        "parameter" if command.parameter.as_str() == Some("additive") => node.additive = Some(true),
        other => return Err(format!("a 3D object has no `{other}`")),
    }
    Ok(())
}

// -- output ----------------------------------------------------------------

/// The runtime storyboard with every keyframed layer object baked onto its layer.
pub(super) fn output_storyboard<'a>(
    runtime: &'a OsbTKRuntime,
    options: &GenerateOptions,
) -> Result<Cow<'a, Storyboard>, String> {
    let plain = options == &GenerateOptions::default()
        && runtime.sampling == osb_api::CommandSampling::default();
    let baked2d: Vec<&LayerObject> = runtime
        .layer_nodes2d
        .iter()
        .filter(|object| object.sprite.is_none())
        .collect();
    if plain && baked2d.is_empty() && runtime.layer_nodes3d.is_empty() && !has_points(runtime) {
        return Ok(Cow::Borrowed(&runtime.storyboard));
    }
    let sampling = crate::generate::bake_sampling(&runtime.sampling, options);
    let mut storyboard = runtime.storyboard.clone();
    // Object ids of the sprites backing plain layer sprites, for the id filters.
    let mut identities: HashMap<(usize, usize), (Option<u64>, bool)> = runtime
        .layer_nodes2d
        .iter()
        .filter_map(|object| {
            let handle = object.sprite?;
            let id = runtime.generator_nodes2d.get(object.index)?.id;
            Some(((handle.layer, handle.sprite), (id, false)))
        })
        .collect();
    // Bake every keyframed object, then write its sprites at its slot.
    let mut pending: Vec<PendingObject> = Vec::new();
    for object in baked2d {
        let Some(node) = runtime.generator_nodes2d.get(object.index) else {
            continue;
        };
        let Some(node) = crate::generate::filter_node(node, options)? else {
            continue;
        };
        let id = node.id;
        let scene = ApiScene2d {
            root: Node2d {
                children: vec![node],
                ..Default::default()
            },
            ..Default::default()
        };
        let baked = crate::scene_ops::bake_scene2d(&scene, &sampling)?;
        pending.push((
            object.layer,
            object.slot,
            object.order,
            id,
            baked_sprites(&baked),
        ));
    }
    for object in &runtime.layer_nodes3d {
        let Some(node) = runtime.generator_nodes3d.get(object.index) else {
            continue;
        };
        let Some(node) = crate::generate::filter_node(node, options)? else {
            continue;
        };
        let id = node.id;
        let scene = ApiScene3d {
            nodes: vec![node],
            ..Default::default()
        };
        let baked = crate::scene_ops::bake_scene3d(&scene, &sampling)?;
        pending.push((
            object.layer,
            object.slot,
            object.order,
            id,
            baked_sprites(&baked),
        ));
    }
    // Layer index -> sprite index -> start time: insert from the highest slot
    // down so lower slots keep their positions; objects sharing a slot keep
    // their creation order.
    pending.sort_by(|a, b| a.0.cmp(&b.0).then(b.1.cmp(&a.1)).then(b.2.cmp(&a.2)));
    for (layer, slot, _, id, sprites) in pending {
        let count = sprites.len();
        let group = storyboard.group_mut(RuntimeLayerHandle(layer));
        let at = slot.min(group.sprites().len());
        group.insert_sprites(at, sprites);
        // Shift the identities of the sprites after the insertion point.
        identities = identities
            .into_iter()
            .map(|((key_layer, index), value)| {
                let index = if key_layer == layer && index >= at {
                    index + count
                } else {
                    index
                };
                ((key_layer, index), value)
            })
            .collect();
        for index in at..at + count {
            identities.insert((layer, index), (id, true));
        }
    }
    storyboard.apply_in_out_points();
    crate::generate::apply_to_storyboard(&mut storyboard, options, &identities);
    Ok(Cow::Owned(storyboard))
}

/// `Generator.applyGenerate`: applies the generate post-process to the layer
/// objects themselves instead of to a generated copy. Plain sprites, animations
/// and samples get it on their storyboard commands (in/out points are consumed
/// there); keyframed objects get it on their stored keyframes (sampling, in/out
/// clipping, kind filters, baked easing intensities, offsets and unrolled loops),
/// so `commands`/`Generator.generate` afterwards read the processed result.
/// Objects the include/exclude filters drop are removed from their layer.
pub(super) fn apply_generate(
    runtime: &mut OsbTKRuntime,
    options: &GenerateOptions,
) -> Result<(), String> {
    // Layer ranges are read before the storyboard pass consumes them.
    let layer_range = |runtime: &OsbTKRuntime, layer: usize| {
        let group = runtime.storyboard.group(RuntimeLayerHandle(layer));
        (
            group.in_point,
            group.out_point,
            group.identifier().to_string(),
        )
    };
    let layer_dropped = |identifier: &str| {
        options.include.as_ref().is_some_and(|filter| {
            !filter.layers.is_empty() && !filter.layers.iter().any(|layer| layer == identifier)
        }) || options
            .exclude
            .as_ref()
            .is_some_and(|filter| filter.layers.iter().any(|layer| layer == identifier))
    };
    let context = crate::apply::ApplyContext::new(&runtime.sampling, options);
    // Keyframed 2D objects.
    let objects2d = std::mem::take(&mut runtime.layer_nodes2d);
    let mut kept2d = Vec::with_capacity(objects2d.len());
    for object in objects2d {
        if object.sprite.is_some() {
            kept2d.push(object);
            continue;
        }
        let (in_point, out_point, identifier) = layer_range(runtime, object.layer);
        let Some(node) = runtime.generator_nodes2d.get(object.index) else {
            continue;
        };
        if layer_dropped(&identifier) {
            continue;
        }
        let Some(mut node) = crate::generate::filter_node(node, options)? else {
            continue;
        };
        crate::apply::apply_node2d(&mut node, &context, (in_point, out_point));
        runtime.generator_nodes2d[object.index] = node;
        kept2d.push(object);
    }
    runtime.layer_nodes2d = kept2d;
    // Keyframed 3D objects.
    let objects3d = std::mem::take(&mut runtime.layer_nodes3d);
    let mut kept3d = Vec::with_capacity(objects3d.len());
    for object in objects3d {
        let (in_point, out_point, identifier) = layer_range(runtime, object.layer);
        let Some(node) = runtime.generator_nodes3d.get(object.index) else {
            continue;
        };
        if layer_dropped(&identifier) {
            continue;
        }
        let Some(mut node) = crate::generate::filter_node(node, options)? else {
            continue;
        };
        crate::apply::apply_node3d(&mut node, &context, (in_point, out_point));
        runtime.generator_nodes3d[object.index] = node;
        kept3d.push(object);
    }
    runtime.layer_nodes3d = kept3d;
    // Plain sprites, animations and samples: the storyboard pass.
    let identities: HashMap<(usize, usize), (Option<u64>, bool)> = runtime
        .layer_nodes2d
        .iter()
        .filter_map(|object| {
            let handle = object.sprite?;
            let id = runtime.generator_nodes2d.get(object.index)?.id;
            Some(((handle.layer, handle.sprite), (id, false)))
        })
        .collect();
    runtime.storyboard.apply_in_out_points();
    crate::generate::apply_to_storyboard(&mut runtime.storyboard, options, &identities);
    let backed: Vec<(usize, SpriteHandle)> = runtime
        .layer_nodes2d
        .iter()
        .filter_map(|object| Some((object.index, object.sprite?)))
        .collect();
    for (index, handle) in backed {
        let Some(id) = runtime
            .generator_nodes2d
            .get(index)
            .and_then(|node| node.id)
        else {
            continue;
        };
        mirror_sprite_commands(runtime, id, handle);
        if let Some(node) = stored2d(runtime, id) {
            node.in_point = None;
            node.out_point = None;
        }
    }
    Ok(())
}

/// A baked layer object waiting to be written: its layer, slot, creation order,
/// object id and sprites.
type PendingObject = (usize, usize, usize, Option<u64>, Vec<OsbSprite>);

/// Whether any sprite, sample or layer has an in or out point.
fn has_points(runtime: &OsbTKRuntime) -> bool {
    runtime.storyboard.layers().any(|layer| {
        layer.in_point.is_some()
            || layer.out_point.is_some()
            || layer
                .sprites()
                .iter()
                .any(|sprite| sprite.in_point.is_some() || sprite.out_point.is_some())
            || layer
                .samples()
                .iter()
                .any(|sample| sample.in_point.is_some() || sample.out_point.is_some())
    })
}

/// A baked storyboard's sprites, ordered by start time.
fn baked_sprites(baked: &Storyboard) -> Vec<OsbSprite> {
    let mut sprites: Vec<OsbSprite> = baked
        .sprite_handles()
        .into_iter()
        .map(|(_, sprite)| sprite.clone())
        .collect();
    let start = |sprite: &OsbSprite| sprite.command_time_span().map_or(0.0, |span| span.0);
    sprites.sort_by(|a, b| start(a).total_cmp(&start(b)));
    sprites
}
