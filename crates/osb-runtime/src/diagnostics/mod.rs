//! Storyboard and mapset diagnostics.
//!
//! Command diagnostics - per-sprite **command cost**,
//! **overlapping**, **duplicated** and **redundant (no-op)** commands, invalid
//! time ranges and empty textures - plus mapset sanity, returning structured
//! findings (a stable [`DiagnosticCode`], a severity, an optional layer/sprite/
//! time location and a human-readable description) that consumers can log.

use std::collections::HashMap;

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

pub mod frames;

pub use frames::{
    analyze_frames, diagnose_frames, frame_stats_at, FrameStats, FrameStatsOptions,
    FrameStatsReport,
};

use crate::mapset::Beatmap;
use crate::storyboarding::{
    Command, CommandType, CommandValue, Layer, ParameterTypeValue, Storyboard,
};

/// The severity of a diagnostic.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum DiagnosticSeverity {
    /// Informational only.
    Info,
    /// A likely mistake.
    Warning,
    /// A definite problem.
    Error,
}

/// A stable, machine-readable diagnostic code.
///
/// The code is the source of truth: it is the enum, and its wire value is the
/// dotted code string (e.g. `osb.command.overlap`).
#[derive(Debug, Clone, Copy, PartialEq, Eq, Hash, Serialize, Deserialize, ToSchema)]
pub enum DiagnosticCode {
    /// A sprite's texture path is empty.
    #[serde(rename = "osb.sprite.empty_texture")]
    SpriteEmptyTexture,
    /// A sprite has a high command cost.
    #[serde(rename = "osb.sprite.high_command_cost")]
    SpriteHighCommandCost,
    /// A command ends before it starts.
    #[serde(rename = "osb.command.invalid_range")]
    CommandInvalidRange,
    /// A command is a no-op (zero duration, unchanged value).
    #[serde(rename = "osb.command.noop")]
    CommandNoop,
    /// A command duplicates an earlier command of the same kind.
    #[serde(rename = "osb.command.duplicate")]
    CommandDuplicate,
    /// Two commands of the same kind overlap in time.
    #[serde(rename = "osb.command.overlap")]
    CommandOverlap,
    /// A command is long enough that splitting it is recommended.
    #[serde(rename = "osb.command.split_recommended")]
    CommandSplitRecommended,
    /// A sprite mixes uniform `Scale` (`S`) and per-axis `ScaleVec` (`V`)
    /// commands, which conflict in osu!; exports fall back to axis scales.
    #[serde(rename = "osb.command.scale_conflict")]
    CommandScaleConflict,
    /// A sprite mixes axis-locked `Move` and per-axis `MoveX`/`MoveY` commands.
    #[serde(rename = "osb.command.move_conflict")]
    CommandMoveConflict,
    /// A sprite is never drawn (always transparent, zero-scaled, or additive black).
    #[serde(rename = "osb.sprite.invisible")]
    SpriteInvisible,
    /// A frame has many active sprites.
    #[serde(rename = "osb.frame.sprites")]
    FrameSprites,
    /// A frame has many draw batches.
    #[serde(rename = "osb.frame.batches")]
    FrameBatches,
    /// A frame has many active commands.
    #[serde(rename = "osb.frame.commands")]
    FrameCommands,
    /// A frame has many commands on sprites outside the screen.
    #[serde(rename = "osb.frame.hidden_commands")]
    FrameHiddenCommands,
    /// A frame draws over the screen many times.
    #[serde(rename = "osb.frame.screen_fill")]
    FrameScreenFill,
    /// A frame keeps much texture memory loaded.
    #[serde(rename = "osb.frame.texture_memory")]
    FrameTextureMemory,
    /// A layer has no sprites and no samples.
    #[serde(rename = "osb.layer.empty")]
    LayerEmpty,
    /// A loop has an invalid iteration count.
    #[serde(rename = "osb.loop.invalid_count")]
    LoopInvalidCount,
    /// A loop contains no commands.
    #[serde(rename = "osb.loop.empty")]
    LoopEmpty,
    /// A trigger ends before it starts.
    #[serde(rename = "osb.trigger.invalid_range")]
    TriggerInvalidRange,
    /// A trigger contains no commands.
    #[serde(rename = "osb.trigger.empty")]
    TriggerEmpty,
    /// An `.osb` line could not be interpreted.
    #[serde(rename = "osb.text.malformed_line")]
    OsbMalformedLine,
    /// The beatmap has no audio filename.
    #[serde(rename = "osu.audio.missing")]
    OsuAudioMissing,
    /// The beatmap has no timing points.
    #[serde(rename = "osu.timing.none")]
    OsuTimingNone,
    /// The beatmap has no hit objects.
    #[serde(rename = "osu.hitobjects.none")]
    OsuHitObjectsNone,
    /// A timing point has a non-positive beat duration.
    #[serde(rename = "osu.timing.invalid")]
    OsuTimingInvalid,
    /// Timing points are not in chronological order or share a time.
    #[serde(rename = "osu.timing.overlap")]
    OsuTimingOverlap,
    /// A hit object lies outside the osu! playfield.
    #[serde(rename = "osu.hitobject.offscreen")]
    OsuHitObjectOffscreen,
    /// A hit object has an unusually large stacking offset.
    #[serde(rename = "osu.stacking.overflow")]
    OsuStackingOverflow,
}

