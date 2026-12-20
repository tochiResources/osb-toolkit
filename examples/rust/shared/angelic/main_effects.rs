// Live (2D) storyboard effects for the Angelic Layer pipeline.

use osb_sdk::models::{OsbEasing, OsbLayer, OsbOrigin};
use osb_sdk::Runtime;

use super::commands::{
    additive_range, color_at, create_sprite, fade_at, fade_range, get_layer, move_at, move_range,
    rotate_range, scale_at, scale_vec_at,
};
use super::core::{deg, ri, rnd, seed_rng, v2, SdkResult, BEAT, COLOR, HEIGHT, INT_BEAT, WIDTH};

const INTRO_START: f64 = 885.0;
const INTRO_START2: f64 = 26340.0;
const INTRO_END: f64 = 59067.0;
const OUTRO_START: f64 = 291795.0;
const OUTRO_END: f64 = 320885.0;
const KIAI_START: f64 = 204522.0;
const KIAI_END: f64 = 233613.0;
const KIAI_END2: f64 = 262704.0;
const FADE_TIME: f64 = 200.0;
const SMOKE_COUNT: i32 = 100;
const SMOKE_SIZE: f64 = 0.5;
const GODRAYS_WIDTH: f64 = 640.0;
const GODRAYS_ANGLE: f64 = 10.0;
const VIGNETTE_OPACITY: f64 = 0.5;

fn main_background(
    sb: &mut Runtime,
    start: f64,
    end: f64,
    opacity: f64,
    fade_out: bool,
) -> SdkResult<()> {
    let layer = get_layer(sb, "bg", OsbLayer::Background)?;
    let sprite = create_sprite(sb, &layer, "sb/bg.jpg", OsbOrigin::Centre, 320.0, 240.0)?;
    let scale = HEIGHT / 1080.0;
    let real_fade_time = if fade_out { FADE_TIME } else { 0.0 };
    fade_at(sb, &sprite, start, opacity)?;
    fade_range(
        sb,
        &sprite,
        OsbEasing::None,
        end,
        end + real_fade_time,
        opacity,
        0.0,
    )?;
    scale_at(sb, &sprite, start, scale)?;
    Ok(())
}

fn main_girl(
    sb: &mut Runtime,
    start: f64,
    end: f64,
    opacity: f64,
    fade_in: f64,
    layer_name: &str,
    fade_out: bool,
) -> SdkResult<()> {
    let osb_layer = if layer_name == "girl" {
        OsbLayer::Foreground
    } else {
        OsbLayer::Background
    };
    let layer = get_layer(sb, layer_name, osb_layer)?;
    let sprite = create_sprite(
        sb,
        &layer,
        "sb/girl_faded.png",
        OsbOrigin::BottomCentre,
        0.0,
        0.0,
    )?;
    let scale = (HEIGHT / 901.0) * 0.88;
    let real_fade_time = if fade_out { FADE_TIME } else { 0.0 };
    fade_range(
        sb,
        &sprite,
        OsbEasing::None,
        start,
        start + fade_in,
        0.0,
        opacity,
    )?;
    fade_range(
        sb,
        &sprite,
        OsbEasing::None,
        end,
        end + real_fade_time,
        opacity,
        0.0,
    )?;
    scale_at(sb, &sprite, start, scale)?;
    move_at(sb, &sprite, start, v2(350.0, 480.0))?;
    Ok(())
}

#[allow(clippy::too_many_arguments)]
fn main_light_flare_center(
    sb: &mut Runtime,
    start: f64,
    end: f64,
    opacity: f64,
    fade_in: f64,
    scale: f64,
    flicker: bool,
    flicker_intensity: f64,
    fade_out: bool,
) -> SdkResult<()> {
    let layer = get_layer(sb, "flare center", OsbLayer::Foreground)?;
    let sprite = create_sprite(sb, &layer, "sb/flare1.jpg", OsbOrigin::Centre, 0.0, 0.0)?;
    let real_fade_time = if fade_out { FADE_TIME } else { 0.0 };
    additive_range(sb, &sprite, start, end + real_fade_time)?;
    rotate_range(
        sb,
        &sprite,
        OsbEasing::None,
        start,
        end,
        0.0,
        std::f64::consts::PI * 2.0,
    )?;
    if flicker {
        let flicker_end = if end - FADE_TIME > 319295.0 {
            319295.0
        } else {
            end - FADE_TIME
        };
        let mut time = start;
        while time < flicker_end {
            fade_range(
                sb,
                &sprite,
                OsbEasing::None,
                time,
                time + INT_BEAT,
                opacity,
                opacity / flicker_intensity,
            )?;
            time += INT_BEAT;
        }
        fade_range(
            sb,
            &sprite,
            OsbEasing::None,
            end - FADE_TIME,
            end,
            opacity,
            0.0,
        )?;
    } else {
        fade_range(
            sb,
            &sprite,
            OsbEasing::None,
            start,
            start + fade_in,
            0.0,
            opacity,
        )?;
        fade_range(
            sb,
            &sprite,
            OsbEasing::None,
            end,
            end + real_fade_time,
            opacity,
            0.0,
        )?;
    }
    scale_at(sb, &sprite, start, scale)?;
    move_at(sb, &sprite, start, v2(320.0, 200.0))?;
    Ok(())
}

