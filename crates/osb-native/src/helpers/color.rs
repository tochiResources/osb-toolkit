#[allow(unused_imports)]
use super::*;

// -- color dispatch ---------------------------------------------------------

pub(super) fn color_field(input: &Value, key: &str, default: Color4) -> Color4 {
    input.get(key).map(parse_color_value).unwrap_or(default)
}

/// Parses a color from `{ r, g, b, a }` or `[r, g, b, a]` (alpha defaults to 1).
pub(super) fn parse_color_value(value: &Value) -> Color4 {
    if let Some(array) = value.as_array() {
        let at = |index: usize, fallback: f64| {
            array.get(index).and_then(Value::as_f64).unwrap_or(fallback)
        };
        return Color4::new(at(0, 0.0), at(1, 0.0), at(2, 0.0), at(3, 1.0));
    }
    let component =
        |key: &str, fallback: f64| value.get(key).and_then(Value::as_f64).unwrap_or(fallback);
    Color4::new(
        component("r", 0.0),
        component("g", 0.0),
        component("b", 0.0),
        component("a", 1.0),
    )
}

pub(super) fn color_json(color: Color4) -> Value {
    json!({ "r": color.r, "g": color.g, "b": color.b, "a": color.a })
}

/// Parses a `Vec4` from `[x, y, z, w]` or `{ x, y, z, w }`.
pub(super) fn parse_vec4_value(value: &Value, default: Vec4) -> Vec4 {
    if let Some(array) = value.as_array() {
        let at = |index: usize, fallback: f64| {
            array.get(index).and_then(Value::as_f64).unwrap_or(fallback)
        };
        return Vec4::new(
            at(0, default.x),
            at(1, default.y),
            at(2, default.z),
            at(3, default.w),
        );
    }
    let component =
        |key: &str, fallback: f64| value.get(key).and_then(Value::as_f64).unwrap_or(fallback);
    Vec4::new(
        component("x", default.x),
        component("y", default.y),
        component("z", default.z),
        component("w", default.w),
    )
}

pub(super) fn color_space(input: &Value) -> ColorSpace {
    input
        .get("space")
        .and_then(Value::as_str)
        .and_then(ColorSpace::parse)
        .unwrap_or(ColorSpace::Rgb)
}

pub(super) fn color_stops(input: &Value) -> Vec<ColorStop> {
    input
        .get("stops")
        .and_then(Value::as_array)
        .map(|list| {
            list.iter()
                .map(|stop| ColorStop {
                    offset: stop.get("offset").and_then(Value::as_f64).unwrap_or(0.0),
                    color: color_field(stop, "color", Color4::WHITE),
                })
                .collect()
        })
        .unwrap_or_default()
}

/// Applies a named CSS/Sass-style single-color helper.
pub(super) fn apply_named_color(color: Color4, op: &str, input: &Value) -> Result<Color4, String> {
    Ok(match op {
        "lighten" => color_ops::lighten(color, number(input, "amount", 0.1)),
        "darken" => color_ops::darken(color, number(input, "amount", 0.1)),
        "saturate" => color_ops::saturate(color, number(input, "amount", 0.1)),
        "desaturate" => color_ops::desaturate(color, number(input, "amount", 0.1)),
        "adjustHue" | "rotateHue" => color_ops::adjust_hue(color, number(input, "degrees", 0.0)),
        "complement" => color_ops::complement(color),
        "grayscale" => color_ops::grayscale(color),
        "invert" => color_ops::invert(color),
        "mix" => color_ops::mix(
            color,
            color_field(input, "other", Color4::BLACK),
            number(input, "weight", 0.5),
        ),
        "tint" => color_ops::tint(color, number(input, "weight", 0.5)),
        "shade" => color_ops::shade(color, number(input, "weight", 0.5)),
        "opacify" | "fadeIn" => color_ops::opacify(color, number(input, "amount", 0.1)),
        "transparentize" | "fadeOut" => {
            color_ops::transparentize(color, number(input, "amount", 0.1))
        }
        "withAlpha" | "fade" => color_ops::with_alpha(color, number(input, "alpha", 1.0)),
        "setComponent" => color_ops::set_component(
            color,
            color_space(input),
            usize_field(input, "component", 0),
            number(input, "value", 0.0),
        ),
        other => return Err(format!("unknown color op: {other}")),
    })
}

