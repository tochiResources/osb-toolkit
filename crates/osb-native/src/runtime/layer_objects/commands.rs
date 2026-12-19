#[allow(unused_imports)]
use super::*;

// -- commands --------------------------------------------------------------

/// A command request normalized from any of the command operation shapes.
pub(super) struct Command2 {
    pub(super) kind: String,
    pub(super) easing: EasingValue,
    pub(super) start_time: f64,
    pub(super) end_time: f64,
    pub(super) start: Value,
    pub(super) end: Value,
    pub(super) parameter: Value,
}

pub(super) fn raw_value(value: Option<&Value>) -> Option<Value> {
    let value = value.filter(|value| !value.is_null())?;
    // Typed `CommandValue` payloads (`{ kind, value }`) become raw values.
    if value.get("kind").is_some() {
        if let Ok(parsed) = serde_json::from_value::<osb_api::CommandValue>(value.clone()) {
            return Some(command_value_to_raw(&parsed));
        }
    }
    Some(value.clone())
}

pub(super) fn parse_command(name: &str, value: &Value) -> Result<Command2, String> {
    let kind = if name == "command" {
        let kind: StoryboardCommandKind = value
            .get("kind")
            .cloned()
            .map(serde_json::from_value)
            .transpose()
            .map_err(|error| format!("invalid command kind: {error}"))?
            .ok_or_else(|| "a command needs a `kind`".to_string())?;
        serde_json::to_value(kind)
            .ok()
            .and_then(|kind| kind.as_str().map(str::to_string))
            .unwrap_or_default()
    } else {
        name.to_string()
    };
    let start_time = value
        .get("startTime")
        .and_then(Value::as_f64)
        .unwrap_or(0.0);
    let end_time = value
        .get("endTime")
        .and_then(Value::as_f64)
        .unwrap_or(start_time);
    let toggle = matches!(kind.as_str(), "additive" | "flipH" | "flipV");
    let start = if toggle {
        json!(1.0)
    } else {
        raw_value(value.get("start"))
            .or_else(|| raw_value(value.get("opacity")))
            .or_else(|| raw_value(value.get("color")))
            .ok_or_else(|| format!("`{kind}` needs a start value"))?
    };
    let end = if toggle {
        json!(1.0)
    } else {
        raw_value(value.get("end")).unwrap_or_else(|| start.clone())
    };
    Ok(Command2 {
        kind,
        easing: crate::json::easing_value(value),
        start_time,
        end_time,
        start,
        end,
        parameter: value.get("parameter").cloned().unwrap_or(Value::Null),
    })
}

pub(super) fn number(value: &Value) -> f64 {
    value.as_f64().unwrap_or(0.0)
}

pub(super) fn component(value: &Value, key: &str, default: f64) -> f64 {
    value.get(key).and_then(Value::as_f64).unwrap_or(default)
}

pub(super) fn vector2(value: &Value) -> [f64; 2] {
    match value.as_f64() {
        Some(uniform) => [uniform, uniform],
        None => [component(value, "x", 0.0), component(value, "y", 0.0)],
    }
}

pub(super) fn vector3(value: &Value) -> [f64; 3] {
    match value.as_f64() {
        Some(uniform) => [uniform, uniform, uniform],
        None => [
            component(value, "x", 0.0),
            component(value, "y", 0.0),
            component(value, "z", 0.0),
        ],
    }
}

pub(super) fn vector4(value: &Value) -> [f64; 4] {
    [
        component(value, "x", 0.0),
        component(value, "y", 0.0),
        component(value, "z", 0.0),
        component(value, "w", 1.0),
    ]
}

pub(super) fn rgba(value: &Value) -> [f64; 4] {
    [
        component(value, "r", 1.0),
        component(value, "g", 1.0),
        component(value, "b", 1.0),
        component(value, "a", 1.0),
    ]
}

