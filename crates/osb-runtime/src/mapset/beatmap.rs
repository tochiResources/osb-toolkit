use crate::math::{Color4, Vec2};

use super::control_point::ControlPoint;
use super::hitobject::{HitObject, HitObjectKind};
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

/// A slider tick position/time produced by [`Beatmap::slider_ticks`].
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct SliderTick {
    /// The tick time in milliseconds.
    pub time: f64,
    /// The zero-based span the tick belongs to.
    pub span_index: u32,
    /// The progress along the slider path from its start (`0..=1`).
    pub path_progress: f64,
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

    /// The resolved audio-timeline preview time in milliseconds, or `None`
    /// when the beatmap did not set `PreviewTime` (`-1`).
    ///
    /// `.osu` `PreviewTime` is already an absolute timestamp in the audio /
    /// beatmap timeline, so it is used as authored. `AudioLeadIn` is a gameplay
    /// pre-roll (used when shifting the export timeline in
    /// [`crate::mapset::Beatmap`]-based video export) and the first control
    /// point time is a beatmap offset; neither is added to `PreviewTime`.
    /// This parser also keeps every `.osu` timestamp verbatim (including
    /// pre-v5 formats), so no legacy timing-point offset is applied here
    /// either.
    pub fn resolved_preview_time_ms(&self) -> Option<f64> {
        if !self.preview_time.is_finite() || self.preview_time < 0.0 {
            return None;
        }
        Some(self.preview_time)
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
            .or_else(|| {
                self.timing_points
                    .iter()
                    .filter(|point| point.timing_change)
                    .min_by(|a, b| a.time.total_cmp(&b.time))
            })
    }

    /// The active red timing point at `time`, defaulting to 60 BPM when absent
    /// (never returns null), matching osu!'s `TimingControlPoint.DEFAULT`.
    pub fn timing_point_at_value(&self, time: f64) -> ControlPoint {
        self.timing_point_at(time)
            .copied()
            .unwrap_or_else(|| ControlPoint::new(0.0, 1000.0, true))
    }

    /// The active control point (red or green) at `time`.
    ///
    /// osu! keeps timing, difficulty, sample and effect control points in
    /// separate lists merged by time. At an equal timestamp a non-timing
    /// (green) line overrides the timing line for difficulty/sample/effect
    /// lookups, so prefer the green line on ties.
    pub fn control_point_at(&self, time: f64) -> Option<&ControlPoint> {
        let mut best: Option<(usize, &ControlPoint)> = None;
        for (index, point) in self.timing_points.iter().enumerate() {
            if point.time > time {
                continue;
            }
            let replace = match best {
                None => true,
                Some((best_index, best_point)) => match point.time.partial_cmp(&best_point.time) {
                    Some(std::cmp::Ordering::Greater) => true,
                    Some(std::cmp::Ordering::Less) => false,
                    // Same time: an inherited point beats a timing point, then the later one wins.
                    _ => {
                        (!point.timing_change && best_point.timing_change)
                            || (point.timing_change == best_point.timing_change
                                && index > best_index)
                    }
                },
            };
            if replace {
                best = Some((index, point));
            }
        }
        best.map(|(_, point)| point).or_else(|| {
            self.timing_points
                .iter()
                .min_by(|a, b| a.time.total_cmp(&b.time))
        })
    }

    pub fn bpm_at(&self, time: f64) -> f64 {
        self.timing_point_at_value(time).bpm()
    }

    pub fn beat_duration_at(&self, time: f64) -> f64 {
        self.timing_point_at_value(time).beat_duration
    }

    /// Applies stacking to the parsed hit objects and records each object's
    /// visual stack offset.
    pub fn apply_stacking(&mut self) {
        stacking::apply_stacking(
            &mut self.hit_objects,
            self.stack_leniency,
            self.approach_rate,
            self.format_version,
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
        let mut color_index: i32 = -1;
        let mut combo_index = 0usize;
        for (index, object) in self.hit_objects.iter_mut().enumerate() {
            if index == 0 || object.new_combo {
                combo_index = 1;
                color_index += 1 + object.combo_offset;
            } else {
                combo_index += 1;
            }
            object.combo_index = combo_index;
            object.combo_color_index = color_index.max(0) as usize;
            let wrapped = color_index.rem_euclid(palette.len() as i32) as usize;
            object.color = palette[wrapped];
        }
    }

    /// The slider tick events for `object`, matching osu!'s
    /// `SliderEventGenerator`: ticks are generated from the start of the path
    /// for every span (mirrored in time for reversed spans), stop `10ms` (in
    /// path distance) before the end, and respect the pre-v8 tick-distance
    /// multiplier.
    pub fn slider_ticks(&self, object: &HitObject) -> Vec<SliderTick> {
        let HitObjectKind::Slider(path) = &object.kind else {
            return Vec::new();
        };
        let span_count = object.repeats.max(1) as usize;
        let duration = object.duration();
        if duration <= 0.0 || span_count == 0 {
            return Vec::new();
        }
        let beat_length = self.timing_point_at_value(object.start_time).beat_duration;
        if !beat_length.is_finite() || beat_length <= 0.0 {
            return Vec::new();
        }
        let speed = self
            .control_point_at(object.start_time)
            .map(|point| {
                if point.timing_change {
                    1.0
                } else {
                    point.speed_multiplier
                }
            })
            .filter(|value| value.is_finite())
            .unwrap_or(1.0)
            .clamp(0.1, 10.0);
        let tick_rate = self.slider_tick_rate;
        if self.slider_multiplier <= 0.0 || tick_rate <= 0.0 {
            return Vec::new();
        }
        let scoring_distance = 100.0 * self.slider_multiplier * speed;
        let velocity = scoring_distance / beat_length;
        if !velocity.is_finite() || velocity <= 0.0 {
            return Vec::new();
        }
        let length = path.distance().min(100_000.0);
        if length <= 0.0 {
            return Vec::new();
        }
        let multiplier = if self.format_version > 0 && self.format_version < 8 {
            1.0 / speed
        } else {
            1.0
        };
        let tick_distance = (scoring_distance / tick_rate * multiplier).clamp(0.0, length);
        if tick_distance <= 0.0 {
            return Vec::new();
        }
        let min_distance_from_end = velocity * 10.0;
        let span_duration = duration / span_count as f64;
        let mut ticks = Vec::new();
        let mut distance = tick_distance;
        let mut guard = 0usize;
        while distance <= length && distance < length - min_distance_from_end {
            if guard >= 65_536 {
                break;
            }
            guard += 1;
            let path_progress = distance / length;
            for span in 0..span_count {
                let time_progress = if span % 2 == 0 {
                    path_progress
                } else {
                    1.0 - path_progress
                };
                ticks.push(SliderTick {
                    time: object.start_time
                        + span as f64 * span_duration
                        + time_progress * span_duration,
                    span_index: span as u32,
                    path_progress,
                });
            }
            distance += tick_distance;
        }
        ticks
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
    use crate::mapset::{CurveType, SampleSet, SliderPath};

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

    #[test]
    fn control_points_prefer_green_on_ties_and_default_to_osu_timing() {
        let empty = Beatmap::new();
        assert_eq!(empty.bpm_at(0.0), 60.0);
        assert_eq!(empty.beat_duration_at(0.0), 1000.0);
        let parsed = crate::mapset::parse_osu(
            "osu file format v14\n\n[TimingPoints]\n1000,500,4,1,0,80,1,0\n1000,-50,4,2,3,60,0,0\n",
        )
        .unwrap();
        let active = parsed.control_point_at(1500.0).unwrap();
        assert!(!active.timing_change);
        assert!((active.speed_multiplier - 2.0).abs() < 1e-9);
        assert_eq!(active.sample_set, SampleSet::Soft);
        assert_eq!(active.custom_sample_set, 3);
        assert_eq!(active.volume, 60.0);
        assert_eq!(parsed.timing_point_at(1500.0).unwrap().beat_duration, 500.0);
        assert_eq!(parsed.bpm_at(1500.0), 120.0);
    }

    #[test]
    fn slider_ticks_mirror_reversed_spans_and_respect_version_tick_rate() {
        let mut beatmap = Beatmap::new();
        beatmap.timing_points = vec![ControlPoint::new(0.0, 500.0, true)];
        beatmap.slider_multiplier = 1.0;
        beatmap.slider_tick_rate = 1.0;
        beatmap.format_version = 14;
        let path = SliderPath::new(
            vec![Vec2::ZERO, Vec2::new(300.0, 0.0)],
            CurveType::Linear,
            0.0,
        );
        let mut object = HitObject::new(0.0, 3000.0, Vec2::ZERO, HitObjectKind::Slider(path));
        object.repeats = 2;
        let ticks = beatmap.slider_ticks(&object);
        assert_eq!(ticks.len(), 4);
        assert_eq!(ticks[0].span_index, 0);
        assert!((ticks[0].time - 500.0).abs() < 1e-6);
        assert_eq!(ticks[1].span_index, 1);
        assert!((ticks[1].time - 2500.0).abs() < 1e-6);
        assert!((ticks[2].time - 1000.0).abs() < 1e-6);
        assert!((ticks[3].time - 2000.0).abs() < 1e-6);
        assert!((ticks[3].path_progress - 2.0 / 3.0).abs() < 1e-6);

        // Before v8, slider velocity does not scale tick distance.
        let mut legacy = Beatmap::new();
        legacy.timing_points = vec![ControlPoint::new(0.0, 500.0, true), {
            let mut green = ControlPoint::new(0.0, 0.0, false);
            green.speed_multiplier = 2.0;
            green
        }];
        legacy.slider_multiplier = 1.0;
        legacy.slider_tick_rate = 1.0;
        legacy.format_version = 7;
        let path = SliderPath::new(
            vec![Vec2::ZERO, Vec2::new(200.0, 0.0)],
            CurveType::Linear,
            0.0,
        );
        let object = HitObject::new(0.0, 500.0, Vec2::ZERO, HitObjectKind::Slider(path));
        let legacy_ticks = legacy.slider_ticks(&object);
        assert_eq!(legacy_ticks.len(), 1);
        assert!((legacy_ticks[0].time - 250.0).abs() < 1e-6);

        // Newer formats clamp tick distance to the path length, and ticks too
        // close to the end (within 10ms of travel) are dropped.
        legacy.format_version = 14;
        assert!(legacy.slider_ticks(&object).is_empty());
    }

    #[test]
    fn apply_colors_uses_combo_offsets() {
        let mut beatmap = Beatmap::new();
        beatmap.combo_colors = vec![
            Color4::from_rgb(1.0, 0.0, 0.0),
            Color4::from_rgb(0.0, 1.0, 0.0),
            Color4::from_rgb(0.0, 0.0, 1.0),
            Color4::from_rgb(1.0, 1.0, 0.0),
        ];
        let mut first = HitObject::new(0.0, 0.0, Vec2::ZERO, HitObjectKind::Circle);
        first.new_combo = true;
        let mut second = HitObject::new(10.0, 10.0, Vec2::ZERO, HitObjectKind::Circle);
        second.new_combo = true;
        second.combo_offset = 2;
        let third = HitObject::new(20.0, 20.0, Vec2::ZERO, HitObjectKind::Circle);
        beatmap.hit_objects = vec![first, second, third];
        beatmap.apply_colors();
        assert_eq!(beatmap.hit_objects[0].combo_color_index, 0);
        assert_eq!(beatmap.hit_objects[0].combo_index, 1);
        assert_eq!(beatmap.hit_objects[1].combo_color_index, 3);
        assert_eq!(beatmap.hit_objects[1].combo_index, 1);
        assert_eq!(beatmap.hit_objects[2].combo_color_index, 3);
        assert_eq!(beatmap.hit_objects[2].combo_index, 2);
        assert_eq!(beatmap.hit_objects[1].color, beatmap.combo_colors[3]);
        assert_eq!(beatmap.hit_objects[2].color, beatmap.combo_colors[3]);
        let mut fourth = HitObject::new(30.0, 30.0, Vec2::ZERO, HitObjectKind::Circle);
        fourth.new_combo = true;
        beatmap.hit_objects.push(fourth);
        beatmap.apply_colors();
        assert_eq!(beatmap.hit_objects[3].combo_color_index, 4);
        assert_eq!(beatmap.hit_objects[3].color, beatmap.combo_colors[0]);
    }
}
