//! Additional CPU After Effects-style color, tonal and distortion effects.

use image::{Rgba, RgbaImage};
use osb_api::after_effects::AeEffect;

use super::effects::{param_bool, param_color, param_number};
use super::lumetri;

fn color3(effect: &AeEffect, hints: &[&str], time_ms: f64, default: [f32; 3]) -> [f32; 3] {
    let [r, g, b, _] = param_color(
        effect,
        hints,
        time_ms,
        [
            f64::from(default[0]),
            f64::from(default[1]),
            f64::from(default[2]),
            1.0,
        ],
    );
    [r as f32, g as f32, b as f32]
}

fn apply_black_white(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let _ = effect;
    let _ = time_ms;
    for pixel in image.pixels_mut() {
        let luma = (0.2126 * f64::from(pixel[0])
            + 0.7152 * f64::from(pixel[1])
            + 0.0722 * f64::from(pixel[2]))
        .round()
        .clamp(0.0, 255.0) as u8;
        pixel[0] = luma;
        pixel[1] = luma;
        pixel[2] = luma;
    }
}

fn apply_vibrance(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let amount = param_number(effect, &["vibrance", "0001"], None, time_ms, 0.0) / 100.0;
    for pixel in image.pixels_mut() {
        let [r, g, b] = [
            f64::from(pixel[0]) / 255.0,
            f64::from(pixel[1]) / 255.0,
            f64::from(pixel[2]) / 255.0,
        ];
        let luma = 0.2126 * r + 0.7152 * g + 0.0722 * b;
        let mx = r.max(g).max(b);
        let mn = r.min(g).min(b);
        let sat = if mx > 1e-6 { (mx - mn) / mx } else { 0.0 };
        let k = 1.0 + amount * (1.0 - sat.clamp(0.0, 1.0));
        for (channel, value) in [r, g, b].iter().enumerate() {
            pixel[channel] = ((luma + (value - luma) * k).clamp(0.0, 1.0) * 255.0)
                .round()
                .clamp(0.0, 255.0) as u8;
        }
    }
}

fn apply_gamma_pg(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let gain = param_number(effect, &["gain", "0003"], None, time_ms, 1.0);
    let pedestal = param_number(effect, &["pedestal", "0002"], None, time_ms, 0.0);
    for pixel in image.pixels_mut() {
        for channel in 0..3 {
            let gamma = param_number(effect, &["gamma", "0001"], None, time_ms, 1.0).max(0.01);
            let inv_gain = if gain.abs() < 1e-6 { 1.0 } else { 1.0 / gain };
            let value = (f64::from(pixel[channel]) / 255.0).powf(1.0 / gamma);
            pixel[channel] = ((value - pedestal) * inv_gain)
                .clamp(0.0, 1.0)
                .mul_add(255.0, 0.0)
                .round()
                .clamp(0.0, 255.0) as u8;
        }
    }
}

fn apply_channel_mixer(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let num = |hints: &[&str], default: f64| param_number(effect, hints, None, time_ms, default);
    let matrix = [
        [
            num(&["red-red", "redred", "0001"], 100.0) / 100.0,
            num(&["red-green", "redgreen", "0002"], 0.0) / 100.0,
            num(&["red-blue", "redblue", "0003"], 0.0) / 100.0,
        ],
        [
            num(&["green-red", "greenred", "0005"], 0.0) / 100.0,
            num(&["green-green", "greengreen", "0006"], 100.0) / 100.0,
            num(&["green-blue", "greenblue", "0007"], 0.0) / 100.0,
        ],
        [
            num(&["blue-red", "bluered", "0009"], 0.0) / 100.0,
            num(&["blue-green", "bluegreen", "0010"], 0.0) / 100.0,
            num(&["blue-blue", "blueblue", "0011"], 100.0) / 100.0,
        ],
    ];
    for pixel in image.pixels_mut() {
        let [r, g, b] = [pixel[0] as f64, pixel[1] as f64, pixel[2] as f64];
        let out = [
            matrix[0][0] * r + matrix[0][1] * g + matrix[0][2] * b,
            matrix[1][0] * r + matrix[1][1] * g + matrix[1][2] * b,
            matrix[2][0] * r + matrix[2][1] * g + matrix[2][2] * b,
        ];
        for channel in 0..3 {
            pixel[channel] = out[channel].round().clamp(0.0, 255.0) as u8;
        }
    }
}

