use super::*;
use crate::math::Vec3;
use crate::storyboarding3d::camera::PerspectiveCamera;
use crate::storyboarding3d::node::{Node3d, Sprite3d};

fn facing_camera() -> PerspectiveCamera {
    let mut camera = PerspectiveCamera::default();
    camera.position_z.add(0.0, 5.0);
    camera
}

fn centered_sprite() -> Node3d {
    let mut root = Node3d::default();
    root.add(Box::new(Sprite3d::new("sb/dot.png", OsbOrigin::Centre)));
    root
}

#[test]
fn sprite_at_origin_projects_to_storyboard_centre() {
    let camera = facing_camera();
    let scene = centered_sprite();
    let baked = bake(&scene, &camera, &BakeOptions::default());
    assert_eq!(baked.sprites.len(), 1);
    let position = baked.sprites[0].position.value_at(0.0).unwrap();
    // 854x480 storyboard, sprite at world origin -> centre (427, 240).
    assert!((position.x - 427.0).abs() < 0.5, "x = {}", position.x);
    assert!((position.y - 240.0).abs() < 0.5, "y = {}", position.y);
}

#[test]
fn constant_sprite_simplifies_to_one_span() {
    let camera = facing_camera();
    let scene = centered_sprite();
    let baked = bake(&scene, &camera, &BakeOptions::default());
    let commands = baked.sprites[0].commands();
    // Position and scale are constant, so each simplifies to a single span.
    let moves = commands
        .iter()
        .filter(|c| c.kind == CommandKind::Move)
        .count();
    assert_eq!(moves, 1);
    assert!(commands.len() >= 4);
}

#[test]
fn multithreaded_and_single_threaded_match() {
    let camera = facing_camera();
    let scene = centered_sprite();
    let parallel = bake(
        &scene,
        &camera,
        &BakeOptions {
            multithreaded: true,
            ..Default::default()
        },
    );
    let serial = bake(
        &scene,
        &camera,
        &BakeOptions {
            multithreaded: false,
            ..Default::default()
        },
    );
    assert_eq!(
        parallel.sprites[0].position.keyframes().len(),
        serial.sprites[0].position.keyframes().len()
    );
    assert_eq!(
        parallel.sprites[0].position.value_at(250.0),
        serial.sprites[0].position.value_at(250.0)
    );
}

#[test]
fn multithreaded_and_single_threaded_many_sprites_match() {
    let camera = facing_camera();
    let mut root = Node3d::default();
    for index in 0..8 {
        let mut sprite = Sprite3d::new(format!("sb/dot{index}.png"), OsbOrigin::Centre);
        sprite
            .node
            .position
            .add(0.0, Vec3::new(index as f64 * 0.1, 0.0, 0.0));
        sprite
            .node
            .position
            .add(1000.0, Vec3::new(index as f64 * -0.1, 0.2, 0.0));
        root.add(Box::new(sprite));
    }
    let parallel = bake(
        &root,
        &camera,
        &BakeOptions {
            multithreaded: true,
            ..Default::default()
        },
    );
    let serial = bake(
        &root,
        &camera,
        &BakeOptions {
            multithreaded: false,
            ..Default::default()
        },
    );
    assert_eq!(parallel.sprites.len(), 8);
    assert_eq!(serial.sprites.len(), 8);
    for (parallel, serial) in parallel.sprites.iter().zip(&serial.sprites) {
        assert_eq!(parallel.sprite_path, serial.sprite_path);
        assert_eq!(
            parallel.position.keyframes().len(),
            serial.position.keyframes().len()
        );
        for time in [0.0, 250.0, 500.0, 750.0, 1000.0] {
            assert_eq!(
                parallel.position.value_at(time),
                serial.position.value_at(time)
            );
            assert_eq!(
                parallel.opacity.value_at(time),
                serial.opacity.value_at(time)
            );
        }
    }
}

#[test]
fn additive_sprite_emits_a_parameter_span() {
    let camera = facing_camera();
    let mut root = Node3d::default();
    let mut sprite = Sprite3d::new("sb/dot.png", OsbOrigin::Centre);
    sprite.additive = true;
    root.add(Box::new(sprite));
    let baked = bake(&root, &camera, &BakeOptions::default());
    assert!(baked.sprites[0]
        .commands()
        .iter()
        .any(|c| c.kind == CommandKind::Additive));
}

#[test]
fn a_moving_node_bakes_multiple_move_spans() {
    let camera = facing_camera();
    let mut root = Node3d::default();
    let mut node = Node3d::default();
    node.position.add(0.0, Vec3::new(-1.0, 0.0, 0.0));
    node.position.add(1000.0, Vec3::new(1.0, 0.0, 0.0));
    node.add(Box::new(Sprite3d::new("sb/dot.png", OsbOrigin::Centre)));
    root.add(Box::new(node));
    let baked = bake(&root, &camera, &BakeOptions::default());
    let moves = baked.sprites[0]
        .commands()
        .iter()
        .filter(|c| matches!(c.kind, CommandKind::Move | CommandKind::MoveX))
        .count();
    // Perspective motion is non-linear in screenspace, so it may keep more
    // than one span; the direction is what matters here.
    assert!(moves >= 1);
    let start = baked.sprites[0].position.value_at(0.0).unwrap();
    let end = baked.sprites[0].position.value_at(1000.0).unwrap();
    assert!(
        end.x > start.x,
        "expected rightward motion: {} -> {}",
        start.x,
        end.x
    );
}

