use crate::curve::{Curve, Vec2};

/// The interpolation used by a slider's control points.
#[derive(Debug, Clone, Copy, PartialEq, Eq)]
pub enum CurveType {
    Linear,
    Bezier,
    Catmull,
    Perfect,
}

impl CurveType {
    pub fn from_char(c: char) -> Option<CurveType> {
        match c.to_ascii_uppercase() {
            'L' => Some(CurveType::Linear),
            'B' => Some(CurveType::Bezier),
            'C' => Some(CurveType::Catmull),
            'P' => Some(CurveType::Perfect),
            _ => None,
        }
    }
}

/// A slider's curve: the control points, per-control-point segment types and
/// the flattened polyline used for position sampling.
///
/// `control_point_types` aligns one-to-one with [`control_points`](Self::control_points),
/// matching osu!'s `PathControlPoint.Type`: `Some(type)` starts a new segment
/// at that point, while `None` continues the segment started by the previous
/// typed point. The first control point always carries a type.
#[derive(Debug, Clone)]
pub struct SliderPath {
    pub control_points: Vec<Vec2>,
    /// Per-control-point segment descriptors (`Some` starts a new segment).
    pub control_point_types: Vec<Option<CurveType>>,
    /// The first segment's curve type (kept for single-segment consumers).
    pub curve_type: CurveType,
    pub expected_distance: f64,
    sampled: Vec<Vec2>,
    cumulative: Vec<f64>,
    total_length: f64,
}

impl SliderPath {
    /// Builds a single-segment path using `curve_type` for every point.
    pub fn new(control_points: Vec<Vec2>, curve_type: CurveType, expected_distance: f64) -> Self {
        let mut control_point_types = vec![None; control_points.len()];
        if let Some(first) = control_point_types.first_mut() {
            *first = Some(curve_type);
        }
        Self::from_types(control_points, control_point_types, expected_distance)
    }

    /// Builds a path from explicit per-control-point segment types.
    ///
    /// The types slice is padded/truncated to match `control_points`; when the
    /// first type is missing it defaults to the first later type (or `Linear`).
    pub fn from_types(
        control_points: Vec<Vec2>,
        mut control_point_types: Vec<Option<CurveType>>,
        expected_distance: f64,
    ) -> Self {
        control_point_types.resize(control_points.len(), None);
        let first_type = control_point_types
            .first()
            .copied()
            .flatten()
            .or_else(|| control_point_types.iter().find_map(|value| *value))
            .unwrap_or(CurveType::Linear);
        if let Some(first) = control_point_types.first_mut() {
            *first = Some(first_type);
        }
        let curve_type = first_type;

        let mut sampled = flatten_path(&control_points, &control_point_types);
        let mut cumulative = cumulative_lengths(&sampled);
        let calculated = cumulative.last().copied().unwrap_or(0.0);
        let mut total = calculated;

        // Match osu!'s SliderPath.calculateLength: a positive expected length
        // trims or extends the final segment, except when the last two control
        // points are equal (osu-stable does not extend in that case).
        if expected_distance > 0.0 && (calculated - expected_distance).abs() > 1e-9 {
            let duplicate_tail = control_points.len() >= 2
                && control_points[control_points.len() - 1]
                    == control_points[control_points.len() - 2];
            if !(duplicate_tail && expected_distance > calculated) {
                let _ = cumulative.pop();
                let mut path_end_index = sampled.len().saturating_sub(1);
                if calculated > expected_distance {
                    while cumulative
                        .last()
                        .is_some_and(|&last| last >= expected_distance)
                    {
                        cumulative.pop();
                        if path_end_index == 0 {
                            break;
                        }
                        sampled.remove(path_end_index);
                        path_end_index -= 1;
                    }
                }
                if path_end_index == 0 {
                    cumulative.clear();
                    cumulative.push(0.0);
                    sampled.truncate(1);
                    total = 0.0;
                } else {
                    let previous = cumulative.last().copied().unwrap_or(0.0);
                    let from = sampled[path_end_index - 1];
                    let to = sampled[path_end_index];
                    let direction = (to - from).normalized();
                    sampled[path_end_index] = from + direction * (expected_distance - previous);
                    cumulative.push(expected_distance);
                    total = expected_distance;
                }
            }
        }

        SliderPath {
            control_points,
            control_point_types,
            curve_type,
            expected_distance,
            sampled,
            cumulative,
            total_length: total,
        }
    }

    /// The path's segments as `(start_index, curve_type)` pairs, in order.
    pub fn segments(&self) -> Vec<(usize, CurveType)> {
        self.control_point_types
            .iter()
            .enumerate()
            .filter_map(|(index, kind)| kind.map(|kind| (index, kind)))
            .collect()
    }

    /// The effective path distance after applying `expected_distance`.
    pub fn length(&self) -> f64 {
        self.total_length
    }

    /// Alias for [`Self::length`] matching osu!'s `SliderPath.Distance`.
    pub fn distance(&self) -> f64 {
        self.total_length
    }

    pub fn sampled(&self) -> &[Vec2] {
        &self.sampled
    }

