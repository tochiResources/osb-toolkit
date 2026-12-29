#[allow(unused_imports)]
use super::*;

pub(super) fn node2d_info(node: &Node2d) -> Value {
    let transform = node.transform.as_ref();
    let position = transform_value(transform, "position").unwrap_or_else(|| vec![0.0, 0.0]);
    let scale = transform_value(transform, "scale").unwrap_or_else(|| vec![1.0, 1.0]);
    let rotation = transform_value(transform, "rotation")
        .and_then(|v| v.first().copied())
        .unwrap_or(0.0);
    let opacity = transform_value(transform, "opacity")
        .and_then(|v| v.first().copied())
        .unwrap_or(1.0);
    let anchor = transform_value(transform, "anchor").unwrap_or_else(|| vec![0.0, 0.0]);
    let color = transform_value(transform, "color").unwrap_or_else(|| vec![1.0, 1.0, 1.0, 1.0]);
    let (origin, additive, texture_path) = if let Some(sprite) = &node.sprite {
        (
            origin_value(Some(&sprite.origin)),
            sprite.additive.unwrap_or(false),
            sprite.texture_path.clone(),
        )
    } else if let Some(line) = &node.line {
        (
            origin_value(Some(&line.origin)),
            false,
            line.texture_path.clone(),
        )
    } else if let Some(triangle) = &node.triangle {
        (
            origin_value(Some(&triangle.origin)),
            false,
            triangle.texture_path.clone(),
        )
    } else if let Some(mesh) = &node.mesh {
        (
            origin_value(Some(&mesh.origin)),
            false,
            mesh.texture_path.clone(),
        )
    } else {
        (json!("Centre"), false, String::new())
    };
    let mut object = Map::new();
    object.insert("index".into(), json!(node.index));
    object.insert("name".into(), json!(node.name));
    object.insert("layer".into(), layer_value(node.layer.as_ref()));
    object.insert("exclude".into(), json!(false));
    object.insert("dofDisabled".into(), json!(node.dof_disabled));
    object.insert("lodDisabled".into(), json!(node.lod_disabled));
    object.insert("dofLevel".into(), json!(node.dof_level));
    object.insert("lodLevel".into(), json!(node.lod_level));
    object.insert("commandSplitThreshold".into(), json!(0.0));
    object.insert(
        "children".into(),
        Value::Array(
            node.children
                .iter()
                .map(|child| retain_keys(node2d_info(child), &info_keys("Object2d")))
                .collect(),
        ),
    );
    object.insert("origin".into(), origin);
    object.insert(
        "position".into(),
        json!({ "x": position[0], "y": position[1] }),
    );
    object.insert("scale".into(), json!({ "x": scale[0], "y": scale[1] }));
    object.insert("rotation".into(), json!(rotation));
    object.insert("opacity".into(), json!(opacity));
    object.insert("anchor".into(), json!({ "x": anchor[0], "y": anchor[1] }));
    object.insert("flipH".into(), json!(false));
    object.insert("flipV".into(), json!(false));
    object.insert("startTime".into(), json!(0.0));
    object.insert("endTime".into(), json!(0.0));
    object.insert("loopCount".into(), json!(0));
    object.insert("triggerCount".into(), json!(0));
    object.insert("texturePath".into(), json!(texture_path));
    object.insert(
        "color".into(),
        json!({ "r": color[0], "g": color[1], "b": color[2], "a": color[3] }),
    );
    object.insert("animation".into(), Value::Null);
    object.insert("additive".into(), json!(additive));
    object.insert("dofSprites".into(), json!(node.dof_sprites));
    object.insert("lodSprites".into(), json!(node.lod_sprites));
    if let Some(line) = &node.line {
        object.insert("start".into(), json!(line.start));
        object.insert("end".into(), json!(line.end));
        object.insert("thickness".into(), json!(line.thickness));
        object.insert("bitmapSize".into(), json!(line.bitmap_size));
    }
    if let Some(triangle) = &node.triangle {
        object.insert("points".into(), json!(triangle.points));
        object.insert("bitmapSize".into(), json!(triangle.bitmap_size));
    }
    if let Some(mesh) = &node.mesh {
        object.insert("vertices".into(), json!(mesh.vertices));
        object.insert("points".into(), json!([]));
        object.insert("faces".into(), json!(mesh.faces));
        object.insert("materials".into(), json!(mesh.materials));
        object.insert("textures".into(), json!([]));
        object.insert("shaders".into(), json!([]));
        object.insert("maps".into(), json!([]));
        object.insert("fileType".into(), json!(""));
        object.insert("bitmapSize".into(), json!(mesh.bitmap_size));
    }
    Value::Object(object)
}

