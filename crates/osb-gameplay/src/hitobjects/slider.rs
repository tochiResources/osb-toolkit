use osb_runtime::animations::OsbEasing;
use osb_runtime::assets::Texture;
use osb_runtime::common::OsuPlayfield;
use osb_runtime::curve::SliderPath;
use osb_runtime::mapset::{HitObject, HitObjectKind};
use osb_runtime::math::{Color4, Vec2};
use osb_runtime::storyboarding::{OsbOrigin, OsbSprite};

use super::circle::{add_circle_parts, add_hitcircle_parts, CircleTiming};
use super::{enabled, Build};

const HIT_FADE: f64 = 240.0;
/// `OsuLegacySkinTransformer.LEGACY_CIRCLE_RADIUS / OsuHitObject.OBJECT_RADIUS`.
const LEGACY_CIRCLE_RADIUS: f64 = 59.0;
/// `DrawableSliderPath.BORDER_PORTION`.
const BORDER_PORTION: f64 = 0.128;
/// `LegacyDrawableSliderPath`: legacy border is 0.77 of the base border portion.
const LEGACY_BORDER_MULTIPLIER: f64 = 0.77;
/// Texels per storyboard unit when rasterizing a slider body. osu! renders the
/// body as a signed-distance path (union of round-capped line segments), so the
/// body is rasterized once per slider into disjoint chunk textures instead of
/// overlapping translucent quads.
const BODY_DENSITY: f64 = 2.0;
const BODY_MAX_TEXTURE_DIM: f64 = 4096.0;
const BODY_MAX_PIXELS: f64 = 4_000_000.0;
/// Longest path section (in storyboard units) covered by one snaking chunk.
const BODY_CHUNK_LENGTH: f64 = 18.0;
const BODY_MAX_CHUNKS: usize = 48;
const BODY_SAMPLE_STEP: f64 = 2.0;
const BODY_MAX_SEGMENTS: usize = 1024;

