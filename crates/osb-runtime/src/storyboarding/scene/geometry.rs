#[allow(unused_imports)]
use super::*;

#[derive(Clone, Copy)]
pub(super) struct ProjectedPart {
    pub(super) position: Vec2,
    pub(super) scale: Vec2,
    pub(super) rotation: f64,
}

pub(super) fn project_triangle(points: [Vec2; 3], bitmap: Vec2) -> [ProjectedPart; 2] {
    let base = points[2] - points[0];
    let base_len = base.length();
    let dir = if base_len > f64::EPSILON {
        Vec2::new(base.x / base_len, base.y / base_len)
    } else {
        Vec2::new(1.0, 0.0)
    };
    let to_apex = points[1] - points[0];
    let dot = dir.x * to_apex.x + dir.y * to_apex.y;
    let foot = Vec2::new(points[0].x + dir.x * dot, points[0].y + dir.y * dot);
    let apex_h = (points[1] - foot).length();
    let rotation = base.y.atan2(base.x);
    let bitmap = Vec2::new(bitmap.x.max(1.0), bitmap.y.max(1.0));
    [
        ProjectedPart {
            position: foot,
            scale: Vec2::new((base_len - dot) / bitmap.x, apex_h / bitmap.y),
            rotation,
        },
        ProjectedPart {
            position: foot,
            scale: Vec2::new(dot / bitmap.x, apex_h / bitmap.y),
            rotation,
        },
    ]
}

pub(super) fn project_quad(points: [Vec2; 4], bitmap: Vec2) -> ProjectedPart {
    let a = points[1] - points[0];
    let b = points[3] - points[0];
    let bitmap = Vec2::new(bitmap.x.max(1.0), bitmap.y.max(1.0));
    ProjectedPart {
        position: points[0],
        scale: Vec2::new(a.length() / bitmap.x, b.length() / bitmap.y),
        rotation: a.y.atan2(a.x),
    }
}

pub(super) struct MeshPart {
    pub(super) texture_path: String,
    pub(super) flip_h: bool,
    pub(super) position: KeyframedValue<Vec2>,
    pub(super) scale: KeyframedValue<Vec2>,
    pub(super) rotation: KeyframedValue<f64>,
    pub(super) opacity: KeyframedValue<f64>,
    pub(super) color: KeyframedValue<Color4>,
}

#[allow(clippy::too_many_arguments)]
pub(super) fn resolve_mesh(
    camera: &Camera2d,
    chain: &[&dyn Object2d],
    mesh: &Mesh2d,
    layer: OsbLayer,
    layer_explicit: bool,
    times: &[f64],
    options: &Scene2dOptions,
) -> Vec<ResolvedChannels2d> {
    let mut parts: Vec<MeshPart> = Vec::new();
    for face in &mesh.faces {
        let texture_path = face
            .material
            .as_ref()
            .and_then(|name| mesh.materials.get(name))
            .cloned()
            .unwrap_or_else(|| mesh.texture_path.clone());
        match face.indices.len() {
            3 => {
                for flip_h in [false, true] {
                    parts.push(MeshPart {
                        texture_path: texture_path.clone(),
                        flip_h,
                        position: KeyframedValue::new(),
                        scale: KeyframedValue::new(),
                        rotation: KeyframedValue::new(),
                        opacity: KeyframedValue::new(),
                        color: KeyframedValue::new(),
                    });
                }
            }
            4.. => parts.push(MeshPart {
                texture_path,
                flip_h: false,
                position: KeyframedValue::new(),
                scale: KeyframedValue::new(),
                rotation: KeyframedValue::new(),
                opacity: KeyframedValue::new(),
                color: KeyframedValue::new(),
            }),
            _ => {}
        }
    }

    for &time in times {
        let (world, final_opacity, final_color) = compose_chain(camera, chain, time);
        let mut cursor = 0;
        for face in &mesh.faces {
            let points: Vec<Vec2> = face
                .indices
                .iter()
                .filter_map(|index| mesh.vertices.get(*index as usize))
                .map(|point| world.apply(*point))
                .collect();
            let projected: Vec<ProjectedPart> = match points.len() {
                3 => project_triangle([points[0], points[1], points[2]], mesh.bitmap_size).to_vec(),
                4.. => vec![project_quad(
                    [points[0], points[1], points[2], points[3]],
                    mesh.bitmap_size,
                )],
                _ => Vec::new(),
            };
            for part in projected {
                let target = &mut parts[cursor];
                target.position.add(time, part.position);
                target.scale.add(time, part.scale);
                target.rotation.add(time, part.rotation);
                target.opacity.add(time, final_opacity);
                target.color.add(time, final_color);
                cursor += 1;
            }
        }
    }

    parts
        .into_iter()
        .map(|part| {
            triangle_sprite(
                &part.texture_path,
                mesh.origin,
                layer,
                layer_explicit,
                part.flip_h,
                part.position,
                part.scale,
                part.rotation,
                part.opacity,
                part.color,
                options,
                times,
            )
        })
        .collect()
}

