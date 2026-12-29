#[allow(unused_imports)]
use super::*;

/// Optimizes every command timeline in `storyboard`, returning the stats.
pub fn optimize_storyboard(
    storyboard: &mut Storyboard,
    options: &OptimizeOptions,
) -> OptimizeStats {
    let mut stats = OptimizeStats::default();
    storyboard.for_each_layer_mut(|_, layer| {
        for sprite in layer.sprites_mut() {
            optimize_map(sprite.commands_mut(), options, &mut stats);
            for loop_group in sprite.loops_mut() {
                optimize_map(loop_group.commands_mut(), options, &mut stats);
            }
            for trigger in sprite.triggers_mut() {
                optimize_map(trigger.commands_mut(), options, &mut stats);
            }
            if options.detect_loops {
                detect_loops_in_sprite(sprite, &mut stats);
            }
            if options.flatten_loops {
                let loops = sprite.take_loops();
                for group in loops {
                    if !flatten_loop(sprite, &group, &mut stats) {
                        sprite.push_loop(group);
                    }
                }
            }
            if options.flatten_triggers {
                let triggers = sprite.take_triggers();
                for trigger in triggers {
                    flatten_trigger(sprite, &trigger, &mut stats);
                }
            }
        }
        if options.remove_invisible_sprites {
            let sprites = layer.take_sprites();
            let before = sprites.len();
            let kept: Vec<OsbSprite> = sprites
                .into_iter()
                .filter(|sprite| !sprite.is_never_drawn())
                .collect();
            stats.sprites_invisible += before - kept.len();
            layer.replace_sprites(kept);
        }
        if options.deduplicate_sprites {
            let mut kept: Vec<OsbSprite> = Vec::new();
            for sprite in layer.take_sprites() {
                if kept.contains(&sprite) {
                    stats.sprites_deduplicated += 1;
                } else {
                    kept.push(sprite);
                }
            }
            layer.replace_sprites(kept);
        }
        if options.sort_sprites {
            let mut sprites = layer.take_sprites();
            sprites.sort_by(|a, b| sprite_start(a).total_cmp(&sprite_start(b)));
            stats.sprites_sorted = sprites.len();
            layer.replace_sprites(sprites);
        }
    });
    stats
}

pub(super) fn sprite_start(sprite: &OsbSprite) -> f64 {
    let mut start = f64::INFINITY;
    for commands in sprite.commands().values() {
        for command in commands {
            start = start.min(command.start_time);
        }
    }
    for group in sprite.loops() {
        start = start.min(group.start_time);
    }
    for trigger in sprite.triggers() {
        start = start.min(trigger.start_time);
    }
    if start.is_finite() {
        start
    } else {
        0.0
    }
}

/// Expands one trigger group into top-level commands (dropping the trigger
/// condition).
pub(super) fn flatten_trigger(
    sprite: &mut OsbSprite,
    trigger: &Trigger,
    stats: &mut OptimizeStats,
) {
    for (kind, commands) in trigger.commands() {
        for command in commands {
            sprite
                .commands_mut()
                .entry(*kind)
                .or_default()
                .push(*command);
            stats.commands_before += 1;
            stats.commands_after += 1;
        }
    }
    stats.triggers_flattened += 1;
}

/// Expands one loop group into repeated absolute-time commands. Returns
/// `false` (leaving the sprite untouched) when the loop has no valid span or
/// repeat count, so callers can keep the original group.
pub(super) fn flatten_loop(
    sprite: &mut OsbSprite,
    group: &Loop,
    stats: &mut OptimizeStats,
) -> bool {
    let span = group.iteration_span();
    if group.count <= 0 || !span.is_finite() || span <= 0.0 {
        return false;
    }
    for iteration in 0..group.count {
        let offset = group.start_time + span * iteration as f64;
        for (kind, commands) in group.commands() {
            for command in commands {
                let mut shifted = *command;
                shifted.start_time += offset;
                shifted.end_time += offset;
                sprite
                    .commands_mut()
                    .entry(*kind)
                    .or_default()
                    .push(shifted);
                stats.commands_before += 1;
                stats.commands_after += 1;
            }
        }
    }
    stats.loops_flattened += 1;
    true
}

pub(super) fn optimize_map(
    map: &mut HashMap<CommandType, Vec<Command>>,
    options: &OptimizeOptions,
    stats: &mut OptimizeStats,
) {
    for commands in map.values_mut() {
        stats.commands_before += commands.len();
        commands.sort_by(|a, b| {
            a.start_time
                .partial_cmp(&b.start_time)
                .unwrap_or(Ordering::Equal)
        });

        let mut result: Vec<Command> = Vec::with_capacity(commands.len());
        for command in commands.drain(..) {
            if options.remove_redundant && is_redundant(&command) {
                stats.removed += 1;
                continue;
            }
            if options.deduplicate && result.contains(&command) {
                stats.deduplicated += 1;
                continue;
            }
            if options.merge_adjacent {
                if let Some(last) = result.last_mut() {
                    if can_merge(last, &command) {
                        last.end_time = command.end_time;
                        last.end_value = command.end_value;
                        stats.merged += 1;
                        continue;
                    }
                }
            }
            result.push(command);
        }

        if let Some(threshold) = options.split_threshold {
            let mut split: Vec<Command> = Vec::with_capacity(result.len());
            for command in result {
                let pieces = split_command(&command, threshold);
                if pieces.len() > 1 {
                    stats.split += pieces.len() - 1;
                }
                split.extend(pieces);
            }
            result = split;
        }

        stats.commands_after += result.len();
        *commands = result;
    }
}

