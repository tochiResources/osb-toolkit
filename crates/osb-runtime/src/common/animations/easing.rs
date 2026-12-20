use serde::de::{self, MapAccess, SeqAccess, Visitor};
use serde::{Deserialize, Deserializer, Serialize};
use std::fmt;
use utoipa::ToSchema;

// Discriminants match osu!'s `.osb` easing ids so command records round-trip
// without a lookup table.
/// The 35 osu! storyboard easing functions.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Hash, Default, Serialize, Deserialize, ToSchema)]
#[repr(u8)]
pub enum OsbEasing {
    #[default]
    None = 0,
    Out = 1,
    In = 2,
    InQuad = 3,
    OutQuad = 4,
    InOutQuad = 5,
    InCubic = 6,
    OutCubic = 7,
    InOutCubic = 8,
    InQuart = 9,
    OutQuart = 10,
    InOutQuart = 11,
    InQuint = 12,
    OutQuint = 13,
    InOutQuint = 14,
    InSine = 15,
    OutSine = 16,
    InOutSine = 17,
    InExpo = 18,
    OutExpo = 19,
    InOutExpo = 20,
    InCirc = 21,
    OutCirc = 22,
    InOutCirc = 23,
    InElastic = 24,
    OutElastic = 25,
    OutElasticHalf = 26,
    OutElasticQuarter = 27,
    InOutElastic = 28,
    InBack = 29,
    OutBack = 30,
    InOutBack = 31,
    InBounce = 32,
    OutBounce = 33,
    InOutBounce = 34,
}

/// The default intensity used to warp cubic-bezier easing time values (`1`
/// leaves the curve's timing unchanged).
pub const DEFAULT_CUBIC_BEZIER_INTENSITY: f64 = 1.0;
/// The default intensity used by named easing wrappers (`1` leaves the named
/// easing unchanged).
pub const DEFAULT_NAMED_EASING_INTENSITY: f64 = 1.0;

fn default_cubic_bezier_intensity() -> f64 {
    DEFAULT_CUBIC_BEZIER_INTENSITY
}

/// Warps a normalized time `t` by an easing intensity while keeping the
/// endpoints fixed. An intensity of `1` leaves `t` unchanged.
pub fn intensity_time(t: f64, intensity: f64) -> f64 {
    let t = t.clamp(0.0, 1.0);
    if t <= 0.0 || t >= 1.0 {
        return t;
    }
    if t < 0.5 {
        (2.0 * t).powf(intensity) / 2.0
    } else {
        1.0 - (2.0 * (1.0 - t)).powf(intensity) / 2.0
    }
}

/// A CSS-style cubic-bezier easing with an intensity about linear.
///
/// The curve runs from `(0, 0)` to `(1, 1)` through control points `(x1, y1)`
/// and `(x2, y2)`. `intensity` warps the curve's timing while keeping both
/// endpoints fixed; the default is `1`.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CubicBezierEasing {
    /// The first control point's x coordinate.
    pub x1: f64,
    /// The first control point's y coordinate.
    pub y1: f64,
    /// The second control point's x coordinate.
    pub x2: f64,
    /// The second control point's y coordinate.
    pub y2: f64,
    /// How strong the easing should be (`>1` strengthens the deviation from
    /// linear, `<1` relaxes it toward linear).
    #[serde(
        default = "default_cubic_bezier_intensity",
        skip_serializing_if = "is_default_cubic_bezier_intensity"
    )]
    #[schema(default = 1.0)]
    pub intensity: f64,
}

fn is_default_cubic_bezier_intensity(value: &f64) -> bool {
    (*value - DEFAULT_CUBIC_BEZIER_INTENSITY).abs() < f64::EPSILON
}

impl Default for CubicBezierEasing {
    fn default() -> Self {
        CubicBezierEasing::new(0.0, 0.0, 1.0, 1.0)
    }
}

