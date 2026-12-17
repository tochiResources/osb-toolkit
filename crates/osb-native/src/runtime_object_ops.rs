//! Value operations for the runtime object hierarchy (beatmaps, scenes,
//! cameras, nodes and sprites). These dispatch from the stateless bridge so the
//! generated runtime value clients work against the shared native transport.

use osb_api::runtime_objects::*;
use osb_api::storyboarding2d::{Channel2d, Node2d, Transform2d};
use osb_api::storyboarding3d::Node3d;
use serde_json::{json, Map, Value};

use crate::{error_json, to_json};

fn target<'a>(value: &'a Value, key: &str) -> Option<&'a Value> {
    value
        .get(key)
        .or_else(|| value.get("object"))
        .or_else(|| value.get("node"))
}

fn parse<T: serde::de::DeserializeOwned>(value: &Value) -> Result<T, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

fn channel_value(channel: Option<&Channel2d>) -> Option<Vec<f64>> {
    channel
        .and_then(|channel| channel.keys.first())
        .map(|key| key.value.clone())
}

fn transform_value(transform: Option<&Transform2d>, field: &str) -> Option<Vec<f64>> {
    let transform = transform?;
    let channel = match field {
        "position" => transform.position.as_ref(),
        "scale" => transform.scale.as_ref(),
        "rotation" => transform.rotation.as_ref(),
        "opacity" => transform.opacity.as_ref(),
        "color" => transform.color.as_ref(),
        "anchor" => transform.anchor.as_ref(),
        _ => None,
    };
    channel_value(channel)
}

fn origin_value(origin: Option<&osb_api::OsbOrigin>) -> Value {
    match origin {
        Some(origin) => serde_json::to_value(origin).unwrap_or_else(|_| json!("Centre")),
        None => json!("Centre"),
    }
}

fn layer_value<T: serde::Serialize>(layer: Option<&T>) -> Value {
    match layer {
        Some(layer) => serde_json::to_value(layer).unwrap_or(Value::Null),
        None => Value::Null,
    }
}

fn apply_object_flags(mut info: Value, raw: &Value) -> Value {
    let Some(object) = info.as_object_mut() else {
        return info;
    };
    for key in [
        "exclude",
        "dofDisabled",
        "lodDisabled",
        "commandSplitThreshold",
        "origin",
        "additive",
        "flipH",
        "flipV",
    ] {
        if let Some(field) = raw.get(key) {
            object.insert(key.to_string(), field.clone());
        }
    }
    for key in ["index", "name", "layer"] {
        if let Some(field) = raw.get(key) {
            object.insert(key.to_string(), field.clone());
        }
    }
    info
}

fn apply_state_flags(mut state: Value, raw: &Value) -> Value {
    let Some(object) = state.as_object_mut() else {
        return state;
    };
    for key in ["dofLevel", "dofDisabled", "lodLevel", "lodDisabled"] {
        if let Some(field) = raw.get(key) {
            object.insert(key.to_string(), field.clone());
        }
    }
    state
}

