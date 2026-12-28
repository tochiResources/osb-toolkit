//! Layer pieces in 3D (Card Dance; shared with Shatter) as textured sprites.
//!
//! Follows EffectCraft's piece effects (`effects/src/sim2/pieces.rs` and
//! `shatter.rs`, MIT OR Apache-2.0; see `THIRD_PARTY_NOTICES.md`). Each piece
//! is cut from the layer's own pixels into a texture of its own and drawn as a
//! sprite: its 3D rotation and position are seen through the effect camera (a
//! perspective camera as far from the layer as its larger side) and reduced to
//! what a sprite can show, a rotation and an x/y scale (a negative scale shows
//! the back); the shear of a tilted piece is dropped. Card Dance reads each
//! card's Source from the layer's own colour at its centre (Gradient Layers
//! other than the layer itself are not read). Lighting, the Back Layer and the
//! Corner Pins and comp camera systems are not reproduced.

use image::{Rgba, RgbaImage};

use crate::math::Vec2;
use crate::storyboarding::{OsbOrigin, OsbSprite};

use super::closed_form::{frames, layer_opacity};
use super::params::{LayerSpace, Params};
use super::track::{write_track, Sample};
use super::{Generated, GeneratorInput, TextureSource};

pub(super) type M3 = [[f64; 3]; 3];

pub(super) const IDENTITY: M3 = [[1.0, 0.0, 0.0], [0.0, 1.0, 0.0], [0.0, 0.0, 1.0]];

fn mat_mul(a: &M3, b: &M3) -> M3 {
    std::array::from_fn(|i| std::array::from_fn(|j| (0..3).map(|k| a[i][k] * b[k][j]).sum()))
}

/// Rotation by `x`, `y`, `z` (radians) about the axes in Rotation Order
/// `order` (0 XYZ, 1 XZY, 2 YXZ, 3 YZX, 4 ZXY, 5 ZYX; the first turns first).
fn rot_in_order(x: f64, y: f64, z: f64, order: i64) -> M3 {
    let (sx, cx) = x.sin_cos();
    let (sy, cy) = y.sin_cos();
    let (sz, cz) = z.sin_cos();
    let rx = [[1.0, 0.0, 0.0], [0.0, cx, -sx], [0.0, sx, cx]];
    let ry = [[cy, 0.0, sy], [0.0, 1.0, 0.0], [-sy, 0.0, cy]];
    let rz = [[cz, -sz, 0.0], [sz, cz, 0.0], [0.0, 0.0, 1.0]];
    let [a, b, c] = match order {
        1 => [&rx, &rz, &ry],
        2 => [&ry, &rx, &rz],
        3 => [&ry, &rz, &rx],
        4 => [&rz, &rx, &ry],
        5 => [&rz, &ry, &rx],
        _ => [&rx, &ry, &rz],
    };
    mat_mul(c, &mat_mul(b, a))
}

/// Rotation by `angle` about `axis` (Rodrigues).
pub(super) fn rot_axis(axis: [f64; 3], angle: f64) -> M3 {
    let length = (axis[0] * axis[0] + axis[1] * axis[1] + axis[2] * axis[2]).sqrt();
    if length < 1e-12 || angle == 0.0 {
        return IDENTITY;
    }
    let (x, y, z) = (axis[0] / length, axis[1] / length, axis[2] / length);
    let (s, c) = angle.sin_cos();
    let t = 1.0 - c;
    [
        [t * x * x + c, t * x * y - s * z, t * x * z + s * y],
        [t * x * y + s * z, t * y * y + c, t * y * z - s * x],
        [t * x * z - s * y, t * y * z + s * x, t * z * z + c],
    ]
}

/// The layer's pixels and how many image pixels one layer pixel spans.
pub(super) struct Pixels {
    image: RgbaImage,
    pub(super) scale: f64,
}

impl Pixels {
    pub(super) fn of(textures: &mut dyn TextureSource, space: &LayerSpace) -> Result<Self, String> {
        let image = textures
            .layer_image()
            .ok_or("the layer's pixels could not be rendered")?;
        let scale = f64::from(image.width()) / space.size.x.max(1.0);
        Ok(Pixels { image, scale })
    }

    /// Straight colour and alpha (0..1) at layer point `point`.
    pub(super) fn sample(&self, point: Vec2) -> [f64; 4] {
        let x = (point.x * self.scale)
            .floor()
            .clamp(0.0, f64::from(self.image.width() - 1));
        let y = (point.y * self.scale)
            .floor()
            .clamp(0.0, f64::from(self.image.height() - 1));
        let Rgba(px) = *self.image.get_pixel(x as u32, y as u32);
        px.map(|channel| f64::from(channel) / 255.0)
    }

