//! Deterministic vector path operations shared by shape/vector baking.
//!
//! `BezierPath` stores cubic Bezier vertices with absolute in/out handles,
//! flattens deterministically, and supports affine group transforms, trim,
//! round corners, offset, repeater copies, polygon booleans and range
//! selectors. Every operation is pure and deterministic for a given input.

use osb_api::{BooleanOperation, Vector2};
use osb_core::curve::Vec2;

/// One Bezier path vertex with absolute control handles.
#[derive(Debug, Clone, Copy, PartialEq, Default)]
pub struct PathVertex {
    pub position: Vector2,
    pub in_handle: Vector2,
    pub out_handle: Vector2,
}

impl PathVertex {
    pub fn corner(position: Vector2) -> Self {
        PathVertex {
            position,
            in_handle: position,
            out_handle: position,
        }
    }
}

/// A cubic Bezier path with optional closure.
#[derive(Debug, Clone, PartialEq, Default)]
pub struct BezierPath {
    pub vertices: Vec<PathVertex>,
    pub closed: bool,
}

impl BezierPath {
    pub fn new(vertices: Vec<PathVertex>, closed: bool) -> Self {
        BezierPath { vertices, closed }
    }

    pub fn polygon(points: Vec<Vector2>, closed: bool) -> Self {
        BezierPath {
            vertices: points.into_iter().map(PathVertex::corner).collect(),
            closed,
        }
    }

    pub fn transform(&self, transform: &Transform2d) -> Self {
        BezierPath {
            vertices: self
                .vertices
                .iter()
                .map(|vertex| PathVertex {
                    position: transform.apply(vertex.position),
                    in_handle: transform.apply(vertex.in_handle),
                    out_handle: transform.apply(vertex.out_handle),
                })
                .collect(),
            closed: self.closed,
        }
    }

    pub fn bounds(&self) -> Option<(Vector2, Vector2)> {
        let first = self.vertices.first()?;
        let (mut min_x, mut min_y) = (first.position.x, first.position.y);
        let (mut max_x, mut max_y) = (min_x, min_y);
        for vertex in &self.vertices {
            for point in [vertex.position, vertex.in_handle, vertex.out_handle] {
                min_x = min_x.min(point.x);
                min_y = min_y.min(point.y);
                max_x = max_x.max(point.x);
                max_y = max_y.max(point.y);
            }
        }
        Some((
            Vector2 { x: min_x, y: min_y },
            Vector2 { x: max_x, y: max_y },
        ))
    }

    /// Flatten each segment into `steps` line segments per curve/move.
    pub fn flatten(&self, steps: usize) -> Vec<Vector2> {
        if self.vertices.is_empty() {
            return Vec::new();
        }
        let steps = steps.clamp(1, 256);
        let count = self.vertices.len();
        let segments = if self.closed {
            count
        } else {
            count.saturating_sub(1)
        };
        let mut out = Vec::with_capacity(segments * steps + 1);
        out.push(self.vertices[0].position);
        for segment in 0..segments {
            let a = &self.vertices[segment];
            let b = &self.vertices[(segment + 1) % count];
            let straight = a.out_handle == a.position && b.in_handle == b.position;
            let segment_steps = if straight { 1 } else { steps };
            for step in 1..=segment_steps {
                let t = step as f64 / segment_steps as f64;
                out.push(cubic(a.position, a.out_handle, b.in_handle, b.position, t));
            }
        }
        if self.closed && out.len() > 1 {
            out.pop();
        }
        out
    }

