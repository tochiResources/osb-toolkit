//! Command sampling and generate options.
//!
//! Objects the runtime bakes (texts and other groups, lines, triangles, meshes and
//! 3D objects) are sampled into keyframes and reduced back to commands. Each
//! command kind the bake writes has its own sampling model, so the time step,
//! reduction algorithm, tolerance and rounding can be tuned per kind. The
//! [`GenerateOptions`] passed to `Generator.generate` also offset, loop, filter and
//! re-ease the generated commands.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::storyboard::StoryboardCommandKind;

pub use osb_runtime::animations::{MotionSmoothing, SamplingAlgorithm};
mod easing;
pub use easing::*;

/// Defines a per-kind sampling model and the request of its `createSampling*`
/// and `configureSampling*` factories.
macro_rules! kind_sampling {
    ($(#[$doc:meta])* $name:ident, $request:ident, $request_doc:literal) => {
        $(#[$doc])*
        #[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
        #[serde(rename_all = "camelCase")]
        pub struct $name {
            /// The reduction algorithm (inherits the sampling default, `DouglasPeucker`).
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub algorithm: Option<SamplingAlgorithm>,
            /// The largest error a reduced command may have, in this kind's units.
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub tolerance: Option<f64>,
            /// The sample step in milliseconds (inherits the sampling or generate
            /// time step, default `16`).
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub time_step: Option<f64>,
            /// Decimal places each value is rounded to (inherits the sampling default).
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub decimals: Option<u32>,
            /// Milliseconds at the start of the command set kept as sampled (not
            /// reduced); sets both thresholds when `startThreshold`/`endThreshold`
            /// are unset.
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub threshold: Option<f64>,
            /// Milliseconds from the first keyframe kept as sampled (not reduced).
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub start_threshold: Option<f64>,
            /// Milliseconds before the last keyframe kept as sampled (not reduced).
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub end_threshold: Option<f64>,
            /// Removes jitter before reducing (inherits the sampling default; off by default).
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub smoothing: Option<MotionSmoothing>,
            /// Converts easings into sampled linear commands (disabled by default).
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub easing_bake: Option<EasingBake>,
        }

        #[doc = $request_doc]
        #[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
        #[serde(rename_all = "camelCase")]
        pub struct $request {
            /// The reduction algorithm.
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub algorithm: Option<SamplingAlgorithm>,
            /// The largest error a reduced command may have, in this kind's units.
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub tolerance: Option<f64>,
            /// The sample step in milliseconds.
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub time_step: Option<f64>,
            /// Decimal places each value is rounded to.
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub decimals: Option<u32>,
            /// Milliseconds at the start of the command set kept as sampled (not
            /// reduced); sets both thresholds when `startThreshold`/`endThreshold`
            /// are unset.
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub threshold: Option<f64>,
            /// Milliseconds from the first keyframe kept as sampled (not reduced).
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub start_threshold: Option<f64>,
            /// Milliseconds before the last keyframe kept as sampled (not reduced).
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub end_threshold: Option<f64>,
            /// Removes jitter before reducing (inherits the sampling default; off by default).
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub smoothing: Option<MotionSmoothing>,
            /// Converts easings into sampled linear commands (disabled by default).
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub easing_bake: Option<EasingBake>,
            /// A sampling value to start from; the other fields override it.
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub sampling: Option<$name>,
        }

        impl $request {
            /// The sampling this request describes: `sampling` overridden by the
            /// explicit fields.
            pub fn resolve(&self) -> $name {
                let base = self.sampling.clone().unwrap_or_default();
                $name {
                    algorithm: self.algorithm.or(base.algorithm),
                    tolerance: self.tolerance.or(base.tolerance),
                    time_step: self.time_step.or(base.time_step),
                    decimals: self.decimals.or(base.decimals),
                    threshold: self.threshold.or(base.threshold),
                    start_threshold: self.start_threshold.or(base.start_threshold),
                    end_threshold: self.end_threshold.or(base.end_threshold),
                    smoothing: self.smoothing.or(base.smoothing),
                    easing_bake: self.easing_bake.clone().or(base.easing_bake),
                }
            }
        }

        impl From<KindSampling> for $name {
            fn from(value: KindSampling) -> Self {
                $name {
                    algorithm: value.algorithm,
                    tolerance: value.tolerance,
                    time_step: value.time_step,
                    decimals: value.decimals,
                    threshold: value.threshold,
                    start_threshold: value.start_threshold,
                    end_threshold: value.end_threshold,
                    smoothing: value.smoothing,
                    easing_bake: value.easing_bake,
                }
            }
        }

        impl From<$name> for KindSampling {
            fn from(value: $name) -> Self {
                KindSampling {
                    algorithm: value.algorithm,
                    tolerance: value.tolerance,
                    time_step: value.time_step,
                    decimals: value.decimals,
                    threshold: value.threshold,
                    start_threshold: value.start_threshold,
                    end_threshold: value.end_threshold,
                    smoothing: value.smoothing,
                    easing_bake: value.easing_bake,
                }
            }
        }
    };
}

/// The fields every per-kind sampling model shares, used to resolve a kind.
#[derive(Debug, Clone, PartialEq, Default)]
pub struct KindSampling {
    pub algorithm: Option<SamplingAlgorithm>,
    pub tolerance: Option<f64>,
    pub time_step: Option<f64>,
    pub decimals: Option<u32>,
    pub threshold: Option<f64>,
    pub start_threshold: Option<f64>,
    pub end_threshold: Option<f64>,
    pub smoothing: Option<MotionSmoothing>,
    pub easing_bake: Option<EasingBake>,
}

kind_sampling!(
    /// Sampling for generated `move` commands; tolerance in storyboard pixels
    /// (default `0.1`).
    MoveSampling,
    SamplingMoveRequest,
    "Create or configure the sampling of generated `move` commands."
);
kind_sampling!(
    /// Sampling for generated `moveX` commands; tolerance in storyboard pixels
    /// (default `0.1`).
    MoveXSampling,
    SamplingMoveXRequest,
    "Create or configure the sampling of generated `moveX` commands."
);
kind_sampling!(
    /// Sampling for generated `moveY` commands; tolerance in storyboard pixels
    /// (default `0.1`).
    MoveYSampling,
    SamplingMoveYRequest,
    "Create or configure the sampling of generated `moveY` commands."
);
kind_sampling!(
    /// Sampling for generated uniform `scale` commands; tolerance in scale units
    /// (default `0.001`).
    ScaleSampling,
    SamplingScaleRequest,
    "Create or configure the sampling of generated `scale` commands."
);
kind_sampling!(
    /// Sampling for generated per-axis `scaleVec` commands; tolerance in scale
    /// units (default `0.001`).
    ScaleVecSampling,
    SamplingScaleVecRequest,
    "Create or configure the sampling of generated `scaleVec` commands."
);
kind_sampling!(
    /// Sampling for generated `rotate` commands; tolerance in radians (default
    /// `0.001`).
    RotateSampling,
    SamplingRotateRequest,
    "Create or configure the sampling of generated `rotate` commands."
);
kind_sampling!(
    /// Sampling for generated `fade` commands; tolerance in opacity (default
    /// `0.001`).
    FadeSampling,
    SamplingFadeRequest,
    "Create or configure the sampling of generated `fade` commands."
);
kind_sampling!(
    /// Sampling for generated `color` commands; tolerance per color channel in
    /// `0..=1` (default `0.002`).
    ColorSampling,
    SamplingColorRequest,
    "Create or configure the sampling of generated `color` commands."
);

/// The sampling of every generated command kind. Unset kinds use the defaults
/// here (`algorithm`, `timeStep`, `decimals`) and then each kind's own default.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct CommandSampling {
    /// The default reduction algorithm for every kind (default `DouglasPeucker`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub algorithm: Option<SamplingAlgorithm>,
    /// The default sample step in milliseconds for every kind (default `16`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub time_step: Option<f64>,
    /// The default decimal places for every kind (default `3`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub decimals: Option<u32>,
    /// The default start and end threshold (ms kept as sampled) for every kind.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub threshold: Option<f64>,
    /// The default start threshold (ms from the first keyframe kept as sampled).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start_threshold: Option<f64>,
    /// The default end threshold (ms before the last keyframe kept as sampled).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub end_threshold: Option<f64>,
    /// The default jitter smoothing for every kind (off by default).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub smoothing: Option<MotionSmoothing>,
    /// Converts selected easings into sampled linear commands (disabled by default).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        alias = "convertEasings",
        alias = "easingConversion",
        alias = "bakeEasings"
    )]
    pub easing_bake: Option<EasingBake>,
    /// `move` sampling.
    #[serde(rename = "move", default, skip_serializing_if = "Option::is_none")]
    pub move_: Option<MoveSampling>,
    /// `moveX` sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub move_x: Option<MoveXSampling>,
    /// `moveY` sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub move_y: Option<MoveYSampling>,
    /// `scale` sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub scale: Option<ScaleSampling>,
    /// `scaleVec` sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub scale_vec: Option<ScaleVecSampling>,
    /// `rotate` sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub rotate: Option<RotateSampling>,
    /// `fade` sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub fade: Option<FadeSampling>,
    /// `color` sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub color: Option<ColorSampling>,
}

