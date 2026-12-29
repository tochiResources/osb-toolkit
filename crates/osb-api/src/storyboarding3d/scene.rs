#[allow(unused_imports)]
use super::*;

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
    /// Occlusion culling / hidden-surface removal options for this camera.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub occlusion: Option<OcclusionOptions>,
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
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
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
    /// Occlusion culling / hidden-surface removal options.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub occlusion: Option<OcclusionOptions>,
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
