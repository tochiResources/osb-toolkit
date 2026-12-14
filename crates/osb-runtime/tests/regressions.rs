//! Regression tests for defects found during the SDK/OSB bug hunt.

use osb_runtime::animations::keyframes::Channel;
use osb_runtime::animations::{Easing, KeyframedValue};
use osb_runtime::diagnostics::{diagnose_osb_text, diagnose_storyboard};
use osb_runtime::mapset::{Beatmap, CurveType, HitObject, HitObjectKind, SliderPath};
use osb_runtime::math::{Color4, Vec2, Vec3};
use osb_runtime::optimize::{export_osb, merge_commands, optimize_storyboard, OptimizeOptions};
use osb_runtime::storyboarding::{
    apply_command_channel, command_channel, merge_commands as helper_merge_commands, Command,
    CommandType, CommandValue, Node2d, Object2d, OsbLayer, OsbOrigin, ParameterType,
    ParameterTypeValue, Scene2d, Scene2dOptions, Sprite2d, Storyboard,
};
use osb_runtime::storyboarding3d::{
    bake, detect_loop, merge_triangles_to_quads, parse_obj, BakeOptions, Face, Mesh3d, Node3d,
    ObjParseOptions, Object3d, PerspectiveCamera, Sprite3d,
};

fn keyed<T: Clone + osb_runtime::animations::Interpolate>(
    time: f64,
    value: T,
) -> KeyframedValue<T> {
    let mut value_at = KeyframedValue::new();
    value_at.add(time, value);
    value_at
}

fn camera() -> PerspectiveCamera {
    let mut camera = PerspectiveCamera::default();
    camera.position_z.add(0.0, 5.0);
    camera
}

#[test]
fn sampling_uses_recent_commands_not_future_end_times_and_mixes_move_axes() {
    let mut storyboard = Storyboard::new();
    let handle = storyboard.create_sprite(OsbLayer::Foreground, "sb/dot.png", OsbOrigin::Centre);
    let sprite = storyboard.sprite_mut(handle);
    sprite.fade(0.0, 100.0, 0.0, 1.0, Easing::None);
    sprite.fade(500.0, 600.0, 1.0, 0.0, Easing::None);
    assert!((sprite.opacity_at(200.0) - 1.0).abs() < 1e-9);

    sprite.move_(
        0.0,
        1000.0,
        Vec2::new(0.0, 0.0),
        Vec2::new(100.0, 100.0),
        Easing::None,
    );
    sprite.move_x(500.0, 1500.0, 100.0, 200.0, Easing::None);
    let position = sprite.position_at(750.0);
    assert!((position.x - 125.0).abs() < 1e-6, "x = {}", position.x);
    assert!((position.y - 75.0).abs() < 1e-6, "y = {}", position.y);

    sprite.scale_vec(
        0.0,
        1000.0,
        Vec2::new(1.0, 1.0),
        Vec2::new(2.0, 2.0),
        Easing::None,
    );
    sprite.scale(500.0, 1500.0, 2.0, 3.0, Easing::None);
    let scale = sprite.scale_at(750.0);
    assert!((scale.x - 2.25).abs() < 1e-6, "scale = {scale:?}");
    assert!((scale.y - 2.25).abs() < 1e-6, "scale = {scale:?}");

    sprite.color(
        0.0,
        1000.0,
        Color4::new(1.0, 0.0, 0.0, 1.0),
        Color4::new(1.0, 0.0, 0.0, 1.0),
        Easing::None,
    );
    sprite.color_hsb(
        500.0,
        1500.0,
        Color4::new(1.0 / 3.0, 1.0, 1.0, 1.0),
        Color4::new(1.0 / 3.0, 1.0, 1.0, 1.0),
        Easing::None,
    );
    let color = sprite.color_at(750.0);
    assert!((color.r - 0.0).abs() < 1e-4, "color = {color:?}");
    assert!((color.g - 1.0).abs() < 1e-4, "color = {color:?}");
    assert!((color.b - 0.0).abs() < 1e-4, "color = {color:?}");
}

