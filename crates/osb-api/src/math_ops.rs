//! Typed stateless `Math` helpers: scalar, vector, matrix, quaternion, box and
//! color operations exposed as dedicated wire requests/results instead of a
//! generic name/args dispatcher.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::enums::ColorName;
use crate::image_gen::RgbaColor;
use crate::math::{Box2, Color4, Matrix4, Quaternion, Vector2, Vector3, Vector4};

/// A single 4D vector value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Vector4Result {
    /// The computed result.
    pub value: Vector4,
}

/// A single 4x4 matrix value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Matrix4Result {
    /// The computed result.
    pub value: Matrix4,
}

/// A single quaternion value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct QuaternionResult {
    /// The computed result.
    pub value: Quaternion,
}

/// A single 2D box value.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
pub struct Box2Result {
    /// The computed result.
    pub value: Box2,
}

/// A single 8-bit RGBA color value.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct RgbaColorResult {
    /// The computed result.
    pub value: RgbaColor,
}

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

/// Add two 2D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2AddRequest {
    /// The first 2D vector.
    pub a: Vector2,
    /// The second 2D vector.
    pub b: Vector2,
}

/// Subtract two 2D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2SubtractRequest {
    /// The first 2D vector.
    pub a: Vector2,
    /// The second 2D vector.
    pub b: Vector2,
}

/// Multiply two 2D vectors component-wise.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2MultiplyRequest {
    /// The first 2D vector.
    pub a: Vector2,
    /// The second 2D vector.
    pub b: Vector2,
}

/// Scale a 2D vector by a scalar.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2ScaleRequest {
    /// The vector to scale.
    pub value: Vector2,
    /// The scale factor.
    pub factor: f64,
}

/// Compute the dot product of two 2D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2DotRequest {
    /// The first 2D vector.
    pub a: Vector2,
    /// The second 2D vector.
    pub b: Vector2,
}

/// Return the length of a 2D vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2LengthRequest {
    /// The input vector.
    pub value: Vector2,
}

/// Return the squared length of a 2D vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2LengthSquaredRequest {
    /// The input vector.
    pub value: Vector2,
}

/// Normalize a 2D vector to unit length.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2NormalizeRequest {
    /// The vector to normalize.
    pub value: Vector2,
}

/// Return the distance between two 2D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2DistanceRequest {
    /// The first 2D vector.
    pub a: Vector2,
    /// The second 2D vector.
    pub b: Vector2,
}

/// Linearly interpolate between two 2D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2LerpRequest {
    /// The vector at `t = 0`.
    pub a: Vector2,
    /// The vector at `t = 1`.
    pub b: Vector2,
    /// The interpolation factor.
    pub t: f64,
}

/// Return a 2D vector rotated 90 degrees counter-clockwise.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2PerpendicularRequest {
    /// The input vector.
    pub value: Vector2,
}

/// Negate a 2D vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2NegateRequest {
    /// The vector to negate.
    pub value: Vector2,
}

/// Return the component-wise minimum of two 2D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2MinRequest {
    /// The first 2D vector.
    pub a: Vector2,
    /// The second 2D vector.
    pub b: Vector2,
}

/// Return the component-wise maximum of two 2D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2MaxRequest {
    /// The first 2D vector.
    pub a: Vector2,
    /// The second 2D vector.
    pub b: Vector2,
}

/// Reflect a 2D vector about a normal.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2ReflectRequest {
    /// The vector to reflect.
    pub vector: Vector2,
    /// The reflection normal.
    pub normal: Vector2,
}

/// Add two 3D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3AddRequest {
    /// The first 3D vector.
    pub a: Vector3,
    /// The second 3D vector.
    pub b: Vector3,
}

/// Subtract two 3D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3SubtractRequest {
    /// The first 3D vector.
    pub a: Vector3,
    /// The second 3D vector.
    pub b: Vector3,
}

/// Multiply two 3D vectors component-wise.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3MultiplyRequest {
    /// The first 3D vector.
    pub a: Vector3,
    /// The second 3D vector.
    pub b: Vector3,
}

/// Scale a 3D vector by a scalar.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3ScaleRequest {
    /// The vector to scale.
    pub value: Vector3,
    /// The scale factor.
    pub factor: f64,
}

/// Compute the dot product of two 3D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3DotRequest {
    /// The first 3D vector.
    pub a: Vector3,
    /// The second 3D vector.
    pub b: Vector3,
}

