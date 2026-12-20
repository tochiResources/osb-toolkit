//! Standalone command sampling, simplification and smoothing: the same
//! reducers generation uses, applied to keyframe lists or to the commands of an
//! existing storyboard.

use std::collections::HashMap;

use crate::animations::{
    ChannelSampling, Keyframe, KeyframedValue, MotionSmoothing, OsbEasing, SceneSampling,
};
use crate::math::{Color4, Vec2};
use crate::optimize::sprite_kind_value_at;
use crate::storyboarding::{Command, CommandType, CommandValue, OsbSprite, Storyboard};

/// The Euclidean distance between two component vectors.
fn distance(a: &[f64], b: &[f64]) -> f64 {
    (0..a.len().max(b.len()))
        .map(|index| {
            let d = a.get(index).copied().unwrap_or(0.0) - b.get(index).copied().unwrap_or(0.0);
            d * d
        })
        .sum::<f64>()
        .sqrt()
}

/// Reduces component keyframes (`[x]`, `[x, y]`, `[r, g, b, a]`, ...) with
/// `sampling`: decimation, optional smoothing, the reduction algorithm and
/// rounding.
pub fn reduce_keyframes(
    keyframes: Vec<Keyframe<Vec<f64>>>,
    sampling: &ChannelSampling,
) -> Vec<Keyframe<Vec<f64>>> {
    let mut value = KeyframedValue::from_keyframes(keyframes);
    value.reduce_with(sampling, |a: &Vec<f64>, b: &Vec<f64>| distance(a, b));
    value.keyframes().to_vec()
}

/// Smooths component keyframes with a One Euro filter (zero phase), without
/// reducing them.
pub fn smooth_keyframes(
    keyframes: Vec<Keyframe<Vec<f64>>>,
    smoothing: &MotionSmoothing,
) -> Vec<Keyframe<Vec<f64>>> {
    let sampling = ChannelSampling {
        algorithm: crate::animations::SamplingAlgorithm::Raw,
        tolerance: 0.0,
        time_step: None,
        decimals: 7,
        start_threshold: 0.0,
        end_threshold: 0.0,
        smoothing: Some(*smoothing),
    };
    reduce_keyframes(keyframes, &sampling)
}

/// What [`reduce_storyboard_commands`] changed.
#[derive(Debug, Clone, Copy, Default, PartialEq, Eq)]
pub struct CommandReduceStats {
    /// Commands before.
    pub commands_before: usize,
    /// Commands after.
    pub commands_after: usize,
    /// Sprite command kinds that were resampled.
    pub channels_reduced: usize,
}

const REDUCED_KINDS: [CommandType; 8] = [
    CommandType::Move,
    CommandType::MoveX,
    CommandType::MoveY,
    CommandType::Scale,
    CommandType::ScaleVec,
    CommandType::Rotate,
    CommandType::Fade,
    CommandType::Color,
];

fn kind_sampling(sampling: &SceneSampling, kind: CommandType) -> Option<ChannelSampling> {
    match kind {
        CommandType::Move => sampling.move_,
        CommandType::MoveX => sampling.move_x.or(sampling.move_),
        CommandType::MoveY => sampling.move_y.or(sampling.move_),
        CommandType::Scale => sampling.scale,
        CommandType::ScaleVec => sampling.scale_vec,
        CommandType::Rotate => sampling.rotate,
        CommandType::Fade => sampling.fade,
        CommandType::Color => sampling.color,
        _ => None,
    }
}

fn components(value: CommandValue) -> Option<Vec<f64>> {
    match value {
        CommandValue::Scalar(x) => Some(vec![x]),
        CommandValue::Vector2(v) => Some(vec![v.x, v.y]),
        CommandValue::Color(c) => Some(vec![c.r, c.g, c.b, c.a]),
        _ => None,
    }
}

fn command_value(kind: CommandType, values: &[f64]) -> CommandValue {
    let at = |index: usize| values.get(index).copied().unwrap_or(0.0);
    match kind {
        CommandType::Move | CommandType::ScaleVec => CommandValue::Vector2(Vec2::new(at(0), at(1))),
        CommandType::Color => CommandValue::Color(Color4::new(at(0), at(1), at(2), at(3))),
        _ => CommandValue::Scalar(at(0)),
    }
}

