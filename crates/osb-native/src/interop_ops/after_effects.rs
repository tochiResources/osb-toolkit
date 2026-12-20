//! `AfterEffects` operations: static `.aep`/`.aepx` parsing and live extraction rows.

use serde_json::Value;

use super::parse_request;
use crate::{error_json, to_json};

pub(super) fn ae_project_json(
    result: Result<osb_ae::Project, osb_ae::AeError>,
    options: &osb_api::after_effects::AeParseOptions,
) -> String {
    match result {
        Ok(project) => to_json(&osb_api::after_effects::AeProject::from_parsed(
            &project, options,
        )),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn parse_aep(value: &Value) -> String {
    let request: osb_api::after_effects::AeParseAepRequest = request!(value);
    let options = request.options.unwrap_or_default();
    if !request.bytes.is_empty() {
        return ae_project_json(osb_ae::from_bytes(&request.bytes), &options);
    }
    match request.path {
        Some(path) => {
            let mut options = options;
            if options.project_root.is_none() {
                options.project_root = std::path::Path::new(&path)
                    .parent()
                    .map(|parent| parent.to_string_lossy().into_owned());
            }
            ae_project_json(osb_ae::open(&path), &options)
        }
        None => error_json("AfterEffects.parseAep requires `path` or `bytes`"),
    }
}

pub(super) fn parse_aepx(value: &Value) -> String {
    let request: osb_api::after_effects::AeParseAepxRequest = request!(value);
    let options = request.options.unwrap_or_default();
    if let Some(text) = request.text {
        return ae_project_json(osb_ae::from_aepx(&text), &options);
    }
    match request.path {
        Some(path) => {
            let mut options = options;
            if options.project_root.is_none() {
                options.project_root = std::path::Path::new(&path)
                    .parent()
                    .map(|parent| parent.to_string_lossy().into_owned());
            }
            ae_project_json(osb_ae::open_aepx(&path), &options)
        }
        None => error_json("AfterEffects.parseAepx requires `path` or `text`"),
    }
}

pub(super) fn parse_live(value: &Value) -> String {
    let request: osb_api::after_effects::AeParseLiveRequest = request!(value);
    to_json(&osb_api::after_effects::AeProject::from_live(
        &request.snapshot,
        &request.options.unwrap_or_default(),
    ))
}

pub(super) fn bake_ae(
    project: osb_api::after_effects::AeProject,
    options: Option<osb_api::import_plan::AeStoryboardOptions>,
    generate: Option<&osb_api::GenerateOptions>,
) -> (
    osb_runtime::after_effects::AeProject,
    osb_api::import_plan::AeStoryboardOptions,
) {
    let options = options.unwrap_or_default();
    let mut project = project;
    if let Some(generate) = generate {
        let context =
            crate::apply::ApplyContext::new(&osb_api::CommandSampling::default(), generate);
        crate::apply::apply_ae_project(&mut project, &context, options.clip_to_layer);
    }
    (project, options)
}
