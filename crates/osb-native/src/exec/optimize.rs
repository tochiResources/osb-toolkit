#[allow(unused_imports)]
use super::*;

pub(super) fn optimize_osb_op(value: &Value) -> String {
    let request: OptimizeRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    optimize_osb_typed(request)
}

pub(super) fn optimize_osb_typed(request: OptimizeRequest) -> String {
    let mut export = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    export.detect_loops = false;
    let mut storyboard = Storyboard::new();
    osb_runtime::storyboarding::import_osb_with_options(
        &mut storyboard,
        &request.text,
        &osb_runtime::storyboarding::ImportOsbOptions {
            detect_loops: false,
        },
    );
    let options = optimize_options(&request.options);
    let stats = osb_runtime::optimize::optimize_storyboard(&mut storyboard, &options);
    let osb = osb_runtime::optimize::export_osb_with_settings(&storyboard, &export);
    to_json(&OptimizeResult { osb, stats })
}

pub(super) fn optimize_storyboard_op(value: &Value) -> String {
    let request: OptimizeStoryboardRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    optimize_storyboard_typed(request)
}

pub(super) fn optimize_storyboard_typed(request: OptimizeStoryboardRequest) -> String {
    let mut export = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    export.detect_loops = false;
    let mut storyboard = request.storyboard.to_runtime();
    let options = optimize_options(&request.options);
    let stats = osb_runtime::optimize::optimize_storyboard(&mut storyboard, &options);
    let osb = osb_runtime::optimize::export_osb_with_settings(&storyboard, &export);
    to_json(&OptimizeResult { osb, stats })
}

pub(super) fn wire_keyframes(
    keys: Vec<osb_api::storyboarding2d::ChannelKeyframe>,
) -> Vec<osb_runtime::animations::Keyframe<Vec<f64>>> {
    keys.into_iter()
        .map(|key| osb_runtime::animations::Keyframe {
            time: key.time,
            value: key.value,
            easing: key.easing.unwrap_or_default(),
        })
        .collect()
}

pub(super) fn keyframes_result(keys: Vec<osb_runtime::animations::Keyframe<Vec<f64>>>) -> String {
    let keyframes = keys
        .into_iter()
        .map(|key| osb_api::storyboarding2d::ChannelKeyframe {
            time: key.time,
            value: key.value,
            easing: (key.easing != osb_api::OsbEasing::None).then_some(key.easing),
        })
        .collect();
    to_json(&osb_api::KeyframesResult { keyframes })
}

fn bake_keyframe_request_easings(
    keyframes: Vec<osb_runtime::animations::Keyframe<Vec<f64>>>,
    bake: Option<&osb_api::EasingBake>,
    fallback_step: Option<f64>,
) -> Vec<osb_runtime::animations::Keyframe<Vec<f64>>> {
    let Some(config) = bake.and_then(|config| config.to_runtime()) else {
        return keyframes;
    };
    let step = config
        .time_step
        .or(fallback_step)
        .unwrap_or(osb_runtime::storyboarding::DEFAULT_EASING_STEP);
    osb_runtime::storyboarding::bake_keyframe_easings(
        keyframes,
        config.named,
        &config.named_easings,
        step,
        config.decimals,
    )
}

