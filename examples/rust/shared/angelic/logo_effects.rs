// Intro trademark logo, orbiting particles and full-screen pixel pulses.

use osb_sdk::models::{Color4, OsbEasing, OsbLayer, OsbOrigin};
use osb_sdk::Runtime;

use super::commands::{
    additive_range, color_at, create_sample, create_sprite, fade_range, get_layer, move_at,
    move_range, rotate_at, scale_at, scale_range, scale_vec_at,
};
use super::core::{deg, ri, rnd, seed_rng, v2, SdkResult, COLOR, HEIGHT, INT_BEAT, WIDTH};
/// Authors the intro trademark logo, masks and orbiting particles.
pub fn author_trademark(sb: &mut Runtime) -> SdkResult<()> {
    seed_rng(0);
    let layer = get_layer(sb, "trademark", OsbLayer::Background)?;
    let start_time = 0.0;
    let logo_width = 258.0;
    let logo_height = 120.0;
    let bg = create_sprite(
        sb,
        &layer,
        "sb/trademark/p.png",
        OsbOrigin::Centre,
        320.0,
        240.0,
    )?;
    let logo = create_sprite(
        sb,
        &layer,
        "sb/trademark/tochi.png",
        OsbOrigin::Centre,
        0.0,
        0.0,
    )?;
    let logo2 = create_sprite(
        sb,
        &layer,
        "sb/trademark/tochi2.png",
        OsbOrigin::Centre,
        0.0,
        0.0,
    )?;
    let mask = create_sprite(
        sb,
        &layer,
        "sb/trademark/p.png",
        OsbOrigin::Centre,
        0.0,
        0.0,
    )?;
    let mask2 = create_sprite(
        sb,
        &layer,
        "sb/trademark/p.png",
        OsbOrigin::Centre,
        0.0,
        0.0,
    )?;
    create_sample(
        sb,
        &layer,
        "sb/trademark/voicetag2.ogg",
        start_time - 10000.0,
        90.0,
    )?;

    scale_vec_at(sb, &bg, start_time - 10000.0, v2(WIDTH, HEIGHT))?;
    fade_range(
        sb,
        &bg,
        OsbEasing::None,
        start_time - 10000.0,
        start_time - 9000.0,
        0.0,
        1.0,
    )?;
    fade_range(
        sb,
        &bg,
        OsbEasing::None,
        start_time - 800.0,
        start_time,
        1.0,
        0.0,
    )?;
    let position = v2(320.0, 240.0);
    move_at(sb, &logo2, start_time - 7200.0, position)?;
    color_at(sb, &logo2, start_time - 7200.0, COLOR.black)?;
    scale_range(
        sb,
        &logo2,
        OsbEasing::OutSine,
        start_time - 7200.0,
        start_time - 6300.0,
        0.4,
        0.5,
    )?;
    fade_range(
        sb,
        &logo2,
        OsbEasing::None,
        start_time - 7200.0,
        start_time - 6800.0,
        0.0,
        0.4,
    )?;
    fade_range(
        sb,
        &logo2,
        OsbEasing::None,
        start_time - 7200.0,
        start_time - 6300.0,
        0.4,
        0.0,
    )?;
    move_at(sb, &logo, start_time - 7200.0, position)?;
    scale_range(
        sb,
        &logo,
        OsbEasing::OutBack,
        start_time - 7200.0,
        start_time - 6300.0,
        0.6,
        0.5,
    )?;
    fade_range(
        sb,
        &logo,
        OsbEasing::None,
        start_time - 7200.0,
        start_time - 6300.0,
        0.0,
        1.0,
    )?;
    fade_range(
        sb,
        &logo,
        OsbEasing::None,
        start_time - 1300.0,
        start_time - 800.0,
        1.0,
        0.0,
    )?;

    let s_time = start_time - 9000.0;
    let stop = start_time - 7200.0;
    let particle_layer = get_layer(sb, "trademark particles", OsbLayer::Background)?;
    for _index in 0..50 {
        let sprite = create_sprite(
            sb,
            &particle_layer,
            "sb/trademark/c.png",
            OsbOrigin::Centre,
            0.0,
            0.0,
        )?;
        let radius_start = ri(600.0, 854.0);
        let radius_end = ri(200.0, 400.0);
        let angle = rnd(0.0, std::f64::consts::PI * 2.0);
        let start_pos = v2(
            320.0 + angle.cos() * radius_start,
            240.0 + angle.sin() * radius_start,
        );
        let center = v2(320.0 + angle.cos(), 240.0 + angle.sin());
        let end_pos = v2(
            320.0 + angle.cos() * radius_end,
            240.0 + angle.sin() * radius_end,
        );
        let fade = rnd(0.2, 1.0);
        let particle_scale = rnd(0.1, 0.5);
        let delay = ri(0.0, 2000.0);
        scale_at(sb, &sprite, s_time - 1000.0, particle_scale)?;
        let end_scale = particle_scale * rnd(1.5, 4.0);
        scale_range(
            sb,
            &sprite,
            OsbEasing::None,
            s_time + delay,
            stop,
            particle_scale,
            end_scale,
        )?;
        scale_at(sb, &sprite, stop, particle_scale)?;
        color_at(sb, &sprite, s_time - 1000.0, COLOR.black)?;
        move_range(
            sb,
            &sprite,
            OsbEasing::OutSine,
            s_time - 1000.0,
            s_time + delay,
            start_pos,
            center,
        )?;
        move_range(
            sb,
            &sprite,
            OsbEasing::OutElastic,
            stop,
            stop + 2000.0,
            center,
            end_pos,
        )?;
        let fade_start = s_time - ri(500.0, 1000.0);
        fade_range(sb, &sprite, OsbEasing::None, fade_start, s_time, 0.0, fade)?;
        fade_range(
            sb,
            &sprite,
            OsbEasing::None,
            start_time - 1300.0,
            start_time - 800.0,
            fade,
            0.0,
        )?;
        rotate_at(sb, &mask, stop + 1400.0, deg(20.0))?;
        scale_vec_at(sb, &mask, stop + 1400.0, v2(30.0, logo_height * 0.5 + 30.0))?;
        move_range(
            sb,
            &mask,
            OsbEasing::InOutExpo,
            stop + 1400.0,
            stop + 2900.0,
            v2(320.0 + logo_width / 2.7, 235.0),
            v2(320.0 - logo_width / 2.7, 235.0),
        )?;
        rotate_at(sb, &mask2, stop + 2500.0, deg(100.0))?;
        scale_vec_at(sb, &mask2, stop + 2500.0, v2(30.0, logo_width * 0.5 + 30.0))?;
        move_range(
            sb,
            &mask2,
            OsbEasing::InOutExpo,
            stop + 2500.0,
            stop + 4000.0,
            v2(320.0, 235.0 - logo_height * 0.5),
            v2(320.0, 235.0 + logo_height * 0.5),
        )?;
    }
    Ok(())
}