/// Compute the cross product of two 3D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3CrossRequest {
    /// The first 3D vector.
    pub a: Vector3,
    /// The second 3D vector.
    pub b: Vector3,
}

/// Return the length of a 3D vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3LengthRequest {
    /// The input vector.
    pub value: Vector3,
}

/// Normalize a 3D vector to unit length.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3NormalizeRequest {
    /// The vector to normalize.
    pub value: Vector3,
}

/// Linearly interpolate between two 3D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3LerpRequest {
    /// The vector at `t = 0`.
    pub a: Vector3,
    /// The vector at `t = 1`.
    pub b: Vector3,
    /// The interpolation factor.
    pub t: f64,
}

/// Negate a 3D vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3NegateRequest {
    /// The vector to negate.
    pub value: Vector3,
}

/// Return the XY components of a 3D vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3XyRequest {
    /// The input vector.
    pub value: Vector3,
}

/// Add two 4D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec4AddRequest {
    /// The first 4D vector.
    pub a: Vector4,
    /// The second 4D vector.
    pub b: Vector4,
}

/// Subtract two 4D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec4SubtractRequest {
    /// The first 4D vector.
    pub a: Vector4,
    /// The second 4D vector.
    pub b: Vector4,
}

/// Scale a 4D vector by a scalar.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec4ScaleRequest {
    /// The vector to scale.
    pub value: Vector4,
    /// The scale factor.
    pub factor: f64,
}

/// Compute the dot product of two 4D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec4DotRequest {
    /// The first 4D vector.
    pub a: Vector4,
    /// The second 4D vector.
    pub b: Vector4,
}

/// Return the length of a 4D vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec4LengthRequest {
    /// The input vector.
    pub value: Vector4,
}

/// Normalize a 4D vector to unit length.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathVec4NormalizeRequest {
    /// The vector to normalize.
    pub value: Vector4,
}

/// Return the 4x4 identity matrix.
#[derive(Debug, Clone, Copy, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixIdentityRequest {}

/// Multiply two 4x4 matrices.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixMultiplyRequest {
    /// The left matrix.
    pub a: Matrix4,
    /// The right matrix.
    pub b: Matrix4,
}

/// Transpose a 4x4 matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixTransposeRequest {
    /// The matrix to transpose.
    pub value: Matrix4,
}

/// Compute the determinant of a 4x4 matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixDeterminantRequest {
    /// The input matrix.
    pub value: Matrix4,
}

/// Build a translation matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixTranslationRequest {
    /// The translation vector.
    pub translation: Vector3,
}

/// Build a scale matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixScaleRequest {
    /// The per-axis scale.
    pub scale: Vector3,
}

/// Build a rotation matrix around the X axis (radians).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixRotationXRequest {
    /// The rotation angle in radians.
    pub angle: f64,
}

/// Build a rotation matrix around the Y axis (radians).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixRotationYRequest {
    /// The rotation angle in radians.
    pub angle: f64,
}

/// Build a rotation matrix around the Z axis (radians).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixRotationZRequest {
    /// The rotation angle in radians.
    pub angle: f64,
}

/// Build a rotation matrix from intrinsic XYZ Euler angles (radians).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixFromEulerRequest {
    /// The X rotation in radians.
    pub x: f64,
    /// The Y rotation in radians.
    pub y: f64,
    /// The Z rotation in radians.
    pub z: f64,
}

/// Convert a quaternion to a rotation matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixFromQuaternionRequest {
    /// The quaternion to convert.
    pub quaternion: Quaternion,
}

/// Project a 3D point through a 4x4 matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixTransformPointRequest {
    /// The transform matrix.
    pub matrix: Matrix4,
    /// The point to transform.
    pub point: Vector3,
}

/// Transform a 4D vector by a 4x4 matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixTransformVectorRequest {
    /// The transform matrix.
    pub matrix: Matrix4,
    /// The vector to transform.
    pub vector: Vector4,
}

/// Build a right-handed look-at view matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixLookAtRequest {
    /// The eye position.
    pub eye: Vector3,
    /// The look-at target.
    pub target: Vector3,
    /// The up vector.
    pub up: Vector3,
}

/// Build a right-handed perspective projection matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixPerspectiveRequest {
    /// The vertical field of view in radians.
    pub fov_y: f64,
    /// The aspect ratio (width / height).
    pub aspect: f64,
    /// The near clip distance.
    pub near: f64,
    /// The far clip distance.
    pub far: f64,
}

