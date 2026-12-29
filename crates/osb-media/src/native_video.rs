//! Pure-Rust storyboard video encoding and muxing.
//!
//! Covers MP4/MOV (H.264, HEVC, AV1, ProRes + AAC/PCM) and WebM/Matroska (VP8, VP9, AV1 +
//! Opus) without invoking `ffmpeg`. Codec crates come from `craft-libs` (MIT/Apache-2.0); the
//! frame compositor remains in `osb-runtime`.

use std::io::Cursor;
use std::path::Path;

use osb_api::media::{
    AudioCodec, MediaInfo, PixelFormat, StoryboardVideoRequest, VideoCodec, VideoPreset,
};

use craft_media::isobmff::{
    Av1Config, Brand, CodecConfig, ColorInfo, FourCc, HevcConfig, Mp4Writer, PcmConfig,
    SampleEntry, TrackConfig, WriteSample, WriterOptions,
};
use craft_media::matroska::{Color, LacingMode, MkvWriter, MuxOptions, TrackKind, TrackSpec};

use crate::native_audio::{self, EncodedAudio, NativeAudioTrack};
use crate::types::VideoMetadata;
use crate::video::StoryboardFrames;

#[derive(Clone, Copy, PartialEq, Eq)]
pub(crate) enum ContainerKind {
    Mp4,
    Mov,
    Webm,
    Matroska,
}

pub(crate) fn container_kind(output: &str) -> Option<ContainerKind> {
    let extension = Path::new(output)
        .extension()
        .and_then(|value| value.to_str())
        .map(|value| value.to_ascii_lowercase())?;
    Some(match extension.as_str() {
        "mp4" | "m4v" => ContainerKind::Mp4,
        "mov" => ContainerKind::Mov,
        "webm" => ContainerKind::Webm,
        "mkv" => ContainerKind::Matroska,
        _ => return None,
    })
}

fn selected_codec(request: &StoryboardVideoRequest, container: ContainerKind) -> VideoCodec {
    request.codec.unwrap_or(
        if matches!(container, ContainerKind::Webm | ContainerKind::Matroska) {
            VideoCodec::LibvpxVp9
        } else {
            VideoCodec::Libx264
        },
    )
}

fn selected_audio_codec(request: &StoryboardVideoRequest, container: ContainerKind) -> AudioCodec {
    request.audio_codec.unwrap_or(
        if matches!(container, ContainerKind::Webm | ContainerKind::Matroska) {
            AudioCodec::Opus
        } else {
            AudioCodec::Aac
        },
    )
}

/// Whether the native pipeline covers this request's container, codecs and dimensions.
pub(crate) fn handles(request: &StoryboardVideoRequest) -> bool {
    let Some(container) = container_kind(&request.output) else {
        return false;
    };
    if request.width == 0 || request.height == 0 {
        return false;
    }
    let even = request.width.is_multiple_of(2) && request.height.is_multiple_of(2);
    if !even {
        return false;
    }
    let codec = selected_codec(request, container);
    let video_supported = match container {
        ContainerKind::Mp4 | ContainerKind::Mov => matches!(
            codec,
            VideoCodec::Libx264
                | VideoCodec::Libx265
                | VideoCodec::LibaomAv1
                | VideoCodec::ProResKs
        ),
        ContainerKind::Webm | ContainerKind::Matroska => matches!(
            codec,
            VideoCodec::Libvpx | VideoCodec::LibvpxVp9 | VideoCodec::LibaomAv1
        ),
    };
    if !video_supported {
        return false;
    }
    if let Some(pixel_format) = request.pixel_format {
        let supported = matches!(container, ContainerKind::Mp4 | ContainerKind::Mov)
            && matches!(codec, VideoCodec::ProResKs)
            && matches!(
                pixel_format,
                PixelFormat::Yuv422p10le | PixelFormat::Yuv422p
            )
            || matches!(
                pixel_format,
                PixelFormat::Yuv420p | PixelFormat::Nv12 | PixelFormat::Yuv420p10le
            );
        if !supported {
            return false;
        }
    }
    let audio = request.audio_path.is_some() || request.beatmap.is_some();
    if audio {
        let audio_codec = selected_audio_codec(request, container);
        match container {
            ContainerKind::Mp4 | ContainerKind::Mov => {
                if !matches!(audio_codec, AudioCodec::Aac | AudioCodec::Pcm) {
                    return false;
                }
            }
            ContainerKind::Webm | ContainerKind::Matroska => {
                if audio_codec != AudioCodec::Opus {
                    return false;
                }
            }
        }
    }
    true
}

/// Frame source for native video encoding (storyboard or image sequence).
pub(crate) trait FrameSource: Sync {
    fn fps(&self) -> f64;
    fn frame_count(&self) -> u64;
    fn render(&self, index: u64) -> Vec<u8>;
    /// Whether `render` may run on a worker thread ahead of the encoder: true
    /// when it reads no files (which may go through a thread's own IO host).
    fn renders_ahead(&self) -> bool {
        false
    }
    fn metadata(&self) -> Option<&VideoMetadata> {
        None
    }
    fn thumbnail(&self) -> Option<&str> {
        None
    }
    fn thumbnail_mime_type(&self) -> Option<&str> {
        None
    }
}

impl FrameSource for StoryboardFrames {
    fn fps(&self) -> f64 {
        StoryboardFrames::fps(self)
    }

    fn frame_count(&self) -> u64 {
        StoryboardFrames::frame_count(self)
    }

    fn render(&self, index: u64) -> Vec<u8> {
        StoryboardFrames::render(self, index)
    }

    fn renders_ahead(&self) -> bool {
        true
    }

    fn metadata(&self) -> Option<&VideoMetadata> {
        self.metadata.as_ref()
    }

    fn thumbnail(&self) -> Option<&str> {
        self.thumbnail_path.as_deref()
    }

    fn thumbnail_mime_type(&self) -> Option<&str> {
        self.thumbnail_mime_type.as_deref()
    }
}

/// Image-sequence frame source for `Media.encodeVideo`.
pub(crate) struct ImageSequenceFrames {
    pattern: String,
    fps: f64,
    count: u64,
    width: u32,
    height: u32,
}

