// 2D sprites and scene leaves: sprite, triangle, line, mesh and group node.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example sprites2d

use osb_sdk::models::{
    Line2d, Mesh2d, Node2d, OsbLayer, OsbOrigin, Scene2d as Scene2dModel, Triangle2d,
};
use osb_sdk::osb_client::{
    Client, Generator, Line2dCreateOptions, Mesh2dCreateOptions, Node2dCreateOptions,
    Scene2d, SceneGenerateOptions, Sprite2dCreateOptions, Triangle2dCreateOptions,
};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let _client = Client::new();
    let scene = Scene2d::default();

    let sprite = scene.create_sprite(Sprite2dCreateOptions {
        texture_path: "sb/dot.png".to_string(),
        additive: None,
        frame_delay: None,
        frames: None,
        loop_type: None,
        name: None,
        origin: Some(OsbOrigin::Centre),
    })?;
    let line = scene.create_line(Line2dCreateOptions {
        texture_path: "sb/line.png".to_string(),
        bitmap_size: Some(vec![100.0, 100.0]),
        origin: Some(OsbOrigin::CentreLeft),
        name: None,
    })?;
    let triangle = scene.create_triangle(Triangle2dCreateOptions {
        texture_path: "sb/tri.png".to_string(),
        bitmap_size: Some(vec![100.0, 100.0]),
        origin: Some(OsbOrigin::TopLeft),
        name: None,
    })?;
    let mesh = scene.create_mesh(Mesh2dCreateOptions {
        bitmap_size: Some(vec![100.0, 100.0]),
        name: Some("mesh".to_string()),
        origin: Some(OsbOrigin::TopLeft),
        texture_path: Some("sb/mesh.png".to_string()),
    })?;
    let root = scene.create_node(Node2dCreateOptions {
        layer: Some(OsbLayer::Foreground),
        name: Some("root".to_string()),
    })?;

    let model = Scene2dModel {
        root: Some(Box::new(Node2d {
            children: Some(vec![
                Node2d {
                    sprite: sprite.value().sprite.clone(),
                    ..Default::default()
                },
                Node2d {
                    line: Some(Some(Box::new(Line2d {
                        texture_path: "sb/line.png".to_string(),
                        origin: OsbOrigin::CentreLeft,
                        bitmap_size: Some(Some(vec![100.0, 100.0])),
                        ..Default::default()
                    }))),
                    ..Default::default()
                },
                Node2d {
                    triangle: Some(Some(Box::new(Triangle2d {
                        texture_path: "sb/tri.png".to_string(),
                        origin: OsbOrigin::TopLeft,
                        bitmap_size: Some(Some(vec![100.0, 100.0])),
                        ..Default::default()
                    }))),
                    ..Default::default()
                },
                Node2d {
                    mesh: Some(Some(Box::new(Mesh2d {
                        texture_path: Some("sb/mesh.png".to_string()),
                        origin: OsbOrigin::TopLeft,
                        bitmap_size: Some(Some(vec![100.0, 100.0])),
                        ..Default::default()
                    }))),
                    ..Default::default()
                },
            ]),
            ..Default::default()
        })),
        ..Default::default()
    };
    let range = Scene2d::new(model.clone()).time_range()?;
    let mut generator = Generator::new((640.0, 480.0));
    let storyboard = generator.generate_scene(SceneGenerateOptions::new(osb_sdk::models::Scene {
        scene2d: Some(Some(Box::new(model))),
        scene3d: None,
    }))?;
    let sprite_count: usize = storyboard
        .layers
        .iter()
        .map(|layer| layer.sprites.len())
        .sum();

    let summary = json!({
        "created": {
            "line": line.value().line.is_some(),
            "mesh": mesh.value().mesh.is_some(),
            "triangle": triangle.value().triangle.is_some(),
        },
        "lineNode": line.value().name.as_ref().and_then(|name| name.clone()),
        "meshNode": mesh.value().name.as_ref().and_then(|name| name.clone()),
        "triangleNode": triangle.value().name.as_ref().and_then(|name| name.clone()),
        "timeRange": range,
        "layers": storyboard.layers.len(),
        "sprites": sprite_count,
        "rootName": root.value().name.as_ref().and_then(|name| name.clone()),
    });
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
