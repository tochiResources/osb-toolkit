#[allow(unused_imports)]
use super::*;

// -- channel <-> JSON -------------------------------------------------------

pub(super) fn parse_channel(value: &Value) -> Result<Channel, String> {
    let keys = value
        .get("keys")
        .and_then(Value::as_array)
        .ok_or_else(|| "a channel needs a `keys` array".to_string())?;
    let dimension = keys
        .first()
        .and_then(|key| key.get("value"))
        .and_then(Value::as_array)
        .map(Vec::len)
        .unwrap_or(1);
    let component = |key: &Value, index: usize| {
        key.get("value")
            .and_then(Value::as_array)
            .and_then(|values| values.get(index))
            .and_then(Value::as_f64)
            .unwrap_or(0.0)
    };
    let easing = |key: &Value| -> OsbEasing {
        crate::json::enum_field::<osb_api::OsbEasing>(key, "easing").unwrap_or(OsbEasing::None)
    };
    match dimension {
        2 => {
            let mut kv = KeyframedValue::new();
            for key in keys {
                let time = key.get("time").and_then(Value::as_f64).unwrap_or(0.0);
                kv.add_eased(
                    time,
                    Vec2::new(component(key, 0), component(key, 1)),
                    easing(key),
                );
            }
            Ok(Channel::Vector2(kv))
        }
        3 => {
            let mut kv = KeyframedValue::new();
            for key in keys {
                let time = key.get("time").and_then(Value::as_f64).unwrap_or(0.0);
                kv.add_eased(
                    time,
                    Vec3::new(component(key, 0), component(key, 1), component(key, 2)),
                    easing(key),
                );
            }
            Ok(Channel::Vector3(kv))
        }
        4 => {
            let mut kv = KeyframedValue::new();
            for key in keys {
                let time = key.get("time").and_then(Value::as_f64).unwrap_or(0.0);
                kv.add_eased(
                    time,
                    Color4::new(
                        component(key, 0),
                        component(key, 1),
                        component(key, 2),
                        component(key, 3),
                    ),
                    easing(key),
                );
            }
            Ok(Channel::Color(kv))
        }
        _ => {
            let mut kv = KeyframedValue::new();
            for key in keys {
                let time = key.get("time").and_then(Value::as_f64).unwrap_or(0.0);
                kv.add_eased(time, component(key, 0), easing(key));
            }
            Ok(Channel::Scalar(kv))
        }
    }
}

/// A keyframe JSON object, including its easing only when it is not linear.
pub(super) fn channel_key_json(time: f64, value: Value, easing: OsbEasing) -> Value {
    if easing == OsbEasing::None {
        json!({ "time": time, "value": value })
    } else {
        json!({ "time": time, "value": value, "easing": easing })
    }
}

pub(super) fn channel_json(channel: &Channel) -> Value {
    let keys: Vec<Value> = match channel {
        Channel::Scalar(kv) => kv
            .keyframes()
            .iter()
            .map(|key| channel_key_json(key.time, json!([key.value]), key.easing))
            .collect(),
        Channel::Vector2(kv) => kv
            .keyframes()
            .iter()
            .map(|key| channel_key_json(key.time, json!([key.value.x, key.value.y]), key.easing))
            .collect(),
        Channel::Vector3(kv) => kv
            .keyframes()
            .iter()
            .map(|key| {
                channel_key_json(
                    key.time,
                    json!([key.value.x, key.value.y, key.value.z]),
                    key.easing,
                )
            })
            .collect(),
        Channel::Color(kv) => kv
            .keyframes()
            .iter()
            .map(|key| {
                channel_key_json(
                    key.time,
                    json!([key.value.r, key.value.g, key.value.b, key.value.a]),
                    key.easing,
                )
            })
            .collect(),
    };
    json!({ "keys": keys })
}

/// The shape a keyframe helper's input (and output) takes.
pub(super) enum KeyframeTarget {
    Channel,
    Commands(CommandType),
}

pub(super) fn read_keyframe_target(input: &Value) -> Result<(Channel, KeyframeTarget), String> {
    if input.get("commands").and_then(Value::as_array).is_some() {
        let commands = parse_commands(input)?;
        let kind = kind_field(input)
            .ok_or_else(|| "`kind` is required when transforming a command channel".to_string())?;
        let channel = sb::command_channel(&commands, kind).ok_or_else(|| {
            "no commands of that kind, or the kind is not a supported keyframe channel".to_string()
        })?;
        Ok((channel, KeyframeTarget::Commands(kind)))
    } else {
        let channel = input
            .get("channel")
            .ok_or_else(|| "this helper needs a `channel` or `commands`".to_string())?;
        Ok((parse_channel(channel)?, KeyframeTarget::Channel))
    }
}

