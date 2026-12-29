use rustfft::num_complex::Complex;
use rustfft::FftPlanner;

use crate::animations::OsbEasing;
use crate::error::{RuntimeError, RuntimeResult};

/// A mono audio buffer with FFT support.
#[derive(Debug, Clone)]
pub struct AudioBuffer {
    sample_rate: u32,
    samples: Vec<f32>,
}

const FFT_SIZE: usize = 4096;

impl AudioBuffer {
    pub fn from_mono(sample_rate: u32, samples: Vec<f32>) -> Self {
        AudioBuffer {
            sample_rate,
            samples,
        }
    }

    pub fn sample_rate(&self) -> u32 {
        self.sample_rate
    }

    pub fn samples(&self) -> &[f32] {
        &self.samples
    }

    pub fn duration(&self) -> f64 {
        if self.sample_rate == 0 {
            0.0
        } else {
            self.samples.len() as f64 / self.sample_rate as f64
        }
    }

    /// Loads a 16-bit or 32-bit float PCM WAV file, down-mixed to mono.
    pub fn from_wav_file(path: impl AsRef<std::path::Path>) -> RuntimeResult<Self> {
        let bytes = osb_core::io::read(path)?;
        parse_wav(&bytes)
    }

    /// Decodes a WAV file once per path and modification time and shares the
    /// buffer, so per-frame FFT sampling does not re-read and re-decode it.
    pub fn from_wav_file_cached(
        path: impl AsRef<std::path::Path>,
    ) -> RuntimeResult<std::sync::Arc<Self>> {
        use std::path::PathBuf;
        use std::sync::{Arc, Mutex, OnceLock};

        /// Decoded songs are large; keep only the few most recently decoded.
        const CAPACITY: usize = 4;
        type Cache = Mutex<Vec<((PathBuf, u64), Arc<AudioBuffer>)>>;
        static CACHE: OnceLock<Cache> = OnceLock::new();

        let path = path.as_ref();
        let key = (
            path.to_path_buf(),
            osb_core::io::modified_ms(path)
                .map(f64::to_bits)
                .unwrap_or(0),
        );
        let cache = CACHE.get_or_init(|| Mutex::new(Vec::new()));
        if let Ok(mut entries) = cache.lock() {
            if let Some(position) = entries.iter().position(|(entry, _)| *entry == key) {
                let entry = entries.remove(position);
                let buffer = Arc::clone(&entry.1);
                entries.push(entry);
                return Ok(buffer);
            }
        }
        let buffer = Arc::new(Self::from_wav_file(path)?);
        if let Ok(mut entries) = cache.lock() {
            entries.retain(|(entry, _)| entry.0 != key.0);
            if entries.len() >= CAPACITY {
                entries.remove(0);
            }
            entries.push((key, Arc::clone(&buffer)));
        }
        Ok(buffer)
    }

    /// FFT magnitudes at `time` (milliseconds).
    ///
    /// Returns `magnitudes` normalized bins (`0.0..=1.0`) after applying `easing`;
    /// bins whose frequency fraction exceeds `cutoff` are zeroed when `cutoff > 0`.
    pub fn get_fft(
        &self,
        time_ms: f64,
        magnitudes: usize,
        easing: OsbEasing,
        cutoff: f64,
    ) -> Vec<f64> {
        let mut bins = vec![0.0f32; magnitudes];
        if self.samples.is_empty() || magnitudes == 0 {
            return bins.into_iter().map(f64::from).collect();
        }
        let start = ((time_ms / 1000.0) * self.sample_rate as f64) as isize;
        let mut window = vec![Complex::new(0.0f32, 0.0); FFT_SIZE];
        for (i, slot) in window.iter_mut().enumerate() {
            let index = start + i as isize;
            let sample = if index >= 0 && (index as usize) < self.samples.len() {
                self.samples[index as usize]
            } else {
                0.0
            };
            let hann =
                0.5 - 0.5 * (2.0 * std::f32::consts::PI * i as f32 / (FFT_SIZE - 1) as f32).cos();
            *slot = Complex::new(sample * hann, 0.0);
        }

        let mut planner = FftPlanner::<f32>::new();
        let fft = planner.plan_fft_forward(FFT_SIZE);
        fft.process(&mut window);

        let nyquist = FFT_SIZE / 2;
        let scale = 2.0 / FFT_SIZE as f32;
        for (bin, output) in bins.iter_mut().enumerate() {
            let index = ((bin + 1) * nyquist) / magnitudes;
            let magnitude = window[index.min(nyquist)].norm() * scale;
            *output = magnitude.clamp(0.0, 1.0);
        }

        for value in &mut bins {
            *value = easing.apply(*value);
        }

        if cutoff > 0.0 {
            let limit = (cutoff.clamp(0.0, 1.0) * magnitudes as f64) as usize;
            for value in bins.iter_mut().skip(limit) {
                *value = 0.0;
            }
        }

        bins.into_iter().map(f64::from).collect()
    }