impl CubicBezierEasing {
    /// Creates a cubic-bezier easing from its four control-point coordinates.
    pub fn new(x1: f64, y1: f64, x2: f64, y2: f64) -> Self {
        CubicBezierEasing {
            x1,
            y1,
            x2,
            y2,
            intensity: default_cubic_bezier_intensity(),
        }
    }

    /// Creates a cubic-bezier easing with an explicit intensity.
    pub fn with_intensity(x1: f64, y1: f64, x2: f64, y2: f64, intensity: f64) -> Self {
        CubicBezierEasing {
            x1,
            y1,
            x2,
            y2,
            intensity,
        }
    }

    /// The four control-point coordinates as `[x1, y1, x2, y2]`.
    pub fn points(self) -> [f64; 4] {
        [self.x1, self.y1, self.x2, self.y2]
    }

    /// Applies this cubic-bezier easing to a normalized time in `0..=1`.
    pub fn apply(self, t: f64) -> f64 {
        let t = t.clamp(0.0, 1.0);
        if t <= 0.0 {
            return 0.0;
        }
        if t >= 1.0 {
            return 1.0;
        }
        if self.x1 == 0.0
            && self.y1 == 0.0
            && ((self.x2 == 0.0 && self.y2 == 0.0) || (self.x2 == 1.0 && self.y2 == 1.0))
        {
            return t;
        }
        let u = intensity_time(t, self.intensity);
        let omu = 1.0 - u;
        // Cubic Bezier y component for P0=(0,0), P1=(x1,y1), P2=(x2,y2), P3=(1,1).
        3.0 * omu * omu * u * self.y1 + 3.0 * omu * u * u * self.y2 + u * u * u
    }

    /// The exact cubic-bezier sub-curve between normalized times `t0..t1`
    /// (for a curve without an intensity warp). Returns `None` when the curve
    /// has an intensity warp or a flat vertical range.
    pub fn slice(self, t0: f64, t1: f64) -> Option<CubicBezierEasing> {
        let t0 = t0.clamp(0.0, 1.0);
        let t1 = t1.clamp(0.0, 1.0);
        if t1 <= t0 + 1e-12 {
            return None;
        }
        if (self.intensity - 1.0).abs() > 1e-12 {
            // With a warped time curve the slice is no longer an exact single
            // cubic bezier in normalized time. Fit one closely so the cut stays
            // one command while keeping the motion shape.
            let f0 = self.apply(t0);
            let f1 = self.apply(t1);
            let height = f1 - f0;
            if height.abs() <= 1e-12 {
                return None;
            }
            let samples = 24usize;
            let mut best: Option<(f64, f64, f64, f64)> = None;
            for intensity in [0.25, 0.5, 0.75, 1.0, 1.25, 1.5, 1.75, 2.0, 2.5, 3.0, 4.0] {
                let mut a = 0.0;
                let mut b = 0.0;
                let mut c = 0.0;
                let mut d = 0.0;
                let mut e = 0.0;
                for i in 0..=samples {
                    let s = i as f64 / samples as f64;
                    let time = t0 + (t1 - t0) * s;
                    let target = (self.apply(time) - f0) / height;
                    let u = crate::common::animations::intensity_time(s, intensity);
                    let v = 1.0 - u;
                    let b1 = 3.0 * v * v * u;
                    let b2 = 3.0 * v * u * u;
                    let rest = target - u * u * u;
                    a += b1 * b1;
                    b += b1 * b2;
                    c += b2 * b2;
                    d += b1 * rest;
                    e += b2 * rest;
                }
                let det = a * c - b * b;
                if det.abs() <= 1e-12 {
                    continue;
                }
                let y1 = (d * c - e * b) / det;
                let y2 = (e * a - d * b) / det;
                let mut error = 0.0;
                for i in 0..=samples {
                    let s = i as f64 / samples as f64;
                    let time = t0 + (t1 - t0) * s;
                    let target = (self.apply(time) - f0) / height;
                    let u = crate::common::animations::intensity_time(s, intensity);
                    let v = 1.0 - u;
                    let fit = 3.0 * v * v * u * y1 + 3.0 * v * u * u * y2 + u * u * u;
                    error += (fit - target).powi(2);
                }
                if best.is_none_or(|(best_error, _, _, _)| error < best_error) {
                    best = Some((error, y1, y2, intensity));
                }
            }
            let (_, y1, y2, intensity) = best?;
            return Some(CubicBezierEasing::with_intensity(
                self.x1, y1, self.x2, y2, intensity,
            ));
        }
        let point = |u: f64| {
            (
                bezier_axis(self.x1, self.x2, u),
                bezier_axis(self.y1, self.y2, u),
            )
        };
        let derivative = |u: f64| {
            let v = 1.0 - u;
            let dx = 3.0 * v * v * self.x1
                + 6.0 * v * u * (self.x2 - self.x1)
                + 3.0 * u * u * (1.0 - self.x2);
            let dy = 3.0 * v * v * self.y1
                + 6.0 * v * u * (self.y2 - self.y1)
                + 3.0 * u * u * (1.0 - self.y2);
            (dx, dy)
        };
        let (sx0, sy0) = point(t0);
        let (sx1, sy1) = point(t1);
        let (dx0, dy0) = derivative(t0);
        let (dx1, dy1) = derivative(t1);
        let du = t1 - t0;
        let (q1x, q1y) = (sx0 + du / 3.0 * dx0, sy0 + du / 3.0 * dy0);
        let (q2x, q2y) = (sx1 - du / 3.0 * dx1, sy1 - du / 3.0 * dy1);
        let width = sx1 - sx0;
        let height = sy1 - sy0;
        if height.abs() <= 1e-12 {
            return None;
        }
        let width = if width.abs() <= 1e-12 { 1.0 } else { width };
        Some(CubicBezierEasing::new(
            (q1x - sx0) / width,
            (q1y - sy0) / height,
            (q2x - sx0) / width,
            (q2y - sy0) / height,
        ))
    }
}

