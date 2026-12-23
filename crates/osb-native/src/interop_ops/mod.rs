//! Interop and project operations: `AfterEffects`, `ImportPlan`, `Assets`,
//! `Project`, `Scriptgen`, `Mask`, `Render` and `Adapter`.

use serde_json::Value;

use crate::to_json;

pub(super) fn parse_request<T: serde::de::DeserializeOwned>(value: &Value) -> Result<T, String> {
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

mod ae_raster;
mod aep_build;
mod after_effects;
mod import_plan;
mod mask;
mod project;
mod scriptgen;

/// Dispatch an interop or project operation, or `None` when `op` is not one.
pub(crate) fn dispatch(op: &str, value: &Value) -> Option<String> {
    Some(match op {
        "AfterEffects.parseAep" => after_effects::parse_aep(value),
        "AfterEffects.parseAepx" => after_effects::parse_aepx(value),
        "AfterEffects.parseLive" => after_effects::parse_live(value),
        "AfterEffects.parseDocument" => after_effects::parse_document(value),
        "AfterEffects.buildAep" => after_effects::build_aep(value),
        "AfterEffects.writeAep" => after_effects::write_aep(value),
        "AfterEffects.writeAepx" => after_effects::write_aepx(value),
        "AfterEffects.clearCache" => after_effects::clear_cache(),
        "ImportPlan.create" => import_plan::import_plan_create(value),
        "ImportPlan.estimate" => import_plan::import_plan_estimate(value),
        "ImportPlan.baseName" => import_plan::import_plan_base_name(value),
        "ImportPlan.fromAeProject" => import_plan::import_plan_from_ae_project(value),
        "ImportPlan.bakeAeProject" => import_plan::import_plan_bake_ae_project(value),
        "Assets.manifest" => project::assets_manifest(value),
        "Assets.copyPlan" => project::assets_copy_plan(value),
        "Assets.copy" => project::assets_copy(value),
        "Project.pack" => project::project_pack(value),
        "Project.unpack" => project::project_unpack(value),
        "Project.list" => project::project_list(value),
        "Project.packFolder" => project::project_pack_folder(value),
        "Project.unpackFolder" => project::project_unpack_folder(value),
        "Project.open" => project::project_open(value),
        "Project.parseManifest" => project::project_parse_manifest(value),
        "Project.writeManifest" => project::project_write_manifest(value),
        "Project.setExtension" => project::project_set_extension(value),
        "Project.snapshotAe" => project::project_snapshot_ae(value),
        "Scriptgen.storybrew" => scriptgen::scriptgen_storybrew(value),
        "Scriptgen.aebrew" => scriptgen::scriptgen_aebrew(value),
        "Scriptgen.sdk" => scriptgen::scriptgen_sdk(value),
        "Mask.sprite" => mask::mask_sprite(value),
        "Mask.layer" => mask::mask_layer(value),
        "Render.planBakes" => mask::render_plan_bakes(value),
        "Adapter.list" => to_json(&osb_api::project::AdapterList {
            adapters: osb_project::adapter::list(),
        }),
        "Adapter.get" => project::adapter_get(value),
        "Adapter.register" => project::adapter_register(value),
        "Adapter.unregister" => project::adapter_unregister(value),
        _ => return None,
    })
}
