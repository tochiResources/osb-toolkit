#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.identity",
    tag = "Matrix4",
    operation_id = "Matrix4.identity",
    description = "Return the 4x4 identity matrix.",
    request_body = Matrix4IdentityRequest,
    responses((status = 200, description = "Return the 4x4 identity matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_identity() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.multiply",
    tag = "Matrix4",
    operation_id = "Matrix4.multiply",
    description = "Multiply two 4x4 matrices.",
    request_body = Matrix4MultiplyRequest,
    responses((status = 200, description = "Multiply two 4x4 matrices.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_multiply() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.transpose",
    tag = "Matrix4",
    operation_id = "Matrix4.transpose",
    description = "Transpose a 4x4 matrix.",
    request_body = Matrix4TransposeRequest,
    responses((status = 200, description = "Transpose a 4x4 matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_transpose() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.determinant",
    tag = "Matrix4",
    operation_id = "Matrix4.determinant",
    description = "Compute the determinant of a 4x4 matrix.",
    request_body = Matrix4DeterminantRequest,
    responses((status = 200, description = "Compute the determinant of a 4x4 matrix.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_determinant() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.translation",
    tag = "Matrix4",
    operation_id = "Matrix4.translation",
    description = "Build a translation matrix.",
    request_body = Matrix4TranslationRequest,
    responses((status = 200, description = "Build a translation matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_translation() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.scale",
    tag = "Matrix4",
    operation_id = "Matrix4.scale",
    description = "Build a scale matrix.",
    request_body = Matrix4ScaleRequest,
    responses((status = 200, description = "Build a scale matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_scale() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.rotationX",
    tag = "Matrix4",
    operation_id = "Matrix4.rotationX",
    description = "Build a rotation matrix around the X axis (radians).",
    request_body = Matrix4RotationXRequest,
    responses((status = 200, description = "Build a rotation matrix around the X axis (radians).", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_rotation_x() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.rotationY",
    tag = "Matrix4",
    operation_id = "Matrix4.rotationY",
    description = "Build a rotation matrix around the Y axis (radians).",
    request_body = Matrix4RotationYRequest,
    responses((status = 200, description = "Build a rotation matrix around the Y axis (radians).", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_rotation_y() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.rotationZ",
    tag = "Matrix4",
    operation_id = "Matrix4.rotationZ",
    description = "Build a rotation matrix around the Z axis (radians).",
    request_body = Matrix4RotationZRequest,
    responses((status = 200, description = "Build a rotation matrix around the Z axis (radians).", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_rotation_z() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.fromEuler",
    tag = "Matrix4",
    operation_id = "Matrix4.fromEuler",
    description = "Build a rotation matrix from intrinsic XYZ Euler angles (radians).",
    request_body = Matrix4FromEulerRequest,
    responses((status = 200, description = "Build a rotation matrix from intrinsic XYZ Euler angles (radians).", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_from_euler() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.fromQuaternion",
    tag = "Matrix4",
    operation_id = "Matrix4.fromQuaternion",
    description = "Convert a quaternion to a rotation matrix.",
    request_body = Matrix4FromQuaternionRequest,
    responses((status = 200, description = "Convert a quaternion to a rotation matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_from_quaternion() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.transformPoint",
    tag = "Matrix4",
    operation_id = "Matrix4.transformPoint",
    description = "Project a 3D point through a 4x4 matrix.",
    request_body = Matrix4TransformPointRequest,
    responses((status = 200, description = "Project a 3D point through a 4x4 matrix.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_transform_point() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.transformVector",
    tag = "Matrix4",
    operation_id = "Matrix4.transformVector",
    description = "Transform a 4D vector by a 4x4 matrix.",
    request_body = Matrix4TransformVectorRequest,
    responses((status = 200, description = "Transform a 4D vector by a 4x4 matrix.", body = Vector4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_transform_vector() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.lookAt",
    tag = "Matrix4",
    operation_id = "Matrix4.lookAt",
    description = "Build a right-handed look-at view matrix.",
    request_body = Matrix4LookAtRequest,
    responses((status = 200, description = "Build a right-handed look-at view matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_look_at() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.perspective",
    tag = "Matrix4",
    operation_id = "Matrix4.perspective",
    description = "Build a right-handed perspective projection matrix.",
    request_body = Matrix4PerspectiveRequest,
    responses((status = 200, description = "Build a right-handed perspective projection matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_perspective() {}

#[utoipa::path(
    post,
    path = "/bridge/Matrix4.orthographic",
    tag = "Matrix4",
    operation_id = "Matrix4.orthographic",
    description = "Build a right-handed orthographic projection matrix.",
    request_body = Matrix4OrthographicRequest,
    responses((status = 200, description = "Build a right-handed orthographic projection matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn matrix4_orthographic() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.identity",
    tag = "Quaternion",
    operation_id = "Quaternion.identity",
    description = "Return the identity quaternion.",
    request_body = QuaternionIdentityRequest,
    responses((status = 200, description = "Return the identity quaternion.", body = QuaternionResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_identity() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.fromAxisAngle",
    tag = "Quaternion",
    operation_id = "Quaternion.fromAxisAngle",
    description = "Build a quaternion from an axis and an angle (radians).",
    request_body = QuaternionFromAxisAngleRequest,
    responses((status = 200, description = "Build a quaternion from an axis and an angle (radians).", body = QuaternionResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_from_axis_angle() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.fromEuler",
    tag = "Quaternion",
    operation_id = "Quaternion.fromEuler",
    description = "Build a quaternion from intrinsic XYZ Euler angles (radians).",
    request_body = QuaternionFromEulerRequest,
    responses((status = 200, description = "Build a quaternion from intrinsic XYZ Euler angles (radians).", body = QuaternionResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_from_euler() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.length",
    tag = "Quaternion",
    operation_id = "Quaternion.length",
    description = "Return the length of a quaternion.",
    request_body = QuaternionLengthRequest,
    responses((status = 200, description = "Return the length of a quaternion.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_length() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.normalize",
    tag = "Quaternion",
    operation_id = "Quaternion.normalize",
    description = "Normalize a quaternion to unit length.",
    request_body = QuaternionNormalizeRequest,
    responses((status = 200, description = "Normalize a quaternion to unit length.", body = QuaternionResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_normalize() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.toMatrix",
    tag = "Quaternion",
    operation_id = "Quaternion.toMatrix",
    description = "Convert a quaternion to a rotation matrix.",
    request_body = QuaternionToMatrixRequest,
    responses((status = 200, description = "Convert a quaternion to a rotation matrix.", body = Matrix4Result))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_to_matrix() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.conjugate",
    tag = "Quaternion",
    operation_id = "Quaternion.conjugate",
    description = "Return the conjugate of a quaternion.",
    request_body = QuaternionConjugateRequest,
    responses((status = 200, description = "Return the conjugate of a quaternion.", body = QuaternionResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_conjugate() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.dot",
    tag = "Quaternion",
    operation_id = "Quaternion.dot",
    description = "Compute the dot product of two quaternions.",
    request_body = QuaternionDotRequest,
    responses((status = 200, description = "Compute the dot product of two quaternions.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_dot() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.multiply",
    tag = "Quaternion",
    operation_id = "Quaternion.multiply",
    description = "Multiply two quaternions.",
    request_body = QuaternionMultiplyRequest,
    responses((status = 200, description = "Multiply two quaternions.", body = QuaternionResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_multiply() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.rotateVector",
    tag = "Quaternion",
    operation_id = "Quaternion.rotateVector",
    description = "Rotate a 3D vector by a quaternion.",
    request_body = QuaternionRotateVectorRequest,
    responses((status = 200, description = "Rotate a 3D vector by a quaternion.", body = Vector3Result))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_rotate_vector() {}

#[utoipa::path(
    post,
    path = "/bridge/Quaternion.slerp",
    tag = "Quaternion",
    operation_id = "Quaternion.slerp",
    description = "Spherically interpolate between two quaternions.",
    request_body = QuaternionSlerpRequest,
    responses((status = 200, description = "Spherically interpolate between two quaternions.", body = QuaternionResult))
)]
#[allow(dead_code)]
pub(crate) fn quaternion_slerp() {}
