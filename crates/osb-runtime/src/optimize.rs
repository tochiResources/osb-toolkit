//! Storyboard optimization.
//!
//! Operates on the runtime storyboard model with fine-grained options:
//! **redundant (no-op) command removal**, **de-duplication**, **adjacent
//! merging** (when a command's end matches the next command's start, value and
//! easing) and **command splitting** (into `split_threshold`-millisecond
//! pieces). Also provides a lossless `.osb` **exporter** so optimized
//! storyboards round-trip back to `.osb` text.

use std::cmp::Ordering;
use std::collections::HashMap;

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::animations::OsbEasing;
use crate::math::Color4;
use crate::storyboarding::{
    Command, CommandType, CommandValue, ExportItemOwned, Loop, OsbLayer, OsbSprite,
    ParameterTypeValue, Storyboard, Trigger,
};

/// The knobs controlling an optimization pass.
#[derive(Debug, Clone, Copy, PartialEq, Default)]
pub struct OptimizeOptions {
    /// Remove zero-duration commands whose value does not change.
    pub remove_redundant: bool,
    /// Remove commands identical to an earlier command of the same type.
    pub deduplicate: bool,
    /// Merge a command with the next when they are continuous.
    pub merge_adjacent: bool,
    /// Split commands longer than this many milliseconds (into linear pieces).
    pub split_threshold: Option<f64>,
    /// Expand loop groups into repeated top-level commands and remove the loops.
    pub flatten_loops: bool,
    /// Expand trigger groups into top-level commands and remove the triggers.
    pub flatten_triggers: bool,
    /// Remove sprites identical to an earlier sprite on the same layer.
    pub deduplicate_sprites: bool,
    /// Stable-sort each layer's sprites by their earliest command time.
    pub sort_sprites: bool,
    /// Remove sprites that are never drawn (see [`OsbSprite::is_never_drawn`]).
    pub remove_invisible_sprites: bool,
}

/// The effect of an optimization pass.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OptimizeStats {
    /// The command count before optimizing.
    pub commands_before: usize,
    /// The command count after optimizing.
    pub commands_after: usize,
    /// Commands removed as redundant.
    pub removed: usize,
    /// Commands removed as duplicates.
    pub deduplicated: usize,
    /// Commands merged into a neighbour.
    pub merged: usize,
    /// Extra commands introduced by splitting.
    pub split: usize,
    /// Loop groups flattened into top-level commands.
    pub loops_flattened: usize,
    /// Trigger groups flattened into top-level commands.
    pub triggers_flattened: usize,
    /// Sprites removed as duplicates.
    pub sprites_deduplicated: usize,
    /// Sprites reordered by their earliest command time.
    pub sprites_sorted: usize,
    /// Sprites removed because they are never drawn.
    pub sprites_invisible: usize,
}

/// Optimizes every command timeline in `storyboard`, returning the stats.
pub fn optimize_storyboard(
    storyboard: &mut Storyboard,
    options: &OptimizeOptions,
) -> OptimizeStats {
    let mut stats = OptimizeStats::default();
    storyboard.for_each_layer_mut(|_, layer| {
        for sprite in layer.sprites_mut() {
            optimize_map(sprite.commands_mut(), options, &mut stats);
            for loop_group in sprite.loops_mut() {
                optimize_map(loop_group.commands_mut(), options, &mut stats);
            }
            for trigger in sprite.triggers_mut() {
                optimize_map(trigger.commands_mut(), options, &mut stats);
            }
            if options.flatten_loops {
                let loops = sprite.take_loops();
                for group in loops {
                    flatten_loop(sprite, &group, &mut stats);
                }
            }
            if options.flatten_triggers {
                let triggers = sprite.take_triggers();
                for trigger in triggers {
                    flatten_trigger(sprite, &trigger, &mut stats);
                }
            }
        }
        if options.remove_invisible_sprites {
            let sprites = layer.take_sprites();
            let before = sprites.len();
            let kept: Vec<OsbSprite> = sprites
                .into_iter()
                .filter(|sprite| !sprite.is_never_drawn())
                .collect();
            stats.sprites_invisible += before - kept.len();
            layer.replace_sprites(kept);
        }
        if options.deduplicate_sprites {
            let mut kept: Vec<OsbSprite> = Vec::new();
            for sprite in layer.take_sprites() {
                if kept.contains(&sprite) {
                    stats.sprites_deduplicated += 1;
                } else {
                    kept.push(sprite);
                }
            }
            layer.replace_sprites(kept);
        }
        if options.sort_sprites {
            let mut sprites = layer.take_sprites();
            sprites.sort_by(|a, b| sprite_start(a).total_cmp(&sprite_start(b)));
            stats.sprites_sorted = sprites.len();
            layer.replace_sprites(sprites);
        }
    });
    stats
}

