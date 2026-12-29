//! ID matte, IDentifier and EXtractoR 3D Channel effects.

use image::{Rgba, RgbaImage};
use osb_api::after_effects::AeEffect;

use super::aux_channels::AuxChannels;
use super::channel3d::{from_float, gaussian_plane, id_color, pixel_aux, to_float};
use super::effects::{param_bool, param_enum, param_number, param_string};

pub(super) fn id_matte(
    image: &mut RgbaImage,
    effect: &AeEffect,
    time_ms: f64,
    scale: f64,
    aux: Option<&AuxChannels>,
) {
    let Some(aux) = aux else { return };
    let which = param_enum(
        effect,
        &["auxchannel", "aux. channel", "aux channel", "0001"],
        time_ms,
        &["Object ID", "Material ID"],
        0,
    );
    let ids = if which == 1 {
        aux.material_id()
    } else {
        aux.object_id()
    };
    let Some(ids) = ids else { return };
    let selection = param_number(
        effect,
        &["idselection", "id selection", "0002"],
        None,
        time_ms,
        0.0,
    )
    .round() as f32;
    let feather = param_number(effect, &["feather", "0003"], None, time_ms, 0.0).max(0.0) as f32
        * scale as f32;
    let invert = param_bool(effect, &["invert", "0004"], time_ms, false);
    let use_coverage = param_bool(
        effect,
        &["usecoverage", "use coverage", "0005"],
        time_ms,
        false,
    );
    let coverage = use_coverage.then(|| aux.coverage()).flatten();
    let (width, height) = image.dimensions();
    let mut mask = vec![0.0f32; (width * height) as usize];
    for y in 0..height {
        for x in 0..width {
            if let Some(index) = pixel_aux(aux, scale, x, y) {
                if ids.get(index).copied().unwrap_or(0.0).round() == selection {
                    mask[(y * width + x) as usize] = coverage
                        .and_then(|cov| cov.get(index).copied())
                        .map(|value| value.clamp(0.0, 1.0))
                        .unwrap_or(1.0);
                }
            }
        }
    }
    if feather > 0.0 {
        let sigma = f64::from(feather * 0.5);
        // Reuse the plane blur by wrapping it once.
        gaussian_plane(&mut mask, width as usize, height as usize, sigma);
    }
    let mut data = to_float(image);
    for (px, m) in data.iter_mut().zip(mask) {
        let k = if invert { 1.0 - m } else { m };
        for channel in px.iter_mut() {
            *channel *= k;
        }
    }
    *image = from_float(&data, width, height);
}

pub(super) fn identifier(
    image: &mut RgbaImage,
    effect: &AeEffect,
    time_ms: f64,
    scale: f64,
    aux: Option<&AuxChannels>,
) {
    let Some(aux) = aux else { return };
    let which = effect.identifier_channel.as_deref().map_or_else(
        || {
            param_enum(
                effect,
                &["channeltype", "channel type", "0001"],
                time_ms,
                &["Object ID", "Material ID"],
                0,
            )
        },
        |name| {
            let lower = name.to_ascii_lowercase();
            u32::from(lower.contains("material"))
        },
    );
    let ids = if which == 1 {
        aux.material_id()
    } else {
        aux.object_id()
    };
    let Some(ids) = ids else { return };
    let display = param_enum(
        effect,
        &["display", "0002"],
        time_ms,
        &["Colors", "Luma Matte", "Alpha Matte", "Raw"],
        0,
    );
    let selection = param_number(effect, &["id", "0003"], None, time_ms, 0.0).round() as f32;
    let max_id = ids.iter().copied().fold(1.0f32, f32::max);
    let (width, height) = image.dimensions();
    let source = image.clone();
    for y in 0..height {
        for x in 0..width {
            let src = source.get_pixel(x, y).0.map(|v| f32::from(v) / 255.0);
            let Some(index) = pixel_aux(aux, scale, x, y) else {
                if display != 2 {
                    image.put_pixel(x, y, Rgba([0, 0, 0, 0]));
                }
                continue;
            };
            let id = ids.get(index).copied().unwrap_or(0.0).round();
            let hit = id == selection;
            let out = match display {
                0 => {
                    let c = if hit && selection != 0.0 {
                        [1.0; 3]
                    } else {
                        id_color(id)
                    };
                    [c[0], c[1], c[2], 1.0]
                }
                1 => {
                    let v = if hit { 1.0 } else { 0.0 };
                    [v, v, v, 1.0]
                }
                2 => {
                    if hit {
                        src
                    } else {
                        [0.0; 4]
                    }
                }
                _ => {
                    let v = id / max_id;
                    [v, v, v, 1.0]
                }
            };
            let out = out.map(|v| (v.clamp(0.0, 1.0) * 255.0).round() as u8);
            image.put_pixel(x, y, Rgba(out));
        }
    }
}

