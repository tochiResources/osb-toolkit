//! World, scene ownership, camera selection and timeline-context operations.

use osb_api::mapset::Beatmap as ApiBeatmap;
use osb_api::math::Vector3;
use osb_api::scene_ops::{SceneCameraValue, SceneInput, SceneKind};
use osb_api::storyboarding2d::{Camera2dInput, Scene2dInput};
use osb_api::storyboarding3d::{BakeOptionsInput, Camera3dInput, Scene3dInput};
use osb_api::world::{
    ActiveItemResult, GeneratorAssignDifficultyRequest, GeneratorAssignMapsetRequest,
    GeneratorSelectDifficultyRequest, GeneratorSelectMapsetRequest, GeneratorTimelineCreateRequest,
    GeneratorTimelineInfoRequest, LodSampleResult, MapsetInput, OptionalBeatmapResult,
    OptionalWorldResult, Scene2dActiveCameraRequest, Scene2dAddCameraRequest,
    Scene2dAddTimelineRequest, Scene3dActiveCameraRequest, Scene3dAddCameraRequest,
    Scene3dAddTimelineRequest, SceneListResult, TimelineContextAddCameraRequest,
    TimelineContextAddSceneRequest, TimelineContextAssignDifficultyRequest,
    TimelineContextAssignMapsetRequest, TimelineContextCreateRequest, TimelineContextInfo,
    TimelineContextInput, TimelineContextRequest, TimelineContextSelectDifficultyRequest,
    TimelineContextSelectMapsetRequest, TimelineContextTimeRequest, WorldAddCameraRequest,
    WorldAddSceneRequest, WorldAddTimelineRequest, WorldCreateRequest, WorldDistanceRequest,
    WorldDofResult, WorldGenerateRequest, WorldInput, WorldSpaceInput, WorldSpaceResult,
    WorldTimeRequest,
};
use osb_runtime::context::{MapsetContext, TimelineContext as RuntimeTimelineContext};
use osb_runtime::math::Vec3;
use osb_runtime::storyboarding::{Scene2dOptions, Storyboard as RuntimeStoryboard};
use osb_runtime::storyboarding3d::{build_scene_with_camera, Bake3dInput, World3d};
use osb_runtime::world::{WorldSpace, WorldSpaceConfig};
use serde::de::DeserializeOwned;
use serde_json::Value;

use crate::{error_json, to_json};

fn parse<T: DeserializeOwned>(value: &Value) -> Result<T, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

// -- active command detection ------------------------------------------------

fn is_keyframe_array(items: &[Value]) -> bool {
    !items.is_empty()
        && items.iter().all(|item| {
            item.is_object()
                && item.get("time").is_some_and(Value::is_number)
                && item.get("value").is_some()
        })
}

fn keyframe_list_active(items: &[Value], time: Option<f64>) -> bool {
    if !is_keyframe_array(items) || items.len() < 2 {
        return false;
    }
    let (Some(first), Some(last)) = (items.first(), items.last()) else {
        return false;
    };
    let (Some(start), Some(end)) = (
        first.get("time").and_then(Value::as_f64),
        last.get("time").and_then(Value::as_f64),
    ) else {
        return false;
    };
    match time {
        Some(time) => time >= start.min(end) && time <= start.max(end),
        None => true,
    }
}

/// Whether a serialized model contains active commands overlapping `time`.
/// A channel/timeline is a command only when it has at least two keys.
pub(crate) fn value_has_active_commands(value: &Value, time: Option<f64>) -> bool {
    match value {
        Value::Object(object) => {
            if let Some(keys) = object.get("keys").and_then(Value::as_array) {
                if keyframe_list_active(keys, time) {
                    return true;
                }
            }
            object
                .values()
                .any(|child| value_has_active_commands(child, time))
        }
        Value::Array(items) => {
            if is_keyframe_array(items) {
                return keyframe_list_active(items, time);
            }
            items
                .iter()
                .any(|child| value_has_active_commands(child, time))
        }
        _ => false,
    }
}

fn timeline_window_active(timeline: &TimelineContextInput, time: Option<f64>) -> bool {
    match (timeline.start_time, timeline.end_time, time) {
        (Some(start), Some(end), Some(time)) => time >= start.min(end) && time <= start.max(end),
        (Some(_), Some(_), None) => true,
        _ => false,
    }
}

fn timeline_has_active_commands(timeline: &TimelineContextInput, time: Option<f64>) -> bool {
    if timeline_window_active(timeline, time) {
        return true;
    }
    let serialized = serde_json::to_value(timeline).unwrap_or(Value::Null);
    value_has_active_commands(&serialized, time)
}

fn camera_dimension(camera: &SceneCameraValue) -> Option<SceneKind> {
    if camera.camera2d.is_some() {
        Some(SceneKind::Scene2d)
    } else if camera.camera3d.is_some() {
        Some(SceneKind::Scene3d)
    } else {
        None
    }
}

fn camera_info_at(
    camera: &SceneCameraValue,
    time: Option<f64>,
) -> (Option<i64>, Option<String>, bool) {
    if let Some(camera2d) = &camera.camera2d {
        let value = serde_json::to_value(camera2d).unwrap_or(Value::Null);
        (
            camera2d.index,
            camera2d.name.clone(),
            value_has_active_commands(&value, time),
        )
    } else if let Some(camera3d) = &camera.camera3d {
        let value = serde_json::to_value(camera3d).unwrap_or(Value::Null);
        (
            camera3d.index,
            camera3d.name.clone(),
            value_has_active_commands(&value, time),
        )
    } else {
        (None, None, false)
    }
}

fn scene_meta(scene: &SceneInput) -> (Option<i64>, Option<String>, Option<SceneKind>) {
    if let Some(scene2d) = &scene.scene2d {
        (
            scene2d.index,
            scene2d.name.clone(),
            Some(SceneKind::Scene2d),
        )
    } else if let Some(scene3d) = &scene.scene3d {
        (
            scene3d.index,
            scene3d.name.clone(),
            Some(SceneKind::Scene3d),
        )
    } else {
        (None, None, None)
    }
}

