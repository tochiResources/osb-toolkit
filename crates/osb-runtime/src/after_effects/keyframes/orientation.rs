//! After Effects 3D Orientation interpolation: keyed rotations move along the
//! shortest arc with spherical interpolation, written back as angles.

use osb_ae::{Interpolation, Keyframe};

use super::{ease_progress, seconds, segment_value, side_linear, Ease};

/// Unit quaternion `[w, x, y, z]` of orientation angles in degrees.
fn orientation_quat(o: [f64; 3]) -> [f64; 4] {
    let half = |d: f64| (d.to_radians() * 0.5).sin_cos();
    let (sx, cx) = half(o[0]);
    let (sy, cy) = half(o[1]);
    let (sz, cz) = half(o[2]);
    let (w, x, y, z) = (cx * cy, sx * cy, cx * sy, sx * sy);
    [
        w * cz - z * sz,
        x * cz + y * sz,
        y * cz - x * sz,
        z * cz + w * sz,
    ]
}

fn quat_matrix(q: [f64; 4]) -> [[f64; 3]; 3] {
    let [w, x, y, z] = q;
    [
        [
            1.0 - 2.0 * (y * y + z * z),
            2.0 * (x * y - z * w),
            2.0 * (x * z + y * w),
        ],
        [
            2.0 * (x * y + z * w),
            1.0 - 2.0 * (x * x + z * z),
            2.0 * (y * z - x * w),
        ],
        [
            2.0 * (x * z - y * w),
            2.0 * (y * z + x * w),
            1.0 - 2.0 * (x * x + y * y),
        ],
    ]
}

fn orientation_angles(m: &[[f64; 3]; 3]) -> [f64; 3] {
    let sy = m[0][2].clamp(-1.0, 1.0);
    let cy = m[0][0].hypot(m[0][1]);
    let y = sy.atan2(cy);
    let (x, z) = if cy > 1e-9 {
        ((-m[1][2]).atan2(m[2][2]), (-m[0][1]).atan2(m[0][0]))
    } else {
        (m[2][1].atan2(m[1][1]), 0.0)
    };
    [x.to_degrees(), y.to_degrees(), z.to_degrees()]
}

/// Angle (degrees, 0..=180) of the shortest rotation between two Orientations.
pub fn orientation_arc_deg(a: [f64; 3], b: [f64; 3]) -> f64 {
    let (p, q) = (orientation_quat(a), orientation_quat(b));
    let d = (p[0] * q[0] + p[1] * q[1] + p[2] * q[2] + p[3] * q[3])
        .abs()
        .clamp(0.0, 1.0);
    let arc = 2.0 * d.acos().to_degrees();
    if arc.is_finite() {
        arc
    } else {
        0.0
    }
}

/// Orientation between two Orientations at fraction `t`: spherical
/// interpolation along the shortest arc, written as angles in `[0, 360)`.
pub fn orientation_slerp(a: [f64; 3], b: [f64; 3], t: f64) -> [f64; 3] {
    let blend = [
        a[0] + (b[0] - a[0]) * t,
        a[1] + (b[1] - a[1]) * t,
        a[2] + (b[2] - a[2]) * t,
    ];
    if !t.is_finite() || !blend.iter().all(|v| v.is_finite()) {
        return a;
    }
    let p = orientation_quat(a);
    let mut q = orientation_quat(b);
    let mut d = p[0] * q[0] + p[1] * q[1] + p[2] * q[2] + p[3] * q[3];
    if d < 0.0 {
        q = q.map(|c| -c);
        d = -d;
    }
    let d = d.clamp(-1.0, 1.0);
    let (ka, kb) = if d > 1.0 - 1e-12 {
        (1.0 - t, t)
    } else {
        let om = d.acos();
        let s = om.sin();
        (((1.0 - t) * om).sin() / s, (t * om).sin() / s)
    };
    let mut r = [0.0; 4];
    for (i, c) in r.iter_mut().enumerate() {
        *c = ka * p[i] + kb * q[i];
    }
    let n = r.iter().map(|c| c * c).sum::<f64>().sqrt();
    if !(n > 1e-12 && n.is_finite()) {
        return a;
    }
    let e = orientation_angles(&quat_matrix(r.map(|c| c / n)));
    let wrap = |v: f64| {
        let w = v.rem_euclid(360.0);
        if w >= 360.0 - 1e-9 || w.abs() < 1e-9 {
            0.0
        } else {
            w
        }
    };
    [wrap(e[0]), wrap(e[1]), wrap(e[2])]
}

