//! True 3D camera/layer projection for After Effects baking: perspective,
//! orthographic and flat-2D modes, camera parsing, 3D transform evaluation,
//! projected sprite channels and perspective-correct texture warping.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::after_effects::{AeItem, AeLayer, AeLayerType};
use crate::math::{Matrix4, Vec2, Vec3, Vec4};

use super::ae_bake::AeBakeReport;
use super::after_effects::AeStoryboardOptions;

pub(super) use super::ae_camera::{camera_frame, camera_layer, CameraFrame};
pub(super) use super::ae_warp::{project_quad, quad_bounds, warp_quad_into};

/// How 3D layers and cameras are projected into storyboard sprites.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum AeProjectionMode {
    /// Use perspective 3D projection when a camera or 3D layer is present,
    /// otherwise keep the flat 2D transform (default).
    #[default]
    Auto,
    /// Ignore 3D transforms and use the legacy flat 2D projection.
    Flat2d,
    /// Project 3D layers and cameras orthographically (no perspective divide).
    Orthographic,
    /// Project 3D layers and cameras with a pinhole perspective camera.
    Perspective,
}

pub(super) const SCREEN_CENTER: Vec2 = Vec2 { x: 320.0, y: 240.0 };
pub(super) const DEFAULT_ZOOM: f64 = 2_666.666_666_666_666_5;

fn dense_channel_keys(layer: &AeLayer, keys: &mut Vec<f64>) {
    for channel in &layer.channels {
        if !is_transform_property(&channel.property) && !is_3d_property(&channel.property) {
            continue;
        }
        if channel.keyframes.len() > 1 {
            keys.extend(channel.keyframes.iter().map(|key| key.time));
        } else if let Some(time) = channel.keyframes.first().map(|key| key.time) {
            keys.push(time);
        }
    }
}

fn is_transform_property(property: &str) -> bool {
    matches!(
        property,
        "position" | "anchorPoint" | "scale" | "rotation" | "opacity" | "orientation"
    )
}

fn is_3d_property(property: &str) -> bool {
    matches!(
        property,
        "pointOfInterest" | "point_of_interest" | "zoom" | "cameraZoom" | "orientation"
    ) || property.starts_with("primitiveRotation")
}

fn channel<'a>(
    layer: &'a AeLayer,
    property: &str,
    axis: &str,
) -> Option<&'a [crate::after_effects::AeKeyframe]> {
    layer
        .channels
        .iter()
        .find(|channel| channel.property == property && channel.axis == axis)
        .map(|channel| channel.keyframes.as_slice())
}

pub(super) fn eval(layer: &AeLayer, property: &str, axis: &str, time: f64, default: f64) -> f64 {
    channel(layer, property, axis)
        .and_then(|keys| crate::after_effects::sample_channel_keyframes(keys, time))
        .map_or(default, |(value, _)| value)
}

fn eval_rotation_x(layer: &AeLayer, time: f64) -> f64 {
    eval(layer, "rotation", "x", time, 0.0)
}

fn eval_rotation_y(layer: &AeLayer, time: f64) -> f64 {
    eval(layer, "rotation", "y", time, 0.0)
}

fn eval_rotation_z(layer: &AeLayer, time: f64) -> f64 {
    let empty = eval(layer, "rotation", "", time, f64::NAN);
    if empty.is_finite() {
        empty
    } else {
        eval(layer, "rotation", "z", time, 0.0)
    }
}

pub(super) fn eval_3d(layer: &AeLayer, property: &str, axis: &str, time: f64, default: f64) -> f64 {
    let mut value = eval(layer, property, axis, time, f64::NAN);
    if !value.is_finite() && axis == "z" {
        let suffix = match property {
            "position" => Some("position_z"),
            "anchorPoint" => Some("anchorPoint_z"),
            "scale" => Some("scale_z"),
            _ => None,
        };
        if let Some(alias) = suffix {
            value = eval(layer, alias, "", time, f64::NAN);
        }
    }
    if value.is_finite() {
        value
    } else {
        default
    }
}

