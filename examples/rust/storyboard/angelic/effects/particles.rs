// Reusable 2D particle effect (slow particles and feather bursts) for the
// Angelic Layer pipeline.

use osb_sdk::models::{
    Color4, CommandRequestKind, CommandValue, OsbEasing, OsbLayer, OsbOrigin, Vector2, Vector4,
};

use osb_sdk::osb_client::{
    Color, CommandOptions, CreateSpriteOptions, Generator, LayerHandleOptions, Math, Origin,
    OriginGetOriginVectorOptions, OriginInScreenBoundsOptions, RandomIntOptions,
    StartLoopGroupOptions,
};

use super::super::beatmap::{mapset_asset, FEATHER_A, FEATHER_B, WHITE};

#[derive(Clone, Debug)]
pub struct ParticleOptions {
    pub path: &'static str,
    pub origin: OsbOrigin,
    pub scale: Vector2,
    pub rotation: f64,
    pub color: Color4,
    pub color_variance: f64,
    pub additive: bool,
    pub particle_count: i32,
    pub lifetime: f64,
    pub spawn_origin: Vector2,
    pub spawn_spread: f64,
    pub angle: f64,
    pub cutoff_at_y: f64,
    pub angle_spread: f64,
    pub speed: f64,
    pub easing: OsbEasing,
    pub layer_name: &'static str,
    pub osb_layer: OsbLayer,
    pub varying_speed: bool,
    pub feather: bool,
}

// Presets: drifting feathers, and small dots rising from the bottom of the screen.
pub fn feather_a() -> ParticleOptions {
    ParticleOptions {
        path: "sb/feather/feather1.png",
        origin: OsbOrigin::Centre,
        scale: Vector2::new(0.05, 0.05),
        rotation: 360.0,
        color: FEATHER_A,
        color_variance: 0.2,
        additive: true,
        particle_count: 200,
        lifetime: 5000.0,
        spawn_origin: Vector2::new(320.0, 200.0),
        spawn_spread: 100.0,
        angle: -20.0,
        cutoff_at_y: 0.0,
        angle_spread: 20.0,
        speed: 50.0,
        easing: OsbEasing::None,
        layer_name: "feathers",
        osb_layer: OsbLayer::Foreground,
        varying_speed: true,
        feather: true,
    }
}

pub fn feather_b() -> ParticleOptions {
    ParticleOptions {
        color: FEATHER_B,
        color_variance: 0.6,
        angle: -160.0,
        ..feather_a()
    }
}

pub fn slow_options() -> ParticleOptions {
    ParticleOptions {
        path: "sb/p.png",
        origin: OsbOrigin::Centre,
        scale: Vector2::new(0.01, 0.01),
        rotation: 0.0,
        color: WHITE,
        color_variance: 0.0,
        additive: true,
        particle_count: 150,
        lifetime: 10000.0,
        spawn_origin: Vector2::new(320.0, 480.0),
        spawn_spread: 360.0,
        angle: -90.0,
        cutoff_at_y: 300.0,
        angle_spread: 60.0,
        speed: 10.0,
        easing: OsbEasing::None,
        layer_name: "",
        osb_layer: OsbLayer::Background,
        varying_speed: false,
        feather: false,
    }
}

pub fn particle_bottom() -> ParticleOptions {
    ParticleOptions {
        path: "sb/p.png",
        scale: Vector2::new(0.005, 0.005),
        particle_count: 200,
        speed: 50.0,
        layer_name: "particles bottom",
        osb_layer: OsbLayer::Background,
        ..slow_options()
    }
}

pub fn particle_top() -> ParticleOptions {
    ParticleOptions {
        scale: Vector2::new(0.01, 0.01),
        particle_count: 100,
        layer_name: "particles top",
        osb_layer: OsbLayer::Overlay,
        ..particle_bottom()
    }
}

