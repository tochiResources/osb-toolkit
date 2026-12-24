#[allow(unused_imports)]
use super::*;

pub(super) fn vector3_json(value: Vec3) -> Vector3 {
    Vector3 {
        x: value.x,
        y: value.y,
        z: value.z,
    }
}

pub fn world_space_result(space: &WorldSpace) -> WorldSpaceResult {
    WorldSpaceResult {
        scale: space.scale,
        size: vector3_json(space.size),
        identity: space.identity,
        matrix: space.matrix,
    }
}

pub(super) fn default_world_input() -> World {
    World {
        name: None,
        space: Some(ApiWorldSpace::default()),
        ..World::default()
    }
}

pub(super) fn world_from_create(request: WorldCreateRequest, kind: Option<DimensionKind>) -> World {
    let mut world = default_world_input();
    world.name = request.name;
    world.space = Some(request.space.unwrap_or_default());
    world.position = request.position;
    world.scale = request.scale;
    world.rotation = request.rotation;
    world.rotation_x = request.rotation_x;
    world.rotation_y = request.rotation_y;
    world.rotation_z = request.rotation_z;
    world.orientation = request.orientation;
    world.pivot = request.pivot;
    world.z_depth = request.z_depth;
    world.color = request.color;
    world.opacity = request.opacity;
    world.timeline = request.timeline;
    world.children = request.children;
    if let Some(kind) = kind {
        world.scenes.push(empty_scene(kind));
    }
    world.reindex_nodes();
    world
}

pub(super) fn empty_scene(kind: DimensionKind) -> Scene {
    match kind {
        DimensionKind::TwoD => Scene {
            scene2d: Some(Scene2d::default()),
            scene3d: None,
        },
        DimensionKind::ThreeD => Scene {
            scene2d: None,
            scene3d: Some(Scene3d::default()),
        },
    }
}

// -- world / scene / timeline operations ------------------------------------

pub(super) fn validate_node3d(node: &osb_api::storyboarding3d::Node3d) -> Result<(), String> {
    if node.is_scene.unwrap_or(false) {
        return Err(
            "a scene node may only be added to a world or timeline; use World.addScene or TimelineContext.addScene"
                .to_string(),
        );
    }
    if node.is_camera.unwrap_or(false) {
        return Err("a camera node may only be added to a world; use World.addCamera".to_string());
    }
    for child in &node.children {
        validate_node3d(child)?;
    }
    Ok(())
}

pub(super) fn validate_camera3d(camera: &Camera3d) -> Result<(), String> {
    for child in &camera.children {
        validate_node3d(child)?;
    }
    Ok(())
}

pub(super) fn validate_scene(scene: &Scene) -> Result<(), String> {
    if let Some(scene2d) = &scene.scene2d {
        for timeline in &scene2d.timelines {
            validate_timeline(timeline)?;
        }
        return Ok(());
    }
    if let Some(scene3d) = &scene.scene3d {
        for node in &scene3d.nodes {
            validate_node3d(node)?;
        }
        for timeline in &scene3d.timelines {
            validate_timeline(timeline)?;
        }
        return Ok(());
    }
    Err("scene input needs scene2d or scene3d".to_string())
}

pub(super) fn validate_timeline(timeline: &TimelineContext) -> Result<(), String> {
    for scene in &timeline.scenes {
        validate_scene(scene)?;
    }
    Ok(())
}

pub(super) fn validate_world(world: &World) -> Result<(), String> {
    for scene in &world.scenes {
        validate_scene(scene)?;
    }
    for camera in &world.cameras {
        if let Some(camera3d) = &camera.camera3d {
            validate_camera3d(camera3d)?;
        }
    }
    for timeline in &world.timelines {
        validate_timeline(timeline)?;
    }
    for child in &world.children {
        validate_node3d(child)?;
    }
    Ok(())
}

pub(super) fn active_world_camera(world: &World, time: Option<f64>) -> ActiveItemResult {
    let entries = world
        .cameras
        .iter()
        .enumerate()
        .map(|(position, camera)| {
            let (index, name, active) = camera_info_at(camera, time);
            ActiveEntry {
                index,
                name,
                active,
                position: Some(position),
                dimension: camera_dimension(camera),
            }
        })
        .collect();
    pick_active("camera", time, entries)
}

