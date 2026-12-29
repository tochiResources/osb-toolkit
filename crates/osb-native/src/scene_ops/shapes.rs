#[allow(unused_imports)]
use super::*;

pub fn node3d_create_typed(request: Node3dCreateRequest) -> String {
    let mut object = serde_json::Map::new();
    object.insert("index".to_string(), json!(0));
    object.insert("kind".to_string(), json!("group"));
    if let Some(name) = request.name {
        object.insert("name".to_string(), json!(name));
    }
    let layer = request.layer.or_else(|| {
        request
            .layer_handle
            .map(|handle| node_layer_from_handle(handle as u64))
    });
    if let Some(layer) = layer {
        object.insert("layer".to_string(), json!(layer));
    }
    to_json(&Value::Object(object))
}

pub fn node3d_create(value: &Value) -> String {
    let normalized = normalized_node_value(value);
    match parse::<Node3dCreateRequest>(&normalized) {
        Ok(request) => node3d_create_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn validate_node3d_child(child: &Node3d) -> Result<(), String> {
    if child.is_scene.unwrap_or(false) || child.is_camera.unwrap_or(false) {
        return Err(
            "a camera or scene may only be added to a world, scene or timeline, not to another node"
                .to_string(),
        );
    }
    Ok(())
}

pub fn node3d_add_child_typed(request: Node3dAddChildRequest) -> String {
    let child = osb_api::convert_node3d_child(request.child);
    if let Err(error) = validate_node3d_child(&child) {
        return error_json(&error);
    }
    let mut node = request.node;
    node.reindex_children();
    let mut child = child;
    child.reindex(node.children.len());
    node.children.push(child);
    to_json(&node)
}

pub fn node3d_add_child(value: &Value) -> String {
    match parse::<Node3dAddChildRequest>(value) {
        Ok(request) => node3d_add_child_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn node3d_add_children_typed(request: Node3dAddChildrenRequest) -> String {
    let mut children = Vec::with_capacity(request.children.len());
    for child in request.children {
        let child = osb_api::convert_node3d_child(child);
        if let Err(error) = validate_node3d_child(&child) {
            return error_json(&error);
        }
        children.push(child);
    }
    let mut node = request.node;
    node.reindex_children();
    for mut child in children {
        child.reindex(node.children.len());
        node.children.push(child);
    }
    node.reindex_children();
    to_json(&node)
}

pub fn node3d_add_children(value: &Value) -> String {
    match parse::<Node3dAddChildrenRequest>(value) {
        Ok(request) => node3d_add_children_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn node3d_time_range_typed(request: Node3dTimeRangeRequest) -> String {
    let mut times = Vec::new();
    collect_times(
        &serde_json::to_value(request.node).unwrap_or_default(),
        &mut times,
    );
    to_json(&time_range(&times))
}

pub fn node3d_time_range(value: &Value) -> String {
    match parse::<Node3dTimeRangeRequest>(value) {
        Ok(request) => node3d_time_range_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn line2d_node(request: Line2dCreateRequest) -> osb_api::storyboarding2d::Node2d {
    osb_api::storyboarding2d::Node2d {
        name: request.name,
        line: Some(Line2d {
            texture_path: request.texture_path,
            origin: request.origin.unwrap_or(OsbOrigin::CentreLeft),
            start: None,
            end: None,
            thickness: None,
            bitmap_size: request.bitmap_size,
        }),
        ..Default::default()
    }
}

pub fn line2d_create_typed(request: Line2dCreateRequest) -> String {
    to_json(&line2d_node(request))
}

pub fn line2d_create(value: &Value) -> String {
    match parse::<Line2dCreateRequest>(value) {
        Ok(request) => line2d_create_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn triangle2d_node(request: Triangle2dCreateRequest) -> osb_api::storyboarding2d::Node2d {
    osb_api::storyboarding2d::Node2d {
        name: request.name,
        triangle: Some(Triangle2d {
            texture_path: request.texture_path,
            origin: request.origin.unwrap_or(OsbOrigin::Centre),
            points: Vec::new(),
            bitmap_size: request.bitmap_size,
        }),
        ..Default::default()
    }
}

pub fn triangle2d_create_typed(request: Triangle2dCreateRequest) -> String {
    to_json(&triangle2d_node(request))
}

pub fn triangle2d_create(value: &Value) -> String {
    match parse::<Triangle2dCreateRequest>(value) {
        Ok(request) => triangle2d_create_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn mesh2d_node(request: Mesh2dCreateRequest) -> osb_api::storyboarding2d::Node2d {
    osb_api::storyboarding2d::Node2d {
        name: request.name,
        mesh: Some(Mesh2d {
            texture_path: request.texture_path.unwrap_or_default(),
            origin: request.origin.unwrap_or(OsbOrigin::TopLeft),
            vertices: Vec::new(),
            faces: Vec::new(),
            materials: std::collections::BTreeMap::new(),
            bitmap_size: request.bitmap_size,
        }),
        ..Default::default()
    }
}

pub fn mesh2d_create_typed(request: Mesh2dCreateRequest) -> String {
    to_json(&mesh2d_node(request))
}

pub fn mesh2d_create(value: &Value) -> String {
    match parse::<Mesh2dCreateRequest>(value) {
        Ok(request) => mesh2d_create_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn line3d_value_typed(request: Line3dCreateRequest) -> Result<Node3d, String> {
    let mut extra = json!({
        "sprite": request.texture_path,
        "origin": request.origin.unwrap_or(4),
    });
    if let Some(name) = request.name {
        extra["name"] = json!(name);
    }
    if let Some(size) = request.bitmap_size {
        extra["bitmapSize"] = json!(size);
    }
    parse(&node_json("line", extra))
}

pub fn line3d_value(value: &Value) -> Result<Node3d, String> {
    let request = parse::<Line3dCreateRequest>(value)?;
    line3d_value_typed(request)
}

pub fn line3d_create(value: &Value) -> String {
    match line3d_value(value) {
        Ok(node) => to_json(&node),
        Err(error) => error_json(&error),
    }
}

pub fn line3d_ex_create_typed(request: Line3dExCreateRequest) -> String {
    let mut extra = json!({
        "sprite": request.texture_path,
        "origin": request.origin.unwrap_or(4),
    });
    if let Some(size) = request.bitmap_size {
        extra["bitmapSize"] = json!(size);
    }
    if let Some(edge) = request.edge_sprite {
        extra["edgeSprite"] = json!(edge);
    }
    if let Some(cap) = request.cap_sprite {
        extra["capSprite"] = json!(cap);
    }
    if let Some(oriented) = request.oriented_caps {
        extra["orientedCaps"] = json!(oriented);
    }
    if let Some(overlap) = request.edge_overlap {
        extra["edgeOverlap"] = json!(overlap);
    }
    if let Some(overlap) = request.cap_overlap {
        extra["capOverlap"] = json!(overlap);
    }
    if let Some(enable) = request.enable_start_cap {
        extra["enableStartCap"] = json!(enable);
    }
    if let Some(enable) = request.enable_end_cap {
        extra["enableEndCap"] = json!(enable);
    }
    if let Some(value) = request.start_thickness {
        extra["startThickness"] = json!([{ "time": 0.0, "value": value }]);
    }
    if let Some(value) = request.end_thickness {
        extra["endThickness"] = json!([{ "time": 0.0, "value": value }]);
    }
    match parse::<Node3d>(&node_json("lineEx", extra)) {
        Ok(node) => to_json(&node),
        Err(error) => error_json(&error),
    }
}

pub fn line3d_ex_create(value: &Value) -> String {
    match parse::<Line3dExCreateRequest>(value) {
        Ok(request) => line3d_ex_create_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn triangle3d_value_typed(request: Triangle3dCreateRequest) -> Result<Node3d, String> {
    let mut extra = json!({
        "sprite": request.texture_path,
        "origin": request.origin.unwrap_or(4),
    });
    if let Some(name) = request.name {
        extra["name"] = json!(name);
    }
    if let Some(size) = request.bitmap_size {
        extra["bitmapSize"] = json!(size);
    }
    parse(&node_json("triangle", extra))
}

pub fn triangle3d_value(value: &Value) -> Result<Node3d, String> {
    let request = parse::<Triangle3dCreateRequest>(value)?;
    triangle3d_value_typed(request)
}

pub fn triangle3d_create(value: &Value) -> String {
    match triangle3d_value(value) {
        Ok(node) => to_json(&node),
        Err(error) => error_json(&error),
    }
}

pub fn mesh3d_value_typed(request: Mesh3dCreateRequest) -> Result<Node3d, String> {
    let mut extra = json!({});
    if let Some(name) = request.name {
        extra["name"] = json!(name);
    }
    parse(&node_json("mesh", extra))
}

pub fn mesh3d_value(value: &Value) -> Result<Node3d, String> {
    let request = parse::<Mesh3dCreateRequest>(value)?;
    mesh3d_value_typed(request)
}

pub fn mesh3d_create(value: &Value) -> String {
    match mesh3d_value(value) {
        Ok(node) => to_json(&node),
        Err(error) => error_json(&error),
    }
}
