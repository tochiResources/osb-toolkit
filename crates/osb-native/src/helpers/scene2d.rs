#[allow(unused_imports)]
use super::*;

/// A `path` of child indices addressing a node in a scene tree (`[]` = the root).
pub(super) fn usize_path(input: &Value, key: &str) -> Vec<usize> {
    input
        .get(key)
        .and_then(Value::as_array)
        .map(|list| {
            list.iter()
                .filter_map(Value::as_u64)
                .map(|value| value as usize)
                .collect()
        })
        .unwrap_or_default()
}

pub(super) fn node2d_at_path<'a>(node: &'a Node2d, path: &[usize]) -> Option<&'a Node2d> {
    let mut current = node;
    for &index in path {
        current = current.children.get(index)?.node()?;
    }
    Some(current)
}

pub(super) fn node2d_at_path_mut<'a>(
    node: &'a mut Node2d,
    path: &[usize],
) -> Option<&'a mut Node2d> {
    let mut current = node;
    for &index in path {
        current = current.children.get_mut(index)?.node_mut()?;
    }
    Some(current)
}

pub(super) fn sprite2d_json(sprite: &Sprite2d) -> Value {
    json!({
        "texturePath": sprite.texture_path,
        "origin": sprite.origin,
        "additive": sprite.additive,
        "commands": commands_json(&sprite.commands),
    })
}

pub(super) fn line2d_json(line: &Line2d) -> Value {
    json!({
        "texturePath": line.texture_path,
        "origin": line.origin,
        "start": channel_json(&line.start),
        "end": channel_json(&line.end),
        "thickness": channel_json(&line.thickness),
        "bitmapSize": [line.bitmap_size.x, line.bitmap_size.y],
    })
}

pub(super) fn triangle2d_json(triangle: &Triangle2d) -> Value {
    json!({
        "texturePath": triangle.texture_path,
        "origin": triangle.origin,
        "points": triangle.points.iter().map(channel_json).collect::<Vec<Value>>(),
        "bitmapSize": [triangle.bitmap_size.x, triangle.bitmap_size.y],
    })
}

pub(super) fn mesh2d_json(mesh: &Mesh2d) -> Value {
    json!({
        "texturePath": mesh.texture_path,
        "origin": mesh.origin,
        "vertices": mesh.vertices.iter().map(|point| json!({ "x": point.x, "y": point.y })).collect::<Vec<Value>>(),
        "faces": mesh.faces.iter().map(|face| json!({
            "indices": face.indices,
            "material": face.material,
        })).collect::<Vec<Value>>(),
        "materials": mesh.materials,
        "bitmapSize": [mesh.bitmap_size.x, mesh.bitmap_size.y],
    })
}

/// Parses a node's common fields into a [`Node2d`] (transform, timeline, flags
/// and its children), without attaching a sprite leaf.
pub(super) fn parse_node2d_base(value: &Value) -> Result<Node2d, String> {
    let mut node = Node2d::new(value.get("name").and_then(Value::as_str).unwrap_or(""));
    node.layer = value
        .get("layer")
        .and_then(Value::as_str)
        .and_then(osb_runtime::storyboarding::OsbLayer::from_name);
    apply_transform(&mut node, value.get("transform"))?;
    if let Some(timeline) = value.get("timeline").filter(|value| !value.is_null()) {
        node.timeline = Some(parse_transform_timeline2d(timeline)?);
    }
    node.inherits_opacity = bool_field(value, "inheritsOpacity", true);
    node.inherits_color = bool_field(value, "inheritsColor", true);
    node.inherits_transform = bool_field(value, "inheritsTransform", true);
    node.dof_disabled = bool_field(value, "dofDisabled", false);
    node.lod_disabled = bool_field(value, "lodDisabled", false);
    node.dof_level = value.get("dofLevel").and_then(Value::as_u64).unwrap_or(0) as usize;
    node.lod_level = value.get("lodLevel").and_then(Value::as_u64).unwrap_or(0) as usize;
    if let Some(sprites) = value.get("dofSprites").filter(|value| !value.is_null()) {
        node.dof_sprites = serde_json::from_value(sprites.clone())
            .map_err(|error| format!("invalid `dofSprites`: {error}"))?;
    }
    if let Some(sprites) = value.get("lodSprites").filter(|value| !value.is_null()) {
        node.lod_sprites = serde_json::from_value(sprites.clone())
            .map_err(|error| format!("invalid `lodSprites`: {error}"))?;
    }
    if let Some(spans) = value.get("activeSpans").filter(|value| !value.is_null()) {
        node.active_spans = serde_json::from_value(spans.clone())
            .map_err(|error| format!("invalid `activeSpans`: {error}"))?;
    }
    if let Some(children) = value.get("children").filter(|value| !value.is_null()) {
        let children = children
            .as_array()
            .ok_or_else(|| "a scene2d node's `children` must be an array".to_string())?;
        for child in children {
            node.add(parse_node2d(child)?);
        }
    }
    Ok(node)
}

