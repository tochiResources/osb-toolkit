//! World, scene ownership, camera selection and timeline-context operations.

use osb_api::mapset::Beatmap as ApiBeatmap;
use osb_api::math::Vector3;
use osb_api::scene_ops::{DimensionKind, Scene, SceneCameraValue};
use osb_api::storyboarding2d::{Camera2d, Scene2d};
use osb_api::storyboarding3d::{BakeOptions, Camera3d, Scene3d};
use osb_api::world::{
    ActiveItemResult, GeneratorAssignDifficultyRequest, GeneratorAssignMapsetRequest,
    GeneratorSelectDifficultyRequest, GeneratorSelectMapsetRequest, GeneratorTimelineCreateRequest,
    GeneratorTimelineInfoRequest, LodSampleResult, Mapset, OptionalBeatmapResult,
    OptionalWorldResult, Scene2dAddTimelineRequest, Scene3dAddTimelineRequest, SceneListResult,
    TimelineContext, TimelineContextAddSceneRequest, TimelineContextAssignDifficultyRequest,
    TimelineContextAssignMapsetRequest, TimelineContextCreateRequest, TimelineContextInfo,
    TimelineContextRequest, TimelineContextSelectDifficultyRequest,
    TimelineContextSelectMapsetRequest, TimelineContextTimeRequest, World, WorldAddCameraRequest,
    WorldAddSceneRequest, WorldAddTimelineRequest, WorldCreateRequest, WorldDistanceRequest,
    WorldDofResult, WorldGenerateRequest, WorldSpace as ApiWorldSpace, WorldSpaceResult,
    WorldTimeRequest,
};
use osb_runtime::context::{MapsetContext, TimelineContext as RuntimeTimelineContext};
use osb_runtime::math::Vec3;
use osb_runtime::storyboarding::{Node2d, Scene2dOptions, Storyboard as RuntimeStoryboard};
use osb_runtime::storyboarding3d::input::{build_node_base, NodeInput};
use osb_runtime::storyboarding3d::{build_scene_with_camera, Bake3dInput, World3d};
use osb_runtime::world::{WorldSpace, WorldSpaceConfig};
use serde::de::DeserializeOwned;
use serde_json::{json, Value};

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

fn timeline_window_active(timeline: &TimelineContext, time: Option<f64>) -> bool {
    match (timeline.start_time, timeline.end_time, time) {
        (Some(start), Some(end), Some(time)) => time >= start.min(end) && time <= start.max(end),
        (Some(_), Some(_), None) => true,
        _ => false,
    }
}

fn timeline_has_active_commands(timeline: &TimelineContext, time: Option<f64>) -> bool {
    if timeline_window_active(timeline, time) {
        return true;
    }
    let serialized = serde_json::to_value(timeline).unwrap_or(Value::Null);
    value_has_active_commands(&serialized, time)
}

