// Easing helper client: amplification, blending, remapping, sampling and
// generic call.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example easing

use osb_sdk::helpers::call;
use osb_sdk::helpers::easing::{
    amplify, amplify_bezier, bezier, blend, compose, mirror, ping_pong, remap, repeat, reverse,
    sample, stagger, stretch,
};
use osb_sdk::models::Easing;
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let segments = json!([
        { "start": 0.0, "end": 0.5, "from": 0.0, "to": 0.5, "easing": Easing::InQuad },
        { "start": 0.5, "end": 1.0, "from": 0.5, "to": 1.0, "easing": Easing::OutQuad }
    ]);
    let samples = sample(Easing::InQuad, 5)?;
    let call_value = call(
        "easing.reverseEasing",
        json!({ "easing": Easing::InQuad, "t": 0.5 }),
    )?;

    let summary = json!({
        "amplify": amplify(Easing::InQuad, 0.5, 2.0)?,
        "amplifyBezier": amplify_bezier(0.42, 0.0, 0.58, 1.0, 0.5, 2.0)?,
        "bezier": bezier(0.42, 0.0, 0.58, 1.0, 0.5)?,
        "blend": blend(Easing::InQuad, Easing::OutQuad, 0.5, 0.5)?,
        "call": call_value,
        "compose": compose(Easing::OutQuad, Easing::InQuad, 0.5)?,
        "mirror": mirror(Easing::InQuad, 0.25)?,
        "pingPong": ping_pong(Easing::InQuad, 0.75)?,
        "remap": remap(segments, 0.5)?,
        "repeat": repeat(Easing::InQuad, 1.25, 2)?,
        "reverse": reverse(Easing::InQuad, 0.25)?,
        "sample": samples,
        "stagger": stagger(3, 100.0)?,
        "stretch": stretch(Easing::InQuad, 50.0, 0.0, 100.0)?,
    });
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
