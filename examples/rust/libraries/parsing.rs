// Parsing library: `.osu` and `.osb` parsing.
// `.osu` export and `.osz` archives live on IO; curve simplification on Curve.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example parsing

#[path = "../helpers.rs"]
mod helpers;

use helpers::{attempt, create_temp_root, describe, OSB, OSU};
use osb_sdk::io;
use osb_sdk::models::Vector2;

use osb_sdk::osb_client::{
    Client, ExportOsuOptions, OszExportOptions, OszImportOptions, SimplifyOptions,
    TextRequestOptions,
};

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let root = create_temp_root("libraries-parsing")?;
    let osu_path = root.join("map.osu");
    io::write_string(&osu_path, OSU)?;
    let osz_path = root.join("map.osz");
    let osz_dir = root.join("osz");
    io::create_dir_all(&osz_dir)?;
    let _client = Client::new();

    // Parse `.osu` and `.osb` text into objects.
    let beatmap = osb_sdk::osb_client::Parsing::parse_osu(TextRequestOptions {
        text: OSU.to_string(),
    })?;

    let audio = beatmap.audio_filename.clone();

    let parsed_file = attempt("Parsing.parseOsuFile", || {
        let text = io::read_string(&osu_path).map_err(|error| error.to_string())?;

        osb_sdk::osb_client::Parsing::parse_osu(TextRequestOptions { text })
            .map(|beatmap| beatmap.title)
            .map_err(|error| error.to_string())
    });

    let parsed_osb = osb_sdk::osb_client::Parsing::parse_osb(TextRequestOptions {
        text: OSB.to_string(),
    })?;

    let simplified = osb_sdk::osb_client::Curve::simplify(SimplifyOptions {
        points: vec![
            Vector2::new(0.0, 0.0),
            Vector2::new(1.0, 0.05),
            Vector2::new(2.0, 0.0),
        ],

        tolerance: 0.1,
    })?;

    // Write the beatmap back as `.osu` text.
    let exported_osu = osb_sdk::osb_client::IO::export_osu(ExportOsuOptions { beatmap })?;

    let osz_path_text = osz_path.to_string_lossy().to_string();
    let osz_dir_text = osz_dir.to_string_lossy().to_string();
    let osu_path_text = osu_path.to_string_lossy().to_string();

    let export_archive = attempt("Parsing.exportOsz", || {
        osb_sdk::osb_client::IO::export_osz(OszExportOptions {
            output: osz_path_text.clone(),
            files: vec![osu_path_text],
        })
        .map(|manifest| manifest.files.join(","))
        .map_err(|error| error.to_string())
    });

    let import_archive = attempt("Parsing.importOsz", || {
        osb_sdk::osb_client::IO::import_osz(OszImportOptions {
            path: osz_path_text,
            output_dir: osz_dir_text,
        })
        .map(|manifest| {
            let has_osu = manifest
                .osu_text
                .as_ref()
                .and_then(|text| text.as_ref())
                .is_some();

            format!("files={};osuText={has_osu}", manifest.files.join(","))
        })
        .map_err(|error| error.to_string())
    });

    let summary = json!({
        "audio": audio,
        "parsedFile": describe(&parsed_file),
        "parsedOsb": parsed_osb.sprite_count,
        "simplified": simplified.points.len(),
        "exportedOsu": exported_osu.text.len(),
        "exportArchive": describe(&export_archive),
        "importArchive": describe(&import_archive),
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);

    io::remove_dir_all(&root)?;
    Ok(())
}
