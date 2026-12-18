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

pub fn node3d_create(value: &Value) -> String {
    let normalized = normalized_node_value(value);
    let request: Node3dCreateRequest = match parse(&normalized) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut object = serde_json::Map::new();
    object.insert("index".to_string(), json!(0));
    object.insert("kind".to_string(), json!("group"));
    if let Some(name) = request.name {
        object.insert("name".to_string(), json!(name));
    }
    if let Some(layer) = request.layer {
        object.insert("layer".to_string(), json!(layer));
    }
    to_json(&Value::Object(object))
}

fn validate_node3d_child(child: &Node3d) -> Result<(), String> {
    if child.is_scene.unwrap_or(false) || child.is_camera.unwrap_or(false) {
        return Err(
            "a camera or scene may only be added to a world, scene or timeline, not to another node"
                .to_string(),
        );
    }
    Ok(())
}

pub fn node3d_add_child(value: &Value) -> String {
    let request: Node3dAddChildRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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

pub fn node3d_add_children(value: &Value) -> String {
    let request: Node3dAddChildrenRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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

pub fn node3d_time_range(value: &Value) -> String {
    let request: Node3dTimeRangeRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut times = Vec::new();
    collect_times(
        &serde_json::to_value(request.node).unwrap_or_default(),
        &mut times,
    );
    to_json(&time_range(&times))
}

pub fn line2d_create(value: &Value) -> String {
    let request: Line2dCreateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&osb_api::storyboarding2d::Node2d {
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
    })
}

pub fn triangle2d_create(value: &Value) -> String {
    let request: Triangle2dCreateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&osb_api::storyboarding2d::Node2d {
        name: request.name,
        triangle: Some(Triangle2d {
            texture_path: request.texture_path,
            origin: request.origin.unwrap_or(OsbOrigin::Centre),
            points: Vec::new(),
            bitmap_size: request.bitmap_size,
        }),
        ..Default::default()
    })
}

pub fn mesh2d_create(value: &Value) -> String {
    let request: Mesh2dCreateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&osb_api::storyboarding2d::Node2d {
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
    })
}

