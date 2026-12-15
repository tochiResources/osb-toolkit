// Text library: laying glyphs out against a bitmap glyph atlas.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example text

use osb_sdk::helpers::scene3d;
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let atlas = json!({
        "lineHeight": 16.0,
        "glyphs": {
            "A": { "sprite": "sb/a.png", "advance": 12.0, "width": 10.0, "height": 12.0 },
            "B": { "sprite": "sb/b.png", "advance": 11.0, "width": 10.0, "height": 12.0 }
        }
    });
    let layout = scene3d::text("AB", atlas, json!({}))?;
    let glyphs = layout
        .get("glyphs")
        .and_then(|value| value.as_array())
        .map(|glyphs| glyphs.len())
        .unwrap_or(0);
    let summary = json!({
        "layout": glyphs,
        "firstGlyph": layout
            .get("glyphs")
            .and_then(|value| value.as_array())
            .and_then(|glyphs| glyphs.first()),
    });
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
