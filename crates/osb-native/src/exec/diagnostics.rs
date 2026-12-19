#[allow(unused_imports)]
use super::*;

pub(super) fn diagnose_osb_op(value: &Value) -> String {
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("diagnoseOsb requires `text`");
    };
    let mut storyboard = Storyboard::new();
    osb_runtime::storyboarding::import_osb(&mut storyboard, text);
    let mut diagnostics = osb_runtime::diagnostics::diagnose_storyboard(&storyboard);
    diagnostics.extend(osb_runtime::diagnostics::diagnose_osb_text(text));
    to_json(&osb_runtime::diagnostics::summarize(diagnostics))
}

pub(super) fn diagnose_osu_op(value: &Value) -> String {
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("diagnoseOsu requires `text`");
    };
    match parse_osu(text) {
        Ok(beatmap) => {
            let diagnostics = osb_runtime::diagnostics::diagnose_beatmap(&beatmap);
            to_json(&osb_runtime::diagnostics::summarize(diagnostics))
        }
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn diagnose_storyboard_model_op(value: &Value) -> String {
    let request: osb_api::runtime_classes::DiagnoseStoryboardRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let storyboard = request.storyboard.to_runtime();
    let diagnostics = osb_runtime::diagnostics::diagnose_storyboard(&storyboard);
    to_json(&osb_runtime::diagnostics::summarize(diagnostics))
}

pub(super) fn frame_stats_op(value: &Value) -> String {
    let request: osb_api::runtime_classes::FrameStatsRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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

pub(super) fn diagnose_beatmap_model_op(value: &Value) -> String {
    let request: osb_api::runtime_classes::DiagnoseBeatmapRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let beatmap = request.beatmap.to_runtime();
    let diagnostics = osb_runtime::diagnostics::diagnose_beatmap(&beatmap);
    to_json(&osb_runtime::diagnostics::summarize(diagnostics))
}
