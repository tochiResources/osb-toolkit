//! `.osu` serialization.
//!
//! Writes a parsed [`Beatmap`] back to `.osu` text, preserving metadata,
//! difficulty, timing points, combo colours, the background event and the hit
//! objects (including slider definitions and repeat counts). It is the inverse
//! of [`super::parse_osu`] for the fields the runtime model keeps.

use std::fmt::Write;

use crate::mapset::Beatmap;
use crate::mapset::ControlPoint;
use crate::mapset::{HitObject, HitObjectKind};

/// Serializes `beatmap` to `.osu` text.
pub fn export_osu(beatmap: &Beatmap) -> String {
    let mut out = String::new();
    let version = if beatmap.format_version == 0 {
        14
    } else {
        beatmap.format_version
    };
    let _ = writeln!(out, "osu file format v{version}");
    out.push('\n');

    out.push_str("[General]\n");
    let _ = writeln!(out, "AudioFilename: {}", beatmap.audio_filename);
    let _ = writeln!(out, "Mode: {}", beatmap.mode);
    let _ = writeln!(out, "StackLeniency: {}", number(beatmap.stack_leniency));
    out.push('\n');

    out.push_str("[Metadata]\n");
    let _ = writeln!(out, "Title:{}", beatmap.title);
    let _ = writeln!(out, "Artist:{}", beatmap.artist);
    let _ = writeln!(out, "Creator:{}", beatmap.creator);
    let _ = writeln!(out, "Version:{}", beatmap.version);
    out.push('\n');

    out.push_str("[Difficulty]\n");
    let _ = writeln!(out, "ApproachRate:{}", number(beatmap.approach_rate));
    let _ = writeln!(out, "CircleSize:{}", number(beatmap.circle_size));
    let _ = writeln!(
        out,
        "OverallDifficulty:{}",
        number(beatmap.overall_difficulty)
    );
    let _ = writeln!(
        out,
        "SliderMultiplier:{}",
        number(beatmap.slider_multiplier)
    );
    let _ = writeln!(out, "SliderTickRate:{}", number(beatmap.slider_tick_rate));
    out.push('\n');

    out.push_str("[Events]\n");
    let _ = writeln!(out, "//Background and Video events");
    if let Some(background) = &beatmap.background_path {
        let _ = writeln!(out, "0,0,\"{background}\",0,0");
    }
    out.push('\n');

    out.push_str("[TimingPoints]\n");
    for point in &beatmap.timing_points {
        out.push_str(&timing_point_line(point));
        out.push('\n');
    }
    out.push('\n');

    if !beatmap.combo_colors.is_empty() {
        out.push_str("[Colours]\n");
        for (index, color) in beatmap.combo_colors.iter().enumerate() {
            let _ = writeln!(
                out,
                "Combo{} : {}, {}, {}",
                index + 1,
                channel(color.r),
                channel(color.g),
                channel(color.b)
            );
        }
        out.push('\n');
    }

    out.push_str("[HitObjects]\n");
    for object in &beatmap.hit_objects {
        out.push_str(&hit_object_line(object));
        out.push('\n');
    }
    out
}

/// Removes exact duplicate timing points from `.osu` text.
///
/// Returns the optimized text together with the timing-point counts before and
/// after the pass.
pub fn optimize_osu(text: &str) -> Result<(String, usize, usize), String> {
    let mut beatmap = crate::mapset::parse_osu(text).map_err(|error| error.to_string())?;
    let before = beatmap.timing_points.len();
    let mut unique = Vec::with_capacity(before);
    for point in &beatmap.timing_points {
        if !unique.contains(point) {
            unique.push(*point);
        }
    }
    beatmap.timing_points = unique;
    let after = beatmap.timing_points.len();
    Ok((export_osu(&beatmap), before, after))
}

fn timing_point_line(point: &ControlPoint) -> String {
    let beat = if point.timing_change {
        point.beat_duration
    } else {
        // Inherited lines store a negative percentage of the base beat length.
        -100.0 / point.speed_multiplier.max(1e-6)
    };
    let uninherited = if point.timing_change { 1 } else { 0 };
    let effects = point.effect_flags | if point.omit_first_bar_line { 8 } else { 0 };
    format!(
        "{},{},4,0,0,100,{},{}",
        number(point.time),
        number(beat),
        uninherited,
        effects
    )
}

fn hit_object_line(object: &HitObject) -> String {
    let (x, y) = (number(object.position.x), number(object.position.y));
    let time = number(object.start_time);
    let new_combo = if object.new_combo { 4 } else { 0 };
    match &object.kind {
        HitObjectKind::Circle => {
            format!("{x},{y},{time},{},0,0:0:0:0:", 1 | new_combo)
        }
        HitObjectKind::Slider(path) => {
            let definition = slider_definition(path);
            format!(
                "{x},{y},{time},{},0,{},{},{}",
                { 2 | new_combo },
                definition,
                object.repeats.max(1),
                number(path.expected_distance)
            )
        }
        HitObjectKind::Spinner => format!(
            "{x},{y},{time},{},0,{}",
            8 | new_combo,
            number(object.end_time)
        ),
        HitObjectKind::Hold => format!(
            "{x},{y},{time},{},0,{}:0:0:0:0:",
            { 128 | new_combo },
            number(object.end_time)
        ),
    }
}

fn slider_definition(path: &crate::mapset::SliderPath) -> String {
    let curve = match path.curve_type {
        crate::mapset::CurveType::Linear => 'L',
        crate::mapset::CurveType::Bezier => 'B',
        crate::mapset::CurveType::Catmull => 'C',
        crate::mapset::CurveType::Perfect => 'P',
    };
    let points: Vec<String> = path
        .control_points
        .iter()
        .map(|point| format!("{}:{}", number(point.x), number(point.y)))
        .collect();
    format!("{curve}|{}", points.join("|"))
}

fn channel(value: f64) -> u8 {
    (value.clamp(0.0, 1.0) * 255.0).round() as u8
}

fn number(value: f64) -> String {
    if value.fract() == 0.0 && value.abs() < 1e15 {
        return format!("{}", value as i64);
    }
    let text = format!("{value}");
    if text.contains('.') && !text.contains(['e', 'E']) {
        text.trim_end_matches('0').trim_end_matches('.').to_string()
    } else {
        text
    }
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::mapset::parse_osu;

    const SAMPLE: &str = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n\n[Metadata]\nTitle:Test\nArtist:Artist\nCreator:Mapper\nVersion:Hard\n\n[Difficulty]\nApproachRate:9\nCircleSize:4\nOverallDifficulty:8\nSliderMultiplier:1.8\nSliderTickRate:1\n\n[Events]\n0,0,\"bg.jpg\",0,0\n\n[TimingPoints]\n1000,500,4,2,0,60,1,0\n\n[HitObjects]\n100,100,1000,1,0,0:0:0:0:\n200,200,1500,2,0,B|300:300|400:200,2,140\n256,192,3000,8,0,4000,0:0:0:0:\n";

    #[test]
    fn reimports_an_exported_map() {
        let beatmap = parse_osu(SAMPLE).unwrap();
        let text = export_osu(&beatmap);
        let round_trip = parse_osu(&text).unwrap();
        assert_eq!(round_trip.title, beatmap.title);
        assert_eq!(round_trip.audio_filename, beatmap.audio_filename);
        assert_eq!(round_trip.timing_points.len(), beatmap.timing_points.len());
        assert_eq!(round_trip.hit_objects.len(), beatmap.hit_objects.len());
        assert_eq!(round_trip.background_path, beatmap.background_path);
        assert_eq!(round_trip.hit_objects[1].repeats, 2);
    }
}
