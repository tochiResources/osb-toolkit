use super::*;

/// Details extracted from a statically parsed `osb-ae` layer.
pub(super) struct StaticExtract {
    pub(super) source_path: Option<String>,
    pub(super) osb_layer: Option<OsbLayer>,
    pub(super) origin: OsbOrigin,
    pub(super) additive: bool,
    pub(super) blending_mode: String,
    pub(super) markers: Vec<AeMarker>,
    pub(super) layer_group: Option<String>,
    pub(super) ignore: bool,
    pub(super) audio_level_left: Option<f64>,
    pub(super) audio_level_right: Option<f64>,
    pub(super) effects: Vec<AeEffect>,
    pub(super) shapes: Vec<AeShape>,
    pub(super) text: Option<AeText>,
    pub(super) solid: Option<AeSolid>,
    pub(super) color_channels: Vec<AeChannel>,
}

pub(super) fn first_stream_values(prop: &osb_ae::Property) -> Option<Vec<f64>> {
    let stream = prop.stream.as_ref()?;
    if let Some(key) = stream.keyframes.first() {
        Some(key.value.clone())
    } else if !stream.static_value.is_empty() {
        Some(stream.static_value.clone())
    } else {
        None
    }
}

pub(super) fn first_number(prop: &osb_ae::Property) -> Option<f64> {
    first_stream_values(prop).and_then(|values| values.first().copied())
}

pub(super) fn first_color(prop: &osb_ae::Property) -> Option<String> {
    first_stream_values(prop).and_then(|values| color_hex(&values))
}

pub(super) fn color_channel_from_stream(
    prop: &osb_ae::Property,
    property: &str,
    to_ms: &dyn Fn(f64) -> f64,
) -> Option<AeChannel> {
    let stream = prop.stream.as_ref()?;
    let keyframes: Vec<AeKeyframe> = if stream.animated && !stream.keyframes.is_empty() {
        let keys = &stream.keyframes;
        keys.iter()
            .enumerate()
            .map(|(index, key)| {
                let hold = key.out_interpolation == osb_ae::Interpolation::Hold;
                let bezier = crate::after_effects::keyframes::segment_bezier(keys, index, 0, false);
                AeKeyframe {
                    time: to_ms(key.time_seconds),
                    value: 0.0,
                    text: color_hex(&key.value),
                    easing: OsbEasing::None,
                    bezier,
                    hold,
                }
            })
            .collect()
    } else {
        let text = color_hex(&stream.static_value)?;
        vec![AeKeyframe {
            time: to_ms(0.0),
            value: 0.0,
            text: Some(text),
            ..AeKeyframe::default()
        }]
    };
    Some(AeChannel {
        property: property.to_string(),
        axis: String::new(),
        keyframes,
    })
}

/// Native effect colour streams store ARGB values (0..1 or 0..255), unlike
/// shape paint colours which are RGB-first. Decode both packed forms.
fn effect_color_hex(values: &[f64]) -> Option<String> {
    if values.len() < 3 {
        return None;
    }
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
    color_hex(values)
}

fn argb_color_channel_from_stream(
    prop: &osb_ae::Property,
    property: &str,
    to_ms: &dyn Fn(f64) -> f64,
) -> Option<AeChannel> {
    let stream = prop.stream.as_ref()?;
    let keyframes: Vec<AeKeyframe> = if stream.animated && !stream.keyframes.is_empty() {
        let keys = &stream.keyframes;
        keys.iter()
            .enumerate()
            .map(|(index, key)| {
                let hold = key.out_interpolation == osb_ae::Interpolation::Hold;
                let bezier = crate::after_effects::keyframes::segment_bezier(keys, index, 0, false);
                AeKeyframe {
                    time: to_ms(key.time_seconds),
                    value: 0.0,
                    text: effect_color_hex(&key.value),
                    easing: OsbEasing::None,
                    bezier,
                    hold,
                }
            })
            .collect()
    } else {
        let text = effect_color_hex(&stream.static_value)?;
        vec![AeKeyframe {
            time: to_ms(0.0),
            value: 0.0,
            text: Some(text),
            ..AeKeyframe::default()
        }]
    };
    Some(AeChannel {
        property: property.to_string(),
        axis: String::new(),
        keyframes,
    })
}