pub(super) fn write_keyframe_target(
    input: &Value,
    target: KeyframeTarget,
    channel: &Channel,
) -> Result<Value, String> {
    match target {
        KeyframeTarget::Channel => Ok(channel_json(channel)),
        KeyframeTarget::Commands(kind) => {
            let commands = parse_commands(input)?;
            // OsbEasing preservation: the resolved segments keep the input easings.
            let easings = sb::command_easings(&commands, kind);
            Ok(commands_json(&sb::apply_command_channel_eased(
                &commands, kind, channel, &easings,
            )))
        }
    }
}

// -- keyframe dispatch ------------------------------------------------------

pub(super) fn dispatch_keyframe(name: &str, input: &Value) -> Result<Value, String> {
    // Constructors that do not consume a channel.
    match name {
        "stagger" => {
            return Ok(json!(h3::stagger(
                usize_field(input, "index", 0),
                number(input, "step", 0.0)
            )))
        }
        "pulse" => {
            return Ok(channel_json(&h3::pulse(
                number(input, "base", 1.0),
                number(input, "amplitude", 0.5),
                number(input, "frequency", 1.0),
                number(input, "phase", 0.0),
                number(input, "step", 0.0),
                number(input, "duration", 1000.0),
            )))
        }
        "scatter" => {
            let seed = input.get("seed").and_then(Value::as_u64).unwrap_or(0);
            let points = h3::scatter(
                seed,
                usize_field(input, "count", 8),
                vec3_field(input, "min", Vec3::new(-100.0, -100.0, 0.0)),
                vec3_field(input, "max", Vec3::new(100.0, 100.0, 0.0)),
                number(input, "spread", 0.0),
            );
            return Ok(Value::Array(
                points
                    .into_iter()
                    .map(|p| json!({ "x": p.x, "y": p.y, "z": p.z }))
                    .collect(),
            ));
        }
        _ => {}
    }

    let (channel, target) = read_keyframe_target(input)?;
    let transformed = match name {
        "flatten" => channel.flatten(axis_field(input), flatten_mode(input)),
        "scaleKeyframes" => channel.scale(number(input, "factor", 1.0)),
        "offsetKeyframes" => {
            if let Some(delta) = input.get("deltaChannel") {
                let delta = parse_channel(delta)?;
                let delta = delta.component(Axis::X).unwrap_or_default();
                channel.offset_by(&delta)
            } else {
                channel.offset(number(input, "delta", 0.0))
            }
        }
        "mirror" => channel.mirror(axis_field(input), number(input, "pivot", 0.0)),
        "randomize" => {
            let seed = input.get("seed").and_then(Value::as_u64).unwrap_or(0);
            channel.randomize(
                axis_field(input),
                number(input, "min", -1.0),
                number(input, "max", 1.0),
                seed,
                number(input, "step", 0.0),
            )
        }
        "reverseKeyframes" => {
            let (start, end) = channel
                .time_range()
                .ok_or_else(|| "the channel is empty".to_string())?;
            channel.reverse(
                opt_number(input, "start").unwrap_or(start),
                opt_number(input, "end").unwrap_or(end),
            )
        }
        "repeatKeyframes" | "loopKeyframes" => channel.repeat(
            usize_field(input, "count", 1),
            bool_field(input, "pingPong", false),
            number(input, "start", 0.0),
            number(input, "end", 0.0),
        ),
        "resampleKeyframes" => {
            channel.resample(number(input, "step", 0.0), usize_field(input, "count", 0))
        }
        "smoothKeyframes" => channel.smooth(usize_field(input, "window", 3)),
        "simplifyKeyframes" => channel.simplify(
            number(input, "tolerance", 0.1),
            usize_field(input, "decimals", 3) as u32,
        ),
        "alignKeyframes" => channel.align(
            number(input, "beat", 500.0),
            number(input, "offset", 0.0),
            usize_field(input, "subdivision", 1) as u32,
        ),
        "easeKeyframes" => {
            channel.ease(crate::json::easing(input), usize_field(input, "samples", 8))
        }
        "mergeKeyframes" => {
            let other = input
                .get("other")
                .ok_or_else(|| "mergeKeyframes needs `other`".to_string())?;
            channel.merge(&parse_channel(other)?, number(input, "amount", 0.5))
        }
        other => return Err(format!("unknown keyframe helper: {other}")),
    };
    write_keyframe_target(input, target, &transformed)
}
