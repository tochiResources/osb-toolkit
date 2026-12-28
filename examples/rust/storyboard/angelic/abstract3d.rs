// 3D abstract feather tunnel for the Angelic Layer pipeline.
//
// Recreates Storybrew's Abstract3D effect: a rotating depth-sorted tunnel of
// feather sprites whose scales and colors pulse on the beat. The sprite tree is
// authored on the SDK's 3D layer and node APIs, then baked through a world with
// a 3D camera.

use osb_sdk::models::{
    BakeOptions, CommandRequestKind, CommandValue, Keyframe1, Keyframe2, Keyframe3, Keyframe4,
    Node3d, OsbEasing, OsbLayer, OsbOrigin, Scene, Scene3d, SceneCameraValue, Storyboard, Vector2,
};

use osb_sdk::osb_client::{
    CommandOptions, CreateSpriteOptions, Generator, GeneratorCamera3dCreateOptions,
    Layer3dSpriteCreateOptions, LayerHandleOptions, Math, Node3dCreateOptions, RandomIntOptions,
    StoryboardField, WorldAddCameraOptions, WorldAddSceneOptions, WorldGenerateOptions,
};

use super::beatmap::{BEIGE, BLACK, FEATHER1, ROYAL_BLUE, WHITE};

const START_TIME: f64 = 59067.0;
const END_TIME: f64 = 117249.0;
const FADE_TIME: f64 = 100.0;
const BASE_LENGTH: f64 = 50.0;
const DEPTH: f64 = 5000.0;
const FEATHERS_COUNT: i32 = 30;

fn add_backdrop(generator: &mut Generator) -> Result<(), osb_sdk::Error> {
    generator.seed(1)?;

    let mut layer = generator.get_layer(LayerHandleOptions {
        name: Some("abstract feathers".to_string()),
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
        start_time: 59067.0,
        end_time: 59067.0,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
        end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
        parameter: None,
    })?;

    bg.command(CommandOptions {
        kind: CommandRequestKind::ScaleVec,
        start_time: 59067.0,
        end_time: 59067.0,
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
        start_time: 59067.0,
        end_time: 59067.0,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::color(BEIGE)),
        end: Some(CommandValue::color(BEIGE)),
        parameter: None,
    })?;

    bg.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: 117249.0,
        end_time: 117249.0 + 1500.0,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(1.0)),
        end: Some(CommandValue::scalar(0.0)),
        parameter: None,
    })?;

    let mut depth_overlay = layer.create_sprite(CreateSpriteOptions {
        path: "sb/highlight.png".to_string(),
        origin: OsbOrigin::Centre,
        position: None,
        layer: None,
    })?;

    depth_overlay.command(CommandOptions {
        kind: CommandRequestKind::Move,
        start_time: 59067.0,
        end_time: 59067.0,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
        end: Some(CommandValue::vector2(Vector2::new(320.0, 240.0))),
        parameter: None,
    })?;

    depth_overlay.command(CommandOptions {
        kind: CommandRequestKind::Scale,
        start_time: 59067.0,
        end_time: 59067.0,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(0.6)),
        end: Some(CommandValue::scalar(0.6)),
        parameter: None,
    })?;

    depth_overlay.command(CommandOptions {
        kind: CommandRequestKind::Color,
        start_time: 59067.0,
        end_time: 59067.0,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::color(WHITE)),
        end: Some(CommandValue::color(WHITE)),
        parameter: None,
    })?;

    depth_overlay.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: 59067.0,
        end_time: 59067.0 + 1500.0,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(0.0)),
        end: Some(CommandValue::scalar(1.0)),
        parameter: None,
    })?;

    depth_overlay.command(CommandOptions {
        kind: CommandRequestKind::Fade,
        start_time: 117249.0,
        end_time: 117249.0 + 50.0,
        easing: Some(OsbEasing::None.into()),
        start: Some(CommandValue::scalar(1.0)),
        end: Some(CommandValue::scalar(0.0)),
        parameter: None,
    })?;

    Ok(())
}

