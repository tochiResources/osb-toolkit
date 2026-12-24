#[allow(unused_imports)]
use super::*;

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

pub(super) fn assign_mapset(timeline: &mut TimelineContext, mapset: Mapset, select: bool) {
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

pub(super) fn assign_difficulty(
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

pub(super) fn select_mapset(timeline: &mut TimelineContext, name: &str) -> bool {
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

pub(super) fn select_difficulty(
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

pub fn scene2d_add_timeline_typed(request: Scene2dAddTimelineRequest) -> String {
    if let Err(error) = validate_timeline(&request.timeline) {
        return error_json(&error);
    }
    let mut scene = request.scene;
    scene.timelines.push(request.timeline);
    scene.reindex_nodes();
    to_json(&scene)
}

pub fn scene2d_add_timeline(value: &Value) -> String {
    match parse::<Scene2dAddTimelineRequest>(value) {
        Ok(request) => scene2d_add_timeline_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn scene3d_add_timeline_typed(request: Scene3dAddTimelineRequest) -> String {
    if let Err(error) = validate_timeline(&request.timeline) {
        return error_json(&error);
    }
    let mut scene = request.scene;
    scene.timelines.push(request.timeline);
    scene.reindex_nodes();
    to_json(&scene)
}

pub fn scene3d_add_timeline(value: &Value) -> String {
    match parse::<Scene3dAddTimelineRequest>(value) {
        Ok(request) => scene3d_add_timeline_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn timeline_create_typed(request: TimelineContextCreateRequest) -> String {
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

pub fn timeline_create(value: &Value) -> String {
    match parse::<TimelineContextCreateRequest>(value) {
        Ok(request) => timeline_create_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn timeline_add_scene_typed(request: TimelineContextAddSceneRequest) -> String {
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

pub fn timeline_add_scene(value: &Value) -> String {
    match parse::<TimelineContextAddSceneRequest>(value) {
        Ok(request) => timeline_add_scene_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn timeline_assign_mapset_typed(request: TimelineContextAssignMapsetRequest) -> String {
    let mut timeline = request.timeline;
    assign_mapset(
        &mut timeline,
        request.mapset,
        request.select.unwrap_or(true),
    );
    to_json(&timeline)
}

pub fn timeline_assign_mapset(value: &Value) -> String {
    match parse::<TimelineContextAssignMapsetRequest>(value) {
        Ok(request) => timeline_assign_mapset_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn timeline_assign_difficulty_typed(
    request: TimelineContextAssignDifficultyRequest,
) -> String {
    let mut timeline = request.timeline;
    assign_difficulty(
        &mut timeline,
        request.mapset,
        request.beatmap,
        request.select.unwrap_or(true),
    );
    to_json(&timeline)
}

pub fn timeline_assign_difficulty(value: &Value) -> String {
    match parse::<TimelineContextAssignDifficultyRequest>(value) {
        Ok(request) => timeline_assign_difficulty_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn timeline_select_mapset_typed(request: TimelineContextSelectMapsetRequest) -> String {
    let mut timeline = request.timeline;
    select_mapset(&mut timeline, &request.name);
    to_json(&timeline)
}

pub fn timeline_select_mapset(value: &Value) -> String {
    match parse::<TimelineContextSelectMapsetRequest>(value) {
        Ok(request) => timeline_select_mapset_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn timeline_select_difficulty_typed(
    request: TimelineContextSelectDifficultyRequest,
) -> String {
    let mut timeline = request.timeline;
    select_difficulty(
        &mut timeline,
        request.mapset.as_deref(),
        &request.difficulty,
    );
    to_json(&timeline)
}

pub fn timeline_select_difficulty(value: &Value) -> String {
    match parse::<TimelineContextSelectDifficultyRequest>(value) {
        Ok(request) => timeline_select_difficulty_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn timeline_active_beatmap_typed(request: TimelineContextRequest) -> String {
    to_json(&OptionalBeatmapResult {
        beatmap: timeline_active_beatmap(&request.timeline),
    })
}

pub fn timeline_active_beatmap_op(value: &Value) -> String {
    match parse::<TimelineContextRequest>(value) {
        Ok(request) => timeline_active_beatmap_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn timeline_context_info_typed(request: TimelineContextTimeRequest) -> String {
    to_json(&timeline_context_info_at(&request.timeline, request.time))
}

pub fn timeline_context_info_op(value: &Value) -> String {
    match parse::<TimelineContextTimeRequest>(value) {
        Ok(request) => timeline_context_info_typed(request),
        Err(error) => error_json(&error),
    }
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
