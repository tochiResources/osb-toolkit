#[allow(unused_imports)]
use super::*;

/// The rendered contours of a shape, after applying any polygon boolean.
pub(super) fn shape_contours(shape: &Shape, scale: f64) -> Vec<Vec<Vector2>> {
    let mut contours = match geometry(shape) {
        Some((points, true)) => vec![points],
        Some((points, false)) => vec![points],
        None => Vec::new(),
    };
    if let (Some(clip), Some(operation)) = (&shape.clip, shape.boolean_operation) {
        if let Some(subject) = contours.first().cloned() {
            let subject: Vec<Vec2> = subject
                .iter()
                .map(|point| Vec2::new(point.x * scale, point.y * scale))
                .collect();
            let clip: Vec<Vec2> = clip
                .iter()
                .map(|point| Vec2::new(point.x * scale, point.y * scale))
                .collect();
            let result = boolean(&subject, &clip, operation);
            if !result.is_empty() {
                return result
                    .into_iter()
                    .map(|contour| {
                        contour
                            .into_iter()
                            .map(|point| Vector2 {
                                x: point.x,
                                y: point.y,
                            })
                            .collect()
                    })
                    .collect();
            }
        }
    }
    contours = contours
        .into_iter()
        .map(|contour| {
            contour
                .into_iter()
                .map(|point| Vector2 {
                    x: point.x * scale,
                    y: point.y * scale,
                })
                .collect()
        })
        .collect();
    contours
}

/// The geometry of a shape: a point list and whether it is closed.
pub(super) fn geometry(shape: &Shape) -> Option<(Vec<Vector2>, bool)> {
    let (cx, cy) = (shape.center.x, shape.center.y);
    let half_w = (shape.size.x / 2.0).abs();
    let half_h = (shape.size.y / 2.0).abs();
    match shape.kind {
        ShapeKind::Rect => Some((
            vec![
                Vector2 {
                    x: cx - half_w,
                    y: cy - half_h,
                },
                Vector2 {
                    x: cx + half_w,
                    y: cy - half_h,
                },
                Vector2 {
                    x: cx + half_w,
                    y: cy + half_h,
                },
                Vector2 {
                    x: cx - half_w,
                    y: cy + half_h,
                },
            ],
            true,
        )),
        ShapeKind::RoundedRect => {
            let radius = shape
                .corner_radius
                .unwrap_or(0.0)
                .clamp(0.0, half_w.min(half_h));
            let corners = [
                (cx - half_w + radius, cy - half_h + radius, 180.0),
                (cx + half_w - radius, cy - half_h + radius, 270.0),
                (cx + half_w - radius, cy + half_h - radius, 0.0),
                (cx - half_w + radius, cy + half_h - radius, 90.0),
            ];
            let mut points = Vec::new();
            for (arc_x, arc_y, start) in corners {
                for step in 0..=8 {
                    let angle = (start + 90.0 * step as f64 / 8.0).to_radians();
                    points.push(Vector2 {
                        x: arc_x + radius * angle.cos(),
                        y: arc_y + radius * angle.sin(),
                    });
                }
            }
            Some((points, true))
        }
        ShapeKind::Ellipse | ShapeKind::Circle => {
            let (radius_x, radius_y) = if shape.kind == ShapeKind::Circle {
                (half_w, half_w)
            } else {
                (half_w, half_h)
            };
            const STEPS: usize = 64;
            let points = (0..STEPS)
                .map(|index| {
                    let angle = std::f64::consts::TAU * index as f64 / STEPS as f64;
                    Vector2 {
                        x: cx + radius_x * angle.cos(),
                        y: cy + radius_y * angle.sin(),
                    }
                })
                .collect();
            Some((points, true))
        }
        ShapeKind::Polygon => shape.points.clone().map(|points| (points, true)),
        ShapeKind::Path => shape.points.as_ref().map(|points| {
            let kind = shape
                .curve_kind
                .unwrap_or(osb_core::curve::CurveKind::CatmullRom);
            let points: Vec<Vec2> = points
                .iter()
                .map(|point| Vec2::new(point.x, point.y))
                .collect();
            let curve = match kind {
                osb_core::curve::CurveKind::Linear => Curve::Polyline(points),
                osb_core::curve::CurveKind::CatmullRom => Curve::CatmullRom(points),
                osb_core::curve::CurveKind::Quadratic => Curve::Bezier(points),
                osb_core::curve::CurveKind::Cubic | osb_core::curve::CurveKind::Bezier => {
                    Curve::Bezier(points)
                }
                osb_core::curve::CurveKind::BSpline => Curve::BSpline { points, degree: 3 },
                osb_core::curve::CurveKind::Nurbs => Curve::Nurbs {
                    points,
                    weights: Vec::new(),
                    degree: 3,
                },
            };
            let flattened = curve.flatten();
            (
                flattened
                    .into_iter()
                    .map(|point| Vector2 {
                        x: point.x,
                        y: point.y,
                    })
                    .collect(),
                false,
            )
        }),
        ShapeKind::Line => shape
            .points
            .as_ref()
            .and_then(|points| (points.len() >= 2).then(|| (vec![points[0], points[1]], false))),
        ShapeKind::Text => None,
    }
}

