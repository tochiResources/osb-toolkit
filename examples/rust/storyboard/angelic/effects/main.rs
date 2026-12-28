// Live 2D main effect for the Angelic Layer pipeline: background swaps,
// flares, god rays, smoke and the vignette.

use osb_sdk::models::{CommandRequestKind, CommandValue, OsbEasing, OsbLayer, OsbOrigin, Vector2};

use osb_sdk::osb_client::{
    CommandOptions, CreateSpriteOptions, Generator, LayerHandleOptions, RandomIntOptions,
    StartLoopGroupOptions, StoryboardField,
};

use super::super::beatmap::{SMOKE, WHITE};

// Section times in milliseconds: the intro, the kiai sections and the outro.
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

// The background image, scaled from its 1080p source to the playfield height.
fn background(
    generator: &mut Generator,
    start: f64,
    end: f64,
    opacity: f64,
    fade_out: bool,
) -> Result<(), osb_sdk::Error> {
    let mut layer = generator.get_layer(LayerHandleOptions {
        name: Some("bg".to_string()),
        osb_layer: Some(OsbLayer::Background),
        index: None,
    })?;

    let mut sprite = layer.create_sprite(CreateSpriteOptions {
        path: "sb/bg.jpg".to_string(),
        origin: OsbOrigin::Centre,
        position: None,
        layer: None,
    })?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Move,
        start_time: start,
        end_time: start,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
        end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
        parameter: None,
    })?;

    let scale = StoryboardField::HEIGHT / 1080.0;
    let real_fade_time = if fade_out { FADE_TIME } else { 0.0 };

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: start,
        end_time: start,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(opacity)),
        end: Some(CommandValue::scalar(opacity)),
        parameter: None,
    })?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: end,
        end_time: end + real_fade_time,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(opacity)),
        end: Some(CommandValue::scalar(0.0)),
        parameter: None,
    })?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Scale,
        start_time: start,
        end_time: start,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(scale)),
        end: Some(CommandValue::scalar(scale)),
        parameter: None,
    })?;

    Ok(())
}

#[allow(clippy::too_many_arguments)]

// The character art, anchored at the bottom. The intro copy sits on a background layer so the flare
// draws over it.
fn girl(
    generator: &mut Generator,
    start: f64,
    end: f64,
    opacity: f64,
    fade_in: f64,
    layer_name: &str,
    fade_out: bool,
) -> Result<(), osb_sdk::Error> {
    let osb_layer = if layer_name == "girl" {
        OsbLayer::Foreground
    } else {
        OsbLayer::Background
    };

    let mut layer = generator.get_layer(LayerHandleOptions {
        name: Some(layer_name.to_string()),
        osb_layer: Some(osb_layer),
        index: None,
    })?;

    let mut sprite = layer.create_sprite(CreateSpriteOptions {
        path: "sb/girl_faded.png".to_string(),
        origin: OsbOrigin::BottomCentre,
        position: None,
        layer: None,
    })?;

    let scale = (StoryboardField::HEIGHT / 901.0) * 0.88;
    let real_fade_time = if fade_out { FADE_TIME } else { 0.0 };

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: start,
        end_time: start + fade_in,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(0.0)),
        end: Some(CommandValue::scalar(opacity)),
        parameter: None,
    })?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: end,
        end_time: end + real_fade_time,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(opacity)),
        end: Some(CommandValue::scalar(0.0)),
        parameter: None,
    })?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Scale,
        start_time: start,
        end_time: start,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(scale)),
        end: Some(CommandValue::scalar(scale)),
        parameter: None,
    })?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Move,
        start_time: start,
        end_time: start,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::vector2(Vector2::new(350.0, 480.0))),
        end: Some(CommandValue::vector2(Vector2::new(350.0, 480.0))),
        parameter: None,
    })?;

    Ok(())
}

#[allow(clippy::too_many_arguments)]

