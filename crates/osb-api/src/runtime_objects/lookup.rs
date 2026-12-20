#[allow(unused_imports)]
use super::*;

/// An optional 2D object result.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct OptionalObject2dResult {
    /// The matched parent object, if any.
    #[serde(default)]
    pub object: Option<Object2d>,
}

/// An optional 3D object result.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct OptionalObject3dResult {
    /// The matched parent object, if any.
    #[serde(default)]
    pub object: Option<Object3d>,
}

/// An optional string result.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
pub struct OptionalStringResult {
    /// The optional string value.
    #[serde(default)]
    pub value: Option<String>,
}

/// A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapCreateRequest {
    /// The `.osu` format version.
    #[serde(default)]
    pub format_version: u32,
    /// The beatmap id.
    #[serde(default)]
    pub id: i64,
    /// The beatmap set id.
    #[serde(default)]
    pub beatmap_set_id: i64,
    /// The audio filename.
    #[serde(default)]
    pub audio_filename: String,
    /// `[General]` `AudioLeadIn` in milliseconds.
    #[serde(default)]
    pub audio_lead_in: f64,
    /// `[General]` `PreviewTime` in milliseconds (`-1` when unset).
    #[serde(default = "crate::mapset::default_preview_time")]
    pub preview_time: f64,
    /// The map title.
    #[serde(default)]
    pub title: String,
    /// The map title in its original script.
    #[serde(default)]
    pub title_unicode: String,
    /// The map artist.
    #[serde(default)]
    pub artist: String,
    /// The map artist in its original script.
    #[serde(default)]
    pub artist_unicode: String,
    /// The map creator.
    #[serde(default)]
    pub creator: String,
    /// The difficulty name.
    #[serde(default)]
    pub version: String,
    /// The map's source.
    #[serde(default)]
    pub source: String,
    /// The map's tags.
    #[serde(default)]
    pub tags: String,
    /// The ruleset mode.
    #[serde(default)]
    pub mode: u32,
    /// Approach rate.
    #[serde(default)]
    pub approach_rate: f64,
    /// Circle size.
    #[serde(default)]
    pub circle_size: f64,
    /// Overall difficulty.
    #[serde(default)]
    pub overall_difficulty: f64,
    /// HP drain rate.
    #[serde(default)]
    pub hp_drain_rate: f64,
    /// Slider velocity multiplier.
    #[serde(default)]
    pub slider_multiplier: f64,
    /// Slider tick rate.
    #[serde(default)]
    pub slider_tick_rate: f64,
    /// Stack leniency.
    #[serde(default)]
    pub stack_leniency: f64,
    /// The mapset background filename.
    #[serde(default)]
    pub background_path: Option<String>,
    /// Editor bookmark timestamps.
    #[serde(default)]
    pub bookmarks: Vec<f64>,
    /// Break intervals.
    #[serde(default)]
    pub breaks: Vec<crate::mapset::BeatmapBreak>,
    /// Combo colors.
    #[serde(default)]
    pub combo_colors: Vec<Color4>,
    /// Timing points.
    #[serde(default)]
    pub timing_points: Vec<crate::mapset::ControlPoint>,
    /// Hit objects.
    #[serde(default)]
    pub hit_objects: Vec<crate::mapset::HitObject>,
}

/// A `ControlPoint` create request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct ControlPointCreateRequest {
    /// The point's start time in milliseconds.
    #[serde(default)]
    pub time: f64,
    /// Beat duration in milliseconds.
    #[serde(default)]
    pub beat_duration: f64,
    /// Slider velocity multiplier.
    #[serde(default)]
    pub speed_multiplier: f64,
    /// Beats per measure.
    #[serde(default)]
    pub beat_per_measure: i32,
    /// The sample set.
    #[serde(default)]
    pub sample_set: crate::mapset::SampleSet,
    /// The custom sample-set index.
    #[serde(default)]
    pub custom_sample_set: i32,
    /// The default sample volume.
    #[serde(default)]
    pub volume: f64,
    /// Whether this is a red line.
    #[serde(default)]
    pub timing_change: bool,
    /// Whether kiai time is active.
    #[serde(default)]
    pub is_kiai: bool,
    /// Whether the first bar line is omitted.
    #[serde(default)]
    pub omit_first_bar_line: bool,
    /// The osu! effect flags bitfield.
    #[serde(default)]
    pub effect_flags: i32,
}

/// A generic object lookup request against a scene or the generator runtime.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct RuntimeObjectLookupRequest {
    /// The target scene, when looking inside a scene value.
    #[serde(default)]
    pub scene: Option<Scene2d>,
    /// The target 3D scene, when looking inside a scene value.
    #[serde(default)]
    pub scene3d: Option<Scene3d>,
    /// The object index to look up.
    #[serde(default)]
    pub index: Option<usize>,
    /// The object name to look up.
    #[serde(default)]
    pub name: Option<String>,
}

/// A beatmap update request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapConfigureRequest {
    /// The beatmap to update.
    #[serde(default)]
    pub beatmap: Option<crate::mapset::Beatmap>,
    /// The audio filename.
    #[serde(default)]
    pub audio_filename: Option<String>,
    /// The map title.
    #[serde(default)]
    pub title: Option<String>,
    /// The map artist.
    #[serde(default)]
    pub artist: Option<String>,
    /// The map creator.
    #[serde(default)]
    pub creator: Option<String>,
    /// The difficulty name.
    #[serde(default)]
    pub version: Option<String>,
}

/// A control-point update request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct ControlPointConfigureRequest {
    /// The control point to update.
    #[serde(default)]
    pub control_point: Option<crate::mapset::ControlPoint>,
    /// The point's start time in milliseconds.
    #[serde(default)]
    pub time: Option<f64>,
    /// The default sample volume.
    #[serde(default)]
    pub volume: Option<f64>,
    /// Whether kiai time is active.
    #[serde(default)]
    pub is_kiai: Option<bool>,
}

/// A request for the current object's parent in a tree.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct ParentRequest {
    /// The child object.
    #[serde(default)]
    pub child: Option<Object2d>,
    /// The child 3D object.
    #[serde(default)]
    pub child3d: Option<Object3d>,
    /// The root scene, when resolving a scene child parent.
    #[serde(default)]
    pub scene: Option<Scene2d>,
    /// The root 3D scene, when resolving a scene child parent.
    #[serde(default)]
    pub scene3d: Option<Scene3d>,
}
