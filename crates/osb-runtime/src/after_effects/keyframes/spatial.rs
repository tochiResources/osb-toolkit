//! Spatial motion paths: cubic Bezier segments, arc-length tables and auto
//! tangents.

use osb_ae::Keyframe;

use super::{bez, bez_d, effective_ease, seconds, Ease, LINEAR_SIDE_INFLUENCE};

pub(crate) fn value3(value: &[f64]) -> [f64; 3] {
    [
        value.first().copied().unwrap_or(0.0),
        value.get(1).copied().unwrap_or(0.0),
        value.get(2).copied().unwrap_or(0.0),
    ]
}

pub(crate) fn on_chord(a: [f64; 3], c: [f64; 3], b: [f64; 3]) -> bool {
    let d = [b[0] - a[0], b[1] - a[1], b[2] - a[2]];
    let v = [c[0] - a[0], c[1] - a[1], c[2] - a[2]];
    let dd = d[0] * d[0] + d[1] * d[1] + d[2] * d[2];
    if dd <= 1e-24 {
        // A still segment: only a control point on the key itself keeps it
        // still (a zero tangent), anything else loops away and back.
        return v[0] * v[0] + v[1] * v[1] + v[2] * v[2] <= 1e-24;
    }
    let t = (v[0] * d[0] + v[1] * d[1] + v[2] * d[2]) / dd;
    let off = [v[0] - d[0] * t, v[1] - d[1] * t, v[2] - d[2] * t];
    (0.0..=1.0).contains(&t) && off[0] * off[0] + off[1] * off[1] + off[2] * off[2] <= dd * 1e-18
}

pub(crate) fn chord_at(a: [f64; 3], b: [f64; 3], f: f64) -> [f64; 3] {
    [
        a[0] + (b[0] - a[0]) * f,
        a[1] + (b[1] - a[1]) * f,
        a[2] + (b[2] - a[2]) * f,
    ]
}

const ARC_N: usize = 96;

const GAUSS: [(f64, f64); 5] = [
    (0.0, 0.568_888_888_888_888_9),
    (-0.538_469_310_105_683_1, 0.478_628_670_499_366_5),
    (0.538_469_310_105_683_1, 0.478_628_670_499_366_5),
    (-0.906_179_845_938_664, 0.236_926_885_056_189_1),
    (0.906_179_845_938_664, 0.236_926_885_056_189_1),
];

/// Spatial cubic segment with an arc-length table.
pub(crate) struct SpatialSeg {
    p: [[f64; 3]; 4],
    table: Vec<f64>,
}

impl SpatialSeg {
    pub(crate) fn new(p: [[f64; 3]; 4]) -> SpatialSeg {
        let mut table = Vec::with_capacity(ARC_N + 1);
        table.push(0.0);
        let mut acc = 0.0;
        for i in 1..=ARC_N {
            acc += Self::arc(&p, (i - 1) as f64 / ARC_N as f64, i as f64 / ARC_N as f64);
            table.push(acc);
        }
        SpatialSeg { p, table }
    }

    fn point(p: &[[f64; 3]; 4], u: f64) -> [f64; 3] {
        [
            bez(p[0][0], p[1][0], p[2][0], p[3][0], u),
            bez(p[0][1], p[1][1], p[2][1], p[3][1], u),
            bez(p[0][2], p[1][2], p[2][2], p[3][2], u),
        ]
    }

    fn tangent_len(p: &[[f64; 3]; 4], u: f64) -> f64 {
        (0..3)
            .map(|k| bez_d(p[0][k], p[1][k], p[2][k], p[3][k], u).powi(2))
            .sum::<f64>()
            .sqrt()
    }

    fn arc(p: &[[f64; 3]; 4], a: f64, b: f64) -> f64 {
        let (m, h) = ((a + b) * 0.5, (b - a) * 0.5);
        GAUSS
            .iter()
            .map(|(x, w)| w * Self::tangent_len(p, m + h * x))
            .sum::<f64>()
            * h
    }

    pub(crate) fn length(&self) -> f64 {
        *self.table.last().unwrap_or(&0.0)
    }

