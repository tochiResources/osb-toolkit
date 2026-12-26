//! Wire shapes for the parsed beatmap (`[General]`, `[TimingPoints]`,
//! `[HitObjects]`).

pub use osb_runtime::mapset::SampleSet;
use osb_runtime::mapset::{
    Beatmap as RuntimeBeatmap, BeatmapBreak as RuntimeBeatmapBreak,
    ControlPoint as RuntimeControlPoint,
};
use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::{HitObjectKind, SliderCurveType};
use crate::math::{Color4, Vector2};

/// A timing or difficulty control point.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ControlPoint {
    /// The point's start time in milliseconds.
    pub time: f64,
    /// Beat duration in milliseconds (only meaningful on red lines).
    pub beat_duration: f64,
    /// Slider velocity multiplier (`1.0` on red lines).
    pub speed_multiplier: f64,
    /// Tempo in beats per minute derived from the beat duration.
    pub bpm: f64,
    /// Beats per measure (`meter`).
    pub beat_per_measure: i32,
    /// The sample set for hit objects under this point.
    pub sample_set: SampleSet,
    /// The custom sample-set index.
    pub custom_sample_set: i32,
    /// The default sample volume (`0..=100`).
    pub volume: f64,
    /// Whether this is a red (uninherited) line.
    pub timing_change: bool,
    /// Whether kiai time is active.
    pub is_kiai: bool,
    /// Whether the first bar line is omitted.
    pub omit_first_bar_line: bool,
    /// The osu! effect flags bitfield.
    pub effect_flags: i32,
}

impl From<&RuntimeControlPoint> for ControlPoint {
    fn from(point: &RuntimeControlPoint) -> Self {
        ControlPoint {
            time: point.time,
            beat_duration: point.beat_duration,
            speed_multiplier: point.speed_multiplier,
            bpm: point.bpm(),
            beat_per_measure: point.beat_per_measure,
            sample_set: point.sample_set,
            custom_sample_set: point.custom_sample_set,
            volume: point.volume,
            timing_change: point.timing_change,
            is_kiai: point.is_kiai,
            omit_first_bar_line: point.omit_first_bar_line,
            effect_flags: point.effect_flags,
        }
    }
}

/// One resolved sample specification for a hit object or slider node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct HitSample {
    /// The raw osu! hit-sound bitfield for this node.
    pub additions: u32,
    /// The effective sample set for the normal sample.
    pub sample_set: SampleSet,
    /// The effective sample set for the hitsound additions.
    pub additions_sample_set: SampleSet,
    /// The effective custom sample-set index (suffix used when `>= 2`).
    pub custom_sample_set: i32,
    /// The effective sample volume (`0..=100`).
    pub volume: f64,
    /// The optional custom sample filename.
    pub sample_path: String,
}

impl From<&osb_runtime::mapset::HitSample> for HitSample {
    fn from(sample: &osb_runtime::mapset::HitSample) -> Self {
        HitSample {
            additions: sample.additions,
            sample_set: sample.sample_set,
            additions_sample_set: sample.additions_sample_set,
            custom_sample_set: sample.custom_sample_set,
            volume: sample.volume,
            sample_path: sample.sample_path.clone(),
        }
    }
}

impl HitSample {
    pub fn to_runtime(&self) -> osb_runtime::mapset::HitSample {
        osb_runtime::mapset::HitSample {
            additions: self.additions,
            sample_set: self.sample_set,
            additions_sample_set: self.additions_sample_set,
            custom_sample_set: self.custom_sample_set,
            volume: self.volume,
            sample_path: self.sample_path.clone(),
        }
    }
}

/// A single beatmap hit object.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct HitObject {
    /// The object's start time in milliseconds.
    pub start_time: f64,
    /// The object's end time in milliseconds (equal to `start_time` for circles).
    pub end_time: f64,
    /// Horizontal playfield position in osu! pixels.
    pub x: f64,
    /// Vertical playfield position in osu! pixels.
    pub y: f64,
    /// The object kind.
    pub kind: HitObjectKind,
    /// The raw osu! object-type/flags bitfield.
    pub flags: u32,
    /// The raw osu! hit-sound bitfield.
    pub additions: u32,
    /// The sample set used by the object.
    pub sample_set: SampleSet,
    /// The sample set used by the object's hitsound additions.
    pub additions_sample_set: SampleSet,
    /// The custom sample-set index.
    pub custom_sample_set: i32,
    /// The sample volume (`0..=100`).
    pub volume: f64,
    /// The optional custom sample filename.
    pub sample_path: String,
    /// Resolved per-node samples for sliders (head, repeats..., tail).
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub node_samples: Vec<HitSample>,
    /// Whether the object starts a new combo.
    pub new_combo: bool,
    /// The combo offset encoded in the object flags (`0..=7`).
    pub combo_offset: i32,
    /// The one-based combo number.
    pub combo_index: i32,
    /// The combo color index.
    pub color_index: i32,
    /// The stacking height used for visual offsets.
    pub stack_height: i32,
    /// The visual stacking offset in storyboard pixels.
    pub stack_offset: Vector2,
    /// The object's position at its end time.
    pub end_position: Vector2,
    /// The combo color assigned to the object.
    pub color: Color4,
    /// Slider geometry, when the object is a slider.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub slider: Option<SliderData>,
}

