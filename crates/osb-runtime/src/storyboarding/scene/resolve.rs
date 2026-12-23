#[allow(unused_imports)]
use super::*;

/// A leaf: a sprite or line, plus its object chain and inherited osu! layer.
#[derive(Clone, Copy)]
pub(super) enum Leaf2d<'a> {
    Sprite(&'a Sprite2d),
    Line(&'a Line2d),
    Triangle(&'a Triangle2d),
    Mesh(&'a Mesh2d),
}

pub(super) type Leaf<'a> = (Vec<&'a dyn Object2d>, Leaf2d<'a>, OsbLayer, bool);

pub(super) fn node_has_any_animation(node: &Node2d) -> bool {
    [
        &node.position,
        &node.scale,
        &node.rotation,
        &node.opacity,
        &node.color,
        &node.anchor,
    ]
    .iter()
    .any(|channel| channel.len() > 1)
        || node
            .timeline
            .as_ref()
            .is_some_and(|timeline| !timeline.is_empty())
        || node
            .children
            .iter()
            .any(|child| child.node().is_some_and(node_has_any_animation))
}

pub(super) fn node_has_any_commands(node: &Node2d) -> bool {
    node_has_any_animation(node)
}

pub(super) fn node_has_animated_commands(node: &Node2d, time: f64) -> bool {
    let active = |channel: &Channel| {
        channel.len() > 1
            && channel
                .time_range()
                .is_some_and(|(start, end)| time >= start && time <= end)
    };
    active(&node.position)
        || active(&node.scale)
        || active(&node.rotation)
        || active(&node.opacity)
        || active(&node.color)
        || active(&node.anchor)
        || node.timeline.as_ref().is_some_and(|timeline| {
            timeline
                .time_range()
                .is_some_and(|(start, end)| time >= start && time <= end)
        })
        || node.children.iter().any(|child| {
            child
                .node()
                .is_some_and(|child_node| node_has_animated_commands(child_node, time))
        })
}

pub(super) fn collect_leaves<'a>(
    object: &'a dyn Object2d,
    inherited_layer: Option<OsbLayer>,
    chain: &mut Vec<&'a dyn Object2d>,
    out: &mut Vec<Leaf<'a>>,
) {
    let layer = object.layer().or(inherited_layer);
    let layer_explicit = layer.is_some();
    let resolved_layer = layer.unwrap_or_default();
    chain.push(object);
    if let Some(sprite) = object.sprite() {
        out.push((
            chain.clone(),
            Leaf2d::Sprite(sprite),
            resolved_layer,
            layer_explicit,
        ));
    } else if let Some(line) = object.line() {
        out.push((
            chain.clone(),
            Leaf2d::Line(line),
            resolved_layer,
            layer_explicit,
        ));
    } else if let Some(triangle) = object.triangle() {
        out.push((
            chain.clone(),
            Leaf2d::Triangle(triangle),
            resolved_layer,
            layer_explicit,
        ));
    } else if let Some(mesh) = object.mesh() {
        out.push((
            chain.clone(),
            Leaf2d::Mesh(mesh),
            resolved_layer,
            layer_explicit,
        ));
    }
    for child in object.children() {
        collect_leaves(child.as_ref(), layer, chain, out);
    }
    chain.pop();
}

/// When a leaf is active: the active spans intersected along `chain`.
pub(super) fn chain_activity(chain: &[&dyn Object2d]) -> Activity {
    chain.iter().fold(Activity::Always, |activity, object| {
        activity.within(&object.base_node().active_spans)
    })
}

/// The sample times of each active span (all of `times` when always active;
/// nothing when never active).
pub(crate) fn span_times(times: &[f64], activity: &Activity) -> Vec<Vec<f64>> {
    match activity.spans() {
        None => vec![times.to_vec()],
        Some(spans) => spans
            .iter()
            .map(|span| clip_times(times, (span.in_point, span.out_point)))
            .filter(|times| !times.is_empty())
            .collect(),
    }
}

/// The sample times inside `[start, end]`, with the in and out points added
/// when they fall inside the sampled range.
pub(crate) fn clip_times(times: &[f64], (start, end): (Option<f64>, Option<f64>)) -> Vec<f64> {
    if start.is_none() && end.is_none() {
        return times.to_vec();
    }
    let (Some(&first), Some(&last)) = (times.first(), times.last()) else {
        return Vec::new();
    };
    let low = start.unwrap_or(f64::NEG_INFINITY);
    let high = end.unwrap_or(f64::INFINITY);
    if low > high {
        return Vec::new();
    }
    let mut out = Vec::with_capacity(times.len() + 2);
    if low > first && low <= last {
        out.push(low);
    }
    for &time in times {
        if time >= low && time <= high && out.last().is_none_or(|previous| time > *previous) {
            out.push(time);
        }
    }
    if high >= first && high < last && out.last().is_none_or(|previous| high > *previous) {
        out.push(high);
    }
    out
}

pub(super) fn compose_chain(
    camera: &Camera2d,
    chain: &[&dyn Object2d],
    time: f64,
) -> (Affine2, f64, Color4) {
    // The camera is the root of the scene; then the chain of node transforms
    // (each composed with its timeline), ending at the leaf's own node. A
    // node's inherits-* flags control whether its own contribution is passed on
    // to its children.
    let mut parent_world = camera.view_at(time);
    let mut parent_opacity = 1.0;
    let mut parent_color = Color4::WHITE;
    let mut final_world = parent_world;
    let mut final_opacity = parent_opacity;
    let mut final_color = parent_color;
    let last = chain.len().saturating_sub(1);
    for (index, object) in chain.iter().enumerate() {
        let own_world = parent_world.mul(&local_of(*object, time));
        let own_opacity = parent_opacity * object.opacity_at(time);
        let own_color = multiply_color(parent_color, object.color_at(time));
        if index == last {
            final_world = own_world;
            final_opacity = own_opacity;
            final_color = own_color;
        }
        parent_world = if object.inherits_transform() {
            own_world
        } else {
            parent_world
        };
        parent_opacity = if object.inherits_opacity() {
            own_opacity
        } else {
            parent_opacity
        };
        parent_color = if object.inherits_color() {
            own_color
        } else {
            parent_color
        };
    }
    (final_world, final_opacity, final_color)
}

#[allow(clippy::too_many_arguments)]
pub(super) fn resolve_leaf(
    camera: &Camera2d,
    chain: &[&dyn Object2d],
    leaf: Leaf2d,
    layer: OsbLayer,
    layer_explicit: bool,
    times: &[f64],
    options: &Scene2dOptions,
) -> Vec<ResolvedChannels2d> {
    let sprite = match leaf {
        Leaf2d::Sprite(sprite) => sprite,
        Leaf2d::Line(line) => {
            return vec![resolve_line(
                camera,
                chain,
                line,
                layer,
                layer_explicit,
                times,
                options,
            )];
        }
        Leaf2d::Triangle(triangle) => {
            return resolve_triangle(
                camera,
                chain,
                triangle,
                layer,
                layer_explicit,
                times,
                options,
            );
        }
        Leaf2d::Mesh(mesh) => {
            return resolve_mesh(camera, chain, mesh, layer, layer_explicit, times, options);
        }
    };
    let mut position = KeyframedValue::new();
    let mut scale = KeyframedValue::new();
    let mut rotation = KeyframedValue::new();
    let mut opacity = KeyframedValue::new();
    let mut color = KeyframedValue::new();
    let fallback_node = chain.last().map(|object| object.base_node());
    let mut base_texture: Option<String> = None;
    let mut current_texture = String::new();
    let mut texture_swaps: Vec<crate::storyboarding::TextureSwap> = Vec::new();

    for &time in times {
        let (final_world, final_opacity, final_color) = compose_chain(camera, chain, time);
        // The sprite's local origin (its pivot) is at the sprite's `anchor`, which
        // the renderer resolves as `origin + anchor`; the resolved position is that
        // pivot in world space.
        let sprite_anchor = sprite.node.anchor_at(time);
        let (sprite_rotation, sprite_scale) = decompose(final_world.m);
        let active = fallback_node.and_then(|node| node.active_fallback());
        let active_texture = active
            .map(|fallback| fallback.sprite.texture_path.clone())
            .filter(|path| !path.is_empty())
            .unwrap_or_else(|| sprite.texture_path.clone());
        let opacity_multiplier = active
            .map(|fallback| crate::storyboarding::fallback_opacity(fallback.sprite))
            .unwrap_or(1.0);
        if base_texture.is_none() {
            base_texture = Some(active_texture.clone());
            current_texture = active_texture;
        } else if active_texture != current_texture {
            texture_swaps.push(crate::storyboarding::TextureSwap {
                time,
                texture_path: active_texture.clone(),
            });
            current_texture = active_texture;
        }
        position.add(time, final_world.apply(sprite_anchor));
        scale.add(time, sprite_scale);
        rotation.add(time, sprite_rotation);
        opacity.add(time, final_opacity * opacity_multiplier);
        color.add(time, final_color);
    }

    options.reducers().reduce(
        &mut position,
        &mut scale,
        &mut rotation,
        &mut opacity,
        &mut color,
    );

    let mut extra_commands: Vec<KindedCommand> = Vec::new();
    if sprite.additive {
        extra_commands.push((
            CommandType::Parameter,
            super::super::Command::new(
                times.first().copied().unwrap_or(0.0),
                times.last().copied().unwrap_or(0.0),
                OsbEasing::None,
                super::super::CommandValue::Parameter(ParameterTypeValue::Additive(1.0)),
                super::super::CommandValue::Parameter(ParameterTypeValue::Additive(1.0)),
            ),
        ));
    }
    extra_commands.extend(sprite.commands.iter().copied());

    let time_range = (
        times.first().copied().unwrap_or(0.0),
        times.last().copied().unwrap_or(0.0),
    );
    vec![ResolvedChannels2d {
        texture_path: base_texture.unwrap_or_else(|| sprite.texture_path.clone()),
        origin: sprite.origin,
        layer,
        layer_explicit,
        additive: sprite.additive,
        flip_h: false,
        position,
        scale,
        rotation,
        opacity,
        color,
        extra_commands,
        time_range,
        texture_swaps,
    }]
}

pub(super) fn resolve_line(
    camera: &Camera2d,
    chain: &[&dyn Object2d],
    line: &Line2d,
    layer: OsbLayer,
    layer_explicit: bool,
    times: &[f64],
    options: &Scene2dOptions,
) -> ResolvedChannels2d {
    let mut position = KeyframedValue::new();
    let mut scale = KeyframedValue::new();
    let mut rotation = KeyframedValue::new();
    let mut opacity = KeyframedValue::new();
    let mut color = KeyframedValue::new();

    for &time in times {
        let (final_world, final_opacity, final_color) = compose_chain(camera, chain, time);
        let start = final_world.apply(line.start.vec2_at(time).unwrap_or(Vec2::ZERO));
        let end = final_world.apply(line.end.vec2_at(time).unwrap_or(Vec2::ZERO));
        let delta = end - start;
        let length = delta.length().max(f64::EPSILON);
        let thickness = line.thickness.scalar_at(time).unwrap_or(1.0);
        position.add(time, start);
        scale.add(
            time,
            Vec2::new(length / line.bitmap_size.x.max(1.0), thickness),
        );
        rotation.add(time, delta.y.atan2(delta.x));
        opacity.add(time, final_opacity);
        color.add(time, final_color);
    }

    options.reducers().reduce(
        &mut position,
        &mut scale,
        &mut rotation,
        &mut opacity,
        &mut color,
    );

    ResolvedChannels2d {
        texture_path: line.texture_path.clone(),
        origin: line.origin,
        layer,
        layer_explicit,
        additive: false,
        flip_h: false,
        position,
        scale,
        rotation,
        opacity,
        color,
        extra_commands: Vec::new(),
        time_range: (
            times.first().copied().unwrap_or(0.0),
            times.last().copied().unwrap_or(0.0),
        ),
        texture_swaps: Vec::new(),
    }
}

#[allow(clippy::too_many_arguments)]
pub(super) fn triangle_sprite(
    texture_path: &str,
    origin: OsbOrigin,
    layer: OsbLayer,
    layer_explicit: bool,
    flip_h: bool,
    position: KeyframedValue<Vec2>,
    scale: KeyframedValue<Vec2>,
    rotation: KeyframedValue<f64>,
    opacity: KeyframedValue<f64>,
    color: KeyframedValue<Color4>,
    options: &Scene2dOptions,
    times: &[f64],
) -> ResolvedChannels2d {
    let mut position = position;
    let mut scale = scale;
    let mut rotation = rotation;
    let mut opacity = opacity;
    let mut color = color;
    options.reducers().reduce(
        &mut position,
        &mut scale,
        &mut rotation,
        &mut opacity,
        &mut color,
    );
    ResolvedChannels2d {
        texture_path: texture_path.to_string(),
        origin,
        layer,
        layer_explicit,
        additive: false,
        flip_h,
        position,
        scale,
        rotation,
        opacity,
        color,
        extra_commands: Vec::new(),
        time_range: (
            times.first().copied().unwrap_or(0.0),
            times.last().copied().unwrap_or(0.0),
        ),
        texture_swaps: Vec::new(),
    }
}

pub(super) fn resolve_triangle(
    camera: &Camera2d,
    chain: &[&dyn Object2d],
    triangle: &Triangle2d,
    layer: OsbLayer,
    layer_explicit: bool,
    times: &[f64],
    options: &Scene2dOptions,
) -> Vec<ResolvedChannels2d> {
    let mut left_position = KeyframedValue::new();
    let mut left_scale = KeyframedValue::new();
    let mut right_position = KeyframedValue::new();
    let mut right_scale = KeyframedValue::new();
    let mut rotation = KeyframedValue::new();
    let mut opacity = KeyframedValue::new();
    let mut color = KeyframedValue::new();

    for &time in times {
        let (world, final_opacity, final_color) = compose_chain(camera, chain, time);
        let points = triangle
            .points
            .clone()
            .map(|channel| world.apply(channel.vec2_at(time).unwrap_or(Vec2::ZERO)));
        let base = points[2] - points[0];
        let base_len = base.length();
        let dir = if base_len > f64::EPSILON {
            Vec2::new(base.x / base_len, base.y / base_len)
        } else {
            Vec2::new(1.0, 0.0)
        };
        let to_apex = points[1] - points[0];
        let dot = dir.x * to_apex.x + dir.y * to_apex.y;
        let foot = Vec2::new(points[0].x + dir.x * dot, points[0].y + dir.y * dot);
        let apex_h = (points[1] - foot).length();
        let rot = base.y.atan2(base.x);
        let bitmap = Vec2::new(
            triangle.bitmap_size.x.max(1.0),
            triangle.bitmap_size.y.max(1.0),
        );
        left_position.add(time, foot);
        left_scale.add(
            time,
            Vec2::new((base_len - dot) / bitmap.x, apex_h / bitmap.y),
        );
        right_position.add(time, foot);
        right_scale.add(time, Vec2::new(dot / bitmap.x, apex_h / bitmap.y));
        rotation.add(time, rot);
        opacity.add(time, final_opacity);
        color.add(time, final_color);
    }

    vec![
        triangle_sprite(
            &triangle.texture_path,
            triangle.origin,
            layer,
            layer_explicit,
            false,
            left_position,
            left_scale,
            rotation.clone(),
            opacity.clone(),
            color.clone(),
            options,
            times,
        ),
        triangle_sprite(
            &triangle.texture_path,
            triangle.origin,
            layer,
            layer_explicit,
            true,
            right_position,
            right_scale,
            rotation,
            opacity,
            color,
            options,
            times,
        ),
    ]
}
