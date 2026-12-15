//! The 3D scene value operations: factories, child insertion and time range.
//! `Scene3d.generate` itself lives in `bake.rs` (the existing bake).

/// Bakes a `Scene3dInput` JSON value, embedding any nested `scene2d` subtrees
/// and selecting the active camera (the active-command camera with the largest
/// index, falling back to the largest-index camera or the legacy camera).
pub fn generate_scene3d(value: &Value) -> String {
    let Some(input_value) = value.get("input") else {
        return error_json("Scene3d.generate requires `input`");
    };
    let scene: Scene3dInput = match serde_json::from_value(input_value.clone()) {
        Ok(scene) => scene,
        Err(error) => return error_json(&error.to_string()),
    };
    let selected_camera =
        crate::world_ops::select_active_camera3d(&scene, scene.options.start_time);
    let mut selected = scene;
    selected.camera = selected_camera;
    selected.cameras = Vec::new();
    let scene_value = match serde_json::to_value(&selected) {
        Ok(value) => value,
        Err(error) => return error_json(&error.to_string()),
    };
    let input: Bake3dInput = match serde_json::from_value(scene_value) {
        Ok(input) => input,
        Err(error) => return error_json(&error.to_string()),
    };
    let (mut root, camera, options) = build_scene_with_camera(&input);
    if let Err(error) = attach_scene2d(&mut root, &input.nodes) {
        return error_json(&error);
    }
    let world = World3d {
        root,
        camera,
        ..Default::default()
    };
    let baked = world.baked(&options, &Scene2dOptions::default());
    serde_json::to_string(&crate::bake::baked_dto(&baked))
        .unwrap_or_else(|error| error_json(&error.to_string()))
}

/// Embeds the `scene2d` subtrees described by `inputs` onto the matching
/// children of `node`, propagating parse errors instead of dropping content.
pub(crate) fn attach_scene2d(
    node: &mut dyn osb_runtime::storyboarding3d::Object3d,
    inputs: &[NodeInput],
) -> Result<(), String> {
    for (child, input) in node.children_mut().iter_mut().zip(inputs) {
        if let Some(value) = input.scene2d.as_ref() {
            let scene = parse_scene2d(value)?;
            if let Some(slot) = child.scene2d_mut() {
                *slot = Some(Box::new(scene.root));
            }
        }
        attach_scene2d(child.as_mut(), &input.children)?;
    }
    Ok(())
}

use serde_json::{json, Value};

use osb_api::storyboarding3d::Scene3dInput;
use osb_runtime::storyboarding::Scene2dOptions;
use osb_runtime::storyboarding3d::{build_scene_with_camera, Bake3dInput, NodeInput, World3d};

use crate::helpers::parse_scene2d;
use crate::{error_json, to_json};

/// `Scene3d.addChild`: append a node to the scene's root list.
pub fn add_child(value: &Value) -> String {
    let Some(scene) = value.get("scene") else {
        return error_json("Scene3d.addChild requires `scene`");
    };
    let Some(child) = value.get("child") else {
        return error_json("Scene3d.addChild requires `child`");
    };
    let child_node: NodeInput = match serde_json::from_value(child.clone()) {
        Ok(node) => node,
        Err(error) => return error_json(&error.to_string()),
    };
    if child_node.is_scene.unwrap_or(false) || child_node.is_camera.unwrap_or(false) {
        return error_json(
            "a camera or scene may only be added to a world, scene or timeline; use addCamera/addScene/addTimeline on the host",
        );
    }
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
