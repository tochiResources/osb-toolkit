//! GPU pass bridge for the original and extended After Effects effect families.
//! Chooses the active CPU/GPU backend and composes the effect stack.

use image::RgbaImage;
use osb_api::after_effects::{AeEffect, AeItem, AeLayer, AeLayerType};

use super::effects::{
    apply_known_cpu_effect, gamma_gain_alias, lower, param_bool, param_color, param_number,
};
use super::lumetri;

fn image_from_gpu(image: &osb_gpu::GpuImage) -> Option<RgbaImage> {
    RgbaImage::from_raw(image.width, image.height, image.pixels.clone())
}

fn gpu_image(image: &RgbaImage) -> osb_gpu::GpuImage {
    osb_gpu::GpuImage::new(image.width(), image.height(), image.as_raw().clone())
}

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

fn build_gpu_effect(
    effect: &AeEffect,
    label: &str,
    time_ms: f64,
    scale: f64,
) -> Option<osb_gpu::GpuEffect> {
    use osb_gpu::passes;
    let num = |hints: &[&str], default: f64| param_number(effect, hints, None, time_ms, default);
    let passes: Vec<osb_gpu::GpuPass> = if label.contains("lumetri")
        || label.contains("color grading")
    {
        let settings = lumetri::LumetriSettings::parse(effect, time_ms);
        if settings.requires_cpu_fallback() {
            return None;
        }
        vec![lumetri::gpu_pass(&settings)]
    } else if label.contains("invert") {
        vec![passes::invert(
            (num(&["blend", "amount"], 100.0) / 100.0) as f32,
        )]
    } else if label.contains("fill") {
        let gamma = gamma_gain_alias(effect);
        let color_hints: &[&str] = if gamma {
            &["color", "fill color"]
        } else {
            &["color", "fill color", "0002"]
        };
        let color = param_color(effect, color_hints, time_ms, [1.0; 4]);
        let opacity = if gamma {
            1.0
        } else {
            num(&["opacity", "0005"], 100.0) / 100.0
        };
        vec![passes::fill(
            [
                color[0] as f32,
                color[1] as f32,
                color[2] as f32,
                color[3] as f32,
            ],
            opacity.clamp(0.0, 1.0) as f32,
        )]
    } else if label.contains("tint") && !label.contains("tritone") {
        let black = color3(effect, &["map black", "black", "0001"], time_ms, [0.0; 3]);
        let white = color3(effect, &["map white", "white", "0002"], time_ms, [1.0; 3]);
        let amount = num(&["amount to tint", "amount", "0003"], 100.0) / 100.0;
        vec![passes::tint(black, white, amount.clamp(0.0, 1.0) as f32)]
    } else if label.contains("brightness") || label.contains("contrast") {
        let brightness = num(&["brightness", "0001"], 0.0);
        let brightness = if brightness.abs() <= 2.0 {
            brightness
        } else {
            brightness / 100.0
        };
        let contrast = num(&["contrast", "0002"], 0.0);
        let contrast = if contrast.abs() <= 2.0 {
            contrast
        } else {
            contrast / 100.0
        };
        let factor = (259.0 * (contrast * 255.0 + 255.0)) / (255.0 * (259.0 - contrast * 255.0));
        vec![passes::brightness_contrast(
            brightness as f32,
            factor as f32,
        )]
    } else if label.contains("exposure") {
        let exposure = 2.0_f64.powf(num(&["master exposure", "exposure", "0001"], 0.0));
        let offset = num(&["offset", "0002"], 0.0);
        let gamma = num(&["gamma", "0003"], 1.0).max(0.01);
        vec![passes::exposure(
            exposure as f32,
            offset as f32,
            gamma as f32,
        )]
    } else if label.contains("levels") {
        let ib = num(&["input black", "inputblack", "0002"], 0.0) / 255.0;
        let iw = num(&["input white", "inputwhite", "0003"], 255.0) / 255.0;
        let gamma = num(&["gamma", "0004"], 1.0).max(0.01);
        let ob = num(&["output black", "outputblack", "0006"], 0.0) / 255.0;
        let ow = num(&["output white", "outputwhite", "0007"], 255.0) / 255.0;
        vec![passes::levels(
            ib as f32,
            iw as f32,
            gamma as f32,
            ob as f32,
            ow as f32,
        )]
    } else if label.contains("hue") || label.contains("saturation") {
        let master = effect
            .hue_saturation
            .as_ref()
            .map(|data| data.master.clone())
            .unwrap_or_default();
        let hue = master
            .first()
            .map(|v| *v as f64)
            .unwrap_or_else(|| num(&["master hue", "hue", "0001"], 0.0));
        let saturation = master
            .get(1)
            .map(|v| *v as f64)
            .unwrap_or_else(|| num(&["master saturation", "saturation", "0002"], 0.0));
        let lightness = master
            .get(2)
            .map(|v| *v as f64)
            .unwrap_or_else(|| num(&["master lightness", "lightness", "0003"], 0.0));
        vec![passes::hue_saturation(
            hue as f32,
            saturation as f32,
            lightness as f32,
        )]
    } else if label.contains("threshold") {
        let level = num(&["level", "0001"], 128.0);
        let level = if level > 1.0 { level / 255.0 } else { level };
        vec![passes::threshold(level as f32, 0.001)]
    } else if label.contains("posterize") {
        vec![passes::posterize(
            num(&["levels", "level", "0001"], 32.0) as f32
        )]
    } else if label.contains("sharpen") || label.contains("unsharp") {
        vec![passes::sharpen(
            (num(&["amount", "0001"], 100.0) / 100.0) as f32,
        )]
    } else if label.contains("vignette") {
        let amount = num(&["amount"], 50.0) as f32 / 100.0;
        let midpoint = num(&["midpoint"], 50.0) as f32 / 100.0;
        let roundness = num(&["roundness"], 0.0) as f32 / 100.0;
        let feather = (num(&["feather"], 50.0).abs() as f32 / 100.0).max(0.001);
        vec![passes::vignette(amount, midpoint, roundness, feather)]
    } else if label.contains("noise") || label.contains("grain") {
        let amount = num(&["amount", "amount of noise", "strength"], 10.0) / 100.0;
        let mono = param_bool(effect, &["monochrome", "use color noise"], time_ms, true);
        let seed = num(&["random seed", "seed"], 0.0) as u32;
        vec![passes::noise(seed, amount.clamp(0.0, 1.0) as f32, mono)]
    } else if label.contains("blur") && !label.contains("radial") && !label.contains("directional")
    {
        let radius = num(&["blurriness", "radius", "blur", "0001"], 5.0);
        let sigma = (radius.abs().max(0.0) * scale / 2.0) as f32;
        if sigma > 0.05 {
            let r = sigma.round().max(1.0);
            vec![passes::blur(r, false), passes::blur(r, true)]
        } else {
            Vec::new()
        }
    } else if label.contains("lens flare") {
        let cx = num(&["center x", "position x", "center"], 50.0) / 100.0;
        let cy = num(&["center y", "position y"], 50.0) / 100.0;
        let radius = num(&["radius", "size"], 80.0) * scale;
        let color = color3(effect, &["color"], time_ms, [1.0, 0.85, 0.5]);
        let intensity = num(&["intensity", "brightness", "opacity"], 100.0) / 100.0;
        vec![passes::lens_flare(
            [cx as f32, cy as f32],
            radius.max(1.0) as f32,
            color,
            intensity as f32,
        )]
    } else if label.contains("light rays") {
        let cx = num(&["center x", "source x"], 50.0) / 100.0;
        let cy = num(&["center y", "source y"], 50.0) / 100.0;
        let strength = num(&["intensity", "strength", "amount"], 100.0) / 100.0;
        let color = color3(effect, &["color"], time_ms, [1.0, 0.9, 0.7]);
        vec![passes::light_rays(
            [cx as f32, cy as f32],
            strength as f32,
            color,
        )]
    } else if label.contains("light sweep") {
        let position = num(&["position", "center", "offset"], 0.0) as f32 / 100.0;
        let width = num(&["width", "size"], 20.0) as f32 / 100.0;
        let angle = (num(&["angle", "direction"], 45.0) as f32).to_radians();
        let color = color3(effect, &["color"], time_ms, [1.0, 1.0, 1.0]);
        let intensity = num(&["intensity", "brightness", "opacity"], 100.0) / 100.0;
        vec![passes::light_sweep(
            position,
            width.max(0.001),
            angle,
            color,
            intensity as f32,
        )]
    } else if label.contains("lightning") {
        let seed = num(&["seed", "random seed"], 1.0) as u32;
        let color = color3(effect, &["color"], time_ms, [0.7, 0.8, 1.0]);
        let intensity = num(&["intensity", "brightness"], 100.0) / 100.0;
        vec![passes::lightning(
            (time_ms / 1000.0) as f32,
            seed,
            color,
            intensity as f32,
        )]
    } else if label.contains("3d glasses") {
        let offset = num(&["scene convergence", "offset", "distance"], 2.0) as f32;
        let strength = num(&["balance", "strength"], 100.0) as f32 / 100.0;
        vec![passes::anaglyph(offset, strength.clamp(0.0, 1.0))]
    } else if label.contains("glitch") {
        let shift = num(&["amount", "intensity", "offset"], 4.0) as f32;
        vec![osb_gpu::GpuPass::new(passes::OP_GLITCH).float(0, shift)]
    } else {
        return None;
    };
    Some(passes::effect(&effect.match_name, passes))
}