impl ImageSequenceFrames {
    pub(crate) fn open(pattern: &str, fps: f64) -> Result<Self, String> {
        if !(fps.is_finite() && fps > 0.0) {
            return Err(format!("fps must be above 0, got {fps}"));
        }
        let first = image_sequence_path(pattern, 0);
        let bytes = osb_core::io::read(&first).map_err(|error| format!("{first}: {error}"))?;
        let image = image::load_from_memory(&bytes)
            .map_err(|error| format!("{first}: {error}"))?
            .to_rgba8();
        let (width, height) = image.dimensions();
        if width == 0 || height == 0 {
            return Err(format!("{first}: empty image"));
        }
        let mut count = 1u64;
        loop {
            let path = image_sequence_path(pattern, count);
            if !osb_core::io::is_file(&path) {
                break;
            }
            count += 1;
        }
        Ok(Self {
            pattern: pattern.to_string(),
            fps,
            count,
            width,
            height,
        })
    }

    pub(crate) fn width(&self) -> u32 {
        self.width
    }

    pub(crate) fn height(&self) -> u32 {
        self.height
    }
}

impl FrameSource for ImageSequenceFrames {
    fn fps(&self) -> f64 {
        self.fps
    }

    fn frame_count(&self) -> u64 {
        self.count
    }

    fn render(&self, index: u64) -> Vec<u8> {
        let path = image_sequence_path(&self.pattern, index);
        let Ok(bytes) = osb_core::io::read(&path) else {
            return vec![0u8; (self.width * self.height * 4) as usize];
        };
        let Ok(image) = image::load_from_memory(&bytes) else {
            return vec![0u8; (self.width * self.height * 4) as usize];
        };
        let rgba = image.to_rgba8();
        if rgba.dimensions() != (self.width, self.height) {
            return vec![0u8; (self.width * self.height * 4) as usize];
        }
        rgba.into_raw()
    }
}

fn image_sequence_path(pattern: &str, index: u64) -> String {
    let Some(start) = pattern.find('%') else {
        return pattern.to_string();
    };
    let rest = &pattern[start + 1..];
    let mut digits = 0usize;
    let mut end = 0usize;
    while end < rest.len() && rest.as_bytes()[end].is_ascii_digit() {
        digits = digits * 10 + usize::from(rest.as_bytes()[end] - b'0');
        end += 1;
    }
    if end >= rest.len() || rest.as_bytes()[end] != b'd' {
        return pattern.to_string();
    }
    let number = if digits > 0 {
        format!("{index:0width$}", width = digits)
    } else {
        index.to_string()
    };
    format!("{}{}{}", &pattern[..start], number, &rest[end + 1..])
}

pub(crate) fn export(
    request: &StoryboardVideoRequest,
    frames: &StoryboardFrames,
) -> Result<MediaInfo, String> {
    let audio = native_audio::mix_soundtrack(frames, request)?;
    export_frames(request, frames, audio)
}

pub(crate) fn export_frames(
    request: &StoryboardVideoRequest,
    frames: &dyn FrameSource,
    audio: Option<NativeAudioTrack>,
) -> Result<MediaInfo, String> {
    let container = container_kind(&request.output)
        .ok_or_else(|| format!("unsupported video output path: {}", request.output))?;
    match container {
        ContainerKind::Mp4 | ContainerKind::Mov => {
            export_isobmff(request, frames, container, audio)
        }
        ContainerKind::Webm | ContainerKind::Matroska => {
            export_matroska(request, frames, container, audio)
        }
    }
}

fn fps_rational(fps: f64) -> (u32, u32) {
    if (fps - fps.round()).abs() < 1e-6 {
        (fps.round().max(1.0) as u32, 1)
    } else {
        let numerator = (fps * 1000.0).round().max(1.0) as u32;
        let denominator = 1000u32;
        let divisor = gcd(numerator, denominator);
        (numerator / divisor, denominator / divisor)
    }
}

fn gcd(mut a: u32, mut b: u32) -> u32 {
    while b != 0 {
        let remainder = a % b;
        a = b;
        b = remainder;
    }
    a.max(1)
}

fn h264_preset(preset: Option<VideoPreset>) -> craft_video::h264::Preset {
    match preset {
        Some(
            VideoPreset::Ultrafast
            | VideoPreset::Superfast
            | VideoPreset::Veryfast
            | VideoPreset::Faster
            | VideoPreset::Fast,
        ) => craft_video::h264::Preset::Speed,
        Some(VideoPreset::Slow | VideoPreset::Slower | VideoPreset::Veryslow) => {
            craft_video::h264::Preset::Quality
        }
        _ => craft_video::h264::Preset::Balanced,
    }
}

struct NativePacket {
    data: Vec<u8>,
    key: bool,
    cto: i32,
}

enum VideoEncoder {
    H264 {
        enc: craft_video::h264::Encoder,
        width: u32,
        height: u32,
        fps_den: u32,
    },
    Hevc {
        enc: craft_video::hevc::Encoder,
        width: u32,
        height: u32,
    },
    Av1 {
        enc: craft_video::av1::Encoder,
        width: u32,
        height: u32,
    },
    Vp9 {
        enc: craft_video::vp9::Vp9Encoder,
        width: u32,
        height: u32,
    },
    Vp8 {
        params: craft_video::vp8::Vp8Params,
        width: u32,
        height: u32,
    },
    ProRes {
        enc: craft_video::prores::Encoder,
        profile: craft_video::prores::Profile,
        width: u32,
        height: u32,
    },
}

