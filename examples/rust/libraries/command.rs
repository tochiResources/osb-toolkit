// Command helper client: selection, transforms, easing, quantization and
// generic call.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example command

use osb_sdk::models::{OsbEasing, StoryboardCommand, StoryboardCommandKind};
use osb_sdk::storyboarding::commands;
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    let commands_input: Vec<StoryboardCommand> = serde_json::from_value(json!([
        {
            "kind": "fade",
            "startTime": 0.0,
            "endTime": 100.0,
            "easing": "None",
            "start": { "kind": "scalar", "value": 0.0 },
            "end": { "kind": "scalar", "value": 1.0 }
        },
        {
            "kind": "fade",
            "startTime": 200.0,
            "endTime": 300.0,
            "easing": "None",
            "start": { "kind": "scalar", "value": 1.0 },
            "end": { "kind": "scalar", "value": 0.0 }
        }
    ]))?;

    let align = commands::align_commands(commands_input.clone(), 500.0, 0.0, 4, 0.0)?;
    let apply_bezier = commands::apply_bezier(
        commands_input.clone(),
        StoryboardCommandKind::Fade,
        0.42,
        0.0,
        0.58,
        1.0,
        4,
    )?;
    let apply_easing = commands::apply_easing(
        commands_input.clone(),
        StoryboardCommandKind::Fade,
        OsbEasing::OutQuad,
        4,
    )?;
    let call_value = commands::call(
        "shiftCommands",
        json!({ "commands": commands_input.clone(), "delta": 50.0 }),
    )?;
    let duplicate = commands::duplicate_commands(commands_input.clone(), 1000.0, 2)?;
    let filter = commands::filter_commands(
        commands_input.clone(),
        Some(StoryboardCommandKind::Fade),
        Some(0.0),
        Some(150.0),
    )?;
    let flatten = commands::flatten_commands(commands_input.clone(), None, "mean")?;
    let map = commands::map_commands(commands_input.clone(), 2.0, 0.0)?;
    let merge = commands::merge_commands(commands_input.clone(), 0.0)?;
    let quantize = commands::quantize_commands(commands_input.clone(), 50.0, 0.1)?;
    let randomize = commands::randomize_commands(commands_input.clone(), 0.0, 1.0, 1)?;
    let remove = commands::remove_commands(
        commands_input.clone(),
        Some(StoryboardCommandKind::Fade),
        Some(0.0),
        Some(100.0),
    )?;
    let reverse = commands::reverse_commands(commands_input.clone(), 0.0, 300.0)?;
    let scale = commands::scale_commands(commands_input.clone(), 2.0, 0.0)?;
    let select = commands::select_commands(commands_input.clone(), None, Some(150.0), None)?;
    let set_easing = commands::set_easing(commands_input.clone(), OsbEasing::OutQuad)?;
    let shift = commands::shift_commands(commands_input.clone(), 100.0)?;
    let split = commands::split_commands(commands_input.clone(), 150.0)?;
    let keyframe = commands::keyframe_transform(
        commands_input.clone(),
        StoryboardCommandKind::Fade,
        "keyframe.scaleKeyframes",
        json!({ "factor": 2.0 }),
    )?;

    let summary = json!({
        "align": align.len(),
        "applyBezier": apply_bezier.len(),
        "applyEasing": apply_easing.len(),
        "call": call_value.as_array().map(|items| items.len()),
        "duplicate": duplicate.len(),
        "filter": filter.len(),
        "flatten": flatten.len(),
        "map": map.len(),
        "merge": merge.len(),
        "quantize": quantize.len(),
        "randomize": randomize.len(),
        "remove": remove.len(),
        "reverse": reverse.len(),
        "scale": scale.len(),
        "select": select.len(),
        "setEasing": set_easing.first().map(|command| command.easing.clone()),
        "shift": shift.first().map(|command| command.start_time),
        "split": split.len(),
        "keyframeTransform": keyframe.len(),
    });
    println!("{}", serde_json::to_string_pretty(&summary)?);
    Ok(())
}
