//! CPU approximations of common After Effects effects, adjustment layers,
//! Mesh Warp and Puppet pins, all deterministic and time-sampled.

use image::{Rgba, RgbaImage};
use osb_api::after_effects::{AeEffect, AeMeshWarp, AePuppet};
use osb_api::RgbaColor;

use crate::compose::{apply_drop_shadow, DropShadow};

pub(crate) fn lower(value: &str) -> String {
    value.to_ascii_lowercase()
}

pub(crate) fn number_of(value: &serde_json::Value) -> Option<f64> {
    match value {
        serde_json::Value::Number(number) => number.as_f64(),
        serde_json::Value::Array(items) => items.iter().find_map(number_of),
        serde_json::Value::String(text) => text.trim().parse::<f64>().ok(),
        _ => None,
    }
}

pub(crate) fn number_vec(value: &serde_json::Value) -> Vec<f64> {
    match value {
        serde_json::Value::Array(items) => items.iter().filter_map(number_of).collect(),
        _ => number_of(value).into_iter().collect(),
    }
}

pub(crate) fn hex_rgba(text: &str) -> Option<[f64; 4]> {
    let raw = text.trim().trim_start_matches('#');
    if raw.len() < 6 || !raw.is_ascii() {
        return None;
    }
    let byte = |index: usize| u8::from_str_radix(&raw[index..index + 2], 16).ok();
    let alpha = if raw.len() >= 8 {
        f64::from(byte(6)?) / 255.0
    } else {
        1.0
    };
    Some([
        f64::from(byte(0)?) / 255.0,
        f64::from(byte(2)?) / 255.0,
        f64::from(byte(4)?) / 255.0,
        alpha,
    ])
}

fn easing_of(value: &serde_json::Value) -> Option<osb_api::OsbEasing> {
    let name = match value {
        serde_json::Value::String(name) => name.clone(),
        serde_json::Value::Object(map) => map
            .get("name")
            .or_else(|| map.get("kind"))
            .and_then(serde_json::Value::as_str)?
            .to_string(),
        _ => return None,
    };
    serde_json::from_value(serde_json::Value::String(name)).ok()
}

fn bezier_of(value: &serde_json::Value) -> Option<osb_api::CubicBezierEasing> {
    let number = |value: &serde_json::Value, key: &str| -> Option<f64> {
        value.get(key).and_then(serde_json::Value::as_f64)
    };
    let points: Vec<f64> = match value {
        serde_json::Value::Object(map) => {
            let x1 = number(value, "x1")?;
            let y1 = number(value, "y1")?;
            let x2 = number(value, "x2")?;
            let y2 = number(value, "y2")?;
            let intensity = map
                .get("intensity")
                .and_then(serde_json::Value::as_f64)
                .unwrap_or(1.0);
            return Some(osb_api::CubicBezierEasing::with_intensity(
                x1, y1, x2, y2, intensity,
            ));
        }
        serde_json::Value::Array(items) if items.len() >= 4 => items
            .iter()
            .take(4)
            .map(serde_json::Value::as_f64)
            .collect::<Option<Vec<f64>>>()?,
        _ => return None,
    };
    Some(osb_api::CubicBezierEasing::new(
        points[0], points[1], points[2], points[3],
    ))
}

fn key_eased_progress(key: &serde_json::Value, linear: f64) -> f64 {
    let hold = key
        .get("hold")
        .and_then(serde_json::Value::as_bool)
        .unwrap_or(false)
        || key
            .get("outInterpolation")
            .or_else(|| key.get("out_interpolation"))
            .and_then(serde_json::Value::as_str)
            .is_some_and(|value| value.eq_ignore_ascii_case("hold"));
    if hold {
        return 0.0;
    }
    if let Some(bezier) = key
        .get("bezier")
        .or_else(|| key.get("cubicBezier"))
        .and_then(bezier_of)
    {
        return bezier.apply(linear);
    }
    if let Some(easing) = key
        .get("easing")
        .or_else(|| key.get("interpolation"))
        .and_then(easing_of)
    {
        return easing.apply(linear as f32) as f64;
    }
    linear
}

/// Sample a stored parameter that may be a scalar, numeric array, hex string
/// or a keyed array `[{time, value, easing, bezier, hold}]`.
pub(crate) fn sample_param(value: &serde_json::Value, time_ms: f64) -> serde_json::Value {
    let serde_json::Value::Array(items) = value else {
        return value.clone();
    };
    if items.is_empty() {
        return serde_json::Value::Null;
    }
    let keyed = items.iter().all(|item| {
        item.as_object()
            .is_some_and(|map| map.contains_key("time") && map.contains_key("value"))
    }) && items.first().and_then(|item| item.get("time")).is_some();
    if !keyed {
        return value.clone();
    }
    let mut keys: Vec<(f64, &serde_json::Value, &serde_json::Value)> = items
        .iter()
        .filter_map(|item| Some((item.get("time")?.as_f64()?, item.get("value")?, item)))
        .collect();
    keys.sort_by(|a, b| a.0.total_cmp(&b.0));
    let first = keys[0];
    if time_ms <= first.0 {
        return first.1.clone();
    }
    let last = keys[keys.len() - 1];
    if time_ms >= last.0 {
        return last.1.clone();
    }
    for pair in keys.windows(2) {
        if time_ms <= pair[1].0 {
            let span = (pair[1].0 - pair[0].0).max(1e-9);
            let linear = ((time_ms - pair[0].0) / span).clamp(0.0, 1.0);
            let t = key_eased_progress(pair[0].2, linear);
            return blend_param(pair[0].1, pair[1].1, t);
        }
    }
    last.1.clone()
}