fn sprite_start(sprite: &OsbSprite) -> f64 {
    let mut start = f64::INFINITY;
    for commands in sprite.commands().values() {
        for command in commands {
            start = start.min(command.start_time);
        }
    }
    for group in sprite.loops() {
        start = start.min(group.start_time);
    }
    for trigger in sprite.triggers() {
        start = start.min(trigger.start_time);
    }
    if start.is_finite() {
        start
    } else {
        0.0
    }
}

/// Expands one trigger group into top-level commands (dropping the trigger
/// condition).
fn flatten_trigger(sprite: &mut OsbSprite, trigger: &Trigger, stats: &mut OptimizeStats) {
    for (kind, commands) in trigger.commands() {
        for command in commands {
            sprite
                .commands_mut()
                .entry(*kind)
                .or_default()
                .push(*command);
            stats.commands_before += 1;
            stats.commands_after += 1;
        }
    }
    stats.triggers_flattened += 1;
}

/// Expands one loop group into repeated absolute-time commands.
fn flatten_loop(sprite: &mut OsbSprite, group: &Loop, stats: &mut OptimizeStats) {
    let span = group.iteration_span();
    if group.count <= 0 || !span.is_finite() || span <= 0.0 {
        return;
    }
    for iteration in 0..group.count {
        let offset = group.start_time + span * iteration as f64;
        for (kind, commands) in group.commands() {
            for command in commands {
                let mut shifted = *command;
                shifted.start_time += offset;
                shifted.end_time += offset;
                sprite
                    .commands_mut()
                    .entry(*kind)
                    .or_default()
                    .push(shifted);
                stats.commands_before += 1;
                stats.commands_after += 1;
            }
        }
    }
    stats.loops_flattened += 1;
}

fn optimize_map(
    map: &mut HashMap<CommandType, Vec<Command>>,
    options: &OptimizeOptions,
    stats: &mut OptimizeStats,
) {
    for commands in map.values_mut() {
        stats.commands_before += commands.len();
        commands.sort_by(|a, b| {
            a.start_time
                .partial_cmp(&b.start_time)
                .unwrap_or(Ordering::Equal)
        });

        let mut result: Vec<Command> = Vec::with_capacity(commands.len());
        for command in commands.drain(..) {
            if options.remove_redundant && is_redundant(&command) {
                stats.removed += 1;
                continue;
            }
            if options.deduplicate && result.contains(&command) {
                stats.deduplicated += 1;
                continue;
            }
            if options.merge_adjacent {
                if let Some(last) = result.last_mut() {
                    if can_merge(last, &command) {
                        last.end_time = command.end_time;
                        last.end_value = command.end_value;
                        stats.merged += 1;
                        continue;
                    }
                }
            }
            result.push(command);
        }

        if let Some(threshold) = options.split_threshold {
            let mut split: Vec<Command> = Vec::with_capacity(result.len());
            for command in result {
                let pieces = split_command(&command, threshold);
                if pieces.len() > 1 {
                    stats.split += pieces.len() - 1;
                }
                split.extend(pieces);
            }
            result = split;
        }

        stats.commands_after += result.len();
        *commands = result;
    }
}

fn is_redundant(command: &Command) -> bool {
    command.start_time == command.end_time && command.start_value == command.end_value
}

/// Merges adjacent commands of the same kind that are continuous in time and
/// value (within `tolerance`) into one span.
///
/// This is the single implementation shared by the optimization pass and the
/// `mergeCommands` storyboarding helper.
pub fn merge_commands(
    commands: &[(CommandType, Command)],
    tolerance: f64,
) -> Vec<(CommandType, Command)> {
    let mut source: Vec<(CommandType, Command)> = commands.to_vec();
    source.sort_by(|a, b| {
        a.1.start_time
            .total_cmp(&b.1.start_time)
            .then(a.1.end_time.total_cmp(&b.1.end_time))
    });
    let mut out: Vec<(CommandType, Command)> = Vec::new();
    for (kind, command) in source {
        if let Some((last_kind, last)) = out.last_mut() {
            let touching = (last.end_time - command.start_time).abs() <= tolerance;
            let continuous = values_close(&last.end_value, &command.start_value, tolerance);
            // Merging two commands into one linear span is only safe for linear
            // (non-eased) segments; merging eased segments changes their curve.
            let linear = last.easing == OsbEasing::None
                && last.cubic_bezier.is_none()
                && command.easing == OsbEasing::None
                && command.cubic_bezier.is_none();
            if *last_kind == kind && touching && continuous && linear {
                last.end_time = command.end_time;
                last.end_value = command.end_value;
                continue;
            }
        }
        out.push((kind, command));
    }
    out
}

