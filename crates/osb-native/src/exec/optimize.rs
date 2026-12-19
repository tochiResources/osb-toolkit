#[allow(unused_imports)]
use super::*;

pub(super) fn optimize_osb_op(value: &Value) -> String {
    let request: OptimizeRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let export = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    let mut storyboard = Storyboard::new();
    osb_runtime::storyboarding::import_osb(&mut storyboard, &request.text);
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
    let export = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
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

pub(super) fn reduce_keyframes_op(value: &Value) -> String {
    let request: osb_api::OptimizeReduceKeyframesRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let sampling = request.sampling.unwrap_or_default().to_runtime();
    keyframes_result(osb_runtime::command_reduce::reduce_keyframes(
        wire_keyframes(request.keyframes),
        &sampling,
    ))
}

pub(super) fn smooth_keyframes_op(value: &Value) -> String {
    let request: osb_api::OptimizeSmoothKeyframesRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    keyframes_result(osb_runtime::command_reduce::smooth_keyframes(
        wire_keyframes(request.keyframes),
        &request.smoothing.unwrap_or_default(),
    ))
}

pub(super) fn reduce_commands_op(value: &Value) -> String {
    let request: osb_api::OptimizeReduceCommandsRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let sampling = request.sampling.unwrap_or_default();
    let mut storyboard = request.storyboard.to_runtime();
    let stats = osb_runtime::command_reduce::reduce_storyboard_commands(
        &mut storyboard,
        &sampling.to_runtime(request.time_step),
        sampling.finest_time_step(request.time_step),
    );
    to_json(&osb_api::OptimizeReduceCommandsResult {
        storyboard: osb_api::Storyboard::from(&storyboard),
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
    let export = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    let mut storyboard = Storyboard::new();
    osb_runtime::storyboarding::import_osb(&mut storyboard, &request.text);
    to_json(&StringResult {
        value: osb_runtime::optimize::export_osb_with_settings(&storyboard, &export),
    })
}

pub(super) fn export_storyboard_model_op(value: &Value) -> String {
    let request: ExportStoryboardRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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