pub(super) fn contour_bounds(
    contours: &[Vec<Vector2>],
    canvas: &RgbaImage,
) -> (u32, u32, u32, u32) {
    let (mut min_x, mut min_y, mut max_x, mut max_y) = (
        f64::INFINITY,
        f64::INFINITY,
        f64::NEG_INFINITY,
        f64::NEG_INFINITY,
    );
    for contour in contours {
        for point in contour {
            min_x = min_x.min(point.x);
            min_y = min_y.min(point.y);
            max_x = max_x.max(point.x);
            max_y = max_y.max(point.y);
        }
    }
    if !min_x.is_finite() {
        return (0, 0, 0, 0);
    }
    let clamp_x = |value: f64| value.floor().clamp(0.0, (canvas.width() - 1) as f64) as u32;
    let clamp_y = |value: f64| value.floor().clamp(0.0, (canvas.height() - 1) as f64) as u32;
    (
        clamp_x(min_x),
        clamp_y(min_y),
        clamp_x(max_x),
        clamp_y(max_y),
    )
}

pub(super) fn point_in_contours(contours: &[Vec<Vector2>], x: f64, y: f64, rule: FillRule) -> bool {
    match rule {
        FillRule::EvenOdd => {
            contours
                .iter()
                .filter(|contour| point_in_polygon(contour, x, y))
                .count()
                % 2
                == 1
        }
        FillRule::NonZero => {
            contours
                .iter()
                .map(|contour| winding_number(contour, x, y))
                .sum::<i32>()
                != 0
        }
    }
}

pub(super) fn winding_number(points: &[Vector2], x: f64, y: f64) -> i32 {
    let count = points.len();
    if count < 3 {
        return 0;
    }
    let mut winding = 0;
    let mut j = count - 1;
    for i in 0..count {
        let (xi, yi) = (points[i].x, points[i].y);
        let (xj, yj) = (points[j].x, points[j].y);
        let cross = (xi - xj) * (y - yj) - (x - xj) * (yi - yj);
        if yi <= y {
            if yj > y && cross > 0.0 {
                winding += 1;
            }
        } else if yj <= y && cross < 0.0 {
            winding -= 1;
        }
        j = i;
    }
    winding
}

pub(super) fn point_in_polygon(points: &[Vector2], x: f64, y: f64) -> bool {
    let mut inside = false;
    let count = points.len();
    if count < 3 {
        return false;
    }
    let mut j = count - 1;
    for i in 0..count {
        let (xi, yi) = (points[i].x, points[i].y);
        let (xj, yj) = (points[j].x, points[j].y);
        if (yi > y) != (yj > y) && x < (xj - xi) * (y - yi) / (yj - yi) + xi {
            inside = !inside;
        }
        j = i;
    }
    inside
}
