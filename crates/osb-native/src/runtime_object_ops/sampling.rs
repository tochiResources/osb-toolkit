#[allow(unused_imports)]
use super::*;

pub(super) fn at_operation(op: &str, value: &Value) -> Option<String> {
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
        if name.ends_with("EasingAt") {
            if let Some(progress) = easing_at_3d(name, &node, time) {
                return Some(scalar_result(progress));
            }
        }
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
            "dofAt" => to_json(&active_dof_3d(&node).unwrap_or_default()),
            "lodAt" => to_json(&active_lod_3d(&node).unwrap_or_default()),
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
    if name.ends_with("EasingAt") {
        if let Some(progress) = easing_at_2d(name, &node, time) {
            return Some(scalar_result(progress));
        }
    }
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
        "dofAt" => to_json(&active_dof_2d(&node).unwrap_or_default()),
        "lodAt" => to_json(&active_lod_2d(&node).unwrap_or_default()),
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

pub(super) fn vector3_field(state: &Value, key: &str) -> [f64; 3] {
    let value = &state[key];
    [
        value["x"].as_f64().unwrap_or(0.0),
        value["y"].as_f64().unwrap_or(0.0),
        value["z"].as_f64().unwrap_or(0.0),
    ]
}

pub(super) fn vector2_field(state: &Value, key: &str) -> [f64; 2] {
    let value = &state[key];
    [
        value["x"].as_f64().unwrap_or(0.0),
        value["y"].as_f64().unwrap_or(0.0),
    ]
}

pub(super) fn camera_at(tag: &str, name: &str, value: &Value) -> String {
    let is3d = tag.ends_with("3d");
    let state_text = match crate::without_wire_sink(|| state_operation(tag, value)) {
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