pub(super) fn is_redundant(command: &Command) -> bool {
    command.start_time == command.end_time && command.start_value == command.end_value
}

/// Merges adjacent commands of the same kind that are continuous in time and
/// value (within `tolerance`) into one span.
///
/// This is the single implementation shared by the optimization pass and the
/// `mergeCommands` storyboarding helper.
pub fn merge_commands(
    commands: &[(CommandType, Command)],
    tolerance: f64,
) -> Vec<(CommandType, Command)> {
    let mut source: Vec<(CommandType, Command)> = commands.to_vec();
    source.sort_by(|a, b| {
        a.1.start_time
            .total_cmp(&b.1.start_time)
            .then(a.1.end_time.total_cmp(&b.1.end_time))
    });
    let mut out: Vec<(CommandType, Command)> = Vec::new();
    for (kind, command) in source {
        if let Some((last_kind, last)) = out.last_mut() {
            let touching = (last.end_time - command.start_time).abs() <= tolerance;
            let continuous = values_close(&last.end_value, &command.start_value, tolerance);
            // Merging two commands into one linear span is only safe for linear
            // (non-eased) segments; merging eased segments changes their curve.
            let linear = last.easing == OsbEasing::None
                && last.cubic_bezier.is_none()
                && command.easing == OsbEasing::None
                && command.cubic_bezier.is_none();
            if *last_kind == kind && touching && continuous && linear {
                last.end_time = command.end_time;
                last.end_value = command.end_value;
                continue;
            }
        }
        out.push((kind, command));
    }
    out
}

pub(super) fn values_close(a: &CommandValue, b: &CommandValue, tolerance: f64) -> bool {
    match (a, b) {
        (CommandValue::Scalar(x), CommandValue::Scalar(y)) => (x - y).abs() <= tolerance,
        (CommandValue::Vector2(x), CommandValue::Vector2(y)) => x.distance(*y) <= tolerance,
        (CommandValue::Color(x), CommandValue::Color(y)) => {
            (x.r - y.r)
                .abs()
                .max((x.g - y.g).abs())
                .max((x.b - y.b).abs())
                <= tolerance
        }
        (CommandValue::Parameter(x), CommandValue::Parameter(y)) => {
            matches!(
                (x, y),
                (
                    ParameterTypeValue::FlipHorizontal(_),
                    ParameterTypeValue::FlipHorizontal(_)
                ) | (
                    ParameterTypeValue::FlipVertical(_),
                    ParameterTypeValue::FlipVertical(_)
                ) | (
                    ParameterTypeValue::Additive(_),
                    ParameterTypeValue::Additive(_)
                )
            ) && (x.value() - y.value()).abs() <= tolerance
        }
        _ => false,
    }
}

pub(super) fn can_merge(first: &Command, second: &Command) -> bool {
    // Only linear spans can be merged without changing the easing shape.
    first.easing == OsbEasing::None
        && first.cubic_bezier.is_none()
        && second.easing == OsbEasing::None
        && second.cubic_bezier.is_none()
        && first.end_time == second.start_time
        && first.end_value == second.start_value
        && first.end_time >= first.start_time
        && second.end_time >= second.start_time
}

pub(super) fn split_command(command: &Command, threshold: f64) -> Vec<Command> {
    let duration = command.end_time - command.start_time;
    if threshold <= 0.0 || duration <= threshold {
        return vec![*command];
    }
    // Eased and cubic-bezier commands cannot keep their original easing after
    // a cut: sampling their curve into linear pieces preserves the motion.
    if !command.is_linear() {
        return crate::storyboarding::bake_command_easing(
            command,
            crate::storyboarding::DEFAULT_EASING_STEP.min(threshold),
            None,
        );
    }
    let pieces = (duration / threshold).ceil() as usize;
    let step = duration / pieces as f64;
    (0..pieces)
        .map(|index| {
            let start = command.start_time + step * index as f64;
            let end = command.start_time + step * (index + 1) as f64;
            Command {
                start_time: start,
                end_time: end,
                easing: OsbEasing::None,
                easing_intensity: 1.0,
                cubic_bezier: None,
                start_value: command.value_at(start),
                end_value: command.value_at(end),
            }
        })
        .collect()
}
