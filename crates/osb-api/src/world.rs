//! World, scene container, timeline-context and camera-selection wire models.
//!
//! A storyboard has **one** world and any number of scenes. The world owns the
//! initial world space (10x-50x a scene), which drives depth-of-field, LOD
//! thresholds and default camera ranges; scenes are authored in scene space and
//! hosted by the world or by a timeline. Cameras extend nodes and may only be
//! added to worlds, scenes and timelines; scenes may only be added to worlds
//! and timelines; timelines may only be added to worlds and scenes.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::mapset::Beatmap;
use crate::math::Vector3;
use crate::scene_ops::{SceneCameraValue, SceneInput, SceneKind};
use crate::storyboarding3d::BakeOptionsInput;

/// Configuration for the world's initial space.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct WorldSpaceInput {
    /// The uniform world/scene scale factor (default `20`, expected `10..=50`).
    #[serde(default)]
    pub scale: Option<f64>,
    /// An explicit world extent `[x, y, z]`; overrides `scale` when present.
    #[serde(default)]
    pub size: Option<Vector3>,
    /// Default camera near clip plane in world units.
    #[serde(default)]
    pub near_clip: Option<f64>,
    /// Default camera far clip plane in world units.
    #[serde(default)]
    pub far_clip: Option<f64>,
    /// Default depth-of-field focus distance in world units.
    #[serde(default)]
    pub dof_focus: Option<f64>,
    /// Default depth-of-field sharp-band half-width in world units.
    #[serde(default)]
    pub dof_range: Option<f64>,
    /// Default depth-of-field maximum blur radius in pixels.
    #[serde(default)]
    pub dof_max_blur: Option<f64>,
    /// Explicit LOD distance thresholds in world units (ascending).
    #[serde(default)]
    pub lod_distances: Option<Vec<f64>>,
}

/// The resolved world space shared by DOF, LOD and cameras.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct WorldSpaceResult {
    /// The world extent `[x, y, z]` in world units.
    pub size: Vector3,
    /// The reference scene extent `[x, y, z]` in scene units.
    pub scene_size: Vector3,
    /// The uniform world/scene scale factor.
    pub scale: f64,
    /// Default camera near clip plane.
    pub near_clip: f64,
    /// Default camera far clip plane.
    pub far_clip: f64,
    /// Default depth-of-field focus distance.
    pub dof_focus: f64,
    /// Default depth-of-field range.
    pub dof_range: f64,
    /// Default depth-of-field maximum blur.
    pub dof_max_blur: f64,
    /// LOD distance thresholds in world units.
    pub lod_distances: Vec<f64>,
    /// Number of LOD levels (`lodDistances` length plus the closest level).
    pub lod_levels: usize,
}

/// The LOD selected for a world-space distance.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LodSampleResult {
    /// The zero-based LOD level (0 is full detail).
    pub level: usize,
    /// The queried distance in world units.
    pub distance: f64,
    /// The normalized distance relative to the world size.
    pub ratio: f64,
    /// The detail scale for the selected level.
    pub detail_scale: f64,
    /// Distance to the next LOD threshold, or `null` at the coarsest level.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub distance_to_next: Option<f64>,
}

/// A depth-of-field sample at a camera distance.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct WorldDofResult {
    /// Opacity multiplier in `0..=1`.
    pub opacity: f64,
    /// Approximate blur radius in pixels.
    pub blur_px: f64,
}

/// A mapset assigned to a timeline: a named group of `.osu` difficulties.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct MapsetInput {
    /// The mapset name used for assignment and selection.
    pub name: String,
    /// The `.osu` difficulties in this mapset.
    #[serde(default)]
    pub beatmaps: Vec<Beatmap>,
}

