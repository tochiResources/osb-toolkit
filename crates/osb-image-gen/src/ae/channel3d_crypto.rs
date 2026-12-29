//! Cryptomatte matte/preview/colors 3D Channel effect.

use std::collections::HashMap;

use image::{Rgba, RgbaImage};
use osb_api::after_effects::AeEffect;

use super::aux_channels::{crypto_hash, AuxChannels};
use super::channel3d::{id_color, pixel_aux};
use super::effects::{param_bool, param_enum, param_number, param_string};

const CRYPTO_LAYERS: [&str; 3] = ["CryptoObject", "CryptoMaterial", "CryptoAsset"];

fn crypto_layer_slots(layers: &[String]) -> Vec<(usize, &str)> {
    let mut out: Vec<(usize, &str)> = Vec::new();
    let mut custom = CRYPTO_LAYERS.len();
    for layer in layers {
        match CRYPTO_LAYERS
            .iter()
            .position(|want| layer == want || layer.ends_with(want))
        {
            Some(slot) if !out.iter().any(|(index, _)| *index == slot) => out.push((slot, layer)),
            _ => {
                out.push((custom, layer));
                custom += 1;
            }
        }
    }
    out.sort_by_key(|(index, _)| *index);
    out
}

fn crypto_layer_name(aux: &AuxChannels, index: usize) -> Option<String> {
    let layers = aux.crypto_layers();
    if layers.is_empty() {
        return None;
    }
    let slots = crypto_layer_slots(&layers);
    slots
        .iter()
        .find(|(slot, _)| *slot == index)
        .map(|(_, name)| (*name).to_string())
        .or_else(|| layers.first().cloned())
}

fn selection_names(selection: &str) -> Vec<String> {
    let mut out = Vec::new();
    let mut current = String::new();
    let mut quote: Option<char> = None;
    let mut chars = selection.chars();
    while let Some(ch) = chars.next() {
        match (ch, quote) {
            ('\\', _) => {
                if let Some(next) = chars.next() {
                    current.push(next);
                }
            }
            (ch, Some(q)) if ch == q => quote = None,
            ('"' | '\'', None) if current.trim().is_empty() => {
                current.clear();
                quote = Some(ch);
            }
            (',', None) => out.push(std::mem::take(&mut current).trim().to_string()),
            (ch, _) => current.push(ch),
        }
    }
    out.push(current.trim().to_string());
    out
}

fn wildcard(pattern: &str, name: &str) -> bool {
    match pattern.split_once('*') {
        None => pattern == name,
        Some((prefix, rest)) => {
            let Some(tail) = name.strip_prefix(prefix) else {
                return false;
            };
            if rest.is_empty() {
                return true;
            }
            (0..=tail.len())
                .filter(|&k| tail.is_char_boundary(k))
                .any(|k| wildcard(rest, &tail[k..]))
        }
    }
}

fn selection_hashes(selection: &str, manifest: Option<&[(String, u32)]>) -> Vec<u32> {
    let mut out = Vec::new();
    for token in selection_names(selection) {
        if token.is_empty() {
            continue;
        }
        if token.contains('*') {
            if let Some(manifest) = manifest {
                out.extend(
                    manifest
                        .iter()
                        .filter(|(name, _)| wildcard(&token, name))
                        .map(|(_, hash)| *hash),
                );
            }
            continue;
        }
        if let Some(hex) = token
            .strip_prefix('<')
            .and_then(|rest| rest.strip_suffix('>'))
        {
            if let Ok(hash) = u32::from_str_radix(hex, 16) {
                out.push(hash);
            }
            continue;
        }
        out.push(
            manifest
                .and_then(|manifest| {
                    manifest
                        .iter()
                        .find(|(name, _)| name == &token)
                        .map(|(_, hash)| *hash)
                })
                .unwrap_or_else(|| crypto_hash(&token)),
        );
    }
    out
}

fn crypto_source(aux: &AuxChannels, layer: &str, selection: &[u32]) -> Vec<(f32, [f32; 3])> {
    let planes = aux.crypto_rank_planes(layer);
    let count = (aux.width * aux.height) as usize;
    let mut out = vec![(0.0f32, [0.0f32; 3]); count];
    let mut cache: HashMap<u32, [f32; 3]> = HashMap::new();
    for (index, target) in out.iter_mut().enumerate() {
        let mut matte = 0.0f32;
        let mut color = [0.0f32; 3];
        for (id_plane, coverage_plane) in &planes {
            let Some(&id) = id_plane.get(index) else {
                continue;
            };
            let Some(&coverage) = coverage_plane.get(index) else {
                continue;
            };
            let key = id.to_bits();
            let id_color = *cache.entry(key).or_insert_with(|| id_color(id));
            for channel in 0..3 {
                color[channel] += id_color[channel] * coverage;
            }
            if coverage > 0.0 && selection.contains(&key) {
                matte += coverage;
            }
        }
        *target = (matte.clamp(0.0, 1.0), color);
    }
    out
}

