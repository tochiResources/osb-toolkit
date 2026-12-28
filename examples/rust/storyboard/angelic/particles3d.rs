// 3D particle field for the Angelic Layer pipeline.
//
// Recreates Storybrew's 3D particle tunnel: additive particles moving through
// depth around a rotating parent group. The sprite tree is authored on the
// SDK's 3D layer and node APIs, then baked through a world with a 3D camera.

use osb_sdk::models::{
    BakeOptions, Color4, CommandRequestKind, CommandValue, Keyframe1, Keyframe2, Keyframe3,
    LegacyAxis, Node3d, OsbEasing, OsbLayer, OsbOrigin, Scene, Scene3d, SceneCameraValue,
    Storyboard, Vector2,
};

use osb_sdk::osb_client::{
    CommandOptions, CreateSpriteOptions, Generator, GeneratorCamera3dCreateOptions, Layer3d,
    Layer3dSpriteCreateOptions, LayerHandleOptions, Math, Node3dCreateOptions, RandomIntOptions,
    StoryboardField, WorldAddCameraOptions, WorldAddSceneOptions, WorldGenerateOptions,
};

const START_TIME: f64 = 117249.0;
const END_TIME: f64 = 204522.0;
const DEPTH: f64 = 50000.0;
const COUNT: i32 = 700;

fn add_backdrop(generator: &mut Generator) -> Result<(), osb_sdk::Error> {
    generator.seed(5)?;

    let mut layer = generator.get_layer(LayerHandleOptions {
        name: Some("particles 3d".to_string()),
        osb_layer: Some(OsbLayer::Background),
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
        start_time: START_TIME,
        end_time: START_TIME,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
        end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
        parameter: None,
    })?;

    bg.command(CommandOptions {
        kind: CommandRequestKind::ScaleVec,
        start_time: START_TIME,
        end_time: START_TIME,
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

    bg.command(CommandOptions {
        kind: CommandRequestKind::Color,
        start_time: START_TIME,
        end_time: START_TIME,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::color(Color4::BLACK)),
        end: Some(CommandValue::color(Color4::BLACK)),
        parameter: None,
    })?;

    bg.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: START_TIME,
        end_time: START_TIME + 150.0,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(0.0)),
        end: Some(CommandValue::scalar(1.0)),
        parameter: None,
    })?;

    bg.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: START_TIME + 150.0,
        end_time: END_TIME,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(1.0)),
        end: Some(CommandValue::scalar(1.0)),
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
        start_time: START_TIME,
        end_time: START_TIME,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
        end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
        parameter: None,
    })?;

    overlay.command(CommandOptions {
        kind: CommandRequestKind::Scale,
        start_time: START_TIME,
        end_time: START_TIME,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(1.2)),
        end: Some(CommandValue::scalar(1.2)),
        parameter: None,
    })?;

    let overlay_color = Color4 {
        r: 0.06653965,
        g: 0.07356328,
        b: 0.07689026,
        a: 1.0,
    };

    overlay.command(CommandOptions {
        kind: CommandRequestKind::Color,
        start_time: START_TIME,
        end_time: START_TIME,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::color(overlay_color)),
        end: Some(CommandValue::color(overlay_color)),
        parameter: None,
    })?;

    overlay.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: START_TIME,
        end_time: START_TIME + 1500.0,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(0.0)),
        end: Some(CommandValue::scalar(0.6)),
        parameter: None,
    })?;

    overlay.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: END_TIME,
        end_time: END_TIME + 500.0,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(0.6)),
        end: Some(CommandValue::scalar(0.0)),
        parameter: None,
    })?;

    Ok(())
}