impl From<[f64; 4]> for CubicBezierEasing {
    fn from(points: [f64; 4]) -> Self {
        CubicBezierEasing::new(points[0], points[1], points[2], points[3])
    }
}

impl<'de> Deserialize<'de> for CubicBezierEasing {
    fn deserialize<D>(deserializer: D) -> Result<Self, D::Error>
    where
        D: Deserializer<'de>,
    {
        struct CubicBezierVisitor;

        impl<'de> Visitor<'de> for CubicBezierVisitor {
            type Value = CubicBezierEasing;

            fn expecting(&self, formatter: &mut fmt::Formatter) -> fmt::Result {
                formatter.write_str("a [x1, y1, x2, y2] array or cubic-bezier object")
            }

            fn visit_seq<A>(self, mut seq: A) -> Result<Self::Value, A::Error>
            where
                A: SeqAccess<'de>,
            {
                let x1 = seq
                    .next_element()?
                    .ok_or_else(|| de::Error::invalid_length(0, &self))?;
                let y1 = seq
                    .next_element()?
                    .ok_or_else(|| de::Error::invalid_length(1, &self))?;
                let x2 = seq
                    .next_element()?
                    .ok_or_else(|| de::Error::invalid_length(2, &self))?;
                let y2 = seq
                    .next_element()?
                    .ok_or_else(|| de::Error::invalid_length(3, &self))?;
                Ok(CubicBezierEasing::new(x1, y1, x2, y2))
            }

            fn visit_map<A>(self, mut map: A) -> Result<Self::Value, A::Error>
            where
                A: MapAccess<'de>,
            {
                let mut x1 = None;
                let mut y1 = None;
                let mut x2 = None;
                let mut y2 = None;
                let mut intensity = None;
                while let Some(key) = map.next_key::<String>()? {
                    match key.as_str() {
                        "x1" => x1 = Some(map.next_value()?),
                        "y1" => y1 = Some(map.next_value()?),
                        "x2" => x2 = Some(map.next_value()?),
                        "y2" => y2 = Some(map.next_value()?),
                        "intensity" => intensity = map.next_value()?,
                        _ => {
                            let _: serde::de::IgnoredAny = map.next_value()?;
                        }
                    }
                }
                Ok(CubicBezierEasing {
                    x1: x1.ok_or_else(|| de::Error::missing_field("x1"))?,
                    y1: y1.ok_or_else(|| de::Error::missing_field("y1"))?,
                    x2: x2.ok_or_else(|| de::Error::missing_field("x2"))?,
                    y2: y2.ok_or_else(|| de::Error::missing_field("y2"))?,
                    intensity: intensity.unwrap_or_else(default_cubic_bezier_intensity),
                })
            }
        }

        deserializer.deserialize_any(CubicBezierVisitor)
    }
}

