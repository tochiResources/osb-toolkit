use super::*;

fn scene_wrap_2d(scene: models::Scene2d) -> models::Scene {
    models::Scene {
        scene2d: Some(Some(Box::new(scene))),
        scene3d: None,
    }
}

fn scene_wrap_3d(scene: models::Scene3d) -> models::Scene {
    models::Scene {
        scene2d: None,
        scene3d: Some(Some(Box::new(scene))),
    }
}

fn sprite_node(texture_path: &str) -> models::Node2d {
    models::Node2d {
        sprite: Some(Some(Box::new(models::Sprite2d {
            texture_path: texture_path.to_string(),
            origin: models::OsbOrigin::Centre,
            ..Default::default()
        }))),
        ..Default::default()
    }
}

#[test]
fn drives_the_osb_client_core_and_library_clients() {
    let _client = Client::new();
    assert!(!Engine::version().unwrap().is_empty());
    assert_eq!(
        Easing::apply_easing(ApplyEasingOptions {
            easing: models::OsbEasing::InQuad,
            t: 0.5,
        })
        .unwrap(),
        0.25
    );
    assert_eq!(
        Easing::apply_easing(ApplyEasingOptions::new(models::OsbEasing::InQuad, 0.5)).unwrap(),
        0.25
    );
    assert_eq!(
        Easing::apply_easing((models::OsbEasing::InQuad, 0.5)).unwrap(),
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
    let root = Object2d::default();
    let scene2d = root
        .add_child(Object2dAddChildOptions::new(
            sprite_node("sb/2d.png").into(),
        ))
        .unwrap();
    let scene2d_model = models::Scene2d {
        root: Some(Box::new(models::Node2d {
            children: Some(vec![sprite_node("sb/2d.png")]),
            ..Default::default()
        })),
        ..Default::default()
    };
    assert_eq!(
        scene2d
            .value()
            .children
            .as_ref()
            .map(|children| children.len()),
        Some(1)
    );
    let scene3d = models::Scene3d {
        nodes: vec![models::Node3d {
            sprite: Some("sb/3d.png".to_string()),
            scene2d: Some(Some(Box::new(scene2d_model))),
            ..Default::default()
        }],
        options: Some(Box::new(models::BakeOptions {
            end_time: Some(Some(0.0)),
            ..Default::default()
        })),
        ..Default::default()
    };
    let mut generator = Generator::new((640.0, 480.0));
    let baked = generator
        .generate_scene(SceneGenerateOptions::new(scene_wrap_3d(scene3d)))
        .unwrap();
    let paths: Vec<&str> = baked
        .layers
        .iter()
        .flat_map(|layer| layer.sprites.iter())
        .map(|sprite| sprite.texture_path.as_str())
        .collect();
    assert!(paths.contains(&"sb/3d.png"), "paths: {paths:?}");
    assert!(paths.contains(&"sb/2d.png"), "paths: {paths:?}");
}

#[test]
fn adds_generic_storyboard_sprites_and_groups_as_children() {
    let _client = Client::new();
    let mut generator = Generator::new((640.0, 480.0));
    {
        let mut layer = generator
            .get_layer(LayerHandleOptions {
                name: Some("Foreground".to_string()),
                index: None,
                osb_layer: None,
            })
            .unwrap();
        layer
            .create_sprite(CreateSpriteOptions {
                path: "sb/dot.png".to_string(),
                origin: models::OsbOrigin::Centre,
                position: Some(models::Vector2 { x: 10.0, y: 20.0 }),
                layer: None,
            })
            .unwrap();
    }
    let storyboard = generator.storyboard().unwrap();
    let foreground = storyboard
        .layers
        .iter()
        .find(|layer| layer.identifier == "Foreground")
        .unwrap()
        .clone();
    let sprite = foreground.sprites[0].clone();

    let object2d = Object2d::default()
        .add_children(Object2dAddChildrenOptions::new(vec![
            sprite.clone().into(),
            foreground.clone().into(),
        ]))
        .unwrap();
    let children = object2d.value().children.as_ref().unwrap();
    assert_eq!(children.len(), 2);
    assert_eq!(children[0].index, 0);
    assert_eq!(
        children[0]
            .sprite
            .as_ref()
            .unwrap()
            .as_ref()
            .unwrap()
            .texture_path,
        "sb/dot.png"
    );
    assert_eq!(children[1].index, 1);
    assert_eq!(
        children[1].name.as_ref().and_then(|name| name.as_deref()),
        Some("Foreground")
    );
    assert_eq!(children[1].layer, Some(Some(models::OsbLayer::Foreground)));
    assert_eq!(children[1].children.as_ref().unwrap().len(), 1);

    let object3d = Object3d::default()
        .add_children(Object3dAddChildrenOptions::new(vec![
            sprite.clone().into(),
            foreground.clone().into(),
        ]))
        .unwrap();
    let nodes = object3d.value().children.as_ref().unwrap();
    assert_eq!(nodes.len(), 2);
    assert_eq!(nodes[0].index, 0);
    assert_eq!(nodes[0].kind, Some(Some(models::Node3dKind::Sprite)));
    assert_eq!(nodes[0].sprite.as_deref(), Some("sb/dot.png"));
    assert_eq!(nodes[1].index, 1);
    assert_eq!(nodes[1].kind, Some(Some(models::Node3dKind::Group)));
    assert_eq!(
        nodes[1].name.as_ref().and_then(|name| name.as_deref()),
        Some("Foreground")
    );
    assert_eq!(nodes[1].children.as_ref().unwrap().len(), 1);
    assert_eq!(nodes[1].children_inherit_layer, Some(Some(true)));

    let root2d = Node2d::new(models::Node2d {
        name: Some(Some("root".to_string())),
        ..Default::default()
    });
    let nested2d = root2d
        .add_children(Object2dAddChildrenOptions::new(vec![
            sprite.clone().into(),
            foreground.clone().into(),
        ]))
        .unwrap();
    let nested2d = nested2d.value().children.as_ref().unwrap();
    assert_eq!(nested2d.len(), 2);
    assert_eq!(nested2d[0].index, 0);
    assert_eq!(nested2d[1].index, 1);
    assert_eq!(
        nested2d[1].children.as_ref().unwrap()[0]
            .sprite
            .as_ref()
            .unwrap()
            .as_ref()
            .unwrap()
            .texture_path,
        "sb/dot.png"
    );

    let same_root2d = Object2d::default()
        .add_children(Object2dAddChildrenOptions::new(vec![sprite.clone().into()]))
        .unwrap();
    assert_eq!(same_root2d.value().children.as_ref().unwrap().len(), 1);

    let root3d = Node3d::default()
        .add_children(Object3dAddChildrenOptions::new(vec![
            sprite.clone().into(),
            foreground.clone().into(),
        ]))
        .unwrap();
    let nested3d = root3d.value().children.as_ref().unwrap();
    assert_eq!(nested3d.len(), 2);
    assert_eq!(nested3d[0].kind, Some(Some(models::Node3dKind::Sprite)));
    assert_eq!(nested3d[1].kind, Some(Some(models::Node3dKind::Group)));

    let same_root3d = Object3d::default()
        .add_child(Object3dAddChildOptions::new(sprite.into()))
        .unwrap();
    assert_eq!(same_root3d.value().children.as_ref().unwrap().len(), 1);

    let camera = models::Node3d {
        is_camera: Some(Some(true)),
        ..Default::default()
    };
    let rejected =
        Object3d::default().add_children(Object3dAddChildrenOptions::new(vec![camera.into()]));
    assert!(rejected.is_err());
}

#[test]
fn builds_a_3d_scene_with_value_ops() {
    let _client = Client::new();
    let scene = Scene3d::default();
    let node = scene
        .create_node(Node3dCreateOptions {
            layer: None,
            name: None,
        })
        .unwrap();
    assert!(node.value().sprite.as_deref().unwrap_or("").is_empty());
    let sprite = models::Node3d {
        kind: Some(Some(models::Node3dKind::Sprite)),
        sprite: Some("sb/dot.png".to_string()),
        origin: Some(Some(4)),
        ..Default::default()
    };
    let model = models::Scene3d {
        nodes: vec![sprite],
        options: Some(Box::new(models::BakeOptions {
            end_time: Some(Some(0.0)),
            ..Default::default()
        })),
        ..Default::default()
    };
    let _ = Scene3d::new(model.clone()).time_range().unwrap();
    let mut generator = Generator::new((640.0, 480.0));
    let baked = generator
        .generate_scene(SceneGenerateOptions::new(scene_wrap_3d(model)))
        .unwrap();
    let sprites: usize = baked.layers.iter().map(|layer| layer.sprites.len()).sum();
    assert_eq!(sprites, 1);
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
    let scene = Scene2d::default();
    let root = scene
        .create_node(Node2dCreateOptions {
            name: Some("root".to_string()),
            layer: None,
        })
        .unwrap();
    assert!(root
        .value()
        .sprite
        .as_ref()
        .map(|value| value.is_none())
        .unwrap_or(true));
    let layer = scene.get_layer2d("Foreground").unwrap();
    let sprite = layer
        .create_sprite(Layer2dSpriteCreateOptions {
            texture_path: "sb/dot.png".to_string(),
            additive: None,
            name: None,
            origin: Some(models::OsbOrigin::Centre),
            frames: None,
            frame_delay: None,
            loop_type: None,
            ..Default::default()
        })
        .unwrap();
    assert!(sprite.value().sprite.is_some());
    let line = layer
        .create_line(Layer2dLineCreateOptions {
            texture_path: "sb/line.png".to_string(),
            bitmap_size: Some(vec![100.0, 100.0]),
            origin: Some(models::OsbOrigin::CentreLeft),
            name: None,
        })
        .unwrap();
    assert!(line.value().line.is_some());
    let triangle = layer
        .create_triangle(Layer2dTriangleCreateOptions {
            texture_path: "sb/tri.png".to_string(),
            bitmap_size: Some(vec![100.0, 100.0]),
            origin: Some(models::OsbOrigin::TopLeft),
            name: None,
        })
        .unwrap();
    assert!(triangle.value().triangle.is_some());
    let mesh = layer
        .create_mesh(Layer2dMeshCreateOptions {
            bitmap_size: Some(vec![100.0, 100.0]),
            name: Some("mesh".to_string()),
            origin: Some(models::OsbOrigin::TopLeft),
            texture_path: Some("sb/mesh.png".to_string()),
        })
        .unwrap();
    assert!(mesh.value().mesh.is_some());
    let node2d_from = |value: &models::Object2d| -> models::Node2d {
        serde_json::from_value(serde_json::to_value(value).unwrap()).unwrap()
    };
    let object = Object2d::default()
        .add_children(Object2dAddChildrenOptions::new(vec![
            node2d_from(sprite.value()).into(),
            node2d_from(line.value()).into(),
            node2d_from(triangle.value()).into(),
        ]))
        .unwrap();
    assert_eq!(
        object
            .value()
            .children
            .as_ref()
            .map(|children| children.len()),
        Some(3)
    );
    let model = models::Scene2d {
        root: Some(Box::new(models::Node2d {
            children: Some(vec![
                sprite_node("sb/dot.png"),
                models::Node2d {
                    line: Some(Some(Box::new(models::Line2d {
                        texture_path: "sb/line.png".to_string(),
                        origin: models::OsbOrigin::CentreLeft,
                        bitmap_size: Some(Some(vec![100.0, 100.0])),
                        ..Default::default()
                    }))),
                    ..Default::default()
                },
                models::Node2d {
                    triangle: Some(Some(Box::new(models::Triangle2d {
                        texture_path: "sb/tri.png".to_string(),
                        origin: models::OsbOrigin::TopLeft,
                        bitmap_size: Some(Some(vec![100.0, 100.0])),
                        ..Default::default()
                    }))),
                    ..Default::default()
                },
            ]),
            ..Default::default()
        })),
        start_time: Some(Some(0.0)),
        end_time: Some(Some(0.0)),
        ..Default::default()
    };
    let _ = Scene2d::new(model.clone()).time_range().unwrap();
    let mut generator = Generator::new((640.0, 480.0));
    let storyboard = generator
        .generate_scene(SceneGenerateOptions::new(scene_wrap_2d(model)))
        .unwrap();
    let sprites: usize = storyboard
        .layers
        .iter()
        .map(|layer| layer.sprites.len())
        .sum();
    assert_eq!(sprites, 4);
}