pub fn line3d_value(value: &Value) -> Result<Node3d, String> {
    let request: Line3dCreateRequest = parse(value)?;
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

pub fn line3d_create(value: &Value) -> String {
    match line3d_value(value) {
        Ok(node) => to_json(&node),
        Err(error) => error_json(&error),
    }
}

pub fn line3d_ex_create(value: &Value) -> String {
    let request: Line3dExCreateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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

pub fn triangle3d_value(value: &Value) -> Result<Node3d, String> {
    let request: Triangle3dCreateRequest = parse(value)?;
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

pub fn triangle3d_create(value: &Value) -> String {
    match triangle3d_value(value) {
        Ok(node) => to_json(&node),
        Err(error) => error_json(&error),
    }
}

pub fn mesh3d_value(value: &Value) -> Result<Node3d, String> {
    let request: Mesh3dCreateRequest = parse(value)?;
    let mut extra = json!({});
    if let Some(name) = request.name {
        extra["name"] = json!(name);
    }
    parse(&node_json("mesh", extra))
}

pub fn mesh3d_create(value: &Value) -> String {
    match mesh3d_value(value) {
        Ok(node) => to_json(&node),
        Err(error) => error_json(&error),
    }
}

fn camera3d_from_api(input: &Camera3d) -> Result<RuntimeCamera3d, String> {
    let json = serde_json::to_value(input).map_err(|error| error.to_string())?;
    let runtime: osb_runtime::storyboarding3d::input::CameraInput = parse(&json)?;
    Ok(osb_runtime::storyboarding3d::build_camera(&runtime))
}

pub fn camera3d_state_at(value: &Value) -> String {
    let request: Camera3dStateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let camera = match camera3d_from_api(&request.camera) {
        Ok(camera) => camera,
        Err(error) => return error_json(&error),
    };
    let state = camera.state_at(request.time);
    to_json(&osb_api::object3d::Camera3dState {
        node: osb_api::runtime_objects::Node3dState::default(),
        view_projection: state.view_projection,
        aspect_ratio: state.aspect_ratio,
        focus_distance: state.focus_distance,
        resolution_scale: state.resolution_scale,
        near_clip: state.near_clip,
        near_fade: state.near_fade,
        far_fade: state.far_fade,
        far_clip: state.far_clip,
        dof_focus: state.dof_focus,
        dof_range: state.dof_range,
        dof_max_blur: state.dof_max_blur,
    })
}

pub fn object3d_state_at(value: &Value) -> String {
    let request: Object3dStateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let node_json = match serde_json::to_value(request.node) {
        Ok(value) => value,
        Err(error) => return error_json(&error.to_string()),
    };
    let input: osb_runtime::storyboarding3d::input::NodeInput = match parse(&node_json) {
        Ok(input) => input,
        Err(error) => return error_json(&error),
    };
    let bake = Bake3dInput {
        nodes: vec![input],
        ..Bake3dInput::default()
    };
    let (root, _, _) = build_scene_with_camera(&bake);
    let Some(node) = root.children.first() else {
        return error_json("Object3d.stateAt could not build the node");
    };
    let state = state_of(
        node.as_ref(),
        request.time,
        &RuntimeObject3dState::initial(),
    );
    to_json(&Object3dState {
        world_transform: state.world_transform,
        color: state.color,
        opacity: state.opacity,
        rotation_xyz: state.rotation_xyz,
        z_depth: state.z_depth,
        rotation_before: state.rotation_before,
        time: state.time,
        determinant: state.determinant,
        ..Default::default()
    })
}

pub fn object3d_rotation_flip(value: &Value) -> String {
    let request: Object3dRotationFlipRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut state = request.state;
    if request.flip.unwrap_or(false) {
        state.rotation_xyz = -state.rotation_xyz;
    }
    to_json(&state)
}

pub fn camera3d_to_screen_space(value: &Value) -> String {
    let request: Camera3dToScreenSpaceRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let transformed = request
        .transform
        .transform_vec4(osb_runtime::math::Vec4::new(
            request.point.x,
            request.point.y,
            request.point.z,
            1.0,
        ));
    let storyboard = osb_runtime::storyboarding3d::STORYBOARD_SIZE;
    let scale =
        osb_runtime::math::Vec2::new(storyboard.1 * request.camera.aspect_ratio, storyboard.1);
    let offset = (scale.x - storyboard.0) * 0.5;
    let w_abs = transformed.w.abs().max(f64::EPSILON);
    let ndc = osb_runtime::math::Vec2::new(transformed.x / w_abs, transformed.y / w_abs);
    let screen =
        osb_runtime::math::Vec2::new((ndc.x + 1.0) * 0.5 * scale.x, (ndc.y + 1.0) * 0.5 * scale.y);
    let depth = if transformed.w.abs() > 1e-12 {
        transformed.z / transformed.w
    } else {
        0.0
    };
    to_json(&osb_runtime::math::Vec4::new(
        screen.x - offset,
        screen.y,
        depth,
        transformed.w,
    ))
}

pub fn camera3d_linearize_z(value: &Value) -> String {
    let request: Camera3dLinearizeZRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let camera = request.camera;
    let z = (2.0 * camera.near_clip)
        / (camera.far_clip + camera.near_clip - request.z * (camera.far_clip - camera.near_clip));
    to_json(&osb_api::response::ScalarResult { value: z })
}

pub fn node2d_add_child(value: &Value) -> String {
    let request: Node2dAddChildRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut node = request.node;
    node.reindex_children();
    let mut child = osb_api::convert_node2d_child(request.child);
    child.reindex(node.children.len());
    node.children.push(child);
    to_json(&node)
}

pub fn node2d_add_children(value: &Value) -> String {
    let request: Node2dAddChildrenRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut node = request.node;
    node.reindex_children();
    for child in request.children {
        let mut child = osb_api::convert_node2d_child(child);
        child.reindex(node.children.len());
        node.children.push(child);
    }
    node.reindex_children();
    to_json(&node)
}

pub fn node2d_time_range(value: &Value) -> String {
    let request: Node2dTimeRangeRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let node_value = match serde_json::to_value(request.node) {
        Ok(value) => value,
        Err(error) => return error_json(&error.to_string()),
    };
    let node = match crate::helpers::parse_node2d(&node_value) {
        Ok(node) => node,
        Err(error) => return error_json(&error),
    };
    let (start, end) = node
        .time_range()
        .map(|(start, end)| (Some(start), Some(end)))
        .unwrap_or((None, None));
    to_json(&TimeRangeResult { start, end })
}

pub fn object2d_state_at(value: &Value) -> String {
    let request: Object2dStateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let node_value = match serde_json::to_value(request.node) {
        Ok(value) => value,
        Err(error) => return error_json(&error.to_string()),
    };
    let node = match crate::helpers::parse_node2d(&node_value) {
        Ok(node) => node,
        Err(error) => return error_json(&error),
    };
    let time = request.time;
    to_json(&Object2dState {
        position: node.position_at(time),
        scale: node.scale_at(time),
        rotation: node.rotation_at(time),
        opacity: node.opacity_at(time),
        color: node.color_at(time),
        anchor: node.anchor_at(time),
        dof_level: 0,
        dof_disabled: false,
        lod_level: 0,
        lod_disabled: false,
    })
}

pub fn camera2d_state_at(value: &Value) -> String {
    let request: Camera2dStateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let camera_value = match serde_json::to_value(request.camera) {
        Ok(value) => value,
        Err(error) => return error_json(&error.to_string()),
    };
    let camera: Camera2d = match crate::helpers::parse_camera2d(Some(&camera_value)) {
        Ok(camera) => camera,
        Err(error) => return error_json(&error),
    };
    let time = request.time;
    to_json(&Camera2dState {
        node: osb_api::runtime_objects::Node2dState {
            object: osb_api::runtime_objects::Object2dState {
                position: camera.position.vec2_at(time).unwrap_or_default(),
                rotation: camera.rotation.scalar_at(time).unwrap_or(0.0),
                anchor: camera.anchor.vec2_at(time).unwrap_or_default(),
                ..Default::default()
            },
            ..Default::default()
        },
        zoom: camera
            .zoom
            .vec2_at(time)
            .unwrap_or(osb_runtime::math::Vec2::ONE),
    })
}

fn node3d_sprite(value: &Value) -> Result<Node3d, String> {
    let request: Sprite3dCreateRequest = parse(value)?;
    let mut node = empty_node3d();
    node.name = request.name;
    node.kind = Some(osb_api::storyboarding3d::Node3dKind::Sprite);
    node.sprite = request.texture_path;
    node.origin = request.origin.or(Some(4));
    node.additive = request.additive;
    if let Some(frames) = request.frames {
        node.frames = (0..frames.max(0))
            .map(|frame| format!("{}{}", node.sprite, frame))
            .collect();
    }
    node.frame_delay = request.frame_delay;
    if let Some(loop_type) = request.loop_type {
        node.rotation_mode = None;
        let _ = loop_type;
    }
    Ok(node)
}

pub fn scene2d_create_sprite(value: &Value) -> String {
    let request: Sprite2dCreateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    to_json(&osb_api::storyboarding2d::Node2d {
        name: request.name,
        sprite: Some(osb_api::storyboarding2d::Sprite2d {
            texture_path: request.texture_path,
            origin: request.origin.unwrap_or_default(),
            additive: request.additive,
            commands: Vec::new(),
            frames: request.frames,
            frame_delay: request.frame_delay,
            loop_type: request.loop_type,
        }),
        ..Default::default()
    })
}

pub fn scene3d_create_sprite(value: &Value) -> String {
    match node3d_sprite(value) {
        Ok(node) => to_json(&node),
        Err(error) => error_json(&error),
    }
}

pub fn generator_create_scene2d(value: &Value) -> String {
    let request: SceneCreateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut scene = osb_api::storyboarding2d::Scene2d {
        name: request.name,
        index: request.index,
        ..Default::default()
    };
    scene.reindex_nodes();
    to_json(&scene)
}

pub fn generator_create_scene3d(value: &Value) -> String {
    let request: SceneCreateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let mut scene = Scene3d {
        name: request.name,
        index: request.index,
        ..Default::default()
    };
    scene.reindex_nodes();
    to_json(&scene)
}

pub fn generator_generate_scene(value: &Value) -> String {
    let request: SceneGenerateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let options = request.resolve();
    let sampling = crate::generate::bake_sampling(&osb_api::CommandSampling::default(), &options);
    let baked = if let Some(scene) = request.scene.scene2d {
        bake_scene2d(&scene, &sampling)
    } else if let Some(scene) = request.scene.scene3d {
        bake_scene3d(&scene, &sampling)
    } else {
        Err("Generator.generateScene requires a 2d or 3d scene".to_string())
    };
    match baked {
        Ok(mut storyboard) => {
            storyboard.apply_in_out_points();
            crate::generate::apply_to_storyboard(
                &mut storyboard,
                &options,
                &std::collections::HashMap::new(),
            );
            to_json(&osb_api::storyboard::Storyboard::from(&storyboard))
        }
        Err(error) => error_json(&error),
    }
}

/// Bakes a 2D scene value into a fresh runtime storyboard.
pub(crate) fn bake_scene2d(
    scene: &osb_api::storyboarding2d::Scene2d,
    sampling: &crate::generate::BakeSampling,
) -> Result<osb_runtime::storyboarding::Storyboard, String> {
    let scene_value = serde_json::to_value(scene).map_err(|error| error.to_string())?;
    let scene = crate::helpers::parse_scene2d(&scene_value)?;
    Ok(scene.bake(&scene2d_options(sampling)))
}

fn scene2d_options(sampling: &crate::generate::BakeSampling) -> Scene2dOptions {
    Scene2dOptions {
        time_step: sampling.time_step,
        sampling: sampling.sampling,
        ..Scene2dOptions::default()
    }
}

/// Bakes a 3D scene value through the fallback camera into a fresh runtime storyboard.
pub(crate) fn bake_scene3d(
    scene: &osb_api::storyboarding3d::Scene3d,
    sampling: &crate::generate::BakeSampling,
) -> Result<osb_runtime::storyboarding::Storyboard, String> {
    let mut scene_value = serde_json::to_value(scene).map_err(|error| error.to_string())?;
    if let Some(object) = scene_value.as_object_mut() {
        let camera = serde_json::to_value(crate::world_ops::fallback_camera3d())
            .map_err(|error| error.to_string())?;
        object.insert("camera".to_string(), camera);
    }
    let input: Bake3dInput = parse(&scene_value)?;
    let (mut root, camera, mut options) = build_scene_with_camera(&input);
    options.time_step = sampling.time_step;
    options.sampling = sampling.sampling;
    crate::scene3d::attach_scene2d(&mut root, &input.nodes)?;
    let world = World3d {
        root,
        camera,
        ..Default::default()
    };
    Ok(world.bake(&options, &scene2d_options(sampling)))
}

pub fn generator_node2d_value(value: &Value) -> Result<osb_api::storyboarding2d::Node2d, String> {
    let request: Node2dCreateRequest = parse(value)?;
    Ok(osb_api::storyboarding2d::Node2d {
        name: request.name,
        layer: request.layer,
        ..Default::default()
    })
}

pub fn generator_node3d_value(value: &Value) -> Result<Node3d, String> {
    let request: Node3dCreateRequest = parse(value)?;
    Ok(Node3d {
        kind: Some(osb_api::storyboarding3d::Node3dKind::Group),
        name: request.name,
        layer: request.layer,
        ..empty_node3d()
    })
}

pub fn generator_create_node2d(value: &Value) -> String {
    match generator_node2d_value(value) {
        Ok(node) => to_json(&node),
        Err(error) => error_json(&error),
    }
}

pub fn generator_create_node3d(value: &Value) -> String {
    match generator_node3d_value(value) {
        Ok(node) => to_json(&node),
        Err(error) => error_json(&error),
    }
}

pub(crate) fn empty_node3d() -> Node3d {
    Node3d {
        index: 0,
        id: None,
        name: None,
        layer: None,
        kind: None,
        sprite: String::new(),
        origin: None,
        additive: None,
        position: Vec::new(),
        scale: Vec::new(),
        rotation: Vec::new(),
        pivot: Vec::new(),
        sprite_scale: Vec::new(),
        sprite_rotation: Vec::new(),
        rotation_mode: None,
        frames: Vec::new(),
        frame_delay: None,
        z_depth: Vec::new(),
        color: Vec::new(),
        opacity: Vec::new(),
        inherits_color: None,
        inherits_opacity: None,
        inherits_rotation: None,
        inherits_z_depth: None,
        use_distance_fade: None,
        sorter: None,
        sort_index: None,
        draw_below_parent: None,
        in_point: None,
        out_point: None,
        children_inherit_layer: None,
        within_composition: None,
        is_scene: None,
        is_camera: None,
        has_3d: None,
        was_3d: None,
        start: Vec::new(),
        end: Vec::new(),
        thickness: Vec::new(),
        rotation_x: Vec::new(),
        rotation_y: Vec::new(),
        rotation_z: Vec::new(),
        orientation: Vec::new(),
        start_thickness: Vec::new(),
        end_thickness: Vec::new(),
        edge_sprite: None,
        cap_sprite: None,
        oriented_caps: None,
        edge_overlap: None,
        cap_overlap: None,
        enable_start_cap: None,
        enable_end_cap: None,
        points: Vec::new(),
        vertices: Vec::new(),
        faces: Vec::new(),
        materials: Default::default(),
        bitmap_size: None,
        timeline: None,
        children: Vec::new(),
        scene2d: None,
    }
}

pub fn generator_camera2d_value(
    value: &Value,
) -> Result<osb_api::storyboarding2d::Camera2d, String> {
    let request: GeneratorCamera2dCreateRequest = parse(value)?;
    Ok(osb_api::storyboarding2d::Camera2d {
        name: request.name,
        index: request.index,
        ..Default::default()
    })
}

pub fn generator_camera3d_value(value: &Value) -> Result<Camera3d, String> {
    let request: GeneratorCamera3dCreateRequest = parse(value)?;
    Ok(Camera3d {
        name: request.name,
        index: request.index,
        kind: request.kind,
        ..Camera3d::default()
    })
}

pub fn generator_create_camera2d(value: &Value) -> String {
    match generator_camera2d_value(value) {
        Ok(camera) => to_json(&camera),
        Err(error) => error_json(&error),
    }
}

pub fn generator_create_camera3d(value: &Value) -> String {
    match generator_camera3d_value(value) {
        Ok(camera) => to_json(&camera),
        Err(error) => error_json(&error),
    }
}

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
    let response = match op {
        "Layer2d.createSprite" | "Layer2d.createAnimation" => scene2d_create_sprite(value),
        "Layer2d.createLine" => line2d_create(value),
        "Layer2d.createTriangle" => triangle2d_create(value),
        "Layer2d.createMesh" => mesh2d_create(value),
        "Layer3d.createSprite" | "Layer3d.createAnimation" => scene3d_create_sprite(value),
        "Layer3d.createLine" => line3d_create(value),
        "Layer3d.createLineEx" => line3d_ex_create(value),
        "Layer3d.createTriangle" => triangle3d_create(value),
        "Layer3d.createMesh" => mesh3d_create(value),
        _ => return error_json(&format!("unsupported layer factory: {op}")),
    };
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

/// One placed text unit: its mapset-relative texture and its offset from the text anchor
/// in storyboard pixels (`+y` down).
pub struct TextUnitPlacement {
    pub path: String,
    pub offset: (f64, f64),
}

fn position_channel(x: f64, y: f64) -> osb_api::storyboarding2d::Transform2d {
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

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn node_add_child_converts_sprites_and_groups() {
        let value = json!({
            "node": { "name": "root" },
            "child": {
                "texturePath": "sb/dot.png",
                "origin": "Centre",
                "position": { "x": 3, "y": 4 }
            }
        });
        let output: Value = serde_json::from_str(&node2d_add_child(&value)).unwrap();
        assert_eq!(output["children"][0]["index"], 0);
        assert_eq!(output["children"][0]["sprite"]["texturePath"], "sb/dot.png");
        assert_eq!(
            output["children"][0]["transform"]["position"]["keys"][0]["value"][0],
            3.0
        );

        let value = json!({
            "node": { "name": "root" },
            "child": {
                "identifier": "Group",
                "osbLayer": "Foreground",
                "sprites": [{ "texturePath": "sb/a.png", "origin": "Centre" }]
            }
        });
        let output: Value = serde_json::from_str(&node2d_add_child(&value)).unwrap();
        assert_eq!(output["children"][0]["layer"], "Foreground");
        assert_eq!(output["children"][0]["children"][0]["index"], 0);
        assert_eq!(
            output["children"][0]["children"][0]["sprite"]["texturePath"],
            "sb/a.png"
        );

        let value = json!({
            "node": { "name": "root" },
            "children": [
                { "name": "native" },
                { "texturePath": "sb/b.png", "origin": "Centre" }
            ]
        });
        let output: Value = serde_json::from_str(&node2d_add_children(&value)).unwrap();
        let children = output["children"].as_array().unwrap();
        assert_eq!(children.len(), 2);
        assert_eq!(children[0]["index"], 0);
        assert_eq!(children[1]["index"], 1);
        assert_eq!(children[1]["sprite"]["texturePath"], "sb/b.png");
    }

    #[test]
    fn node3d_add_children_converts_generic_children_and_rejects_cameras() {
        let value = json!({
            "node": { "name": "root", "kind": "group" },
            "children": [
                {
                    "texturePath": "sb/dot.png",
                    "origin": "TopLeft",
                    "additive": true
                },
                {
                    "identifier": "Group",
                    "osbLayer": "Pass",
                    "sprites": [{ "texturePath": "sb/group.png", "origin": "Centre" }]
                }
            ]
        });
        let output: Value = serde_json::from_str(&node3d_add_children(&value)).unwrap();
        let children = output["children"].as_array().unwrap();
        assert_eq!(children.len(), 2);
        assert_eq!(children[0]["index"], 0);
        assert_eq!(children[0]["kind"], "sprite");
        assert_eq!(children[0]["sprite"], "sb/dot.png");
        assert_eq!(children[0]["origin"], 0);
        assert_eq!(children[0]["additive"], true);
        assert_eq!(children[1]["index"], 1);
        assert_eq!(children[1]["kind"], "group");
        assert_eq!(children[1]["children"][0]["sprite"], "sb/group.png");

        let invalid = json!({
            "node": { "name": "root", "kind": "group" },
            "children": [{ "name": "camera", "isCamera": true }]
        });
        let output: Value = serde_json::from_str(&node3d_add_children(&invalid)).unwrap();
        assert!(output["error"].is_string());
    }
}