fn sample_crypto(
    aux: &AuxChannels,
    source: &[(f32, [f32; 3])],
    scale: f64,
    x: u32,
    y: u32,
) -> (f32, [f32; 3]) {
    let aux_scale = aux.aux_scale();
    let footprint_w = 1.0 / (scale.max(1e-9) * aux_scale);
    if footprint_w <= 1.001 {
        let Some(index) = pixel_aux(aux, scale, x, y) else {
            return (0.0, [0.0; 3]);
        };
        return source.get(index).copied().unwrap_or((0.0, [0.0; 3]));
    }
    // Below render scale 1: box-filter the finished matte/color over the footprint.
    let (xu0, yu0) = (
        f64::from(x) / (scale * aux_scale),
        f64::from(y) / (scale * aux_scale),
    );
    let (xu1, yu1) = (
        (f64::from(x) + 1.0) / (scale * aux_scale),
        (f64::from(y) + 1.0) / (scale * aux_scale),
    );
    let x0 = xu0.floor() as i64;
    let y0 = yu0.floor() as i64;
    let x1 = xu1.ceil() as i64;
    let y1 = yu1.ceil() as i64;
    let mut matte = 0.0f32;
    let mut color = [0.0f32; 3];
    let mut count = 0.0f32;
    for sy in y0..y1 {
        for sx in x0..x1 {
            let overlap_x = (xu1.min((sx + 1) as f64) - xu0.max(sx as f64)).max(0.0);
            let overlap_y = (yu1.min((sy + 1) as f64) - yu0.max(sy as f64)).max(0.0);
            let weight = (overlap_x * overlap_y) as f32;
            if weight <= 0.0 {
                continue;
            }
            count += weight;
            if sx >= 0 && sy >= 0 && sx < i64::from(aux.width) && sy < i64::from(aux.height) {
                let index = sy as usize * aux.width as usize + sx as usize;
                if let Some(&(m, c)) = source.get(index) {
                    matte += m * weight;
                    for channel in 0..3 {
                        color[channel] += c[channel] * weight;
                    }
                }
            }
        }
    }
    if count > 0.0 {
        (matte / count, color.map(|value| value / count))
    } else {
        (0.0, [0.0; 3])
    }
}

pub(super) fn cryptomatte(
    image: &mut RgbaImage,
    effect: &AeEffect,
    time_ms: f64,
    scale: f64,
    aux: Option<&AuxChannels>,
) {
    let Some(aux) = aux else { return };
    let layer_index = param_number(effect, &["layer", "0001"], None, time_ms, 0.0).round() as usize;
    let mut layer_name = param_string(effect, &["layername", "layer name"], time_ms, "");
    let mut selection = param_string(effect, &["selection", "0002"], time_ms, "");
    if let Some(data) = &effect.cryptomatte {
        if !data.layer.is_empty() {
            layer_name = data.layer.clone();
        }
        if !data.selection.is_empty() || selection.is_empty() {
            selection = data.selection.clone();
        }
    }
    let Some(want) = crypto_layer_name(aux, layer_index) else {
        return;
    };
    let Some(layer) = aux.resolve_crypto_layer_named(&layer_name, &want) else {
        return;
    };
    let manifest = aux.manifest(&layer);
    let selected = selection_hashes(&selection, manifest);
    let display = param_enum(
        effect,
        &["display", "0003"],
        time_ms,
        &["Colors", "Matte", "Preview"],
        2,
    );
    let matte_only = param_bool(effect, &["matteonly", "matte only", "0004"], time_ms, false);
    let matte_in_alpha = param_bool(
        effect,
        &["matteonlyinalpha", "matte only in alpha"],
        time_ms,
        false,
    );
    let source = crypto_source(aux, &layer, &selected);
    let (width, height) = image.dimensions();
    let original = image.clone();
    for y in 0..height {
        for x in 0..width {
            let (matte, colors) = sample_crypto(aux, &source, scale, x, y);
            let src = original.get_pixel(x, y).0.map(|v| f32::from(v) / 255.0);
            let out = if matte_only {
                if matte_in_alpha {
                    [matte; 4]
                } else {
                    [matte, matte, matte, 1.0]
                }
            } else {
                match display {
                    0 => {
                        let c = colors.map(|v| v * (1.0 - 0.5 * matte) + 0.5 * matte);
                        [c[0], c[1], c[2], 1.0]
                    }
                    1 => src.map(|v| v * matte),
                    _ => [
                        src[0] * (1.0 - 0.5 * matte) + 0.5 * matte * src[3],
                        src[1] * (1.0 - 0.5 * matte) + 0.5 * matte * src[3],
                        src[2] * (1.0 - 0.5 * matte),
                        src[3],
                    ],
                }
            };
            let out = out.map(|v| (v.clamp(0.0, 1.0) * 255.0).round() as u8);
            image.put_pixel(x, y, Rgba(out));
        }
    }
}