pub(super) fn add_slider(ctx: &mut Build, object: &HitObject) {
    let HitObjectKind::Slider(raw_path) = &object.kind else {
        return;
    };
    let start = ctx.start(object);
    let end = ctx.end(object).max(start);
    let approach = ctx.approach;
    let fade_in = ctx.fade_in;
    let radius = ctx.radius;
    let unit = radius / OsuPlayfield::OBJECT_RADIUS;
    let duration = (end - start).max(0.0);
    let span_count = object.repeats.max(1) as usize;
    let span_duration = duration / span_count as f64;
    let path = raw_path;
    let sampled = path.sampled();
    let stack_offset = object.stack_offset;
    let position = object.position;
    let to_screen =
        |point: Vec2| OsuPlayfield::playfield_to_storyboard(position + point + stack_offset);
    let uniform_points: Vec<Vec2> = (0..=64)
        .map(|index| to_screen(path.position_at(index as f64 / 64.0)))
        .collect();
    let head = ctx.position(object);
    let combo = (object.combo_index > 0).then_some(object.combo_index);
    let color = object.color;
    let traceable = ctx.options.mods.traceable();
    let snaking_in = true;
    let snaking_out = true;
    let visible_start = start - approach;
    let snake_in_duration = approach / 3.0;
    let final_span_index = span_count - 1;

    // 1. Slider body (drawn below every other slider piece).
    if enabled(&ctx.options.elements, "slider_body") && sampled.len() >= 2 {
        let hidden = ctx.options.mods.hidden();
        add_body(
            ctx,
            to_screen,
            path,
            color,
            radius,
            start,
            end,
            visible_start,
            snake_in_duration,
            fade_in,
            span_count,
            span_duration,
            snaking_in,
            snaking_out,
            hidden,
            traceable,
        );
    }

    // 2. Slider tail circle: proxied under ticks and repeats in
    //    `DrawableSlider` because legacy skins rely on that layering.
    let tail_progress = if final_span_index.is_multiple_of(2) {
        1.0
    } else {
        0.0
    };
    let tail_position = to_screen(path.position_at(tail_progress));
    let tail_timing = if span_count == 1 {
        let delay = if snaking_in { snake_in_duration } else { 0.0 };
        CircleTiming {
            visible_start: visible_start + delay,
            fade_in,
            hit_time: end,
            fade_out_duration: HIT_FADE,
            hit_scale: 1.4,
            hit_easing: OsbEasing::None,
        }
    } else {
        CircleTiming {
            visible_start: end - 2.0 * span_duration,
            fade_in: 0.0,
            hit_time: end,
            fade_out_duration: HIT_FADE,
            hit_scale: 1.4,
            hit_easing: OsbEasing::None,
        }
    };
    add_circle_parts(
        ctx,
        tail_position,
        color,
        Some("sliderendcircle"),
        None,
        tail_timing,
        false,
    );

    // 3. Slider ticks.
    if enabled(&ctx.options.elements, "slider_ticks") {
        add_ticks(ctx, object, path, unit, start, span_duration);
    }

    // 4. Slider repeats: end circle (in legacy skins) plus reverse arrow.
    let repeat_anim = span_duration.min(300.0);
    for repeat_index in 0..span_count.saturating_sub(1) {
        let time = start + (repeat_index + 1) as f64 * span_duration;
        let at_end = repeat_index.is_multiple_of(2);
        let progress = if at_end { 1.0 } else { 0.0 };
        let repeat_position = to_screen(path.position_at(progress));
        let (repeat_visible_start, repeat_fade_in) = if repeat_index == 0 {
            let delay = if snaking_in { snake_in_duration } else { 0.0 };
            (visible_start + delay, fade_in)
        } else {
            // `SliderEndCircle`: later repeats use `TimePreempt = 2 * SpanDuration`
            // and `DrawableSliderRepeat` fades them in over `animDuration`.
            (
                start + repeat_index.saturating_sub(1) as f64 * span_duration,
                repeat_anim,
            )
        };
        let timing = CircleTiming {
            visible_start: repeat_visible_start,
            fade_in: repeat_fade_in,
            hit_time: time,
            fade_out_duration: repeat_anim.max(0.001),
            hit_scale: 1.5,
            hit_easing: OsbEasing::Out,
        };
        add_circle_parts(
            ctx,
            repeat_position,
            color,
            Some("sliderendcircle"),
            None,
            timing,
            false,
        );
        if enabled(&ctx.options.elements, "slider_reverse_arrow") {
            add_reverse_arrow(
                ctx,
                path,
                repeat_position,
                at_end,
                color,
                time,
                repeat_anim.max(0.001),
                repeat_visible_start,
                repeat_fade_in,
                unit,
            );
        }
    }

    // 5. Slider head hit circle (circle, overlay, combo number, approach).
    add_hitcircle_parts(
        ctx,
        head,
        color,
        start,
        Some("sliderstartcircle"),
        combo,
        true,
    );

    // 6. Follow circle, drawn below the ball and above the head.
    if enabled(&ctx.options.elements, "slider_follow_circle") && duration > 0.0 {
        if let Some(source) = ctx.animation("sliderfollowcircle", "-", true, true, None) {
            // LegacyFollowCircle halves the animation content scale; the
            // follow circle itself scales from 0.5 to 2 while tracking.
            let base = unit * source.scale_adjust * 0.5;
            let pulses = follow_circle_pulses(ctx, object, start, end, span_duration, span_count);
            let sprite = ctx.spawn(&source, head, OsbOrigin::Centre);
            sprite.initial_color = Color4::WHITE;
            sprite.initial_scale = Vec2::new(base * 0.5, base * 0.5);
            let press = 180.0_f64.min(duration);
            let fade_in = 60.0_f64.min(duration);
            sprite.fade(start, start + fade_in, 0.0, 1.0, OsbEasing::None);
            sprite.scale(start, start + press, base * 0.5, base * 2.0, OsbEasing::Out);
            for pulse in pulses {
                if pulse > start + press && pulse + 200.0 < end {
                    sprite.scale(pulse, pulse + 1.0, base * 2.0, base * 2.2, OsbEasing::None);
                    sprite.scale(
                        pulse + 1.0,
                        pulse + 201.0,
                        base * 2.2,
                        base * 2.0,
                        OsbEasing::Out,
                    );
                }
            }
            sprite.scale(end, end + 200.0, base * 2.0, base * 1.6, OsbEasing::Out);
            sprite.fade(end, end + 200.0, 1.0, 0.0, OsbEasing::In);
            animate_along_path(sprite, &uniform_points, start, duration, span_count, false);
        }
    }

    // 7. Slider ball, drawn above the follow circle and rotated along travel.
    if enabled(&ctx.options.elements, "slider_ball") {
        if let Some(source) = ctx.animation("sliderb", "", true, false, None) {
            let scale = unit * source.scale_adjust;
            let tint = ctx.skin.config().slider_ball_tint();
            let ball_color = if tint {
                color
            } else {
                ctx.skin
                    .config()
                    .get_color("SliderBall")
                    .unwrap_or(Color4::WHITE)
            };
            let sprite = ctx.spawn(&source, head, OsbOrigin::Centre);
            sprite.initial_scale = Vec2::new(scale, scale);
            sprite.initial_color = ball_color;
            sprite.fade(start, start, 1.0, 1.0, OsbEasing::None);
            sprite.fade(end, end + 0.5, 1.0, 0.0, OsbEasing::None);
            animate_along_path(sprite, &uniform_points, start, duration, span_count, true);
        }
    }
}

fn follow_circle_pulses(
    ctx: &mut Build,
    object: &HitObject,
    start: f64,
    end: f64,
    span_duration: f64,
    span_count: usize,
) -> Vec<f64> {
    let offset = ctx.options.audio_offset;
    let mut pulses: Vec<f64> = ctx
        .beatmap
        .slider_ticks(object)
        .into_iter()
        .map(|tick| tick.time + offset)
        .collect();
    for repeat_index in 0..span_count.saturating_sub(1) {
        pulses.push(start + (repeat_index + 1) as f64 * span_duration);
    }
    pulses.retain(|time| *time > start && *time < end);
    pulses.sort_by(f64::total_cmp);
    pulses
}

fn to_rgba_byte(value: f64) -> u8 {
    (value.clamp(0.0, 1.0) * 255.0).round() as u8
}

