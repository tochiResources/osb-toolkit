//! Storyboard-to-video export.
//!
//! Renders an `.osb` storyboard frame-by-frame with the runtime compositor and
//! pipes raw RGBA frames into `ffmpeg`, optionally muxing an audio track.

use std::collections::BTreeSet;
use std::io::Write;
use std::path::Path;
use std::process::{Command, Stdio};

use serde::{Deserialize, Serialize};

use osb_runtime::assets::{Texture, TextureStore};
use osb_runtime::math::Vec2;
use osb_runtime::render::{render, RenderOptions};
use osb_runtime::storyboarding::{import_osb, Storyboard};

use crate::types::{AudioCodec, MediaInfo, MediaInfoRequest, StoryboardVideoRequest, VideoCodec};

/// A storyboard ready to render frame by frame for a video export. Natively
/// the frames are piped into `ffmpeg`; in WASM the JavaScript host encodes them.
pub struct StoryboardFrames {
    storyboard: Storyboard,
    textures: TextureStore,
    resolution: Vec2,
    width: u32,
    height: u32,
    fps: f64,
    start: f64,
    count: u64,
}

impl StoryboardFrames {
    /// Parses the storyboard and loads its textures (through `osb_core::io`).
    pub fn new(request: &StoryboardVideoRequest) -> Result<Self, String> {
        let mut storyboard = Storyboard::new();
        import_osb(&mut storyboard, &request.text);
        let textures = load_textures(&storyboard, &request.resource_dir);
        let fps = request.fps.unwrap_or(60.0);
        if !(fps.is_finite() && fps > 0.0) {
            return Err(format!("fps must be above 0, got {fps}"));
        }
        let range = storyboard_range(&storyboard);
        let default_start = range
            .map(|(start, _)| (start / 1000.0).max(0.0))
            .unwrap_or(0.0);
        let default_end = range
            .map(|(_, end)| (end / 1000.0).max(default_start + 1.0 / fps))
            .unwrap_or(default_start + 1.0 / fps);
        let start = request.start.unwrap_or(default_start).max(0.0);
        let end = request
            .end
            .map(|end| end.max(start))
            .unwrap_or_else(|| default_end.max(start + 1.0 / fps));
        Ok(Self {
            resolution: Vec2::new(
                request.resolution_x.unwrap_or(640.0),
                request.resolution_y.unwrap_or(480.0),
            ),
            width: request.width.max(1),
            height: request.height.max(1),
            count: (((end - start) * fps).ceil() as u64).max(1),
            storyboard,
            textures,
            fps,
            start,
        })
    }

    /// The number of frames in the video.
    pub fn frame_count(&self) -> u64 {
        self.count
    }

    /// Frames per second.
    pub fn fps(&self) -> f64 {
        self.fps
    }

    /// The video's width in pixels.
    pub fn width(&self) -> u32 {
        self.width
    }

    /// The video's height in pixels.
    pub fn height(&self) -> u32 {
        self.height
    }

    /// Seconds into the storyboard the video starts at.
    pub fn start(&self) -> f64 {
        self.start
    }

    /// The `index`th frame as `width * height * 4` RGBA bytes.
    pub fn render(&self, index: u64) -> Vec<u8> {
        let time = (self.start + index as f64 / self.fps) * 1000.0;
        render(
            &self.storyboard,
            self.resolution,
            &self.textures,
            RenderOptions::new(self.width, self.height, time),
        )
    }

