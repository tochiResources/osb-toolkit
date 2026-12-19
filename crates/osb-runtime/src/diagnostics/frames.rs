//! Per-frame storyboard load: what osu! has to process and draw at a time.
//!
//! A frame counts every active sprite and its command cost, the sprites that
//! actually reach the widescreen area ("effective" commands; the rest are
//! commands on hidden sprites), the draw batches (a new texture or blending mode
//! breaks the batch), the screen fill (overdraw, in screens) and the texture
//! memory the frame keeps loaded. The storyboard is sampled at a fixed interval
//! and the worst frame of each measure is reported, with findings above the
//! usual load limits.

use std::collections::{HashMap, HashSet};

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use super::{Diagnostic, DiagnosticCode, DiagnosticSeverity};
use crate::common::OsuPlayfield;
use crate::math::Vec2;
use crate::storyboarding::{OsbSprite, Storyboard};

/// Active sprites at or above this count make a heavy frame.
pub const FRAME_SPRITES_LIMIT: usize = 1500;
/// Draw batches at or above this count make a heavy frame.
pub const FRAME_BATCHES_LIMIT: usize = 500;
/// Active commands at or above this count make a heavy frame.
pub const FRAME_COMMANDS_LIMIT: usize = 15_000;
/// Overdraw (in screens) above this makes a heavy frame.
pub const FRAME_SCREEN_FILL_LIMIT: f64 = 5.0;
/// Texture memory (MB) at or above this makes a heavy frame.
pub const FRAME_TEXTURE_MEMORY_LIMIT_MB: f64 = 32.0;

/// Below this opacity a sprite is not drawn.
const MIN_OPACITY: f64 = 0.00001;

/// How the frames are sampled.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct FrameStatsOptions {
    /// The sampling interval in milliseconds (default `100`).
    #[serde(default = "default_interval")]
    pub interval: f64,
    /// The first sampled time (default: the storyboard's first command).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The last sampled time (default: the storyboard's last command).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// Texture sizes in pixels by texture path. Without a sprite's size its
    /// commands count as effective, and it adds no screen fill or memory.
    #[serde(default)]
    pub texture_sizes: HashMap<String, Vec2>,
}

fn default_interval() -> f64 {
    100.0
}

impl Default for FrameStatsOptions {
    fn default() -> Self {
        FrameStatsOptions {
            interval: default_interval(),
            start: None,
            end: None,
            texture_sizes: HashMap::new(),
        }
    }
}

/// The load of one frame.
#[derive(Debug, Clone, Copy, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct FrameStats {
    /// The frame time in milliseconds.
    pub time: f64,
    /// Active sprites.
    pub sprites: usize,
    /// Draw batches.
    pub batches: usize,
    /// The command cost of the active sprites.
    pub commands: usize,
    /// The command cost of the sprites that reach the screen.
    pub effective_commands: usize,
    /// The drawn area over the widescreen area (overdraw, in screens).
    pub screen_fill: f64,
    /// The memory of the textures the frame draws, in MB (RGBA).
    pub texture_memory_mb: f64,
    /// Whether an active sprite has overlapping commands.
    pub overlapped_commands: bool,
    /// Whether an active sprite mixes incompatible commands.
    pub incompatible_commands: bool,
}

impl FrameStats {
    /// The commands on active sprites that never reach the screen.
    pub fn hidden_commands(&self) -> usize {
        self.commands.saturating_sub(self.effective_commands)
    }
}

/// The sampled frames' worst values.
#[derive(Debug, Clone, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct FrameStatsReport {
    /// The number of frames sampled.
    pub frames: usize,
    /// The frame with the most active sprites.
    pub peak_sprites: FrameStats,
    /// The frame with the most draw batches.
    pub peak_batches: FrameStats,
    /// The frame with the highest command cost.
    pub peak_commands: FrameStats,
    /// The frame with the most commands on hidden sprites.
    pub peak_hidden_commands: FrameStats,
    /// The frame with the most overdraw.
    pub peak_screen_fill: FrameStats,
    /// The frame with the most texture memory.
    pub peak_texture_memory: FrameStats,
}