fn effect_color_json(
    prop: &osb_ae::Property,
    to_ms: &dyn Fn(f64) -> f64,
) -> Option<serde_json::Value> {
    let stream = prop.stream.as_ref()?;
    if stream.animated && !stream.keyframes.is_empty() {
        let keys = &stream.keyframes;
        let values: Vec<serde_json::Value> = keys
            .iter()
            .enumerate()
            .map(|(index, key)| {
                let mut item = serde_json::json!({
                    "time": to_ms(key.time_seconds),
                    "value": effect_color_hex(&key.value),
                    "easing": "None",
                    "hold": key.out_interpolation == osb_ae::Interpolation::Hold,
                });
                if let Some(bezier) =
                    crate::after_effects::keyframes::segment_bezier(keys, index, 0, false)
                {
                    item["bezier"] = serde_json::to_value(bezier).unwrap_or_default();
                }
                item
            })
            .collect();
        return Some(serde_json::Value::Array(values));
    }
    let hex = effect_color_hex(&stream.static_value)?;
    Some(serde_json::Value::Array(vec![serde_json::json!({
        "time": to_ms(0.0),
        "value": hex,
        "easing": "None",
    })]))
}

fn effect_number_json(
    prop: &osb_ae::Property,
    to_ms: &dyn Fn(f64) -> f64,
) -> Option<serde_json::Value> {
    let stream = prop.stream.as_ref()?;
    if stream.animated && !stream.keyframes.is_empty() {
        let keys = &stream.keyframes;
        let values: Vec<serde_json::Value> = keys
            .iter()
            .enumerate()
            .map(|(index, key)| {
                let mut item = serde_json::json!({
                    "time": to_ms(key.time_seconds),
                    "value": key.value.first().copied().unwrap_or(0.0),
                    "easing": "None",
                    "hold": key.out_interpolation == osb_ae::Interpolation::Hold,
                });
                if let Some(bezier) =
                    crate::after_effects::keyframes::segment_bezier(keys, index, 0, false)
                {
                    item["bezier"] = serde_json::to_value(bezier).unwrap_or_default();
                }
                item
            })
            .collect();
        return Some(serde_json::Value::Array(values));
    }
    stream
        .static_value
        .first()
        .copied()
        .map(|value| serde_json::json!(value))
}

const GAIN_EFFECT: &str = "ADBE Gamma/Pedestal/Gain2";
const GAIN_RED: &str = "ADBE Gamma/Pedestal/Gain2-0004";
const GAIN_GREEN: &str = "ADBE Gamma/Pedestal/Gain2-0007";
const GAIN_BLUE: &str = "ADBE Gamma/Pedestal/Gain2-0010";

fn gain_curve(prop: &osb_ae::Property) -> Option<Vec<(f64, f64)>> {
    let stream = prop.stream.as_ref()?;
    if stream.animated && !stream.keyframes.is_empty() {
        let mut points: Vec<(f64, f64)> = stream
            .keyframes
            .iter()
            .filter_map(|key| Some((key.time_seconds, key.value.first().copied()?)))
            .collect();
        points.sort_by(|a, b| a.0.total_cmp(&b.0));
        (!points.is_empty()).then_some(points)
    } else if let Some(value) = stream.static_value.first().copied() {
        Some(vec![(0.0, value)])
    } else {
        stream
            .keyframes
            .first()
            .and_then(|key| key.value.first().copied())
            .map(|value| vec![(0.0, value)])
    }
}

fn sample_gain(points: &[(f64, f64)], time: f64) -> f64 {
    let Some(first) = points.first() else {
        return 1.0;
    };
    if time <= first.0 {
        return first.1;
    }
    for pair in points.windows(2) {
        let (start_t, start_v) = pair[0];
        let (end_t, end_v) = pair[1];
        if time <= end_t {
            let span = end_t - start_t;
            if span <= 1e-12 {
                return end_v;
            }
            let t = ((time - start_t) / span).clamp(0.0, 1.0);
            return start_v + (end_v - start_v) * t;
        }
    }
    points.last().map_or(1.0, |point| point.1)
}

