#[allow(unused_imports)]
use super::*;
use std::collections::HashSet;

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

const LOOP_TIME_EPS: f64 = 1e-6;
const LOOP_VALUE_EPS: f64 = 1e-9;

#[derive(Debug, Clone, Copy)]
struct LoopEntry {
    kind: CommandType,
    command: Command,
}

#[derive(Debug, Clone)]
struct LoopCandidate {
    base: f64,
    period: f64,
    count: usize,
    body: Vec<LoopEntry>,
}

fn loop_kind_rank(kind: CommandType) -> usize {
    match kind {
        CommandType::Move => 0,
        CommandType::MoveX => 1,
        CommandType::MoveY => 2,
        CommandType::Scale => 3,
        CommandType::ScaleVec => 4,
        CommandType::Rotate => 5,
        CommandType::Fade => 6,
        CommandType::Color => 7,
        CommandType::ColorHsb => 8,
        CommandType::Parameter => 9,
        CommandType::Anchor => 10,
        CommandType::Loop => 11,
        CommandType::Trigger => 12,
    }
}

fn value_near(a: f64, b: f64, eps: f64) -> bool {
    (a - b).abs() <= eps * a.abs().max(b.abs()).max(1.0)
}

fn command_value_close(a: CommandValue, b: CommandValue) -> bool {
    match (a, b) {
        (CommandValue::Scalar(x), CommandValue::Scalar(y)) => value_near(x, y, LOOP_VALUE_EPS),
        (CommandValue::Vector2(x), CommandValue::Vector2(y)) => {
            value_near(x.x, y.x, LOOP_VALUE_EPS) && value_near(x.y, y.y, LOOP_VALUE_EPS)
        }
        (CommandValue::Color(x), CommandValue::Color(y)) => {
            value_near(x.r, y.r, LOOP_VALUE_EPS)
                && value_near(x.g, y.g, LOOP_VALUE_EPS)
                && value_near(x.b, y.b, LOOP_VALUE_EPS)
                && value_near(x.a, y.a, LOOP_VALUE_EPS)
        }
        (CommandValue::Parameter(x), CommandValue::Parameter(y)) => match (x, y) {
            (
                ParameterTypeValue::FlipHorizontal(left),
                ParameterTypeValue::FlipHorizontal(right),
            )
            | (ParameterTypeValue::FlipVertical(left), ParameterTypeValue::FlipVertical(right))
            | (ParameterTypeValue::Additive(left), ParameterTypeValue::Additive(right)) => {
                value_near(left, right, LOOP_VALUE_EPS)
            }
            _ => false,
        },
        (CommandValue::None, CommandValue::None) => true,
        _ => false,
    }
}

/// Whether two commands have the same shape independent of their absolute start.
fn same_command_shape(a: &Command, b: &Command) -> bool {
    let a_duration = a.end_time - a.start_time;
    let b_duration = b.end_time - b.start_time;
    (a_duration - b_duration).abs() <= LOOP_TIME_EPS
        && a.easing == b.easing
        && value_near(a.easing_intensity, b.easing_intensity, LOOP_VALUE_EPS)
        && a.cubic_bezier == b.cubic_bezier
        && command_value_close(a.start_value, b.start_value)
        && command_value_close(a.end_value, b.end_value)
}

fn collect_loop_entries(commands: &HashMap<CommandType, Vec<Command>>) -> Vec<LoopEntry> {
    let mut entries: Vec<LoopEntry> = commands
        .iter()
        .flat_map(|(kind, list)| {
            list.iter().filter_map(move |command| {
                (command.start_time.is_finite()
                    && command.end_time.is_finite()
                    && command.end_time >= command.start_time - LOOP_TIME_EPS)
                    .then_some(LoopEntry {
                        kind: *kind,
                        command: *command,
                    })
            })
        })
        .collect();
    entries.sort_by(|a, b| {
        a.command
            .start_time
            .total_cmp(&b.command.start_time)
            .then(a.command.end_time.total_cmp(&b.command.end_time))
            .then(loop_kind_rank(a.kind).cmp(&loop_kind_rank(b.kind)))
    });
    entries
}

fn iteration_range(entries: &[LoopEntry], start: f64, period: f64) -> std::ops::Range<usize> {
    let lower = start - LOOP_TIME_EPS;
    let upper = start + period - LOOP_TIME_EPS;
    let begin = entries.partition_point(|entry| entry.command.start_time < lower);
    let end = entries.partition_point(|entry| entry.command.start_time < upper);
    begin..end
}

