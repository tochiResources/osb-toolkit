//! After Effects effects whose animated parameters map directly to native
//! storyboard commands (for example an animated `ADBE Fill` colour becomes a
//! `Color` command instead of a rasterized frame sequence).

use serde_json::Value;

use crate::animations::{CubicBezierEasing, OsbEasing};

use super::{AeChannel, AeEffect, AeKeyframe, AeLayer, AeLayerType};

fn lower(value: &str) -> String {
    value.to_ascii_lowercase()
}

/// Whether an effect is a native-command-mappable `ADBE Fill` effect.
pub fn is_native_fill_effect(effect: &AeEffect) -> bool {
    effect.enabled
        && (effect.match_name.eq_ignore_ascii_case("ADBE Fill")
            || effect.effect_type.eq_ignore_ascii_case("fill")
            || effect
                .display_name
                .as_deref()
                .is_some_and(|name| name.eq_ignore_ascii_case("fill")))
}

/// Gamma/Pedestal/Gain aliases the Fill effect for storyboard colour commands,
/// but its `-0002`/`-0005` parameters are Red Gamma and Green Gamma rather than
/// Fill colour/opacity. Never reinterpret those channels as Fill parameters.
fn is_gamma_gain(effect: &AeEffect) -> bool {
    effect
        .match_name
        .eq_ignore_ascii_case("ADBE Gamma/Pedestal/Gain2")
}

fn hints_match(key: &str, hints: &[&str]) -> bool {
    let key = lower(key);
    hints.iter().any(|hint| key == *hint || key.contains(hint))
}

fn find_param<'a>(effect: &'a AeEffect, hints: &[&str]) -> Option<&'a Value> {
    if let Some(params) = effect.params.as_ref().and_then(Value::as_object) {
        for (key, value) in params {
            if hints_match(key, hints) && !value.is_null() {
                return Some(value);
            }
        }
    }
    if let Some(definitions) = effect.param_definitions.as_ref().and_then(Value::as_array) {
        for definition in definitions {
            let match_name = definition.get("matchName").and_then(Value::as_str);
            let name = definition.get("name").and_then(Value::as_str);
            let matched = match_name.is_some_and(|name| hints_match(name, hints))
                || name.is_some_and(|name| hints_match(name, hints));
            if !matched {
                continue;
            }
            if let Some(value) = definition.get("value").filter(|value| !value.is_null()) {
                return Some(value);
            }
            if let Some(default) = definition.get("default").filter(|value| !value.is_null()) {
                return Some(default);
            }
        }
    }
    if let Some(defaults) = effect.defaults.as_ref().and_then(Value::as_object) {
        for (key, value) in defaults {
            if hints_match(key, hints) && !value.is_null() {
                return Some(value);
            }
        }
    }
    None
}

fn parse_easing(value: &Value) -> Option<OsbEasing> {
    let name = match value {
        Value::String(name) => name.clone(),
        Value::Object(map) => map
            .get("name")
            .or_else(|| map.get("kind"))
            .and_then(Value::as_str)?
            .to_string(),
        _ => return None,
    };
    serde_json::from_value(Value::String(name)).ok()
}

fn parse_bezier(value: &Value) -> Option<CubicBezierEasing> {
    match value {
        Value::Object(map) => {
            let number = |key: &str| map.get(key).and_then(Value::as_f64);
            let x1 = number("x1")?;
            let y1 = number("y1")?;
            let x2 = number("x2")?;
            let y2 = number("y2")?;
            let intensity = number("intensity").unwrap_or(1.0);
            Some(CubicBezierEasing::with_intensity(x1, y1, x2, y2, intensity))
        }
        Value::Array(items) if items.len() >= 4 => {
            let mut points = [0.0; 4];
            for (index, point) in points.iter_mut().enumerate() {
                *point = items[index].as_f64()?;
            }
            Some(CubicBezierEasing::new(
                points[0], points[1], points[2], points[3],
            ))
        }
        _ => None,
    }
}

