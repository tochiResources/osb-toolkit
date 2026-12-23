#[allow(unused_imports)]
use super::*;

impl CameraInput {
    /// Re-eases every camera channel.
    pub fn apply_easing(&mut self, easing: OsbEasing, samples: usize) {
        ease_3(&mut self.position, easing, samples);
        ease_3(&mut self.target, easing, samples);
        ease_3(&mut self.up, easing, samples);
        ease_1(&mut self.vertical_fov, easing, samples);
        ease_1(&mut self.horizontal_fov, easing, samples);
        ease_1(&mut self.near_clip, easing, samples);
        ease_1(&mut self.far_clip, easing, samples);
        ease_1(&mut self.roll, easing, samples);
        ease_1(&mut self.dof_focus, easing, samples);
        ease_1(&mut self.dof_range, easing, samples);
        ease_1(&mut self.dof_max_blur, easing, samples);
    }

    /// Re-eases every camera channel following a cubic-bezier curve.
    pub fn apply_bezier(&mut self, bezier: [f64; 4], samples: usize) {
        bezier_3(&mut self.position, bezier, samples);
        bezier_3(&mut self.target, bezier, samples);
        bezier_3(&mut self.up, bezier, samples);
        bezier_1(&mut self.vertical_fov, bezier, samples);
        bezier_1(&mut self.horizontal_fov, bezier, samples);
        bezier_1(&mut self.near_clip, bezier, samples);
        bezier_1(&mut self.far_clip, bezier, samples);
        bezier_1(&mut self.roll, bezier, samples);
        bezier_1(&mut self.dof_focus, bezier, samples);
        bezier_1(&mut self.dof_range, bezier, samples);
        bezier_1(&mut self.dof_max_blur, bezier, samples);
    }

    /// Scales every camera keyframe time about `anchor` by `factor`.
    pub fn retime(&mut self, factor: f64, anchor: f64) {
        retime_3(&mut self.position, factor, anchor);
        retime_3(&mut self.target, factor, anchor);
        retime_3(&mut self.up, factor, anchor);
        retime_1(&mut self.vertical_fov, factor, anchor);
        retime_1(&mut self.horizontal_fov, factor, anchor);
        retime_1(&mut self.near_clip, factor, anchor);
        retime_1(&mut self.far_clip, factor, anchor);
        retime_1(&mut self.roll, factor, anchor);
        retime_1(&mut self.dof_focus, factor, anchor);
        retime_1(&mut self.dof_range, factor, anchor);
        retime_1(&mut self.dof_max_blur, factor, anchor);
    }
}

/// Builds a scene with the camera kind selected by the input.
pub fn build_scene_with_camera(input: &Bake3dInput) -> (Node3d, Camera3d, BakeOptions) {
    let camera = build_camera(&input.camera);
    build_scene_parts(input, camera)
}

/// Builds the camera selected by the input.
pub fn build_camera(input: &CameraInput) -> Camera3d {
    match input.kind.unwrap_or_default() {
        CameraKind::Perspective => Camera3d::Perspective(build_perspective_camera(input)),
        CameraKind::Orthographic => Camera3d::Orthographic(build_orthographic_camera(input)),
    }
}

pub(super) fn apply_camera_identity(input: &CameraInput, camera: &mut PerspectiveCamera) {
    camera.name = input.name.clone().unwrap_or_default();
    if let Some(occlusion) = &input.occlusion {
        camera.occlusion = occlusion.clone();
    }
    camera.index = input.index;
    apply_camera_nodes(
        input,
        &mut camera.scale,
        &mut camera.z_depth,
        &mut camera.color,
        &mut camera.opacity,
        &mut camera.timeline,
    );
    camera.children = input
        .children
        .iter()
        .map(|child| build_node(child))
        .collect();
}

pub(super) fn apply_camera_identity_ortho(input: &CameraInput, camera: &mut OrthographicCamera) {
    camera.name = input.name.clone().unwrap_or_default();
    if let Some(occlusion) = &input.occlusion {
        camera.occlusion = occlusion.clone();
    }
    camera.index = input.index;
    apply_camera_nodes(
        input,
        &mut camera.scale,
        &mut camera.z_depth,
        &mut camera.color,
        &mut camera.opacity,
        &mut camera.timeline,
    );
    camera.children = input
        .children
        .iter()
        .map(|child| build_node(child))
        .collect();
}