pub(super) fn layer_is_3d(layer: &AeLayer) -> bool {
    if layer.three_d || layer.primitive.is_some() {
        return true;
    }
    layer
        .channels
        .iter()
        .any(|channel| match channel.property.as_str() {
            "position" | "scale" | "anchorPoint" => channel.axis == "z",
            "rotation" => matches!(channel.axis.as_str(), "x" | "y" | "z"),
            "orientation" | "primitiveRotationX" | "primitiveRotationY" | "primitiveRotationZ" => {
                true
            }
            _ => false,
        })
}

fn chain_has_3d(comp: &AeItem, layer: &AeLayer) -> bool {
    let mut seen = vec![layer.id];
    if layer_is_3d(layer) {
        return true;
    }
    let mut current = layer.parent_id;
    while let Some(id) = current {
        if seen.contains(&id) {
            break;
        }
        seen.push(id);
        let Some(parent) = comp
            .layers
            .iter()
            .find(|candidate| candidate.id == id || candidate.ae_layer_id == Some(i64::from(id)))
        else {
            break;
        };
        if layer_is_3d(parent) {
            return true;
        }
        current = parent.parent_id;
    }
    false
}

/// The effective projection mode for one layer (`None` means legacy flat 2D).
pub(super) fn effective_mode(
    comp: &AeItem,
    layer: &AeLayer,
    options: &AeStoryboardOptions,
) -> Option<AeProjectionMode> {
    match options.projection {
        AeProjectionMode::Flat2d => None,
        AeProjectionMode::Orthographic => Some(AeProjectionMode::Orthographic),
        AeProjectionMode::Perspective => Some(AeProjectionMode::Perspective),
        AeProjectionMode::Auto => {
            if camera_layer(comp).is_some() || chain_has_3d(comp, layer) {
                Some(AeProjectionMode::Perspective)
            } else {
                None
            }
        }
    }
}

fn local_matrix(layer: &AeLayer, time: f64) -> (Matrix4, f64) {
    let position = Vec3::new(
        eval(layer, "position", "x", time, 0.0),
        eval(layer, "position", "y", time, 0.0),
        eval_3d(layer, "position", "z", time, 0.0),
    );
    let anchor = Vec3::new(
        eval(layer, "anchorPoint", "x", time, 0.0),
        eval(layer, "anchorPoint", "y", time, 0.0),
        eval_3d(layer, "anchorPoint", "z", time, 0.0),
    );
    let scale = Vec3::new(
        eval(layer, "scale", "x", time, 1.0),
        eval(layer, "scale", "y", time, 1.0),
        eval_3d(layer, "scale", "z", time, 1.0),
    );
    let rx = eval_rotation_x(layer, time) + eval(layer, "orientation", "x", time, 0.0);
    let ry = eval_rotation_y(layer, time) + eval(layer, "orientation", "y", time, 0.0);
    let rz = eval_rotation_z(layer, time) + eval(layer, "orientation", "z", time, 0.0);
    let rotation = Matrix4::from_euler_xyz(rx, ry, rz);
    let opacity = eval(layer, "opacity", "", time, 1.0);
    let matrix = Matrix4::translation(position)
        .mul(&rotation)
        .mul(&Matrix4::scale(scale))
        .mul(&Matrix4::translation(Vec3::new(
            -anchor.x, -anchor.y, -anchor.z,
        )));
    (matrix, opacity)
}

