#[allow(unused_imports)]
use super::*;

pub(super) fn beatmap_timing_point_at_typed(request: BeatmapTimeRequest) -> String {
    let beatmap = request.beatmap.to_runtime();
    match beatmap.timing_point_at(request.time) {
        Some(point) => to_json(&ControlPoint::from(point)),
        None => error_json("no active timing point"),
    }
}

pub(super) fn beatmap_timing_point_at(value: &Value) -> String {
    match parse_request::<BeatmapTimeRequest>(value) {
        Ok(request) => beatmap_timing_point_at_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn beatmap_control_point_at_typed(request: BeatmapTimeRequest) -> String {
    let beatmap = request.beatmap.to_runtime();
    to_json(&OptionalControlPointResult {
        control_point: beatmap
            .control_point_at(request.time)
            .map(ControlPoint::from),
    })
}

pub(super) fn beatmap_control_point_at(value: &Value) -> String {
    match parse_request::<BeatmapTimeRequest>(value) {
        Ok(request) => beatmap_control_point_at_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn beatmap_bpm_at_typed(request: BeatmapTimeRequest) -> String {
    to_json(&ScalarResult {
        value: request.beatmap.to_runtime().bpm_at(request.time),
    })
}

pub(super) fn beatmap_bpm_at(value: &Value) -> String {
    match parse_request::<BeatmapTimeRequest>(value) {
        Ok(request) => beatmap_bpm_at_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn beatmap_beat_duration_at_typed(request: BeatmapTimeRequest) -> String {
    to_json(&ScalarResult {
        value: request.beatmap.to_runtime().beat_duration_at(request.time),
    })
}

pub(super) fn beatmap_beat_duration_at(value: &Value) -> String {
    match parse_request::<BeatmapTimeRequest>(value) {
        Ok(request) => beatmap_beat_duration_at_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn beatmap_hit_object_count_typed(
    request: osb_api::runtime_classes::BeatmapValueRequest,
) -> String {
    to_json(&ScalarResult {
        value: request.beatmap.to_runtime().hit_objects.len() as f64,
    })
}

pub(super) fn beatmap_hit_object_count(value: &Value) -> String {
    match parse_request::<osb_api::runtime_classes::BeatmapValueRequest>(value) {
        Ok(request) => beatmap_hit_object_count_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn beatmap_info_typed(request: osb_api::BeatmapValueRequest) -> String {
    to_json(&request.beatmap)
}

pub(super) fn beatmap_info(value: &Value) -> String {
    match parse_request::<osb_api::BeatmapValueRequest>(value) {
        Ok(request) => beatmap_info_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn beatmap_difficulty_range_typed(request: DifficultyRangeRequest) -> String {
    to_json(&ScalarResult {
        value: osb_runtime::mapset::Beatmap::difficulty_range(
            request.difficulty,
            request.min,
            request.mid,
            request.max,
        ),
    })
}

pub(super) fn beatmap_difficulty_range(value: &Value) -> String {
    match parse_request::<DifficultyRangeRequest>(value) {
        Ok(request) => beatmap_difficulty_range_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn beatmap_hit_objects_typed(request: osb_api::BeatmapValueRequest) -> String {
    to_json(&HitObjectsResult {
        hit_objects: request.beatmap.hit_objects,
    })
}

pub(super) fn beatmap_hit_objects(value: &Value) -> String {
    match parse_request::<osb_api::BeatmapValueRequest>(value) {
        Ok(request) => beatmap_hit_objects_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn beatmap_control_points_typed(request: osb_api::BeatmapValueRequest) -> String {
    to_json(&ControlPointsResult {
        control_points: request.beatmap.timing_points,
    })
}

pub(super) fn beatmap_control_points(value: &Value) -> String {
    match parse_request::<osb_api::BeatmapValueRequest>(value) {
        Ok(request) => beatmap_control_points_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn beatmap_timing_points_typed(request: osb_api::BeatmapValueRequest) -> String {
    to_json(&TimingPointsResult {
        timing_points: request
            .beatmap
            .timing_points
            .into_iter()
            .filter(|point| point.timing_change)
            .collect(),
    })
}

pub(super) fn beatmap_timing_points(value: &Value) -> String {
    match parse_request::<osb_api::BeatmapValueRequest>(value) {
        Ok(request) => beatmap_timing_points_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn beatmap_timing_ticks_typed(request: TimingTickRequest) -> String {
    let beatmap = request.beatmap.to_runtime();
    let ticks: Vec<TimingTick> = beatmap
        .timing_ticks(request.start_time, request.end_time, request.snap_divisor)
        .iter()
        .map(TimingTick::from)
        .collect();
    to_json(&TimingTicksResult { ticks })
}

pub(super) fn beatmap_timing_ticks(value: &Value) -> String {
    match parse_request::<TimingTickRequest>(value) {
        Ok(request) => beatmap_timing_ticks_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn control_point_bpm_typed(request: ControlPointValueRequest) -> String {
    to_json(&ScalarResult {
        value: request.control_point.bpm,
    })
}

pub(super) fn control_point_bpm(value: &Value) -> String {
    match parse_request::<ControlPointValueRequest>(value) {
        Ok(request) => control_point_bpm_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn beatmap_hit_object_position_at_typed(
    request: osb_api::HitObjectPositionRequest,
) -> String {
    let Some(hit_object) = request.beatmap.hit_objects.get(request.index) else {
        return error_json("Beatmap.hitObjectPositionAt index is out of range");
    };
    to_json(&hit_object.position_at_time(request.time))
}

pub(super) fn beatmap_hit_object_position_at(value: &Value) -> String {
    match parse_request::<osb_api::HitObjectPositionRequest>(value) {
        Ok(request) => beatmap_hit_object_position_at_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn control_point_is_inherited_typed(request: ControlPointValueRequest) -> String {
    to_json(&BoolResult {
        value: !request.control_point.timing_change,
    })
}

pub(super) fn control_point_is_inherited(value: &Value) -> String {
    match parse_request::<ControlPointValueRequest>(value) {
        Ok(request) => control_point_is_inherited_typed(request),
        Err(error) => error_json(&error),
    }
}
