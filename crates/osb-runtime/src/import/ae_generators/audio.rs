//! Audio Spectrum (`ADBE AudSpect`) and Audio Waveform (`ADBE AudWave`)
//! computed into sprites.
//!
//! The analysis follows EffectCraft's reimplementation (`effects/generate3/
//! audio.rs`, MIT OR Apache-2.0; see `THIRD_PARTY_NOTICES.md`): an Audio
//! Duration window centred on the frame (plus Audio Offset), a Hann-windowed
//! FFT scaled by `4 / samples`, band centre frequencies spread from Start to
//! End Frequency inclusive, and waveform marks spanning each slice's minimum to
//! maximum sample. Each mark becomes a sprite: Digital bars are scaled (`V`)
//! (and for the waveform moved, `M`); Analog lines and dots become dots moved
//! along the line's normal. Softness, the outside colour, masks as paths and
//! polar paths are not reproduced.

use std::sync::Arc;

use rustfft::num_complex::Complex;
use rustfft::FftPlanner;

use crate::after_effects::{AeLayer, AeLayerType};
use crate::animations::OsbEasing;
use crate::audio::AudioBuffer;
use crate::math::{Color4, Vec2};
use crate::storyboarding::{OsbOrigin, OsbSprite};

use super::params::{LayerSpace, Params};
use super::{
    apply_layer_look, sample_times, simplify, Generated, GeneratorInput, TextureKind, TextureSource,
};

/// The line the effect draws along, in storyboard coordinates.
pub(super) struct Line {
    start: Vec2,
    direction: Vec2,
    /// The Side A normal (`[d.y, -d.x]`, "up" for a left-to-right line).
    pub(super) normal: Vec2,
    length: f64,
    pub(super) angle: f64,
}

impl Line {
    pub(super) fn new(start: Vec2, end: Vec2) -> Self {
        let delta = end - start;
        let length = delta.length();
        let direction = if length > 1e-9 {
            delta * (1.0 / length)
        } else {
            Vec2::UNIT_X
        };
        Line {
            start,
            direction,
            normal: Vec2::new(direction.y, -direction.x),
            length,
            angle: direction.y.atan2(direction.x),
        }
    }

    /// The point at `u` (`0..=1`) along the line.
    pub(super) fn at(&self, u: f64) -> Vec2 {
        self.start + self.direction * (self.length * u)
    }
}

/// `index` of `count` marks spread from the start to the end inclusive.
fn spread(index: usize, count: usize) -> f64 {
    if count > 1 {
        index as f64 / (count - 1) as f64
    } else {
        0.5
    }
}

fn is_audio_path(path: &str) -> bool {
    let lower = path.to_ascii_lowercase();
    [
        ".wav", ".wave", ".mp3", ".ogg", ".flac", ".aif", ".aiff", ".m4a", ".opus",
    ]
    .iter()
    .any(|extension| lower.ends_with(extension))
}

/// The audio layer the effect reads: the Audio Layer parameter (a layer id or
/// index), else the composition's first audio layer.
fn audio_layer<'a>(input: &GeneratorInput<'a>, params: &Params<'_>) -> Option<&'a AeLayer> {
    let has_audio = |layer: &&AeLayer| {
        layer.layer_type == AeLayerType::Audio || layer.path.as_deref().is_some_and(is_audio_path)
    };
    let reference = params
        .number(&["audioLayer"], Some(1), input.layer.start_time, 0.0)
        .round() as i64;
    let layers = &input.comp.layers;
    if reference > 0 {
        let found = layers
            .iter()
            .find(|layer| layer.ae_layer_id == Some(reference))
            .or_else(|| {
                layers
                    .iter()
                    .find(|layer| i64::from(layer.index) == reference)
            })
            .or_else(|| layers.iter().find(|layer| i64::from(layer.id) == reference));
        if let Some(layer) = found.filter(has_audio) {
            return Some(layer);
        }
    }
    layers.iter().find(has_audio)
}

