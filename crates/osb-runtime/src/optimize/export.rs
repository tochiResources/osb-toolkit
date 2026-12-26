#[allow(unused_imports)]
use super::*;

fn export_prepared(storyboard: &Storyboard, settings: &ExportSettings) -> Option<Storyboard> {
    if !storyboard.has_active_spans() && !settings.detect_loops {
        return None;
    }
    let mut copy = storyboard.clone();
    if copy.has_active_spans() {
        copy.apply_in_out_points();
    }
    if settings.detect_loops {
        crate::optimize::detect_command_loops(&mut copy);
    }
    Some(copy)
}

/// Exports a storyboard to `.osb` text with explicit writer settings.
pub fn export_osb_with_settings(storyboard: &Storyboard, settings: &ExportSettings) -> String {
    // Active spans (in/out points, texture switches) are cut on a copy.
    let applied = export_prepared(storyboard, settings);
    let storyboard = applied.as_ref().unwrap_or(storyboard);
    let formatter = Formatter::new(settings);
    let mut out = String::from("osu file format v14\n\n[Events]\n");
    let items = storyboard.resolved_export_items_cow();
    let total = items.len();
    let tracking = osb_core::progress::active();
    osb_core::progress::report("export", 0.0, Some(total as f64));
    for (index, item) in items.into_iter().enumerate() {
        match item {
            crate::storyboarding::ResolvedExportItem::Sprite { layer, sprite } => {
                if tracking {
                    osb_core::progress::report_with_message(
                        "export",
                        (index + 1) as f64,
                        Some(total as f64),
                        Some(format!(
                            "layer {} · {} \"{}\"",
                            layer.name(),
                            if sprite.animation.is_some() {
                                "animation"
                            } else {
                                "sprite"
                            },
                            sprite.texture_path
                        )),
                    );
                }
                out.push_str(&export_sprite_text(
                    layer.name(),
                    sprite.as_ref(),
                    &formatter,
                ));
            }
            crate::storyboarding::ResolvedExportItem::Sample { layer, sample } => {
                if tracking {
                    osb_core::progress::report_with_message(
                        "export",
                        (index + 1) as f64,
                        Some(total as f64),
                        Some(format!(
                            "layer {} · sample \"{}\"",
                            layer.name(),
                            sample.path
                        )),
                    );
                }
                out.push_str(&export_sample_text(layer.name(), sample, &formatter));
            }
        }
    }
    out
}

/// The storyboard's `[Events]` lines (no header), optionally only the objects on
/// `layers`: a difficulty's `.osu` holds its own layers while the global `.osb`
/// holds the rest.
pub fn export_osu_events(
    storyboard: &Storyboard,
    settings: &ExportSettings,
    layers: Option<&[OsbLayer]>,
) -> String {
    let applied = export_prepared(storyboard, settings);
    let storyboard = applied.as_ref().unwrap_or(storyboard);
    let formatter = Formatter::new(settings);
    let selected = |layer: &OsbLayer| layers.is_none_or(|layers| layers.contains(layer));
    let mut out = String::new();
    for item in storyboard.resolved_export_items_cow() {
        match item {
            crate::storyboarding::ResolvedExportItem::Sprite { layer, sprite }
                if selected(&layer) =>
            {
                out.push_str(&export_sprite_text(
                    layer.name(),
                    sprite.as_ref(),
                    &formatter,
                ));
            }
            crate::storyboarding::ResolvedExportItem::Sample { layer, sample }
                if selected(&layer) =>
            {
                out.push_str(&export_sample_text(layer.name(), sample, &formatter));
            }
            _ => {}
        }
    }
    out
}

