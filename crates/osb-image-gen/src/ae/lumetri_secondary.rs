//! Lumetri Color's HSL Secondary key, matte refinement, correction and mask display.

/// HSL Secondary key, refinement, correction and mask display controls.
#[derive(Debug, Clone)]
pub(crate) struct SecondarySettings {
    pub(crate) hue_enabled: bool,
    pub(crate) hue_center: f32,
    pub(crate) hue_range: f32,
    pub(crate) hue_softness: f32,
    pub(crate) saturation_enabled: bool,
    pub(crate) saturation_low: f32,
    pub(crate) saturation_high: f32,
    pub(crate) saturation_softness: f32,
    pub(crate) lightness_enabled: bool,
    pub(crate) lightness_low: f32,
    pub(crate) lightness_high: f32,
    pub(crate) lightness_softness: f32,
    pub(crate) show_mask: bool,
    pub(crate) mask_style: u32,
    pub(crate) invert_mask: bool,
    pub(crate) denoise: f32,
    pub(crate) blur: f32,
    pub(crate) correction_temperature: f32,
    pub(crate) correction_tint: f32,
    pub(crate) correction_contrast: f32,
    pub(crate) correction_sharpen: f32,
    pub(crate) correction_saturation: f32,
    pub(crate) correction_wheel: [f32; 3],
}

impl Default for SecondarySettings {
    fn default() -> Self {
        SecondarySettings {
            hue_enabled: true,
            hue_center: 0.0,
            hue_range: 180.0,
            hue_softness: 0.0,
            saturation_enabled: true,
            saturation_low: 0.0,
            saturation_high: 1.0,
            saturation_softness: 0.0,
            lightness_enabled: true,
            lightness_low: 0.0,
            lightness_high: 1.0,
            lightness_softness: 0.0,
            show_mask: false,
            mask_style: 0,
            invert_mask: false,
            denoise: 0.0,
            blur: 0.0,
            correction_temperature: 0.0,
            correction_tint: 0.0,
            correction_contrast: 0.0,
            correction_sharpen: 0.0,
            correction_saturation: 1.0,
            correction_wheel: [0.0; 3],
        }
    }
}

impl SecondarySettings {
    pub(crate) fn active(&self) -> bool {
        self.show_mask
            || self.correction_temperature.abs() > 1e-6
            || self.correction_tint.abs() > 1e-6
            || self.correction_contrast.abs() > 1e-6
            || self.correction_sharpen.abs() > 1e-6
            || (self.correction_saturation - 1.0).abs() > 1e-6
            || self.correction_wheel != [0.0; 3]
    }

    pub(crate) fn requires_refinement_or_sharpen(&self) -> bool {
        self.denoise > 1e-6 || self.blur > 1e-6 || self.correction_sharpen.abs() > 1e-6
    }

    fn band(value: f32, low: f32, high: f32, softness: f32) -> f32 {
        let (low, high) = (low.min(high), low.max(high));
        let distance = if value < low {
            low - value
        } else if value > high {
            value - high
        } else {
            0.0
        };
        if distance <= 0.0 {
            1.0
        } else if softness > 0.0 {
            (1.0 - distance / softness).max(0.0)
        } else {
            0.0
        }
    }

    /// Key membership (0..1) of an HSL colour (h, s, l in 0..1).
    pub(crate) fn key_weight(&self, h: f32, s: f32, l: f32) -> f32 {
        let mut weight = 1.0f32;
        if self.hue_enabled && self.hue_range < 180.0 {
            let hue = h * 360.0;
            let distance = ((hue - self.hue_center).rem_euclid(360.0))
                .min((self.hue_center - hue).rem_euclid(360.0));
            let hue_weight = if distance <= self.hue_range {
                1.0
            } else if self.hue_softness > 0.0 {
                (1.0 - (distance - self.hue_range) / self.hue_softness).max(0.0)
            } else {
                0.0
            };
            // Greys have no hue: they belong to a hue key only as far as they are saturated.
            weight *= hue_weight * (s * 20.0).min(1.0);
        }
        if self.saturation_enabled {
            weight *= Self::band(
                s,
                self.saturation_low,
                self.saturation_high,
                self.saturation_softness,
            );
        }
        if self.lightness_enabled {
            weight *= Self::band(
                l,
                self.lightness_low,
                self.lightness_high,
                self.lightness_softness,
            );
        }
        weight
    }

