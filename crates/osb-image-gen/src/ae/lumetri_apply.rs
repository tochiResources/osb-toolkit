//! CPU application and GPU pass conversion for Lumetri Color.

use image::{Rgba, RgbaImage};

use super::lumetri::{smoothstep, LumetriSettings};
use super::lumetri_secondary::{gaussian_plane, luma};

pub fn apply_cpu(image: &mut RgbaImage, settings: &LumetriSettings) {
    let (width, height) = image.dimensions();
    let (wu, hu) = (width as usize, height as usize);
    let center_x = width as f32 * 0.5;
    let center_y = height as f32 * 0.5;
    let mut graded = vec![[0.0f32; 3]; wu * hu];
    let mut alphas = vec![0.0f32; wu * hu];
    for (index, pixel) in image.pixels().enumerate() {
        alphas[index] = f32::from(pixel[3]) / 255.0;
        if alphas[index] <= 0.0 {
            continue;
        }
        let base = [
            f32::from(pixel[0]) / 255.0,
            f32::from(pixel[1]) / 255.0,
            f32::from(pixel[2]) / 255.0,
        ];
        graded[index] = settings.grade(base);
    }
    let secondary_active = settings.secondary.active();
    let mut mask = None;
    if secondary_active {
        let mut built = settings.secondary.build_mask(&graded, wu, hu);
        for (value, alpha) in built.iter_mut().zip(&alphas) {
            if *alpha <= 0.0 {
                *value = 0.0;
            }
        }
        mask = Some(built);
    }
    for y in 0..hu {
        for x in 0..wu {
            let index = y * wu + x;
            let alpha = alphas[index];
            if alpha <= 0.0 {
                continue;
            }
            let mut color = graded[index];
            if let Some(mask) = &mask {
                if let Some(shaded) = settings.secondary.shade(color, mask[index]) {
                    color = shaded;
                }
            }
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
                let r = (nx.abs().powf(pw) + ny.abs().powf(pw)).powf(1.0 / pw)
                    / std::f32::consts::SQRT_2;
                let start = settings.vignette_midpoint * 0.9;
                let band = smoothstep(
                    start,
                    start + 0.05 + settings.vignette_feather * (1.05 - start),
                    r,
                );
                if settings.vignette_amount < 0.0 {
                    let k = (1.0 + settings.vignette_amount * 0.2 * band).max(0.0);
                    color = color.map(|v| v * k);
                } else {
                    let k = (settings.vignette_amount * 0.2 * band).min(1.0);
                    color = color.map(|v| v + (1.0 - v) * k);
                }
            }
            graded[index] = color;
            let pixel = image.get_pixel_mut(x as u32, y as u32);
            *pixel = Rgba([
                (color[0].clamp(0.0, 1.0) * 255.0).round() as u8,
                (color[1].clamp(0.0, 1.0) * 255.0).round() as u8,
                (color[2].clamp(0.0, 1.0) * 255.0).round() as u8,
                pixel[3],
            ]);
        }
    }
    let secondary_sharpen = if settings.secondary.show_mask {
        0.0
    } else {
        settings.secondary.correction_sharpen
    };
    if settings.sharpen.abs() > 1e-6 || (secondary_sharpen.abs() > 1e-6 && mask.is_some()) {
        let mut luma_plane: Vec<f32> = graded.iter().map(|color| luma(*color)).collect();
        let original_luma = luma_plane.clone();
        gaussian_plane(&mut luma_plane, wu, hu, 1.0);
        for y in 0..hu {
            for x in 0..wu {
                let index = y * wu + x;
                if alphas[index] <= 0.0 {
                    continue;
                }
                let amount = settings.sharpen
                    + secondary_sharpen * mask.as_ref().map_or(0.0, |mask| mask[index]);
                let delta = (original_luma[index] - luma_plane[index]) * amount * 2.0;
                let color = graded[index];
                let pixel = image.get_pixel_mut(x as u32, y as u32);
                for channel in 0..3 {
                    let value = (color[channel] + delta).clamp(0.0, 1.0);
                    pixel[channel] = (value * 255.0).round() as u8;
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
    let secondary = &settings.secondary;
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
        hue_enabled: secondary.hue_enabled,
        hue_center: secondary.hue_center,
        hue_range: secondary.hue_range,
        hue_softness: secondary.hue_softness,
        saturation_enabled: secondary.saturation_enabled,
        saturation_low: secondary.saturation_low,
        saturation_high: secondary.saturation_high,
        saturation_softness: secondary.saturation_softness,
        lightness_enabled: secondary.lightness_enabled,
        lightness_low: secondary.lightness_low,
        lightness_high: secondary.lightness_high,
        lightness_softness: secondary.lightness_softness,
        show_mask: secondary.show_mask,
        mask_style: secondary.mask_style,
        invert_mask: secondary.invert_mask,
        secondary_temperature: secondary.correction_temperature,
        secondary_tint: secondary.correction_tint,
        secondary_contrast: secondary.correction_contrast,
        secondary_saturation: secondary.correction_saturation,
        secondary_wheel: secondary.correction_wheel,
    }
    .into_pass()
}
