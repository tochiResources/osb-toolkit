//! Embedded video thumbnail selection and preparation.

use std::path::{Path, PathBuf};

use osb_api::media::StoryboardVideoRequest;
use osb_runtime::mapset::Beatmap;

/// A prepared thumbnail ready to embed into the video.
pub struct PreparedThumbnail {
    pub path: String,
    pub mime_type: String,
    /// A temporary file this export created and must delete.
    pub temp_path: Option<PathBuf>,
}

/// Chooses the thumbnail: an explicit path, a frame at `PreviewTime + 5s` (or
/// `thumbnailTime`) when it falls inside the video, or the beatmap background.
#[allow(clippy::too_many_arguments)]
pub fn prepare(
    request: &StoryboardVideoRequest,
    beatmap: Option<&Beatmap>,
    shift_ms: f64,
    local_start_ms: f64,
    local_end_ms: f64,
    render_frame: &mut dyn FnMut(f64, u32, u32) -> Vec<u8>,
    width: u32,
    height: u32,
) -> Result<Option<PreparedThumbnail>, String> {
    if let Some(path) = request
        .thumbnail_path
        .as_deref()
        .map(str::trim)
        .filter(|path| !path.is_empty())
    {
        let resolved = resolve_path(request, path);
        if !osb_core::io::exists(&resolved) {
            return Err(format!("thumbnail not found: {resolved}"));
        }
        return Ok(Some(PreparedThumbnail {
            mime_type: mime_type(&resolved).to_string(),
            path: resolved,
            temp_path: None,
        }));
    }

    if let Some(beatmap) = beatmap {
        let preferred_ms = request
            .thumbnail_time
            .map(|seconds| seconds * 1000.0)
            .or_else(|| {
                beatmap
                    .resolved_preview_time_ms()
                    .map(|preview| preview + 5000.0)
            });
        if let Some(preferred_ms) = preferred_ms {
            let local_ms = preferred_ms + shift_ms;
            if local_ms >= local_start_ms && local_ms <= local_end_ms {
                let pixels = render_frame(local_ms, width, height);
                if let Some(image) = image::RgbaImage::from_raw(width, height, pixels) {
                    let mut bytes = Vec::new();
                    image::DynamicImage::ImageRgba8(image)
                        .write_to(
                            &mut std::io::Cursor::new(&mut bytes),
                            image::ImageFormat::Png,
                        )
                        .map_err(|error| format!("thumbnail PNG: {error}"))?;
                    let mut temp = osb_core::io::temp_path("osbtk-thumbnail");
                    temp.set_extension("png");
                    let temp_string = temp.to_string_lossy().into_owned();
                    osb_core::io::write(&temp, &bytes)
                        .map_err(|error| format!("thumbnail: {error}"))?;
                    return Ok(Some(PreparedThumbnail {
                        path: temp_string,
                        mime_type: "image/png".to_string(),
                        temp_path: Some(temp),
                    }));
                }
            }
        }

        if let Some(background) = beatmap
            .background_path
            .as_deref()
            .map(str::trim)
            .filter(|path| !path.is_empty())
        {
            let resolved = resolve_path(request, background);
            if osb_core::io::is_file(&resolved) {
                return Ok(Some(PreparedThumbnail {
                    mime_type: mime_type(&resolved).to_string(),
                    path: resolved,
                    temp_path: None,
                }));
            }
        }
    }
    Ok(None)
}

fn resolve_path(request: &StoryboardVideoRequest, path: &str) -> String {
    let path = Path::new(path);
    if path.is_absolute() {
        return path.to_string_lossy().into_owned();
    }
    for directory in [
        request.resource_dir.trim(),
        request.mapset_path.as_deref().map(str::trim).unwrap_or(""),
    ] {
        if directory.is_empty() {
            continue;
        }
        let directory = if Path::new(directory)
            .extension()
            .is_some_and(|extension| extension.eq_ignore_ascii_case("osu"))
        {
            Path::new(directory)
                .parent()
                .map(|parent| parent.to_string_lossy().into_owned())
                .unwrap_or_else(|| directory.to_string())
        } else {
            directory.to_string()
        };
        let candidate = Path::new(&directory).join(path);
        if osb_core::io::exists(&candidate) {
            return candidate.to_string_lossy().into_owned();
        }
    }
    path.to_string_lossy().into_owned()
}

fn mime_type(path: &str) -> &'static str {
    match Path::new(path)
        .extension()
        .and_then(|extension| extension.to_str())
        .map(str::to_ascii_lowercase)
        .as_deref()
    {
        Some("png") => "image/png",
        Some("jpg" | "jpeg") => "image/jpeg",
        Some("gif") => "image/gif",
        Some("bmp") => "image/bmp",
        _ => "application/octet-stream",
    }
}
