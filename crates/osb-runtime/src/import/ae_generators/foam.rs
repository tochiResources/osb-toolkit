//! Foam as pooled bubble sprites.
//!
//! Ports EffectCraft's Foam simulation (`effects/src/sim2/foam.rs`, MIT OR
//! Apache-2.0; see `THIRD_PARTY_NOTICES.md`): 30 steps per second, bubbles
//! born in the rotated producer rectangle grow to their size, drift towards
//! the wind with turbulence and viscosity, push overlapping neighbours apart
//! (less when sticky), and pop at their Strength-shortened lifespan, pushing
//! nearby bubbles away. Each bubble is one sprite lifetime (Draft view's pale
//! blue bubbles, or the Rendered view's built-in textures), reused across
//! bubbles. The Flow Map, a User Defined bubble texture and the Environment
//! Map are not reproduced.

use std::collections::HashMap;

use crate::math::Vec2;
use crate::storyboarding::OsbOrigin;

use super::closed_form::layer_opacity;
use super::params::{LayerSpace, Params};
use super::particle_sim::{signed_hash, value_noise};
use super::track::{Pool, Sample};
use super::{Generated, GeneratorInput, TextureKind, TextureSource};

/// Simulation steps per second.
const STEPS: f64 = 30.0;

/// The most bubbles simulated at once.
const MAX_BUBBLES: usize = 3000;

struct Bubble {
    p: [f32; 2],
    v: [f32; 2],
    age: f32,
    size: f32,
    spin: f32,
    id: u32,
    /// The pooled sprite and its samples (`None`: over the sprite cap, still simulated).
    track: Option<(usize, Vec<Sample>)>,
}

