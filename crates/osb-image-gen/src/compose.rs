//! Deterministic layer compositing: blend modes, masks, mattes and SDF-based
//! layer-style approximations (drop shadow, stroke, glows, bevel, overlays).
//!
//! All functions work on straight-alpha RGBA8 images and use pure CPU
//! arithmetic so results are stable across threads and platforms.

use image::{Rgba, RgbaImage};
use osb_api::{RgbaColor, Vector2};

/// How a source layer blends over a destination pixel.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum BlendMode {
    #[default]
    Normal,
    Add,
    Multiply,
    Screen,
    Overlay,
    Darken,
    Lighten,
    Difference,
    Exclusion,
    SoftLight,
    HardLight,
    ColorDodge,
    ColorBurn,
}

#[cfg(test)]
fn to_rgba(color: RgbaColor) -> Rgba<u8> {
    Rgba([color.r, color.g, color.b, color.a])
}

fn from_f64(values: [f64; 4]) -> Rgba<u8> {
    let byte = |value: f64| (value.clamp(0.0, 1.0) * 255.0).round() as u8;
    Rgba([
        byte(values[0]),
        byte(values[1]),
        byte(values[2]),
        byte(values[3]),
    ])
}

fn channels(pixel: Rgba<u8>) -> [f64; 4] {
    let channel = |value: u8| f64::from(value) / 255.0;
    [
        channel(pixel[0]),
        channel(pixel[1]),
        channel(pixel[2]),
        channel(pixel[3]),
    ]
}

fn blend_channel(mode: BlendMode, backdrop: f64, source: f64) -> f64 {
    let clamp = |value: f64| value.clamp(0.0, 1.0);
    match mode {
        BlendMode::Normal => source,
        BlendMode::Add => clamp(backdrop + source),
        BlendMode::Multiply => backdrop * source,
        BlendMode::Screen => backdrop + source - backdrop * source,
        BlendMode::Overlay => {
            if backdrop <= 0.5 {
                2.0 * backdrop * source
            } else {
                1.0 - 2.0 * (1.0 - backdrop) * (1.0 - source)
            }
        }
        BlendMode::Darken => backdrop.min(source),
        BlendMode::Lighten => backdrop.max(source),
        BlendMode::Difference => (backdrop - source).abs(),
        BlendMode::Exclusion => backdrop + source - 2.0 * backdrop * source,
        BlendMode::SoftLight => {
            if source <= 0.5 {
                backdrop - (1.0 - 2.0 * source) * backdrop * (1.0 - backdrop)
            } else {
                let d = if backdrop <= 0.25 {
                    ((16.0 * backdrop - 12.0) * backdrop + 4.0) * backdrop
                } else {
                    backdrop.sqrt()
                };
                backdrop + (2.0 * source - 1.0) * (d - backdrop)
            }
        }
        BlendMode::HardLight => {
            if source <= 0.5 {
                2.0 * backdrop * source
            } else {
                1.0 - 2.0 * (1.0 - backdrop) * (1.0 - source)
            }
        }
        BlendMode::ColorDodge => {
            if source >= 1.0 {
                1.0
            } else {
                clamp(backdrop / (1.0 - source))
            }
        }
        BlendMode::ColorBurn => {
            if source <= 0.0 {
                0.0
            } else {
                clamp(1.0 - (1.0 - backdrop) / source)
            }
        }
    }
}

/// Composite one pixel with straight-alpha source-over semantics.
pub fn blend_pixel(
    backdrop: [f64; 4],
    source: [f64; 4],
    mode: BlendMode,
    opacity: f64,
) -> [f64; 4] {
    let alpha = (source[3] * opacity.clamp(0.0, 1.0)).clamp(0.0, 1.0);
    if alpha <= 0.0 {
        return backdrop;
    }
    let below = backdrop[3];
    let out_alpha = alpha + below * (1.0 - alpha);
    if out_alpha <= 0.0 {
        return [0.0; 4];
    }
    let mut out = [0.0; 4];
    for channel in 0..3 {
        let blended = blend_channel(mode, backdrop[channel], source[channel]);
        // Blend only where the backdrop exists; transparent areas show source.
        let mixed = if below > 0.0 {
            (1.0 - below) * source[channel] + below * blended
        } else {
            source[channel]
        };
        out[channel] = (mixed * alpha + backdrop[channel] * below * (1.0 - alpha)) / out_alpha;
    }
    out[3] = out_alpha;
    out
}

