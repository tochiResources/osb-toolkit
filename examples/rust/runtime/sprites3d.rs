// 3D sprites and scene leaves created from a scene layer, then baked.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example sprites3d

use osb_sdk::models::{BakeOptions, Node3d, Node3dKind, OsbLayer, OsbOrigin, Scene3d};

use osb_sdk::osb_client::{
    Client, Generator, Layer3dLineCreateOptions, Layer3dMeshCreateOptions,
    Layer3dSpriteCreateOptions, Layer3dTriangleCreateOptions, Node3dCreateOptions,
    Scene3d as Scene3dClient, SceneGenerateOptions,
};

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let _client = Client::new();
    let mut generator = Generator::new((640.0, 480.0));
    let scene = Scene3dClient::default();

    let node = scene.create_node(Node3dCreateOptions {
        layer: Some(OsbLayer::Foreground),
        name: Some("root3d".to_string()),
    })?;
    // Leaves come from a layer of the scene.
    let layer = scene.get_layer3d("main")?;

    // Every 3D object is created on a 3D layer and projected through the camera when baked.
    let sprite = layer.create_sprite(Layer3dSpriteCreateOptions {
        origin: Some(4),
        ..Layer3dSpriteCreateOptions::new("sb/dot.png".to_string())
    })?;

    let line = layer.create_line(Layer3dLineCreateOptions {
        bitmap_size: Some(vec![100.0, 100.0]),
        origin: Some(4),
        ..Layer3dLineCreateOptions::new("sb/line.png".to_string())
    })?;

    // Triangles, lines and meshes are drawn with stretched sprites.
    let triangle = layer.create_triangle(Layer3dTriangleCreateOptions {
        bitmap_size: Some(vec![100.0, 100.0]),
        origin: Some(4),
        ..Layer3dTriangleCreateOptions::new("sb/tri.png".to_string())
    })?;

    // Meshes take their faces from an OBJ, STL or glTF model.
    let mesh = layer.create_mesh(Layer3dMeshCreateOptions {
        name: Some("mesh".to_string()),
    })?;

    let mut model_nodes = vec![
        node.value().clone(),
        sprite.value().clone(),
        line.value().clone(),
        triangle.value().clone(),
        mesh.value().clone(),
    ];

    let scene_model = Scene3d {
        nodes: std::mem::take(&mut model_nodes),
        options: Some(Box::new(BakeOptions {
            end_time: Some(Some(0.0)),
            ..Default::default()
        })),
        ..Default::default()
    };

    let range = Scene3dClient::new(scene_model.clone()).time_range()?;

    let baked = generator.generate_scene(SceneGenerateOptions::new(osb_sdk::models::Scene {
        scene2d: None,
        scene3d: Some(Some(Box::new(scene_model))),
    }))?;

    let paths: Vec<String> = baked
        .layers
        .iter()
        .flat_map(|layer| layer.sprites.iter())
        .map(|sprite| sprite.texture_path.clone())
        .collect();

    let command_count: usize = baked
        .layers
        .iter()
        .flat_map(|layer| layer.sprites.iter())
        .map(|sprite| sprite.commands.len())
        .sum();

    let sprite_node = Node3d {
        kind: Some(Some(Node3dKind::Sprite)),
        sprite: Some("sb/2d.png".to_string()),
        origin: Some(Some(4)),
        ..Default::default()
    };

    let summary = json!({
        "nodes": model_nodes.len(),
        "range": range,
        "sprites": baked.layers.iter().map(|layer| layer.sprites.len()).sum::<usize>(),
        "paths": paths,
        "commands": command_count,
        "spriteNode": sprite_node.sprite,
        "origin": format!("{}", OsbOrigin::Centre),
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