const PI: f32 = std::f32::consts::PI;

impl OsbEasing {
    /// Applies the easing to a normalized `t` in `0.0..=1.0`.
    pub fn apply(self, t: f32) -> f32 {
        let t = t.clamp(0.0, 1.0);
        match self {
            OsbEasing::None => t,
            // osu! defines `In`/`Out` as the quadratic easings.
            OsbEasing::In | OsbEasing::InQuad => t * t,
            OsbEasing::Out | OsbEasing::OutQuad => t * (2.0 - t),
            OsbEasing::InOutQuad => {
                if t < 0.5 {
                    2.0 * t * t
                } else {
                    -1.0 + (4.0 - 2.0 * t) * t
                }
            }
            OsbEasing::InCubic => t * t * t,
            OsbEasing::OutCubic => {
                let u = t - 1.0;
                u * u * u + 1.0
            }
            OsbEasing::InOutCubic => {
                if t < 0.5 {
                    4.0 * t * t * t
                } else {
                    let u = 2.0 * t - 2.0;
                    (t - 1.0) * u * u + 1.0
                }
            }
            OsbEasing::InQuart => t * t * t * t,
            OsbEasing::OutQuart => {
                let u = t - 1.0;
                1.0 - u * u * u * u
            }
            OsbEasing::InOutQuart => {
                if t < 0.5 {
                    8.0 * t * t * t * t
                } else {
                    let u = t - 1.0;
                    1.0 - 8.0 * u * u * u * u
                }
            }
            OsbEasing::InQuint => t * t * t * t * t,
            OsbEasing::OutQuint => {
                let u = t - 1.0;
                u * u * u * u * u + 1.0
            }
            OsbEasing::InOutQuint => {
                if t < 0.5 {
                    16.0 * t * t * t * t * t
                } else {
                    let u = t - 1.0;
                    1.0 + 16.0 * u * u * u * u * u
                }
            }
            OsbEasing::InSine => 1.0 - (t * PI / 2.0).cos(),
            OsbEasing::OutSine => (t * PI / 2.0).sin(),
            OsbEasing::InOutSine => 0.5 - 0.5 * (PI * t).cos(),
            OsbEasing::InExpo => 2.0f32.powf(10.0 * (t - 1.0)),
            OsbEasing::OutExpo => 1.0 - 2.0f32.powf(-10.0 * t),
            OsbEasing::InOutExpo => {
                if t < 0.5 {
                    2.0f32.powf(20.0 * t - 10.0) / 2.0
                } else {
                    (2.0 - 2.0f32.powf(-20.0 * t + 10.0)) / 2.0
                }
            }
            OsbEasing::InCirc => 1.0 - (1.0 - t * t).sqrt(),
            OsbEasing::OutCirc => ((2.0 - t) * t).sqrt(),
            OsbEasing::InOutCirc => {
                if t < 0.5 {
                    (1.0 - (1.0 - 4.0 * t * t).sqrt()) / 2.0
                } else {
                    ((-(2.0 * t - 3.0) * (2.0 * t - 1.0)).sqrt() + 1.0) / 2.0
                }
            }
            OsbEasing::InElastic => {
                -2.0f32.powf(10.0 * (t - 1.0)) * ((t - 1.075) * 2.0 * PI / 0.3).sin()
            }
            OsbEasing::OutElastic => {
                2.0f32.powf(-10.0 * t) * ((t - 0.075) * 2.0 * PI / 0.3).sin() + 1.0
            }
            OsbEasing::OutElasticHalf => {
                2.0f32.powf(-10.0 * t) * ((0.5 * t - 0.075) * 2.0 * PI / 0.3).sin() + 1.0
            }
            OsbEasing::OutElasticQuarter => {
                2.0f32.powf(-10.0 * t) * ((0.25 * t - 0.075) * 2.0 * PI / 0.3).sin() + 1.0
            }
            OsbEasing::InOutElastic => {
                if t < 0.5 {
                    -(2.0f32.powf(20.0 * t - 10.0) * ((20.0 * t - 11.125) * 2.0 * PI / 4.5).sin())
                        / 2.0
                } else {
                    (2.0f32.powf(-20.0 * t + 10.0) * ((20.0 * t - 11.125) * 2.0 * PI / 4.5).sin())
                        / 2.0
                        + 1.0
                }
            }
            OsbEasing::InBack => {
                const S: f32 = 1.70158;
                t * t * ((S + 1.0) * t - S)
            }
            OsbEasing::OutBack => {
                const S: f32 = 1.70158;
                let u = t - 1.0;
                u * u * ((S + 1.0) * u + S) + 1.0
            }
            OsbEasing::InOutBack => {
                const S: f32 = 1.70158 * 1.525;
                if t < 0.5 {
                    let u = 2.0 * t;
                    (u * u * ((S + 1.0) * u - S)) / 2.0
                } else {
                    let u = 2.0 * t - 2.0;
                    (u * u * ((S + 1.0) * u + S) + 2.0) / 2.0
                }
            }
            OsbEasing::InBounce => 1.0 - out_bounce(1.0 - t),
            OsbEasing::OutBounce => out_bounce(t),
            OsbEasing::InOutBounce => {
                if t < 0.5 {
                    (1.0 - out_bounce(1.0 - 2.0 * t)) / 2.0
                } else {
                    (1.0 + out_bounce(2.0 * t - 1.0)) / 2.0
                }
            }
        }
    }

