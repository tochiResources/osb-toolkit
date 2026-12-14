//! The `curve` library wire types: the curve families and their control
//! points. The math is canonical in `crates/osb-curve`; these types are the
//! stable contract the SDKs are generated from.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::math::Vector2;

pub use osb_runtime::curve::{BooleanOperation, CurveKind};

/// A curve: the interpolation plus its control points.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct CurveSpec {
    /// The curve family.
    pub kind: CurveKind,
    /// The control points.
    pub points: Vec<Vector2>,
    /// Per-point weights for a NURBS (uniform weights when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub weights: Option<Vec<f64>>,
    /// The B-spline/NURBS degree (default `3`, clamped to `points - 1`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub degree: Option<u32>,
}

/// A curve-fitting request: approximate a polyline with cubic Béziers.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct FitRequest {
    /// The points to fit.
    pub points: Vec<Vector2>,
    /// The maximum allowed deviation.
    pub tolerance: f64,
}

/// The fitted cubic Bézier segments.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct FitResult {
    /// One cubic Bézier (four control points) per fitted segment.
    pub curves: Vec<CurveSpec>,
}

/// A polyline stroking request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct StrokeRequest {
    /// The centreline points.
    pub points: Vec<Vector2>,
    /// The total stroke width.
    pub width: f64,
    /// Whether the centreline is closed (default `false`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub closed: Option<bool>,
}

/// A polygon boolean request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct BooleanRequest {
    /// The subject polygon.
    pub subject: Vec<Vector2>,
    /// The clip polygon.
    pub clip: Vec<Vector2>,
    /// The operation to apply.
    pub operation: BooleanOperation,
}

/// The resulting contours of a boolean operation.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct ContourListResult {
    /// Each resulting contour (outer boundaries and holes).
    pub contours: Vec<Vec<Vector2>>,
}

/// A circular-arc sampling request.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct ArcRequest {
    /// The arc centre.
    pub center: Vector2,
    /// The radius.
    pub radius: f64,
    /// The start angle in degrees.
    pub start_angle: f64,
    /// The sweep angle in degrees.
    pub sweep_angle: f64,
    /// The number of points (default `64`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<u32>,
}

/// An ellipse sampling request.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EllipseRequest {
    /// The ellipse centre.
    pub center: Vector2,
    /// The horizontal radius.
    pub radius_x: f64,
    /// The vertical radius.
    pub radius_y: f64,
    /// The number of points (default `64`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<u32>,
}

/// A line-segment intersection request.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct LineIntersectRequest {
    /// The first segment's start.
    pub a1: Vector2,
    /// The first segment's end.
    pub a2: Vector2,
    /// The second segment's start.
    pub b1: Vector2,
    /// The second segment's end.
    pub b2: Vector2,
}

/// An optional point result.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct OptionalPointResult {
    /// The point, or `null` when there is none.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub point: Option<Vector2>,
}