/// Resamples one contiguous group of commands and reduces it; `None` when
/// the result would not have fewer commands.
fn reduce_group(
    commands: &HashMap<CommandType, Vec<Command>>,
    group: &[Command],
    kind: CommandType,
    sampling: &ChannelSampling,
    time_step: f64,
) -> Option<Vec<Command>> {
    if group.len() < 2 {
        return None;
    }
    let first = group
        .iter()
        .map(|c| c.start_time)
        .fold(f64::INFINITY, f64::min);
    let last = group
        .iter()
        .map(|c| c.end_time)
        .fold(f64::NEG_INFINITY, f64::max);
    let step = sampling.time_step.unwrap_or(time_step).max(1.0);
    let mut times: Vec<f64> = group
        .iter()
        .flat_map(|c| [c.start_time, c.end_time])
        .collect();
    let mut t = first;
    while t < last {
        times.push(t);
        t += step;
    }
    times.sort_by(f64::total_cmp);
    times.dedup_by(|a, b| (*a - *b).abs() < 1e-9);
    let keys: Vec<Keyframe<Vec<f64>>> = times
        .into_iter()
        .filter_map(|time| {
            let value = components(sprite_kind_value_at(commands, kind, time)?)?;
            Some(Keyframe {
                time,
                value,
                easing: OsbEasing::None,
            })
        })
        .collect();
    let reduced = reduce_keyframes(
        keys,
        &ChannelSampling {
            time_step: None,
            ..*sampling
        },
    );
    let out: Vec<Command> = reduced
        .windows(2)
        .map(|pair| {
            Command::new(
                pair[0].time,
                pair[1].time,
                pair[0].easing,
                command_value(kind, &pair[0].value),
                command_value(kind, &pair[1].value),
            )
        })
        .collect();
    (!out.is_empty() && out.len() < group.len()).then_some(out)
}

/// Resamples one command kind of `commands` at `time_step` and reduces it;
/// `None` when the result would not have fewer commands. Distinct time ranges
/// (gaps between commands) are reduced independently so command in/out points
/// and holds between commands are preserved.
fn reduce_kind(
    commands: &HashMap<CommandType, Vec<Command>>,
    kind: CommandType,
    sampling: &ChannelSampling,
    time_step: f64,
) -> Option<Vec<Command>> {
    let list = commands.get(&kind)?;
    if list.len() < 2 {
        return None;
    }
    let mut sorted: Vec<Command> = list.clone();
    sorted.sort_by(|a, b| a.start_time.total_cmp(&b.start_time));
    // Overlapping commands of one kind cannot be sampled unambiguously; leave
    // them untouched rather than mangling their order.
    if sorted
        .windows(2)
        .any(|pair| pair[1].start_time < pair[0].end_time - 1e-9)
    {
        return None;
    }
    let mut groups: Vec<Vec<Command>> = Vec::new();
    for command in sorted {
        if let Some(group) = groups.last_mut() {
            let previous_end = group
                .last()
                .map(|c| c.end_time)
                .unwrap_or(command.start_time);
            if command.start_time <= previous_end + 1e-9 {
                group.push(command);
                continue;
            }
        }
        groups.push(vec![command]);
    }
    if groups.len() == 1 && groups[0].len() < 2 {
        return None;
    }
    let mut reduced: Vec<Command> = Vec::with_capacity(list.len());
    for group in &groups {
        let out = reduce_group(commands, group, kind, sampling, time_step)
            .unwrap_or_else(|| group.clone());
        reduced.extend(out);
    }
    (reduced.len() < list.len()).then_some(reduced)
}

fn reduce_command_map(
    map: &mut HashMap<CommandType, Vec<Command>>,
    sampling: &SceneSampling,
    time_step: f64,
) -> usize {
    let mut reduced = 0;
    for kind in REDUCED_KINDS {
        let Some(channel) = kind_sampling(sampling, kind) else {
            continue;
        };
        if let Some(commands) = reduce_kind(map, kind, &channel, time_step) {
            map.insert(kind, commands);
            reduced += 1;
        }
    }
    reduced
}

