#[allow(unused_imports)]
use super::*;

pub fn object3d_add_child(value: &Value) -> String {
    node3d_add_child(value)
}

pub fn object3d_add_children(value: &Value) -> String {
    node3d_add_children(value)
}

pub fn object2d_add_child(value: &Value) -> String {
    node2d_add_child(value)
}

pub fn object2d_add_children(value: &Value) -> String {
    node2d_add_children(value)
}

/// `Layer2d.create*` / `Layer3d.create*`: build the object value and assign
/// the osu! layer of the layer it is created on.
pub fn layer_object_value(op: &str, value: &Value, osb_layer: osb_api::OsbLayer) -> String {
    let response = crate::without_wire_sink(|| layer_object_response(op, value));
    attach_osb_layer(response, osb_layer)
}

fn layer_object_response(op: &str, value: &Value) -> String {
    match op {
        "Layer2d.createSprite" | "Layer2d.createAnimation" => scene2d_create_sprite(value),
        "Layer2d.createLine" => line2d_create(value),
        "Layer2d.createTriangle" => triangle2d_create(value),
        "Layer2d.createMesh" => mesh2d_create(value),
        "Layer3d.createSprite" | "Layer3d.createAnimation" => scene3d_create_sprite(value),
        "Layer3d.createLine" => line3d_create(value),
        "Layer3d.createLineEx" => line3d_ex_create(value),
        "Layer3d.createTriangle" => triangle3d_create(value),
        "Layer3d.createMesh" => mesh3d_create(value),
        _ => error_json(&format!("unsupported layer factory: {op}")),
    }
}

fn attach_osb_layer(response: String, osb_layer: osb_api::OsbLayer) -> String {
    let mut object: Value = match serde_json::from_str(&response) {
        Ok(object) => object,
        Err(error) => return error_json(&error.to_string()),
    };
    if object.get("error").is_some() {
        return response;
    }
    if let Some(map) = object.as_object_mut() {
        map.insert(
            "layer".to_string(),
            serde_json::to_value(osb_layer).unwrap_or(Value::Null),
        );
    }
    to_json(&object)
}

fn layer3d_node_result(result: Result<Node3d, String>, layer: osb_api::OsbLayer) -> String {
    match result {
        Ok(mut node) => {
            node.layer = Some(layer);
            to_json(&node)
        }
        Err(error) => error_json(&error),
    }
}

pub fn layer2d_create_sprite_typed(request: osb_api::layers::Layer2dSpriteCreateRequest) -> String {
    let layer = request.layer.osb_layer;
    let mut node = scene2d_sprite_node(request.options);
    node.layer = Some(layer);
    to_json(&node)
}

pub fn layer2d_create_line_typed(request: osb_api::layers::Layer2dLineCreateRequest) -> String {
    let layer = request.layer.osb_layer;
    let mut node = line2d_node(request.options);
    node.layer = Some(layer);
    to_json(&node)
}

pub fn layer2d_create_triangle_typed(
    request: osb_api::layers::Layer2dTriangleCreateRequest,
) -> String {
    let layer = request.layer.osb_layer;
    let mut node = triangle2d_node(request.options);
    node.layer = Some(layer);
    to_json(&node)
}

pub fn layer2d_create_mesh_typed(request: osb_api::layers::Layer2dMeshCreateRequest) -> String {
    let layer = request.layer.osb_layer;
    let mut node = mesh2d_node(request.options);
    node.layer = Some(layer);
    to_json(&node)
}

pub fn layer3d_create_sprite_typed(request: osb_api::layers::Layer3dSpriteCreateRequest) -> String {
    let layer = request.layer.osb_layer;
    layer3d_node_result(node3d_sprite_typed(request.options), layer)
}

pub fn layer3d_create_line_typed(request: osb_api::layers::Layer3dLineCreateRequest) -> String {
    let layer = request.layer.osb_layer;
    layer3d_node_result(line3d_value_typed(request.options), layer)
}

