//! Projective texture warping for 3D After Effects layers.

use image::{Rgba, RgbaImage};

use crate::after_effects::{AeItem, AeLayer};
use crate::math::{Vec2, Vec3, Vec4};

use super::ae_projection::{effective_mode, sample_layer};
use super::after_effects::AeStoryboardOptions;

/// Project the layer's local plane corners `[(w,h) texture pixels]` to screen
/// storyboard coordinates at `time_ms`.
pub(super) fn project_quad(
    comp: &AeItem,
    layer: &AeLayer,
    time_ms: f64,
    texture_width: u32,
    texture_height: u32,
    render_scale: f64,
    options: &AeStoryboardOptions,
) -> Option<[Vec2; 4]> {
    let mode = effective_mode(comp, layer, options)?;
    if render_scale <= 0.0 {
        return None;
    }
    let sample = sample_layer(comp, layer, time_ms, mode, options, None);
    if !sample.valid {
        return None;
    }
    let half_w = f64::from(texture_width) / (2.0 * render_scale);
    let half_h = f64::from(texture_height) / (2.0 * render_scale);
    let local = [
        Vec3::new(-half_w, -half_h, 0.0),
        Vec3::new(half_w, -half_h, 0.0),
        Vec3::new(half_w, half_h, 0.0),
        Vec3::new(-half_w, half_h, 0.0),
    ];
    let mut points = [Vec2::ZERO; 4];
    for (index, point) in local.into_iter().enumerate() {
        let world = sample
            .world
            .transform_vec4(Vec4::new(point.x, point.y, point.z, 1.0));
        let world = Vec3::new(world.x, world.y, world.z);
        let (screen, _) = sample.camera.project(world)?;
        points[index] = screen;
    }
    Some(points)
}

pub(super) fn quad_bounds(quad: &[Vec2; 4]) -> (Vec2, Vec2) {
    let mut min_x = f64::INFINITY;
    let mut min_y = f64::INFINITY;
    let mut max_x = f64::NEG_INFINITY;
    let mut max_y = f64::NEG_INFINITY;
    for point in quad {
        min_x = min_x.min(point.x);
        min_y = min_y.min(point.y);
        max_x = max_x.max(point.x);
        max_y = max_y.max(point.y);
    }
    (Vec2::new(min_x, min_y), Vec2::new(max_x, max_y))
}

fn solve_homography_square_to_quad(quad: &[Vec2; 4]) -> Option<[f64; 9]> {
    let p0 = quad[0];
    let p1 = quad[1];
    let p2 = quad[2];
    let p3 = quad[3];
    let dx1 = p1.x - p2.x;
    let dx2 = p3.x - p2.x;
    let dx3 = p0.x - p1.x + p2.x - p3.x;
    let dy1 = p1.y - p2.y;
    let dy2 = p3.y - p2.y;
    let dy3 = p0.y - p1.y + p2.y - p3.y;
    let det = dx1 * dy2 - dx2 * dy1;
    if det.abs() < 1e-9 {
        return None;
    }
    let g = (dx3 * dy2 - dx2 * dy3) / det;
    let h = (dx1 * dy3 - dx3 * dy1) / det;
    let a = p1.x - p0.x + g * p1.x;
    let b = p3.x - p0.x + h * p3.x;
    let c = p0.x;
    let d = p1.y - p0.y + g * p1.y;
    let e = p3.y - p0.y + h * p3.y;
    let f = p0.y;
    Some([a, b, c, d, e, f, g, h, 1.0])
}

fn invert_3x3(m: [f64; 9]) -> Option<[f64; 9]> {
    let a = m[0];
    let b = m[1];
    let c = m[2];
    let d = m[3];
    let e = m[4];
    let f = m[5];
    let g = m[6];
    let h = m[7];
    let i = m[8];
    let det = a * (e * i - f * h) - b * (d * i - f * g) + c * (d * h - e * g);
    if det.abs() < 1e-12 {
        return None;
    }
    let inv = 1.0 / det;
    Some([
        (e * i - f * h) * inv,
        (c * h - b * i) * inv,
        (b * f - c * e) * inv,
        (f * g - d * i) * inv,
        (a * i - c * g) * inv,
        (c * d - a * f) * inv,
        (d * h - e * g) * inv,
        (b * g - a * h) * inv,
        (a * e - b * d) * inv,
    ])
}

