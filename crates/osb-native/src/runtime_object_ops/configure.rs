#[allow(unused_imports)]
use super::*;

pub(super) fn create_beatmap(value: &Value) -> Result<Value, String> {
    let request: BeatmapCreateRequest = parse(value)?;
    let beatmap = osb_api::Beatmap {
        format_version: request.format_version,
        id: request.id,
        beatmap_set_id: request.beatmap_set_id,
        audio_filename: request.audio_filename,
        audio_lead_in: request.audio_lead_in,
        preview_time: request.preview_time,
        title: request.title,
        title_unicode: request.title_unicode,
        artist: request.artist,
        artist_unicode: request.artist_unicode,
        creator: request.creator,
        version: request.version,
        source: request.source,
        tags: request.tags,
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

pub(super) fn create_control_point(value: &Value) -> Result<Value, String> {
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

pub(crate) fn configure_2d(value: &Value) -> Result<Value, String> {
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
        "dofSprites",
        "lodSprites",
        "origin",
        "activeSpans",
    ] {
        if let Some(field) = value.get(key) {
            object.insert(key.to_string(), field.clone());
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

pub(crate) fn configure_3d(value: &Value) -> Result<Value, String> {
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
        "sortIndex",
        "sorter",
        "drawBelowParent",
        "childrenInheritLayer",
        "activeSpans",
        "dofLevel",
        "lodLevel",
        "dofSprites",
        "lodSprites",
        "start",
        "end",
        "thickness",
        "points",
        "vertices",
        "faces",
        "materials",
        "bitmapSize",
        "startThickness",
        "endThickness",
        "edgeSprite",
        "capSprite",
        "orientedCaps",
        "edgeOverlap",
        "capOverlap",
        "enableStartCap",
        "enableEndCap",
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
    // Static pivot/depth values become single-key timelines on the node.
    if let Some(pivot) = value.get("pivot").filter(|pivot| pivot.is_object()) {
        let axis = |name: &str| pivot.get(name).and_then(Value::as_f64).unwrap_or(0.0);
        object.insert(
            "pivot".into(),
            json!([{ "time": 0.0, "value": [axis("x"), axis("y"), axis("z")] }]),
        );
    }
    if let Some(depth) = value.get("zDepth").and_then(Value::as_f64) {
        object.insert("zDepth".into(), json!([{ "time": 0.0, "value": depth }]));
    }
    Ok(object_value)
}

pub(super) fn add_child(value: &Value, dimension: u8, multiple: bool) -> String {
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

/// `Object2d.getChild` / `Object3d.getChild`: the child node at `index`.
pub(super) fn get_child(value: &Value) -> String {
    let object = target(value, "object").or_else(|| value.get("object"));
    let index = value.get("index").and_then(Value::as_u64).unwrap_or(0) as usize;
    match object
        .and_then(|object| object.get("children"))
        .and_then(Value::as_array)
        .and_then(|children| children.get(index))
    {
        Some(child) => to_json(child),
        None => error_json(&format!("getChild: no child at index {index}")),
    }
}

pub(super) fn remove_child(value: &Value, dimension: u8, multiple: bool) -> String {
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

pub(super) fn configure_scene2d(value: &Value) -> Result<Value, String> {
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

pub(super) fn configure_scene3d(value: &Value) -> Result<Value, String> {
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
