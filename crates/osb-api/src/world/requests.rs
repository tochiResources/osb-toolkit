#[allow(unused_imports)]
use super::*;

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
    pub orientation: Vec<Keyframe4>,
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
