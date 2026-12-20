#[allow(unused_imports)]
use super::*;

// --- command <-> keyframe channel bridging --------------------------
//
// The shared keyframe helpers in `crate::animations::keyframes` operate on a
// dimension-agnostic `Channel`. These functions extract a command kind's values
// into such a channel and write a transformed channel back as commands, so a 2D
// command channel can use exactly the same helpers as a 3D node channel.

/// Extracts the keyframe channel for one command kind from a command list.
/// Returns `None` when there are no commands of that kind, or the kind's value is
/// not a supported channel.
///
/// Every command kind is supported because they are all keyframe channels at
/// heart: `Move`/`ScaleVec`/`Anchor` are 2-vectors, `Color`/`ColorHsb` are RGBA
/// colors, and the scalar kinds (`MoveX`/`MoveY`/`Scale`/`Rotate`/`Fade`/
/// `Parameter`) are one-component channels.
pub fn command_channel(commands: &[KindedCommand], kind: CommandType) -> Option<Channel> {
    let mut scalars: Vec<(f64, f64, OsbEasing)> = Vec::new();
    let mut vectors: Vec<(f64, Vec2, OsbEasing)> = Vec::new();
    let mut colors: Vec<(f64, Color4, OsbEasing)> = Vec::new();
    let mut shape = ChannelShape::Scalar;
    let mut any = false;
    for (command_kind, command) in commands {
        if *command_kind != kind {
            continue;
        }
        any = true;
        let easing = command.easing;
        // Cubic-bezier curves and non-unit easing intensity cannot live on a
        // named keyframe channel: sample them to linear keys so helpers never
        // lose the curve.
        let sample =
            command.cubic_bezier.is_some() || (command.easing_intensity - 1.0).abs() > 1e-12;
        let times: Vec<f64> = if sample && command.end_time > command.start_time {
            let step = crate::storyboarding::DEFAULT_EASING_STEP;
            let span = command.end_time - command.start_time;
            let segments = (span / step).ceil().max(2.0) as usize;
            (0..=segments)
                .map(|index| command.start_time + span * index as f64 / segments as f64)
                .collect()
        } else {
            vec![command.start_time, command.end_time]
        };
        let sample_easing = if sample { OsbEasing::None } else { easing };
        match (&command.start_value, &command.end_value) {
            (CommandValue::Vector2(_), CommandValue::Vector2(_)) => {
                shape = ChannelShape::Vector2;
                for time in times {
                    vectors.push((time, command.value_at(time).as_vec2(), sample_easing));
                }
            }
            (CommandValue::Color(_), CommandValue::Color(_)) => {
                shape = ChannelShape::Color;
                for time in times {
                    colors.push((time, command.value_at(time).as_color(), sample_easing));
                }
            }
            (CommandValue::Parameter(_), CommandValue::Parameter(_)) => {
                // A parameter payload is numeric; its sub-kind (flip/additive)
                // is carried by the command kind, not the value.
                for time in times {
                    scalars.push((time, command.value_at(time).as_scalar(), sample_easing));
                }
            }
            (CommandValue::Scalar(_), CommandValue::Scalar(_)) => {
                for time in times {
                    scalars.push((time, command.value_at(time).as_scalar(), sample_easing));
                }
            }
            _ => return None,
        }
    }
    if !any {
        return None;
    }
    Some(match shape {
        ChannelShape::Color => {
            let mut kv = KeyframedValue::new();
            for (time, value, easing) in colors {
                kv.add_eased(time, value, easing);
            }
            Channel::Color(kv)
        }
        ChannelShape::Vector2 => {
            let mut kv = KeyframedValue::new();
            for (time, value, easing) in vectors {
                kv.add_eased(time, value, easing);
            }
            Channel::Vector2(kv)
        }
        ChannelShape::Scalar => {
            let mut kv = KeyframedValue::new();
            for (time, value, easing) in scalars {
                kv.add_eased(time, value, easing);
            }
            Channel::Scalar(kv)
        }
    })
}

/// The channel shape a command kind's values take.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub(super) enum ChannelShape {
    Scalar,
    Vector2,
    Color,
}

/// Writes a transformed channel back as commands of `kind`, replacing the
/// existing commands of that kind (each consecutive keyframe pair becomes a
/// linear command).
pub fn apply_command_channel(
    commands: &[KindedCommand],
    kind: CommandType,
    channel: &Channel,
) -> Vec<KindedCommand> {
    apply_command_channel_with(commands, kind, channel, |_, _| OsbEasing::None)
}

