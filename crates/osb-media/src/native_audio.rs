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
            any |= mix_music(
                &source,
                frames.audio_start,
                frames.audio_rate,
                frames.audio_pitch_shift,
                &mut left,
                &mut right,
            );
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

/// Mixes the decoded music into the output timeline the way osu!'s gameplay
/// clock plays the track. `audio_start` is the track time (seconds) at output
/// time zero; a negative value delays the music by `-audio_start / rate`
/// output seconds. At `rate` 1 the track is copied. With a rate mod the track
/// plays `rate` times as fast: Nightcore/Daycore (`pitch_shift`) resample it,
/// raising or lowering the pitch the way osu! adjusts the track frequency;
/// DoubleTime/HalfTime time-stretch it and keep the pitch, the way osu!
/// adjusts the track tempo.
pub(crate) fn mix_music(
    source: &NativeAudioTrack,
    audio_start: f64,
    rate: f64,
    pitch_shift: bool,
    left: &mut [f32],
    right: &mut [f32],
) -> bool {
    let rate = rate.max(1e-6);
    let sample_rate = f64::from(source.sample_rate);
    let track_start = audio_start * sample_rate;
    let (delay, track_start) = if track_start >= 0.0 {
        (0usize, track_start)
    } else {
        (((-track_start / rate).round()) as usize, 0.0)
    };
    let output_len = left.len().min(right.len());
    if delay >= output_len || source.channels.len() < 2 {
        return false;
    }
    let (out_left, out_right) = (&mut left[delay..output_len], &mut right[delay..output_len]);
    if (rate - 1.0).abs() <= 1e-9 || pitch_shift {
        resample_into(source, track_start, rate, out_left, out_right)
    } else {
        stretch_into(source, track_start, rate, out_left, out_right)
    }
}

/// Reads the track from `track_start` (samples) at `rate` source samples per
/// output sample with linear interpolation: a plain copy at rate 1, a pitch
/// change otherwise.
fn resample_into(
    source: &NativeAudioTrack,
    track_start: f64,
    rate: f64,
    left: &mut [f32],
    right: &mut [f32],
) -> bool {
    let length = source.frames();
    let mut any = false;
    for (index, (l, r)) in left.iter_mut().zip(right.iter_mut()).enumerate() {
        let position = track_start + index as f64 * rate;
        if position >= length.saturating_sub(1) as f64 {
            break;
        }
        let whole = position.floor() as usize;
        let fraction = (position - whole as f64) as f32;
        let sample = |channel: &[f32]| {
            let a = channel.get(whole).copied().unwrap_or(0.0);
            let b = channel.get(whole + 1).copied().unwrap_or(a);
            a + (b - a) * fraction
        };
        *l += sample(&source.channels[0]);
        *r += sample(&source.channels[1]);
        any = true;
    }
    any
}

