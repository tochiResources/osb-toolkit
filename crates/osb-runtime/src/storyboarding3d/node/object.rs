#[allow(unused_imports)]
use super::*;

/// The base of every 3D scene object.
///
/// Every built-in 3D object (the [`Node3d`] transform node and the sprite,
/// line, extended-line, triangle and mesh leaves) delegates its shared object
/// behaviour to an embedded [`Node3d`]. Implementors only provide their
/// base-node accessors, clone hook and leaf projection hooks; all transform,
/// inheritance, sorting and hierarchy forwarding lives here once instead of
/// being repeated per leaf class.
pub trait Object3d: std::fmt::Debug + Send + Sync {
    /// The transform node this object is built on.
    fn base_node(&self) -> &Node3d;
    /// Mutable access to the transform node this object is built on.
    fn base_node_mut(&mut self) -> &mut Node3d;
    /// A boxed clone (so `Box<dyn Object3d>: Clone`).
    fn clone_box(&self) -> Box<dyn Object3d>;

    /// A label for debugging.
    fn name(&self) -> &str {
        &self.base_node().name
    }
    /// The osu! layer this object's sprites are written to, if any.
    fn layer(&self) -> Option<OsbLayer> {
        self.base_node().layer
    }
    /// The object's children.
    fn children(&self) -> &[Box<dyn Object3d>] {
        &self.base_node().children
    }
    /// Mutable access to the children.
    fn children_mut(&mut self) -> &mut Vec<Box<dyn Object3d>> {
        &mut self.base_node_mut().children
    }

    /// Adds a child object.
    fn add(&mut self, child: Box<dyn Object3d>) {
        self.children_mut().push(child);
    }

    /// Adds several child objects in one call (mirrors the reference toolkit's
    /// bulk `Add(children)` node API).
    fn add_children(&mut self, children: Vec<Box<dyn Object3d>>) {
        self.children_mut().extend(children);
    }

    // -- transform contributions delegated to the base node -----------------

    /// This object's local transform at `time`.
    fn local_transform_at(&self, time: f64) -> Matrix4 {
        self.base_node().transform_at(time)
    }
    /// This object's local tint at `time`.
    fn color_at(&self, time: f64) -> Color4 {
        self.base_node().color_with_timeline(time)
    }
    /// This object's local opacity at `time`.
    fn opacity_at(&self, time: f64) -> f64 {
        self.base_node().opacity_with_timeline(time)
    }
    /// This object's local Euler rotation at `time` (radians).
    fn rotation_at(&self, time: f64) -> Vec3 {
        self.base_node().euler_rotation_at(time)
    }
    /// This object's local painter's-algorithm depth offset at `time`.
    fn z_depth_at(&self, time: f64) -> f64 {
        self.base_node().z_depth_with_timeline(time)
    }
    /// Whether children inherit this object's color.
    fn inherits_color(&self) -> bool {
        self.base_node().inherits_color
    }
    /// Whether children inherit this object's opacity.
    fn inherits_opacity(&self) -> bool {
        self.base_node().inherits_opacity
    }
    /// Whether children add this object's Euler rotation.
    fn inherits_rotation(&self) -> bool {
        self.base_node().inherits_rotation
    }
    /// Whether children add this object's `z_depth`.
    fn inherits_z_depth(&self) -> bool {
        self.base_node().inherits_z_depth
    }

    /// The child sorting strategy for this object.
    fn sorter_type(&self) -> SorterType {
        self.base_node().sorter_type
    }

    /// This object's sort key.
    fn sort_index(&self) -> f64 {
        self.base_node().sort_index
    }

    /// Whether this object draws below its parent's sprite.
    fn draws_below_parent(&self) -> bool {
        self.base_node().draw_below_parent
    }

    /// Whether this object was 3D (used by sorter strategies).
    fn was_3d(&self) -> bool {
        self.base_node().was_3d
    }

    /// Whether this object's children inherit its osu! layer.
    fn children_inherit_layer(&self) -> bool {
        self.base_node().children_inherit_layer
    }

    /// Whether this object is part of a composition group.
    fn within_composition(&self) -> bool {
        self.base_node().within_composition
    }

    /// Whether this object is a scene root (not itself drawn).
    fn is_scene(&self) -> bool {
        self.base_node().is_scene
    }

    /// Whether this object is a camera (not itself drawn).
    fn is_camera(&self) -> bool {
        self.base_node().is_camera
    }

    /// Whether this object carries 3D content.
    fn has_3d(&self) -> bool {
        self.base_node().has_3d
    }

    /// A 2D subtree drawn in this object's local space, if any (3D is the superset).
    fn scene2d(&self) -> Option<&Node2d> {
        self.base_node().scene2d.as_deref()
    }

    /// Mutable access to the 2D subtree slot.
    fn scene2d_mut(&mut self) -> Option<&mut Option<Box<Node2d>>> {
        Some(&mut self.base_node_mut().scene2d)
    }

    /// Appends this object's projected sprite leaves at `time`. The order and
    /// count must match [`Object3d::leaves`]; a culled leaf is pushed with
    /// opacity `0` so the bake's channels stay aligned.
    fn sample(
        &self,
        _time: f64,
        _animation_start: f64,
        _camera: &CameraState,
        _state: &Object3dState,
        _out: &mut Vec<SpriteState>,
    ) {
    }

    /// Appends the identity of each leaf `sample` produces, in the same order.
    fn leaves(&self, _out: &mut Vec<LeafMeta>) {}
}

impl Clone for Box<dyn Object3d> {
    fn clone(&self) -> Self {
        self.clone_box()
    }
}

/// Composes a child's inherited state from its parent's.
pub fn state_of(object: &dyn Object3d, time: f64, parent: &Object3dState) -> Object3dState {
    let local = object.local_transform_at(time);
    let color = object.color_at(time);
    let opacity = object.opacity_at(time);
    let rotation = object.rotation_at(time);
    let z_depth = object.z_depth_at(time);
    Object3dState {
        world_transform: parent.world_transform.mul(&local),
        color: if object.inherits_color() {
            multiply_color(color, parent.color)
        } else {
            color
        },
        opacity: if object.inherits_opacity() {
            opacity * parent.opacity
        } else {
            opacity
        },
        rotation_xyz: if object.inherits_rotation() {
            rotation + parent.rotation_xyz
        } else {
            rotation
        },
        z_depth: if object.inherits_z_depth() {
            z_depth + parent.z_depth
        } else {
            z_depth
        },
        rotation_before: if object.inherits_rotation() {
            object.rotation_at(time - 33.3) + parent.rotation_before
        } else {
            object.rotation_at(time - 33.3)
        },
        time,
        determinant: parent.determinant * determinant3(&local),
    }
}
