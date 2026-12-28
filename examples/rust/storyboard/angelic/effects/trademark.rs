// Intro trademark card, orbiting particles and mask sweeps for the Angelic
// Layer pipeline.

use osb_sdk::models::{
    Color4, CommandRequestKind, CommandValue, OsbEasing, OsbLayer, OsbOrigin, Vector2,
};

use osb_sdk::osb_client::{
    CommandOptions, CreateSampleOptions, CreateSpriteOptions, Generator, LayerHandleOptions,
    LayerObjectOptions, RandomIntOptions,
};

pub fn add_trademark(generator: &mut Generator) -> Result<(), osb_sdk::Error> {
    generator.seed(0)?;

    let layer_options = || LayerHandleOptions {
        name: Some("trademark".to_string()),
        osb_layer: Some(OsbLayer::Background),
        index: None,
    };

    let start_time = 0.0;
    let logo_width = 258.0;
    let logo_height = 120.0;

    {
        let mut layer = generator.get_layer(layer_options())?;

        let mut bg = layer.create_sprite(CreateSpriteOptions {
            path: "sb/trademark/p.png".to_string(),
            origin: OsbOrigin::Centre,
            position: None,
            layer: None,
        })?;

        bg.command(CommandOptions {
            kind: CommandRequestKind::Move,
            start_time: start_time - 10000.0,
            end_time: start_time - 10000.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
            end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
            parameter: None,
        })?;

        bg.command(CommandOptions {
            kind: CommandRequestKind::ScaleVec,
            start_time: start_time - 10000.0,
            end_time: start_time - 10000.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::vector2(Vector2::new(
                osb_sdk::StoryboardField::WIDTH_WIDESCREEN,
                osb_sdk::StoryboardField::HEIGHT,
            ))),

            end: Some(CommandValue::vector2(Vector2::new(
                osb_sdk::StoryboardField::WIDTH_WIDESCREEN,
                osb_sdk::StoryboardField::HEIGHT,
            ))),

            parameter: None,
        })?;

        bg.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: start_time - 10000.0,
            end_time: start_time - 9000.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.0)),
            end: Some(CommandValue::scalar(1.0)),
            parameter: None,
        })?;

        bg.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: start_time - 800.0,
            end_time: start_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(1.0)),
            end: Some(CommandValue::scalar(0.0)),
            parameter: None,
        })?;
    }

    {
        let mut layer = generator.get_layer(layer_options())?;

        let mut logo = layer.create_sprite(CreateSpriteOptions {
            path: "sb/trademark/tochi.png".to_string(),
            origin: OsbOrigin::Centre,
            position: None,
            layer: None,
        })?;

        logo.command(CommandOptions {
            kind: CommandRequestKind::Move,
            start_time: start_time - 7200.0,
            end_time: start_time - 7200.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
            end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
            parameter: None,
        })?;

        logo.command(CommandOptions {
            kind: CommandRequestKind::Scale,
            start_time: start_time - 7200.0,
            end_time: start_time - 6300.0,
            easing: Some(OsbEasing::OutBack.into()),
            start: Some(CommandValue::scalar(0.6)),
            end: Some(CommandValue::scalar(0.5)),
            parameter: None,
        })?;

        logo.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: start_time - 7200.0,
            end_time: start_time - 6300.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.0)),
            end: Some(CommandValue::scalar(1.0)),
            parameter: None,
        })?;

        logo.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: start_time - 1300.0,
            end_time: start_time - 800.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(1.0)),
            end: Some(CommandValue::scalar(0.0)),
            parameter: None,
        })?;
    }

    {
        let mut layer = generator.get_layer(layer_options())?;

        // The logo, a shadow copy behind it and two masks that wipe across it.
        let mut logo2 = layer.create_sprite(CreateSpriteOptions {
            path: "sb/trademark/tochi2.png".to_string(),
            origin: OsbOrigin::Centre,
            position: None,
            layer: None,
        })?;

        logo2.command(CommandOptions {
            kind: CommandRequestKind::Move,
            start_time: start_time - 7200.0,
            end_time: start_time - 7200.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
            end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
            parameter: None,
        })?;

        logo2.command(CommandOptions {
            kind: CommandRequestKind::Color,
            start_time: start_time - 7200.0,
            end_time: start_time - 7200.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::color(Color4::BLACK)),
            end: Some(CommandValue::color(Color4::BLACK)),
            parameter: None,
        })?;

        logo2.command(CommandOptions {
            kind: CommandRequestKind::Scale,
            start_time: start_time - 7200.0,
            end_time: start_time - 6300.0,
            easing: Some(OsbEasing::OutSine.into()),
            start: Some(CommandValue::scalar(0.4)),
            end: Some(CommandValue::scalar(0.5)),
            parameter: None,
        })?;

        logo2.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: start_time - 7200.0,
            end_time: start_time - 6800.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.0)),
            end: Some(CommandValue::scalar(0.4)),
            parameter: None,
        })?;

        logo2.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: start_time - 7200.0,
            end_time: start_time - 6300.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.4)),
            end: Some(CommandValue::scalar(0.0)),
            parameter: None,
        })?;
    }

    {
        let mut layer = generator.get_layer(layer_options())?;

        let _mask = layer.create_sprite(CreateSpriteOptions {
            path: "sb/trademark/p.png".to_string(),
            origin: OsbOrigin::Centre,
            position: None,
            layer: None,
        })?;
    }

    {
        let mut layer = generator.get_layer(layer_options())?;

        let _mask2 = layer.create_sprite(CreateSpriteOptions {
            path: "sb/trademark/p.png".to_string(),
            origin: OsbOrigin::Centre,
            position: None,
            layer: None,
        })?;
    }

    {
        let mut layer = generator.get_layer(layer_options())?;

        let _sample = layer.create_sample(CreateSampleOptions {
            path: "sb/trademark/voicetag2.ogg".to_string(),
            time: start_time - 10000.0,
            volume: Some(90.0),
            layer: None,
        })?;
    }

    let s_time = start_time - 9000.0;
    let stop = start_time - 7200.0;

    for _ in 0..50 {
        let radius_start = generator.random_int(RandomIntOptions::new(600, 854))?.value as f64;
        let radius_end = generator.random_int(RandomIntOptions::new(200, 400))?.value as f64;
        let angle = generator.random((0.0, std::f64::consts::PI * 2.0))?;

        let start_pos = Vector2::new(
            320.0 + angle.cos() * radius_start,
            240.0 + angle.sin() * radius_start,
        );

        let center = Vector2::new(320.0 + angle.cos(), 240.0 + angle.sin());

        let end_pos = Vector2::new(
            320.0 + angle.cos() * radius_end,
            240.0 + angle.sin() * radius_end,
        );

        let fade = generator.random((0.2, 1.0))?;
        let scale = generator.random((0.1, 0.5))?;
        let delay = generator.random_int(RandomIntOptions::new(0, 2000))?.value as f64;
        let end_scale = scale * generator.random((1.5, 4.0))?;

        let fade_start = s_time
            - generator
                .random_int(RandomIntOptions::new(500, 1000))?
                .value as f64;

        {
            // Particles fly in from outside the screen, gather around the logo, then burst outward
            // when it appears.
            let mut particle_layer = generator.get_layer(LayerHandleOptions {
                name: Some("trademark particles".to_string()),
                osb_layer: Some(OsbLayer::Background),
                index: None,
            })?;

            let mut sprite = particle_layer.create_sprite(CreateSpriteOptions {
                path: "sb/trademark/c.png".to_string(),
                origin: OsbOrigin::Centre,
                position: None,
                layer: None,
            })?;

            sprite.command(CommandOptions {
                kind: CommandRequestKind::Scale,
                start_time: s_time - 1000.0,
                end_time: s_time - 1000.0,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(scale)),
                end: Some(CommandValue::scalar(scale)),
                parameter: None,
            })?;

            sprite.command(CommandOptions {
                kind: CommandRequestKind::Scale,
                start_time: s_time + delay,
                end_time: stop,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(scale)),
                end: Some(CommandValue::scalar(end_scale)),
                parameter: None,
            })?;

            sprite.command(CommandOptions {
                kind: CommandRequestKind::Scale,
                start_time: stop,
                end_time: stop,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(scale)),
                end: Some(CommandValue::scalar(scale)),
                parameter: None,
            })?;

            sprite.command(CommandOptions {
                kind: CommandRequestKind::Color,
                start_time: s_time - 1000.0,
                end_time: s_time - 1000.0,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::color(Color4::BLACK)),
                end: Some(CommandValue::color(Color4::BLACK)),
                parameter: None,
            })?;

            sprite.command(CommandOptions {
                kind: CommandRequestKind::Move,
                start_time: s_time - 1000.0,
                end_time: s_time + delay,
                easing: Some(OsbEasing::OutSine.into()),
                start: Some(CommandValue::vector2(start_pos)),
                end: Some(CommandValue::vector2(center)),
                parameter: None,
            })?;

            sprite.command(CommandOptions {
                kind: CommandRequestKind::Move,
                start_time: stop,
                end_time: stop + 2000.0,
                easing: Some(OsbEasing::OutElastic.into()),
                start: Some(CommandValue::vector2(center)),
                end: Some(CommandValue::vector2(end_pos)),
                parameter: None,
            })?;

            sprite.command(CommandOptions {
                kind: CommandRequestKind::Fade,
                start_time: fade_start,
                end_time: s_time,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(0.0)),
                end: Some(CommandValue::scalar(fade)),
                parameter: None,
            })?;

            sprite.command(CommandOptions {
                kind: CommandRequestKind::Fade,
                start_time: start_time - 1300.0,
                end_time: start_time - 800.0,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(fade)),
                end: Some(CommandValue::scalar(0.0)),
                parameter: None,
            })?;
        }

        {
            let mut layer = generator.get_layer(layer_options())?;
            let mut mask = layer.get_sprite(LayerObjectOptions::new(3))?;

            mask.command(CommandOptions {
                kind: CommandRequestKind::Rotate,
                start_time: stop + 1400.0,
                end_time: stop + 1400.0,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(20.0_f64.to_radians())),
                end: Some(CommandValue::scalar(20.0_f64.to_radians())),
                parameter: None,
            })?;

            mask.command(CommandOptions {
                kind: CommandRequestKind::ScaleVec,
                start_time: stop + 1400.0,
                end_time: stop + 1400.0,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::vector2(Vector2::new(
                    30.0,
                    logo_height * 0.5 + 30.0,
                ))),

                end: Some(CommandValue::vector2(Vector2::new(
                    30.0,
                    logo_height * 0.5 + 30.0,
                ))),

                parameter: None,
            })?;

            mask.command(CommandOptions {
                kind: CommandRequestKind::Move,
                start_time: stop + 1400.0,
                end_time: stop + 2900.0,
                easing: Some(OsbEasing::InOutExpo.into()),
                start: Some(CommandValue::vector2(Vector2::new(
                    320.0 + logo_width / 2.7,
                    235.0,
                ))),

                end: Some(CommandValue::vector2(Vector2::new(
                    320.0 - logo_width / 2.7,
                    235.0,
                ))),

                parameter: None,
            })?;
        }

        {
            let mut layer = generator.get_layer(layer_options())?;
            let mut mask2 = layer.get_sprite(LayerObjectOptions::new(4))?;

            mask2.command(CommandOptions {
                kind: CommandRequestKind::Rotate,
                start_time: stop + 2500.0,
                end_time: stop + 2500.0,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(100.0_f64.to_radians())),
                end: Some(CommandValue::scalar(100.0_f64.to_radians())),
                parameter: None,
            })?;

            mask2.command(CommandOptions {
                kind: CommandRequestKind::ScaleVec,
                start_time: stop + 2500.0,
                end_time: stop + 2500.0,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::vector2(Vector2::new(
                    30.0,
                    logo_width * 0.5 + 30.0,
                ))),

                end: Some(CommandValue::vector2(Vector2::new(
                    30.0,
                    logo_width * 0.5 + 30.0,
                ))),

                parameter: None,
            })?;

            mask2.command(CommandOptions {
                kind: CommandRequestKind::Move,
                start_time: stop + 2500.0,
                end_time: stop + 4000.0,
                easing: Some(OsbEasing::InOutExpo.into()),
                start: Some(CommandValue::vector2(Vector2::new(
                    320.0,
                    235.0 - logo_height * 0.5,
                ))),

                end: Some(CommandValue::vector2(Vector2::new(
                    320.0,
                    235.0 + logo_height * 0.5,
                ))),

                parameter: None,
            })?;
        }
    }

    Ok(())
}
