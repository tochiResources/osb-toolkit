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

use osb_sdk::models::OsbEasing;
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let segments = json!([
        { "start": 0.0, "end": 0.5, "from": 0.0, "to": 0.5, "easing": OsbEasing::InQuad },
        { "start": 0.5, "end": 1.0, "from": 0.5, "to": 1.0, "easing": OsbEasing::OutQuad }
    ]);

    // `sampleEasing` and `sampleBezier` return `count` evenly spaced values of the curve.
    let samples = sample(OsbEasing::InQuad, 5)?;

    let call_value = call(
        "easing.reverseEasing",
        json!({ "easing": OsbEasing::InQuad, "t": 0.5 }),
    )?;

    // Every helper evaluates an easing at progress `t` (0 to 1) and returns the eased value.
    // `amplify` exaggerates the curve by an amount.
    let summary = json!({
        "amplify": amplify(OsbEasing::InQuad, 0.5, 2.0)?,
        "amplifyBezier": amplify_bezier(0.42, 0.0, 0.58, 1.0, 0.5, 2.0)?,
        "bezier": bezier(0.42, 0.0, 0.58, 1.0, 0.5)?,

        // `blendEasing` mixes two easings by an amount; `composeEasing` feeds the inner easing's
        // result into the outer one.
        "blend": blend(OsbEasing::InQuad, OsbEasing::OutQuad, 0.5, 0.5)?,
        "call": call_value,
        "compose": compose(OsbEasing::OutQuad, OsbEasing::InQuad, 0.5)?,

        // `mirrorEasing` plays the easing forward then back; `pingPongEasing` keeps bouncing past t
        // = 1; `repeatEasing` restarts it `count` times.
        "mirror": mirror(OsbEasing::InQuad, 0.25)?,
        "pingPong": ping_pong(OsbEasing::InQuad, 0.75)?,

        // `remapEasing` builds one curve from segments, each mapping a slice of progress to a value
        // range with its own easing.
        "remap": remap(segments, 0.5)?,
        "repeat": repeat(OsbEasing::InQuad, 1.25, 2)?,
        "reverse": reverse(OsbEasing::InQuad, 0.25)?,
        "sample": samples,

        // `staggerEasing` gives the delay of item `index` when items start `step` ms apart;
        // `stretchEasing` evaluates the easing over a from..to range instead of 0..1.
        "stagger": stagger(3, 100.0)?,
        "stretch": stretch(OsbEasing::InQuad, 50.0, 0.0, 100.0)?,
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
