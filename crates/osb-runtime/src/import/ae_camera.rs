//! After Effects camera evaluation: headless camera frames, zoom, point of
//! interest, orientation and 3D view/projection basis.

use crate::after_effects::{AeItem, AeLayer, AeLayerType};
use crate::math::{Matrix4, Vec2, Vec3, Vec4};

use super::ae_projection::{eval, eval_3d, DEFAULT_ZOOM, SCREEN_CENTER};

const SCREEN_W: f64 = 640.0;
const SCREEN_H: f64 = 480.0;
use super::AeProjectionMode;

fn field_scale(comp: &AeItem) -> f64 {
    if comp.width == 0 || comp.height == 0 {
        1.0
    } else {
        SCREEN_H / f64::from(comp.height)
    }
}

fn offset_x(comp: &AeItem, scale: f64) -> f64 {
    (f64::from(comp.width) * scale - SCREEN_W) / 2.0
}
pub(super) fn camera_layer(comp: &AeItem) -> Option<&AeLayer> {
    comp.layers
        .iter()
        .find(|candidate| {
            candidate.layer_type == AeLayerType::Camera
                && candidate.camera.is_some()
                && candidate.visible
                && !candidate.ignore
        })
        .or_else(|| {
            comp.layers.iter().find(|candidate| {
                candidate.layer_type == AeLayerType::Camera && candidate.camera.is_some()
            })
        })
}

fn map_component(value: &serde_json::Value, index: usize) -> Option<f64> {
    let items = value.as_array()?;
    items
        .get(index)
        .and_then(serde_json::Value::as_f64)
        .or_else(|| {
            items
                .first()
                .and_then(|first| first.as_array())
                .and_then(|inner| inner.get(index))
                .and_then(serde_json::Value::as_f64)
        })
}

fn json_vec3(value: Option<&serde_json::Value>, default: [f64; 3]) -> [f64; 3] {
    let Some(value) = value else {
        return default;
    };
    [
        map_component(value, 0).unwrap_or(default[0]),
        map_component(value, 1).unwrap_or(default[1]),
        map_component(value, 2).unwrap_or(default[2]),
    ]
}

fn comp_to_screen(comp: &AeItem, values: [f64; 3]) -> Vec3 {
    let scale = field_scale(comp);
    Vec3::new(
        values[0] * scale - offset_x(comp, scale),
        values[1] * scale,
        values[2] * scale,
    )
}

fn rotate_about_axis(value: Vec3, axis: Vec3, angle: f64) -> Vec3 {
    let (sin, cos) = angle.sin_cos();
    let cross = axis.cross(value);
    let dot = axis.dot(value);
    Vec3::new(
        value.x * cos + cross.x * sin + axis.x * dot * (1.0 - cos),
        value.y * cos + cross.y * sin + axis.y * dot * (1.0 - cos),
        value.z * cos + cross.z * sin + axis.z * dot * (1.0 - cos),
    )
}

#[derive(Debug, Clone, Copy)]
pub(super) struct CameraFrame {
    pub mode: AeProjectionMode,
    pub eye: Vec3,
    pub right: Vec3,
    pub up: Vec3,
    pub forward: Vec3,
    pub focal: f64,
    pub ortho_scale: f64,
    pub reference: f64,
    pub depth_fade: bool,
}

impl CameraFrame {
    pub fn project(&self, point: Vec3) -> Option<(Vec2, f64)> {
        let rel = point - self.eye;
        let x = rel.dot(self.right);
        let y = rel.dot(self.up);
        let depth = rel.dot(self.forward);
        match self.mode {
            AeProjectionMode::Orthographic => Some((
                Vec2::new(
                    SCREEN_CENTER.x + x * self.ortho_scale,
                    SCREEN_CENTER.y + y * self.ortho_scale,
                ),
                depth,
            )),
            _ => {
                if depth <= 1e-6 || !depth.is_finite() {
                    return None;
                }
                Some((
                    Vec2::new(
                        SCREEN_CENTER.x + x * self.focal / depth,
                        SCREEN_CENTER.y + y * self.focal / depth,
                    ),
                    depth,
                ))
            }
        }
    }

    pub fn depth_fade(&self, depth: f64) -> f64 {
        if depth <= 1e-6 {
            return 0.0;
        }
        if !self.depth_fade {
            return 1.0;
        }
        let near = (self.reference * 0.02).max(1e-3);
        let t = (depth / near).clamp(0.0, 1.0);
        t * t * (3.0 - 2.0 * t)
    }
}

