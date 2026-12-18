//! Wire shapes for the 3D storyboard scene (`Scene3d`) and the 3D -> 2D bake,
//! mirroring `osb-runtime`'s `storyboarding3d::{input,scene,optimize}`.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::OsbLayer;
use crate::math::{Color4, Vector2, Vector3};
use crate::object3d::LegacyAxis;
use crate::storyboard::{StoryboardLayer, StoryboardSprite};
use crate::storyboarding2d::{Scene2d, Timeline};

/// A keyframed RGBA colour.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Keyframe4 {
    /// The keyframe time in milliseconds.
    pub time: f64,
    /// The value `[r, g, b, a]`.
    pub value: [f64; 4],
}

/// The kind of object in a plain 3D scene tree.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum Node3dKind {
    /// A transform-only group node.
    Group,
    /// A textured sprite leaf.
    Sprite,
    /// A line/capsule.
    Line,
    /// An extended line with separate start/end thickness and optional edge/cap sprites.
    LineEx,
    /// A filled triangle.
    Triangle,
    /// An indexed mesh.
    Mesh,
}

/// How a 3D node's children are sorted during traversal.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub enum SorterType {
    /// Keep insertion order.
    #[default]
    Default,
    /// Sort by descending `sortIndex`.
    ByIndex,
    /// Sort by ascending `sortIndex`.
    ByIndexReversed,
    /// Draw 2D children before 3D children.
    First2dThen3d,
    /// Draw 3D children before 2D children.
    First3dThen2d,
}

/// Which projection a 3D camera uses.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum Camera3dKind {
    /// A perspective projection.
    Perspective,
    /// An orthographic/axonometric projection.
    Orthographic,
}

/// One face in a plain mesh input.
#[derive(Debug, Clone, Default, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct MeshFace {
    /// The triangle/quad vertex indices.
    #[serde(default)]
    pub indices: Vec<u32>,
    /// The material name (mapped by the node's `materials`).
    #[serde(default)]
    pub material: Option<String>,
}

/// A keyframed scalar.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Keyframe1 {
    /// The keyframe time in milliseconds.
    pub time: f64,
    /// The scalar keyframe value.
    pub value: f64,
}

/// A keyframed 2D value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Keyframe2 {
    /// The keyframe time in milliseconds.
    pub time: f64,
    /// The value `[x, y]`.
    pub value: [f64; 2],
}

/// A keyframed 3D value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Keyframe3 {
    /// The keyframe time in milliseconds.
    pub time: f64,
    /// The value `[x, y, z]`.
    pub value: [f64; 3],
}

/// A 3D node's per-field transform timeline.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct TransformTimeline3d {
    /// Position offset over time.
    #[serde(default)]
    pub position: Timeline,
    /// Additional scale over time.
    #[serde(default)]
    pub scale: Timeline,
    /// Additional rotation over time.
    #[serde(default)]
    pub rotation: Timeline,
    /// Additional per-axis X rotation over time (overrides `rotation.x`).
    #[serde(default)]
    pub rotation_x: Timeline,
    /// Additional per-axis Y rotation over time (overrides `rotation.y`).
    #[serde(default)]
    pub rotation_y: Timeline,
    /// Additional per-axis Z rotation over time (overrides `rotation.z`).
    #[serde(default)]
    pub rotation_z: Timeline,
    /// Additional quaternion rotation over time (4 components `[x, y, z, w]`).
    #[serde(default)]
    pub orientation: Timeline,
    /// Pivot offset over time.
    #[serde(default)]
    pub pivot: Timeline,
    /// Depth offset over time.
    #[serde(default)]
    pub z_depth: Timeline,
    /// Colour multiplier over time.
    #[serde(default)]
    pub color: Timeline,
    /// Opacity multiplier over time.
    #[serde(default)]
    pub opacity: Timeline,
}