fn apply_photo_filter(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let color = param_color(
        effect,
        &["color", "filter color"],
        time_ms,
        [0.8, 0.6, 0.3, 1.0],
    );
    let density = param_number(effect, &["density"], None, time_ms, 100.0) / 100.0;
    let preserve = param_number(
        effect,
        &["preserve luminosity", "luminosity"],
        None,
        time_ms,
        0.0,
    ) / 100.0;
    let blend = density.clamp(0.0, 2.0).min(1.0);
    for pixel in image.pixels_mut() {
        let luma_before =
            (0.2126 * pixel[0] as f64 + 0.7152 * pixel[1] as f64 + 0.0722 * pixel[2] as f64)
                / 255.0;
        let mut out = [0.0; 3];
        for channel in 0..3 {
            out[channel] =
                f64::from(pixel[channel]) / 255.0 * (1.0 - blend) + color[channel] * blend;
        }
        let luma_after = 0.2126 * out[0] + 0.7152 * out[1] + 0.0722 * out[2];
        for channel in 0..3 {
            let value = out[channel] + (luma_before - luma_after) * preserve;
            pixel[channel] = (value.clamp(0.0, 1.0) * 255.0).round() as u8;
        }
    }
}

fn apply_threshold(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let mut level = param_number(effect, &["level", "0001"], None, time_ms, 128.0);
    if level <= 1.0 {
        level *= 255.0;
    }
    for pixel in image.pixels_mut() {
        let luma = 0.2126 * f64::from(pixel[0])
            + 0.7152 * f64::from(pixel[1])
            + 0.0722 * f64::from(pixel[2]);
        let value = if luma >= level { 255 } else { 0 };
        pixel[0] = value;
        pixel[1] = value;
        pixel[2] = value;
    }
}

fn apply_posterize(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let levels = param_number(effect, &["levels", "level", "0001"], None, time_ms, 32.0)
        .round()
        .clamp(2.0, 255.0);
    for pixel in image.pixels_mut() {
        for channel in 0..3 {
            let value = f64::from(pixel[channel]) / 255.0 * levels;
            pixel[channel] = (value.floor() / (levels - 1.0) * 255.0)
                .round()
                .clamp(0.0, 255.0) as u8;
        }
    }
}

fn apply_sharpen(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let amount = param_number(effect, &["amount", "0001"], None, time_ms, 100.0) / 100.0 * 2.0;
    let original = image.clone();
    let (width, height) = image.dimensions();
    for y in 1..height.saturating_sub(1) {
        for x in 1..width.saturating_sub(1) {
            let center = original.get_pixel(x, y);
            let mut sum = [0u32; 3];
            for (dx, dy) in [(-1i32, 0i32), (1, 0), (0, -1), (0, 1)] {
                let p = original.get_pixel((x as i32 + dx) as u32, (y as i32 + dy) as u32);
                for k in 0..3 {
                    sum[k] += u32::from(p[k]);
                }
            }
            let target = image.get_pixel_mut(x, y);
            for k in 0..3 {
                let avg = sum[k] as f64 / 4.0;
                let value = f64::from(center[k]) + (f64::from(center[k]) - avg) * amount;
                target[k] = value.round().clamp(0.0, 255.0) as u8;
            }
        }
    }
}

