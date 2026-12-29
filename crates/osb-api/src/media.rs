//! The media library wire types: media metadata, frame extraction/encoding,
//! audio selection and storyboard video export. Media crosses the bridge by
//! file path and is processed by the `ffmpeg`/`ffprobe` binaries.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::mapset::Beatmap;
use crate::media_options::GameplayOptions;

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
    /// The legacy browser helper's codec family name.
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
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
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
    /// One entry per exported segment when a storyboard export is given
    /// `segments`; `duration` is then their total.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub segments: Vec<ExportedSegment>,
}

/// A time range of a storyboard export (`Media.exportStoryboardVideo`,
/// `Media.exportStoryboardGIF`, `Media.exportStoryboardFrames`).
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ExportSegment {
    /// The start time in seconds, like the request's `start` (default: the
    /// request's `start`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The end time in seconds, like the request's `end` (default: the
    /// request's `end`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// This segment's video/GIF file or frame directory (default: the
    /// request's output with a `_01`, `_02`, ... suffix for files, or a
    /// `segment_01`, `segment_02`, ... subdirectory for frames).
    #[serde(
        default,
        alias = "path",
        alias = "outputPath",
        skip_serializing_if = "Option::is_none"
    )]
    pub output: Option<String>,
}

/// One segment written by a storyboard export.
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ExportedSegment {
    /// The video/GIF file or the frame directory written.
    pub output: String,
    /// The resolved start time in seconds (beatmap/audio timeline).
    pub start: f64,
    /// The resolved end time in seconds (beatmap/audio timeline).
    pub end: f64,
    /// The segment's duration in seconds.
    pub duration: f64,
    /// The number of frames rendered.
    pub frames: u32,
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
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct FrameResult {
    /// The number of frames written.
    pub count: u32,
    /// The directory the frames were written into.
    pub output_dir: String,
    /// The frame filename pattern (`frame_%04d.png`).
    pub pattern: String,
    /// One entry per exported segment when `segments` was given; `count` is
    /// then their total.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub segments: Vec<ExportedSegment>,
    /// The files written for `time`/`times`, in the order the times were given.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub files: Vec<String>,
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

/// The image format for exported storyboard frames.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "lowercase")]
pub enum FrameImageFormat {
    /// PNG frames (lossless, keeps alpha).
    #[default]
    Png,
    /// JPEG frames.
    #[serde(alias = "jpg")]
    Jpeg,
}

impl FrameImageFormat {
    /// The output file extension.
    pub fn extension(self) -> &'static str {
        match self {
            FrameImageFormat::Png => "png",
            FrameImageFormat::Jpeg => "jpg",
        }
    }
}

/// How the gameplay cursor/input replay is produced for an export.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "lowercase")]
pub enum ReplayMode {
    /// Use only an explicit `replayPath` (or no cursor).
    #[default]
    #[serde(alias = "off", alias = "manual")]
    None,
    /// Generate a perfect automated replay (like osu!'s Autoplay/Cinema mod).
    #[serde(alias = "autoplay", alias = "auto-play")]
    Auto,
    /// Generate an automated replay with delayed cursor movements (like osu!'s Autopilot mod).
    #[serde(alias = "ap")]
    Autopilot,
}

fn default_true() -> bool {
    true
}

/// A storyboard-to-video export request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct StoryboardVideoRequest {
    /// The `.osb` storyboard text.
    pub text: String,
    /// The directory textures are resolved against.
    pub resource_dir: String,
    /// The output path: the video/GIF file, or the output directory for
    /// exported frames.
    pub output: String,
    /// The output directory for `Media.exportStoryboardFrames` (overrides
    /// `output` when set).
    #[serde(
        default,
        alias = "outputDir",
        alias = "framesDir",
        skip_serializing_if = "Option::is_none"
    )]
    pub output_dir: Option<String>,
    /// The image format for `Media.exportStoryboardFrames` (default PNG).
    #[serde(
        default,
        alias = "framesFormat",
        alias = "imageFormat",
        alias = "frameFormat",
        skip_serializing_if = "Option::is_none"
    )]
    pub format: Option<FrameImageFormat>,
    /// The JPEG quality for exported frames (`1`-`100`, default `90`).
    #[serde(
        default,
        alias = "quality",
        alias = "imageQuality",
        skip_serializing_if = "Option::is_none"
    )]
    pub jpeg_quality: Option<u32>,
    /// An optional audio track to mux.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub audio_path: Option<String>,
    /// An optional beatmap model: its audio timeline, metadata, background,
    /// hit objects and replay timing are used for the export.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub beatmap: Option<Beatmap>,
    /// Draw the beatmap's osu! hit objects (default when a beatmap is given).
    #[serde(
        default,
        alias = "hitObjects",
        alias = "drawHitObjects",
        skip_serializing_if = "Option::is_none"
    )]
    pub hitobjects: Option<bool>,
    /// A skin folder path or `.osk` archive used to draw hit objects and
    /// resolve skin hitsounds (default: the bundled Crystler -reloaded- [mapping] skin).
    #[serde(
        default,
        alias = "skin",
        alias = "skinFolder",
        alias = "skinArchive",
        alias = "skinFile",
        skip_serializing_if = "Option::is_none"
    )]
    pub skin_path: Option<String>,
    /// An `.osr` replay file whose cursor is rendered over the gameplay.
    #[serde(
        default,
        alias = "replay",
        alias = "replayFile",
        alias = "replay_file",
        skip_serializing_if = "Option::is_none"
    )]
    pub replay_path: Option<String>,
    /// How to produce cursor input when no `replayPath` is given (default:
    /// generated by the active automation mod; an explicit `replayPath` wins).
    #[serde(
        default,
        alias = "replayInput",
        alias = "cursorMode",
        skip_serializing_if = "Option::is_none"
    )]
    pub replay_mode: Option<ReplayMode>,
    /// Enabled osu!standard mods by acronym or name (for example `["HD",
    /// "HR"]`). Defaults to `["CN"]` (Cinema, which auto-plays and hides
    /// gameplay for storyboard showcases) when neither `replayPath` nor
    /// `replayMode` is given; an empty list enables NoMod (visible gameplay).
    #[serde(
        default,
        alias = "gameplayMods",
        alias = "enabledMods",
        skip_serializing_if = "Option::is_none"
    )]
    pub mods: Option<Vec<String>>,
    /// Enable gameplay hitsounds mixed into the soundtrack (default: enabled
    /// when a beatmap is supplied). Samples come from `mapsetPath` when given,
    /// otherwise from the skin.
    #[serde(
        default,
        alias = "playHitsounds",
        alias = "enableHitsounds",
        skip_serializing_if = "Option::is_none"
    )]
    pub hitsounds: Option<bool>,
    /// Use the skin's hitsound samples instead of samples from `mapsetPath`
    /// (default `false`).
    #[serde(
        default,
        alias = "useSkinHitsounds",
        alias = "preferSkinHitsounds",
        skip_serializing_if = "Option::is_none"
    )]
    pub skin_hitsounds: Option<bool>,
    /// The mapset folder (or `.osz` archive / `.osu` file) used to load
    /// beatmap hitsound samples and default audio/background assets.
    #[serde(
        default,
        alias = "mapsetDir",
        alias = "mapsetFolder",
        alias = "beatmapDir",
        alias = "beatmapPath",
        skip_serializing_if = "Option::is_none"
    )]
    pub mapset_path: Option<String>,
    /// How much to darken the storyboard under the gameplay (`0` = none, `1` =
    /// fully black); values above `1` are treated as percentages.
    #[serde(
        default,
        alias = "dim",
        alias = "storyboardDim",
        alias = "dimAmount",
        skip_serializing_if = "Option::is_none"
    )]
    pub storyboard_dim: Option<f64>,
    /// Opacity of the whole gameplay composite (all hit objects, follow
    /// points, overlays and the replay cursor grouped together), from `0`
    /// (transparent) to `1` (opaque; default). The composite is flattened
    /// before fading, so hit-object pieces never show through each other.
    #[serde(
        default,
        alias = "hitObjectOpacity",
        alias = "hitobjectsOpacity",
        alias = "gameplayAlpha",
        skip_serializing_if = "Option::is_none"
    )]
    pub gameplay_opacity: Option<f64>,
    /// Opacity of the storyboard composite (all storyboard sprites grouped
    /// together, above and below the gameplay layer), from `0` (transparent)
    /// to `1` (opaque; default). The composite is flattened before fading.
    #[serde(
        default,
        alias = "storyboardAlpha",
        skip_serializing_if = "Option::is_none"
    )]
    pub storyboard_opacity: Option<f64>,
    /// Gameplay rendering options and per-element visibility toggles.
    #[serde(
        default,
        alias = "hitObjectOptions",
        alias = "hitobjectsOptions",
        alias = "gameplayOptions",
        skip_serializing_if = "Option::is_none"
    )]
    pub gameplay: Option<GameplayOptions>,
    /// An explicit thumbnail image path (default: the beatmap background, or a
    /// frame at `PreviewTime + 5s` when available).
    #[serde(
        default,
        alias = "thumbnail",
        alias = "thumbnailFile",
        skip_serializing_if = "Option::is_none"
    )]
    pub thumbnail_path: Option<String>,
    /// The thumbnail frame time in seconds (overrides `PreviewTime + 5s`).
    #[serde(
        default,
        alias = "thumbnailAt",
        alias = "thumbnailTimeSeconds",
        skip_serializing_if = "Option::is_none"
    )]
    pub thumbnail_time: Option<f64>,
    /// Embed a thumbnail in the video (default when a beatmap or thumbnail is
    /// available).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub embed_thumbnail: Option<bool>,
    /// Embed the beatmap metadata as video metadata (default when a beatmap is
    /// given).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub embed_metadata: Option<bool>,
    /// The output width in pixels.
    pub width: u32,
    /// The output height in pixels.
    pub height: u32,
    /// The storyboard playfield width in pixels (default `854`, the widescreen
    /// field centered on `x = 320` with bounds `-107..747`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resolution_x: Option<f64>,
    /// The storyboard playfield height in pixels (default `480`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resolution_y: Option<f64>,
    /// The frame rate (default `60`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fps: Option<f64>,
    /// The start time in seconds in the beatmap/audio timeline (default: the
    /// beatmap's `PreviewTime` when set, otherwise `0` for a beatmap/audio
    /// timeline or the storyboard's first command without one; negative
    /// storyboard pre-roll is preserved by shifting).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// The end time in seconds (default: the last command's end time, even past the soundtrack).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// Export several time ranges at once: one video/GIF file or frame
    /// directory per segment. Each segment's missing `start`/`end` falls back
    /// to the request's.
    #[serde(
        default,
        alias = "ranges",
        alias = "clips",
        skip_serializing_if = "Option::is_none"
    )]
    pub segments: Option<Vec<ExportSegment>>,
    /// `Media.exportStoryboardFrames` only: export just the frame at this time
    /// in seconds (same timeline as `start`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub time: Option<f64>,
    /// `Media.exportStoryboardFrames` only: export just the frames at these
    /// times in seconds (same timeline as `start`), one file each.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub times: Option<Vec<f64>>,
    /// The output pixel format (default `yuv420p`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pixel_format: Option<PixelFormat>,
    /// The constant-rate-factor quality (`0`-`51`; lower is better). In the
    /// browser it is the encoder's quantizer.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub crf: Option<u32>,
    /// The video codec. Default: `libx264` (H.264), or `libvpx-vp9` for `.webm`.
    /// The container follows the output's extension (`.mp4`, `.mov`, `.webm`,
    /// `.mkv`, ...).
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
    /// Processing backend preference for frame rendering (`auto`/`cpu`/`gpu`).
    #[serde(default)]
    pub backend: osb_runtime::processing::ProcessingBackend,
    /// Use GPU hardware acceleration for frame rendering when available (default `true`).
    #[serde(default = "default_true")]
    #[schema(default = true)]
    pub hardware_acceleration: bool,
    /// Maximum CPU worker threads used while rendering frames.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_cpu_cores: Option<u32>,
    /// Explicit logical CPU core indices to use.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub cpu_cores: Vec<u32>,
    /// Maximum GPU VRAM budget in MiB.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_gpu_vram_mb: Option<u32>,
    /// Explicit GPU adapter index.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub gpu_index: Option<u32>,
    /// Preferred GPU adapter name substring.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub gpu_adapter: Option<String>,
    /// Maximum number of GPU frames in flight.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_gpu_frames: Option<u32>,
    /// Maximum CPU memory budget in MiB.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub max_memory_mb: Option<u32>,
}