pub(super) fn active_world_scene(world: &World, time: Option<f64>) -> ActiveItemResult {
    let entries = world
        .scenes
        .iter()
        .enumerate()
        .map(|(position, scene)| {
            let (index, name, dimension) = scene_meta(scene);
            ActiveEntry {
                index,
                name,
                active: scene_active_at(scene, time),
                position: Some(position),
                dimension,
            }
        })
        .collect();
    pick_active("scene", time, entries)
}

pub(super) fn active_world_timeline(world: &World, time: Option<f64>) -> ActiveItemResult {
    let entries = world
        .timelines
        .iter()
        .enumerate()
        .map(|(position, timeline)| ActiveEntry {
            index: timeline.index,
            name: timeline.name.clone(),
            active: timeline_has_active_commands(timeline, time),
            position: Some(position),
            dimension: None,
        })
        .collect();
    pick_active("timeline", time, entries)
}

pub fn world_create_typed(request: WorldCreateRequest) -> String {
    to_json(&world_from_create(request, None))
}

pub fn world_create(value: &Value) -> String {
    world_create_with(value, None)
}

/// `World2d.create` / `World3d.create`: a world with an initial empty scene of
/// the class dimension.
pub fn world_create_with_typed(request: WorldCreateRequest, kind: Option<DimensionKind>) -> String {
    to_json(&world_from_create(request, kind))
}

pub fn world_create_with(value: &Value, kind: Option<DimensionKind>) -> String {
    match parse::<WorldCreateRequest>(value) {
        Ok(request) => world_create_with_typed(request, kind),
        Err(error) => error_json(&error),
    }
}

pub fn world_add_scene_typed(request: WorldAddSceneRequest) -> String {
    if let Err(error) = validate_scene(&request.scene) {
        return error_json(&error);
    }
    let mut world = request.world;
    let mut scene = request.scene;
    scene.reindex_nodes();
    world.scenes.push(scene);
    world.reindex_nodes();
    to_json(&world)
}

