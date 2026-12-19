use super::*;

#[test]
fn builds_and_bakes_plain_input() {
    let input: Bake3dInput = serde_json::from_str(
        r#"{
            "nodes": [{ "sprite": "sb/dot.png" }],
            "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
            "options": { "endTime": 0 }
        }"#,
    )
    .unwrap();
    let baked = bake_input(&input);
    assert_eq!(baked.sprites.len(), 1);
    let position = baked.sprites[0].position.value_at(0.0).unwrap();
    assert!((position.x - 427.0).abs() < 0.5);
    assert!((position.y - 240.0).abs() < 0.5);
}

#[test]
fn a_node_timeline_matches_a_static_position() {
    let with_timeline: Bake3dInput = serde_json::from_str(
        r#"{
            "nodes": [{
                "sprite": "sb/dot.png",
                "timeline": {
                    "position": { "clips": [{ "start": 0, "keys": [
                        { "time": 0, "value": [2, 0, 0] },
                        { "time": 1000, "value": [2, 0, 0] }
                    ] }] }
                }
            }],
            "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] }
        }"#,
    )
    .unwrap();
    let with_static: Bake3dInput = serde_json::from_str(
        r#"{
            "nodes": [{ "sprite": "sb/dot.png", "position": [{ "time": 0, "value": [2, 0, 0] }] }],
            "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] }
        }"#,
    )
    .unwrap();
    let a = bake_input(&with_timeline);
    let b = bake_input(&with_static);
    assert_eq!(a.sprites.len(), 1);
    let pa = a.sprites[0].position.value_at(0.0).unwrap();
    let pb = b.sprites[0].position.value_at(0.0).unwrap();
    assert!((pa.x - pb.x).abs() < 1e-6, "{pa:?} vs {pb:?}");
    assert!((pa.y - pb.y).abs() < 1e-6, "{pa:?} vs {pb:?}");
}

#[test]
fn scene_easing_expands_node_camera_and_timeline_channels() {
    let mut scene: Bake3dInput = serde_json::from_str(
        r#"{
            "nodes": [{
                "sprite": "sb/dot.png",
                "position": [{ "time": 0, "value": [0, 0, 0] }, { "time": 100, "value": [100, 0, 0] }],
                "children": [{
                    "sprite": "sb/child.png",
                    "zDepth": [{ "time": 0, "value": 0 }, { "time": 100, "value": 10 }],
                    "timeline": { "position": { "clips": [{ "start": 0, "keys": [
                        { "time": 0, "value": [0, 0, 0] },
                        { "time": 100, "value": [10, 0, 0] }
                    ] }] } }
                }]
            }],
            "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }, { "time": 100, "value": [0, 0, 10] }] }
        }"#,
    )
    .unwrap();
    scene.apply_easing(crate::animations::OsbEasing::InQuad, 4);
    assert!(scene.nodes[0].position.len() > 2);
    assert!(scene.nodes[0].children[0].z_depth.len() > 2);
    assert!(scene.camera.position.len() > 2);
    let timeline = scene.nodes[0].children[0].timeline.as_ref().unwrap();
    assert!(timeline.position.clips[0].keys.len() > 2);
    // The eased channel still spans the same time range.
    assert_eq!(scene.nodes[0].position.last().unwrap().time, 100.0);
}

#[test]
fn scene_retime_scales_nodes_timelines_and_camera() {
    let mut scene: Bake3dInput = serde_json::from_str(
        r#"{
            "nodes": [{
                "sprite": "sb/dot.png",
                "position": [{ "time": 0, "value": [0, 0, 0] }, { "time": 100, "value": [100, 0, 0] }],
                "timeline": { "scale": { "clips": [{ "start": 50, "keys": [
                    { "time": 0, "value": [1, 1, 1] },
                    { "time": 50, "value": [2, 2, 2] }
                ] }] } }
            }],
            "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }, { "time": 100, "value": [0, 0, 10] }] }
        }"#,
    )
    .unwrap();
    scene.retime(2.0, 0.0);
    assert_eq!(scene.nodes[0].position.last().unwrap().time, 200.0);
    assert_eq!(scene.camera.position.last().unwrap().time, 200.0);
    let timeline = scene.nodes[0].timeline.as_ref().unwrap();
    assert_eq!(timeline.scale.clips[0].start, 100.0);
    assert_eq!(timeline.scale.clips[0].keys.last().unwrap().time, 100.0);
}

