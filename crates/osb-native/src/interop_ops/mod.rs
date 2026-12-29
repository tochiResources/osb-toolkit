//! Interop and project operations: `AfterEffects`, `ImportPlan`, `Assets`,
//! `Project`, `Scriptgen`, `Mask`, `Render` and `Adapter`.

use serde_json::Value;

use crate::error_json;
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
mod aep_blend;
mod aep_build;
mod aep_write;
mod after_effects;
mod import_plan;
mod mask;
mod project;
mod scriptgen;

/// Dispatch a large interop request straight from its JSON string, avoiding a
/// generic `Value` tree copy before the typed request is deserialized.
pub(crate) fn dispatch_direct(op: &str, request: &str) -> Option<String> {
    Some(match op {
        "ImportPlan.create" => import_plan::import_plan_create_request(request),
        "AfterEffects.buildAep" => after_effects::build_aep_request_str(request),
        "AfterEffects.buildAepFile" => aep_build::build_aep_file_request_str(request),
        "AfterEffects.writeAep" => after_effects::write_aep_request(request),
        "AfterEffects.writeAepx" => after_effects::write_aepx_request(request),
        "AfterEffects.parseDocument" => after_effects::parse_document_request(request),
        _ => return None,
    })
}

/// Dispatch an interop or project operation straight from binary wire bytes,
/// deserializing the typed request without building a `serde_json::Value` tree.
pub(crate) fn dispatch_binary(operation_id: u32, request: &[u8]) -> Option<String> {
    use crate::op_ids::*;

    fn decode<T: serde::de::DeserializeOwned>(request: &[u8]) -> Result<T, String> {
        crate::wire_de::decode_value_bytes(request)
    }
    fn invalid(error: String) -> String {
        error_json(&format!("invalid wire request: {error}"))
    }
    fn typed_dispatch<T: serde::de::DeserializeOwned + serde::Serialize>(
        request: &[u8],
        op: &str,
    ) -> String {
        match decode::<T>(request) {
            Ok(decoded) => match serde_json::to_value(&decoded) {
                Ok(value) => {
                    dispatch(op, &value).unwrap_or_else(|| error_json(&format!("unknown op: {op}")))
                }
                Err(error) => invalid(error.to_string()),
            },
            Err(error) => invalid(error),
        }
    }
    Some(match operation_id {
        OP_AFTER_EFFECTS_PARSE_AEP => match decode(request) {
            Ok(request) => after_effects::parse_aep_typed(request),
            Err(error) => invalid(error),
        },
        OP_AFTER_EFFECTS_PARSE_AEPX => match decode(request) {
            Ok(request) => after_effects::parse_aepx_typed(request),
            Err(error) => invalid(error),
        },
        OP_AFTER_EFFECTS_PARSE_LIVE => match decode(request) {
            Ok(request) => after_effects::parse_live_typed(request),
            Err(error) => invalid(error),
        },
        OP_AFTER_EFFECTS_PARSE_DOCUMENT => match decode(request) {
            Ok(request) => after_effects::parse_document_typed(request),
            Err(error) => invalid(error),
        },
        OP_AFTER_EFFECTS_BUILD_AEP => match decode(request) {
            Ok(request) => match aep_build::build_aep_typed(request) {
                Ok(document) => to_json(&after_effects::file_into_wire(document.into_file())),
                Err(error) => error_json(&error),
            },
            Err(error) => invalid(error),
        },
        OP_AFTER_EFFECTS_BUILD_AEP_FILE => match decode(request) {
            Ok(request) => aep_build::build_aep_file_typed(request),
            Err(error) => invalid(error),
        },
        OP_AFTER_EFFECTS_WRITE_AEP => match decode(request) {
            Ok(request) => after_effects::write_aep_typed(request),
            Err(error) => invalid(error),
        },
        OP_AFTER_EFFECTS_WRITE_AEPX => match decode(request) {
            Ok(request) => after_effects::write_aepx_typed(request),
            Err(error) => invalid(error),
        },
        OP_IMPORT_PLAN_CREATE => match decode(request) {
            Ok(request) => import_plan::import_plan_create_typed(request),
            Err(error) => invalid(error),
        },
        OP_IMPORT_PLAN_ESTIMATE => match decode(request) {
            Ok(request) => import_plan::import_plan_estimate_typed(request),
            Err(error) => invalid(error),
        },
        OP_PROJECT_PACK => match decode(request) {
            Ok(request) => project::project_pack_typed(request),
            Err(error) => invalid(error),
        },
        OP_PROJECT_UNPACK => match decode(request) {
            Ok(request) => project::project_unpack_typed(request),
            Err(error) => invalid(error),
        },
        OP_PROJECT_LIST => match decode(request) {
            Ok(request) => project::project_list_typed(request),
            Err(error) => invalid(error),
        },
        OP_PROJECT_PACK_FOLDER => match decode(request) {
            Ok(request) => project::project_pack_folder_typed(request),
            Err(error) => invalid(error),
        },
        OP_PROJECT_UNPACK_FOLDER => match decode(request) {
            Ok(request) => project::project_unpack_folder_typed(request),
            Err(error) => invalid(error),
        },
        OP_AFTER_EFFECTS_CLEAR_CACHE => after_effects::clear_cache(),
        OP_ADAPTER_LIST => to_json(&osb_api::project::AdapterList {
            adapters: osb_project::adapter::list(),
        }),
        OP_ADAPTER_GET => {
            typed_dispatch::<osb_api::project::AdapterIdRequest>(request, "Adapter.get")
        }
        OP_ADAPTER_REGISTER => {
            typed_dispatch::<osb_api::project::AdapterRegisterRequest>(request, "Adapter.register")
        }
        OP_ADAPTER_UNREGISTER => {
            typed_dispatch::<osb_api::project::AdapterIdRequest>(request, "Adapter.unregister")
        }
        OP_ASSETS_MANIFEST => {
            typed_dispatch::<osb_api::assets::AssetManifestRequest>(request, "Assets.manifest")
        }
        OP_ASSETS_COPY_PLAN => {
            typed_dispatch::<osb_api::assets::AssetCopyPlanRequest>(request, "Assets.copyPlan")
        }
        OP_ASSETS_COPY => {
            typed_dispatch::<osb_api::assets::AssetCopyRequest>(request, "Assets.copy")
        }
        OP_IMPORT_PLAN_BASE_NAME => {
            typed_dispatch::<osb_api::import_plan::ImportPlanBaseNameRequest>(
                request,
                "ImportPlan.baseName",
            )
        }
        OP_IMPORT_PLAN_FROM_AE_PROJECT => typed_dispatch::<
            osb_api::import_plan::ImportPlanFromAeProjectRequest,
        >(request, "ImportPlan.fromAeProject"),
        OP_IMPORT_PLAN_BAKE_AE_PROJECT => typed_dispatch::<
            osb_api::import_plan::ImportPlanFromAeProjectRequest,
        >(request, "ImportPlan.bakeAeProject"),
        OP_PROJECT_OPEN => {
            typed_dispatch::<osb_api::project::ProjectFolderRequest>(request, "Project.open")
        }
        OP_PROJECT_CLEAR_DATA => typed_dispatch::<osb_api::project::ProjectClearDataRequest>(
            request,
            "Project.clearData",
        ),
        OP_PROJECT_PARSE_MANIFEST => {
            typed_dispatch::<osb_api::TextRequest>(request, "Project.parseManifest")
        }
        OP_PROJECT_WRITE_MANIFEST => typed_dispatch::<osb_api::project::ProjectManifestRequest>(
            request,
            "Project.writeManifest",
        ),
        OP_PROJECT_SET_EXTENSION => typed_dispatch::<osb_api::project::ProjectSetExtensionRequest>(
            request,
            "Project.setExtension",
        ),
        OP_PROJECT_SNAPSHOT_AE => {
            typed_dispatch::<osb_api::project::ProjectFolderRequest>(request, "Project.snapshotAe")
        }
        OP_SCRIPTGEN_STORYBREW => typed_dispatch::<osb_api::scriptgen::ScriptgenStorybrewRequest>(
            request,
            "Scriptgen.storybrew",
        ),
        OP_SCRIPTGEN_AEBREW => typed_dispatch::<osb_api::scriptgen::ScriptgenAeBrewRequest>(
            request,
            "Scriptgen.aebrew",
        ),
        OP_SCRIPTGEN_SDK => {
            typed_dispatch::<osb_api::scriptgen::ScriptgenSdkRequest>(request, "Scriptgen.sdk")
        }
        OP_MASK_SPRITE => {
            typed_dispatch::<osb_api::mask::MaskSpriteRequest>(request, "Mask.sprite")
        }
        OP_MASK_LAYER => typed_dispatch::<osb_api::mask::MaskLayerRequest>(request, "Mask.layer"),
        OP_RENDER_PLAN_BAKES => {
            typed_dispatch::<osb_api::mask::RenderPlanBakesRequest>(request, "Render.planBakes")
        }
        _ => return None,
    })
}

/// Dispatch an interop or project operation, or `None` when `op` is not one.
pub(crate) fn dispatch(op: &str, value: &Value) -> Option<String> {
    Some(match op {
        "AfterEffects.parseAep" => after_effects::parse_aep(value),
        "AfterEffects.parseAepx" => after_effects::parse_aepx(value),
        "AfterEffects.parseLive" => after_effects::parse_live(value),
        "AfterEffects.parseDocument" => after_effects::parse_document(value),
        "AfterEffects.buildAep" => after_effects::build_aep(value),
        "AfterEffects.buildAepFile" => aep_build::build_aep_file_request(value),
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
        "Project.clearData" => project::project_clear_data(value),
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
