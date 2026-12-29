//! CC Rainfall, CC Snowfall and CC Bubbles as one sprite per drop, flake or
//! bubble.
//!
//! The layout follows EffectCraft's closed-form weather (`effects/sim/
//! weather.rs`, MIT OR Apache-2.0; see `THIRD_PARTY_NOTICES.md`): item `i`
//! has a hashed depth, speed and start, falls at a constant velocity and wraps
//! around the layer plus a margin. Between wraps the motion is straight, so
//! each drop is a run of `M` commands (snow: `MY`, with its sway as `MX`
//! half-waves eased `InOutSine`). Ground level, background reflection or
//! illumination, refraction, flake flatness and stochastic wiggle are not
//! reproduced; only the first `max_sprites` items are drawn. Bubbles rise the
//! same way (`effects/sim/weather.rs` `bubble_list`) and wobble sideways;
//! their refraction becomes a bubble texture tinted with the layer's colour.

use crate::animations::OsbEasing;
use crate::math::{Color4, Vec2};
use crate::storyboarding::{OsbOrigin, OsbSprite};

use super::params::{LayerSpace, Params};
use super::particle_sim::{hash, signed_hash};
use super::{Generated, GeneratorInput, GeneratorKind, TextureKind, TextureSource};

/// Depth factor in `(0, 1]` (1 = nearest) from Scene Depth.
fn depth_k(z: f32, scene_depth: f32) -> f32 {
    1.0 / (1.0 + z * scene_depth / 2500.0)
}

/// A value moving at `velocity` from `start` (unwrapped), wrapped into
/// `[low, low + span)`.
#[derive(Debug, Clone, Copy)]
pub(super) struct Wrapped {
    pub(super) start: f64,
    pub(super) velocity: f64,
    pub(super) low: f64,
    pub(super) span: f64,
}

impl Wrapped {
    fn unwrapped(&self, t: f64) -> f64 {
        self.start + self.velocity * t
    }

    /// The wrap count at `t`.
    pub(super) fn lap(&self, t: f64) -> f64 {
        if self.span <= 0.0 {
            0.0
        } else {
            ((self.unwrapped(t) - self.low) / self.span).floor()
        }
    }

    /// The value at `t` on lap `lap` (continuous within a lap).
    pub(super) fn on_lap(&self, t: f64, lap: f64) -> f64 {
        self.unwrapped(t) - lap * self.span
    }

    /// The times in `(from, to)` where the value wraps.
    pub(super) fn wraps(&self, from: f64, to: f64) -> Vec<f64> {
        if self.span <= 0.0 || self.velocity == 0.0 {
            return Vec::new();
        }
        let period = self.span / self.velocity.abs();
        let mut out = Vec::new();
        let phase = (self.unwrapped(from) - self.low).rem_euclid(self.span);
        let mut t = from
            + if self.velocity > 0.0 {
                (self.span - phase) / self.velocity
            } else {
                -phase / self.velocity
            };
        if t <= from {
            t += period;
        }
        while t < to {
            out.push(t);
            t += period;
        }
        out
    }
}

/// Splits `[from, to]` at `cuts` into pieces.
pub(super) fn pieces(from: f64, to: f64, mut cuts: Vec<f64>) -> Vec<(f64, f64)> {
    cuts.retain(|t| *t > from && *t < to);
    cuts.sort_by(f64::total_cmp);
    cuts.dedup_by(|a, b| (*a - *b).abs() < 1e-9);
    let mut edges = vec![from];
    edges.extend(cuts);
    edges.push(to);
    edges
        .windows(2)
        .map(|pair| (pair[0], pair[1]))
        .filter(|(a, b)| b > a)
        .collect()
}

struct Item {
    x: Wrapped,
    y: Wrapped,
    /// Layer-pixel offset of the sprite centre from the item point.
    centre: Vec2,
    /// Drawn width and height (layer pixels) and rotation.
    size: Vec2,
    rotation: f64,
    alpha: f64,
    /// Sway amplitude (layer pixels), frequency (Hz) and phase.
    sway: (f64, f64, f64),
}

