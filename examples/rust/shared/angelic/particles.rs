// 2D particle effects and phyllotaxis feather swirls.

use osb_sdk::models::{Color4, OsbEasing, OsbOrigin};
use osb_sdk::Runtime;

use super::beatmap::{bitmap_size, ParticleOptions};
use super::commands::{
    additive_range, color_at, create_sprite, fade_range, flip_h_range, get_layer, move_range,
    rotate_at, rotate_range, scale_at, scale_range, scale_vec_at,
};
use super::core::{
    clamp, deg, hsl_to_rgb, in_screen_bounds, rgb_to_hsl, ri, rnd, seed_rng, v2, SdkResult,
    AUDIO_DURATION, HEIGHT, WIDTH,
};

/// Authors one looping 2D particle effect with visibility culling.
pub fn author_particle_effect(
    sb: &mut Runtime,
    seed: Option<i32>,
    start: f64,
    end: f64,
    options: &ParticleOptions,
) -> SdkResult<()> {
    if let Some(seed) = seed {
        seed_rng(seed);
    }
    let end = end.min(AUDIO_DURATION);
    let start = start.min(end);
    let duration = end - start;
    let loop_count = (duration / options.lifetime).floor().max(1.0);
    let layer = get_layer(sb, options.layer_name, options.osb_layer)?;
    for index in 0..options.particle_count {
        let spawn_angle = rnd(0.0, std::f64::consts::PI * 2.0);
        let spawn_distance = options.spawn_spread * rnd(0.0, 1.0).sqrt();
        let speed = if options.varying_speed {
            options.speed * rnd(0.5, 1.5)
        } else {
            options.speed
        };
        let move_angle =
            deg(options.angle + rnd(-options.angle_spread, options.angle_spread) * 0.5);
        let move_distance = speed * options.lifetime * 0.001;
        let sprite_rotation = move_angle + deg(options.rotation);
        let start_position = v2(
            options.spawn_origin.x + spawn_angle.cos() * spawn_distance,
            options.spawn_origin.y + spawn_angle.sin() * spawn_distance,
        );
        let end_position_real = v2(
            start_position.x + move_angle.cos() * move_distance,
            start_position.y + move_angle.sin() * move_distance,
        );
        let end_position = v2(
            end_position_real.x,
            clamp(end_position_real.y, options.cutoff_at_y, 1000.0),
        );
        let loop_duration = duration / loop_count;
        let start_time = start + (index as f64 * loop_duration) / options.particle_count as f64;
        let end_time = start_time + loop_duration * loop_count;
        let scale = if options.feather {
            let scale_x = options.scale.x * rnd(0.5, 1.5);
            let scale_y = options.scale.y * rnd(0.5, 1.5);
            v2(scale_x, scale_y)
        } else {
            let shift = rnd(0.5, 1.2);
            v2(options.scale.x * shift, options.scale.y * shift)
        };
        let feather_index = if options.feather {
            ri(1.0, 4.0) as i32
        } else {
            0
        };
        let flip_h = if options.feather {
            ri(0.0, 20.0) as i32
        } else {
            0
        };
        let path = if options.feather {
            format!("sb/feather/feather{feather_index}.png")
        } else {
            options.path.to_string()
        };
        let bitmap = bitmap_size(&path);
        if !in_screen_bounds(
            bitmap,
            start_position,
            end_position,
            sprite_rotation,
            scale,
            options.origin,
            loop_duration,
        ) {
            continue;
        }
        let mut color = options.color;
        if options.color_variance > 0.0 {
            let variance = clamp(options.color_variance, 0.0, 1.0);
            let (h, s, l, _) = rgb_to_hsl(color);
            let s_min = (s - variance * 0.5).max(0.0);
            let s_max = (s_min + variance).min(1.0);
            let v_min = (l - variance * 0.5).max(0.0);
            let v_max = (v_min + variance).min(1.0);
            let saturation = rnd(s_min, s_max);
            let lightness = rnd(v_min, v_max);
            color = hsl_to_rgb(h, saturation, lightness, color.a);
        }
        let sprite = create_sprite(sb, &layer, &path, options.origin, 0.0, 0.0)?;
        if options.feather {
            if sprite_rotation != 0.0 {
                let rotation_start = rnd(-sprite_rotation, sprite_rotation);
                let rotation_end = rnd(-sprite_rotation, sprite_rotation);
                rotate_range(
                    sb,
                    &sprite,
                    OsbEasing::None,
                    start_time,
                    end_time,
                    rotation_start,
                    rotation_end,
                )?;
            }
        } else if sprite_rotation != 0.0 {
            rotate_at(sb, &sprite, start_time, sprite_rotation)?;
        }
        if color.r != 1.0 || color.g != 1.0 || color.b != 1.0 {
            color_at(sb, &sprite, start_time, color)?;
        }
        if scale.x != 1.0 || scale.y != 1.0 {
            if scale.x != scale.y {
                scale_vec_at(sb, &sprite, start_time, scale)?;
            } else {
                scale_at(sb, &sprite, start_time, scale.x)?;
            }
        }
        if options.additive {
            additive_range(sb, &sprite, start_time, end_time)?;
        }
        if options.feather && flip_h > 10 {
            flip_h_range(sb, &sprite, start_time, end_time)?;
        }
        let _ = sb.start_loop_group(&sprite, start_time, loop_count)?;
        fade_range(
            sb,
            &sprite,
            OsbEasing::Out,
            0.0,
            loop_duration * 0.2,
            0.0,
            color.a,
        )?;
        fade_range(
            sb,
            &sprite,
            OsbEasing::In,
            loop_duration * 0.8,
            loop_duration,
            color.a,
            0.0,
        )?;
        move_range(
            sb,
            &sprite,
            options.easing,
            0.0,
            loop_duration,
            start_position,
            end_position,
        )?;
        let _ = sb.end_group(&sprite)?;
    }
    Ok(())
}

