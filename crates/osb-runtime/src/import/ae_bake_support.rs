//! Helpers for After Effects texture baking: hashing, matte compositing,
//! animator selector expressions, glyph channels and marker mapping.

use image::{DynamicImage, ImageFormat, RgbaImage};

use crate::after_effects::{AeChannel, AeItem, AeKeyframe, AeLayer};
use crate::math::Vec2;
use crate::storyboarding::{OsbLoopType, OsbSprite};

use super::ae_bake::AeBakeReport;
use super::ae_raster::AeGlyphTexture;
use super::after_effects::AeStoryboardOptions;

pub(super) fn fnv(seed: u64, bytes: &[u8]) -> u64 {
    let mut hash = seed;
    for byte in bytes {
        hash ^= u64::from(*byte);
        hash = hash.wrapping_mul(0x0100_0000_01b3);
    }
    hash
}

pub(super) fn fnv_number(seed: u64, value: f64) -> u64 {
    fnv(seed, &value.to_bits().to_le_bytes())
}

pub(super) fn strip_texture_identity(layer: &AeLayer) -> AeLayer {
    let mut stripped = layer.clone();
    stripped.id = 0;
    stripped.index = 0;
    stripped.name.clear();
    stripped.source_id = None;
    stripped.source_ae_item_id = None;
    stripped.ae_layer_id = None;
    stripped.osb_layer = None;
    stripped.path = None;
    stripped.origin = crate::storyboarding::OsbOrigin::Centre;
    stripped.parent_id = None;
    stripped.comment = None;
    stripped.layer_group = None;
    stripped.ignore = false;
    stripped.visible = true;
    stripped.start_time = 0.0;
    stripped.end_time = 0.0;
    stripped.channels.clear();
    stripped.expressions.clear();
    stripped.markers.clear();
    stripped.time_remap = None;
    stripped.matte = None;
    stripped
}

pub(super) fn encode_png(image: &RgbaImage) -> Result<Vec<u8>, String> {
    let mut bytes = Vec::new();
    DynamicImage::ImageRgba8(image.clone())
        .write_to(&mut std::io::Cursor::new(&mut bytes), ImageFormat::Png)
        .map_err(|error| error.to_string())?;
    Ok(bytes)
}

pub(super) fn texture_story_prefix(options: &AeStoryboardOptions) -> String {
    let prefix = options
        .texture_prefix
        .clone()
        .unwrap_or_else(|| format!("{}ae/", options.asset_prefix));
    if prefix.is_empty() || prefix.ends_with('/') {
        prefix
    } else {
        format!("{prefix}/")
    }
}

pub(super) fn find_matte_layer<'a>(comp: &'a AeItem, layer: &AeLayer) -> Option<&'a AeLayer> {
    let matte = layer.matte.as_ref()?;
    if let Some(id) = matte.layer_id {
        if let Some(found) = comp.layers.iter().find(|candidate| candidate.id == id) {
            return Some(found);
        }
    }
    if let Some(ae_id) = matte.ae_layer_id {
        if let Some(found) = comp.layers.iter().find(|candidate| {
            candidate.ae_layer_id == Some(ae_id) || i64::from(candidate.id) == ae_id
        }) {
            return Some(found);
        }
    }
    if let Some(name) = &matte.layer_name {
        if let Some(found) = comp.layers.iter().find(|candidate| candidate.name == *name) {
            return Some(found);
        }
    }
    if let Some(index) = matte.layer_index {
        if let Some(found) = comp
            .layers
            .iter()
            .find(|candidate| f64::from(candidate.index) == index)
        {
            return Some(found);
        }
    }
    None
}

