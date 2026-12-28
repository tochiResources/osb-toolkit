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
    let mut out = String::with_capacity(1 << 16);
    out.push_str("osu file format v14\n\n[Events]\n");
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
                export_sprite_into(&mut out, layer.name(), sprite.as_ref(), &formatter);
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
                export_sprite_into(&mut out, layer.name(), sprite.as_ref(), &formatter);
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
    let mut out = String::new();
    export_sprite_into(&mut out, layer, sprite, formatter);
    out
}

/// Appends one sprite (and any splits its command-count threshold requires).
pub(super) fn export_sprite_into(
    out: &mut String,
    layer: &str,
    sprite: &OsbSprite,
    formatter: &Formatter<'_>,
) {
    // osu! drives `S`/`V` from one scale and `M`/`MX`/`MY` from one position:
    // fall back to per-axis commands (diagnosed as `osb.command.scale_conflict`
    // and `osb.command.move_conflict`).
    if sprite.has_axis_conflict() {
        let mut resolved = sprite.clone();
        resolved.resolve_axis_conflicts();
        return export_sprite_into(out, layer, &resolved, formatter);
    }
    let threshold = sprite.command_split_threshold;
    if formatter.settings.optimise_sprites && threshold > 0.0 {
        let top_level_count: usize = sprite.commands().values().map(Vec::len).sum();
        if top_level_count as f64 > threshold && is_sprite_fragmentable(sprite) {
            let segments = split_sprite_commands(sprite, threshold);
            if segments.len() > 1 {
                for segment in segments {
                    export_sprite_segment_into(out, layer, sprite, &segment, formatter);
                }
                return;
            }
        }
    }
    export_sprite_header(out, layer, sprite, None, formatter);
    export_commands(out, sprite.commands(), 1, formatter);
    for loop_group in sprite.loops() {
        export_loop(out, loop_group, formatter);
    }
    for trigger in sprite.triggers() {
        export_trigger(out, trigger, formatter);
    }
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

fn export_sprite_segment_into(
    out: &mut String,
    layer: &str,
    sprite: &OsbSprite,
    segment: &[(CommandType, Command)],
    formatter: &Formatter<'_>,
) {
    let start = segment
        .iter()
        .map(|(_, command)| command.start_time)
        .fold(f64::INFINITY, f64::min);
    let start = if start.is_finite() { Some(start) } else { None };
    export_sprite_header(out, layer, sprite, start, formatter);
    export_command_pairs(out, segment, 1, formatter);
}

pub(super) fn export_loop(out: &mut String, loop_group: &Loop, formatter: &Formatter<'_>) {
    out.push_str(" L,");
    formatter.push_time(out, loop_group.start_time);
    {
        use std::fmt::Write;
        let _ = writeln!(out, ",{}", loop_group.count);
    }
    export_commands(out, loop_group.commands(), 2, formatter);
}

pub(super) fn export_trigger(out: &mut String, trigger: &Trigger, formatter: &Formatter<'_>) {
    out.push_str(" T,");
    out.push_str(&trigger.trigger_name);
    out.push(',');
    formatter.push_time(out, trigger.start_time);
    out.push(',');
    formatter.push_time(out, trigger.end_time);
    {
        use std::fmt::Write;
        let _ = writeln!(out, ",{}", trigger.group);
    }
    export_commands(out, trigger.commands(), 2, formatter);
}

pub(super) fn export_commands(
    out: &mut String,
    commands: &HashMap<CommandType, Vec<Command>>,
    indent: usize,
    formatter: &Formatter<'_>,
) {
    for kind in EXPORT_ORDER {
        let Some(list) = commands.get(&kind) else {
            continue;
        };
        for command in list {
            write_expanded(out, kind, command, indent, formatter);
        }
    }
}

pub(super) fn export_command_pairs(
    out: &mut String,
    commands: &[(CommandType, Command)],
    indent: usize,
    formatter: &Formatter<'_>,
) {
    let mut ordered: Vec<&(CommandType, Command)> = commands.iter().collect();
    ordered.sort_by(|a, b| {
        kind_order(a.0)
            .cmp(&kind_order(b.0))
            .then(a.1.start_time.total_cmp(&b.1.start_time))
            .then(a.1.end_time.total_cmp(&b.1.end_time))
    });
    for (kind, command) in ordered {
        write_expanded(out, *kind, command, indent, formatter);
    }
}

/// Writes a command's lines, baking eases `.osb` cannot express first.
fn write_expanded(
    out: &mut String,
    kind: CommandType,
    command: &Command,
    indent: usize,
    formatter: &Formatter<'_>,
) {
    if crate::storyboarding::export_needs_expansion(command) {
        for expanded in crate::storyboarding::expand_command_for_export(
            command,
            crate::storyboarding::DEFAULT_EASING_STEP,
        ) {
            write_command_line(out, kind, &expanded, indent, formatter);
        }
    } else {
        write_command_line(out, kind, command, indent, formatter);
    }
}

/// Appends one command line (indented by `indent` spaces, ending in `\n`) and
/// returns whether the command has an `.osb` form.
fn write_command_line(
    out: &mut String,
    kind: CommandType,
    command: &Command,
    indent: usize,
    formatter: &Formatter<'_>,
) -> bool {
    let letter = match kind {
        CommandType::Move => "M",
        CommandType::MoveX => "MX",
        CommandType::MoveY => "MY",
        CommandType::Scale => "S",
        CommandType::ScaleVec => "V",
        CommandType::Rotate => "R",
        CommandType::Fade => "F",
        CommandType::Color | CommandType::ColorHsb => "C",
        CommandType::Parameter => "P",
        // The anchor channel is a runtime-only extension; it has no `.osb` form.
        CommandType::Anchor | CommandType::Loop | CommandType::Trigger => return false,
    };
    let parameter = if kind == CommandType::Parameter {
        match parameter_letter(&command.start_value) {
            Some(letter) => Some(letter),
            None => return false,
        }
    } else {
        None
    };
    let easing = if command.cubic_bezier.is_some() {
        0
    } else {
        command.easing.id()
    };
    for _ in 0..indent {
        out.push(' ');
    }
    {
        use std::fmt::Write;
        let _ = write!(out, "{letter},{easing},");
    }
    formatter.push_time(out, command.start_time);
    out.push(',');
    formatter.push_time(out, command.end_time);
    let number = |out: &mut String, value: f64| {
        out.push(',');
        formatter.push_number(out, value);
    };
    match kind {
        CommandType::Move => {
            let (start, end) = (command.start_value.as_vec2(), command.end_value.as_vec2());
            for value in [start.x, start.y, end.x, end.y] {
                out.push(',');
                formatter.push_move(out, value);
            }
        }
        CommandType::ScaleVec => {
            let (start, end) = (command.start_value.as_vec2(), command.end_value.as_vec2());
            for value in [start.x, start.y, end.x, end.y] {
                number(out, value);
            }
        }
        CommandType::Color | CommandType::ColorHsb => {
            let (start, end) = (command.start_value.as_color(), command.end_value.as_color());
            let (start, end) = if kind == CommandType::ColorHsb {
                (
                    Color4::from_hsb(start.r, start.g, start.b, start.a),
                    Color4::from_hsb(end.r, end.g, end.b, end.a),
                )
            } else {
                (start, end)
            };
            use std::fmt::Write;
            for value in [start.r, start.g, start.b, end.r, end.g, end.b] {
                let _ = write!(out, ",{}", channel_value(value));
            }
        }
        CommandType::Parameter => {
            out.push(',');
            out.push_str(parameter.unwrap_or_default());
        }
        _ => {
            number(out, command.start_value.as_scalar());
            number(out, command.end_value.as_scalar());
        }
    }
    out.push('\n');
    true
}

pub(super) fn parameter_letter(value: &CommandValue) -> Option<&'static str> {
    match value {
        CommandValue::Parameter(ParameterTypeValue::Additive(_)) => Some("A"),
        CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(_)) => Some("H"),
        CommandValue::Parameter(ParameterTypeValue::FlipVertical(_)) => Some("V"),
        _ => None,
    }
}

/// A 0..1 colour channel as its `.osb` 0..255 value.
fn channel_value(value: f64) -> i64 {
    (value.clamp(0.0, 1.0) * 255.0).round() as i64
}
