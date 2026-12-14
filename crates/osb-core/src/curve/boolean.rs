//! Polygon booleans.
//!
//! Union, intersection and difference of simple polygons, computed by the
//! canonical `i_overlay` sweep-line engine and returned as closed contours. The
//! polygons are interpreted with the even-odd fill rule, which is what shape
//! authoring expects for outlines with holes.

use i_overlay::core::fill_rule::FillRule;
use i_overlay::core::overlay_rule::OverlayRule;
use i_overlay::float::single::SingleFloatOverlay;

use crate::curve::Vec2;

/// The boolean operation to apply.
#[derive(
    Debug, Clone, Copy, PartialEq, Eq, serde::Serialize, serde::Deserialize, utoipa::ToSchema,
)]
#[serde(rename_all = "camelCase")]
pub enum BooleanOperation {
    /// The area covered by either polygon.
    Union,
    /// The area covered by both polygons.
    Intersection,
    /// The area of the subject not covered by the clip.
    Difference,
}

/// Applies a boolean operation to two polygons.
///
/// Returns every resulting contour (outer boundaries and holes) as a closed
/// point list.
pub fn boolean(subject: &[Vec2], clip: &[Vec2], operation: BooleanOperation) -> Vec<Vec<Vec2>> {
    if subject.len() < 3 || clip.len() < 3 {
        return Vec::new();
    }
    let subject = contour(subject);
    let clip = contour(clip);
    let rule = match operation {
        BooleanOperation::Union => OverlayRule::Union,
        BooleanOperation::Intersection => OverlayRule::Intersect,
        BooleanOperation::Difference => OverlayRule::Difference,
    };
    let shapes = subject.overlay(&clip, rule, FillRule::EvenOdd);
    shapes
        .into_iter()
        .flat_map(|shape| shape.into_iter())
        .map(|contour| {
            contour
                .into_iter()
                .map(|point| Vec2::new(point[0], point[1]))
                .collect()
        })
        .collect()
}

fn contour(points: &[Vec2]) -> Vec<[f64; 2]> {
    points.iter().map(|point| [point.x, point.y]).collect()
}

#[cfg(test)]
mod tests {
    use super::*;

    fn square(x: f64, y: f64, size: f64) -> Vec<Vec2> {
        vec![
            Vec2::new(x, y),
            Vec2::new(x + size, y),
            Vec2::new(x + size, y + size),
            Vec2::new(x, y + size),
        ]
    }

    fn area(contours: &[Vec<Vec2>]) -> f64 {
        contours
            .iter()
            .map(|contour| {
                let mut total = 0.0;
                for index in 0..contour.len() {
                    let current = contour[index];
                    let next = contour[(index + 1) % contour.len()];
                    total += current.x * next.y - next.x * current.y;
                }
                (total / 2.0).abs()
            })
            .sum()
    }

    #[test]
    fn overlapping_squares_union_and_intersection() {
        let subject = square(0.0, 0.0, 10.0);
        let clip = square(5.0, 5.0, 10.0);
        let union = boolean(&subject, &clip, BooleanOperation::Union);
        let intersection = boolean(&subject, &clip, BooleanOperation::Intersection);
        assert!((area(&union) - 175.0).abs() < 1e-6);
        assert!((area(&intersection) - 25.0).abs() < 1e-6);
    }

    #[test]
    fn difference_removes_the_clip() {
        let subject = square(0.0, 0.0, 10.0);
        let clip = square(5.0, 5.0, 10.0);
        let difference = boolean(&subject, &clip, BooleanOperation::Difference);
        assert!((area(&difference) - 75.0).abs() < 1e-6);
    }

    #[test]
    fn degenerate_polygons_produce_nothing() {
        let square = square(0.0, 0.0, 10.0);
        assert!(boolean(&[], &square, BooleanOperation::Union).is_empty());
        assert!(boolean(&square, &square[..2], BooleanOperation::Union).is_empty());
    }
}