pub(super) fn node2d_state(node: &Node2d, time: f64) -> Value {
    let base = crate::without_wire_sink(|| {
        crate::scene_ops::object2d_state_at(&json!({ "node": node, "time": time }))
    });
    let mut value: Value = serde_json::from_str(&base).unwrap_or_else(|_| json!({}));
    let object = value.as_object_mut().expect("object state");
    let origin = node2d_info(node)["origin"].clone();
    object.insert("origin".into(), origin);
    object.insert(
        "worldPosition".into(),
        object
            .get("position")
            .cloned()
            .unwrap_or(json!({ "x": 0.0, "y": 0.0 })),
    );
    object.insert(
        "worldScale".into(),
        object
            .get("scale")
            .cloned()
            .unwrap_or(json!({ "x": 1.0, "y": 1.0 })),
    );
    object.insert(
        "worldRotation".into(),
        object.get("rotation").cloned().unwrap_or(json!(0.0)),
    );
    object.insert(
        "worldOpacity".into(),
        object.get("opacity").cloned().unwrap_or(json!(1.0)),
    );
    object.insert(
        "worldColor".into(),
        object
            .get("color")
            .cloned()
            .unwrap_or(json!({ "r": 1.0, "g": 1.0, "b": 1.0, "a": 1.0 })),
    );
    object.insert(
        "worldAnchor".into(),
        object
            .get("anchor")
            .cloned()
            .unwrap_or(json!({ "x": 0.0, "y": 0.0 })),
    );
    let texture_path = node
        .sprite
        .as_ref()
        .map(|sprite| sprite.texture_path.clone())
        .or_else(|| node.line.as_ref().map(|line| line.texture_path.clone()))
        .or_else(|| {
            node.triangle
                .as_ref()
                .map(|triangle| triangle.texture_path.clone())
        })
        .or_else(|| node.mesh.as_ref().map(|mesh| mesh.texture_path.clone()))
        .unwrap_or_default();
    let (active_texture, fallback_opacity) = active_texture_2d(node, &texture_path);
    object.insert("texturePath".into(), json!(active_texture));
    if let Some(opacity) = object.get("opacity").and_then(Value::as_f64) {
        let opacity = opacity * fallback_opacity;
        object.insert("opacity".into(), json!(opacity));
        object.insert("worldOpacity".into(), json!(opacity));
    }
    object.insert("dofDisabled".into(), json!(node.dof_disabled));
    object.insert("lodDisabled".into(), json!(node.lod_disabled));
    object.insert("dofLevel".into(), json!(node.dof_level));
    object.insert("lodLevel".into(), json!(node.lod_level));
    object.insert(
        "additive".into(),
        json!(node
            .sprite
            .as_ref()
            .and_then(|sprite| sprite.additive)
            .unwrap_or(false)),
    );
    object.insert("animationFrame".into(), Value::Null);
    object.insert("animationFrameTexturePath".into(), Value::Null);
    object.insert("dof".into(), json!(active_dof_2d(node).unwrap_or_default()));
    object.insert("lod".into(), json!(active_lod_2d(node).unwrap_or_default()));
    if let Some(line) = &node.line {
        let start = channel_value(line.start.as_ref()).unwrap_or_else(|| vec![0.0, 0.0]);
        let end = channel_value(line.end.as_ref()).unwrap_or_else(|| vec![0.0, 0.0]);
        let thickness = channel_value(line.thickness.as_ref())
            .and_then(|v| v.first().copied())
            .unwrap_or(0.0);
        object.insert("start".into(), json!({ "x": start[0], "y": start[1] }));
        object.insert("end".into(), json!({ "x": end[0], "y": end[1] }));
        object.insert("thickness".into(), json!(thickness));
    }
    if let Some(triangle) = &node.triangle {
        let points: Vec<Value> = triangle
            .points
            .iter()
            .map(|channel| {
                let point = channel_value(Some(channel)).unwrap_or_else(|| vec![0.0, 0.0]);
                json!({ "x": point[0], "y": point[1] })
            })
            .collect();
        object.insert("points".into(), Value::Array(points));
    }
    if let Some(mesh) = &node.mesh {
        object.insert("vertices".into(), json!(mesh.vertices));
        object.insert("points".into(), json!([]));
        object.insert("faces".into(), json!(mesh.faces));
        object.insert("materials".into(), json!(mesh.materials));
    }
    value
}

