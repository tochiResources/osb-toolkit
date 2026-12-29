//! Paths for the stroking effects: flattened layer masks and image contours
//! (EffectCraft's marching squares, `effects/src/generate3/paths.rs`, MIT OR
//! Apache-2.0; see `THIRD_PARTY_NOTICES.md`), measured by arc length.

use std::collections::{HashMap, HashSet};

use serde_json::Value;

use crate::after_effects::AeLayer;
use crate::math::Vec2;

/// A polyline in layer pixels.
#[derive(Debug, Clone)]
pub(super) struct Path {
    pub(super) points: Vec<Vec2>,
    pub(super) closed: bool,
    /// Arc length at each point (and, when closed, back at the first).
    pub(super) marks: Vec<f64>,
}

impl Path {
    pub(super) fn new(points: Vec<Vec2>, closed: bool) -> Option<Self> {
        if points.len() < 2 {
            return None;
        }
        let mut marks = vec![0.0];
        let count = if closed {
            points.len()
        } else {
            points.len() - 1
        };
        for i in 0..count {
            let length = (points[(i + 1) % points.len()] - points[i]).length();
            marks.push(marks[i] + length);
        }
        Some(Path {
            points,
            closed,
            marks,
        })
    }

    pub(super) fn length(&self) -> f64 {
        self.marks.last().copied().unwrap_or(0.0)
    }

    /// The point `s` along the path (clamped to it).
    pub(super) fn at(&self, s: f64) -> Vec2 {
        let s = s.clamp(0.0, self.length());
        let index = self
            .marks
            .partition_point(|mark| *mark < s)
            .clamp(1, self.marks.len() - 1);
        let (m0, m1) = (self.marks[index - 1], self.marks[index]);
        let (a, b) = (
            self.points[index - 1],
            self.points[index % self.points.len()],
        );
        let t = if m1 > m0 { (s - m0) / (m1 - m0) } else { 0.0 };
        a + (b - a) * t
    }

    /// The path with each straight piece split into parts at most `step`
    /// long (corners kept), lengthening `step` to stay within `cap` pieces.
    pub(super) fn subdivided(&self, step: f64, cap: usize) -> Path {
        let edges: Vec<f64> = self
            .marks
            .windows(2)
            .map(|pair| pair[1] - pair[0])
            .collect();
        let parts = |step: f64| -> usize {
            edges
                .iter()
                .map(|edge| (edge / step).ceil().max(1.0) as usize)
                .sum()
        };
        let mut step = step.max(1e-3);
        while parts(step) > cap.max(edges.len()) {
            step *= 1.25;
        }
        let mut points = Vec::new();
        for (index, edge) in edges.iter().enumerate() {
            let count = (edge / step).ceil().max(1.0) as usize;
            for part in 0..count {
                points.push(self.at(self.marks[index] + edge * part as f64 / count as f64));
            }
        }
        if !self.closed {
            points.push(*self.points.last().unwrap_or(&Vec2::ZERO));
        }
        Path::new(points, self.closed).unwrap_or_else(|| self.clone())
    }
}

fn vec2(value: &Value) -> Option<Vec2> {
    let array = value.as_array()?;
    Some(Vec2::new(
        array.first()?.as_f64()?,
        array.get(1).and_then(Value::as_f64).unwrap_or(0.0),
    ))
}

/// A mask path JSON (`{closed, vertices: [{position, inHandle, outHandle}]}`,
/// handles absolute) flattened into polylines.
fn flatten(value: &Value) -> Vec<Path> {
    if let Value::Array(items) = value {
        return items.iter().flat_map(flatten).collect();
    }
    let Some(vertices) = value.get("vertices").and_then(Value::as_array) else {
        return Vec::new();
    };
    let closed = value.get("closed").and_then(Value::as_bool).unwrap_or(true);
    let knots: Vec<(Vec2, Vec2, Vec2)> = vertices
        .iter()
        .filter_map(|vertex| {
            let position = vertex
                .get("position")
                .or_else(|| vertex.get("point"))
                .and_then(vec2)?;
            let handle = |key: &str| vertex.get(key).and_then(vec2).unwrap_or(position);
            Some((position, handle("inHandle"), handle("outHandle")))
        })
        .collect();
    if knots.len() < 2 {
        return Vec::new();
    }
    let spans = if closed { knots.len() } else { knots.len() - 1 };
    let mut points = vec![knots[0].0];
    for i in 0..spans {
        let (p0, _, c0) = knots[i];
        let (p3, c1, _) = knots[(i + 1) % knots.len()];
        let straight = c0.distance(p0) < 1e-9 && c1.distance(p3) < 1e-9;
        let steps = if straight { 1 } else { 16 };
        for step in 1..=steps {
            let t = f64::from(step) / f64::from(steps);
            let u = 1.0 - t;
            points.push(
                p0 * (u * u * u)
                    + c0 * (3.0 * u * u * t)
                    + c1 * (3.0 * u * t * t)
                    + p3 * (t * t * t),
            );
        }
    }
    if closed {
        points.pop();
    }
    Path::new(points, closed).into_iter().collect()
}

