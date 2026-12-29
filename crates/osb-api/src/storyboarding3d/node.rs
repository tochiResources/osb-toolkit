#[allow(unused_imports)]
use super::*;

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
    /// read the stored object, so the value never needs refreshing. Kept
    /// serializable so stored-object requests keep addressing the runtime value.
    #[serde(default, skip_serializing_if = "Option::is_none")]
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
