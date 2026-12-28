// A small storyboard authored through the runtime client and its live
// generator, then exported to `.osb`, diagnosed and parsed back. No texture or
// audio files are needed to author the model.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example simple_storyboard

#[path = "../helpers.rs"]
mod helpers;

use helpers::{create_temp_root, OSU};
use osb_sdk::io;

use osb_sdk::models::{
    CommandRequestKind, CommandValue, CubicBezierEasing, OptimizeOptions, OsbEasing, OsbLoopType,
    OsbOrigin, Vector2,
};

use osb_sdk::osb_client::{
    CommandOptions, CreateAnimationOptions, CreateSampleOptions, CreateSpriteOptions,
    DiagnoseStoryboardOptions, Diagnostics, GroupAddIndexOptions, GroupCommandOptions,
    GroupReverseDepthOptions, Optimize, OptimizeStoryboardOptions, Parsing, StartLoopGroupOptions,
    StartTriggerGroupOptions, TextRequestOptions,
};

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let summary = osb_sdk::osb_client::create_storyboard(
        |generator| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            // ## Layers and sprites
            //
            // Sprites are created on 2D layers; commands follow the runtime sprite API.
            {
                // The background sprite fades in and slowly zooms and drifts.
                let mut background = generator.get_layer("Background")?;

                let mut backdrop = background.create_sprite(CreateSpriteOptions {
                    path: "sb/bg.png".to_string(),
                    origin: OsbOrigin::Centre,
                    position: None,
                    layer: None,
                })?;

                backdrop.command(CommandOptions {
                    kind: CommandRequestKind::Move,
                    start_time: 0.0,
                    end_time: 0.0,
                    easing: Some(OsbEasing::None.into()),
                    start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
                    end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
                    parameter: None,
                })?;

                backdrop.command(CommandOptions {
                    kind: CommandRequestKind::Fade,
                    start_time: 0.0,
                    end_time: 800.0,
                    easing: Some(OsbEasing::OutQuad.into()),
                    start: Some(CommandValue::scalar(0.0)),
                    end: Some(CommandValue::scalar(1.0)),
                    parameter: None,
                })?;

                backdrop.command(CommandOptions {
                    kind: CommandRequestKind::Scale,
                    start_time: 0.0,
                    end_time: 4000.0,
                    easing: Some(OsbEasing::OutSine.into()),
                    start: Some(CommandValue::scalar(1.05)),
                    end: Some(CommandValue::scalar(1.0)),
                    parameter: None,
                })?;

                backdrop.command(CommandOptions {
                    kind: CommandRequestKind::Move,
                    start_time: 0.0,
                    end_time: 4000.0,
                    easing: Some(OsbEasing::OutQuad.into()),
                    start: Some(CommandValue::vector2(Vector2::new(320.0, 245.0))),
                    end: Some(CommandValue::vector2(Vector2::new(320.0, 235.0))),
                    parameter: None,
                })?;
            }

            {
                // The title pops in on the foreground layer.
                let mut foreground = generator.get_layer("Foreground")?;

                {
                    let mut title = foreground.create_sprite(CreateSpriteOptions {
                        path: "sb/title.png".to_string(),
                        origin: OsbOrigin::Centre,
                        position: None,
                        layer: None,
                    })?;

                    title.command(CommandOptions {
                        kind: CommandRequestKind::Move,
                        start_time: 0.0,
                        end_time: 0.0,
                        easing: Some(OsbEasing::None.into()),
                        start: Some(CommandValue::vector2(Vector2::new(320.0, 220.0))),
                        end: Some(CommandValue::vector2(Vector2::new(320.0, 220.0))),
                        parameter: None,
                    })?;

                    title.command(CommandOptions {
                        kind: CommandRequestKind::Fade,
                        start_time: 500.0,
                        end_time: 1200.0,
                        easing: Some(OsbEasing::OutBack.into()),
                        start: Some(CommandValue::scalar(0.0)),
                        end: Some(CommandValue::scalar(1.0)),
                        parameter: None,
                    })?;

                    title.command(CommandOptions {
                        kind: CommandRequestKind::ScaleVec,
                        start_time: 0.0,
                        end_time: 0.0,
                        easing: Some(OsbEasing::None.into()),
                        start: Some(CommandValue::vector2(Vector2::new(0.8, 0.8))),
                        end: Some(CommandValue::vector2(Vector2::new(0.8, 0.8))),
                        parameter: None,
                    })?;

                    title.command(CommandOptions {
                        kind: CommandRequestKind::Anchor,
                        start_time: 500.0,
                        end_time: 1200.0,
                        easing: Some(OsbEasing::OutQuad.into()),
                        start: Some(CommandValue::vector2(Vector2::new(0.0, 0.0))),
                        end: Some(CommandValue::vector2(Vector2::new(12.0, 6.0))),
                        parameter: None,
                    })?;

                    // ## Loops and triggers
                    //
                    // A looping pulse, then a trigger-group flash.
                    title.start_loop_group(StartLoopGroupOptions::new(1500.0, 3.0))?;

                    title.command(CommandOptions {
                        kind: CommandRequestKind::Fade,
                        start_time: 0.0,
                        end_time: 250.0,
                        easing: Some(OsbEasing::OutQuad.into()),
                        start: Some(CommandValue::scalar(1.0)),
                        end: Some(CommandValue::scalar(0.35)),
                        parameter: None,
                    })?;

                    title.command(CommandOptions {
                        kind: CommandRequestKind::Fade,
                        start_time: 250.0,
                        end_time: 500.0,
                        easing: Some(OsbEasing::InQuad.into()),
                        start: Some(CommandValue::scalar(0.35)),
                        end: Some(CommandValue::scalar(1.0)),
                        parameter: None,
                    })?;

                    title.end_group()?;

                    title.start_trigger_group(StartTriggerGroupOptions::new(
                        "Passing".to_string(),
                        2500.0,
                        3200.0,
                        1,
                    ))?;

                    title.command(CommandOptions {
                        kind: CommandRequestKind::Fade,
                        start_time: 0.0,
                        end_time: 150.0,
                        easing: Some(OsbEasing::None.into()),
                        start: Some(CommandValue::scalar(1.0)),
                        end: Some(CommandValue::scalar(0.0)),
                        parameter: None,
                    })?;

                    title.end_group()?;
                }

                // ## Animations and samples
                //
                // A typed animation handle plus a typed sound sample.
                {
                    let mut particle = foreground.create_animation(CreateAnimationOptions::new(
                        "sb/particle.png".to_string(),
                        4,
                        50.0,
                        OsbLoopType::LoopForever,
                        OsbOrigin::Centre,
                        Vector2::new(0.0, 0.0),
                    ))?;

                    particle.command(CommandOptions {
                        kind: CommandRequestKind::Move,
                        start_time: 0.0,
                        end_time: 0.0,
                        easing: Some(OsbEasing::None.into()),
                        start: Some(CommandValue::vector2(Vector2::new(160.0, 320.0))),
                        end: Some(CommandValue::vector2(Vector2::new(160.0, 320.0))),
                        parameter: None,
                    })?;

                    particle.command(CommandOptions {
                        kind: CommandRequestKind::Move,
                        start_time: 0.0,
                        end_time: 3000.0,
                        easing: Some(OsbEasing::OutExpo.into()),
                        start: Some(CommandValue::vector2(Vector2::new(160.0, 320.0))),
                        end: Some(CommandValue::vector2(Vector2::new(500.0, 120.0))),
                        parameter: None,
                    })?;

                    particle.command(CommandOptions {
                        kind: CommandRequestKind::Scale,
                        start_time: 0.0,
                        end_time: 3000.0,
                        easing: Some(OsbEasing::InQuad.into()),
                        start: Some(CommandValue::scalar(1.0)),
                        end: Some(CommandValue::scalar(0.0)),
                        parameter: None,
                    })?;

                    particle.command(CommandOptions {
                        kind: CommandRequestKind::Additive,
                        start_time: 0.0,
                        end_time: 3000.0,
                        easing: Some(OsbEasing::None.into()),
                        start: Some(CommandValue::scalar(1.0)),
                        end: Some(CommandValue::scalar(1.0)),
                        parameter: None,
                    })?;
                }

                foreground.create_sample(CreateSampleOptions {
                    path: "audio/hit.wav".to_string(),
                    time: 2500.0,
                    volume: Some(80.0),
                    layer: None,
                })?;
            }

            // ## Groups
            //
            // A nested group with a transform, reversed depth and custom indices.
            {
                let mut group = generator.get_layer("Group")?;
                let mut child = group.create_group()?;
                child.reverse_depth(GroupReverseDepthOptions::new(true))?;
                child.add_index(GroupAddIndexOptions::new(3.0))?;
                child.add_index(GroupAddIndexOptions::new(-1.0))?;

                child.command(GroupCommandOptions {
                    kind: CommandRequestKind::Rotate,
                    start_time: 0.0,
                    end_time: 1500.0,
                    easing: Some(OsbEasing::InOutSine.into()),
                    start: Some(CommandValue::scalar(0.0)),
                    end: Some(CommandValue::scalar(0.35)),
                    parameter: None,
                })?;

                child.command(GroupCommandOptions {
                    kind: CommandRequestKind::Fade,
                    start_time: 0.0,
                    end_time: 1500.0,
                    easing: Some(OsbEasing::OutQuad.into()),
                    start: Some(CommandValue::scalar(1.0)),
                    end: Some(CommandValue::scalar(0.8)),
                    parameter: None,
                })?;

                let mut accent = child.create_sprite(CreateSpriteOptions {
                    path: "sb/accent.png".to_string(),
                    origin: OsbOrigin::Centre,
                    position: None,
                    layer: None,
                })?;

                accent.command(CommandOptions {
                    kind: CommandRequestKind::Move,
                    start_time: 0.0,
                    end_time: 1500.0,
                    easing: Some(CubicBezierEasing::new(0.42, 0.0, 0.58, 1.0).into()),
                    start: Some(CommandValue::vector2(Vector2::new(320.0, 360.0))),
                    end: Some(CommandValue::vector2(Vector2::new(320.0, 300.0))),
                    parameter: None,
                })?;
            }

            // ## Export and inspect
            //
            // Inspect the live model and helper-created handles.
            let storyboard = generator.storyboard()?;
            let sprite_count = generator.sprite_count()?;

            let report = Diagnostics::diagnose_storyboard(DiagnoseStoryboardOptions {
                storyboard: storyboard.clone(),
            })?;

            // Lossless `.osb` export from the live model.
            let exported = Optimize::optimize_storyboard(OptimizeStoryboardOptions {
                storyboard: storyboard.clone(),
                options: OptimizeOptions::default(),
                export_settings: None,
            })?;

            let parsed = Parsing::parse_osb(TextRequestOptions {
                text: exported.osb.clone(),
            })?;

            // Parse `.osu` text, and load it into the live generator context.
            let beatmap = Parsing::parse_osu(TextRequestOptions {
                text: OSU.to_string(),
            })?;

            let loaded = generator.load_beatmap(TextRequestOptions {
                text: OSU.to_string(),
            })?;

            let beatmap_count = generator.beatmap_count()? as i32;

            // Write the generated `.osb` with the shared toolkit IO surface.
            let root = create_temp_root("simple-storyboard")?;
            let output_path = root.join("simple-storyboard.osb");
            io::write_string(&output_path, &exported.osb)?;
            let bytes = io::file_size(&output_path)?;
            io::remove_dir_all(&root)?;

            Ok(serde_json::json!({
                "sprites": sprite_count,
                "parsedSprites": parsed.sprite_count,
                "parsedBeatmap": beatmap.audio_filename,
                "loadedHitObjects": loaded.hit_objects,
                "beatmapCount": beatmap_count,
                "diagnostics": {
                    "errors": report.error_count,
                    "warnings": report.warning_count,
                },

                "stats": exported.stats,
                "bytes": bytes,
            }))
        },
    )?;

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
