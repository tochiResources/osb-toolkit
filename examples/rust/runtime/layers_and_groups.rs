// Layer listings, depth/index controls, flush/discard and nested groups.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example layers_and_groups

#[path = "../helpers.rs"]
mod helpers;

use osb_sdk::models::{OsbEasing, OsbLayer, OsbLoopType, OsbOrigin, Vector2};
use osb_sdk::osb_client::{CreateAnimationOptions, CreateSampleOptions, CreateSpriteOptions};

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let summary = osb_sdk::osb_client::create_storyboard(
        |sb| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            let mut foreground = sb.get_layer("Foreground")?;

            // Layers hold sprites, animations and samples.
            let sprite_info = foreground
                .create_sprite(CreateSpriteOptions {
                    position: Some(Vector2::new(320.0, 240.0)),
                    ..CreateSpriteOptions::new("sb/dot.png".into(), OsbOrigin::Centre)
                })?
                .info()?;

            let animation_info = {
                let mut animation = foreground.create_animation(CreateAnimationOptions::new(
                    "sb/frame.png".into(),
                    4,
                    50.0,
                    OsbLoopType::LoopForever,
                    OsbOrigin::Centre,
                    Vector2::new(100.0, 100.0),
                ))?;

                animation.fade(OsbEasing::None, 0.0, 1000.0, 0.0, 1.0)?;
                animation.info()?
            };

            foreground.create_sample(CreateSampleOptions {
                volume: Some(80.0),
                ..CreateSampleOptions::new("audio/hit.wav".into(), 500.0)
            })?;

            // List what the layer holds, then change its draw order among the other layers.
            let sprites = foreground.sprites()?;
            let samples = foreground.samples()?;
            let indexes_before = foreground.indexes()?;
            foreground.move_to_top()?;
            foreground.move_to_bottom()?;
            foreground.reverse_depth(true)?;
            foreground.change_position(OsbLayer::Foreground)?;

            // A group collects sprites inside the layer and is moved, flushed or discarded as one.
            let (group_indexes, group_child_info, discarded_layer_count) = {
                let mut group = foreground.create_group()?;
                group.add_index(2.0)?;
                group.rotate(OsbEasing::None, 0.0, 1000.0, 0.0, 0.35)?;
                let group_indexes = group.indexes()?;

                let group_child_info = group
                    .create_sprite(CreateSpriteOptions::new(
                        "sb/group.png".into(),
                        OsbOrigin::Centre,
                    ))?
                    .info()?;

                (group_indexes, group_child_info, group.discard()?)
            };

            // `flush` writes pending objects to the storyboard; `discard_sprite` and `discard`
            // remove them instead.
            let flushed = foreground.flush()?;

            let discard_target = foreground
                .create_sprite(CreateSpriteOptions::new(
                    "sb/extra.png".into(),
                    OsbOrigin::Centre,
                ))?
                .sprite();

            let discarded_sprite = foreground.discard_sprite(discard_target)?;

            let summary = json!({
                "spriteName": sprite_info.name,
                "spriteTexture": sprite_info.texture_path,
                "animation": animation_info.texture_path,
                "sprites": sprites.sprites.len(),
                "samples": samples.samples.len(),
                "indexesBefore": indexes_before,
                "groupIndexes": group_indexes,
                "flushed": flushed,
                "discardedSprite": discarded_sprite,
                "groupChild": group_child_info.texture_path,
                "discardedLayerCount": discarded_layer_count,
            });

            Ok(summary)
        },
    )?;

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
