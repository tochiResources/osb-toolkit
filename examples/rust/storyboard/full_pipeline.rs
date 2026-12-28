// Full storyboard pipeline: recreates the "Angelic layer (Kurubukko Remix)"
// storyboard by [tochiii](https://osu.ppy.sh/users/3664366) for
// https://osu.ppy.sh/beatmapsets/2301567 using only the Rust SDK, then
// diagnoses it, optimizes/exports the `.osb`, parses the result and writes it
// through IO.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example full_pipeline

mod angelic;

#[path = "../helpers.rs"]
mod helpers;

use angelic::build_angelic_layer;
use helpers::create_temp_root;
use osb_sdk::io;
use osb_sdk::models::{ExportSettings, OptimizeOptions};

use osb_sdk::osb_client::{
    DiagnoseStoryboardOptions, Diagnostics, Optimize, OptimizeStoryboardOptions, Parsing,
    TextRequestOptions,
};

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let storyboard = build_angelic_layer()?;
    let layers = storyboard.layers.len();

    let sprites: usize = storyboard
        .layers
        .iter()
        .map(|layer| layer.sprites.len())
        .sum();

    let report = Diagnostics::diagnose_storyboard(DiagnoseStoryboardOptions {
        storyboard: storyboard.clone(),
    })?;

    let optimize_options = OptimizeStoryboardOptions {
        storyboard,
        options: OptimizeOptions::default(),
        export_settings: Some(ExportSettings {
            use_float_for_time: Some(Some(false)),
            number_precision: Some(Some(4)),
            ..Default::default()
        }),
    };
    let exported = Optimize::optimize_storyboard(optimize_options)?;

    let parsed = Parsing::parse_osb(TextRequestOptions {
        text: exported.osb.clone(),
    })?;

    let root_dir = create_temp_root("full-pipeline")?;
    let output_path = root_dir.join("2301567.osb");
    io::write_string(&output_path, &exported.osb)?;
    let bytes = io::file_size(&output_path)?;
    io::remove_dir_all(&root_dir)?;

    let summary = json!({
        "layers": layers,
        "sprites": sprites,
        "parsedSprites": parsed.sprite_count,
        "diagnostics": {
            "errors": report.error_count,
            "warnings": report.warning_count,
        },

        "commandsBefore": exported.stats.commands_before,
        "commandsAfter": exported.stats.commands_after,
        "bytes": bytes,
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