    /// The audio sample rate in hertz (`GetFftFrequency` without a custom
    /// frequency override).
    pub fn frequency(&self) -> f64 {
        if self.sample_rate == 0 {
            44_100.0
        } else {
            self.sample_rate as f64
        }
    }

    /// Advanced spectrum sampling matching the effect script's
    /// `GetFft(time, magnitudes, path, easing, frequencyCutOff, splitChannels,
    /// stretch, fftOptions, lengthMultiplier)` behavior.
    #[allow(clippy::too_many_arguments)]
    pub fn get_fft_advanced(
        &self,
        time_ms: f64,
        magnitudes: usize,
        easing: OsbEasing,
        frequency_cutoff_hz: f64,
        split_channels: bool,
        stretch: f64,
        floating_point_values: usize,
        length_multiplier: usize,
    ) -> Vec<f64> {
        let multiplier = length_multiplier.max(1);
        let result_len = magnitudes * multiplier;
        let bins = floating_point_values.max(2);
        let mut raw = self.get_fft(time_ms, bins, OsbEasing::None, 0.0);
        if split_channels {
            let mut split = Vec::with_capacity(raw.len() * 2);
            for value in raw {
                split.push(value);
                split.push(value);
            }
            raw = split;
        }
        if raw.is_empty() || result_len == 0 {
            return vec![0.0; result_len];
        }
        let stretch = if stretch > 0.0 { stretch } else { 1.0 };
        let used_len = if frequency_cutoff_hz > 0.0 {
            let frequency = self.frequency();
            ((frequency_cutoff_hz / (frequency / 2.0)) * (raw.len() as f64) * stretch)
                .floor()
                .max(1.0) as usize
        } else {
            raw.len()
        };
        let used_len = used_len.min(raw.len()).max(1);
        let mut result = Vec::with_capacity(result_len);
        let mut base_index = 0usize;
        for i in 0..result_len {
            let progress = if result_len == 0 {
                0.0
            } else {
                easing.apply((i as f64 / result_len as f64) as f32) as f64
            };
            let target = (progress * used_len as f64) as usize;
            let index = (base_index + 1).max(target).min(used_len.saturating_sub(1));
            result.push(raw.get(index).copied().unwrap_or(0.0));
            base_index = index;
        }
        result
    }
}

fn parse_wav(bytes: &[u8]) -> RuntimeResult<AudioBuffer> {
    if bytes.len() < 12 || &bytes[0..4] != b"RIFF" || &bytes[8..12] != b"WAVE" {
        return Err(RuntimeError::Asset("not a RIFF/WAVE file".into()));
    }
    let mut cursor = 12;
    let mut channels = 1u16;
    let mut sample_rate = 44100u32;
    let mut bits = 16u16;
    let mut format = 1u16;
    let mut data: Option<&[u8]> = None;

    while cursor + 8 <= bytes.len() {
        let id = &bytes[cursor..cursor + 4];
        let size = u32::from_le_bytes(bytes[cursor + 4..cursor + 8].try_into().unwrap()) as usize;
        let body = cursor + 8;
        if id == b"fmt " && body + 16 <= bytes.len() {
            format = u16::from_le_bytes(bytes[body..body + 2].try_into().unwrap());
            channels = u16::from_le_bytes(bytes[body + 2..body + 4].try_into().unwrap());
            sample_rate = u32::from_le_bytes(bytes[body + 4..body + 8].try_into().unwrap());
            bits = u16::from_le_bytes(bytes[body + 14..body + 16].try_into().unwrap());
        } else if id == b"data" {
            let end = (body + size).min(bytes.len());
            data = Some(&bytes[body..end]);
        }
        cursor = body + size + (size & 1);
    }

    let data = data.ok_or_else(|| RuntimeError::Asset("missing WAV data chunk".into()))?;
    let channels = channels.max(1) as usize;
    let mut mono = Vec::new();

    match (format, bits) {
        (1, 16) => {
            for frame in data.chunks_exact(2 * channels) {
                let mut sum = 0.0f32;
                for channel in 0..channels {
                    let offset = channel * 2;
                    let sample = i16::from_le_bytes(frame[offset..offset + 2].try_into().unwrap());
                    sum += sample as f32 / 32768.0;
                }
                mono.push(sum / channels as f32);
            }
        }
        (3, 32) => {
            for frame in data.chunks_exact(4 * channels) {
                let mut sum = 0.0f32;
                for channel in 0..channels {
                    let offset = channel * 4;
                    sum += f32::from_le_bytes(frame[offset..offset + 4].try_into().unwrap());
                }
                mono.push(sum / channels as f32);
            }
        }
        _ => {
            return Err(RuntimeError::Asset(format!(
                "unsupported WAV format {format} with {bits}-bit samples"
            )));
        }
    }

    Ok(AudioBuffer::from_mono(sample_rate, mono))
}

