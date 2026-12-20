#[allow(unused_imports)]
use super::*;

/// Clamp a value to the inclusive range `min..=max`.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathClampRequest {
    /// The value to clamp.
    pub value: f64,
    /// The lower bound.
    pub min: f64,
    /// The upper bound.
    pub max: f64,
}

/// Clamp a value to the interval `0.0..=1.0`.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathClamp01Request {
    /// The value to clamp.
    pub value: f64,
}

/// Linearly interpolate between two scalars by `t`.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathLerpRequest {
    /// The value at `t = 0`.
    pub a: f64,
    /// The value at `t = 1`.
    pub b: f64,
    /// The interpolation factor.
    pub t: f64,
}

/// Remap a value from one range to another.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMapRangeRequest {
    /// The value to remap.
    pub value: f64,
    /// The input range start.
    pub in_min: f64,
    /// The input range end.
    pub in_max: f64,
    /// The output value at `inMin`.
    pub out_min: f64,
    /// The output value at `inMax`.
    pub out_max: f64,
}

/// Evaluate a smooth Hermite interpolation between two edges.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathSmoothstepRequest {
    /// The lower edge.
    pub edge0: f64,
    /// The upper edge.
    pub edge1: f64,
    /// The sample point.
    pub x: f64,
}

/// Convert radians to degrees.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathDegreesRequest {
    /// The angle in radians.
    pub radians: f64,
}

/// Convert degrees to radians.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathRadiansRequest {
    /// The angle in degrees.
    pub degrees: f64,
}

/// Round a value to the requested number of decimal digits.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathRoundToRequest {
    /// The value to round.
    pub value: f64,
    /// The number of decimal places.
    pub digits: i32,
}

/// Return the sign of a value (`-1`, `0` or `1`).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathSignRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Return the Euclidean distance from the origin to the point `(a, b)`.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathHypotRequest {
    /// The first leg.
    pub a: f64,
    /// The second leg.
    pub b: f64,
}

/// Return the smaller of two scalars.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMinRequest {
    /// The first scalar operand.
    pub a: f64,
    /// The second scalar operand.
    pub b: f64,
}

/// Return the larger of two scalars.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMaxRequest {
    /// The first scalar operand.
    pub a: f64,
    /// The second scalar operand.
    pub b: f64,
}

/// Raise `a` to the power `b`.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathPowRequest {
    /// The base.
    pub a: f64,
    /// The exponent.
    pub b: f64,
}

/// Return the absolute value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathAbsRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Round down to the nearest integer.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathFloorRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Round up to the nearest integer.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathCeilRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Round to the nearest integer.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathRoundRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Return the square root.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathSqrtRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Truncate toward zero.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathTruncRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Return the sine of an angle in radians.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathSinRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Return the cosine of an angle in radians.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathCosRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Return the tangent of an angle in radians.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathTanRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Return the arcsine in radians.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathAsinRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Return the arccosine in radians.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathAcosRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Return the arctangent in radians.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathAtanRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Return `e` raised to the value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathExpRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Return the natural logarithm.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathLogRequest {
    /// The scalar operand.
    pub value: f64,
}

/// Return the base-10 logarithm.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathLog10Request {
    /// The scalar operand.
    pub value: f64,
}

/// Return the base-2 logarithm.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathLog2Request {
    /// The scalar operand.
    pub value: f64,
}

/// Return the four-quadrant arctangent of `y / x`.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathAtan2Request {
    /// The numerator (Y coordinate).
    pub y: f64,
    /// The denominator (X coordinate).
    pub x: f64,
}