    /// The convex polygon `poly` (layer pixels) cut out of the layer (or a
    /// white silhouette with `flat`), and its centre in layer pixels.
    pub(super) fn cut(&self, poly: &[Vec2], flat: bool) -> Option<(RgbaImage, Vec2)> {
        let s = self.scale;
        let (w, h) = (
            f64::from(self.image.width()),
            f64::from(self.image.height()),
        );
        let x0 = poly
            .iter()
            .map(|p| p.x * s)
            .fold(f64::INFINITY, f64::min)
            .floor()
            .max(0.0);
        let y0 = poly
            .iter()
            .map(|p| p.y * s)
            .fold(f64::INFINITY, f64::min)
            .floor()
            .max(0.0);
        let x1 = poly
            .iter()
            .map(|p| p.x * s)
            .fold(f64::NEG_INFINITY, f64::max)
            .ceil()
            .min(w);
        let y1 = poly
            .iter()
            .map(|p| p.y * s)
            .fold(f64::NEG_INFINITY, f64::max)
            .ceil()
            .min(h);
        if x1 - x0 < 1.0 || y1 - y0 < 1.0 {
            return None;
        }
        let mut points: Vec<Vec2> = poly.iter().map(|p| *p * s).collect();
        let area: f64 = (0..points.len())
            .map(|i| {
                let (a, b) = (points[i], points[(i + 1) % points.len()]);
                a.x * b.y - b.x * a.y
            })
            .sum();
        if area < 0.0 {
            points.reverse();
        }
        let image = RgbaImage::from_fn((x1 - x0) as u32, (y1 - y0) as u32, |x, y| {
            let (u, v) = (x0 + f64::from(x) + 0.5, y0 + f64::from(y) + 0.5);
            let inside = (0..points.len())
                .map(|i| {
                    let (a, b) = (points[i], points[(i + 1) % points.len()]);
                    let edge = b - a;
                    (edge.x * (v - a.y) - edge.y * (u - a.x)) / edge.length().max(1e-9)
                })
                .fold(f64::INFINITY, f64::min);
            // Coverage reaches half a pixel past the edge so pieces leave no seams.
            let cover = (inside + 1.0).clamp(0.0, 1.0);
            let Rgba(mut px) = if flat {
                Rgba([255; 4])
            } else {
                *self.image.get_pixel(x0 as u32 + x, y0 as u32 + y)
            };
            px[3] = (f64::from(px[3]) * cover).round() as u8;
            Rgba(px)
        });
        Some((image, Vec2::new((x0 + x1) / 2.0 / s, (y0 + y1) / 2.0 / s)))
    }
}

/// The effect camera: perspective towards the layer centre from as far as
/// the layer's larger side.
pub(super) struct Camera {
    centre: Vec2,
    distance: f64,
}

impl Camera {
    pub(super) fn of(space: &LayerSpace) -> Self {
        Self::at(space, space.size.x.max(space.size.y))
    }

    /// The camera `distance` layer pixels away.
    pub(super) fn at(space: &LayerSpace, distance: f64) -> Self {
        Camera {
            centre: space.size * 0.5,
            distance: distance.max(1.0),
        }
    }
}

/// One drawn state of a piece: its texture centre `offset` (layer pixels,
/// from the rotation centre) after rotation `r` about `pos` (layer pixels, z
/// away from the camera), as a sprite sample.
#[allow(clippy::too_many_arguments)]
pub(super) fn piece_sample(
    space: &LayerSpace,
    camera: &Camera,
    texel: f64,
    time: f64,
    r: &M3,
    pos: [f64; 3],
    offset: Vec2,
    color: [f64; 3],
    alpha: f64,
) -> Sample {
    let world: [f64; 3] = std::array::from_fn(|q| pos[q] + r[q][0] * offset.x + r[q][1] * offset.y);
    let depth = camera.distance + world[2];
    let (k, visible) = if depth > camera.distance * 0.05 {
        (camera.distance / depth, true)
    } else {
        (0.0, false)
    };
    let at = camera.centre + (Vec2::new(world[0], world[1]) - camera.centre) * k;
    let (a, b, c, d) = (r[0][0] * k, r[0][1] * k, r[1][0] * k, r[1][1] * k);
    let sx = a.hypot(c);
    let sy = if sx > 1e-9 { (a * d - b * c) / sx } else { 0.0 };
    Sample {
        time,
        position: space.point(at),
        scale: Vec2::new(space.length(sx / texel), space.length(sy / texel)),
        rotation: c.atan2(a) + space.rotation,
        color,
        alpha: if visible && sx > 1e-9 { alpha } else { 0.0 },
    }
}

/// Card Dance's transformed properties: (id prefix, group id, is a scale).
const PROPERTIES: [(&str, &str, bool); 8] = [
    ("xPos", "xPosition", false),
    ("yPos", "yPosition", false),
    ("zPos", "zPosition", false),
    ("xRot", "xRotation", false),
    ("yRot", "yRotation", false),
    ("zRot", "zRotation", false),
    ("xScale", "xScale", true),
    ("yScale", "yScale", true),
];

/// The steps of each Transformation Order (0 scale, 1 rotate, 2 position).
const STEPS: [[u8; 3]; 6] = [
    [0, 1, 2],
    [0, 2, 1],
    [1, 2, 0],
    [1, 0, 2],
    [2, 0, 1],
    [2, 1, 0],
];

