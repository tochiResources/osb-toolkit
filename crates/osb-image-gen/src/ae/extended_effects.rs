//! Additional compositing, transition, generator, keying and tonal effects
//! ported from the common After Effects/EffectCraft families.

use image::{Rgba, RgbaImage};
use osb_api::after_effects::AeEffect;

use super::effects::{param_bool, param_color, param_number};

fn num(effect: &AeEffect, hints: &[&str], time_ms: f64, default: f64) -> f64 {
    param_number(effect, hints, None, time_ms, default)
}

fn color(effect: &AeEffect, hints: &[&str], time_ms: f64, default: [f64; 4]) -> [f64; 4] {
    param_color(effect, hints, time_ms, default)
}

fn color3(effect: &AeEffect, hints: &[&str], time_ms: f64, default: [f32; 3]) -> [f32; 3] {
    let [r, g, b, _] = color(
        effect,
        hints,
        time_ms,
        [default[0] as f64, default[1] as f64, default[2] as f64, 1.0],
    );
    [r as f32, g as f32, b as f32]
}

fn smooth(a: f32, b: f32, x: f32) -> f32 {
    let t = ((x - a) / (b - a).max(1e-6)).clamp(0.0, 1.0);
    t * t * (3.0 - 2.0 * t)
}

fn blend(image: &mut RgbaImage, x: u32, y: u32, color: [f32; 3], coverage: f32) {
    if coverage <= 0.0 {
        return;
    }
    let pixel = image.get_pixel_mut(x, y);
    let existing_alpha = f32::from(pixel[3]) / 255.0;
    let out_alpha = coverage + existing_alpha * (1.0 - coverage);
    if out_alpha <= 0.0 {
        return;
    }
    for channel in 0..3 {
        let dst = f32::from(pixel[channel]) / 255.0;
        let value =
            (color[channel] * coverage + dst * existing_alpha * (1.0 - coverage)) / out_alpha;
        pixel[channel] = (value.clamp(0.0, 1.0) * 255.0).round() as u8;
    }
    pixel[3] = (out_alpha.clamp(0.0, 1.0) * 255.0).round() as u8;
}

fn linear_wipe(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let transition = num(
        effect,
        &["transition completion", "completion", "0001"],
        time_ms,
        0.0,
    ) / 100.0;
    let angle = num(effect, &["wipe angle", "angle", "0002"], time_ms, 0.0).to_radians();
    let feather = (num(effect, &["feather", "0003"], time_ms, 0.0)
        .abs()
        .max(0.01)
        / 100.0) as f32;
    let (width, height) = image.dimensions();
    let (sin, cos) = angle.sin_cos();
    let extent = (width as f64 * sin.abs() + height as f64 * cos.abs()).max(1.0);
    let progress = (transition as f32).clamp(0.0, 1.0);
    for y in 0..height {
        for x in 0..width {
            let px = x as f64 + 0.5 - width as f64 / 2.0;
            let py = y as f64 + 0.5 - height as f64 / 2.0;
            let coord = ((px * cos + py * sin) / extent + 0.5) as f32;
            let cover = 1.0 - smooth(progress - feather, progress + feather, coord);
            let pixel = image.get_pixel_mut(x, y);
            pixel[3] = (f32::from(pixel[3]) * cover.clamp(0.0, 1.0)).round() as u8;
        }
    }
}

fn radial_wipe(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let transition = num(
        effect,
        &["transition completion", "completion", "0001"],
        time_ms,
        0.0,
    ) / 100.0;
    let start = num(effect, &["start angle", "0002"], time_ms, 0.0).to_radians();
    let wipe = num(effect, &["wipe center", "0003"], time_ms, 0.0);
    let _ = wipe;
    let feather = num(effect, &["feather", "0004"], time_ms, 0.0)
        .abs()
        .max(0.01)
        / 100.0;
    let (width, height) = image.dimensions();
    let cx = width as f64 / 2.0;
    let cy = height as f64 / 2.0;
    let span = (transition * std::f64::consts::TAU) as f32;
    let feather_angle = (feather * std::f64::consts::TAU) as f32;
    for y in 0..height {
        for x in 0..width {
            let dx = x as f64 + 0.5 - cx;
            let dy = y as f64 + 0.5 - cy;
            let angle = (dy.atan2(dx) - start).rem_euclid(std::f64::consts::TAU) as f32;
            let cover = if span >= std::f32::consts::TAU {
                1.0
            } else {
                1.0 - smooth(span - feather_angle, span + feather_angle, angle)
            };
            let pixel = image.get_pixel_mut(x, y);
            pixel[3] = (f32::from(pixel[3]) * cover.clamp(0.0, 1.0)).round() as u8;
        }
    }
}