/// Composite `source` over `backdrop` at the same pixel grid.
pub fn composite(backdrop: &mut RgbaImage, source: &RgbaImage, mode: BlendMode, opacity: f64) {
    let width = backdrop.width().min(source.width());
    let height = backdrop.height().min(source.height());
    for y in 0..height {
        for x in 0..width {
            let below = channels(*backdrop.get_pixel(x, y));
            let above = channels(*source.get_pixel(x, y));
            let blended = blend_pixel(below, above, mode, opacity);
            backdrop.put_pixel(x, y, from_f64(blended));
        }
    }
}

/// A layer mask applied to an image.
#[derive(Debug, Clone, PartialEq)]
pub struct MaskOptions {
    pub feather: f64,
    pub expansion: f64,
    pub inverted: bool,
    pub opacity: f64,
}

impl Default for MaskOptions {
    fn default() -> Self {
        MaskOptions {
            feather: 0.0,
            expansion: 0.0,
            inverted: false,
            opacity: 1.0,
        }
    }
}

fn alpha_map(image: &RgbaImage) -> Vec<f32> {
    image
        .pixels()
        .map(|pixel| f32::from(pixel[3]) / 255.0)
        .collect()
}

fn box_blur(alpha: &mut [f32], width: usize, height: usize, radius: usize) {
    if radius == 0 || width == 0 || height == 0 {
        return;
    }
    let mut temp = vec![0.0f32; alpha.len()];
    for y in 0..height {
        for x in 0..width {
            let start = x.saturating_sub(radius);
            let end = (x + radius + 1).min(width);
            let sum: f32 = (start..end).map(|sx| alpha[y * width + sx]).sum();
            temp[y * width + x] = sum / (end - start).max(1) as f32;
        }
    }
    for y in 0..height {
        for x in 0..width {
            let start = y.saturating_sub(radius);
            let end = (y + radius + 1).min(height);
            let sum: f32 = (start..end).map(|sy| temp[sy * width + x]).sum();
            alpha[y * width + x] = sum / (end - start).max(1) as f32;
        }
    }
}

fn expand_alpha(alpha: &mut [f32], width: usize, height: usize, expansion: f64) {
    let radius = expansion.abs().round() as usize;
    if radius == 0 || width == 0 || height == 0 {
        return;
    }
    let maximize = expansion > 0.0;
    let source = alpha.to_vec();
    for y in 0..height {
        for x in 0..width {
            let mut best = source[y * width + x];
            let y0 = y.saturating_sub(radius);
            let y1 = (y + radius + 1).min(height);
            let x0 = x.saturating_sub(radius);
            let x1 = (x + radius + 1).min(width);
            for sy in y0..y1 {
                for sx in x0..x1 {
                    let value = source[sy * width + sx];
                    best = if maximize {
                        best.max(value)
                    } else {
                        best.min(value)
                    };
                }
            }
            alpha[y * width + x] = best;
        }
    }
}

/// Apply a mask image's alpha to `image`, with feather, expansion, inversion
/// and opacity controls.
pub fn apply_mask(image: &mut RgbaImage, mask: &RgbaImage, options: &MaskOptions) {
    let width = image.width().min(mask.width());
    let height = image.height().min(mask.height());
    let mut alpha = alpha_map(mask);
    expand_alpha(
        &mut alpha,
        mask.width() as usize,
        mask.height() as usize,
        options.expansion,
    );
    if options.feather > 0.0 {
        box_blur(
            &mut alpha,
            mask.width() as usize,
            mask.height() as usize,
            options.feather.round().max(1.0) as usize,
        );
    }
    for y in 0..height {
        for x in 0..width {
            let index = y as usize * mask.width() as usize + x as usize;
            let mut coverage = alpha[index].clamp(0.0, 1.0);
            if options.inverted {
                coverage = 1.0 - coverage;
            }
            coverage *= options.opacity.clamp(0.0, 1.0) as f32;
            let pixel = image.get_pixel_mut(x, y);
            pixel[3] = (f32::from(pixel[3]) * coverage).round().clamp(0.0, 255.0) as u8;
        }
    }
}

