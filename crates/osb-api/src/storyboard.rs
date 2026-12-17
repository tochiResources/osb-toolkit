//! The full storyboard model, read back from a live runtime.
//!
//! The runtime `Effect::generate` returns a [`Storyboard`](osb_runtime) model;
//! this module is the wire form of that model so the SDK `Generator` can return
//! the authored storyboard, matching the runtime shape. Commands are emitted in
//! a stable order (time, then kind) so the JSON is deterministic.

use std::collections::HashMap;

use osb_runtime::storyboarding::{
    Command as RuntimeCommand, CommandType as RuntimeCommandType,
    CommandValue as RuntimeCommandValue, Layer as RuntimeLayer, Loop as RuntimeLoop,
    OsbSprite as RuntimeSprite, ParameterTypeValue as RuntimeParameterValue,
    Storyboard as RuntimeStoryboard, Trigger as RuntimeTrigger,
};
use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::{EasingValue, OsbLayer, OsbLoopType, OsbOrigin};
use crate::math::{Color4, Vector2};
use crate::model::AnimationMeta;

/// A parameter command's numeric payload.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum ParameterValue {
    /// Horizontal-flip amount.
    FlipHorizontal(f64),
    /// Vertical-flip amount.
    FlipVertical(f64),
    /// Additive-blend amount.
    Additive(f64),
}

/// A command's endpoint value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(tag = "kind", content = "value", rename_all = "camelCase")]
pub enum CommandValue {
    /// A scalar value.
    Scalar(f64),
    /// A 2D value.
    Vector2(Vector2),
    /// A color value.
    Color(Color4),
    /// A parameter value.
    Parameter(ParameterValue),
    /// An absent value.
    None,
}

/// The kind of a storyboard command.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub enum StoryboardCommandKind {
    /// A move.
    #[default]
    Move,
    /// A horizontal move.
    MoveX,
    /// A vertical move.
    MoveY,
    /// A uniform scale.
    Scale,
    /// A per-axis scale.
    ScaleVec,
    /// A rotation.
    Rotate,
    /// A fade.
    Fade,
    /// A color.
    Color,
    /// A hue/saturation/brightness color.
    ColorHsb,
    /// A parameter (`P`).
    Parameter,
    /// An animatable origin offset.
    Anchor,
}

/// A single time-based command on a sprite timeline.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct StoryboardCommand {
    /// The command kind.
    pub kind: StoryboardCommandKind,
    /// The start time in milliseconds.
    pub start_time: f64,
    /// The end time in milliseconds.
    pub end_time: f64,
    /// The easing function or custom cubic-bezier curve.
    pub easing: EasingValue,
    /// The value at the command start time.
    pub start: CommandValue,
    /// The value at the command end time.
    pub end: CommandValue,
}

/// A loop group on a sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct StoryboardLoop {
    /// The loop start time in milliseconds.
    pub start_time: f64,
    /// The loop end time in milliseconds.
    pub end_time: f64,
    /// How the loop repeats.
    pub loop_type: OsbLoopType,
    /// The number of iterations.
    pub count: i32,
    /// The commands inside the loop.
    pub commands: Vec<StoryboardCommand>,
}

/// A trigger group on a sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct StoryboardTrigger {
    /// The trigger name (matches a hit object).
    pub name: String,
    /// The trigger start time in milliseconds.
    pub start_time: f64,
    /// The trigger end time in milliseconds.
    pub end_time: f64,
    /// The trigger group index.
    pub group: i32,
    /// The commands inside the trigger.
    pub commands: Vec<StoryboardCommand>,
}

