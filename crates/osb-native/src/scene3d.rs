//! Nested 2D scene attachment for 3D scene bakes.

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

use osb_runtime::storyboarding3d::NodeInput;

use crate::helpers::parse_scene2d;

#[cfg(test)]
mod tests {
    use crate::scene_ops::{generator_generate_scene, node3d_add_child, node3d_add_children};
    use serde_json::{json, Value};

    fn generate_scene(value: &Value) -> String {
        let input = value.get("input").cloned().unwrap_or(Value::Null);
        generator_generate_scene(&json!({ "scene": { "scene3d": input } }))
    }

    fn sprites(storyboard: &Value) -> Vec<&Value> {
        storyboard["layers"]
            .as_array()
            .unwrap()
            .iter()
            .flat_map(|layer| layer["sprites"].as_array().unwrap())
            .collect()
    }

    #[test]
    fn add_child_populates_indexes_without_touching_sort_index() {
        let value = json!({
            "node": { "kind": "group" },
            "child": {
                "name": "first",
                "sortIndex": 7,
                "children": [{ "name": "nested", "sortIndex": 9 }]
            }
        });
        let first: Value = serde_json::from_str(&node3d_add_child(&value)).unwrap();
        assert_eq!(first["children"][0]["index"], 0);
        assert_eq!(first["children"][0]["sortIndex"], 7.0);
        assert_eq!(first["children"][0]["children"][0]["index"], 0);
        assert_eq!(first["children"][0]["children"][0]["sortIndex"], 9.0);

        let next = json!({
            "node": first,
            "child": { "name": "second" }
        });
        let node: Value = serde_json::from_str(&node3d_add_child(&next)).unwrap();
        let children = node["children"].as_array().unwrap();
        assert_eq!(children[0]["index"], 0);
        assert_eq!(children[1]["index"], 1);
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
        let output: Value = serde_json::from_str(&generate_scene(&value)).unwrap();
        let paths: Vec<&str> = sprites(&output)
            .iter()
            .map(|sprite| sprite["texturePath"].as_str().unwrap())
            .collect();
        assert_eq!(paths, vec!["sb/high.png", "sb/low.png"]);
    }

    #[test]
    fn add_children_converts_generic_sprites_and_groups() {
        let value = json!({
            "node": { "kind": "group" },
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
        let output: Value = serde_json::from_str(&node3d_add_children(&value)).unwrap();
        let nodes = output["children"].as_array().unwrap();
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

        let baked: Value = serde_json::from_str(&generate_scene(&json!({
            "input": {
                "nodes": [output],
                "options": { "endTime": 0 }
            }
        })))
        .unwrap();
        let paths: Vec<&str> = sprites(&baked)
            .iter()
            .map(|sprite| sprite["texturePath"].as_str().unwrap())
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
            let parent: Value = serde_json::from_str(&node3d_add_child(&request)).unwrap();
            let baked = generate_scene(&json!({
                "input": {
                    "nodes": [parent],
                    "options": { "endTime": 0 }
                }
            }));
            let value: Value = serde_json::from_str(&baked).unwrap();
            sprites(&value)[0]["commands"][0]["start"]["value"]["x"]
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
        let output = generate_scene(&value);
        assert!(output.contains("sb/3d.png"), "output: {output}");
        assert!(output.contains("sb/2d.png"), "output: {output}");
    }
}