/// Bridges a command channel through a keyframe transform: extract `kind`'s
/// channel, apply `f`, and write it back as commands.
pub fn transform_command_channel(
    commands: &[KindedCommand],
    kind: CommandType,
    f: impl FnOnce(Channel) -> Channel,
) -> Option<Vec<KindedCommand>> {
    let channel = command_channel(commands, kind)?;
    Some(apply_command_channel(commands, kind, &f(channel)))
}

/// Bakes a timeline (a set of keyframe clips, flushed to absolute time) into
/// commands of `kind`, so a timeline is usable wherever a command set is.
pub fn timeline_commands(timeline: &Timeline, kind: CommandType) -> Vec<KindedCommand> {
    let flushed = timeline.flush();
    let mut out = Vec::new();
    for clip in &flushed.clips {
        out.extend(apply_command_channel(&[], kind, &clip.channel));
    }
    out.sort_by(|a, b| a.1.start_time.total_cmp(&b.1.start_time));
    out
}

// --- easing-aware bridging and group/scene easing -------------------

/// The per-command easings of `kind`, in command order.
pub fn command_easings(commands: &[KindedCommand], kind: CommandType) -> Vec<OsbEasing> {
    commands
        .iter()
        .filter(|(command_kind, _)| *command_kind == kind)
        .map(|(_, command)| command.easing)
        .collect()
}

/// Like [`apply_command_channel`], but re-attaches the **original easing** of the
/// command whose interval contains each resolved segment, so a transform returns
/// the same easing shape with resolved commands instead of `OsbEasing::None`.
pub fn apply_command_channel_eased(
    commands: &[KindedCommand],
    kind: CommandType,
    channel: &Channel,
    easings: &[OsbEasing],
) -> Vec<KindedCommand> {
    let matching: Vec<&Command> = commands
        .iter()
        .filter(|(command_kind, _)| *command_kind == kind)
        .map(|(_, command)| command)
        .collect();
    let easing_at = |time: f64| -> OsbEasing {
        matching
            .iter()
            .find(|command| time >= command.start_time && time < command.end_time)
            .or_else(|| matching.last())
            .map(|command| {
                // Cubic and intensity-warped easings were already flattened
                // into sampled keys; re-attaching the base named easing would
                // bend each sampled segment away from the curve.
                if command.cubic_bezier.is_some() || (command.easing_intensity - 1.0).abs() > 1e-12
                {
                    OsbEasing::None
                } else {
                    command.easing
                }
            })
            .unwrap_or(OsbEasing::None)
    };
    let fallback = easings.first().copied().unwrap_or(OsbEasing::None);
    apply_command_channel_with(commands, kind, channel, |time, index| {
        if matching.is_empty() || (index == 0 && channel.len() == 1) {
            fallback
        } else {
            easing_at(time)
        }
    })
}

/// Sets `easing` on every command (apply an easing to a whole group/scene).
pub fn set_easing(commands: &[KindedCommand], easing: OsbEasing) -> Vec<KindedCommand> {
    commands
        .iter()
        .map(|(kind, command)| {
            (
                *kind,
                Command {
                    easing,
                    easing_intensity: 1.0,
                    cubic_bezier: None,
                    ..*command
                },
            )
        })
        .collect()
}

/// Re-eases a command channel with a named easing, resolving it into commands
/// (inserting `samples` intermediate keyframes per original span).
pub fn retime_easing(
    commands: &[KindedCommand],
    kind: CommandType,
    easing: OsbEasing,
    samples: usize,
) -> Option<Vec<KindedCommand>> {
    let easings = command_easings(commands, kind);
    let channel = command_channel(commands, kind)?.ease(easing, samples);
    Some(apply_command_channel_eased(
        commands, kind, &channel, &easings,
    ))
}

/// Re-eases a command channel with a cubic-bezier, resolving it into commands.
#[allow(clippy::too_many_arguments)]
pub fn retime_bezier(
    commands: &[KindedCommand],
    kind: CommandType,
    x1: f64,
    y1: f64,
    x2: f64,
    y2: f64,
    samples: usize,
) -> Option<Vec<KindedCommand>> {
    let easings = command_easings(commands, kind);
    let channel = command_channel(commands, kind)?.ease_bezier(x1, y1, x2, y2, samples);
    Some(apply_command_channel_eased(
        commands, kind, &channel, &easings,
    ))
}

