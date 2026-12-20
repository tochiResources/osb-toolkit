use super::*;
use crate::math::Vec4;

fn point_at(node: &Node3d, point: Vec3) -> Vec3 {
    let v = node
        .transform_at(0.0)
        .transform_vec4(Vec4::new(point.x, point.y, point.z, 1.0));
    Vec3::new(v.x, v.y, v.z)
}

#[test]
fn bulk_add_children_appends_in_order() {
    let mut root = Node3d::default();
    root.add_children(vec![
        Box::new(Node3d {
            name: "first".to_string(),
            ..Node3d::default()
        }) as Box<dyn Object3d>,
        Box::new(Sprite3d::new("sb/dot.png", OsbOrigin::Centre)) as Box<dyn Object3d>,
    ]);
    assert_eq!(root.children.len(), 2);
    assert_eq!(root.children[0].name(), "first");
    let mut leaves = Vec::new();
    root.children[1].leaves(&mut leaves);
    assert_eq!(leaves.len(), 1);
    assert_eq!(leaves[0].sprite_path, "sb/dot.png");
}

#[test]
fn pivot_scales_about_a_local_point() {
    let mut node = Node3d::default();
    node.scale.add(0.0, Vec3::new(2.0, 2.0, 2.0));
    // Without a pivot, the local origin maps to the node position (origin).
    assert!(point_at(&node, Vec3::ZERO).length() < 1e-9);
    node.pivot.add(0.0, Vec3::new(1.0, 0.0, 0.0));
    // The pivot point itself is invariant under rotation/scale.
    assert!(point_at(&node, Vec3::new(1.0, 0.0, 0.0)).length() < 1e-9);
    // The origin now maps to -(pivot * scale).
    assert!((point_at(&node, Vec3::ZERO).x + 2.0).abs() < 1e-9);
}

#[test]
fn timeline_composes_an_extra_local_transform() {
    let mut node = Node3d::default();
    let mut timeline = TransformTimeline3d::new();
    let mut position = KeyframedValue::new();
    position.add(0.0, Vec3::new(2.0, 0.0, 0.0));
    timeline.position.add(
        crate::animations::keyframes::Channel::Vector3(position),
        0.0,
    );
    let mut opacity = KeyframedValue::new();
    opacity.add(0.0, 0.5);
    timeline
        .opacity
        .add(crate::animations::keyframes::Channel::Scalar(opacity), 0.0);
    node.timeline = Some(timeline);

    let state = state_of(&node, 0.0, &Object3dState::initial());
    let origin = state
        .world_transform
        .transform_vec4(Vec4::new(0.0, 0.0, 0.0, 1.0));
    assert!((origin.x - 2.0).abs() < 1e-9, "origin = {origin:?}");
    assert!((state.opacity - 0.5).abs() < 1e-9);
}

#[test]
fn per_axis_and_quaternion_rotation_override_euler() {
    let mut node = Node3d::default();
    node.rotation.add(0.0, Vec3::new(1.0, 2.0, 3.0));
    node.rotation_x.add(0.0, 0.5);
    node.rotation_y.add(0.0, 0.0);
    node.rotation_z.add(0.0, 0.0);
    let rotation = node.euler_rotation_at(0.0);
    assert!((rotation.x - 0.5).abs() < 1e-9);
    assert!((rotation.y).abs() < 1e-9);
    assert!((rotation.z).abs() < 1e-9);

    node.orientation.add(
        0.0,
        Quaternion::from_euler_angles(0.0, 0.0, std::f64::consts::FRAC_PI_2),
    );
    let point = point_at(&node, Vec3::new(1.0, 0.0, 0.0));
    assert!(point.x.abs() < 1e-9, "point = {point:?}");
    assert!((point.y - 1.0).abs() < 1e-9, "point = {point:?}");
}

#[test]
fn object_state_tracks_previous_rotation_time_and_flip() {
    let mut node = Node3d::default();
    node.rotation_x.add(0.0, 0.0);
    node.rotation_x.add(1000.0, 1.0);
    let state = state_of(&node, 500.0, &Object3dState::initial());
    assert_eq!(state.time, 500.0);
    assert!((state.rotation_xyz.x - 0.5).abs() < 1e-9);
    assert!((state.rotation_before.x - (500.0 - 33.3) / 1000.0).abs() < 1e-6);

    let mut flipped = state;
    flipped.rotation_flip(true);
    assert!((flipped.rotation_xyz.x + 0.5).abs() < 1e-9);
    flipped.rotation_flip(false);
    assert!((flipped.rotation_xyz.x + 0.5).abs() < 1e-9);
}
