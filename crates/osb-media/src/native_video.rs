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

pub(crate) fn export(
    request: &StoryboardVideoRequest,
    frames: &StoryboardFrames,
) -> Result<MediaInfo, String> {
    let container = container_kind(&request.output)
        .ok_or_else(|| format!("unsupported video output path: {}", request.output))?;
    let audio = native_audio::mix_soundtrack(frames, request)?;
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
    push("cnam", title);
    push("cart", artist);
    push("ccmt", &metadata.version);
    push("cdes", &metadata.source);
    push("cprf", &metadata.creator);
    entries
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
    frames: &StoryboardFrames,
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
    if let Some(metadata) = &frames.metadata {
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
    for index in 0..total_frames {
        let rgba = frames.render(index);
        let packets = encoder.encode(index, &rgba)?;
        write_video_packets(&mut mux, packets)?;
        let until = (index + 1) as f64 / fps;
        write_due_audio(&mut mux, audio_track, until)?;
        osb_core::progress::report("encode", (index + 1) as f64, Some(total_frames as f64));
    }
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
    let bytes = mux
        .finish()
        .map_err(|error| format!("mp4: {error}"))?
        .into_inner();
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
    frames: &StoryboardFrames,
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
    if let Some(metadata) = &frames.metadata {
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
    for index in 0..total_frames {
        let rgba = frames.render(index);
        let packets = encoder.encode(index, &rgba)?;
        let frame_ns =
            (index as i128 * 1_000_000_000 * fps_den as i128 / fps_num.max(1) as i128) as i64;
        write_audio_until(&mut mux, frame_ns, &mut audio_cursor)?;
        for packet in packets {
            mux.write_frame(0, frame_ns, packet.key, &packet.data, None)
                .map_err(|error| format!("matroska video: {error}"))?;
        }
        osb_core::progress::report("encode", (index + 1) as f64, Some(total_frames as f64));
    }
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
    let bytes = mux
        .finish()
        .map_err(|error| format!("matroska: {error}"))?
        .into_inner();
    if let Some(parent) = Path::new(&request.output).parent() {
        if !parent.as_os_str().is_empty() {
            osb_core::io::create_dir_all(parent).map_err(|error| error.to_string())?;
        }
    }
    osb_core::io::write(&request.output, &bytes).map_err(|error| error.to_string())?;
    Ok(MediaInfo {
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