pub fn layer3d_create_line_ex_typed(
    request: osb_api::layers::Layer3dLineExCreateRequest,
) -> String {
    let layer = request.layer.osb_layer;
    let mut extra = json!({
        "sprite": request.options.texture_path,
        "origin": request.options.origin.unwrap_or(4),
    });
    if let Some(size) = request.options.bitmap_size {
        extra["bitmapSize"] = json!(size);
    }
    if let Some(edge) = request.options.edge_sprite {
        extra["edgeSprite"] = json!(edge);
    }
    if let Some(cap) = request.options.cap_sprite {
        extra["capSprite"] = json!(cap);
    }
    if let Some(oriented) = request.options.oriented_caps {
        extra["orientedCaps"] = json!(oriented);
    }
    if let Some(overlap) = request.options.edge_overlap {
        extra["edgeOverlap"] = json!(overlap);
    }
    if let Some(overlap) = request.options.cap_overlap {
        extra["capOverlap"] = json!(overlap);
    }
    if let Some(enable) = request.options.enable_start_cap {
        extra["enableStartCap"] = json!(enable);
    }
    if let Some(enable) = request.options.enable_end_cap {
        extra["enableEndCap"] = json!(enable);
    }
    if let Some(value) = request.options.start_thickness {
        extra["startThickness"] = json!([{ "time": 0.0, "value": value }]);
    }
    if let Some(value) = request.options.end_thickness {
        extra["endThickness"] = json!([{ "time": 0.0, "value": value }]);
    }
    let result = parse::<Node3d>(&node_json("lineEx", extra));
    layer3d_node_result(result, layer)
}

pub fn layer3d_create_triangle_typed(
    request: osb_api::layers::Layer3dTriangleCreateRequest,
) -> String {
    let layer = request.layer.osb_layer;
    layer3d_node_result(triangle3d_value_typed(request.options), layer)
}

pub fn layer3d_create_mesh_typed(request: osb_api::layers::Layer3dMeshCreateRequest) -> String {
    let layer = request.layer.osb_layer;
    layer3d_node_result(mesh3d_value_typed(request.options), layer)
}

/// The osu! layer carried by a bound `Layer2d`/`Layer3d` value.
pub fn bound_osb_layer(value: &Value) -> osb_api::OsbLayer {
    value
        .get("layer")
        .and_then(|layer| layer.get("osbLayer"))
        .and_then(|layer| serde_json::from_value(layer.clone()).ok())
        .unwrap_or_default()
}

/// Stateless `getLayer2d`/`getLayer3d` (no live runtime): binds a standard
/// osu! layer, or a custom name on its requested osu! layer (default
/// `Foreground`), with the standard layer id as its handle.
pub fn stateless_axis_layer(value: &Value) -> String {
    let request: osb_api::LayerHandleRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let standard = osb_api::OsbLayer::all();
    let (name, osb_layer) = match (request.name.as_deref(), request.index) {
        (Some(name), _) => {
            let osb_layer = osb_api::OsbLayer::from_name(name)
                .or(request.osb_layer)
                .unwrap_or(osb_api::OsbLayer::Foreground);
            (name.to_string(), osb_layer)
        }
        (None, Some(index)) => match standard.get(index) {
            Some(layer) => (layer.name().to_string(), *layer),
            None => return error_json("getLayer: no layer matches the requested index"),
        },
        (None, None) => return error_json("getLayer requires `name` or `index`"),
    };
    to_json(&serde_json::json!({
        "layer": osb_layer.osb_id(),
        "name": name,
        "osbLayer": osb_layer,
    }))
}