/// A command kind's resolved sampling.
#[derive(Debug, Clone, Copy, PartialEq)]
pub struct ResolvedSampling {
    pub algorithm: SamplingAlgorithm,
    pub tolerance: f64,
    pub time_step: f64,
    pub decimals: u32,
    pub start_threshold: f64,
    pub end_threshold: f64,
    pub smoothing: Option<MotionSmoothing>,
}

impl ResolvedSampling {
    /// The runtime channel sampling.
    pub fn to_runtime(self) -> osb_runtime::animations::ChannelSampling {
        osb_runtime::animations::ChannelSampling {
            algorithm: self.algorithm,
            tolerance: self.tolerance,
            time_step: Some(self.time_step),
            decimals: self.decimals,
            start_threshold: self.start_threshold,
            end_threshold: self.end_threshold,
            smoothing: self.smoothing,
        }
    }
}

/// The default sample step, in milliseconds.
pub const DEFAULT_TIME_STEP: f64 = 16.0;

impl CommandSampling {
    /// Layers `over` on top of this sampling: every field `over` sets wins.
    pub fn merged(&self, over: &CommandSampling) -> CommandSampling {
        fn kind<T: Clone + Into<KindSampling> + From<KindSampling>>(
            base: Option<T>,
            over: Option<T>,
        ) -> Option<T> {
            match (base, over) {
                (Some(base), Some(over)) => {
                    let (base, over): (KindSampling, KindSampling) = (base.into(), over.into());
                    Some(T::from(KindSampling {
                        algorithm: over.algorithm.or(base.algorithm),
                        tolerance: over.tolerance.or(base.tolerance),
                        time_step: over.time_step.or(base.time_step),
                        decimals: over.decimals.or(base.decimals),
                        threshold: over.threshold.or(base.threshold),
                        start_threshold: over.start_threshold.or(base.start_threshold),
                        end_threshold: over.end_threshold.or(base.end_threshold),
                        smoothing: over.smoothing.or(base.smoothing),
                        easing_bake: over.easing_bake.or(base.easing_bake),
                    }))
                }
                (base, over) => over.or(base),
            }
        }
        CommandSampling {
            algorithm: over.algorithm.or(self.algorithm),
            time_step: over.time_step.or(self.time_step),
            decimals: over.decimals.or(self.decimals),
            threshold: over.threshold.or(self.threshold),
            start_threshold: over.start_threshold.or(self.start_threshold),
            end_threshold: over.end_threshold.or(self.end_threshold),
            smoothing: over.smoothing.or(self.smoothing),
            easing_bake: over
                .easing_bake
                .clone()
                .or_else(|| self.easing_bake.clone()),
            move_: kind(self.move_.clone(), over.move_.clone()),
            move_x: kind(self.move_x.clone(), over.move_x.clone()),
            move_y: kind(self.move_y.clone(), over.move_y.clone()),
            scale: kind(self.scale.clone(), over.scale.clone()),
            scale_vec: kind(self.scale_vec.clone(), over.scale_vec.clone()),
            rotate: kind(self.rotate.clone(), over.rotate.clone()),
            fade: kind(self.fade.clone(), over.fade.clone()),
            color: kind(self.color.clone(), over.color.clone()),
        }
    }

