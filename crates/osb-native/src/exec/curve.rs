#[allow(unused_imports)]
use super::*;

pub(super) fn easing_value(value: &Value) -> String {
    let t = value.get("t").and_then(Value::as_f64).unwrap_or(0.0) as f32;
    to_json(&EasingResult {
        value: crate::json::easing_value(value).apply(t) as f64,
    })
}

pub(super) fn fft_op(value: &Value) -> String {
    let Some(path) = value.get("path").and_then(Value::as_str) else {
        return error_json("fft requires `path`");
    };
    let time = value.get("time").and_then(Value::as_f64).unwrap_or(0.0);
    let magnitudes = value
        .get("magnitudes")
        .and_then(Value::as_u64)
        .unwrap_or(64) as usize;
    let easing = crate::json::easing(value);
    let cutoff = value.get("cutoff").and_then(Value::as_f64).unwrap_or(0.0);
    let frequency_cutoff = value.get("frequencyCutoff").and_then(Value::as_f64);
    let split_channels = value.get("splitChannels").and_then(Value::as_bool);
    let stretch = value.get("stretch").and_then(Value::as_f64);
    let floating_point_values = value
        .get("floatingPointValues")
        .and_then(Value::as_u64)
        .map(|count| count as usize);
    let length_multiplier = value
        .get("lengthMultiplier")
        .and_then(Value::as_u64)
        .map(|count| count as usize);
    let advanced = frequency_cutoff.is_some()
        || split_channels.is_some()
        || stretch.is_some()
        || floating_point_values.is_some()
        || length_multiplier.is_some();
    match AudioBuffer::from_wav_file(path) {
        Ok(audio) => {
            let magnitudes = if advanced {
                audio.get_fft_advanced(
                    time,
                    magnitudes,
                    easing,
                    frequency_cutoff.unwrap_or(0.0),
                    split_channels.unwrap_or(false),
                    stretch.unwrap_or(1.0),
                    floating_point_values.unwrap_or(1024),
                    length_multiplier.unwrap_or(10),
                )
            } else {
                audio.get_fft(time, magnitudes, easing, cutoff)
            };
            to_json(&FftResult { magnitudes })
        }
        Err(error) => error_json(&error.to_string()),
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

pub(super) fn curve_length_op(value: &Value) -> String {
    let request: CurveRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&ScalarResult {
            value: curve.length(),
        }),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_flatten_op(value: &Value) -> String {
    let request: CurveRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&PointListResult {
            points: curve.flatten(),
        }),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_bounding_box_op(value: &Value) -> String {
    let request: CurveRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&curve.bounding_box()),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_point_op(value: &Value) -> String {
    let request: CurvePointRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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

pub(super) fn curve_tangent_op(value: &Value) -> String {
    let request: CurvePointRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&curve.tangent_at(request.t)),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_sample_op(value: &Value) -> String {
    let request: CurveSampleRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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

pub(super) fn simplify_op(value: &Value) -> String {
    let request: SimplifyRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let points: Vec<Vec2> = request.points.iter().map(|p| Vec2::new(p.x, p.y)).collect();
    let points: Vec<osb_api::math::Vector2> = osb_core::curve::simplify(&points, request.tolerance)
        .into_iter()
        .collect();
    to_json(&PointListResult { points })
}

pub(super) fn curve_normal_op(value: &Value) -> String {
    let request: CurvePointRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&curve.normal_at(request.t)),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_curvature_op(value: &Value) -> String {
    let request: CurvePointRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&ScalarResult {
            value: curve.curvature_at(request.t),
        }),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_distance_to_op(value: &Value) -> String {
    let request: CurveDistanceRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => to_json(&ScalarResult {
            value: curve.distance_to_point(Vec2::new(request.point.x, request.point.y)),
        }),
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_offset_op(value: &Value) -> String {
    let request: CurveOffsetRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    match curve_from_spec(&request.curve) {
        Ok(curve) => {
            let points: Vec<osb_api::math::Vector2> =
                curve.offset(request.distance).into_iter().collect();
            to_json(&PointListResult { points })
        }
        Err(error) => error_json(&error),
    }
}

pub(super) fn curve_arc_op(value: &Value) -> String {
    let request: ArcRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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

pub(super) fn curve_ellipse_op(value: &Value) -> String {
    let request: EllipseRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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

pub(super) fn curve_fit_op(value: &Value) -> String {
    let request: FitRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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

pub(super) fn curve_stroke_op(value: &Value) -> String {
    let request: StrokeRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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

pub(super) fn curve_boolean_op(value: &Value) -> String {
    let request: BooleanRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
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

pub(super) fn line_intersect_op(value: &Value) -> String {
    let request: LineIntersectRequest = match parse_request(value) {
        Ok(request) => request,
        Err(error) => return error_json(&error),
    };
    let point = osb_core::curve::line_intersection(
        Vec2::new(request.a1.x, request.a1.y),
        Vec2::new(request.a2.x, request.a2.y),
        Vec2::new(request.b1.x, request.b1.y),
        Vec2::new(request.b2.x, request.b2.y),
    );
    to_json(&OptionalPointResult { point })
}
