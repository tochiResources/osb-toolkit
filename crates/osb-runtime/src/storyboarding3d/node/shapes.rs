#[allow(unused_imports)]
use super::*;

/// A filled triangle object: a [`Node3d`] plus three animated points.
#[derive(Debug, Clone)]
pub struct Triangle3d {
    pub node: Node3d,
    pub sprite_path: String,
    pub origin: OsbOrigin,
    pub points: [KeyframedValue<Vec3>; 3],
    /// The texture size the triangle scales against.
    pub bitmap_size: Vec2,
}

impl Triangle3d {
    pub fn new(sprite_path: impl Into<String>, origin: OsbOrigin) -> Self {
        Triangle3d {
            node: Node3d::default(),
            sprite_path: sprite_path.into(),
            origin,
            points: [
                KeyframedValue::new(),
                KeyframedValue::new(),
                KeyframedValue::new(),
            ],
            bitmap_size: Vec2::new(1.0, 1.0),
        }
    }
}

impl Object3d for Triangle3d {
    fn base_node(&self) -> &Node3d {
        &self.node
    }
    fn base_node_mut(&mut self) -> &mut Node3d {
        &mut self.node
    }
    fn clone_box(&self) -> Box<dyn Object3d> {
        Box::new(self.clone())
    }
    fn leaves(&self, out: &mut Vec<LeafMeta>) {
        for flip_h in [false, true] {
            out.push(LeafMeta {
                sprite_path: self.sprite_path.clone(),
                origin: OsbOrigin::from_index(ORIGIN_TOP_LEFT as usize),
                osb_layer: self.node.layer,
                additive: false,
                flip_h,
                activity: Activity::Always,
            });
        }
    }

    fn sample(
        &self,
        time: f64,
        _animation_start: f64,
        camera: &CameraState,
        state: &Object3dState,
        out: &mut Vec<SpriteState>,
    ) {
        let wvp = camera.view_projection.mul(&state.world_transform);
        let triangle = Triangle {
            points: [
                self.points[0].value_at(time).unwrap_or(Vec3::ZERO),
                self.points[1].value_at(time).unwrap_or(Vec3::ZERO),
                self.points[2].value_at(time).unwrap_or(Vec3::ZERO),
            ],
        };
        match triangle.project(
            camera,
            &wvp,
            self.bitmap_size,
            state.opacity,
            state.determinant < 0.0,
        ) {
            Some(pair) => {
                for sprite in pair {
                    out.push(mesh_sprite_state(sprite, state, false));
                }
            }
            None => {
                out.push(culled_state(state));
                out.push(culled_state(state));
            }
        }
    }
}

/// An indexed mesh object: a [`Node3d`] plus faces, vertices and materials.
#[derive(Debug, Clone)]
pub struct Mesh3d {
    pub node: Node3d,
    pub vertices: Vec<Vec3>,
    pub faces: Vec<Face>,
    pub bitmap_size: Vec2,
    /// Material name -> sprite path, used to resolve each face's `material`.
    pub materials: BTreeMap<String, String>,
}

impl Mesh3d {
    pub fn new() -> Self {
        Mesh3d {
            node: Node3d::default(),
            vertices: Vec::new(),
            faces: Vec::new(),
            bitmap_size: Vec2::new(1.0, 1.0),
            materials: BTreeMap::new(),
        }
    }
}

impl Default for Mesh3d {
    fn default() -> Self {
        Mesh3d::new()
    }
}

impl Object3d for Mesh3d {
    fn base_node(&self) -> &Node3d {
        &self.node
    }
    fn base_node_mut(&mut self) -> &mut Node3d {
        &mut self.node
    }
    fn clone_box(&self) -> Box<dyn Object3d> {
        Box::new(self.clone())
    }
    fn leaves(&self, out: &mut Vec<LeafMeta>) {
        for face in &self.faces {
            let path = face
                .material
                .as_ref()
                .and_then(|name| self.materials.get(name))
                .cloned()
                .unwrap_or_default();
            let count = match self.face_point_count(face) {
                3 => 2,
                4.. => 1,
                _ => 0,
            };
            for index in 0..count {
                out.push(LeafMeta {
                    sprite_path: path.clone(),
                    origin: OsbOrigin::from_index(ORIGIN_TOP_LEFT as usize),
                    osb_layer: self.node.layer,
                    additive: false,
                    flip_h: index == 1,
                    activity: Activity::Always,
                });
            }
        }
    }

    fn sample(
        &self,
        _time: f64,
        _animation_start: f64,
        camera: &CameraState,
        state: &Object3dState,
        out: &mut Vec<SpriteState>,
    ) {
        let wvp = camera.view_projection.mul(&state.world_transform);
        let mirrored = state.determinant < 0.0;
        for face in &self.faces {
            let points: Vec<Vec3> = face
                .indices
                .iter()
                .filter_map(|index| self.vertices.get(*index as usize).copied())
                .collect();
            if points.len() == 3 {
                let triangle = Triangle {
                    points: [points[0], points[1], points[2]],
                };
                match triangle.project(camera, &wvp, self.bitmap_size, state.opacity, mirrored) {
                    Some(pair) => {
                        for sprite in pair {
                            out.push(mesh_sprite_state(sprite, state, false));
                        }
                    }
                    None => {
                        out.push(culled_state(state));
                        out.push(culled_state(state));
                    }
                }
            } else if points.len() >= 4 {
                let quad = Quad {
                    corners: [points[0], points[1], points[2], points[3]],
                };
                match quad.project(camera, &wvp, self.bitmap_size, state.opacity) {
                    Some(sprite) => out.push(mesh_sprite_state(sprite, state, false)),
                    None => out.push(culled_state(state)),
                }
            }
        }
    }
}

impl Mesh3d {
    /// The number of valid vertices a face resolves to; `leaves` and `sample`
    /// use the same count so culled/degenerate faces stay aligned.
    pub(super) fn face_point_count(&self, face: &Face) -> usize {
        face.indices
            .iter()
            .filter(|index| (**index as usize) < self.vertices.len())
            .count()
    }
}

/// A zero-opacity state for a culled leaf (keeps the bake's channels aligned).
pub(super) fn culled_state(state: &Object3dState) -> SpriteState {
    SpriteState {
        position: Vec2::ZERO,
        scale: Vec2::ZERO,
        rotation: 0.0,
        color: state.color,
        opacity: 0.0,
        additive: false,
        depth: 0.0,
        z_depth: state.z_depth,
        blur: 0.0,
        texture_path: String::new(),
    }
}

/// Converts a projected [`super::super::mesh::MeshSprite`] to a [`SpriteState`].
pub(super) fn mesh_sprite_state(
    sprite: super::super::mesh::MeshSprite,
    state: &Object3dState,
    additive: bool,
) -> SpriteState {
    SpriteState {
        position: sprite.position,
        scale: sprite.scale,
        rotation: sprite.rotation,
        color: state.color,
        opacity: sprite.opacity,
        additive,
        depth: sprite.depth,
        z_depth: state.z_depth,
        blur: 0.0,
        texture_path: String::new(),
    }
}