fn size_of(options: &FrameStatsOptions, path: &str) -> Option<Vec2> {
    if let Some(size) = options.texture_sizes.get(path) {
        return Some(*size);
    }
    let normalized = path.replace('\\', "/").to_lowercase();
    options
        .texture_sizes
        .iter()
        .find(|(key, _)| key.replace('\\', "/").to_lowercase() == normalized)
        .map(|(_, size)| *size)
}

/// The load of the frame at `time`.
pub fn frame_stats_at(
    storyboard: &Storyboard,
    time: f64,
    options: &FrameStatsOptions,
) -> FrameStats {
    let bounds = OsuPlayfield::STORYBOARD_WIDESCREEN_BOUNDS;
    let screen_area = (bounds.max.x - bounds.min.x) * (bounds.max.y - bounds.min.y);
    let mut stats = FrameStats {
        time,
        ..FrameStats::default()
    };
    let mut last_texture: Option<String> = None;
    let mut last_additive = false;
    let mut loaded: HashSet<String> = HashSet::new();
    let mut pixels = 0.0;
    for layer in storyboard.layers() {
        for sprite in layer.sprites() {
            if sprite.exclude || sprite.texture_path.is_empty() || !sprite.is_active_at(time) {
                continue;
            }
            let cost = sprite.command_cost();
            stats.sprites += 1;
            stats.commands += cost;
            stats.overlapped_commands |= sprite.has_overlapped_commands();
            stats.incompatible_commands |= sprite.has_incompatible_commands();
            if !drawn_at(sprite, time) {
                continue;
            }
            let texture = sprite
                .animation_texture_path_at(time)
                .unwrap_or_else(|| sprite.texture_path.clone());
            let size =
                size_of(options, &texture).or_else(|| size_of(options, &sprite.texture_path));
            match size {
                Some(size) => {
                    if sprite.in_bounds_at(time, size, Vec2::ZERO, None) {
                        stats.effective_commands += cost;
                        stats.screen_fill += screen_fill(sprite, time, size, screen_area);
                    }
                }
                None => stats.effective_commands += cost,
            }
            let additive = sprite.additive_at(time);
            if last_texture.as_deref() != Some(texture.as_str()) {
                stats.batches += 1;
                if loaded.insert(texture.clone()) {
                    if let Some(size) = size {
                        pixels += size.x * size.y;
                    }
                }
                last_texture = Some(texture);
            } else if last_additive != additive {
                stats.batches += 1;
            }
            last_additive = additive;
        }
    }
    stats.texture_memory_mb = pixels * 4.0 / 1024.0 / 1024.0;
    stats
}

/// Whether the sprite is drawn at `time` (visible opacity and a non-zero scale).
fn drawn_at(sprite: &OsbSprite, time: f64) -> bool {
    if sprite.opacity_at(time) < MIN_OPACITY {
        return false;
    }
    let scale = sprite.scale_at(time);
    scale.x != 0.0 && scale.y != 0.0
}

/// The sprite's on-screen area over the screen area (its bounding box clipped
/// to the widescreen area, capped at one screen).
fn screen_fill(sprite: &OsbSprite, time: f64, size: Vec2, screen_area: f64) -> f64 {
    let bounds = OsuPlayfield::STORYBOARD_WIDESCREEN_BOUNDS;
    let scale = sprite.scale_at(time);
    let scaled = Vec2::new(size.x * scale.x.abs(), size.y * scale.y.abs());
    let (ox, oy) = sprite.origin.anchor();
    let origin = Vec2::new(ox * scaled.x, oy * scaled.y);
    let position = sprite.position_at(time);
    let (sin, cos) = sprite.rotation_at(time).sin_cos();
    let mut min = Vec2::new(f64::MAX, f64::MAX);
    let mut max = Vec2::new(f64::MIN, f64::MIN);
    for corner in [
        Vec2::new(-origin.x, -origin.y),
        Vec2::new(scaled.x - origin.x, -origin.y),
        Vec2::new(-origin.x, scaled.y - origin.y),
        Vec2::new(scaled.x - origin.x, scaled.y - origin.y),
    ] {
        let point = position
            + Vec2::new(
                corner.x * cos - corner.y * sin,
                corner.x * sin + corner.y * cos,
            );
        min.x = min.x.min(point.x);
        min.y = min.y.min(point.y);
        max.x = max.x.max(point.x);
        max.y = max.y.max(point.y);
    }
    let box_area = (max.x - min.x) * (max.y - min.y);
    if box_area <= 0.0 {
        return 0.0;
    }
    let width = (max.x.min(bounds.max.x) - min.x.max(bounds.min.x)).max(0.0);
    let height = (max.y.min(bounds.max.y) - min.y.max(bounds.min.y)).max(0.0);
    let visible = width * height / box_area;
    (scaled.x * scaled.y * visible).min(screen_area) / screen_area
}