fn main_light_flare_highlight(sb: &mut Runtime, start: f64, end: f64) -> SdkResult<()> {
    let opacity = 0.8;
    let length = end - start;
    let loop_count = (length / BEAT).floor().max(1.0);
    let layer = get_layer(sb, "flare highlight", OsbLayer::Overlay)?;
    let sprite = create_sprite(sb, &layer, "sb/flare2.jpg", OsbOrigin::Centre, 0.0, 0.0)?;
    additive_range(sb, &sprite, start, end)?;
    let _ = sb.start_loop_group(&sprite, start, loop_count)?;
    fade_range(
        sb,
        &sprite,
        OsbEasing::None,
        0.0,
        BEAT,
        opacity,
        opacity * 0.4,
    )?;
    let _ = sb.end_group(&sprite)?;
    scale_at(sb, &sprite, start, 1.5)?;
    move_at(sb, &sprite, start, v2(320.0, 450.0))?;
    Ok(())
}

#[allow(clippy::too_many_arguments)]
fn main_smoke(
    sb: &mut Runtime,
    start: f64,
    end: f64,
    cloud_count: i32,
    divider: f64,
    scale: f64,
    opacity: f64,
    layer_name: &str,
) -> SdkResult<()> {
    let duration = end - start;
    let osb_layer = if layer_name == "smoke top" {
        OsbLayer::Overlay
    } else {
        OsbLayer::Background
    };
    let target = get_layer(sb, layer_name, osb_layer)?;
    for _index in 0..cloud_count {
        let random_fade = rnd(0.05, 0.2) * opacity;
        let randomize_scale = rnd(0.8, 1.5);
        let random_start_time = ri(start, start + (duration / 2.0).floor());
        let random_end_time = ri(
            random_start_time + 10000.0,
            random_start_time + 10000.0 + (duration / divider).floor(),
        );
        let smoke_index = ri(0.0, 8.0) as i32;
        let sprite = create_sprite(
            sb,
            &target,
            &format!("sb/smoke/s{smoke_index}.png"),
            OsbOrigin::Centre,
            0.0,
            0.0,
        )?;
        additive_range(sb, &sprite, random_start_time, random_end_time)?;
        color_at(sb, &sprite, random_start_time, COLOR.smoke)?;
        scale_at(sb, &sprite, random_start_time, scale * randomize_scale)?;
        fade_range(
            sb,
            &sprite,
            OsbEasing::None,
            random_start_time,
            random_start_time + 2000.0,
            0.0,
            random_fade,
        )?;
        if random_end_time < end {
            fade_range(
                sb,
                &sprite,
                OsbEasing::None,
                random_end_time - 2000.0,
                random_end_time,
                random_fade,
                0.0,
            )?;
        } else {
            fade_range(
                sb,
                &sprite,
                OsbEasing::None,
                end,
                end + 1000.0,
                random_fade,
                0.0,
            )?;
        }
        let y = ri(300.0, 500.0);
        let start_x = ri(-107.0, 747.0);
        let end_x = ri(-107.0, 747.0);
        move_range(
            sb,
            &sprite,
            OsbEasing::None,
            random_start_time,
            random_end_time,
            v2(start_x, y),
            v2(end_x, y),
        )?;
    }
    Ok(())
}

fn main_vignette(
    sb: &mut Runtime,
    start: f64,
    end: f64,
    fade_in_time: f64,
    fade_out_time: f64,
) -> SdkResult<()> {
    let layer = get_layer(sb, "vignette", OsbLayer::Overlay)?;
    let sprite = create_sprite(
        sb,
        &layer,
        "sb/vignette.png",
        OsbOrigin::Centre,
        320.0,
        240.0,
    )?;
    fade_range(
        sb,
        &sprite,
        OsbEasing::None,
        start,
        start + fade_in_time,
        0.0,
        VIGNETTE_OPACITY,
    )?;
    fade_range(
        sb,
        &sprite,
        OsbEasing::None,
        end - fade_out_time,
        end,
        VIGNETTE_OPACITY,
        0.0,
    )?;
    scale_vec_at(sb, &sprite, start, v2(WIDTH / 1920.0, HEIGHT / 1080.0))?;
    Ok(())
}