fn sample_bilinear(image: &RgbaImage, u: f64, v: f64) -> Rgba<u8> {
    let (w, h) = image.dimensions();
    if w == 0 || h == 0 {
        return Rgba([0, 0, 0, 0]);
    }
    if u < 0.0 || v < 0.0 || u > f64::from(w - 1) || v > f64::from(h - 1) {
        return Rgba([0, 0, 0, 0]);
    }
    let x0 = u.floor().clamp(0.0, f64::from(w - 1)) as u32;
    let y0 = v.floor().clamp(0.0, f64::from(h - 1)) as u32;
    let x1 = (x0 + 1).min(w - 1);
    let y1 = (y0 + 1).min(h - 1);
    let fx = u - f64::from(x0);
    let fy = v - f64::from(y0);
    let p00 = image.get_pixel(x0, y0);
    let p10 = image.get_pixel(x1, y0);
    let p01 = image.get_pixel(x0, y1);
    let p11 = image.get_pixel(x1, y1);
    let mut sample = [0.0; 4];
    for channel in 0..4 {
        let a = f64::from(p00[channel]) / 255.0;
        let b = f64::from(p10[channel]) / 255.0;
        let c = f64::from(p01[channel]) / 255.0;
        let d = f64::from(p11[channel]) / 255.0;
        let top = a + (b - a) * fx;
        let bottom = c + (d - c) * fx;
        sample[channel] = top + (bottom - top) * fy;
    }
    let alpha = sample[3];
    if alpha <= 1e-6 {
        return Rgba([0, 0, 0, 0]);
    }
    let premult = [sample[0] * alpha, sample[1] * alpha, sample[2] * alpha];
    Rgba([
        ((premult[0] / alpha).clamp(0.0, 1.0) * 255.0).round() as u8,
        ((premult[1] / alpha).clamp(0.0, 1.0) * 255.0).round() as u8,
        ((premult[2] / alpha).clamp(0.0, 1.0) * 255.0).round() as u8,
        (alpha.clamp(0.0, 1.0) * 255.0).round() as u8,
    ])
}

/// Warp a local texture plane into a screen-space bounding box using the
/// projective quad. Output pixels use `render_scale` pixels per storyboard unit.
pub(super) fn warp_quad_into(
    image: &RgbaImage,
    quad: &[Vec2; 4],
    bounds_min: Vec2,
    bounds_max: Vec2,
    render_scale: f64,
) -> Option<RgbaImage> {
    let width = ((bounds_max.x - bounds_min.x) * render_scale)
        .ceil()
        .max(1.0);
    let height = ((bounds_max.y - bounds_min.y) * render_scale)
        .ceil()
        .max(1.0);
    if !(width.is_finite() && height.is_finite()) {
        return None;
    }
    let width = width.min(8192.0) as u32;
    let height = height.min(8192.0) as u32;
    if u64::from(width) * u64::from(height) > 64_000_000 {
        return None;
    }
    let inverse = invert_3x3(solve_homography_square_to_quad(quad)?)?;
    let mut out = RgbaImage::from_pixel(width, height, Rgba([0, 0, 0, 0]));
    let (src_w, src_h) = image.dimensions();
    if src_w == 0 || src_h == 0 {
        return None;
    }
    for y in 0..height {
        for x in 0..width {
            let sx = bounds_min.x + (f64::from(x) + 0.5) / render_scale;
            let sy = bounds_min.y + (f64::from(y) + 0.5) / render_scale;
            let w = inverse[6] * sx + inverse[7] * sy + inverse[8];
            if w.abs() < 1e-12 {
                continue;
            }
            let u = (inverse[0] * sx + inverse[1] * sy + inverse[2]) / w;
            let v = (inverse[3] * sx + inverse[4] * sy + inverse[5]) / w;
            if !(0.0..=1.0).contains(&u) || !(0.0..=1.0).contains(&v) {
                continue;
            }
            let pixel = sample_bilinear(
                image,
                u * f64::from(src_w.saturating_sub(1)),
                v * f64::from(src_h.saturating_sub(1)),
            );
            if pixel[3] > 0 {
                out.put_pixel(x, y, pixel);
            }
        }
    }
    Some(out)
}
