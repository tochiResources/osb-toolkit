// 2D phyllotaxis (golden-spiral) feather swirls for the Angelic Layer
// pipeline.

use osb_sdk::models::{Color4, CommandRequestKind, CommandValue, OsbEasing, OsbOrigin, Vector2};

use osb_sdk::osb_client::{
    CommandOptions, CreateSpriteOptions, Generator, LayerHandleOptions, Math, RandomIntOptions,
};

struct Point {
    time: f64,
    x: f64,
    y: f64,
}

/// Authors the 2D phyllotaxis (golden-spiral) feather swirls.
pub fn add_phyllotaxis(generator: &mut Generator) -> Result<(), osb_sdk::Error> {
    generator.seed(2)?;
    let start_time = 262704.0;
    let end_time = 291795.0;

    {
        let mut layer = generator.get_layer(LayerHandleOptions {
            name: Some("phyllotaxis".to_string()),
            osb_layer: Some(osb_sdk::models::OsbLayer::Background),
            index: None,
        })?;

        let mut bg = layer.create_sprite(CreateSpriteOptions {
            path: "sb/pixel.png".to_string(),
            origin: OsbOrigin::Centre,
            position: None,
            layer: None,
        })?;

        bg.command(CommandOptions {
            kind: CommandRequestKind::Move,
            start_time,
            end_time: start_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
            end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
            parameter: None,
        })?;

        bg.command(CommandOptions {
            kind: CommandRequestKind::ScaleVec,
            start_time,
            end_time: start_time,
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
            start_time,
            end_time: start_time + 150.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.0)),
            end: Some(CommandValue::scalar(1.0)),
            parameter: None,
        })?;

        bg.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: end_time,
            end_time: end_time + 1500.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(1.0)),
            end: Some(CommandValue::scalar(0.0)),
            parameter: None,
        })?;

        let mut overlay = layer.create_sprite(CreateSpriteOptions {
            path: "sb/highlight.png".to_string(),
            origin: OsbOrigin::Centre,
            position: None,
            layer: None,
        })?;

        overlay.command(CommandOptions {
            kind: CommandRequestKind::Move,
            start_time,
            end_time: start_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
            end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
            parameter: None,
        })?;

        overlay.command(CommandOptions {
            kind: CommandRequestKind::Scale,
            start_time,
            end_time: start_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.6)),
            end: Some(CommandValue::scalar(0.6)),
            parameter: None,
        })?;

        overlay.command(CommandOptions {
            kind: CommandRequestKind::Color,
            start_time,
            end_time: start_time,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::color(Color4::from_rgba8(233, 233, 233, 255))),
            end: Some(CommandValue::color(Color4::from_rgba8(233, 233, 233, 255))),
            parameter: None,
        })?;

        overlay.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time,
            end_time: start_time + 1500.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(0.0)),
            end: Some(CommandValue::scalar(1.0)),
            parameter: None,
        })?;

        overlay.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: end_time,
            end_time: end_time + 50.0,
            easing: Some(OsbEasing::None.into()),
            start: Some(CommandValue::scalar(1.0)),
            end: Some(CommandValue::scalar(0.0)),
            parameter: None,
        })?;
    }

    let duration = end_time - start_time;

    // Feather spirals: each spiral places its feathers like seeds in a sunflower (radius grows with
    // the square root of the index), turning slowly over time. The path is sampled every
    // `smoothness` ms.
    let smoothness = 5000.0;

    for _ in 0..15 {
        let start = start_time
            + generator
                .random_int(RandomIntOptions::new(0, (duration / 6.0).floor() as i32))?
                .value as f64;

        let end = end_time
            - generator
                .random_int(RandomIntOptions::new(0, (duration / 6.0).floor() as i32))?
                .value as f64;

        let count = generator.random_int(RandomIntOptions::new(40, 70))?.value as i32;
        let angle = generator.random((-5.0, 6.0))?;
        let angle_radians = Math::radians((angle,))?;
        let spacing = generator.random_int(RandomIntOptions::new(5, 20))?.value as f64;
        let center_x = generator.random_int(RandomIntOptions::new(100, 600))?.value as f64;
        let center_y = generator.random_int(RandomIntOptions::new(50, 430))?.value as f64;
        let mut points: Vec<Vec<Point>> = (0..count).map(|_| Vec::new()).collect();
        let opposite_angle = angle <= 0.0;
        let angle_step = 0.000001;

        for index in 0..count {
            let radius = spacing * Math::sqrt((index as f64,))?;
            let mut t = start;

            while t < end {
                let theta = index as f64 * (angle_radians + angle_step * (start - t));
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
            let path = format!(
                "sb/feather/feather{}.png",
                generator.random_int(RandomIntOptions::new(2, 4))?.value
            );

            let scale_multiplier = generator.random((0.1, 1.0))?;
            let real_scaling = generator.random((0.03, 0.3))?;
            let rotation_angle = generator.random((0.0, 360.0))?;
            let rotation_radians = Math::radians((rotation_angle,))?;
            let black = generator.random((0.0, 0.25))?;

            let mut layer = generator.get_layer(LayerHandleOptions {
                name: Some("phyllotaxis".to_string()),
                osb_layer: Some(osb_sdk::models::OsbLayer::Background),
                index: None,
            })?;

            let mut sprite = layer.create_sprite(CreateSpriteOptions {
                path,
                origin: OsbOrigin::Centre,
                position: None,
                layer: None,
            })?;

            // Feathers appear one after another, 10 ms apart, and leave in reverse order.
            let time_per_sprite = 10.0;
            let base = start + time_per_sprite * index as f64;

            sprite.command(CommandOptions {
                kind: CommandRequestKind::Fade,
                start_time: base - 200.0,
                end_time: base,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(0.0)),
                end: Some(CommandValue::scalar(1.0)),
                parameter: None,
            })?;

            let tail = end - time_per_sprite * index as f64;

            sprite.command(CommandOptions {
                kind: CommandRequestKind::Fade,
                start_time: tail - 200.0,
                end_time: tail,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(1.0)),
                end: Some(CommandValue::scalar(0.0)),
                parameter: None,
            })?;

            let frames = &points[index as usize];

            for frame in 0..frames.len().saturating_sub(1) {
                let a = &frames[frame];
                let b = &frames[frame + 1];

                sprite.command(CommandOptions {
                    kind: CommandRequestKind::Move,
                    start_time: a.time,
                    end_time: b.time,
                    easing: Some(OsbEasing::None.into()),
                    start: Some(CommandValue::vector2(Vector2::new(a.x, a.y))),
                    end: Some(CommandValue::vector2(Vector2::new(b.x, b.y))),
                    parameter: None,
                })?;
            }

            sprite.command(CommandOptions {
                kind: CommandRequestKind::Scale,
                start_time: base,
                end_time: base + 200.0,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(0.03 * scale_multiplier)),
                end: Some(CommandValue::scalar(real_scaling * scale_multiplier)),
                parameter: None,
            })?;

            sprite.command(CommandOptions {
                kind: CommandRequestKind::Rotate,
                start_time: start,
                end_time: end,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(rotation_radians)),
                end: Some(CommandValue::scalar(rotation_radians)),
                parameter: None,
            })?;

            sprite.command(CommandOptions {
                kind: CommandRequestKind::Color,
                start_time: index as f64,
                end_time: index as f64,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::color(Color4 {
                    r: black,
                    g: black,
                    b: black,
                    a: 1.0,
                })),

                end: Some(CommandValue::color(Color4 {
                    r: black,
                    g: black,
                    b: black,
                    a: 1.0,
                })),

                parameter: None,
            })?;
        }
    }

    Ok(())
}
