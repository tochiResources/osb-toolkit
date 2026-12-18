//! Conversion of generic storyboard sprites and sprite groups into 2D/3D scene
//! nodes, shared by the value operations (`addChild`/`addChildren`).
//!
//! A generic [`StoryboardSprite`] carries no scene dimension. Adding one to a
//! 2D node converts it into a [`Node2d`] carrying a [`Sprite2d`] leaf, while
//! adding one to a 3D node converts it into a sprite [`Node3d`]. A
//! [`StoryboardLayer`] (a layer or sprite group) becomes a group node whose
//! children are the converted sprites. Transform commands become node keyframe
//! channels so the converted child participates in parent/child inheritance
//! the same way as a native scene node.

use serde::de::Error as _;
use serde::{Deserialize, Deserializer};
use serde_json::Value;

use crate::enums::{OsbEasing, OsbLayer, OsbOrigin};
use crate::math::{Color4, Vector2};
use crate::model::AnimationMeta;
use crate::storyboard::{
    CommandValue, StoryboardCommand, StoryboardCommandKind, StoryboardLayer, StoryboardLoop,
    StoryboardSprite, StoryboardTrigger,
};
use crate::storyboarding2d::{
    Channel2d, ChannelKeyframe, Node2d, Node2dChild, Sprite2d, Transform2d,
};
use crate::storyboarding3d::{
    Keyframe1, Keyframe2, Keyframe3, Keyframe4, Node3d, Node3dChild, Node3dKind,
};

/// A generic storyboard sprite parsed with defaults for omitted optional state.
#[derive(Debug, Clone, Deserialize)]
#[serde(rename_all = "camelCase")]
struct SpriteInput {
    #[serde(default)]
    name: String,
    #[serde(default)]
    texture_path: String,
    #[serde(default)]
    origin: OsbOrigin,
    #[serde(default)]
    anchor: Vector2,
    #[serde(default)]
    position: Vector2,
    #[serde(default = "one_vector2")]
    scale: Vector2,
    #[serde(default)]
    rotation: f64,
    #[serde(default = "one")]
    opacity: f64,
    #[serde(default = "white")]
    color: Color4,
    #[serde(default)]
    additive: bool,
    #[serde(default)]
    flip_h: bool,
    #[serde(default)]
    flip_v: bool,
    #[serde(default)]
    exclude: bool,
    #[serde(default)]
    command_split_threshold: f64,
    #[serde(default)]
    animation: Option<AnimationMeta>,
    #[serde(default)]
    commands: Vec<StoryboardCommand>,
    #[serde(default)]
    loops: Vec<StoryboardLoop>,
    #[serde(default)]
    triggers: Vec<StoryboardTrigger>,
}

fn one() -> f64 {
    1.0
}

fn one_vector2() -> Vector2 {
    Vector2::ONE
}

fn white() -> Color4 {
    Color4::WHITE
}

impl From<SpriteInput> for StoryboardSprite {
    fn from(input: SpriteInput) -> Self {
        StoryboardSprite {
            index: 0,
            name: input.name,
            texture_path: input.texture_path,
            origin: input.origin,
            initial: crate::model::SpriteState {
                anchor: input.anchor,
                position: input.position,
                scale: input.scale,
                rotation: input.rotation,
                opacity: input.opacity,
                color: input.color,
                additive: input.additive,
                flip_h: input.flip_h,
                flip_v: input.flip_v,
            },
            exclude: input.exclude,
            command_split_threshold: input.command_split_threshold,
            animation: input.animation,
            commands: input.commands,
            loops: input.loops,
            triggers: input.triggers,
        }
    }
}

/// A sprite group/layer parsed with defaults for omitted collection fields.
#[derive(Debug, Clone, Deserialize)]
#[serde(rename_all = "camelCase")]
struct LayerInput {
    #[serde(default)]
    identifier: String,
    #[serde(default)]
    osb_layer: OsbLayer,
    #[serde(default)]
    reverse_depth: bool,
    #[serde(default)]
    sprites: Vec<Value>,
}

impl LayerInput {
    fn into_layer(self) -> Result<StoryboardLayer, String> {
        let mut sprites = Vec::with_capacity(self.sprites.len());
        for sprite in self.sprites {
            sprites.push(parse_sprite_value(&sprite)?);
        }
        Ok(StoryboardLayer {
            index: 0,
            identifier: self.identifier,
            osb_layer: self.osb_layer,
            reverse_depth: self.reverse_depth,
            sprites,
            samples: Vec::new(),
        })
    }
}

