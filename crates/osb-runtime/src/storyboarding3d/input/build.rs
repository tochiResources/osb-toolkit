#[allow(unused_imports)]
use super::*;

impl NodeInput {
    /// Re-eases every keyframe channel (including the per-field timeline and
    /// descendant nodes) so the resulting linear channel follows `easing`.
    pub fn apply_easing(&mut self, easing: OsbEasing, samples: usize) {
        ease_3(&mut self.position, easing, samples);
        ease_3(&mut self.scale, easing, samples);
        ease_3(&mut self.rotation, easing, samples);
        ease_1(&mut self.rotation_x, easing, samples);
        ease_1(&mut self.rotation_y, easing, samples);
        ease_1(&mut self.rotation_z, easing, samples);
        ease_4(&mut self.orientation, easing, samples);
        ease_3(&mut self.pivot, easing, samples);
        ease_2(&mut self.sprite_scale, easing, samples);
        ease_1(&mut self.sprite_rotation, easing, samples);
        ease_1(&mut self.z_depth, easing, samples);
        ease_1(&mut self.start_thickness, easing, samples);
        ease_1(&mut self.end_thickness, easing, samples);
        if let Some(timeline) = &mut self.timeline {
            ease_timeline(&mut timeline.position, easing, samples);
            ease_timeline(&mut timeline.scale, easing, samples);
            ease_timeline(&mut timeline.rotation, easing, samples);
            ease_timeline(&mut timeline.rotation_x, easing, samples);
            ease_timeline(&mut timeline.rotation_y, easing, samples);
            ease_timeline(&mut timeline.rotation_z, easing, samples);
            ease_timeline(&mut timeline.orientation, easing, samples);
            ease_timeline(&mut timeline.pivot, easing, samples);
            ease_timeline(&mut timeline.z_depth, easing, samples);
            ease_timeline(&mut timeline.color, easing, samples);
            ease_timeline(&mut timeline.opacity, easing, samples);
        }
        for child in &mut self.children {
            child.apply_easing(easing, samples);
        }
    }

    /// Re-eases every channel following a cubic-bezier curve.
    pub fn apply_bezier(&mut self, bezier: [f64; 4], samples: usize) {
        bezier_3(&mut self.position, bezier, samples);
        bezier_3(&mut self.scale, bezier, samples);
        bezier_3(&mut self.rotation, bezier, samples);
        bezier_1(&mut self.rotation_x, bezier, samples);
        bezier_1(&mut self.rotation_y, bezier, samples);
        bezier_1(&mut self.rotation_z, bezier, samples);
        bezier_4(&mut self.orientation, bezier, samples);
        bezier_3(&mut self.pivot, bezier, samples);
        bezier_2(&mut self.sprite_scale, bezier, samples);
        bezier_1(&mut self.sprite_rotation, bezier, samples);
        bezier_1(&mut self.z_depth, bezier, samples);
        bezier_1(&mut self.start_thickness, bezier, samples);
        bezier_1(&mut self.end_thickness, bezier, samples);
        if let Some(timeline) = &mut self.timeline {
            bezier_timeline(&mut timeline.position, bezier, samples);
            bezier_timeline(&mut timeline.scale, bezier, samples);
            bezier_timeline(&mut timeline.rotation, bezier, samples);
            bezier_timeline(&mut timeline.rotation_x, bezier, samples);
            bezier_timeline(&mut timeline.rotation_y, bezier, samples);
            bezier_timeline(&mut timeline.rotation_z, bezier, samples);
            bezier_timeline(&mut timeline.orientation, bezier, samples);
            bezier_timeline(&mut timeline.pivot, bezier, samples);
            bezier_timeline(&mut timeline.z_depth, bezier, samples);
            bezier_timeline(&mut timeline.color, bezier, samples);
            bezier_timeline(&mut timeline.opacity, bezier, samples);
        }
        for child in &mut self.children {
            child.apply_bezier(bezier, samples);
        }
    }

