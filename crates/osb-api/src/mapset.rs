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

/// The geometry a slider needs to be written back to `.osu`.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SliderData {
    /// The curve type.
    pub curve_type: SliderCurveType,
    /// The control points.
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

impl From<&osb_runtime::mapset::HitObject> for HitObject {
    fn from(hit_object: &osb_runtime::mapset::HitObject) -> Self {
        let travel_count = hit_object.repeats.max(1);
        let duration = (hit_object.end_time - hit_object.start_time).max(0.0);
        let end = hit_object.position_at_time(hit_object.end_time);
        let slider = match &hit_object.kind {
            osb_runtime::mapset::HitObjectKind::Slider(path) => Some(SliderData {
                curve_type: match path.curve_type {
                    osb_runtime::mapset::CurveType::Linear => SliderCurveType::Linear,
                    osb_runtime::mapset::CurveType::Bezier => SliderCurveType::Bezier,
                    osb_runtime::mapset::CurveType::Catmull => SliderCurveType::Catmull,
                    osb_runtime::mapset::CurveType::Perfect => SliderCurveType::Perfect,
                },
                control_points: path
                    .control_points
                    .iter()
                    .map(|point| Vector2 {
                        x: point.x,
                        y: point.y,
                    })
                    .collect(),
                repeats: hit_object.repeats,
                pixel_length: path.expected_distance,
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
            hit_objects: self
                .hit_objects
                .iter()
                .map(|object| {
                    let kind = match &object.kind {
                        HitObjectKind::Circle => osb_runtime::mapset::HitObjectKind::Circle,
                        HitObjectKind::Spinner => osb_runtime::mapset::HitObjectKind::Spinner,
                        HitObjectKind::Hold => osb_runtime::mapset::HitObjectKind::Hold,
                        HitObjectKind::Slider => match &object.slider {
                            Some(slider) => {
                                let curve_type = match slider.curve_type {
                                    SliderCurveType::Bezier => {
                                        osb_runtime::mapset::CurveType::Bezier
                                    }
                                    SliderCurveType::Catmull => {
                                        osb_runtime::mapset::CurveType::Catmull
                                    }
                                    SliderCurveType::Perfect => {
                                        osb_runtime::mapset::CurveType::Perfect
                                    }
                                    SliderCurveType::Linear => {
                                        osb_runtime::mapset::CurveType::Linear
                                    }
                                };
                                osb_runtime::mapset::HitObjectKind::Slider(
                                    osb_runtime::mapset::SliderPath::new(
                                        slider
                                            .control_points
                                            .iter()
                                            .map(|point| {
                                                osb_runtime::math::Vec2::new(point.x, point.y)
                                            })
                                            .collect(),
                                        curve_type,
                                        slider.pixel_length,
                                    ),
                                )
                            }
                            None => osb_runtime::mapset::HitObjectKind::Circle,
                        },
                    };
                    let mut hit_object = osb_runtime::mapset::HitObject::new(
                        object.start_time,
                        object.end_time,
                        osb_runtime::math::Vec2::new(object.x, object.y),
                        kind,
                    );
                    hit_object.flags = object.flags;
                    hit_object.additions = object.additions;
                    hit_object.sample_set = object.sample_set;
                    hit_object.additions_sample_set = object.additions_sample_set;
                    hit_object.custom_sample_set = object.custom_sample_set;
                    hit_object.volume = object.volume;
                    hit_object.sample_path = object.sample_path.clone();
                    hit_object.new_combo = object.new_combo;
                    hit_object.combo_offset = object.combo_offset;
                    hit_object.combo_index = object.combo_index.max(0) as usize;
                    hit_object.combo_color_index = object.color_index.max(0) as usize;
                    hit_object.stack_height = object.stack_height;
                    hit_object.stack_offset =
                        osb_runtime::math::Vec2::new(object.stack_offset.x, object.stack_offset.y);
                    hit_object.color = object.color;
                    hit_object.repeats = object
                        .slider
                        .as_ref()
                        .map(|slider| slider.repeats.max(1))
                        .unwrap_or(1);
                    hit_object
                })
                .collect(),
        }
    }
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
