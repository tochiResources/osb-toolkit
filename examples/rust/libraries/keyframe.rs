// Keyframe helper client: channel transforms, constructors and generic call.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example keyframe

use osb_sdk::helpers::keyframe::{
    align_keyframes, ease_keyframes, flatten, merge_keyframes, mirror, offset_keyframes, pulse,
    randomize, raw, repeat_keyframes, resample_keyframes, reverse_keyframes, scale_keyframes,
    scatter, simplify_keyframes, smooth_keyframes, stagger,
};

use osb_sdk::helpers::{Channel, ChannelKey};
use serde_json::json;

fn info(channel: &Channel) -> serde_json::Value {
    json!({
        "keys": channel.keys.len(),
        "first": channel.keys.first(),
        "last": channel.keys.last(),
    })
}

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let channel = Channel::new(vec![
        ChannelKey {
            time: 0.0,
            value: vec![0.0, 0.0],
            easing: None,
        },
        ChannelKey {
            time: 1000.0,
            value: vec![100.0, 50.0],
            easing: None,
        },
    ]);

    // A channel is a list of timed values. `alignKeyframes` snaps the times to a beat length;
    // `easeKeyframes` sets the easing between them.
    let align = align_keyframes(channel.clone(), 250.0, 0.0, 4)?;
    let ease = ease_keyframes(channel.clone(), "OutQuad", 8)?;

    // `flatten` collapses the values to one (here their mean).
    let flattened = flatten(channel.clone(), None, "mean")?;
    let repeated = repeat_keyframes(channel.clone(), 2, 0.0, 1000.0, false)?;
    let merged = merge_keyframes(channel.clone(), channel.clone(), 0.5)?;
    let mirrored = mirror(channel.clone(), None, 100.0)?;
    let offset = offset_keyframes(channel.clone(), 10.0)?;

    // Generators: `pulse` builds a wave from an amplitude and frequency; `scatter` and `stagger`
    // build seeded or evenly delayed values.
    let pulse_channel = pulse(1.0, 10.0, 2.0, 0.0, 100.0, 1000.0)?;

    // `randomize` replaces the values with seeded random ones between min and max.
    let randomized = randomize(channel.clone(), None, 0.0, 10.0, 1, 0.0)?;
    let reversed = reverse_keyframes(channel.clone(), 0.0, 1000.0)?;
    let scaled = scale_keyframes(channel.clone(), 2.0)?;
    let scatter_points = scatter(1, 5, [-100.0, -100.0, 0.0], [100.0, 100.0, 0.0], 0.0)?;
    let simplified = simplify_keyframes(channel.clone(), 0.5, 3)?;
    let smoothed = smooth_keyframes(channel.clone(), 3)?;
    let stagger_ms = stagger(3, 100.0)?;

    // `resampleKeyframes` evaluates the channel at `count` even times; `simplifyKeyframes` drops
    // keys the curve does not need within a tolerance; `smoothKeyframes` averages over a window.
    let resampled = resample_keyframes(channel.clone(), 0.0, 5)?;

    let raw_result = raw(
        "keyframe.scaleKeyframes",
        json!({ "channel": channel, "factor": 2.0 }),
    )?;

    let summary = json!({
        "align": info(&align),
        "ease": info(&ease),
        "flatten": info(&flattened),
        "repeat": info(&repeated),
        "merge": info(&merged),
        "mirror": info(&mirrored),
        "offset": info(&offset),
        "pulse": info(&pulse_channel),
        "randomize": info(&randomized),
        "reverse": info(&reversed),
        "scale": info(&scaled),
        "resample": info(&resampled),
        "simplify": info(&simplified),
        "smooth": info(&smoothed),
        "scatter": scatter_points.len(),
        "stagger": stagger_ms,
        "raw": raw_result,
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