/// Apply a track matte (alpha or luma, optionally inverted).
pub fn apply_track_matte(image: &mut RgbaImage, matte: &RgbaImage, inverted: bool, luma: bool) {
    let width = image.width().min(matte.width());
    let height = image.height().min(matte.height());
    for y in 0..height {
        for x in 0..width {
            let pixel = matte.get_pixel(x, y);
            let mut coverage = if luma {
                (0.2126 * f64::from(pixel[0])
                    + 0.7152 * f64::from(pixel[1])
                    + 0.0722 * f64::from(pixel[2]))
                    / 255.0
                    * (f64::from(pixel[3]) / 255.0)
            } else {
                f64::from(pixel[3]) / 255.0
            }
            .clamp(0.0, 1.0);
            if inverted {
                coverage = 1.0 - coverage;
            }
            let target = image.get_pixel_mut(x, y);
            target[3] = (f64::from(target[3]) * coverage).round().clamp(0.0, 255.0) as u8;
        }
    }
}

/// Signed distance field in pixels: positive inside the opaque region,
/// negative outside, zero on the boundary (chamfer approximation).
pub fn signed_distance(alpha: &[f32], width: usize, height: usize) -> Vec<f32> {
    let size = width * height;
    if size == 0 || alpha.len() < size {
        return vec![0.0; size];
    }
    let inside = |index: usize| alpha[index] >= 0.5;
    let mut distance = vec![f32::MAX; size];
    for y in 0..height {
        for x in 0..width {
            let index = y * width + x;
            let here = inside(index);
            let neighbor = |nx: usize, ny: usize| inside(ny * width + nx) != here;
            let mut boundary = false;
            if x > 0 && neighbor(x - 1, y) {
                boundary = true;
            }
            if x + 1 < width && neighbor(x + 1, y) {
                boundary = true;
            }
            if y > 0 && neighbor(x, y - 1) {
                boundary = true;
            }
            if y + 1 < height && neighbor(x, y + 1) {
                boundary = true;
            }
            if x == 0 || y == 0 || x + 1 == width || y + 1 == height {
                boundary =
                    boundary || (here && (x == 0 || y == 0 || x + 1 == width || y + 1 == height));
            }
            if boundary {
                distance[index] = 0.0;
            }
        }
    }
    let forward = |distance: &mut [f32]| {
        for y in 0..height {
            for x in 0..width {
                let index = y * width + x;
                let mut best = distance[index];
                if x > 0 {
                    best = best.min(distance[index - 1] + 1.0);
                }
                if y > 0 {
                    best = best.min(distance[index - width] + 1.0);
                }
                if x > 0 && y > 0 {
                    best = best.min(distance[index - width - 1] + std::f32::consts::SQRT_2);
                }
                if x + 1 < width && y > 0 {
                    best = best.min(distance[index - width + 1] + std::f32::consts::SQRT_2);
                }
                distance[index] = best;
            }
        }
    };
    forward(&mut distance);
    for y in (0..height).rev() {
        for x in (0..width).rev() {
            let index = y * width + x;
            let mut best = distance[index];
            if x + 1 < width {
                best = best.min(distance[index + 1] + 1.0);
            }
            if y + 1 < height {
                best = best.min(distance[index + width] + 1.0);
            }
            if x + 1 < width && y + 1 < height {
                best = best.min(distance[index + width + 1] + std::f32::consts::SQRT_2);
            }
            if x > 0 && y + 1 < height {
                best = best.min(distance[index + width - 1] + std::f32::consts::SQRT_2);
            }
            distance[index] = best;
        }
    }
    for y in 0..height {
        for x in 0..width {
            let index = y * width + x;
            if distance[index] >= f32::MAX / 2.0 {
                distance[index] = (width.max(height) as f32) + 1.0;
            }
            if !inside(index) {
                distance[index] = -distance[index].max(0.001);
            }
        }
    }
    distance
}

/// Soft drop shadow behind an image.
#[derive(Debug, Clone, PartialEq)]
pub struct DropShadow {
    pub color: RgbaColor,
    pub offset: Vector2,
    pub blur: f64,
    pub spread: f64,
    pub opacity: f64,
}