fn parse_sprite_value(value: &Value) -> Result<StoryboardSprite, String> {
    let input: SpriteInput = serde_json::from_value(value.clone()).map_err(|e| e.to_string())?;
    Ok(input.into())
}

/// Classifies and decodes a 2D child input.
impl<'de> Deserialize<'de> for Node2dChild {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let value = Value::deserialize(deserializer)?;
        let object = value
            .as_object()
            .ok_or_else(|| D::Error::custom("a 2D child must be an object"))?;
        if object.contains_key("texturePath") {
            let input: SpriteInput = serde_json::from_value(value)
                .map_err(|error| D::Error::custom(error.to_string()))?;
            return Ok(Node2dChild::StoryboardSprite(input.into()));
        }
        if object.contains_key("sprites")
            || object.contains_key("samples")
            || object.contains_key("identifier")
        {
            let input: LayerInput = serde_json::from_value(value)
                .map_err(|error| D::Error::custom(error.to_string()))?;
            let layer = input.into_layer().map_err(D::Error::custom)?;
            return Ok(Node2dChild::StoryboardLayer(layer));
        }
        let node: Node2d =
            serde_json::from_value(value).map_err(|error| D::Error::custom(error.to_string()))?;
        Ok(Node2dChild::Node2d(node))
    }
}

/// Classifies and decodes a 3D child input.
impl<'de> Deserialize<'de> for Node3dChild {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let value = Value::deserialize(deserializer)?;
        let object = value
            .as_object()
            .ok_or_else(|| D::Error::custom("a 3D child must be an object"))?;
        if object.contains_key("texturePath") {
            let input: SpriteInput = serde_json::from_value(value)
                .map_err(|error| D::Error::custom(error.to_string()))?;
            return Ok(Node3dChild::StoryboardSprite(input.into()));
        }
        if object.contains_key("sprites")
            || object.contains_key("samples")
            || object.contains_key("identifier")
        {
            let input: LayerInput = serde_json::from_value(value)
                .map_err(|error| D::Error::custom(error.to_string()))?;
            let layer = input.into_layer().map_err(D::Error::custom)?;
            return Ok(Node3dChild::StoryboardLayer(layer));
        }
        let node: Node3d =
            serde_json::from_value(value).map_err(|error| D::Error::custom(error.to_string()))?;
        Ok(Node3dChild::Node3d(node))
    }
}

/// A keyframe channel being assembled from a generic sprite's commands.
#[derive(Debug, Clone, Default)]
struct ChannelKeys {
    keys: Vec<ChannelKeyframe>,
}

impl ChannelKeys {
    fn new() -> Self {
        Self::default()
    }

    fn is_empty(&self) -> bool {
        self.keys.is_empty()
    }

    /// Records a command start key (a key at the same time is replaced).
    fn start(&mut self, time: f64, value: Vec<f64>, easing: OsbEasing) {
        let key = ChannelKeyframe {
            time,
            value,
            easing: (easing != OsbEasing::None).then_some(easing),
        };
        if let Some(existing) = self
            .keys
            .iter_mut()
            .find(|existing| (existing.time - time).abs() <= 1e-9)
        {
            *existing = key;
        } else {
            self.keys.push(key);
            self.keys.sort_by(|a, b| a.time.total_cmp(&b.time));
        }
    }

    /// Records a command end key only when no other command starts there.
    fn end(&mut self, time: f64, value: Vec<f64>) {
        if self
            .keys
            .iter()
            .any(|existing| (existing.time - time).abs() <= 1e-9)
        {
            return;
        }
        self.keys.push(ChannelKeyframe {
            time,
            value,
            easing: None,
        });
        self.keys.sort_by(|a, b| a.time.total_cmp(&b.time));
    }

    fn ensure_initial(&mut self, initial: Vec<f64>, default: &[f64], force: bool) {
        let different = initial
            .iter()
            .zip(default.iter())
            .any(|(a, b)| (a - b).abs() > 1e-9);
        if self.keys.is_empty() {
            if different || force {
                self.start(0.0, initial, OsbEasing::None);
            }
            return;
        }
        let has_zero = self.keys.first().is_some_and(|key| key.time.abs() <= 1e-9);
        let starts_after_zero = self.keys.first().is_some_and(|key| key.time > 1e-9);
        if !has_zero && starts_after_zero {
            self.start(0.0, initial, OsbEasing::None);
        }
    }

    fn finish(self) -> Option<Channel2d> {
        if self.keys.is_empty() {
            None
        } else {
            Some(Channel2d { keys: self.keys })
        }
    }
}