fn node2d_info(node: &Node2d) -> Value {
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
    object.insert("dofDisabled".into(), json!(false));
    object.insert("lodDisabled".into(), json!(false));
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
    object.insert("sprite".into(), json!(0));
    object.insert("texturePath".into(), json!(texture_path));
    object.insert(
        "color".into(),
        json!({ "r": color[0], "g": color[1], "b": color[2], "a": color[3] }),
    );
    object.insert("animation".into(), Value::Null);
    object.insert("additive".into(), json!(additive));
    object.insert("dofSprites".into(), json!([]));
    object.insert("lodSprites".into(), json!([]));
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

fn node2d_state(node: &Node2d, time: f64) -> Value {
    let base = crate::scene_ops::object2d_state_at(&json!({ "node": node, "time": time }));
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
    object.insert("texturePath".into(), json!(texture_path));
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
    object.insert(
        "dof".into(),
        json!({ "texturePath": "", "level": 0, "opacity": 1.0 }),
    );
    object.insert(
        "lod".into(),
        json!({ "texturePath": "", "level": 0, "opacity": 1.0 }),
    );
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

fn keyframe_lerp_scalar(keys: &[osb_api::Keyframe1], time: f64, default: f64) -> f64 {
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

fn keyframe_lerp3(keys: &[osb_api::Keyframe3], time: f64, default: [f64; 3]) -> [f64; 3] {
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

fn keyframe_slerp4(keys: &[osb_api::Keyframe4], time: f64, default: [f64; 4]) -> [f64; 4] {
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

fn keyframe_orientation_at(keys: &[osb_api::Keyframe4], time: f64, default: [f64; 4]) -> [f64; 4] {
    keyframe_slerp4(keys, time, default)
}

fn node3d_info(node: &Node3d) -> Value {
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
    object.insert("dofDisabled".into(), json!(false));
    object.insert("lodDisabled".into(), json!(false));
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
    object.insert("sprite".into(), json!(0));
    object.insert(
        "color".into(),
        json!({ "r": 1.0, "g": 1.0, "b": 1.0, "a": 1.0 }),
    );
    object.insert("animation".into(), Value::Null);
    object.insert("additive".into(), json!(node.additive.unwrap_or(false)));
    object.insert("dofSprites".into(), json!([]));
    object.insert("lodSprites".into(), json!([]));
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

fn node3d_state(node: &Node3d, time: f64) -> Value {
    let base = crate::scene_ops::object3d_state_at(&json!({ "node": node, "time": time }));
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
    object.insert("texturePath".into(), json!(node.sprite));
    object.insert("additive".into(), json!(node.additive.unwrap_or(false)));
    object.insert("animationFrame".into(), Value::Null);
    object.insert("animationFrameTexturePath".into(), Value::Null);
    object.insert(
        "dof".into(),
        json!({ "texturePath": "", "level": 0, "opacity": 1.0 }),
    );
    object.insert(
        "lod".into(),
        json!({ "texturePath": "", "level": 0, "opacity": 1.0 }),
    );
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

fn create_beatmap(value: &Value) -> Result<Value, String> {
    let request: BeatmapCreateRequest = parse(value)?;
    let beatmap = osb_api::Beatmap {
        format_version: request.format_version,
        id: request.id,
        audio_filename: request.audio_filename,
        title: request.title,
        artist: request.artist,
        creator: request.creator,
        version: request.version,
        mode: request.mode,
        approach_rate: request.approach_rate,
        circle_size: request.circle_size,
        overall_difficulty: request.overall_difficulty,
        hp_drain_rate: request.hp_drain_rate,
        slider_multiplier: request.slider_multiplier,
        slider_tick_rate: request.slider_tick_rate,
        stack_leniency: request.stack_leniency,
        background_path: request.background_path,
        bookmarks: request.bookmarks,
        breaks: request.breaks,
        combo_colors: request.combo_colors,
        timing_points: request.timing_points,
        hit_objects: request.hit_objects,
    };
    serde_json::to_value(beatmap).map_err(|error| error.to_string())
}

fn create_control_point(value: &Value) -> Result<Value, String> {
    let request: ControlPointCreateRequest = parse(value)?;
    let bpm = if request.beat_duration > 0.0 {
        60000.0 / request.beat_duration
    } else {
        0.0
    };
    let point = osb_api::ControlPoint {
        time: request.time,
        beat_duration: request.beat_duration,
        speed_multiplier: request.speed_multiplier,
        bpm,
        beat_per_measure: request.beat_per_measure,
        sample_set: request.sample_set,
        custom_sample_set: request.custom_sample_set,
        volume: request.volume,
        timing_change: request.timing_change,
        is_kiai: request.is_kiai,
        omit_first_bar_line: request.omit_first_bar_line,
        effect_flags: request.effect_flags,
    };
    serde_json::to_value(point).map_err(|error| error.to_string())
}

fn configure_2d(value: &Value) -> Result<Value, String> {
    let mut object_value = target(value, "object")
        .cloned()
        .unwrap_or_else(|| json!({}));
    let object = object_value
        .as_object_mut()
        .ok_or("object must be an object")?;
    for key in [
        "name",
        "layer",
        "exclude",
        "dofDisabled",
        "lodDisabled",
        "commandSplitThreshold",
        "dofLevel",
        "lodLevel",
        "origin",
        "additive",
        "flipH",
        "flipV",
    ] {
        if let Some(field) = value.get(key) {
            object.insert(key.to_string(), field.clone());
        }
    }
    let transform = object
        .entry("transform")
        .or_insert_with(|| json!({}))
        .as_object_mut()
        .ok_or("transform must be an object")?;
    for key in [
        "position", "scale", "rotation", "opacity", "color", "anchor",
    ] {
        if let Some(field) = value.get(key) {
            let vec = match key {
                "position" | "scale" | "anchor" => {
                    let v = field;
                    vec![
                        v.get("x").and_then(Value::as_f64).unwrap_or(0.0),
                        v.get("y").and_then(Value::as_f64).unwrap_or(0.0),
                    ]
                }
                "color" => vec![
                    field.get("r").and_then(Value::as_f64).unwrap_or(1.0),
                    field.get("g").and_then(Value::as_f64).unwrap_or(1.0),
                    field.get("b").and_then(Value::as_f64).unwrap_or(1.0),
                    field.get("a").and_then(Value::as_f64).unwrap_or(1.0),
                ],
                _ => vec![field.as_f64().unwrap_or(0.0)],
            };
            transform.insert(
                key.to_string(),
                json!({ "keys": [{ "time": 0.0, "value": vec }] }),
            );
        }
    }
    let leaf_key = ["sprite", "line", "triangle", "mesh"]
        .into_iter()
        .find(|key| object.contains_key(*key));
    let texture_path = value.get("texturePath").and_then(Value::as_str);
    let leaf_key = match (leaf_key, texture_path) {
        (Some(key), _) => Some(key),
        (None, Some(_)) => {
            object.insert(
                "sprite".into(),
                json!({ "texturePath": "", "origin": "Centre", "commands": [] }),
            );
            Some("sprite")
        }
        (None, None) => None,
    };
    if let Some(leaf_key) = leaf_key {
        if let Some(leaf) = object.get_mut(leaf_key).and_then(Value::as_object_mut) {
            for key in [
                "texturePath",
                "origin",
                "additive",
                "start",
                "end",
                "thickness",
                "points",
                "vertices",
                "faces",
                "materials",
                "bitmapSize",
            ] {
                if let Some(field) = value.get(key) {
                    leaf.insert(key.to_string(), field.clone());
                }
            }
        }
    }
    Ok(object_value)
}

fn configure_3d(value: &Value) -> Result<Value, String> {
    let mut object_value = target(value, "object")
        .cloned()
        .unwrap_or_else(|| json!({}));
    let object = object_value
        .as_object_mut()
        .ok_or("object must be an object")?;
    for key in [
        "name",
        "layer",
        "exclude",
        "dofDisabled",
        "lodDisabled",
        "commandSplitThreshold",
        "sprite",
        "texturePath",
        "origin",
        "additive",
        "zDepth",
        "sortIndex",
        "sorter",
        "drawBelowParent",
        "childrenInheritLayer",
        "dofLevel",
        "lodLevel",
        "position",
        "scale",
        "rotation",
        "rotationX",
        "rotationY",
        "rotationZ",
        "orientation",
        "pivot",
        "dimensions",
        "opacity",
        "color",
        "start",
        "end",
        "thickness",
        "points",
        "vertices",
        "faces",
        "materials",
        "bitmapSize",
        "frames",
        "frameDelay",
        "loopType",
        "rotationMode",
    ] {
        if let Some(field) = value.get(key) {
            let mapped = if key == "texturePath" { "sprite" } else { key };
            object.insert(mapped.to_string(), field.clone());
        }
    }
    Ok(object_value)
}

fn add_child(value: &Value, dimension: u8, multiple: bool) -> String {
    let object = target(value, "object")
        .or_else(|| value.get("object"))
        .cloned()
        .unwrap_or_else(|| json!({}));
    let request = if dimension == 2 {
        if multiple {
            json!({ "node": object, "children": value.get("children").cloned().unwrap_or(json!([])) })
        } else {
            json!({ "node": object, "child": value.get("child").cloned().unwrap_or(Value::Null) })
        }
    } else if multiple {
        json!({ "node": object, "children": value.get("children").cloned().unwrap_or(json!([])) })
    } else {
        json!({ "node": object, "child": value.get("child").cloned().unwrap_or(Value::Null) })
    };
    if dimension == 2 {
        if multiple {
            crate::scene_ops::node2d_add_children(&request)
        } else {
            crate::scene_ops::node2d_add_child(&request)
        }
    } else if multiple {
        crate::scene_ops::node3d_add_children(&request)
    } else {
        crate::scene_ops::node3d_add_child(&request)
    }
}

fn remove_child(value: &Value, dimension: u8, multiple: bool) -> String {
    let mut object = target(value, "object")
        .or_else(|| value.get("object"))
        .cloned()
        .unwrap_or_else(|| json!({}));
    let Some(children) = object.get_mut("children").and_then(Value::as_array_mut) else {
        return to_json(&object);
    };
    let mut indexes: Vec<usize> = if multiple {
        value
            .get("indexes")
            .and_then(Value::as_array)
            .map(|items| {
                items
                    .iter()
                    .filter_map(Value::as_u64)
                    .map(|index| index as usize)
                    .collect()
            })
            .unwrap_or_default()
    } else {
        value
            .get("index")
            .and_then(Value::as_u64)
            .map(|index| vec![index as usize])
            .unwrap_or_default()
    };
    indexes.sort_unstable();
    indexes.dedup();
    for index in indexes.into_iter().rev() {
        if index < children.len() {
            children.remove(index);
        }
    }
    if dimension == 2 {
        if let Ok(mut node) = serde_json::from_value::<Node2d>(object.clone()) {
            node.reindex_children();
            object = serde_json::to_value(node).unwrap_or(object);
        }
    } else if let Ok(mut node) = serde_json::from_value::<Node3d>(object.clone()) {
        node.reindex_children();
        object = serde_json::to_value(node).unwrap_or(object);
    }
    to_json(&object)
}

fn string_result(value: impl Into<String>) -> String {
    to_json(&osb_api::StringResult {
        value: value.into(),
    })
}

fn optional_string_result(value: Option<String>) -> String {
    to_json(&OptionalStringResult { value })
}

fn vector2_result(value: [f64; 2]) -> String {
    to_json(&osb_api::Vector2Result {
        value: osb_api::Vector2 {
            x: value[0],
            y: value[1],
        },
    })
}

fn vector3_result(value: [f64; 3]) -> String {
    to_json(&osb_api::Vector3Result {
        value: osb_api::Vector3 {
            x: value[0],
            y: value[1],
            z: value[2],
        },
    })
}

fn vector4_result(value: [f64; 4]) -> String {
    to_json(&osb_api::Vector4Result {
        value: osb_api::Vector4 {
            x: value[0],
            y: value[1],
            z: value[2],
            w: value[3],
        },
    })
}

fn scalar_result(value: f64) -> String {
    to_json(&osb_api::ScalarResult { value })
}

fn bool_result(value: bool) -> String {
    to_json(&osb_api::BoolResult { value })
}

fn color_result(color: [f64; 4]) -> String {
    to_json(&osb_api::ColorResult {
        value: osb_api::Color4 {
            r: color[0],
            g: color[1],
            b: color[2],
            a: color[3],
        },
    })
}

fn at_operation(op: &str, value: &Value) -> Option<String> {
    let (tag, name) = op.split_once('.')?;
    if !name.ends_with("At") {
        return None;
    }
    if matches!(tag, "Camera2d" | "Camera3d" | "Scene2d" | "Scene3d") {
        return None;
    }
    let is3d = tag.ends_with("3d");
    let is_runtime_tag = matches!(
        tag,
        "Object2d"
            | "Object3d"
            | "Node2d"
            | "Node3d"
            | "Sprite2d"
            | "Sprite3d"
            | "Line2d"
            | "Line3d"
            | "Triangle2d"
            | "Triangle3d"
            | "Mesh2d"
            | "Mesh3d"
            | "Animation"
            | "Animation2d"
            | "Animation3d"
    );
    let Some(object) = target(value, "object").or_else(|| value.get("node")) else {
        return is_runtime_tag.then(|| error_json("missing or invalid runtime object request"));
    };
    if is3d {
        let node: Node3d = match serde_json::from_value(object.clone()) {
            Ok(node) => node,
            Err(_) if is_runtime_tag => {
                return Some(error_json("missing or invalid runtime object request"))
            }
            Err(_) => return None,
        };
        let time = value.get("time").and_then(Value::as_f64).unwrap_or(0.0);
        let state = node3d_state(&node, time);
        let axis_scalar = |field: &str, axis: &str| -> String {
            scalar_result(state[field][axis].as_f64().unwrap_or(if field == "scale" {
                1.0
            } else {
                0.0
            }))
        };
        let result = match name {
            "positionAt" => vector3_result(vector3_field(&state, "position")),
            "scaleAt" => vector3_result(vector3_field(&state, "scale")),
            "anchorAt" => vector3_result([0.0, 0.0, 0.0]),
            "worldPositionAt" => vector3_result(vector3_field(&state, "worldPosition")),
            "worldScaleAt" => vector3_result(vector3_field(&state, "worldScale")),
            "worldAnchorAt" => vector3_result([0.0, 0.0, 0.0]),
            "positionXAt" => axis_scalar("position", "x"),
            "positionYAt" => axis_scalar("position", "y"),
            "positionZAt" => axis_scalar("position", "z"),
            "scaleXAt" => axis_scalar("scale", "x"),
            "scaleYAt" => axis_scalar("scale", "y"),
            "scaleZAt" => axis_scalar("scale", "z"),
            "anchorXAt" => axis_scalar("anchor", "x"),
            "anchorYAt" => axis_scalar("anchor", "y"),
            "anchorZAt" => axis_scalar("anchor", "z"),
            "dimensionsAt" | "worldDimensionsAt" => {
                vector3_result(vector3_field(&state, "dimensions"))
            }
            "rotationAt" => vector3_result(vector3_field(&state, "rotation")),
            "rotationXAt" => axis_scalar("rotation", "x"),
            "rotationYAt" => axis_scalar("rotation", "y"),
            "rotationZAt" => axis_scalar("rotation", "z"),
            "worldRotationAt" => vector3_result(vector3_field(&state, "worldRotation")),
            "orientationAt" => {
                let orientation = &state["orientation"];
                vector4_result([
                    orientation["x"].as_f64().unwrap_or(0.0),
                    orientation["y"].as_f64().unwrap_or(0.0),
                    orientation["z"].as_f64().unwrap_or(0.0),
                    orientation["w"].as_f64().unwrap_or(1.0),
                ])
            }
            "opacityAt" | "worldOpacityAt" => scalar_result(
                state[if name == "opacityAt" {
                    "opacity"
                } else {
                    "worldOpacity"
                }]
                .as_f64()
                .or_else(|| state["opacity"].as_f64())
                .unwrap_or(1.0),
            ),
            "zDepthAt" | "worldZDepthAt" => scalar_result(state["zDepth"].as_f64().unwrap_or(0.0)),
            "thicknessAt" => scalar_result(state["thickness"].as_f64().unwrap_or(0.0)),
            "startAt" => vector3_result(vector3_field(&state, "start")),
            "endAt" => vector3_result(vector3_field(&state, "end")),
            "colorAt" | "worldColorAt" => {
                let key = if name == "colorAt" {
                    "color"
                } else {
                    "worldColor"
                };
                let color = if state[key].is_object() {
                    &state[key]
                } else {
                    &state["color"]
                };
                color_result([
                    color["r"].as_f64().unwrap_or(1.0),
                    color["g"].as_f64().unwrap_or(1.0),
                    color["b"].as_f64().unwrap_or(1.0),
                    color["a"].as_f64().unwrap_or(1.0),
                ])
            }
            "texturePathAt" => string_result(state["texturePath"].as_str().unwrap_or(&node.sprite)),
            "additiveAt" => bool_result(
                state["additive"]
                    .as_bool()
                    .unwrap_or(node.additive.unwrap_or(false)),
            ),
            "frameAt" | "animationFrameAt" => to_json(&osb_api::IntResult { value: 0 }),
            "animationFrameTexturePathAt" => optional_string_result(Some(node.sprite.clone())),
            "dofAt" => to_json(&DOFSpriteInfo::default()),
            "lodAt" => to_json(&LODSpriteInfo::default()),
            "verticesAt" => to_json(&osb_api::Vector3ListResult {
                value: node.vertices.clone(),
            }),
            "pointsAt" => {
                if !node.points.is_empty() {
                    let points: Vec<osb_api::Vector2> = node
                        .points
                        .iter()
                        .filter_map(|keys| {
                            keys.first().map(|key| osb_api::Vector2 {
                                x: key.value[0],
                                y: key.value[1],
                            })
                        })
                        .collect();
                    to_json(&osb_api::PointListResult { points })
                } else {
                    let points: Vec<osb_api::Vector2> = node
                        .vertices
                        .iter()
                        .map(|vertex| osb_api::Vector2 {
                            x: vertex.x,
                            y: vertex.y,
                        })
                        .collect();
                    to_json(&osb_api::PointListResult { points })
                }
            }
            "facesAt" => to_json(&MeshFacesResult {
                faces: node.faces.clone(),
            }),
            "materialsAt" => to_json(&MeshMaterialsResult {
                materials: node.materials.clone(),
            }),
            _ => return None,
        };
        return Some(result);
    }
    let node: Node2d = match serde_json::from_value(object.clone()) {
        Ok(node) => node,
        Err(_) if is_runtime_tag => {
            return Some(error_json("missing or invalid runtime object request"))
        }
        Err(_) => return None,
    };
    let time = value.get("time").and_then(Value::as_f64).unwrap_or(0.0);
    let state = node2d_state(&node, time);
    let axis2_scalar = |field: &str, axis: &str| -> String {
        scalar_result(state[field][axis].as_f64().unwrap_or(0.0))
    };
    let result = match name {
        "positionAt" | "scaleAt" | "anchorAt" | "worldPositionAt" | "worldScaleAt"
        | "worldAnchorAt" => {
            let field = match name {
                "positionAt" | "worldPositionAt" => "position",
                "scaleAt" | "worldScaleAt" => "scale",
                _ => "anchor",
            };
            let vector = state[field].clone();
            vector2_result([
                vector["x"].as_f64().unwrap_or(0.0),
                vector["y"].as_f64().unwrap_or(0.0),
            ])
        }
        "positionXAt" => axis2_scalar("position", "x"),
        "positionYAt" => axis2_scalar("position", "y"),
        "scaleXAt" => axis2_scalar("scale", "x"),
        "scaleYAt" => axis2_scalar("scale", "y"),
        "anchorXAt" => axis2_scalar("anchor", "x"),
        "anchorYAt" => axis2_scalar("anchor", "y"),
        "rotationAt" | "worldRotationAt" => {
            scalar_result(state["rotation"].as_f64().unwrap_or(0.0))
        }
        "rotationXAt" | "rotationYAt" => scalar_result(state["rotation"].as_f64().unwrap_or(0.0)),
        "orientationAt" => {
            let rotation = state["rotation"].as_f64().unwrap_or(0.0);
            let quaternion = osb_api::Quaternion::from_euler_angles(0.0, 0.0, rotation);
            vector4_result([quaternion.x, quaternion.y, quaternion.z, quaternion.w])
        }
        "opacityAt" | "worldOpacityAt" => scalar_result(state["opacity"].as_f64().unwrap_or(1.0)),
        "thicknessAt" => scalar_result(state["thickness"].as_f64().unwrap_or(0.0)),
        "startAt" | "endAt" => {
            let vector = state[name.trim_end_matches("At")].clone();
            vector2_result([
                vector["x"].as_f64().unwrap_or(0.0),
                vector["y"].as_f64().unwrap_or(0.0),
            ])
        }
        "colorAt" | "worldColorAt" => {
            let color = state["color"].clone();
            color_result([
                color["r"].as_f64().unwrap_or(1.0),
                color["g"].as_f64().unwrap_or(1.0),
                color["b"].as_f64().unwrap_or(1.0),
                color["a"].as_f64().unwrap_or(1.0),
            ])
        }
        "texturePathAt" => string_result(state["texturePath"].as_str().unwrap_or("")),
        "additiveAt" => bool_result(state["additive"].as_bool().unwrap_or(false)),
        "frameAt" | "animationFrameAt" => to_json(&osb_api::IntResult { value: 0 }),
        "animationFrameTexturePathAt" => {
            optional_string_result(state["texturePath"].as_str().map(str::to_string))
        }
        "dofAt" => to_json(&DOFSpriteInfo::default()),
        "lodAt" => to_json(&LODSpriteInfo::default()),
        "pointsAt" | "verticesAt" => {
            let points = node
                .triangle
                .as_ref()
                .map(|triangle| {
                    triangle
                        .points
                        .iter()
                        .filter_map(|channel| channel.keys.first())
                        .map(|key| osb_api::Vector2 {
                            x: key.value.first().copied().unwrap_or(0.0),
                            y: key.value.get(1).copied().unwrap_or(0.0),
                        })
                        .collect()
                })
                .or_else(|| node.mesh.as_ref().map(|mesh| mesh.vertices.clone()))
                .unwrap_or_default();
            to_json(&osb_api::PointListResult { points })
        }
        "facesAt" => to_json(&MeshFacesResult {
            faces: node
                .mesh
                .as_ref()
                .map(|mesh| mesh.faces.clone())
                .unwrap_or_default(),
        }),
        "materialsAt" => to_json(&MeshMaterialsResult {
            materials: node
                .mesh
                .as_ref()
                .map(|mesh| mesh.materials.clone())
                .unwrap_or_default(),
        }),
        _ => return None,
    };
    Some(result)
}

fn scene2d_info(scene: &osb_api::Scene2d) -> Value {
    let root = retain_keys(node2d_info(&scene.root), &info_keys("Node2d"));
    let mut info = root.clone();
    if let Some(object) = info.as_object_mut() {
        object.insert("sceneIndex".into(), json!(scene.index));
        object.insert("root".into(), root);
        object.insert("timelineCount".into(), json!(scene.timelines.len()));
        object.insert("startTime".into(), json!(scene.start_time));
        object.insert("endTime".into(), json!(scene.end_time));
    }
    retain_keys(info, &info_keys("Scene2d"))
}

fn scene3d_info(scene: &osb_api::Scene3d) -> Value {
    let nodes: Vec<Value> = scene
        .nodes
        .iter()
        .map(|node| retain_keys(node3d_info(node), &info_keys("Node3d")))
        .collect();
    let info = json!({
        "index": 0,
        "name": scene.name,
        "layer": null,
        "exclude": false,
        "dofDisabled": false,
        "lodDisabled": false,
        "commandSplitThreshold": 0.0,
        "children": nodes,
        "sceneIndex": scene.index,
        "nodes": nodes,
        "timelineCount": scene.timelines.len(),
        "options": scene.options,
    });
    retain_keys(info, &info_keys("Scene3d"))
}

fn configure_scene2d(value: &Value) -> Result<Value, String> {
    let raw = value
        .get("scene")
        .or_else(|| value.get("object"))
        .cloned()
        .unwrap_or_else(|| json!({}));
    let mut scene: osb_api::Scene2d = serde_json::from_value(raw).unwrap_or_default();
    let root_json = serde_json::to_value(&scene.root).map_err(|error| error.to_string())?;
    let mut request = value.clone();
    if let Some(object) = request.as_object_mut() {
        object.insert("object".into(), root_json);
        object.remove("scene");
    }
    let configured = configure_2d(&request)?;
    scene.root = serde_json::from_value(configured).unwrap_or(scene.root);
    scene.reindex_nodes();
    Ok(scene2d_info(&scene))
}

fn configure_scene3d(value: &Value) -> Result<Value, String> {
    let raw = value
        .get("scene")
        .or_else(|| value.get("object"))
        .cloned()
        .unwrap_or_else(|| json!({}));
    let mut scene: osb_api::Scene3d = serde_json::from_value(raw).unwrap_or_default();
    if let Some(name) = value.get("name") {
        scene.name = serde_json::from_value(name.clone()).unwrap_or(scene.name);
    }
    if let Some(index) = value.get("index") {
        scene.index = serde_json::from_value(index.clone()).unwrap_or(scene.index);
    }
    Ok(scene3d_info(&scene))
}

fn info_operation(tag: &str, value: &Value) -> Option<String> {
    let is3d = tag.ends_with("3d");
    match tag {
        "Scene2d" => {
            let scene: osb_api::Scene2d = parse(value.get("scene")?).ok()?;
            Some(to_json(&scene2d_info(&scene)))
        }
        "Scene3d" => {
            let scene: osb_api::Scene3d = parse(value.get("scene")?).ok()?;
            Some(to_json(&scene3d_info(&scene)))
        }
        "Camera2d" => {
            let camera: osb_api::Camera2d = parse(value.get("camera")?).ok()?;
            let info = json!({
                "index": 0,
                "name": camera.name,
                "layer": null,
                "exclude": false,
                "dofDisabled": false,
                "lodDisabled": false,
                "commandSplitThreshold": 0.0,
                "children": [],
                "cameraIndex": camera.index,
                "zoom": { "x": 1.0, "y": 1.0 },
                "timeline": camera.timeline,
            });
            Some(to_json(&info))
        }
        "Camera3d" => {
            let camera: osb_api::Camera3d = parse(value.get("camera")?).ok()?;
            let info = json!({
                "index": 0,
                "name": camera.name,
                "layer": null,
                "exclude": false,
                "dofDisabled": false,
                "lodDisabled": false,
                "commandSplitThreshold": 0.0,
                "children": [],
                "cameraIndex": camera.index,
                "kind": camera.kind,
                "timeline": camera.timeline,
            });
            Some(to_json(&info))
        }
        _ if is3d => {
            let object = target(value, "object")?;
            let node: Node3d = parse(object).ok()?;
            let info = apply_object_flags(node3d_info(&node), object);
            let info = retain_keys(info, &info_keys(tag));
            let info = apply_object_tag_metadata(tag, info, &Node2d::default(), Some(&node), false);
            Some(to_json(&info))
        }
        _ => {
            let object = target(value, "object")?;
            let node: Node2d = parse(object).ok()?;
            let info = apply_object_flags(node2d_info(&node), object);
            let info = retain_keys(info, &info_keys(tag));
            let info = apply_object_tag_metadata(tag, info, &node, None, false);
            Some(to_json(&info))
        }
    }
}

fn state_operation(tag: &str, value: &Value) -> Option<String> {
    let object = target(value, "object").or_else(|| value.get("camera"));
    let time = value.get("time").and_then(Value::as_f64).unwrap_or(0.0);
    if tag == "Scene2d" {
        let raw = value.get("scene")?;
        let scene: osb_api::Scene2d = parse(raw).ok()?;
        let state = apply_state_flags(node2d_state(&scene.root, time), raw);
        return Some(to_json(&retain_keys(state, &object_state_keys(tag))));
    }
    if tag == "Scene3d" {
        let raw = value.get("scene")?;
        let _ = parse::<osb_api::Scene3d>(raw).ok()?;
        let state = apply_state_flags(node3d_state(&Node3d::default(), time), raw);
        return Some(to_json(&retain_keys(state, &object_state_keys(tag))));
    }
    if tag == "Camera2d" {
        let raw = object?;
        let camera: osb_api::Camera2d = parse(raw).ok()?;
        let node = Node2d {
            index: camera.index.unwrap_or(0).max(0) as usize,
            name: camera.name,
            transform: Some(Transform2d {
                position: camera.position,
                rotation: camera.rotation,
                opacity: camera.opacity,
                color: camera.color,
                anchor: camera.anchor,
                ..Default::default()
            }),
            timeline: camera.timeline,
            children: camera.children,
            ..Default::default()
        };
        let state = apply_state_flags(node2d_state(&node, time), raw);
        let state = retain_keys(state, &object_state_keys(tag));
        return Some(to_json(&state));
    }
    if tag == "Camera3d" {
        let raw = object?;
        let camera: osb_api::Camera3d = parse(raw).ok()?;
        let node = Node3d {
            index: camera.index.unwrap_or(0).max(0) as usize,
            name: camera.name,
            position: camera.position,
            scale: camera.scale,
            z_depth: camera.z_depth,
            color: camera.color,
            opacity: camera.opacity,
            timeline: camera.timeline,
            children: camera.children,
            ..Default::default()
        };
        let state = apply_state_flags(node3d_state(&node, time), raw);
        let state = retain_keys(state, &object_state_keys(tag));
        return Some(to_json(&state));
    }
    if tag.ends_with("3d") {
        let raw = object?;
        let node: Node3d = parse(raw).ok()?;
        let mut base: Value = node3d_state(&node, time);
        base = apply_state_flags(base, raw);
        if let (Some(base_obj), Some(raw_obj)) = (base.as_object_mut(), raw.as_object()) {
            let texture = raw_obj
                .get("sprite")
                .or_else(|| raw_obj.get("texturePath"))
                .and_then(Value::as_str)
                .unwrap_or(node.sprite.as_str());
            base_obj.insert("texturePath".into(), json!(texture));
            if let Some(additive) = raw_obj.get("additive") {
                base_obj.insert("additive".into(), additive.clone());
            } else if let Some(additive) = node.additive {
                base_obj.insert("additive".into(), json!(additive));
            }
        }
        let base = retain_keys(base, &object_state_keys(tag));
        let base = apply_object_tag_metadata(tag, base, &Node2d::default(), Some(&node), true);
        return Some(to_json(&base));
    }
    let raw = object?;
    let node: Node2d = parse(raw).ok()?;
    let state = apply_state_flags(node2d_state(&node, time), raw);
    let state = retain_keys(state, &object_state_keys(tag));
    let state = apply_object_tag_metadata(tag, state, &node, None, true);
    Some(to_json(&state))
}

fn vector3_field(state: &Value, key: &str) -> [f64; 3] {
    let value = &state[key];
    [
        value["x"].as_f64().unwrap_or(0.0),
        value["y"].as_f64().unwrap_or(0.0),
        value["z"].as_f64().unwrap_or(0.0),
    ]
}

fn vector2_field(state: &Value, key: &str) -> [f64; 2] {
    let value = &state[key];
    [
        value["x"].as_f64().unwrap_or(0.0),
        value["y"].as_f64().unwrap_or(0.0),
    ]
}

fn camera_at(tag: &str, name: &str, value: &Value) -> String {
    let is3d = tag.ends_with("3d");
    let state_text = match state_operation(tag, value) {
        Some(state_text) => state_text,
        None => return error_json("missing camera"),
    };
    let state: Value = match serde_json::from_str(&state_text) {
        Ok(state) => state,
        Err(error) => return error_json(&error.to_string()),
    };
    match name {
        "positionAt" => {
            if is3d {
                vector3_result(vector3_field(&state, "position"))
            } else {
                vector2_result(vector2_field(&state, "position"))
            }
        }
        "anchorAt" => {
            if is3d {
                vector3_result([0.0, 0.0, 0.0])
            } else {
                vector2_result(vector2_field(&state, "anchor"))
            }
        }
        "worldPositionAt" => {
            if is3d {
                vector3_result(vector3_field(&state, "worldPosition"))
            } else {
                vector2_result(vector2_field(&state, "worldPosition"))
            }
        }
        "rotationAt" => {
            if is3d {
                vector3_result(vector3_field(&state, "rotation"))
            } else {
                scalar_result(state["rotation"].as_f64().unwrap_or(0.0))
            }
        }
        "opacityAt" | "worldOpacityAt" => {
            let key = if name == "opacityAt" {
                "opacity"
            } else {
                "worldOpacity"
            };
            scalar_result(
                state[key]
                    .as_f64()
                    .or_else(|| state["opacity"].as_f64())
                    .unwrap_or(1.0),
            )
        }
        "colorAt" | "worldColorAt" => {
            let key = if name == "colorAt" {
                "color"
            } else {
                "worldColor"
            };
            let color = if state[key].is_object() {
                &state[key]
            } else {
                &state["color"]
            };
            color_result([
                color["r"].as_f64().unwrap_or(1.0),
                color["g"].as_f64().unwrap_or(1.0),
                color["b"].as_f64().unwrap_or(1.0),
                color["a"].as_f64().unwrap_or(1.0),
            ])
        }
        "zoomAt" => vector2_result([1.0, 1.0]),
        "worldRotationAt" => {
            if is3d {
                vector3_result(vector3_field(&state, "worldRotation"))
            } else {
                scalar_result(state["worldRotation"].as_f64().unwrap_or(0.0))
            }
        }
        "zDepthAt" => scalar_result(state["zDepth"].as_f64().unwrap_or(0.0)),
        "rotationXAt" | "rotationYAt" | "rotationZAt" => scalar_result(0.0),
        _ => error_json("unknown camera operation"),
    }
}

fn retain_keys(value: Value, keys: &[&str]) -> Value {
    match value {
        Value::Object(mut map) => {
            map.retain(|key, _| keys.contains(&key.as_str()));
            Value::Object(map)
        }
        other => other,
    }
}

fn is_animation_tag(tag: &str) -> bool {
    tag.starts_with("Animation")
}

fn object_state_keys(tag: &str) -> Vec<&'static str> {
    const BASE_2D: &[&str] = &[
        "anchor",
        "color",
        "dofDisabled",
        "dofLevel",
        "lodDisabled",
        "lodLevel",
        "opacity",
        "position",
        "rotation",
        "scale",
    ];
    const WORLD_2D: &[&str] = &[
        "origin",
        "worldAnchor",
        "worldAnchor",
        "worldColor",
        "worldOpacity",
        "worldPosition",
        "worldRotation",
        "worldScale",
    ];
    const SPRITE_2D: &[&str] = &["texturePath", "additive", "dof", "lod"];
    const BASE_3D: &[&str] = &[
        "color",
        "determinant",
        "dofDisabled",
        "dofLevel",
        "lodDisabled",
        "lodLevel",
        "opacity",
        "position",
        "rotation",
        "rotationBefore",
        "rotationXyz",
        "scale",
        "time",
        "worldTransform",
        "zDepth",
    ];
    const WORLD_3D: &[&str] = &[
        "dimensions",
        "origin",
        "sortIndex",
        "sorter",
        "worldPosition",
        "worldRotation",
        "worldScale",
    ];
    const SPRITE_3D: &[&str] = &["texturePath", "additive", "dof", "lod"];
    let mut keys: Vec<&'static str> = match tag {
        "Object2d" | "Scene2d" => BASE_2D.to_vec(),
        "Node2d" => [BASE_2D, WORLD_2D].concat(),
        "Camera2d" => [BASE_2D, WORLD_2D, &["zoom"]].concat(),
        "Sprite2d" => [BASE_2D, WORLD_2D, SPRITE_2D].concat(),
        "Line2d" => [
            BASE_2D,
            WORLD_2D,
            SPRITE_2D,
            &["start", "end", "thickness", "bitmapSize"],
        ]
        .concat(),
        "Triangle2d" => [BASE_2D, WORLD_2D, SPRITE_2D, &["points", "bitmapSize"]].concat(),
        "Mesh2d" => [
            BASE_2D,
            WORLD_2D,
            SPRITE_2D,
            &[
                "vertices",
                "points",
                "faces",
                "materials",
                "textures",
                "shaders",
                "maps",
                "fileType",
                "bitmapSize",
            ],
        ]
        .concat(),
        "Animation2d" => [
            BASE_2D,
            WORLD_2D,
            SPRITE_2D,
            &["animationFrame", "animationFrameTexturePath"],
        ]
        .concat(),
        "Object3d" | "Scene3d" => BASE_3D.to_vec(),
        "Node3d" => [BASE_3D, WORLD_3D].concat(),
        "Camera3d" => [
            BASE_3D,
            WORLD_3D,
            &[
                "viewProjection",
                "aspectRatio",
                "focusDistance",
                "resolutionScale",
                "nearClip",
                "nearFade",
                "farFade",
                "farClip",
                "dofFocus",
                "dofRange",
                "dofMaxBlur",
            ],
        ]
        .concat(),
        "Sprite3d" => [BASE_3D, WORLD_3D, SPRITE_3D].concat(),
        "Line3d" => [
            BASE_3D,
            WORLD_3D,
            SPRITE_3D,
            &["start", "end", "thickness", "bitmapSize"],
        ]
        .concat(),
        "Triangle3d" => [BASE_3D, WORLD_3D, SPRITE_3D, &["points", "bitmapSize"]].concat(),
        "Mesh3d" => [
            BASE_3D,
            WORLD_3D,
            SPRITE_3D,
            &[
                "vertices",
                "points",
                "faces",
                "materials",
                "textures",
                "shaders",
                "maps",
                "fileType",
                "bitmapSize",
            ],
        ]
        .concat(),
        "Animation3d" => [
            BASE_3D,
            WORLD_3D,
            SPRITE_3D,
            &["animationFrame", "animationFrameTexturePath"],
        ]
        .concat(),
        _ => Vec::new(),
    };
    keys.sort_unstable();
    keys.dedup();
    keys
}

fn info_keys(tag: &str) -> Vec<&'static str> {
    const BASE: &[&str] = &[
        "children",
        "commandSplitThreshold",
        "dofDisabled",
        "exclude",
        "index",
        "layer",
        "lodDisabled",
        "name",
    ];
    const NODE_2D: &[&str] = &[
        "anchor",
        "endTime",
        "flipH",
        "flipV",
        "loopCount",
        "opacity",
        "origin",
        "position",
        "rotation",
        "scale",
        "startTime",
        "triggerCount",
    ];
    const SPRITE_2D: &[&str] = &[
        "additive",
        "color",
        "dofSprites",
        "lodSprites",
        "sprite",
        "texturePath",
    ];
    const NODE_3D: &[&str] = &[
        "dimensions",
        "endTime",
        "loopCount",
        "opacity",
        "orientation",
        "origin",
        "pivot",
        "position",
        "rotation",
        "rotationX",
        "rotationY",
        "rotationZ",
        "scale",
        "sortIndex",
        "sorter",
        "startTime",
        "texturePath",
        "triggerCount",
        "zDepth",
    ];
    const SPRITE_3D: &[&str] = &[
        "additive",
        "color",
        "dofSprites",
        "lodSprites",
        "sprite",
        "texturePath",
    ];
    let mut keys: Vec<&'static str> = match tag {
        "Object2d" | "Object3d" => BASE.to_vec(),
        "Node2d" => [BASE, NODE_2D].concat(),
        "Camera2d" => [BASE, NODE_2D, &["cameraIndex", "zoom", "timeline"]].concat(),
        "Scene2d" => [
            BASE,
            &[
                "endTime",
                "root",
                "sceneIndex",
                "startTime",
                "timelineCount",
            ],
        ]
        .concat(),
        "Sprite2d" => [BASE, NODE_2D, SPRITE_2D].concat(),
        "Line2d" => [
            BASE,
            NODE_2D,
            SPRITE_2D,
            &["start", "end", "thickness", "bitmapSize"],
        ]
        .concat(),
        "Triangle2d" => [BASE, NODE_2D, SPRITE_2D, &["points", "bitmapSize"]].concat(),
        "Mesh2d" => [
            BASE,
            NODE_2D,
            SPRITE_2D,
            &[
                "vertices",
                "points",
                "faces",
                "materials",
                "textures",
                "shaders",
                "maps",
                "fileType",
                "bitmapSize",
            ],
        ]
        .concat(),
        "Animation2d" => [BASE, NODE_2D, SPRITE_2D, &["animation"]].concat(),
        "Node3d" => [BASE, NODE_3D].concat(),
        "Camera3d" => [
            BASE,
            NODE_3D,
            &[
                "cameraIndex",
                "kind",
                "target",
                "up",
                "verticalFov",
                "horizontalFov",
                "nearClip",
                "nearFade",
                "farFade",
                "farClip",
                "viewHeight",
                "roll",
                "dofFocus",
                "dofRange",
                "dofMaxBlur",
                "resolution",
                "timeline",
            ],
        ]
        .concat(),
        "Scene3d" => [BASE, &["nodes", "options", "sceneIndex", "timelineCount"]].concat(),
        "Sprite3d" => [BASE, NODE_3D, SPRITE_3D].concat(),
        "Line3d" => [
            BASE,
            NODE_3D,
            SPRITE_3D,
            &[
                "start",
                "end",
                "thickness",
                "startThickness",
                "endThickness",
                "edgeSprite",
                "capSprite",
                "orientedCaps",
                "edgeOverlap",
                "capOverlap",
                "enableStartCap",
                "enableEndCap",
                "bitmapSize",
            ],
        ]
        .concat(),
        "Triangle3d" => [BASE, NODE_3D, SPRITE_3D, &["points", "bitmapSize"]].concat(),
        "Mesh3d" => [
            BASE,
            NODE_3D,
            SPRITE_3D,
            &[
                "vertices",
                "points",
                "faces",
                "materials",
                "textures",
                "shaders",
                "maps",
                "fileType",
                "bitmapSize",
            ],
        ]
        .concat(),
        "Animation3d" => [BASE, NODE_3D, SPRITE_3D, &["animation"]].concat(),
        _ => Vec::new(),
    };
    keys.sort_unstable();
    keys.dedup();
    keys
}

fn apply_object_tag_metadata(
    tag: &str,
    value: Value,
    node: &Node2d,
    node3d: Option<&Node3d>,
    state: bool,
) -> Value {
    let mut object = value;
    if let Some(map) = object.as_object_mut() {
        if is_animation_tag(tag) && !state {
            if tag.ends_with("2d") {
                let sprite = node.sprite.as_ref();
                let animation = sprite.and_then(|sprite| {
                    sprite.frames.map(|frames| {
                        json!({
                            "frames": frames,
                            "frameDelay": sprite.frame_delay.unwrap_or(0.0),
                            "loopType": sprite.loop_type.unwrap_or_default(),
                        })
                    })
                });
                map.insert("animation".into(), animation.unwrap_or(Value::Null));
            } else if let Some(node3d) = node3d {
                let animation = (!node3d.frames.is_empty()).then(|| {
                    json!({
                        "frames": node3d.frames.len() as i32,
                        "frameDelay": node3d.frame_delay.unwrap_or(0.0),
                        "loopType": "loopForever",
                    })
                });
                map.insert("animation".into(), animation.unwrap_or(Value::Null));
            }
        } else {
            map.remove("animation");
        }
        if is_animation_tag(tag) && state {
            let texture_path = map
                .get("texturePath")
                .and_then(Value::as_str)
                .unwrap_or("")
                .to_string();
            map.insert("animationFrame".into(), json!(0));
            map.insert("animationFrameTexturePath".into(), json!(texture_path));
        } else {
            map.remove("animationFrame");
            map.remove("animationFrameTexturePath");
        }
    }
    object
}

/// Dispatches runtime-object value operations.
pub fn dispatch(op: &str, value: &Value) -> Option<String> {
    if let Some(result) = at_operation(op, value) {
        return Some(result);
    }
    let (tag, name) = op.split_once('.')?;
    match (tag, name) {
        ("Generator", "createBeatmap") => Some(match create_beatmap(value) {
            Ok(beatmap) => to_json(&beatmap),
            Err(error) => error_json(&error),
        }),
        ("Generator", "createControlPoint") => Some(match create_control_point(value) {
            Ok(point) => to_json(&point),
            Err(error) => error_json(&error),
        }),
        ("Generator", "createObject2d") => Some(crate::scene_ops::generator_create_node2d(value)),
        ("Generator", "createObject3d") => Some(crate::scene_ops::generator_create_node3d(value)),
        ("Generator", "createSprite2d") => Some(crate::scene_ops::scene2d_create_sprite(value)),
        ("Generator", "createSprite3d") => Some(crate::scene_ops::scene3d_create_sprite(value)),
        ("Generator", "createLine2d") => Some(crate::scene_ops::line2d_create(value)),
        ("Generator", "createLine3d") => Some(crate::scene_ops::line3d_create(value)),
        ("Generator", "createLine3dEx") => Some(crate::scene_ops::line3d_ex_create(value)),
        ("Generator", "createTriangle2d") => Some(crate::scene_ops::triangle2d_create(value)),
        ("Generator", "createTriangle3d") => Some(crate::scene_ops::triangle3d_create(value)),
        ("Generator", "createMesh2d") => Some(crate::scene_ops::mesh2d_create(value)),
        ("Generator", "createMesh3d") => Some(crate::scene_ops::mesh3d_create(value)),
        ("Generator", name) if name.starts_with("get") => {
            let lookup = value
                .get("index")
                .or_else(|| value.get("name"))
                .cloned()
                .unwrap_or(Value::Null);
            let _ = lookup;
            Some(error_json("generator value lookup requires a live runtime"))
        }
        ("Scene2d", "createNode") => Some(crate::scene_ops::generator_create_node2d(value)),
        ("Scene2d", "createSprite") => Some(crate::scene_ops::scene2d_create_sprite(value)),
        ("Scene2d", "createLine") => Some(crate::scene_ops::line2d_create(value)),
        ("Scene2d", "createTriangle") => Some(crate::scene_ops::triangle2d_create(value)),
        ("Scene2d", "createMesh") => Some(crate::scene_ops::mesh2d_create(value)),
        ("Scene2d", "createAnimation") | ("Generator", "createAnimation2d") => {
            Some(crate::scene_ops::scene2d_create_sprite(value))
        }
        ("Scene3d", "createAnimation") | ("Generator", "createAnimation3d") => {
            Some(crate::scene_ops::scene3d_create_sprite(value))
        }
        ("Scene3d", "createNode") => Some(crate::scene_ops::generator_create_node3d(value)),
        ("Scene3d", "createSprite") => Some(crate::scene_ops::scene3d_create_sprite(value)),
        ("Scene3d", "createLine") => Some(crate::scene_ops::line3d_create(value)),
        ("Scene3d", "createTriangle") => Some(crate::scene_ops::triangle3d_create(value)),
        ("Scene3d", "createMesh") => Some(crate::scene_ops::mesh3d_create(value)),
        ("Scene2d", "createCamera2d") | ("Scene3d", "createCamera2d") => {
            Some(to_json(&osb_api::Camera2d {
                name: value
                    .get("name")
                    .and_then(Value::as_str)
                    .map(str::to_string),
                index: value.get("index").and_then(Value::as_i64),
                ..Default::default()
            }))
        }
        ("Scene2d", "createCamera3d") | ("Scene3d", "createCamera3d") => {
            Some(to_json(&osb_api::Camera3d {
                name: value
                    .get("name")
                    .and_then(Value::as_str)
                    .map(str::to_string),
                index: value.get("index").and_then(Value::as_i64),
                ..Default::default()
            }))
        }
        ("Scene2d", "getCamera") | ("Scene3d", "getCamera") => {
            Some(to_json(&osb_api::SceneCameraValue {
                camera2d: Some(osb_api::Camera2d::default()),
                camera3d: None,
            }))
        }
        ("Scene2d", "getCamera2d") | ("Scene3d", "getCamera2d") => {
            Some(to_json(&osb_api::Camera2d::default()))
        }
        ("Scene2d", "getCamera3d") | ("Scene3d", "getCamera3d") => {
            Some(to_json(&osb_api::Camera3d::default()))
        }
        ("Scene2d", name) if name.starts_with("get") => Some(lookup_scene2d(value, name)),
        ("Scene3d", name) if name.starts_with("get") => Some(lookup_scene3d(value, name)),
        ("Object2d", "addChild") => Some(add_child(value, 2, false)),
        ("Object2d", "addChildren") => Some(add_child(value, 2, true)),
        ("Object3d", "addChild") => Some(add_child(value, 3, false)),
        ("Object3d", "addChildren") => Some(add_child(value, 3, true)),
        ("Object2d", "removeChild") => Some(remove_child(value, 2, false)),
        ("Object2d", "removeChildren") => Some(remove_child(value, 2, true)),
        ("Object3d", "removeChild") => Some(remove_child(value, 3, false)),
        ("Object3d", "removeChildren") => Some(remove_child(value, 3, true)),
        ("Object2d", "info")
        | ("Object2d", "setInitialState")
        | ("Object2d", "configure")
        | ("Node2d", "info")
        | ("Node2d", "setInitialState")
        | ("Node2d", "configure")
        | ("Sprite2d", "info")
        | ("Sprite2d", "setInitialState")
        | ("Sprite2d", "configure")
        | ("Line2d", "info")
        | ("Line2d", "setInitialState")
        | ("Line2d", "configure")
        | ("Triangle2d", "info")
        | ("Triangle2d", "setInitialState")
        | ("Triangle2d", "configure")
        | ("Mesh2d", "info")
        | ("Mesh2d", "setInitialState")
        | ("Mesh2d", "configure") => {
            if name == "info" {
                Some(info_operation(tag, value).unwrap_or_else(|| error_json("missing object")))
            } else {
                Some(match configure_2d(value) {
                    Ok(object) => {
                        let node: Node2d =
                            serde_json::from_value(object.clone()).unwrap_or_default();
                        let info = apply_object_flags(node2d_info(&node), &object);
                        let info = retain_keys(info, &info_keys(tag));
                        to_json(&apply_object_tag_metadata(tag, info, &node, None, false))
                    }
                    Err(error) => error_json(&error),
                })
            }
        }
        ("Object3d", "info")
        | ("Object3d", "setInitialState")
        | ("Object3d", "configure")
        | ("Node3d", "info")
        | ("Node3d", "setInitialState")
        | ("Node3d", "configure")
        | ("Sprite3d", "info")
        | ("Sprite3d", "setInitialState")
        | ("Sprite3d", "configure")
        | ("Line3d", "info")
        | ("Line3d", "setInitialState")
        | ("Line3d", "configure")
        | ("Triangle3d", "info")
        | ("Triangle3d", "setInitialState")
        | ("Triangle3d", "configure")
        | ("Mesh3d", "info")
        | ("Mesh3d", "setInitialState")
        | ("Mesh3d", "configure") => {
            if name == "info" {
                Some(info_operation(tag, value).unwrap_or_else(|| error_json("missing object")))
            } else {
                Some(match configure_3d(value) {
                    Ok(object) => {
                        let node: Node3d =
                            serde_json::from_value(object.clone()).unwrap_or_default();
                        let info = apply_object_flags(node3d_info(&node), &object);
                        let info = retain_keys(info, &info_keys(tag));
                        to_json(&apply_object_tag_metadata(
                            tag,
                            info,
                            &Node2d::default(),
                            Some(&node),
                            false,
                        ))
                    }
                    Err(error) => error_json(&error),
                })
            }
        }
        ("Object2d", "stateAt")
        | ("Node2d", "stateAt")
        | ("Sprite2d", "stateAt")
        | ("Line2d", "stateAt")
        | ("Triangle2d", "stateAt")
        | ("Mesh2d", "stateAt") => {
            Some(state_operation(tag, value).unwrap_or_else(|| error_json("missing object")))
        }
        ("Object3d", "stateAt")
        | ("Node3d", "stateAt")
        | ("Sprite3d", "stateAt")
        | ("Line3d", "stateAt")
        | ("Triangle3d", "stateAt")
        | ("Mesh3d", "stateAt") => {
            Some(state_operation(tag, value).unwrap_or_else(|| error_json("missing object")))
        }
        ("Scene2d", "info") | ("Scene2d", "setInitialState") | ("Scene2d", "configure") => {
            if name == "info" {
                Some(
                    info_operation("Scene2d", value).unwrap_or_else(|| error_json("missing scene")),
                )
            } else {
                Some(match configure_scene2d(value) {
                    Ok(info) => to_json(&info),
                    Err(error) => error_json(&error),
                })
            }
        }
        ("Scene3d", "info") | ("Scene3d", "setInitialState") | ("Scene3d", "configure") => {
            if name == "info" {
                Some(
                    info_operation("Scene3d", value).unwrap_or_else(|| error_json("missing scene")),
                )
            } else {
                Some(match configure_scene3d(value) {
                    Ok(info) => to_json(&info),
                    Err(error) => error_json(&error),
                })
            }
        }
        ("Animation2d", "info")
        | ("Animation2d", "setInitialState")
        | ("Animation2d", "configure") => {
            if name == "info" {
                Some(
                    info_operation("Animation2d", value)
                        .unwrap_or_else(|| error_json("missing object")),
                )
            } else {
                Some(match configure_2d(value) {
                    Ok(object) => {
                        let node: Node2d =
                            serde_json::from_value(object.clone()).unwrap_or_default();
                        let info = node2d_info(&node);
                        let info = retain_keys(
                            apply_object_flags(info, &object),
                            &info_keys("Animation2d"),
                        );
                        to_json(&apply_object_tag_metadata(
                            "Animation2d",
                            info,
                            &node,
                            None,
                            false,
                        ))
                    }
                    Err(error) => error_json(&error),
                })
            }
        }
        ("Animation3d", "info")
        | ("Animation3d", "setInitialState")
        | ("Animation3d", "configure") => {
            if name == "info" {
                Some(
                    info_operation("Animation3d", value)
                        .unwrap_or_else(|| error_json("missing object")),
                )
            } else {
                Some(match configure_3d(value) {
                    Ok(object) => {
                        let node: Node3d =
                            serde_json::from_value(object.clone()).unwrap_or_default();
                        let info = node3d_info(&node);
                        let info = retain_keys(
                            apply_object_flags(info, &object),
                            &info_keys("Animation3d"),
                        );
                        to_json(&apply_object_tag_metadata(
                            "Animation3d",
                            info,
                            &Node2d::default(),
                            Some(&node),
                            false,
                        ))
                    }
                    Err(error) => error_json(&error),
                })
            }
        }
        ("Animation2d", "stateAt") | ("Animation3d", "stateAt") => {
            Some(state_operation(tag, value).unwrap_or_else(|| error_json("missing value")))
        }
        (
            "Animation2d",
            "animationFrameAt" | "animationFrameTexturePathAt" | "frameAt" | "texturePathAt",
        )
        | (
            "Animation3d",
            "animationFrameAt" | "animationFrameTexturePathAt" | "frameAt" | "texturePathAt",
        ) => Some(error_json("missing object")),
        ("Animation2d" | "Animation3d", "loopDuration" | "endTime") => {
            let duration = if tag == "Animation2d" {
                let object = target(value, "object")
                    .cloned()
                    .unwrap_or_else(|| json!({}));
                let node: Node2d = serde_json::from_value(object).unwrap_or_default();
                node.sprite
                    .as_ref()
                    .map(|sprite| {
                        sprite.frames.unwrap_or(0) as f64 * sprite.frame_delay.unwrap_or(0.0)
                    })
                    .unwrap_or(0.0)
            } else {
                let object = target(value, "object")
                    .cloned()
                    .unwrap_or_else(|| json!({}));
                let node: Node3d = serde_json::from_value(object).unwrap_or_default();
                node.frames.len() as f64 * node.frame_delay.unwrap_or(0.0)
            };
            Some(scalar_result(duration))
        }
        ("Node2d" | "Node3d", "orientation")
        | (
            "Node2d" | "Node3d",
            "move" | "moveX" | "moveY" | "scale" | "scaleVec" | "rotate" | "anchor" | "parameter"
            | "additive" | "flipH" | "flipV",
        )
        | ("Node2d", "scaleX" | "scaleY" | "rotateX" | "rotateY" | "anchorX" | "anchorY")
        | (
            "Node3d",
            "moveZ" | "scaleX" | "scaleY" | "scaleZ" | "rotateX" | "rotateY" | "rotateZ"
            | "anchorX" | "anchorY" | "anchorZ",
        ) => Some(to_json(&osb_api::OkResult { ok: true })),
        ("Camera2d" | "Camera3d", "dofAt" | "lodAt") => {
            let distance = value.get("distance").and_then(Value::as_f64).unwrap_or(0.0);
            let request = json!({ "world": osb_api::World::default(), "distance": distance });
            Some(if name == "dofAt" {
                crate::world_ops::world_dof_at(&request)
            } else {
                crate::world_ops::world_lod_at(&request)
            })
        }
        ("Scene2d", "stateAt") => {
            Some(state_operation(tag, value).unwrap_or_else(|| error_json("missing value")))
        }
        ("Camera2d", "stateAt") => Some(crate::scene_ops::camera2d_state_at(value)),
        ("Scene3d", "stateAt") => {
            Some(state_operation(tag, value).unwrap_or_else(|| error_json("missing value")))
        }
        ("Camera3d", "stateAt") => Some(crate::scene_ops::camera3d_state_at(value)),
        ("Camera2d", "info") | ("Camera2d", "setInitialState") | ("Camera2d", "configure") => {
            Some(info_operation("Camera2d", value).unwrap_or_else(|| error_json("missing camera")))
        }
        ("Camera3d", "info") | ("Camera3d", "setInitialState") | ("Camera3d", "configure") => {
            Some(info_operation("Camera3d", value).unwrap_or_else(|| error_json("missing camera")))
        }
        ("Object2d", "timeRange") | ("Object3d", "timeRange") => {
            let object = target(value, "object")
                .cloned()
                .unwrap_or_else(|| json!({}));
            let request = json!({ "node": object });
            Some(if tag == "Object2d" {
                crate::scene_ops::node2d_time_range(&request)
            } else {
                crate::scene_ops::node3d_time_range(&request)
            })
        }
        ("Object2d", "parent") | ("Object3d", "parent") => Some(
            parent_operation(tag, value).unwrap_or_else(|| error_json("missing parent request")),
        ),
        ("Object2d" | "Object3d", "isActive") => Some(bool_result(true)),
        ("Object2d" | "Object3d", "setExclude")
        | ("Object2d" | "Object3d", "color")
        | ("Object2d" | "Object3d", "colorHsb")
        | ("Object2d" | "Object3d", "fade") => Some(to_json(&osb_api::OkResult { ok: true })),
        ("Sprite2d", "additive") | ("Sprite3d", "additive") => {
            Some(to_json(&osb_api::OkResult { ok: true }))
        }
        ("Sprite2d", "writeOsb") | ("Sprite3d", "writeOsb") => {
            let object = target(value, "object")
                .cloned()
                .unwrap_or_else(|| json!({}));
            Some(string_result(object.to_string()))
        }
        ("Node2d", name) | ("Node3d", name) if name.starts_with("clear") || name == "setName" => {
            Some(if name == "setName" {
                to_json(&osb_api::OkResult { ok: true })
            } else {
                bool_result(true)
            })
        }
        ("Node2d", "inScreenBounds") | ("Node3d", "inScreenBounds") => Some(bool_result(true)),
        ("Node2d", "endGroup")
        | ("Node3d", "endGroup")
        | ("Node2d", "command")
        | ("Node3d", "command")
        | ("Node2d", "startLoopGroup")
        | ("Node3d", "startLoopGroup")
        | ("Node2d", "startTriggerGroup")
        | ("Node3d", "startTriggerGroup") => Some(to_json(&osb_api::OkResult { ok: true })),
        ("Node2d", "commands") | ("Node3d", "commands") => {
            Some(to_json(&osb_api::SpriteCommandsResult {
                commands: Vec::new(),
                loops: Vec::new(),
                triggers: Vec::new(),
            }))
        }
        ("Node2d", "commandStats") | ("Node3d", "commandStats") => {
            Some(error_json("commandStats is not available for value models"))
        }
        ("Mesh2d", "rotationFlip") => {
            let mut state: Object2dState = value
                .get("state")
                .cloned()
                .and_then(|state| serde_json::from_value(state).ok())
                .unwrap_or_default();
            if value.get("flip").and_then(Value::as_bool).unwrap_or(false) {
                state.rotation = -state.rotation;
            }
            Some(to_json(&state))
        }
        ("Mesh3d", "rotationFlip") => Some(crate::scene_ops::object3d_rotation_flip(value)),
        ("Camera2d", name) if name.ends_with("At") => Some(camera_at(tag, name, value)),
        ("Camera3d", name) if name.ends_with("At") => Some(camera_at(tag, name, value)),
        ("Scene2d" | "Scene3d", name) if name.ends_with("At") => Some(match name {
            "positionAt" | "scaleAt" | "worldPositionAt" | "worldScaleAt" => {
                if tag == "Scene2d" {
                    vector2_result([0.0, 0.0])
                } else {
                    vector3_result([0.0, 0.0, 0.0])
                }
            }
            "rotationAt" | "worldRotationAt" if tag == "Scene3d" => vector3_result([0.0, 0.0, 0.0]),
            "colorAt" | "worldColorAt" => color_result([1.0, 1.0, 1.0, 1.0]),
            _ => scalar_result(0.0),
        }),
        ("Beatmap", "configure") => {
            let mut beatmap = value.get("beatmap").cloned().unwrap_or_else(|| json!({}));
            if let Some(object) = beatmap.as_object_mut() {
                for key in ["audioFilename", "title", "artist", "creator", "version"] {
                    if let Some(field) = value.get(key) {
                        object.insert(key.to_string(), field.clone());
                    }
                }
            }
            Some(to_json(&beatmap))
        }
        ("ControlPoint", "configure") => {
            let mut point = value
                .get("controlPoint")
                .or_else(|| value.get("control_point"))
                .cloned()
                .unwrap_or_else(|| json!({}));
            if let Some(object) = point.as_object_mut() {
                for key in ["time", "volume", "isKiai"] {
                    if let Some(field) = value.get(key) {
                        object.insert(key.to_string(), field.clone());
                    }
                }
            }
            Some(to_json(&point))
        }
        _ => None,
    }
}

fn node2d_matches(candidate: &Node2d, child: &Node2d) -> bool {
    if candidate == child {
        return true;
    }
    candidate.index == child.index
        && candidate.name == child.name
        && candidate.layer == child.layer
        && candidate.sprite.as_ref().map(|sprite| &sprite.texture_path)
            == child.sprite.as_ref().map(|sprite| &sprite.texture_path)
        && candidate.line.as_ref().map(|line| &line.texture_path)
            == child.line.as_ref().map(|line| &line.texture_path)
        && candidate
            .triangle
            .as_ref()
            .map(|triangle| &triangle.texture_path)
            == child
                .triangle
                .as_ref()
                .map(|triangle| &triangle.texture_path)
        && candidate.mesh.as_ref().map(|mesh| &mesh.texture_path)
            == child.mesh.as_ref().map(|mesh| &mesh.texture_path)
}

fn find_parent_2d<'a>(parent: &'a Node2d, child: &Node2d) -> Option<&'a Node2d> {
    for candidate in &parent.children {
        if node2d_matches(candidate, child) {
            return Some(parent);
        }
        if let Some(found) = find_parent_2d(candidate, child) {
            return Some(found);
        }
    }
    None
}

fn node3d_matches(candidate: &Node3d, child: &Node3d) -> bool {
    if candidate == child {
        return true;
    }
    candidate.index == child.index
        && candidate.name == child.name
        && candidate.layer == child.layer
        && candidate.kind == child.kind
        && candidate.sprite == child.sprite
}

fn find_parent_3d<'a>(parent: &'a Node3d, child: &Node3d) -> Option<&'a Node3d> {
    for candidate in &parent.children {
        if node3d_matches(candidate, child) {
            return Some(parent);
        }
        if let Some(found) = find_parent_3d(candidate, child) {
            return Some(found);
        }
    }
    None
}