fn apply_gpu(
    image: &mut RgbaImage,
    effect: &AeEffect,
    label: &str,
    time_ms: f64,
    scale: f64,
    gpu_options: &osb_gpu::GpuOptions,
) -> bool {
    let Some(effect) = build_gpu_effect(effect, label, time_ms, scale) else {
        return false;
    };
    if effect.passes.is_empty() {
        return true;
    }
    let Some(gpu) = osb_gpu::shared(gpu_options) else {
        return false;
    };
    match gpu.apply(&effect, &gpu_image(image)) {
        Ok(Some(result)) => {
            if let Some(updated) = image_from_gpu(&result) {
                *image = updated;
                true
            } else {
                false
            }
        }
        Ok(None) | Err(_) => false,
    }
}
/// Apply a stack of effects using the GPU when enabled and supported, otherwise
/// the CPU pipeline. GPU-only effects are skipped and reported in CPU mode.
#[allow(clippy::too_many_arguments)]
pub(crate) fn apply_stack(
    image: &mut RgbaImage,
    effects: &[AeEffect],
    time_ms: f64,
    scale: f64,
    settings: &super::AeRenderSettings<'_>,
    aux: Option<&super::aux_channels::AuxChannels>,
    warnings: &mut Vec<String>,
    skipped: &mut Vec<String>,
) -> bool {
    let mut applied_any = false;
    for effect in effects {
        if !effect.enabled {
            continue;
        }
        let label = lower(&format!(
            "{} {} {}",
            effect.match_name,
            effect.effect_type,
            effect.display_name.clone().unwrap_or_default()
        ));
        if osb_gpu::passes::is_gpu_only(&label) {
            if settings.use_gpu
                && apply_gpu(image, effect, &label, time_ms, scale, &settings.gpu_options)
            {
                applied_any = true;
            } else {
                let reason = settings
                    .gpu_only_skip_reason
                    .clone()
                    .unwrap_or_else(|| "GPU-only effect skipped".to_string());
                skipped.push(format!(
                    "effect: `{}` skipped ({reason})",
                    effect.match_name
                ));
                applied_any = true;
            }
            continue;
        }
        let gpu_done = settings.use_gpu
            && apply_gpu(image, effect, &label, time_ms, scale, &settings.gpu_options);
        let applied = if gpu_done {
            true
        } else {
            super::channel3d::apply_cpu(image, effect, &label, time_ms, scale, aux)
                || apply_known_cpu_effect(image, effect, time_ms, scale)
                || super::more_effects::apply_more_cpu(image, effect, &label, time_ms)
                || super::extended_effects::apply_extended_cpu(image, effect, &label, time_ms)
                || super::plate_effects::apply_plate_cpu(image, effect, &label, time_ms)
        };
        if applied {
            applied_any = true;
        } else if !warnings
            .iter()
            .any(|warning| warning.contains(&effect.match_name))
        {
            warnings.push(format!(
                "effect: `{}` not rendered by the active effect pipeline",
                effect.match_name
            ));
        }
    }
    applied_any
}