#[test]
fn builds_a_real_group_node_from_an_empty_sprite() {
    let input: Bake3dInput = serde_json::from_str(
        r#"{ "nodes": [{ "sprite": "" }], "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] } }"#,
    )
    .unwrap();
    let (root, _, _) = build_scene_with_camera(&input);
    assert_eq!(root.children.len(), 1);
    assert_eq!(root.children[0].name(), "");
    assert!(root.children[0].children().is_empty());
    assert!(bake_input(&input).sprites.is_empty());
}

#[test]
fn builds_line_triangle_and_mesh_objects() {
    let input: Bake3dInput = serde_json::from_str(
        r#"{
            "nodes": [
                {
                    "kind": "line", "sprite": "sb/line.png", "bitmapSize": [64, 8],
                    "start": [{ "time": 0, "value": [-100, 0, 0] }],
                    "end": [{ "time": 0, "value": [100, 0, 0] }],
                    "thickness": [{ "time": 0, "value": 8 }]
                },
                {
                    "kind": "triangle", "sprite": "sb/triangle.png", "bitmapSize": [64, 64],
                    "points": [
                        [{ "time": 0, "value": [-100, -100, 0] }],
                        [{ "time": 0, "value": [100, -100, 0] }],
                        [{ "time": 0, "value": [0, 100, 0] }]
                    ]
                },
                {
                    "kind": "mesh", "sprite": "sb/mesh.png", "bitmapSize": [64, 64],
                    "vertices": [[-100, -100, 0], [100, -100, 0], [0, 100, 0]],
                    "faces": [{ "indices": [0, 1, 2], "material": "" }],
                    "materials": { "": "sb/mesh.png" }
                }
            ],
            "camera": { "position": [{ "time": 0, "value": [0, 0, 500] }] },
            "options": { "endTime": 0 }
        }"#,
    )
    .unwrap();
    let baked = bake_input(&input);
    let paths: Vec<&str> = baked
        .sprites
        .iter()
        .map(|sprite| sprite.sprite_path.as_str())
        .collect();
    assert!(paths.contains(&"sb/line.png"));
    assert!(
        paths
            .iter()
            .filter(|path| **path == "sb/triangle.png")
            .count()
            >= 2
    );
    assert!(paths.contains(&"sb/mesh.png"));
}

#[test]
fn node_color_opacity_and_inheritance_reach_the_bake() {
    let input: Bake3dInput = serde_json::from_str(
        r#"{
            "nodes": [{
                "sprite": "sb/dot.png",
                "color": [{ "time": 0, "value": [0.5, 0.25, 1.0, 1.0] }],
                "opacity": [{ "time": 0, "value": 0.5 }],
                "children": [{
                    "sprite": "sb/child.png",
                    "opacity": [{ "time": 0, "value": 0.5 }],
                    "inheritsOpacity": true
                }]
            }],
            "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
            "options": { "endTime": 0 }
        }"#,
    )
    .unwrap();
    let baked = bake_input(&input);
    let root = baked
        .sprites
        .iter()
        .find(|sprite| sprite.sprite_path == "sb/dot.png")
        .unwrap();
    let child = baked
        .sprites
        .iter()
        .find(|sprite| sprite.sprite_path == "sb/child.png")
        .unwrap();
    let color = root.color.value_at(0.0).unwrap();
    assert!((color.r - 0.5).abs() < 1e-6);
    assert!((root.opacity.value_at(0.0).unwrap() - 0.5).abs() < 1e-6);
    assert!((child.color.value_at(0.0).unwrap().r - 0.5).abs() < 1e-6);
    assert!((child.opacity.value_at(0.0).unwrap() - 0.25).abs() < 1e-6);
}

