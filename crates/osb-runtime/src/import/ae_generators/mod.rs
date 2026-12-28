//! Generator effects computed into storyboard commands.
//!
//! Audio Spectrum, Audio Waveform, CC Particle World / Particle Systems II /
//! Mr. Mercury, CC Rainfall / Snowfall / Bubbles / Drizzle / Star Burst, Radio
//! Waves, Foam, Shatter, Card Dance, CC Pixel Polly, Lightning, Advanced
//! Lightning, Numbers, Timecode, Stroke, Write-on, Vegas and Scribble draw
//! sprites of their own. Instead of rasterising the
//! whole effect into animation frames, the bake reads the effect parameters and
//! emits sprites with `M`/`V`/`S`/`F`/`C`/`R` commands: bars driven by an FFT
//! or the audio samples, deterministic, seeded particle and bubble simulations
//! whose sprites are reused across lifetimes, closed-form layouts (drops,
//! flakes, bubbles, ripples, stars, wave outlines), layer pieces cut from the
//! layer's own pixels and moved in 3D, bolt segments, glyphs switched per
//! frame and bars along masks or image contours. Parity with After Effects is
//! approximate by design. [`AeGeneratorEffectMode::Rasterized`] keeps the
//! rasterising path.

mod advanced_lightning;
mod audio;
mod closed_form;
mod foam;
mod glyphs;
mod host;
mod lightning;
mod numbers;
mod params;
mod particle_setup;
mod particle_sim;
mod particles;
mod path_geometry;
mod paths;
mod pieces;
mod pixel_polly;
mod radio;
mod scribble;
mod shatter;
#[cfg(test)]
mod tests;
#[cfg(test)]
mod tests_effects;
#[cfg(test)]
mod tests_shapes;
mod track;
mod weather;

use image::{Rgba, RgbaImage};
use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::after_effects::{AeEffect, AeItem, AeLayer};
use crate::animations::OsbEasing;
use crate::math::Vec2;
use crate::storyboarding::{CommandType, OsbLayer, OsbSprite, ParameterType};

use super::ae_bake::BakeContext;
use super::after_effects::{channel, scalar_commands, BakedLayer, BakedObject};
use host::BakeTextures;
pub(super) use host::TextureSource;

/// How sprite-producing effects (Audio Spectrum/Waveform, CC particle
/// systems, CC Rainfall/Snowfall/Bubbles/Drizzle/Star Burst, Radio Waves,
/// Foam, Shatter, Card Dance, CC Pixel Polly, Lightning, Advanced Lightning,
/// Numbers, Timecode, Stroke, Write-on, Vegas, Scribble) are baked.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum AeGeneratorEffectMode {
    /// Compute sprites and commands from the effect parameters (default).
    #[default]
    Computed,
    /// Rasterise the effect into textures or animation frames.
    Rasterized,
}

/// A generator effect the bake can compute.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub(super) enum GeneratorKind {
    AudioSpectrum,
    AudioWaveform,
    ParticleWorld,
    ParticleSystems,
    MrMercury,
    Rainfall,
    Snowfall,
    Bubbles,
    Drizzle,
    StarBurst,
    RadioWaves,
    Foam,
    Shatter,
    CardDance,
    PixelPolly,
    Lightning,
    AdvancedLightning,
    Numbers,
    Timecode,
    Stroke,
    WriteOn,
    Vegas,
    Scribble,
}

