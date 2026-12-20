//! The media library wire types: media metadata, frame extraction/encoding and
//! audio selection. Media crosses the bridge by file path and is processed by
//! the `ffmpeg`/`ffprobe` binaries.
//!
//! These live here - the media library is the source of truth - and the wire
//! contract (`osb-api`) re-exports them.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

/// A video codec supported by the media encoder.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum VideoCodec {
    /// H.264 via `libx264` (the default).
    #[serde(rename = "libx264")]
    Libx264,
    /// H.265/HEVC via `libx265`.
    #[serde(rename = "libx265")]
    Libx265,
    /// VP8 via `libvpx`.
    #[serde(rename = "libvpx")]
    Libvpx,
    /// VP9 via `libvpx-vp9`.
    #[serde(rename = "libvpx-vp9")]
    LibvpxVp9,
    /// AV1 via `libaom-av1`.
    #[serde(rename = "libaom-av1")]
    LibaomAv1,
    /// H.264 via the NVIDIA NVENC encoder.
    #[serde(rename = "h264_nvenc")]
    H264Nvenc,
    /// H.265/HEVC via the NVIDIA NVENC encoder.
    #[serde(rename = "hevc_nvenc")]
    HevcNvenc,
    /// AV1 via the NVIDIA NVENC encoder.
    #[serde(rename = "av1_nvenc")]
    Av1Nvenc,
    /// H.264 via Intel Quick Sync.
    #[serde(rename = "h264_qsv")]
    H264Qsv,
    /// H.265/HEVC via Intel Quick Sync.
    #[serde(rename = "hevc_qsv")]
    HevcQsv,
    /// H.264 via AMD AMF.
    #[serde(rename = "h264_amf")]
    H264Amf,
    /// H.265/HEVC via AMD AMF.
    #[serde(rename = "hevc_amf")]
    HevcAmf,
    /// MPEG-4 Part 2.
    #[serde(rename = "mpeg4")]
    Mpeg4,
    /// Apple ProRes via `prores_ks`.
    #[serde(rename = "prores_ks")]
    ProResKs,
    /// Animated GIF.
    #[serde(rename = "gif")]
    Gif,
}

impl VideoCodec {
    /// The WebCodecs/Mediabunny codec family, when the browser can encode it.
    pub fn web(self) -> Option<&'static str> {
        match self {
            VideoCodec::Libx264
            | VideoCodec::H264Nvenc
            | VideoCodec::H264Qsv
            | VideoCodec::H264Amf => Some("avc"),
            VideoCodec::Libx265
            | VideoCodec::HevcNvenc
            | VideoCodec::HevcQsv
            | VideoCodec::HevcAmf => Some("hevc"),
            VideoCodec::Libvpx => Some("vp8"),
            VideoCodec::LibvpxVp9 => Some("vp9"),
            VideoCodec::LibaomAv1 | VideoCodec::Av1Nvenc => Some("av1"),
            VideoCodec::ProResKs => Some("prores"),
            VideoCodec::Mpeg4 | VideoCodec::Gif => None,
        }
    }

    /// The ffmpeg codec name.
    pub fn as_str(self) -> &'static str {
        match self {
            VideoCodec::Libx264 => "libx264",
            VideoCodec::Libx265 => "libx265",
            VideoCodec::Libvpx => "libvpx",
            VideoCodec::LibvpxVp9 => "libvpx-vp9",
            VideoCodec::LibaomAv1 => "libaom-av1",
            VideoCodec::H264Nvenc => "h264_nvenc",
            VideoCodec::HevcNvenc => "hevc_nvenc",
            VideoCodec::Av1Nvenc => "av1_nvenc",
            VideoCodec::H264Qsv => "h264_qsv",
            VideoCodec::HevcQsv => "hevc_qsv",
            VideoCodec::H264Amf => "h264_amf",
            VideoCodec::HevcAmf => "hevc_amf",
            VideoCodec::Mpeg4 => "mpeg4",
            VideoCodec::ProResKs => "prores_ks",
            VideoCodec::Gif => "gif",
        }
    }
}

