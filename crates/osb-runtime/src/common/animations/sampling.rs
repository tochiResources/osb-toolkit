//! Keyframe reduction: turning densely sampled keyframes back into few commands.
//!
//! A bake samples each channel at a fixed step, then reduces the samples with a
//! [`ChannelSampling`]: decimate to the channel's own step, pick the keyframes
//! to keep with a [`SamplingAlgorithm`], and round the kept values.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use super::{Interpolate, Keyframe, KeyframedValue, OsbEasing};
use crate::math::{Color4, Vec2};

/// How sampled keyframes are reduced to commands.
#[derive(Debug, Clone, Copy, Default, PartialEq, Eq, Hash, Serialize, Deserialize, ToSchema)]
pub enum SamplingAlgorithm {
    /// Keep every sample: one linear command per sample step.
    Raw,
    /// Ramer-Douglas-Peucker: keep the samples that deviate most from a straight
    /// line between the kept neighbours, until every sample is within tolerance.
    #[default]
    DouglasPeucker,
    /// Visvalingam-Whyatt (bottom-up): repeatedly drop the sample whose removal
    /// adds the least error, while that error stays within tolerance.
    Visvalingam,
    /// Fit each command to the longest run of samples one osu! easing reproduces
    /// within tolerance, so eased motion becomes one eased command instead of
    /// many linear ones.
    EasingFit,
}

/// How one channel's samples are reduced.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct ChannelSampling {
    /// The reduction algorithm.
    pub algorithm: SamplingAlgorithm,
    /// The largest error a reduced segment may have, in the channel's units.
    pub tolerance: f64,
    /// The channel's own sample step in milliseconds; samples closer than this
    /// are dropped first. `None` keeps the bake's step.
    pub time_step: Option<f64>,
    /// Decimal places kept values are rounded to (`7` or more skips rounding).
    pub decimals: u32,
    /// Milliseconds from the channel's first keyframe that are kept as sampled
    /// (not decimated or reduced), e.g. keyframes imported from an animation
    /// program whose layer lifecycle starts there.
    pub start_threshold: f64,
    /// Milliseconds before the channel's last keyframe that are kept as sampled.
    pub end_threshold: f64,
}

impl ChannelSampling {
    /// Douglas-Peucker at `tolerance`, rounding to `decimals`.
    pub fn douglas_peucker(tolerance: f64, decimals: u32) -> Self {
        ChannelSampling {
            algorithm: SamplingAlgorithm::DouglasPeucker,
            tolerance,
            time_step: None,
            decimals,
            start_threshold: 0.0,
            end_threshold: 0.0,
        }
    }
}

/// Per-command-kind sampling for a bake. A `None` kind uses the bake's
/// tolerance and decimals with Douglas-Peucker.
#[derive(Debug, Clone, Copy, PartialEq, Default)]
pub struct SceneSampling {
    pub move_: Option<ChannelSampling>,
    pub move_x: Option<ChannelSampling>,
    pub move_y: Option<ChannelSampling>,
    pub scale: Option<ChannelSampling>,
    pub scale_vec: Option<ChannelSampling>,
    pub rotate: Option<ChannelSampling>,
    pub fade: Option<ChannelSampling>,
    pub color: Option<ChannelSampling>,
}

/// The resolved samplings of a bake's five channels, picked by the command kind
/// each channel is written as.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct ChannelReducers {
    pub tolerance_2d: f64,
    pub tolerance_1d: f64,
    pub decimals: u32,
    pub sampling: SceneSampling,
}

impl ChannelReducers {
    fn or_default(&self, sampling: Option<ChannelSampling>, tolerance: f64) -> ChannelSampling {
        sampling.unwrap_or(ChannelSampling::douglas_peucker(tolerance, self.decimals))
    }

