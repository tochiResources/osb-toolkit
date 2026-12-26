use osb_runtime::animations::OsbEasing;
use osb_runtime::mapset::HitObject;
use osb_runtime::math::{Color4, Vec2};
use osb_runtime::storyboarding::{OsbOrigin, OsbSprite};

use super::{configure_visible, enabled, Build};

const HIT_FADE: f64 = 240.0;

pub(super) fn add_circle(ctx: &mut Build, object: &HitObject) {
    let position = ctx.position(object);
    let start = ctx.start(object);
    let color = object.color;
    let combo = (object.combo_index > 0).then_some(object.combo_index);
    add_hitcircle_parts(ctx, position, color, start, None, combo, true);
}

#[derive(Debug, Clone, Copy)]
pub(super) struct CircleTiming {
    /// Time the piece starts fading in (osu! lifetime start).
    pub visible_start: f64,
    /// Fade-in duration in milliseconds.
    pub fade_in: f64,
    /// Time the piece is hit (starts fading and scaling out).
    pub hit_time: f64,
    /// Duration of the hit fade/scale animation.
    pub fade_out_duration: f64,
    /// Scale multiplier applied during the hit animation.
    pub hit_scale: f64,
    /// Easing used for the hit fade/scale animation.
    pub hit_easing: OsbEasing,
}

impl CircleTiming {
    fn hit_circle(start: f64, visible_start: f64, fade_in: f64) -> Self {
        CircleTiming {
            visible_start,
            fade_in,
            hit_time: start,
            fade_out_duration: HIT_FADE,
            hit_scale: 1.4,
            hit_easing: OsbEasing::None,
        }
    }
}

#[allow(clippy::too_many_arguments)]
pub(super) fn add_hitcircle_parts(
    ctx: &mut Build,
    position: Vec2,
    color: Color4,
    start: f64,
    priority_prefix: Option<&str>,
    combo_number: Option<usize>,
    with_approach: bool,
) -> bool {
    let timing = CircleTiming::hit_circle(start, start - ctx.approach, ctx.fade_in);
    add_circle_parts(
        ctx,
        position,
        color,
        priority_prefix,
        combo_number,
        timing,
        with_approach,
    )
}

/// Draws a legacy `LegacyMainCirclePiece`: the tinted circle texture, the
/// optional white overlay and the optional combo number.
#[allow(clippy::too_many_arguments)]
pub(super) fn add_circle_parts(
    ctx: &mut Build,
    position: Vec2,
    color: Color4,
    priority_prefix: Option<&str>,
    combo_number: Option<usize>,
    timing: CircleTiming,
    with_approach: bool,
) -> bool {
    let unit = ctx.radius / 64.0;
    let prefix = match priority_prefix {
        Some(prefix) if ctx.skin.has_file(prefix) => prefix.to_string(),
        _ => "hitcircle".to_string(),
    };
    let mut created = false;
    let traceable = ctx.options.mods.traceable();
    let hidden = ctx.options.mods.hidden();
    let spin_in = ctx.options.mods.spin_in();
    let start_scale = ctx.object_start_scale();
    let approach_different = ctx.options.mods.approach_different();
    let overlay_above_number = ctx.skin.config().hitcircle_overlay_above_number();
    let approach = ctx.approach;

    if enabled(&ctx.options.elements, "hitcircle") && !traceable {
        if let Some(source) = ctx.source(&prefix) {
            let scale = unit * source.scale_adjust;
            let sprite = ctx.spawn(&source, position, OsbOrigin::Centre);
            sprite.initial_color = color;
            configure_circle_sprite(
                sprite,
                scale,
                timing,
                approach,
                hidden,
                spin_in,
                start_scale,
            );
            created = true;
        }
    }

    let draw_overlay = |ctx: &mut Build, created: &mut bool| {
        if enabled(&ctx.options.elements, "hitcircle_overlay") && !traceable {
            let overlay = format!("{prefix}overlay");
            if let Some(source) = ctx.animation(&overlay, "-", true, false, Some(500.0)) {
                let scale = unit * source.scale_adjust;
                let sprite = ctx.spawn(&source, position, OsbOrigin::Centre);
                configure_circle_sprite(
                    sprite,
                    scale,
                    timing,
                    approach,
                    hidden,
                    spin_in,
                    start_scale,
                );
                *created = true;
            }
        }
    };

    if !overlay_above_number {
        draw_overlay(ctx, &mut created);
    }

    if let Some(number) = combo_number {
        if enabled(&ctx.options.elements, "combo_numbers") && !traceable {
            created |= add_combo_numbers(ctx, position, number, unit, timing);
        }
    }

    if overlay_above_number {
        draw_overlay(ctx, &mut created);
    }

    if with_approach && ctx.approach_visible() && enabled(&ctx.options.elements, "approach_circle")
    {
        if let Some(source) = ctx.source("approachcircle") {
            let approach = ctx.approach;
            let fade_in = ctx.fade_in;
            let start = timing.hit_time;
            let visible_start = start - approach;
            let scale = unit * source.scale_adjust;
            let index = ctx.storyboard.layer(ctx.layer()).len();
            ctx.approach_sprites.push(index);
            let sprite = ctx.spawn(&source, position, OsbOrigin::Centre);
            sprite.initial_color = color;
            // DrawableHitCircle.UpdateInitialTransforms:
            // ApproachCircle.FadeIn(min(TimeFadeIn * 2, TimePreempt));
            // ApproachCircle.ScaleTo(1f, TimePreempt);  (linear unless Approach Different)
            let fade_duration = (fade_in * 2.0).min(approach);
            let start_scale = 4.0;
            configure_visible(sprite, scale, visible_start, fade_duration, start, 50.0);
            sprite.initial_scale = Vec2::new(scale * start_scale, scale * start_scale);
            let easing = if approach_different {
                OsbEasing::InBack
            } else {
                OsbEasing::None
            };
            sprite.scale(visible_start, start, scale * start_scale, scale, easing);
            created = true;
        }
    }
    created
}