    /// Flatten with a segment count derived from control-polygon length and
    /// tolerance (deterministic, bounded 2..128 per segment).
    pub fn flatten_tolerance(&self, tolerance: f64) -> Vec<Vector2> {
        if self.vertices.is_empty() {
            return Vec::new();
        }
        let count = self.vertices.len();
        let segments = if self.closed {
            count
        } else {
            count.saturating_sub(1)
        };
        let tolerance = tolerance.max(1e-4);
        let mut out = Vec::new();
        out.push(self.vertices[0].position);
        for segment in 0..segments {
            let a = &self.vertices[segment];
            let b = &self.vertices[(segment + 1) % count];
            let straight = a.out_handle == a.position && b.in_handle == b.position;
            let estimate = distance(a.position, a.out_handle)
                + distance(a.out_handle, b.in_handle)
                + distance(b.in_handle, b.position);
            let steps = if straight {
                1
            } else {
                ((estimate / tolerance).sqrt().ceil() as usize).clamp(2, 128)
            };
            for step in 1..=steps {
                let t = step as f64 / steps as f64;
                out.push(cubic(a.position, a.out_handle, b.in_handle, b.position, t));
            }
        }
        if self.closed && out.len() > 1 {
            out.pop();
        }
        out
    }

    pub fn length(&self, steps: usize) -> f64 {
        polyline_length(&self.flatten(steps), self.closed)
    }

    /// Trim the flattened path to `start..end` percent with a degree offset
    /// (`360` degrees equals one full pass).
    pub fn trim(&self, start_percent: f64, end_percent: f64, offset_degrees: f64) -> Self {
        let points = self.flatten(24);
        let span = (end_percent - start_percent).abs() / 100.0;
        let trimmed = trim_polyline(
            &points,
            self.closed,
            start_percent / 100.0,
            span,
            offset_degrees / 360.0,
        );
        let full = self.closed && span >= 0.999_999;
        BezierPath::polygon(trimmed, full)
    }

    /// Round corners of the flattened path with `radius` and `segments` arc steps.
    pub fn round_corners(&self, radius: f64, segments: usize) -> Self {
        let points = self.flatten(24);
        BezierPath::polygon(
            round_polyline(&points, self.closed, radius.max(0.0), segments),
            self.closed,
        )
    }

    /// Offset the flattened path by `amount` along its normals.
    pub fn offset(&self, amount: f64) -> Self {
        let points = self.flatten(24);
        if points.len() < 2 {
            return self.clone();
        }
        let core: Vec<Vec2> = points
            .iter()
            .map(|point| Vec2::new(point.x, point.y))
            .collect();
        let offset = osb_core::curve::offset_polyline(&core, amount, self.closed);
        BezierPath::polygon(
            offset
                .into_iter()
                .map(|point| Vector2 {
                    x: point.x,
                    y: point.y,
                })
                .collect(),
            self.closed,
        )
    }

    /// Pucker & Bloat: move flattened points toward/away from the centroid.
    pub fn pucker_bloat(&self, amount_percent: f64) -> Self {
        let points = self.flatten(24);
        if points.len() < 2 || amount_percent.abs() < 1e-9 {
            return self.clone();
        }
        let (cx, cy) = centroid(&points);
        let factor = 1.0 + amount_percent / 100.0 * 0.25;
        BezierPath::polygon(
            points
                .into_iter()
                .map(|point| Vector2 {
                    x: cx + (point.x - cx) * factor,
                    y: cy + (point.y - cy) * factor,
                })
                .collect(),
            self.closed,
        )
    }

    /// Twist: rotate flattened points progressively around the centroid.
    pub fn twist(&self, angle_degrees: f64) -> Self {
        let points = self.flatten(24);
        if points.len() < 2 || angle_degrees.abs() < 1e-9 {
            return self.clone();
        }
        let (cx, cy) = centroid(&points);
        let max_distance = points
            .iter()
            .map(|point| ((point.x - cx).powi(2) + (point.y - cy).powi(2)).sqrt())
            .fold(0.0, f64::max)
            .max(1e-9);
        let angle = angle_degrees.to_radians();
        BezierPath::polygon(
            points
                .into_iter()
                .map(|point| {
                    let factor =
                        ((point.x - cx).powi(2) + (point.y - cy).powi(2)).sqrt() / max_distance;
                    let theta = angle * factor;
                    let (sin, cos) = theta.sin_cos();
                    Vector2 {
                        x: cx + (point.x - cx) * cos - (point.y - cy) * sin,
                        y: cy + (point.x - cx) * sin + (point.y - cy) * cos,
                    }
                })
                .collect(),
            self.closed,
        )
    }