/// The computable generator behind `effect`, by match name, effect type or
/// effect factory id.
pub(super) fn generator_kind(effect: &AeEffect) -> Option<GeneratorKind> {
    [effect.match_name.as_str(), effect.effect_type.as_str()]
        .into_iter()
        .find_map(|name| {
            let key: String = name
                .chars()
                .filter(char::is_ascii_alphanumeric)
                .map(|ch| ch.to_ascii_lowercase())
                .collect();
            Some(match key.as_str() {
                "adbeaudspect" | "audiospectrum" | "ecgenerateaudiospectrum" => {
                    GeneratorKind::AudioSpectrum
                }
                "adbeaudwave" | "audiowaveform" | "ecgenerateaudiowaveform" => {
                    GeneratorKind::AudioWaveform
                }
                "ccparticleworld"
                | "particleworld"
                | "ecsimccparticleworld"
                | "particleemitter3d" => GeneratorKind::ParticleWorld,
                "ccparticlesystemsii"
                | "particlesystems"
                | "particlesystemsii"
                | "ecsimccparticlesystems2"
                | "particleemitter2d" => GeneratorKind::ParticleSystems,
                "ccrainfall" | "rainfall" | "ecsimccrainfall" => GeneratorKind::Rainfall,
                "ccsnowfall" | "snowfall" | "ecsimccsnowfall" => GeneratorKind::Snowfall,
                "ccmrmercury" | "mrmercury" | "ecsimccmrmercury" | "liquidparticles" => {
                    GeneratorKind::MrMercury
                }
                "ccbubbles" | "bubbles" | "ecsimccbubbles" => GeneratorKind::Bubbles,
                "ccdrizzle" | "drizzle" | "ecsimccdrizzle" | "waterripples" => {
                    GeneratorKind::Drizzle
                }
                "ccstarburst" | "starburst" | "ecsimccstarburst" | "starfield" => {
                    GeneratorKind::StarBurst
                }
                "adberadiowaves" | "radiowaves" | "ecgenerateradiowaves" => {
                    GeneratorKind::RadioWaves
                }
                "adbefoam" | "foam" | "ecsimfoam" => GeneratorKind::Foam,
                "adbeshatter" | "shatter" | "ecsimshatter" => GeneratorKind::Shatter,
                "adbecarddance" | "carddance" | "ecsimcarddance" => GeneratorKind::CardDance,
                "adbelightning" | "lightning" | "ecobsoletelightning" => GeneratorKind::Lightning,
                "adbelightning2" | "advancedlightning" | "ecgenerateadvancedlightning" => {
                    GeneratorKind::AdvancedLightning
                }
                "ccpixelpolly" | "pixelpolly" | "ecsimccpixelpolly" => GeneratorKind::PixelPolly,
                "adbescribble" | "scribble" | "ecgeneratescribble" => GeneratorKind::Scribble,
                "adbenumbers2" | "adbenumbers" | "numbers" | "ectextnumbers" => {
                    GeneratorKind::Numbers
                }
                "adbetimecode" | "timecode" | "ectexttimecode" => GeneratorKind::Timecode,
                "adbestroke" | "stroke" | "ecgeneratestroke" => GeneratorKind::Stroke,
                "adbewriteon" | "writeon" | "ecgeneratewriteon" => GeneratorKind::WriteOn,
                "adbevegas" | "vegas" | "ecgeneratevegas" => GeneratorKind::Vegas,
                _ => return None,
            })
        })
}

/// Whether `layer` has an enabled generator effect of its own.
pub(super) fn has_generator_effects(layer: &AeLayer) -> bool {
    layer.effects_enabled
        && layer
            .effects
            .iter()
            .any(|effect| effect.enabled && generator_kind(effect).is_some())
}

/// The generated textures the computed sprites use.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub(super) enum TextureKind {
    /// An opaque white square (bars, squares, polygons).
    Bar,
    /// A soft round dot (spheres, bubbles, stars, snow).
    Dot,
    /// A vertical streak fading at both ends (lines, rain).
    Streak,
    /// A hard-edged round disc (stars, spheres).
    Disc,
    /// A soft ring (ripples).
    Ring,
    /// A bubble: a bright rim, a faint body and a highlight.
    Bubble,
    /// A band soft across its width and even along it (glows).
    Beam,
}

impl TextureKind {
    /// The texture size in pixels.
    pub(super) fn size(self) -> Vec2 {
        match self {
            TextureKind::Bar => Vec2::new(8.0, 8.0),
            TextureKind::Dot => Vec2::new(32.0, 32.0),
            TextureKind::Streak => Vec2::new(8.0, 64.0),
            TextureKind::Disc => Vec2::new(32.0, 32.0),
            TextureKind::Ring | TextureKind::Bubble => Vec2::new(64.0, 64.0),
            TextureKind::Beam => Vec2::new(16.0, 8.0),
        }
    }

    fn name(self) -> &'static str {
        match self {
            TextureKind::Bar => "bar",
            TextureKind::Dot => "dot",
            TextureKind::Streak => "streak",
            TextureKind::Disc => "disc",
            TextureKind::Ring => "ring",
            TextureKind::Bubble => "bubble",
            TextureKind::Beam => "beam",
        }
    }

    pub(super) fn image(self) -> RgbaImage {
        let size = self.size();
        let (width, height) = (size.x as u32, size.y as u32);
        RgbaImage::from_fn(width, height, |x, y| {
            let u = (f64::from(x) + 0.5) / f64::from(width) * 2.0 - 1.0;
            let v = (f64::from(y) + 0.5) / f64::from(height) * 2.0 - 1.0;
            let d = (u * u + v * v).sqrt();
            // Anti-aliased coverage of the unit disc (one texel wide).
            let inside = ((1.0 - d) * f64::from(width) / 2.0).clamp(0.0, 1.0);
            let alpha = match self {
                TextureKind::Bar => 1.0,
                TextureKind::Dot => (1.0 - (u * u + v * v).sqrt()).clamp(0.0, 1.0).powf(1.5),
                TextureKind::Streak => {
                    (1.0 - u.abs()).clamp(0.0, 1.0) * (1.0 - v.abs().powi(4)).clamp(0.0, 1.0)
                }
                TextureKind::Disc => inside,
                TextureKind::Beam => (1.0 - v.abs()).clamp(0.0, 1.0).powf(1.5),
                TextureKind::Ring => (1.0 - (d - RING_RADIUS).abs() / 0.15)
                    .clamp(0.0, 1.0)
                    .powi(2),
                TextureKind::Bubble => {
                    let rim = ((d - 0.7) / 0.3).clamp(0.0, 1.0).powi(2);
                    let glint = (1.0 - ((u + 0.35).powi(2) + (v + 0.35).powi(2)) / 0.05).max(0.0);
                    (0.12 + 0.88 * rim + glint).min(1.0) * inside
                }
            };
            Rgba([255, 255, 255, (alpha * 255.0).round() as u8])
        })
    }
}

