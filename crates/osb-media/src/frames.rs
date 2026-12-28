//! Animated GIF and PNG/JPEG frame-sequence export for storyboards.

use std::io::Cursor;
use std::path::Path;

use image::codecs::gif::{GifEncoder, Repeat};
use image::codecs::jpeg::JpegEncoder;
use image::codecs::png::PngEncoder;
use image::{Delay, Frame, ImageEncoder, RgbaImage};

use osb_api::media::{
    ExportedSegment, FrameImageFormat, FrameResult, MediaInfo, StoryboardVideoRequest,
};

use crate::video::StoryboardFrames;

/// Renders the storyboard to an animated GIF file and returns its metadata.
pub fn export_storyboard_gif(request: &StoryboardVideoRequest) -> Result<MediaInfo, String> {
    crate::segments::export_files(request, export_gif_segment)
}

fn export_gif_segment(
    request: &StoryboardVideoRequest,
) -> Result<(MediaInfo, ExportedSegment), String> {
    let frames = StoryboardFrames::new_without_media(request)?;
    let segment = frames.exported_segment(&request.output);
    if let Some(parent) = Path::new(&request.output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }
    let width = frames.width();
    let height = frames.height();
    let fps = frames.fps();
    let count = frames.frame_count();
    let mut bytes = Vec::new();
    {
        let mut encoder = GifEncoder::new(&mut bytes);
        encoder
            .set_repeat(Repeat::Infinite)
            .map_err(|error| format!("gif: {error}"))?;
        let delay_ms = (1000.0 / fps).max(1.0).round() as u32;
        osb_core::progress::report("encode", 0.0, Some(count as f64));
        crate::prefetch::for_each_frame(
            count,
            true,
            &|index| frames.render(index),
            |index, pixels| {
                osb_core::progress::report("encode", (index + 1) as f64, Some(count as f64));
                let Some(image) = RgbaImage::from_raw(width, height, pixels) else {
                    return Err("gif: rendered frame has the wrong size".to_string());
                };
                let frame =
                    Frame::from_parts(image, 0, 0, Delay::from_numer_denom_ms(delay_ms, 1));
                encoder
                    .encode_frame(frame)
                    .map_err(|error| format!("gif: {error}"))
            },
        )?;
    }
    osb_core::io::write(&request.output, &bytes).map_err(|error| error.to_string())?;
    let info = MediaInfo {
        duration: count as f64 / fps,
        width,
        height,
        format: "gif".to_string(),
        video_codec: Some("gif".to_string()),
        ..MediaInfo::default()
    };
    Ok((info, segment))
}

/// Renders the storyboard to a sequence of PNG or JPEG files.
///
/// With `time`/`times`, only the frames at those times are written, one file
/// each in the order given; with `segments`, each range goes into its own
/// directory.
pub fn export_storyboard_frames(request: &StoryboardVideoRequest) -> Result<FrameResult, String> {
    let times: Vec<f64> = request
        .time
        .into_iter()
        .chain(request.times.iter().flatten().copied())
        .collect();
    if request.time.is_some() || request.times.is_some() {
        if request.segments.is_some() {
            return Err("pass either `segments` or `time`/`times`, not both".to_string());
        }
        return export_frames_at(request, &times);
    }
    crate::segments::export_directories(request, export_frames_segment)
}

