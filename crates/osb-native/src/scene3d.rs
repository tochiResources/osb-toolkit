//! The 3D scene value operations: factories, child insertion and time range.
//! `Scene3d.generate` itself lives in `bake.rs` (the existing bake).

/// Bakes a `Scene3dInput` JSON value, embedding any nested `scene2d` subtrees.
pub fn generate_scene3d(value: &Value) -> String {
    let Some(input) = value.get("input") else {
        return error_json("Scene3d.generate requires `input`");
    };
    let input: Bake3dInput = match serde_json::from_value(input.clone()) {
        Ok(input) => input,
        Err(error) => return error_json(&error.to_string()),
    };
    let (mut root, camera, options) = build_scene(&input);
    attach_scene2d(&mut root, &input.nodes);
    let world = World3d {
        root,
        camera,
        ..Default::default()
    };
    let baked = world.baked(&options, &Scene2dOptions::default());
    serde_json::to_string(&crate::bake::baked_dto(&baked))
        .unwrap_or_else(|error| error_json(&error.to_string()))
}

fn attach_scene2d(node: &mut Node3d, inputs: &[NodeInput]) {
    for (child, input) in node.children.iter_mut().zip(inputs) {
        if let Some(value) = input.scene2d.as_ref() {
            if let Ok(scene) = parse_scene2d(value) {
                if let Some(slot) = child.scene2d_mut() {
                    *slot = Some(Box::new(scene.root));
                }
            }
        }
        attach_scene2d_children(child.as_mut(), &input.children);
    }
}

fn attach_scene2d_children(
    node: &mut dyn osb_runtime::storyboarding3d::Object3d,
    inputs: &[NodeInput],
) {
    for (child, input) in node.children_mut().iter_mut().zip(inputs) {
        if let Some(value) = input.scene2d.as_ref() {
            if let Ok(scene) = parse_scene2d(value) {
                if let Some(slot) = child.scene2d_mut() {
                    *slot = Some(Box::new(scene.root));
                }
            }
        }
        attach_scene2d_children(child.as_mut(), &input.children);
    }
}

use serde_json::{json, Value};

use osb_runtime::storyboarding::Scene2dOptions;
use osb_runtime::storyboarding3d::{build_scene, Bake3dInput, Node3d, NodeInput, World3d};

use crate::helpers::parse_scene2d;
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

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn embeds_a_2d_scene_in_a_3d_node() {
        let value = json!({
            "input": {
                "nodes": [{
                    "sprite": "sb/3d.png",
                    "scene2d": {
                        "root": {
                            "children": [{
                                "sprite": { "texturePath": "sb/2d.png", "origin": "Centre" }
                            }]
                        }
                    }
                }],
                "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
                "options": { "endTime": 0 }
            }
        });
        let output = generate_scene3d(&value);
        assert!(output.contains("sb/3d.png"), "output: {output}");
        assert!(output.contains("sb/2d.png"), "output: {output}");
    }
}
