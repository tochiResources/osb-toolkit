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

/// Defines a per-kind sampling model and the request of its `createSampling*`
/// and `configureSampling*` factories.
macro_rules! kind_sampling {
    ($(#[$doc:meta])* $name:ident, $request:ident, $request_doc:literal) => {
        $(#[$doc])*
        #[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema, Default)]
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
        }

        #[doc = $request_doc]
        #[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema, Default)]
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
            /// A sampling value to start from; the other fields override it.
            #[serde(default, skip_serializing_if = "Option::is_none")]
            pub sampling: Option<$name>,
        }

        impl $request {
            /// The sampling this request describes: `sampling` overridden by the
            /// explicit fields.
            pub fn resolve(&self) -> $name {
                let base = self.sampling.unwrap_or_default();
                $name {
                    algorithm: self.algorithm.or(base.algorithm),
                    tolerance: self.tolerance.or(base.tolerance),
                    time_step: self.time_step.or(base.time_step),
                    decimals: self.decimals.or(base.decimals),
                    threshold: self.threshold.or(base.threshold),
                    start_threshold: self.start_threshold.or(base.start_threshold),
                    end_threshold: self.end_threshold.or(base.end_threshold),
                    smoothing: self.smoothing.or(base.smoothing),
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
                }
            }
        }
    };
}

/// The fields every per-kind sampling model shares, used to resolve a kind.
#[derive(Debug, Clone, Copy, PartialEq, Default)]
pub struct KindSampling {
    pub algorithm: Option<SamplingAlgorithm>,
    pub tolerance: Option<f64>,
    pub time_step: Option<f64>,
    pub decimals: Option<u32>,
    pub threshold: Option<f64>,
    pub start_threshold: Option<f64>,
    pub end_threshold: Option<f64>,
    pub smoothing: Option<MotionSmoothing>,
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
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema, Default)]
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
        fn kind<T: Copy + Into<KindSampling> + From<KindSampling>>(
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
            move_: kind(self.move_, over.move_),
            move_x: kind(self.move_x, over.move_x),
            move_y: kind(self.move_y, over.move_y),
            scale: kind(self.scale, over.scale),
            scale_vec: kind(self.scale_vec, over.scale_vec),
            rotate: kind(self.rotate, over.rotate),
            fade: kind(self.fade, over.fade),
            color: kind(self.color, over.color),
        }
    }

    /// The sampling for `kind`, or `None` for a kind the bake does not sample.
    /// `time_step` is the generate-level step used when no sampling sets one.
    pub fn resolve(
        &self,
        kind: StoryboardCommandKind,
        time_step: Option<f64>,
    ) -> Option<ResolvedSampling> {
        let (own, tolerance): (Option<KindSampling>, f64) = match kind {
            StoryboardCommandKind::Move => (self.move_.map(Into::into), 0.1),
            StoryboardCommandKind::MoveX => (self.move_x.map(Into::into), 0.1),
            StoryboardCommandKind::MoveY => (self.move_y.map(Into::into), 0.1),
            StoryboardCommandKind::Scale => (self.scale.map(Into::into), 0.001),
            StoryboardCommandKind::ScaleVec => (self.scale_vec.map(Into::into), 0.001),
            StoryboardCommandKind::Rotate => (self.rotate.map(Into::into), 0.001),
            StoryboardCommandKind::Fade => (self.fade.map(Into::into), 0.001),
            StoryboardCommandKind::Color => (self.color.map(Into::into), 0.002),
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
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema, Default)]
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
        self.sampling.unwrap_or_default().merged(&CommandSampling {
            algorithm: self.algorithm,
            time_step: self.time_step,
            decimals: self.decimals,
            threshold: self.threshold,
            start_threshold: self.start_threshold,
            end_threshold: self.end_threshold,
            smoothing: self.smoothing,
            move_: self.move_,
            move_x: self.move_x,
            move_y: self.move_y,
            scale: self.scale,
            scale_vec: self.scale_vec,
            rotate: self.rotate,
            fade: self.fade,
            color: self.color,
        })
    }
}

/// Shifts generated commands in time.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct CommandOffset {
    /// The offset in milliseconds added to the command times.
    pub offset: f64,
    /// The command kinds to shift; empty shifts every command, loop and trigger.
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}

/// Wraps generated commands in a loop group, like `startLoopGroup`.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct CommandLoop {
    /// How many times the loop repeats.
    pub count: i32,
    /// The loop start time in milliseconds (default: each sprite's first wrapped
    /// command); wrapped command times become relative to it.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start_time: Option<f64>,
    /// The command kinds to wrap; empty wraps every top-level command.
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}