/// Plays the track from `track_start` (samples) `rate` times as fast without
/// changing its pitch (WSOLA). Output sample `n` follows track sample
/// `track_start + n * rate`: grain `k` sits near `track_start - hop + k * hop * rate`,
/// so each output hop starts on the previous grain at its nominal track time.
fn stretch_into(
    source: &NativeAudioTrack,
    track_start: f64,
    rate: f64,
    left: &mut [f32],
    right: &mut [f32],
) -> bool {
    let length = source.frames();
    let start = track_start.round() as i64;
    if start >= length as i64 {
        return false;
    }
    let wsola = craft_audio_dsp::stretch::Wsola::new(source.sample_rate);
    let hop = wsola.hop();
    let hop_i = hop as i64;
    let guide: Vec<f32> = source.channels[0][..length]
        .iter()
        .zip(&source.channels[1][..length])
        .map(|(l, r)| (l + r) * 0.5)
        .collect();
    let read = |channel: &[f32], from: i64, out: &mut Vec<f32>| {
        out.clear();
        out.extend((0..hop_i).map(|t| {
            let index = from + t;
            if index < 0 {
                0.0
            } else {
                channel.get(index as usize).copied().unwrap_or(0.0)
            }
        }));
    };
    let (mut prev, mut cur, mut mixed) = (
        Vec::with_capacity(hop),
        Vec::with_capacity(hop),
        vec![0.0f32; hop],
    );
    let mut previous = start - hop_i;
    let mut any = false;
    let output_len = left.len().min(right.len());
    let mut k = 1i64;
    loop {
        let out_start = ((k - 1) as usize) * hop;
        if out_start >= output_len || previous + hop_i >= length as i64 {
            break;
        }
        let nominal = start - hop_i + (k as f64 * hop as f64 * rate).round() as i64;
        let grain = wsola.align(&guide, previous + hop_i, nominal);
        let out_end = (out_start + hop).min(output_len);
        for (channel, out) in [
            (&source.channels[0], &mut *left),
            (&source.channels[1], &mut *right),
        ] {
            read(channel, previous + hop_i, &mut prev);
            read(channel, grain, &mut cur);
            wsola.overlap(&prev, &cur, &mut mixed);
            for (o, m) in out[out_start..out_end].iter_mut().zip(&mixed) {
                *o += *m;
            }
        }
        any = true;
        previous = grain;
        k += 1;
    }
    any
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

#[cfg(test)]
mod tests {
    use super::*;

    const RATE: f64 = 48_000.0;

    fn track(channel: Vec<f32>) -> NativeAudioTrack {
        NativeAudioTrack {
            sample_rate: 48_000,
            channels: vec![channel.clone(), channel],
        }
    }

    fn sine(freq: f64, seconds: f64) -> Vec<f32> {
        (0..(seconds * RATE) as usize)
            .map(|i| (2.0 * std::f64::consts::PI * freq * i as f64 / RATE).sin() as f32 * 0.5)
            .collect()
    }

    fn frequency(samples: &[f32]) -> f64 {
        let crossings = samples
            .windows(2)
            .filter(|w| w[0] < 0.0 && w[1] >= 0.0)
            .count();
        crossings as f64 * RATE / samples.len() as f64
    }

    fn rms(samples: &[f32]) -> f64 {
        (samples.iter().map(|v| f64::from(*v).powi(2)).sum::<f64>() / samples.len().max(1) as f64)
            .sqrt()
    }

    #[test]
    fn decodes_every_audio_format_the_toolkit_writes() {
        let tone = sine(440.0, 1.0);
        let buffer = craft_audio::AudioBuffer {
            sample_rate: 48_000,
            channels: vec![tone.clone(), tone],
        };
        let mut failures = Vec::new();
        for format in craft_audio::EncodeFormat::ALL {
            if !format.is_built() {
                continue;
            }
            let extension = format.extension();
            let bytes =
                match craft_audio::encode(&buffer, &craft_audio::EncodeOptions::new(*format)) {
                    Ok(bytes) => bytes,
                    Err(error) => {
                        failures.push(format!("{extension}: encode {error}"));
                        continue;
                    }
                };
            match decode_bytes_to_stereo_48k(&bytes, Some(extension)) {
                Ok(track) if rms(&track.channels[0]) > 0.2 => {}
                Ok(_) => failures.push(format!("{extension}: decoded silence")),
                Err(error) => failures.push(format!("{extension}: decode {error}")),
            }
        }
        assert!(failures.is_empty(), "{failures:?}");
    }

    #[test]
    fn rate_mods_seek_the_track_in_track_time() {
        // A ramp makes the sample value its own track position.
        let ramp = track((0..(4.0 * RATE) as usize).map(|i| i as f32).collect());
        let (mut left, mut right) = (vec![0.0f32; 4800], vec![0.0f32; 4800]);
        // Nightcore (pitch shift) from track second 1: output n reads 48000 + 1.5n.
        assert!(mix_music(&ramp, 1.0, 1.5, true, &mut left, &mut right));
        assert!((left[0] - 48_000.0).abs() < 1e-3, "{}", left[0]);
        assert!((left[100] - 48_150.0).abs() < 1e-3, "{}", left[100]);
    }

    #[test]
    fn negative_start_delays_the_music_in_output_time() {
        let tone = track(sine(440.0, 2.0));
        let (mut left, mut right) = (vec![0.0f32; 48_000], vec![0.0f32; 48_000]);
        // Track time -0.5 s at DT: the music starts 0.5 / 1.5 s into the output.
        assert!(mix_music(&tone, -0.5, 1.5, false, &mut left, &mut right));
        assert!(left[..15_900].iter().all(|v| *v == 0.0));
        assert!(rms(&left[17_000..30_000]) > 0.2);
    }

    #[test]
    fn double_time_keeps_the_pitch_and_nightcore_raises_it() {
        let tone = track(sine(440.0, 6.0));
        let (mut left, mut right) = (vec![0.0f32; 96_000], vec![0.0f32; 96_000]);
        assert!(mix_music(&tone, 0.5, 1.5, false, &mut left, &mut right));
        let dt = frequency(&left[4_800..90_000]);
        assert!((dt - 440.0).abs() < 8.0, "DoubleTime pitch {dt}");
        assert!(rms(&left[4_800..90_000]) > 0.3);

        let (mut left, mut right) = (vec![0.0f32; 96_000], vec![0.0f32; 96_000]);
        assert!(mix_music(&tone, 0.5, 1.5, true, &mut left, &mut right));
        let nc = frequency(&left[4_800..90_000]);
        assert!((nc - 660.0).abs() < 8.0, "Nightcore pitch {nc}");
    }

    #[test]
    fn double_time_follows_the_track_at_one_and_a_half_speed() {
        // Silence, then a tone from track second 3: at DT it starts 2 s into the output.
        let mut channel = vec![0.0f32; (3.0 * RATE) as usize];
        channel.extend(sine(440.0, 3.0));
        let source = track(channel);
        let (mut left, mut right) = (vec![0.0f32; 4 * 48_000], vec![0.0f32; 4 * 48_000]);
        assert!(mix_music(&source, 0.0, 1.5, false, &mut left, &mut right));
        let onset = left.iter().position(|v| v.abs() > 0.05).unwrap() as f64 / RATE;
        assert!((onset - 2.0).abs() < 0.03, "onset {onset}");
    }
}