/// A sprite with its full command surface.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct StoryboardSprite {
    /// The sprite's zero-based index within its layer.
    #[serde(default)]
    #[schema(read_only, required = true, default = 0)]
    pub index: usize,
    /// The sprite's name (authoring metadata; empty by default).
    pub name: String,
    /// The sprite's texture path (relative to the mapset).
    pub texture_path: String,
    /// The sprite anchor origin.
    pub origin: OsbOrigin,
    /// The initial origin offset in texture pixels.
    pub anchor: Vector2,
    /// The initial position.
    pub position: Vector2,
    /// The initial scale.
    pub scale: Vector2,
    /// The initial rotation in radians.
    pub rotation: f64,
    /// The initial opacity.
    pub opacity: f64,
    /// The initial color.
    pub color: Color4,
    /// Whether the sprite starts additive.
    pub additive: bool,
    /// Whether the sprite starts horizontally flipped.
    pub flip_h: bool,
    /// Whether the sprite starts vertically flipped.
    pub flip_v: bool,
    /// Whether the sprite is excluded from output (`DiscardSprite`).
    pub exclude: bool,
    /// The command split threshold for `.osb` export (`0` disables splitting).
    pub command_split_threshold: f64,
    /// Animation metadata, or `null` for a plain sprite.
    pub animation: Option<AnimationMeta>,
    /// The sprite's top-level commands.
    pub commands: Vec<StoryboardCommand>,
    /// The sprite's loop groups.
    pub loops: Vec<StoryboardLoop>,
    /// The sprite's trigger groups.
    pub triggers: Vec<StoryboardTrigger>,
}

/// A sound sample on a layer.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct StoryboardSample {
    /// The sample path (relative to the mapset).
    pub path: String,
    /// The sample time in milliseconds.
    pub time: f64,
    /// The sample volume (`0..=100`).
    pub volume: f64,
    /// Whether the sample is excluded from output.
    pub exclude: bool,
}

/// A layer or group with its sprites and samples.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct StoryboardLayer {
    /// The layer's zero-based index in the storyboard draw order.
    #[serde(default)]
    #[schema(read_only, required = true, default = 0)]
    pub index: usize,
    /// The layer/group identifier (`""` for an anonymous group).
    pub identifier: String,
    /// The osu! layer this layer or group belongs to.
    pub osb_layer: OsbLayer,
    /// Whether the group's children are emitted in reverse order.
    pub reverse_depth: bool,
    /// The layer's sprites, in creation order.
    pub sprites: Vec<StoryboardSprite>,
    /// The layer's sound samples.
    pub samples: Vec<StoryboardSample>,
}

/// A sprite's command list including loops and triggers.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteCommandsResult {
    /// The sprite's top-level commands.
    pub commands: Vec<StoryboardCommand>,
    /// The sprite's loop groups.
    pub loops: Vec<StoryboardLoop>,
    /// The sprite's trigger groups.
    pub triggers: Vec<StoryboardTrigger>,
}

/// Statistics for one command kind.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CommandKindStats {
    /// The command kind.
    pub kind: StoryboardCommandKind,
    /// The number of top-level commands of this kind.
    pub count: usize,
    /// The total cost of those commands.
    pub cost: f64,
}

/// Command counts, costs, bounds and diagnostics for a sprite.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteCommandStats {
    /// The number of top-level commands plus loop/trigger groups.
    pub command_count: usize,
    /// The total command cost (leaf commands including nested groups).
    pub command_cost: f64,
    /// The earliest command/group time.
    pub start_time: f64,
    /// The latest command/group time.
    pub end_time: f64,
    /// The number of loop groups.
    pub loop_count: usize,
    /// The number of trigger groups.
    pub trigger_count: usize,
    /// Whether move and moveX/moveY (or scale and scaleVec) are mixed.
    pub has_incompatible_commands: bool,
    /// Whether per-kind command timelines overlap.
    pub has_overlapped_commands: bool,
    /// Whether the sprite has any color command.
    pub has_color_command: bool,
    /// Whether the sprite has any fade command.
    pub has_fade_command: bool,
    /// Whether the sprite has any scale command.
    pub has_scale_command: bool,
    /// Whether the sprite has any per-axis scale command.
    pub has_scale_vec_command: bool,
    /// Whether the sprite has any parameter command.
    pub has_parameter_command: bool,
    /// Whether the sprite has any move command.
    pub has_move_command: bool,
    /// Whether the sprite has any horizontal move command.
    pub has_move_x_command: bool,
    /// Whether the sprite has any vertical move command.
    pub has_move_y_command: bool,
    /// Whether the sprite has any rotate command.
    pub has_rotate_command: bool,
    /// Whether the sprite has any anchor command.
    pub has_anchor_command: bool,
    /// Per-kind command counts and costs.
    pub by_kind: Vec<CommandKindStats>,
}