#[test]
fn active_loop_commands_beat_future_top_level_commands() {
    let mut sprite = osb_runtime::storyboarding::OsbSprite::new("sb/dot.png", OsbOrigin::Centre);
    sprite.fade(5000.0, 6000.0, 0.0, 1.0, Easing::None);
    {
        let loop_group = sprite.loop_(
            0.0,
            200.0,
            2,
            osb_runtime::storyboarding::OsbLoopType::LoopOnce,
        );
        loop_group.fade(0.0, 100.0, 0.0, 1.0, Easing::None);
    }
    assert!((sprite.opacity_at(50.0) - 0.5).abs() < 1e-4);
    assert!((sprite.opacity_at(150.0) - 0.5).abs() < 1e-4);
}

#[test]
fn parameter_channels_are_subtype_specific_and_active_only() {
    let mut sprite = osb_runtime::storyboarding::OsbSprite::new("sb/dot.png", OsbOrigin::Centre);
    sprite.parameter(0.0, 100.0, ParameterType::Additive, 1.0, 1.0, Easing::None);
    sprite.parameter(
        0.0,
        100.0,
        ParameterType::FlipHorizontal,
        1.0,
        1.0,
        Easing::None,
    );
    assert!(sprite.additive_at(50.0));
    assert!(sprite.flip_h_at(50.0));
    assert!(!sprite.flip_v_at(50.0));
    assert!(!sprite.additive_at(150.0));
    assert!(!sprite.flip_h_at(150.0));

    let mut looped = osb_runtime::storyboarding::OsbSprite::new("sb/dot.png", OsbOrigin::Centre);
    {
        let loop_group = looped.loop_(
            0.0,
            200.0,
            2,
            osb_runtime::storyboarding::OsbLoopType::LoopOnce,
        );
        loop_group
            .commands_mut()
            .entry(CommandType::Parameter)
            .or_default()
            .push(Command::new(
                0.0,
                100.0,
                Easing::None,
                CommandValue::Parameter(ParameterTypeValue::FlipVertical(1.0)),
                CommandValue::Parameter(ParameterTypeValue::FlipVertical(1.0)),
            ));
    }
    assert!(looped.flip_v_at(50.0));
    assert!(looped.flip_v_at(150.0));
}

#[test]
fn merge_helpers_preserve_easing_and_parameter_subtypes() {
    let eased = vec![
        (
            CommandType::Fade,
            Command::new(
                0.0,
                100.0,
                Easing::OutQuad,
                CommandValue::Scalar(0.0),
                CommandValue::Scalar(1.0),
            ),
        ),
        (
            CommandType::Fade,
            Command::new(
                100.0,
                200.0,
                Easing::OutQuad,
                CommandValue::Scalar(1.0),
                CommandValue::Scalar(0.0),
            ),
        ),
    ];
    assert_eq!(merge_commands(&eased, 0.0).len(), 2);
    assert_eq!(helper_merge_commands(&eased, 0.0).len(), 2);

    let linear = vec![
        (
            CommandType::Fade,
            Command::new(
                0.0,
                100.0,
                Easing::None,
                CommandValue::Scalar(0.0),
                CommandValue::Scalar(1.0),
            ),
        ),
        (
            CommandType::Fade,
            Command::new(
                100.0,
                200.0,
                Easing::None,
                CommandValue::Scalar(1.0),
                CommandValue::Scalar(0.0),
            ),
        ),
    ];
    assert_eq!(merge_commands(&linear, 0.0).len(), 1);

    let different_parameters = vec![
        (
            CommandType::Parameter,
            Command::new(
                0.0,
                100.0,
                Easing::None,
                CommandValue::Parameter(ParameterTypeValue::Additive(1.0)),
                CommandValue::Parameter(ParameterTypeValue::Additive(1.0)),
            ),
        ),
        (
            CommandType::Parameter,
            Command::new(
                100.0,
                200.0,
                Easing::None,
                CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(1.0)),
                CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(1.0)),
            ),
        ),
    ];
    assert_eq!(merge_commands(&different_parameters, 0.0).len(), 2);
    assert_eq!(helper_merge_commands(&different_parameters, 0.0).len(), 2);
}

