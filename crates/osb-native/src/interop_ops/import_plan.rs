//! `ImportPlan` operations: storyboard -> composition plans and After Effects project baking.

use serde_json::Value;

use super::ae_raster::ImageGenRaster;
use super::after_effects::bake_ae;
use super::parse_request;
use crate::{error_json, to_json};

pub(crate) fn import_plan_create_typed(
    mut request: osb_api::import_plan::ImportPlanCreateRequest,
) -> String {
    let storyboard = request.storyboard.to_runtime();
    let options = request.options.take().unwrap_or_default();
    // Drop the API model before planning so large storyboards only hold one
    // full copy in WASM memory; `plan_owned` moves sprites into the plan.
    drop(request);
    let plan = osb_runtime::import::plan_owned(storyboard, &options);
    to_json(&osb_api::import_plan::ImportPlan::from(&plan))
}

pub(super) fn import_plan_create(value: &Value) -> String {
    let request: osb_api::import_plan::ImportPlanCreateRequest = request!(value);
    import_plan_create_typed(request)
}

/// Parses the large storyboard request directly from JSON, avoiding a generic
/// `serde_json::Value` copy before planning.
pub(crate) fn import_plan_create_request(request: &str) -> String {
    let request: osb_api::import_plan::ImportPlanCreateRequest = match serde_json::from_str(request)
    {
        Ok(request) => request,
        Err(error) => return error_json(&error.to_string()),
    };
    import_plan_create_typed(request)
}

fn import_plan_layer_message(layer: &osb_api::import_plan::ImportPlanLayer) -> String {
    let kind = match layer.kind {
        osb_api::import_plan::ImportLayerKind::Sprite => "sprite",
        osb_api::import_plan::ImportLayerKind::Animation => "animation",
        osb_api::import_plan::ImportLayerKind::Sample => "sample",
    };
    let path = layer
        .sprite
        .as_ref()
        .map(|sprite| sprite.texture_path.as_str())
        .or(layer.sample.as_ref().map(|sample| sample.path.as_str()))
        .unwrap_or("");
    if path.is_empty() {
        format!(
            "layer {} · {} · {}",
            layer.osb_layer.name(),
            kind,
            layer.name
        )
    } else {
        format!(
            "layer {} · {} \"{}\" · {}",
            layer.osb_layer.name(),
            kind,
            path,
            layer.name
        )
    }
}

pub(super) fn import_plan_estimate(value: &Value) -> String {
    let request: osb_api::import_plan::ImportPlanEstimateRequest = request!(value);
    import_plan_estimate_typed(request)
}

pub(crate) fn import_plan_estimate_typed(
    request: osb_api::import_plan::ImportPlanEstimateRequest,
) -> String {
    use osb_runtime::import::{count_commands, estimate, EstimateLayer};
    let tracking = osb_core::progress::active();
    let total_layers = request.plan.layers.len();
    if tracking {
        osb_core::progress::report("estimate", 0.0, Some(total_layers as f64));
        for (index, layer) in request.plan.layers.iter().enumerate() {
            osb_core::progress::report_with_message(
                "estimate",
                (index + 1) as f64,
                Some(total_layers as f64),
                Some(import_plan_layer_message(layer)),
            );
        }
    }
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
    let result = estimate(
        &request.plan.composition,
        &layers,
        request.max_layers_per_comp.unwrap_or(0),
    );
    if tracking {
        let total = (result.per_composition.len() + 1) as f64;
        osb_core::progress::report("compositions", 0.0, Some(total));
        for (index, composition) in result.per_composition.iter().enumerate() {
            osb_core::progress::report_with_message(
                "compositions",
                (index + 1) as f64,
                Some(total),
                Some(format!(
                    "composition {} · {} layers",
                    composition.name, composition.layers
                )),
            );
        }
        osb_core::progress::report_with_message(
            "compositions",
            total,
            Some(total),
            Some(format!(
                "composition {} · main · {} compositions",
                request.plan.structure.main, result.compositions
            )),
        );
    }
    to_json(&result)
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
