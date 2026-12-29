//! Media library.
//!
//! Probes media, extracts frames (video -> image sequence), encodes frames
//! (image sequence -> video) and extracts audio, by running the `ffmpeg`/
//! `ffprobe` executables installed on the machine ([`tools`] finds them).
//!
//! WASM uses the same pure-Rust media codecs and renderer; there the
//! storyboard frames are rendered with [`StoryboardFrames`], the runtime op
//! encodes/muxes them directly, and an explicit Node ffmpeg host is only an
//! opt-in fallback for unsupported combinations.

mod encode;
mod frames;
mod hitsounds;
mod hwenc;
mod mods;
mod native_audio;
mod native_frames;
mod native_video;
mod prefetch;
mod probe;
mod segments;
mod thumbnail;
pub mod tools;
pub mod types;
mod video;

use osb_api::media::{
    EncodeVideoRequest, ExtractAudioRequest, ExtractFramesRequest, FrameResult, MediaInfo,
    MediaInfoRequest, PixelFormat, StoryboardVideoRequest, VideoCodec,
};

pub use frames::{export_storyboard_frames, export_storyboard_gif};
pub use probe::{audio_probe_path, probe_bytes, probe_path, AudioProbeInfo};
pub use tools::{reset_tools, resolved, set_tools, FFMPEG_DOWNLOAD};
pub use types::WebVideoSettings;
pub use video::{export_storyboard_video, StoryboardFrames};

use std::path::Path;
use std::process::Command;

/// Extension of a path using both Windows and POSIX separators.
///
/// WASM targets use POSIX path parsing even when the host is Windows, so a
/// backslash path such as `D:\songs\a.mp3` would otherwise be treated as one
/// filename component. CEP on Windows passes such paths to the WASM runtime.
pub(crate) fn path_extension(path: &str) -> Option<&str> {
    let name = path.rsplit(['/', '\\']).next()?;
    let (_, extension) = name.rsplit_once('.')?;
    (!extension.is_empty()).then_some(extension)
}

/// Parent directory of a path using both Windows and POSIX separators.
pub(crate) fn parent_directory(path: &str) -> Option<&str> {
    let index = path.rfind(['/', '\\'])?;
    let parent = &path[..index];
    if parent.is_empty() || (parent.len() == 2 && parent.as_bytes().get(1) == Some(&b':')) {
        None
    } else {
        Some(parent)
    }
}

/// The error returned where no media process can be started and no native
/// codec covers an operation: use a supported format, or opt in to ffmpeg on a
/// native/Node host (`ffmpegPath` or `Media.setTools`).
pub const UNSUPPORTED_IN_WASM: &str = "this media operation needs an external ffmpeg/ffprobe process, which WASM cannot start; use a format covered by the native Rust codecs, or an explicit `ffmpegPath`/`ffprobePath` (or `Media.setTools`) on a native/Node host";

/// `Err(UNSUPPORTED_IN_WASM)` under WASM, `Ok(())` elsewhere.
pub(crate) fn require_processes() -> Result<(), String> {
    if cfg!(target_arch = "wasm32") {
        Err(UNSUPPORTED_IN_WASM.to_string())
    } else {
        Ok(())
    }
}

/// Whether `ffmpeg` and `ffprobe` can be found and run.
pub fn available() -> bool {
    let run = |path: Result<std::path::PathBuf, String>| {
        path.map(|path| tool(&path, &["-version"])).unwrap_or(false)
    };
    run(tools::ffprobe(None)) && run(tools::ffmpeg(None))
}

/// The `ffprobe` arguments that print a file's metadata as JSON.
pub fn probe_args(path: &str) -> Vec<String> {
    [
        "-v",
        "quiet",
        "-print_format",
        "json",
        "-show_format",
        "-show_streams",
        path,
    ]
    .map(str::to_string)
    .to_vec()
}

/// Reads `ffprobe`'s JSON output (from [`probe_args`]) into [`MediaInfo`].
pub fn parse_probe(json: &[u8]) -> Result<MediaInfo, String> {
    let value: serde_json::Value =
        serde_json::from_slice(json).map_err(|error| format!("ffprobe output: {error}"))?;
    Ok(parse_info(&value))
}

/// Probes a media file for its duration, dimensions and codecs.
pub fn media_info(path: &str) -> Result<MediaInfo, String> {
    probe(&MediaInfoRequest {
        path: path.to_string(),
        ffprobe_path: None,
    })
}

fn native_fallback_allowed(request: Option<&str>, configured: Option<&str>) -> bool {
    request.is_some_and(|value| !value.trim().is_empty())
        || configured.is_some_and(|value| !value.trim().is_empty())
}