pub(super) fn reduce_keyframes_op(value: &Value) -> String {
    match parse_request::<osb_api::OptimizeReduceKeyframesRequest>(value) {
        Ok(request) => reduce_keyframes_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn reduce_keyframes_typed(request: osb_api::OptimizeReduceKeyframesRequest) -> String {
    let sampling_wire = request.sampling.clone().unwrap_or_default();
    let bake = request
        .easing_bake
        .as_ref()
        .or(sampling_wire.easing_bake.as_ref());
    let keys = bake_keyframe_request_easings(
        wire_keyframes(request.keyframes),
        bake,
        sampling_wire.time_step,
    );
    let sampling = sampling_wire.to_runtime();
    keyframes_result(osb_runtime::command_reduce::reduce_keyframes(
        keys, &sampling,
    ))
}

pub(super) fn smooth_keyframes_op(value: &Value) -> String {
    match parse_request::<osb_api::OptimizeSmoothKeyframesRequest>(value) {
        Ok(request) => smooth_keyframes_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn smooth_keyframes_typed(request: osb_api::OptimizeSmoothKeyframesRequest) -> String {
    let keys = bake_keyframe_request_easings(
        wire_keyframes(request.keyframes),
        request.easing_bake.as_ref(),
        None,
    );
    keyframes_result(osb_runtime::command_reduce::smooth_keyframes(
        keys,
        &request.smoothing.unwrap_or_default(),
    ))
}

pub(super) fn reduce_commands_op(value: &Value) -> String {
    match parse_request::<osb_api::OptimizeReduceCommandsRequest>(value) {
        Ok(request) => reduce_commands_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn reduce_commands_typed(request: osb_api::OptimizeReduceCommandsRequest) -> String {
    let mut sampling = request.sampling.clone().unwrap_or_default();
    if let Some(bake) = request.easing_bake.clone() {
        sampling.easing_bake = Some(bake);
    }
    let mut storyboard = match (request.storyboard, request.text) {
        (Some(storyboard), _) => storyboard.to_runtime(),
        (None, Some(text)) => {
            let mut storyboard = Storyboard::new();
            osb_runtime::storyboarding::import_osb_with_options(
                &mut storyboard,
                &text,
                &osb_runtime::storyboarding::ImportOsbOptions {
                    detect_loops: request.detect_loops.unwrap_or(true),
                },
            );
            storyboard
        }
        (None, None) => {
            return error_json("Optimize.reduceCommands requires `storyboard` or `text`")
        }
    };
    let mut stats = osb_runtime::command_reduce::reduce_storyboard_commands(
        &mut storyboard,
        &sampling.to_runtime(request.time_step),
        sampling.finest_time_step(request.time_step),
    );
    let generate = osb_api::GenerateOptions {
        time_step: request.time_step,
        sampling: Some(sampling.clone()),
        ..Default::default()
    };
    crate::generate::apply_easing_bake_to_storyboard(&mut storyboard, &sampling, &generate);
    let mut commands_after = 0;
    for (_, layer) in storyboard.layer_handles() {
        for sprite in layer.sprites() {
            commands_after += sprite.command_count();
        }
    }
    stats.commands_after = commands_after;
    let (storyboard, osb) = match &request.export_settings {
        Some(settings) => (
            None,
            Some(osb_runtime::optimize::export_osb_with_settings(
                &storyboard,
                &settings.to_runtime(),
            )),
        ),
        None => (Some(osb_api::Storyboard::from(&storyboard)), None),
    };
    to_json(&osb_api::OptimizeReduceCommandsResult {
        storyboard,
        osb,
        commands_before: stats.commands_before,
        commands_after: stats.commands_after,
        channels_reduced: stats.channels_reduced,
    })
}

pub(super) fn export_osb_op(value: &Value) -> String {
    let request: ExportOsbRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    export_osb_typed(request)
}

pub(super) fn export_osb_typed(request: ExportOsbRequest) -> String {
    let export = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    let mut storyboard = Storyboard::new();
    osb_runtime::storyboarding::import_osb_with_options(
        &mut storyboard,
        &request.text,
        &osb_runtime::storyboarding::ImportOsbOptions {
            detect_loops: false,
        },
    );
    to_json(&StringResult {
        value: osb_runtime::optimize::export_osb_with_settings(&storyboard, &export),
    })
}

pub(super) fn export_storyboard_model_op(value: &Value) -> String {
    let request: ExportStoryboardRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    export_storyboard_model_request(request)
}

pub(super) fn export_storyboard_model_request(request: ExportStoryboardRequest) -> String {
    let export = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    let storyboard = request.storyboard.to_runtime();
    to_json(&StringResult {
        value: osb_runtime::optimize::export_osb_with_settings(&storyboard, &export),
    })
}

pub(super) fn optimize_options(
    options: &OptimizeOptions,
) -> osb_runtime::optimize::OptimizeOptions {
    osb_runtime::optimize::OptimizeOptions {
        remove_redundant: options.remove_redundant.unwrap_or(false),
        deduplicate: options.deduplicate.unwrap_or(false),
        merge_adjacent: options.merge_adjacent.unwrap_or(false),
        split_threshold: options.split_threshold,
        flatten_loops: options.flatten_loops.unwrap_or(false),
        detect_loops: options.detect_loops.unwrap_or(false),
        flatten_triggers: options.flatten_triggers.unwrap_or(false),
        deduplicate_sprites: options.deduplicate_sprites.unwrap_or(false),
        sort_sprites: options.sort_sprites.unwrap_or(false),
        remove_invisible_sprites: options.remove_invisible_sprites.unwrap_or(false),
    }
}

pub(super) fn optimize_osu_op(value: &Value) -> String {
    let request: OptimizeOsuRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    optimize_osu_typed(request)
}

pub(super) fn optimize_osu_typed(request: OptimizeOsuRequest) -> String {
    match osb_runtime::mapset::optimize_osu(&request.text) {
        Ok((text, before, after)) => to_json(&OptimizeOsuResult {
            text,
            stats: OptimizeOsuStats {
                timing_points_before: before,
                timing_points_after: after,
                timing_points_removed: before.saturating_sub(after),
            },
        }),
        Err(error) => error_json(&error),
    }
}