/// CC Rainfall / CC Snowfall.
pub(super) fn precipitation(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let space = LayerSpace::of(input.comp, layer);
    let (lw, lh) = (space.size.x as f32, space.size.y as f32);
    let rain = input.kind == GeneratorKind::Rainfall;
    let bubbles = input.kind == GeneratorKind::Bubbles;
    let n = |aliases: &[&str], default: f64| params.number(aliases, None, at, default) as f32;
    let count_param = if bubbles {
        n(&["bubbleAmount"], 100.0).min(10_000.0)
    } else if rain {
        n(&["drops"], 5000.0)
    } else {
        n(&["flakes"], 10000.0)
    };
    let requested = count_param.clamp(0.0, 200_000.0) as usize;
    let count = requested.min(input.max_sprites);
    let size = n(&["size"], if rain { 1.0 } else { 3.0 }).max(0.0);
    let depth = n(&["sceneDepth"], 5000.0).max(0.0);
    let speed = n(&["speed"], if rain { 4000.0 } else { 100.0 });
    let wind = n(&["wind"], if rain { 0.0 } else { 25.0 });
    let wind_variation = n(
        &["windVariation", "variation%Wind"],
        if rain { 0.0 } else { 50.0 },
    ) / 100.0;
    let spread = n(&["spread"], 0.0);
    let color = params.color(
        &["color"],
        None,
        at,
        if rain {
            Color4::new(0.8, 0.8, 0.8, 1.0)
        } else {
            Color4::WHITE
        },
    );
    let color = if bubbles {
        let [r, g, b] = super::closed_form::source_color(layer, [0.6, 0.7, 0.8]);
        Color4::new(r, g, b, 1.0)
    } else {
        color
    };
    let opacity = n(&["opacity"], if rain { 25.0 } else { 100.0 }) / 100.0;
    let offset = params.point(
        &["extras/offset", "offset"],
        None,
        at,
        space.size,
        Vec2::new(0.5, 0.5),
    );
    let (ox, oy) = (offset.x as f32 - lw * 0.5, offset.y as f32 - lh * 0.5);
    let salt: u32 = match (rain, bubbles) {
        (_, true) => 0x27d4,
        (true, _) => 0x9e37,
        _ => 0x85eb,
    };
    let seed = (n(&["extras/randomSeed", "randomSeed"], 0.0) as u32)
        ^ (input.seed as u32).wrapping_mul(salt);
    let layer_opacity = {
        let keys = super::super::after_effects::channel(layer, "opacity", "");
        crate::after_effects::sample_channel_keyframes(keys, at).map_or(1.0, |(value, _)| value)
    };
    let snow = (
        n(&["sizeVariation", "variation%Size"], 50.0) / 100.0,
        n(&["speedVariation", "variation%Speed"], 50.0) / 100.0,
        n(&["wiggle/wiggleAmount", "wiggleAmount", "amount"], 2.0),
        n(&["wiggle/wiggleAmountVariation", "variation%Amount"], 50.0) / 100.0,
        n(
            &["wiggle/wiggleFrequency", "wiggleFrequency", "frequency"],
            1.0,
        ),
        n(
            &["wiggle/wiggleFrequencyVariation", "variation%Frequency"],
            50.0,
        ) / 100.0,
    );
    let bubble_params = [
        n(&["bubbleSpeed"], 0.5),
        n(&["wobbleAmplitude"], 5.0),
        n(&["wobbleFrequency"], 1.0),
        n(&["bubbleSize"], 1.0).max(0.0),
    ];
    let item = |i: u32| -> Item {
        let h = |k| hash(i, k, seed);
        let hs = |k| signed_hash(i, k, seed);
        if bubbles {
            return bubble(i, seed, lw, lh, &bubble_params);
        }
        let k = depth_k(h(1), depth);
        if rain {
            let vy = speed / 4000.0 * lh * 2.2 * k;
            let w = wind / 1000.0 * lh * (1.0 + wind_variation * hs(2)) * k + spread * hs(7) * k;
            let len = (vy * 0.04 * size.max(0.2)).max(1.0);
            let lenx = w * 0.04 * size.max(0.2);
            let margin = len + lenx.abs() + 4.0;
            let r = (size * 0.6 * k).max(0.25);
            let streak = f64::from(len.hypot(lenx));
            Item {
                y: Wrapped {
                    start: f64::from(h(3) * (lh + 2.0 * margin) + oy),
                    velocity: f64::from(vy),
                    low: f64::from(-margin),
                    span: f64::from(lh + 2.0 * margin),
                },
                x: Wrapped {
                    start: f64::from(h(4) * (lw + 2.0 * margin) + ox),
                    velocity: f64::from(w),
                    low: f64::from(-margin),
                    span: f64::from(lw + 2.0 * margin),
                },
                centre: Vec2::new(f64::from(-lenx) / 2.0, f64::from(-len) / 2.0),
                size: Vec2::new(2.0 * f64::from(r), streak + 2.0 * f64::from(r)),
                rotation: f64::from(-lenx).atan2(f64::from(len)),
                alpha: f64::from(opacity * (0.35 + 0.65 * k)),
                sway: (0.0, 0.0, 0.0),
            }
        } else {
            let (svar, spvar, wig, wigvar, wfreq, wfvar) = snow;
            let r = (size * 0.5 * k * (1.0 + svar * hs(2))).max(0.05);
            let vy = speed * (lh / 600.0) * k * (1.0 + spvar * hs(3));
            let vx = wind * (lh / 1200.0) * k * (1.0 + wind_variation * hs(4)) + spread * hs(8) * k;
            let amp = wig * 2.0 * k * (1.0 + wigvar * hs(5));
            let frequency = wfreq * (1.0 + wfvar * hs(6));
            let margin = r + amp.abs() + 2.0;
            Item {
                y: Wrapped {
                    start: f64::from(h(10) * (lh + 2.0 * margin) + oy),
                    velocity: f64::from(vy),
                    low: f64::from(-margin),
                    span: f64::from(lh + 2.0 * margin),
                },
                x: Wrapped {
                    start: f64::from(h(11) * (lw + 2.0 * margin) + ox),
                    velocity: f64::from(vx),
                    low: f64::from(-margin),
                    span: f64::from(lw + 2.0 * margin),
                },
                centre: Vec2::ZERO,
                size: Vec2::new(2.0 * f64::from(r), 2.0 * f64::from(r)),
                rotation: 0.0,
                alpha: f64::from(opacity * (0.4 + 0.6 * k)),
                sway: (
                    f64::from(amp),
                    f64::from(frequency),
                    f64::from(h(9)) * std::f64::consts::TAU,
                ),
            }
        }
    };
    let kind = match (rain, bubbles) {
        (_, true) => TextureKind::Bubble,
        (true, _) => TextureKind::Streak,
        _ => TextureKind::Dot,
    };
    let texture = textures.texture(kind)?;
    let tex = kind.size();
    let duration = (layer.end_time - layer.start_time).max(0.0) / 1000.0;
    let ms = |t: f64| layer.start_time + t * 1000.0;
    let mut sprites = Vec::with_capacity(count);
    for i in 0..count as u32 {
        let it = item(i);
        let mut sprite = OsbSprite::new(texture.clone(), OsbOrigin::Centre);
        let scale = Vec2::new(
            space.length(it.size.x) / tex.x,
            space.length(it.size.y) / tex.y,
        );
        sprite.scale_vec(ms(0.0), ms(0.0), scale, scale, OsbEasing::None);
        let rotation = it.rotation + space.rotation;
        if rotation.abs() > 1e-6 {
            sprite.rotate(ms(0.0), ms(0.0), rotation, rotation, OsbEasing::None);
        }
        if color != Color4::WHITE {
            sprite.color(ms(0.0), ms(0.0), color, color, OsbEasing::None);
        }
        let alpha = it.alpha * layer_opacity;
        sprite.fade(ms(0.0), ms(0.0), alpha, alpha, OsbEasing::None);
        let (amp, frequency, phase) = it.sway;
        // A rotated layer keeps straight falls (the sway would need both axes).
        let sways = space.length(amp.abs()) >= 0.25
            && frequency.abs() > 1e-6
            && space.rotation.abs() < 1e-9;
        // Positions are drawn in layer pixels and mapped to the storyboard.
        let point = |x: f64, y: f64| space.point(Vec2::new(x, y) + it.centre);
        let sway_at = |t: f64| {
            if sways {
                amp * (frequency * t * std::f64::consts::TAU + phase).sin()
            } else {
                0.0
            }
        };
        if !sways {
            let cuts = [it.x.wraps(0.0, duration), it.y.wraps(0.0, duration)].concat();
            for (a, b) in pieces(0.0, duration, cuts) {
                let mid = (a + b) / 2.0;
                let (lx, ly) = (it.x.lap(mid), it.y.lap(mid));
                sprite.move_(
                    ms(a),
                    ms(b),
                    point(it.x.on_lap(a, lx), it.y.on_lap(a, ly)),
                    point(it.x.on_lap(b, lx), it.y.on_lap(b, ly)),
                    OsbEasing::None,
                );
            }
        } else {
            // Vertical fall per wrap, sideways drift and sway per half wave.
            for (a, b) in pieces(0.0, duration, it.y.wraps(0.0, duration)) {
                let lap = it.y.lap((a + b) / 2.0);
                let (from, to) = (
                    point(0.0, it.y.on_lap(a, lap)),
                    point(0.0, it.y.on_lap(b, lap)),
                );
                sprite.move_y(ms(a), ms(b), from.y, to.y, OsbEasing::None);
            }
            let mut cuts = it.x.wraps(0.0, duration);
            if sways {
                // Extremes of sin(2π f t + φ): 2π f t + φ = π/2 + nπ.
                let half = 0.5 / frequency.abs();
                let first = ((std::f64::consts::FRAC_PI_2 - phase)
                    / (std::f64::consts::TAU * frequency))
                    .rem_euclid(half);
                let mut t = first;
                while t < duration {
                    cuts.push(t);
                    t += half;
                }
            }
            for (a, b) in pieces(0.0, duration, cuts) {
                let lap = it.x.lap((a + b) / 2.0);
                let (from, to) = (
                    point(it.x.on_lap(a, lap) + sway_at(a), 0.0),
                    point(it.x.on_lap(b, lap) + sway_at(b), 0.0),
                );
                let easing = if sways {
                    OsbEasing::InOutSine
                } else {
                    OsbEasing::None
                };
                sprite.move_x(ms(a), ms(b), from.x, to.x, easing);
            }
        }
        sprites.push(sprite);
    }
    let mut notes = Vec::new();
    if count < requested {
        notes.push(format!(
            "generator: `{}` draws {count} of {requested} {} (sprite cap)",
            layer.name,
            match (rain, bubbles) {
                (_, true) => "bubbles",
                (true, _) => "drops",
                _ => "flakes",
            }
        ));
    }
    let composite = !bubbles && params.flag(&["compositeWithOriginal"], None, true);
    Ok(Generated {
        sprites,
        composite_original: composite,
        notes,
    })
}

