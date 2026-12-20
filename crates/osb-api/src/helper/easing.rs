#[allow(unused_imports)]
use super::*;

/// A piecewise easing remap segment.
#[derive(Debug, Clone, Copy, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingSegment {
    /// The segment start in normalized time.
    pub start: f64,
    /// The segment end in normalized time.
    pub end: f64,
    /// The output value at start.
    pub from: f64,
    /// The output value at end.
    pub to: f64,
    /// The easing applied inside the segment.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub easing: Option<OsbEasing>,
}

/// Evaluate an easing over a subrange by remapping normalized time before applying it.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingStretchEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The normalized time.
    pub t: f64,
    /// The remap range start.
    pub from: f64,
    /// The remap range end.
    pub to: f64,
}

/// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingAmplifyEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The normalized time.
    pub t: f64,
    /// The amplification amount.
    pub amount: f64,
}

/// Time-reverse an easing function while keeping the endpoints fixed.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingReverseEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The normalized time.
    pub t: f64,
}

/// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingMirrorEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The normalized time.
    pub t: f64,
}

/// Run an easing forward over the first half and backward over the second.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingPingPongEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The normalized time.
    pub t: f64,
}

/// Tile an easing function a number of times across normalized time.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingRepeatEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The normalized time.
    pub t: f64,
    /// The repeat count (default `2`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
}

/// Compose two easing functions as outer(inner(t)).
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingComposeEasingRequest {
    /// The outer easing.
    pub outer: OsbEasing,
    /// The inner easing.
    pub inner: OsbEasing,
    /// The normalized time.
    pub t: f64,
}

/// Blend the outputs of two easing functions by an amount in 0..1.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingBlendEasingRequest {
    /// The first easing.
    pub a: OsbEasing,
    /// The second easing.
    pub b: OsbEasing,
    /// The normalized time.
    pub t: f64,
    /// The blend amount (default `0.5`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
}

/// Evaluate a cubic-bezier easing curve at normalized time t.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingBezierValueRequest {
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
    /// The normalized time.
    pub t: f64,
}

/// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingAmplifyBezierRequest {
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
    /// The normalized time.
    pub t: f64,
    /// The amplification amount (default `2`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
}

/// Sample a named easing function into a list of evenly spaced values.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingSampleEasingRequest {
    /// The easing function.
    pub easing: OsbEasing,
    /// The sample count (default `8`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
}

/// Sample a cubic-bezier easing curve into a list of values.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingSampleBezierRequest {
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
    /// The sample count (default `8`).
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub count: Option<usize>,
}

/// Return the stagger offset for an element index and step.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingStaggerEasingRequest {
    /// The stagger index.
    pub index: usize,
    /// The stagger step.
    pub step: f64,
}

/// Evaluate a piecewise easing remap defined by segments.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct EasingRemapEasingRequest {
    /// The piecewise remap segments.
    pub segments: Vec<EasingSegment>,
    /// The normalized time.
    pub t: f64,
}

/// Return an anchor origin's offset vector for an image size.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OriginGetOriginVectorRequest {
    /// The anchor origin.
    pub origin: OsbOrigin,
    /// The image width.
    pub width: f64,
    /// The image height.
    pub height: f64,
}

/// Resolve a 2D anchor point relative to an image size and origin.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OriginResolveAnchorRequest {
    /// The anchor origin.
    pub origin: OsbOrigin,
    /// The anchor offset in texture pixels.
    pub anchor: Vector2,
    /// The image width.
    pub width: f64,
    /// The image height.
    pub height: f64,
}

/// Resolve a 3D anchor point relative to an image size and origin.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OriginResolveAnchor3dRequest {
    /// The anchor origin.
    pub origin: OsbOrigin,
    /// The anchor offset in texture pixels.
    pub anchor: Vector3,
    /// The image width.
    pub width: f64,
    /// The image height.
    pub height: f64,
}

/// Check whether a rotated sprite's bounds intersect the screen.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct OriginInScreenBoundsRequest {
    /// The sprite centre.
    pub position: Vector2,
    /// The sprite size.
    pub size: Vector2,
    /// The rotation in radians.
    pub rotation: f64,
    /// The resolved origin offset.
    pub origin: Vector2,
}
