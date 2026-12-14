//! Typed operations for the runtime storyboarding classes that are not plain
//! handles: animation metadata, samples, beatmaps and control points.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::diagnostics::DiagnosticReport;
use crate::mapset::{Beatmap, ControlPoint};
use crate::response::{BoolResult, ScalarResult};
use crate::storyboard::Storyboard;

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

/// A value request carrying a beatmap.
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

/// A `Beatmap.*` value query.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapTimeRequest {
    /// The beatmap value.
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

/// A `ControlPoint.*` value query.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ControlPointValueRequest {
    /// The control point value.
    pub control_point: ControlPoint,
}

/// An animation frame query result.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct FrameIndexResult {
    /// The zero-based frame index.
    pub frame: usize,
}

/// A beatmap hit-object count result.
pub type BeatmapCountResult = ScalarResult;
/// A beatmap BPM result.
pub type BeatmapBpmResult = ScalarResult;
/// A control-point BPM result.
pub type ControlPointBpmResult = ScalarResult;
/// A control-point inherited result.
pub type ControlPointInheritedResult = BoolResult;
