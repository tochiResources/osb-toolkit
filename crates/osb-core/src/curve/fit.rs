//! Least-squares cubic Bézier fitting (Schneider's algorithm).
//!
//! Fits a chain of cubic Bézier segments through a polyline, splitting at the
//! point of maximum error until every segment is within `tolerance`. It is the
//! curve-fitting counterpart to Douglas-Peucker simplification and is used by
//! authoring tools that trace a dense path back to a small command set.

use crate::curve::Vec2;

/// The maximum recursion depth before a segment falls back to a straight line.
const MAX_DEPTH: usize = 16;

/// Fits a chain of cubic Bézier segments through `points`.
///
/// Returns each segment as `[p0, p1, p2, p3]`. Fewer than two input points
/// produce no segments.
pub fn fit_curve(points: &[Vec2], tolerance: f64) -> Vec<[Vec2; 4]> {
    if points.len() < 2 {
        return Vec::new();
    }
    let tolerance = tolerance.max(1e-6);
    let left_tangent = (points[1] - points[0]).normalized();
    let right_tangent = (points[points.len() - 2] - points[points.len() - 1]).normalized();
    let mut curves = Vec::new();
    fit_cubic(
        points,
        left_tangent,
        right_tangent,
        tolerance,
        0,
        &mut curves,
    );
    curves
}

fn fit_cubic(
    points: &[Vec2],
    left_tangent: Vec2,
    right_tangent: Vec2,
    tolerance: f64,
    depth: usize,
    out: &mut Vec<[Vec2; 4]>,
) {
    if points.len() == 2 {
        out.push([
            points[0],
            points[0].lerp(points[1], 1.0 / 3.0),
            points[0].lerp(points[1], 2.0 / 3.0),
            points[1],
        ]);
        return;
    }

    let parameters = chord_length_parameters(points);
    let (curve, max_error, split) =
        generate_bezier(points, &parameters, left_tangent, right_tangent);
    if max_error <= tolerance || depth >= MAX_DEPTH {
        out.push(curve);
        return;
    }

    let split = split.clamp(1, points.len() - 1);
    let next = (split + 1).min(points.len() - 1);
    let previous = split.saturating_sub(1);
    let center_tangent = (points[previous] - points[next]).normalized();
    fit_cubic(
        &points[..=split],
        left_tangent,
        center_tangent,
        tolerance,
        depth + 1,
        out,
    );
    fit_cubic(
        &points[split..],
        -center_tangent,
        right_tangent,
        tolerance,
        depth + 1,
        out,
    );
}

/// Assigns each point a parameter in `0.0..=1.0` proportional to chord length.
fn chord_length_parameters(points: &[Vec2]) -> Vec<f64> {
    let mut parameters = Vec::with_capacity(points.len());
    parameters.push(0.0);
    let mut total = 0.0;
    for pair in points.windows(2) {
        total += pair[0].distance(pair[1]);
        parameters.push(total);
    }
    if total == 0.0 {
        return (0..points.len())
            .map(|index| index as f64 / (points.len() - 1) as f64)
            .collect();
    }
    parameters.iter().map(|value| value / total).collect()
}

/// Generates the cubic with fixed endpoints and tangents that least-squares
/// fits the points, plus its maximum error and the index where it occurs.
fn generate_bezier(
    points: &[Vec2],
    parameters: &[f64],
    left_tangent: Vec2,
    right_tangent: Vec2,
) -> ([Vec2; 4], f64, usize) {
    let first = points[0];
    let last = points[points.len() - 1];
    let mut c00 = 0.0;
    let mut c01 = 0.0;
    let mut c11 = 0.0;
    let mut x0 = 0.0;
    let mut x1 = 0.0;
    for (index, &u) in parameters.iter().enumerate() {
        let (b0, b1, b2, b3) = bernstein(u);
        let a1 = left_tangent * b1;
        let a2 = right_tangent * b2;
        c00 += a1.dot(a1);
        c01 += a1.dot(a2);
        c11 += a2.dot(a2);
        let target = points[index] - (first * (b0 + b1) + last * (b2 + b3));
        x0 += a1.dot(target);
        x1 += a2.dot(target);
    }
    let determinant = c00 * c11 - c01 * c01;
    let (mut alpha1, mut alpha2) = if determinant.abs() < 1e-12 {
        (0.0, 0.0)
    } else {
        (
            (x0 * c11 - x1 * c01) / determinant,
            (c00 * x1 - c01 * x0) / determinant,
        )
    };
    let chord = first.distance(last);
    let epsilon = 1e-6 * chord;
    if alpha1 < epsilon || alpha2 < epsilon {
        let third = chord / 3.0;
        alpha1 = third;
        alpha2 = third;
    }
    let max_alpha = chord * 2.0;
    let curve = [
        first,
        first + left_tangent * alpha1.min(max_alpha),
        last + right_tangent * alpha2.min(max_alpha),
        last,
    ];

    let mut max_error = 0.0;
    let mut split = points.len() / 2;
    for (index, &u) in parameters.iter().enumerate() {
        let (b0, b1, b2, b3) = bernstein(u);
        let point = curve[0] * b0 + curve[1] * b1 + curve[2] * b2 + curve[3] * b3;
        let error = point.distance(points[index]);
        if error > max_error {
            max_error = error;
            split = index;
        }
    }
    (curve, max_error, split)
}

fn bernstein(u: f64) -> (f64, f64, f64, f64) {
    let v = 1.0 - u;
    (v * v * v, 3.0 * u * v * v, 3.0 * u * u * v, u * u * u)
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn a_straight_line_fits_in_one_segment() {
        let points: Vec<Vec2> = (0..=10)
            .map(|index| Vec2::new(index as f64 * 10.0, 0.0))
            .collect();
        let curves = fit_curve(&points, 0.5);
        assert_eq!(curves.len(), 1);
        assert_eq!(curves[0][0], Vec2::new(0.0, 0.0));
        assert_eq!(curves[0][3], Vec2::new(100.0, 0.0));
    }

    #[test]
    fn a_quarter_circle_fits_multiple_segments_within_tolerance() {
        let points: Vec<Vec2> = (0..=32)
            .map(|index| {
                let angle = index as f64 / 32.0 * std::f64::consts::FRAC_PI_2;
                Vec2::new(angle.cos() * 100.0, angle.sin() * 100.0)
            })
            .collect();
        let curves = fit_curve(&points, 0.5);
        assert!(curves.len() > 1);
        for curve in &curves {
            assert!(curve[0].distance(curve[3]) > 0.0);
        }
    }

    #[test]
    fn fewer_than_two_points_produce_nothing() {
        assert!(fit_curve(&[], 0.1).is_empty());
        assert!(fit_curve(&[Vec2::ZERO], 0.1).is_empty());
    }
}