/// One curve-type segment of a slider path.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SliderSegment {
    /// Index into `controlPoints` where this segment begins (the segment runs
    /// through the next segment's start index, inclusive).
    pub start_index: u32,
    /// The segment's curve type.
    pub curve_type: SliderCurveType,
}

/// The geometry a slider needs to be written back to `.osu`.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SliderData {
    /// The first segment's curve type.
    pub curve_type: SliderCurveType,
    /// The explicit per-segment curve-type descriptors in path order. Always
    /// starts at index `0`; a new entry marks a shared control point where the
    /// next segment starts with its own curve type.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub segments: Vec<SliderSegment>,
    /// The control points, relative to the object's start position. The first
    /// point is the implicit `(0, 0)` slider start.
    pub control_points: Vec<Vector2>,
    /// The number of slides (osu! `slides`).
    pub repeats: u32,
    /// The pixel length.
    pub pixel_length: f64,
    /// The number of slider travel segments.
    pub travel_count: u32,
    /// The number of repeats after the initial slide.
    pub repeat_count: u32,
    /// The duration of one travel segment in milliseconds.
    pub travel_duration: f64,
    /// The final slider tip position.
    pub tip_position: Vector2,
}

fn slider_curve_type(curve: osb_runtime::mapset::CurveType) -> SliderCurveType {
    match curve {
        osb_runtime::mapset::CurveType::Linear => SliderCurveType::Linear,
        osb_runtime::mapset::CurveType::Bezier => SliderCurveType::Bezier,
        osb_runtime::mapset::CurveType::Catmull => SliderCurveType::Catmull,
        osb_runtime::mapset::CurveType::Perfect => SliderCurveType::Perfect,
    }
}

fn runtime_curve_type(curve: SliderCurveType) -> osb_runtime::mapset::CurveType {
    match curve {
        SliderCurveType::Linear => osb_runtime::mapset::CurveType::Linear,
        SliderCurveType::Bezier => osb_runtime::mapset::CurveType::Bezier,
        SliderCurveType::Catmull => osb_runtime::mapset::CurveType::Catmull,
        SliderCurveType::Perfect => osb_runtime::mapset::CurveType::Perfect,
    }
}

impl From<&osb_runtime::mapset::HitObject> for HitObject {
    fn from(hit_object: &osb_runtime::mapset::HitObject) -> Self {
        let travel_count = hit_object.repeats.max(1);
        let duration = (hit_object.end_time - hit_object.start_time).max(0.0);
        // Matches osu!'s `OsuHitObject.EndPosition` / `Slider.EndPosition`:
        // for a slider this is always the tip at path progress 1 (independent
        // of repeat count), not the position at the end time.
        let end = match &hit_object.kind {
            osb_runtime::mapset::HitObjectKind::Slider(path) => {
                hit_object.position + path.position_at(1.0)
            }
            _ => hit_object.position,
        };
        let slider = match &hit_object.kind {
            osb_runtime::mapset::HitObjectKind::Slider(path) => Some(SliderData {
                curve_type: slider_curve_type(path.curve_type),
                segments: path
                    .segments()
                    .into_iter()
                    .map(|(start_index, curve_type)| SliderSegment {
                        start_index: start_index as u32,
                        curve_type: slider_curve_type(curve_type),
                    })
                    .collect(),
                control_points: path
                    .control_points
                    .iter()
                    .map(|point| Vector2 {
                        x: point.x,
                        y: point.y,
                    })
                    .collect(),
                repeats: hit_object.repeats,
                pixel_length: if path.expected_distance > 0.0 {
                    path.expected_distance
                } else {
                    path.distance()
                },
                travel_count,
                repeat_count: travel_count.saturating_sub(1),
                travel_duration: duration / travel_count as f64,
                tip_position: Vector2 { x: end.x, y: end.y },
            }),
            _ => None,
        };
        HitObject {
            start_time: hit_object.start_time,
            end_time: hit_object.end_time,
            x: hit_object.position.x,
            y: hit_object.position.y,
            kind: (&hit_object.kind).into(),
            flags: hit_object.flags,
            additions: hit_object.additions,
            sample_set: hit_object.sample_set,
            additions_sample_set: hit_object.additions_sample_set,
            custom_sample_set: hit_object.custom_sample_set,
            volume: hit_object.volume,
            sample_path: hit_object.sample_path.clone(),
            node_samples: hit_object
                .node_samples
                .iter()
                .map(HitSample::from)
                .collect(),
            new_combo: hit_object.new_combo,
            combo_offset: hit_object.combo_offset,
            combo_index: hit_object.combo_index as i32,
            color_index: hit_object.combo_color_index as i32,
            stack_height: hit_object.stack_height,
            stack_offset: Vector2 {
                x: hit_object.stack_offset.x,
                y: hit_object.stack_offset.y,
            },
            end_position: Vector2 { x: end.x, y: end.y },
            color: hit_object.color,
            slider,
        }
    }
}

