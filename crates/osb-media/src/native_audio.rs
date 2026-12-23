//! Native audio decoding, soundtrack mixing and packet encoding for storyboard exports.

use osb_api::media::{AudioCodec, StoryboardVideoRequest};

use crate::video::StoryboardFrames;

/// Planar stereo f32 audio at 48 kHz.
pub(crate) struct NativeAudioTrack {
    pub sample_rate: u32,
    pub channels: Vec<Vec<f32>>,
}

impl NativeAudioTrack {
    pub fn frames(&self) -> usize {
        self.channels.iter().map(Vec::len).min().unwrap_or(0)
    }

    pub fn interleaved_s16le(&self) -> Vec<u8> {
        let frames = self.frames();
        let channels = self.channels.len();
        let mut out = Vec::with_capacity(frames * channels * 2);
        for frame in 0..frames {
            for channel in &self.channels {
                let value = (channel[frame].clamp(-1.0, 1.0) * i16::MAX as f32).round() as i16;
                out.extend_from_slice(&value.to_le_bytes());
            }
        }
        out
    }
}

/// Builds the mixed stereo soundtrack (48 kHz) aligned to the exported video timeline.
pub(crate) fn mix_soundtrack(
    frames: &StoryboardFrames,
    _request: &StoryboardVideoRequest,
) -> Result<Option<NativeAudioTrack>, String> {
    if frames.audio_path.is_none() && frames.hitsound_path.is_none() {
        return Ok(None);
    }
    let duration = frames.frame_count() as f64 / frames.fps;
    if !(duration.is_finite() && duration > 0.0) {
        return Ok(None);
    }
    let output_frames = ((duration * 48_000.0).ceil() as usize).max(1);
    let mut left = vec![0.0f32; output_frames];
    let mut right = vec![0.0f32; output_frames];
    let mut any = false;

    if let Some(path) = &frames.audio_path {
        if let Ok(source) = decode_file_to_stereo_48k(path) {
            let rate = frames.audio_rate.max(1e-6);
            let start_output = frames.audio_start / rate;
            let (delay_frames, source_start) = if start_output >= 0.0 {
                (0usize, start_output * 48_000.0)
            } else {
                (((-start_output * 48_000.0).round()) as usize, 0.0)
            };
            let length = source.channels[0].len();
            for out_index in delay_frames..output_frames {
                let source_position = source_start + (out_index - delay_frames) as f64 * rate;
                if source_position >= length.saturating_sub(1) as f64 {
                    break;
                }
                if source_position < 0.0 {
                    continue;
                }
                let index = source_position.floor() as usize;
                let fraction = (source_position - index as f64) as f32;
                let sample = |channel: &[f32]| {
                    let a = channel.get(index).copied().unwrap_or(0.0);
                    let b = channel.get(index + 1).copied().unwrap_or(a);
                    a + (b - a) * fraction
                };
                left[out_index] += sample(&source.channels[0]);
                right[out_index] += sample(&source.channels[1]);
                any = true;
            }
        }
    }

    if let Some(path) = &frames.hitsound_path {
        if let Ok(hitsounds) = decode_file_to_stereo_48k(path) {
            let length = hitsounds.channels[0].len().min(output_frames);
            for index in 0..length {
                left[index] += hitsounds.channels[0][index];
                right[index] += hitsounds.channels[1][index];
                any = true;
            }
        }
    }

    if !any {
        return Ok(None);
    }
    Ok(Some(NativeAudioTrack {
        sample_rate: 48_000,
        channels: vec![left, right],
    }))
}

fn decode_file_to_stereo_48k(path: &str) -> Result<NativeAudioTrack, String> {
    let bytes = osb_core::io::read(path).map_err(|error| error.to_string())?;
    let extension = std::path::Path::new(path)
        .extension()
        .and_then(|value| value.to_str());
    decode_bytes_to_stereo_48k(&bytes, extension)
}

fn decode_bytes_to_stereo_48k(
    bytes: &[u8],
    extension: Option<&str>,
) -> Result<NativeAudioTrack, String> {
    let (_, buffer) = craft_audio::decode(bytes, extension).map_err(|error| error.to_string())?;
    if buffer.sample_rate == 0 || buffer.channels.is_empty() {
        return Err("decoded audio is empty".to_string());
    }
    let frames = buffer.frames();
    let channel = |index: usize| -> &[f32] {
        buffer
            .channels
            .get(index)
            .or_else(|| buffer.channels.first())
            .map(Vec::as_slice)
            .unwrap_or(&[])
    };
    let source_left = channel(0);
    let source_right = channel(1.min(buffer.channels.len().saturating_sub(1)));
    if buffer.sample_rate == 48_000 {
        return Ok(NativeAudioTrack {
            sample_rate: 48_000,
            channels: vec![
                source_left.iter().take(frames).copied().collect(),
                source_right.iter().take(frames).copied().collect(),
            ],
        });
    }
    let step = buffer.sample_rate as f64 / 48_000.0;
    let output_frames = ((frames as f64) / step).ceil().max(1.0) as usize;
    let mut left = Vec::with_capacity(output_frames);
    let mut right = Vec::with_capacity(output_frames);
    let sample_at = |source: &[f32], index: usize| -> f32 {
        source
            .get(index.min(frames.saturating_sub(1)))
            .copied()
            .unwrap_or(0.0)
    };
    for out in 0..output_frames {
        let position = out as f64 * step;
        let index = position.floor() as usize;
        let fraction = (position - index as f64) as f32;
        let interpolate = |source: &[f32]| {
            let a = sample_at(source, index);
            let b = sample_at(source, index + 1);
            a + (b - a) * fraction
        };
        left.push(interpolate(source_left));
        right.push(interpolate(source_right));
    }
    Ok(NativeAudioTrack {
        sample_rate: 48_000,
        channels: vec![left, right],
    })
}

pub(crate) struct EncodedAudio {
    pub packets: Vec<craft_audio::EncodedPacket>,
    pub priming: u32,
    pub extradata: Vec<u8>,
}

/// Encodes the mixed soundtrack to packets for a container muxer.
pub(crate) fn encode_packets(
    audio: &NativeAudioTrack,
    codec: AudioCodec,
    bitrate_kbps: Option<u32>,
) -> Result<EncodedAudio, String> {
    let (codec_id, format) = match codec {
        AudioCodec::Aac => (craft_audio::CodecId::Aac, craft_audio::EncodeFormat::Aac),
        AudioCodec::Opus => (craft_audio::CodecId::Opus, craft_audio::EncodeFormat::Ogg),
        other => {
            return Err(format!(
                "native audio encoding does not support {other:?}; use AAC or Opus"
            ))
        }
    };
    let mut options = craft_audio::EncodeOptions::new(format);
    if let Some(kbps) = bitrate_kbps {
        options = options.with_bitrate(kbps.saturating_mul(1000).max(6000));
    }
    let channels = u16::try_from(audio.channels.len()).map_err(|error| error.to_string())?;
    let mut encoder =
        craft_audio::PacketEncoder::new(codec_id, &options, audio.sample_rate, channels)
            .map_err(|error| error.to_string())?;
    let frames = audio.frames();
    let mut packets = encoder
        .encode(&audio.channels, frames)
        .map_err(|error| error.to_string())?;
    packets.extend(encoder.finish().map_err(|error| error.to_string())?);
    let priming = encoder.priming();
    let extradata = encoder.extradata();
    Ok(EncodedAudio {
        packets,
        priming,
        extradata,
    })
}
