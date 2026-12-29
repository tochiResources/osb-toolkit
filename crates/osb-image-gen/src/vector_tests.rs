use crate::vector::*;
use osb_api::{BooleanOperation, Vector2};

mod tests {
    use super::*;

    #[test]
    fn flattens_transforms_trims_and_offsets_paths() {
        let path = BezierPath::polygon(
            vec![
                Vector2 { x: 0.0, y: 0.0 },
                Vector2 { x: 10.0, y: 0.0 },
                Vector2 { x: 10.0, y: 10.0 },
                Vector2 { x: 0.0, y: 10.0 },
            ],
            true,
        );
        assert_eq!(path.flatten(4).len(), 4);
        assert!((path.length(8) - 40.0).abs() < 1e-9);
        let full = path.trim(0.0, 100.0, 0.0);
        assert!(full.closed);
        let half = path.trim(0.0, 50.0, 0.0);
        assert!(!half.closed);
        assert!((half.length(8) - 20.0).abs() < 1e-6);
        let offset = path.offset(1.0);
        assert_eq!(offset.vertices.len(), 4);
        let rounded = path.round_corners(2.0, 4);
        assert!(rounded.vertices.len() > path.vertices.len());
        let bounds = path.bounds().unwrap();
        assert_eq!(bounds.0.x, 0.0);
        assert_eq!(bounds.1.y, 10.0);
        let transform = Transform2d::scale(Vector2 { x: 2.0, y: 2.0 })
            .compose(&Transform2d::rotate(90.0))
            .compose(&Transform2d::translate(Vector2 { x: 5.0, y: 0.0 }));
        let moved = path.transform(&transform);
        let bounds = moved.bounds().unwrap();
        assert!((bounds.0.x + 15.0).abs() < 1e-9);
        assert!(bounds.0.y.abs() < 1e-9);
        let copies = path.repeat(
            3,
            Vector2 { x: 10.0, y: 0.0 },
            0.0,
            1.0,
            Vector2 { x: 0.0, y: 0.0 },
        );
        assert_eq!(copies.len(), 3);
        assert!((copies[2].bounds().unwrap().0.x - 20.0).abs() < 1e-9);
    }

    #[test]
    fn curve_flattening_tolerance_and_booleans_are_deterministic() {
        let curve = BezierPath::new(
            vec![
                PathVertex {
                    position: Vector2 { x: 0.0, y: 0.0 },
                    in_handle: Vector2 { x: 0.0, y: 0.0 },
                    out_handle: Vector2 { x: 0.0, y: 10.0 },
                },
                PathVertex {
                    position: Vector2 { x: 10.0, y: 10.0 },
                    in_handle: Vector2 { x: 10.0, y: 0.0 },
                    out_handle: Vector2 { x: 10.0, y: 10.0 },
                },
            ],
            false,
        );
        let a = curve.flatten_tolerance(0.5);
        let b = curve.flatten_tolerance(0.5);
        assert_eq!(a, b);
        assert!(a.len() > 4);
        let square = BezierPath::polygon(
            vec![
                Vector2 { x: 0.0, y: 0.0 },
                Vector2 { x: 10.0, y: 0.0 },
                Vector2 { x: 10.0, y: 10.0 },
                Vector2 { x: 0.0, y: 10.0 },
            ],
            true,
        );
        let clip = BezierPath::polygon(
            vec![
                Vector2 { x: 5.0, y: 0.0 },
                Vector2 { x: 15.0, y: 0.0 },
                Vector2 { x: 15.0, y: 10.0 },
                Vector2 { x: 5.0, y: 10.0 },
            ],
            true,
        );
        let intersection = boolean_paths(&square, &clip, BooleanOperation::Intersection);
        assert!(!intersection.is_empty());
    }

    #[test]
    fn range_selectors_cover_shapes_modes_and_deterministic_randomize() {
        let mut selector = RangeSelector {
            units: SelectorUnits::Percent,
            shape: SelectorShape::RampUp,
            start: 0.0,
            end: 100.0,
            amount: 100.0,
            ..RangeSelector::default()
        };
        let weights = selector_weights(4, &selector);
        assert!(weights[0] < weights[3]);
        selector.shape = SelectorShape::Square;
        selector.start = 50.0;
        let half = selector_weights(4, &selector);
        assert_eq!(half[0], 0.0);
        assert_eq!(half[3], 1.0);
        selector.randomize = true;
        selector.seed = 7;
        let a = selector_weights(8, &selector);
        let b = selector_weights(8, &selector);
        assert_eq!(a, b);
        let mut current = vec![1.0; 4];
        selector.randomize = false;
        selector.start = 0.0;
        selector.end = 100.0;
        selector.mode = SelectorMode::Subtract;
        apply_selector(&mut current, &selector);
        assert!(current.iter().all(|value| value.abs() < 1e-9));
        selector.mode = SelectorMode::Intersect;
        let mut current = vec![1.0; 4];
        apply_selector(&mut current, &selector);
        assert!(current.iter().all(|value| (*value - 1.0).abs() < 1e-9));
    }
}