impl StoryboardVideoRequest {
    pub fn processing_settings(&self) -> osb_runtime::processing::ProcessingSettings {
        osb_runtime::processing::ProcessingSettings {
            backend: self.backend,
            hardware_acceleration: self.hardware_acceleration,
            max_cpu_cores: self.max_cpu_cores,
            cpu_cores: self.cpu_cores.clone(),
            max_gpu_vram_mb: self.max_gpu_vram_mb,
            gpu_index: self.gpu_index,
            gpu_adapter: self.gpu_adapter.clone(),
            max_gpu_frames: self.max_gpu_frames,
            max_memory_mb: self.max_memory_mb,
            disk_cache: false,
            cache_directories: Vec::new(),
        }
    }
}

impl Default for StoryboardVideoRequest {
    fn default() -> Self {
        StoryboardVideoRequest {
            text: String::new(),
            resource_dir: String::new(),
            output: String::new(),
            output_dir: None,
            format: None,
            jpeg_quality: None,
            audio_path: None,
            beatmap: None,
            hitobjects: None,
            skin_path: None,
            replay_path: None,
            replay_mode: None,
            mods: None,
            hitsounds: None,
            skin_hitsounds: None,
            mapset_path: None,
            storyboard_dim: None,
            gameplay_opacity: None,
            storyboard_opacity: None,
            gameplay: None,
            thumbnail_path: None,
            thumbnail_time: None,
            embed_thumbnail: None,
            embed_metadata: None,
            width: 0,
            height: 0,
            resolution_x: None,
            resolution_y: None,
            fps: None,
            start: None,
            end: None,
            segments: None,
            time: None,
            times: None,
            pixel_format: None,
            crf: None,
            codec: None,
            video_bitrate: None,
            preset: None,
            audio_codec: None,
            audio_bitrate: None,
            ffmpeg_path: None,
            ffprobe_path: None,
            backend: osb_runtime::processing::ProcessingBackend::Auto,
            hardware_acceleration: true,
            max_cpu_cores: None,
            cpu_cores: Vec::new(),
            max_gpu_vram_mb: None,
            gpu_index: None,
            gpu_adapter: None,
            max_gpu_frames: None,
            max_memory_mb: None,
        }
    }
}