    /// Zig Zag: subdivide edges and displace alternate points along normals.
    pub fn zigzag(&self, size: f64, ridges: usize) -> Self {
        let points = self.flatten(24);
        if points.len() < 2 || size.abs() < 1e-9 {
            return self.clone();
        }
        let ridges = ridges.clamp(1, 64);
        let count = points.len();
        let segments = if self.closed { count } else { count - 1 };
        let mut out = Vec::new();
        for segment in 0..segments {
            let a = points[segment];
            let b = points[(segment + 1) % count];
            let dx = b.x - a.x;
            let dy = b.y - a.y;
            let length = (dx * dx + dy * dy).sqrt().max(1e-12);
            let normal = Vector2 {
                x: -dy / length,
                y: dx / length,
            };
            let steps = ridges * 2 + 1;
            for step in 0..steps {
                let t = step as f64 / steps as f64;
                let sign = if step % 2 == 1 { 1.0 } else { 0.0 };
                let jitter = size * 0.25 * sign;
                out.push(Vector2 {
                    x: a.x + dx * t + normal.x * jitter,
                    y: a.y + dy * t + normal.y * jitter,
                });
            }
        }
        if !self.closed {
            out.push(points[count - 1]);
        }
        BezierPath::polygon(out, self.closed)
    }

    /// Wiggle Paths: deterministic normal displacement along the path.
    pub fn wiggle(&self, amount: f64, frequency: f64, seed: u64) -> Self {
        let points = self.flatten(24);
        if points.len() < 2 || amount.abs() < 1e-9 {
            return self.clone();
        }
        let phase = (seed % 997) as f64 * 0.137;
        let frequency = frequency.max(0.01);
        let mut out = Vec::with_capacity(points.len());
        for (index, point) in points.iter().enumerate() {
            let previous = points[(index + points.len() - 1) % points.len()];
            let next = points[(index + 1) % points.len()];
            let dx = next.x - previous.x;
            let dy = next.y - previous.y;
            let length = (dx * dx + dy * dy).sqrt().max(1e-12);
            let t = index as f64 / points.len() as f64;
            let offset = amount
                * 0.5
                * ((t * frequency * 12.0 + phase).sin()
                    + 0.5 * (t * frequency * 22.0 + phase * 0.7).sin());
            out.push(Vector2 {
                x: point.x - dy / length * offset,
                y: point.y + dx / length * offset,
            });
        }
        BezierPath::polygon(out, self.closed)
    }

    /// Repeat this path `copies` times, each transformed by an incremental
    /// translation, rotation and scale around `anchor`.
    pub fn repeat(
        &self,
        copies: u32,
        offset: Vector2,
        rotation_deg: f64,
        scale: f64,
        anchor: Vector2,
    ) -> Vec<BezierPath> {
        let mut out = Vec::new();
        let mut transform = Transform2d::identity();
        let local = Transform2d::rotate(rotation_deg)
            .compose(&Transform2d::scale(Vector2 { x: scale, y: scale }))
            .around(anchor);
        let step = Transform2d::translate(offset).compose(&local);
        for _ in 0..copies.min(4096) {
            out.push(self.transform(&transform));
            transform = transform.compose(&step);
        }
        out
    }
}

