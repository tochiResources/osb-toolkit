// Typed animation and sample handles: creation, metadata, frame queries and OSB
// line export.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example animations_and_samples

#[path = "../helpers.rs"]
mod helpers;

use osb_sdk::models::{ExportSettings, OsbLoopType, OsbOrigin, Vector2};
use osb_sdk::osb_client::{CreateAnimationOptions, CreateSampleOptions, SampleWriteOsbOptions};

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let summary = osb_sdk::osb_client::create_storyboard(
        |sb| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            let mut foreground = sb.get_layer("Foreground")?;

            // An animation is a sprite that cycles through numbered frame files (`frame0.png`,
            // `frame1.png`, ...).
            let mut animation = foreground.create_animation(CreateAnimationOptions::new(
                "sb/frame.png".into(),
                4,
                50.0,
                OsbLoopType::LoopForever,
                OsbOrigin::Centre,
                Vector2::new(100.0, 100.0),
            ))?;

            // Query the animation: when it ends, which frame and texture show at a time, and its
            // loop length.
            let animation_end = animation.end_time()?;
            let animation_frame = animation.frame_at(100.0)?;
            let animation_info = animation.info()?;
            let loop_duration = animation.loop_duration()?;
            let texture_path = animation.texture_path_at(100.0)?;

            // A sample plays an audio file at a time and volume.
            let mut sample = foreground.create_sample(CreateSampleOptions {
                volume: Some(80.0),
                ..CreateSampleOptions::new("audio/hit.wav".into(), 500.0)
            })?;

            let sample_info = sample.info()?;
            sample.set_exclude(false)?;

            let sample_line = sample.write_osb(SampleWriteOsbOptions {
                export_settings: Some(ExportSettings {
                    number_precision: Some(Some(2)),
                    ..ExportSettings::new()
                }),
            })?;

            // `Sample::create` adds another sample, here on the same layer.
            sample.create(CreateSampleOptions {
                volume: Some(70.0),
                layer: Some("Foreground".into()),
                ..CreateSampleOptions::new("audio/hit.wav".into(), 750.0)
            })?;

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
                    "end": animation_end,
                    "frame": animation_frame.frame,
                    "info": animation_info.texture_path,
                    "animation": animation_meta,
                    "loopDuration": loop_duration,
                    "texturePath": texture_path,
                },

                "sample": {
                    "info": sample_info.path,
                    "line": sample_line,
                },
            });

            Ok(summary)
        },
    )?;

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