/// Build a right-handed orthographic projection matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixOrthographicRequest {
    /// The left clip plane.
    pub left: f64,
    /// The right clip plane.
    pub right: f64,
    /// The bottom clip plane.
    pub bottom: f64,
    /// The top clip plane.
    pub top: f64,
    /// The near clip distance.
    pub near: f64,
    /// The far clip distance.
    pub far: f64,
}

/// Return the identity quaternion.
#[derive(Debug, Clone, Copy, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionIdentityRequest {}

/// Build a quaternion from an axis and an angle (radians).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionFromAxisAngleRequest {
    /// The rotation axis.
    pub axis: Vector3,
    /// The rotation angle in radians.
    pub angle: f64,
}

/// Build a quaternion from intrinsic XYZ Euler angles (radians).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionFromEulerRequest {
    /// The X rotation in radians.
    pub x: f64,
    /// The Y rotation in radians.
    pub y: f64,
    /// The Z rotation in radians.
    pub z: f64,
}

/// Return the length of a quaternion.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionLengthRequest {
    /// The input quaternion.
    pub quaternion: Quaternion,
}

/// Normalize a quaternion to unit length.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionNormalizeRequest {
    /// The quaternion to normalize.
    pub quaternion: Quaternion,
}

/// Convert a quaternion to a rotation matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionToMatrixRequest {
    /// The quaternion to convert.
    pub quaternion: Quaternion,
}

/// Return the conjugate of a quaternion.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionConjugateRequest {
    /// The input quaternion.
    pub quaternion: Quaternion,
}

/// Compute the dot product of two quaternions.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionDotRequest {
    /// The first quaternion.
    pub a: Quaternion,
    /// The second quaternion.
    pub b: Quaternion,
}

/// Multiply two quaternions.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionMultiplyRequest {
    /// The left quaternion.
    pub a: Quaternion,
    /// The right quaternion.
    pub b: Quaternion,
}

/// Rotate a 3D vector by a quaternion.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionRotateVectorRequest {
    /// The rotation quaternion.
    pub quaternion: Quaternion,
    /// The vector to rotate.
    pub vector: Vector3,
}

/// Spherically interpolate between two quaternions.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionSlerpRequest {
    /// The quaternion at `t = 0`.
    pub a: Quaternion,
    /// The quaternion at `t = 1`.
    pub b: Quaternion,
    /// The interpolation factor.
    pub t: f64,
}

/// Return the center point of a 2D bounding box.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathBoxCenterRequest {
    /// The input box.
    pub value: Box2,
}

/// Return the width and height of a 2D bounding box as a vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathBoxSizeRequest {
    /// The input box.
    pub value: Box2,
}

/// Return whether a point lies inside or on a 2D bounding box.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathBoxContainsRequest {
    /// The input box.
    pub value: Box2,
    /// The point to test.
    pub point: Vector2,
}

/// Build a 2D bounding box from its center and size.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathBoxFromCenterSizeRequest {
    /// The box center.
    pub center: Vector2,
    /// The box width and height.
    pub size: Vector2,
}

/// Build a color from an HSL vector `[h, s, l, a]`.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathColorFromHslRequest {
    /// The hue/saturation/lightness/alpha vector.
    pub hsl: Vector4,
}

/// Build a color from hue/saturation/brightness/alpha components.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathColorFromHsbRequest {
    /// The hue in turns.
    pub hue: f64,
    /// The saturation.
    pub saturation: f64,
    /// The brightness.
    pub brightness: f64,
    /// The alpha.
    pub alpha: f64,
}

/// Convert a color to its HSL vector `[h, s, l, a]`.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathColorToHslRequest {
    /// The input color.
    pub color: Color4,
}

/// Linearly interpolate between two colors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathColorLerpRequest {
    /// The color at `t = 0`.
    pub a: Color4,
    /// The color at `t = 1`.
    pub b: Color4,
    /// The interpolation factor.
    pub t: f64,
}

/// Multiply a color RGB channels by a factor, preserving alpha.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathColorMultiplyRgbRequest {
    /// The input color.
    pub color: Color4,
    /// The RGB multiplier.
    pub factor: f64,
}

/// Convert a color to 8-bit RGBA channels.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathColorToRgba8Request {
    /// The input color.
    pub color: Color4,
}

/// Return a named color from the OpenTK palette.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct MathColorNamedRequest {
    /// The palette color name.
    pub name: ColorName,
}
