//! Additional color, matte and distortion plate effects ported from common
//! After Effects / EffectCraft effect families.

use image::{Rgba, RgbaImage};
use osb_api::after_effects::AeEffect;

use super::effects::{param_bool, param_number};

fn num(effect: &AeEffect, hints: &[&str], time_ms: f64, default: f64) -> f64 {
    param_number(effect, hints, None, time_ms, default)
}

fn color3(effect: &AeEffect, hints: &[&str], time_ms: f64, default: [f64; 3]) -> [f64; 3] {
    let [r, g, b, _] = super::effects::param_color(
        effect,
        hints,
        time_ms,
        [default[0], default[1], default[2], 1.0],
    );
    [r, g, b]
}

fn smooth(a: f32, b: f32, x: f32) -> f32 {
    let t = ((x - a) / (b - a).max(1e-6)).clamp(0.0, 1.0);
    t * t * (3.0 - 2.0 * t)
}

fn sample_clamped(image: &RgbaImage, x: f64, y: f64) -> Rgba<u8> {
    let (w, h) = image.dimensions();
    let sx = x.clamp(0.0, (w.saturating_sub(1)) as f64).round() as u32;
    let sy = y.clamp(0.0, (h.saturating_sub(1)) as f64).round() as u32;
    *image.get_pixel(sx, sy)
}

fn sample_mirrored(image: &RgbaImage, x: f64, y: f64) -> Rgba<u8> {
    let w = image.width() as i64;
    let h = image.height() as i64;
    if w <= 0 || h <= 0 {
        return Rgba([0, 0, 0, 0]);
    }
    let ix = (x.floor() as i64).rem_euclid(w * 2);
    let iy = (y.floor() as i64).rem_euclid(h * 2);
    let sx = if ix < w { ix } else { w * 2 - 1 - ix } as u32;
    let sy = if iy < h { iy } else { h * 2 - 1 - iy } as u32;
    *image.get_pixel(sx, sy)
}

fn hash01(seed: u32, x: i32, y: i32) -> f32 {
    let mut v = seed ^ (x as u32).wrapping_mul(0x9e37_79b9) ^ (y as u32).wrapping_mul(0x85eb_ca6b);
    v ^= v >> 16;
    v = v.wrapping_mul(0x7feb_352d);
    v ^= v >> 15;
    v = v.wrapping_mul(0x846c_a68b);
    v ^= v >> 16;
    (v & 0xffff) as f32 / 65535.0
}

fn value_noise(seed: u32, x: f32, y: f32) -> f32 {
    let ix = x.floor();
    let iy = y.floor();
    let fx = x - ix;
    let fy = y - iy;
    let ix = ix as i32;
    let iy = iy as i32;
    let u = fx * fx * (3.0 - 2.0 * fx);
    let v = fy * fy * (3.0 - 2.0 * fy);
    let a = hash01(seed, ix, iy);
    let b = hash01(seed, ix + 1, iy);
    let c = hash01(seed, ix, iy + 1);
    let d = hash01(seed, ix + 1, iy + 1);
    let top = a + (b - a) * u;
    let bottom = c + (d - c) * u;
    top + (bottom - top) * v
}

fn apply_vignette(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let amount = (num(effect, &["amount"], time_ms, 50.0) / 100.0) as f32;
    let midpoint = (num(effect, &["midpoint"], time_ms, 50.0) / 100.0) as f32;
    let roundness = (num(effect, &["roundness"], time_ms, 0.0) / 100.0) as f32;
    let feather = (num(effect, &["feather"], time_ms, 50.0).abs() / 100.0).max(0.001) as f32;
    if amount.abs() < 1e-6 {
        return;
    }
    let (w, h) = image.dimensions();
    let (cx, cy) = (w as f32 / 2.0, h as f32 / 2.0);
    for y in 0..h {
        for x in 0..w {
            let nx = (x as f32 + 0.5 - cx) / cx.max(1.0);
            let ny = (y as f32 + 0.5 - cy) / cy.max(1.0);
            let sx = nx.abs().powf(1.0 + roundness);
            let sy = ny.abs().powf(1.0 + roundness);
            let distance = (sx * sx + sy * sy).sqrt() * std::f32::consts::FRAC_1_SQRT_2;
            let edge = smooth(midpoint - feather, midpoint + feather, distance).clamp(0.0, 1.0);
            let factor = (1.0 - amount * edge).clamp(0.0, 4.0);
            let pixel = image.get_pixel_mut(x, y);
            for channel in 0..3 {
                pixel[channel] = (f32::from(pixel[channel]) * factor)
                    .round()
                    .clamp(0.0, 255.0) as u8;
            }
        }
    }
}