fn legacy_darken(color: Color4, amount: f64) -> Color4 {
    // osu.Framework `Colour4.Darken`: divide by max(1, 1 + amount).
    let scalar = (1.0 + amount).max(1.0);
    Color4 {
        r: (color.r / scalar).clamp(0.0, 1.0),
        g: (color.g / scalar).clamp(0.0, 1.0),
        b: (color.b / scalar).clamp(0.0, 1.0),
        a: color.a,
    }
}

fn legacy_lighten(color: Color4, amount: f64) -> Color4 {
    // LegacyDrawableSliderPath.lighten: a friendlier lighten for dark colours.
    let amount = amount * 0.5;
    let factor = 1.0 + 0.5 * amount;
    Color4 {
        r: (color.r * factor + amount).min(1.0),
        g: (color.g * factor + amount).min(1.0),
        b: (color.b * factor + amount).min(1.0),
        a: color.a,
    }
}

fn legacy_lerp(start: Color4, end: Color4, t: f64) -> Color4 {
    let t = t.clamp(0.0, 1.0);
    Color4 {
        r: start.r + t * (end.r - start.r),
        g: start.g + t * (end.g - start.g),
        b: start.b + t * (end.b - start.b),
        a: start.a + t * (end.a - start.a),
    }
}

/// `LegacyDrawableSliderPath.ColourAt` across the slider body's half width
/// (`position` is 0 at the outer edge and 1 at the centre line).
fn legacy_slider_colour(accent: Color4, border: Color4, border_size: f64, position: f64) -> Color4 {
    let shadow_portion = 1.0 - LEGACY_CIRCLE_RADIUS / OsuPlayfield::OBJECT_RADIUS;
    let real_border_portion =
        shadow_portion + border_size * BORDER_PORTION * LEGACY_BORDER_MULTIPLIER;
    let gradient_portion = (1.0 - real_border_portion).max(1e-6);
    let position = position.clamp(0.0, 1.0);
    if position <= shadow_portion {
        Color4 {
            r: 0.0,
            g: 0.0,
            b: 0.0,
            a: 0.25 * position / shadow_portion,
        }
    } else if position <= real_border_portion {
        border
    } else {
        let t = (position - real_border_portion) / gradient_portion;
        legacy_lerp(legacy_darken(accent, 0.1), legacy_lighten(accent, 0.5), t)
    }
}

/// `(start, end, from, to)`: a linear alpha ramp over `[start, end]`.
type AlphaRamp = (f64, f64, f64, f64);
/// `(x0, y0, width, rgba)`: a chunk's cropped pixel buffer in body texels.
type ChunkBuffer = (usize, usize, usize, Vec<u8>);

struct BodyChunk {
    key: String,
    top_left: Vec2,
    scale: f64,
    u0: f64,
    u1: f64,
}

fn body_texture_key(width: u32, height: u32, pixels: &[u8]) -> String {
    let mut hash: u64 = 0xcbf29ce484222325;
    for byte in width
        .to_le_bytes()
        .into_iter()
        .chain(height.to_le_bytes())
        .chain(pixels.iter().copied())
    {
        hash ^= byte as u64;
        hash = hash.wrapping_mul(0x100000001b3);
    }
    format!("@osb/slider_body_{hash:016x}.png")
}

#[inline]
fn update_body_pixel(
    best: &mut [f32],
    owner: &mut [u16],
    touched: &mut Vec<u32>,
    index: usize,
    dist2: f64,
    chunk: u16,
) {
    let dist2 = dist2 as f32;
    if dist2 < best[index] {
        if best[index] == f32::MAX {
            touched.push(index as u32);
        }
        best[index] = dist2;
        owner[index] = chunk;
    }
}

/// Integer pixel columns whose centres can fall inside `[lo, hi]`, padded by
/// one pixel so boundary pixels are shared by neighbouring primitives.
#[inline]
fn row_span_for_range(
    lo: f64,
    hi: f64,
    origin: f64,
    density: f64,
    limit: usize,
) -> Option<(usize, usize)> {
    if !lo.is_finite() || !hi.is_finite() || hi < lo {
        return None;
    }
    let first = ((lo - origin) * density - 0.5).ceil() as i64 - 1;
    let last = ((hi - origin) * density - 0.5).floor() as i64 + 1;
    let start = first.clamp(0, limit as i64) as usize;
    let end = (last + 1).clamp(0, limit as i64) as usize;
    (start < end).then_some((start, end))
}

/// Integer rows overlapping a world-space y interval, padded by one pixel.
#[inline]
fn row_index_range(min: f64, max: f64, origin: f64, density: f64, limit: usize) -> (usize, usize) {
    let first = ((min - origin) * density - 0.5).floor() as i64 - 1;
    let last = ((max - origin) * density - 0.5).ceil() as i64 + 1;
    let start = first.clamp(0, limit as i64) as usize;
    let end = (last + 1).clamp(0, limit as i64) as usize;
    (start, end)
}

