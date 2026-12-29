//! Layer/effect/text/shape metadata extraction from the typed static view.

use osb_ae::typed;
use osb_ae::typed::{PropGroup, PropNode};

use super::live_enrich_map::{
    argb_hex, collect_expressions, find_prop_value, markers_of, masks_of, matte_mode_name,
    rgba_hex, shapes_of, typed_color_hex,
};
use super::live_enrich_merge::LayerMeta;
#[allow(unused_imports)]
use super::*;

fn line_orientation_name(code: i64) -> String {
    match code {
        1 => "horizontal".to_string(),
        2 => "vertical".to_string(),
        other => other.to_string(),
    }
}

fn justification_name(value: typed::Justification) -> String {
    match value {
        typed::Justification::Left => "left",
        typed::Justification::Right => "right",
        typed::Justification::Center => "center",
        typed::Justification::FullLeft => "fullLeft",
        typed::Justification::FullRight => "fullRight",
        typed::Justification::FullCenter => "fullCenter",
        typed::Justification::FullAll => "fullAll",
        typed::Justification::Other(_) => "other",
    }
    .to_string()
}

fn caps_name(value: typed::Caps) -> String {
    match value {
        typed::Caps::Normal => "normal",
        typed::Caps::Small => "small",
        typed::Caps::All => "all",
        typed::Caps::Other(_) => "other",
    }
    .to_string()
}

fn baseline_name(value: typed::FontBaseline) -> String {
    match value {
        typed::FontBaseline::Normal => "normal",
        typed::FontBaseline::Superscript => "superscript",
        typed::FontBaseline::Subscript => "subscript",
        typed::FontBaseline::Other(_) => "other",
    }
    .to_string()
}

fn autokern_name(value: typed::AutoKern) -> String {
    match value {
        typed::AutoKern::None => "none",
        typed::AutoKern::Metrics => "metrics",
        typed::AutoKern::Optical => "optical",
        typed::AutoKern::Other(_) => "other",
    }
    .to_string()
}

fn typed_keys_as_ae(keys: &typed::KeyList<'_>, scale: u32) -> Vec<osb_ae::Keyframe> {
    let interpolation = |value: Option<typed::Interpolation>| match value {
        Some(typed::Interpolation::Linear) => osb_ae::Interpolation::Linear,
        Some(typed::Interpolation::Bezier) => osb_ae::Interpolation::Bezier,
        Some(typed::Interpolation::Hold) => osb_ae::Interpolation::Hold,
        _ => osb_ae::Interpolation::Unknown,
    };
    keys.keyframes()
        .filter_map(|key| {
            let time_seconds = key.seconds(scale)?;
            let eases = key.ease_components().unwrap_or_default();
            let flags = key.flags().unwrap_or(0);
            Some(osb_ae::Keyframe {
                time_units: key.time_units()?,
                time_seconds,
                in_interpolation: interpolation(key.interpolation_in()),
                out_interpolation: interpolation(key.interpolation_out()),
                temporal_continuous: flags & 0x0008 != 0,
                temporal_auto_bezier: flags & 0x0010 != 0,
                roving: flags & 0x0020 != 0,
                label: key.label().unwrap_or(0),
                spatial_continuous: false,
                spatial_auto_bezier: false,
                value: key.value().unwrap_or_default().into(),
                in_tangent: Default::default(),
                out_tangent: Default::default(),
                in_speed: eases.iter().map(|ease| ease.in_speed).collect(),
                in_influence: eases.iter().map(|ease| ease.in_influence).collect(),
                out_speed: eases.iter().map(|ease| ease.out_speed).collect(),
                out_influence: eases.iter().map(|ease| ease.out_influence).collect(),
                segment_length: key
                    .spatial()
                    .map(|spatial| spatial.segment_length)
                    .unwrap_or(0.0),
            })
        })
        .collect()
}

fn keyed_timing_json(
    command: &mut serde_json::Map<String, serde_json::Value>,
    converted: &[osb_ae::Keyframe],
    key: &typed::Keyframe<'_>,
    index: usize,
) {
    command.insert("easing".to_string(), serde_json::json!("None"));
    command.insert(
        "hold".to_string(),
        serde_json::json!(
            converted
                .get(index)
                .is_some_and(|key| key.out_interpolation == osb_ae::Interpolation::Hold)
                || matches!(key.interpolation_out(), Some(typed::Interpolation::Hold))
        ),
    );
    if let Some(bezier) =
        crate::after_effects::keyframes::segment_bezier(converted, index, 0, false)
    {
        command.insert(
            "bezier".to_string(),
            serde_json::to_value(bezier).unwrap_or_default(),
        );
    }
}