/// An object node in a plain 3D scene tree.
///
/// A sprite-only node (`sprite` plus optional sprite fields) remains the
/// compatibility shape. Set `kind` or the corresponding primitive fields to
/// build a group, line, triangle or mesh.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Node3d {
    /// The node's zero-based index among its parent's children (`0` for a root node).
    #[serde(default)]
    #[schema(read_only, required = true, default = 0)]
    pub index: usize,
    /// The id a live runtime gives an object it stores (layer objects, created
    /// values and their children). Operations on a value with an id update and
    /// read the stored object, so the value never needs refreshing.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    #[schema(read_only)]
    pub id: Option<u64>,
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The osu! layer this object's sprites are written to.
    #[serde(default)]
    pub layer: Option<OsbLayer>,
    /// The object kind; omitted inputs are inferred from their fields.
    #[serde(default)]
    pub kind: Option<Node3dKind>,
    /// The sprite texture path (required for a sprite, optional otherwise).
    #[serde(default)]
    pub sprite: String,
    /// The sprite anchor origin id (`0..8`).
    #[serde(default)]
    pub origin: Option<u8>,
    /// Whether the sprite composites additively.
    #[serde(default)]
    pub additive: Option<bool>,
    /// World position keyframes.
    #[serde(default)]
    pub position: Vec<Keyframe3>,
    /// World scale keyframes.
    #[serde(default)]
    pub scale: Vec<Keyframe3>,
    /// Euler rotation keyframes in radians.
    #[serde(default)]
    pub rotation: Vec<Keyframe3>,
    /// Independent X-axis rotation keyframes in radians (overrides `rotation.x`).
    #[serde(default)]
    pub rotation_x: Vec<Keyframe1>,
    /// Independent Y-axis rotation keyframes in radians (overrides `rotation.y`).
    #[serde(default)]
    pub rotation_y: Vec<Keyframe1>,
    /// Independent Z-axis rotation keyframes in radians (overrides `rotation.z`).
    #[serde(default)]
    pub rotation_z: Vec<Keyframe1>,
    /// Quaternion rotation keyframes `[x, y, z, w]` (replaces Euler rotation when non-empty).
    #[serde(default)]
    pub orientation: Vec<Keyframe4>,
    /// The local pivot rotation/scale act about.
    #[serde(default)]
    pub pivot: Vec<Keyframe3>,
    /// Per-sprite scale keyframes.
    #[serde(default)]
    pub sprite_scale: Vec<Keyframe2>,
    /// Per-sprite rotation keyframes (radians).
    #[serde(default)]
    pub sprite_rotation: Vec<Keyframe1>,
    /// The legacy orientation axis (`fixed`, `unitX`, `unitY`).
    #[serde(default)]
    pub rotation_mode: Option<LegacyAxis>,
    /// Animation frame paths (empty = a still sprite).
    #[serde(default)]
    pub frames: Vec<String>,
    /// Delay between animation frames, in milliseconds.
    #[serde(default)]
    pub frame_delay: Option<f64>,
    /// Painter's-algorithm depth keyframes.
    #[serde(default)]
    pub z_depth: Vec<Keyframe1>,
    /// Tint colour keyframes.
    #[serde(default)]
    pub color: Vec<Keyframe4>,
    /// Opacity keyframes.
    #[serde(default)]
    pub opacity: Vec<Keyframe1>,
    /// Whether the node inherits its parent's tint.
    #[serde(default)]
    pub inherits_color: Option<bool>,
    /// Whether the node inherits its parent's opacity.
    #[serde(default)]
    pub inherits_opacity: Option<bool>,
    /// Whether the node inherits its parent's rotation.
    #[serde(default)]
    pub inherits_rotation: Option<bool>,
    /// Whether the node inherits its parent's depth.
    #[serde(default)]
    pub inherits_z_depth: Option<bool>,
    /// Whether distance fade applies to the node's sprite leaves.
    #[serde(default)]
    pub use_distance_fade: Option<bool>,
    /// The child ordering strategy used during traversal.
    #[serde(default)]
    pub sorter: Option<SorterType>,
    /// The node's sort key used by index sorters.
    #[serde(default)]
    pub sort_index: Option<f64>,
    /// Whether this object draws below its parent sprite.
    #[serde(default)]
    pub draw_below_parent: Option<bool>,
    /// The in point (ms): the object's sprites start exactly there, like an After
    /// Effects layer (commands are clipped and the state there is held).
    /// Children inherit it.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub in_point: Option<f64>,
    /// The out point (ms): the object's sprites end exactly there.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub out_point: Option<f64>,
    /// Whether this object's children inherit its osu! layer.
    #[serde(default)]
    pub children_inherit_layer: Option<bool>,
    /// Whether this object belongs to a composition group.
    #[serde(default)]
    pub within_composition: Option<bool>,
    /// Whether this node is a scene root (not itself drawn).
    #[serde(default)]
    pub is_scene: Option<bool>,
    /// Whether this node is a camera (not itself drawn).
    #[serde(default)]
    pub is_camera: Option<bool>,
    /// Whether this node carries 3D content.
    #[serde(default)]
    pub has_3d: Option<bool>,
    /// Whether this node was authored as 3D (used by sorter strategies).
    #[serde(default)]
    pub was_3d: Option<bool>,
    /// The line start point.
    #[serde(default)]
    pub start: Vec<Keyframe3>,
    /// The line end point.
    #[serde(default)]
    pub end: Vec<Keyframe3>,
    /// The line thickness.
    #[serde(default)]
    pub thickness: Vec<Keyframe1>,
    /// Line3dEx thickness multiplier near the start.
    #[serde(default)]
    pub start_thickness: Vec<Keyframe1>,
    /// Line3dEx thickness multiplier near the end.
    #[serde(default)]
    pub end_thickness: Vec<Keyframe1>,
    /// Optional Line3dEx edge sprite path.
    #[serde(default)]
    pub edge_sprite: Option<String>,
    /// Optional Line3dEx cap sprite path.
    #[serde(default)]
    pub cap_sprite: Option<String>,
    /// Whether Line3dEx caps rotate with the line direction.
    #[serde(default)]
    pub oriented_caps: Option<bool>,
    /// Minimum visible edge height for Line3dEx.
    #[serde(default)]
    pub edge_overlap: Option<f64>,
    /// Cap overlap distance for Line3dEx.
    #[serde(default)]
    pub cap_overlap: Option<f64>,
    /// Whether the Line3dEx start cap is enabled.
    #[serde(default)]
    pub enable_start_cap: Option<bool>,
    /// Whether the Line3dEx end cap is enabled.
    #[serde(default)]
    pub enable_end_cap: Option<bool>,
    /// The triangle points `[p0, p1, p2]`.
    #[serde(default)]
    pub points: Vec<Vec<Keyframe3>>,
    /// Mesh vertices.
    #[serde(default)]
    pub vertices: Vec<Vector3>,
    /// Mesh faces.
    #[serde(default)]
    pub faces: Vec<MeshFace>,
    /// Material name -> sprite path.
    #[serde(default)]
    pub materials: std::collections::BTreeMap<String, String>,
    /// The sprite bitmap size used for primitive scale conversion.
    #[serde(default)]
    pub bitmap_size: Option<[f64; 2]>,
    /// The node's per-field transform timeline.
    #[serde(default)]
    pub timeline: Option<TransformTimeline3d>,
    /// Child nodes.
    #[serde(default)]
    #[schema(no_recursion)]
    pub children: Vec<Node3d>,

    /// A 2D scene drawn in this node's local space.
    #[serde(default)]
    #[schema(no_recursion)]
    pub scene2d: Option<Box<Scene2d>>,
}

