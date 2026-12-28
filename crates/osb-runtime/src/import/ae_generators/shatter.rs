//! Shatter as one textured sprite per piece.
//!
//! Follows EffectCraft's Shatter (`effects/src/sim2/shatter.rs`, MIT OR
//! Apache-2.0; see `THIRD_PARTY_NOTICES.md`): the layer is cut into the
//! Pattern's pieces (Bricks, Glass, Hexagons, Squares, Triangles) at
//! Repetitions per layer width; pieces whose centre lies inside a Force sphere
//! break, flying out with drag-damped ballistics under gravity and tumbling.
//! Each piece is a sprite cut from the layer ([`super::pieces`]), sampled per
//! frame. Past the sprite cap the pattern is coarsened. Custom shatter maps,
//! Gradient layers, extrusion sides, lighting and the wireframe views are not
//! reproduced (wireframe views draw the rendered pieces).

use crate::math::{Color4, Vec2};
use crate::storyboarding::{OsbOrigin, OsbSprite};

use super::closed_form::{frames, layer_opacity};
use super::params::{LayerSpace, Params};
use super::particle_sim::{hash, signed_hash};
use super::pieces::{piece_sample, rot_axis, Camera, Pixels, IDENTITY};
use super::track::{write_track, Sample};
use super::{Generated, GeneratorInput, TextureSource};

/// Pattern cells (polygons in pattern space) covering `[x0, x1] × [y0, y1]`.
fn pattern_cells(kind: i64, cell: f64, bounds: [f64; 4], seed: u32) -> Vec<Vec<[f64; 2]>> {
    let [x0, y0, x1, y1] = bounds;
    let mut out = Vec::new();
    let (i0, i1) = (
        (x0 / cell).floor() as i64 - 1,
        (x1 / cell).ceil() as i64 + 1,
    );
    let (j0, j1) = (
        (y0 / cell).floor() as i64 - 1,
        (y1 / cell).ceil() as i64 + 1,
    );
    match kind {
        0 => {
            let bh = cell * 0.5;
            for r in (y0 / bh).floor() as i64 - 1..=(y1 / bh).ceil() as i64 + 1 {
                let shift = if r.rem_euclid(2) == 1 {
                    cell * 0.5
                } else {
                    0.0
                };
                for i in i0..=i1 {
                    let (x, y) = (i as f64 * cell + shift, r as f64 * bh);
                    out.push(vec![[x, y], [x + cell, y], [x + cell, y + bh], [x, y + bh]]);
                }
            }
        }
        1 => {
            // A jittered lattice split into triangles along a random diagonal.
            let jitter = |i: i64, j: i64| -> [f64; 2] {
                let (a, b) = (i as u32, j as u32);
                [
                    i as f64 * cell
                        + f64::from(signed_hash(a, b.wrapping_add(17), seed)) * cell * 0.35,
                    j as f64 * cell
                        + f64::from(signed_hash(a, b.wrapping_add(91), seed)) * cell * 0.35,
                ]
            };
            for j in j0..=j1 {
                for i in i0..=i1 {
                    let (p00, p10) = (jitter(i, j), jitter(i + 1, j));
                    let (p11, p01) = (jitter(i + 1, j + 1), jitter(i, j + 1));
                    if hash(i as u32, j as u32, seed ^ 0x55) < 0.5 {
                        out.push(vec![p00, p10, p11]);
                        out.push(vec![p00, p11, p01]);
                    } else {
                        out.push(vec![p00, p10, p01]);
                        out.push(vec![p10, p11, p01]);
                    }
                }
            }
        }
        2 => {
            let r = cell / 3f64.sqrt();
            let (dx, dy) = (1.5 * r, 3f64.sqrt() * r);
            for ci in (x0 / dx).floor() as i64 - 1..=(x1 / dx).ceil() as i64 + 1 {
                for rj in (y0 / dy).floor() as i64 - 1..=(y1 / dy).ceil() as i64 + 1 {
                    let cx = ci as f64 * dx;
                    let cy = (rj as f64 + if ci.rem_euclid(2) == 1 { 0.5 } else { 0.0 }) * dy;
                    out.push(
                        (0..6)
                            .map(|k| {
                                let a = k as f64 * std::f64::consts::PI / 3.0;
                                [cx + r * a.cos(), cy + r * a.sin()]
                            })
                            .collect(),
                    );
                }
            }
        }
        3 => {
            for j in j0..=j1 {
                for i in i0..=i1 {
                    let (x, y) = (i as f64 * cell, j as f64 * cell);
                    out.push(vec![
                        [x, y],
                        [x + cell, y],
                        [x + cell, y + cell],
                        [x, y + cell],
                    ]);
                }
            }
        }
        _ => {
            for j in j0..=j1 {
                for i in i0..=i1 {
                    let (x, y) = (i as f64 * cell, j as f64 * cell);
                    if (i + j).rem_euclid(2) == 0 {
                        out.push(vec![[x, y], [x + cell, y], [x, y + cell]]);
                        out.push(vec![[x + cell, y], [x + cell, y + cell], [x, y + cell]]);
                    } else {
                        out.push(vec![[x, y], [x + cell, y], [x + cell, y + cell]]);
                        out.push(vec![[x, y], [x + cell, y + cell], [x, y + cell]]);
                    }
                }
            }
        }
    }
    out
}