fn keyed_property_json(property: &typed::Property<'_, '_>) -> Option<serde_json::Value> {
    let scale = property.time_scale().unwrap_or(0);
    let keys = property.keys()?;
    let converted = typed_keys_as_ae(&keys, scale);
    let keyframes: Vec<serde_json::Value> = keys
        .keyframes()
        .enumerate()
        .filter_map(|(index, key)| {
            let time = key.seconds(scale)? * 1000.0;
            let values = key.value()?;
            let value = if values.len() == 1 {
                serde_json::json!(values[0])
            } else {
                serde_json::json!(values)
            };
            let mut command = serde_json::Map::new();
            command.insert("time".to_string(), serde_json::json!(time));
            command.insert("value".to_string(), value);
            keyed_timing_json(&mut command, &converted, &key, index);
            Some(serde_json::Value::Object(command))
        })
        .collect();
    if keyframes.len() > 1 {
        Some(serde_json::Value::Array(keyframes))
    } else {
        None
    }
}

fn text_selector_of(group: &PropGroup<'_, '_>) -> AeTextSelector {
    let mut selector = AeTextSelector::default();
    let mut properties = serde_json::Map::new();
    for entry in group.entries() {
        let PropNode::Property(property) = entry.node else {
            continue;
        };
        let values = property
            .static_value()
            .or_else(|| property.first_key_value());
        if let Some(keyed) = keyed_property_json(&property) {
            properties.insert(entry.match_name.clone(), keyed);
        } else if let Some(values) = &values {
            if values.len() == 1 {
                properties.insert(entry.match_name.clone(), serde_json::json!(values[0]));
            } else {
                properties.insert(entry.match_name.clone(), serde_json::json!(values));
            }
        }
        let first = values.as_ref().and_then(|values| values.first().copied());
        match entry.match_name.as_str() {
            "ADBE Text Selector Start" => selector.start = first.unwrap_or(selector.start),
            "ADBE Text Selector End" => selector.end = first.unwrap_or(selector.end),
            "ADBE Text Selector Offset" => selector.offset = first.unwrap_or(selector.offset),
            "ADBE Text Selector Smoothness" => {
                selector.smoothness = first.unwrap_or(selector.smoothness)
            }
            "ADBE Text Selector Ease High" => {
                selector.ease_high = first.unwrap_or(selector.ease_high)
            }
            "ADBE Text Selector Ease Low" => selector.ease_low = first.unwrap_or(selector.ease_low),
            "ADBE Text Selector Randomize" => {
                selector.randomize = first.unwrap_or(0.0) != 0.0;
            }
            "ADBE Text Selector Random Seed" => {
                selector.seed = first.unwrap_or(0.0).round().max(0.0) as u64;
            }
            "ADBE Text Selector Amount" => selector.amount = first.unwrap_or(selector.amount),
            "ADBE Text Selector Mode" => {
                selector.mode = match first.unwrap_or(1.0).round() as i64 {
                    2 => "subtract",
                    3 => "intersect",
                    4 => "min",
                    5 => "max",
                    6 => "difference",
                    _ => "add",
                }
                .to_string();
            }
            "ADBE Text Selector Shape" => {
                selector.shape = match first.unwrap_or(1.0).round() as i64 {
                    2 => "rampUp",
                    3 => "rampDown",
                    4 => "triangle",
                    5 => "round",
                    6 => "smooth",
                    _ => "square",
                }
                .to_string();
            }
            "ADBE Text Selector Units" => {
                selector.units = if first.unwrap_or(1.0).round() as i64 == 2 {
                    "index"
                } else {
                    "percent"
                }
                .to_string();
            }
            "ADBE Text Selector Based On" => {
                selector.based_on = match first.unwrap_or(1.0).round() as i64 {
                    2 => "charactersExcludingSpaces",
                    3 => "words",
                    4 => "lines",
                    5 => "glyphs",
                    _ => "characters",
                }
                .to_string();
            }
            _ => {}
        }
        if selector.expression.is_none() {
            if let Some(source) = property.expression() {
                if !source.trim().is_empty()
                    && entry.match_name.to_ascii_lowercase().contains("express")
                {
                    selector.expression = Some(source);
                }
            }
        }
    }
    if !properties.is_empty() {
        selector.properties = Some(serde_json::Value::Object(properties));
    }
    selector
}

