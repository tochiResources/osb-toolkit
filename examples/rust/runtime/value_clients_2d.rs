// 2D scene value clients: sprite, triangle, line, mesh and group node.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example value_clients_2d

use osb_sdk::models::{Node2d, OsbLayer, OsbOrigin, Sprite2d};
use osb_sdk::osb_client::{
    Client, Line2dCreateOptions, Mesh2dCreateOptions, Scene2dAddChildOptions,
    Scene2dCreateNodeOptions, Scene2dGenerateOptions, Scene2dTimeRangeOptions,
    Triangle2dCreateOptions,
};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let _client = Client::new();

    let sprite = Node2d {
        sprite: Some(Some(Box::new(Sprite2d {
            texture_path: "sb/dot.png".to_string(),
            origin: OsbOrigin::Centre,
            ..Default::default()
        }))),
        ..Default::default()
    };
    let line = osb_sdk::osb_client::Line2d::create(Line2dCreateOptions {
        texture_path: "sb/line.png".to_string(),
        bitmap_size: Some(vec![100.0, 100.0]),
        origin: Some(OsbOrigin::CentreLeft),
        name: None,
    })?;
    let triangle = osb_sdk::osb_client::Triangle2d::create(Triangle2dCreateOptions {
        texture_path: "sb/tri.png".to_string(),
        bitmap_size: Some(vec![100.0, 100.0]),
        origin: Some(OsbOrigin::TopLeft),
        name: None,
    })?;
    let mesh = osb_sdk::osb_client::Mesh2d::create(Mesh2dCreateOptions {
        bitmap_size: Some(vec![100.0, 100.0]),
        name: Some("mesh".to_string()),
        origin: Some(OsbOrigin::TopLeft),
        texture_path: Some("sb/mesh.png".to_string()),
    })?;

    let created_line = line.line.is_some();
    let created_mesh = mesh.mesh.is_some();
    let created_triangle = triangle.triangle.is_some();
    let line_name = line.name.clone();
    let mesh_name = mesh.name.clone();
    let triangle_name = triangle.name.clone();

    let root = osb_sdk::osb_client::Scene2d::create_node(Scene2dCreateNodeOptions {
        layer: Some(OsbLayer::Foreground),
        name: Some("root".to_string()),
    })?;
    let mut scene = osb_sdk::osb_client::Scene2d::add_child(Scene2dAddChildOptions {
        child: sprite.into(),
        scene: osb_sdk::models::Scene2d {
            root: Some(Box::new(root)),
            ..Default::default()
        },
    })?;
    scene = osb_sdk::osb_client::Scene2d::add_child(Scene2dAddChildOptions {
        child: line.into(), scene })?;
    scene = osb_sdk::osb_client::Scene2d::add_child(Scene2dAddChildOptions {
        child: triangle.into(),
        scene,
    })?;
    scene = osb_sdk::osb_client::Scene2d::add_child(Scene2dAddChildOptions {
        child: mesh.into(), scene })?;

    let range = osb_sdk::osb_client::Scene2d::time_range(Scene2dTimeRangeOptions {
        scene: scene.clone(),
    })?;
    let storyboard = osb_sdk::osb_client::Scene2d::generate(Scene2dGenerateOptions { input: scene })?;
    let sprite_count: usize = storyboard
        .layers
        .iter()
        .map(|layer| layer.sprites.len())
        .sum();

    let summary = json!({
        "created": {
            "line": created_line,
            "mesh": created_mesh,
            "triangle": created_triangle,
        },
        "lineNode": line_name,
        "meshNode": mesh_name,
        "triangleNode": triangle_name,
        "timeRange": range,
        "layers": storyboard.layers.len(),
        "sprites": sprite_count,
    });
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