    /// The easing-bake option set on `kind`'s own sampling model.
    pub fn kind_easing_bake(&self, kind: StoryboardCommandKind) -> Option<&EasingBake> {
        match kind {
            StoryboardCommandKind::Move => self.move_.as_ref().and_then(|k| k.easing_bake.as_ref()),
            StoryboardCommandKind::MoveX => {
                self.move_x.as_ref().and_then(|k| k.easing_bake.as_ref())
            }
            StoryboardCommandKind::MoveY => {
                self.move_y.as_ref().and_then(|k| k.easing_bake.as_ref())
            }
            StoryboardCommandKind::Scale => {
                self.scale.as_ref().and_then(|k| k.easing_bake.as_ref())
            }
            StoryboardCommandKind::ScaleVec => {
                self.scale_vec.as_ref().and_then(|k| k.easing_bake.as_ref())
            }
            StoryboardCommandKind::Rotate => {
                self.rotate.as_ref().and_then(|k| k.easing_bake.as_ref())
            }
            StoryboardCommandKind::Fade => self.fade.as_ref().and_then(|k| k.easing_bake.as_ref()),
            StoryboardCommandKind::Color => {
                self.color.as_ref().and_then(|k| k.easing_bake.as_ref())
            }
            _ => None,
        }
    }

