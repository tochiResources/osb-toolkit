use crate::error::RuntimeResult;
use crate::math::{Color4, Vec2};

use super::beatmap::Beatmap;
use super::control_point::ControlPoint;
use super::hitobject::{HitObject, HitObjectKind};
use super::slider::{CurveType, SliderPath};

/// Parses a `.osu` beatmap from text.
pub fn parse_osu(text: &str) -> RuntimeResult<Beatmap> {
    let mut beatmap = Beatmap::new();
    let mut section = String::new();

    for raw in text.lines() {
        let line = raw.trim();
        if line.is_empty() || line.starts_with("//") {
            continue;
        }
        if let Some(version) = line.strip_prefix("osu file format v") {
            if let Ok(parsed) = version.trim().parse::<u32>() {
                beatmap.format_version = parsed;
            }
            continue;
        }
        if line.starts_with('[') && line.ends_with(']') {
            section = line[1..line.len() - 1].to_string();
            continue;
        }
        match section.as_str() {
            "General" => parse_general(line, &mut beatmap),
            "Metadata" => parse_metadata(line, &mut beatmap),
            "Editor" => parse_editor(line, &mut beatmap),
            "Difficulty" => parse_difficulty(line, &mut beatmap),
            "Events" => parse_event(line, &mut beatmap),
            "Colours" => parse_colour(line, &mut beatmap),
            "TimingPoints" => parse_timing_point(line, &mut beatmap),
            "HitObjects" => parse_hit_object(line, &mut beatmap),
            _ => {}
        }
    }

    beatmap
        .timing_points
        .sort_by(|a, b| a.time.partial_cmp(&b.time).unwrap());
    beatmap
        .hit_objects
        .sort_by(|a, b| a.start_time.partial_cmp(&b.start_time).unwrap());
    beatmap.apply_stacking();
    beatmap.apply_colors();
    Ok(beatmap)
}

fn split_key_value(line: &str) -> Option<(&str, &str)> {
    let (key, value) = line.split_once(':')?;
    Some((key.trim(), value.trim()))
}

fn parse_general(line: &str, beatmap: &mut Beatmap) {
    if let Some((key, value)) = split_key_value(line) {
        match key {
            "AudioFilename" => beatmap.audio_filename = value.to_string(),
            "AudioLeadIn" => beatmap.audio_lead_in = value.parse().unwrap_or(0.0),
            "PreviewTime" => beatmap.preview_time = value.parse().unwrap_or(-1.0),
            "Mode" => beatmap.mode = value.parse().unwrap_or(0),
            "StackLeniency" => beatmap.stack_leniency = value.parse().unwrap_or(0.7),
            _ => {}
        }
    }
}

fn parse_metadata(line: &str, beatmap: &mut Beatmap) {
    if let Some((key, value)) = split_key_value(line) {
        match key {
            "Title" => beatmap.title = value.to_string(),
            "TitleUnicode" => beatmap.title_unicode = value.to_string(),
            "Artist" => beatmap.artist = value.to_string(),
            "ArtistUnicode" => beatmap.artist_unicode = value.to_string(),
            "Creator" => beatmap.creator = value.to_string(),
            "Version" => beatmap.version = value.to_string(),
            "Source" => beatmap.source = value.to_string(),
            "Tags" => beatmap.tags = value.to_string(),
            "BeatmapID" => beatmap.id = value.parse().unwrap_or(0),
            "BeatmapSetID" => beatmap.beatmap_set_id = value.parse().unwrap_or(0),
            _ => {}
        }
    }
}

fn parse_editor(line: &str, beatmap: &mut Beatmap) {
    if let Some((key, value)) = split_key_value(line) {
        if key == "Bookmarks" {
            beatmap.bookmarks = value
                .split(',')
                .filter_map(|item| item.trim().parse::<f64>().ok())
                .collect();
        }
    }
}

fn parse_difficulty(line: &str, beatmap: &mut Beatmap) {
    if let Some((key, value)) = split_key_value(line) {
        match key {
            "ApproachRate" => beatmap.approach_rate = value.parse().unwrap_or(5.0),
            "CircleSize" => beatmap.circle_size = value.parse().unwrap_or(5.0),
            "OverallDifficulty" => beatmap.overall_difficulty = value.parse().unwrap_or(5.0),
            "HPDrainRate" => beatmap.hp_drain_rate = value.parse().unwrap_or(5.0),
            "SliderMultiplier" => beatmap.slider_multiplier = value.parse().unwrap_or(1.4),
            "SliderTickRate" => beatmap.slider_tick_rate = value.parse().unwrap_or(1.0),
            _ => {}
        }
    }
}

