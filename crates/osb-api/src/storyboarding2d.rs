//! Wire shapes for a plain 2D storyboard scene (`Scene2d`) and its bake.
//!
//! Mirrors the `osb-runtime` 2D scene model (`Node2d`, `Sprite2d`, `Camera2d`)
//! and the existing native `scene2d` JSON: every animated field is a keyframe
//! channel, and a node may carry a sprite leaf or children.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::{OsbEasing, OsbLayer, OsbOrigin};
use crate::math::Vector2;
use crate::model::ActiveSpan;
use crate::storyboard::{StoryboardCommand, StoryboardLayer, StoryboardSprite};
use crate::storyboarding3d::MeshFace;

/// A keyframe with a scalar, vector or color value.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ChannelKeyframe {
    /// The keyframe time in milliseconds.
    pub time: f64,
    /// The value components (`[x, y]`, `[x, y, z]`, a color, ...).
    pub value: Vec<f64>,
    /// The easing applied from this keyframe to the next.
    #[serde(default)]
    pub easing: Option<OsbEasing>,
}

/// A keyframed channel.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Channel2d {
    /// The keyframes, ordered by time.
    pub keys: Vec<ChannelKeyframe>,
}

/// A node's static transform channels.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Transform2d {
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
pub struct Sprite2d {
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
    /// The number of animation frames, when this sprite is animated.
    #[serde(default)]
    pub frames: Option<i32>,
    /// Delay between animation frames in milliseconds.
    #[serde(default)]
    pub frame_delay: Option<f64>,
    /// How the animation loops.
    #[serde(default)]
    pub loop_type: Option<crate::enums::OsbLoopType>,
}

/// A line/capsule leaf inside a 2D scene.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Line2d {
    /// The line texture path (relative to the mapset).
    pub texture_path: String,
    /// The texture anchor origin.
    pub origin: OsbOrigin,
    /// The line start point in local coordinates.
    #[serde(default)]
    pub start: Option<Channel2d>,
    /// The line end point in local coordinates.
    #[serde(default)]
    pub end: Option<Channel2d>,
    /// The line thickness in pixels.
    #[serde(default)]
    pub thickness: Option<Channel2d>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// A filled triangle leaf inside a 2D scene.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Triangle2d {
    /// The triangle texture path (relative to the mapset).
    pub texture_path: String,
    /// The texture anchor origin.
    pub origin: OsbOrigin,
    /// The three triangle points in local coordinates.
    #[serde(default)]
    pub points: Vec<Channel2d>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// An indexed mesh leaf inside a 2D scene.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Mesh2d {
    /// The default texture path (used when a face has no material).
    #[serde(default)]
    pub texture_path: String,
    /// The texture anchor origin.
    pub origin: OsbOrigin,
    /// The mesh vertices.
    #[serde(default)]
    pub vertices: Vec<Vector2>,
    /// The mesh faces.
    #[serde(default)]
    pub faces: Vec<MeshFace>,
    /// Material name -> sprite path.
    #[serde(default)]
    pub materials: std::collections::BTreeMap<String, String>,
    /// The texture size used for scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
}

/// A timeline keyframe: a time, a value vector and an optional easing id.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct TimelineKey {
    /// The key time in milliseconds.
    pub time: f64,
    /// The key value (1-4 components depending on the channel).
    #[serde(default)]
    pub value: Vec<f64>,
    /// The easing id applied from this key.
    #[serde(default)]
    pub easing: Option<u8>,
}

/// A timeline clip: a channel placed at `start` (key times are clip-relative).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct TimelineClip {
    /// The clip start time in milliseconds.
    #[serde(default)]
    pub start: f64,
    /// The clip's keys.
    #[serde(default)]
    pub keys: Vec<TimelineKey>,
}

/// A timeline: clips plus nested groups sharing the same time coordinate.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Timeline {
    /// The timeline clips.
    #[serde(default)]
    pub clips: Vec<TimelineClip>,
    /// Nested timelines.
    #[serde(default)]
    #[schema(no_recursion)]
    pub children: Vec<Timeline>,
}

