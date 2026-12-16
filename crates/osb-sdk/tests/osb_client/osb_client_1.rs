use super::*;

#[test]
fn drives_the_osb_client_core_and_library_clients() {
    let _client = Client::new();
    assert!(!Core::version().unwrap().is_empty());
    assert_eq!(
        Core::apply_easing(ApplyEasingOptions {
            easing: models::Easing::InQuad,
            t: 0.5,
        })
        .unwrap(),
        0.25
    );
    assert_eq!(
        Core::apply_easing(ApplyEasingOptions::new(models::Easing::InQuad, 0.5)).unwrap(),
        0.25
    );
    assert_eq!(
        Core::apply_easing((models::Easing::InQuad, 0.5)).unwrap(),
        0.25
    );
    assert_eq!(
        create_storyboard_with((320.0, 240.0), |sb| sb.sprite_count()).unwrap(),
        0
    );

    let curve = models::CurveSpec {
        kind: models::CurveKind::Linear,
        points: vec![
            models::Vector2 { x: 0.0, y: 0.0 },
            models::Vector2 { x: 100.0, y: 0.0 },
        ],
        weights: None,
        degree: None,
    };
    assert_eq!(
        Curve::length(CurveOptions {
            curve: curve.clone()
        })
        .unwrap(),
        100.0
    );
    assert_eq!(
        Curve::point(CurvePointOptions {
            curve: curve.clone(),
            t: 0.5,
            by_arc_length: None,
        })
        .unwrap()
        .x,
        50.0
    );
    assert_eq!(
        Curve::sample(CurveSampleOptions {
            count: 3,
            curve,
            by_arc_length: None,
        })
        .unwrap()
        .points
        .len(),
        3
    );
}

#[test]
fn embeds_a_2d_scene_in_a_3d_scene() {
    let _client = Client::new();
    let sprite = models::Node2d {
        sprite: Some(Some(Box::new(models::Sprite2d {
            texture_path: "sb/2d.png".to_string(),
            origin: models::OsbOrigin::Centre,
            ..Default::default()
        }))),
        ..Default::default()
    };
    let scene2d = Scene2d::add_child(Scene2dAddChildOptions {
        child: sprite,
        scene: models::Scene2d::default(),
    })
    .unwrap();
    let scene3d = models::Scene3d {
        nodes: vec![models::Node3d {
            sprite: Some("sb/3d.png".to_string()),
            scene2d: Some(Some(Box::new(scene2d))),
            ..Default::default()
        }],
        camera: Some(Box::new(models::Camera3d {
            position: Some(vec![models::Keyframe3 {
                time: 0.0,
                value: vec![0.0, 0.0, 5.0],
            }]),
            ..Default::default()
        })),
        options: Some(Box::new(models::BakeOptions {
            end_time: Some(Some(0.0)),
            ..Default::default()
        })),
        ..Default::default()
    };
    let baked = Scene3d::generate(Scene3dGenerateOptions { input: scene3d }).unwrap();
    let paths: Vec<&str> = baked
        .sprites
        .iter()
        .map(|sprite| sprite.sprite_path.as_str())
        .collect();
    assert!(paths.contains(&"sb/3d.png"), "paths: {paths:?}");
    assert!(paths.contains(&"sb/2d.png"), "paths: {paths:?}");
}

#[test]
fn builds_a_3d_scene_with_value_ops() {
    let _client = Client::new();
    let node = Scene3d::create_node(Node3dCreateOptions {
        layer: None,
        name: None,
    })
    .unwrap();
    assert!(node.sprite.is_none());
    let sprite = models::Node3d {
        kind: Some(Some(models::Node3dKind::Sprite)),
        sprite: Some("sb/dot.png".to_string()),
        origin: Some(Some(4)),
        ..Default::default()
    };
    let scene = Scene3d::add_child(Scene3dAddChildOptions {
        child: sprite,
        scene: models::Scene3d::default(),
    })
    .unwrap();
    let scene = models::Scene3d {
        camera: Some(Box::new(models::Camera3d {
            position: Some(vec![models::Keyframe3 {
                time: 0.0,
                value: vec![0.0, 0.0, 5.0],
            }]),
            ..Default::default()
        })),
        options: Some(Box::new(models::BakeOptions {
            end_time: Some(Some(0.0)),
            ..Default::default()
        })),
        ..scene
    };
    let _ = Scene3d::time_range(Scene3dTimeRangeOptions {
        scene: scene.clone(),
    })
    .unwrap();
    let baked = Scene3d::generate(Scene3dGenerateOptions { input: scene }).unwrap();
    assert_eq!(baked.sprites.len(), 1);
}

