//! Typed operations for the runtime storyboarding classes that are not plain
//! handles: animation metadata, samples, beatmaps and control points.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::diagnostics::{DiagnosticReport, FrameStatsOptions, FrameStatsReport};
use crate::mapset::{Beatmap, ControlPoint, HitObject};
use crate::response::{BoolResult, ScalarResult};
use crate::storyboard::Storyboard;

/// A frame-load analysis request for the storyboard model.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct FrameStatsRequest {
    /// The storyboard model.
    pub storyboard: Storyboard,
    /// How the frames are sampled (every 100ms over the storyboard by default).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<FrameStatsOptions>,
}

/// The worst sampled frames plus the findings above the load limits.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct FrameStatsResult {
    /// The worst frame of each measure.
    pub report: FrameStatsReport,
    /// The frame findings (`osb.frame.*`).
    pub diagnostics: DiagnosticReport,
}

/// A diagnostics request for the storyboard model.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct DiagnoseStoryboardRequest {
    /// The storyboard model.
    pub storyboard: Storyboard,
}

/// A diagnostics request for the beatmap model.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct DiagnoseBeatmapRequest {
    /// The beatmap model.
    pub beatmap: Beatmap,
}

/// A request that carries a beatmap model for property inspection.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapValueRequest {
    /// The beatmap model.
    pub beatmap: Beatmap,
}

/// A beatmap count result.
pub type BeatmapHitObjectCountResult = ScalarResult;
/// A diagnostics result.
pub type DiagnosticsReportResult = DiagnosticReport;

/// A timing query against a beatmap model.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapTimeRequest {
    /// The beatmap model whose timing is queried.
    pub beatmap: Beatmap,
    /// The query time in milliseconds.
    pub time: f64,
}

/// An optional control point result.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OptionalControlPointResult {
    /// The control point, if one is active.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub control_point: Option<ControlPoint>,
}

/// A property query against a control point.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ControlPointValueRequest {
    /// The control point whose properties are queried.
    pub control_point: ControlPoint,
}

/// An animation frame query result.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct FrameIndexResult {
    /// The zero-based frame index.
    pub frame: usize,
}

/// A request naming a beatmap difficulty.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapNameRequest {
    /// The beatmap difficulty name (`version`).
    pub name: String,
}

/// The loaded beatmaps and their count.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapsResult {
    /// The loaded beatmaps.
    pub beatmaps: Vec<Beatmap>,
    /// The number of loaded beatmaps.
    pub count: usize,
}

/// Scale a difficulty setting between min, mid and max across difficulty 0..10.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct DifficultyRangeRequest {
    /// The difficulty setting value in `0..=10`.
    pub difficulty: f64,
    /// The output value at difficulty `0`.
    pub min: f64,
    /// The output value at difficulty `5`.
    pub mid: f64,
    /// The output value at difficulty `10`.
    pub max: f64,
}

/// A timing tick emitted by `ForEachTick`/`Beatmap.timingTicks`.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimingTick {
    /// The red timing point governing the tick.
    pub timing_point: ControlPoint,
    /// The tick time in milliseconds.
    pub time: f64,
    /// The beat index since the governing timing point.
    pub beat_count: i32,
    /// The subdivision/tick index since the governing timing point.
    pub tick_count: i32,
}

impl From<&osb_runtime::mapset::TimingTick> for TimingTick {
    fn from(tick: &osb_runtime::mapset::TimingTick) -> Self {
        TimingTick {
            timing_point: ControlPoint::from(&tick.timing_point),
            time: tick.time,
            beat_count: tick.beat_count,
            tick_count: tick.tick_count,
        }
    }
}

/// A list of timing ticks.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimingTicksResult {
    /// The ticks in time order.
    pub ticks: Vec<TimingTick>,
}

/// A stateless `Beatmap.timingTicks` request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimingTickRequest {
    /// The beatmap model.
    pub beatmap: Beatmap,
    /// The range start time in milliseconds.
    pub start_time: f64,
    /// The range end time in milliseconds.
    pub end_time: f64,
    /// The subdivision count per beat (for example `4` for quarter beats).
    pub snap_divisor: i32,
}

/// A runtime `Generator.timingTicks` request against the active beatmap.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimingTickSpanRequest {
    /// The range start time in milliseconds.
    pub start_time: f64,
    /// The range end time in milliseconds.
    pub end_time: f64,
    /// The subdivision count per beat (for example `4` for quarter beats).
    pub snap_divisor: i32,
}

/// A list of hit objects.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct HitObjectsResult {
    /// The hit objects.
    pub hit_objects: Vec<HitObject>,
}

/// A position query against a beatmap's hit objects.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct HitObjectPositionRequest {
    /// The beatmap whose hit object is queried.
    pub beatmap: Beatmap,
    /// The zero-based index in the beatmap's hit-object list.
    pub index: usize,
    /// The query time in milliseconds.
    pub time: f64,
}

/// A list of control points (red and green lines).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ControlPointsResult {
    /// The control points.
    pub control_points: Vec<ControlPoint>,
}

/// A list of red (uninherited) timing points.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimingPointsResult {
    /// The red timing points.
    pub timing_points: Vec<ControlPoint>,
}

/// A beatmap hit-object count result.
pub type BeatmapCountResult = ScalarResult;
/// A beatmap BPM result.
pub type BeatmapBpmResult = ScalarResult;
/// A control-point BPM result.
pub type ControlPointBpmResult = ScalarResult;
/// A control-point inherited result.
pub type ControlPointInheritedResult = BoolResult;

/// The generator context's paths, metadata, RNG seed, dependencies and log.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorContextInfo {
    /// The script name.
    pub name: String,
    /// The script base identifier.
    pub base_name: String,
    /// The project root directory.
    pub project_path: String,
    /// The project asset directory.
    pub asset_path: String,
    /// The mapset root directory.
    pub mapset_path: String,
    /// The storyboard folder name.
    pub storyboard_folder: String,
    /// Whether the effect is marked multithreaded (default `true`).
    pub multithreaded: bool,
    /// The current deterministic RNG seed.
    pub random_seed: i64,
    /// The loaded audio duration in milliseconds.
    pub audio_duration: f64,
    /// The loaded audio sample rate in hertz (`0` when no audio is loaded).
    pub audio_sample_rate: f64,
    /// Registered dependency paths.
    pub dependencies: Vec<String>,
    /// The generator log text.
    pub log: String,
}
