#[allow(unused_imports)]
use super::*;

// Stateless generator ops kept in the bridge for compatibility with value
// factories; runtime uniqueness is enforced in runtime.rs.
pub fn generator_world_stateless_op() -> String {
    to_json(&OptionalWorldResult { world: None })
}

pub fn generator_world_stateless(_value: &Value) -> String {
    generator_world_stateless_op()
}

pub fn generator_scenes_stateless_op() -> String {
    to_json(&SceneListResult {
        scenes: Vec::new(),
        count: 0,
    })
}

pub fn generator_scenes_stateless(_value: &Value) -> String {
    generator_scenes_stateless_op()
}

pub fn generator_create_timeline_typed(request: GeneratorTimelineCreateRequest) -> String {
    to_json(&TimelineContext {
        name: request.name,
        index: request.index,
        ..TimelineContext::default()
    })
}

pub fn generator_create_timeline(value: &Value) -> String {
    match parse::<GeneratorTimelineCreateRequest>(value) {
        Ok(request) => generator_create_timeline_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn generator_select_timeline_op() -> String {
    to_json(&osb_api::BoolResult { value: false })
}

pub fn generator_select_timeline(value: &Value) -> String {
    let _ = value;
    generator_select_timeline_op()
}

pub fn generator_active_timeline_op() -> String {
    to_json(&ActiveItemResult {
        found: false,
        kind: "timeline".to_string(),
        ..ActiveItemResult::default()
    })
}

pub fn generator_active_timeline(value: &Value) -> String {
    let _ = value;
    generator_active_timeline_op()
}

pub fn generator_assign_mapset_typed(_request: GeneratorAssignMapsetRequest) -> String {
    to_json(&TimelineContextInfo::default())
}

pub fn generator_assign_mapset(value: &Value) -> String {
    match parse::<GeneratorAssignMapsetRequest>(value) {
        Ok(request) => generator_assign_mapset_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn generator_assign_difficulty_typed(_request: GeneratorAssignDifficultyRequest) -> String {
    to_json(&TimelineContextInfo::default())
}

pub fn generator_assign_difficulty(value: &Value) -> String {
    match parse::<GeneratorAssignDifficultyRequest>(value) {
        Ok(request) => generator_assign_difficulty_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn generator_select_mapset_typed(_request: GeneratorSelectMapsetRequest) -> String {
    to_json(&osb_api::BoolResult { value: false })
}

pub fn generator_select_mapset(value: &Value) -> String {
    match parse::<GeneratorSelectMapsetRequest>(value) {
        Ok(request) => generator_select_mapset_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn generator_select_difficulty_typed(_request: GeneratorSelectDifficultyRequest) -> String {
    to_json(&osb_api::BoolResult { value: false })
}

pub fn generator_select_difficulty(value: &Value) -> String {
    match parse::<GeneratorSelectDifficultyRequest>(value) {
        Ok(request) => generator_select_difficulty_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn generator_active_context_typed(_request: GeneratorTimelineInfoRequest) -> String {
    to_json(&TimelineContextInfo::default())
}

pub fn generator_active_context(value: &Value) -> String {
    match parse::<GeneratorTimelineInfoRequest>(value) {
        Ok(request) => generator_active_context_typed(request),
        Err(error) => error_json(&error),
    }
}
