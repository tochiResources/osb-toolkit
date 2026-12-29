#[allow(unused_imports)]
use super::*;

/// Keeps the first and last key and every key at least `step` after the last
/// kept one.
pub(super) fn decimate<T>(keys: Vec<Keyframe<T>>, step: f64) -> Vec<Keyframe<T>> {
    if keys.len() <= 2 || step <= 0.0 {
        return keys;
    }
    let last = keys.len() - 1;
    let mut out: Vec<Keyframe<T>> = Vec::with_capacity(keys.len());
    for (index, key) in keys.into_iter().enumerate() {
        let due = out
            .last()
            .is_none_or(|kept| key.time - kept.time >= step - 1e-6);
        if index == last || due {
            out.push(key);
        }
    }
    out
}

/// Smooths `keys` with a One Euro filter, forward then backward (zero phase),
/// keeping the first and last value.
pub(super) fn smooth<T: Interpolate, F: Fn(&T, &T) -> f64>(
    keys: &mut [Keyframe<T>],
    smoothing: &MotionSmoothing,
    distance: &F,
) {
    if keys.len() <= 2 {
        return;
    }
    let alpha = |cutoff: f64, seconds: f64| {
        let tau = 1.0 / (std::f64::consts::TAU * cutoff.max(1e-6));
        1.0 / (1.0 + tau / seconds)
    };
    let pass = |values: Vec<(f64, T)>| -> Vec<T> {
        let mut out: Vec<T> = Vec::with_capacity(values.len());
        let mut speed = 0.0f64;
        for (index, (time, value)) in values.iter().enumerate() {
            if index == 0 {
                out.push(value.clone());
                continue;
            }
            let seconds = ((time - values[index - 1].0).abs() / 1000.0).max(1e-6);
            let raw = distance(value, &values[index - 1].1) / seconds;
            speed += (raw - speed) * alpha(smoothing.derivative_cutoff, seconds);
            let cutoff = smoothing.min_cutoff + smoothing.beta.max(0.0) * speed;
            let filtered = T::lerp(&out[index - 1], value, alpha(cutoff, seconds));
            out.push(filtered);
        }
        out
    };
    let (first, last) = (keys[0].value.clone(), keys[keys.len() - 1].value.clone());
    let forward = pass(
        keys.iter()
            .map(|key| (key.time, key.value.clone()))
            .collect(),
    );
    let backward = pass(
        keys.iter()
            .zip(forward)
            .rev()
            .map(|(key, value)| (key.time, value))
            .collect(),
    );
    for (key, value) in keys.iter_mut().zip(backward.into_iter().rev()) {
        key.value = value;
    }
    let count = keys.len();
    keys[0].value = first;
    keys[count - 1].value = last;
}

/// The largest error of the keys strictly between `a` and `b` against the
/// segment `a -> b` shaped by `easing`.
pub(super) fn segment_error<T: Interpolate, F: Fn(&T, &T) -> f64>(
    keys: &[Keyframe<T>],
    a: usize,
    b: usize,
    easing: OsbEasing,
    distance: &F,
    limit: f64,
) -> f64 {
    let (ta, tb) = (keys[a].time, keys[b].time);
    let span = tb - ta;
    let mut error = 0.0f64;
    for key in &keys[a + 1..b] {
        let t = if span == 0.0 {
            0.0
        } else {
            (key.time - ta) / span
        };
        let eased = easing.apply(t as f32) as f64;
        let value = T::lerp(&keys[a].value, &keys[b].value, eased);
        error = error.max(distance(&key.value, &value));
        if error > limit {
            break;
        }
    }
    error
}

pub(super) fn keep<T>(keys: Vec<Keyframe<T>>, kept: &[bool]) -> Vec<Keyframe<T>> {
    keys.into_iter()
        .zip(kept)
        .filter(|(_, keep)| **keep)
        .map(|(key, _)| key)
        .collect()
}

