#[test]
fn runs_the_shared_helpers_surface() {
    use osb_sdk::helpers::{keyframe, origin, scene3d, transform_commands, Channel, ChannelKey};
    use osb_sdk::models::{OsbOrigin, StoryboardCommand, StoryboardCommandKind};

    // A 2D channel (no Z) and a 3D channel both work - Z is optional.
    let two_d = Channel::new(vec![
        ChannelKey {
            time: 0.0,
            value: vec![1.0, 2.0],
            easing: None,
        },
        ChannelKey {
            time: 100.0,
            value: vec![3.0, 4.0],
            easing: None,
        },
    ]);
    let scaled = keyframe::scale_keyframes(two_d, 2.0).unwrap();
    assert_eq!(scaled.keys[1].value, vec![6.0, 8.0]);

    let three_d = Channel::new(vec![ChannelKey {
        time: 0.0,
        value: vec![1.0, 2.0, 3.0],
        easing: None,
    }]);
    let moved = keyframe::offset_keyframes(three_d, 1.0).unwrap();
    assert_eq!(moved.keys[0].value, vec![2.0, 3.0, 4.0]);

    // The 3D constructor.
    let orbit = scene3d::orbit([0.0, 0.0, 0.0], 10.0, 10.0, 0.0, std::f64::consts::TAU, 5).unwrap();
    assert_eq!(orbit.keys.len(), 5);

    // Shared origin/anchor.
    let vector = origin::origin_vector(OsbOrigin::Centre, 100.0, 100.0).unwrap();
    assert_eq!(vector.x, 50.0);

    // The same keyframe helper applied to a 2D command channel.
    let commands: Vec<StoryboardCommand> = serde_json::from_value(serde_json::json!([
        { "kind": "fade", "startTime": 0.0, "endTime": 100.0, "easing": "None",
          "start": { "kind": "scalar", "value": 0.0 }, "end": { "kind": "scalar", "value": 1.0 } },
        { "kind": "fade", "startTime": 100.0, "endTime": 200.0, "easing": "None",
          "start": { "kind": "scalar", "value": 1.0 }, "end": { "kind": "scalar", "value": 0.0 } }
    ]))
    .unwrap();
    let flattened = transform_commands(
        commands,
        StoryboardCommandKind::Fade,
        "keyframe.flatten",
        serde_json::json!({ "mode": "mean" }),
    )
    .unwrap();
    assert_eq!(flattened.len(), 1);
    assert_eq!(flattened[0].start_time, 0.0);
    assert_eq!(flattened[0].end_time, 200.0);
}

#[test]
fn runs_the_easing_timeline_and_depth_helpers() {
    use osb_sdk::helpers::{easing, origin, timeline, Channel, ChannelKey};
    use osb_sdk::models::{OsbEasing, OsbOrigin, Vector3};

    // InQuad at 0.5 is 0.25; amplifying about linear gives 0.5 + (0.25-0.5)*2 = 0.
    let amplified = easing::amplify(OsbEasing::InQuad, 0.5, 2.0).unwrap();
    assert!(amplified.abs() < 1e-6);
    assert_eq!(easing::sample(OsbEasing::OutQuad, 5).unwrap().len(), 5);

    let channel = Channel::new(vec![
        ChannelKey {
            time: 0.0,
            value: vec![0.0],
            easing: None,
        },
        ChannelKey {
            time: 100.0,
            value: vec![1.0],
            easing: None,
        },
    ]);
    let mut tl = timeline::Timeline::default();
    tl.clips.push(timeline::TimelineClip {
        start: 0.0,
        channel: channel.clone(),
    });
    tl.clips.push(timeline::TimelineClip {
        start: 200.0,
        channel,
    });
    assert_eq!(timeline::duration(&tl).unwrap(), 300.0);
    let flushed = timeline::flush(&tl).unwrap();
    assert_eq!(flushed.clips[1].channel.keys[0].time, 200.0);
    assert_eq!(timeline::merge(&tl, &tl).unwrap().clips.len(), 4);

    let anchor = origin::resolve_anchor_3d(
        OsbOrigin::Centre,
        Vector3 {
            x: 10.0,
            y: -5.0,
            z: 42.0,
        },
        100.0,
        100.0,
    )
    .unwrap();
    assert_eq!(anchor.z, 42.0);
}

#[test]
fn runs_the_command_easing_helpers() {
    use osb_sdk::models::{EasingValue, OsbEasing, StoryboardCommand, StoryboardCommandKind};
    use osb_sdk::storyboarding::commands;

    let commands: Vec<StoryboardCommand> = serde_json::from_value(serde_json::json!([
        { "kind": "fade", "startTime": 0.0, "endTime": 100.0, "easing": "None",
          "start": { "kind": "scalar", "value": 0.0 }, "end": { "kind": "scalar", "value": 1.0 } }
    ]))
    .unwrap();

    let set = commands::set_easing(commands.clone(), OsbEasing::InQuad).unwrap();
    assert_eq!(
        *set[0].easing,
        EasingValue::EasingValueOsbEasing(OsbEasing::InQuad)
    );

    let applied =
        commands::apply_easing(commands, StoryboardCommandKind::Fade, OsbEasing::InQuad, 4)
            .unwrap();
    assert!(applied.len() > 1);
}