fn scalar(value: &CommandValue) -> Option<f64> {
    match value {
        CommandValue::Scalar(value) => Some(*value),
        _ => None,
    }
}

fn vector(value: &CommandValue) -> Option<[f64; 2]> {
    match value {
        CommandValue::Vector2(point) => Some([point.x, point.y]),
        _ => None,
    }
}

fn color(value: &CommandValue) -> Option<[f64; 4]> {
    match value {
        CommandValue::Color(color) => Some([color.r, color.g, color.b, color.a]),
        _ => None,
    }
}

fn extend_values<const N: usize>(
    keys: &mut ChannelKeys,
    command: &StoryboardCommand,
    values: Option<([f64; N], [f64; N])>,
) {
    let Some((start, end)) = values else {
        return;
    };
    keys.start(
        command.start_time,
        start.to_vec(),
        command.easing.osb_easing().unwrap_or(OsbEasing::None),
    );
    keys.end(command.end_time, end.to_vec());
}

fn add_vector_command(keys: &mut ChannelKeys, command: &StoryboardCommand) -> bool {
    let (Some(start), Some(end)) = (vector(&command.start), vector(&command.end)) else {
        return false;
    };
    extend_values(keys, command, Some((start, end)));
    true
}

fn add_color_command(keys: &mut ChannelKeys, command: &StoryboardCommand) -> bool {
    let (Some(start), Some(end)) = (color(&command.start), color(&command.end)) else {
        return false;
    };
    extend_values(keys, command, Some((start, end)));
    true
}

fn add_scaled_scalar_command(
    keys: &mut ChannelKeys,
    command: &StoryboardCommand,
    scale_x: f64,
    scale_y: f64,
) -> bool {
    let (Some(start), Some(end)) = (scalar(&command.start), scalar(&command.end)) else {
        return false;
    };
    extend_values(
        keys,
        command,
        Some((
            [start * scale_x, start * scale_y],
            [end * scale_x, end * scale_y],
        )),
    );
    true
}

/// Flattens loops and triggers into a single absolute-time command list.
fn flattened_commands(sprite: &StoryboardSprite) -> Vec<StoryboardCommand> {
    let mut commands = sprite.commands.clone();
    for group in &sprite.loops {
        let span = group
            .commands
            .iter()
            .map(|command| command.end_time)
            .fold(0.0_f64, f64::max);
        if group.count <= 0 || !span.is_finite() || span <= 0.0 {
            continue;
        }
        for iteration in 0..group.count {
            let offset = group.start_time + span * iteration as f64;
            for command in &group.commands {
                let mut shifted = *command;
                shifted.start_time += offset;
                shifted.end_time += offset;
                commands.push(shifted);
            }
        }
    }
    for trigger in &sprite.triggers {
        commands.extend(trigger.commands.iter().copied());
    }
    commands.sort_by(|a, b| {
        a.start_time
            .total_cmp(&b.start_time)
            .then(a.end_time.total_cmp(&b.end_time))
    });
    commands
}

/// The transform channels extracted from a generic sprite.
struct ConvertedTransforms {
    position: Option<Channel2d>,
    scale: Option<Channel2d>,
    rotation: Option<Channel2d>,
    opacity: Option<Channel2d>,
    color: Option<Channel2d>,
    anchor: Option<Channel2d>,
    extra_commands: Vec<StoryboardCommand>,
}

fn sample_scalar(keys: &[ChannelKeyframe], time: f64) -> f64 {
    if keys.is_empty() {
        return 0.0;
    }
    let mut previous = &keys[0];
    for key in keys {
        if key.time <= time + 1e-9 {
            previous = key;
        } else {
            let span = key.time - previous.time;
            if span > 1e-9 {
                let raw = ((time - previous.time) / span).clamp(0.0, 1.0) as f32;
                let eased = previous.easing.unwrap_or(OsbEasing::None).apply(raw) as f64;
                let value0 = previous.value.first().copied().unwrap_or(0.0);
                let value1 = key.value.first().copied().unwrap_or(value0);
                return value0 + (value1 - value0) * eased;
            }
            return previous.value.first().copied().unwrap_or(0.0);
        }
    }
    previous.value.first().copied().unwrap_or(0.0)
}

