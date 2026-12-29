#[allow(unused_imports)]
use super::*;

pub(super) fn node3d_sprite_typed(request: Sprite3dCreateRequest) -> Result<Node3d, String> {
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
    node.dof_sprites = request.dof_sprites;
    node.lod_sprites = request.lod_sprites;
    node.dof_disabled = request.dof_disabled;
    node.lod_disabled = request.lod_disabled;
    node.dof_level = request.dof_level;
    node.lod_level = request.lod_level;
    if let Some(loop_type) = request.loop_type {
        node.rotation_mode = None;
        let _ = loop_type;
    }
    Ok(node)
}

pub(super) fn node3d_sprite(value: &Value) -> Result<Node3d, String> {
    let request = parse::<Sprite3dCreateRequest>(value)?;
    node3d_sprite_typed(request)
}

pub(super) fn scene2d_sprite_node(
    request: Sprite2dCreateRequest,
) -> osb_api::storyboarding2d::Node2d {
    osb_api::storyboarding2d::Node2d {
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
        dof_disabled: request.dof_disabled,
        lod_disabled: request.lod_disabled,
        dof_level: request.dof_level,
        lod_level: request.lod_level,
        dof_sprites: request.dof_sprites,
        lod_sprites: request.lod_sprites,
        ..Default::default()
    }
}

pub fn scene2d_create_sprite_typed(request: Sprite2dCreateRequest) -> String {
    to_json(&scene2d_sprite_node(request))
}

