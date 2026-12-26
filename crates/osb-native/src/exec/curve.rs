#[allow(unused_imports)]
use super::*;

pub(super) fn apply_easing_typed(request: osb_api::ApplyEasingRequest) -> String {
    to_json(&EasingResult {
        value: request.easing.apply(request.t as f32) as f64,
    })
}

pub(super) fn easing_value_typed(request: osb_api::EasingValueRequest) -> String {
    to_json(&EasingResult {
        value: request.easing.apply(request.t as f32) as f64,
    })
}

pub(super) fn easing_value(value: &Value) -> String {
    match parse_request::<osb_api::EasingValueRequest>(value) {
        Ok(request) => easing_value_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn fft_typed(request: osb_api::FftRequest) -> String {
    let time = request.time.unwrap_or(0.0);
    let magnitudes = request.magnitudes.unwrap_or(64);
    let easing = request.easing.unwrap_or_default();
    let cutoff = request.cutoff.unwrap_or(0.0);
    let advanced = request.frequency_cutoff.is_some()
        || request.split_channels.is_some()
        || request.stretch.is_some()
        || request.floating_point_values.is_some()
        || request.length_multiplier.is_some();
    match AudioBuffer::from_wav_file_cached(&request.path) {
        Ok(audio) => {
            let magnitudes = if advanced {
                audio.get_fft_advanced(
                    time,
                    magnitudes,
                    easing,
                    request.frequency_cutoff.unwrap_or(0.0),
                    request.split_channels.unwrap_or(false),
                    request.stretch.unwrap_or(1.0),
                    request.floating_point_values.unwrap_or(1024),
                    request.length_multiplier.unwrap_or(10),
                )
            } else {
                audio.get_fft(time, magnitudes, easing, cutoff)
            };
            to_json(&FftResult { magnitudes })
        }
        Err(error) => error_json(&error.to_string()),
    }
}

pub(super) fn fft_op(value: &Value) -> String {
    match parse_request::<osb_api::FftRequest>(value) {
        Ok(request) => fft_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_from_spec(spec: &CurveSpec) -> Result<Curve, String> {
    let points: Vec<Vec2> = spec.points.iter().map(|p| Vec2::new(p.x, p.y)).collect();
    match spec.kind {
        CurveKind::Linear => Ok(Curve::Polyline(points)),
        CurveKind::Quadratic => match points.as_slice() {
            [a, b, c] => Ok(Curve::Quadratic(*a, *b, *c)),
            _ => Err("a Quadratic curve needs exactly 3 points".to_string()),
        },
        CurveKind::Cubic => match points.as_slice() {
            [a, b, c, d] => Ok(Curve::Cubic(*a, *b, *c, *d)),
            _ => Err("a Cubic curve needs exactly 4 points".to_string()),
        },
        CurveKind::Bezier => Ok(Curve::Bezier(points)),
        CurveKind::CatmullRom => Ok(Curve::CatmullRom(points)),
        CurveKind::BSpline => Ok(Curve::BSpline {
            points,
            degree: spec.degree.unwrap_or(3) as usize,
        }),
        CurveKind::Nurbs => {
            let weights = spec
                .weights
                .clone()
                .unwrap_or_else(|| vec![1.0; points.len()]);
            if weights.len() != points.len() {
                return Err("a Nurbs curve needs one weight per point".to_string());
            }
            Ok(Curve::Nurbs {
                points,
                weights,
                degree: spec.degree.unwrap_or(3) as usize,
            })
        }
    }
}

pub(crate) fn request_filesystem(value: &Value) -> Result<osb_core::io::FilesystemContext, String> {
    match value.get("filesystem").and_then(Value::as_str) {
        Some(name) => osb_core::io::FilesystemContext::from_name(name)
            .ok_or_else(|| format!("unknown filesystem context: {name}")),
        None => Ok(osb_core::io::FilesystemContext::Native),
    }
}

pub(super) fn parse_request<T: serde::de::DeserializeOwned>(value: &Value) -> Result<T, String> {
    <T as serde::Deserialize>::deserialize(value).map_err(|error| error.to_string())
}

pub(super) fn curve_length_typed(request: CurveRequest) -> String {
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&ScalarResult {
            value: curve.length(),
        }),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_length_op(value: &Value) -> String {
    match parse_request::<CurveRequest>(value) {
        Ok(request) => curve_length_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_flatten_typed(request: CurveRequest) -> String {
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&PointListResult {
            points: curve.flatten(),
        }),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_flatten_op(value: &Value) -> String {
    match parse_request::<CurveRequest>(value) {
        Ok(request) => curve_flatten_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_bounding_box_typed(request: CurveRequest) -> String {
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&curve.bounding_box()),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_bounding_box_op(value: &Value) -> String {
    match parse_request::<CurveRequest>(value) {
        Ok(request) => curve_bounding_box_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_point_typed(request: CurvePointRequest) -> String {
    match curve_from_spec(&request.curve) {
        Ok(curve) => {
            let point = if request.by_arc_length.unwrap_or(false) {
                curve.point_at_length(request.t)
            } else {
                curve.point_at(request.t)
            };
            to_json(&point)
        }
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_point_op(value: &Value) -> String {
    match parse_request::<CurvePointRequest>(value) {
        Ok(request) => curve_point_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_tangent_typed(request: CurvePointRequest) -> String {
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&curve.tangent_at(request.t)),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_tangent_op(value: &Value) -> String {
    match parse_request::<CurvePointRequest>(value) {
        Ok(request) => curve_tangent_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_sample_typed(request: CurveSampleRequest) -> String {
    match curve_from_spec(&request.curve) {
        Ok(curve) => {
            let points: Vec<osb_api::math::Vector2> = curve
                .sample(request.count, request.by_arc_length.unwrap_or(false))
                .into_iter()
                .collect();
            to_json(&PointListResult { points })
        }
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_sample_op(value: &Value) -> String {
    match parse_request::<CurveSampleRequest>(value) {
        Ok(request) => curve_sample_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn simplify_typed(request: SimplifyRequest) -> String {
    let points: Vec<Vec2> = request.points.iter().map(|p| Vec2::new(p.x, p.y)).collect();
    let points: Vec<osb_api::math::Vector2> = osb_core::curve::simplify(&points, request.tolerance)
        .into_iter()
        .collect();
    to_json(&PointListResult { points })
}

pub(super) fn simplify_op(value: &Value) -> String {
    match parse_request::<SimplifyRequest>(value) {
        Ok(request) => simplify_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_normal_typed(request: CurvePointRequest) -> String {
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&curve.normal_at(request.t)),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_normal_op(value: &Value) -> String {
    match parse_request::<CurvePointRequest>(value) {
        Ok(request) => curve_normal_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_curvature_typed(request: CurvePointRequest) -> String {
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&ScalarResult {
            value: curve.curvature_at(request.t),
        }),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_curvature_op(value: &Value) -> String {
    match parse_request::<CurvePointRequest>(value) {
        Ok(request) => curve_curvature_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_distance_to_typed(request: CurveDistanceRequest) -> String {
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&ScalarResult {
            value: curve.distance_to_point(Vec2::new(request.point.x, request.point.y)),
        }),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_distance_to_op(value: &Value) -> String {
    match parse_request::<CurveDistanceRequest>(value) {
        Ok(request) => curve_distance_to_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_offset_typed(request: CurveOffsetRequest) -> String {
    match curve_from_spec(&request.curve) {
        Ok(curve) => {
            let points: Vec<osb_api::math::Vector2> =
                curve.offset(request.distance).into_iter().collect();
            to_json(&PointListResult { points })
        }
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_offset_op(value: &Value) -> String {
    match parse_request::<CurveOffsetRequest>(value) {
        Ok(request) => curve_offset_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_arc_typed(request: ArcRequest) -> String {
    let points: Vec<osb_api::math::Vector2> = osb_core::curve::arc_points(
        Vec2::new(request.center.x, request.center.y),
        request.radius,
        request.start_angle,
        request.sweep_angle,
        request.count.unwrap_or(64) as usize,
    )
    .into_iter()
    .collect();
    to_json(&PointListResult { points })
}

pub(super) fn curve_arc_op(value: &Value) -> String {
    match parse_request::<ArcRequest>(value) {
        Ok(request) => curve_arc_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_ellipse_typed(request: EllipseRequest) -> String {
    let points: Vec<osb_api::math::Vector2> = osb_core::curve::ellipse_points(
        Vec2::new(request.center.x, request.center.y),
        request.radius_x,
        request.radius_y,
        request.count.unwrap_or(64) as usize,
    )
    .into_iter()
    .collect();
    to_json(&PointListResult { points })
}

pub(super) fn curve_ellipse_op(value: &Value) -> String {
    match parse_request::<EllipseRequest>(value) {
        Ok(request) => curve_ellipse_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_fit_typed(request: FitRequest) -> String {
    let points: Vec<Vec2> = request
        .points
        .iter()
        .map(|point| Vec2::new(point.x, point.y))
        .collect();
    let curves = osb_core::curve::fit_curve(&points, request.tolerance)
        .into_iter()
        .map(|segment| CurveSpec {
            kind: CurveKind::Cubic,
            points: segment.into_iter().collect(),
            weights: None,
            degree: None,
        })
        .collect();
    to_json(&FitResult { curves })
}

pub(super) fn curve_fit_op(value: &Value) -> String {
    match parse_request::<FitRequest>(value) {
        Ok(request) => curve_fit_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_stroke_typed(request: StrokeRequest) -> String {
    let points: Vec<Vec2> = request
        .points
        .iter()
        .map(|point| Vec2::new(point.x, point.y))
        .collect();
    let outline: Vec<osb_api::math::Vector2> =
        osb_core::curve::stroke_outline(&points, request.width, request.closed.unwrap_or(false))
            .into_iter()
            .collect();
    to_json(&PointListResult { points: outline })
}

pub(super) fn curve_stroke_op(value: &Value) -> String {
    match parse_request::<StrokeRequest>(value) {
        Ok(request) => curve_stroke_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_boolean_typed(request: BooleanRequest) -> String {
    let subject: Vec<Vec2> = request
        .subject
        .iter()
        .map(|point| Vec2::new(point.x, point.y))
        .collect();
    let clip: Vec<Vec2> = request
        .clip
        .iter()
        .map(|point| Vec2::new(point.x, point.y))
        .collect();
    let contours = osb_core::curve::boolean(&subject, &clip, request.operation);
    to_json(&ContourListResult { contours })
}

pub(super) fn curve_boolean_op(value: &Value) -> String {
    match parse_request::<BooleanRequest>(value) {
        Ok(request) => curve_boolean_typed(request),
        Err(error) => error_json(&error),
    }
}

pub(super) fn line_intersect_typed(request: LineIntersectRequest) -> String {
    let point = osb_core::curve::line_intersection(
        Vec2::new(request.a1.x, request.a1.y),
        Vec2::new(request.a2.x, request.a2.y),
        Vec2::new(request.b1.x, request.b1.y),
        Vec2::new(request.b2.x, request.b2.y),
    );
    to_json(&OptionalPointResult { point })
}

pub(super) fn line_intersect_op(value: &Value) -> String {
    match parse_request::<LineIntersectRequest>(value) {
        Ok(request) => line_intersect_typed(request),
        Err(error) => error_json(&error),
    }
}