/// The decoded audio and the composition time its first sample plays at.
fn audio_source(
    input: &GeneratorInput<'_>,
    params: &Params<'_>,
) -> Result<(Arc<AudioBuffer>, f64), String> {
    let layer = audio_layer(input, params).ok_or("no audio layer in the composition")?;
    let path = layer
        .path
        .as_deref()
        .filter(|path| !path.is_empty())
        .ok_or_else(|| format!("audio layer `{}` has no file", layer.name))?;
    let buffer = AudioBuffer::from_wav_file_cached(path)
        .map_err(|error| format!("cannot decode `{path}` as WAV: {error}"))?;
    Ok((buffer, layer.start_time))
}

/// The samples of the `duration_ms` window centred on `time_ms` (audio time),
/// silence outside the file.
pub(super) fn window(audio: &AudioBuffer, time_ms: f64, duration_ms: f64) -> Vec<f64> {
    let rate = audio.frequency();
    let duration = (duration_ms / 1000.0).max(0.001);
    let frames = ((duration * rate) as usize).clamp(16, 1 << 16);
    let start = ((time_ms / 1000.0 - duration * 0.5) * rate).floor() as i64;
    let samples = audio.samples();
    (0..frames as i64)
        .map(|offset| {
            usize::try_from(start + offset)
                .ok()
                .and_then(|index| samples.get(index))
                .map_or(0.0, |sample| f64::from(*sample))
        })
        .collect()
}

/// FFT magnitudes of a Hann-windowed block (zero-padded to a power of two),
/// scaled by `4 / samples`, and the hertz per bin.
pub(super) fn magnitudes(
    planner: &mut FftPlanner<f64>,
    samples: &[f64],
    rate: f64,
) -> (f64, Vec<f64>) {
    let count = samples.len();
    let size = count.next_power_of_two().max(64);
    let denominator = (count.max(2) - 1) as f64;
    let mut buffer: Vec<Complex<f64>> = (0..size)
        .map(|index| {
            let sample = samples.get(index).copied().unwrap_or(0.0);
            let hann = 0.5 - 0.5 * (std::f64::consts::TAU * index as f64 / denominator).cos();
            Complex::new(if index < count { sample * hann } else { 0.0 }, 0.0)
        })
        .collect();
    planner.plan_fft_forward(size).process(&mut buffer);
    let scale = 4.0 / count.max(1) as f64;
    let bins = buffer[..size / 2 + 1]
        .iter()
        .map(|value| value.norm() * scale)
        .collect();
    (rate / size as f64, bins)
}

/// The magnitude at `hz`, interpolated between the neighbouring bins.
pub(super) fn magnitude_at(bins: &[f64], hz_per_bin: f64, hz: f64) -> f64 {
    if bins.is_empty() || hz_per_bin <= 0.0 {
        return 0.0;
    }
    let last = bins.len() - 1;
    let position = (hz / hz_per_bin).clamp(0.0, last as f64);
    let low = (position.floor() as usize).min(last.saturating_sub(1));
    let high = (low + 1).min(last);
    let fraction = (position - low as f64).clamp(0.0, 1.0);
    bins[low] * (1.0 - fraction) + bins[high] * fraction
}

fn mark_sprite(
    texture: &str,
    origin: OsbOrigin,
    position: Vec2,
    line: &Line,
    color: Color4,
    time: f64,
) -> OsbSprite {
    let mut sprite = OsbSprite::new(texture.to_string(), origin);
    sprite.initial_position = position;
    if line.angle.abs() > 1e-6 {
        sprite.rotate(time, time, line.angle, line.angle, OsbEasing::None);
    }
    if color != Color4::WHITE {
        sprite.color(time, time, color, color, OsbEasing::None);
    }
    sprite
}

/// What both effects read: the baseline, colour, thickness and audio.
struct Common {
    line: Line,
    color: Color4,
    thickness: f64,
    max_height: f64,
    duration: f64,
    offset: f64,
    display: i64,
    audio: Arc<AudioBuffer>,
    audio_start: f64,
}