fn parse_colour(line: &str, beatmap: &mut Beatmap) {
    let Some((key, value)) = split_key_value(line) else {
        return;
    };
    if !key.starts_with("Combo") {
        return;
    }
    let channels: Vec<u8> = value
        .split(',')
        .filter_map(|channel| channel.trim().parse::<u8>().ok())
        .collect();
    if channels.len() >= 3 {
        beatmap.combo_colors.push(Color4::from_rgb(
            channels[0] as f64 / 255.0,
            channels[1] as f64 / 255.0,
            channels[2] as f64 / 255.0,
        ));
    }
}

fn parse_event(line: &str, beatmap: &mut Beatmap) {
    let fields: Vec<&str> = line.split(',').collect();
    match fields.first().map(|value| value.trim()) {
        Some("0") => {
            if beatmap.background_path.is_some() {
                return;
            }
            if let Some(filename) = fields.get(2) {
                let name = filename.trim().trim_matches('"');
                if !name.is_empty() {
                    beatmap.background_path = Some(name.to_string());
                }
            }
        }
        Some("2") => {
            let start_time = fields
                .get(1)
                .and_then(|value| value.trim().parse::<f64>().ok())
                .unwrap_or(0.0);
            let end_time = fields
                .get(2)
                .and_then(|value| value.trim().parse::<f64>().ok())
                .unwrap_or(start_time);
            if end_time >= start_time {
                beatmap.breaks.push(super::BeatmapBreak {
                    start_time,
                    end_time,
                });
            }
        }
        _ => {}
    }
}

fn parse_timing_point(line: &str, beatmap: &mut Beatmap) {
    let fields: Vec<&str> = line.split(',').collect();
    if fields.len() < 2 {
        return;
    }
    let time: f64 = fields[0].trim().parse().unwrap_or(0.0);
    let beat_length: f64 = fields[1].trim().parse().unwrap_or(0.0);
    let uninherited = fields
        .get(6)
        .map(|value| value.trim() != "0")
        .unwrap_or(beat_length > 0.0);
    let mut point = if uninherited {
        ControlPoint::new(time, beat_length, true)
    } else {
        let mut green = ControlPoint::new(time, 0.0, false);
        green.speed_multiplier = if beat_length == 0.0 {
            1.0
        } else {
            -100.0 / beat_length
        };
        green
    };
    if let Some(meter) = fields.get(2) {
        point.beat_per_measure = meter.trim().parse().unwrap_or(4);
    }
    if let Some(sample_set) = fields.get(3) {
        point.sample_set = super::SampleSet::from_index(sample_set.trim().parse().unwrap_or(1));
    }
    if let Some(custom) = fields.get(4) {
        point.custom_sample_set = custom.trim().parse().unwrap_or(0);
    }
    if let Some(volume) = fields.get(5) {
        point.volume = volume.trim().parse().unwrap_or(100.0);
    }
    if let Some(effects) = fields.get(7) {
        point.effect_flags = effects.trim().parse().unwrap_or(0);
        point.is_kiai = point.effect_flags & 1 != 0;
        point.omit_first_bar_line = point.effect_flags & 8 != 0;
    }
    beatmap.timing_points.push(point);
}

fn parse_hit_sample(
    fields: &[&str],
    index: usize,
    beatmap: &Beatmap,
    control_time: f64,
) -> (super::SampleSet, super::SampleSet, i32, f64, String) {
    let control = beatmap.control_point_at(control_time);
    let mut sample_set = control
        .map(|point| point.sample_set)
        .unwrap_or(super::SampleSet::Normal);
    let mut additions_sample_set = sample_set;
    let mut custom_sample_set = control.map(|point| point.custom_sample_set).unwrap_or(0);
    let mut volume = control.map(|point| point.volume).unwrap_or(100.0);
    let mut sample_path = String::new();
    if let Some(line) = fields.get(index) {
        let parts: Vec<&str> = line.split(':').collect();
        if let Some(value) = parts
            .first()
            .and_then(|value| value.trim().parse::<i32>().ok())
        {
            if value > 0 {
                sample_set = super::SampleSet::from_index(value);
                additions_sample_set = sample_set;
            }
        }
        if let Some(value) = parts
            .get(1)
            .and_then(|value| value.trim().parse::<i32>().ok())
        {
            if value > 0 {
                additions_sample_set = super::SampleSet::from_index(value);
            }
        }
        if let Some(value) = parts
            .get(2)
            .and_then(|value| value.trim().parse::<i32>().ok())
        {
            custom_sample_set = value;
        }
        if let Some(value) = parts
            .get(3)
            .and_then(|value| value.trim().parse::<f64>().ok())
        {
            if value > 0.0 {
                volume = value;
            }
        }
        if let Some(path) = parts.get(4) {
            sample_path = path.trim().to_string();
        }
    }
    (
        sample_set,
        additions_sample_set,
        custom_sample_set,
        volume,
        sample_path,
    )
}

