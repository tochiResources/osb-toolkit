#[allow(unused_imports)]
use super::*;

/// A line/capsule object: a [`Node3d`] plus animated start/end/thickness.
#[derive(Debug, Clone)]
pub struct Line3d {
    pub node: Node3d,
    pub sprite_path: String,
    pub origin: OsbOrigin,
    pub start: KeyframedValue<Vec3>,
    pub end: KeyframedValue<Vec3>,
    pub thickness: KeyframedValue<f64>,
    pub use_distance_fade: bool,
    /// The texture size the line's length/thickness scale against.
    pub bitmap_size: Vec2,
}

impl Line3d {
    pub fn new(sprite_path: impl Into<String>, origin: OsbOrigin) -> Self {
        Line3d {
            node: Node3d::default(),
            sprite_path: sprite_path.into(),
            origin,
            start: KeyframedValue::new(),
            end: KeyframedValue::new(),
            thickness: KeyframedValue::new(),
            use_distance_fade: true,
            bitmap_size: Vec2::new(1.0, 1.0),
        }
    }
}

impl Object3d for Line3d {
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
        out.push(LeafMeta {
            sprite_path: self.sprite_path.clone(),
            origin: OsbOrigin::from_index(ORIGIN_CENTRE_LEFT as usize),
            osb_layer: self.node.layer,
            additive: false,
            flip_h: false,
            activity: Activity::Always,
        });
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
        let mut opacity = state.opacity;
        if self.use_distance_fade {
            let origin = wvp.transform_vec4(crate::math::Vec4::new(0.0, 0.0, 0.0, 1.0));
            opacity *= camera.opacity_at(origin.w);
        }
        let segment = LineSegment {
            start: self.start.value_at(time).unwrap_or(Vec3::ZERO),
            end: self.end.value_at(time).unwrap_or(Vec3::ZERO),
            thickness: self.thickness.value_at(time).unwrap_or(1.0),
        };
        match segment.project(camera, &wvp, self.bitmap_size.x, opacity) {
            Some(sprite) => out.push(mesh_sprite_state(sprite, state, false)),
            None => out.push(culled_state(state)),
        }
    }
}

/// An extended line/capsule object with separate start/end thickness and optional
/// edge and cap sprites (the `Line3dEx` equivalent).
#[derive(Debug, Clone)]
pub struct Line3dEx {
    pub node: Node3d,
    pub body_path: String,
    pub edge_path: Option<String>,
    pub cap_path: Option<String>,
    pub oriented_caps: bool,
    pub edge_overlap: f64,
    pub cap_overlap: f64,
    pub enable_start_cap: bool,
    pub enable_end_cap: bool,
    pub start: KeyframedValue<Vec3>,
    pub end: KeyframedValue<Vec3>,
    pub thickness: KeyframedValue<f64>,
    pub start_thickness: KeyframedValue<f64>,
    pub end_thickness: KeyframedValue<f64>,
    pub use_distance_fade: bool,
    /// The texture size the line's length/thickness scale against.
    pub bitmap_size: Vec2,
}

impl Line3dEx {
    pub fn new(body_path: impl Into<String>) -> Self {
        Line3dEx {
            node: Node3d::default(),
            body_path: body_path.into(),
            edge_path: None,
            cap_path: None,
            oriented_caps: false,
            edge_overlap: 0.5,
            cap_overlap: 0.2,
            enable_start_cap: true,
            enable_end_cap: true,
            start: KeyframedValue::new(),
            end: KeyframedValue::new(),
            thickness: KeyframedValue::new(),
            start_thickness: KeyframedValue::new(),
            end_thickness: KeyframedValue::new(),
            use_distance_fade: true,
            bitmap_size: Vec2::new(1.0, 1.0),
        }
    }

    pub(super) fn has_edges(&self) -> bool {
        self.edge_path.is_some()
    }

    pub(super) fn cap_count(&self) -> usize {
        if self.cap_path.is_none() {
            return 0;
        }
        usize::from(self.enable_start_cap) + usize::from(self.enable_end_cap)
    }

    pub(super) fn leaf_count(&self) -> usize {
        1 + if self.has_edges() { 2 } else { 0 } + self.cap_count()
    }
}

