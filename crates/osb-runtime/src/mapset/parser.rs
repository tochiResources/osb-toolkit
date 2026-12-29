use crate::error::RuntimeResult;
use crate::math::{Color4, Vec2};

use super::beatmap::Beatmap;
use super::control_point::{ControlPoint, SampleSet};
use super::hitobject::{HitObject, HitObjectKind, HitSample};
use super::slider::{CurveType, SliderPath};

/// The timing offset osu! applies to beatmaps older than format version 5.
pub const EARLY_VERSION_TIMING_OFFSET: f64 = 24.0;

/// Parses a `.osu` beatmap from text.
pub fn parse_osu(text: &str) -> RuntimeResult<Beatmap> {
    let text = text.strip_prefix('\u{feff}').unwrap_or(text);
    let mut beatmap = Beatmap::new();
    let format_version = text
        .lines()
        .find_map(|line| line.trim().strip_prefix("osu file format v"))
        .and_then(|value| value.trim().parse::<u32>().ok())
        .unwrap_or(0);
    beatmap.format_version = format_version;
    let timing_offset = if format_version > 0 && format_version < 5 {
        EARLY_VERSION_TIMING_OFFSET
    } else {
        0.0
    };
    let mut state = ParseState {
        default_sample_set: SampleSet::Normal,
        default_sample_volume: 100.0,
        has_approach_rate: false,
        first_object: true,
        force_new_combo: false,
        extra_combo_offset: 0,
        format_version,
        timing_offset,
    };
    let mut section = String::new();

    for raw in text.lines() {
        let section_candidate = strip_comments(raw).trim();
        if let Some(name) = section_candidate
            .strip_prefix('[')
            .and_then(|value| value.strip_suffix(']'))
        {
            section = name.to_string();
            continue;
        }
        // osu! deliberately does not strip `//` inside [Metadata] because
        // titles/artists may legitimately contain it.
        let line = if section == "Metadata" {
            raw.trim()
        } else {
            strip_comments(raw).trim()
        };
        if line.is_empty() || line.starts_with("//") {
            continue;
        }
        if let Some(version) = line.strip_prefix("osu file format v") {
            if let Ok(parsed) = version.trim().parse::<u32>() {
                beatmap.format_version = parsed;
            }
            continue;
        }
        match section.as_str() {
            "General" => parse_general(line, &mut beatmap, &mut state),
            "Metadata" => parse_metadata(line, &mut beatmap),
            "Editor" => parse_editor(line, &mut beatmap),
            "Difficulty" => parse_difficulty(line, &mut beatmap, &mut state),
            "Events" => parse_event(line, &mut beatmap, timing_offset),
            "Colours" => parse_colour(line, &mut beatmap),
            "TimingPoints" => parse_timing_point(line, &mut beatmap, &state),
            "HitObjects" => parse_hit_object(line, &mut beatmap, &mut state),
            _ => {}
        }
    }

    if !state.has_approach_rate {
        beatmap.approach_rate = beatmap.overall_difficulty;
    }
    beatmap.timing_points.sort_by(|a, b| {
        a.time
            .partial_cmp(&b.time)
            .unwrap_or(std::cmp::Ordering::Equal)
    });
    beatmap.hit_objects.sort_by(|a, b| {
        a.start_time
            .partial_cmp(&b.start_time)
            .unwrap_or(std::cmp::Ordering::Equal)
    });
    beatmap.apply_stacking();
    beatmap.apply_colors();
    Ok(beatmap)
}

struct ParseState {
    default_sample_set: SampleSet,
    default_sample_volume: f64,
    has_approach_rate: bool,
    first_object: bool,
    force_new_combo: bool,
    extra_combo_offset: i32,
    format_version: u32,
    timing_offset: f64,
}

fn strip_comments(line: &str) -> &str {
    match line.find("//") {
        Some(index) if index > 0 => &line[..index],
        _ => line,
    }
}

fn split_key_value(line: &str) -> Option<(&str, &str)> {
    let (key, value) = line.split_once(':')?;
    Some((key.trim(), value.trim()))
}

fn parse_general(line: &str, beatmap: &mut Beatmap, state: &mut ParseState) {
    if let Some((key, value)) = split_key_value(line) {
        match key {
            "AudioFilename" => beatmap.audio_filename = value.to_string(),
            "AudioLeadIn" => beatmap.audio_lead_in = value.parse().unwrap_or(0.0),
            "PreviewTime" => {
                let parsed = value.parse::<f64>().unwrap_or(-1.0);
                beatmap.preview_time = if parsed >= 0.0 {
                    parsed + state.timing_offset
                } else {
                    -1.0
                };
            }
            "Mode" => beatmap.mode = value.parse().unwrap_or(0),
            "StackLeniency" => beatmap.stack_leniency = value.parse().unwrap_or(0.7),
            "SampleSet" => {
                state.default_sample_set =
                    parse_sample_set_name(value).unwrap_or(SampleSet::Normal);
            }
            "SampleVolume" => {
                state.default_sample_volume = value
                    .parse::<i32>()
                    .map(|volume| volume.clamp(0, 100) as f64)
                    .unwrap_or(100.0);
            }
            _ => {}
        }
    }
}