    /// Scales every keyframe time about `anchor` by `factor` (the whole subtree).
    pub fn retime(&mut self, factor: f64, anchor: f64) {
        if let Some(delay) = &mut self.frame_delay {
            *delay *= factor;
        }
        retime_3(&mut self.position, factor, anchor);
        retime_3(&mut self.scale, factor, anchor);
        retime_3(&mut self.rotation, factor, anchor);
        retime_1(&mut self.rotation_x, factor, anchor);
        retime_1(&mut self.rotation_y, factor, anchor);
        retime_1(&mut self.rotation_z, factor, anchor);
        retime_4(&mut self.orientation, factor, anchor);
        retime_3(&mut self.pivot, factor, anchor);
        retime_2(&mut self.sprite_scale, factor, anchor);
        retime_1(&mut self.sprite_rotation, factor, anchor);
        retime_1(&mut self.z_depth, factor, anchor);
        retime_1(&mut self.start_thickness, factor, anchor);
        retime_1(&mut self.end_thickness, factor, anchor);
        if let Some(timeline) = &mut self.timeline {
            retime_timeline(&mut timeline.position, factor, anchor);
            retime_timeline(&mut timeline.scale, factor, anchor);
            retime_timeline(&mut timeline.rotation, factor, anchor);
            retime_timeline(&mut timeline.rotation_x, factor, anchor);
            retime_timeline(&mut timeline.rotation_y, factor, anchor);
            retime_timeline(&mut timeline.rotation_z, factor, anchor);
            retime_timeline(&mut timeline.orientation, factor, anchor);
            retime_timeline(&mut timeline.pivot, factor, anchor);
            retime_timeline(&mut timeline.z_depth, factor, anchor);
            retime_timeline(&mut timeline.color, factor, anchor);
            retime_timeline(&mut timeline.opacity, factor, anchor);
        }
        for child in &mut self.children {
            child.retime(factor, anchor);
        }
    }
}

impl Bake3dInput {
    /// Re-eases every node and camera channel in the whole scene.
    pub fn apply_easing(&mut self, easing: OsbEasing, samples: usize) {
        for node in &mut self.nodes {
            node.apply_easing(easing, samples);
        }
        self.camera.apply_easing(easing, samples);
    }

    /// Re-eases every node and camera channel following a cubic-bezier curve.
    pub fn apply_bezier(&mut self, bezier: [f64; 4], samples: usize) {
        for node in &mut self.nodes {
            node.apply_bezier(bezier, samples);
        }
        self.camera.apply_bezier(bezier, samples);
    }

    /// Scales the whole scene (nodes, timelines and camera) in time about
    /// `anchor` by `factor`.
    pub fn retime(&mut self, factor: f64, anchor: f64) {
        for node in &mut self.nodes {
            node.retime(factor, anchor);
        }
        self.camera.retime(factor, anchor);
    }
}

/// Builds the scene tree, camera and options from plain input.
pub fn build_scene(input: &Bake3dInput) -> (Node3d, PerspectiveCamera, BakeOptions) {
    let camera = build_perspective_camera(&input.camera);
    let (root, _, options) = build_scene_parts(input, Camera3d::Perspective(camera.clone()));
    (root, camera, options)
}

pub(super) fn build_scene_parts(
    input: &Bake3dInput,
    camera: Camera3d,
) -> (Node3d, Camera3d, BakeOptions) {
    let mut root = Node3d::default();
    for node in &input.nodes {
        root.add(build_node(node));
    }
    (root, camera, build_options(&input.options))
}

