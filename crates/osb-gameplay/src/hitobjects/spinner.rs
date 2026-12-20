use std::f64::consts::TAU;

use osb_runtime::animations::OsbEasing;
use osb_runtime::common::StoryboardField;
use osb_runtime::mapset::HitObject;
use osb_runtime::math::{Color4, Vec2};
use osb_runtime::storyboarding::{OsbOrigin, OsbSprite};

use super::{enabled, Build};

const SPRITE_SCALE: f64 = 0.625;
const FADE_OUT: f64 = 240.0;

pub(super) fn add_spinner(ctx: &mut Build, object: &HitObject) {
    let start = ctx.start(object);
    let end = ctx.end(object).max(start);
    let fade_in = ctx.fade_in;
    let center = StoryboardField::CENTRE;
    let duration = (end - start).max(0.0);
    let visible_start = start - fade_in;
    let has_background = ctx.skin.has_file("spinner-background");

    if has_background {
        add_old_style(ctx, start, end, duration, fade_in, visible_start, center);
    } else {
        add_new_style(ctx, start, end, duration, fade_in, visible_start, center);
    }
}

fn add_new_style(
    ctx: &mut Build,
    start: f64,
    end: f64,
    duration: f64,
    fade_in: f64,
    visible_start: f64,
    center: Vec2,
) {
    let toggles = ctx.options.elements;
    let spin = if duration > 0.0 {
        TAU * 2.0 * (duration / 1000.0)
    } else {
        0.0
    };
    let scale_for = |source: &crate::skin::SkinSprite| SPRITE_SCALE * source.scale_adjust;

    if enabled(&toggles, "spinner_circle") {
        if let Some(source) = ctx.source("spinner-glow") {
            let scale = scale_for(&source);
            let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
            sprite.additive = true;
            sprite.initial_color = Color4 {
                r: 3.0 / 255.0,
                g: 151.0 / 255.0,
                b: 1.0,
                a: 0.35,
            };
            fade_piece(
                sprite,
                scale,
                visible_start,
                fade_in,
                start,
                end,
                fade_out_alpha(0.35),
            );
        }
        if let Some(source) = ctx.source("spinner-bottom") {
            let scale = scale_for(&source);
            let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
            fade_piece(sprite, scale, visible_start, fade_in, start, end, 1.0);
            sprite.rotate(visible_start, end, 0.0, spin / 3.0, OsbEasing::None);
            for piece in ["spinner-top", "spinner-middle2"] {
                if let Some(source) = ctx.source(piece) {
                    let scale = scale_for(&source);
                    let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
                    fade_piece(sprite, scale, visible_start, fade_in, start, end, 1.0);
                    sprite.rotate(visible_start, end, 0.0, spin, OsbEasing::None);
                }
            }
            if let Some(source) = ctx.source("spinner-middle") {
                let scale = scale_for(&source);
                let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
                fade_piece(sprite, scale, visible_start, fade_in, start, end, 1.0);
                sprite.color(start, end, Color4::WHITE, Color4::RED, OsbEasing::None);
            }
        }
    }

    if enabled(&toggles, "spinner_metre") {
        if let Some(source) = ctx.source("spinner-approachcircle") {
            let scale = scale_for(&source) * 1.86;
            let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
            fade_piece(sprite, scale, visible_start, fade_in, start, end, 1.0);
            sprite.initial_scale = Vec2::new(scale, scale);
            sprite.scale(start, end, scale, scale * 0.06, OsbEasing::None);
        }
    }
}

fn add_old_style(
    ctx: &mut Build,
    start: f64,
    end: f64,
    duration: f64,
    fade_in: f64,
    visible_start: f64,
    center: Vec2,
) {
    let toggles = ctx.options.elements;
    let spin = if duration > 0.0 {
        TAU * 2.0 * (duration / 1000.0)
    } else {
        0.0
    };
    if enabled(&toggles, "spinner_background") {
        if let Some(source) = ctx.source("spinner-background") {
            let scale = SPRITE_SCALE * source.scale_adjust;
            let color = ctx
                .skin
                .config()
                .get_color("SpinnerBackground")
                .unwrap_or(Color4 {
                    r: 100.0 / 255.0,
                    g: 100.0 / 255.0,
                    b: 100.0 / 255.0,
                    a: 1.0,
                });
            let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
            sprite.initial_color = color;
            fade_piece(sprite, scale, visible_start, fade_in, start, end, 1.0);
        }
    }
    if enabled(&toggles, "spinner_circle") {
        if let Some(source) = ctx.source("spinner-circle") {
            let scale = SPRITE_SCALE * source.scale_adjust;
            let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
            fade_piece(sprite, scale, visible_start, fade_in, start, end, 1.0);
            sprite.rotate(visible_start, end, 0.0, spin, OsbEasing::None);
        }
    }
    if enabled(&toggles, "spinner_metre") {
        if let Some(source) = ctx.source("spinner-metre") {
            let scale = SPRITE_SCALE * source.scale_adjust;
            let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
            fade_piece(sprite, scale, visible_start, fade_in, start, end, 1.0);
        }
    }
    if enabled(&toggles, "spinner_circle") {
        if let Some(source) = ctx.source("spinner-approachcircle") {
            let scale = SPRITE_SCALE * source.scale_adjust * 1.86;
            let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
            fade_piece(sprite, scale, visible_start, fade_in, start, end, 1.0);
            sprite.scale(start, end, scale, scale * 0.06, OsbEasing::None);
        }
    }
}

fn fade_out_alpha(alpha: f64) -> f64 {
    alpha
}

fn fade_piece(
    sprite: &mut OsbSprite,
    scale: f64,
    visible_start: f64,
    fade_in: f64,
    start: f64,
    end: f64,
    peak_alpha: f64,
) {
    let _ = start;
    sprite.initial_scale = Vec2::new(scale, scale);
    if visible_start < end {
        sprite.fade(
            visible_start,
            visible_start + fade_in.max(1.0),
            0.0,
            peak_alpha,
            OsbEasing::None,
        );
        sprite.fade(end, end + FADE_OUT, peak_alpha, 0.0, OsbEasing::None);
    }
}