/// Inserts storyboard event `lines` at the end of the `[Events]` section of an
/// `.osu` file, keeping every other line (backgrounds, videos, breaks, other
/// sections) and the file's line endings. Adds the section when it is missing.
pub fn inject_osu_events(osu: &str, lines: &str) -> String {
    let body: Vec<&str> = lines
        .lines()
        .filter(|line| !line.trim().is_empty())
        .collect();
    if body.is_empty() {
        return osu.to_string();
    }
    let eol = if osu.contains("\r\n") { "\r\n" } else { "\n" };
    let rows: Vec<&str> = osu
        .split('\n')
        .map(|row| row.trim_end_matches('\r'))
        .collect();
    let Some(header) = rows.iter().position(|row| row.trim() == "[Events]") else {
        let trimmed = osu.trim_end();
        let prefix = if trimmed.is_empty() {
            String::new()
        } else {
            format!("{trimmed}{eol}{eol}")
        };
        return format!("{prefix}[Events]{eol}{}{eol}", body.join(eol));
    };
    let mut end = header + 1;
    while end < rows.len() && !rows[end].trim_start().starts_with('[') {
        end += 1;
    }
    // Keep the section's trailing blank lines after the inserted events.
    let mut insert = end;
    while insert > header + 1 && rows[insert - 1].trim().is_empty() {
        insert -= 1;
    }
    let mut out: Vec<&str> = Vec::with_capacity(rows.len() + body.len());
    out.extend_from_slice(&rows[..insert]);
    out.extend_from_slice(&body);
    out.extend_from_slice(&rows[insert..]);
    out.join(eol)
}

/// Exports a storyboard to `.osb` text (a lossless round-trip of the model).
pub fn export_osb(storyboard: &Storyboard) -> String {
    export_osb_with_settings(storyboard, &ExportSettings::default())
}

/// Exports one sprite (and any splits required by its command-count threshold)
/// to `.osb` text lines.
pub fn export_sprite_osb(layer: &str, sprite: &OsbSprite, settings: &ExportSettings) -> String {
    let formatter = Formatter::new(settings);
    export_sprite_text(layer, sprite, &formatter)
}

/// Exports one sample to its `.osb` text line.
pub fn export_sample_osb(
    layer: &str,
    sample: &crate::storyboarding::OsbSample,
    settings: &ExportSettings,
) -> String {
    let formatter = Formatter::new(settings);
    export_sample_text(layer, sample, &formatter)
}

pub(super) fn export_sample_text(
    layer: &str,
    sample: &crate::storyboarding::OsbSample,
    formatter: &Formatter<'_>,
) -> String {
    format!(
        "Sample,{},{},\"{}\",{}\n",
        formatter.time(sample.time),
        layer,
        sample.path,
        formatter.number(sample.volume)
    )
}

pub(super) fn export_sprite_text(
    layer: &str,
    sprite: &OsbSprite,
    formatter: &Formatter<'_>,
) -> String {
    // osu! drives `S`/`V` from one scale and `M`/`MX`/`MY` from one position:
    // fall back to per-axis commands (diagnosed as `osb.command.scale_conflict`
    // and `osb.command.move_conflict`).
    if sprite.has_axis_conflict() {
        let mut resolved = sprite.clone();
        resolved.resolve_axis_conflicts();
        return export_sprite_text(layer, &resolved, formatter);
    }
    let threshold = sprite.command_split_threshold;
    let top_level_count: usize = sprite.commands().values().map(Vec::len).sum();
    if formatter.settings.optimise_sprites
        && threshold > 0.0
        && top_level_count as f64 > threshold
        && is_sprite_fragmentable(sprite)
    {
        let segments = split_sprite_commands(sprite, threshold);
        if segments.len() > 1 {
            let mut out = String::new();
            for segment in segments {
                out.push_str(&export_sprite_segment(layer, sprite, &segment, formatter));
            }
            return out;
        }
    }
    let mut out = String::new();
    export_sprite_header(&mut out, layer, sprite, None, formatter);
    export_commands(&mut out, sprite.commands(), 1, formatter);
    for loop_group in sprite.loops() {
        export_loop(&mut out, loop_group, formatter);
    }
    for trigger in sprite.triggers() {
        export_trigger(&mut out, trigger, formatter);
    }
    out
}

