use super::*;

fn ramp_position(from: Vec2, to: Vec2, end: f64) -> Channel {
    let mut kv = KeyframedValue::new();
    kv.add(0.0, from);
    kv.add(end, to);
    Channel::Vector2(kv)
}

/// The position at `time` from `move` or split `moveX`/`moveY` commands.
fn sample_move(commands: &[KindedCommand], time: f64) -> Vec2 {
    let at = |kind: CommandType| {
        let matching: Vec<&crate::storyboarding::Command> = commands
            .iter()
            .filter(|(command_kind, _)| *command_kind == kind)
            .map(|(_, command)| command)
            .collect();
        matching
            .iter()
            .rev()
            .find(|command| command.start_time <= time)
            .or(matching.first())
            .map(|command| command.value_at(time))
    };
    if let Some(value) = at(CommandType::Move) {
        return value.as_vec2();
    }
    Vec2::new(
        at(CommandType::MoveX).expect("a move command").as_scalar(),
        at(CommandType::MoveY).expect("a move command").as_scalar(),
    )
}

fn sprite_with_position(texture: &str, from: Vec2, to: Vec2, end: f64) -> Box<dyn Object2d> {
    let mut sprite = Sprite2d::new(texture, OsbOrigin::Centre);
    sprite.node.position = ramp_position(from, to, end);
    Box::new(sprite)
}

#[test]
fn multithreaded_and_single_threaded_scene2d_match() {
    let mut root = Node2d::new("root");
    for index in 0..8 {
        root.add(sprite_with_position(
            &format!("sb/dot{index}.png"),
            Vec2::new(index as f64 * 10.0, 0.0),
            Vec2::new(100.0 + index as f64 * 5.0, 50.0),
            1000.0,
        ));
    }
    let scene = Scene2d::from_root(root);
    let parallel = scene.resolve(&Scene2dOptions {
        start_time: 0.0,
        end_time: 1000.0,
        multithreaded: true,
        ..Scene2dOptions::default()
    });
    let serial = scene.resolve(&Scene2dOptions {
        start_time: 0.0,
        end_time: 1000.0,
        multithreaded: false,
        ..Scene2dOptions::default()
    });
    assert_eq!(parallel, serial);
}

#[test]
fn bulk_add_children_appends_in_order() {
    let mut root = Node2d::new("root");
    root.add_children(vec![
        Box::new(Node2d::new("first")) as Box<dyn Object2d>,
        Box::new(Node2d::new("second")) as Box<dyn Object2d>,
    ]);
    assert_eq!(root.children.len(), 2);
    assert_eq!(root.children[0].name(), "first");
    assert_eq!(root.children[1].name(), "second");
}

#[test]
fn a_leaf_sprite_resolves_to_move_scale_and_fade() {
    let mut root = Node2d::default();
    root.add(sprite_with_position(
        "sb/dot.png",
        Vec2::ZERO,
        Vec2::new(100.0, 0.0),
        100.0,
    ));
    let scene = Scene2d::from_root(root);
    let resolved = scene.resolve(&Scene2dOptions::default());
    assert_eq!(resolved.len(), 1);
    let start = sample_move(&resolved[0].commands, 0.0);
    let end = sample_move(&resolved[0].commands, 100.0);
    assert!((end.x - 100.0).abs() < 1e-6, "end = {end:?}");
    assert!(start.x.abs() < 1e-6);
}

#[test]
fn a_parent_translate_cascades_into_children() {
    let mut root = Node2d::new("root");
    root.position = ramp_position(Vec2::ZERO, Vec2::new(0.0, 50.0), 100.0);
    root.add(sprite_with_position(
        "sb/dot.png",
        Vec2::ZERO,
        Vec2::new(100.0, 0.0),
        100.0,
    ));

    let scene = Scene2d::from_root(root);
    let resolved = scene.resolve(&Scene2dOptions::default());
    let end = sample_move(&resolved[0].commands, 100.0);
    // Child moves +100x locally; the parent adds +50y.
    assert!((end.x - 100.0).abs() < 1e-4, "end = {end:?}");
    assert!((end.y - 50.0).abs() < 1e-4, "end = {end:?}");
}

#[test]
fn parent_scale_composes_into_child_scale() {
    let mut root = Node2d::new("root");
    {
        let mut kv = KeyframedValue::new();
        kv.add(0.0, Vec2::new(1.0, 1.0));
        kv.add(100.0, Vec2::new(2.0, 2.0));
        root.scale = Channel::Vector2(kv);
    }
    root.add(Box::new(Sprite2d::new("sb/dot.png", OsbOrigin::Centre)));
    let scene = Scene2d::from_root(root);
    let resolved = scene.resolve(&Scene2dOptions::default());
    let command = resolved[0]
        .commands
        .iter()
        .find(|(kind, _)| *kind == CommandType::Scale)
        .map(|(_, command)| command)
        .unwrap();
    assert!((command.value_at(100.0).as_scalar() - 2.0).abs() < 1e-4);
}

