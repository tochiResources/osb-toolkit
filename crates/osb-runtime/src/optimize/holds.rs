//! Hold compaction for export: per-frame baking writes runs of constant
//! commands (`M,0,100,117,170,260,170,260` then the same from 117 to 133, ...).
//! osu! keeps a command's end value until the next command of its kind
//! starts, so those runs carry no information past the first one.

#[allow(unused_imports)]
use super::*;

const TOLERANCE: f64 = 1e-6;

fn is_hold(command: &Command) -> bool {
    values_close(&command.start_value, &command.end_value, TOLERANCE)
}

/// The sprite's top-level lifetime `(start, end)`, and how many commands
/// start at that start and end at that end.
fn lifetime(sprite: &OsbSprite) -> (f64, usize, f64, usize) {
    let (mut start, mut starts, mut end, mut ends) = (f64::INFINITY, 0, f64::NEG_INFINITY, 0);
    for command in sprite.commands().values().flatten() {
        match command.start_time.total_cmp(&start) {
            Ordering::Less => (start, starts) = (command.start_time, 1),
            Ordering::Equal => starts += 1,
            Ordering::Greater => {}
        }
        match command.end_time.total_cmp(&end) {
            Ordering::Greater => (end, ends) = (command.end_time, 1),
            Ordering::Equal => ends += 1,
            Ordering::Less => {}
        }
    }
    (start, starts, end, ends)
}

/// Merges consecutive holds of one value into a single hold, and drops holds
/// that repeat the value osu! already shows (the previous command's end, or
/// the next command's start before it begins) when they don't set the
/// sprite's lifetime. Kinds that a loop or trigger also drives are left as
/// they are, since a top-level hold can restore the value after the group.
/// Returns the number of commands removed.
pub fn compact_sprite_holds(sprite: &mut OsbSprite) -> usize {
    let grouped: Vec<CommandType> = sprite
        .loops()
        .iter()
        .flat_map(|group| group.commands().keys().copied())
        .chain(
            sprite
                .triggers()
                .iter()
                .flat_map(|trigger| trigger.commands().keys().copied()),
        )
        .collect();
    let (start, mut starts, end, mut ends) = lifetime(sprite);
    let mut removed = 0;
    for (kind, commands) in sprite.commands_mut().iter_mut() {
        if *kind == CommandType::Parameter || grouped.contains(kind) || commands.len() < 2 {
            continue;
        }
        commands.sort_by(|a, b| a.start_time.total_cmp(&b.start_time));
        let mut merged: Vec<Command> = Vec::with_capacity(commands.len());
        for command in commands.drain(..) {
            if let Some(last) = merged.last_mut() {
                if is_hold(last)
                    && is_hold(&command)
                    && command.start_time >= last.end_time
                    && values_close(&last.end_value, &command.start_value, TOLERANCE)
                {
                    if command.start_time == start {
                        starts -= 1;
                    }
                    if last.end_time == end {
                        ends -= 1;
                    }
                    last.end_time = command.end_time;
                    removed += 1;
                    continue;
                }
            }
            merged.push(command);
        }
        let mut kept: Vec<Command> = Vec::with_capacity(merged.len());
        for index in 0..merged.len() {
            let command = &merged[index];
            let sets_start = command.start_time == start && starts < 2;
            let sets_end = command.end_time == end && ends < 2;
            if is_hold(command) && !sets_start && !sets_end {
                let after_previous = kept.last().is_some_and(|previous: &Command| {
                    previous.end_time <= command.start_time
                        && values_close(&previous.end_value, &command.start_value, TOLERANCE)
                });
                let before_next = kept.is_empty()
                    && merged.get(index + 1).is_some_and(|next| {
                        command.end_time <= next.start_time
                            && values_close(&next.start_value, &command.end_value, TOLERANCE)
                    });
                if after_previous || before_next {
                    if command.start_time == start {
                        starts -= 1;
                    }
                    if command.end_time == end {
                        ends -= 1;
                    }
                    removed += 1;
                    continue;
                }
            }
            kept.push(*command);
        }
        *commands = kept;
    }
    removed
}

/// Applies [`compact_sprite_holds`] to every sprite of `storyboard`.
pub fn compact_storyboard_holds(storyboard: &mut Storyboard) -> usize {
    let mut removed = 0;
    storyboard.for_each_layer_mut(|_, layer| {
        for sprite in layer.sprites_mut() {
            removed += compact_sprite_holds(sprite);
        }
    });
    removed
}

#[cfg(test)]
mod tests {
    use super::*;
    use crate::math::Vec2;
    use crate::storyboarding::OsbOrigin;

    fn moves(sprite: &OsbSprite) -> Vec<(f64, f64, Vec2, Vec2)> {
        sprite.commands()[&CommandType::Move]
            .iter()
            .map(|c| {
                (
                    c.start_time,
                    c.end_time,
                    c.start_value.as_vec2(),
                    c.end_value.as_vec2(),
                )
            })
            .collect()
    }

    #[test]
    fn merges_hold_runs_and_drops_repeats() {
        let mut sprite = OsbSprite::new("sb/a.png", OsbOrigin::Centre);
        let a = Vec2::new(170.0, 260.0);
        let b = Vec2::new(200.0, 260.0);
        sprite.move_(0.0, 100.0, Vec2::ZERO, a, OsbEasing::None);
        for step in 0..5 {
            let t = 100.0 + step as f64 * 17.0;
            sprite.move_(t, t + 17.0, a, a, OsbEasing::None);
        }
        sprite.move_(300.0, 400.0, a, b, OsbEasing::None);
        sprite.move_(400.0, 500.0, b, b, OsbEasing::None);
        sprite.fade(0.0, 450.0, 1.0, 1.0, OsbEasing::None);
        assert_eq!(compact_sprite_holds(&mut sprite), 5);
        assert_eq!(
            moves(&sprite),
            vec![
                (0.0, 100.0, Vec2::ZERO, a),
                (300.0, 400.0, a, b),
                (400.0, 500.0, b, b)
            ]
        );
    }
}