/// Shared implementation of the command-channel writers: `easing_for(time, index)`
/// picks the easing attached to a resolved segment.
pub(super) fn apply_command_channel_with(
    commands: &[KindedCommand],
    kind: CommandType,
    channel: &Channel,
    easing_for: impl Fn(f64, usize) -> OsbEasing,
) -> Vec<KindedCommand> {
    let mut range: Option<(f64, f64)> = None;
    for (command_kind, command) in commands {
        if *command_kind != kind {
            continue;
        }
        range = Some(match range {
            Some((start, end)) => (start.min(command.start_time), end.max(command.end_time)),
            None => (command.start_time, command.end_time),
        });
    }
    let mut out: Vec<KindedCommand> = commands
        .iter()
        .filter(|(command_kind, _)| *command_kind != kind)
        .cloned()
        .collect();
    let parameter_commands: Vec<&Command> = commands
        .iter()
        .filter(|(command_kind, _)| *command_kind == kind)
        .map(|(_, command)| command)
        .collect();
    let subtype_at = |time: f64, index: usize| -> Option<ParameterTypeValue> {
        if kind != CommandType::Parameter {
            return None;
        }
        parameter_commands
            .iter()
            .find(|command| time >= command.start_time && time < command.end_time)
            .or_else(|| parameter_commands.get(index))
            .or_else(|| parameter_commands.last())
            .and_then(|command| match command.start_value {
                CommandValue::Parameter(value) => Some(value),
                _ => None,
            })
    };
    let keys = channel_keys(channel);
    let coerce = |value: CommandValue, subtype: Option<ParameterTypeValue>| -> CommandValue {
        if kind != CommandType::Parameter {
            return value;
        }
        let scalar = value.as_scalar();
        CommandValue::Parameter(match subtype {
            Some(ParameterTypeValue::FlipHorizontal(_)) => {
                ParameterTypeValue::FlipHorizontal(scalar)
            }
            Some(ParameterTypeValue::FlipVertical(_)) => ParameterTypeValue::FlipVertical(scalar),
            _ => ParameterTypeValue::Additive(scalar),
        })
    };
    // A channel key carries the easing of its outgoing segment; when it is linear
    // (`None`), the caller's `easing_for` fallback applies (e.g. a flattened
    // channel re-attaches the original command's easing).
    let pick = |key_easing: OsbEasing, time: f64, index: usize| {
        if key_easing != OsbEasing::None {
            key_easing
        } else {
            easing_for(time, index)
        }
    };
    if keys.len() == 1 {
        if let Some((start, end)) = range {
            let easing = pick(keys[0].2, start, 0);
            let value = coerce(keys[0].1, subtype_at(start, 0));
            out.push((
                kind,
                Command {
                    start_time: start,
                    end_time: end,
                    easing,
                    easing_intensity: 1.0,
                    cubic_bezier: None,
                    start_value: value,
                    end_value: value,
                },
            ));
        }
    } else {
        for (index, pair) in keys.windows(2).enumerate() {
            let easing = pick(pair[0].2, pair[0].0, index);
            // A single command must use one parameter subtype for both endpoints.
            let subtype = subtype_at(pair[0].0, index);
            out.push((
                kind,
                Command {
                    start_time: pair[0].0,
                    end_time: pair[1].0,
                    easing,
                    easing_intensity: 1.0,
                    cubic_bezier: None,
                    start_value: coerce(pair[0].1, subtype),
                    end_value: coerce(pair[1].1, subtype),
                },
            ));
        }
    }
    out.sort_by(|a, b| a.1.start_time.total_cmp(&b.1.start_time));
    out
}

pub(super) fn channel_keys(channel: &Channel) -> Vec<(f64, CommandValue, OsbEasing)> {
    match channel {
        Channel::Scalar(kv) => kv
            .keyframes()
            .iter()
            .map(|key| (key.time, CommandValue::Scalar(key.value), key.easing))
            .collect(),
        Channel::Vector2(kv) => kv
            .keyframes()
            .iter()
            .map(|key| (key.time, CommandValue::Vector2(key.value), key.easing))
            .collect(),
        Channel::Vector3(kv) => kv
            .keyframes()
            .iter()
            .map(|key| {
                (
                    key.time,
                    CommandValue::Vector2(Vec2::new(key.value.x, key.value.y)),
                    key.easing,
                )
            })
            .collect(),
        Channel::Color(kv) => kv
            .keyframes()
            .iter()
            .map(|key| (key.time, CommandValue::Color(key.value), key.easing))
            .collect(),
    }
}