#[test]
fn top_down_control_reaches_every_descendant() {
    let mut root = Node2d::new("root");
    root.add(Box::new(Sprite2d::new("sb/a.png", OsbOrigin::Centre)));
    let mut child = Node2d::new("child");
    child.add(Box::new(Sprite2d::new("sb/b.png", OsbOrigin::Centre)));
    root.add(Box::new(child));
    // Translating the root shifts both leaves' resolved positions.
    root.translate(Vec2::new(20.0, 10.0));
    let scene = Scene2d::from_root(root);
    let resolved = scene.resolve(&Scene2dOptions::default());
    assert_eq!(resolved.len(), 2);
    for sprite in &resolved {
        let start = sample_move(&sprite.commands, 0.0);
        assert!((start.x - 20.0).abs() < 1e-6);
        assert!((start.y - 10.0).abs() < 1e-6);
    }
}

#[test]
fn flatten_collapses_the_whole_scene() {
    let mut root = Node2d::default();
    root.add(sprite_with_position(
        "sb/dot.png",
        Vec2::ZERO,
        Vec2::new(100.0, 0.0),
        100.0,
    ));
    root.flatten(None, FlattenMode::Last);
    let scene = Scene2d::from_root(root);
    let resolved = scene.resolve(&Scene2dOptions::default());
    let moves = resolved[0]
        .commands
        .iter()
        .filter(|(kind, _)| *kind == CommandType::Move)
        .count();
    assert_eq!(moves, 1);
}

fn ramp_timeline(from: Vec2, to: Vec2, end: f64) -> Timeline {
    let mut timeline = Timeline::new();
    timeline.add(ramp_position(from, to, end), 0.0);
    timeline
}

#[test]
fn a_node_timeline_composes_an_extra_local_transform() {
    let mut root = Node2d {
        position: ramp_position(Vec2::ZERO, Vec2::new(50.0, 0.0), 100.0),
        ..Node2d::default()
    };
    let mut timeline = TransformTimeline2d::new();
    timeline.position = ramp_timeline(Vec2::ZERO, Vec2::new(30.0, 0.0), 100.0);
    root.timeline = Some(timeline);
    root.add(Box::new(Sprite2d::new("sb/dot.png", OsbOrigin::Centre)));

    let scene = Scene2d::from_root(root);
    let resolved = scene.resolve(&Scene2dOptions::default());
    // The node moves +50 and its timeline adds +30 in the node's local space.
    let end = sample_move(&resolved[0].commands, 100.0);
    assert!((end.x - 80.0).abs() < 1e-4, "end = {end:?}");
}

#[test]
fn node_in_and_out_points_clip_the_sampled_range() {
    let mut root = Node2d {
        position: ramp_position(Vec2::ZERO, Vec2::new(100.0, 0.0), 100.0),
        active_spans: vec![ActiveSpan::new(Some(25.0), None)],
        ..Node2d::default()
    };
    let mut child = Sprite2d::new("sb/dot.png", OsbOrigin::Centre);
    child.node.active_spans = vec![ActiveSpan::new(None, Some(75.0))];
    root.add(Box::new(child));
    let scene = Scene2d::from_root(root);
    let resolved = scene.resolve(&Scene2dOptions::default());
    let start = resolved[0]
        .commands
        .iter()
        .map(|(_, command)| command.start_time)
        .fold(f64::INFINITY, f64::min);
    let end = resolved[0]
        .commands
        .iter()
        .map(|(_, command)| command.end_time)
        .fold(f64::NEG_INFINITY, f64::max);
    assert_eq!((start, end), (25.0, 75.0));
    // The cut keeps the motion: the position at the in point is the ramp's.
    assert!((sample_move(&resolved[0].commands, 25.0).x - 25.0).abs() < 1e-3);
}

#[test]
fn several_node_spans_resolve_to_one_sprite_each() {
    let mut root = Node2d {
        position: ramp_position(Vec2::ZERO, Vec2::new(100.0, 0.0), 100.0),
        active_spans: vec![
            ActiveSpan::between(60.0, 90.0),
            ActiveSpan::between(10.0, 30.0),
        ],
        ..Node2d::default()
    };
    root.add(Box::new(Sprite2d::new("sb/dot.png", OsbOrigin::Centre)));
    let resolved = Scene2d::from_root(root).resolve(&Scene2dOptions::default());
    let ranges: Vec<(f64, f64)> = resolved
        .iter()
        .map(|sprite| {
            let start = sprite
                .commands
                .iter()
                .map(|(_, c)| c.start_time)
                .fold(f64::INFINITY, f64::min);
            let end = sprite
                .commands
                .iter()
                .map(|(_, c)| c.end_time)
                .fold(f64::NEG_INFINITY, f64::max);
            (start, end)
        })
        .collect();
    assert_eq!(ranges, vec![(10.0, 30.0), (60.0, 90.0)]);
}