impl DiagnosticCode {
    /// The stable dotted code string (its wire value).
    pub fn as_str(self) -> &'static str {
        match self {
            DiagnosticCode::SpriteEmptyTexture => "osb.sprite.empty_texture",
            DiagnosticCode::SpriteHighCommandCost => "osb.sprite.high_command_cost",
            DiagnosticCode::CommandInvalidRange => "osb.command.invalid_range",
            DiagnosticCode::CommandNoop => "osb.command.noop",
            DiagnosticCode::CommandDuplicate => "osb.command.duplicate",
            DiagnosticCode::CommandOverlap => "osb.command.overlap",
            DiagnosticCode::CommandSplitRecommended => "osb.command.split_recommended",
            DiagnosticCode::CommandScaleConflict => "osb.command.scale_conflict",
            DiagnosticCode::CommandMoveConflict => "osb.command.move_conflict",
            DiagnosticCode::SpriteInvisible => "osb.sprite.invisible",
            DiagnosticCode::FrameSprites => "osb.frame.sprites",
            DiagnosticCode::FrameBatches => "osb.frame.batches",
            DiagnosticCode::FrameCommands => "osb.frame.commands",
            DiagnosticCode::FrameHiddenCommands => "osb.frame.hidden_commands",
            DiagnosticCode::FrameScreenFill => "osb.frame.screen_fill",
            DiagnosticCode::FrameTextureMemory => "osb.frame.texture_memory",
            DiagnosticCode::LayerEmpty => "osb.layer.empty",
            DiagnosticCode::LoopInvalidCount => "osb.loop.invalid_count",
            DiagnosticCode::LoopEmpty => "osb.loop.empty",
            DiagnosticCode::TriggerInvalidRange => "osb.trigger.invalid_range",
            DiagnosticCode::TriggerEmpty => "osb.trigger.empty",
            DiagnosticCode::OsbMalformedLine => "osb.text.malformed_line",
            DiagnosticCode::OsuAudioMissing => "osu.audio.missing",
            DiagnosticCode::OsuTimingNone => "osu.timing.none",
            DiagnosticCode::OsuHitObjectsNone => "osu.hitobjects.none",
            DiagnosticCode::OsuTimingInvalid => "osu.timing.invalid",
            DiagnosticCode::OsuTimingOverlap => "osu.timing.overlap",
            DiagnosticCode::OsuHitObjectOffscreen => "osu.hitobject.offscreen",
            DiagnosticCode::OsuStackingOverflow => "osu.stacking.overflow",
        }
    }
}