#[cfg(test)]
mod tests {
    use super::*;

    /// A mono 16-bit PCM WAV with `samples` frames at 8 kHz.
    fn wav_bytes(samples: usize) -> Vec<u8> {
        let data = samples * 2;
        let mut bytes = Vec::new();
        bytes.extend_from_slice(b"RIFF");
        bytes.extend_from_slice(&((36 + data) as u32).to_le_bytes());
        bytes.extend_from_slice(b"WAVEfmt ");
        bytes.extend_from_slice(&16u32.to_le_bytes());
        bytes.extend_from_slice(&1u16.to_le_bytes());
        bytes.extend_from_slice(&1u16.to_le_bytes());
        bytes.extend_from_slice(&8000u32.to_le_bytes());
        bytes.extend_from_slice(&16000u32.to_le_bytes());
        bytes.extend_from_slice(&2u16.to_le_bytes());
        bytes.extend_from_slice(&16u16.to_le_bytes());
        bytes.extend_from_slice(b"data");
        bytes.extend_from_slice(&(data as u32).to_le_bytes());
        bytes.resize(44 + data, 0);
        bytes
    }

    #[test]
    fn cached_wav_is_decoded_once_and_reloaded_after_a_change() {
        let directory =
            std::env::temp_dir().join(format!("osbtk-wav-cache-{}", std::process::id()));
        std::fs::create_dir_all(&directory).unwrap();
        let path = directory.join("song.wav");
        std::fs::write(&path, wav_bytes(800)).unwrap();

        let first = AudioBuffer::from_wav_file_cached(&path).unwrap();
        let second = AudioBuffer::from_wav_file_cached(&path).unwrap();
        assert!(std::sync::Arc::ptr_eq(&first, &second));
        assert!((first.duration() - 0.1).abs() < 1e-9);

        std::fs::write(&path, wav_bytes(1600)).unwrap();
        let modified = std::time::SystemTime::now() + std::time::Duration::from_secs(5);
        std::fs::File::options()
            .write(true)
            .open(&path)
            .unwrap()
            .set_modified(modified)
            .unwrap();
        let reloaded = AudioBuffer::from_wav_file_cached(&path).unwrap();
        assert!(!std::sync::Arc::ptr_eq(&first, &reloaded));
        assert!((reloaded.duration() - 0.2).abs() < 1e-9);
        std::fs::remove_dir_all(&directory).ok();
    }

    #[test]
    fn fft_of_silence_is_zero() {
        let buffer = AudioBuffer::from_mono(44100, vec![0.0; 44100]);
        let bins = buffer.get_fft(0.0, 16, OsbEasing::None, 0.0);
        assert_eq!(bins.len(), 16);
        assert!(bins.iter().all(|&value| value == 0.0));
    }

    #[test]
    fn fft_of_tone_has_energy() {
        let sample_rate = 44100u32;
        let samples: Vec<f32> = (0..sample_rate)
            .map(|i| (2.0 * std::f32::consts::PI * 440.0 * i as f32 / sample_rate as f32).sin())
            .collect();
        let buffer = AudioBuffer::from_mono(sample_rate, samples);
        let bins = buffer.get_fft(0.0, 64, OsbEasing::None, 0.0);
        assert!(bins.iter().cloned().fold(0.0f64, f64::max) > 0.0);
    }

    #[test]
    fn cutoff_zeroes_high_bins() {
        let buffer = AudioBuffer::from_mono(44100, vec![0.5; 8192]);
        let bins = buffer.get_fft(0.0, 16, OsbEasing::None, 0.5);
        assert!(bins[12..].iter().all(|&value| value == 0.0));
    }
    #[test]
    fn advanced_fft_options_and_frequency() {
        let sample_rate = 8000u32;
        let samples: Vec<f32> = (0..sample_rate)
            .map(|i| (2.0 * std::f32::consts::PI * 440.0 * i as f32 / sample_rate as f32).sin())
            .collect();
        let buffer = AudioBuffer::from_mono(sample_rate, samples);
        assert_eq!(buffer.frequency(), 8000.0);
        let advanced = buffer.get_fft_advanced(0.0, 8, OsbEasing::None, 2000.0, false, 1.0, 64, 2);
        assert_eq!(advanced.len(), 16);
        assert!(advanced.iter().any(|value| *value > 0.0));
        let split = buffer.get_fft_advanced(0.0, 4, OsbEasing::None, 0.0, true, 1.0, 64, 1);
        assert_eq!(split.len(), 4);
    }
}
