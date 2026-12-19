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
    /// The fewest linear commands within tolerance: a shortest path over every
    /// segment that stays within tolerance (Imai-Iri), pruned with slope cones.
    /// Never keeps more samples than `DouglasPeucker` or `Visvalingam`, at a
    /// higher cost on long, smooth channels.
    Optimal,
    /// Fit each command to the longest run of samples one osu! easing reproduces
    /// within tolerance, so eased motion becomes one eased command instead of
    /// many linear ones.
    EasingFit,
}

/// A One Euro filter that removes jitter from sampled motion (such as tracking
/// data) before it is reduced: an exponential smoother whose cutoff rises with
/// the motion's speed, so slow motion is steadied and fast motion keeps up. It
/// runs forward and then backward, so the smoothed motion does not lag.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase", default)]
pub struct MotionSmoothing {
    /// The cutoff frequency at rest, in Hz (default `1`): lower removes more
    /// jitter from slow motion.
    pub min_cutoff: f64,
    /// How fast the cutoff rises with speed (per value unit per second, default
    /// `0.01`): higher follows fast motion more closely.
    pub beta: f64,
    /// The cutoff of the speed estimate, in Hz (default `1`).
    pub derivative_cutoff: f64,
}

impl Default for MotionSmoothing {
    fn default() -> Self {
        MotionSmoothing {
            min_cutoff: 1.0,
            beta: 0.01,
            derivative_cutoff: 1.0,
        }
    }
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
    /// Smooths the reduced range before reducing it.
    pub smoothing: Option<MotionSmoothing>,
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
            smoothing: None,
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
        if let Some(smoothing) = &sampling.smoothing {
            smooth(&mut middle, smoothing, &distance);
        }
        let tolerance = sampling.tolerance.max(0.0);
        let middle = match sampling.algorithm {
            SamplingAlgorithm::Raw => middle,
            SamplingAlgorithm::DouglasPeucker => douglas_peucker(middle, tolerance, &distance),
            SamplingAlgorithm::Visvalingam => visvalingam(middle, tolerance, &distance),
            SamplingAlgorithm::Optimal => optimal(middle, tolerance, &distance),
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

#[cfg(test)]
mod tests;

mod reducers;
use reducers::*;