pub fn world_add_scene(value: &Value) -> String {
    match parse::<WorldAddSceneRequest>(value) {
        Ok(request) => world_add_scene_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn world_add_camera_typed(request: WorldAddCameraRequest) -> String {
    let mut world = request.world;
    let mut camera = request.camera;
    camera.reindex_nodes();
    world.cameras.push(camera);
    if let Err(error) = validate_world(&world) {
        return error_json(&error);
    }
    world.reindex_nodes();
    to_json(&world)
}

pub fn world_add_camera(value: &Value) -> String {
    match parse::<WorldAddCameraRequest>(value) {
        Ok(request) => world_add_camera_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn world_add_timeline_typed(request: WorldAddTimelineRequest) -> String {
    if let Err(error) = validate_timeline(&request.timeline) {
        return error_json(&error);
    }
    let mut world = request.world;
    world.timelines.push(request.timeline);
    world.reindex_nodes();
    to_json(&world)
}

pub fn world_add_timeline(value: &Value) -> String {
    match parse::<WorldAddTimelineRequest>(value) {
        Ok(request) => world_add_timeline_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn world_active_camera_typed(request: WorldTimeRequest) -> String {
    to_json(&active_world_camera(&request.world, request.time))
}

pub fn world_active_camera(value: &Value) -> String {
    match parse::<WorldTimeRequest>(value) {
        Ok(request) => world_active_camera_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn world_active_scene_typed(request: WorldTimeRequest) -> String {
    to_json(&active_world_scene(&request.world, request.time))
}

pub fn world_active_scene(value: &Value) -> String {
    match parse::<WorldTimeRequest>(value) {
        Ok(request) => world_active_scene_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn world_active_timeline_typed(request: WorldTimeRequest) -> String {
    to_json(&active_world_timeline(&request.world, request.time))
}

pub fn world_active_timeline(value: &Value) -> String {
    match parse::<WorldTimeRequest>(value) {
        Ok(request) => world_active_timeline_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn world_space_typed(request: osb_api::world::WorldRequest) -> String {
    let space = runtime_world_space_for_world(&request.world);
    to_json(&world_space_result(&space))
}

pub fn world_space(value: &Value) -> String {
    match parse::<osb_api::world::WorldRequest>(value) {
        Ok(request) => world_space_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn camera2d_dof_at_typed(request: osb_api::runtime_objects::Camera2dDistanceRequest) -> String {
    let _ = request.distance;
    to_json(&WorldDofResult {
        opacity: 1.0,
        blur_px: 0.0,
    })
}

pub fn camera2d_dof_at(value: &Value) -> String {
    match parse::<osb_api::runtime_objects::Camera2dDistanceRequest>(value) {
        Ok(request) => camera2d_dof_at_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn camera2d_lod_at_typed(request: osb_api::runtime_objects::Camera2dDistanceRequest) -> String {
    let sample = osb_runtime::storyboarding3d::lod_at_distance(request.distance, 1.0);
    to_json(&LodSampleResult {
        level: sample.level,
        distance: sample.distance,
        ratio: sample.ratio,
        detail_scale: sample.detail_scale,
        distance_to_next: sample.distance_to_next,
    })
}

pub fn camera2d_lod_at(value: &Value) -> String {
    match parse::<osb_api::runtime_objects::Camera2dDistanceRequest>(value) {
        Ok(request) => camera2d_lod_at_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn camera3d_dof_at_typed(request: osb_api::runtime_objects::Camera3dDistanceRequest) -> String {
    let json = match serde_json::to_value(&request.camera) {
        Ok(json) => json,
        Err(error) => return error_json(&error.to_string()),
    };
    let input: osb_runtime::storyboarding3d::input::CameraInput = match parse(&json) {
        Ok(input) => input,
        Err(error) => return error_json(&error),
    };
    let camera = osb_runtime::storyboarding3d::build_camera(&input);
    use osb_runtime::storyboarding3d::Camera as _;
    let state = camera.state_at(0.0);
    let sample = state.dof_at(request.distance);
    to_json(&WorldDofResult {
        opacity: sample.opacity,
        blur_px: sample.blur_px,
    })
}

pub fn camera3d_dof_at(value: &Value) -> String {
    match parse::<osb_api::runtime_objects::Camera3dDistanceRequest>(value) {
        Ok(request) => camera3d_dof_at_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn camera3d_lod_at_typed(request: osb_api::runtime_objects::Camera3dDistanceRequest) -> String {
    let json = match serde_json::to_value(&request.camera) {
        Ok(json) => json,
        Err(error) => return error_json(&error.to_string()),
    };
    let input: osb_runtime::storyboarding3d::input::CameraInput = match parse(&json) {
        Ok(input) => input,
        Err(error) => return error_json(&error),
    };
    let camera = osb_runtime::storyboarding3d::build_camera(&input);
    use osb_runtime::storyboarding3d::Camera as _;
    let state = camera.state_at(0.0);
    let extent = (state.far_clip - state.near_clip).max(0.0);
    let sample = osb_runtime::storyboarding3d::lod_at_distance(request.distance, extent);
    to_json(&LodSampleResult {
        level: sample.level,
        distance: sample.distance,
        ratio: sample.ratio,
        detail_scale: sample.detail_scale,
        distance_to_next: sample.distance_to_next,
    })
}

pub fn camera3d_lod_at(value: &Value) -> String {
    match parse::<osb_api::runtime_objects::Camera3dDistanceRequest>(value) {
        Ok(request) => camera3d_lod_at_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn world_time_range(world: &World) -> Option<(f64, f64)> {
    let mut times = Vec::new();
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
    collect_times(
        &serde_json::to_value(world).unwrap_or(Value::Null),
        &mut times,
    );
    let start = times.iter().copied().reduce(f64::min)?;
    let end = times.iter().copied().reduce(f64::max)?;
    Some((start, end))
}

pub fn world_time_range_op_typed(request: osb_api::world::WorldRequest) -> String {
    let range = world_time_range(&request.world);
    to_json(&osb_api::scene_ops::TimeRangeResult {
        start: range.map(|(start, _)| start),
        end: range.map(|(_, end)| end),
    })
}

pub fn world_time_range_op(value: &Value) -> String {
    match parse::<osb_api::world::WorldRequest>(value) {
        Ok(request) => world_time_range_op_typed(request),
        Err(error) => error_json(&error),
    }
}
