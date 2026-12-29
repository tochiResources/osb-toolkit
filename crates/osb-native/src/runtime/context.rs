#[allow(unused_imports)]
use super::*;

pub(super) fn generator_create_timeline(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorTimelineCreateRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let timeline = TimelineContext {
        name: request.name,
        index: request.index,
        ..TimelineContext::default()
    };
    let Some(world) = &mut runtime.world else {
        return error_response("create a world before creating timelines");
    };
    world.timelines.push(timeline.clone());
    let index = world.timelines.len() - 1;
    runtime.active_timeline = Some(index);
    runtime.sync_timeline_context();
    to_json(&timeline)
}

pub(super) fn generator_select_timeline(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorTimelineSelectRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let Some(world) = &runtime.world else {
        return to_json(&BoolResult { value: false });
    };
    let index = if let Some(name) = request.name.as_deref() {
        world
            .timelines
            .iter()
            .position(|timeline| timeline.name.as_deref() == Some(name))
    } else if let Some(index) = request.index {
        (index < world.timelines.len()).then_some(index)
    } else {
        None
    };
    let Some(index) = index else {
        return to_json(&BoolResult { value: false });
    };
    runtime.active_timeline = Some(index);
    runtime.sync_timeline_context();
    to_json(&BoolResult { value: true })
}

pub(super) fn generator_active_timeline(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorTimelineInfoRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let Some(world) = &runtime.world else {
        return to_json(&ActiveItemResult {
            kind: "timeline".to_string(),
            ..ActiveItemResult::default()
        });
    };
    // Selection may be limited to a specific timeline index when supplied.
    if let Some(target) = request.timeline {
        let Some(timeline) = world.timelines.get(target) else {
            return to_json(&ActiveItemResult {
                kind: "timeline".to_string(),
                time: request.time,
                ..ActiveItemResult::default()
            });
        };
        let active = crate::world_ops::timeline_commands_active_at(timeline, request.time);
        return to_json(&ActiveItemResult {
            found: active,
            kind: "timeline".to_string(),
            index: timeline.index.or(Some(target as i64)),
            position: Some(target),
            name: timeline.name.clone(),
            dimension: None,
            active_commands: active,
            time: request.time,
        });
    }
    to_json(&crate::world_ops::active_timeline_result(
        world,
        request.time,
    ))
}

pub(super) fn generator_assign_mapset(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorAssignMapsetRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let Some(index) = runtime.resolve_timeline_index(request.timeline) else {
        return error_response("create a timeline before assigning a mapset");
    };
    let world = runtime.world.as_mut().expect("resolved timeline");
    crate::world_ops::assign_mapset_value(
        &mut world.timelines[index],
        request.mapset,
        request.select.unwrap_or(true),
    );
    if request.select.unwrap_or(true) {
        runtime.active_timeline = Some(index);
    }
    runtime.sync_context_beatmaps_from_timeline();
    to_json(&runtime.timeline_info(index, None))
}

pub(super) fn generator_assign_difficulty(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorAssignDifficultyRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let Some(index) = runtime.resolve_timeline_index(request.timeline) else {
        return error_response("create a timeline before assigning a difficulty");
    };
    let world = runtime.world.as_mut().expect("resolved timeline");
    crate::world_ops::assign_difficulty_value(
        &mut world.timelines[index],
        request.mapset,
        request.beatmap,
        request.select.unwrap_or(true),
    );
    if request.select.unwrap_or(true) {
        runtime.active_timeline = Some(index);
    }
    runtime.sync_context_beatmaps_from_timeline();
    to_json(&runtime.timeline_info(index, None))
}

pub(super) fn generator_select_mapset(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorSelectMapsetRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let Some(index) = runtime.resolve_timeline_index(request.timeline) else {
        return to_json(&BoolResult { value: false });
    };
    let world = runtime.world.as_mut().expect("resolved timeline");
    let selected =
        crate::world_ops::select_mapset_value(&mut world.timelines[index], &request.name);
    if selected {
        runtime.active_timeline = Some(index);
        runtime.sync_context_beatmaps_from_timeline();
    }
    to_json(&BoolResult { value: selected })
}

pub(super) fn generator_select_difficulty(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorSelectDifficultyRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let Some(index) = runtime.resolve_timeline_index(request.timeline) else {
        return to_json(&BoolResult { value: false });
    };
    let world = runtime.world.as_mut().expect("resolved timeline");
    let selected = crate::world_ops::select_difficulty_value(
        &mut world.timelines[index],
        request.mapset.as_deref(),
        &request.difficulty,
    );
    if selected {
        runtime.active_timeline = Some(index);
        runtime.sync_context_beatmaps_from_timeline();
    }
    to_json(&BoolResult { value: selected })
}

pub(super) fn generator_active_context(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: GeneratorTimelineInfoRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    match runtime.resolve_timeline_index(request.timeline) {
        Some(index) => to_json(&runtime.timeline_info(index, request.time)),
        None => to_json(&TimelineContextInfo::default()),
    }
}

pub(super) fn generator_bpm_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::TimeRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    to_json(&ScalarResult {
        value: runtime
            .context
            .beatmap()
            .map(|beatmap| beatmap.bpm_at(request.time))
            .unwrap_or(0.0),
    })
}

pub(super) fn generator_beat_duration_at(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::TimeRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    to_json(&ScalarResult {
        value: runtime
            .context
            .beatmap()
            .map(|beatmap| beatmap.beat_duration_at(request.time))
            .unwrap_or(0.0),
    })
}