/// The local affine of an object at `time` (a node's channels + timeline).
pub(super) fn local_of(object: &dyn Object2d, time: f64) -> Affine2 {
    let base = Affine2::translation(object.position_at(time))
        .mul(&Affine2::rotation(object.rotation_at(time)))
        .mul(&Affine2::scaling(object.scale_at(time)))
        .mul(&Affine2::translation(-object.anchor_at(time)));
    match object.node() {
        Some(node) => match &node.timeline {
            Some(timeline) => base.mul(&timeline.local_at(time)),
            None => base,
        },
        None => base,
    }
}

/// Flattens a resolved channel set into `.osb`-compatible commands.
/// One axis of a vector channel, keeping each keyframe's easing.
pub(super) fn axis_channel(value: &KeyframedValue<Vec2>, pick: fn(Vec2) -> f64) -> Channel {
    Channel::Scalar(KeyframedValue::from_keyframes(
        value
            .keyframes()
            .iter()
            .map(|key| Keyframe {
                time: key.time,
                value: pick(key.value),
                easing: key.easing,
            })
            .collect(),
    ))
}

/// A position channel as `move` commands, or as `moveX`/`moveY` commands plus
/// one instant command holding the constant axis.
pub(super) fn position_commands(position: &KeyframedValue<Vec2>) -> Vec<KindedCommand> {
    let Some(first) = position.keyframes().first() else {
        return Vec::new();
    };
    let (kind, pick, held_kind, held): (CommandType, fn(Vec2) -> f64, CommandType, f64) =
        match position_axes(position) {
            PositionAxes::Both => {
                return apply_command_channel(
                    &[],
                    CommandType::Move,
                    &Channel::Vector2(position.clone()),
                );
            }
            PositionAxes::X => (
                CommandType::MoveX,
                |v| v.x,
                CommandType::MoveY,
                first.value.y,
            ),
            PositionAxes::Y => (
                CommandType::MoveY,
                |v| v.y,
                CommandType::MoveX,
                first.value.x,
            ),
        };
    let mut commands = apply_command_channel(&[], kind, &axis_channel(position, pick));
    commands.push((
        held_kind,
        super::super::Command::new(
            first.time,
            first.time,
            OsbEasing::None,
            super::super::CommandValue::Scalar(held),
            super::super::CommandValue::Scalar(held),
        ),
    ));
    commands
}

/// A scale channel as `scale` commands when uniform, else `scaleVec` commands.
pub(super) fn scale_commands(scale: &KeyframedValue<Vec2>) -> Vec<KindedCommand> {
    if is_uniform(scale) {
        apply_command_channel(&[], CommandType::Scale, &axis_channel(scale, |v| v.x))
    } else {
        apply_command_channel(&[], CommandType::ScaleVec, &Channel::Vector2(scale.clone()))
    }
}

