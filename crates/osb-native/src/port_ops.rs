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
        "Project.pack" => project_pack(value),
        "Project.unpack" => project_unpack(value),
        "Project.list" => project_list(value),
        "Project.packFolder" => project_pack_folder(value),
        "Project.unpackFolder" => project_unpack_folder(value),
        "Project.open" => project_open(value),
        "Project.parseManifest" => project_parse_manifest(value),
        "Project.writeManifest" => project_write_manifest(value),
        "Project.setExtension" => project_set_extension(value),
        "Project.snapshot" => project_snapshot(value),
        "Scriptgen.storybrew" => scriptgen_storybrew(value),
        "Scriptgen.aebrew" => scriptgen_aebrew(value),
        "Scriptgen.sdk" => scriptgen_sdk(value),
        "Mask.sprite" => mask_sprite(value),
        "Mask.layer" => mask_layer(value),
        "Render.planBakes" => render_plan_bakes(value),
        "Adapter.list" => to_json(&osb_api::project::AdapterList {
            adapters: osb_project::adapter::list(),
        }),
        "Adapter.get" => adapter_get(value),
        "Adapter.register" => adapter_register(value),
        "Adapter.unregister" => adapter_unregister(value),
        _ => return None,
    })
}

fn ae_project_json(result: Result<osb_parser_ae::Project, osb_parser_ae::AeError>) -> String {
    match result {
        Ok(project) => to_json(&osb_api::after_effects::AeProject::from_parsed(&project)),
        Err(error) => error_json(&error.to_string()),
    }
}

fn parse_aep(value: &Value) -> String {
    let request: osb_api::after_effects::AeParseAepRequest = request!(value);
    if !request.bytes.is_empty() {
        return ae_project_json(osb_parser_ae::from_bytes(&request.bytes));
    }
    match request.path {
        Some(path) => ae_project_json(osb_parser_ae::open(path)),
        None => error_json("AfterEffects.parseAep requires `path` or `bytes`"),
    }
}

fn parse_aepx(value: &Value) -> String {
    let request: osb_api::after_effects::AeParseAepxRequest = request!(value);
    if let Some(text) = request.text {
        return ae_project_json(osb_parser_ae::from_aepx(&text));
    }
    match request.path {
        Some(path) => ae_project_json(osb_parser_ae::open_aepx(path)),
        None => error_json("AfterEffects.parseAepx requires `path` or `text`"),
    }
}

