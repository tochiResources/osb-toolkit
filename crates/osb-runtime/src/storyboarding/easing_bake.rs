//! Baking easings (especially cubic-bezier curves) into plain storyboard
//! commands, and cutting commands without changing their motion.

use std::collections::HashMap;

use super::{Command, CommandType, OsbSprite, Storyboard};
use crate::animations::{Interpolate, Keyframe, OsbEasing};

/// The default sample step (ms) used when an easing has to be baked into
/// linear commands.
pub const DEFAULT_EASING_STEP: f64 = 16.0;

/// Which easing kinds a bake converts into linear sampled commands.
#[derive(Debug, Clone, Default, PartialEq)]
pub struct EasingBakeOptions {
    /// Bake named easings (including non-unit easing intensity).
    pub named: bool,
    /// Bake cubic-bezier easings.
    pub cubic_bezier: bool,
    /// Only bake these named easings when non-empty.
    pub named_easings: Vec<OsbEasing>,
    /// Only bake these command kinds; `None` bakes every kind.
    pub kinds: Option<Vec<CommandType>>,
    /// Sample step in milliseconds (falls back to the sampler's step).
    pub time_step: Option<f64>,
    /// Decimal places to round sampled command values to.
    pub decimals: Option<u32>,
}

impl EasingBakeOptions {
    /// Whether any easing source is selected.
    pub fn any(&self) -> bool {
        self.named || self.cubic_bezier
    }

    /// Whether `kind` is selected.
    pub fn includes_kind(&self, kind: CommandType) -> bool {
        self.kinds
            .as_ref()
            .is_none_or(|kinds| kinds.contains(&kind))
    }

    /// Whether `command` of `kind` should be baked into linear commands.
    pub fn matches(&self, kind: CommandType, command: &Command) -> bool {
        if !self.any() || !self.includes_kind(kind) {
            return false;
        }
        if command.cubic_bezier.is_some() {
            return self.cubic_bezier;
        }
        let named =
            command.easing != OsbEasing::None || (command.easing_intensity - 1.0).abs() > 1e-12;
        if !named || !self.named {
            return false;
        }
        self.named_easings.is_empty() || self.named_easings.contains(&command.easing)
    }
}

/// Rounds a command endpoint value to `decimals` places when requested.
fn round_command(command: &mut Command, decimals: Option<u32>) {
    let Some(decimals) = decimals.filter(|decimals| *decimals < 7) else {
        return;
    };
    let factor = 10f64.powi(decimals as i32);
    let round = |value: &mut f64| *value = (*value * factor).round() / factor;
    let round_value = |value: &mut super::CommandValue| match value {
        super::CommandValue::Scalar(number) => round(number),
        super::CommandValue::Vector2(vector) => {
            round(&mut vector.x);
            round(&mut vector.y);
        }
        super::CommandValue::Color(color) => {
            round(&mut color.r);
            round(&mut color.g);
            round(&mut color.b);
            round(&mut color.a);
        }
        super::CommandValue::Parameter(parameter) => match parameter {
            super::ParameterTypeValue::FlipHorizontal(amount)
            | super::ParameterTypeValue::FlipVertical(amount)
            | super::ParameterTypeValue::Additive(amount) => round(amount),
        },
        super::CommandValue::None => {}
    };
    round_value(&mut command.start_value);
    round_value(&mut command.end_value);
}

fn linear_piece(command: &Command, from: f64, to: f64) -> Command {
    Command {
        start_time: from,
        end_time: to,
        easing: OsbEasing::None,
        easing_intensity: 1.0,
        cubic_bezier: None,
        start_value: command.value_at(from),
        end_value: command.value_at(to),
    }
}

/// Splits a linear command at `at` without changing its motion.
fn split_linear(command: &Command, at: f64) -> Option<(Command, Command)> {
    if at <= command.start_time || at >= command.end_time {
        return None;
    }
    let value = command.value_at(at);
    Some((
        Command {
            start_time: command.start_time,
            end_time: at,
            easing: OsbEasing::None,
            easing_intensity: 1.0,
            cubic_bezier: None,
            start_value: command.start_value,
            end_value: value,
        },
        Command {
            start_time: at,
            end_time: command.end_time,
            easing: OsbEasing::None,
            easing_intensity: 1.0,
            cubic_bezier: None,
            start_value: value,
            end_value: command.end_value,
        },
    ))
}