fn apply_mosaic(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let width = param_number(
        effect,
        &["horizontal blocks", "horizontal", "0001"],
        None,
        time_ms,
        10.0,
    )
    .round()
    .clamp(1.0, 4096.0) as u32;
    let height = param_number(
        effect,
        &["vertical blocks", "vertical", "0002"],
        None,
        time_ms,
        10.0,
    )
    .round()
    .clamp(1.0, 4096.0) as u32;
    if width == height && width > 1 {
        let original = image.clone();
        let (w, h) = image.dimensions();
        for by in (0..h).step_by(height as usize) {
            for bx in (0..w).step_by(width as usize) {
                let x1 = (bx + width).min(w);
                let y1 = (by + height).min(h);
                let mut sum = [0u32; 4];
                let mut count = 0u32;
                for y in by..y1 {
                    for x in bx..x1 {
                        let p = original.get_pixel(x, y);
                        for k in 0..4 {
                            sum[k] += u32::from(p[k]);
                        }
                        count += 1;
                    }
                }
                let count = count.max(1);
                let color = Rgba([
                    (sum[0] / count) as u8,
                    (sum[1] / count) as u8,
                    (sum[2] / count) as u8,
                    (sum[3] / count) as u8,
                ]);
                for y in by..y1 {
                    for x in bx..x1 {
                        image.put_pixel(x, y, color);
                    }
                }
            }
        }
    } else {
        let original = image.clone();
        let (w, h) = image.dimensions();
        for y in 0..h {
            for x in 0..w {
                let sx = ((x as f64 / w as f64) * width as f64) as u32 * w / width.max(1);
                let sy = ((y as f64 / h as f64) * height as f64) as u32 * h / height.max(1);
                image.put_pixel(x, y, *original.get_pixel(sx.min(w - 1), sy.min(h - 1)));
            }
        }
    }
}

fn apply_find_edges(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let blend = param_number(
        effect,
        &["blend with original", "blend"],
        None,
        time_ms,
        0.0,
    ) / 100.0;
    let invert = param_bool(effect, &["invert"], time_ms, false);
    let original = image.clone();
    let (width, height) = image.dimensions();
    for y in 0..height {
        for x in 0..width {
            let gx = |px: i32, py: i32| -> f64 {
                let sx = px.clamp(0, width as i32 - 1) as u32;
                let sy = py.clamp(0, height as i32 - 1) as u32;
                let p = original.get_pixel(sx, sy);
                (0.2126 * f64::from(p[0]) + 0.7152 * f64::from(p[1]) + 0.0722 * f64::from(p[2]))
                    / 255.0
            };
            let dx = gx(x as i32 + 1, y as i32) - gx(x as i32 - 1, y as i32);
            let dy = gx(x as i32, y as i32 + 1) - gx(x as i32, y as i32 - 1);
            let mut edge = ((dx * dx + dy * dy).sqrt() * 2.0).clamp(0.0, 1.0);
            if invert {
                edge = 1.0 - edge;
            }
            let source = original.get_pixel(x, y);
            let target = image.get_pixel_mut(x, y);
            for k in 0..3 {
                let value = f64::from(source[k]) / 255.0 * (1.0 - blend) + edge * blend;
                target[k] = (value.clamp(0.0, 1.0) * 255.0).round() as u8;
            }
        }
    }
}

fn apply_emboss(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let height = param_number(effect, &["height"], None, time_ms, 1.0).clamp(1.0, 8.0) as i32;
    let angle = param_number(effect, &["direction", "angle"], None, time_ms, 135.0).to_radians();
    let amount = param_number(effect, &["amount"], None, time_ms, 100.0) / 100.0;
    let original = image.clone();
    let (width, dheight) = image.dimensions();
    let dx = (angle.cos() * height as f64).round() as i32;
    let dy = (angle.sin() * height as f64).round() as i32;
    let sample = |x: i32, y: i32| -> f64 {
        let sx = x.clamp(0, width as i32 - 1) as u32;
        let sy = y.clamp(0, dheight as i32 - 1) as u32;
        let p = original.get_pixel(sx, sy);
        (0.2126 * f64::from(p[0]) + 0.7152 * f64::from(p[1]) + 0.0722 * f64::from(p[2])) / 255.0
    };
    for y in 0..dheight {
        for x in 0..width {
            let value = 0.5
                + (sample(x as i32 + dx, y as i32 + dy) - sample(x as i32 - dx, y as i32 - dy))
                    * amount;
            let target = image.get_pixel_mut(x, y);
            for k in 0..3 {
                target[k] = (value.clamp(0.0, 1.0) * 255.0).round() as u8;
            }
            target[3] = original.get_pixel(x, y)[3];
        }
    }
}