fn merge_axes(x: Vec<ChannelKeyframe>, y: Vec<ChannelKeyframe>) -> Vec<ChannelKeyframe> {
    let mut times: Vec<f64> = x.iter().chain(y.iter()).map(|key| key.time).collect();
    times.sort_by(f64::total_cmp);
    times.dedup_by(|a, b| (*a - *b).abs() <= 1e-9);
    times
        .into_iter()
        .map(|time| {
            let xkey = x.iter().find(|key| (key.time - time).abs() <= 1e-9);
            let ykey = y.iter().find(|key| (key.time - time).abs() <= 1e-9);
            let easing = xkey
                .and_then(|key| key.easing)
                .or_else(|| ykey.and_then(|key| key.easing));
            ChannelKeyframe {
                time,
                value: vec![sample_scalar(&x, time), sample_scalar(&y, time)],
                easing,
            }
        })
        .collect()
}

fn convert_transforms(sprite: &StoryboardSprite) -> ConvertedTransforms {
    let commands = flattened_commands(sprite);
    let sign_x = if sprite.initial.flip_h { -1.0 } else { 1.0 };
    let sign_y = if sprite.initial.flip_v { -1.0 } else { 1.0 };

    let has_move = commands
        .iter()
        .any(|command| command.kind == StoryboardCommandKind::Move);
    let has_scale_vec = commands
        .iter()
        .any(|command| command.kind == StoryboardCommandKind::ScaleVec);

    let mut position = ChannelKeys::new();
    let mut position_x = ChannelKeys::new();
    let mut position_y = ChannelKeys::new();
    let mut scale = ChannelKeys::new();
    let mut rotation = ChannelKeys::new();
    let mut opacity = ChannelKeys::new();
    let mut color = ChannelKeys::new();
    let mut anchor = ChannelKeys::new();
    let mut extra_commands = Vec::new();

    for command in &commands {
        let handled = match command.kind {
            StoryboardCommandKind::Move if has_move => add_vector_command(&mut position, command),
            StoryboardCommandKind::MoveX if !has_move => {
                add_scalar_scalar_to(&mut position_x, command)
            }
            StoryboardCommandKind::MoveY if !has_move => {
                add_scalar_scalar_to(&mut position_y, command)
            }
            StoryboardCommandKind::ScaleVec if has_scale_vec => {
                add_scaled_scale_vec(&mut scale, command, sign_x, sign_y)
            }
            StoryboardCommandKind::Scale if !has_scale_vec => {
                add_scaled_scalar_command(&mut scale, command, sign_x, sign_y)
            }
            StoryboardCommandKind::Rotate => add_scalar_to_scalar(&mut rotation, command),
            StoryboardCommandKind::Fade => add_scalar_to_scalar(&mut opacity, command),
            StoryboardCommandKind::Color => add_color_command(&mut color, command),
            StoryboardCommandKind::Anchor => add_vector_command(&mut anchor, command),
            _ => false,
        };
        if !handled {
            extra_commands.push(*command);
        }
    }
    if !has_move && (!position_x.is_empty() || !position_y.is_empty()) {
        position_x.ensure_initial(vec![sprite.initial.position.x], &[0.0], false);
        position_y.ensure_initial(vec![sprite.initial.position.y], &[0.0], false);
        position.keys = merge_axes(position_x.keys, position_y.keys);
    }
    position.ensure_initial(
        vec![sprite.initial.position.x, sprite.initial.position.y],
        &[0.0, 0.0],
        false,
    );
    scale.ensure_initial(
        vec![
            sprite.initial.scale.x * sign_x,
            sprite.initial.scale.y * sign_y,
        ],
        &[1.0, 1.0],
        false,
    );
    rotation.ensure_initial(vec![sprite.initial.rotation], &[0.0], false);
    opacity.ensure_initial(vec![sprite.initial.opacity], &[1.0], false);
    color.ensure_initial(
        vec![
            sprite.initial.color.r,
            sprite.initial.color.g,
            sprite.initial.color.b,
            sprite.initial.color.a,
        ],
        &[1.0, 1.0, 1.0, 1.0],
        false,
    );
    anchor.ensure_initial(
        vec![sprite.initial.anchor.x, sprite.initial.anchor.y],
        &[0.0, 0.0],
        false,
    );

    ConvertedTransforms {
        position: position.finish(),
        scale: scale.finish(),
        rotation: rotation.finish(),
        opacity: opacity.finish(),
        color: color.finish(),
        anchor: anchor.finish(),
        extra_commands,
    }
}

fn add_scalar_scalar_to(keys: &mut ChannelKeys, command: &StoryboardCommand) -> bool {
    let (Some(start), Some(end)) = (scalar(&command.start), scalar(&command.end)) else {
        return false;
    };
    extend_values(keys, command, Some(([start], [end])));
    true
}