pub(super) fn animation_frame_path(texture_path: &str, frame: i32) -> String {
    match texture_path.rfind('.') {
        Some(index) => format!(
            "{}{}{}",
            &texture_path[..index],
            frame,
            &texture_path[index..]
        ),
        None => format!("{texture_path}{frame}"),
    }
}

pub(super) fn export_sprite_header(
    out: &mut String,
    layer: &str,
    sprite: &OsbSprite,
    animation_segment_start: Option<f64>,
    formatter: &Formatter<'_>,
) {
    let position = sprite.initial_position;
    let force_last_frame = sprite.animation.is_some_and(|animation| {
        animation.loop_type == crate::storyboarding::OsbLoopType::LoopOnce
            && animation_segment_start
                .is_some_and(|start| sprite.animation_end_time().is_some_and(|end| start >= end))
    });
    match sprite.animation {
        Some(animation) if !force_last_frame => out.push_str(&format!(
            "Animation,{},{},\"{}\",{},{},{},{},{}\n",
            layer,
            sprite.origin.name(),
            sprite.texture_path,
            formatter.number(position.x),
            formatter.number(position.y),
            animation.frame_count,
            formatter.number(animation.frame_delay),
            animation.loop_type.name(),
        )),
        Some(animation) => out.push_str(&format!(
            "Sprite,{},{},\"{}\",{},{}\n",
            layer,
            sprite.origin.name(),
            animation_frame_path(&sprite.texture_path, animation.frame_count - 1),
            formatter.number(position.x),
            formatter.number(position.y),
        )),
        None => out.push_str(&format!(
            "Sprite,{},{},\"{}\",{},{}\n",
            layer,
            sprite.origin.name(),
            sprite.texture_path,
            formatter.number(position.x),
            formatter.number(position.y),
        )),
    }
}

pub(super) fn export_sprite_segment(
    layer: &str,
    sprite: &OsbSprite,
    segment: &[(CommandType, Command)],
    formatter: &Formatter<'_>,
) -> String {
    let mut out = String::new();
    let start = segment
        .iter()
        .map(|(_, command)| command.start_time)
        .fold(f64::INFINITY, f64::min);
    let start = if start.is_finite() { Some(start) } else { None };
    export_sprite_header(&mut out, layer, sprite, start, formatter);
    export_command_pairs(&mut out, segment, 1, formatter);
    out
}

pub(super) fn export_loop(out: &mut String, loop_group: &Loop, formatter: &Formatter<'_>) {
    out.push_str(&format!(
        " L,{},{}\n",
        formatter.time(loop_group.start_time),
        loop_group.count
    ));
    export_commands(out, loop_group.commands(), 2, formatter);
}

pub(super) fn export_trigger(out: &mut String, trigger: &Trigger, formatter: &Formatter<'_>) {
    out.push_str(&format!(
        " T,{},{},{},{}\n",
        trigger.trigger_name,
        formatter.time(trigger.start_time),
        formatter.time(trigger.end_time),
        trigger.group
    ));
    export_commands(out, trigger.commands(), 2, formatter);
}

pub(super) fn export_commands(
    out: &mut String,
    commands: &HashMap<CommandType, Vec<Command>>,
    indent: usize,
    formatter: &Formatter<'_>,
) {
    let pad = " ".repeat(indent);
    for kind in EXPORT_ORDER {
        let Some(list) = commands.get(&kind) else {
            continue;
        };
        for command in list {
            for expanded in crate::storyboarding::expand_command_for_export(
                command,
                crate::storyboarding::DEFAULT_EASING_STEP,
            ) {
                if let Some(line) = command_line(kind, &expanded, formatter) {
                    out.push_str(&pad);
                    out.push_str(&line);
                    out.push('\n');
                }
            }
        }
    }
}

