//! EffectCraft's stroke font (`effects/src/textfx.rs`, MIT OR Apache-2.0; see
//! `THIRD_PARTY_NOTICES.md`) as glyph textures and text layout, for Numbers
//! and Timecode.

use image::{Rgba, RgbaImage};

use crate::math::Vec2;

/// Glyph strokes on a grid x ∈ [0, 4], y ∈ [0, 6] (y down, baseline at 6):
/// polylines separated by `;`, points by spaces. A single point is a dot.
fn glyph_src(c: char) -> &'static str {
    match c.to_ascii_uppercase() {
        '0' => "1,0 3,0 4,1 4,5 3,6 1,6 0,5 0,1 1,0; 3.6,0.6 0.4,5.4",
        '1' => "1,1 2,0 2,6; 1,6 3,6",
        '2' => "0,1 1,0 3,0 4,1 4,2 0,6 4,6",
        '3' => "0,0 4,0 2,2.5 3,2.5 4,3.5 4,5 3,6 1,6 0,5",
        '4' => "3,6 3,0 0,4 4,4",
        '5' => "4,0 0,0 0,2.5 3,2.5 4,3.5 4,5 3,6 0,6",
        '6' => "3.5,0 1,0 0,1 0,5 1,6 3,6 4,5 4,3.5 3,2.5 0,2.5",
        '7' => "0,0 4,0 1.5,6",
        '8' => "1,0 3,0 4,1 4,2 3,3 1,3 0,2 0,1 1,0; 1,3 0,4 0,5 1,6 3,6 4,5 4,4 3,3",
        '9' => "4,3.5 1,3.5 0,2.5 0,1 1,0 3,0 4,1 4,5 3,6 0.5,6",
        'A' => "0,6 2,0 4,6; 0.7,4 3.3,4",
        'B' => "0,0 0,6 3,6 4,5 4,4 3,3 0,3; 0,0 3,0 4,1 4,2 3,3",
        'C' => "4,1 3,0 1,0 0,1 0,5 1,6 3,6 4,5",
        'D' => "0,0 0,6 2.5,6 4,4.5 4,1.5 2.5,0 0,0",
        'E' => "4,0 0,0 0,6 4,6; 0,3 3,3",
        'F' => "4,0 0,0 0,6; 0,3 3,3",
        'G' => "4,1 3,0 1,0 0,1 0,5 1,6 3,6 4,5 4,3.5 2.5,3.5",
        'H' => "0,0 0,6; 4,0 4,6; 0,3 4,3",
        'I' => "1,0 3,0; 2,0 2,6; 1,6 3,6",
        'J' => "4,0 4,5 3,6 1,6 0,5",
        'K' => "0,0 0,6; 4,0 0,4; 1.3,3 4,6",
        'L' => "0,0 0,6 4,6",
        'M' => "0,6 0,0 2,3 4,0 4,6",
        'N' => "0,6 0,0 4,6 4,0",
        'O' => "1,0 3,0 4,1 4,5 3,6 1,6 0,5 0,1 1,0",
        'P' => "0,6 0,0 3,0 4,1 4,2 3,3 0,3",
        'Q' => "1,0 3,0 4,1 4,5 3,6 1,6 0,5 0,1 1,0; 2.5,4.5 4,6.3",
        'R' => "0,6 0,0 3,0 4,1 4,2 3,3 0,3; 2,3 4,6",
        'S' => "4,1 3,0 1,0 0,1 0,2 1,3 3,3 4,4 4,5 3,6 1,6 0,5",
        'T' => "0,0 4,0; 2,0 2,6",
        'U' => "0,0 0,5 1,6 3,6 4,5 4,0",
        'V' => "0,0 2,6 4,0",
        'W' => "0,0 1,6 2,2 3,6 4,0",
        'X' => "0,0 4,6; 4,0 0,6",
        'Y' => "0,0 2,3 4,0; 2,3 2,6",
        'Z' => "0,0 4,0 0,6 4,6",
        ':' => "2,2; 2,5",
        ';' => "2,2; 2,5 1.5,6.8",
        '.' => "2,6",
        ',' => "2,5.6 1.5,6.8",
        '-' => "1,3.5 3,3.5",
        '+' => "0.5,3.5 3.5,3.5; 2,2 2,5",
        '/' => "4,0 0,6",
        _ => "",
    }
}

fn strokes(c: char) -> Vec<Vec<[f64; 2]>> {
    glyph_src(c)
        .split(';')
        .map(|stroke| {
            stroke
                .split_whitespace()
                .filter_map(|point| {
                    let (x, y) = point.split_once(',')?;
                    Some([x.parse().ok()?, y.parse().ok()?])
                })
                .collect::<Vec<[f64; 2]>>()
        })
        .filter(|stroke| !stroke.is_empty())
        .collect()
}

