// Command factories and the command editing helpers.
//
// Run from the repository root:
//   cargo run --manifest-path examples/rust/Cargo.toml --example command

use osb_sdk::models::{OsbEasing, StoryboardCommandKind};
use osb_sdk::osb_client::{Command, CommandScalarCreateOptions};
use osb_sdk::storyboarding::commands;
use serde_json::json;

fn main() -> Result<(), Box<dyn std::error::Error>> {
    // A `(time, value)` tuple makes an instant command; struct update sets the rest.
    let commands_input = vec![
        Command::create_fade(CommandScalarCreateOptions {
            end_time: Some(100.0),
            end: Some(1.0),
            ..(0.0, 0.0).into()
        })?,
        Command::create_fade(CommandScalarCreateOptions {
            easing: Some(OsbEasing::OutQuad.into()),
            end_time: Some(300.0),
            end: Some(0.0),
            ..(200.0, 1.0).into()
        })?,
    ];

    let instant_move_x = Command::create_move_x((0.0, 320.0))?;

    // `alignCommands` snaps command times to a beat divided into subdivisions.
    let align = commands::align_commands(commands_input.clone(), 500.0, 0.0, 4, 0.0)?;

    // Bake an easing into a command: it is split into `samples` linear steps that follow the curve.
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

    // `duplicateCommands` repeats the commands `count` times, each copy `offset` ms later.
    let duplicate = commands::duplicate_commands(commands_input.clone(), 1000.0, 2)?;

    // `filterCommands` keeps and `removeCommands` drops the commands of a kind inside a time
    // window.
    let filter = commands::filter_commands(
        commands_input.clone(),
        Some(StoryboardCommandKind::Fade),
        Some(0.0),
        Some(150.0),
    )?;

    // `flattenCommands` collapses the values to one (here their mean); `mapCommands` scales them;
    // `mergeCommands` joins neighbours that continue each other.
    let flatten = commands::flatten_commands(commands_input.clone(), None, "mean")?;
    let map = commands::map_commands(commands_input.clone(), 2.0, 0.0)?;
    let merge = commands::merge_commands(commands_input.clone(), 0.0)?;

    // `quantizeCommands` rounds times and values to steps; `randomizeCommands` replaces the values
    // with seeded random ones between min and max.
    let quantize = commands::quantize_commands(commands_input.clone(), 50.0, 0.1)?;
    let randomize = commands::randomize_commands(commands_input.clone(), 0.0, 1.0, 1)?;

    let remove = commands::remove_commands(
        commands_input.clone(),
        Some(StoryboardCommandKind::Fade),
        Some(0.0),
        Some(100.0),
    )?;

    // Time edits: reverse inside a window, scale by a factor, change the easing, shift by a delta
    // or split at a time.
    let reverse = commands::reverse_commands(commands_input.clone(), 0.0, 300.0)?;
    let scale = commands::scale_commands(commands_input.clone(), 2.0, 0.0)?;

    // Select the fade commands; most helpers below edit only these.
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
        "instantMoveX": instant_move_x,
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
