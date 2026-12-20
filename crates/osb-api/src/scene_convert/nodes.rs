#[allow(unused_imports)]
use super::*;

pub(super) fn nonempty_name(name: &str) -> Option<String> {
    (!name.is_empty()).then(|| name.to_string())
}

/// Converts a generic storyboard sprite into a 2D sprite node.
pub fn sprite_to_node2d(sprite: &StoryboardSprite) -> Node2d {
    let transforms = convert_transforms(sprite);
    let mut node = Node2d {
        index: 0,
        name: nonempty_name(&sprite.name),
        transform: transform2d(&transforms),
        sprite: Some(Sprite2d {
            texture_path: sprite.texture_path.clone(),
            origin: sprite.origin,
            additive: Some(sprite.initial.additive),
            commands: transforms.extra_commands.clone(),
            frames: sprite.animation.map(|animation| animation.frames),
            frame_delay: sprite.animation.map(|animation| animation.frame_delay),
            loop_type: sprite.animation.map(|animation| animation.loop_type),
        }),
        ..Node2d::default()
    };
    node.reindex_children();
    node
}

/// Converts a generic storyboard sprite into a 3D sprite node.
pub fn sprite_to_node3d(sprite: &StoryboardSprite) -> Node3d {
    let transforms = convert_transforms(sprite);
    let origin = sprite.origin;
    let mut node = Node3d {
        index: 0,
        name: nonempty_name(&sprite.name),
        kind: Some(Node3dKind::Sprite),
        sprite: sprite.texture_path.clone(),
        origin: Some(origin.osb_id()),
        additive: Some(sprite.initial.additive),
        position: transforms
            .position
            .as_ref()
            .map(|channel| {
                channel
                    .keys
                    .iter()
                    .map(|key| Keyframe3 {
                        time: key.time,
                        value: [
                            key.value.first().copied().unwrap_or(0.0),
                            key.value.get(1).copied().unwrap_or(0.0),
                            0.0,
                        ],
                    })
                    .collect()
            })
            .unwrap_or_default(),
        sprite_scale: transforms
            .scale
            .as_ref()
            .map(|channel| {
                channel
                    .keys
                    .iter()
                    .map(|key| Keyframe2 {
                        time: key.time,
                        value: [
                            key.value.first().copied().unwrap_or(1.0),
                            key.value.get(1).copied().unwrap_or(1.0),
                        ],
                    })
                    .collect()
            })
            .unwrap_or_default(),
        sprite_rotation: transforms
            .rotation
            .as_ref()
            .map(|channel| {
                channel
                    .keys
                    .iter()
                    .map(|key| Keyframe1 {
                        time: key.time,
                        value: key.value.first().copied().unwrap_or(0.0),
                    })
                    .collect()
            })
            .unwrap_or_default(),
        rotation_mode: Some(crate::object3d::LegacyAxis::Fixed),
        use_distance_fade: Some(false),
        opacity: transforms
            .opacity
            .as_ref()
            .map(|channel| {
                channel
                    .keys
                    .iter()
                    .map(|key| Keyframe1 {
                        time: key.time,
                        value: key.value.first().copied().unwrap_or(1.0),
                    })
                    .collect()
            })
            .unwrap_or_default(),
        color: transforms
            .color
            .as_ref()
            .map(|channel| {
                channel
                    .keys
                    .iter()
                    .map(|key| Keyframe4 {
                        time: key.time,
                        value: [
                            key.value.first().copied().unwrap_or(1.0),
                            key.value.get(1).copied().unwrap_or(1.0),
                            key.value.get(2).copied().unwrap_or(1.0),
                            key.value.get(3).copied().unwrap_or(1.0),
                        ],
                    })
                    .collect()
            })
            .unwrap_or_default(),
        pivot: transforms
            .anchor
            .as_ref()
            .map(|channel| {
                channel
                    .keys
                    .iter()
                    .map(|key| Keyframe3 {
                        time: key.time,
                        value: [
                            key.value.first().copied().unwrap_or(0.0),
                            key.value.get(1).copied().unwrap_or(0.0),
                            0.0,
                        ],
                    })
                    .collect()
            })
            .unwrap_or_default(),
        ..Node3d::default()
    };
    if let Some(animation) = sprite.animation {
        if animation.frames > 0 {
            node.frames = (0..animation.frames)
                .map(|frame| animation_frame_path(&sprite.texture_path, frame))
                .collect();
            node.frame_delay = Some(animation.frame_delay);
        }
    }
    node.reindex_children();
    node
}

pub(super) fn animation_frame_path(path: &str, frame: i32) -> String {
    match path.rfind('.') {
        Some(index) => format!("{}{}{}", &path[..index], frame, &path[index..]),
        None => format!("{path}{frame}"),
    }
}

/// Converts a storyboard layer/group into a 2D group node.
pub fn layer_to_node2d(layer: &StoryboardLayer) -> Node2d {
    let mut sprites: Vec<&StoryboardSprite> = layer.sprites.iter().collect();
    if layer.reverse_depth {
        sprites.reverse();
    }
    let children: Vec<Node2d> = sprites.into_iter().map(sprite_to_node2d).collect();
    let mut node = Node2d {
        index: 0,
        name: nonempty_name(&layer.identifier),
        layer: Some(layer.osb_layer),
        children,
        ..Node2d::default()
    };
    node.reindex_children();
    node
}

/// Converts a storyboard layer/group into a 3D group node.
pub fn layer_to_node3d(layer: &StoryboardLayer) -> Node3d {
    let mut sprites: Vec<&StoryboardSprite> = layer.sprites.iter().collect();
    if layer.reverse_depth {
        sprites.reverse();
    }
    let children: Vec<Node3d> = sprites.into_iter().map(sprite_to_node3d).collect();
    let mut node = Node3d {
        index: 0,
        name: nonempty_name(&layer.identifier),
        layer: Some(layer.osb_layer),
        kind: Some(Node3dKind::Group),
        children_inherit_layer: Some(true),
        children,
        ..Node3d::default()
    };
    node.reindex_children();
    node
}

/// Converts a 2D child input into its 2D node representation.
pub fn convert_node2d_child(child: Node2dChild) -> Node2d {
    match child {
        Node2dChild::Node2d(node) => node,
        Node2dChild::StoryboardSprite(sprite) => sprite_to_node2d(&sprite),
        Node2dChild::StoryboardLayer(layer) => layer_to_node2d(&layer),
    }
}

/// Converts a 3D child input into its 3D node representation.
pub fn convert_node3d_child(child: Node3dChild) -> Node3d {
    match child {
        Node3dChild::Node3d(node) => node,
        Node3dChild::StoryboardSprite(sprite) => sprite_to_node3d(&sprite),
        Node3dChild::StoryboardLayer(layer) => layer_to_node3d(&layer),
    }
}