#[test]
fn command_channel_transform_keeps_parameter_subtypes_on_both_endpoints() {
    let commands = vec![
        (
            CommandType::Parameter,
            Command::new(
                0.0,
                100.0,
                Easing::None,
                CommandValue::Parameter(ParameterTypeValue::Additive(1.0)),
                CommandValue::Parameter(ParameterTypeValue::Additive(1.0)),
            ),
        ),
        (
            CommandType::Parameter,
            Command::new(
                100.0,
                200.0,
                Easing::None,
                CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(1.0)),
                CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(1.0)),
            ),
        ),
    ];
    let channel = command_channel(&commands, CommandType::Parameter).unwrap();
    let transformed = apply_command_channel(&commands, CommandType::Parameter, &channel.scale(2.0));
    assert_eq!(transformed.len(), 2);
    assert_eq!(
        transformed[0].1.start_value,
        CommandValue::Parameter(ParameterTypeValue::Additive(2.0))
    );
    assert_eq!(
        transformed[0].1.end_value,
        CommandValue::Parameter(ParameterTypeValue::Additive(2.0))
    );
    assert_eq!(
        transformed[1].1.start_value,
        CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(2.0))
    );
    assert_eq!(
        transformed[1].1.end_value,
        CommandValue::Parameter(ParameterTypeValue::FlipHorizontal(2.0))
    );
}

#[test]
fn optimize_storyboard_merge_adjacent_skips_eased_commands() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.fade(0.0, 100.0, 0.0, 1.0, Easing::OutQuad);
    sprite.fade(100.0, 200.0, 1.0, 0.0, Easing::OutQuad);
    let stats = optimize_storyboard(
        &mut storyboard,
        &OptimizeOptions {
            merge_adjacent: true,
            ..OptimizeOptions::default()
        },
    );
    assert_eq!(stats.merged, 0);
    assert_eq!(
        storyboard.layer("Foreground").sprites()[0]
            .commands()
            .get(&CommandType::Fade)
            .unwrap()
            .len(),
        2
    );
}

#[test]
fn export_osb_converts_hsb_colors_to_rgb() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.color_hsb(
        0.0,
        100.0,
        Color4::new(1.0 / 3.0, 1.0, 1.0, 1.0),
        Color4::new(0.0, 1.0, 1.0, 1.0),
        Easing::None,
    );
    let text = export_osb(&storyboard);
    assert!(
        text.contains("C,0,0,100,0,255,0,255,0,0"),
        "exported text:\n{text}"
    );
}

#[test]
fn diagnostics_detect_non_adjacent_overlaps_and_accept_event_lines() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.fade(0.0, 100.0, 0.0, 1.0, Easing::None);
    sprite.fade(50.0, 60.0, 0.0, 1.0, Easing::None);
    sprite.fade(70.0, 120.0, 0.0, 1.0, Easing::None);
    let overlaps = diagnose_storyboard(&storyboard)
        .into_iter()
        .filter(|finding| finding.code == osb_runtime::diagnostics::DiagnosticCode::CommandOverlap)
        .count();
    assert_eq!(overlaps, 2);

    let diagnostics = diagnose_osb_text(
        "osu file format v14\n\n[Events]\n0,0,\"bg.jpg\",0,0\nVideo,0,\"v.mp4\",0,0\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n",
    );
    assert!(diagnostics.is_empty(), "{diagnostics:?}");
}

#[test]
fn scene2d_respects_inheritance_flags() {
    let make_scene = |inherits_opacity: bool, inherits_color: bool, inherits_transform: bool| {
        let mut root = Node2d::new("root");
        root.opacity = Channel::Scalar(keyed(0.0, 0.5));
        root.color = Channel::Color(keyed(0.0, Color4::new(1.0, 0.0, 0.0, 1.0)));
        root.position = Channel::Vector2(keyed(0.0, Vec2::new(10.0, 0.0)));
        root.inherits_opacity = inherits_opacity;
        root.inherits_color = inherits_color;
        root.inherits_transform = inherits_transform;
        root.add(Box::new(Sprite2d::new("sb/dot.png", OsbOrigin::Centre)));
        Scene2d::from_root(root)
    };
    let options = Scene2dOptions {
        start_time: 0.0,
        end_time: 100.0,
        time_step: 100.0,
        ..Scene2dOptions::default()
    };
    let inherited = make_scene(true, true, true).resolve_channels(&options);
    assert!((inherited[0].opacity.value_at(0.0).unwrap() - 0.5).abs() < 1e-9);
    assert!((inherited[0].color.value_at(0.0).unwrap().r - 1.0).abs() < 1e-9);
    assert!((inherited[0].position.value_at(0.0).unwrap().x - 10.0).abs() < 1e-9);

    let isolated = make_scene(false, false, false).resolve_channels(&options);
    assert!((isolated[0].opacity.value_at(0.0).unwrap() - 1.0).abs() < 1e-9);
    assert!((isolated[0].color.value_at(0.0).unwrap().r - 1.0).abs() < 1e-9);
    assert!((isolated[0].color.value_at(0.0).unwrap().g - 1.0).abs() < 1e-9);
    assert!(isolated[0].position.value_at(0.0).unwrap().x.abs() < 1e-9);
}