#[test]
fn re_eases_and_retimes_a_whole_3d_scene() {
    let scene = serde_json::json!({
        "nodes": [{
            "sprite": "sb/dot.png",
            "position": [
                { "time": 0, "value": [0, 0, 0] },
                { "time": 100, "value": [100, 0, 0] }
            ],
            "children": [{
                "sprite": "sb/child.png",
                "zDepth": [
                    { "time": 0, "value": 0 },
                    { "time": 100, "value": 10 }
                ]
            }]
        }],
        "camera": {
            "position": [
                { "time": 0, "value": [0, 0, 5] },
                { "time": 100, "value": [0, 0, 10] }
            ]
        }
    });
    let eased = osb_sdk::helpers::scene3d::apply_easing(scene.clone(), "InQuad", 4).unwrap();
    assert!(
        eased["nodes"][0]["children"][0]["zDepth"]
            .as_array()
            .unwrap()
            .len()
            > 2
    );
    assert!(eased["camera"]["position"].as_array().unwrap().len() > 2);
    let retimed = osb_sdk::helpers::scene3d::retime(eased, 2.0, 0.0).unwrap();
    assert_eq!(
        retimed["nodes"][0]["position"]
            .as_array()
            .unwrap()
            .last()
            .unwrap()["time"],
        200.0
    );
    let bezier = osb_sdk::helpers::scene3d::apply_bezier(scene, [0.42, 0.0, 0.58, 1.0], 4).unwrap();
    assert!(bezier["nodes"][0]["position"].as_array().unwrap().len() > 2);

    let look =
        osb_sdk::helpers::scene3d::look_at([0.0, 0.0, 0.0], [0.0, 0.0, 10.0], [0.0, 1.0, 0.0])
            .unwrap();
    assert!(look.iter().all(|component| component.abs() < 1e-6));
    let positions: osb_sdk::helpers::Channel = serde_json::from_value(serde_json::json!({
        "keys": [
            { "time": 0, "value": [0, 0, 0] },
            { "time": 100, "value": [10, 0, 0] }
        ]
    }))
    .unwrap();
    let facing = osb_sdk::helpers::scene3d::look_at_channel(
        positions.clone(),
        [0.0, 0.0, 10.0],
        [0.0, 1.0, 0.0],
    )
    .unwrap();
    assert_eq!(facing.keys.len(), 2);
    let trails = osb_sdk::helpers::scene3d::trail(positions, 3, 100.0).unwrap();
    assert_eq!(trails.len(), 3);
    assert_eq!(trails[2].keys[0].time, 200.0);
    let billboard =
        osb_sdk::helpers::scene3d::billboard([0.0, 0.0, 0.0], [0.0, 0.0, 5.0], [0.0, 1.0, 0.0])
            .unwrap();
    assert!(billboard.iter().all(|component| component.abs() < 1e-6));

    let text = osb_sdk::helpers::scene3d::text(
        "AB",
        serde_json::json!({
            "lineHeight": 16,
            "glyphs": {
                "A": { "sprite": "sb/a.png", "advance": 10, "width": 8, "height": 12 },
                "B": { "sprite": "sb/b.png", "advance": 9, "width": 8, "height": 12 }
            }
        }),
        serde_json::json!({}),
    )
    .unwrap();
    assert_eq!(text["glyphs"].as_array().unwrap().len(), 2);
}

#[test]
fn builds_a_2d_scene_with_value_ops() {
    let _client = Client::new();
    let root = Scene2d::create_node(Scene2dCreateNodeOptions {
        name: Some("root".to_string()),
        layer: None,
    })
    .unwrap();
    let sprite = models::Node2d {
        sprite: Some(Some(Box::new(models::Sprite2d {
            texture_path: "sb/dot.png".to_string(),
            origin: models::OsbOrigin::Centre,
            ..Default::default()
        }))),
        ..Default::default()
    };
    let line = Line2d::create(Line2dCreateOptions {
        texture_path: "sb/line.png".to_string(),
        bitmap_size: Some(vec![100.0, 100.0]),
        origin: Some(models::OsbOrigin::CentreLeft),
        name: None,
    })
    .unwrap();
    assert!(line.line.is_some());
    let triangle = Triangle2d::create(Triangle2dCreateOptions {
        texture_path: "sb/tri.png".to_string(),
        bitmap_size: Some(vec![100.0, 100.0]),
        origin: Some(models::OsbOrigin::TopLeft),
        name: None,
    })
    .unwrap();
    assert!(triangle.triangle.is_some());
    let mesh = Mesh2d::create(Mesh2dCreateOptions {
        bitmap_size: Some(vec![100.0, 100.0]),
        name: Some("mesh".to_string()),
        origin: Some(models::OsbOrigin::TopLeft),
        texture_path: Some("sb/mesh.png".to_string()),
    })
    .unwrap();
    assert!(mesh.mesh.is_some());
    let scene = Scene2d::add_child(Scene2dAddChildOptions {
        child: sprite,
        scene: models::Scene2d {
            root: Some(Box::new(root)),
            ..Default::default()
        },
    })
    .unwrap();
    let scene = Scene2d::add_child(Scene2dAddChildOptions { child: line, scene }).unwrap();
    let scene = Scene2d::add_child(Scene2dAddChildOptions {
        child: triangle,
        scene,
    })
    .unwrap();
    let range = Scene2d::time_range(Scene2dTimeRangeOptions {
        scene: scene.clone(),
    })
    .unwrap();
    let _ = range;
    let storyboard = Scene2d::generate(Scene2dGenerateOptions { input: scene }).unwrap();
    let sprites: usize = storyboard
        .layers
        .iter()
        .map(|layer| layer.sprites.len())
        .sum();
    assert_eq!(sprites, 4);
}