#[test]
fn adaptive_sampling_is_deterministic_and_simplifies_static_motion() {
    let camera = facing_camera();
    let scene = centered_sprite();
    let adaptive = bake(&scene, &camera, &BakeOptions::default());
    // A static sprite needs only the two endpoints.
    assert_eq!(adaptive.sprites[0].position.keyframes().len(), 2);

    let fixed = bake(
        &scene,
        &camera,
        &BakeOptions {
            adaptive_sampling: false,
            ..Default::default()
        },
    );
    assert!(fixed.sprites[0].position.keyframes().len() <= 2);
}

#[test]
fn depth_sort_orders_nearer_sprites_last() {
    let camera = facing_camera();
    let mut root = Node3d::default();
    let mut near = Sprite3d::new("sb/near.png", OsbOrigin::Centre);
    near.node.z_depth.add(0.0, 10.0);
    let mut far = Sprite3d::new("sb/far.png", OsbOrigin::Centre);
    far.node.z_depth.add(0.0, -10.0);
    // Add the near sprite first; depth sort must move it after the far one.
    root.add(Box::new(near));
    root.add(Box::new(far));
    let baked = bake(&root, &camera, &BakeOptions::default());
    assert_eq!(baked.sprites[0].sprite_path, "sb/far.png");
    assert_eq!(baked.sprites[1].sprite_path, "sb/near.png");
    assert!(baked.sprites[1].layer >= baked.sprites[0].layer);
}

#[test]
fn animation_plane_expands_frames_with_visibility_windows() {
    let camera = facing_camera();
    let mut root = Node3d::default();
    let mut sprite = Sprite3d::new("sb/a.png", OsbOrigin::Centre);
    sprite.frames = vec!["sb/a.png".into(), "sb/b.png".into(), "sb/c.png".into()];
    sprite.frame_delay = 100.0;
    root.add(Box::new(sprite));
    let options = BakeOptions {
        start_time: 0.0,
        end_time: 300.0,
        time_step: 50.0,
        adaptive_sampling: false,
        ..BakeOptions::default()
    };
    let baked = bake(&root, &camera, &options);
    assert_eq!(baked.sprites.len(), 3);
    assert_eq!(baked.sprites[0].sprite_path, "sb/a.png");
    assert_eq!(baked.sprites[1].sprite_path, "sb/b.png");
    assert_eq!(baked.sprites[2].sprite_path, "sb/c.png");
    // Frame 0 is visible at t=50; frame 1 at t=150.
    assert!(baked.sprites[0].opacity.value_at(50.0).unwrap() > 0.5);
    assert!(baked.sprites[1].opacity.value_at(50.0).unwrap() < 0.5);
    assert!(baked.sprites[1].opacity.value_at(150.0).unwrap() > 0.5);
    assert!(baked.sprites[0].opacity.value_at(150.0).unwrap() < 0.5);
}

#[test]
fn camera_lod_fallbacks_bake_texture_swaps() {
    let mut camera = PerspectiveCamera::default();
    camera.position_z.add(0.0, 5.0);
    let mut root = Node3d::default();
    let mut sprite = Sprite3d::new("sb/base.png", OsbOrigin::Centre);
    sprite.node.lod_sprites = vec![crate::storyboarding::SpriteFallback {
        texture_path: "sb/lod.png".to_string(),
        level: 4,
        opacity: 0.5,
    }];
    sprite.node.position.add(0.0, Vec3::new(0.0, 0.0, 0.0));
    sprite
        .node
        .position
        .add(1000.0, Vec3::new(0.0, 0.0, -5000.0));
    root.add(Box::new(sprite));
    let options = BakeOptions {
        start_time: 0.0,
        end_time: 1000.0,
        time_step: 100.0,
        adaptive_sampling: false,
        multithreaded: false,
        ..BakeOptions::default()
    };
    let baked = bake(&root, &camera, &options);
    assert_eq!(baked.sprites.len(), 1);
    assert!(
        !baked.sprites[0].texture_swaps.is_empty(),
        "expected a LOD texture swap"
    );
    let storyboard = crate::storyboarding3d::bake_to_storyboard(&baked);
    let sprites: Vec<_> = storyboard
        .layers()
        .flat_map(|layer| layer.sprites())
        .collect();
    assert!(sprites.len() >= 2, "expected swapped sprite pieces");
    assert!(sprites
        .iter()
        .any(|sprite| sprite.texture_path == "sb/base.png"));
    assert!(sprites
        .iter()
        .any(|sprite| sprite.texture_path == "sb/lod.png"));
}
