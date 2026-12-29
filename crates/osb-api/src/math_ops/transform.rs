#[allow(unused_imports)]
use super::*;

/// Return the 4x4 identity matrix.
#[derive(Debug, Clone, Copy, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Matrix4IdentityRequest {}

/// Multiply two 4x4 matrices.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Matrix4MultiplyRequest {
    /// The left matrix.
    pub a: Matrix4,
    /// The right matrix.
    pub b: Matrix4,
}

/// Transpose a 4x4 matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Matrix4TransposeRequest {
    /// The matrix to transpose.
    pub value: Matrix4,
}

/// Compute the determinant of a 4x4 matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Matrix4DeterminantRequest {
    /// The input matrix.
    pub value: Matrix4,
}

/// Build a translation matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Matrix4TranslationRequest {
    /// The translation vector.
    pub translation: Vector3,
}

/// Build a scale matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Matrix4ScaleRequest {
    /// The per-axis scale.
    pub scale: Vector3,
}

/// Build a rotation matrix around the X axis (radians).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Matrix4RotationXRequest {
    /// The rotation angle in radians.
    pub angle: f64,
}

/// Build a rotation matrix around the Y axis (radians).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Matrix4RotationYRequest {
    /// The rotation angle in radians.
    pub angle: f64,
}

/// Build a rotation matrix around the Z axis (radians).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Matrix4RotationZRequest {
    /// The rotation angle in radians.
    pub angle: f64,
}

/// Build a rotation matrix from intrinsic XYZ Euler angles (radians).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Matrix4FromEulerRequest {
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
pub struct Matrix4FromQuaternionRequest {
    /// The quaternion to convert.
    pub quaternion: Quaternion,
}

/// Project a 3D point through a 4x4 matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Matrix4TransformPointRequest {
    /// The transform matrix.
    pub matrix: Matrix4,
    /// The point to transform.
    pub point: Vector3,
}

/// Transform a 4D vector by a 4x4 matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Matrix4TransformVectorRequest {
    /// The transform matrix.
    pub matrix: Matrix4,
    /// The vector to transform.
    pub vector: Vector4,
}

/// Build a right-handed look-at view matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Matrix4LookAtRequest {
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
pub struct Matrix4PerspectiveRequest {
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
pub struct Matrix4OrthographicRequest {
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
pub struct QuaternionIdentityRequest {}

/// Build a quaternion from an axis and an angle (radians).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct QuaternionFromAxisAngleRequest {
    /// The rotation axis.
    pub axis: Vector3,
    /// The rotation angle in radians.
    pub angle: f64,
}

/// Build a quaternion from intrinsic XYZ Euler angles (radians).
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct QuaternionFromEulerRequest {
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
pub struct QuaternionLengthRequest {
    /// The input quaternion.
    pub quaternion: Quaternion,
}

/// Normalize a quaternion to unit length.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct QuaternionNormalizeRequest {
    /// The quaternion to normalize.
    pub quaternion: Quaternion,
}

/// Convert a quaternion to a rotation matrix.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct QuaternionToMatrixRequest {
    /// The quaternion to convert.
    pub quaternion: Quaternion,
}

/// Return the conjugate of a quaternion.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct QuaternionConjugateRequest {
    /// The input quaternion.
    pub quaternion: Quaternion,
}

/// Compute the dot product of two quaternions.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct QuaternionDotRequest {
    /// The first quaternion.
    pub a: Quaternion,
    /// The second quaternion.
    pub b: Quaternion,
}

/// Multiply two quaternions.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct QuaternionMultiplyRequest {
    /// The left quaternion.
    pub a: Quaternion,
    /// The right quaternion.
    pub b: Quaternion,
}

/// Rotate a 3D vector by a quaternion.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct QuaternionRotateVectorRequest {
    /// The rotation quaternion.
    pub quaternion: Quaternion,
    /// The vector to rotate.
    pub vector: Vector3,
}

/// Spherically interpolate between two quaternions.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct QuaternionSlerpRequest {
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
pub struct Box2CenterRequest {
    /// The input box.
    pub value: Box2,
}

/// Return the width and height of a 2D bounding box as a vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Box2SizeRequest {
    /// The input box.
    pub value: Box2,
}

/// Return whether a point lies inside or on a 2D bounding box.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Box2ContainsRequest {
    /// The input box.
    pub value: Box2,
    /// The point to test.
    pub point: Vector2,
}

/// Build a 2D bounding box from its center and size.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Box2FromCenterSizeRequest {
    /// The box center.
    pub center: Vector2,
    /// The box width and height.
    pub size: Vector2,
}

/// Build a color from an HSL vector `[h, s, l, a]`.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorFromHslRequest {
    /// The hue/saturation/lightness/alpha vector.
    pub hsl: Vector4,
}

/// Build a color from hue/saturation/brightness/alpha components.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorFromHsbRequest {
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
pub struct ColorToHslRequest {
    /// The input color.
    pub color: Color4,
}

/// Linearly interpolate between two colors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorLerpRequest {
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
pub struct ColorMultiplyRgbRequest {
    /// The input color.
    pub color: Color4,
    /// The RGB multiplier.
    pub factor: f64,
}

/// Convert a color to 8-bit RGBA channels.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorToRgba8Request {
    /// The input color.
    pub color: Color4,
}

/// Return a named color from the OpenTK palette.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ColorNamedRequest {
    /// The palette color name.
    pub name: ColorName,
}