fn values_close(a: &CommandValue, b: &CommandValue, tolerance: f64) -> bool {
    match (a, b) {
        (CommandValue::Scalar(x), CommandValue::Scalar(y)) => (x - y).abs() <= tolerance,
        (CommandValue::Vector2(x), CommandValue::Vector2(y)) => x.distance(*y) <= tolerance,
        (CommandValue::Color(x), CommandValue::Color(y)) => {
            (x.r - y.r)
                .abs()
                .max((x.g - y.g).abs())
                .max((x.b - y.b).abs())
                <= tolerance
        }
        (CommandValue::Parameter(x), CommandValue::Parameter(y)) => {
            matches!(
                (x, y),
                (
                    ParameterTypeValue::FlipHorizontal(_),
                    ParameterTypeValue::FlipHorizontal(_)
                ) | (
                    ParameterTypeValue::FlipVertical(_),
                    ParameterTypeValue::FlipVertical(_)
                ) | (
                    ParameterTypeValue::Additive(_),
                    ParameterTypeValue::Additive(_)
                )
            ) && (x.value() - y.value()).abs() <= tolerance
        }
        _ => false,
    }
}

fn can_merge(first: &Command, second: &Command) -> bool {
    // Only linear spans can be merged without changing the easing shape.
    first.easing == OsbEasing::None
        && first.cubic_bezier.is_none()
        && second.easing == OsbEasing::None
        && second.cubic_bezier.is_none()
        && first.end_time == second.start_time
        && first.end_value == second.start_value
        && first.end_time >= first.start_time
        && second.end_time >= second.start_time
}

fn split_command(command: &Command, threshold: f64) -> Vec<Command> {
    let duration = command.end_time - command.start_time;
    if threshold <= 0.0 || duration <= threshold {
        return vec![*command];
    }
    let pieces = (duration / threshold).ceil() as usize;
    let step = duration / pieces as f64;
    (0..pieces)
        .map(|index| {
            let start = command.start_time + step * index as f64;
            let end = command.start_time + step * (index + 1) as f64;
            Command {
                start_time: start,
                end_time: end,
                easing: OsbEasing::None,
                easing_intensity: 1.0,
                cubic_bezier: command.cubic_bezier,
                start_value: command.value_at(start),
                end_value: command.value_at(end),
            }
        })
        .collect()
}

/// Writer/export controls for `.osb` text output.
///
/// The defaults preserve the historical lossless exporter output (float moves
/// and times, no rounding, shortest number formatting) while enabling
/// per-sprite command-count splitting when a sprite sets
/// `command_split_threshold`.
#[derive(Debug, Clone, PartialEq)]
pub struct ExportSettings {
    /// Emit move coordinates as floating-point values (`false` rounds them to
    /// integers).
    pub use_float_for_move: bool,
    /// Emit command/sample times as floating-point values (`false` truncates
    /// them to whole milliseconds).
    pub use_float_for_time: bool,
    /// Split sprites whose command count exceeds `command_split_threshold`.
    pub optimise_sprites: bool,
    /// Maximum decimal places for formatted numbers (including trimmed zeros).
    pub number_precision: Option<u32>,
    /// Optional number format pattern (`F2` or `0.###`-style) overriding
    /// `number_precision`.
    pub number_format: Option<String>,
}

impl ExportSettings {
    /// Default export settings: float moves/times, sprite optimisation enabled,
    /// full-precision number formatting.
    pub fn lossless() -> Self {
        ExportSettings {
            use_float_for_move: true,
            use_float_for_time: true,
            optimise_sprites: true,
            number_precision: None,
            number_format: None,
        }
    }
}

impl Default for ExportSettings {
    fn default() -> Self {
        ExportSettings::lossless()
    }
}

/// The order command types are emitted in when exporting.
const EXPORT_ORDER: [CommandType; 10] = [
    CommandType::Move,
    CommandType::MoveX,
    CommandType::MoveY,
    CommandType::Scale,
    CommandType::ScaleVec,
    CommandType::Rotate,
    CommandType::Fade,
    CommandType::Color,
    CommandType::ColorHsb,
    CommandType::Parameter,
];

