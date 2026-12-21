//! CPU and GPU-parameter implementation of After Effects' Lumetri Color
//! (`ADBE Lumetri`, EffectCraft `ec.color.lumetri`): basic correction,
//! creative looks, curves, colour wheels, HSL secondary-lite and vignette.

use image::{Rgba, RgbaImage};
use osb_api::after_effects::AeEffect;

use super::effects::{find_param, param_bool, param_color, param_number};

const LOOKS: [&str; 8] = [
    "None",
    "Custom",
    "EC Warm Film",
    "EC Cool Night",
    "EC Bleach Bypass",
    "EC Teal & Orange",
    "EC Faded Matte",
    "EC Monochrome",
];

fn value_string(effect: &AeEffect, hints: &[&str], time_ms: f64) -> Option<String> {
    let value = find_param(effect, hints, None, time_ms)?;
    match value {
        serde_json::Value::String(text) => Some(text),
        serde_json::Value::Number(number) => Some(number.to_string()),
        _ => None,
    }
}

fn param_enum(effect: &AeEffect, hints: &[&str], time_ms: f64, default: u32) -> u32 {
    let Some(value) = find_param(effect, hints, None, time_ms) else {
        return default;
    };
    match value {
        serde_json::Value::Number(number) => {
            number.as_f64().unwrap_or(default as f64).round() as u32
        }
        serde_json::Value::String(text) => LOOKS
            .iter()
            .position(|look| look.eq_ignore_ascii_case(text.trim()))
            .map(|index| index as u32)
            .unwrap_or_else(|| text.trim().parse::<u32>().unwrap_or(default)),
        _ => default,
    }
}

fn tint_offset(color: [f64; 4]) -> [f32; 3] {
    let [r, g, b] = [color[0], color[1], color[2]];
    // AE color wheels/tints are normally neutral grey (0.5); treat 0..255 too.
    let scale = if r > 1.0001 || g > 1.0001 || b > 1.0001 {
        1.0 / 255.0
    } else {
        1.0
    };
    let (r, g, b) = ((r * scale) as f32, (g * scale) as f32, (b * scale) as f32);
    let l = (r + g + b) / 3.0;
    [r - l, g - l, b - l]
}

fn wheel_color(effect: &AeEffect, keys: &[&str], time_ms: f64) -> [f32; 3] {
    let color = param_color(effect, keys, time_ms, [0.5, 0.5, 0.5, 1.0]);
    tint_offset(color)
}

fn parse_points(text: &str) -> Vec<(f32, f32)> {
    let mut points: Vec<(f32, f32)> = text
        .split(|ch: char| ch.is_whitespace() || ch == ';')
        .filter_map(|token| {
            let (x, y) = token.split_once(',')?;
            let x = x.trim().parse::<f32>().ok()?;
            let y = y.trim().parse::<f32>().ok()?;
            (x.is_finite() && y.is_finite()).then_some((x, y))
        })
        .collect();
    points.sort_by(|a, b| a.0.total_cmp(&b.0));
    points.dedup_by(|a, b| (a.0 - b.0).abs() < 1e-5);
    points
}

fn curve_lut(text: Option<&str>) -> Option<Vec<f32>> {
    let points = parse_points(text.unwrap_or_default());
    if points.len() < 2 || points.iter().all(|(x, y)| (x - y).abs() < 1e-5) {
        return None;
    }
    let mut lut = Vec::with_capacity(256);
    for index in 0..256 {
        let x = index as f32 / 255.0;
        let y = if x <= points[0].0 {
            points[0].1
        } else if x >= points[points.len() - 1].0 {
            points[points.len() - 1].1
        } else {
            points
                .windows(2)
                .find(|pair| x <= pair[1].0)
                .map(|pair| {
                    let span = (pair[1].0 - pair[0].0).max(1e-6);
                    let t = ((x - pair[0].0) / span).clamp(0.0, 1.0);
                    // Smoothstep keeps the curve monotone between control points.
                    let t = t * t * (3.0 - 2.0 * t);
                    pair[0].1 + (pair[1].1 - pair[0].1) * t
                })
                .unwrap_or(points[points.len() - 1].1)
        };
        lut.push(y.clamp(0.0, 1.0));
    }
    Some(lut)
}

