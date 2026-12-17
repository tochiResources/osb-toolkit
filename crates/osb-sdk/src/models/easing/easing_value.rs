use crate::models;
use serde::{Deserialize, Serialize};

/// The easing accepted by storyboard commands: a named easing or a custom
/// CSS-style cubic-bezier curve.
#[derive(Clone, Debug, PartialEq, Serialize, Deserialize)]
#[serde(untagged)]
pub enum EasingValue {
    /// A named osu! storyboard easing.
    EasingValueOsbEasing(models::OsbEasing),
    /// A CSS-style cubic-bezier curve.
    EasingValueCubicBezier(Box<models::CubicBezierEasing>),
    /// A named easing with an intensity multiplier.
    EasingValueEasing(Box<models::Easing>),
}

impl Default for EasingValue {
    fn default() -> Self {
        Self::EasingValueOsbEasing(models::OsbEasing::default())
    }
}

impl From<models::OsbEasing> for EasingValue {
    fn from(value: models::OsbEasing) -> Self {
        Self::EasingValueOsbEasing(value)
    }
}

impl From<models::CubicBezierEasing> for EasingValue {
    fn from(value: models::CubicBezierEasing) -> Self {
        Self::EasingValueCubicBezier(Box::new(value))
    }
}

impl From<models::Easing> for EasingValue {
    fn from(value: models::Easing) -> Self {
        Self::EasingValueEasing(Box::new(value))
    }
}