/// Authors one looping 2D particle effect with visibility culling.
pub fn add_particle_effect(
    generator: &mut Generator,
    seed: Option<i32>,
    mut start: f64,
    mut end: f64,
    options: &ParticleOptions,
) -> Result<(), osb_sdk::Error> {
    if let Some(seed) = seed {
        generator.seed(seed)?;
    }

    let audio_duration = generator.audio_duration()?;

    if audio_duration > 0.0 {
        end = end.min(audio_duration);
    }

    start = start.min(end);
    let duration = end - start;

    // Each particle loops its flight for the whole window; the particles start evenly spread over
    // one flight so the stream looks continuous.
    let loop_count = (duration / options.lifetime).floor().max(1.0);

    let layer_name = if options.layer_name.is_empty() {
        options.osb_layer.to_string()
    } else {
        options.layer_name.to_string()
    };

    {
        let _ = generator.get_layer(LayerHandleOptions {
            name: Some(layer_name.clone()),
            osb_layer: Some(options.osb_layer),
            index: None,
        })?;
    }

    // Spawn at a random point around the emitter and fly at the emitter's angle, give or take half
    // its spread.
    for index in 0..options.particle_count {
        let spawn_angle = generator.random((0.0, std::f64::consts::PI * 2.0))?;
        let spawn_distance = Math::sqrt((generator.random((0.0, 1.0))?,))? * options.spawn_spread;

        let speed = if options.varying_speed {
            options.speed * generator.random((0.5, 1.5))?
        } else {
            options.speed
        };

        let move_angle =
            Math::radians((options.angle
                + generator.random((-options.angle_spread, options.angle_spread))? * 0.5,))?;

        let move_distance = speed * options.lifetime * 0.001;
        let sprite_rotation = move_angle + Math::radians((options.rotation,))?;

        let start_position = Vector2::new(
            options.spawn_origin.x + spawn_angle.cos() * spawn_distance,
            options.spawn_origin.y + spawn_angle.sin() * spawn_distance,
        );

        let end_position_real = Vector2::new(
            start_position.x + move_angle.cos() * move_distance,
            start_position.y + move_angle.sin() * move_distance,
        );

        let end_position = Vector2::new(
            end_position_real.x,
            Math::clamp((end_position_real.y, options.cutoff_at_y, 1000.0))?,
        );

        let loop_duration = duration / loop_count;
        let start_time = start + (index as f64 * loop_duration) / options.particle_count as f64;
        let end_time = start_time + loop_duration * loop_count;

        let scale = if options.feather {
            Vector2::new(
                options.scale.x * generator.random((0.5, 1.5))?,
                options.scale.y * generator.random((0.5, 1.5))?,
            )
        } else {
            let shift = generator.random((0.5, 1.2))?;
            Vector2::new(options.scale.x * shift, options.scale.y * shift)
        };

        let feather_index = if options.feather {
            generator.random_int(RandomIntOptions::new(1, 4))?.value as i32
        } else {
            0
        };

        let flip_h = if options.feather {
            generator.random_int(RandomIntOptions::new(0, 20))?.value as i32
        } else {
            0
        };

        let path = if options.feather {
            format!("sb/feather/feather{feather_index}.png")
        } else {
            options.path.to_string()
        };

        let bitmap = osb_sdk::image::info(&mapset_asset(&path))?;

        let size = Vector2::new(
            bitmap.width as f64 * scale.x,
            bitmap.height as f64 * scale.y,
        );

        let origin_vector = Origin::get_origin_vector(OriginGetOriginVectorOptions::new(
            options.origin,
            size.x,
            size.y,
        ))?;

        let mut time = 0.0;

        // Skip a particle whose whole flight stays off screen.
        let mut visible = false;

        while time < loop_duration {
            let progress = if loop_duration == 0.0 {
                0.0
            } else {
                time / loop_duration
            };

            let position = Vector2::new(
                Math::lerp((start_position.x, end_position.x, progress))?,
                Math::lerp((start_position.y, end_position.y, progress))?,
            );

            if Origin::in_screen_bounds(OriginInScreenBoundsOptions::new(
                position,
                size,
                sprite_rotation,
                origin_vector,
            ))? {
                visible = true;
                break;
            }

            time += 200.0;
        }

        if !visible {
            continue;
        }

        let mut color: Color4 = options.color;

        // Vary the saturation and lightness around the base color, keeping the hue.
        if options.color_variance > 0.0 {
            let variance = Math::clamp((options.color_variance, 0.0, 1.0))?;
            let hsba: Vector4 = Color::to_hsl(options.color)?;
            let s_min = (hsba.y - variance * 0.5).max(0.0);
            let s_max = (s_min + variance).min(1.0);
            let v_min = (hsba.z - variance * 0.5).max(0.0);
            let v_max = (v_min + variance).min(1.0);
            let saturation = generator.random((s_min, s_max))?;
            let lightness = generator.random((v_min, v_max))?;

            color = Color::from_hsl(Vector4 {
                x: hsba.x,
                y: saturation,
                z: lightness,
                w: color.a,
            })?;
        }

        let rotation = if options.feather {
            if sprite_rotation != 0.0 {
                Some((
                    generator.random((-sprite_rotation, sprite_rotation))?,
                    generator.random((-sprite_rotation, sprite_rotation))?,
                ))
            } else {
                None
            }
        } else if sprite_rotation != 0.0 {
            Some((sprite_rotation, sprite_rotation))
        } else {
            None
        };

        let mut layer = generator.get_layer(LayerHandleOptions {
            name: Some(layer_name.clone()),
            osb_layer: Some(options.osb_layer),
            index: None,
        })?;

        let mut sprite = layer.create_sprite(CreateSpriteOptions {
            path: path.clone(),
            origin: options.origin,
            position: None,
            layer: None,
        })?;

        if options.feather {
            if let Some((rotation_start, rotation_end)) = rotation {
                sprite.command(CommandOptions {
                    kind: CommandRequestKind::Rotate,
                    start_time,
                    end_time,
                    easing: Some(OsbEasing::None.into()),
                    start: Some(CommandValue::scalar(rotation_start)),
                    end: Some(CommandValue::scalar(rotation_end)),
                    parameter: None,
                })?;
            }
        } else if let Some((rotation_value, _)) = rotation {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Rotate,
                start_time,
                end_time: start_time,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::scalar(rotation_value)),
                end: Some(CommandValue::scalar(rotation_value)),
                parameter: None,
            })?;
        }

        if color.r != 1.0 || color.g != 1.0 || color.b != 1.0 {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Color,
                start_time,
                end_time: start_time,
                easing: Some(OsbEasing::None.into()),
                start: Some(CommandValue::color(color)),
                end: Some(CommandValue::color(color)),
                parameter: None,
            })?;
        }

        if scale.x != 1.0 || scale.y != 1.0 {
            if scale.x != scale.y {
                sprite.command(CommandOptions {
                    kind: CommandRequestKind::ScaleVec,
                    start_time,
                    end_time: start_time,
                    easing: Some(OsbEasing::None.into()),
                    start: Some(CommandValue::vector2(scale)),
                    end: Some(CommandValue::vector2(scale)),
                    parameter: None,
                })?;
            } else {
                sprite.command(CommandOptions {
                    kind: CommandRequestKind::Scale,
                    start_time,
                    end_time: start_time,
                    easing: Some(OsbEasing::None.into()),
                    start: Some(CommandValue::scalar(scale.x)),
                    end: Some(CommandValue::scalar(scale.x)),
                    parameter: None,
                })?;
            }
        }

        if options.additive {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::Additive,
                start_time,
                end_time,
                easing: Some(OsbEasing::None.into()),
                start: None,
                end: None,
                parameter: None,
            })?;
        }

        if options.feather && flip_h > 10 {
            sprite.command(CommandOptions {
                kind: CommandRequestKind::FlipH,
                start_time,
                end_time,
                easing: Some(OsbEasing::None.into()),
                start: None,
                end: None,
                parameter: None,
            })?;
        }

        sprite.start_loop_group(StartLoopGroupOptions::new(start_time, loop_count))?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: 0.0,
            end_time: loop_duration * 0.2,
            easing: Some(OsbEasing::Out.into()),
            start: Some(CommandValue::scalar(0.0)),
            end: Some(CommandValue::scalar(color.a)),
            parameter: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Fade,
            start_time: loop_duration * 0.8,
            end_time: loop_duration,
            easing: Some(OsbEasing::In.into()),
            start: Some(CommandValue::scalar(color.a)),
            end: Some(CommandValue::scalar(0.0)),
            parameter: None,
        })?;

        sprite.command(CommandOptions {
            kind: CommandRequestKind::Move,
            start_time: 0.0,
            end_time: loop_duration,
            easing: Some(options.easing.into()),
            start: Some(CommandValue::vector2(start_position)),
            end: Some(CommandValue::vector2(end_position)),
            parameter: None,
        })?;

        sprite.end_group()?;
    }

    Ok(())
}
