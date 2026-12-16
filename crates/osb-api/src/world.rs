//! World, scene container, timeline-context and camera-selection wire models.
//!
//! A storyboard has **one** world and any number of scenes. The world owns the
//! initial world space (default 20x, configurable 10x-50x a scene), which drives
//! depth-of-field, LOD thresholds and default camera ranges; scenes are authored
//! in scene space and hosted by the world or by a timeline. Worlds host cameras:
//! cameras extend nodes and belong only to worlds. Scenes may only be added to
//! worlds and timelines; timelines may only be added to worlds and scenes. The
//! world root also inherits node transform fields so it can transform the
//! elements it hosts without transforming world space itself.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::mapset::Beatmap;
use crate::math::Vector3;
use crate::scene_ops::{DimensionKind, Scene, SceneCameraValue};
use crate::storyboarding3d::{
    BakeOptions, Keyframe1, Keyframe3, Keyframe4, Node3d, TransformTimeline3d,
};

/// Configuration for the world's initial space.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct WorldSpace {
    /// The uniform world/scene scale factor (default `20`; clamped to `10..=50`).
    #[serde(default)]
    pub scale: Option<f64>,
    /// An explicit world extent `[x, y, z]`; overrides `scale` when present and has no
    /// upper bound (the derived default scale is the only clamped value).
    #[serde(default)]
    pub size: Option<Vector3>,
    /// Default camera near clip plane in world units. A resolved world space always
    /// covers every hosted camera's near clip range, so it is never narrower than a
    /// camera's near clip.
    #[serde(default)]
    pub near_clip: Option<f64>,
    /// Default camera far clip plane in world units. A resolved world space always
    /// covers every hosted camera's far clip range, so it is never narrower than a
    /// camera's far clip.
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
    /// Resolved near clip plane; always covers every hosted camera's near clip range.
    pub near_clip: f64,
    /// Resolved far clip plane; always covers every hosted camera's far clip range.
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
pub struct Mapset {
    /// The mapset name used for assignment and selection.
    pub name: String,
    /// The `.osu` difficulties in this mapset.
    #[serde(default)]
    pub beatmaps: Vec<Beatmap>,
}

/// A timeline context: a timeline hosted by a world or scene that can contain
/// scenes and owns switchable mapsets/difficulties for generator context queries.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContext {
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
    /// Scenes hosted by the timeline.
    #[serde(default)]
    #[schema(no_recursion)]
    pub scenes: Vec<Scene>,
    /// Mapsets assigned to the timeline.
    #[serde(default)]
    pub mapsets: Vec<Mapset>,
    /// The selected mapset name.
    #[serde(default)]
    pub active_mapset: Option<String>,
    /// The selected difficulty name (`.osu` `version`) in the active mapset.
    #[serde(default)]
    pub active_difficulty: Option<String>,
}

/// A world container: the single root space hosting scenes, cameras and
/// timelines. It inherits node transform fields so it can transform the elements
/// in the world; those fields never transform world space or the world's bounds.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct World {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The world space configuration.
    #[serde(default)]
    pub space: Option<WorldSpace>,
    /// Scenes hosted by the world.
    #[serde(default)]
    pub scenes: Vec<Scene>,
    /// Cameras hosted by the world.
    #[serde(default)]
    pub cameras: Vec<SceneCameraValue>,
    /// Timelines hosted by the world.
    #[serde(default)]
    pub timelines: Vec<TimelineContext>,
    /// The world's start time in milliseconds.
    #[serde(default)]
    pub start_time: Option<f64>,
    /// The world's end time in milliseconds.
    #[serde(default)]
    pub end_time: Option<f64>,
    /// World-root position keyframes applied to elements in the world.
    #[serde(default)]
    pub position: Vec<Keyframe3>,
    /// World-root scale keyframes applied to elements in the world.
    #[serde(default)]
    pub scale: Vec<Keyframe3>,
    /// World-root Euler rotation keyframes in radians applied to elements in the world.
    #[serde(default)]
    pub rotation: Vec<Keyframe3>,
    /// World-root X-axis rotation keyframes applied to elements in the world.
    #[serde(default)]
    pub rotation_x: Vec<Keyframe1>,
    /// World-root Y-axis rotation keyframes applied to elements in the world.
    #[serde(default)]
    pub rotation_y: Vec<Keyframe1>,
    /// World-root Z-axis rotation keyframes applied to elements in the world.
    #[serde(default)]
    pub rotation_z: Vec<Keyframe1>,
    /// World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
    #[serde(default)]
    pub rotation_quaternion: Vec<Keyframe4>,
    /// World-root pivot keyframes applied to elements in the world.
    #[serde(default)]
    pub pivot: Vec<Keyframe3>,
    /// World-root depth-offset keyframes applied to elements in the world.
    #[serde(default)]
    pub z_depth: Vec<Keyframe1>,
    /// World-root tint keyframes applied to elements in the world.
    #[serde(default)]
    pub color: Vec<Keyframe4>,
    /// World-root opacity keyframes applied to elements in the world.
    #[serde(default)]
    pub opacity: Vec<Keyframe1>,
    /// The world node's per-field transform timeline applied to elements in the world.
    #[serde(default)]
    pub timeline: Option<TransformTimeline3d>,
    /// Top-level nodes hosted by the world; they inherit the world node transform.
    #[serde(default)]
    #[schema(no_recursion)]
    pub children: Vec<Node3d>,
}

impl TimelineContext {
    /// Reassigns node indices inside every hosted scene.
    pub fn reindex_nodes(&mut self) {
        for scene in &mut self.scenes {
            scene.reindex_nodes();
        }
    }
}