impl Object3d for Line3dEx {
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
        let meta = |path: String, flip_h: bool| LeafMeta {
            sprite_path: path,
            origin: OsbOrigin::Centre,
            osb_layer: self.node.layer,
            additive: false,
            flip_h,
            activity: Activity::Always,
        };
        out.push(meta(self.body_path.clone(), false));
        if let Some(edge) = &self.edge_path {
            out.push(meta(edge.clone(), false));
            out.push(meta(edge.clone(), true));
        }
        if let Some(cap) = &self.cap_path {
            if self.enable_start_cap {
                out.push(meta(cap.clone(), false));
            }
            if self.enable_end_cap {
                out.push(meta(cap.clone(), true));
            }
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
        let start = self.start.value_at(time).unwrap_or(Vec3::ZERO);
        let end = self.end.value_at(time).unwrap_or(Vec3::ZERO);
        let sa = camera.to_screen(&wvp, start);
        let sb = camera.to_screen(&wvp, end);
        let delta = Vec2::new(sb.x - sa.x, sb.y - sa.y);
        let length = delta.length();
        let bw = self.bitmap_size.x.max(1.0);
        let bh = self.bitmap_size.y.max(1.0);
        let base = self.thickness.value_at(time).unwrap_or(1.0);
        let start_h = base * self.start_thickness.value_at(time).unwrap_or(1.0);
        let end_h = base * self.end_thickness.value_at(time).unwrap_or(1.0);
        let total_h = start_h.max(end_h);
        let body_h = start_h.min(end_h);
        let edge_h = (total_h - body_h) * 0.5;
        let flip = start_h < end_h;
        let angle = delta.y.atan2(delta.x);
        let mid = Vec2::new((sa.x + sb.x) * 0.5, (sa.y + sb.y) * 0.5);
        let mut opacity = if sa.w < 0.0 && sb.w < 0.0 {
            0.0
        } else {
            state.opacity
        };
        if self.use_distance_fade {
            opacity *= camera.opacity_at(sa.w).max(camera.opacity_at(sb.w));
        }
        let culled = length <= f64::EPSILON || sa.w < 0.0 || sb.w < 0.0;
        let make = |position: Vec2, scale: Vec2, rotation: f64, opacity: f64| SpriteState {
            position,
            scale,
            rotation,
            color: state.color,
            opacity,
            additive: false,
            depth: sa.z,
            z_depth: state.z_depth,
            blur: 0.0,
            texture_path: String::new(),
        };
        if culled {
            for _ in 0..self.leaf_count() {
                out.push(culled_state(state));
            }
            return;
        }
        // Body.
        out.push(make(
            mid,
            Vec2::new(length / bw, body_h / bh),
            angle,
            opacity,
        ));
        // Edges (top and bottom wedges filling the taper).
        if self.has_edges() {
            let perp = Vec2::new(
                (angle - std::f64::consts::FRAC_PI_2).cos(),
                (angle - std::f64::consts::FRAC_PI_2).sin(),
            );
            let offset = body_h * 0.5 + edge_h * 0.5;
            let edge_opacity = if edge_h < self.edge_overlap {
                0.0
            } else {
                opacity
            };
            let scale = Vec2::new(length / bw, edge_h / bh);
            out.push(make(
                Vec2::new(mid.x + perp.x * offset, mid.y + perp.y * offset),
                scale,
                angle,
                edge_opacity,
            ));
            out.push(make(
                Vec2::new(mid.x - perp.x * offset, mid.y - perp.y * offset),
                scale,
                angle,
                edge_opacity,
            ));
        }
        // Caps.
        if self.cap_path.is_some() {
            let dir = Vec2::new(angle.cos(), angle.sin());
            let cap_rotation = if self.oriented_caps { angle } else { 0.0 };
            if self.enable_start_cap {
                let offset = if self.oriented_caps {
                    Vec2::new(dir.x * self.cap_overlap, dir.y * self.cap_overlap)
                } else {
                    Vec2::ZERO
                };
                let scale_h = if self.oriented_caps {
                    start_h * 0.5
                } else {
                    start_h
                };
                out.push(make(
                    Vec2::new(sa.x + offset.x, sa.y + offset.y),
                    Vec2::new(start_h / bw, scale_h / bh),
                    if self.oriented_caps {
                        cap_rotation + std::f64::consts::PI
                    } else {
                        cap_rotation
                    },
                    if start_h > 0.5 { opacity } else { 0.0 },
                ));
            }
            if self.enable_end_cap {
                let offset = if self.oriented_caps {
                    Vec2::new(dir.x * self.cap_overlap, dir.y * self.cap_overlap)
                } else {
                    Vec2::ZERO
                };
                let scale_h = if self.oriented_caps {
                    end_h * 0.5
                } else {
                    end_h
                };
                out.push(make(
                    Vec2::new(sb.x - offset.x, sb.y - offset.y),
                    Vec2::new(end_h / bw, scale_h / bh),
                    cap_rotation,
                    if end_h > 0.5 { opacity } else { 0.0 },
                ));
            }
        }
        let _ = flip;
    }
}
