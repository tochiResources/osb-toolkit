use crate::animations::{Interpolate, KeyframedValue};
use crate::common::transform::TransformTimeline3d;
use crate::math::{Color4, MathHelper, Matrix4, Quaternion, Vec2, Vec3, Vec4};

use super::node::Object3d;

/// Whether a one-component camera channel carries an animated command at `time`.
fn channel_active<T: Copy + Interpolate>(channel: &KeyframedValue<T>, time: Option<f64>) -> bool {
    if channel.len() < 2 {
        return false;
    }
    match (
        channel.keyframes().first(),
        channel.keyframes().last(),
        time,
    ) {
        (Some(first), Some(last), Some(time)) => time >= first.time && time <= last.time,
        (Some(_), Some(_), None) => true,
        _ => false,
    }
}

/// Whether a two-or-three-component camera channel is active at `time`.
fn vector_channel_active<T: Copy + Interpolate>(
    channel: &KeyframedValue<T>,
    time: Option<f64>,
) -> bool {
    channel_active(channel, time)
}

/// Whether a camera node timeline overlaps `time`.
fn timeline_active(timeline: &Option<TransformTimeline3d>, time: Option<f64>) -> bool {
    timeline.as_ref().is_some_and(|timeline| {
        timeline
            .time_range()
            .is_some_and(|(start, end)| match time {
                Some(time) => time >= start && time <= end,
                None => true,
            })
    })
}

/// The camera node's transform at `time`: applies the timeline translation and
/// rotation to the camera position/target.
fn apply_camera_node(
    time: f64,
    position: Vec3,
    target: Vec3,
    timeline: &Option<TransformTimeline3d>,
) -> (Vec3, Vec3) {
    let Some(timeline) = timeline else {
        return (position, target);
    };
    let offset = timeline.position_at(time);
    let position = position + offset;
    let relative = target + offset - position;
    let rotation = timeline.rotation_at(time);
    let quaternion = timeline
        .rotation_quaternion_at(time)
        .unwrap_or_else(|| Quaternion::from_euler_angles(rotation.x, rotation.y, rotation.z));
    let rotated = quaternion
        .to_matrix()
        .transform_vec4(Vec4::new(relative.x, relative.y, relative.z, 0.0));
    let target = position + Vec3::new(rotated.x, rotated.y, rotated.z);
    (position, target)
}

/// A perspective camera node with keyframed position, target, up, field of view
/// and clip planes plus node-level animation, timeline and children.
#[derive(Debug, Clone)]
pub struct PerspectiveCamera {
    /// A label for debugging.
    pub name: String,
    /// The camera's explicit selection index (largest active index wins).
    pub index: Option<i64>,
    pub resolution: Vec2,
    pub position_x: KeyframedValue<f64>,
    pub position_y: KeyframedValue<f64>,
    pub position_z: KeyframedValue<f64>,
    pub target_position: KeyframedValue<Vec3>,
    pub up: KeyframedValue<Vec3>,
    pub near_clip: KeyframedValue<f64>,
    pub near_fade: KeyframedValue<f64>,
    pub far_fade: KeyframedValue<f64>,
    pub far_clip: KeyframedValue<f64>,
    pub horizontal_fov: KeyframedValue<f64>,
    pub vertical_fov: KeyframedValue<f64>,
    /// Camera roll about its view direction, in radians.
    pub roll: KeyframedValue<f64>,
    /// Depth-of-field focus distance in world units (projected `w`). Empty keeps
    /// the sprite sharp.
    pub dof_focus: KeyframedValue<f64>,
    /// Half-width of the sharp band around the focus distance, in world units.
    /// Empty or non-positive disables DOF.
    pub dof_range: KeyframedValue<f64>,
    /// Blur radius in pixels at the edge of the DOF falloff.
    pub dof_max_blur: KeyframedValue<f64>,
    /// Node-local scale keyframes.
    pub scale: KeyframedValue<Vec3>,
    /// Node-local depth offset keyframes.
    pub z_depth: KeyframedValue<f64>,
    /// Node-local tint keyframes.
    pub color: KeyframedValue<Color4>,
    /// Node-local opacity keyframes.
    pub opacity: KeyframedValue<f64>,
    /// The camera node's per-field transform timeline.
    pub timeline: Option<TransformTimeline3d>,
    /// Child nodes attached to the camera node.
    pub children: Vec<Box<dyn Object3d>>,
}