/// Foam.
pub(super) fn foam(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let space = LayerSpace::of(input.comp, layer);
    let (lw, lh) = (space.size.x as f32, space.size.y as f32);
    let n = |aliases: &[&str], default: f64| params.number(aliases, None, at, default) as f32;
    let unit = lw * 0.01;
    let producer = params.point(
        &["producer/producerPoint", "producerPoint"],
        None,
        at,
        space.size,
        Vec2::new(0.5, 0.5),
    );
    let producer = [producer.x as f32, producer.y as f32];
    let (psx, psy) = (
        n(&["producer/producerXSize", "producerXSize"], 0.05) * lw,
        n(&["producer/producerYSize", "producerYSize"], 0.05) * lh,
    );
    let orientation = n(
        &["producer/producerOrientation", "producerOrientation"],
        0.0,
    )
    .to_radians();
    let rate = n(&["producer/productionRate", "productionRate"], 1.0).max(0.0);
    let size = n(&["bubbles/size", "size"], 0.5).max(0.0);
    let size_variance = n(&["bubbles/sizeVariance", "sizeVariance"], 0.5);
    let lifespan = n(&["bubbles/lifespan", "lifespan"], 300.0).max(1.0);
    let growth = n(
        &[
            "bubbles/bubbleGrowthSpeed",
            "bubbleGrowthSpeed",
            "growthSpeed",
        ],
        0.1,
    )
    .max(0.0001);
    let frailty = 1.0 - (n(&["bubbles/strength", "strength"], 10.0) / 20.0).clamp(0.0, 1.0);
    let initial_speed = n(&["physics/initialSpeed", "initialSpeed"], 0.0);
    let initial_direction = n(&["physics/initialDirection", "initialDirection"], 0.0).to_radians();
    let wind = n(&["physics/windSpeed", "windSpeed"], 0.5);
    let wind_direction = n(&["physics/windDirection", "windDirection"], 90.0).to_radians();
    let turbulence = n(&["physics/turbulence", "turbulence"], 0.5);
    let wobble = n(&["physics/wobbleAmount", "wobbleAmount"], 0.05).max(0.0);
    let repulsion = n(&["physics/repulsion", "repulsion"], 1.0);
    let pop_velocity = n(&["physics/popVelocity", "popVelocity"], 1.0);
    let viscosity = n(&["physics/viscosity", "viscosity"], 0.1).clamp(0.0, 1.0);
    let sticky = n(&["physics/stickiness", "stickiness"], 0.75).clamp(0.0, 1.0);
    let zoom = n(&["zoom"], 1.0).max(0.01);
    let universe = n(&["universeSize"], 1.0).max(0.01);
    let seed = (n(&["randomSeed"], 1.0) as u32).wrapping_mul(0x68e3_1da4) ^ input.seed as u32;
    let view = params.choice(&["view"], None, 0);
    let texture_choice = params.choice(&["rendering/bubbleTexture", "bubbleTexture"], None, 0);
    let orient = params.choice(
        &["rendering/bubbleOrientation", "bubbleOrientation"],
        None,
        0,
    );
    let blend = params.choice(&["rendering/blendMode", "blendMode"], None, 0);
    let zoom_producer = params.flag(
        &["producer/zoomProducerPoint", "zoomProducerPoint"],
        None,
        false,
    );
    let (color, kind) = if view != 2 {
        ([0.55, 0.75, 1.0], TextureKind::Bubble)
    } else {
        match texture_choice {
            1 => ([0.95, 0.95, 0.92], TextureKind::Dot),
            2 => ([1.0, 0.6, 0.8], TextureKind::Bubble),
            3 => ([0.8, 0.85, 0.75], TextureKind::Bubble),
            4 => ([0.97, 0.97, 0.95], TextureKind::Disc),
            _ => ([1.0; 3], TextureKind::Bubble),
        }
    };
    let texture = textures.texture(kind)?;
    let tex = kind.size().x;
    let mut pool = Pool::new(texture, OsbOrigin::Centre, input.max_sprites);
    let wind_vector = [
        wind_direction.sin() * wind * unit,
        -wind_direction.cos() * wind * unit,
    ];
    let pop_age = |id: u32| lifespan * (1.0 - frailty * (signed_hash(id, 11, seed) * 0.5 + 0.5));
    let radius = |q: &Bubble| q.size * unit * 3.0 * (q.age * growth).min(1.0);
    let (ux0, uy0) = (-(universe - 1.0) * 0.5 * lw, -(universe - 1.0) * 0.5 * lh);
    let (ux1, uy1) = (lw - ux0, lh - uy0);
    let (cx, cy) = if zoom_producer {
        (producer[0], producer[1])
    } else {
        (lw * 0.5, lh * 0.5)
    };
    let steps = ((layer.end_time - layer.start_time).max(0.0) / 1000.0 * STEPS).floor() as u64;
    let mut bubbles: Vec<Bubble> = Vec::new();
    let (mut carry, mut next) = (0.0f32, 0u32);
    for step in 0..steps {
        let t = step as f32 / STEPS as f32;
        let time = layer.start_time + (step + 1) as f64 * 1000.0 / STEPS;
        carry += rate;
        let births = carry.floor() as u32;
        carry -= births as f32;
        for _ in 0..births {
            if bubbles.len() >= MAX_BUBBLES {
                break;
            }
            let id = next;
            next = next.wrapping_add(1);
            let (ux, uy) = (
                signed_hash(id, 1, seed) * 0.5 * psx,
                signed_hash(id, 2, seed) * 0.5 * psy,
            );
            let (so, co) = orientation.sin_cos();
            bubbles.push(Bubble {
                p: [
                    producer[0] + ux * co - uy * so,
                    producer[1] + ux * so + uy * co,
                ],
                v: [
                    initial_direction.sin() * initial_speed * unit,
                    -initial_direction.cos() * initial_speed * unit,
                ],
                age: 0.0,
                size: (size * (1.0 + size_variance * signed_hash(id, 3, seed))).max(0.01),
                spin: signed_hash(id, 12, seed) * std::f32::consts::PI,
                id,
                track: pool.acquire(time).map(|slot| (slot, Vec::new())),
            });
        }
        for q in &mut bubbles {
            let scale = lw * 0.15;
            let n1 = value_noise(q.p[0] / scale, q.p[1] / scale, t * 0.5, seed) - 0.5;
            let n2 = value_noise(q.p[0] / scale + 19.0, q.p[1] / scale, t * 0.5, seed) - 0.5;
            for c in 0..2 {
                q.v[c] += (wind_vector[c] - q.v[c]) * 0.1;
                q.v[c] *= 1.0 - viscosity * 0.5;
            }
            q.v[0] += n1 * turbulence * unit;
            q.v[1] += n2 * turbulence * unit;
            q.spin += q.v[0] / radius(q).max(0.5);
        }
        if repulsion > 0.0 && bubbles.len() > 1 {
            repel(&mut bubbles, &radius, repulsion, sticky);
        }
        for q in &mut bubbles {
            q.p[0] += q.v[0];
            q.p[1] += q.v[1];
            q.age += 1.0;
        }
        let popped: Vec<([f32; 2], f32)> = bubbles
            .iter()
            .filter(|q| q.age >= pop_age(q.id))
            .map(|q| (q.p, radius(q)))
            .collect();
        if pop_velocity != 0.0 {
            for (centre, r) in &popped {
                let reach = (r * 3.0).max(unit);
                for q in &mut bubbles {
                    let (dx, dy) = (q.p[0] - centre[0], q.p[1] - centre[1]);
                    let d = (dx * dx + dy * dy).sqrt();
                    if d > 1e-4 && d < reach {
                        let f = pop_velocity * unit * (1.0 - d / reach) / d;
                        q.v[0] += dx * f;
                        q.v[1] += dy * f;
                    }
                }
            }
        }
        let fade = layer_opacity(layer, time);
        let mut index = 0;
        while index < bubbles.len() {
            let q = &bubbles[index];
            let gone = q.age >= pop_age(q.id)
                || q.p[0] <= ux0
                || q.p[0] >= ux1
                || q.p[1] <= uy0
                || q.p[1] >= uy1;
            if gone {
                if let Some((slot, samples)) = bubbles.swap_remove(index).track {
                    if samples.is_empty() {
                        pool.release(slot);
                    } else {
                        pool.finish(slot, &samples, color != [1.0; 3]);
                    }
                }
                continue;
            }
            let wobbled = if wobble > 0.0 {
                1.0 + wobble * 0.15 * (q.age * 0.35 + signed_hash(q.id, 13, seed) * 6.0).sin()
            } else {
                1.0
            };
            let r = f64::from(radius(q) * wobbled * zoom);
            let centre = Vec2::new(
                f64::from(cx + (q.p[0] - cx) * zoom),
                f64::from(cy + (q.p[1] - cy) * zoom),
            );
            let rotation = match orient {
                1 => f64::from(q.spin),
                2 => f64::from(q.v[1].atan2(q.v[0])),
                _ => 0.0,
            };
            let alpha = f64::from(((pop_age(q.id) - q.age) / 5.0).clamp(0.0, 1.0)) * fade;
            let scale = space.length(2.0 * r) / tex;
            let sample = Sample {
                time,
                position: space.point(centre),
                scale: Vec2::new(scale, scale),
                rotation: rotation + space.rotation,
                color,
                alpha,
            };
            if let Some((_, samples)) = &mut bubbles[index].track {
                samples.push(sample);
            }
            index += 1;
        }
    }
    for q in bubbles {
        if let Some((slot, samples)) = q.track {
            if samples.is_empty() {
                pool.release(slot);
            } else {
                pool.finish(slot, &samples, color != [1.0; 3]);
            }
        }
    }
    let mut notes = Vec::new();
    if pool.dropped > 0 {
        notes.push(format!(
            "generator: `{}` simulated but did not draw {} bubble(s) beyond the {}-sprite cap",
            layer.name, pool.dropped, input.max_sprites
        ));
    }
    Ok(Generated {
        sprites: pool.into_sprites(blend == 0 && view == 2),
        composite_original: false,
        notes,
    })
}

