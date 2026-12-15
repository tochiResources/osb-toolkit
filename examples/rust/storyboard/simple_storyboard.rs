// A minimal, runnable storyboard authored through the hand-written Generator
// and Runtime helpers plus the generated osb_client clients. No texture/audio
// files are required to author the model: the storyboard is read back, exported
// to `.osb` text, diagnosed, and round-tripped through the parser.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example simple_storyboard

#[path = "../shared/helpers.rs"]
mod helpers;

use helpers::{create_temp_root, v2, OSU};
use osb_sdk::models::{
    Easing, OptimizeOptionsInput, OsbLoopType, OsbOrigin, SampleHandle, ScalarResult,
};
use osb_sdk::osb_client::{Client as OsbClient, OptimizeStoryboardOptions, TextOptions};
use osb_sdk::{diagnostics, io, run, Error, Generate, Generator};

struct SimpleStoryboard;

impl Generate for SimpleStoryboard {
    fn generate(&mut self, generator: &mut Generator) -> Result<(), Error> {
        let runtime = generator.runtime();

        {
            let mut background = runtime.layer("Background")?;
            let backdrop =
                background.create_sprite_at("sb/bg.png", OsbOrigin::Centre, v2(320.0, 240.0))?;
            let runtime = background.runtime();
            runtime.fade(&backdrop, 0.0, 800.0, 0.0, 1.0, Easing::OutQuad)?;
            runtime.scale(&backdrop, 0.0, 4000.0, 1.05, 1.0, Easing::OutSine)?;
            runtime.move_(
                &backdrop,
                0.0,
                4000.0,
                v2(320.0, 245.0),
                v2(320.0, 235.0),
                Easing::OutQuad,
            )?;
        }

        {
            let mut foreground = runtime.layer("Foreground")?;
            let title =
                foreground.create_sprite_at("sb/title.png", OsbOrigin::Centre, v2(320.0, 220.0))?;
            let runtime = foreground.runtime();
            runtime.fade(&title, 500.0, 1200.0, 0.0, 1.0, Easing::OutBack)?;
            runtime.scale(&title, 0.0, 0.0, 0.8, 0.8, Easing::None)?;
            runtime.anchor(
                &title,
                500.0,
                1200.0,
                v2(0.0, 0.0),
                v2(12.0, 6.0),
                Easing::OutQuad,
            )?;

            // A looping pulse, then a trigger-group flash.
            runtime.start_loop_group(&title, 1500.0, 3.0)?;
            runtime.fade(&title, 0.0, 250.0, 1.0, 0.35, Easing::OutQuad)?;
            runtime.fade(&title, 250.0, 500.0, 0.35, 1.0, Easing::InQuad)?;
            runtime.end_group(&title)?;

            runtime.start_trigger_group(&title, "Passing", 2500.0, 3200.0)?;
            runtime.fade(&title, 0.0, 150.0, 1.0, 0.0, Easing::None)?;
            runtime.fade(&title, 150.0, 300.0, 0.0, 1.0, Easing::None)?;
            runtime.end_group(&title)?;

            // A typed animation handle plus a sound sample.
            let particle = foreground.create_animation(
                "sb/particle.png",
                4,
                50.0,
                OsbLoopType::LoopForever,
                OsbOrigin::Centre,
                v2(160.0, 320.0),
            )?;
            let runtime = foreground.runtime();
            runtime.move_(
                &particle,
                0.0,
                3000.0,
                v2(160.0, 320.0),
                v2(500.0, 120.0),
                Easing::OutExpo,
            )?;
            runtime.scale(&particle, 0.0, 3000.0, 1.0, 0.0, Easing::InQuad)?;
            runtime.additive(&particle, 0.0, 3000.0, 0.0, 1.0, Easing::None)?;
            let _: SampleHandle = runtime.exec(serde_json::json!({
                "op": "Layer.createSample",
                "layer": "Foreground",
                "path": "audio/hit.wav",
                "time": 2500.0,
                "volume": 80.0,
            }))?;
        }

        // A nested group with a transform, reversed depth and custom indices.
        {
            let mut group = runtime.layer("Group")?;
            let mut child = group.create_group()?;
            child.command(
                "rotate",
                0.0,
                1500.0,
                Easing::None,
                serde_json::json!(0.0),
                serde_json::json!(0.35),
            )?;
            child.set_reverse_depth(true)?;
            child.add_index(3.0)?;
            child.add_index(-1.0)?;
            let accent =
                child.create_sprite_at("sb/accent.png", OsbOrigin::Centre, v2(320.0, 360.0))?;
            let _: osb_sdk::models::OkResult = child.runtime().exec(serde_json::json!({
                "op": "Sprite.command",
                "kind": "move",
                "layer": accent.layer,
                "sprite": accent.sprite,
                "startTime": 0.0,
                "endTime": 1500.0,
                "easing": "None",
                "start": { "x": 320.0, "y": 360.0 },
                "end": { "x": 320.0, "y": 300.0 },
                "cubicBezier": [0.42, 0.0, 0.58, 1.0],
            }))?;
        }

        Ok(())
    }
}

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let mut effect = SimpleStoryboard;
    let mut generator = run(&mut effect, 640.0, 480.0)?;

    // Inspect the live model and helper-created handles.
    let storyboard = generator.storyboard()?;
    let sprite_count = generator.sprite_count()?;
    let client = OsbClient::new();

    // Lossless `.osb` export from the live model, then diagnose and parse it.
    let exported = client
        .optimize
        .optimize_storyboard(OptimizeStoryboardOptions {
            storyboard,
            options: OptimizeOptionsInput::default(),
            export_settings: None,
        })?;
    let report = diagnostics::diagnose_osb(&exported.osb)?;
    let parsed = client.parsing.parse_osb(TextOptions {
        text: exported.osb.clone(),
    })?;

    // Round-trip `.osu` text through the parser/exporter, and load it into the
    // live generator context.
    let beatmap = client.parsing.parse_osu(TextOptions {
        text: OSU.to_string(),
    })?;
    let loaded = generator.runtime().load_beatmap(OSU)?;
    let beatmap_count = generator
        .runtime()
        .exec::<ScalarResult>(serde_json::json!({ "op": "Generator.beatmapCount" }))?
        .value as i32;

    // Write the generated `.osb` with the shared toolkit IO surface.
    let root = create_temp_root("simple-storyboard")?;
    let output_path = root.join("simple-storyboard.osb");
    io::write_string(&output_path, &exported.osb)?;
    let bytes = io::file_size(&output_path)?;
    io::remove_dir_all(&root)?;

    let summary = serde_json::json!({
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
    });
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