fn world_transform(
    comp: &AeItem,
    layer: &AeLayer,
    time: f64,
    mut report: Option<&mut AeBakeReport>,
) -> (Matrix4, f64) {
    let mut ancestors: Vec<&AeLayer> = Vec::new();
    let mut seen = vec![layer.id];
    let mut current = layer.parent_id;
    while let Some(id) = current {
        if seen.contains(&id) {
            if let Some(report) = report.as_deref_mut() {
                if let Some(parent) = comp.layers.iter().find(|candidate| {
                    candidate.id == id || candidate.ae_layer_id == Some(i64::from(id))
                }) {
                    report.parent_loops.push(format!(
                        "{}: parenting loop at `{}`",
                        layer.name, parent.name
                    ));
                }
            }
            break;
        }
        let Some(parent) = comp
            .layers
            .iter()
            .find(|candidate| candidate.id == id || candidate.ae_layer_id == Some(i64::from(id)))
        else {
            break;
        };
        seen.push(parent.id);
        ancestors.push(parent);
        current = parent.parent_id;
    }
    let mut world = Matrix4::identity();
    let mut alpha = 1.0;
    for ancestor in ancestors.iter().rev() {
        let (matrix, opacity) = local_matrix(ancestor, time);
        world = world.mul(&matrix);
        alpha *= opacity;
    }
    let (local, opacity) = local_matrix(layer, time);
    world = world.mul(&local);
    alpha *= opacity;
    (world, alpha)
}

#[derive(Debug, Clone, Copy)]
pub(super) struct LayerSample {
    pub world: Matrix4,
    pub camera: CameraFrame,
    pub opacity: f64,
    pub depth: f64,
    pub position: Vec2,
    pub scale: Vec2,
    pub rotation: f64,
    pub valid: bool,
}

pub(super) fn sample_layer(
    comp: &AeItem,
    layer: &AeLayer,
    time: f64,
    mode: AeProjectionMode,
    options: &AeStoryboardOptions,
    report: Option<&mut AeBakeReport>,
) -> LayerSample {
    let (world, opacity) = world_transform(comp, layer, time, report);
    let camera = camera_frame(comp, time, mode, options.projection_depth_fade);
    let origin = world.transform_vec4(Vec4::new(0.0, 0.0, 0.0, 1.0));
    let axis_x = world.transform_vec4(Vec4::new(1.0, 0.0, 0.0, 0.0));
    let axis_y = world.transform_vec4(Vec4::new(0.0, 1.0, 0.0, 0.0));
    let origin = Vec3::new(origin.x, origin.y, origin.z);
    let axis_x = Vec3::new(axis_x.x, axis_x.y, axis_x.z);
    let axis_y = Vec3::new(axis_y.x, axis_y.y, axis_y.z);
    let Some((position, depth)) = camera.project(origin) else {
        return LayerSample {
            world,
            camera,
            opacity: 0.0,
            depth: 0.0,
            position: SCREEN_CENTER,
            scale: Vec2::new(0.0, 0.0),
            rotation: 0.0,
            valid: false,
        };
    };
    let fade = camera.depth_fade(depth);
    let px = camera.project(origin + axis_x).map(|(point, _)| point);
    let py = camera.project(origin + axis_y).map(|(point, _)| point);
    let (ax, ay) = match (px, py) {
        (Some(px), Some(py)) => (
            Vec2::new(px.x - position.x, px.y - position.y),
            Vec2::new(py.x - position.x, py.y - position.y),
        ),
        _ => (Vec2::new(0.0, 0.0), Vec2::new(0.0, 0.0)),
    };
    let sx = (ax.x * ax.x + ax.y * ax.y).sqrt();
    let mut sy = (ay.x * ay.x + ay.y * ay.y).sqrt();
    let det = ax.x * ay.y - ax.y * ay.x;
    if det < 0.0 {
        sy = -sy;
    }
    let rotation = if sx > 1e-9 {
        ax.y.atan2(ax.x)
    } else if sy.abs() > 1e-9 {
        ay.y.atan2(ay.x) - std::f64::consts::FRAC_PI_2
    } else {
        0.0
    };
    let valid =
        sx.is_finite() && sy.is_finite() && position.x.is_finite() && position.y.is_finite();
    LayerSample {
        world,
        camera,
        opacity: (opacity * fade).clamp(0.0, 1.0),
        depth,
        position,
        scale: Vec2::new(if valid { sx } else { 0.0 }, if valid { sy } else { 0.0 }),
        rotation,
        valid,
    }
}

