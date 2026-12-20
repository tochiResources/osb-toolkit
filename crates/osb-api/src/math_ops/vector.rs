#[allow(unused_imports)]
use super::*;

/// Add two 2D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector2AddRequest {
    /// The first 2D vector.
    pub a: Vector2,
    /// The second 2D vector.
    pub b: Vector2,
}

/// Subtract two 2D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector2SubtractRequest {
    /// The first 2D vector.
    pub a: Vector2,
    /// The second 2D vector.
    pub b: Vector2,
}

/// Multiply two 2D vectors component-wise.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector2MultiplyRequest {
    /// The first 2D vector.
    pub a: Vector2,
    /// The second 2D vector.
    pub b: Vector2,
}

/// Scale a 2D vector by a scalar.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector2ScaleRequest {
    /// The vector to scale.
    pub value: Vector2,
    /// The scale factor.
    pub factor: f64,
}

/// Compute the dot product of two 2D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector2DotRequest {
    /// The first 2D vector.
    pub a: Vector2,
    /// The second 2D vector.
    pub b: Vector2,
}

/// Return the length of a 2D vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector2LengthRequest {
    /// The input vector.
    pub value: Vector2,
}

/// Return the squared length of a 2D vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector2LengthSquaredRequest {
    /// The input vector.
    pub value: Vector2,
}

/// Normalize a 2D vector to unit length.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector2NormalizeRequest {
    /// The vector to normalize.
    pub value: Vector2,
}

/// Return the distance between two 2D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector2DistanceRequest {
    /// The first 2D vector.
    pub a: Vector2,
    /// The second 2D vector.
    pub b: Vector2,
}

/// Linearly interpolate between two 2D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector2LerpRequest {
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
pub struct Vector2PerpendicularRequest {
    /// The input vector.
    pub value: Vector2,
}

/// Negate a 2D vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector2NegateRequest {
    /// The vector to negate.
    pub value: Vector2,
}

/// Return the component-wise minimum of two 2D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector2MinRequest {
    /// The first 2D vector.
    pub a: Vector2,
    /// The second 2D vector.
    pub b: Vector2,
}

/// Return the component-wise maximum of two 2D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector2MaxRequest {
    /// The first 2D vector.
    pub a: Vector2,
    /// The second 2D vector.
    pub b: Vector2,
}

/// Reflect a 2D vector about a normal.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector2ReflectRequest {
    /// The vector to reflect.
    pub vector: Vector2,
    /// The reflection normal.
    pub normal: Vector2,
}

/// Add two 3D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector3AddRequest {
    /// The first 3D vector.
    pub a: Vector3,
    /// The second 3D vector.
    pub b: Vector3,
}

/// Subtract two 3D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector3SubtractRequest {
    /// The first 3D vector.
    pub a: Vector3,
    /// The second 3D vector.
    pub b: Vector3,
}

/// Multiply two 3D vectors component-wise.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector3MultiplyRequest {
    /// The first 3D vector.
    pub a: Vector3,
    /// The second 3D vector.
    pub b: Vector3,
}

/// Scale a 3D vector by a scalar.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector3ScaleRequest {
    /// The vector to scale.
    pub value: Vector3,
    /// The scale factor.
    pub factor: f64,
}

/// Compute the dot product of two 3D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector3DotRequest {
    /// The first 3D vector.
    pub a: Vector3,
    /// The second 3D vector.
    pub b: Vector3,
}

/// Compute the cross product of two 3D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector3CrossRequest {
    /// The first 3D vector.
    pub a: Vector3,
    /// The second 3D vector.
    pub b: Vector3,
}

/// Return the length of a 3D vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector3LengthRequest {
    /// The input vector.
    pub value: Vector3,
}

/// Normalize a 3D vector to unit length.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector3NormalizeRequest {
    /// The vector to normalize.
    pub value: Vector3,
}

/// Linearly interpolate between two 3D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector3LerpRequest {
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
pub struct Vector3NegateRequest {
    /// The vector to negate.
    pub value: Vector3,
}

/// Return the XY components of a 3D vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector3XyRequest {
    /// The input vector.
    pub value: Vector3,
}

/// Add two 4D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector4AddRequest {
    /// The first 4D vector.
    pub a: Vector4,
    /// The second 4D vector.
    pub b: Vector4,
}

/// Subtract two 4D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector4SubtractRequest {
    /// The first 4D vector.
    pub a: Vector4,
    /// The second 4D vector.
    pub b: Vector4,
}

/// Scale a 4D vector by a scalar.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector4ScaleRequest {
    /// The vector to scale.
    pub value: Vector4,
    /// The scale factor.
    pub factor: f64,
}

/// Compute the dot product of two 4D vectors.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector4DotRequest {
    /// The first 4D vector.
    pub a: Vector4,
    /// The second 4D vector.
    pub b: Vector4,
}

/// Return the length of a 4D vector.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector4LengthRequest {
    /// The input vector.
    pub value: Vector4,
}

/// Normalize a 4D vector to unit length.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Vector4NormalizeRequest {
    /// The vector to normalize.
    pub value: Vector4,
}
