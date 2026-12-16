//! The typed `Scene2d.generate` operation: parse a plain 2D scene and bake it
//! into the wire `Storyboard` model. Reuses the existing `scene2d` parser that
//! powers the legacy helper namespace.

use serde_json::{json, Value};

use crate::helpers::{parse_scene2d, scene2d_options_from};
use crate::{error_json, to_json};

/// Bakes a `Scene2d` JSON value into a `Storyboard` JSON response.
pub fn generate_scene2d(value: &Value) -> String {
    let Some(input) = value.get("input") else {
        return error_json("Scene2d.generate requires `input`");
    };
    let scene = match parse_scene2d(input) {
        Ok(scene) => scene,
        Err(error) => return error_json(&error),
    };
    let options = scene2d_options_from(input);
    let storyboard = scene.bake(&options);
    to_json(&osb_api::storyboard::Storyboard::from(&storyboard))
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

/// `Scene2d.addChild`: append a child to the scene's root node.
pub fn add_child(value: &Value) -> String {
    let request: osb_api::storyboarding2d::Scene2dAddChildRequest =
        match serde_json::from_value(value.clone()) {
            Ok(request) => request,
            Err(error) => return error_json(&error.to_string()),
        };
    let mut scene = request.scene;
    let mut child = request.child;
    child.reindex(scene.root.children.len());
    scene.root.children.push(child);
    scene.reindex_nodes();
    to_json(&scene)
}

/// `Scene2d.timeRange`: the scene's keyframed span.
pub fn time_range(value: &Value) -> String {
    let Some(scene_value) = value.get("scene") else {
        return error_json("Scene2d.timeRange requires `scene`");
    };
    let scene = match parse_scene2d(scene_value) {
        Ok(scene) => scene,
        Err(error) => return error_json(&error),
    };
    let (start, end) = scene
        .time_range()
        .map(|(start, end)| (Some(start), Some(end)))
        .unwrap_or((None, None));
    to_json(&osb_api::storyboarding2d::Scene2dTimeRangeResult { start, end })
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn add_child_populates_node_indexes() {
        let value = serde_json::json!({
            "scene": { "root": {} },
            "child": {
                "name": "first",
                "children": [{ "name": "nested" }]
            }
        });
        let scene: Value = serde_json::from_str(&add_child(&value)).unwrap();
        assert_eq!(scene["root"]["index"], 0);
        assert_eq!(scene["root"]["children"][0]["index"], 0);
        assert_eq!(scene["root"]["children"][0]["children"][0]["index"], 0);

        let next = serde_json::json!({
            "scene": scene,
            "child": { "name": "second" }
        });
        let scene: Value = serde_json::from_str(&add_child(&next)).unwrap();
        let children = scene["root"]["children"].as_array().unwrap();
        assert_eq!(children[0]["index"], 0);
        assert_eq!(children[1]["index"], 1);
    }

    #[test]
    fn generates_a_2d_sprite() {
        let value = serde_json::json!({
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
        let output = generate_scene2d(&value);
        assert!(output.contains("sb/dot.png"), "output: {output}");
        assert!(!output.contains("\"error\""), "output: {output}");
    }

    #[test]
    fn generates_a_2d_mesh() {
        let value = serde_json::json!({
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
        let output = generate_scene2d(&value);
        assert!(!output.contains("\"error\""), "output: {output}");
        assert!(output.contains("sb/mesh.png"), "output: {output}");
    }

    #[test]
    fn generates_a_2d_triangle() {
        let value = serde_json::json!({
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
        let output = generate_scene2d(&value);
        assert!(!output.contains("\"error\""), "output: {output}");
        assert!(output.contains("sb/tri.png"), "output: {output}");
    }

    #[test]
    fn generates_a_2d_line() {
        let value = serde_json::json!({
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
        let output = generate_scene2d(&value);
        assert!(!output.contains("\"error\""), "output: {output}");
        assert!(output.contains("sb/line.png"), "output: {output}");
        assert!(output.contains("\"scale\""), "output: {output}");
    }
}
