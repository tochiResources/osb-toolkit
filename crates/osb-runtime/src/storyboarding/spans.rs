//! Active timespans: when a layer object is active.
//!
//! An object (a layer, group, sprite, animation, sample or scene node) carries
//! any number of in/out point pairs. Either point of a pair may be left open: an
//! open in point starts at the object's first command and an open out point ends
//! at its last. An object without pairs is active for its whole command span.
//!
//! The pairs are resolved into logical timespans: empty pairs (`in > out`) are
//! dropped and overlapping or touching pairs are merged, in time order. An
//! object's spans are intersected with its ancestors' (a sprite inside a group
//! inside a layer is active only where all of them are).

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

/// One in/out point pair in milliseconds; `None` leaves that side open.
#[derive(Debug, Clone, Copy, PartialEq, Default, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ActiveSpan {
    /// The in point; `None` starts at the object's first command.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub in_point: Option<f64>,
    /// The out point; `None` ends at the object's last command.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub out_point: Option<f64>,
}

impl ActiveSpan {
    /// A pair of optional points.
    pub fn new(in_point: Option<f64>, out_point: Option<f64>) -> Self {
        ActiveSpan {
            in_point,
            out_point,
        }
    }

    /// A closed span from `in_point` to `out_point`.
    pub fn between(in_point: f64, out_point: f64) -> Self {
        ActiveSpan::new(Some(in_point), Some(out_point))
    }

    /// Whether both sides are open (the span restricts nothing).
    pub fn is_open(&self) -> bool {
        self.in_point.is_none() && self.out_point.is_none()
    }

    /// Whether the span holds no time (`in > out`).
    pub fn is_empty(&self) -> bool {
        matches!((self.in_point, self.out_point), (Some(a), Some(b)) if a > b)
    }

    /// Whether `time` is inside the span (an open side always admits).
    pub fn contains(&self, time: f64) -> bool {
        self.in_point.is_none_or(|start| time >= start)
            && self.out_point.is_none_or(|end| time <= end)
    }

    fn start(&self) -> f64 {
        self.in_point.unwrap_or(f64::NEG_INFINITY)
    }

    fn end(&self) -> f64 {
        self.out_point.unwrap_or(f64::INFINITY)
    }

    fn from_bounds(start: f64, end: f64) -> Self {
        ActiveSpan::new(
            start.is_finite().then_some(start),
            end.is_finite().then_some(end),
        )
    }
}

/// When an object is active, after resolving its pairs and its ancestors'.
#[derive(Debug, Clone, PartialEq)]
pub enum Activity {
    /// No pairs anywhere: active for the whole command span.
    Always,
    /// Active only inside these ordered, disjoint spans (none: never active).
    Spans(Vec<ActiveSpan>),
}

impl Activity {
    /// Resolves one object's pairs (no pairs: [`Activity::Always`]).
    pub fn of(pairs: &[ActiveSpan]) -> Self {
        if pairs.is_empty() {
            Activity::Always
        } else {
            Activity::Spans(resolve(pairs))
        }
    }

    /// The activity of an object inside `self` (an ancestor's activity).
    pub fn within(&self, pairs: &[ActiveSpan]) -> Self {
        self.intersect(&Activity::of(pairs))
    }

    /// Where both activities hold.
    pub fn intersect(&self, other: &Activity) -> Self {
        match (self, other) {
            (Activity::Always, other) | (other, Activity::Always) => other.clone(),
            (Activity::Spans(a), Activity::Spans(b)) => {
                let mut out = Vec::new();
                for x in a {
                    for y in b {
                        let span =
                            ActiveSpan::from_bounds(x.start().max(y.start()), x.end().min(y.end()));
                        if !span.is_empty() {
                            out.push(span);
                        }
                    }
                }
                Activity::Spans(resolve(&out))
            }
        }
    }

