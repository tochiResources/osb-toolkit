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
mod tests;

mod checks;
pub use checks::*;