fn key(time: f64, value: f64) -> crate::after_effects::AeKeyframe {
    crate::after_effects::AeKeyframe {
        time,
        value,
        ..crate::after_effects::AeKeyframe::default()
    }
}

fn collect_times(comp: &AeItem, layer: &AeLayer) -> Vec<f64> {
    let mut times = Vec::new();
    dense_channel_keys(layer, &mut times);
    let mut seen = vec![layer.id];
    let mut current = layer.parent_id;
    while let Some(id) = current {
        if seen.contains(&id) {
            break;
        }
        seen.push(id);
        let Some(parent) = comp
            .layers
            .iter()
            .find(|candidate| candidate.id == id || candidate.ae_layer_id == Some(i64::from(id)))
        else {
            break;
        };
        dense_channel_keys(parent, &mut times);
        current = parent.parent_id;
    }
    if let Some(camera) = camera_layer(comp) {
        dense_channel_keys(camera, &mut times);
    }
    times.retain(|time| time.is_finite());
    times.sort_by(f64::total_cmp);
    times.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);
    if times.is_empty() {
        times.push(layer.start_time.min(layer.end_time));
    }
    times
}

/// Project a layer's 3D transform/camera into 2D storyboard channels.
/// Returns `None` when the selected options/context use flat 2D.
pub(super) fn project_layer_3d(
    comp: &AeItem,
    layer: &AeLayer,
    options: &AeStoryboardOptions,
    report: &mut AeBakeReport,
) -> Option<AeLayer> {
    let mode = effective_mode(comp, layer, options)?;
    let times = collect_times(comp, layer);
    let mut position_x = Vec::with_capacity(times.len());
    let mut position_y = Vec::with_capacity(times.len());
    let mut scale_x = Vec::with_capacity(times.len());
    let mut scale_y = Vec::with_capacity(times.len());
    let mut rotation = Vec::with_capacity(times.len());
    let mut opacity = Vec::with_capacity(times.len());
    let mut report_slot = Some(report);
    for &time in &times {
        let sample = sample_layer(comp, layer, time, mode, options, report_slot.take());
        position_x.push(key(
            time,
            if sample.valid {
                sample.position.x
            } else {
                SCREEN_CENTER.x
            },
        ));
        position_y.push(key(
            time,
            if sample.valid {
                sample.position.y
            } else {
                SCREEN_CENTER.y
            },
        ));
        scale_x.push(key(time, sample.scale.x));
        scale_y.push(key(time, sample.scale.y));
        rotation.push(key(time, sample.rotation));
        opacity.push(key(time, sample.opacity));
    }
    let mut projected = layer.clone();
    projected.channels.retain(|channel| {
        !matches!(
            channel.property.as_str(),
            "position" | "anchorPoint" | "scale" | "rotation" | "opacity" | "orientation"
        )
    });
    for (property, axis, keys) in [
        ("position", "x", position_x),
        ("position", "y", position_y),
        ("scale", "x", scale_x),
        ("scale", "y", scale_y),
        ("rotation", "", rotation),
        ("opacity", "", opacity),
    ] {
        projected.channels.push(crate::after_effects::AeChannel {
            property: property.to_string(),
            axis: axis.to_string(),
            keyframes: keys,
        });
    }
    projected.parent_id = None;
    Some(projected)
}

fn hash_bytes(seed: u64, bytes: &[u8]) -> u64 {
    let mut hash = seed;
    for byte in bytes {
        hash ^= u64::from(*byte);
        hash = hash.wrapping_mul(0x0100_0000_01b3);
    }
    hash
}