    /// The easing-bake option for `kind`: the kind's own option when set
    /// (restricted to that kind), else the sampling-wide option.
    pub fn easing_bake_for(&self, kind: StoryboardCommandKind) -> Option<EasingBake> {
        if let Some(own) = self.kind_easing_bake(kind) {
            if !own.enabled() {
                return None;
            }
            if !own.kinds.is_empty() && !own.kinds.contains(&kind) {
                return None;
            }
            let mut own = own.clone();
            own.kinds = vec![kind];
            return Some(own);
        }
        self.easing_bake.clone()
    }

    /// Whether any per-kind sampling setting (other than easing conversion) is set.
    pub fn has_sampling_settings(&self) -> bool {
        fn kind_has(sampling: KindSampling) -> bool {
            sampling.algorithm.is_some()
                || sampling.tolerance.is_some()
                || sampling.time_step.is_some()
                || sampling.decimals.is_some()
                || sampling.threshold.is_some()
                || sampling.start_threshold.is_some()
                || sampling.end_threshold.is_some()
                || sampling.smoothing.is_some()
        }
        self.algorithm.is_some()
            || self.time_step.is_some()
            || self.decimals.is_some()
            || self.threshold.is_some()
            || self.start_threshold.is_some()
            || self.end_threshold.is_some()
            || self.smoothing.is_some()
            || self
                .move_
                .as_ref()
                .map(|kind| kind_has(kind.clone().into()))
                .unwrap_or(false)
            || self
                .move_x
                .as_ref()
                .map(|kind| kind_has(kind.clone().into()))
                .unwrap_or(false)
            || self
                .move_y
                .as_ref()
                .map(|kind| kind_has(kind.clone().into()))
                .unwrap_or(false)
            || self
                .scale
                .as_ref()
                .map(|kind| kind_has(kind.clone().into()))
                .unwrap_or(false)
            || self
                .scale_vec
                .as_ref()
                .map(|kind| kind_has(kind.clone().into()))
                .unwrap_or(false)
            || self
                .rotate
                .as_ref()
                .map(|kind| kind_has(kind.clone().into()))
                .unwrap_or(false)
            || self
                .fade
                .as_ref()
                .map(|kind| kind_has(kind.clone().into()))
                .unwrap_or(false)
            || self
                .color
                .as_ref()
                .map(|kind| kind_has(kind.clone().into()))
                .unwrap_or(false)
    }

    /// The sampling for `kind`, or `None` for a kind the bake does not sample.
    /// `time_step` is the generate-level step used when no sampling sets one.
    pub fn resolve(
        &self,
        kind: StoryboardCommandKind,
        time_step: Option<f64>,
    ) -> Option<ResolvedSampling> {
        let (own, tolerance): (Option<KindSampling>, f64) = match kind {
            StoryboardCommandKind::Move => {
                (self.move_.as_ref().map(|kind| kind.clone().into()), 0.1)
            }
            StoryboardCommandKind::MoveX => {
                (self.move_x.as_ref().map(|kind| kind.clone().into()), 0.1)
            }
            StoryboardCommandKind::MoveY => {
                (self.move_y.as_ref().map(|kind| kind.clone().into()), 0.1)
            }
            StoryboardCommandKind::Scale => {
                (self.scale.as_ref().map(|kind| kind.clone().into()), 0.001)
            }
            StoryboardCommandKind::ScaleVec => (
                self.scale_vec.as_ref().map(|kind| kind.clone().into()),
                0.001,
            ),
            StoryboardCommandKind::Rotate => {
                (self.rotate.as_ref().map(|kind| kind.clone().into()), 0.001)
            }
            StoryboardCommandKind::Fade => {
                (self.fade.as_ref().map(|kind| kind.clone().into()), 0.001)
            }
            StoryboardCommandKind::Color => {
                (self.color.as_ref().map(|kind| kind.clone().into()), 0.002)
            }
            _ => return None,
        };
        let own = own.unwrap_or_default();
        Some(ResolvedSampling {
            algorithm: own.algorithm.or(self.algorithm).unwrap_or_default(),
            tolerance: own.tolerance.unwrap_or(tolerance).max(0.0),
            time_step: own
                .time_step
                .or(self.time_step)
                .or(time_step)
                .unwrap_or(DEFAULT_TIME_STEP)
                .max(1.0),
            decimals: own.decimals.or(self.decimals).unwrap_or(3),
            start_threshold: own
                .start_threshold
                .or(own.threshold)
                .or(self.start_threshold)
                .or(self.threshold)
                .unwrap_or(0.0)
                .max(0.0),
            end_threshold: own
                .end_threshold
                .or(own.threshold)
                .or(self.end_threshold)
                .or(self.threshold)
                .unwrap_or(0.0)
                .max(0.0),
            smoothing: own.smoothing.or(self.smoothing),
        })
    }