    /// Whether `time` is active.
    pub fn contains(&self, time: f64) -> bool {
        match self {
            Activity::Always => true,
            Activity::Spans(spans) => spans.iter().any(|span| span.contains(time)),
        }
    }

    /// The resolved spans, or `None` when always active.
    pub fn spans(&self) -> Option<&[ActiveSpan]> {
        match self {
            Activity::Always => None,
            Activity::Spans(spans) => Some(spans),
        }
    }

    /// The single range covering every span (`(None, None)` when always active).
    pub fn hull(&self) -> (Option<f64>, Option<f64>) {
        match self {
            Activity::Always => (None, None),
            Activity::Spans(spans) => match (spans.first(), spans.last()) {
                (Some(first), Some(last)) => (first.in_point, last.out_point),
                _ => (Some(0.0), Some(-1.0)),
            },
        }
    }
}

/// The effective spans of `pairs` over an object spanning `first..=last`:
/// the resolved spans with open points filled by `first`/`last` and clamped to
/// that range (one span over it when there are no pairs).
pub fn effective(pairs: &[ActiveSpan], first: f64, last: f64) -> Vec<ActiveSpan> {
    if pairs.is_empty() {
        return vec![ActiveSpan::between(first, last)];
    }
    resolve(pairs)
        .into_iter()
        .map(|span| {
            ActiveSpan::between(
                span.in_point.unwrap_or(first),
                span.out_point.unwrap_or(last),
            )
        })
        .collect()
}

/// Resolves pairs into logical timespans: empty pairs dropped, the rest
/// ordered by in point with overlapping or touching pairs merged. A fully open
/// pair makes the whole result one open span.
pub fn resolve(pairs: &[ActiveSpan]) -> Vec<ActiveSpan> {
    let mut spans: Vec<ActiveSpan> = pairs.iter().copied().filter(|s| !s.is_empty()).collect();
    spans.sort_by(|a, b| a.start().total_cmp(&b.start()));
    let mut out: Vec<ActiveSpan> = Vec::with_capacity(spans.len());
    for span in spans {
        if let Some(last) = out.last_mut() {
            if span.start() <= last.end() {
                if span.end() > last.end() {
                    last.out_point = span.out_point;
                }
                continue;
            }
        }
        out.push(span);
    }
    out
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn resolves_pairs_into_ordered_merged_spans() {
        let spans = resolve(&[
            ActiveSpan::between(500.0, 800.0),
            ActiveSpan::between(0.0, 100.0),
            ActiveSpan::between(50.0, 200.0),
            ActiveSpan::between(300.0, 250.0),
            ActiveSpan::new(Some(700.0), None),
        ]);
        assert_eq!(
            spans,
            vec![
                ActiveSpan::between(0.0, 200.0),
                ActiveSpan::new(Some(500.0), None),
            ]
        );
    }

    #[test]
    fn open_pairs_start_and_end_with_the_commands() {
        let spans = resolve(&[
            ActiveSpan::new(None, Some(100.0)),
            ActiveSpan::between(50.0, 80.0),
        ]);
        assert_eq!(spans, vec![ActiveSpan::new(None, Some(100.0))]);
        assert!(spans[0].contains(-1e9));
    }

    #[test]
    fn nested_activity_intersects_with_ancestors() {
        let layer = Activity::of(&[ActiveSpan::between(0.0, 1000.0)]);
        let sprite = layer.within(&[
            ActiveSpan::new(None, Some(100.0)),
            ActiveSpan::new(Some(900.0), None),
        ]);
        assert_eq!(
            sprite,
            Activity::Spans(vec![
                ActiveSpan::between(0.0, 100.0),
                ActiveSpan::between(900.0, 1000.0),
            ])
        );
        assert!(!sprite.contains(500.0));
        let disjoint = layer.within(&[ActiveSpan::between(2000.0, 3000.0)]);
        assert_eq!(disjoint, Activity::Spans(vec![]));
        assert_eq!(Activity::of(&[]).within(&[]), Activity::Always);
    }
}