/// `layout` gives the built-in parameter indices of Maximum Height, Audio
/// Duration, Audio Offset, Thickness, Inside Color and Display Options.
fn common(
    input: &GeneratorInput<'_>,
    params: &Params<'_>,
    layout: [u32; 6],
) -> Result<Common, String> {
    let space = LayerSpace::of(input.comp, input.layer);
    let at = input.layer.start_time;
    let (audio, audio_start) = audio_source(input, params)?;
    let start = params.point(
        &["startPoint"],
        Some(2),
        at,
        space.size,
        Vec2::new(0.1, 0.5),
    );
    let end = params.point(&["endPoint"], Some(3), at, space.size, Vec2::new(0.9, 0.5));
    Ok(Common {
        line: Line::new(space.point(start), space.point(end)),
        max_height: space.length(params.number(&["maximumHeight"], Some(layout[0]), at, 50.0)),
        duration: params.number(&["audioDuration"], Some(layout[1]), at, 90.0),
        offset: params.number(&["audioOffset"], Some(layout[2]), at, 0.0),
        thickness: space
            .length(params.number(&["thickness"], Some(layout[3]), at, 3.0))
            .max(0.1),
        color: params.color(&["insideColor"], Some(layout[4]), at, Color4::WHITE),
        display: params.choice(&["displayOptions"], Some(layout[5]), 0),
        audio,
        audio_start,
    })
}

/// A mark's series: `(time, centre offset along the normal, length)` in
/// storyboard units, emitted as `M` (when it moves) and `V`/`S` commands.
fn emit_series(
    sprite: &mut OsbSprite,
    base: Vec2,
    normal: Vec2,
    series: &[(f64, f64, f64)],
    kind: TextureKind,
    width: f64,
    moves: bool,
) {
    let size = kind.size();
    let tolerance = 0.05;
    let offsets: Vec<(f64, f64)> = series
        .iter()
        .map(|(time, offset, _)| (*time, *offset))
        .collect();
    let lengths: Vec<(f64, f64)> = series
        .iter()
        .map(|(time, _, length)| (*time, *length))
        .collect();
    if moves {
        for pair in simplify(&offsets, tolerance).windows(2) {
            sprite.move_(
                pair[0].0,
                pair[1].0,
                base + normal * pair[0].1,
                base + normal * pair[1].1,
                OsbEasing::None,
            );
        }
    }
    let keys = simplify(&lengths, tolerance);
    if kind == TextureKind::Dot {
        let scale = width / size.x;
        sprite.scale(keys[0].0, keys[0].0, scale, scale, OsbEasing::None);
        return;
    }
    for pair in keys.windows(2) {
        sprite.scale_vec(
            pair[0].0,
            pair[1].0,
            Vec2::new(width / size.x, pair[0].1 / size.y),
            Vec2::new(width / size.x, pair[1].1 / size.y),
            OsbEasing::None,
        );
    }
}

/// Audio Spectrum: one bar (Digital) or top dot(s) (Analog) per band.
pub(super) fn spectrum(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let c = common(input, &params, [9, 10, 11, 12, 14, 20])?;
    let low = params
        .number(&["startFrequency"], Some(6), at, 20.0)
        .max(0.0);
    let high = params
        .number(&["endFrequency"], Some(7), at, 2000.0)
        .max(low + 1.0);
    let requested = params
        .number(&["frequencyBands"], Some(8), at, 64.0)
        .round()
        .clamp(1.0, 4096.0) as usize;
    let side = params.choice(&["sideOptions"], Some(21), 0);
    let digital = c.display == 0;
    let per_band = if !digital && side == 2 { 2 } else { 1 };
    let bands = requested.min((input.max_sprites / per_band).max(1));
    let times = sample_times(layer, input.frame_rate);
    let mut planner = FftPlanner::new();
    let mut heights = vec![Vec::with_capacity(times.len()); bands];
    for &time in &times {
        let samples = window(&c.audio, time - c.audio_start + c.offset, c.duration);
        let (hz_per_bin, bins) = magnitudes(&mut planner, &samples, c.audio.frequency());
        for (band, series) in heights.iter_mut().enumerate() {
            let hz = low + (high - low) * spread(band, bands);
            let value = magnitude_at(&bins, hz_per_bin, hz) * c.max_height;
            series.push((
                time,
                if value.is_finite() {
                    value.clamp(0.0, c.max_height.max(0.0))
                } else {
                    0.0
                },
            ));
        }
    }
    let kind = if digital {
        TextureKind::Bar
    } else {
        TextureKind::Dot
    };
    let texture = textures.texture(kind)?;
    let half = c.thickness / 2.0;
    let mut sprites = Vec::with_capacity(bands * per_band);
    for (band, series) in heights.iter().enumerate() {
        let q = c.line.at(spread(band, bands));
        if digital {
            // The round-capped segment from the line to the band height (Side A), the
            // other way (Side B) or both ways (A & B), as a bar from its fixed end.
            let (origin, anchor, reach) = match side {
                1 => (OsbOrigin::TopCentre, q + c.line.normal * half, 1.0),
                2 => (OsbOrigin::Centre, q, 2.0),
                _ => (OsbOrigin::BottomCentre, q - c.line.normal * half, 1.0),
            };
            let mut sprite = mark_sprite(&texture, origin, anchor, &c.line, c.color, at);
            let lengths: Vec<_> = series
                .iter()
                .map(|(t, h)| (*t, 0.0, h * reach + c.thickness))
                .collect();
            emit_series(
                &mut sprite,
                anchor,
                c.line.normal,
                &lengths,
                kind,
                c.thickness,
                false,
            );
            apply_layer_look(&mut sprite, layer, true);
            sprites.push(sprite);
            continue;
        }
        let sides: &[f64] = match side {
            1 => &[-1.0],
            2 => &[1.0, -1.0],
            _ => &[1.0],
        };
        for sign in sides {
            let mut sprite = mark_sprite(&texture, OsbOrigin::Centre, q, &c.line, c.color, at);
            let points: Vec<_> = series
                .iter()
                .map(|(t, h)| (*t, h * sign, c.thickness))
                .collect();
            emit_series(
                &mut sprite,
                q,
                c.line.normal,
                &points,
                kind,
                c.thickness,
                true,
            );
            apply_layer_look(&mut sprite, layer, true);
            sprites.push(sprite);
        }
    }
    let mut notes = Vec::new();
    if bands < requested {
        notes.push(format!(
            "generator: `{}` frequency bands capped at {bands} (of {requested})",
            layer.name
        ));
    }
    Ok(Generated {
        sprites,
        composite_original: params.flag(&["compositeOnOriginal"], Some(23), false),
        notes,
    })
}

