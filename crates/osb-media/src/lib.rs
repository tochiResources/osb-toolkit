//! Media library.
//!
//! Probes media, extracts frames (video -> image sequence), encodes frames
//! (image sequence -> video) and extracts audio, by running the `ffmpeg`/
//! `ffprobe` executables installed on the machine ([`tools`] finds them).
//!
//! WASM cannot start processes: there the storyboard frames are rendered here
//! ([`StoryboardFrames`]) and the JavaScript host encodes them (Mediabunny in
//! the browser, the system `ffmpeg` on Node).

mod encode;
mod frames;
mod hitsounds;
mod mods;
mod native_audio;
mod native_video;
mod probe;
mod thumbnail;
pub mod tools;
pub mod types;
mod video;

use osb_api::media::{
    EncodeVideoRequest, ExtractAudioRequest, ExtractFramesRequest, FrameResult, MediaInfo,
    MediaInfoRequest, PixelFormat, VideoCodec,
};

pub use frames::{export_storyboard_frames, export_storyboard_gif};
pub use probe::{probe_bytes, probe_path};
pub use tools::{reset_tools, resolved, set_tools, FFMPEG_DOWNLOAD};
pub use types::WebVideoSettings;
pub use video::{export_storyboard_video, StoryboardFrames};

use std::path::Path;
use std::process::Command;

/// The error every media operation returns where no process can be started
/// (WASM): they all run the `ffmpeg`/`ffprobe` executables.
pub const UNSUPPORTED_IN_WASM: &str = "media operations run the ffmpeg/ffprobe executables, which WASM cannot start; use a native SDK (with ffmpeg installed) or the JavaScript SDK, whose `Media.exportStoryboardVideo` and `Media.info` encode with Mediabunny in the browser and the system ffmpeg on Node";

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

/// Probes a media file with the request's `ffprobe` (`Media.info`).
///
/// Native container/codec readers are tried first; `ffprobe` is used only when the request names
/// an explicit `ffprobePath` or the file is a format the native probe does not recognize.
pub fn probe(request: &MediaInfoRequest) -> Result<MediaInfo, String> {
    if request.ffprobe_path.is_none() {
        match probe::probe_path(&request.path) {
            Ok(info) => return Ok(info),
            Err(native_error) => {
                if tools::ffprobe(None).is_err() {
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
pub fn extract_frames(request: &ExtractFramesRequest) -> Result<FrameResult, String> {
    osb_core::io::create_dir_all(&request.output_dir).map_err(|error| error.to_string())?;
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
        count,
        output_dir: request.output_dir.clone(),
        pattern: "frame_%04d.png".to_string(),
    })
}

/// Encodes an image sequence into a video.
pub fn encode_video(request: &EncodeVideoRequest) -> Result<MediaInfo, String> {
    if let Some(parent) = Path::new(&request.output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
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
pub fn extract_audio(request: &ExtractAudioRequest) -> Result<(), String> {
    if let Some(parent) = Path::new(&request.output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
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