/// CC Bubbles' bubble `i`: rising from below the layer at its own speed and
/// wobbling sideways (`[speed, wobble amplitude, wobble frequency, size]`).
fn bubble(i: u32, seed: u32, lw: f32, lh: f32, params: &[f32; 4]) -> Item {
    let [speed, amplitude, frequency, size] = *params;
    let h = |k| hash(i, k, seed);
    let base = lw.min(lh) * 0.035 * size;
    let r = base * (0.5 + h(1));
    let travel = lh + 2.0 * r;
    let v = speed * lh * 0.3 * (0.6 + 0.8 * h(2));
    Item {
        y: Wrapped {
            start: f64::from(lh + r - h(3) * travel),
            velocity: -f64::from(v),
            low: -f64::from(r),
            span: f64::from(travel),
        },
        x: Wrapped {
            start: f64::from(h(4) * lw),
            velocity: 0.0,
            low: 0.0,
            span: 0.0,
        },
        centre: Vec2::ZERO,
        size: Vec2::new(2.0 * f64::from(r), 2.0 * f64::from(r)),
        rotation: 0.0,
        alpha: 1.0,
        sway: (
            f64::from(amplitude * r / base.max(1e-3)),
            f64::from(frequency),
            f64::from(h(5)) * std::f64::consts::TAU,
        ),
    }
}