pub(super) fn camera_frame(
    comp: &AeItem,
    time: f64,
    mode: AeProjectionMode,
    depth_fade: bool,
) -> CameraFrame {
    let scale = field_scale(comp);
    let default_distance = DEFAULT_ZOOM * scale;
    let camera = camera_layer(comp);
    let props = camera.and_then(|layer| layer.camera.as_ref());

    let channel_position = camera.and_then(|layer| {
        let has_channel = layer
            .channels
            .iter()
            .any(|channel| channel.property == "position");
        has_channel.then(|| {
            Vec3::new(
                eval(layer, "position", "x", time, SCREEN_CENTER.x),
                eval(layer, "position", "y", time, SCREEN_CENTER.y),
                eval_3d(layer, "position", "z", time, 0.0),
            )
        })
    });
    let json_position = props.and_then(|camera| {
        camera
            .position
            .as_ref()
            .map(|value| comp_to_screen(comp, json_vec3(Some(value), [0.0, 0.0, 0.0])))
    });
    let channel_poi = camera.and_then(|layer| {
        let has_channel = layer.channels.iter().any(|channel| {
            matches!(
                channel.property.as_str(),
                "pointOfInterest" | "point_of_interest"
            )
        });
        has_channel.then(|| {
            Vec3::new(
                eval(layer, "pointOfInterest", "x", time, SCREEN_CENTER.x),
                eval(layer, "pointOfInterest", "y", time, SCREEN_CENTER.y),
                eval_3d(layer, "pointOfInterest", "z", time, 0.0),
            )
        })
    });
    let json_poi = props.and_then(|camera| {
        camera
            .point_of_interest
            .as_ref()
            .map(|value| comp_to_screen(comp, json_vec3(Some(value), [0.0, 0.0, 0.0])))
    });
    let poi = channel_poi
        .or(json_poi)
        .unwrap_or(Vec3::new(SCREEN_CENTER.x, SCREEN_CENTER.y, 0.0));
    let zoom = camera
        .and_then(|layer| {
            ["zoom", "cameraZoom"].iter().find_map(|property| {
                layer
                    .channels
                    .iter()
                    .any(|channel| channel.property == *property)
                    .then(|| eval(layer, property, "", time, DEFAULT_ZOOM))
            })
        })
        .or_else(|| props.and_then(|camera| camera.zoom))
        .filter(|zoom| zoom.is_finite() && *zoom > 0.0)
        .unwrap_or(DEFAULT_ZOOM);
    let channel_orientation = camera.and_then(|layer| {
        let has_channel = layer
            .channels
            .iter()
            .any(|channel| channel.property == "orientation");
        has_channel.then(|| {
            Vec3::new(
                eval(layer, "orientation", "x", time, 0.0),
                eval(layer, "orientation", "y", time, 0.0),
                eval(layer, "orientation", "z", time, 0.0),
            )
        })
    });
    let json_orientation = props.and_then(|camera| {
        camera.orientation.as_ref().map(|value| {
            let degrees = json_vec3(Some(value), [0.0, 0.0, 0.0]);
            Vec3::new(
                degrees[0].to_radians(),
                degrees[1].to_radians(),
                degrees[2].to_radians(),
            )
        })
    });
    let orientation = channel_orientation
        .or(json_orientation)
        .unwrap_or(Vec3::ZERO);

    let eye = channel_position
        .or(json_position)
        .unwrap_or_else(|| Vec3::new(poi.x, poi.y, poi.z - default_distance));
    let has_explicit_poi = channel_poi.is_some() || json_poi.is_some();
    let orientation_matrix = Matrix4::from_euler_xyz(orientation.x, orientation.y, orientation.z);
    let (forward, up) = if has_explicit_poi {
        let raw = poi - eye;
        let forward = if raw.length() < 1e-9 {
            Vec3::new(0.0, 0.0, 1.0)
        } else {
            raw.normalized()
        };
        let mut right = Vec3::new(0.0, 1.0, 0.0).cross(forward);
        if right.length() < 1e-9 {
            right = Vec3::new(1.0, 0.0, 0.0);
        }
        let right = right.normalized();
        let up = forward.cross(right).normalized();
        (forward, up)
    } else {
        let rotated = orientation_matrix.transform_vec4(Vec4::new(0.0, 0.0, 1.0, 0.0));
        let forward = Vec3::new(rotated.x, rotated.y, rotated.z).normalized();
        let rotated_up = orientation_matrix.transform_vec4(Vec4::new(0.0, 1.0, 0.0, 0.0));
        let up = Vec3::new(rotated_up.x, rotated_up.y, rotated_up.z).normalized();
        (forward, up)
    };
    let mut right = up.cross(forward).normalized();
    if right.length() < 1e-9 {
        right = Vec3::new(1.0, 0.0, 0.0);
    }
    let mut up = forward.cross(right).normalized();
    if has_explicit_poi && orientation.z.abs() > 1e-9 {
        let rolled_right = rotate_about_axis(right, forward, orientation.z);
        let rolled_up = rotate_about_axis(up, forward, orientation.z);
        right = rolled_right;
        up = rolled_up;
    }
    let focal = zoom * scale;
    let reference = default_distance;
    CameraFrame {
        mode,
        eye,
        right,
        up,
        forward,
        focal,
        ortho_scale: focal / reference,
        reference,
        depth_fade,
    }
}
