//! `Scriptgen` operations: storybrew/AeBrew scripts and typed SDK accessors.

use serde_json::Value;

use super::ae_raster::ImageGenRaster;
use super::after_effects::bake_ae;
use super::parse_request;
use crate::{error_json, to_json};

/// The objects a script mirrors: the storyboard's, or the baked project's.
pub(super) fn script_objects(
    storyboard: Option<&osb_api::Storyboard>,
    project: Option<osb_api::after_effects::AeProject>,
    bake: Option<osb_api::import_plan::AeStoryboardOptions>,
    generate: Option<&osb_api::GenerateOptions>,
) -> Result<Vec<osb_runtime::import::BakedLayer>, String> {
    if let Some(storyboard) = storyboard {
        return Ok(osb_scriptgen::objects_from_storyboard(
            &storyboard.to_runtime(),
        ));
    }
    let project = project.ok_or("pass a `storyboard` or a `project`")?;
    let (project, options) = bake_ae(project, bake, generate);
    let mut rasterizer = ImageGenRaster;
    osb_runtime::import::bake_ae_layers_with(&project, &options, Some(&mut rasterizer))
        .map(|(layers, _report)| layers)
}

pub(super) fn scriptgen_storybrew(value: &Value) -> String {
    let request: osb_api::scriptgen::ScriptgenStorybrewRequest = request!(value);
    match script_objects(
        request.storyboard.as_ref(),
        request.project,
        request.bake,
        request.generate.as_ref(),
    ) {
        Ok(objects) => to_json(&osb_api::scriptgen::GeneratedFiles {
            files: osb_scriptgen::storybrew(&objects, &request.options.unwrap_or_default()),
        }),
        Err(error) => error_json(&error),
    }
}

pub(super) fn scriptgen_aebrew(value: &Value) -> String {
    let request: osb_api::scriptgen::ScriptgenAeBrewRequest = request!(value);
    match script_objects(
        request.storyboard.as_ref(),
        request.project,
        request.bake,
        request.generate.as_ref(),
    ) {
        Ok(objects) => to_json(&osb_api::scriptgen::GeneratedFiles {
            files: osb_scriptgen::aebrew(&objects, &request.options.unwrap_or_default()),
        }),
        Err(error) => error_json(&error),
    }
}

pub(super) fn scriptgen_sdk(value: &Value) -> String {
    let request: osb_api::scriptgen::ScriptgenSdkRequest = request!(value);
    to_json(&osb_scriptgen::sdk_accessors(
        &request.project,
        request.language,
        request.module.as_deref(),
    ))
}
