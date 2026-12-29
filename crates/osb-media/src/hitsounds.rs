//! Mixes resolved beatmap hitsound events into a WAV track aligned to the
//! exported video timeline.

use std::collections::HashMap;
use std::path::{Path, PathBuf};

use osb_gameplay::types::hitsounds::{HitsoundMix, HitsoundSample};

const SAMPLE_RATE: u32 = 44_100;

/// A rendered hitsounds WAV ready to be mixed into the export.
pub(crate) struct HitsoundTrack {
    pub path: String,
    pub temp_path: PathBuf,
}

/// Renders `mix`'s events into a 44.1 kHz stereo WAV whose time zero matches
/// the exported video. `shift_ms` is the storyboard pre-roll shift and
/// `start_ms` the local start time of the video; event times are beatmap times
/// (with the gameplay audio offset already applied).
pub(crate) fn render_track(
    mix: &HitsoundMix,
    shift_ms: f64,
    start_ms: f64,
    duration_seconds: f64,
    ffmpeg: Option<&Path>,
) -> Result<Option<HitsoundTrack>, String> {
    if mix.events.is_empty() || duration_seconds <= 0.0 {
        return Ok(None);
    }
    let duration_frames = ((duration_seconds * SAMPLE_RATE as f64).ceil() as usize).max(1);
    let mut output = vec![0.0f32; duration_frames * 2];
    let mut decoded: HashMap<usize, Option<StereoPcm>> = HashMap::new();
    let mut any = false;
    for event in &mix.events {
        let video_ms = event.time + shift_ms - start_ms;
        if video_ms >= duration_seconds * 1000.0 {
            continue;
        }
        let pcm = decoded.entry(event.sample).or_insert_with(|| {
            mix.samples
                .get(event.sample)
                .and_then(|sample| decode_sample(sample, ffmpeg).ok())
        });
        let Some(pcm) = pcm else {
            continue;
        };
        if pcm.frames == 0 || pcm.samples.is_empty() {
            continue;
        }
        let start_frame = (video_ms / 1000.0 * SAMPLE_RATE as f64).round() as isize;
        let loop_frames = event
            .duration
            .map(|ms| (ms / 1000.0 * SAMPLE_RATE as f64).round().max(0.0) as usize);
        let total_frames = loop_frames.unwrap_or(pcm.frames);
        if total_frames == 0 {
            continue;
        }
        let volume = event.volume.clamp(0.0, 1.0) as f32;
        for index in 0..total_frames {
            let output_index = start_frame + index as isize;
            if output_index < 0 {
                continue;
            }
            let output_index = output_index as usize;
            if output_index >= duration_frames {
                break;
            }
            let source_index = if loop_frames.is_some() {
                index % pcm.frames
            } else {
                if index >= pcm.frames {
                    break;
                }
                index
            };
            output[output_index * 2] += pcm.samples[source_index * 2] * volume;
            output[output_index * 2 + 1] += pcm.samples[source_index * 2 + 1] * volume;
            any = true;
        }
    }
    let Some(bytes) = encode_wav(&output) else {
        return Ok(None);
    };
    if !any {
        return Ok(None);
    }
    let mut temp = osb_core::io::temp_path("osbtk-hitsounds");
    temp.set_extension("wav");
    let path = temp.to_string_lossy().into_owned();
    osb_core::io::write(&temp, &bytes).map_err(|error| format!("hitsounds: {error}"))?;
    Ok(Some(HitsoundTrack {
        path,
        temp_path: temp,
    }))
}