#[test]
fn runs_the_command_helpers() {
    use osb_sdk::models::StoryboardCommand;
    use osb_sdk::storyboarding::commands;

    let commands: Vec<StoryboardCommand> = serde_json::from_value(serde_json::json!([
        { "kind": "fade", "startTime": 0.0, "endTime": 100.0, "easing": "None",
          "start": { "kind": "scalar", "value": 0.0 }, "end": { "kind": "scalar", "value": 1.0 } },
        { "kind": "fade", "startTime": 200.0, "endTime": 300.0, "easing": "None",
          "start": { "kind": "scalar", "value": 1.0 }, "end": { "kind": "scalar", "value": 0.0 } }
    ]))
    .unwrap();

    let shifted = commands::shift_commands(commands.clone(), 50.0).unwrap();
    assert_eq!(shifted[0].start_time, 50.0);

    let selected = commands::select_commands(commands.clone(), None, Some(150.0), None).unwrap();
    assert_eq!(selected.len(), 1);
    assert_eq!(selected[0].start_time, 200.0);

    let merged = commands::merge_commands(commands.clone(), 0.0).unwrap();
    assert_eq!(merged.len(), 2);

    let duplicated = commands::duplicate_commands(commands, 1000.0, 2).unwrap();
    assert_eq!(duplicated.len(), 4);
}

#[test]
fn runs_the_color_helpers() {
    use osb_sdk::helpers::color;
    use osb_sdk::models::Color4;

    let gray = Color4 {
        r: 0.5,
        g: 0.5,
        b: 0.5,
        a: 1.0,
    };
    let lighter = color::lighten(gray, 0.25).unwrap();
    assert!((lighter.r - 0.75).abs() < 1e-6);

    let red = Color4 {
        r: 1.0,
        g: 0.0,
        b: 0.0,
        a: 1.0,
    };
    let green = color::adjust_hue(red, 120.0).unwrap();
    assert!(green.g > 0.9 && green.r < 0.1);

    // A gradient sampled halfway is the RGB midpoint.
    let black = Color4 {
        r: 0.0,
        g: 0.0,
        b: 0.0,
        a: 1.0,
    };
    let white = Color4 {
        r: 1.0,
        g: 1.0,
        b: 1.0,
        a: 1.0,
    };
    let mid = color::gradient(
        vec![
            color::ColorStop {
                offset: 0.0,
                color: black,
            },
            color::ColorStop {
                offset: 1.0,
                color: white,
            },
        ],
        0.5,
        "rgb",
        false,
    )
    .unwrap();
    assert!((mid.r - 0.5).abs() < 1e-6);

    // A gradient channel has 4-component keys.
    let channel = color::gradient_channel(
        vec![
            color::ColorStop {
                offset: 0.0,
                color: Color4 {
                    r: 0.0,
                    g: 0.0,
                    b: 0.0,
                    a: 1.0,
                },
            },
            color::ColorStop {
                offset: 1.0,
                color: Color4 {
                    r: 1.0,
                    g: 1.0,
                    b: 1.0,
                    a: 1.0,
                },
            },
        ],
        "rgb",
        5,
        0.0,
        100.0,
        false,
    )
    .unwrap();
    assert_eq!(channel.keys.len(), 5);
    assert_eq!(channel.keys[0].value.len(), 4);
}

#[test]
fn resolves_a_2d_scene_from_the_top() {
    use osb_sdk::helpers::scene2d;
    use osb_sdk::models::OsbOrigin;

    let scene = scene2d::Scene2d {
        root: scene2d::Scene2dNode {
            name: "root".to_string(),
            children: vec![scene2d::Scene2dNode {
                name: "leaf".to_string(),
                sprite: Some(scene2d::Scene2dSprite {
                    texture_path: "sb/dot.png".to_string(),
                    origin: OsbOrigin::Centre,
                    additive: false,
                    transform: None,
                    commands: Vec::new(),
                }),
                ..Default::default()
            }],
            ..Default::default()
        },
    };
    let moved = scene2d::translate(&scene, [15.0, 25.0]).unwrap();
    let resolved = scene2d::resolve(&moved, &scene2d::Scene2dOptions::default()).unwrap();
    assert_eq!(resolved.len(), 1);
    assert_eq!(resolved[0].texture_path, "sb/dot.png");
    let move_command = resolved[0]
        .commands
        .iter()
        .find(|c| c.kind == osb_sdk::models::StoryboardCommandKind::Move)
        .unwrap();
    let json = serde_json::to_value(move_command).unwrap();
    assert_eq!(json["start"]["value"]["x"], 15.0);
    assert_eq!(json["start"]["value"]["y"], 25.0);
}
