#[allow(unused_imports)]
use super::*;

pub(super) fn lookup_layer(
    runtime: &mut OsbTKRuntime,
    request: &osb_api::LayerHandleRequest,
) -> Result<usize, String> {
    if let Some(handle) = request.layer_handle {
        return Ok(handle);
    }
    if let Some(index) = request.index {
        let filter = request.osb_layer;
        let matches: Vec<_> = runtime
            .storyboard
            .layer_handles()
            .into_iter()
            .filter(|(_, layer)| filter.is_none_or(|wanted| layer.osb_layer() == wanted))
            .collect();
        if let Some((handle, _)) = matches.get(index) {
            return Ok(handle.0);
        }
        if let Some((handle, _)) = matches.iter().find(|(handle, _)| handle.0 == index) {
            return Ok(handle.0);
        }
        if let Some((handle, _)) = matches.iter().find(|(_, layer)| {
            layer
                .indexes()
                .iter()
                .any(|value| (*value - index as f64).abs() < f64::EPSILON)
        }) {
            return Ok(handle.0);
        }
        return Err("Generator lookup: no layer matches the requested index".to_string());
    }
    let Some(name) = request.name.as_deref() else {
        return Err("Generator lookup requires `name` or `index`".to_string());
    };
    let handle = runtime
        .storyboard
        .layer_handle_with(name, request.osb_layer);
    Ok(handle.0)
}

pub(super) fn get_layer(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let request: osb_api::LayerHandleRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    match lookup_layer(runtime, &request) {
        Ok(handle) => to_json(&LayerHandle { layer: handle }),
        Err(error) => error_response(format!("Generator.getLayer: {error}")),
    }
}

pub(super) fn generator_get_world(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let Some(world) = &runtime.world else {
        return error_response("Generator.getWorld: no world has been created");
    };
    if let Some(name) = request.name.as_deref() {
        if world.name.as_deref() != Some(name) {
            return error_response("Generator.getWorld: no world matches the requested name");
        }
    }
    if let Some(index) = request.index {
        if index != 0 {
            return error_response("Generator.getWorld: no world matches the requested index");
        }
    }
    to_json(world)
}

pub(super) fn generator_get_group(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let layers = runtime.storyboard.layer_handles();
    let groups: Vec<_> = layers
        .iter()
        .filter(|(_, layer)| layer.is_group())
        .collect();
    let found = if let Some(index) = request.index {
        groups.get(index).map(|(handle, _)| *handle).or_else(|| {
            layers
                .iter()
                .find(|(handle, layer)| layer.is_group() && handle.0 == index)
                .map(|(handle, _)| *handle)
        })
    } else if let Some(name) = request.name.as_deref() {
        groups
            .iter()
            .find(|(_, layer)| !layer.identifier().is_empty() && layer.identifier() == name)
            .map(|(handle, _)| *handle)
    } else {
        None
    };
    match found {
        Some(handle) => to_json(&LayerHandle { layer: handle.0 }),
        None => error_response("Generator.getGroup: no group matches the requested index or name"),
    }
}

pub(super) fn object_request(value: &Value) -> Result<osb_api::GeneratorObjectRequest, String> {
    serde_json::from_value(value.clone()).map_err(|error| error.to_string())
}

pub(super) fn collect_node2d<'a>(node: &'a osb_api::Node2d, out: &mut Vec<&'a osb_api::Node2d>) {
    out.push(node);
    for child in &node.children {
        collect_node2d(child, out);
    }
}

pub(super) fn generator_get_node2d(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let mut nodes: Vec<&osb_api::Node2d> = runtime.generator_nodes2d.iter().collect();
    let mut scene_nodes = Vec::new();
    for scene in runtime.scenes() {
        if let Some(scene2d) = &scene.scene2d {
            collect_node2d(&scene2d.root, &mut scene_nodes);
        }
    }
    nodes.extend(scene_nodes);
    let found = if let Some(index) = request.index {
        nodes.get(index).copied()
    } else if let Some(name) = request.name.as_deref() {
        nodes
            .iter()
            .copied()
            .find(|node| node.name.as_deref() == Some(name))
    } else {
        None
    };
    match found {
        Some(node) => {
            let mut node = node.clone();
            node.reindex_children();
            to_json(&node)
        }
        None => error_response("Generator.getNode2d: no node matches the requested index or name"),
    }
}

