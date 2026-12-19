#[allow(unused_imports)]
use super::*;

pub(super) fn diagnose_layer(layer: &Layer, layer_index: usize, out: &mut Vec<Diagnostic>) {
    let standard = matches!(
        layer.identifier(),
        "Background" | "Fail" | "Pass" | "Foreground" | "Overlay"
    );
    if !standard && layer.sprites().is_empty() && layer.samples().is_empty() {
        out.push(finding(
            DiagnosticCode::LayerEmpty,
            DiagnosticSeverity::Info,
            format!("layer {layer_index} ({}) is empty", layer.identifier()),
            Some(layer_index),
            None,
            None,
        ));
    }
    for (sprite_index, sprite) in layer.sprites().iter().enumerate() {
        if sprite.exclude {
            continue;
        }
        if sprite.texture_path.trim().is_empty() {
            out.push(finding(
                DiagnosticCode::SpriteEmptyTexture,
                DiagnosticSeverity::Error,
                format!("sprite {sprite_index} on layer {layer_index} has an empty texture path"),
                Some(layer_index),
                Some(sprite_index),
                None,
            ));
        }
        if sprite.has_scale_conflict() {
            out.push(finding(
                DiagnosticCode::CommandScaleConflict,
                DiagnosticSeverity::Warning,
                format!(
                    "sprite {sprite_index} on layer {layer_index} mixes Scale (S) and ScaleVec (V) commands, which conflict in osu!; exports write every S as V with equal axes"
                ),
                Some(layer_index),
                Some(sprite_index),
                None,
            ));
        }
        if sprite.has_move_conflict() {
            out.push(finding(
                DiagnosticCode::CommandMoveConflict,
                DiagnosticSeverity::Warning,
                format!(
                    "sprite {sprite_index} on layer {layer_index} mixes Move (M) and MoveX/MoveY (MX/MY) commands, which conflict in osu!; exports write every M as an MX and MY pair"
                ),
                Some(layer_index),
                Some(sprite_index),
                None,
            ));
        }
        if sprite.is_never_drawn() {
            out.push(finding(
                DiagnosticCode::SpriteInvisible,
                DiagnosticSeverity::Warning,
                format!(
                    "sprite {sprite_index} on layer {layer_index} is never drawn (always transparent, zero-scaled or additive black); its commands only cost load time"
                ),
                Some(layer_index),
                Some(sprite_index),
                None,
            ));
        }
        // Loop and trigger commands cost as much as top-level ones.
        let cost = sprite.command_cost();
        if cost > HIGH_COMMAND_COST {
            out.push(finding(
                DiagnosticCode::SpriteHighCommandCost,
                DiagnosticSeverity::Info,
                format!(
                    "sprite {sprite_index} on layer {layer_index} has a high command cost ({cost})"
                ),
                Some(layer_index),
                Some(sprite_index),
                None,
            ));
        }
        diagnose_timeline(sprite.commands(), layer_index, sprite_index, out);
        for loop_group in sprite.loops() {
            if loop_group.count <= 0 {
                out.push(finding(
                    DiagnosticCode::LoopInvalidCount,
                    DiagnosticSeverity::Error,
                    format!(
                        "sprite {sprite_index} on layer {layer_index} has a loop with count {}",
                        loop_group.count
                    ),
                    Some(layer_index),
                    Some(sprite_index),
                    Some(loop_group.start_time),
                ));
            }
            if loop_group.commands().values().all(Vec::is_empty) {
                out.push(finding(
                    DiagnosticCode::LoopEmpty,
                    DiagnosticSeverity::Warning,
                    format!("sprite {sprite_index} on layer {layer_index} has an empty loop"),
                    Some(layer_index),
                    Some(sprite_index),
                    Some(loop_group.start_time),
                ));
            }
            diagnose_timeline(loop_group.commands(), layer_index, sprite_index, out);
        }
        for trigger in sprite.triggers() {
            if trigger.end_time < trigger.start_time {
                out.push(finding(
                    DiagnosticCode::TriggerInvalidRange,
                    DiagnosticSeverity::Error,
                    format!("sprite {sprite_index} on layer {layer_index} has a trigger that ends before it starts"),
                    Some(layer_index),
                    Some(sprite_index),
                    Some(trigger.start_time),
                ));
            }
            if trigger.commands().values().all(Vec::is_empty) {
                out.push(finding(
                    DiagnosticCode::TriggerEmpty,
                    DiagnosticSeverity::Warning,
                    format!("sprite {sprite_index} on layer {layer_index} has an empty trigger"),
                    Some(layer_index),
                    Some(sprite_index),
                    Some(trigger.start_time),
                ));
            }
            diagnose_timeline(trigger.commands(), layer_index, sprite_index, out);
        }
    }
}

