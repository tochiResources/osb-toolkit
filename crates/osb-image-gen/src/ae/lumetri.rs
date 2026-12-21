//! CPU and GPU-parameter implementation of After Effects' Lumetri Color
//! (`ADBE Lumetri`, EffectCraft `ec.color.lumetri`): basic correction,
//! creative looks, curves, colour wheels, full HSL secondary/masks and vignette.

use osb_api::after_effects::AeEffect;

use super::effects::number_of;
use super::lumetri_parse::{curve_lut, parse_color, scoped_value, tint_offset};
use super::lumetri_secondary::{luma, SecondarySettings};

pub use super::lumetri_apply::{apply_cpu, gpu_pass};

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

fn sample_lut(lut: &[f32], value: f32) -> f32 {
    let x = value.clamp(0.0, 1.0) * 255.0;
    let i0 = x.floor() as usize;
    let i1 = (i0 + 1).min(lut.len().saturating_sub(1));
    let t = x - i0 as f32;
    lut[i0] + (lut[i1] - lut[i0]) * t
}

pub(super) fn smoothstep(a: f32, b: f32, x: f32) -> f32 {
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
    pub(crate) secondary: SecondarySettings,
}

impl LumetriSettings {
    pub fn parse(effect: &AeEffect, time_ms: f64) -> Self {
        let num = |hints: &[&str], default: f64| -> f64 {
            scoped_value(effect, hints, time_ms)
                .and_then(|value| number_of(&value))
                .filter(|value| value.is_finite())
                .unwrap_or(default)
        };
        let boolean = |hints: &[&str], default: bool| -> bool {
            scoped_value(effect, hints, time_ms).map_or(default, |value| match value {
                serde_json::Value::Bool(flag) => flag,
                other => number_of(&other).is_some_and(|number| number != 0.0),
            })
        };
        let text = |hints: &[&str]| -> Option<String> {
            scoped_value(effect, hints, time_ms).and_then(|value| match value {
                serde_json::Value::String(text) => Some(text),
                serde_json::Value::Number(number) => Some(number.to_string()),
                _ => None,
            })
        };
        let color = |hints: &[&str], default: [f64; 4]| -> [f64; 4] {
            scoped_value(effect, hints, time_ms)
                .map(|value| parse_color(&value, default))
                .unwrap_or(default)
        };
        let enum_value = |hints: &[&str], options: &[&str], default: u32| -> u32 {
            let Some(value) = scoped_value(effect, hints, time_ms) else {
                return default;
            };
            match value {
                serde_json::Value::Number(number) => number
                    .as_f64()
                    .unwrap_or(f64::from(default))
                    .round()
                    .max(0.0) as u32,
                serde_json::Value::String(text) => {
                    let trimmed = text.trim();
                    if let Ok(index) = trimmed.parse::<u32>() {
                        return index;
                    }
                    let normalize = |value: &str| -> String {
                        value
                            .chars()
                            .filter(|ch| ch.is_ascii_alphanumeric())
                            .flat_map(char::to_lowercase)
                            .collect()
                    };
                    let normalized = normalize(trimmed);
                    options
                        .iter()
                        .position(|option| normalize(option) == normalized)
                        .map(|index| index as u32)
                        .unwrap_or(default)
                }
                _ => default,
            }
        };
        let hdr = boolean(&["highdynamicrange", "0062"], false);
        let saturation = num(
            &["basiccorrection/saturation", "basicsaturation", "0020"],
            100.0,
        ) / 100.0;
        let creative_sat = num(
            &[
                "creative/adjustments/creativesaturation",
                "creativesaturation",
                "0031",
            ],
            100.0,
        ) / 100.0;
        let look_intensity =
            num(&["creative/lookintensity", "lookintensity", "0026"], 100.0) / 100.0;
        let mut rgb_curves: [Option<Vec<f32>>; 4] = [None, None, None, None];
        for (index, hints) in [
            &[
                "curves/rgbcurves/master",
                "rgbcurves/master",
                "mastercurve",
                "rgbcurve",
            ][..],
            &["curves/rgbcurves/red", "rgbcurves/red", "redcurve"][..],
            &["curves/rgbcurves/green", "rgbcurves/green", "greencurve"][..],
            &["curves/rgbcurves/blue", "rgbcurves/blue", "bluecurve"][..],
        ]
        .into_iter()
        .enumerate()
        {
            let curve_text = text(hints);
            rgb_curves[index] = curve_text
                .as_deref()
                .and_then(|value| curve_lut(Some(value)));
        }
        let mut tone_curves = [[0.0f32; 3]; 4];
        for (index, prefix) in ["curvemaster", "curvered", "curvegreen", "curveblue"]
            .into_iter()
            .enumerate()
        {
            let read = |part: &str, suffix: &str| {
                let hints = [
                    format!("curves/{prefix}{part}"),
                    format!("{prefix}{part}"),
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
        let secondary = SecondarySettings {
            hue_enabled: boolean(&["hslsecondary/key/hueenabled", "hueenabled"], true),
            hue_center: num(
                &["hslsecondary/key/huecenter", "huecenter", "hue center"],
                0.0,
            ) as f32,
            hue_range: num(
                &["hslsecondary/key/huerange", "huerange", "hue range"],
                180.0,
            ) as f32,
            hue_softness: num(
                &[
                    "hslsecondary/key/huesoftness",
                    "huesoftness",
                    "hue softness",
                ],
                0.0,
            ) as f32,
            saturation_enabled: boolean(
                &["hslsecondary/key/saturationenabled", "saturationenabled"],
                true,
            ),
            saturation_low: num(
                &[
                    "hslsecondary/key/saturationlow",
                    "saturationlow",
                    "saturation low",
                ],
                0.0,
            ) as f32
                / 100.0,
            saturation_high: num(
                &[
                    "hslsecondary/key/saturationhigh",
                    "saturationhigh",
                    "saturation high",
                ],
                100.0,
            ) as f32
                / 100.0,
            saturation_softness: num(
                &[
                    "hslsecondary/key/saturationsoftness",
                    "saturationsoftness",
                    "saturation softness",
                ],
                0.0,
            ) as f32
                / 100.0,
            lightness_enabled: boolean(
                &["hslsecondary/key/lightnessenabled", "lightnessenabled"],
                true,
            ),
            lightness_low: num(
                &[
                    "hslsecondary/key/lightnesslow",
                    "lightnesslow",
                    "lightness low",
                ],
                0.0,
            ) as f32
                / 100.0,
            lightness_high: num(
                &[
                    "hslsecondary/key/lightnesshigh",
                    "lightnesshigh",
                    "lightness high",
                ],
                100.0,
            ) as f32
                / 100.0,
            lightness_softness: num(
                &[
                    "hslsecondary/key/lightnesssoftness",
                    "lightnesssoftness",
                    "lightness softness",
                ],
                0.0,
            ) as f32
                / 100.0,
            show_mask: boolean(&["hslsecondary/key/showmask", "showmask", "0074"], false),
            mask_style: enum_value(
                &["hslsecondary/key/maskstyle", "maskstyle", "mask style"],
                &["Color/Gray", "Color/Black", "White/Black"],
                0,
            ),
            invert_mask: boolean(
                &["hslsecondary/key/invertmask", "invertmask", "invert mask"],
                false,
            ),
            denoise: num(&["hslsecondary/refine/denoise", "refine/denoise"], 0.0) as f32 / 100.0,
            blur: num(&["hslsecondary/refine/blur", "refine/blur"], 0.0) as f32 / 100.0,
            correction_temperature: num(
                &[
                    "hslsecondary/correction/temperature",
                    "secondary_temperature",
                    "0086",
                ],
                0.0,
            ) as f32
                / 100.0,
            correction_tint: num(&["hslsecondary/correction/tint", "0087"], 0.0) as f32 / 100.0,
            correction_contrast: num(&["hslsecondary/correction/contrast", "0088"], 0.0) as f32
                / 100.0,
            correction_sharpen: num(&["hslsecondary/correction/sharpen", "0089"], 0.0) as f32
                / 100.0,
            correction_saturation: num(&["hslsecondary/correction/saturation", "0090"], 100.0)
                as f32
                / 100.0,
            correction_wheel: tint_offset(color(
                &[
                    "hslsecondary/correction/correctionwheel",
                    "correctionwheel",
                    "correction wheel",
                ],
                [0.5, 0.5, 0.5, 1.0],
            )),
        };
        LumetriSettings {
            hdr,
            hdr_white: (num(
                &["basiccorrection/tone/hdrwhite", "hdrwhite", "0063"],
                100.0,
            ) / 100.0)
                .max(0.01) as f32,
            hdr_specular: num(
                &["basiccorrection/tone/hdrspecular", "hdrspecular", "0064"],
                0.0,
            ) as f32
                / 100.0,
            temperature: num(
                &[
                    "whitebalance/temperature",
                    "basiccorrection/whitebalance/temperature",
                    "temperature",
                    "0007",
                ],
                0.0,
            ) as f32
                / 100.0,
            tint: num(
                &[
                    "whitebalance/tint",
                    "basiccorrection/whitebalance/tint",
                    "tint",
                    "0008",
                ],
                0.0,
            ) as f32
                / 100.0,
            exposure: 2.0_f32.powf(num(
                &[
                    "tone/exposure",
                    "basiccorrection/tone/exposure",
                    "exposure",
                    "0011",
                ],
                0.0,
            ) as f32),
            contrast: num(
                &[
                    "tone/contrast",
                    "basiccorrection/tone/contrast",
                    "contrast",
                    "0012",
                ],
                0.0,
            ) as f32
                / 100.0,
            highlights: num(
                &[
                    "tone/highlights",
                    "basiccorrection/tone/highlights",
                    "highlights",
                    "0013",
                ],
                0.0,
            ) as f32
                / 100.0,
            shadows: num(
                &[
                    "tone/shadows",
                    "basiccorrection/tone/shadows",
                    "shadows",
                    "0014",
                ],
                0.0,
            ) as f32
                / 100.0,
            whites: num(
                &[
                    "tone/whites",
                    "basiccorrection/tone/whites",
                    "whites",
                    "0015",
                ],
                0.0,
            ) as f32
                / 100.0,
            blacks: num(
                &[
                    "tone/blacks",
                    "basiccorrection/tone/blacks",
                    "blacks",
                    "0016",
                ],
                0.0,
            ) as f32
                / 100.0,
            saturation: saturation as f32,
            look: enum_value(&["creative/look", "look", "0025", "0128"], &LOOKS, 0),
            look_intensity: look_intensity as f32,
            faded_film: num(
                &["creative/adjustments/fadedfilm", "fadedfilm", "0028"],
                0.0,
            ) as f32
                / 100.0,
            vibrance: num(&["creative/adjustments/vibrance", "vibrance", "0030"], 0.0) as f32
                / 100.0,
            creative_saturation: creative_sat as f32,
            shadow_tint: tint_offset(color(
                &["creative/adjustments/shadowtint", "shadowtint"],
                [0.5, 0.5, 0.5, 1.0],
            )),
            highlight_tint: tint_offset(color(
                &["creative/adjustments/highlighttint", "highlighttint"],
                [0.5, 0.5, 0.5, 1.0],
            )),
            tint_balance: num(
                &["creative/adjustments/tintbalance", "tintbalance", "0033"],
                0.0,
            ) as f32
                / 100.0,
            tone_curves,
            rgb_curves,
            shadows_wheel: tint_offset(color(
                &["colorwheels/shadows", "shadowswheel", "0047"],
                [0.5, 0.5, 0.5, 1.0],
            )),
            midtones_wheel: tint_offset(color(
                &["colorwheels/midtones", "midtoneswheel", "0048"],
                [0.5, 0.5, 0.5, 1.0],
            )),
            highlights_wheel: tint_offset(color(
                &["colorwheels/highlights", "highlightswheel", "0049"],
                [0.5, 0.5, 0.5, 1.0],
            )),
            vignette_amount: num(&["vignette/vignetteamount", "vignetteamount", "0051"], 0.0)
                as f32,
            vignette_midpoint: num(
                &["vignette/vignettemidpoint", "vignettemidpoint", "0052"],
                50.0,
            ) as f32
                / 100.0,
            vignette_roundness: num(
                &["vignette/vignetteroundness", "vignetteroundness", "0053"],
                0.0,
            ) as f32
                / 100.0,
            vignette_feather: num(
                &["vignette/vignettefeather", "vignettefeather", "0054"],
                50.0,
            ) as f32
                / 100.0,
            sharpen: num(
                &["creative/adjustments/sharpen", "sharpenamount", "0029"],
                0.0,
            ) as f32
                / 100.0,
            secondary,
        }
    }

    pub(super) fn grade(&self, mut c: [f32; 3]) -> [f32; 3] {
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
        c.map(|v| v.max(0.0))
    }

    /// Whether the GPU pointwise pass cannot represent this configuration (mask
    /// refinement blur/denoise and sharpening need the CPU).
    pub fn requires_cpu_fallback(&self) -> bool {
        self.sharpen.abs() > 1e-6 || self.secondary.requires_refinement_or_sharpen()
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