#[test]
fn slider_position_honours_repeats() {
    let path = SliderPath::new(
        vec![Vec2::new(0.0, 0.0), Vec2::new(100.0, 0.0)],
        CurveType::Linear,
        100.0,
    );
    let mut object = HitObject::new(0.0, 200.0, Vec2::new(0.0, 0.0), HitObjectKind::Slider(path));
    object.repeats = 2;
    assert!((object.position_at_time(50.0).x - 50.0).abs() < 1e-3);
    assert!((object.position_at_time(100.0).x - 100.0).abs() < 1e-3);
    assert!((object.position_at_time(150.0).x - 50.0).abs() < 1e-3);
    assert!(object.position_at_time(200.0).x.abs() < 1e-3);
}

#[test]
fn beatmap_timing_lookup_handles_unsorted_points_and_assigns_combos() {
    let mut beatmap = Beatmap::new();
    beatmap.timing_points = vec![
        osb_runtime::mapset::ControlPoint::new(2000.0, 500.0, true),
        osb_runtime::mapset::ControlPoint::new(0.0, 400.0, true),
    ];
    assert_eq!(beatmap.timing_point_at(100.0).unwrap().time, 0.0);
    assert_eq!(beatmap.control_point_at(100.0).unwrap().time, 0.0);
    assert_eq!(beatmap.timing_point_at(2500.0).unwrap().time, 2000.0);

    beatmap.hit_objects = vec![
        HitObject::new(0.0, 0.0, Vec2::ZERO, HitObjectKind::Circle),
        HitObject::new(10.0, 10.0, Vec2::ZERO, HitObjectKind::Circle),
    ];
    beatmap.hit_objects[1].new_combo = true;
    beatmap.apply_colors();
    assert_eq!(beatmap.hit_objects[0].combo_index, 1);
    assert_eq!(beatmap.hit_objects[1].combo_index, 1);
    assert_eq!(beatmap.hit_objects[0].combo_color_index, 0);
    assert_eq!(beatmap.hit_objects[1].combo_color_index, 1);
}

#[test]
fn bake_fixed_sampling_includes_the_end_time_exactly() {
    let mut root = Node3d::default();
    let mut node = Node3d::default();
    node.position.add(0.0, Vec3::new(-1.0, 0.0, 0.0));
    node.position.add(1000.0, Vec3::new(1.0, 0.0, 0.0));
    node.add(Box::new(Sprite3d::new("sb/dot.png", OsbOrigin::Centre)));
    root.add(Box::new(node));
    let options = BakeOptions {
        start_time: 0.0,
        end_time: 1000.0,
        time_step: 300.0,
        adaptive_sampling: false,
        ..BakeOptions::default()
    };
    let baked = bake(&root, &camera(), &options);
    let keyframes = baked.sprites[0].position.keyframes();
    assert_eq!(keyframes.first().unwrap().time, 0.0);
    assert_eq!(keyframes.last().unwrap().time, 1000.0);
    assert!(keyframes.iter().all(|key| key.time <= 1000.0));
}

