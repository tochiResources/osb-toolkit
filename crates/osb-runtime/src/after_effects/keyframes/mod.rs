//! After Effects keyframe evaluation: per-side interpolation, per-dimension
//! speed/influence eases, auto-Bezier slopes, spatial motion paths with
//! arc-length sampling and roving retiming.
//!
//! The behaviour and formulas follow After Effects' observed Keyframe Velocity
//! and Graph Editor semantics (with reference to the MIT OR Apache-2.0
//! `effectcraft-keyframe` implementation; see `THIRD_PARTY_NOTICES.md`).

use osb_ae::{Interpolation, Keyframe};

pub mod helpers;
pub mod orientation;
mod spatial;

pub use helpers::{
    key_at, mirror_key_sides, set_key, speed, swap_key_sides, time_reverse, velocity,
};
pub use orientation::{evaluate_orientation, orientation_arc_deg, orientation_slerp};
pub use spatial::spatial_tangents;
pub(crate) use spatial::{
    chord_at, has_curved_spatial_segment, on_chord, segment_bezier, spatial_seg_for,
    spatial_segment_length, spatial_value, value3, SpatialSeg,
};

/// Influence of a linear key side in a segment whose other side is eased: the
/// side keeps the segment's average speed with a 16.67% influence.
pub const LINEAR_SIDE_INFLUENCE: f64 = 1.0 / 6.0;

/// Temporal ease on one side of a key: speed in value units per second and
/// influence as a fraction of the adjacent segment duration.
#[derive(Debug, Clone, Copy, PartialEq, Default)]
pub struct Ease {
    pub speed: f64,
    pub influence: f64,
}

impl Ease {
    /// Easy Ease: zero speed, 33.33% influence.
    pub const EASY: Ease = Ease {
        speed: 0.0,
        influence: 1.0 / 3.0,
    };
}

pub(super) fn bez(p0: f64, p1: f64, p2: f64, p3: f64, u: f64) -> f64 {
    let v = 1.0 - u;
    v * v * v * p0 + 3.0 * v * v * u * p1 + 3.0 * v * u * u * p2 + u * u * u * p3
}

pub(super) fn bez_d(p0: f64, p1: f64, p2: f64, p3: f64, u: f64) -> f64 {
    let v = 1.0 - u;
    3.0 * v * v * (p1 - p0) + 6.0 * v * u * (p2 - p1) + 3.0 * u * u * (p3 - p2)
}

/// Solves `bez(x0..x3, u) = x` for `u` in `0..1` (monotone x curve).
fn solve_u(x0: f64, x1: f64, x2: f64, x3: f64, x: f64) -> f64 {
    if x <= x0 {
        return 0.0;
    }
    if x >= x3 {
        return 1.0;
    }
    if x1 == x3 && x2 == x0 {
        let progress = (x - x0) / (x3 - x0);
        return 0.5 + ((progress - 0.5) * 0.25).cbrt();
    }
    let mut u = (x - x0) / (x3 - x0);
    for _ in 0..8 {
        let f = bez(x0, x1, x2, x3, u) - x;
        let d = bez_d(x0, x1, x2, x3, u);
        if d.abs() < 1e-12 {
            break;
        }
        if (f / d).abs() < 1e-12 {
            return u;
        }
        let next = u - f / d;
        if !(0.0..=1.0).contains(&next) {
            break;
        }
        u = next;
    }
    let (mut lo, mut hi) = (0.0, 1.0);
    for _ in 0..60 {
        let mid = (lo + hi) * 0.5;
        if bez(x0, x1, x2, x3, mid) < x {
            lo = mid;
        } else {
            hi = mid;
        }
    }
    (lo + hi) * 0.5
}

/// Fraction of progress `0..1` through a 1D Bezier temporal segment whose value
/// goes from 0 to 1, with normalised out/in speeds (speed * duration / change)
/// and influences.
pub fn ease_progress(out_speed_n: f64, out_inf: f64, in_speed_n: f64, in_inf: f64, x: f64) -> f64 {
    // The time handles may cross; AE keeps both influences, rescaling them
    // changes the ease.
    let (i0, i1) = (out_inf.clamp(0.0, 1.0), in_inf.clamp(0.0, 1.0));
    let u = solve_u(0.0, i0, 1.0 - i1, 1.0, x.clamp(0.0, 1.0));
    bez(0.0, out_speed_n * i0, 1.0 - in_speed_n * i1, 1.0, u)
}

pub(super) fn seconds(key: &Keyframe) -> f64 {
    key.time_seconds
}

/// Whether a key side behaves linearly; a Hold in-side shapes the incoming
/// segment like a linear side, while an out-side Hold is checked by callers.
pub(super) fn side_linear(interp: Interpolation) -> bool {
    interp != Interpolation::Bezier
}