/// The whole storyboard, in draw order.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Storyboard {
    /// The layers and groups in draw order.
    pub layers: Vec<StoryboardLayer>,
}

/// The stable order commands are listed in.
const COMMAND_ORDER: [RuntimeCommandType; 11] = [
    RuntimeCommandType::Move,
    RuntimeCommandType::MoveX,
    RuntimeCommandType::MoveY,
    RuntimeCommandType::Scale,
    RuntimeCommandType::ScaleVec,
    RuntimeCommandType::Rotate,
    RuntimeCommandType::Fade,
    RuntimeCommandType::Color,
    RuntimeCommandType::ColorHsb,
    RuntimeCommandType::Parameter,
    RuntimeCommandType::Anchor,
];

impl From<RuntimeParameterValue> for ParameterValue {
    fn from(value: RuntimeParameterValue) -> Self {
        match value {
            RuntimeParameterValue::FlipHorizontal(v) => ParameterValue::FlipHorizontal(v),
            RuntimeParameterValue::FlipVertical(v) => ParameterValue::FlipVertical(v),
            RuntimeParameterValue::Additive(v) => ParameterValue::Additive(v),
        }
    }
}

impl From<RuntimeCommandValue> for CommandValue {
    fn from(value: RuntimeCommandValue) -> Self {
        match value {
            RuntimeCommandValue::Scalar(v) => CommandValue::Scalar(v),
            RuntimeCommandValue::Vector2(v) => CommandValue::Vector2(v),
            RuntimeCommandValue::Color(v) => CommandValue::Color(v),
            RuntimeCommandValue::Parameter(v) => CommandValue::Parameter(v.into()),
            RuntimeCommandValue::None => CommandValue::None,
        }
    }
}

impl From<RuntimeCommandType> for StoryboardCommandKind {
    fn from(kind: RuntimeCommandType) -> Self {
        match kind {
            RuntimeCommandType::Move => StoryboardCommandKind::Move,
            RuntimeCommandType::MoveX => StoryboardCommandKind::MoveX,
            RuntimeCommandType::MoveY => StoryboardCommandKind::MoveY,
            RuntimeCommandType::Scale => StoryboardCommandKind::Scale,
            RuntimeCommandType::ScaleVec => StoryboardCommandKind::ScaleVec,
            RuntimeCommandType::Rotate => StoryboardCommandKind::Rotate,
            RuntimeCommandType::Fade => StoryboardCommandKind::Fade,
            RuntimeCommandType::Color => StoryboardCommandKind::Color,
            RuntimeCommandType::ColorHsb => StoryboardCommandKind::ColorHsb,
            RuntimeCommandType::Parameter => StoryboardCommandKind::Parameter,
            RuntimeCommandType::Anchor => StoryboardCommandKind::Anchor,
            // Loop/Trigger are containers, not leaf commands.
            RuntimeCommandType::Loop | RuntimeCommandType::Trigger => {
                StoryboardCommandKind::Parameter
            }
        }
    }
}

/// Flattens a command map into a stable, time-ordered list.
/// Converts a runtime command map into the stable wire command list.
pub fn commands_to_wire(
    map: &HashMap<RuntimeCommandType, Vec<RuntimeCommand>>,
) -> Vec<StoryboardCommand> {
    commands(map)
}

fn commands(map: &HashMap<RuntimeCommandType, Vec<RuntimeCommand>>) -> Vec<StoryboardCommand> {
    let mut out = Vec::new();
    for kind in COMMAND_ORDER {
        if let Some(list) = map.get(&kind) {
            for command in list {
                out.push(StoryboardCommand {
                    kind: kind.into(),
                    start_time: command.start_time,
                    end_time: command.end_time,
                    easing: command_easing_value(command),
                    start: command.start_value.into(),
                    end: command.end_value.into(),
                });
            }
        }
    }
    out.sort_by(|a, b| {
        a.start_time
            .total_cmp(&b.start_time)
            .then(a.end_time.total_cmp(&b.end_time))
    });
    out
}