fn parse_hit_object(line: &str, beatmap: &mut Beatmap) {
    let fields: Vec<&str> = line.split(',').collect();
    if fields.len() < 4 {
        return;
    }
    let x: f64 = fields[0].trim().parse().unwrap_or(0.0);
    let y: f64 = fields[1].trim().parse().unwrap_or(0.0);
    let time: f64 = fields[2].trim().parse().unwrap_or(0.0);
    let kind_bits: u32 = fields[3].trim().parse().unwrap_or(1);
    let additions: u32 = fields
        .get(4)
        .and_then(|value| value.trim().parse().ok())
        .unwrap_or(0);
    let position = Vec2::new(x, y);

    let (mut object, sample_index) = if kind_bits & 128 != 0 {
        let raw = fields.get(5).copied().unwrap_or("");
        let mut parts = raw.split(':');
        let end_time = parts
            .next()
            .and_then(|value| value.trim().parse::<f64>().ok())
            .unwrap_or(time);
        (
            HitObject::new(time, end_time, position, HitObjectKind::Hold),
            6,
        )
    } else if kind_bits & 8 != 0 {
        let end_time = fields
            .get(5)
            .and_then(|value| value.trim().parse::<f64>().ok())
            .unwrap_or(time);
        (
            HitObject::new(time, end_time, position, HitObjectKind::Spinner),
            6,
        )
    } else if kind_bits & 2 != 0 {
        let (path, end_time, repeats) = parse_slider(&fields, time, beatmap);
        let mut object = HitObject::new(time, end_time, position, HitObjectKind::Slider(path));
        object.repeats = repeats;
        (object, 10)
    } else {
        (
            HitObject::new(time, time, position, HitObjectKind::Circle),
            5,
        )
    };

    // osu! resolves default sample settings at the object's end time (+1ms
    // leniency), so a green line placed inside a slider affects its samples.
    let (sample_set, additions_sample_set, custom_sample_set, volume, sample_path) =
        parse_hit_sample(&fields, sample_index, beatmap, object.end_time + 1.0);
    object.flags = kind_bits;
    object.additions = additions;
    object.sample_set = sample_set;
    object.additions_sample_set = additions_sample_set;
    object.custom_sample_set = custom_sample_set;
    object.volume = volume;
    object.sample_path = sample_path;
    object.new_combo = kind_bits & 4 != 0;
    object.combo_offset = ((kind_bits >> 4) & 7) as i32;
    beatmap.hit_objects.push(object);
}

fn parse_slider(fields: &[&str], start_time: f64, beatmap: &Beatmap) -> (SliderPath, f64, u32) {
    let definition = fields.get(5).copied().unwrap_or("");
    let mut parts = definition.split('|');
    let curve_type = parts
        .next()
        .and_then(|value| value.chars().next())
        .and_then(CurveType::from_char)
        .unwrap_or(CurveType::Linear);

    let mut control_points = Vec::new();
    for point in parts {
        let mut coords = point.split(':');
        let px: f64 = coords.next().and_then(|v| v.parse().ok()).unwrap_or(0.0);
        let py: f64 = coords.next().and_then(|v| v.parse().ok()).unwrap_or(0.0);
        control_points.push(Vec2::new(px, py));
    }

    let slides: f64 = fields
        .get(6)
        .and_then(|v| v.trim().parse().ok())
        .unwrap_or(1.0);
    let length: f64 = fields
        .get(7)
        .and_then(|v| v.trim().parse().ok())
        .unwrap_or(0.0);

    let beat_duration = beatmap
        .timing_point_at(start_time)
        .map(|p| p.beat_duration)
        .unwrap_or(500.0);
    let speed = beatmap
        .control_point_at(start_time)
        .map(|p| {
            if p.timing_change {
                1.0
            } else {
                p.speed_multiplier
            }
        })
        .unwrap_or(1.0);
    let duration = if beatmap.slider_multiplier == 0.0 {
        0.0
    } else {
        length / (100.0 * beatmap.slider_multiplier * speed) * beat_duration * slides
    };

    let path = SliderPath::new(control_points, curve_type, length);
    (path, start_time + duration, slides.max(1.0).round() as u32)
}