fn text_animators_of(layer: &typed::Layer<'_, '_>) -> Vec<AeTextAnimator> {
    let Some(root) = layer.properties() else {
        return Vec::new();
    };
    let Some(PropNode::Group(animators)) = root.get("ADBE Text Animators") else {
        return Vec::new();
    };
    let mut out = Vec::new();
    for entry in animators.entries() {
        let PropNode::Group(group) = entry.node else {
            continue;
        };
        let mut animator = AeTextAnimator {
            name: group.user_name().unwrap_or_else(|| "Animator".to_string()),
            properties: None,
            selectors: Vec::new(),
        };
        let mut properties = serde_json::Map::new();
        for child in group.entries() {
            match child.node {
                PropNode::Property(property) => {
                    if let Some(keyed) = keyed_property_json(&property) {
                        properties.insert(child.match_name.clone(), keyed);
                    } else if let Some(values) = property
                        .static_value()
                        .or_else(|| property.first_key_value())
                    {
                        properties.insert(
                            child.match_name.clone(),
                            if values.len() == 1 {
                                serde_json::json!(values[0])
                            } else {
                                serde_json::json!(values)
                            },
                        );
                    }
                }
                PropNode::Group(selector_group) => {
                    let name = child.match_name.to_ascii_lowercase();
                    if name.contains("selector") {
                        animator.selectors.push(text_selector_of(&selector_group));
                    }
                }
                PropNode::Other(_) => {}
            }
        }
        // Range selector properties may live directly in the animator group
        // under a `ADBE Text Selector` sub-group only; if no selectors exist
        // the animator applies to all characters.
        if !properties.is_empty() {
            animator.properties = Some(serde_json::Value::Object(properties));
        }
        out.push(animator);
    }
    out
}

fn text_of(layer: &typed::Layer<'_, '_>) -> Option<AeText> {
    let doc = layer.text_document()?;
    let box_frame = doc.text_box.map(|frame| AeTextBox {
        x: frame.x,
        y: frame.y,
        width: frame.width,
        height: frame.height,
    });
    let style_runs = doc
        .style_runs
        .iter()
        .map(|run| AeTextStyleRun {
            length: u32::try_from(run.length).unwrap_or(u32::MAX),
            font_size: Some(run.font_size),
            fill_color: Some(argb_hex(run.fill_argb)),
            stroke_color: run.stroke_argb.map(argb_hex),
            tracking: Some(run.tracking),
            faux_bold: run.faux_bold,
            faux_italic: run.faux_italic,
            caps: Some(caps_name(run.caps)),
            auto_leading: run.auto_leading,
            leading: run.leading,
            font_index: Some(u32::try_from(run.font_index).unwrap_or(u32::MAX)),
            baseline: Some(baseline_name(run.baseline)),
            horizontal_scale: Some(run.horizontal_scale),
            vertical_scale: Some(run.vertical_scale),
            baseline_shift: Some(run.baseline_shift),
            auto_kern: Some(autokern_name(run.auto_kern)),
            ligatures: run.ligatures,
            baseline_direction: Some(run.baseline_direction as i32),
            tsume: Some(run.tsume),
            no_break: run.no_break,
            apply_fill: run.apply_fill,
            apply_stroke: run.apply_stroke,
            stroke_over_fill: run.stroke_over_fill,
            line_join: Some(run.line_join as i32),
            stroke_width: Some(run.stroke_width),
            digit_set: Some(run.digit_set as i32),
        })
        .collect();
    let paragraph_runs = doc
        .paragraphs
        .iter()
        .map(|run| AeTextParagraphRun {
            length: u32::try_from(run.length).unwrap_or(u32::MAX),
            justification: Some(justification_name(run.justification)),
            first_line_indent: run.first_line_indent,
            start_indent: run.start_indent,
            end_indent: run.end_indent,
            space_before: run.space_before,
            space_after: run.space_after,
            leading_type: Some(run.leading_type as i32),
            auto_hyphenate: run.auto_hyphenate,
            hanging_roman: run.hanging_roman,
            every_line_composer: run.every_line_composer,
            direction: Some(run.direction as i32),
        })
        .collect();
    let kerning = doc
        .kerning
        .iter()
        .map(|run| AeKernRun {
            length: u32::try_from(run.length).unwrap_or(u32::MAX),
            amount: run.amount,
        })
        .collect();
    let line_orientation = doc.line_orientation.map(line_orientation_name);
    let horizontal = line_orientation.as_deref() != Some("vertical");
    let justification = doc
        .paragraphs
        .first()
        .map(|run| justification_name(run.justification));
    Some(AeText {
        input: doc.text,
        font_name: doc.font.clone(),
        font_size: Some(doc.font_size),
        horizontal,
        has_color_fill: true,
        color: Some(argb_hex(doc.fill_argb)),
        box_frame,
        fonts: doc.fonts,
        font_index: Some(u32::try_from(doc.font_index).unwrap_or(u32::MAX)),
        style_runs,
        paragraph_runs,
        kerning,
        justification,
        line_orientation,
        animators: text_animators_of(layer),
        ..AeText::default()
    })
}

