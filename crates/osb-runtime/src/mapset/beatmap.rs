use crate::math::{Color4, Vec2};

use super::control_point::ControlPoint;
use super::hitobject::HitObject;
use super::stacking;

/// The tolerance (in milliseconds) used when collecting timing ticks around a
/// timing-point boundary, matching osu!'s beatmap extension helpers.
pub const CONTROL_POINT_LENIENCY: f64 = 5.0;

/// A single timing tick produced by [`Beatmap::timing_ticks`].
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct TimingTick {
    /// The red timing point governing this tick.
    pub timing_point: ControlPoint,
    /// The tick time in milliseconds.
    pub time: f64,
    /// The beat index since the governing timing point.
    pub beat_count: i32,
    /// The subdivision/tick index since the governing timing point.
    pub tick_count: i32,
}

/// A break interval from the `.osu` `[Events]` section.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct BeatmapBreak {
    /// The break start time in milliseconds.
    pub start_time: f64,
    /// The break end time in milliseconds.
    pub end_time: f64,
}

/// A parsed beatmap: metadata, difficulty, control points and hit objects.
#[derive(Debug, Clone, Default)]
pub struct Beatmap {
    pub format_version: u32,
    /// The beatmap id from `[Metadata]` (`BeatmapID`).
    pub id: i64,
    /// The beatmap set id from `[Metadata]` (`BeatmapSetID`).
    pub beatmap_set_id: i64,
    pub audio_filename: String,
    /// `[General]` `AudioLeadIn` in milliseconds.
    pub audio_lead_in: f64,
    /// `[General]` `PreviewTime` in milliseconds (`-1` when unset).
    pub preview_time: f64,
    pub title: String,
    pub title_unicode: String,
    pub artist: String,
    pub artist_unicode: String,
    pub creator: String,
    pub version: String,
    pub source: String,
    pub tags: String,
    pub mode: u32,
    pub approach_rate: f64,
    pub circle_size: f64,
    pub overall_difficulty: f64,
    pub hp_drain_rate: f64,
    pub slider_multiplier: f64,
    pub slider_tick_rate: f64,
    pub stack_leniency: f64,
    /// The map's background filename from the `[Events]` section, if any.
    pub background_path: Option<String>,
    /// Editor bookmark timestamps in milliseconds.
    pub bookmarks: Vec<f64>,
    /// Break intervals from `[Events]`.
    pub breaks: Vec<BeatmapBreak>,
    /// Combo colours from the `[Colours]` section (`Combo1..Combo8`).
    pub combo_colors: Vec<Color4>,
    pub timing_points: Vec<ControlPoint>,
    pub hit_objects: Vec<HitObject>,
}

impl Beatmap {
    pub fn new() -> Self {
        Beatmap {
            approach_rate: 5.0,
            circle_size: 5.0,
            overall_difficulty: 5.0,
            hp_drain_rate: 5.0,
            slider_multiplier: 1.4,
            slider_tick_rate: 1.0,
            stack_leniency: 0.7,
            preview_time: -1.0,
            ..Default::default()
        }
    }

    /// Maps a difficulty value in `0..=10` to a range between `min` and `max`
    /// with `mid` at 5, using osu!'s piecewise-linear difficulty scaling.
    pub fn difficulty_range(difficulty: f64, min: f64, mid: f64, max: f64) -> f64 {
        if difficulty > 5.0 {
            mid + (max - mid) * (difficulty - 5.0) / 5.0
        } else if difficulty < 5.0 {
            mid - (mid - min) * (5.0 - difficulty) / 5.0
        } else {
            mid
        }
    }

    /// All control points (red and green lines).
    pub fn control_points(&self) -> &[ControlPoint] {
        &self.timing_points
    }

    /// The red (uninherited) timing points, in file order.
    pub fn red_timing_points(&self) -> impl Iterator<Item = &ControlPoint> {
        self.timing_points
            .iter()
            .filter(|point| point.timing_change)
    }

    /// Collects the timing ticks between `start_time` and `end_time` at the
    /// given `snap_divisor` (for example `4` for quarter beats, `1` for beats),
    /// following osu!'s `ForEachTick` semantics. Ticks at the timing point start
    /// time itself are skipped; ticks at later boundary points are included.
    pub fn timing_ticks(
        &self,
        start_time: f64,
        end_time: f64,
        snap_divisor: i32,
    ) -> Vec<TimingTick> {
        if snap_divisor <= 0 || end_time < start_time {
            return Vec::new();
        }
        let snap = snap_divisor;
        let left = self.timing_point_at_value(start_time);
        let mut ticks = Vec::new();
        let mut red: Vec<&ControlPoint> = self.red_timing_points().collect();
        red.sort_by(|a, b| a.time.total_cmp(&b.time));
        if red.is_empty() {
            return ticks;
        }
        let leniency = CONTROL_POINT_LENIENCY;
        let mut index = 0usize;
        while index < red.len() {
            let point = red[index];
            let next = red.get(index + 1).copied();
            if point.time < left.time {
                index += 1;
                continue;
            }
            let is_left = (point.time - left.time).abs() < 1e-9
                && (point.beat_duration - left.beat_duration).abs() < 1e-9;
            if !is_left && end_time + leniency < point.time {
                break;
            }
            let mut tick_count: i32 = 0;
            let mut beat_count: i32 = 0;
            let step = (point.beat_duration / snap as f64).max(1.0);
            let mut section_start = point.time;
            let section_end = next.map(|item| item.time).unwrap_or(end_time).min(end_time);
            if is_left {
                while start_time < section_start {
                    section_start -= step;
                    tick_count -= 1;
                    if tick_count.rem_euclid(snap) == 0 {
                        beat_count -= 1;
                    }
                }
            }
            let mut time = section_start;
            let limit = section_end + leniency;
            let mut guard = 0usize;
            while time < limit && guard < 1_000_000 {
                if start_time < time {
                    ticks.push(TimingTick {
                        timing_point: *point,
                        time,
                        beat_count,
                        tick_count,
                    });
                }
                if tick_count.rem_euclid(snap) == 0 {
                    beat_count += 1;
                }
                tick_count += 1;
                time += step;
                guard += 1;
            }
            index += 1;
        }
        ticks
    }