/// The storyboard's command time span.
fn storyboard_span(storyboard: &Storyboard) -> Option<(f64, f64)> {
    let mut span: Option<(f64, f64)> = None;
    for layer in storyboard.layers() {
        for sprite in layer.sprites() {
            if let Some((start, end)) = sprite.command_time_span() {
                span = Some(match span {
                    Some((a, b)) => (a.min(start), b.max(end)),
                    None => (start, end),
                });
            }
        }
    }
    span
}

/// Samples the storyboard's frames and reports the worst of each measure.
pub fn analyze_frames(storyboard: &Storyboard, options: &FrameStatsOptions) -> FrameStatsReport {
    let mut report = FrameStatsReport::default();
    let Some((first, last)) = storyboard_span(storyboard) else {
        return report;
    };
    let start = options.start.unwrap_or(first);
    let end = options.end.unwrap_or(last);
    let interval = if options.interval > 0.0 {
        options.interval
    } else {
        default_interval()
    };
    if end < start {
        return report;
    }
    let steps = ((end - start) / interval).floor() as usize;
    for step in 0..=steps {
        let frame = frame_stats_at(storyboard, start + step as f64 * interval, options);
        report.frames += 1;
        let first = report.frames == 1;
        if first || frame.sprites > report.peak_sprites.sprites {
            report.peak_sprites = frame;
        }
        if first || frame.batches > report.peak_batches.batches {
            report.peak_batches = frame;
        }
        if first || frame.commands > report.peak_commands.commands {
            report.peak_commands = frame;
        }
        if first || frame.hidden_commands() > report.peak_hidden_commands.hidden_commands() {
            report.peak_hidden_commands = frame;
        }
        if first || frame.screen_fill > report.peak_screen_fill.screen_fill {
            report.peak_screen_fill = frame;
        }
        if first || frame.texture_memory_mb > report.peak_texture_memory.texture_memory_mb {
            report.peak_texture_memory = frame;
        }
    }
    report
}

