// Origin helper client: vectors, bounds, anchor resolution and 3D anchors.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example origin

#[path = "../helpers.rs"]
mod helpers;

use osb_sdk::helpers::{call, origin};
use osb_sdk::models::{OsbOrigin, Vector2, Vector3};
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let vector = origin::origin_vector(OsbOrigin::Centre, 100.0, 100.0)?;

    let in_bounds = origin::in_screen_bounds(
        Vector2::new(427.0, 240.0),
        Vector2::new(100.0, 100.0),
        0.0,
        Vector2::new(50.0, 50.0),
    )?;

    let anchor = origin::resolve_anchor(
        OsbOrigin::Centre,
        Vector2 { x: 10.0, y: -5.0 },
        100.0,
        100.0,
    )?;

    let anchor_3d = origin::resolve_anchor_3d(
        OsbOrigin::Centre,
        Vector3 {
            x: 10.0,
            y: -5.0,
            z: 42.0,
        },
        100.0,
        100.0,
    )?;

    let call_value = call(
        "origin.resolveAnchor",
        json!({
            "origin": OsbOrigin::Centre,
            "anchor": { "x": 10.0, "y": -5.0 },
            "width": 100.0,
            "height": 100.0,
        }),
    )?;

    let summary = json!({
        "getOriginVector": vector,
        "inScreenBounds": in_bounds,
        "resolveAnchor": anchor,
        "resolveAnchor3d": anchor_3d,
        "call": call_value,
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
