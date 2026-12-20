#[allow(unused_imports)]
use super::*;

// -- active command detection ------------------------------------------------

pub(super) fn is_keyframe_array(items: &[Value]) -> bool {
    !items.is_empty()
        && items.iter().all(|item| {
            item.is_object()
                && item.get("time").is_some_and(Value::is_number)
                && item.get("value").is_some()
        })
}

pub(super) fn keyframe_list_active(items: &[Value], time: Option<f64>) -> bool {
    if !is_keyframe_array(items) || items.len() < 2 {
        return false;
    }
    let (Some(first), Some(last)) = (items.first(), items.last()) else {
        return false;
    };
    let (Some(start), Some(end)) = (
        first.get("time").and_then(Value::as_f64),
        last.get("time").and_then(Value::as_f64),
    ) else {
        return false;
    };
    match time {
        Some(time) => time >= start.min(end) && time <= start.max(end),
        None => true,
    }
}

/// Whether a serialized model contains active commands overlapping `time`.
/// A channel/timeline is a command only when it has at least two keys.
pub(crate) fn value_has_active_commands(value: &Value, time: Option<f64>) -> bool {
    match value {
        Value::Object(object) => {
            if let Some(keys) = object.get("keys").and_then(Value::as_array) {
                if keyframe_list_active(keys, time) {
                    return true;
                }
            }
            object
                .values()
                .any(|child| value_has_active_commands(child, time))
        }
        Value::Array(items) => {
            if is_keyframe_array(items) {
                return keyframe_list_active(items, time);
            }
            items
                .iter()
                .any(|child| value_has_active_commands(child, time))
        }
        _ => false,
    }
}

pub(super) fn timeline_window_active(timeline: &TimelineContext, time: Option<f64>) -> bool {
    match (timeline.start_time, timeline.end_time, time) {
        (Some(start), Some(end), Some(time)) => time >= start.min(end) && time <= start.max(end),
        (Some(_), Some(_), None) => true,
        _ => false,
    }
}

pub(super) fn timeline_has_active_commands(timeline: &TimelineContext, time: Option<f64>) -> bool {
    if timeline_window_active(timeline, time) {
        return true;
    }
    let serialized = serde_json::to_value(timeline).unwrap_or(Value::Null);
    value_has_active_commands(&serialized, time)
}

pub(super) fn camera_dimension(camera: &SceneCameraValue) -> Option<DimensionKind> {
    if camera.camera2d.is_some() {
        Some(DimensionKind::TwoD)
    } else if camera.camera3d.is_some() {
        Some(DimensionKind::ThreeD)
    } else {
        None
    }
}

pub(super) fn camera_info_at(
    camera: &SceneCameraValue,
    time: Option<f64>,
) -> (Option<i64>, Option<String>, bool) {
    if let Some(camera2d) = &camera.camera2d {
        let value = serde_json::to_value(camera2d).unwrap_or(Value::Null);
        (
            camera2d.index,
            camera2d.name.clone(),
            value_has_active_commands(&value, time),
        )
    } else if let Some(camera3d) = &camera.camera3d {
        let value = serde_json::to_value(camera3d).unwrap_or(Value::Null);
        (
            camera3d.index,
            camera3d.name.clone(),
            value_has_active_commands(&value, time),
        )
    } else {
        (None, None, false)
    }
}

pub(super) fn scene_meta(scene: &Scene) -> (Option<i64>, Option<String>, Option<DimensionKind>) {
    if let Some(scene2d) = &scene.scene2d {
        (
            scene2d.index,
            scene2d.name.clone(),
            Some(DimensionKind::TwoD),
        )
    } else if let Some(scene3d) = &scene.scene3d {
        (
            scene3d.index,
            scene3d.name.clone(),
            Some(DimensionKind::ThreeD),
        )
    } else {
        (None, None, None)
    }
}

pub(super) fn scene_active_at(scene: &Scene, time: Option<f64>) -> bool {
    let value = match (&scene.scene2d, &scene.scene3d) {
        (Some(scene), _) => serde_json::to_value(scene).unwrap_or(Value::Null),
        (_, Some(scene)) => serde_json::to_value(scene).unwrap_or(Value::Null),
        _ => Value::Null,
    };
    value_has_active_commands(&value, time)
}

pub(super) struct ActiveEntry {
    pub(super) index: Option<i64>,
    pub(super) name: Option<String>,
    pub(super) active: bool,
    pub(super) position: Option<usize>,
    pub(super) dimension: Option<DimensionKind>,
}

pub(super) fn pick_active(
    kind: &str,
    time: Option<f64>,
    entries: Vec<ActiveEntry>,
) -> ActiveItemResult {
    let mut best: Option<(i64, usize, ActiveItemResult)> = None;
    for entry in entries {
        if !entry.active {
            continue;
        }
        let pos = entry.position.unwrap_or(0);
        let sort_index = entry.index.unwrap_or(pos as i64);
        let candidate = ActiveItemResult {
            found: true,
            kind: kind.to_string(),
            index: Some(sort_index),
            position: Some(pos),
            name: entry.name,
            dimension: entry.dimension,
            active_commands: true,
            time,
        };
        let better = match &best {
            Some((best_index, best_pos, _)) => (sort_index, pos) >= (*best_index, *best_pos),
            None => true,
        };
        if better {
            best = Some((sort_index, pos, candidate));
        }
    }
    match best {
        Some((_, _, result)) => result,
        None => ActiveItemResult {
            found: false,
            kind: kind.to_string(),
            index: None,
            position: None,
            name: None,
            dimension: None,
            active_commands: false,
            time,
        },
    }
}

// -- world space -------------------------------------------------------------

pub(crate) fn runtime_world_space(space: Option<&ApiWorldSpace>) -> WorldSpace {
    let Some(space) = space else {
        return WorldSpace::default();
    };
    WorldSpace::from_config(&WorldSpaceConfig {
        scale: space.scale,
        size: space.size.map(|size| Vec3::new(size.x, size.y, size.z)),
        near_clip: space.near_clip,
        far_clip: space.far_clip,
        dof_focus: space.dof_focus,
        dof_range: space.dof_range,
        dof_max_blur: space.dof_max_blur,
        lod_distances: space.lod_distances.clone(),
    })
}

/// The explicit near/far clip bounds of a 3D camera's keyframes.
pub(super) fn camera_clip_bounds(camera: &Camera3d) -> (Option<f64>, Option<f64>) {
    let near = camera
        .near_clip
        .iter()
        .map(|key| key.value)
        .filter(|value| value.is_finite())
        .reduce(f64::min);
    let far = camera
        .far_clip
        .iter()
        .map(|key| key.value)
        .filter(|value| value.is_finite())
        .reduce(f64::max);
    (near, far)
}

/// Resolves a world's space and widens its clip range to cover every camera
/// hosted by the world. World space never clips inside a hosted camera's near
/// or far clip range.
pub(crate) fn runtime_world_space_for_world(world: &World) -> WorldSpace {
    let mut near: Option<f64> = None;
    let mut far: Option<f64> = None;
    for camera in &world.cameras {
        let Some(camera3d) = &camera.camera3d else {
            continue;
        };
        let (camera_near, camera_far) = camera_clip_bounds(camera3d);
        if let Some(value) = camera_near {
            near = Some(near.map_or(value, |current| current.min(value)));
        }
        if let Some(value) = camera_far {
            far = Some(far.map_or(value, |current| current.max(value)));
        }
    }
    runtime_world_space(world.space.as_ref()).cover_camera_clips(near, far)
}