/// `∫0^t e^{-ks} ds` and `∫0^t ∫0^u e^{-ks} ds du` (drag-damped ballistics).
fn drag_factors(k: f64, t: f64) -> (f64, f64) {
    if k < 1e-6 {
        (t, 0.5 * t * t)
    } else {
        let e = (-k * t).exp();
        ((1.0 - e) / k, t / k - (1.0 - e) / (k * k))
    }
}

/// The pattern's pieces in layer pixels that overlap the layer.
fn pieces_of(
    kind: i64,
    cell: f64,
    origin: Vec2,
    direction: f64,
    size: Vec2,
    seed: u32,
) -> Vec<Vec<Vec2>> {
    let (sd, cd) = direction.sin_cos();
    let corners =
        [[0.0, 0.0], [size.x, 0.0], [size.x, size.y], [0.0, size.y]].map(|c: [f64; 2]| {
            let (dx, dy) = (c[0] - origin.x, c[1] - origin.y);
            [dx * cd + dy * sd, -dx * sd + dy * cd]
        });
    let fold = |axis: usize, f: fn(f64, f64) -> f64, start: f64| {
        corners.iter().map(|c| c[axis]).fold(start, f)
    };
    let bounds = [
        fold(0, f64::min, f64::INFINITY),
        fold(1, f64::min, f64::INFINITY),
        fold(0, f64::max, f64::NEG_INFINITY),
        fold(1, f64::max, f64::NEG_INFINITY),
    ];
    pattern_cells(kind, cell, bounds, seed)
        .into_iter()
        .map(|poly| {
            poly.into_iter()
                .map(|q| {
                    Vec2::new(
                        origin.x + q[0] * cd - q[1] * sd,
                        origin.y + q[0] * sd + q[1] * cd,
                    )
                })
                .collect::<Vec<Vec2>>()
        })
        .filter(|poly| {
            let (min_x, max_x) = poly
                .iter()
                .fold((f64::INFINITY, f64::NEG_INFINITY), |(a, b), p| {
                    (a.min(p.x), b.max(p.x))
                });
            let (min_y, max_y) = poly
                .iter()
                .fold((f64::INFINITY, f64::NEG_INFINITY), |(a, b), p| {
                    (a.min(p.y), b.max(p.y))
                });
            max_x >= 0.0 && max_y >= 0.0 && min_x <= size.x && min_y <= size.y
        })
        .collect()
}