pub(super) fn build_options(input: &OptionsInput) -> BakeOptions {
    let mut options = BakeOptions::default();
    if let Some(v) = input.start_time {
        options.start_time = v;
    }
    if let Some(v) = input.end_time {
        options.end_time = v;
    }
    if let Some(v) = input.time_step {
        options.time_step = v;
    }
    if let Some(v) = input.tolerance_2d {
        options.tolerance_2d = v;
    }
    if let Some(v) = input.tolerance_1d {
        options.tolerance_1d = v;
    }
    if let Some(v) = input.decimals {
        options.decimals = v;
    }
    if let Some(v) = input.multithreaded {
        options.multithreaded = v;
    }
    if let Some(v) = input.adaptive_sampling {
        options.adaptive_sampling = v;
    }
    if let Some(v) = input.adaptive_tolerance_px {
        options.adaptive_tolerance_px = v;
    }
    if let Some(v) = input.depth_sort {
        options.depth_sort = v;
    }
    if let Some(v) = input.depth_buckets {
        options.depth_buckets = v;
    }
    if let Some(occlusion) = &input.occlusion {
        options.occlusion = occlusion.clone();
    }
    options
}

pub(super) fn build_node(input: &NodeInput) -> Box<dyn Object3d> {
    let node = build_node_base(input);
    match node_kind(input) {
        NodeKind::Group => {
            let mut node = node;
            add_children(&mut node, &input.children);
            Box::new(node)
        }
        NodeKind::Sprite => {
            let mut sprite = Sprite3d::new(input.sprite.clone(), node_origin(input));
            sprite.additive = input.additive.unwrap_or(false);
            sprite.rotation_mode = parse_rotation_mode(input.rotation_mode.as_deref());
            sprite.frames = input.frames.clone();
            sprite.frame_delay = input.frame_delay.unwrap_or(0.0);
            sprite.use_distance_fade = input.use_distance_fade.unwrap_or(true);
            for kf in &input.sprite_scale {
                sprite
                    .sprite_scale
                    .add(kf.time, Vec2::new(kf.value[0], kf.value[1]));
            }
            for kf in &input.sprite_rotation {
                sprite.sprite_rotation.add(kf.time, kf.value);
            }
            sprite.node = node;
            add_children(&mut sprite.node, &input.children);
            Box::new(sprite)
        }
        NodeKind::Line => {
            let mut line = Line3d::new(input.sprite.clone(), node_origin(input));
            line.use_distance_fade = input.use_distance_fade.unwrap_or(true);
            line.bitmap_size = bitmap_size(input);
            for kf in &input.start {
                line.start
                    .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
            }
            for kf in &input.end {
                line.end
                    .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
            }
            for kf in &input.thickness {
                line.thickness.add(kf.time, kf.value);
            }
            line.node = node;
            add_children(&mut line.node, &input.children);
            Box::new(line)
        }
        NodeKind::LineEx => {
            let mut line = Line3dEx::new(input.sprite.clone());
            line.use_distance_fade = input.use_distance_fade.unwrap_or(true);
            line.bitmap_size = bitmap_size(input);
            line.edge_path = input.edge_sprite.clone();
            line.cap_path = input.cap_sprite.clone();
            line.oriented_caps = input.oriented_caps.unwrap_or(false);
            line.edge_overlap = input.edge_overlap.unwrap_or(0.5);
            line.cap_overlap = input.cap_overlap.unwrap_or(0.2);
            line.enable_start_cap = input.enable_start_cap.unwrap_or(true);
            line.enable_end_cap = input.enable_end_cap.unwrap_or(true);
            for kf in &input.start {
                line.start
                    .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
            }
            for kf in &input.end {
                line.end
                    .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
            }
            for kf in &input.thickness {
                line.thickness.add(kf.time, kf.value);
            }
            for kf in &input.start_thickness {
                line.start_thickness.add(kf.time, kf.value);
            }
            for kf in &input.end_thickness {
                line.end_thickness.add(kf.time, kf.value);
            }
            line.node = node;
            add_children(&mut line.node, &input.children);
            Box::new(line)
        }
        NodeKind::Triangle => {
            let mut triangle = Triangle3d::new(input.sprite.clone(), node_origin(input));
            triangle.bitmap_size = bitmap_size(input);
            for (index, point) in input.points.iter().take(3).enumerate() {
                for kf in point {
                    triangle.points[index]
                        .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
                }
            }
            triangle.node = node;
            add_children(&mut triangle.node, &input.children);
            Box::new(triangle)
        }
        NodeKind::Mesh => {
            let mut mesh = Mesh3d::new();
            mesh.node = node;
            mesh.vertices = input.vertices.clone();
            mesh.faces = input
                .faces
                .iter()
                .map(|face| Face {
                    indices: face.indices.clone(),
                    material: face.material.clone(),
                })
                .collect();
            mesh.materials = input.materials.clone();
            mesh.bitmap_size = bitmap_size(input);
            add_children(&mut mesh.node, &input.children);
            Box::new(mesh)
        }
    }
}

