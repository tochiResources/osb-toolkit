#[allow(unused_imports)]
use super::*;

fn export_prepared(storyboard: &Storyboard, settings: &ExportSettings) -> Storyboard {
    let mut copy = storyboard.clone();
    if copy.has_active_spans() {
        copy.apply_in_out_points();
    }
    crate::optimize::compact_storyboard_holds(&mut copy);
    if settings.detect_loops {
        crate::optimize::detect_command_loops(&mut copy);
    }
    copy
}

/// The group comment osu! stable writes above each layer, in draw order.
const LAYER_COMMENTS: [&str; 5] = [
    "//Storyboard Layer 0 (Background)\n",
    "//Storyboard Layer 1 (Fail)\n",
    "//Storyboard Layer 2 (Pass)\n",
    "//Storyboard Layer 3 (Foreground)\n",
    "//Storyboard Layer 4 (Overlay)\n",
];

/// Exports a storyboard to `.osb` text with explicit writer settings, in the
/// layout osu! stable writes: `[Events]`, each layer's group comment followed
/// by its objects in draw order, then the sound samples.
pub fn export_osb_with_settings(storyboard: &Storyboard, settings: &ExportSettings) -> String {
    // Active spans (in/out points, texture switches) are cut on a copy.
    let storyboard = export_prepared(storyboard, settings);
    let formatter = Formatter::new(settings);
    let items = storyboard.resolved_export_items_cow();
    let total = items.len() as f64;
    let tracking = osb_core::progress::active();
    osb_core::progress::report("export", 0.0, Some(total));
    let mut groups: [String; 5] = Default::default();
    let mut samples = String::new();
    for (index, item) in items.into_iter().enumerate() {
        match item {
            crate::storyboarding::ResolvedExportItem::Sprite { layer, sprite } => {
                if tracking {
                    osb_core::progress::report_with_message(
                        "export",
                        (index + 1) as f64,
                        Some(total),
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
                let group = &mut groups[usize::from(layer.osb_id()).min(4)];
                export_sprite_into(group, layer.name(), sprite.as_ref(), &formatter);
            }
            crate::storyboarding::ResolvedExportItem::Sample { layer, sample } => {
                if tracking {
                    osb_core::progress::report_with_message(
                        "export",
                        (index + 1) as f64,
                        Some(total),
                        Some(format!(
                            "layer {} · sample \"{}\"",
                            layer.name(),
                            sample.path
                        )),
                    );
                }
                samples.push_str(&export_sample_text(layer.name(), sample, &formatter));
            }
        }
    }
    let size = groups.iter().map(String::len).sum::<usize>() + samples.len();
    let mut out = String::with_capacity(size + 256);
    out.push_str("[Events]\n//Background and Video events\n");
    for (comment, group) in LAYER_COMMENTS.iter().zip(&groups) {
        out.push_str(comment);
        out.push_str(group);
    }
    out.push_str("//Storyboard Sound Samples\n");
    out.push_str(&samples);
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
    let storyboard = export_prepared(storyboard, settings);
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
    // osu!'s shorthand: an empty end time when it equals the start, and one
    // value set when the end values equal the start values.
    let mut start_time = String::new();
    let mut end_time = String::new();
    formatter.push_time(&mut start_time, command.start_time);
    formatter.push_time(&mut end_time, command.end_time);
    out.push_str(&start_time);
    out.push(',');
    if end_time != start_time {
        out.push_str(&end_time);
    }
    if kind == CommandType::Parameter {
        out.push(',');
        out.push_str(parameter.unwrap_or_default());
        out.push('\n');
        return true;
    }
    let start = command_values(kind, &command.start_value, formatter);
    let end = command_values(kind, &command.end_value, formatter);
    out.push_str(&start);
    if end != start {
        out.push_str(&end);
    }
    out.push('\n');
    true
}

/// One value set of a command (`,x,y` for a move), as written to `.osb`.
fn command_values(kind: CommandType, value: &CommandValue, formatter: &Formatter<'_>) -> String {
    use std::fmt::Write;
    let mut out = String::new();
    match kind {
        CommandType::Move => {
            let value = value.as_vec2();
            for component in [value.x, value.y] {
                out.push(',');
                formatter.push_move(&mut out, component);
            }
        }
        CommandType::ScaleVec => {
            let value = value.as_vec2();
            for component in [value.x, value.y] {
                out.push(',');
                formatter.push_number(&mut out, component);
            }
        }
        CommandType::Color | CommandType::ColorHsb => {
            let color = value.as_color();
            let color = if kind == CommandType::ColorHsb {
                Color4::from_hsb(color.r, color.g, color.b, color.a)
            } else {
                color
            };
            for channel in [color.r, color.g, color.b] {
                let _ = write!(out, ",{}", channel_value(channel));
            }
        }
        _ => {
            out.push(',');
            formatter.push_number(&mut out, value.as_scalar());
        }
    }
    out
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