/// Where [`TextureKind::Ring`] is brightest, as a fraction of its half size.
pub(super) const RING_RADIUS: f64 = 0.8;

/// What one generator needs to know.
pub(super) struct GeneratorInput<'a> {
    pub(super) comp: &'a AeItem,
    pub(super) layer: &'a AeLayer,
    pub(super) effect: &'a AeEffect,
    pub(super) kind: GeneratorKind,
    /// Command sample rate (frames per second).
    pub(super) frame_rate: f64,
    /// The most sprites one effect may produce.
    pub(super) max_sprites: usize,
    /// Seed mixed into the effect's own random seed.
    pub(super) seed: u64,
}

/// The sprites one generator produced.
pub(super) struct Generated {
    pub(super) sprites: Vec<OsbSprite>,
    /// Whether the layer's own content stays visible under the effect.
    pub(super) composite_original: bool,
    pub(super) notes: Vec<String>,
}

fn generate(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    match input.kind {
        GeneratorKind::AudioSpectrum => audio::spectrum(input, textures),
        GeneratorKind::AudioWaveform => audio::waveform(input, textures),
        GeneratorKind::ParticleWorld
        | GeneratorKind::ParticleSystems
        | GeneratorKind::MrMercury => particles::emitter(input, textures),
        GeneratorKind::Rainfall | GeneratorKind::Snowfall | GeneratorKind::Bubbles => {
            weather::precipitation(input, textures)
        }
        GeneratorKind::Drizzle => closed_form::drizzle(input, textures),
        GeneratorKind::StarBurst => closed_form::star_burst(input, textures),
        GeneratorKind::RadioWaves => radio::radio_waves(input, textures),
        GeneratorKind::Foam => foam::foam(input, textures),
        GeneratorKind::Shatter => shatter::shatter(input, textures),
        GeneratorKind::CardDance => pieces::card_dance(input, textures),
        GeneratorKind::PixelPolly => pixel_polly::pixel_polly(input, textures),
        GeneratorKind::Lightning => lightning::lightning(input, textures),
        GeneratorKind::AdvancedLightning => advanced_lightning::advanced_lightning(input, textures),
        GeneratorKind::Numbers | GeneratorKind::Timecode => numbers::text(input, textures),
        GeneratorKind::Stroke => paths::stroke(input, textures),
        GeneratorKind::WriteOn => paths::write_on(input, textures),
        GeneratorKind::Vegas => paths::vegas(input, textures),
        GeneratorKind::Scribble => scribble::scribble(input, textures),
    }
}

/// Simplifies `(time, value)` samples so every dropped sample stays within
/// `tolerance` of the straight segments kept (a sleeve fit, linear time).
pub(super) fn simplify(points: &[(f64, f64)], tolerance: f64) -> Vec<(f64, f64)> {
    if points.len() <= 2 {
        return points.to_vec();
    }
    let mut out = vec![points[0]];
    let mut anchor = points[0];
    let (mut low, mut high) = (f64::NEG_INFINITY, f64::INFINITY);
    let mut previous = points[0];
    for &point in &points[1..] {
        let span = point.0 - anchor.0;
        if span <= 0.0 {
            continue;
        }
        let point_low = (point.1 - tolerance - anchor.1) / span;
        let point_high = (point.1 + tolerance - anchor.1) / span;
        if low.max(point_low) > high.min(point_high) {
            let kept_span = previous.0 - anchor.0;
            let slope = ((previous.1 - anchor.1) / kept_span).clamp(low, high);
            let kept = (previous.0, anchor.1 + slope * kept_span);
            out.push(kept);
            anchor = kept;
            let span = point.0 - anchor.0;
            low = (point.1 - tolerance - anchor.1) / span;
            high = (point.1 + tolerance - anchor.1) / span;
        } else {
            low = low.max(point_low);
            high = high.min(point_high);
        }
        previous = point;
    }
    let span = previous.0 - anchor.0;
    if span > 0.0 && low.is_finite() && high.is_finite() {
        let slope = ((previous.1 - anchor.1) / span).clamp(low, high);
        out.push((previous.0, anchor.1 + slope * span));
    } else {
        out.push(previous);
    }
    out
}

