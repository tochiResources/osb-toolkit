//! Operations ported from AeToOsb: `AfterEffects`, `ImportPlan`, `Assets`,
//! `Project`, `Scriptgen`, `Mask`, `Render` and `Adapter`.

use serde_json::Value;

use crate::{error_json, to_json};

fn parse_request<T: serde::de::DeserializeOwned>(value: &Value) -> Result<T, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

macro_rules! request {
    ($value:expr) => {
        match parse_request($value) {
            Ok(request) => request,
            Err(error) => return error_json(&error),
        }
    };
}

/// Dispatch a ported operation, or `None` when `op` is not one.
pub(crate) fn dispatch(op: &str, value: &Value) -> Option<String> {
    Some(match op {
        "AfterEffects.parseAep" => parse_aep(value),
        "AfterEffects.parseAepx" => parse_aepx(value),
        "AfterEffects.parseLive" => parse_live(value),
        _ => return None,
    })
}

fn project_json(result: Result<osb_parser_ae::Project, osb_parser_ae::AeError>) -> String {
    match result {
        Ok(project) => to_json(&osb_api::after_effects::AeProject::from_parsed(&project)),
        Err(error) => error_json(&error.to_string()),
    }
}

fn parse_aep(value: &Value) -> String {
    let request: osb_api::after_effects::AeParseAepRequest = request!(value);
    if !request.bytes.is_empty() {
        return project_json(osb_parser_ae::from_bytes(&request.bytes));
    }
    match request.path {
        Some(path) => project_json(osb_parser_ae::open(path)),
        None => error_json("AfterEffects.parseAep requires `path` or `bytes`"),
    }
}

fn parse_aepx(value: &Value) -> String {
    let request: osb_api::after_effects::AeParseAepxRequest = request!(value);
    if let Some(text) = request.text {
        return project_json(osb_parser_ae::from_aepx(&text));
    }
    match request.path {
        Some(path) => project_json(osb_parser_ae::open_aepx(path)),
        None => error_json("AfterEffects.parseAepx requires `path` or `text`"),
    }
}

fn parse_live(value: &Value) -> String {
    let snapshot: osb_api::after_effects::AeLiveSnapshot = request!(value);
    to_json(&osb_api::after_effects::AeProject::from_live(&snapshot))
}
