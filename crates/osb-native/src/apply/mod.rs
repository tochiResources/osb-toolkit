//! `Generator.applyGenerate`: the generate post-process (per-kind sampling,
//! in/out points, kind filters, easing intensities, offsets and loops) applied
//! to the keyframes of stored layer objects instead of to a baked storyboard.

use osb_api::storyboarding2d::{Channel2d, ChannelKeyframe, Node2d, Transform2d};
use osb_api::storyboarding3d::{Keyframe1, Keyframe2, Keyframe3, Keyframe4, Node3d};
use osb_api::{CommandSampling, GenerateOptions, OsbEasing, StoryboardCommandKind};
use osb_runtime::animations::{intensity_time, CubicBezierEasing, Keyframe, KeyframedValue};
use osb_runtime::storyboarding::{ActiveSpan, Activity};

use StoryboardCommandKind as Kind;

/// A keyframe in a kind-independent form.
#[derive(Debug, Clone, PartialEq)]
struct Key {
    time: f64,
    value: Vec<f64>,
    easing: OsbEasing,
    bezier: Option<CubicBezierEasing>,
}

/// What a keyframed channel animates, for the kind filters and the sampling.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
enum ChannelKind {
    Position,
    Scale,
    Rotation,
    Opacity,
    Color,
    /// Anchors, pivots and depth: shifted by every-kind offsets only.
    Other,
}

impl ChannelKind {
    fn kinds(self) -> &'static [Kind] {
        match self {
            ChannelKind::Position => &[Kind::Move, Kind::MoveX, Kind::MoveY],
            ChannelKind::Scale => &[Kind::Scale, Kind::ScaleVec],
            ChannelKind::Rotation => &[Kind::Rotate],
            ChannelKind::Opacity => &[Kind::Fade],
            ChannelKind::Color => &[Kind::Color],
            ChannelKind::Other => &[],
        }
    }

    /// Whether `kinds` selects the channel; an empty list selects every channel.
    fn selected_by(self, kinds: &[Kind]) -> bool {
        kinds.is_empty() || self.listed_in(kinds)
    }

    fn listed_in(self, kinds: &[Kind]) -> bool {
        self.kinds().iter().any(|kind| kinds.contains(kind))
    }
}

/// The resolved inputs of the post-process.
pub(crate) struct ApplyContext<'a> {
    pub options: &'a GenerateOptions,
    pub sampling: CommandSampling,
    pub time_step: f64,
}

impl<'a> ApplyContext<'a> {
    pub(crate) fn new(configured: &CommandSampling, options: &'a GenerateOptions) -> Self {
        let mut sampling = match &options.sampling {
            Some(over) => configured.merged(over),
            None => configured.clone(),
        };
        if let Some(bake) = &options.easing_bake {
            sampling.easing_bake = Some(bake.clone());
        }
        let time_step = sampling.finest_time_step(options.time_step);
        ApplyContext {
            options,
            sampling,
            time_step,
        }
    }

    /// The easing-bake options for a keyframe channel, mapped through the
    /// command kind it writes.
    fn easing_bake(
        &self,
        channel: ChannelKind,
    ) -> Option<osb_runtime::storyboarding::EasingBakeOptions> {
        let kind = match channel {
            ChannelKind::Position => StoryboardCommandKind::Move,
            ChannelKind::Scale => StoryboardCommandKind::Scale,
            ChannelKind::Rotation => StoryboardCommandKind::Rotate,
            ChannelKind::Opacity => StoryboardCommandKind::Fade,
            ChannelKind::Color => StoryboardCommandKind::Color,
            ChannelKind::Other => return None,
        };
        let mut options = self.sampling.easing_bake_for(kind)?.to_runtime()?;
        if options.time_step.is_none() {
            options.time_step = Some(self.time_step);
        }
        Some(options)
    }

    /// The sampling kind of a channel: position constant on one axis uses
    /// `moveX`/`moveY` when configured, uniform scale uses `scale`.
    fn sampling_kind(&self, channel: ChannelKind, keys: &[Key]) -> Option<Kind> {
        let constant = |axis: usize| {
            keys.windows(2).all(|pair| {
                (pair[0].value.get(axis).copied().unwrap_or(0.0)
                    - pair[1].value.get(axis).copied().unwrap_or(0.0))
                .abs()
                    < 1e-9
            })
        };
        Some(match channel {
            ChannelKind::Position if constant(1) && self.sampling.move_x.is_some() => Kind::MoveX,
            ChannelKind::Position if constant(0) && self.sampling.move_y.is_some() => Kind::MoveY,
            ChannelKind::Position => Kind::Move,
            ChannelKind::Scale => {
                let uniform = keys
                    .iter()
                    .all(|key| key.value.len() < 2 || (key.value[0] - key.value[1]).abs() < 1e-9);
                if uniform && self.sampling.scale.is_some() {
                    Kind::Scale
                } else {
                    Kind::ScaleVec
                }
            }
            ChannelKind::Rotation => Kind::Rotate,
            ChannelKind::Opacity => Kind::Fade,
            ChannelKind::Color => Kind::Color,
            ChannelKind::Other => return None,
        })
    }
}

#[cfg(test)]
mod tests;

mod sampling;
use sampling::*;
mod channels;
use channels::*;
mod targets;
pub(crate) use targets::*;