fn encode_wav(samples: &[f32]) -> Option<Vec<u8>> {
    let data_len = samples.len().checked_mul(2)?;
    let riff_len = u32::try_from(36usize.checked_add(data_len)?).ok()?;
    let data_len_u32 = u32::try_from(data_len).ok()?;
    let mut bytes = Vec::with_capacity(44 + data_len);
    bytes.extend_from_slice(b"RIFF");
    bytes.extend_from_slice(&riff_len.to_le_bytes());
    bytes.extend_from_slice(b"WAVE");
    bytes.extend_from_slice(b"fmt ");
    bytes.extend_from_slice(&16u32.to_le_bytes());
    bytes.extend_from_slice(&1u16.to_le_bytes());
    bytes.extend_from_slice(&2u16.to_le_bytes());
    bytes.extend_from_slice(&SAMPLE_RATE.to_le_bytes());
    bytes.extend_from_slice(&(SAMPLE_RATE * 4).to_le_bytes());
    bytes.extend_from_slice(&4u16.to_le_bytes());
    bytes.extend_from_slice(&16u16.to_le_bytes());
    bytes.extend_from_slice(b"data");
    bytes.extend_from_slice(&data_len_u32.to_le_bytes());
    for sample in samples {
        let value = (sample.clamp(-1.0, 1.0) * i16::MAX as f32).round() as i16;
        bytes.extend_from_slice(&value.to_le_bytes());
    }
    Some(bytes)
}

struct StereoPcm {
    frames: usize,
    /// Interleaved stereo f32 at 44.1 kHz.
    samples: Vec<f32>,
}

fn decode_sample(sample: &HitsoundSample, ffmpeg: Option<&Path>) -> Result<StereoPcm, String> {
    #[cfg(target_arch = "wasm32")]
    let _ = ffmpeg;
    let extension = if sample.extension.is_empty() {
        None
    } else {
        Some(sample.extension.trim_start_matches('.'))
    };
    if let Ok(pcm) = decode_native_audio(&sample.bytes, extension) {
        return Ok(pcm);
    }
    if sample.bytes.starts_with(b"RIFF") {
        if let Ok(pcm) = decode_wav(&sample.bytes) {
            return Ok(to_stereo_44k(&pcm));
        }
    }
    #[cfg(not(target_arch = "wasm32"))]
    if let Some(ffmpeg) = ffmpeg {
        if let Ok(pcm) = decode_with_ffmpeg(ffmpeg, sample) {
            return Ok(pcm);
        }
    }
    let pcm = decode_wav(&sample.bytes)?;
    Ok(to_stereo_44k(&pcm))
}

fn decode_native_audio(bytes: &[u8], extension: Option<&str>) -> Result<StereoPcm, String> {
    let (_, buffer) = craft_audio::decode(bytes, extension).map_err(|error| error.to_string())?;
    let channels = buffer.channels.len();
    if channels == 0 || buffer.sample_rate == 0 {
        return Err("decoded audio is empty".to_string());
    }
    let frames = buffer.frames();
    let mut samples = Vec::with_capacity(frames * channels);
    for frame in 0..frames {
        for channel in &buffer.channels {
            samples.push(channel[frame]);
        }
    }
    Ok(to_stereo_44k(&Pcm {
        sample_rate: buffer.sample_rate,
        channels,
        samples,
    }))
}

struct Pcm {
    sample_rate: u32,
    channels: usize,
    samples: Vec<f32>,
}