pub fn scene2d_create_sprite(value: &Value) -> String {
    match parse::<Sprite2dCreateRequest>(value) {
        Ok(request) => scene2d_create_sprite_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn scene3d_create_sprite(value: &Value) -> String {
    match node3d_sprite(value) {
        Ok(node) => to_json(&node),
        Err(error) => error_json(&error),
    }
}

pub fn generator_create_scene2d_typed(request: SceneCreateRequest) -> String {
    let mut scene = osb_api::storyboarding2d::Scene2d {
        name: request.name,
        index: request.index,
        ..Default::default()
    };
    scene.reindex_nodes();
    to_json(&scene)
}

pub fn generator_create_scene2d(value: &Value) -> String {
    match parse::<SceneCreateRequest>(value) {
        Ok(request) => generator_create_scene2d_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn generator_create_scene3d_typed(request: SceneCreateRequest) -> String {
    let mut scene = Scene3d {
        name: request.name,
        index: request.index,
        ..Default::default()
    };
    scene.reindex_nodes();
    to_json(&scene)
}

pub fn generator_create_scene3d(value: &Value) -> String {
    match parse::<SceneCreateRequest>(value) {
        Ok(request) => generator_create_scene3d_typed(request),
        Err(error) => error_json(&error),
    }
}

pub fn generator_generate_scene_typed(request: SceneGenerateRequest) -> String {
    let options = request.resolve();
    let sampling = crate::generate::bake_sampling(&osb_api::CommandSampling::default(), &options);
    let baked = if let Some(scene) = request.scene.scene2d {
        bake_scene2d(&scene, &sampling)
    } else if let Some(scene) = request.scene.scene3d {
        bake_scene3d(&scene, &sampling, options.occlusion.as_ref())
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
            let sampling = options.sampling.clone().unwrap_or_default();
            crate::generate::apply_easing_bake_to_storyboard(&mut storyboard, &sampling, &options);
            to_json(&osb_api::storyboard::Storyboard::from(&storyboard))
        }
        Err(error) => error_json(&error),
    }
}

pub fn generator_generate_scene(value: &Value) -> String {
    match parse::<SceneGenerateRequest>(value) {
        Ok(request) => generator_generate_scene_typed(request),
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

pub(super) fn scene2d_options(sampling: &crate::generate::BakeSampling) -> Scene2dOptions {
    Scene2dOptions {
        time_step: sampling.time_step,
        sampling: sampling.sampling,
        multithreaded: sampling.multithreaded,
        ..Scene2dOptions::default()
    }
}

/// Bakes a 3D scene value through the fallback camera into a fresh runtime storyboard.
pub(crate) fn bake_scene3d(
    scene: &osb_api::storyboarding3d::Scene3d,
    sampling: &crate::generate::BakeSampling,
    occlusion: Option<&osb_api::storyboarding3d::OcclusionOptions>,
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
    options.multithreaded = sampling.multithreaded;
    if let Some(occlusion) = occlusion {
        options.occlusion = occlusion.clone();
    }
    crate::scene3d::attach_scene2d(&mut root, &input.nodes)?;
    let world = World3d {
        root,
        camera,
        ..Default::default()
    };
    Ok(world.bake(&options, &scene2d_options(sampling)))
}

pub fn generator_node2d_value_typed(
    request: Node2dCreateRequest,
) -> Result<osb_api::storyboarding2d::Node2d, String> {
    Ok(osb_api::storyboarding2d::Node2d {
        name: request.name,
        layer: request.layer,
        ..Default::default()
    })
}

pub fn generator_node2d_value(value: &Value) -> Result<osb_api::storyboarding2d::Node2d, String> {
    let request = parse::<Node2dCreateRequest>(value)?;
    generator_node2d_value_typed(request)
}

pub fn generator_node3d_value_typed(request: Node3dCreateRequest) -> Result<Node3d, String> {
    Ok(Node3d {
        kind: Some(osb_api::storyboarding3d::Node3dKind::Group),
        name: request.name,
        layer: request.layer,
        ..empty_node3d()
    })
}

pub fn generator_node3d_value(value: &Value) -> Result<Node3d, String> {
    let request = parse::<Node3dCreateRequest>(value)?;
    generator_node3d_value_typed(request)
}

pub fn generator_create_node2d_typed(request: Node2dCreateRequest) -> String {
    match generator_node2d_value_typed(request) {
        Ok(node) => to_json(&node),
        Err(error) => error_json(&error),
    }
}

pub fn generator_create_node2d(value: &Value) -> String {
    match generator_node2d_value(value) {
        Ok(node) => to_json(&node),
        Err(error) => error_json(&error),
    }
}

pub fn generator_create_node3d_typed(request: Node3dCreateRequest) -> String {
    match generator_node3d_value_typed(request) {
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
        active_spans: Vec::new(),
        effects: Vec::new(),
        dof_disabled: false,
        lod_disabled: false,
        dof_level: 0,
        lod_level: 0,
        dof_sprites: Vec::new(),
        lod_sprites: Vec::new(),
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

pub fn generator_camera2d_value_typed(
    request: GeneratorCamera2dCreateRequest,
) -> Result<osb_api::storyboarding2d::Camera2d, String> {
    Ok(osb_api::storyboarding2d::Camera2d {
        name: request.name,
        index: request.index,
        ..Default::default()
    })
}

pub fn generator_camera2d_value(
    value: &Value,
) -> Result<osb_api::storyboarding2d::Camera2d, String> {
    let request = parse::<GeneratorCamera2dCreateRequest>(value)?;
    generator_camera2d_value_typed(request)
}

pub fn generator_camera3d_value_typed(
    request: GeneratorCamera3dCreateRequest,
) -> Result<Camera3d, String> {
    Ok(Camera3d {
        name: request.name,
        index: request.index,
        kind: request.kind,
        occlusion: request.occlusion,
        ..Camera3d::default()
    })
}

pub fn generator_camera3d_value(value: &Value) -> Result<Camera3d, String> {
    let request = parse::<GeneratorCamera3dCreateRequest>(value)?;
    generator_camera3d_value_typed(request)
}

pub fn generator_create_camera2d_typed(request: GeneratorCamera2dCreateRequest) -> String {
    match generator_camera2d_value_typed(request) {
        Ok(camera) => to_json(&camera),
        Err(error) => error_json(&error),
    }
}

pub fn generator_create_camera2d(value: &Value) -> String {
    match generator_camera2d_value(value) {
        Ok(camera) => to_json(&camera),
        Err(error) => error_json(&error),
    }
}

pub fn generator_create_camera3d_typed(request: GeneratorCamera3dCreateRequest) -> String {
    match generator_camera3d_value_typed(request) {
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