fn param_kind_name(kind: typed::ParamKind) -> &'static str {
    match kind {
        typed::ParamKind::Layer => "layer",
        typed::ParamKind::IntSlider => "intSlider",
        typed::ParamKind::FixedSlider => "fixedSlider",
        typed::ParamKind::Angle => "angle",
        typed::ParamKind::Checkbox => "checkbox",
        typed::ParamKind::Color => "color",
        typed::ParamKind::Point => "point",
        typed::ParamKind::Popup => "popup",
        typed::ParamKind::NoData => "noData",
        typed::ParamKind::FloatSlider => "floatSlider",
        typed::ParamKind::ArbitraryData => "arbitraryData",
        typed::ParamKind::Path => "path",
        typed::ParamKind::GroupStart => "groupStart",
        typed::ParamKind::GroupEnd => "groupEnd",
        typed::ParamKind::Button => "button",
        typed::ParamKind::Other(_) => "other",
    }
}

fn param_value_json(value: typed::ParamValue) -> serde_json::Value {
    match value {
        typed::ParamValue::Number(number) => serde_json::json!(number),
        typed::ParamValue::Bool(flag) => serde_json::json!(flag),
        typed::ParamValue::Point(point) => serde_json::json!(point),
        typed::ParamValue::Layer(id) => serde_json::json!(id),
        typed::ParamValue::Argb(argb) => serde_json::json!(argb_hex(argb)),
        typed::ParamValue::Index(index) => serde_json::json!(index),
    }
}

type DecodedArbitrary = (
    Option<serde_json::Value>,
    Option<AeCurves>,
    Option<AeLevels>,
    Option<AeHueSaturation>,
    Option<AeMeshWarp>,
    Option<AeExtractor>,
    Option<AeCryptomatte>,
    Option<String>,
);

fn decode_effect_arbitrary(data: &[u8]) -> DecodedArbitrary {
    if let Some(data) = typed::CurvesData::parse(data) {
        let curves = AeCurves {
            curves: data
                .curves
                .iter()
                .map(|curve| curve.iter().map(|&(x, y)| AeCurvePoint { x, y }).collect())
                .collect(),
        };
        let arbitrary = serde_json::to_value(&curves)
            .ok()
            .map(|data| serde_json::json!({ "kind": "curves", "data": data }));
        return (arbitrary, Some(curves), None, None, None, None, None, None);
    }
    if let Some(data) = typed::LevelsData::parse(data) {
        let levels = AeLevels {
            header: data.header.to_vec(),
            channels: data
                .channels
                .iter()
                .map(|channel| channel.iter().map(|value| f64::from(*value)).collect())
                .collect(),
        };
        let arbitrary = serde_json::to_value(&levels)
            .ok()
            .map(|data| serde_json::json!({ "kind": "levels", "data": data }));
        return (arbitrary, None, Some(levels), None, None, None, None, None);
    }
    if let Some(data) = typed::HueSaturationData::parse(data) {
        let hue_saturation = AeHueSaturation {
            master: data.master.to_vec(),
            ranges: data
                .ranges
                .iter()
                .map(|(points, hsl)| AeHueSaturationRange {
                    points: points.to_vec(),
                    hsl: hsl.to_vec(),
                })
                .collect(),
        };
        let arbitrary = serde_json::to_value(&hue_saturation)
            .ok()
            .map(|data| serde_json::json!({ "kind": "hueSaturation", "data": data }));
        return (
            arbitrary,
            None,
            None,
            Some(hue_saturation),
            None,
            None,
            None,
            None,
        );
    }
    if let Some(data) = typed::MeshData::parse(data) {
        let mesh_warp = AeMeshWarp {
            columns: data.columns,
            rows: data.rows,
            tail: data.tail.to_vec(),
            vertices: data
                .vertices
                .iter()
                .map(|record| AeMeshVertex {
                    position: record[0].iter().map(|v| f64::from(*v)).collect(),
                    top: record[1].iter().map(|v| f64::from(*v)).collect(),
                    right: record[2].iter().map(|v| f64::from(*v)).collect(),
                    bottom: record[3].iter().map(|v| f64::from(*v)).collect(),
                    left: record[4].iter().map(|v| f64::from(*v)).collect(),
                })
                .collect(),
        };
        let arbitrary = serde_json::to_value(&mesh_warp)
            .ok()
            .map(|data| serde_json::json!({ "kind": "meshWarp", "data": data }));
        return (
            arbitrary,
            None,
            None,
            None,
            Some(mesh_warp),
            None,
            None,
            None,
        );
    }
    if let Some(data) = typed::ExtractorChannels::parse(data) {
        let name = |index: usize| {
            data.channels
                .get(index)
                .map(|(_, name)| name.clone())
                .unwrap_or_default()
        };
        let extractor = AeExtractor {
            red: name(0),
            green: name(1),
            blue: name(2),
            alpha: name(3),
        };
        let arbitrary = serde_json::to_value(&extractor)
            .ok()
            .map(|data| serde_json::json!({ "kind": "extractor", "data": data }));
        return (
            arbitrary,
            None,
            None,
            None,
            None,
            Some(extractor),
            None,
            None,
        );
    }
    if let Some(data) = typed::CryptomatteData::parse(data) {
        let cryptomatte = AeCryptomatte {
            layer: data.layer,
            selection: data.selection,
        };
        let arbitrary = serde_json::to_value(&cryptomatte)
            .ok()
            .map(|data| serde_json::json!({ "kind": "cryptomatte", "data": data }));
        return (
            arbitrary,
            None,
            None,
            None,
            None,
            None,
            Some(cryptomatte),
            None,
        );
    }
    if let Some(channel) = typed::identifier_channel_type(data) {
        let arbitrary = serde_json::json!({ "kind": "identifier", "data": channel });
        return (
            Some(arbitrary),
            None,
            None,
            None,
            None,
            None,
            None,
            Some(channel.to_string()),
        );
    }
    (None, None, None, None, None, None, None, None)
}