    /// Reduces the five bake channels with the sampling of the kind each is
    /// written as (a position constant on one axis is a `moveX`/`moveY`, a
    /// uniform scale a `scale`).
    pub fn reduce(
        &self,
        position: &mut KeyframedValue<Vec2>,
        scale: &mut KeyframedValue<Vec2>,
        rotation: &mut KeyframedValue<f64>,
        opacity: &mut KeyframedValue<f64>,
        color: &mut KeyframedValue<Color4>,
    ) {
        let move_sampling = match position_axes(position) {
            PositionAxes::X => self.sampling.move_x.or(self.sampling.move_),
            PositionAxes::Y => self.sampling.move_y.or(self.sampling.move_),
            PositionAxes::Both => self.sampling.move_,
        };
        position.reduce_2d(&self.or_default(move_sampling, self.tolerance_2d));
        let scale_sampling = if is_uniform(scale) {
            self.sampling.scale.or(self.sampling.scale_vec)
        } else {
            self.sampling.scale_vec
        };
        scale.reduce_2d(&self.or_default(scale_sampling, self.tolerance_2d));
        rotation.reduce_1d(&self.or_default(self.sampling.rotate, self.tolerance_1d));
        opacity.reduce_1d(&self.or_default(self.sampling.fade, self.tolerance_1d));
        color.reduce_color(&self.or_default(self.sampling.color, self.tolerance_1d));
    }
}

/// Which axes of a position channel change.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum PositionAxes {
    /// Only `x` changes (or neither): written as `moveX`.
    X,
    /// Only `y` changes: written as `moveY`.
    Y,
    /// Both change: written as `move`.
    Both,
}

const SAME: f64 = 1e-9;

/// Which axes of `position` change over its keyframes.
pub fn position_axes(position: &KeyframedValue<Vec2>) -> PositionAxes {
    let Some(first) = position.keyframes().first() else {
        return PositionAxes::Both;
    };
    let x = position
        .keyframes()
        .iter()
        .any(|key| (key.value.x - first.value.x).abs() > SAME);
    let y = position
        .keyframes()
        .iter()
        .any(|key| (key.value.y - first.value.y).abs() > SAME);
    match (x, y) {
        (true, false) => PositionAxes::X,
        (false, true) => PositionAxes::Y,
        _ => PositionAxes::Both,
    }
}

/// Whether `scale` keeps `x == y` on every keyframe.
pub fn is_uniform(scale: &KeyframedValue<Vec2>) -> bool {
    scale
        .keyframes()
        .iter()
        .all(|key| (key.value.x - key.value.y).abs() <= SAME)
}

/// Every named osu! easing, linear first so a fit prefers plain commands.
fn easings() -> impl Iterator<Item = OsbEasing> {
    (0..=34u8).filter_map(OsbEasing::from_id)
}

impl<T: Interpolate> KeyframedValue<T> {
    /// Reduces the keyframes with `sampling`, measuring error with `distance`.
    pub fn reduce_with<F: Fn(&T, &T) -> f64>(&mut self, sampling: &ChannelSampling, distance: F) {
        let mut keys = std::mem::take(self.keyframes_mut());
        // Keys inside the start/end thresholds stay as sampled; the keys between
        // them (including both boundary keys) are reduced.
        let (head, tail) = match (keys.first(), keys.last()) {
            (Some(first), Some(last)) => {
                let head_end = first.time + sampling.start_threshold.max(0.0);
                let tail_start = last.time - sampling.end_threshold.max(0.0);
                let head = keys.partition_point(|key| key.time < head_end);
                let tail = keys.len()
                    - keys
                        .iter()
                        .rev()
                        .take_while(|key| key.time > tail_start)
                        .count();
                let head = head.min(keys.len() - 1);
                (head, tail.max(head + 1).min(keys.len()))
            }
            _ => (0, 0),
        };
        let tail_keys = keys.split_off(tail);
        let middle = keys.split_off(head);
        let head_keys = keys;
        let mut middle = middle;
        if let Some(step) = sampling.time_step {
            middle = decimate(middle, step);
        }
        let tolerance = sampling.tolerance.max(0.0);
        let middle = match sampling.algorithm {
            SamplingAlgorithm::Raw => middle,
            SamplingAlgorithm::DouglasPeucker => douglas_peucker(middle, tolerance, &distance),
            SamplingAlgorithm::Visvalingam => visvalingam(middle, tolerance, &distance),
            SamplingAlgorithm::EasingFit => easing_fit(middle, tolerance, &distance),
        };
        let mut kept = head_keys;
        kept.extend(middle);
        kept.extend(tail_keys);
        if sampling.decimals < 7 {
            for key in &mut kept {
                key.value.round_to(sampling.decimals);
            }
        }
        *self.keyframes_mut() = kept;
    }
}

impl KeyframedValue<f64> {
    /// Reduces a scalar channel.
    pub fn reduce_1d(&mut self, sampling: &ChannelSampling) {
        self.reduce_with(sampling, |a, b| (a - b).abs());
    }
}

