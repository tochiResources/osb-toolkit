//! Media library.
//!
//! Probes media, extracts frames (video -> image sequence), encodes frames
//! (image sequence -> video) and extracts audio, by running the `ffmpeg`/
//! `ffprobe` executables installed on the machine ([`tools`] finds them).
//!
//! WASM cannot start processes: there the storyboard frames are rendered here
//! ([`StoryboardFrames`]) and the JavaScript host encodes them (Mediabunny in
//! the browser, the system `ffmpeg` on Node).

pub mod tools;
pub mod types;
mod video;

pub use tools::{
    reset_tools, resolved, set_tools, MediaTools, ResolvedMediaTools, FFMPEG_DOWNLOAD,
};
pub use types::{
    AudioCodec, EncodeVideoRequest, ExtractAudioRequest, ExtractFramesRequest, FrameResult,
    MediaInfo, MediaInfoRequest, PixelFormat, StoryboardVideoRequest, VideoCodec, VideoPreset,
};
pub use video::{export_storyboard_video, StoryboardFrames, WebVideoSettings};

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
pub fn probe(request: &MediaInfoRequest) -> Result<MediaInfo, String> {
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
    let codec = request
        .codec
        .unwrap_or(crate::types::VideoCodec::Libx264)
        .as_str();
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
            .map(crate::types::PixelFormat::as_str)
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
mod tests {
    use super::*;

    fn work_dir() -> std::path::PathBuf {
        let directory = osb_core::io::temp_dir().join("osbtk-media-tests");
        osb_core::io::create_dir_all(&directory).unwrap();
        directory
    }

    fn make_clip(path: &Path) {
        let status = Command::new("ffmpeg")
            .args([
                "-y",
                "-v",
                "error",
                "-f",
                "lavfi",
                "-i",
                "testsrc=duration=1:size=64x64:rate=10",
                path.to_str().unwrap(),
            ])
            .status()
            .unwrap();
        assert!(status.success(), "failed to synthesize a test clip");
    }

    #[test]
    fn probes_extracts_and_encodes() {
        if !available() {
            return;
        }
        let directory = work_dir();
        let clip = directory.join("clip.mp4");
        make_clip(&clip);

        let info = media_info(clip.to_str().unwrap()).unwrap();
        assert!(info.duration > 0.5);
        assert_eq!(info.width, 64);
        assert_eq!(info.height, 64);

        let frames_dir = directory.join("frames");
        let frames = extract_frames(&ExtractFramesRequest {
            input: clip.to_str().unwrap().to_string(),
            output_dir: frames_dir.to_str().unwrap().to_string(),
            fps: Some(5.0),
            start: None,
            end: None,
            pixel_format: None,
            count: Some(3),
            ..Default::default()
        })
        .unwrap();
        assert_eq!(frames.count, 3);

        let output = directory.join("out.mp4");
        let encoded = encode_video(&EncodeVideoRequest {
            input_pattern: format!("{}/frame_%04d.png", frames_dir.to_str().unwrap()),
            output: output.to_str().unwrap().to_string(),
            fps: 5.0,
            codec: None,
            crf: Some(28),
            ..Default::default()
        })
        .unwrap();
        assert_eq!(encoded.width, 64);
    }

    #[test]
    fn rejects_missing_files() {
        if !available() {
            return;
        }
        assert!(media_info("does-not-exist.mp4").is_err());
    }
}

#[cfg(test)]
mod video_tests {
    use super::*;

    #[test]
    fn exports_a_storyboard_to_video() {
        if !available() {
            return;
        }
        let directory = osb_core::io::temp_dir().join("osbtk-media-video");
        osb_core::io::create_dir_all(&directory).unwrap();
        image::RgbaImage::from_pixel(8, 8, image::Rgba([255, 0, 0, 255]))
            .save(directory.join("dot.png"))
            .unwrap();
        let output = directory.join("storyboard.mp4");
        let info = export_storyboard_video(&StoryboardVideoRequest {
            text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,500,1,1\n"
                .to_string(),
            resource_dir: directory.to_str().unwrap().to_string(),
            output: output.to_str().unwrap().to_string(),
            audio_path: None,
            width: 32,
            height: 32,
            fps: Some(5.0),
            end: Some(0.4),
            crf: Some(30),
            ..Default::default()
        })
        .unwrap();
        assert_eq!(info.width, 32);
        assert!(output.exists());
    }

    fn storyboard(output: &str) -> StoryboardVideoRequest {
        StoryboardVideoRequest {
            text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,0,500,1,1\n"
                .to_string(),
            output: output.to_string(),
            width: 32,
            height: 32,
            fps: Some(10.0),
            ..Default::default()
        }
    }

    #[test]
    fn builds_ffmpeg_arguments_from_the_settings() {
        let mut request = storyboard("out.webm");
        request.start = Some(0.2);
        request.end = Some(1.0);
        request.audio_path = Some("song.mp3".to_string());
        request.audio_bitrate = Some(96);
        request.crf = Some(33);
        request.preset = Some(VideoPreset::Slow);
        let frames = StoryboardFrames::new(&request).unwrap();
        assert_eq!(frames.frame_count(), 8);
        let args = frames.ffmpeg_args(&request).join(" ");
        // The soundtrack starts where the video does, in the container's codec.
        assert!(args.contains("-ss 0.2 -i song.mp3"), "{args}");
        assert!(args.contains("-c:a libopus -b:a 96k"), "{args}");
        // `.webm` defaults to VP9, which needs `-b:v 0` for constant quality.
        assert!(args.contains("-c:v libvpx-vp9"), "{args}");
        assert!(
            args.contains("-crf 33 -b:v 0 -preset slow -shortest out.webm"),
            "{args}"
        );

        let mut request = storyboard("out.mp4");
        request.codec = Some(VideoCodec::Libx265);
        request.video_bitrate = Some(2500);
        request.audio_path = Some("song.mp3".to_string());
        let args = StoryboardFrames::new(&request)
            .unwrap()
            .ffmpeg_args(&request)
            .join(" ");
        assert!(args.contains("-c:a aac"), "{args}");
        assert!(
            args.contains("-c:v libx265 -pix_fmt yuv420p -b:v 2500k"),
            "{args}"
        );
        assert!(!args.contains("-ss"), "{args}");
    }

    #[test]
    fn defaults_to_the_storyboard_command_range() {
        let request = StoryboardVideoRequest {
            text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,500,1500,1,1\n"
                .to_string(),
            output: "x.mp4".to_string(),
            width: 32,
            height: 32,
            fps: Some(10.0),
            ..Default::default()
        };
        let frames = StoryboardFrames::new(&request).unwrap();
        assert_eq!(frames.start(), 0.5);
        assert_eq!(frames.frame_count(), 10);
        let negative = StoryboardVideoRequest {
            text: "[Events]\nSprite,Foreground,Centre,\"dot.png\",320,240\n F,0,-500,500,1,1\n"
                .to_string(),
            ..request.clone()
        };
        let frames = StoryboardFrames::new(&negative).unwrap();
        assert_eq!(frames.start(), 0.0);
        assert_eq!(frames.frame_count(), 5);
        let mut clipped = request.clone();
        clipped.start = Some(0.75);
        clipped.end = Some(1.25);
        let frames = StoryboardFrames::new(&clipped).unwrap();
        assert_eq!(frames.start(), 0.75);
        assert_eq!(frames.frame_count(), 5);
    }

    #[test]
    fn maps_the_settings_for_the_browser() {
        let mut request = storyboard("clip.MP4");
        request.video_bitrate = Some(4000);
        request.audio_bitrate = Some(128);
        request.crf = Some(23);
        let settings = StoryboardFrames::new(&request)
            .unwrap()
            .web_settings(&request)
            .unwrap();
        assert_eq!(settings.container, "mp4");
        assert_eq!(settings.video_codec, "avc");
        assert_eq!(settings.audio_codec, "aac");
        assert_eq!(settings.video_bitrate, Some(4_000_000));
        assert_eq!(settings.audio_bitrate, Some(128_000));
        assert_eq!(settings.quantizer, Some(23));

        let request = storyboard("clip.webm");
        let settings = StoryboardFrames::new(&request)
            .unwrap()
            .web_settings(&request)
            .unwrap();
        assert_eq!(
            (settings.video_codec.as_str(), settings.audio_codec.as_str()),
            ("vp9", "opus")
        );

        for (output, codec) in [
            ("clip.webm", Some(VideoCodec::Libx264)),
            ("clip.mp4", Some(VideoCodec::Gif)),
            ("clip.avi", None),
        ] {
            let mut request = storyboard(output);
            request.codec = codec;
            let frames = StoryboardFrames::new(&request).unwrap();
            assert!(frames.web_settings(&request).is_err(), "{output} {codec:?}");
        }
    }

    #[test]
    fn exports_webm_with_a_trimmed_soundtrack() {
        if !available() {
            return;
        }
        let directory = osb_core::io::temp_dir().join("osbtk-media-settings");
        osb_core::io::create_dir_all(&directory).unwrap();
        image::RgbaImage::from_pixel(8, 8, image::Rgba([0, 128, 255, 255]))
            .save(directory.join("dot.png"))
            .unwrap();
        let audio = directory.join("tone.wav");
        let status = Command::new(tools::ffmpeg(None).unwrap())
            .args([
                "-y",
                "-v",
                "error",
                "-f",
                "lavfi",
                "-i",
                "sine=frequency=440:duration=2",
            ])
            .arg(&audio)
            .status()
            .unwrap();
        assert!(status.success());

        let output = directory.join("storyboard.webm");
        let mut request = storyboard(output.to_str().unwrap());
        request.resource_dir = directory.to_str().unwrap().to_string();
        request.audio_path = Some(audio.to_str().unwrap().to_string());
        request.audio_bitrate = Some(64);
        request.start = Some(0.5);
        request.end = Some(1.5);
        request.crf = Some(40);
        request.preset = Some(VideoPreset::Ultrafast);
        let info = export_storyboard_video(&request).unwrap();
        assert_eq!(info.video_codec.as_deref(), Some("vp9"));
        assert_eq!(info.audio_codec.as_deref(), Some("opus"));
        assert!((info.duration - 1.0).abs() < 0.15, "{}", info.duration);
    }

    #[test]
    fn keeps_the_video_duration_when_the_soundtrack_is_shorter() {
        if !available() {
            return;
        }
        let directory = osb_core::io::temp_dir().join("osbtk-media-short-audio");
        osb_core::io::create_dir_all(&directory).unwrap();
        let audio = directory.join("short.wav");
        let status = Command::new(tools::ffmpeg(None).unwrap())
            .args([
                "-y",
                "-v",
                "error",
                "-f",
                "lavfi",
                "-i",
                "sine=frequency=440:duration=0.5",
            ])
            .arg(&audio)
            .status()
            .unwrap();
        assert!(status.success());
        let output = directory.join("storyboard.mp4");
        let mut request = storyboard(output.to_str().unwrap());
        request.resource_dir = directory.to_str().unwrap().to_string();
        request.audio_path = Some(audio.to_str().unwrap().to_string());
        request.fps = Some(10.0);
        request.end = Some(2.0);
        request.preset = Some(VideoPreset::Ultrafast);
        let info = export_storyboard_video(&request).unwrap();
        assert!((info.duration - 2.0).abs() < 0.2, "{}", info.duration);
    }

    #[test]
    fn says_where_to_get_ffmpeg_when_it_is_missing() {
        let error = export_storyboard_video(&StoryboardVideoRequest {
            ffmpeg_path: Some("Z:/nowhere/ffmpeg.exe".to_string()),
            ..storyboard("x.mp4")
        })
        .unwrap_err();
        assert!(
            error.contains("`ffmpegPath`") && error.contains("Z:/nowhere"),
            "{error}"
        );
        let error = probe(&MediaInfoRequest {
            path: "x.mp4".to_string(),
            ffprobe_path: Some("Z:/nowhere/ffprobe".to_string()),
        })
        .unwrap_err();
        assert!(error.contains("`ffprobePath`"), "{error}");
    }
}
