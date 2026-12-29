use super::*;
use crate::math::Vec3;

#[test]
fn orthographic_projects_center_and_right_edge() {
    let mut camera = OrthographicCamera::default();
    camera.position_z.add(0.0, 5.0);
    let state = camera.state_at(0.0);
    let center = state.to_screen(&state.view_projection, Vec3::ZERO);
    assert!((center.x - 427.0).abs() < 0.5, "center.x = {}", center.x);
    assert!((center.y - 240.0).abs() < 0.5, "center.y = {}", center.y);

    let half_w = camera.resolution.x / camera.resolution.y * (camera.resolution.y * 0.5);
    let edge = state.to_screen(&state.view_projection, Vec3::new(half_w, 0.0, 0.0));
    assert!((edge.x - 854.0).abs() < 1.0, "edge.x = {}", edge.x);
}

#[test]
fn roll_rotates_the_projected_axes() {
    let mut camera = PerspectiveCamera::default();
    camera.position_z.add(0.0, 5.0);
    camera.roll.add(0.0, std::f64::consts::FRAC_PI_2);
    let state = camera.state_at(0.0);
    // A point on the world +X axis rolls onto the screen Y axis.
    let x = state.to_screen(&state.view_projection, Vec3::new(100.0, 0.0, 0.0));
    let center = state.to_screen(&state.view_projection, Vec3::ZERO);
    assert!((x.x - center.x).abs() < 0.5, "x stays at centre: {}", x.x);
    assert!(
        (x.y - center.y).abs() > 50.0,
        "rolled x moves off centre: {} vs {}",
        x.y,
        center.y
    );
}

#[test]
fn dof_disabled_is_sharp_and_enabled_falls_off() {
    let mut camera = PerspectiveCamera::default();
    camera.position_z.add(0.0, 5.0);
    let sharp = camera.state_at(0.0);
    assert_eq!(sharp.dof_at(5.0).opacity, 1.0);
    assert_eq!(sharp.dof_at(500.0).blur_px, 0.0);

    camera.dof_focus.add(0.0, 5.0);
    camera.dof_range.add(0.0, 2.0);
    camera.dof_max_blur.add(0.0, 8.0);
    let dof = camera.state_at(0.0);
    assert_eq!(dof.dof_at(5.0).opacity, 1.0);
    let edge = dof.dof_at(7.0);
    assert!(edge.opacity < 1.0 && edge.blur_px > 0.0);
}

#[test]
fn fov_distance_and_focal_length_helpers_are_consistent() {
    let camera = PerspectiveCamera::default();
    // A 90 degree vertical FOV at 768px is a distance of half the height.
    let distance = camera.distance_for_vertical_fov(90.0);
    assert!((distance - 384.0).abs() < 1e-6, "distance = {}", distance);
    // 50mm on a 36mm sensor is ~39.6 degrees horizontal.
    let fov = camera.horizontal_fov_from_focal_length(50.0, 36.0);
    assert!((fov - 39.6).abs() < 0.1, "fov = {}", fov);
}

#[test]
fn camera_state_helper_operations_work() {
    let mut camera = PerspectiveCamera::default();
    camera.position_z.add(0.0, 5.0);
    camera.near_clip.add(0.0, 1.0);
    camera.far_clip.add(0.0, 10.0);
    let state = camera.state_at(0.0);
    let screen = state.to_screen_space(&state.view_projection, Vec3::ZERO);
    let screen2 = state.to_screen(&state.view_projection, Vec3::ZERO);
    assert!((screen.x - screen2.x).abs() < 1e-9);
    let linear = state.linearize_z(0.5);
    let expected = (2.0 * 1.0) / (10.0 + 1.0 - 0.5 * (10.0 - 1.0));
    assert!((linear - expected).abs() < 1e-9);
    assert_eq!(state.opacity_at(state.near_fade), 1.0);
}