pub(super) fn collect_node3d_all<'a>(
    node: &'a osb_api::Node3d,
    out: &mut Vec<&'a osb_api::Node3d>,
) {
    out.push(node);
    for child in &node.children {
        collect_node3d_all(child, out);
    }
}

pub(super) fn generator_get_node3d(runtime: &OsbTKRuntime, value: &Value) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let mut nodes: Vec<&osb_api::Node3d> = runtime.generator_nodes3d.iter().collect();
    let mut scene_nodes = Vec::new();
    for scene in runtime.scenes() {
        if let Some(scene3d) = &scene.scene3d {
            for node in &scene3d.nodes {
                collect_node3d_all(node, &mut scene_nodes);
            }
        }
    }
    nodes.extend(scene_nodes);
    let found = if let Some(index) = request.index {
        nodes.get(index).copied()
    } else if let Some(name) = request.name.as_deref() {
        nodes
            .iter()
            .copied()
            .find(|node| node.name.as_deref() == Some(name))
    } else {
        None
    };
    match found {
        Some(node) => {
            let mut node = node.clone();
            node.reindex_children();
            to_json(&node)
        }
        None => error_response("Generator.getNode3d: no node matches the requested index or name"),
    }
}

pub(super) fn generator_get_node(runtime: &OsbTKRuntime, value: &Value) -> String {
    generator_get_node3d(runtime, value).replacen("getNode3d", "getNode", 1)
}

pub(super) fn other_op_name(value: &Value) -> String {
    value
        .get("op")
        .and_then(Value::as_str)
        .unwrap_or("")
        .to_string()
}

pub(super) fn generator_create_value(
    runtime: &mut OsbTKRuntime,
    op: &str,
    value: &Value,
) -> String {
    let response = match crate::runtime_object_ops::dispatch(op, value) {
        Some(response) => response,
        None => return error_response(format!("unsupported generator value factory: {op}")),
    };
    if response.contains("\"error\"") {
        return response;
    }
    if op.contains("2d") {
        if let Ok(node) = serde_json::from_str::<osb_api::Node2d>(&response) {
            return to_json(&layer_objects::store_value2d(runtime, node));
        }
    } else if let Ok(node) = serde_json::from_str::<osb_api::Node3d>(&response) {
        return to_json(&layer_objects::store_value3d(runtime, node));
    }
    response
}

/// Resolve the storyboard layer a `Layer2d`/`Layer3d` value is bound to.
pub(super) fn bound_layer(
    runtime: &OsbTKRuntime,
    value: &Value,
) -> Result<(usize, OsbLayer), String> {
    let handle = value
        .get("layer")
        .and_then(|layer| layer.get("layer"))
        .and_then(Value::as_u64)
        .ok_or_else(|| "layer object operations require a bound `layer` value".to_string())?
        as usize;
    runtime
        .storyboard
        .layer_handles()
        .into_iter()
        .find(|(candidate, _)| candidate.0 == handle)
        .map(|(_, layer)| (handle, layer.osb_layer()))
        .ok_or_else(|| format!("unknown storyboard layer handle {handle}"))
}