/// Samples `command` between `from` and `to` as linear commands that follow its
/// easing curve exactly (within the sample step). The whole command is kept
/// when the range covers it and it needs no conversion.
pub fn slice_command(command: &Command, from: f64, to: f64, step: f64) -> Vec<Command> {
    if to < from || to < command.start_time || from > command.end_time {
        return Vec::new();
    }
    let start = command.start_time.max(from);
    let end = command.end_time.min(to);
    if start <= command.start_time && end >= command.end_time {
        return vec![*command];
    }
    if end < start {
        return Vec::new();
    }
    if command.is_linear() {
        return vec![linear_piece(command, start, end)];
    }
    if end <= start {
        let value = command.value_at(start);
        return vec![Command::new(start, start, OsbEasing::None, value, value)];
    }
    // A cubic-bezier sub-curve is still a cubic bezier: slicing it exactly
    // keeps the motion and the single-command shape of the original span.
    if let Some(curve) = command.cubic_bezier {
        let span = command.end_time - command.start_time;
        if span > 0.0 {
            let t0 = (start - command.start_time) / span;
            let t1 = (end - command.start_time) / span;
            if let Some(sliced) = curve.slice(t0, t1) {
                let mut piece = Command::new(
                    start,
                    end,
                    OsbEasing::None,
                    command.value_at(start),
                    command.value_at(end),
                );
                piece.cubic_bezier = Some(sliced);
                return vec![piece];
            }
        }
    }
    let duration = end - start;
    let step = if step.is_finite() && step > 0.0 {
        step
    } else {
        DEFAULT_EASING_STEP
    };
    // A non-linear cut always keeps at least two segments so its curvature
    // survives even when the visible part is shorter than one sample step.
    let segments = (duration / step).ceil().max(2.0) as usize;
    (0..segments)
        .map(|index| {
            let a = start + duration * index as f64 / segments as f64;
            let b = start + duration * (index + 1) as f64 / segments as f64;
            Command::new(
                a,
                b,
                OsbEasing::None,
                command.value_at(a),
                command.value_at(b),
            )
        })
        .collect()
}

/// Splits a command at `at` into up to two lists of motion-equivalent linear
/// commands.
pub fn split_command_at(command: &Command, at: f64, step: f64) -> (Vec<Command>, Vec<Command>) {
    if at <= command.start_time {
        return (Vec::new(), vec![*command]);
    }
    if at >= command.end_time {
        return (vec![*command], Vec::new());
    }
    if command.is_linear() {
        return match split_linear(command, at) {
            Some((left, right)) => (vec![left], vec![right]),
            None => (vec![*command], Vec::new()),
        };
    }
    (
        slice_command(command, command.start_time, at, step),
        slice_command(command, at, command.end_time, step),
    )
}

/// Converts one eased command into linear commands following its curve.
pub fn bake_command_easing(command: &Command, step: f64, decimals: Option<u32>) -> Vec<Command> {
    if command.is_linear() {
        return vec![*command];
    }
    if command.end_time <= command.start_time {
        let mut baked = Command::new(
            command.start_time,
            command.end_time,
            OsbEasing::None,
            command.start_value,
            command.end_value,
        );
        round_command(&mut baked, decimals);
        return vec![baked];
    }
    let duration = command.end_time - command.start_time;
    let step = if step.is_finite() && step > 0.0 {
        step
    } else {
        DEFAULT_EASING_STEP
    };
    let segments = (duration / step).ceil().max(2.0) as usize;
    let mut out: Vec<Command> = (0..segments)
        .map(|index| {
            let a = command.start_time + duration * index as f64 / segments as f64;
            let b = command.start_time + duration * (index + 1) as f64 / segments as f64;
            Command::new(
                a,
                b,
                OsbEasing::None,
                command.value_at(a),
                command.value_at(b),
            )
        })
        .collect();
    for piece in &mut out {
        round_command(piece, decimals);
    }
    out
}

/// Whether [`expand_command_for_export`] bakes `command` into several (its
/// ease has no `.osb` form); otherwise it is written as it is.
pub fn export_needs_expansion(command: &Command) -> bool {
    command.cubic_bezier.is_some() || (command.easing_intensity - 1.0).abs() > 1e-12
}

/// The commands `.osb` can express losslessly. Cubic-bezier curves and
/// non-unit easing intensities cannot be written to `.osb`, so they are baked
/// into linear commands on export; plain named easings are kept as-is.
pub fn expand_command_for_export(command: &Command, step: f64) -> Vec<Command> {
    if export_needs_expansion(command) {
        bake_command_easing(command, step, None)
    } else {
        vec![*command]
    }
}

