// 3D scene value clients: group node, sprite node, camera context and baking.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example value_clients_3d

use osb_sdk::models::{
    BakeOptionsInput, Camera3dInput, Keyframe3, Node3dInput, Node3dKind, OsbLayer, Scene3dInput,
};
use osb_sdk::osb_client::{
    Client, Node3dCreateOptions, Scene3dAddChildOptions, Scene3dGenerateOptions,
    Scene3dTimeRangeOptions,
};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let _client = Client::new();

    let node = osb_sdk::osb_client::Scene3d::create_node(Node3dCreateOptions {
        layer: Some(OsbLayer::Foreground),
        name: Some("root3d".to_string()),
    })?;
    let sprite = Node3dInput {
        kind: Some(Some(Node3dKind::Sprite)),
        sprite: Some("sb/dot.png".to_string()),
        origin: Some(Some(4)),
        additive: Some(Some(false)),
        ..Default::default()
    };

    let scene = osb_sdk::osb_client::Scene3d::add_child(Scene3dAddChildOptions {
        child: node,
        scene: Scene3dInput::default(),
    })?;
    let scene = osb_sdk::osb_client::Scene3d::add_child(Scene3dAddChildOptions {
        child: sprite,
        scene,
    })?;
    let scene = Scene3dInput {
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
        ..scene
    };

    let range = osb_sdk::osb_client::Scene3d::time_range(Scene3dTimeRangeOptions {
        scene: scene.clone(),
    })?;
    let baked = osb_sdk::osb_client::Scene3d::generate(Scene3dGenerateOptions { input: scene })?;
    let paths: Vec<&str> = baked
        .sprites
        .iter()
        .map(|sprite| sprite.sprite_path.as_str())
        .collect();
    let command_count: usize = baked
        .sprites
        .iter()
        .map(|sprite| sprite.commands.len())
        .sum();

    let summary = json!({
        "nodes": 2,
        "range": range,
        "sprites": baked.sprites.len(),
        "paths": paths,
        "commands": command_count,
    });
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
