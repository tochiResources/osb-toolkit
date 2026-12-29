#[allow(unused_imports)]
use super::*;

pub(super) fn camera3d_from_api(input: &Camera3d) -> Result<RuntimeCamera3d, String> {
    let json = serde_json::to_value(input).map_err(|error| error.to_string())?;
    let runtime: osb_runtime::storyboarding3d::input::CameraInput = parse(&json)?;
    Ok(osb_runtime::storyboarding3d::build_camera(&runtime))
}

pub fn camera3d_state_at_typed(request: Camera3dStateRequest) -> String {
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
        occlusion: request.camera.occlusion.clone(),
    })
}

pub fn camera3d_state_at(value: &Value) -> String {
    match parse::<Camera3dStateRequest>(value) {
        Ok(request) => camera3d_state_at_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn object3d_state_at_typed(request: Object3dStateRequest) -> String {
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
    let base_node = node.base_node();
    to_json(&Object3dState {
        world_transform: state.world_transform,
        color: state.color,
        opacity: state.opacity,
        rotation_xyz: state.rotation_xyz,
        z_depth: state.z_depth,
        rotation_before: state.rotation_before,
        time: state.time,
        determinant: state.determinant,
        dof_level: base_node.dof_level,
        dof_disabled: base_node.dof_disabled,
        lod_level: base_node.lod_level,
        lod_disabled: base_node.lod_disabled,
        ..Default::default()
    })
}

pub fn object3d_state_at(value: &Value) -> String {
    match parse::<Object3dStateRequest>(value) {
        Ok(request) => object3d_state_at_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn object3d_rotation_flip_typed(request: Object3dRotationFlipRequest) -> String {
    let mut state = request.state;
    if request.flip.unwrap_or(false) {
        state.rotation_xyz = -state.rotation_xyz;
    }
    to_json(&state)
}

pub fn object3d_rotation_flip(value: &Value) -> String {
    match parse::<Object3dRotationFlipRequest>(value) {
        Ok(request) => object3d_rotation_flip_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn camera3d_to_screen_space_typed(request: Camera3dToScreenSpaceRequest) -> String {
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

pub fn camera3d_to_screen_space(value: &Value) -> String {
    match parse::<Camera3dToScreenSpaceRequest>(value) {
        Ok(request) => camera3d_to_screen_space_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn camera3d_linearize_z_typed(request: Camera3dLinearizeZRequest) -> String {
    let camera = request.camera;
    let z = (2.0 * camera.near_clip)
        / (camera.far_clip + camera.near_clip - request.z * (camera.far_clip - camera.near_clip));
    to_json(&osb_api::response::ScalarResult { value: z })
}

pub fn camera3d_linearize_z(value: &Value) -> String {
    match parse::<Camera3dLinearizeZRequest>(value) {
        Ok(request) => camera3d_linearize_z_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn node2d_add_child_typed(request: Node2dAddChildRequest) -> String {
    let mut node = request.node;
    node.reindex_children();
    let mut child = osb_api::convert_node2d_child(request.child);
    child.reindex(node.children.len());
    node.children.push(child);
    to_json(&node)
}

pub fn node2d_add_child(value: &Value) -> String {
    match parse::<Node2dAddChildRequest>(value) {
        Ok(request) => node2d_add_child_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn node2d_add_children_typed(request: Node2dAddChildrenRequest) -> String {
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

pub fn node2d_add_children(value: &Value) -> String {
    match parse::<Node2dAddChildrenRequest>(value) {
        Ok(request) => node2d_add_children_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn node2d_time_range_typed(request: Node2dTimeRangeRequest) -> String {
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

pub fn node2d_time_range(value: &Value) -> String {
    match parse::<Node2dTimeRangeRequest>(value) {
        Ok(request) => node2d_time_range_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn object2d_state_at_typed(request: Object2dStateRequest) -> String {
    let node_value = match serde_json::to_value(request.node) {
        Ok(value) => value,
        Err(error) => return error_json(&error.to_string()),
    };
    let node = match crate::helpers::parse_node2d(&node_value) {
        Ok(node) => node,
        Err(error) => return error_json(&error),
    };
    let time = request.time;
    let base_node = node.base_node();
    to_json(&Object2dState {
        position: node.position_at(time),
        scale: node.scale_at(time),
        rotation: node.rotation_at(time),
        opacity: node.opacity_at(time),
        color: node.color_at(time),
        anchor: node.anchor_at(time),
        dof_level: base_node.dof_level,
        dof_disabled: base_node.dof_disabled,
        lod_level: base_node.lod_level,
        lod_disabled: base_node.lod_disabled,
    })
}

pub fn object2d_state_at(value: &Value) -> String {
    match parse::<Object2dStateRequest>(value) {
        Ok(request) => object2d_state_at_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn camera2d_state_at_typed(request: Camera2dStateRequest) -> String {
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

pub fn camera2d_state_at(value: &Value) -> String {
    match parse::<Camera2dStateRequest>(value) {
        Ok(request) => camera2d_state_at_typed(request),
        Err(error) => error_json(&error),
    }
}
