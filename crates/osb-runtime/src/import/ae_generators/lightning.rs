//! Lightning as bar sprites, one glow and one core per bolt segment.
//!
//! Ports EffectCraft's Lightning (`effects/src/textfx.rs` `bolt_plan`, MIT OR
//! Apache-2.0; see `THIRD_PARTY_NOTICES.md`): a main bolt of Segments from the
//! Start to the End Point, displaced by smooth value noise (Amplitude, the
//! Stability-slowed Speed phase), refined by midpoint displacement (Detail
//! Level / Amplitude), pulled by Pull Force and branching up to three levels
//! deep. Every frame the bolt is rebuilt (re-seeded with Rerun At Each Frame);
//! segment `k` of every frame is drawn by the same two sprites: a soft glow
//! of the Outside Color as wide as the segment plus Width, and a core of the
//! Inside Color. Add and Screen blending draw additively.

use std::f64::consts::PI;

use crate::math::{Color4, Vec2};
use crate::storyboarding::{OsbOrigin, OsbSprite};

use super::closed_form::{frames, layer_opacity};
use super::params::{LayerSpace, Params};
use super::particle_sim::hash;
use super::track::{write_track, Sample};
use super::{Generated, GeneratorInput, TextureKind, TextureSource};

/// Smooth 1-D value noise in `[-1, 1]`.
fn vnoise(i: u32, t: f64, seed: u32) -> f64 {
    let k = t.floor();
    let f = t - k;
    let a = f64::from(hash(i, k as i64 as u32, seed)) * 2.0 - 1.0;
    let c = f64::from(hash(i, (k as i64 + 1) as u32, seed)) * 2.0 - 1.0;
    a + (c - a) * f * f * (3.0 - 2.0 * f)
}

struct Bolt {
    seed: u32,
    phase: f64,
    stability: f64,
    detail: u32,
    detail_amp: f64,
    pull: [f64; 2],
    counter: u32,
}

impl Bolt {
    /// One bolt from `a` to `z` with `n` segments of amplitude `amp`.
    fn path(&mut self, a: Vec2, z: Vec2, n: usize, amp: f64, fixed_end: bool) -> Vec<Vec2> {
        let d = z - a;
        let len = d.length().max(1e-9);
        let normal = Vec2::new(-d.y / len, d.x / len);
        let id = self.counter;
        self.counter += 1;
        let mut points: Vec<Vec2> = (0..=n)
            .map(|i| {
                let t = i as f64 / n as f64;
                let envelope = if fixed_end { (t * PI).sin() } else { t.sqrt() };
                let offset = vnoise(
                    id * 1000 + i as u32,
                    self.phase * (1.0 - self.stability * 0.9) + i as f64 * 0.37,
                    self.seed,
                ) * amp
                    * envelope;
                let pull = t * t * len * 0.25;
                a + d * t + normal * offset + Vec2::new(self.pull[0], self.pull[1]) * pull
            })
            .collect();
        for level in 0..self.detail {
            let mut next = Vec::with_capacity(points.len() * 2);
            for (j, pair) in points.windows(2).enumerate() {
                let (p0, p1) = (pair[0], pair[1]);
                let e = p1 - p0;
                let l = e.length();
                let o = vnoise(
                    id * 7919 + level * 131 + j as u32,
                    self.phase * 1.7 + j as f64 * 0.61,
                    self.seed ^ 0x55,
                ) * l
                    * self.detail_amp;
                next.push(p0);
                next.push((p0 + p1) * 0.5 + Vec2::new(-e.y, e.x) * (o / l.max(1e-9)));
            }
            next.push(*points.last().unwrap_or(&a));
            points = next;
        }
        points
    }
}

