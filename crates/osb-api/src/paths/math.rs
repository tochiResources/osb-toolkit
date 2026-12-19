#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/Math.clamp",
    tag = "Math",
    operation_id = "Math.clamp",
    description = "Clamp a value to the inclusive range `min..=max`.",
    request_body = MathClampRequest,
    responses((status = 200, description = "Clamp a value to the inclusive range `min..=max`.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_clamp() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.clamp01",
    tag = "Math",
    operation_id = "Math.clamp01",
    description = "Clamp a value to the interval `0.0..=1.0`.",
    request_body = MathClamp01Request,
    responses((status = 200, description = "Clamp a value to the interval `0.0..=1.0`.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_clamp01() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.lerp",
    tag = "Math",
    operation_id = "Math.lerp",
    description = "Linearly interpolate between two scalars by `t`.",
    request_body = MathLerpRequest,
    responses((status = 200, description = "Linearly interpolate between two scalars by `t`.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_lerp() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.mapRange",
    tag = "Math",
    operation_id = "Math.mapRange",
    description = "Remap a value from one range to another.",
    request_body = MathMapRangeRequest,
    responses((status = 200, description = "Remap a value from one range to another.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_map_range() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.smoothstep",
    tag = "Math",
    operation_id = "Math.smoothstep",
    description = "Evaluate a smooth Hermite interpolation between two edges.",
    request_body = MathSmoothstepRequest,
    responses((status = 200, description = "Evaluate a smooth Hermite interpolation between two edges.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_smoothstep() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.degrees",
    tag = "Math",
    operation_id = "Math.degrees",
    description = "Convert radians to degrees.",
    request_body = MathDegreesRequest,
    responses((status = 200, description = "Convert radians to degrees.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_degrees() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.radians",
    tag = "Math",
    operation_id = "Math.radians",
    description = "Convert degrees to radians.",
    request_body = MathRadiansRequest,
    responses((status = 200, description = "Convert degrees to radians.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_radians() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.roundTo",
    tag = "Math",
    operation_id = "Math.roundTo",
    description = "Round a value to the requested number of decimal digits.",
    request_body = MathRoundToRequest,
    responses((status = 200, description = "Round a value to the requested number of decimal digits.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_round_to() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.sign",
    tag = "Math",
    operation_id = "Math.sign",
    description = "Return the sign of a value (`-1`, `0` or `1`).",
    request_body = MathSignRequest,
    responses((status = 200, description = "Return the sign of a value (`-1`, `0` or `1`).", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_sign() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.hypot",
    tag = "Math",
    operation_id = "Math.hypot",
    description = "Return the Euclidean distance from the origin to the point `(a, b)`.",
    request_body = MathHypotRequest,
    responses((status = 200, description = "Return the Euclidean distance from the origin to the point `(a, b)`.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_hypot() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.min",
    tag = "Math",
    operation_id = "Math.min",
    description = "Return the smaller of two scalars.",
    request_body = MathMinRequest,
    responses((status = 200, description = "Return the smaller of two scalars.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_min() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.max",
    tag = "Math",
    operation_id = "Math.max",
    description = "Return the larger of two scalars.",
    request_body = MathMaxRequest,
    responses((status = 200, description = "Return the larger of two scalars.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_max() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.pow",
    tag = "Math",
    operation_id = "Math.pow",
    description = "Raise `a` to the power `b`.",
    request_body = MathPowRequest,
    responses((status = 200, description = "Raise `a` to the power `b`.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_pow() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.abs",
    tag = "Math",
    operation_id = "Math.abs",
    description = "Return the absolute value.",
    request_body = MathAbsRequest,
    responses((status = 200, description = "Return the absolute value.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_abs() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.floor",
    tag = "Math",
    operation_id = "Math.floor",
    description = "Round down to the nearest integer.",
    request_body = MathFloorRequest,
    responses((status = 200, description = "Round down to the nearest integer.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_floor() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.ceil",
    tag = "Math",
    operation_id = "Math.ceil",
    description = "Round up to the nearest integer.",
    request_body = MathCeilRequest,
    responses((status = 200, description = "Round up to the nearest integer.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_ceil() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.round",
    tag = "Math",
    operation_id = "Math.round",
    description = "Round to the nearest integer.",
    request_body = MathRoundRequest,
    responses((status = 200, description = "Round to the nearest integer.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_round() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.sqrt",
    tag = "Math",
    operation_id = "Math.sqrt",
    description = "Return the square root.",
    request_body = MathSqrtRequest,
    responses((status = 200, description = "Return the square root.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_sqrt() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.trunc",
    tag = "Math",
    operation_id = "Math.trunc",
    description = "Truncate toward zero.",
    request_body = MathTruncRequest,
    responses((status = 200, description = "Truncate toward zero.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_trunc() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.sin",
    tag = "Math",
    operation_id = "Math.sin",
    description = "Return the sine of an angle in radians.",
    request_body = MathSinRequest,
    responses((status = 200, description = "Return the sine of an angle in radians.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_sin() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.cos",
    tag = "Math",
    operation_id = "Math.cos",
    description = "Return the cosine of an angle in radians.",
    request_body = MathCosRequest,
    responses((status = 200, description = "Return the cosine of an angle in radians.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_cos() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.tan",
    tag = "Math",
    operation_id = "Math.tan",
    description = "Return the tangent of an angle in radians.",
    request_body = MathTanRequest,
    responses((status = 200, description = "Return the tangent of an angle in radians.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_tan() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.asin",
    tag = "Math",
    operation_id = "Math.asin",
    description = "Return the arcsine in radians.",
    request_body = MathAsinRequest,
    responses((status = 200, description = "Return the arcsine in radians.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_asin() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.acos",
    tag = "Math",
    operation_id = "Math.acos",
    description = "Return the arccosine in radians.",
    request_body = MathAcosRequest,
    responses((status = 200, description = "Return the arccosine in radians.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_acos() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.atan",
    tag = "Math",
    operation_id = "Math.atan",
    description = "Return the arctangent in radians.",
    request_body = MathAtanRequest,
    responses((status = 200, description = "Return the arctangent in radians.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_atan() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.exp",
    tag = "Math",
    operation_id = "Math.exp",
    description = "Return `e` raised to the value.",
    request_body = MathExpRequest,
    responses((status = 200, description = "Return `e` raised to the value.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_exp() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.log",
    tag = "Math",
    operation_id = "Math.log",
    description = "Return the natural logarithm.",
    request_body = MathLogRequest,
    responses((status = 200, description = "Return the natural logarithm.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_log() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.log10",
    tag = "Math",
    operation_id = "Math.log10",
    description = "Return the base-10 logarithm.",
    request_body = MathLog10Request,
    responses((status = 200, description = "Return the base-10 logarithm.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_log10() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.log2",
    tag = "Math",
    operation_id = "Math.log2",
    description = "Return the base-2 logarithm.",
    request_body = MathLog2Request,
    responses((status = 200, description = "Return the base-2 logarithm.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_log2() {}

#[utoipa::path(
    post,
    path = "/bridge/Math.atan2",
    tag = "Math",
    operation_id = "Math.atan2",
    description = "Return the four-quadrant arctangent of `y / x`.",
    request_body = MathAtan2Request,
    responses((status = 200, description = "Return the four-quadrant arctangent of `y / x`.", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn math_atan2() {}

#[utoipa::path(
    post,
    path = "/bridge/Box2.center",
    tag = "Box2",
    operation_id = "Box2.center",
    description = "Return the center point of a 2D bounding box.",
    request_body = Box2CenterRequest,
    responses((status = 200, description = "Return the center point of a 2D bounding box.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn box2_center() {}

#[utoipa::path(
    post,
    path = "/bridge/Box2.size",
    tag = "Box2",
    operation_id = "Box2.size",
    description = "Return the width and height of a 2D bounding box as a vector.",
    request_body = Box2SizeRequest,
    responses((status = 200, description = "Return the width and height of a 2D bounding box as a vector.", body = Vector2Result))
)]
#[allow(dead_code)]
pub(crate) fn box2_size() {}

#[utoipa::path(
    post,
    path = "/bridge/Box2.contains",
    tag = "Box2",
    operation_id = "Box2.contains",
    description = "Return whether a point lies inside or on a 2D bounding box.",
    request_body = Box2ContainsRequest,
    responses((status = 200, description = "Return whether a point lies inside or on a 2D bounding box.", body = BoolResult))
)]
#[allow(dead_code)]
pub(crate) fn box2_contains() {}

#[utoipa::path(
    post,
    path = "/bridge/Box2.fromCenterSize",
    tag = "Box2",
    operation_id = "Box2.fromCenterSize",
    description = "Build a 2D bounding box from its center and size.",
    request_body = Box2FromCenterSizeRequest,
    responses((status = 200, description = "Build a 2D bounding box from its center and size.", body = Box2Result))
)]
#[allow(dead_code)]
pub(crate) fn box2_from_center_size() {}

#[utoipa::path(
    post,
    path = "/bridge/Subdivision.sprite",
    tag = "Subdivision",
    operation_id = "Subdivision.sprite",
    description = "Subdivide a sprite into cells across a grid for rendering or spatial indexing.",
    request_body = SubdivisionRequest,
    responses((status = 200, description = "The subdivision cells", body = SubdivisionResult))
)]
#[allow(dead_code)]
pub(crate) fn subdivision_sprite() {}

#[utoipa::path(
    post,
    path = "/bridge/Orientation.resolve",
    tag = "Orientation",
    operation_id = "Orientation.resolve",
    description = "Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.",
    request_body = OrientationResolveRequest,
    responses((status = 200, description = "The resolved screen rotation and scale", body = ResolvedSpriteOutput))
)]
#[allow(dead_code)]
pub(crate) fn orientation_resolve() {}