/// `getLayer2d` / `getLayer3d`: resolve or create a layer and bind it to an axis model.
pub(super) fn get_axis_layer(runtime: &mut OsbTKRuntime, value: &Value, dimension: u8) -> String {
    let request: osb_api::LayerHandleRequest = match parse_runtime(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let handle = match lookup_layer(runtime, &request) {
        Ok(handle) => handle,
        Err(error) => return error_response(format!("getLayer{dimension}d: {error}")),
    };
    let Some((name, osb_layer)) = runtime
        .storyboard
        .layer_handles()
        .into_iter()
        .find(|(candidate, _)| candidate.0 == handle)
        .map(|(_, layer)| (layer.identifier().to_string(), layer.osb_layer()))
    else {
        return error_response(format!(
            "getLayer{dimension}d: unknown layer handle {handle}"
        ));
    };
    let effects: Vec<osb_api::Effect> = runtime
        .storyboard
        .layer_handles()
        .into_iter()
        .find(|(candidate, _)| candidate.0 == handle)
        .map(|(_, layer)| layer.effects().iter().map(osb_api::Effect::from).collect())
        .unwrap_or_default();
    if dimension == 2 {
        to_json(&osb_api::Layer2d {
            layer: handle,
            name,
            osb_layer,
            effects,
        })
    } else {
        to_json(&osb_api::Layer3d {
            layer: handle,
            name,
            osb_layer,
            effects,
        })
    }
}

/// `Layer2d.create*` / `Layer3d.create*`: create an object value whose osu!
/// layer is assigned from the bound layer, and register it on that layer.
pub(super) fn layer_create_object(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let op = other_op_name(value);
    let (handle, osb_layer) = match bound_layer(runtime, value) {
        Ok(bound) => bound,
        Err(error) => return error_response(format!("{op}: {error}")),
    };
    let response = crate::scene_ops::layer_object_value(&op, value, osb_layer);
    if response.contains("\"error\"") {
        return response;
    }
    if op.starts_with("Layer2d.") {
        match serde_json::from_str::<osb_api::Node2d>(&response) {
            Ok(node) => to_json(&layer_objects::store_layer_object2d(runtime, handle, node)),
            Err(error) => error_response(format!("{op}: {error}")),
        }
    } else {
        match serde_json::from_str::<osb_api::Node3d>(&response) {
            Ok(node) => to_json(&layer_objects::store_layer_object3d(runtime, handle, node)),
            Err(error) => error_response(format!("{op}: {error}")),
        }
    }
}

pub(super) fn layer_lookup<'a, T>(
    nodes: impl Iterator<Item = &'a T>,
    value: &Value,
    name_of: impl Fn(&T) -> Option<&str>,
) -> Option<&'a T> {
    let index = value.get("index").and_then(Value::as_u64);
    let name = value.get("name").and_then(Value::as_str);
    let mut nodes = nodes;
    if let Some(index) = index {
        nodes.nth(index as usize)
    } else if let Some(name) = name {
        nodes.find(|node| name_of(node) == Some(name))
    } else {
        None
    }
}

/// `Layer2d.get*`: look up a 2D object created on the bound layer.
pub(super) fn layer2d_get_object(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let op = other_op_name(value);
    let (handle, _) = match bound_layer(runtime, value) {
        Ok(bound) => bound,
        Err(error) => return error_response(format!("{op}: {error}")),
    };
    let wanted = op.rsplit('.').next().unwrap_or("");
    let nodes = runtime
        .layer_nodes2d
        .iter()
        .filter(|object| object.layer == handle)
        .filter_map(|object| runtime.generator_nodes2d.get(object.index))
        .filter(|node| match wanted {
            "getAnimation" => node
                .sprite
                .as_ref()
                .and_then(|sprite| sprite.frames)
                .is_some(),
            "getSprite" => node.sprite.is_some(),
            "getLine" => node.line.is_some(),
            "getTriangle" => node.triangle.is_some(),
            "getMesh" => node.mesh.is_some(),
            _ => true,
        });
    match layer_lookup(nodes, value, |node| node.name.as_deref()) {
        Some(node) => to_json(node),
        None => error_response(format!("{op}: no matching 2D object on this layer")),
    }
}