    pub(crate) fn build_mask(&self, pixels: &[[f32; 3]], width: usize, height: usize) -> Vec<f32> {
        let mut mask = vec![0.0f32; width * height];
        for (index, color) in pixels.iter().enumerate() {
            let hsl = rgb_to_hsl([
                color[0].clamp(0.0, 1.0),
                color[1].clamp(0.0, 1.0),
                color[2].clamp(0.0, 1.0),
            ]);
            mask[index] = self.key_weight(hsl[0], hsl[1], hsl[2]);
        }
        if self.denoise > 0.0 {
            let sigma = f64::from(self.denoise * 3.0);
            gaussian_plane(&mut mask, width, height, sigma);
            let contrast = 1.0 + self.denoise * 2.0;
            for value in &mut mask {
                *value = ((*value - 0.5) * contrast + 0.5).clamp(0.0, 1.0);
            }
        }
        if self.blur > 0.0 {
            let sigma = f64::from(self.blur * 10.0);
            gaussian_plane(&mut mask, width, height, sigma);
        }
        if self.invert_mask {
            for value in &mut mask {
                *value = 1.0 - *value;
            }
        }
        mask
    }

    /// Output colour for one graded pixel: the mask display when `showMask` is
    /// on, the secondary correction blended through the matte otherwise.
    pub(crate) fn shade(&self, color: [f32; 3], mask: f32) -> Option<[f32; 3]> {
        if self.show_mask {
            return Some(match self.mask_style {
                0 => {
                    let luma = luma(color).clamp(0.0, 1.0);
                    let grey = luma * 0.2 + 0.4;
                    [
                        grey + (color[0] - grey) * mask,
                        grey + (color[1] - grey) * mask,
                        grey + (color[2] - grey) * mask,
                    ]
                }
                1 => color.map(|v| v * mask),
                _ => [mask; 3],
            });
        }
        if mask <= 0.0 {
            return None;
        }
        let mut d = color;
        if self.correction_temperature.abs() > 1e-6 || self.correction_tint.abs() > 1e-6 {
            d = [
                d[0] * (1.0 + 0.25 * self.correction_temperature),
                d[1] * (1.0 - 0.25 * self.correction_tint),
                d[2] * (1.0 - 0.25 * self.correction_temperature),
            ];
        }
        if self.correction_contrast.abs() > 1e-6 {
            d = d.map(|v| 0.5 + (v - 0.5) * (1.0 + self.correction_contrast));
        }
        let luma = luma(d);
        if (self.correction_saturation - 1.0).abs() > 1e-6 {
            d = d.map(|v| luma + (v - luma) * self.correction_saturation);
        }
        for channel in 0..3 {
            d[channel] += 0.5 * self.correction_wheel[channel];
        }
        Some([
            color[0] + (d[0] - color[0]) * mask,
            color[1] + (d[1] - color[1]) * mask,
            color[2] + (d[2] - color[2]) * mask,
        ])
    }
}

pub(crate) fn luma(color: [f32; 3]) -> f32 {
    0.2126 * color[0] + 0.7152 * color[1] + 0.0722 * color[2]
}

pub(crate) fn rgb_to_hsl(c: [f32; 3]) -> [f32; 3] {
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

pub(crate) fn gaussian_plane(data: &mut [f32], width: usize, height: usize, sigma: f64) {
    if sigma <= 1e-3 || width == 0 || height == 0 {
        return;
    }
    let radius = (sigma * 3.0).ceil() as i32;
    let weights: Vec<f32> = (-radius..=radius)
        .map(|offset| {
            let x = f64::from(offset) / sigma;
            (-0.5 * x * x).exp() as f32
        })
        .collect();
    let sum: f32 = weights.iter().sum();
    let weights: Vec<f32> = weights.into_iter().map(|weight| weight / sum).collect();
    let mut temp = vec![0.0f32; data.len()];
    for y in 0..height {
        for x in 0..width {
            let mut value = 0.0f32;
            for (k, weight) in weights.iter().enumerate() {
                let sx = (x as i32 + k as i32 - radius).clamp(0, width as i32 - 1) as usize;
                value += data[y * width + sx] * weight;
            }
            temp[y * width + x] = value;
        }
    }
    for y in 0..height {
        for x in 0..width {
            let mut value = 0.0f32;
            for (k, weight) in weights.iter().enumerate() {
                let sy = (y as i32 + k as i32 - radius).clamp(0, height as i32 - 1) as usize;
                value += temp[sy * width + x] * weight;
            }
            data[y * width + x] = value;
        }
    }
}