fn lens_distort(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64, optics: bool) {
    let curvature = if optics {
        num(effect, &["field of view", "fov", "0001"], time_ms, 50.0) / 100.0
    } else {
        num(effect, &["curvature", "0001"], time_ms, 0.0) / 100.0
    };
    if curvature.abs() < 1e-6 {
        return;
    }
    let (cx_pct, cy_pct) = if optics {
        (50.0, 50.0)
    } else {
        (
            num(effect, &["center x", "0002"], time_ms, 50.0),
            num(effect, &["center y", "0003"], time_ms, 50.0),
        )
    };
    let chromatic = if optics {
        0.0
    } else {
        num(effect, &["chromatic aberration", "0004"], time_ms, 0.0) / 100.0
    };
    let original = image.clone();
    let (w, h) = image.dimensions();
    let cx = w as f64 * cx_pct / 100.0;
    let cy = h as f64 * cy_pct / 100.0;
    let max_r = (cx * cx + cy * cy).sqrt().max(1.0);
    let k = curvature * if optics { -0.6 } else { 0.6 };
    let sample_channel = |x: f64, y: f64, channel: usize| -> u8 {
        let p = sample_clamped(&original, x, y);
        p[channel]
    };
    for y in 0..h {
        for x in 0..w {
            let dx = x as f64 + 0.5 - cx;
            let dy = y as f64 + 0.5 - cy;
            let r = (dx * dx + dy * dy).sqrt() / max_r;
            let scale = 1.0 + k * r * r;
            if scale <= 0.01 {
                continue;
            }
            let sx = cx + dx * scale;
            let sy = cy + dy * scale;
            let pixel = image.get_pixel_mut(x, y);
            if chromatic.abs() < 1e-6 {
                let p = sample_clamped(&original, sx, sy);
                *pixel = p;
            } else {
                let shift = chromatic * r * 8.0;
                pixel[0] = sample_channel(sx + dx * shift / max_r, sy + dy * shift / max_r, 0);
                pixel[1] = sample_channel(sx, sy, 1);
                pixel[2] = sample_channel(sx - dx * shift / max_r, sy - dy * shift / max_r, 2);
                pixel[3] = sample_channel(sx, sy, 3);
            }
        }
    }
}

fn motion_tile(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let output_w = num(effect, &["output width", "0002"], time_ms, 0.0).round();
    let output_h = num(effect, &["output height", "0003"], time_ms, 0.0).round();
    let mirror = param_bool(effect, &["mirror edges"], time_ms, false);
    let (w, h) = image.dimensions();
    if output_w <= 0.0 && output_h <= 0.0 {
        return;
    }
    let tile_w = if output_w <= 0.0 {
        w as f64
    } else {
        w as f64 * output_w / w as f64
    };
    let tile_h = if output_h <= 0.0 {
        h as f64
    } else {
        h as f64 * output_h / h as f64
    };
    let target_w = if output_w <= 0.0 {
        w
    } else {
        output_w.max(1.0) as u32
    };
    let target_h = if output_h <= 0.0 {
        h
    } else {
        output_h.max(1.0) as u32
    };
    let original = image.clone();
    let mut out = RgbaImage::new(target_w, target_h);
    for y in 0..target_h {
        for x in 0..target_w {
            let u = (x as f64 / target_w as f64) * tile_w;
            let v = (y as f64 / target_h as f64) * tile_h;
            let pixel = if mirror {
                sample_mirrored(&original, u, v)
            } else {
                sample_clamped(&original, u, v)
            };
            out.put_pixel(x, y, pixel);
        }
    }
    *image = out;
    let _ = (h, w);
}