/// Parses a scene-tree object: a [`Node2d`] group, or a [`Sprite2d`] when the
/// object carries a `sprite` leaf.
pub(crate) fn parse_node2d(value: &Value) -> Result<Box<dyn Object2d>, String> {
    let mut node = parse_node2d_base(value)?;
    if let Some(line) = value.get("line").filter(|value| !value.is_null()) {
        let texture_path = line
            .get("texturePath")
            .and_then(Value::as_str)
            .unwrap_or("")
            .to_string();
        let origin = parse_origin(line.get("origin"))?;
        let mut line2d = Line2d::new(texture_path, origin);
        if let Some(channel) = line.get("start").filter(|value| !value.is_null()) {
            line2d.start = parse_channel(channel)?;
        }
        if let Some(channel) = line.get("end").filter(|value| !value.is_null()) {
            line2d.end = parse_channel(channel)?;
        }
        if let Some(channel) = line.get("thickness").filter(|value| !value.is_null()) {
            line2d.thickness = parse_channel(channel)?;
        }
        if let Some(size) = line.get("bitmapSize").and_then(Value::as_array) {
            line2d.bitmap_size = Vec2::new(
                size.first().and_then(Value::as_f64).unwrap_or(1.0),
                size.get(1).and_then(Value::as_f64).unwrap_or(1.0),
            );
        }
        line2d.node = node;
        return Ok(Box::new(line2d));
    }
    if let Some(triangle) = value.get("triangle").filter(|value| !value.is_null()) {
        let texture_path = triangle
            .get("texturePath")
            .and_then(Value::as_str)
            .unwrap_or("")
            .to_string();
        let origin = parse_origin(triangle.get("origin"))?;
        let mut triangle2d = Triangle2d::new(texture_path, origin);
        if let Some(points) = triangle.get("points").and_then(Value::as_array) {
            for (index, point) in points.iter().take(3).enumerate() {
                triangle2d.points[index] = parse_channel(point)?;
            }
        }
        if let Some(size) = triangle.get("bitmapSize").and_then(Value::as_array) {
            triangle2d.bitmap_size = Vec2::new(
                size.first().and_then(Value::as_f64).unwrap_or(1.0),
                size.get(1).and_then(Value::as_f64).unwrap_or(1.0),
            );
        }
        triangle2d.node = node;
        return Ok(Box::new(triangle2d));
    }
    if let Some(mesh) = value.get("mesh").filter(|value| !value.is_null()) {
        let texture_path = mesh
            .get("texturePath")
            .and_then(Value::as_str)
            .unwrap_or("")
            .to_string();
        let origin = parse_origin(mesh.get("origin"))?;
        let mut mesh2d = Mesh2d::new();
        mesh2d.texture_path = texture_path;
        mesh2d.origin = origin;
        if let Some(vertices) = mesh.get("vertices").and_then(Value::as_array) {
            mesh2d.vertices = vertices
                .iter()
                .map(|vertex| {
                    Vec2::new(
                        vertex.get("x").and_then(Value::as_f64).unwrap_or(0.0),
                        vertex.get("y").and_then(Value::as_f64).unwrap_or(0.0),
                    )
                })
                .collect();
        }
        if let Some(faces) = mesh.get("faces").and_then(Value::as_array) {
            mesh2d.faces = faces
                .iter()
                .map(|face| MeshFace2d {
                    indices: face
                        .get("indices")
                        .and_then(Value::as_array)
                        .map(|indices| {
                            indices
                                .iter()
                                .filter_map(Value::as_u64)
                                .map(|index| index as u32)
                                .collect()
                        })
                        .unwrap_or_default(),
                    material: face
                        .get("material")
                        .and_then(Value::as_str)
                        .map(str::to_string),
                })
                .collect();
        }
        if let Some(materials) = mesh.get("materials").and_then(Value::as_object) {
            mesh2d.materials = materials
                .iter()
                .filter_map(|(name, path)| {
                    path.as_str().map(|path| (name.clone(), path.to_string()))
                })
                .collect();
        }
        if let Some(size) = mesh.get("bitmapSize").and_then(Value::as_array) {
            mesh2d.bitmap_size = Vec2::new(
                size.first().and_then(Value::as_f64).unwrap_or(1.0),
                size.get(1).and_then(Value::as_f64).unwrap_or(1.0),
            );
        }
        mesh2d.node = node;
        return Ok(Box::new(mesh2d));
    }
    match value.get("sprite").filter(|value| !value.is_null()) {
        Some(sprite) => {
            let texture_path = sprite
                .get("texturePath")
                .and_then(Value::as_str)
                .unwrap_or("")
                .to_string();
            let origin = parse_origin(sprite.get("origin"))?;
            // The helper-facing sprite shape carries a `transform` alongside
            // `texturePath`/`origin`; honour it on the sprite's node.
            if let Some(transform) = sprite.get("transform").filter(|value| !value.is_null()) {
                apply_transform(&mut node, Some(transform))?;
            }
            let mut sprite2d = Sprite2d::new(texture_path, origin);
            sprite2d.node = node;
            sprite2d.additive = bool_field(sprite, "additive", false);
            if let Some(commands) = sprite.get("commands").and_then(Value::as_array) {
                sprite2d.commands = parse_command_list(commands)?;
            }
            Ok(Box::new(sprite2d))
        }
        None => Ok(Box::new(node)),
    }
}