fn sample_lut(lut: &[f32], value: f32) -> f32 {
    let x = value.clamp(0.0, 1.0) * 255.0;
    let i0 = x.floor() as usize;
    let i1 = (i0 + 1).min(lut.len().saturating_sub(1));
    let t = x - i0 as f32;
    lut[i0] + (lut[i1] - lut[i0]) * t
}

fn luma(c: [f32; 3]) -> f32 {
    0.2126 * c[0] + 0.7152 * c[1] + 0.0722 * c[2]
}

fn smoothstep(a: f32, b: f32, x: f32) -> f32 {
    let t = ((x - a) / (b - a).max(1e-6)).clamp(0.0, 1.0);
    t * t * (3.0 - 2.0 * t)
}

fn tone_curve(x: f32, s: f32, m: f32, h: f32) -> f32 {
    if s == 0.0 && m == 0.0 && h == 0.0 {
        return x;
    }
    let t = x.clamp(0.0, 1.0);
    let bump = |center: f32| {
        let d = (t - center) / 0.25;
        (1.0 - d * d).max(0.0).powi(2)
    };
    x + 0.25 * (s * bump(0.25) + m * bump(0.5) + h * bump(0.75))
}

fn rgb_to_hsl(c: [f32; 3]) -> [f32; 3] {
    let [r, g, b] = c;
    let max = r.max(g).max(b);
    let min = r.min(g).min(b);
    let l = (max + min) / 2.0;
    if (max - min).abs() < 1e-7 {
        return [0.0, 0.0, l];
    }
    let d = max - min;
    let s = if l > 0.5 {
        d / (2.0 - max - min)
    } else {
        d / (max + min)
    };
    let h = if max == r {
        ((g - b) / d + if g < b { 6.0 } else { 0.0 }) / 6.0
    } else if max == g {
        ((b - r) / d + 2.0) / 6.0
    } else {
        ((r - g) / d + 4.0) / 6.0
    };
    [h, s, l]
}

/// Parsed Lumetri settings (shared by the CPU renderer and GPU pass).
#[derive(Debug, Clone)]
pub struct LumetriSettings {
    pub hdr: bool,
    pub hdr_white: f32,
    pub hdr_specular: f32,
    pub temperature: f32,
    pub tint: f32,
    pub exposure: f32,
    pub contrast: f32,
    pub highlights: f32,
    pub shadows: f32,
    pub whites: f32,
    pub blacks: f32,
    pub saturation: f32,
    pub look: u32,
    pub look_intensity: f32,
    pub faded_film: f32,
    pub vibrance: f32,
    pub creative_saturation: f32,
    pub shadow_tint: [f32; 3],
    pub highlight_tint: [f32; 3],
    pub tint_balance: f32,
    pub tone_curves: [[f32; 3]; 4],
    pub rgb_curves: [Option<Vec<f32>>; 4],
    pub shadows_wheel: [f32; 3],
    pub midtones_wheel: [f32; 3],
    pub highlights_wheel: [f32; 3],
    pub vignette_amount: f32,
    pub vignette_midpoint: f32,
    pub vignette_roundness: f32,
    pub vignette_feather: f32,
    pub sharpen: f32,
    pub secondary_key: Option<[f32; 3]>,
    pub secondary_saturation: f32,
    pub secondary_temperature: f32,
    pub secondary_contrast: f32,
}

