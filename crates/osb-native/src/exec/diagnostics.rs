#[allow(unused_imports)]
use super::*;

pub(super) fn diagnose_osb_typed(text: &str) -> String {
    let mut storyboard = Storyboard::new();
    // Diagnostics inspect the authored storyboard; an optimized loop collapse
    // would hide repeated commands' costs, duplicates and overlaps.
    osb_runtime::storyboarding::import_osb_raw(&mut storyboard, text);
    let mut diagnostics = osb_runtime::diagnostics::diagnose_storyboard(&storyboard);
    diagnostics.extend(osb_runtime::diagnostics::diagnose_osb_text(text));
    to_json(&osb_runtime::diagnostics::summarize(diagnostics))
}

pub(super) fn diagnose_osb_op(value: &Value) -> String {
    match parse_request::<osb_api::TextRequest>(value) {
        Ok(request) => diagnose_osb_typed(&request.text),
        Err(error) => error_json(&error),
    }
}

pub(super) fn diagnose_osu_typed(text: &str) -> String {
    match parse_osu(text) {
        Ok(beatmap) => {
            let diagnostics = osb_runtime::diagnostics::diagnose_beatmap(&beatmap);
            to_json(&osb_runtime::diagnostics::summarize(diagnostics))
        }
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn diagnose_osu_op(value: &Value) -> String {
    match parse_request::<osb_api::TextRequest>(value) {
        Ok(request) => diagnose_osu_typed(&request.text),
        Err(error) => error_json(&error),
    }
}

pub(super) fn diagnose_storyboard_model_typed(
    request: osb_api::runtime_classes::DiagnoseStoryboardRequest,
) -> String {
    let storyboard = request.storyboard.to_runtime();
    let diagnostics = osb_runtime::diagnostics::diagnose_storyboard(&storyboard);
    to_json(&osb_runtime::diagnostics::summarize(diagnostics))
}

pub(super) fn diagnose_storyboard_model_op(value: &Value) -> String {
    match parse_request::<osb_api::runtime_classes::DiagnoseStoryboardRequest>(value) {
        Ok(request) => diagnose_storyboard_model_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn frame_stats_typed(request: osb_api::runtime_classes::FrameStatsRequest) -> String {
    let storyboard = request.storyboard.to_runtime();
    let options = request.options.unwrap_or_default();
    let report = osb_runtime::diagnostics::analyze_frames(&storyboard, &options);
    let diagnostics =
        osb_runtime::diagnostics::summarize(osb_runtime::diagnostics::diagnose_frames(&report));
    to_json(&osb_api::runtime_classes::FrameStatsResult {
        report,
        diagnostics,
    })
}

pub(super) fn frame_stats_op(value: &Value) -> String {
    match parse_request::<osb_api::runtime_classes::FrameStatsRequest>(value) {
        Ok(request) => frame_stats_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn diagnose_beatmap_model_typed(
    request: osb_api::runtime_classes::DiagnoseBeatmapRequest,
) -> String {
    let beatmap = request.beatmap.to_runtime();
    let diagnostics = osb_runtime::diagnostics::diagnose_beatmap(&beatmap);
    to_json(&osb_runtime::diagnostics::summarize(diagnostics))
}

pub(super) fn diagnose_beatmap_model_op(value: &Value) -> String {
    match parse_request::<osb_api::runtime_classes::DiagnoseBeatmapRequest>(value) {
        Ok(request) => diagnose_beatmap_model_typed(request),
        Err(error) => error_json(&error),
    }
}