impl Node3d {
    /// Reassigns this node's index and recursively reindexes its descendants.
    pub fn reindex(&mut self, index: usize) {
        self.index = index;
        self.reindex_children();
    }

    /// Reassigns child node indices from `0` without changing this node's own index.
    pub fn reindex_children(&mut self) {
        for (index, child) in self.children.iter_mut().enumerate() {
            child.reindex(index);
        }
        if let Some(scene2d) = self.scene2d.as_mut() {
            scene2d.reindex_nodes();
        }
    }
}

/// A child accepted by the 3D scene node operations (`addChild`/`addChildren`).
///
/// A generic storyboard sprite is converted into a 3D sprite node and a
/// storyboard layer/group becomes a group node containing its converted
/// sprites.
#[allow(clippy::large_enum_variant)]
#[derive(Debug, Clone, PartialEq, Serialize, ToSchema)]
#[serde(untagged)]
pub enum Node3dChild {
    /// A generic storyboard sprite, converted into a 3D sprite node.
    StoryboardSprite(StoryboardSprite),
    /// A storyboard layer or sprite group, converted into a 3D group node.
    StoryboardLayer(StoryboardLayer),
    /// An existing 3D scene node.
    Node3d(Node3d),
}

impl From<Node3d> for Node3dChild {
    fn from(node: Node3d) -> Self {
        Node3dChild::Node3d(node)
    }
}