impl HitObject {
    /// Converts the wire model back to the runtime model for position queries.
    pub fn to_runtime(&self) -> osb_runtime::mapset::HitObject {
        let kind = match &self.kind {
            HitObjectKind::Circle => osb_runtime::mapset::HitObjectKind::Circle,
            HitObjectKind::Spinner => osb_runtime::mapset::HitObjectKind::Spinner,
            HitObjectKind::Hold => osb_runtime::mapset::HitObjectKind::Hold,
            HitObjectKind::Slider => match &self.slider {
                Some(slider) => {
                    let points: Vec<osb_runtime::math::Vec2> = slider
                        .control_points
                        .iter()
                        .map(|point| osb_runtime::math::Vec2::new(point.x, point.y))
                        .collect();
                    let mut types = vec![None; points.len()];
                    if let Some(first) = types.first_mut() {
                        *first = Some(runtime_curve_type(slider.curve_type));
                    }
                    for segment in &slider.segments {
                        if let Some(slot) = types.get_mut(segment.start_index as usize) {
                            *slot = Some(runtime_curve_type(segment.curve_type));
                        }
                    }
                    osb_runtime::mapset::HitObjectKind::Slider(
                        osb_runtime::mapset::SliderPath::from_types(
                            points,
                            types,
                            slider.pixel_length,
                        ),
                    )
                }
                None => osb_runtime::mapset::HitObjectKind::Circle,
            },
        };
        let mut hit_object = osb_runtime::mapset::HitObject::new(
            self.start_time,
            self.end_time,
            osb_runtime::math::Vec2::new(self.x, self.y),
            kind,
        );
        hit_object.flags = self.flags;
        hit_object.additions = self.additions;
        hit_object.sample_set = self.sample_set;
        hit_object.additions_sample_set = self.additions_sample_set;
        hit_object.custom_sample_set = self.custom_sample_set;
        hit_object.volume = self.volume;
        hit_object.sample_path = self.sample_path.clone();
        hit_object.node_samples = self
            .node_samples
            .iter()
            .map(HitSample::to_runtime)
            .collect();
        hit_object.new_combo = self.new_combo;
        hit_object.combo_offset = self.combo_offset;
        hit_object.combo_index = self.combo_index.max(0) as usize;
        hit_object.combo_color_index = self.color_index.max(0) as usize;
        hit_object.stack_height = self.stack_height;
        hit_object.stack_offset =
            osb_runtime::math::Vec2::new(self.stack_offset.x, self.stack_offset.y);
        hit_object.color = self.color;
        hit_object.repeats = self
            .slider
            .as_ref()
            .map(|slider| slider.repeats.max(1))
            .unwrap_or(1);
        hit_object
    }

    /// Position of the hit object at `time`, following slider paths and repeats.
    pub fn position_at_time(&self, time: f64) -> Vector2 {
        let position = self.to_runtime().position_at_time(time);
        Vector2 {
            x: position.x,
            y: position.y,
        }
    }
}

/// A break interval from the `.osu` `[Events]` section.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapBreak {
    /// The break start time in milliseconds.
    pub start_time: f64,
    /// The break end time in milliseconds.
    pub end_time: f64,
}