const EXTRACTOR_COPY: &str = "(copy)";

fn is_extractor_copy(name: &str) -> bool {
    name.trim().eq_ignore_ascii_case(EXTRACTOR_COPY)
}

fn extractor_own_channel(k: usize, name: &str) -> Option<usize> {
    if is_extractor_copy(name) {
        return (k < 4).then_some(k);
    }
    match name.trim().to_ascii_uppercase().as_str() {
        "R" | "RED" => Some(0),
        "G" | "GREEN" => Some(1),
        "B" | "BLUE" => Some(2),
        "A" | "ALPHA" => Some(3),
        _ => None,
    }
}

pub(super) fn extractor(
    image: &mut RgbaImage,
    effect: &AeEffect,
    time_ms: f64,
    scale: f64,
    aux: Option<&AuxChannels>,
) {
    let names = if let Some(extractor) = &effect.extractor {
        [
            extractor.red.clone(),
            extractor.green.clone(),
            extractor.blue.clone(),
            extractor.alpha.clone(),
        ]
    } else {
        [
            param_string(effect, &["red", "0001"], time_ms, "R"),
            param_string(effect, &["green", "0002"], time_ms, "G"),
            param_string(effect, &["blue", "0003"], time_ms, "B"),
            param_string(effect, &["alpha", "0004"], time_ms, "A"),
        ]
    };
    let black = param_number(
        effect,
        &["blackpoint", "black point", "0005"],
        None,
        time_ms,
        0.0,
    ) as f32;
    let white = param_number(
        effect,
        &["whitepoint", "white point", "0006"],
        None,
        time_ms,
        1.0,
    ) as f32;
    let unmult = param_bool(effect, &["unmult", "0007"], time_ms, false);
    let clip = param_bool(effect, &["clip", "0008"], time_ms, false);
    let src_channels: [Option<&[f32]>; 4] = std::array::from_fn(|k| {
        let name = names[k].trim();
        if name.is_empty() || is_extractor_copy(name) {
            None
        } else {
            aux.and_then(|aux| aux.get(name))
        }
    });
    let default_own = names
        .iter()
        .enumerate()
        .all(|(k, name)| extractor_own_channel(k, name) == Some(k));
    if src_channels.iter().all(Option::is_none)
        && black == 0.0
        && white == 1.0
        && !unmult
        && default_own
    {
        return;
    }
    let level = |value: f32| -> f32 {
        let mapped = if white >= black {
            (value - black) / (white - black).abs().max(1e-9)
        } else {
            1.0 - (value - black) / (black - white).abs().max(1e-9)
        };
        if clip {
            mapped.clamp(0.0, 1.0)
        } else {
            mapped
        }
    };
    let (width, height) = image.dimensions();
    let source_data = to_float(image);
    let mut out = vec![[0.0f32; 4]; source_data.len()];
    for y in 0..height {
        for x in 0..width {
            let index = (y * width + x) as usize;
            let straight = source_data[index];
            let aux_index = aux.and_then(|aux| pixel_aux(aux, scale, x, y));
            let mut pixel = [0.0f32; 4];
            for k in 0..4 {
                pixel[k] = match (src_channels[k], aux_index) {
                    (Some(channel), Some(aux_index)) => {
                        channel.get(aux_index).copied().unwrap_or(0.0)
                    }
                    (Some(_), None) => 0.0,
                    (None, _) => match extractor_own_channel(k, &names[k]) {
                        Some(channel) => straight[channel],
                        None if k == 3 => 1.0,
                        None => 0.0,
                    },
                };
                if k < 3 {
                    pixel[k] = level(pixel[k]);
                }
            }
            let alpha = pixel[3].clamp(0.0, 1.0);
            let mut color = [pixel[0], pixel[1], pixel[2]];
            if unmult && alpha > 1e-6 {
                color = color.map(|value| value / alpha);
            }
            out[index] = [color[0], color[1], color[2], alpha];
        }
    }
    *image = from_float(&out, width, height);
}