fn gain_param_numbers(value: &serde_json::Value) -> Option<Vec<(f64, f64)>> {
    match value {
        serde_json::Value::Number(number) => Some(vec![(0.0, number.as_f64()?)]),
        serde_json::Value::Array(items) => {
            let mut points: Vec<(f64, f64)> = items
                .iter()
                .filter_map(|item| {
                    let object = item.as_object()?;
                    let time = object.get("time")?.as_f64()?;
                    let value = match object.get("value")? {
                        serde_json::Value::Number(number) => number.as_f64()?,
                        _ => return None,
                    };
                    Some((time, value))
                })
                .collect();
            points.sort_by(|a, b| a.0.total_cmp(&b.0));
            (!points.is_empty()).then_some(points)
        }
        _ => None,
    }
}

fn gain_param_key(
    param_values: &serde_json::Map<String, serde_json::Value>,
    name: &str,
) -> Vec<(f64, f64)> {
    param_values
        .get(name)
        .and_then(gain_param_numbers)
        .unwrap_or_else(|| vec![(0.0, 1.0)])
}

fn gain_param_sample(points: &[(f64, f64)], time: f64) -> f64 {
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

fn gain_color_param(
    param_values: &serde_json::Map<String, serde_json::Value>,
) -> Option<serde_json::Value> {
    let red = gain_param_key(param_values, "ADBE Gamma/Pedestal/Gain2-0004");
    let green = gain_param_key(param_values, "ADBE Gamma/Pedestal/Gain2-0007");
    let blue = gain_param_key(param_values, "ADBE Gamma/Pedestal/Gain2-0010");
    let mut times: Vec<f64> = red
        .iter()
        .chain(&green)
        .chain(&blue)
        .map(|point| point.0)
        .collect();
    times.sort_by(f64::total_cmp);
    times.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);
    let channel = |value: f64| -> u8 { (value.clamp(0.0, 1.0) * 255.0).round() as u8 };
    let keys: Vec<serde_json::Value> = times
        .into_iter()
        .map(|time| {
            let color = format!(
                "#{:02x}{:02x}{:02x}",
                channel(gain_param_sample(&red, time)),
                channel(gain_param_sample(&green, time)),
                channel(gain_param_sample(&blue, time))
            );
            serde_json::json!({
                "time": time,
                "value": color,
                "easing": "None",
            })
        })
        .collect();
    (!keys.is_empty()).then_some(serde_json::Value::Array(keys))
}

fn effect_type_of(match_name: &str) -> String {
    match match_name {
        "ADBE Fill" | "ADBE Gamma/Pedestal/Gain2" => "fill".to_string(),
        "ADBE Tint" => "tint".to_string(),
        other => super::extract_generators::generator_effect_type(other)
            .map_or_else(|| other.to_ascii_lowercase(), str::to_string),
    }
}

fn key_value_json(kind: typed::ParamKind, values: &[f64]) -> serde_json::Value {
    match kind {
        typed::ParamKind::Color => typed_color_hex(values)
            .map(serde_json::Value::String)
            .unwrap_or(serde_json::Value::Null),
        typed::ParamKind::Checkbox
        | typed::ParamKind::Popup
        | typed::ParamKind::IntSlider
        | typed::ParamKind::FloatSlider
        | typed::ParamKind::FixedSlider
        | typed::ParamKind::Angle => values
            .first()
            .map(|value| serde_json::json!(value))
            .unwrap_or(serde_json::Value::Null),
        _ if values.len() == 1 => serde_json::json!(values[0]),
        _ => serde_json::json!(values),
    }
}