pub fn apply_drop_shadow(image: &RgbaImage, shadow: &DropShadow) -> RgbaImage {
    let (width, height) = (image.width(), image.height());
    let alpha = alpha_map(image);
    let sdf = signed_distance(&alpha, width as usize, height as usize);
    let mut shadow_alpha = vec![0.0f32; alpha.len()];
    let dx = shadow.offset.x.round() as i32;
    let dy = shadow.offset.y.round() as i32;
    for y in 0..height as usize {
        for x in 0..width as usize {
            let index = y * width as usize + x;
            let sx = x as i32 - dx;
            let sy = y as i32 - dy;
            if sx >= 0 && sy >= 0 && (sx as u32) < width && (sy as u32) < height {
                let source_index = sy as usize * width as usize + sx as usize;
                shadow_alpha[index] = if sdf[source_index] >= -(shadow.spread as f32) {
                    alpha[source_index]
                } else {
                    0.0
                };
            }
        }
    }
    if shadow.blur > 0.0 {
        box_blur(
            &mut shadow_alpha,
            width as usize,
            height as usize,
            shadow.blur.round().max(1.0) as usize,
        );
    }
    let mut output = RgbaImage::from_pixel(width, height, Rgba([0, 0, 0, 0]));
    let shadow_color = [
        f64::from(shadow.color.r) / 255.0,
        f64::from(shadow.color.g) / 255.0,
        f64::from(shadow.color.b) / 255.0,
        f64::from(shadow.color.a) / 255.0,
    ];
    for y in 0..height {
        for x in 0..width {
            let index = y as usize * width as usize + x as usize;
            let cover = f64::from(shadow_alpha[index]) * shadow.opacity.clamp(0.0, 1.0);
            let backdrop = blend_pixel([0.0; 4], shadow_color, BlendMode::Normal, cover);
            let source = channels(*image.get_pixel(x, y));
            output.put_pixel(
                x,
                y,
                from_f64(blend_pixel(backdrop, source, BlendMode::Normal, 1.0)),
            );
        }
    }
    output
}

/// A glow style (outer or inner).
#[derive(Debug, Clone, PartialEq)]
pub struct GlowStyle {
    pub color: RgbaColor,
    pub radius: f64,
    pub opacity: f64,
    pub inner: bool,
}

pub fn apply_glow(image: &RgbaImage, glow: &GlowStyle) -> RgbaImage {
    let (width, height) = (image.width(), image.height());
    let alpha = alpha_map(image);
    let sdf = signed_distance(&alpha, width as usize, height as usize);
    let mut output = image.clone();
    let color = [
        f64::from(glow.color.r) / 255.0,
        f64::from(glow.color.g) / 255.0,
        f64::from(glow.color.b) / 255.0,
        f64::from(glow.color.a) / 255.0,
    ];
    let radius = glow.radius.max(0.5);
    for y in 0..height as usize {
        for x in 0..width as usize {
            let index = y * width as usize + x;
            let d = f64::from(sdf[index]);
            let cover = if glow.inner {
                if d >= 0.0 {
                    (-d / radius).exp() * f64::from(alpha[index]) * glow.opacity.clamp(0.0, 1.0)
                } else {
                    0.0
                }
            } else if d <= 0.0 {
                (-(-d) / radius).exp() * glow.opacity.clamp(0.0, 1.0)
            } else {
                0.0
            };
            if cover > 1e-5 {
                let below = channels(*output.get_pixel(x as u32, y as u32));
                output.put_pixel(
                    x as u32,
                    y as u32,
                    from_f64(blend_pixel(below, color, BlendMode::Normal, cover)),
                );
            }
        }
    }
    output
}

/// Stroke position for a layer style.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default)]
pub enum StrokePosition {
    #[default]
    Outside,
    Center,
    Inside,
}

/// Apply a stroke around/inside the opaque region.
pub fn apply_stroke(
    image: &RgbaImage,
    color: RgbaColor,
    width: f64,
    position: StrokePosition,
    opacity: f64,
) -> RgbaImage {
    let (w, h) = (image.width(), image.height());
    let alpha = alpha_map(image);
    let sdf = signed_distance(&alpha, w as usize, h as usize);
    let width = width.max(0.0) as f32;
    let mut output = image.clone();
    let source = [
        f64::from(color.r) / 255.0,
        f64::from(color.g) / 255.0,
        f64::from(color.b) / 255.0,
        f64::from(color.a) / 255.0,
    ];
    for y in 0..h as usize {
        for x in 0..w as usize {
            let d = sdf[y * w as usize + x];
            let inside = d >= 0.0;
            let cover = match position {
                StrokePosition::Outside => {
                    if !inside && -d <= width {
                        (width + d).clamp(0.0, 1.0)
                    } else {
                        0.0
                    }
                }
                StrokePosition::Inside => {
                    if inside && d <= width {
                        (width - d).clamp(0.0, 1.0)
                    } else {
                        0.0
                    }
                }
                StrokePosition::Center => {
                    if d >= -width / 2.0 && d <= width / 2.0 {
                        1.0
                    } else {
                        0.0
                    }
                }
            };
            if cover > 0.0 {
                let below = channels(*output.get_pixel(x as u32, y as u32));
                output.put_pixel(
                    x as u32,
                    y as u32,
                    from_f64(blend_pixel(
                        below,
                        source,
                        BlendMode::Normal,
                        f64::from(cover) * opacity,
                    )),
                );
            }
        }
    }
    output
}

