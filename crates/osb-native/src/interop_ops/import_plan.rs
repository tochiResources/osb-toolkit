//! `ImportPlan` operations: storyboard -> composition plans and After Effects project baking.

use serde_json::Value;

use super::ae_raster::ImageGenRaster;
use super::after_effects::bake_ae;
use super::parse_request;
use crate::{error_json, to_json};

pub(crate) fn import_plan_create_typed(
    mut request: osb_api::import_plan::ImportPlanCreateRequest,
) -> String {
    let options = request.options.take().unwrap_or_default();
    let storyboard = match (request.storyboard.take(), request.text.take()) {
        (Some(storyboard), _) => storyboard.to_runtime(),
        (None, Some(text)) => {
            let mut storyboard = osb_runtime::storyboarding::Storyboard::new();
            osb_runtime::storyboarding::import_osb_with_options(
                &mut storyboard,
                &text,
                &osb_runtime::storyboarding::ImportOsbOptions {
                    detect_loops: options.detect_loops,
                },
            );
            report_parsed(&storyboard);
            storyboard
        }
        (None, None) => return error_json("ImportPlan.create requires `storyboard` or `text`"),
    };
    // Drop the API model before planning so large storyboards only hold one
    // full copy in WASM memory; `plan_owned` moves sprites into the plan.
    drop(request);
    let plan = osb_runtime::import::plan_owned(storyboard, &options);
    to_json(&osb_api::import_plan::ImportPlan::from(&plan))
}

