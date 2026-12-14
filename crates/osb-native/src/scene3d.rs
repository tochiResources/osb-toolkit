//! The 3D scene value operations: factories, child insertion and time range.
//! `Scene3d.generate` itself lives in `bake.rs` (the existing bake).

use serde_json::{json, Value};

use crate::{error_json, to_json};

/// `Scene3d.createNode`: an empty node.
pub fn create_node(_value: &Value) -> String {
    to_json(&json!({ "sprite": "" }))
}

/// `Scene3d.createSprite`: a sprite node.
pub fn create_sprite(value: &Value) -> String {
    let Some(sprite) = value.get("texturePath").and_then(Value::as_str) else {
        return error_json("Scene3d.createSprite requires `texturePath`");
    };
    let mut node = serde_json::Map::new();
    node.insert("sprite".to_string(), json!(sprite));
    if let Some(origin) = value.get("origin").filter(|origin| !origin.is_null()) {
        node.insert("origin".to_string(), origin.clone());
    }
    if let Some(additive) = value.get("additive").filter(|additive| !additive.is_null()) {
        node.insert("additive".to_string(), additive.clone());
    }
    to_json(&Value::Object(node))
}

/// `Scene3d.addChild`: append a node to the scene's root list.
pub fn add_child(value: &Value) -> String {
    let Some(scene) = value.get("scene") else {
        return error_json("Scene3d.addChild requires `scene`");
    };
    let Some(child) = value.get("child") else {
        return error_json("Scene3d.addChild requires `child`");
    };
    let mut scene = scene.clone();
    let Some(scene_object) = scene.as_object_mut() else {
        return error_json("Scene3d.addChild requires an object `scene`");
    };
    let nodes = scene_object
        .entry("nodes".to_string())
        .or_insert_with(|| json!([]));
    let Some(nodes) = nodes.as_array_mut() else {
        return error_json("Scene3d.addChild requires an array `nodes`");
    };
    nodes.push(child.clone());
    to_json(&scene)
}

/// `Scene3d.timeRange`: the keyframed span of the nodes and camera.
pub fn time_range(value: &Value) -> String {
    let Some(scene) = value.get("scene") else {
        return error_json("Scene3d.timeRange requires `scene`");
    };
    let mut times = Vec::new();
    collect_times(scene.get("nodes").unwrap_or(&Value::Null), &mut times);
    collect_times(scene.get("camera").unwrap_or(&Value::Null), &mut times);
    let start = times.iter().copied().fold(None, |min: Option<f64>, time| {
        Some(min.map_or(time, |value| value.min(time)))
    });
    let end = times.iter().copied().fold(None, |max: Option<f64>, time| {
        Some(max.map_or(time, |value| value.max(time)))
    });
    to_json(&json!({ "start": start, "end": end }))
}

fn collect_times(value: &Value, times: &mut Vec<f64>) {
    match value {
        Value::Object(object) => {
            if let Some(time) = object.get("time").and_then(Value::as_f64) {
                times.push(time);
            }
            for value in object.values() {
                collect_times(value, times);
            }
        }
        Value::Array(items) => {
            for item in items {
                collect_times(item, times);
            }
        }
        _ => {}
    }
}
