//! Keyframe editing helpers: time reversal/mirroring, key replacement and
//! numeric velocity queries.

use osb_ae::Keyframe;

use super::{evaluate_keys, seconds};

/// Swap a key's incoming and outgoing interpolation, eases and tangents.
pub fn swap_key_sides(key: &mut Keyframe) {
    std::mem::swap(&mut key.in_interpolation, &mut key.out_interpolation);
    std::mem::swap(&mut key.in_speed, &mut key.out_speed);
    std::mem::swap(&mut key.in_influence, &mut key.out_influence);
    std::mem::swap(&mut key.in_tangent, &mut key.out_tangent);
}

fn flip_ease_speeds(key: &mut Keyframe, arc_speed: bool) {
    let along_arc = arc_speed && matches!(key.value.len(), 2 | 3);
    if !along_arc && !key.value.is_empty() {
        for speed in key
            .in_speed
            .iter_mut()
            .chain(&mut key.out_speed)
            .filter(|speed| **speed != 0.0)
        {
            *speed = -*speed;
        }
    }
}

/// Swap a key's sides for playing it backwards in time. Numeric component
/// speeds are signed derivatives and change sign; `arc_speed` marks 2D/3D
/// motion-path or orientation speeds that stay positive.
pub fn mirror_key_sides(key: &mut Keyframe, arc_speed: bool) {
    swap_key_sides(key);
    flip_ease_speeds(key, arc_speed);
}

/// Reverse a run of keys in time within `[first, last]`.
pub fn time_reverse(keys: &mut [Keyframe], arc_speed: bool) {
    let (Some(first), Some(last)) = (keys.first(), keys.last()) else {
        return;
    };
    let (first_time, last_time) = (seconds(first), seconds(last));
    let (first_units, last_units) = (i64::from(first.time_units), i64::from(last.time_units));
    for key in keys.iter_mut() {
        let reversed_units = first_units + last_units - i64::from(key.time_units);
        key.time_units = reversed_units.clamp(i64::from(i32::MIN), i64::from(i32::MAX)) as i32;
        key.time_seconds = first_time + last_time - key.time_seconds;
        mirror_key_sides(key, arc_speed);
    }
    keys.reverse();
}

/// Index of the key exactly at `time_seconds` (within rounding).
pub fn key_at(keys: &[Keyframe], time_seconds: f64) -> Option<usize> {
    keys.iter()
        .position(|key| (seconds(key) - time_seconds).abs() <= 1e-9)
}

/// Insert or replace a key at the same time, keeping its existing
/// interpolation, eases, tangents and flags. Returns its index.
pub fn set_key(keys: &mut Vec<Keyframe>, mut key: Keyframe) -> usize {
    match keys.binary_search_by(|existing| seconds(existing).total_cmp(&seconds(&key))) {
        Ok(index) => {
            let old = &keys[index];
            key.in_interpolation = old.in_interpolation;
            key.out_interpolation = old.out_interpolation;
            key.in_speed.clone_from(&old.in_speed);
            key.in_influence.clone_from(&old.in_influence);
            key.out_speed.clone_from(&old.out_speed);
            key.out_influence.clone_from(&old.out_influence);
            key.temporal_continuous = old.temporal_continuous;
            key.temporal_auto_bezier = old.temporal_auto_bezier;
            key.spatial_continuous = old.spatial_continuous;
            key.spatial_auto_bezier = old.spatial_auto_bezier;
            key.in_tangent.clone_from(&old.in_tangent);
            key.out_tangent.clone_from(&old.out_tangent);
            key.roving = old.roving;
            key.label = old.label;
            key.time_units = old.time_units;
            keys[index] = key;
            index
        }
        Err(index) => {
            keys.insert(index, key);
            index
        }
    }
}

/// Numeric velocity (units/s per dimension) at `time_seconds` by central
/// difference.
pub fn velocity(keys: &[Keyframe], time_seconds: f64, spatial: bool) -> Vec<f64> {
    let h = 0.001;
    let (Some(a), Some(b)) = (
        evaluate_keys(keys, time_seconds - h, spatial),
        evaluate_keys(keys, time_seconds + h, spatial),
    ) else {
        return Vec::new();
    };
    let dt = 2.0 * h;
    let len = a.len().min(b.len());
    (0..len).map(|i| (b[i] - a[i]) / dt).collect()
}

/// Speed (magnitude of velocity).
pub fn speed(keys: &[Keyframe], time_seconds: f64, spatial: bool) -> f64 {
    velocity(keys, time_seconds, spatial)
        .iter()
        .map(|v| v * v)
        .sum::<f64>()
        .sqrt()
}