/// A timeline context: a timeline hosted by a world or scene that can contain
/// cameras and scenes and owns switchable mapsets/difficulties for generator
/// context queries.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextInput {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The timeline's selection index (largest active index wins).
    #[serde(default)]
    pub index: Option<i64>,
    /// The timeline's start time in milliseconds.
    #[serde(default)]
    pub start_time: Option<f64>,
    /// The timeline's end time in milliseconds.
    #[serde(default)]
    pub end_time: Option<f64>,
    /// Cameras hosted by the timeline.
    #[serde(default)]
    pub cameras: Vec<SceneCameraValue>,
    /// Scenes hosted by the timeline.
    #[serde(default)]
    #[schema(no_recursion)]
    pub scenes: Vec<SceneInput>,
    /// Mapsets assigned to the timeline.
    #[serde(default)]
    pub mapsets: Vec<MapsetInput>,
    /// The selected mapset name.
    #[serde(default)]
    pub active_mapset: Option<String>,
    /// The selected difficulty name (`.osu` `version`) in the active mapset.
    #[serde(default)]
    pub active_difficulty: Option<String>,
}

/// A world container: the single root space hosting scenes, cameras and
/// timelines.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct WorldInput {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The world space configuration.
    #[serde(default)]
    pub space: Option<WorldSpaceInput>,
    /// Scenes hosted by the world.
    #[serde(default)]
    pub scenes: Vec<SceneInput>,
    /// Cameras hosted by the world.
    #[serde(default)]
    pub cameras: Vec<SceneCameraValue>,
    /// Timelines hosted by the world.
    #[serde(default)]
    pub timelines: Vec<TimelineContextInput>,
    /// The world's start time in milliseconds.
    #[serde(default)]
    pub start_time: Option<f64>,
    /// The world's end time in milliseconds.
    #[serde(default)]
    pub end_time: Option<f64>,
}

/// The active item and selection metadata for cameras, scenes or timelines.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct ActiveItemResult {
    /// Whether an active item was found.
    pub found: bool,
    /// The item kind (`camera`, `scene` or `timeline`).
    pub kind: String,
    /// The selected item's explicit or list-position index.
    pub index: Option<i64>,
    /// The selected item's list position.
    pub position: Option<usize>,
    /// The selected item's name, when labelled.
    pub name: Option<String>,
    /// The selected item's dimension (`scene2d`/`scene3d`), when applicable.
    pub dimension: Option<SceneKind>,
    /// Whether the selected item has active commands at `time`.
    pub active_commands: bool,
    /// The queried time in milliseconds, when supplied.
    pub time: Option<f64>,
}

/// Information about the active timeline context and its switchable beatmap.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextInfo {
    /// The timeline's name.
    #[serde(default)]
    pub name: Option<String>,
    /// The timeline's selection index.
    #[serde(default)]
    pub index: Option<i64>,
    /// The active mapset name.
    #[serde(default)]
    pub active_mapset: Option<String>,
    /// The active difficulty name.
    #[serde(default)]
    pub active_difficulty: Option<String>,
    /// Number of assigned mapsets.
    pub mapset_count: usize,
    /// Number of difficulties in the active mapset.
    pub difficulty_count: usize,
    /// The active `.osu` beatmap, when one is selected.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub beatmap: Option<Beatmap>,
    /// The active beatmap's BPM at the queried time, when available.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub bpm: Option<f64>,
}

/// An optional world result (the generator runtime has zero or one world).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct OptionalWorldResult {
    /// The generator's world, if one was created.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub world: Option<WorldInput>,
}

/// A list of scenes stored in the generator runtime or a world.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneListResult {
    /// The scenes.
    pub scenes: Vec<SceneInput>,
    /// The scene count.
    pub count: usize,
}

/// An optional beatmap result.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct OptionalBeatmapResult {
    /// The beatmap, if one is active.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub beatmap: Option<Beatmap>,
}

/// Wire request for `World.create` / `Generator.createWorld` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct WorldCreateRequest {
    /// An optional label for the world.
    #[serde(default)]
    pub name: Option<String>,
    /// The world space configuration.
    #[serde(default)]
    pub space: Option<WorldSpaceInput>,
    /// Optionally create an initial empty scene of this dimension in the world.
    #[serde(default)]
    pub kind: Option<SceneKind>,
}

/// Wire request for `World.addScene` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct WorldAddSceneRequest {
    /// The world to update.
    pub world: WorldInput,
    /// The scene to add.
    pub scene: SceneInput,
}

