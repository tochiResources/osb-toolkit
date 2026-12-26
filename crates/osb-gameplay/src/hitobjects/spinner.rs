use std::f64::consts::TAU;

use osb_runtime::animations::OsbEasing;
use osb_runtime::mapset::{Beatmap, HitObject};
use osb_runtime::math::{Color4, Vec2};
use osb_runtime::storyboarding::{OsbOrigin, OsbSprite};

use super::{enabled, Build};

/// `LegacySpinner.SPRITE_SCALE`.
const SPRITE_SCALE: f64 = 0.625;
const FADE_OUT: f64 = 240.0;
/// Autoplay/autopilot cursor angular speed from `OsuAutoGenerator` (1/20
/// radians per millisecond), matching osu!'s cursor replay generator.
const SPIN_RADIANS_PER_MS: f64 = 0.05;
/// `LegacySpinner.SPINNER_TOP_OFFSET = 45 - 16`.
const SPINNER_TOP_OFFSET: f64 = 29.0;
/// Legacy 640x480 window-space centre in storyboard coordinates.
const LEGACY_WINDOW_CENTRE: Vec2 = Vec2::new(320.0, 248.0);

struct SpinnerDynamics {
    cap_ms: f64,
    spin_degrees: f64,
}

impl SpinnerDynamics {
    fn new(beatmap: &Beatmap, start: f64, end: f64) -> Self {
        let duration = (end - start).max(0.0);
        let seconds = duration / 1000.0;
        let minimum_rotations_per_second =
            0.6 * Beatmap::difficulty_range(beatmap.overall_difficulty, 3.0, 5.0, 7.5);
        let spins_required = (seconds * minimum_rotations_per_second) as i32;
        if spins_required <= 0 {
            return SpinnerDynamics {
                cap_ms: 0.0,
                spin_degrees: 0.0,
            };
        }
        let cap_ms = spins_required as f64 * TAU / SPIN_RADIANS_PER_MS;
        let spin_degrees = duration * SPIN_RADIANS_PER_MS * (180.0 / std::f64::consts::PI);
        let _ = duration;
        SpinnerDynamics {
            cap_ms: cap_ms.min(duration),
            spin_degrees,
        }
    }

    fn progress_at(&self, start: f64, time: f64) -> f64 {
        if self.cap_ms <= 0.0 {
            1.0
        } else {
            ((time - start) / self.cap_ms).clamp(0.0, 1.0)
        }
    }
}

pub(super) fn add_spinner(ctx: &mut Build, object: &HitObject) {
    let start = ctx.start(object);
    let end = ctx.end(object).max(start);
    let fade_in = ctx.fade_in;
    let duration = (end - start).max(0.0);
    let center = ctx.position(object);
    let dynamics = SpinnerDynamics::new(ctx.beatmap, start, end);
    let has_background = ctx.skin.has_file("spinner-background");

    if has_background {
        add_old_style(ctx, start, end, duration, fade_in, center, &dynamics);
    } else {
        add_new_style(ctx, start, end, duration, fade_in, center, &dynamics);
    }
}

/// Applies the legacy spinner container fade: hidden until `start - fade_in`,
/// fades in to opaque at `start`, then fades out over 240ms after `end`.
fn container_fade(sprite: &mut OsbSprite, end: f64, fade_in_start: f64, fade_in_duration: f64) {
    sprite.fade(
        fade_in_start,
        fade_in_start + fade_in_duration.max(0.001),
        0.0,
        1.0,
        OsbEasing::None,
    );
    sprite.fade(end, end + FADE_OUT, 1.0, 0.0, OsbEasing::None);
}

fn scale_for(source: &crate::skin::SkinSprite, multiplier: f64) -> f64 {
    SPRITE_SCALE * multiplier * source.scale_adjust
}

