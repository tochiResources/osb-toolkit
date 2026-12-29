//! Maps a sprite's additive `P,A` commands onto After Effects blend modes.
//!
//! AE blend modes cannot be keyframed, so a sprite that is additive for only
//! part of its life becomes one layer per run: `Add` while additive, `Normal`
//! otherwise. osu! applies an instant `P` command (start equals end) for the
//! sprite's whole life and a ranged one only within its range.

use osb_runtime::storyboarding::{CommandType, CommandValue, OsbSprite, ParameterTypeValue};

/// AE `ldta` transfer mode for Normal.
pub(super) const BLEND_NORMAL: u8 = 2;
/// AE `ldta` transfer mode for Add.
pub(super) const BLEND_ADD: u8 = 4;

fn is_additive(value: &CommandValue) -> bool {
    matches!(
        value,
        CommandValue::Parameter(ParameterTypeValue::Additive(_))
    )
}

/// The blend runs over `[in_ms, out_ms]`: ordered, disjoint, merged
/// `(start, end, mode)` spans that cover the window.
pub(super) fn blend_runs(sprite: &OsbSprite, in_ms: f64, out_ms: f64) -> Vec<(f64, f64, u8)> {
    let whole = |mode| vec![(in_ms, out_ms, mode)];
    if sprite.additive {
        return whole(BLEND_ADD);
    }
    let mut cuts = Vec::new();
    let mut instant = false;
    let mut collect = |commands: Option<&Vec<osb_runtime::storyboarding::Command>>, offset: f64| {
        for command in commands.into_iter().flatten() {
            if !is_additive(&command.start_value) {
                continue;
            }
            if command.start_time == command.end_time {
                instant = true;
            }
            cuts.push(offset + command.start_time);
            cuts.push(offset + command.end_time);
        }
    };
    collect(sprite.commands().get(&CommandType::Parameter), 0.0);
    for group in sprite.loops() {
        let span = group.iteration_span();
        if group.count <= 0 || !span.is_finite() {
            continue;
        }
        for iteration in 0..group.count {
            collect(
                group.commands().get(&CommandType::Parameter),
                group.start_time + span * f64::from(iteration),
            );
        }
    }
    if instant {
        return whole(BLEND_ADD);
    }
    if cuts.is_empty() || out_ms <= in_ms {
        return whole(BLEND_NORMAL);
    }
    cuts.retain(|time| *time > in_ms && *time < out_ms);
    cuts.push(in_ms);
    cuts.push(out_ms);
    cuts.sort_by(f64::total_cmp);
    cuts.dedup();
    let mut runs: Vec<(f64, f64, u8)> = Vec::new();
    for pair in cuts.windows(2) {
        let (start, end) = (pair[0], pair[1]);
        let mode = if sprite.additive_at((start + end) / 2.0) {
            BLEND_ADD
        } else {
            BLEND_NORMAL
        };
        match runs.last_mut() {
            Some(last) if last.2 == mode => last.1 = end,
            _ => runs.push((start, end, mode)),
        }
    }
    runs
}

#[cfg(test)]
mod tests {
    use super::*;
    use osb_runtime::animations::OsbEasing;
    use osb_runtime::storyboarding::{OsbOrigin, ParameterType};

    fn sprite() -> OsbSprite {
        let mut sprite = OsbSprite::new("sb/flare1.jpg", OsbOrigin::Centre);
        sprite.fade(0.0, 1000.0, 0.0, 1.0, OsbEasing::None);
        sprite
    }

    #[test]
    fn ranged_additive_splits_into_normal_and_add_runs() {
        let mut flare = sprite();
        flare.parameter(
            475.0,
            58657.0,
            ParameterType::Additive,
            1.0,
            1.0,
            OsbEasing::None,
        );
        assert_eq!(
            blend_runs(&flare, 0.0, 60000.0),
            vec![
                (0.0, 475.0, BLEND_NORMAL),
                (475.0, 58657.0, BLEND_ADD),
                (58657.0, 60000.0, BLEND_NORMAL),
            ]
        );
        // Additive over the whole visible window stays one Add layer.
        assert_eq!(
            blend_runs(&flare, 475.0, 58657.0),
            vec![(475.0, 58657.0, BLEND_ADD)]
        );
    }

    #[test]
    fn instant_additive_covers_the_whole_life() {
        let mut flare = sprite();
        flare.parameter(
            500.0,
            500.0,
            ParameterType::Additive,
            1.0,
            1.0,
            OsbEasing::None,
        );
        assert_eq!(
            blend_runs(&flare, 0.0, 1000.0),
            vec![(0.0, 1000.0, BLEND_ADD)]
        );
    }

    #[test]
    fn sprites_without_additive_stay_normal() {
        assert_eq!(
            blend_runs(&sprite(), 0.0, 1000.0),
            vec![(0.0, 1000.0, BLEND_NORMAL)]
        );
    }
}