/// Mask `index` (1-based) of `layer` as polylines (its static or first path).
pub(super) fn mask_paths(layer: &AeLayer, index: usize) -> Vec<Path> {
    let Some(mask) = index.checked_sub(1).and_then(|i| layer.masks.get(i)) else {
        return Vec::new();
    };
    mask.path
        .as_ref()
        .or_else(|| mask.path_keys.first().and_then(|key| key.value.as_ref()))
        .map(flatten)
        .unwrap_or_default()
}

/// Every mask of `layer` as polylines.
pub(super) fn all_mask_paths(layer: &AeLayer) -> Vec<Path> {
    (1..=layer.masks.len())
        .flat_map(|index| mask_paths(layer, index))
        .collect()
}

/// Marching-squares iso-contours of a `width × height` value plane at
/// `threshold`, chained into polylines (plane pixel units).
pub(super) fn contours(
    values: &[f32],
    width: usize,
    height: usize,
    threshold: f32,
) -> Vec<(Vec<Vec2>, bool)> {
    if width < 2 || height < 2 {
        return Vec::new();
    }
    let hk = |x: usize, y: usize| 2 * (y * width + x) as u64;
    let vk = |x: usize, y: usize| 2 * (y * width + x) as u64 + 1;
    let mut position: HashMap<u64, Vec2> = HashMap::new();
    let mut adjacent: HashMap<u64, Vec<u64>> = HashMap::new();
    let v = |x: usize, y: usize| values[y * width + x];
    let lerp = |a: f32, b: f32| {
        if (b - a).abs() > 1e-9 {
            f64::from(((threshold - a) / (b - a)).clamp(0.0, 1.0))
        } else {
            0.5
        }
    };
    for y in 0..height - 1 {
        for x in 0..width - 1 {
            let (a, b, c, d) = (v(x, y), v(x + 1, y), v(x + 1, y + 1), v(x, y + 1));
            let index = u8::from(a > threshold)
                | u8::from(b > threshold) << 1
                | u8::from(c > threshold) << 2
                | u8::from(d > threshold) << 3;
            if index == 0 || index == 15 {
                continue;
            }
            let (fx, fy) = (x as f64, y as f64);
            let edges = [
                (hk(x, y), Vec2::new(fx + 0.5 + lerp(a, b), fy + 0.5)),
                (vk(x + 1, y), Vec2::new(fx + 1.5, fy + 0.5 + lerp(b, c))),
                (hk(x, y + 1), Vec2::new(fx + 0.5 + lerp(d, c), fy + 1.5)),
                (vk(x, y), Vec2::new(fx + 0.5, fy + 0.5 + lerp(a, d))),
            ];
            let pairs: &[(usize, usize)] = match index {
                1 | 14 => &[(3, 0)],
                2 | 13 => &[(0, 1)],
                3 | 12 => &[(3, 1)],
                4 | 11 => &[(1, 2)],
                5 => &[(3, 0), (1, 2)],
                6 | 9 => &[(0, 2)],
                7 | 8 => &[(3, 2)],
                10 => &[(0, 1), (2, 3)],
                _ => &[],
            };
            for &(i, j) in pairs {
                position.insert(edges[i].0, edges[i].1);
                position.insert(edges[j].0, edges[j].1);
                adjacent.entry(edges[i].0).or_default().push(edges[j].0);
                adjacent.entry(edges[j].0).or_default().push(edges[i].0);
            }
        }
    }
    let mut keys: Vec<u64> = adjacent.keys().copied().collect();
    keys.sort_unstable();
    // Open chains start at their ends (degree 1), then closed loops.
    keys.sort_by_key(|key| adjacent[key].len() != 1);
    let mut used: HashSet<(u64, u64)> = HashSet::new();
    let mut out = Vec::new();
    for &start in &keys {
        for &first in &adjacent[&start] {
            if used.contains(&(start.min(first), start.max(first))) {
                continue;
            }
            let mut chain = vec![position[&start]];
            let (mut previous, mut current) = (start, first);
            used.insert((previous.min(current), previous.max(current)));
            let mut closed = false;
            loop {
                chain.push(position[&current]);
                if current == start {
                    closed = true;
                    chain.pop();
                    break;
                }
                let next = adjacent[&current]
                    .iter()
                    .copied()
                    .find(|&n| n != previous && !used.contains(&(current.min(n), current.max(n))));
                let Some(next) = next else {
                    break;
                };
                used.insert((current.min(next), current.max(next)));
                previous = current;
                current = next;
            }
            if chain.len() >= 2 {
                out.push((chain, closed));
            }
        }
    }
    out
}