fn venetian_blinds(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let transition = num(
        effect,
        &["transition completion", "completion", "0001"],
        time_ms,
        0.0,
    ) / 100.0;
    let direction = num(effect, &["direction", "0002"], time_ms, 0.0).round() as u32;
    let width = num(effect, &["width", "0003"], time_ms, 10.0).max(1.0);
    let feather = num(effect, &["feather", "0004"], time_ms, 0.0).max(0.0);
    let (w, h) = image.dimensions();
    for y in 0..h {
        for x in 0..w {
            let coordinate = if direction == 1 { y as f64 } else { x as f64 };
            let period = width * 2.0;
            let local = (coordinate % period) / period;
            let open = (local * 2.0).min(1.0);
            let edge = transition * (1.0 + feather / 100.0);
            let cover = if transition <= 0.0 {
                1.0
            } else if edge >= 1.0 || open <= edge {
                0.0
            } else {
                (open - edge) / (1.0 - edge).max(1e-6)
            };
            let pixel = image.get_pixel_mut(x, y);
            pixel[3] = (f32::from(pixel[3]) * cover as f32).round() as u8;
        }
    }
}

fn gradient_wipe(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let layer = image.clone();
    let gradient_start = color(
        effect,
        &["gradient start", "start color"],
        time_ms,
        [0.0, 0.0, 0.0, 1.0],
    );
    let gradient_end = color(
        effect,
        &["gradient end", "end color"],
        time_ms,
        [1.0, 1.0, 1.0, 1.0],
    );
    let transition = num(
        effect,
        &["transition completion", "completion"],
        time_ms,
        0.0,
    ) / 100.0;
    let (w, h) = image.dimensions();
    for y in 0..h {
        for x in 0..w {
            let luma = (0.2126 * f64::from(layer.get_pixel(x, y)[0])
                + 0.7152 * f64::from(layer.get_pixel(x, y)[1])
                + 0.0722 * f64::from(layer.get_pixel(x, y)[2]))
                / 255.0;
            let gradient = gradient_start[3] * (1.0 - luma) + gradient_end[3] * luma;
            let cover = if transition <= 0.0 {
                1.0
            } else if transition >= 1.0 {
                0.0
            } else {
                let g = 0.5
                    * (gradient_start[0] + gradient_start[1] + gradient_start[2])
                    * (1.0 - luma)
                    + 0.5 * (gradient_end[0] + gradient_end[1] + gradient_end[2]) * luma;
                ((transition - g) * 4.0).clamp(0.0, 1.0)
            };
            let pixel = image.get_pixel_mut(x, y);
            pixel[3] = (f64::from(pixel[3]) * cover * gradient.clamp(0.0, 1.0))
                .round()
                .clamp(0.0, 255.0) as u8;
        }
    }
}

fn gradient_ramp(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let start = color(
        effect,
        &["start color", "color 1"],
        time_ms,
        [0.0, 0.0, 0.0, 1.0],
    );
    let end = color(
        effect,
        &["end color", "color 2"],
        time_ms,
        [1.0, 1.0, 1.0, 1.0],
    );
    let (w, h) = image.dimensions();
    for y in 0..h {
        for x in 0..w {
            let t = if w > 1 {
                x as f64 / (w - 1) as f64
            } else {
                0.0
            };
            let out = [
                start[0] + (end[0] - start[0]) * t,
                start[1] + (end[1] - start[1]) * t,
                start[2] + (end[2] - start[2]) * t,
            ];
            let pixel = image.get_pixel_mut(x, y);
            for k in 0..3 {
                pixel[k] = (out[k].clamp(0.0, 1.0) * 255.0).round() as u8;
            }
            pixel[3] = 255;
        }
    }
}

fn four_color_gradient(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let c1 = color3(effect, &["color 1", "top left"], time_ms, [1.0, 0.0, 0.0]);
    let c2 = color3(effect, &["color 2", "top right"], time_ms, [0.0, 1.0, 0.0]);
    let c3 = color3(
        effect,
        &["color 3", "bottom right"],
        time_ms,
        [0.0, 0.0, 1.0],
    );
    let c4 = color3(
        effect,
        &["color 4", "bottom left"],
        time_ms,
        [1.0, 1.0, 0.0],
    );
    let (w, h) = image.dimensions();
    for y in 0..h {
        for x in 0..w {
            let u = if w > 1 {
                x as f32 / (w - 1) as f32
            } else {
                0.0
            };
            let v = if h > 1 {
                y as f32 / (h - 1) as f32
            } else {
                0.0
            };
            let top = [c1[0] + (c2[0] - c1[0]) * u, 0.0, 0.0];
            let _ = top;
            let out = [0, 1, 2].map(|k| {
                let a = c1[k] + (c2[k] - c1[k]) * u;
                let b = c4[k] + (c3[k] - c4[k]) * u;
                a + (b - a) * v
            });
            let pixel = image.get_pixel_mut(x, y);
            for k in 0..3 {
                pixel[k] = (out[k].clamp(0.0, 1.0) * 255.0).round() as u8;
            }
            pixel[3] = 255;
        }
    }
}