fn keyed_items(value: &Value) -> Option<Vec<&Value>> {
    let items = value.as_array()?;
    let keyed = !items.is_empty()
        && items.iter().all(|item| {
            item.as_object()
                .is_some_and(|map| map.contains_key("time") && map.contains_key("value"))
        });
    keyed.then_some(items.iter().collect())
}

fn color_text(value: &Value) -> Option<String> {
    match value {
        Value::String(text) => Some(text.clone()),
        Value::Object(map) => {
            let values = ["r", "g", "b", "a"]
                .iter()
                .filter_map(|key| map.get(*key).and_then(Value::as_f64))
                .collect::<Vec<_>>();
            color_from_numbers(&values)
        }
        Value::Array(items) => {
            let values: Vec<f64> = if let Some(Value::Array(inner)) = items.first() {
                inner.iter().filter_map(Value::as_f64).collect()
            } else {
                items.iter().filter_map(Value::as_f64).collect()
            };
            if values.len() >= 4 {
                let scaled = values.iter().any(|value| *value > 1.000_001);
                let byte = |value: f64| {
                    let raw = if scaled { value } else { value * 255.0 };
                    raw.round().clamp(0.0, 255.0) as u8
                };
                return Some(format!(
                    "#{:02x}{:02x}{:02x}",
                    byte(values[1]),
                    byte(values[2]),
                    byte(values[3])
                ));
            }
            color_from_numbers(&values)
        }
        _ => None,
    }
}

fn color_from_numbers(values: &[f64]) -> Option<String> {
    if values.len() < 3 {
        return None;
    }
    let scaled = values.iter().any(|value| *value > 1.000_001);
    let byte = |value: f64| {
        let raw = if scaled { value } else { value * 255.0 };
        raw.round().clamp(0.0, 255.0) as u8
    };
    Some(format!(
        "#{:02x}{:02x}{:02x}",
        byte(values[0]),
        byte(values[1]),
        byte(values[2])
    ))
}

fn number_text(value: &Value, opacity: bool) -> Option<f64> {
    let number = value
        .as_f64()
        .or_else(|| value.as_array()?.first()?.as_f64())?;
    if !number.is_finite() {
        return None;
    }
    if opacity {
        if number > 1.000_001 {
            Some(number / 100.0)
        } else {
            Some(number)
        }
    } else {
        Some(number)
    }
}

fn key_easing(key: &Value) -> OsbEasing {
    key.get("easing")
        .and_then(parse_easing)
        .unwrap_or(OsbEasing::None)
}

fn key_bezier(key: &Value) -> Option<CubicBezierEasing> {
    key.get("bezier")
        .or_else(|| key.get("cubicBezier"))
        .and_then(parse_bezier)
}

fn key_hold(key: &Value) -> bool {
    key.get("hold").and_then(Value::as_bool).unwrap_or(false)
}

fn color_channel(effect: &AeEffect) -> Option<AeChannel> {
    let hints: &[&str] = if is_gamma_gain(effect) {
        &["color"]
    } else {
        &["color", "fill color", "0002"]
    };
    let value = find_param(effect, hints)?;
    let keyframes: Vec<AeKeyframe> = if let Some(items) = keyed_items(value) {
        let mut keys: Vec<AeKeyframe> = items
            .into_iter()
            .filter_map(|item| {
                let time = item.get("time").and_then(Value::as_f64)?;
                let text = color_text(item.get("value")?)?;
                Some(AeKeyframe {
                    time,
                    value: 0.0,
                    text: Some(text),
                    easing: key_easing(item),
                    bezier: key_bezier(item),
                    hold: key_hold(item),
                })
            })
            .collect();
        keys.sort_by(|a, b| a.time.total_cmp(&b.time));
        keys
    } else {
        vec![AeKeyframe {
            time: 0.0,
            value: 0.0,
            text: Some(color_text(value)?),
            ..AeKeyframe::default()
        }]
    };
    (!keyframes.is_empty()).then(|| AeChannel {
        property: "fillColor".to_string(),
        axis: String::new(),
        keyframes,
    })
}