/// Audio Waveform: one min-to-max bar (Digital) or sample dot (Analog) per
/// displayed sample.
pub(super) fn waveform(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let c = common(input, &params, [7, 8, 9, 10, 13, 16])?;
    let requested = params
        .number(&["displayedSamples"], Some(6), at, 200.0)
        .round()
        .clamp(2.0, 4096.0) as usize;
    let count = requested.min(input.max_sprites).max(2);
    let digital = c.display == 0;
    let times = sample_times(layer, input.frame_rate);
    let mut marks = vec![Vec::with_capacity(times.len()); count];
    for &time in &times {
        let samples = window(&c.audio, time - c.audio_start + c.offset, c.duration);
        let last = samples.len() - 1;
        for (index, series) in marks.iter_mut().enumerate() {
            let first = ((spread(index, count) * last as f64) as usize).min(last);
            if !digital {
                series.push((time, samples[first] * c.max_height, c.thickness));
                continue;
            }
            let end =
                (((index + 1) as f64 / count as f64 * last as f64) as usize).clamp(first, last);
            let (mut low, mut high) = (0.0f64, 0.0f64);
            for sample in &samples[first..=end] {
                low = low.min(*sample);
                high = high.max(*sample);
            }
            let (low, high) = (low * c.max_height, high * c.max_height);
            series.push((time, (low + high) / 2.0, high - low + c.thickness));
        }
    }
    let kind = if digital {
        TextureKind::Bar
    } else {
        TextureKind::Dot
    };
    let texture = textures.texture(kind)?;
    let mut sprites = Vec::with_capacity(count);
    for (index, series) in marks.iter().enumerate() {
        let base = c.line.at(spread(index, count));
        let mut sprite = mark_sprite(&texture, OsbOrigin::Centre, base, &c.line, c.color, at);
        emit_series(
            &mut sprite,
            base,
            c.line.normal,
            series,
            kind,
            c.thickness,
            true,
        );
        apply_layer_look(&mut sprite, layer, true);
        sprites.push(sprite);
    }
    let mut notes = Vec::new();
    if count < requested {
        notes.push(format!(
            "generator: `{}` displayed samples capped at {count} (of {requested})",
            layer.name
        ));
    }
    Ok(Generated {
        sprites,
        composite_original: params.flag(&["compositeOnOriginal"], Some(17), false),
        notes,
    })
}