pub(super) fn fingerprint(comp: &AeItem, layer: &AeLayer, options: &AeStoryboardOptions) -> u64 {
    let mut hash = 0xcbf2_9ce4_8422_2325u64;
    let mode = match effective_mode(comp, layer, options) {
        Some(mode) => mode as u8,
        None => 255,
    };
    hash = hash_bytes(
        hash,
        &[
            mode,
            u8::from(options.projection_warp),
            u8::from(options.projection_depth_fade),
        ],
    );
    for candidate in &comp.layers {
        if candidate.layer_type == AeLayerType::Camera {
            hash = hash_bytes(hash, &serde_json::to_vec(candidate).unwrap_or_default());
        }
    }
    let mut seen = vec![layer.id];
    let mut current = layer.parent_id;
    while let Some(id) = current {
        if seen.contains(&id) {
            break;
        }
        seen.push(id);
        let Some(parent) = comp
            .layers
            .iter()
            .find(|candidate| candidate.id == id || candidate.ae_layer_id == Some(i64::from(id)))
        else {
            break;
        };
        hash = hash_bytes(hash, &serde_json::to_vec(parent).unwrap_or_default());
        current = parent.parent_id;
    }
    hash
}

fn channel_rotation_xy_nonzero(layer: &AeLayer) -> bool {
    layer.channels.iter().any(|channel| {
        matches!(channel.property.as_str(), "rotation" | "orientation")
            && matches!(channel.axis.as_str(), "x" | "y")
            && channel.keyframes.iter().any(|key| key.value.abs() > 1e-6)
    })
}

fn chain_rotated_3d(comp: &AeItem, layer: &AeLayer) -> bool {
    let mut seen = vec![layer.id];
    if channel_rotation_xy_nonzero(layer) {
        return true;
    }
    let mut current = layer.parent_id;
    while let Some(id) = current {
        if seen.contains(&id) {
            break;
        }
        seen.push(id);
        let Some(parent) = comp
            .layers
            .iter()
            .find(|candidate| candidate.id == id || candidate.ae_layer_id == Some(i64::from(id)))
        else {
            break;
        };
        if channel_rotation_xy_nonzero(parent) {
            return true;
        }
        current = parent.parent_id;
    }
    false
}

fn camera_tilted(comp: &AeItem, time: f64) -> bool {
    if camera_layer(comp).is_none() {
        return false;
    }
    let camera = camera_frame(comp, time, AeProjectionMode::Perspective, true);
    camera.forward.x.abs() > 1e-3 || camera.forward.y.abs() > 1e-3 || camera.forward.z <= 0.0
}

/// Whether a baked layer needs a perspective-correct texture warp rather than
/// just affine-on-sprite projection.
pub(super) fn needs_warp(comp: &AeItem, layer: &AeLayer, options: &AeStoryboardOptions) -> bool {
    if !options.projection_warp || layer.primitive.is_some() {
        return false;
    }
    if effective_mode(comp, layer, options).is_none() {
        return false;
    }
    if chain_rotated_3d(comp, layer) {
        return true;
    }
    layer_is_3d(layer) && camera_tilted(comp, layer.start_time.min(layer.end_time))
}

/// View-space distance from the camera to a primitive layer at `time_ms`.
/// Returns `Some` only when perspective projection is active.
pub(super) fn primitive_distance(
    comp: &AeItem,
    layer: &AeLayer,
    time_ms: f64,
    options: &AeStoryboardOptions,
) -> Option<f64> {
    layer.primitive.as_ref()?;
    let mode = effective_mode(comp, layer, options)?;
    if mode != AeProjectionMode::Perspective {
        return None;
    }
    let sample = sample_layer(comp, layer, time_ms, mode, options, None);
    if sample.depth <= 0.0 || !sample.depth.is_finite() {
        return None;
    }
    Some(sample.depth.max(1.0))
}