/// Apply adjustment layers above `layer`, the layer's own effects, and Puppet
/// with the active CPU/GPU backend and resource settings.
#[allow(clippy::too_many_arguments)]
pub(crate) fn apply_adjustments_and_effects_with_settings(
    image: &mut RgbaImage,
    layer: &AeLayer,
    comp: &AeItem,
    settings: &super::AeRenderSettings<'_>,
    scale: f64,
    aux: Option<&super::aux_channels::AuxChannels>,
    warnings: &mut Vec<String>,
    skipped: &mut Vec<String>,
) {
    let mut adjustments: Vec<&AeLayer> = comp
        .layers
        .iter()
        .filter(|candidate| {
            candidate.id != layer.id
                && candidate.visible
                && !candidate.ignore
                && (candidate.layer_type == AeLayerType::Adjustment || candidate.adjustment)
                && candidate.index < layer.index
                && settings.time_ms >= candidate.start_time
                && settings.time_ms <= candidate.end_time
        })
        .collect();
    adjustments.sort_by_key(|candidate| candidate.index);
    for adjustment in adjustments {
        if adjustment.effects_enabled {
            apply_stack(
                image,
                &adjustment.effects,
                settings.time_ms,
                scale,
                settings,
                aux,
                warnings,
                skipped,
            );
        }
    }
    if layer.effects_enabled && !layer.effects.is_empty() {
        apply_stack(
            image,
            &layer.effects,
            settings.time_ms,
            scale,
            settings,
            aux,
            warnings,
            skipped,
        );
    }
    if let Some(puppet) = &layer.puppet {
        super::effects::apply_puppet(image, puppet, scale);
    }
}