#[test]
fn adaptive_bake_accounts_for_color_deviation() {
    let mut root = Node3d::default();
    let mut sprite = Sprite3d::new("sb/dot.png", OsbOrigin::Centre);
    sprite
        .node
        .color
        .add_eased(0.0, Color4::new(1.0, 0.0, 0.0, 1.0), Easing::OutQuad);
    sprite
        .node
        .color
        .add(1000.0, Color4::new(0.0, 0.0, 1.0, 1.0));
    root.add(Box::new(sprite));
    let options = BakeOptions {
        start_time: 0.0,
        end_time: 1000.0,
        time_step: 250.0,
        tolerance_1d: 0.001,
        decimals: 4,
        ..BakeOptions::default()
    };
    let baked = bake(&root, &camera(), &options);
    let mid = baked.sprites[0].color.value_at(500.0).unwrap();
    assert!(mid.r < 0.3, "red at midpoint = {}", mid.r);
    assert!(mid.b > 0.7, "blue at midpoint = {}", mid.b);
}

#[test]
fn mesh_default_sprite_and_degenerate_faces_stay_aligned() {
    let options = ObjParseOptions {
        sprite_path: "sb/fallback.png".into(),
        ..ObjParseOptions::default()
    };
    let parsed = parse_obj("v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n", &options);
    let data = parsed.into_mesh(&options);
    let mut mesh = Mesh3d {
        node: Node3d::default(),
        vertices: data.vertices,
        faces: data.faces,
        bitmap_size: data.bitmap_size,
        materials: data.materials,
    };
    mesh.faces.push(Face::new(vec![0, 1, 99]));
    mesh.faces.push(Face::new(vec![0, 1]));
    let mut root = Node3d::default();
    root.add(Box::new(mesh));
    let baked = bake(&root, &camera(), &BakeOptions::default());
    assert_eq!(baked.sprites.len(), 2);
    assert!(baked
        .sprites
        .iter()
        .all(|sprite| sprite.sprite_path == "sb/fallback.png"));
}

#[test]
fn mesh_merging_keeps_triangles_with_different_materials_apart() {
    let mesh = osb_runtime::storyboarding3d::ParsedMesh {
        vertices: vec![
            Vec3::new(0.0, 0.0, 0.0),
            Vec3::new(1.0, 0.0, 0.0),
            Vec3::new(1.0, 1.0, 0.0),
            Vec3::new(0.0, 1.0, 0.0),
        ],
        faces: vec![
            Face {
                indices: vec![0, 1, 2],
                material: Some("a".into()),
            },
            Face {
                indices: vec![0, 2, 3],
                material: Some("b".into()),
            },
        ],
    };
    let merged = merge_triangles_to_quads(&mesh, 1e-6);
    assert_eq!(merged.faces.len(), 2);
    assert_eq!(merged.faces[0].material.as_deref(), Some("a"));
    assert_eq!(merged.faces[1].material.as_deref(), Some("b"));
}

#[test]
fn detect_loop_rejects_an_endpoint_only_period() {
    let samples = vec![
        (0.0, 0.0),
        (10.0, 1.0),
        (20.0, 3.0),
        (30.0, 2.0),
        (40.0, 0.0),
    ];
    assert!(detect_loop(&samples, 10.0, 100.0, 1e-6).is_none());
}

#[test]
fn sprite_time_span_ignores_infinite_triggers_and_uses_absolute_loop_times() {
    let mut sprite = osb_runtime::storyboarding::OsbSprite::new("sb/dot.png", OsbOrigin::Centre);
    let trigger = sprite.start_trigger("hit", 0);
    trigger
        .commands_mut()
        .entry(CommandType::Fade)
        .or_default()
        .push(Command::new(
            0.0,
            50.0,
            Easing::None,
            CommandValue::Scalar(0.0),
            CommandValue::Scalar(1.0),
        ));
    assert_eq!(sprite.time_span(), (0.0, 50.0));

    let mut looped = osb_runtime::storyboarding::OsbSprite::new("sb/dot.png", OsbOrigin::Centre);
    {
        let loop_group = looped.loop_(
            1000.0,
            1200.0,
            1,
            osb_runtime::storyboarding::OsbLoopType::LoopOnce,
        );
        loop_group.fade(0.0, 100.0, 0.0, 1.0, Easing::None);
    }
    assert_eq!(looped.time_span(), (1000.0, 1200.0));
}
