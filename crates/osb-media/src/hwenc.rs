//! ffmpeg hardware video encoders (NVENC, AMF, Quick Sync).
//!
//! When a storyboard export names no codec, hardware acceleration is on and an
//! ffmpeg is available, the export uses the first H.264 hardware encoder that
//! ffmpeg can actually open on this machine, instead of the CPU encoder. Being
//! listed by `ffmpeg -encoders` is not enough (NVENC is compiled into most
//! builds, with or without an NVIDIA GPU), so each candidate encodes one frame.

use std::collections::HashMap;
use std::path::{Path, PathBuf};
use std::process::{Command, Stdio};
use std::sync::{LazyLock, Mutex};

use osb_api::media::{StoryboardVideoRequest, VideoCodec};
use osb_runtime::processing::ProcessingBackend;

/// The H.264 hardware encoders tried, in order.
const CANDIDATES: [VideoCodec; 3] = [
    VideoCodec::H264Nvenc,
    VideoCodec::H264Amf,
    VideoCodec::H264Qsv,
];

/// Probe results per ffmpeg executable, so each is probed once per process.
static PROBED: LazyLock<Mutex<HashMap<PathBuf, Option<VideoCodec>>>> =
    LazyLock::new(|| Mutex::new(HashMap::new()));

/// Whether `codec` is one of ffmpeg's hardware encoders.
pub(crate) fn is_hardware(codec: VideoCodec) -> bool {
    matches!(
        codec,
        VideoCodec::H264Nvenc
            | VideoCodec::HevcNvenc
            | VideoCodec::Av1Nvenc
            | VideoCodec::H264Qsv
            | VideoCodec::HevcQsv
            | VideoCodec::H264Amf
            | VideoCodec::HevcAmf
    )
}

/// The hardware encoder to use for `request` through `ffmpeg`, or `None` to keep
/// the request's own codec: it names one, hardware acceleration is off, the
/// output is not an H.264 container, or no hardware encoder works here.
pub(crate) fn auto_codec(request: &StoryboardVideoRequest, ffmpeg: &Path) -> Option<VideoCodec> {
    if request.codec.is_some() {
        return None;
    }
    let processing = request.processing_settings();
    if !processing.hardware_acceleration || processing.backend == ProcessingBackend::Cpu {
        return None;
    }
    let extension = Path::new(&request.output)
        .extension()
        .and_then(|extension| extension.to_str())
        .map(str::to_ascii_lowercase);
    if !matches!(extension.as_deref(), Some("mp4" | "mov" | "mkv")) {
        return None;
    }
    let mut probed = PROBED.lock().unwrap_or_else(|error| error.into_inner());
    *probed
        .entry(ffmpeg.to_path_buf())
        .or_insert_with(|| CANDIDATES.into_iter().find(|codec| opens(ffmpeg, *codec)))
}

/// Whether `ffmpeg` can encode one small frame with `codec`.
fn opens(ffmpeg: &Path, codec: VideoCodec) -> bool {
    Command::new(ffmpeg)
        .args([
            "-hide_banner",
            "-v",
            "error",
            "-f",
            "lavfi",
            "-i",
            "color=c=black:s=256x256:r=1",
            "-frames:v",
            "1",
            "-pix_fmt",
            "yuv420p",
            "-c:v",
            codec.as_str(),
            "-f",
            "null",
            "-",
        ])
        .stdin(Stdio::null())
        .stdout(Stdio::null())
        .stderr(Stdio::null())
        .status()
        .is_ok_and(|status| status.success())
}

/// The quality arguments standing in for `-crf` on a hardware encoder, which
/// each name constant quality differently.
pub(crate) fn quality_args(codec: VideoCodec, crf: u32) -> Vec<String> {
    let crf = crf.to_string();
    match codec {
        VideoCodec::H264Nvenc | VideoCodec::HevcNvenc | VideoCodec::Av1Nvenc => {
            vec!["-cq".into(), crf]
        }
        VideoCodec::H264Qsv | VideoCodec::HevcQsv => vec!["-global_quality".into(), crf],
        VideoCodec::H264Amf | VideoCodec::HevcAmf => vec![
            "-rc".into(),
            "cqp".into(),
            "-qp_i".into(),
            crf.clone(),
            "-qp_p".into(),
            crf,
        ],
        _ => vec!["-crf".into(), crf],
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn maps_crf_to_each_hardware_encoder() {
        assert_eq!(quality_args(VideoCodec::H264Nvenc, 23), ["-cq", "23"]);
        assert_eq!(
            quality_args(VideoCodec::H264Qsv, 23),
            ["-global_quality", "23"]
        );
        assert_eq!(
            quality_args(VideoCodec::H264Amf, 23),
            ["-rc", "cqp", "-qp_i", "23", "-qp_p", "23"]
        );
        assert_eq!(quality_args(VideoCodec::Libx264, 23), ["-crf", "23"]);
    }

    #[test]
    fn keeps_a_named_codec() {
        let request = StoryboardVideoRequest {
            output: "out.mp4".into(),
            codec: Some(VideoCodec::Libx264),
            ..StoryboardVideoRequest::default()
        };
        assert_eq!(
            auto_codec(&request, Path::new("ffmpeg-that-does-not-exist")),
            None
        );
    }

    #[test]
    fn needs_a_working_ffmpeg() {
        let request = StoryboardVideoRequest {
            output: "out.mp4".into(),
            ..StoryboardVideoRequest::default()
        };
        assert_eq!(
            auto_codec(&request, Path::new("ffmpeg-that-does-not-exist")),
            None
        );
    }
}