impl VideoEncoder {
    fn new(request: &StoryboardVideoRequest, fps: f64, codec: VideoCodec) -> Result<Self, String> {
        let width = request.width;
        let height = request.height;
        let (fps_num, fps_den) = fps_rational(fps);
        let crf = request.crf.unwrap_or(23).clamp(1, 51);
        match codec {
            VideoCodec::Libx264 => {
                let mut config =
                    craft_video::h264::EncoderConfig::new(width, height, fps_num, fps_den);
                config.profile = craft_video::h264::Profile::High;
                config.preset = h264_preset(request.preset);
                config.rate = match request.video_bitrate {
                    Some(kbps) => craft_video::h264::RateControl::Vbr {
                        target_kbps: kbps,
                        max_kbps: kbps.saturating_mul(3).saturating_div(2),
                    },
                    None => craft_video::h264::RateControl::Crf(crf as f32),
                };
                config.keyint = ((fps * 2.0).round() as u32).max(1);
                config.bframes = 0;
                config.format = craft_video::h264::PacketFormat::LengthPrefixed;
                config.aud = false;
                config.scenecut = false;
                config.writer = format!("osbTK {}", env!("CARGO_PKG_VERSION"));
                let enc = craft_video::h264::Encoder::new(config)
                    .map_err(|error| format!("h264: {error}"))?;
                Ok(VideoEncoder::H264 {
                    enc,
                    width,
                    height,
                    fps_den,
                })
            }
            VideoCodec::Libx265 => {
                let mut config =
                    craft_video::hevc::EncoderConfig::new(width, height, fps_num, fps_den);
                config.rate = match request.video_bitrate {
                    Some(kbps) => craft_video::hevc::RateControl::Bitrate { kbps },
                    None => craft_video::hevc::RateControl::ConstantQp(crf as u8),
                };
                config.keyint = ((fps * 2.0).round() as u32).max(1);
                let enc = craft_video::hevc::Encoder::new(config)
                    .map_err(|error| format!("hevc: {error}"))?;
                Ok(VideoEncoder::Hevc { enc, width, height })
            }
            VideoCodec::LibaomAv1 => {
                let mut config =
                    craft_video::av1::EncoderConfig::new(width, height, fps_num, fps_den);
                config.rate = match request.video_bitrate {
                    Some(kbps) => craft_video::av1::RateControl::Bitrate { kbps },
                    None => craft_video::av1::RateControl::ConstantQ(
                        crf.saturating_mul(4).clamp(1, 255) as u8,
                    ),
                };
                config.keyint = ((fps * 2.0).round() as u32).max(1);
                let enc = craft_video::av1::Encoder::new(config)
                    .map_err(|error| format!("av1: {error}"))?;
                Ok(VideoEncoder::Av1 { enc, width, height })
            }
            VideoCodec::LibvpxVp9 => {
                let quality = (100 - crf * 3 / 2).clamp(1, 100) as u8;
                let config = craft_video::vp9::EncoderConfig {
                    width,
                    height,
                    quality,
                    keyframe_interval: ((fps * 2.0).round() as u32).max(1),
                    target_kbps: request.video_bitrate,
                    frame_rate: fps,
                    ..Default::default()
                };
                Ok(VideoEncoder::Vp9 {
                    enc: craft_video::vp9::Vp9Encoder::new(config),
                    width,
                    height,
                })
            }
            VideoCodec::Libvpx => {
                let quality = (100 - crf * 3 / 2).clamp(1, 100) as u8;
                Ok(VideoEncoder::Vp8 {
                    params: craft_video::vp8::Vp8Params {
                        quality,
                        loop_filter: None,
                    },
                    width,
                    height,
                })
            }
            VideoCodec::ProResKs => {
                let profile = craft_video::prores::Profile::Standard;
                let mut config = craft_video::prores::EncoderConfig::new(profile, width, height);
                config.threads = false;
                config.encoder_id = *b"osbT";
                Ok(VideoEncoder::ProRes {
                    enc: craft_video::prores::Encoder::with_config(config),
                    profile,
                    width,
                    height,
                })
            }
            _ => Err(format!("native video encoding does not support {codec:?}")),
        }
    }

    fn encode(&mut self, index: u64, rgba: &[u8]) -> Result<Vec<NativePacket>, String> {
        match self {
            VideoEncoder::H264 {
                enc,
                width,
                height,
                fps_den,
            } => {
                let (y, u, v) = craft_video::vp9::rgba_to_yuv420(rgba, *width, *height, false);
                let chroma_width = (*width as usize).div_ceil(2);
                let frame = craft_video::h264::YuvFrame {
                    y: &y,
                    u: &u,
                    v: &v,
                    y_stride: *width as usize,
                    uv_stride: chroma_width,
                };
                let pts = index as i64 * i64::from(*fps_den);
                let packets = enc
                    .encode(&frame, pts)
                    .map_err(|error| format!("h264: {error}"))?;
                Ok(packets
                    .into_iter()
                    .map(|packet| NativePacket {
                        data: packet.data,
                        key: packet.keyframe,
                        cto: (packet.pts - packet.dts) as i32,
                    })
                    .collect())
            }
            VideoEncoder::Hevc { enc, width, height } => {
                let (y8, u8, v8) = craft_video::vp9::rgba_to_yuv420(rgba, *width, *height, false);
                let y: Vec<u16> = y8.into_iter().map(u16::from).collect();
                let u: Vec<u16> = u8.into_iter().map(u16::from).collect();
                let v: Vec<u16> = v8.into_iter().map(u16::from).collect();
                let frame = craft_video::hevc::Frame {
                    y: &y,
                    u: &u,
                    v: &v,
                    y_stride: *width as usize,
                    uv_stride: (*width as usize).div_ceil(2),
                };
                let packet = enc
                    .encode(&frame)
                    .map_err(|error| format!("hevc: {error}"))?;
                Ok(vec![NativePacket {
                    data: packet.data,
                    key: packet.keyframe,
                    cto: 0,
                }])
            }
            VideoEncoder::Av1 { enc, width, height } => {
                let (y8, u8, v8) = craft_video::vp9::rgba_to_yuv420(rgba, *width, *height, false);
                let y: Vec<u16> = y8.into_iter().map(u16::from).collect();
                let u: Vec<u16> = u8.into_iter().map(u16::from).collect();
                let v: Vec<u16> = v8.into_iter().map(u16::from).collect();
                let frame = craft_video::av1::Frame {
                    y: &y,
                    u: &u,
                    v: &v,
                    y_stride: *width as usize,
                    uv_stride: (*width as usize).div_ceil(2),
                };
                let packet = enc
                    .encode(&frame)
                    .map_err(|error| format!("av1: {error}"))?;
                Ok(vec![NativePacket {
                    data: packet.data,
                    key: packet.keyframe,
                    cto: 0,
                }])
            }
            VideoEncoder::Vp9 { enc, width, height } => {
                let (y, u, v) = craft_video::vp9::rgba_to_yuv420(rgba, *width, *height, false);
                let frame = enc.encode_frame(&y, &u, &v, false);
                if frame.is_empty() {
                    return Err("vp9: encoder returned no frame".to_string());
                }
                Ok(vec![NativePacket {
                    data: frame.data,
                    key: frame.key,
                    cto: 0,
                }])
            }
            VideoEncoder::Vp8 {
                params,
                width,
                height,
            } => {
                let frame = craft_video::vp8::encode_rgba(rgba, *width, *height, params)
                    .map_err(|error| format!("vp8: {error}"))?;
                Ok(vec![NativePacket {
                    data: frame.data,
                    key: true,
                    cto: 0,
                }])
            }
            VideoEncoder::ProRes {
                enc,
                profile,
                width,
                height,
            } => {
                let mut frame =
                    craft_video::prores::Frame::new(*width, *height, profile.chroma(), 10, false)
                        .map_err(|error| format!("prores: {error}"))?;
                rgba_to_yuv422_10(
                    rgba,
                    *width,
                    *height,
                    &mut frame.y,
                    &mut frame.cb,
                    &mut frame.cr,
                );
                let data = enc
                    .encode(&frame)
                    .map_err(|error| format!("prores: {error}"))?;
                Ok(vec![NativePacket {
                    data,
                    key: true,
                    cto: 0,
                }])
            }
        }
    }