fn parse_sample_set_name(value: &str) -> Option<SampleSet> {
    match value.trim().to_ascii_lowercase().as_str() {
        "none" | "0" => Some(SampleSet::None),
        "normal" | "1" => Some(SampleSet::Normal),
        "soft" | "2" => Some(SampleSet::Soft),
        "drum" | "3" => Some(SampleSet::Drum),
        _ => None,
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

fn parse_difficulty(line: &str, beatmap: &mut Beatmap, state: &mut ParseState) {
    if let Some((key, value)) = split_key_value(line) {
        match key {
            "ApproachRate" => {
                if let Ok(parsed) = value.parse::<f64>() {
                    beatmap.approach_rate = parsed;
                    state.has_approach_rate = true;
                }
            }
            "CircleSize" => beatmap.circle_size = value.parse().unwrap_or(5.0),
            "OverallDifficulty" => {
                beatmap.overall_difficulty = value.parse().unwrap_or(5.0);
                if !state.has_approach_rate {
                    beatmap.approach_rate = beatmap.overall_difficulty;
                }
            }
            "HPDrainRate" => beatmap.hp_drain_rate = value.parse().unwrap_or(5.0),
            "SliderMultiplier" => {
                beatmap.slider_multiplier = value.parse::<f64>().unwrap_or(1.4).clamp(0.4, 3.6)
            }
            "SliderTickRate" => {
                beatmap.slider_tick_rate = value.parse::<f64>().unwrap_or(1.0).clamp(0.5, 8.0)
            }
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
    let Some(channels) = parse_rgb_channels(value) else {
        return;
    };
    beatmap.combo_colors.push(Color4::from_rgb(
        channels[0] as f64 / 255.0,
        channels[1] as f64 / 255.0,
        channels[2] as f64 / 255.0,
    ));
}

fn parse_rgb_channels(value: &str) -> Option<[u8; 3]> {
    let parts: Vec<&str> = value.split(',').map(str::trim).collect();
    if parts.len() != 3 && parts.len() != 4 {
        return None;
    }
    let parse = |text: &str| text.parse::<u8>().ok();
    Some([parse(parts[0])?, parse(parts[1])?, parse(parts[2])?])
}

fn parse_event(line: &str, beatmap: &mut Beatmap, timing_offset: f64) {
    let fields: Vec<&str> = line.split(',').collect();
    match fields.first().map(|value| value.trim()) {
        Some("0") => {
            if beatmap.background_path.is_some() {
                return;
            }
            if let Some(filename) = fields.get(2) {
                let name = clean_filename(filename);
                if !name.is_empty() {
                    beatmap.background_path = Some(name);
                }
            }
        }
        Some("2") => {
            let start_time = fields
                .get(1)
                .and_then(|value| value.trim().parse::<f64>().ok())
                .unwrap_or(0.0)
                + timing_offset;
            let end_time = fields
                .get(2)
                .and_then(|value| value.trim().parse::<f64>().ok())
                .map(|value| value + timing_offset)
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

fn clean_filename(value: &str) -> String {
    value
        .trim()
        .replace("\\\\", "\\")
        .trim_matches('"')
        .replace('\\', "/")
}

fn parse_int(value: &str) -> i32 {
    value
        .trim()
        .parse::<i64>()
        .map(|parsed| parsed.clamp(i32::MIN as i64, i32::MAX as i64) as i32)
        .unwrap_or(0)
}

fn parse_timing_point(line: &str, beatmap: &mut Beatmap, state: &ParseState) {
    let fields: Vec<&str> = line.split(',').collect();
    if fields.len() < 2 {
        return;
    }
    let time = fields[0].trim().parse::<f64>().unwrap_or(0.0) + state.timing_offset;
    let beat_length: f64 = fields[1].trim().parse().unwrap_or(0.0);
    let timing_change = fields
        .get(6)
        .map(|value| value.trim().starts_with('1'))
        .unwrap_or(true);
    let meter = match fields.get(2).map(|value| value.trim()) {
        Some(value) if value.starts_with('0') => 4,
        Some(value) => value.parse::<i32>().unwrap_or(4),
        None => 4,
    };
    let normalize_set = |set: SampleSet| match set {
        SampleSet::None => SampleSet::Normal,
        other => other,
    };
    let sample_set = fields
        .get(3)
        .map(|value| normalize_set(SampleSet::from_index(parse_int(value))))
        .unwrap_or_else(|| normalize_set(state.default_sample_set));
    let custom_sample_set = fields.get(4).map(|value| parse_int(value)).unwrap_or(0);
    let volume = fields
        .get(5)
        .and_then(|value| value.trim().parse::<f64>().ok())
        .unwrap_or(state.default_sample_volume)
        .clamp(0.0, 100.0);
    let effect_flags = fields.get(7).map(|value| parse_int(value)).unwrap_or(0);

    let mut point = if timing_change {
        if beat_length.is_nan() {
            return;
        }
        // TimingControlPoint.BeatLengthBindable clamps to 6..=60000ms.
        ControlPoint::new(time, beat_length.clamp(6.0, 60_000.0), true)
    } else {
        let speed = if beat_length < 0.0 {
            100.0 / -beat_length
        } else {
            1.0
        };
        let speed = if speed.is_finite() { speed } else { 1.0 };
        let mut green = ControlPoint::new(time, 0.0, false);
        green.speed_multiplier = speed.clamp(0.1, 10.0);
        green
    };
    point.beat_per_measure = meter;
    point.sample_set = sample_set;
    point.custom_sample_set = custom_sample_set;
    point.volume = volume;
    point.effect_flags = effect_flags;
    point.is_kiai = effect_flags & 1 != 0;
    point.omit_first_bar_line = effect_flags & 8 != 0;
    beatmap.timing_points.push(point);
}

#[derive(Debug, Clone, Default)]
struct SampleBankInfo {
    bank_for_normal: Option<SampleSet>,
    bank_for_additions: Option<SampleSet>,
    custom_sample_bank: i32,
    volume: f64,
    filename: Option<String>,
}

fn read_custom_sample_banks(raw: &str, bank_info: &mut SampleBankInfo, banks_only: bool) {
    if raw.is_empty() {
        return;
    }
    let parts: Vec<&str> = raw.split(':').collect();
    let bank = parse_int(parts.first().copied().unwrap_or(""));
    let add_bank = parse_int(parts.get(1).copied().unwrap_or(""));
    bank_info.bank_for_normal = (bank > 0).then(|| SampleSet::from_index(bank));
    bank_info.bank_for_additions = if add_bank > 0 {
        Some(SampleSet::from_index(add_bank))
    } else {
        bank_info.bank_for_normal
    };
    if banks_only {
        return;
    }
    if let Some(value) = parts.get(2) {
        bank_info.custom_sample_bank = parse_int(value);
    }
    if let Some(value) = parts.get(3) {
        bank_info.volume = parse_int(value).max(0) as f64;
    }
    if let Some(value) = parts.get(4) {
        let value = value.trim();
        bank_info.filename = (!value.is_empty()).then(|| value.to_string());
    }
}

fn resolve_sample(node_type: u32, bank: &SampleBankInfo, control: &ControlPoint) -> HitSample {
    let filename = bank.filename.clone().unwrap_or_default();
    if filename.is_empty() {
        HitSample {
            additions: node_type,
            sample_set: bank.bank_for_normal.unwrap_or(control.sample_set),
            additions_sample_set: bank.bank_for_additions.unwrap_or(control.sample_set),
            custom_sample_set: if bank.custom_sample_bank > 0 {
                bank.custom_sample_bank
            } else {
                control.custom_sample_set
            },
            volume: if bank.volume > 0.0 {
                bank.volume
            } else {
                control.volume
            },
            sample_path: String::new(),
        }
    } else {
        // `FileHitSampleInfo` forces custom sample bank 1 so the mapset skin
        // is consulted for the file, while the bank/volume are inherited from
        // the sample control point where unset.
        HitSample {
            additions: node_type,
            sample_set: SampleSet::Normal,
            additions_sample_set: bank.bank_for_additions.unwrap_or(control.sample_set),
            custom_sample_set: 1,
            volume: if bank.volume > 0.0 {
                bank.volume
            } else {
                control.volume
            },
            sample_path: filename,
        }
    }
}

fn default_control_point(beatmap: &Beatmap, time: f64) -> ControlPoint {
    beatmap
        .control_point_at(time)
        .copied()
        .unwrap_or_else(|| ControlPoint::new(0.0, 500.0, true))
}

fn apply_sample_fields(object: &mut HitObject, sample: &HitSample) {
    object.sample_set = sample.sample_set;
    object.additions_sample_set = sample.additions_sample_set;
    object.custom_sample_set = sample.custom_sample_set;
    object.volume = sample.volume;
    object.sample_path = sample.sample_path.clone();
}

fn parse_hit_object(line: &str, beatmap: &mut Beatmap, state: &mut ParseState) {
    let fields: Vec<&str> = line.split(',').collect();
    if fields.len() < 4 {
        return;
    }
    let x = fields[0].trim().parse::<f64>().unwrap_or(0.0).trunc();
    let y = fields[1].trim().parse::<f64>().unwrap_or(0.0).trunc();
    let start_time = fields[2].trim().parse::<f64>().unwrap_or(0.0) + state.timing_offset;
    let kind_bits: u32 = fields[3].trim().parse().unwrap_or(1);
    let additions: u32 = fields
        .get(4)
        .and_then(|value| value.trim().parse().ok())
        .unwrap_or(0);
    let position = Vec2::new(x, y);

    let raw_new_combo = kind_bits & 4 != 0;
    let raw_combo_offset = ((kind_bits >> 4) & 7) as i32;

    let (mut object, sample_bank, mut slider_node_meta) = if kind_bits & 128 != 0 {
        let raw = fields.get(5).copied().unwrap_or("");
        let mut parts = raw.splitn(2, ':');
        let end_raw = parts
            .next()
            .and_then(|value| value.trim().parse::<f64>().ok())
            .unwrap_or(start_time);
        let end_time = (end_raw + state.timing_offset).max(start_time);
        let mut bank = SampleBankInfo::default();
        read_custom_sample_banks(parts.next().unwrap_or(""), &mut bank, false);
        let new_combo = state.first_object || raw_new_combo || state.force_new_combo;
        let combo_offset = raw_combo_offset + state.extra_combo_offset;
        state.force_new_combo = false;
        state.extra_combo_offset = 0;
        let mut object = HitObject::new(start_time, end_time, position, HitObjectKind::Hold);
        object.new_combo = new_combo;
        object.combo_offset = combo_offset;
        (object, bank, None)
    } else if kind_bits & 8 != 0 {
        let end_raw = fields
            .get(5)
            .and_then(|value| value.trim().parse::<f64>().ok())
            .unwrap_or(start_time);
        let end_time = (end_raw + state.timing_offset).max(start_time);
        let mut bank = SampleBankInfo::default();
        read_custom_sample_banks(fields.get(6).copied().unwrap_or(""), &mut bank, false);
        // ConvertSpinner never starts a combo itself; it forces the next
        // non-spinner to start one (v8 and below also force it for a new-combo
        // flag on the spinner) and accumulates its combo offset.
        state.force_new_combo |= state.format_version <= 8 || raw_new_combo;
        state.extra_combo_offset += raw_combo_offset;
        (
            HitObject::new(
                start_time,
                end_time,
                Vec2::new(256.0, 192.0),
                HitObjectKind::Spinner,
            ),
            bank,
            None,
        )
    } else if kind_bits & 2 != 0 {
        let Some((path, duration, repeats, node_meta)) =
            parse_slider(&fields, start_time, position, beatmap, state)
        else {
            return;
        };
        let end_time = start_time + duration;
        let mut bank = SampleBankInfo::default();
        read_custom_sample_banks(fields.get(10).copied().unwrap_or(""), &mut bank, true);
        let new_combo = state.first_object || raw_new_combo || state.force_new_combo;
        let combo_offset = raw_combo_offset + state.extra_combo_offset;
        state.force_new_combo = false;
        state.extra_combo_offset = 0;
        let mut object =
            HitObject::new(start_time, end_time, position, HitObjectKind::Slider(path));
        object.repeats = repeats;
        object.new_combo = new_combo;
        object.combo_offset = combo_offset;
        (object, bank, Some(node_meta))
    } else {
        let mut bank = SampleBankInfo::default();
        read_custom_sample_banks(fields.get(5).copied().unwrap_or(""), &mut bank, false);
        let new_combo = state.first_object || raw_new_combo || state.force_new_combo;
        let combo_offset = raw_combo_offset + state.extra_combo_offset;
        state.force_new_combo = false;
        state.extra_combo_offset = 0;
        let mut object = HitObject::new(start_time, start_time, position, HitObjectKind::Circle);
        object.new_combo = new_combo;
        object.combo_offset = combo_offset;
        (object, bank, None)
    };

    state.first_object = false;
    let end_time = object.end_time;
    let default_sample = resolve_sample(
        additions,
        &sample_bank,
        &default_control_point(beatmap, end_time + 1.0),
    );
    apply_sample_fields(&mut object, &default_sample);
    object.flags = kind_bits;
    object.additions = additions;
    if let Some(meta) = slider_node_meta.take() {
        let spans = object.repeats.max(1);
        let span_duration = (end_time - start_time).max(0.0) / spans as f64;
        object.node_samples = meta
            .node_sound_types
            .iter()
            .enumerate()
            .map(|(index, node_type)| {
                let time = start_time + index as f64 * span_duration + 1.0;
                let control = default_control_point(beatmap, time);
                let bank = meta
                    .node_banks
                    .get(index)
                    .cloned()
                    .unwrap_or_else(|| sample_bank.clone());
                resolve_sample(*node_type, &bank, &control)
            })
            .collect();
    }
    beatmap.hit_objects.push(object);
}

struct SliderNodeMeta {
    node_sound_types: Vec<u32>,
    node_banks: Vec<SampleBankInfo>,
}

fn parse_slider(
    fields: &[&str],
    start_time: f64,
    position: Vec2,
    beatmap: &Beatmap,
    state: &ParseState,
) -> Option<(SliderPath, f64, u32, SliderNodeMeta)> {
    let definition = fields.get(5).copied().unwrap_or("");
    let slides = fields
        .get(6)
        .and_then(|value| value.trim().parse::<i32>().ok())
        .unwrap_or(1);
    if slides > 9000 {
        return None;
    }
    let spans = slides.max(1) as u32;
    let expected_length = fields
        .get(7)
        .and_then(|value| value.trim().parse::<f64>().ok())
        .map(|value| value.max(0.0))
        .unwrap_or(0.0);

    let path = parse_slider_path(
        definition,
        position,
        expected_length,
        beatmap.format_version,
    );
    let beat_length = beatmap
        .timing_point_at(start_time)
        .map(|point| point.beat_duration)
        .unwrap_or(500.0);
    let speed = beatmap
        .control_point_at(start_time)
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
    let velocity = (100.0 * beatmap.slider_multiplier * speed) / beat_length;
    let duration = if velocity.is_finite() && velocity > 0.0 && beatmap.slider_multiplier > 0.0 {
        spans as f64 * path.distance() / velocity
    } else {
        0.0
    };

    let node_count = spans as usize + 1;
    let mut default_bank = SampleBankInfo::default();
    read_custom_sample_banks(
        fields.get(10).copied().unwrap_or(""),
        &mut default_bank,
        true,
    );
    let mut node_banks = vec![default_bank.clone(); node_count];
    if let Some(edge_sets) = fields
        .get(9)
        .map(|value| value.trim())
        .filter(|v| !v.is_empty())
    {
        for (index, set) in edge_sets.split('|').enumerate() {
            if index >= node_count {
                break;
            }
            let mut bank = node_banks[index].clone();
            read_custom_sample_banks(set, &mut bank, false);
            node_banks[index] = bank;
        }
    }
    let default_type: u32 = fields
        .get(4)
        .and_then(|value| value.trim().parse().ok())
        .unwrap_or(0);
    let mut node_sound_types = vec![default_type; node_count];
    if let Some(edge_sounds) = fields
        .get(8)
        .map(|value| value.trim())
        .filter(|v| !v.is_empty())
    {
        for (index, sound) in edge_sounds.split('|').enumerate() {
            if index >= node_count {
                break;
            }
            node_sound_types[index] = sound.trim().parse::<i64>().unwrap_or(0).max(0) as u32;
        }
    }

    let _ = state;
    Some((
        path,
        duration,
        spans,
        SliderNodeMeta {
            node_sound_types,
            node_banks,
        },
    ))
}

fn path_type_from_descriptor(value: &str) -> CurveType {
    match value.trim().chars().next().map(|c| c.to_ascii_uppercase()) {
        Some('L') => CurveType::Linear,
        Some('B') => CurveType::Bezier,
        Some('C') | None => CurveType::Catmull,
        Some('P') => CurveType::Perfect,
        Some(_) => CurveType::Catmull,
    }
}

fn parse_slider_point(token: &str, position: Vec2) -> Vec2 {
    let mut coords = token.trim().split(':');
    let coordinate = |value: Option<&str>| {
        value
            .and_then(|value| value.trim().parse::<f64>().ok())
            .filter(|value| value.is_finite())
            .unwrap_or(0.0)
            .trunc()
    };
    let x = coordinate(coords.next());
    let y = coordinate(coords.next());
    Vec2::new(x - position.x, y - position.y)
}

fn convert_slider_points(
    tokens: &[&str],
    end_point: Option<&str>,
    first: bool,
    position: Vec2,
    format_version: u32,
) -> Option<(Vec<Vec2>, Vec<Option<CurveType>>)> {
    if tokens.is_empty() {
        return None;
    }
    let mut vertices: Vec<(Vec2, Option<CurveType>)> = Vec::new();
    if first {
        vertices.push((Vec2::ZERO, None));
    }
    for token in tokens.iter().skip(1) {
        vertices.push((parse_slider_point(token, position), None));
    }
    let end_point_length = if let Some(end) = end_point {
        vertices.push((parse_slider_point(end, position), None));
        1usize
    } else {
        0usize
    };
    if vertices.is_empty() {
        return None;
    }

    let mut curve_type = path_type_from_descriptor(tokens[0]);
    if curve_type == CurveType::Perfect {
        if vertices.len() != 3 {
            curve_type = CurveType::Bezier;
        } else {
            let a = vertices[0].0;
            let b = vertices[1].0;
            let c = vertices[2].0;
            let cross = (b.y - a.y) * (c.x - a.x) - (b.x - a.x) * (c.y - a.y);
            if cross.abs() <= 1e-9 {
                curve_type = CurveType::Linear;
            }
        }
    }
    vertices[0].1 = Some(curve_type);

    let mut points = Vec::new();
    let mut types = Vec::new();
    let mut append = |start: usize, end: usize, vertices: &[(Vec2, Option<CurveType>)]| {
        for (point, kind) in &vertices[start..end] {
            points.push(*point);
            types.push(*kind);
        }
    };
    let limit = vertices.len() - end_point_length;
    let mut start_index = 0usize;
    let mut end_index = 0usize;
    loop {
        end_index += 1;
        if end_index >= limit {
            break;
        }
        if vertices[end_index].0 != vertices[end_index - 1].0 {
            continue;
        }
        // Legacy Catmull sliders do not have multiple implicit segments, so
        // adjacent duplicate-point splits are merged (except the initial one).
        if curve_type == CurveType::Catmull && end_index > 1 && format_version < 128 {
            continue;
        }
        // The last control point of a segment cannot start a new implicit
        // segment.
        if end_index == limit.saturating_sub(1) && end_index > 0 {
            continue;
        }
        vertices[end_index - 1].1 = Some(curve_type);
        append(start_index, end_index, &vertices);
        start_index = end_index + 1;
    }
    if limit > start_index {
        append(start_index, limit, &vertices);
    }
    Some((points, types))
}

/// Parses an `.osu` slider path definition (`B|100:100|200:0`) into control
/// points with per-point path-type descriptors. Mirrors osu!'s
/// `convertPathString` / `convertPoints` including implicit repeated-point
/// segments, explicit `|X|` descriptors and PerfectCurve edge-case rules.
fn parse_slider_path(
    definition: &str,
    position: Vec2,
    expected_length: f64,
    format_version: u32,
) -> SliderPath {
    let tokens: Vec<&str> = definition.split('|').collect();
    let mut points = Vec::new();
    let mut types = Vec::new();
    let mut start_index = 0usize;
    let mut first = true;
    let mut end_index = 0usize;
    loop {
        end_index += 1;
        if end_index >= tokens.len() {
            break;
        }
        if tokens[end_index].trim().len() > 1 {
            continue;
        }
        let end_point = (end_index + 1 < tokens.len()).then_some(tokens[end_index + 1]);
        if let Some((segment_points, segment_types)) = convert_slider_points(
            &tokens[start_index..end_index],
            end_point,
            first,
            position,
            format_version,
        ) {
            points.extend(segment_points);
            types.extend(segment_types);
        }
        start_index = end_index;
        first = false;
    }
    if end_index > start_index {
        if let Some((segment_points, segment_types)) = convert_slider_points(
            &tokens[start_index..end_index],
            None,
            first,
            position,
            format_version,
        ) {
            points.extend(segment_points);
            types.extend(segment_types);
        }
    }
    if points.is_empty() {
        points.push(Vec2::ZERO);
        types.push(Some(CurveType::Catmull));
    }
    SliderPath::from_types(points, types, expected_length)
}

/// Parses a `.osu` file from disk.
pub fn parse_osu_file(path: impl AsRef<std::path::Path>) -> RuntimeResult<Beatmap> {
    let text = osb_core::io::read_string(path)?;
    parse_osu(&text)
}

#[cfg(test)]
mod tests {
    use super::*;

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
        assert_eq!(map.hit_objects[0].end_time, 1000.0);
        assert!(map.hit_objects[1].is_slider());
        assert!(map.hit_objects[1].end_time > map.hit_objects[1].start_time);
        assert!(map.hit_objects[2].is_spinner());
        assert_eq!(map.hit_objects[2].position, Vec2::new(256.0, 192.0));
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
        // A custom sample file becomes a FileHitSampleInfo: its normal bank is
        // the default bank and its custom sample bank is forced to 1.
        assert_eq!(object.sample_set, SampleSet::Normal);
        assert_eq!(object.additions_sample_set, SampleSet::Drum);
        assert_eq!(object.custom_sample_set, 1);
        assert_eq!(object.volume, 60.0);
        assert_eq!(object.sample_path, "custom.wav");
    }

    #[test]
    fn parses_background_event() {
        let text = "[Events]\n//Background and Video events\n0,0,\"bg.jpg\",0,0\n";
        let map = parse_osu(text).unwrap();
        assert_eq!(map.background_path.as_deref(), Some("bg.jpg"));
    }

    #[test]
    fn applies_legacy_offsets_clamps_and_approach_rate_default() {
        let text = "osu file format v4\n\n[General]\nAudioFilename: song.mp3\nPreviewTime: 5000\nSampleSet: Soft\nSampleVolume: 70\n\n[Difficulty]\nOverallDifficulty: 8\nSliderMultiplier: 9\nSliderTickRate: 0.1\n\n[Events]\n2,100,200,0\n\n[TimingPoints]\n100,500,4\n\n[HitObjects]\n100,100,1000,1,0,0:0:0:0:\n";
        let map = parse_osu(text).unwrap();
        assert_eq!(map.approach_rate, 8.0);
        assert!((map.slider_multiplier - 3.6).abs() < 1e-9);
        assert!((map.slider_tick_rate - 0.5).abs() < 1e-9);
        assert_eq!(map.preview_time, 5024.0);
        assert_eq!(map.breaks[0].start_time, 124.0);
        assert_eq!(map.breaks[0].end_time, 224.0);
        assert_eq!(map.timing_points[0].time, 124.0);
        assert_eq!(map.timing_points[0].sample_set, SampleSet::Soft);
        assert_eq!(map.timing_points[0].volume, 70.0);
        assert_eq!(map.hit_objects[0].start_time, 1024.0);
    }

    #[test]
    fn parses_relative_slider_path_and_per_node_samples() {
        let text = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\n\n[TimingPoints]\n0,500,4,2,0,80,1,0\n1000,-100,4,2,0,60,0,0\n\n[HitObjects]\n200,200,1000,2,0,B|300:300|400:200,2,140,0|8|0,0:0|2:0:2:50|0:0,0:0:0:0:\n";
        let map = parse_osu(text).unwrap();
        let object = &map.hit_objects[0];
        assert_eq!(object.repeats, 2);
        let HitObjectKind::Slider(path) = &object.kind else {
            panic!("expected slider");
        };
        assert_eq!(path.control_points[0], Vec2::ZERO);
        assert_eq!(path.control_points[1], Vec2::new(100.0, 100.0));
        assert_eq!(path.control_points[2], Vec2::new(200.0, 0.0));
        assert!((path.distance() - 140.0).abs() < 1e-6);
        assert_eq!(object.node_samples.len(), 3);
        assert_eq!(object.node_samples[0].additions, 0);
        assert_eq!(object.node_samples[1].additions, 8);
        assert_eq!(object.node_samples[1].sample_set, SampleSet::Soft);
        assert_eq!(object.node_samples[1].custom_sample_set, 2);
        assert_eq!(object.node_samples[1].volume, 50.0);
        // End sample falls on the green line at 1000ms -> 60% volume.
        assert_eq!(object.node_samples[2].volume, 60.0);
        // Slider path starts at the object position.
        assert!((object.position_at_time(object.start_time).x - 200.0).abs() < 1e-9);
        assert!((object.position_at_time(object.end_time).x - 200.0).abs() < 1e-6);
    }

    #[test]
    fn parses_multi_segment_slider_curve_type_descriptors() {
        let text = r#"osu file format v128

[HitObjects]
63,301,1000,6,0,P|224:57|B|439:298|131:316|322:169|155:194,1,1040,0|0,0:0|0:0,0:0:0:0:
32,192,3000,6,0,B|32:384|256:384|256:192|256:192|256:0|512:0|512:192,1,800
0,0,5000,2,0,B|1:1|2:2|3:3|3:3|B|4:4|5:5,2,200
0,0,6000,2,0,P|75:145|170:75|170:75|300:145|410:20,1,475,0:0:0:0:
0,0,7000,2,0,P|75:145|P|170:75|300:145|410:20,1,650,0:0:0:0:
"#;
        let map = parse_osu(text).unwrap();
        let path = |index: usize| match &map.hit_objects[index].kind {
            HitObjectKind::Slider(path) => path,
            _ => panic!("expected slider"),
        };

        let first = path(0);
        assert_eq!(
            first.control_points,
            vec![
                Vec2::new(0.0, 0.0),
                Vec2::new(161.0, -244.0),
                Vec2::new(376.0, -3.0),
                Vec2::new(68.0, 15.0),
                Vec2::new(259.0, -132.0),
                Vec2::new(92.0, -107.0),
            ]
        );
        assert_eq!(
            first.control_point_types,
            vec![
                Some(CurveType::Perfect),
                None,
                Some(CurveType::Bezier),
                None,
                None,
                None,
            ]
        );
        assert_eq!(
            first.segments(),
            vec![(0, CurveType::Perfect), (2, CurveType::Bezier)]
        );
        assert_eq!(first.curve_type, CurveType::Perfect);

        // Duplicate control points begin a new implicit segment of the same
        // type, with the duplicate itself collapsed.
        let implicit = path(1);
        assert_eq!(
            implicit.control_points,
            vec![
                Vec2::new(0.0, 0.0),
                Vec2::new(0.0, 192.0),
                Vec2::new(224.0, 192.0),
                Vec2::new(224.0, 0.0),
                Vec2::new(224.0, -192.0),
                Vec2::new(480.0, -192.0),
                Vec2::new(480.0, 0.0),
            ]
        );
        assert_eq!(
            implicit.control_point_types,
            vec![
                Some(CurveType::Bezier),
                None,
                None,
                Some(CurveType::Bezier),
                None,
                None,
                None,
            ]
        );

        // Explicit descriptor after a duplicated control point.
        let explicit = path(2);
        assert_eq!(
            explicit.control_points,
            vec![
                Vec2::new(0.0, 0.0),
                Vec2::new(1.0, 1.0),
                Vec2::new(2.0, 2.0),
                Vec2::new(3.0, 3.0),
                Vec2::new(3.0, 3.0),
                Vec2::new(4.0, 4.0),
                Vec2::new(5.0, 5.0),
            ]
        );
        assert_eq!(explicit.control_point_types[3], None);
        assert_eq!(explicit.control_point_types[5], Some(CurveType::Bezier));

        // An implicit perfect-curve multi-segment falls back to Bezier, while
        // explicit PerfectCurve descriptors stay Perfect.
        let implicit_perfect = path(3);
        assert_eq!(implicit_perfect.curve_type, CurveType::Bezier);
        assert_eq!(
            implicit_perfect.control_point_types[2],
            Some(CurveType::Bezier)
        );
        let explicit_perfect = path(4);
        assert_eq!(explicit_perfect.curve_type, CurveType::Perfect);
        assert_eq!(
            explicit_perfect.segments(),
            vec![(0, CurveType::Perfect), (2, CurveType::Perfect)]
        );
    }

    #[test]
    fn legacy_catmull_implicit_duplicate_segments_stay_merged() {
        let text =
            "[HitObjects]\n200,304,23875,6,0,C|288:304|288:304|288:208|288:208|352:208,1,260,8|0\n";
        let legacy = parse_osu(text).unwrap();
        let HitObjectKind::Slider(path) = &legacy.hit_objects[0].kind else {
            panic!("expected slider");
        };
        // Legacy versions merge adjacent implicit Catmull segments.
        assert_eq!(path.control_points.len(), 6);
        assert_eq!(path.control_points[0], Vec2::ZERO);
        assert_eq!(
            path.control_point_types
                .iter()
                .filter(|kind| kind.is_some())
                .count(),
            1
        );
        assert_eq!(path.control_point_types[0], Some(CurveType::Catmull));

        let current = parse_osu(&format!("osu file format v128\n{text}")).unwrap();
        let HitObjectKind::Slider(path) = &current.hit_objects[0].kind else {
            panic!("expected slider");
        };
        assert_eq!(path.control_points.len(), 4);
        assert_eq!(
            path.control_point_types,
            vec![
                Some(CurveType::Catmull),
                Some(CurveType::Catmull),
                Some(CurveType::Catmull),
                None,
            ]
        );
    }

    #[test]
    fn preserves_metadata_comments_and_clamps_timing_and_volume() {
        let text = "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nSampleVolume: 150\n\n[Metadata]\nTitle: AC//DC\nArtist: A//B\n\n[TimingPoints]\n0,1,4,1,0,150,1,0\n1000,100000,4,1,0,-5,1,0\n";
        let map = parse_osu(text).unwrap();
        assert_eq!(map.title, "AC//DC");
        assert_eq!(map.artist, "A//B");
        assert_eq!(map.timing_points[0].beat_duration, 6.0);
        assert_eq!(map.timing_points[0].volume, 100.0);
        assert_eq!(map.timing_points[1].beat_duration, 60_000.0);
        assert_eq!(map.timing_points[1].volume, 0.0);
    }

    #[test]
    fn spinner_new_combo_and_combo_offset_apply_to_the_next_object() {
        let text = "osu file format v14\n\n[TimingPoints]\n0,500,4,1,0,100,1,0\n\n[HitObjects]\n100,100,1000,1,0\n256,192,2000,28,0,3000\n100,100,4000,1,0\n100,100,5000,1,0\n";
        let map = parse_osu(text).unwrap();
        assert!(map.hit_objects[0].new_combo);
        assert!(!map.hit_objects[1].new_combo);
        // Spinner had ComboOffset=1, so the next object gets offset 1 and a new combo.
        assert!(map.hit_objects[2].new_combo);
        assert_eq!(map.hit_objects[2].combo_offset, 1);
        assert!(!map.hit_objects[3].new_combo);
    }
}