fn parse_live(value: &Value) -> String {
    let request: osb_api::after_effects::AeParseLiveRequest = request!(value);
    to_json(&osb_api::after_effects::AeProject::from_live(
        &request.snapshot,
    ))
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

fn bake_ae(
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

fn import_plan_from_ae_project(value: &Value) -> String {
    let request: osb_api::import_plan::ImportPlanFromAeProjectRequest = request!(value);
    let (project, options) = bake_ae(request.project, request.options, request.generate.as_ref());
    let storyboard = osb_runtime::import::from_ae_project(&project, &options);
    to_json(&osb_api::Storyboard::from(&storyboard))
}

/// The objects a script mirrors: the storyboard's, or the baked project's.
fn script_objects(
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
    Ok(osb_runtime::import::bake_ae_layers(&project, &options))
}

fn scriptgen_storybrew(value: &Value) -> String {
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

fn scriptgen_aebrew(value: &Value) -> String {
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

fn scriptgen_sdk(value: &Value) -> String {
    let request: osb_api::scriptgen::ScriptgenSdkRequest = request!(value);
    to_json(&osb_scriptgen::sdk_accessors(
        &request.project,
        request.language,
        request.module.as_deref(),
    ))
}

fn masked(
    sprite: &osb_api::StoryboardSprite,
    mask: &osb_api::mask::Mask,
    options: &osb_api::mask::MaskOptions,
) -> (osb_api::StoryboardSprite, osb_api::mask::MaskReport) {
    let mut runtime = sprite.to_runtime();
    let report = osb_runtime::storyboarding::mask::mask_sprite(&mut runtime, mask, options);
    let mut result = osb_api::StoryboardSprite::from(&runtime);
    result.index = sprite.index;
    (result, report)
}

fn mask_sprite(value: &Value) -> String {
    let request: osb_api::mask::MaskSpriteRequest = request!(value);
    let (sprite, report) = masked(
        &request.sprite,
        &request.mask,
        &request.options.unwrap_or_default(),
    );
    to_json(&osb_api::mask::MaskSpriteResult { sprite, report })
}

fn mask_layer(value: &Value) -> String {
    let request: osb_api::mask::MaskLayerRequest = request!(value);
    let options = request.options.unwrap_or_default();
    let mut storyboard = request.storyboard;
    let Some(layer) = storyboard
        .layers
        .iter_mut()
        .find(|layer| layer.identifier == request.layer)
    else {
        return error_json(&format!("no layer `{}`", request.layer));
    };
    let mut reports = Vec::with_capacity(layer.sprites.len());
    for sprite in &mut layer.sprites {
        let (result, report) = masked(sprite, &request.mask, &options);
        *sprite = result;
        reports.push(report);
    }
    to_json(&osb_api::mask::MaskLayerResult {
        storyboard,
        reports,
    })
}

fn render_plan_bakes(value: &Value) -> String {
    let request: osb_api::mask::RenderPlanBakesRequest = request!(value);
    to_json(&osb_runtime::render::bakes::plan_bakes(
        &request.project,
        &request.options.unwrap_or_default(),
    ))
}

fn adapter_get(value: &Value) -> String {
    let request: osb_api::project::AdapterIdRequest = request!(value);
    match osb_project::adapter::get(&request.id) {
        Some(adapter) => to_json(&adapter),
        None => error_json(&format!("no adapter `{}`", request.id)),
    }
}

fn adapter_register(value: &Value) -> String {
    let request: osb_api::project::AdapterRegisterRequest = request!(value);
    project_json(osb_project::adapter::register(request.adapter))
}

fn adapter_unregister(value: &Value) -> String {
    let request: osb_api::project::AdapterIdRequest = request!(value);
    project_json(
        osb_project::adapter::unregister(&request.id).map(|value| osb_api::BoolResult { value }),
    )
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
    let request: osb_api::assets::AssetCopyRequest = request!(value);
    match osb_runtime::assets::manifest::copy(&request.entries) {
        Ok(copied) => to_json(&osb_api::IntResult {
            value: copied as i64,
        }),
        Err(error) => error_json(&error.to_string()),
    }
}

fn project_json<T: serde::Serialize>(result: osb_project::ProjectResult<T>) -> String {
    match result {
        Ok(value) => to_json(&value),
        Err(error) => error_json(&error.to_string()),
    }
}

fn project_pack(value: &Value) -> String {
    use osb_api::project::{ProjectArchive, ProjectPackRequest};
    let request: ProjectPackRequest = request!(value);
    project_json(
        osb_project::container::pack(&request.entries, request.level)
            .map(|bytes| ProjectArchive { bytes, path: None }),
    )
}

fn project_unpack(value: &Value) -> String {
    use osb_api::project::{ProjectArchiveEntries, ProjectBytesRequest};
    let request: ProjectBytesRequest = request!(value);
    project_json(
        osb_project::container::unpack(&request.bytes)
            .map(|entries| ProjectArchiveEntries { entries }),
    )
}

fn project_list(value: &Value) -> String {
    use osb_api::project::{ProjectArchiveListing, ProjectBytesRequest};
    let request: ProjectBytesRequest = request!(value);
    project_json(
        osb_project::container::list(&request.bytes)
            .map(|entries| ProjectArchiveListing { entries }),
    )
}

fn project_pack_folder(value: &Value) -> String {
    use osb_api::project::{ProjectArchive, ProjectPackFolderRequest};
    let request: ProjectPackFolderRequest = request!(value);
    let packed = osb_project::package::pack(
        std::path::Path::new(&request.root),
        request.manifest_file.as_deref(),
        request.level,
        request.extra_entries,
    );
    project_json(packed.and_then(|bytes| match request.output {
        Some(output) => {
            if let Some(parent) = std::path::Path::new(&output).parent() {
                std::fs::create_dir_all(parent)?;
            }
            std::fs::write(&output, &bytes)?;
            Ok(ProjectArchive {
                bytes: Vec::new(),
                path: Some(output),
            })
        }
        None => Ok(ProjectArchive { bytes, path: None }),
    }))
}

fn project_unpack_folder(value: &Value) -> String {
    let request: osb_api::project::ProjectUnpackFolderRequest = request!(value);
    let bytes = match &request.path {
        Some(path) => match std::fs::read(path) {
            Ok(bytes) => bytes,
            Err(error) => return error_json(&error.to_string()),
        },
        None => request.bytes,
    };
    project_json(osb_project::package::unpack(
        &bytes,
        std::path::Path::new(&request.target),
        request.manifest_file.as_deref(),
    ))
}

fn project_open(value: &Value) -> String {
    let request: osb_api::project::ProjectFolderRequest = request!(value);
    project_json(osb_project::package::open(
        std::path::Path::new(&request.root),
        request.manifest_file.as_deref(),
    ))
}

fn project_parse_manifest(value: &Value) -> String {
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("Project.parseManifest requires `text`");
    };
    project_json(osb_project::manifest::ProjectManifest::parse(text))
}

fn project_write_manifest(value: &Value) -> String {
    let request: osb_api::project::ProjectManifestRequest = request!(value);
    project_json(
        request
            .manifest
            .to_yaml()
            .map(|value| osb_api::StringResult { value }),
    )
}

fn project_set_extension(value: &Value) -> String {
    let request: osb_api::project::ProjectSetExtensionRequest = request!(value);
    let mut manifest = request.manifest;
    manifest.set_extension(&request.adapter_id, request.value);
    to_json(&manifest)
}

fn project_snapshot(value: &Value) -> String {
    let request: osb_api::project::ProjectFolderRequest = request!(value);
    let root = std::path::Path::new(&request.root);
    project_json(
        osb_project::package::read_manifest(root, request.manifest_file.as_deref()).and_then(
            |manifest| osb_project::database::read_snapshot(&root.join(&manifest.db_file)),
        ),
    )
}