impl Default for PerspectiveCamera {
    fn default() -> Self {
        PerspectiveCamera {
            name: String::new(),
            index: None,
            resolution: Vec2::new(1366.0, 768.0),
            position_x: KeyframedValue::new(),
            position_y: KeyframedValue::new(),
            position_z: KeyframedValue::new(),
            target_position: KeyframedValue::new(),
            up: KeyframedValue::new(),
            near_clip: KeyframedValue::new(),
            near_fade: KeyframedValue::new(),
            far_fade: KeyframedValue::new(),
            far_clip: KeyframedValue::new(),
            horizontal_fov: KeyframedValue::new(),
            vertical_fov: KeyframedValue::new(),
            roll: KeyframedValue::new(),
            dof_focus: KeyframedValue::new(),
            dof_range: KeyframedValue::new(),
            dof_max_blur: KeyframedValue::new(),
            scale: KeyframedValue::new(),
            z_depth: KeyframedValue::new(),
            color: KeyframedValue::new(),
            opacity: KeyframedValue::new(),
            timeline: None,
            children: Vec::new(),
        }
    }
}

impl PerspectiveCamera {
    /// Whether the camera has active commands overlapping `time`.
    pub fn has_active_commands_at(&self, time: Option<f64>) -> bool {
        channel_active(&self.position_x, time)
            || channel_active(&self.position_y, time)
            || channel_active(&self.position_z, time)
            || vector_channel_active(&self.target_position, time)
            || vector_channel_active(&self.up, time)
            || channel_active(&self.near_clip, time)
            || channel_active(&self.near_fade, time)
            || channel_active(&self.far_fade, time)
            || channel_active(&self.far_clip, time)
            || channel_active(&self.horizontal_fov, time)
            || channel_active(&self.vertical_fov, time)
            || channel_active(&self.roll, time)
            || channel_active(&self.dof_focus, time)
            || channel_active(&self.dof_range, time)
            || channel_active(&self.dof_max_blur, time)
            || vector_channel_active(&self.scale, time)
            || channel_active(&self.z_depth, time)
            || vector_channel_active(&self.color, time)
            || channel_active(&self.opacity, time)
            || timeline_active(&self.timeline, time)
            || self
                .children
                .iter()
                .any(|child| child_time_active(child.as_ref(), time))
    }
}

fn child_time_active(object: &dyn Object3d, time: Option<f64>) -> bool {
    // A child is active when its local transform contributes an animated key.
    let local = object.local_transform_at(time.unwrap_or(0.0));
    let identity = Matrix4::identity();
    local.m != identity.m && time.is_some_and(|_| true)
}

/// The sampled state of a camera at one time.
#[derive(Debug, Clone, Copy)]
pub struct CameraState {
    pub view_projection: Matrix4,
    pub aspect_ratio: f64,
    pub focus_distance: f64,
    pub resolution_scale: f64,
    pub near_clip: f64,
    pub near_fade: f64,
    pub far_fade: f64,
    pub far_clip: f64,
    pub dof_focus: f64,
    pub dof_range: f64,
    pub dof_max_blur: f64,
}

/// The depth-of-field contribution for a sprite at a given camera distance.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct DofSample {
    /// Opacity multiplier in `0..=1`.
    pub opacity: f64,
    /// Approximate blur radius in pixels.
    pub blur_px: f64,
}