fn scene_active_at(scene: &SceneInput, time: Option<f64>) -> bool {
    let value = match (&scene.scene2d, &scene.scene3d) {
        (Some(scene), _) => serde_json::to_value(scene).unwrap_or(Value::Null),
        (_, Some(scene)) => serde_json::to_value(scene).unwrap_or(Value::Null),
        _ => Value::Null,
    };
    value_has_active_commands(&value, time)
}

struct ActiveEntry {
    index: Option<i64>,
    name: Option<String>,
    active: bool,
    position: Option<usize>,
    dimension: Option<SceneKind>,
}

fn pick_active(kind: &str, time: Option<f64>, entries: Vec<ActiveEntry>) -> ActiveItemResult {
    let mut best: Option<(i64, usize, ActiveItemResult)> = None;
    for entry in entries {
        if !entry.active {
            continue;
        }
        let pos = entry.position.unwrap_or(0);
        let sort_index = entry.index.unwrap_or(pos as i64);
        let candidate = ActiveItemResult {
            found: true,
            kind: kind.to_string(),
            index: Some(sort_index),
            position: Some(pos),
            name: entry.name,
            dimension: entry.dimension,
            active_commands: true,
            time,
        };
        let better = match &best {
            Some((best_index, best_pos, _)) => (sort_index, pos) >= (*best_index, *best_pos),
            None => true,
        };
        if better {
            best = Some((sort_index, pos, candidate));
        }
    }
    match best {
        Some((_, _, result)) => result,
        None => ActiveItemResult {
            found: false,
            kind: kind.to_string(),
            index: None,
            position: None,
            name: None,
            dimension: None,
            active_commands: false,
            time,
        },
    }
}

// -- world space -------------------------------------------------------------

pub(crate) fn runtime_world_space(space: Option<&WorldSpaceInput>) -> WorldSpace {
    let Some(space) = space else {
        return WorldSpace::default();
    };
    WorldSpace::from_config(&WorldSpaceConfig {
        scale: space.scale,
        size: space.size.map(|size| Vec3::new(size.x, size.y, size.z)),
        near_clip: space.near_clip,
        far_clip: space.far_clip,
        dof_focus: space.dof_focus,
        dof_range: space.dof_range,
        dof_max_blur: space.dof_max_blur,
        lod_distances: space.lod_distances.clone(),
    })
}

fn vector3_json(value: Vec3) -> Vector3 {
    Vector3 {
        x: value.x,
        y: value.y,
        z: value.z,
    }
}

pub fn world_space_result(space: &WorldSpace) -> WorldSpaceResult {
    WorldSpaceResult {
        size: vector3_json(space.size),
        scene_size: vector3_json(space.scene_size),
        scale: space.scale,
        near_clip: space.near_clip,
        far_clip: space.far_clip,
        dof_focus: space.dof_focus,
        dof_range: space.dof_range,
        dof_max_blur: space.dof_max_blur,
        lod_distances: space.lod_distances.clone(),
        lod_levels: space.lod_levels(),
    }
}

fn default_world_input() -> WorldInput {
    WorldInput {
        name: None,
        space: Some(WorldSpaceInput::default()),
        scenes: Vec::new(),
        cameras: Vec::new(),
        timelines: Vec::new(),
        start_time: None,
        end_time: None,
    }
}

fn empty_scene(kind: SceneKind) -> SceneInput {
    match kind {
        SceneKind::Scene2d => SceneInput {
            scene2d: Some(Scene2dInput::default()),
            scene3d: None,
        },
        SceneKind::Scene3d => SceneInput {
            scene2d: None,
            scene3d: Some(Scene3dInput::default()),
        },
    }
}

// -- timeline context conversions / operations --------------------------------

pub(crate) fn runtime_timeline_context(timeline: &TimelineContextInput) -> RuntimeTimelineContext {
    RuntimeTimelineContext {
        name: timeline.name.clone().unwrap_or_default(),
        index: timeline.index,
        start_time: timeline.start_time,
        end_time: timeline.end_time,
        mapsets: timeline
            .mapsets
            .iter()
            .map(|mapset| MapsetContext {
                name: mapset.name.clone(),
                beatmaps: mapset
                    .beatmaps
                    .iter()
                    .map(|beatmap| beatmap.to_runtime())
                    .collect(),
            })
            .collect(),
        active_mapset: timeline.active_mapset.clone(),
        active_difficulty: timeline.active_difficulty.clone(),
    }
}

pub(crate) fn timeline_active_beatmap(timeline: &TimelineContextInput) -> Option<ApiBeatmap> {
    let mapset = timeline
        .active_mapset
        .as_ref()
        .and_then(|name| timeline.mapsets.iter().find(|mapset| &mapset.name == name))
        .or_else(|| timeline.mapsets.first())?;
    if let Some(difficulty) = &timeline.active_difficulty {
        if let Some(beatmap) = mapset
            .beatmaps
            .iter()
            .find(|beatmap| &beatmap.version == difficulty)
        {
            return Some(beatmap.clone());
        }
    }
    mapset.beatmaps.first().cloned()
}

pub(crate) fn timeline_context_info_at(
    timeline: &TimelineContextInput,
    time: Option<f64>,
) -> TimelineContextInfo {
    let beatmap = timeline_active_beatmap(timeline);
    let mapset = timeline
        .active_mapset
        .as_ref()
        .and_then(|name| timeline.mapsets.iter().find(|mapset| &mapset.name == name))
        .or_else(|| timeline.mapsets.first());
    let bpm = beatmap
        .as_ref()
        .map(|beatmap| beatmap.to_runtime().bpm_at(time.unwrap_or(0.0)));
    TimelineContextInfo {
        name: timeline.name.clone(),
        index: timeline.index,
        active_mapset: mapset.map(|mapset| mapset.name.clone()),
        active_difficulty: beatmap.as_ref().map(|beatmap| beatmap.version.clone()),
        mapset_count: timeline.mapsets.len(),
        difficulty_count: mapset.map(|mapset| mapset.beatmaps.len()).unwrap_or(0),
        beatmap,
        bpm,
    }
}

