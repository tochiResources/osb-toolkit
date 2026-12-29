// Full-screen additive pixel pulses for the Angelic Layer pipeline.

use osb_sdk::models::{
    Color4, CommandRequestKind, CommandValue, OsbEasing, OsbLayer, OsbOrigin, Vector2,
};

use osb_sdk::osb_client::{
    CommandOptions, CreateSpriteOptions, Generator, LayerHandleOptions, StoryboardField,
};

use super::super::beatmap::ANTIQUE_WHITE;

// A full-screen flash on each hit time that fades out.
fn pulse_out(
    generator: &mut Generator,
    layer_name: &str,
    osb_layer: OsbLayer,
    hits: &[f64],
    fade_time: f64,
    fade: f64,
    color: Color4,
    additive: bool,
) -> Result<(), osb_sdk::Error> {
    let mut layer = generator.get_layer(LayerHandleOptions {
        name: Some(layer_name.to_string()),
        osb_layer: Some(osb_layer),
        index: None,
    })?;

    for &hit in hits {
        let mut sprite = layer.create_sprite(CreateSpriteOptions {
            path: "sb/pixel.png".to_string(),
            origin: OsbOrigin::Centre,
            position: None,
            layer: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Move,
            start_time: hit,
            end_time: hit,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
            end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
            parameter: None,
        })?;

        if color.r != 1.0 || color.g != 1.0 || color.b != 1.0 {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Color,
                start_time: hit,
                end_time: hit,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::color(color)),
                end: Some(CommandValue::color(color)),
                parameter: None,
            })?;
        }

        if additive {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Additive,
                start_time: hit,
                end_time: hit + fade_time,
                easing: Some(OsbEasing::None.into()),
                start: None,
                end: None,
                parameter: None,
            })?;
        }

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: hit,
            end_time: hit + fade_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(fade)),
            end: Some(CommandValue::scalar(0.0)),
            parameter: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::ScaleVec,
            start_time: hit,
            end_time: hit,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::vector2(Vector2::new(
                StoryboardField::WIDTH_WIDESCREEN,
                StoryboardField::HEIGHT,
            ))),

            end: Some(CommandValue::vector2(Vector2::new(
                StoryboardField::WIDTH_WIDESCREEN,
                StoryboardField::HEIGHT,
            ))),

            parameter: None,
        })?;
    }

    Ok(())
}

// A full-screen glow that fades in and ends on each hit time.
fn pulse_in(
    generator: &mut Generator,
    layer_name: &str,
    osb_layer: OsbLayer,
    hits: &[f64],
    fade_time: f64,
    fade: f64,
    color: Color4,
    additive: bool,
) -> Result<(), osb_sdk::Error> {
    let mut layer = generator.get_layer(LayerHandleOptions {
        name: Some(layer_name.to_string()),
        osb_layer: Some(osb_layer),
        index: None,
    })?;

    for &hit in hits {
        let mut sprite = layer.create_sprite(CreateSpriteOptions {
            path: "sb/pixel.png".to_string(),
            origin: OsbOrigin::Centre,
            position: None,
            layer: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Move,
            start_time: hit - fade_time,
            end_time: hit - fade_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
            end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
            parameter: None,
        })?;

        if color.r != 1.0 || color.g != 1.0 || color.b != 1.0 {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Color,
                start_time: hit,
                end_time: hit,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::color(color)),
                end: Some(CommandValue::color(color)),
                parameter: None,
            })?;
        }

        if additive {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Additive,
                start_time: hit - fade_time,
                end_time: hit,
                easing: Some(OsbEasing::None.into()),
                start: None,
                end: None,
                parameter: None,
            })?;
        }

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: hit - fade_time,
            end_time: hit,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.0)),
            end: Some(CommandValue::scalar(fade)),
            parameter: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::ScaleVec,
            start_time: hit,
            end_time: hit,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::vector2(Vector2::new(
                StoryboardField::WIDTH_WIDESCREEN,
                StoryboardField::HEIGHT,
            ))),

            end: Some(CommandValue::vector2(Vector2::new(
                StoryboardField::WIDTH_WIDESCREEN,
                StoryboardField::HEIGHT,
            ))),

            parameter: None,
        })?;
    }

    Ok(())
}

/// Authors the full-screen additive pixel pulses on the beat hits.
pub fn add_pulses(generator: &mut Generator) -> Result<(), osb_sdk::Error> {
    generator.seed(0)?;
    let beat_duration = generator.beat_duration_at(204522.0)?.trunc();

    pulse_out(
        generator,
        "pulses",
        OsbLayer::Overlay,
        &[
            73613.0, 88158.0, 103158.0, 219067.0, 233613.0, 248158.0, 277249.0, 291795.0,
        ],
        1000.0,
        0.35,
        ANTIQUE_WHITE,
        true,
    )?;

    pulse_in(
        generator,
        "pulses",
        OsbLayer::Overlay,
        &[117249.0],
        500.0,
        0.35,
        ANTIQUE_WHITE,
        true,
    )?;

    pulse_out(
        generator,
        "pulses",
        OsbLayer::Overlay,
        &[117249.0],
        3000.0,
        0.35,
        ANTIQUE_WHITE,
        true,
    )?;

    pulse_out(
        generator,
        "pulses",
        OsbLayer::Overlay,
        &[175431.0],
        5000.0,
        0.15,
        ANTIQUE_WHITE,
        true,
    )?;

    pulse_out(
        generator,
        "pulses",
        OsbLayer::Overlay,
        &[189976.0],
        5000.0,
        0.05,
        ANTIQUE_WHITE,
        true,
    )?;

    pulse_in(
        generator,
        "pulses foreground",
        OsbLayer::Foreground,
        &[59067.0],
        beat_duration * 4.0,
        1.0,
        Color4::WHITE,
        false,
    )?;

    pulse_out(
        generator,
        "pulses foreground",
        OsbLayer::Foreground,
        &[59067.0],
        beat_duration * 4.0,
        0.35,
        ANTIQUE_WHITE,
        true,
    )?;

    pulse_in(
        generator,
        "pulses foreground",
        OsbLayer::Foreground,
        &[204522.0],
        beat_duration * 4.0,
        1.0,
        Color4::WHITE,
        false,
    )?;

    pulse_out(
        generator,
        "pulses foreground",
        OsbLayer::Foreground,
        &[204522.0],
        beat_duration * 3.0,
        1.0,
        Color4::WHITE,
        false,
    )?;

    pulse_out(
        generator,
        "pulses",
        OsbLayer::Overlay,
        &[204522.0],
        beat_duration * 3.0,
        0.35,
        ANTIQUE_WHITE,
        true,
    )?;

    Ok(())
}