/// A card's Source value from the colour at its centre (both gradients are
/// the layer itself).
fn card_source(source: i64, [r, g, b, a]: [f64; 4]) -> f64 {
    match source {
        1 | 6 => 0.2126 * r + 0.7152 * g + 0.0722 * b,
        2 | 7 => r,
        3 | 8 => g,
        4 | 9 => b,
        5 | 10 => a,
        _ => 0.0,
    }
}

/// Card Dance.
pub(super) fn card_dance(
    input: &GeneratorInput<'_>,
    textures: &mut dyn TextureSource,
) -> Result<Generated, String> {
    let params = Params::new(input.effect);
    let layer = input.layer;
    let at = layer.start_time;
    let space = LayerSpace::of(input.comp, layer);
    let (lw, lh) = (space.size.x, space.size.y);
    let rows = params.number(&["rows"], None, at, 10.0).clamp(1.0, 1000.0) as u32;
    let columns = if params.choice(&["rowsColumns", "rowsAndColumns"], None, 0) == 1 {
        rows
    } else {
        params
            .number(&["columns"], None, at, 10.0)
            .clamp(1.0, 1000.0) as u32
    };
    let cards = (rows * columns) as usize;
    if cards > input.max_sprites {
        return Err(format!(
            "{cards} cards exceed the {}-sprite cap",
            input.max_sprites
        ));
    }
    let pixels = Pixels::of(textures, &space)?;
    let camera = Camera::of(&space);
    let (cw, ch) = (lw / f64::from(columns), lh / f64::from(rows));
    let order = params.choice(&["rotationOrder"], None, 0).clamp(0, 5);
    let steps = STEPS[params.choice(&["transformationOrder"], None, 0).clamp(0, 5) as usize];
    let aliases: Vec<[[String; 2]; 3]> = PROPERTIES
        .iter()
        .map(|(id, group, _)| {
            ["Source", "Multiplier", "Offset"].map(|part| {
                [
                    format!("{group}/{id}{part}"),
                    format!("{group}/{}", part.to_lowercase()),
                ]
            })
        })
        .collect();
    let keys = |k: usize, part: usize| -> [&str; 2] {
        [aliases[k][part][0].as_str(), aliases[k][part][1].as_str()]
    };
    let sources: Vec<i64> = (0..8)
        .map(|k| params.choice(&keys(k, 0), None, 0))
        .collect();
    let duration = (layer.end_time - layer.start_time).max(0.0) / 1000.0;
    let ms = |t: f64| layer.start_time + t * 1000.0;
    let mut sprites = Vec::with_capacity(cards);
    for i in 0..rows * columns {
        let (x0, y0) = (f64::from(i % columns) * cw, f64::from(i / columns) * ch);
        let centre = Vec2::new(x0 + cw * 0.5, y0 + ch * 0.5);
        let poly = [
            Vec2::new(x0, y0),
            Vec2::new(x0 + cw, y0),
            Vec2::new(x0 + cw, y0 + ch),
            Vec2::new(x0, y0 + ch),
        ];
        let Some((image, middle)) = pixels.cut(&poly, false) else {
            continue;
        };
        let mut sprite = OsbSprite::new(textures.image(&image)?, OsbOrigin::Centre);
        let colour = pixels.sample(centre);
        let samples: Vec<Sample> = frames(0.0, duration, input.frame_rate)
            .into_iter()
            .map(|t| {
                let time = ms(t);
                let value = |k: usize| {
                    let scale = PROPERTIES[k].2;
                    params.number(&keys(k, 2), None, time, if scale { 1.0 } else { 0.0 })
                        + params.number(&keys(k, 1), None, time, 0.0)
                            * card_source(sources[k], colour)
                };
                let (sx, sy) = (value(6), value(7));
                let r = rot_in_order(
                    value(3).to_radians(),
                    value(4).to_radians(),
                    value(5).to_radians(),
                    order,
                );
                let moved = [value(0) * cw, value(1) * ch, value(2) * cw.max(ch)];
                let mut m = IDENTITY;
                let mut shift = [0.0f64; 3];
                for step in steps {
                    match step {
                        0 => {
                            let scale = [sx, sy, 1.0];
                            m = std::array::from_fn(|k| m[k].map(|v| v * scale[k]));
                            shift = std::array::from_fn(|k| shift[k] * scale[k]);
                        }
                        1 => {
                            m = mat_mul(&r, &m);
                            shift =
                                std::array::from_fn(|k| (0..3).map(|q| r[k][q] * shift[q]).sum());
                        }
                        _ => shift = std::array::from_fn(|k| shift[k] + moved[k]),
                    }
                }
                let pos = [centre.x + shift[0], centre.y + shift[1], shift[2]];
                piece_sample(
                    &space,
                    &camera,
                    pixels.scale,
                    time,
                    &m,
                    pos,
                    middle - centre,
                    [1.0; 3],
                    layer_opacity(layer, time),
                )
            })
            .collect();
        write_track(&mut sprite, &samples, false, false);
        sprites.push(sprite);
    }
    Ok(Generated {
        sprites,
        composite_original: false,
        notes: Vec::new(),
    })
}