#[test]
fn a_line_leaf_resolves_to_a_stretched_sprite() {
    let mut line = Line2d::new("sb/line.png", OsbOrigin::CentreLeft);
    line.start = constant_vec2(Vec2::new(10.0, 20.0));
    line.end = constant_vec2(Vec2::new(110.0, 20.0));
    line.thickness = constant_scalar(4.0);
    line.bitmap_size = Vec2::new(100.0, 100.0);

    let mut root = Node2d::default();
    root.add(Box::new(line));
    let scene = Scene2d::from_root(root);
    let resolved = scene.resolve(&Scene2dOptions::default());
    assert_eq!(resolved.len(), 1);
    assert_eq!(resolved[0].texture_path, "sb/line.png");
    assert_eq!(resolved[0].origin, OsbOrigin::CentreLeft);
    let start = sample_move(&resolved[0].commands, 0.0);
    assert!((start.x - 10.0).abs() < 1e-6);
    assert!((start.y - 20.0).abs() < 1e-6);
    let scale = resolved[0]
        .commands
        .iter()
        .find(|(kind, _)| *kind == CommandType::ScaleVec)
        .map(|(_, command)| command.value_at(0.0).as_vec2())
        .expect("a scale command");
    assert!((scale.x - 1.0).abs() < 1e-6);
    assert!((scale.y - 4.0).abs() < 1e-6);
}

#[test]
fn a_triangle_leaf_resolves_to_two_filled_sprites() {
    let mut triangle = Triangle2d::new("sb/tri.png", OsbOrigin::TopLeft);
    triangle.points = [
        constant_vec2(Vec2::new(0.0, 0.0)),
        constant_vec2(Vec2::new(100.0, 0.0)),
        constant_vec2(Vec2::new(0.0, 100.0)),
    ];
    triangle.bitmap_size = Vec2::new(100.0, 100.0);

    let mut root = Node2d::default();
    root.add(Box::new(triangle));
    let scene = Scene2d::from_root(root);
    let resolved = scene.resolve(&Scene2dOptions::default());
    assert_eq!(resolved.len(), 2);
    assert!(resolved
        .iter()
        .all(|sprite| sprite.texture_path == "sb/tri.png"));
    assert!(resolved.iter().any(|sprite| sprite.flip_h));
    assert!(resolved.iter().any(|sprite| !sprite.flip_h));
}

#[test]
fn a_mesh_leaf_resolves_per_face() {
    let mut mesh = Mesh2d::new();
    mesh.texture_path = "sb/mesh.png".to_string();
    mesh.bitmap_size = Vec2::new(100.0, 100.0);
    mesh.vertices = vec![
        Vec2::new(0.0, 0.0),
        Vec2::new(100.0, 0.0),
        Vec2::new(0.0, 100.0),
        Vec2::new(100.0, 100.0),
    ];
    mesh.faces = vec![
        MeshFace2d {
            indices: vec![0, 1, 2],
            material: None,
        },
        MeshFace2d {
            indices: vec![1, 3, 2, 0],
            material: None,
        },
    ];

    let mut root = Node2d::default();
    root.add(Box::new(mesh));
    let scene = Scene2d::from_root(root);
    let resolved = scene.resolve(&Scene2dOptions::default());
    assert_eq!(resolved.len(), 3);
    assert!(resolved
        .iter()
        .all(|sprite| sprite.texture_path == "sb/mesh.png"));
}

#[test]
fn a_node_timeline_multiplies_opacity() {
    let mut root = Node2d::default();
    root.set_opacity(0.5);
    let mut timeline = TransformTimeline2d::new();
    let mut opacity = KeyframedValue::new();
    opacity.add(0.0, 0.5);
    timeline.opacity.add(Channel::Scalar(opacity), 0.0);
    root.timeline = Some(timeline);
    root.add(Box::new(Sprite2d::new("sb/dot.png", OsbOrigin::Centre)));

    let scene = Scene2d::from_root(root);
    let resolved = scene.resolve(&Scene2dOptions::default());
    let fade = resolved[0]
        .commands
        .iter()
        .find(|(kind, _)| *kind == CommandType::Fade)
        .map(|(_, command)| command)
        .expect("a fade command");
    assert!((fade.value_at(0.0).as_scalar() - 0.25).abs() < 1e-6);
}

#[test]
fn sprite_dof_lod_fallbacks_bake_with_texture_and_opacity() {
    let mut sprite = Sprite2d::new("sb/base.png", OsbOrigin::Centre);
    sprite.node.dof_level = 1;
    sprite.node.dof_sprites = vec![crate::storyboarding::SpriteFallback {
        texture_path: "sb/dof.png".to_string(),
        level: 1,
        opacity: 0.5,
    }];
    let mut root = Node2d::default();
    root.add(Box::new(sprite));
    let scene = Scene2d::from_root(root);
    let storyboard = scene.bake(&Scene2dOptions::default());
    let sprites: Vec<_> = storyboard
        .layers()
        .flat_map(|layer| layer.sprites())
        .collect();
    assert_eq!(sprites.len(), 1);
    assert_eq!(sprites[0].texture_path, "sb/dof.png");
    assert!((sprites[0].opacity_at(0.0) - 0.5).abs() < 1e-6);
}