    fn flush(&mut self) -> Vec<NativePacket> {
        match self {
            VideoEncoder::H264 { enc, .. } => enc
                .flush()
                .into_iter()
                .map(|packet| NativePacket {
                    data: packet.data,
                    key: packet.keyframe,
                    cto: (packet.pts - packet.dts) as i32,
                })
                .collect(),
            _ => Vec::new(),
        }
    }

    fn codec_name(&self) -> &'static str {
        match self {
            VideoEncoder::H264 { .. } => "h264",
            VideoEncoder::Hevc { .. } => "hevc",
            VideoEncoder::Av1 { .. } => "av1",
            VideoEncoder::Vp9 { .. } => "vp9",
            VideoEncoder::Vp8 { .. } => "vp8",
            VideoEncoder::ProRes { .. } => "prores",
        }
    }

    fn isobmff_entry(&self) -> Result<SampleEntry, String> {
        let mut entry = match self {
            VideoEncoder::H264 {
                enc, width, height, ..
            } => {
                let config =
                    craft_media::isobmff::AvcConfig::parse(&enc.avcc()).unwrap_or_else(|_| {
                        let (sps, pps) = enc.sps_pps();
                        craft_media::isobmff::AvcConfig::new(vec![sps], vec![pps], 4)
                    });
                SampleEntry::avc(config, *width as u16, *height as u16)
            }
            VideoEncoder::Hevc { enc, width, height } => {
                let config = HevcConfig::parse(&enc.hvcc()).unwrap_or_default();
                SampleEntry::hevc(config, *width as u16, *height as u16)
            }
            VideoEncoder::Av1 { enc, width, height } => {
                let config = Av1Config::parse(&enc.av1c()).unwrap_or_default();
                SampleEntry::av1(config, *width as u16, *height as u16)
            }
            VideoEncoder::ProRes {
                profile,
                width,
                height,
                ..
            } => SampleEntry::prores(FourCc(profile.fourcc()), *width as u16, *height as u16),
            _ => return Err("codec has no MP4 sample entry in this build".to_string()),
        };
        if let Some(video) = entry.video.as_mut() {
            video.color = Some(ColorInfo::Nclx {
                primaries: 1,
                transfer: 1,
                matrix: 1,
                full_range: false,
            });
        }
        Ok(entry)
    }

    fn webm_track(&mut self, request: &StoryboardVideoRequest) -> Option<TrackSpec> {
        let (width, height) = (request.width, request.height);
        let mut spec = match self {
            VideoEncoder::Vp9 { enc, .. } => {
                let mut spec = TrackSpec::new(TrackKind::Video, "V_VP9");
                spec.codec_private = enc.vpcc();
                spec
            }
            VideoEncoder::Vp8 { .. } => TrackSpec::new(TrackKind::Video, "V_VP8"),
            VideoEncoder::Av1 { enc, .. } => {
                let mut spec = TrackSpec::new(TrackKind::Video, "V_AV1");
                spec.codec_private = enc.av1c();
                spec
            }
            _ => return None,
        };
        let (fps_num, fps_den) = fps_rational(request.fps.unwrap_or(60.0));
        spec.default_duration_ns =
            Some((1_000_000_000u128 * fps_den as u128 / fps_num.max(1) as u128) as u64);
        spec.video_size = Some((width, height));
        spec.color = Some(Color {
            matrix_coefficients: Some(1),
            range: Some(1),
            transfer_characteristics: Some(1),
            primaries: Some(1),
            ..Default::default()
        });
        Some(spec)
    }
}

fn rgba_to_yuv422_10(
    rgba: &[u8],
    width: u32,
    height: u32,
    y: &mut [u16],
    cb: &mut [u16],
    cr: &mut [u16],
) {
    let (w, h) = (width as usize, height as usize);
    let cw = w.div_ceil(2);
    for row in 0..h {
        let src = &rgba[row * w * 4..(row + 1) * w * 4];
        let mut us = vec![0.0f32; w];
        let mut vs = vec![0.0f32; w];
        for x in 0..w {
            let (r, g, b) = (
                src[x * 4] as f32 / 255.0,
                src[x * 4 + 1] as f32 / 255.0,
                src[x * 4 + 2] as f32 / 255.0,
            );
            let luma = 0.2126 * r + 0.7152 * g + 0.0722 * b;
            y[row * w + x] = (64.0 + 876.0 * luma).round().clamp(4.0, 1019.0) as u16;
            us[x] = (b - luma) / 1.8556;
            vs[x] = (r - luma) / 1.5748;
        }
        for cx in 0..cw {
            let a = cx * 2;
            let b = (a + 1).min(w - 1);
            let u = (us[a] + us[b]) * 0.5;
            let v = (vs[a] + vs[b]) * 0.5;
            cb[row * cw + cx] = (512.0 + 896.0 * u).round().clamp(4.0, 1019.0) as u16;
            cr[row * cw + cx] = (512.0 + 896.0 * v).round().clamp(4.0, 1019.0) as u16;
        }
    }
}

