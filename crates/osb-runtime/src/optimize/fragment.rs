#[allow(unused_imports)]
use super::*;

pub(super) fn is_sprite_fragmentable(sprite: &OsbSprite) -> bool {
    if !sprite.loops().is_empty() || !sprite.triggers().is_empty() {
        return false;
    }
    if sprite.has_overlapped_commands() {
        return false;
    }
    for (kind, commands) in sprite.commands() {
        for command in commands {
            if command.cubic_bezier.is_some() {
                return false;
            }
            if *kind == CommandType::Scale
                && (command.start_value.as_scalar() < 0.0 || command.end_value.as_scalar() < 0.0)
            {
                return false;
            }
        }
    }
    true
}

pub(super) fn compare_commands(
    a: &(CommandType, Command),
    b: &(CommandType, Command),
) -> std::cmp::Ordering {
    a.1.start_time
        .total_cmp(&b.1.start_time)
        .then(a.1.end_time.total_cmp(&b.1.end_time))
        .then(kind_order(a.0).cmp(&kind_order(b.0)))
}

pub(super) fn sorted_sprite_commands(sprite: &OsbSprite) -> Vec<(CommandType, Command)> {
    let mut commands: Vec<(CommandType, Command)> = Vec::new();
    for kind in EXPORT_ORDER {
        if let Some(list) = sprite.commands().get(&kind) {
            commands.extend(list.iter().map(|command| (kind, *command)));
        }
    }
    commands.sort_by(compare_commands);
    commands
}

pub fn sprite_kind_value_at(
    commands: &HashMap<CommandType, Vec<Command>>,
    kind: CommandType,
    time: f64,
) -> Option<CommandValue> {
    let list = commands.get(&kind)?;
    let mut best: Option<&Command> = None;
    for command in list {
        if command.start_time <= time && command.end_time >= time {
            best = Some(command);
        }
    }
    if best.is_none() {
        for command in list {
            if command.start_time <= time
                && best.is_none_or(|current| command.start_time >= current.start_time)
            {
                best = Some(command);
            }
        }
    }
    best.map(|command| command.value_at(time))
}

pub(super) fn split_sprite_commands(
    sprite: &OsbSprite,
    threshold: f64,
) -> Vec<Vec<(CommandType, Command)>> {
    let threshold = threshold.ceil().max(1.0) as usize;
    let original = sorted_sprite_commands(sprite);
    let mut active = original.clone();
    let kinds: Vec<CommandType> = EXPORT_ORDER
        .iter()
        .copied()
        .filter(|kind| sprite.commands().contains_key(kind))
        .collect();
    let mut segments = Vec::new();
    let mut guard = 0usize;
    while !active.is_empty() && guard < 10_000 {
        guard += 1;
        active.sort_by(compare_commands);
        let seg_start = active
            .iter()
            .map(|(_, command)| command.start_time)
            .fold(f64::INFINITY, f64::min);
        if !seg_start.is_finite() {
            break;
        }
        let max_end = active
            .iter()
            .map(|(_, command)| command.end_time)
            .fold(seg_start, f64::max);
        let count = active.len();
        let seg_end = if count <= threshold {
            max_end + 1.0
        } else {
            let cap = if count < threshold * 2 {
                count.div_ceil(2)
            } else {
                threshold
            };
            let by_start = active
                .get(cap.min(active.len() - 1))
                .map(|(_, command)| command.start_time)
                .filter(|time| *time > seg_start);
            match by_start.or_else(|| {
                active
                    .iter()
                    .map(|(_, command)| command.start_time)
                    .filter(|time| *time > seg_start)
                    .min_by(f64::total_cmp)
            }) {
                Some(cut) => cut,
                None => max_end + 1.0,
            }
        };
        let mut segment: Vec<(CommandType, Command)> = Vec::new();
        let mut next: Vec<(CommandType, Command)> = Vec::new();
        for (kind, command) in active.drain(..) {
            let include = command.start_time < seg_end
                || (command.start_time == seg_start && command.end_time == seg_start);
            if !include {
                next.push((kind, command));
                continue;
            }
            let start = command.start_time.max(seg_start);
            let end = command.end_time.min(seg_end);
            if end < start {
                continue;
            }
            let fragment = if (start - command.start_time).abs() < 1e-9
                && (end - command.end_time).abs() < 1e-9
            {
                command
            } else {
                Command {
                    start_time: start,
                    end_time: end,
                    easing: command.easing,
                    easing_intensity: command.easing_intensity,
                    cubic_bezier: command.cubic_bezier,
                    start_value: command.value_at(start),
                    end_value: command.value_at(end),
                }
            };
            segment.push((kind, fragment));
            if command.end_time > seg_end {
                next.push((
                    kind,
                    Command {
                        start_time: seg_end,
                        end_time: command.end_time,
                        easing: command.easing,
                        easing_intensity: command.easing_intensity,
                        cubic_bezier: command.cubic_bezier,
                        start_value: command.value_at(seg_end),
                        end_value: command.value_at(command.end_time),
                    },
                ));
            }
        }
        if segment.is_empty() {
            break;
        }
        // Carry the sprite's state at the segment start for every timeline.
        for kind in &kinds {
            if segment
                .iter()
                .any(|(other, command)| other == kind && command.start_time == seg_start)
            {
                continue;
            }
            if let Some(value) = sprite_kind_value_at(sprite.commands(), *kind, seg_start) {
                segment.push((
                    *kind,
                    Command::new(seg_start, seg_start, OsbEasing::None, value, value),
                ));
            }
        }
        segments.push(segment);
        active = next;
    }
    if segments.is_empty() {
        segments.push(original);
    }
    segments
}