impl From<StoryboardSprite> for Node3dChild {
    fn from(sprite: StoryboardSprite) -> Self {
        Node3dChild::StoryboardSprite(sprite)
    }
}

impl From<StoryboardLayer> for Node3dChild {
    fn from(layer: StoryboardLayer) -> Self {
        Node3dChild::StoryboardLayer(layer)
    }
}

/// A keyframed 3D camera node (perspective or orthographic). Cameras extend
/// nodes so they can carry a transform timeline, opacities and child nodes.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Camera3d {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The camera's selection index. The active camera is the active camera
    /// with the largest index (the list position is used when omitted).
    #[serde(default)]
    pub index: Option<i64>,
    /// The projection kind (default perspective).
    #[serde(default)]
    pub kind: Option<Camera3dKind>,
    /// Camera position keyframes.
    #[serde(default)]
    pub position: Vec<Keyframe3>,
    /// Camera target keyframes.
    #[serde(default)]
    pub target: Vec<Keyframe3>,
    /// Camera up-vector keyframes.
    #[serde(default)]
    pub up: Vec<Keyframe3>,
    /// Vertical FOV keyframes (degrees).
    #[serde(default)]
    pub vertical_fov: Vec<Keyframe1>,
    /// Horizontal FOV keyframes (degrees).
    #[serde(default)]
    pub horizontal_fov: Vec<Keyframe1>,
    /// Near-clip keyframes.
    #[serde(default)]
    pub near_clip: Vec<Keyframe1>,
    /// Near-fade keyframes.
    #[serde(default)]
    pub near_fade: Vec<Keyframe1>,
    /// Far-fade keyframes.
    #[serde(default)]
    pub far_fade: Vec<Keyframe1>,
    /// Far-clip keyframes.
    #[serde(default)]
    pub far_clip: Vec<Keyframe1>,
    /// Orthographic view-height keyframes in world units.
    #[serde(default)]
    pub view_height: Vec<Keyframe1>,
    /// Camera roll keyframes (radians).
    #[serde(default)]
    pub roll: Vec<Keyframe1>,
    /// Depth-of-field focus keyframes.
    #[serde(default)]
    pub dof_focus: Vec<Keyframe1>,
    /// Depth-of-field range keyframes.
    #[serde(default)]
    pub dof_range: Vec<Keyframe1>,
    /// Depth-of-field max-blur keyframes.
    #[serde(default)]
    pub dof_max_blur: Vec<Keyframe1>,
    /// The output resolution `[width, height]`.
    #[serde(default)]
    pub resolution: Option<[f64; 2]>,
    /// Node-local scale keyframes (applied to the camera node transform).
    #[serde(default)]
    pub scale: Vec<Keyframe3>,
    /// Node-local depth offset keyframes.
    #[serde(default)]
    pub z_depth: Vec<Keyframe1>,
    /// Node-local colour keyframes.
    #[serde(default)]
    pub color: Vec<Keyframe4>,
    /// Node-local opacity keyframes.
    #[serde(default)]
    pub opacity: Vec<Keyframe1>,
    /// The camera node's per-field transform timeline.
    #[serde(default)]
    pub timeline: Option<TransformTimeline3d>,
    /// Child nodes attached to the camera node.
    #[serde(default)]
    #[schema(no_recursion)]
    pub children: Vec<Node3d>,
}

impl Camera3d {
    /// Reassigns child node indices from `0`.
    pub fn reindex_nodes(&mut self) {
        for (index, child) in self.children.iter_mut().enumerate() {
            child.reindex(index);
        }
    }
}

/// Bake options.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct BakeOptions {
    /// Bake start time.
    #[serde(default)]
    pub start_time: Option<f64>,
    /// Bake end time.
    #[serde(default)]
    pub end_time: Option<f64>,
    /// Fixed time step (when adaptive sampling is off).
    #[serde(default)]
    pub time_step: Option<f64>,
    /// 2D simplification tolerance.
    #[serde(default)]
    pub tolerance_2d: Option<f64>,
    /// 1D simplification tolerance.
    #[serde(default)]
    pub tolerance_1d: Option<f64>,
    /// Decimal places in the output.
    #[serde(default)]
    pub decimals: Option<u32>,
    /// Bake with multiple threads.
    #[serde(default)]
    pub multithreaded: Option<bool>,
    /// Use adaptive time sampling (default).
    #[serde(default)]
    pub adaptive_sampling: Option<bool>,
    /// Adaptive-sampling pixel tolerance.
    #[serde(default)]
    pub adaptive_tolerance_px: Option<f64>,
    /// Sort sprites by depth.
    #[serde(default)]
    pub depth_sort: Option<bool>,
    /// Number of depth buckets.
    #[serde(default)]
    pub depth_buckets: Option<u8>,
}