fn metadata_entries(metadata: &VideoMetadata) -> Vec<(String, String)> {
    let mut entries = Vec::new();
    let mut push = |key: &str, value: &str| {
        if !value.is_empty() {
            entries.push((key.to_string(), value.to_string()));
        }
    };
    let title = if metadata.title.is_empty() {
        &metadata.title_unicode
    } else {
        &metadata.title
    };
    let artist = if metadata.artist.is_empty() {
        &metadata.artist_unicode
    } else {
        &metadata.artist
    };
    push("©nam", title);
    push("©ART", artist);
    push("©TUN", &metadata.title_unicode);
    push("©AUN", &metadata.artist_unicode);
    push("©wrt", &metadata.creator);
    if !metadata.version.is_empty() {
        let comment = if metadata.creator.is_empty() {
            metadata.version.clone()
        } else {
            format!("{} ({})", metadata.creator, metadata.version)
        };
        push("©cmt", &comment);
        push("©ver", &metadata.version);
    }
    push("©des", &metadata.source);
    push("©tag", &metadata.tags);
    if metadata.beatmap_id != 0 {
        push("©bmi", &metadata.beatmap_id.to_string());
    }
    if metadata.beatmap_set_id != 0 {
        push("©bsi", &metadata.beatmap_set_id.to_string());
    }
    entries
}

fn mp4_box(kind: &[u8; 4], payload: &[u8]) -> Result<Vec<u8>, String> {
    let size = 8usize
        .checked_add(payload.len())
        .and_then(|size| u32::try_from(size).ok())
        .ok_or_else(|| "mp4 box exceeds 4 GiB".to_string())?;
    let mut out = Vec::with_capacity(size as usize);
    out.extend_from_slice(&size.to_be_bytes());
    out.extend_from_slice(kind);
    out.extend_from_slice(payload);
    Ok(out)
}

/// Embeds `thumbnail` as an iTunes-style `covr` item inside `moov/udta/meta/ilst`.
///
/// The progressive writer puts `moov` at the end of the file, so growing it does not move any
/// sample data (`stco`/`co64` offsets stay valid).
fn embed_mp4_cover_art(bytes: &mut Vec<u8>, thumbnail: &[u8]) -> Result<(), String> {
    use craft_media::isobmff::boxes::boxes;
    let moov = boxes(bytes)
        .collect::<Result<Vec<_>, _>>()
        .map_err(|error| format!("mp4 boxes: {error}"))?
        .into_iter()
        .find(|b| b.kind == b"moov")
        .ok_or_else(|| "mp4: missing moov".to_string())?;
    if moov.end() != bytes.len() {
        return Err("mp4: moov is not the last box".to_string());
    }
    let mut hdlr_payload = Vec::new();
    hdlr_payload.extend_from_slice(&[0u8; 4]);
    hdlr_payload.extend_from_slice(&[0u8; 4]);
    hdlr_payload.extend_from_slice(b"mdir");
    hdlr_payload.extend_from_slice(b"appl");
    hdlr_payload.extend_from_slice(&[0u8; 8]);
    hdlr_payload.push(0);
    let hdlr = mp4_box(b"hdlr", &hdlr_payload)?;
    // 13 = JPEG, 14 = PNG: not 0/1, so text metadata readers skip the binary payload.
    let data_type: u32 = if thumbnail.starts_with(&[0xFF, 0xD8]) {
        13
    } else {
        14
    };
    let mut data_payload = Vec::with_capacity(8 + thumbnail.len());
    data_payload.extend_from_slice(&data_type.to_be_bytes());
    data_payload.extend_from_slice(&[0u8; 4]);
    data_payload.extend_from_slice(thumbnail);
    let data = mp4_box(b"data", &data_payload)?;
    let covr = mp4_box(b"covr", &data)?;
    let ilst = mp4_box(b"ilst", &covr)?;
    let mut meta_payload = vec![0u8; 4];
    meta_payload.extend_from_slice(&hdlr);
    meta_payload.extend_from_slice(&ilst);
    let meta = mp4_box(b"meta", &meta_payload)?;

    let mut children = Vec::new();
    let mut found_udta = false;
    for child in boxes(moov.payload) {
        let child = child.map_err(|error| format!("mp4 moov: {error}"))?;
        if child.kind == b"udta" {
            found_udta = true;
            let mut payload = child.payload.to_vec();
            payload.extend_from_slice(&meta);
            children.extend_from_slice(&mp4_box(b"udta", &payload)?);
        } else {
            children.extend_from_slice(&moov.payload[child.range()]);
        }
    }
    if !found_udta {
        children.extend_from_slice(&mp4_box(b"udta", &meta)?);
    }
    let new_moov = mp4_box(b"moov", &children)?;
    bytes.truncate(moov.offset);
    bytes.extend_from_slice(&new_moov);
    Ok(())
}

fn ebml_size(bytes: &[u8], pos: usize) -> Result<(u64, usize), String> {
    let len = bytes
        .get(pos)
        .and_then(|&b| craft_media::matroska::ebml::vint_len(b))
        .ok_or_else(|| "matroska: invalid EBML size".to_string())?;
    let slice = bytes
        .get(pos..pos + len)
        .ok_or_else(|| "matroska: truncated EBML size".to_string())?;
    let (size, used, unknown) = craft_media::matroska::ebml::read_vint(slice)
        .ok_or_else(|| "matroska: invalid EBML size".to_string())?;
    if unknown {
        return Err("matroska: unknown-size segment".to_string());
    }
    Ok((size, used))
}

fn ebml_element(id: u32, payload: &[u8]) -> Vec<u8> {
    let mut out = Vec::with_capacity(payload.len() + 12);
    craft_media::matroska::ebml::write_id(&mut out, id);
    craft_media::matroska::ebml::write_size(&mut out, payload.len() as u64, 1);
    out.extend_from_slice(payload);
    out
}

fn ebml_uint(id: u32, value: u64) -> Vec<u8> {
    let bytes = value.to_be_bytes();
    let first = bytes.iter().position(|&b| b != 0).unwrap_or(7);
    ebml_element(id, &bytes[first..])
}

fn ebml_string(id: u32, value: &str) -> Vec<u8> {
    ebml_element(id, value.as_bytes())
}