struct Point {
    time: f64,
    x: f64,
    y: f64,
}

/// Authors the 2D phyllotaxis (golden-spiral) feather swirls.
pub fn author_phyllotaxis(sb: &mut Runtime) -> SdkResult<()> {
    seed_rng(2);
    let layer = get_layer(sb, "phyllotaxis", osb_sdk::models::OsbLayer::Background)?;
    let start_time = 262704.0;
    let end_time = 291795.0;
    let bg = create_sprite(sb, &layer, "sb/pixel.png", OsbOrigin::Centre, 320.0, 240.0)?;
    scale_vec_at(sb, &bg, start_time, v2(WIDTH, HEIGHT))?;
    fade_range(
        sb,
        &bg,
        OsbEasing::None,
        start_time,
        start_time + 150.0,
        0.0,
        1.0,
    )?;
    fade_range(
        sb,
        &bg,
        OsbEasing::None,
        end_time,
        end_time + 1500.0,
        1.0,
        0.0,
    )?;
    let overlay = create_sprite(
        sb,
        &layer,
        "sb/highlight.png",
        OsbOrigin::Centre,
        320.0,
        240.0,
    )?;
    scale_at(sb, &overlay, start_time, 0.6)?;
    let overlay_color = Color4 {
        r: 233.0 / 255.0,
        g: 233.0 / 255.0,
        b: 233.0 / 255.0,
        a: 1.0,
    };
    color_at(sb, &overlay, start_time, overlay_color)?;
    fade_range(
        sb,
        &overlay,
        OsbEasing::None,
        start_time,
        start_time + 1500.0,
        0.0,
        1.0,
    )?;
    fade_range(
        sb,
        &overlay,
        OsbEasing::None,
        end_time,
        end_time + 50.0,
        1.0,
        0.0,
    )?;
    let duration = end_time - start_time;
    let smoothness = 5000.0;
    for _amount in 0..15 {
        let start = start_time + ri(0.0, (duration / 6.0).floor());
        let end = end_time - ri(0.0, (duration / 6.0).floor());
        let count = ri(40.0, 70.0) as i32;
        let angle = rnd(-5.0, 6.0);
        let spacing = ri(5.0, 20.0);
        let center_x = ri(100.0, 600.0);
        let center_y = ri(50.0, 430.0);
        let mut points: Vec<Vec<Point>> = (0..count).map(|_| Vec::new()).collect();
        let opposite_angle = angle <= 0.0;
        let angle_step = 0.000001;
        for index in 0..count {
            let radius = spacing * (index as f64).sqrt();
            let mut t = start;
            while t < end {
                let theta = index as f64 * (deg(angle) + angle_step * (start - t));
                let actual = if opposite_angle { -theta } else { theta };
                points[index as usize].push(Point {
                    time: t,
                    x: radius * actual.cos() + center_x,
                    y: radius * actual.sin() + center_y,
                });
                t += smoothness;
            }
        }
        for index in 0..count {
            let path = format!("sb/feather/feather{}.png", ri(2.0, 4.0) as i32);
            let sprite = create_sprite(sb, &layer, &path, OsbOrigin::Centre, 0.0, 0.0)?;
            let time_per_sprite = 10.0;
            let base = start + time_per_sprite * index as f64;
            fade_range(sb, &sprite, OsbEasing::None, base - 200.0, base, 0.0, 1.0)?;
            let tail = end - time_per_sprite * index as f64;
            fade_range(sb, &sprite, OsbEasing::None, tail - 200.0, tail, 1.0, 0.0)?;
            let frames = &points[index as usize];
            for frame in 0..frames.len().saturating_sub(1) {
                let a = &frames[frame];
                let b = &frames[frame + 1];
                move_range(
                    sb,
                    &sprite,
                    OsbEasing::None,
                    a.time,
                    b.time,
                    v2(a.x, a.y),
                    v2(b.x, b.y),
                )?;
            }
            let scale_multiplier = rnd(0.1, 1.0);
            let real_scaling = rnd(0.03, 0.3);
            scale_range(
                sb,
                &sprite,
                OsbEasing::None,
                base,
                base + 200.0,
                0.03 * scale_multiplier,
                real_scaling * scale_multiplier,
            )?;
            let rotation_angle = rnd(0.0, 360.0);
            rotate_range(
                sb,
                &sprite,
                OsbEasing::None,
                start,
                end,
                deg(rotation_angle),
                deg(rotation_angle),
            )?;
            let black = rnd(0.0, 0.25);
            color_at(
                sb,
                &sprite,
                index as f64,
                Color4 {
                    r: black,
                    g: black,
                    b: black,
                    a: 1.0,
                },
            )?;
        }
    }
    Ok(())
}