fn apply_radial_blur(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let amount = param_number(effect, &["amount", "0001"], None, time_ms, 10.0) / 100.0;
    let blur_type = param_number(effect, &["type", "0002"], None, time_ms, 1.0).round() as u32;
    let center_x = param_number(effect, &["center x", "0003"], None, time_ms, 50.0) / 100.0;
    let center_y = param_number(effect, &["center y", "0004"], None, time_ms, 50.0) / 100.0;
    let original = image.clone();
    let (width, height) = image.dimensions();
    let samples = 12;
    let sample = |x: f64, y: f64, image: &RgbaImage| -> [f64; 4] {
        let sx = x.round().clamp(0.0, f64::from(width.saturating_sub(1))) as u32;
        let sy = y.round().clamp(0.0, f64::from(height.saturating_sub(1))) as u32;
        let p = image.get_pixel(sx, sy);
        [p[0] as f64, p[1] as f64, p[2] as f64, p[3] as f64]
    };
    let cx = width as f64 * center_x;
    let cy = height as f64 * center_y;
    for y in 0..height {
        for x in 0..width {
            let mut sum = [0.0; 4];
            for sample_index in 0..samples {
                let t = sample_index as f64 / (samples - 1) as f64;
                let factor = if blur_type == 2 {
                    1.0 + amount * (t - 0.5)
                } else if blur_type == 3 {
                    1.0 - amount * t * 0.5
                } else {
                    1.0 - amount * t
                };
                let px = cx + (x as f64 - cx) * factor;
                let py = cy + (y as f64 - cy) * factor;
                let p = sample(px, py, &original);
                for k in 0..4 {
                    sum[k] += p[k];
                }
            }
            let target = image.get_pixel_mut(x, y);
            for k in 0..4 {
                target[k] = (sum[k] / samples as f64).round().clamp(0.0, 255.0) as u8;
            }
        }
    }
}

fn apply_twirl(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let angle = param_number(effect, &["angle", "0001"], None, time_ms, 0.0).to_radians();
    let radius_percent = param_number(effect, &["radius", "0002"], None, time_ms, 50.0) / 100.0;
    if angle.abs() < 1e-9 {
        return;
    }
    let original = image.clone();
    let (width, height) = image.dimensions();
    let cx = width as f64 / 2.0;
    let cy = height as f64 / 2.0;
    let radius = radius_percent * width.max(height) as f64 / 2.0 * 2.0;
    for y in 0..height {
        for x in 0..width {
            let dx = x as f64 - cx;
            let dy = y as f64 - cy;
            let distance = (dx * dx + dy * dy).sqrt();
            if distance >= radius || radius <= 0.0 {
                continue;
            }
            let amount = angle * (1.0 - distance / radius).powi(2);
            let (sin, cos) = amount.sin_cos();
            let sx = cx + dx * cos - dy * sin;
            let sy = cy + dx * sin + dy * cos;
            let sx = sx.round().clamp(0.0, width.saturating_sub(1) as f64) as u32;
            let sy = sy.round().clamp(0.0, height.saturating_sub(1) as f64) as u32;
            image.put_pixel(x, y, *original.get_pixel(sx, sy));
        }
    }
}

fn apply_bulge(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let height = param_number(
        effect,
        &["horizontal", "bulge height", "0001"],
        None,
        time_ms,
        50.0,
    ) / 100.0;
    let width = param_number(
        effect,
        &["vertical", "bulge width", "0002"],
        None,
        time_ms,
        50.0,
    ) / 100.0;
    let original = image.clone();
    let (w, h) = image.dimensions();
    let cx = w as f64 / 2.0;
    let cy = h as f64 / 2.0;
    let rx = (width * w as f64 / 2.0).max(1.0);
    let ry = (height * h as f64 / 2.0).max(1.0);
    for y in 0..h {
        for x in 0..w {
            let nx = (x as f64 - cx) / rx;
            let ny = (y as f64 - cy) / ry;
            let r = (nx * nx + ny * ny).sqrt();
            if r >= 1.0 {
                continue;
            }
            let scale = 1.0 / (1.0 + (1.0 - r).powi(2) * 2.0).max(0.05);
            let sx = cx + (x as f64 - cx) * scale;
            let sy = cy + (y as f64 - cy) * scale;
            let sx = sx.round().clamp(0.0, w.saturating_sub(1) as f64) as u32;
            let sy = sy.round().clamp(0.0, h.saturating_sub(1) as f64) as u32;
            image.put_pixel(x, y, *original.get_pixel(sx, sy));
        }
    }
}

