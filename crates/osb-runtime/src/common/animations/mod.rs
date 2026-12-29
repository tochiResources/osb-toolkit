//! OsbEasing, keyframes and `KeyframedValue` interpolation - the dimension-agnostic
//! animation core shared by the 2D and 3D storyboarding layers.

mod keyframe;
mod keyframed_value;
pub mod keyframes;
mod osb_easing;
pub mod sampling;
pub mod timeline;

pub use keyframe::Keyframe;
pub use keyframed_value::{Interpolate, KeyframedValue};
pub use keyframes::{Axis, Channel, FlattenMode};
pub use osb_easing::{
    cubic_bezier, intensity_time, CubicBezierEasing, OsbEasing, DEFAULT_CUBIC_BEZIER_INTENSITY,
    DEFAULT_NAMED_EASING_INTENSITY,
};
pub use sampling::{
    ChannelReducers, ChannelSampling, MotionSmoothing, SamplingAlgorithm, SceneSampling,
};
pub use timeline::{flush_timeline, merge_timelines, Timeline, TimelineClip};
