#[allow(unused_imports)]
use super::*;

pub(super) fn scene2d_info(scene: &osb_api::Scene2d) -> Value {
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

pub(super) fn scene3d_info(scene: &osb_api::Scene3d) -> Value {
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

pub(super) fn info_operation(tag: &str, value: &Value) -> Option<String> {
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
            let raw = value
                .get("camera")
                .or_else(|| value.get("object"))
                .or_else(|| value.get("node"))?;
            let mut camera: osb_api::Camera3d = parse(raw).ok()?;
            if let Some(occlusion) = value.get("occlusion") {
                if let Ok(parsed) = serde_json::from_value(occlusion.clone()) {
                    camera.occlusion = Some(parsed);
                }
            }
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
                "occlusion": camera.occlusion,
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

pub(super) fn state_operation(tag: &str, value: &Value) -> Option<String> {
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
            let raw_texture = raw_obj
                .get("sprite")
                .or_else(|| raw_obj.get("texturePath"))
                .and_then(Value::as_str)
                .unwrap_or(node.sprite.as_str());
            let (texture, _) = active_texture_3d(&node, raw_texture);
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

pub(super) fn retain_keys(value: Value, keys: &[&str]) -> Value {
    match value {
        Value::Object(mut map) => {
            map.retain(|key, _| keys.contains(&key.as_str()));
            Value::Object(map)
        }
        other => other,
    }
}

pub(super) fn is_animation_tag(tag: &str) -> bool {
    tag.starts_with("Animation")
}

pub(super) fn object_state_keys(tag: &str) -> Vec<&'static str> {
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

pub(super) fn info_keys(tag: &str) -> Vec<&'static str> {
    const BASE: &[&str] = &[
        "children",
        "commandSplitThreshold",
        "dofDisabled",
        "dofLevel",
        "exclude",
        "index",
        "layer",
        "lodDisabled",
        "lodLevel",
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

pub(super) fn apply_object_tag_metadata(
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
