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
        "ImportPlan.create" => import_plan_create(value),
        "ImportPlan.estimate" => import_plan_estimate(value),
        "ImportPlan.baseName" => import_plan_base_name(value),
        "ImportPlan.fromAeProject" => import_plan_from_ae_project(value),
        "Assets.manifest" => assets_manifest(value),
        "Assets.copyPlan" => assets_copy_plan(value),
        "Assets.copy" => assets_copy(value),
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

fn import_plan_create(value: &Value) -> String {
    let request: osb_api::import_plan::ImportPlanCreateRequest = request!(value);
    let storyboard = request.storyboard.to_runtime();
    let options = request.options.unwrap_or_default();
    let plan = osb_runtime::import::plan(&storyboard, &options);
    to_json(&osb_api::import_plan::ImportPlan::from(&plan))
}

fn import_plan_estimate(value: &Value) -> String {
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

fn import_plan_base_name(value: &Value) -> String {
    let request: osb_api::import_plan::ImportPlanBaseNameRequest = request!(value);
    to_json(&osb_api::StringResult {
        value: osb_runtime::import::base_name(
            &request.mapset,
            request.artist.as_deref(),
            request.title.as_deref(),
        ),
    })
}

fn import_plan_from_ae_project(value: &Value) -> String {
    let request: osb_api::import_plan::ImportPlanFromAeProjectRequest = request!(value);
    let options = request.options.unwrap_or_default();
    let mut project = request.project;
    if let Some(generate) = &request.generate {
        let context =
            crate::apply::ApplyContext::new(&osb_api::CommandSampling::default(), generate);
        crate::apply::apply_ae_project(&mut project, &context, options.clip_to_layer);
    }
    let storyboard = osb_runtime::import::from_ae_project(&project, &options);
    to_json(&osb_api::Storyboard::from(&storyboard))
}

fn assets_manifest(value: &Value) -> String {
    let request: osb_api::assets::AssetManifestRequest = request!(value);
    to_json(&osb_api::assets::AssetManifest {
        entries: osb_runtime::assets::manifest::manifest(
            &request.assets,
            request.sb_prefix.as_deref(),
        ),
    })
}

fn assets_copy_plan(value: &Value) -> String {
    let request: osb_api::assets::AssetCopyPlanRequest = request!(value);
    to_json(&osb_api::assets::AssetCopyPlan {
        entries: osb_runtime::assets::manifest::copy_plan(
            &request.entries,
            &request.project_root,
            &request.mapset_root,
        ),
    })
}

fn assets_copy(value: &Value) -> String {
    let request: osb_api::assets::AssetCopyPlan = request!(value);
    match osb_runtime::assets::manifest::copy(&request.entries) {
        Ok(copied) => to_json(&osb_api::IntResult {
            value: copied as i64,
        }),
        Err(error) => error_json(&error.to_string()),
    }
}