pub(super) fn node2d_json_at(object: &dyn Object2d, index: usize) -> Value {
    let node = object.node();
    let transform = node.map(transform_json).unwrap_or(Value::Null);
    let timeline = node
        .and_then(|node| node.timeline.as_ref())
        .map(transform_timeline2d_json);
    json!({
        "index": index,
        "name": object.name(),
        "layer": object.layer(),
        "transform": transform,
        "timeline": timeline,
        "sprite": object.sprite().map(sprite2d_json),
        "line": object.line().map(line2d_json),
        "triangle": object.triangle().map(triangle2d_json),
        "mesh": object.mesh().map(mesh2d_json),
        "children": object.children().iter().enumerate().map(|(index, child)| node2d_json_at(child.as_ref(), index)).collect::<Vec<Value>>(),
        "inheritsOpacity": node.map(|node| node.inherits_opacity).unwrap_or(true),
        "inheritsColor": node.map(|node| node.inherits_color).unwrap_or(true),
        "inheritsTransform": node.map(|node| node.inherits_transform).unwrap_or(true),
        "dofDisabled": node.map(|node| node.dof_disabled).unwrap_or(false),
        "lodDisabled": node.map(|node| node.lod_disabled).unwrap_or(false),
        "dofLevel": node.map(|node| node.dof_level).unwrap_or(0),
        "lodLevel": node.map(|node| node.lod_level).unwrap_or(0),
        "dofSprites": node.map(|node| node.dof_sprites.clone()).unwrap_or_default(),
        "lodSprites": node.map(|node| node.lod_sprites.clone()).unwrap_or_default(),
    })
}

pub(super) fn node2d_json(object: &dyn Object2d) -> Value {
    node2d_json_at(object, 0)
}

pub(crate) fn parse_camera2d(value: Option<&Value>) -> Result<Camera2d, String> {
    let mut camera = Camera2d::identity();
    let Some(value) = value.filter(|value| !value.is_null()) else {
        return Ok(camera);
    };
    camera.name = value
        .get("name")
        .and_then(Value::as_str)
        .unwrap_or("")
        .to_string();
    camera.index = value.get("index").and_then(Value::as_i64);
    if let Some(channel) = value.get("position").filter(|value| !value.is_null()) {
        camera.position = parse_channel(channel)?;
    }
    if let Some(channel) = value.get("zoom").filter(|value| !value.is_null()) {
        camera.zoom = parse_channel(channel)?;
    }
    if let Some(channel) = value.get("rotation").filter(|value| !value.is_null()) {
        camera.rotation = parse_channel(channel)?;
    }
    if let Some(channel) = value.get("anchor").filter(|value| !value.is_null()) {
        camera.anchor = parse_channel(channel)?;
    }
    if let Some(channel) = value.get("opacity").filter(|value| !value.is_null()) {
        camera.opacity = parse_channel(channel)?;
    }
    if let Some(channel) = value.get("color").filter(|value| !value.is_null()) {
        camera.color = parse_channel(channel)?;
    }
    if let Some(timeline) = value.get("timeline").filter(|value| !value.is_null()) {
        camera.timeline = Some(parse_transform_timeline2d(timeline)?);
    }
    if let Some(children) = value.get("children").and_then(Value::as_array) {
        for child in children {
            camera.children.push(parse_node2d(child)?);
        }
    }
    Ok(camera)
}

pub(crate) fn parse_scene2d(value: &Value) -> Result<Scene2d, String> {
    if !value.is_object() && !value.is_null() {
        return Err("a 2d scene must be an object".to_string());
    }
    let root = value
        .get("root")
        .map(parse_node2d_base)
        .transpose()?
        .unwrap_or_default();
    Ok(Scene2d {
        name: value
            .get("name")
            .and_then(Value::as_str)
            .unwrap_or("")
            .to_string(),
        index: value.get("index").and_then(Value::as_i64),
        root,
        start_time: number(value, "startTime", 0.0),
        end_time: number(value, "endTime", 0.0),
    })
}