pub(super) fn dispatch_color(name: &str, input: &Value) -> Result<Value, String> {
    let space = color_space(input);

    // Channel-based color helpers operate on a color keyframe channel.
    if let Some(channel_value) = input.get("channel") {
        let channel = parse_channel(channel_value)?;
        let result = match name {
            "offsetChannel" => color_ops::offset_channel(
                &channel,
                space,
                parse_vec4_value(input.get("delta").unwrap_or(&Value::Null), Vec4::ZERO),
            ),
            "scaleChannel" => color_ops::scale_channel(
                &channel,
                space,
                parse_vec4_value(
                    input.get("factor").unwrap_or(&Value::Null),
                    Vec4::new(1.0, 1.0, 1.0, 1.0),
                ),
            ),
            "randomizeChannel" => {
                let seed = input.get("seed").and_then(Value::as_u64).unwrap_or(0);
                let min = parse_vec4_value(
                    input.get("min").unwrap_or(&Value::Null),
                    Vec4::new(-0.1, -0.1, -0.1, 0.0),
                );
                let max = parse_vec4_value(
                    input.get("max").unwrap_or(&Value::Null),
                    Vec4::new(0.1, 0.1, 0.1, 0.0),
                );
                color_ops::randomize_channel(&channel, space, seed, min, max)
            }
            "applyChannel" => {
                let op = input
                    .get("op")
                    .and_then(Value::as_str)
                    .ok_or_else(|| "applyChannel needs an `op`".to_string())?;
                color_ops::transform_channel(&channel, |color| {
                    apply_named_color(color, op, input).unwrap_or(color)
                })
            }
            other => return Err(format!("unknown color channel helper: {other}")),
        };
        return Ok(channel_json(&result));
    }

    // Value helpers.
    Ok(match name {
        "toSpace" => {
            let value = space.to_space(color_field(input, "color", Color4::WHITE));
            json!([value.x, value.y, value.z, value.w])
        }
        "fromSpace" => color_json(space.from_space(parse_vec4_value(
            input.get("value").unwrap_or(&Value::Null),
            Vec4::ZERO,
        ))),
        "offset" => color_json(color_ops::offset_color(
            color_field(input, "color", Color4::WHITE),
            space,
            parse_vec4_value(input.get("delta").unwrap_or(&Value::Null), Vec4::ZERO),
        )),
        "scale" => color_json(color_ops::scale_color(
            color_field(input, "color", Color4::WHITE),
            space,
            parse_vec4_value(
                input.get("factor").unwrap_or(&Value::Null),
                Vec4::new(1.0, 1.0, 1.0, 1.0),
            ),
        )),
        "randomize" => {
            let seed = input.get("seed").and_then(Value::as_u64).unwrap_or(0);
            let mut rng = Rng::new(seed);
            let min = parse_vec4_value(
                input.get("min").unwrap_or(&Value::Null),
                Vec4::new(-0.1, -0.1, -0.1, 0.0),
            );
            let max = parse_vec4_value(
                input.get("max").unwrap_or(&Value::Null),
                Vec4::new(0.1, 0.1, 0.1, 0.0),
            );
            color_json(color_ops::randomize_color(
                color_field(input, "color", Color4::WHITE),
                space,
                &mut rng,
                min,
                max,
            ))
        }
        "apply" => {
            let op = input
                .get("op")
                .and_then(Value::as_str)
                .ok_or_else(|| "apply needs an `op`".to_string())?;
            color_json(apply_named_color(
                color_field(input, "color", Color4::WHITE),
                op,
                input,
            )?)
        }
        "gradient" => color_json(color_ops::sample_gradient(
            &color_stops(input),
            number(input, "t", 0.0),
            space,
            bool_field(input, "repeat", false),
        )),
        "gradientChannel" => channel_json(&color_ops::gradient_channel(
            &color_stops(input),
            space,
            usize_field(input, "count", 16),
            number(input, "start", 0.0),
            number(input, "end", 1000.0),
            bool_field(input, "repeat", false),
        )),
        "lighten" | "darken" | "saturate" | "desaturate" | "adjustHue" | "rotateHue"
        | "complement" | "grayscale" | "invert" | "mix" | "tint" | "shade" | "opacify"
        | "fadeIn" | "transparentize" | "fadeOut" | "withAlpha" | "fade" | "setComponent" => {
            color_json(apply_named_color(
                color_field(input, "color", Color4::WHITE),
                name,
                input,
            )?)
        }
        other => return Err(format!("unknown color helper: {other}")),
    })
}
