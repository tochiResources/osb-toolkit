//! Polyline stroking.
//!
//! Expands a centreline into a closed outline polygon by offsetting it to both
//! sides with miter joins. This is the stroking counterpart to
//! [`super::sample::offset`] and feeds outline generation, hit testing and
//! `.osb`-free shape authoring.

use crate::curve::Vec2;

/// The largest miter ratio before a join falls back to a bevelled corner.
const MITER_LIMIT: f64 = 10.0;

/// Offsets a polyline to one side, mitering interior joins.
pub fn offset_polyline(points: &[Vec2], distance: f64, closed: bool) -> Vec<Vec2> {
    let count = points.len();
    if count < 2 {
        return points.to_vec();
    }
    let mut out = Vec::with_capacity(count);
    for index in 0..count {
        let previous_direction = if index > 0 {
            (points[index] - points[index - 1]).normalized()
        } else if closed {
            (points[0] - points[count - 1]).normalized()
        } else {
            (points[1] - points[0]).normalized()
        };
        let next_direction = if index + 1 < count {
            (points[index + 1] - points[index]).normalized()
        } else if closed {
            (points[0] - points[count - 1]).normalized()
        } else {
            (points[count - 1] - points[count - 2]).normalized()
        };
        let previous_normal = previous_direction.perpendicular();
        let next_normal = next_direction.perpendicular();
        let denominator = 1.0 + previous_normal.dot(next_normal);
        let offset = if denominator.abs() < 1.0 / MITER_LIMIT {
            previous_normal * distance
        } else {
            (previous_normal + next_normal) * (distance / denominator)
        };
        out.push(points[index] + offset);
    }
    out
}

/// Expands a polyline into a closed outline polygon of the given total `width`.
///
/// The outline is the left offset followed by the reversed right offset; it is
/// not explicitly closed (the first and last points are distinct).
pub fn stroke_outline(points: &[Vec2], width: f64, closed: bool) -> Vec<Vec2> {
    if points.len() < 2 {
        return Vec::new();
    }
    let half = width.abs() / 2.0;
    let left = offset_polyline(points, half, closed);
    let right = offset_polyline(points, -half, closed);
    let mut outline = left;
    outline.extend(right.iter().rev().copied());
    outline
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn a_straight_line_strokes_into_a_rectangle() {
        let points = vec![Vec2::new(0.0, 0.0), Vec2::new(10.0, 0.0)];
        let outline = stroke_outline(&points, 2.0, false);
        assert_eq!(outline.len(), 4);
        let minimum_y = outline.iter().map(|point| point.y).fold(f64::MAX, f64::min);
        let maximum_y = outline.iter().map(|point| point.y).fold(f64::MIN, f64::max);
        assert!((minimum_y + 1.0).abs() < 1e-9);
        assert!((maximum_y - 1.0).abs() < 1e-9);
    }

    #[test]
    fn a_right_angle_join_is_mitered() {
        let points = vec![
            Vec2::new(0.0, 0.0),
            Vec2::new(10.0, 0.0),
            Vec2::new(10.0, 10.0),
        ];
        let outline = stroke_outline(&points, 2.0, false);
        assert_eq!(outline.len(), 6);
        assert!(outline
            .iter()
            .all(|point| point.x.is_finite() && point.y.is_finite()));
    }

    #[test]
    fn degenerate_inputs_are_safe() {
        assert!(stroke_outline(&[], 2.0, false).is_empty());
        assert!(stroke_outline(&[Vec2::ZERO], 2.0, false).is_empty());
    }
}