    /// The active red (uninherited) timing point at `time`.
    pub fn timing_point_at(&self, time: f64) -> Option<&ControlPoint> {
        self.timing_points
            .iter()
            .filter(|point| point.timing_change && point.time <= time)
            .max_by(|a, b| a.time.total_cmp(&b.time))
            .or_else(|| self.timing_points.iter().find(|point| point.timing_change))
    }

    /// The active red timing point at `time`, defaulting to 120 BPM when absent
    /// (never returns null).
    pub fn timing_point_at_value(&self, time: f64) -> ControlPoint {
        self.timing_point_at(time)
            .copied()
            .unwrap_or_else(|| ControlPoint::new(0.0, 500.0, true))
    }

    /// The active control point (red or green) at `time`.
    pub fn control_point_at(&self, time: f64) -> Option<&ControlPoint> {
        self.timing_points
            .iter()
            .filter(|point| point.time <= time)
            .max_by(|a, b| a.time.total_cmp(&b.time))
            .or_else(|| self.timing_points.first())
    }

    pub fn bpm_at(&self, time: f64) -> f64 {
        self.timing_point_at(time)
            .map(ControlPoint::bpm)
            .unwrap_or(0.0)
    }

    pub fn beat_duration_at(&self, time: f64) -> f64 {
        self.timing_point_at(time)
            .map(|p| p.beat_duration)
            .unwrap_or(0.0)
    }

    /// Applies stacking to the parsed hit objects and records each object's
    /// visual stack offset.
    pub fn apply_stacking(&mut self) {
        stacking::apply_stacking(
            &mut self.hit_objects,
            self.stack_leniency,
            self.approach_rate,
        );
        let circle_size = self.circle_size;
        for object in &mut self.hit_objects {
            object.stack_offset = stacking::stack_offset(object.stack_height, circle_size);
        }
    }

    /// Assigns a combo colour to each hit object.
    pub fn apply_colors(&mut self) {
        let palette = if self.combo_colors.is_empty() {
            default_combo_colors()
        } else {
            self.combo_colors.clone()
        };
        let mut color_index = 0usize;
        let mut combo_index = 0usize;
        for (index, object) in self.hit_objects.iter_mut().enumerate() {
            if index == 0 || object.new_combo {
                if index > 0 {
                    color_index += 1;
                }
                combo_index = 1;
            } else {
                combo_index += 1;
            }
            object.combo_index = combo_index;
            object.combo_color_index = color_index % palette.len();
            object.color = palette[color_index % palette.len()];
        }
    }

    /// The stacked visual position of a hit object.
    pub fn stacked_position(&self, object: &HitObject) -> Vec2 {
        object.position + object.stack_offset
    }
}

/// osu!'s default combo colours, used when a map has no `[Colours]` section.
fn default_combo_colors() -> Vec<Color4> {
    vec![
        Color4::from_rgb(1.0, 0.75, 0.8),
        Color4::from_rgb(0.98, 0.88, 0.55),
        Color4::from_rgb(0.7, 0.9, 0.75),
        Color4::from_rgb(0.65, 0.82, 0.95),
        Color4::from_rgb(0.85, 0.72, 0.95),
        Color4::from_rgb(0.98, 0.72, 0.62),
    ]
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn maps_difficulty_ranges() {
        assert_eq!(
            Beatmap::difficulty_range(5.0, 1800.0, 1200.0, 450.0),
            1200.0
        );
        assert_eq!(
            Beatmap::difficulty_range(0.0, 1800.0, 1200.0, 450.0),
            1800.0
        );
        assert_eq!(
            Beatmap::difficulty_range(10.0, 1800.0, 1200.0, 450.0),
            450.0
        );
        assert_eq!(Beatmap::difficulty_range(9.0, 1800.0, 1200.0, 450.0), 600.0);
        assert_eq!(
            Beatmap::difficulty_range(2.5, 1800.0, 1200.0, 450.0),
            1500.0
        );
    }

    #[test]
    fn computes_timing_ticks_across_sections() {
        let mut beatmap = Beatmap::new();
        beatmap.timing_points = vec![
            ControlPoint::new(0.0, 500.0, true),
            ControlPoint::new(1000.0, 500.0, false),
            ControlPoint::new(2000.0, 250.0, true),
        ];
        let ticks = beatmap.timing_ticks(0.0, 2500.0, 4);
        assert!(!ticks.is_empty());
        assert_eq!(ticks[0].time, 125.0);
        assert_eq!(ticks[0].tick_count, 1);
        assert_eq!(ticks[0].beat_count, 1);
        assert_eq!(ticks[0].timing_point.beat_duration, 500.0);
        let changed = ticks
            .iter()
            .find(|tick| (tick.time - 2250.0).abs() < 1e-6)
            .expect("tick after the second red line");
        assert_eq!(changed.timing_point.beat_duration, 250.0);
        assert!(beatmap.timing_ticks(100.0, 1000.0, 1).len() == 2);
        assert!(beatmap.timing_ticks(100.0, 1000.0, 0).is_empty());
        assert!(beatmap.timing_ticks(1000.0, 100.0, 4).is_empty());
    }
}