/// The bolt's segments at layer time `t` (seconds): ends and radius (px).
fn segments(
    params: &Params<'_>,
    space: &LayerSpace,
    time: f64,
    t: f64,
    frame: f64,
    seed: u32,
) -> Vec<(Vec2, Vec2, f64)> {
    let n = |aliases: &[&str], default: f64| params.number(aliases, None, time, default);
    let start = params.point(&["startPoint"], None, time, space.size, Vec2::new(0.1, 0.5));
    let end = params.point(&["endPoint"], None, time, space.size, Vec2::new(0.9, 0.5));
    let rerun = params.flag(&["rerunAtEachFrame"], None, false);
    let seed = (n(&["randomSeed"], 1.0) as i64 as u32)
        ^ seed
        ^ if rerun {
            (frame as i64 as u32).wrapping_mul(2_654_435_761)
        } else {
            0
        };
    let pull_direction = (n(&["pullDirection"], 0.0) - 90.0).to_radians();
    let pull_force = n(&["pullForce"], 0.0) / 100.0;
    let width = n(&["width"], 10.0).max(0.2);
    let variation = n(&["widthVariation"], 0.25).clamp(0.0, 1.0);
    let mut bolt = Bolt {
        seed,
        phase: if rerun {
            0.0
        } else {
            t * n(&["speed"], 10.0) * 0.25
        },
        stability: n(&["stability"], 0.3).clamp(0.0, 1.0),
        detail: n(&["detailLevel"], 2.0).round().clamp(0.0, 6.0) as u32,
        detail_amp: n(&["detailAmplitude"], 0.3).clamp(0.0, 1.0) * 0.5,
        pull: [
            pull_direction.cos() * pull_force,
            pull_direction.sin() * pull_force,
        ],
        counter: 0,
    };
    let count = n(&["segments"], 7.0).round().clamp(1.0, 64.0) as usize;
    let amp = n(&["amplitude"], 10.0);
    let main = bolt.path(
        start,
        end,
        count,
        amp,
        params.flag(&["fixedEndpoint"], None, false),
    );
    let branching = n(&["branching"], 0.4).clamp(0.0, 1.0);
    let rebranching = n(&["rebranching"], 0.3).clamp(0.0, 1.0);
    let branch_angle = n(&["branchAngle"], 20.0).to_radians();
    let branch_length = n(&["branchSegLength", "branchSegmentLength"], 0.5).max(0.0);
    let branch_segments = n(&["branchSegments"], 4.0).round().clamp(1.0, 32.0) as usize;
    let branch_width = n(&["branchWidth"], 0.7).clamp(0.0, 1.0);
    let main_length: f64 = main.windows(2).map(|w| (w[1] - w[0]).length()).sum();
    let segment_length = main_length / count as f64;
    let mut lines: Vec<(Vec<Vec2>, f64)> = vec![(main.clone(), 1.0)];
    let mut queue: Vec<(Vec<Vec2>, f64, u32)> = vec![(main, 1.0, 0)];
    while let Some((points, w, depth)) = queue.pop() {
        if depth >= 3 || lines.len() > 256 {
            continue;
        }
        let probability = if depth == 0 { branching } else { rebranching };
        for (i, pair) in points.windows(2).enumerate() {
            if f64::from(hash(
                i as u32 + depth * 977,
                lines.len() as u32,
                seed ^ 0xB7,
            )) >= probability * 0.35
            {
                continue;
            }
            let (p0, p1) = (pair[0], pair[1]);
            let base = (p1.y - p0.y).atan2(p1.x - p0.x);
            let side = if hash(i as u32, depth + 3, seed) < 0.5 {
                -1.0
            } else {
                1.0
            };
            let angle =
                base + side * branch_angle * (0.5 + f64::from(hash(i as u32, depth + 9, seed)));
            let l = segment_length * branch_length * branch_segments as f64;
            let z = p0 + Vec2::new(angle.cos(), angle.sin()) * l;
            let branch = bolt.path(p0, z, branch_segments, amp * 0.5, false);
            lines.push((branch.clone(), w * branch_width));
            queue.push((branch, w * branch_width, depth + 1));
        }
    }
    let mut out = Vec::new();
    for (li, (points, w)) in lines.iter().enumerate() {
        for (i, pair) in points.windows(2).enumerate() {
            let v = 1.0 - variation * f64::from(hash(i as u32, li as u32, seed ^ 0x77));
            out.push((pair[0], pair[1], width * 0.5 * w * v));
        }
    }
    out
}