fn gain_color_keys(effect: &osb_ae::Property) -> Option<Vec<(f64, String)>> {
    if effect.match_name != GAIN_EFFECT {
        return None;
    }
    let curve = |name: &str| -> Vec<(f64, f64)> {
        find_property(&effect.properties, name)
            .and_then(gain_curve)
            .unwrap_or_else(|| vec![(0.0, 1.0)])
    };
    let red = curve(GAIN_RED);
    let green = curve(GAIN_GREEN);
    let blue = curve(GAIN_BLUE);
    let mut times: Vec<f64> = red
        .iter()
        .chain(&green)
        .chain(&blue)
        .map(|point| point.0)
        .collect();
    times.sort_by(f64::total_cmp);
    times.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);
    let hex = |value: f64| -> u8 { (value.clamp(0.0, 1.0) * 255.0).round() as u8 };
    Some(
        times
            .into_iter()
            .map(|time| {
                let color = format!(
                    "#{:02x}{:02x}{:02x}",
                    hex(sample_gain(&red, time)),
                    hex(sample_gain(&green, time)),
                    hex(sample_gain(&blue, time))
                );
                (time, color)
            })
            .collect(),
    )
}

fn color_channel_from_gain(
    effect: &osb_ae::Property,
    property: &str,
    to_ms: &dyn Fn(f64) -> f64,
) -> Option<AeChannel> {
    let keys = gain_color_keys(effect)?;
    let keyframes = keys
        .into_iter()
        .map(|(seconds, color)| AeKeyframe {
            time: to_ms(seconds),
            value: 0.0,
            text: Some(color),
            easing: OsbEasing::None,
            ..AeKeyframe::default()
        })
        .collect();
    Some(AeChannel {
        property: property.to_string(),
        axis: String::new(),
        keyframes,
    })
}

fn constant_color_channel(property: &str, color: Option<&str>, time: f64) -> Option<AeChannel> {
    let text = color?.to_string();
    Some(AeChannel {
        property: property.to_string(),
        axis: String::new(),
        keyframes: vec![AeKeyframe {
            time,
            value: 0.0,
            text: Some(text),
            ..AeKeyframe::default()
        }],
    })
}

fn marker_list(markers: &[osb_ae::Marker]) -> Vec<AeMarker> {
    markers
        .iter()
        .map(|marker| {
            let (kind, value) = classify_marker(&marker.comment);
            AeMarker {
                time: marker.time_seconds * 1000.0,
                comment: marker.comment.clone(),
                kind: Some(kind),
                value,
            }
        })
        .collect()
}

fn origin_for_anchor(x: f64, y: f64, width: f64, height: f64) -> OsbOrigin {
    let x_quart = width / 3.0;
    let y_quart = height / 3.0;
    let x_two = width / 3.0 * 2.0;
    let y_two = height / 3.0 * 2.0;
    let mut origin = OsbOrigin::Centre;
    if x < x_quart && y < y_quart {
        origin = OsbOrigin::TopLeft;
    }
    if x > x_quart && x < x_two && y < y_quart {
        origin = OsbOrigin::TopCentre;
    }
    if x > x_two && y < y_quart {
        origin = OsbOrigin::TopRight;
    }
    if x <= x_quart && y >= y_quart && y <= y_two {
        origin = OsbOrigin::CentreLeft;
    }
    if x >= x_quart && x <= x_two && y >= y_quart && y <= y_two {
        origin = OsbOrigin::Centre;
    }
    if x >= x_two && y >= y_quart && y <= y_two {
        origin = OsbOrigin::CentreRight;
    }
    if x < x_quart && y > y_two {
        origin = OsbOrigin::BottomLeft;
    }
    if x > x_quart && x < x_two && y > y_two {
        origin = OsbOrigin::BottomCentre;
    }
    if x > x_two && y > y_two {
        origin = OsbOrigin::BottomRight;
    }
    origin
}

fn detect_origin(
    layer: &osb_ae::Layer,
    layer_type: AeLayerType,
    source: Option<&SourceInfo>,
) -> OsbOrigin {
    let supported = matches!(
        layer_type,
        AeLayerType::Image
            | AeLayerType::Composition
            | AeLayerType::NullLayer
            | AeLayerType::Solid
            | AeLayerType::Sequence
    );
    if !supported {
        return OsbOrigin::Centre;
    }
    let Some(anchor) = find_property(&layer.properties, "ADBE Anchor Point") else {
        return OsbOrigin::Centre;
    };
    let Some(values) = first_stream_values(anchor) else {
        return OsbOrigin::Centre;
    };
    let x = values.first().copied().unwrap_or(0.0);
    let y = values.get(1).copied().unwrap_or(0.0);
    let (width, height) = source
        .map(|source| (f64::from(source.width), f64::from(source.height)))
        .unwrap_or((0.0, 0.0));
    if width <= 0.0 || height <= 0.0 {
        return OsbOrigin::Centre;
    }
    // `.aep` stores the anchor point as a fraction of the source size (x/y),
    // while the origin lookup works in pixels.
    origin_for_anchor(x * width, y * height, width, height)
}