pub(super) fn apply_camera_nodes(
    input: &CameraInput,
    scale: &mut KeyframedValue<Vec3>,
    z_depth: &mut KeyframedValue<f64>,
    color: &mut KeyframedValue<Color4>,
    opacity: &mut KeyframedValue<f64>,
    timeline: &mut Option<TransformTimeline3d>,
) {
    for kf in &input.scale {
        scale.add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
    }
    for kf in &input.z_depth {
        z_depth.add(kf.time, kf.value);
    }
    for kf in &input.color {
        color.add(
            kf.time,
            Color4::new(kf.value[0], kf.value[1], kf.value[2], kf.value[3]),
        );
    }
    for kf in &input.opacity {
        opacity.add(kf.time, kf.value);
    }
    if let Some(source) = &input.timeline {
        *timeline = Some(build_transform_timeline3d(source));
    }
}

pub(super) fn build_perspective_camera(input: &CameraInput) -> PerspectiveCamera {
    let mut camera = PerspectiveCamera::default();
    apply_camera_identity(input, &mut camera);
    apply_camera_common(
        input,
        &mut camera.resolution,
        &mut camera.position_x,
        &mut camera.position_y,
        &mut camera.position_z,
        &mut camera.target_position,
        &mut camera.up,
        &mut camera.near_clip,
        &mut camera.near_fade,
        &mut camera.far_fade,
        &mut camera.far_clip,
        &mut camera.roll,
        &mut camera.dof_focus,
        &mut camera.dof_range,
        &mut camera.dof_max_blur,
    );
    for kf in &input.vertical_fov {
        camera.vertical_fov.add(kf.time, kf.value);
    }
    for kf in &input.horizontal_fov {
        camera.horizontal_fov.add(kf.time, kf.value);
    }
    camera
}

pub(super) fn build_orthographic_camera(input: &CameraInput) -> OrthographicCamera {
    let mut camera = OrthographicCamera::default();
    apply_camera_identity_ortho(input, &mut camera);
    let mut near_fade = KeyframedValue::new();
    let mut far_fade = KeyframedValue::new();
    apply_camera_common(
        input,
        &mut camera.resolution,
        &mut camera.position_x,
        &mut camera.position_y,
        &mut camera.position_z,
        &mut camera.target_position,
        &mut camera.up,
        &mut camera.near_clip,
        &mut near_fade,
        &mut far_fade,
        &mut camera.far_clip,
        &mut camera.roll,
        &mut camera.dof_focus,
        &mut camera.dof_range,
        &mut camera.dof_max_blur,
    );
    for kf in &input.view_height {
        camera.view_height.add(kf.time, kf.value);
    }
    camera
}

#[allow(clippy::too_many_arguments)]
pub(super) fn apply_camera_common(
    input: &CameraInput,
    resolution: &mut Vec2,
    position_x: &mut KeyframedValue<f64>,
    position_y: &mut KeyframedValue<f64>,
    position_z: &mut KeyframedValue<f64>,
    target: &mut KeyframedValue<Vec3>,
    up: &mut KeyframedValue<Vec3>,
    near_clip: &mut KeyframedValue<f64>,
    near_fade: &mut KeyframedValue<f64>,
    far_fade: &mut KeyframedValue<f64>,
    far_clip: &mut KeyframedValue<f64>,
    roll: &mut KeyframedValue<f64>,
    dof_focus: &mut KeyframedValue<f64>,
    dof_range: &mut KeyframedValue<f64>,
    dof_max_blur: &mut KeyframedValue<f64>,
) {
    if let Some(value) = input.resolution {
        *resolution = Vec2::new(value[0], value[1]);
    }
    for kf in &input.position {
        position_x.add(kf.time, kf.value[0]);
        position_y.add(kf.time, kf.value[1]);
        position_z.add(kf.time, kf.value[2]);
    }
    for kf in &input.target {
        target.add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
    }
    for kf in &input.up {
        up.add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
    }
    for kf in &input.near_clip {
        near_clip.add(kf.time, kf.value);
    }
    for kf in &input.near_fade {
        near_fade.add(kf.time, kf.value);
    }
    for kf in &input.far_fade {
        far_fade.add(kf.time, kf.value);
    }
    for kf in &input.far_clip {
        far_clip.add(kf.time, kf.value);
    }
    for kf in &input.roll {
        roll.add(kf.time, kf.value);
    }
    for kf in &input.dof_focus {
        dof_focus.add(kf.time, kf.value);
    }
    for kf in &input.dof_range {
        dof_range.add(kf.time, kf.value);
    }
    for kf in &input.dof_max_blur {
        dof_max_blur.add(kf.time, kf.value);
    }
}