/// A parsed beatmap: metadata, difficulty, control points and hit objects.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Beatmap {
    /// The `.osu` format version.
    pub format_version: u32,
    /// The beatmap id from `[Metadata]`.
    pub id: i64,
    /// The beatmap set id from `[Metadata]`.
    #[serde(default)]
    pub beatmap_set_id: i64,
    /// The audio filename referenced by the map.
    pub audio_filename: String,
    /// `[General]` `AudioLeadIn` in milliseconds.
    #[serde(default)]
    pub audio_lead_in: f64,
    /// `[General]` `PreviewTime` in milliseconds (`-1` when unset).
    #[serde(default = "default_preview_time")]
    pub preview_time: f64,
    /// The map title.
    pub title: String,
    /// The map title in its original script.
    #[serde(default)]
    pub title_unicode: String,
    /// The map artist.
    pub artist: String,
    /// The map artist in its original script.
    #[serde(default)]
    pub artist_unicode: String,
    /// The map creator.
    pub creator: String,
    /// The difficulty name.
    pub version: String,
    /// The map's source.
    #[serde(default)]
    pub source: String,
    /// The map's tags.
    #[serde(default)]
    pub tags: String,
    /// The ruleset mode (`0` = osu!standard, `1` = taiko, `2` = catch, `3` = mania).
    pub mode: u32,
    /// Approach rate.
    pub approach_rate: f64,
    /// Circle size.
    pub circle_size: f64,
    /// Overall difficulty.
    pub overall_difficulty: f64,
    /// HP drain rate.
    pub hp_drain_rate: f64,
    /// Slider velocity multiplier.
    pub slider_multiplier: f64,
    /// Slider tick rate.
    pub slider_tick_rate: f64,
    /// Stack leniency.
    pub stack_leniency: f64,
    /// The map's background filename from `[Events]`, if any.
    pub background_path: Option<String>,
    /// Editor bookmark timestamps in milliseconds.
    pub bookmarks: Vec<f64>,
    /// Break intervals from `[Events]`.
    pub breaks: Vec<BeatmapBreak>,
    /// Combo colors from `[Colours]` (empty when the map has none).
    pub combo_colors: Vec<Color4>,
    /// The map's control points.
    pub timing_points: Vec<ControlPoint>,
    /// The map's hit objects.
    pub hit_objects: Vec<HitObject>,
}

pub(crate) fn default_preview_time() -> f64 {
    -1.0
}

impl From<&RuntimeBeatmap> for Beatmap {
    fn from(beatmap: &RuntimeBeatmap) -> Self {
        Beatmap {
            format_version: beatmap.format_version,
            id: beatmap.id,
            beatmap_set_id: beatmap.beatmap_set_id,
            audio_filename: beatmap.audio_filename.clone(),
            audio_lead_in: beatmap.audio_lead_in,
            preview_time: beatmap.preview_time,
            title: beatmap.title.clone(),
            title_unicode: beatmap.title_unicode.clone(),
            artist: beatmap.artist.clone(),
            artist_unicode: beatmap.artist_unicode.clone(),
            creator: beatmap.creator.clone(),
            version: beatmap.version.clone(),
            source: beatmap.source.clone(),
            tags: beatmap.tags.clone(),
            mode: beatmap.mode,
            approach_rate: beatmap.approach_rate,
            circle_size: beatmap.circle_size,
            overall_difficulty: beatmap.overall_difficulty,
            hp_drain_rate: beatmap.hp_drain_rate,
            slider_multiplier: beatmap.slider_multiplier,
            slider_tick_rate: beatmap.slider_tick_rate,
            stack_leniency: beatmap.stack_leniency,
            background_path: beatmap.background_path.clone(),
            bookmarks: beatmap.bookmarks.clone(),
            breaks: beatmap
                .breaks
                .iter()
                .map(|item| BeatmapBreak {
                    start_time: item.start_time,
                    end_time: item.end_time,
                })
                .collect(),
            combo_colors: beatmap.combo_colors.to_vec(),
            timing_points: beatmap
                .timing_points
                .iter()
                .map(ControlPoint::from)
                .collect(),
            hit_objects: beatmap.hit_objects.iter().map(HitObject::from).collect(),
        }
    }
}

impl Beatmap {
    /// Converts the wire model back to the runtime model for serialization.
    pub fn to_runtime(&self) -> RuntimeBeatmap {
        let mut beatmap = self.to_runtime_timing();
        beatmap.hit_objects = self.hit_objects.iter().map(HitObject::to_runtime).collect();
        beatmap
    }