fn decode_wav(bytes: &[u8]) -> Result<Pcm, String> {
    if bytes.len() < 12 || &bytes[0..4] != b"RIFF" || &bytes[8..12] != b"WAVE" {
        return Err("not a WAV file".to_string());
    }
    let mut offset = 12usize;
    let mut format: Option<(u16, usize, u32, usize)> = None;
    let mut data: Option<&[u8]> = None;
    while offset + 8 <= bytes.len() {
        let id = &bytes[offset..offset + 4];
        let size = u32::from_le_bytes([
            bytes[offset + 4],
            bytes[offset + 5],
            bytes[offset + 6],
            bytes[offset + 7],
        ]) as usize;
        offset += 8;
        let end = offset.saturating_add(size).min(bytes.len());
        let chunk = &bytes[offset..end];
        if id == b"fmt " && chunk.len() >= 16 {
            let mut tag = u16::from_le_bytes([chunk[0], chunk[1]]);
            let channels = u16::from_le_bytes([chunk[2], chunk[3]]) as usize;
            let sample_rate = u32::from_le_bytes([chunk[4], chunk[5], chunk[6], chunk[7]]);
            let bits = u16::from_le_bytes([chunk[14], chunk[15]]) as usize;
            if tag == 0xFFFE && chunk.len() >= 26 {
                tag = u16::from_le_bytes([chunk[24], chunk[25]]);
            }
            format = Some((tag, channels, sample_rate, bits));
        } else if id == b"data" {
            data = Some(chunk);
            break;
        }
        offset = offset.saturating_add(size + (size & 1));
    }
    let (tag, channels, sample_rate, bits) =
        format.ok_or_else(|| "WAV has no fmt chunk".to_string())?;
    let data = data.ok_or_else(|| "WAV has no data chunk".to_string())?;
    if channels == 0 || sample_rate == 0 {
        return Err("invalid WAV format".to_string());
    }
    let width = bits / 8;
    if width == 0 {
        return Err("invalid WAV bit depth".to_string());
    }
    let frame_bytes = width * channels;
    if frame_bytes == 0 {
        return Err("invalid WAV block size".to_string());
    }
    let frames = data.len() / frame_bytes;
    let mut samples = Vec::with_capacity(frames * channels);
    for frame in 0..frames {
        for channel in 0..channels {
            let start = frame * frame_bytes + channel * width;
            let value = match (tag, width) {
                (1, 1) => (data[start] as f32 - 128.0) / 128.0,
                (1, 2) => i16::from_le_bytes([data[start], data[start + 1]]) as f32 / 32768.0,
                (1, 3) => {
                    let raw = i32::from_le_bytes([
                        data[start],
                        data[start + 1],
                        data[start + 2],
                        if data[start + 2] & 0x80 != 0 { 0xFF } else { 0 },
                    ]);
                    raw as f32 / 8_388_608.0
                }
                (1, 4) => {
                    let raw = i32::from_le_bytes([
                        data[start],
                        data[start + 1],
                        data[start + 2],
                        data[start + 3],
                    ]);
                    raw as f32 / 2_147_483_648.0
                }
                (3, 4) => f32::from_le_bytes([
                    data[start],
                    data[start + 1],
                    data[start + 2],
                    data[start + 3],
                ]),
                (3, 8) => f64::from_le_bytes([
                    data[start],
                    data[start + 1],
                    data[start + 2],
                    data[start + 3],
                    data[start + 4],
                    data[start + 5],
                    data[start + 6],
                    data[start + 7],
                ]) as f32,
                _ => return Err(format!("unsupported WAV format {tag} at {bits} bits")),
            };
            samples.push(value);
        }
    }
    Ok(Pcm {
        sample_rate,
        channels,
        samples,
    })
}

fn to_stereo_44k(pcm: &Pcm) -> StereoPcm {
    let frames = pcm.samples.len() / pcm.channels;
    let output_frames =
        ((frames as f64) * SAMPLE_RATE as f64 / pcm.sample_rate as f64).ceil() as usize;
    if output_frames == 0 {
        return StereoPcm {
            frames: 0,
            samples: Vec::new(),
        };
    }
    let mut samples = Vec::with_capacity(output_frames * 2);
    let step = pcm.sample_rate as f64 / SAMPLE_RATE as f64;
    let sample_at = |frame: usize, channel: usize| -> f32 {
        let frame = frame.min(frames.saturating_sub(1));
        let source_channel = channel.min(pcm.channels - 1);
        pcm.samples[frame * pcm.channels + source_channel]
    };
    for out in 0..output_frames {
        let position = out as f64 * step;
        let index = position.floor() as usize;
        let fraction = (position - index as f64) as f32;
        let next = index + 1;
        if pcm.channels == 1 {
            let value = sample_at(index, 0) * (1.0 - fraction) + sample_at(next, 0) * fraction;
            samples.push(value);
            samples.push(value);
        } else {
            for channel in 0..2 {
                let value = sample_at(index, channel) * (1.0 - fraction)
                    + sample_at(next, channel) * fraction;
                samples.push(value);
            }
        }
    }
    StereoPcm {
        frames: output_frames,
        samples,
    }
}