impl LumetriSettings {
    pub fn parse(effect: &AeEffect, time_ms: f64) -> Self {
        let num =
            |hints: &[&str], default: f64| param_number(effect, hints, None, time_ms, default);
        let hdr = param_bool(effect, &["highdynamicrange", "0062"], time_ms, false);
        let saturation = num(
            &["basicsaturation", "basiccorrection/saturation", "0020"],
            100.0,
        ) / 100.0;
        let creative_sat = num(
            &[
                "creativesaturation",
                "creative/adjustments/creativesaturation",
                "0031",
            ],
            100.0,
        ) / 100.0;
        let look_intensity =
            num(&["lookintensity", "creative/lookintensity", "0026"], 100.0) / 100.0;
        let mut rgb_curves: [Option<Vec<f32>>; 4] = [None, None, None, None];
        for (index, (key, hints)) in [
            (
                "master",
                &["rgbcurves/master", "mastercurve", "rgbcurve"][..],
            ),
            ("red", &["rgbcurves/red", "redcurve"][..]),
            ("green", &["rgbcurves/green", "greencurve"][..]),
            ("blue", &["rgbcurves/blue", "bluecurve"][..]),
        ]
        .into_iter()
        .enumerate()
        {
            let _ = key;
            let text = value_string(effect, hints, time_ms);
            rgb_curves[index] = text.as_deref().and_then(|text| curve_lut(Some(text)));
        }
        let mut tone_curves = [[0.0f32; 3]; 4];
        for (index, prefix) in ["curvemaster", "curvered", "curvegreen", "curveblue"]
            .into_iter()
            .enumerate()
        {
            let read = |part: &str, suffix: &str| {
                let hints = [
                    format!("{prefix}{part}"),
                    format!("curves/{prefix}{part}"),
                    suffix.to_string(),
                ];
                let refs: Vec<&str> = hints.iter().map(String::as_str).collect();
                num(&refs, 0.0) as f32 / 100.0
            };
            let (shadow_suffix, mid_suffix, high_suffix) = match index {
                0 => ("0034", "0035", "0036"),
                1 => ("0037", "0038", "0039"),
                2 => ("0040", "0041", "0042"),
                _ => ("0043", "0044", "0045"),
            };
            tone_curves[index] = [
                read("shadows", shadow_suffix),
                read("midtones", mid_suffix),
                read("highlights", high_suffix),
            ];
        }
        let hs = num(
            &[
                "secondary_temperature",
                "hslsecondary/correction/temperature",
                "0086",
            ],
            0.0,
        ) / 100.0;
        let secondary_contrast = num(&["hslsecondary/correction/contrast", "0088"], 0.0) / 100.0;
        let secondary_saturation =
            num(&["hslsecondary/correction/saturation", "0090"], 100.0) / 100.0;
        let show_mask = param_bool(
            effect,
            &["hslsecondary/key/showmask", "0074"],
            time_ms,
            false,
        );
        let secondary_active = show_mask
            || hs.abs() > 1e-6
            || secondary_contrast.abs() > 1e-6
            || (secondary_saturation - 1.0).abs() > 1e-6;
        let secondary_key = secondary_active.then(|| {
            let hue = num(&["huecenter", "hue center"], 0.0) as f32;
            let range = num(&["huerange", "hue range"], 180.0) as f32;
            let soft = num(&["huesoftness", "hue softness"], 0.0) as f32;
            [hue, range, soft]
        });
        LumetriSettings {
            hdr,
            hdr_white: (num(&["hdrwhite", "0063"], 100.0) / 100.0).max(0.01) as f32,
            hdr_specular: num(&["hdrspecular", "0064"], 0.0) as f32 / 100.0,
            temperature: num(&["temperature", "whitebalance/temperature", "0007"], 0.0) as f32
                / 100.0,
            tint: num(&["tint", "whitebalance/tint", "0008"], 0.0) as f32 / 100.0,
            exposure: 2.0_f32.powf(num(&["exposure", "tone/exposure", "0011"], 0.0) as f32),
            contrast: num(&["contrast", "tone/contrast", "0012"], 0.0) as f32 / 100.0,
            highlights: num(&["highlights", "tone/highlights", "0013"], 0.0) as f32 / 100.0,
            shadows: num(&["shadows", "tone/shadows", "0014"], 0.0) as f32 / 100.0,
            whites: num(&["whites", "tone/whites", "0015"], 0.0) as f32 / 100.0,
            blacks: num(&["blacks", "tone/blacks", "0016"], 0.0) as f32 / 100.0,
            saturation: saturation as f32,
            look: param_enum(
                effect,
                &["creative/look", "look", "0025", "0128"],
                time_ms,
                0,
            ),
            look_intensity: look_intensity as f32,
            faded_film: num(&["fadedfilm", "0028"], 0.0) as f32 / 100.0,
            vibrance: num(&["vibrance", "0030"], 0.0) as f32 / 100.0,
            creative_saturation: creative_sat as f32,
            shadow_tint: wheel_color(
                effect,
                &["shadowtint", "creative/adjustments/shadowtint"],
                time_ms,
            ),
            highlight_tint: wheel_color(
                effect,
                &["highlighttint", "creative/adjustments/highlighttint"],
                time_ms,
            ),
            tint_balance: num(&["tintbalance", "0033"], 0.0) as f32 / 100.0,
            tone_curves,
            rgb_curves,
            shadows_wheel: wheel_color(
                effect,
                &["shadowswheel", "colorwheels/shadows", "0047"],
                time_ms,
            ),
            midtones_wheel: wheel_color(
                effect,
                &["midtoneswheel", "colorwheels/midtones"],
                time_ms,
            ),
            highlights_wheel: wheel_color(
                effect,
                &["highlightswheel", "colorwheels/highlights"],
                time_ms,
            ),
            vignette_amount: num(&["vignetteamount", "vignette", "0051"], 0.0) as f32,
            vignette_midpoint: num(&["vignettemidpoint", "0052"], 50.0) as f32 / 100.0,
            vignette_roundness: num(&["vignetteroundness", "0053"], 0.0) as f32 / 100.0,
            vignette_feather: num(&["vignettefeather", "0054"], 50.0) as f32 / 100.0,
            sharpen: num(
                &["creative/adjustments/sharpen", "sharpenamount", "0029"],
                0.0,
            ) as f32
                / 100.0,
            secondary_key,
            secondary_saturation: secondary_saturation as f32,
            secondary_temperature: hs as f32,
            secondary_contrast: secondary_contrast as f32,
        }
    }