    /// The point at arc length `s`, refined with Newton steps on the true
    /// arc length inside its table cell.
    pub(crate) fn at_length(&self, s: f64) -> [f64; 3] {
        let len = self.length();
        if !(len > 0.0 && len.is_finite()) {
            return self.p[0];
        }
        let s = s.clamp(0.0, len);
        let i = self.table.partition_point(|&v| v < s).clamp(1, ARC_N);
        let (Some(&a), Some(&b)) = (self.table.get(i - 1), self.table.get(i)) else {
            return self.p[0];
        };
        let (u0, u1) = ((i - 1) as f64 / ARC_N as f64, i as f64 / ARC_N as f64);
        let mut u = u0 + if b > a { (s - a) / (b - a) } else { 0.0 } * (u1 - u0);
        for _ in 0..4 {
            let d = Self::tangent_len(&self.p, u);
            if d <= 1e-12 {
                break;
            }
            let e = a + Self::arc(&self.p, u0, u) - s;
            u = (u - e / d).clamp(u0, u1);
            if e.abs() <= 1e-12 * len.max(1.0) {
                break;
            }
        }
        Self::point(&self.p, u)
    }
}

fn auto_spatial(keys: &[Keyframe], i: usize) -> ([f64; 3], [f64; 3]) {
    if i >= keys.len() || keys.len() < 2 {
        return ([0.0; 3], [0.0; 3]);
    }
    let a = value3(&keys[i.saturating_sub(1)].value);
    let c = value3(&keys[(i + 1).min(keys.len() - 1)].value);
    let tout = [
        (c[0] - a[0]) / 6.0,
        (c[1] - a[1]) / 6.0,
        (c[2] - a[2]) / 6.0,
    ];
    let p = value3(&keys[i].value);
    let tin = if i > 0 && a == p {
        [0.0; 3]
    } else {
        [-tout[0], -tout[1], -tout[2]]
    };
    let tout = if i + 1 < keys.len() && c == p {
        [0.0; 3]
    } else {
        tout
    };
    (tin, tout)
}

/// Effective spatial tangents of key `i` (auto or stored).
pub fn spatial_tangents(keys: &[Keyframe], i: usize) -> ([f64; 3], [f64; 3]) {
    let Some(key) = keys.get(i) else {
        return ([0.0; 3], [0.0; 3]);
    };
    if key.spatial_auto_bezier {
        auto_spatial(keys, i)
    } else {
        (value3(&key.in_tangent), value3(&key.out_tangent))
    }
}

type SpatialSegment = ([f64; 3], [f64; 3], [[f64; 3]; 4]);

pub(crate) fn spatial_seg_for(keys: &[Keyframe], i: usize) -> Option<SpatialSegment> {
    let a = keys.get(i)?;
    let b = keys.get(i + 1)?;
    let p0 = value3(&a.value);
    let p3 = value3(&b.value);
    let (_, out_t) = spatial_tangents(keys, i);
    let (in_t, _) = spatial_tangents(keys, i + 1);
    let ctrl1 = [p0[0] + out_t[0], p0[1] + out_t[1], p0[2] + out_t[2]];
    let ctrl2 = [p3[0] + in_t[0], p3[1] + in_t[1], p3[2] + in_t[2]];
    Some((p0, p3, [p0, ctrl1, ctrl2, p3]))
}

/// Arc length of spatial segment `i -> i + 1`.
///
/// A straight segment (both control points on the chord, between the keys)
/// runs monotonically along it, so its length is the chord's: only curved
/// segments need the numeric arc-length table.
pub fn spatial_segment_length(keys: &[Keyframe], i: usize) -> f64 {
    spatial_seg_for(keys, i)
        .map(|(p0, p3, ctrl)| {
            if on_chord(p0, ctrl[1], p3) && on_chord(p0, ctrl[2], p3) {
                let d = [p3[0] - p0[0], p3[1] - p0[1], p3[2] - p0[2]];
                (d[0] * d[0] + d[1] * d[1] + d[2] * d[2]).sqrt()
            } else {
                SpatialSeg::new(ctrl).length()
            }
        })
        .unwrap_or(0.0)
}

pub(crate) fn segment_is_curved(keys: &[Keyframe], i: usize) -> bool {
    let Some((p0, p3, ctrl)) = spatial_seg_for(keys, i) else {
        return false;
    };
    !on_chord(p0, ctrl[1], p3) || !on_chord(p0, ctrl[2], p3)
}