pub(super) fn scene2d_json(scene: &Scene2d) -> Value {
    json!({
        "name": scene.name,
        "index": scene.index,
        "root": node2d_json(&scene.root),
        "startTime": scene.start_time,
        "endTime": scene.end_time,
    })
}

pub(crate) fn scene2d_options_from(options: &Value) -> Scene2dOptions {
    Scene2dOptions {
        start_time: number(options, "startTime", 0.0),
        end_time: number(options, "endTime", 0.0),
        time_step: number(options, "timeStep", 16.0),
        tolerance_2d: number(options, "tolerance2d", 0.1),
        tolerance_1d: number(options, "tolerance1d", 0.001),
        decimals: usize_field(options, "decimals", 3) as u32,
        sampling: Default::default(),
        multithreaded: options
            .get("multithreaded")
            .or_else(|| options.get("multithread"))
            .and_then(Value::as_bool)
            .unwrap_or(true),
    }
}

pub(super) fn parse_scene2d_options(input: &Value) -> Scene2dOptions {
    let options = input.get("options").unwrap_or(input);
    scene2d_options_from(options)
}

/// Serializes a runtime storyboard as the wire model (for `*.bake` helpers).
pub(crate) fn storyboard_json(storyboard: &osb_runtime::storyboarding::Storyboard) -> Value {
    serde_json::to_value(osb_api::storyboard::Storyboard::from(storyboard)).unwrap_or(Value::Null)
}

pub(super) fn resolved_sprite_json(sprite: &ResolvedSprite2d) -> Value {
    json!({
        "texturePath": sprite.texture_path,
        "origin": sprite.origin,
        "layer": sprite.layer,
        "additive": sprite.additive,
        "commands": commands_json(&sprite.commands),
        "timeRange": { "start": sprite.time_range.0, "end": sprite.time_range.1 },
    })
}

pub(super) fn dispatch_scene2d(name: &str, input: &Value) -> Result<Value, String> {
    let scene_value = input
        .get("scene")
        .ok_or_else(|| "scene2d helpers need a `scene`".to_string())?;
    let mut scene = parse_scene2d(scene_value)?;
    Ok(match name {
        "resolve" => {
            let options = parse_scene2d_options(input);
            Value::Array(
                scene
                    .resolve(&options)
                    .iter()
                    .map(resolved_sprite_json)
                    .collect(),
            )
        }
        "bake" => {
            let options = parse_scene2d_options(input);
            storyboard_json(&scene.bake(&options))
        }
        "timeRange" => match scene.time_range() {
            Some((start, end)) => json!({ "start": start, "end": end }),
            None => Value::Null,
        },
        "translate" => {
            scene.root.translate(parse_vec2_field(input, "delta"));
            scene2d_json(&scene)
        }
        "scale" | "scaleBy" => {
            scene.root.scale_by(number(input, "factor", 1.0));
            scene2d_json(&scene)
        }
        "rotate" => {
            scene.root.rotate(number(input, "radians", 0.0));
            scene2d_json(&scene)
        }
        "setOpacity" => {
            scene.root.set_opacity(number(input, "value", 1.0));
            scene2d_json(&scene)
        }
        "setColor" => {
            scene
                .root
                .set_color(color_field(input, "color", Color4::WHITE));
            scene2d_json(&scene)
        }
        "flatten" => {
            scene.root.flatten(axis_field(input), flatten_mode(input));
            scene2d_json(&scene)
        }
        "ease" => {
            scene
                .root
                .ease(crate::json::easing(input), usize_field(input, "samples", 8));
            scene2d_json(&scene)
        }
        "shift" => {
            scene.root.shift(number(input, "delta", 0.0));
            scene2d_json(&scene)
        }
        "scaleTime" => {
            scene
                .root
                .scale_time(number(input, "factor", 1.0), number(input, "anchor", 0.0));
            scene2d_json(&scene)
        }
        "reverse" => {
            scene
                .root
                .reverse(number(input, "start", 0.0), number(input, "end", 0.0));
            scene2d_json(&scene)
        }
        "timeline" => {
            let path = usize_path(input, "path");
            node2d_at_path(&scene.root, &path)
                .and_then(|node| node.timeline.as_ref())
                .map(transform_timeline2d_json)
                .unwrap_or(Value::Null)
        }
        "setTimeline" | "clearTimeline" => {
            let path = usize_path(input, "path");
            let timeline = match input.get("timeline") {
                Some(value) if name != "clearTimeline" && !value.is_null() => {
                    Some(parse_transform_timeline2d(value)?)
                }
                _ => None,
            };
            let node = node2d_at_path_mut(&mut scene.root, &path)
                .ok_or_else(|| "setTimeline: no node at `path`".to_string())?;
            node.timeline = timeline;
            scene2d_json(&scene)
        }
        other => return Err(format!("unknown scene2d helper: {other}")),
    })
}
