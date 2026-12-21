//! CPU implementations of the After Effects 3D Channel effects.
//! This module dispatches to the extract/volumetric, ID/extractor and
//! Cryptomatte implementations and holds their shared helpers.

use image::{Rgba, RgbaImage};
use osb_api::after_effects::AeEffect;

use super::aux_channels::AuxChannels;

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
enum Kind {
    ChannelExtract,
    Cryptomatte,
    DepthMatte,
    DepthOfField,
    Extractor,
    Fog3d,
    IdMatte,
    Identifier,
}

fn effect_kind(label: &str) -> Option<Kind> {
    if label.contains("cryptomatte") {
        Some(Kind::Cryptomatte)
    } else if label.contains("channelextract")
        || label.contains("channel extract")
        || label.contains("channel3dextract")
    {
        Some(Kind::ChannelExtract)
    } else if label.contains("depthmatte") || label.contains("depth matte") {
        Some(Kind::DepthMatte)
    } else if label.contains("depthoffield") || label.contains("depth of field") {
        Some(Kind::DepthOfField)
    } else if label.contains("extractor")
        || label.contains("extracto r")
        || label.contains("extracto")
    {
        Some(Kind::Extractor)
    } else if label.contains("fog3d") || label.contains("fog 3d") {
        Some(Kind::Fog3d)
    } else if label.contains("idmatte") || label.contains("id matte") {
        Some(Kind::IdMatte)
    } else if label.contains("identifier") || label.contains("identify") {
        Some(Kind::Identifier)
    } else {
        None
    }
}

/// Apply one 3D Channel effect to an RGBA image. Returns `false` when the label is not one.
pub(crate) fn apply_cpu(
    image: &mut RgbaImage,
    effect: &AeEffect,
    label: &str,
    time_ms: f64,
    scale: f64,
    aux: Option<&AuxChannels>,
) -> bool {
    let Some(kind) = effect_kind(label) else {
        return false;
    };
    match kind {
        Kind::ChannelExtract => {
            super::channel3d_extract::channel_extract(image, effect, time_ms, scale, aux)
        }
        Kind::Cryptomatte => {
            super::channel3d_crypto::cryptomatte(image, effect, time_ms, scale, aux)
        }
        Kind::DepthMatte => {
            super::channel3d_extract::depth_matte(image, effect, time_ms, scale, aux)
        }
        Kind::DepthOfField => {
            super::channel3d_extract::depth_of_field(image, effect, time_ms, scale, aux)
        }
        Kind::Extractor => super::channel3d_ids::extractor(image, effect, time_ms, scale, aux),
        Kind::Fog3d => super::channel3d_extract::fog_3d(image, effect, time_ms, scale, aux),
        Kind::IdMatte => super::channel3d_ids::id_matte(image, effect, time_ms, scale, aux),
        Kind::Identifier => super::channel3d_ids::identifier(image, effect, time_ms, scale, aux),
    }
    true
}

pub(super) fn to_float(image: &RgbaImage) -> Vec<[f32; 4]> {
    image
        .pixels()
        .map(|pixel| {
            [
                f32::from(pixel[0]) / 255.0,
                f32::from(pixel[1]) / 255.0,
                f32::from(pixel[2]) / 255.0,
                f32::from(pixel[3]) / 255.0,
            ]
        })
        .collect()
}

pub(super) fn from_float(data: &[[f32; 4]], width: u32, height: u32) -> RgbaImage {
    let mut image = RgbaImage::new(width, height);
    for (target, px) in image.pixels_mut().zip(data) {
        *target = Rgba([
            (px[0].clamp(0.0, 1.0) * 255.0).round() as u8,
            (px[1].clamp(0.0, 1.0) * 255.0).round() as u8,
            (px[2].clamp(0.0, 1.0) * 255.0).round() as u8,
            (px[3].clamp(0.0, 1.0) * 255.0).round() as u8,
        ]);
    }
    image
}

pub(super) fn unpremul(px: [f32; 4]) -> ([f32; 3], f32) {
    let alpha = px[3];
    if alpha > 1e-6 {
        ([px[0] / alpha, px[1] / alpha, px[2] / alpha], alpha)
    } else {
        ([0.0; 3], 0.0)
    }
}

pub(super) fn premul(color: [f32; 3], alpha: f32) -> [f32; 4] {
    [color[0] * alpha, color[1] * alpha, color[2] * alpha, alpha]
}

pub(super) fn aux_index_at(aux: &AuxChannels, scale: f64, x: f64, y: f64) -> Option<usize> {
    let inv = 1.0 / scale.max(1e-9);
    aux.index_at(x * inv, y * inv)
}

pub(super) fn pixel_aux(aux: &AuxChannels, scale: f64, x: u32, y: u32) -> Option<usize> {
    aux_index_at(aux, scale, f64::from(x) + 0.5, f64::from(y) + 0.5)
}

pub(super) fn gaussian_plane(data: &mut [f32], width: usize, height: usize, sigma: f64) {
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
    let weights: Vec<f32> = weights.into_iter().map(|w| w / sum).collect();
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

pub(super) fn blur_rgba(
    data: &[[f32; 4]],
    width: usize,
    height: usize,
    radius: f32,
) -> Vec<[f32; 4]> {
    let sigma = f64::from(radius.max(0.0)) * 0.5;
    if sigma <= 1e-3 {
        return data.to_vec();
    }
    let mut planes: [Vec<f32>; 4] = [
        vec![0.0; data.len()],
        vec![0.0; data.len()],
        vec![0.0; data.len()],
        vec![0.0; data.len()],
    ];
    for (index, px) in data.iter().enumerate() {
        for channel in 0..4 {
            planes[channel][index] = px[channel];
        }
    }
    for plane in &mut planes {
        gaussian_plane(plane, width, height, sigma);
    }
    (0..data.len())
        .map(|index| {
            [
                planes[0][index],
                planes[1][index],
                planes[2][index],
                planes[3][index],
            ]
        })
        .collect()
}

pub(super) fn id_color(id: f32) -> [f32; 3] {
    if id == 0.0 {
        return [0.0; 3];
    }
    let hash = super::aux_channels::murmur3_32(&id.to_bits().to_le_bytes(), 0);
    let hue = (hash & 0xffff) as f32 / 65536.0;
    let saturation = 0.75;
    let lightness = 0.5;
    let q = if lightness < 0.5 {
        lightness * (1.0 + saturation)
    } else {
        lightness + saturation - lightness * saturation
    };
    let p = 2.0 * lightness - q;
    let channel = |mut t: f32| -> f32 {
        t = t.rem_euclid(1.0);
        if t < 1.0 / 6.0 {
            p + (q - p) * 6.0 * t
        } else if t < 0.5 {
            q
        } else if t < 2.0 / 3.0 {
            p + (q - p) * (2.0 / 3.0 - t) * 6.0
        } else {
            p
        }
    };
    [
        channel(hue + 1.0 / 3.0),
        channel(hue),
        channel(hue - 1.0 / 3.0),
    ]
}