fn parent_operation(tag: &str, value: &Value) -> Option<String> {
    let request: ParentRequest = parse(value).ok()?;
    if tag == "Object2d" {
        let child = request.child?.node;
        let Some(scene) = request.scene else {
            return Some(to_json(&OptionalObject2dResult { object: None }));
        };
        if node2d_matches(&scene.root, &child) {
            return Some(to_json(&OptionalObject2dResult { object: None }));
        }
        let object =
            find_parent_2d(&scene.root, &child).map(|node| Object2d { node: node.clone() });
        Some(to_json(&OptionalObject2dResult { object }))
    } else {
        let child = request.child3d?.node;
        let Some(scene) = request.scene3d else {
            return Some(to_json(&OptionalObject3dResult { object: None }));
        };
        for node in &scene.nodes {
            if node3d_matches(node, &child) {
                return Some(to_json(&OptionalObject3dResult { object: None }));
            }
            if let Some(parent) = find_parent_3d(node, &child) {
                return Some(to_json(&OptionalObject3dResult {
                    object: Some(Object3d {
                        node: parent.clone(),
                    }),
                }));
            }
        }
        Some(to_json(&OptionalObject3dResult { object: None }))
    }
}

fn lookup_scene2d(value: &Value, name: &str) -> String {
    let Some(scene) = value.get("scene") else {
        return error_json("missing scene");
    };
    let Ok(scene) = serde_json::from_value::<osb_api::Scene2d>(scene.clone()) else {
        return error_json("invalid scene");
    };
    let index = value
        .get("index")
        .and_then(Value::as_u64)
        .map(|i| i as usize);
    let wanted = value.get("name").and_then(Value::as_str);
    let leaf_kind = name.trim_start_matches("get").to_lowercase();
    let mut found: Option<Node2d> = None;
    fn visit(
        node: &Node2d,
        leaf_kind: &str,
        index: Option<usize>,
        wanted: Option<&str>,
        found: &mut Option<Node2d>,
    ) {
        if found.is_some() {
            return;
        }
        let kind_match = match leaf_kind {
            "node" => true,
            "animation" => node
                .sprite
                .as_ref()
                .and_then(|sprite| sprite.frames)
                .is_some(),
            "sprite" => node.sprite.is_some(),
            "line" => node.line.is_some(),
            "triangle" => node.triangle.is_some(),
            "mesh" => node.mesh.is_some(),
            _ => true,
        };
        let index_match = index.is_none_or(|i| node.index == i);
        let name_match = wanted.is_none_or(|n| node.name.as_deref() == Some(n));
        if kind_match && index_match && name_match {
            *found = Some(node.clone());
            return;
        }
        for child in &node.children {
            visit(child, leaf_kind, index, wanted, found);
        }
    }
    visit(&scene.root, &leaf_kind, index, wanted, &mut found);
    match found {
        Some(node) => to_json(&node),
        None => error_json("object not found"),
    }
}