/// A plain 3D scene: nodes, timelines and bake options. Cameras and their clip
/// planes belong to worlds, never scenes.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct Scene3d {
    /// A label for debugging.
    #[serde(default)]
    pub name: Option<String>,
    /// The scene's selection index. The active scene is the active scene with
    /// the largest index (the list position is used when omitted).
    #[serde(default)]
    pub index: Option<i64>,
    /// The root nodes.
    pub nodes: Vec<Node3d>,
    /// Timelines hosted by this scene.
    #[serde(default)]
    #[schema(no_recursion)]
    pub timelines: Vec<crate::world::TimelineContext>,
    /// The bake options.
    #[serde(default)]
    pub options: BakeOptions,
}

impl Scene3d {
    /// Reassigns top-level node indices from `0` and recursively reindexes children.
    pub fn reindex_nodes(&mut self) {
        for (index, node) in self.nodes.iter_mut().enumerate() {
            node.reindex(index);
        }
    }
}

/// A `Scene3d.addChild` request: append a child node, sprite or group to a
/// scene's root list.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dAddChildRequest {
    /// The scene to update.
    pub scene: Scene3d,
    /// The child node, storyboard sprite or storyboard layer/group to append.
    pub child: Node3dChild,
}

/// A `Scene3d.addChildren` request: append several children to a scene's root list.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dAddChildrenRequest {
    /// The scene to update.
    pub scene: Scene3d,
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    pub children: Vec<Node3dChild>,
}

/// A `Scene3d.timeRange` request: read a scene's keyframed span.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dTimeRangeRequest {
    /// The scene to inspect.
    pub scene: Scene3d,
}

/// A scene's keyframed time span (`None` when the scene has no keys).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dTimeRangeResult {
    /// The earliest keyframe time.
    #[serde(default)]
    pub start: Option<f64>,
    /// The latest keyframe time.
    #[serde(default)]
    pub end: Option<f64>,
}

/// The kind of a baked 2D command.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub enum CommandKind {
    /// A move.
    Move,
    /// A per-axis scale.
    ScaleVec,
    /// A rotation.
    Rotate,
    /// A fade.
    Fade,
    /// A color.
    Color,
    /// An additive-blend toggle.
    Additive,
    /// A horizontal flip (`P,H`).
    FlipH,
}

/// A baked command's endpoint value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(tag = "kind", content = "value", rename_all = "camelCase")]
pub enum BakedValue {
    /// A scalar value.
    Scalar(f64),
    /// A 2D value.
    Vector2(Vector2),
    /// A color.
    Color(Color4),
}

/// A linear command span produced by the bake.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct BakedCommand {
    /// The command kind.
    pub kind: CommandKind,
    /// The span start time.
    pub start_time: f64,
    /// The span end time.
    pub end_time: f64,
    /// The value at the span start time.
    pub start: BakedValue,
    /// The value at the span end time.
    pub end: BakedValue,
}

/// A baked sprite: a texture plus its `.osb`-compatible command spans.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct BakedSprite {
    /// The sprite texture path.
    pub sprite_path: String,
    /// The sprite anchor origin id (`0..8`).
    pub origin: u8,
    /// Whether the sprite is additive.
    pub additive: bool,
    /// The sprite's depth.
    pub depth: f64,
    /// The sprite's painter's-algorithm depth.
    pub z_depth: f64,
    /// The osu! layer bucket (`0..4`).
    pub layer: u8,
    /// The command spans.
    pub commands: Vec<BakedCommand>,
}

/// A baked storyboard: the 2D result of a 3D bake.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct BakedStoryboard {
    /// The baked sprites.
    pub sprites: Vec<BakedSprite>,
}
