//! Follow points drawn between consecutive osu! hit objects, ported from
//! `osu.Game.Rulesets.Osu/Objects/Drawables/Connections`.

use osb_runtime::animations::OsbEasing;
use osb_runtime::common::OsuPlayfield;
use osb_runtime::mapset::{HitObject, HitObjectKind};
use osb_runtime::math::Vec2;
use osb_runtime::storyboarding::OsbOrigin;

use super::Build;

/// Distance between follow-point sprites in osu! pixels.
const SPACING: i32 = 32;
/// Base preempt time used for the follow-point fade-in duration.
const PREEMPT: f64 = 800.0;
/// Minimum preempt time at AR 10 (matches `OsuHitObject.PREEMPT_MIN`).
const PREEMPT_MIN: f64 = 450.0;

fn stacked_position(object: &HitObject) -> Vec2 {
    object.position + object.stack_offset
}

fn stacked_end_position(object: &HitObject) -> Vec2 {
    let end = match &object.kind {
        HitObjectKind::Slider(path) => object.position + path.position_at(1.0),
        _ => object.position,
    };
    end + object.stack_offset
}

/// Appends follow points between qualifying pairs of consecutive hit objects.
pub(super) fn add_follow_points(ctx: &mut Build) -> usize {
    if !ctx.options.elements.follow_points {
        return 0;
    }
    let mut objects = ctx.beatmap.hit_objects.clone();
    if objects.len() < 2 {
        return 0;
    }
    objects.sort_by(|a, b| a.start_time.total_cmp(&b.start_time));
    let Some(source) = ctx.animation("followpoint", "-", true, true, None) else {
        return 0;
    };

    let final_scale = (ctx.radius / OsuPlayfield::OBJECT_RADIUS) * source.scale_adjust;
    let start_scale = final_scale * 1.5;
    let preempt = PREEMPT * (ctx.approach / PREEMPT_MIN).min(1.0);
    let time_fade_in = ctx.fade_in;

    let mut created = 0usize;
    for pair in objects.windows(2) {
        let start = &pair[0];
        let end = &pair[1];
        if end.new_combo
            || matches!(start.kind, HitObjectKind::Spinner)
            || matches!(end.kind, HitObjectKind::Spinner)
        {
            continue;
        }
        let start_position = stacked_end_position(start);
        let end_position = stacked_position(end);
        let distance_vector = end_position - start_position;
        let distance = distance_vector.length() as i32;
        let start_time = ctx.end(start);
        let duration = ctx.start(end) - start_time;
        let rotation = distance_vector.y.atan2(distance_vector.x);

        let mut distance_along = (SPACING as f64 * 1.5) as i32;
        while distance_along < distance - SPACING {
            let fraction = distance_along as f64 / distance as f64;
            let point_start_playfield = start_position + distance_vector * (fraction - 0.1);
            let point_end_playfield = start_position + distance_vector * fraction;
            let point_start = OsuPlayfield::playfield_to_storyboard(point_start_playfield);
            let point_end = OsuPlayfield::playfield_to_storyboard(point_end_playfield);

            let fade_out_time = start_time + fraction * duration;
            let fade_in_time = fade_out_time - preempt;

            let sprite = ctx.spawn(&source, point_start, OsbOrigin::Centre);
            sprite.initial_opacity = 0.0;
            sprite.initial_scale = Vec2::new(start_scale, start_scale);
            sprite.initial_rotation = rotation;
            sprite.fade(
                fade_in_time,
                fade_in_time + time_fade_in,
                0.0,
                1.0,
                OsbEasing::None,
            );
            sprite.scale(
                fade_in_time,
                fade_in_time + time_fade_in,
                start_scale,
                final_scale,
                OsbEasing::Out,
            );
            sprite.move_(
                fade_in_time,
                fade_in_time + time_fade_in,
                point_start,
                point_end,
                OsbEasing::Out,
            );
            sprite.fade(
                fade_out_time,
                fade_out_time + time_fade_in,
                1.0,
                0.0,
                OsbEasing::None,
            );
            created += 1;
            distance_along += SPACING;
        }
    }
    created
}
