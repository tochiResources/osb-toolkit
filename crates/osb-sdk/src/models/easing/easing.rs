use crate::models;
use serde::{Deserialize, Serialize};

/// A named easing wrapper with an intensity multiplier.
#[derive(Clone, Debug, PartialEq, Serialize, Deserialize)]
pub struct Easing {
    /// How strong the easing should be (`1` leaves the easing unchanged).
    #[serde(
        default = "default_named_easing_intensity",
        skip_serializing_if = "is_default_named_easing_intensity"
    )]
    pub intensity: f64,
    /// The named easing function.
    #[serde(default)]
    pub value: models::OsbEasing,
}

fn default_named_easing_intensity() -> f64 {
    1.0
}

fn is_default_named_easing_intensity(value: &f64) -> bool {
    (*value - default_named_easing_intensity()).abs() < f64::EPSILON
}

impl Default for Easing {
    fn default() -> Self {
        Self::new(models::OsbEasing::default())
    }
}

impl Easing {
    /// Creates a named easing wrapper with the default intensity.
    pub fn new(value: models::OsbEasing) -> Self {
        Self {
            intensity: default_named_easing_intensity(),
            value,
        }
    }

    /// Creates a named easing wrapper with an explicit intensity.
    pub fn with_intensity(value: models::OsbEasing, intensity: f64) -> Self {
        Self { intensity, value }
    }
}
