// Typed animation and sample handles: creation, metadata, frame queries and OSB
// line export.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example animations_and_samples

#[path = "../shared/helpers.rs"]
mod helpers;

use helpers::v2;
use osb_sdk::models::{
    FrameIndexResult, OkResult, OsbLoopType, OsbOrigin, SampleHandle, SampleInfo, SamplesResult,
    ScalarResult, SpriteInfo, StringResult,
};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let summary = osb_sdk::create_storyboard(|runtime| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
        let layer_id;
        let animation_id;
        {
            let mut layer = runtime.layer("Foreground")?;
            layer_id = layer.handle().layer;
            let animation = layer.create_animation(
                "sb/frame.png",
                4,
                50.0,
                OsbLoopType::LoopForever,
                OsbOrigin::Centre,
                v2(100.0, 100.0),
            )?;
            animation_id = animation.sprite;
        }

        let animation_info: SpriteInfo = runtime.exec(json!({
            "op": "Animation.info",
            "layer": layer_id,
            "sprite": animation_id,
        }))?;
        let animation_end: ScalarResult = runtime.exec(json!({
            "op": "Animation.endTime",
            "layer": layer_id,
            "sprite": animation_id,
        }))?;
        let animation_frame: FrameIndexResult = runtime.exec(json!({
            "op": "Animation.frameAt",
            "layer": layer_id,
            "sprite": animation_id,
            "time": 100.0,
        }))?;
        let loop_duration: ScalarResult = runtime.exec(json!({
            "op": "Animation.loopDuration",
            "layer": layer_id,
            "sprite": animation_id,
        }))?;
        let texture_path: StringResult = runtime.exec(json!({
            "op": "Animation.texturePathAt",
            "layer": layer_id,
            "sprite": animation_id,
            "time": 100.0,
        }))?;

        let _sample: SampleHandle = runtime.exec(json!({
            "op": "Layer.createSample",
            "layer": "Foreground",
            "path": "audio/hit.wav",
            "time": 500.0,
            "volume": 80.0,
        }))?;
        let samples: SamplesResult = runtime.exec(json!({
            "op": "Layer.samples",
            "layer": layer_id,
        }))?;
        let first_sample = samples.samples.first().ok_or("layer has no samples")?;
        let sample_info: SampleInfo = runtime.exec(json!({
            "op": "Sample.info",
            "layer": first_sample.layer,
            "sample": first_sample.sample,
        }))?;
        let _: OkResult = runtime.exec(json!({
            "op": "Sample.setExclude",
            "layer": first_sample.layer,
            "sample": first_sample.sample,
            "exclude": false,
        }))?;
        let sample_line: StringResult = runtime.exec(json!({
            "op": "Sample.writeOsb",
            "layer": first_sample.layer,
            "sample": first_sample.sample,
            "exportSettings": { "numberPrecision": 2 },
        }))?;
        let _second_sample: SampleHandle = runtime.exec(json!({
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
    })?;
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