pub(super) fn douglas_peucker<T: Interpolate, F: Fn(&T, &T) -> f64>(
    keys: Vec<Keyframe<T>>,
    tolerance: f64,
    distance: &F,
) -> Vec<Keyframe<T>> {
    if keys.len() <= 2 {
        return keys;
    }
    let last = keys.len() - 1;
    let mut kept = vec![false; keys.len()];
    kept[0] = true;
    kept[last] = true;
    let mut stack = vec![(0usize, last)];
    while let Some((a, b)) = stack.pop() {
        if b <= a + 1 {
            continue;
        }
        let (ta, tb) = (keys[a].time, keys[b].time);
        let mut worst = (0.0f64, a);
        for (index, key) in keys.iter().enumerate().take(b).skip(a + 1) {
            let t = if tb == ta {
                0.0
            } else {
                (key.time - ta) / (tb - ta)
            };
            let value = T::lerp(&keys[a].value, &keys[b].value, t);
            let error = distance(&key.value, &value);
            if error > worst.0 {
                worst = (error, index);
            }
        }
        if worst.0 > tolerance {
            kept[worst.1] = true;
            stack.push((a, worst.1));
            stack.push((worst.1, b));
        }
    }
    keep(keys, &kept)
}

pub(super) fn visvalingam<T: Interpolate, F: Fn(&T, &T) -> f64>(
    keys: Vec<Keyframe<T>>,
    tolerance: f64,
    distance: &F,
) -> Vec<Keyframe<T>> {
    let count = keys.len();
    if count <= 2 {
        return keys;
    }
    // Linked list over the kept keys; the cost of dropping a key is the error of
    // every original key between its kept neighbours against their segment.
    let mut prev: Vec<usize> = (0..count).map(|i| i.saturating_sub(1)).collect();
    let mut next: Vec<usize> = (0..count).map(|i| (i + 1).min(count - 1)).collect();
    let mut kept = vec![true; count];
    let cost = |prev: usize, next: usize| {
        segment_error(&keys, prev, next, OsbEasing::None, distance, f64::INFINITY)
    };
    let mut costs: Vec<f64> = (0..count)
        .map(|i| {
            if i == 0 || i == count - 1 {
                f64::INFINITY
            } else {
                cost(i - 1, i + 1)
            }
        })
        .collect();
    while let Some((index, &least)) = costs
        .iter()
        .enumerate()
        .filter(|(i, _)| kept[*i])
        .min_by(|a, b| a.1.total_cmp(b.1))
    {
        if least > tolerance || !least.is_finite() {
            break;
        }
        kept[index] = false;
        costs[index] = f64::INFINITY;
        let (p, n) = (prev[index], next[index]);
        next[p] = n;
        prev[n] = p;
        if p != 0 {
            costs[p] = cost(prev[p], n);
        }
        if n != count - 1 {
            costs[n] = cost(p, next[n]);
        }
    }
    keep(keys, &kept)
}

