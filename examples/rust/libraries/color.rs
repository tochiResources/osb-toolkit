// Color helper client: adjustments, mixing, gradients, spaces and channels.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example color

#[path = "../shared/helpers.rs"]
mod helpers;

use helpers::RGB;
use osb_sdk::helpers::color::{self, ColorStop};
use osb_sdk::helpers::{call, Channel, ChannelKey};
use osb_sdk::models::Color4;
use serde_json::json;

fn channel_info(channel: &Channel) -> serde_json::Value {
    json!({
        "keys": channel.keys.len(),
        "first": channel.keys.first(),
    })
}

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let channel = Channel::new(vec![
        ChannelKey {
            time: 0.0,
            value: vec![1.0, 0.0, 0.0, 1.0],
            easing: None,
        },
        ChannelKey {
            time: 100.0,
            value: vec![0.0, 0.0, 1.0, 1.0],
            easing: None,
        },
    ]);
    let stops = vec![
        ColorStop {
            offset: 0.0,
            color: Color4 {
                r: 0.0,
                g: 0.0,
                b: 0.0,
                a: 1.0,
            },
        },
        ColorStop {
            offset: 1.0,
            color: Color4 {
                r: 1.0,
                g: 1.0,
                b: 1.0,
                a: 1.0,
            },
        },
    ];
    let blue = Color4 {
        r: 0.0,
        g: 0.0,
        b: 1.0,
        a: 1.0,
    };

    let adjust_hue = color::adjust_hue(RGB, 120.0)?;
    let apply = color::apply(RGB, "lighten", json!({ "amount": 0.2 }))?;
    let apply_channel = color::apply_channel(channel.clone(), "lighten", json!({ "amount": 0.2 }))?;
    let grayscale_via_call = call("color.grayscale", json!({ "color": RGB }))?;
    let complement = color::complement(RGB)?;
    let darken = color::darken(RGB, 0.2)?;
    let desaturate = color::desaturate(RGB, 0.2)?;
    let from_space = color::from_space([1.0, 0.0, 0.0, 1.0], "rgb")?;
    let gradient = color::gradient(stops.clone(), 0.5, "rgb", false)?;
    let gradient_channel = color::gradient_channel(stops.clone(), "rgb", 5, 0.0, 100.0, false)?;
    let grayscale = color::grayscale(RGB)?;
    let invert = color::invert(RGB)?;
    let lighten = color::lighten(RGB, 0.2)?;
    let mix = color::mix(RGB, blue, 0.5)?;
    let offset = color::offset(RGB, "rgb", [0.1, 0.0, 0.0, 0.0])?;
    let offset_channel = color::offset_channel(channel.clone(), "rgb", [0.1, 0.0, 0.0, 0.0])?;
    let opacify = color::opacify(RGB, 0.2)?;
    let randomize = color::randomize(RGB, "rgb", 1, [0.0, 0.0, 0.0, 0.0], [1.0, 1.0, 1.0, 1.0])?;
    let randomize_channel = color::randomize_channel(
        channel.clone(),
        "rgb",
        1,
        [0.0, 0.0, 0.0, 0.0],
        [1.0, 1.0, 1.0, 1.0],
    )?;
    let saturate = color::saturate(RGB, 0.2)?;
    let scale = color::scale(RGB, "rgb", [1.1, 1.0, 1.0, 1.0])?;
    let scale_channel = color::scale_channel(channel.clone(), "rgb", [1.1, 1.0, 1.0, 1.0])?;
    let shade = color::shade(RGB, 0.5)?;
    let tint = color::tint(RGB, 0.5)?;
    let to_space = color::to_space(RGB, "hsl")?;
    let transparentize = color::transparentize(RGB, 0.2)?;
    let with_alpha = color::with_alpha(RGB, 0.5)?;

    let summary = json!({
        "adjustHue": adjust_hue,
        "apply": apply,
        "applyChannel": channel_info(&apply_channel),
        "call": grayscale_via_call,
        "complement": complement,
        "darken": darken,
        "desaturate": desaturate,
        "fromSpace": from_space,
        "gradient": gradient,
        "gradientChannel": channel_info(&gradient_channel),
        "grayscale": grayscale,
        "invert": invert,
        "lighten": lighten,
        "mix": mix,
        "offset": offset,
        "offsetChannel": channel_info(&offset_channel),
        "opacify": opacify,
        "randomize": randomize,
        "randomizeChannel": channel_info(&randomize_channel),
        "saturate": saturate,
        "scale": scale,
        "scaleChannel": channel_info(&scale_channel),
        "shade": shade,
        "tint": tint,
        "toSpace": to_space,
        "transparentize": transparentize,
        "withAlpha": with_alpha,
    });
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
