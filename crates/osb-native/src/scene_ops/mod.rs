//! Scene/object value operations and the generator's scene factories.

use osb_api::scene_ops::{
    Camera2dState, Camera2dStateRequest, Camera3dLinearizeZRequest, Camera3dStateRequest,
    Camera3dToScreenSpaceRequest, GeneratorCamera2dCreateRequest, GeneratorCamera3dCreateRequest,
    Line2dCreateRequest, Line3dCreateRequest, Line3dExCreateRequest, Mesh2dCreateRequest,
    Mesh3dCreateRequest, Node2dAddChildRequest, Node2dAddChildrenRequest, Node2dCreateRequest,
    Node2dTimeRangeRequest, Node3dAddChildRequest, Node3dAddChildrenRequest, Node3dCreateRequest,
    Node3dTimeRangeRequest, Object2dState, Object2dStateRequest, Object3dRotationFlipRequest,
    Object3dState, Object3dStateRequest, SceneCreateRequest, SceneGenerateRequest,
    Sprite2dCreateRequest, Sprite3dCreateRequest, TimeRangeResult, Triangle2dCreateRequest,
    Triangle3dCreateRequest,
};
use osb_api::storyboarding2d::{Line2d, Mesh2d, Triangle2d};
use osb_api::storyboarding3d::{Camera3d, Node3d, Scene3d};
use osb_api::{OsbLayer, OsbOrigin};

fn node_layer_from_handle(handle: u64) -> OsbLayer {
    match handle {
        0 => OsbLayer::Background,
        1 => OsbLayer::Fail,
        2 => OsbLayer::Pass,
        4 => OsbLayer::Overlay,
        _ => OsbLayer::Foreground,
    }
}

fn normalized_node_value(value: &Value) -> Value {
    let mut normalized = value.clone();
    let Some(object) = normalized.as_object_mut() else {
        return normalized;
    };
    let named_layer = value
        .get("layer")
        .and_then(Value::as_str)
        .map(|name| match name {
            "Background" => OsbLayer::Background,
            "Fail" => OsbLayer::Fail,
            "Pass" => OsbLayer::Pass,
            "Foreground" => OsbLayer::Foreground,
            "Overlay" => OsbLayer::Overlay,
            _ => OsbLayer::Foreground,
        });
    if let Some(layer) = named_layer {
        object.insert("layer".to_string(), json!(layer));
    } else if let Some(handle) = value
        .get("layerHandle")
        .or_else(|| value.get("layer_handle"))
        .and_then(Value::as_u64)
    {
        object.insert("layer".to_string(), json!(node_layer_from_handle(handle)));
    }
    normalized
}
use osb_runtime::storyboarding::{Camera2d, Scene2dOptions};
use osb_runtime::storyboarding3d::{
    build_scene_with_camera, input::Bake3dInput, state_of, Camera, Camera3d as RuntimeCamera3d,
    Object3dState as RuntimeObject3dState, World3d,
};
use serde::de::DeserializeOwned;
use serde_json::{json, Value};

use crate::{error_json, to_json};

fn parse<T: DeserializeOwned>(value: &Value) -> Result<T, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

fn time_range(times: &[f64]) -> TimeRangeResult {
    TimeRangeResult {
        start: times.iter().copied().reduce(f64::min),
        end: times.iter().copied().reduce(f64::max),
    }
}

fn collect_times(value: &Value, times: &mut Vec<f64>) {
    match value {
        Value::Object(object) => {
            if let Some(time) = object.get("time").and_then(Value::as_f64) {
                times.push(time);
            }
            for value in object.values() {
                collect_times(value, times);
            }
        }
        Value::Array(items) => {
            for item in items {
                collect_times(item, times);
            }
        }
        _ => {}
    }
}

fn node_json(kind: &str, extra: Value) -> Value {
    let mut object = extra.as_object().cloned().unwrap_or_default();
    object.insert("kind".to_string(), json!(kind));
    Value::Object(object)
}

#[cfg(test)]
mod tests;

mod shapes;
pub use shapes::*;
mod state;
pub use state::*;
mod generator;
pub use generator::*;
mod objects;
pub use objects::*;