fn grid(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let size = num(
        effect,
        &["size from width", "width", "border", "0001"],
        time_ms,
        20.0,
    )
    .max(1.0);
    let color = color3(effect, &["color"], time_ms, [0.0, 0.0, 0.0]);
    let opacity = (num(effect, &["opacity"], time_ms, 100.0) / 100.0) as f32;
    let (w, h) = image.dimensions();
    for y in 0..h {
        for x in 0..w {
            let on_x = (x as f64 % size) < 1.0;
            let on_y = (y as f64 % size) < 1.0;
            if on_x || on_y {
                blend(image, x, y, color, opacity);
            }
        }
    }
}

fn checkerboard(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let width = num(effect, &["width", "size", "0001"], time_ms, 20.0).max(1.0);
    let height = num(effect, &["height", "0002"], time_ms, width).max(1.0);
    let color1 = color3(effect, &["color 1"], time_ms, [1.0, 1.0, 1.0]);
    let color2 = color3(effect, &["color 2"], time_ms, [0.0, 0.0, 0.0]);
    let (w, h) = image.dimensions();
    for y in 0..h {
        for x in 0..w {
            let tile = ((x as f64 / width).floor() as i64 + (y as f64 / height).floor() as i64)
                .rem_euclid(2);
            let color = if tile == 0 { color1 } else { color2 };
            let pixel = image.get_pixel_mut(x, y);
            for k in 0..3 {
                pixel[k] = (color[k].clamp(0.0, 1.0) * 255.0).round() as u8;
            }
            pixel[3] = 255;
        }
    }
}

fn circle_or_ellipse(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64, ellipse: bool) {
    let color = color3(effect, &["color", "fill color"], time_ms, [1.0, 1.0, 1.0]);
    let radius = num(effect, &["radius", "size", "0001"], time_ms, 40.0);
    let radius_x = if ellipse {
        num(effect, &["width", "horizontal radius"], time_ms, radius)
    } else {
        radius
    };
    let radius_y = if ellipse {
        num(effect, &["height", "vertical radius"], time_ms, radius)
    } else {
        radius
    };
    let cx = num(effect, &["center x", "position x"], time_ms, 50.0) / 100.0 * image.width() as f64;
    let cy =
        num(effect, &["center y", "position y"], time_ms, 50.0) / 100.0 * image.height() as f64;
    let feather = num(effect, &["feather", "softness"], time_ms, 1.0).max(0.01);
    let rx = radius_x.max(1.0);
    let ry = radius_y.max(1.0);
    let (w, h) = image.dimensions();
    for y in 0..h {
        for x in 0..w {
            let dx = (x as f64 + 0.5 - cx) / rx;
            let dy = (y as f64 + 0.5 - cy) / ry;
            let d = (dx * dx + dy * dy).sqrt();
            let cover = (1.0 - smooth(1.0 - feather as f32 / rx.max(ry) as f32, 1.0, d as f32))
                .clamp(0.0, 1.0);
            if cover > 0.0 {
                blend(image, x, y, color, cover);
            }
        }
    }
}

fn luma_key(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let threshold = num(effect, &["threshold", "key", "0001"], time_ms, 128.0);
    let threshold = if threshold <= 1.0 {
        threshold * 255.0
    } else {
        threshold
    };
    let softness = num(effect, &["softness", "0002"], time_ms, 0.0).max(0.0);
    let inverted = param_bool(effect, &["invert"], time_ms, false);
    for pixel in image.pixels_mut() {
        let luma = 0.2126 * f64::from(pixel[0])
            + 0.7152 * f64::from(pixel[1])
            + 0.0722 * f64::from(pixel[2]);
        let mut alpha = if softness > 0.0 {
            ((luma - threshold) / softness + 0.5).clamp(0.0, 1.0)
        } else if luma >= threshold {
            1.0
        } else {
            0.0
        };
        if inverted {
            alpha = 1.0 - alpha;
        }
        pixel[3] = (f64::from(pixel[3]) * alpha).round().clamp(0.0, 255.0) as u8;
    }
}