    /// The `ffmpeg` arguments (without the program) that read these frames as
    /// raw RGBA from stdin and write the request's video.
    pub fn ffmpeg_args(&self, request: &StoryboardVideoRequest) -> Vec<String> {
        let container = container(&request.output);
        let codec = request
            .codec
            .unwrap_or(if container.as_deref() == Some("webm") {
                VideoCodec::LibvpxVp9
            } else {
                VideoCodec::Libx264
            });
        let mut args: Vec<String> = [
            "-y",
            "-v",
            "error",
            "-f",
            "rawvideo",
            "-pixel_format",
            "rgba",
            "-video_size",
            &format!("{}x{}", self.width, self.height),
            "-framerate",
            &format!("{}", self.fps),
            "-i",
            "pipe:0",
        ]
        .map(str::to_string)
        .to_vec();
        let mut push = |values: &[&str]| args.extend(values.iter().map(|value| value.to_string()));
        if let Some(audio) = &request.audio_path {
            // The soundtrack from the same moment as the first frame.
            if self.start > 0.0 {
                push(&["-ss", &format!("{}", self.start)]);
            }
            push(&["-i", audio, "-map", "0:v:0", "-map", "1:a:0"]);
            // Pad a soundtrack shorter than the storyboard with silence so
            // `-shortest` ends at the video, not at the end of the beatmap audio.
            push(&["-af", "apad"]);
            push(&["-c:a", audio_codec(request, container.as_deref()).ffmpeg()]);
            if let Some(kbps) = request.audio_bitrate {
                push(&["-b:a", &format!("{kbps}k")]);
            }
        }
        push(&[
            "-c:v",
            codec.as_str(),
            "-pix_fmt",
            request
                .pixel_format
                .map(crate::types::PixelFormat::as_str)
                .unwrap_or("yuv420p"),
        ]);
        if let Some(crf) = request.crf {
            push(&["-crf", &crf.to_string()]);
        }
        match request.video_bitrate {
            Some(kbps) => push(&["-b:v", &format!("{kbps}k")]),
            // libvpx only honours `-crf` as constant quality without a bitrate cap.
            None if request.crf.is_some()
                && matches!(codec, VideoCodec::Libvpx | VideoCodec::LibvpxVp9) =>
            {
                push(&["-b:v", "0"])
            }
            None => {}
        }
        if let Some(preset) = request.preset {
            push(&["-preset", preset.as_str()]);
        }
        if request.audio_path.is_some() {
            push(&["-shortest"]);
        }
        push(&[&request.output]);
        args
    }

    /// The settings a browser (WebCodecs) encoder needs for the request.
    pub fn web_settings(
        &self,
        request: &StoryboardVideoRequest,
    ) -> Result<WebVideoSettings, String> {
        let container = container(&request.output)
            .filter(|container| ["mp4", "mov", "webm", "mkv"].contains(&container.as_str()))
            .ok_or_else(|| {
                format!(
                    "in the browser a video is written as .mp4, .mov, .webm or .mkv, not {}",
                    request.output
                )
            })?;
        let codec = request.codec.unwrap_or(if container == "webm" {
            VideoCodec::LibvpxVp9
        } else {
            VideoCodec::Libx264
        });
        let video_codec = codec.web().ok_or_else(|| {
            format!(
                "the browser cannot encode {}; use H.264, HEVC, VP8, VP9, AV1 or ProRes",
                codec.as_str()
            )
        })?;
        if container == "webm" && !["vp8", "vp9", "av1"].contains(&video_codec) {
            return Err(format!(
                "a .webm video holds VP8, VP9 or AV1, not {}",
                codec.as_str()
            ));
        }
        Ok(WebVideoSettings {
            output: request.output.clone(),
            video_codec: video_codec.to_string(),
            audio_codec: audio_codec(request, Some(&container)).web().to_string(),
            container,
            video_bitrate: request.video_bitrate.map(|kbps| kbps * 1000),
            audio_bitrate: request.audio_bitrate.map(|kbps| kbps * 1000),
            quantizer: request.crf,
            audio_path: request.audio_path.clone(),
            start: self.start,
        })
    }
}

