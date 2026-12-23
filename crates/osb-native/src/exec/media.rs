#[allow(unused_imports)]
use super::*;

pub(super) fn image_info_op(value: &Value) -> String {
    let request: PathRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_image::image_info(&request.path) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

pub(super) fn image_process_op(value: &Value) -> String {
    let request: ImageProcessRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_image::process(&request.path, &request.output, &request.options) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

pub(super) fn render_shapes_op(value: &Value) -> String {
    let request: RenderShapesRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_image_gen::render(&request) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

pub(super) fn pack_atlas_op(value: &Value) -> String {
    let request: osb_api::AtlasRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_image_gen::pack_atlas(&request) {
        Ok(result) => to_json(&result),
        Err(error) => error_json(&error),
    }
}

pub(super) fn media_info_op(value: &Value) -> String {
    let request: osb_api::MediaInfoRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_media::probe(&request) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

pub(super) fn media_tools_op() -> String {
    to_json(&osb_media::tools::tools())
}

pub(super) fn media_find_tools_op() -> String {
    to_json(&osb_media::resolved())
}

pub(super) fn media_set_tools_op(value: &Value) -> String {
    let request: osb_api::MediaSetToolsRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_media::set_tools(osb_api::MediaTools {
        ffmpeg: request.ffmpeg,
        ffprobe: request.ffprobe,
    }) {
        Ok(tools) => to_json(&tools),
        Err(error) => error_json(&error),
    }
}

pub(super) fn media_reset_tools_op() -> String {
    osb_media::reset_tools();
    to_json(&osb_media::tools::tools())
}

pub(super) fn media_gpu_adapters_op() -> String {
    to_json(&MediaGpuAdaptersResult {
        adapters: osb_runtime::processing::gpu_adapters()
            .into_iter()
            .map(|adapter| MediaGpuAdapter {
                index: adapter.index,
                name: adapter.name,
                backend: adapter.backend,
                device_type: adapter.device_type,
                is_software: adapter.is_software,
            })
            .collect(),
    })
}

pub(super) fn extract_frames_op(value: &Value) -> String {
    let request: ExtractFramesRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_media::extract_frames(&request) {
        Ok(result) => to_json(&result),
        Err(error) => error_json(&error),
    }
}

pub(super) fn encode_video_op(value: &Value) -> String {
    let request: EncodeVideoRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_media::encode_video(&request) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

pub(super) fn extract_audio_op(value: &Value) -> String {
    let request: ExtractAudioRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_media::extract_audio(&request) {
        Ok(()) => to_json(&OkResult { ok: true }),
        Err(error) => error_json(&error),
    }
}

pub(super) fn export_storyboard_op(value: &Value) -> String {
    let request: StoryboardVideoRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_media::export_storyboard_video(&request) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

pub(super) fn export_storyboard_gif_op(value: &Value) -> String {
    let request: StoryboardVideoRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_media::export_storyboard_gif(&request) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

pub(super) fn export_storyboard_frames_op(value: &Value) -> String {
    let request: StoryboardVideoRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_media::export_storyboard_frames(&request) {
        Ok(result) => to_json(&result),
        Err(error) => error_json(&error),
    }
}

/// Parse a `Command.create*` request and build its command.
pub(super) fn command_factory<T: serde::de::DeserializeOwned>(
    value: &Value,
    build: impl FnOnce(T) -> osb_api::StoryboardCommand,
) -> String {
    match serde_json::from_value::<T>(value.clone()) {
        Ok(request) => serde_json::to_string(&build(request)).unwrap_or_default(),
        Err(error) => {
            serde_json::json!({ "error": format!("invalid command request: {error}") }).to_string()
        }
    }
}

/// Parse an `Image.<effect>` request, apply the one effect and write the result.
pub(super) fn image_effect_op<T: serde::de::DeserializeOwned>(
    value: &Value,
    options: impl FnOnce(T) -> (String, String, osb_image::ImageOptions),
) -> String {
    let request: T = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let (path, output, options) = options(request);
    match osb_image::process(&path, &output, &options) {
        Ok(info) => to_json(&info),
        Err(error) => error_json(&error),
    }
}

/// Validate a value-factory request and return it with its defaults filled in.
pub(super) fn echo_value<T: serde::de::DeserializeOwned + serde::Serialize>(
    value: &Value,
) -> String {
    match parse_request::<T>(value) {
        Ok(request) => to_json(&request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn text_measure_op(value: &Value) -> String {
    let request: osb_api::TextMeasureRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_image_gen::text::load_font(&request.style.font) {
        Ok(font) => to_json(&osb_image_gen::text::measure(
            &font,
            &request.text,
            &request.style,
        )),
        Err(error) => error_json(&error),
    }
}

pub(super) fn text_render_op(value: &Value) -> String {
    let request: osb_api::TextRenderRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_image_gen::text::render(&request.text, &request.style, &request.output) {
        Ok(image) => to_json(&image),
        Err(error) => error_json(&error),
    }
}

pub(super) fn text_render_units_op(value: &Value) -> String {
    let request: osb_api::TextUnitsRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match osb_image_gen::text::render_units(&request) {
        Ok(result) => to_json(&result),
        Err(error) => error_json(&error),
    }
}
