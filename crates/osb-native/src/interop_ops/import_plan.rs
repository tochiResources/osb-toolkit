//! `ImportPlan` operations: storyboard -> composition plans and After Effects project baking.

use serde_json::Value;

use super::ae_raster::ImageGenRaster;
use super::after_effects::bake_ae;
use super::parse_request;
use crate::{error_json, to_json};

pub(super) fn import_plan_create(value: &Value) -> String {
    let request: osb_api::import_plan::ImportPlanCreateRequest = request!(value);
    let storyboard = request.storyboard.to_runtime();
    let options = request.options.unwrap_or_default();
    let plan = osb_runtime::import::plan(&storyboard, &options);
    to_json(&osb_api::import_plan::ImportPlan::from(&plan))
}

pub(super) fn import_plan_estimate(value: &Value) -> String {
    use osb_runtime::import::{count_commands, estimate, EstimateLayer};
    let request: osb_api::import_plan::ImportPlanEstimateRequest = request!(value);
    let sprites: Vec<Option<osb_runtime::storyboarding::OsbSprite>> = request
        .plan
        .layers
        .iter()
        .map(|layer| layer.sprite.as_ref().map(|sprite| sprite.to_runtime()))
        .collect();
    let layers: Vec<EstimateLayer<'_>> = request
        .plan
        .layers
        .iter()
        .zip(&sprites)
        .map(|(layer, sprite)| EstimateLayer {
            kind: layer.kind,
            osb_layer: layer.osb_layer,
            path: layer
                .sprite
                .as_ref()
                .map(|sprite| sprite.texture_path.as_str())
                .or(layer.sample.as_ref().map(|sample| sample.path.as_str()))
                .unwrap_or(""),
            commands: sprite.as_ref().map_or(0, count_commands),
        })
        .collect();
    to_json(&estimate(
        &request.plan.composition,
        &layers,
        request.max_layers_per_comp.unwrap_or(0),
    ))
}

pub(super) fn import_plan_base_name(value: &Value) -> String {
    let request: osb_api::import_plan::ImportPlanBaseNameRequest = request!(value);
    to_json(&osb_api::StringResult {
        value: osb_runtime::import::base_name(
            &request.mapset,
            request.artist.as_deref(),
            request.title.as_deref(),
        ),
    })
}

pub(super) fn import_plan_from_ae_project(value: &Value) -> String {
    let request: osb_api::import_plan::ImportPlanFromAeProjectRequest = request!(value);
    let (project, options) = bake_ae(request.project, request.options, request.generate.as_ref());
    let mut rasterizer = ImageGenRaster;
    match osb_runtime::import::from_ae_project_with(&project, &options, Some(&mut rasterizer)) {
        Ok((storyboard, _report)) => to_json(&osb_api::Storyboard::from(&storyboard)),
        Err(error) => error_json(&error),
    }
}

pub(super) fn import_plan_bake_ae_project(value: &Value) -> String {
    let request: osb_api::import_plan::ImportPlanFromAeProjectRequest = request!(value);
    let (project, options) = bake_ae(request.project, request.options, request.generate.as_ref());
    let mut rasterizer = ImageGenRaster;
    match osb_runtime::import::from_ae_project_with(&project, &options, Some(&mut rasterizer)) {
        Ok((storyboard, report)) => to_json(&osb_api::import_plan::AeBakeResult {
            storyboard: osb_api::Storyboard::from(&storyboard),
            report,
        }),
        Err(error) => error_json(&error),
    }
}