/// Writes the frames at `times` (seconds, on the `start`/`end` timeline).
fn export_frames_at(
    request: &StoryboardVideoRequest,
    times: &[f64],
) -> Result<FrameResult, String> {
    if times.is_empty() {
        return Err("`times` is empty: pass at least one time in seconds".to_string());
    }
    if let Some(time) = times.iter().find(|time| !time.is_finite()) {
        return Err(format!("frame times must be finite, got {time}"));
    }
    let frames = StoryboardFrames::new_without_media(request)?;
    let format = request.format.unwrap_or(FrameImageFormat::Png);
    let extension = format.extension();
    let directory = crate::segments::frames_directory(request);
    osb_core::io::create_dir_all(&directory).map_err(|error| error.to_string())?;
    let quality = request.jpeg_quality.unwrap_or(90).clamp(1, 100) as u8;
    let count = times.len();
    let mut files = Vec::with_capacity(count);
    osb_core::progress::report("render", 0.0, Some(count as f64));
    for (index, time) in times.iter().enumerate() {
        let pixels = frames.render_time(*time);
        let bytes = encode_frame(&pixels, frames.width(), frames.height(), format, quality)?;
        let path = Path::new(&directory).join(format!("frame_{index:04}.{extension}"));
        osb_core::io::write(&path, &bytes).map_err(|error| error.to_string())?;
        files.push(path.to_string_lossy().into_owned());
        osb_core::progress::report("render", (index + 1) as f64, Some(count as f64));
    }
    Ok(FrameResult {
        count: count.min(u32::MAX as usize) as u32,
        output_dir: directory,
        pattern: format!("frame_%04d.{extension}"),
        files,
        ..FrameResult::default()
    })
}

fn export_frames_segment(
    request: &StoryboardVideoRequest,
) -> Result<(FrameResult, ExportedSegment), String> {
    let frames = StoryboardFrames::new_without_media(request)?;
    let format = request.format.unwrap_or(FrameImageFormat::Png);
    let extension = format.extension();
    let directory = crate::segments::frames_directory(request);
    let segment = frames.exported_segment(&directory);
    let directory = directory.as_str();
    osb_core::io::create_dir_all(directory).map_err(|error| error.to_string())?;
    let width = frames.width();
    let height = frames.height();
    let quality = request.jpeg_quality.unwrap_or(90).clamp(1, 100) as u8;
    let count = frames.frame_count();
    osb_core::progress::report("render", 0.0, Some(count as f64));
    crate::prefetch::for_each_frame(
        count,
        true,
        &|index| frames.render(index),
        |index, pixels| {
            let bytes = encode_frame(&pixels, width, height, format, quality)?;
            let path = Path::new(directory).join(format!("frame_{index:04}.{extension}"));
            osb_core::io::write(&path, &bytes).map_err(|error| error.to_string())?;
            osb_core::progress::report("render", (index + 1) as f64, Some(count as f64));
            Ok::<(), String>(())
        },
    )?;
    let result = FrameResult {
        count: count.min(u32::MAX as u64) as u32,
        output_dir: directory.to_string(),
        pattern: format!("frame_%04d.{extension}"),
        ..FrameResult::default()
    };
    Ok((result, segment))
}

fn encode_frame(
    pixels: &[u8],
    width: u32,
    height: u32,
    format: FrameImageFormat,
    quality: u8,
) -> Result<Vec<u8>, String> {
    let Some(image) = RgbaImage::from_raw(width, height, pixels.to_vec()) else {
        return Err("frame has the wrong size".to_string());
    };
    let mut bytes = Vec::new();
    match format {
        FrameImageFormat::Png => {
            PngEncoder::new(&mut bytes)
                .write_image(
                    image.as_raw(),
                    width,
                    height,
                    image::ExtendedColorType::Rgba8,
                )
                .map_err(|error| format!("png: {error}"))?;
        }
        FrameImageFormat::Jpeg => {
            // JPEG has no alpha: composite onto black.
            let background = image::RgbImage::from_fn(width, height, |x, y| {
                let [r, g, b, a] = image.get_pixel(x, y).0;
                let alpha = a as f32 / 255.0;
                image::Rgb([
                    (r as f32 * alpha) as u8,
                    (g as f32 * alpha) as u8,
                    (b as f32 * alpha) as u8,
                ])
            });
            let mut encoder = JpegEncoder::new_with_quality(Cursor::new(&mut bytes), quality);
            encoder
                .encode(
                    background.as_raw(),
                    width,
                    height,
                    image::ExtendedColorType::Rgb8,
                )
                .map_err(|error| format!("jpeg: {error}"))?;
        }
    }
    Ok(bytes)
}