#[allow(clippy::too_many_arguments)]
fn pulse_out(
    sb: &mut Runtime,
    layer: &osb_sdk::models::LayerHandle,
    hits: &[f64],
    fade_time: f64,
    fade: f64,
    color: Color4,
    additive: bool,
) -> SdkResult<()> {
    for &hit in hits {
        let sprite = create_sprite(sb, layer, "sb/pixel.png", OsbOrigin::Centre, 320.0, 240.0)?;
        if color.r != 1.0 || color.g != 1.0 || color.b != 1.0 {
            color_at(sb, &sprite, hit, color)?;
        }
        if additive {
            additive_range(sb, &sprite, hit, hit + fade_time)?;
        }
        fade_range(
            sb,
            &sprite,
            OsbEasing::None,
            hit,
            hit + fade_time,
            fade,
            0.0,
        )?;
        scale_vec_at(sb, &sprite, hit, v2(WIDTH, HEIGHT))?;
    }
    Ok(())
}

#[allow(clippy::too_many_arguments)]
fn pulse_in(
    sb: &mut Runtime,
    layer: &osb_sdk::models::LayerHandle,
    hits: &[f64],
    fade_time: f64,
    fade: f64,
    color: Color4,
    additive: bool,
) -> SdkResult<()> {
    for &hit in hits {
        let sprite = create_sprite(sb, layer, "sb/pixel.png", OsbOrigin::Centre, 320.0, 240.0)?;
        if color.r != 1.0 || color.g != 1.0 || color.b != 1.0 {
            color_at(sb, &sprite, hit, color)?;
        }
        if additive {
            additive_range(sb, &sprite, hit - fade_time, hit)?;
        }
        fade_range(
            sb,
            &sprite,
            OsbEasing::None,
            hit - fade_time,
            hit,
            0.0,
            fade,
        )?;
        scale_vec_at(sb, &sprite, hit, v2(WIDTH, HEIGHT))?;
    }
    Ok(())
}

/// Authors the full-screen additive pixel pulses on the beat hits.
pub fn author_pulses(sb: &mut Runtime) -> SdkResult<()> {
    seed_rng(0);
    let pulses_layer = get_layer(sb, "pulses", OsbLayer::Overlay)?;
    let foreground = get_layer(sb, "pulses foreground", OsbLayer::Foreground)?;
    pulse_out(
        sb,
        &pulses_layer,
        &[
            73613.0, 88158.0, 103158.0, 219067.0, 233613.0, 248158.0, 277249.0, 291795.0,
        ],
        1000.0,
        0.35,
        COLOR.antique_white,
        true,
    )?;
    pulse_in(
        sb,
        &pulses_layer,
        &[117249.0],
        500.0,
        0.35,
        COLOR.antique_white,
        true,
    )?;
    pulse_out(
        sb,
        &pulses_layer,
        &[117249.0],
        3000.0,
        0.35,
        COLOR.antique_white,
        true,
    )?;
    pulse_out(
        sb,
        &pulses_layer,
        &[175431.0],
        5000.0,
        0.15,
        COLOR.antique_white,
        true,
    )?;
    pulse_out(
        sb,
        &pulses_layer,
        &[189976.0],
        5000.0,
        0.05,
        COLOR.antique_white,
        true,
    )?;
    pulse_in(
        sb,
        &foreground,
        &[59067.0],
        INT_BEAT * 4.0,
        1.0,
        COLOR.white,
        false,
    )?;
    pulse_out(
        sb,
        &foreground,
        &[59067.0],
        INT_BEAT * 4.0,
        0.35,
        COLOR.antique_white,
        true,
    )?;
    pulse_in(
        sb,
        &foreground,
        &[204522.0],
        INT_BEAT * 4.0,
        1.0,
        COLOR.white,
        false,
    )?;
    pulse_out(
        sb,
        &foreground,
        &[204522.0],
        INT_BEAT * 3.0,
        1.0,
        COLOR.white,
        false,
    )?;
    pulse_out(
        sb,
        &pulses_layer,
        &[204522.0],
        INT_BEAT * 3.0,
        0.35,
        COLOR.antique_white,
        true,
    )?;
    Ok(())
}