fn blend_param(a: &serde_json::Value, b: &serde_json::Value, t: f64) -> serde_json::Value {
    if let (Some(a_text), Some(b_text)) = (a.as_str(), b.as_str()) {
        if let (Some(a), Some(b)) = (hex_rgba(a_text), hex_rgba(b_text)) {
            let blend = |x: f64, y: f64| x + (y - x) * t;
            return serde_json::json!(format!(
                "#{:02x}{:02x}{:02x}",
                (blend(a[0], b[0]) * 255.0).round() as u8,
                (blend(a[1], b[1]) * 255.0).round() as u8,
                (blend(a[2], b[2]) * 255.0).round() as u8
            ));
        }
        return a.clone();
    }
    let (Some(a_numbers), Some(b_numbers)) = (numbers(a), numbers(b)) else {
        return a.clone();
    };
    if a_numbers.len() == 1 && b_numbers.len() == 1 {
        return serde_json::json!(a_numbers[0] + (b_numbers[0] - a_numbers[0]) * t);
    }
    let len = a_numbers.len().min(b_numbers.len());
    let out: Vec<f64> = (0..len)
        .map(|index| a_numbers[index] + (b_numbers[index] - a_numbers[index]) * t)
        .collect();
    serde_json::json!(out)
}

fn numbers(value: &serde_json::Value) -> Option<Vec<f64>> {
    match value {
        serde_json::Value::Number(number) => number.as_f64().map(|value| vec![value]),
        serde_json::Value::Array(items) => {
            let out: Vec<f64> = items.iter().filter_map(number_of).collect();
            (!out.is_empty()).then_some(out)
        }
        _ => None,
    }
}

/// A sampled parameter lookup across `params`, `param_definitions` and
/// `defaults` by match-name or display-name hints.
pub(crate) fn find_param(
    effect: &AeEffect,
    hints: &[&str],
    index: Option<usize>,
    time_ms: f64,
) -> Option<serde_json::Value> {
    // Exact semantic names win over numeric suffix hints so a raw parameter
    // such as `ADBE Gamma/Pedestal/Gain2-0002` cannot shadow a synthesized
    // `color`/`opacity` parameter.
    let search = |matches: &dyn Fn(&str) -> bool| -> Option<serde_json::Value> {
        if let Some(params) = effect
            .params
            .as_ref()
            .and_then(serde_json::Value::as_object)
        {
            for (key, value) in params {
                if matches(key) {
                    let sampled = sample_param(value, time_ms);
                    if !sampled.is_null() {
                        return Some(sampled);
                    }
                }
            }
        }
        if let Some(definitions) = effect
            .param_definitions
            .as_ref()
            .and_then(serde_json::Value::as_array)
        {
            for (position, definition) in definitions.iter().enumerate() {
                let match_name = definition
                    .get("matchName")
                    .and_then(serde_json::Value::as_str);
                let name = definition.get("name").and_then(serde_json::Value::as_str);
                let matches_hint = match_name.is_some_and(matches) || name.is_some_and(matches);
                let matches_index = index.is_some_and(|index| index == position);
                if !matches_hint && !matches_index {
                    continue;
                }
                if let Some(value) = definition.get("value") {
                    let sampled = sample_param(value, time_ms);
                    if !sampled.is_null() {
                        return Some(sampled);
                    }
                }
                if let Some(default) = definition.get("default") {
                    let sampled = sample_param(default, time_ms);
                    if !sampled.is_null() {
                        return Some(sampled);
                    }
                }
            }
        }
        if let Some(defaults) = effect
            .defaults
            .as_ref()
            .and_then(serde_json::Value::as_object)
        {
            for (key, value) in defaults {
                if matches(key) {
                    let sampled = sample_param(value, time_ms);
                    if !sampled.is_null() {
                        return Some(sampled);
                    }
                }
            }
        }
        None
    };
    let exact = |key: &str| {
        let key = lower(key);
        hints.iter().any(|hint| key == *hint)
    };
    if let Some(value) = search(&exact) {
        return Some(value);
    }
    let contains = |key: &str| {
        let key = lower(key);
        hints.iter().any(|hint| key.contains(hint))
    };
    search(&contains)
}

pub(crate) fn param_number(
    effect: &AeEffect,
    hints: &[&str],
    index: Option<usize>,
    time_ms: f64,
    default: f64,
) -> f64 {
    find_param(effect, hints, index, time_ms)
        .and_then(|value| number_of(&value))
        .filter(|value| value.is_finite())
        .unwrap_or(default)
}