/// Resamples and reduces a sprite's top-level, loop and trigger commands per
/// kind with `sampling`. A kind is only replaced when the result has fewer
/// commands. Returns the kinds reduced.
pub fn reduce_sprite_commands(
    sprite: &mut OsbSprite,
    sampling: &SceneSampling,
    time_step: f64,
) -> usize {
    let mut reduced = reduce_command_map(sprite.commands_mut(), sampling, time_step);
    for group in sprite.loops_mut() {
        reduced += reduce_command_map(group.commands_mut(), sampling, time_step);
    }
    for trigger in sprite.triggers_mut() {
        reduced += reduce_command_map(trigger.commands_mut(), sampling, time_step);
    }
    reduced
}

/// Applies [`reduce_sprite_commands`] to every sprite of `storyboard`.
pub fn reduce_storyboard_commands(
    storyboard: &mut Storyboard,
    sampling: &SceneSampling,
    time_step: f64,
) -> CommandReduceStats {
    let mut stats = CommandReduceStats::default();
    let handles: Vec<_> = storyboard
        .layer_handles()
        .into_iter()
        .map(|(handle, _)| handle)
        .collect();
    for handle in handles {
        for sprite in storyboard.group_mut(handle).sprites_mut() {
            stats.commands_before += sprite.command_count();
            stats.channels_reduced += reduce_sprite_commands(sprite, sampling, time_step);
            stats.commands_after += sprite.command_count();
        }
    }
    stats
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::animations::SamplingAlgorithm;
    use crate::storyboarding::OsbOrigin;

    #[test]
    fn reduces_collinear_commands_and_keyframes() {
        let mut sprite = OsbSprite::new("sb/dot.png", OsbOrigin::Centre);
        for step in 0..10 {
            let t = step as f64 * 100.0;
            sprite.move_x(t, t + 100.0, t, t + 100.0, OsbEasing::None);
        }
        let sampling = SceneSampling {
            move_x: Some(ChannelSampling::douglas_peucker(0.1, 3)),
            ..SceneSampling::default()
        };
        assert_eq!(reduce_sprite_commands(&mut sprite, &sampling, 16.0), 1);
        let moves = &sprite.commands()[&CommandType::MoveX];
        assert_eq!(moves.len(), 1);
        assert_eq!((moves[0].start_time, moves[0].end_time), (0.0, 1000.0));

        let keys: Vec<Keyframe<Vec<f64>>> = (0..=10)
            .map(|i| Keyframe::new(i as f64 * 10.0, vec![i as f64, 2.0 * i as f64]))
            .collect();
        let mut optimal = ChannelSampling::douglas_peucker(0.01, 3);
        optimal.algorithm = SamplingAlgorithm::Optimal;
        assert_eq!(reduce_keyframes(keys, &optimal).len(), 2);
    }

    #[test]
    fn smoothing_keeps_the_endpoints() {
        let keys: Vec<Keyframe<Vec<f64>>> = (0..=20)
            .map(|i| Keyframe::new(i as f64 * 16.0, vec![if i % 2 == 0 { 1.0 } else { -1.0 }]))
            .collect();
        let smoothed = smooth_keyframes(keys.clone(), &MotionSmoothing::default());
        assert_eq!(smoothed.len(), keys.len());
        assert_eq!(smoothed[0].value, keys[0].value);
        assert!(smoothed[10].value[0].abs() < 1.0);
    }
    #[test]
    fn reduces_loop_and_trigger_commands_too() {
        let mut sprite = OsbSprite::new("sb/dot.png", OsbOrigin::Centre);
        sprite.start_loop_group(0.0, 2.0);
        for step in 0..10 {
            let t = step as f64 * 100.0;
            sprite.fade(
                t,
                t + 100.0,
                step as f64 / 10.0,
                (step + 1) as f64 / 10.0,
                OsbEasing::None,
            );
        }
        sprite.end_group();
        sprite.start_trigger_group("hit", 0.0, 1000.0, 0);
        for step in 0..10 {
            let t = step as f64 * 100.0;
            sprite.fade(
                t,
                t + 100.0,
                step as f64 / 10.0,
                (step + 1) as f64 / 10.0,
                OsbEasing::None,
            );
        }
        sprite.end_group();
        let sampling = SceneSampling {
            fade: Some(ChannelSampling::douglas_peucker(0.001, 3)),
            ..SceneSampling::default()
        };
        assert!(reduce_sprite_commands(&mut sprite, &sampling, 16.0) >= 2);
        assert_eq!(sprite.loops()[0].commands()[&CommandType::Fade].len(), 1);
        assert_eq!(sprite.triggers()[0].commands()[&CommandType::Fade].len(), 1);
    }
}