/// Rasterizes a circle clipped by half-planes `sign * ((p - centre) · normal) >= 0`
/// by intersecting each pixel row with the circle and constraints.
#[allow(clippy::too_many_arguments)]
fn rasterize_circle_region(
    best: &mut [f32],
    owner: &mut [u16],
    touched: &mut Vec<u32>,
    width: usize,
    height: usize,
    origin_x: f64,
    origin_y: f64,
    density: f64,
    inv_density: f64,
    centre: Vec2,
    reach: f64,
    reach_sq: f64,
    constraints: &[(f64, f64, f64)],
    chunk: u16,
) {
    let (py_start, py_end) = row_index_range(
        centre.y - reach,
        centre.y + reach,
        origin_y,
        density,
        height,
    );
    for py in py_start..py_end {
        let wy = origin_y + (py as f64 + 0.5) * inv_density;
        let dy = wy - centre.y;
        let remain = reach_sq - dy * dy;
        if remain < 0.0 {
            continue;
        }
        let half = remain.sqrt();
        let mut lo = centre.x - half;
        let mut hi = centre.x + half;
        let mut valid = true;
        for &(nx, ny, sign) in constraints {
            let bx = sign * nx;
            let by = sign * ny;
            if bx.abs() > 1e-9 {
                let bound = centre.x - by * dy / bx;
                if bx > 0.0 {
                    lo = lo.max(bound);
                } else {
                    hi = hi.min(bound);
                }
            } else if by * dy < -1e-6 {
                valid = false;
                break;
            }
            if lo > hi {
                valid = false;
                break;
            }
        }
        if !valid {
            continue;
        }
        let Some((px_start, px_end)) =
            row_span_for_range(lo, hi, origin_x, density, width)
        else {
            continue;
        };
        let row = py * width;
        for px in px_start..px_end {
            let wx = origin_x + (px as f64 + 0.5) * inv_density;
            let vx = wx - centre.x;
            let mut inside = true;
            for &(nx, ny, sign) in constraints {
                if sign * (vx * nx + dy * ny) < -1e-6 {
                    inside = false;
                    break;
                }
            }
            if !inside {
                continue;
            }
            let dist2 = vx * vx + dy * dy;
            if dist2 <= reach_sq {
                update_body_pixel(best, owner, touched, row + px, dist2, chunk);
            }
        }
    }
}