/// An HSB(A) color (`r` = hue in degrees, `g` = saturation, `b` = brightness) as RGBA.
pub(super) fn hsba(value: &Value) -> [f64; 4] {
    let [hue, saturation, brightness, alpha] = rgba(value);
    let hue = hue.rem_euclid(360.0) / 60.0;
    let chroma = brightness * saturation;
    let x = chroma * (1.0 - (hue % 2.0 - 1.0).abs());
    let (r, g, b) = match hue as u32 {
        0 => (chroma, x, 0.0),
        1 => (x, chroma, 0.0),
        2 => (0.0, chroma, x),
        3 => (0.0, x, chroma),
        4 => (x, 0.0, chroma),
        _ => (chroma, 0.0, x),
    };
    let m = brightness - chroma;
    [r + m, g + m, b + m, alpha]
}

/// The eased progress of `easing` at linear progress `t`.
pub(super) fn eased(easing: &EasingValue, t: f64) -> f64 {
    let (easing, easing_intensity, cubic_bezier) = (*easing).to_runtime();
    Command {
        start_time: 0.0,
        end_time: 1.0,
        easing,
        easing_intensity,
        cubic_bezier,
        start_value: RuntimeValue::Scalar(0.0),
        end_value: RuntimeValue::Scalar(1.0),
    }
    .value_at(t)
    .as_scalar()
}

/// The `(time, progress, easing)` keys a command becomes: its two ends when the
/// easing is a plain named easing (`named` is whether the keys can carry it),
/// otherwise linear samples of the eased curve.
pub(super) fn command_keys(command: &Command2, named: bool) -> Vec<(f64, f64, Option<OsbEasing>)> {
    let span = command.end_time - command.start_time;
    let plain = match &command.easing {
        EasingValue::OsbEasing(easing) if named || *easing == OsbEasing::None => Some(*easing),
        _ => None,
    };
    match plain {
        Some(easing) => vec![
            (command.start_time, 0.0, Some(easing)),
            (command.end_time, 1.0, None),
        ],
        None if span <= 0.0 => vec![
            (command.start_time, 0.0, None),
            (command.end_time, 1.0, None),
        ],
        None => {
            let steps = (span / EASING_STEP).ceil().max(2.0) as usize;
            (0..=steps)
                .map(|step| {
                    let t = step as f64 / steps as f64;
                    (
                        command.start_time + span * t,
                        eased(&command.easing, t),
                        None,
                    )
                })
                .collect()
        }
    }
}

pub(super) fn lerp(a: &[f64], b: &[f64], t: f64) -> Vec<f64> {
    a.iter().zip(b).map(|(a, b)| a + (b - a) * t).collect()
}

/// Appends keys for `command` to a keyframe list, holding the previous value until
/// the command starts (a storyboard value does not change between commands).
#[allow(clippy::too_many_arguments)]
pub(super) fn push_keys<K>(
    keys: &mut Vec<K>,
    command: &Command2,
    named: bool,
    start: &[f64],
    end: &[f64],
    time_of: impl Fn(&K) -> f64,
    value_of: impl Fn(&K) -> Vec<f64>,
    make: impl Fn(f64, Vec<f64>, Option<OsbEasing>) -> K,
) {
    if let Some(last) = keys.last() {
        if time_of(last) < command.start_time {
            let held = value_of(last);
            keys.push(make(command.start_time, held, None));
        }
    }
    for (time, progress, easing) in command_keys(command, named) {
        keys.push(make(time, lerp(start, end, progress), easing));
    }
    keys.sort_by(|a, b| time_of(a).total_cmp(&time_of(b)));
}

/// A keyframe list's value at `time` (the latest key at or before it).
pub(super) fn value_at<K>(
    keys: &[K],
    time: f64,
    default: &[f64],
    time_of: impl Fn(&K) -> f64,
    value_of: impl Fn(&K) -> Vec<f64>,
) -> Vec<f64> {
    keys.iter()
        .rev()
        .find(|key| time_of(key) <= time)
        .or_else(|| keys.first())
        .map(value_of)
        .unwrap_or_else(|| default.to_vec())
}