/// Advance width in grid units (ink plus 1.6 units of side bearing).
fn advance(c: char, proportional: bool) -> f64 {
    if c == ' ' {
        return 3.0;
    }
    if !proportional {
        return 5.6;
    }
    let (lo, hi) = strokes(c)
        .iter()
        .flatten()
        .fold((f64::INFINITY, f64::NEG_INFINITY), |(lo, hi), q| {
            (lo.min(q[0]), hi.max(q[0]))
        });
    if lo > hi {
        3.0
    } else {
        hi - lo + 1.6
    }
}

/// The left ink edge of a glyph (proportional glyphs start at their ink).
fn ink_left(c: char, proportional: bool) -> f64 {
    if !proportional {
        return 0.8;
    }
    strokes(c)
        .iter()
        .flatten()
        .map(|q| q[0])
        .fold(f64::INFINITY, f64::min)
        .min(4.0)
        - 0.8
}

/// The grid unit in pixels for a font size (cap height about 0.7 em).
pub(super) fn unit(size: f64) -> f64 {
    size * 0.7 / 6.0
}

/// Texture pixels per grid unit.
const TEXEL: f64 = 8.0;
/// The glyph texture spans grid x ∈ [-1, 5] and y ∈ [-1, 7.5].
const BOX: [f64; 4] = [-1.0, -1.0, 5.0, 7.5];

/// Where a glyph's texture centre sits from its pen position, in grid units.
fn texture_centre() -> Vec2 {
    Vec2::new((BOX[0] + BOX[2]) / 2.0, (BOX[1] + BOX[3]) / 2.0)
}

/// Layer pixels per texture pixel at font size `size`.
pub(super) fn texture_scale(size: f64) -> f64 {
    unit(size) / TEXEL
}

/// A laid-out character: the glyph and the layer position of its texture centre.
pub(super) struct Placed {
    pub(super) glyph: char,
    pub(super) centre: Vec2,
}

/// Lays `text` out centred on `position` (layer pixels), its cap height
/// centred vertically there.
pub(super) fn layout(
    text: &str,
    position: Vec2,
    size: f64,
    tracking: f64,
    proportional: bool,
) -> Vec<Placed> {
    let u = unit(size);
    let count = text.chars().count();
    let width = text
        .chars()
        .map(|c| advance(c, proportional) * u)
        .sum::<f64>()
        + tracking * (count.max(1) as f64 - 1.0)
        - 1.6 * u;
    let baseline = position.y + u * 3.0;
    let mut x = position.x - width * 0.5;
    let mut out = Vec::with_capacity(count);
    for c in text.chars() {
        let left = ink_left(c, proportional);
        let centre = texture_centre();
        out.push(Placed {
            glyph: c,
            centre: Vec2::new(
                x + (centre.x - left - 0.8) * u,
                baseline + (centre.y - 6.0) * u,
            ),
        });
        x += advance(c, proportional) * u + tracking;
    }
    out
}

/// The text's width and cap height in pixels (for Timecode's box).
pub(super) fn extent(text: &str, size: f64) -> Vec2 {
    let u = unit(size);
    let count = text.chars().count();
    Vec2::new(count as f64 * 5.6 * u - 1.6 * u, size)
}

/// A white glyph texture (strokes as round-capped lines as thick as
/// EffectCraft's weight at text sizes).
pub(super) fn glyph_image(c: char) -> RgbaImage {
    let width = ((BOX[2] - BOX[0]) * TEXEL) as u32;
    let height = ((BOX[3] - BOX[1]) * TEXEL) as u32;
    // weight / unit = 0.045 / (0.7 / 6) grid units.
    let radius = 0.045 / (0.7 / 6.0) * TEXEL;
    let segments: Vec<(Vec2, Vec2)> = strokes(c)
        .iter()
        .flat_map(|stroke| {
            let point = |q: &[f64; 2]| Vec2::new((q[0] - BOX[0]) * TEXEL, (q[1] - BOX[1]) * TEXEL);
            let points: Vec<Vec2> = stroke.iter().map(point).collect();
            if points.len() == 1 {
                vec![(points[0], points[0])]
            } else {
                points.windows(2).map(|pair| (pair[0], pair[1])).collect()
            }
        })
        .collect();
    RgbaImage::from_fn(width, height, |x, y| {
        let p = Vec2::new(f64::from(x) + 0.5, f64::from(y) + 0.5);
        let distance = segments
            .iter()
            .map(|&(a, b)| {
                let ab = b - a;
                let t = if ab.length() > 1e-9 {
                    ((p - a).dot(ab) / ab.dot(ab)).clamp(0.0, 1.0)
                } else {
                    0.0
                };
                (p - (a + ab * t)).length()
            })
            .fold(f64::INFINITY, f64::min);
        let alpha = (radius - distance + 0.5).clamp(0.0, 1.0);
        Rgba([255, 255, 255, (alpha * 255.0).round() as u8])
    })
}

/// Whether the font draws `c` (spaces draw nothing).
pub(super) fn drawable(c: char) -> bool {
    !glyph_src(c).is_empty()
}