/// Builds a `CommandValue` of the same shape as `template` holding `scalar`.
pub(super) fn scalar_like(template: &CommandValue, scalar: f64) -> CommandValue {
    match template {
        CommandValue::Scalar(_) => CommandValue::Scalar(scalar),
        CommandValue::Vector2(_) => CommandValue::Vector2(Vec2::new(scalar, scalar)),
        CommandValue::Color(_) => CommandValue::Color(Color4::new(scalar, scalar, scalar, 1.0)),
        CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(_)) => {
            CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(scalar))
        }
        CommandValue::Parameter(ParameterTypeValue::FlipVertical(_)) => {
            CommandValue::Parameter(ParameterTypeValue::FlipVertical(scalar))
        }
        CommandValue::Parameter(ParameterTypeValue::Additive(_)) => {
            CommandValue::Parameter(ParameterTypeValue::Additive(scalar))
        }
        CommandValue::None => CommandValue::None,
    }
}

/// The component-wise mean of a set of command values, shaped like `template`.
pub(super) fn mean_value(values: &[CommandValue], template: &CommandValue) -> CommandValue {
    if values.is_empty() {
        return *template;
    }
    let n = values.len() as f64;
    match template {
        CommandValue::Color(_) => {
            let (mut r, mut g, mut b, mut a) = (0.0, 0.0, 0.0, 0.0);
            for value in values {
                let color = value.as_color();
                r += color.r;
                g += color.g;
                b += color.b;
                a += color.a;
            }
            CommandValue::Color(Color4::new(r / n, g / n, b / n, a / n))
        }
        CommandValue::Vector2(_) => {
            let (mut x, mut y) = (0.0, 0.0);
            for value in values {
                let vector = value.as_vec2();
                x += vector.x;
                y += vector.y;
            }
            CommandValue::Vector2(Vec2::new(x / n, y / n))
        }
        _ => {
            let sum: f64 = values.iter().map(CommandValue::as_scalar).sum();
            scalar_like(template, sum / n)
        }
    }
}

pub(super) fn jitter(value: &CommandValue, rng: &mut Rng, min: f64, max: f64) -> CommandValue {
    let delta = rng.range(min, max);
    transform_value(*value, 1.0, delta)
}

pub(super) fn transform_value(value: CommandValue, scale: f64, offset: f64) -> CommandValue {
    let apply = |v: f64| v * scale + offset;
    match value {
        CommandValue::Scalar(v) => CommandValue::Scalar(apply(v)),
        CommandValue::Vector2(v) => CommandValue::Vector2(Vec2::new(apply(v.x), apply(v.y))),
        CommandValue::Color(c) => {
            CommandValue::Color(Color4::new(apply(c.r), apply(c.g), apply(c.b), c.a))
        }
        CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(v)) => {
            CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(apply(v)))
        }
        CommandValue::Parameter(ParameterTypeValue::FlipVertical(v)) => {
            CommandValue::Parameter(ParameterTypeValue::FlipVertical(apply(v)))
        }
        CommandValue::Parameter(ParameterTypeValue::Additive(v)) => {
            CommandValue::Parameter(ParameterTypeValue::Additive(apply(v)))
        }
        CommandValue::None => CommandValue::None,
    }
}

pub(super) fn quantize_value(value: CommandValue, step: f64) -> CommandValue {
    if step <= 0.0 {
        return value;
    }
    let round = |v: f64| (v / step).round() * step;
    match value {
        CommandValue::Scalar(v) => CommandValue::Scalar(round(v)),
        CommandValue::Vector2(v) => CommandValue::Vector2(Vec2::new(round(v.x), round(v.y))),
        CommandValue::Color(c) => {
            CommandValue::Color(Color4::new(round(c.r), round(c.g), round(c.b), round(c.a)))
        }
        CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(v)) => {
            CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(round(v)))
        }
        CommandValue::Parameter(ParameterTypeValue::FlipVertical(v)) => {
            CommandValue::Parameter(ParameterTypeValue::FlipVertical(round(v)))
        }
        CommandValue::Parameter(ParameterTypeValue::Additive(v)) => {
            CommandValue::Parameter(ParameterTypeValue::Additive(round(v)))
        }
        CommandValue::None => CommandValue::None,
    }
}