fn kind_order(kind: CommandType) -> usize {
    EXPORT_ORDER
        .iter()
        .position(|candidate| *candidate == kind)
        .unwrap_or(EXPORT_ORDER.len())
}

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
enum NumberStyle {
    General,
    Fixed(u32),
    Trimmed(u32),
}

fn number_style(settings: &ExportSettings) -> NumberStyle {
    if let Some(format) = &settings.number_format {
        let format = format.trim();
        if let Some(rest) = format
            .strip_prefix('F')
            .or_else(|| format.strip_prefix('f'))
        {
            if let Ok(decimals) = rest.parse::<u32>() {
                return NumberStyle::Fixed(decimals);
            }
        }
        if let Some(dot) = format.find('.') {
            let decimals: String = format[dot + 1..]
                .chars()
                .take_while(|c| *c == '0' || *c == '#')
                .collect();
            if !decimals.is_empty() && decimals.len() == format[dot + 1..].len() {
                let digits = decimals.len() as u32;
                if decimals.contains('#') {
                    return NumberStyle::Trimmed(digits);
                }
                return NumberStyle::Fixed(digits);
            }
        } else if format == "0" {
            return NumberStyle::Fixed(0);
        }
    }
    settings
        .number_precision
        .map(NumberStyle::Trimmed)
        .unwrap_or(NumberStyle::General)
}

fn format_number(value: f64, style: NumberStyle) -> String {
    match style {
        NumberStyle::General => {
            if value == value.trunc() && value.abs() < 1e15 {
                format!("{}", value as i64)
            } else {
                format!("{value}")
            }
        }
        NumberStyle::Fixed(decimals) => {
            let text = format!("{value:.*}", decimals as usize);
            if text == "-0" || text.starts_with("-0.") && text[3..].chars().all(|c| c == '0') {
                text.trim_start_matches('-').to_string()
            } else {
                text
            }
        }
        NumberStyle::Trimmed(decimals) => {
            let text = format!("{value:.*}", decimals as usize);
            let trimmed = if text.contains('.') {
                text.trim_end_matches('0').trim_end_matches('.')
            } else {
                text.as_str()
            };
            if trimmed == "-0" || trimmed.is_empty() {
                "0".to_string()
            } else {
                trimmed.to_string()
            }
        }
    }
}

struct Formatter<'a> {
    settings: &'a ExportSettings,
    style: NumberStyle,
}

impl<'a> Formatter<'a> {
    fn new(settings: &'a ExportSettings) -> Self {
        Formatter {
            settings,
            style: number_style(settings),
        }
    }

    fn number(&self, value: f64) -> String {
        format_number(value, self.style)
    }

    fn time(&self, value: f64) -> String {
        if self.settings.use_float_for_time {
            self.number(value)
        } else {
            format!("{}", value as i64)
        }
    }

    fn move_coordinate(&self, value: f64) -> String {
        if self.settings.use_float_for_move {
            self.number(value)
        } else {
            format!("{}", value.round() as i64)
        }
    }
}

