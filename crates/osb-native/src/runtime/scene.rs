#[allow(unused_imports)]
use super::*;

pub(super) fn generator_create_world(
    runtime: &mut OsbTKRuntime,
    value: &Value,
    kind: Option<osb_api::scene_ops::DimensionKind>,
) -> String {
    if runtime.world.is_some() {
        return error_response("only one world may be created per generator runtime");
    }
    let request: WorldCreateRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let mut world = crate::world_ops::runtime_world_create(request, kind);
    world.scenes.splice(0..0, runtime.pending_scenes.drain(..));
    runtime.world = Some(world.clone());
    runtime.active_timeline = None;
    runtime.sync_timeline_context();
    to_json(&world)
}

pub(super) fn generator_world(runtime: &OsbTKRuntime) -> String {
    let mut world = runtime.world.clone();
    if let Some(world) = world.as_mut() {
        world.reindex_nodes();
    }
    to_json(&OptionalWorldResult { world })
}

pub(super) fn generator_scenes(runtime: &OsbTKRuntime) -> String {
    let mut scenes = runtime.scenes().to_vec();
    for scene in &mut scenes {
        scene.reindex_nodes();
    }
    to_json(&SceneListResult {
        count: scenes.len(),
        scenes,
    })
}

pub(super) fn generator_create_scene2d(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SceneCreateRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let mut scene = osb_api::Scene2d {
        name: request.name,
        index: request.index,
        ..Default::default()
    };
    scene.reindex_nodes();
    let wrapped = Scene {
        scene2d: Some(scene.clone()),
        scene3d: None,
    };
    if let Some(world) = &mut runtime.world {
        world.scenes.push(wrapped);
    } else {
        runtime.pending_scenes.push(wrapped);
    }
    to_json(&scene)
}

pub(super) fn generator_create_scene3d(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::SceneCreateRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let mut scene = osb_api::Scene3d {
        name: request.name,
        index: request.index,
        ..Default::default()
    };
    scene.reindex_nodes();
    let wrapped = Scene {
        scene2d: None,
        scene3d: Some(scene.clone()),
    };
    if let Some(world) = &mut runtime.world {
        world.scenes.push(wrapped);
    } else {
        runtime.pending_scenes.push(wrapped);
    }
    to_json(&scene)
}

pub(super) fn resolved_node_layer(runtime: &mut OsbTKRuntime, value: &Value) -> Option<OsbLayer> {
    if let Some(handle) = value
        .get("layerHandle")
        .or_else(|| value.get("layer_handle"))
        .and_then(Value::as_u64)
    {
        if let Some(layer) = runtime
            .storyboard
            .layer_handles()
            .into_iter()
            .find(|(candidate, _)| candidate.0 == handle as usize)
            .map(|(_, layer)| layer.osb_layer())
        {
            return Some(layer);
        }
    }
    if let Some(layer) = enum_field::<ApiLayer>(value, "layer") {
        return Some(layer);
    }
    let name = value.get("layer").and_then(Value::as_str)?;
    let handle = runtime.storyboard.layer_handle_with(name, None);
    runtime
        .storyboard
        .layer_handles()
        .into_iter()
        .find(|(candidate, _)| candidate.0 == handle.0)
        .map(|(_, layer)| layer.osb_layer())
}

pub(super) fn with_resolved_node_layer(runtime: &mut OsbTKRuntime, value: &Value) -> Value {
    let mut normalized = value.clone();
    if let Some(object) = normalized.as_object_mut() {
        if let Some(layer) = resolved_node_layer(runtime, value) {
            object.insert(
                "layer".to_string(),
                serde_json::to_value(layer).unwrap_or(Value::Null),
            );
        } else if let Some(layer_value) = object.get("layer").cloned() {
            if !layer_value.is_null() && enum_field::<ApiLayer>(value, "layer").is_none() {
                object.remove("layer");
            }
        }
    }
    normalized
}

pub(super) fn generator_create_node2d(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let normalized = with_resolved_node_layer(runtime, value);
    match crate::scene_ops::generator_node2d_value(&normalized) {
        Ok(node) => to_json(&layer_objects::store_value2d(runtime, node)),
        Err(error) => error_response(error),
    }
}

pub(super) fn generator_create_node3d(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let normalized = with_resolved_node_layer(runtime, value);
    match crate::scene_ops::generator_node3d_value(&normalized) {
        Ok(node) => to_json(&layer_objects::store_value3d(runtime, node)),
        Err(error) => error_response(error),
    }
}

pub(super) fn generator_create_camera2d(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    match crate::scene_ops::generator_camera2d_value(value) {
        Ok(camera) => {
            runtime.generator_cameras.push(SceneCameraValue {
                camera2d: Some(camera.clone()),
                camera3d: None,
            });
            to_json(&camera)
        }
        Err(error) => error_response(error),
    }
}

pub(super) fn generator_create_camera3d(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    match crate::scene_ops::generator_camera3d_value(value) {
        Ok(camera) => {
            runtime.generator_cameras.push(SceneCameraValue {
                camera2d: None,
                camera3d: Some(camera.clone()),
            });
            to_json(&camera)
        }
        Err(error) => error_response(error),
    }
}