/// Wire request for `World.addCamera` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct WorldAddCameraRequest {
    /// The world to update.
    pub world: WorldInput,
    /// The camera to add.
    pub camera: SceneCameraValue,
}

/// Wire request for `World.addTimeline` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct WorldAddTimelineRequest {
    /// The world to update.
    pub world: WorldInput,
    /// The timeline to add.
    pub timeline: TimelineContextInput,
}

/// A world inspection request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct WorldRequest {
    /// The world to inspect.
    pub world: WorldInput,
}

/// A world active-selection query at a time.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct WorldTimeRequest {
    /// The world to inspect.
    pub world: WorldInput,
    /// The query time in milliseconds (any time when omitted).
    #[serde(default)]
    pub time: Option<f64>,
}

/// A world distance query (LOD/DOF).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct WorldDistanceRequest {
    /// The world to inspect.
    pub world: WorldInput,
    /// The distance in world units.
    pub distance: f64,
}

/// Wire request for `World.generate` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct WorldGenerateRequest {
    /// The world to bake.
    pub world: WorldInput,
    /// The bake options.
    #[serde(default)]
    pub options: BakeOptionsInput,
}

/// Wire request for `Scene2d.addCamera` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Scene2dAddCameraRequest {
    /// The scene to update.
    pub scene: crate::storyboarding2d::Scene2dInput,
    /// The camera to add.
    pub camera: crate::storyboarding2d::Camera2dInput,
}

/// Wire request for `Scene2d.addTimeline` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Scene2dAddTimelineRequest {
    /// The scene to update.
    pub scene: crate::storyboarding2d::Scene2dInput,
    /// The timeline to add.
    pub timeline: TimelineContextInput,
}

/// Wire request for `Scene2d.activeCamera` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dActiveCameraRequest {
    /// The scene to inspect.
    pub scene: crate::storyboarding2d::Scene2dInput,
    /// The query time in milliseconds (any time when omitted).
    #[serde(default)]
    pub time: Option<f64>,
}

/// Wire request for `Scene3d.addCamera` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Scene3dAddCameraRequest {
    /// The scene to update.
    pub scene: crate::storyboarding3d::Scene3dInput,
    /// The camera to add.
    pub camera: crate::storyboarding3d::Camera3dInput,
}

/// Wire request for `Scene3d.addTimeline` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Scene3dAddTimelineRequest {
    /// The scene to update.
    pub scene: crate::storyboarding3d::Scene3dInput,
    /// The timeline to add.
    pub timeline: TimelineContextInput,
}

/// Wire request for `Scene3d.activeCamera` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dActiveCameraRequest {
    /// The scene to inspect.
    pub scene: crate::storyboarding3d::Scene3dInput,
    /// The query time in milliseconds (any time when omitted).
    #[serde(default)]
    pub time: Option<f64>,
}

/// Wire request for `TimelineContext.create` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextCreateRequest {
    /// An optional label for the timeline.
    #[serde(default)]
    pub name: Option<String>,
    /// The timeline's selection index.
    #[serde(default)]
    pub index: Option<i64>,
    /// The timeline's start time in milliseconds.
    #[serde(default)]
    pub start_time: Option<f64>,
    /// The timeline's end time in milliseconds.
    #[serde(default)]
    pub end_time: Option<f64>,
}

/// A timeline inspection request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct TimelineContextRequest {
    /// The timeline to inspect.
    pub timeline: TimelineContextInput,
}

/// Wire request for `TimelineContext.addCamera` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct TimelineContextAddCameraRequest {
    /// The timeline to update.
    pub timeline: TimelineContextInput,
    /// The camera to add.
    pub camera: SceneCameraValue,
}

/// Wire request for `TimelineContext.addScene` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct TimelineContextAddSceneRequest {
    /// The timeline to update.
    pub timeline: TimelineContextInput,
    /// The scene to add.
    pub scene: SceneInput,
}

