use crate::common::animations::OsbEasing;

/// A single keyframe: a value at a point in time (milliseconds) plus the easing
/// that governs the segment **from this keyframe to the next**.
///
/// OsbEasing is per-segment (like a CSS timing function or a GSAP ease), so a
/// keyframed channel preserves the shape of motion - not just the values - and
/// the command <-> channel bridge can round-trip a command's easing. The default
/// is [`OsbEasing::None`] (linear).
#[derive(Debug, Clone, PartialEq)]
pub struct Keyframe<T> {
    pub time: f64,
    pub value: T,
    pub easing: OsbEasing,
}

impl<T> Keyframe<T> {
    /// A linear keyframe.
    pub const fn new(time: f64, value: T) -> Self {
        Keyframe {
            time,
            value,
            easing: OsbEasing::None,
        }
    }

    /// A keyframe whose outgoing segment uses `easing`.
    pub const fn with_easing(time: f64, value: T, easing: OsbEasing) -> Self {
        Keyframe {
            time,
            value,
            easing,
        }
    }
}
