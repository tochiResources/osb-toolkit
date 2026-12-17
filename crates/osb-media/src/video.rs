//! Storyboard-to-video export.
//!
//! Renders an `.osb` storyboard frame-by-frame with the runtime compositor and
//! pipes raw RGBA frames into `ffmpeg`, optionally muxing an audio track.

use std::collections::BTreeSet;
use std::io::Write;
use std::path::Path;
use std::process::{Command, Stdio};

use osb_runtime::assets::{Texture, TextureStore};
use osb_runtime::math::Vec2;
use osb_runtime::render::{render, RenderOptions};
use osb_runtime::storyboarding::{import_osb, Storyboard};

use crate::types::{MediaInfo, StoryboardVideoRequest};

/// Renders `request.text` to a video and returns its metadata.
pub fn export_storyboard_video(request: &StoryboardVideoRequest) -> Result<MediaInfo, String> {
    let mut storyboard = Storyboard::new();
    import_osb(&mut storyboard, &request.text);
    let textures = load_textures(&storyboard, &request.resource_dir);
    let width = request.width.max(1);
    let height = request.height.max(1);
    let resolution = Vec2::new(
        request.resolution_x.unwrap_or(640.0),
        request.resolution_y.unwrap_or(480.0),
    );
    let fps = request.fps.unwrap_or(60.0).max(1.0);
    let start = request.start.unwrap_or(0.0).max(0.0);
    let end = request
        .end
        .map(|end| end.max(start))
        .unwrap_or_else(|| (storyboard_duration(&storyboard) / 1000.0).max(start + 1.0 / fps));
    let frames = (((end - start) * fps).ceil() as u64).max(1);

    if let Some(parent) = Path::new(&request.output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }

    let mut command = Command::new("ffmpeg");
    command.args([
        "-y",
        "-v",
        "error",
        "-f",
        "rawvideo",
        "-pixel_format",
        "rgba",
        "-video_size",
        &format!("{width}x{height}"),
        "-framerate",
        &format!("{fps}"),
        "-i",
        "pipe:0",
    ]);
    if let Some(audio) = &request.audio_path {
        command.args(["-i", audio, "-map", "0:v:0", "-map", "1:a:0", "-c:a", "aac"]);
    }
    command.args([
        "-c:v",
        "libx264",
        "-pix_fmt",
        request
            .pixel_format
            .map(crate::types::PixelFormat::as_str)
            .unwrap_or("yuv420p"),
    ]);
    if let Some(crf) = request.crf {
        command.args(["-crf", &crf.to_string()]);
    }
    if request.audio_path.is_some() {
        command.arg("-shortest");
    }
    command.arg(&request.output);
    command.stdin(Stdio::piped()).stdout(Stdio::null());
    let mut child = command
        .spawn()
        .map_err(|error| format!("ffmpeg: {error}"))?;
    let mut stdin = child
        .stdin
        .take()
        .ok_or_else(|| "ffmpeg: no stdin".to_string())?;
    for index in 0..frames {
        let time = (start + index as f64 / fps) * 1000.0;
        let frame = render(
            &storyboard,
            resolution,
            &textures,
            RenderOptions::new(width, height, time),
        );
        stdin
            .write_all(&frame)
            .map_err(|error| format!("ffmpeg: {error}"))?;
    }
    drop(stdin);
    let status = child.wait().map_err(|error| format!("ffmpeg: {error}"))?;
    if !status.success() {
        return Err(format!("ffmpeg exited with {status}"));
    }
    crate::media_info(&request.output)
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

fn storyboard_duration(storyboard: &Storyboard) -> f64 {
    let mut end = 0.0f64;
    for layer in storyboard.layers() {
        for sprite in layer.sprites() {
            for commands in sprite.commands().values() {
                for command in commands {
                    end = end.max(command.end_time);
                }
            }
        }
    }
    end
}