/// A sampled 3D camera.
pub trait Camera: Send + Sync {
    /// Samples the camera at `time`.
    fn state_at(&self, time: f64) -> CameraState;
}

impl Camera for PerspectiveCamera {
    fn state_at(&self, time: f64) -> CameraState {
        PerspectiveCamera::state_at(self, time)
    }
}

impl Camera for OrthographicCamera {
    fn state_at(&self, time: f64) -> CameraState {
        OrthographicCamera::state_at(self, time)
    }
}

/// A scene camera: perspective or orthographic.
#[derive(Debug, Clone)]
pub enum Camera3d {
    /// A perspective camera.
    Perspective(PerspectiveCamera),
    /// An orthographic/axonometric camera.
    Orthographic(OrthographicCamera),
}

impl Default for Camera3d {
    fn default() -> Self {
        Camera3d::Perspective(PerspectiveCamera::default())
    }
}

impl From<PerspectiveCamera> for Camera3d {
    fn from(camera: PerspectiveCamera) -> Self {
        Camera3d::Perspective(camera)
    }
}

impl From<OrthographicCamera> for Camera3d {
    fn from(camera: OrthographicCamera) -> Self {
        Camera3d::Orthographic(camera)
    }
}

impl Camera for Camera3d {
    fn state_at(&self, time: f64) -> CameraState {
        match self {
            Camera3d::Perspective(camera) => camera.state_at(time),
            Camera3d::Orthographic(camera) => camera.state_at(time),
        }
    }
}

impl Camera3d {
    /// Whether the selected camera has active commands overlapping `time`.
    pub fn has_active_commands_at(&self, time: Option<f64>) -> bool {
        match self {
            Camera3d::Perspective(camera) => camera.has_active_commands_at(time),
            Camera3d::Orthographic(camera) => camera.has_active_commands_at(time),
        }
    }
}

impl PerspectiveCamera {
    pub fn aspect_ratio(&self) -> f64 {
        self.resolution.x / self.resolution.y
    }

    pub fn resolution_scale(&self) -> f64 {
        crate::storyboarding3d::STORYBOARD_SIZE.1 / self.resolution.y
    }

    /// Camera distance that yields a horizontal field of view of `fov` degrees.
    pub fn distance_for_horizontal_fov(&self, fov: f64) -> f64 {
        self.resolution.x * 0.5 / MathHelper::degrees_to_radians(fov * 0.5).tan()
    }

    /// Camera distance that yields a vertical field of view of `fov` degrees.
    pub fn distance_for_vertical_fov(&self, fov: f64) -> f64 {
        self.resolution.y * 0.5 / MathHelper::degrees_to_radians(fov * 0.5).tan()
    }

    /// Horizontal field of view in degrees for a focal length and sensor width.
    pub fn horizontal_fov_from_focal_length(&self, focal_length: f64, sensor_width: f64) -> f64 {
        (sensor_width / (2.0 * focal_length)).atan().to_degrees() * 2.0
    }

