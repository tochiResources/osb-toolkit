#[allow(unused_imports)]
use super::*;

pub(super) fn apply_space_to_camera(
    camera: &Camera3d,
    space: &WorldSpace,
    explicit_space: bool,
) -> Camera3d {
    let mut camera = camera.clone();
    if camera.near_clip.is_empty() {
        camera.near_clip.push(osb_api::storyboarding3d::Keyframe1 {
            time: 0.0,
            value: space.near_clip,
        });
    }
    if camera.far_clip.is_empty() {
        camera.far_clip.push(osb_api::storyboarding3d::Keyframe1 {
            time: 0.0,
            value: space.far_clip,
        });
    }
    if explicit_space {
        if camera.dof_focus.is_empty() {
            camera.dof_focus.push(osb_api::storyboarding3d::Keyframe1 {
                time: 0.0,
                value: space.dof_focus,
            });
        }
        if camera.dof_range.is_empty() {
            camera.dof_range.push(osb_api::storyboarding3d::Keyframe1 {
                time: 0.0,
                value: space.dof_range,
            });
        }
        if camera.dof_max_blur.is_empty() {
            camera
                .dof_max_blur
                .push(osb_api::storyboarding3d::Keyframe1 {
                    time: 0.0,
                    value: space.dof_max_blur,
                });
        }
    }
    camera
}

pub(super) fn active_world_camera_value(
    world: &World,
    time: Option<f64>,
    dimension: DimensionKind,
) -> Option<&SceneCameraValue> {
    let mut best: Option<(i64, usize, &SceneCameraValue)> = None;
    for (position, camera) in world.cameras.iter().enumerate() {
        if camera_dimension(camera) != Some(dimension) {
            continue;
        }
        let (index, _, active) = camera_info_at(camera, time);
        if !active {
            continue;
        }
        let sort_index = index.unwrap_or(position as i64);
        if best.as_ref().is_none_or(|(best_index, best_pos, _)| {
            (sort_index, position) >= (*best_index, *best_pos)
        }) {
            best = Some((sort_index, position, camera));
        }
    }
    best.map(|(_, _, camera)| camera).or_else(|| {
        world
            .cameras
            .iter()
            .find(|camera| camera_dimension(camera) == Some(dimension))
    })
}

/// The default 3D camera used when a scene is baked without a world camera.
pub(crate) fn fallback_camera3d() -> Camera3d {
    Camera3d {
        position: vec![osb_api::storyboarding3d::Keyframe3 {
            time: 0.0,
            value: [0.0, 0.0, 5.0],
        }],
        ..Default::default()
    }
}

pub(super) fn world_node_input(world: &World) -> Result<NodeInput, String> {
    let value = serde_json::to_value(world).map_err(|error| error.to_string())?;
    let mut input = serde_json::Map::new();
    if let Some(object) = value.as_object() {
        for key in [
            "name",
            "position",
            "scale",
            "rotation",
            "rotationX",
            "rotationY",
            "rotationZ",
            "orientation",
            "pivot",
            "zDepth",
            "color",
            "opacity",
            "timeline",
        ] {
            if let Some(value) = object.get(key) {
                input.insert(key.to_string(), value.clone());
            }
        }
    }
    serde_json::from_value(Value::Object(input)).map_err(|error| error.to_string())
}

pub(super) fn wrap_world_root_3d(
    world: &World,
    root: osb_runtime::storyboarding3d::node::Node3d,
) -> Result<osb_runtime::storyboarding3d::node::Node3d, String> {
    let input = world_node_input(world)?;
    let mut node = build_node_base(&input);
    node.children.push(Box::new(root));
    Ok(node)
}

pub(super) fn keyframe3_2d_channel(keys: &[osb_api::storyboarding3d::Keyframe3]) -> Value {
    json!({
        "keys": keys.iter().map(|key| json!({
            "time": key.time,
            "value": [key.value[0], key.value[1]],
        })).collect::<Vec<Value>>()
    })
}

pub(super) fn keyframe3_z_channel(keys: &[osb_api::storyboarding3d::Keyframe3]) -> Value {
    json!({
        "keys": keys.iter().map(|key| json!({
            "time": key.time,
            "value": [key.value[2]],
        })).collect::<Vec<Value>>()
    })
}

pub(super) fn keyframe1_channel(keys: &[osb_api::storyboarding3d::Keyframe1]) -> Value {
    json!({
        "keys": keys.iter().map(|key| json!({
            "time": key.time,
            "value": [key.value],
        })).collect::<Vec<Value>>()
    })
}

pub(super) fn keyframe4_channel(keys: &[osb_api::storyboarding3d::Keyframe4]) -> Value {
    json!({
        "keys": keys.iter().map(|key| json!({
            "time": key.time,
            "value": key.value,
        })).collect::<Vec<Value>>()
    })
}