/// Evaluate 3D Orientation keyframes at `time_seconds`: the temporal ease
/// chooses the progress and the rotation moves along the shortest arc.
pub fn evaluate_orientation(keys: &[Keyframe], time_seconds: f64) -> Option<Vec<f64>> {
    let first = keys.first()?;
    if keys.len() == 1 || time_seconds <= seconds(first) {
        return Some(first.value.to_vec());
    }
    let last = keys.last()?;
    if time_seconds >= seconds(last) {
        return Some(last.value.to_vec());
    }
    let i = keys
        .partition_point(|key| seconds(key) <= time_seconds)
        .saturating_sub(1)
        .min(keys.len() - 2);
    let (a, b) = (&keys[i], &keys[i + 1]);
    if a.value.len() != 3 || b.value.len() != 3 {
        return Some(segment_value(keys, i, time_seconds, false));
    }
    if a.out_interpolation == Interpolation::Hold {
        return Some(a.value.to_vec());
    }
    let t0 = seconds(a);
    let t1 = seconds(b);
    let duration = (t1 - t0).max(1e-12);
    let x = ((time_seconds - t0) / duration).clamp(0.0, 1.0);
    if x <= 0.0 {
        return Some(a.value.to_vec());
    }
    let va = [a.value[0], a.value[1], a.value[2]];
    let vb = [b.value[0], b.value[1], b.value[2]];
    let lin_out = side_linear(a.out_interpolation);
    let lin_in = side_linear(b.in_interpolation);
    let arc = orientation_arc_deg(va, vb);
    let f = if lin_out && lin_in || arc <= 1e-9 {
        x
    } else {
        let side = |j: usize, out: bool| -> Ease {
            let Some(k) = keys.get(j) else {
                return Ease {
                    speed: arc / duration,
                    influence: super::LINEAR_SIDE_INFLUENCE,
                };
            };
            if if out { lin_out } else { lin_in } {
                return Ease {
                    speed: arc / duration,
                    influence: super::LINEAR_SIDE_INFLUENCE,
                };
            }
            if k.temporal_auto_bezier && j > 0 && j + 1 < keys.len() {
                let span = (seconds(&keys[j + 1]) - seconds(&keys[j - 1])).max(1e-12);
                let (p, n) = (&keys[j - 1].value, &keys[j + 1].value);
                if p.len() >= 3 && n.len() >= 3 {
                    let p = [p[0], p[1], p[2]];
                    let n = [n[0], n[1], n[2]];
                    return Ease {
                        speed: orientation_arc_deg(p, n) / span,
                        influence: super::LINEAR_SIDE_INFLUENCE,
                    };
                }
                return Ease {
                    speed: arc / duration,
                    influence: super::LINEAR_SIDE_INFLUENCE,
                };
            }
            let speeds = if out { &k.out_speed } else { &k.in_speed };
            let influences = if out {
                &k.out_influence
            } else {
                &k.in_influence
            };
            Ease {
                speed: speeds.first().copied().unwrap_or(0.0),
                influence: influences
                    .first()
                    .copied()
                    .unwrap_or(super::LINEAR_SIDE_INFLUENCE),
            }
        };
        let (eo, ei) = (side(i, true), side(i + 1, false));
        ease_progress(
            eo.speed * duration / arc,
            eo.influence,
            ei.speed * duration / arc,
            ei.influence,
            x,
        )
    };
    let f = if f.is_finite() { f } else { x };
    let o = orientation_slerp(va, vb, f);
    Some(o.to_vec())
}