/// Authors the 3D abstract feather tunnel.
pub fn add_abstract_3d(
    generator: &mut Generator,
    world: &osb_sdk::osb_client::World,
) -> Result<Storyboard, osb_sdk::Error> {
    add_backdrop(generator)?;
    generator.seed(1)?;
    let beat_duration = generator.beat_duration_at(59067.0)?;
    let int_beat = beat_duration.trunc();
    let duration = END_TIME - START_TIME;
    let parent_z_at_pulse = Math::lerp((-DEPTH, DEPTH, (103158.0 - START_TIME) / duration))?;

    let parent_position = vec![
        Keyframe3::new(START_TIME, vec![0.0, 0.0, -DEPTH]),
        Keyframe3::new(END_TIME, vec![0.0, 0.0, DEPTH]),
        Keyframe3::new(103158.0, vec![0.0, 0.0, parent_z_at_pulse]),
        Keyframe3::new(103316.0, vec![0.0, 0.0, -1000.0]),
        Keyframe3::new(117022.0, vec![0.0, 0.0, -1000.0]),
    ];

    let parent_rotation: Vec<(f64, [f64; 3])> = vec![
        (
            START_TIME,
            [Math::radians((-5.0,))?, Math::radians((-5.0,))?, 0.0],
        ),
        (
            73613.0,
            [Math::radians((-5.0,))?, Math::radians((-5.0,))?, 0.0],
        ),
        (
            73771.0,
            [Math::radians((10.0,))?, Math::radians((5.0,))?, 0.0],
        ),
        (88158.0, [Math::radians((10.0,))?, 0.0, 0.0]),
        (95438.0, [Math::radians((10.0,))?, 0.0, 0.0]),
        (103158.0, [0.0, Math::radians((5.0,))?, 0.0]),
        (103316.0, [0.0, Math::radians((5.0,))?, 0.0]),
        (117022.0, [0.0, 0.0, 0.0]),
        (117040.0, [0.0, 0.0, 0.0]),
        (
            END_TIME,
            [Math::radians((-5.0,))?, Math::radians((-5.0,))?, 0.0],
        ),
        (
            END_TIME + 18.0,
            [Math::radians((5.0,))?, Math::radians((5.0,))?, 0.0],
        ),
    ];

    let parent = generator.create_node3d(Node3dCreateOptions {
        layer: Some(OsbLayer::Background),
        name: Some("parent".to_string()),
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

    let layer = generator.get_layer3d(LayerHandleOptions {
        name: Some("abstract feathers".to_string()),
        osb_layer: Some(OsbLayer::Background),
        index: None,
    })?;

    let mut children: Vec<Node3d> = Vec::new();

    for _object in 0..30 {
        let delay = generator
            .random_int(RandomIntOptions::new(0, (duration / 2.0).floor() as i32))?
            .value as f64;

        let rand1_x = generator.random_int(RandomIntOptions::new(-100, 0))?.value as f64;

        let rand1_y = generator
            .random_int(RandomIntOptions::new(-200, 200))?
            .value as f64;

        let rand2_x = generator.random_int(RandomIntOptions::new(0, 200))?.value as f64;

        let rand2_y = generator
            .random_int(RandomIntOptions::new(-200, 200))?
            .value as f64;

        let rand3_x = generator
            .random_int(RandomIntOptions::new(-200, -100))?
            .value as f64;

        let rand3_y = generator
            .random_int(RandomIntOptions::new(-200, 200))?
            .value as f64;

        let _ = generator.random_int(RandomIntOptions::new(1, 3))?.value;

        let length = generator
            .random_int(RandomIntOptions::new(
                (BASE_LENGTH - 200.0) as i32,
                (BASE_LENGTH + 200.0) as i32,
            ))?
            .value as f64;

        let start_position_x = generator
            .random_int(RandomIntOptions::new(-300, 300))?
            .value as f64;

        let start_position_y = generator
            .random_int(RandomIntOptions::new(-300, 300))?
            .value as f64;

        let start_position_z = generator
            .random_int(RandomIntOptions::new(-DEPTH as i32, DEPTH as i32))?
            .value as f64;

        let final_feather_count = FEATHERS_COUNT
            + generator
                .random_int(RandomIntOptions::new(
                    -(FEATHERS_COUNT / 2),
                    FEATHERS_COUNT / 2,
                ))?
                .value as i32;

        for index in 0..final_feather_count {
            let path = format!(
                "sb/feather/feather{}.png",
                generator.random_int(RandomIntOptions::new(2, 4))?.value
            );

            let s_time = delay + START_TIME + FADE_TIME * index as f64;
            let color_num = generator.random_int(RandomIntOptions::new(0, 2))?.value;
            let feather_color = if color_num > 0 { FEATHER1 } else { BLACK };
            let delta = index as f64 / (FEATHERS_COUNT - 1) as f64;

            let x_offset = if delta < 0.5 {
                Math::lerp((rand1_x, rand2_x, delta * 2.0))?
            } else {
                Math::lerp((rand2_x, rand3_x, delta * 2.0 - 1.0))?
            };

            let y_offset = if delta < 0.5 {
                Math::lerp((rand1_y, rand2_y, delta * 2.0))?
            } else {
                Math::lerp((rand2_y, rand3_y, delta * 2.0 - 1.0))?
            };

            let position = Keyframe3::new(
                s_time,
                vec![
                    start_position_x + x_offset,
                    start_position_y + y_offset,
                    start_position_z + index as f64 * length,
                ],
            );

            let opacity = vec![
                Keyframe1::new(s_time, 0.0),
                Keyframe1::new(s_time + FADE_TIME, 1.0),
            ];

            let rotation = vec![
                Keyframe1::new(
                    START_TIME,
                    generator.random_int(RandomIntOptions::new(-1, 1))?.value as f64,
                ),
                Keyframe1::new(
                    END_TIME,
                    generator.random_int(RandomIntOptions::new(-1, 1))?.value as f64,
                ),
            ];

            let start_scale = if index % 2 == 0 {
                -((generator.random((0.05, 0.5))? as f32) as f64)
            } else {
                (generator.random((0.05, 0.5))? as f32) as f64
            };

            let end_scale = if index % 2 == 0 {
                -((generator.random((0.05, 0.5))? as f32) as f64)
            } else {
                (generator.random((0.05, 0.5))? as f32) as f64
            };

            let pulse_base =
                Math::lerp((start_scale, end_scale, (73158.0 - START_TIME) / duration))?;

            let reset_duration = 50.0 + 20.0 * index as f64;

            let mut scale = vec![
                Keyframe2::new(START_TIME, vec![start_scale, start_scale]),
                Keyframe2::new(END_TIME, vec![end_scale, end_scale]),
                Keyframe2::new(73158.0, vec![pulse_base, pulse_base]),
                Keyframe2::new(
                    73176.0,
                    vec![
                        (generator.random((0.5, 2.0))? as f32) as f64,
                        (generator.random((0.5, 2.0))? as f32) as f64,
                    ],
                ),
                Keyframe2::new(73176.0 + reset_duration, vec![pulse_base, pulse_base]),
            ];

            let color = vec![
                Keyframe4::new(
                    0.0,
                    vec![
                        feather_color.r,
                        feather_color.g,
                        feather_color.b,
                        feather_color.a,
                    ],
                ),
                Keyframe4::new(
                    73158.0,
                    vec![
                        feather_color.r,
                        feather_color.g,
                        feather_color.b,
                        feather_color.a,
                    ],
                ),
                Keyframe4::new(73176.0, vec![ROYAL_BLUE.r, ROYAL_BLUE.g, ROYAL_BLUE.b, 1.0]),
                Keyframe4::new(
                    73176.0 + reset_duration,
                    vec![
                        feather_color.r,
                        feather_color.g,
                        feather_color.b,
                        feather_color.a,
                    ],
                ),
            ];

            if index as i64
                >= generator
                    .random_int(RandomIntOptions::new(0, final_feather_count))?
                    .value
            {
                let pulse_reset = (beat_duration / 8.0).trunc();
                let mut time = START_TIME;

                while time < END_TIME {
                    if time >= 88158.0 || (time >= 73045.0 && time < 73499.0) {
                        time += int_beat;
                        continue;
                    }

                    let base =
                        Math::lerp((start_scale, end_scale, (time - START_TIME) / duration))?;

                    scale.push(Keyframe2::new(time, vec![base, base]));
                    scale.push(Keyframe2::new(time + 18.0, vec![base + 0.03, base + 0.03]));
                    scale.push(Keyframe2::new(time + 18.0 + pulse_reset, vec![base, base]));
                    time += int_beat;
                }
            }

            scale.sort_by(|a, b| a.time.partial_cmp(&b.time).unwrap());

            let child = layer.create_sprite(Layer3dSpriteCreateOptions {
                origin: Some(4),
                ..Layer3dSpriteCreateOptions::new(path)
            })?;

            let mut child_model: Node3d = child.value().clone();
            child_model.position = Some(vec![position]);
            child_model.opacity = Some(opacity);
            child_model.sprite_rotation = Some(rotation);

            child_model.scale = Some(
                scale
                    .into_iter()
                    .map(|key| Keyframe3::new(key.time, vec![key.value[0], key.value[1], 1.0]))
                    .collect(),
            );

            child_model.color = Some(color);
            children.push(child_model);
        }
    }

    root_model.children = Some(children);

    let scene = Scene {
        scene2d: None,
        scene3d: Some(Some(Box::new(Scene3d::new(vec![root_model])))),
    };

    let scene_world = world.add_scene(WorldAddSceneOptions::new(scene))?;

    let camera = generator.create_camera3d(GeneratorCamera3dCreateOptions {
        name: Some("abstract feathers camera".to_string()),
        ..Default::default()
    })?;

    let mut camera_model = camera.value().clone();

    camera_model.position = Some(vec![
        Keyframe3::new(START_TIME, vec![0.0, 0.0, 4000.0]),
        Keyframe3::new(END_TIME, vec![0.0, 0.0, 4000.0]),
    ]);

    camera_model.near_clip = Some(vec![Keyframe1::new(START_TIME, 1000.0)]);
    camera_model.near_fade = Some(vec![Keyframe1::new(START_TIME, 3000.0)]);
    camera_model.far_fade = Some(vec![Keyframe1::new(START_TIME, 700000.0)]);
    camera_model.far_clip = Some(vec![Keyframe1::new(START_TIME, 800000.0)]);
    camera_model.resolution = Some(Some(vec![1366.0, 768.0]));

    let with_camera = scene_world.add_camera(WorldAddCameraOptions::new(SceneCameraValue {
        camera2d: None,
        camera3d: Some(Some(Box::new(camera_model))),
    }))?;

    with_camera.generate(WorldGenerateOptions {
        options: Some(BakeOptions {
            start_time: Some(Some(START_TIME)),
            end_time: Some(Some(END_TIME)),
            time_step: Some(Some(500.0)),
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