/// Stateless `StoryboardObjectGenerator.createEffectLayer*`: resolve a layer
/// handle without a live runtime and return the effect-layer wire model.
pub fn stateless_effect_layer(value: &Value, dimension: Option<u8>) -> String {
    let mut shape = match crate::without_wire_sink(|| stateless_axis_layer(value)) {
        response if response.contains("\"error\"") => return response,
        response => match serde_json::from_str::<Value>(&response) {
            Ok(shape) => shape,
            Err(error) => return error_json(&error.to_string()),
        },
    };
    let Some(map) = shape.as_object_mut() else {
        return error_json("effect layer factory did not produce an object");
    };
    let osb_layer = map
        .get("osbLayer")
        .and_then(|layer| serde_json::from_value::<osb_api::OsbLayer>(layer.clone()).ok())
        .unwrap_or_default();
    let handle = osb_layer.osb_id() as usize;
    let effect_layer = osb_api::EffectLayer {
        layer: handle,
        name: map
            .get("name")
            .and_then(Value::as_str)
            .unwrap_or_default()
            .to_string(),
        osb_layer,
        effects: Vec::new(),
    };
    match dimension {
        Some(2) => to_json(&osb_api::Layer2d {
            layer: handle,
            name: effect_layer.name,
            osb_layer,
            effects: Vec::new(),
        }),
        Some(3) => to_json(&osb_api::Layer3d {
            layer: handle,
            name: effect_layer.name,
            osb_layer,
            effects: Vec::new(),
        }),
        _ => to_json(&effect_layer),
    }
}
/// One placed text unit: its mapset-relative texture and its offset from the text anchor
/// in storyboard pixels (`+y` down).
pub struct TextUnitPlacement {
    pub path: String,
    pub offset: (f64, f64),
}

pub(super) fn position_channel(x: f64, y: f64) -> osb_api::storyboarding2d::Transform2d {
    osb_api::storyboarding2d::Transform2d {
        position: Some(osb_api::storyboarding2d::Channel2d {
            keys: vec![osb_api::storyboarding2d::ChannelKeyframe {
                time: 0.0,
                value: vec![x, y],
                easing: None,
            }],
        }),
        ..Default::default()
    }
}

/// A 2D text node at `position` holding one centred sprite child per unit.
pub fn text_node2d(
    name: Option<String>,
    position: (f64, f64),
    units: &[TextUnitPlacement],
) -> osb_api::storyboarding2d::Node2d {
    let mut node = osb_api::storyboarding2d::Node2d {
        name,
        transform: Some(position_channel(position.0, position.1)),
        children: units
            .iter()
            .map(|unit| osb_api::storyboarding2d::Node2d {
                transform: Some(position_channel(unit.offset.0, unit.offset.1)),
                sprite: Some(osb_api::storyboarding2d::Sprite2d {
                    texture_path: unit.path.clone(),
                    origin: OsbOrigin::Centre,
                    additive: None,
                    commands: Vec::new(),
                    frames: None,
                    frame_delay: None,
                    loop_type: None,
                }),
                ..Default::default()
            })
            .collect(),
        ..Default::default()
    };
    node.reindex_children();
    node
}

/// A 3D text node at `position` holding one centred sprite child per unit on its
/// XY plane (3D is Y-up, so the storyboard's downward offsets are negated).
pub fn text_node3d(
    name: Option<String>,
    position: [f64; 3],
    units: &[TextUnitPlacement],
) -> Node3d {
    let mut node = empty_node3d();
    node.name = name;
    node.kind = Some(osb_api::storyboarding3d::Node3dKind::Group);
    node.position = vec![osb_api::storyboarding3d::Keyframe3 {
        time: 0.0,
        value: position,
    }];
    node.children = units
        .iter()
        .map(|unit| {
            let mut child = empty_node3d();
            child.kind = Some(osb_api::storyboarding3d::Node3dKind::Sprite);
            child.sprite = unit.path.clone();
            child.origin = Some(4);
            child.position = vec![osb_api::storyboarding3d::Keyframe3 {
                time: 0.0,
                value: [unit.offset.0, -unit.offset.1, 0.0],
            }];
            child
        })
        .collect();
    node.reindex_children();
    node
}