/// Parses a `.osu` file from disk.
pub fn parse_osu_file(path: impl AsRef<std::path::Path>) -> RuntimeResult<Beatmap> {
    let text = osb_core::io::read_string(path)?;
    parse_osu(&text)
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::mapset::SampleSet;

    const SAMPLE: &str = "[General]\nAudioFilename: song.mp3\nMode: 0\nStackLeniency: 0.7\n\n[Difficulty]\nApproachRate: 9\nCircleSize: 4\nOverallDifficulty: 8\nSliderMultiplier: 1.8\nSliderTickRate: 1\n\n[TimingPoints]\n1000,500,4,2,0,60,1,0\n5000,-50,4,2,0,60,0,0\n\n[HitObjects]\n100,100,1000,1,0,0:0:0:0:\n200,200,1500,2,0,B|300:300|400:200,1,140\n256,192,3000,8,0,4000,0:0:0:0:\n";

    #[test]
    fn parses_metadata_and_difficulty() {
        let map = parse_osu(SAMPLE).unwrap();
        assert_eq!(map.audio_filename, "song.mp3");
        assert_eq!(map.approach_rate, 9.0);
        assert_eq!(map.circle_size, 4.0);
        assert!((map.slider_multiplier - 1.8).abs() < 1e-9);
    }

    #[test]
    fn parses_timing_points() {
        let map = parse_osu(SAMPLE).unwrap();
        assert_eq!(map.timing_points.len(), 2);
        assert!(map.timing_points[0].timing_change);
        assert!((map.bpm_at(1000.0) - 120.0).abs() < 1e-6);
        assert!(!map.timing_points[1].timing_change);
        assert!((map.timing_points[1].speed_multiplier - 2.0).abs() < 1e-9);
    }

    #[test]
    fn parses_hit_objects() {
        let map = parse_osu(SAMPLE).unwrap();
        assert_eq!(map.hit_objects.len(), 3);
        assert!(map.hit_objects[0].end_time == 1000.0);
        assert!(map.hit_objects[1].is_slider());
        assert!(map.hit_objects[1].end_time > map.hit_objects[1].start_time);
        assert!(map.hit_objects[2].is_spinner());
    }

    #[test]
    fn parses_full_metadata_editor_events_timing_and_samples() {
        let text = "osu file format v14\n\n[General]\nAudioFilename: file.mp3\n[Editor]\nBookmarks: 100, 250.5\n[Metadata]\nBeatmapID:42\nTitle:File\nArtist:Artist\nCreator:Creator\nVersion:Hard\n[Difficulty]\nHPDrainRate:7\n[Events]\n0,0,\"bg.jpg\",0,0\n2,500,1500,0\n[TimingPoints]\n1000,500,3,2,1,75,1,9\n5000,-50,3,2,1,75,0,1\n[HitObjects]\n100,100,1000,1,8,2:3:4:60:custom.wav\n";
        let map = parse_osu(text).unwrap();
        assert_eq!(map.id, 42);
        assert_eq!(map.hp_drain_rate, 7.0);
        assert_eq!(map.bookmarks, vec![100.0, 250.5]);
        assert_eq!(map.breaks.len(), 1);
        assert_eq!(map.breaks[0].start_time, 500.0);
        assert_eq!(map.breaks[0].end_time, 1500.0);
        let red = &map.timing_points[0];
        assert_eq!(red.beat_per_measure, 3);
        assert_eq!(red.sample_set, SampleSet::Soft);
        assert_eq!(red.custom_sample_set, 1);
        assert_eq!(red.volume, 75.0);
        assert!(red.is_kiai);
        assert!(red.omit_first_bar_line);
        let object = &map.hit_objects[0];
        assert_eq!(object.additions, 8);
        assert_eq!(object.flags, 1);
        assert_eq!(object.sample_set, SampleSet::Soft);
        assert_eq!(object.additions_sample_set, SampleSet::Drum);
        assert_eq!(object.custom_sample_set, 4);
        assert_eq!(object.volume, 60.0);
        assert_eq!(object.sample_path, "custom.wav");
    }

    #[test]
    fn parses_background_event() {
        let text = "[Events]\n//Background and Video events\n0,0,\"bg.jpg\",0,0\n";
        let map = parse_osu(text).unwrap();
        assert_eq!(map.background_path.as_deref(), Some("bg.jpg"));
    }
}