/// Probes a media file with the request's `ffprobe` (`Media.info`).
///
/// Native container/codec readers are tried first; `ffprobe` is used only when the request names
/// an explicit `ffprobePath` or `Media.setTools` configured a tool and the file is a format the
/// native probe does not recognize.
pub fn probe(request: &MediaInfoRequest) -> Result<MediaInfo, String> {
    if request.ffprobe_path.is_none() {
        match probe::probe_path(&request.path) {
            Ok(info) => return Ok(info),
            Err(native_error) => {
                let configured = tools::tools();
                if !native_fallback_allowed(
                    request.ffprobe_path.as_deref(),
                    configured
                        .ffprobe
                        .as_deref()
                        .or(configured.ffmpeg.as_deref()),
                ) {
                    return Err(native_error);
                }
            }
        }
    }
    probe_with_ffprobe(request)
}

fn probe_with_ffprobe(request: &MediaInfoRequest) -> Result<MediaInfo, String> {
    let ffprobe = tools::ffprobe(request.ffprobe_path.as_deref())?;
    let output = Command::new(&ffprobe)
        .args(probe_args(&request.path))
        .output()
        .map_err(|error| format!("{}: {error}", ffprobe.display()))?;
    if !output.status.success() {
        let message = String::from_utf8_lossy(&output.stderr).trim().to_string();
        return Err(if message.is_empty() {
            format!("ffprobe could not read {}", request.path)
        } else {
            message
        });
    }
    parse_probe(&output.stdout)
}

fn parse_info(value: &serde_json::Value) -> MediaInfo {
    let duration = value["format"]["duration"]
        .as_str()
        .and_then(|text| text.parse::<f64>().ok())
        .unwrap_or(0.0);
    let format = value["format"]["format_name"]
        .as_str()
        .unwrap_or_default()
        .to_string();
    let mut info = MediaInfo {
        segments: Vec::new(),
        duration,
        width: 0,
        height: 0,
        format,
        video_codec: None,
        audio_codec: None,
    };
    if let Some(streams) = value["streams"].as_array() {
        for stream in streams {
            match stream["codec_type"].as_str() {
                Some("video") => {
                    info.width = stream["width"].as_u64().unwrap_or(0) as u32;
                    info.height = stream["height"].as_u64().unwrap_or(0) as u32;
                    info.video_codec = stream["codec_name"].as_str().map(str::to_string);
                }
                Some("audio") => {
                    info.audio_codec = stream["codec_name"].as_str().map(str::to_string);
                }
                _ => {}
            }
        }
    }
    info
}

/// Extracts frames from a video into `output_dir` as `frame_%04d.png`.
///
/// When no `ffmpegPath` is set, the native demuxers/decoders (`craft-media`/`craft-video`) extract
/// MP4/MOV, WebM/MKV, AVI and MPEG streams directly to PNG without spawning `ffmpeg`. `ffmpeg`
/// remains the fallback for unsupported containers/codecs or an explicit `ffmpegPath`.
pub fn extract_frames(request: &ExtractFramesRequest) -> Result<FrameResult, String> {
    osb_core::io::create_dir_all(&request.output_dir).map_err(|error| error.to_string())?;
    if request.ffmpeg_path.is_none() {
        match native_frames::extract(request) {
            Ok(result) => return Ok(result),
            Err(native_error) => {
                if !native_fallback_allowed(
                    request.ffmpeg_path.as_deref(),
                    tools::tools().ffmpeg.as_deref(),
                ) {
                    return Err(native_error);
                }
            }
        }
    }
    extract_frames_with_ffmpeg(request)
}

fn extract_frames_with_ffmpeg(request: &ExtractFramesRequest) -> Result<FrameResult, String> {
    let ffmpeg = tools::ffmpeg(request.ffmpeg_path.as_deref())?;
    let pattern = format!(
        "{}/frame_%04d.png",
        request.output_dir.trim_end_matches(['/', '\\'])
    );

    let mut command = Command::new(ffmpeg);
    command.args(["-y", "-v", "error"]);
    if let Some(start) = request.start {
        command.args(["-ss", &format!("{start}")]);
    }
    command.args(["-i", &request.input]);
    if let Some(end) = request.end {
        let start = request.start.unwrap_or(0.0);
        command.args(["-t", &format!("{}", (end - start).max(0.0))]);
    }
    let mut filters = Vec::new();
    if let Some(fps) = request.fps {
        filters.push(format!("fps={fps}"));
    }
    if request.width.is_some() || request.height.is_some() {
        let width = request
            .width
            .map(|w| w.to_string())
            .unwrap_or_else(|| "-2".to_string());
        let height = request
            .height
            .map(|h| h.to_string())
            .unwrap_or_else(|| "-2".to_string());
        filters.push(format!("scale={width}:{height}"));
    }
    if !filters.is_empty() {
        command.args(["-vf", &filters.join(",")]);
    }
    if let Some(pixel_format) = request.pixel_format {
        command.args(["-pix_fmt", pixel_format.as_str()]);
    }
    if let Some(count) = request.count {
        command.args(["-frames:v", &count.to_string()]);
    }
    command.args(["-start_number", "0"]);
    command.arg(&pattern);
    run(command)?;

    let count = osb_core::io::read_dir(&request.output_dir)
        .map(|entries| {
            entries
                .into_iter()
                .filter(|entry| entry.name.starts_with("frame_"))
                .count() as u32
        })
        .unwrap_or(0);
    Ok(FrameResult {
        segments: Vec::new(),
        files: Vec::new(),
        count,
        output_dir: request.output_dir.clone(),
        pattern: "frame_%04d.png".to_string(),
    })
}