fn matroska_tags(metadata: &VideoMetadata) -> Vec<u8> {
    use craft_media::matroska::element_ids::{
        SIMPLE_TAG, TAG, TAGS, TAG_DEFAULT, TAG_LANGUAGE, TAG_NAME, TAG_STRING, TARGETS,
        TARGET_TYPE_VALUE,
    };
    let mut simple = Vec::new();
    let mut push = |name: &str, value: &str| {
        if value.is_empty() {
            return;
        }
        let mut tag = Vec::new();
        tag.extend_from_slice(&ebml_string(TAG_NAME, name));
        tag.extend_from_slice(&ebml_string(TAG_LANGUAGE, "und"));
        tag.extend_from_slice(&ebml_uint(TAG_DEFAULT, 1));
        tag.extend_from_slice(&ebml_string(TAG_STRING, value));
        simple.extend_from_slice(&ebml_element(SIMPLE_TAG, &tag));
    };
    let title = if metadata.title.is_empty() {
        &metadata.title_unicode
    } else {
        &metadata.title
    };
    let artist = if metadata.artist.is_empty() {
        &metadata.artist_unicode
    } else {
        &metadata.artist
    };
    push("TITLE", title);
    push("ARTIST", artist);
    push("TITLE_UNICODE", &metadata.title_unicode);
    push("ARTIST_UNICODE", &metadata.artist_unicode);
    push("COMPOSER", &metadata.creator);
    push("DESCRIPTION", &metadata.source);
    push("SOURCE", &metadata.source);
    push("VERSION", &metadata.version);
    push("TAGS", &metadata.tags);
    if !metadata.version.is_empty() {
        let comment = if metadata.creator.is_empty() {
            metadata.version.clone()
        } else {
            format!("{} ({})", metadata.creator, metadata.version)
        };
        push("COMMENT", &comment);
    }
    if metadata.beatmap_id != 0 {
        push("BEATMAP_ID", &metadata.beatmap_id.to_string());
    }
    if metadata.beatmap_set_id != 0 {
        push("BEATMAP_SET_ID", &metadata.beatmap_set_id.to_string());
    }
    let mut tag = Vec::new();
    tag.extend_from_slice(&ebml_element(TARGETS, &ebml_uint(TARGET_TYPE_VALUE, 50)));
    tag.extend_from_slice(&simple);
    ebml_element(TAGS, &ebml_element(TAG, &tag))
}

fn matroska_cover_attachment(thumbnail: &[u8], mime: Option<&str>) -> Vec<u8> {
    use craft_media::matroska::element_ids::{
        ATTACHED_FILE, ATTACHMENTS, FILE_DATA, FILE_DESCRIPTION, FILE_MEDIA_TYPE, FILE_NAME,
        FILE_UID,
    };
    let mime = mime
        .filter(|mime| !mime.trim().is_empty())
        .unwrap_or_else(|| {
            if thumbnail.starts_with(&[0xFF, 0xD8]) {
                "image/jpeg"
            } else if thumbnail.starts_with(b"GIF8") {
                "image/gif"
            } else {
                "image/png"
            }
        });
    let extension = match mime {
        "image/jpeg" => "jpg",
        "image/gif" => "gif",
        "image/bmp" => "bmp",
        _ => "png",
    };
    let mut file = Vec::new();
    file.extend_from_slice(&ebml_string(FILE_NAME, &format!("cover.{extension}")));
    file.extend_from_slice(&ebml_string(FILE_MEDIA_TYPE, mime));
    file.extend_from_slice(&ebml_string(FILE_DESCRIPTION, "Cover art"));
    file.extend_from_slice(&ebml_element(FILE_DATA, thumbnail));
    file.extend_from_slice(&ebml_uint(FILE_UID, 1));
    let attached = ebml_element(ATTACHED_FILE, &file);
    ebml_element(ATTACHMENTS, &attached)
}

fn append_matroska_metadata(
    bytes: &mut Vec<u8>,
    metadata: Option<&VideoMetadata>,
    thumbnail: Option<&[u8]>,
    mime: Option<&str>,
) -> Result<(), String> {
    use craft_media::matroska::ebml::write_size;
    let mut append = Vec::new();
    if let Some(metadata) = metadata {
        append.extend_from_slice(&matroska_tags(metadata));
    }
    if let Some(thumbnail) = thumbnail {
        append.extend_from_slice(&matroska_cover_attachment(thumbnail, mime));
    }
    if append.is_empty() {
        return Ok(());
    }
    if bytes.get(..4) != Some(&[0x1A, 0x45, 0xDF, 0xA3][..]) {
        return Err("matroska: missing EBML header".to_string());
    }
    let mut pos = 4usize;
    let (header_size, used) = ebml_size(bytes, pos)?;
    pos = pos
        .checked_add(used)
        .and_then(|pos| pos.checked_add(header_size as usize))
        .ok_or_else(|| "matroska: EBML header overflows".to_string())?;
    if bytes.get(pos..pos + 4) != Some(&[0x18, 0x53, 0x80, 0x67][..]) {
        return Err("matroska: missing Segment".to_string());
    }
    pos += 4;
    let size_field_start = pos;
    let (_segment_size, size_len) = ebml_size(bytes, pos)?;
    let data_start = pos + size_len;
    bytes.extend_from_slice(&append);
    let new_size = (bytes.len() - data_start) as u64;
    let mut size_bytes = Vec::new();
    write_size(&mut size_bytes, new_size, size_len);
    if size_bytes.len() != size_len {
        return Err("matroska: Segment size width changed".to_string());
    }
    bytes[size_field_start..size_field_start + size_len].copy_from_slice(&size_bytes);
    Ok(())
}

fn trim_audio_packets(mut encoded: EncodedAudio, audio: &NativeAudioTrack) -> Vec<(Vec<u8>, u32)> {
    if encoded.packets.is_empty() {
        return Vec::new();
    }
    let mut out: Vec<(Vec<u8>, u32)> = Vec::with_capacity(encoded.packets.len());
    let last_index = encoded.packets.len() - 1;
    let mut written = 0u64;
    for (index, packet) in encoded.packets.drain(..).enumerate() {
        if index < last_index {
            written += u64::from(packet.duration);
            out.push((packet.data, packet.duration));
        } else {
            let total = u64::from(encoded.priming) + audio.frames() as u64;
            let rest = total
                .saturating_sub(written)
                .min(u64::from(packet.duration)) as u32;
            if rest > 0 {
                out.push((packet.data, rest));
            }
        }
    }
    out
}