fn camera_dimension(camera: &SceneCameraValue) -> Option<DimensionKind> {
    if camera.camera2d.is_some() {
        Some(DimensionKind::TwoD)
    } else if camera.camera3d.is_some() {
        Some(DimensionKind::ThreeD)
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

fn scene_meta(scene: &Scene) -> (Option<i64>, Option<String>, Option<DimensionKind>) {
    if let Some(scene2d) = &scene.scene2d {
        (
            scene2d.index,
            scene2d.name.clone(),
            Some(DimensionKind::TwoD),
        )
    } else if let Some(scene3d) = &scene.scene3d {
        (
            scene3d.index,
            scene3d.name.clone(),
            Some(DimensionKind::ThreeD),
        )
    } else {
        (None, None, None)
    }
}

fn scene_active_at(scene: &Scene, time: Option<f64>) -> bool {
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
    dimension: Option<DimensionKind>,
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

pub(crate) fn runtime_world_space(space: Option<&ApiWorldSpace>) -> WorldSpace {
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

/// The explicit near/far clip bounds of a 3D camera's keyframes.
fn camera_clip_bounds(camera: &Camera3d) -> (Option<f64>, Option<f64>) {
    let near = camera
        .near_clip
        .iter()
        .map(|key| key.value)
        .filter(|value| value.is_finite())
        .reduce(f64::min);
    let far = camera
        .far_clip
        .iter()
        .map(|key| key.value)
        .filter(|value| value.is_finite())
        .reduce(f64::max);
    (near, far)
}

/// Resolves a world's space and widens its clip range to cover every camera
/// hosted by the world. World space never clips inside a hosted camera's near
/// or far clip range.
pub(crate) fn runtime_world_space_for_world(world: &World) -> WorldSpace {
    let mut near: Option<f64> = None;
    let mut far: Option<f64> = None;
    for camera in &world.cameras {
        let Some(camera3d) = &camera.camera3d else {
            continue;
        };
        let (camera_near, camera_far) = camera_clip_bounds(camera3d);
        if let Some(value) = camera_near {
            near = Some(near.map_or(value, |current| current.min(value)));
        }
        if let Some(value) = camera_far {
            far = Some(far.map_or(value, |current| current.max(value)));
        }
    }
    runtime_world_space(world.space.as_ref()).cover_camera_clips(near, far)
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

fn default_world_input() -> World {
    World {
        name: None,
        space: Some(ApiWorldSpace::default()),
        ..World::default()
    }
}

fn world_from_create(request: WorldCreateRequest, kind: Option<DimensionKind>) -> World {
    let mut world = default_world_input();
    world.name = request.name;
    world.space = Some(request.space.unwrap_or_default());
    world.position = request.position;
    world.scale = request.scale;
    world.rotation = request.rotation;
    world.rotation_x = request.rotation_x;
    world.rotation_y = request.rotation_y;
    world.rotation_z = request.rotation_z;
    world.orientation = request.orientation;
    world.pivot = request.pivot;
    world.z_depth = request.z_depth;
    world.color = request.color;
    world.opacity = request.opacity;
    world.timeline = request.timeline;
    world.children = request.children;
    if let Some(kind) = kind {
        world.scenes.push(empty_scene(kind));
    }
    world.reindex_nodes();
    world
}

fn empty_scene(kind: DimensionKind) -> Scene {
    match kind {
        DimensionKind::TwoD => Scene {
            scene2d: Some(Scene2d::default()),
            scene3d: None,
        },
        DimensionKind::ThreeD => Scene {
            scene2d: None,
            scene3d: Some(Scene3d::default()),
        },
    }
}

// -- timeline context conversions / operations --------------------------------

pub(crate) fn runtime_timeline_context(timeline: &TimelineContext) -> RuntimeTimelineContext {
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

pub(crate) fn timeline_active_beatmap(timeline: &TimelineContext) -> Option<ApiBeatmap> {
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
    timeline: &TimelineContext,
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

fn assign_mapset(timeline: &mut TimelineContext, mapset: Mapset, select: bool) {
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
    timeline: &mut TimelineContext,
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
            timeline.mapsets.push(Mapset {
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

fn select_mapset(timeline: &mut TimelineContext, name: &str) -> bool {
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
    timeline: &mut TimelineContext,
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

fn validate_node3d(node: &osb_api::storyboarding3d::Node3d) -> Result<(), String> {
    if node.is_scene.unwrap_or(false) {
        return Err(
            "a scene node may only be added to a world or timeline; use World.addScene or TimelineContext.addScene"
                .to_string(),
        );
    }
    if node.is_camera.unwrap_or(false) {
        return Err("a camera node may only be added to a world; use World.addCamera".to_string());
    }
    for child in &node.children {
        validate_node3d(child)?;
    }
    Ok(())
}

fn validate_camera3d(camera: &Camera3d) -> Result<(), String> {
    for child in &camera.children {
        validate_node3d(child)?;
    }
    Ok(())
}

fn validate_scene(scene: &Scene) -> Result<(), String> {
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
        for timeline in &scene3d.timelines {
            validate_timeline(timeline)?;
        }
        return Ok(());
    }
    Err("scene input needs scene2d or scene3d".to_string())
}

fn validate_timeline(timeline: &TimelineContext) -> Result<(), String> {
    for scene in &timeline.scenes {
        validate_scene(scene)?;
    }
    Ok(())
}

fn validate_world(world: &World) -> Result<(), String> {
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
    for child in &world.children {
        validate_node3d(child)?;
    }
    Ok(())
}

fn active_world_camera(world: &World, time: Option<f64>) -> ActiveItemResult {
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

fn active_world_scene(world: &World, time: Option<f64>) -> ActiveItemResult {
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

fn active_world_timeline(world: &World, time: Option<f64>) -> ActiveItemResult {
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

pub fn world_create(value: &Value) -> String {
    world_create_with(value, None)
}

/// `World2d.create` / `World3d.create`: a world with an initial empty scene of
/// the class dimension.
pub fn world_create_with(value: &Value, kind: Option<DimensionKind>) -> String {
    let request: WorldCreateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&world_from_create(request, kind))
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
    let mut scene = request.scene;
    scene.reindex_nodes();
    world.scenes.push(scene);
    world.reindex_nodes();
    to_json(&world)
}

pub fn world_add_camera(value: &Value) -> String {
    let request: WorldAddCameraRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut world = request.world;
    let mut camera = request.camera;
    camera.reindex_nodes();
    world.cameras.push(camera);
    if let Err(error) = validate_world(&world) {
        return error_json(&error);
    }
    world.reindex_nodes();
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
    world.reindex_nodes();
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
    let space = runtime_world_space_for_world(&request.world);
    to_json(&world_space_result(&space))
}

pub fn world_lod_at(value: &Value) -> String {
    let request: WorldDistanceRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let space = runtime_world_space_for_world(&request.world);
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
    let space = runtime_world_space_for_world(&request.world);
    let sample = space.dof_at(request.distance);
    to_json(&WorldDofResult {
        opacity: sample.opacity,
        blur_px: sample.blur_px,
    })
}

fn world_time_range(world: &World) -> Option<(f64, f64)> {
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

fn apply_space_to_camera(camera: &Camera3d, space: &WorldSpace, explicit_space: bool) -> Camera3d {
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

fn active_world_camera_value(
    world: &World,
    time: Option<f64>,
    dimension: DimensionKind,
) -> Option<&SceneCameraValue> {
    let mut best: Option<(i64, usize, &SceneCameraValue)> = None;
    for (position, camera) in world.cameras.iter().enumerate() {
        if camera_dimension(camera) != Some(dimension) {
            continue;
        }
        let (index, _, active) = camera_info_at(camera, time);
        if !active {
            continue;
        }
        let sort_index = index.unwrap_or(position as i64);
        if best.as_ref().is_none_or(|(best_index, best_pos, _)| {
            (sort_index, position) >= (*best_index, *best_pos)
        }) {
            best = Some((sort_index, position, camera));
        }
    }
    best.map(|(_, _, camera)| camera).or_else(|| {
        world
            .cameras
            .iter()
            .find(|camera| camera_dimension(camera) == Some(dimension))
    })
}

/// The default 3D camera used when a scene is baked without a world camera.
pub(crate) fn fallback_camera3d() -> Camera3d {
    Camera3d {
        position: vec![osb_api::storyboarding3d::Keyframe3 {
            time: 0.0,
            value: [0.0, 0.0, 5.0],
        }],
        ..Default::default()
    }
}

fn world_node_input(world: &World) -> Result<NodeInput, String> {
    let value = serde_json::to_value(world).map_err(|error| error.to_string())?;
    let mut input = serde_json::Map::new();
    if let Some(object) = value.as_object() {
        for key in [
            "name",
            "position",
            "scale",
            "rotation",
            "rotationX",
            "rotationY",
            "rotationZ",
            "orientation",
            "pivot",
            "zDepth",
            "color",
            "opacity",
            "timeline",
        ] {
            if let Some(value) = object.get(key) {
                input.insert(key.to_string(), value.clone());
            }
        }
    }
    serde_json::from_value(Value::Object(input)).map_err(|error| error.to_string())
}

fn wrap_world_root_3d(
    world: &World,
    root: osb_runtime::storyboarding3d::node::Node3d,
) -> Result<osb_runtime::storyboarding3d::node::Node3d, String> {
    let input = world_node_input(world)?;
    let mut node = build_node_base(&input);
    node.children.push(Box::new(root));
    Ok(node)
}

fn keyframe3_2d_channel(keys: &[osb_api::storyboarding3d::Keyframe3]) -> Value {
    json!({
        "keys": keys.iter().map(|key| json!({
            "time": key.time,
            "value": [key.value[0], key.value[1]],
        })).collect::<Vec<Value>>()
    })
}

fn keyframe3_z_channel(keys: &[osb_api::storyboarding3d::Keyframe3]) -> Value {
    json!({
        "keys": keys.iter().map(|key| json!({
            "time": key.time,
            "value": [key.value[2]],
        })).collect::<Vec<Value>>()
    })
}

fn keyframe1_channel(keys: &[osb_api::storyboarding3d::Keyframe1]) -> Value {
    json!({
        "keys": keys.iter().map(|key| json!({
            "time": key.time,
            "value": [key.value],
        })).collect::<Vec<Value>>()
    })
}

fn keyframe4_channel(keys: &[osb_api::storyboarding3d::Keyframe4]) -> Value {
    json!({
        "keys": keys.iter().map(|key| json!({
            "time": key.time,
            "value": key.value,
        })).collect::<Vec<Value>>()
    })
}

fn wrap_world_root_2d(world: &World, root: Node2d) -> Result<Node2d, String> {
    let mut transform = serde_json::Map::new();
    if !world.position.is_empty() {
        transform.insert(
            "position".to_string(),
            keyframe3_2d_channel(&world.position),
        );
    }
    if !world.scale.is_empty() {
        transform.insert("scale".to_string(), keyframe3_2d_channel(&world.scale));
    }
    if !world.rotation_z.is_empty() {
        transform.insert("rotation".to_string(), keyframe1_channel(&world.rotation_z));
    } else if !world.rotation.is_empty() {
        transform.insert("rotation".to_string(), keyframe3_z_channel(&world.rotation));
    }
    if !world.opacity.is_empty() {
        transform.insert("opacity".to_string(), keyframe1_channel(&world.opacity));
    }
    if !world.color.is_empty() {
        transform.insert("color".to_string(), keyframe4_channel(&world.color));
    }
    let value = json!({
        "root": {
            "name": world.name,
            "transform": Value::Object(transform),
        }
    });
    let mut wrapper = crate::helpers::parse_scene2d(&value)?.root;
    wrapper.children.push(Box::new(root));
    Ok(wrapper)
}

fn options2d(options: &BakeOptions) -> Scene2dOptions {
    Scene2dOptions {
        start_time: options.start_time.unwrap_or(0.0),
        end_time: options.end_time.unwrap_or(0.0),
        time_step: options.time_step.unwrap_or(16.0),
        tolerance_2d: options.tolerance_2d.unwrap_or(0.1),
        tolerance_1d: options.tolerance_1d.unwrap_or(0.001),
        decimals: options.decimals.unwrap_or(3),
        sampling: Default::default(),
    }
}

#[allow(clippy::too_many_arguments)]
pub(crate) fn bake_scene_input(
    scene: &Scene,
    options: &BakeOptions,
    space: &WorldSpace,
    explicit_space: bool,
    world: &World,
    camera2d: Option<&Camera2d>,
    camera3d: Option<&Camera3d>,
    storyboard: &mut RuntimeStoryboard,
) -> Result<(), String> {
    if let Some(scene2d) = &scene.scene2d {
        let value = serde_json::to_value(scene2d).map_err(|error| error.to_string())?;
        let mut runtime_scene = crate::helpers::parse_scene2d(&value)?;
        runtime_scene.root = wrap_world_root_2d(world, std::mem::take(&mut runtime_scene.root))?;
        let camera = match camera2d {
            Some(camera) => {
                let value = serde_json::to_value(camera).map_err(|error| error.to_string())?;
                crate::helpers::parse_camera2d(Some(&value))?
            }
            None => osb_runtime::storyboarding::Camera2d::identity(),
        };
        runtime_scene.bake_into_with_camera(storyboard, &camera, &options2d(options));
        return Ok(());
    }
    let Some(scene3d) = &scene.scene3d else {
        return Err("scene input needs scene2d or scene3d".to_string());
    };
    let selected_camera = camera3d.cloned().unwrap_or_else(fallback_camera3d);
    let camera = apply_space_to_camera(&selected_camera, space, explicit_space);
    let mut input_value = serde_json::to_value(scene3d).map_err(|error| error.to_string())?;
    if let Some(object) = input_value.as_object_mut() {
        object.insert(
            "camera".to_string(),
            serde_json::to_value(&camera).map_err(|error| error.to_string())?,
        );
    }
    let input: Bake3dInput = parse(&input_value)?;
    let (root, camera, bake_options) = build_scene_with_camera(&input);
    let root = wrap_world_root_3d(world, root)?;
    let world3d = World3d {
        root,
        camera,
        ..Default::default()
    };
    world3d.bake_into(storyboard, &bake_options, &options2d(options));
    Ok(())
}

pub fn world_generate(value: &Value) -> String {
    let request: WorldGenerateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let world = &request.world;
    let space = runtime_world_space_for_world(world);
    let explicit_space = world.space.is_some();
    let mut storyboard = RuntimeStoryboard::new();
    let time = request.options.start_time;
    let active_scene = active_world_scene(world, time);
    let mut scenes: Vec<Scene> = Vec::new();
    if active_scene.found {
        if let Some(scene) = active_scene
            .position
            .and_then(|position| world.scenes.get(position))
        {
            scenes.push(scene.clone());
        }
    } else {
        scenes.extend(world.scenes.iter().cloned());
    }
    let active_timeline = active_world_timeline(world, time);
    if let Some(position) = active_timeline.position {
        if let Some(timeline) = world.timelines.get(position) {
            scenes.extend(timeline.scenes.iter().cloned());
        }
    }
    let camera3d = active_world_camera_value(world, time, DimensionKind::ThreeD)
        .and_then(|camera| camera.camera3d.clone());
    let camera2d = active_world_camera_value(world, time, DimensionKind::TwoD)
        .and_then(|camera| camera.camera2d.clone());
    for scene in &scenes {
        if let Err(error) = bake_scene_input(
            scene,
            &request.options,
            &space,
            explicit_space,
            world,
            camera2d.as_ref(),
            camera3d.as_ref(),
            &mut storyboard,
        ) {
            return error_json(&error);
        }
    }
    if !world.children.is_empty() {
        let elements = Scene {
            scene2d: None,
            scene3d: Some(Scene3d {
                nodes: world.children.clone(),
                options: request.options,
                ..Default::default()
            }),
        };
        if let Err(error) = bake_scene_input(
            &elements,
            &request.options,
            &space,
            explicit_space,
            world,
            camera2d.as_ref(),
            camera3d.as_ref(),
            &mut storyboard,
        ) {
            return error_json(&error);
        }
    }
    to_json(&osb_api::storyboard::Storyboard::from(&storyboard))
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
    scene.reindex_nodes();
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
    scene.reindex_nodes();
    to_json(&scene)
}

pub fn timeline_create(value: &Value) -> String {
    let request: TimelineContextCreateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut timeline = TimelineContext {
        name: request.name,
        index: request.index,
        start_time: request.start_time,
        end_time: request.end_time,
        ..TimelineContext::default()
    };
    timeline.reindex_nodes();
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
    let mut scene = request.scene;
    scene.reindex_nodes();
    timeline.scenes.push(scene);
    timeline.reindex_nodes();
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

pub(crate) fn runtime_world_create(
    request: WorldCreateRequest,
    kind: Option<DimensionKind>,
) -> World {
    world_from_create(request, kind)
}

pub(crate) fn assign_mapset_value(timeline: &mut TimelineContext, mapset: Mapset, select: bool) {
    assign_mapset(timeline, mapset, select);
}

pub(crate) fn assign_difficulty_value(
    timeline: &mut TimelineContext,
    mapset: Option<String>,
    beatmap: ApiBeatmap,
    select: bool,
) {
    assign_difficulty(timeline, mapset, beatmap, select);
}

pub(crate) fn select_mapset_value(timeline: &mut TimelineContext, name: &str) -> bool {
    select_mapset(timeline, name)
}

pub(crate) fn select_difficulty_value(
    timeline: &mut TimelineContext,
    mapset: Option<&str>,
    difficulty: &str,
) -> bool {
    select_difficulty(timeline, mapset, difficulty)
}

pub(crate) fn timeline_commands_active_at(timeline: &TimelineContext, time: Option<f64>) -> bool {
    timeline_has_active_commands(timeline, time)
}

pub(crate) fn active_timeline_result(world: &World, time: Option<f64>) -> ActiveItemResult {
    active_world_timeline(world, time)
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
    to_json(&TimelineContext {
        name: request.name,
        index: request.index,
        ..TimelineContext::default()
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
    fn world_normalizes_hosted_node_and_camera_child_indexes() {
        let created: Value = serde_json::from_str(&world_create_with(
            &json!({
                "children": [
                    { "index": 9, "name": "a", "children": [{ "index": 9, "name": "nested" }] },
                    { "index": 4, "name": "b" }
                ]
            }),
            Some(DimensionKind::TwoD),
        ))
        .unwrap();
        assert_eq!(created["children"][0]["index"], 0);
        assert_eq!(created["children"][0]["children"][0]["index"], 0);
        assert_eq!(created["children"][1]["index"], 1);
        assert_eq!(created["scenes"][0]["scene2d"]["root"]["index"], 0);

        let with_camera = run(
            world_add_camera,
            json!({
                "world": created,
                "camera": {
                    "camera2d": {
                        "children": [{ "index": 5, "name": "cam-child" }]
                    }
                }
            }),
        );
        assert_eq!(
            with_camera["cameras"][0]["camera2d"]["children"][0]["index"],
            0
        );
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
        assert_eq!(active["dimension"], "2d");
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
    fn timeline_hosts_scenes_and_world_hosts_timelines() {
        let timeline = run(timeline_create, json!({ "name": "tl" }));
        let timeline = run(
            timeline_add_scene,
            json!({ "timeline": timeline, "scene": { "scene2d": { "name": "hosted" } } }),
        );
        assert_eq!(timeline["scenes"].as_array().unwrap().len(), 1);
        assert!(timeline.get("cameras").is_none());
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
                    "root": { "children": [{ "sprite": { "texturePath": "sb/dot.png", "origin": "Centre" } }] }
                }
            }],
            "cameras": [
                { "camera2d": { "name": "low", "index": 1, "position": { "keys": [{ "time": 0, "value": [0, 0] }, { "time": 100, "value": [0, 0] }] }, "zoom": { "keys": [{ "time": 0, "value": [1, 1] }, { "time": 100, "value": [1, 1] }] } } },
                { "camera2d": { "name": "high", "index": 5, "position": { "keys": [{ "time": 0, "value": [0, 0] }, { "time": 100, "value": [100, 0] }] }, "zoom": { "keys": [{ "time": 0, "value": [2, 2] }, { "time": 100, "value": [2, 2] }] } } }
            ],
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

    #[test]
    fn world_space_explicit_size_is_unbounded_and_scale_is_clamped() {
        let huge = run(
            world_create,
            json!({
                "space": { "size": { "x": 1_000_000.0, "y": 2_000_000.0, "z": 3_000_000.0 } }
            }),
        );
        let space = run(world_space, json!({ "world": huge }));
        assert_eq!(space["size"]["x"].as_f64(), Some(1_000_000.0));
        assert_eq!(space["size"]["y"].as_f64(), Some(2_000_000.0));
        assert_eq!(space["size"]["z"].as_f64(), Some(3_000_000.0));
        assert_eq!(space["scale"].as_f64(), Some(20.0));

        let clamped = run(world_create, json!({ "space": { "scale": 500.0 } }));
        let clamped_space = run(world_space, json!({ "world": clamped }));
        assert_eq!(clamped_space["scale"].as_f64(), Some(50.0));
    }

    #[test]
    fn world_space_clip_range_never_clips_inside_hosted_camera_clips() {
        let world = json!({
            "space": { "nearClip": 50.0, "farClip": 100.0 },
            "cameras": [{
                "camera3d": {
                    "position": [{ "time": 0, "value": [0, 0, 5] }],
                    "nearClip": [{ "time": 0, "value": 0.1 }],
                    "farClip": [{ "time": 0, "value": 1_000_000.0 }]
                }
            }]
        });
        let space = run(world_space, json!({ "world": world }));
        let near = space["nearClip"].as_f64().unwrap();
        let far = space["farClip"].as_f64().unwrap();
        assert!(near <= 0.1, "near = {near}");
        assert!(far >= 1_000_000.0, "far = {far}");
        assert!(far > near);
    }

    #[test]
    fn world_node_transform_transforms_elements_but_not_world_space() {
        let sprite_world = |x: f64| {
            json!({
                "position": [{ "time": 0.0, "value": [x, 0.0, 0.0] }],
                "scenes": [{
                    "scene2d": {
                        "root": { "children": [{ "sprite": { "texturePath": "sb/dot.png", "origin": "Centre" } }] }
                    }
                }],
                "options": { "startTime": 0, "endTime": 0 }
            })
        };
        let at_origin = run(
            world_generate,
            json!({ "world": sprite_world(0.0), "options": { "startTime": 0, "endTime": 0 } }),
        );
        let translated = run(
            world_generate,
            json!({ "world": sprite_world(100.0), "options": { "startTime": 0, "endTime": 0 } }),
        );
        let x = |baked: &Value| {
            baked["layers"][0]["sprites"][0]["commands"]
                .as_array()
                .unwrap()
                .iter()
                .find(|command| command["kind"] == "move")
                .unwrap()["start"]["value"]["x"]
                .as_f64()
                .unwrap()
        };
        assert!((x(&translated) - x(&at_origin) - 100.0).abs() < 1e-6);

        let world = sprite_world(100.0);
        let space = run(world_space, json!({ "world": world }));
        assert_eq!(space["size"]["x"].as_f64().unwrap(), 854.0 * 20.0);
        assert_eq!(space["scale"].as_f64().unwrap(), 20.0);

        // World children are elements in the world too and inherit the world
        // node transform; a hosted camera is supplied only by the world.
        let child_world = |x: f64| {
            json!({
                "position": [{ "time": 0.0, "value": [x, 0.0, 0.0] }],
                "cameras": [{
                    "camera3d": { "position": [{ "time": 0.0, "value": [0.0, 0.0, 5.0] }] }
                }],
                "children": [{ "sprite": "sb/3d.png", "origin": 4 }]
            })
        };
        let child_origin = run(
            world_generate,
            json!({ "world": child_world(0.0), "options": { "startTime": 0, "endTime": 0 } }),
        );
        let child_translated = run(
            world_generate,
            json!({ "world": child_world(100.0), "options": { "startTime": 0, "endTime": 0 } }),
        );
        assert_eq!(
            child_origin["layers"]
                .as_array()
                .unwrap()
                .iter()
                .map(|layer| layer["sprites"].as_array().unwrap().len())
                .sum::<usize>(),
            1
        );
        let move_x = |baked: &Value| {
            baked["layers"]
                .as_array()
                .unwrap()
                .iter()
                .flat_map(|layer| layer["sprites"].as_array().unwrap())
                .flat_map(|sprite| sprite["commands"].as_array().unwrap())
                .find(|command| command["kind"] == "move")
                .unwrap()["start"]["value"]["x"]
                .as_f64()
                .unwrap()
        };
        assert!((move_x(&child_translated) - move_x(&child_origin)).abs() > 1.0);
    }
}