    /// The runtime per-kind sampling.
    pub fn to_runtime(&self, time_step: Option<f64>) -> osb_runtime::animations::SceneSampling {
        let kind = |kind| {
            self.resolve(kind, time_step)
                .map(ResolvedSampling::to_runtime)
        };
        osb_runtime::animations::SceneSampling {
            move_: kind(StoryboardCommandKind::Move),
            move_x: kind(StoryboardCommandKind::MoveX),
            move_y: kind(StoryboardCommandKind::MoveY),
            scale: kind(StoryboardCommandKind::Scale),
            scale_vec: kind(StoryboardCommandKind::ScaleVec),
            rotate: kind(StoryboardCommandKind::Rotate),
            fade: kind(StoryboardCommandKind::Fade),
            color: kind(StoryboardCommandKind::Color),
        }
    }

    /// The finest sample step any sampled kind uses.
    pub fn finest_time_step(&self, time_step: Option<f64>) -> f64 {
        SAMPLED_KINDS
            .iter()
            .filter_map(|kind| self.resolve(*kind, time_step))
            .map(|sampling| sampling.time_step)
            .fold(f64::INFINITY, f64::min)
    }
}

/// The command kinds a bake writes and samples.
pub const SAMPLED_KINDS: [StoryboardCommandKind; 8] = [
    StoryboardCommandKind::Move,
    StoryboardCommandKind::MoveX,
    StoryboardCommandKind::MoveY,
    StoryboardCommandKind::Scale,
    StoryboardCommandKind::ScaleVec,
    StoryboardCommandKind::Rotate,
    StoryboardCommandKind::Fade,
    StoryboardCommandKind::Color,
];

/// Create or configure the sampling of every generated command kind.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct SamplingRequest {
    /// The default reduction algorithm for every kind.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub algorithm: Option<SamplingAlgorithm>,
    /// The default sample step in milliseconds for every kind.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub time_step: Option<f64>,
    /// The default decimal places for every kind.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub decimals: Option<u32>,
    /// The default start and end threshold (ms kept as sampled) for every kind.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub threshold: Option<f64>,
    /// The default start threshold (ms from the first keyframe kept as sampled).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start_threshold: Option<f64>,
    /// The default end threshold (ms before the last keyframe kept as sampled).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub end_threshold: Option<f64>,
    /// The default jitter smoothing for every kind (off by default).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub smoothing: Option<MotionSmoothing>,
    /// Converts selected easings into sampled linear commands (disabled by default).
    #[serde(
        default,
        skip_serializing_if = "Option::is_none",
        alias = "convertEasings",
        alias = "easingConversion",
        alias = "bakeEasings"
    )]
    pub easing_bake: Option<EasingBake>,
    /// A sampling value to start from; the other fields override it.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub sampling: Option<CommandSampling>,
    /// `move` sampling.
    #[serde(rename = "move", default, skip_serializing_if = "Option::is_none")]
    pub move_: Option<MoveSampling>,
    /// `moveX` sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub move_x: Option<MoveXSampling>,
    /// `moveY` sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub move_y: Option<MoveYSampling>,
    /// `scale` sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub scale: Option<ScaleSampling>,
    /// `scaleVec` sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub scale_vec: Option<ScaleVecSampling>,
    /// `rotate` sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub rotate: Option<RotateSampling>,
    /// `fade` sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub fade: Option<FadeSampling>,
    /// `color` sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub color: Option<ColorSampling>,
}

impl SamplingRequest {
    /// The sampling this request describes: `sampling` overridden by the
    /// explicit fields.
    pub fn resolve(&self) -> CommandSampling {
        self.sampling
            .clone()
            .unwrap_or_default()
            .merged(&CommandSampling {
                algorithm: self.algorithm,
                time_step: self.time_step,
                decimals: self.decimals,
                threshold: self.threshold,
                start_threshold: self.start_threshold,
                end_threshold: self.end_threshold,
                smoothing: self.smoothing,
                easing_bake: self.easing_bake.clone(),
                move_: self.move_.clone(),
                move_x: self.move_x.clone(),
                move_y: self.move_y.clone(),
                scale: self.scale.clone(),
                scale_vec: self.scale_vec.clone(),
                rotate: self.rotate.clone(),
                fade: self.fade.clone(),
                color: self.color.clone(),
            })
    }
}

mod generate;
pub use generate::*;
