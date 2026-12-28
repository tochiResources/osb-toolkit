//! Radio Waves as pooled bar sprites, one per outline edge.
//!
//! Follows EffectCraft's `radio_plan` (`effects/src/generate2.rs`, MIT OR
//! Apache-2.0; see `THIRD_PARTY_NOTICES.md`): waves are born at Frequency per
//! second at the Producer Point, grow at Expansion px/s for Lifespan seconds,
//! drift at Velocity towards Direction (bouncing off the layer edges with
//! Reflection), spin, fade in and out, and widen from Start to End Width.
//! Each edge of a wave's polygon or star outline is a bar sprite whose
//! position, length, width, rotation and opacity are sampled per frame (a
//! still wave without Reflection or Spin keeps one linear command each); a
//! circle (64 sides) is drawn as up to 48 edges. With Parameters Are Set At
//! Birth a wave keeps its birth values; Each Frame reads them as it is drawn.
//! Image Contours and Mask waves, Curve Size and Stroke Profile are not
//! reproduced: contour waves stay rasterised.

use std::f64::consts::PI;

use crate::math::{Color4, Vec2};
use crate::storyboarding::OsbOrigin;

use super::closed_form::{frames, layer_opacity};
use super::params::{LayerSpace, Params};
use super::track::{Pool, Sample};
use super::{Generated, GeneratorInput, TextureKind, TextureSource};

/// Reflects `value` into `[low, high]` (bouncing off both ends).
fn reflect(value: f64, low: f64, high: f64) -> f64 {
    let span = high - low;
    if span <= 0.0 {
        return low;
    }
    let t = (value - low).rem_euclid(2.0 * span);
    low + if t > span { 2.0 * span - t } else { t }
}

/// A wave's outline corners on the unit circle: `(angle, radius factor)`.
fn outline(sides: usize, star: Option<f64>) -> Vec<(f64, f64)> {
    match star {
        Some(depth) => (0..2 * sides)
            .map(|i| {
                let k = if i % 2 == 0 {
                    1.0
                } else {
                    (1.0 + depth).max(0.0)
                };
                (PI * i as f64 / sides as f64 - PI / 2.0, k)
            })
            .collect(),
        None => (0..sides)
            .map(|i| (2.0 * PI * i as f64 / sides as f64 - PI / 2.0, 1.0))
            .collect(),
    }
}

