//! The 3D scene value operations: factories, child insertion and time range.
//! `Scene3d.generate` itself lives in `bake.rs` (the existing bake).

/// Bakes a `Scene3d` JSON value, embedding any nested `scene2d` subtrees
/// and selecting the active camera (the active-command camera with the largest
/// index, falling back to the largest-index camera or the legacy camera).
#[allow(dead_code)]
pub fn generate_scene3d(value: &Value) -> String {
    let Some(input_value) = value.get("input") else {
        return error_json("Scene3d.generate requires `input`");
    };
    let scene: Scene3d = match serde_json::from_value(input_value.clone()) {
        Ok(scene) => scene,
        Err(error) => return error_json(&error.to_string()),
    };
    let mut scene_value = match serde_json::to_value(&scene) {
        Ok(value) => value,
        Err(error) => return error_json(&error.to_string()),
    };
    if let Some(object) = scene_value.as_object_mut() {
        match serde_json::to_value(crate::world_ops::fallback_camera3d()) {
            Ok(camera) => {
                object.insert("camera".to_string(), camera);
            }
            Err(error) => return error_json(&error.to_string()),
        }
    }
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

use osb_api::storyboarding3d::Scene3d;
use osb_runtime::storyboarding::Scene2dOptions;
use osb_runtime::storyboarding3d::{build_scene_with_camera, Bake3dInput, NodeInput, World3d};

use crate::helpers::parse_scene2d;
use crate::{error_json, to_json};

/// `Scene3d.addChild`: append a node to the scene's root list.
#[allow(dead_code)]
pub fn add_child(value: &Value) -> String {
    let request: osb_api::storyboarding3d::Scene3dAddChildRequest =
        match serde_json::from_value(value.clone()) {
            Ok(request) => request,
            Err(error) => return error_json(&error.to_string()),
        };
    let child = osb_api::convert_node3d_child(request.child);
    if child.is_scene.unwrap_or(false) || child.is_camera.unwrap_or(false) {
        return error_json(
            "a camera or scene may only be added to a world or timeline; use World.addCamera/addScene or TimelineContext.addScene",
        );
    }
    let mut scene = request.scene;
    let mut child = child;
    child.reindex(scene.nodes.len());
    scene.nodes.push(child);
    scene.reindex_nodes();
    to_json(&scene)
}

/// `Scene3d.addChildren`: append multiple children to the scene's root list.
#[allow(dead_code)]
pub fn add_children(value: &Value) -> String {
    let request: osb_api::storyboarding3d::Scene3dAddChildrenRequest =
        match serde_json::from_value(value.clone()) {
            Ok(request) => request,
            Err(error) => return error_json(&error.to_string()),
        };
    let mut children = Vec::with_capacity(request.children.len());
    for child in request.children {
        let child = osb_api::convert_node3d_child(child);
        if child.is_scene.unwrap_or(false) || child.is_camera.unwrap_or(false) {
            return error_json(
                "a camera or scene may only be added to a world or timeline; use World.addCamera/addScene or TimelineContext.addScene",
            );
        }
        children.push(child);
    }
    let mut scene = request.scene;
    for mut child in children {
        child.reindex(scene.nodes.len());
        scene.nodes.push(child);
    }
    scene.reindex_nodes();
    to_json(&scene)
}

/// `Scene3d.timeRange`: the keyframed span of the scene's nodes and timelines.
#[allow(dead_code)]
pub fn time_range(value: &Value) -> String {
    let Some(scene) = value.get("scene") else {
        return error_json("Scene3d.timeRange requires `scene`");
    };
    let mut times = Vec::new();
    collect_times(scene.get("nodes").unwrap_or(&Value::Null), &mut times);
    collect_times(scene.get("timelines").unwrap_or(&Value::Null), &mut times);
    let start = times.iter().copied().fold(None, |min: Option<f64>, time| {
        Some(min.map_or(time, |value| value.min(time)))
    });
    let end = times.iter().copied().fold(None, |max: Option<f64>, time| {
        Some(max.map_or(time, |value| value.max(time)))
    });
    to_json(&json!({ "start": start, "end": end }))
}

#[allow(dead_code)]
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
    fn add_child_populates_indexes_without_touching_sort_index() {
        let value = json!({
            "scene": { "nodes": [] },
            "child": {
                "name": "first",
                "sortIndex": 7,
                "children": [{ "name": "nested", "sortIndex": 9 }]
            }
        });
        let scene: Value = serde_json::from_str(&add_child(&value)).unwrap();
        assert_eq!(scene["nodes"][0]["index"], 0);
        assert_eq!(scene["nodes"][0]["sortIndex"], 7.0);
        assert_eq!(scene["nodes"][0]["children"][0]["index"], 0);
        assert_eq!(scene["nodes"][0]["children"][0]["sortIndex"], 9.0);

        let next = json!({
            "scene": scene,
            "child": { "name": "second" }
        });
        let scene: Value = serde_json::from_str(&add_child(&next)).unwrap();
        assert_eq!(scene["nodes"][0]["index"], 0);
        assert_eq!(scene["nodes"][1]["index"], 1);
    }

    #[test]
    fn sort_index_drives_the_by_index_sorter() {
        let value = json!({
            "input": {
                "nodes": [{
                    "index": 0,
                    "kind": "group",
                    "sorter": "byIndex",
                    "children": [
                        { "index": 0, "sprite": "sb/low.png", "sortIndex": 1 },
                        { "index": 1, "sprite": "sb/high.png", "sortIndex": 5 }
                    ]
                }],
                "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
                "options": { "endTime": 0 }
            }
        });
        let output: Value = serde_json::from_str(&generate_scene3d(&value)).unwrap();
        assert_eq!(output["sprites"][0]["spritePath"], "sb/high.png");
        assert_eq!(output["sprites"][1]["spritePath"], "sb/low.png");
    }

    #[test]
    fn add_children_converts_generic_sprites_and_groups() {
        let value = json!({
            "scene": { "nodes": [] },
            "children": [
                {
                    "texturePath": "sb/dot.png",
                    "origin": "Centre",
                    "position": { "x": 10, "y": 20 },
                    "opacity": 0.5
                },
                {
                    "identifier": "Group",
                    "osbLayer": "Overlay",
                    "sprites": [{
                        "texturePath": "sb/group.png",
                        "origin": "Centre"
                    }]
                },
                { "name": "plain", "kind": "group" }
            ]
        });
        let output: Value = serde_json::from_str(&add_children(&value)).unwrap();
        let nodes = output["nodes"].as_array().unwrap();
        assert_eq!(nodes.len(), 3);
        assert_eq!(nodes[0]["index"], 0);
        assert_eq!(nodes[0]["kind"], "sprite");
        assert_eq!(nodes[0]["sprite"], "sb/dot.png");
        assert_eq!(nodes[0]["origin"], 4);
        assert_eq!(nodes[0]["position"][0]["value"][0], 10.0);
        assert_eq!(nodes[0]["opacity"][0]["value"], 0.5);
        assert_eq!(nodes[1]["index"], 1);
        assert_eq!(nodes[1]["kind"], "group");
        assert_eq!(nodes[1]["layer"], "Overlay");
        assert_eq!(nodes[1]["childrenInheritLayer"], true);
        assert_eq!(nodes[1]["children"][0]["index"], 0);
        assert_eq!(nodes[1]["children"][0]["sprite"], "sb/group.png");
        assert_eq!(nodes[2]["index"], 2);
        assert_eq!(nodes[2]["name"], "plain");

        let baked: Value = serde_json::from_str(&generate_scene3d(&json!({
            "input": {
                "nodes": output["nodes"],
                "options": { "endTime": 0 }
            }
        })))
        .unwrap();
        let paths: Vec<&str> = baked["sprites"]
            .as_array()
            .unwrap()
            .iter()
            .map(|sprite| sprite["spritePath"].as_str().unwrap())
            .collect();
        assert!(paths.contains(&"sb/dot.png"), "paths: {paths:?}");
        assert!(paths.contains(&"sb/group.png"), "paths: {paths:?}");
    }

    #[test]
    fn converted_children_inherit_parent_transform() {
        let child = json!({
            "texturePath": "sb/dot.png",
            "origin": "Centre"
        });
        let bake = |parent_x: f64| {
            let request = json!({
                "node": {
                    "kind": "group",
                    "position": [{ "time": 0, "value": [parent_x, 0, 0] }]
                },
                "child": child
            });
            let parent: Value =
                serde_json::from_str(&crate::scene_ops::node3d_add_child(&request)).unwrap();
            let baked = generate_scene3d(&json!({
                "input": {
                    "nodes": [parent],
                    "options": { "endTime": 0 }
                }
            }));
            let value: Value = serde_json::from_str(&baked).unwrap();
            value["sprites"][0]["commands"][0]["start"]["value"]["x"]
                .as_f64()
                .unwrap()
        };
        let base_x = bake(0.0);
        let moved_x = bake(100.0);
        assert!(moved_x > base_x + 1.0, "{base_x} -> {moved_x}");
    }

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