impl std::fmt::Display for DiagnosticCode {
    fn fmt(&self, formatter: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        formatter.write_str(self.as_str())
    }
}

/// A single diagnostic finding.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Diagnostic {
    /// The diagnostic code.
    pub code: DiagnosticCode,
    /// The severity.
    pub severity: DiagnosticSeverity,
    /// A human-readable description.
    pub message: String,
    /// The layer index, when the finding is layer-scoped.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<usize>,
    /// The sprite index, when the finding is sprite-scoped.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub sprite: Option<usize>,
    /// The time in milliseconds, when the finding is time-scoped.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub time: Option<f64>,
}

/// A report: the findings plus per-severity counts.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct DiagnosticReport {
    /// The findings, in analysis order.
    pub diagnostics: Vec<Diagnostic>,
    /// The number of `Error` findings.
    pub error_count: usize,
    /// The number of `Warning` findings.
    pub warning_count: usize,
    /// The number of `Info` findings.
    pub info_count: usize,
}

/// The command cost above which a sprite is flagged as expensive.
const HIGH_COMMAND_COST: usize = 500;

/// A command span above this many milliseconds is a split candidate.
const SPLIT_RECOMMENDED_MS: f64 = 10_000.0;

/// The osu! playfield bounds (the standard 512x384 play area).
const PLAYFIELD_WIDTH: f64 = crate::common::OsuPlayfield::SIZE.x;
const PLAYFIELD_HEIGHT: f64 = crate::common::OsuPlayfield::SIZE.y;

/// A stacking offset above this magnitude is suspicious.
const MAX_STACK_HEIGHT: i32 = 10;

/// Analyzes a storyboard, returning its findings.
pub fn diagnose_storyboard(storyboard: &Storyboard) -> Vec<Diagnostic> {
    let mut diagnostics = Vec::new();
    for (layer_index, layer) in storyboard.layers().enumerate() {
        diagnose_layer(layer, layer_index, &mut diagnostics);
    }
    diagnostics
}