pub fn channels_to_resolved_sprite(resolved: &ResolvedChannels2d) -> ResolvedSprite2d {
    let mut commands: Vec<KindedCommand> = Vec::new();
    commands.extend(position_commands(&resolved.position));
    commands.extend(scale_commands(&resolved.scale));
    commands.extend(apply_command_channel(
        &[],
        CommandType::Rotate,
        &Channel::Scalar(resolved.rotation.clone()),
    ));
    commands.extend(apply_command_channel(
        &[],
        CommandType::Fade,
        &Channel::Scalar(resolved.opacity.clone()),
    ));
    commands.extend(apply_command_channel(
        &[],
        CommandType::Color,
        &Channel::Color(resolved.color.clone()),
    ));
    commands.extend(resolved.extra_commands.iter().copied());
    commands.sort_by(|a, b| a.1.start_time.total_cmp(&b.1.start_time));
    ResolvedSprite2d {
        texture_path: resolved.texture_path.clone(),
        origin: resolved.origin,
        layer: resolved.layer,
        additive: resolved.additive,
        flip_h: resolved.flip_h,
        commands,
        time_range: resolved.time_range,
        texture_swaps: resolved.texture_swaps.clone(),
    }
}

/// A 2D affine transform: a 2x2 matrix `m` (column-major: `[m00, m01, m10, m11]`)
/// plus a translation `t`. `apply(p) = m * p + t`.
#[derive(Debug, Clone, Copy)]
pub struct Affine2 {
    pub(super) m: [f64; 4],
    pub(super) t: Vec2,
}

impl Affine2 {
    pub(super) fn translation(t: Vec2) -> Self {
        Affine2 {
            m: [1.0, 0.0, 0.0, 1.0],
            t,
        }
    }

    pub(super) fn rotation(theta: f64) -> Self {
        let (sin, cos) = theta.sin_cos();
        Affine2 {
            m: [cos, -sin, sin, cos],
            t: Vec2::ZERO,
        }
    }

    pub(super) fn scaling(scale: Vec2) -> Self {
        Affine2 {
            m: [scale.x, 0.0, 0.0, scale.y],
            t: Vec2::ZERO,
        }
    }

    /// `self ∘ other` (apply `other` first, then `self`).
    pub(super) fn mul(self, other: &Affine2) -> Self {
        let a = self.m;
        let b = other.m;
        let m = [
            a[0] * b[0] + a[1] * b[2],
            a[0] * b[1] + a[1] * b[3],
            a[2] * b[0] + a[3] * b[2],
            a[2] * b[1] + a[3] * b[3],
        ];
        let t = Vec2::new(
            a[0] * other.t.x + a[1] * other.t.y + self.t.x,
            a[2] * other.t.x + a[3] * other.t.y + self.t.y,
        );
        Affine2 { m, t }
    }

    pub(super) fn apply(&self, point: Vec2) -> Vec2 {
        Vec2::new(
            self.m[0] * point.x + self.m[1] * point.y + self.t.x,
            self.m[2] * point.x + self.m[3] * point.y + self.t.y,
        )
    }
}

/// Decomposes a 2x2 matrix into `(rotation, scale)`, anchoring on the longer
/// projected axis and dropping any residual shear.
pub(super) fn decompose(m: [f64; 4]) -> (f64, Vec2) {
    let column_x = Vec2::new(m[0], m[2]);
    let column_y = Vec2::new(m[1], m[3]);
    let len_x = column_x.length();
    let len_y = column_y.length();
    let determinant = m[0] * m[3] - m[1] * m[2];
    if len_x >= len_y && len_x > 1e-12 {
        let rotation = column_x.y.atan2(column_x.x);
        (rotation, Vec2::new(len_x, determinant / len_x))
    } else if len_y > 1e-12 {
        let rotation = column_y.y.atan2(column_y.x) - std::f64::consts::FRAC_PI_2;
        (rotation, Vec2::new(determinant / len_y, len_y))
    } else {
        (0.0, Vec2::new(len_x, len_y))
    }
}

/// Component-wise color multiply (inherited tint).
pub(super) fn multiply_color(a: Color4, b: Color4) -> Color4 {
    Color4::new(a.r * b.r, a.g * b.g, a.b * b.b, a.a * b.a)
}

pub(super) fn constant_scalar(value: f64) -> Channel {
    let mut kv = KeyframedValue::new();
    kv.add(0.0, value);
    Channel::Scalar(kv)
}

pub(super) fn constant_vec2(value: Vec2) -> Channel {
    let mut kv = KeyframedValue::new();
    kv.add(0.0, value);
    Channel::Vector2(kv)
}

pub(super) fn constant_color(value: Color4) -> Channel {
    let mut kv = KeyframedValue::new();
    kv.add(0.0, value);
    Channel::Color(kv)
}