fn add_scalar_to_scalar(keys: &mut ChannelKeys, command: &StoryboardCommand) -> bool {
    let (Some(start), Some(end)) = (scalar(&command.start), scalar(&command.end)) else {
        return false;
    };
    extend_values(keys, command, Some(([start], [end])));
    true
}

fn add_scaled_scale_vec(
    keys: &mut ChannelKeys,
    command: &StoryboardCommand,
    scale_x: f64,
    scale_y: f64,
) -> bool {
    let (Some(start), Some(end)) = (vector(&command.start), vector(&command.end)) else {
        return false;
    };
    extend_values(
        keys,
        command,
        Some((
            [start[0] * scale_x, start[1] * scale_y],
            [end[0] * scale_x, end[1] * scale_y],
        )),
    );
    true
}

fn transform2d(transforms: &ConvertedTransforms) -> Option<Transform2d> {
    let transform = Transform2d {
        position: transforms.position.clone(),
        scale: transforms.scale.clone(),
        rotation: transforms.rotation.clone(),
        opacity: transforms.opacity.clone(),
        color: transforms.color.clone(),
        anchor: transforms.anchor.clone(),
    };
    (transform.position.is_some()
        || transform.scale.is_some()
        || transform.rotation.is_some()
        || transform.opacity.is_some()
        || transform.color.is_some()
        || transform.anchor.is_some())
    .then_some(transform)
}