fn stored_ease(key: &Keyframe, out: bool, d: usize) -> Ease {
    let speeds = if out { &key.out_speed } else { &key.in_speed };
    let influences = if out {
        &key.out_influence
    } else {
        &key.in_influence
    };
    let speed = speeds.get(d).or(speeds.first()).copied().unwrap_or(0.0);
    let influence = influences
        .get(d)
        .or(influences.first())
        .copied()
        .unwrap_or(LINEAR_SIDE_INFLUENCE);
    Ease { speed, influence }
}

pub(super) fn effective_ease(
    keys: &[Keyframe],
    i: usize,
    d: usize,
    spatial: bool,
    out: bool,
) -> Ease {
    let Some(key) = keys.get(i) else {
        return Ease::default();
    };
    if key.temporal_auto_bezier && i > 0 && i + 1 < keys.len() {
        let dt = (seconds(&keys[i + 1]) - seconds(&keys[i - 1])).max(1e-12);
        let slope = if spatial {
            let a = value3(&keys[i - 1].value);
            let c = value3(&keys[i + 1].value);
            ((c[0] - a[0]).powi(2) + (c[1] - a[1]).powi(2) + (c[2] - a[2]).powi(2)).sqrt() / dt
        } else {
            let a = keys[i - 1].value.get(d).copied().unwrap_or(0.0);
            let c = keys[i + 1].value.get(d).copied().unwrap_or(0.0);
            (c - a) / dt
        };
        return Ease {
            speed: slope,
            influence: LINEAR_SIDE_INFLUENCE,
        };
    }
    stored_ease(key, out, d)
}

/// Evaluate a keyframed stream at `time_seconds`, returning its value components.
pub fn evaluate_stream(stream: &osb_ae::Stream, time_seconds: f64) -> Option<Vec<f64>> {
    if stream.animated && !stream.keyframes.is_empty() {
        let retimed = stream.keyframes.iter().any(|key| key.roving).then(|| {
            let mut keys = stream.keyframes.clone();
            retime_roving(&mut keys, stream.spatial);
            keys
        });
        let keys = retimed.as_deref().unwrap_or(&stream.keyframes);
        return evaluate_keys(keys, time_seconds, stream.spatial);
    }
    if !stream.static_value.is_empty() {
        return Some(stream.static_value.clone());
    }
    None
}

/// Evaluate keyframes at `time_seconds`. `spatial` selects motion-path
/// semantics for 2D/3D values.
pub fn evaluate_keys(keys: &[Keyframe], time_seconds: f64, spatial: bool) -> Option<Vec<f64>> {
    let first = keys.first()?;
    if keys.len() == 1 || time_seconds <= seconds(first) {
        return Some(first.value.clone());
    }
    let last = keys.last()?;
    if time_seconds >= seconds(last) {
        return Some(last.value.clone());
    }
    let index = keys
        .partition_point(|key| seconds(key) <= time_seconds)
        .saturating_sub(1)
        .min(keys.len() - 2);
    Some(segment_value(keys, index, time_seconds, spatial))
}

/// Value inside segment `i -> i + 1` at `time_seconds`.
pub fn segment_value(keys: &[Keyframe], i: usize, time_seconds: f64, spatial: bool) -> Vec<f64> {
    let Some(a) = keys.get(i) else {
        return Vec::new();
    };
    let Some(b) = keys.get(i + 1) else {
        return a.value.clone();
    };
    if a.out_interpolation == Interpolation::Hold {
        return a.value.clone();
    }
    let t0 = seconds(a);
    let t1 = seconds(b);
    let duration = (t1 - t0).max(1e-12);
    let x = ((time_seconds - t0) / duration).clamp(0.0, 1.0);
    let lin_out = side_linear(a.out_interpolation);
    let lin_in = side_linear(b.in_interpolation);
    let is_spatial = spatial && a.value.len() >= 2 && b.value.len() >= 2;
    if is_spatial {
        let Some((p0, p3, ctrl)) = spatial_seg_for(keys, i) else {
            return a.value.clone();
        };
        let straight = on_chord(p0, ctrl[1], p3) && on_chord(p0, ctrl[2], p3);
        if straight && lin_out && lin_in {
            let point = chord_at(p0, p3, x);
            return spatial_value(&a.value, &b.value, point, x);
        }
        let seg = SpatialSeg::new(ctrl);
        let len = seg.length();
        let f = if lin_out && lin_in || len <= 1e-12 {
            x
        } else {
            let eo = if lin_out {
                Ease {
                    speed: len / duration,
                    influence: LINEAR_SIDE_INFLUENCE,
                }
            } else {
                effective_ease(keys, i, 0, true, true)
            };
            let ei = if lin_in {
                Ease {
                    speed: len / duration,
                    influence: LINEAR_SIDE_INFLUENCE,
                }
            } else {
                effective_ease(keys, i + 1, 0, true, false)
            };
            ease_progress(
                eo.speed * duration / len,
                eo.influence,
                ei.speed * duration / len,
                ei.influence,
                x,
            )
        };
        let point = if straight {
            chord_at(p0, p3, f)
        } else {
            seg.at_length(f * len)
        };
        return spatial_value(&a.value, &b.value, point, f);
    }
    if lin_out && lin_in {
        return lerp_values(&a.value, &b.value, x);
    }
    if a.value.is_empty() || a.value.len() != b.value.len() {
        let eo = if lin_out {
            Ease {
                speed: 1.0 / duration,
                influence: LINEAR_SIDE_INFLUENCE,
            }
        } else {
            effective_ease(keys, i, 0, false, true)
        };
        let ei = if lin_in {
            Ease {
                speed: 1.0 / duration,
                influence: LINEAR_SIDE_INFLUENCE,
            }
        } else {
            effective_ease(keys, i + 1, 0, false, false)
        };
        let f = ease_progress(
            eo.speed * duration,
            eo.influence,
            ei.speed * duration,
            ei.influence,
            x,
        );
        return lerp_values(&a.value, &b.value, f);
    }
    let mut out = Vec::with_capacity(a.value.len());
    for d in 0..a.value.len() {
        let ca = a.value[d];
        let cb = b.value[d];
        let dv = cb - ca;
        let eo = if lin_out {
            Ease {
                speed: dv / duration,
                influence: LINEAR_SIDE_INFLUENCE,
            }
        } else {
            effective_ease(keys, i, d, false, true)
        };
        let ei = if lin_in {
            Ease {
                speed: dv / duration,
                influence: LINEAR_SIDE_INFLUENCE,
            }
        } else {
            effective_ease(keys, i + 1, d, false, false)
        };
        let i0 = eo.influence.clamp(0.0, 1.0);
        let i1 = ei.influence.clamp(0.0, 1.0);
        let u = solve_u(0.0, i0, 1.0 - i1, 1.0, x);
        let v = bez(
            ca,
            ca + eo.speed * i0 * duration,
            cb - ei.speed * i1 * duration,
            cb,
            u,
        );
        out.push(v);
    }
    out
}

