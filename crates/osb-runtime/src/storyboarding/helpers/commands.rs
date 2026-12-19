#[allow(unused_imports)]
use super::*;

/// Keeps commands of `kind` (when given) that overlap `[start, end]` (when
/// given). The source is not mutated.
pub fn select_commands(
    commands: &[KindedCommand],
    kind: Option<CommandType>,
    start: Option<f64>,
    end: Option<f64>,
) -> Vec<KindedCommand> {
    commands
        .iter()
        .filter(|(command_kind, command)| {
            if let Some(kind) = kind {
                if *command_kind != kind {
                    return false;
                }
            }
            if let Some(start) = start {
                if command.end_time < start {
                    return false;
                }
            }
            if let Some(end) = end {
                if command.start_time > end {
                    return false;
                }
            }
            true
        })
        .copied()
        .collect()
}

/// Adds `delta` milliseconds to every command's times.
pub fn shift_commands(commands: &mut [KindedCommand], delta: f64) {
    for (_, command) in commands.iter_mut() {
        command.start_time += delta;
        command.end_time += delta;
    }
}

/// Scales command times about `anchor` by `factor`.
pub fn scale_time_commands(commands: &mut [KindedCommand], factor: f64, anchor: f64) {
    for (_, command) in commands.iter_mut() {
        command.start_time = anchor + (command.start_time - anchor) * factor;
        command.end_time = anchor + (command.end_time - anchor) * factor;
    }
}

/// Reverses the command set in time about the `[start, end]` span, swapping each
/// command's endpoint values. Commands outside the span are left alone.
pub fn reverse_commands(commands: &[KindedCommand], start: f64, end: f64) -> Vec<KindedCommand> {
    commands
        .iter()
        .map(|(kind, command)| {
            if command.start_time < start || command.end_time > end {
                return (*kind, *command);
            }
            (
                *kind,
                Command {
                    start_time: start + end - command.end_time,
                    end_time: start + end - command.start_time,
                    easing: command.easing,
                    easing_intensity: command.easing_intensity,
                    cubic_bezier: command.cubic_bezier,
                    start_value: command.end_value,
                    end_value: command.start_value,
                },
            )
        })
        .collect()
}

/// Merges adjacent commands of the same kind that are continuous in time and
/// value (within `tolerance`) into one span.
pub fn merge_commands(commands: &[KindedCommand], tolerance: f64) -> Vec<KindedCommand> {
    crate::optimize::merge_commands(commands, tolerance)
}

/// Splits any command spanning `at` into two linear pieces at `at`.
pub fn split_commands(commands: &[KindedCommand], at: f64) -> Vec<KindedCommand> {
    let mut out = Vec::new();
    for (kind, command) in commands {
        if command.start_time < at && at < command.end_time {
            let mid = command.value_at(at);
            out.push((
                *kind,
                Command {
                    start_time: command.start_time,
                    end_time: at,
                    easing: OsbEasing::None,
                    easing_intensity: 1.0,
                    cubic_bezier: None,
                    start_value: command.start_value,
                    end_value: mid,
                },
            ));
            out.push((
                *kind,
                Command {
                    start_time: at,
                    end_time: command.end_time,
                    easing: OsbEasing::None,
                    easing_intensity: 1.0,
                    cubic_bezier: None,
                    start_value: mid,
                    end_value: command.end_value,
                },
            ));
        } else {
            out.push((*kind, *command));
        }
    }
    out
}

/// Collapses commands of `kind` (when given) to a single constant span.
pub fn flatten_commands(
    commands: &[KindedCommand],
    kind: Option<CommandType>,
    mode: FlattenMode,
) -> Vec<KindedCommand> {
    let mut other: Vec<KindedCommand> = Vec::new();
    let mut matching: Vec<&KindedCommand> = Vec::new();
    for entry in commands {
        if kind.map(|k| k == entry.0).unwrap_or(true) {
            matching.push(entry);
        } else {
            other.push(*entry);
        }
    }
    let Some(first) = matching.first() else {
        return other;
    };
    let start = matching
        .iter()
        .map(|(_, command)| command.start_time)
        .fold(f64::MAX, f64::min);
    let end = matching
        .iter()
        .map(|(_, command)| command.end_time)
        .fold(f64::MIN, f64::max);
    let constant_value = match mode {
        FlattenMode::First => first.1.start_value,
        FlattenMode::Last => matching.last().unwrap().1.end_value,
        FlattenMode::Value(value) => scalar_like(&first.1.start_value, value),
        FlattenMode::Mean => {
            let values: Vec<CommandValue> = matching
                .iter()
                .map(|(_, command)| command.end_value)
                .collect();
            mean_value(&values, &first.1.start_value)
        }
    };
    let mut result = other;
    result.push((
        first.0,
        Command {
            start_time: start,
            end_time: end,
            easing: OsbEasing::None,
            easing_intensity: 1.0,
            cubic_bezier: None,
            start_value: constant_value,
            end_value: constant_value,
        },
    ));
    result
}