/// Boolean operation on two closed flattened paths.
pub fn boolean_paths(
    subject: &BezierPath,
    clip: &BezierPath,
    operation: BooleanOperation,
) -> Vec<Vec<Vector2>> {
    let to_core = |points: Vec<Vector2>| -> Vec<Vec2> {
        points
            .into_iter()
            .map(|point| Vec2::new(point.x, point.y))
            .collect()
    };
    let subject = to_core(subject.flatten(24));
    let clip = to_core(clip.flatten(24));
    osb_core::curve::boolean(&subject, &clip, operation)
        .into_iter()
        .map(|contour| {
            contour
                .into_iter()
                .map(|point| Vector2 {
                    x: point.x,
                    y: point.y,
                })
                .collect()
        })
        .collect()
}

/// Merge several closed paths with an After Effects Merge Paths mode code
/// (1 merge/union, 3 subtract, 4 intersect; 2/5 fall back to union).
pub fn merge_paths(paths: &[BezierPath], mode: i64) -> Vec<Vec<Vector2>> {
    let mut result: Vec<Vec<Vector2>> = paths
        .first()
        .map(|path| vec![path.flatten(24)])
        .unwrap_or_default();
    for path in paths.iter().skip(1) {
        let clip = path.flatten(24);
        let operation = match mode {
            3 => BooleanOperation::Difference,
            4 => BooleanOperation::Intersection,
            _ => BooleanOperation::Union,
        };
        if result.is_empty() {
            result = vec![clip];
            continue;
        }
        let subject = result.remove(0);
        let to_core = |points: Vec<Vector2>| -> Vec<Vec2> {
            points
                .into_iter()
                .map(|point| Vec2::new(point.x, point.y))
                .collect()
        };
        let contours = osb_core::curve::boolean(&to_core(subject), &to_core(clip), operation);
        result = contours
            .into_iter()
            .map(|contour| {
                contour
                    .into_iter()
                    .map(|point| Vector2 {
                        x: point.x,
                        y: point.y,
                    })
                    .collect()
            })
            .collect();
    }
    result
}

/// A deterministic 2D affine transform stored as a 2x3 matrix.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct Transform2d {
    pub m00: f64,
    pub m01: f64,
    pub m10: f64,
    pub m11: f64,
    pub tx: f64,
    pub ty: f64,
}

impl Default for Transform2d {
    fn default() -> Self {
        Transform2d::identity()
    }
}

impl Transform2d {
    pub fn identity() -> Self {
        Transform2d {
            m00: 1.0,
            m01: 0.0,
            m10: 0.0,
            m11: 1.0,
            tx: 0.0,
            ty: 0.0,
        }
    }

    pub fn translate(offset: Vector2) -> Self {
        Transform2d {
            tx: offset.x,
            ty: offset.y,
            ..Transform2d::identity()
        }
    }

    pub fn rotate(degrees: f64) -> Self {
        let radians = degrees.to_radians();
        let (sin, cos) = (radians.sin(), radians.cos());
        Transform2d {
            m00: cos,
            m01: -sin,
            m10: sin,
            m11: cos,
            tx: 0.0,
            ty: 0.0,
        }
    }

    pub fn scale(scale: Vector2) -> Self {
        Transform2d {
            m00: scale.x,
            m01: 0.0,
            m10: 0.0,
            m11: scale.y,
            tx: 0.0,
            ty: 0.0,
        }
    }

    pub fn skew(degrees: Vector2) -> Self {
        Transform2d {
            m00: 1.0,
            m01: degrees.x.to_radians().tan(),
            m10: degrees.y.to_radians().tan(),
            m11: 1.0,
            tx: 0.0,
            ty: 0.0,
        }
    }

    /// Apply this transform around `anchor`.
    pub fn around(self, anchor: Vector2) -> Self {
        Transform2d::translate(anchor)
            .compose(&self)
            .compose(&Transform2d::translate(Vector2 {
                x: -anchor.x,
                y: -anchor.y,
            }))
    }

    pub fn apply(&self, point: Vector2) -> Vector2 {
        Vector2 {
            x: self.m00 * point.x + self.m01 * point.y + self.tx,
            y: self.m10 * point.x + self.m11 * point.y + self.ty,
        }
    }