/// `Layer3d.get*`: look up a 3D object created on the bound layer.
pub(super) fn layer3d_get_object(runtime: &mut OsbTKRuntime, value: &Value) -> String {
    let op = other_op_name(value);
    let (handle, _) = match bound_layer(runtime, value) {
        Ok(bound) => bound,
        Err(error) => return error_response(format!("{op}: {error}")),
    };
    let wanted = op.rsplit('.').next().unwrap_or("");
    let kind = |node: &osb_api::Node3d| {
        node.kind
            .as_ref()
            .map(|kind| format!("{kind:?}").to_lowercase())
            .unwrap_or_default()
    };
    let nodes = runtime
        .layer_nodes3d
        .iter()
        .filter(|object| object.layer == handle)
        .filter_map(|object| runtime.generator_nodes3d.get(object.index))
        .filter(|node| match wanted {
            "getAnimation" => !node.frames.is_empty(),
            "getSprite" => kind(node).contains("sprite"),
            "getLine" => kind(node).contains("line"),
            "getTriangle" => kind(node).contains("triangle"),
            "getMesh" => kind(node).contains("mesh"),
            _ => true,
        });
    match layer_lookup(nodes, value, |node| node.name.as_deref()) {
        Some(node) => to_json(node),
        None => error_response(format!("{op}: no matching 3D object on this layer")),
    }
}

pub(super) fn generator_get_leaf2d(runtime: &OsbTKRuntime, value: &Value, op: &str) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let wanted = op.rsplit('.').next().unwrap_or("");
    let mut nodes: Vec<&osb_api::Node2d> = runtime.generator_nodes2d.iter().collect();
    let mut scene_nodes = Vec::new();
    for scene in runtime.scenes() {
        if let Some(scene2d) = &scene.scene2d {
            collect_node2d(&scene2d.root, &mut scene_nodes);
        }
    }
    nodes.extend(scene_nodes);
    let matches = |node: &osb_api::Node2d| match wanted {
        "getAnimation2d" => node
            .sprite
            .as_ref()
            .and_then(|sprite| sprite.frames)
            .is_some(),
        "getSprite2d" => node.sprite.is_some(),
        "getLine2d" => node.line.is_some(),
        "getTriangle2d" => node.triangle.is_some(),
        "getMesh2d" => node.mesh.is_some(),
        _ => true,
    };
    let nodes: Vec<_> = nodes.into_iter().filter(|node| matches(node)).collect();
    let found = if let Some(index) = request.index {
        nodes.get(index).copied()
    } else if let Some(name) = request.name.as_deref() {
        nodes
            .iter()
            .copied()
            .find(|node| node.name.as_deref() == Some(name))
    } else {
        None
    };
    match found {
        Some(node) => to_json(node),
        None => error_response(format!("{op}: no matching 2D object")),
    }
}

pub(super) fn generator_get_leaf3d(runtime: &OsbTKRuntime, value: &Value, op: &str) -> String {
    let request = match object_request(value) {
        Ok(request) => request,
        Err(error) => return error_response(error),
    };
    let wanted = op.rsplit('.').next().unwrap_or("");
    let mut nodes: Vec<&osb_api::Node3d> = runtime.generator_nodes3d.iter().collect();
    let mut scene_nodes = Vec::new();
    for scene in runtime.scenes() {
        if let Some(scene3d) = &scene.scene3d {
            for node in &scene3d.nodes {
                collect_node3d_all(node, &mut scene_nodes);
            }
        }
    }
    nodes.extend(scene_nodes);
    let kind = |node: &osb_api::Node3d| {
        node.kind
            .as_ref()
            .map(|kind| format!("{kind:?}").to_lowercase())
            .unwrap_or_default()
    };
    let matches = |node: &osb_api::Node3d| match wanted {
        "getAnimation3d" => !node.frames.is_empty(),
        "getSprite3d" => kind(node).contains("sprite"),
        "getLine3d" => kind(node).contains("line"),
        "getTriangle3d" => kind(node).contains("triangle"),
        "getMesh3d" => kind(node).contains("mesh"),
        _ => true,
    };
    let nodes: Vec<_> = nodes.into_iter().filter(|node| matches(node)).collect();
    let found = if let Some(index) = request.index {
        nodes.get(index).copied()
    } else if let Some(name) = request.name.as_deref() {
        nodes
            .iter()
            .copied()
            .find(|node| node.name.as_deref() == Some(name))
    } else {
        None
    };
    match found {
        Some(node) => to_json(node),
        None => error_response(format!("{op}: no matching 3D object")),
    }
}