    pub fn from_id(id: u8) -> Option<OsbEasing> {
        if id <= 34 {
            Some(unsafe { std::mem::transmute::<u8, OsbEasing>(id) })
        } else {
            None
        }
    }

    /// The osu! `.osb` easing id (the discriminant).
    pub fn id(self) -> u8 {
        self as u8
    }
}

/// Evaluates a CSS-style cubic-bezier easing with control points
/// `(x1, y1)`, `(x2, y2)` at a normalized time `t`.
///
/// The curve runs from `(0, 0)` to `(1, 1)`; the x axis is solved for the
/// parameter `u` with Newton's method, then the y axis is evaluated there.
pub fn cubic_bezier(x1: f64, y1: f64, x2: f64, y2: f64, t: f64) -> f64 {
    let t = t.clamp(0.0, 1.0);
    if t <= 0.0 {
        return 0.0;
    }
    if t >= 1.0 {
        return 1.0;
    }
    let u = bezier_u(x1, x2, t);
    bezier_axis(y1, y2, u)
}

/// Solves the x-axis cubic `X(u) = t` for the curve parameter `u`.
fn bezier_u(x1: f64, x2: f64, t: f64) -> f64 {
    let mut u = t;
    for _ in 0..12 {
        let error = bezier_axis(x1, x2, u) - t;
        let slope = bezier_axis_derivative(x1, x2, u);
        if slope.abs() < 1e-7 {
            break;
        }
        let next = (u - error / slope).clamp(0.0, 1.0);
        if (next - u).abs() < 1e-9 {
            u = next;
            break;
        }
        u = next;
    }
    u
}