pub(crate) fn spatial_value(a: &[f64], b: &[f64], point: [f64; 3], f: f64) -> Vec<f64> {
    let len = a.len().max(b.len());
    (0..len)
        .map(|index| {
            let x = a.get(index).copied().unwrap_or(0.0);
            let y = b.get(index).copied().unwrap_or(0.0);
            if index < 3 {
                point[index]
            } else {
                x + (y - x) * f
            }
        })
        .collect()
}

/// The cubic-bezier easing of segment `i -> i + 1` for one component, when it
/// is not linear. Curved spatial segments return `None`: their motion has to
/// be sampled instead of represented by a single per-axis easing.
pub fn segment_bezier(
    keys: &[Keyframe],
    i: usize,
    dimension: usize,
    spatial: bool,
) -> Option<crate::animations::CubicBezierEasing> {
    let a = keys.get(i)?;
    let b = keys.get(i + 1)?;
    if a.out_interpolation == osb_ae::Interpolation::Hold {
        return None;
    }
    let lin_out = super::side_linear(a.out_interpolation);
    let lin_in = super::side_linear(b.in_interpolation);
    if lin_out && lin_in {
        return None;
    }
    let duration = seconds(b) - seconds(a);
    if duration <= 0.0 {
        return None;
    }
    let is_spatial = spatial && a.value.len() >= 2 && b.value.len() >= 2;
    let (x1, y1, x2, y2) = if is_spatial {
        if segment_is_curved(keys, i) {
            return None;
        }
        let length = spatial_segment_length(keys, i);
        if length <= 1e-12 {
            return None;
        }
        let eo = if lin_out {
            Ease {
                speed: length / duration,
                influence: LINEAR_SIDE_INFLUENCE,
            }
        } else {
            effective_ease(keys, i, 0, true, true)
        };
        let ei = if lin_in {
            Ease {
                speed: length / duration,
                influence: LINEAR_SIDE_INFLUENCE,
            }
        } else {
            effective_ease(keys, i + 1, 0, true, false)
        };
        let i0 = eo.influence.clamp(0.0, 1.0);
        let i1 = ei.influence.clamp(0.0, 1.0);
        (
            i0,
            (eo.speed * duration / length) * i0,
            1.0 - i1,
            1.0 - (ei.speed * duration / length) * i1,
        )
    } else {
        let change = if dimension == 0 && a.value.len() == 4 && b.value.len() == 4 {
            (0..4)
                .map(|d| b.value[d] - a.value[d])
                .max_by(|x, y| x.abs().total_cmp(&y.abs()))
                .unwrap_or(0.0)
        } else {
            b.value.get(dimension).copied().unwrap_or(0.0)
                - a.value.get(dimension).copied().unwrap_or(0.0)
        };
        if change.abs() <= 1e-12 {
            if !lin_out || !lin_in {
                let eo = effective_ease(keys, i, dimension, false, true);
                let ei = effective_ease(keys, i + 1, dimension, false, false);
                if eo.speed == 0.0 && ei.speed == 0.0 {
                    let i0 = eo.influence.clamp(0.0, 1.0);
                    let i1 = ei.influence.clamp(0.0, 1.0);
                    if (i0 - (1.0 - i1)).abs() >= 1e-6 {
                        return Some(crate::animations::CubicBezierEasing::new(
                            i0,
                            i0,
                            1.0 - i1,
                            1.0 - i1,
                        ));
                    }
                }
            }
            return None;
        }
        let eo = if lin_out {
            Ease {
                speed: change / duration,
                influence: LINEAR_SIDE_INFLUENCE,
            }
        } else {
            effective_ease(keys, i, dimension, false, true)
        };
        let ei = if lin_in {
            Ease {
                speed: change / duration,
                influence: LINEAR_SIDE_INFLUENCE,
            }
        } else {
            effective_ease(keys, i + 1, dimension, false, false)
        };
        let i0 = eo.influence.clamp(0.0, 1.0);
        let i1 = ei.influence.clamp(0.0, 1.0);
        (
            i0,
            eo.speed * i0 * duration / change,
            1.0 - i1,
            1.0 - ei.speed * i1 * duration / change,
        )
    };
    if (y1 - x1).abs() < 1e-6 && (y2 - x2).abs() < 1e-6 {
        return None;
    }
    Some(crate::animations::CubicBezierEasing::new(
        x1.clamp(0.0, 1.0),
        y1,
        x2.clamp(0.0, 1.0),
        y2,
    ))
}