fn supported_effect_type(match_name: &str) -> Option<&'static str> {
    match match_name {
        "ADBE Fill" | "ADBE Gamma/Pedestal/Gain2" => Some("fill"),
        "ADBE Tint" => Some("tint"),
        "ADBE AudSpect" => Some("audioSpectrum"),
        "ADBE AudWave" => Some("audioWaveform"),
        _ => None,
    }
}

fn effect_param_json(
    effect: &osb_ae::Property,
    to_ms: &dyn Fn(f64) -> f64,
) -> Option<serde_json::Value> {
    let effect_type = supported_effect_type(&effect.match_name)?;
    let mut map = serde_json::Map::new();
    match effect_type {
        "fill" => {
            if let Some(color) = find_property(&effect.properties, "ADBE Fill-0002") {
                if let Some(values) = effect_color_json(color, to_ms) {
                    map.insert("color".into(), values);
                }
            }
            if !map.contains_key("color") {
                if let Some(keys) = gain_color_keys(effect) {
                    let values: Vec<serde_json::Value> = keys
                        .into_iter()
                        .map(|(seconds, color)| {
                            serde_json::json!({
                                "time": to_ms(seconds),
                                "value": color,
                                "easing": "None",
                            })
                        })
                        .collect();
                    map.insert("color".into(), serde_json::Value::Array(values));
                }
            }
            if effect.match_name == "ADBE Fill" {
                if let Some(opacity) = find_property(&effect.properties, "ADBE Fill-0005") {
                    if let Some(value) = effect_number_json(opacity, to_ms) {
                        map.insert("opacity".into(), value);
                    }
                }
            }
        }
        "tint" => {
            for (suffix, key) in [("-0001", "black"), ("-0002", "white")] {
                let match_name = format!("ADBE Tint{suffix}");
                if let Some(color) = find_property(&effect.properties, &match_name) {
                    if let Some(values) = effect_color_json(color, to_ms) {
                        map.insert(key.into(), values);
                    }
                }
            }
            if let Some(amount) = find_property(&effect.properties, "ADBE Tint-0003") {
                if let Some(value) = effect_number_json(amount, to_ms) {
                    map.insert("amount".into(), value);
                }
            }
        }
        _ => {
            for (suffix, key) in [
                ("-0001", "startFrequency"),
                ("-0002", "endFrequency"),
                ("-0003", "frequencyBands"),
                ("-0004", "maximumHeight"),
                ("-0005", "audioDuration"),
                ("-0007", "thickness"),
                ("-0008", "softness"),
            ] {
                let match_name = format!("{}{}", effect.match_name, suffix);
                if let Some(prop) = find_property(&effect.properties, &match_name) {
                    if let Some(value) = effect_number_json(prop, to_ms) {
                        map.insert(key.into(), value);
                    }
                }
            }
            let color_name = format!("{}-0009", effect.match_name);
            if let Some(color) = find_property(&effect.properties, &color_name) {
                if let Some(values) = effect_color_json(color, to_ms) {
                    map.insert("color".into(), values);
                }
            }
        }
    }
    Some(serde_json::Value::Object(map))
}

fn extract_effects(
    layer: &osb_ae::Layer,
    to_ms: &dyn Fn(f64) -> f64,
    fill_channel: &mut Option<AeChannel>,
) -> Vec<AeEffect> {
    let mut out = Vec::new();
    for (index, effect) in layer.effects.iter().enumerate() {
        let Some(effect_type) = supported_effect_type(&effect.match_name) else {
            continue;
        };
        if effect.match_name == "ADBE Fill" && fill_channel.is_none() {
            if let Some(color) = find_property(&effect.properties, "ADBE Fill-0002") {
                *fill_channel = argb_color_channel_from_stream(color, "fillColor", to_ms);
            }
        } else if effect.match_name == GAIN_EFFECT && fill_channel.is_none() {
            *fill_channel = color_channel_from_gain(effect, "fillColor", to_ms);
        }
        out.push(AeEffect {
            effect_index: (index + 1) as u32,
            match_name: effect.match_name.clone(),
            effect_type: effect_type.to_string(),
            params: effect_param_json(effect, to_ms),
            enabled: true,
            ..AeEffect::default()
        });
    }
    out
}