pub(super) fn keyframe_lerp_scalar(keys: &[osb_api::Keyframe1], time: f64, default: f64) -> f64 {
    let Some(first) = keys.first() else {
        return default;
    };
    if time <= first.time {
        return first.value;
    }
    let Some(last) = keys.last() else {
        return default;
    };
    if time >= last.time {
        return last.value;
    }
    let index = keys
        .partition_point(|key| key.time <= time)
        .saturating_sub(1);
    let a = &keys[index];
    let b = &keys[index + 1];
    let span = b.time - a.time;
    let t = if span == 0.0 {
        0.0
    } else {
        (time - a.time) / span
    };
    a.value + (b.value - a.value) * t
}

pub(super) fn keyframe_lerp3(
    keys: &[osb_api::Keyframe3],
    time: f64,
    default: [f64; 3],
) -> [f64; 3] {
    let Some(first) = keys.first() else {
        return default;
    };
    if time <= first.time {
        return first.value;
    }
    let Some(last) = keys.last() else {
        return default;
    };
    if time >= last.time {
        return last.value;
    }
    let index = keys
        .partition_point(|key| key.time <= time)
        .saturating_sub(1);
    let a = &keys[index];
    let b = &keys[index + 1];
    let span = b.time - a.time;
    let t = if span == 0.0 {
        0.0
    } else {
        (time - a.time) / span
    };
    [
        a.value[0] + (b.value[0] - a.value[0]) * t,
        a.value[1] + (b.value[1] - a.value[1]) * t,
        a.value[2] + (b.value[2] - a.value[2]) * t,
    ]
}

pub(super) fn keyframe_slerp4(
    keys: &[osb_api::Keyframe4],
    time: f64,
    default: [f64; 4],
) -> [f64; 4] {
    let Some(first) = keys.first() else {
        return default;
    };
    if time <= first.time {
        return first.value;
    }
    let Some(last) = keys.last() else {
        return default;
    };
    if time >= last.time {
        return last.value;
    }
    let index = keys
        .partition_point(|key| key.time <= time)
        .saturating_sub(1);
    let a = &keys[index];
    let b = &keys[index + 1];
    let span = b.time - a.time;
    let t = if span == 0.0 {
        0.0
    } else {
        (time - a.time) / span
    };
    let start = osb_api::Quaternion::new(a.value[0], a.value[1], a.value[2], a.value[3]);
    let end = osb_api::Quaternion::new(b.value[0], b.value[1], b.value[2], b.value[3]);
    let value = osb_api::Quaternion::slerp(start, end, t);
    [value.x, value.y, value.z, value.w]
}

pub(super) fn keyframe_orientation_at(
    keys: &[osb_api::Keyframe4],
    time: f64,
    default: [f64; 4],
) -> [f64; 4] {
    keyframe_slerp4(keys, time, default)
}