/// Configures a hit-circle sprite with the active visibility/scale/rotation
/// mods (Hidden, Grow/Deflate, Spin In) and its hit-state transforms.
pub(super) fn configure_circle_sprite(
    sprite: &mut OsbSprite,
    scale: f64,
    timing: CircleTiming,
    approach: f64,
    hidden: bool,
    spin_in: bool,
    start_scale: Option<f64>,
) {
    let start = timing.hit_time;
    let visible_start = timing.visible_start;
    let fade_in = timing.fade_in;
    if spin_in {
        sprite.initial_opacity = 1.0;
        sprite.initial_scale = Vec2::new(scale * 2.0, 0.0);
        sprite.scale(
            visible_start,
            start,
            scale * 2.0,
            scale,
            OsbEasing::InOutSine,
        );
        sprite.initial_rotation = 360.0;
        sprite.rotate(visible_start, start, 360.0, 0.0, OsbEasing::InOutSine);
        sprite.fade(
            start,
            start + timing.fade_out_duration,
            1.0,
            0.0,
            timing.hit_easing,
        );
        sprite.scale(
            start,
            start + timing.fade_out_duration,
            scale,
            scale * timing.hit_scale,
            OsbEasing::Out,
        );
    } else if hidden {
        sprite.initial_scale = Vec2::new(scale, scale);
        sprite.fade(
            visible_start,
            visible_start + fade_in.max(1.0),
            0.0,
            1.0,
            OsbEasing::None,
        );
        let fade_start = visible_start + fade_in;
        let duration = (approach * 0.3).max(1.0);
        sprite.fade(fade_start, fade_start + duration, 1.0, 0.0, OsbEasing::None);
    } else if let Some(start_scale) = start_scale {
        let from = scale * start_scale;
        sprite.initial_scale = Vec2::new(from, from);
        sprite.fade(
            visible_start,
            visible_start + fade_in.max(1.0),
            0.0,
            1.0,
            OsbEasing::None,
        );
        sprite.scale(visible_start, start, from, scale, OsbEasing::OutSine);
        sprite.fade(
            start,
            start + timing.fade_out_duration,
            1.0,
            0.0,
            timing.hit_easing,
        );
        sprite.scale(
            start,
            start + timing.fade_out_duration,
            scale,
            scale * timing.hit_scale,
            OsbEasing::Out,
        );
    } else {
        configure_visible(
            sprite,
            scale,
            visible_start,
            fade_in,
            start,
            timing.fade_out_duration,
        );
        sprite.scale(
            start,
            start + timing.fade_out_duration,
            scale,
            scale * timing.hit_scale,
            OsbEasing::Out,
        );
    }
}

fn add_combo_numbers(
    ctx: &mut Build,
    position: Vec2,
    number: usize,
    unit: f64,
    timing: CircleTiming,
) -> bool {
    let prefix = ctx.skin.config().hitcircle_prefix().to_string();
    let overlap = ctx.skin.config().hitcircle_overlap();
    // LegacySpriteText applies a blanket 0.8 scale to hit-circle number
    // glyphs (see OsuLegacySkinTransformer / LegacyMainCirclePiece).
    const FONT_SCALE: f64 = 0.8;
    let number_unit = unit * FONT_SCALE;
    let digits: Vec<u32> = number
        .to_string()
        .chars()
        .filter_map(|character| character.to_digit(10))
        .collect();
    if digits.is_empty() {
        return false;
    }
    let mut sources = Vec::new();
    for digit in &digits {
        let component = format!("{prefix}-{digit}");
        let Some(source) = ctx.source(&component) else {
            return false;
        };
        sources.push(source);
    }
    let widths: Vec<f64> = sources
        .iter()
        .map(|source| source.logical_width * number_unit)
        .collect();
    let gap = -overlap * number_unit;
    let total: f64 = widths.iter().sum::<f64>() + gap * (digits.len().saturating_sub(1)) as f64;
    let mut x = position.x - total * 0.5;
    let legacy_version = ctx.skin.config().version;
    let fade_out = if legacy_version >= 2.0 {
        timing.fade_out_duration / 4.0
    } else {
        timing.fade_out_duration
    };
    for (source, width) in sources.iter().zip(widths.iter()) {
        let scale = number_unit * source.scale_adjust;
        let digit_position = Vec2::new(x + width * 0.5, position.y);
        let sprite = ctx.spawn(source, digit_position, OsbOrigin::Centre);
        configure_visible(
            sprite,
            scale,
            timing.visible_start,
            timing.fade_in,
            timing.hit_time,
            fade_out,
        );
        if legacy_version < 2.0 {
            sprite.scale(
                timing.hit_time,
                timing.hit_time + timing.fade_out_duration,
                scale,
                scale * timing.hit_scale,
                OsbEasing::Out,
            );
        }
        x += width + gap;
    }
    true
}