pub(super) fn node_kind(input: &NodeInput) -> NodeKind {
    if let Some(kind) = input.kind {
        return kind;
    }
    if !input.start_thickness.is_empty()
        || !input.end_thickness.is_empty()
        || input.edge_sprite.is_some()
        || input.cap_sprite.is_some()
    {
        NodeKind::LineEx
    } else if !input.start.is_empty() || !input.end.is_empty() || !input.thickness.is_empty() {
        NodeKind::Line
    } else if !input.points.is_empty() {
        NodeKind::Triangle
    } else if !input.vertices.is_empty() || !input.faces.is_empty() {
        NodeKind::Mesh
    } else if input.sprite.is_empty() {
        NodeKind::Group
    } else {
        NodeKind::Sprite
    }
}

pub(super) fn node_origin(input: &NodeInput) -> OsbOrigin {
    OsbOrigin::from_index(input.origin.unwrap_or(4) as usize)
}

pub(super) fn bitmap_size(input: &NodeInput) -> Vec2 {
    input
        .bitmap_size
        .map(|size| Vec2::new(size[0], size[1]))
        .unwrap_or(Vec2::ONE)
}

pub fn build_node_base(input: &NodeInput) -> Node3d {
    let mut node = Node3d::new(input.name.clone().unwrap_or_default());
    node.layer = input.layer;
    for kf in &input.position {
        node.position
            .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
    }
    for kf in &input.scale {
        node.scale
            .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
    }
    for kf in &input.rotation {
        node.rotation
            .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
    }
    for kf in &input.rotation_x {
        node.rotation_x.add(kf.time, kf.value);
    }
    for kf in &input.rotation_y {
        node.rotation_y.add(kf.time, kf.value);
    }
    for kf in &input.rotation_z {
        node.rotation_z.add(kf.time, kf.value);
    }
    for kf in &input.orientation {
        node.orientation.add(
            kf.time,
            Quaternion::new(kf.value[0], kf.value[1], kf.value[2], kf.value[3]),
        );
    }
    for kf in &input.pivot {
        node.pivot
            .add(kf.time, Vec3::new(kf.value[0], kf.value[1], kf.value[2]));
    }
    for kf in &input.z_depth {
        node.z_depth.add(kf.time, kf.value);
    }
    for kf in &input.color {
        node.color.add(
            kf.time,
            Color4::new(kf.value[0], kf.value[1], kf.value[2], kf.value[3]),
        );
    }
    for kf in &input.opacity {
        node.opacity.add(kf.time, kf.value);
    }
    node.inherits_color = input.inherits_color.unwrap_or(true);
    node.inherits_opacity = input.inherits_opacity.unwrap_or(true);
    node.inherits_rotation = input.inherits_rotation.unwrap_or(true);
    node.inherits_z_depth = input.inherits_z_depth.unwrap_or(true);
    node.sorter_type = input.sorter.unwrap_or_default();
    node.sort_index = input.sort_index.unwrap_or(0.0);
    node.draw_below_parent = input.draw_below_parent.unwrap_or(false);
    node.active_spans = input.active_spans.clone();
    node.dof_disabled = input.dof_disabled;
    node.lod_disabled = input.lod_disabled;
    node.dof_level = input.dof_level;
    node.lod_level = input.lod_level;
    node.dof_sprites = input.dof_sprites.clone();
    node.lod_sprites = input.lod_sprites.clone();
    node.children_inherit_layer = input.children_inherit_layer.unwrap_or(false);
    node.within_composition = input.within_composition.unwrap_or(false);
    node.is_scene = input.is_scene.unwrap_or(false);
    node.is_camera = input.is_camera.unwrap_or(false);
    node.has_3d = input.has_3d.unwrap_or(false);
    node.was_3d = input.was_3d.unwrap_or(false);
    if let Some(timeline) = &input.timeline {
        node.timeline = Some(build_transform_timeline3d(timeline));
    }
    node
}