fn extract_text(layer: &osb_ae::Layer) -> (Option<AeText>, Option<AeChannel>, Option<AeChannel>) {
    let text_prop = layer.text.as_ref().or_else(|| {
        layer
            .properties
            .iter()
            .find(|property| property.match_name == "ADBE Text Properties")
    });
    let Some(text_prop) = text_prop else {
        return (None, None, None);
    };
    let Some(document) = find_property(&text_prop.properties, "ADBE Text Document")
        .and_then(|property| property.text_document.clone())
    else {
        return (None, None, None);
    };
    let text = AeText {
        input: document.input,
        font_name: document.font_name,
        horizontal: true,
        ..AeText::default()
    };
    (Some(text), None, None)
}

fn audio_levels(layer: &osb_ae::Layer) -> (Option<f64>, Option<f64>) {
    fn find_levels(properties: &[osb_ae::Property]) -> Option<Vec<f64>> {
        for property in properties {
            if property.match_name == "ADBE Audio Levels" || property.name == "Audio Levels" {
                if let Some(values) = first_stream_values(property) {
                    return Some(values);
                }
            }
            if let Some(found) = find_levels(&property.properties) {
                return Some(found);
            }
        }
        None
    }
    let values = find_levels(&layer.properties);
    match values {
        Some(values) => (
            values.first().copied(),
            values.get(1).copied().or_else(|| values.first().copied()),
        ),
        None => (None, None),
    }
}

#[allow(clippy::too_many_arguments)]
pub(super) fn extract_static(
    layer: &osb_ae::Layer,
    layer_type: AeLayerType,
    source: Option<&SourceInfo>,
    to_ms: &dyn Fn(f64) -> f64,
    project_root: Option<&str>,
) -> StaticExtract {
    let markers = marker_list(&layer.markers);
    let hints = marker_hints(&markers);
    let animatable = !matches!(layer_type, AeLayerType::Audio | AeLayerType::Camera);
    let osb_layer = if animatable {
        Some(hints.layer.unwrap_or(OsbLayer::Background))
    } else {
        None
    };
    let origin = if matches!(layer_type, AeLayerType::Audio | AeLayerType::Camera) {
        OsbOrigin::Centre
    } else {
        hints
            .origin
            .unwrap_or_else(|| detect_origin(layer, layer_type, source))
    };
    let additive = animatable && layer.is_additive();
    let blending_mode = layer.blending_mode_name().to_string();
    let source_path = source
        .and_then(|source| source.file_path.clone())
        .map(|path| project_relative_path(project_root, &path))
        .filter(|path| !path.is_empty());

    let mut fill_channel = None;
    let mut stroke_channel = None;
    let effects = extract_effects(layer, to_ms, &mut fill_channel);
    let shapes = extract_shapes(layer, to_ms, &mut fill_channel, &mut stroke_channel);
    let (text, _, _) = extract_text(layer);
    let solid = source.and_then(|source| {
        source.solid_color.map(|color| AeSolid {
            bitmap_width: u32::from(source.width),
            bitmap_height: u32::from(source.height),
            color: format!("#{:02x}{:02x}{:02x}", color[0], color[1], color[2]),
            hide: false,
        })
    });
    if fill_channel.is_none() {
        if let Some(solid) = &solid {
            fill_channel = constant_color_channel("fillColor", Some(&solid.color), to_ms(0.0));
        }
    }
    if fill_channel.is_none() {
        if let Some(text) = &text {
            if text.has_color_fill {
                fill_channel =
                    constant_color_channel("fillColor", text.color.as_deref(), to_ms(0.0));
            }
        }
    }
    if stroke_channel.is_none() {
        if let Some(text) = &text {
            if text.has_stroke {
                stroke_channel =
                    constant_color_channel("strokeColor", text.stroke_color.as_deref(), to_ms(0.0));
            }
        }
    }
    let (audio_level_left, audio_level_right) = audio_levels(layer);
    let mut color_channels = Vec::new();
    if let Some(channel) = fill_channel {
        color_channels.push(channel);
    }
    if let Some(channel) = stroke_channel {
        color_channels.push(channel);
    }
    StaticExtract {
        source_path,
        osb_layer,
        origin,
        additive,
        blending_mode,
        markers,
        layer_group: hints.group,
        ignore: hints.ignore,
        audio_level_left,
        audio_level_right,
        effects,
        shapes,
        text,
        solid,
        color_channels,
    }
}
