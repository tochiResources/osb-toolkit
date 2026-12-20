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
    let approach = ctx.approach;
    let fade_in = ctx.fade_in;
    let radius = ctx.radius;
    let unit = radius / 64.0;
    let visible_start = start - approach;
    let prefix = match priority_prefix {
        Some(prefix) if ctx.skin.has_file(prefix) => prefix.to_string(),
        _ => "hitcircle".to_string(),
    };
    let mut created = false;

    if enabled(&ctx.options.elements, "hitcircle") {
        if let Some(source) = ctx.source(&prefix) {
            let scale = unit * source.scale_adjust;
            let sprite = ctx.spawn(&source, position, OsbOrigin::Centre);
            sprite.initial_color = color;
            configure_visible(sprite, scale, visible_start, fade_in, start, HIT_FADE);
            sprite.scale(start, start + HIT_FADE, scale, scale * 1.4, OsbEasing::Out);
            created = true;
        }
    }

    if enabled(&ctx.options.elements, "hitcircle_overlay") {
        let overlay = format!("{prefix}overlay");
        if let Some(source) = ctx.source(&overlay) {
            let scale = unit * source.scale_adjust;
            let sprite = ctx.spawn(&source, position, OsbOrigin::Centre);
            configure_visible(sprite, scale, visible_start, fade_in, start, HIT_FADE);
            sprite.scale(start, start + HIT_FADE, scale, scale * 1.4, OsbEasing::Out);
            created = true;
        }
    }

    if with_approach && enabled(&ctx.options.elements, "approach_circle") {
        if let Some(source) = ctx.source("approachcircle") {
            let scale = unit * source.scale_adjust;
            let sprite = ctx.spawn(&source, position, OsbOrigin::Centre);
            sprite.initial_color = color;
            let fade_duration = (fade_in * 2.0).min(approach);
            configure_visible(sprite, scale, visible_start, fade_duration, start, 50.0);
            sprite.initial_scale = Vec2::new(scale * 4.0, scale * 4.0);
            sprite.scale(visible_start, start, scale * 4.0, scale, OsbEasing::Out);
            created = true;
        }
    }

    if let Some(number) = combo_number {
        if enabled(&ctx.options.elements, "combo_numbers") {
            created |= add_combo_numbers(ctx, position, start, number, unit, visible_start);
        }
    }
    created
}

fn add_combo_numbers(
    ctx: &mut Build,
    position: Vec2,
    start: f64,
    number: usize,
    unit: f64,
    visible_start: f64,
) -> bool {
    let prefix = ctx.skin.config().hitcircle_prefix().to_string();
    let overlap = ctx.skin.config().hitcircle_overlap();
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
        .map(|source| source.logical_width * unit)
        .collect();
    let gap = -overlap * unit;
    let total: f64 = widths.iter().sum::<f64>() + gap * (digits.len().saturating_sub(1)) as f64;
    let mut x = position.x - total * 0.5;
    let fade_in = ctx.fade_in;
    for (source, width) in sources.iter().zip(widths.iter()) {
        let scale = unit * source.scale_adjust;
        let digit_position = Vec2::new(x + width * 0.5, position.y);
        let sprite = ctx.spawn(source, digit_position, OsbOrigin::Centre);
        configure_visible(sprite, scale, visible_start, fade_in, start, HIT_FADE);
        x += width + gap;
    }
    true
}

#[allow(dead_code)]
fn _assert_sprite(_: &OsbSprite) {}
