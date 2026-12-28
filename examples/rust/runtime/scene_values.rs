// Generator scene-value factories and scene baking through the
// Scene2d/Scene3d clients.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example scene_values

use osb_sdk::models::{
    BakeOptions, Node2d, Node2dChild, Node3d, Node3dKind, OsbLayer, OsbOrigin, Scene,
    Scene2d as Scene2dModel, Scene3d as Scene3dModel,
};

use osb_sdk::osb_client::{
    Client, Generator, Layer2dSpriteCreateOptions, Node3dCreateOptions, Object2d,
    Object2dAddChildOptions, Scene2d, Scene3d, SceneCreateOptions, SceneGenerateOptions, World3d,
    WorldCreateOptions,
};

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let _client = Client::new();
    let mut generator = Generator::new((640.0, 480.0));

    let scene2d = Scene2d::default();

    let root = scene2d.create_node(osb_sdk::osb_client::Node2dCreateOptions {
        layer: Some(OsbLayer::Foreground),
        name: Some("root".to_string()),
    })?;

    let sprite = scene2d
        // 2D layers create sprites, lines, triangles and meshes that are baked when the storyboard
        // is generated.
        .get_layer2d("main")?
        .create_sprite(Layer2dSpriteCreateOptions {
            origin: Some(OsbOrigin::Centre),
            ..Layer2dSpriteCreateOptions::new("sb/dot.png".to_string())
        })?;

    let root_object = Object2d::new(serde_json::from_value(serde_json::to_value(root.value())?)?);

    let sprite_node = Node2d {
        sprite: sprite.value().sprite.clone(),
        ..Default::default()
    };

    let with_child =
        root_object.add_child(Object2dAddChildOptions::new(Node2dChild::from(sprite_node)))?;

    let root_model: Node2d = serde_json::from_value(serde_json::to_value(with_child.value())?)?;

    // Bake a scene into storyboard sprites.
    let generated_scene = generator.generate_scene(SceneGenerateOptions::new(Scene {
        scene2d: Some(Some(Box::new(Scene2dModel {
            root: Some(Box::new(root_model)),
            ..Default::default()
        }))),

        scene3d: None,
    }))?;

    let scene3d = Scene3d::default();

    let node = scene3d.create_node(Node3dCreateOptions {
        layer: Some(OsbLayer::Foreground),
        name: Some("root3d".to_string()),
    })?;

    let world_sprite = Node3d {
        kind: Some(Some(Node3dKind::Sprite)),
        sprite: Some("sb/dot3d.png".to_string()),
        origin: Some(Some(4)),
        additive: Some(Some(false)),
        ..Default::default()
    };

    let world_scene = Scene3dModel {
        nodes: vec![node.value().clone(), world_sprite],
        options: Some(Box::new(BakeOptions {
            end_time: Some(Some(0.0)),
            ..Default::default()
        })),
        ..Default::default()
    };

    let baked_world = generator.generate_scene(SceneGenerateOptions::new(Scene {
        scene2d: None,
        scene3d: Some(Some(Box::new(world_scene))),
    }))?;

    let world = World3d::default().create(WorldCreateOptions::default())?;
    let _ = generator.create_scene2d(SceneCreateOptions::default())?;

    let summary = json!({
        "generatedScene": generated_scene.layers.len(),
        "worldSprites": baked_world.layers.iter().map(|layer| layer.sprites.len()).sum::<usize>(),
        "worldPaths": baked_world
            .layers
            .iter()
            .flat_map(|layer| layer.sprites.iter())
            .map(|sprite| sprite.texture_path.clone())
            .collect::<Vec<_>>(),

        "worldName": world.value().name.as_ref().and_then(|name| name.clone()),
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