/// The fewest keys whose linear segments keep every sample within `tolerance`.
///
/// A segment `i -> j` is feasible when every sample between them is within
/// tolerance of it. Its slope must lie inside the cone each sample's tolerance
/// band spans from `i`; per component that cone is an interval, so the running
/// intersection rejects most segments in O(1) and ends the scan from `i` once it
/// is empty (the per-component bound is necessary for any `distance` at least
/// as large as the largest component deviation). A slope inside the inner cone
/// (tolerance / sqrt(dimensions)) is feasible for any `distance` at most the
/// Euclidean one; the slopes between the cones are checked exactly. A shortest
/// path over the feasible segments picks the keys.
pub(super) fn optimal<T: Interpolate, F: Fn(&T, &T) -> f64>(
    keys: Vec<Keyframe<T>>,
    tolerance: f64,
    distance: &F,
) -> Vec<Keyframe<T>> {
    let count = keys.len();
    if count <= 2 {
        return keys;
    }
    let dimensions = (0..)
        .take_while(|index| keys[0].value.component(*index).is_some())
        .count();
    if dimensions == 0 {
        return douglas_peucker(keys, tolerance, distance);
    }
    let component = |key: usize, index: usize| keys[key].value.component(index).unwrap_or(0.0);
    let mut hops = vec![usize::MAX; count];
    let mut from = vec![0usize; count];
    hops[0] = 0;
    let inner_tolerance = tolerance / (dimensions as f64).sqrt();
    let (mut low, mut high) = (vec![0.0f64; dimensions], vec![0.0f64; dimensions]);
    let (mut inner_low, mut inner_high) = (vec![0.0f64; dimensions], vec![0.0f64; dimensions]);
    for i in 0..count - 1 {
        // A key no closer than the last key's best path cannot shorten it.
        if hops[i] == usize::MAX || hops[i].saturating_add(1) >= hops[count - 1] {
            continue;
        }
        low.fill(f64::NEG_INFINITY);
        high.fill(f64::INFINITY);
        inner_low.fill(f64::NEG_INFINITY);
        inner_high.fill(f64::INFINITY);
        for j in i + 1..count {
            let span = keys[j].time - keys[i].time;
            let within = |low: &[f64], high: &[f64]| {
                (0..dimensions).all(|d| {
                    let slope = (component(j, d) - component(i, d)) / span;
                    slope >= low[d] - 1e-12 && slope <= high[d] + 1e-12
                })
            };
            let feasible = j == i + 1
                || (span > 0.0
                    && within(&low, &high)
                    && (within(&inner_low, &inner_high)
                        || segment_error(&keys, i, j, OsbEasing::None, distance, tolerance)
                            <= tolerance));
            if feasible && hops[i] + 1 < hops[j] {
                hops[j] = hops[i] + 1;
                from[j] = i;
            }
            if span <= 0.0 {
                continue;
            }
            let mut open = true;
            for d in 0..dimensions {
                let offset = component(j, d) - component(i, d);
                low[d] = low[d].max((offset - tolerance) / span);
                high[d] = high[d].min((offset + tolerance) / span);
                inner_low[d] = inner_low[d].max((offset - inner_tolerance) / span);
                inner_high[d] = inner_high[d].min((offset + inner_tolerance) / span);
                open &= low[d] <= high[d] + 1e-12;
            }
            if !open {
                break;
            }
        }
    }
    let mut kept = vec![false; count];
    let mut at = count - 1;
    kept[at] = true;
    while at != 0 {
        at = from[at];
        kept[at] = true;
    }
    keep(keys, &kept)
}

pub(super) fn easing_fit<T: Interpolate, F: Fn(&T, &T) -> f64>(
    keys: Vec<Keyframe<T>>,
    tolerance: f64,
    distance: &F,
) -> Vec<Keyframe<T>> {
    let count = keys.len();
    if count <= 2 {
        return keys;
    }
    let fit = |a: usize, b: usize| {
        easings()
            .find(|easing| segment_error(&keys, a, b, *easing, distance, tolerance) <= tolerance)
    };
    let mut kept = vec![false; count];
    let mut easings_at = vec![OsbEasing::None; count];
    let mut a = 0;
    kept[0] = true;
    while a < count - 1 {
        // Fits are not monotonic in the span (a long eased run can fit where a
        // short piece of it does not), so try doubling spans and the rest of the
        // channel, then binary search above the longest one that fits.
        let remaining = count - 1 - a;
        let mut lengths: Vec<usize> = std::iter::successors(Some(2usize), |l| l.checked_mul(2))
            .take_while(|l| *l < remaining)
            .collect();
        lengths.push(remaining);
        let mut good = (a + 1, OsbEasing::None);
        let mut high = None;
        for length in lengths.iter().rev() {
            if let Some(easing) = fit(a, a + length) {
                good = (a + length, easing);
                break;
            }
            high = Some(a + length);
        }
        if let Some(mut high) = high {
            let mut low = good.0;
            while high - low > 1 {
                let mid = (low + high) / 2;
                match fit(a, mid) {
                    Some(easing) => {
                        good = (mid, easing);
                        low = mid;
                    }
                    None => high = mid,
                }
            }
        }
        easings_at[a] = good.1;
        kept[good.0] = true;
        a = good.0;
    }
    let mut out = keep(
        keys.into_iter()
            .zip(easings_at)
            .map(|(mut key, easing)| {
                key.easing = easing;
                key
            })
            .collect(),
        &kept,
    );
    if let Some(last) = out.last_mut() {
        last.easing = OsbEasing::None;
    }
    out
}
