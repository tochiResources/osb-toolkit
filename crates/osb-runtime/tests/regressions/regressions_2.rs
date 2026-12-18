use super::*;

#[test]
fn diagnostics_detect_non_adjacent_overlaps_and_accept_event_lines() {
    let mut storyboard = Storyboard::new();
    let sprite = storyboard
        .layer("Foreground")
        .create_sprite("sb/dot.png", OsbOrigin::Centre);
    sprite.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
    sprite.fade(50.0, 60.0, 0.0, 1.0, OsbEasing::None);
    sprite.fade(70.0, 120.0, 0.0, 1.0, OsbEasing::None);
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
        .add_eased(0.0, Color4::new(1.0, 0.0, 0.0, 1.0), OsbEasing::OutQuad);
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
            OsbEasing::None,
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
        loop_group.fade(0.0, 100.0, 0.0, 1.0, OsbEasing::None);
    }
    assert_eq!(looped.time_span(), (1000.0, 1200.0));
}