fn assign_mapset(timeline: &mut TimelineContextInput, mapset: MapsetInput, select: bool) {
    let name = mapset.name.clone();
    match timeline
        .mapsets
        .iter_mut()
        .find(|existing| existing.name == name)
    {
        Some(existing) => *existing = mapset,
        None => timeline.mapsets.push(mapset),
    }
    if select || timeline.active_mapset.is_none() {
        timeline.active_mapset = Some(name);
        let mapset = timeline
            .active_mapset
            .as_ref()
            .and_then(|name| timeline.mapsets.iter().find(|mapset| &mapset.name == name));
        let valid = timeline
            .active_difficulty
            .as_ref()
            .is_some_and(|difficulty| {
                mapset.is_some_and(|mapset| {
                    mapset
                        .beatmaps
                        .iter()
                        .any(|beatmap| &beatmap.version == difficulty)
                })
            });
        if !valid {
            timeline.active_difficulty = mapset
                .and_then(|mapset| mapset.beatmaps.first())
                .map(|beatmap| beatmap.version.clone());
        }
    }
}

fn assign_difficulty(
    timeline: &mut TimelineContextInput,
    mapset_name: Option<String>,
    beatmap: ApiBeatmap,
    select: bool,
) {
    let target = mapset_name
        .or_else(|| timeline.active_mapset.clone())
        .or_else(|| timeline.mapsets.first().map(|mapset| mapset.name.clone()))
        .unwrap_or_else(|| "mapset".to_string());
    let mapset = match timeline
        .mapsets
        .iter_mut()
        .find(|mapset| mapset.name == target)
    {
        Some(mapset) => mapset,
        None => {
            timeline.mapsets.push(MapsetInput {
                name: target.clone(),
                beatmaps: Vec::new(),
            });
            timeline.mapsets.last_mut().expect("just pushed")
        }
    };
    let version = beatmap.version.clone();
    match mapset
        .beatmaps
        .iter_mut()
        .find(|existing| existing.version == version)
    {
        Some(existing) => *existing = beatmap,
        None => mapset.beatmaps.push(beatmap),
    }
    if select || timeline.active_difficulty.is_none() {
        timeline.active_mapset = Some(target);
        timeline.active_difficulty = Some(version);
    }
}

fn select_mapset(timeline: &mut TimelineContextInput, name: &str) -> bool {
    let Some(mapset) = timeline.mapsets.iter().find(|mapset| mapset.name == name) else {
        return false;
    };
    timeline.active_mapset = Some(name.to_string());
    let valid = timeline
        .active_difficulty
        .as_ref()
        .is_some_and(|difficulty| {
            mapset
                .beatmaps
                .iter()
                .any(|beatmap| &beatmap.version == difficulty)
        });
    if !valid {
        timeline.active_difficulty = mapset
            .beatmaps
            .first()
            .map(|beatmap| beatmap.version.clone());
    }
    true
}

fn select_difficulty(
    timeline: &mut TimelineContextInput,
    mapset_name: Option<&str>,
    difficulty: &str,
) -> bool {
    let target_mapset = mapset_name
        .map(str::to_string)
        .or_else(|| timeline.active_mapset.clone());
    let found = timeline.mapsets.iter().find(|mapset| {
        target_mapset
            .as_deref()
            .is_none_or(|name| mapset.name == name)
            && mapset
                .beatmaps
                .iter()
                .any(|beatmap| beatmap.version == difficulty)
    });
    let Some(mapset) = found else {
        return false;
    };
    timeline.active_mapset = Some(mapset.name.clone());
    timeline.active_difficulty = Some(difficulty.to_string());
    true
}

// -- world / scene / timeline operations ------------------------------------

fn validate_node3d(node: &osb_api::storyboarding3d::Node3dInput) -> Result<(), String> {
    if node.is_scene.unwrap_or(false) {
        return Err(
            "a scene node may only be added to a world or timeline; use World.addScene or TimelineContext.addScene"
                .to_string(),
        );
    }
    if node.is_camera.unwrap_or(false) {
        return Err(
            "a camera node may only be added to a world, scene or timeline; use addCamera on the host"
                .to_string(),
        );
    }
    for child in &node.children {
        validate_node3d(child)?;
    }
    Ok(())
}

fn validate_camera3d(camera: &Camera3dInput) -> Result<(), String> {
    for child in &camera.children {
        validate_node3d(child)?;
    }
    Ok(())
}

fn validate_scene(scene: &SceneInput) -> Result<(), String> {
    if let Some(scene2d) = &scene.scene2d {
        for timeline in &scene2d.timelines {
            validate_timeline(timeline)?;
        }
        return Ok(());
    }
    if let Some(scene3d) = &scene.scene3d {
        for node in &scene3d.nodes {
            validate_node3d(node)?;
        }
        for camera in std::iter::once(&scene3d.camera).chain(scene3d.cameras.iter()) {
            validate_camera3d(camera)?;
        }
        for timeline in &scene3d.timelines {
            validate_timeline(timeline)?;
        }
        return Ok(());
    }
    Err("scene input needs scene2d or scene3d".to_string())
}

fn validate_timeline(timeline: &TimelineContextInput) -> Result<(), String> {
    for camera in &timeline.cameras {
        if let Some(camera3d) = &camera.camera3d {
            validate_camera3d(camera3d)?;
        }
    }
    for scene in &timeline.scenes {
        validate_scene(scene)?;
    }
    Ok(())
}

