//! CC Particle World, CC Particle Systems II and CC Mr. Mercury as pooled
//! particle sprites.
//!
//! The simulation ports EffectCraft's stepped particle engine (`effects/sim/
//! engine.rs` and `particle_fx.rs`, MIT OR Apache-2.0; see
//! `THIRD_PARTY_NOTICES.md`): 60 steps per second, hash-seeded spawns in the
//! producer ellipsoid, the ten Animation modes, gravity and resistance, and
//! the Particle group's size/colour/opacity over life. Particle World works in
//! layer widths seen through its effect camera; Particle Systems II in layer
//! heights. Each particle's sampled states become `M`/`V`/`R`/`C`/`F` commands
//! on a sprite reused across lifetimes ([`super::track::Pool`]). Floors, the
//! comp camera, textured squares and depth cues are not reproduced.

use crate::math::Vec2;
use crate::storyboarding::OsbOrigin;

use super::params::{LayerSpace, Params};
use super::particle_setup::setup;
use super::particle_sim::{Particle, SPS};
use super::track::{Pool, Sample};
use super::{Generated, GeneratorInput, TextureKind, TextureSource};

/// The texture drawn for Particle Type `kind`: streaks for Line and Motion
/// Polygon, soft dots for the spheres, bubble and star, squares otherwise.
fn type_texture(kind: i64) -> TextureKind {
    match kind {
        0 | 5 => TextureKind::Streak,
        1..=4 => TextureKind::Dot,
        _ => TextureKind::Bar,
    }
}

/// A drawn sample of particle `q` at layer position `at` (pixels), radius `r`
/// (pixels) and screen velocity `velocity` (pixels per second).
#[allow(clippy::too_many_arguments)]
fn sample(
    space: &LayerSpace,
    kind: i64,
    time: f64,
    at: Vec2,
    r: f64,
    velocity: Vec2,
    spin: f64,
    color: [f64; 3],
    alpha: f64,
) -> Sample {
    let texture = type_texture(kind).size();
    let speed = velocity.length().max(1e-6);
    let heading = velocity * (1.0 / speed);
    let (centre, width, length, rotation) = match kind {
        // A line trailing two radii behind the particle, as thick as 16 % of it.
        0 => {
            let rr = (r * 0.08).max(0.5);
            (
                at - heading * r,
                2.0 * rr,
                2.0 * r + 2.0 * rr,
                (-heading.x).atan2(heading.y),
            )
        }
        // Motion polygon: a trail as long as 1/20 s of travel.
        5 => {
            let rr = r * 0.5;
            let trail = speed * 0.05;
            (
                at - heading * (trail / 2.0),
                2.0 * rr,
                trail + 2.0 * rr,
                (-heading.x).atan2(heading.y),
            )
        }
        _ => (at, 2.0 * r, 2.0 * r, spin),
    };
    Sample {
        time,
        position: space.point(centre),
        scale: Vec2::new(
            space.length(width) / texture.x,
            space.length(length) / texture.y,
        ),
        rotation: rotation + space.rotation,
        color,
        alpha,
    }
}