fn add_new_style(
    ctx: &mut Build,
    start: f64,
    end: f64,
    duration: f64,
    fade_in: f64,
    center: Vec2,
    dynamics: &SpinnerDynamics,
) {
    let toggles = ctx.options.elements;
    let fade_start = start - fade_in;
    let cap = dynamics.cap_ms;
    let progress_start = dynamics.progress_at(start, start);

    let apply_progress_scale = |sprite: &mut OsbSprite, base: f64| {
        // scaleContainer.Scale = SPRITE_SCALE * (0.8 + Out(progress) * 0.2)
        if cap > 0.0 {
            let from = base * (0.8 + 0.2 * progress_start);
            sprite.initial_scale = Vec2::new(from, from);
            let to = base;
            sprite.scale(start, start + cap, from, to, OsbEasing::Out);
        } else {
            sprite.initial_scale = Vec2::new(base, base);
        }
    };

    if enabled(&toggles, "spinner_circle") {
        if let Some(source) = ctx.source("spinner-glow") {
            let base = scale_for(&source, 1.0);
            let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
            sprite.additive = true;
            let glow = Color4 {
                r: 3.0 / 255.0,
                g: 151.0 / 255.0,
                b: 1.0,
                a: 1.0,
            };
            if cap > 0.0 {
                let from = Color4 {
                    a: progress_start,
                    ..glow
                };
                sprite.initial_color = from;
                sprite.color(start, start + cap, from, glow, OsbEasing::None);
            } else {
                sprite.initial_color = glow;
            }
            apply_progress_scale(sprite, base);
            container_fade(sprite, end, fade_start, fade_in);
        }
        for (component, rotation_divisor) in [
            ("spinner-bottom", 3.0),
            ("spinner-top", 1.0),
            ("spinner-middle", 0.0),
            ("spinner-middle2", 1.0),
        ] {
            let Some(source) = ctx.source(component) else {
                continue;
            };
            let base = scale_for(&source, 1.0);
            let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
            if component == "spinner-middle" {
                // fixedMiddle: white at preempt, then fades to red over duration.
                sprite.initial_color = Color4::WHITE;
                sprite.color(
                    start,
                    end.max(start + 0.001),
                    Color4::WHITE,
                    Color4::RED,
                    OsbEasing::None,
                );
            }
            if rotation_divisor > 0.0 && duration > 0.0 {
                let spin = dynamics.spin_degrees / rotation_divisor;
                sprite.initial_rotation = 0.0;
                sprite.rotate(start, end.max(start + 0.001), 0.0, spin, OsbEasing::None);
            }
            apply_progress_scale(sprite, base);
            container_fade(sprite, end, fade_start, fade_in);
        }
    }

    if enabled(&toggles, "spinner_metre") {
        if let Some(source) = ctx.source("spinner-approachcircle") {
            let initial = scale_for(&source, 1.86);
            let target = scale_for(&source, 0.1);
            let approach_color = ctx
                .skin
                .config()
                .get_color("SpinnerApproachCircle")
                .unwrap_or(Color4::WHITE);
            let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
            sprite.initial_color = approach_color;
            sprite.initial_scale = Vec2::new(initial, initial);
            sprite.scale(
                start,
                end.max(start + 0.001),
                initial,
                target,
                OsbEasing::None,
            );
            container_fade(sprite, end, fade_start, fade_in);
        }
    }
}

fn add_old_style(
    ctx: &mut Build,
    start: f64,
    end: f64,
    duration: f64,
    fade_in: f64,
    center: Vec2,
    dynamics: &SpinnerDynamics,
) {
    let toggles = ctx.options.elements;
    // LegacyOldStyleSpinner fades in over TimeFadeIn / 2.
    let old_fade_in = fade_in / 2.0;
    let fade_start = start - old_fade_in;
    let window_origin = Vec2::new(
        center.x - LEGACY_WINDOW_CENTRE.x,
        center.y - LEGACY_WINDOW_CENTRE.y,
    );
    if enabled(&toggles, "spinner_background") {
        if let Some(source) = ctx.source("spinner-background") {
            let scale = scale_for(&source, 1.0);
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
            sprite.initial_scale = Vec2::new(scale, scale);
            container_fade(sprite, end, fade_start, old_fade_in);
        }
    }
    if enabled(&toggles, "spinner_circle") {
        if let Some(source) = ctx.source("spinner-circle") {
            let scale = scale_for(&source, 1.0);
            let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
            sprite.initial_scale = Vec2::new(scale, scale);
            if duration > 0.0 {
                sprite.initial_rotation = 0.0;
                sprite.rotate(start, end, 0.0, dynamics.spin_degrees, OsbEasing::None);
            }
            container_fade(sprite, end, fade_start, old_fade_in);
        }
    }
    if enabled(&toggles, "spinner_metre") {
        if let Some(source) = ctx.source("spinner-metre") {
            let scale = scale_for(&source, 1.0);
            let origin = Vec2::new(window_origin.x, window_origin.y + SPINNER_TOP_OFFSET);
            let sprite = ctx.spawn(&source, origin, OsbOrigin::TopLeft);
            sprite.initial_scale = Vec2::new(scale, scale * 0.001);
            sprite.scale(
                start,
                end.max(start + 0.001),
                scale * 0.001,
                scale,
                OsbEasing::None,
            );
            container_fade(sprite, end, fade_start, old_fade_in);
        }
    }
    if enabled(&toggles, "spinner_circle") {
        if let Some(source) = ctx.source("spinner-approachcircle") {
            let initial = scale_for(&source, 1.86);
            let target = scale_for(&source, 0.1);
            let approach_color = ctx
                .skin
                .config()
                .get_color("SpinnerApproachCircle")
                .unwrap_or(Color4::WHITE);
            let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
            sprite.initial_color = approach_color;
            sprite.initial_scale = Vec2::new(initial, initial);
            sprite.scale(
                start,
                end.max(start + 0.001),
                initial,
                target,
                OsbEasing::None,
            );
            container_fade(sprite, end, fade_start, old_fade_in);
        }
    }
    // Base LegacySpinner "spinner-spin" overlay (present in some old skins).
    if let Some(source) = ctx.source("spinner-spin") {
        let scale = scale_for(&source, 1.0);
        let sprite = ctx.spawn(&source, center, OsbOrigin::Centre);
        sprite.initial_scale = Vec2::new(scale, scale);
        sprite.initial_opacity = 0.0;
        let spin_fade_in = (fade_in / 2.0).max(0.001);
        let spin_fade_out = 400.0_f64.min(duration).max(0.001);
        sprite.fade(start - spin_fade_in, start, 0.0, 1.0, OsbEasing::None);
        sprite.fade(end - spin_fade_out, end, 1.0, 0.0, OsbEasing::None);
    }
}
