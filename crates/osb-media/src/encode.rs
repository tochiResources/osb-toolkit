//! ffmpeg argument and browser-settings generation for storyboard exports.

use std::path::Path;

use osb_api::media::{AudioCodec, PixelFormat, StoryboardVideoRequest, VideoCodec};

use crate::types::WebVideoSettings;
use crate::video::StoryboardFrames;

impl StoryboardFrames {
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
        let has_hitsound = self.hitsound_path.is_some();
        let mut input_index = 1usize;
        let mut audio_index = None;
        if let Some(audio) = &self.audio_path {
            if !has_hitsound {
                if self.audio_start > 0.0 {
                    args.push("-ss".to_string());
                    args.push(format!("{}", self.audio_start));
                } else if self.audio_start < 0.0 {
                    args.push("-itsoffset".to_string());
                    args.push(format!("{}", -self.audio_start));
                }
            }
            audio_index = Some(input_index);
            args.push("-i".to_string());
            args.push(audio.clone());
            input_index += 1;
        }
        let mut hitsound_index = None;
        if let Some(hitsound) = &self.hitsound_path {
            hitsound_index = Some(input_index);
            args.push("-i".to_string());
            args.push(hitsound.clone());
            input_index += 1;
        }
        let mut thumb_index = None;
        if let Some(thumbnail) = &self.thumbnail_path {
            thumb_index = Some(input_index);
            args.push("-i".to_string());
            args.push(thumbnail.clone());
        }
        args.push("-map".to_string());
        args.push("0:v:0".to_string());
        if let Some(index) = thumb_index {
            args.push("-map".to_string());
            args.push(format!("{index}:v:0"));
        }
        let video_duration = self.count as f64 / self.fps;
        let has_audio = audio_index.is_some() || hitsound_index.is_some();
        match (audio_index, hitsound_index) {
            (Some(audio), Some(hitsound)) => {
                let main = if self.audio_start > 0.0 {
                    format!(
                        "[{audio}:a:0]atrim=start={},asetpts=PTS-STARTPTS,apad=whole_dur={video_duration}[main]",
                        self.audio_start
                    )
                } else if self.audio_start < 0.0 {
                    format!(
                        "[{audio}:a:0]adelay={}:all=1,apad=whole_dur={video_duration}[main]",
                        (-self.audio_start * 1000.0).round() as i64
                    )
                } else {
                    format!("[{audio}:a:0]apad=whole_dur={video_duration}[main]")
                };
                let graph = format!(
                    "{main};[{hitsound}:a:0]volume=1[hit];[main][hit]amix=inputs=2:duration=longest:dropout_transition=0:normalize=0,atrim=duration={video_duration}[aout]"
                );
                args.push("-filter_complex".to_string());
                args.push(graph);
                args.push("-map".to_string());
                args.push("[aout]".to_string());
            }
            (Some(audio), None) => {
                args.push("-map".to_string());
                args.push(format!("{audio}:a:0"));
                args.push("-af".to_string());
                args.push(format!("apad=whole_dur={video_duration}"));
            }
            (None, Some(hitsound)) => {
                args.push("-map".to_string());
                args.push(format!("{hitsound}:a:0"));
            }
            (None, None) => {}
        }
        if has_audio {
            args.push("-c:a".to_string());
            args.push(
                audio_codec(request, container.as_deref())
                    .ffmpeg()
                    .to_string(),
            );
            if let Some(kbps) = request.audio_bitrate {
                args.push("-b:a".to_string());
                args.push(format!("{kbps}k"));
            }
        }
        let codec_spec = if self.thumbnail_path.is_some() {
            "-c:v:0"
        } else {
            "-c:v"
        };
        let pix_spec = if self.thumbnail_path.is_some() {
            "-pix_fmt:v:0"
        } else {
            "-pix_fmt"
        };
        args.push(codec_spec.to_string());
        args.push(codec.as_str().to_string());
        args.push(pix_spec.to_string());
        args.push(
            request
                .pixel_format
                .map(PixelFormat::as_str)
                .unwrap_or("yuv420p")
                .to_string(),
        );
        if self.thumbnail_path.is_some() {
            args.push("-c:v:1".to_string());
            args.push("png".to_string());
            args.push("-disposition:v:1".to_string());
            args.push("attached_pic".to_string());
        }
        if let Some(crf) = request.crf {
            args.push("-crf".to_string());
            args.push(crf.to_string());
        }
        match request.video_bitrate {
            Some(kbps) => {
                args.push(if self.thumbnail_path.is_some() {
                    "-b:v:0".to_string()
                } else {
                    "-b:v".to_string()
                });
                args.push(format!("{kbps}k"));
            }
            None if request.crf.is_some()
                && matches!(codec, VideoCodec::Libvpx | VideoCodec::LibvpxVp9) =>
            {
                args.push(if self.thumbnail_path.is_some() {
                    "-b:v:0".to_string()
                } else {
                    "-b:v".to_string()
                });
                args.push("0".to_string());
            }
            None => {}
        }
        if let Some(preset) = request.preset {
            args.push("-preset".to_string());
            args.push(preset.as_str().to_string());
        }
        if let Some(metadata) = &self.metadata {
            for (key, value) in metadata.ffmpeg_tags() {
                args.push("-metadata".to_string());
                args.push(format!("{key}={value}"));
            }
        }
        if has_audio {
            args.push("-shortest".to_string());
        }
        args.push(request.output.clone());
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
            audio_path: self.audio_path.clone(),
            start: self.start,
            audio_start: self.audio_start,
            metadata: self.metadata.clone(),
            thumbnail_path: self.thumbnail_path.clone(),
            thumbnail_mime_type: self.thumbnail_mime_type.clone(),
            hitsound_path: self.hitsound_path.clone(),
        })
    }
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