/// A pixel format accepted by the ffmpeg frame/video pipeline.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum PixelFormat {
    /// 8-bit planar YUV 4:2:0 (the standard video default).
    #[serde(rename = "yuv420p")]
    Yuv420p,
    /// 8-bit planar YUV 4:2:2.
    #[serde(rename = "yuv422p")]
    Yuv422p,
    /// 8-bit planar YUV 4:4:4.
    #[serde(rename = "yuv444p")]
    Yuv444p,
    /// 10-bit planar YUV 4:2:0.
    #[serde(rename = "yuv420p10le")]
    Yuv420p10le,
    /// 10-bit planar YUV 4:2:2.
    #[serde(rename = "yuv422p10le")]
    Yuv422p10le,
    /// 10-bit planar YUV 4:4:4.
    #[serde(rename = "yuv444p10le")]
    Yuv444p10le,
    /// 8-bit semi-planar YUV 4:2:0.
    #[serde(rename = "nv12")]
    Nv12,
    /// 8-bit packed RGB.
    #[serde(rename = "rgb24")]
    Rgb24,
    /// 8-bit packed RGBA.
    #[serde(rename = "rgba")]
    Rgba,
    /// 8-bit packed BGRA.
    #[serde(rename = "bgra")]
    Bgra,
    /// 8-bit grayscale.
    #[serde(rename = "gray")]
    Gray,
    /// 16-bit grayscale.
    #[serde(rename = "gray16le")]
    Gray16le,
    /// PNG pixel format for frame extraction.
    #[serde(rename = "png")]
    Png,
}

impl PixelFormat {
    /// The ffmpeg pixel-format name.
    pub fn as_str(self) -> &'static str {
        match self {
            PixelFormat::Yuv420p => "yuv420p",
            PixelFormat::Yuv422p => "yuv422p",
            PixelFormat::Yuv444p => "yuv444p",
            PixelFormat::Yuv420p10le => "yuv420p10le",
            PixelFormat::Yuv422p10le => "yuv422p10le",
            PixelFormat::Yuv444p10le => "yuv444p10le",
            PixelFormat::Nv12 => "nv12",
            PixelFormat::Rgb24 => "rgb24",
            PixelFormat::Rgba => "rgba",
            PixelFormat::Bgra => "bgra",
            PixelFormat::Gray => "gray",
            PixelFormat::Gray16le => "gray16le",
            PixelFormat::Png => "png",
        }
    }
}

/// Media metadata.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MediaInfo {
    /// The duration in seconds (`0` when unknown).
    pub duration: f64,
    /// The video width in pixels (`0` for audio-only).
    pub width: u32,
    /// The video height in pixels (`0` for audio-only).
    pub height: u32,
    /// The container/format name.
    pub format: String,
    /// The video codec name, when present.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub video_codec: Option<String>,
    /// The audio codec name, when present.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub audio_codec: Option<String>,
}

/// A frame-extraction request (video -> image sequence).
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ExtractFramesRequest {
    /// The input media path.
    pub input: String,
    /// The directory to write frames into.
    pub output_dir: String,
    /// The sampling rate (frames per second); defaults to the source rate.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fps: Option<f64>,
    /// The start time in seconds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The end time in seconds (exclusive).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The output pixel format (default `png` for frames).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pixel_format: Option<PixelFormat>,
    /// The maximum number of frames to extract.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<u32>,
    /// Scale frames to this width.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub width: Option<u32>,
    /// Scale frames to this height.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub height: Option<u32>,
    /// The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffmpeg_path: Option<String>,
}

/// The result of a frame extraction.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct FrameResult {
    /// The number of frames written.
    pub count: u32,
    /// The directory the frames were written into.
    pub output_dir: String,
    /// The frame filename pattern (`frame_%04d.png`).
    pub pattern: String,
}

/// An image-sequence encoding request (frames -> video).
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EncodeVideoRequest {
    /// The input filename pattern (e.g. `frames/frame_%04d.png`).
    pub input_pattern: String,
    /// The output video path.
    pub output: String,
    /// The frame rate.
    pub fps: f64,
    /// The video codec (default `libx264`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub codec: Option<VideoCodec>,
    /// The constant-rate-factor quality (`0`-`51`; lower is better).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub crf: Option<u32>,
    /// The output pixel format (default `yuv420p`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pixel_format: Option<PixelFormat>,
    /// The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffmpeg_path: Option<String>,
    /// The `ffprobe` executable for this call (default: `Media.setTools`, then next to
    /// `ffmpeg`, then `PATH`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffprobe_path: Option<String>,
}