    /// Position at a normalized progress in `0.0..=1.0` along the path.
    pub fn position_at(&self, progress: f64) -> Vec2 {
        if self.sampled.is_empty() {
            return Vec2::ZERO;
        }
        if self.sampled.len() == 1 || self.total_length == 0.0 {
            return self.sampled[0];
        }
        let target = progress.clamp(0.0, 1.0) * self.total_length;
        let index = self
            .cumulative
            .partition_point(|&length| length < target)
            .clamp(1, self.sampled.len() - 1);
        let a = self.sampled[index - 1];
        let b = self.sampled[index];
        let segment = self.cumulative[index] - self.cumulative[index - 1];
        let t = if segment == 0.0 {
            0.0
        } else {
            (target - self.cumulative[index - 1]) / segment
        };
        a.lerp(b, t)
    }
}

/// The flattened polyline for the control points and curve type. The core curve
/// math (de Casteljau, Catmull-Rom) comes from this crate's [`Curve`]; the osu!
/// slider-specific rule is that a `Bezier` is split into segments at repeated
/// consecutive control points.
fn cumulative_lengths(points: &[Vec2]) -> Vec<f64> {
    let mut cumulative = Vec::with_capacity(points.len());
    let mut total = 0.0;
    for (index, point) in points.iter().enumerate() {
        if index > 0 {
            total += point.distance(points[index - 1]);
        }
        cumulative.push(total);
    }
    cumulative
}

fn flatten_path(control_points: &[Vec2], types: &[Option<CurveType>]) -> Vec<Vec2> {
    if control_points.is_empty() {
        return Vec::new();
    }
    if control_points.len() == 1 {
        return control_points.to_vec();
    }
    // Match osu!'s `SliderPath.calculatePath`: iterate points and close a
    // segment at every typed point (or at the final control point); the typed
    // point that closes a segment also starts the next one.
    let mut result: Vec<Vec2> = Vec::new();
    let mut start = 0usize;
    for index in 0..control_points.len() {
        let typed = types.get(index).copied().flatten();
        if typed.is_none() && index + 1 < control_points.len() {
            continue;
        }
        let segment_type = types
            .get(start)
            .copied()
            .flatten()
            .unwrap_or(CurveType::Linear);
        let segment = &control_points[start..=index];
        for point in flatten(segment, segment_type) {
            if result.last().copied() != Some(point) {
                result.push(point);
            }
        }
        start = index;
    }
    if result.is_empty() {
        result.push(control_points[0]);
    }
    result
}

fn flatten(control_points: &[Vec2], curve_type: CurveType) -> Vec<Vec2> {
    if control_points.len() < 2 {
        return control_points.to_vec();
    }
    match curve_type {
        CurveType::Linear => control_points.to_vec(),
        CurveType::Bezier => flatten_bezier(control_points),
        CurveType::Catmull => Curve::CatmullRom(control_points.to_vec()).flatten(),
        CurveType::Perfect => flatten_perfect(control_points),
    }
}

fn flatten_perfect(control_points: &[Vec2]) -> Vec<Vec2> {
    if control_points.len() != 3 {
        return flatten_bezier(control_points);
    }
    let [a, b, c] = [control_points[0], control_points[1], control_points[2]];
    let cross = (b.y - a.y) * (c.x - a.x) - (b.x - a.x) * (c.y - a.y);
    if cross.abs() < 1e-9 {
        return control_points.to_vec();
    }
    approximate_circular_arc(a, b, c).unwrap_or_else(|| flatten_bezier(control_points))
}

fn approximate_circular_arc(a: Vec2, b: Vec2, c: Vec2) -> Option<Vec<Vec2>> {
    let determinant = 2.0 * (a.x * (b.y - c.y) + b.x * (c.y - a.y) + c.x * (a.y - b.y));
    if determinant.abs() < 1e-9 {
        return None;
    }
    let a2 = a.x * a.x + a.y * a.y;
    let b2 = b.x * b.x + b.y * b.y;
    let c2 = c.x * c.x + c.y * c.y;
    let center = Vec2::new(
        (a2 * (b.y - c.y) + b2 * (c.y - a.y) + c2 * (a.y - b.y)) / determinant,
        (a2 * (c.x - b.x) + b2 * (a.x - c.x) + c2 * (b.x - a.x)) / determinant,
    );
    let radius = center.distance(a);
    if !radius.is_finite() || radius <= 1e-9 {
        return None;
    }
    let angle = |point: Vec2| (point.y - center.y).atan2(point.x - center.x);
    let tau = std::f64::consts::TAU;
    let normalize = |value: f64| {
        let mut value = value % tau;
        if value < 0.0 {
            value += tau;
        }
        value
    };
    let start_angle = angle(a);
    let end_angle = angle(c);
    let mid_angle = angle(b);
    let ccw_end = normalize(end_angle - start_angle);
    let ccw_mid = normalize(mid_angle - start_angle);
    let sweep = if ccw_mid <= ccw_end + 1e-9 {
        ccw_end
    } else {
        ccw_end - tau
    };
    let arc_length = sweep.abs() * radius;
    let steps = ((arc_length / 2.0).ceil() as usize).clamp(2, 512);
    Some(
        (0..=steps)
            .map(|index| {
                let current = start_angle + sweep * index as f64 / steps as f64;
                Vec2::new(
                    center.x + radius * current.cos(),
                    center.y + radius * current.sin(),
                )
            })
            .collect(),
    )
}

