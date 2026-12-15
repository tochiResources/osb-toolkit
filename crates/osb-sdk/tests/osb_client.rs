use osb_sdk::models;
use osb_sdk::osb_client::*;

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
    let sprite = models::Node2dInput {
        sprite: Some(Some(Box::new(models::Sprite2dInput {
            texture_path: "sb/2d.png".to_string(),
            origin: models::OsbOrigin::Centre,
            ..Default::default()
        }))),
        ..Default::default()
    };
    let scene2d = Scene2d::add_child(Scene2dAddChildOptions {
        child: sprite,
        scene: models::Scene2dInput::default(),
    })
    .unwrap();
    let scene3d = models::Scene3dInput {
        nodes: vec![models::Node3dInput {
            sprite: Some("sb/3d.png".to_string()),
            scene2d: Some(Some(Box::new(scene2d))),
            ..Default::default()
        }],
        camera: Some(Box::new(models::Camera3dInput {
            position: Some(vec![models::Keyframe3 {
                time: 0.0,
                value: vec![0.0, 0.0, 5.0],
            }]),
            ..Default::default()
        })),
        options: Some(Box::new(models::BakeOptionsInput {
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
    let sprite = models::Node3dInput {
        kind: Some(Some(models::Node3dKind::Sprite)),
        sprite: Some("sb/dot.png".to_string()),
        origin: Some(Some(4)),
        ..Default::default()
    };
    let scene = Scene3d::add_child(Scene3dAddChildOptions {
        child: sprite,
        scene: models::Scene3dInput::default(),
    })
    .unwrap();
    let scene = models::Scene3dInput {
        camera: Some(Box::new(models::Camera3dInput {
            position: Some(vec![models::Keyframe3 {
                time: 0.0,
                value: vec![0.0, 0.0, 5.0],
            }]),
            ..Default::default()
        })),
        options: Some(Box::new(models::BakeOptionsInput {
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
    let sprite = models::Node2dInput {
        sprite: Some(Some(Box::new(models::Sprite2dInput {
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
    })
    .unwrap();
    assert!(line.line.is_some());
    let triangle = Triangle2d::create(Triangle2dCreateOptions {
        texture_path: "sb/tri.png".to_string(),
        bitmap_size: Some(vec![100.0, 100.0]),
        origin: Some(models::OsbOrigin::TopLeft),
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
        scene: models::Scene2dInput {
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

#[test]
fn bakes_a_typed_2d_scene() {
    let _client = Client::new();
    let scene = models::Scene2dInput {
        root: Some(Box::new(models::Node2dInput {
            children: Some(vec![models::Node2dInput {
                sprite: Some(Some(Box::new(models::Sprite2dInput {
                    texture_path: "sb/dot.png".to_string(),
                    origin: models::OsbOrigin::Centre,
                    ..Default::default()
                }))),
                ..Default::default()
            }]),
            ..Default::default()
        })),
        start_time: Some(Some(0.0)),
        end_time: Some(Some(0.0)),
        ..Default::default()
    };
    let storyboard = Scene2d::generate(Scene2dGenerateOptions { input: scene }).unwrap();
    let sprites: usize = storyboard
        .layers
        .iter()
        .map(|layer| layer.sprites.len())
        .sum();
    assert_eq!(sprites, 1);
}

#[test]
fn drives_the_osb_client_runtime_clients() {
    let mut generator = Generator::new(640.0, 480.0);
    assert_eq!(generator.sprite_count().unwrap(), 0);
    let layer_index = {
        let mut layer = generator
            .get_layer(LayerHandleOptions {
                name: Some("Foreground".to_string()),
                index: None,
                osb_layer: None,
            })
            .unwrap();
        let layer_index = layer.handle().layer;
        let sprite_index = {
            let mut sprite = layer
                .create_sprite(CreateSpriteOptions {
                    path: "sb/dot.png".to_string(),
                    origin: models::OsbOrigin::Centre,
                    position: None,
                    layer: None,
                })
                .unwrap();
            sprite
                .command(CommandOptions {
                    kind: "move".to_string(),
                    start_time: 0.0,
                    end_time: 1000.0,
                    easing: models::Easing::None,
                    start: Some(serde_json::json!({ "x": 0.0, "y": 0.0 })),
                    end: Some(serde_json::json!({ "x": 100.0, "y": 0.0 })),
                    parameter: None,
                    start_value: None,
                    end_value: None,
                    cubic_bezier: None,
                })
                .unwrap();
            let state = sprite.state_at(SpriteTimeOptions { time: 500.0 }).unwrap();
            assert!((state.position.x - 50.0).abs() < 0.1);
            assert!(!state.flip_h);
            assert!(!state.flip_v);
            assert_eq!(sprite.layer(), layer_index);
            sprite.sprite()
        };
        assert!(layer.discard_sprite(sprite_index).unwrap());
        layer_index
    };
    let _ = layer_index;
    {
        let mut layer = generator
            .get_layer(LayerHandleOptions {
                name: Some("Foreground".to_string()),
                index: None,
                osb_layer: None,
            })
            .unwrap();
        let _animation = layer
            .create_animation(CreateAnimationOptions {
                path: "sb/anim.png".to_string(),
                frames: 2,
                frame_delay: 100.0,
                loop_type: models::OsbLoopType::LoopForever,
                origin: models::OsbOrigin::Centre,
                position: models::Vector2 { x: 0.0, y: 0.0 },
                layer: None,
            })
            .unwrap();
        let mut child = layer.create_group().unwrap();
        child
            .create_sprite(CreateSpriteOptions {
                path: "sb/child.png".to_string(),
                origin: models::OsbOrigin::Centre,
                position: None,
                layer: None,
            })
            .unwrap();
    }
    assert_eq!(generator.sprite_count().unwrap(), 2);
    assert!(!generator.storyboard().unwrap().layers.is_empty());
}

#[test]
fn supports_transactions_on_generated_generator() {
    let mut generator = Generator::new(640.0, 480.0);
    generator.begin_transaction().unwrap();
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
                path: "sb/temporary.png".to_string(),
                origin: models::OsbOrigin::Centre,
                position: None,
                layer: None,
            })
            .unwrap();
    }
    assert_eq!(generator.sprite_count().unwrap(), 1);
    assert!(generator.rollback_transaction().unwrap());
    assert_eq!(generator.sprite_count().unwrap(), 0);

    generator.begin_transaction().unwrap();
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
                path: "sb/committed.png".to_string(),
                origin: models::OsbOrigin::Centre,
                position: None,
                layer: None,
            })
            .unwrap();
    }
    assert!(generator.commit_transaction().unwrap());
    assert_eq!(generator.sprite_count().unwrap(), 1);
}

#[test]
fn resolves_layers_through_get_layer() {
    let mut generator = Generator::new(640.0, 480.0);
    let created = {
        let created = generator
            .get_layer(LayerHandleOptions {
                name: Some("Lyrics".to_string()),
                index: None,
                osb_layer: Some(models::OsbLayer::Overlay),
            })
            .unwrap()
            .handle()
            .layer;
        let again = generator
            .get_layer(LayerHandleOptions {
                name: Some("Lyrics".to_string()),
                index: None,
                osb_layer: Some(models::OsbLayer::Pass),
            })
            .unwrap()
            .handle()
            .layer;
        assert_eq!(created, again);
        let hud = generator
            .get_layer(LayerHandleOptions {
                name: Some("Hud".to_string()),
                index: None,
                osb_layer: Some(models::OsbLayer::Pass),
            })
            .unwrap()
            .handle()
            .layer;
        let hud_again = generator
            .get_layer(LayerHandleOptions {
                name: Some("Hud".to_string()),
                index: None,
                osb_layer: Some(models::OsbLayer::Fail),
            })
            .unwrap()
            .handle()
            .layer;
        assert_eq!(hud, hud_again);
        let background = generator
            .get_layer(LayerHandleOptions {
                name: None,
                index: Some(0),
                osb_layer: None,
            })
            .unwrap()
            .handle()
            .layer;
        let background_by_name = generator
            .get_layer(LayerHandleOptions {
                name: Some("Background".to_string()),
                index: None,
                osb_layer: None,
            })
            .unwrap()
            .handle()
            .layer;
        assert_eq!(background, background_by_name);
        let foreground = generator
            .get_layer(LayerHandleOptions {
                name: None,
                index: Some(0),
                osb_layer: Some(models::OsbLayer::Foreground),
            })
            .unwrap()
            .handle()
            .layer;
        let foreground_by_name = generator
            .get_layer(LayerHandleOptions {
                name: Some("Foreground".to_string()),
                index: None,
                osb_layer: None,
            })
            .unwrap()
            .handle()
            .layer;
        assert_eq!(foreground, foreground_by_name);
        created
    };

    let storyboard = generator.storyboard().unwrap();
    let lyrics = storyboard
        .layers
        .iter()
        .find(|layer| layer.identifier == "Lyrics")
        .unwrap();
    assert_eq!(lyrics.osb_layer, models::OsbLayer::Overlay);
    let hud = storyboard
        .layers
        .iter()
        .find(|layer| layer.identifier == "Hud")
        .unwrap();
    assert_eq!(hud.osb_layer, models::OsbLayer::Pass);
    assert!(created >= 0);
}

#[test]
fn accepts_structured_helper_input() {
    let _client = Client::new();
    let result = Helpers::call(HelperOptions {
        name: "keyframe.scaleKeyframes".to_string(),
        input: Some(serde_json::json!({
            "channel": {
                "keys": [
                    {"time": 0.0, "value": [1.0, 2.0]},
                    {"time": 100.0, "value": [3.0, 4.0]}
                ]
            },
            "factor": 2.0
        })),
    })
    .unwrap();
    assert_eq!(result["keys"][1]["value"][0], 6.0);
    assert_eq!(result["keys"][1]["value"][1], 8.0);
}

#[test]
fn drives_curve_fit_stroke_and_boolean() {
    let _client = Client::new();
    let line: Vec<models::Vector2> = (0..=10)
        .map(|index| models::Vector2 {
            x: index as f64 * 10.0,
            y: 0.0,
        })
        .collect();
    let fit = Curve::fit(FitOptions {
        points: line.clone(),
        tolerance: 0.5,
    })
    .unwrap();
    assert_eq!(fit.curves.len(), 1);

    let stroke = Curve::stroke(StrokeOptions {
        points: line,
        width: 4.0,
        closed: Some(false),
    })
    .unwrap();
    assert_eq!(stroke.points.len(), 22);

    let square = |x: f64| {
        vec![
            models::Vector2 { x, y: 0.0 },
            models::Vector2 {
                x: x + 10.0,
                y: 0.0,
            },
            models::Vector2 {
                x: x + 10.0,
                y: 10.0,
            },
            models::Vector2 { x, y: 10.0 },
        ]
    };
    let result = Curve::boolean(BooleanOptions {
        subject: square(0.0),
        clip: square(5.0),
        operation: models::BooleanOperation::Intersection,
    })
    .unwrap();
    assert_eq!(result.contours.len(), 1);
    assert_eq!(result.contours[0].len(), 4);
}

#[test]
fn bakes_typed_node_timelines() {
    let _client = Client::new();
    let timeline = models::TransformTimeline2dInput {
        position: Some(Box::new(models::TimelineInput {
            clips: Some(vec![models::TimelineClipInput {
                start: Some(0.0),
                keys: Some(vec![
                    models::TimelineKeyInput {
                        time: 0.0,
                        value: Some(vec![0.0, 0.0]),
                        easing: None,
                    },
                    models::TimelineKeyInput {
                        time: 100.0,
                        value: Some(vec![50.0, 0.0]),
                        easing: None,
                    },
                ]),
            }]),
            children: None,
        })),
        ..Default::default()
    };
    let scene = models::Scene2dInput {
        root: Some(Box::new(models::Node2dInput {
            timeline: Some(Some(Box::new(timeline))),
            children: Some(vec![models::Node2dInput {
                sprite: Some(Some(Box::new(models::Sprite2dInput {
                    texture_path: "sb/dot.png".to_string(),
                    ..Default::default()
                }))),
                ..Default::default()
            }]),
            ..Default::default()
        })),
        start_time: Some(Some(0.0)),
        end_time: Some(Some(100.0)),
        ..Default::default()
    };
    let storyboard = Scene2d::generate(Scene2dGenerateOptions { input: scene }).unwrap();
    let commands: usize = storyboard
        .layers
        .iter()
        .flat_map(|layer| layer.sprites.iter())
        .map(|sprite| sprite.commands.len())
        .sum();
    assert!(commands > 0);
}
