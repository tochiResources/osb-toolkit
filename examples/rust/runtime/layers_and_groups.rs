// Layer listings, depth/index controls, flush/discard and nested groups.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example layers_and_groups

#[path = "../shared/helpers.rs"]
mod helpers;

use helpers::v2;
use osb_sdk::models::{
    Easing, OsbLayer, OsbLoopType, OsbOrigin, SampleHandle, SamplesResult, SpritesResult,
};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let summary = osb_sdk::create_storyboard(|runtime| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
        let foreground_id = runtime.layer_handle("Foreground")?.layer;
        let sprite_info;
        let animation_info;

        {
            let mut foreground = runtime.layer("Foreground")?;
            let sprite =
                foreground.create_sprite_at("sb/dot.png", OsbOrigin::Centre, v2(320.0, 240.0))?;
            sprite_info = foreground.runtime().sprite_info(&sprite)?;
            let animation = foreground.create_animation(
                "sb/frame.png",
                4,
                50.0,
                OsbLoopType::LoopForever,
                OsbOrigin::Centre,
                v2(100.0, 100.0),
            )?;
            foreground
                .runtime()
                .fade(&animation, 0.0, 1000.0, 0.0, 1.0, Easing::None)?;
            animation_info = foreground.runtime().sprite_info(&animation)?;
        }

        let _: SampleHandle = runtime.exec(json!({
            "op": "Layer.createSample",
            "layer": "Foreground",
            "path": "audio/hit.wav",
            "time": 500.0,
            "volume": 80.0,
        }))?;

        let sprites: SpritesResult = runtime.exec(json!({
            "op": "Layer.sprites",
            "layer": foreground_id,
        }))?;
        let samples: SamplesResult = runtime.exec(json!({
            "op": "Layer.samples",
            "layer": foreground_id,
        }))?;

        let indexes_before;
        let flushed;
        let discarded_sprite;
        let group_indexes;
        let group_child_info;
        let discarded_layer_count;

        {
            let mut foreground = runtime.layer("Foreground")?;
            indexes_before = foreground.indexes()?;
            foreground.move_to_top()?;
            foreground.move_to_bottom()?;
            foreground.set_reverse_depth(true)?;
            foreground.change_position(OsbLayer::Foreground)?;
            flushed = foreground.flush()?.removed;
            let discard_target = foreground.create_sprite("sb/extra.png", OsbOrigin::Centre)?;
            let discard_target_info = foreground.runtime().sprite_info(&discard_target)?;
            let _ = discard_target_info.texture_path;
            discarded_sprite = foreground.discard_sprite(&discard_target)?.value;
            {
                let mut group = foreground.create_group()?;
                group.add_index(2.0)?;
                group.command(
                    "rotate",
                    0.0,
                    1000.0,
                    Easing::None,
                    json!(0.0),
                    json!(0.35),
                )?;
                group_indexes = group.indexes()?;
                let group_child = group.create_sprite("sb/group.png", OsbOrigin::Centre)?;
                group_child_info = group.runtime().sprite_info(&group_child)?;
                discarded_layer_count = group.discard()?.layer_count;
            }
        }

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
    })?;
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