/// Exports a storyboard to `.osb` text with explicit writer settings.
pub fn export_osb_with_settings(storyboard: &Storyboard, settings: &ExportSettings) -> String {
    // Active spans (in/out points, texture switches) are cut on a copy.
    let applied;
    let storyboard = if storyboard.has_active_spans() {
        let mut copy = storyboard.clone();
        copy.apply_in_out_points();
        applied = copy;
        &applied
    } else {
        storyboard
    };
    let formatter = Formatter::new(settings);
    let mut out = String::from("osu file format v14\n\n[Events]\n");
    for item in storyboard.resolved_export_items() {
        match item {
            ExportItemOwned::Sprite { layer, sprite } => {
                out.push_str(&export_sprite_text(
                    layer.name(),
                    sprite.as_ref(),
                    &formatter,
                ));
            }
            ExportItemOwned::Sample { layer, sample } => {
                out.push_str(&export_sample_text(layer.name(), &sample, &formatter));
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
    let formatter = Formatter::new(settings);
    let selected = |layer: &OsbLayer| layers.is_none_or(|layers| layers.contains(layer));
    let mut out = String::new();
    for item in storyboard.resolved_export_items() {
        match item {
            ExportItemOwned::Sprite { layer, sprite } if selected(&layer) => {
                out.push_str(&export_sprite_text(
                    layer.name(),
                    sprite.as_ref(),
                    &formatter,
                ));
            }
            ExportItemOwned::Sample { layer, sample } if selected(&layer) => {
                out.push_str(&export_sample_text(layer.name(), &sample, &formatter));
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

fn export_sample_text(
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

fn export_sprite_text(layer: &str, sprite: &OsbSprite, formatter: &Formatter<'_>) -> String {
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

fn animation_frame_path(texture_path: &str, frame: i32) -> String {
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

fn export_sprite_header(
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

fn export_sprite_segment(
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

fn export_loop(out: &mut String, loop_group: &Loop, formatter: &Formatter<'_>) {
    out.push_str(&format!(
        " L,{},{}\n",
        formatter.time(loop_group.start_time),
        loop_group.count
    ));
    export_commands(out, loop_group.commands(), 2, formatter);
}

fn export_trigger(out: &mut String, trigger: &Trigger, formatter: &Formatter<'_>) {
    out.push_str(&format!(
        " T,{},{},{},{}\n",
        trigger.trigger_name,
        formatter.time(trigger.start_time),
        formatter.time(trigger.end_time),
        trigger.group
    ));
    export_commands(out, trigger.commands(), 2, formatter);
}

fn export_commands(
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
            if let Some(line) = command_line(kind, command, formatter) {
                out.push_str(&pad);
                out.push_str(&line);
                out.push('\n');
            }
        }
    }
}

fn export_command_pairs(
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
        if let Some(line) = command_line(*kind, command, formatter) {
            out.push_str(&pad);
            out.push_str(&line);
            out.push('\n');
        }
    }
}

fn command_line(kind: CommandType, command: &Command, formatter: &Formatter<'_>) -> Option<String> {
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

fn parameter_letter(value: &CommandValue) -> Option<&'static str> {
    match value {
        CommandValue::Parameter(ParameterTypeValue::Additive(_)) => Some("A"),
        CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(_)) => Some("H"),
        CommandValue::Parameter(ParameterTypeValue::FlipVertical(_)) => Some("V"),
        _ => None,
    }
}

fn channel(value: f64) -> String {
    format!("{}", (value.clamp(0.0, 1.0) * 255.0).round() as i64)
}

fn is_sprite_fragmentable(sprite: &OsbSprite) -> bool {
    if !sprite.loops().is_empty() || !sprite.triggers().is_empty() {
        return false;
    }
    if sprite.has_overlapped_commands() {
        return false;
    }
    for (kind, commands) in sprite.commands() {
        for command in commands {
            if command.cubic_bezier.is_some() {
                return false;
            }
            if *kind == CommandType::Scale
                && (command.start_value.as_scalar() < 0.0 || command.end_value.as_scalar() < 0.0)
            {
                return false;
            }
        }
    }
    true
}

fn compare_commands(a: &(CommandType, Command), b: &(CommandType, Command)) -> std::cmp::Ordering {
    a.1.start_time
        .total_cmp(&b.1.start_time)
        .then(a.1.end_time.total_cmp(&b.1.end_time))
        .then(kind_order(a.0).cmp(&kind_order(b.0)))
}

fn sorted_sprite_commands(sprite: &OsbSprite) -> Vec<(CommandType, Command)> {
    let mut commands: Vec<(CommandType, Command)> = Vec::new();
    for kind in EXPORT_ORDER {
        if let Some(list) = sprite.commands().get(&kind) {
            commands.extend(list.iter().map(|command| (kind, *command)));
        }
    }
    commands.sort_by(compare_commands);
    commands
}

pub(crate) fn sprite_kind_value_at(
    commands: &HashMap<CommandType, Vec<Command>>,
    kind: CommandType,
    time: f64,
) -> Option<CommandValue> {
    let list = commands.get(&kind)?;
    let mut best: Option<&Command> = None;
    for command in list {
        if command.start_time <= time && command.end_time >= time {
            best = Some(command);
        }
    }
    if best.is_none() {
        for command in list {
            if command.start_time <= time
                && best.is_none_or(|current| command.start_time >= current.start_time)
            {
                best = Some(command);
            }
        }
    }
    best.map(|command| command.value_at(time))
}

fn split_sprite_commands(sprite: &OsbSprite, threshold: f64) -> Vec<Vec<(CommandType, Command)>> {
    let threshold = threshold.ceil().max(1.0) as usize;
    let original = sorted_sprite_commands(sprite);
    let mut active = original.clone();
    let kinds: Vec<CommandType> = EXPORT_ORDER
        .iter()
        .copied()
        .filter(|kind| sprite.commands().contains_key(kind))
        .collect();
    let mut segments = Vec::new();
    let mut guard = 0usize;
    while !active.is_empty() && guard < 10_000 {
        guard += 1;
        active.sort_by(compare_commands);
        let seg_start = active
            .iter()
            .map(|(_, command)| command.start_time)
            .fold(f64::INFINITY, f64::min);
        if !seg_start.is_finite() {
            break;
        }
        let max_end = active
            .iter()
            .map(|(_, command)| command.end_time)
            .fold(seg_start, f64::max);
        let count = active.len();
        let seg_end = if count <= threshold {
            max_end + 1.0
        } else {
            let cap = if count < threshold * 2 {
                count.div_ceil(2)
            } else {
                threshold
            };
            let by_start = active
                .get(cap.min(active.len() - 1))
                .map(|(_, command)| command.start_time)
                .filter(|time| *time > seg_start);
            match by_start.or_else(|| {
                active
                    .iter()
                    .map(|(_, command)| command.start_time)
                    .filter(|time| *time > seg_start)
                    .min_by(f64::total_cmp)
            }) {
                Some(cut) => cut,
                None => max_end + 1.0,
            }
        };
        let mut segment: Vec<(CommandType, Command)> = Vec::new();
        let mut next: Vec<(CommandType, Command)> = Vec::new();
        for (kind, command) in active.drain(..) {
            let include = command.start_time < seg_end
                || (command.start_time == seg_start && command.end_time == seg_start);
            if !include {
                next.push((kind, command));
                continue;
            }
            let start = command.start_time.max(seg_start);
            let end = command.end_time.min(seg_end);
            if end < start {
                continue;
            }
            let fragment = if (start - command.start_time).abs() < 1e-9
                && (end - command.end_time).abs() < 1e-9
            {
                command
            } else {
                Command {
                    start_time: start,
                    end_time: end,
                    easing: command.easing,
                    easing_intensity: command.easing_intensity,
                    cubic_bezier: command.cubic_bezier,
                    start_value: command.value_at(start),
                    end_value: command.value_at(end),
                }
            };
            segment.push((kind, fragment));
            if command.end_time > seg_end {
                next.push((
                    kind,
                    Command {
                        start_time: seg_end,
                        end_time: command.end_time,
                        easing: command.easing,
                        easing_intensity: command.easing_intensity,
                        cubic_bezier: command.cubic_bezier,
                        start_value: command.value_at(seg_end),
                        end_value: command.value_at(command.end_time),
                    },
                ));
            }
        }
        if segment.is_empty() {
            break;
        }
        // Carry the sprite's state at the segment start for every timeline.
        for kind in &kinds {
            if segment
                .iter()
                .any(|(other, command)| other == kind && command.start_time == seg_start)
            {
                continue;
            }
            if let Some(value) = sprite_kind_value_at(sprite.commands(), *kind, seg_start) {
                segment.push((
                    *kind,
                    Command::new(seg_start, seg_start, OsbEasing::None, value, value),
                ));
            }
        }
        segments.push(segment);
        active = next;
    }
    if segments.is_empty() {
        segments.push(original);
    }
    segments
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::math::Vec2;
    use crate::storyboarding::{OsbOrigin, Storyboard};

    fn storyboard() -> Storyboard {
        let mut storyboard = Storyboard::new();
        let sprite = storyboard
            .layer("Foreground")
            .create_sprite("sb/dot.png", OsbOrigin::Centre);
        sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
        sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None); // duplicate
        sprite.fade(200.0, 200.0, 1.0, 1.0, OsbEasing::None); // redundant no-op
        sprite.move_(
            100.0,
            200.0,
            Vec2::new(0.0, 0.0),
            Vec2::new(10.0, 0.0),
            OsbEasing::None,
        );
        sprite.move_(
            200.0,
            300.0,
            Vec2::new(10.0, 0.0),
            Vec2::new(20.0, 0.0),
            OsbEasing::None,
        );
        storyboard
    }

    #[test]
    fn removes_duplicates_and_redundant_commands() {
        let mut storyboard = storyboard();
        let stats = optimize_storyboard(
            &mut storyboard,
            &OptimizeOptions {
                remove_redundant: true,
                deduplicate: true,
                merge_adjacent: true,
                split_threshold: None,
                flatten_loops: false,
                ..Default::default()
            },
        );
        assert_eq!(stats.removed, 1);
        assert_eq!(stats.deduplicated, 1);
        assert_eq!(stats.merged, 1); // the two moves are continuous
        assert_eq!(stats.commands_after, 2);
    }

    #[test]
    fn splits_long_commands() {
        let mut storyboard = Storyboard::new();
        let sprite = storyboard
            .layer("Foreground")
            .create_sprite("sb/dot.png", OsbOrigin::Centre);
        sprite.move_(
            0.0,
            1000.0,
            Vec2::new(0.0, 0.0),
            Vec2::new(100.0, 0.0),
            OsbEasing::None,
        );
        let stats = optimize_storyboard(
            &mut storyboard,
            &OptimizeOptions {
                split_threshold: Some(250.0),
                ..Default::default()
            },
        );
        assert_eq!(stats.split, 3); // 1000ms -> 4 x 250ms
        assert_eq!(stats.commands_after, 4);
    }

    #[test]
    fn flattens_loop_groups_into_absolute_commands() {
        let mut storyboard = Storyboard::new();
        let sprite = storyboard
            .layer("Foreground")
            .create_sprite("sb/dot.png", OsbOrigin::Centre);
        sprite.start_loop_group(0.0, 2.0);
        sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
        sprite.end_group();
        let stats = optimize_storyboard(
            &mut storyboard,
            &OptimizeOptions {
                flatten_loops: true,
                ..OptimizeOptions::default()
            },
        );
        assert_eq!(stats.loops_flattened, 1);
        let layer = storyboard.layer("Foreground");
        let sprite = &layer.sprites()[0];
        assert!(sprite.loops().is_empty());
        let fades = sprite.commands().get(&CommandType::Fade).unwrap();
        assert_eq!(fades.len(), 2);
        assert_eq!(fades[1].start_time, 100.0);
        assert_eq!(fades[1].end_time, 200.0);
    }

    #[test]
    fn osb_export_round_trips() {
        let storyboard = storyboard();
        let text = export_osb(&storyboard);
        let mut reloaded = Storyboard::new();
        crate::storyboarding::import_osb(&mut reloaded, &text);

        let original = storyboard.sprite_count();
        assert_eq!(original, reloaded.sprite_count());
        let before = storyboard
            .layers()
            .flat_map(|layer| layer.sprites())
            .map(|sprite| sprite.commands().values().map(Vec::len).sum::<usize>())
            .sum::<usize>();
        let after = reloaded
            .layers()
            .flat_map(|layer| layer.sprites())
            .map(|sprite| sprite.commands().values().map(Vec::len).sum::<usize>())
            .sum::<usize>();
        assert_eq!(before, after);
    }

    #[test]
    fn flattens_trigger_groups_into_top_level_commands() {
        let mut storyboard = Storyboard::new();
        let sprite = storyboard
            .layer("Foreground")
            .create_sprite("sb/dot.png", OsbOrigin::Centre);
        sprite.start_trigger_group("Passing", 0.0, 100.0, 0);
        sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
        sprite.end_group();

        let stats = optimize_storyboard(
            &mut storyboard,
            &OptimizeOptions {
                flatten_triggers: true,
                ..OptimizeOptions::default()
            },
        );
        assert_eq!(stats.triggers_flattened, 1);
        let layer = storyboard.layer("Foreground");
        let sprite = &layer.sprites()[0];
        assert!(sprite.triggers().is_empty());
        assert_eq!(sprite.commands().get(&CommandType::Fade).unwrap().len(), 1);
    }

    #[test]
    fn deduplicates_and_sorts_sprites() {
        let mut storyboard = Storyboard::new();
        for (path, time) in [
            ("sb/late.png", 100.0),
            ("sb/early.png", 0.0),
            ("sb/early.png", 0.0),
        ] {
            let sprite = storyboard
                .layer("Foreground")
                .create_sprite(path, OsbOrigin::Centre);
            sprite.fade(time, time + 100.0, 0.0, 1.0, OsbEasing::None);
        }
        let stats = optimize_storyboard(
            &mut storyboard,
            &OptimizeOptions {
                deduplicate_sprites: true,
                sort_sprites: true,
                ..OptimizeOptions::default()
            },
        );
        assert_eq!(stats.sprites_deduplicated, 1);
        let layer = storyboard.layer("Foreground");
        assert_eq!(layer.sprites().len(), 2);
        assert_eq!(layer.sprites()[0].texture_path, "sb/early.png");
        assert_eq!(layer.sprites()[1].texture_path, "sb/late.png");
    }

    #[test]
    fn export_settings_format_numbers_times_and_moves() {
        let mut storyboard = Storyboard::new();
        let layer = storyboard.layer("Foreground");
        let sprite =
            layer.create_sprite_at("sb/dot.png", OsbOrigin::Centre, Vec2::new(10.26, 40.74));
        sprite.move_(
            0.7,
            100.2,
            Vec2::new(10.55, 20.45),
            Vec2::new(30.25, 40.75),
            OsbEasing::None,
        );
        layer.create_sample("audio/hit.wav", 50.8, 80.6);
        let settings = ExportSettings {
            use_float_for_move: false,
            use_float_for_time: false,
            number_precision: Some(1),
            ..ExportSettings::default()
        };
        let text = export_osb_with_settings(&storyboard, &settings);
        assert!(
            text.contains("Sprite,Foreground,Centre,\"sb/dot.png\",10.3,40.7"),
            "{text}"
        );
        assert!(text.contains("M,0,0,100,11,20,30,41"), "{text}");
        assert!(
            text.contains("Sample,50,Foreground,\"audio/hit.wav\",80.6"),
            "{text}"
        );

        let fixed = ExportSettings {
            number_format: Some("F2".to_string()),
            ..ExportSettings::default()
        };
        let text = export_osb_with_settings(&storyboard, &fixed);
        assert!(text.contains("10.26,40.74"), "{text}");
        assert!(text.contains(",80.60"), "{text}");
    }

    #[test]
    fn export_splits_sprites_by_command_split_threshold() {
        let mut storyboard = Storyboard::new();
        let sprite = storyboard
            .layer("Foreground")
            .create_sprite("sb/dot.png", OsbOrigin::Centre);
        sprite.command_split_threshold = 2.0;
        for index in 0..5 {
            let start = index as f64 * 100.0;
            sprite.fade(start, start + 100.0, 0.0, 1.0, OsbEasing::None);
        }
        let text = export_osb_with_settings(&storyboard, &ExportSettings::default());
        let sprite_lines = text
            .lines()
            .filter(|line| line.starts_with("Sprite,"))
            .count();
        assert_eq!(sprite_lines, 3, "{text}");
        let mut command_count = 0;
        for line in text.lines() {
            if line.starts_with("Sprite,") {
                if command_count > 0 {
                    assert!(
                        command_count <= 2,
                        "segment had {command_count} commands\n{text}"
                    );
                }
                command_count = 0;
            } else if line.starts_with(" F,") {
                command_count += 1;
            }
        }
        assert!(
            command_count <= 2,
            "last segment had {command_count} commands\n{text}"
        );
    }

    #[test]
    fn animation_split_uses_last_frame_after_loop_once_end() {
        let mut storyboard = Storyboard::new();
        let animation = storyboard.layer("Foreground").create_animation(
            "sb/anim.png",
            3,
            100.0,
            crate::storyboarding::OsbLoopType::LoopOnce,
            OsbOrigin::Centre,
            Vec2::ZERO,
        );
        animation.command_split_threshold = 1.0;
        for index in 0..4 {
            let start = index as f64 * 100.0;
            animation.fade(start, start + 100.0, 0.0, 1.0, OsbEasing::None);
        }
        let text = export_osb_with_settings(&storyboard, &ExportSettings::default());
        assert_eq!(text.matches("Animation,").count(), 3, "{text}");
        assert!(
            text.contains("Sprite,Foreground,Centre,\"sb/anim2.png\""),
            "{text}"
        );
    }

    #[test]
    fn injects_events_at_the_end_of_the_events_section() {
        let osu = "[General]\r\nMode: 0\r\n\r\n[Events]\r\n0,0,\"bg.jpg\",0,0\r\n\r\n[TimingPoints]\r\n0,500\r\n";
        let out = inject_osu_events(
            osu,
            "Sprite,Foreground,Centre,\"a.png\",0,0\n F,0,0,100,1\n",
        );
        assert_eq!(
            out,
            "[General]\r\nMode: 0\r\n\r\n[Events]\r\n0,0,\"bg.jpg\",0,0\r\nSprite,Foreground,Centre,\"a.png\",0,0\r\n F,0,0,100,1\r\n\r\n[TimingPoints]\r\n0,500\r\n"
        );
    }

    #[test]
    fn adds_a_missing_events_section() {
        assert_eq!(
            inject_osu_events("[General]\nMode: 0\n", "Sample,0,Background,\"a.wav\",100"),
            "[General]\nMode: 0\n\n[Events]\nSample,0,Background,\"a.wav\",100\n"
        );
        assert_eq!(inject_osu_events("[Events]\n", ""), "[Events]\n");
    }
}