    fn grade(&self, mut c: [f32; 3]) -> [f32; 3] {
        if self.hdr_white != 1.0 {
            c = c.map(|v| v / self.hdr_white);
        }
        if self.temperature != 0.0 || self.tint != 0.0 {
            c = [
                c[0] * (1.0 + 0.25 * self.temperature),
                c[1] * (1.0 - 0.25 * self.tint),
                c[2] * (1.0 - 0.25 * self.temperature),
            ];
        }
        if (self.exposure - 1.0).abs() > 1e-6 {
            c = c.map(|v| v * self.exposure);
        }
        if self.contrast != 0.0 {
            c = c.map(|v| 0.5 + (v - 0.5) * (1.0 + self.contrast));
        }
        if self.highlights != 0.0 || self.shadows != 0.0 || self.whites != 0.0 || self.blacks != 0.0
        {
            let l = luma(c).clamp(0.0, 1.0);
            let d = 0.25 * self.highlights * smoothstep(0.5, 1.0, l)
                + 0.25 * self.shadows * (1.0 - smoothstep(0.0, 0.5, l))
                + 0.2 * self.whites * l * l
                + 0.2 * self.blacks * (1.0 - l) * (1.0 - l);
            c = c.map(|v| v + d);
        }
        if self.hdr_specular != 0.0 {
            let k = (1.0 + self.hdr_specular).max(0.0);
            c = c.map(|v| if v > 1.0 { 1.0 + (v - 1.0) * k } else { v });
        }
        if self.hdr_white != 1.0 {
            c = c.map(|v| v * self.hdr_white);
        }
        let l = luma(c);
        if (self.saturation - 1.0).abs() > 1e-6 {
            c = c.map(|v| l + (v - l) * self.saturation);
        }
        let has_look = self.look >= 2;
        if self.look_intensity > 0.0
            && (has_look
                || self.faded_film != 0.0
                || self.vibrance != 0.0
                || (self.creative_saturation - 1.0).abs() > 1e-6
                || self.shadow_tint != [0.0; 3]
                || self.highlight_tint != [0.0; 3])
        {
            let mut d = look_color(self.look, c);
            if self.faded_film != 0.0 {
                d = d.map(|v| v * (1.0 - 0.25 * self.faded_film) + 0.12 * self.faded_film);
            }
            let l = luma(d);
            if self.vibrance != 0.0 {
                let mx = d[0].max(d[1]).max(d[2]);
                let mn = d[0].min(d[1]).min(d[2]);
                let s = if mx > 1e-6 { (mx - mn) / mx } else { 0.0 };
                let k = 1.0 + self.vibrance * (1.0 - s.clamp(0.0, 1.0));
                d = d.map(|v| l + (v - l) * k);
            }
            if (self.creative_saturation - 1.0).abs() > 1e-6 {
                d = d.map(|v| l + (v - l) * self.creative_saturation);
            }
            let pivot = (0.5 + 0.25 * self.tint_balance).clamp(0.05, 0.95);
            let lt = l.clamp(0.0, 1.0);
            let ws = 1.0 - smoothstep(0.0, pivot, lt);
            let wh = smoothstep(pivot, 1.0, lt);
            for k in 0..3 {
                d[k] += 0.5 * (self.shadow_tint[k] * ws + self.highlight_tint[k] * wh);
            }
            c = [
                c[0] + (d[0] - c[0]) * self.look_intensity,
                c[1] + (d[1] - c[1]) * self.look_intensity,
                c[2] + (d[2] - c[2]) * self.look_intensity,
            ];
        }
        let curves = self.tone_curves;
        c[0] = tone_curve(c[0], curves[0][0], curves[0][1], curves[0][2]);
        c[1] = tone_curve(c[1], curves[0][0], curves[0][1], curves[0][2]);
        c[2] = tone_curve(c[2], curves[0][0], curves[0][1], curves[0][2]);
        for channel in 0..3 {
            let tone = curves[channel + 1];
            c[channel] = tone_curve(c[channel], tone[0], tone[1], tone[2]);
        }
        if let Some(master) = &self.rgb_curves[0] {
            c = c.map(|v| sample_lut(master, v));
        }
        for channel in 0..3 {
            if let Some(lut) = &self.rgb_curves[channel + 1] {
                c[channel] = sample_lut(lut, c[channel]);
            }
        }
        if self.shadows_wheel != [0.0; 3]
            || self.midtones_wheel != [0.0; 3]
            || self.highlights_wheel != [0.0; 3]
        {
            let lt = luma(c).clamp(0.0, 1.0);
            let ws = 1.0 - smoothstep(0.0, 0.5, lt);
            let wh = smoothstep(0.5, 1.0, lt);
            let wm = 1.0 - ws - wh;
            for k in 0..3 {
                c[k] += 0.5
                    * (self.shadows_wheel[k] * ws
                        + self.midtones_wheel[k] * wm
                        + self.highlights_wheel[k] * wh);
            }
        }
        if let Some([center, range, soft]) = self.secondary_key {
            let hsl = rgb_to_hsl(c.map(|v| v.clamp(0.0, 1.0)));
            let distance = ((hsl[0] * 360.0 - center).rem_euclid(360.0))
                .min((center - hsl[0] * 360.0).rem_euclid(360.0));
            let weight = if distance <= range {
                1.0
            } else if soft > 0.0 {
                (1.0 - (distance - range) / soft).max(0.0)
            } else {
                0.0
            };
            if weight > 0.0 {
                let mut d = c;
                if self.secondary_temperature.abs() > 1e-6 {
                    d[0] *= 1.0 + 0.25 * self.secondary_temperature;
                    d[2] *= 1.0 - 0.25 * self.secondary_temperature;
                }
                if self.secondary_contrast.abs() > 1e-6 {
                    d = d.map(|v| 0.5 + (v - 0.5) * (1.0 + self.secondary_contrast));
                }
                let l = luma(d);
                d = d.map(|v| l + (v - l) * self.secondary_saturation);
                c = [
                    c[0] + (d[0] - c[0]) * weight,
                    c[1] + (d[1] - c[1]) * weight,
                    c[2] + (d[2] - c[2]) * weight,
                ];
            }
        }
        c.map(|v| v.max(0.0))
    }
}