fn flatten_bezier(control_points: &[Vec2]) -> Vec<Vec2> {
    let mut result: Vec<Vec2> = Vec::new();
    let mut start = 0usize;
    for index in 1..control_points.len() {
        if control_points[index] == control_points[index - 1] {
            push_segment(&mut result, &control_points[start..index]);
            start = index;
        }
    }
    push_segment(&mut result, &control_points[start..]);
    result
}

fn push_segment(result: &mut Vec<Vec2>, segment: &[Vec2]) {
    if segment.len() < 2 {
        return;
    }
    let points = Curve::Bezier(segment.to_vec()).flatten();
    let skip = usize::from(!result.is_empty());
    result.extend(points.into_iter().skip(skip));
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn linear_path_endpoints() {
        let path = SliderPath::new(
            vec![Vec2::new(0.0, 0.0), Vec2::new(100.0, 0.0)],
            CurveType::Linear,
            100.0,
        );
        assert!((path.length() - 100.0).abs() < 1e-3);
        assert_eq!(path.position_at(0.0), Vec2::new(0.0, 0.0));
        assert!((path.position_at(0.5).x - 50.0).abs() < 1.0);
        assert!((path.position_at(1.0).x - 100.0).abs() < 1e-3);
    }

    #[test]
    fn bezier_midpoint() {
        let path = SliderPath::new(
            vec![
                Vec2::new(0.0, 0.0),
                Vec2::new(50.0, 100.0),
                Vec2::new(100.0, 0.0),
            ],
            CurveType::Bezier,
            0.0,
        );
        let mid = path.position_at(0.5);
        assert!((mid.x - 50.0).abs() < 1.0);
        assert!((mid.y - 50.0).abs() < 5.0);
    }

    #[test]
    fn expected_distance_trims_and_extends_the_final_segment() {
        let trimmed = SliderPath::new(
            vec![
                Vec2::new(0.0, 0.0),
                Vec2::new(50.0, 100.0),
                Vec2::new(100.0, 0.0),
            ],
            CurveType::Bezier,
            60.0,
        );
        assert!((trimmed.length() - 60.0).abs() < 1e-6);
        assert!(trimmed.position_at(1.0).x < 100.0);

        let extended = SliderPath::new(
            vec![Vec2::new(0.0, 0.0), Vec2::new(100.0, 0.0)],
            CurveType::Linear,
            150.0,
        );
        assert!((extended.length() - 150.0).abs() < 1e-6);
        assert!((extended.position_at(1.0).x - 150.0).abs() < 1e-6);

        // osu-stable does not extend a slider whose last two control points
        // coincide.
        let duplicate_tail = SliderPath::new(
            vec![
                Vec2::new(0.0, 0.0),
                Vec2::new(50.0, 0.0),
                Vec2::new(50.0, 0.0),
            ],
            CurveType::Bezier,
            200.0,
        );
        assert!((duplicate_tail.length() - 50.0).abs() < 1e-6);
        assert!((duplicate_tail.position_at(1.0).x - 50.0).abs() < 1e-6);
    }

    #[test]
    fn multiple_segments_combine_their_curves_in_order() {
        let path = SliderPath::from_types(
            vec![
                Vec2::new(0.0, 0.0),
                Vec2::new(50.0, 0.0),
                Vec2::new(100.0, 0.0),
                Vec2::new(100.0, 50.0),
            ],
            vec![Some(CurveType::Linear), None, Some(CurveType::Linear), None],
            0.0,
        );
        assert_eq!(
            path.sampled(),
            &[
                Vec2::new(0.0, 0.0),
                Vec2::new(50.0, 0.0),
                Vec2::new(100.0, 0.0),
                Vec2::new(100.0, 50.0),
            ]
        );
        assert!((path.length() - 150.0).abs() < 1e-9);
        assert_eq!(
            path.segments(),
            vec![(0, CurveType::Linear), (2, CurveType::Linear)]
        );
    }

    #[test]
    fn perfect_curve_uses_a_circular_arc_for_three_points() {
        let path = SliderPath::new(
            vec![
                Vec2::new(0.0, 0.0),
                Vec2::new(50.0, 50.0),
                Vec2::new(100.0, 0.0),
            ],
            CurveType::Perfect,
            0.0,
        );
        assert!((path.length() - std::f64::consts::PI * 50.0).abs() < 0.5);
        let mid = path.position_at(0.5);
        assert!((mid.x - 50.0).abs() < 0.5);
        assert!((mid.y - 50.0).abs() < 0.5);

        let collinear = SliderPath::new(
            vec![
                Vec2::new(0.0, 0.0),
                Vec2::new(50.0, 0.0),
                Vec2::new(100.0, 0.0),
            ],
            CurveType::Perfect,
            0.0,
        );
        assert!((collinear.length() - 100.0).abs() < 1e-6);
    }
}