/// Rasterizes the slider body once as a distance field around its polyline
/// (round caps at both ends and round joins at corners, like osu!'s path
/// renderer) and splits the opaque pixels into disjoint path-progress chunks.
/// Every pixel belongs to exactly one chunk, so chunks never alpha-overlap.
#[allow(clippy::too_many_arguments)]
fn rasterize_body_chunks(
    ctx: &mut Build,
    points: &[Vec2],
    radius: f64,
    accent: Color4,
    border: Color4,
    border_size: f64,
    chunk_count: usize,
) -> Vec<BodyChunk> {
    let mut pts: Vec<Vec2> = Vec::with_capacity(points.len());
    for &point in points {
        if !point.x.is_finite() || !point.y.is_finite() {
            continue;
        }
        let duplicate = pts.last().is_some_and(|last| {
            let dx = point.x - last.x;
            let dy = point.y - last.y;
            dx * dx + dy * dy <= 1e-12
        });
        if !duplicate {
            pts.push(point);
        }
    }
    let segments = pts.len().saturating_sub(1);
    if segments == 0 || radius <= 0.0 || chunk_count == 0 {
        return Vec::new();
    }
    let mut dirs: Vec<(f64, f64, f64)> = Vec::with_capacity(segments);
    for pair in pts.windows(2) {
        let dx = pair[1].x - pair[0].x;
        let dy = pair[1].y - pair[0].y;
        let len = (dx * dx + dy * dy).sqrt();
        if len > 1e-9 {
            dirs.push((dx / len, dy / len, len));
        } else {
            dirs.push((0.0, 0.0, 0.0));
        }
    }

    let (mut min_x, mut max_x, mut min_y, mut max_y) =
        (f64::INFINITY, f64::NEG_INFINITY, f64::INFINITY, f64::NEG_INFINITY);
    for point in &pts {
        min_x = min_x.min(point.x);
        max_x = max_x.max(point.x);
        min_y = min_y.min(point.y);
        max_y = max_y.max(point.y);
    }
    let pad = radius + 2.0;
    min_x -= pad;
    max_x += pad;
    min_y -= pad;
    max_y += pad;
    let span_x = (max_x - min_x).max(1e-6);
    let span_y = (max_y - min_y).max(1e-6);
    let mut density = BODY_DENSITY.min(BODY_MAX_TEXTURE_DIM / span_x.max(span_y));
    let area = span_x * span_y * density * density;
    if area > BODY_MAX_PIXELS {
        density *= (BODY_MAX_PIXELS / area).sqrt();
    }
    if !(density.is_finite() && density > 0.01) {
        return Vec::new();
    }
    let inv_density = 1.0 / density;
    let origin_x = (min_x * density).floor() / density;
    let origin_y = (min_y * density).floor() / density;
    let width = (((max_x - origin_x) * density).ceil() as u32)
        .clamp(1, BODY_MAX_TEXTURE_DIM as u32);
    let height = (((max_y - origin_y) * density).ceil() as u32)
        .clamp(1, BODY_MAX_TEXTURE_DIM as u32);
    let width_usize = width as usize;
    let height_usize = height as usize;
    let pixel_count = width_usize.saturating_mul(height_usize);
    if pixel_count == 0 {
        return Vec::new();
    }

    let mut best = vec![f32::MAX; pixel_count];
    let mut owner = vec![u16::MAX; pixel_count];
    let mut touched: Vec<u32> = Vec::new();
    let reach = radius + 2.0 * inv_density;
    let reach_sq = reach * reach;
    let chunk_of_segment: Vec<u16> = (0..segments)
        .map(|segment| ((segment * chunk_count) / segments).min(chunk_count - 1) as u16)
        .collect();

    // Segment interiors: points whose nearest point on the polyline lies in
    // the open/closed interior of one segment.
    for segment in 0..segments {
        let (ux, uy, len) = dirs[segment];
        if len <= 0.0 {
            continue;
        }
        let a = pts[segment];
        let b = pts[segment + 1];
        let chunk = chunk_of_segment[segment];
        let (py_start, py_end) = row_index_range(
            a.y.min(b.y) - reach,
            a.y.max(b.y) + reach,
            origin_y,
            density,
            height_usize,
        );
        for py in py_start..py_end {
            let wy = origin_y + (py as f64 + 0.5) * inv_density;
            let dy = wy - a.y;
            let mut lo = f64::NEG_INFINITY;
            let mut hi = f64::INFINITY;
            if ux.abs() <= 1e-9 {
                let along = dy * uy;
                if along < -1e-6 || along > len + 1e-6 {
                    continue;
                }
            } else {
                let x0 = a.x - dy * uy / ux;
                let x1 = a.x + (len - dy * uy) / ux;
                lo = lo.max(x0.min(x1));
                hi = hi.min(x0.max(x1));
            }
            if uy.abs() <= 1e-9 {
                if (dy * ux).abs() > reach + 1e-6 {
                    continue;
                }
            } else {
                let x0 = a.x + (dy * ux - reach) / uy;
                let x1 = a.x + (dy * ux + reach) / uy;
                lo = lo.max(x0.min(x1));
                hi = hi.min(x0.max(x1));
            }
            let Some((px_start, px_end)) =
                row_span_for_range(lo, hi, origin_x, density, width_usize)
            else {
                continue;
            };
            let row = py * width_usize;
            for px in px_start..px_end {
                let wx = origin_x + (px as f64 + 0.5) * inv_density;
                let dx = wx - a.x;
                let proj = dx * ux + dy * uy;
                if proj < -1e-6 || proj > len + 1e-6 {
                    continue;
                }
                let perp = -dx * uy + dy * ux;
                let dist2 = perp * perp;
                if dist2 <= reach_sq {
                    update_body_pixel(
                        &mut best,
                        &mut owner,
                        &mut touched,
                        row + px,
                        dist2,
                        chunk,
                    );
                }
            }
        }
    }

    // Corner joins: points beyond the end of one segment and before the start
    // of the next are nearest to the corner vertex.
    for vertex in 1..segments {
        let (pux, puy, _) = dirs[vertex - 1];
        let (nux, nuy, _) = dirs[vertex];
        let turn = (pux * nuy - puy * nux).atan2(pux * nux + puy * nuy);
        if turn.abs() < 1e-4 {
            continue;
        }
        rasterize_circle_region(
            &mut best,
            &mut owner,
            &mut touched,
            width_usize,
            height_usize,
            origin_x,
            origin_y,
            density,
            inv_density,
            pts[vertex],
            reach,
            reach_sq,
            &[(pux, puy, 1.0), (nux, nuy, -1.0)],
            chunk_of_segment[vertex - 1],
        );
    }

    // Round start and end caps.
    if let Some(&(first_x, first_y, _)) = dirs.first() {
        if first_x != 0.0 || first_y != 0.0 {
            rasterize_circle_region(
                &mut best,
                &mut owner,
                &mut touched,
                width_usize,
                height_usize,
                origin_x,
                origin_y,
                density,
                inv_density,
                pts[0],
                reach,
                reach_sq,
                &[(first_x, first_y, -1.0)],
                0,
            );
        }
    }
    if let Some(last) = pts.last().copied() {
        if let Some(&(last_x, last_y, _)) = dirs.last() {
            if last_x != 0.0 || last_y != 0.0 {
                rasterize_circle_region(
                    &mut best,
                    &mut owner,
                    &mut touched,
                    width_usize,
                    height_usize,
                    origin_x,
                    origin_y,
                    density,
                    inv_density,
                    last,
                    reach,
                    reach_sq,
                    &[(last_x, last_y, 1.0)],
                    (chunk_count - 1) as u16,
                );
            }
        }
    }

    // Shade only the pixels touched by some primitive; untouched pixels stay
    // transparent and never need bounds or buffer space.
    let mut visible: Vec<(u32, [u8; 4])> = Vec::with_capacity(touched.len());
    let mut bounds: Vec<Option<(u32, u32, u32, u32)>> = vec![None; chunk_count];
    for index in touched {
        if owner[index as usize] == u16::MAX {
            continue;
        }
        let dist = (best[index as usize] as f64).sqrt();
        let coverage = ((radius - dist) * density + 0.5).clamp(0.0, 1.0);
        if coverage <= 0.0 {
            continue;
        }
        let position = (1.0 - dist / radius).clamp(0.0, 1.0);
        let colour = legacy_slider_colour(accent, border, border_size, position);
        let alpha = to_rgba_byte(colour.a * coverage);
        if alpha == 0 {
            continue;
        }
        let chunk = owner[index as usize] as usize;
        let px = (index as usize % width_usize) as u32;
        let py = (index as usize / width_usize) as u32;
        let entry = bounds[chunk].get_or_insert((px, py, px + 1, py + 1));
        entry.0 = entry.0.min(px);
        entry.1 = entry.1.min(py);
        entry.2 = entry.2.max(px + 1);
        entry.3 = entry.3.max(py + 1);
        visible.push((
            index,
            [
                to_rgba_byte(colour.r),
                to_rgba_byte(colour.g),
                to_rgba_byte(colour.b),
                alpha,
            ],
        ));
    }
    drop(best);

    let mut chunk_pixels: Vec<Option<ChunkBuffer>> = bounds
        .iter()
        .map(|bound| {
            bound.map(|(x0, y0, x1, y1)| {
                let chunk_width = (x1 - x0) as usize;
                let chunk_height = (y1 - y0) as usize;
                (
                    x0 as usize,
                    y0 as usize,
                    chunk_width,
                    vec![0u8; chunk_width * chunk_height * 4],
                )
            })
        })
        .collect();
    for (index, rgba) in visible {
        let chunk = owner[index as usize] as usize;
        let Some((x0, y0, chunk_width, ref mut pixels)) = chunk_pixels[chunk] else {
            continue;
        };
        let px = index as usize % width_usize;
        let py = index as usize / width_usize;
        let dst = ((py - y0) * chunk_width + (px - x0)) * 4;
        pixels[dst..dst + 4].copy_from_slice(&rgba);
    }
    drop(owner);

    let mut chunks = Vec::new();
    for (index, buffer) in chunk_pixels.into_iter().enumerate() {
        let Some((x0, y0, chunk_width, pixels)) = buffer else {
            continue;
        };
        let chunk_height = pixels.len() / (chunk_width * 4).max(1);
        let key = body_texture_key(chunk_width as u32, chunk_height as u32, &pixels);
        if ctx.textures.get(&key).is_none() {
            ctx.textures.insert(
                &key,
                Texture::new(chunk_width as u32, chunk_height as u32, pixels),
            );
        }
        chunks.push(BodyChunk {
            key,
            top_left: Vec2::new(
                origin_x + x0 as f64 * inv_density,
                origin_y + y0 as f64 * inv_density,
            ),
            scale: inv_density,
            u0: index as f64 / chunk_count as f64,
            u1: (index + 1) as f64 / chunk_count as f64,
        });
    }
    chunks
}