/// Radio Waves.
pub(super) fn radio_waves(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let start = layer.start_time;
    let space = LayerSpace::of(input.comp, layer);
    let size = space.size;
    let n = |aliases: &[&str], time: f64, default: f64| params.number(aliases, None, time, default);
    if params.choice(&["waveType"], None, 0) != 0 {
        return Err("Image Contours and Mask waves need the layer's pixels".to_string());
    }
    let at_birth = params.choice(&["parametersAreSetAt"], None, 1) == 0;
    let reflection = params.flag(&["waveMotion/reflection", "reflection"], None, false);
    let frequency = n(&["waveMotion/frequency", "frequency"], start, 1.0).max(0.01);
    let sides = n(&["polygon/sides", "sides"], start, 64.0)
        .round()
        .clamp(3.0, 64.0) as usize;
    let star = params
        .flag(&["polygon/star", "star"], None, false)
        .then(|| n(&["polygon/starDepth", "starDepth"], start, -0.3).clamp(-1.0, 1.0));
    let circle = sides >= 64 && star.is_none();
    let corners = outline(if circle { 48 } else { sides }, star);
    let edges = corners.len();
    let texture = textures.texture(TextureKind::Bar)?;
    let tex = TextureKind::Bar.size().x;
    let mut pool = Pool::new(texture, OsbOrigin::Centre, input.max_sprites);
    let duration = (layer.end_time - layer.start_time).max(0.0) / 1000.0;
    let ms = |t: f64| layer.start_time + t * 1000.0;
    // Sprites are reused across waves, so colour is written for all or none.
    let colored = [start, layer.end_time].into_iter().any(|time| {
        params.color(&["waveStroke/color", "color"], None, time, Color4::WHITE) != Color4::WHITE
    });
    let mut k = 0u32;
    loop {
        let born = f64::from(k) / frequency;
        if born >= duration {
            break;
        }
        k += 1;
        let life = n(&["waveMotion/lifespan", "lifespan"], ms(born), 2.0).max(0.01);
        let death = (born + life).min(duration);
        let slots: Vec<usize> = (0..edges).map_while(|_| pool.acquire(ms(born))).collect();
        if slots.len() < edges {
            // A wave is drawn whole or not at all.
            for slot in slots {
                pool.release(slot);
            }
            continue;
        }
        let mut tracks: Vec<Vec<Sample>> = vec![Vec::new(); edges];
        for t in frames(born, death, input.frame_rate) {
            let age = t - born;
            let when = ms(if at_birth { born } else { t });
            let v = |aliases: &[&str], default: f64| n(aliases, when, default);
            let producer = params.point(&["producerPoint"], None, when, size, Vec2::new(0.5, 0.5));
            let direction = v(&["waveMotion/direction", "direction"], 90.0).to_radians();
            let speed = v(&["waveMotion/velocity", "velocity"], 0.0);
            let mut centre = Vec2::new(
                producer.x + direction.sin() * speed * age,
                producer.y - direction.cos() * speed * age,
            );
            if reflection {
                centre = Vec2::new(
                    reflect(centre.x, 0.0, size.x),
                    reflect(centre.y, 0.0, size.y),
                );
            }
            let fade_in = v(&["waveStroke/fadeInTime", "fadeInTime"], 0.0).max(0.0);
            let fade_out = v(&["waveStroke/fadeOutTime", "fadeOutTime"], 0.0).max(0.0);
            let fade = if fade_in > 0.0 {
                (age / fade_in).min(1.0)
            } else {
                1.0
            } * if fade_out > 0.0 {
                ((life - age) / fade_out).min(1.0)
            } else {
                1.0
            };
            let (start_width, end_width) = (
                v(&["waveStroke/startWidth", "startWidth"], 5.0),
                v(&["waveStroke/endWidth", "endWidth"], 5.0),
            );
            let width = (start_width + (end_width - start_width) * age / life).max(0.5);
            let radius = v(&["waveMotion/expansion", "expansion"], 100.0) * age;
            let rotation = v(&["waveMotion/orientation", "orientation"], 0.0).to_radians()
                + v(&["waveMotion/spin", "spin"], 0.0).to_radians() * age;
            let color = params.color(&["waveStroke/color", "color"], None, when, Color4::WHITE);
            let alpha = fade.max(0.0) * v(&["waveStroke/opacity", "opacity"], 100.0) / 100.0
                * layer_opacity(layer, ms(t));
            let point = |(angle, factor): (f64, f64)| {
                centre
                    + Vec2::new((angle + rotation).cos(), (angle + rotation).sin())
                        * (radius * factor)
            };
            for (edge, track) in tracks.iter_mut().enumerate() {
                let (a, b) = (point(corners[edge]), point(corners[(edge + 1) % edges]));
                let along = b - a;
                // Mitred ends close the corners of a regular outline.
                let length = along.length() + width * (PI / edges as f64).tan();
                track.push(Sample {
                    time: ms(t),
                    position: space.point((a + b) * 0.5),
                    scale: Vec2::new(space.length(length) / tex, space.length(width) / tex),
                    rotation: along.y.atan2(along.x) + space.rotation,
                    color: [color.r, color.g, color.b],
                    alpha,
                });
            }
        }
        for (slot, samples) in slots.into_iter().zip(tracks) {
            pool.finish(slot, &samples, colored);
        }
    }
    let mut notes = Vec::new();
    if pool.dropped > 0 {
        notes.push(format!(
            "generator: `{}` dropped waves beyond the {}-sprite cap ({} edge(s) each)",
            layer.name, input.max_sprites, edges
        ));
    }
    Ok(Generated {
        sprites: pool.into_sprites(false),
        composite_original: true,
        notes,
    })
}