fn validate_world(world: &WorldInput) -> Result<(), String> {
    for scene in &world.scenes {
        validate_scene(scene)?;
    }
    for camera in &world.cameras {
        if let Some(camera3d) = &camera.camera3d {
            validate_camera3d(camera3d)?;
        }
    }
    for timeline in &world.timelines {
        validate_timeline(timeline)?;
    }
    Ok(())
}

fn active_world_camera(world: &WorldInput, time: Option<f64>) -> ActiveItemResult {
    let entries = world
        .cameras
        .iter()
        .enumerate()
        .map(|(position, camera)| {
            let (index, name, active) = camera_info_at(camera, time);
            ActiveEntry {
                index,
                name,
                active,
                position: Some(position),
                dimension: camera_dimension(camera),
            }
        })
        .collect();
    pick_active("camera", time, entries)
}

fn active_world_scene(world: &WorldInput, time: Option<f64>) -> ActiveItemResult {
    let entries = world
        .scenes
        .iter()
        .enumerate()
        .map(|(position, scene)| {
            let (index, name, dimension) = scene_meta(scene);
            ActiveEntry {
                index,
                name,
                active: scene_active_at(scene, time),
                position: Some(position),
                dimension,
            }
        })
        .collect();
    pick_active("scene", time, entries)
}

fn active_world_timeline(world: &WorldInput, time: Option<f64>) -> ActiveItemResult {
    let entries = world
        .timelines
        .iter()
        .enumerate()
        .map(|(position, timeline)| ActiveEntry {
            index: timeline.index,
            name: timeline.name.clone(),
            active: timeline_has_active_commands(timeline, time),
            position: Some(position),
            dimension: None,
        })
        .collect();
    pick_active("timeline", time, entries)
}

fn active_scene_camera(
    cameras: &[SceneCameraValue],
    legacy: Option<SceneCameraValue>,
    time: Option<f64>,
) -> ActiveItemResult {
    let mut entries = Vec::new();
    if cameras.is_empty() {
        if let Some(camera) = legacy {
            let (index, name, active) = camera_info_at(&camera, time);
            entries.push(ActiveEntry {
                index,
                name,
                active,
                position: Some(0),
                dimension: camera_dimension(&camera),
            });
        }
    } else {
        for (position, camera) in cameras.iter().enumerate() {
            let (index, name, active) = camera_info_at(camera, time);
            entries.push(ActiveEntry {
                index,
                name,
                active,
                position: Some(position),
                dimension: camera_dimension(camera),
            });
        }
    }
    pick_active("camera", time, entries)
}

fn scene2d_camera_value(camera: &Camera2dInput) -> SceneCameraValue {
    SceneCameraValue {
        camera2d: Some(camera.clone()),
        camera3d: None,
    }
}

fn scene3d_camera_value(camera: &Camera3dInput) -> SceneCameraValue {
    SceneCameraValue {
        camera2d: None,
        camera3d: Some(camera.clone()),
    }
}

pub fn world_create(value: &Value) -> String {
    let request: WorldCreateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut world = default_world_input();
    world.name = request.name;
    world.space = Some(request.space.unwrap_or_default());
    if let Some(kind) = request.kind {
        world.scenes.push(empty_scene(kind));
    }
    to_json(&world)
}

pub fn world_add_scene(value: &Value) -> String {
    let request: WorldAddSceneRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    if let Err(error) = validate_scene(&request.scene) {
        return error_json(&error);
    }
    let mut world = request.world;
    world.scenes.push(request.scene);
    to_json(&world)
}

pub fn world_add_camera(value: &Value) -> String {
    let request: WorldAddCameraRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut world = request.world;
    world.cameras.push(request.camera);
    if let Err(error) = validate_world(&world) {
        return error_json(&error);
    }
    to_json(&world)
}

pub fn world_add_timeline(value: &Value) -> String {
    let request: WorldAddTimelineRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    if let Err(error) = validate_timeline(&request.timeline) {
        return error_json(&error);
    }
    let mut world = request.world;
    world.timelines.push(request.timeline);
    to_json(&world)
}

pub fn world_active_camera(value: &Value) -> String {
    let request: WorldTimeRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&active_world_camera(&request.world, request.time))
}

pub fn world_active_scene(value: &Value) -> String {
    let request: WorldTimeRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&active_world_scene(&request.world, request.time))
}

pub fn world_active_timeline(value: &Value) -> String {
    let request: WorldTimeRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&active_world_timeline(&request.world, request.time))
}

pub fn world_space(value: &Value) -> String {
    let request: osb_api::world::WorldRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let space = runtime_world_space(request.world.space.as_ref());
    to_json(&world_space_result(&space))
}

pub fn world_lod_at(value: &Value) -> String {
    let request: WorldDistanceRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let space = runtime_world_space(request.world.space.as_ref());
    let sample = space.lod_at(request.distance);
    to_json(&LodSampleResult {
        level: sample.level,
        distance: sample.distance,
        ratio: sample.ratio,
        detail_scale: sample.detail_scale,
        distance_to_next: sample.distance_to_next,
    })
}

pub fn world_dof_at(value: &Value) -> String {
    let request: WorldDistanceRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let space = runtime_world_space(request.world.space.as_ref());
    let sample = space.dof_at(request.distance);
    to_json(&WorldDofResult {
        opacity: sample.opacity,
        blur_px: sample.blur_px,
    })
}

fn world_time_range(world: &WorldInput) -> Option<(f64, f64)> {
    let mut times = Vec::new();
    fn collect_times(value: &Value, times: &mut Vec<f64>) {
        match value {
            Value::Object(object) => {
                if let Some(time) = object.get("time").and_then(Value::as_f64) {
                    times.push(time);
                }
                for value in object.values() {
                    collect_times(value, times);
                }
            }
            Value::Array(items) => {
                for item in items {
                    collect_times(item, times);
                }
            }
            _ => {}
        }
    }
    collect_times(
        &serde_json::to_value(world).unwrap_or(Value::Null),
        &mut times,
    );
    let start = times.iter().copied().reduce(f64::min)?;
    let end = times.iter().copied().reduce(f64::max)?;
    Some((start, end))
}

