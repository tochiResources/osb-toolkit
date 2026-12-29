//! CC Pixel Polly as one sprite per flying piece of the layer.
//!
//! Ports EffectCraft's CC Pixel Polly (`effects/src/sim2/pixels.rs`
//! `pixel_polly_plan`, MIT OR Apache-2.0; see `THIRD_PARTY_NOTICES.md`): the
//! layer is cut into a grid of Grid Spacing squares (or two triangles each
//! with the Polygon objects) that, from Start Time, fly away from the Force
//! Center (Force, Direction / Speed Randomness), fall with Gravity and tumble
//! (Spinning), seen through a camera twice the layer's larger side away. The
//! textured objects show the layer's pixels; the others are flat pieces of
//! the layer's colour at their centre. Every piece is shaded by how much it
//! faces the camera. Before Start Time the pieces rest where they were cut.
//! Past the sprite cap the grid is coarsened; Enable Depth Sort is not
//! reproduced (sprites keep the grid's order).

use crate::math::Vec2;
use crate::storyboarding::{OsbOrigin, OsbSprite};

use super::closed_form::{frames, layer_opacity};
use super::params::{LayerSpace, Params};
use super::particle_sim::hash;
use super::pieces::{piece_sample, rot_axis, Camera, Pixels};
use super::track::{write_track, Sample};
use super::{Generated, GeneratorInput, TextureSource};

/// CC Pixel Polly.
pub(super) fn pixel_polly(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let space = LayerSpace::of(input.comp, layer);
    let (lw, lh) = (space.size.x, space.size.y);
    let n = |aliases: &[&str], time: f64, default: f64| params.number(aliases, None, time, default);
    let object = params.choice(&["object"], None, 0).clamp(0, 3);
    let (triangles, textured) = (object <= 1, object % 2 == 1);
    let per = if triangles { 2 } else { 1 };
    let requested = n(&["gridSpacing"], at, 10.0).max(1.0);
    let mut grid = requested;
    let cells = |g: f64| {
        (
            (lw / g).ceil().max(1.0) as usize,
            (lh / g).ceil().max(1.0) as usize,
        )
    };
    while {
        let (nx, ny) = cells(grid);
        nx * ny * per > input.max_sprites
    } {
        grid *= 1.25;
    }
    let (nx, ny) = cells(grid);
    let pixels = Pixels::of(textures, &space)?;
    let camera = Camera::at(&space, 2.0 * lw.max(lh));
    let maxd = lw.max(lh);
    let seed = (input.seed as u32).wrapping_mul(0x632b_e5ab);
    let h = |i: usize, k: u32| f64::from(hash(i as u32, k, seed));
    let hs = |i: usize, k: u32| h(i, k) * 2.0 - 1.0;
    let duration = (layer.end_time - layer.start_time).max(0.0) / 1000.0;
    let times: Vec<f64> = frames(0.0, duration, input.frame_rate)
        .into_iter()
        .map(|t| layer.start_time + t * 1000.0)
        .collect();
    let mut sprites = Vec::new();
    for i in 0..nx * ny * per {
        let cell = i / per;
        let (x0, y0) = ((cell % nx) as f64 * grid, (cell / nx) as f64 * grid);
        let corner = |dx: f64, dy: f64| Vec2::new(x0 + dx * grid, y0 + dy * grid);
        let poly: Vec<Vec2> = if !triangles {
            vec![
                corner(0.0, 0.0),
                corner(1.0, 0.0),
                corner(1.0, 1.0),
                corner(0.0, 1.0),
            ]
        } else if i % 2 == 0 {
            vec![corner(0.0, 0.0), corner(1.0, 0.0), corner(0.0, 1.0)]
        } else {
            vec![corner(1.0, 0.0), corner(1.0, 1.0), corner(0.0, 1.0)]
        };
        let c = poly.iter().fold(Vec2::ZERO, |sum, p| sum + *p) * (1.0 / poly.len() as f64);
        let [r, g, b, a] = pixels.sample(c);
        if !textured && a <= 0.0 {
            continue;
        }
        let Some((image, middle)) = pixels.cut(&poly, !textured) else {
            continue;
        };
        if textured && image.pixels().all(|px| px.0[3] == 0) {
            continue;
        }
        let tint = if textured { [1.0; 3] } else { [r, g, b] };
        let alpha = if textured { 1.0 } else { a };
        let mut samples: Vec<Sample> = Vec::with_capacity(times.len());
        for &time in &times {
            let t =
                (time - layer.start_time) / 1000.0 - n(&["startTime", "startTimeSec"], time, 0.0);
            let (pos, rot) = if t <= 0.0 {
                ([c.x, c.y, 0.0], super::pieces::IDENTITY)
            } else {
                let force = n(&["force"], time, 100.0);
                let gravity = n(&["gravity"], time, 1.0);
                let spin = n(&["spinning"], time, 0.0).to_radians();
                let fc = params.point(
                    &["forceCenter"],
                    None,
                    time,
                    space.size,
                    Vec2::new(0.5, 0.5),
                );
                let dir_rand = n(&["directionRandomness"], time, 10.0) / 100.0;
                let spd_rand = n(&["speedRandomness"], time, 10.0) / 100.0;
                let away = c - fc;
                let dist = away.length().max(1e-6);
                let angle = away.y.atan2(away.x) + dir_rand * std::f64::consts::PI * hs(i, 1);
                let speed = force / 100.0 * 0.6 * maxd / (1.0 + dist / (0.5 * maxd))
                    * (1.0 + spd_rand * hs(i, 2));
                let vz = -speed * 0.5 * h(i, 3);
                let pos = [
                    c.x + angle.cos() * speed * t,
                    c.y + angle.sin() * speed * t + 0.25 * gravity * lh * t * t,
                    vz * t,
                ];
                let axis = [hs(i, 4), hs(i, 5), hs(i, 6)];
                let rot = rot_axis(axis, t * (std::f64::consts::PI * h(i, 7) + spin));
                (pos, rot)
            };
            let shade = 0.35 + 0.65 * rot[2][2].abs();
            samples.push(piece_sample(
                &space,
                &camera,
                pixels.scale,
                time,
                &rot,
                pos,
                middle - c,
                tint.map(|channel| channel * shade),
                alpha * layer_opacity(layer, time),
            ));
        }
        let mut sprite = OsbSprite::new(textures.image(&image)?, OsbOrigin::Centre);
        write_track(&mut sprite, &samples, true, false);
        sprites.push(sprite);
    }
    let mut notes = Vec::new();
    if grid > requested {
        notes.push(format!(
            "generator: `{}` grid spacing raised from {requested} to {grid:.1} (sprite cap)",
            layer.name
        ));
    }
    Ok(Generated {
        sprites,
        composite_original: false,
        notes,
    })
}