pub(crate) fn param_bool(effect: &AeEffect, hints: &[&str], time_ms: f64, default: bool) -> bool {
    find_param(effect, hints, None, time_ms).map_or(default, |value| match value {
        serde_json::Value::Bool(flag) => flag,
        other => number_of(&other).is_some_and(|number| number != 0.0),
    })
}

/// Sample a string parameter (popup names, channel names, selection text).
pub(crate) fn param_string(
    effect: &AeEffect,
    hints: &[&str],
    time_ms: f64,
    default: &str,
) -> String {
    let Some(value) = find_param(effect, hints, None, time_ms) else {
        return default.to_string();
    };
    match value {
        serde_json::Value::String(text) => text,
        serde_json::Value::Number(number) => number.to_string(),
        serde_json::Value::Bool(flag) => flag.to_string(),
        _ => default.to_string(),
    }
}

/// Sample an enum/popup parameter, accepting a zero-based index or one of the option names
/// (case-insensitive, ignoring spaces/hyphens/underscores).
pub(crate) fn param_enum(
    effect: &AeEffect,
    hints: &[&str],
    time_ms: f64,
    options: &[&str],
    default: u32,
) -> u32 {
    let normalize = |text: &str| -> String {
        text.chars()
            .filter(|ch| ch.is_ascii_alphanumeric())
            .flat_map(char::to_lowercase)
            .collect()
    };
    let Some(value) = find_param(effect, hints, None, time_ms) else {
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
            let normalized = normalize(trimmed);
            options
                .iter()
                .position(|option| normalize(option) == normalized)
                .map(|index| index as u32)
                .unwrap_or(default)
        }
        _ => default,
    }
}

pub(crate) fn param_color(
    effect: &AeEffect,
    hints: &[&str],
    time_ms: f64,
    default: [f64; 4],
) -> [f64; 4] {
    let Some(value) = find_param(effect, hints, None, time_ms) else {
        return default;
    };
    if let Some(text) = value.as_str() {
        return hex_rgba(text).unwrap_or(default);
    }
    let values = number_vec(&value);
    if values.len() < 3 {
        return default;
    }
    let scaled = values.iter().any(|channel| *channel > 1.000_001);
    let norm = |channel: f64| {
        if scaled {
            (channel / 255.0).clamp(0.0, 1.0)
        } else {
            channel.clamp(0.0, 1.0)
        }
    };
    [
        norm(values[0]),
        norm(values[1]),
        norm(values[2]),
        values.get(3).map_or(1.0, |alpha| norm(*alpha)),
    ]
}

/// Whether an effect parameter looks keyed/animated in the stored JSON.
pub(crate) fn effect_params_animated(effect: &AeEffect) -> bool {
    fn value_animated(value: &serde_json::Value) -> bool {
        match value {
            serde_json::Value::Array(items) => {
                items.iter().all(|item| {
                    item.as_object()
                        .is_some_and(|map| map.contains_key("time") && map.contains_key("value"))
                }) && items.len() > 1
            }
            serde_json::Value::Object(map) => map.values().any(value_animated),
            _ => false,
        }
    }
    let animated_map = |value: &Option<serde_json::Value>| {
        value
            .as_ref()
            .and_then(serde_json::Value::as_object)
            .is_some_and(|map| map.values().any(value_animated))
    };
    let animated_defs = effect
        .param_definitions
        .as_ref()
        .and_then(serde_json::Value::as_array)
        .is_some_and(|items| {
            items.iter().any(|item| {
                item.get("animated")
                    .and_then(serde_json::Value::as_bool)
                    .unwrap_or(false)
                    || item.get("value").is_some_and(value_animated)
            })
        });
    animated_map(&effect.params) || animated_map(&effect.defaults) || animated_defs
}