// 2D --------------------------------------------------------------------------

pub(super) fn command2d(
    runtime: &mut OsbTKRuntime,
    id: u64,
    name: &str,
    value: &Value,
) -> Result<(), String> {
    let command = parse_command(name, value)?;
    if let Some(handle) = backing_sprite(runtime, id) {
        sprite_command(runtime, handle, &command)?;
        mirror_sprite_commands(runtime, id, handle);
        return Ok(());
    }
    let node = stored2d(runtime, id).ok_or("the stored object no longer exists")?;
    channel_command(node, &command)
}

/// Applies a command to the storyboard sprite backing a plain sprite, exactly as
/// `Sprite.command` does; per-axis commands become their vector command with the
/// other axis held.
pub(super) fn sprite_command(
    runtime: &mut OsbTKRuntime,
    handle: SpriteHandle,
    command: &Command2,
) -> Result<(), String> {
    let state = runtime.storyboard.sprite_state(handle, command.start_time);
    let axis = |vector: osb_runtime::math::Vec2, x: bool, value: &Value| {
        if x {
            json!({ "x": number(value), "y": vector.y })
        } else {
            json!({ "x": vector.x, "y": number(value) })
        }
    };
    let (kind, start, end) = match command.kind.as_str() {
        "scaleX" | "scaleY" => {
            let x = command.kind == "scaleX";
            (
                "scaleVec",
                axis(state.scale, x, &command.start),
                axis(state.scale, x, &command.end),
            )
        }
        "anchorX" | "anchorY" => {
            let x = command.kind == "anchorX";
            (
                "anchor",
                axis(state.anchor, x, &command.start),
                axis(state.anchor, x, &command.end),
            )
        }
        "rotateX" | "rotateY" | "orientation" => {
            return Err(format!(
                "a plain 2D sprite has no `{}`; create the object on a `Layer3d` instead",
                command.kind
            ))
        }
        kind => (kind, command.start.clone(), command.end.clone()),
    };
    let request = json!({
        "kind": kind,
        "easing": command.easing,
        "startTime": command.start_time,
        "endTime": command.end_time,
        "start": start,
        "end": end,
        "parameter": command.parameter,
    });
    apply_sprite_command(runtime.storyboard.sprite_mut(handle), &request)
}

pub(super) fn channel_keys(channel: &mut Option<Channel2d>) -> &mut Vec<ChannelKeyframe> {
    &mut channel
        .get_or_insert_with(|| Channel2d { keys: Vec::new() })
        .keys
}

pub(super) fn push_channel(
    channel: &mut Option<Channel2d>,
    command: &Command2,
    start: &[f64],
    end: &[f64],
) {
    push_keys(
        channel_keys(channel),
        command,
        true,
        start,
        end,
        |key| key.time,
        |key| key.value.clone(),
        |time, value, easing| ChannelKeyframe {
            time,
            value,
            easing,
        },
    );
}

pub(super) fn channel_value(channel: &Option<Channel2d>, time: f64, default: &[f64]) -> Vec<f64> {
    let keys = channel
        .as_ref()
        .map(|channel| channel.keys.as_slice())
        .unwrap_or(&[]);
    value_at(keys, time, default, |key| key.time, |key| key.value.clone())
}

