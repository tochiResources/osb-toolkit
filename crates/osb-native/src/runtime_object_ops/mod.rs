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
        ("Scene3d", "createNode") => Some(crate::scene_ops::generator_create_node3d(value)),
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
                occlusion: value
                    .get("occlusion")
                    .cloned()
                    .and_then(|v| serde_json::from_value(v).ok()),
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
        ("Object2d" | "Object3d", "getChild") => Some(get_child(value)),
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
        ("Camera2d", "dofAt") => Some(crate::world_ops::camera2d_dof_at(value)),
        ("Camera2d", "lodAt") => Some(crate::world_ops::camera2d_lod_at(value)),
        ("Camera3d", "dofAt") => Some(crate::world_ops::camera3d_dof_at(value)),
        ("Camera3d", "lodAt") => Some(crate::world_ops::camera3d_lod_at(value)),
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

mod node_state;
pub(crate) use node_state::active_texture_2d;
use node_state::*;
mod configure;
pub(crate) use configure::*;
mod results;
use results::*;
mod sampling;
use sampling::*;
mod easing_at;
use easing_at::*;
mod info;
use info::*;
mod lookup;
use lookup::*;