pub(super) fn node3d_info(node: &Node3d) -> Value {
    let position = keyframe_lerp3(&node.position, 0.0, [0.0, 0.0, 0.0]);
    let scale = keyframe_lerp3(&node.scale, 0.0, [1.0, 1.0, 1.0]);
    let rotation = keyframe_lerp3(&node.rotation, 0.0, [0.0, 0.0, 0.0]);
    let rotation_x = keyframe_lerp_scalar(&node.rotation_x, 0.0, 0.0);
    let rotation_y = keyframe_lerp_scalar(&node.rotation_y, 0.0, 0.0);
    let rotation_z = keyframe_lerp_scalar(&node.rotation_z, 0.0, 0.0);
    let orientation = keyframe_orientation_at(&node.orientation, 0.0, [0.0, 0.0, 0.0, 1.0]);
    let pivot = keyframe_lerp3(&node.pivot, 0.0, [0.0, 0.0, 0.0]);
    let z_depth = keyframe_lerp_scalar(&node.z_depth, 0.0, 0.0);
    let opacity = keyframe_lerp_scalar(&node.opacity, 0.0, 1.0);
    let mut object = Map::new();
    object.insert("index".into(), json!(node.index));
    object.insert("name".into(), json!(node.name));
    object.insert("layer".into(), layer_value(node.layer.as_ref()));
    object.insert("exclude".into(), json!(false));
    object.insert("dofDisabled".into(), json!(node.dof_disabled));
    object.insert("lodDisabled".into(), json!(node.lod_disabled));
    object.insert("dofLevel".into(), json!(node.dof_level));
    object.insert("lodLevel".into(), json!(node.lod_level));
    object.insert("commandSplitThreshold".into(), json!(0.0));
    object.insert(
        "children".into(),
        Value::Array(
            node.children
                .iter()
                .map(|child| retain_keys(node3d_info(child), &info_keys("Object3d")))
                .collect(),
        ),
    );
    object.insert("texturePath".into(), json!(node.sprite));
    object.insert("origin".into(), json!(node.origin));
    object.insert(
        "position".into(),
        json!({ "x": position[0], "y": position[1], "z": position[2] }),
    );
    object.insert(
        "scale".into(),
        json!({ "x": scale[0], "y": scale[1], "z": scale[2] }),
    );
    object.insert(
        "rotation".into(),
        json!({ "x": rotation[0], "y": rotation[1], "z": rotation[2] }),
    );
    object.insert("rotationX".into(), json!(rotation_x));
    object.insert("rotationY".into(), json!(rotation_y));
    object.insert("rotationZ".into(), json!(rotation_z));
    object.insert("orientation".into(), json!({ "x": orientation[0], "y": orientation[1], "z": orientation[2], "w": orientation[3] }));
    object.insert(
        "pivot".into(),
        json!({ "x": pivot[0], "y": pivot[1], "z": pivot[2] }),
    );
    object.insert("zDepth".into(), json!(z_depth));
    object.insert("dimensions".into(), json!({ "x": 1.0, "y": 1.0, "z": 1.0 }));
    object.insert("opacity".into(), json!(opacity));
    object.insert(
        "sorter".into(),
        serde_json::to_value(node.sorter).unwrap_or(Value::Null),
    );
    object.insert("sortIndex".into(), json!(node.sort_index));
    object.insert("startTime".into(), json!(0.0));
    object.insert("endTime".into(), json!(0.0));
    object.insert("loopCount".into(), json!(0));
    object.insert("triggerCount".into(), json!(0));
    object.insert(
        "color".into(),
        json!({ "r": 1.0, "g": 1.0, "b": 1.0, "a": 1.0 }),
    );
    object.insert("animation".into(), Value::Null);
    object.insert("additive".into(), json!(node.additive.unwrap_or(false)));
    object.insert("dofSprites".into(), json!(node.dof_sprites));
    object.insert("lodSprites".into(), json!(node.lod_sprites));
    object.insert("start".into(), json!(node.start));
    object.insert("end".into(), json!(node.end));
    object.insert("thickness".into(), json!(node.thickness));
    object.insert("points".into(), json!(node.points));
    object.insert("vertices".into(), json!(node.vertices));
    object.insert("faces".into(), json!(node.faces));
    object.insert("materials".into(), json!(node.materials));
    object.insert("textures".into(), json!([]));
    object.insert("shaders".into(), json!([]));
    object.insert("maps".into(), json!([]));
    object.insert("fileType".into(), json!(""));
    object.insert("bitmapSize".into(), json!(node.bitmap_size));
    Value::Object(object)
}