fn nonempty_name(name: &str) -> Option<String> {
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

fn animation_frame_path(path: &str, frame: i32) -> String {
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

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn converts_a_generic_sprite_to_a_2d_sprite_node() {
        let value = serde_json::json!({
            "texturePath": "sb/dot.png",
            "origin": "Centre",
            "position": { "x": 10, "y": 20 },
            "opacity": 0.5,
            "commands": [{
                "kind": "move",
                "startTime": 0,
                "endTime": 100,
                "easing": "OutQuad",
                "start": { "kind": "vector2", "value": { "x": 10, "y": 20 } },
                "end": { "kind": "vector2", "value": { "x": 110, "y": 20 } }
            }]
        });
        let child: Node2dChild = serde_json::from_value(value).unwrap();
        let node = convert_node2d_child(child);
        assert_eq!(node.index, 0);
        let sprite = node.sprite.unwrap();
        assert_eq!(sprite.texture_path, "sb/dot.png");
        assert_eq!(sprite.origin, OsbOrigin::Centre);
        let transform = node.transform.unwrap();
        let position = transform.position.unwrap();
        assert_eq!(position.keys.len(), 2);
        assert_eq!(position.keys[0].value, vec![10.0, 20.0]);
        assert_eq!(position.keys[0].easing, Some(OsbEasing::OutQuad));
        assert_eq!(position.keys[1].value, vec![110.0, 20.0]);
        assert_eq!(transform.opacity.unwrap().keys[0].value, vec![0.5]);
        assert!(sprite.commands.is_empty());
    }

    #[test]
    fn converts_a_generic_sprite_to_a_3d_sprite_node() {
        let value = serde_json::json!({
            "texturePath": "sb/f.png",
            "origin": "BottomCentre",
            "position": { "x": 10, "y": 20 },
            "scale": { "x": 2, "y": 3 },
            "rotation": 0.5,
            "additive": true,
            "animation": { "frames": 3, "frameDelay": 40, "loopType": "LoopForever" },
            "commands": [{
                "kind": "fade",
                "startTime": 0,
                "endTime": 100,
                "easing": "None",
                "start": { "kind": "scalar", "value": 1 },
                "end": { "kind": "scalar", "value": 0 }
            }]
        });
        let child: Node3dChild = serde_json::from_value(value).unwrap();
        let node = convert_node3d_child(child);
        assert_eq!(node.kind, Some(Node3dKind::Sprite));
        assert_eq!(node.sprite, "sb/f.png");
        assert_eq!(node.origin, Some(OsbOrigin::BottomCentre.osb_id()));
        assert_eq!(node.additive, Some(true));
        assert_eq!(node.rotation_mode, Some(crate::object3d::LegacyAxis::Fixed));
        assert_eq!(node.use_distance_fade, Some(false));
        assert_eq!(node.position[0].value, [10.0, 20.0, 0.0]);
        assert_eq!(node.sprite_scale[0].value, [2.0, 3.0]);
        assert_eq!(node.sprite_rotation[0].value, 0.5);
        assert_eq!(node.opacity.len(), 2);
        assert_eq!(node.opacity[1].value, 0.0);
        assert_eq!(node.frames, vec!["sb/f0.png", "sb/f1.png", "sb/f2.png"]);
        assert_eq!(node.frame_delay, Some(40.0));
    }

    #[test]
    fn converts_a_storyboard_layer_to_group_nodes_with_children() {
        let layer = StoryboardLayer {
            index: 4,
            identifier: "Group".to_string(),
            osb_layer: OsbLayer::Overlay,
            reverse_depth: true,
            sprites: vec![
                StoryboardSprite {
                    index: 0,
                    name: "first".to_string(),
                    texture_path: "sb/first.png".to_string(),
                    origin: OsbOrigin::Centre,
                    initial: crate::model::SpriteState {
                        anchor: Vector2::ZERO,
                        position: Vector2::ZERO,
                        scale: Vector2::ONE,
                        rotation: 0.0,
                        opacity: 1.0,
                        color: Color4::WHITE,
                        additive: false,
                        flip_h: false,
                        flip_v: false,
                    },
                    exclude: false,
                    command_split_threshold: 0.0,
                    animation: None,
                    commands: Vec::new(),
                    loops: Vec::new(),
                    triggers: Vec::new(),
                },
                StoryboardSprite {
                    index: 1,
                    name: "second".to_string(),
                    texture_path: "sb/second.png".to_string(),
                    origin: OsbOrigin::Centre,
                    initial: crate::model::SpriteState {
                        anchor: Vector2::ZERO,
                        position: Vector2::ZERO,
                        scale: Vector2::ONE,
                        rotation: 0.0,
                        opacity: 1.0,
                        color: Color4::WHITE,
                        additive: false,
                        flip_h: false,
                        flip_v: false,
                    },
                    exclude: false,
                    command_split_threshold: 0.0,
                    animation: None,
                    commands: Vec::new(),
                    loops: Vec::new(),
                    triggers: Vec::new(),
                },
            ],
            samples: Vec::new(),
        };
        let node = layer_to_node2d(&layer);
        assert_eq!(node.name.as_deref(), Some("Group"));
        assert_eq!(node.layer, Some(OsbLayer::Overlay));
        assert_eq!(node.children.len(), 2);
        assert_eq!(node.children[0].index, 0);
        assert_eq!(node.children[1].index, 1);
        assert_eq!(
            node.children[0].sprite.as_ref().unwrap().texture_path,
            "sb/second.png"
        );
        assert_eq!(
            node.children[1].sprite.as_ref().unwrap().texture_path,
            "sb/first.png"
        );

        let node3d = layer_to_node3d(&layer);
        assert_eq!(node3d.kind, Some(Node3dKind::Group));
        assert_eq!(node3d.layer, Some(OsbLayer::Overlay));
        assert_eq!(node3d.children_inherit_layer, Some(true));
        assert_eq!(node3d.children.len(), 2);
        assert_eq!(node3d.children[0].sprite, "sb/second.png");
    }

    #[test]
    fn flattens_loop_and_trigger_commands_into_node_channels() {
        let value = serde_json::json!({
            "texturePath": "sb/dot.png",
            "origin": "Centre",
            "loops": [{
                "startTime": 0,
                "endTime": 200,
                "loopType": "LoopOnce",
                "count": 2,
                "commands": [{
                    "kind": "move",
                    "startTime": 0,
                    "endTime": 100,
                    "easing": "None",
                    "start": { "kind": "vector2", "value": { "x": 0, "y": 0 } },
                    "end": { "kind": "vector2", "value": { "x": 100, "y": 0 } }
                }]
            }],
            "triggers": [{
                "name": "Hit",
                "startTime": 0,
                "endTime": 50,
                "group": 0,
                "commands": [{
                    "kind": "fade",
                    "startTime": 0,
                    "endTime": 50,
                    "easing": "None",
                    "start": { "kind": "scalar", "value": 0 },
                    "end": { "kind": "scalar", "value": 1 }
                }]
            }]
        });
        let child: Node2dChild = serde_json::from_value(value).unwrap();
        let node = convert_node2d_child(child);
        let transform = node.transform.unwrap();
        let position = transform.position.unwrap();
        assert_eq!(position.keys.len(), 3);
        assert_eq!(position.keys[1].time, 100.0);
        assert_eq!(position.keys[2].time, 200.0);
        assert_eq!(transform.opacity.unwrap().keys.len(), 2);
    }
}
