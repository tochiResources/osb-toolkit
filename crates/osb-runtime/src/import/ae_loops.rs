//! Storyboard loops kept as After Effects expressions.
//!
//! Two forms fold back into `L` groups when a layer bakes, instead of being
//! sampled into keyframes by the expression engine:
//!
//! - the tagged replay expression the AEP builder writes for each storyboard
//!   loop ([`LOOP_EXPRESSION_TAG`]), so a storyboard round-trips through After
//!   Effects with its loops intact;
//! - a plain `loopOut()` / `loopOut("cycle")`, as AeToOsb's loop tool adds: the
//!   keyed span repeats from its first key until the layer ends.
//!
//! Every other loop (`pingpong`, `offset`, `continue`, `loopIn`, or a
//! `numKeyframes` count) has no `L` equivalent and is sampled like any other
//! expression.

use super::*;

/// Tags the transform property expressions the AEP builder writes to replay a
/// storyboard loop (`L` group): `// AeToOsb.loop [[start,period,end],...]`
/// in storyboard milliseconds, the first iteration keyed from `start`.
pub const LOOP_EXPRESSION_TAG: &str = "// AeToOsb.loop";

/// The loop windows (`[first iteration start, period, end]`, ms) of an
/// expression tagged [`LOOP_EXPRESSION_TAG`], or `None` for any other source.
pub fn loop_expression_windows(source: &str) -> Option<Vec<[f64; 3]>> {
    let header = source.trim_start().lines().next()?;
    let list = header.strip_prefix(LOOP_EXPRESSION_TAG)?.trim();
    let windows: Vec<[f64; 3]> = serde_json::from_str(list).ok()?;
    let valid = windows
        .iter()
        .all(|[start, span, end]| start.is_finite() && *span > 0.0 && end > start);
    (valid && !windows.is_empty()).then_some(windows)
}

/// The command kinds a transform property's expression drives.
fn loop_expression_kinds(property: &str) -> &'static [CommandType] {
    let property = property.to_ascii_lowercase();
    if property.contains("position") {
        &[CommandType::Move, CommandType::MoveX, CommandType::MoveY]
    } else if property.contains("scale") {
        &[CommandType::Scale, CommandType::ScaleVec]
    } else if property.contains("rotat") {
        &[CommandType::Rotate]
    } else if property.contains("opacity") {
        &[CommandType::Fade]
    } else {
        &[]
    }
}

/// Folds the keyed first iteration of each loop the AEP builder kept as a
/// [`LOOP_EXPRESSION_TAG`] expression back into an `L` group, so a storyboard
/// round-trips through After Effects with its loops intact. Channels sharing a
/// window share one group.
pub(super) fn fold_loop_expressions(sprite: &mut OsbSprite, layer: &AeLayer) {
    // Keys are snapped to composition frames; allow half a 30 fps frame.
    const TOLERANCE: f64 = 17.0;
    let mut groups: Vec<([f64; 3], Vec<CommandType>)> = Vec::new();
    for expression in &layer.expressions {
        let property = expression
            .match_name
            .as_deref()
            .unwrap_or(expression.property.as_str());
        let kinds = loop_expression_kinds(property);
        let windows = match loop_expression_windows(&expression.source) {
            Some(windows) => windows,
            None if is_cycle_loop_out(&expression.source) => {
                match keyed_cycle_window(sprite, kinds, layer.end_time) {
                    Some(window) => vec![window],
                    None => continue,
                }
            }
            None => continue,
        };
        for window in windows {
            match groups.iter_mut().find(|(existing, _)| {
                existing
                    .iter()
                    .zip(&window)
                    .all(|(a, b)| (a - b).abs() < 1e-6)
            }) {
                Some((_, existing)) => existing.extend_from_slice(kinds),
                None => groups.push((window, kinds.to_vec())),
            }
        }
    }
    for ([start, span, end], kinds) in groups {
        let count = ((end - start) / span).round().max(1.0) as i32;
        let mut group = crate::storyboarding::Loop::new(start, end, count, OsbLoopType::LoopOnce);
        for kind in kinds {
            let Some(commands) = sprite.commands_mut().get_mut(&kind) else {
                continue;
            };
            let (inside, outside): (Vec<_>, Vec<_>) = commands.drain(..).partition(|command| {
                command.start_time >= start - TOLERANCE
                    && command.end_time <= start + span + TOLERANCE
            });
            *commands = outside;
            for mut command in inside {
                command.start_time = (command.start_time - start).max(0.0);
                command.end_time = (command.end_time - start).max(command.start_time);
                group.commands_mut().entry(kind).or_default().push(command);
            }
        }
        if group
            .commands()
            .values()
            .any(|commands| !commands.is_empty())
        {
            sprite.push_loop(group);
        }
    }
    sprite
        .commands_mut()
        .retain(|_, commands| !commands.is_empty());
}

/// True for an expression that folds into an `L` group instead of being
/// sampled: a [`LOOP_EXPRESSION_TAG`] replay or a plain cycling `loopOut()`.
pub fn is_loop_expression(source: &str) -> bool {
    loop_expression_windows(source).is_some() || is_cycle_loop_out(source)
}

/// True for `loopOut()`, `loopOut("cycle")`, `loopOut('cycle')`,
/// `loopOut(type = "cycle")` and `loopOut("cycle", 0)`, alone in the expression:
/// every key repeats, which a storyboard `L` group expresses exactly.
pub fn is_cycle_loop_out(source: &str) -> bool {
    let call = source.trim().trim_end_matches(';').trim_end();
    let Some(args) = call
        .strip_prefix("loopOut")
        .map(str::trim_start)
        .and_then(|rest| rest.strip_prefix('('))
        .and_then(|rest| rest.strip_suffix(')'))
    else {
        return false;
    };
    if args.contains(['(', ')', '\n', ';']) {
        return false;
    }
    let mut parts = args.split(',').map(str::trim);
    let kind = parts.next().unwrap_or("");
    let kind = kind
        .strip_prefix("type")
        .map(|rest| rest.trim_start().trim_start_matches('=').trim_start())
        .unwrap_or(kind);
    let kind_ok = kind.is_empty() || matches!(kind, "\"cycle\"" | "'cycle'");
    let count_ok = match parts.next() {
        None => true,
        Some(count) => {
            let count = count
                .strip_prefix("numKeyframes")
                .map(|rest| rest.trim_start().trim_start_matches('=').trim_start())
                .unwrap_or(count);
            count == "0"
        }
    };
    kind_ok && count_ok && parts.next().is_none()
}

/// The `[start, period, end]` window (ms) of a cycling `loopOut()`: the keyed
/// span of the commands it drives, repeated until `layer_end`. `None` when the
/// property has no keyed span or the layer ends before it does.
fn keyed_cycle_window(
    sprite: &OsbSprite,
    kinds: &[CommandType],
    layer_end: f64,
) -> Option<[f64; 3]> {
    let mut start = f64::INFINITY;
    let mut last = f64::NEG_INFINITY;
    for kind in kinds {
        for command in sprite.commands().get(kind).into_iter().flatten() {
            start = start.min(command.start_time);
            last = last.max(command.end_time);
        }
    }
    let span = last - start;
    (start.is_finite() && span > 0.0 && layer_end > last).then_some([start, span, layer_end])
}