    /// Converts everything except the hit objects, which stay empty.
    ///
    /// Timing queries (`bpm_at`, `timing_point_at`, `timing_ticks`, ...) only
    /// read the control points; skipping the hit objects avoids rebuilding
    /// every slider path for a single lookup.
    pub fn to_runtime_timing(&self) -> RuntimeBeatmap {
        RuntimeBeatmap {
            format_version: self.format_version,
            id: self.id,
            beatmap_set_id: self.beatmap_set_id,
            audio_filename: self.audio_filename.clone(),
            audio_lead_in: self.audio_lead_in,
            preview_time: self.preview_time,
            title: self.title.clone(),
            title_unicode: self.title_unicode.clone(),
            artist: self.artist.clone(),
            artist_unicode: self.artist_unicode.clone(),
            creator: self.creator.clone(),
            version: self.version.clone(),
            source: self.source.clone(),
            tags: self.tags.clone(),
            mode: self.mode,
            approach_rate: self.approach_rate,
            circle_size: self.circle_size,
            overall_difficulty: self.overall_difficulty,
            hp_drain_rate: self.hp_drain_rate,
            slider_multiplier: self.slider_multiplier,
            slider_tick_rate: self.slider_tick_rate,
            stack_leniency: self.stack_leniency,
            background_path: self.background_path.clone(),
            bookmarks: self.bookmarks.clone(),
            breaks: self
                .breaks
                .iter()
                .map(|item| RuntimeBeatmapBreak {
                    start_time: item.start_time,
                    end_time: item.end_time,
                })
                .collect(),
            combo_colors: self.combo_colors.clone(),
            timing_points: self
                .timing_points
                .iter()
                .map(|point| RuntimeControlPoint {
                    time: point.time,
                    beat_duration: point.beat_duration,
                    speed_multiplier: point.speed_multiplier,
                    beat_per_measure: point.beat_per_measure,
                    sample_set: point.sample_set,
                    custom_sample_set: point.custom_sample_set,
                    volume: point.volume,
                    timing_change: point.timing_change,
                    is_kiai: point.is_kiai,
                    omit_first_bar_line: point.omit_first_bar_line,
                    effect_flags: point.effect_flags,
                })
                .collect(),
            hit_objects: Vec::new(),
        }
    }
}

/// A request to resolve a beatmap's hitsound timeline.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapHitsoundRequest {
    /// The beatmap whose hit objects are resolved.
    pub beatmap: Beatmap,
    /// A skin folder path or `.osk` archive (default: the bundled skin).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub skin_path: Option<String>,
    /// The mapset folder (or `.osz` archive / `.osu` file) used for beatmap
    /// hitsound samples that select a custom sample bank.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub mapset_path: Option<String>,
    /// Prefer the skin's samples over the mapset's samples.
    #[serde(
        default,
        alias = "useSkinHitsounds",
        skip_serializing_if = "Option::is_none"
    )]
    pub skin_hitsounds: Option<bool>,
    /// osu!'s audio offset in milliseconds: a positive value moves every
    /// event that much earlier relative to the music.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub audio_offset: Option<f64>,
}

/// One resolved hitsound sample.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct HitsoundSample {
    /// The resolved sample's source key (`mapset:...` or `skin:...`).
    pub name: String,
    /// The sample file extension.
    pub extension: String,
}

/// One scheduled hitsound event.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct HitsoundEvent {
    /// The event start time in milliseconds.
    pub time: f64,
    /// The index into `samples`.
    pub sample: u32,
    /// The playback volume (`0..=1`).
    pub volume: f64,
    /// When set, loop the sample for this many milliseconds.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub duration: Option<f64>,
}

/// A resolved beatmap hitsound timeline.
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct HitsoundsResult {
    /// The resolved sample bank.
    pub samples: Vec<HitsoundSample>,
    /// The scheduled sample events in chronological order.
    pub events: Vec<HitsoundEvent>,
}

/// A request to export a beatmap as `.osu` text.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct ExportOsuRequest {
    /// The beatmap to serialize.
    pub beatmap: Beatmap,
}

/// The exported `.osu` text.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct ExportOsuResult {
    /// The serialized `.osu` text.
    pub text: String,
}

/// An `.osz` import request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OszImportRequest {
    /// The `.osz` path.
    pub path: String,
    /// The directory to extract into.
    pub output_dir: String,
}

/// An `.osz` export request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct OszExportRequest {
    /// The output `.osz` path.
    pub output: String,
    /// The files to pack (they are stored under their base names).
    pub files: Vec<String>,
}