fn opacity_channel(effect: &AeEffect) -> Option<AeChannel> {
    if is_gamma_gain(effect) {
        return None;
    }
    let value = find_param(effect, &["opacity", "0005"])?;
    let keyframes: Vec<AeKeyframe> = if let Some(items) = keyed_items(value) {
        let mut keys: Vec<AeKeyframe> = items
            .into_iter()
            .filter_map(|item| {
                let time = item.get("time").and_then(Value::as_f64)?;
                let parsed = number_text(item.get("value")?, true)?.clamp(0.0, 1.0);
                Some(AeKeyframe {
                    time,
                    value: parsed,
                    text: None,
                    easing: key_easing(item),
                    bezier: key_bezier(item),
                    hold: key_hold(item),
                })
            })
            .collect();
        keys.sort_by(|a, b| a.time.total_cmp(&b.time));
        keys
    } else {
        vec![AeKeyframe {
            time: 0.0,
            value: number_text(value, true)?.clamp(0.0, 1.0),
            ..AeKeyframe::default()
        }]
    };
    (!keyframes.is_empty()).then(|| AeChannel {
        property: "opacity".to_string(),
        axis: String::new(),
        keyframes,
    })
}

fn keyed_param_len(effect: &AeEffect, hints: &[&str]) -> usize {
    let Some(value) = find_param(effect, hints) else {
        return 0;
    };
    keyed_items(value).map_or(0, |items| items.len())
}

fn effect_native_animated(effect: &AeEffect) -> bool {
    let gamma = is_gamma_gain(effect);
    let hints: &[&str] = if gamma {
        &["color"]
    } else {
        &["color", "fill color", "0002"]
    };
    let color_keys = keyed_param_len(effect, hints);
    color_keys > 1
        || (gamma && color_keys > 0)
        || (!gamma && keyed_param_len(effect, &["opacity", "0005"]) > 1)
}

/// Adds native colour/opacity channels for animated `ADBE Fill` effects (and
/// Gamma/Pedestal/Gain colour aliases). Static Fill effects stay in the CPU/GPU
/// effect stack so their colour and opacity are rendered into the texture once.
pub fn apply_native_effect_channels(layer: &mut AeLayer) {
    if !layer.effects_enabled {
        return;
    }
    let effects: Vec<AeEffect> = layer
        .effects
        .iter()
        .filter(|effect| is_native_fill_effect(effect) && effect_native_animated(effect))
        .cloned()
        .collect();
    for effect in effects {
        if let Some(color) = color_channel(&effect) {
            layer
                .channels
                .retain(|existing| existing.property != "fillColor");
            layer.channels.push(color);
        }
        if let Some(fill_opacity) = opacity_channel(&effect) {
            let base_opacity = layer
                .channels
                .iter()
                .find(|channel| channel.property == "opacity")
                .cloned();
            let combined = combine_opacity(base_opacity.as_ref(), &fill_opacity);
            layer
                .channels
                .retain(|existing| existing.property != "opacity");
            layer.channels.push(combined);
        }
    }
}

fn scale_opacity_keys(keys: &[AeKeyframe], factor: f64) -> Vec<AeKeyframe> {
    keys.iter()
        .map(|key| {
            let mut key = key.clone();
            key.value = (key.value * factor).clamp(0.0, 1.0);
            key
        })
        .collect()
}