/// A simple color overlay layer style.
pub fn apply_color_overlay(image: &RgbaImage, color: RgbaColor, opacity: f64) -> RgbaImage {
    let mut output = image.clone();
    let source = [
        f64::from(color.r) / 255.0,
        f64::from(color.g) / 255.0,
        f64::from(color.b) / 255.0,
        f64::from(color.a) / 255.0,
    ];
    for y in 0..output.height() {
        for x in 0..output.width() {
            let below = channels(*output.get_pixel(x, y));
            let overlayed = blend_pixel(below, source, BlendMode::Normal, opacity);
            output.put_pixel(
                x,
                y,
                from_f64([overlayed[0], overlayed[1], overlayed[2], below[3]]),
            );
        }
    }
    output
}

/// A simple bevel/emboss approximation driven by the alpha signed distance
/// gradient along `angle` degrees.
pub fn apply_bevel(
    image: &RgbaImage,
    angle_deg: f64,
    depth: f64,
    highlight: RgbaColor,
    shadow: RgbaColor,
) -> RgbaImage {
    let (w, h) = (image.width(), image.height());
    let alpha = alpha_map(image);
    let sdf = signed_distance(&alpha, w as usize, h as usize);
    let (dx, dy) = (angle_deg.to_radians().cos(), angle_deg.to_radians().sin());
    let sample = |x: f64, y: f64| -> f64 {
        let x = x.clamp(0.0, (w - 1) as f64);
        let y = y.clamp(0.0, (h - 1) as f64);
        let x0 = x.floor() as usize;
        let y0 = y.floor() as usize;
        let x1 = (x0 + 1).min(w as usize - 1);
        let y1 = (y0 + 1).min(h as usize - 1);
        let fx = x - x0 as f64;
        let fy = y - y0 as f64;
        let top = f64::from(sdf[y0 * w as usize + x0]) * (1.0 - fx)
            + f64::from(sdf[y0 * w as usize + x1]) * fx;
        let bottom = f64::from(sdf[y1 * w as usize + x0]) * (1.0 - fx)
            + f64::from(sdf[y1 * w as usize + x1]) * fx;
        top * (1.0 - fy) + bottom * fy
    };
    let offset = depth.abs().max(1.0);
    let mut output = image.clone();
    for y in 0..h as usize {
        for x in 0..w as usize {
            let index = y * w as usize + x;
            if alpha[index] < 0.01 {
                continue;
            }
            let px = x as f64;
            let py = y as f64;
            let positive = sample(px + dx * offset, py + dy * offset);
            let negative = sample(px - dx * offset, py - dy * offset);
            let gradient = (positive - negative) / offset;
            let amount = (gradient * depth / 2.0).clamp(-1.0, 1.0);
            let color = if amount >= 0.0 {
                [
                    f64::from(highlight.r) / 255.0,
                    f64::from(highlight.g) / 255.0,
                    f64::from(highlight.b) / 255.0,
                    f64::from(highlight.a) / 255.0,
                ]
            } else {
                [
                    f64::from(shadow.r) / 255.0,
                    f64::from(shadow.g) / 255.0,
                    f64::from(shadow.b) / 255.0,
                    f64::from(shadow.a) / 255.0,
                ]
            };
            let below = channels(*output.get_pixel(x as u32, y as u32));
            let rendered = blend_pixel(below, color, BlendMode::Normal, amount.abs());
            output.put_pixel(
                x as u32,
                y as u32,
                from_f64([rendered[0], rendered[1], rendered[2], below[3]]),
            );
        }
    }
    output
}

#[cfg(test)]
mod tests {
    use super::*;

    fn solid(color: RgbaColor, width: u32, height: u32) -> RgbaImage {
        RgbaImage::from_pixel(width, height, to_rgba(color))
    }

