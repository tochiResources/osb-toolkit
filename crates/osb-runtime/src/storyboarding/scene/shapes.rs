#[allow(unused_imports)]
use super::*;

/// A sprite leaf: a [`Node2d`] with a texture path, origin and additive flag.
#[derive(Debug, Clone)]
pub struct Sprite2d {
    /// The sprite's transform node.
    pub node: Node2d,
    /// The sprite texture path (relative to the mapset).
    pub texture_path: String,
    /// The sprite anchor origin.
    pub origin: OsbOrigin,
    /// Whether the sprite starts additive.
    pub additive: bool,
    /// Extra non-transform commands appended verbatim to the resolved output.
    pub commands: Vec<KindedCommand>,
}

impl Sprite2d {
    /// A sprite at the identity transform.
    pub fn new(texture_path: impl Into<String>, origin: OsbOrigin) -> Self {
        Sprite2d {
            node: Node2d::default(),
            texture_path: texture_path.into(),
            origin,
            additive: false,
            commands: Vec::new(),
        }
    }
}

impl Object2d for Sprite2d {
    fn base_node(&self) -> &Node2d {
        &self.node
    }
    fn base_node_mut(&mut self) -> &mut Node2d {
        &mut self.node
    }
    fn clone_box(&self) -> Box<dyn Object2d> {
        Box::new(self.clone())
    }
    fn sprite(&self) -> Option<&Sprite2d> {
        Some(self)
    }
}

/// A line/capsule leaf: a [`Node2d`] plus animated start/end/thickness.
#[derive(Debug, Clone)]
pub struct Line2d {
    /// The line's transform node.
    pub node: Node2d,
    /// The line texture path (relative to the mapset).
    pub texture_path: String,
    /// The texture anchor origin.
    pub origin: OsbOrigin,
    /// The line start point in local coordinates.
    pub start: Channel,
    /// The line end point in local coordinates.
    pub end: Channel,
    /// The line thickness in pixels.
    pub thickness: Channel,
    /// The texture size the line's length/thickness scale against.
    pub bitmap_size: Vec2,
}

impl Line2d {
    /// A line from `(0, 0)` to `(1, 0)` with unit thickness.
    pub fn new(texture_path: impl Into<String>, origin: OsbOrigin) -> Self {
        Line2d {
            node: Node2d::default(),
            texture_path: texture_path.into(),
            origin,
            start: constant_vec2(Vec2::ZERO),
            end: constant_vec2(Vec2::new(1.0, 0.0)),
            thickness: constant_scalar(1.0),
            bitmap_size: Vec2::new(1.0, 1.0),
        }
    }
}

impl Object2d for Line2d {
    fn base_node(&self) -> &Node2d {
        &self.node
    }
    fn base_node_mut(&mut self) -> &mut Node2d {
        &mut self.node
    }
    fn clone_box(&self) -> Box<dyn Object2d> {
        Box::new(self.clone())
    }
    fn line(&self) -> Option<&Line2d> {
        Some(self)
    }
    fn leaf_time_range(&self) -> Option<(f64, f64)> {
        let mut range = None;
        for channel in [&self.start, &self.end, &self.thickness] {
            if let Some((start, end)) = channel.time_range() {
                range = merge_range(range, Some((start, end)));
            }
        }
        range
    }
}

/// A filled triangle leaf: a [`Node2d`] plus three animated points.
#[derive(Debug, Clone)]
pub struct Triangle2d {
    /// The triangle's transform node.
    pub node: Node2d,
    /// The triangle texture path (relative to the mapset).
    pub texture_path: String,
    /// The texture anchor origin.
    pub origin: OsbOrigin,
    /// The three triangle points in local coordinates.
    pub points: [Channel; 3],
    /// The texture size the triangle scales against.
    pub bitmap_size: Vec2,
}

impl Triangle2d {
    /// A triangle covering the local unit square.
    pub fn new(texture_path: impl Into<String>, origin: OsbOrigin) -> Self {
        Triangle2d {
            node: Node2d::default(),
            texture_path: texture_path.into(),
            origin,
            points: [
                constant_vec2(Vec2::ZERO),
                constant_vec2(Vec2::new(1.0, 0.0)),
                constant_vec2(Vec2::new(0.0, 1.0)),
            ],
            bitmap_size: Vec2::new(1.0, 1.0),
        }
    }
}