fn displace_noise_easy(
    image: &mut RgbaImage,
    effect: &AeEffect,
    time_ms: f64,
    label: &str,
    roughen: bool,
) {
    let amount = if roughen {
        num(
            effect,
            &["edge sharpness", "border", "amount"],
            time_ms,
            10.0,
        ) / 100.0
    } else {
        num(effect, &["amount", "displacement", "0001"], time_ms, 20.0) / 100.0
    };
    let size = num(effect, &["size", "scale", "0002"], time_ms, 40.0).max(2.0);
    let complexity = num(effect, &["complexity", "0003"], time_ms, 1.0).clamp(1.0, 5.0) as u32;
    let seed = num(effect, &["random seed", "seed", "0004"], time_ms, 1.0).round() as u32;
    let evolution = (num(effect, &["evolution", "offset"], time_ms, 0.0) / 100.0) as f32;
    let original = image.clone();
    let (w, h) = image.dimensions();
    for y in 0..h {
        for x in 0..w {
            let mut dx = 0.0f32;
            let mut dy = 0.0f32;
            let mut amp = 1.0f32;
            let mut norm = 0.0f32;
            let mut freq = 1.0 / size as f32;
            for octave in 0..complexity {
                let s = seed.wrapping_add(octave.wrapping_mul(97));
                let nx = x as f32 * freq + evolution * 13.0;
                let ny = y as f32 * freq - evolution * 7.0;
                let n1 = value_noise(s, nx, ny) - 0.5;
                let n2 = value_noise(s.wrapping_add(31), nx + 17.3, ny - 9.1) - 0.5;
                dx += n1 * amp;
                dy += n2 * amp;
                norm += amp;
                amp *= 0.5;
                freq *= 2.0;
            }
            let dx = dx / norm.max(1e-6) * amount as f32 * w as f32 * 0.5;
            let dy = dy / norm.max(1e-6) * amount as f32 * h as f32 * 0.5;
            let sx = x as f64 + dx as f64;
            let sy = y as f64 + dy as f64;
            let p = sample_clamped(&original, sx, sy);
            if roughen {
                // Roughen Edges also clips the border alpha by the displaced distance.
                let border = x < 2 || y < 2 || x + 2 >= w || y + 2 >= h;
                let target = image.get_pixel_mut(x, y);
                if border && (dx.abs() + dy.abs()) > 0.5 {
                    *target = Rgba([p[0], p[1], p[2], 0]);
                } else {
                    *target = p;
                }
            } else {
                image.put_pixel(x, y, p);
            }
        }
    }
    let _ = label;
}

fn choke_matte(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64, soft: bool) {
    let radius = if soft {
        num(effect, &["choke matte", "choke", "0001"], time_ms, -10.0)
    } else {
        num(effect, &["choke matte", "choke", "0001"], time_ms, -1.0)
    };
    let amount = if soft {
        num(effect, &["softness", "0002"], time_ms, 0.0).abs()
    } else {
        radius.abs()
    };
    let amount = if amount >= 1.0 {
        amount
    } else {
        num(effect, &["choke matte", "choke", "0001"], time_ms, 10.0).abs()
    };
    let delta = if radius < 0.0 { -1.0 } else { 1.0 } * amount.min(80.0);
    let original = image.clone();
    let (w, h) = image.dimensions();
    for y in 0..h {
        for x in 0..w {
            let mut sum = 0.0f64;
            let mut count = 0.0f64;
            let reach = 2;
            for oy in -reach..=reach {
                for ox in -reach..=reach {
                    let px = (x as i32 + ox).clamp(0, w as i32 - 1) as u32;
                    let py = (y as i32 + oy).clamp(0, h as i32 - 1) as u32;
                    sum += f64::from(original.get_pixel(px, py)[3]);
                    count += 1.0;
                }
            }
            let alpha = sum / count;
            let adjusted = (alpha + delta * 2.55).clamp(0.0, 255.0);
            let mut pixel = *original.get_pixel(x, y);
            pixel[3] = adjusted.round() as u8;
            image.put_pixel(x, y, pixel);
        }
    }
}

fn rgb_to_hsl(r: f64, g: f64, b: f64) -> [f64; 3] {
    let max = r.max(g).max(b);
    let min = r.min(g).min(b);
    let l = (max + min) / 2.0;
    if (max - min).abs() < 1e-9 {
        return [0.0, 0.0, l];
    }
    let d = max - min;
    let s = if l > 0.5 {
        d / (2.0 - max - min)
    } else {
        d / (max + min)
    };
    let mut h = if (max - r).abs() < 1e-9 {
        (g - b) / d + if g < b { 6.0 } else { 0.0 }
    } else if (max - g).abs() < 1e-9 {
        (b - r) / d + 2.0
    } else {
        (r - g) / d + 4.0
    };
    h /= 6.0;
    [h, s, l]
}