#[allow(clippy::too_many_arguments)]
fn add_particles(
    generator: &mut Generator,
    particle_layer: &Layer3d,
    particle_children: &mut Vec<Node3d>,
    start: f64,
    initial_depth_min: f64,
    initial_depth_max: f64,
    particles_fade_in: f64,
    particle_count: i32,
    end_time: f64,
) -> Result<(), osb_sdk::Error> {
    for _index in 0..particle_count {
        let scale_value = generator.random((0.1, 0.6))?;
        let end_factor = generator.random_int(RandomIntOptions::new(2, 5))?.value as f64;

        let scale = vec![
            Keyframe2::new(189976.0, vec![scale_value, scale_value]),
            Keyframe2::new(
                end_time,
                vec![scale_value * end_factor, scale_value * end_factor],
            ),
        ];

        let fade_delay = generator
            .random_int(RandomIntOptions::new(
                (particles_fade_in / 2.0).floor() as i32,
                (particles_fade_in * 4.0) as i32,
            ))?
            .value as f64;

        let fade_time = start + particles_fade_in + fade_delay;
        let fade_value = generator.random((0.7, 1.0))?;

        let opacity = vec![
            Keyframe1::new(start, 0.0),
            Keyframe1::new(fade_time, fade_value),
        ];

        let position = vec![Keyframe3::new(
            start,
            vec![
                generator
                    .random_int(RandomIntOptions::new(-3000, 3000))?
                    .value as f64,
                generator
                    .random_int(RandomIntOptions::new(-3000, 3000))?
                    .value as f64,
                generator
                    .random_int(RandomIntOptions::new(
                        initial_depth_min as i32,
                        initial_depth_max as i32,
                    ))?
                    .value as f64,
            ],
        )];

        let child = particle_layer.create_sprite(Layer3dSpriteCreateOptions {
            origin: Some(4),
            additive: Some(true),
            ..Layer3dSpriteCreateOptions::new("sb/p2.png".to_string())
        })?;

        let mut child_model: Node3d = child.value().clone();
        child_model.additive = Some(Some(true));
        child_model.rotation_mode = Some(Some(LegacyAxis::Fixed));
        child_model.position = Some(position);

        child_model.scale = Some(
            scale
                .into_iter()
                .map(|key| Keyframe3::new(key.time, vec![key.value[0], key.value[1], 1.0]))
                .collect(),
        );

        child_model.opacity = Some(opacity);
        particle_children.push(child_model);
    }

    Ok(())
}