#[cfg(not(target_arch = "wasm32"))]
fn decode_with_ffmpeg(ffmpeg: &Path, sample: &HitsoundSample) -> Result<StereoPcm, String> {
    use std::process::{Command, Stdio};
    let mut temp = osb_core::io::temp_path("osbtk-hitsound-sample");
    if !sample.extension.is_empty() {
        temp.set_extension(&sample.extension);
    }
    osb_core::io::write(&temp, &sample.bytes).map_err(|error| error.to_string())?;
    let output = Command::new(ffmpeg)
        .args([
            "-v",
            "error",
            "-i",
            &temp.to_string_lossy(),
            "-f",
            "f32le",
            "-ac",
            "2",
            "-ar",
            "44100",
            "pipe:1",
        ])
        .stdout(Stdio::piped())
        .stderr(Stdio::null())
        .output();
    let _ = osb_core::io::remove_file(&temp);
    let output = output.map_err(|error| error.to_string())?;
    if !output.status.success() {
        return Err("ffmpeg could not decode the hitsound sample".to_string());
    }
    let bytes = output.stdout;
    let (chunks, _) = bytes.as_chunks::<8>();
    let frames = chunks.len();
    let mut samples = Vec::with_capacity(frames * 2);
    for chunk in chunks {
        samples.push(f32::from_le_bytes([chunk[0], chunk[1], chunk[2], chunk[3]]));
        samples.push(f32::from_le_bytes([chunk[4], chunk[5], chunk[6], chunk[7]]));
    }
    Ok(StereoPcm { frames, samples })
}

#[cfg(test)]
mod tests {
    use super::*;
    use osb_gameplay::types::hitsounds::{HitsoundEvent, HitsoundMix};

    fn mono_wav() -> Vec<u8> {
        let samples: Vec<i16> = (0..4410)
            .map(|i| if i % 2 == 0 { 16384 } else { -16384 })
            .collect();
        let data_len = (samples.len() * 2) as u32;
        let mut bytes = Vec::new();
        bytes.extend_from_slice(b"RIFF");
        bytes.extend_from_slice(&(36 + data_len).to_le_bytes());
        bytes.extend_from_slice(b"WAVE");
        bytes.extend_from_slice(b"fmt ");
        bytes.extend_from_slice(&16u32.to_le_bytes());
        bytes.extend_from_slice(&1u16.to_le_bytes());
        bytes.extend_from_slice(&1u16.to_le_bytes());
        bytes.extend_from_slice(&44_100u32.to_le_bytes());
        bytes.extend_from_slice(&(44_100u32 * 2).to_le_bytes());
        bytes.extend_from_slice(&2u16.to_le_bytes());
        bytes.extend_from_slice(&16u16.to_le_bytes());
        bytes.extend_from_slice(b"data");
        bytes.extend_from_slice(&data_len.to_le_bytes());
        for sample in samples {
            bytes.extend_from_slice(&sample.to_le_bytes());
        }
        bytes
    }

    #[test]
    fn renders_events_aligned_to_the_video_timeline() {
        let mix = HitsoundMix {
            samples: vec![HitsoundSample {
                name: "test.wav".to_string(),
                extension: "wav".to_string(),
                bytes: mono_wav(),
            }],
            events: vec![HitsoundEvent {
                time: 0.0,
                sample: 0,
                volume: 0.5,
                duration: None,
            }],
        };
        // Event at beatmap time 0, pre-roll shift 500ms, video starts at local 200ms
        // => event lands at video time 300ms.
        let track = render_track(&mix, 500.0, 200.0, 0.6, None)
            .unwrap()
            .unwrap();
        struct TempFileGuard(std::path::PathBuf);
        impl Drop for TempFileGuard {
            fn drop(&mut self) {
                let _ = osb_core::io::remove_file(&self.0);
            }
        }
        let _cleanup = TempFileGuard(track.temp_path.clone());
        let bytes = osb_core::io::read(&track.path).unwrap();
        let wav = decode_wav(&bytes).unwrap();
        assert_eq!(wav.channels, 2);
        assert_eq!(wav.sample_rate, 44_100);
        let frame = 13_230usize; // 300ms
        assert!(wav.samples[frame * 2].abs() > 0.05);
        assert!(wav.samples[frame * 2 + 1].abs() > 0.05);
        assert!(wav.samples[0].abs() < 1e-6);
    }
}
