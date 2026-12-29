#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/Vector2.add",
    tag = "Vector2",
    operation_id = "Vector2.add",
    description = "Add two 2D vectors.",
    request_body = Vector2AddRequest,
    responses((status = 200, description = "Add two 2D vectors.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_add() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.subtract",
    tag = "Vector2",
    operation_id = "Vector2.subtract",
    description = "Subtract two 2D vectors.",
    request_body = Vector2SubtractRequest,
    responses((status = 200, description = "Subtract two 2D vectors.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_subtract() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.multiply",
    tag = "Vector2",
    operation_id = "Vector2.multiply",
    description = "Multiply two 2D vectors component-wise.",
    request_body = Vector2MultiplyRequest,
    responses((status = 200, description = "Multiply two 2D vectors component-wise.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_multiply() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.scale",
    tag = "Vector2",
    operation_id = "Vector2.scale",
    description = "Scale a 2D vector by a scalar.",
    request_body = Vector2ScaleRequest,
    responses((status = 200, description = "Scale a 2D vector by a scalar.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.dot",
    tag = "Vector2",
    operation_id = "Vector2.dot",
    description = "Compute the dot product of two 2D vectors.",
    request_body = Vector2DotRequest,
    responses((status = 200, description = "Compute the dot product of two 2D vectors.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_dot() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.length",
    tag = "Vector2",
    operation_id = "Vector2.length",
    description = "Return the length of a 2D vector.",
    request_body = Vector2LengthRequest,
    responses((status = 200, description = "Return the length of a 2D vector.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_length() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.lengthSquared",
    tag = "Vector2",
    operation_id = "Vector2.lengthSquared",
    description = "Return the squared length of a 2D vector.",
    request_body = Vector2LengthSquaredRequest,
    responses((status = 200, description = "Return the squared length of a 2D vector.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_length_squared() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.normalize",
    tag = "Vector2",
    operation_id = "Vector2.normalize",
    description = "Normalize a 2D vector to unit length.",
    request_body = Vector2NormalizeRequest,
    responses((status = 200, description = "Normalize a 2D vector to unit length.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_normalize() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.distance",
    tag = "Vector2",
    operation_id = "Vector2.distance",
    description = "Return the distance between two 2D vectors.",
    request_body = Vector2DistanceRequest,
    responses((status = 200, description = "Return the distance between two 2D vectors.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_distance() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.lerp",
    tag = "Vector2",
    operation_id = "Vector2.lerp",
    description = "Linearly interpolate between two 2D vectors.",
    request_body = Vector2LerpRequest,
    responses((status = 200, description = "Linearly interpolate between two 2D vectors.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_lerp() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.perpendicular",
    tag = "Vector2",
    operation_id = "Vector2.perpendicular",
    description = "Return a 2D vector rotated 90 degrees counter-clockwise.",
    request_body = Vector2PerpendicularRequest,
    responses((status = 200, description = "Return a 2D vector rotated 90 degrees counter-clockwise.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_perpendicular() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.negate",
    tag = "Vector2",
    operation_id = "Vector2.negate",
    description = "Negate a 2D vector.",
    request_body = Vector2NegateRequest,
    responses((status = 200, description = "Negate a 2D vector.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_negate() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.min",
    tag = "Vector2",
    operation_id = "Vector2.min",
    description = "Return the component-wise minimum of two 2D vectors.",
    request_body = Vector2MinRequest,
    responses((status = 200, description = "Return the component-wise minimum of two 2D vectors.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_min() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.max",
    tag = "Vector2",
    operation_id = "Vector2.max",
    description = "Return the component-wise maximum of two 2D vectors.",
    request_body = Vector2MaxRequest,
    responses((status = 200, description = "Return the component-wise maximum of two 2D vectors.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_max() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector2.reflect",
    tag = "Vector2",
    operation_id = "Vector2.reflect",
    description = "Reflect a 2D vector about a normal.",
    request_body = Vector2ReflectRequest,
    responses((status = 200, description = "Reflect a 2D vector about a normal.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn vector2_reflect() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.add",
    tag = "Vector3",
    operation_id = "Vector3.add",
    description = "Add two 3D vectors.",
    request_body = Vector3AddRequest,
    responses((status = 200, description = "Add two 3D vectors.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_add() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.subtract",
    tag = "Vector3",
    operation_id = "Vector3.subtract",
    description = "Subtract two 3D vectors.",
    request_body = Vector3SubtractRequest,
    responses((status = 200, description = "Subtract two 3D vectors.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_subtract() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.multiply",
    tag = "Vector3",
    operation_id = "Vector3.multiply",
    description = "Multiply two 3D vectors component-wise.",
    request_body = Vector3MultiplyRequest,
    responses((status = 200, description = "Multiply two 3D vectors component-wise.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_multiply() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.scale",
    tag = "Vector3",
    operation_id = "Vector3.scale",
    description = "Scale a 3D vector by a scalar.",
    request_body = Vector3ScaleRequest,
    responses((status = 200, description = "Scale a 3D vector by a scalar.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.dot",
    tag = "Vector3",
    operation_id = "Vector3.dot",
    description = "Compute the dot product of two 3D vectors.",
    request_body = Vector3DotRequest,
    responses((status = 200, description = "Compute the dot product of two 3D vectors.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_dot() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.cross",
    tag = "Vector3",
    operation_id = "Vector3.cross",
    description = "Compute the cross product of two 3D vectors.",
    request_body = Vector3CrossRequest,
    responses((status = 200, description = "Compute the cross product of two 3D vectors.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_cross() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.length",
    tag = "Vector3",
    operation_id = "Vector3.length",
    description = "Return the length of a 3D vector.",
    request_body = Vector3LengthRequest,
    responses((status = 200, description = "Return the length of a 3D vector.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_length() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.normalize",
    tag = "Vector3",
    operation_id = "Vector3.normalize",
    description = "Normalize a 3D vector to unit length.",
    request_body = Vector3NormalizeRequest,
    responses((status = 200, description = "Normalize a 3D vector to unit length.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_normalize() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.lerp",
    tag = "Vector3",
    operation_id = "Vector3.lerp",
    description = "Linearly interpolate between two 3D vectors.",
    request_body = Vector3LerpRequest,
    responses((status = 200, description = "Linearly interpolate between two 3D vectors.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_lerp() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.negate",
    tag = "Vector3",
    operation_id = "Vector3.negate",
    description = "Negate a 3D vector.",
    request_body = Vector3NegateRequest,
    responses((status = 200, description = "Negate a 3D vector.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_negate() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector3.xy",
    tag = "Vector3",
    operation_id = "Vector3.xy",
    description = "Return the XY components of a 3D vector.",
    request_body = Vector3XyRequest,
    responses((status = 200, description = "Return the XY components of a 3D vector.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn vector3_xy() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector4.add",
    tag = "Vector4",
    operation_id = "Vector4.add",
    description = "Add two 4D vectors.",
    request_body = Vector4AddRequest,
    responses((status = 200, description = "Add two 4D vectors.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn vector4_add() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector4.subtract",
    tag = "Vector4",
    operation_id = "Vector4.subtract",
    description = "Subtract two 4D vectors.",
    request_body = Vector4SubtractRequest,
    responses((status = 200, description = "Subtract two 4D vectors.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn vector4_subtract() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector4.scale",
    tag = "Vector4",
    operation_id = "Vector4.scale",
    description = "Scale a 4D vector by a scalar.",
    request_body = Vector4ScaleRequest,
    responses((status = 200, description = "Scale a 4D vector by a scalar.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn vector4_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector4.dot",
    tag = "Vector4",
    operation_id = "Vector4.dot",
    description = "Compute the dot product of two 4D vectors.",
    request_body = Vector4DotRequest,
    responses((status = 200, description = "Compute the dot product of two 4D vectors.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn vector4_dot() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector4.length",
    tag = "Vector4",
    operation_id = "Vector4.length",
    description = "Return the length of a 4D vector.",
    request_body = Vector4LengthRequest,
    responses((status = 200, description = "Return the length of a 4D vector.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn vector4_length() {}

#[utoipa::path(
    post,
    path = "/bridge/Vector4.normalize",
    tag = "Vector4",
    operation_id = "Vector4.normalize",
    description = "Normalize a 4D vector to unit length.",
    request_body = Vector4NormalizeRequest,
    responses((status = 200, description = "Normalize a 4D vector to unit length.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn vector4_normalize() {}
