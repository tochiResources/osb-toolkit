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
    let _ = writeln!(out, "AudioLeadIn: {}", number(beatmap.audio_lead_in));
    let _ = writeln!(out, "PreviewTime: {}", number(beatmap.preview_time));
    let _ = writeln!(out, "Mode: {}", beatmap.mode);
    let _ = writeln!(out, "StackLeniency: {}", number(beatmap.stack_leniency));
    out.push('\n');

    out.push_str("[Metadata]\n");
    if beatmap.id != 0 {
        let _ = writeln!(out, "BeatmapID:{}", beatmap.id);
    }
    if beatmap.beatmap_set_id != 0 {
        let _ = writeln!(out, "BeatmapSetID:{}", beatmap.beatmap_set_id);
    }
    let _ = writeln!(out, "Title:{}", beatmap.title);
    if !beatmap.title_unicode.is_empty() {
        let _ = writeln!(out, "TitleUnicode:{}", beatmap.title_unicode);
    }
    let _ = writeln!(out, "Artist:{}", beatmap.artist);
    if !beatmap.artist_unicode.is_empty() {
        let _ = writeln!(out, "ArtistUnicode:{}", beatmap.artist_unicode);
    }
    let _ = writeln!(out, "Creator:{}", beatmap.creator);
    let _ = writeln!(out, "Version:{}", beatmap.version);
    if !beatmap.source.is_empty() {
        let _ = writeln!(out, "Source:{}", beatmap.source);
    }
    if !beatmap.tags.is_empty() {
        let _ = writeln!(out, "Tags:{}", beatmap.tags);
    }
    out.push('\n');

    if !beatmap.bookmarks.is_empty() {
        out.push_str("[Editor]\n");
        let bookmarks: Vec<String> = beatmap.bookmarks.iter().map(|time| number(*time)).collect();
        let _ = writeln!(out, "Bookmarks: {}", bookmarks.join(","));
        out.push('\n');
    }

    out.push_str("[Difficulty]\n");
    let _ = writeln!(out, "ApproachRate:{}", number(beatmap.approach_rate));
    let _ = writeln!(out, "CircleSize:{}", number(beatmap.circle_size));
    let _ = writeln!(
        out,
        "OverallDifficulty:{}",
        number(beatmap.overall_difficulty)
    );
    let _ = writeln!(out, "HPDrainRate:{}", number(beatmap.hp_drain_rate));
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
    for item in &beatmap.breaks {
        let _ = writeln!(
            out,
            "2,{},{},0",
            number(item.start_time),
            number(item.end_time)
        );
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
    let total = beatmap.hit_objects.len();
    let tracking = osb_core::progress::active();
    osb_core::progress::report("export", 0.0, Some(total as f64));
    for (index, object) in beatmap.hit_objects.iter().enumerate() {
        out.push_str(&hit_object_line(object));
        out.push('\n');
        if tracking {
            osb_core::progress::report_with_message(
                "export",
                (index + 1) as f64,
                Some(total as f64),
                Some(format!("hit object {} · {:?}", index + 1, object.kind)),
            );
        }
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
    let effects = point.effect_flags
        | if point.is_kiai { 1 } else { 0 }
        | if point.omit_first_bar_line { 8 } else { 0 };
    format!(
        "{},{},{},{},{},{},{},{}",
        number(point.time),
        number(beat),
        point.beat_per_measure,
        point.sample_set.index(),
        point.custom_sample_set,
        number(point.volume),
        uninherited,
        effects
    )
}

fn hit_sample(object: &HitObject) -> String {
    format!(
        "{}:{}:{}:{}:{}",
        object.sample_set.index(),
        object.additions_sample_set.index(),
        object.custom_sample_set,
        number(object.volume),
        object.sample_path
    )
}

fn hit_object_line(object: &HitObject) -> String {
    let (x, y) = (number(object.position.x), number(object.position.y));
    let time = number(object.start_time);
    let new_combo = if object.new_combo { 4 } else { 0 };
    let sample = hit_sample(object);
    let additions = object.additions;
    match &object.kind {
        HitObjectKind::Circle => {
            format!("{x},{y},{time},{},{additions},{sample}", 1 | new_combo)
        }
        HitObjectKind::Slider(path) => {
            let definition = slider_definition(path);
            format!(
                "{x},{y},{time},{},{additions},{},{},{},,,{sample}",
                { 2 | new_combo },
                definition,
                object.repeats.max(1),
                number(path.expected_distance)
            )
        }
        HitObjectKind::Spinner => format!(
            "{x},{y},{time},{},{additions},{},{sample}",
            8 | new_combo,
            number(object.end_time)
        ),
        HitObjectKind::Hold => format!(
            "{x},{y},{time},{},{additions},{}:{sample}",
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

        let mut beatmap = beatmap;
        beatmap.id = 7;
        beatmap.hp_drain_rate = 6.5;
        beatmap.bookmarks = vec![100.0, 250.5];
        beatmap.breaks.push(crate::mapset::BeatmapBreak {
            start_time: 500.0,
            end_time: 1500.0,
        });
        beatmap.timing_points[0].beat_per_measure = 3;
        beatmap.timing_points[0].sample_set = crate::mapset::SampleSet::Soft;
        beatmap.timing_points[0].custom_sample_set = 2;
        beatmap.timing_points[0].volume = 70.0;
        beatmap.timing_points[0].is_kiai = true;
        let object = &mut beatmap.hit_objects[0];
        object.additions = 4;
        object.sample_set = crate::mapset::SampleSet::Drum;
        object.custom_sample_set = 3;
        object.volume = 55.0;
        object.sample_path = "hit.wav".to_string();
        let round_trip = parse_osu(&export_osu(&beatmap)).unwrap();
        assert_eq!(round_trip.id, 7);
        assert_eq!(round_trip.hp_drain_rate, 6.5);
        assert_eq!(round_trip.bookmarks, vec![100.0, 250.5]);
        assert_eq!(round_trip.breaks.len(), 1);
        assert_eq!(round_trip.breaks[0].end_time, 1500.0);
        assert_eq!(round_trip.timing_points[0].beat_per_measure, 3);
        assert_eq!(
            round_trip.timing_points[0].sample_set,
            crate::mapset::SampleSet::Soft
        );
        assert!(round_trip.timing_points[0].is_kiai);
        let object = &round_trip.hit_objects[0];
        assert_eq!(object.additions, 4);
        assert_eq!(object.sample_set, crate::mapset::SampleSet::Drum);
        assert_eq!(object.custom_sample_set, 3);
        assert_eq!(object.volume, 55.0);
        assert_eq!(object.sample_path, "hit.wav");
    }
}
