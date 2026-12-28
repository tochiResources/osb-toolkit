// 2D scene value library: typed scene graph, transforms, resolution and baking.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example scene2d

use osb_sdk::helpers::scene2d::{
    self, Scene2d, Scene2dNode, Scene2dOptions, Scene2dSprite, Scene2dTransform,
};

use osb_sdk::helpers::{Channel, ChannelKey};
use osb_sdk::models::{Color4, OsbOrigin};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let scene = Scene2d {
        root: Scene2dNode {
            name: "root".to_string(),
            children: vec![Scene2dNode {
                name: "leaf".to_string(),
                sprite: Some(Scene2dSprite {
                    texture_path: "sb/dot.png".to_string(),
                    origin: OsbOrigin::Centre,
                    additive: false,
                    transform: Some(Scene2dTransform {
                        position: Some(Channel::new(vec![
                            ChannelKey {
                                time: 0.0,
                                value: vec![0.0, 0.0],
                                easing: None,
                            },
                            ChannelKey {
                                time: 1000.0,
                                value: vec![100.0, 50.0],
                                easing: None,
                            },
                        ])),

                        opacity: Some(Channel::new(vec![
                            ChannelKey {
                                time: 0.0,
                                value: vec![0.0],
                                easing: None,
                            },
                            ChannelKey {
                                time: 1000.0,
                                value: vec![1.0],
                                easing: None,
                            },
                        ])),
                        ..Default::default()
                    }),

                    commands: Vec::new(),
                }),
                ..Default::default()
            }],
            ..Default::default()
        },
    };

    let options = Scene2dOptions {
        start_time: 0.0,
        end_time: 1000.0,
        ..Default::default()
    };

    let moved = scene2d::translate(&scene, [15.0, 25.0])?;
    let scaled = scene2d::scale(&moved, 2.0)?;
    let rotated = scene2d::rotate(&scaled, 0.5)?;

    let tinted = scene2d::set_color(
        &rotated,
        Color4 {
            r: 1.0,
            g: 0.5,
            b: 0.25,
            a: 1.0,
        },
    )?;

    let faded = scene2d::set_opacity(&tinted, 0.75)?;
    let shifted = scene2d::shift(&faded, 100.0)?;
    let retimed = scene2d::scale_time(&shifted, 2.0, 0.0)?;
    let reversed = scene2d::reverse(&retimed, 0.0, 2000.0)?;
    let eased = scene2d::ease(&reversed, "OutQuad", 4)?;
    let flattened = scene2d::flatten(&eased, None, "mean")?;
    let resolved = scene2d::resolve(&moved, &options)?;
    let range = scene2d::time_range(&moved)?;
    let baked = scene2d::bake(&moved, &options)?;

    let summary = json!({
        "resolved": resolved.len(),
        "texture": resolved.first().map(|sprite| sprite.texture_path.clone()),
        "commands": resolved.first().map(|sprite| sprite.commands.len()),
        "timeRange": range,
        "bakedLayers": baked.layers.len(),
        "transformedResolved": scene2d::resolve(&flattened, &options)?.len(),
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
