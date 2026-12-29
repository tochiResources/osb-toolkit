#[allow(unused_imports)]
use super::*;

/// The base of every 2D scene object.
///
/// Every built-in 2D object (the [`Node2d`] transform node and the sprite,
/// line, triangle and mesh leaves) delegates its shared object behaviour to an
/// embedded [`Node2d`]. Implementors only provide their base-node accessors,
/// clone hook and leaf-specific accessors; all transform, hierarchy and range
/// forwarding lives here once instead of being repeated per leaf class.
pub trait Object2d: std::fmt::Debug + Send + Sync {
    /// The transform node this object is built on.
    fn base_node(&self) -> &Node2d;
    /// Mutable access to the transform node this object is built on.
    fn base_node_mut(&mut self) -> &mut Node2d;
    /// A boxed clone (so `Box<dyn Object2d>: Clone`).
    fn clone_box(&self) -> Box<dyn Object2d>;

    /// A label for debugging.
    fn name(&self) -> &str {
        &self.base_node().name
    }
    /// The osu! layer this object's sprites are written to, if any.
    fn layer(&self) -> Option<OsbLayer> {
        self.base_node().layer
    }
    /// The object's children.
    fn children(&self) -> &[Box<dyn Object2d>] {
        &self.base_node().children
    }
    /// Mutable access to the children.
    fn children_mut(&mut self) -> &mut Vec<Box<dyn Object2d>> {
        &mut self.base_node_mut().children
    }

    /// Adds a child object.
    fn add(&mut self, child: Box<dyn Object2d>) {
        self.children_mut().push(child);
    }

    /// Adds several child objects in one call (mirrors the reference toolkit's
    /// bulk `Add(children)` node API).
    fn add_children(&mut self, children: Vec<Box<dyn Object2d>>) {
        self.children_mut().extend(children);
    }

    /// The sprite leaf attached to this object, if any.
    fn sprite(&self) -> Option<&Sprite2d> {
        None
    }

    /// The line leaf attached to this object, if any.
    fn line(&self) -> Option<&Line2d> {
        None
    }

    /// The triangle leaf attached to this object, if any.
    fn triangle(&self) -> Option<&Triangle2d> {
        None
    }

    /// The mesh leaf attached to this object, if any.
    fn mesh(&self) -> Option<&Mesh2d> {
        None
    }

    /// This object's transform node.
    fn node(&self) -> Option<&Node2d> {
        Some(self.base_node())
    }

    /// Mutable access to this object's transform node.
    fn node_mut(&mut self) -> Option<&mut Node2d> {
        Some(self.base_node_mut())
    }

    // -- transform contributions delegated to the base node -----------------

    /// The sampled translation in storyboard pixels.
    fn position_at(&self, time: f64) -> Vec2 {
        self.base_node()
            .position
            .vec2_at(time)
            .unwrap_or(Vec2::ZERO)
    }
    /// The sampled per-axis scale.
    fn scale_at(&self, time: f64) -> Vec2 {
        self.base_node().scale.vec2_at(time).unwrap_or(Vec2::ONE)
    }
    /// The sampled rotation in radians.
    fn rotation_at(&self, time: f64) -> f64 {
        self.base_node().rotation.scalar_at(time).unwrap_or(0.0)
    }
    /// The sampled opacity in `0..=1`.
    fn opacity_at(&self, time: f64) -> f64 {
        let node = self.base_node();
        let opacity = node.opacity.scalar_at(time).unwrap_or(1.0);
        match &node.timeline {
            Some(timeline) => opacity * timeline.opacity_at(time),
            None => opacity,
        }
    }
    /// The sampled tint.
    fn color_at(&self, time: f64) -> Color4 {
        let node = self.base_node();
        let color = node.color.color_at(time).unwrap_or(Color4::WHITE);
        match &node.timeline {
            Some(timeline) => multiply_color(color, timeline.color_at(time)),
            None => color,
        }
    }
    /// The sampled rotation/scale pivot, in local pixels.
    fn anchor_at(&self, time: f64) -> Vec2 {
        self.base_node().anchor.vec2_at(time).unwrap_or(Vec2::ZERO)
    }
    /// Whether children inherit this object's transform.
    fn inherits_transform(&self) -> bool {
        self.base_node().inherits_transform
    }
    /// Whether children inherit this object's opacity.
    fn inherits_opacity(&self) -> bool {
        self.base_node().inherits_opacity
    }
    /// Whether children inherit this object's tint.
    fn inherits_color(&self) -> bool {
        self.base_node().inherits_color
    }

    /// The object's occupied `[start, end]` range (its transform, sprite and
    /// descendants), or `None` when empty.
    fn time_range(&self) -> Option<(f64, f64)> {
        let mut range = self.transform_range();
        if let Some(sprite) = self.sprite() {
            if let Some((start, end)) = sprite.transform_range() {
                range = Some(match range {
                    Some((lo, hi)) => (lo.min(start), hi.max(end)),
                    None => (start, end),
                });
            }
        }
        for child in self.children() {
            if let Some((start, end)) = child.time_range() {
                range = Some(match range {
                    Some((lo, hi)) => (lo.min(start), hi.max(end)),
                    None => (start, end),
                });
            }
        }
        range
    }

    /// Leaf-specific channel range (beyond the base node transform).
    fn leaf_time_range(&self) -> Option<(f64, f64)> {
        None
    }

    /// This object's own transform range (without children).
    fn transform_range(&self) -> Option<(f64, f64)> {
        merge_range(self.base_node().own_time_range(), self.leaf_time_range())
    }
}

pub(super) fn merge_range(a: Option<(f64, f64)>, b: Option<(f64, f64)>) -> Option<(f64, f64)> {
    match (a, b) {
        (Some((a0, a1)), Some((b0, b1))) => Some((a0.min(b0), a1.max(b1))),
        (Some(range), None) | (None, Some(range)) => Some(range),
        (None, None) => None,
    }
}

impl Clone for Box<dyn Object2d> {
    fn clone(&self) -> Self {
        self.clone_box()
    }
}
