// Live generator scene operations and file-backed mapset/project queries.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example generator_scene_and_files

#[path = "../helpers.rs"]
mod helpers;

use helpers::{attempt, create_temp_root, describe, OSU};
use osb_sdk::io;

use osb_sdk::models::{
    AudioDurationResult, BitmapInfo, GeneratorContextInfo, ScalarResult, Storyboard, StringResult,
};

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let root = create_temp_root("runtime-generator")?;
    let project = root.join("project");
    let mapset = root.join("mapset");
    io::create_dir_all(&project)?;
    io::create_dir_all(&mapset)?;
    let osu_path = mapset.join("map.osu");
    io::write_string(&osu_path, OSU)?;
    let project_file = project.join("project.txt");
    io::write_string(&project_file, "project metadata")?;

    let project_text = project.to_string_lossy().to_string();
    let mapset_text = mapset.to_string_lossy().to_string();

    let summary = osb_sdk::create_storyboard(
        |sb| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            let _: GeneratorContextInfo = sb.exec(json!({
                "op": "Generator.configureContext",
                "projectPath": project_text,
                "mapsetPath": mapset_text,
            }))?;

            let generated: Storyboard = sb.exec(json!({ "op": "Generator.generate" }))?;
            let parent = sb.get_layer("Foreground")?;
            let group_handle = sb.create_group(&parent)?;

            let created_layer =
                sb.get_layer_with_osb_layer("Lyrics", Some(osb_sdk::models::OsbLayer::Overlay))?;

            let got_layer = sb.get_layer("Lyrics")?;

            // Import an existing `.osb` into the storyboard being built.
            let imported = sb.import_osb(
                "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,1000,0,1\n",
            )?;

            let storyboard = sb.storyboard()?;
            let sprite_count = sb.sprite_count()?;

            // Audio helpers: the track length and its spectrum.
            let audio_duration: AudioDurationResult =
                sb.exec(json!({ "op": "Generator.audioDuration" }))?;

            let audio_duration = audio_duration.audio_duration;

            let generator_fft_frequency: ScalarResult = sb.exec(json!({
                "op": "Audio.getFftFrequency",
                "customFrequency": 1000.0,
            }))?;

            // Mapset and project files: read text files and load bitmaps relative to each folder.
            let mapset_result = attempt("Generator.loadMapset", || {
                sb.exec::<osb_sdk::models::BeatmapsResult>(json!({
                    "op": "Generator.loadMapset",
                    "path": mapset_text,
                }))
                .map(|result| result.count.to_string())
                .map_err(|error| error.to_string())
            });

            let mapset_file = attempt("Generator.readMapsetFile", || {
                sb.exec::<StringResult>(json!({
                    "op": "Generator.readMapsetFile",
                    "path": "map.osu",
                }))
                .map(|result| result.value.len().to_string())
                .map_err(|error| error.to_string())
            });

            let mapset_bitmap = attempt("Generator.getMapsetBitmap", || {
                sb.exec::<BitmapInfo>(json!({
                    "op": "Generator.getMapsetBitmap",
                    "path": "bg.png",
                }))
                .map(|bitmap| format!("found={} {}x{}", bitmap.found, bitmap.width, bitmap.height))
                .map_err(|error| error.to_string())
            });

            let project_bitmap = attempt("Generator.getProjectBitmap", || {
                sb.exec::<BitmapInfo>(json!({
                    "op": "Generator.getProjectBitmap",
                    "path": "project.txt",
                }))
                .map(|bitmap| format!("found={} {}x{}", bitmap.found, bitmap.width, bitmap.height))
                .map_err(|error| error.to_string())
            });

            let any_bitmap = attempt("Generator.getBitmap", || {
                sb.exec::<BitmapInfo>(json!({
                    "op": "Generator.getBitmap",
                    "path": osu_path.to_string_lossy(),
                }))
                .map(|bitmap| format!("found={} {}x{}", bitmap.found, bitmap.width, bitmap.height))
                .map_err(|error| error.to_string())
            });

            let summary = json!({
                "generated": generated.layers.len(),
                "groupHandle": group_handle.layer,
                "layerHandle": parent.layer,
                "createdLayer": created_layer.layer,
                "gotLayer": got_layer.layer,
                "imported": imported.sprite_count,
                "storyboard": storyboard.layers.len(),
                "spriteCount": sprite_count,
                "audioDuration": audio_duration,
                "generatorFftFrequency": generator_fft_frequency.value,
                "mapset": describe(&mapset_result),
                "mapsetFileBytes": describe(&mapset_file),
                "mapsetBitmap": describe(&mapset_bitmap),
                "projectBitmap": describe(&project_bitmap),
                "anyBitmap": describe(&any_bitmap),
            });

            Ok(summary)
        },
    )?;

    println!("{}", serde_json::to_string_pretty(&summary)?);

    io::remove_dir_all(&root)?;
    Ok(())
}