pub fn world_time_range_op(value: &Value) -> String {
    let request: osb_api::world::WorldRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let range = world_time_range(&request.world);
    to_json(&osb_api::scene_ops::TimeRangeResult {
        start: range.map(|(start, _)| start),
        end: range.map(|(_, end)| end),
    })
}

fn apply_space_to_camera(
    camera: &Camera3dInput,
    space: &WorldSpace,
    explicit_space: bool,
) -> Camera3dInput {
    let mut camera = camera.clone();
    if camera.near_clip.is_empty() {
        camera.near_clip.push(osb_api::storyboarding3d::Keyframe1 {
            time: 0.0,
            value: space.near_clip,
        });
    }
    if camera.far_clip.is_empty() {
        camera.far_clip.push(osb_api::storyboarding3d::Keyframe1 {
            time: 0.0,
            value: space.far_clip,
        });
    }
    if explicit_space {
        if camera.dof_focus.is_empty() {
            camera.dof_focus.push(osb_api::storyboarding3d::Keyframe1 {
                time: 0.0,
                value: space.dof_focus,
            });
        }
        if camera.dof_range.is_empty() {
            camera.dof_range.push(osb_api::storyboarding3d::Keyframe1 {
                time: 0.0,
                value: space.dof_range,
            });
        }
        if camera.dof_max_blur.is_empty() {
            camera
                .dof_max_blur
                .push(osb_api::storyboarding3d::Keyframe1 {
                    time: 0.0,
                    value: space.dof_max_blur,
                });
        }
    }
    camera
}

fn active_camera_input_3d(scene: &Scene3dInput, time: Option<f64>) -> Camera3dInput {
    if scene.cameras.is_empty() {
        return scene.camera.clone();
    }
    let mut best: Option<(i64, usize, &Camera3dInput)> = None;
    for (position, camera) in scene.cameras.iter().enumerate() {
        let active =
            value_has_active_commands(&serde_json::to_value(camera).unwrap_or(Value::Null), time);
        if !active {
            continue;
        }
        let index = camera.index.unwrap_or(position as i64);
        if best
            .as_ref()
            .is_none_or(|(best_index, best_pos, _)| (index, position) >= (*best_index, *best_pos))
        {
            best = Some((index, position, camera));
        }
    }
    best.map(|(_, _, camera)| camera.clone())
        .unwrap_or_else(|| scene.cameras[0].clone())
}

fn active_camera_input_2d(scene: &Scene2dInput, time: Option<f64>) -> Camera2dInput {
    if scene.cameras.is_empty() {
        return scene.camera.clone().unwrap_or_default();
    }
    let mut best: Option<(i64, usize, &Camera2dInput)> = None;
    for (position, camera) in scene.cameras.iter().enumerate() {
        let active =
            value_has_active_commands(&serde_json::to_value(camera).unwrap_or(Value::Null), time);
        if !active {
            continue;
        }
        let index = camera.index.unwrap_or(position as i64);
        if best
            .as_ref()
            .is_none_or(|(best_index, best_pos, _)| (index, position) >= (*best_index, *best_pos))
        {
            best = Some((index, position, camera));
        }
    }
    best.map(|(_, _, camera)| camera.clone())
        .unwrap_or_else(|| scene.cameras[0].clone())
}

fn options2d(options: &BakeOptionsInput) -> Scene2dOptions {
    Scene2dOptions {
        start_time: options.start_time.unwrap_or(0.0),
        end_time: options.end_time.unwrap_or(0.0),
        time_step: options.time_step.unwrap_or(16.0),
        tolerance_2d: options.tolerance_2d.unwrap_or(0.1),
        tolerance_1d: options.tolerance_1d.unwrap_or(0.001),
        decimals: options.decimals.unwrap_or(3),
    }
}

pub(crate) fn bake_scene_input(
    scene: &SceneInput,
    options: &BakeOptionsInput,
    space: &WorldSpace,
    explicit_space: bool,
    storyboard: &mut RuntimeStoryboard,
) -> Result<(), String> {
    if let Some(scene2d) = &scene.scene2d {
        let start = options.start_time.or_else(|| {
            (scene2d.end_time.unwrap_or(0.0) > scene2d.start_time.unwrap_or(0.0))
                .then_some(scene2d.start_time.unwrap_or(0.0))
        });
        let mut selected = scene2d.clone();
        selected.camera = Some(active_camera_input_2d(scene2d, start));
        selected.cameras = Vec::new();
        let value = serde_json::to_value(&selected).map_err(|error| error.to_string())?;
        let runtime_scene = crate::helpers::parse_scene2d(&value)?;
        runtime_scene.bake_into(storyboard, &options2d(options));
        return Ok(());
    }
    let Some(scene3d) = &scene.scene3d else {
        return Err("scene input needs scene2d or scene3d".to_string());
    };
    let start = options.start_time.or(scene3d.options.start_time);
    let mut selected = scene3d.clone();
    selected.camera = apply_space_to_camera(
        &active_camera_input_3d(scene3d, start),
        space,
        explicit_space,
    );
    selected.cameras = Vec::new();
    let value = serde_json::to_value(&selected).map_err(|error| error.to_string())?;
    let input: Bake3dInput = parse(&value)?;
    let (mut root, camera, bake_options) = build_scene_with_camera(&input);
    crate::scene3d::attach_scene2d(&mut root, &input.nodes)?;
    let world = World3d {
        root,
        camera,
        ..Default::default()
    };
    world.bake_into(storyboard, &bake_options, &options2d(options));
    Ok(())
}