    /// Compose two transforms: apply `self`, then `next`.
    pub fn compose(&self, next: &Self) -> Self {
        Transform2d {
            m00: next.m00 * self.m00 + next.m01 * self.m10,
            m01: next.m00 * self.m01 + next.m01 * self.m11,
            m10: next.m10 * self.m00 + next.m11 * self.m10,
            m11: next.m10 * self.m01 + next.m11 * self.m11,
            tx: next.m00 * self.tx + next.m01 * self.ty + next.tx,
            ty: next.m10 * self.tx + next.m11 * self.ty + next.ty,
        }
    }
}

fn centroid(points: &[Vector2]) -> (f64, f64) {
    let count = points.len().max(1) as f64;
    let x = points.iter().map(|point| point.x).sum::<f64>() / count;
    let y = points.iter().map(|point| point.y).sum::<f64>() / count;
    (x, y)
}

fn cubic(a: Vector2, b: Vector2, c: Vector2, d: Vector2, t: f64) -> Vector2 {
    let u = 1.0 - t;
    let w0 = u * u * u;
    let w1 = 3.0 * u * u * t;
    let w2 = 3.0 * u * t * t;
    let w3 = t * t * t;
    Vector2 {
        x: w0 * a.x + w1 * b.x + w2 * c.x + w3 * d.x,
        y: w0 * a.y + w1 * b.y + w2 * c.y + w3 * d.y,
    }
}

fn distance(a: Vector2, b: Vector2) -> f64 {
    ((a.x - b.x).powi(2) + (a.y - b.y).powi(2)).sqrt()
}

fn lerp_point(a: Vector2, b: Vector2, t: f64) -> Vector2 {
    Vector2 {
        x: a.x + (b.x - a.x) * t,
        y: a.y + (b.y - a.y) * t,
    }
}

fn polyline_length(points: &[Vector2], closed: bool) -> f64 {
    let mut total = 0.0;
    for pair in points.windows(2) {
        total += distance(pair[0], pair[1]);
    }
    if closed && points.len() > 2 {
        total += distance(points[points.len() - 1], points[0]);
    }
    total
}

fn point_on_path(points: &[Vector2], closed: bool, target_distance: f64) -> Vector2 {
    if points.is_empty() {
        return Vector2 { x: 0.0, y: 0.0 };
    }
    if points.len() == 1 {
        return points[0];
    }
    let total = polyline_length(points, closed);
    if total <= 0.0 {
        return points[0];
    }
    let target = if closed {
        target_distance.rem_euclid(total)
    } else {
        target_distance.clamp(0.0, total)
    };
    let mut travelled = 0.0;
    let segment_count = if closed {
        points.len()
    } else {
        points.len() - 1
    };
    for index in 0..segment_count {
        let a = points[index];
        let b = points[(index + 1) % points.len()];
        let length = distance(a, b);
        if length <= 0.0 {
            continue;
        }
        if target <= travelled + length {
            return lerp_point(a, b, (target - travelled) / length);
        }
        travelled += length;
    }
    points[points.len() - 1]
}