fn leave_color(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let key = color3(
        effect,
        &["color to leave", "color"],
        time_ms,
        [1.0, 0.0, 0.0],
    );
    let amount = num(effect, &["amount to decolor", "amount"], time_ms, 100.0) / 100.0;
    let tolerance = num(effect, &["tolerance"], time_ms, 10.0) / 100.0;
    let [kh, _, _] = rgb_to_hsl(key[0], key[1], key[2]);
    for pixel in image.pixels_mut() {
        let [r, g, b] = [
            f64::from(pixel[0]) / 255.0,
            f64::from(pixel[1]) / 255.0,
            f64::from(pixel[2]) / 255.0,
        ];
        let [h, s, l] = rgb_to_hsl(r, g, b);
        let mut diff = (h - kh).abs();
        if diff > 0.5 {
            diff = 1.0 - diff;
        }
        let keep = if diff <= tolerance {
            1.0
        } else {
            (1.0 - (diff - tolerance) / (0.25 + tolerance).max(1e-6)).clamp(0.0, 1.0)
        };
        let decolor = amount * (1.0 - keep);
        let luma = 0.2126 * r + 0.7152 * g + 0.0722 * b;
        let out = [
            r + (luma - r) * decolor,
            g + (luma - g) * decolor,
            b + (luma - b) * decolor,
        ];
        for channel in 0..3 {
            pixel[channel] = (out[channel].clamp(0.0, 1.0) * 255.0).round() as u8;
        }
        let _ = s;
        let _ = l;
    }
}

fn change_to_color(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let from = color3(effect, &["change to", "to color"], time_ms, [1.0, 0.0, 0.0]);
    let to = color3(
        effect,
        &["change from", "from color"],
        time_ms,
        [0.0, 0.0, 1.0],
    );
    let tolerance = num(effect, &["tolerance", "change"], time_ms, 10.0) / 100.0;
    let softness = num(effect, &["softness"], time_ms, 5.0) / 100.0;
    for pixel in image.pixels_mut() {
        let p = [
            f64::from(pixel[0]) / 255.0,
            f64::from(pixel[1]) / 255.0,
            f64::from(pixel[2]) / 255.0,
        ];
        let distance =
            ((p[0] - from[0]).powi(2) + (p[1] - from[1]).powi(2) + (p[2] - from[2]).powi(2)).sqrt()
                / 1.732;
        let alpha = if distance <= tolerance {
            1.0
        } else {
            1.0 - ((distance - tolerance) / softness.max(0.001)).clamp(0.0, 1.0)
        };
        if alpha > 0.0 {
            let [r, g, b] = [
                p[0] + (to[0] - p[0]) * alpha,
                p[1] + (to[1] - p[1]) * alpha,
                p[2] + (to[2] - p[2]) * alpha,
            ];
            for (channel, value) in [r, g, b].iter().enumerate() {
                pixel[channel] = (value.clamp(0.0, 1.0) * 255.0).round() as u8;
            }
        }
    }
}

fn color_balance(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let num3 = |hints: &[&str]| -> [f64; 3] {
        [
            num(effect, &[hints[0], hints[1]], time_ms, 0.0) / 100.0,
            num(effect, &[hints[2], hints[3]], time_ms, 0.0) / 100.0,
            num(effect, &[hints[4], hints[5]], time_ms, 0.0) / 100.0,
        ]
    };
    let shadows = num3(&[
        "shadow red",
        "shadow red balance",
        "shadow green",
        "shadow green balance",
        "shadow blue",
        "shadow blue balance",
    ]);
    let midtones = num3(&[
        "midtones red",
        "midtone red balance",
        "midtones green",
        "midtone green balance",
        "midtones blue",
        "midtone blue balance",
    ]);
    let highlights = num3(&[
        "highlights red",
        "highlight red balance",
        "highlights green",
        "highlight green balance",
        "highlights blue",
        "highlight blue balance",
    ]);
    let preserve = param_bool(effect, &["preserve luminosity"], time_ms, false);
    for pixel in image.pixels_mut() {
        let p = [
            f64::from(pixel[0]) / 255.0,
            f64::from(pixel[1]) / 255.0,
            f64::from(pixel[2]) / 255.0,
        ];
        let luma = 0.2126 * p[0] + 0.7152 * p[1] + 0.0722 * p[2];
        let shadow_w = (1.0 - luma * 2.0).clamp(0.0, 1.0);
        let highlight_w = ((luma - 0.5) * 2.0).clamp(0.0, 1.0);
        let mid_w = (1.0 - shadow_w - highlight_w).clamp(0.0, 1.0);
        let mut out = [0.0; 3];
        for channel in 0..3 {
            out[channel] = p[channel]
                + shadows[channel] * shadow_w * 0.5
                + midtones[channel] * mid_w * 0.5
                + highlights[channel] * highlight_w * 0.5;
        }
        if preserve {
            let new_luma = 0.2126 * out[0] + 0.7152 * out[1] + 0.0722 * out[2];
            let shift = luma - new_luma;
            for value in &mut out {
                *value += shift;
            }
        }
        for channel in 0..3 {
            pixel[channel] = (out[channel].clamp(0.0, 1.0) * 255.0).round() as u8;
        }
    }
}