    /// Samples the camera at `time` into a [`CameraState`].
    pub fn state_at(&self, time: f64) -> CameraState {
        let aspect = self.aspect_ratio();
        let base_position = Vec3::new(
            self.position_x.value_at(time).unwrap_or(0.0),
            self.position_y.value_at(time).unwrap_or(0.0),
            self.position_z.value_at(time).unwrap_or(0.0),
        );
        let base_target = self.target_position.value_at(time).unwrap_or(Vec3::ZERO);
        let (camera_position, target_position) =
            apply_camera_node(time, base_position, base_target, &self.timeline);
        let up = self
            .up
            .value_at(time)
            .unwrap_or(Vec3::new(0.0, 1.0, 0.0))
            .normalized();

        let fov_y = if !self.horizontal_fov.is_empty() {
            let fov_x =
                MathHelper::degrees_to_radians(self.horizontal_fov.value_at(time).unwrap_or(0.0));
            2.0 * (fov_x * 0.5).tan().atan2(aspect)
        } else if !self.vertical_fov.is_empty() {
            MathHelper::degrees_to_radians(self.vertical_fov.value_at(time).unwrap_or(0.0))
        } else {
            let distance = (camera_position - target_position).length().max(0.0001);
            2.0 * (self.resolution.y * 0.5 / distance).atan()
        };

        let focus_distance = self.resolution.y * 0.5 / (fov_y * 0.5).tan();
        let near_clip = if !self.near_clip.is_empty() {
            self.near_clip.value_at(time).unwrap_or(0.0)
        } else {
            (focus_distance * 0.5).min(1.0)
        };
        let far_clip = if !self.far_clip.is_empty() {
            self.far_clip.value_at(time).unwrap_or(0.0)
        } else {
            focus_distance * 1.5
        };
        let near_fade = if !self.near_fade.is_empty() {
            self.near_fade.value_at(time).unwrap_or(near_clip)
        } else {
            near_clip
        };
        let far_fade = if !self.far_fade.is_empty() {
            self.far_fade.value_at(time).unwrap_or(far_clip)
        } else {
            far_clip
        };

        let view = Matrix4::look_at(camera_position, target_position, up);
        // Roll rotates the camera about its view axis (camera space), so it is
        // applied after `look_at` (`roll.mul(view)` in the column convention).
        let roll = self.roll.value_at(time).unwrap_or(0.0);
        let view = if roll == 0.0 {
            view
        } else {
            Matrix4::rotation_z(roll).mul(&view)
        };
        let projection = Matrix4::perspective(fov_y, aspect, near_clip, far_clip);
        CameraState {
            // `X.mul(Y)` applies `Y` first (column convention), so the OpenTK
            // `view * projection` is `projection.mul(view)` here.
            view_projection: projection.mul(&view),
            aspect_ratio: aspect,
            focus_distance,
            resolution_scale: self.resolution_scale(),
            near_clip,
            near_fade,
            far_fade,
            far_clip,
            dof_focus: self.dof_focus.value_at(time).unwrap_or(focus_distance),
            dof_range: self.dof_range.value_at(time).unwrap_or(0.0),
            dof_max_blur: self.dof_max_blur.value_at(time).unwrap_or(0.0),
        }
    }
}

/// An orthographic (axonometric) camera node: keyframed position/target/up plus
/// a keyframed view height in world units, node animation, timeline and children.
#[derive(Debug, Clone)]
pub struct OrthographicCamera {
    /// A label for debugging.
    pub name: String,
    /// The camera's explicit selection index (largest active index wins).
    pub index: Option<i64>,
    pub resolution: Vec2,
    pub position_x: KeyframedValue<f64>,
    pub position_y: KeyframedValue<f64>,
    pub position_z: KeyframedValue<f64>,
    pub target_position: KeyframedValue<Vec3>,
    pub up: KeyframedValue<Vec3>,
    /// The vertical extent of the view in world units.
    pub view_height: KeyframedValue<f64>,
    pub near_clip: KeyframedValue<f64>,
    pub far_clip: KeyframedValue<f64>,
    /// Camera roll about its view direction, in radians.
    pub roll: KeyframedValue<f64>,
    pub dof_focus: KeyframedValue<f64>,
    pub dof_range: KeyframedValue<f64>,
    pub dof_max_blur: KeyframedValue<f64>,
    /// Node-local scale keyframes.
    pub scale: KeyframedValue<Vec3>,
    /// Node-local depth offset keyframes.
    pub z_depth: KeyframedValue<f64>,
    /// Node-local tint keyframes.
    pub color: KeyframedValue<Color4>,
    /// Node-local opacity keyframes.
    pub opacity: KeyframedValue<f64>,
    /// The camera node's per-field transform timeline.
    pub timeline: Option<TransformTimeline3d>,
    /// Child nodes attached to the camera node.
    pub children: Vec<Box<dyn Object3d>>,
}

