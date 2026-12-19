#[allow(unused_imports)]
use super::*;

pub(super) fn parse_osu_op(value: &Value) -> String {
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("Parsing.parseOsu requires `text`");
    };
    match parse_osu(text) {
        Ok(beatmap) => to_json(&Beatmap::from(&beatmap)),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_import_osu_op(value: &Value) -> String {
    let request: PathRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_runtime::mapset::parse_osu_file(&request.path) {
        Ok(beatmap) => to_json(&Beatmap::from(&beatmap)),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn io_import_osb_op(value: &Value) -> String {
    let request: PathRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_runtime::storyboarding::import_osb_file(&request.path) {
        Ok(storyboard) => to_json(&osb_api::Storyboard::from(&storyboard)),
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn parse_osb_op(value: &Value) -> String {
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("Parsing.parseOsb requires `text`");
    };
    let mut storyboard = Storyboard::new();
    osb_runtime::storyboarding::import_osb(&mut storyboard, text);
    to_json(&ParseOsbResult {
        layer_count: storyboard.layer_count(),
        sprite_count: storyboard.sprite_count(),
    })
}

pub(super) fn parse_storyboard_op(value: &Value) -> String {
    let Some(text) = value.get("text").and_then(Value::as_str) else {
        return error_json("Parsing.parseStoryboard requires `text`");
    };
    let mut storyboard = Storyboard::new();
    osb_runtime::storyboarding::import_osb(&mut storyboard, text);
    to_json(&osb_api::Storyboard::from(&storyboard))
}

pub(super) fn inject_osu_events_op(value: &Value) -> String {
    let request: osb_api::InjectOsuEventsRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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

pub(super) fn export_osu_op(value: &Value) -> String {
    let request: ExportOsuRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let runtime = request.beatmap.to_runtime();
    to_json(&ExportOsuResult {
        text: osb_runtime::mapset::export_osu(&runtime),
    })
}

pub(super) fn import_osz_op(value: &Value) -> String {
    let request: OszImportRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_runtime::mapset::import_osz(&request.path, &request.output_dir) {
        Ok(manifest) => to_json(&manifest),
        Err(error) => error_json(&error),
    }
}

pub(super) fn export_osz_op(value: &Value) -> String {
    let request: OszExportRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_runtime::mapset::export_osz(&request.output, &request.files) {
        Ok(manifest) => to_json(&manifest),
        Err(error) => error_json(&error),
    }
}
