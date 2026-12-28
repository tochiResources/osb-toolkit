//! CC Star Burst and CC Drizzle, whose items are closed-form in time.
//!
//! Both follow EffectCraft (`effects/sim/weather.rs` `star_burst_plan` and
//! `drizzle_drops`, MIT OR Apache-2.0; see `THIRD_PARTY_NOTICES.md`). Star
//! Burst's grid discs cycle towards the viewer (depth `z` wraps from 0 to 1,
//! drawn with perspective `1 / (1 - 0.9 z)`), so each disc is one sprite with
//! one sampled lifetime per cycle; past the sprite cap the grid is coarsened.
//! The discs take the layer's colour where it is a solid, white otherwise, and
//! Shading is not reproduced. Drizzle's drops are born at Drip Rate, their ring
//! growing and fading linearly: one pooled soft ring per drop, brighter with
//! Ripple Height, drawn additively over the layer instead of refracting it.

use crate::after_effects::AeLayer;
use crate::math::Vec2;
use crate::storyboarding::{OsbOrigin, OsbSprite};

use super::params::{LayerSpace, Params};
use super::particle_sim::{hash, signed_hash};
use super::track::{write_track, Pool, Sample};
use super::weather::{pieces, Wrapped};
use super::{Generated, GeneratorInput, TextureKind, TextureSource, RING_RADIUS};

/// The layer's own colour: a solid's colour, `fallback` otherwise.
pub(super) fn source_color(layer: &AeLayer, fallback: [f64; 3]) -> [f64; 3] {
    let parse = |hex: &str| -> Option<[f64; 3]> {
        let hex = hex.trim_start_matches('#');
        let channel = |index: usize| {
            hex.get(index..index + 2)
                .and_then(|pair| u8::from_str_radix(pair, 16).ok())
                .map(|value| f64::from(value) / 255.0)
        };
        (hex.len() == 6).then_some(())?;
        Some([channel(0)?, channel(2)?, channel(4)?])
    };
    layer
        .solid
        .as_ref()
        .and_then(|solid| parse(&solid.color))
        .unwrap_or(fallback)
}

/// The layer's opacity (0..1) at comp time `time` (ms).
pub(super) fn layer_opacity(layer: &AeLayer, time: f64) -> f64 {
    let keys = super::super::after_effects::channel(layer, "opacity", "");
    crate::after_effects::sample_channel_keyframes(keys, time).map_or(1.0, |(value, _)| value)
}

/// Layer-second sample times over `[from, to]`: both ends and every frame
/// boundary between them.
pub(super) fn frames(from: f64, to: f64, frame_rate: f64) -> Vec<f64> {
    let step = 1.0 / frame_rate.clamp(1.0, 240.0);
    let mut out = vec![from];
    let mut index = (from / step).floor() + 1.0;
    while index * step < to - 1e-9 {
        out.push(index * step);
        index += 1.0;
    }
    if to > from {
        out.push(to);
    }
    out
}