fn selective_color(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let ranges: [(&str, f64, f64); 6] = [
        ("reds", -30.0, 30.0),
        ("yellows", 30.0, 90.0),
        ("greens", 90.0, 150.0),
        ("cyans", 150.0, 210.0),
        ("blues", 210.0, 270.0),
        ("magentas", 270.0, 330.0),
    ];
    let deltas: Vec<([f64; 4], f64, f64)> = ranges
        .iter()
        .map(|(name, start, end)| {
            let c = num(effect, &[&format!("{name} cyan"), "cyan"], time_ms, 0.0) / 100.0;
            let m = num(
                effect,
                &[&format!("{name} magenta"), "magenta"],
                time_ms,
                0.0,
            ) / 100.0;
            let y = num(effect, &[name, &format!("{name} yellow")], time_ms, 0.0) / 100.0;
            let k = num(effect, &[name, &format!("{name} black")], time_ms, 0.0) / 100.0;
            ([c, m, y, k], *start, *end)
        })
        .collect();
    for pixel in image.pixels_mut() {
        let [r, g, b] = [
            f64::from(pixel[0]) / 255.0,
            f64::from(pixel[1]) / 255.0,
            f64::from(pixel[2]) / 255.0,
        ];
        let [h, _, _] = rgb_to_hsl(r, g, b);
        let hue = h * 360.0;
        let mut delta = [0.0; 4];
        for (d, start, end) in &deltas {
            let mid = (start + end) / 2.0;
            let width = (end - start) / 2.0;
            let mut distance = (hue - mid).abs();
            if distance > 180.0 {
                distance = 360.0 - distance;
            }
            let weight = (1.0 - (distance / width).clamp(0.0, 1.0)).clamp(0.0, 1.0);
            for k in 0..4 {
                delta[k] += d[k] * weight;
            }
        }
        let max = r.max(g).max(b);
        let kk = 1.0 - max;
        let denom = (1.0 - kk).max(1e-6);
        let mut c = (1.0 - r - kk) / denom;
        let mut m = (1.0 - g - kk) / denom;
        let mut y = (1.0 - b - kk) / denom;
        let mut k = kk;
        c = (c + delta[0] * 0.5).clamp(0.0, 1.0);
        m = (m + delta[1] * 0.5).clamp(0.0, 1.0);
        y = (y + delta[2] * 0.5).clamp(0.0, 1.0);
        k = (k + delta[3] * 0.5).clamp(0.0, 1.0);
        let out = [
            (1.0 - c) * (1.0 - k),
            (1.0 - m) * (1.0 - k),
            (1.0 - y) * (1.0 - k),
        ];
        for channel in 0..3 {
            pixel[channel] = (out[channel].clamp(0.0, 1.0) * 255.0).round() as u8;
        }
    }
}

/// Apply one of the plate/color/matte effect families.
pub(crate) fn apply_plate_cpu(
    image: &mut RgbaImage,
    effect: &AeEffect,
    label: &str,
    time_ms: f64,
) -> bool {
    if label.contains("vignette") {
        apply_vignette(image, effect, time_ms);
    } else if label.contains("optics compensation") || label.contains("opticscompensation") {
        lens_distort(image, effect, time_ms, true);
    } else if label.contains("lens correction") || label.contains("lenscorrection") {
        lens_distort(image, effect, time_ms, false);
    } else if label.contains("motion tile") || label.contains("motiontile") {
        motion_tile(image, effect, time_ms);
    } else if label.contains("turbulent displace") || label.contains("turbulentdisplace") {
        displace_noise_easy(image, effect, time_ms, label, false);
    } else if label.contains("roughen edges") || label.contains("roughenedges") {
        displace_noise_easy(image, effect, time_ms, label, true);
    } else if label.contains("matte choker") {
        choke_matte(image, effect, time_ms, true);
    } else if label.contains("simple choker") || label.contains("choker") {
        choke_matte(image, effect, time_ms, false);
    } else if label.contains("leave color") || label.contains("leavecolor") {
        leave_color(image, effect, time_ms);
    } else if label.contains("change to color") || label.contains("changetocolor") {
        change_to_color(image, effect, time_ms);
    } else if label.contains("color balance") || label.contains("colorbalance") {
        if label.contains("hls") {
            return false;
        }
        color_balance(image, effect, time_ms);
    } else if label.contains("selective color") || label.contains("selectivecolor") {
        selective_color(image, effect, time_ms);
    } else {
        return false;
    }
    true
}