fn bezier_axis(a: f64, b: f64, u: f64) -> f64 {
    let v = 1.0 - u;
    3.0 * v * v * u * a + 3.0 * v * u * u * b + u * u * u
}

fn bezier_axis_derivative(a: f64, b: f64, u: f64) -> f64 {
    let v = 1.0 - u;
    3.0 * v * v * a + 6.0 * v * u * (b - a) + 3.0 * u * u * (1.0 - b)
}

fn out_bounce(t: f32) -> f32 {
    const N1: f32 = 7.5625;
    const D1: f32 = 2.75;
    if t < 1.0 / D1 {
        N1 * t * t
    } else if t < 2.0 / D1 {
        let t = t - 1.5 / D1;
        N1 * t * t + 0.75
    } else if t < 2.5 / D1 {
        let t = t - 2.25 / D1;
        N1 * t * t + 0.9375
    } else {
        let t = t - 2.625 / D1;
        N1 * t * t + 0.984375
    }
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn in_and_out_are_the_quadratic_easings() {
        for t in [0.1f32, 0.3, 0.5, 0.7, 0.9] {
            assert_eq!(OsbEasing::In.apply(t), OsbEasing::InQuad.apply(t));
            assert_eq!(OsbEasing::Out.apply(t), OsbEasing::OutQuad.apply(t));
        }
    }

    #[test]
    fn endpoints_are_fixed() {
        for id in 0..=34u8 {
            let e = OsbEasing::from_id(id).unwrap();
            assert!((e.apply(0.0) - 0.0).abs() < 0.02, "{e:?} at 0");
            assert!((e.apply(1.0) - 1.0).abs() < 0.02, "{e:?} at 1");
        }
    }

    #[test]
    fn linear_and_quad() {
        assert_eq!(OsbEasing::None.apply(0.25), 0.25);
        assert!((OsbEasing::InQuad.apply(0.5) - 0.25).abs() < 1e-6);
        assert!((OsbEasing::OutQuad.apply(0.5) - 0.75).abs() < 1e-6);
    }

    #[test]
    fn cubic_bezier_models_deserialize_and_intensity() {
        let array: CubicBezierEasing =
            serde_json::from_value(serde_json::json!([0.42, 0.0, 0.58, 1.0])).unwrap();
        assert_eq!(array, CubicBezierEasing::new(0.42, 0.0, 0.58, 1.0));
        assert_eq!(array.intensity, 1.0);
        assert_eq!(array.apply(0.0), 0.0);
        assert_eq!(array.apply(1.0), 1.0);
        assert_eq!(array.apply(-1.0), 0.0);
        assert_eq!(array.apply(2.0), 1.0);
        assert!((array.apply(0.5) - 0.5).abs() < 1e-9);

        let intensified: CubicBezierEasing = serde_json::from_value(serde_json::json!({
            "x1": 0.42, "y1": 0.0, "x2": 0.58, "y2": 1.0, "intensity": 2.0
        }))
        .unwrap();
        assert_eq!(intensified.intensity, 2.0);
        let warped = intensity_time(0.25, 2.0);
        let expected = 3.0 * (1.0 - warped).powi(2) * warped * 0.0
            + 3.0 * (1.0 - warped) * warped * warped * 1.0
            + warped.powi(3);
        assert!((intensified.apply(0.25) - expected).abs() < 1e-9);
        assert!(
            (array.apply(0.25)
                - CubicBezierEasing::with_intensity(0.42, 0.0, 0.58, 1.0, 1.0).apply(0.25))
            .abs()
                < 1e-9
        );
    }
}