impl World {
    /// Reassigns top-level node indices and normalizes every hosted scene/camera tree.
    pub fn reindex_nodes(&mut self) {
        for (index, child) in self.children.iter_mut().enumerate() {
            child.reindex(index);
        }
        for scene in &mut self.scenes {
            scene.reindex_nodes();
        }
        for camera in &mut self.cameras {
            camera.reindex_nodes();
        }
        for timeline in &mut self.timelines {
            timeline.reindex_nodes();
        }
    }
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
    /// The selected item's dimension (`2d`/`3d`), when applicable.
    pub dimension: Option<DimensionKind>,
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
    pub world: Option<World>,
}

/// A list of scenes stored in the generator runtime or a world.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SceneListResult {
    /// The scenes.
    pub scenes: Vec<Scene>,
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
    pub space: Option<WorldSpace>,
    /// Optionally create an initial empty scene of this dimension in the world.
    #[serde(default)]
    pub kind: Option<DimensionKind>,
    /// World-root position keyframes applied to elements in the world.
    #[serde(default)]
    pub position: Vec<Keyframe3>,
    /// World-root scale keyframes applied to elements in the world.
    #[serde(default)]
    pub scale: Vec<Keyframe3>,
    /// World-root Euler rotation keyframes in radians applied to elements in the world.
    #[serde(default)]
    pub rotation: Vec<Keyframe3>,
    /// World-root X-axis rotation keyframes applied to elements in the world.
    #[serde(default)]
    pub rotation_x: Vec<Keyframe1>,
    /// World-root Y-axis rotation keyframes applied to elements in the world.
    #[serde(default)]
    pub rotation_y: Vec<Keyframe1>,
    /// World-root Z-axis rotation keyframes applied to elements in the world.
    #[serde(default)]
    pub rotation_z: Vec<Keyframe1>,
    /// World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
    #[serde(default)]
    pub rotation_quaternion: Vec<Keyframe4>,
    /// World-root pivot keyframes applied to elements in the world.
    #[serde(default)]
    pub pivot: Vec<Keyframe3>,
    /// World-root depth-offset keyframes applied to elements in the world.
    #[serde(default)]
    pub z_depth: Vec<Keyframe1>,
    /// World-root tint keyframes applied to elements in the world.
    #[serde(default)]
    pub color: Vec<Keyframe4>,
    /// World-root opacity keyframes applied to elements in the world.
    #[serde(default)]
    pub opacity: Vec<Keyframe1>,
    /// The world node's per-field transform timeline applied to elements in the world.
    #[serde(default)]
    pub timeline: Option<TransformTimeline3d>,
    /// Top-level nodes hosted by the world; they inherit the world node transform.
    #[serde(default)]
    pub children: Vec<Node3d>,
}

/// Wire request for `World.addScene` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct WorldAddSceneRequest {
    /// The world to update.
    pub world: World,
    /// The scene to add.
    pub scene: Scene,
}

/// Wire request for `World.addCamera` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct WorldAddCameraRequest {
    /// The world to update.
    pub world: World,
    /// The camera to add.
    pub camera: SceneCameraValue,
}

/// Wire request for `World.addTimeline` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct WorldAddTimelineRequest {
    /// The world to update.
    pub world: World,
    /// The timeline to add.
    pub timeline: TimelineContext,
}

/// A world inspection request.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct WorldRequest {
    /// The world to inspect.
    pub world: World,
}

/// A world active-selection query at a time.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct WorldTimeRequest {
    /// The world to inspect.
    pub world: World,
    /// The query time in milliseconds (any time when omitted).
    #[serde(default)]
    pub time: Option<f64>,
}

/// A world distance query (LOD/DOF).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct WorldDistanceRequest {
    /// The world to inspect.
    pub world: World,
    /// The distance in world units.
    pub distance: f64,
}

/// Wire request for `World.generate` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct WorldGenerateRequest {
    /// The world to bake.
    pub world: World,
    /// The bake options.
    #[serde(default)]
    pub options: BakeOptions,
}

/// Wire request for `Scene2d.addTimeline` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Scene2dAddTimelineRequest {
    /// The scene to update.
    pub scene: crate::storyboarding2d::Scene2d,
    /// The timeline to add.
    pub timeline: TimelineContext,
}

/// Wire request for `Scene3d.addTimeline` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Scene3dAddTimelineRequest {
    /// The scene to update.
    pub scene: crate::storyboarding3d::Scene3d,
    /// The timeline to add.
    pub timeline: TimelineContext,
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
    pub timeline: TimelineContext,
}

/// Wire request for `TimelineContext.addScene` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct TimelineContextAddSceneRequest {
    /// The timeline to update.
    pub timeline: TimelineContext,
    /// The scene to add.
    pub scene: Scene,
}

/// Wire request for `TimelineContext.assignMapset` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextAssignMapsetRequest {
    /// The timeline to update.
    pub timeline: TimelineContext,
    /// The mapset to assign (replaces a same-named mapset).
    pub mapset: Mapset,
    /// Whether to select the newly assigned mapset (default `true`).
    #[serde(default)]
    pub select: Option<bool>,
}

/// Wire request for `TimelineContext.assignDifficulty` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextAssignDifficultyRequest {
    /// The timeline to update.
    pub timeline: TimelineContext,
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
    pub timeline: TimelineContext,
    /// The mapset name to activate.
    pub name: String,
}

/// Wire request for `TimelineContext.selectDifficulty` with its payload fields.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextSelectDifficultyRequest {
    /// The timeline to update.
    pub timeline: TimelineContext,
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
    pub timeline: TimelineContext,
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
    pub mapset: Mapset,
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
