//! Wire shapes for a plain 2D storyboard scene (`Scene2d`) and its bake.
//!
//! Mirrors the `osb-runtime` 2D scene model (`Node2d`, `Sprite2d`, `Camera2d`)
//! and the existing native `scene2d` JSON: every animated field is a keyframe
//! channel, and a node may carry a sprite leaf or children.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::{Easing, OsbLayer, OsbOrigin};
use crate::storyboard::StoryboardCommand;

/// A keyframe with a scalar, vector or color value.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Keyframe2d {
    /// The keyframe time in milliseconds.
    pub time: f64,
    /// The value components (`[x, y]`, `[x, y, z]`, a color, ...).
    pub value: Vec<f64>,
    /// The easing applied from this keyframe to the next.
    #[serde(default)]
    pub easing: Option<Easing>,
}

/// A keyframed channel.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Channel2d {
    /// The keyframes, ordered by time.
    pub keys: Vec<Keyframe2d>,
}

/// A node's static transform channels.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Transform2dInput {
    /// Translation in storyboard pixels.
    #[serde(default)]
    pub position: Option<Channel2d>,
    /// Per-axis scale.
    #[serde(default)]
    pub scale: Option<Channel2d>,
    /// Rotation in radians.
    #[serde(default)]
    pub rotation: Option<Channel2d>,
    /// Opacity in `0..=1`.
    #[serde(default)]
    pub opacity: Option<Channel2d>,
    /// Tint color.
    #[serde(default)]
    pub color: Option<Channel2d>,
    /// The rotation/scale pivot.
    #[serde(default)]
    pub anchor: Option<Channel2d>,
}

/// A sprite leaf inside a 2D scene.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Sprite2dInput {
    /// The texture path (relative to the mapset).
    pub texture_path: String,
    /// The sprite anchor origin.
    pub origin: OsbOrigin,
    /// Whether the sprite composites additively.
    #[serde(default)]
    pub additive: Option<bool>,
    /// The sprite's command list.
    #[serde(default)]
    pub commands: Vec<StoryboardCommand>,
}

/// A node in a plain 2D scene tree.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2dInput {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The osu! layer this node's sprites are written to.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
    /// The node's static transform channels.
    #[serde(default)]
    pub transform: Option<Transform2dInput>,
    /// A sprite leaf; absent for a group node.
    #[serde(default)]
    pub sprite: Option<Sprite2dInput>,
    /// Child nodes.
    #[serde(default)]
    #[schema(no_recursion)]
    pub children: Vec<Node2dInput>,
    /// Whether children inherit this node's transform.
    #[serde(default)]
    pub inherits_transform: Option<bool>,
    /// Whether children inherit this node's opacity.
    #[serde(default)]
    pub inherits_opacity: Option<bool>,
    /// Whether children inherit this node's tint.
    #[serde(default)]
    pub inherits_color: Option<bool>,
}

/// A 2D camera: pan, zoom, roll and anchor channels.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dInput {
    /// Camera translation.
    #[serde(default)]
    pub position: Option<Channel2d>,
    /// Camera zoom.
    #[serde(default)]
    pub zoom: Option<Channel2d>,
    /// Camera roll in radians.
    #[serde(default)]
    pub rotation: Option<Channel2d>,
    /// Camera anchor.
    #[serde(default)]
    pub anchor: Option<Channel2d>,
}

/// A plain 2D scene: a node tree, a camera and a time range.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dInput {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The root node.
    #[serde(default)]
    pub root: Node2dInput,
    /// The camera.
    #[serde(default)]
    pub camera: Option<Camera2dInput>,
    /// The bake start time in milliseconds.
    #[serde(default)]
    pub start_time: Option<f64>,
    /// The bake end time in milliseconds.
    #[serde(default)]
    pub end_time: Option<f64>,
}

/// A `Scene2d.generate` request: a plain 2D scene.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dGenerateRequest {
    /// The 2D scene.
    pub input: Scene2dInput,
}

/// A `Scene2d.createNode` request: an empty group node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dCreateNodeRequest {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The osu! layer this node writes to.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
}

/// A `Scene2d.createSprite` request: a sprite leaf.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dCreateSpriteRequest {
    /// The texture path (relative to the mapset).
    pub texture_path: String,
    /// The sprite anchor origin.
    pub origin: OsbOrigin,
    /// Whether the sprite composites additively.
    #[serde(default)]
    pub additive: Option<bool>,
}

/// A `Scene2d.addChild` request: append a node to a scene's root.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dAddChildRequest {
    /// The scene to update.
    pub scene: Scene2dInput,
    /// The node to append.
    pub child: Node2dInput,
}

/// A `Scene2d.timeRange` request: read a scene's keyframed span.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dTimeRangeRequest {
    /// The scene to inspect.
    pub scene: Scene2dInput,
}

/// A scene's keyframed time span (`None` when the scene has no keys).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dTimeRangeResult {
    /// The earliest keyframe time.
    #[serde(default)]
    pub start: Option<f64>,
    /// The latest keyframe time.
    #[serde(default)]
    pub end: Option<f64>,
}
