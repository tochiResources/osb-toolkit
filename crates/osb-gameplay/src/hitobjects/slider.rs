use osb_runtime::animations::OsbEasing;
use osb_runtime::common::OsuPlayfield;
use osb_runtime::curve::{CurveType, SliderPath};
use osb_runtime::mapset::{HitObject, HitObjectKind};
use osb_runtime::math::{Color4, Vec2};
use osb_runtime::storyboarding::{OsbOrigin, OsbSprite};

use super::circle::add_hitcircle_parts;
use super::{enabled, Build};

const HIT_FADE: f64 = 240.0;

pub(super) fn add_slider(ctx: &mut Build, object: &HitObject) {
    let HitObjectKind::Slider(raw_path) = &object.kind else {
        return;
    };
    let start = ctx.start(object);
    let end = ctx.end(object).max(start);
    let approach = ctx.approach;
    let fade_in = ctx.fade_in;
    let radius = ctx.radius;
    let unit = radius / 64.0;
    let duration = (end - start).max(0.0);
    let repeats = object.repeats.max(1);
    let span_duration = if repeats > 0 {
        duration / repeats as f64
    } else {
        0.0
    };
    let path = effective_path(object, raw_path);
    let sampled = path.sampled();
    let stack_offset = object.stack_offset;
    let to_screen = |point: Vec2| OsuPlayfield::playfield_to_storyboard(point + stack_offset);
    let head = ctx.position(object);
    let combo = (object.combo_index > 0).then_some(object.combo_index);
    let color = object.color;

    // Slider body (drawn below the head and ball).
    if enabled(&ctx.options.elements, "slider_body") && sampled.len() >= 2 {
        let hidden = ctx.options.mods.hidden();
        add_body(
            ctx, sampled, &to_screen, color, radius, start, end, approach, fade_in, hidden,
        );
    }

    let traceable = ctx.options.mods.traceable();

    // Slider follow circle and ball follow the path through every repeat.
    if enabled(&ctx.options.elements, "slider_follow_circle") && !traceable {
        if let Some(source) = ctx.animation("sliderfollowcircle", "-", true, true, None) {
            let path_points: Vec<Vec2> = sampled.iter().map(|point| to_screen(*point)).collect();
            let scale = unit * source.scale_adjust * 1.5;
            let sprite = ctx.spawn(&source, head, OsbOrigin::Centre);
            sprite.initial_color = Color4 {
                a: color.a * 0.65,
                ..color
            };
            sprite.fade(
                start - approach,
                start - approach + fade_in,
                0.0,
                1.0,
                OsbEasing::None,
            );
            sprite.fade(end, end + HIT_FADE, 1.0, 0.0, OsbEasing::None);
            sprite.initial_scale = Vec2::new(scale, scale);
            animate_along_path(sprite, &path_points, start, duration, repeats);
        }
    }
    if enabled(&ctx.options.elements, "slider_ball") && !traceable {
        if let Some(source) = ctx.animation("sliderb", "", true, false, None) {
            let path_points: Vec<Vec2> = sampled.iter().map(|point| to_screen(*point)).collect();
            let scale = unit * source.scale_adjust;
            let tint = ctx.skin.config().slider_ball_tint();
            let sprite = ctx.spawn(&source, head, OsbOrigin::Centre);
            sprite.initial_scale = Vec2::new(scale, scale);
            sprite.fade(start - 0.01, start, 0.0, 1.0, OsbEasing::None);
            sprite.fade(end, end + HIT_FADE, 1.0, 0.0, OsbEasing::None);
            if tint {
                sprite.initial_color = color;
            }
            animate_along_path(sprite, &path_points, start, duration, repeats);
        }
    }

    if enabled(&ctx.options.elements, "slider_ticks") && !traceable {
        add_ticks(
            ctx,
            object,
            &path,
            start,
            duration,
            repeats,
            span_duration,
            unit,
        );
    }

    if enabled(&ctx.options.elements, "slider_reverse_arrow") && repeats > 1 && !traceable {
        add_reverse_arrows(
            ctx,
            object,
            &path,
            &to_screen,
            start,
            end,
            span_duration,
            repeats,
            unit,
            approach,
            fade_in,
        );
    }

    // Slider head hit circle with approach circle and combo number.
    add_hitcircle_parts(
        ctx,
        head,
        color,
        start,
        Some("sliderstartcircle"),
        combo,
        true,
    );

    // Slider tail hit circle (top layer, no number).
    let tail = to_screen(path.position_at(1.0));
    add_hitcircle_parts(ctx, tail, color, end, Some("sliderendcircle"), None, false);
}

fn effective_path(object: &HitObject, path: &SliderPath) -> SliderPath {
    let mut points = path.control_points.clone();
    let has_start = points
        .first()
        .map(|point| point.distance(object.position) < 0.01)
        .unwrap_or(false);
    if !has_start {
        points.insert(0, object.position);
    }
    SliderPath::new(points, path.curve_type, path.expected_distance)
}