// A flare that turns once over its window. With `flicker`, it dims on every beat instead of fading
// in.
fn light_flare_center(
    generator: &mut Generator,
    start: f64,
    end: f64,
    opacity: f64,
    fade_in: f64,
    scale: f64,
    flicker: bool,
    flicker_intensity: f64,
    fade_out: bool,
) -> Result<(), osb_sdk::Error> {
    let time_step = if flicker {
        generator.beat_duration_at(start)?.trunc()
    } else {
        0.0
    };

    let mut layer = generator.get_layer(LayerHandleOptions {
        name: Some("flare center".to_string()),
        osb_layer: Some(OsbLayer::Foreground),
        index: None,
    })?;

    let mut sprite = layer.create_sprite(CreateSpriteOptions {
        path: "sb/flare1.jpg".to_string(),
        origin: OsbOrigin::Centre,
        position: None,
        layer: None,
    })?;

    let real_fade_time = if fade_out { FADE_TIME } else { 0.0 };

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Additive,
        start_time: start,
        end_time: end + real_fade_time,
        easing: Some(OsbEasing::None.into()),
        start: None,
        end: None,
        parameter: None,
    })?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Rotate,
        start_time: start,
        end_time: end,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(0.0)),
        end: Some(CommandValue::scalar(std::f64::consts::PI * 2.0)),
        parameter: None,
    })?;

    if flicker {
        let flicker_end = if end - FADE_TIME > 319295.0 {
            319295.0
        } else {
            end - FADE_TIME
        };

        let mut time = start;

        while time < flicker_end {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Fade,
                start_time: time,
                end_time: time + time_step,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(opacity)),
                end: Some(CommandValue::scalar(opacity / flicker_intensity)),
                parameter: None,
            })?;

            time += time_step;
        }

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: end - FADE_TIME,
            end_time: end,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(opacity)),
            end: Some(CommandValue::scalar(0.0)),
            parameter: None,
        })?;
    } else {
        sprite.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: start,
            end_time: start + fade_in,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.0)),
            end: Some(CommandValue::scalar(opacity)),
            parameter: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: end,
            end_time: end + real_fade_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(opacity)),
            end: Some(CommandValue::scalar(0.0)),
            parameter: None,
        })?;
    }

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Scale,
        start_time: start,
        end_time: start,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(scale)),
        end: Some(CommandValue::scalar(scale)),
        parameter: None,
    })?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Move,
        start_time: start,
        end_time: start,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::vector2(Vector2::new(320.0, 200.0))),
        end: Some(CommandValue::vector2(Vector2::new(320.0, 200.0))),
        parameter: None,
    })?;

    Ok(())
}

// A flare that pulses once per beat: a loop group repeats one fade for the length of the window.
fn light_flare_highlight(
    generator: &mut Generator,
    start: f64,
    end: f64,
) -> Result<(), osb_sdk::Error> {
    let opacity = 0.8;
    let length = end - start;
    let beat_duration = generator.beat_duration_at(start)?;
    let loop_count = (length / beat_duration).floor().max(1.0);

    let mut layer = generator.get_layer(LayerHandleOptions {
        name: Some("flare highlight".to_string()),
        osb_layer: Some(OsbLayer::Overlay),
        index: None,
    })?;

    let mut sprite = layer.create_sprite(CreateSpriteOptions {
        path: "sb/flare2.jpg".to_string(),
        origin: OsbOrigin::Centre,
        position: None,
        layer: None,
    })?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Additive,
        start_time: start,
        end_time: end,
        easing: Some(OsbEasing::None.into()),
        start: None,
        end: None,
        parameter: None,
    })?;

    sprite.start_loop_group(StartLoopGroupOptions::new(start, loop_count))?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: 0.0,
        end_time: beat_duration,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(opacity)),
        end: Some(CommandValue::scalar(opacity * 0.4)),
        parameter: None,
    })?;

    sprite.end_group()?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Scale,
        start_time: start,
        end_time: start,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(1.5)),
        end: Some(CommandValue::scalar(1.5)),
        parameter: None,
    })?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Move,
        start_time: start,
        end_time: start,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::vector2(Vector2::new(320.0, 450.0))),
        end: Some(CommandValue::vector2(Vector2::new(320.0, 450.0))),
        parameter: None,
    })?;

    Ok(())
}