fn export_isobmff(
    request: &StoryboardVideoRequest,
    frames: &dyn FrameSource,
    container: ContainerKind,
    audio: Option<NativeAudioTrack>,
) -> Result<MediaInfo, String> {
    let fps = frames.fps();
    let (fps_num, fps_den) = fps_rational(fps);
    let codec = selected_codec(request, container);
    let mut encoder = VideoEncoder::new(request, fps, codec)?;
    let entry = encoder.isobmff_entry()?;
    let brand = if container == ContainerKind::Mov {
        Brand::Mov
    } else {
        Brand::Mp4
    };
    let mut options = WriterOptions::new(brand);
    options.movie_timescale = fps_num.max(1);
    if let Some(metadata) = frames.metadata() {
        options.metadata = metadata_entries(metadata);
    }
    let mut mux = Mp4Writer::new(Cursor::new(Vec::new()), options)
        .map_err(|error| format!("mp4: {error}"))?;
    let mut video_config = TrackConfig::new(entry, fps_num);
    if matches!(
        encoder,
        VideoEncoder::H264 { .. } | VideoEncoder::Hevc { .. }
    ) {
        // No reordering: decoded samples line up with presentation times.
        video_config.media_start = None;
    }
    let video_track = mux
        .add_track(video_config)
        .map_err(|error| format!("mp4: {error}"))?;

    let audio_codec = selected_audio_codec(request, container);
    let mut encoded_audio = match &audio {
        Some(track) if audio_codec != AudioCodec::Pcm => Some(native_audio::encode_packets(
            track,
            audio_codec,
            request.audio_bitrate,
        )?),
        _ => None,
    };
    let mut audio_track = None;
    let mut audio_samples: Vec<(Vec<u8>, u32)> = Vec::new();
    let mut pcm_bytes: Option<Vec<u8>> = None;
    if let Some(track) = &audio {
        match audio_codec {
            AudioCodec::Aac => {
                let encoded = encoded_audio.as_ref().unwrap();
                let mut entry = SampleEntry::aac(encoded.extradata.clone(), 2, 48_000);
                if let CodecConfig::Aac(config) = &mut entry.codec {
                    if let Some(kbps) = request.audio_bitrate {
                        config.avg_bitrate = kbps.saturating_mul(1000);
                        config.max_bitrate = config.avg_bitrate;
                    }
                }
                let mut config = TrackConfig::new(entry, 48_000);
                if encoded.priming > 0 {
                    config.media_start = Some(i64::from(encoded.priming));
                    config.roll_distance = Some(-1);
                }
                audio_track = Some(
                    mux.add_track(config)
                        .map_err(|error| format!("mp4 audio: {error}"))?,
                );
                let encoded = encoded_audio.take().unwrap();
                audio_samples = trim_audio_packets(encoded, track);
            }
            AudioCodec::Pcm => {
                let entry = SampleEntry::pcm(PcmConfig {
                    bits: 16,
                    float: false,
                    big_endian: false,
                    signed: true,
                    channels: 2,
                    sample_rate: 48_000.0,
                });
                audio_track = Some(
                    mux.add_track(TrackConfig::new(entry, 48_000))
                        .map_err(|error| format!("mp4 audio: {error}"))?,
                );
                pcm_bytes = Some(track.interleaved_s16le());
            }
            _ => unreachable!("handles() rejects unsupported audio codecs"),
        }
    }

    let mut audio_cursor = 0usize;
    let mut audio_elapsed = 0u64;
    let mut write_due_audio = |mux: &mut Mp4Writer<Cursor<Vec<u8>>>,
                               audio_track: Option<usize>,
                               until_seconds: f64|
     -> Result<(), String> {
        let Some(track_index) = audio_track else {
            return Ok(());
        };
        while audio_cursor < audio_samples.len() {
            let starts = audio_elapsed as f64 / 48_000.0;
            if starts > until_seconds {
                break;
            }
            let (data, duration) = &audio_samples[audio_cursor];
            mux.write_sample(
                track_index,
                WriteSample {
                    data,
                    duration: *duration,
                    composition_offset: 0,
                    is_sync: true,
                },
            )
            .map_err(|error| format!("mp4 audio: {error}"))?;
            audio_elapsed += u64::from(*duration);
            audio_cursor += 1;
        }
        Ok(())
    };

    let write_video_packets =
        |mux: &mut Mp4Writer<Cursor<Vec<u8>>>, packets: Vec<NativePacket>| -> Result<(), String> {
            for packet in packets {
                mux.write_sample(
                    video_track,
                    WriteSample {
                        data: &packet.data,
                        duration: fps_den,
                        composition_offset: packet.cto,
                        is_sync: packet.key,
                    },
                )
                .map_err(|error| format!("mp4 video: {error}"))?;
            }
            Ok(())
        };

    let total_frames = frames.frame_count();
    osb_core::progress::report("encode", 0.0, Some(total_frames as f64));
    crate::prefetch::for_each_frame(
        total_frames,
        frames.renders_ahead(),
        &|index| frames.render(index),
        |index, rgba| {
            let packets = encoder.encode(index, &rgba)?;
            write_video_packets(&mut mux, packets)?;
            let until = (index + 1) as f64 / fps;
            write_due_audio(&mut mux, audio_track, until)?;
            osb_core::progress::report("encode", (index + 1) as f64, Some(total_frames as f64));
            Ok::<(), String>(())
        },
    )?;
    let remaining = encoder.flush();
    write_video_packets(&mut mux, remaining)?;
    if let Some(track_index) = audio_track {
        if let Some(bytes) = pcm_bytes {
            mux.write_sample(
                track_index,
                WriteSample {
                    data: &bytes,
                    duration: 1,
                    composition_offset: 0,
                    is_sync: true,
                },
            )
            .map_err(|error| format!("mp4 audio: {error}"))?;
        }
        // Write any packets left after the final frame.
        while audio_cursor < audio_samples.len() {
            let (data, duration) = &audio_samples[audio_cursor];
            mux.write_sample(
                track_index,
                WriteSample {
                    data,
                    duration: *duration,
                    composition_offset: 0,
                    is_sync: true,
                },
            )
            .map_err(|error| format!("mp4 audio: {error}"))?;
            audio_cursor += 1;
        }
    }
    let mut bytes = mux
        .finish()
        .map_err(|error| format!("mp4: {error}"))?
        .into_inner();
    if let Some(path) = frames.thumbnail() {
        let thumbnail =
            osb_core::io::read(path).map_err(|error| format!("thumbnail {path}: {error}"))?;
        embed_mp4_cover_art(&mut bytes, &thumbnail)?;
    }
    if let Some(parent) = Path::new(&request.output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }
    osb_core::io::write(&request.output, &bytes).map_err(|error| error.to_string())?;
    let audio_codec_name = audio.as_ref().map(|_| match audio_codec {
        AudioCodec::Aac => "aac",
        AudioCodec::Pcm => "pcm_s16le",
        _ => "unknown",
    });
    Ok(MediaInfo {
        segments: Vec::new(),
        duration: frames.frame_count() as f64 / fps,
        width: request.width,
        height: request.height,
        format: if container == ContainerKind::Mov {
            "mov"
        } else {
            "mp4"
        }
        .to_string(),
        video_codec: Some(encoder.codec_name().to_string()),
        audio_codec: audio_codec_name.map(str::to_string),
    })
}