fn look_color(look: u32, c: [f32; 3]) -> [f32; 3] {
    let l = luma(c);
    match look {
        2 => [c[0] * 1.06 + 0.015, c[1] * 1.01 + 0.01, c[2] * 0.88],
        3 => {
            let s = 0.92;
            [c[0] * 0.82 * s, c[1] * 0.92 * s, (c[2] * 1.08 + 0.02) * s]
        }
        4 => {
            let d = c.map(|v| l + (v - l) * 0.45);
            d.map(|v| {
                let o = if l < 0.5 {
                    2.0 * v * l
                } else {
                    1.0 - 2.0 * (1.0 - v) * (1.0 - l)
                };
                v * 0.5 + o * 0.5
            })
        }
        5 => {
            let t = (l - 0.5).clamp(-0.5, 0.5);
            [c[0] + 0.18 * t, c[1] + 0.03 * t, c[2] - 0.16 * t]
        }
        6 => c.map(|v| 0.08 + v * 0.84).map(|v| l + (v - l) * 0.8),
        7 => [l; 3],
        _ => c,
    }
}

/// Apply Lumetri Color to a rendered RGBA image on the CPU.
pub fn apply_cpu(image: &mut RgbaImage, settings: &LumetriSettings) {
    let (width, height) = image.dimensions();
    let center_x = width as f32 * 0.5;
    let center_y = height as f32 * 0.5;
    let original = image.clone();
    for (x, y, pixel) in image.enumerate_pixels_mut() {
        let alpha = f32::from(pixel[3]) / 255.0;
        if alpha <= 0.0 {
            continue;
        }
        let mut c = [
            f32::from(pixel[0]) / 255.0,
            f32::from(pixel[1]) / 255.0,
            f32::from(pixel[2]) / 255.0,
        ];
        c = settings.grade(c);
        if settings.vignette_amount != 0.0 {
            let nx = (x as f32 + 0.5 - center_x) / center_x.max(1.0);
            let ny = (y as f32 + 0.5 - center_y) / center_y.max(1.0);
            let aspect = width as f32 / height.max(1) as f32;
            let (nx, ny) = if settings.vignette_roundness > 0.0 {
                (
                    nx * 1.0_f32.max(aspect) * settings.vignette_roundness
                        + nx * (1.0 - settings.vignette_roundness),
                    ny * (1.0 / aspect).max(1.0) * settings.vignette_roundness
                        + ny * (1.0 - settings.vignette_roundness),
                )
            } else {
                (nx, ny)
            };
            let pw = 2.0 + (-settings.vignette_roundness).max(0.0) * 6.0;
            let r =
                (nx.abs().powf(pw) + ny.abs().powf(pw)).powf(1.0 / pw) / std::f32::consts::SQRT_2;
            let start = settings.vignette_midpoint * 0.9;
            let band = smoothstep(
                start,
                start + 0.05 + settings.vignette_feather * (1.05 - start),
                r,
            );
            if settings.vignette_amount < 0.0 {
                let k = (1.0 + settings.vignette_amount * 0.2 * band).max(0.0);
                c = c.map(|v| v * k);
            } else {
                let k = (settings.vignette_amount * 0.2 * band).min(1.0);
                c = c.map(|v| v + (1.0 - v) * k);
            }
        }
        *pixel = Rgba([
            (c[0].clamp(0.0, 1.0) * 255.0).round() as u8,
            (c[1].clamp(0.0, 1.0) * 255.0).round() as u8,
            (c[2].clamp(0.0, 1.0) * 255.0).round() as u8,
            pixel[3],
        ]);
    }
    if settings.sharpen.abs() > 1e-6 {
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
                    let avg = sum[k] as f32 / 4.0;
                    let delta = (f32::from(center[k]) - avg) * settings.sharpen * 2.0;
                    target[k] = (f32::from(target[k]) + delta).round().clamp(0.0, 255.0) as u8;
                }
            }
        }
    }
}

