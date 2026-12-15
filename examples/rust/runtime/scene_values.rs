// Generator scene-value factories and stateless scene baking through the
// Scene2d/Scene3d clients.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example scene_values

use osb_sdk::models::{
    BakeOptionsInput, Camera3dInput, Keyframe3, Node2dInput, Node3dInput, Node3dKind, OsbLayer,
    OsbOrigin, Scene3dInput, Sprite2dInput,
};
use osb_sdk::osb_client::{
    Client, Node3dCreateOptions, Scene2dAddChildOptions, Scene2dCreateNodeOptions,
    Scene2dGenerateOptions, Scene3dAddChildOptions, Scene3dGenerateOptions,
};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let _client = Client::new();

    let root = osb_sdk::osb_client::Scene2d::create_node(Scene2dCreateNodeOptions {
        layer: Some(OsbLayer::Foreground),
        name: Some("root".to_string()),
    })?;
    let sprite = Node2dInput {
        sprite: Some(Some(Box::new(Sprite2dInput {
            texture_path: "sb/dot.png".to_string(),
            origin: OsbOrigin::Centre,
            ..Default::default()
        }))),
        ..Default::default()
    };
    let scene2d = osb_sdk::osb_client::Scene2d::add_child(Scene2dAddChildOptions {
        child: sprite,
        scene: osb_sdk::models::Scene2dInput {
            root: Some(Box::new(root)),
            ..Default::default()
        },
    })?;
    let generated_scene = osb_sdk::osb_client::Scene2d::generate(Scene2dGenerateOptions { input: scene2d })?;

    let node = osb_sdk::osb_client::Scene3d::create_node(Node3dCreateOptions {
        layer: Some(OsbLayer::Foreground),
        name: Some("root3d".to_string()),
    })?;
    let world_sprite = Node3dInput {
        kind: Some(Some(Node3dKind::Sprite)),
        sprite: Some("sb/dot3d.png".to_string()),
        origin: Some(Some(4)),
        additive: Some(Some(false)),
        ..Default::default()
    };
    let world = osb_sdk::osb_client::Scene3d::add_child(Scene3dAddChildOptions {
        child: node,
        scene: Scene3dInput::default(),
    })?;
    let world = osb_sdk::osb_client::Scene3d::add_child(Scene3dAddChildOptions {
        child: world_sprite,
        scene: world,
    })?;
    let world = Scene3dInput {
        camera: Some(Box::new(Camera3dInput {
            position: Some(vec![Keyframe3 {
                time: 0.0,
                value: vec![0.0, 0.0, 5.0],
            }]),
            ..Default::default()
        })),
        options: Some(Box::new(BakeOptionsInput {
            end_time: Some(Some(0.0)),
            ..Default::default()
        })),
        ..world
    };
    let baked_world = osb_sdk::osb_client::Scene3d::generate(Scene3dGenerateOptions { input: world })?;

    let summary = json!({
        "generatedScene": generated_scene.layers.len(),
        "worldSprites": baked_world.sprites.len(),
        "worldPaths": baked_world
            .sprites
            .iter()
            .map(|sprite| sprite.sprite_path.clone())
            .collect::<Vec<_>>(),
    });
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
