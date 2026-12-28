// Typed motion-graphics helper namespaces and the generated Helpers client.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example helpers

#[path = "../helpers.rs"]
mod helpers;

use helpers::RGB;

use osb_sdk::helpers::{
    color, easing, keyframe, origin, scene2d, scene3d, timeline, Channel, ChannelKey,
};

use osb_sdk::models::{OsbEasing, OsbOrigin, StoryboardCommand, Vector2};
use osb_sdk::osb_client::{Client, HelperOptions};
use osb_sdk::storyboarding::commands;
use serde_json::json;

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

    let commands_input: Vec<StoryboardCommand> = serde_json::from_value(json!([
        {
            "kind": "fade",
            "startTime": 0.0,
            "endTime": 100.0,
            "easing": "None",
            "start": { "kind": "scalar", "value": 0.0 },
            "end": { "kind": "scalar", "value": 1.0 }
        }
    ]))?;

    let timeline = timeline::Timeline::default();

    // `call` runs any helper by its operation name; the typed helpers below call one directly.
    let helper_results = json!({
        "call": osb_sdk::helpers::call(
            "easing.stretchEasing",
            json!({ "easing": OsbEasing::InQuad, "t": 50.0, "from": 0.0, "to": 100.0 })
        )?,

        "keyframeCall": keyframe::scale_keyframes(channel.clone(), 2.0)?,
        "commandCall": commands::shift_commands(commands_input.clone(), 50.0)?,
        "colorCall": color::lighten(RGB, 0.2)?,
        "originCall": origin::resolve_anchor(
            OsbOrigin::Centre,
            Vector2 { x: 10.0, y: -5.0 },
            100.0,
            100.0,
        )?,

        "easingCall": easing::stretch(OsbEasing::InQuad, 50.0, 0.0, 100.0)?,
        "timelineCall": timeline::duration(&timeline)?,
        "scene2dCall": scene2d::resolve(
            &scene2d::Scene2d {
                root: scene2d::Scene2dNode::default(),
            },

            &scene2d::Scene2dOptions::default(),
        )?
        .len(),
        "scene3dCall": scene3d::orbit(
            [0.0, 0.0, 0.0],
            10.0,
            10.0,
            0.0,
            std::f64::consts::TAU,
            5,
        )?
        .keys
        .len(),
    });

    let _client = Client::new();

    let helper_service = json!({
        "call": osb_sdk::osb_client::Helpers::call(HelperOptions {
            name: "easing.stretchEasing".to_string(),
            input: Some(json!({
                "easing": OsbEasing::InQuad,
                "t": 50.0,
                "from": 0.0,
                "to": 100.0,
            })),
        })?,

        "commands": osb_sdk::osb_client::Helpers::commands(HelperOptions {
            name: "command.shiftCommands".to_string(),
            input: Some(json!({
                "commands": commands_input,
                "delta": 50.0,
            })),
        })?,

        "keyframes": osb_sdk::osb_client::Helpers::keyframes(HelperOptions {
            name: "keyframe.scaleKeyframes".to_string(),
            input: Some(json!({
                "channel": channel,
                "factor": 2.0,
            })),
        })?,
    });

    let summary = json!({
        "helperResults": helper_results,
        "helperService": helper_service,
    });

    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
