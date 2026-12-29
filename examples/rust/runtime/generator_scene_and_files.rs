// Live generator scene operations and file-backed mapset/project queries.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example generator_scene_and_files

#[path = "../helpers.rs"]
mod helpers;

use helpers::{attempt, create_temp_root, describe, OSU};
use osb_sdk::io;

use osb_sdk::models::{BitmapInfo, OsbLayer};
use osb_sdk::osb_client::{
    FftFrequencyOptions, GeneratorContextOptions, GeneratorGenerateOptions, LayerHandleOptions,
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
    let osb_path = root.join("import.osb");
    io::write_string(
        &osb_path,
        "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,1000,0,1\n",
    )?;

    let project_text = project.to_string_lossy().to_string();
    let mapset_text = mapset.to_string_lossy().to_string();

    let summary = osb_sdk::osb_client::create_storyboard(
        |sb| -> Result<serde_json::Value, Box<dyn std::error::Error>> {
            sb.configure_context(GeneratorContextOptions {
                project_path: Some(project_text.clone()),
                mapset_path: Some(mapset_text.clone()),
                ..GeneratorContextOptions::default()
            })?;

            let generated = sb.generate(GeneratorGenerateOptions::default())?;

            // Layer and group clients borrow the generator, so keep only their handles here.
            let parent = sb.get_layer("Foreground")?.handle();
            let group_handle = sb.create_group("Foreground")?.handle();

            let created_layer = sb
                .get_layer(LayerHandleOptions {
                    name: Some("Lyrics".into()),
                    osb_layer: Some(OsbLayer::Overlay),
                    ..LayerHandleOptions::default()
                })?
                .handle();

            let got_layer = sb.get_layer("Lyrics")?.handle();

            // Import an existing `.osb` into the storyboard being built.
            let imported = sb.import_osb(osb_path.to_string_lossy().to_string())?;

            let storyboard = sb.storyboard()?;
            let sprite_count = sb.sprite_count()?;

            // Audio helpers: the track length and its spectrum.
            let audio_duration = sb.audio_duration()?;

            let generator_fft_frequency =
                sb.create_audio()?.get_fft_frequency(FftFrequencyOptions {
                    custom_frequency: Some(1000.0),
                    ..FftFrequencyOptions::default()
                })?;

            // Mapset and project files: read text files and load bitmaps relative to each folder.
            let describe_bitmap = |bitmap: BitmapInfo| {
                format!("found={} {}x{}", bitmap.found, bitmap.width, bitmap.height)
            };

            let mapset_result = attempt("Generator.loadMapset", || {
                sb.load_mapset(mapset_text.clone())
                    .map(|result| result.count.to_string())
                    .map_err(|error| error.to_string())
            });

            let mapset_file = attempt("Generator.readMapsetFile", || {
                sb.read_mapset_file("map.osu".to_string())
                    .map(|text| text.len().to_string())
                    .map_err(|error| error.to_string())
            });

            let mapset_bitmap = attempt("Generator.getMapsetBitmap", || {
                sb.get_mapset_bitmap("bg.png".to_string())
                    .map(describe_bitmap)
                    .map_err(|error| error.to_string())
            });

            let project_bitmap = attempt("Generator.getProjectBitmap", || {
                sb.get_project_bitmap("project.txt".to_string())
                    .map(describe_bitmap)
                    .map_err(|error| error.to_string())
            });

            let any_bitmap = attempt("Generator.getBitmap", || {
                sb.get_bitmap(osu_path.to_string_lossy().to_string())
                    .map(describe_bitmap)
                    .map_err(|error| error.to_string())
            });

            let summary = json!({
                "generated": generated.layers.len(),
                "groupHandle": group_handle.layer,
                "layerHandle": parent.layer,
                "createdLayer": created_layer.layer,
                "gotLayer": got_layer.layer,
                "imported": imported,
                "storyboard": storyboard.layers.len(),
                "spriteCount": sprite_count,
                "audioDuration": audio_duration,
                "generatorFftFrequency": generator_fft_frequency,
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
