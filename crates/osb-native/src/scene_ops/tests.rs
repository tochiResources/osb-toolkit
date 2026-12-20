use super::*;

#[test]
fn node_add_child_converts_sprites_and_groups() {
    let value = json!({
        "node": { "name": "root" },
        "child": {
            "texturePath": "sb/dot.png",
            "origin": "Centre",
            "position": { "x": 3, "y": 4 }
        }
    });
    let output: Value = serde_json::from_str(&node2d_add_child(&value)).unwrap();
    assert_eq!(output["children"][0]["index"], 0);
    assert_eq!(output["children"][0]["sprite"]["texturePath"], "sb/dot.png");
    assert_eq!(
        output["children"][0]["transform"]["position"]["keys"][0]["value"][0],
        3.0
    );

    let value = json!({
        "node": { "name": "root" },
        "child": {
            "identifier": "Group",
            "osbLayer": "Foreground",
            "sprites": [{ "texturePath": "sb/a.png", "origin": "Centre" }]
        }
    });
    let output: Value = serde_json::from_str(&node2d_add_child(&value)).unwrap();
    assert_eq!(output["children"][0]["layer"], "Foreground");
    assert_eq!(output["children"][0]["children"][0]["index"], 0);
    assert_eq!(
        output["children"][0]["children"][0]["sprite"]["texturePath"],
        "sb/a.png"
    );

    let value = json!({
        "node": { "name": "root" },
        "children": [
            { "name": "native" },
            { "texturePath": "sb/b.png", "origin": "Centre" }
        ]
    });
    let output: Value = serde_json::from_str(&node2d_add_children(&value)).unwrap();
    let children = output["children"].as_array().unwrap();
    assert_eq!(children.len(), 2);
    assert_eq!(children[0]["index"], 0);
    assert_eq!(children[1]["index"], 1);
    assert_eq!(children[1]["sprite"]["texturePath"], "sb/b.png");
}

#[test]
fn node3d_add_children_converts_generic_children_and_rejects_cameras() {
    let value = json!({
        "node": { "name": "root", "kind": "group" },
        "children": [
            {
                "texturePath": "sb/dot.png",
                "origin": "TopLeft",
                "additive": true
            },
            {
                "identifier": "Group",
                "osbLayer": "Pass",
                "sprites": [{ "texturePath": "sb/group.png", "origin": "Centre" }]
            }
        ]
    });
    let output: Value = serde_json::from_str(&node3d_add_children(&value)).unwrap();
    let children = output["children"].as_array().unwrap();
    assert_eq!(children.len(), 2);
    assert_eq!(children[0]["index"], 0);
    assert_eq!(children[0]["kind"], "sprite");
    assert_eq!(children[0]["sprite"], "sb/dot.png");
    assert_eq!(children[0]["origin"], 0);
    assert_eq!(children[0]["additive"], true);
    assert_eq!(children[1]["index"], 1);
    assert_eq!(children[1]["kind"], "group");
    assert_eq!(children[1]["children"][0]["sprite"], "sb/group.png");

    let invalid = json!({
        "node": { "name": "root", "kind": "group" },
        "children": [{ "name": "camera", "isCamera": true }]
    });
    let output: Value = serde_json::from_str(&node3d_add_children(&invalid)).unwrap();
    assert!(output["error"].is_string());
}