fn sorted_iteration(
    entries: &[LoopEntry],
    range: std::ops::Range<usize>,
    start: f64,
) -> Vec<LoopEntry> {
    let mut out = entries[range].to_vec();
    out.sort_by(|a, b| {
        (a.command.start_time - start)
            .total_cmp(&(b.command.start_time - start))
            .then(loop_kind_rank(a.kind).cmp(&loop_kind_rank(b.kind)))
            .then((a.command.end_time - start).total_cmp(&(b.command.end_time - start)))
    });
    out
}

#[derive(Debug, Clone, Copy)]
struct EndPosition {
    end: f64,
    start: f64,
}

/// Whether any entry starting in `[base, base + period)` ends within
/// `LOOP_TIME_EPS` of `base + period`. A valid loop iteration's latest end is
/// exactly the iteration boundary, so most candidate periods fail this check.
fn has_entry_ending_at(end_positions: &[EndPosition], base: f64, period: f64) -> bool {
    let target = base + period;
    if !target.is_finite() {
        return false;
    }
    let lower = target - LOOP_TIME_EPS;
    let upper = target + LOOP_TIME_EPS;
    let first = end_positions.partition_point(|position| position.end < lower);
    let last = end_positions.partition_point(|position| position.end <= upper);
    let body_start = base - LOOP_TIME_EPS;
    let body_end = base + period - LOOP_TIME_EPS;
    end_positions[first..last]
        .iter()
        .any(|position| position.start >= body_start && position.start < body_end)
}

fn iteration_matches(body: &[LoopEntry], next: &[LoopEntry], shift: f64) -> bool {
    if body.len() != next.len() {
        return false;
    }
    body.iter().zip(next).all(|(left, right)| {
        left.kind == right.kind
            && (left.command.start_time + shift - right.command.start_time).abs() <= LOOP_TIME_EPS
            && (left.command.end_time + shift - right.command.end_time).abs() <= LOOP_TIME_EPS
            && same_command_shape(&left.command, &right.command)
    })
}

fn validate_loop_candidate(
    entries: &[LoopEntry],
    base: f64,
    period: f64,
) -> Option<(usize, Vec<LoopEntry>)> {
    if !base.is_finite() || !period.is_finite() || period <= LOOP_TIME_EPS * 2.0 {
        return None;
    }
    let first_range = iteration_range(entries, base, period);
    if first_range.is_empty() {
        return None;
    }
    // A loop needs at least two iterations with identical command counts;
    // reject mismatched counts before cloning/sorting the body or scanning
    // its end times (the common failure mode for a long unmatched run).
    let second_range = iteration_range(entries, base + period, period);
    if second_range.len() != first_range.len() {
        return None;
    }
    let mut max_rel_end = f64::NEG_INFINITY;
    for entry in &entries[first_range.clone()] {
        let rel_start = entry.command.start_time - base;
        let rel_end = entry.command.end_time - base;
        if rel_start < -LOOP_TIME_EPS
            || rel_end < rel_start - LOOP_TIME_EPS
            || rel_end > period + LOOP_TIME_EPS
        {
            return None;
        }
        max_rel_end = max_rel_end.max(rel_end);
    }
    if (max_rel_end - period).abs() > LOOP_TIME_EPS {
        return None;
    }
    let body = sorted_iteration(entries, first_range, base);
    let next = sorted_iteration(entries, second_range, base + period);
    if !iteration_matches(&body, &next, period) {
        return None;
    }
    let mut count = 2usize;
    loop {
        let origin = base + period * count as f64;
        let range = iteration_range(entries, origin, period);
        if range.len() != body.len() {
            break;
        }
        let next = sorted_iteration(entries, range, origin);
        if !iteration_matches(&body, &next, period * count as f64) {
            break;
        }
        count += 1;
    }
    (count >= 2).then_some((count, body))
}