/// Lightning.
pub(super) fn lightning(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let space = LayerSpace::of(input.comp, layer);
    let width = params.number(&["width"], None, at, 10.0).max(0.2);
    let core = params.number(&["coreWidth"], None, at, 0.4).clamp(0.0, 1.0);
    let outside = params.color(
        &["outsideColor"],
        None,
        at,
        Color4::new(0.36, 0.25, 0.9, 1.0),
    );
    let inside = params.color(&["insideColor"], None, at, Color4::WHITE);
    let additive = matches!(params.choice(&["blendingMode"], None, 0), 1 | 2);
    let slots = (input.max_sprites / 2).max(1);
    let glow = textures.texture(TextureKind::Beam)?;
    let bar = textures.texture(TextureKind::Bar)?;
    let (glow_size, bar_size) = (TextureKind::Beam.size(), TextureKind::Bar.size());
    let duration = (layer.end_time - layer.start_time).max(0.0) / 1000.0;
    let ms = |t: f64| layer.start_time + t * 1000.0;
    let seed = input.seed as u32;
    let mut tracks: Vec<(Vec<Sample>, Vec<Sample>)> = Vec::new();
    let mut dropped = 0usize;
    for t in frames(0.0, duration, input.frame_rate) {
        let time = ms(t);
        let frame = (t * input.frame_rate).floor();
        let fade = layer_opacity(layer, time);
        let segs = segments(&params, &space, time, t, frame, seed);
        dropped = dropped.max(segs.len().saturating_sub(slots));
        while tracks.len() < segs.len().min(slots) {
            tracks.push((Vec::new(), Vec::new()));
        }
        for (k, (outer, inner)) in tracks.iter_mut().enumerate() {
            let drawn = segs.get(k).copied();
            let (a, b, r) = drawn.unwrap_or_else(|| {
                // A missing segment stays where it was, hidden.
                let last = outer
                    .last()
                    .map_or(Vec2::ZERO, |sample: &Sample| sample.position);
                (last, last, 0.0)
            });
            let along = b - a;
            let rotation = along.y.atan2(along.x) + space.rotation;
            let alpha = if drawn.is_some() { fade } else { 0.0 };
            let piece = |thickness: f64, size: Vec2, color: Color4, alpha: f64| Sample {
                time,
                position: if drawn.is_some() {
                    space.point((a + b) * 0.5)
                } else {
                    a
                },
                scale: Vec2::new(
                    space.length(along.length() + thickness) / size.x,
                    space.length(thickness) / size.y,
                ),
                rotation,
                color: [color.r, color.g, color.b],
                alpha,
            };
            outer.push(piece(2.0 * r + width, glow_size, outside, alpha * 0.8));
            inner.push(piece((2.0 * r * core).max(0.6), bar_size, inside, alpha));
        }
    }
    let mut sprites = Vec::new();
    for (outer, inner) in tracks {
        for (texture, samples) in [(&glow, outer), (&bar, inner)] {
            if samples.iter().all(|sample| sample.alpha <= 0.0) {
                continue;
            }
            let mut sprite = OsbSprite::new(texture.clone(), OsbOrigin::Centre);
            write_track(&mut sprite, &samples, true, false);
            if additive {
                sprite.parameter(
                    layer.start_time,
                    layer.end_time,
                    crate::storyboarding::ParameterType::Additive,
                    1.0,
                    1.0,
                    crate::animations::OsbEasing::None,
                );
            }
            sprites.push(sprite);
        }
    }
    let mut notes = Vec::new();
    if dropped > 0 {
        notes.push(format!(
            "generator: `{}` drew {slots} of up to {} bolt segments (sprite cap)",
            layer.name,
            slots + dropped
        ));
    }
    Ok(Generated {
        sprites,
        composite_original: true,
        notes,
    })
}