fn combine_opacity(base: Option<&AeChannel>, fill: &AeChannel) -> AeChannel {
    let Some(base) = base.filter(|channel| !channel.keyframes.is_empty()) else {
        return fill.clone();
    };
    if base.keyframes.len() == 1 {
        return AeChannel {
            property: "opacity".to_string(),
            axis: String::new(),
            keyframes: scale_opacity_keys(&fill.keyframes, base.keyframes[0].value),
        };
    }
    if fill.keyframes.len() == 1 {
        return AeChannel {
            property: "opacity".to_string(),
            axis: String::new(),
            keyframes: scale_opacity_keys(&base.keyframes, fill.keyframes[0].value),
        };
    }
    let mut times: Vec<f64> = base
        .keyframes
        .iter()
        .chain(&fill.keyframes)
        .map(|key| key.time)
        .collect();
    times.sort_by(f64::total_cmp);
    times.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);
    let keyframes = times
        .into_iter()
        .map(|time| {
            let base_key = super::sample_channel_keyframes(&base.keyframes, time);
            let fill_key = super::sample_channel_keyframes(&fill.keyframes, time);
            let base_value = base_key.as_ref().map(|(value, _)| *value).unwrap_or(1.0);
            let fill_value = fill_key.as_ref().map(|(value, _)| *value).unwrap_or(1.0);
            let near = |keys: &[AeKeyframe]| {
                keys.iter()
                    .find(|key| (key.time - time).abs() <= 1e-9)
                    .cloned()
            };
            let template = near(&base.keyframes).or_else(|| near(&fill.keyframes));
            let mut key = template.unwrap_or_else(|| AeKeyframe {
                time,
                ..AeKeyframe::default()
            });
            key.time = time;

            key.value = (base_value * fill_value).clamp(0.0, 1.0);
            key.text = None;
            key
        })
        .collect();
    AeChannel {
        property: "opacity".to_string(),
        axis: String::new(),
        keyframes,
    }
}

/// Whether an effect is fully expressed by the layer's colour commands, so it
/// needs no rendered texture: a Gamma/Pedestal/Gain colour alias with default
/// gamma, pedestal and black stretch only multiplies each channel, which is
/// exactly what the osu! `C` command does.
pub fn is_command_only_effect(effect: &AeEffect) -> bool {
    if !(is_gamma_gain(effect) && is_native_fill_effect(effect) && effect_native_animated(effect)) {
        return false;
    }
    let Some(params) = effect.params.as_ref().and_then(Value::as_object) else {
        return true;
    };
    params.iter().all(|(key, value)| {
        let default = match key.rsplit('-').next().unwrap_or("") {
            "0001" | "0002" | "0005" | "0008" => 1.0,
            "0003" | "0006" | "0009" => 0.0,
            _ => return true,
        };
        let at_default = |value: &Value| {
            value
                .as_f64()
                .or_else(|| value.get("value").and_then(Value::as_f64))
                .is_none_or(|number| (number - default).abs() <= 1e-9)
        };
        match value {
            Value::Array(keys) => keys.iter().all(at_default),
            other => at_default(other),
        }
    })
}

/// Whether the layer has an animated native Fill effect that will be represented
/// through channels instead of rasterized frames.
pub fn has_native_fill_animation(layer: &AeLayer) -> bool {
    if !layer.effects_enabled {
        return false;
    }
    layer
        .effects
        .iter()
        .any(|effect| is_native_fill_effect(effect) && effect_native_animated(effect))
}

/// Prepares a layer rasterized under an animated native Fill effect: the fill
/// colour/opacity commands tint a neutral (white) texture, so the Fill effect
/// is disabled and the layer's authored colours are replaced by white.
pub fn prepare_raster_layer(layer: &mut AeLayer) {
    if !has_native_fill_animation(layer) {
        return;
    }
    for effect in &mut layer.effects {
        if is_native_fill_effect(effect) {
            effect.enabled = false;
        }
    }
    for shape in &mut layer.shapes {
        if shape.has_fill {
            shape.fill_color = Some("#ffffff".to_string());
            shape.fill_opacity = Some(100.0);
        }
        if shape.has_stroke {
            shape.stroke_color = Some("#ffffff".to_string());
            shape.stroke_opacity = Some(100.0);
        }
    }
    if let Some(text) = layer.text.as_mut() {
        if text.has_color_fill || text.color.is_some() {
            text.color = Some("#ffffff".to_string());
        }
        for run in &mut text.style_runs {
            if run.fill_color.is_some() {
                run.fill_color = Some("#ffffff".to_string());
            }
            if run.stroke_color.is_some() {
                run.stroke_color = Some("#ffffff".to_string());
            }
        }
    }
    if let Some(solid) = layer.solid.as_mut() {
        solid.color = "#ffffff".to_string();
    }
    if matches!(
        layer.layer_type,
        AeLayerType::Image | AeLayerType::Composition
    ) {
        // Image layers have no authored vector colour to neutralise; the
        // animated colour command still tints the texture.
    }
}