/// A 2D node's per-field transform timeline.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct TransformTimeline2d {
    /// Position offset over time.
    #[serde(default)]
    pub position: Timeline,
    /// Additional scale over time.
    #[serde(default)]
    pub scale: Timeline,
    /// Additional rotation over time.
    #[serde(default)]
    pub rotation: Timeline,
    /// Opacity multiplier over time.
    #[serde(default)]
    pub opacity: Timeline,
    /// Colour multiplier over time.
    #[serde(default)]
    pub color: Timeline,
    /// Anchor offset over time.
    #[serde(default)]
    pub anchor: Timeline,
}

/// A node in a plain 2D scene tree.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node2d {
    /// The node's zero-based index among its parent's children (`0` for a root node).
    #[serde(default)]
    #[schema(read_only, required = true, default = 0)]
    pub index: usize,
    /// The id a live runtime gives an object it stores (layer objects, created
    /// values and their children). Operations on a value with an id update and
    /// read the stored object, so the value never needs refreshing. Kept
    /// serializable so stored-object requests keep addressing the runtime value.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub id: Option<u64>,
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The osu! layer this node's sprites are written to.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
    /// The node's static transform channels.
    #[serde(default)]
    pub transform: Option<Transform2d>,
    /// A sprite leaf; absent for a group node.
    #[serde(default)]
    pub sprite: Option<Sprite2d>,
    /// A line leaf; absent for other node kinds.
    #[serde(default)]
    pub line: Option<Line2d>,
    /// A triangle leaf; absent for other node kinds.
    #[serde(default)]
    pub triangle: Option<Triangle2d>,
    /// A mesh leaf; absent for other node kinds.
    #[serde(default)]
    pub mesh: Option<Mesh2d>,
    /// The node's per-field transform timeline.
    #[serde(default)]
    pub timeline: Option<TransformTimeline2d>,
    /// Child nodes.
    #[serde(default)]
    #[schema(no_recursion)]
    pub children: Vec<Node2d>,
    /// Whether children inherit this node's transform.
    #[serde(default)]
    pub inherits_transform: Option<bool>,
    /// Whether children inherit this node's opacity.
    #[serde(default)]
    pub inherits_opacity: Option<bool>,
    /// Whether children inherit this node's tint.
    #[serde(default)]
    pub inherits_color: Option<bool>,
    /// The in/out point pairs the object is active in: its sprites start and
    /// end exactly at each resolved span, one sprite per span, like an After
    /// Effects layer (commands are clipped and the state there is held).
    /// Children inherit them.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub active_spans: Vec<ActiveSpan>,
    /// Whether depth-of-field fallbacks are disabled for this node.
    #[serde(default)]
    pub dof_disabled: bool,
    /// Whether level-of-detail fallbacks are disabled for this node.
    #[serde(default)]
    pub lod_disabled: bool,
    /// The active depth-of-field level used to select fallbacks.
    #[serde(default)]
    pub dof_level: usize,
    /// The active level-of-detail level used to select fallbacks.
    #[serde(default)]
    pub lod_level: usize,
    /// The effects applied to this node and its descendants (inherited from
    /// an effect layer or configured directly).
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub effects: Vec<crate::effect::Effect>,
    /// Depth-of-field fallback textures.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub dof_sprites: Vec<crate::runtime_objects::DOFSpriteInfo>,
    /// Level-of-detail fallback textures.
    #[serde(default, skip_serializing_if = "Vec::is_empty")]
    pub lod_sprites: Vec<crate::runtime_objects::LODSpriteInfo>,
}

impl Node2d {
    /// Reassigns this node's index and recursively reindexes its children.
    pub fn reindex(&mut self, index: usize) {
        self.index = index;
        self.reindex_children();
    }

    /// Reassigns child indices from `0` without changing this node's own index.
    pub fn reindex_children(&mut self) {
        for (index, child) in self.children.iter_mut().enumerate() {
            child.reindex(index);
        }
    }
}