/// Records a command on a 2D object's transform channels.
pub(super) fn channel_command(node: &mut Node2d, command: &Command2) -> Result<(), String> {
    let (start, end) = (&command.start, &command.end);
    if matches!(
        command.kind.as_str(),
        "additive" | "flipH" | "flipV" | "parameter"
    ) {
        return parameter_command(node, command);
    }
    let transform = node.transform.get_or_insert_with(Default::default);
    let time = command.start_time;
    let held = |channel: &Option<Channel2d>, default: [f64; 2], x: bool, value: &Value| {
        let current = channel_value(channel, time, &default);
        if x {
            vec![number(value), current.get(1).copied().unwrap_or(default[1])]
        } else {
            vec![
                current.first().copied().unwrap_or(default[0]),
                number(value),
            ]
        }
    };
    match command.kind.as_str() {
        "move" => push_channel(
            &mut transform.position,
            command,
            &vector2(start),
            &vector2(end),
        ),
        "moveX" | "moveY" => {
            let x = command.kind == "moveX";
            let (a, b) = (
                held(&transform.position, [0.0, 0.0], x, start),
                held(&transform.position, [0.0, 0.0], x, end),
            );
            push_channel(&mut transform.position, command, &a, &b);
        }
        "scale" | "scaleVec" => push_channel(
            &mut transform.scale,
            command,
            &vector2(start),
            &vector2(end),
        ),
        "scaleX" | "scaleY" => {
            let x = command.kind == "scaleX";
            let (a, b) = (
                held(&transform.scale, [1.0, 1.0], x, start),
                held(&transform.scale, [1.0, 1.0], x, end),
            );
            push_channel(&mut transform.scale, command, &a, &b);
        }
        "rotate" => push_channel(
            &mut transform.rotation,
            command,
            &[number(start)],
            &[number(end)],
        ),
        "fade" => push_channel(
            &mut transform.opacity,
            command,
            &[number(start)],
            &[number(end)],
        ),
        "color" => push_channel(&mut transform.color, command, &rgba(start), &rgba(end)),
        "colorHsb" => push_channel(&mut transform.color, command, &hsba(start), &hsba(end)),
        "anchor" => push_channel(
            &mut transform.anchor,
            command,
            &vector2(start),
            &vector2(end),
        ),
        "anchorX" | "anchorY" => {
            let x = command.kind == "anchorX";
            let (a, b) = (
                held(&transform.anchor, [0.0, 0.0], x, start),
                held(&transform.anchor, [0.0, 0.0], x, end),
            );
            push_channel(&mut transform.anchor, command, &a, &b);
        }
        other => {
            return Err(format!(
                "a 2D object has no `{other}`; create the object on a `Layer3d` instead"
            ))
        }
    }
    Ok(())
}

/// A parameter command (additive, flips) on every sprite of a 2D object.
pub(super) fn parameter_command(node: &mut Node2d, command: &Command2) -> Result<(), String> {
    let parameter = match command.kind.as_str() {
        "additive" => "additive".to_string(),
        "flipH" => "flipHorizontal".to_string(),
        "flipV" => "flipVertical".to_string(),
        _ => command
            .parameter
            .as_str()
            .map(str::to_string)
            .ok_or("`parameter` needs a parameter kind")?,
    };
    let wire = |amount: f64| -> Result<osb_api::CommandValue, String> {
        serde_json::from_value(
            json!({ "kind": "parameter", "value": { parameter.as_str(): amount } }),
        )
        .map_err(|error| format!("invalid parameter `{parameter}`: {error}"))
    };
    let start = wire(number(&command.start))?;
    let end = wire(number(&command.end))?;
    let entry = osb_api::StoryboardCommand {
        kind: StoryboardCommandKind::Parameter,
        start_time: command.start_time,
        end_time: command.end_time,
        easing: command.easing,
        start,
        end,
    };
    let mut count = 0;
    add_parameter(node, &entry, &mut count);
    if count == 0 {
        return Err("the object has no sprites to apply a parameter to".to_string());
    }
    Ok(())
}

pub(super) fn add_parameter(
    node: &mut Node2d,
    entry: &osb_api::StoryboardCommand,
    count: &mut usize,
) {
    if let Some(sprite) = node.sprite.as_mut() {
        sprite.commands.push(*entry);
        *count += 1;
    }
    for child in &mut node.children {
        add_parameter(child, entry, count);
    }
}

// 3D --------------------------------------------------------------------------