#[allow(clippy::too_many_arguments)]
fn add_body(
    ctx: &mut Build,
    to_screen: impl Fn(Vec2) -> Vec2,
    path: &SliderPath,
    color: Color4,
    radius: f64,
    start: f64,
    end: f64,
    visible_start: f64,
    snake_in_duration: f64,
    fade_in: f64,
    span_count: usize,
    span_duration: f64,
    snaking_in: bool,
    snaking_out: bool,
    hidden: bool,
    traceable: bool,
) {
    let length = path.length();
    if length.is_nan() || length <= 0.01 || span_duration <= 0.0 || radius <= 0.0 {
        return;
    }
    let border_size = ctx.skin.config().slider_border_size();
    let border_size = if (0.0..=8.0).contains(&border_size) {
        border_size
    } else {
        1.0
    };
    let track_override = ctx.skin.config().get_color("SliderTrackOverride");
    let mut accent = track_override.unwrap_or(color);
    accent.a = 0.7;
    let mut border = ctx
        .skin
        .config()
        .get_color("SliderBorder")
        .unwrap_or(Color4::WHITE);
    if traceable {
        // OsuModTraceable: transparent track with an accent-coloured border.
        accent.a = 0.0;
        border = color;
    }
    let segments = ((length / BODY_SAMPLE_STEP).ceil() as usize).clamp(2, BODY_MAX_SEGMENTS);
    let points: Vec<Vec2> = (0..=segments)
        .map(|index| to_screen(path.position_at(index as f64 / segments as f64)))
        .collect();
    let chunk_count = ((length / BODY_CHUNK_LENGTH).ceil() as usize)
        .clamp(1, BODY_MAX_CHUNKS)
        .min(segments);
    let chunks = rasterize_body_chunks(
        ctx,
        &points,
        radius,
        accent,
        border,
        border_size,
        chunk_count,
    );

    let fade_end = visible_start + fade_in;
    // `OsuModHidden`: the whole body fades out from `visible_start + TimeFadeIn`
    // to the slider's end time with `Easing.Out`.
    let hidden_start = visible_start + fade_in;
    let hidden_end = end.max(hidden_start);
    let final_span_index = span_count - 1;
    let final_span_start = start + final_span_index as f64 * span_duration;
    let layer = ctx.layer();

    for chunk in chunks {
        // Component ramps: each is (start, end, from, to) with linear
        // interpolation (the hidden ramp is applied separately with Out easing).
        let fade = (fade_in > 0.0).then_some((visible_start, fade_end, 0.0, 1.0));
        // A chunk is revealed while the snake-in head travels across its
        // `[u0, u1]` portion of the path, giving a soft leading edge.
        let snake_in = (snaking_in && snake_in_duration > 0.0).then_some((
            visible_start + snake_in_duration * chunk.u0,
            visible_start + snake_in_duration * chunk.u1,
            0.0,
            1.0,
        ));
        // Snaking out only erases the body during the final span: even spans
        // retract the body from the tail toward the path end, odd spans from
        // the path end back toward the start.
        let snake_out = if snaking_out {
            let (from, to) = if final_span_index.is_multiple_of(2) {
                (final_span_start + span_duration * chunk.u0, final_span_start + span_duration * chunk.u1)
            } else {
                (final_span_start + span_duration * (1.0 - chunk.u1), final_span_start + span_duration * (1.0 - chunk.u0))
            };
            Some((from, to, 1.0, 0.0))
        } else {
            // Snaking out disabled: the whole slider fades out over 240ms.
            Some((end, end + HIT_FADE, 1.0, 0.0))
        };
        let ramps: [Option<AlphaRamp>; 3] = [fade, snake_in, snake_out];
        let hidden_ramp = hidden.then_some((hidden_start, hidden_end));
        let alpha_at = |time: f64| -> f64 {
            let mut alpha = 1.0_f64;
            for (t0, t1, v0, v1) in ramps.into_iter().flatten() {
                let value = if time <= t0 {
                    v0
                } else if time >= t1 || t1 <= t0 {
                    v1
                } else {
                    v0 + (v1 - v0) * ((time - t0) / (t1 - t0))
                };
                alpha = alpha.min(value);
            }
            if let Some((t0, t1)) = hidden_ramp {
                if time >= t0 {
                    if t1 <= t0 {
                        alpha = 0.0;
                    } else {
                        let x = ((time - t0) / (t1 - t0)).clamp(0.0, 1.0);
                        alpha *= (1.0 - x) * (1.0 - x);
                    }
                }
            }
            alpha.clamp(0.0, 1.0)
        };

        // Collect every breakpoint where the piecewise function can change
        // slope, plus crossings between active linear ramps.
        let mut times = Vec::with_capacity(32);
        let mut add_time = |t: f64| {
            if t.is_finite() {
                times.push(t);
            }
        };
        add_time(visible_start);
        add_time(fade_end);
        for (t0, t1, _, _) in ramps.into_iter().flatten() {
            add_time(t0);
            add_time(t1);
        }
        if let Some((t0, t1)) = hidden_ramp {
            add_time(t0);
            add_time(t1);
            if t1 > t0 {
                const HIDDEN_STEPS: usize = 16;
                for step in 1..HIDDEN_STEPS {
                    add_time(t0 + (t1 - t0) * step as f64 / HIDDEN_STEPS as f64);
                }
            }
        }
        times.sort_by(f64::total_cmp);
        times.dedup_by(|a, b| (*a - *b).abs() <= 1e-6);
        let mut crossings = Vec::new();
        for pair in times.windows(2) {
            let (a, b) = (pair[0], pair[1]);
            if b <= a + 1e-6 {
                continue;
            }
            let values: Vec<(f64, f64)> = ramps
                .into_iter()
                .flatten()
                .filter_map(|(t0, t1, v0, v1)| {
                    if t1 <= t0 || b <= t0 || a >= t1 {
                        return None;
                    }
                    let eval = |t: f64| v0 + (v1 - v0) * ((t - t0) / (t1 - t0)).clamp(0.0, 1.0);
                    Some((eval(a), eval(b)))
                })
                .collect();
            for i in 0..values.len() {
                for j in (i + 1)..values.len() {
                    let da = values[i].0 - values[j].0;
                    let db = values[i].1 - values[j].1;
                    if da * db < 0.0 {
                        crossings.push(a + (b - a) * da.abs() / (da.abs() + db.abs()));
                    }
                }
            }
        }
        times.extend(crossings);
        times.sort_by(f64::total_cmp);
        times.dedup_by(|a, b| (*a - *b).abs() <= 1e-6);
        let samples: Vec<(f64, f64)> = times.into_iter().map(|t| (t, alpha_at(t))).collect();
        let Some(first_visible) = samples.iter().position(|(_, a)| *a > 1e-4) else {
            continue;
        };
        let last_visible = samples
            .iter()
            .rposition(|(_, a)| *a > 1e-4)
            .unwrap_or(first_visible);
        let start_index = first_visible.saturating_sub(1);
        let end_index = (last_visible + 1).min(samples.len() - 1);
        let piece = &samples[start_index..=end_index];
        if piece.len() < 2 {
            continue;
        }

        let sprite = ctx.storyboard.layer(layer).create_sprite_at(
            chunk.key,
            OsbOrigin::TopLeft,
            chunk.top_left,
        );
        sprite.initial_scale = Vec2::new(chunk.scale, chunk.scale);
        sprite.initial_color = Color4::WHITE;
        sprite.initial_opacity = 0.0;
        for pair in piece.windows(2) {
            let (t0, a0) = pair[0];
            let (t1, a1) = pair[1];
            if t1 > t0 + 1e-6 {
                sprite.fade(t0, t1, a0, a1, OsbEasing::None);
            }
        }
    }
}