/// Shatter.
pub(super) fn shatter(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let space = LayerSpace::of(input.comp, layer);
    let size = space.size;
    let lw = size.x;
    let n = |aliases: &[&str], default: f64| params.number(aliases, None, at, default);
    let kind = params.choice(&["shape/pattern", "pattern"], None, 0);
    if kind >= 5 {
        return Err("Custom shatter maps need the map layer's pixels".to_string());
    }
    let render = params.choice(&["render"], None, 0);
    let seed = (n(&["randomSeed"], 0.0) as u32).wrapping_mul(0x9e37_79b1) ^ input.seed as u32;
    let origin = params.point(
        &["shape/origin", "origin"],
        None,
        at,
        size,
        Vec2::new(0.5, 0.5),
    );
    let direction = n(&["shape/direction", "direction"], 0.0).to_radians();
    let requested = n(&["shape/repetitions", "repetitions"], 10.0).clamp(1.0, 500.0);
    let mut repetitions = requested;
    let mut polys = pieces_of(kind, lw / repetitions, origin, direction, size, seed);
    while polys.len() > input.max_sprites && repetitions > 1.0 {
        repetitions = (repetitions * 0.9).max(1.0);
        polys = pieces_of(kind, lw / repetitions, origin, direction, size, seed);
    }
    let forces: Vec<(Vec2, f64, f64, f64)> =
        [("force1", (0.5, 0.5), 0.4), ("force2", (0.25, 0.25), 0.0)]
            .into_iter()
            .map(|(group, (fx, fy), radius)| {
                let key = |id: &str| format!("{group}/{group}{id}");
                let alias = |id: &str| format!("{group}/{}", id.to_lowercase());
                let get =
                    |id: &str, default: f64| n(&[key(id).as_str(), alias(id).as_str()], default);
                (
                    params.point(
                        &[key("Position").as_str(), alias("Position").as_str()],
                        None,
                        at,
                        size,
                        Vec2::new(fx, fy),
                    ),
                    get("Depth", 0.1),
                    get("Radius", radius),
                    get("Strength", 5.0),
                )
            })
            .collect();
    let rotation_speed = n(&["physics/rotationSpeed", "rotationSpeed"], 0.2);
    let tumble = params.choice(&["physics/tumbleAxis", "tumbleAxis"], None, 0);
    let randomness = n(&["physics/randomness", "randomness"], 0.1);
    let drag = n(&["physics/viscosity", "viscosity"], 0.1).max(0.0) * 5.0;
    let mass_variance = n(&["physics/massVariance", "massVariance"], 30.0) / 100.0;
    let gravity = n(&["physics/gravity", "gravity"], 3.0);
    let gravity_direction =
        n(&["physics/gravityDirection", "gravityDirection"], 180.0).to_radians();
    let inclination = n(&["physics/gravityInclination", "gravityInclination"], 0.0).to_radians();
    let tint = params.color(&["textures/color", "color"], None, at, Color4::WHITE);
    let opacity = n(&["textures/opacity", "opacity"], 1.0).clamp(0.0, 1.0);
    let front = params.choice(&["textures/frontMode", "frontMode"], None, 1);
    let unit = lw * 0.1;
    let g3 = [
        gravity_direction.sin() * inclination.cos() * gravity * unit,
        -gravity_direction.cos() * inclination.cos() * gravity * unit,
        inclination.sin() * gravity * unit,
    ];
    let color = if front == 1 {
        [1.0; 3]
    } else {
        [tint.r, tint.g, tint.b]
    };
    let colored = color != [1.0; 3];
    let pixels = Pixels::of(textures, &space)?;
    let camera = Camera::of(&space);
    let duration = (layer.end_time - layer.start_time).max(0.0) / 1000.0;
    let ms = |t: f64| layer.start_time + t * 1000.0;
    let mut sprites = Vec::with_capacity(polys.len());
    for (index, poly) in polys.iter().enumerate() {
        let i = index as u32;
        let centre = poly.iter().fold(Vec2::ZERO, |a, p| a + *p) * (1.0 / poly.len() as f64);
        let mut v = [0.0f64; 3];
        let mut broken = false;
        for &(position, depth, radius, strength) in &forces {
            let reach = radius * lw;
            if reach <= 0.0 {
                continue;
            }
            let dv = [centre.x - position.x, centre.y - position.y, depth * lw];
            let distance = (dv[0] * dv[0] + dv[1] * dv[1] + dv[2] * dv[2]).sqrt();
            if distance < reach {
                broken = true;
                let f = strength * (1.0 - distance / reach) * unit / distance.max(1e-6);
                for q in 0..3 {
                    v[q] += dv[q] * f;
                }
            }
        }
        if (broken && render == 1) || (!broken && render == 2) {
            continue;
        }
        let Some((image, middle)) = pixels.cut(poly, front == 0) else {
            continue;
        };
        let mass = 1.0 + mass_variance * f64::from(signed_hash(i, 1, seed));
        for (q, component) in v.iter_mut().enumerate() {
            *component = *component / mass
                + randomness * unit * f64::from(signed_hash(i, 2 + q as u32, seed)) * 2.0;
        }
        let hs = |k| f64::from(signed_hash(i, k, seed));
        let axis = match tumble {
            1 => [0.0, 0.0, 0.0],
            2 => [1.0, 0.0, 0.0],
            3 => [0.0, 1.0, 0.0],
            4 => [0.0, 0.0, 1.0],
            5 => [hs(6), hs(7), 0.0],
            6 => [hs(6), 0.0, hs(8)],
            7 => [0.0, hs(7), hs(8)],
            _ => [hs(6), hs(7), hs(8)],
        };
        let speed = (v[0] * v[0] + v[1] * v[1] + v[2] * v[2]).sqrt() / unit;
        let omega = rotation_speed
            * std::f64::consts::TAU
            * (0.5 + f64::from(hash(i, 9, seed)))
            * speed.min(10.0);
        let mut sprite = OsbSprite::new(textures.image(&image)?, OsbOrigin::Centre);
        let times = if broken {
            frames(0.0, duration, input.frame_rate)
        } else {
            vec![0.0, duration]
        };
        let samples: Vec<Sample> = times
            .into_iter()
            .map(|t| {
                let (mut pos, mut r) = ([centre.x, centre.y, 0.0], IDENTITY);
                if broken && t > 0.0 {
                    let (f1, f2) = drag_factors(drag, t);
                    for q in 0..3 {
                        pos[q] += v[q] * f1 + g3[q] * f2;
                    }
                    r = rot_axis(axis, omega * f1);
                }
                let alpha = opacity * layer_opacity(layer, ms(t));
                piece_sample(
                    &space,
                    &camera,
                    pixels.scale,
                    ms(t),
                    &r,
                    pos,
                    middle - centre,
                    color,
                    alpha,
                )
            })
            .collect();
        write_track(&mut sprite, &samples, colored, false);
        sprites.push(sprite);
    }
    let mut notes = Vec::new();
    if repetitions < requested {
        notes.push(format!(
            "generator: `{}` shatter repetitions lowered from {requested} to {repetitions:.1} (sprite cap)",
            layer.name
        ));
    }
    Ok(Generated {
        sprites,
        composite_original: false,
        notes,
    })
}