/// Bakes the selected easings of one command map. Returns the number of source
/// commands converted.
pub fn bake_command_map_easings(
    map: &mut HashMap<CommandType, Vec<Command>>,
    options: &EasingBakeOptions,
    default_step: f64,
) -> usize {
    if !options.any() {
        return 0;
    }
    let step = options.time_step.unwrap_or(default_step).max(1e-6);
    let mut converted = 0;
    for (kind, commands) in map.iter_mut() {
        let mut out = Vec::with_capacity(commands.len());
        for command in commands.iter() {
            if options.matches(*kind, command) {
                converted += 1;
                out.extend(bake_command_easing(command, step, options.decimals));
            } else {
                out.push(*command);
            }
        }
        *commands = out;
    }
    converted
}

/// Bakes the selected easings of every timeline (top level, loops and
/// triggers) of `sprite`.
pub fn bake_sprite_easings(
    sprite: &mut OsbSprite,
    options: &EasingBakeOptions,
    default_step: f64,
) -> usize {
    let mut converted = bake_command_map_easings(sprite.commands_mut(), options, default_step);
    for group in sprite.loops_mut() {
        converted += bake_command_map_easings(group.commands_mut(), options, default_step);
    }
    for trigger in sprite.triggers_mut() {
        converted += bake_command_map_easings(trigger.commands_mut(), options, default_step);
    }
    converted
}

/// Bakes the selected easings of every sprite of `storyboard`.
pub fn bake_storyboard_easings(
    storyboard: &mut Storyboard,
    options: &EasingBakeOptions,
    default_step: f64,
) -> usize {
    if !options.any() {
        return 0;
    }
    let mut converted = 0;
    storyboard.for_each_layer_mut(|_, layer| {
        for sprite in layer.sprites_mut() {
            converted += bake_sprite_easings(sprite, options, default_step);
        }
    });
    converted
}

/// Parallel version of [`bake_storyboard_easings`]; sprites are independent.
pub fn bake_storyboard_easings_parallel(
    storyboard: &mut Storyboard,
    options: &EasingBakeOptions,
    default_step: f64,
) -> usize {
    if !options.any() {
        return 0;
    }
    use rayon::prelude::*;
    let converted = std::sync::atomic::AtomicUsize::new(0);
    storyboard.par_for_each_layer_mut(|layer| {
        let sprites = layer.sprites_mut();
        let count = if sprites.len() > 1 {
            sprites
                .par_iter_mut()
                .map(|sprite| bake_sprite_easings(sprite, options, default_step))
                .sum()
        } else {
            sprites
                .iter_mut()
                .map(|sprite| bake_sprite_easings(sprite, options, default_step))
                .sum()
        };
        if count > 0 {
            converted.fetch_add(count, std::sync::atomic::Ordering::Relaxed);
        }
    });
    converted.into_inner()
}

/// Bakes named easings in a keyframe list into linear sampled keyframes.
pub fn bake_keyframe_easings(
    keyframes: Vec<Keyframe<Vec<f64>>>,
    named: bool,
    named_easings: &[OsbEasing],
    step: f64,
    decimals: Option<u32>,
) -> Vec<Keyframe<Vec<f64>>> {
    if !named || keyframes.len() < 2 {
        return keyframes;
    }
    let step = if step.is_finite() && step > 0.0 {
        step
    } else {
        DEFAULT_EASING_STEP
    };
    let wants = |easing: OsbEasing| {
        easing != OsbEasing::None && (named_easings.is_empty() || named_easings.contains(&easing))
    };
    let round = |mut value: Vec<f64>| {
        if let Some(decimals) = decimals.filter(|decimals| *decimals < 7) {
            let factor = 10f64.powi(decimals as i32);
            for component in &mut value {
                *component = (*component * factor).round() / factor;
            }
        }
        value
    };
    let mut out: Vec<Keyframe<Vec<f64>>> = Vec::new();
    for pair in keyframes.windows(2) {
        let (a, b) = (&pair[0], &pair[1]);
        let span = b.time - a.time;
        if span <= 0.0 || !wants(a.easing) {
            if out.last().is_none_or(|key| key.time < a.time) {
                out.push(a.clone());
            } else if let Some(last) = out.last_mut() {
                *last = a.clone();
            }
            continue;
        }
        let segments = (span / step).ceil().max(2.0) as usize;
        for index in 0..=segments {
            let t = index as f64 / segments as f64;
            let eased = a.easing.apply(t as f32) as f64;
            let value = round(Vec::lerp(&a.value, &b.value, eased));
            let easing = if index == segments {
                b.easing
            } else {
                OsbEasing::None
            };
            let key = Keyframe::with_easing(a.time + span * t, value, easing);
            if let Some(last) = out
                .last_mut()
                .filter(|last| (last.time - key.time).abs() < 1e-9)
            {
                *last = key;
            } else {
                out.push(key);
            }
        }
    }
    if let Some(last) = keyframes.last() {
        if out.last().is_none_or(|key| key.time < last.time) {
            out.push(last.clone());
        }
    }
    out
}