pub fn world_generate(value: &Value) -> String {
    let request: WorldGenerateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let space = runtime_world_space(request.world.space.as_ref());
    let explicit_space = request.world.space.is_some();
    let mut storyboard = RuntimeStoryboard::new();
    let time = request.options.start_time;
    let active_scene = active_world_scene(&request.world, time);
    let mut scenes: Vec<SceneInput> = Vec::new();
    if active_scene.found {
        if let Some(scene) = active_scene
            .position
            .and_then(|position| request.world.scenes.get(position))
        {
            scenes.push(scene.clone());
        }
    } else {
        scenes.extend(request.world.scenes.iter().cloned());
    }
    let active_timeline = active_world_timeline(&request.world, time);
    if let Some(position) = active_timeline.position {
        if let Some(timeline) = request.world.timelines.get(position) {
            scenes.extend(timeline.scenes.iter().cloned());
        }
    }
    for scene in &scenes {
        if let Err(error) = bake_scene_input(
            scene,
            &request.options,
            &space,
            explicit_space,
            &mut storyboard,
        ) {
            return error_json(&error);
        }
    }
    to_json(&osb_api::storyboard::Storyboard::from(&storyboard))
}

pub fn scene2d_add_camera(value: &Value) -> String {
    let request: Scene2dAddCameraRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut scene = request.scene;
    scene.cameras.push(request.camera);
    to_json(&scene)
}

pub fn scene2d_add_timeline(value: &Value) -> String {
    let request: Scene2dAddTimelineRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    if let Err(error) = validate_timeline(&request.timeline) {
        return error_json(&error);
    }
    let mut scene = request.scene;
    scene.timelines.push(request.timeline);
    to_json(&scene)
}

pub fn scene2d_active_camera(value: &Value) -> String {
    let request: Scene2dActiveCameraRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let cameras: Vec<SceneCameraValue> = request
        .scene
        .cameras
        .iter()
        .map(scene2d_camera_value)
        .collect();
    let legacy = request.scene.camera.as_ref().map(scene2d_camera_value);
    to_json(&active_scene_camera(&cameras, legacy, request.time))
}

pub fn scene3d_add_camera(value: &Value) -> String {
    let request: Scene3dAddCameraRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    if let Err(error) = validate_camera3d(&request.camera) {
        return error_json(&error);
    }
    let mut scene = request.scene;
    scene.cameras.push(request.camera);
    to_json(&scene)
}

pub fn scene3d_add_timeline(value: &Value) -> String {
    let request: Scene3dAddTimelineRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    if let Err(error) = validate_timeline(&request.timeline) {
        return error_json(&error);
    }
    let mut scene = request.scene;
    scene.timelines.push(request.timeline);
    to_json(&scene)
}

pub fn scene3d_active_camera(value: &Value) -> String {
    let request: Scene3dActiveCameraRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let cameras: Vec<SceneCameraValue> = request
        .scene
        .cameras
        .iter()
        .map(scene3d_camera_value)
        .collect();
    let legacy = (request.scene.camera != Camera3dInput::default())
        .then(|| scene3d_camera_value(&request.scene.camera));
    to_json(&active_scene_camera(&cameras, legacy, request.time))
}

pub fn timeline_create(value: &Value) -> String {
    let request: TimelineContextCreateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&TimelineContextInput {
        name: request.name,
        index: request.index,
        start_time: request.start_time,
        end_time: request.end_time,
        ..TimelineContextInput::default()
    })
}

pub fn timeline_add_camera(value: &Value) -> String {
    let request: TimelineContextAddCameraRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    if let Some(camera3d) = &request.camera.camera3d {
        if let Err(error) = validate_camera3d(camera3d) {
            return error_json(&error);
        }
    }
    let mut timeline = request.timeline;
    timeline.cameras.push(request.camera);
    to_json(&timeline)
}

pub fn timeline_add_scene(value: &Value) -> String {
    let request: TimelineContextAddSceneRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    if let Err(error) = validate_scene(&request.scene) {
        return error_json(&error);
    }
    let mut timeline = request.timeline;
    timeline.scenes.push(request.scene);
    to_json(&timeline)
}

pub fn timeline_assign_mapset(value: &Value) -> String {
    let request: TimelineContextAssignMapsetRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut timeline = request.timeline;
    assign_mapset(
        &mut timeline,
        request.mapset,
        request.select.unwrap_or(true),
    );
    to_json(&timeline)
}

pub fn timeline_assign_difficulty(value: &Value) -> String {
    let request: TimelineContextAssignDifficultyRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut timeline = request.timeline;
    assign_difficulty(
        &mut timeline,
        request.mapset,
        request.beatmap,
        request.select.unwrap_or(true),
    );
    to_json(&timeline)
}

pub fn timeline_select_mapset(value: &Value) -> String {
    let request: TimelineContextSelectMapsetRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut timeline = request.timeline;
    select_mapset(&mut timeline, &request.name);
    to_json(&timeline)
}

pub fn timeline_select_difficulty(value: &Value) -> String {
    let request: TimelineContextSelectDifficultyRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut timeline = request.timeline;
    select_difficulty(
        &mut timeline,
        request.mapset.as_deref(),
        &request.difficulty,
    );
    to_json(&timeline)
}

pub fn timeline_active_beatmap_op(value: &Value) -> String {
    let request: TimelineContextRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&OptionalBeatmapResult {
        beatmap: timeline_active_beatmap(&request.timeline),
    })
}

pub fn timeline_context_info_op(value: &Value) -> String {
    let request: TimelineContextTimeRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&timeline_context_info_at(&request.timeline, request.time))
}

// -- generator runtime helpers (stateless value side) ------------------------

pub(crate) fn runtime_world_create(request: WorldCreateRequest) -> WorldInput {
    let mut world = default_world_input();
    world.name = request.name;
    world.space = Some(request.space.unwrap_or_default());
    if let Some(kind) = request.kind {
        world.scenes.push(empty_scene(kind));
    }
    world
}

pub(crate) fn empty_scene_value(kind: SceneKind) -> SceneInput {
    empty_scene(kind)
}

pub(crate) fn assign_mapset_value(
    timeline: &mut TimelineContextInput,
    mapset: MapsetInput,
    select: bool,
) {
    assign_mapset(timeline, mapset, select);
}