pub(super) fn export_command_pairs(
    out: &mut String,
    commands: &[(CommandType, Command)],
    indent: usize,
    formatter: &Formatter<'_>,
) {
    let pad = " ".repeat(indent);
    let mut ordered: Vec<&(CommandType, Command)> = commands.iter().collect();
    ordered.sort_by(|a, b| {
        kind_order(a.0)
            .cmp(&kind_order(b.0))
            .then(a.1.start_time.total_cmp(&b.1.start_time))
            .then(a.1.end_time.total_cmp(&b.1.end_time))
    });
    for (kind, command) in ordered {
        for expanded in crate::storyboarding::expand_command_for_export(
            command,
            crate::storyboarding::DEFAULT_EASING_STEP,
        ) {
            if let Some(line) = command_line(*kind, &expanded, formatter) {
                out.push_str(&pad);
                out.push_str(&line);
                out.push('\n');
            }
        }
    }
}

pub(super) fn command_line(
    kind: CommandType,
    command: &Command,
    formatter: &Formatter<'_>,
) -> Option<String> {
    let easing = if command.cubic_bezier.is_some() {
        0
    } else {
        command.easing.id()
    };
    let start = formatter.time(command.start_time);
    let end = formatter.time(command.end_time);
    let start_scalar = formatter.number(command.start_value.as_scalar());
    let end_scalar = formatter.number(command.end_value.as_scalar());
    let start_vec = command.start_value.as_vec2();
    let end_vec = command.end_value.as_vec2();
    let start_color = command.start_value.as_color();
    let end_color = command.end_value.as_color();
    let line = match kind {
        CommandType::Move => format!(
            "M,{easing},{start},{end},{},{},{},{}",
            formatter.move_coordinate(start_vec.x),
            formatter.move_coordinate(start_vec.y),
            formatter.move_coordinate(end_vec.x),
            formatter.move_coordinate(end_vec.y)
        ),
        CommandType::MoveX => format!("MX,{easing},{start},{end},{start_scalar},{end_scalar}"),
        CommandType::MoveY => format!("MY,{easing},{start},{end},{start_scalar},{end_scalar}"),
        CommandType::Scale => format!("S,{easing},{start},{end},{start_scalar},{end_scalar}"),
        CommandType::ScaleVec => format!(
            "V,{easing},{start},{end},{},{},{},{}",
            formatter.number(start_vec.x),
            formatter.number(start_vec.y),
            formatter.number(end_vec.x),
            formatter.number(end_vec.y)
        ),
        CommandType::Rotate => format!("R,{easing},{start},{end},{start_scalar},{end_scalar}"),
        CommandType::Fade => format!("F,{easing},{start},{end},{start_scalar},{end_scalar}"),
        CommandType::Color | CommandType::ColorHsb => {
            let (start_color, end_color) = if kind == CommandType::ColorHsb {
                (
                    Color4::from_hsb(start_color.r, start_color.g, start_color.b, start_color.a),
                    Color4::from_hsb(end_color.r, end_color.g, end_color.b, end_color.a),
                )
            } else {
                (start_color, end_color)
            };
            format!(
                "C,{easing},{start},{end},{},{},{},{},{},{}",
                channel(start_color.r),
                channel(start_color.g),
                channel(start_color.b),
                channel(end_color.r),
                channel(end_color.g),
                channel(end_color.b)
            )
        }
        CommandType::Parameter => {
            let letter = parameter_letter(&command.start_value)?;
            format!("P,{easing},{start},{end},{letter}")
        }
        // The anchor channel is a runtime-only extension; it has no `.osb` form.
        CommandType::Anchor | CommandType::Loop | CommandType::Trigger => return None,
    };
    Some(line)
}

pub(super) fn parameter_letter(value: &CommandValue) -> Option<&'static str> {
    match value {
        CommandValue::Parameter(ParameterTypeValue::Additive(_)) => Some("A"),
        CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(_)) => Some("H"),
        CommandValue::Parameter(ParameterTypeValue::FlipVertical(_)) => Some("V"),
        _ => None,
    }
}

pub(super) fn channel(value: f64) -> String {
    format!("{}", (value.clamp(0.0, 1.0) * 255.0).round() as i64)
}