fn apply_offset(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let shift_x = param_number(
        effect,
        &["shift center to x", "x", "0001"],
        None,
        time_ms,
        0.0,
    );
    let shift_y = param_number(
        effect,
        &["shift center to y", "y", "0002"],
        None,
        time_ms,
        0.0,
    );
    let original = image.clone();
    let (w, h) = image.dimensions();
    let ox = (shift_x / 100.0 * w as f64).round() as i64;
    let oy = (shift_y / 100.0 * h as f64).round() as i64;
    for y in 0..h {
        for x in 0..w {
            let sx = (x as i64 - ox).rem_euclid(w as i64) as u32;
            let sy = (y as i64 - oy).rem_euclid(h as i64) as u32;
            image.put_pixel(x, y, *original.get_pixel(sx, sy));
        }
    }
}

fn apply_tritone(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let highlights = color3(effect, &["highlights", "0001"], time_ms, [1.0, 0.9, 0.7]);
    let midtones = color3(effect, &["midtones", "0002"], time_ms, [0.7, 0.3, 0.5]);
    let shadows = color3(effect, &["shadows", "0003"], time_ms, [0.0, 0.1, 0.2]);
    for pixel in image.pixels_mut() {
        let l = (0.2126 * f64::from(pixel[0])
            + 0.7152 * f64::from(pixel[1])
            + 0.0722 * f64::from(pixel[2]))
            / 255.0;
        let color = if l < 0.5 {
            let t = (l * 2.0) as f32;
            [
                shadows[0] + (midtones[0] - shadows[0]) * t,
                shadows[1] + (midtones[1] - shadows[1]) * t,
                shadows[2] + (midtones[2] - shadows[2]) * t,
            ]
        } else {
            let t = ((l - 0.5) * 2.0) as f32;
            [
                midtones[0] + (highlights[0] - midtones[0]) * t,
                midtones[1] + (highlights[1] - midtones[1]) * t,
                midtones[2] + (highlights[2] - midtones[2]) * t,
            ]
        };
        for channel in 0..3 {
            pixel[channel] = (color[channel].clamp(0.0, 1.0) * 255.0).round() as u8;
        }
    }
}

pub(crate) fn apply_more_cpu(
    image: &mut RgbaImage,
    effect: &AeEffect,
    label: &str,
    time_ms: f64,
) -> bool {
    if label.contains("lumetri") || label.contains("color grading") {
        let settings = lumetri::LumetriSettings::parse(effect, time_ms);
        lumetri::apply_cpu(image, &settings);
    } else if label.contains("black & white")
        || label.contains("black and white")
        || label.contains("blackwhite")
    {
        apply_black_white(image, effect, time_ms);
    } else if label.contains("vibrance") {
        apply_vibrance(image, effect, time_ms);
    } else if label.contains("gamma") || label.contains("pedestal") || label.contains("gain") {
        apply_gamma_pg(image, effect, time_ms);
    } else if label.contains("channel mixer") || label.contains("channelmixer") {
        apply_channel_mixer(image, effect, time_ms);
    } else if label.contains("photo filter") || label.contains("photofilter") {
        apply_photo_filter(image, effect, time_ms);
    } else if label.contains("threshold") {
        apply_threshold(image, effect, time_ms);
    } else if label.contains("posterize") {
        apply_posterize(image, effect, time_ms);
    } else if label.contains("sharpen") || label.contains("unsharp") {
        apply_sharpen(image, effect, time_ms);
    } else if label.contains("mosaic") {
        apply_mosaic(image, effect, time_ms);
    } else if label.contains("find edges") || label.contains("findedges") {
        apply_find_edges(image, effect, time_ms);
    } else if label.contains("emboss") {
        apply_emboss(image, effect, time_ms);
    } else if label.contains("radial blur") {
        apply_radial_blur(image, effect, time_ms);
    } else if label.contains("twirl") {
        apply_twirl(image, effect, time_ms);
    } else if label.contains("bulge") {
        apply_bulge(image, effect, time_ms);
    } else if label.contains("offset") {
        apply_offset(image, effect, time_ms);
    } else if label.contains("tritone") {
        apply_tritone(image, effect, time_ms);
    } else {
        return false;
    }
    true
}
