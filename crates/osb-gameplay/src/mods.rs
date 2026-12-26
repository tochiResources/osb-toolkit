//! Applies osu!standard gameplay mods to beatmaps, storyboards and replays.

use osb_runtime::mapset::{Beatmap, HitObjectKind, SliderPath};
use osb_runtime::math::Color4;

use crate::types::mods::ActiveMods;
use crate::types::replay::Replay;

/// Applies the active mods' beatmap transformations (difficulty changes,
/// Hard Rock / Mirror reflections and Synesthesia colours).
pub fn apply_mods_to_beatmap(beatmap: &mut Beatmap, mods: &ActiveMods) {
    if mods.easy() {
        beatmap.circle_size *= 0.5;
        beatmap.approach_rate *= 0.5;
        beatmap.hp_drain_rate *= 0.5;
        beatmap.overall_difficulty *= 0.5;
    }
    if mods.hard_rock() {
        beatmap.circle_size = (beatmap.circle_size * 1.3).min(10.0);
        beatmap.approach_rate = (beatmap.approach_rate * 1.4).min(10.0);
        beatmap.hp_drain_rate = (beatmap.hp_drain_rate * 1.4).min(10.0);
        beatmap.overall_difficulty = (beatmap.overall_difficulty * 1.4).min(10.0);
        reflect_vertical(beatmap);
    }
    if mods.mirror() {
        reflect_horizontal(beatmap);
    }
    if mods.synesthesia() {
        color_by_beat(beatmap);
    }
    // osu! applies mods before the beatmap processor post-processes stacking,
    // so EZ/HR difficulty changes and HR/Mirror position/path reflections must
    // be reflected in the final stack offsets.
    beatmap.apply_stacking();
}

fn reflect_vertical(beatmap: &mut Beatmap) {
    const HEIGHT: f64 = 384.0;
    for object in &mut beatmap.hit_objects {
        object.position.y = HEIGHT - object.position.y;
        if let HitObjectKind::Slider(path) = &mut object.kind {
            let reflected: Vec<_> = path
                .control_points
                .iter()
                .map(|point| osb_runtime::math::Vec2::new(point.x, -point.y))
                .collect();
            let types = path.control_point_types.clone();
            let expected = path.expected_distance;
            *path = SliderPath::from_types(reflected, types, expected);
        }
    }
}

fn reflect_horizontal(beatmap: &mut Beatmap) {
    const WIDTH: f64 = 512.0;
    for object in &mut beatmap.hit_objects {
        object.position.x = WIDTH - object.position.x;
        if let HitObjectKind::Slider(path) = &mut object.kind {
            let reflected: Vec<_> = path
                .control_points
                .iter()
                .map(|point| osb_runtime::math::Vec2::new(-point.x, point.y))
                .collect();
            let types = path.control_point_types.clone();
            let expected = path.expected_distance;
            *path = SliderPath::from_types(reflected, types, expected);
        }
    }
}

fn color_by_beat(beatmap: &mut Beatmap) {
    // osu!'s Synesthesia colours notes by the beat divisor they land on.
    const PALETTE: [(f64, Color4); 7] = [
        (
            1.0,
            Color4 {
                r: 1.0,
                g: 0.23,
                b: 0.19,
                a: 1.0,
            },
        ),
        (
            0.5,
            Color4 {
                r: 1.0,
                g: 0.58,
                b: 0.0,
                a: 1.0,
            },
        ),
        (
            1.0 / 3.0,
            Color4 {
                r: 1.0,
                g: 0.86,
                b: 0.0,
                a: 1.0,
            },
        ),
        (
            0.25,
            Color4 {
                r: 0.35,
                g: 1.0,
                b: 0.3,
                a: 1.0,
            },
        ),
        (
            1.0 / 6.0,
            Color4 {
                r: 0.1,
                g: 0.85,
                b: 1.0,
                a: 1.0,
            },
        ),
        (
            0.125,
            Color4 {
                r: 0.25,
                g: 0.45,
                b: 1.0,
                a: 1.0,
            },
        ),
        (
            1.0 / 12.0,
            Color4 {
                r: 0.72,
                g: 0.3,
                b: 1.0,
                a: 1.0,
            },
        ),
    ];
    let timing_points = beatmap.timing_points.clone();
    for object in &mut beatmap.hit_objects {
        let timing = timing_points
            .iter()
            .filter(|point| point.timing_change && point.time <= object.start_time)
            .max_by(|a, b| a.time.total_cmp(&b.time))
            .or_else(|| timing_points.iter().find(|point| point.timing_change));
        let Some(timing) = timing else { continue };
        if timing.beat_duration <= 0.0 {
            continue;
        }
        let beats = (object.start_time - timing.time) / timing.beat_duration;
        let fraction = beats.rem_euclid(1.0);
        if fraction < 1e-4 || (1.0 - fraction) < 1e-4 {
            object.color = PALETTE[0].1;
            continue;
        }
        let mut best = PALETTE[0];
        let mut best_error = f64::INFINITY;
        for entry in PALETTE {
            let error = (fraction - entry.0).abs();
            if error < best_error {
                best_error = error;
                best = entry;
            }
        }
        object.color = best.1;
    }
}

/// Scales a beatmap's timeline (all times and beat durations) by `factor`.
/// Used to map DT/HT/NC/DC rates onto the exported output timeline.
pub fn scale_beatmap_times(beatmap: &mut Beatmap, factor: f64) {
    if (factor - 1.0).abs() < 1e-12 {
        return;
    }
    beatmap.audio_lead_in *= factor;
    if beatmap.preview_time >= 0.0 {
        beatmap.preview_time *= factor;
    }
    for bookmark in &mut beatmap.bookmarks {
        *bookmark *= factor;
    }
    for break_period in &mut beatmap.breaks {
        break_period.start_time *= factor;
        break_period.end_time *= factor;
    }
    for point in &mut beatmap.timing_points {
        point.time *= factor;
        if point.timing_change {
            point.beat_duration *= factor;
        }
    }
    for object in &mut beatmap.hit_objects {
        object.start_time *= factor;
        object.end_time *= factor;
    }
}

/// Scales every replay frame time by `factor`.
pub fn scale_replay_times(replay: &mut Replay, factor: f64) {
    if (factor - 1.0).abs() < 1e-12 {
        return;
    }
    for frame in &mut replay.frames {
        frame.time *= factor;
    }
}