/// Findings for frames above the usual load limits.
pub fn diagnose_frames(report: &FrameStatsReport) -> Vec<Diagnostic> {
    let mut out = Vec::new();
    let mut push = |code: DiagnosticCode, frame: &FrameStats, message: String| {
        out.push(Diagnostic {
            code,
            severity: DiagnosticSeverity::Warning,
            message,
            layer: None,
            sprite: None,
            time: Some(frame.time),
        });
    };
    let frame = &report.peak_sprites;
    if frame.sprites >= FRAME_SPRITES_LIMIT {
        push(
            DiagnosticCode::FrameSprites,
            frame,
            format!("{} active sprites at {}ms", frame.sprites, frame.time),
        );
    }
    let frame = &report.peak_batches;
    if frame.batches >= FRAME_BATCHES_LIMIT {
        push(
            DiagnosticCode::FrameBatches,
            frame,
            format!("{} draw batches at {}ms", frame.batches, frame.time),
        );
    }
    let frame = &report.peak_commands;
    if frame.commands >= FRAME_COMMANDS_LIMIT {
        push(
            DiagnosticCode::FrameCommands,
            frame,
            format!("{} active commands at {}ms", frame.commands, frame.time),
        );
    }
    let frame = &report.peak_hidden_commands;
    let hidden = frame.hidden_commands();
    let share = if frame.commands > 0 {
        hidden as f64 / frame.commands as f64
    } else {
        0.0
    };
    if (hidden >= 5000 && share > 0.5) || (hidden >= 10_000 && share > 0.2) || hidden >= 20_000 {
        push(
            DiagnosticCode::FrameHiddenCommands,
            frame,
            format!(
                "{hidden} commands ({:.0}%) on sprites outside the screen at {}ms",
                share * 100.0,
                frame.time
            ),
        );
    }
    let frame = &report.peak_screen_fill;
    if frame.screen_fill > FRAME_SCREEN_FILL_LIMIT {
        push(
            DiagnosticCode::FrameScreenFill,
            frame,
            format!("{:.1}x screen fill at {}ms", frame.screen_fill, frame.time),
        );
    }
    let frame = &report.peak_texture_memory;
    if frame.texture_memory_mb >= FRAME_TEXTURE_MEMORY_LIMIT_MB {
        push(
            DiagnosticCode::FrameTextureMemory,
            frame,
            format!(
                "{:.1}MB of textures at {}ms",
                frame.texture_memory_mb, frame.time
            ),
        );
    }
    out
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::animations::OsbEasing;
    use crate::storyboarding::OsbOrigin;

    fn storyboard(count: usize, x: f64) -> Storyboard {
        let mut storyboard = Storyboard::new();
        let layer = storyboard.layer("Background");
        for index in 0..count {
            let path = if index % 2 == 0 {
                "sb/a.png"
            } else {
                "sb/b.png"
            };
            let sprite = layer.create_sprite(path, OsbOrigin::Centre);
            sprite.move_(
                0.0,
                1000.0,
                Vec2::new(x, 240.0),
                Vec2::new(x, 240.0),
                OsbEasing::None,
            );
            sprite.fade(0.0, 1000.0, 1.0, 1.0, OsbEasing::None);
        }
        storyboard
    }

    fn sizes() -> FrameStatsOptions {
        let mut options = FrameStatsOptions::default();
        options
            .texture_sizes
            .insert("sb/a.png".into(), Vec2::new(100.0, 100.0));
        options
            .texture_sizes
            .insert("sb/b.png".into(), Vec2::new(100.0, 100.0));
        options
    }

    #[test]
    fn counts_sprites_commands_and_batches() {
        let storyboard = storyboard(4, 320.0);
        let frame = frame_stats_at(&storyboard, 500.0, &sizes());
        assert_eq!(frame.sprites, 4);
        assert_eq!(frame.commands, 8);
        assert_eq!(frame.effective_commands, 8);
        // a, b, a, b: every sprite breaks the batch.
        assert_eq!(frame.batches, 4);
        assert!(frame.screen_fill > 0.0);
        let pixels = 2.0 * 100.0 * 100.0 * 4.0;
        assert!((frame.texture_memory_mb - pixels / 1024.0 / 1024.0).abs() < 1e-9);
    }

    #[test]
    fn off_screen_sprites_are_hidden_commands() {
        let storyboard = storyboard(2, 5000.0);
        let frame = frame_stats_at(&storyboard, 500.0, &sizes());
        assert_eq!(frame.commands, 4);
        assert_eq!(frame.effective_commands, 0);
        assert_eq!(frame.hidden_commands(), 4);
    }

    #[test]
    fn reports_heavy_frames() {
        let storyboard = storyboard(1600, 320.0);
        let report = analyze_frames(&storyboard, &FrameStatsOptions::default());
        assert!(report.frames > 1);
        let codes: Vec<DiagnosticCode> = diagnose_frames(&report).iter().map(|d| d.code).collect();
        assert!(codes.contains(&DiagnosticCode::FrameSprites));
        assert!(codes.contains(&DiagnosticCode::FrameBatches));
    }
}