fn main_god_rays(sb: &mut Runtime, start: f64, end: f64, layer_name: &str) -> SdkResult<()> {
    let light_count = 4.0;
    let length = end - start;
    let duration = ri(8000.0, 16000.0);
    for index in 0..4 {
        let pos_x = (GODRAYS_WIDTH / light_count).trunc();
        let pos_x_offset = (854.0 - GODRAYS_WIDTH).abs() / 2.0;
        let rotation_start = deg(90.0 + ri(-GODRAYS_ANGLE, GODRAYS_ANGLE));
        let rotation_end = deg(90.0 + ri(-GODRAYS_ANGLE * 2.0, GODRAYS_ANGLE));
        let layer = get_layer(sb, layer_name, OsbLayer::Foreground)?;
        let sprite = create_sprite(
            sb,
            &layer,
            "sb/godray.png",
            OsbOrigin::CentreLeft,
            pos_x_offset + pos_x * index as f64,
            -50.0,
        )?;
        scale_vec_at(sb, &sprite, start, v2(0.5 * 1.5, 1.0 * 1.5))?;
        additive_range(sb, &sprite, start, end)?;
        fade_range(
            sb,
            &sprite,
            OsbEasing::None,
            start,
            start + FADE_TIME,
            0.0,
            0.35,
        )?;
        fade_range(
            sb,
            &sprite,
            OsbEasing::None,
            end - FADE_TIME,
            end,
            0.35,
            0.0,
        )?;
        color_at(sb, &sprite, start, COLOR.white)?;
        let _ = sb.start_loop_group(&sprite, start, (length / duration).trunc())?;
        rotate_range(
            sb,
            &sprite,
            OsbEasing::InOutSine,
            0.0,
            duration / 2.0,
            rotation_start,
            rotation_end,
        )?;
        rotate_range(
            sb,
            &sprite,
            OsbEasing::InOutSine,
            duration / 2.0,
            duration,
            rotation_end,
            rotation_start,
        )?;
        let _ = sb.end_group(&sprite)?;
    }
    Ok(())
}

/// Authors the main background, overlays, smoke, god rays and flares.
pub fn author_main(sb: &mut Runtime) -> SdkResult<()> {
    seed_rng(0);
    let main_layer = get_layer(sb, "main", OsbLayer::Background)?;
    let centered = create_sprite(
        sb,
        &main_layer,
        "centered.jpg",
        OsbOrigin::Centre,
        320.0,
        240.0,
    )?;
    fade_at(sb, &centered, 0.0, 0.0)?;

    main_background(sb, INTRO_START, INTRO_END, 0.1, false)?;
    main_background(sb, KIAI_START, KIAI_END2, 1.0, true)?;
    main_background(sb, OUTRO_START, OUTRO_END, 0.1, true)?;
    main_girl(sb, INTRO_START, INTRO_END, 0.3, 3000.0, "girl intro", false)?;
    main_girl(sb, KIAI_START, KIAI_END2, 1.0, 0.0, "girl", true)?;
    main_girl(sb, OUTRO_START, OUTRO_END, 0.3, 0.0, "girl", true)?;
    main_light_flare_center(
        sb,
        INTRO_START,
        INTRO_END,
        0.8,
        3000.0,
        0.5,
        false,
        1.5,
        false,
    )?;
    main_light_flare_center(sb, KIAI_START, KIAI_END2, 0.3, 0.0, 1.0, false, 1.5, true)?;
    main_light_flare_center(sb, OUTRO_START, OUTRO_END, 0.8, 0.0, 0.5, true, 1.5, true)?;
    main_light_flare_highlight(sb, KIAI_START, KIAI_END)?;
    main_smoke(
        sb,
        INTRO_START2,
        INTRO_END,
        SMOKE_COUNT,
        4.0,
        SMOKE_SIZE,
        0.6,
        "smoke top",
    )?;
    main_smoke(
        sb,
        KIAI_START,
        KIAI_END2,
        SMOKE_COUNT,
        4.0,
        SMOKE_SIZE * 2.0,
        1.0,
        "smoke bottom",
    )?;
    main_smoke(
        sb,
        KIAI_START,
        KIAI_END2,
        SMOKE_COUNT,
        4.0,
        SMOKE_SIZE,
        1.0,
        "smoke top",
    )?;
    main_god_rays(sb, KIAI_START, KIAI_END2, "godrays")?;
    main_vignette(sb, KIAI_START, KIAI_END2, INT_BEAT * 3.0, FADE_TIME)?;
    main_vignette(sb, OUTRO_START, OUTRO_END, INT_BEAT * 2.0, FADE_TIME)?;
    Ok(())
}