pub(super) fn add_children(node: &mut Node3d, children: &[NodeInput]) {
    for child in children {
        node.add(build_node(child));
    }
}

/// Builds a runtime [`Channel`] from plain timeline keys; the first key's value
/// length selects the shape (1/2/3/4 components).
pub(super) fn build_timeline_channel(keys: &[TimelineKeyInput]) -> Channel {
    let dimension = keys.first().map(|key| key.value.len()).unwrap_or(1);
    let easing = |key: &TimelineKeyInput| {
        key.easing
            .and_then(OsbEasing::from_id)
            .unwrap_or(OsbEasing::None)
    };
    let component =
        |key: &TimelineKeyInput, index: usize| key.value.get(index).copied().unwrap_or(0.0);
    match dimension {
        2 => {
            let mut kv = KeyframedValue::new();
            for key in keys {
                kv.add_eased(
                    key.time,
                    Vec2::new(component(key, 0), component(key, 1)),
                    easing(key),
                );
            }
            Channel::Vector2(kv)
        }
        3 => {
            let mut kv = KeyframedValue::new();
            for key in keys {
                kv.add_eased(
                    key.time,
                    Vec3::new(component(key, 0), component(key, 1), component(key, 2)),
                    easing(key),
                );
            }
            Channel::Vector3(kv)
        }
        4 => {
            let mut kv = KeyframedValue::new();
            for key in keys {
                kv.add_eased(
                    key.time,
                    Color4::new(
                        component(key, 0),
                        component(key, 1),
                        component(key, 2),
                        component(key, 3),
                    ),
                    easing(key),
                );
            }
            Channel::Color(kv)
        }
        _ => {
            let mut kv = KeyframedValue::new();
            for key in keys {
                kv.add_eased(key.time, component(key, 0), easing(key));
            }
            Channel::Scalar(kv)
        }
    }
}

/// Builds a runtime [`Timeline`] from plain clips and nested groups.
pub(super) fn build_timeline(input: &TimelineInput) -> Timeline {
    let mut timeline = Timeline::new();
    for clip in &input.clips {
        timeline.add(build_timeline_channel(&clip.keys), clip.start);
    }
    for child in &input.children {
        timeline.add_child(build_timeline(child));
    }
    timeline
}

/// Builds a runtime [`TransformTimeline3d`] from its plain input.
pub(super) fn build_transform_timeline3d(input: &TransformTimeline3dInput) -> TransformTimeline3d {
    TransformTimeline3d {
        position: build_timeline(&input.position),
        scale: build_timeline(&input.scale),
        rotation: build_timeline(&input.rotation),
        rotation_x: build_timeline(&input.rotation_x),
        rotation_y: build_timeline(&input.rotation_y),
        rotation_z: build_timeline(&input.rotation_z),
        orientation: build_timeline(&input.orientation),
        pivot: build_timeline(&input.pivot),
        z_depth: build_timeline(&input.z_depth),
        color: build_timeline(&input.color),
        opacity: build_timeline(&input.opacity),
    }
}

pub(super) fn parse_rotation_mode(value: Option<&str>) -> RotationMode {
    match value.map(str::to_ascii_lowercase).as_deref() {
        Some("fixed") => RotationMode::Fixed,
        Some("unitx") => RotationMode::UnitX,
        Some("unity") => RotationMode::UnitY,
        _ => RotationMode::UnitX,
    }
}

/// Builds and bakes plain 3D input.
pub fn bake_input(input: &Bake3dInput) -> BakedStoryboard {
    let (root, camera, options) = build_scene_with_camera(input);
    bake(&root, &camera, &options)
}
