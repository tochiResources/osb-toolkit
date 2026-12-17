use super::*;

#[test]
fn bakes_a_typed_2d_scene() {
    let _client = Client::new();
    let scene = models::Scene2d {
        root: Some(Box::new(models::Node2d {
            children: Some(vec![models::Node2d {
                sprite: Some(Some(Box::new(models::Sprite2d {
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
    let mut generator = Generator::new((640.0, 480.0));
    let storyboard = generator
        .generate_scene(SceneGenerateOptions::new(models::Scene {
            scene2d: Some(Some(Box::new(scene))),
            scene3d: None,
        }))
        .unwrap();
    let sprites: usize = storyboard
        .layers
        .iter()
        .map(|layer| layer.sprites.len())
        .sum();
    assert_eq!(sprites, 1);
}

#[test]
fn drives_the_osb_client_runtime_clients() {
    let mut generator = Generator::new((640.0, 480.0));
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
                    kind: models::CommandRequestKind::Move,
                    start_time: 0.0,
                    end_time: 1000.0,
                    easing: models::Easing::None,
                    start: Some(models::CommandValue::vector2(models::Vector2 {
                        x: 0.0,
                        y: 0.0,
                    })),
                    end: Some(models::CommandValue::vector2(models::Vector2 {
                        x: 100.0,
                        y: 0.0,
                    })),
                    parameter: None,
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
    let mut generator = Generator::new((640.0, 480.0));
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
    let mut generator = Generator::new((640.0, 480.0));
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
