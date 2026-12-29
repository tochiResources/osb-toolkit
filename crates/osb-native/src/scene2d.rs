//! Typed 2D scene value operations.

use serde_json::{json, Value};

use crate::to_json;

/// `Scene2d.createNode`: an empty group node.
pub fn create_node_typed(request: osb_api::Scene2dCreateNodeRequest) -> String {
    let mut node = serde_json::Map::new();
    node.insert("index".to_string(), json!(0));
    if let Some(name) = request.name {
        node.insert("name".to_string(), json!(name));
    }
    let layer = request.layer.or_else(|| {
        request.layer_handle.map(|handle| match handle {
            0 => osb_api::OsbLayer::Background,
            1 => osb_api::OsbLayer::Fail,
            2 => osb_api::OsbLayer::Pass,
            4 => osb_api::OsbLayer::Overlay,
            _ => osb_api::OsbLayer::Foreground,
        })
    });
    if let Some(layer) = layer {
        node.insert(
            "layer".to_string(),
            serde_json::to_value(layer).unwrap_or(Value::Null),
        );
    }
    to_json(&Value::Object(node))
}

/// `Scene2d.createNode`: an empty group node.
pub fn create_node(value: &Value) -> String {
    let mut node = serde_json::Map::new();
    node.insert("index".to_string(), json!(0));
    if let Some(name) = value.get("name").filter(|name| !name.is_null()) {
        node.insert("name".to_string(), name.clone());
    }
    if let Some(layer) = value.get("layer").filter(|layer| !layer.is_null()) {
        let normalized = match layer.as_str() {
            Some("Background") => json!("Background"),
            Some("Fail") => json!("Fail"),
            Some("Pass") => json!("Pass"),
            Some("Foreground") => json!("Foreground"),
            Some("Overlay") => json!("Overlay"),
            Some(_) => json!("Foreground"),
            None => layer.clone(),
        };
        node.insert("layer".to_string(), normalized);
    } else if let Some(handle) = value
        .get("layerHandle")
        .or_else(|| value.get("layer_handle"))
        .and_then(Value::as_u64)
    {
        let layer = match handle {
            0 => "Background",
            1 => "Fail",
            2 => "Pass",
            4 => "Overlay",
            _ => "Foreground",
        };
        node.insert("layer".to_string(), json!(layer));
    }
    to_json(&Value::Object(node))
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::scene_ops::{generator_generate_scene, node2d_add_child, node2d_add_children};

    fn generate_scene(value: &Value) -> String {
        let input = value.get("input").cloned().unwrap_or(Value::Null);
        generator_generate_scene(&json!({ "scene": { "scene2d": input } }))
    }

    #[test]
    fn add_child_populates_node_indexes() {
        let value = json!({
            "node": {},
            "child": {
                "name": "first",
                "children": [{ "name": "nested" }]
            }
        });
        let first: Value = serde_json::from_str(&node2d_add_child(&value)).unwrap();
        assert_eq!(first["index"], 0);
        assert_eq!(first["children"][0]["index"], 0);
        assert_eq!(first["children"][0]["children"][0]["index"], 0);

        let next = json!({
            "node": first,
            "child": { "name": "second" }
        });
        let node: Value = serde_json::from_str(&node2d_add_child(&next)).unwrap();
        let children = node["children"].as_array().unwrap();
        assert_eq!(children[0]["index"], 0);
        assert_eq!(children[1]["index"], 1);
    }

    #[test]
    fn generates_a_2d_sprite() {
        let value = json!({
            "input": {
                "root": {
                    "children": [
                        { "sprite": { "texturePath": "sb/dot.png", "origin": "Centre" } }
                    ]
                },
                "startTime": 0,
                "endTime": 0
            }
        });
        let output = generate_scene(&value);
        assert!(output.contains("sb/dot.png"), "output: {output}");
        assert!(!output.contains("\"error\""), "output: {output}");
    }

    #[test]
    fn generates_a_2d_mesh() {
        let value = json!({
            "input": {
                "root": {
                    "children": [{
                        "mesh": {
                            "texturePath": "sb/mesh.png",
                            "origin": "TopLeft",
                            "vertices": [
                                { "x": 0, "y": 0 },
                                { "x": 100, "y": 0 },
                                { "x": 0, "y": 100 }
                            ],
                            "faces": [{ "indices": [0, 1, 2] }],
                            "bitmapSize": [100, 100]
                        }
                    }]
                },
                "startTime": 0,
                "endTime": 16
            }
        });
        let output = generate_scene(&value);
        assert!(!output.contains("\"error\""), "output: {output}");
        assert!(output.contains("sb/mesh.png"), "output: {output}");
    }

    #[test]
    fn generates_a_2d_triangle() {
        let value = json!({
            "input": {
                "root": {
                    "children": [{
                        "triangle": {
                            "texturePath": "sb/tri.png",
                            "origin": "TopLeft",
                            "points": [
                                { "keys": [{ "time": 0, "value": [0, 0] }] },
                                { "keys": [{ "time": 0, "value": [100, 0] }] },
                                { "keys": [{ "time": 0, "value": [0, 100] }] }
                            ],
                            "bitmapSize": [100, 100]
                        }
                    }]
                },
                "startTime": 0,
                "endTime": 16
            }
        });
        let output = generate_scene(&value);
        assert!(!output.contains("\"error\""), "output: {output}");
        assert!(output.contains("sb/tri.png"), "output: {output}");
    }

    #[test]
    fn add_children_converts_sprites_and_groups_and_bakes_inheritance() {
        let value = json!({
            "node": {
                "transform": {
                    "position": {
                        "keys": [{ "time": 0, "value": [5, 5] }]
                    }
                }
            },
            "children": [
                {
                    "texturePath": "sb/sprite.png",
                    "origin": "Centre",
                    "position": { "x": 10, "y": 20 },
                    "commands": [{
                        "kind": "move",
                        "startTime": 0,
                        "endTime": 100,
                        "easing": "OutQuad",
                        "start": { "kind": "vector2", "value": { "x": 10, "y": 20 } },
                        "end": { "kind": "vector2", "value": { "x": 110, "y": 20 } }
                    }]
                },
                {
                    "identifier": "Group",
                    "osbLayer": "Overlay",
                    "reverseDepth": false,
                    "sprites": [{
                        "texturePath": "sb/group.png",
                        "origin": "Centre"
                    }],
                    "samples": []
                },
                { "name": "plain" }
            ]
        });
        let output: Value = serde_json::from_str(&node2d_add_children(&value)).unwrap();
        let children = output["children"].as_array().unwrap();
        assert_eq!(children.len(), 3);
        assert_eq!(children[0]["index"], 0);
        assert_eq!(children[0]["sprite"]["texturePath"], "sb/sprite.png");
        assert_eq!(children[1]["index"], 1);
        assert_eq!(children[1]["name"], "Group");
        assert_eq!(children[1]["layer"], "Overlay");
        assert_eq!(children[1]["children"][0]["index"], 0);
        assert_eq!(
            children[1]["children"][0]["sprite"]["texturePath"],
            "sb/group.png"
        );
        assert_eq!(children[2]["index"], 2);
        assert_eq!(children[2]["name"], "plain");

        let generated: Value = serde_json::from_str(&generate_scene(&json!({
            "input": {
                "root": output,
                "startTime": 0,
                "endTime": 100
            }
        })))
        .unwrap();
        let sprites: Vec<&Value> = generated["layers"]
            .as_array()
            .unwrap()
            .iter()
            .flat_map(|layer| layer["sprites"].as_array().unwrap())
            .collect();
        let sprite = sprites
            .iter()
            .find(|sprite| sprite["texturePath"] == "sb/sprite.png")
            .expect("converted sprite baked");
        // Only x changes, so the bake writes moveX commands and holds y once.
        let first = |kind: &str| {
            sprite["commands"]
                .as_array()
                .unwrap()
                .iter()
                .find(|command| command["kind"] == kind)
                .unwrap_or_else(|| panic!("{kind} command"))
                .clone()
        };
        assert_eq!(first("moveX")["start"]["value"], 15.0);
        assert_eq!(first("moveY")["start"]["value"], 25.0);
        let group = sprites
            .iter()
            .find(|sprite| sprite["texturePath"] == "sb/group.png")
            .expect("group sprite baked");
        let layer = generated["layers"]
            .as_array()
            .unwrap()
            .iter()
            .find(|layer| {
                layer["sprites"]
                    .as_array()
                    .unwrap()
                    .iter()
                    .any(|sprite| sprite["texturePath"] == "sb/group.png")
            })
            .unwrap();
        assert_eq!(layer["osbLayer"], "Overlay");
        assert_eq!(group["texturePath"], "sb/group.png");
    }

    #[test]
    fn generates_a_2d_line() {
        let value = json!({
            "input": {
                "root": {
                    "children": [{
                        "line": {
                            "texturePath": "sb/line.png",
                            "origin": "CentreLeft",
                            "start": { "keys": [{ "time": 0, "value": [10, 20] }] },
                            "end": { "keys": [{ "time": 0, "value": [110, 20] }] },
                            "thickness": { "keys": [{ "time": 0, "value": [4] }] },
                            "bitmapSize": [100, 100]
                        }
                    }]
                },
                "startTime": 0,
                "endTime": 16
            }
        });
        let output = generate_scene(&value);
        assert!(!output.contains("\"error\""), "output: {output}");
        assert!(output.contains("sb/line.png"), "output: {output}");
        assert!(output.contains("\"scale\""), "output: {output}");
    }
}