fn export_matroska(
    request: &StoryboardVideoRequest,
    frames: &dyn FrameSource,
    container: ContainerKind,
    audio: Option<NativeAudioTrack>,
) -> Result<MediaInfo, String> {
    let fps = frames.fps();
    let (fps_num, fps_den) = fps_rational(fps);
    let codec = selected_codec(request, container);
    let mut encoder = VideoEncoder::new(request, fps, codec)?;
    let Some(video_spec) = encoder.webm_track(request) else {
        return Err(format!("{codec:?} cannot be written to WebM"));
    };
    let mut tracks = vec![video_spec];
    let audio_codec = selected_audio_codec(request, container);
    let encoded_audio = match &audio {
        Some(track) => Some(native_audio::encode_packets(
            track,
            audio_codec,
            request.audio_bitrate,
        )?),
        None => None,
    };
    let audio_track = if let Some(encoded) = &encoded_audio {
        let mut spec = TrackSpec::new(TrackKind::Audio, "A_OPUS");
        spec.codec_private = encoded.extradata.clone();
        spec.default_duration_ns = Some(20_000_000);
        spec.codec_delay_ns = u64::from(encoded.priming) * 1_000_000_000 / 48_000;
        spec.seek_pre_roll_ns = 80_000_000;
        spec.audio = Some((48_000.0, 2, None));
        tracks.push(spec);
        Some(tracks.len() - 1)
    } else {
        None
    };
    let mut options = MuxOptions {
        doc_type: if container == ContainerKind::Webm {
            "webm".to_string()
        } else {
            "matroska".to_string()
        },
        timestamp_scale: 1_000_000,
        lacing: LacingMode::None,
        writing_app: format!("osbTK {}", env!("CARGO_PKG_VERSION")),
        ..Default::default()
    };
    if let Some(metadata) = frames.metadata() {
        if !metadata.title.is_empty() {
            options.title = Some(metadata.title.clone());
        } else if !metadata.title_unicode.is_empty() {
            options.title = Some(metadata.title_unicode.clone());
        }
    }
    let mut mux = MkvWriter::new(Cursor::new(Vec::new()), tracks, options)
        .map_err(|error| format!("matroska: {error}"))?;

    let audio_packets: Vec<(i64, Vec<u8>)> = match (&encoded_audio, audio_track) {
        (Some(encoded), Some(_)) => {
            let mut out = Vec::new();
            let priming = i64::from(encoded.priming);
            for packet in &encoded.packets {
                let pts_ns = ((i64::try_from(packet.pts).unwrap_or(i64::MAX) - priming) as i128
                    * 1_000_000_000
                    / 48_000) as i64;
                out.push((pts_ns.max(0), packet.data.clone()));
            }
            out
        }
        _ => Vec::new(),
    };
    let mut audio_cursor = 0usize;
    let write_audio_until = |mux: &mut MkvWriter<Cursor<Vec<u8>>>,
                             until_ns: i64,
                             audio_cursor: &mut usize|
     -> Result<(), String> {
        let Some(track_index) = audio_track else {
            return Ok(());
        };
        while *audio_cursor < audio_packets.len() {
            let (pts_ns, data) = &audio_packets[*audio_cursor];
            if *pts_ns > until_ns {
                break;
            }
            mux.write_frame(track_index, *pts_ns, true, data, None)
                .map_err(|error| format!("matroska audio: {error}"))?;
            *audio_cursor += 1;
        }
        Ok(())
    };

    let total_frames = frames.frame_count();
    osb_core::progress::report("encode", 0.0, Some(total_frames as f64));
    crate::prefetch::for_each_frame(
        total_frames,
        frames.renders_ahead(),
        &|index| frames.render(index),
        |index, rgba| {
            let packets = encoder.encode(index, &rgba)?;
            let frame_ns =
                (index as i128 * 1_000_000_000 * fps_den as i128 / fps_num.max(1) as i128) as i64;
            write_audio_until(&mut mux, frame_ns, &mut audio_cursor)?;
            for packet in packets {
                mux.write_frame(0, frame_ns, packet.key, &packet.data, None)
                    .map_err(|error| format!("matroska video: {error}"))?;
            }
            osb_core::progress::report("encode", (index + 1) as f64, Some(total_frames as f64));
            Ok::<(), String>(())
        },
    )?;
    for packet in encoder.flush() {
        let frame_ns = (frames.frame_count() as i128 * 1_000_000_000 * fps_den as i128
            / fps_num.max(1) as i128) as i64;
        mux.write_frame(0, frame_ns, packet.key, &packet.data, None)
            .map_err(|error| format!("matroska video: {error}"))?;
    }
    while audio_cursor < audio_packets.len() {
        if let Some(track_index) = audio_track {
            let (pts_ns, data) = &audio_packets[audio_cursor];
            mux.write_frame(track_index, *pts_ns, true, data, None)
                .map_err(|error| format!("matroska audio: {error}"))?;
        }
        audio_cursor += 1;
    }
    let mut bytes = mux
        .finish()
        .map_err(|error| format!("matroska: {error}"))?
        .into_inner();
    let metadata = frames.metadata();
    let thumbnail = match frames.thumbnail() {
        Some(path) => {
            Some(osb_core::io::read(path).map_err(|error| format!("thumbnail {path}: {error}"))?)
        }
        None => None,
    };
    if metadata.is_some() || thumbnail.is_some() {
        append_matroska_metadata(
            &mut bytes,
            metadata,
            thumbnail.as_deref(),
            frames.thumbnail_mime_type(),
        )?;
    }
    if let Some(parent) = Path::new(&request.output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }
    osb_core::io::write(&request.output, &bytes).map_err(|error| error.to_string())?;
    Ok(MediaInfo {
        segments: Vec::new(),
        duration: frames.frame_count() as f64 / fps,
        width: request.width,
        height: request.height,
        format: if container == ContainerKind::Webm {
            "webm"
        } else {
            "matroska"
        }
        .to_string(),
        video_codec: Some(encoder.codec_name().to_string()),
        audio_codec: audio.as_ref().map(|_| "opus".to_string()),
    })
}