pub(super) fn node3d_state(node: &Node3d, time: f64) -> Value {
    let base = crate::without_wire_sink(|| {
        crate::scene_ops::object3d_state_at(&json!({ "node": node, "time": time }))
    });
    let mut value: Value = serde_json::from_str(&base).unwrap_or_else(|_| json!({}));
    let position = keyframe_lerp3(&node.position, time, [0.0, 0.0, 0.0]);
    let scale = keyframe_lerp3(&node.scale, time, [1.0, 1.0, 1.0]);
    let rotation = keyframe_lerp3(&node.rotation, time, [0.0, 0.0, 0.0]);
    let rotation_x = if node.rotation_x.is_empty() {
        rotation[0]
    } else {
        keyframe_lerp_scalar(&node.rotation_x, time, rotation[0])
    };
    let rotation_y = if node.rotation_y.is_empty() {
        rotation[1]
    } else {
        keyframe_lerp_scalar(&node.rotation_y, time, rotation[1])
    };
    let rotation_z = if node.rotation_z.is_empty() {
        rotation[2]
    } else {
        keyframe_lerp_scalar(&node.rotation_z, time, rotation[2])
    };
    let depth = keyframe_lerp_scalar(&node.z_depth, time, 0.0);
    let object = value.as_object_mut().expect("object state");
    object.insert(
        "position".into(),
        json!({ "x": position[0], "y": position[1], "z": position[2] }),
    );
    object.insert(
        "scale".into(),
        json!({ "x": scale[0], "y": scale[1], "z": scale[2] }),
    );
    object.insert(
        "rotation".into(),
        json!({ "x": rotation_x, "y": rotation_y, "z": rotation_z }),
    );
    object.insert("zDepth".into(), json!(depth));
    let orientation = keyframe_orientation_at(&node.orientation, time, [0.0, 0.0, 0.0, 1.0]);
    object.insert(
        "orientation".into(),
        json!({ "x": orientation[0], "y": orientation[1], "z": orientation[2], "w": orientation[3] }),
    );
    object.insert("origin".into(), json!(node.origin));
    object.insert("dimensions".into(), json!({ "x": 1.0, "y": 1.0, "z": 1.0 }));
    object.insert(
        "worldPosition".into(),
        json!({ "x": position[0], "y": position[1], "z": position[2] }),
    );
    object.insert(
        "worldScale".into(),
        json!({ "x": scale[0], "y": scale[1], "z": scale[2] }),
    );
    object.insert(
        "worldRotation".into(),
        json!({ "x": rotation_x, "y": rotation_y, "z": rotation_z }),
    );
    object.insert(
        "sorter".into(),
        serde_json::to_value(node.sorter).unwrap_or(Value::Null),
    );
    object.insert("sortIndex".into(), json!(node.sort_index));
    let (active_texture, fallback_opacity) = active_texture_3d(node, &node.sprite);
    object.insert("texturePath".into(), json!(active_texture));
    if let Some(opacity) = object.get("opacity").and_then(Value::as_f64) {
        object.insert("opacity".into(), json!(opacity * fallback_opacity));
    }
    object.insert("dofDisabled".into(), json!(node.dof_disabled));
    object.insert("lodDisabled".into(), json!(node.lod_disabled));
    object.insert("dofLevel".into(), json!(node.dof_level));
    object.insert("lodLevel".into(), json!(node.lod_level));
    object.insert("additive".into(), json!(node.additive.unwrap_or(false)));
    object.insert("animationFrame".into(), Value::Null);
    object.insert("animationFrameTexturePath".into(), Value::Null);
    object.insert("dof".into(), json!(active_dof_3d(node).unwrap_or_default()));
    object.insert("lod".into(), json!(active_lod_3d(node).unwrap_or_default()));
    object.insert("vertices".into(), json!(node.vertices));
    object.insert("points".into(), json!([]));
    object.insert("faces".into(), json!(node.faces));
    object.insert("materials".into(), json!(node.materials));
    let start = keyframe_lerp3(&node.start, time, [0.0, 0.0, 0.0]);
    let end = keyframe_lerp3(&node.end, time, [0.0, 0.0, 0.0]);
    let thickness = keyframe_lerp_scalar(&node.thickness, time, 0.0);
    object.insert(
        "start".into(),
        json!({ "x": start[0], "y": start[1], "z": start[2] }),
    );
    object.insert(
        "end".into(),
        json!({ "x": end[0], "y": end[1], "z": end[2] }),
    );
    object.insert("thickness".into(), json!(thickness));
    let points: Vec<Value> = node
        .points
        .iter()
        .map(|keys| {
            let point = keyframe_lerp3(keys, time, [0.0, 0.0, 0.0]);
            json!({ "x": point[0], "y": point[1], "z": point[2] })
        })
        .collect();
    object.insert("points".into(), Value::Array(points));
    value
}