    #[test]
    fn blend_modes_and_mattes_behave_deterministically() {
        let backdrop = [0.5, 0.5, 0.5, 1.0];
        let source = [1.0, 0.0, 0.0, 1.0];
        let normal = blend_pixel(backdrop, source, BlendMode::Normal, 1.0);
        assert!((normal[0] - 1.0).abs() < 1e-9);
        let multiply = blend_pixel(backdrop, source, BlendMode::Multiply, 1.0);
        assert!((multiply[0] - 0.5).abs() < 1e-9);
        let screen = blend_pixel(backdrop, source, BlendMode::Screen, 1.0);
        assert!((screen[0] - 1.0).abs() < 1e-9);
        let difference = blend_pixel(backdrop, source, BlendMode::Difference, 1.0);
        assert!((difference[0] - 0.5).abs() < 1e-9);
        let half = blend_pixel(backdrop, source, BlendMode::Normal, 0.5);
        assert!((half[0] - 0.75).abs() < 1e-9);
        let mut image = solid(
            RgbaColor {
                r: 255,
                g: 255,
                b: 255,
                a: 255,
            },
            4,
            4,
        );
        let mut mask = RgbaImage::new(4, 4);
        mask.put_pixel(0, 0, Rgba([255, 255, 255, 255]));
        apply_mask(
            &mut image,
            &mask,
            &MaskOptions {
                inverted: true,
                opacity: 1.0,
                ..MaskOptions::default()
            },
        );
        assert_eq!(image.get_pixel(0, 0)[3], 0);
        assert_eq!(image.get_pixel(1, 1)[3], 255);
        let mut matte_image = solid(
            RgbaColor {
                r: 255,
                g: 0,
                b: 0,
                a: 255,
            },
            2,
            2,
        );
        let matte = solid(
            RgbaColor {
                r: 0,
                g: 0,
                b: 0,
                a: 255,
            },
            2,
            2,
        );
        apply_track_matte(&mut matte_image, &matte, false, false);
        assert_eq!(matte_image.get_pixel(0, 0)[3], 255);
        apply_track_matte(&mut matte_image, &matte, true, false);
        assert_eq!(matte_image.get_pixel(0, 0)[3], 0);
    }

    #[test]
    fn sdf_styles_add_shadow_glow_stroke_bevel_and_overlay() {
        let mut image = RgbaImage::new(9, 9);
        for y in 2..7 {
            for x in 2..7 {
                image.put_pixel(x, y, Rgba([255, 255, 255, 255]));
            }
        }
        let shadow = apply_drop_shadow(
            &image,
            &DropShadow {
                color: RgbaColor {
                    r: 0,
                    g: 0,
                    b: 0,
                    a: 255,
                },
                offset: Vector2 { x: 1.0, y: 1.0 },
                blur: 1.0,
                spread: 0.0,
                opacity: 1.0,
            },
        );
        assert!(shadow.get_pixel(7, 7)[3] > 0);
        assert_eq!(shadow.get_pixel(0, 0)[3], 0);
        let glow = apply_glow(
            &image,
            &GlowStyle {
                color: RgbaColor {
                    r: 255,
                    g: 0,
                    b: 0,
                    a: 255,
                },
                radius: 2.0,
                opacity: 1.0,
                inner: false,
            },
        );
        assert!(glow.get_pixel(1, 2)[0] > glow.get_pixel(1, 2)[2]);
        let stroke = apply_stroke(
            &image,
            RgbaColor {
                r: 255,
                g: 0,
                b: 0,
                a: 255,
            },
            1.0,
            StrokePosition::Outside,
            1.0,
        );
        assert!(stroke.get_pixel(1, 4)[0] > stroke.get_pixel(1, 4)[2]);
        assert_eq!(stroke.get_pixel(0, 0)[3], 0);
        let overlay = apply_color_overlay(
            &image,
            RgbaColor {
                r: 0,
                g: 0,
                b: 255,
                a: 255,
            },
            1.0,
        );
        assert_eq!(overlay.get_pixel(4, 4)[2], 255);
        assert_eq!(overlay.get_pixel(0, 0)[3], 0);
        let bevel = apply_bevel(
            &image,
            45.0,
            2.0,
            RgbaColor {
                r: 0,
                g: 0,
                b: 255,
                a: 255,
            },
            RgbaColor {
                r: 0,
                g: 0,
                b: 0,
                a: 255,
            },
        );
        assert_ne!(bevel.get_pixel(2, 2), image.get_pixel(2, 2));
        let alpha: Vec<f32> = (0..81)
            .map(|index| if index == 40 { 1.37 } else { 0.0 })
            .collect();
        let sdf = signed_distance(&alpha, 9, 9);
        assert_eq!(sdf[40], 0.0);
        assert!(sdf[0] < 0.0);
    }
}
