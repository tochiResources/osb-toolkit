// Diagnostics library: `.osu` and `.osb` reports.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example diagnostics

#[path = "../helpers.rs"]
mod helpers;

use helpers::{OSB, OSU};
use osb_sdk::osb_client::{Client, TextRequestOptions};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let _client = Client::new();

    // Diagnostics check text or parsed objects and return warnings and errors, such as missing
    // files or commands that never show.
    let osu = osb_sdk::osb_client::Diagnostics::diagnose_osu(TextRequestOptions {
        text: OSU.to_string(),
    })?;

    let osb = osb_sdk::osb_client::Diagnostics::diagnose_osb(TextRequestOptions {
        text: OSB.to_string(),
    })?;

    let summary = json!({
        "osu": {
            "errors": osu.error_count,
            "warnings": osu.warning_count,
            "infos": osu.info_count,
            "findings": osu.diagnostics.len(),
        },

        "osb": {
            "errors": osb.error_count,
            "warnings": osb.warning_count,
            "infos": osb.info_count,
            "findings": osb.diagnostics.len(),
        },
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
