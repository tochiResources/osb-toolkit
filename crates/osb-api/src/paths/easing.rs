#[allow(unused_imports)]
use super::*;

#[utoipa::path(
    post,
    path = "/bridge/Easing.applyEasing",
    tag = "Easing",
    operation_id = "Easing.applyEasing",
    description = "Evaluate a named easing function at a normalized time in 0..1.",
    request_body = ApplyEasingRequest,
    responses((status = 200, description = "The eased value at `t`", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn apply_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.easingValue",
    tag = "Easing",
    operation_id = "Easing.easingValue",
    description = "Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.",
    request_body = EasingValueRequest,
    responses((status = 200, description = "The eased value at `t` for the named or cubic-bezier easing", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_value() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.length",
    tag = "Curve",
    operation_id = "Curve.length",
    description = "Return the arc length of the curve.",
    request_body = CurveRequest,
    responses((status = 200, description = "The curve's arc length", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_length() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.boundingBox",
    tag = "Curve",
    operation_id = "Curve.boundingBox",
    description = "Return the axis-aligned bounding box of a curve or polyline.",
    request_body = CurveRequest,
    responses((status = 200, description = "The curve's axis-aligned bounding box", body = Box2))
)]
#[allow(dead_code)]
pub(crate) fn curve_bounding_box() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.point",
    tag = "Curve",
    operation_id = "Curve.point",
    description = "Evaluate the curve at t parametrically or by arc length.",
    request_body = CurvePointRequest,
    responses((status = 200, description = "The point at `t`, parametrically or by arc length", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn curve_point() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.tangent",
    tag = "Curve",
    operation_id = "Curve.tangent",
    description = "Return the unit tangent vector at parameter t.",
    request_body = CurvePointRequest,
    responses((status = 200, description = "The unit tangent at `t`", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn curve_tangent() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.sample",
    tag = "Curve",
    operation_id = "Curve.sample",
    description = "Sample evenly spaced points along the curve.",
    request_body = CurveSampleRequest,
    responses((status = 200, description = "`count` points along the curve", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_sample() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.simplify",
    tag = "Curve",
    operation_id = "Curve.simplify",
    description = "Simplify a polyline with Douglas-Peucker tolerance.",
    request_body = SimplifyRequest,
    responses((status = 200, description = "The simplified polyline", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn simplify() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.normal",
    tag = "Curve",
    operation_id = "Curve.normal",
    description = "Return the unit normal vector at parameter t.",
    request_body = CurvePointRequest,
    responses((status = 200, description = "The unit normal at `t`", body = Vector2))
)]
#[allow(dead_code)]
pub(crate) fn curve_normal() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.curvature",
    tag = "Curve",
    operation_id = "Curve.curvature",
    description = "Return the signed curvature of the curve at parameter t.",
    request_body = CurvePointRequest,
    responses((status = 200, description = "The curvature at `t`", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_curvature() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.distanceTo",
    tag = "Curve",
    operation_id = "Curve.distanceTo",
    description = "Return the shortest distance from a point to the curve.",
    request_body = CurveDistanceRequest,
    responses((status = 200, description = "The distance from a point to the curve", body = ScalarResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_distance_to() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.offset",
    tag = "Curve",
    operation_id = "Curve.offset",
    description = "Offset a curve along its normal by a distance.",
    request_body = CurveOffsetRequest,
    responses((status = 200, description = "The polyline offset along the curve's normal", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_offset() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.arc",
    tag = "Curve",
    operation_id = "Curve.arc",
    description = "Sample points along a circular arc defined by center, radius and sweep angle.",
    request_body = ArcRequest,
    responses((status = 200, description = "Points along a circular arc", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_arc() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.ellipse",
    tag = "Curve",
    operation_id = "Curve.ellipse",
    description = "Sample points around an ellipse defined by center and radii.",
    request_body = EllipseRequest,
    responses((status = 200, description = "Points around an ellipse", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_ellipse() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.fit",
    tag = "Curve",
    operation_id = "Curve.fit",
    description = "Fit cubic Bezier segments to a polyline within a tolerance.",
    request_body = FitRequest,
    responses((status = 200, description = "The fitted cubic Bézier segments", body = FitResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_fit() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.stroke",
    tag = "Curve",
    operation_id = "Curve.stroke",
    description = "Build the closed outline of a stroked polyline with the given width.",
    request_body = StrokeRequest,
    responses((status = 200, description = "The closed stroke outline", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_stroke() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.boolean",
    tag = "Curve",
    operation_id = "Curve.boolean",
    description = "Combine two closed contours with a boolean polygon operation.",
    request_body = BooleanRequest,
    responses((status = 200, description = "The resulting contours", body = ContourListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_boolean() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.lineIntersect",
    tag = "Curve",
    operation_id = "Curve.lineIntersect",
    description = "Return the intersection of two line segments, or null when they do not cross.",
    request_body = LineIntersectRequest,
    responses((status = 200, description = "The intersection point, or null", body = OptionalPointResult))
)]
#[allow(dead_code)]
pub(crate) fn line_intersect() {}

#[utoipa::path(
    post,
    path = "/bridge/Curve.flatten",
    tag = "Curve",
    operation_id = "Curve.flatten",
    description = "Flatten a curve into a polyline of points.",
    request_body = CurveRequest,
    responses((status = 200, description = "The flattened polyline", body = PointListResult))
)]
#[allow(dead_code)]
pub(crate) fn curve_flatten() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.call",
    tag = "Easing",
    operation_id = "Easing.call",
    description = "Dispatch a raw easing helper by name.",
    request_body = HelperRequest,
    responses((status = 200, description = "The scalar easing value or sample list returned by the invoked easing helper", body = HelperResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_call() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.stretchEasing",
    tag = "Easing",
    operation_id = "Easing.stretchEasing",
    description = "Evaluate an easing over a subrange by remapping normalized time before applying it.",
    request_body = EasingStretchEasingRequest,
    responses((status = 200, description = "The eased value over the remapped subrange", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_stretch_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.amplifyEasing",
    tag = "Easing",
    operation_id = "Easing.amplifyEasing",
    description = "Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.",
    request_body = EasingAmplifyEasingRequest,
    responses((status = 200, description = "The amplified easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_amplify_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.reverseEasing",
    tag = "Easing",
    operation_id = "Easing.reverseEasing",
    description = "Time-reverse an easing function while keeping the endpoints fixed.",
    request_body = EasingReverseEasingRequest,
    responses((status = 200, description = "The time-reversed easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_reverse_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.mirrorEasing",
    tag = "Easing",
    operation_id = "Easing.mirrorEasing",
    description = "Mirror an easing about t = 0.5 while keeping the endpoints fixed.",
    request_body = EasingMirrorEasingRequest,
    responses((status = 200, description = "The mirrored easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_mirror_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.pingPongEasing",
    tag = "Easing",
    operation_id = "Easing.pingPongEasing",
    description = "Run an easing forward over the first half and backward over the second.",
    request_body = EasingPingPongEasingRequest,
    responses((status = 200, description = "The ping-ponged easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_ping_pong_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.repeatEasing",
    tag = "Easing",
    operation_id = "Easing.repeatEasing",
    description = "Tile an easing function a number of times across normalized time.",
    request_body = EasingRepeatEasingRequest,
    responses((status = 200, description = "The repeated easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_repeat_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.composeEasing",
    tag = "Easing",
    operation_id = "Easing.composeEasing",
    description = "Compose two easing functions as outer(inner(t)).",
    request_body = EasingComposeEasingRequest,
    responses((status = 200, description = "The composed easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_compose_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.blendEasing",
    tag = "Easing",
    operation_id = "Easing.blendEasing",
    description = "Blend the outputs of two easing functions by an amount in 0..1.",
    request_body = EasingBlendEasingRequest,
    responses((status = 200, description = "The blended easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_blend_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.bezierValue",
    tag = "Easing",
    operation_id = "Easing.bezierValue",
    description = "Evaluate a cubic-bezier easing curve at normalized time t.",
    request_body = EasingBezierValueRequest,
    responses((status = 200, description = "The cubic-bezier easing value at `t`", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_bezier_value() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.amplifyBezier",
    tag = "Easing",
    operation_id = "Easing.amplifyBezier",
    description = "Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.",
    request_body = EasingAmplifyBezierRequest,
    responses((status = 200, description = "The amplified cubic-bezier easing value at `t`", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_amplify_bezier() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.sampleEasing",
    tag = "Easing",
    operation_id = "Easing.sampleEasing",
    description = "Sample a named easing function into a list of evenly spaced values.",
    request_body = EasingSampleEasingRequest,
    responses((status = 200, description = "The evenly spaced easing samples", body = NumberListResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_sample_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.sampleBezier",
    tag = "Easing",
    operation_id = "Easing.sampleBezier",
    description = "Sample a cubic-bezier easing curve into a list of values.",
    request_body = EasingSampleBezierRequest,
    responses((status = 200, description = "The evenly spaced cubic-bezier samples", body = NumberListResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_sample_bezier() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.staggerEasing",
    tag = "Easing",
    operation_id = "Easing.staggerEasing",
    description = "Return the stagger offset for an element index and step.",
    request_body = EasingStaggerEasingRequest,
    responses((status = 200, description = "The stagger offset in milliseconds", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_stagger_easing() {}

#[utoipa::path(
    post,
    path = "/bridge/Easing.remapEasing",
    tag = "Easing",
    operation_id = "Easing.remapEasing",
    description = "Evaluate a piecewise easing remap defined by segments.",
    request_body = EasingRemapEasingRequest,
    responses((status = 200, description = "The remapped easing value", body = EasingResult))
)]
#[allow(dead_code)]
pub(crate) fn easing_remap_easing() {}