fn trim_polyline(
    points: &[Vector2],
    closed: bool,
    start_fraction: f64,
    span_fraction: f64,
    offset_fraction: f64,
) -> Vec<Vector2> {
    if points.len() < 2 || span_fraction <= 0.0 {
        return Vec::new();
    }
    let total = polyline_length(points, closed);
    if total <= 0.0 {
        return points.to_vec();
    }
    let span = span_fraction.clamp(0.0, 1.0);
    if closed && span >= 0.999_999 {
        return points.to_vec();
    }
    let (start_distance, end_distance) = if closed {
        let start = (start_fraction + offset_fraction).rem_euclid(1.0) * total;
        (start, start + span * total)
    } else {
        let start = ((start_fraction + offset_fraction).clamp(0.0, 1.0)) * total;
        let end = ((start_fraction + offset_fraction + span).clamp(0.0, 1.0)) * total;
        (start, end.max(start))
    };
    let mut out = vec![point_on_path(points, closed, start_distance)];
    let segment_count = if closed {
        points.len()
    } else {
        points.len() - 1
    };
    let mut cumulative = 0.0;
    for index in 0..segment_count {
        let a = points[index];
        let b = points[(index + 1) % points.len()];
        cumulative += distance(a, b);
        if cumulative <= start_distance + 1e-9 {
            continue;
        }
        if cumulative >= end_distance - 1e-9 {
            break;
        }
        out.push(point_on_path(points, closed, cumulative));
    }
    if closed && end_distance > total {
        let mut cumulative = 0.0;
        for index in 0..segment_count {
            let a = points[index];
            let b = points[(index + 1) % points.len()];
            cumulative += distance(a, b);
            if cumulative <= start_distance + 1e-9 {
                continue;
            }
            let wrapped = cumulative + total;
            if wrapped >= end_distance - 1e-9 {
                break;
            }
            let _ = (a, b);
            out.push(point_on_path(points, true, wrapped));
        }
    }
    out.push(point_on_path(points, closed, end_distance));
    out
}

fn round_polyline(points: &[Vector2], closed: bool, radius: f64, segments: usize) -> Vec<Vector2> {
    if points.len() < 3 || radius <= 0.0 {
        return points.to_vec();
    }
    let segments = segments.clamp(1, 32);
    let count = points.len();
    let mut out = Vec::new();
    let start_index = if closed { 0 } else { 1 };
    let end_index = if closed { count } else { count - 1 };
    if !closed {
        out.push(points[0]);
    }
    for index in start_index..end_index {
        let vertex = points[index];
        let previous = points[(index + count - 1) % count];
        let next = points[(index + 1) % count];
        let to_previous = Vector2 {
            x: previous.x - vertex.x,
            y: previous.y - vertex.y,
        };
        let to_next = Vector2 {
            x: next.x - vertex.x,
            y: next.y - vertex.y,
        };
        let length_prev = (to_previous.x * to_previous.x + to_previous.y * to_previous.y).sqrt();
        let length_next = (to_next.x * to_next.x + to_next.y * to_next.y).sqrt();
        if length_prev < 1e-12 || length_next < 1e-12 {
            out.push(vertex);
            continue;
        }
        let cut = radius.min(length_prev * 0.5).min(length_next * 0.5);
        let start = Vector2 {
            x: vertex.x + to_previous.x / length_prev * cut,
            y: vertex.y + to_previous.y / length_prev * cut,
        };
        let end = Vector2 {
            x: vertex.x + to_next.x / length_next * cut,
            y: vertex.y + to_next.y / length_next * cut,
        };
        for step in 0..=segments {
            let t = step as f64 / segments as f64;
            let u = 1.0 - t;
            out.push(Vector2 {
                x: u * u * start.x + 2.0 * u * t * vertex.x + t * t * end.x,
                y: u * u * start.y + 2.0 * u * t * vertex.y + t * t * end.y,
            });
        }
    }
    if !closed {
        out.push(points[count - 1]);
    }
    out
}

/// The variable stroke width profile at normalized path position `t`:
/// `base * lerp(start, end, t) * (1 + wave * sin(TAU * frequency * t))`.
pub fn stroke_width_profile(
    base: f64,
    t: f64,
    taper: Option<(f64, f64)>,
    wave: f64,
    wave_frequency: f64,
) -> f64 {
    let t = t.clamp(0.0, 1.0);
    let (start, end) = taper.unwrap_or((1.0, 1.0));
    let linear = start + (end - start) * t;
    let oscillate = if wave.abs() > 1e-12 && wave_frequency.abs() > 1e-12 {
        1.0 + wave * (std::f64::consts::TAU * wave_frequency * t).sin()
    } else {
        1.0
    };
    (base * linear * oscillate).max(0.0)
}

pub use crate::selector::*;