/// A storyboard-to-video export request.
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct StoryboardVideoRequest {
    /// The `.osb` storyboard text.
    pub text: String,
    /// The directory textures are resolved against.
    pub resource_dir: String,
    /// The output video path.
    pub output: String,
    /// An optional audio track to mux.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub audio_path: Option<String>,
    /// The output width in pixels.
    pub width: u32,
    /// The output height in pixels.
    pub height: u32,
    /// The storyboard playfield width (default `640`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resolution_x: Option<f64>,
    /// The storyboard playfield height (default `480`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resolution_y: Option<f64>,
    /// The frame rate (default `60`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fps: Option<f64>,
    /// The start time in seconds (default: the first command's start time, clamped to `0`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The end time in seconds (default: the last command's end time, even past the soundtrack).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The output pixel format (default `yuv420p`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pixel_format: Option<PixelFormat>,
    /// The constant-rate-factor quality (`0`-`51`; lower is better). In the
    /// browser it is the encoder's quantizer.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub crf: Option<u32>,
    /// The video codec. Default: `libx264` (H.264), or `libvpx-vp9` for `.webm`.
    /// The container follows the output's extension (`.mp4`, `.mov`, `.webm`,
    /// `.mkv`, ...). In the browser the codec maps to its WebCodecs family (H.264,
    /// HEVC, VP8, VP9, AV1 or ProRes).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub codec: Option<VideoCodec>,
    /// The video bitrate in kbit/s (unset: quality-based, from `crf`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub video_bitrate: Option<u32>,
    /// The encoder speed/size trade-off (ffmpeg `-preset`; native only).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub preset: Option<VideoPreset>,
    /// The audio codec. Default: `aac`, or `opus` for `.webm` and `.mkv`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub audio_codec: Option<AudioCodec>,
    /// The audio bitrate in kbit/s (unset: the encoder's default).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub audio_bitrate: Option<u32>,
    /// The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffmpeg_path: Option<String>,
    /// The `ffprobe` executable for this call (default: `Media.setTools`, then next to
    /// `ffmpeg`, then `PATH`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffprobe_path: Option<String>,
}

/// An audio-extraction request (media -> audio file).
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
pub struct ExtractAudioRequest {
    /// The input media path.
    pub input: String,
    /// The output audio path (its extension selects the format).
    pub output: String,
    /// The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).
    #[serde(
        default,
        rename = "ffmpegPath",
        skip_serializing_if = "Option::is_none"
    )]
    pub ffmpeg_path: Option<String>,
}

/// A media probe request (`Media.info`).
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MediaInfoRequest {
    /// The media file to read.
    pub path: String,
    /// The `ffprobe` executable for this call (default: `Media.setTools`, then next to
    /// `ffmpeg`, then `PATH`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffprobe_path: Option<String>,
}

/// An audio codec for an exported video's soundtrack.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum AudioCodec {
    /// AAC (MP4/MOV default).
    #[serde(rename = "aac")]
    Aac,
    /// Opus (WebM/MKV default).
    #[serde(rename = "opus")]
    Opus,
    /// MP3.
    #[serde(rename = "mp3")]
    Mp3,
    /// FLAC (lossless).
    #[serde(rename = "flac")]
    Flac,
    /// Uncompressed 16-bit PCM.
    #[serde(rename = "pcm")]
    Pcm,
}

impl AudioCodec {
    /// The ffmpeg encoder name.
    pub fn ffmpeg(self) -> &'static str {
        match self {
            AudioCodec::Aac => "aac",
            AudioCodec::Opus => "libopus",
            AudioCodec::Mp3 => "libmp3lame",
            AudioCodec::Flac => "flac",
            AudioCodec::Pcm => "pcm_s16le",
        }
    }

    /// The WebCodecs/Mediabunny codec name.
    pub fn web(self) -> &'static str {
        match self {
            AudioCodec::Aac => "aac",
            AudioCodec::Opus => "opus",
            AudioCodec::Mp3 => "mp3",
            AudioCodec::Flac => "flac",
            AudioCodec::Pcm => "pcm-s16",
        }
    }
}

/// An encoder speed preset: faster encodes give bigger files at the same quality.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "lowercase")]
pub enum VideoPreset {
    Ultrafast,
    Superfast,
    Veryfast,
    Faster,
    Fast,
    Medium,
    Slow,
    Slower,
    Veryslow,
}

impl VideoPreset {
    /// The ffmpeg `-preset` value.
    pub fn as_str(self) -> &'static str {
        match self {
            VideoPreset::Ultrafast => "ultrafast",
            VideoPreset::Superfast => "superfast",
            VideoPreset::Veryfast => "veryfast",
            VideoPreset::Faster => "faster",
            VideoPreset::Fast => "fast",
            VideoPreset::Medium => "medium",
            VideoPreset::Slow => "slow",
            VideoPreset::Slower => "slower",
            VideoPreset::Veryslow => "veryslow",
        }
    }
}
