#[allow(unused_imports)]
use super::*;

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