/// Authors the 3D particle field.
pub fn add_particles_3d(
    generator: &mut Generator,
    world: &osb_sdk::osb_client::World,
) -> Result<Storyboard, osb_sdk::Error> {
    add_backdrop(generator)?;
    generator.seed(5)?;
    let duration = END_TIME - START_TIME;

    let parent_z_keys: [(f64, f64); 7] = [
        (START_TIME, -DEPTH),
        (START_TIME + 10000.0, -DEPTH + 50000.0),
        (146340.0 - 500.0, -DEPTH + 50000.0),
        (146340.0, -DEPTH + 10000.0),
        (175431.0, -DEPTH + 20000.0),
        (179067.0, -(DEPTH * 2.0)),
        (END_TIME, DEPTH * 10.0),
    ];

    let parent_position = {
        let mut positions = Vec::with_capacity(parent_z_keys.len());

        for (time, z) in parent_z_keys {
            positions.push(Keyframe3::new(
                time,
                vec![
                    0.0,
                    Math::lerp((500.0, -500.0, (time - START_TIME) / duration))?,
                    z,
                ],
            ));
        }

        positions
    };

    let parent_rotation = vec![
        (START_TIME, [0.0, 0.0, Math::radians((70.0,))?]),
        (202704.0, [0.0, 0.0, 0.0]),
        (END_TIME, [0.0, 0.0, Math::radians((-170.0,))?]),
    ];

    let parent = generator.create_node3d(Node3dCreateOptions {
        layer: Some(OsbLayer::Background),
        name: Some("particle group".to_string()),
    })?;

    let mut root_model: Node3d = parent.value().clone();
    root_model.position = Some(parent_position);

    root_model.rotation_x = Some(
        parent_rotation
            .iter()
            .map(|(time, value)| Keyframe1::new(*time, value[0]))
            .collect(),
    );

    root_model.rotation_y = Some(
        parent_rotation
            .iter()
            .map(|(time, value)| Keyframe1::new(*time, value[1]))
            .collect(),
    );

    root_model.rotation_z = Some(
        parent_rotation
            .iter()
            .map(|(time, value)| Keyframe1::new(*time, value[2]))
            .collect(),
    );

    let particle_layer = generator.get_layer3d(LayerHandleOptions {
        name: Some("particles 3d".to_string()),
        osb_layer: Some(OsbLayer::Background),
        index: None,
    })?;

    let mut particle_children: Vec<Node3d> = Vec::new();

    add_particles(
        generator,
        &particle_layer,
        &mut particle_children,
        START_TIME,
        -DEPTH,
        DEPTH,
        1000.0,
        COUNT,
        END_TIME,
    )?;

    add_particles(
        generator,
        &particle_layer,
        &mut particle_children,
        174976.0,
        DEPTH,
        DEPTH * 2.0,
        200.0,
        COUNT,
        END_TIME,
    )?;

    add_particles(
        generator,
        &particle_layer,
        &mut particle_children,
        175431.0,
        -(DEPTH * 2.0),
        DEPTH,
        2000.0,
        (COUNT as f64 / 2.0).trunc() as i32,
        END_TIME,
    )?;

    add_particles(
        generator,
        &particle_layer,
        &mut particle_children,
        184522.0,
        -(DEPTH * 3.0),
        -(DEPTH * 2.0),
        2000.0,
        (COUNT as f64 / 2.0).trunc() as i32,
        END_TIME,
    )?;

    add_particles(
        generator,
        &particle_layer,
        &mut particle_children,
        189976.0,
        -(DEPTH * 4.0),
        -(DEPTH * 3.0),
        2000.0,
        (COUNT as f64 / 2.0).trunc() as i32,
        END_TIME,
    )?;

    add_particles(
        generator,
        &particle_layer,
        &mut particle_children,
        186340.0,
        -(DEPTH * 5.0),
        -(DEPTH * 4.0),
        2000.0,
        (COUNT as f64 / 2.0).trunc() as i32,
        END_TIME,
    )?;

    add_particles(
        generator,
        &particle_layer,
        &mut particle_children,
        188158.0,
        -(DEPTH * 6.0),
        -(DEPTH * 5.0),
        1000.0,
        (COUNT as f64 / 3.0).trunc() as i32,
        END_TIME,
    )?;

    add_particles(
        generator,
        &particle_layer,
        &mut particle_children,
        189976.0,
        -(DEPTH * 7.0),
        -(DEPTH * 6.0),
        500.0,
        (COUNT as f64 / 3.0).trunc() as i32,
        END_TIME,
    )?;

    add_particles(
        generator,
        &particle_layer,
        &mut particle_children,
        191795.0,
        -(DEPTH * 8.0),
        -(DEPTH * 7.0),
        200.0,
        (COUNT as f64 / 4.0).trunc() as i32,
        END_TIME,
    )?;

    add_particles(
        generator,
        &particle_layer,
        &mut particle_children,
        193613.0,
        -(DEPTH * 9.0),
        -(DEPTH * 8.0),
        100.0,
        (COUNT as f64 / 3.0).trunc() as i32,
        END_TIME,
    )?;

    add_particles(
        generator,
        &particle_layer,
        &mut particle_children,
        195431.0,
        -(DEPTH * 10.0),
        -(DEPTH * 9.0),
        50.0,
        (COUNT as f64 / 4.0).trunc() as i32,
        END_TIME,
    )?;

    root_model.children = Some(particle_children);

    let scene = Scene {
        scene2d: None,
        scene3d: Some(Some(Box::new(Scene3d::new(vec![root_model])))),
    };

    let scene_world = world.add_scene(WorldAddSceneOptions::new(scene))?;

    let camera = generator.create_camera3d(GeneratorCamera3dCreateOptions {
        name: Some("particles camera".to_string()),
        ..Default::default()
    })?;

    let mut camera_model = camera.value().clone();

    camera_model.position = Some(vec![
        Keyframe3::new(START_TIME, vec![0.0, 0.0, 4000.0]),
        Keyframe3::new(END_TIME, vec![0.0, 0.0, 4000.0]),
    ]);

    camera_model.near_clip = Some(vec![Keyframe1::new(START_TIME, 500.0)]);
    camera_model.near_fade = Some(vec![Keyframe1::new(START_TIME, 1000.0)]);
    camera_model.far_fade = Some(vec![Keyframe1::new(START_TIME, 249500.0)]);
    camera_model.far_clip = Some(vec![Keyframe1::new(START_TIME, 250000.0)]);
    camera_model.resolution = Some(Some(vec![1366.0, 768.0]));

    let with_camera = scene_world.add_camera(WorldAddCameraOptions::new(SceneCameraValue {
        camera2d: None,
        camera3d: Some(Some(Box::new(camera_model))),
    }))?;

    with_camera.generate(WorldGenerateOptions {
        options: Some(BakeOptions {
            start_time: Some(Some(START_TIME)),
            end_time: Some(Some(END_TIME)),
            time_step: Some(Some(2000.0)),
            adaptive_sampling: Some(Some(false)),
            tolerance2d: Some(Some(5.0)),
            tolerance1d: Some(Some(0.001)),
            decimals: Some(Some(4)),
            multithreaded: Some(Some(true)),
            depth_sort: Some(Some(false)),
            ..Default::default()
        }),
    })
}