fn color_key(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let key = color3(effect, &["key color", "color"], time_ms, [0.0, 1.0, 0.0]);
    let tolerance = num(
        effect,
        &["color tolerance", "tolerance", "0001"],
        time_ms,
        10.0,
    ) / 100.0;
    let softness = num(
        effect,
        &["color softness", "softness", "0002"],
        time_ms,
        8.0,
    ) / 100.0;
    let edge = num(effect, &["edge thin", "0003"], time_ms, 0.0) / 100.0;
    for pixel in image.pixels_mut() {
        let c = [
            pixel[0] as f32 / 255.0,
            pixel[1] as f32 / 255.0,
            pixel[2] as f32 / 255.0,
        ];
        let distance =
            ((c[0] - key[0]).powi(2) + (c[1] - key[1]).powi(2) + (c[2] - key[2]).powi(2)).sqrt()
                / 1.732;
        let tol = tolerance as f32;
        let soft = softness.max(0.0001) as f32;
        let mut alpha = if distance <= tol {
            0.0
        } else {
            ((distance - tol) / soft).clamp(0.0, 1.0)
        };
        alpha = (alpha + edge as f32).clamp(0.0, 1.0);
        pixel[3] = (f32::from(pixel[3]) * alpha).round().clamp(0.0, 255.0) as u8;
    }
}

fn set_channels(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let source = |hints: &[&str], default: u32| {
        let value = num(effect, hints, time_ms, default as f64).round() as u32;
        value.min(4)
    };
    let red_from = source(&["set red to source", "red source", "0001"], 1);
    let green_from = source(&["set green to source", "green source", "0004"], 2);
    let blue_from = source(&["set blue to source", "blue source", "0007"], 3);
    let alpha_from = source(&["set alpha to source", "alpha source", "0010"], 4);
    for pixel in image.pixels_mut() {
        let original = *pixel;
        let pick = |source: u32, channel: usize| -> u8 {
            match source {
                1 => original[0],
                2 => original[1],
                3 => original[2],
                4 => original[3],
                5 => 255,
                _ => original[channel],
            }
        };
        pixel[0] = pick(red_from, 0);
        pixel[1] = pick(green_from, 1);
        pixel[2] = pick(blue_from, 2);
        pixel[3] = pick(alpha_from, 3);
    }
}

fn auto_levels(image: &mut RgbaImage) {
    let (mut min, mut max) = (f32::MAX, f32::MIN);
    for pixel in image.pixels() {
        if pixel[3] < 16 {
            continue;
        }
        for channel in 0..3 {
            let value = pixel[channel] as f32 / 255.0;
            min = min.min(value);
            max = max.max(value);
        }
    }
    if max - min < 1e-6 || !min.is_finite() || !max.is_finite() {
        return;
    }
    for pixel in image.pixels_mut() {
        for channel in 0..3 {
            let value = (pixel[channel] as f32 / 255.0 - min) / (max - min);
            pixel[channel] = (value.clamp(0.0, 1.0) * 255.0).round() as u8;
        }
    }
}

fn mirror(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let angle = num(effect, &["reflection angle", "angle", "0001"], time_ms, 0.0).to_radians();
    let center_x = num(effect, &["reflection center x", "center x"], time_ms, 50.0) / 100.0;
    let center_y = num(effect, &["reflection center y", "center y"], time_ms, 50.0) / 100.0;
    let original = image.clone();
    let (w, h) = image.dimensions();
    let cx = w as f32 * center_x as f32;
    let cy = h as f32 * center_y as f32;
    let (sin, cos) = (angle as f32).sin_cos();
    let sample = |x: f32, y: f32| -> Rgba<u8> {
        let sx = x.round().clamp(0.0, (w - 1) as f32) as u32;
        let sy = y.round().clamp(0.0, (h - 1) as f32) as u32;
        *original.get_pixel(sx, sy)
    };
    for y in 0..h {
        for x in 0..w {
            let dx = x as f32 - cx;
            let dy = y as f32 - cy;
            let normal = dx * sin - dy * cos;
            let reflected = if normal < 0.0 {
                let rx = dx - 2.0 * normal * sin;
                let ry = dy + 2.0 * normal * cos;
                sample(cx + rx, cy + ry)
            } else {
                *original.get_pixel(x, y)
            };
            image.put_pixel(x, y, reflected);
        }
    }
}