/// The `ffmpeg`/`ffprobe` executables media operations use.
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MediaTools {
    /// The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffmpeg: Option<String>,
    /// The `ffprobe` executable; unset, the one next to `ffmpeg`, then `ffprobe` on `PATH`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffprobe: Option<String>,
}

/// The executables media operations would run now, as found.
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ResolvedMediaTools {
    /// The `ffmpeg` executable found; unset when there is none.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffmpeg: Option<String>,
    /// The `ffprobe` executable found; unset when there is none.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffprobe: Option<String>,
}

/// One GPU adapter visible to the toolkit's compute compositor.
#[derive(Debug, Clone, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MediaGpuAdapter {
    /// The adapter index accepted by the `gpuIndex` processing option.
    pub index: u32,
    /// The adapter name.
    pub name: String,
    /// The graphics backend (for example `Vulkan`, `Dx12` or `Metal`).
    pub backend: String,
    /// The adapter device type (for example `DiscreteGpu`, `IntegratedGpu` or `Cpu`).
    pub device_type: String,
    /// Whether this is a software/CPU adapter.
    pub is_software: bool,
}

/// The GPU adapters visible to the toolkit's compute compositor.
#[derive(Debug, Clone, Default, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct MediaGpuAdaptersResult {
    /// The visible adapters in enumeration order.
    pub adapters: Vec<MediaGpuAdapter>,
}

/// A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later
/// media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).
#[derive(Debug, Clone, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MediaSetToolsRequest {
    /// The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffmpeg: Option<String>,
    /// The `ffprobe` executable; unset, the one next to `ffmpeg`, then `ffprobe` on `PATH`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub ffprobe: Option<String>,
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

    /// The legacy browser helper's codec name.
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