impl From<&RuntimeLoop> for StoryboardLoop {
    fn from(looped: &RuntimeLoop) -> Self {
        StoryboardLoop {
            start_time: looped.start_time,
            end_time: looped.end_time,
            loop_type: looped.loop_type,
            count: looped.count,
            commands: commands(looped.commands()),
        }
    }
}

impl From<&RuntimeTrigger> for StoryboardTrigger {
    fn from(trigger: &RuntimeTrigger) -> Self {
        StoryboardTrigger {
            name: trigger.trigger_name.clone(),
            start_time: trigger.start_time,
            end_time: trigger.end_time,
            group: trigger.group,
            commands: commands(trigger.commands()),
        }
    }
}

impl From<&RuntimeSprite> for StoryboardSprite {
    fn from(sprite: &RuntimeSprite) -> Self {
        StoryboardSprite {
            index: 0,
            name: sprite.name.clone(),
            texture_path: sprite.texture_path.clone(),
            origin: sprite.origin,
            anchor: sprite.anchor_point,
            position: sprite.initial_position,
            scale: sprite.initial_scale,
            rotation: sprite.initial_rotation,
            opacity: sprite.initial_opacity,
            color: sprite.initial_color,
            additive: sprite.additive,
            flip_h: sprite.flip_h,
            flip_v: sprite.flip_v,
            exclude: sprite.exclude,
            command_split_threshold: sprite.command_split_threshold,
            animation: sprite.animation.map(AnimationMeta::from),
            commands: commands(sprite.commands()),
            loops: sprite.loops().iter().map(StoryboardLoop::from).collect(),
            triggers: sprite
                .triggers()
                .iter()
                .map(StoryboardTrigger::from)
                .collect(),
        }
    }
}

impl From<&RuntimeLayer> for StoryboardLayer {
    fn from(layer: &RuntimeLayer) -> Self {
        StoryboardLayer {
            index: 0,
            identifier: layer.identifier().to_string(),
            osb_layer: layer.osb_layer(),
            reverse_depth: layer.reverse_depth(),
            sprites: layer
                .sprites()
                .iter()
                .enumerate()
                .map(|(index, sprite)| {
                    let mut model = StoryboardSprite::from(sprite);
                    model.index = index;
                    model
                })
                .collect(),
            samples: layer
                .samples()
                .iter()
                .map(|sample| StoryboardSample {
                    path: sample.path.clone(),
                    time: sample.time,
                    volume: sample.volume,
                    exclude: sample.exclude,
                })
                .collect(),
        }
    }
}

impl From<&RuntimeStoryboard> for Storyboard {
    fn from(storyboard: &RuntimeStoryboard) -> Self {
        Storyboard {
            layers: storyboard
                .layers()
                .enumerate()
                .map(|(index, layer)| {
                    let mut model = StoryboardLayer::from(layer);
                    model.index = index;
                    model
                })
                .collect(),
        }
    }
}

impl CommandValue {
    fn to_runtime(self) -> RuntimeCommandValue {
        match self {
            CommandValue::Scalar(value) => RuntimeCommandValue::Scalar(value),
            CommandValue::Vector2(value) => {
                RuntimeCommandValue::Vector2(osb_runtime::math::Vec2::new(value.x, value.y))
            }
            CommandValue::Color(value) => RuntimeCommandValue::Color(value),
            CommandValue::Parameter(value) => RuntimeCommandValue::Parameter(match value {
                ParameterValue::FlipHorizontal(amount) => {
                    RuntimeParameterValue::FlipHorizontal(amount)
                }
                ParameterValue::FlipVertical(amount) => RuntimeParameterValue::FlipVertical(amount),
                ParameterValue::Additive(amount) => RuntimeParameterValue::Additive(amount),
            }),
            CommandValue::None => RuntimeCommandValue::None,
        }
    }
}