#[allow(clippy::too_many_arguments)]
fn add_reverse_arrow(
    ctx: &mut Build,
    path: &SliderPath,
    position: Vec2,
    at_end: bool,
    color: Color4,
    time: f64,
    anim_duration: f64,
    visible_start: f64,
    fade_in: f64,
    unit: f64,
) {
    let Some(source) = ctx.animation("reversearrow", "-", true, true, None) else {
        return;
    };
    // `LegacyReverseArrow` tints the default skin's arrow black on bright
    // accents; arrows supplied by custom skins always stay white.
    let tint = if source.default_skin && color.r + color.g + color.b > 600.0 / 255.0 {
        Color4::BLACK
    } else {
        Color4::WHITE
    };
    // `DrawableSliderRepeat.UpdateSnakingPosition`: aim from the repeat point
    // toward the nearest distinct point in the curve, scanning backward from
    // the curve end for repeats at the end and forward from the start
    // otherwise.
    let sampled = path.sampled();
    let rotation = (|| {
        let position = if at_end {
            *sampled.last()?
        } else {
            *sampled.first()?
        };
        let scan: Box<dyn Iterator<Item = &Vec2>> = if at_end {
            Box::new(sampled.iter().rev())
        } else {
            Box::new(sampled.iter())
        };
        for point in scan {
            let dx = point.x - position.x;
            let dy = point.y - position.y;
            if dx * dx + dy * dy > 1e-6 {
                return Some(dy.atan2(dx).to_degrees());
            }
        }
        None
    })()
    .unwrap_or(0.0);
    let scale = unit * source.scale_adjust;
    let sprite = ctx.spawn(&source, position, OsbOrigin::Centre);
    sprite.initial_color = tint;
    sprite.initial_scale = Vec2::new(scale, scale);
    sprite.initial_rotation = rotation;
    if fade_in > 0.0 {
        sprite.fade(
            visible_start,
            visible_start + fade_in,
            0.0,
            1.0,
            OsbEasing::None,
        );
    } else {
        sprite.fade(visible_start, visible_start, 1.0, 1.0, OsbEasing::None);
    }
    sprite.fade(time, time + anim_duration, 1.0, 0.0, OsbEasing::Out);
    sprite.scale(
        time,
        time + anim_duration,
        scale,
        scale * 1.5,
        OsbEasing::Out,
    );
}