#[allow(clippy::too_many_arguments)]

// Smoke clouds: each gets a random texture, size, opacity, height and drift across the screen,
// starting in the first half of the window.
fn smoke(
    generator: &mut Generator,
    start: f64,
    end: f64,
    cloud_count: i32,
    divider: f64,
    scale: f64,
    opacity: f64,
    layer_name: &str,
) -> Result<(), osb_sdk::Error> {
    let duration = end - start;

    let osb_layer = if layer_name == "smoke top" {
        OsbLayer::Overlay
    } else {
        OsbLayer::Background
    };

    for _ in 0..cloud_count {
        let target = LayerHandleOptions {
            name: Some(layer_name.to_string()),
            osb_layer: Some(osb_layer),
            index: None,
        };

        let random_fade = generator.random((0.05, 0.2))? * opacity;
        let randomize_scale = generator.random((0.8, 1.5))?;

        let random_start_time = generator.random_int(RandomIntOptions::new(
            start as i32,
            (start + (duration / 2.0).floor()) as i32,
        ))?;

        let random_start_time = random_start_time.value as f64;

        let random_end_time = generator.random_int(RandomIntOptions::new(
            (random_start_time + 10000.0) as i32,
            (random_start_time + 10000.0 + (duration / divider).floor()) as i32,
        ))?;

        let random_end_time = random_end_time.value as f64;
        let smoke_index = generator.random_int(RandomIntOptions::new(0, 8))?.value;
        let y = generator.random_int(RandomIntOptions::new(300, 500))?.value as f64;

        let start_x = generator
            .random_int(RandomIntOptions::new(-107, 747))?
            .value as f64;

        let end_x = generator
            .random_int(RandomIntOptions::new(-107, 747))?
            .value as f64;

        let mut target = generator.get_layer(target)?;

        let mut sprite = target.create_sprite(CreateSpriteOptions {
            path: format!("sb/smoke/s{smoke_index}.png"),
            origin: OsbOrigin::Centre,
            position: None,
            layer: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Additive,
            start_time: random_start_time,
            end_time: random_end_time,
            easing: Some(OsbEasing::None.into()),
            start: None,
            end: None,
            parameter: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Color,
            start_time: random_start_time,
            end_time: random_start_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::color(SMOKE)),
            end: Some(CommandValue::color(SMOKE)),
            parameter: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Scale,
            start_time: random_start_time,
            end_time: random_start_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(scale * randomize_scale)),
            end: Some(CommandValue::scalar(scale * randomize_scale)),
            parameter: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: random_start_time,
            end_time: random_start_time + 2000.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.0)),
            end: Some(CommandValue::scalar(random_fade)),
            parameter: None,
        })?;

        if random_end_time < end {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Fade,
                start_time: random_end_time - 2000.0,
                end_time: random_end_time,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(random_fade)),
                end: Some(CommandValue::scalar(0.0)),
                parameter: None,
            })?;
        } else {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Fade,
                start_time: end,
                end_time: end + 1000.0,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(random_fade)),
                end: Some(CommandValue::scalar(0.0)),
                parameter: None,
            })?;
        }

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Move,
            start_time: random_start_time,
            end_time: random_end_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::vector2(Vector2::new(start_x, y))),
            end: Some(CommandValue::vector2(Vector2::new(end_x, y))),
            parameter: None,
        })?;
    }

    Ok(())
}