impl StoryboardCommandKind {
    fn to_runtime(self) -> RuntimeCommandType {
        match self {
            StoryboardCommandKind::Move => RuntimeCommandType::Move,
            StoryboardCommandKind::MoveX => RuntimeCommandType::MoveX,
            StoryboardCommandKind::MoveY => RuntimeCommandType::MoveY,
            StoryboardCommandKind::Scale => RuntimeCommandType::Scale,
            StoryboardCommandKind::ScaleVec => RuntimeCommandType::ScaleVec,
            StoryboardCommandKind::Rotate => RuntimeCommandType::Rotate,
            StoryboardCommandKind::Fade => RuntimeCommandType::Fade,
            StoryboardCommandKind::Color => RuntimeCommandType::Color,
            StoryboardCommandKind::ColorHsb => RuntimeCommandType::ColorHsb,
            StoryboardCommandKind::Parameter => RuntimeCommandType::Parameter,
            StoryboardCommandKind::Anchor => RuntimeCommandType::Anchor,
        }
    }
}

fn command_easing_value(command: &RuntimeCommand) -> EasingValue {
    match command.cubic_bezier {
        Some(curve) => EasingValue::CubicBezier(curve),
        None if (command.easing_intensity - 1.0).abs() > f64::EPSILON => EasingValue::Easing(
            crate::enums::Easing::with_intensity(command.easing, command.easing_intensity),
        ),
        None => EasingValue::OsbEasing(command.easing),
    }
}

fn push_commands(sprite: &mut RuntimeSprite, commands: &[StoryboardCommand]) {
    for command in commands {
        let (easing, easing_intensity, cubic_bezier) = command.easing.to_runtime();
        let mut runtime = RuntimeCommand::new(
            command.start_time,
            command.end_time,
            easing,
            command.start.to_runtime(),
            command.end.to_runtime(),
        );
        runtime.easing_intensity = easing_intensity;
        runtime.cubic_bezier = cubic_bezier;
        sprite.push_command(command.kind.to_runtime(), runtime);
    }
}

impl StoryboardSprite {
    fn to_runtime(&self) -> RuntimeSprite {
        let origin = self.origin;
        let mut sprite = RuntimeSprite::new(self.texture_path.clone(), origin);
        sprite.name = self.name.clone();
        sprite.anchor_point = osb_runtime::math::Vec2::new(self.anchor.x, self.anchor.y);
        sprite.initial_position = osb_runtime::math::Vec2::new(self.position.x, self.position.y);
        sprite.initial_scale = osb_runtime::math::Vec2::new(self.scale.x, self.scale.y);
        sprite.initial_rotation = self.rotation;
        sprite.initial_opacity = self.opacity;
        sprite.initial_color = self.color;
        sprite.additive = self.additive;
        sprite.flip_h = self.flip_h;
        sprite.flip_v = self.flip_v;
        sprite.exclude = self.exclude;
        sprite.command_split_threshold = self.command_split_threshold;
        sprite.animation =
            self.animation
                .map(|animation| osb_runtime::storyboarding::AnimationMeta {
                    frame_count: animation.frames,
                    frame_delay: animation.frame_delay,
                    loop_type: animation.loop_type,
                });
        push_commands(&mut sprite, &self.commands);
        for loop_group in &self.loops {
            sprite.start_loop_group(loop_group.start_time, loop_group.count as f64);
            push_commands(&mut sprite, &loop_group.commands);
            sprite.end_group();
        }
        for trigger in &self.triggers {
            sprite.start_trigger_group(
                trigger.name.clone(),
                trigger.start_time,
                trigger.end_time,
                trigger.group,
            );
            push_commands(&mut sprite, &trigger.commands);
            sprite.end_group();
        }
        sprite
    }
}

impl Storyboard {
    /// Converts the wire model back into the runtime storyboard model.
    pub fn to_runtime(&self) -> RuntimeStoryboard {
        let mut storyboard = RuntimeStoryboard::new();
        for layer in &self.layers {
            let target = storyboard.layer(layer.identifier.clone());
            target.set_osb_layer(layer.osb_layer);
            target.set_reverse_depth(layer.reverse_depth);
            for sprite in &layer.sprites {
                let converted = sprite.to_runtime();
                target.add_sprite(converted);
            }
            for sample in &layer.samples {
                let created = target.create_sample(sample.path.clone(), sample.time, sample.volume);
                created.exclude = sample.exclude;
            }
        }
        storyboard
    }
}