fn hsv_from_rgb(rgb: [f64; 3]) -> [f64; 3] {
    let [r, g, b] = rgb;
    let max = r.max(g).max(b);
    let min = r.min(g).min(b);
    let l = (max + min) / 2.0;
    if (max - min).abs() < 1e-12 {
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

fn rgb_from_hsv(hsl: [f64; 3]) -> [f64; 3] {
    let [h, s, l] = hsl;
    if s <= 1e-12 {
        return [l, l, l];
    }
    let q = if l < 0.5 {
        l * (1.0 + s)
    } else {
        l + s - l * s
    };
    let p = 2.0 * l - q;
    let channel = |mut t: f64| {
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
    [channel(h + 1.0 / 3.0), channel(h), channel(h - 1.0 / 3.0)]
}

/// Gamma/Pedestal/Gain is aliased to Fill for storyboard colour commands; its
/// raw `-0002`/`-0005` keys are channel gammas, not Fill colour/opacity.
pub(crate) fn gamma_gain_alias(effect: &AeEffect) -> bool {
    lower(&effect.match_name).contains("gamma/pedestal/gain")
}

fn apply_fill(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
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
        let opacity = param_number(effect, &["opacity", "0005"], None, time_ms, 100.0);
        if opacity > 1.0 {
            opacity / 100.0
        } else {
            opacity
        }
    }
    .clamp(0.0, 1.0);
    for pixel in image.pixels_mut() {
        if pixel[3] == 0 {
            continue;
        }
        let mix = |current: u8, target: f64| {
            (f64::from(current) + (target * 255.0 - f64::from(current)) * opacity)
                .round()
                .clamp(0.0, 255.0) as u8
        };
        pixel[0] = mix(pixel[0], color[0]);
        pixel[1] = mix(pixel[1], color[1]);
        pixel[2] = mix(pixel[2], color[2]);
    }
}

fn apply_tint(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let black = param_color(
        effect,
        &["black", "map black", "0001"],
        time_ms,
        [0.0, 0.0, 0.0, 1.0],
    );
    let white = param_color(
        effect,
        &["white", "map white", "0002"],
        time_ms,
        [1.0, 1.0, 1.0, 1.0],
    );
    let amount = param_number(
        effect,
        &["amount to tint", "amount", "0003"],
        None,
        time_ms,
        100.0,
    );
    let amount = if amount > 1.0 { amount / 100.0 } else { amount }.clamp(0.0, 1.0);
    for pixel in image.pixels_mut() {
        let luma = (0.2126 * f64::from(pixel[0])
            + 0.7152 * f64::from(pixel[1])
            + 0.0722 * f64::from(pixel[2]))
            / 255.0;
        let mut channels = [0u8; 3];
        for (index, slot) in channels.iter_mut().enumerate() {
            let mapped = (black[index] + (white[index] - black[index]) * luma) * 255.0;
            *slot = (f64::from(pixel[index]) + (mapped - f64::from(pixel[index])) * amount)
                .round()
                .clamp(0.0, 255.0) as u8;
        }
        pixel[0] = channels[0];
        pixel[1] = channels[1];
        pixel[2] = channels[2];
    }
}

fn apply_invert(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let blend = param_number(
        effect,
        &["blend with original", "blend", "amount"],
        None,
        time_ms,
        100.0,
    );
    let blend = if blend > 1.0 { blend / 100.0 } else { blend }.clamp(0.0, 1.0);
    for pixel in image.pixels_mut() {
        for channel in 0..3 {
            let inverted = 255.0 - f64::from(pixel[channel]);
            pixel[channel] = (f64::from(pixel[channel])
                + (inverted - f64::from(pixel[channel])) * blend)
                .round()
                .clamp(0.0, 255.0) as u8;
        }
    }
}

fn apply_brightness_contrast(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let brightness = param_number(effect, &["brightness", "0001"], Some(0), time_ms, 0.0);
    let contrast = param_number(effect, &["contrast", "0002"], Some(1), time_ms, 0.0);
    let brightness = if brightness.abs() <= 2.0 {
        brightness
    } else {
        brightness / 100.0
    };
    let contrast = if contrast.abs() <= 2.0 {
        contrast
    } else {
        contrast / 100.0
    };
    let factor = (259.0 * (contrast * 255.0 + 255.0)) / (255.0 * (259.0 - contrast * 255.0));
    for pixel in image.pixels_mut() {
        for channel in 0..3 {
            let adjusted = f64::from(pixel[channel]) + brightness * 255.0;
            pixel[channel] = (factor * (adjusted - 128.0) + 128.0)
                .round()
                .clamp(0.0, 255.0) as u8;
        }
    }
}

fn apply_levels(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let input_black = param_number(
        effect,
        &["input black", "inputblack", "0002"],
        None,
        time_ms,
        0.0,
    );
    let input_white = param_number(
        effect,
        &["input white", "inputwhite", "0003"],
        None,
        time_ms,
        255.0,
    );
    let gamma = param_number(effect, &["gamma", "0004"], None, time_ms, 1.0).max(0.01);
    let output_black = param_number(
        effect,
        &["output black", "outputblack", "0006"],
        None,
        time_ms,
        0.0,
    );
    let output_white = param_number(
        effect,
        &["output white", "outputwhite", "0007"],
        None,
        time_ms,
        255.0,
    );
    let span = (input_white - input_black).max(1e-6);
    for pixel in image.pixels_mut() {
        for channel in 0..3 {
            let mut value = (f64::from(pixel[channel]) - input_black) / span;
            value = value.clamp(0.0, 1.0).powf(1.0 / gamma);
            pixel[channel] = (output_black + (output_white - output_black) * value)
                .round()
                .clamp(0.0, 255.0) as u8;
        }
    }
}

fn apply_curves(image: &mut RgbaImage, effect: &AeEffect) {
    let Some(curves) = &effect.curves else {
        return;
    };
    let lut = |points: &[osb_api::after_effects::AeCurvePoint]| -> Option<[u8; 256]> {
        if points.len() < 2 {
            return None;
        }
        let mut lut = [0u8; 256];
        let mut sorted: Vec<(f64, f64)> = points
            .iter()
            .map(|point| (f64::from(point.x), f64::from(point.y)))
            .collect();
        sorted.sort_by(|a, b| a.0.total_cmp(&b.0));
        for (index, slot) in lut.iter_mut().enumerate() {
            let x = index as f64;
            let y = if x <= sorted[0].0 {
                sorted[0].1
            } else if x >= sorted[sorted.len() - 1].0 {
                sorted[sorted.len() - 1].1
            } else {
                sorted
                    .windows(2)
                    .find(|pair| x <= pair[1].0)
                    .map(|pair| {
                        let span = (pair[1].0 - pair[0].0).max(1e-9);
                        pair[0].1 + (pair[1].1 - pair[0].1) * ((x - pair[0].0) / span)
                    })
                    .unwrap_or(sorted[sorted.len() - 1].1)
            };
            *slot = y.round().clamp(0.0, 255.0) as u8;
        }
        Some(lut)
    };
    let luts: Vec<Option<[u8; 256]>> = curves.curves.iter().map(|points| lut(points)).collect();
    let channel_lut = |channel: usize| -> Option<[u8; 256]> {
        if luts.len() >= 4 {
            luts.get(channel + 1).copied().flatten().or(luts[0])
        } else {
            luts.first().copied().flatten()
        }
    };
    for pixel in image.pixels_mut() {
        for channel in 0..3 {
            if let Some(lut) = channel_lut(channel) {
                pixel[channel] = lut[usize::from(pixel[channel])];
            }
        }
    }
}

fn apply_hue_saturation(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let master = effect
        .hue_saturation
        .as_ref()
        .map(|data| data.master.clone())
        .unwrap_or_default();
    let hue = master
        .first()
        .map(|value| *value as f64)
        .unwrap_or_else(|| {
            param_number(effect, &["master hue", "hue", "0001"], None, time_ms, 0.0)
        });
    let saturation = master.get(1).map(|value| *value as f64).unwrap_or_else(|| {
        param_number(
            effect,
            &["master saturation", "saturation", "0002"],
            None,
            time_ms,
            0.0,
        )
    });
    let lightness = master.get(2).map(|value| *value as f64).unwrap_or_else(|| {
        param_number(
            effect,
            &["master lightness", "lightness", "0003"],
            None,
            time_ms,
            0.0,
        )
    });
    let hue_shift = hue / 360.0;
    let sat_shift = saturation / 100.0;
    let light_shift = lightness / 100.0;
    for pixel in image.pixels_mut() {
        let [h, s, l] = hsv_from_rgb([
            f64::from(pixel[0]) / 255.0,
            f64::from(pixel[1]) / 255.0,
            f64::from(pixel[2]) / 255.0,
        ]);
        let adjusted = [
            (h + hue_shift).rem_euclid(1.0),
            (s * (1.0 + sat_shift)).clamp(0.0, 1.0),
            (l + light_shift).clamp(0.0, 1.0),
        ];
        let rgb = rgb_from_hsv(adjusted);
        for channel in 0..3 {
            pixel[channel] = (rgb[channel] * 255.0).round().clamp(0.0, 255.0) as u8;
        }
    }
}

fn apply_exposure(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64) {
    let exposure = param_number(
        effect,
        &["master exposure", "exposure", "0001"],
        None,
        time_ms,
        0.0,
    );
    let factor = 2.0_f64.powf(exposure);
    let offset = param_number(effect, &["offset", "0002"], None, time_ms, 0.0);
    let gamma = param_number(effect, &["gamma", "0003"], None, time_ms, 1.0).max(0.01);
    for pixel in image.pixels_mut() {
        for channel in 0..3 {
            let value = (f64::from(pixel[channel]) / 255.0 * factor + offset).max(0.0);
            pixel[channel] = (value.powf(1.0 / gamma) * 255.0).round().clamp(0.0, 255.0) as u8;
        }
    }
}

fn apply_blur(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64, scale: f64) {
    let radius = param_number(
        effect,
        &["blurriness", "radius", "blur", "0001"],
        None,
        time_ms,
        5.0,
    );
    let sigma = (radius.max(0.0) * scale / 2.0).clamp(0.0, 200.0) as f32;
    if sigma > 0.05 {
        *image = image::imageops::blur(image, sigma);
    }
}

fn apply_glow(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64, scale: f64) {
    let threshold = param_number(
        effect,
        &["glow threshold", "threshold", "0002"],
        None,
        time_ms,
        50.0,
    );
    let threshold = if threshold > 1.0 {
        threshold / 100.0
    } else {
        threshold
    }
    .clamp(0.0, 1.0);
    let radius = param_number(
        effect,
        &["glow radius", "radius", "0003"],
        None,
        time_ms,
        25.0,
    );
    let intensity = param_number(
        effect,
        &["glow intensity", "intensity", "0004"],
        None,
        time_ms,
        100.0,
    );
    let intensity = if intensity > 1.0 {
        intensity / 100.0
    } else {
        intensity
    }
    .clamp(0.0, 2.0);
    let mut glow = RgbaImage::new(image.width(), image.height());
    for (x, y, pixel) in image.enumerate_pixels() {
        let luma = (0.2126 * f64::from(pixel[0])
            + 0.7152 * f64::from(pixel[1])
            + 0.0722 * f64::from(pixel[2]))
            / 255.0;
        if luma >= threshold && pixel[3] > 0 {
            let boost = ((luma - threshold) / (1.0 - threshold).max(1e-6)).clamp(0.0, 1.0);
            glow.put_pixel(
                x,
                y,
                Rgba([
                    (f64::from(pixel[0]) * boost).round() as u8,
                    (f64::from(pixel[1]) * boost).round() as u8,
                    (f64::from(pixel[2]) * boost).round() as u8,
                    255,
                ]),
            );
        }
    }
    let sigma = (radius * scale / 2.0).clamp(0.5, 120.0) as f32;
    let blurred = image::imageops::blur(&glow, sigma);
    for (bottom, top) in image.pixels_mut().zip(blurred.pixels()) {
        if top[3] == 0 {
            continue;
        }
        for channel in 0..3 {
            let add = f64::from(top[channel]) * intensity;
            bottom[channel] = (f64::from(bottom[channel]) + add).round().clamp(0.0, 255.0) as u8;
        }
        bottom[3] = bottom[3].max(top[3]);
    }
}

fn apply_drop_shadow_effect(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64, scale: f64) {
    let distance = param_number(effect, &["distance", "0002"], None, time_ms, 4.0);
    let angle = param_number(
        effect,
        &["direction", "angle", "0001"],
        None,
        time_ms,
        135.0,
    );
    let softness = param_number(effect, &["softness", "blur", "0004"], None, time_ms, 2.0);
    let opacity = param_number(effect, &["opacity", "0003"], None, time_ms, 50.0);
    let opacity = if opacity > 1.0 {
        opacity / 100.0
    } else {
        opacity
    }
    .clamp(0.0, 1.0);
    let color = param_color(effect, &["color"], time_ms, [0.0, 0.0, 0.0, 1.0]);
    let radians = angle.to_radians();
    *image = apply_drop_shadow(
        image,
        &DropShadow {
            color: RgbaColor {
                r: (color[0] * 255.0).round() as u8,
                g: (color[1] * 255.0).round() as u8,
                b: (color[2] * 255.0).round() as u8,
                a: (color[3] * 255.0).round() as u8,
            },
            offset: effects_vec(
                radians.cos() * distance * scale,
                radians.sin() * distance * scale,
            ),
            blur: (softness * scale).max(0.5),
            spread: 0.0,
            opacity,
        },
    );
}

fn hash_noise(seed: u64, x: u64, y: u64) -> f64 {
    let mut value = seed
        .wrapping_add(x.wrapping_mul(0x9e37_79b9_7f4a_7c15))
        .wrapping_add(y.wrapping_mul(0xbf58_476d_1ce4_e5b9));
    value = (value ^ (value >> 30)).wrapping_mul(0xbf58_476d_1ce4_e5b9);
    value = (value ^ (value >> 27)).wrapping_mul(0x94d0_49bb_1331_11eb);
    value ^= value >> 31;
    ((value >> 11) as f64) / ((1u64 << 53) as f64)
}

fn value_noise(seed: u64, x: f64, y: f64) -> f64 {
    let x0 = x.floor() as i64;
    let y0 = y.floor() as i64;
    let fx = x - x.floor();
    let fy = y - y.floor();
    let smooth = |t: f64| t * t * (3.0 - 2.0 * t);
    let sx = smooth(fx);
    let sy = smooth(fy);
    let corner = |dx: i64, dy: i64| hash_noise(seed, (x0 + dx) as u64, (y0 + dy) as u64);
    let top = corner(0, 0) * (1.0 - sx) + corner(1, 0) * sx;
    let bottom = corner(0, 1) * (1.0 - sx) + corner(1, 1) * sx;
    top * (1.0 - sy) + bottom * sy
}

fn apply_noise(image: &mut RgbaImage, effect: &AeEffect, time_ms: f64, fractal: bool) {
    let amount = param_number(
        effect,
        &["amount of noise", "amount", "strength"],
        None,
        time_ms,
        10.0,
    );
    let amount = if amount > 1.0 { amount / 100.0 } else { amount }.clamp(0.0, 1.0);
    let mono = param_bool(
        effect,
        &["use color noise", "monochrome"],
        time_ms,
        !fractal,
    );
    let animated = effect_params_animated(effect);
    let seed = param_number(effect, &["random seed", "seed"], None, time_ms, 0.0) as u64
        ^ if animated {
            (time_ms * 1000.0).round() as u64
        } else {
            0
        };
    let evolution = param_number(effect, &["evolution", "offset"], None, time_ms, 0.0);
    let contrast = param_number(effect, &["contrast", "brightness"], None, time_ms, 100.0);
    let contrast = if contrast > 1.0 {
        contrast / 100.0
    } else {
        contrast
    }
    .clamp(0.0, 2.0);
    let scale_noise = param_number(effect, &["scale", "size"], None, time_ms, 80.0).max(1.0);
    for (x, y, pixel) in image.enumerate_pixels_mut() {
        let sample = |channel: u64| -> f64 {
            if fractal {
                let mut total = 0.0;
                let mut amplitude = 1.0;
                let mut frequency = 1.0 / scale_noise;
                let mut norm = 0.0;
                for octave in 0..4u64 {
                    total += value_noise(
                        seed ^ channel ^ octave.wrapping_mul(31),
                        (x as f64 + evolution) * frequency,
                        (y as f64 + evolution * 0.5) * frequency,
                    ) * amplitude;
                    norm += amplitude;
                    amplitude *= 0.5;
                    frequency *= 2.0;
                }
                (total / norm) * contrast
            } else {
                hash_noise(seed ^ channel, x as u64, y as u64)
            }
        };
        if mono {
            let noise = (sample(0) * contrast - 0.5) * 2.0 * amount;
            for channel in 0..3 {
                pixel[channel] = (f64::from(pixel[channel]) + noise * 255.0)
                    .round()
                    .clamp(0.0, 255.0) as u8;
            }
        } else {
            for channel in 0..3u64 {
                let noise = (sample(channel) * contrast - 0.5) * 2.0 * amount;
                pixel[channel as usize] = (f64::from(pixel[channel as usize]) + noise * 255.0)
                    .round()
                    .clamp(0.0, 255.0) as u8;
            }
        }
    }
}

fn apply_mesh_warp(image: &mut RgbaImage, mesh: &AeMeshWarp) -> Option<()> {
    let cols = mesh.columns as usize + 1;
    let rows = mesh.rows as usize + 1;
    if cols < 2 || rows < 2 || mesh.vertices.len() < cols * rows {
        return None;
    }
    let (width, height) = image.dimensions();
    let points: Vec<[f64; 2]> = mesh
        .vertices
        .iter()
        .take(cols * rows)
        .map(|vertex| {
            [
                vertex.position.first().copied().unwrap_or(0.0),
                vertex.position.get(1).copied().unwrap_or(0.0),
            ]
        })
        .collect();
    let normalized = points
        .iter()
        .all(|point| point[0] >= -0.5 && point[0] <= 1.5 && point[1] >= -0.5 && point[1] <= 1.5);
    let convert = |point: [f64; 2]| -> [f64; 2] {
        if normalized {
            point
        } else {
            [
                point[0] / f64::from(width.max(1)),
                point[1] / f64::from(height.max(1)),
            ]
        }
    };
    let bitmap = image.clone();
    let sample = |x: f64, y: f64| -> Rgba<u8> {
        let x = x.clamp(0.0, (width.saturating_sub(1)) as f64);
        let y = y.clamp(0.0, (height.saturating_sub(1)) as f64);
        let x0 = x.floor() as u32;
        let y0 = y.floor() as u32;
        let x1 = (x0 + 1).min(width.saturating_sub(1));
        let y1 = (y0 + 1).min(height.saturating_sub(1));
        let fx = x - f64::from(x0);
        let fy = y - f64::from(y0);
        let c = |px: u32, py: u32| bitmap.get_pixel(px, py);
        let mut out = [0u8; 4];
        for (channel, slot) in out.iter_mut().enumerate() {
            let top =
                f64::from(c(x0, y0)[channel]) * (1.0 - fx) + f64::from(c(x1, y0)[channel]) * fx;
            let bottom =
                f64::from(c(x0, y1)[channel]) * (1.0 - fx) + f64::from(c(x1, y1)[channel]) * fx;
            *slot = (top * (1.0 - fy) + bottom * fy).round().clamp(0.0, 255.0) as u8;
        }
        Rgba(out)
    };
    for y in 0..height {
        for x in 0..width {
            let u = if width > 1 {
                f64::from(x) / f64::from(width - 1)
            } else {
                0.0
            };
            let v = if height > 1 {
                f64::from(y) / f64::from(height - 1)
            } else {
                0.0
            };
            let gx = u * mesh.columns as f64;
            let gy = v * mesh.rows as f64;
            let cx = (gx.floor() as usize).min(cols - 2);
            let cy = (gy.floor() as usize).min(rows - 2);
            let fx = gx - cx as f64;
            let fy = gy - cy as f64;
            let corner = |dx: usize, dy: usize| -> [f64; 2] {
                let px = cx + dx;
                let py = cy + dy;
                let absolute = convert(points[py * cols + px]);
                [
                    absolute[0] - px as f64 / mesh.columns as f64,
                    absolute[1] - py as f64 / mesh.rows as f64,
                ]
            };
            let lerp = |a: [f64; 2], b: [f64; 2], t: f64| {
                [a[0] + (b[0] - a[0]) * t, a[1] + (b[1] - a[1]) * t]
            };
            let top = lerp(corner(0, 0), corner(1, 0), fx);
            let bottom = lerp(corner(0, 1), corner(1, 1), fx);
            let offset = lerp(top, bottom, fy);
            let source_u = (u - offset[0]).clamp(0.0, 1.0);
            let source_v = (v - offset[1]).clamp(0.0, 1.0);
            image.put_pixel(
                x,
                y,
                sample(
                    source_u * f64::from(width.saturating_sub(1)),
                    source_v * f64::from(height.saturating_sub(1)),
                ),
            );
        }
    }
    Some(())
}

/// Apply one of the original CPU effect families. Returns `false` when the
/// label is not handled here (newer effects live in `more_effects`).
pub(crate) fn apply_known_cpu_effect(
    image: &mut RgbaImage,
    effect: &AeEffect,
    time_ms: f64,
    scale: f64,
) -> bool {
    let label = lower(&format!(
        "{} {} {}",
        effect.match_name,
        effect.effect_type,
        effect.display_name.clone().unwrap_or_default()
    ));
    if let Some(mesh) = &effect.mesh_warp {
        if apply_mesh_warp(image, mesh).is_some() && label.contains("mesh") {
            return true;
        }
    }
    if label.contains("fill") {
        apply_fill(image, effect, time_ms);
    } else if label.contains("tint") && !label.contains("tritone") {
        apply_tint(image, effect, time_ms);
    } else if label.contains("invert") {
        apply_invert(image, effect, time_ms);
    } else if label.contains("brightness") || label.contains("contrast") {
        apply_brightness_contrast(image, effect, time_ms);
    } else if label.contains("levels") {
        apply_levels(image, effect, time_ms);
    } else if label.contains("curves") || effect.curves.is_some() {
        apply_curves(image, effect);
    } else if label.contains("hue")
        || label.contains("saturation")
        || effect.hue_saturation.is_some()
    {
        apply_hue_saturation(image, effect, time_ms);
    } else if label.contains("exposure") {
        apply_exposure(image, effect, time_ms);
    } else if label.contains("drop shadow") {
        apply_drop_shadow_effect(image, effect, time_ms, scale);
    } else if label.contains("glo") || label.contains("glow") {
        apply_glow(image, effect, time_ms, scale);
    } else if label.contains("blur") {
        apply_blur(image, effect, time_ms, scale);
    } else if label.contains("fractal noise") || label.contains("turbulent noise") {
        apply_noise(image, effect, time_ms, true);
    } else if label.contains("noise") || label.contains("grain") {
        apply_noise(image, effect, time_ms, false);
    } else {
        return false;
    }
    true
}

/// Apply Puppet pin displacement/starch/bend approximations to an image.
pub fn apply_puppet(image: &mut RgbaImage, puppet: &AePuppet, scale: f64) {
    if !puppet.enabled || puppet.pins.is_empty() {
        return;
    }
    let (width, height) = image.dimensions();
    if width == 0 || height == 0 {
        return;
    }
    let bitmap = image.clone();
    let max_dim = f64::from(width.max(height));
    let normalize = |position: &[f64]| -> Option<[f64; 2]> {
        let x = *position.first()?;
        let y = *position.get(1)?;
        if (-1.5..=1.5).contains(&x) && (-1.5..=1.5).contains(&y) {
            Some([x * f64::from(width), y * f64::from(height)])
        } else {
            Some([x * scale, y * scale])
        }
    };
    let pins: Vec<([f64; 2], [f64; 2], f64, f64)> = puppet
        .pins
        .iter()
        .filter_map(|pin| {
            let current = normalize(&pin.position)?;
            let rest = pin
                .rest_position
                .as_deref()
                .and_then(normalize)
                .unwrap_or(current);
            let radius = ((100.0 - pin.starch.clamp(0.0, 100.0)) / 100.0).max(0.05) * max_dim * 0.5;
            Some((rest, current, radius, pin.bend))
        })
        .collect();
    for y in 0..height {
        for x in 0..width {
            let mut source = [x as f64, y as f64];
            for (rest, current, radius, bend) in &pins {
                let dx = x as f64 - current[0];
                let dy = y as f64 - current[1];
                let dist2 = dx * dx + dy * dy;
                let weight = (-dist2 / (2.0 * radius * radius)).exp();
                if weight < 1e-4 {
                    continue;
                }
                let delta = [current[0] - rest[0], current[1] - rest[1]];
                let angle = bend.to_radians() * weight;
                let (sin, cos) = angle.sin_cos();
                let rotated = [
                    delta[0] * cos - delta[1] * sin,
                    delta[0] * sin + delta[1] * cos,
                ];
                source[0] -= rotated[0] * weight;
                source[1] -= rotated[1] * weight;
            }
            let sx = source[0].round().clamp(0.0, (width - 1) as f64) as u32;
            let sy = source[1].round().clamp(0.0, (height - 1) as f64) as u32;
            image.put_pixel(x, y, *bitmap.get_pixel(sx, sy));
        }
    }
}

/// Helper used by drop shadow offset construction.
pub(crate) fn effects_vec(x: f64, y: f64) -> osb_api::Vector2 {
    osb_api::Vector2 { x, y }
}