impl KeyframedValue<Vec2> {
    /// Reduces a vector channel (error is the Euclidean distance).
    pub fn reduce_2d(&mut self, sampling: &ChannelSampling) {
        self.reduce_with(sampling, |a, b| (*a - *b).length());
    }
}

impl KeyframedValue<Color4> {
    /// Reduces a color channel (error is the largest per-channel deviation).
    pub fn reduce_color(&mut self, sampling: &ChannelSampling) {
        self.reduce_with(sampling, |a, b| {
            (a.r - b.r)
                .abs()
                .max((a.g - b.g).abs())
                .max((a.b - b.b).abs())
                .max((a.a - b.a).abs())
        });
    }
}

/// Keeps the first and last key and every key at least `step` after the last
/// kept one.
fn decimate<T>(keys: Vec<Keyframe<T>>, step: f64) -> Vec<Keyframe<T>> {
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

/// The largest error of the keys strictly between `a` and `b` against the
/// segment `a -> b` shaped by `easing`.
fn segment_error<T: Interpolate, F: Fn(&T, &T) -> f64>(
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

fn keep<T>(keys: Vec<Keyframe<T>>, kept: &[bool]) -> Vec<Keyframe<T>> {
    keys.into_iter()
        .zip(kept)
        .filter(|(_, keep)| **keep)
        .map(|(key, _)| key)
        .collect()
}

fn douglas_peucker<T: Interpolate, F: Fn(&T, &T) -> f64>(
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

fn visvalingam<T: Interpolate, F: Fn(&T, &T) -> f64>(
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

fn easing_fit<T: Interpolate, F: Fn(&T, &T) -> f64>(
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

#[cfg(test)]
mod tests {
    use super::*;

    fn eased_samples(easing: OsbEasing) -> KeyframedValue<f64> {
        let mut value = KeyframedValue::new();
        for step in 0..=100 {
            let t = step as f64 / 100.0;
            value.add(step as f64 * 10.0, 100.0 * easing.apply(t as f32) as f64);
        }
        value
    }

    fn sampling(algorithm: SamplingAlgorithm) -> ChannelSampling {
        ChannelSampling {
            algorithm,
            tolerance: 0.01,
            time_step: None,
            decimals: 7,
            start_threshold: 0.0,
            end_threshold: 0.0,
        }
    }

    #[test]
    fn easing_fit_recovers_one_eased_segment() {
        let mut value = eased_samples(OsbEasing::OutCubic);
        value.reduce_1d(&sampling(SamplingAlgorithm::EasingFit));
        assert_eq!(value.len(), 2);
        assert_eq!(value.keyframes()[0].easing, OsbEasing::OutCubic);
    }

    #[test]
    fn every_algorithm_stays_within_tolerance() {
        let original = eased_samples(OsbEasing::InOutSine);
        for algorithm in [
            SamplingAlgorithm::Raw,
            SamplingAlgorithm::DouglasPeucker,
            SamplingAlgorithm::Visvalingam,
            SamplingAlgorithm::EasingFit,
        ] {
            let mut value = original.clone();
            value.reduce_1d(&sampling(algorithm));
            assert!(value.len() <= original.len());
            for key in original.keyframes() {
                let error = (value.value_at(key.time).unwrap() - key.value).abs();
                assert!(error <= 0.01 + 1e-6, "{algorithm:?} error {error}");
            }
        }
    }

    #[test]
    fn thresholds_keep_their_ranges_sampled() {
        let mut value = eased_samples(OsbEasing::None);
        value.reduce_1d(&ChannelSampling {
            start_threshold: 50.0,
            end_threshold: 30.0,
            ..sampling(SamplingAlgorithm::DouglasPeucker)
        });
        // 0..40 (5 keys), the reduced middle 50..970 (2 keys), 980..1000 (3 keys).
        let times: Vec<f64> = value.keyframes().iter().map(|key| key.time).collect();
        assert_eq!(
            times,
            vec![0.0, 10.0, 20.0, 30.0, 40.0, 50.0, 970.0, 980.0, 990.0, 1000.0]
        );
    }

    #[test]
    fn time_step_decimates_before_reducing() {
        let mut value = eased_samples(OsbEasing::None);
        value.reduce_1d(&ChannelSampling {
            time_step: Some(100.0),
            ..sampling(SamplingAlgorithm::Raw)
        });
        assert_eq!(value.len(), 11);
    }
}