/// Selects generated layers, sprites, objects and command kinds.
///
/// As `include`, a sprite is kept when it matches every non-empty list and only
/// the listed command kinds are kept. As `exclude`, a sprite is dropped when it
/// matches any non-empty list and the listed command kinds are dropped.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct GenerateFilter {
    /// Sprite or object names (a sprite's `setName`, an object's `name`; an
    /// object matches its sprites and children).
    #[serde(default)]
    pub names: Vec<String>,
    /// Storyboard layer identifiers (`Foreground`, or a named layer).
    #[serde(default)]
    pub layers: Vec<String>,
    /// Sprite texture paths.
    #[serde(default)]
    pub texture_paths: Vec<String>,
    /// Stored object ids (`Node2d.id`/`Node3d.id`; an object matches its sprites
    /// and children).
    #[serde(default)]
    pub ids: Vec<u64>,
    /// Command kinds.
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}

/// Sets the easing intensity of generated commands.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EasingIntensity {
    /// The easing intensity (`1` is the plain easing).
    pub intensity: f64,
    /// The command kinds to re-ease; empty re-eases every command.
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}

/// Options for `Generator.generate` and `Generator.generateScene`.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct GenerateOptions {
    /// The sample step in milliseconds for baked objects (default `16`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub time_step: Option<f64>,
    /// The command sampling, layered over the generator's configured sampling.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub sampling: Option<CommandSampling>,
    /// Time offsets applied to the generated commands.
    #[serde(default)]
    pub offsets: Vec<CommandOffset>,
    /// Loop groups wrapping the generated commands.
    #[serde(default)]
    pub loops: Vec<CommandLoop>,
    /// What to keep (everything when absent).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub include: Option<GenerateFilter>,
    /// What to drop (nothing when absent).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub exclude: Option<GenerateFilter>,
    /// Easing intensities applied to the generated commands.
    #[serde(default)]
    pub easing_intensities: Vec<EasingIntensity>,
}

/// `Generator.generate`: options for the built storyboard.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorGenerateRequest {
    /// The generate options (time step, sampling, filters, easing intensities,
    /// offsets and loops), from `Generator.createGenerateOptions`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub options: Option<GenerateOptions>,
}

impl GeneratorGenerateRequest {
    /// The generate options this request describes.
    pub fn resolve(&self) -> GenerateOptions {
        self.options.clone().unwrap_or_default()
    }
}

/// `Generator.createGenerateOptions`: build generate options.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct GenerateOptionsCreateRequest {
    /// The sample step in milliseconds for baked objects.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub time_step: Option<f64>,
    /// The command sampling, from `Generator.createSampling`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub sampling: Option<CommandSampling>,
    /// Time offsets, from `Generator.createCommandOffset`.
    #[serde(default)]
    pub offsets: Vec<CommandOffset>,
    /// Loop groups, from `Generator.createCommandLoop`.
    #[serde(default)]
    pub loops: Vec<CommandLoop>,
    /// What to keep, from `Generator.createGenerateFilter`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub include: Option<GenerateFilter>,
    /// What to drop, from `Generator.createGenerateFilter`.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub exclude: Option<GenerateFilter>,
    /// Easing intensities, from `Generator.createEasingIntensity`.
    #[serde(default)]
    pub easing_intensities: Vec<EasingIntensity>,
}

impl From<GenerateOptionsCreateRequest> for GenerateOptions {
    fn from(request: GenerateOptionsCreateRequest) -> Self {
        GenerateOptions {
            time_step: request.time_step,
            sampling: request.sampling,
            offsets: request.offsets,
            loops: request.loops,
            include: request.include,
            exclude: request.exclude,
            easing_intensities: request.easing_intensities,
        }
    }
}

/// `Generator.createCommandOffset`: build a command time offset.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct CommandOffsetCreateRequest {
    /// The offset in milliseconds.
    pub offset: f64,
    /// The command kinds to shift (default: every command).
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}

/// `Generator.createCommandLoop`: build a command loop.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct CommandLoopCreateRequest {
    /// How many times the loop repeats.
    pub count: i32,
    /// The loop start time in milliseconds (default: the first wrapped command).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub start_time: Option<f64>,
    /// The command kinds to wrap (default: every top-level command).
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}

/// `Generator.createGenerateFilter`: build an include or exclude filter.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct GenerateFilterCreateRequest {
    /// Sprite or object names.
    #[serde(default)]
    pub names: Vec<String>,
    /// Storyboard layer identifiers.
    #[serde(default)]
    pub layers: Vec<String>,
    /// Sprite texture paths.
    #[serde(default)]
    pub texture_paths: Vec<String>,
    /// Stored object ids.
    #[serde(default)]
    pub ids: Vec<u64>,
    /// Command kinds.
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}

/// `Generator.createEasingIntensity`: build an easing intensity.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema, Default)]
#[serde(rename_all = "camelCase")]
pub struct EasingIntensityCreateRequest {
    /// The easing intensity.
    pub intensity: f64,
    /// The command kinds to re-ease (default: every command).
    #[serde(default)]
    pub kinds: Vec<StoryboardCommandKind>,
}