pub(crate) fn assign_difficulty_value(
    timeline: &mut TimelineContextInput,
    mapset: Option<String>,
    beatmap: ApiBeatmap,
    select: bool,
) {
    assign_difficulty(timeline, mapset, beatmap, select);
}

pub(crate) fn select_mapset_value(timeline: &mut TimelineContextInput, name: &str) -> bool {
    select_mapset(timeline, name)
}

pub(crate) fn select_difficulty_value(
    timeline: &mut TimelineContextInput,
    mapset: Option<&str>,
    difficulty: &str,
) -> bool {
    select_difficulty(timeline, mapset, difficulty)
}

pub(crate) fn timeline_commands_active_at(
    timeline: &TimelineContextInput,
    time: Option<f64>,
) -> bool {
    timeline_has_active_commands(timeline, time)
}

pub(crate) fn active_timeline_result(world: &WorldInput, time: Option<f64>) -> ActiveItemResult {
    active_world_timeline(world, time)
}

pub(crate) fn select_active_camera3d(scene: &Scene3dInput, time: Option<f64>) -> Camera3dInput {
    active_camera_input_3d(scene, time)
}

// Stateless generator ops kept in the bridge for compatibility with value
// factories; runtime uniqueness is enforced in runtime.rs.
pub fn generator_world_stateless(_value: &Value) -> String {
    to_json(&OptionalWorldResult { world: None })
}

pub fn generator_scenes_stateless(_value: &Value) -> String {
    to_json(&SceneListResult {
        scenes: Vec::new(),
        count: 0,
    })
}

pub fn generator_create_timeline(value: &Value) -> String {
    let request: GeneratorTimelineCreateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&TimelineContextInput {
        name: request.name,
        index: request.index,
        ..TimelineContextInput::default()
    })
}

pub fn generator_select_timeline(_value: &Value) -> String {
    to_json(&osb_api::BoolResult { value: false })
}

pub fn generator_active_timeline(_value: &Value) -> String {
    to_json(&ActiveItemResult {
        found: false,
        kind: "timeline".to_string(),
        ..ActiveItemResult::default()
    })
}

pub fn generator_assign_mapset(value: &Value) -> String {
    let request: Result<GeneratorAssignMapsetRequest, _> = parse(value);
    match request {
        Ok(_) => to_json(&TimelineContextInfo::default()),
        Err(error) => error_json(&error),
    }
}

pub fn generator_assign_difficulty(value: &Value) -> String {
    let request: Result<GeneratorAssignDifficultyRequest, _> = parse(value);
    match request {
        Ok(_) => to_json(&TimelineContextInfo::default()),
        Err(error) => error_json(&error),
    }
}

pub fn generator_select_mapset(value: &Value) -> String {
    let request: Result<GeneratorSelectMapsetRequest, _> = parse(value);
    match request {
        Ok(_) => to_json(&osb_api::BoolResult { value: false }),
        Err(error) => error_json(&error),
    }
}

pub fn generator_select_difficulty(value: &Value) -> String {
    let request: Result<GeneratorSelectDifficultyRequest, _> = parse(value);
    match request {
        Ok(_) => to_json(&osb_api::BoolResult { value: false }),
        Err(error) => error_json(&error),
    }
}

pub fn generator_active_context(value: &Value) -> String {
    let request: Result<GeneratorTimelineInfoRequest, _> = parse(value);
    match request {
        Ok(_) => to_json(&TimelineContextInfo::default()),
        Err(error) => error_json(&error),
    }
}

#[cfg(test)]
mod tests {
    use super::*;
    use serde_json::json;

    fn run(op: fn(&Value) -> String, value: Value) -> Value {
        serde_json::from_str(&op(&value)).unwrap()
    }

    fn osu(version: &str, beat_ms: i32) -> ApiBeatmap {
        let text = format!(
            "osu file format v14\n\n[General]\nAudioFilename: audio.mp3\n[Metadata]\nTitle:Song\nArtist:Artist\nCreator:Mapper\nVersion:{version}\n[Difficulty]\nHPDrainRate:5\nCircleSize:4\nOverallDifficulty:6\nApproachRate:8\nSliderMultiplier:1.4\nSliderTickRate:1\n[TimingPoints]\n0,{beat_ms},4,1,1,100,1,0\n[HitObjects]\n256,192,1000,1,0,0:0:0:0:\n"
        );
        let beatmap = osb_runtime::mapset::parse_osu(&text).unwrap();
        ApiBeatmap::from(&beatmap)
    }

    #[test]
    fn world_default_space_is_a_multiple_of_scene_space_and_drives_lod_and_dof() {
        let created = run(world_create, json!({ "name": "main" }));
        assert!(created["space"].is_object());
        let space = run(world_space, json!({ "world": created }));
        let scale = space["scale"].as_f64().unwrap();
        assert!((10.0..=50.0).contains(&scale), "scale = {scale}");
        assert!(
            space["size"]["x"].as_f64().unwrap()
                >= space["sceneSize"]["x"].as_f64().unwrap() * 10.0
        );
        assert!(space["lodLevels"].as_u64().unwrap() >= 2);
        let near = run(world_lod_at, json!({ "world": created, "distance": 0.0 }));
        assert_eq!(near["level"], 0);
        let far = run(
            world_lod_at,
            json!({ "world": created, "distance": 1_000_000.0 }),
        );
        assert!(far["level"].as_u64().unwrap() > 0);
        assert!(far["detailScale"].as_f64().unwrap() < near["detailScale"].as_f64().unwrap());
        let focus = space["dofFocus"].as_f64().unwrap();
        let sharp = run(world_dof_at, json!({ "world": created, "distance": focus }));
        assert_eq!(sharp["opacity"], 1.0);
        let blurred = run(
            world_dof_at,
            json!({ "world": created, "distance": focus + 1_000_000.0 }),
        );
        assert!(blurred["opacity"].as_f64().unwrap() < 1.0);
        assert!(blurred["blurPx"].as_f64().unwrap() > 0.0);
    }