fn polar(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let interpolation =
        num(effect, &["type", "interpolation", "0001"], time_ms, 0.0).round() as u32;
    let rect_to_polar = interpolation != 1;
    let original = image.clone();
    let (w, h) = image.dimensions();
    let (cx, cy) = (w as f64 / 2.0, h as f64 / 2.0);
    for y in 0..h {
        for x in 0..w {
            let (sx, sy) = if rect_to_polar {
                let dx = x as f64 + 0.5 - cx;
                let dy = y as f64 + 0.5 - cy;
                let radius = (dx * dx + dy * dy).sqrt();
                let angle = dy.atan2(dx);
                let u = (angle / std::f64::consts::PI + 1.0) * 0.5 * w as f64;
                let v = (radius / ((cx * cx + cy * cy).sqrt()).max(1.0)) * h as f64;
                (u, v)
            } else {
                let u = (x as f64 + 0.5) / w as f64;
                let v = (y as f64 + 0.5) / h as f64;
                let angle = (u * 2.0 - 1.0) * std::f64::consts::PI;
                let radius = v * (cx * cx + cy * cy).sqrt();
                (cx + radius * angle.cos(), cy + radius * angle.sin())
            };
            let px = sx.round().clamp(0.0, (w - 1) as f64) as u32;
            let py = sy.round().clamp(0.0, (h - 1) as f64) as u32;
            image.put_pixel(x, y, *original.get_pixel(px, py));
        }
    }
}

fn spherize(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let radius = num(effect, &["radius", "0001"], time_ms, 50.0) / 100.0;
    let original = image.clone();
    let (w, h) = image.dimensions();
    let (cx, cy) = (w as f64 / 2.0, h as f64 / 2.0);
    let max_r = radius.max(0.01) * (cx * cx + cy * cy).sqrt();
    for y in 0..h {
        for x in 0..w {
            let dx = x as f64 + 0.5 - cx;
            let dy = y as f64 + 0.5 - cy;
            let distance = (dx * dx + dy * dy).sqrt();
            if distance >= max_r || max_r <= 0.0 {
                continue;
            }
            let normalized = distance / max_r;
            let factor = normalized.asin() / (normalized * std::f64::consts::FRAC_PI_2).max(1e-6)
                * normalized;
            let scale = factor / normalized.max(1e-6);
            let sx = cx + dx * scale;
            let sy = cy + dy * scale;
            let px = sx.round().clamp(0.0, (w - 1) as f64) as u32;
            let py = sy.round().clamp(0.0, (h - 1) as f64) as u32;
            image.put_pixel(x, y, *original.get_pixel(px, py));
        }
    }
}

/// Try one of the extended effect families. Returns `false` when the label is
/// not handled here.
pub(crate) fn apply_extended_cpu(
    image: &mut RgbaImage,
    effect: &AeEffect,
    label: &str,
    time_ms: f64,
) -> bool {
    if label.contains("linear wipe") || label.contains("linearwipe") {
        linear_wipe(image, effect, time_ms);
    } else if label.contains("radial wipe") || label.contains("radialwipe") {
        radial_wipe(image, effect, time_ms);
    } else if label.contains("venetian") {
        venetian_blinds(image, effect, time_ms);
    } else if label.contains("gradient wipe") || label.contains("gradientwipe") {
        gradient_wipe(image, effect, time_ms);
    } else if label.contains("gradient ramp") || label.contains("gradientramp") {
        gradient_ramp(image, effect, time_ms);
    } else if label.contains("4-color gradient") || label.contains("fourcolor") {
        four_color_gradient(image, effect, time_ms);
    } else if label.contains("checkerboard") {
        checkerboard(image, effect, time_ms);
    } else if label.contains("grid") && !label.contains("griddler") && !label.contains("gradient") {
        grid(image, effect, time_ms);
    } else if label.contains("ellipse") {
        circle_or_ellipse(image, effect, time_ms, true);
    } else if label.contains("circle") && !label.contains("light") {
        circle_or_ellipse(image, effect, time_ms, false);
    } else if label.contains("luma key") || label.contains("lumakey") {
        luma_key(image, effect, time_ms);
    } else if label.contains("color key") || label.contains("colorkey") {
        color_key(image, effect, time_ms);
    } else if label.contains("set channels") || label.contains("setchannels") {
        set_channels(image, effect, time_ms);
    } else if label.contains("auto levels") || label.contains("autolevels") {
        auto_levels(image);
    } else if label.contains("mirror") {
        mirror(image, effect, time_ms);
    } else if label.contains("polar coordinates") || label.contains("polar") {
        polar(image, effect, time_ms);
    } else if label.contains("spherize") {
        spherize(image, effect, time_ms);
    } else {
        return false;
    }
    true
}

#[allow(dead_code)]
fn _blend_pixel(image: &mut RgbaImage, x: u32, y: u32, color: [f32; 3]) {
    blend(image, x, y, color, 1.0);
}
