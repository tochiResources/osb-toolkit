// Typed animation and sample handles: creation, metadata, frame queries and OSB
// line export.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example animations_and_samples

#[path = "../helpers.rs"]
mod helpers;

use osb_sdk::models::{
    FrameIndexResult, OkResult, OsbLoopType, OsbOrigin, SampleHandle, SampleInfo, SamplesResult,
    ScalarResult, SpriteInfo, StringResult, Vector2,
};

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let summary = osb_sdk::create_storyboard(
        |sb| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            let layer_id;
            let animation_id;

            {
                let layer_handle = sb.get_layer("Foreground")?;
                let mut layer = sb.group(layer_handle);
                layer_id = layer.handle().layer;

                // An animation is a sprite that cycles through numbered frame files (`frame0.png`,
                // `frame1.png`, ...).
                let animation = layer.create_animation(
                    "sb/frame.png",
                    4,
                    50.0,
                    OsbLoopType::LoopForever,
                    OsbOrigin::Centre,
                    Vector2::new(100.0, 100.0),
                )?;

                animation_id = animation.sprite;
            }

            let animation_info: SpriteInfo = sb.exec(json!({
                "op": "Animation.info",
                "layer": layer_id,
                "sprite": animation_id,
            }))?;

            // Query the animation: when it ends, which frame and texture show at a time, and its
            // loop length.
            let animation_end: ScalarResult = sb.exec(json!({
                "op": "Animation.endTime",
                "layer": layer_id,
                "sprite": animation_id,
            }))?;

            let animation_frame: FrameIndexResult = sb.exec(json!({
                "op": "Animation.frameAt",
                "layer": layer_id,
                "sprite": animation_id,
                "time": 100.0,
            }))?;

            let loop_duration: ScalarResult = sb.exec(json!({
                "op": "Animation.loopDuration",
                "layer": layer_id,
                "sprite": animation_id,
            }))?;

            let texture_path: StringResult = sb.exec(json!({
                "op": "Animation.texturePathAt",
                "layer": layer_id,
                "sprite": animation_id,
                "time": 100.0,
            }))?;

            // A sample plays an audio file at a time and volume.
            let _sample: SampleHandle = sb.exec(json!({
                "op": "Layer.createSample",
                "layer": "Foreground",
                "path": "audio/hit.wav",
                "time": 500.0,
                "volume": 80.0,
            }))?;

            let samples: SamplesResult = sb.exec(json!({
                "op": "Layer.samples",
                "layer": layer_id,
            }))?;

            let first_sample = samples.samples.first().ok_or("layer has no samples")?;

            let sample_info: SampleInfo = sb.exec(json!({
                "op": "Sample.info",
                "layer": first_sample.layer,
                "sample": first_sample.sample,
            }))?;

            let _: OkResult = sb.exec(json!({
                "op": "Sample.setExclude",
                "layer": first_sample.layer,
                "sample": first_sample.sample,
                "exclude": false,
            }))?;

            let sample_line: StringResult = sb.exec(json!({
                "op": "Sample.writeOsb",
                "layer": first_sample.layer,
                "sample": first_sample.sample,
                "exportSettings": { "numberPrecision": 2 },
            }))?;

            let _second_sample: SampleHandle = sb.exec(json!({
                "op": "Layer.createSample",
                "layer": "Foreground",
                "path": "audio/hit.wav",
                "time": 750.0,
                "volume": 70.0,
            }))?;

            let animation_meta = animation_info
                .animation
                .as_ref()
                .and_then(|animation| animation.as_ref())
                .map(|animation| {
                    json!({
                        "frames": animation.frames,
                        "frameDelay": animation.frame_delay,
                        "loopType": animation.loop_type,
                    })
                });

            let summary = json!({
                "animation": {
                    "end": animation_end.value,
                    "frame": animation_frame.frame,
                    "info": animation_info.texture_path,
                    "animation": animation_meta,
                    "loopDuration": loop_duration.value,
                    "texturePath": texture_path.value,
                },

                "sample": {
                    "info": sample_info.path,
                    "line": sample_line.value,
                },
            });

            Ok(summary)
        },
    )?;

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