pub(super) fn wrap_world_root_2d(world: &World, root: Node2d) -> Result<Node2d, String> {
    let mut transform = serde_json::Map::new();
    if !world.position.is_empty() {
        transform.insert(
            "position".to_string(),
            keyframe3_2d_channel(&world.position),
        );
    }
    if !world.scale.is_empty() {
        transform.insert("scale".to_string(), keyframe3_2d_channel(&world.scale));
    }
    if !world.rotation_z.is_empty() {
        transform.insert("rotation".to_string(), keyframe1_channel(&world.rotation_z));
    } else if !world.rotation.is_empty() {
        transform.insert("rotation".to_string(), keyframe3_z_channel(&world.rotation));
    }
    if !world.opacity.is_empty() {
        transform.insert("opacity".to_string(), keyframe1_channel(&world.opacity));
    }
    if !world.color.is_empty() {
        transform.insert("color".to_string(), keyframe4_channel(&world.color));
    }
    let value = json!({
        "root": {
            "name": world.name,
            "transform": Value::Object(transform),
        }
    });
    let mut wrapper = crate::helpers::parse_scene2d(&value)?.root;
    wrapper.children.push(Box::new(root));
    Ok(wrapper)
}

pub(super) fn options2d(options: &BakeOptions) -> Scene2dOptions {
    Scene2dOptions {
        start_time: options.start_time.unwrap_or(0.0),
        end_time: options.end_time.unwrap_or(0.0),
        time_step: options.time_step.unwrap_or(16.0),
        tolerance_2d: options.tolerance_2d.unwrap_or(0.1),
        tolerance_1d: options.tolerance_1d.unwrap_or(0.001),
        decimals: options.decimals.unwrap_or(3),
        sampling: Default::default(),
        multithreaded: options.multithreaded.unwrap_or(true),
    }
}

#[allow(clippy::too_many_arguments)]
pub(crate) fn bake_scene_input(
    scene: &Scene,
    options: &BakeOptions,
    space: &WorldSpace,
    explicit_space: bool,
    world: &World,
    camera2d: Option<&Camera2d>,
    camera3d: Option<&Camera3d>,
    storyboard: &mut RuntimeStoryboard,
) -> Result<(), String> {
    if let Some(scene2d) = &scene.scene2d {
        let value = serde_json::to_value(scene2d).map_err(|error| error.to_string())?;
        let mut runtime_scene = crate::helpers::parse_scene2d(&value)?;
        runtime_scene.root = wrap_world_root_2d(world, std::mem::take(&mut runtime_scene.root))?;
        let camera = match camera2d {
            Some(camera) => {
                let value = serde_json::to_value(camera).map_err(|error| error.to_string())?;
                crate::helpers::parse_camera2d(Some(&value))?
            }
            None => osb_runtime::storyboarding::Camera2d::identity(),
        };
        runtime_scene.bake_into_with_camera(storyboard, &camera, &options2d(options));
        return Ok(());
    }
    let Some(scene3d) = &scene.scene3d else {
        return Err("scene input needs scene2d or scene3d".to_string());
    };
    let selected_camera = camera3d.cloned().unwrap_or_else(fallback_camera3d);
    let camera = apply_space_to_camera(&selected_camera, space, explicit_space);
    let mut input_value = serde_json::to_value(scene3d).map_err(|error| error.to_string())?;
    if let Some(object) = input_value.as_object_mut() {
        object.insert(
            "camera".to_string(),
            serde_json::to_value(&camera).map_err(|error| error.to_string())?,
        );
    }
    let input: Bake3dInput = parse(&input_value)?;
    let (root, camera, mut bake_options) = build_scene_with_camera(&input);
    if let Some(multithreaded) = options.multithreaded {
        bake_options.multithreaded = multithreaded;
    }
    let root = wrap_world_root_3d(world, root)?;
    let world3d = World3d {
        root,
        camera,
        ..Default::default()
    };
    world3d.bake_into(storyboard, &bake_options, &options2d(options));
    Ok(())
}

pub fn world_generate(value: &Value) -> String {
    let request: WorldGenerateRequest = match parse(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let world = &request.world;
    let space = runtime_world_space_for_world(world);
    let explicit_space = world.space.is_some();
    let mut storyboard = RuntimeStoryboard::new();
    let time = request.options.start_time;
    let active_scene = active_world_scene(world, time);
    let mut scenes: Vec<Scene> = Vec::new();
    if active_scene.found {
        if let Some(scene) = active_scene
            .position
            .and_then(|position| world.scenes.get(position))
        {
            scenes.push(scene.clone());
        }
    } else {
        scenes.extend(world.scenes.iter().cloned());
    }
    let active_timeline = active_world_timeline(world, time);
    if let Some(position) = active_timeline.position {
        if let Some(timeline) = world.timelines.get(position) {
            scenes.extend(timeline.scenes.iter().cloned());
        }
    }
    let camera3d = active_world_camera_value(world, time, DimensionKind::ThreeD)
        .and_then(|camera| camera.camera3d.clone());
    let camera2d = active_world_camera_value(world, time, DimensionKind::TwoD)
        .and_then(|camera| camera.camera2d.clone());
    for scene in &scenes {
        if let Err(error) = bake_scene_input(
            scene,
            &request.options,
            &space,
            explicit_space,
            world,
            camera2d.as_ref(),
            camera3d.as_ref(),
            &mut storyboard,
        ) {
            return error_json(&error);
        }
    }
    if !world.children.is_empty() {
        let elements = Scene {
            scene2d: None,
            scene3d: Some(Scene3d {
                nodes: world.children.clone(),
                options: request.options,
                ..Default::default()
            }),
        };
        if let Err(error) = bake_scene_input(
            &elements,
            &request.options,
            &space,
            explicit_space,
            world,
            camera2d.as_ref(),
            camera3d.as_ref(),
            &mut storyboard,
        ) {
            return error_json(&error);
        }
    }
    to_json(&osb_api::storyboard::Storyboard::from(&storyboard))
}