fn find_best_loop(entries: &[LoopEntry]) -> Option<LoopCandidate> {
    if entries.len() < 2 {
        return None;
    }
    let mut end_positions: Vec<EndPosition> = entries
        .iter()
        .map(|entry| EndPosition {
            end: entry.command.end_time,
            start: entry.command.start_time,
        })
        .collect();
    end_positions.sort_by(|a, b| a.end.total_cmp(&b.end));
    let mut seen: HashSet<(i64, i64)> = HashSet::new();
    let quantum = |value: f64| (value * 1e6).round() as i64;
    let mut best: Option<(usize, usize, usize, LoopCandidate)> = None;
    for i in 0..entries.len() {
        let first = entries[i];
        // A candidate's base is the first entry's start; entries with the same
        // start share a body and period set, so inspect that start once.
        if i > 0 && entries[i - 1].command.start_time == first.command.start_time {
            continue;
        }
        let base = first.command.start_time;
        if !base.is_finite() {
            continue;
        }
        let remaining_start =
            entries.partition_point(|entry| entry.command.start_time < base - LOOP_TIME_EPS);
        let remaining_count = entries.len() - remaining_start;
        if let Some((best_saved, best_count, _, _)) = &best {
            let max_saved = remaining_count.saturating_sub(1);
            if max_saved < *best_saved {
                break;
            }
            if max_saved == *best_saved && *best_count >= max_saved.saturating_add(1) {
                break;
            }
        }
        for second in entries.iter().skip(i + 1) {
            if first.kind != second.kind || !same_command_shape(&first.command, &second.command) {
                continue;
            }
            let period = second.command.start_time - base;
            if !period.is_finite() || period <= LOOP_TIME_EPS * 2.0 {
                continue;
            }
            if !seen.insert((quantum(base), quantum(period))) {
                continue;
            }
            let body_len = iteration_range(entries, base, period).len();
            if body_len == 0 {
                continue;
            }
            if let Some((best_saved, best_count, _, _)) = &best {
                let max_saved = remaining_count.saturating_sub(body_len);
                if max_saved < *best_saved {
                    // Periods rise with `second.start_time`, so body_len can
                    // only grow and no later period for this base can win.
                    break;
                }
                if max_saved == *best_saved && *best_saved / body_len + 1 <= *best_count {
                    break;
                }
            }
            if !has_entry_ending_at(&end_positions, base, period) {
                continue;
            }
            let Some((count, body)) = validate_loop_candidate(entries, base, period) else {
                continue;
            };
            let saved = body.len() * count.saturating_sub(1);
            if saved == 0 {
                continue;
            }
            let candidate = LoopCandidate {
                base,
                period,
                count,
                body,
            };
            let score = (saved, count, candidate.body.len());
            let better = best
                .as_ref()
                .is_none_or(|(best_saved, best_count, best_body, _)| {
                    score > (*best_saved, *best_count, *best_body)
                });
            if better {
                best = Some((saved, count, candidate.body.len(), candidate));
            }
        }
    }
    best.map(|(_, _, _, candidate)| candidate)
}

fn detect_loops_in_sprite(sprite: &mut OsbSprite, stats: &mut OptimizeStats) {
    loop {
        let entries = collect_loop_entries(sprite.commands());
        let Some(candidate) = find_best_loop(&entries) else {
            break;
        };
        let loop_end = candidate.base + candidate.period * candidate.count as f64;
        let mut loop_group = Loop::new(
            candidate.base,
            loop_end,
            candidate.count.min(i32::MAX as usize) as i32,
            crate::storyboarding::OsbLoopType::LoopOnce,
        );
        for entry in &candidate.body {
            let mut relative = entry.command;
            relative.start_time = (relative.start_time - candidate.base).max(0.0);
            relative.end_time = (relative.end_time - candidate.base).max(0.0);
            loop_group
                .commands_mut()
                .entry(entry.kind)
                .or_default()
                .push(relative);
        }
        let mut remaining: HashMap<CommandType, Vec<Command>> = HashMap::new();
        for (kind, commands) in sprite.commands() {
            for command in commands {
                let valid = command.start_time.is_finite()
                    && command.end_time.is_finite()
                    && command.end_time >= command.start_time - LOOP_TIME_EPS;
                let in_loop = valid
                    && command.start_time >= candidate.base - LOOP_TIME_EPS
                    && command.start_time < loop_end - LOOP_TIME_EPS;
                if !in_loop {
                    remaining.entry(*kind).or_default().push(*command);
                }
            }
        }
        *sprite.commands_mut() = remaining;
        sprite.push_loop(loop_group);
        stats.loops_detected += 1;
        let removed = candidate
            .body
            .len()
            .saturating_mul(candidate.count.saturating_sub(1));
        stats.commands_after = stats.commands_after.saturating_sub(removed);
    }
}

/// Detects repeating command timelines on a sprite and moves one repeated
/// body into loop groups. Returns the number of loop groups created.
pub fn detect_sprite_loops(sprite: &mut OsbSprite) -> usize {
    let mut stats = OptimizeStats::default();
    detect_loops_in_sprite(sprite, &mut stats);
    stats.loops_detected
}

/// Detects repeating top-level command runs across every sprite in a
/// storyboard and turns them into loop groups.
pub fn detect_command_loops(storyboard: &mut Storyboard) -> OptimizeStats {
    let mut stats = OptimizeStats::default();
    storyboard.for_each_layer_mut(|_, layer| {
        for sprite in layer.sprites_mut() {
            detect_loops_in_sprite(sprite, &mut stats);
        }
    });
    stats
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