#[test]
fn selects_an_orthographic_camera() {
    let input: Bake3dInput = serde_json::from_str(
        r#"{
            "nodes": [{ "sprite": "sb/dot.png" }],
            "camera": {
                "kind": "orthographic",
                "position": [{ "time": 0, "value": [0, 0, 5] }],
                "viewHeight": [{ "time": 0, "value": 480 }]
            },
            "options": { "endTime": 0 }
        }"#,
    )
    .unwrap();
    let (_, camera, _) = build_scene_with_camera(&input);
    assert!(matches!(camera, Camera3d::Orthographic(_)));
    let baked = bake_input(&input);
    let position = baked.sprites[0].position.value_at(0.0).unwrap();
    assert!((position.x - 427.0).abs() < 1.0);
    assert!((position.y - 240.0).abs() < 1.0);
}

#[test]
fn scene_bezier_easing_matches_the_control_points() {
    let mut scene: Bake3dInput = serde_json::from_str(
        r#"{
            "nodes": [{ "sprite": "sb/dot.png", "position": [
                { "time": 0, "value": [0, 0, 0] },
                { "time": 100, "value": [100, 0, 0] }
            ] }],
            "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] }
        }"#,
    )
    .unwrap();
    scene.apply_bezier([0.42, 0.0, 0.58, 1.0], 8);
    assert!(scene.nodes[0].position.len() > 2);
    assert_eq!(
        scene.nodes[0].position.first().unwrap().value,
        [0.0, 0.0, 0.0]
    );
    assert_eq!(
        scene.nodes[0].position.last().unwrap().value,
        [100.0, 0.0, 0.0]
    );
}

#[test]
fn sorter_and_draw_below_parent_control_leaf_order() {
    let input: Bake3dInput = serde_json::from_str(
        r#"{
            "nodes": [{
                "kind": "group", "sorter": "byIndex", "children": [
                    { "sprite": "sb/low.png", "sortIndex": 1 },
                    { "sprite": "sb/high.png", "sortIndex": 5 }
                ]
            }],
            "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
            "options": { "endTime": 0 }
        }"#,
    )
    .unwrap();
    let baked = bake_input(&input);
    assert_eq!(baked.sprites[0].sprite_path, "sb/high.png");
    assert_eq!(baked.sprites[1].sprite_path, "sb/low.png");

    let below: Bake3dInput = serde_json::from_str(
        r#"{
            "nodes": [{
                "sprite": "sb/parent.png",
                "children": [{ "sprite": "sb/child.png", "drawBelowParent": true }]
            }],
            "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
            "options": { "endTime": 0 }
        }"#,
    )
    .unwrap();
    let baked = bake_input(&below);
    assert_eq!(baked.sprites[0].sprite_path, "sb/child.png");
    assert_eq!(baked.sprites[1].sprite_path, "sb/parent.png");
}

#[test]
fn line3d_ex_uses_start_and_end_thickness_and_optional_edges_and_caps() {
    let input: Bake3dInput = serde_json::from_str(
        r#"{
            "nodes": [{
                "kind": "lineEx",
                "sprite": "sb/body.png",
                "edgeSprite": "sb/edge.png",
                "capSprite": "sb/cap.png",
                "bitmapSize": [10, 10],
                "start": [{ "time": 0, "value": [-100, 0, 0] }],
                "end": [{ "time": 0, "value": [100, 0, 0] }],
                "thickness": [{ "time": 0, "value": 2 }],
                "startThickness": [{ "time": 0, "value": 1 }],
                "endThickness": [{ "time": 0, "value": 4 }]
            }],
            "camera": { "position": [{ "time": 0, "value": [0, 0, 5] }] },
            "options": { "endTime": 0 }
        }"#,
    )
    .unwrap();
    let baked = bake_input(&input);
    assert_eq!(baked.sprites.len(), 5);
    assert_eq!(baked.sprites[0].sprite_path, "sb/body.png");
    assert_eq!(baked.sprites[1].sprite_path, "sb/edge.png");
    assert_eq!(baked.sprites[2].sprite_path, "sb/edge.png");
    assert_eq!(baked.sprites[3].sprite_path, "sb/cap.png");
    assert_eq!(baked.sprites[4].sprite_path, "sb/cap.png");
    let body_height = baked.sprites[0].scale.value_at(0.0).unwrap().y;
    let edge_height = baked.sprites[1].scale.value_at(0.0).unwrap().y;
    assert!(body_height > 0.0);
    assert!(edge_height >= 0.0);
    let _ = body_height;
}