/// Pushes overlapping bubbles apart (grid hashed, deterministic order).
fn repel(bubbles: &mut [Bubble], radius: &dyn Fn(&Bubble) -> f32, repulsion: f32, sticky: f32) {
    let largest = bubbles.iter().map(radius).fold(0.0f32, f32::max).max(1.0);
    let cell = largest * 2.0;
    let key = |q: &Bubble| {
        (
            (q.p[0] / cell).floor() as i32,
            (q.p[1] / cell).floor() as i32,
        )
    };
    let mut grid: HashMap<(i32, i32), Vec<usize>> = HashMap::new();
    for (index, q) in bubbles.iter().enumerate() {
        grid.entry(key(q)).or_default().push(index);
    }
    let mut push = vec![[0.0f32; 2]; bubbles.len()];
    for (i, q) in bubbles.iter().enumerate() {
        let (gx, gy) = key(q);
        for dy in -1..=1 {
            for dx in -1..=1 {
                let Some(list) = grid.get(&(gx + dx, gy + dy)) else {
                    continue;
                };
                for &j in list.iter().filter(|&&j| j > i) {
                    let o = &bubbles[j];
                    let (ddx, ddy) = (o.p[0] - q.p[0], o.p[1] - q.p[1]);
                    let d = (ddx * ddx + ddy * ddy).sqrt().max(1e-4);
                    let overlap = radius(q) + radius(o) - d;
                    if overlap > 0.0 {
                        let f = overlap * 0.5 * repulsion.min(4.0) * (1.0 - sticky * 0.5) / d;
                        push[i][0] -= ddx * f;
                        push[i][1] -= ddy * f;
                        push[j][0] += ddx * f;
                        push[j][1] += ddy * f;
                    }
                }
            }
        }
    }
    for (q, d) in bubbles.iter_mut().zip(&push) {
        q.p[0] += d[0].clamp(-largest, largest);
        q.p[1] += d[1].clamp(-largest, largest);
    }
}