    #[test]
    fn active_camera_is_the_active_command_camera_with_largest_index() {
        let animated_camera = |index: i64, name: &str, start: f64, end: f64| {
            json!({
                "camera2d": {
                    "name": name,
                    "index": index,
                    "position": { "keys": [
                        { "time": start, "value": [0, 0] },
                        { "time": end, "value": [100, 0] }
                    ]}
                }
            })
        };
        let world = json!({
            "cameras": [
                animated_camera(2, "low", 0.0, 100.0),
                animated_camera(9, "high", 0.0, 100.0),
                animated_camera(20, "inactive-window", 500.0, 600.0),
                { "camera2d": { "name": "static", "index": 50, "position": { "keys": [{ "time": 0, "value": [0, 0] }] } } }
            ]
        });
        let active = run(world_active_camera, json!({ "world": world, "time": 50 }));
        assert_eq!(active["found"], true);
        assert_eq!(active["name"], "high");
        assert_eq!(active["index"], 9);
        assert_eq!(active["position"], 1);
    }

    #[test]
    fn active_scene_uses_the_same_largest_index_rule() {
        let scene = |index: i64, name: &str| {
            json!({
                "scene2d": {
                    "name": name,
                    "index": index,
                    "root": {
                        "transform": {
                            "position": { "keys": [
                                { "time": 0, "value": [0, 0] },
                                { "time": 100, "value": [50, 0] }
                            ]}
                        }
                    }
                }
            })
        };
        let world = json!({
            "scenes": [scene(1, "first"), scene(6, "second"), scene(3, "third")]
        });
        let active = run(world_active_scene, json!({ "world": world, "time": 50 }));
        assert_eq!(active["found"], true);
        assert_eq!(active["name"], "second");
        assert_eq!(active["index"], 6);
        assert_eq!(active["dimension"], "scene2d");
    }

    #[test]
    fn timeline_context_switches_mapsets_and_difficulties_and_exposes_active_beatmap() {
        let timeline = run(timeline_create, json!({ "name": "speed" }));
        let easy = osu("Easy", 500);
        let hard = osu("Hard", 400);
        let timeline = run(
            timeline_assign_mapset,
            json!({
                "timeline": timeline,
                "mapset": { "name": "set-a", "beatmaps": [easy, hard] }
            }),
        );
        let set_b = run(
            timeline_assign_mapset,
            json!({
                "timeline": timeline,
                "mapset": { "name": "set-b", "beatmaps": [osu("Insane", 300)] },
                "select": false
            }),
        );
        assert_eq!(set_b["activeMapset"], "set-a");
        let selected = run(
            timeline_select_difficulty,
            json!({ "timeline": set_b, "difficulty": "Hard" }),
        );
        assert_eq!(selected["activeDifficulty"], "Hard");
        let active = run(timeline_active_beatmap_op, json!({ "timeline": selected }));
        assert_eq!(active["beatmap"]["version"], "Hard");
        let info = run(
            timeline_context_info_op,
            json!({ "timeline": selected, "time": 0 }),
        );
        assert_eq!(info["activeDifficulty"], "Hard");
        assert!((info["bpm"].as_f64().unwrap() - 150.0).abs() < 1e-6);
        let switched = run(
            timeline_select_difficulty,
            json!({ "timeline": selected, "difficulty": "Easy" }),
        );
        let info = run(
            timeline_context_info_op,
            json!({ "timeline": switched, "time": 0 }),
        );
        assert!((info["bpm"].as_f64().unwrap() - 120.0).abs() < 1e-6);
        assert_eq!(info["difficultyCount"], 2);
    }

    #[test]
    fn timeline_hosts_cameras_and_scenes_and_world_hosts_timelines() {
        let timeline = run(timeline_create, json!({ "name": "tl" }));
        let timeline = run(
            timeline_add_scene,
            json!({ "timeline": timeline, "scene": { "scene2d": { "name": "hosted" } } }),
        );
        let timeline = run(
            timeline_add_camera,
            json!({
                "timeline": timeline,
                "camera": { "camera2d": { "name": "cam", "index": 1 } }
            }),
        );
        assert_eq!(timeline["scenes"].as_array().unwrap().len(), 1);
        assert_eq!(timeline["cameras"].as_array().unwrap().len(), 1);
        let world = run(
            world_add_timeline,
            json!({ "world": { "space": {} }, "timeline": timeline }),
        );
        assert_eq!(world["timelines"].as_array().unwrap().len(), 1);
    }

    #[test]
    fn world_bake_selects_active_camera_and_scene() {
        let world = json!({
            "space": {},
            "scenes": [{
                "scene2d": {
                    "name": "main",
                    "index": 1,
                    "root": { "children": [{ "sprite": { "texturePath": "sb/dot.png", "origin": "Centre" } }] },
                    "cameras": [
                        { "name": "low", "index": 1, "position": { "keys": [{ "time": 0, "value": [0, 0] }, { "time": 100, "value": [0, 0] }] }, "zoom": { "keys": [{ "time": 0, "value": [1, 1] }, { "time": 100, "value": [1, 1] }] } },
                        { "name": "high", "index": 5, "position": { "keys": [{ "time": 0, "value": [0, 0] }, { "time": 100, "value": [100, 0] }] }, "zoom": { "keys": [{ "time": 0, "value": [2, 2] }, { "time": 100, "value": [2, 2] }] } }
                    ]
                }
            }],
            "options": { "startTime": 0, "endTime": 100 }
        });
        let baked = run(
            world_generate,
            json!({ "world": world, "options": { "startTime": 0, "endTime": 100 } }),
        );
        assert!(baked["layers"].is_array(), "baked = {baked}");
        let output = baked.to_string();
        assert!(output.contains("sb/dot.png"), "output = {output}");
    }
}