/// The sample times from the layer's in point to its out point.
pub(super) fn sample_times(layer: &AeLayer, frame_rate: f64) -> Vec<f64> {
    let step = 1000.0 / frame_rate.clamp(1.0, 240.0);
    let (start, end) = (layer.start_time, layer.end_time.max(layer.start_time));
    let count = ((end - start) / step).ceil().max(1.0) as usize;
    (0..=count)
        .map(|index| (start + index as f64 * step).min(end))
        .collect()
}

/// Copies the layer's opacity channel and additive blending onto a sprite
/// that has no fade commands of its own.
pub(super) fn apply_layer_look(sprite: &mut OsbSprite, layer: &AeLayer, fade: bool) {
    if fade {
        scalar_commands(sprite, CommandType::Fade, channel(layer, "opacity", ""));
    }
    if layer.additive {
        sprite.parameter(
            layer.start_time,
            layer.end_time,
            ParameterType::Additive,
            1.0,
            1.0,
            OsbEasing::None,
        );
    }
}

impl BakeContext<'_> {
    /// Computes `layer`'s generator effects (when computing is on) into sprites
    /// appended to `out`. `None`: the sprites replace the layer; `Some(None)`:
    /// bake the layer as usual; `Some(Some(rest))`: bake `rest`, the layer
    /// without the computed effects (it composites under them, or keeps
    /// generators that could not be computed for rasterising).
    pub(super) fn computed_generators(
        &mut self,
        comp: &AeItem,
        composition_name: &str,
        original: &AeLayer,
        forced_layer: Option<OsbLayer>,
        out: &mut Vec<BakedLayer>,
    ) -> Option<Option<AeLayer>> {
        if self.options.generator_effects != AeGeneratorEffectMode::Computed
            || !has_generator_effects(original)
        {
            return Some(None);
        }
        let flattened =
            super::ae_bake_transform::flatten_parent_layer(comp, original, &mut self.report);
        let layer = &flattened;
        let osb_layer = forced_layer
            .or(layer.osb_layer)
            .or(self.options.default_layer)
            .unwrap_or(OsbLayer::Background);
        let frame_rate = super::ae_frames::frame_rate(comp, layer, self.options);
        let max_sprites = self.options.max_generated_sprites.unwrap_or(256).max(1) as usize;
        let mut computed = Vec::new();
        let mut composite = false;
        for effect in layer.effects.iter().filter(|effect| effect.enabled) {
            let Some(kind) = generator_kind(effect) else {
                continue;
            };
            let input = GeneratorInput {
                comp,
                layer,
                effect,
                kind,
                frame_rate,
                max_sprites,
                seed: (u64::from(layer.id) << 16) ^ u64::from(effect.effect_index),
            };
            let result = generate(&input, &mut BakeTextures::new(self, comp, original));
            match result {
                Ok(generated) => {
                    self.report.notes.push(format!(
                        "generator: `{}` on `{}` computed into {} sprite(s)",
                        effect.match_name,
                        layer.name,
                        generated.sprites.len()
                    ));
                    self.report.notes.extend(generated.notes);
                    composite |= generated.composite_original;
                    for (index, sprite) in generated.sprites.into_iter().enumerate() {
                        let mut sprite = sprite;
                        sprite.name =
                            format!("{} · {} #{}", layer.name, effect.match_name, index + 1);
                        out.push(BakedLayer {
                            composition: composition_name.to_string(),
                            osb_layer,
                            name: sprite.name.clone(),
                            object: BakedObject::Sprite(Box::new(sprite)),
                            effects: Vec::new(),
                        });
                    }
                    computed.push(effect.effect_index);
                }
                Err(reason) => self.report.unsupported.push(format!(
                    "generator: `{}` on `{}` not computed ({reason}); rasterising instead",
                    effect.match_name, layer.name
                )),
            }
        }
        if computed.is_empty() {
            return Some(None);
        }
        let failed = layer.effects.iter().any(|effect| {
            effect.enabled
                && generator_kind(effect).is_some()
                && !computed.contains(&effect.effect_index)
        });
        if !composite && !failed {
            return None;
        }
        let mut remaining = original.clone();
        remaining
            .effects
            .retain(|effect| !(effect.enabled && computed.contains(&effect.effect_index)));
        Some(Some(remaining))
    }
}