fn param_params_json(param: &typed::EffectParam<'_, '_>) -> Option<serde_json::Value> {
    let property = param.stored()?;
    if let Some(keys) = property.keys() {
        let scale = property.time_scale().unwrap_or(0);
        let converted = typed_keys_as_ae(&keys, scale);
        let keyframes: Vec<serde_json::Value> = keys
            .keyframes()
            .enumerate()
            .filter_map(|(index, key)| {
                let time = key.seconds(scale)? * 1000.0;
                let values = key.value()?;
                let mut command = serde_json::Map::new();
                command.insert("time".to_string(), serde_json::json!(time));
                command.insert("value".to_string(), key_value_json(param.kind, &values));
                keyed_timing_json(&mut command, &converted, &key, index);
                Some(serde_json::Value::Object(command))
            })
            .collect();
        if !keyframes.is_empty() {
            return Some(serde_json::Value::Array(keyframes));
        }
    }
    if let Some(recorded) = param.recorded_value().or_else(|| param.value()) {
        return Some(param_value_json(recorded));
    }
    None
}

fn effects_of(view: &typed::Project<'_, '_>, layer: &typed::Layer<'_, '_>) -> Vec<AeEffect> {
    layer
        .effects()
        .into_iter()
        .enumerate()
        .map(|(index, effect)| {
            let params = view.effect_params(&effect);
            let mut defaults = serde_json::Map::new();
            let mut param_values = serde_json::Map::new();
            let mut definitions = Vec::new();
            let mut arbitrary = None;
            let mut curves = None;
            let mut levels = None;
            let mut hue_saturation = None;
            let mut mesh_warp = None;
            let mut extractor = None;
            let mut cryptomatte = None;
            let mut identifier_channel = None;
            let mut expressions = Vec::new();
            for param in &params {
                let default = param.pard_default();
                let value = param.value();
                if let Some(sampled) = param_params_json(param) {
                    param_values.insert(param.match_name.clone(), sampled);
                }
                definitions.push(serde_json::json!({
                    "index": param.index,
                    "matchName": param.match_name,
                    "name": param.name,
                    "kind": param_kind_name(param.kind),
                    "default": default.map(param_value_json),
                    "value": value.map(param_value_json),
                    "animated": param.is_animated(),
                    "items": param.items,
                    "min": param.valid_min(),
                    "max": param.valid_max(),
                    "popupIndex": param.popup_selected_index(),
                }));
                if let Some(default) = default {
                    defaults.insert(param.match_name.clone(), param_value_json(default));
                }
                if let Some(property) = param.stored() {
                    if let Some(source) = property.expression() {
                        if !source.is_empty() {
                            expressions.push(AeExpression {
                                property: param.match_name.clone(),
                                axis: String::new(),
                                match_name: Some(param.match_name.clone()),
                                effect_index: Some((index + 1) as u32),
                                source,
                                enabled: property.expression_enabled().unwrap_or(true),
                                disabled: property
                                    .expression_flags()
                                    .is_some_and(|flags| flags.disabled()),
                                error: None,
                            });
                        }
                    }
                }
                if arbitrary.is_none() {
                    if let Some(data) = effect.arbitrary_data(&param.match_name) {
                        let decoded = decode_effect_arbitrary(data);
                        arbitrary = decoded.0;
                        curves = decoded.1;
                        levels = decoded.2;
                        hue_saturation = decoded.3;
                        mesh_warp = decoded.4;
                        extractor = decoded.5;
                        cryptomatte = decoded.6;
                        identifier_channel = decoded.7;
                    }
                }
            }
            let effect_type = effect_type_of(effect.match_name());
            if effect.match_name() == "ADBE Gamma/Pedestal/Gain2" {
                if let Some(color) = gain_color_param(&param_values) {
                    param_values.insert("color".to_string(), color);
                }
            }
            AeEffect {
                effect_index: (index + 1) as u32,
                match_name: effect.match_name().to_string(),
                effect_type,
                id: None,
                display_name: effect.display_name(),
                category: None,
                enabled: effect.enabled().unwrap_or(true),
                definition_source: Some(
                    match view.definition_source(&effect) {
                        typed::DefinitionSource::Instance => "instance",
                        typed::DefinitionSource::Project => "project",
                        typed::DefinitionSource::OtherInstance => "otherInstance",
                        typed::DefinitionSource::Missing => "missing",
                    }
                    .to_string(),
                ),
                defaults: (!defaults.is_empty()).then_some(serde_json::Value::Object(defaults)),
                param_definitions: Some(serde_json::Value::Array(definitions)),
                arbitrary,
                curves,
                levels,
                hue_saturation,
                mesh_warp,
                extractor,
                cryptomatte,
                identifier_channel,
                expressions,
                params: (!param_values.is_empty())
                    .then_some(serde_json::Value::Object(param_values)),
            }
        })
        .collect()
}