pub(super) fn select_dof_fallback(
    sprites: &[DOFSpriteInfo],
    level: usize,
) -> Option<&DOFSpriteInfo> {
    sprites
        .iter()
        .filter(|sprite| !sprite.texture_path.is_empty() && sprite.level <= level)
        .max_by_key(|sprite| sprite.level)
}

pub(super) fn select_lod_fallback(
    sprites: &[LODSpriteInfo],
    level: usize,
) -> Option<&LODSpriteInfo> {
    sprites
        .iter()
        .filter(|sprite| !sprite.texture_path.is_empty() && sprite.level <= level)
        .max_by_key(|sprite| sprite.level)
}

fn fallback_opacity(opacity: f64) -> f64 {
    if opacity.is_finite() {
        opacity.max(0.0)
    } else {
        1.0
    }
}

pub(crate) fn active_dof_2d(node: &Node2d) -> Option<DOFSpriteInfo> {
    if node.dof_disabled {
        return None;
    }
    select_dof_fallback(&node.dof_sprites, node.dof_level).cloned()
}

pub(crate) fn active_lod_2d(node: &Node2d) -> Option<LODSpriteInfo> {
    if node.lod_disabled {
        return None;
    }
    select_lod_fallback(&node.lod_sprites, node.lod_level).cloned()
}

pub(crate) fn active_texture_2d(node: &Node2d, base: &str) -> (String, f64) {
    if let Some(dof) = active_dof_2d(node) {
        return (dof.texture_path, fallback_opacity(dof.opacity));
    }
    if let Some(lod) = active_lod_2d(node) {
        return (lod.texture_path, fallback_opacity(lod.opacity));
    }
    (base.to_string(), 1.0)
}

pub(crate) fn active_dof_3d(node: &Node3d) -> Option<DOFSpriteInfo> {
    if node.dof_disabled {
        return None;
    }
    select_dof_fallback(&node.dof_sprites, node.dof_level).cloned()
}

pub(crate) fn active_lod_3d(node: &Node3d) -> Option<LODSpriteInfo> {
    if node.lod_disabled {
        return None;
    }
    select_lod_fallback(&node.lod_sprites, node.lod_level).cloned()
}

pub(crate) fn active_texture_3d(node: &Node3d, base: &str) -> (String, f64) {
    if let Some(dof) = active_dof_3d(node) {
        return (dof.texture_path, fallback_opacity(dof.opacity));
    }
    if let Some(lod) = active_lod_3d(node) {
        return (lod.texture_path, fallback_opacity(lod.opacity));
    }
    (base.to_string(), 1.0)
}
