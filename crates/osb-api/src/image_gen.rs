//! The image-generation library wire types: drawing primitive shapes
//! (rect/rounded-rect/ellipse/circle/line/polygon/path/text) with fill, gradient,
//! pattern and dashed stroke, plus sprite-atlas packing.

use serde::{Deserialize, Serialize};
use utoipa::ToSchema;

use crate::curve::{BooleanOperation, CurveKind};
use crate::math::Vector2;

/// An 8-bit RGBA colour.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub struct RgbaColor {
    /// Red channel.
    pub r: u8,
    /// Green channel.
    pub g: u8,
    /// Blue channel.
    pub b: u8,
    /// Alpha channel.
    pub a: u8,
}

/// A primitive shape kind.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum ShapeKind {
    /// An axis-aligned rectangle.
    Rect,
    /// A rectangle with rounded corners.
    RoundedRect,
    /// An ellipse.
    Ellipse,
    /// A circle.
    Circle,
    /// A straight line segment.
    Line,
    /// A closed polygon.
    Polygon,
    /// A smooth path through `points`, using `curve_kind` to join them.
    Path,
    /// A run of text drawn with the built-in bitmap font.
    Text,
}

/// A line cap applied to stroke ends.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum LineCap {
    /// Ends exactly at the endpoint.
    Butt,
    /// A half-disc past the endpoint.
    Round,
    /// A half-square past the endpoint.
    Square,
}

/// A line join applied to stroke corners.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum LineJoin {
    /// Extends the corner to a point.
    Miter,
    /// Cuts the corner flat.
    Bevel,
    /// Rounds the corner.
    Round,
}

/// A two-colour linear gradient.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LinearGradient {
    /// The colour at the gradient's start.
    pub from: RgbaColor,
    /// The colour at the gradient's end.
    pub to: RgbaColor,
    /// The gradient direction in degrees (0 = left-to-right).
    pub angle: f64,
}

/// The repeating pattern kinds that can fill a shape.
#[derive(Debug, Clone, Copy, PartialEq, Eq, Serialize, Deserialize, ToSchema)]
pub enum ShapePatternKind {
    /// Alternating squares.
    Checker,
    /// Thin lines on both axes.
    Grid,
    /// A dot grid.
    Dots,
    /// Diagonal stripes.
    Stripes,
}

/// A pattern fill.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct PatternFill {
    /// The pattern kind.
    pub kind: ShapePatternKind,
    /// The pattern colour.
    pub color: RgbaColor,
    /// The cell size in pixels.
    pub size: f64,
    /// The pattern opacity in `0.0..=1.0`.
    pub opacity: f64,
}

/// A shape to draw.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct Shape {
    /// The shape kind.
    pub kind: ShapeKind,
    /// The centre (rect/rounded-rect/ellipse/circle/text).
    pub center: Vector2,
    /// The size (width and height; a circle's diameter is `size.x`).
    pub size: Vector2,
    /// The corner radius for a rounded rectangle.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub corner_radius: Option<f64>,
    /// Explicit points (line endpoints, polygon/path vertices).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub points: Option<Vec<Vector2>>,
    /// How a `Path`'s points are joined (default `catmullRom`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub curve_kind: Option<CurveKind>,
    /// The text payload for a `Text` shape.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub text: Option<String>,
    /// A polygon to combine with `points` before drawing.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub clip: Option<Vec<Vector2>>,
    /// The operation used to combine `points` with `clip`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub boolean_operation: Option<BooleanOperation>,
    /// The fill colour.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fill: Option<RgbaColor>,
    /// A linear-gradient fill; overrides `fill`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fill_gradient: Option<LinearGradient>,
    /// A pattern fill; overrides `fill`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fill_pattern: Option<PatternFill>,
    /// The stroke colour.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stroke: Option<RgbaColor>,
    /// The stroke width in pixels (default `1`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stroke_width: Option<f64>,
    /// A dash pattern as `[dash, gap]` lengths.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub dash: Option<[f64; 2]>,
    /// The stroke end cap (default `butt`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cap: Option<LineCap>,
    /// The stroke corner join (default `miter`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub join: Option<LineJoin>,
}

/// A shape-rendering request: a canvas, a background and a shape list.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct RenderShapesRequest {
    /// The canvas width in pixels.
    pub width: u32,
    /// The canvas height in pixels.
    pub height: u32,
    /// The background colour (default transparent).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub background: Option<RgbaColor>,
    /// The shapes to draw, in order.
    pub shapes: Vec<Shape>,
    /// The output file path (its extension selects the format).
    pub output: String,
    /// Render at `n`x and downsample for anti-aliasing (default `1`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub supersample: Option<u32>,
}

/// A sprite-atlas packing request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AtlasRequest {
    /// The frame image paths.
    pub paths: Vec<String>,
    /// The atlas output path.
    pub output: String,
    /// The maximum atlas width in pixels.
    pub max_width: u32,
    /// The padding between frames in pixels (default `0`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub padding: Option<u32>,
}

/// A packed atlas frame.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AtlasFrame {
    /// The source frame path.
    pub path: String,
    /// The frame's left edge in the atlas.
    pub x: u32,
    /// The frame's top edge in the atlas.
    pub y: u32,
    /// The frame width.
    pub width: u32,
    /// The frame height.
    pub height: u32,
}

/// The packed atlas.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct AtlasResult {
    /// The atlas width.
    pub width: u32,
    /// The atlas height.
    pub height: u32,
    /// The packed frames.
    pub frames: Vec<AtlasFrame>,
}