fn lookup_scene3d(value: &Value, name: &str) -> String {
    let Some(scene) = value.get("scene3d") else {
        return error_json("missing scene");
    };
    let Ok(scene) = serde_json::from_value::<osb_api::Scene3d>(scene.clone()) else {
        return error_json("invalid scene");
    };
    let index = value
        .get("index")
        .and_then(Value::as_u64)
        .map(|i| i as usize);
    let wanted = value.get("name").and_then(Value::as_str);
    let leaf_kind = name.trim_start_matches("get").to_lowercase();
    fn visit(
        node: &Node3d,
        leaf_kind: &str,
        index: Option<usize>,
        wanted: Option<&str>,
        found: &mut Option<Node3d>,
    ) {
        if found.is_some() {
            return;
        }
        let kind = format!("{:?}", node.kind).to_lowercase();
        let kind_match = match leaf_kind {
            "node" => true,
            "animation" => !node.frames.is_empty(),
            other => kind.starts_with(other.trim_end_matches('3')),
        };
        let index_match = index.is_none_or(|i| node.index == i);
        let name_match = wanted.is_none_or(|n| node.name.as_deref() == Some(n));
        if kind_match && index_match && name_match {
            *found = Some(node.clone());
            return;
        }
        for child in &node.children {
            visit(child, leaf_kind, index, wanted, found);
        }
    }
    let mut found = None;
    for node in &scene.nodes {
        visit(node, &leaf_kind, index, wanted, &mut found);
        if found.is_some() {
            break;
        }
    }
    match found {
        Some(node) => to_json(&node),
        None => error_json("object not found"),
    }
}