pub(super) fn diagnose_timeline(
    commands: &HashMap<CommandType, Vec<Command>>,
    layer: usize,
    sprite: usize,
    out: &mut Vec<Diagnostic>,
) {
    for (kind, list) in commands {
        if *kind == CommandType::Parameter {
            // `P` commands with different parameter kinds (`A`/`H`/`V`) are
            // independent channels and may legitimately overlap.
            for tag in [0u8, 1, 2] {
                let subset: Vec<Command> = list
                    .iter()
                    .copied()
                    .filter(|command| parameter_tag(&command.start_value) == tag)
                    .collect();
                diagnose_commands(*kind, &subset, layer, sprite, out);
            }
        } else {
            diagnose_commands(*kind, list, layer, sprite, out);
        }
    }
}

pub(super) fn parameter_tag(value: &CommandValue) -> u8 {
    match value {
        CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(_)) => 0,
        CommandValue::Parameter(ParameterTypeValue::FlipVertical(_)) => 1,
        CommandValue::Parameter(ParameterTypeValue::Additive(_)) => 2,
        _ => 3,
    }
}

pub(super) fn diagnose_commands(
    kind: CommandType,
    list: &[Command],
    layer: usize,
    sprite: usize,
    out: &mut Vec<Diagnostic>,
) {
    for command in list {
        if command.end_time < command.start_time {
            out.push(finding(
                DiagnosticCode::CommandInvalidRange,
                DiagnosticSeverity::Error,
                format!("{kind:?} command ends before it starts"),
                Some(layer),
                Some(sprite),
                Some(command.start_time),
            ));
        } else if command.start_time == command.end_time && command.start_value == command.end_value
        {
            out.push(finding(
                DiagnosticCode::CommandNoop,
                DiagnosticSeverity::Info,
                format!("{kind:?} command is a no-op (zero duration, unchanged value)"),
                Some(layer),
                Some(sprite),
                Some(command.start_time),
            ));
        }
        if command.end_time - command.start_time > SPLIT_RECOMMENDED_MS {
            out.push(finding(
                DiagnosticCode::CommandSplitRecommended,
                DiagnosticSeverity::Info,
                format!(
                    "{kind:?} command spans {} ms; consider splitting it",
                    command.end_time - command.start_time
                ),
                Some(layer),
                Some(sprite),
                Some(command.start_time),
            ));
        }
    }

    for (index, command) in list.iter().enumerate() {
        if list[index + 1..].contains(command) {
            out.push(finding(
                DiagnosticCode::CommandDuplicate,
                DiagnosticSeverity::Warning,
                format!("duplicate {kind:?} command"),
                Some(layer),
                Some(sprite),
                Some(command.start_time),
            ));
        }
    }

    let mut sorted: Vec<&Command> = list.iter().collect();
    sorted.sort_by(|a, b| {
        a.start_time
            .partial_cmp(&b.start_time)
            .unwrap_or(std::cmp::Ordering::Equal)
    });
    for (index, first) in sorted.iter().enumerate() {
        for second in sorted.iter().skip(index + 1) {
            if second.start_time >= first.end_time {
                break;
            }
            if *first != *second {
                out.push(finding(
                    DiagnosticCode::CommandOverlap,
                    DiagnosticSeverity::Warning,
                    format!("overlapping {kind:?} commands"),
                    Some(layer),
                    Some(sprite),
                    Some(second.start_time),
                ));
            }
        }
    }
}

