use serde::{Deserialize, Serialize};

/// A CSS-style cubic-bezier easing with an intensity about linear.
#[derive(Clone, Debug, PartialEq, Serialize, Deserialize)]
pub struct CubicBezierEasing {
    /// How strong the easing should be (`1` leaves the curve unchanged).
    #[serde(
        default = "default_cubic_bezier_intensity",
        skip_serializing_if = "is_default_cubic_bezier_intensity"
    )]
    pub intensity: f64,
    /// The first control point's x coordinate.
    pub x1: f64,
    /// The second control point's y coordinate.
    pub y1: f64,
    /// The second control point's x coordinate.
    pub x2: f64,
    /// The second control point's y coordinate.
    pub y2: f64,
}

fn default_cubic_bezier_intensity() -> f64 {
    2.0
}

fn is_default_cubic_bezier_intensity(value: &f64) -> bool {
    (*value - default_cubic_bezier_intensity()).abs() < f64::EPSILON
}

impl Default for CubicBezierEasing {
    fn default() -> Self {
        Self::new(0.0, 0.0, 1.0, 1.0)
    }
}

impl CubicBezierEasing {
    /// Creates a cubic-bezier easing from its four control-point coordinates with intensity 2.
    pub fn new(x1: f64, y1: f64, x2: f64, y2: f64) -> Self {
        Self {
            intensity: default_cubic_bezier_intensity(),
            x1,
            y1,
            x2,
            y2,
        }
    }

    /// Creates a cubic-bezier easing with an explicit intensity.
    pub fn with_intensity(x1: f64, y1: f64, x2: f64, y2: f64, intensity: f64) -> Self {
        Self {
            intensity,
            x1,
            y1,
            x2,
            y2,
        }
    }
}