#[allow(clippy::too_many_arguments)]
fn add_body(
    ctx: &mut Build,
    sampled: &[Vec2],
    to_screen: &impl Fn(Vec2) -> Vec2,
    color: Color4,
    radius: f64,
    start: f64,
    end: f64,
    approach: f64,
    fade_in: f64,
    hidden: bool,
) {
    let visible_start = start - approach;
    let thickness = radius * 1.85;
    let track = Color4 {
        a: color.a * 0.7,
        ..color
    };
    let border = ctx
        .skin
        .config()
        .get_color("SliderBorder")
        .unwrap_or(Color4::WHITE);
    let key = ctx.white_pixel();
    let layer = ctx.layer();
    for pair in sampled.windows(2) {
        let a = to_screen(pair[0]);
        let b = to_screen(pair[1]);
        let delta = b - a;
        let length = delta.length();
        if length < 0.01 {
            continue;
        }
        let midpoint = Vec2::new((a.x + b.x) * 0.5, (a.y + b.y) * 0.5);
        let rotation = delta.y.atan2(delta.x);
        for (texture, width, tint) in [(key, thickness + 2.0, border), (key, thickness, track)] {
            let sprite =
                ctx.storyboard
                    .layer(layer)
                    .create_sprite_at(texture, OsbOrigin::Centre, midpoint);
            sprite.initial_scale = Vec2::new(length + 1.0, width);
            sprite.initial_rotation = rotation;
            sprite.initial_color = tint;
            sprite.fade(
                visible_start,
                visible_start + fade_in,
                0.0,
                1.0,
                OsbEasing::None,
            );
            if hidden {
                let fade_start = visible_start + fade_in;
                sprite.fade(
                    fade_start,
                    fade_start + (approach * 0.3).max(1.0),
                    1.0,
                    0.0,
                    OsbEasing::None,
                );
            } else {
                sprite.fade(end, end + HIT_FADE, 1.0, 0.0, OsbEasing::None);
            }
        }
    }
}

fn animate_along_path(
    sprite: &mut OsbSprite,
    points: &[Vec2],
    start: f64,
    duration: f64,
    repeats: u32,
) {
    if points.len() < 2 || duration <= 0.0 || repeats == 0 {
        return;
    }
    let repeats = repeats as usize;
    let segments = (points.len() - 1) * repeats;
    if segments == 0 {
        return;
    }
    let step = duration / segments as f64;
    let mut time = start;
    let mut index = 0usize;
    for span in 0..repeats {
        let forward = span % 2 == 0;
        for step_index in 0..points.len() - 1 {
            let (from, to) = if forward {
                (points[step_index], points[step_index + 1])
            } else {
                (
                    points[points.len() - 1 - step_index],
                    points[points.len() - 2 - step_index],
                )
            };
            let next = time + step;
            sprite.move_(time, next, from, to, OsbEasing::None);
            time = next;
            index += 1;
        }
    }
    let _ = index;
}

#[allow(clippy::too_many_arguments)]
fn add_ticks(
    ctx: &mut Build,
    object: &HitObject,
    path: &SliderPath,
    start: f64,
    duration: f64,
    repeats: u32,
    span_duration: f64,
    unit: f64,
) {
    if duration <= 0.0 || span_duration <= 0.0 {
        return;
    }
    let Some(source) = ctx.source("sliderscorepoint") else {
        return;
    };
    let timing = ctx
        .beatmap
        .timing_point_at(object.start_time)
        .map(|point| point.beat_duration)
        .unwrap_or(500.0);
    let tick_rate = ctx.beatmap.slider_tick_rate.max(1e-6);
    let interval = timing / tick_rate;
    if interval <= 0.0 {
        return;
    }
    let scale = unit * source.scale_adjust * 0.5;
    let stack_offset = object.stack_offset;
    for span in 0..repeats {
        let span_start = start + span as f64 * span_duration;
        let mut tick = 1usize;
        while tick < 512 {
            let time = span_start + tick as f64 * interval;
            if time >= span_start + span_duration - 1.0 {
                break;
            }
            let progress = ((time - span_start) / span_duration).clamp(0.0, 1.0);
            let path_progress = if span % 2 == 0 {
                progress
            } else {
                1.0 - progress
            };
            let position = OsuPlayfield::playfield_to_storyboard(
                path.position_at(path_progress) + stack_offset,
            );
            let sprite = ctx.spawn(&source, position, OsbOrigin::Centre);
            sprite.initial_scale = Vec2::new(scale, scale);
            sprite.initial_color = object.color;
            sprite.fade(time - 100.0, time, 0.0, 1.0, OsbEasing::None);
            sprite.fade(time, time + 150.0, 1.0, 0.0, OsbEasing::None);
            tick += 1;
        }
    }
}

#[allow(clippy::too_many_arguments)]
fn add_reverse_arrows(
    ctx: &mut Build,
    object: &HitObject,
    path: &SliderPath,
    to_screen: &impl Fn(Vec2) -> Vec2,
    start: f64,
    end: f64,
    span_duration: f64,
    repeats: u32,
    unit: f64,
    approach: f64,
    fade_in: f64,
) {
    let Some(source) = ctx.source("reversearrow") else {
        return;
    };
    let _ = end;
    for repeat_index in 0..repeats.saturating_sub(1) {
        let time = start + (repeat_index + 1) as f64 * span_duration;
        let progress = if repeat_index % 2 == 0 { 1.0 } else { 0.0 };
        let position = to_screen(path.position_at(progress));
        let scale = unit * source.scale_adjust;
        let sprite = ctx.spawn(&source, position, OsbOrigin::Centre);
        sprite.initial_color = object.color;
        sprite.initial_scale = Vec2::new(scale, scale);
        let visible_start = start - approach;
        sprite.fade(
            visible_start,
            visible_start + fade_in.max(1.0),
            0.0,
            1.0,
            OsbEasing::None,
        );
        let anim = span_duration.clamp(1.0, 300.0);
        sprite.fade(time, time + anim, 1.0, 0.0, OsbEasing::Out);
        sprite.scale(time, time + anim, scale, scale * 1.5, OsbEasing::Out);
    }
}

#[allow(dead_code)]
fn _curve_type(_: CurveType) {}