fn lerp_values(a: &[f64], b: &[f64], t: f64) -> Vec<f64> {
    let len = a.len().max(b.len());
    (0..len)
        .map(|index| {
            let x = a.get(index).copied().unwrap_or(0.0);
            let y = b.get(index).copied().unwrap_or(0.0);
            x + (y - x) * t
        })
        .collect()
}

/// Re-time roving keyframes: each run of roving keys between two fixed keys
/// gets times proportional to the motion-path length, so the layer moves
/// through them at constant speed. The first and last keys never rove.
pub fn retime_roving(keys: &mut [Keyframe], spatial: bool) -> bool {
    let n = keys.len();
    if n < 3 {
        for key in keys.iter_mut() {
            key.roving = false;
        }
        return false;
    }
    keys[0].roving = false;
    keys[n - 1].roving = false;
    if !keys.iter().any(|key| key.roving) {
        return false;
    }
    let mut changed = false;
    let mut a = 0;
    while a < n - 1 {
        let Some(b) = (a + 1..n).find(|&j| !keys[j].roving) else {
            break;
        };
        if b > a + 1 {
            let mut acc = vec![0.0];
            for i in a..b {
                let len = if spatial && keys[i].value.len() >= 2 {
                    spatial_segment_length(keys, i)
                } else {
                    let x = &keys[i].value;
                    let y = &keys[i + 1].value;
                    let len = x.len().max(y.len());
                    (0..len)
                        .map(|d| {
                            let p = x.get(d).copied().unwrap_or(0.0);
                            let q = y.get(d).copied().unwrap_or(0.0);
                            (q - p) * (q - p)
                        })
                        .sum::<f64>()
                        .sqrt()
                };
                acc.push(acc.last().copied().unwrap_or(0.0) + len);
            }
            let total = acc.last().copied().unwrap_or(0.0);
            let (t0, t1) = (seconds(&keys[a]), seconds(&keys[b]));
            for offset in 0..b - a - 1 {
                let i = a + 1 + offset;
                let f = if total > 1e-9 {
                    acc[offset + 1] / total
                } else {
                    (offset + 1) as f64 / (b - a) as f64
                };
                let mut new_time = t0 + (t1 - t0) * f;
                let lo = seconds(&keys[i - 1]);
                let hi = t1;
                if lo <= hi {
                    new_time = new_time.clamp(lo, hi);
                }
                if (new_time - keys[i].time_seconds).abs() > 1e-12 {
                    if keys[i].time_seconds.abs() > 1e-12 {
                        let ratio = keys[i].time_units as f64 / keys[i].time_seconds;
                        keys[i].time_units = (new_time * ratio).round() as i32;
                    }
                    keys[i].time_seconds = new_time;
                    changed = true;
                }
                keys[i].in_interpolation = Interpolation::Linear;
                keys[i].out_interpolation = Interpolation::Linear;
            }
        }
        a = b;
    }
    changed
}

#[cfg(test)]
mod tests;