#[allow(clippy::too_many_arguments)]
fn add_ticks(
    ctx: &mut Build,
    object: &HitObject,
    path: &SliderPath,
    unit: f64,
    start: f64,
    span_duration: f64,
) {
    let Some(source) = ctx.source("sliderscorepoint") else {
        return;
    };
    let base = unit * source.scale_adjust;
    let stack_offset = object.stack_offset;
    let offset = ctx.options.audio_offset;
    let approach = ctx.approach;
    for tick in ctx.beatmap.slider_ticks(object) {
        let time = tick.time + offset;
        let span_start = start + tick.span_index as f64 * span_duration;
        let tick_offset = if tick.span_index > 0 {
            200.0
        } else {
            approach * 0.66
        };
        let time_preempt = ((time - span_start) / 2.0 + tick_offset).max(0.0);
        let life_start = time - time_preempt;
        let position = OsuPlayfield::playfield_to_storyboard(
            object.position + path.position_at(tick.path_progress) + stack_offset,
        );
        let sprite = ctx.spawn(&source, position, OsbOrigin::Centre);
        sprite.initial_color = Color4::WHITE;
        sprite.initial_scale = Vec2::new(base * 0.5, base * 0.5);
        sprite.fade(life_start, life_start + 150.0, 0.0, 1.0, OsbEasing::None);
        sprite.scale(
            life_start,
            life_start + 600.0,
            base * 0.5,
            base,
            OsbEasing::OutElasticHalf,
        );
        sprite.fade(time, time + 150.0, 1.0, 0.0, OsbEasing::OutQuint);
        sprite.scale(time, time + 150.0, base, base * 1.5, OsbEasing::Out);
    }
}

/// Animates a sprite along the slider path through every repeat. When
/// `rotate` is set, the sprite is also rotated to face its travel direction
/// (`DrawableSliderBall.UpdateProgress`).
fn animate_along_path(
    sprite: &mut OsbSprite,
    points: &[Vec2],
    start: f64,
    duration: f64,
    span_count: usize,
    rotate: bool,
) {
    if points.len() < 2 || duration <= 0.0 || span_count == 0 {
        return;
    }
    let segments = (points.len() - 1) * span_count;
    if segments == 0 {
        return;
    }
    let step = duration / segments as f64;
    let mut time = start;
    let mut angle: Option<f64> = None;
    for span in 0..span_count {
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
            if rotate {
                let diff = from - to;
                let mut target = (-90.0 - diff.x.atan2(diff.y).to_degrees()).rem_euclid(360.0);
                if let Some(previous) = angle {
                    // Keep rotation continuous across segments (shortest turn).
                    let mut delta = (target - previous).rem_euclid(360.0);
                    if delta > 180.0 {
                        delta -= 360.0;
                    }
                    target = previous + delta;
                } else {
                    sprite.initial_rotation = target;
                }
                angle = Some(target);
                sprite.rotate(time, next, target, target, OsbEasing::None);
            }
            time = next;
        }
    }
}