/// Convert parsed Lumetri settings into a GPU pass.
pub fn gpu_pass(settings: &LumetriSettings) -> osb_gpu::GpuPass {
    let curves = if settings.rgb_curves.iter().any(Option::is_some) {
        let mut table = Vec::with_capacity(1024);
        for curve in &settings.rgb_curves {
            if let Some(lut) = curve {
                table.extend_from_slice(lut);
            } else {
                table.extend((0..256).map(|i| i as f32 / 255.0));
            }
        }
        Some(table)
    } else {
        None
    };
    osb_gpu::passes::LumetriPass {
        hdr: settings.hdr,
        hdr_white: settings.hdr_white,
        hdr_specular: settings.hdr_specular,
        temperature: settings.temperature,
        tint: settings.tint,
        exposure: settings.exposure,
        contrast: settings.contrast,
        highlights: settings.highlights,
        shadows: settings.shadows,
        whites: settings.whites,
        blacks: settings.blacks,
        saturation: settings.saturation,
        look: settings.look,
        look_intensity: settings.look_intensity,
        faded_film: settings.faded_film,
        vibrance: settings.vibrance,
        creative_saturation: settings.creative_saturation,
        tint_balance: settings.tint_balance,
        shadow_tint: settings.shadow_tint,
        highlight_tint: settings.highlight_tint,
        shadows_wheel: settings.shadows_wheel,
        midtones_wheel: settings.midtones_wheel,
        highlights_wheel: settings.highlights_wheel,
        vignette_amount: settings.vignette_amount,
        vignette_midpoint: settings.vignette_midpoint,
        vignette_roundness: settings.vignette_roundness,
        vignette_feather: settings.vignette_feather,
        curves,
    }
    .into_pass()
}