// Darkened screen edges, stretched to the widescreen playfield.
fn vignette(
    generator: &mut Generator,
    start: f64,
    end: f64,
    fade_in_time: f64,
    fade_out_time: f64,
) -> Result<(), osb_sdk::Error> {
    let mut layer = generator.get_layer(LayerHandleOptions {
        name: Some("vignette".to_string()),
        osb_layer: Some(OsbLayer::Overlay),
        index: None,
    })?;

    let mut sprite = layer.create_sprite(CreateSpriteOptions {
        path: "sb/vignette.png".to_string(),
        origin: OsbOrigin::Centre,
        position: None,
        layer: None,
    })?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Move,
        start_time: start,
        end_time: start,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
        end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
        parameter: None,
    })?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: start,
        end_time: start + fade_in_time,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(0.0)),
        end: Some(CommandValue::scalar(VIGNETTE_OPACITY)),
        parameter: None,
    })?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: end - fade_out_time,
        end_time: end,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(VIGNETTE_OPACITY)),
        end: Some(CommandValue::scalar(0.0)),
        parameter: None,
    })?;

    sprite.command(CommandOptions {
        kind: CommandRequestKind::ScaleVec,
        start_time: start,
        end_time: start,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::vector2(Vector2::new(
            StoryboardField::WIDTH_WIDESCREEN / 1920.0,
            StoryboardField::HEIGHT / 1080.0,
        ))),

        end: Some(CommandValue::vector2(Vector2::new(
            StoryboardField::WIDTH_WIDESCREEN / 1920.0,
            StoryboardField::HEIGHT / 1080.0,
        ))),

        parameter: None,
    })?;

    Ok(())
}

// Light rays hanging from the top edge, swinging side to side in a loop.
fn god_rays(
    generator: &mut Generator,
    start: f64,
    end: f64,
    layer_name: &str,
) -> Result<(), osb_sdk::Error> {
    let light_count = 4.0;
    let length = end - start;

    let duration = generator
        .random_int(RandomIntOptions::new(8000, 16000))?
        .value as f64;

    for index in 0..4 {
        let pos_x = (GODRAYS_WIDTH / light_count).trunc();
        let pos_x_offset = (854.0 - GODRAYS_WIDTH).abs() / 2.0;

        let rotation_start = (90.0
            + generator
                .random_int(RandomIntOptions::new(
                    -GODRAYS_ANGLE as i32,
                    GODRAYS_ANGLE as i32,
                ))?
                .value as f64)
            .to_radians();

        let rotation_end = (90.0
            + generator
                .random_int(RandomIntOptions::new(
                    -GODRAYS_ANGLE as i32 * 2,
                    GODRAYS_ANGLE as i32,
                ))?
                .value as f64)
            .to_radians();

        let mut layer = generator.get_layer(LayerHandleOptions {
            name: Some(layer_name.to_string()),
            osb_layer: Some(OsbLayer::Foreground),
            index: None,
        })?;

        let mut sprite = layer.create_sprite(CreateSpriteOptions {
            path: "sb/godray.png".to_string(),
            origin: OsbOrigin::CentreLeft,
            position: None,
            layer: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Move,
            start_time: start,
            end_time: start,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::vector2(Vector2::new(
                pos_x_offset + pos_x * index as f64,
                -50.0,
            ))),

            end: Some(CommandValue::vector2(Vector2::new(
                pos_x_offset + pos_x * index as f64,
                -50.0,
            ))),

            parameter: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::ScaleVec,
            start_time: start,
            end_time: start,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::vector2(Vector2::new(0.75, 1.5))),
            end: Some(CommandValue::vector2(Vector2::new(0.75, 1.5))),
            parameter: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Additive,
            start_time: start,
            end_time: end,
            easing: Some(OsbEasing::None.into()),
            start: None,
            end: None,
            parameter: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: start,
            end_time: start + FADE_TIME,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.0)),
            end: Some(CommandValue::scalar(0.35)),
            parameter: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: end - FADE_TIME,
            end_time: end,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.35)),
            end: Some(CommandValue::scalar(0.0)),
            parameter: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Color,
            start_time: start,
            end_time: start,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::color(WHITE)),
            end: Some(CommandValue::color(WHITE)),
            parameter: None,
        })?;

        sprite.start_loop_group(StartLoopGroupOptions::new(
            start,
            (length / duration).trunc(),
        ))?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Rotate,
            start_time: 0.0,
            end_time: duration / 2.0,
            easing: Some(OsbEasing::InOutSine.into()),
            start: Some(CommandValue::scalar(rotation_start)),
            end: Some(CommandValue::scalar(rotation_end)),
            parameter: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Rotate,
            start_time: duration / 2.0,
            end_time: duration,
            easing: Some(OsbEasing::InOutSine.into()),
            start: Some(CommandValue::scalar(rotation_end)),
            end: Some(CommandValue::scalar(rotation_start)),
            parameter: None,
        })?;

        sprite.end_group()?;
    }

    Ok(())
}