pub(super) fn apply_matte_image(
    target: &mut RgbaImage,
    matte: &RgbaImage,
    offset: Vec2,
    inverted: bool,
    luma: bool,
) {
    let (width, height) = target.dimensions();
    let (mw, mh) = matte.dimensions();
    let matte_center = Vec2::new(mw as f64 / 2.0, mh as f64 / 2.0);
    let target_center = Vec2::new(width as f64 / 2.0, height as f64 / 2.0);
    for y in 0..height {
        for x in 0..width {
            let relative_x = x as f64 + 0.5 - target_center.x - offset.x;
            let relative_y = y as f64 + 0.5 - target_center.y - offset.y;
            let sx = (relative_x + matte_center.x).round() as i64;
            let sy = (relative_y + matte_center.y).round() as i64;
            let mut coverage = if sx >= 0 && sy >= 0 && (sx as u32) < mw && (sy as u32) < mh {
                let pixel = matte.get_pixel(sx as u32, sy as u32);
                let alpha = f64::from(pixel[3]) / 255.0;
                if luma {
                    (0.2126 * f64::from(pixel[0])
                        + 0.7152 * f64::from(pixel[1])
                        + 0.0722 * f64::from(pixel[2]))
                        / 255.0
                        * alpha
                } else {
                    alpha
                }
            } else {
                0.0
            };
            if inverted {
                coverage = 1.0 - coverage;
            }
            let pixel = target.get_pixel_mut(x, y);
            pixel[3] = (f64::from(pixel[3]) * coverage.clamp(0.0, 1.0))
                .round()
                .clamp(0.0, 255.0) as u8;
        }
    }
}

pub(super) fn channel_axis<'a>(
    layer: &'a AeLayer,
    property: &str,
    axis: &str,
) -> Option<&'a [AeKeyframe]> {
    layer
        .channels
        .iter()
        .find(|channel| channel.property == property && channel.axis == axis)
        .map(|channel| channel.keyframes.as_slice())
}

pub(super) fn evaluate_layer_channel(
    layer: &AeLayer,
    property: &str,
    axis: &str,
    time: f64,
    default: f64,
) -> f64 {
    channel_axis(layer, property, axis)
        .and_then(|keys| crate::after_effects::sample_channel_keyframes(keys, time))
        .map_or(default, |(value, _)| value)
}

pub(super) fn duplicate_key(start: f64, end: f64, value: f64) -> Vec<AeKeyframe> {
    vec![
        AeKeyframe {
            time: start,
            value,
            ..AeKeyframe::default()
        },
        AeKeyframe {
            time: end.max(start),
            value,
            ..AeKeyframe::default()
        },
    ]
}

pub(super) fn text_animator_weights(
    layer: &AeLayer,
    comp: &AeItem,
    options: &AeStoryboardOptions,
    report: &mut AeBakeReport,
    time_ms: f64,
) -> Vec<Vec<f64>> {
    let Some(text) = layer.text.as_ref() else {
        return Vec::new();
    };
    let total = text.input.chars().count();
    let limits = crate::after_effects::ExprLimits::default();
    let mut out = Vec::new();
    for animator in &text.animators {
        let mut weights = Vec::new();
        let mut has_expression = false;
        for selector in &animator.selectors {
            let Some(source) = &selector.expression else {
                continue;
            };
            has_expression = true;
            if !options.expression_enabled {
                report.unsupported.push(format!(
                    "selector-expression: disabled by options on `{}`",
                    layer.name
                ));
                continue;
            }
            for index in 1..=total {
                match crate::after_effects::expressions::evaluate_selector_expression(
                    source,
                    time_ms,
                    &layer.name,
                    &comp.name,
                    index,
                    total,
                    100.0,
                    &limits,
                ) {
                    Ok(value) => {
                        weights.push((value / 100.0).clamp(0.0, 1.0));
                    }
                    Err(error) => {
                        report
                            .unsupported
                            .push(format!("selector-expression: `{}`: {error}", layer.name));
                        weights = Vec::new();
                        break;
                    }
                }
            }
            if !weights.is_empty() {
                break;
            }
        }
        if has_expression {
            out.push(weights);
        } else {
            out.push(Vec::new());
        }
    }
    out
}