/// Adds a seeded jitter in `min..max` to every scalar-valued command endpoint.
pub fn randomize_commands(
    commands: &[KindedCommand],
    min: f64,
    max: f64,
    seed: u64,
) -> Vec<KindedCommand> {
    let mut rng = Rng::new(seed);
    commands
        .iter()
        .map(|(kind, command)| {
            (
                *kind,
                Command {
                    start_value: jitter(&command.start_value, &mut rng, min, max),
                    end_value: jitter(&command.end_value, &mut rng, min, max),
                    ..*command
                },
            )
        })
        .collect()
}

/// Applies `f` to each command, producing a new list.
pub fn map_commands(
    commands: &[KindedCommand],
    f: impl Fn(&KindedCommand) -> KindedCommand,
) -> Vec<KindedCommand> {
    commands.iter().map(f).collect()
}

/// Keeps the commands a predicate accepts.
pub fn filter_commands(
    commands: &[KindedCommand],
    keep: impl Fn(&KindedCommand) -> bool,
) -> Vec<KindedCommand> {
    commands
        .iter()
        .filter(|entry| keep(entry))
        .copied()
        .collect()
}

/// Removes the commands a predicate accepts.
pub fn remove_commands(
    commands: &[KindedCommand],
    remove: impl Fn(&KindedCommand) -> bool,
) -> Vec<KindedCommand> {
    commands
        .iter()
        .filter(|entry| !remove(entry))
        .copied()
        .collect()
}

/// Clones the command set `count` times, each copy shifted by `offset` ms.
pub fn duplicate_commands(
    commands: &[KindedCommand],
    offset: f64,
    count: usize,
) -> Vec<KindedCommand> {
    let mut out = Vec::with_capacity(commands.len() * count.max(1));
    for copy in 0..count.max(1) {
        let shift = offset * copy as f64;
        for (kind, command) in commands {
            out.push((
                *kind,
                Command {
                    start_time: command.start_time + shift,
                    end_time: command.end_time + shift,
                    ..*command
                },
            ));
        }
    }
    out
}

/// Snaps command times to a beat grid and their scalar values to `value_step`
/// (when `value_step > 0`).
pub fn align_commands(
    commands: &[KindedCommand],
    beat: f64,
    offset: f64,
    subdivision: u32,
    value_step: f64,
) -> Vec<KindedCommand> {
    let subdivision = subdivision.max(1);
    let step = beat / subdivision as f64;
    commands
        .iter()
        .map(|(kind, command)| {
            let snap = |time: f64| {
                if step <= 0.0 {
                    time
                } else {
                    offset + ((time - offset) / step).round() * step
                }
            };
            (
                *kind,
                Command {
                    start_time: snap(command.start_time),
                    end_time: snap(command.end_time),
                    start_value: quantize_value(command.start_value, value_step),
                    end_value: quantize_value(command.end_value, value_step),
                    ..*command
                },
            )
        })
        .collect()
}

/// Rounds command times and scalar values to `time_step`/`value_step` multiples.
pub fn quantize_commands(
    commands: &[KindedCommand],
    time_step: f64,
    value_step: f64,
) -> Vec<KindedCommand> {
    let round = |value: f64, step: f64| {
        if step > 0.0 {
            (value / step).round() * step
        } else {
            value
        }
    };
    commands
        .iter()
        .map(|(kind, command)| {
            (
                *kind,
                Command {
                    start_time: round(command.start_time, time_step),
                    end_time: round(command.end_time, time_step),
                    start_value: quantize_value(command.start_value, value_step),
                    end_value: quantize_value(command.end_value, value_step),
                    ..*command
                },
            )
        })
        .collect()
}

/// Applies a scalar value transform to every command endpoint (used by
/// `mapCommands`): `value -> value * scale + offset`.
pub fn transform_command_values(
    commands: &[KindedCommand],
    scale: f64,
    offset: f64,
) -> Vec<KindedCommand> {
    commands
        .iter()
        .map(|(kind, command)| {
            (
                *kind,
                Command {
                    start_value: transform_value(command.start_value, scale, offset),
                    end_value: transform_value(command.end_value, scale, offset),
                    ..*command
                },
            )
        })
        .collect()
}