fn diagnose_layer(layer: &Layer, layer_index: usize, out: &mut Vec<Diagnostic>) {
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

fn diagnose_timeline(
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

fn parameter_tag(value: &CommandValue) -> u8 {
    match value {
        CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(_)) => 0,
        CommandValue::Parameter(ParameterTypeValue::FlipVertical(_)) => 1,
        CommandValue::Parameter(ParameterTypeValue::Additive(_)) => 2,
        _ => 3,
    }
}

fn diagnose_commands(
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

/// Wraps findings into a report with per-severity counts.
pub fn summarize(diagnostics: Vec<Diagnostic>) -> DiagnosticReport {
    let mut report = DiagnosticReport {
        diagnostics,
        error_count: 0,
        warning_count: 0,
        info_count: 0,
    };
    for diagnostic in &report.diagnostics {
        match diagnostic.severity {
            DiagnosticSeverity::Error => report.error_count += 1,
            DiagnosticSeverity::Warning => report.warning_count += 1,
            DiagnosticSeverity::Info => report.info_count += 1,
        }
    }
    report
}

fn finding(
    code: DiagnosticCode,
    severity: DiagnosticSeverity,
    message: impl Into<String>,
    layer: Option<usize>,
    sprite: Option<usize>,
    time: Option<f64>,
) -> Diagnostic {
    Diagnostic {
        code,
        severity,
        message: message.into(),
        layer,
        sprite,
        time,
    }
}

#[cfg(test)]
mod tests {
    use crate::animations::OsbEasing;
    use crate::math::Vec2;
    use crate::storyboarding::OsbOrigin;

    use super::*;

    fn codes(report: &DiagnosticReport) -> Vec<DiagnosticCode> {
        report
            .diagnostics
            .iter()
            .map(|diagnostic| diagnostic.code)
            .collect()
    }

    #[test]
    fn warns_about_mixed_scale_commands_and_exports_axis_scales() {
        let mut storyboard = Storyboard::new();
        let sprite = storyboard
            .layer("Foreground")
            .create_sprite("sb/dot.png", OsbOrigin::Centre);
        sprite.scale(0.0, 100.0, 1.0, 2.0, OsbEasing::None);
        sprite.scale_vec(
            100.0,
            200.0,
            Vec2::new(2.0, 2.0),
            Vec2::new(3.0, 1.0),
            OsbEasing::None,
        );
        let report = summarize(diagnose_storyboard(&storyboard));
        assert!(codes(&report).contains(&DiagnosticCode::CommandScaleConflict));
        let text = crate::optimize::export_osb(&storyboard);
        assert!(text.contains(" V,0,0,100,1,1,2,2"), "{text}");
        assert!(!text.contains(" S,"), "{text}");

        let mut clean = Storyboard::new();
        clean
            .layer("Foreground")
            .create_sprite("sb/dot.png", OsbOrigin::Centre)
            .scale(0.0, 100.0, 1.0, 2.0, OsbEasing::None);
        let report = summarize(diagnose_storyboard(&clean));
        assert!(!codes(&report).contains(&DiagnosticCode::CommandScaleConflict));
    }

    #[test]
    fn warns_about_mixed_move_commands_and_exports_axis_moves() {
        let mut storyboard = Storyboard::new();
        let sprite = storyboard
            .layer("Foreground")
            .create_sprite("sb/dot.png", OsbOrigin::Centre);
        sprite.move_(
            0.0,
            100.0,
            Vec2::new(10.0, 20.0),
            Vec2::new(30.0, 40.0),
            OsbEasing::None,
        );
        sprite.move_x(100.0, 200.0, 30.0, 50.0, OsbEasing::None);
        let report = summarize(diagnose_storyboard(&storyboard));
        assert!(codes(&report).contains(&DiagnosticCode::CommandMoveConflict));
        let text = crate::optimize::export_osb(&storyboard);
        assert!(text.contains(" MX,0,0,100,10,30"), "{text}");
        assert!(text.contains(" MY,0,0,100,20,40"), "{text}");
        assert!(!text.contains(" M,"), "{text}");
    }

    #[test]
    fn flags_sprites_that_are_never_drawn() {
        let mut storyboard = Storyboard::new();
        let layer = storyboard.layer("Foreground");
        layer
            .create_sprite("sb/hidden.png", OsbOrigin::Centre)
            .fade(0.0, 100.0, 0.0, 0.0, OsbEasing::None);
        layer.create_sprite("sb/shown.png", OsbOrigin::Centre).fade(
            0.0,
            100.0,
            0.0,
            1.0,
            OsbEasing::None,
        );
        let report = summarize(diagnose_storyboard(&storyboard));
        let invisible: Vec<_> = report
            .diagnostics
            .iter()
            .filter(|finding| finding.code == DiagnosticCode::SpriteInvisible)
            .collect();
        assert_eq!(invisible.len(), 1);
        assert_eq!(invisible[0].sprite, Some(0));
    }

    #[test]
    fn flags_duplicate_overlap_and_noop_commands() {
        let mut storyboard = Storyboard::new();
        let sprite = storyboard
            .layer("Foreground")
            .create_sprite("sb/dot.png", OsbOrigin::Centre);
        sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
        sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None); // duplicate
        sprite.fade(50.0, 150.0, 1.0, 0.0, OsbEasing::None); // overlaps the first
        sprite.move_(200.0, 200.0, Vec2::ZERO, Vec2::ZERO, OsbEasing::None); // no-op

        let report = summarize(diagnose_storyboard(&storyboard));
        let codes = codes(&report);
        assert!(codes.contains(&DiagnosticCode::CommandDuplicate));
        assert!(codes.contains(&DiagnosticCode::CommandOverlap));
        assert!(codes.contains(&DiagnosticCode::CommandNoop));
        assert!(report.warning_count >= 2);
        assert!(report.info_count >= 1);
    }

    #[test]
    fn flags_an_empty_texture_and_an_invalid_range() {
        let mut storyboard = Storyboard::new();
        let sprite = storyboard
            .layer("Foreground")
            .create_sprite("", OsbOrigin::Centre);
        sprite.fade(100.0, 0.0, 0.0, 1.0, OsbEasing::None);

        let report = summarize(diagnose_storyboard(&storyboard));
        let codes = codes(&report);
        assert!(codes.contains(&DiagnosticCode::SpriteEmptyTexture));
        assert!(codes.contains(&DiagnosticCode::CommandInvalidRange));
        assert!(report.error_count >= 2);
    }

    #[test]
    fn flags_empty_layers_loops_triggers_and_long_commands() {
        let mut storyboard = Storyboard::new();
        storyboard.layer("Empty");
        let sprite = storyboard
            .layer("Foreground")
            .create_sprite("sb/dot.png", OsbOrigin::Centre);
        sprite.fade(0.0, 20_000.0, 0.0, 1.0, OsbEasing::None);
        sprite.start_loop_group(0.0, 0.0);
        sprite.end_group();
        sprite.start_trigger_group("Passing", 100.0, 0.0, 0);
        sprite.end_group();

        let report = summarize(diagnose_storyboard(&storyboard));
        let codes = codes(&report);
        assert!(codes.contains(&DiagnosticCode::LayerEmpty));
        assert!(codes.contains(&DiagnosticCode::LoopInvalidCount));
        assert!(codes.contains(&DiagnosticCode::LoopEmpty));
        assert!(codes.contains(&DiagnosticCode::TriggerInvalidRange));
        assert!(codes.contains(&DiagnosticCode::TriggerEmpty));
        assert!(codes.contains(&DiagnosticCode::CommandSplitRecommended));
    }

    #[test]
    fn flags_osb_text_that_the_importer_cannot_interpret() {
        let diagnostics = diagnose_osb_text(
            "osu file format v14\n\n[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\nGarbage,1,2\n",
        );
        assert_eq!(diagnostics.len(), 1);
        assert_eq!(diagnostics[0].code, DiagnosticCode::OsbMalformedLine);
    }

    #[test]
    fn flags_mapset_timing_and_offscreen_issues() {
        let beatmap = crate::mapset::parse_osu(
            "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n\
             [TimingPoints]\n0,500,4,2,1,100,1,0\n0,500,4,2,1,100,1,0\n\
             [HitObjects]\n600,500,1000,1,0\n",
        )
        .unwrap();
        let report = summarize(diagnose_beatmap(&beatmap));
        let codes = codes(&report);
        assert!(codes.contains(&DiagnosticCode::OsuTimingOverlap));
        assert!(codes.contains(&DiagnosticCode::OsuHitObjectOffscreen));
    }

    #[test]
    fn a_clean_storyboard_has_no_findings() {
        let mut storyboard = Storyboard::new();
        let sprite = storyboard
            .layer("Foreground")
            .create_sprite("sb/dot.png", OsbOrigin::Centre);
        sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
        sprite.move_(
            100.0,
            200.0,
            Vec2::new(0.0, 0.0),
            Vec2::new(100.0, 0.0),
            OsbEasing::None,
        );

        let report = summarize(diagnose_storyboard(&storyboard));
        assert!(report.diagnostics.is_empty(), "{:?}", codes(&report));
    }

    #[test]
    fn flags_mapset_sanity() {
        let beatmap = Beatmap::default();
        let report = summarize(diagnose_beatmap(&beatmap));
        let codes = codes(&report);
        assert!(codes.contains(&DiagnosticCode::OsuAudioMissing));
        assert!(codes.contains(&DiagnosticCode::OsuTimingNone));
        assert!(codes.contains(&DiagnosticCode::OsuHitObjectsNone));
    }
}