fn sequence_alias_is_folder(path: Option<&str>, sequence: &typed::SequenceInfo) -> bool {
    let Some(path) = path else {
        return false;
    };
    let Some(last) = path.rsplit(['/', '\\']).next() else {
        return false;
    };
    if sequence.suffix.is_empty() {
        return false;
    }
    let Some(stem) = last.strip_suffix(&sequence.suffix) else {
        return true;
    };
    let Some(number) = stem.strip_prefix(&sequence.prefix) else {
        return true;
    };
    number.is_empty() || !number.chars().all(|ch| ch.is_ascii_digit())
}

fn sequence_base_name(sequence: &typed::SequenceInfo) -> Option<String> {
    let suffix = if !sequence.suffix.is_empty() {
        sequence.suffix.clone()
    } else {
        let first = sequence.files.first()?;
        first
            .rsplit_once('.')
            .map(|(_, extension)| format!(".{extension}"))
            .unwrap_or_default()
    };
    let prefix = if !sequence.prefix.is_empty() {
        sequence.prefix.clone()
    } else {
        let first = sequence.files.first()?;
        let stem = first.strip_suffix(&suffix).unwrap_or(first);
        let width = usize::try_from(sequence.digits.min(16)).unwrap_or(0);
        let number = if width > 0 {
            format!("{:0width$}", sequence.start, width = width)
        } else {
            sequence.start.to_string()
        };
        stem.strip_suffix(&number)?.to_string()
    };
    Some(format!("{prefix}{suffix}"))
}

