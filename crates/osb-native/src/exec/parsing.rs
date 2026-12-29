use super::parse_request;
#[allow(unused_imports)]
use super::*;
use osb_api::{ImportOsbRequest, ParseStoryboardRequest, TextRequest};

pub(super) fn parse_osu_op(value: &Value) -> String {
    match parse_request::<TextRequest>(value) {
        Ok(request) => parse_osu_typed(&request.text),
        Err(error) => error_json(&error),
    }
}

pub(super) fn parse_osu_typed(text: &str) -> String {
    match parse_osu(text) {
        Ok(beatmap) => to_json(&Beatmap::from(&beatmap)),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_import_osu_typed(request: PathRequest) -> String {
    match osb_runtime::mapset::parse_osu_file(&request.path) {
        Ok(beatmap) => to_json(&Beatmap::from(&beatmap)),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_import_osu_op(value: &Value) -> String {
    match parse_request::<PathRequest>(value) {
        Ok(request) => io_import_osu_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn io_import_osb_typed(request: ImportOsbRequest) -> String {
    let options = osb_runtime::storyboarding::ImportOsbOptions {
        detect_loops: request.detect_loops.unwrap_or(true),
    };
    match osb_runtime::storyboarding::import_osb_file_with_options(&request.path, &options) {
        Ok(storyboard) => to_json(&osb_api::Storyboard::from(&storyboard)),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_import_osb_op(value: &Value) -> String {
    match parse_request::<ImportOsbRequest>(value) {
        Ok(request) => io_import_osb_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn parse_osb_op(value: &Value) -> String {
    match parse_request::<TextRequest>(value) {
        Ok(request) => parse_osb_typed(&request.text),
        Err(error) => error_json(&error),
    }
}

pub(super) fn parse_osb_typed(text: &str) -> String {
    let mut storyboard = Storyboard::new();
    osb_runtime::storyboarding::import_osb_raw(&mut storyboard, text);
    to_json(&ParseOsbResult {
        layer_count: storyboard.layer_count(),
        sprite_count: storyboard.sprite_count(),
    })
}

pub(super) fn parse_storyboard_op(value: &Value) -> String {
    match parse_request::<ParseStoryboardRequest>(value) {
        Ok(request) => {
            parse_storyboard_typed_with_options(&request.text, request.detect_loops.unwrap_or(true))
        }
        Err(error) => error_json(&error),
    }
}

pub(super) fn parse_storyboard_typed_with_options(text: &str, detect_loops: bool) -> String {
    let mut storyboard = Storyboard::new();
    osb_runtime::storyboarding::import_osb_with_options(
        &mut storyboard,
        text,
        &osb_runtime::storyboarding::ImportOsbOptions { detect_loops },
    );
    to_json(&osb_api::Storyboard::from(&storyboard))
}

pub(super) fn inject_osu_events_typed(request: osb_api::InjectOsuEventsRequest) -> String {
    let export = request
        .export_settings
        .as_ref()
        .map(|settings| settings.to_runtime())
        .unwrap_or_default();
    let storyboard = request.storyboard.to_runtime();
    let layers = (!request.layers.is_empty()).then_some(request.layers.as_slice());
    let lines = osb_runtime::optimize::export_osu_events(&storyboard, &export, layers);
    to_json(&StringResult {
        value: osb_runtime::optimize::inject_osu_events(&request.osu, &lines),
    })
}

pub(super) fn inject_osu_events_op(value: &Value) -> String {
    match parse_request::<osb_api::InjectOsuEventsRequest>(value) {
        Ok(request) => inject_osu_events_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn export_osu_typed(request: ExportOsuRequest) -> String {
    let runtime = request.beatmap.to_runtime();
    to_json(&ExportOsuResult {
        text: osb_runtime::mapset::export_osu(&runtime),
    })
}

pub(super) fn export_osu_op(value: &Value) -> String {
    match parse_request::<ExportOsuRequest>(value) {
        Ok(request) => export_osu_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn import_osz_typed(request: OszImportRequest) -> String {
    match osb_runtime::mapset::import_osz(&request.path, &request.output_dir) {
        Ok(manifest) => to_json(&manifest),
        Err(error) => error_json(&error),
    }
}

pub(super) fn import_osz_op(value: &Value) -> String {
    match parse_request::<OszImportRequest>(value) {
        Ok(request) => import_osz_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn export_osz_typed(request: OszExportRequest) -> String {
    match osb_runtime::mapset::export_osz(&request.output, &request.files) {
        Ok(manifest) => to_json(&manifest),
        Err(error) => error_json(&error),
    }
}

pub(super) fn export_osz_op(value: &Value) -> String {
    match parse_request::<OszExportRequest>(value) {
        Ok(request) => export_osz_typed(request),
        Err(error) => error_json(&error),
    }
}