/// A child accepted by the 2D scene node operations (`addChild`/`addChildren`).
///
/// A generic storyboard sprite is converted into a 2D sprite node and a
/// storyboard layer/group becomes a group node containing its converted
/// sprites.
#[allow(clippy::large_enum_variant)]
#[derive(Debug, Clone, PartialEq, Serialize, ToSchema)]
#[serde(untagged)]
pub enum Node2dChild {
    /// A generic storyboard sprite, converted into a 2D sprite node.
    StoryboardSprite(StoryboardSprite),
    /// A storyboard layer or sprite group, converted into a 2D group node.
    StoryboardLayer(StoryboardLayer),
    /// An existing 2D scene node.
    Node2d(Node2d),
}

impl From<Node2d> for Node2dChild {
    fn from(node: Node2d) -> Self {
        Node2dChild::Node2d(node)
    }
}

impl From<StoryboardSprite> for Node2dChild {
    fn from(sprite: StoryboardSprite) -> Self {
        Node2dChild::StoryboardSprite(sprite)
    }
}

impl From<StoryboardLayer> for Node2dChild {
    fn from(layer: StoryboardLayer) -> Self {
        Node2dChild::StoryboardLayer(layer)
    }
}

/// A 2D camera node: pan, zoom, roll and anchor channels plus node-level
/// animation, opacity, tint, timeline and children. Cameras extend nodes so
/// they can be animated and composed like any other scene node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Camera2d {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The camera's selection index. The active camera is the active camera
    /// with the largest index (the list position is used when omitted).
    #[serde(default)]
    pub index: Option<i64>,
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
    /// Camera opacity channel (node opacities compose with camera children).
    #[serde(default)]
    pub opacity: Option<Channel2d>,
    /// Camera tint channel.
    #[serde(default)]
    pub color: Option<Channel2d>,
    /// The camera node's per-field transform timeline.
    #[serde(default)]
    pub timeline: Option<TransformTimeline2d>,
    /// Child nodes attached to the camera node.
    #[serde(default)]
    #[schema(no_recursion)]
    pub children: Vec<Node2d>,
}

impl Camera2d {
    /// Reassigns child node indices from `0`.
    pub fn reindex_nodes(&mut self) {
        for (index, child) in self.children.iter_mut().enumerate() {
            child.reindex(index);
        }
    }
}

/// A plain 2D scene: a node tree, timelines and a time range. Cameras belong to
/// worlds, never scenes.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Scene2d {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The scene's selection index. The active scene is the active scene with
    /// the largest index (the list position is used when omitted).
    #[serde(default)]
    pub index: Option<i64>,
    /// The root node.
    #[serde(default)]
    pub root: Node2d,
    /// Timelines hosted by this scene (the only valid hosts are worlds, scenes
    /// and timelines).
    #[serde(default)]
    #[schema(no_recursion)]
    pub timelines: Vec<crate::world::TimelineContext>,
    /// The bake start time in milliseconds.
    #[serde(default)]
    pub start_time: Option<f64>,
    /// The bake end time in milliseconds.
    #[serde(default)]
    pub end_time: Option<f64>,
}

impl Scene2d {
    /// Reassigns the root node to index `0` and recursively reindexes every child.
    pub fn reindex_nodes(&mut self) {
        self.root.reindex(0);
    }
}

/// A `Scene2d.generate` request: a plain 2D scene.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dGenerateRequest {
    /// The 2D scene.
    pub input: Scene2d,
}

/// A `Scene2d.createNode` request: an empty group node.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dCreateNodeRequest {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
    /// An existing storyboard layer handle to bind the node to.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub layer_handle: Option<usize>,
}

/// A `Scene2d.addChild` request: append a child node, sprite or group to a
/// scene's root.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dAddChildRequest {
    /// The scene to update.
    pub scene: Scene2d,
    /// The child node, storyboard sprite or storyboard layer/group to append.
    pub child: Node2dChild,
}

/// A `Scene2d.addChildren` request: append several children to a scene's root.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dAddChildrenRequest {
    /// The scene to update.
    pub scene: Scene2d,
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    pub children: Vec<Node2dChild>,
}

/// A `Scene2d.timeRange` request: read a scene's keyframed span.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dTimeRangeRequest {
    /// The scene to inspect.
    pub scene: Scene2d,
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