/// Encodes an image sequence into a video.
///
/// When no `ffmpegPath` is set and the output container/codec/pixel format is
/// covered, the pure-Rust video encoders mux the frames directly. `ffmpeg`
/// remains the fallback for unsupported combinations or an explicit path.
pub fn encode_video(request: &EncodeVideoRequest) -> Result<MediaInfo, String> {
    if let Some(parent) = Path::new(&request.output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }
    if request.ffmpeg_path.is_none() {
        if let Ok(frames) =
            native_video::ImageSequenceFrames::open(&request.input_pattern, request.fps)
        {
            let video_request = StoryboardVideoRequest {
                output: request.output.clone(),
                width: frames.width(),
                height: frames.height(),
                fps: Some(request.fps),
                codec: request.codec,
                crf: request.crf,
                pixel_format: request.pixel_format,
                ..Default::default()
            };
            if native_video::handles(&video_request) {
                return native_video::export_frames(&video_request, &frames, None);
            }
        }
        if !native_fallback_allowed(
            request.ffmpeg_path.as_deref(),
            tools::tools().ffmpeg.as_deref(),
        ) {
            return Err(format!(
                "Media.encodeVideo: native codecs do not cover this request (codec {:?}, output {}); set `ffmpegPath` or `Media.setTools` to use ffmpeg",
                request.codec.unwrap_or(VideoCodec::Libx264),
                request.output
            ));
        }
    }
    let ffmpeg = tools::ffmpeg(request.ffmpeg_path.as_deref())?;
    let codec = request.codec.unwrap_or(VideoCodec::Libx264).as_str();
    let mut command = Command::new(ffmpeg);
    command.args([
        "-y",
        "-v",
        "error",
        "-framerate",
        &format!("{}", request.fps),
        "-i",
        &request.input_pattern,
        "-c:v",
        codec,
        "-pix_fmt",
        request
            .pixel_format
            .map(PixelFormat::as_str)
            .unwrap_or("yuv420p"),
    ]);
    if let Some(crf) = request.crf {
        command.args(["-crf", &crf.to_string()]);
    }
    command.arg(&request.output);
    run(command)?;
    probe(&MediaInfoRequest {
        path: request.output.clone(),
        ffprobe_path: request.ffprobe_path.clone(),
    })
}

/// Extracts the audio track of a media file.
///
/// When no `ffmpegPath` is set, native audio decoding and `craft-audio` encoding
/// handle the common output formats without spawning `ffmpeg`; `ffmpeg` remains
/// the fallback for unsupported containers/codecs or an explicit `ffmpegPath`.
pub fn extract_audio(request: &ExtractAudioRequest) -> Result<(), String> {
    if let Some(parent) = parent_directory(&request.output) {
        osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
    }
    if request.ffmpeg_path.is_none() {
        if let Some(format) =
            path_extension(&request.output).and_then(craft_audio::encode_format_for)
        {
            if let Ok(bytes) = osb_core::io::read(&request.input) {
                let extension = path_extension(&request.input);
                if let Ok((_info, buffer)) = craft_audio::decode(&bytes, extension) {
                    let options = craft_audio::EncodeOptions::new(format);
                    if let Ok(encoded) = craft_audio::encode(&buffer, &options) {
                        osb_core::io::write(&request.output, &encoded)
                            .map_err(|error| error.to_string())?;
                        return Ok(());
                    }
                }
            }
        }
        if !native_fallback_allowed(
            request.ffmpeg_path.as_deref(),
            tools::tools().ffmpeg.as_deref(),
        ) {
            return Err(format!(
                "Media.extractAudio: native decoding/encoding does not cover {}; set `ffmpegPath` or `Media.setTools` to use ffmpeg",
                request.input
            ));
        }
    }
    let ffmpeg = tools::ffmpeg(request.ffmpeg_path.as_deref())?;
    let mut command = Command::new(ffmpeg);
    command.args(["-y", "-v", "error", "-i", &request.input, "-vn"]);
    command.arg(&request.output);
    run(command)
}

fn run(mut command: Command) -> Result<(), String> {
    let output = command
        .output()
        .map_err(|error| format!("ffmpeg: {error}"))?;
    if output.status.success() {
        Ok(())
    } else {
        Err(String::from_utf8_lossy(&output.stderr).trim().to_string())
    }
}

fn tool(path: &Path, args: &[&str]) -> bool {
    Command::new(path)
        .args(args)
        .output()
        .map(|output| output.status.success())
        .unwrap_or(false)
}

#[cfg(test)]
mod tests;

#[cfg(test)]
mod video_tests;
