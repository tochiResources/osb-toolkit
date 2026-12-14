//! B-spline and NURBS evaluation.
//!
//! Control points are joined by a clamped uniform B-spline of the requested
//! degree; a NURBS adds per-point weights and evaluates the rational form with
//! de Boor's algorithm. Uniform B-splines are the special case where every
//! weight is `1`.

use crate::curve::Vec2;

/// Evaluates a clamped uniform B-spline at the parametric position `t`.
pub fn bspline_point(points: &[Vec2], degree: usize, t: f64) -> Vec2 {
    let weights = vec![1.0; points.len()];
    spline_point(points, &weights, degree, t)
}

/// Evaluates a NURBS at the parametric position `t`.
pub fn nurbs_point(points: &[Vec2], weights: &[f64], degree: usize, t: f64) -> Vec2 {
    spline_point(points, weights, degree, t)
}

fn spline_point(points: &[Vec2], weights: &[f64], degree: usize, t: f64) -> Vec2 {
    match points.len() {
        0 => return Vec2::ZERO,
        1 => return points[0],
        _ => {}
    }
    let degree = degree.clamp(1, points.len() - 1);
    let knots = clamped_knots(points.len(), degree);
    let t = t.clamp(0.0, 1.0);
    let span = find_span(points.len(), degree, t, &knots);

    let mut work: Vec<[f64; 3]> = (0..=degree)
        .map(|index| {
            let point = points[span - degree + index];
            let weight = weights.get(span - degree + index).copied().unwrap_or(1.0);
            [point.x * weight, point.y * weight, weight]
        })
        .collect();

    for level in 1..=degree {
        for index in (level..=degree).rev() {
            let left = knots[span - degree + index];
            let right = knots[span + 1 + index - level];
            let alpha = if right == left {
                0.0
            } else {
                (t - left) / (right - left)
            };
            let (left, right) = work.split_at_mut(index);
            let previous = &left[index - 1];
            let current = &mut right[0];
            for (channel, slot) in current.iter_mut().enumerate() {
                *slot = previous[channel] * (1.0 - alpha) + *slot * alpha;
            }
        }
    }

    let weight = work[degree][2];
    if weight == 0.0 {
        points[span - degree]
    } else {
        Vec2::new(work[degree][0] / weight, work[degree][1] / weight)
    }
}

/// The clamped uniform knot vector for `count` control points of `degree`.
fn clamped_knots(count: usize, degree: usize) -> Vec<f64> {
    let n = count - 1;
    let mut knots = vec![0.0; n + degree + 2];
    let interior = n.saturating_sub(degree);
    for (index, knot) in knots.iter_mut().enumerate() {
        *knot = if index <= degree {
            0.0
        } else if index > n {
            1.0
        } else {
            (index - degree) as f64 / (interior + 1) as f64
        };
    }
    knots
}

/// The knot span that contains `t` (a modified binary search, as in the NURBS
/// book).
fn find_span(count: usize, degree: usize, t: f64, knots: &[f64]) -> usize {
    let n = count - 1;
    if t >= knots[n + 1] {
        return n;
    }
    if t <= knots[degree] {
        return degree;
    }
    let (mut low, mut high) = (degree, n + 1);
    let mut mid = (low + high) / 2;
    while t < knots[mid] || t >= knots[mid + 1] {
        if t < knots[mid] {
            high = mid;
        } else {
            low = mid;
        }
        mid = (low + high) / 2;
    }
    mid
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn a_uniform_bspline_interpolates_its_endpoints() {
        let points = vec![
            Vec2::new(0.0, 0.0),
            Vec2::new(50.0, 100.0),
            Vec2::new(100.0, 0.0),
            Vec2::new(150.0, 100.0),
        ];
        assert_eq!(bspline_point(&points, 3, 0.0), points[0]);
        assert_eq!(bspline_point(&points, 3, 1.0), points[3]);
    }

    #[test]
    fn weights_pull_the_curve_towards_the_weighted_point() {
        let points = vec![
            Vec2::new(0.0, 0.0),
            Vec2::new(50.0, 100.0),
            Vec2::new(100.0, 0.0),
        ];
        let uniform = bspline_point(&points, 2, 0.5);
        let weighted = nurbs_point(&points, &[1.0, 5.0, 1.0], 2, 0.5);
        assert!(weighted.y > uniform.y);
    }

    #[test]
    fn degenerate_degrees_and_counts_are_safe() {
        assert_eq!(bspline_point(&[], 3, 0.5), Vec2::ZERO);
        let single = vec![Vec2::new(4.0, 7.0)];
        assert_eq!(bspline_point(&single, 3, 0.5), single[0]);
        let two = vec![Vec2::new(0.0, 0.0), Vec2::new(10.0, 0.0)];
        assert_eq!(bspline_point(&two, 9, 0.5), Vec2::new(5.0, 0.0));
    }
}