/// Reports what a parsed storyboard holds before planning starts (a `parsed`
/// event), so callers that only send text still see the storyboard's size:
/// layers to create, and one composition per osu! layer with sprites plus
/// the main one and a samples one.
fn report_parsed(storyboard: &osb_runtime::storyboarding::Storyboard) {
    if !osb_core::progress::active() {
        return;
    }
    let (mut sprites, mut animations, mut samples) = (0usize, 0usize, 0usize);
    let mut sprite_layers = Vec::new();
    for layer in storyboard.layers() {
        for sprite in layer.sprites().iter().filter(|sprite| !sprite.exclude) {
            if sprite.animation.is_some() {
                animations += 1;
            } else {
                sprites += 1;
            }
            if !sprite_layers.contains(&layer.osb_layer()) {
                sprite_layers.push(layer.osb_layer());
            }
        }
        samples += layer
            .samples()
            .iter()
            .filter(|sample| !sample.exclude)
            .count();
    }
    let layers = sprites + animations + samples;
    let compositions = sprite_layers.len() + usize::from(samples > 0) + 1;
    osb_core::progress::report_with_message(
        "parsed",
        1.0,
        Some(1.0),
        Some(format!(
            "{layers} layer(s) across {compositions} composition(s): {sprites} sprite(s), \
             {animations} animation(s), {samples} sample(s)"
        )),
    );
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
    use osb_runtime::import::{estimate, EstimateLayer};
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
    let layers: Vec<EstimateLayer<'_>> = request
        .plan
        .layers
        .iter()
        .map(|layer| EstimateLayer {
            kind: layer.kind,
            osb_layer: layer.osb_layer,
            path: layer
                .sprite
                .as_ref()
                .map(|sprite| sprite.texture_path.as_str())
                .or(layer.sample.as_ref().map(|sample| sample.path.as_str()))
                .unwrap_or(""),
            commands: layer.sprite.as_ref().map_or(0, plan_sprite_commands),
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

/// The commands a plan sprite applies, loop bodies counted per iteration
/// (parameter commands and triggers are free), read straight from the plan
/// so estimating never rebuilds runtime sprites.
fn plan_sprite_commands(sprite: &osb_api::storyboard::StoryboardSprite) -> usize {
    use osb_api::storyboard::{StoryboardCommand, StoryboardCommandKind};
    let count = |commands: &[StoryboardCommand]| {
        commands
            .iter()
            .filter(|command| command.kind != StoryboardCommandKind::Parameter)
            .count()
    };
    sprite
        .loops
        .iter()
        .fold(count(&sprite.commands), |total, group| {
            total + group.count.max(1) as usize * count(&group.commands)
        })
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

/// The project of a bake request: `project`, or `snapshot` parsed as
/// `AfterEffects.parseLive` would with the default options.
fn bake_source(
    project: Option<osb_api::after_effects::AeProject>,
    snapshot: Option<osb_api::after_effects::AeLiveSnapshot>,
    op: &str,
) -> Result<osb_api::after_effects::AeProject, String> {
    match (project, snapshot) {
        (Some(project), _) => Ok(project),
        (None, Some(snapshot)) => Ok(osb_api::after_effects::AeProject::from_live(
            &snapshot,
            &Default::default(),
        )),
        (None, None) => Err(format!("{op} requires `project` or `snapshot`")),
    }
}

/// Bake an AE project, then reduce the baked commands with the request's
/// command sampling (e.g. Douglas-Peucker or `EasingFit`) and easing
/// conversion. Loops are detected after the reduction, on fewer commands.
fn bake_and_reduce(
    project: &osb_runtime::after_effects::AeProject,
    options: &osb_api::import_plan::AeStoryboardOptions,
    generate: Option<&osb_api::GenerateOptions>,
) -> Result<
    (
        osb_runtime::storyboarding::Storyboard,
        osb_runtime::import::AeBakeReport,
    ),
    String,
> {
    let mut rasterizer = ImageGenRaster;
    let Some(generate) = generate else {
        return osb_runtime::import::from_ae_project_with(project, options, Some(&mut rasterizer));
    };
    let mut deferred = options.clone();
    deferred.detect_loops = false;
    let (mut storyboard, report) =
        osb_runtime::import::from_ae_project_with(project, &deferred, Some(&mut rasterizer))?;
    crate::generate::apply_sampling_to_storyboard(
        &mut storyboard,
        &osb_api::CommandSampling::default(),
        generate,
    );
    if options.detect_loops {
        osb_runtime::optimize::detect_command_loops(&mut storyboard);
    }
    Ok((storyboard, report))
}

pub(super) fn import_plan_from_ae_project(value: &Value) -> String {
    let request: osb_api::import_plan::ImportPlanFromAeProjectRequest = request!(value);
    let source = match bake_source(
        request.project,
        request.snapshot,
        "ImportPlan.fromAeProject",
    ) {
        Ok(source) => source,
        Err(error) => return error_json(&error),
    };
    let (project, options) = bake_ae(source, request.options, request.generate.as_ref());
    match bake_and_reduce(&project, &options, request.generate.as_ref()) {
        Ok((storyboard, _report)) => to_json(&osb_api::Storyboard::from(&storyboard)),
        Err(error) => error_json(&error),
    }
}

pub(super) fn import_plan_bake_ae_project(value: &Value) -> String {
    let request: osb_api::import_plan::ImportPlanFromAeProjectRequest = request!(value);
    let source = match bake_source(
        request.project,
        request.snapshot,
        "ImportPlan.bakeAeProject",
    ) {
        Ok(source) => source,
        Err(error) => return error_json(&error),
    };
    let (project, options) = bake_ae(source, request.options, request.generate.as_ref());
    let baked = bake_and_reduce(&project, &options, request.generate.as_ref());
    drop(project);
    match baked {
        Ok((storyboard, report)) => to_json(&match request.export_settings {
            Some(settings) => osb_api::import_plan::AeBakeResult {
                storyboard: None,
                osb: Some(osb_runtime::optimize::export_osb_with_settings(
                    &storyboard,
                    &settings.to_runtime(),
                )),
                report,
            },
            None => osb_api::import_plan::AeBakeResult {
                storyboard: Some(osb_api::Storyboard::from(&storyboard)),
                osb: None,
                report,
            },
        }),
        Err(error) => error_json(&error),
    }
}