pub(super) fn layer_meta_of(
    view: &typed::Project<'_, '_>,
    layer: &typed::Layer<'_, '_>,
    width: u32,
    height: u32,
    index: u32,
) -> LayerMeta {
    let mut meta = LayerMeta {
        ae_layer_id: layer.id().map(i64::from),
        index: Some(index),
        ..LayerMeta::default()
    };
    if let Some(source) = view.layer_source(layer) {
        if let Some(sequence) = source.sequence_info() {
            meta.sequence = true;
            if !sequence.suffix.is_empty() {
                meta.sequence_suffix = Some(sequence.suffix.clone());
            }
            meta.sequence_base_name = sequence_base_name(&sequence);
            meta.sequence_folder_alias = sequence_alias_is_folder(
                source.footage().and_then(|footage| footage.path).as_deref(),
                &sequence,
            );
            meta.frame_rate = source.conform_frame_rate().map(f64::from).or_else(|| {
                source
                    .footage()
                    .map(|footage| footage.frame_rate())
                    .filter(|rate| *rate > 0.0)
            });
        }
    }
    if let Some(header) = layer.header() {
        meta.source_id = header.source_id;
        meta.stretch = header
            .stretch_ratio()
            .and_then(|ratio| ratio.to_f64())
            .map(|ratio| ratio * 100.0);
        meta.quality = Some(
            match header.quality {
                typed::Quality::Best => "best",
                typed::Quality::Draft => "draft",
                typed::Quality::Other(_) => "other",
            }
            .to_string(),
        );
        meta.blending_mode = Some(header.blend_mode.name().to_string());
        meta.label = Some(header.label);
        meta.motion_blur = header.is_motion_blur();
        meta.adjustment = header.is_adjustment();
        meta.guide = header.is_guide();
        meta.collapse = header.collapses_transformations();
        meta.shy = header.is_shy();
        meta.locked = header.is_locked();
        meta.solo = header.is_solo();
        meta.effects_enabled = header.is_effects_enabled();
        meta.audio_enabled = header.is_audio_enabled();
        meta.three_d = header.is_three_d();
        if let Some(root) = layer.properties() {
            let mut expressions = Vec::new();
            collect_expressions(&root, &mut expressions);
            meta.expressions = expressions;
        }
        meta.matte = layer.track_matte().map(|matte| {
            let (mode, inverted) = matte_mode_name(matte.mode);
            AeTrackMatte {
                mode,
                inverted,
                ae_layer_id: matte.layer.map(i64::from),
                ..AeTrackMatte::default()
            }
        });
        // Camera/light structural metadata.
        if header.layer_type == typed::LayerType::Camera || layer.camera_position().is_some() {
            let mut camera = AeCamera {
                zoom: Some(typed::DEFAULT_CAMERA_ZOOM),
                ..AeCamera::default()
            };
            if let Some(position) = layer.camera_position() {
                camera.position = Some(serde_json::json!(position.stored));
            }
            if let Some(root) = layer.properties() {
                if let Some(zoom) =
                    find_prop_value(&root, "ADBE Camera Zoom").and_then(|v| v.first().copied())
                {
                    camera.zoom = Some(zoom);
                }
                camera.point_of_interest = find_prop_value(&root, "ADBE Point of Interest")
                    .or_else(|| find_prop_value(&root, "ADBE Anchor Point"))
                    .map(|values| serde_json::json!(values));
                camera.focus_distance = find_prop_value(&root, "ADBE Camera Focus Distance")
                    .and_then(|v| v.first().copied());
                camera.aperture =
                    find_prop_value(&root, "ADBE Camera Aperture").and_then(|v| v.first().copied());
                camera.blur_level = find_prop_value(&root, "ADBE Camera Blur Level")
                    .and_then(|v| v.first().copied());
                camera.depth_of_field = find_prop_value(&root, "ADBE Camera Depth of Field")
                    .and_then(|v| v.first().copied())
                    .is_some_and(|v| v != 0.0);
                camera.auto_focus = find_prop_value(&root, "ADBE Camera Auto Focus")
                    .and_then(|v| v.first().copied())
                    .is_some_and(|v| v != 0.0);
            }
            if let Some(orientation) = layer.orientation() {
                camera.orientation = Some(serde_json::json!(orientation.degrees));
            }
            meta.camera = Some(camera);
        }
        if let Some(light_type) = header.light_type() {
            let root = layer.properties();
            let number = |name: &str| {
                root.as_ref()
                    .and_then(|root| find_prop_value(root, name))
                    .and_then(|values| values.first().copied())
            };
            let light_type = match light_type {
                typed::LightType::Parallel => "parallel",
                typed::LightType::Spot => "spot",
                typed::LightType::Point => "point",
                typed::LightType::Ambient => "ambient",
                typed::LightType::Other(_) => "other",
            }
            .to_string();
            let color = root
                .as_ref()
                .and_then(|root| find_prop_value(root, "ADBE Light Color"))
                .and_then(|values| rgba_hex(&values));
            let bool_prop = |name: &str| {
                root.as_ref()
                    .and_then(|root| find_prop_value(root, name))
                    .and_then(|values| values.first().copied())
                    .is_some_and(|value| value != 0.0)
            };
            meta.light = Some(AeLight {
                light_type,
                intensity: number("ADBE Light Intensity"),
                color,
                radius: number("ADBE Light Falloff Start").or_else(|| number("ADBE Light Radius")),
                falloff: number("ADBE Light Falloff Distance")
                    .or_else(|| number("ADBE Light Falloff")),
                casts_shadows: bool_prop("ADBE Casts Shadows")
                    || bool_prop("ADBE Light Casts Shadows"),
                shadow_darkness: number("ADBE Light Shadow Darkness"),
                shadow_diffusion: number("ADBE Light Shadow Diffusion"),
                properties: None,
            });
        }
    }
    if meta.expressions.is_empty() {
        if let Some(root) = layer.properties() {
            collect_expressions(&root, &mut meta.expressions);
        }
    }
    if let Some(root) = layer.properties() {
        let mut remap = serde_json::Map::new();
        if let Some(remap_prop) = layer.time_remap() {
            remap.insert("enabled".into(), serde_json::json!(remap_prop.enabled));
            remap.insert(
                "keys".into(),
                serde_json::json!(remap_prop
                    .keys
                    .iter()
                    .map(|key| serde_json::json!({
                        "time": key.time_seconds.unwrap_or(0.0) * 1000.0,
                        "value": key.value_seconds * 1000.0,
                    }))
                    .collect::<Vec<_>>()),
            );
        }
        if !remap.is_empty() {
            meta.time_remap = Some(serde_json::Value::Object(remap));
        }
        meta.markers = markers_of(layer.markers());
        meta.masks = masks_of(layer, width, height);
        meta.shapes = shapes_of(&layer.shape_groups());
        meta.text = text_of(layer);
        meta.effects = effects_of(view, layer);
        meta.layer_styles = layer
            .layer_styles()
            .into_iter()
            .map(|style| {
                let properties: serde_json::Map<String, serde_json::Value> = style
                    .properties
                    .into_iter()
                    .map(|(name, values)| (name, serde_json::json!(values)))
                    .collect();
                AeLayerStyle {
                    name: style.name,
                    properties: (!properties.is_empty())
                        .then_some(serde_json::Value::Object(properties)),
                }
            })
            .collect();
        let _ = root;
    }
    meta
}