/// CC Star Burst.
pub(super) fn star_burst(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let space = LayerSpace::of(input.comp, layer);
    let (lw, lh) = (space.size.x, space.size.y);
    let n = |aliases: &[&str], default: f64| params.number(aliases, None, at, default);
    let spacing = n(&["gridSpacing"], 2.0).max(1.0);
    let size = n(&["size"], 100.0) / 100.0;
    let scatter = n(&["scatter"], 100.0);
    let velocity = n(&["speed"], 1.0) * 0.25;
    let phase = n(&["phase"], 0.0) / 360.0;
    let blend = n(&["blendWithOriginal", "blendWOriginal"], 0.0) / 100.0;
    let cells = |grid: f64| ((lw / grid).ceil().max(1.0), (lh / grid).ceil().max(1.0));
    let fits = |grid: f64| {
        let (nx, ny) = cells(grid);
        nx * ny <= input.max_sprites as f64
    };
    // Past the cap, start from the spacing that would just fit and widen it.
    let mut grid = if fits(spacing) {
        spacing
    } else {
        spacing.max((lw * lh / input.max_sprites as f64).sqrt())
    };
    while !fits(grid) {
        grid *= 1.02;
    }
    let (nx, ny) = cells(grid);
    let (nx, count) = (nx as u32, (nx * ny) as u32);
    let seed = (input.seed as u32).wrapping_mul(0x3c6e);
    let color = source_color(layer, [1.0; 3]);
    let colored = color != [1.0; 3];
    let texture = textures.texture(TextureKind::Disc)?;
    let tex = TextureKind::Disc.size().x;
    let duration = (layer.end_time - layer.start_time).max(0.0) / 1000.0;
    let ms = |t: f64| layer.start_time + t * 1000.0;
    let (cx, cy) = (lw * 0.5, lh * 0.5);
    let mut sprites = Vec::with_capacity(count as usize);
    for i in 0..count {
        let gx = f64::from(i % nx) * grid + grid * 0.5;
        let gy = f64::from(i / nx) * grid + grid * 0.5;
        let jx = f64::from(signed_hash(i, 2, seed)) * scatter * 0.01 * lw * 0.5;
        let jy = f64::from(signed_hash(i, 3, seed)) * scatter * 0.01 * lh * 0.5;
        let depth = Wrapped {
            start: f64::from(hash(i, 1, seed)) + phase,
            velocity,
            low: 0.0,
            span: 1.0,
        };
        let mut sprite = OsbSprite::new(texture.clone(), OsbOrigin::Centre);
        for (a, b) in pieces(0.0, duration, depth.wraps(0.0, duration)) {
            let lap = depth.lap((a + b) / 2.0);
            let samples: Vec<Sample> = frames(a, b, input.frame_rate)
                .into_iter()
                .map(|t| {
                    let z = depth.on_lap(t, lap).clamp(0.0, 1.0);
                    let perspective = 1.0 / (1.0 - 0.9 * z);
                    let at = Vec2::new(
                        cx + (gx - cx + jx) * perspective,
                        cy + (gy - cy + jy) * perspective,
                    );
                    let r = spacing * 0.5 * size * perspective;
                    let fade = (z * 8.0).min(1.0) * ((1.0 - z) * 6.0).min(1.0);
                    let scale = space.length(2.0 * r) / tex;
                    Sample {
                        time: ms(t),
                        position: space.point(at),
                        scale: Vec2::new(scale, scale),
                        rotation: 0.0,
                        color,
                        alpha: fade * layer_opacity(layer, ms(t)),
                    }
                })
                .collect();
            // The disc fades out at the wrap, so lifetimes need no hiding.
            write_track(&mut sprite, &samples, colored, false);
        }
        if !sprite.commands().is_empty() {
            sprites.push(sprite);
        }
    }
    let mut notes = Vec::new();
    if grid > spacing {
        notes.push(format!(
            "generator: `{}` star grid coarsened from {spacing} px to {grid:.1} px (sprite cap)",
            layer.name
        ));
    }
    Ok(Generated {
        sprites,
        composite_original: blend > 0.0,
        notes,
    })
}

/// CC Drizzle.
pub(super) fn drizzle(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let space = LayerSpace::of(input.comp, layer);
    let (lw, lh) = (space.size.x, space.size.y);
    let n = |aliases: &[&str], default: f64| params.number(aliases, None, at, default);
    let rate = n(&["dripRate"], 10.0).max(0.0);
    let life = n(&["longevity"], 1.0).max(0.01);
    let spreading = n(&["spreading"], 100.0);
    let height = n(&["rippleHeight"], 30.0) / 100.0;
    let seed = (input.seed as u32).wrapping_mul(0x1656_67b1);
    let texture = textures.texture(TextureKind::Ring)?;
    let tex = TextureKind::Ring.size().x;
    let mut pool = Pool::new(texture, OsbOrigin::Centre, input.max_sprites);
    let duration = (layer.end_time - layer.start_time).max(0.0) / 1000.0;
    let ms = |t: f64| layer.start_time + t * 1000.0;
    let drops = if rate > 0.0 {
        (duration * rate).ceil() as u32
    } else {
        0
    };
    for drop in 0..drops {
        let born = f64::from(drop) / rate;
        if born >= duration {
            break;
        }
        let Some(slot) = pool.acquire(ms(born)) else {
            continue;
        };
        let centre = Vec2::new(
            f64::from(hash(drop, 1, seed)) * lw,
            f64::from(hash(drop, 2, seed)) * lh,
        );
        let strength = height * (0.6 + 0.4 * f64::from(hash(drop, 3, seed)));
        let samples: Vec<Sample> = frames(born, (born + life).min(duration), input.frame_rate)
            .into_iter()
            .map(|t| {
                let age = t - born;
                let radius = spreading * age * lh / 400.0;
                let amplitude = strength * (1.0 - age / life);
                let scale = space.length(2.0 * radius / RING_RADIUS) / tex;
                Sample {
                    time: ms(t),
                    position: space.point(centre),
                    scale: Vec2::new(scale, scale),
                    rotation: 0.0,
                    color: [1.0; 3],
                    alpha: (amplitude * 2.0).clamp(0.0, 1.0) * layer_opacity(layer, ms(t)),
                }
            })
            .collect();
        pool.finish(slot, &samples, false);
    }
    let mut notes = Vec::new();
    if pool.dropped > 0 {
        notes.push(format!(
            "generator: `{}` dropped {} ripple(s) beyond the {}-sprite cap",
            layer.name, pool.dropped, input.max_sprites
        ));
    }
    Ok(Generated {
        sprites: pool.into_sprites(true),
        composite_original: true,
        notes,
    })
}