impl Object2d for Triangle2d {
    fn base_node(&self) -> &Node2d {
        &self.node
    }
    fn base_node_mut(&mut self) -> &mut Node2d {
        &mut self.node
    }
    fn clone_box(&self) -> Box<dyn Object2d> {
        Box::new(self.clone())
    }
    fn triangle(&self) -> Option<&Triangle2d> {
        Some(self)
    }
    fn leaf_time_range(&self) -> Option<(f64, f64)> {
        let mut range = None;
        for channel in &self.points {
            if let Some((start, end)) = channel.time_range() {
                range = merge_range(range, Some((start, end)));
            }
        }
        range
    }
}

/// One face in a 2D mesh: three or four vertex indices plus an optional material.
#[derive(Debug, Clone, Default)]
pub struct MeshFace2d {
    /// The triangle/quad vertex indices.
    pub indices: Vec<u32>,
    /// The material name, resolved via [`Mesh2d::materials`].
    pub material: Option<String>,
}

/// An indexed 2D mesh leaf. Each face projects to one or two filled sprites.
#[derive(Debug, Clone)]
pub struct Mesh2d {
    /// The mesh's transform node.
    pub node: Node2d,
    /// The default texture path (used when a face has no material).
    pub texture_path: String,
    /// The texture anchor origin.
    pub origin: OsbOrigin,
    /// The mesh vertices.
    pub vertices: Vec<Vec2>,
    /// The mesh faces.
    pub faces: Vec<MeshFace2d>,
    /// The texture size the faces scale against.
    pub bitmap_size: Vec2,
    /// Material name -> sprite path.
    pub materials: BTreeMap<String, String>,
}

impl Mesh2d {
    /// An empty mesh.
    pub fn new() -> Self {
        Mesh2d {
            node: Node2d::default(),
            texture_path: String::new(),
            origin: OsbOrigin::TopLeft,
            vertices: Vec::new(),
            faces: Vec::new(),
            bitmap_size: Vec2::new(1.0, 1.0),
            materials: BTreeMap::new(),
        }
    }
}

impl Default for Mesh2d {
    fn default() -> Self {
        Mesh2d::new()
    }
}

impl Object2d for Mesh2d {
    fn base_node(&self) -> &Node2d {
        &self.node
    }
    fn base_node_mut(&mut self) -> &mut Node2d {
        &mut self.node
    }
    fn clone_box(&self) -> Box<dyn Object2d> {
        Box::new(self.clone())
    }
    fn mesh(&self) -> Option<&Mesh2d> {
        Some(self)
    }
}

// Leaves expose their embedded base node transparently, so `node.field` and
// node methods are available directly on `Sprite2d`, `Line2d`, `Triangle2d`
// and `Mesh2d` like inherited members.
macro_rules! deref_to_node2d {
    ($($ty:ident),+ $(,)?) => {
        $(
            impl std::ops::Deref for $ty {
                type Target = Node2d;
                fn deref(&self) -> &Self::Target {
                    &self.node
                }
            }
            impl std::ops::DerefMut for $ty {
                fn deref_mut(&mut self) -> &mut Self::Target {
                    &mut self.node
                }
            }
        )+
    };
}

deref_to_node2d!(Sprite2d, Line2d, Triangle2d, Mesh2d);

pub(super) fn child_flatten(object: &mut dyn Object2d, axis: Option<Axis>, mode: FlattenMode) {
    if let Some(node) = object.node_mut() {
        node.flatten(axis, mode);
    }
}

pub(super) fn child_ease(object: &mut dyn Object2d, easing: OsbEasing, samples: usize) {
    if let Some(node) = object.node_mut() {
        node.ease(easing, samples);
    }
}

pub(super) fn child_shift(object: &mut dyn Object2d, delta: f64) {
    if let Some(node) = object.node_mut() {
        node.shift(delta);
    }
}

pub(super) fn child_scale_time(object: &mut dyn Object2d, factor: f64, anchor: f64) {
    if let Some(node) = object.node_mut() {
        node.scale_time(factor, anchor);
    }
}

pub(super) fn child_reverse(object: &mut dyn Object2d, start: f64, end: f64) {
    if let Some(node) = object.node_mut() {
        node.reverse(start, end);
    }
}