impl Default for OrthographicCamera {
    fn default() -> Self {
        OrthographicCamera {
            name: String::new(),
            index: None,
            resolution: Vec2::new(1366.0, 768.0),
            position_x: KeyframedValue::new(),
            position_y: KeyframedValue::new(),
            position_z: KeyframedValue::new(),
            target_position: KeyframedValue::new(),
            up: KeyframedValue::new(),
            view_height: KeyframedValue::new(),
            near_clip: KeyframedValue::new(),
            far_clip: KeyframedValue::new(),
            roll: KeyframedValue::new(),
            dof_focus: KeyframedValue::new(),
            dof_range: KeyframedValue::new(),
            dof_max_blur: KeyframedValue::new(),
            scale: KeyframedValue::new(),
            z_depth: KeyframedValue::new(),
            color: KeyframedValue::new(),
            opacity: KeyframedValue::new(),
            timeline: None,
            children: Vec::new(),
        }
    }
}

impl OrthographicCamera {
    /// Whether the camera has active commands overlapping `time`.
    pub fn has_active_commands_at(&self, time: Option<f64>) -> bool {
        channel_active(&self.position_x, time)
            || channel_active(&self.position_y, time)
            || channel_active(&self.position_z, time)
            || vector_channel_active(&self.target_position, time)
            || vector_channel_active(&self.up, time)
            || channel_active(&self.view_height, time)
            || channel_active(&self.near_clip, time)
            || channel_active(&self.far_clip, time)
            || channel_active(&self.roll, time)
            || channel_active(&self.dof_focus, time)
            || channel_active(&self.dof_range, time)
            || channel_active(&self.dof_max_blur, time)
            || vector_channel_active(&self.scale, time)
            || channel_active(&self.z_depth, time)
            || vector_channel_active(&self.color, time)
            || channel_active(&self.opacity, time)
            || timeline_active(&self.timeline, time)
            || self
                .children
                .iter()
                .any(|child| child_time_active(child.as_ref(), time))
    }
}

impl OrthographicCamera {
    pub fn resolution_scale(&self) -> f64 {
        crate::storyboarding3d::STORYBOARD_SIZE.1 / self.resolution.y
    }

    /// Camera distance that yields a horizontal field of view of `fov` degrees.
    pub fn distance_for_horizontal_fov(&self, fov: f64) -> f64 {
        self.resolution.x * 0.5 / MathHelper::degrees_to_radians(fov * 0.5).tan()
    }

    /// Camera distance that yields a vertical field of view of `fov` degrees.
    pub fn distance_for_vertical_fov(&self, fov: f64) -> f64 {
        self.resolution.y * 0.5 / MathHelper::degrees_to_radians(fov * 0.5).tan()
    }

    pub fn state_at(&self, time: f64) -> CameraState {
        let aspect = self.resolution.x / self.resolution.y;
        let view_height = self.view_height.value_at(time).unwrap_or(self.resolution.y);
        let half_h = view_height * 0.5;
        let half_w = half_h * aspect;
        let base_position = Vec3::new(
            self.position_x.value_at(time).unwrap_or(0.0),
            self.position_y.value_at(time).unwrap_or(0.0),
            self.position_z.value_at(time).unwrap_or(0.0),
        );
        let base_target = self.target_position.value_at(time).unwrap_or(Vec3::ZERO);
        let (camera_position, target_position) =
            apply_camera_node(time, base_position, base_target, &self.timeline);
        let up = self
            .up
            .value_at(time)
            .unwrap_or(Vec3::new(0.0, 1.0, 0.0))
            .normalized();
        let near = self.near_clip.value_at(time).unwrap_or(-1000.0);
        let far = self.far_clip.value_at(time).unwrap_or(1000.0);

        let view = Matrix4::look_at(camera_position, target_position, up);
        let roll = self.roll.value_at(time).unwrap_or(0.0);
        let view = if roll == 0.0 {
            view
        } else {
            Matrix4::rotation_z(roll).mul(&view)
        };
        let projection = Matrix4::orthographic(-half_w, half_w, -half_h, half_h, near, far);
        CameraState {
            view_projection: projection.mul(&view),
            aspect_ratio: aspect,
            // Screen px per world unit for the sprite scale at `w = 1`.
            focus_distance: self.resolution.y / view_height.max(1e-6),
            resolution_scale: self.resolution_scale(),
            near_clip: near,
            near_fade: near,
            far_fade: far,
            far_clip: far,
            dof_focus: self.dof_focus.value_at(time).unwrap_or(0.0),
            dof_range: self.dof_range.value_at(time).unwrap_or(0.0),
            dof_max_blur: self.dof_max_blur.value_at(time).unwrap_or(0.0),
        }
    }
}