pub(super) fn apply_markers(sprite: &mut OsbSprite, layer: &AeLayer, report: &mut AeBakeReport) {
    for marker in &layer.markers {
        let comment = marker.comment.trim();
        let lower = comment.to_ascii_lowercase();
        if lower == "loop" || lower.starts_with("loop;") || lower.starts_with("loop:") {
            let spec = comment
                .split([';', ':'])
                .nth(1)
                .unwrap_or("LoopForever")
                .trim();
            let loop_type = if spec.eq_ignore_ascii_case("LoopOnce") {
                OsbLoopType::LoopOnce
            } else {
                OsbLoopType::LoopForever
            };
            let end = layer.end_time.max(marker.time + 1.0);
            sprite.loop_(marker.time, end, 0, loop_type);
            report
                .markers
                .push(format!("{}: loop from marker `{comment}`", layer.name));
        } else if lower.starts_with("trigger;") || lower.starts_with("trigger:") {
            let mut parts = comment.split([';', ':']);
            let _ = parts.next();
            let name = parts.next().map(str::trim).unwrap_or("trigger");
            let group = parts
                .next()
                .and_then(|value| value.trim().parse::<i32>().ok())
                .unwrap_or(0);
            let trigger = sprite.start_trigger(name, group);
            trigger.start_time = marker.time;
            trigger.end_time = layer.end_time.max(marker.time + 1.0);
            report
                .markers
                .push(format!("{}: trigger `{name}` from marker", layer.name));
        }
    }
}

pub(super) fn glyph_channels(
    layer: &AeLayer,
    glyph: &AeGlyphTexture,
    start: f64,
    end: f64,
) -> Vec<AeChannel> {
    let mut channels = Vec::new();
    let position_axis = |axis: &str, offset: f64| {
        let base = channel_axis(layer, "position", axis);
        if let Some(keys) = base.filter(|keys| keys.len() >= 2) {
            keys.iter()
                .map(|key| {
                    let mut key = key.clone();
                    key.value += offset;
                    key
                })
                .collect()
        } else {
            let value = evaluate_layer_channel(layer, "position", axis, start, 0.0) + offset;
            duplicate_key(start, end, value)
        }
    };
    channels.push(AeChannel {
        property: "position".to_string(),
        axis: "x".to_string(),
        keyframes: position_axis("x", glyph.center.x),
    });
    channels.push(AeChannel {
        property: "position".to_string(),
        axis: "y".to_string(),
        keyframes: position_axis("y", glyph.center.y),
    });
    let scale_axis = |axis: &str, factor: f64| {
        let base = channel_axis(layer, "scale", axis);
        if let Some(keys) = base.filter(|keys| keys.len() >= 2) {
            keys.iter()
                .map(|key| {
                    let mut key = key.clone();
                    key.value *= factor;
                    key
                })
                .collect()
        } else {
            let value = evaluate_layer_channel(layer, "scale", axis, start, 1.0) * factor;
            duplicate_key(start, end, value)
        }
    };
    channels.push(AeChannel {
        property: "scale".to_string(),
        axis: "x".to_string(),
        keyframes: scale_axis("x", glyph.scale.x),
    });
    channels.push(AeChannel {
        property: "scale".to_string(),
        axis: "y".to_string(),
        keyframes: scale_axis("y", glyph.scale.y),
    });
    let rotation = channel_axis(layer, "rotation", "");
    let rotation_keys = if let Some(keys) = rotation.filter(|keys| keys.len() >= 2) {
        keys.iter()
            .map(|key| {
                let mut key = key.clone();
                key.value += glyph.rotation;
                key
            })
            .collect()
    } else {
        let value = evaluate_layer_channel(layer, "rotation", "", start, 0.0) + glyph.rotation;
        duplicate_key(start, end, value)
    };
    channels.push(AeChannel {
        property: "rotation".to_string(),
        axis: String::new(),
        keyframes: rotation_keys,
    });
    let opacity = channel_axis(layer, "opacity", "");
    let opacity_keys = if let Some(keys) = opacity.filter(|keys| keys.len() >= 2) {
        keys.iter()
            .map(|key| {
                let mut key = key.clone();
                key.value *= glyph.opacity;
                key
            })
            .collect()
    } else {
        let value = evaluate_layer_channel(layer, "opacity", "", start, 1.0) * glyph.opacity;
        duplicate_key(start, end, value)
    };
    channels.push(AeChannel {
        property: "opacity".to_string(),
        axis: String::new(),
        keyframes: opacity_keys,
    });
    channels.push(AeChannel {
        property: "fillColor".to_string(),
        axis: String::new(),
        keyframes: vec![
            AeKeyframe {
                time: start,
                value: 0.0,
                text: Some(glyph.color.clone()),
                ..AeKeyframe::default()
            },
            AeKeyframe {
                time: end.max(start),
                value: 0.0,
                text: Some(glyph.color.clone()),
                ..AeKeyframe::default()
            },
        ],
    });
    channels
}
