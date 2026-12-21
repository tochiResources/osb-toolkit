//! Layer-style SDF approximations and small helpers for baked textures.

use image::RgbaImage;
use osb_api::after_effects::AeLayer;
use osb_api::{RgbaColor, Vector2};

use crate::compose::{
    apply_bevel, apply_color_overlay, apply_drop_shadow, apply_glow, apply_stroke, DropShadow,
    GlowStyle, StrokePosition,
};

fn first_number(value: &serde_json::Value) -> Option<f64> {
    value
        .as_f64()
        .or_else(|| value.as_array()?.first()?.as_f64())
}

fn style_number(style: &osb_api::after_effects::AeLayerStyle, keys: &[&str], default: f64) -> f64 {
    let Some(map) = style
        .properties
        .as_ref()
        .and_then(serde_json::Value::as_object)
    else {
        return default;
    };
    for (key, value) in map {
        let lower = key.to_ascii_lowercase();
        if keys
            .iter()
            .any(|needle| lower == *needle || lower.ends_with(needle))
        {
            if let Some(number) = first_number(value) {
                return number;
            }
        }
    }
    default
}

fn style_color(
    style: &osb_api::after_effects::AeLayerStyle,
    keys: &[&str],
    default: RgbaColor,
) -> RgbaColor {
    let Some(map) = style
        .properties
        .as_ref()
        .and_then(serde_json::Value::as_object)
    else {
        return default;
    };
    for (key, value) in map {
        let lower = key.to_ascii_lowercase();
        if !keys.iter().any(|needle| lower.contains(needle)) {
            continue;
        }
        let Some(items) = value.as_array() else {
            continue;
        };
        let channels: Vec<f64> = items.iter().filter_map(first_number).collect();
        if channels.len() < 3 {
            continue;
        }
        let scaled = channels.iter().any(|channel| *channel > 1.000_001);
        let byte = |value: f64| {
            if scaled {
                value.round().clamp(0.0, 255.0) as u8
            } else {
                (value * 255.0).round().clamp(0.0, 255.0) as u8
            }
        };
        return RgbaColor {
            r: byte(channels[0]),
            g: byte(channels[1]),
            b: byte(channels[2]),
            a: channels.get(3).map_or(255, |alpha| byte(*alpha)),
        };
    }
    default
}

/// Apply Ae layer styles in order using the SDF approximations in
/// [`crate::compose`].
pub fn apply_layer_styles(image: &mut RgbaImage, layer: &AeLayer, scale: f64) {
    let scale = scale.clamp(0.1, 8.0);
    let original = image.clone();
    for style in &layer.layer_styles {
        let name = style.name.to_ascii_lowercase();
        if name.contains("drop shadow") {
            let angle = style_number(style, &["angle", "direction", "0001"], 135.0);
            let value2 = style_number(style, &["opacity", "0002"], 50.301);
            let opacity = if value2 > 1.0 { value2 / 100.0 } else { value2 }.clamp(0.0, 1.0);
            let distance = style_number(style, &["distance"], 4.0) * scale;
            let blur = style_number(style, &["softness", "size", "blur"], 2.0) * scale;
            let radians = angle.to_radians();
            let shadow = DropShadow {
                color: style_color(
                    style,
                    &["color", "0003"],
                    RgbaColor {
                        r: 0,
                        g: 0,
                        b: 0,
                        a: 255,
                    },
                ),
                offset: Vector2 {
                    x: radians.cos() * distance,
                    y: radians.sin() * distance,
                },
                blur: blur.max(0.5),
                spread: style_number(style, &["spread", "choke"], 0.0) * scale,
                opacity,
            };
            *image = apply_drop_shadow(image, &shadow);
        } else if name.contains("outer glow") || name.contains("inner glow") {
            let inner = name.contains("inner");
            let value = style_number(style, &["size", "radius", "0002", "0003"], 10.0);
            let radius = (value.abs().clamp(1.0, 100.0) / 10.0).max(0.5) * scale;
            let glow = GlowStyle {
                color: style_color(
                    style,
                    &["color"],
                    RgbaColor {
                        r: 255,
                        g: 255,
                        b: 255,
                        a: 255,
                    },
                ),
                radius,
                opacity: 0.75,
                inner,
            };
            *image = apply_glow(image, &glow);
        } else if name.contains("bevel") || name.contains("emboss") {
            let angle = style_number(style, &["angle", "0001"], 45.0);
            let depth = style_number(style, &["depth", "size", "0002"], 2.0) * scale;
            *image = apply_bevel(
                image,
                angle,
                depth.max(0.5),
                RgbaColor {
                    r: 255,
                    g: 255,
                    b: 255,
                    a: 255,
                },
                RgbaColor {
                    r: 0,
                    g: 0,
                    b: 0,
                    a: 255,
                },
            );
        } else if name.contains("color overlay") {
            let value = style_number(style, &["opacity", "0001"], 100.0);
            let opacity = if value > 1.0 { value / 100.0 } else { value }.clamp(0.0, 1.0);
            *image = apply_color_overlay(
                image,
                style_color(
                    style,
                    &["color"],
                    RgbaColor {
                        r: 255,
                        g: 255,
                        b: 255,
                        a: 255,
                    },
                ),
                opacity,
            );
        } else if name.contains("stroke") {
            let width = style_number(style, &["size", "width", "0001"], 1.0) * scale;
            *image = apply_stroke(
                image,
                style_color(
                    style,
                    &["color"],
                    RgbaColor {
                        r: 0,
                        g: 0,
                        b: 0,
                        a: 255,
                    },
                ),
                width.max(1.0),
                StrokePosition::Center,
                1.0,
            );
        }
    }
    let _ = (&original, scale);
}