impl CameraState {
    /// Projects `point` through `transform` to screenspace: returns
    /// `(x, y, depth, w)`.
    pub fn to_screen(&self, transform: &Matrix4, point: Vec3) -> Vec4 {
        self.clip_to_screen(transform.transform_vec4(Vec4::new(point.x, point.y, point.z, 1.0)))
    }

    /// Alias for [`CameraState::to_screen`] matching the reference
    /// `To2dScreenSpace` helper.
    pub fn to_screen_space(&self, transform: &Matrix4, point: Vec3) -> Vec4 {
        self.to_screen(transform, point)
    }

    /// Converts a normalized device `z` depth into a linear view-space distance.
    pub fn linearize_z(&self, z: f64) -> f64 {
        (2.0 * self.near_clip)
            / (self.far_clip + self.near_clip - z * (self.far_clip - self.near_clip))
    }

    /// Converts a clip-space point (the result of `wvp * (point, 1)`) to
    /// screenspace. Used by the mesh primitives after near-plane clipping.
    pub fn clip_to_screen(&self, transformed: Vec4) -> Vec4 {
        let storyboard = Vec2::new(
            crate::storyboarding3d::STORYBOARD_SIZE.0,
            crate::storyboarding3d::STORYBOARD_SIZE.1,
        );
        let scale = Vec2::new(storyboard.y * self.aspect_ratio, storyboard.y);
        let offset = (scale.x - storyboard.x) * 0.5;

        let w_abs = transformed.w.abs().max(f64::EPSILON);
        let ndc = Vec2::new(transformed.x / w_abs, transformed.y / w_abs);
        let screen = Vec2::new((ndc.x + 1.0) * 0.5 * scale.x, (ndc.y + 1.0) * 0.5 * scale.y);
        let depth = transformed.z / transformed.w;
        Vec4::new(screen.x - offset, screen.y, depth, transformed.w)
    }

    /// Distance-based fade.
    pub fn opacity_at(&self, distance: f64) -> f64 {
        if distance < self.near_fade {
            ((distance - self.near_clip) / (self.near_fade - self.near_clip)).clamp(0.0, 1.0)
        } else if distance > self.far_fade {
            ((self.far_clip - distance) / (self.far_clip - self.far_fade)).clamp(0.0, 1.0)
        } else {
            1.0
        }
    }

    /// Depth-of-field sample for a sprite at `distance` (world units, the
    /// projected `w`): sharp inside `focus +/- range`, then an opacity falloff and
    /// a blur radius that both grow to their maximum at `distance` one `range`
    /// beyond the band. Disabled (`range <= 0`) keeps the sprite sharp.
    pub fn dof_at(&self, distance: f64) -> DofSample {
        if self.dof_range <= 0.0 {
            return DofSample {
                opacity: 1.0,
                blur_px: 0.0,
            };
        }
        let t = ((distance - self.dof_focus).abs() / self.dof_range).clamp(0.0, 1.0);
        DofSample {
            opacity: 1.0 - t,
            blur_px: self.dof_max_blur * t,
        }
    }
}

#[cfg(test)]
mod tests {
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
}