/// A video export's settings, resolved for a WebCodecs (Mediabunny) encoder.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize)]
#[serde(rename_all = "camelCase")]
pub struct WebVideoSettings {
    pub output: String,
    /// `mp4`, `mov`, `webm` or `mkv`.
    pub container: String,
    /// `avc`, `hevc`, `vp8`, `vp9`, `av1` or `prores`.
    pub video_codec: String,
    /// `aac`, `opus`, `mp3`, `flac` or `pcm-s16`.
    pub audio_codec: String,
    /// Bits per second.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub video_bitrate: Option<u32>,
    /// Bits per second.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub audio_bitrate: Option<u32>,
    #[serde(skip_serializing_if = "Option::is_none")]
    pub quantizer: Option<u32>,
    #[serde(skip_serializing_if = "Option::is_none")]
    pub audio_path: Option<String>,
    /// Seconds into the storyboard (and soundtrack) the video starts at.
    pub start: f64,
}

/// The output's lower-case extension (`mp4`, `webm`, ...).
fn container(output: &str) -> Option<String> {
    Path::new(output)
        .extension()
        .map(|extension| extension.to_string_lossy().to_ascii_lowercase())
        .map(|extension| {
            if extension == "m4v" {
                "mp4".to_string()
            } else {
                extension
            }
        })
}

fn audio_codec(request: &StoryboardVideoRequest, container: Option<&str>) -> AudioCodec {
    request
        .audio_codec
        .unwrap_or(if matches!(container, Some("webm" | "mkv")) {
            AudioCodec::Opus
        } else {
            AudioCodec::Aac
        })
}

/// Renders `request.text` to a video with `ffmpeg` and returns its metadata.
pub fn export_storyboard_video(request: &StoryboardVideoRequest) -> Result<MediaInfo, String> {
    let ffmpeg = crate::tools::ffmpeg(request.ffmpeg_path.as_deref())?;
    let frames = StoryboardFrames::new(request)?;
    if let Some(parent) = Path::new(&request.output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }

    let mut child = Command::new(&ffmpeg)
        .args(frames.ffmpeg_args(request))
        .stdin(Stdio::piped())
        .stdout(Stdio::null())
        .stderr(Stdio::piped())
        .spawn()
        .map_err(|error| format!("{}: {error}", ffmpeg.display()))?;
    let mut stdin = child
        .stdin
        .take()
        .ok_or_else(|| "ffmpeg: no stdin".to_string())?;
    let mut written = Ok(());
    for index in 0..frames.frame_count() {
        if let Err(error) = stdin.write_all(&frames.render(index)) {
            // ffmpeg stopped reading: its stderr says why.
            written = Err(format!("ffmpeg: {error}"));
            break;
        }
    }
    drop(stdin);
    let output = child
        .wait_with_output()
        .map_err(|error| format!("ffmpeg: {error}"))?;
    if !output.status.success() {
        let message = String::from_utf8_lossy(&output.stderr).trim().to_string();
        return Err(if message.is_empty() {
            format!("ffmpeg exited with {}", output.status)
        } else {
            message
        });
    }
    written?;
    crate::probe(&MediaInfoRequest {
        path: request.output.clone(),
        ffprobe_path: request.ffprobe_path.clone(),
    })
}

fn load_textures(storyboard: &Storyboard, resource_dir: &str) -> TextureStore {
    let mut paths = BTreeSet::new();
    for layer in storyboard.layers() {
        for sprite in layer.sprites() {
            if !sprite.texture_path.is_empty() {
                paths.insert(sprite.texture_path.clone());
            }
        }
    }
    let mut textures = TextureStore::new();
    for path in paths {
        let candidate = Path::new(resource_dir).join(&path);
        let resolved = if osb_core::io::exists(&candidate) {
            candidate
        } else {
            Path::new(&path).to_path_buf()
        };
        if let Ok(texture) = Texture::from_png_file(&resolved) {
            textures.insert(path, texture);
        }
    }
    textures
}

/// The first command's start and the last command's end, in milliseconds.
fn storyboard_range(storyboard: &Storyboard) -> Option<(f64, f64)> {
    let mut range: Option<(f64, f64)> = None;
    for layer in storyboard.layers() {
        for sprite in layer.sprites() {
            if let Some((start, end)) = sprite.command_time_span() {
                range = Some(match range {
                    Some((first, last)) => (first.min(start), last.max(end)),
                    None => (start, end),
                });
            }
        }
    }
    range
}
