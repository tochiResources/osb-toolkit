// Optimize library: storyboard/beatmap optimization and live-model export.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example optimize

#[path = "../helpers.rs"]
mod helpers;

use helpers::{OSB, OSU};
use osb_sdk::models::{OptimizeOptions, Storyboard};

use osb_sdk::osb_client::{
    Client, OptimizeOsuOptions, OptimizeRequestOptions, OptimizeStoryboardOptions,
};

use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let _client = Client::new();

    let optimize_options = OptimizeOptions {
        deduplicate: Some(Some(true)),
        ..Default::default()
    };

    // Each flag turns on one optimization pass; the rest stay off for this example.
    let optimized_osb = osb_sdk::osb_client::Optimize::optimize_osb(OptimizeRequestOptions {
        text: OSB.to_string(),
        options: optimize_options.clone(),
        export_settings: None,
    })?;

    let optimized_osu = osb_sdk::osb_client::Optimize::optimize_osu(OptimizeOsuOptions {
        text: OSU.to_string(),
    })?;

    let exported_osb = osb_sdk::osb_client::Optimize::optimize_osb(OptimizeRequestOptions {
        text: OSB.to_string(),
        options: OptimizeOptions::default(),
        export_settings: None,
    })?;

    // `optimizeStoryboard` optimizes a storyboard object and writes it as `.osb` text.
    let optimized_storyboard =
        osb_sdk::osb_client::Optimize::optimize_storyboard(OptimizeStoryboardOptions {
            storyboard: Storyboard { layers: Vec::new() },
            options: optimize_options,
            export_settings: None,
        })?;

    let summary = json!({
        "osb": optimized_osb.osb.len(),
        "osu": optimized_osu.text.len(),
        "exportedOsb": exported_osb.osb.len(),
        "exportedStoryboard": {
            "len": optimized_storyboard.osb.len(),
            "stats": optimized_storyboard.stats,
        },

        "osbStats": optimized_osb.stats,
        "osuStats": optimized_osu.stats,
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