/// Authors the main background, overlays, smoke, god rays and flares.
pub fn add_main(generator: &mut Generator) -> Result<(), osb_sdk::Error> {
    generator.seed(0)?;

    let mut main_layer = generator.get_layer(LayerHandleOptions {
        name: Some("main".to_string()),
        osb_layer: Some(OsbLayer::Background),
        index: None,
    })?;

    let mut centered = main_layer.create_sprite(CreateSpriteOptions {
        path: "centered.jpg".to_string(),
        origin: OsbOrigin::Centre,
        position: None,
        layer: None,
    })?;

    centered.command(CommandOptions {
        kind: CommandRequestKind::Move,
        start_time: 0.0,
        end_time: 0.0,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
        end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
        parameter: None,
    })?;

    centered.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: 0.0,
        end_time: 0.0,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(0.0)),
        end: Some(CommandValue::scalar(0.0)),
        parameter: None,
    })?;

    drop(centered);
    drop(main_layer);

    background(generator, INTRO_START, INTRO_END, 0.1, false)?;
    background(generator, KIAI_START, KIAI_END2, 1.0, true)?;
    background(generator, OUTRO_START, OUTRO_END, 0.1, true)?;

    girl(
        generator,
        INTRO_START,
        INTRO_END,
        0.3,
        3000.0,
        "girl intro",
        false,
    )?;

    girl(generator, KIAI_START, KIAI_END2, 1.0, 0.0, "girl", true)?;
    girl(generator, OUTRO_START, OUTRO_END, 0.3, 0.0, "girl", true)?;

    light_flare_center(
        generator,
        INTRO_START,
        INTRO_END,
        0.8,
        3000.0,
        0.5,
        false,
        1.5,
        false,
    )?;

    light_flare_center(
        generator, KIAI_START, KIAI_END2, 0.3, 0.0, 1.0, false, 1.5, true,
    )?;

    light_flare_center(
        generator,
        OUTRO_START,
        OUTRO_END,
        0.8,
        0.0,
        0.5,
        true,
        1.5,
        true,
    )?;

    light_flare_highlight(generator, KIAI_START, KIAI_END)?;

    smoke(
        generator,
        INTRO_START2,
        INTRO_END,
        SMOKE_COUNT,
        4.0,
        SMOKE_SIZE,
        0.6,
        "smoke top",
    )?;

    smoke(
        generator,
        KIAI_START,
        KIAI_END2,
        SMOKE_COUNT,
        4.0,
        SMOKE_SIZE * 2.0,
        1.0,
        "smoke bottom",
    )?;

    smoke(
        generator,
        KIAI_START,
        KIAI_END2,
        SMOKE_COUNT,
        4.0,
        SMOKE_SIZE,
        1.0,
        "smoke top",
    )?;

    god_rays(generator, KIAI_START, KIAI_END2, "godrays")?;
    let beat_duration = generator.beat_duration_at(204522.0)?.trunc();

    vignette(
        generator,
        KIAI_START,
        KIAI_END2,
        beat_duration * 3.0,
        FADE_TIME,
    )?;

    vignette(
        generator,
        OUTRO_START,
        OUTRO_END,
        beat_duration * 2.0,
        FADE_TIME,
    )?;

    Ok(())
}