/// Analyzes a beatmap, returning its findings.
pub fn diagnose_beatmap(beatmap: &Beatmap) -> Vec<Diagnostic> {
    let mut diagnostics = Vec::new();
    if beatmap.audio_filename.trim().is_empty() {
        diagnostics.push(finding(
            DiagnosticCode::OsuAudioMissing,
            DiagnosticSeverity::Warning,
            "the beatmap has no audio filename",
            None,
            None,
            None,
        ));
    }
    if beatmap.timing_points.is_empty() {
        diagnostics.push(finding(
            DiagnosticCode::OsuTimingNone,
            DiagnosticSeverity::Error,
            "the beatmap has no timing points",
            None,
            None,
            None,
        ));
    }
    if beatmap.hit_objects.is_empty() {
        diagnostics.push(finding(
            DiagnosticCode::OsuHitObjectsNone,
            DiagnosticSeverity::Warning,
            "the beatmap has no hit objects",
            None,
            None,
            None,
        ));
    }
    for (index, point) in beatmap.timing_points.iter().enumerate() {
        if point.timing_change && point.beat_duration <= 0.0 {
            diagnostics.push(finding(
                DiagnosticCode::OsuTimingInvalid,
                DiagnosticSeverity::Error,
                format!("timing point {index} has a non-positive beat duration"),
                None,
                None,
                Some(point.time),
            ));
        }
        if index > 0 && point.time <= beatmap.timing_points[index - 1].time {
            diagnostics.push(finding(
                DiagnosticCode::OsuTimingOverlap,
                DiagnosticSeverity::Warning,
                format!("timing point {index} is not after the previous timing point"),
                None,
                None,
                Some(point.time),
            ));
        }
    }
    for (index, object) in beatmap.hit_objects.iter().enumerate() {
        if !(0.0..=PLAYFIELD_WIDTH).contains(&object.position.x)
            || !(0.0..=PLAYFIELD_HEIGHT).contains(&object.position.y)
        {
            diagnostics.push(finding(
                DiagnosticCode::OsuHitObjectOffscreen,
                DiagnosticSeverity::Warning,
                format!("hit object {index} lies outside the osu! playfield"),
                None,
                None,
                Some(object.start_time),
            ));
        }
        if object.stack_height.abs() > MAX_STACK_HEIGHT {
            diagnostics.push(finding(
                DiagnosticCode::OsuStackingOverflow,
                DiagnosticSeverity::Info,
                format!(
                    "hit object {index} has an unusually large stack height ({})",
                    object.stack_height
                ),
                None,
                None,
                Some(object.start_time),
            ));
        }
    }
    diagnostics
}

/// Scans `.osb` text for lines that the importer cannot interpret.
pub fn diagnose_osb_text(text: &str) -> Vec<Diagnostic> {
    let mut diagnostics = Vec::new();
    let mut in_events = false;
    for (index, raw) in text.lines().enumerate() {
        let line = raw.trim();
        if line.is_empty() || line.starts_with("//") {
            continue;
        }
        if line.starts_with('[') && line.ends_with(']') {
            in_events = line.eq_ignore_ascii_case("[Events]");
            continue;
        }
        if !in_events {
            continue;
        }
        let first = line.split(',').next().unwrap_or("").trim();
        let known = matches!(
            first,
            "Sprite"
                | "Animation"
                | "Sample"
                | "F"
                | "S"
                | "V"
                | "R"
                | "M"
                | "MX"
                | "MY"
                | "C"
                | "P"
                | "T"
                | "L"
                | "Video"
                | "Break"
        ) || first.parse::<i64>().is_ok();
        if !known {
            diagnostics.push(finding(
                DiagnosticCode::OsbMalformedLine,
                DiagnosticSeverity::Warning,
                format!(
                    "line {} is not a recognised `.osb` event or command: {line}",
                    index + 1
                ),
                None,
                None,
                None,
            ));
        }
    }
    diagnostics
}