/// CC Particle World / CC Particle Systems II.
pub(super) fn emitter(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let space = LayerSpace::of(input.comp, layer);
    let (lw, lh) = (space.size.x, space.size.y);
    let s = setup(input, &params, lh);
    let texture = textures.texture(type_texture(s.kind))?;
    let mut pool = Pool::new(texture, OsbOrigin::Centre, input.max_sprites);
    let colored = s.look.custom.is_some() || s.look.birth != [1.0; 3] || s.look.death != [1.0; 3];
    // Particle World's effect camera: Distance and FOV (layer widths).
    let half = |fov: f64| (fov.clamp(1.0, 179.0).to_radians() * 0.5).tan();
    let zoom = half(50.0)
        / half(params.number(
            &["extras/effectCamera/fov", "fov"],
            None,
            layer.start_time,
            50.0,
        ));
    let distance = params
        .number(
            &["extras/effectCamera/distance", "distance"],
            None,
            layer.start_time,
            2.0,
        )
        .max(0.01)
        * zoom;
    let focal = 2.0 * zoom;
    let producer_at = |time: f64| -> [f32; 3] {
        if s.world {
            let n = |aliases: &[&str]| params.number(aliases, None, time, 0.0) as f32;
            [
                n(&["producer/positionX", "positionX"]),
                n(&["producer/positionY", "positionY"]),
                n(&["producer/positionZ", "positionZ"]),
            ]
        } else {
            let point = params.point(
                &["producer/position", "position", "producer"],
                None,
                time,
                space.size,
                Vec2::new(0.5, 0.5),
            );
            [
                (point.x / lh.max(1.0)) as f32,
                (point.y / lh.max(1.0)) as f32,
                0.0,
            ]
        }
    };
    let opacity = |time: f64| {
        let keys = super::super::after_effects::channel(layer, "opacity", "");
        crate::after_effects::sample_channel_keyframes(keys, time).map_or(1.0, |(value, _)| value)
    };
    let steps = ((layer.end_time - layer.start_time).max(0.0) / 1000.0 * SPS).floor() as u64;
    let record_every = (SPS / input.frame_rate.clamp(1.0, SPS)).round().max(1.0) as u64;
    let mut alive: Vec<(Particle, usize, Vec<Sample>)> = Vec::new();
    let (mut carry, mut next_id) = (0.0f64, 0u32);
    for step in 0..steps {
        let layer_seconds = step as f64 / SPS;
        let time = layer.start_time + (step + 1) as f64 * 1000.0 / SPS;
        let producer = producer_at(layer.start_time + layer_seconds * 1000.0);
        for (q, _, _) in &mut alive {
            s.phys.advance(q, layer_seconds as f32, producer);
        }
        let mut index = 0;
        while index < alive.len() {
            if alive[index].0.age < alive[index].0.life {
                index += 1;
                continue;
            }
            let (_, slot, samples) = alive.swap_remove(index);
            if samples.is_empty() {
                pool.release(slot);
            } else {
                pool.finish(slot, &samples, colored);
            }
        }
        let rate = params
            .number(&["birthRate"], None, time, s.default_rate)
            .max(0.0)
            * s.rate_unit;
        carry += rate / SPS;
        let births = carry.floor() as u32;
        carry -= f64::from(births);
        for _ in 0..births {
            let id = next_id;
            next_id = next_id.wrapping_add(1);
            if let Some(slot) = pool.acquire(time) {
                alive.push((s.phys.spawn(id, producer), slot, Vec::new()));
            }
        }
        if (step + 1) % record_every != 0 {
            continue;
        }
        let fade = opacity(time);
        for (q, _, samples) in &mut alive {
            let (color, alpha, size) = s.look.at(q);
            let spin = (q.id % 628) as f64 * 0.01 + f64::from(q.age) * 2.0;
            let drawn = if s.world {
                let depth = distance + f64::from(q.p[2]);
                if depth <= 0.025 * distance {
                    None
                } else {
                    let k = focal / depth;
                    let at = Vec2::new(
                        lw * 0.5 + f64::from(q.p[0]) * lw * k,
                        lh * 0.5 + f64::from(q.p[1]) * lw * k,
                    );
                    let velocity = Vec2::new(f64::from(q.v[0]), f64::from(q.v[1])) * (lw * k);
                    Some((at, f64::from(size) * 0.5 * lw * k * 0.25, velocity))
                }
            } else {
                let at = Vec2::new(f64::from(q.p[0]), f64::from(q.p[1])) * lh;
                let velocity = Vec2::new(f64::from(q.v[0]), f64::from(q.v[1])) * lh;
                Some((at, f64::from(size) * lh * s.size_unit, velocity))
            };
            let (at, r, velocity, alpha) = match drawn {
                Some((at, r, velocity)) => (at, r, velocity, f64::from(alpha) * fade),
                None => (Vec2::new(lw * 0.5, lh * 0.5), 0.0, Vec2::UNIT_Y, 0.0),
            };
            samples.push(sample(
                &space, s.kind, time, at, r, velocity, spin, color, alpha,
            ));
        }
    }
    for (_, slot, samples) in alive {
        if samples.is_empty() {
            pool.release(slot);
        } else {
            pool.finish(slot, &samples, colored);
        }
    }
    let mut notes = Vec::new();
    if pool.dropped > 0 {
        notes.push(format!(
            "generator: `{}` dropped {} particle(s) beyond the {}-sprite cap",
            layer.name, pool.dropped, input.max_sprites
        ));
    }
    Ok(Generated {
        sprites: pool.into_sprites(s.additive),
        composite_original: s.composite,
        notes,
    })
}