pub(super) fn command3d(
    runtime: &mut OsbTKRuntime,
    id: u64,
    name: &str,
    value: &Value,
) -> Result<(), String> {
    let command = parse_command(name, value)?;
    let node = stored3d(runtime, id).ok_or("the stored object no longer exists")?;
    let (start, end) = (&command.start, &command.end);
    let time = command.start_time;
    let k1 = |keys: &mut Vec<Keyframe1>, a: f64, b: f64| {
        push_keys(
            keys,
            &command,
            false,
            &[a],
            &[b],
            |key| key.time,
            |key| vec![key.value],
            |time, value, _| Keyframe1 {
                time,
                value: value[0],
            },
        )
    };
    let k3 = |keys: &mut Vec<Keyframe3>, a: [f64; 3], b: [f64; 3]| {
        push_keys(
            keys,
            &command,
            false,
            &a,
            &b,
            |key| key.time,
            |key| key.value.to_vec(),
            |time, value, _| Keyframe3 {
                time,
                value: [value[0], value[1], value[2]],
            },
        )
    };
    let k4 = |keys: &mut Vec<Keyframe4>, a: [f64; 4], b: [f64; 4]| {
        push_keys(
            keys,
            &command,
            false,
            &a,
            &b,
            |key| key.time,
            |key| key.value.to_vec(),
            |time, value, _| Keyframe4 {
                time,
                value: [value[0], value[1], value[2], value[3]],
            },
        )
    };
    // One axis of a 3-vector list, the other axes held at their current value.
    let axis = |keys: &[Keyframe3], default: [f64; 3], index: usize, value: &Value| {
        let current = value_at(
            keys,
            time,
            &default,
            |key| key.time,
            |key| key.value.to_vec(),
        );
        let mut out = [current[0], current[1], current[2]];
        out[index] = number(value);
        out
    };
    let axis_index = |kind: &str| match kind.chars().last() {
        Some('X') => 0,
        Some('Y') => 1,
        _ => 2,
    };
    match command.kind.as_str() {
        "move" => k3(&mut node.position, vector3(start), vector3(end)),
        "moveX" | "moveY" | "moveZ" => {
            let index = axis_index(&command.kind);
            let (a, b) = (
                axis(&node.position, [0.0; 3], index, start),
                axis(&node.position, [0.0; 3], index, end),
            );
            k3(&mut node.position, a, b);
        }
        "scale" | "scaleVec" => k3(&mut node.scale, vector3(start), vector3(end)),
        "scaleX" | "scaleY" | "scaleZ" => {
            let index = axis_index(&command.kind);
            let (a, b) = (
                axis(&node.scale, [1.0; 3], index, start),
                axis(&node.scale, [1.0; 3], index, end),
            );
            k3(&mut node.scale, a, b);
        }
        "rotate" => k1(&mut node.sprite_rotation, number(start), number(end)),
        "rotateX" => k1(&mut node.rotation_x, number(start), number(end)),
        "rotateY" => k1(&mut node.rotation_y, number(start), number(end)),
        "rotateZ" => k1(&mut node.rotation_z, number(start), number(end)),
        "orientation" => k4(&mut node.orientation, vector4(start), vector4(end)),
        "anchor" => k3(&mut node.pivot, vector3(start), vector3(end)),
        "anchorX" | "anchorY" | "anchorZ" => {
            let index = axis_index(&command.kind);
            let (a, b) = (
                axis(&node.pivot, [0.0; 3], index, start),
                axis(&node.pivot, [0.0; 3], index, end),
            );
            k3(&mut node.pivot, a, b);
        }
        "fade" => k1(&mut node.opacity, number(start), number(end)),
        "color" => k4(&mut node.color, rgba(start), rgba(end)),
        "colorHsb" => k4(&mut node.color, hsba(start), hsba(end)),
        "additive" => node.additive = Some(true),
        "parameter" if command.parameter.as_str() == Some("additive") => node.additive = Some(true),
        other => return Err(format!("a 3D object has no `{other}`")),
    }
    Ok(())
}