/// Wire request for `TimelineContext.assignMapset` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextAssignMapsetRequest {
    /// The timeline to update.
    pub timeline: TimelineContextInput,
    /// The mapset to assign (replaces a same-named mapset).
    pub mapset: MapsetInput,
    /// Whether to select the newly assigned mapset (default `true`).
    #[serde(default)]
    pub select: Option<bool>,
}

/// Wire request for `TimelineContext.assignDifficulty` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextAssignDifficultyRequest {
    /// The timeline to update.
    pub timeline: TimelineContextInput,
    /// The target mapset name (defaults to the active mapset).
    #[serde(default)]
    pub mapset: Option<String>,
    /// The `.osu` beatmap to assign as a difficulty.
    pub beatmap: Beatmap,
    /// Whether to select the newly assigned difficulty (default `true`).
    #[serde(default)]
    pub select: Option<bool>,
}

/// Wire request for `TimelineContext.selectMapset` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct TimelineContextSelectMapsetRequest {
    /// The timeline to update.
    pub timeline: TimelineContextInput,
    /// The mapset name to activate.
    pub name: String,
}

/// Wire request for `TimelineContext.selectDifficulty` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextSelectDifficultyRequest {
    /// The timeline to update.
    pub timeline: TimelineContextInput,
    /// The mapset name (defaults to the active mapset).
    #[serde(default)]
    pub mapset: Option<String>,
    /// The difficulty name (`.osu` `version`) to activate.
    pub difficulty: String,
}

/// A timeline context info query at a time.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextTimeRequest {
    /// The timeline to inspect.
    pub timeline: TimelineContextInput,
    /// The time in milliseconds used for the BPM sample (default `0`).
    #[serde(default)]
    pub time: Option<f64>,
}

/// Wire request for `Generator.createTimeline` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorTimelineCreateRequest {
    /// An optional label for the timeline.
    #[serde(default)]
    pub name: Option<String>,
    /// The timeline's selection index.
    #[serde(default)]
    pub index: Option<i64>,
}

/// A generator runtime timeline reference/selection request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorTimelineSelectRequest {
    /// The timeline index to select (by list position when `name` is absent).
    #[serde(default)]
    pub index: Option<usize>,
    /// The timeline name to select.
    #[serde(default)]
    pub name: Option<String>,
}

/// A generator runtime mapset assignment request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorAssignMapsetRequest {
    /// The target timeline index (defaults to the active timeline).
    #[serde(default)]
    pub timeline: Option<usize>,
    /// The mapset to assign.
    pub mapset: MapsetInput,
    /// Whether to activate the mapset (default `true`).
    #[serde(default)]
    pub select: Option<bool>,
}

/// A generator runtime difficulty assignment request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorAssignDifficultyRequest {
    /// The target timeline index (defaults to the active timeline).
    #[serde(default)]
    pub timeline: Option<usize>,
    /// The target mapset name (defaults to the active mapset).
    #[serde(default)]
    pub mapset: Option<String>,
    /// The `.osu` beatmap difficulty to assign.
    pub beatmap: Beatmap,
    /// Whether to activate the difficulty (default `true`).
    #[serde(default)]
    pub select: Option<bool>,
}

/// A generator runtime mapset selection request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorSelectMapsetRequest {
    /// The target timeline index (defaults to the active timeline).
    #[serde(default)]
    pub timeline: Option<usize>,
    /// The mapset name to activate.
    pub name: String,
}

/// A generator runtime difficulty selection request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorSelectDifficultyRequest {
    /// The target timeline index (defaults to the active timeline).
    #[serde(default)]
    pub timeline: Option<usize>,
    /// The mapset name (defaults to the active mapset).
    #[serde(default)]
    pub mapset: Option<String>,
    /// The difficulty name (`.osu` `version`) to activate.
    pub difficulty: String,
}

/// A generator runtime timeline context info query.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorTimelineInfoRequest {
    /// The target timeline index (defaults to the active timeline).
    #[serde(default)]
    pub timeline: Option<usize>,
    /// The time in milliseconds used for the BPM sample (default `0`).
    #[serde(default)]
    pub time: Option<f64>,
}
