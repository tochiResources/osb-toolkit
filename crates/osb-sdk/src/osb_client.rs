//! The osb_client high-level Rust clients: one class per contract tag with
//! `<X>Options` inputs, mirroring the generated osb_client clients in the other SDKs.
//!
//! The stateless classes wrap `crate::Client`; the superset [`Generator`] owns a
//! live runtime and exposes the handle-bound `Layer`, `Group`, `Sprite`,
//! `Animation` and `Sample` clients.

use serde::Serialize;
use serde_json::{json, Value};

use crate::error::Error;
use crate::models;

/// An easing evaluation request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ApplyEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The normalized time in `0.0..=1.0`.
    pub t: f64,
}

impl ApplyEasingOptions {
    /// Creates options with its required fields populated.
    pub fn new(easing: models::Easing, t: f64) -> Self {
        Self { easing, t }
    }
}

impl From<(models::Easing, f64)> for ApplyEasingOptions {
    fn from(value: (models::Easing, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            easing: value0,
            t: value1,
        }
    }
}

/// A circular-arc sampling request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ArcOptions {
    /// The arc centre.
    pub center: models::Vector2,
    /// The radius.
    pub radius: f64,
    /// The start angle in degrees.
    pub start_angle: f64,
    /// The sweep angle in degrees.
    pub sweep_angle: f64,
    /// The number of points (default `64`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
}

impl ArcOptions {
    /// Creates options with its required fields populated.
    pub fn new(center: models::Vector2, radius: f64, start_angle: f64, sweep_angle: f64) -> Self {
        Self {
            center,
            radius,
            start_angle,
            sweep_angle,
            ..Self::default()
        }
    }
}

impl From<(models::Vector2, f64, f64, f64)> for ArcOptions {
    fn from(value: (models::Vector2, f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            center: value0,
            radius: value1,
            start_angle: value2,
            sweep_angle: value3,
            ..Self::default()
        }
    }
}

/// A sprite-atlas packing request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct AtlasOptions {
    /// The maximum atlas width in pixels.
    pub max_width: i32,
    /// The atlas output path.
    pub output: String,
    /// The frame image paths.
    pub paths: Vec<String>,
    /// The padding between frames in pixels (default `0`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub padding: Option<i32>,
}

impl AtlasOptions {
    /// Creates options with its required fields populated.
    pub fn new(max_width: i32, output: String, paths: Vec<String>) -> Self {
        Self {
            max_width,
            output,
            paths,
            ..Self::default()
        }
    }
}

impl From<(i32, String, Vec<String>)> for AtlasOptions {
    fn from(value: (i32, String, Vec<String>)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            max_width: value0,
            output: value1,
            paths: value2,
            ..Self::default()
        }
    }
}

/// A timing query against a beatmap model.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapTimeOptions {
    /// The beatmap model whose timing is queried.
    pub beatmap: models::Beatmap,
    /// The query time in milliseconds.
    pub time: f64,
}

impl BeatmapTimeOptions {
    /// Creates options with its required fields populated.
    pub fn new(beatmap: models::Beatmap, time: f64) -> Self {
        Self { beatmap, time }
    }
}

impl From<(models::Beatmap, f64)> for BeatmapTimeOptions {
    fn from(value: (models::Beatmap, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            beatmap: value0,
            time: value1,
        }
    }
}

/// A request that carries a beatmap model for property inspection.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct BeatmapValueOptions {
    /// The beatmap model.
    pub beatmap: models::Beatmap,
}

impl BeatmapValueOptions {
    /// Creates options with its required fields populated.
    pub fn new(beatmap: models::Beatmap) -> Self {
        Self { beatmap }
    }
}

impl From<models::Beatmap> for BeatmapValueOptions {
    fn from(value: models::Beatmap) -> Self {
        Self { beatmap: value }
    }
}

impl From<(models::Beatmap,)> for BeatmapValueOptions {
    fn from(value: (models::Beatmap,)) -> Self {
        Self { beatmap: value.0 }
    }
}

/// A polygon boolean request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct BooleanOptions {
    /// The clip polygon.
    pub clip: Vec<models::Vector2>,
    /// The operation to apply.
    pub operation: models::BooleanOperation,
    /// The subject polygon.
    pub subject: Vec<models::Vector2>,
}

impl BooleanOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        clip: Vec<models::Vector2>,
        operation: models::BooleanOperation,
        subject: Vec<models::Vector2>,
    ) -> Self {
        Self {
            clip,
            operation,
            subject,
        }
    }
}

impl
    From<(
        Vec<models::Vector2>,
        models::BooleanOperation,
        Vec<models::Vector2>,
    )> for BooleanOptions
{
    fn from(
        value: (
            Vec<models::Vector2>,
            models::BooleanOperation,
            Vec<models::Vector2>,
        ),
    ) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            clip: value0,
            operation: value1,
            subject: value2,
        }
    }
}

/// A request to sample a 2D camera.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Camera2dStateOptions {
    /// The camera to sample.
    pub camera: models::Camera2d,
    /// The sample time in milliseconds.
    pub time: f64,
}

impl Camera2dStateOptions {
    /// Creates options with its required fields populated.
    pub fn new(camera: models::Camera2d, time: f64) -> Self {
        Self { camera, time }
    }
}

impl From<(models::Camera2d, f64)> for Camera2dStateOptions {
    fn from(value: (models::Camera2d, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            camera: value0,
            time: value1,
        }
    }
}

/// Create an empty 3D camera value of the requested kind.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dCreateOptions {
    /// The camera projection (default perspective).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::Camera3dKind>,
}

impl Camera3dCreateOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Linearize a normalized device depth value through the camera's clip planes.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dLinearizeZOptions {
    /// The sampled camera state.
    pub camera: models::Camera3dState,
    /// The normalized device depth.
    pub z: f64,
}

impl Camera3dLinearizeZOptions {
    /// Creates options with its required fields populated.
    pub fn new(camera: models::Camera3dState, z: f64) -> Self {
        Self { camera, z }
    }
}

impl From<(models::Camera3dState, f64)> for Camera3dLinearizeZOptions {
    fn from(value: (models::Camera3dState, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            camera: value0,
            z: value1,
        }
    }
}

/// Evaluate the camera's near/far distance fade opacity at a depth.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dOpacityAtOptions {
    /// The sampled camera state.
    pub camera: models::Camera3dState,
    /// The projected `w` distance.
    pub distance: f64,
}

impl Camera3dOpacityAtOptions {
    /// Creates options with its required fields populated.
    pub fn new(camera: models::Camera3dState, distance: f64) -> Self {
        Self { camera, distance }
    }
}

impl From<(models::Camera3dState, f64)> for Camera3dOpacityAtOptions {
    fn from(value: (models::Camera3dState, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            camera: value0,
            distance: value1,
        }
    }
}

/// A request to sample a 3D camera.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dStateOptions {
    /// The camera to sample.
    pub camera: models::Camera3d,
    /// The sample time in milliseconds.
    pub time: f64,
}

impl Camera3dStateOptions {
    /// Creates options with its required fields populated.
    pub fn new(camera: models::Camera3d, time: f64) -> Self {
        Self { camera, time }
    }
}

impl From<(models::Camera3d, f64)> for Camera3dStateOptions {
    fn from(value: (models::Camera3d, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            camera: value0,
            time: value1,
        }
    }
}

/// Project a 3D point through the camera into screen-space x, y, depth and w.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Camera3dToScreenSpaceOptions {
    /// The sampled camera state.
    pub camera: models::Camera3dState,
    /// The world-space point to project.
    pub point: models::Vector3,
    /// The world-view-projection transform.
    pub transform: models::Matrix4,
}

impl Camera3dToScreenSpaceOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        camera: models::Camera3dState,
        point: models::Vector3,
        transform: models::Matrix4,
    ) -> Self {
        Self {
            camera,
            point,
            transform,
        }
    }
}

impl From<(models::Camera3dState, models::Vector3, models::Matrix4)>
    for Camera3dToScreenSpaceOptions
{
    fn from(value: (models::Camera3dState, models::Vector3, models::Matrix4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            camera: value0,
            point: value1,
            transform: value2,
        }
    }
}

/// Rotate a color's HSL hue by the given angle in degrees.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorAdjustHueOptions {
    /// The input color.
    pub color: models::Color4,
    /// The hue rotation in degrees.
    pub degrees: f64,
}

impl ColorAdjustHueOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4, degrees: f64) -> Self {
        Self { color, degrees }
    }
}

impl From<(models::Color4, f64)> for ColorAdjustHueOptions {
    fn from(value: (models::Color4, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            color: value0,
            degrees: value1,
        }
    }
}

/// Apply a named color operation to every keyframe in a color channel.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorApplyChannelOptions {
    /// The color keyframe channel.
    pub channel: models::Channel2d,
    /// The named color operation.
    pub op: models::ColorApplyOp,
    /// The target alpha.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub alpha: Option<f64>,
    /// The operation amount.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
    /// The component index.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub component: Option<i32>,
    /// The hue rotation in degrees.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub degrees: Option<f64>,
    /// The second color for `mix`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub other: Option<models::Color4>,
    /// The color space.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
    /// The numeric component operand applied to each channel keyframe.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
    /// The mixing weight.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
}

impl ColorApplyChannelOptions {
    /// Creates options with its required fields populated.
    pub fn new(channel: models::Channel2d, op: models::ColorApplyOp) -> Self {
        Self {
            channel,
            op,
            ..Self::default()
        }
    }
}

impl From<(models::Channel2d, models::ColorApplyOp)> for ColorApplyChannelOptions {
    fn from(value: (models::Channel2d, models::ColorApplyOp)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            channel: value0,
            op: value1,
            ..Self::default()
        }
    }
}

/// Apply a named color operation to a single color.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorApplyOptions {
    /// The input color.
    pub color: models::Color4,
    /// The named color operation.
    pub op: models::ColorApplyOp,
    /// The target alpha.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub alpha: Option<f64>,
    /// The operation amount.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
    /// The component index.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub component: Option<i32>,
    /// The hue rotation in degrees.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub degrees: Option<f64>,
    /// The second color for `mix`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub other: Option<models::Color4>,
    /// The color space.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
    /// The numeric component operand for the color operation.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
    /// The mixing weight.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
}

impl ColorApplyOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4, op: models::ColorApplyOp) -> Self {
        Self {
            color,
            op,
            ..Self::default()
        }
    }
}

impl From<(models::Color4, models::ColorApplyOp)> for ColorApplyOptions {
    fn from(value: (models::Color4, models::ColorApplyOp)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            color: value0,
            op: value1,
            ..Self::default()
        }
    }
}

/// Return the color with its HSL hue rotated by 180 degrees.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorComplementOptions {
    /// The input color.
    pub color: models::Color4,
}

impl ColorComplementOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4) -> Self {
        Self { color }
    }
}

impl From<models::Color4> for ColorComplementOptions {
    fn from(value: models::Color4) -> Self {
        Self { color: value }
    }
}

impl From<(models::Color4,)> for ColorComplementOptions {
    fn from(value: (models::Color4,)) -> Self {
        Self { color: value.0 }
    }
}

/// Reduce a color's HSL lightness by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorDarkenOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

impl ColorDarkenOptions {
    /// Creates options with its required fields populated.
    pub fn new(amount: f64, color: models::Color4) -> Self {
        Self { amount, color }
    }
}

impl From<(f64, models::Color4)> for ColorDarkenOptions {
    fn from(value: (f64, models::Color4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            amount: value0,
            color: value1,
        }
    }
}

/// Reduce a color's HSL saturation by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorDesaturateOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

impl ColorDesaturateOptions {
    /// Creates options with its required fields populated.
    pub fn new(amount: f64, color: models::Color4) -> Self {
        Self { amount, color }
    }
}

impl From<(f64, models::Color4)> for ColorDesaturateOptions {
    fn from(value: (f64, models::Color4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            amount: value0,
            color: value1,
        }
    }
}

/// Raise a color's alpha channel by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorFadeInOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

impl ColorFadeInOptions {
    /// Creates options with its required fields populated.
    pub fn new(amount: f64, color: models::Color4) -> Self {
        Self { amount, color }
    }
}

impl From<(f64, models::Color4)> for ColorFadeInOptions {
    fn from(value: (f64, models::Color4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            amount: value0,
            color: value1,
        }
    }
}

/// Set a color's alpha channel to the given alpha value.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorFadeOptions {
    /// The target alpha.
    pub alpha: f64,
    /// The input color.
    pub color: models::Color4,
}

impl ColorFadeOptions {
    /// Creates options with its required fields populated.
    pub fn new(alpha: f64, color: models::Color4) -> Self {
        Self { alpha, color }
    }
}

impl From<(f64, models::Color4)> for ColorFadeOptions {
    fn from(value: (f64, models::Color4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            alpha: value0,
            color: value1,
        }
    }
}

/// Lower a color's alpha channel by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorFadeOutOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

impl ColorFadeOutOptions {
    /// Creates options with its required fields populated.
    pub fn new(amount: f64, color: models::Color4) -> Self {
        Self { amount, color }
    }
}

impl From<(f64, models::Color4)> for ColorFadeOutOptions {
    fn from(value: (f64, models::Color4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            amount: value0,
            color: value1,
        }
    }
}

/// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorFromSpaceOptions {
    /// The color components in the source space.
    pub value: models::Vector4,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
}

impl ColorFromSpaceOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector4) -> Self {
        Self {
            value,
            ..Self::default()
        }
    }
}

impl From<models::Vector4> for ColorFromSpaceOptions {
    fn from(value: models::Vector4) -> Self {
        Self {
            value,
            ..Self::default()
        }
    }
}

impl From<(models::Vector4,)> for ColorFromSpaceOptions {
    fn from(value: (models::Vector4,)) -> Self {
        Self {
            value: value.0,
            ..Self::default()
        }
    }
}

/// Build a color keyframe channel by sampling a gradient across a time range.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorGradientChannelOptions {
    /// The gradient stops.
    pub stops: Vec<models::ColorStop>,
    /// The sample count (default `16`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// The range end.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// Whether the gradient repeats.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub repeat: Option<bool>,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
    /// The range start.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

impl ColorGradientChannelOptions {
    /// Creates options with its required fields populated.
    pub fn new(stops: Vec<models::ColorStop>) -> Self {
        Self {
            stops,
            ..Self::default()
        }
    }
}

impl From<Vec<models::ColorStop>> for ColorGradientChannelOptions {
    fn from(value: Vec<models::ColorStop>) -> Self {
        Self {
            stops: value,
            ..Self::default()
        }
    }
}

impl From<(Vec<models::ColorStop>,)> for ColorGradientChannelOptions {
    fn from(value: (Vec<models::ColorStop>,)) -> Self {
        Self {
            stops: value.0,
            ..Self::default()
        }
    }
}

/// Sample a multi-stop gradient at a normalized time in the chosen color space.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorGradientOptions {
    /// The gradient stops.
    pub stops: Vec<models::ColorStop>,
    /// The sample time.
    pub t: f64,
    /// Whether the gradient repeats.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub repeat: Option<bool>,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
}

impl ColorGradientOptions {
    /// Creates options with its required fields populated.
    pub fn new(stops: Vec<models::ColorStop>, t: f64) -> Self {
        Self {
            stops,
            t,
            ..Self::default()
        }
    }
}

impl From<(Vec<models::ColorStop>, f64)> for ColorGradientOptions {
    fn from(value: (Vec<models::ColorStop>, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            stops: value0,
            t: value1,
            ..Self::default()
        }
    }
}

/// Drop HSL saturation to zero while preserving lightness and alpha.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorGrayscaleOptions {
    /// The input color.
    pub color: models::Color4,
}

impl ColorGrayscaleOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4) -> Self {
        Self { color }
    }
}

impl From<models::Color4> for ColorGrayscaleOptions {
    fn from(value: models::Color4) -> Self {
        Self { color: value }
    }
}

impl From<(models::Color4,)> for ColorGrayscaleOptions {
    fn from(value: (models::Color4,)) -> Self {
        Self { color: value.0 }
    }
}

/// Invert RGB channels while keeping alpha unchanged.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorInvertOptions {
    /// The input color.
    pub color: models::Color4,
}

impl ColorInvertOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4) -> Self {
        Self { color }
    }
}

impl From<models::Color4> for ColorInvertOptions {
    fn from(value: models::Color4) -> Self {
        Self { color: value }
    }
}

impl From<(models::Color4,)> for ColorInvertOptions {
    fn from(value: (models::Color4,)) -> Self {
        Self { color: value.0 }
    }
}

/// Raise a color's HSL lightness by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorLightenOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

impl ColorLightenOptions {
    /// Creates options with its required fields populated.
    pub fn new(amount: f64, color: models::Color4) -> Self {
        Self { amount, color }
    }
}

impl From<(f64, models::Color4)> for ColorLightenOptions {
    fn from(value: (f64, models::Color4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            amount: value0,
            color: value1,
        }
    }
}

/// Blend two colors using a weighted mix that accounts for alpha.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorMixOptions {
    /// The input color.
    pub color: models::Color4,
    /// The second color.
    pub other: models::Color4,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
    /// The mixing weight (default `0.5`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
}

impl ColorMixOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4, other: models::Color4) -> Self {
        Self {
            color,
            other,
            ..Self::default()
        }
    }
}

impl From<(models::Color4, models::Color4)> for ColorMixOptions {
    fn from(value: (models::Color4, models::Color4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            color: value0,
            other: value1,
            ..Self::default()
        }
    }
}

/// Offset every keyframe in a color channel by a per-component delta.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorOffsetChannelOptions {
    /// The color keyframe channel.
    pub channel: models::Channel2d,
    /// The per-component delta.
    pub delta: models::Vector4,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
}

impl ColorOffsetChannelOptions {
    /// Creates options with its required fields populated.
    pub fn new(channel: models::Channel2d, delta: models::Vector4) -> Self {
        Self {
            channel,
            delta,
            ..Self::default()
        }
    }
}

impl From<(models::Channel2d, models::Vector4)> for ColorOffsetChannelOptions {
    fn from(value: (models::Channel2d, models::Vector4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            channel: value0,
            delta: value1,
            ..Self::default()
        }
    }
}

/// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorOffsetOptions {
    /// The input color.
    pub color: models::Color4,
    /// The per-component delta.
    pub delta: models::Vector4,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
}

impl ColorOffsetOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4, delta: models::Vector4) -> Self {
        Self {
            color,
            delta,
            ..Self::default()
        }
    }
}

impl From<(models::Color4, models::Vector4)> for ColorOffsetOptions {
    fn from(value: (models::Color4, models::Vector4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            color: value0,
            delta: value1,
            ..Self::default()
        }
    }
}

/// Increase a color's alpha channel by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorOpacifyOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

impl ColorOpacifyOptions {
    /// Creates options with its required fields populated.
    pub fn new(amount: f64, color: models::Color4) -> Self {
        Self { amount, color }
    }
}

impl From<(f64, models::Color4)> for ColorOpacifyOptions {
    fn from(value: (f64, models::Color4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            amount: value0,
            color: value1,
        }
    }
}

/// Jitter every keyframe of a color channel within seeded per-component ranges.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorRandomizeChannelOptions {
    /// The color keyframe channel.
    pub channel: models::Channel2d,
    /// The maximum component offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max: Option<models::Vector4>,
    /// The minimum component offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub min: Option<models::Vector4>,
    /// The deterministic randomization seed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub seed: Option<i32>,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
}

impl ColorRandomizeChannelOptions {
    /// Creates options with its required fields populated.
    pub fn new(channel: models::Channel2d) -> Self {
        Self {
            channel,
            ..Self::default()
        }
    }
}

impl From<models::Channel2d> for ColorRandomizeChannelOptions {
    fn from(value: models::Channel2d) -> Self {
        Self {
            channel: value,
            ..Self::default()
        }
    }
}

impl From<(models::Channel2d,)> for ColorRandomizeChannelOptions {
    fn from(value: (models::Channel2d,)) -> Self {
        Self {
            channel: value.0,
            ..Self::default()
        }
    }
}

/// Jitter a color's components within seeded per-component ranges in the chosen space.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorRandomizeOptions {
    /// The input color.
    pub color: models::Color4,
    /// The maximum component offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max: Option<models::Vector4>,
    /// The minimum component offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub min: Option<models::Vector4>,
    /// The deterministic randomization seed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub seed: Option<i32>,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
}

impl ColorRandomizeOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4) -> Self {
        Self {
            color,
            ..Self::default()
        }
    }
}

impl From<models::Color4> for ColorRandomizeOptions {
    fn from(value: models::Color4) -> Self {
        Self {
            color: value,
            ..Self::default()
        }
    }
}

impl From<(models::Color4,)> for ColorRandomizeOptions {
    fn from(value: (models::Color4,)) -> Self {
        Self {
            color: value.0,
            ..Self::default()
        }
    }
}

/// Rotate a color's HSL hue by the given angle in degrees.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorRotateHueOptions {
    /// The input color.
    pub color: models::Color4,
    /// The hue rotation in degrees.
    pub degrees: f64,
}

impl ColorRotateHueOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4, degrees: f64) -> Self {
        Self { color, degrees }
    }
}

impl From<(models::Color4, f64)> for ColorRotateHueOptions {
    fn from(value: (models::Color4, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            color: value0,
            degrees: value1,
        }
    }
}

/// Raise a color's HSL saturation by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorSaturateOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

impl ColorSaturateOptions {
    /// Creates options with its required fields populated.
    pub fn new(amount: f64, color: models::Color4) -> Self {
        Self { amount, color }
    }
}

impl From<(f64, models::Color4)> for ColorSaturateOptions {
    fn from(value: (f64, models::Color4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            amount: value0,
            color: value1,
        }
    }
}

/// Multiply every keyframe of a color channel by a per-component factor.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorScaleChannelOptions {
    /// The color keyframe channel.
    pub channel: models::Channel2d,
    /// The per-component factor.
    pub factor: models::Vector4,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
}

impl ColorScaleChannelOptions {
    /// Creates options with its required fields populated.
    pub fn new(channel: models::Channel2d, factor: models::Vector4) -> Self {
        Self {
            channel,
            factor,
            ..Self::default()
        }
    }
}

impl From<(models::Channel2d, models::Vector4)> for ColorScaleChannelOptions {
    fn from(value: (models::Channel2d, models::Vector4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            channel: value0,
            factor: value1,
            ..Self::default()
        }
    }
}

/// Multiply a color's components by a per-component factor in the chosen color space.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorScaleOptions {
    /// The input color.
    pub color: models::Color4,
    /// The per-component factor.
    pub factor: models::Vector4,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
}

impl ColorScaleOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4, factor: models::Vector4) -> Self {
        Self {
            color,
            factor,
            ..Self::default()
        }
    }
}

impl From<(models::Color4, models::Vector4)> for ColorScaleOptions {
    fn from(value: (models::Color4, models::Vector4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            color: value0,
            factor: value1,
            ..Self::default()
        }
    }
}

/// Replace one component of a color in the chosen color space.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorSetComponentOptions {
    /// The input color.
    pub color: models::Color4,
    /// The component index.
    pub component: i32,
    /// The new component value.
    pub value: f64,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
}

impl ColorSetComponentOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4, component: i32, value: f64) -> Self {
        Self {
            color,
            component,
            value,
            ..Self::default()
        }
    }
}

impl From<(models::Color4, i32, f64)> for ColorSetComponentOptions {
    fn from(value: (models::Color4, i32, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            color: value0,
            component: value1,
            value: value2,
            ..Self::default()
        }
    }
}

/// Mix a color toward black by the given weight.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorShadeOptions {
    /// The input color.
    pub color: models::Color4,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
    /// The shade weight (default `0.5`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
}

impl ColorShadeOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4) -> Self {
        Self {
            color,
            ..Self::default()
        }
    }
}

impl From<models::Color4> for ColorShadeOptions {
    fn from(value: models::Color4) -> Self {
        Self {
            color: value,
            ..Self::default()
        }
    }
}

impl From<(models::Color4,)> for ColorShadeOptions {
    fn from(value: (models::Color4,)) -> Self {
        Self {
            color: value.0,
            ..Self::default()
        }
    }
}

/// Mix a color toward white by the given weight.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorTintOptions {
    /// The input color.
    pub color: models::Color4,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
    /// The tint weight (default `0.5`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub weight: Option<f64>,
}

impl ColorTintOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4) -> Self {
        Self {
            color,
            ..Self::default()
        }
    }
}

impl From<models::Color4> for ColorTintOptions {
    fn from(value: models::Color4) -> Self {
        Self {
            color: value,
            ..Self::default()
        }
    }
}

impl From<(models::Color4,)> for ColorTintOptions {
    fn from(value: (models::Color4,)) -> Self {
        Self {
            color: value.0,
            ..Self::default()
        }
    }
}

/// Convert a color to an (x, y, z, w) tuple in the chosen color space.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorToSpaceOptions {
    /// The input color.
    pub color: models::Color4,
    /// The color space (default `rgb`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::ColorSpace>,
}

impl ColorToSpaceOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4) -> Self {
        Self {
            color,
            ..Self::default()
        }
    }
}

impl From<models::Color4> for ColorToSpaceOptions {
    fn from(value: models::Color4) -> Self {
        Self {
            color: value,
            ..Self::default()
        }
    }
}

impl From<(models::Color4,)> for ColorToSpaceOptions {
    fn from(value: (models::Color4,)) -> Self {
        Self {
            color: value.0,
            ..Self::default()
        }
    }
}

/// Decrease a color's alpha channel by the given amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorTransparentizeOptions {
    /// The operation amount.
    pub amount: f64,
    /// The input color.
    pub color: models::Color4,
}

impl ColorTransparentizeOptions {
    /// Creates options with its required fields populated.
    pub fn new(amount: f64, color: models::Color4) -> Self {
        Self { amount, color }
    }
}

impl From<(f64, models::Color4)> for ColorTransparentizeOptions {
    fn from(value: (f64, models::Color4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            amount: value0,
            color: value1,
        }
    }
}

/// Return a color with its alpha channel set to the given value.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ColorWithAlphaOptions {
    /// The target alpha.
    pub alpha: f64,
    /// The input color.
    pub color: models::Color4,
}

impl ColorWithAlphaOptions {
    /// Creates options with its required fields populated.
    pub fn new(alpha: f64, color: models::Color4) -> Self {
        Self { alpha, color }
    }
}

impl From<(f64, models::Color4)> for ColorWithAlphaOptions {
    fn from(value: (f64, models::Color4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            alpha: value0,
            color: value1,
        }
    }
}

/// Snap command times to a beat grid and quantize scalar values to a step.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandAlignCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The beat duration.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub beat: Option<f64>,
    /// The alignment offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub offset: Option<f64>,
    /// The alignment subdivision.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub subdivision: Option<i32>,
    /// The value quantization step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value_step: Option<f64>,
}

impl CommandAlignCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(commands: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands,
            ..Self::default()
        }
    }
}

impl From<Vec<models::StoryboardCommand>> for CommandAlignCommandsOptions {
    fn from(value: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands: value,
            ..Self::default()
        }
    }
}

impl From<(Vec<models::StoryboardCommand>,)> for CommandAlignCommandsOptions {
    fn from(value: (Vec<models::StoryboardCommand>,)) -> Self {
        Self {
            commands: value.0,
            ..Self::default()
        }
    }
}

/// Re-ease command spans using a cubic-bezier control curve.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandApplyBezierOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The command kind.
    pub kind: models::StoryboardCommandKind,
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
    /// The sample count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub samples: Option<i32>,
}

impl CommandApplyBezierOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        commands: Vec<models::StoryboardCommand>,
        kind: models::StoryboardCommandKind,
        x1: f64,
        x2: f64,
        y1: f64,
        y2: f64,
    ) -> Self {
        Self {
            commands,
            kind,
            x1,
            x2,
            y1,
            y2,
            ..Self::default()
        }
    }
}

impl
    From<(
        Vec<models::StoryboardCommand>,
        models::StoryboardCommandKind,
        f64,
        f64,
        f64,
        f64,
    )> for CommandApplyBezierOptions
{
    fn from(
        value: (
            Vec<models::StoryboardCommand>,
            models::StoryboardCommandKind,
            f64,
            f64,
            f64,
            f64,
        ),
    ) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        let value4 = value.4;
        let value5 = value.5;
        Self {
            commands: value0,
            kind: value1,
            x1: value2,
            x2: value3,
            y1: value4,
            y2: value5,
            ..Self::default()
        }
    }
}

/// Re-ease command spans using the requested easing function.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandApplyEasingOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The easing function.
    pub easing: models::Easing,
    /// The command kind.
    pub kind: models::StoryboardCommandKind,
    /// The sample count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub samples: Option<i32>,
}

impl CommandApplyEasingOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        commands: Vec<models::StoryboardCommand>,
        easing: models::Easing,
        kind: models::StoryboardCommandKind,
    ) -> Self {
        Self {
            commands,
            easing,
            kind,
            ..Self::default()
        }
    }
}

impl
    From<(
        Vec<models::StoryboardCommand>,
        models::Easing,
        models::StoryboardCommandKind,
    )> for CommandApplyEasingOptions
{
    fn from(
        value: (
            Vec<models::StoryboardCommand>,
            models::Easing,
            models::StoryboardCommandKind,
        ),
    ) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            commands: value0,
            easing: value1,
            kind: value2,
            ..Self::default()
        }
    }
}

/// Clone a command set several times, shifting each copy by an offset in milliseconds.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandDuplicateCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The duplication count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// The duplication time offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub offset: Option<f64>,
}

impl CommandDuplicateCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(commands: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands,
            ..Self::default()
        }
    }
}

impl From<Vec<models::StoryboardCommand>> for CommandDuplicateCommandsOptions {
    fn from(value: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands: value,
            ..Self::default()
        }
    }
}

impl From<(Vec<models::StoryboardCommand>,)> for CommandDuplicateCommandsOptions {
    fn from(value: (Vec<models::StoryboardCommand>,)) -> Self {
        Self {
            commands: value.0,
            ..Self::default()
        }
    }
}

/// Keep only commands matching the kind or time range.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandFilterCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The range end.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// A command kind filter.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The range start.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

impl CommandFilterCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(commands: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands,
            ..Self::default()
        }
    }
}

impl From<Vec<models::StoryboardCommand>> for CommandFilterCommandsOptions {
    fn from(value: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands: value,
            ..Self::default()
        }
    }
}

impl From<(Vec<models::StoryboardCommand>,)> for CommandFilterCommandsOptions {
    fn from(value: (Vec<models::StoryboardCommand>,)) -> Self {
        Self {
            commands: value.0,
            ..Self::default()
        }
    }
}

/// Collapse commands to a single constant span using the chosen flatten mode.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandFlattenCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// A command kind filter.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The flatten mode.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mode: Option<models::FlattenMode>,
    /// The constant value when `mode` is `value`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
}

impl CommandFlattenCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(commands: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands,
            ..Self::default()
        }
    }
}

impl From<Vec<models::StoryboardCommand>> for CommandFlattenCommandsOptions {
    fn from(value: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands: value,
            ..Self::default()
        }
    }
}

impl From<(Vec<models::StoryboardCommand>,)> for CommandFlattenCommandsOptions {
    fn from(value: (Vec<models::StoryboardCommand>,)) -> Self {
        Self {
            commands: value.0,
            ..Self::default()
        }
    }
}

/// Map scalar command values through a scale and offset transform.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandMapCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The value offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value_offset: Option<f64>,
    /// The value scale.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value_scale: Option<f64>,
}

impl CommandMapCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(commands: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands,
            ..Self::default()
        }
    }
}

impl From<Vec<models::StoryboardCommand>> for CommandMapCommandsOptions {
    fn from(value: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands: value,
            ..Self::default()
        }
    }
}

impl From<(Vec<models::StoryboardCommand>,)> for CommandMapCommandsOptions {
    fn from(value: (Vec<models::StoryboardCommand>,)) -> Self {
        Self {
            commands: value.0,
            ..Self::default()
        }
    }
}

/// Merge adjacent continuous commands of the same kind within a tolerance.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandMergeCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The merge tolerance.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tolerance: Option<f64>,
}

impl CommandMergeCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(commands: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands,
            ..Self::default()
        }
    }
}

impl From<Vec<models::StoryboardCommand>> for CommandMergeCommandsOptions {
    fn from(value: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands: value,
            ..Self::default()
        }
    }
}

impl From<(Vec<models::StoryboardCommand>,)> for CommandMergeCommandsOptions {
    fn from(value: (Vec<models::StoryboardCommand>,)) -> Self {
        Self {
            commands: value.0,
            ..Self::default()
        }
    }
}

/// A sprite command with typed endpoint values.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandOptions {
    /// The command kind.
    pub kind: models::CommandRequestKind,
    /// The command start time in milliseconds.
    pub start_time: f64,
    /// The command end time in milliseconds.
    pub end_time: f64,
    /// The easing function.
    pub easing: models::Easing,
    /// The typed start value (scalar, point, color or parameter).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<models::CommandValue>,
    /// The typed end value (scalar, point, color or parameter).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<models::CommandValue>,
    /// The parameter kind for a `parameter` command.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parameter: Option<models::ParameterType>,
    /// An optional CSS-style cubic-bezier custom easing.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cubic_bezier: Option<models::CubicBezierEasing>,
}

impl CommandOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        kind: models::CommandRequestKind,
        start_time: f64,
        end_time: f64,
        easing: models::Easing,
    ) -> Self {
        Self {
            kind,
            start_time,
            end_time,
            easing,
            ..Self::default()
        }
    }
}

impl From<(models::CommandRequestKind, f64, f64, models::Easing)> for CommandOptions {
    fn from(value: (models::CommandRequestKind, f64, f64, models::Easing)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            kind: value0,
            start_time: value1,
            end_time: value2,
            easing: value3,
            ..Self::default()
        }
    }
}

/// Round command times and scalar values to the requested steps.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandQuantizeCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The time quantization step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub time_step: Option<f64>,
    /// The value quantization step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value_step: Option<f64>,
}

impl CommandQuantizeCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(commands: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands,
            ..Self::default()
        }
    }
}

impl From<Vec<models::StoryboardCommand>> for CommandQuantizeCommandsOptions {
    fn from(value: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands: value,
            ..Self::default()
        }
    }
}

impl From<(Vec<models::StoryboardCommand>,)> for CommandQuantizeCommandsOptions {
    fn from(value: (Vec<models::StoryboardCommand>,)) -> Self {
        Self {
            commands: value.0,
            ..Self::default()
        }
    }
}

/// Add seeded jitter to command endpoint values within a range.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandRandomizeCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The randomization maximum.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max: Option<f64>,
    /// The randomization minimum.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub min: Option<f64>,
    /// The deterministic randomization seed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub seed: Option<i32>,
}

impl CommandRandomizeCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(commands: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands,
            ..Self::default()
        }
    }
}

impl From<Vec<models::StoryboardCommand>> for CommandRandomizeCommandsOptions {
    fn from(value: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands: value,
            ..Self::default()
        }
    }
}

impl From<(Vec<models::StoryboardCommand>,)> for CommandRandomizeCommandsOptions {
    fn from(value: (Vec<models::StoryboardCommand>,)) -> Self {
        Self {
            commands: value.0,
            ..Self::default()
        }
    }
}

/// Remove commands matching the kind or time range.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandRemoveCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The range end.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// A command kind filter.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The range start.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

impl CommandRemoveCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(commands: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands,
            ..Self::default()
        }
    }
}

impl From<Vec<models::StoryboardCommand>> for CommandRemoveCommandsOptions {
    fn from(value: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands: value,
            ..Self::default()
        }
    }
}

impl From<(Vec<models::StoryboardCommand>,)> for CommandRemoveCommandsOptions {
    fn from(value: (Vec<models::StoryboardCommand>,)) -> Self {
        Self {
            commands: value.0,
            ..Self::default()
        }
    }
}

/// Reverse command order and values in time about a span.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandReverseCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The range end.
    pub end: f64,
    /// The range start.
    pub start: f64,
}

impl CommandReverseCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(commands: Vec<models::StoryboardCommand>, end: f64, start: f64) -> Self {
        Self {
            commands,
            end,
            start,
        }
    }
}

impl From<(Vec<models::StoryboardCommand>, f64, f64)> for CommandReverseCommandsOptions {
    fn from(value: (Vec<models::StoryboardCommand>, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            commands: value0,
            end: value1,
            start: value2,
        }
    }
}

/// Scale command times about an anchor by a factor.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandScaleCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The scaling factor.
    pub factor: f64,
    /// The scaling anchor time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub anchor: Option<f64>,
}

impl CommandScaleCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(commands: Vec<models::StoryboardCommand>, factor: f64) -> Self {
        Self {
            commands,
            factor,
            ..Self::default()
        }
    }
}

impl From<(Vec<models::StoryboardCommand>, f64)> for CommandScaleCommandsOptions {
    fn from(value: (Vec<models::StoryboardCommand>, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            commands: value0,
            factor: value1,
            ..Self::default()
        }
    }
}

/// Select commands matching a kind and/or time range without mutating the input.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandSelectCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The range end.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// A command kind filter.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The range start.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

impl CommandSelectCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(commands: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands,
            ..Self::default()
        }
    }
}

impl From<Vec<models::StoryboardCommand>> for CommandSelectCommandsOptions {
    fn from(value: Vec<models::StoryboardCommand>) -> Self {
        Self {
            commands: value,
            ..Self::default()
        }
    }
}

impl From<(Vec<models::StoryboardCommand>,)> for CommandSelectCommandsOptions {
    fn from(value: (Vec<models::StoryboardCommand>,)) -> Self {
        Self {
            commands: value.0,
            ..Self::default()
        }
    }
}

/// Set the easing function on every command in the set.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandSetEasingOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The easing function.
    pub easing: models::Easing,
}

impl CommandSetEasingOptions {
    /// Creates options with its required fields populated.
    pub fn new(commands: Vec<models::StoryboardCommand>, easing: models::Easing) -> Self {
        Self { commands, easing }
    }
}

impl From<(Vec<models::StoryboardCommand>, models::Easing)> for CommandSetEasingOptions {
    fn from(value: (Vec<models::StoryboardCommand>, models::Easing)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            commands: value0,
            easing: value1,
        }
    }
}

/// Shift every command's start and end time by a delta in milliseconds.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandShiftCommandsOptions {
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
    /// The shift delta.
    pub delta: f64,
}

impl CommandShiftCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(commands: Vec<models::StoryboardCommand>, delta: f64) -> Self {
        Self { commands, delta }
    }
}

impl From<(Vec<models::StoryboardCommand>, f64)> for CommandShiftCommandsOptions {
    fn from(value: (Vec<models::StoryboardCommand>, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            commands: value0,
            delta: value1,
        }
    }
}

/// Split commands spanning a time into two linear pieces.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CommandSplitCommandsOptions {
    /// The split time.
    pub at: f64,
    /// The input commands.
    pub commands: Vec<models::StoryboardCommand>,
}

impl CommandSplitCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(at: f64, commands: Vec<models::StoryboardCommand>) -> Self {
        Self { at, commands }
    }
}

impl From<(f64, Vec<models::StoryboardCommand>)> for CommandSplitCommandsOptions {
    fn from(value: (f64, Vec<models::StoryboardCommand>)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            at: value0,
            commands: value1,
        }
    }
}

/// A property query against a control point.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ControlPointValueOptions {
    /// The control point whose properties are queried.
    pub control_point: models::ControlPoint,
}

impl ControlPointValueOptions {
    /// Creates options with its required fields populated.
    pub fn new(control_point: models::ControlPoint) -> Self {
        Self { control_point }
    }
}

impl From<models::ControlPoint> for ControlPointValueOptions {
    fn from(value: models::ControlPoint) -> Self {
        Self {
            control_point: value,
        }
    }
}

impl From<(models::ControlPoint,)> for ControlPointValueOptions {
    fn from(value: (models::ControlPoint,)) -> Self {
        Self {
            control_point: value.0,
        }
    }
}

/// Create an animation sprite.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CreateAnimationOptions {
    /// The texture path (relative to the mapset).
    pub path: String,
    /// The number of frames.
    pub frames: i32,
    /// Delay between frames, in milliseconds.
    pub frame_delay: f64,
    /// How the animation loops.
    pub loop_type: models::OsbLoopType,
    /// The sprite anchor origin.
    pub origin: models::OsbOrigin,
    /// The initial position.
    pub position: models::Vector2,
    /// The target layer name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<String>,
}

impl CreateAnimationOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        path: String,
        frames: i32,
        frame_delay: f64,
        loop_type: models::OsbLoopType,
        origin: models::OsbOrigin,
        position: models::Vector2,
    ) -> Self {
        Self {
            path,
            frames,
            frame_delay,
            loop_type,
            origin,
            position,
            ..Self::default()
        }
    }
}

impl
    From<(
        String,
        i32,
        f64,
        models::OsbLoopType,
        models::OsbOrigin,
        models::Vector2,
    )> for CreateAnimationOptions
{
    fn from(
        value: (
            String,
            i32,
            f64,
            models::OsbLoopType,
            models::OsbOrigin,
            models::Vector2,
        ),
    ) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        let value4 = value.4;
        let value5 = value.5;
        Self {
            path: value0,
            frames: value1,
            frame_delay: value2,
            loop_type: value3,
            origin: value4,
            position: value5,
            ..Self::default()
        }
    }
}

/// Create a sound sample on a layer.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CreateSampleOptions {
    /// The sample path (relative to the mapset).
    pub path: String,
    /// The sample time in milliseconds.
    pub time: f64,
    /// The sample volume (`0..=100`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub volume: Option<f64>,
    /// The target layer name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<String>,
}

impl CreateSampleOptions {
    /// Creates options with its required fields populated.
    pub fn new(path: String, time: f64) -> Self {
        Self {
            path,
            time,
            ..Self::default()
        }
    }
}

impl From<(String, f64)> for CreateSampleOptions {
    fn from(value: (String, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            path: value0,
            time: value1,
            ..Self::default()
        }
    }
}

/// Create a sprite.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CreateSpriteOptions {
    /// The texture path (relative to the mapset).
    pub path: String,
    /// The sprite anchor origin.
    pub origin: models::OsbOrigin,
    /// The initial position; omitted means the sprite's default.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub position: Option<models::Vector2>,
    /// The target layer name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<String>,
}

impl CreateSpriteOptions {
    /// Creates options with its required fields populated.
    pub fn new(path: String, origin: models::OsbOrigin) -> Self {
        Self {
            path,
            origin,
            ..Self::default()
        }
    }
}

impl From<(String, models::OsbOrigin)> for CreateSpriteOptions {
    fn from(value: (String, models::OsbOrigin)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            path: value0,
            origin: value1,
            ..Self::default()
        }
    }
}

/// A curve hit-test request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CurveDistanceOptions {
    /// The curve.
    pub curve: models::CurveSpec,
    /// The query point.
    pub point: models::Vector2,
}

impl CurveDistanceOptions {
    /// Creates options with its required fields populated.
    pub fn new(curve: models::CurveSpec, point: models::Vector2) -> Self {
        Self { curve, point }
    }
}

impl From<(models::CurveSpec, models::Vector2)> for CurveDistanceOptions {
    fn from(value: (models::CurveSpec, models::Vector2)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            curve: value0,
            point: value1,
        }
    }
}

/// A curve offset request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CurveOffsetOptions {
    /// The curve.
    pub curve: models::CurveSpec,
    /// The signed offset along the curve's local normal.
    pub distance: f64,
}

impl CurveOffsetOptions {
    /// Creates options with its required fields populated.
    pub fn new(curve: models::CurveSpec, distance: f64) -> Self {
        Self { curve, distance }
    }
}

impl From<(models::CurveSpec, f64)> for CurveOffsetOptions {
    fn from(value: (models::CurveSpec, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            curve: value0,
            distance: value1,
        }
    }
}

/// A curve query.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CurveOptions {
    /// The curve.
    pub curve: models::CurveSpec,
}

impl CurveOptions {
    /// Creates options with its required fields populated.
    pub fn new(curve: models::CurveSpec) -> Self {
        Self { curve }
    }
}

impl From<models::CurveSpec> for CurveOptions {
    fn from(value: models::CurveSpec) -> Self {
        Self { curve: value }
    }
}

impl From<(models::CurveSpec,)> for CurveOptions {
    fn from(value: (models::CurveSpec,)) -> Self {
        Self { curve: value.0 }
    }
}

/// A curve query at a parametric or arc-length position.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CurvePointOptions {
    /// The curve.
    pub curve: models::CurveSpec,
    /// The position in `0.0..=1.0`.
    pub t: f64,
    /// Sample by arc length instead of the raw parameter (default `false`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub by_arc_length: Option<bool>,
}

impl CurvePointOptions {
    /// Creates options with its required fields populated.
    pub fn new(curve: models::CurveSpec, t: f64) -> Self {
        Self {
            curve,
            t,
            ..Self::default()
        }
    }
}

impl From<(models::CurveSpec, f64)> for CurvePointOptions {
    fn from(value: (models::CurveSpec, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            curve: value0,
            t: value1,
            ..Self::default()
        }
    }
}

/// A curve sampling request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct CurveSampleOptions {
    /// The number of points to sample.
    pub count: i32,
    /// The curve.
    pub curve: models::CurveSpec,
    /// Sample by arc length instead of the raw parameter (default `false`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub by_arc_length: Option<bool>,
}

impl CurveSampleOptions {
    /// Creates options with its required fields populated.
    pub fn new(count: i32, curve: models::CurveSpec) -> Self {
        Self {
            count,
            curve,
            ..Self::default()
        }
    }
}

impl From<(i32, models::CurveSpec)> for CurveSampleOptions {
    fn from(value: (i32, models::CurveSpec)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            count: value0,
            curve: value1,
            ..Self::default()
        }
    }
}

/// A diagnostics request for the beatmap model.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct DiagnoseBeatmapOptions {
    /// The beatmap model.
    pub beatmap: models::Beatmap,
}

impl DiagnoseBeatmapOptions {
    /// Creates options with its required fields populated.
    pub fn new(beatmap: models::Beatmap) -> Self {
        Self { beatmap }
    }
}

impl From<models::Beatmap> for DiagnoseBeatmapOptions {
    fn from(value: models::Beatmap) -> Self {
        Self { beatmap: value }
    }
}

impl From<(models::Beatmap,)> for DiagnoseBeatmapOptions {
    fn from(value: (models::Beatmap,)) -> Self {
        Self { beatmap: value.0 }
    }
}

/// A diagnostics request for the storyboard model.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct DiagnoseStoryboardOptions {
    /// The storyboard model.
    pub storyboard: models::Storyboard,
}

impl DiagnoseStoryboardOptions {
    /// Creates options with its required fields populated.
    pub fn new(storyboard: models::Storyboard) -> Self {
        Self { storyboard }
    }
}

impl From<models::Storyboard> for DiagnoseStoryboardOptions {
    fn from(value: models::Storyboard) -> Self {
        Self { storyboard: value }
    }
}

impl From<(models::Storyboard,)> for DiagnoseStoryboardOptions {
    fn from(value: (models::Storyboard,)) -> Self {
        Self {
            storyboard: value.0,
        }
    }
}

/// Scale a difficulty setting between min, mid and max across difficulty 0..10.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct DifficultyRangeOptions {
    /// The difficulty setting value in `0..=10`.
    pub difficulty: f64,
    /// The output value at difficulty `10`.
    pub max: f64,
    /// The output value at difficulty `5`.
    pub mid: f64,
    /// The output value at difficulty `0`.
    pub min: f64,
}

impl DifficultyRangeOptions {
    /// Creates options with its required fields populated.
    pub fn new(difficulty: f64, max: f64, mid: f64, min: f64) -> Self {
        Self {
            difficulty,
            max,
            mid,
            min,
        }
    }
}

impl From<(f64, f64, f64, f64)> for DifficultyRangeOptions {
    fn from(value: (f64, f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            difficulty: value0,
            max: value1,
            mid: value2,
            min: value3,
        }
    }
}

/// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingAmplifyBezierOptions {
    /// The normalized time.
    pub t: f64,
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
    /// The amplification amount (default `2`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
}

impl EasingAmplifyBezierOptions {
    /// Creates options with its required fields populated.
    pub fn new(t: f64, x1: f64, x2: f64, y1: f64, y2: f64) -> Self {
        Self {
            t,
            x1,
            x2,
            y1,
            y2,
            ..Self::default()
        }
    }
}

impl From<(f64, f64, f64, f64, f64)> for EasingAmplifyBezierOptions {
    fn from(value: (f64, f64, f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        let value4 = value.4;
        Self {
            t: value0,
            x1: value1,
            x2: value2,
            y1: value3,
            y2: value4,
            ..Self::default()
        }
    }
}

/// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingAmplifyEasingOptions {
    /// The amplification amount.
    pub amount: f64,
    /// The easing function.
    pub easing: models::Easing,
    /// The normalized time.
    pub t: f64,
}

impl EasingAmplifyEasingOptions {
    /// Creates options with its required fields populated.
    pub fn new(amount: f64, easing: models::Easing, t: f64) -> Self {
        Self { amount, easing, t }
    }
}

impl From<(f64, models::Easing, f64)> for EasingAmplifyEasingOptions {
    fn from(value: (f64, models::Easing, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            amount: value0,
            easing: value1,
            t: value2,
        }
    }
}

/// Evaluate a cubic-bezier easing curve at normalized time t.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingBezierValueOptions {
    /// The normalized time.
    pub t: f64,
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
}

impl EasingBezierValueOptions {
    /// Creates options with its required fields populated.
    pub fn new(t: f64, x1: f64, x2: f64, y1: f64, y2: f64) -> Self {
        Self { t, x1, x2, y1, y2 }
    }
}

impl From<(f64, f64, f64, f64, f64)> for EasingBezierValueOptions {
    fn from(value: (f64, f64, f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        let value4 = value.4;
        Self {
            t: value0,
            x1: value1,
            x2: value2,
            y1: value3,
            y2: value4,
        }
    }
}

/// Blend the outputs of two easing functions by an amount in 0..1.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingBlendEasingOptions {
    /// The first easing.
    pub a: models::Easing,
    /// The second easing.
    pub b: models::Easing,
    /// The normalized time.
    pub t: f64,
    /// The blend amount (default `0.5`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
}

impl EasingBlendEasingOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Easing, b: models::Easing, t: f64) -> Self {
        Self {
            a,
            b,
            t,
            ..Self::default()
        }
    }
}

impl From<(models::Easing, models::Easing, f64)> for EasingBlendEasingOptions {
    fn from(value: (models::Easing, models::Easing, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            a: value0,
            b: value1,
            t: value2,
            ..Self::default()
        }
    }
}

/// Compose two easing functions as outer(inner(t)).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingComposeEasingOptions {
    /// The inner easing.
    pub inner: models::Easing,
    /// The outer easing.
    pub outer: models::Easing,
    /// The normalized time.
    pub t: f64,
}

impl EasingComposeEasingOptions {
    /// Creates options with its required fields populated.
    pub fn new(inner: models::Easing, outer: models::Easing, t: f64) -> Self {
        Self { inner, outer, t }
    }
}

impl From<(models::Easing, models::Easing, f64)> for EasingComposeEasingOptions {
    fn from(value: (models::Easing, models::Easing, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            inner: value0,
            outer: value1,
            t: value2,
        }
    }
}

/// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingMirrorEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The normalized time.
    pub t: f64,
}

impl EasingMirrorEasingOptions {
    /// Creates options with its required fields populated.
    pub fn new(easing: models::Easing, t: f64) -> Self {
        Self { easing, t }
    }
}

impl From<(models::Easing, f64)> for EasingMirrorEasingOptions {
    fn from(value: (models::Easing, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            easing: value0,
            t: value1,
        }
    }
}

/// Run an easing forward over the first half and backward over the second.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingPingPongEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The normalized time.
    pub t: f64,
}

impl EasingPingPongEasingOptions {
    /// Creates options with its required fields populated.
    pub fn new(easing: models::Easing, t: f64) -> Self {
        Self { easing, t }
    }
}

impl From<(models::Easing, f64)> for EasingPingPongEasingOptions {
    fn from(value: (models::Easing, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            easing: value0,
            t: value1,
        }
    }
}

/// Evaluate a piecewise easing remap defined by segments.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingRemapEasingOptions {
    /// The piecewise remap segments.
    pub segments: Vec<models::EasingSegment>,
    /// The normalized time.
    pub t: f64,
}

impl EasingRemapEasingOptions {
    /// Creates options with its required fields populated.
    pub fn new(segments: Vec<models::EasingSegment>, t: f64) -> Self {
        Self { segments, t }
    }
}

impl From<(Vec<models::EasingSegment>, f64)> for EasingRemapEasingOptions {
    fn from(value: (Vec<models::EasingSegment>, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            segments: value0,
            t: value1,
        }
    }
}

/// Tile an easing function a number of times across normalized time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingRepeatEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The normalized time.
    pub t: f64,
    /// The repeat count (default `2`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
}

impl EasingRepeatEasingOptions {
    /// Creates options with its required fields populated.
    pub fn new(easing: models::Easing, t: f64) -> Self {
        Self {
            easing,
            t,
            ..Self::default()
        }
    }
}

impl From<(models::Easing, f64)> for EasingRepeatEasingOptions {
    fn from(value: (models::Easing, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            easing: value0,
            t: value1,
            ..Self::default()
        }
    }
}

/// Time-reverse an easing function while keeping the endpoints fixed.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingReverseEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The normalized time.
    pub t: f64,
}

impl EasingReverseEasingOptions {
    /// Creates options with its required fields populated.
    pub fn new(easing: models::Easing, t: f64) -> Self {
        Self { easing, t }
    }
}

impl From<(models::Easing, f64)> for EasingReverseEasingOptions {
    fn from(value: (models::Easing, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            easing: value0,
            t: value1,
        }
    }
}

/// Sample a cubic-bezier easing curve into a list of values.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingSampleBezierOptions {
    /// The cubic-bezier x1 control point.
    pub x1: f64,
    /// The cubic-bezier x2 control point.
    pub x2: f64,
    /// The cubic-bezier y1 control point.
    pub y1: f64,
    /// The cubic-bezier y2 control point.
    pub y2: f64,
    /// The sample count (default `8`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
}

impl EasingSampleBezierOptions {
    /// Creates options with its required fields populated.
    pub fn new(x1: f64, x2: f64, y1: f64, y2: f64) -> Self {
        Self {
            x1,
            x2,
            y1,
            y2,
            ..Self::default()
        }
    }
}

impl From<(f64, f64, f64, f64)> for EasingSampleBezierOptions {
    fn from(value: (f64, f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            x1: value0,
            x2: value1,
            y1: value2,
            y2: value3,
            ..Self::default()
        }
    }
}

/// Sample a named easing function into a list of evenly spaced values.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingSampleEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The sample count (default `8`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
}

impl EasingSampleEasingOptions {
    /// Creates options with its required fields populated.
    pub fn new(easing: models::Easing) -> Self {
        Self {
            easing,
            ..Self::default()
        }
    }
}

impl From<models::Easing> for EasingSampleEasingOptions {
    fn from(value: models::Easing) -> Self {
        Self {
            easing: value,
            ..Self::default()
        }
    }
}

impl From<(models::Easing,)> for EasingSampleEasingOptions {
    fn from(value: (models::Easing,)) -> Self {
        Self {
            easing: value.0,
            ..Self::default()
        }
    }
}

/// Return the stagger offset for an element index and step.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingStaggerEasingOptions {
    /// The stagger index.
    pub index: i32,
    /// The stagger step.
    pub step: f64,
}

impl EasingStaggerEasingOptions {
    /// Creates options with its required fields populated.
    pub fn new(index: i32, step: f64) -> Self {
        Self { index, step }
    }
}

impl From<(i32, f64)> for EasingStaggerEasingOptions {
    fn from(value: (i32, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            index: value0,
            step: value1,
        }
    }
}

/// Evaluate an easing over a subrange by remapping normalized time before applying it.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingStretchEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The remap range start.
    pub from: f64,
    /// The normalized time.
    pub t: f64,
    /// The remap range end.
    pub to: f64,
}

impl EasingStretchEasingOptions {
    /// Creates options with its required fields populated.
    pub fn new(easing: models::Easing, from: f64, t: f64, to: f64) -> Self {
        Self {
            easing,
            from,
            t,
            to,
        }
    }
}

impl From<(models::Easing, f64, f64, f64)> for EasingStretchEasingOptions {
    fn from(value: (models::Easing, f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            easing: value0,
            from: value1,
            t: value2,
            to: value3,
        }
    }
}

/// A named-or-custom easing evaluation request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EasingValueOptions {
    /// The normalized time in `0.0..=1.0`.
    pub t: f64,
    /// A named easing (used when `cubicBezier` is absent).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub easing: Option<models::Easing>,
    /// A CSS-style cubic-bezier easing.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cubic_bezier: Option<models::CubicBezierEasing>,
}

impl EasingValueOptions {
    /// Creates options with its required fields populated.
    pub fn new(t: f64) -> Self {
        Self {
            t,
            ..Self::default()
        }
    }
}

impl From<f64> for EasingValueOptions {
    fn from(value: f64) -> Self {
        Self {
            t: value,
            ..Self::default()
        }
    }
}

impl From<(f64,)> for EasingValueOptions {
    fn from(value: (f64,)) -> Self {
        Self {
            t: value.0,
            ..Self::default()
        }
    }
}

/// An ellipse sampling request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EllipseOptions {
    /// The ellipse centre.
    pub center: models::Vector2,
    /// The horizontal radius.
    pub radius_x: f64,
    /// The vertical radius.
    pub radius_y: f64,
    /// The number of points (default `64`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
}

impl EllipseOptions {
    /// Creates options with its required fields populated.
    pub fn new(center: models::Vector2, radius_x: f64, radius_y: f64) -> Self {
        Self {
            center,
            radius_x,
            radius_y,
            ..Self::default()
        }
    }
}

impl From<(models::Vector2, f64, f64)> for EllipseOptions {
    fn from(value: (models::Vector2, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            center: value0,
            radius_x: value1,
            radius_y: value2,
            ..Self::default()
        }
    }
}

/// An image-sequence encoding request (frames -> video).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct EncodeVideoOptions {
    /// The input filename pattern (e.g. `frames/frame_%04d.png`).
    pub input_pattern: String,
    /// The output video path.
    pub output: String,
    /// The frame rate.
    pub fps: f64,
    /// The video codec (default `libx264`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub codec: Option<models::VideoCodec>,
    /// The constant-rate-factor quality (`0`-`51`; lower is better).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub crf: Option<i32>,
    /// The output pixel format (default `yuv420p`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pixel_format: Option<models::PixelFormat>,
}

impl EncodeVideoOptions {
    /// Creates options with its required fields populated.
    pub fn new(input_pattern: String, output: String, fps: f64) -> Self {
        Self {
            input_pattern,
            output,
            fps,
            ..Self::default()
        }
    }
}

impl From<(String, String, f64)> for EncodeVideoOptions {
    fn from(value: (String, String, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            input_pattern: value0,
            output: value1,
            fps: value2,
            ..Self::default()
        }
    }
}

/// A direct `.osb` export request from raw text.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ExportOsbOptions {
    /// The `.osb` storyboard text to re-export.
    pub text: String,
    /// Optional writer/export settings.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<models::ExportSettings>,
}

impl ExportOsbOptions {
    /// Creates options with its required fields populated.
    pub fn new(text: String) -> Self {
        Self {
            text,
            ..Self::default()
        }
    }
}

impl From<String> for ExportOsbOptions {
    fn from(value: String) -> Self {
        Self {
            text: value,
            ..Self::default()
        }
    }
}

impl From<(String,)> for ExportOsbOptions {
    fn from(value: (String,)) -> Self {
        Self {
            text: value.0,
            ..Self::default()
        }
    }
}

/// A request to export a beatmap as `.osu` text.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ExportOsuOptions {
    /// The beatmap to serialize.
    pub beatmap: models::Beatmap,
}

impl ExportOsuOptions {
    /// Creates options with its required fields populated.
    pub fn new(beatmap: models::Beatmap) -> Self {
        Self { beatmap }
    }
}

impl From<models::Beatmap> for ExportOsuOptions {
    fn from(value: models::Beatmap) -> Self {
        Self { beatmap: value }
    }
}

impl From<(models::Beatmap,)> for ExportOsuOptions {
    fn from(value: (models::Beatmap,)) -> Self {
        Self { beatmap: value.0 }
    }
}

/// A direct `.osb` export request from a storyboard model.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ExportStoryboardOptions {
    /// The storyboard model to export.
    pub storyboard: models::Storyboard,
    /// Optional writer/export settings.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<models::ExportSettings>,
}

impl ExportStoryboardOptions {
    /// Creates options with its required fields populated.
    pub fn new(storyboard: models::Storyboard) -> Self {
        Self {
            storyboard,
            ..Self::default()
        }
    }
}

impl From<models::Storyboard> for ExportStoryboardOptions {
    fn from(value: models::Storyboard) -> Self {
        Self {
            storyboard: value,
            ..Self::default()
        }
    }
}

impl From<(models::Storyboard,)> for ExportStoryboardOptions {
    fn from(value: (models::Storyboard,)) -> Self {
        Self {
            storyboard: value.0,
            ..Self::default()
        }
    }
}

/// An audio-extraction request (media -> audio file).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ExtractAudioOptions {
    /// The input media path.
    pub input: String,
    /// The output audio path (its extension selects the format).
    pub output: String,
}

impl ExtractAudioOptions {
    /// Creates options with its required fields populated.
    pub fn new(input: String, output: String) -> Self {
        Self { input, output }
    }
}

impl From<(String, String)> for ExtractAudioOptions {
    fn from(value: (String, String)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            input: value0,
            output: value1,
        }
    }
}

/// A frame-extraction request (video -> image sequence).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ExtractFramesOptions {
    /// The input media path.
    pub input: String,
    /// The directory to write frames into.
    pub output_dir: String,
    /// The maximum number of frames to extract.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// The end time in seconds (exclusive).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The sampling rate (frames per second); defaults to the source rate.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fps: Option<f64>,
    /// Scale frames to this height.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub height: Option<i32>,
    /// The output pixel format (default `png` for frames).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pixel_format: Option<models::PixelFormat>,
    /// The start time in seconds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
    /// Scale frames to this width.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub width: Option<i32>,
}

impl ExtractFramesOptions {
    /// Creates options with its required fields populated.
    pub fn new(input: String, output_dir: String) -> Self {
        Self {
            input,
            output_dir,
            ..Self::default()
        }
    }
}

impl From<(String, String)> for ExtractFramesOptions {
    fn from(value: (String, String)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            input: value0,
            output_dir: value1,
            ..Self::default()
        }
    }
}

/// Query the FFT frequency for an audio path or custom override.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct FftFrequencyOptions {
    /// A positive custom frequency override in hertz.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub custom_frequency: Option<f64>,
    /// Optional audio path (relative to the mapset root) to inspect.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
}

impl FftFrequencyOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// An FFT request against a `.wav` file.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct FftOptions {
    /// Path to the audio file.
    pub path: String,
    /// A normalization cut-off fraction in `0..=1`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cutoff: Option<f64>,
    /// The easing applied across the bins.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub easing: Option<models::Easing>,
    /// Number of raw FFT floating-point values (default 1024).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub floating_point_values: Option<i32>,
    /// A frequency cut-off in hertz.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub frequency_cutoff: Option<f64>,
    /// Output length multiplier (source default 10 for advanced sampling).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub length_multiplier: Option<i32>,
    /// Number of frequency bins.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub magnitudes: Option<i32>,
    /// Whether to duplicate each bin into separate channel values.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub split_channels: Option<bool>,
    /// Spectrum stretch factor (1.0 by default).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stretch: Option<f64>,
    /// Sample time in milliseconds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub time: Option<f64>,
}

impl FftOptions {
    /// Creates options with its required fields populated.
    pub fn new(path: String) -> Self {
        Self {
            path,
            ..Self::default()
        }
    }
}

impl From<String> for FftOptions {
    fn from(value: String) -> Self {
        Self {
            path: value,
            ..Self::default()
        }
    }
}

impl From<(String,)> for FftOptions {
    fn from(value: (String,)) -> Self {
        Self {
            path: value.0,
            ..Self::default()
        }
    }
}

/// A curve-fitting request: approximate a polyline with cubic Béziers.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct FitOptions {
    /// The points to fit.
    pub points: Vec<models::Vector2>,
    /// The maximum allowed deviation.
    pub tolerance: f64,
}

impl FitOptions {
    /// Creates options with its required fields populated.
    pub fn new(points: Vec<models::Vector2>, tolerance: f64) -> Self {
        Self { points, tolerance }
    }
}

impl From<(Vec<models::Vector2>, f64)> for FitOptions {
    fn from(value: (Vec<models::Vector2>, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            points: value0,
            tolerance: value1,
        }
    }
}

/// Configure generator context paths and metadata.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GeneratorContextOptions {
    /// The script base identifier.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub base_name: Option<String>,
    /// The filesystem context (`native` or `memory`; default `native`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub filesystem: Option<models::FilesystemContext>,
    /// The storyboard height in pixels (default `480`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub height: Option<f64>,
    /// The mapset root directory.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mapset_path: Option<String>,
    /// Whether the effect is marked multithreaded.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub multithreaded: Option<bool>,
    /// The script name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The project root directory.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub project_path: Option<String>,
    /// Optionally reseed the deterministic RNG.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub random_seed: Option<i32>,
    /// The storyboard folder name.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub storyboard_folder: Option<String>,
    /// The storyboard width in pixels (default `640`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub width: Option<f64>,
}

impl GeneratorContextOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// An FFT request against the runtime's loaded audio.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GetFftOptions {
    /// Sample time in milliseconds.
    pub time: f64,
    /// Number of frequency bins.
    pub magnitudes: i32,
    /// A normalization cut-off fraction in `0..=1`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cutoff: Option<f64>,
    /// The easing applied across the bins.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub easing: Option<models::Easing>,
    /// Number of raw FFT floating-point values (default 1024).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub floating_point_values: Option<i32>,
    /// A frequency cut-off in hertz (enables advanced spectrum sampling).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub frequency_cutoff: Option<f64>,
    /// Output length multiplier (source default 10 for advanced sampling).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub length_multiplier: Option<i32>,
    /// Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// Whether to duplicate each bin into separate channel values.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub split_channels: Option<bool>,
    /// Spectrum stretch factor (1.0 by default).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stretch: Option<f64>,
}

impl GetFftOptions {
    /// Creates options with its required fields populated.
    pub fn new(time: f64, magnitudes: i32) -> Self {
        Self {
            time,
            magnitudes,
            ..Self::default()
        }
    }
}

impl From<(f64, i32)> for GetFftOptions {
    fn from(value: (f64, i32)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            time: value0,
            magnitudes: value1,
            ..Self::default()
        }
    }
}

/// The anchor offset for an origin.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GetOriginVectorOptions {
    /// The sprite anchor origin.
    pub origin: models::OsbOrigin,
    /// The sprite width.
    pub width: f64,
    /// The sprite height.
    pub height: f64,
}

impl GetOriginVectorOptions {
    /// Creates options with its required fields populated.
    pub fn new(origin: models::OsbOrigin, width: f64, height: f64) -> Self {
        Self {
            origin,
            width,
            height,
        }
    }
}

impl From<(models::OsbOrigin, f64, f64)> for GetOriginVectorOptions {
    fn from(value: (models::OsbOrigin, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            origin: value0,
            width: value1,
            height: value2,
        }
    }
}

/// Record a depth index on a group.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupAddIndexOptions {
    /// The index to record.
    pub index: f64,
}

impl GroupAddIndexOptions {
    /// Creates options with its required fields populated.
    pub fn new(index: f64) -> Self {
        Self { index }
    }
}

impl From<f64> for GroupAddIndexOptions {
    fn from(value: f64) -> Self {
        Self { index: value }
    }
}

impl From<(f64,)> for GroupAddIndexOptions {
    fn from(value: (f64,)) -> Self {
        Self { index: value.0 }
    }
}

/// Check whether a group's sampled bounds intersect the screen.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupBoundsOptions {
    /// The group bitmap size in pixels.
    pub size: models::Vector2,
    /// The sample time in milliseconds.
    pub time: f64,
    /// A custom storyboard bounds rectangle (defaults to the widescreen area).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bounds: Option<models::Box2>,
    /// An additional origin offset in texture pixels.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin_offset: Option<models::Vector2>,
}

impl GroupBoundsOptions {
    /// Creates options with its required fields populated.
    pub fn new(size: models::Vector2, time: f64) -> Self {
        Self {
            size,
            time,
            ..Self::default()
        }
    }
}

impl From<(models::Vector2, f64)> for GroupBoundsOptions {
    fn from(value: (models::Vector2, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            size: value0,
            time: value1,
            ..Self::default()
        }
    }
}

/// Move a group to another osu! layer (`ChangePosition`).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupChangePositionOptions {
    /// The destination osu! layer.
    pub osb_layer: models::OsbLayer,
}

impl GroupChangePositionOptions {
    /// Creates options with its required fields populated.
    pub fn new(osb_layer: models::OsbLayer) -> Self {
        Self { osb_layer }
    }
}

impl From<models::OsbLayer> for GroupChangePositionOptions {
    fn from(value: models::OsbLayer) -> Self {
        Self { osb_layer: value }
    }
}

impl From<(models::OsbLayer,)> for GroupChangePositionOptions {
    fn from(value: (models::OsbLayer,)) -> Self {
        Self { osb_layer: value.0 }
    }
}

/// Clear commands of one kind on a group, optionally within a time range.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupClearCommandsOptions {
    /// The command kind to clear.
    pub kind: models::StoryboardCommandKind,
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub clean_cut: Option<bool>,
    /// The range start in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub from_time: Option<f64>,
    /// The range end in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub to_time: Option<f64>,
}

impl GroupClearCommandsOptions {
    /// Creates options with its required fields populated.
    pub fn new(kind: models::StoryboardCommandKind) -> Self {
        Self {
            kind,
            ..Self::default()
        }
    }
}

impl From<models::StoryboardCommandKind> for GroupClearCommandsOptions {
    fn from(value: models::StoryboardCommandKind) -> Self {
        Self {
            kind: value,
            ..Self::default()
        }
    }
}

impl From<(models::StoryboardCommandKind,)> for GroupClearCommandsOptions {
    fn from(value: (models::StoryboardCommandKind,)) -> Self {
        Self {
            kind: value.0,
            ..Self::default()
        }
    }
}

/// Clear all commands on a group, optionally within a time range.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupClearOptions {
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub clean_cut: Option<bool>,
    /// The range start in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub from_time: Option<f64>,
    /// The range end in milliseconds (unbounded when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub to_time: Option<f64>,
}

impl GroupClearOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Append a transform command to a group.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupCommandOptions {
    /// The command kind.
    pub kind: models::CommandRequestKind,
    /// The command start time in milliseconds.
    pub start_time: f64,
    /// The command end time in milliseconds.
    pub end_time: f64,
    /// The easing function.
    pub easing: models::Easing,
    /// The typed start value (scalar, point, color or parameter).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<models::CommandValue>,
    /// The typed end value (scalar, point, color or parameter).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<models::CommandValue>,
    /// The parameter kind for a `parameter` command.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parameter: Option<models::ParameterType>,
    /// An optional CSS-style cubic-bezier custom easing.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cubic_bezier: Option<models::CubicBezierEasing>,
}

impl GroupCommandOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        kind: models::CommandRequestKind,
        start_time: f64,
        end_time: f64,
        easing: models::Easing,
    ) -> Self {
        Self {
            kind,
            start_time,
            end_time,
            easing,
            ..Self::default()
        }
    }
}

impl From<(models::CommandRequestKind, f64, f64, models::Easing)> for GroupCommandOptions {
    fn from(value: (models::CommandRequestKind, f64, f64, models::Easing)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            kind: value0,
            start_time: value1,
            end_time: value2,
            easing: value3,
            ..Self::default()
        }
    }
}

/// Update a group's initial transform state.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupInitialStateOptions {
    /// The new initial additive flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub additive: Option<bool>,
    /// The new initial origin anchor offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub anchor: Option<models::Vector2>,
    /// The new initial color tint.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub color: Option<models::Color4>,
    /// The new initial horizontal-flip flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flip_h: Option<bool>,
    /// The new initial vertical-flip flag.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flip_v: Option<bool>,
    /// The new initial opacity in `0..=1`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub opacity: Option<f64>,
    /// The new initial position.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub position: Option<models::Vector2>,
    /// The new initial rotation in radians.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rotation: Option<f64>,
    /// The new initial scale.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub scale: Option<models::Vector2>,
}

impl GroupInitialStateOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Set a group's reverse-depth flag.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupReverseDepthOptions {
    /// Whether children are emitted in reverse order.
    pub value: bool,
}

impl GroupReverseDepthOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: bool) -> Self {
        Self { value }
    }
}

impl From<bool> for GroupReverseDepthOptions {
    fn from(value: bool) -> Self {
        Self { value }
    }
}

impl From<(bool,)> for GroupReverseDepthOptions {
    fn from(value: (bool,)) -> Self {
        Self { value: value.0 }
    }
}

/// Sample a group's transform at a time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct GroupTimeOptions {
    /// The sample time in milliseconds.
    pub time: f64,
}

impl GroupTimeOptions {
    /// Creates options with its required fields populated.
    pub fn new(time: f64) -> Self {
        Self { time }
    }
}

impl From<f64> for GroupTimeOptions {
    fn from(value: f64) -> Self {
        Self { time: value }
    }
}

impl From<(f64,)> for GroupTimeOptions {
    fn from(value: (f64,)) -> Self {
        Self { time: value.0 }
    }
}

/// A motion-graphics helper call: a helper `name` plus its input.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct HelperOptions {
    /// The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
    pub name: String,
    /// The helper's input (a keyframe channel, a command list, or its parameters).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub input: Option<serde_json::Value>,
}

impl HelperOptions {
    /// Creates options with its required fields populated.
    pub fn new(name: String) -> Self {
        Self {
            name,
            ..Self::default()
        }
    }
}

impl From<String> for HelperOptions {
    fn from(value: String) -> Self {
        Self {
            name: value,
            ..Self::default()
        }
    }
}

impl From<(String,)> for HelperOptions {
    fn from(value: (String,)) -> Self {
        Self {
            name: value.0,
            ..Self::default()
        }
    }
}

/// An image processing request: read `path`, apply `options`, write `output`.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ImageProcessOptions {
    /// The processing options.
    pub options: models::ImageOptions,
    /// The output file path (its extension selects the format).
    pub output: String,
    /// The input file path.
    pub path: String,
}

impl ImageProcessOptions {
    /// Creates options with its required fields populated.
    pub fn new(options: models::ImageOptions, output: String, path: String) -> Self {
        Self {
            options,
            output,
            path,
        }
    }
}

impl From<(models::ImageOptions, String, String)> for ImageProcessOptions {
    fn from(value: (models::ImageOptions, String, String)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            options: value0,
            output: value1,
            path: value2,
        }
    }
}

/// Whether a rotated sprite's bounding box intersects the widescreen storyboard area.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct InScreenBoundsOptions {
    /// The sprite centre position.
    pub position: models::Vector2,
    /// The sprite size.
    pub size: models::Vector2,
    /// The rotation in radians.
    pub rotation: f64,
    /// The anchor offset (from `GetOriginVector`).
    pub origin: models::Vector2,
}

impl InScreenBoundsOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        position: models::Vector2,
        size: models::Vector2,
        rotation: f64,
        origin: models::Vector2,
    ) -> Self {
        Self {
            position,
            size,
            rotation,
            origin,
        }
    }
}

impl From<(models::Vector2, models::Vector2, f64, models::Vector2)> for InScreenBoundsOptions {
    fn from(value: (models::Vector2, models::Vector2, f64, models::Vector2)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            position: value0,
            size: value1,
            rotation: value2,
            origin: value3,
        }
    }
}

/// A request to copy or rename a path.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct IoTransferOptions {
    /// The source path.
    pub from: String,
    /// The destination path.
    pub to: String,
}

impl IoTransferOptions {
    /// Creates options with its required fields populated.
    pub fn new(from: String, to: String) -> Self {
        Self { from, to }
    }
}

impl From<(String, String)> for IoTransferOptions {
    fn from(value: (String, String)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            from: value0,
            to: value1,
        }
    }
}

/// A request to write raw bytes to a file.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct IoWriteOptions {
    /// The bytes to write.
    pub content: Vec<i32>,
    /// The destination file path.
    pub path: String,
}

impl IoWriteOptions {
    /// Creates options with its required fields populated.
    pub fn new(content: Vec<i32>, path: String) -> Self {
        Self { content, path }
    }
}

impl From<(Vec<i32>, String)> for IoWriteOptions {
    fn from(value: (Vec<i32>, String)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            content: value0,
            path: value1,
        }
    }
}

/// A request to write UTF-8 text to a file.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct IoWriteTextOptions {
    /// The UTF-8 text to write.
    pub content: String,
    /// The destination file path.
    pub path: String,
}

impl IoWriteTextOptions {
    /// Creates options with its required fields populated.
    pub fn new(content: String, path: String) -> Self {
        Self { content, path }
    }
}

impl From<(String, String)> for IoWriteTextOptions {
    fn from(value: (String, String)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            content: value0,
            path: value1,
        }
    }
}

/// Snap keyframe times to a beat grid with optional offset and subdivision.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeAlignKeyframesOptions {
    /// The alignment beat duration.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub beat: Option<f64>,
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The alignment offset.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub offset: Option<f64>,
    /// The alignment subdivision.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub subdivision: Option<i32>,
}

impl KeyframeAlignKeyframesOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeEaseKeyframesOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The sample count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub samples: Option<i32>,
}

impl KeyframeEaseKeyframesOptions {
    /// Creates options with its required fields populated.
    pub fn new(easing: models::Easing) -> Self {
        Self {
            easing,
            ..Self::default()
        }
    }
}

impl From<models::Easing> for KeyframeEaseKeyframesOptions {
    fn from(value: models::Easing) -> Self {
        Self {
            easing: value,
            ..Self::default()
        }
    }
}

impl From<(models::Easing,)> for KeyframeEaseKeyframesOptions {
    fn from(value: (models::Easing,)) -> Self {
        Self {
            easing: value.0,
            ..Self::default()
        }
    }
}

/// Collapse a keyframe channel to a constant value using the chosen mode.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeFlattenOptions {
    /// The channel axis.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub axis: Option<models::ChannelAxis>,
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The flatten mode.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mode: Option<models::FlattenMode>,
    /// The constant value when `mode` is `value`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub value: Option<f64>,
}

impl KeyframeFlattenOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Repeat a keyframe channel several times, optionally ping-ponging copies.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeLoopKeyframesOptions {
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The repeat count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// The range end time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// Whether repeats ping-pong.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ping_pong: Option<bool>,
    /// The range start time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

impl KeyframeLoopKeyframesOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Blend a second keyframe channel into the first by the requested amount.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeMergeKeyframesOptions {
    /// The second keyframe channel.
    pub other: models::Channel2d,
    /// The merge amount.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amount: Option<f64>,
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
}

impl KeyframeMergeKeyframesOptions {
    /// Creates options with its required fields populated.
    pub fn new(other: models::Channel2d) -> Self {
        Self {
            other,
            ..Self::default()
        }
    }
}

impl From<models::Channel2d> for KeyframeMergeKeyframesOptions {
    fn from(value: models::Channel2d) -> Self {
        Self {
            other: value,
            ..Self::default()
        }
    }
}

impl From<(models::Channel2d,)> for KeyframeMergeKeyframesOptions {
    fn from(value: (models::Channel2d,)) -> Self {
        Self {
            other: value.0,
            ..Self::default()
        }
    }
}

/// Reflect keyframe values about a pivot value.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeMirrorOptions {
    /// The channel axis.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub axis: Option<models::ChannelAxis>,
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The mirror pivot value.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pivot: Option<f64>,
}

impl KeyframeMirrorOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Offset keyframe values by a scalar delta or a delta channel.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeOffsetKeyframesOptions {
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The offset delta.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub delta: Option<f64>,
    /// A delta channel for offsetting.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub delta_channel: Option<models::Channel2d>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
}

impl KeyframeOffsetKeyframesOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframePulseOptions {
    /// The pulse amplitude.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub amplitude: Option<f64>,
    /// The pulse base value.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub base: Option<f64>,
    /// The pulse duration.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub duration: Option<f64>,
    /// The pulse frequency.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub frequency: Option<f64>,
    /// The pulse phase.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub phase: Option<f64>,
    /// The sample step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub step: Option<f64>,
}

impl KeyframePulseOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Add seeded jitter to keyframe values within the requested range and step.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeRandomizeOptions {
    /// The channel axis.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub axis: Option<models::ChannelAxis>,
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The randomization maximum.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max: Option<f64>,
    /// The randomization minimum.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub min: Option<f64>,
    /// The deterministic randomization seed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub seed: Option<i32>,
    /// The sample step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub step: Option<f64>,
}

impl KeyframeRandomizeOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Repeat a keyframe channel several times across a time span.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeRepeatKeyframesOptions {
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The repeat count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// The range end time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// Whether repeats ping-pong.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ping_pong: Option<bool>,
    /// The range start time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

impl KeyframeRepeatKeyframesOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Resample a keyframe channel to a fixed time step or sample count.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeResampleKeyframesOptions {
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The sample count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The sample step.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub step: Option<f64>,
}

impl KeyframeResampleKeyframesOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Reverse keyframe timing within a time range while preserving values.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeReverseKeyframesOptions {
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The range end time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The range start time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

impl KeyframeReverseKeyframesOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Multiply keyframe values by a scaling factor.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeScaleKeyframesOptions {
    /// The scaling factor.
    pub factor: f64,
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
}

impl KeyframeScaleKeyframesOptions {
    /// Creates options with its required fields populated.
    pub fn new(factor: f64) -> Self {
        Self {
            factor,
            ..Self::default()
        }
    }
}

impl From<f64> for KeyframeScaleKeyframesOptions {
    fn from(value: f64) -> Self {
        Self {
            factor: value,
            ..Self::default()
        }
    }
}

impl From<(f64,)> for KeyframeScaleKeyframesOptions {
    fn from(value: (f64,)) -> Self {
        Self {
            factor: value.0,
            ..Self::default()
        }
    }
}

/// Generate seeded scattered 3D points around a center with a spread.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeScatterOptions {
    /// The point count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// The maximum corner.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub max: Option<models::Vector4>,
    /// The minimum corner.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub min: Option<models::Vector4>,
    /// The deterministic randomization seed.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub seed: Option<i32>,
    /// The scatter spread.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub spread: Option<f64>,
}

impl KeyframeScatterOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeSimplifyKeyframesOptions {
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The decimal precision.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub decimals: Option<i32>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The simplification tolerance.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tolerance: Option<f64>,
}

impl KeyframeSimplifyKeyframesOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Smooth keyframe values with a moving-average window.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeSmoothKeyframesOptions {
    /// The keyframe channel to transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub channel: Option<models::Channel2d>,
    /// A command list to transform through its keyframe channel.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub commands: Option<Vec<models::StoryboardCommand>>,
    /// The command kind for command-based transforms.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::StoryboardCommandKind>,
    /// The smoothing window size.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub window: Option<i32>,
}

impl KeyframeSmoothKeyframesOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Return the stagger offset for an element index and step.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct KeyframeStaggerOptions {
    /// The stagger index.
    pub index: i32,
    /// The stagger step.
    pub step: f64,
}

impl KeyframeStaggerOptions {
    /// Creates options with its required fields populated.
    pub fn new(index: i32, step: f64) -> Self {
        Self { index, step }
    }
}

impl From<(i32, f64)> for KeyframeStaggerOptions {
    fn from(value: (i32, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            index: value0,
            step: value1,
        }
    }
}

/// Resolve or create a layer by name or index.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct LayerHandleOptions {
    /// The layer name. When supplied without an index, the layer is created on first use.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub osb_layer: Option<models::OsbLayer>,
    /// The layer index to look up, optionally constrained by `osbLayer`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub index: Option<i32>,
}

impl LayerHandleOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

impl From<&str> for LayerHandleOptions {
    fn from(value: &str) -> Self {
        Self {
            name: Some(value.to_string()),
            ..Self::default()
        }
    }
}

impl From<String> for LayerHandleOptions {
    fn from(value: String) -> Self {
        Self {
            name: Some(value),
            ..Self::default()
        }
    }
}

impl From<&String> for LayerHandleOptions {
    fn from(value: &String) -> Self {
        Self {
            name: Some(value.clone()),
            ..Self::default()
        }
    }
}

impl From<usize> for LayerHandleOptions {
    fn from(value: usize) -> Self {
        Self {
            index: Some(value as i32),
            ..Self::default()
        }
    }
}

impl From<i32> for LayerHandleOptions {
    fn from(value: i32) -> Self {
        Self {
            index: Some(value),
            ..Self::default()
        }
    }
}

impl From<u32> for LayerHandleOptions {
    fn from(value: u32) -> Self {
        Self {
            index: Some(value as i32),
            ..Self::default()
        }
    }
}

impl From<i64> for LayerHandleOptions {
    fn from(value: i64) -> Self {
        Self {
            index: Some(value as i32),
            ..Self::default()
        }
    }
}

/// Create a 2D line node referencing a line texture with optional origin and bitmap size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Line2dCreateOptions {
    /// The line texture path.
    pub texture_path: String,
    /// The texture size used for scale conversion.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bitmap_size: Option<Vec<f64>>,
    /// The line anchor origin.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<models::OsbOrigin>,
    /// An optional line node name for generator lookups.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

impl Line2dCreateOptions {
    /// Creates options with its required fields populated.
    pub fn new(texture_path: String) -> Self {
        Self {
            texture_path,
            ..Self::default()
        }
    }
}

impl From<String> for Line2dCreateOptions {
    fn from(value: String) -> Self {
        Self {
            texture_path: value,
            ..Self::default()
        }
    }
}

impl From<(String,)> for Line2dCreateOptions {
    fn from(value: (String,)) -> Self {
        Self {
            texture_path: value.0,
            ..Self::default()
        }
    }
}

/// Create a 3D line node referencing a line texture with optional origin and bitmap size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Line3dCreateOptions {
    /// The line texture path.
    pub texture_path: String,
    /// The texture size used for scale conversion.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bitmap_size: Option<Vec<f64>>,
    /// An optional line node name for generator lookups.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The line anchor origin id (`0..8`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<i32>,
}

impl Line3dCreateOptions {
    /// Creates options with its required fields populated.
    pub fn new(texture_path: String) -> Self {
        Self {
            texture_path,
            ..Self::default()
        }
    }
}

impl From<String> for Line3dCreateOptions {
    fn from(value: String) -> Self {
        Self {
            texture_path: value,
            ..Self::default()
        }
    }
}

impl From<(String,)> for Line3dCreateOptions {
    fn from(value: (String,)) -> Self {
        Self {
            texture_path: value.0,
            ..Self::default()
        }
    }
}

/// A `Line3d.createEx` request (extended line with separate start/end thickness).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Line3dExCreateOptions {
    /// The body texture path.
    pub texture_path: String,
    /// The texture size used for scale conversion.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bitmap_size: Option<Vec<f64>>,
    /// Cap overlap distance.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cap_overlap: Option<f64>,
    /// Optional cap texture path.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cap_sprite: Option<String>,
    /// Minimum visible edge height.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub edge_overlap: Option<f64>,
    /// Optional edge texture path.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub edge_sprite: Option<String>,
    /// Whether the end cap is enabled.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub enable_end_cap: Option<bool>,
    /// Whether the start cap is enabled.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub enable_start_cap: Option<bool>,
    /// Initial end thickness multiplier.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end_thickness: Option<f64>,
    /// Whether caps rotate with the line direction.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub oriented_caps: Option<bool>,
    /// The line anchor origin id (`0..8`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<i32>,
    /// Initial start thickness multiplier.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start_thickness: Option<f64>,
}

impl Line3dExCreateOptions {
    /// Creates options with its required fields populated.
    pub fn new(texture_path: String) -> Self {
        Self {
            texture_path,
            ..Self::default()
        }
    }
}

impl From<String> for Line3dExCreateOptions {
    fn from(value: String) -> Self {
        Self {
            texture_path: value,
            ..Self::default()
        }
    }
}

impl From<(String,)> for Line3dExCreateOptions {
    fn from(value: (String,)) -> Self {
        Self {
            texture_path: value.0,
            ..Self::default()
        }
    }
}

/// A line-segment intersection request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct LineIntersectOptions {
    /// The first segment's start.
    pub a1: models::Vector2,
    /// The first segment's end.
    pub a2: models::Vector2,
    /// The second segment's start.
    pub b1: models::Vector2,
    /// The second segment's end.
    pub b2: models::Vector2,
}

impl LineIntersectOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        a1: models::Vector2,
        a2: models::Vector2,
        b1: models::Vector2,
        b2: models::Vector2,
    ) -> Self {
        Self { a1, a2, b1, b2 }
    }
}

impl
    From<(
        models::Vector2,
        models::Vector2,
        models::Vector2,
        models::Vector2,
    )> for LineIntersectOptions
{
    fn from(
        value: (
            models::Vector2,
            models::Vector2,
            models::Vector2,
            models::Vector2,
        ),
    ) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            a1: value0,
            a2: value1,
            b1: value2,
            b2: value3,
        }
    }
}

/// Detect a repeating loop period in a channel or sample sequence.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct LoopDetectOptions {
    /// Maximum candidate period.
    pub max_period: f64,
    /// Minimum candidate period.
    pub min_period: f64,
    /// The sampled signal.
    pub samples: Vec<models::LoopSample>,
    /// Maximum allowed mismatch.
    pub tolerance: f64,
}

impl LoopDetectOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        max_period: f64,
        min_period: f64,
        samples: Vec<models::LoopSample>,
        tolerance: f64,
    ) -> Self {
        Self {
            max_period,
            min_period,
            samples,
            tolerance,
        }
    }
}

impl From<(f64, f64, Vec<models::LoopSample>, f64)> for LoopDetectOptions {
    fn from(value: (f64, f64, Vec<models::LoopSample>, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            max_period: value0,
            min_period: value1,
            samples: value2,
            tolerance: value3,
        }
    }
}

/// Return the absolute value.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathAbsOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathAbsOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathAbsOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathAbsOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Return the arccosine in radians.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathAcosOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathAcosOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathAcosOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathAcosOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Return the arcsine in radians.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathAsinOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathAsinOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathAsinOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathAsinOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Return the four-quadrant arctangent of `y / x`.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathAtan2Options {
    /// The numerator (Y coordinate).
    pub y: f64,
    /// The denominator (X coordinate).
    pub x: f64,
}

impl MathAtan2Options {
    /// Creates options with its required fields populated.
    pub fn new(y: f64, x: f64) -> Self {
        Self { y, x }
    }
}

impl From<(f64, f64)> for MathAtan2Options {
    fn from(value: (f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            y: value0,
            x: value1,
        }
    }
}

/// Return the arctangent in radians.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathAtanOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathAtanOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathAtanOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathAtanOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Return the center point of a 2D bounding box.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathBoxCenterOptions {
    /// The input box.
    pub value: models::Box2,
}

impl MathBoxCenterOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Box2) -> Self {
        Self { value }
    }
}

impl From<models::Box2> for MathBoxCenterOptions {
    fn from(value: models::Box2) -> Self {
        Self { value }
    }
}

impl From<(models::Box2,)> for MathBoxCenterOptions {
    fn from(value: (models::Box2,)) -> Self {
        Self { value: value.0 }
    }
}

/// Return whether a point lies inside or on a 2D bounding box.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathBoxContainsOptions {
    /// The point to test.
    pub point: models::Vector2,
    /// The input box.
    pub value: models::Box2,
}

impl MathBoxContainsOptions {
    /// Creates options with its required fields populated.
    pub fn new(point: models::Vector2, value: models::Box2) -> Self {
        Self { point, value }
    }
}

impl From<(models::Vector2, models::Box2)> for MathBoxContainsOptions {
    fn from(value: (models::Vector2, models::Box2)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            point: value0,
            value: value1,
        }
    }
}

/// Build a 2D bounding box from its center and size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathBoxFromCenterSizeOptions {
    /// The box center.
    pub center: models::Vector2,
    /// The box width and height.
    pub size: models::Vector2,
}

impl MathBoxFromCenterSizeOptions {
    /// Creates options with its required fields populated.
    pub fn new(center: models::Vector2, size: models::Vector2) -> Self {
        Self { center, size }
    }
}

impl From<(models::Vector2, models::Vector2)> for MathBoxFromCenterSizeOptions {
    fn from(value: (models::Vector2, models::Vector2)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            center: value0,
            size: value1,
        }
    }
}

/// Return the width and height of a 2D bounding box as a vector.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathBoxSizeOptions {
    /// The input box.
    pub value: models::Box2,
}

impl MathBoxSizeOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Box2) -> Self {
        Self { value }
    }
}

impl From<models::Box2> for MathBoxSizeOptions {
    fn from(value: models::Box2) -> Self {
        Self { value }
    }
}

impl From<(models::Box2,)> for MathBoxSizeOptions {
    fn from(value: (models::Box2,)) -> Self {
        Self { value: value.0 }
    }
}

/// Round up to the nearest integer.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathCeilOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathCeilOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathCeilOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathCeilOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Clamp a value to the interval `0.0..=1.0`.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathClamp01Options {
    /// The value to clamp.
    pub value: f64,
}

impl MathClamp01Options {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathClamp01Options {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathClamp01Options {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Clamp a value to the inclusive range `min..=max`.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathClampOptions {
    /// The value to clamp.
    pub value: f64,
    /// The lower bound.
    pub min: f64,
    /// The upper bound.
    pub max: f64,
}

impl MathClampOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64, min: f64, max: f64) -> Self {
        Self { value, min, max }
    }
}

impl From<(f64, f64, f64)> for MathClampOptions {
    fn from(value: (f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            value: value0,
            min: value1,
            max: value2,
        }
    }
}

/// Build a color from hue/saturation/brightness/alpha components.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathColorFromHsbOptions {
    /// The hue in turns.
    pub hue: f64,
    /// The saturation.
    pub saturation: f64,
    /// The brightness.
    pub brightness: f64,
    /// The alpha.
    pub alpha: f64,
}

impl MathColorFromHsbOptions {
    /// Creates options with its required fields populated.
    pub fn new(hue: f64, saturation: f64, brightness: f64, alpha: f64) -> Self {
        Self {
            hue,
            saturation,
            brightness,
            alpha,
        }
    }
}

impl From<(f64, f64, f64, f64)> for MathColorFromHsbOptions {
    fn from(value: (f64, f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            hue: value0,
            saturation: value1,
            brightness: value2,
            alpha: value3,
        }
    }
}

/// Build a color from an HSL vector `[h, s, l, a]`.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathColorFromHslOptions {
    /// The hue/saturation/lightness/alpha vector.
    pub hsl: models::Vector4,
}

impl MathColorFromHslOptions {
    /// Creates options with its required fields populated.
    pub fn new(hsl: models::Vector4) -> Self {
        Self { hsl }
    }
}

impl From<models::Vector4> for MathColorFromHslOptions {
    fn from(value: models::Vector4) -> Self {
        Self { hsl: value }
    }
}

impl From<(models::Vector4,)> for MathColorFromHslOptions {
    fn from(value: (models::Vector4,)) -> Self {
        Self { hsl: value.0 }
    }
}

/// Linearly interpolate between two colors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathColorLerpOptions {
    /// The color at `t = 0`.
    pub a: models::Color4,
    /// The color at `t = 1`.
    pub b: models::Color4,
    /// The interpolation factor.
    pub t: f64,
}

impl MathColorLerpOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Color4, b: models::Color4, t: f64) -> Self {
        Self { a, b, t }
    }
}

impl From<(models::Color4, models::Color4, f64)> for MathColorLerpOptions {
    fn from(value: (models::Color4, models::Color4, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            a: value0,
            b: value1,
            t: value2,
        }
    }
}

/// Multiply a color RGB channels by a factor, preserving alpha.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathColorMultiplyRgbOptions {
    /// The input color.
    pub color: models::Color4,
    /// The RGB multiplier.
    pub factor: f64,
}

impl MathColorMultiplyRgbOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4, factor: f64) -> Self {
        Self { color, factor }
    }
}

impl From<(models::Color4, f64)> for MathColorMultiplyRgbOptions {
    fn from(value: (models::Color4, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            color: value0,
            factor: value1,
        }
    }
}

/// Return a named color from the OpenTK palette.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathColorNamedOptions {
    /// The palette color name.
    pub name: models::ColorName,
}

impl MathColorNamedOptions {
    /// Creates options with its required fields populated.
    pub fn new(name: models::ColorName) -> Self {
        Self { name }
    }
}

impl From<models::ColorName> for MathColorNamedOptions {
    fn from(value: models::ColorName) -> Self {
        Self { name: value }
    }
}

impl From<(models::ColorName,)> for MathColorNamedOptions {
    fn from(value: (models::ColorName,)) -> Self {
        Self { name: value.0 }
    }
}

/// Convert a color to its HSL vector `[h, s, l, a]`.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathColorToHslOptions {
    /// The input color.
    pub color: models::Color4,
}

impl MathColorToHslOptions {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4) -> Self {
        Self { color }
    }
}

impl From<models::Color4> for MathColorToHslOptions {
    fn from(value: models::Color4) -> Self {
        Self { color: value }
    }
}

impl From<(models::Color4,)> for MathColorToHslOptions {
    fn from(value: (models::Color4,)) -> Self {
        Self { color: value.0 }
    }
}

/// Convert a color to 8-bit RGBA channels.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathColorToRgba8Options {
    /// The input color.
    pub color: models::Color4,
}

impl MathColorToRgba8Options {
    /// Creates options with its required fields populated.
    pub fn new(color: models::Color4) -> Self {
        Self { color }
    }
}

impl From<models::Color4> for MathColorToRgba8Options {
    fn from(value: models::Color4) -> Self {
        Self { color: value }
    }
}

impl From<(models::Color4,)> for MathColorToRgba8Options {
    fn from(value: (models::Color4,)) -> Self {
        Self { color: value.0 }
    }
}

/// Return the cosine of an angle in radians.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathCosOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathCosOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathCosOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathCosOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Convert radians to degrees.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathDegreesOptions {
    /// The angle in radians.
    pub radians: f64,
}

impl MathDegreesOptions {
    /// Creates options with its required fields populated.
    pub fn new(radians: f64) -> Self {
        Self { radians }
    }
}

impl From<f64> for MathDegreesOptions {
    fn from(value: f64) -> Self {
        Self { radians: value }
    }
}

impl From<(f64,)> for MathDegreesOptions {
    fn from(value: (f64,)) -> Self {
        Self { radians: value.0 }
    }
}

/// Return `e` raised to the value.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathExpOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathExpOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathExpOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathExpOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Round down to the nearest integer.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathFloorOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathFloorOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathFloorOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathFloorOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Return the Euclidean distance from the origin to the point `(a, b)`.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathHypotOptions {
    /// The first leg.
    pub a: f64,
    /// The second leg.
    pub b: f64,
}

impl MathHypotOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: f64, b: f64) -> Self {
        Self { a, b }
    }
}

impl From<(f64, f64)> for MathHypotOptions {
    fn from(value: (f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Linearly interpolate between two scalars by `t`.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathLerpOptions {
    /// The value at `t = 0`.
    pub a: f64,
    /// The value at `t = 1`.
    pub b: f64,
    /// The interpolation factor.
    pub t: f64,
}

impl MathLerpOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: f64, b: f64, t: f64) -> Self {
        Self { a, b, t }
    }
}

impl From<(f64, f64, f64)> for MathLerpOptions {
    fn from(value: (f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            a: value0,
            b: value1,
            t: value2,
        }
    }
}

/// Return the base-10 logarithm.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathLog10Options {
    /// The scalar operand.
    pub value: f64,
}

impl MathLog10Options {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathLog10Options {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathLog10Options {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Return the base-2 logarithm.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathLog2Options {
    /// The scalar operand.
    pub value: f64,
}

impl MathLog2Options {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathLog2Options {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathLog2Options {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Return the natural logarithm.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathLogOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathLogOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathLogOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathLogOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Remap a value from one range to another.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMapRangeOptions {
    /// The value to remap.
    pub value: f64,
    /// The input range start.
    pub in_min: f64,
    /// The input range end.
    pub in_max: f64,
    /// The output value at `inMin`.
    pub out_min: f64,
    /// The output value at `inMax`.
    pub out_max: f64,
}

impl MathMapRangeOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64, in_min: f64, in_max: f64, out_min: f64, out_max: f64) -> Self {
        Self {
            value,
            in_min,
            in_max,
            out_min,
            out_max,
        }
    }
}

impl From<(f64, f64, f64, f64, f64)> for MathMapRangeOptions {
    fn from(value: (f64, f64, f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        let value4 = value.4;
        Self {
            value: value0,
            in_min: value1,
            in_max: value2,
            out_min: value3,
            out_max: value4,
        }
    }
}

/// Compute the determinant of a 4x4 matrix.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixDeterminantOptions {
    /// The input matrix.
    pub value: models::Matrix4,
}

impl MathMatrixDeterminantOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Matrix4) -> Self {
        Self { value }
    }
}

impl From<models::Matrix4> for MathMatrixDeterminantOptions {
    fn from(value: models::Matrix4) -> Self {
        Self { value }
    }
}

impl From<(models::Matrix4,)> for MathMatrixDeterminantOptions {
    fn from(value: (models::Matrix4,)) -> Self {
        Self { value: value.0 }
    }
}

/// Build a rotation matrix from intrinsic XYZ Euler angles (radians).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixFromEulerOptions {
    /// The X rotation in radians.
    pub x: f64,
    /// The Y rotation in radians.
    pub y: f64,
    /// The Z rotation in radians.
    pub z: f64,
}

impl MathMatrixFromEulerOptions {
    /// Creates options with its required fields populated.
    pub fn new(x: f64, y: f64, z: f64) -> Self {
        Self { x, y, z }
    }
}

impl From<(f64, f64, f64)> for MathMatrixFromEulerOptions {
    fn from(value: (f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            x: value0,
            y: value1,
            z: value2,
        }
    }
}

/// Convert a quaternion to a rotation matrix.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixFromQuaternionOptions {
    /// The quaternion to convert.
    pub quaternion: models::Quaternion,
}

impl MathMatrixFromQuaternionOptions {
    /// Creates options with its required fields populated.
    pub fn new(quaternion: models::Quaternion) -> Self {
        Self { quaternion }
    }
}

impl From<models::Quaternion> for MathMatrixFromQuaternionOptions {
    fn from(value: models::Quaternion) -> Self {
        Self { quaternion: value }
    }
}

impl From<(models::Quaternion,)> for MathMatrixFromQuaternionOptions {
    fn from(value: (models::Quaternion,)) -> Self {
        Self {
            quaternion: value.0,
        }
    }
}

/// Build a right-handed look-at view matrix.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixLookAtOptions {
    /// The eye position.
    pub eye: models::Vector3,
    /// The look-at target.
    pub target: models::Vector3,
    /// The up vector.
    pub up: models::Vector3,
}

impl MathMatrixLookAtOptions {
    /// Creates options with its required fields populated.
    pub fn new(eye: models::Vector3, target: models::Vector3, up: models::Vector3) -> Self {
        Self { eye, target, up }
    }
}

impl From<(models::Vector3, models::Vector3, models::Vector3)> for MathMatrixLookAtOptions {
    fn from(value: (models::Vector3, models::Vector3, models::Vector3)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            eye: value0,
            target: value1,
            up: value2,
        }
    }
}

/// Multiply two 4x4 matrices.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixMultiplyOptions {
    /// The left matrix.
    pub a: models::Matrix4,
    /// The right matrix.
    pub b: models::Matrix4,
}

impl MathMatrixMultiplyOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Matrix4, b: models::Matrix4) -> Self {
        Self { a, b }
    }
}

impl From<(models::Matrix4, models::Matrix4)> for MathMatrixMultiplyOptions {
    fn from(value: (models::Matrix4, models::Matrix4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Build a right-handed orthographic projection matrix.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixOrthographicOptions {
    /// The left clip plane.
    pub left: f64,
    /// The right clip plane.
    pub right: f64,
    /// The bottom clip plane.
    pub bottom: f64,
    /// The top clip plane.
    pub top: f64,
    /// The near clip distance.
    pub near: f64,
    /// The far clip distance.
    pub far: f64,
}

impl MathMatrixOrthographicOptions {
    /// Creates options with its required fields populated.
    pub fn new(left: f64, right: f64, bottom: f64, top: f64, near: f64, far: f64) -> Self {
        Self {
            left,
            right,
            bottom,
            top,
            near,
            far,
        }
    }
}

impl From<(f64, f64, f64, f64, f64, f64)> for MathMatrixOrthographicOptions {
    fn from(value: (f64, f64, f64, f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        let value4 = value.4;
        let value5 = value.5;
        Self {
            left: value0,
            right: value1,
            bottom: value2,
            top: value3,
            near: value4,
            far: value5,
        }
    }
}

/// Build a right-handed perspective projection matrix.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixPerspectiveOptions {
    /// The vertical field of view in radians.
    pub fov_y: f64,
    /// The aspect ratio (width / height).
    pub aspect: f64,
    /// The near clip distance.
    pub near: f64,
    /// The far clip distance.
    pub far: f64,
}

impl MathMatrixPerspectiveOptions {
    /// Creates options with its required fields populated.
    pub fn new(fov_y: f64, aspect: f64, near: f64, far: f64) -> Self {
        Self {
            fov_y,
            aspect,
            near,
            far,
        }
    }
}

impl From<(f64, f64, f64, f64)> for MathMatrixPerspectiveOptions {
    fn from(value: (f64, f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            fov_y: value0,
            aspect: value1,
            near: value2,
            far: value3,
        }
    }
}

/// Build a rotation matrix around the X axis (radians).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixRotationXOptions {
    /// The rotation angle in radians.
    pub angle: f64,
}

impl MathMatrixRotationXOptions {
    /// Creates options with its required fields populated.
    pub fn new(angle: f64) -> Self {
        Self { angle }
    }
}

impl From<f64> for MathMatrixRotationXOptions {
    fn from(value: f64) -> Self {
        Self { angle: value }
    }
}

impl From<(f64,)> for MathMatrixRotationXOptions {
    fn from(value: (f64,)) -> Self {
        Self { angle: value.0 }
    }
}

/// Build a rotation matrix around the Y axis (radians).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixRotationYOptions {
    /// The rotation angle in radians.
    pub angle: f64,
}

impl MathMatrixRotationYOptions {
    /// Creates options with its required fields populated.
    pub fn new(angle: f64) -> Self {
        Self { angle }
    }
}

impl From<f64> for MathMatrixRotationYOptions {
    fn from(value: f64) -> Self {
        Self { angle: value }
    }
}

impl From<(f64,)> for MathMatrixRotationYOptions {
    fn from(value: (f64,)) -> Self {
        Self { angle: value.0 }
    }
}

/// Build a rotation matrix around the Z axis (radians).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixRotationZOptions {
    /// The rotation angle in radians.
    pub angle: f64,
}

impl MathMatrixRotationZOptions {
    /// Creates options with its required fields populated.
    pub fn new(angle: f64) -> Self {
        Self { angle }
    }
}

impl From<f64> for MathMatrixRotationZOptions {
    fn from(value: f64) -> Self {
        Self { angle: value }
    }
}

impl From<(f64,)> for MathMatrixRotationZOptions {
    fn from(value: (f64,)) -> Self {
        Self { angle: value.0 }
    }
}

/// Build a scale matrix.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixScaleOptions {
    /// The per-axis scale.
    pub scale: models::Vector3,
}

impl MathMatrixScaleOptions {
    /// Creates options with its required fields populated.
    pub fn new(scale: models::Vector3) -> Self {
        Self { scale }
    }
}

impl From<models::Vector3> for MathMatrixScaleOptions {
    fn from(value: models::Vector3) -> Self {
        Self { scale: value }
    }
}

impl From<(models::Vector3,)> for MathMatrixScaleOptions {
    fn from(value: (models::Vector3,)) -> Self {
        Self { scale: value.0 }
    }
}

/// Project a 3D point through a 4x4 matrix.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixTransformPointOptions {
    /// The transform matrix.
    pub matrix: models::Matrix4,
    /// The point to transform.
    pub point: models::Vector3,
}

impl MathMatrixTransformPointOptions {
    /// Creates options with its required fields populated.
    pub fn new(matrix: models::Matrix4, point: models::Vector3) -> Self {
        Self { matrix, point }
    }
}

impl From<(models::Matrix4, models::Vector3)> for MathMatrixTransformPointOptions {
    fn from(value: (models::Matrix4, models::Vector3)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            matrix: value0,
            point: value1,
        }
    }
}

/// Transform a 4D vector by a 4x4 matrix.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixTransformVectorOptions {
    /// The transform matrix.
    pub matrix: models::Matrix4,
    /// The vector to transform.
    pub vector: models::Vector4,
}

impl MathMatrixTransformVectorOptions {
    /// Creates options with its required fields populated.
    pub fn new(matrix: models::Matrix4, vector: models::Vector4) -> Self {
        Self { matrix, vector }
    }
}

impl From<(models::Matrix4, models::Vector4)> for MathMatrixTransformVectorOptions {
    fn from(value: (models::Matrix4, models::Vector4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            matrix: value0,
            vector: value1,
        }
    }
}

/// Build a translation matrix.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixTranslationOptions {
    /// The translation vector.
    pub translation: models::Vector3,
}

impl MathMatrixTranslationOptions {
    /// Creates options with its required fields populated.
    pub fn new(translation: models::Vector3) -> Self {
        Self { translation }
    }
}

impl From<models::Vector3> for MathMatrixTranslationOptions {
    fn from(value: models::Vector3) -> Self {
        Self { translation: value }
    }
}

impl From<(models::Vector3,)> for MathMatrixTranslationOptions {
    fn from(value: (models::Vector3,)) -> Self {
        Self {
            translation: value.0,
        }
    }
}

/// Transpose a 4x4 matrix.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMatrixTransposeOptions {
    /// The matrix to transpose.
    pub value: models::Matrix4,
}

impl MathMatrixTransposeOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Matrix4) -> Self {
        Self { value }
    }
}

impl From<models::Matrix4> for MathMatrixTransposeOptions {
    fn from(value: models::Matrix4) -> Self {
        Self { value }
    }
}

impl From<(models::Matrix4,)> for MathMatrixTransposeOptions {
    fn from(value: (models::Matrix4,)) -> Self {
        Self { value: value.0 }
    }
}

/// Return the larger of two scalars.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMaxOptions {
    /// The first scalar operand.
    pub a: f64,
    /// The second scalar operand.
    pub b: f64,
}

impl MathMaxOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: f64, b: f64) -> Self {
        Self { a, b }
    }
}

impl From<(f64, f64)> for MathMaxOptions {
    fn from(value: (f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Return the smaller of two scalars.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathMinOptions {
    /// The first scalar operand.
    pub a: f64,
    /// The second scalar operand.
    pub b: f64,
}

impl MathMinOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: f64, b: f64) -> Self {
        Self { a, b }
    }
}

impl From<(f64, f64)> for MathMinOptions {
    fn from(value: (f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Raise `a` to the power `b`.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathPowOptions {
    /// The base.
    pub a: f64,
    /// The exponent.
    pub b: f64,
}

impl MathPowOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: f64, b: f64) -> Self {
        Self { a, b }
    }
}

impl From<(f64, f64)> for MathPowOptions {
    fn from(value: (f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Return the conjugate of a quaternion.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionConjugateOptions {
    /// The input quaternion.
    pub quaternion: models::Quaternion,
}

impl MathQuaternionConjugateOptions {
    /// Creates options with its required fields populated.
    pub fn new(quaternion: models::Quaternion) -> Self {
        Self { quaternion }
    }
}

impl From<models::Quaternion> for MathQuaternionConjugateOptions {
    fn from(value: models::Quaternion) -> Self {
        Self { quaternion: value }
    }
}

impl From<(models::Quaternion,)> for MathQuaternionConjugateOptions {
    fn from(value: (models::Quaternion,)) -> Self {
        Self {
            quaternion: value.0,
        }
    }
}

/// Compute the dot product of two quaternions.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionDotOptions {
    /// The first quaternion.
    pub a: models::Quaternion,
    /// The second quaternion.
    pub b: models::Quaternion,
}

impl MathQuaternionDotOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Quaternion, b: models::Quaternion) -> Self {
        Self { a, b }
    }
}

impl From<(models::Quaternion, models::Quaternion)> for MathQuaternionDotOptions {
    fn from(value: (models::Quaternion, models::Quaternion)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Build a quaternion from an axis and an angle (radians).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionFromAxisAngleOptions {
    /// The rotation axis.
    pub axis: models::Vector3,
    /// The rotation angle in radians.
    pub angle: f64,
}

impl MathQuaternionFromAxisAngleOptions {
    /// Creates options with its required fields populated.
    pub fn new(axis: models::Vector3, angle: f64) -> Self {
        Self { axis, angle }
    }
}

impl From<(models::Vector3, f64)> for MathQuaternionFromAxisAngleOptions {
    fn from(value: (models::Vector3, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            axis: value0,
            angle: value1,
        }
    }
}

/// Build a quaternion from intrinsic XYZ Euler angles (radians).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionFromEulerOptions {
    /// The X rotation in radians.
    pub x: f64,
    /// The Y rotation in radians.
    pub y: f64,
    /// The Z rotation in radians.
    pub z: f64,
}

impl MathQuaternionFromEulerOptions {
    /// Creates options with its required fields populated.
    pub fn new(x: f64, y: f64, z: f64) -> Self {
        Self { x, y, z }
    }
}

impl From<(f64, f64, f64)> for MathQuaternionFromEulerOptions {
    fn from(value: (f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            x: value0,
            y: value1,
            z: value2,
        }
    }
}

/// Return the length of a quaternion.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionLengthOptions {
    /// The input quaternion.
    pub quaternion: models::Quaternion,
}

impl MathQuaternionLengthOptions {
    /// Creates options with its required fields populated.
    pub fn new(quaternion: models::Quaternion) -> Self {
        Self { quaternion }
    }
}

impl From<models::Quaternion> for MathQuaternionLengthOptions {
    fn from(value: models::Quaternion) -> Self {
        Self { quaternion: value }
    }
}

impl From<(models::Quaternion,)> for MathQuaternionLengthOptions {
    fn from(value: (models::Quaternion,)) -> Self {
        Self {
            quaternion: value.0,
        }
    }
}

/// Multiply two quaternions.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionMultiplyOptions {
    /// The left quaternion.
    pub a: models::Quaternion,
    /// The right quaternion.
    pub b: models::Quaternion,
}

impl MathQuaternionMultiplyOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Quaternion, b: models::Quaternion) -> Self {
        Self { a, b }
    }
}

impl From<(models::Quaternion, models::Quaternion)> for MathQuaternionMultiplyOptions {
    fn from(value: (models::Quaternion, models::Quaternion)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Normalize a quaternion to unit length.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionNormalizeOptions {
    /// The quaternion to normalize.
    pub quaternion: models::Quaternion,
}

impl MathQuaternionNormalizeOptions {
    /// Creates options with its required fields populated.
    pub fn new(quaternion: models::Quaternion) -> Self {
        Self { quaternion }
    }
}

impl From<models::Quaternion> for MathQuaternionNormalizeOptions {
    fn from(value: models::Quaternion) -> Self {
        Self { quaternion: value }
    }
}

impl From<(models::Quaternion,)> for MathQuaternionNormalizeOptions {
    fn from(value: (models::Quaternion,)) -> Self {
        Self {
            quaternion: value.0,
        }
    }
}

/// Rotate a 3D vector by a quaternion.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionRotateVectorOptions {
    /// The rotation quaternion.
    pub quaternion: models::Quaternion,
    /// The vector to rotate.
    pub vector: models::Vector3,
}

impl MathQuaternionRotateVectorOptions {
    /// Creates options with its required fields populated.
    pub fn new(quaternion: models::Quaternion, vector: models::Vector3) -> Self {
        Self { quaternion, vector }
    }
}

impl From<(models::Quaternion, models::Vector3)> for MathQuaternionRotateVectorOptions {
    fn from(value: (models::Quaternion, models::Vector3)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            quaternion: value0,
            vector: value1,
        }
    }
}

/// Spherically interpolate between two quaternions.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionSlerpOptions {
    /// The quaternion at `t = 0`.
    pub a: models::Quaternion,
    /// The quaternion at `t = 1`.
    pub b: models::Quaternion,
    /// The interpolation factor.
    pub t: f64,
}

impl MathQuaternionSlerpOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Quaternion, b: models::Quaternion, t: f64) -> Self {
        Self { a, b, t }
    }
}

impl From<(models::Quaternion, models::Quaternion, f64)> for MathQuaternionSlerpOptions {
    fn from(value: (models::Quaternion, models::Quaternion, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            a: value0,
            b: value1,
            t: value2,
        }
    }
}

/// Convert a quaternion to a rotation matrix.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathQuaternionToMatrixOptions {
    /// The quaternion to convert.
    pub quaternion: models::Quaternion,
}

impl MathQuaternionToMatrixOptions {
    /// Creates options with its required fields populated.
    pub fn new(quaternion: models::Quaternion) -> Self {
        Self { quaternion }
    }
}

impl From<models::Quaternion> for MathQuaternionToMatrixOptions {
    fn from(value: models::Quaternion) -> Self {
        Self { quaternion: value }
    }
}

impl From<(models::Quaternion,)> for MathQuaternionToMatrixOptions {
    fn from(value: (models::Quaternion,)) -> Self {
        Self {
            quaternion: value.0,
        }
    }
}

/// Convert degrees to radians.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathRadiansOptions {
    /// The angle in degrees.
    pub degrees: f64,
}

impl MathRadiansOptions {
    /// Creates options with its required fields populated.
    pub fn new(degrees: f64) -> Self {
        Self { degrees }
    }
}

impl From<f64> for MathRadiansOptions {
    fn from(value: f64) -> Self {
        Self { degrees: value }
    }
}

impl From<(f64,)> for MathRadiansOptions {
    fn from(value: (f64,)) -> Self {
        Self { degrees: value.0 }
    }
}

/// Round to the nearest integer.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathRoundOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathRoundOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathRoundOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathRoundOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Round a value to the requested number of decimal digits.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathRoundToOptions {
    /// The value to round.
    pub value: f64,
    /// The number of decimal places.
    pub digits: i32,
}

impl MathRoundToOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64, digits: i32) -> Self {
        Self { value, digits }
    }
}

impl From<(f64, i32)> for MathRoundToOptions {
    fn from(value: (f64, i32)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            value: value0,
            digits: value1,
        }
    }
}

/// Return the sign of a value (`-1`, `0` or `1`).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathSignOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathSignOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathSignOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathSignOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Return the sine of an angle in radians.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathSinOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathSinOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathSinOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathSinOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Evaluate a smooth Hermite interpolation between two edges.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathSmoothstepOptions {
    /// The lower edge.
    pub edge0: f64,
    /// The upper edge.
    pub edge1: f64,
    /// The sample point.
    pub x: f64,
}

impl MathSmoothstepOptions {
    /// Creates options with its required fields populated.
    pub fn new(edge0: f64, edge1: f64, x: f64) -> Self {
        Self { edge0, edge1, x }
    }
}

impl From<(f64, f64, f64)> for MathSmoothstepOptions {
    fn from(value: (f64, f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            edge0: value0,
            edge1: value1,
            x: value2,
        }
    }
}

/// Return the square root.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathSqrtOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathSqrtOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathSqrtOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathSqrtOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Return the tangent of an angle in radians.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathTanOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathTanOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathTanOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathTanOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Truncate toward zero.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathTruncOptions {
    /// The scalar operand.
    pub value: f64,
}

impl MathTruncOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: f64) -> Self {
        Self { value }
    }
}

impl From<f64> for MathTruncOptions {
    fn from(value: f64) -> Self {
        Self { value }
    }
}

impl From<(f64,)> for MathTruncOptions {
    fn from(value: (f64,)) -> Self {
        Self { value: value.0 }
    }
}

/// Add two 2D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2AddOptions {
    /// The first 2D vector.
    pub a: models::Vector2,
    /// The second 2D vector.
    pub b: models::Vector2,
}

impl MathVec2AddOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector2, b: models::Vector2) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector2, models::Vector2)> for MathVec2AddOptions {
    fn from(value: (models::Vector2, models::Vector2)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Return the distance between two 2D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2DistanceOptions {
    /// The first 2D vector.
    pub a: models::Vector2,
    /// The second 2D vector.
    pub b: models::Vector2,
}

impl MathVec2DistanceOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector2, b: models::Vector2) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector2, models::Vector2)> for MathVec2DistanceOptions {
    fn from(value: (models::Vector2, models::Vector2)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Compute the dot product of two 2D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2DotOptions {
    /// The first 2D vector.
    pub a: models::Vector2,
    /// The second 2D vector.
    pub b: models::Vector2,
}

impl MathVec2DotOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector2, b: models::Vector2) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector2, models::Vector2)> for MathVec2DotOptions {
    fn from(value: (models::Vector2, models::Vector2)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Return the length of a 2D vector.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2LengthOptions {
    /// The input vector.
    pub value: models::Vector2,
}

impl MathVec2LengthOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector2) -> Self {
        Self { value }
    }
}

impl From<models::Vector2> for MathVec2LengthOptions {
    fn from(value: models::Vector2) -> Self {
        Self { value }
    }
}

impl From<(models::Vector2,)> for MathVec2LengthOptions {
    fn from(value: (models::Vector2,)) -> Self {
        Self { value: value.0 }
    }
}

/// Return the squared length of a 2D vector.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2LengthSquaredOptions {
    /// The input vector.
    pub value: models::Vector2,
}

impl MathVec2LengthSquaredOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector2) -> Self {
        Self { value }
    }
}

impl From<models::Vector2> for MathVec2LengthSquaredOptions {
    fn from(value: models::Vector2) -> Self {
        Self { value }
    }
}

impl From<(models::Vector2,)> for MathVec2LengthSquaredOptions {
    fn from(value: (models::Vector2,)) -> Self {
        Self { value: value.0 }
    }
}

/// Linearly interpolate between two 2D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2LerpOptions {
    /// The vector at `t = 0`.
    pub a: models::Vector2,
    /// The vector at `t = 1`.
    pub b: models::Vector2,
    /// The interpolation factor.
    pub t: f64,
}

impl MathVec2LerpOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector2, b: models::Vector2, t: f64) -> Self {
        Self { a, b, t }
    }
}

impl From<(models::Vector2, models::Vector2, f64)> for MathVec2LerpOptions {
    fn from(value: (models::Vector2, models::Vector2, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            a: value0,
            b: value1,
            t: value2,
        }
    }
}

/// Return the component-wise maximum of two 2D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2MaxOptions {
    /// The first 2D vector.
    pub a: models::Vector2,
    /// The second 2D vector.
    pub b: models::Vector2,
}

impl MathVec2MaxOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector2, b: models::Vector2) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector2, models::Vector2)> for MathVec2MaxOptions {
    fn from(value: (models::Vector2, models::Vector2)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Return the component-wise minimum of two 2D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2MinOptions {
    /// The first 2D vector.
    pub a: models::Vector2,
    /// The second 2D vector.
    pub b: models::Vector2,
}

impl MathVec2MinOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector2, b: models::Vector2) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector2, models::Vector2)> for MathVec2MinOptions {
    fn from(value: (models::Vector2, models::Vector2)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Multiply two 2D vectors component-wise.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2MultiplyOptions {
    /// The first 2D vector.
    pub a: models::Vector2,
    /// The second 2D vector.
    pub b: models::Vector2,
}

impl MathVec2MultiplyOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector2, b: models::Vector2) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector2, models::Vector2)> for MathVec2MultiplyOptions {
    fn from(value: (models::Vector2, models::Vector2)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Negate a 2D vector.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2NegateOptions {
    /// The vector to negate.
    pub value: models::Vector2,
}

impl MathVec2NegateOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector2) -> Self {
        Self { value }
    }
}

impl From<models::Vector2> for MathVec2NegateOptions {
    fn from(value: models::Vector2) -> Self {
        Self { value }
    }
}

impl From<(models::Vector2,)> for MathVec2NegateOptions {
    fn from(value: (models::Vector2,)) -> Self {
        Self { value: value.0 }
    }
}

/// Normalize a 2D vector to unit length.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2NormalizeOptions {
    /// The vector to normalize.
    pub value: models::Vector2,
}

impl MathVec2NormalizeOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector2) -> Self {
        Self { value }
    }
}

impl From<models::Vector2> for MathVec2NormalizeOptions {
    fn from(value: models::Vector2) -> Self {
        Self { value }
    }
}

impl From<(models::Vector2,)> for MathVec2NormalizeOptions {
    fn from(value: (models::Vector2,)) -> Self {
        Self { value: value.0 }
    }
}

/// Return a 2D vector rotated 90 degrees counter-clockwise.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2PerpendicularOptions {
    /// The input vector.
    pub value: models::Vector2,
}

impl MathVec2PerpendicularOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector2) -> Self {
        Self { value }
    }
}

impl From<models::Vector2> for MathVec2PerpendicularOptions {
    fn from(value: models::Vector2) -> Self {
        Self { value }
    }
}

impl From<(models::Vector2,)> for MathVec2PerpendicularOptions {
    fn from(value: (models::Vector2,)) -> Self {
        Self { value: value.0 }
    }
}

/// Reflect a 2D vector about a normal.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2ReflectOptions {
    /// The vector to reflect.
    pub vector: models::Vector2,
    /// The reflection normal.
    pub normal: models::Vector2,
}

impl MathVec2ReflectOptions {
    /// Creates options with its required fields populated.
    pub fn new(vector: models::Vector2, normal: models::Vector2) -> Self {
        Self { vector, normal }
    }
}

impl From<(models::Vector2, models::Vector2)> for MathVec2ReflectOptions {
    fn from(value: (models::Vector2, models::Vector2)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            vector: value0,
            normal: value1,
        }
    }
}

/// Scale a 2D vector by a scalar.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2ScaleOptions {
    /// The vector to scale.
    pub value: models::Vector2,
    /// The scale factor.
    pub factor: f64,
}

impl MathVec2ScaleOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector2, factor: f64) -> Self {
        Self { value, factor }
    }
}

impl From<(models::Vector2, f64)> for MathVec2ScaleOptions {
    fn from(value: (models::Vector2, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            value: value0,
            factor: value1,
        }
    }
}

/// Subtract two 2D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec2SubtractOptions {
    /// The first 2D vector.
    pub a: models::Vector2,
    /// The second 2D vector.
    pub b: models::Vector2,
}

impl MathVec2SubtractOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector2, b: models::Vector2) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector2, models::Vector2)> for MathVec2SubtractOptions {
    fn from(value: (models::Vector2, models::Vector2)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Add two 3D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3AddOptions {
    /// The first 3D vector.
    pub a: models::Vector3,
    /// The second 3D vector.
    pub b: models::Vector3,
}

impl MathVec3AddOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector3, b: models::Vector3) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector3, models::Vector3)> for MathVec3AddOptions {
    fn from(value: (models::Vector3, models::Vector3)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Compute the cross product of two 3D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3CrossOptions {
    /// The first 3D vector.
    pub a: models::Vector3,
    /// The second 3D vector.
    pub b: models::Vector3,
}

impl MathVec3CrossOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector3, b: models::Vector3) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector3, models::Vector3)> for MathVec3CrossOptions {
    fn from(value: (models::Vector3, models::Vector3)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Compute the dot product of two 3D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3DotOptions {
    /// The first 3D vector.
    pub a: models::Vector3,
    /// The second 3D vector.
    pub b: models::Vector3,
}

impl MathVec3DotOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector3, b: models::Vector3) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector3, models::Vector3)> for MathVec3DotOptions {
    fn from(value: (models::Vector3, models::Vector3)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Return the length of a 3D vector.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3LengthOptions {
    /// The input vector.
    pub value: models::Vector3,
}

impl MathVec3LengthOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector3) -> Self {
        Self { value }
    }
}

impl From<models::Vector3> for MathVec3LengthOptions {
    fn from(value: models::Vector3) -> Self {
        Self { value }
    }
}

impl From<(models::Vector3,)> for MathVec3LengthOptions {
    fn from(value: (models::Vector3,)) -> Self {
        Self { value: value.0 }
    }
}

/// Linearly interpolate between two 3D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3LerpOptions {
    /// The vector at `t = 0`.
    pub a: models::Vector3,
    /// The vector at `t = 1`.
    pub b: models::Vector3,
    /// The interpolation factor.
    pub t: f64,
}

impl MathVec3LerpOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector3, b: models::Vector3, t: f64) -> Self {
        Self { a, b, t }
    }
}

impl From<(models::Vector3, models::Vector3, f64)> for MathVec3LerpOptions {
    fn from(value: (models::Vector3, models::Vector3, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            a: value0,
            b: value1,
            t: value2,
        }
    }
}

/// Multiply two 3D vectors component-wise.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3MultiplyOptions {
    /// The first 3D vector.
    pub a: models::Vector3,
    /// The second 3D vector.
    pub b: models::Vector3,
}

impl MathVec3MultiplyOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector3, b: models::Vector3) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector3, models::Vector3)> for MathVec3MultiplyOptions {
    fn from(value: (models::Vector3, models::Vector3)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Negate a 3D vector.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3NegateOptions {
    /// The vector to negate.
    pub value: models::Vector3,
}

impl MathVec3NegateOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector3) -> Self {
        Self { value }
    }
}

impl From<models::Vector3> for MathVec3NegateOptions {
    fn from(value: models::Vector3) -> Self {
        Self { value }
    }
}

impl From<(models::Vector3,)> for MathVec3NegateOptions {
    fn from(value: (models::Vector3,)) -> Self {
        Self { value: value.0 }
    }
}

/// Normalize a 3D vector to unit length.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3NormalizeOptions {
    /// The vector to normalize.
    pub value: models::Vector3,
}

impl MathVec3NormalizeOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector3) -> Self {
        Self { value }
    }
}

impl From<models::Vector3> for MathVec3NormalizeOptions {
    fn from(value: models::Vector3) -> Self {
        Self { value }
    }
}

impl From<(models::Vector3,)> for MathVec3NormalizeOptions {
    fn from(value: (models::Vector3,)) -> Self {
        Self { value: value.0 }
    }
}

/// Scale a 3D vector by a scalar.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3ScaleOptions {
    /// The vector to scale.
    pub value: models::Vector3,
    /// The scale factor.
    pub factor: f64,
}

impl MathVec3ScaleOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector3, factor: f64) -> Self {
        Self { value, factor }
    }
}

impl From<(models::Vector3, f64)> for MathVec3ScaleOptions {
    fn from(value: (models::Vector3, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            value: value0,
            factor: value1,
        }
    }
}

/// Subtract two 3D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3SubtractOptions {
    /// The first 3D vector.
    pub a: models::Vector3,
    /// The second 3D vector.
    pub b: models::Vector3,
}

impl MathVec3SubtractOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector3, b: models::Vector3) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector3, models::Vector3)> for MathVec3SubtractOptions {
    fn from(value: (models::Vector3, models::Vector3)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Return the XY components of a 3D vector.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec3XyOptions {
    /// The input vector.
    pub value: models::Vector3,
}

impl MathVec3XyOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector3) -> Self {
        Self { value }
    }
}

impl From<models::Vector3> for MathVec3XyOptions {
    fn from(value: models::Vector3) -> Self {
        Self { value }
    }
}

impl From<(models::Vector3,)> for MathVec3XyOptions {
    fn from(value: (models::Vector3,)) -> Self {
        Self { value: value.0 }
    }
}

/// Add two 4D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec4AddOptions {
    /// The first 4D vector.
    pub a: models::Vector4,
    /// The second 4D vector.
    pub b: models::Vector4,
}

impl MathVec4AddOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector4, b: models::Vector4) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector4, models::Vector4)> for MathVec4AddOptions {
    fn from(value: (models::Vector4, models::Vector4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Compute the dot product of two 4D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec4DotOptions {
    /// The first 4D vector.
    pub a: models::Vector4,
    /// The second 4D vector.
    pub b: models::Vector4,
}

impl MathVec4DotOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector4, b: models::Vector4) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector4, models::Vector4)> for MathVec4DotOptions {
    fn from(value: (models::Vector4, models::Vector4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Return the length of a 4D vector.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec4LengthOptions {
    /// The input vector.
    pub value: models::Vector4,
}

impl MathVec4LengthOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector4) -> Self {
        Self { value }
    }
}

impl From<models::Vector4> for MathVec4LengthOptions {
    fn from(value: models::Vector4) -> Self {
        Self { value }
    }
}

impl From<(models::Vector4,)> for MathVec4LengthOptions {
    fn from(value: (models::Vector4,)) -> Self {
        Self { value: value.0 }
    }
}

/// Normalize a 4D vector to unit length.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec4NormalizeOptions {
    /// The vector to normalize.
    pub value: models::Vector4,
}

impl MathVec4NormalizeOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector4) -> Self {
        Self { value }
    }
}

impl From<models::Vector4> for MathVec4NormalizeOptions {
    fn from(value: models::Vector4) -> Self {
        Self { value }
    }
}

impl From<(models::Vector4,)> for MathVec4NormalizeOptions {
    fn from(value: (models::Vector4,)) -> Self {
        Self { value: value.0 }
    }
}

/// Scale a 4D vector by a scalar.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec4ScaleOptions {
    /// The vector to scale.
    pub value: models::Vector4,
    /// The scale factor.
    pub factor: f64,
}

impl MathVec4ScaleOptions {
    /// Creates options with its required fields populated.
    pub fn new(value: models::Vector4, factor: f64) -> Self {
        Self { value, factor }
    }
}

impl From<(models::Vector4, f64)> for MathVec4ScaleOptions {
    fn from(value: (models::Vector4, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            value: value0,
            factor: value1,
        }
    }
}

/// Subtract two 4D vectors.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct MathVec4SubtractOptions {
    /// The first 4D vector.
    pub a: models::Vector4,
    /// The second 4D vector.
    pub b: models::Vector4,
}

impl MathVec4SubtractOptions {
    /// Creates options with its required fields populated.
    pub fn new(a: models::Vector4, b: models::Vector4) -> Self {
        Self { a, b }
    }
}

impl From<(models::Vector4, models::Vector4)> for MathVec4SubtractOptions {
    fn from(value: (models::Vector4, models::Vector4)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            a: value0,
            b: value1,
        }
    }
}

/// Create a 2D mesh node with optional texture, origin and bitmap size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Mesh2dCreateOptions {
    /// The texture size used for scale conversion.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bitmap_size: Option<Vec<f64>>,
    /// A label for debugging.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The texture anchor origin.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<models::OsbOrigin>,
    /// The default texture path.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub texture_path: Option<String>,
}

impl Mesh2dCreateOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Create a 3D mesh node with optional name, texture, origin and bitmap size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Mesh3dCreateOptions {
    /// A label for debugging.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

impl Mesh3dCreateOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Append a child node, sprite or sprite group to a 2D group node and return the updated node.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Node2dAddChildOptions {
    /// The child node, storyboard sprite or storyboard layer/group to append.
    pub child: models::Node2dChild,
    /// The node to update.
    pub node: models::Node2d,
}

impl Node2dAddChildOptions {
    /// Creates options with its required fields populated.
    pub fn new(child: models::Node2dChild, node: models::Node2d) -> Self {
        Self { child, node }
    }
}

impl From<(models::Node2dChild, models::Node2d)> for Node2dAddChildOptions {
    fn from(value: (models::Node2dChild, models::Node2d)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            child: value0,
            node: value1,
        }
    }
}

/// Append several child nodes, sprites and sprite groups to a 2D group node and return the updated node.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Node2dAddChildrenOptions {
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    pub children: Vec<models::Node2dChild>,
    /// The node to update.
    pub node: models::Node2d,
}

impl Node2dAddChildrenOptions {
    /// Creates options with its required fields populated.
    pub fn new(children: Vec<models::Node2dChild>, node: models::Node2d) -> Self {
        Self { children, node }
    }
}

impl From<(Vec<models::Node2dChild>, models::Node2d)> for Node2dAddChildrenOptions {
    fn from(value: (Vec<models::Node2dChild>, models::Node2d)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            children: value0,
            node: value1,
        }
    }
}

/// Create an empty 2D group node with an optional name and layer.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Node2dCreateOptions {
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<models::OsbLayer>,
    /// A label for debugging.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

impl Node2dCreateOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Return the 2D node subtree's keyframed time span.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Node2dTimeRangeOptions {
    /// The node to inspect.
    pub node: models::Node2d,
}

impl Node2dTimeRangeOptions {
    /// Creates options with its required fields populated.
    pub fn new(node: models::Node2d) -> Self {
        Self { node }
    }
}

impl From<models::Node2d> for Node2dTimeRangeOptions {
    fn from(value: models::Node2d) -> Self {
        Self { node: value }
    }
}

impl From<(models::Node2d,)> for Node2dTimeRangeOptions {
    fn from(value: (models::Node2d,)) -> Self {
        Self { node: value.0 }
    }
}

/// Append a child node, sprite or sprite group to a 3D group node and return the updated node.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Node3dAddChildOptions {
    /// The child node, storyboard sprite or storyboard layer/group to append.
    pub child: models::Node3dChild,
    /// The node to update.
    pub node: models::Node3d,
}

impl Node3dAddChildOptions {
    /// Creates options with its required fields populated.
    pub fn new(child: models::Node3dChild, node: models::Node3d) -> Self {
        Self { child, node }
    }
}

impl From<(models::Node3dChild, models::Node3d)> for Node3dAddChildOptions {
    fn from(value: (models::Node3dChild, models::Node3d)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            child: value0,
            node: value1,
        }
    }
}

/// Append several child nodes, sprites and sprite groups to a 3D group node and return the updated node.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Node3dAddChildrenOptions {
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    pub children: Vec<models::Node3dChild>,
    /// The node to update.
    pub node: models::Node3d,
}

impl Node3dAddChildrenOptions {
    /// Creates options with its required fields populated.
    pub fn new(children: Vec<models::Node3dChild>, node: models::Node3d) -> Self {
        Self { children, node }
    }
}

impl From<(Vec<models::Node3dChild>, models::Node3d)> for Node3dAddChildrenOptions {
    fn from(value: (Vec<models::Node3dChild>, models::Node3d)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            children: value0,
            node: value1,
        }
    }
}

/// A `Node3d.create` request: an empty group node.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Node3dCreateOptions {
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<models::OsbLayer>,
    /// A label for debugging.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

impl Node3dCreateOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// Return the 3D node subtree's keyframed time span.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Node3dTimeRangeOptions {
    /// The node to inspect.
    pub node: models::Node3d,
}

impl Node3dTimeRangeOptions {
    /// Creates options with its required fields populated.
    pub fn new(node: models::Node3d) -> Self {
        Self { node }
    }
}

impl From<models::Node3d> for Node3dTimeRangeOptions {
    fn from(value: models::Node3d) -> Self {
        Self { node: value }
    }
}

impl From<(models::Node3d,)> for Node3dTimeRangeOptions {
    fn from(value: (models::Node3d,)) -> Self {
        Self { node: value.0 }
    }
}

/// A request to sample a 2D node.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Object2dStateOptions {
    /// The node to sample.
    pub node: models::Node2d,
    /// The sample time in milliseconds.
    pub time: f64,
}

impl Object2dStateOptions {
    /// Creates options with its required fields populated.
    pub fn new(node: models::Node2d, time: f64) -> Self {
        Self { node, time }
    }
}

impl From<(models::Node2d, f64)> for Object2dStateOptions {
    fn from(value: (models::Node2d, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            node: value0,
            time: value1,
        }
    }
}

/// An `Object3d.rotationFlip` request: optionally negates a state's rotation.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Object3dRotationFlipOptions {
    /// The state to update.
    pub state: models::Object3dState,
    /// Whether to negate the rotation.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub flip: Option<bool>,
}

impl Object3dRotationFlipOptions {
    /// Creates options with its required fields populated.
    pub fn new(state: models::Object3dState) -> Self {
        Self {
            state,
            ..Self::default()
        }
    }
}

impl From<models::Object3dState> for Object3dRotationFlipOptions {
    fn from(value: models::Object3dState) -> Self {
        Self {
            state: value,
            ..Self::default()
        }
    }
}

impl From<(models::Object3dState,)> for Object3dRotationFlipOptions {
    fn from(value: (models::Object3dState,)) -> Self {
        Self {
            state: value.0,
            ..Self::default()
        }
    }
}

/// A request to sample a 3D node.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Object3dStateOptions {
    /// The node to sample.
    pub node: models::Node3d,
    /// The sample time in milliseconds.
    pub time: f64,
}

impl Object3dStateOptions {
    /// Creates options with its required fields populated.
    pub fn new(node: models::Node3d, time: f64) -> Self {
        Self { node, time }
    }
}

impl From<(models::Node3d, f64)> for Object3dStateOptions {
    fn from(value: (models::Node3d, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            node: value0,
            time: value1,
        }
    }
}

/// An `.osu` optimization request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OptimizeOsuOptions {
    /// The `.osu` beatmap text.
    pub text: String,
}

impl OptimizeOsuOptions {
    /// Creates options with its required fields populated.
    pub fn new(text: String) -> Self {
        Self { text }
    }
}

impl From<String> for OptimizeOsuOptions {
    fn from(value: String) -> Self {
        Self { text: value }
    }
}

impl From<(String,)> for OptimizeOsuOptions {
    fn from(value: (String,)) -> Self {
        Self { text: value.0 }
    }
}

/// An `.osb` optimization request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OptimizeRequestOptions {
    /// The optimization options.
    pub options: models::OptimizeOptions,
    /// The `.osb` storyboard text.
    pub text: String,
    /// Optional writer/export settings for the optimized `.osb` text.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<models::ExportSettings>,
}

impl OptimizeRequestOptions {
    /// Creates options with its required fields populated.
    pub fn new(options: models::OptimizeOptions, text: String) -> Self {
        Self {
            options,
            text,
            ..Self::default()
        }
    }
}

impl From<(models::OptimizeOptions, String)> for OptimizeRequestOptions {
    fn from(value: (models::OptimizeOptions, String)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            options: value0,
            text: value1,
            ..Self::default()
        }
    }
}

/// A live-model optimization/export request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OptimizeStoryboardOptions {
    /// The optimization options.
    pub options: models::OptimizeOptions,
    /// The storyboard model (`Generator.storyboard` shape).
    pub storyboard: models::Storyboard,
    /// Optional writer/export settings for the optimized `.osb` text.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<models::ExportSettings>,
}

impl OptimizeStoryboardOptions {
    /// Creates options with its required fields populated.
    pub fn new(options: models::OptimizeOptions, storyboard: models::Storyboard) -> Self {
        Self {
            options,
            storyboard,
            ..Self::default()
        }
    }
}

impl From<(models::OptimizeOptions, models::Storyboard)> for OptimizeStoryboardOptions {
    fn from(value: (models::OptimizeOptions, models::Storyboard)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            options: value0,
            storyboard: value1,
            ..Self::default()
        }
    }
}

/// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OrientationResolveOptions {
    /// The projected sprite context.
    pub context: models::ProjectionContext,
    /// The orientation algorithm.
    pub orientation: models::SpriteOrientation,
}

impl OrientationResolveOptions {
    /// Creates options with its required fields populated.
    pub fn new(context: models::ProjectionContext, orientation: models::SpriteOrientation) -> Self {
        Self {
            context,
            orientation,
        }
    }
}

impl From<(models::ProjectionContext, models::SpriteOrientation)> for OrientationResolveOptions {
    fn from(value: (models::ProjectionContext, models::SpriteOrientation)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            context: value0,
            orientation: value1,
        }
    }
}

/// Return an anchor origin's offset vector for an image size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OriginGetOriginVectorOptions {
    /// The image height.
    pub height: f64,
    /// The anchor origin.
    pub origin: models::OsbOrigin,
    /// The image width.
    pub width: f64,
}

impl OriginGetOriginVectorOptions {
    /// Creates options with its required fields populated.
    pub fn new(height: f64, origin: models::OsbOrigin, width: f64) -> Self {
        Self {
            height,
            origin,
            width,
        }
    }
}

impl From<(f64, models::OsbOrigin, f64)> for OriginGetOriginVectorOptions {
    fn from(value: (f64, models::OsbOrigin, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        Self {
            height: value0,
            origin: value1,
            width: value2,
        }
    }
}

/// Check whether a rotated sprite's bounds intersect the screen.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OriginInScreenBoundsOptions {
    /// The resolved origin offset.
    pub origin: models::Vector2,
    /// The sprite centre.
    pub position: models::Vector2,
    /// The rotation in radians.
    pub rotation: f64,
    /// The sprite size.
    pub size: models::Vector2,
}

impl OriginInScreenBoundsOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        origin: models::Vector2,
        position: models::Vector2,
        rotation: f64,
        size: models::Vector2,
    ) -> Self {
        Self {
            origin,
            position,
            rotation,
            size,
        }
    }
}

impl From<(models::Vector2, models::Vector2, f64, models::Vector2)>
    for OriginInScreenBoundsOptions
{
    fn from(value: (models::Vector2, models::Vector2, f64, models::Vector2)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            origin: value0,
            position: value1,
            rotation: value2,
            size: value3,
        }
    }
}

/// Resolve a 3D anchor point relative to an image size and origin.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OriginResolveAnchor3dOptions {
    /// The anchor offset in texture pixels.
    pub anchor: models::Vector3,
    /// The image height.
    pub height: f64,
    /// The anchor origin.
    pub origin: models::OsbOrigin,
    /// The image width.
    pub width: f64,
}

impl OriginResolveAnchor3dOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        anchor: models::Vector3,
        height: f64,
        origin: models::OsbOrigin,
        width: f64,
    ) -> Self {
        Self {
            anchor,
            height,
            origin,
            width,
        }
    }
}

impl From<(models::Vector3, f64, models::OsbOrigin, f64)> for OriginResolveAnchor3dOptions {
    fn from(value: (models::Vector3, f64, models::OsbOrigin, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            anchor: value0,
            height: value1,
            origin: value2,
            width: value3,
        }
    }
}

/// Resolve a 2D anchor point relative to an image size and origin.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OriginResolveAnchorOptions {
    /// The anchor offset in texture pixels.
    pub anchor: models::Vector2,
    /// The image height.
    pub height: f64,
    /// The anchor origin.
    pub origin: models::OsbOrigin,
    /// The image width.
    pub width: f64,
}

impl OriginResolveAnchorOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        anchor: models::Vector2,
        height: f64,
        origin: models::OsbOrigin,
        width: f64,
    ) -> Self {
        Self {
            anchor,
            height,
            origin,
            width,
        }
    }
}

impl From<(models::Vector2, f64, models::OsbOrigin, f64)> for OriginResolveAnchorOptions {
    fn from(value: (models::Vector2, f64, models::OsbOrigin, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            anchor: value0,
            height: value1,
            origin: value2,
            width: value3,
        }
    }
}

/// An `.osz` export request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OszExportOptions {
    /// The files to pack (they are stored under their base names).
    pub files: Vec<String>,
    /// The output `.osz` path.
    pub output: String,
}

impl OszExportOptions {
    /// Creates options with its required fields populated.
    pub fn new(files: Vec<String>, output: String) -> Self {
        Self { files, output }
    }
}

impl From<(Vec<String>, String)> for OszExportOptions {
    fn from(value: (Vec<String>, String)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            files: value0,
            output: value1,
        }
    }
}

/// An `.osz` import request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct OszImportOptions {
    /// The directory to extract into.
    pub output_dir: String,
    /// The `.osz` path.
    pub path: String,
}

impl OszImportOptions {
    /// Creates options with its required fields populated.
    pub fn new(output_dir: String, path: String) -> Self {
        Self { output_dir, path }
    }
}

impl From<(String, String)> for OszImportOptions {
    fn from(value: (String, String)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            output_dir: value0,
            path: value1,
        }
    }
}

/// A binary STL/GLB parsing request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ParseBytesOptions {
    /// The file bytes.
    pub bytes: Vec<i32>,
    /// Parsing/material options.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parse_options: Option<models::ObjParseOptions>,
}

impl ParseBytesOptions {
    /// Creates options with its required fields populated.
    pub fn new(bytes: Vec<i32>) -> Self {
        Self {
            bytes,
            ..Self::default()
        }
    }
}

impl From<Vec<i32>> for ParseBytesOptions {
    fn from(value: Vec<i32>) -> Self {
        Self {
            bytes: value,
            ..Self::default()
        }
    }
}

impl From<(Vec<i32>,)> for ParseBytesOptions {
    fn from(value: (Vec<i32>,)) -> Self {
        Self {
            bytes: value.0,
            ..Self::default()
        }
    }
}

/// A text-based OBJ parsing request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct ParseObjOptions {
    /// The OBJ text.
    pub text: String,
    /// Parsing/material options.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub parse_options: Option<models::ObjParseOptions>,
}

impl ParseObjOptions {
    /// Creates options with its required fields populated.
    pub fn new(text: String) -> Self {
        Self {
            text,
            ..Self::default()
        }
    }
}

impl From<String> for ParseObjOptions {
    fn from(value: String) -> Self {
        Self {
            text: value,
            ..Self::default()
        }
    }
}

impl From<(String,)> for ParseObjOptions {
    fn from(value: (String,)) -> Self {
        Self {
            text: value.0,
            ..Self::default()
        }
    }
}

/// A request carrying a single file path.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct PathOptions {
    /// The input file path.
    pub path: String,
}

impl PathOptions {
    /// Creates options with its required fields populated.
    pub fn new(path: String) -> Self {
        Self { path }
    }
}

impl From<String> for PathOptions {
    fn from(value: String) -> Self {
        Self { path: value }
    }
}

impl From<(String,)> for PathOptions {
    fn from(value: (String,)) -> Self {
        Self { path: value.0 }
    }
}

/// A deterministic random request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct RandomOptions {
    /// The exclusive upper bound.
    pub max: f64,
    /// The inclusive lower bound.
    pub min: f64,
}

impl RandomOptions {
    /// Creates options with its required fields populated.
    pub fn new(max: f64, min: f64) -> Self {
        Self { max, min }
    }
}

impl From<(f64, f64)> for RandomOptions {
    fn from(value: (f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            max: value0,
            min: value1,
        }
    }
}

/// A shape-rendering request: a canvas, a background and a shape list.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct RenderShapesOptions {
    /// The canvas width in pixels.
    pub width: i32,
    /// The canvas height in pixels.
    pub height: i32,
    /// The shapes to draw, in order.
    pub shapes: Vec<models::Shape>,
    /// The output file path (its extension selects the format).
    pub output: String,
    /// The background colour (default transparent).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub background: Option<models::RgbaColor>,
    /// Render at `n`x and downsample for anti-aliasing (default `1`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub supersample: Option<i32>,
}

impl RenderShapesOptions {
    /// Creates options with its required fields populated.
    pub fn new(width: i32, height: i32, shapes: Vec<models::Shape>, output: String) -> Self {
        Self {
            width,
            height,
            shapes,
            output,
            ..Self::default()
        }
    }
}

impl From<(i32, i32, Vec<models::Shape>, String)> for RenderShapesOptions {
    fn from(value: (i32, i32, Vec<models::Shape>, String)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            width: value0,
            height: value1,
            shapes: value2,
            output: value3,
            ..Self::default()
        }
    }
}

/// Set a sample's excluded flag.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SampleExcludeOptions {
    /// Whether the sample is excluded from output.
    pub exclude: bool,
}

impl SampleExcludeOptions {
    /// Creates options with its required fields populated.
    pub fn new(exclude: bool) -> Self {
        Self { exclude }
    }
}

impl From<bool> for SampleExcludeOptions {
    fn from(value: bool) -> Self {
        Self { exclude: value }
    }
}

impl From<(bool,)> for SampleExcludeOptions {
    fn from(value: (bool,)) -> Self {
        Self { exclude: value.0 }
    }
}

/// Write one sample to its `.osb` text line with writer settings.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SampleWriteOsbOptions {
    /// Optional writer/export settings.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub export_settings: Option<models::ExportSettings>,
}

impl SampleWriteOsbOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// A `Scene2d.addChild` request: append a child node, sprite or group to a scene's root.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dAddChildOptions {
    /// The child node, storyboard sprite or storyboard layer/group to append.
    pub child: models::Node2dChild,
    /// The scene to update.
    pub scene: models::Scene2d,
}

impl Scene2dAddChildOptions {
    /// Creates options with its required fields populated.
    pub fn new(child: models::Node2dChild, scene: models::Scene2d) -> Self {
        Self { child, scene }
    }
}

impl From<(models::Node2dChild, models::Scene2d)> for Scene2dAddChildOptions {
    fn from(value: (models::Node2dChild, models::Scene2d)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            child: value0,
            scene: value1,
        }
    }
}

/// A `Scene2d.addChildren` request: append several children to a scene's root.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dAddChildrenOptions {
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    pub children: Vec<models::Node2dChild>,
    /// The scene to update.
    pub scene: models::Scene2d,
}

impl Scene2dAddChildrenOptions {
    /// Creates options with its required fields populated.
    pub fn new(children: Vec<models::Node2dChild>, scene: models::Scene2d) -> Self {
        Self { children, scene }
    }
}

impl From<(Vec<models::Node2dChild>, models::Scene2d)> for Scene2dAddChildrenOptions {
    fn from(value: (Vec<models::Node2dChild>, models::Scene2d)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            children: value0,
            scene: value1,
        }
    }
}

/// Wire request for `Scene2d.addTimeline` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dAddTimelineOptions {
    /// The scene to update.
    pub scene: models::Scene2d,
    /// The timeline to add.
    pub timeline: models::TimelineContext,
}

impl Scene2dAddTimelineOptions {
    /// Creates options with its required fields populated.
    pub fn new(scene: models::Scene2d, timeline: models::TimelineContext) -> Self {
        Self { scene, timeline }
    }
}

impl From<(models::Scene2d, models::TimelineContext)> for Scene2dAddTimelineOptions {
    fn from(value: (models::Scene2d, models::TimelineContext)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            scene: value0,
            timeline: value1,
        }
    }
}

/// A `Scene2d.createNode` request: an empty group node.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dCreateNodeOptions {
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layer: Option<models::OsbLayer>,
    /// A label for debugging.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

impl Scene2dCreateNodeOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// A `Scene2d.generate` request: a plain 2D scene.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dGenerateOptions {
    /// The 2D scene.
    pub input: models::Scene2d,
}

impl Scene2dGenerateOptions {
    /// Creates options with its required fields populated.
    pub fn new(input: models::Scene2d) -> Self {
        Self { input }
    }
}

impl From<models::Scene2d> for Scene2dGenerateOptions {
    fn from(value: models::Scene2d) -> Self {
        Self { input: value }
    }
}

impl From<(models::Scene2d,)> for Scene2dGenerateOptions {
    fn from(value: (models::Scene2d,)) -> Self {
        Self { input: value.0 }
    }
}

/// A `Scene2d.timeRange` request: read a scene's keyframed span.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene2dTimeRangeOptions {
    /// The scene to inspect.
    pub scene: models::Scene2d,
}

impl Scene2dTimeRangeOptions {
    /// Creates options with its required fields populated.
    pub fn new(scene: models::Scene2d) -> Self {
        Self { scene }
    }
}

impl From<models::Scene2d> for Scene2dTimeRangeOptions {
    fn from(value: models::Scene2d) -> Self {
        Self { scene: value }
    }
}

impl From<(models::Scene2d,)> for Scene2dTimeRangeOptions {
    fn from(value: (models::Scene2d,)) -> Self {
        Self { scene: value.0 }
    }
}

/// A `Scene3d.addChild` request: append a child node, sprite or group to a scene's root list.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dAddChildOptions {
    /// The child node, storyboard sprite or storyboard layer/group to append.
    pub child: models::Node3dChild,
    /// The scene to update.
    pub scene: models::Scene3d,
}

impl Scene3dAddChildOptions {
    /// Creates options with its required fields populated.
    pub fn new(child: models::Node3dChild, scene: models::Scene3d) -> Self {
        Self { child, scene }
    }
}

impl From<(models::Node3dChild, models::Scene3d)> for Scene3dAddChildOptions {
    fn from(value: (models::Node3dChild, models::Scene3d)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            child: value0,
            scene: value1,
        }
    }
}

/// A `Scene3d.addChildren` request: append several children to a scene's root list.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dAddChildrenOptions {
    /// The child nodes, storyboard sprites and storyboard layers/groups to append.
    pub children: Vec<models::Node3dChild>,
    /// The scene to update.
    pub scene: models::Scene3d,
}

impl Scene3dAddChildrenOptions {
    /// Creates options with its required fields populated.
    pub fn new(children: Vec<models::Node3dChild>, scene: models::Scene3d) -> Self {
        Self { children, scene }
    }
}

impl From<(Vec<models::Node3dChild>, models::Scene3d)> for Scene3dAddChildrenOptions {
    fn from(value: (Vec<models::Node3dChild>, models::Scene3d)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            children: value0,
            scene: value1,
        }
    }
}

/// Wire request for `Scene3d.addTimeline` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dAddTimelineOptions {
    /// The scene to update.
    pub scene: models::Scene3d,
    /// The timeline to add.
    pub timeline: models::TimelineContext,
}

impl Scene3dAddTimelineOptions {
    /// Creates options with its required fields populated.
    pub fn new(scene: models::Scene3d, timeline: models::TimelineContext) -> Self {
        Self { scene, timeline }
    }
}

impl From<(models::Scene3d, models::TimelineContext)> for Scene3dAddTimelineOptions {
    fn from(value: (models::Scene3d, models::TimelineContext)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            scene: value0,
            timeline: value1,
        }
    }
}

/// A `Scene3d.generate` request: a plain 3D scene.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dGenerateOptions {
    /// The 3D scene.
    pub input: models::Scene3d,
}

impl Scene3dGenerateOptions {
    /// Creates options with its required fields populated.
    pub fn new(input: models::Scene3d) -> Self {
        Self { input }
    }
}

impl From<models::Scene3d> for Scene3dGenerateOptions {
    fn from(value: models::Scene3d) -> Self {
        Self { input: value }
    }
}

impl From<(models::Scene3d,)> for Scene3dGenerateOptions {
    fn from(value: (models::Scene3d,)) -> Self {
        Self { input: value.0 }
    }
}

/// A `Scene3d.timeRange` request: read a scene's keyframed span.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Scene3dTimeRangeOptions {
    /// The scene to inspect.
    pub scene: models::Scene3d,
}

impl Scene3dTimeRangeOptions {
    /// Creates options with its required fields populated.
    pub fn new(scene: models::Scene3d) -> Self {
        Self { scene }
    }
}

impl From<models::Scene3d> for Scene3dTimeRangeOptions {
    fn from(value: models::Scene3d) -> Self {
        Self { scene: value }
    }
}

impl From<(models::Scene3d,)> for Scene3dTimeRangeOptions {
    fn from(value: (models::Scene3d,)) -> Self {
        Self { scene: value.0 }
    }
}

/// A Douglas-Peucker simplification request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SimplifyOptions {
    /// The polyline to simplify.
    pub points: Vec<models::Vector2>,
    /// The maximum deviation to allow.
    pub tolerance: f64,
}

impl SimplifyOptions {
    /// Creates options with its required fields populated.
    pub fn new(points: Vec<models::Vector2>, tolerance: f64) -> Self {
        Self { points, tolerance }
    }
}

impl From<(Vec<models::Vector2>, f64)> for SimplifyOptions {
    fn from(value: (Vec<models::Vector2>, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            points: value0,
            tolerance: value1,
        }
    }
}

/// Create a 2D sprite node value.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Sprite2dCreateOptions {
    /// The sprite texture path.
    pub texture_path: String,
    /// Whether the sprite composites additively.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub additive: Option<bool>,
    /// An optional sprite node name for generator lookups.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The 2D anchor origin.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<models::OsbOrigin>,
}

impl Sprite2dCreateOptions {
    /// Creates options with its required fields populated.
    pub fn new(texture_path: String) -> Self {
        Self {
            texture_path,
            ..Self::default()
        }
    }
}

impl From<String> for Sprite2dCreateOptions {
    fn from(value: String) -> Self {
        Self {
            texture_path: value,
            ..Self::default()
        }
    }
}

impl From<(String,)> for Sprite2dCreateOptions {
    fn from(value: (String,)) -> Self {
        Self {
            texture_path: value.0,
            ..Self::default()
        }
    }
}

/// Create a 3D sprite node value.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Sprite3dCreateOptions {
    /// The sprite texture path.
    pub texture_path: String,
    /// Whether the sprite composites additively.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub additive: Option<bool>,
    /// An optional sprite node name for generator lookups.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The 3D anchor origin id (`0..8`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<i32>,
}

impl Sprite3dCreateOptions {
    /// Creates options with its required fields populated.
    pub fn new(texture_path: String) -> Self {
        Self {
            texture_path,
            ..Self::default()
        }
    }
}

impl From<String> for Sprite3dCreateOptions {
    fn from(value: String) -> Self {
        Self {
            texture_path: value,
            ..Self::default()
        }
    }
}

impl From<(String,)> for Sprite3dCreateOptions {
    fn from(value: (String,)) -> Self {
        Self {
            texture_path: value.0,
            ..Self::default()
        }
    }
}

/// Generate procedural sprite resources and return the manifest of written files.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SpriteGenerateOptions {
    /// The sprite anchor in local `0..1` space.
    pub anchor: Vec<f64>,
    /// The source bitmap size.
    pub bitmap_size: models::Vector2,
    /// The projected sprite context.
    pub context: models::ProjectionContext,
    /// The output directory.
    pub out_dir: String,
    /// The subdivision strategy.
    pub projection: models::SpriteProjection,
    /// The source sprite path.
    pub source_path: String,
}

impl SpriteGenerateOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        anchor: Vec<f64>,
        bitmap_size: models::Vector2,
        context: models::ProjectionContext,
        out_dir: String,
        projection: models::SpriteProjection,
        source_path: String,
    ) -> Self {
        Self {
            anchor,
            bitmap_size,
            context,
            out_dir,
            projection,
            source_path,
        }
    }
}

impl
    From<(
        Vec<f64>,
        models::Vector2,
        models::ProjectionContext,
        String,
        models::SpriteProjection,
        String,
    )> for SpriteGenerateOptions
{
    fn from(
        value: (
            Vec<f64>,
            models::Vector2,
            models::ProjectionContext,
            String,
            models::SpriteProjection,
            String,
        ),
    ) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        let value4 = value.4;
        let value5 = value.5;
        Self {
            anchor: value0,
            bitmap_size: value1,
            context: value2,
            out_dir: value3,
            projection: value4,
            source_path: value5,
        }
    }
}

/// A sprite handle pair plus a sample time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SpriteTimeOptions {
    /// The sample time in milliseconds.
    pub time: f64,
}

impl SpriteTimeOptions {
    /// Creates options with its required fields populated.
    pub fn new(time: f64) -> Self {
        Self { time }
    }
}

impl From<f64> for SpriteTimeOptions {
    fn from(value: f64) -> Self {
        Self { time: value }
    }
}

impl From<(f64,)> for SpriteTimeOptions {
    fn from(value: (f64,)) -> Self {
        Self { time: value.0 }
    }
}

/// Start a loop group.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct StartLoopGroupOptions {
    /// The loop start time in milliseconds.
    pub start_time: f64,
    /// The number of iterations.
    pub count: f64,
}

impl StartLoopGroupOptions {
    /// Creates options with its required fields populated.
    pub fn new(start_time: f64, count: f64) -> Self {
        Self { start_time, count }
    }
}

impl From<(f64, f64)> for StartLoopGroupOptions {
    fn from(value: (f64, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            start_time: value0,
            count: value1,
        }
    }
}

/// Start a trigger group.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct StartTriggerGroupOptions {
    /// The trigger name (matches a hit object).
    pub name: String,
    /// The trigger start time in milliseconds.
    pub start_time: f64,
    /// The trigger end time in milliseconds.
    pub end_time: f64,
    /// The trigger group index.
    pub group: i32,
}

impl StartTriggerGroupOptions {
    /// Creates options with its required fields populated.
    pub fn new(name: String, start_time: f64, end_time: f64, group: i32) -> Self {
        Self {
            name,
            start_time,
            end_time,
            group,
        }
    }
}

impl From<(String, f64, f64, i32)> for StartTriggerGroupOptions {
    fn from(value: (String, f64, f64, i32)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            name: value0,
            start_time: value1,
            end_time: value2,
            group: value3,
        }
    }
}

/// A storyboard-to-video export request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct StoryboardVideoOptions {
    /// The output height in pixels.
    pub height: i32,
    /// The output video path.
    pub output: String,
    /// The directory textures are resolved against.
    pub resource_dir: String,
    /// The `.osb` storyboard text.
    pub text: String,
    /// The output width in pixels.
    pub width: i32,
    /// An optional audio track to mux.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub audio_path: Option<String>,
    /// The constant-rate-factor quality (`0`-`51`; lower is better).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub crf: Option<i32>,
    /// The end time in seconds (defaults to the storyboard's duration).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The frame rate (default `60`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub fps: Option<f64>,
    /// The output pixel format (default `yuv420p`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pixel_format: Option<models::PixelFormat>,
    /// The storyboard playfield width (default `640`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resolution_x: Option<f64>,
    /// The storyboard playfield height (default `480`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub resolution_y: Option<f64>,
    /// The start time in seconds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

impl StoryboardVideoOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        height: i32,
        output: String,
        resource_dir: String,
        text: String,
        width: i32,
    ) -> Self {
        Self {
            height,
            output,
            resource_dir,
            text,
            width,
            ..Self::default()
        }
    }
}

impl From<(i32, String, String, String, i32)> for StoryboardVideoOptions {
    fn from(value: (i32, String, String, String, i32)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        let value4 = value.4;
        Self {
            height: value0,
            output: value1,
            resource_dir: value2,
            text: value3,
            width: value4,
            ..Self::default()
        }
    }
}

/// A polyline stroking request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct StrokeOptions {
    /// The centreline points.
    pub points: Vec<models::Vector2>,
    /// The total stroke width.
    pub width: f64,
    /// Whether the centreline is closed (default `false`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub closed: Option<bool>,
}

impl StrokeOptions {
    /// Creates options with its required fields populated.
    pub fn new(points: Vec<models::Vector2>, width: f64) -> Self {
        Self {
            points,
            width,
            ..Self::default()
        }
    }
}

impl From<(Vec<models::Vector2>, f64)> for StrokeOptions {
    fn from(value: (Vec<models::Vector2>, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            points: value0,
            width: value1,
            ..Self::default()
        }
    }
}

/// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct SubdivisionOptions {
    /// The sprite anchor in local `0..1` space.
    pub anchor: Vec<f64>,
    /// The source bitmap size.
    pub bitmap_size: models::Vector2,
    /// The projected sprite context.
    pub context: models::ProjectionContext,
    /// The subdivision strategy.
    pub projection: models::SpriteProjection,
}

impl SubdivisionOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        anchor: Vec<f64>,
        bitmap_size: models::Vector2,
        context: models::ProjectionContext,
        projection: models::SpriteProjection,
    ) -> Self {
        Self {
            anchor,
            bitmap_size,
            context,
            projection,
        }
    }
}

impl
    From<(
        Vec<f64>,
        models::Vector2,
        models::ProjectionContext,
        models::SpriteProjection,
    )> for SubdivisionOptions
{
    fn from(
        value: (
            Vec<f64>,
            models::Vector2,
            models::ProjectionContext,
            models::SpriteProjection,
        ),
    ) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            anchor: value0,
            bitmap_size: value1,
            context: value2,
            projection: value3,
        }
    }
}

/// A text layout/plane request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TextLayoutOptions {
    /// The glyph atlas.
    pub atlas: models::GlyphAtlas,
    /// The text.
    pub text: String,
    /// The layout options.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub layout_options: Option<models::TextOptions>,
}

impl TextLayoutOptions {
    /// Creates options with its required fields populated.
    pub fn new(atlas: models::GlyphAtlas, text: String) -> Self {
        Self {
            atlas,
            text,
            ..Self::default()
        }
    }
}

impl From<(models::GlyphAtlas, String)> for TextLayoutOptions {
    fn from(value: (models::GlyphAtlas, String)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            atlas: value0,
            text: value1,
            ..Self::default()
        }
    }
}

/// A request carrying a block of text (an effect script, `.osu` or `.osb`).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TextRequestOptions {
    /// The text payload.
    pub text: String,
}

impl TextRequestOptions {
    /// Creates options with its required fields populated.
    pub fn new(text: String) -> Self {
        Self { text }
    }
}

impl From<String> for TextRequestOptions {
    fn from(value: String) -> Self {
        Self { text: value }
    }
}

impl From<(String,)> for TextRequestOptions {
    fn from(value: (String,)) -> Self {
        Self { text: value.0 }
    }
}

/// Add a keyframe channel clip to a timeline at a start time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineAddOptions {
    /// The channel to add as a clip.
    pub channel: models::Channel2d,
    /// The timeline tree.
    pub timeline: models::TimelineTree,
    /// The clip start time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

impl TimelineAddOptions {
    /// Creates options with its required fields populated.
    pub fn new(channel: models::Channel2d, timeline: models::TimelineTree) -> Self {
        Self {
            channel,
            timeline,
            ..Self::default()
        }
    }
}

impl From<(models::Channel2d, models::TimelineTree)> for TimelineAddOptions {
    fn from(value: (models::Channel2d, models::TimelineTree)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            channel: value0,
            timeline: value1,
            ..Self::default()
        }
    }
}

/// Return every clip in a timeline tree in shared time coordinates.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineAllClipsOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

impl TimelineAllClipsOptions {
    /// Creates options with its required fields populated.
    pub fn new(timeline: models::TimelineTree) -> Self {
        Self { timeline }
    }
}

impl From<models::TimelineTree> for TimelineAllClipsOptions {
    fn from(value: models::TimelineTree) -> Self {
        Self { timeline: value }
    }
}

impl From<(models::TimelineTree,)> for TimelineAllClipsOptions {
    fn from(value: (models::TimelineTree,)) -> Self {
        Self { timeline: value.0 }
    }
}

/// Return the number of direct child timelines.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineChildCountOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

impl TimelineChildCountOptions {
    /// Creates options with its required fields populated.
    pub fn new(timeline: models::TimelineTree) -> Self {
        Self { timeline }
    }
}

impl From<models::TimelineTree> for TimelineChildCountOptions {
    fn from(value: models::TimelineTree) -> Self {
        Self { timeline: value }
    }
}

impl From<(models::TimelineTree,)> for TimelineChildCountOptions {
    fn from(value: (models::TimelineTree,)) -> Self {
        Self { timeline: value.0 }
    }
}

/// Return the total number of clips across a timeline tree.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineClipCountOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

impl TimelineClipCountOptions {
    /// Creates options with its required fields populated.
    pub fn new(timeline: models::TimelineTree) -> Self {
        Self { timeline }
    }
}

impl From<models::TimelineTree> for TimelineClipCountOptions {
    fn from(value: models::TimelineTree) -> Self {
        Self { timeline: value }
    }
}

impl From<(models::TimelineTree,)> for TimelineClipCountOptions {
    fn from(value: (models::TimelineTree,)) -> Self {
        Self { timeline: value.0 }
    }
}

/// Wire request for `TimelineContext.addScene` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextAddSceneOptions {
    /// The scene to add.
    pub scene: models::Scene,
    /// The timeline to update.
    pub timeline: models::TimelineContext,
}

impl TimelineContextAddSceneOptions {
    /// Creates options with its required fields populated.
    pub fn new(scene: models::Scene, timeline: models::TimelineContext) -> Self {
        Self { scene, timeline }
    }
}

impl From<(models::Scene, models::TimelineContext)> for TimelineContextAddSceneOptions {
    fn from(value: (models::Scene, models::TimelineContext)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            scene: value0,
            timeline: value1,
        }
    }
}

/// Wire request for `TimelineContext.assignDifficulty` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextAssignDifficultyOptions {
    /// The `.osu` beatmap to assign as a difficulty.
    pub beatmap: models::Beatmap,
    /// The timeline to update.
    pub timeline: models::TimelineContext,
    /// The target mapset name (defaults to the active mapset).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mapset: Option<String>,
    /// Whether to select the newly assigned difficulty (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub select: Option<bool>,
}

impl TimelineContextAssignDifficultyOptions {
    /// Creates options with its required fields populated.
    pub fn new(beatmap: models::Beatmap, timeline: models::TimelineContext) -> Self {
        Self {
            beatmap,
            timeline,
            ..Self::default()
        }
    }
}

impl From<(models::Beatmap, models::TimelineContext)> for TimelineContextAssignDifficultyOptions {
    fn from(value: (models::Beatmap, models::TimelineContext)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            beatmap: value0,
            timeline: value1,
            ..Self::default()
        }
    }
}

/// Wire request for `TimelineContext.assignMapset` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextAssignMapsetOptions {
    /// The mapset to assign (replaces a same-named mapset).
    pub mapset: models::Mapset,
    /// The timeline to update.
    pub timeline: models::TimelineContext,
    /// Whether to select the newly assigned mapset (default `true`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub select: Option<bool>,
}

impl TimelineContextAssignMapsetOptions {
    /// Creates options with its required fields populated.
    pub fn new(mapset: models::Mapset, timeline: models::TimelineContext) -> Self {
        Self {
            mapset,
            timeline,
            ..Self::default()
        }
    }
}

impl From<(models::Mapset, models::TimelineContext)> for TimelineContextAssignMapsetOptions {
    fn from(value: (models::Mapset, models::TimelineContext)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            mapset: value0,
            timeline: value1,
            ..Self::default()
        }
    }
}

/// Wire request for `TimelineContext.create` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextCreateOptions {
    /// The timeline's end time in milliseconds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end_time: Option<f64>,
    /// The timeline's selection index.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub index: Option<i32>,
    /// An optional label for the timeline.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The timeline's start time in milliseconds.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start_time: Option<f64>,
}

impl TimelineContextCreateOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// A timeline inspection request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextOptions {
    /// The timeline to inspect.
    pub timeline: models::TimelineContext,
}

impl TimelineContextOptions {
    /// Creates options with its required fields populated.
    pub fn new(timeline: models::TimelineContext) -> Self {
        Self { timeline }
    }
}

impl From<models::TimelineContext> for TimelineContextOptions {
    fn from(value: models::TimelineContext) -> Self {
        Self { timeline: value }
    }
}

impl From<(models::TimelineContext,)> for TimelineContextOptions {
    fn from(value: (models::TimelineContext,)) -> Self {
        Self { timeline: value.0 }
    }
}

/// Wire request for `TimelineContext.selectDifficulty` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextSelectDifficultyOptions {
    /// The difficulty name (`.osu` `version`) to activate.
    pub difficulty: String,
    /// The timeline to update.
    pub timeline: models::TimelineContext,
    /// The mapset name (defaults to the active mapset).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub mapset: Option<String>,
}

impl TimelineContextSelectDifficultyOptions {
    /// Creates options with its required fields populated.
    pub fn new(difficulty: String, timeline: models::TimelineContext) -> Self {
        Self {
            difficulty,
            timeline,
            ..Self::default()
        }
    }
}

impl From<(String, models::TimelineContext)> for TimelineContextSelectDifficultyOptions {
    fn from(value: (String, models::TimelineContext)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            difficulty: value0,
            timeline: value1,
            ..Self::default()
        }
    }
}

/// Wire request for `TimelineContext.selectMapset` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextSelectMapsetOptions {
    /// The mapset name to activate.
    pub name: String,
    /// The timeline to update.
    pub timeline: models::TimelineContext,
}

impl TimelineContextSelectMapsetOptions {
    /// Creates options with its required fields populated.
    pub fn new(name: String, timeline: models::TimelineContext) -> Self {
        Self { name, timeline }
    }
}

impl From<(String, models::TimelineContext)> for TimelineContextSelectMapsetOptions {
    fn from(value: (String, models::TimelineContext)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            name: value0,
            timeline: value1,
        }
    }
}

/// A timeline context info query at a time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineContextTimeOptions {
    /// The timeline to inspect.
    pub timeline: models::TimelineContext,
    /// The time in milliseconds used for the BPM sample (default `0`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub time: Option<f64>,
}

impl TimelineContextTimeOptions {
    /// Creates options with its required fields populated.
    pub fn new(timeline: models::TimelineContext) -> Self {
        Self {
            timeline,
            ..Self::default()
        }
    }
}

impl From<models::TimelineContext> for TimelineContextTimeOptions {
    fn from(value: models::TimelineContext) -> Self {
        Self {
            timeline: value,
            ..Self::default()
        }
    }
}

impl From<(models::TimelineContext,)> for TimelineContextTimeOptions {
    fn from(value: (models::TimelineContext,)) -> Self {
        Self {
            timeline: value.0,
            ..Self::default()
        }
    }
}

/// Return a timeline tree's latest clip end time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineDurationOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

impl TimelineDurationOptions {
    /// Creates options with its required fields populated.
    pub fn new(timeline: models::TimelineTree) -> Self {
        Self { timeline }
    }
}

impl From<models::TimelineTree> for TimelineDurationOptions {
    fn from(value: models::TimelineTree) -> Self {
        Self { timeline: value }
    }
}

impl From<(models::TimelineTree,)> for TimelineDurationOptions {
    fn from(value: (models::TimelineTree,)) -> Self {
        Self { timeline: value.0 }
    }
}

/// Flatten a timeline tree and resolve every clip to absolute time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineFlushOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

impl TimelineFlushOptions {
    /// Creates options with its required fields populated.
    pub fn new(timeline: models::TimelineTree) -> Self {
        Self { timeline }
    }
}

impl From<models::TimelineTree> for TimelineFlushOptions {
    fn from(value: models::TimelineTree) -> Self {
        Self { timeline: value }
    }
}

impl From<(models::TimelineTree,)> for TimelineFlushOptions {
    fn from(value: (models::TimelineTree,)) -> Self {
        Self { timeline: value.0 }
    }
}

/// Add a child timeline group and return the updated timeline.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineGroupOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
    /// The child timeline to group.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub child: Option<models::TimelineTree>,
}

impl TimelineGroupOptions {
    /// Creates options with its required fields populated.
    pub fn new(timeline: models::TimelineTree) -> Self {
        Self {
            timeline,
            ..Self::default()
        }
    }
}

impl From<models::TimelineTree> for TimelineGroupOptions {
    fn from(value: models::TimelineTree) -> Self {
        Self {
            timeline: value,
            ..Self::default()
        }
    }
}

impl From<(models::TimelineTree,)> for TimelineGroupOptions {
    fn from(value: (models::TimelineTree,)) -> Self {
        Self {
            timeline: value.0,
            ..Self::default()
        }
    }
}

/// Overlay another timeline's clips and children onto a timeline.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineMergeOptions {
    /// The other timeline.
    pub other: models::TimelineTree,
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

impl TimelineMergeOptions {
    /// Creates options with its required fields populated.
    pub fn new(other: models::TimelineTree, timeline: models::TimelineTree) -> Self {
        Self { other, timeline }
    }
}

impl From<(models::TimelineTree, models::TimelineTree)> for TimelineMergeOptions {
    fn from(value: (models::TimelineTree, models::TimelineTree)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            other: value0,
            timeline: value1,
        }
    }
}

/// Tile a timeline several times, optionally ping-ponging alternate copies.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineRepeatOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
    /// The repeat count.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub count: Option<i32>,
    /// Whether alternating copies ping-pong.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub ping_pong: Option<bool>,
}

impl TimelineRepeatOptions {
    /// Creates options with its required fields populated.
    pub fn new(timeline: models::TimelineTree) -> Self {
        Self {
            timeline,
            ..Self::default()
        }
    }
}

impl From<models::TimelineTree> for TimelineRepeatOptions {
    fn from(value: models::TimelineTree) -> Self {
        Self {
            timeline: value,
            ..Self::default()
        }
    }
}

impl From<(models::TimelineTree,)> for TimelineRepeatOptions {
    fn from(value: (models::TimelineTree,)) -> Self {
        Self {
            timeline: value.0,
            ..Self::default()
        }
    }
}

/// Reverse a timeline in time about a start and end time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineReverseOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
    /// The range end.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
    /// The range start.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub start: Option<f64>,
}

impl TimelineReverseOptions {
    /// Creates options with its required fields populated.
    pub fn new(timeline: models::TimelineTree) -> Self {
        Self {
            timeline,
            ..Self::default()
        }
    }
}

impl From<models::TimelineTree> for TimelineReverseOptions {
    fn from(value: models::TimelineTree) -> Self {
        Self {
            timeline: value,
            ..Self::default()
        }
    }
}

impl From<(models::TimelineTree,)> for TimelineReverseOptions {
    fn from(value: (models::TimelineTree,)) -> Self {
        Self {
            timeline: value.0,
            ..Self::default()
        }
    }
}

/// Scale a timeline in time about an anchor by a factor.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineScaleOptions {
    /// The scaling factor.
    pub factor: f64,
    /// The timeline tree.
    pub timeline: models::TimelineTree,
    /// The scaling anchor time.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub anchor: Option<f64>,
}

impl TimelineScaleOptions {
    /// Creates options with its required fields populated.
    pub fn new(factor: f64, timeline: models::TimelineTree) -> Self {
        Self {
            factor,
            timeline,
            ..Self::default()
        }
    }
}

impl From<(f64, models::TimelineTree)> for TimelineScaleOptions {
    fn from(value: (f64, models::TimelineTree)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            factor: value0,
            timeline: value1,
            ..Self::default()
        }
    }
}

/// Shift a timeline and its children by a delta in milliseconds.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineShiftOptions {
    /// The shift delta.
    pub delta: f64,
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

impl TimelineShiftOptions {
    /// Creates options with its required fields populated.
    pub fn new(delta: f64, timeline: models::TimelineTree) -> Self {
        Self { delta, timeline }
    }
}

impl From<(f64, models::TimelineTree)> for TimelineShiftOptions {
    fn from(value: (f64, models::TimelineTree)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            delta: value0,
            timeline: value1,
        }
    }
}

/// Extract a sub-timeline over a time range and rebase it to zero.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineSliceOptions {
    /// The slice start.
    pub start: f64,
    /// The timeline tree.
    pub timeline: models::TimelineTree,
    /// The slice end.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub end: Option<f64>,
}

impl TimelineSliceOptions {
    /// Creates options with its required fields populated.
    pub fn new(start: f64, timeline: models::TimelineTree) -> Self {
        Self {
            start,
            timeline,
            ..Self::default()
        }
    }
}

impl From<(f64, models::TimelineTree)> for TimelineSliceOptions {
    fn from(value: (f64, models::TimelineTree)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            start: value0,
            timeline: value1,
            ..Self::default()
        }
    }
}

/// Offset each clip in a timeline by an index times a step.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineStaggerOptions {
    /// The stagger step.
    pub step: f64,
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

impl TimelineStaggerOptions {
    /// Creates options with its required fields populated.
    pub fn new(step: f64, timeline: models::TimelineTree) -> Self {
        Self { step, timeline }
    }
}

impl From<(f64, models::TimelineTree)> for TimelineStaggerOptions {
    fn from(value: (f64, models::TimelineTree)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            step: value0,
            timeline: value1,
        }
    }
}

/// Return a timeline's occupied start and end time, or null when empty.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimelineTimeRangeOptions {
    /// The timeline tree.
    pub timeline: models::TimelineTree,
}

impl TimelineTimeRangeOptions {
    /// Creates options with its required fields populated.
    pub fn new(timeline: models::TimelineTree) -> Self {
        Self { timeline }
    }
}

impl From<models::TimelineTree> for TimelineTimeRangeOptions {
    fn from(value: models::TimelineTree) -> Self {
        Self { timeline: value }
    }
}

impl From<(models::TimelineTree,)> for TimelineTimeRangeOptions {
    fn from(value: (models::TimelineTree,)) -> Self {
        Self { timeline: value.0 }
    }
}

/// A time query.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimeOptions {
    /// The time in milliseconds.
    pub time: f64,
}

impl TimeOptions {
    /// Creates options with its required fields populated.
    pub fn new(time: f64) -> Self {
        Self { time }
    }
}

impl From<f64> for TimeOptions {
    fn from(value: f64) -> Self {
        Self { time: value }
    }
}

impl From<(f64,)> for TimeOptions {
    fn from(value: (f64,)) -> Self {
        Self { time: value.0 }
    }
}

/// A stateless `Beatmap.timingTicks` request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct TimingTickOptions {
    /// The beatmap model.
    pub beatmap: models::Beatmap,
    /// The range end time in milliseconds.
    pub end_time: f64,
    /// The subdivision count per beat (for example `4` for quarter beats).
    pub snap_divisor: i32,
    /// The range start time in milliseconds.
    pub start_time: f64,
}

impl TimingTickOptions {
    /// Creates options with its required fields populated.
    pub fn new(
        beatmap: models::Beatmap,
        end_time: f64,
        snap_divisor: i32,
        start_time: f64,
    ) -> Self {
        Self {
            beatmap,
            end_time,
            snap_divisor,
            start_time,
        }
    }
}

impl From<(models::Beatmap, f64, i32, f64)> for TimingTickOptions {
    fn from(value: (models::Beatmap, f64, i32, f64)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        let value2 = value.2;
        let value3 = value.3;
        Self {
            beatmap: value0,
            end_time: value1,
            snap_divisor: value2,
            start_time: value3,
        }
    }
}

/// Create a 2D triangle node with optional texture, origin and bitmap size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Triangle2dCreateOptions {
    /// The triangle texture path.
    pub texture_path: String,
    /// The texture size used for scale conversion.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bitmap_size: Option<Vec<f64>>,
    /// The triangle anchor origin.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<models::OsbOrigin>,
    /// An optional triangle node name for generator lookups.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
}

impl Triangle2dCreateOptions {
    /// Creates options with its required fields populated.
    pub fn new(texture_path: String) -> Self {
        Self {
            texture_path,
            ..Self::default()
        }
    }
}

impl From<String> for Triangle2dCreateOptions {
    fn from(value: String) -> Self {
        Self {
            texture_path: value,
            ..Self::default()
        }
    }
}

impl From<(String,)> for Triangle2dCreateOptions {
    fn from(value: (String,)) -> Self {
        Self {
            texture_path: value.0,
            ..Self::default()
        }
    }
}

/// Create a 3D triangle node with optional texture, origin and bitmap size.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct Triangle3dCreateOptions {
    /// The triangle texture path.
    pub texture_path: String,
    /// The texture size used for scale conversion.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub bitmap_size: Option<Vec<f64>>,
    /// An optional triangle node name for generator lookups.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// The triangle anchor origin id (`0..8`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub origin: Option<i32>,
}

impl Triangle3dCreateOptions {
    /// Creates options with its required fields populated.
    pub fn new(texture_path: String) -> Self {
        Self {
            texture_path,
            ..Self::default()
        }
    }
}

impl From<String> for Triangle3dCreateOptions {
    fn from(value: String) -> Self {
        Self {
            texture_path: value,
            ..Self::default()
        }
    }
}

impl From<(String,)> for Triangle3dCreateOptions {
    fn from(value: (String,)) -> Self {
        Self {
            texture_path: value.0,
            ..Self::default()
        }
    }
}

/// Wire request for `World.addCamera` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldAddCameraOptions {
    /// The camera to add.
    pub camera: models::SceneCameraValue,
    /// The world to update.
    pub world: models::World,
}

impl WorldAddCameraOptions {
    /// Creates options with its required fields populated.
    pub fn new(camera: models::SceneCameraValue, world: models::World) -> Self {
        Self { camera, world }
    }
}

impl From<(models::SceneCameraValue, models::World)> for WorldAddCameraOptions {
    fn from(value: (models::SceneCameraValue, models::World)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            camera: value0,
            world: value1,
        }
    }
}

/// Wire request for `World.addScene` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldAddSceneOptions {
    /// The scene to add.
    pub scene: models::Scene,
    /// The world to update.
    pub world: models::World,
}

impl WorldAddSceneOptions {
    /// Creates options with its required fields populated.
    pub fn new(scene: models::Scene, world: models::World) -> Self {
        Self { scene, world }
    }
}

impl From<(models::Scene, models::World)> for WorldAddSceneOptions {
    fn from(value: (models::Scene, models::World)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            scene: value0,
            world: value1,
        }
    }
}

/// Wire request for `World.addTimeline` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldAddTimelineOptions {
    /// The timeline to add.
    pub timeline: models::TimelineContext,
    /// The world to update.
    pub world: models::World,
}

impl WorldAddTimelineOptions {
    /// Creates options with its required fields populated.
    pub fn new(timeline: models::TimelineContext, world: models::World) -> Self {
        Self { timeline, world }
    }
}

impl From<(models::TimelineContext, models::World)> for WorldAddTimelineOptions {
    fn from(value: (models::TimelineContext, models::World)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            timeline: value0,
            world: value1,
        }
    }
}

/// Wire request for `World.create` / `Generator.createWorld` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldCreateOptions {
    /// Top-level nodes hosted by the world; they inherit the world node transform.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub children: Option<Vec<models::Node3d>>,
    /// World-root tint keyframes applied to elements in the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub color: Option<Vec<models::Keyframe4>>,
    /// Optionally create an initial empty scene of this dimension in the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub kind: Option<models::DimensionKind>,
    /// An optional label for the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// World-root opacity keyframes applied to elements in the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub opacity: Option<Vec<models::Keyframe1>>,
    /// World-root pivot keyframes applied to elements in the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pivot: Option<Vec<models::Keyframe3>>,
    /// World-root position keyframes applied to elements in the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub position: Option<Vec<models::Keyframe3>>,
    /// World-root Euler rotation keyframes in radians applied to elements in the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rotation: Option<Vec<models::Keyframe3>>,
    /// World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rotation_quaternion: Option<Vec<models::Keyframe4>>,
    /// World-root X-axis rotation keyframes applied to elements in the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rotation_x: Option<Vec<models::Keyframe1>>,
    /// World-root Y-axis rotation keyframes applied to elements in the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rotation_y: Option<Vec<models::Keyframe1>>,
    /// World-root Z-axis rotation keyframes applied to elements in the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub rotation_z: Option<Vec<models::Keyframe1>>,
    /// World-root scale keyframes applied to elements in the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub scale: Option<Vec<models::Keyframe3>>,
    /// The world space configuration.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub space: Option<models::WorldSpace>,
    /// The world node's per-field transform timeline applied to elements in the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub timeline: Option<models::TransformTimeline3d>,
    /// World-root depth-offset keyframes applied to elements in the world.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub z_depth: Option<Vec<models::Keyframe1>>,
}

impl WorldCreateOptions {
    /// Creates options with its required fields populated.
    pub fn new() -> Self {
        Self::default()
    }
}

/// A world distance query (LOD/DOF).
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldDistanceOptions {
    /// The distance in world units.
    pub distance: f64,
    /// The world to inspect.
    pub world: models::World,
}

impl WorldDistanceOptions {
    /// Creates options with its required fields populated.
    pub fn new(distance: f64, world: models::World) -> Self {
        Self { distance, world }
    }
}

impl From<(f64, models::World)> for WorldDistanceOptions {
    fn from(value: (f64, models::World)) -> Self {
        let value0 = value.0;
        let value1 = value.1;
        Self {
            distance: value0,
            world: value1,
        }
    }
}

/// Wire request for `World.generate` with its payload fields.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldGenerateOptions {
    /// The world to bake.
    pub world: models::World,
    /// The bake options.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub options: Option<models::BakeOptions>,
}

impl WorldGenerateOptions {
    /// Creates options with its required fields populated.
    pub fn new(world: models::World) -> Self {
        Self {
            world,
            ..Self::default()
        }
    }
}

impl From<models::World> for WorldGenerateOptions {
    fn from(value: models::World) -> Self {
        Self {
            world: value,
            ..Self::default()
        }
    }
}

impl From<(models::World,)> for WorldGenerateOptions {
    fn from(value: (models::World,)) -> Self {
        Self {
            world: value.0,
            ..Self::default()
        }
    }
}

/// A world inspection request.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldOptions {
    /// The world to inspect.
    pub world: models::World,
}

impl WorldOptions {
    /// Creates options with its required fields populated.
    pub fn new(world: models::World) -> Self {
        Self { world }
    }
}

impl From<models::World> for WorldOptions {
    fn from(value: models::World) -> Self {
        Self { world: value }
    }
}

impl From<(models::World,)> for WorldOptions {
    fn from(value: (models::World,)) -> Self {
        Self { world: value.0 }
    }
}

/// A world active-selection query at a time.
#[derive(Clone, Debug, Default, Serialize)]
#[serde(rename_all = "camelCase")]
pub struct WorldTimeOptions {
    /// The world to inspect.
    pub world: models::World,
    /// The query time in milliseconds (any time when omitted).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub time: Option<f64>,
}

impl WorldTimeOptions {
    /// Creates options with its required fields populated.
    pub fn new(world: models::World) -> Self {
        Self {
            world,
            ..Self::default()
        }
    }
}

impl From<models::World> for WorldTimeOptions {
    fn from(value: models::World) -> Self {
        Self {
            world: value,
            ..Self::default()
        }
    }
}

impl From<(models::World,)> for WorldTimeOptions {
    fn from(value: (models::World,)) -> Self {
        Self {
            world: value.0,
            ..Self::default()
        }
    }
}

/// Global options for a Generator runtime.
#[derive(Clone, Debug, Default, Serialize)]
pub struct GeneratorOptions {
    /// The shared generator context options.
    #[serde(flatten)]
    pub context: GeneratorContextOptions,
    /// Optional transport configuration value.
    #[serde(skip)]
    pub configuration: Option<serde_json::Value>,
}

impl GeneratorOptions {
    /// Creates generator options with the given storyboard resolution.
    pub fn with_size(width: f64, height: f64) -> Self {
        let mut options = Self::default();
        options.context.width = Some(width);
        options.context.height = Some(height);
        options
    }
}

impl From<f64> for GeneratorOptions {
    fn from(width: f64) -> Self {
        Self::with_size(width, 480.0)
    }
}

impl From<(f64, f64)> for GeneratorOptions {
    fn from((width, height): (f64, f64)) -> Self {
        Self::with_size(width, height)
    }
}

impl From<GeneratorContextOptions> for GeneratorOptions {
    fn from(context: GeneratorContextOptions) -> Self {
        Self {
            context,
            configuration: None,
        }
    }
}

/// The abstract `Line2d` scene-object operations shared by its subclasses.
pub trait Line2dOps: Sprite2dOps {
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    fn create(options: impl Into<Line2dCreateOptions>) -> Result<models::Node2d, Error> {
        let options: Line2dCreateOptions = options.into();
        crate::Client::line2d_create(models::Line2dCreateRequest {
            texture_path: options.texture_path,
            origin: options.origin.map(Some),
            bitmap_size: options.bitmap_size.map(Some),
            name: Some(options.name),
        })
    }
}

/// The abstract `Line3d` scene-object operations shared by its subclasses.
pub trait Line3dOps: Sprite3dOps {
    /// Create a 3D line node referencing a line texture with optional origin and bitmap size.
    fn create(options: impl Into<Line3dCreateOptions>) -> Result<models::Node3d, Error> {
        let options: Line3dCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Line3d.create"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    fn create_ex(options: impl Into<Line3dExCreateOptions>) -> Result<models::Node3d, Error> {
        let options: Line3dExCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Line3d.createEx"));
        }
        crate::client::call::<models::Node3d>(request)
    }
}

/// The abstract `Mesh2d` scene-object operations shared by its subclasses.
pub trait Mesh2dOps: Sprite2dOps {
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    fn create(options: impl Into<Mesh2dCreateOptions>) -> Result<models::Node2d, Error> {
        let options: Mesh2dCreateOptions = options.into();
        crate::Client::mesh2d_create(models::Mesh2dCreateRequest {
            name: options.name.map(Some),
            texture_path: options.texture_path.map(Some),
            origin: options.origin.map(Some),
            bitmap_size: options.bitmap_size.map(Some),
        })
    }
}

/// The abstract `Mesh3d` scene-object operations shared by its subclasses.
pub trait Mesh3dOps: Sprite3dOps {
    /// Create a 3D mesh node with optional name, texture, origin and bitmap size.
    fn create(options: impl Into<Mesh3dCreateOptions>) -> Result<models::Node3d, Error> {
        let options: Mesh3dCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Mesh3d.create"));
        }
        crate::client::call::<models::Node3d>(request)
    }
}

/// The abstract `Node2d` scene-object operations shared by its subclasses.
pub trait Node2dOps: Object2dOps {
    /// Create an empty 2D group node with an optional name and layer.
    fn create(options: impl Into<Node2dCreateOptions>) -> Result<models::Node2d, Error> {
        let options: Node2dCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Node2d.create"));
        }
        crate::client::call::<models::Node2d>(request)
    }

    /// Return the 2D node subtree's keyframed time span.
    fn time_range(
        options: impl Into<Node2dTimeRangeOptions>,
    ) -> Result<models::TimeRangeResult, Error> {
        let options: Node2dTimeRangeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Node2d.timeRange"));
        }
        crate::client::call::<models::TimeRangeResult>(request)
    }
}

/// The abstract `Node3d` scene-object operations shared by its subclasses.
pub trait Node3dOps: Object3dOps {
    /// Create an empty 3D group node with an optional name and layer.
    fn create(options: impl Into<Node3dCreateOptions>) -> Result<models::Node3d, Error> {
        let options: Node3dCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Node3d.create"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Return the 3D node subtree's keyframed time span.
    fn time_range(
        options: impl Into<Node3dTimeRangeOptions>,
    ) -> Result<models::TimeRangeResult, Error> {
        let options: Node3dTimeRangeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Node3d.timeRange"));
        }
        crate::client::call::<models::TimeRangeResult>(request)
    }
}

/// The abstract `Object2d` scene-object operations shared by its subclasses.
pub trait Object2dOps {
    /// Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
    fn add_child(options: impl Into<Node2dAddChildOptions>) -> Result<models::Node2d, Error> {
        let options: Node2dAddChildOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object2d.addChild"));
        }
        crate::client::call::<models::Node2d>(request)
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.
    fn add_children(options: impl Into<Node2dAddChildrenOptions>) -> Result<models::Node2d, Error> {
        let options: Node2dAddChildrenOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object2d.addChildren"));
        }
        crate::client::call::<models::Node2d>(request)
    }

    /// Sample a 2D object node's transform, opacity and color state at a time.
    fn state_at(options: impl Into<Object2dStateOptions>) -> Result<models::Object2dState, Error> {
        let options: Object2dStateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object2d.stateAt"));
        }
        crate::client::call::<models::Object2dState>(request)
    }
}

/// The abstract `Object3d` scene-object operations shared by its subclasses.
pub trait Object3dOps {
    /// Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.
    fn add_child(options: impl Into<Node3dAddChildOptions>) -> Result<models::Node3d, Error> {
        let options: Node3dAddChildOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object3d.addChild"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.
    fn add_children(options: impl Into<Node3dAddChildrenOptions>) -> Result<models::Node3d, Error> {
        let options: Node3dAddChildrenOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object3d.addChildren"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Parse a glTF binary or text mesh into a 3D mesh node.
    fn parse_gltf(options: impl Into<ParseBytesOptions>) -> Result<models::Node3d, Error> {
        let options: ParseBytesOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object3d.parseGltf"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Parse Wavefront OBJ text into a 3D mesh node.
    fn parse_obj(options: impl Into<ParseObjOptions>) -> Result<models::Node3d, Error> {
        let options: ParseObjOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object3d.parseObj"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Parse binary or text STL mesh data into a 3D mesh node.
    fn parse_stl(options: impl Into<ParseBytesOptions>) -> Result<models::Node3d, Error> {
        let options: ParseBytesOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object3d.parseStl"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Apply a rotation-flip operation to a sampled 3D object state.
    fn rotation_flip(
        options: impl Into<Object3dRotationFlipOptions>,
    ) -> Result<models::Object3dState, Error> {
        let options: Object3dRotationFlipOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object3d.rotationFlip"));
        }
        crate::client::call::<models::Object3dState>(request)
    }

    /// Sample a 3D object node's world transform, opacity and depth state at a time.
    fn state_at(options: impl Into<Object3dStateOptions>) -> Result<models::Object3dState, Error> {
        let options: Object3dStateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Object3d.stateAt"));
        }
        crate::client::call::<models::Object3dState>(request)
    }
}

/// The abstract `Sprite2d` scene-object operations shared by its subclasses.
pub trait Sprite2dOps: Object2dOps {}

/// The abstract `Sprite3d` scene-object operations shared by its subclasses.
pub trait Sprite3dOps: Object3dOps {}

/// The abstract `Triangle2d` scene-object operations shared by its subclasses.
pub trait Triangle2dOps: Sprite2dOps {
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    fn create(options: impl Into<Triangle2dCreateOptions>) -> Result<models::Node2d, Error> {
        let options: Triangle2dCreateOptions = options.into();
        crate::Client::triangle2d_create(models::Triangle2dCreateRequest {
            texture_path: options.texture_path,
            origin: options.origin.map(Some),
            bitmap_size: options.bitmap_size.map(Some),
            name: Some(options.name),
        })
    }
}

/// The abstract `Triangle3d` scene-object operations shared by its subclasses.
pub trait Triangle3dOps: Sprite3dOps {
    /// Create a 3D triangle node with optional texture, origin and bitmap size.
    fn create(options: impl Into<Triangle3dCreateOptions>) -> Result<models::Node3d, Error> {
        let options: Triangle3dCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Triangle3d.create"));
        }
        crate::client::call::<models::Node3d>(request)
    }
}

/// The stateless osb_client `Beatmap` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Beatmap;

impl Beatmap {
    /// Return the beat duration in milliseconds from the timing point active at a time.
    pub fn beat_duration_at(options: impl Into<BeatmapTimeOptions>) -> Result<f64, Error> {
        let options: BeatmapTimeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.beatDurationAt"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the beats per minute from the timing point active at a time.
    pub fn bpm_at(options: impl Into<BeatmapTimeOptions>) -> Result<f64, Error> {
        let options: BeatmapTimeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.bpmAt"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the control point active at a time, or no result when none applies.
    pub fn control_point_at(
        options: impl Into<BeatmapTimeOptions>,
    ) -> Result<models::OptionalControlPointResult, Error> {
        let options: BeatmapTimeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.controlPointAt"));
        }
        crate::client::call::<models::OptionalControlPointResult>(request)
    }

    /// Return every timing and inherited control point in playback order.
    pub fn control_points(
        options: impl Into<BeatmapValueOptions>,
    ) -> Result<models::ControlPointsResult, Error> {
        let options: BeatmapValueOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.controlPoints"));
        }
        crate::client::call::<models::ControlPointsResult>(request)
    }

    /// Scale a difficulty setting between min, mid and max across difficulty 0..10.
    pub fn difficulty_range(options: impl Into<DifficultyRangeOptions>) -> Result<f64, Error> {
        let options: DifficultyRangeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.difficultyRange"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the number of hit objects in the beatmap.
    pub fn hit_object_count(options: impl Into<BeatmapValueOptions>) -> Result<f64, Error> {
        let options: BeatmapValueOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.hitObjectCount"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the beatmap's hit objects with their geometry, timing and sample data.
    pub fn hit_objects(
        options: impl Into<BeatmapValueOptions>,
    ) -> Result<models::HitObjectsResult, Error> {
        let options: BeatmapValueOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.hitObjects"));
        }
        crate::client::call::<models::HitObjectsResult>(request)
    }

    /// Return the beatmap's metadata, timing points and hit objects.
    pub fn info(options: impl Into<BeatmapValueOptions>) -> Result<models::Beatmap, Error> {
        let options: BeatmapValueOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.info"));
        }
        crate::client::call::<models::Beatmap>(request)
    }

    /// Return the red (uninherited) timing point active at a time.
    pub fn timing_point_at(
        options: impl Into<BeatmapTimeOptions>,
    ) -> Result<models::ControlPoint, Error> {
        let options: BeatmapTimeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.timingPointAt"));
        }
        crate::client::call::<models::ControlPoint>(request)
    }

    /// Return all red timing points in the beatmap.
    pub fn timing_points(
        options: impl Into<BeatmapValueOptions>,
    ) -> Result<models::TimingPointsResult, Error> {
        let options: BeatmapValueOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.timingPoints"));
        }
        crate::client::call::<models::TimingPointsResult>(request)
    }

    /// Generate snap ticks across a time range using the beatmap's timing points.
    pub fn timing_ticks(
        options: impl Into<TimingTickOptions>,
    ) -> Result<models::TimingTicksResult, Error> {
        let options: TimingTickOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Beatmap.timingTicks"));
        }
        crate::client::call::<models::TimingTicksResult>(request)
    }
}

/// The stateless osb_client `Camera2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Camera2d;

impl Camera2d {
    /// Create an empty 2D camera value to add to a world.
    pub fn create() -> Result<models::Camera2d, Error> {
        let request = json!({ "op": "Camera2d.create" });
        crate::client::call::<models::Camera2d>(request)
    }

    /// Sample a 2D camera's position, zoom and rotation at a time.
    pub fn state_at(
        options: impl Into<Camera2dStateOptions>,
    ) -> Result<models::Camera2dState, Error> {
        let options: Camera2dStateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Camera2d.stateAt"));
        }
        crate::client::call::<models::Camera2dState>(request)
    }
}

/// The stateless osb_client `Camera3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Camera3d;

impl Camera3d {
    /// Create an empty 3D camera value of the requested kind.
    pub fn create(options: impl Into<Camera3dCreateOptions>) -> Result<models::Camera3d, Error> {
        let options: Camera3dCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Camera3d.create"));
        }
        crate::client::call::<models::Camera3d>(request)
    }

    /// Linearize a normalized device depth value through the camera's clip planes.
    pub fn linearize_z(options: impl Into<Camera3dLinearizeZOptions>) -> Result<f64, Error> {
        let options: Camera3dLinearizeZOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Camera3d.linearizeZ"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Evaluate the camera's near/far distance fade opacity at a depth.
    pub fn opacity_at(options: impl Into<Camera3dOpacityAtOptions>) -> Result<f64, Error> {
        let options: Camera3dOpacityAtOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Camera3d.opacityAt"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Sample a 3D camera's projection and view state at a time.
    pub fn state_at(
        options: impl Into<Camera3dStateOptions>,
    ) -> Result<models::Camera3dState, Error> {
        let options: Camera3dStateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Camera3d.stateAt"));
        }
        crate::client::call::<models::Camera3dState>(request)
    }

    /// Project a 3D point through the camera into screen-space x, y, depth and w.
    pub fn to_screen_space(
        options: impl Into<Camera3dToScreenSpaceOptions>,
    ) -> Result<models::Vector4, Error> {
        let options: Camera3dToScreenSpaceOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Camera3d.toScreenSpace"));
        }
        crate::client::call::<models::Vector4>(request)
    }
}

/// The stateless osb_client `Color` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Color;

impl Color {
    /// Rotate a color's HSL hue by the given angle in degrees.
    pub fn adjust_hue(options: impl Into<ColorAdjustHueOptions>) -> Result<models::Color4, Error> {
        let options: ColorAdjustHueOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.adjustHue"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Apply a named color operation to a single color.
    pub fn apply(options: impl Into<ColorApplyOptions>) -> Result<models::Color4, Error> {
        let options: ColorApplyOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.apply"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Apply a named color operation to every keyframe in a color channel.
    pub fn apply_channel(
        options: impl Into<ColorApplyChannelOptions>,
    ) -> Result<models::Channel2d, Error> {
        let options: ColorApplyChannelOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.applyChannel"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Channel2d>(value)?)
    }

    /// Dispatch a raw color helper by name.
    pub fn call(options: impl Into<HelperOptions>) -> Result<serde_json::Value, Error> {
        let options: HelperOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.call"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Return the color with its HSL hue rotated by 180 degrees.
    pub fn complement(options: impl Into<ColorComplementOptions>) -> Result<models::Color4, Error> {
        let options: ColorComplementOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.complement"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Reduce a color's HSL lightness by the given amount.
    pub fn darken(options: impl Into<ColorDarkenOptions>) -> Result<models::Color4, Error> {
        let options: ColorDarkenOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.darken"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Reduce a color's HSL saturation by the given amount.
    pub fn desaturate(options: impl Into<ColorDesaturateOptions>) -> Result<models::Color4, Error> {
        let options: ColorDesaturateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.desaturate"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Set a color's alpha channel to the given alpha value.
    pub fn fade(options: impl Into<ColorFadeOptions>) -> Result<models::Color4, Error> {
        let options: ColorFadeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.fade"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Raise a color's alpha channel by the given amount.
    pub fn fade_in(options: impl Into<ColorFadeInOptions>) -> Result<models::Color4, Error> {
        let options: ColorFadeInOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.fadeIn"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Lower a color's alpha channel by the given amount.
    pub fn fade_out(options: impl Into<ColorFadeOutOptions>) -> Result<models::Color4, Error> {
        let options: ColorFadeOutOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.fadeOut"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
    pub fn from_space(options: impl Into<ColorFromSpaceOptions>) -> Result<models::Color4, Error> {
        let options: ColorFromSpaceOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.fromSpace"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Sample a multi-stop gradient at a normalized time in the chosen color space.
    pub fn gradient(options: impl Into<ColorGradientOptions>) -> Result<models::Color4, Error> {
        let options: ColorGradientOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.gradient"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Build a color keyframe channel by sampling a gradient across a time range.
    pub fn gradient_channel(
        options: impl Into<ColorGradientChannelOptions>,
    ) -> Result<models::Channel2d, Error> {
        let options: ColorGradientChannelOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.gradientChannel"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Channel2d>(value)?)
    }

    /// Drop HSL saturation to zero while preserving lightness and alpha.
    pub fn grayscale(options: impl Into<ColorGrayscaleOptions>) -> Result<models::Color4, Error> {
        let options: ColorGrayscaleOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.grayscale"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Invert RGB channels while keeping alpha unchanged.
    pub fn invert(options: impl Into<ColorInvertOptions>) -> Result<models::Color4, Error> {
        let options: ColorInvertOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.invert"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Raise a color's HSL lightness by the given amount.
    pub fn lighten(options: impl Into<ColorLightenOptions>) -> Result<models::Color4, Error> {
        let options: ColorLightenOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.lighten"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Blend two colors using a weighted mix that accounts for alpha.
    pub fn mix(options: impl Into<ColorMixOptions>) -> Result<models::Color4, Error> {
        let options: ColorMixOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.mix"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
    pub fn offset(options: impl Into<ColorOffsetOptions>) -> Result<models::Color4, Error> {
        let options: ColorOffsetOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.offset"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Offset every keyframe in a color channel by a per-component delta.
    pub fn offset_channel(
        options: impl Into<ColorOffsetChannelOptions>,
    ) -> Result<models::Channel2d, Error> {
        let options: ColorOffsetChannelOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.offsetChannel"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Channel2d>(value)?)
    }

    /// Increase a color's alpha channel by the given amount.
    pub fn opacify(options: impl Into<ColorOpacifyOptions>) -> Result<models::Color4, Error> {
        let options: ColorOpacifyOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.opacify"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    pub fn randomize(options: impl Into<ColorRandomizeOptions>) -> Result<models::Color4, Error> {
        let options: ColorRandomizeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.randomize"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    pub fn randomize_channel(
        options: impl Into<ColorRandomizeChannelOptions>,
    ) -> Result<models::Channel2d, Error> {
        let options: ColorRandomizeChannelOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.randomizeChannel"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Channel2d>(value)?)
    }

    /// Rotate a color's HSL hue by the given angle in degrees.
    pub fn rotate_hue(options: impl Into<ColorRotateHueOptions>) -> Result<models::Color4, Error> {
        let options: ColorRotateHueOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.rotateHue"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Raise a color's HSL saturation by the given amount.
    pub fn saturate(options: impl Into<ColorSaturateOptions>) -> Result<models::Color4, Error> {
        let options: ColorSaturateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.saturate"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Multiply a color's components by a per-component factor in the chosen color space.
    pub fn scale(options: impl Into<ColorScaleOptions>) -> Result<models::Color4, Error> {
        let options: ColorScaleOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.scale"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Multiply every keyframe of a color channel by a per-component factor.
    pub fn scale_channel(
        options: impl Into<ColorScaleChannelOptions>,
    ) -> Result<models::Channel2d, Error> {
        let options: ColorScaleChannelOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.scaleChannel"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Channel2d>(value)?)
    }

    /// Replace one component of a color in the chosen color space.
    pub fn set_component(
        options: impl Into<ColorSetComponentOptions>,
    ) -> Result<models::Color4, Error> {
        let options: ColorSetComponentOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.setComponent"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Mix a color toward black by the given weight.
    pub fn shade(options: impl Into<ColorShadeOptions>) -> Result<models::Color4, Error> {
        let options: ColorShadeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.shade"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Mix a color toward white by the given weight.
    pub fn tint(options: impl Into<ColorTintOptions>) -> Result<models::Color4, Error> {
        let options: ColorTintOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.tint"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Convert a color to an (x, y, z, w) tuple in the chosen color space.
    pub fn to_space(options: impl Into<ColorToSpaceOptions>) -> Result<serde_json::Value, Error> {
        let options: ColorToSpaceOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.toSpace"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Decrease a color's alpha channel by the given amount.
    pub fn transparentize(
        options: impl Into<ColorTransparentizeOptions>,
    ) -> Result<models::Color4, Error> {
        let options: ColorTransparentizeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.transparentize"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Return a color with its alpha channel set to the given value.
    pub fn with_alpha(options: impl Into<ColorWithAlphaOptions>) -> Result<models::Color4, Error> {
        let options: ColorWithAlphaOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Color.withAlpha"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }
}

/// The stateless osb_client `Command` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Command;

impl Command {
    /// Snap command times to a beat grid and quantize scalar values to a step.
    pub fn align_commands(
        options: impl Into<CommandAlignCommandsOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandAlignCommandsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.alignCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Re-ease command spans using a cubic-bezier control curve.
    pub fn apply_bezier(
        options: impl Into<CommandApplyBezierOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandApplyBezierOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.applyBezier"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Re-ease command spans using the requested easing function.
    pub fn apply_easing(
        options: impl Into<CommandApplyEasingOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandApplyEasingOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.applyEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Dispatch a raw storyboard command helper by name.
    pub fn call(
        options: impl Into<HelperOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: HelperOptions = options.into();
        helper_command_list("Command.call", options)
    }

    /// Clone a command set several times, shifting each copy by an offset in milliseconds.
    pub fn duplicate_commands(
        options: impl Into<CommandDuplicateCommandsOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandDuplicateCommandsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.duplicateCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Keep only commands matching the kind or time range.
    pub fn filter_commands(
        options: impl Into<CommandFilterCommandsOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandFilterCommandsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.filterCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Collapse commands to a single constant span using the chosen flatten mode.
    pub fn flatten_commands(
        options: impl Into<CommandFlattenCommandsOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandFlattenCommandsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.flattenCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Map scalar command values through a scale and offset transform.
    pub fn map_commands(
        options: impl Into<CommandMapCommandsOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandMapCommandsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.mapCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Merge adjacent continuous commands of the same kind within a tolerance.
    pub fn merge_commands(
        options: impl Into<CommandMergeCommandsOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandMergeCommandsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.mergeCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Round command times and scalar values to the requested steps.
    pub fn quantize_commands(
        options: impl Into<CommandQuantizeCommandsOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandQuantizeCommandsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.quantizeCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Add seeded jitter to command endpoint values within a range.
    pub fn randomize_commands(
        options: impl Into<CommandRandomizeCommandsOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandRandomizeCommandsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.randomizeCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Remove commands matching the kind or time range.
    pub fn remove_commands(
        options: impl Into<CommandRemoveCommandsOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandRemoveCommandsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.removeCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Reverse command order and values in time about a span.
    pub fn reverse_commands(
        options: impl Into<CommandReverseCommandsOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandReverseCommandsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.reverseCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Scale command times about an anchor by a factor.
    pub fn scale_commands(
        options: impl Into<CommandScaleCommandsOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandScaleCommandsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.scaleCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Select commands matching a kind and/or time range without mutating the input.
    pub fn select_commands(
        options: impl Into<CommandSelectCommandsOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandSelectCommandsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.selectCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Set the easing function on every command in the set.
    pub fn set_easing(
        options: impl Into<CommandSetEasingOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandSetEasingOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.setEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Shift every command's start and end time by a delta in milliseconds.
    pub fn shift_commands(
        options: impl Into<CommandShiftCommandsOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandShiftCommandsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.shiftCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }

    /// Split commands spanning a time into two linear pieces.
    pub fn split_commands(
        options: impl Into<CommandSplitCommandsOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: CommandSplitCommandsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Command.splitCommands"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::StoryboardCommand>>(
            value,
        )?)
    }
}

/// The stateless osb_client `ControlPoint` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct ControlPoint;

impl ControlPoint {
    /// Return the control point's effective beats per minute.
    pub fn bpm(options: impl Into<ControlPointValueOptions>) -> Result<f64, Error> {
        let options: ControlPointValueOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("ControlPoint.bpm"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return whether the control point is inherited rather than a red timing point.
    pub fn is_inherited(options: impl Into<ControlPointValueOptions>) -> Result<bool, Error> {
        let options: ControlPointValueOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("ControlPoint.isInherited"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<bool>(value)?)
    }
}

/// The stateless osb_client `Core` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Core;

impl Core {
    /// Evaluate a named easing function at a normalized time in 0..1.
    pub fn apply_easing(options: impl Into<ApplyEasingOptions>) -> Result<f64, Error> {
        let options: ApplyEasingOptions = options.into();
        crate::Client::apply_easing(options.easing, options.t)
    }

    /// Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
    pub fn easing_value(options: impl Into<EasingValueOptions>) -> Result<f64, Error> {
        let options: EasingValueOptions = options.into();
        crate::Client::easing_value(options.t, options.easing, options.cubic_bezier)
    }

    /// Return the anchor offset vector for an osu! origin at the given image size.
    pub fn get_origin_vector(
        options: impl Into<GetOriginVectorOptions>,
    ) -> Result<models::Vector2, Error> {
        let options: GetOriginVectorOptions = options.into();
        crate::Client::get_origin_vector(options.origin, options.width, options.height)
    }

    /// Check whether a rotated sprite's bounds intersect the screen.
    pub fn in_screen_bounds(options: impl Into<InScreenBoundsOptions>) -> Result<bool, Error> {
        let options: InScreenBoundsOptions = options.into();
        crate::Client::in_screen_bounds(
            options.position,
            options.size,
            options.rotation,
            options.origin,
        )
    }

    /// Return the native osbTK engine version string.
    pub fn version() -> Result<String, Error> {
        crate::Client::version()
    }
}

/// The stateless osb_client `Curve` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Curve;

impl Curve {
    /// Sample points along a circular arc defined by center, radius and sweep angle.
    pub fn arc(options: impl Into<ArcOptions>) -> Result<models::PointListResult, Error> {
        let options: ArcOptions = options.into();
        crate::Client::curve_arc(
            options.center,
            options.radius,
            options.start_angle,
            options.sweep_angle,
            options.count.unwrap_or(64).max(0) as usize,
        )
    }

    /// Combine two closed contours with a boolean polygon operation.
    pub fn boolean(options: impl Into<BooleanOptions>) -> Result<models::ContourListResult, Error> {
        let options: BooleanOptions = options.into();
        crate::Client::curve_boolean(options.subject, options.clip, options.operation)
    }

    /// Return the axis-aligned bounding box of a curve or polyline.
    pub fn bounding_box(options: impl Into<CurveOptions>) -> Result<models::Box2, Error> {
        let options: CurveOptions = options.into();
        crate::Client::curve_bounding_box(options.curve)
    }

    /// Return the signed curvature of the curve at parameter t.
    pub fn curvature(options: impl Into<CurvePointOptions>) -> Result<f64, Error> {
        let options: CurvePointOptions = options.into();
        crate::Client::curve_curvature(options.curve, options.t)
    }

    /// Return the shortest distance from a point to the curve.
    pub fn distance_to(options: impl Into<CurveDistanceOptions>) -> Result<f64, Error> {
        let options: CurveDistanceOptions = options.into();
        crate::Client::curve_distance_to(options.curve, options.point)
    }

    /// Sample points around an ellipse defined by center and radii.
    pub fn ellipse(options: impl Into<EllipseOptions>) -> Result<models::PointListResult, Error> {
        let options: EllipseOptions = options.into();
        crate::Client::curve_ellipse(
            options.center,
            options.radius_x,
            options.radius_y,
            options.count.unwrap_or(64).max(0) as usize,
        )
    }

    /// Fit cubic Bezier segments to a polyline within a tolerance.
    pub fn fit(options: impl Into<FitOptions>) -> Result<models::FitResult, Error> {
        let options: FitOptions = options.into();
        crate::Client::curve_fit(options.points, options.tolerance)
    }

    /// Flatten a curve into a polyline of points.
    pub fn flatten(options: impl Into<CurveOptions>) -> Result<models::PointListResult, Error> {
        let options: CurveOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Curve.flatten"));
        }
        crate::client::call::<models::PointListResult>(request)
    }

    /// Return the arc length of the curve.
    pub fn length(options: impl Into<CurveOptions>) -> Result<f64, Error> {
        let options: CurveOptions = options.into();
        crate::Client::curve_length(options.curve)
    }

    /// Return the intersection of two line segments, or null when they do not cross.
    pub fn line_intersect(
        options: impl Into<LineIntersectOptions>,
    ) -> Result<models::OptionalPointResult, Error> {
        let options: LineIntersectOptions = options.into();
        crate::Client::line_intersect(options.a1, options.a2, options.b1, options.b2)
    }

    /// Return the unit normal vector at parameter t.
    pub fn normal(options: impl Into<CurvePointOptions>) -> Result<models::Vector2, Error> {
        let options: CurvePointOptions = options.into();
        crate::Client::curve_normal(options.curve, options.t)
    }

    /// Offset a curve along its normal by a distance.
    pub fn offset(
        options: impl Into<CurveOffsetOptions>,
    ) -> Result<models::PointListResult, Error> {
        let options: CurveOffsetOptions = options.into();
        crate::Client::curve_offset(options.curve, options.distance)
    }

    /// Evaluate the curve at t parametrically or by arc length.
    pub fn point(options: impl Into<CurvePointOptions>) -> Result<models::Vector2, Error> {
        let options: CurvePointOptions = options.into();
        crate::Client::curve_point(
            options.curve,
            options.t,
            options.by_arc_length.unwrap_or(false),
        )
    }

    /// Sample evenly spaced points along the curve.
    pub fn sample(
        options: impl Into<CurveSampleOptions>,
    ) -> Result<models::PointListResult, Error> {
        let options: CurveSampleOptions = options.into();
        crate::Client::curve_sample(
            options.curve,
            options.count as usize,
            options.by_arc_length.unwrap_or(false),
        )
    }

    /// Build the closed outline of a stroked polyline with the given width.
    pub fn stroke(options: impl Into<StrokeOptions>) -> Result<models::PointListResult, Error> {
        let options: StrokeOptions = options.into();
        crate::Client::curve_stroke(
            options.points,
            options.width,
            options.closed.unwrap_or(false),
        )
    }

    /// Return the unit tangent vector at parameter t.
    pub fn tangent(options: impl Into<CurvePointOptions>) -> Result<models::Vector2, Error> {
        let options: CurvePointOptions = options.into();
        crate::Client::curve_tangent(options.curve, options.t)
    }
}

/// The stateless osb_client `Diagnostics` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Diagnostics;

impl Diagnostics {
    /// Diagnose a beatmap model for timing, structure and metadata issues.
    pub fn diagnose_beatmap(
        options: impl Into<DiagnoseBeatmapOptions>,
    ) -> Result<models::DiagnosticReport, Error> {
        let options: DiagnoseBeatmapOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Diagnostics.diagnoseBeatmap"));
        }
        crate::client::call::<models::DiagnosticReport>(request)
    }

    /// Diagnose .osb storyboard text for parse and authoring issues.
    pub fn diagnose_osb(
        options: impl Into<TextRequestOptions>,
    ) -> Result<models::DiagnosticReport, Error> {
        let options: TextRequestOptions = options.into();
        crate::Client::diagnose_osb(&options.text)
    }

    /// Diagnose .osu beatmap text for timing and structure issues.
    pub fn diagnose_osu(
        options: impl Into<TextRequestOptions>,
    ) -> Result<models::DiagnosticReport, Error> {
        let options: TextRequestOptions = options.into();
        crate::Client::diagnose_osu(&options.text)
    }

    /// Diagnose a storyboard model for command, timing and overlap issues.
    pub fn diagnose_storyboard(
        options: impl Into<DiagnoseStoryboardOptions>,
    ) -> Result<models::DiagnosticReport, Error> {
        let options: DiagnoseStoryboardOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Diagnostics.diagnoseStoryboard"));
        }
        crate::client::call::<models::DiagnosticReport>(request)
    }
}

/// The stateless osb_client `Easing` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Easing;

impl Easing {
    /// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
    pub fn amplify_bezier(options: impl Into<EasingAmplifyBezierOptions>) -> Result<f64, Error> {
        let options: EasingAmplifyBezierOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.amplifyBezier"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
    pub fn amplify_easing(options: impl Into<EasingAmplifyEasingOptions>) -> Result<f64, Error> {
        let options: EasingAmplifyEasingOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.amplifyEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Evaluate a cubic-bezier easing curve at normalized time t.
    pub fn bezier_value(options: impl Into<EasingBezierValueOptions>) -> Result<f64, Error> {
        let options: EasingBezierValueOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.bezierValue"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Blend the outputs of two easing functions by an amount in 0..1.
    pub fn blend_easing(options: impl Into<EasingBlendEasingOptions>) -> Result<f64, Error> {
        let options: EasingBlendEasingOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.blendEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Dispatch a raw easing helper by name.
    pub fn call(options: impl Into<HelperOptions>) -> Result<serde_json::Value, Error> {
        let options: HelperOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.call"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Compose two easing functions as outer(inner(t)).
    pub fn compose_easing(options: impl Into<EasingComposeEasingOptions>) -> Result<f64, Error> {
        let options: EasingComposeEasingOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.composeEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
    pub fn mirror_easing(options: impl Into<EasingMirrorEasingOptions>) -> Result<f64, Error> {
        let options: EasingMirrorEasingOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.mirrorEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Run an easing forward over the first half and backward over the second.
    pub fn ping_pong_easing(options: impl Into<EasingPingPongEasingOptions>) -> Result<f64, Error> {
        let options: EasingPingPongEasingOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.pingPongEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Evaluate a piecewise easing remap defined by segments.
    pub fn remap_easing(options: impl Into<EasingRemapEasingOptions>) -> Result<f64, Error> {
        let options: EasingRemapEasingOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.remapEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Tile an easing function a number of times across normalized time.
    pub fn repeat_easing(options: impl Into<EasingRepeatEasingOptions>) -> Result<f64, Error> {
        let options: EasingRepeatEasingOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.repeatEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Time-reverse an easing function while keeping the endpoints fixed.
    pub fn reverse_easing(options: impl Into<EasingReverseEasingOptions>) -> Result<f64, Error> {
        let options: EasingReverseEasingOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.reverseEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Sample a cubic-bezier easing curve into a list of values.
    pub fn sample_bezier(
        options: impl Into<EasingSampleBezierOptions>,
    ) -> Result<serde_json::Value, Error> {
        let options: EasingSampleBezierOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.sampleBezier"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Sample a named easing function into a list of evenly spaced values.
    pub fn sample_easing(
        options: impl Into<EasingSampleEasingOptions>,
    ) -> Result<serde_json::Value, Error> {
        let options: EasingSampleEasingOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.sampleEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Return the stagger offset for an element index and step.
    pub fn stagger_easing(options: impl Into<EasingStaggerEasingOptions>) -> Result<f64, Error> {
        let options: EasingStaggerEasingOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.staggerEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Evaluate an easing over a subrange by remapping normalized time before applying it.
    pub fn stretch_easing(options: impl Into<EasingStretchEasingOptions>) -> Result<f64, Error> {
        let options: EasingStretchEasingOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Easing.stretchEasing"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }
}

/// The stateless osb_client `Helpers` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Helpers;

impl Helpers {
    /// Dispatch a shared motion-graphics helper by name with a raw input object.
    pub fn call(options: impl Into<HelperOptions>) -> Result<serde_json::Value, Error> {
        let options: HelperOptions = options.into();
        helper("Helpers.call", options)
    }

    /// Dispatch a storyboard command helper such as select, shift or merge by name.
    pub fn commands(
        options: impl Into<HelperOptions>,
    ) -> Result<Vec<models::StoryboardCommand>, Error> {
        let options: HelperOptions = options.into();
        helper_command_list("Helpers.commands", options)
    }

    /// Dispatch a keyframe channel helper such as flatten, scale or align by name.
    pub fn keyframes(options: impl Into<HelperOptions>) -> Result<serde_json::Value, Error> {
        let options: HelperOptions = options.into();
        helper("Helpers.keyframes", options)
    }
}

/// The stateless osb_client `IO` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct IO;

impl IO {
    /// Copy a file from one path to another.
    pub fn copy(options: impl Into<IoTransferOptions>) -> Result<(), Error> {
        let options: IoTransferOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.copy"));
        }
        let _ = crate::client::call::<serde_json::Value>(request)?;
        Ok(())
    }

    /// Create a directory and any missing parents.
    pub fn create_dir_all(options: impl Into<PathOptions>) -> Result<(), Error> {
        let options: PathOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.createDirAll"));
        }
        let _ = crate::client::call::<serde_json::Value>(request)?;
        Ok(())
    }

    /// Detect the host environment the filesystem bridge is running in.
    pub fn environment() -> Result<String, Error> {
        let request = json!({ "op": "IO.environment" });
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<String>(value)?)
    }

    /// Whether a path exists.
    pub fn exists(options: impl Into<PathOptions>) -> Result<bool, Error> {
        let options: PathOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.exists"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<bool>(value)?)
    }

    /// Return the size of a file in bytes.
    pub fn file_size(options: impl Into<PathOptions>) -> Result<f64, Error> {
        let options: PathOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.fileSize"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Install a filesystem host from globalThis.__osbtk_io when the embedder provides one, returning the detected environment.
    pub fn install_global_host() -> Result<String, Error> {
        let request = json!({ "op": "IO.installGlobalHost" });
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<String>(value)?)
    }

    /// Whether a path is a directory.
    pub fn is_dir(options: impl Into<PathOptions>) -> Result<bool, Error> {
        let options: PathOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.isDir"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<bool>(value)?)
    }

    /// Whether a path is a regular file.
    pub fn is_file(options: impl Into<PathOptions>) -> Result<bool, Error> {
        let options: PathOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.isFile"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<bool>(value)?)
    }

    /// List a directory's entry names, sorted.
    pub fn list(options: impl Into<PathOptions>) -> Result<models::IoListResult, Error> {
        let options: PathOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.list"));
        }
        crate::client::call::<models::IoListResult>(request)
    }

    /// Read a file into a byte array.
    pub fn read(options: impl Into<PathOptions>) -> Result<models::IoReadResult, Error> {
        let options: PathOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.read"));
        }
        crate::client::call::<models::IoReadResult>(request)
    }

    /// Read a file into a UTF-8 string.
    pub fn read_string(options: impl Into<PathOptions>) -> Result<String, Error> {
        let options: PathOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.readString"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<String>(value)?)
    }

    /// Remove a directory and everything inside it.
    pub fn remove_dir_all(options: impl Into<PathOptions>) -> Result<(), Error> {
        let options: PathOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.removeDirAll"));
        }
        let _ = crate::client::call::<serde_json::Value>(request)?;
        Ok(())
    }

    /// Remove a file.
    pub fn remove_file(options: impl Into<PathOptions>) -> Result<(), Error> {
        let options: PathOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.removeFile"));
        }
        let _ = crate::client::call::<serde_json::Value>(request)?;
        Ok(())
    }

    /// Rename or move a file from one path to another.
    pub fn rename(options: impl Into<IoTransferOptions>) -> Result<(), Error> {
        let options: IoTransferOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.rename"));
        }
        let _ = crate::client::call::<serde_json::Value>(request)?;
        Ok(())
    }

    /// Write bytes to a file and return whether the content was written, the written content and resolved path.
    pub fn write(options: impl Into<IoWriteOptions>) -> Result<models::IoWriteResult, Error> {
        let options: IoWriteOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.write"));
        }
        crate::client::call::<models::IoWriteResult>(request)
    }

    /// Write a UTF-8 string to a file and return whether the content was written, the written content and resolved path.
    pub fn write_string(
        options: impl Into<IoWriteTextOptions>,
    ) -> Result<models::IoWriteTextResult, Error> {
        let options: IoWriteTextOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("IO.writeString"));
        }
        crate::client::call::<models::IoWriteTextResult>(request)
    }
}

/// The stateless osb_client `Image` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Image;

impl Image {
    /// Read an image's dimensions and format metadata from a file path.
    pub fn info(options: impl Into<PathOptions>) -> Result<models::ImageInfo, Error> {
        let options: PathOptions = options.into();
        crate::Client::image_info(&options.path)
    }

    /// Apply image filters, transforms and effects and write the result to an output path.
    pub fn process(options: impl Into<ImageProcessOptions>) -> Result<models::ImageInfo, Error> {
        let options: ImageProcessOptions = options.into();
        crate::Client::image_process(&options.path, &options.output, options.options)
    }
}

/// The stateless osb_client `ImageGen` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct ImageGen;

impl ImageGen {
    /// Pack frame images into a sprite atlas and return its frames and output metadata.
    pub fn pack_atlas(options: impl Into<AtlasOptions>) -> Result<models::AtlasResult, Error> {
        let options: AtlasOptions = options.into();
        crate::Client::pack_atlas(models::AtlasRequest {
            max_width: options.max_width,
            output: options.output,
            padding: options.padding.map(Some),
            paths: options.paths,
        })
    }

    /// Render vector shapes into an image and return its dimensions and metadata.
    pub fn render_shapes(
        options: impl Into<RenderShapesOptions>,
    ) -> Result<models::ImageInfo, Error> {
        let options: RenderShapesOptions = options.into();
        crate::Client::render_shapes(models::RenderShapesRequest {
            background: options.background.map(|value| Some(Box::new(value))),
            height: options.height,
            output: options.output,
            shapes: options.shapes,
            supersample: options.supersample.map(Some),
            width: options.width,
        })
    }
}

/// The stateless osb_client `Keyframe` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Keyframe;

impl Keyframe {
    /// Snap keyframe times to a beat grid with optional offset and subdivision.
    pub fn align_keyframes(
        options: impl Into<KeyframeAlignKeyframesOptions>,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let options: KeyframeAlignKeyframesOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.alignKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Dispatch a raw keyframe helper by name.
    pub fn call(options: impl Into<HelperOptions>) -> Result<serde_json::Value, Error> {
        let options: HelperOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.call"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
    pub fn ease_keyframes(
        options: impl Into<KeyframeEaseKeyframesOptions>,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let options: KeyframeEaseKeyframesOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.easeKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Collapse a keyframe channel to a constant value using the chosen mode.
    pub fn flatten(
        options: impl Into<KeyframeFlattenOptions>,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let options: KeyframeFlattenOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.flatten"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    pub fn loop_keyframes(
        options: impl Into<KeyframeLoopKeyframesOptions>,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let options: KeyframeLoopKeyframesOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.loopKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Blend a second keyframe channel into the first by the requested amount.
    pub fn merge_keyframes(
        options: impl Into<KeyframeMergeKeyframesOptions>,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let options: KeyframeMergeKeyframesOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.mergeKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Reflect keyframe values about a pivot value.
    pub fn mirror(
        options: impl Into<KeyframeMirrorOptions>,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let options: KeyframeMirrorOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.mirror"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Offset keyframe values by a scalar delta or a delta channel.
    pub fn offset_keyframes(
        options: impl Into<KeyframeOffsetKeyframesOptions>,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let options: KeyframeOffsetKeyframesOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.offsetKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    pub fn pulse(options: impl Into<KeyframePulseOptions>) -> Result<models::Channel2d, Error> {
        let options: KeyframePulseOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.pulse"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Channel2d>(value)?)
    }

    /// Add seeded jitter to keyframe values within the requested range and step.
    pub fn randomize(
        options: impl Into<KeyframeRandomizeOptions>,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let options: KeyframeRandomizeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.randomize"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Repeat a keyframe channel several times across a time span.
    pub fn repeat_keyframes(
        options: impl Into<KeyframeRepeatKeyframesOptions>,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let options: KeyframeRepeatKeyframesOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.repeatKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Resample a keyframe channel to a fixed time step or sample count.
    pub fn resample_keyframes(
        options: impl Into<KeyframeResampleKeyframesOptions>,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let options: KeyframeResampleKeyframesOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.resampleKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Reverse keyframe timing within a time range while preserving values.
    pub fn reverse_keyframes(
        options: impl Into<KeyframeReverseKeyframesOptions>,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let options: KeyframeReverseKeyframesOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.reverseKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Multiply keyframe values by a scaling factor.
    pub fn scale_keyframes(
        options: impl Into<KeyframeScaleKeyframesOptions>,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let options: KeyframeScaleKeyframesOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.scaleKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Generate seeded scattered 3D points around a center with a spread.
    pub fn scatter(
        options: impl Into<KeyframeScatterOptions>,
    ) -> Result<Vec<models::Vector3>, Error> {
        let options: KeyframeScatterOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.scatter"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::Vector3>>(value)?)
    }

    /// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
    pub fn simplify_keyframes(
        options: impl Into<KeyframeSimplifyKeyframesOptions>,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let options: KeyframeSimplifyKeyframesOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.simplifyKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Smooth keyframe values with a moving-average window.
    pub fn smooth_keyframes(
        options: impl Into<KeyframeSmoothKeyframesOptions>,
    ) -> Result<models::KeyframeTransformValue, Error> {
        let options: KeyframeSmoothKeyframesOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.smoothKeyframes"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::KeyframeTransformValue>(
            value,
        )?)
    }

    /// Return the stagger offset for an element index and step.
    pub fn stagger(options: impl Into<KeyframeStaggerOptions>) -> Result<f64, Error> {
        let options: KeyframeStaggerOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Keyframe.stagger"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }
}

/// The stateless osb_client `Line2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Line2d;

impl Line2d {
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    pub fn create(options: impl Into<Line2dCreateOptions>) -> Result<models::Node2d, Error> {
        <Self as Line2dOps>::create(options)
    }

    /// Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
    pub fn add_child(options: impl Into<Node2dAddChildOptions>) -> Result<models::Node2d, Error> {
        <Self as Object2dOps>::add_child(options)
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.
    pub fn add_children(
        options: impl Into<Node2dAddChildrenOptions>,
    ) -> Result<models::Node2d, Error> {
        <Self as Object2dOps>::add_children(options)
    }

    /// Sample a 2D object node's transform, opacity and color state at a time.
    pub fn state_at(
        options: impl Into<Object2dStateOptions>,
    ) -> Result<models::Object2dState, Error> {
        <Self as Object2dOps>::state_at(options)
    }
}

impl Object2dOps for Line2d {}
impl Sprite2dOps for Line2d {}
impl Line2dOps for Line2d {}

/// The stateless osb_client `Line3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Line3d;

impl Line3d {
    /// Create a 3D line node referencing a line texture with optional origin and bitmap size.
    pub fn create(options: impl Into<Line3dCreateOptions>) -> Result<models::Node3d, Error> {
        <Self as Line3dOps>::create(options)
    }

    /// Create an extended 3D line node with separate cap, edge and thickness settings.
    pub fn create_ex(options: impl Into<Line3dExCreateOptions>) -> Result<models::Node3d, Error> {
        <Self as Line3dOps>::create_ex(options)
    }

    /// Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.
    pub fn add_child(options: impl Into<Node3dAddChildOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::add_child(options)
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.
    pub fn add_children(
        options: impl Into<Node3dAddChildrenOptions>,
    ) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::add_children(options)
    }

    /// Parse a glTF binary or text mesh into a 3D mesh node.
    pub fn parse_gltf(options: impl Into<ParseBytesOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_gltf(options)
    }

    /// Parse Wavefront OBJ text into a 3D mesh node.
    pub fn parse_obj(options: impl Into<ParseObjOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_obj(options)
    }

    /// Parse binary or text STL mesh data into a 3D mesh node.
    pub fn parse_stl(options: impl Into<ParseBytesOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_stl(options)
    }

    /// Apply a rotation-flip operation to a sampled 3D object state.
    pub fn rotation_flip(
        options: impl Into<Object3dRotationFlipOptions>,
    ) -> Result<models::Object3dState, Error> {
        <Self as Object3dOps>::rotation_flip(options)
    }

    /// Sample a 3D object node's world transform, opacity and depth state at a time.
    pub fn state_at(
        options: impl Into<Object3dStateOptions>,
    ) -> Result<models::Object3dState, Error> {
        <Self as Object3dOps>::state_at(options)
    }
}

impl Object3dOps for Line3d {}
impl Sprite3dOps for Line3d {}
impl Line3dOps for Line3d {}

/// The stateless osb_client `Loop` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Loop;

impl Loop {
    /// Detect a repeating loop period in a channel or sample sequence.
    pub fn detect(
        options: impl Into<LoopDetectOptions>,
    ) -> Result<models::LoopDetectResult, Error> {
        let options: LoopDetectOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Loop.detect"));
        }
        crate::client::call::<models::LoopDetectResult>(request)
    }
}

/// The stateless osb_client `Math` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Math;

impl Math {
    /// The multiplier converting degrees to radians (PI / 180).
    pub const DEGREES_TO_RADIANS: f64 = 0.017453292519943295;

    /// Euler's number, the base of the natural logarithm.
    pub const E: f64 = std::f64::consts::E;

    /// The ratio of a circle's circumference to its diameter.
    pub const PI: f64 = std::f64::consts::PI;

    /// A right angle in radians (PI / 2).
    pub const PI_OVER_2: f64 = std::f64::consts::FRAC_PI_2;

    /// The multiplier converting radians to degrees (180 / PI).
    pub const RADIANS_TO_DEGREES: f64 = 57.29577951308232;

    /// A full turn in radians (2 * PI).
    pub const TWO_PI: f64 = std::f64::consts::TAU;

    /// Return the absolute value.
    pub fn abs(options: impl Into<MathAbsOptions>) -> Result<f64, Error> {
        let options: MathAbsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.abs"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the arccosine in radians.
    pub fn acos(options: impl Into<MathAcosOptions>) -> Result<f64, Error> {
        let options: MathAcosOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.acos"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the arcsine in radians.
    pub fn asin(options: impl Into<MathAsinOptions>) -> Result<f64, Error> {
        let options: MathAsinOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.asin"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the arctangent in radians.
    pub fn atan(options: impl Into<MathAtanOptions>) -> Result<f64, Error> {
        let options: MathAtanOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.atan"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the four-quadrant arctangent of `y / x`.
    pub fn atan2(options: impl Into<MathAtan2Options>) -> Result<f64, Error> {
        let options: MathAtan2Options = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.atan2"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the center point of a 2D bounding box.
    pub fn box_center(options: impl Into<MathBoxCenterOptions>) -> Result<models::Vector2, Error> {
        let options: MathBoxCenterOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.boxCenter"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Return whether a point lies inside or on a 2D bounding box.
    pub fn box_contains(options: impl Into<MathBoxContainsOptions>) -> Result<bool, Error> {
        let options: MathBoxContainsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.boxContains"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<bool>(value)?)
    }

    /// Build a 2D bounding box from its center and size.
    pub fn box_from_center_size(
        options: impl Into<MathBoxFromCenterSizeOptions>,
    ) -> Result<models::Box2, Error> {
        let options: MathBoxFromCenterSizeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.boxFromCenterSize"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Box2>(value)?)
    }

    /// Return the width and height of a 2D bounding box as a vector.
    pub fn box_size(options: impl Into<MathBoxSizeOptions>) -> Result<models::Vector2, Error> {
        let options: MathBoxSizeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.boxSize"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Round up to the nearest integer.
    pub fn ceil(options: impl Into<MathCeilOptions>) -> Result<f64, Error> {
        let options: MathCeilOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.ceil"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Clamp a value to the inclusive range `min..=max`.
    pub fn clamp(options: impl Into<MathClampOptions>) -> Result<f64, Error> {
        let options: MathClampOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.clamp"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Clamp a value to the interval `0.0..=1.0`.
    pub fn clamp01(options: impl Into<MathClamp01Options>) -> Result<f64, Error> {
        let options: MathClamp01Options = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.clamp01"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Build a color from hue/saturation/brightness/alpha components.
    pub fn color_from_hsb(
        options: impl Into<MathColorFromHsbOptions>,
    ) -> Result<models::Color4, Error> {
        let options: MathColorFromHsbOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.colorFromHsb"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Build a color from an HSL vector `[h, s, l, a]`.
    pub fn color_from_hsl(
        options: impl Into<MathColorFromHslOptions>,
    ) -> Result<models::Color4, Error> {
        let options: MathColorFromHslOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.colorFromHsl"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Linearly interpolate between two colors.
    pub fn color_lerp(options: impl Into<MathColorLerpOptions>) -> Result<models::Color4, Error> {
        let options: MathColorLerpOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.colorLerp"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Multiply a color RGB channels by a factor, preserving alpha.
    pub fn color_multiply_rgb(
        options: impl Into<MathColorMultiplyRgbOptions>,
    ) -> Result<models::Color4, Error> {
        let options: MathColorMultiplyRgbOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.colorMultiplyRgb"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Return a named color from the OpenTK palette.
    pub fn color_named(options: impl Into<MathColorNamedOptions>) -> Result<models::Color4, Error> {
        let options: MathColorNamedOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.colorNamed"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Color4>(value)?)
    }

    /// Convert a color to its HSL vector `[h, s, l, a]`.
    pub fn color_to_hsl(
        options: impl Into<MathColorToHslOptions>,
    ) -> Result<models::Vector4, Error> {
        let options: MathColorToHslOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.colorToHsl"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector4>(value)?)
    }

    /// Convert a color to 8-bit RGBA channels.
    pub fn color_to_rgba8(
        options: impl Into<MathColorToRgba8Options>,
    ) -> Result<models::RgbaColor, Error> {
        let options: MathColorToRgba8Options = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.colorToRgba8"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::RgbaColor>(value)?)
    }

    /// Return the cosine of an angle in radians.
    pub fn cos(options: impl Into<MathCosOptions>) -> Result<f64, Error> {
        let options: MathCosOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.cos"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Convert radians to degrees.
    pub fn degrees(options: impl Into<MathDegreesOptions>) -> Result<f64, Error> {
        let options: MathDegreesOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.degrees"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return `e` raised to the value.
    pub fn exp(options: impl Into<MathExpOptions>) -> Result<f64, Error> {
        let options: MathExpOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.exp"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Round down to the nearest integer.
    pub fn floor(options: impl Into<MathFloorOptions>) -> Result<f64, Error> {
        let options: MathFloorOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.floor"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the Euclidean distance from the origin to the point `(a, b)`.
    pub fn hypot(options: impl Into<MathHypotOptions>) -> Result<f64, Error> {
        let options: MathHypotOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.hypot"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Linearly interpolate between two scalars by `t`.
    pub fn lerp(options: impl Into<MathLerpOptions>) -> Result<f64, Error> {
        let options: MathLerpOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.lerp"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the natural logarithm.
    pub fn log(options: impl Into<MathLogOptions>) -> Result<f64, Error> {
        let options: MathLogOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.log"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the base-10 logarithm.
    pub fn log10(options: impl Into<MathLog10Options>) -> Result<f64, Error> {
        let options: MathLog10Options = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.log10"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the base-2 logarithm.
    pub fn log2(options: impl Into<MathLog2Options>) -> Result<f64, Error> {
        let options: MathLog2Options = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.log2"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Remap a value from one range to another.
    pub fn map_range(options: impl Into<MathMapRangeOptions>) -> Result<f64, Error> {
        let options: MathMapRangeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.mapRange"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Compute the determinant of a 4x4 matrix.
    pub fn matrix_determinant(
        options: impl Into<MathMatrixDeterminantOptions>,
    ) -> Result<f64, Error> {
        let options: MathMatrixDeterminantOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixDeterminant"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Build a rotation matrix from intrinsic XYZ Euler angles (radians).
    pub fn matrix_from_euler(
        options: impl Into<MathMatrixFromEulerOptions>,
    ) -> Result<models::Matrix4, Error> {
        let options: MathMatrixFromEulerOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixFromEuler"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Matrix4>(value)?)
    }

    /// Convert a quaternion to a rotation matrix.
    pub fn matrix_from_quaternion(
        options: impl Into<MathMatrixFromQuaternionOptions>,
    ) -> Result<models::Matrix4, Error> {
        let options: MathMatrixFromQuaternionOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixFromQuaternion"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Matrix4>(value)?)
    }

    /// Return the 4x4 identity matrix.
    pub fn matrix_identity() -> Result<models::Matrix4, Error> {
        let request = json!({ "op": "Math.matrixIdentity" });
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Matrix4>(value)?)
    }

    /// Build a right-handed look-at view matrix.
    pub fn matrix_look_at(
        options: impl Into<MathMatrixLookAtOptions>,
    ) -> Result<models::Matrix4, Error> {
        let options: MathMatrixLookAtOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixLookAt"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Matrix4>(value)?)
    }

    /// Multiply two 4x4 matrices.
    pub fn matrix_multiply(
        options: impl Into<MathMatrixMultiplyOptions>,
    ) -> Result<models::Matrix4, Error> {
        let options: MathMatrixMultiplyOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixMultiply"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Matrix4>(value)?)
    }

    /// Build a right-handed orthographic projection matrix.
    pub fn matrix_orthographic(
        options: impl Into<MathMatrixOrthographicOptions>,
    ) -> Result<models::Matrix4, Error> {
        let options: MathMatrixOrthographicOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixOrthographic"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Matrix4>(value)?)
    }

    /// Build a right-handed perspective projection matrix.
    pub fn matrix_perspective(
        options: impl Into<MathMatrixPerspectiveOptions>,
    ) -> Result<models::Matrix4, Error> {
        let options: MathMatrixPerspectiveOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixPerspective"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Matrix4>(value)?)
    }

    /// Build a rotation matrix around the X axis (radians).
    pub fn matrix_rotation_x(
        options: impl Into<MathMatrixRotationXOptions>,
    ) -> Result<models::Matrix4, Error> {
        let options: MathMatrixRotationXOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixRotationX"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Matrix4>(value)?)
    }

    /// Build a rotation matrix around the Y axis (radians).
    pub fn matrix_rotation_y(
        options: impl Into<MathMatrixRotationYOptions>,
    ) -> Result<models::Matrix4, Error> {
        let options: MathMatrixRotationYOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixRotationY"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Matrix4>(value)?)
    }

    /// Build a rotation matrix around the Z axis (radians).
    pub fn matrix_rotation_z(
        options: impl Into<MathMatrixRotationZOptions>,
    ) -> Result<models::Matrix4, Error> {
        let options: MathMatrixRotationZOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixRotationZ"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Matrix4>(value)?)
    }

    /// Build a scale matrix.
    pub fn matrix_scale(
        options: impl Into<MathMatrixScaleOptions>,
    ) -> Result<models::Matrix4, Error> {
        let options: MathMatrixScaleOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixScale"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Matrix4>(value)?)
    }

    /// Project a 3D point through a 4x4 matrix.
    pub fn matrix_transform_point(
        options: impl Into<MathMatrixTransformPointOptions>,
    ) -> Result<models::Vector3, Error> {
        let options: MathMatrixTransformPointOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixTransformPoint"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }

    /// Transform a 4D vector by a 4x4 matrix.
    pub fn matrix_transform_vector(
        options: impl Into<MathMatrixTransformVectorOptions>,
    ) -> Result<models::Vector4, Error> {
        let options: MathMatrixTransformVectorOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixTransformVector"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector4>(value)?)
    }

    /// Build a translation matrix.
    pub fn matrix_translation(
        options: impl Into<MathMatrixTranslationOptions>,
    ) -> Result<models::Matrix4, Error> {
        let options: MathMatrixTranslationOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixTranslation"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Matrix4>(value)?)
    }

    /// Transpose a 4x4 matrix.
    pub fn matrix_transpose(
        options: impl Into<MathMatrixTransposeOptions>,
    ) -> Result<models::Matrix4, Error> {
        let options: MathMatrixTransposeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.matrixTranspose"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Matrix4>(value)?)
    }

    /// Return the larger of two scalars.
    pub fn max(options: impl Into<MathMaxOptions>) -> Result<f64, Error> {
        let options: MathMaxOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.max"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the smaller of two scalars.
    pub fn min(options: impl Into<MathMinOptions>) -> Result<f64, Error> {
        let options: MathMinOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.min"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Raise `a` to the power `b`.
    pub fn pow(options: impl Into<MathPowOptions>) -> Result<f64, Error> {
        let options: MathPowOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.pow"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the conjugate of a quaternion.
    pub fn quaternion_conjugate(
        options: impl Into<MathQuaternionConjugateOptions>,
    ) -> Result<models::Quaternion, Error> {
        let options: MathQuaternionConjugateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.quaternionConjugate"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Quaternion>(value)?)
    }

    /// Compute the dot product of two quaternions.
    pub fn quaternion_dot(options: impl Into<MathQuaternionDotOptions>) -> Result<f64, Error> {
        let options: MathQuaternionDotOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.quaternionDot"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Build a quaternion from an axis and an angle (radians).
    pub fn quaternion_from_axis_angle(
        options: impl Into<MathQuaternionFromAxisAngleOptions>,
    ) -> Result<models::Quaternion, Error> {
        let options: MathQuaternionFromAxisAngleOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.quaternionFromAxisAngle"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Quaternion>(value)?)
    }

    /// Build a quaternion from intrinsic XYZ Euler angles (radians).
    pub fn quaternion_from_euler(
        options: impl Into<MathQuaternionFromEulerOptions>,
    ) -> Result<models::Quaternion, Error> {
        let options: MathQuaternionFromEulerOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.quaternionFromEuler"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Quaternion>(value)?)
    }

    /// Return the identity quaternion.
    pub fn quaternion_identity() -> Result<models::Quaternion, Error> {
        let request = json!({ "op": "Math.quaternionIdentity" });
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Quaternion>(value)?)
    }

    /// Return the length of a quaternion.
    pub fn quaternion_length(
        options: impl Into<MathQuaternionLengthOptions>,
    ) -> Result<f64, Error> {
        let options: MathQuaternionLengthOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.quaternionLength"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Multiply two quaternions.
    pub fn quaternion_multiply(
        options: impl Into<MathQuaternionMultiplyOptions>,
    ) -> Result<models::Quaternion, Error> {
        let options: MathQuaternionMultiplyOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.quaternionMultiply"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Quaternion>(value)?)
    }

    /// Normalize a quaternion to unit length.
    pub fn quaternion_normalize(
        options: impl Into<MathQuaternionNormalizeOptions>,
    ) -> Result<models::Quaternion, Error> {
        let options: MathQuaternionNormalizeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.quaternionNormalize"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Quaternion>(value)?)
    }

    /// Rotate a 3D vector by a quaternion.
    pub fn quaternion_rotate_vector(
        options: impl Into<MathQuaternionRotateVectorOptions>,
    ) -> Result<models::Vector3, Error> {
        let options: MathQuaternionRotateVectorOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.quaternionRotateVector"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }

    /// Spherically interpolate between two quaternions.
    pub fn quaternion_slerp(
        options: impl Into<MathQuaternionSlerpOptions>,
    ) -> Result<models::Quaternion, Error> {
        let options: MathQuaternionSlerpOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.quaternionSlerp"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Quaternion>(value)?)
    }

    /// Convert a quaternion to a rotation matrix.
    pub fn quaternion_to_matrix(
        options: impl Into<MathQuaternionToMatrixOptions>,
    ) -> Result<models::Matrix4, Error> {
        let options: MathQuaternionToMatrixOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.quaternionToMatrix"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Matrix4>(value)?)
    }

    /// Convert degrees to radians.
    pub fn radians(options: impl Into<MathRadiansOptions>) -> Result<f64, Error> {
        let options: MathRadiansOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.radians"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Round to the nearest integer.
    pub fn round(options: impl Into<MathRoundOptions>) -> Result<f64, Error> {
        let options: MathRoundOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.round"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Round a value to the requested number of decimal digits.
    pub fn round_to(options: impl Into<MathRoundToOptions>) -> Result<f64, Error> {
        let options: MathRoundToOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.roundTo"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the sign of a value (`-1`, `0` or `1`).
    pub fn sign(options: impl Into<MathSignOptions>) -> Result<f64, Error> {
        let options: MathSignOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.sign"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the sine of an angle in radians.
    pub fn sin(options: impl Into<MathSinOptions>) -> Result<f64, Error> {
        let options: MathSinOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.sin"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Evaluate a smooth Hermite interpolation between two edges.
    pub fn smoothstep(options: impl Into<MathSmoothstepOptions>) -> Result<f64, Error> {
        let options: MathSmoothstepOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.smoothstep"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the square root.
    pub fn sqrt(options: impl Into<MathSqrtOptions>) -> Result<f64, Error> {
        let options: MathSqrtOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.sqrt"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the tangent of an angle in radians.
    pub fn tan(options: impl Into<MathTanOptions>) -> Result<f64, Error> {
        let options: MathTanOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.tan"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Truncate toward zero.
    pub fn trunc(options: impl Into<MathTruncOptions>) -> Result<f64, Error> {
        let options: MathTruncOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.trunc"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Add two 2D vectors.
    pub fn vec2_add(options: impl Into<MathVec2AddOptions>) -> Result<models::Vector2, Error> {
        let options: MathVec2AddOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2Add"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Return the distance between two 2D vectors.
    pub fn vec2_distance(
        options: impl Into<MathVec2DistanceOptions>,
    ) -> Result<models::Vector2, Error> {
        let options: MathVec2DistanceOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2Distance"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Compute the dot product of two 2D vectors.
    pub fn vec2_dot(options: impl Into<MathVec2DotOptions>) -> Result<models::Vector2, Error> {
        let options: MathVec2DotOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2Dot"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Return the length of a 2D vector.
    pub fn vec2_length(
        options: impl Into<MathVec2LengthOptions>,
    ) -> Result<models::Vector2, Error> {
        let options: MathVec2LengthOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2Length"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Return the squared length of a 2D vector.
    pub fn vec2_length_squared(
        options: impl Into<MathVec2LengthSquaredOptions>,
    ) -> Result<models::Vector2, Error> {
        let options: MathVec2LengthSquaredOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2LengthSquared"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Linearly interpolate between two 2D vectors.
    pub fn vec2_lerp(options: impl Into<MathVec2LerpOptions>) -> Result<models::Vector2, Error> {
        let options: MathVec2LerpOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2Lerp"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Return the component-wise maximum of two 2D vectors.
    pub fn vec2_max(options: impl Into<MathVec2MaxOptions>) -> Result<models::Vector2, Error> {
        let options: MathVec2MaxOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2Max"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Return the component-wise minimum of two 2D vectors.
    pub fn vec2_min(options: impl Into<MathVec2MinOptions>) -> Result<models::Vector2, Error> {
        let options: MathVec2MinOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2Min"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Multiply two 2D vectors component-wise.
    pub fn vec2_multiply(
        options: impl Into<MathVec2MultiplyOptions>,
    ) -> Result<models::Vector2, Error> {
        let options: MathVec2MultiplyOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2Multiply"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Negate a 2D vector.
    pub fn vec2_negate(
        options: impl Into<MathVec2NegateOptions>,
    ) -> Result<models::Vector2, Error> {
        let options: MathVec2NegateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2Negate"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Normalize a 2D vector to unit length.
    pub fn vec2_normalize(
        options: impl Into<MathVec2NormalizeOptions>,
    ) -> Result<models::Vector2, Error> {
        let options: MathVec2NormalizeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2Normalize"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Return a 2D vector rotated 90 degrees counter-clockwise.
    pub fn vec2_perpendicular(
        options: impl Into<MathVec2PerpendicularOptions>,
    ) -> Result<models::Vector2, Error> {
        let options: MathVec2PerpendicularOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2Perpendicular"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Reflect a 2D vector about a normal.
    pub fn vec2_reflect(
        options: impl Into<MathVec2ReflectOptions>,
    ) -> Result<models::Vector2, Error> {
        let options: MathVec2ReflectOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2Reflect"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Scale a 2D vector by a scalar.
    pub fn vec2_scale(options: impl Into<MathVec2ScaleOptions>) -> Result<models::Vector2, Error> {
        let options: MathVec2ScaleOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2Scale"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Subtract two 2D vectors.
    pub fn vec2_subtract(
        options: impl Into<MathVec2SubtractOptions>,
    ) -> Result<models::Vector2, Error> {
        let options: MathVec2SubtractOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec2Subtract"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Add two 3D vectors.
    pub fn vec3_add(options: impl Into<MathVec3AddOptions>) -> Result<models::Vector3, Error> {
        let options: MathVec3AddOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec3Add"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }

    /// Compute the cross product of two 3D vectors.
    pub fn vec3_cross(options: impl Into<MathVec3CrossOptions>) -> Result<models::Vector3, Error> {
        let options: MathVec3CrossOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec3Cross"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }

    /// Compute the dot product of two 3D vectors.
    pub fn vec3_dot(options: impl Into<MathVec3DotOptions>) -> Result<models::Vector3, Error> {
        let options: MathVec3DotOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec3Dot"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }

    /// Return the length of a 3D vector.
    pub fn vec3_length(
        options: impl Into<MathVec3LengthOptions>,
    ) -> Result<models::Vector3, Error> {
        let options: MathVec3LengthOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec3Length"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }

    /// Linearly interpolate between two 3D vectors.
    pub fn vec3_lerp(options: impl Into<MathVec3LerpOptions>) -> Result<models::Vector3, Error> {
        let options: MathVec3LerpOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec3Lerp"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }

    /// Multiply two 3D vectors component-wise.
    pub fn vec3_multiply(
        options: impl Into<MathVec3MultiplyOptions>,
    ) -> Result<models::Vector3, Error> {
        let options: MathVec3MultiplyOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec3Multiply"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }

    /// Negate a 3D vector.
    pub fn vec3_negate(
        options: impl Into<MathVec3NegateOptions>,
    ) -> Result<models::Vector3, Error> {
        let options: MathVec3NegateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec3Negate"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }

    /// Normalize a 3D vector to unit length.
    pub fn vec3_normalize(
        options: impl Into<MathVec3NormalizeOptions>,
    ) -> Result<models::Vector3, Error> {
        let options: MathVec3NormalizeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec3Normalize"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }

    /// Scale a 3D vector by a scalar.
    pub fn vec3_scale(options: impl Into<MathVec3ScaleOptions>) -> Result<models::Vector3, Error> {
        let options: MathVec3ScaleOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec3Scale"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }

    /// Subtract two 3D vectors.
    pub fn vec3_subtract(
        options: impl Into<MathVec3SubtractOptions>,
    ) -> Result<models::Vector3, Error> {
        let options: MathVec3SubtractOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec3Subtract"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }

    /// Return the XY components of a 3D vector.
    pub fn vec3_xy(options: impl Into<MathVec3XyOptions>) -> Result<models::Vector3, Error> {
        let options: MathVec3XyOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec3Xy"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }

    /// Add two 4D vectors.
    pub fn vec4_add(options: impl Into<MathVec4AddOptions>) -> Result<models::Vector4, Error> {
        let options: MathVec4AddOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec4Add"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector4>(value)?)
    }

    /// Compute the dot product of two 4D vectors.
    pub fn vec4_dot(options: impl Into<MathVec4DotOptions>) -> Result<models::Vector4, Error> {
        let options: MathVec4DotOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec4Dot"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector4>(value)?)
    }

    /// Return the length of a 4D vector.
    pub fn vec4_length(
        options: impl Into<MathVec4LengthOptions>,
    ) -> Result<models::Vector4, Error> {
        let options: MathVec4LengthOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec4Length"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector4>(value)?)
    }

    /// Normalize a 4D vector to unit length.
    pub fn vec4_normalize(
        options: impl Into<MathVec4NormalizeOptions>,
    ) -> Result<models::Vector4, Error> {
        let options: MathVec4NormalizeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec4Normalize"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector4>(value)?)
    }

    /// Scale a 4D vector by a scalar.
    pub fn vec4_scale(options: impl Into<MathVec4ScaleOptions>) -> Result<models::Vector4, Error> {
        let options: MathVec4ScaleOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec4Scale"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector4>(value)?)
    }

    /// Subtract two 4D vectors.
    pub fn vec4_subtract(
        options: impl Into<MathVec4SubtractOptions>,
    ) -> Result<models::Vector4, Error> {
        let options: MathVec4SubtractOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Math.vec4Subtract"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector4>(value)?)
    }
}

/// The stateless osb_client `Media` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Media;

impl Media {
    /// Encode an image sequence into a video file and return its media metadata.
    pub fn encode_video(
        options: impl Into<EncodeVideoOptions>,
    ) -> Result<models::MediaInfo, Error> {
        let options: EncodeVideoOptions = options.into();
        crate::Client::encode_video(models::EncodeVideoRequest {
            codec: options.codec.map(Some),
            crf: options.crf.map(Some),
            fps: options.fps,
            input_pattern: options.input_pattern,
            output: options.output,
            pixel_format: options.pixel_format.map(Some),
        })
    }

    /// Render storyboard text or a model into a video file and return its media metadata.
    pub fn export_storyboard(
        options: impl Into<StoryboardVideoOptions>,
    ) -> Result<models::MediaInfo, Error> {
        let options: StoryboardVideoOptions = options.into();
        crate::Client::export_storyboard_video(models::StoryboardVideoRequest {
            audio_path: options.audio_path.map(Some),
            crf: options.crf.map(Some),
            end: options.end.map(Some),
            fps: options.fps.map(Some),
            height: options.height,
            output: options.output,
            pixel_format: options.pixel_format.map(Some),
            resolution_x: options.resolution_x.map(Some),
            resolution_y: options.resolution_y.map(Some),
            resource_dir: options.resource_dir,
            start: options.start.map(Some),
            text: options.text,
            width: options.width,
        })
    }

    /// Extract the audio track from a media file to the requested output path.
    pub fn extract_audio(options: impl Into<ExtractAudioOptions>) -> Result<(), Error> {
        let options: ExtractAudioOptions = options.into();
        crate::Client::extract_audio(&options.input, &options.output)
    }

    /// Extract image frames from a video file and return the frame count.
    pub fn extract_frames(
        options: impl Into<ExtractFramesOptions>,
    ) -> Result<models::FrameResult, Error> {
        let options: ExtractFramesOptions = options.into();
        crate::Client::extract_frames(models::ExtractFramesRequest {
            count: options.count.map(Some),
            end: options.end.map(Some),
            fps: options.fps.map(Some),
            height: options.height.map(Some),
            input: options.input,
            output_dir: options.output_dir,
            pixel_format: options.pixel_format.map(Some),
            start: options.start.map(Some),
            width: options.width.map(Some),
        })
    }

    /// Read a media file's container, stream and duration metadata.
    pub fn info(options: impl Into<PathOptions>) -> Result<models::MediaInfo, Error> {
        let options: PathOptions = options.into();
        crate::Client::media_info(&options.path)
    }
}

/// The stateless osb_client `Mesh2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Mesh2d;

impl Mesh2d {
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    pub fn create(options: impl Into<Mesh2dCreateOptions>) -> Result<models::Node2d, Error> {
        <Self as Mesh2dOps>::create(options)
    }

    /// Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
    pub fn add_child(options: impl Into<Node2dAddChildOptions>) -> Result<models::Node2d, Error> {
        <Self as Object2dOps>::add_child(options)
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.
    pub fn add_children(
        options: impl Into<Node2dAddChildrenOptions>,
    ) -> Result<models::Node2d, Error> {
        <Self as Object2dOps>::add_children(options)
    }

    /// Sample a 2D object node's transform, opacity and color state at a time.
    pub fn state_at(
        options: impl Into<Object2dStateOptions>,
    ) -> Result<models::Object2dState, Error> {
        <Self as Object2dOps>::state_at(options)
    }
}

impl Object2dOps for Mesh2d {}
impl Sprite2dOps for Mesh2d {}
impl Mesh2dOps for Mesh2d {}

/// The stateless osb_client `Mesh3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Mesh3d;

impl Mesh3d {
    /// Create a 3D mesh node with optional name, texture, origin and bitmap size.
    pub fn create(options: impl Into<Mesh3dCreateOptions>) -> Result<models::Node3d, Error> {
        <Self as Mesh3dOps>::create(options)
    }

    /// Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.
    pub fn add_child(options: impl Into<Node3dAddChildOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::add_child(options)
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.
    pub fn add_children(
        options: impl Into<Node3dAddChildrenOptions>,
    ) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::add_children(options)
    }

    /// Parse a glTF binary or text mesh into a 3D mesh node.
    pub fn parse_gltf(options: impl Into<ParseBytesOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_gltf(options)
    }

    /// Parse Wavefront OBJ text into a 3D mesh node.
    pub fn parse_obj(options: impl Into<ParseObjOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_obj(options)
    }

    /// Parse binary or text STL mesh data into a 3D mesh node.
    pub fn parse_stl(options: impl Into<ParseBytesOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_stl(options)
    }

    /// Apply a rotation-flip operation to a sampled 3D object state.
    pub fn rotation_flip(
        options: impl Into<Object3dRotationFlipOptions>,
    ) -> Result<models::Object3dState, Error> {
        <Self as Object3dOps>::rotation_flip(options)
    }

    /// Sample a 3D object node's world transform, opacity and depth state at a time.
    pub fn state_at(
        options: impl Into<Object3dStateOptions>,
    ) -> Result<models::Object3dState, Error> {
        <Self as Object3dOps>::state_at(options)
    }
}

impl Object3dOps for Mesh3d {}
impl Sprite3dOps for Mesh3d {}
impl Mesh3dOps for Mesh3d {}

/// The stateless osb_client `Node2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Node2d;

impl Node2d {
    /// Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.
    pub fn add_child(options: impl Into<Node2dAddChildOptions>) -> Result<models::Node2d, Error> {
        <Self as Object2dOps>::add_child(options)
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 2D group node in one call.
    pub fn add_children(
        options: impl Into<Node2dAddChildrenOptions>,
    ) -> Result<models::Node2d, Error> {
        <Self as Object2dOps>::add_children(options)
    }

    /// Create an empty 2D group node with an optional name and layer.
    pub fn create(options: impl Into<Node2dCreateOptions>) -> Result<models::Node2d, Error> {
        <Self as Node2dOps>::create(options)
    }

    /// Return the 2D node subtree's keyframed time span.
    pub fn time_range(
        options: impl Into<Node2dTimeRangeOptions>,
    ) -> Result<models::TimeRangeResult, Error> {
        <Self as Node2dOps>::time_range(options)
    }

    /// Sample a 2D object node's transform, opacity and color state at a time.
    pub fn state_at(
        options: impl Into<Object2dStateOptions>,
    ) -> Result<models::Object2dState, Error> {
        <Self as Object2dOps>::state_at(options)
    }
}

impl Object2dOps for Node2d {}
impl Node2dOps for Node2d {}

/// The stateless osb_client `Node3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Node3d;

impl Node3d {
    /// Append a child node, storyboard sprite or sprite group to a 3D group node and convert it into a 3D node.
    pub fn add_child(options: impl Into<Node3dAddChildOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::add_child(options)
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 3D group node in one call.
    pub fn add_children(
        options: impl Into<Node3dAddChildrenOptions>,
    ) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::add_children(options)
    }

    /// Create an empty 3D group node with an optional name and layer.
    pub fn create(options: impl Into<Node3dCreateOptions>) -> Result<models::Node3d, Error> {
        <Self as Node3dOps>::create(options)
    }

    /// Return the 3D node subtree's keyframed time span.
    pub fn time_range(
        options: impl Into<Node3dTimeRangeOptions>,
    ) -> Result<models::TimeRangeResult, Error> {
        <Self as Node3dOps>::time_range(options)
    }

    /// Parse a glTF binary or text mesh into a 3D mesh node.
    pub fn parse_gltf(options: impl Into<ParseBytesOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_gltf(options)
    }

    /// Parse Wavefront OBJ text into a 3D mesh node.
    pub fn parse_obj(options: impl Into<ParseObjOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_obj(options)
    }

    /// Parse binary or text STL mesh data into a 3D mesh node.
    pub fn parse_stl(options: impl Into<ParseBytesOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_stl(options)
    }

    /// Apply a rotation-flip operation to a sampled 3D object state.
    pub fn rotation_flip(
        options: impl Into<Object3dRotationFlipOptions>,
    ) -> Result<models::Object3dState, Error> {
        <Self as Object3dOps>::rotation_flip(options)
    }

    /// Sample a 3D object node's world transform, opacity and depth state at a time.
    pub fn state_at(
        options: impl Into<Object3dStateOptions>,
    ) -> Result<models::Object3dState, Error> {
        <Self as Object3dOps>::state_at(options)
    }
}

impl Object3dOps for Node3d {}
impl Node3dOps for Node3d {}

/// The stateless osb_client `Object2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Object2d;

impl Object2d {
    /// Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
    pub fn add_child(options: impl Into<Node2dAddChildOptions>) -> Result<models::Node2d, Error> {
        <Self as Object2dOps>::add_child(options)
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.
    pub fn add_children(
        options: impl Into<Node2dAddChildrenOptions>,
    ) -> Result<models::Node2d, Error> {
        <Self as Object2dOps>::add_children(options)
    }

    /// Sample a 2D object node's transform, opacity and color state at a time.
    pub fn state_at(
        options: impl Into<Object2dStateOptions>,
    ) -> Result<models::Object2dState, Error> {
        <Self as Object2dOps>::state_at(options)
    }
}

impl Object2dOps for Object2d {}

/// The stateless osb_client `Object3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Object3d;

impl Object3d {
    /// Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.
    pub fn add_child(options: impl Into<Node3dAddChildOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::add_child(options)
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.
    pub fn add_children(
        options: impl Into<Node3dAddChildrenOptions>,
    ) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::add_children(options)
    }

    /// Parse a glTF binary or text mesh into a 3D mesh node.
    pub fn parse_gltf(options: impl Into<ParseBytesOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_gltf(options)
    }

    /// Parse Wavefront OBJ text into a 3D mesh node.
    pub fn parse_obj(options: impl Into<ParseObjOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_obj(options)
    }

    /// Parse binary or text STL mesh data into a 3D mesh node.
    pub fn parse_stl(options: impl Into<ParseBytesOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_stl(options)
    }

    /// Apply a rotation-flip operation to a sampled 3D object state.
    pub fn rotation_flip(
        options: impl Into<Object3dRotationFlipOptions>,
    ) -> Result<models::Object3dState, Error> {
        <Self as Object3dOps>::rotation_flip(options)
    }

    /// Sample a 3D object node's world transform, opacity and depth state at a time.
    pub fn state_at(
        options: impl Into<Object3dStateOptions>,
    ) -> Result<models::Object3dState, Error> {
        <Self as Object3dOps>::state_at(options)
    }
}

impl Object3dOps for Object3d {}

/// The stateless osb_client `Optimize` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Optimize;

impl Optimize {
    /// Re-export .osb storyboard text using the requested writer settings.
    pub fn export_osb(options: impl Into<ExportOsbOptions>) -> Result<String, Error> {
        let options: ExportOsbOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Optimize.exportOsb"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<String>(value)?)
    }

    /// Export a storyboard model to .osb text using the requested writer settings.
    pub fn export_storyboard(options: impl Into<ExportStoryboardOptions>) -> Result<String, Error> {
        let options: ExportStoryboardOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Optimize.exportStoryboard"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<String>(value)?)
    }

    /// Optimize .osb storyboard text and return the rewritten text with statistics.
    pub fn optimize_osb(
        options: impl Into<OptimizeRequestOptions>,
    ) -> Result<models::OptimizeResult, Error> {
        let options: OptimizeRequestOptions = options.into();
        crate::Client::optimize_osb(&options.text, options.options)
    }

    /// Remove duplicate or unnecessary timing points from .osu text and return statistics.
    pub fn optimize_osu(
        options: impl Into<OptimizeOsuOptions>,
    ) -> Result<models::OptimizeOsuResult, Error> {
        let options: OptimizeOsuOptions = options.into();
        crate::Client::optimize_osu(&options.text)
    }

    /// Optimize a storyboard model and return the rewritten .osb text with statistics.
    pub fn optimize_storyboard(
        options: impl Into<OptimizeStoryboardOptions>,
    ) -> Result<models::OptimizeResult, Error> {
        let options: OptimizeStoryboardOptions = options.into();
        crate::Client::optimize_storyboard(options.storyboard, options.options)
    }
}

/// The stateless osb_client `Orientation` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Orientation;

impl Orientation {
    /// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
    pub fn resolve(
        options: impl Into<OrientationResolveOptions>,
    ) -> Result<models::ResolvedSpriteOutput, Error> {
        let options: OrientationResolveOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Orientation.resolve"));
        }
        crate::client::call::<models::ResolvedSpriteOutput>(request)
    }
}

/// The stateless osb_client `Origin` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Origin;

impl Origin {
    /// Dispatch a raw origin helper by name.
    pub fn call(options: impl Into<HelperOptions>) -> Result<serde_json::Value, Error> {
        let options: HelperOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Origin.call"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Return an anchor origin's offset vector for an image size.
    pub fn get_origin_vector(
        options: impl Into<OriginGetOriginVectorOptions>,
    ) -> Result<models::Vector2, Error> {
        let options: OriginGetOriginVectorOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Origin.getOriginVector"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Check whether a rotated sprite's bounds intersect the screen.
    pub fn in_screen_bounds(
        options: impl Into<OriginInScreenBoundsOptions>,
    ) -> Result<bool, Error> {
        let options: OriginInScreenBoundsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Origin.inScreenBounds"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<bool>(value)?)
    }

    /// Resolve a 2D anchor point relative to an image size and origin.
    pub fn resolve_anchor(
        options: impl Into<OriginResolveAnchorOptions>,
    ) -> Result<models::Vector2, Error> {
        let options: OriginResolveAnchorOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Origin.resolveAnchor"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector2>(value)?)
    }

    /// Resolve a 3D anchor point relative to an image size and origin.
    pub fn resolve_anchor3d(
        options: impl Into<OriginResolveAnchor3dOptions>,
    ) -> Result<models::Vector3, Error> {
        let options: OriginResolveAnchor3dOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Origin.resolveAnchor3d"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::Vector3>(value)?)
    }
}

/// The stateless osb_client `OsuPlayfield` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct OsuPlayfield;

impl OsuPlayfield {
    /// The compact playfield bottom-centre origin in storyboard pixels (320, 480).
    pub const BOTTOM: models::Vector2 = models::Vector2 { x: 320.0, y: 480.0 };

    /// The compact playfield bottom-centre origin in storyboard pixels (320, 480).
    pub const BOTTOM_CENTRE: models::Vector2 = models::Vector2 { x: 320.0, y: 480.0 };

    /// The widescreen playfield bottom-centre origin in storyboard pixels (320, 480).
    pub const BOTTOM_CENTRE_WIDESCREEN: models::Vector2 = models::Vector2 { x: 320.0, y: 480.0 };

    /// The compact playfield bottom-left origin in storyboard pixels (0, 480).
    pub const BOTTOM_LEFT: models::Vector2 = models::Vector2 { x: 0.0, y: 480.0 };

    /// The widescreen playfield bottom-left origin in storyboard pixels (-107, 480).
    pub const BOTTOM_LEFT_WIDESCREEN: models::Vector2 = models::Vector2 {
        x: -107.0,
        y: 480.0,
    };

    /// The compact playfield bottom-right origin in storyboard pixels (640, 480).
    pub const BOTTOM_RIGHT: models::Vector2 = models::Vector2 { x: 640.0, y: 480.0 };

    /// The widescreen playfield bottom-right origin in storyboard pixels (747, 480).
    pub const BOTTOM_RIGHT_WIDESCREEN: models::Vector2 = models::Vector2 { x: 747.0, y: 480.0 };

    /// The widescreen playfield bottom-centre origin in storyboard pixels (320, 480).
    pub const BOTTOM_WIDESCREEN: models::Vector2 = models::Vector2 { x: 320.0, y: 480.0 };

    /// The storyboard centre origin (320, 240).
    pub const CENTRE: models::Vector2 = models::Vector2 { x: 320.0, y: 240.0 };

    /// The compact playfield centre-left origin in storyboard pixels (0, 240).
    pub const CENTRE_LEFT: models::Vector2 = models::Vector2 { x: 0.0, y: 240.0 };

    /// The widescreen playfield centre-left origin in storyboard pixels (-107, 240).
    pub const CENTRE_LEFT_WIDESCREEN: models::Vector2 = models::Vector2 {
        x: -107.0,
        y: 240.0,
    };

    /// The compact playfield centre-right origin in storyboard pixels (640, 240).
    pub const CENTRE_RIGHT: models::Vector2 = models::Vector2 { x: 640.0, y: 240.0 };

    /// The widescreen playfield centre-right origin in storyboard pixels (747, 240).
    pub const CENTRE_RIGHT_WIDESCREEN: models::Vector2 = models::Vector2 { x: 747.0, y: 240.0 };

    /// The widescreen storyboard centre origin (320, 240).
    pub const CENTRE_WIDESCREEN: models::Vector2 = models::Vector2 { x: 320.0, y: 240.0 };

    /// The osu! playfield height in osu! pixels (384).
    pub const HEIGHT: f64 = 384.0;

    /// The stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).
    pub const HITOBJECT_STACKING_OFFSET: f64 = 6.4;

    /// The base hit-object radius before circle-size scaling (64).
    pub const OBJECT_RADIUS: f64 = 64.0;

    /// The osu! playfield (editor grid) centre in playfield coordinates (256, 192).
    pub const PLAYFIELD_CENTRE: models::Vector2 = models::Vector2 { x: 256.0, y: 192.0 };

    /// The osu! playfield (editor grid) size in osu! pixels (512x384).
    pub const SIZE: models::Vector2 = models::Vector2 { x: 512.0, y: 384.0 };

    /// The compact storyboard bounds (0, 0) to (640, 480).
    pub const STORYBOARD_BOUNDS: models::Box2 = models::Box2 {
        max: models::Vector2 { x: 640.0, y: 480.0 },
        min: models::Vector2 { x: 0.0, y: 0.0 },
    };

    /// The offset added to playfield coordinates to produce storyboard coordinates: (64, 56).
    pub const STORYBOARD_OFFSET: models::Vector2 = models::Vector2 { x: 64.0, y: 56.0 };

    /// The compact storyboard canvas size (640x480).
    pub const STORYBOARD_SIZE: models::Vector2 = models::Vector2 { x: 640.0, y: 480.0 };

    /// The widescreen storyboard bounds (-107, 0) to (747, 480).
    pub const STORYBOARD_WIDESCREEN_BOUNDS: models::Box2 = models::Box2 {
        max: models::Vector2 { x: 747.0, y: 480.0 },
        min: models::Vector2 { x: -107.0, y: 0.0 },
    };

    /// The widescreen storyboard canvas size (854x480).
    pub const STORYBOARD_WIDESCREEN_SIZE: models::Vector2 = models::Vector2 { x: 854.0, y: 480.0 };

    /// The compact playfield top-centre origin in storyboard pixels (320, 0).
    pub const TOP_CENTRE: models::Vector2 = models::Vector2 { x: 320.0, y: 0.0 };

    /// The widescreen playfield top-centre origin in storyboard pixels (320, 0).
    pub const TOP_CENTRE_WIDESCREEN: models::Vector2 = models::Vector2 { x: 320.0, y: 0.0 };

    /// The compact playfield top-left origin in storyboard pixels (0, 0).
    pub const TOP_LEFT: models::Vector2 = models::Vector2 { x: 0.0, y: 0.0 };

    /// The widescreen playfield top-left origin in storyboard pixels (-107, 0).
    pub const TOP_LEFT_WIDESCREEN: models::Vector2 = models::Vector2 { x: -107.0, y: 0.0 };

    /// The compact playfield top-right origin in storyboard pixels (640, 0).
    pub const TOP_RIGHT: models::Vector2 = models::Vector2 { x: 640.0, y: 0.0 };

    /// The widescreen playfield top-right origin in storyboard pixels (747, 0).
    pub const TOP_RIGHT_WIDESCREEN: models::Vector2 = models::Vector2 { x: 747.0, y: 0.0 };

    /// The osu! playfield width in osu! pixels (512).
    pub const WIDTH: f64 = 512.0;

    /// Return the storyboard centre (320, 240).
    pub fn get_centre() -> Result<models::Vector2, Error> {
        let request = json!({ "op": "OsuPlayfield.getCentre" });
        crate::client::call::<models::Vector2>(request)
    }

    /// Return the stacking offset per stack step at object scale 1 (6.4 osu! pixels on both axes, applied negatively and scaled by circle size).
    pub fn get_hitobject_stacking_offset() -> Result<f64, Error> {
        let request = json!({ "op": "OsuPlayfield.getHitobjectStackingOffset" });
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the base osu! hit-object radius before circle-size scaling (64).
    pub fn get_object_radius() -> Result<f64, Error> {
        let request = json!({ "op": "OsuPlayfield.getObjectRadius" });
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the osu! playfield (editor grid) centre in playfield coordinates (256, 192).
    pub fn get_playfield_centre() -> Result<models::Vector2, Error> {
        let request = json!({ "op": "OsuPlayfield.getPlayfieldCentre" });
        crate::client::call::<models::Vector2>(request)
    }

    /// Return the osu! playfield (editor grid) size in osu! pixels (512x384).
    pub fn get_size() -> Result<models::Vector2, Error> {
        let request = json!({ "op": "OsuPlayfield.getSize" });
        crate::client::call::<models::Vector2>(request)
    }

    /// Return the compact storyboard bounds in storyboard coordinates: (0, 0) to (640, 480).
    pub fn get_storyboard_bounds() -> Result<models::Box2, Error> {
        let request = json!({ "op": "OsuPlayfield.getStoryboardBounds" });
        crate::client::call::<models::Box2>(request)
    }

    /// Return the offset added to playfield coordinates to produce storyboard coordinates: (64, 56).
    pub fn get_storyboard_offset() -> Result<models::Vector2, Error> {
        let request = json!({ "op": "OsuPlayfield.getStoryboardOffset" });
        crate::client::call::<models::Vector2>(request)
    }

    /// Return the compact storyboard canvas size used for playfield conversion (640x480).
    pub fn get_storyboard_size() -> Result<models::Vector2, Error> {
        let request = json!({ "op": "OsuPlayfield.getStoryboardSize" });
        crate::client::call::<models::Vector2>(request)
    }

    /// Return the widescreen storyboard bounds in storyboard coordinates: (-107, 0) to (747, 480).
    pub fn get_storyboard_widescreen_bounds() -> Result<models::Box2, Error> {
        let request = json!({ "op": "OsuPlayfield.getStoryboardWidescreenBounds" });
        crate::client::call::<models::Box2>(request)
    }

    /// Return the widescreen storyboard canvas size (854x480).
    pub fn get_storyboard_widescreen_size() -> Result<models::Vector2, Error> {
        let request = json!({ "op": "OsuPlayfield.getStoryboardWidescreenSize" });
        crate::client::call::<models::Vector2>(request)
    }
}

/// The stateless osb_client `Parsing` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Parsing;

impl Parsing {
    /// Serialize a beatmap model back to .osu text.
    pub fn export_osu(
        options: impl Into<ExportOsuOptions>,
    ) -> Result<models::ExportOsuResult, Error> {
        let options: ExportOsuOptions = options.into();
        crate::Client::export_osu(options.beatmap)
    }

    /// Pack the listed files into an .osz archive and return its manifest.
    pub fn export_osz(options: impl Into<OszExportOptions>) -> Result<models::OszManifest, Error> {
        let options: OszExportOptions = options.into();
        crate::Client::export_osz(&options.output, options.files)
    }

    /// Extract an .osz archive into a directory and return its manifest.
    pub fn import_osz(options: impl Into<OszImportOptions>) -> Result<models::OszManifest, Error> {
        let options: OszImportOptions = options.into();
        crate::Client::import_osz(&options.path, &options.output_dir)
    }

    /// Parse .osb storyboard text into a sprite-count summary.
    pub fn parse_osb(
        options: impl Into<TextRequestOptions>,
    ) -> Result<models::ParseOsbResult, Error> {
        let options: TextRequestOptions = options.into();
        crate::Client::parse_osb(&options.text)
    }

    /// Parse .osu beatmap text into the typed beatmap model.
    pub fn parse_osu(options: impl Into<TextRequestOptions>) -> Result<models::Beatmap, Error> {
        let options: TextRequestOptions = options.into();
        crate::Client::parse_beatmap(&options.text)
    }

    /// Parse a .osu beatmap file into the typed beatmap model.
    pub fn parse_osu_file(options: impl Into<PathOptions>) -> Result<models::Beatmap, Error> {
        let options: PathOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Parsing.parseOsuFile"));
        }
        crate::client::call::<models::Beatmap>(request)
    }

    /// Simplify a polyline with Douglas-Peucker tolerance.
    pub fn simplify(options: impl Into<SimplifyOptions>) -> Result<models::PointListResult, Error> {
        let options: SimplifyOptions = options.into();
        crate::Client::simplify(options.points, options.tolerance)
    }
}

/// The stateless osb_client `Procedural` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Procedural;

impl Procedural {
    /// Generate procedural sprite resources and return the manifest of written files.
    pub fn generate(
        options: impl Into<SpriteGenerateOptions>,
    ) -> Result<models::SpriteManifestResult, Error> {
        let options: SpriteGenerateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Procedural.generate"));
        }
        crate::client::call::<models::SpriteManifestResult>(request)
    }
}

/// The stateless osb_client `Scene2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Scene2d;

impl Scene2d {
    /// Append a child node, storyboard sprite or sprite group to a 2D scene and convert it into a 2D node.
    pub fn add_child(options: impl Into<Scene2dAddChildOptions>) -> Result<models::Scene2d, Error> {
        let options: Scene2dAddChildOptions = options.into();
        crate::Client::scene2d_add_child(models::Scene2dAddChildRequest {
            child: Box::new(options.child),
            scene: Box::new(options.scene),
        })
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 2D scene in one call.
    pub fn add_children(
        options: impl Into<Scene2dAddChildrenOptions>,
    ) -> Result<models::Scene2d, Error> {
        let options: Scene2dAddChildrenOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene2d.addChildren"));
        }
        crate::client::call::<models::Scene2d>(request)
    }

    /// Add a timeline context to a 2D scene and return the updated scene.
    pub fn add_timeline(
        options: impl Into<Scene2dAddTimelineOptions>,
    ) -> Result<models::Scene2d, Error> {
        let options: Scene2dAddTimelineOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene2d.addTimeline"));
        }
        crate::client::call::<models::Scene2d>(request)
    }

    /// Create a 2D line node value referencing a line texture.
    pub fn create_line(options: impl Into<Line2dCreateOptions>) -> Result<models::Node2d, Error> {
        let options: Line2dCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene2d.createLine"));
        }
        crate::client::call::<models::Node2d>(request)
    }

    /// Create a 2D mesh node value with an optional texture, origin and bitmap size.
    pub fn create_mesh(options: impl Into<Mesh2dCreateOptions>) -> Result<models::Node2d, Error> {
        let options: Mesh2dCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene2d.createMesh"));
        }
        crate::client::call::<models::Node2d>(request)
    }

    /// Create a 2D group node for a scene with an optional layer and name.
    pub fn create_node(
        options: impl Into<Scene2dCreateNodeOptions>,
    ) -> Result<models::Node2d, Error> {
        let options: Scene2dCreateNodeOptions = options.into();
        crate::Client::scene2d_create_node(models::Scene2dCreateNodeRequest {
            layer: Some(options.layer),
            layer_handle: None,
            name: Some(options.name),
        })
    }

    /// Create a 2D sprite node value with a texture path, origin and optional name.
    pub fn create_sprite(
        options: impl Into<Sprite2dCreateOptions>,
    ) -> Result<models::Node2d, Error> {
        let options: Sprite2dCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene2d.createSprite"));
        }
        crate::client::call::<models::Node2d>(request)
    }

    /// Create a 2D triangle node value referencing a triangle texture.
    pub fn create_triangle(
        options: impl Into<Triangle2dCreateOptions>,
    ) -> Result<models::Node2d, Error> {
        let options: Triangle2dCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene2d.createTriangle"));
        }
        crate::client::call::<models::Node2d>(request)
    }

    /// Bake a 2D scene of animated nodes into a storyboard model.
    pub fn generate(
        options: impl Into<Scene2dGenerateOptions>,
    ) -> Result<models::Storyboard, Error> {
        let options: Scene2dGenerateOptions = options.into();
        crate::Client::generate_scene2d(options.input)
    }

    /// Return the 2D scene's keyframed time span.
    pub fn time_range(
        options: impl Into<Scene2dTimeRangeOptions>,
    ) -> Result<models::Scene2dTimeRangeResult, Error> {
        let options: Scene2dTimeRangeOptions = options.into();
        crate::Client::scene2d_time_range(models::Scene2dTimeRangeRequest {
            scene: Box::new(options.scene),
        })
    }
}

/// The stateless osb_client `Scene3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Scene3d;

impl Scene3d {
    /// Append a child node, storyboard sprite or sprite group to a 3D scene and convert it into a 3D node.
    pub fn add_child(options: impl Into<Scene3dAddChildOptions>) -> Result<models::Scene3d, Error> {
        let options: Scene3dAddChildOptions = options.into();
        crate::Client::scene3d_add_child(models::Scene3dAddChildRequest {
            child: Box::new(options.child),
            scene: Box::new(options.scene),
        })
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 3D scene in one call.
    pub fn add_children(
        options: impl Into<Scene3dAddChildrenOptions>,
    ) -> Result<models::Scene3d, Error> {
        let options: Scene3dAddChildrenOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene3d.addChildren"));
        }
        crate::client::call::<models::Scene3d>(request)
    }

    /// Add a timeline context to a 3D scene and return the updated scene.
    pub fn add_timeline(
        options: impl Into<Scene3dAddTimelineOptions>,
    ) -> Result<models::Scene3d, Error> {
        let options: Scene3dAddTimelineOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene3d.addTimeline"));
        }
        crate::client::call::<models::Scene3d>(request)
    }

    /// Create a 3D line node for a scene with optional thickness and bitmap size.
    pub fn create_line(options: impl Into<Line3dCreateOptions>) -> Result<models::Node3d, Error> {
        let options: Line3dCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene3d.createLine"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Create a 3D mesh node for a scene with optional texture and bitmap size.
    pub fn create_mesh(options: impl Into<Mesh3dCreateOptions>) -> Result<models::Node3d, Error> {
        let options: Mesh3dCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene3d.createMesh"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Create an empty 3D group node for a scene with optional layer and name.
    pub fn create_node(options: impl Into<Node3dCreateOptions>) -> Result<models::Node3d, Error> {
        let options: Node3dCreateOptions = options.into();
        crate::Client::scene3d_create_node(models::Node3dCreateRequest {
            layer: options.layer.map(Some),
            layer_handle: None,
            name: options.name.map(Some),
        })
    }

    /// Create a 3D sprite node value with a texture path, origin and optional name.
    pub fn create_sprite(
        options: impl Into<Sprite3dCreateOptions>,
    ) -> Result<models::Node3d, Error> {
        let options: Sprite3dCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene3d.createSprite"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Create a 3D triangle node for a scene with a texture path and optional origin.
    pub fn create_triangle(
        options: impl Into<Triangle3dCreateOptions>,
    ) -> Result<models::Node3d, Error> {
        let options: Triangle3dCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Scene3d.createTriangle"));
        }
        crate::client::call::<models::Node3d>(request)
    }

    /// Bake a 3D scene into a storyboard model through a default 3D camera with resolved command spans; use World.generate to render through a hosted world camera.
    pub fn generate(
        options: impl Into<Scene3dGenerateOptions>,
    ) -> Result<models::BakedStoryboard, Error> {
        let options: Scene3dGenerateOptions = options.into();
        crate::Client::generate_scene3d(options.input)
    }

    /// Return the 3D scene's node and timeline keyframed time span.
    pub fn time_range(
        options: impl Into<Scene3dTimeRangeOptions>,
    ) -> Result<models::Scene3dTimeRangeResult, Error> {
        let options: Scene3dTimeRangeOptions = options.into();
        crate::Client::scene3d_time_range(models::Scene3dTimeRangeRequest {
            scene: Box::new(options.scene),
        })
    }
}

/// The stateless osb_client `Sprite2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Sprite2d;

impl Sprite2d {
    /// Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
    pub fn add_child(options: impl Into<Node2dAddChildOptions>) -> Result<models::Node2d, Error> {
        <Self as Object2dOps>::add_child(options)
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.
    pub fn add_children(
        options: impl Into<Node2dAddChildrenOptions>,
    ) -> Result<models::Node2d, Error> {
        <Self as Object2dOps>::add_children(options)
    }

    /// Sample a 2D object node's transform, opacity and color state at a time.
    pub fn state_at(
        options: impl Into<Object2dStateOptions>,
    ) -> Result<models::Object2dState, Error> {
        <Self as Object2dOps>::state_at(options)
    }
}

impl Object2dOps for Sprite2d {}
impl Sprite2dOps for Sprite2d {}

/// The stateless osb_client `Sprite3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Sprite3d;

impl Sprite3d {
    /// Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.
    pub fn add_child(options: impl Into<Node3dAddChildOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::add_child(options)
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.
    pub fn add_children(
        options: impl Into<Node3dAddChildrenOptions>,
    ) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::add_children(options)
    }

    /// Parse a glTF binary or text mesh into a 3D mesh node.
    pub fn parse_gltf(options: impl Into<ParseBytesOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_gltf(options)
    }

    /// Parse Wavefront OBJ text into a 3D mesh node.
    pub fn parse_obj(options: impl Into<ParseObjOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_obj(options)
    }

    /// Parse binary or text STL mesh data into a 3D mesh node.
    pub fn parse_stl(options: impl Into<ParseBytesOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_stl(options)
    }

    /// Apply a rotation-flip operation to a sampled 3D object state.
    pub fn rotation_flip(
        options: impl Into<Object3dRotationFlipOptions>,
    ) -> Result<models::Object3dState, Error> {
        <Self as Object3dOps>::rotation_flip(options)
    }

    /// Sample a 3D object node's world transform, opacity and depth state at a time.
    pub fn state_at(
        options: impl Into<Object3dStateOptions>,
    ) -> Result<models::Object3dState, Error> {
        <Self as Object3dOps>::state_at(options)
    }
}

impl Object3dOps for Sprite3d {}
impl Sprite3dOps for Sprite3d {}

/// The stateless osb_client `StoryboardField` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct StoryboardField;

impl StoryboardField {
    /// The compact storyboard bounds (0, 0) to (640, 480).
    pub const BOUNDS_COMPACT: models::Box2 = models::Box2 {
        max: models::Vector2 { x: 640.0, y: 480.0 },
        min: models::Vector2 { x: 0.0, y: 0.0 },
    };

    /// The widescreen storyboard bounds (-107, 0) to (747, 480).
    pub const BOUNDS_WIDESCREEN: models::Box2 = models::Box2 {
        max: models::Vector2 { x: 747.0, y: 480.0 },
        min: models::Vector2 { x: -107.0, y: 0.0 },
    };

    /// The storyboard canvas centre (320, 240).
    pub const CENTRE: models::Vector2 = models::Vector2 { x: 320.0, y: 240.0 };

    /// The storyboard height in pixels (480) for both aspect ratios.
    pub const HEIGHT: f64 = 480.0;

    /// The horizontal widescreen margin on each side of the compact canvas (107).
    pub const OFFSET_WIDESCREEN: f64 = 107.0;

    /// The compact 4:3 storyboard canvas size (640x480), the default generator resolution.
    pub const SIZE_COMPACT: models::Vector2 = models::Vector2 { x: 640.0, y: 480.0 };

    /// The widescreen 16:9 storyboard canvas size (854x480).
    pub const SIZE_WIDESCREEN: models::Vector2 = models::Vector2 { x: 854.0, y: 480.0 };

    /// The compact 4:3 storyboard width in pixels (640).
    pub const WIDTH_COMPACT: f64 = 640.0;

    /// The widescreen 16:9 storyboard width in pixels (854).
    pub const WIDTH_WIDESCREEN: f64 = 854.0;

    /// Return the compact storyboard bounds (0, 0) to (640, 480).
    pub fn get_bounds_compact() -> Result<models::Box2, Error> {
        let request = json!({ "op": "StoryboardField.getBoundsCompact" });
        crate::client::call::<models::Box2>(request)
    }

    /// Return the widescreen storyboard bounds (-107, 0) to (747, 480).
    pub fn get_bounds_widescreen() -> Result<models::Box2, Error> {
        let request = json!({ "op": "StoryboardField.getBoundsWidescreen" });
        crate::client::call::<models::Box2>(request)
    }

    /// Return the compact 4:3 storyboard canvas size (640x480).
    pub fn get_size_compact() -> Result<models::Vector2, Error> {
        let request = json!({ "op": "StoryboardField.getSizeCompact" });
        crate::client::call::<models::Vector2>(request)
    }

    /// Return the widescreen 16:9 storyboard canvas size (854x480).
    pub fn get_size_widescreen() -> Result<models::Vector2, Error> {
        let request = json!({ "op": "StoryboardField.getSizeWidescreen" });
        crate::client::call::<models::Vector2>(request)
    }
}

/// The stateless osb_client `Subdivision` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Subdivision;

impl Subdivision {
    /// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
    pub fn sprite(
        options: impl Into<SubdivisionOptions>,
    ) -> Result<models::SubdivisionResult, Error> {
        let options: SubdivisionOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Subdivision.sprite"));
        }
        crate::client::call::<models::SubdivisionResult>(request)
    }
}

/// The stateless osb_client `Text` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Text;

impl Text {
    /// Lay out text against a bitmap glyph atlas and return positioned glyphs.
    pub fn layout(
        options: impl Into<TextLayoutOptions>,
    ) -> Result<models::TextLayoutResult, Error> {
        let options: TextLayoutOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Text.layout"));
        }
        crate::client::call::<models::TextLayoutResult>(request)
    }

    /// Create a 3D text node ready to add to a scene from laid-out glyphs.
    pub fn plane(options: impl Into<TextLayoutOptions>) -> Result<models::Node3d, Error> {
        let options: TextLayoutOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Text.plane"));
        }
        crate::client::call::<models::Node3d>(request)
    }
}

/// The stateless osb_client `Timeline` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Timeline;

impl Timeline {
    /// Add a keyframe channel clip to a timeline at a start time.
    pub fn add(options: impl Into<TimelineAddOptions>) -> Result<models::TimelineTree, Error> {
        let options: TimelineAddOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.add"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Return every clip in a timeline tree in shared time coordinates.
    pub fn all_clips(
        options: impl Into<TimelineAllClipsOptions>,
    ) -> Result<Vec<models::TimelineClipItem>, Error> {
        let options: TimelineAllClipsOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.allClips"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Vec<models::TimelineClipItem>>(
            value,
        )?)
    }

    /// Dispatch a raw timeline helper by name.
    pub fn call(options: impl Into<HelperOptions>) -> Result<serde_json::Value, Error> {
        let options: HelperOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.call"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<serde_json::Value>(value)?)
    }

    /// Return the number of direct child timelines.
    pub fn child_count(options: impl Into<TimelineChildCountOptions>) -> Result<f64, Error> {
        let options: TimelineChildCountOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.childCount"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return the total number of clips across a timeline tree.
    pub fn clip_count(options: impl Into<TimelineClipCountOptions>) -> Result<f64, Error> {
        let options: TimelineClipCountOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.clipCount"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Return a timeline tree's latest clip end time.
    pub fn duration(options: impl Into<TimelineDurationOptions>) -> Result<f64, Error> {
        let options: TimelineDurationOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.duration"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<f64>(value)?)
    }

    /// Flatten a timeline tree and resolve every clip to absolute time.
    pub fn flush(options: impl Into<TimelineFlushOptions>) -> Result<models::TimelineTree, Error> {
        let options: TimelineFlushOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.flush"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Add a child timeline group and return the updated timeline.
    pub fn group(options: impl Into<TimelineGroupOptions>) -> Result<models::TimelineTree, Error> {
        let options: TimelineGroupOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.group"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Overlay another timeline's clips and children onto a timeline.
    pub fn merge(options: impl Into<TimelineMergeOptions>) -> Result<models::TimelineTree, Error> {
        let options: TimelineMergeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.merge"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Create an empty timeline model.
    #[allow(clippy::new_ret_no_self)]
    pub fn new() -> Result<models::TimelineTree, Error> {
        let request = json!({ "op": "Timeline.new" });
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Tile a timeline several times, optionally ping-ponging alternate copies.
    pub fn repeat(
        options: impl Into<TimelineRepeatOptions>,
    ) -> Result<models::TimelineTree, Error> {
        let options: TimelineRepeatOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.repeat"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Reverse a timeline in time about a start and end time.
    pub fn reverse(
        options: impl Into<TimelineReverseOptions>,
    ) -> Result<models::TimelineTree, Error> {
        let options: TimelineReverseOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.reverse"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Scale a timeline in time about an anchor by a factor.
    pub fn scale(options: impl Into<TimelineScaleOptions>) -> Result<models::TimelineTree, Error> {
        let options: TimelineScaleOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.scale"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Shift a timeline and its children by a delta in milliseconds.
    pub fn shift(options: impl Into<TimelineShiftOptions>) -> Result<models::TimelineTree, Error> {
        let options: TimelineShiftOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.shift"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Extract a sub-timeline over a time range and rebase it to zero.
    pub fn slice(options: impl Into<TimelineSliceOptions>) -> Result<models::TimelineTree, Error> {
        let options: TimelineSliceOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.slice"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Offset each clip in a timeline by an index times a step.
    pub fn stagger(
        options: impl Into<TimelineStaggerOptions>,
    ) -> Result<models::TimelineTree, Error> {
        let options: TimelineStaggerOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.stagger"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<models::TimelineTree>(value)?)
    }

    /// Return a timeline's occupied start and end time, or null when empty.
    pub fn time_range(
        options: impl Into<TimelineTimeRangeOptions>,
    ) -> Result<Option<models::TimeRangeResult>, Error> {
        let options: TimelineTimeRangeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("Timeline.timeRange"));
        }
        let value = crate::client::call::<serde_json::Value>(request)?;
        let value = value
            .get("value")
            .cloned()
            .unwrap_or(serde_json::Value::Null);
        Ok(serde_json::from_value::<Option<models::TimeRangeResult>>(
            value,
        )?)
    }
}

/// The stateless osb_client `TimelineContext` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct TimelineContext;

impl TimelineContext {
    /// Return the active .osu beatmap selected by a timeline's mapset and difficulty context.
    pub fn active_beatmap(
        options: impl Into<TimelineContextOptions>,
    ) -> Result<models::OptionalBeatmapResult, Error> {
        let options: TimelineContextOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.activeBeatmap"));
        }
        crate::client::call::<models::OptionalBeatmapResult>(request)
    }

    /// Add a scene to a timeline context; scenes may belong to worlds and timelines.
    pub fn add_scene(
        options: impl Into<TimelineContextAddSceneOptions>,
    ) -> Result<models::TimelineContext, Error> {
        let options: TimelineContextAddSceneOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.addScene"));
        }
        crate::client::call::<models::TimelineContext>(request)
    }

    /// Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.
    pub fn assign_difficulty(
        options: impl Into<TimelineContextAssignDifficultyOptions>,
    ) -> Result<models::TimelineContext, Error> {
        let options: TimelineContextAssignDifficultyOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.assignDifficulty"));
        }
        crate::client::call::<models::TimelineContext>(request)
    }

    /// Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.
    pub fn assign_mapset(
        options: impl Into<TimelineContextAssignMapsetOptions>,
    ) -> Result<models::TimelineContext, Error> {
        let options: TimelineContextAssignMapsetOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.assignMapset"));
        }
        crate::client::call::<models::TimelineContext>(request)
    }

    /// Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.
    pub fn context_info(
        options: impl Into<TimelineContextTimeOptions>,
    ) -> Result<models::TimelineContextInfo, Error> {
        let options: TimelineContextTimeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.contextInfo"));
        }
        crate::client::call::<models::TimelineContextInfo>(request)
    }

    /// Create an empty timeline context that can host scenes, mapsets and difficulties.
    pub fn create(
        options: impl Into<TimelineContextCreateOptions>,
    ) -> Result<models::TimelineContext, Error> {
        let options: TimelineContextCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.create"));
        }
        crate::client::call::<models::TimelineContext>(request)
    }

    /// Switch a timeline's active .osu difficulty by name.
    pub fn select_difficulty(
        options: impl Into<TimelineContextSelectDifficultyOptions>,
    ) -> Result<models::TimelineContext, Error> {
        let options: TimelineContextSelectDifficultyOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.selectDifficulty"));
        }
        crate::client::call::<models::TimelineContext>(request)
    }

    /// Switch a timeline's active mapset by name.
    pub fn select_mapset(
        options: impl Into<TimelineContextSelectMapsetOptions>,
    ) -> Result<models::TimelineContext, Error> {
        let options: TimelineContextSelectMapsetOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("TimelineContext.selectMapset"));
        }
        crate::client::call::<models::TimelineContext>(request)
    }
}

/// The stateless osb_client `Triangle2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Triangle2d;

impl Triangle2d {
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    pub fn create(options: impl Into<Triangle2dCreateOptions>) -> Result<models::Node2d, Error> {
        <Self as Triangle2dOps>::create(options)
    }

    /// Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
    pub fn add_child(options: impl Into<Node2dAddChildOptions>) -> Result<models::Node2d, Error> {
        <Self as Object2dOps>::add_child(options)
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.
    pub fn add_children(
        options: impl Into<Node2dAddChildrenOptions>,
    ) -> Result<models::Node2d, Error> {
        <Self as Object2dOps>::add_children(options)
    }

    /// Sample a 2D object node's transform, opacity and color state at a time.
    pub fn state_at(
        options: impl Into<Object2dStateOptions>,
    ) -> Result<models::Object2dState, Error> {
        <Self as Object2dOps>::state_at(options)
    }
}

impl Object2dOps for Triangle2d {}
impl Sprite2dOps for Triangle2d {}
impl Triangle2dOps for Triangle2d {}

/// The stateless osb_client `Triangle3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Triangle3d;

impl Triangle3d {
    /// Create a 3D triangle node with optional texture, origin and bitmap size.
    pub fn create(options: impl Into<Triangle3dCreateOptions>) -> Result<models::Node3d, Error> {
        <Self as Triangle3dOps>::create(options)
    }

    /// Append a child node, storyboard sprite or sprite group to a 3D object node and convert it into a 3D node.
    pub fn add_child(options: impl Into<Node3dAddChildOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::add_child(options)
    }

    /// Append several child nodes, storyboard sprites and sprite groups to a 3D object node in one call.
    pub fn add_children(
        options: impl Into<Node3dAddChildrenOptions>,
    ) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::add_children(options)
    }

    /// Parse a glTF binary or text mesh into a 3D mesh node.
    pub fn parse_gltf(options: impl Into<ParseBytesOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_gltf(options)
    }

    /// Parse Wavefront OBJ text into a 3D mesh node.
    pub fn parse_obj(options: impl Into<ParseObjOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_obj(options)
    }

    /// Parse binary or text STL mesh data into a 3D mesh node.
    pub fn parse_stl(options: impl Into<ParseBytesOptions>) -> Result<models::Node3d, Error> {
        <Self as Object3dOps>::parse_stl(options)
    }

    /// Apply a rotation-flip operation to a sampled 3D object state.
    pub fn rotation_flip(
        options: impl Into<Object3dRotationFlipOptions>,
    ) -> Result<models::Object3dState, Error> {
        <Self as Object3dOps>::rotation_flip(options)
    }

    /// Sample a 3D object node's world transform, opacity and depth state at a time.
    pub fn state_at(
        options: impl Into<Object3dStateOptions>,
    ) -> Result<models::Object3dState, Error> {
        <Self as Object3dOps>::state_at(options)
    }
}

impl Object3dOps for Triangle3d {}
impl Sprite3dOps for Triangle3d {}
impl Triangle3dOps for Triangle3d {}

/// The stateless osb_client `World` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct World;

impl World {
    /// Select the active world camera: the active-command camera with the largest index.
    pub fn active_camera(
        options: impl Into<WorldTimeOptions>,
    ) -> Result<models::ActiveItemResult, Error> {
        let options: WorldTimeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.activeCamera"));
        }
        crate::client::call::<models::ActiveItemResult>(request)
    }

    /// Select the active world scene: the active-command scene with the largest index.
    pub fn active_scene(
        options: impl Into<WorldTimeOptions>,
    ) -> Result<models::ActiveItemResult, Error> {
        let options: WorldTimeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.activeScene"));
        }
        crate::client::call::<models::ActiveItemResult>(request)
    }

    /// Select the active world timeline: the active-command timeline with the largest index.
    pub fn active_timeline(
        options: impl Into<WorldTimeOptions>,
    ) -> Result<models::ActiveItemResult, Error> {
        let options: WorldTimeOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.activeTimeline"));
        }
        crate::client::call::<models::ActiveItemResult>(request)
    }

    /// Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.
    pub fn add_camera(options: impl Into<WorldAddCameraOptions>) -> Result<models::World, Error> {
        let options: WorldAddCameraOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.addCamera"));
        }
        crate::client::call::<models::World>(request)
    }

    /// Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.
    pub fn add_scene(options: impl Into<WorldAddSceneOptions>) -> Result<models::World, Error> {
        let options: WorldAddSceneOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.addScene"));
        }
        crate::client::call::<models::World>(request)
    }

    /// Add a timeline context to a world; timelines may only belong to worlds and scenes.
    pub fn add_timeline(
        options: impl Into<WorldAddTimelineOptions>,
    ) -> Result<models::World, Error> {
        let options: WorldAddTimelineOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.addTimeline"));
        }
        crate::client::call::<models::World>(request)
    }

    /// Create an empty world value with its default 20x scene-space configuration (configurable 10x-50x), unbounded explicit world size and a node transform for elements in the world.
    pub fn create(options: impl Into<WorldCreateOptions>) -> Result<models::World, Error> {
        let options: WorldCreateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.create"));
        }
        crate::client::call::<models::World>(request)
    }

    /// Sample world-space depth-of-field opacity and blur for a camera distance.
    pub fn dof_at(
        options: impl Into<WorldDistanceOptions>,
    ) -> Result<models::WorldDofResult, Error> {
        let options: WorldDistanceOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.dofAt"));
        }
        crate::client::call::<models::WorldDofResult>(request)
    }

    /// Bake a world's active scene or world elements through its active camera and world space into a storyboard model.
    pub fn generate(options: impl Into<WorldGenerateOptions>) -> Result<models::Storyboard, Error> {
        let options: WorldGenerateOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.generate"));
        }
        crate::client::call::<models::Storyboard>(request)
    }

    /// Select the world-space LOD level for a distance in world units.
    pub fn lod_at(
        options: impl Into<WorldDistanceOptions>,
    ) -> Result<models::LodSampleResult, Error> {
        let options: WorldDistanceOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.lodAt"));
        }
        crate::client::call::<models::LodSampleResult>(request)
    }

    /// Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.
    pub fn space(options: impl Into<WorldOptions>) -> Result<models::WorldSpaceResult, Error> {
        let options: WorldOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.space"));
        }
        crate::client::call::<models::WorldSpaceResult>(request)
    }

    /// Return the keyframed time span across a world's scenes, cameras, timelines and world elements.
    pub fn time_range(options: impl Into<WorldOptions>) -> Result<models::TimeRangeResult, Error> {
        let options: WorldOptions = options.into();
        let mut request = serde_json::to_value(options)?;
        if let serde_json::Value::Object(map) = &mut request {
            map.insert("op".to_string(), json!("World.timeRange"));
        }
        crate::client::call::<models::TimeRangeResult>(request)
    }
}

/// The osb_client `Audio` client. `fft` is stateless; `get_fft` and
/// `audio_duration` need a live runtime.
pub struct Audio<'a> {
    sb: Option<&'a mut crate::Runtime>,
}

impl<'a> Audio<'a> {
    /// Return the duration of the runtime's loaded audio in milliseconds.
    pub fn audio_duration(&mut self) -> Result<f64, Error> {
        let sb = self
            .sb
            .as_mut()
            .ok_or_else(|| Error::Bridge("Audio.audioDuration needs a runtime".to_string()))?;
        let result: models::AudioDurationResult = sb.exec(json!({
            "op": "Audio.audioDuration"
        }))?;
        Ok(result.audio_duration)
    }

    /// Sample FFT magnitudes from a WAV file at a time with the requested bin count.
    pub fn fft(&self, options: impl Into<FftOptions>) -> Result<models::FftResult, Error> {
        let options: FftOptions = options.into();
        crate::Client::fft(
            &options.path,
            options.time.unwrap_or(0.0),
            options.magnitudes.unwrap_or(64).max(0) as usize,
        )
    }

    /// Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
    pub fn get_fft(
        &mut self,
        options: impl Into<GetFftOptions>,
    ) -> Result<models::FftResult, Error> {
        let options: GetFftOptions = options.into();
        let sb = self
            .sb
            .as_mut()
            .ok_or_else(|| Error::Bridge("Audio.getFft needs a runtime".to_string()))?;
        let mut request = json!({
            "op": "Audio.getFft",
            "time": options.time,
            "magnitudes": options.magnitudes,
        });
        if let Some(cutoff) = options.cutoff {
            request["cutoff"] = json!(cutoff);
        }
        if let Some(easing) = options.easing {
            request["easing"] = json!(easing);
        }
        sb.exec(request)
    }

    /// Return the dominant or custom FFT frequency in hertz.
    pub fn get_fft_frequency(
        &mut self,
        options: impl Into<FftFrequencyOptions>,
    ) -> Result<f64, Error> {
        let options: FftFrequencyOptions = options.into();
        let sb = self
            .sb
            .as_mut()
            .ok_or_else(|| Error::Bridge("Audio.getFftFrequency needs a runtime".to_string()))?;
        let mut request = json!({ "op": "Audio.getFftFrequency" });
        if let Some(path) = options.path {
            request["path"] = json!(path);
        }
        if let Some(custom) = options.custom_frequency {
            request["customFrequency"] = json!(custom);
        }
        let result: models::ScalarResult = sb.exec(request)?;
        Ok(result.value)
    }
}

impl crate::Disposable for Audio<'_> {
    fn dispose(self) {
        let _ = self;
    }
}

/// The osb_client `Generator` client owning a live storyboard runtime.
///
/// This is the only runtime client initialized explicitly. Remember to call
/// `dispose` or drop it after use to release its native runtime.
pub struct Generator {
    sb: crate::Runtime,
}

impl Default for Generator {
    fn default() -> Self {
        Self::new(GeneratorOptions::default())
    }
}

impl Generator {
    /// Creates a generator runtime with the given options or storyboard resolution.
    pub fn new(options: impl Into<GeneratorOptions>) -> Self {
        let options = options.into();
        crate::client::set_filesystem(options.context.filesystem);
        let width = options.context.width.unwrap_or(640.0);
        let height = options.context.height.unwrap_or(480.0);
        Generator {
            sb: crate::Runtime::new(width as f32, height as f32),
        }
    }

    /// Return the duration of the runtime's loaded audio in milliseconds.
    pub fn audio_duration(&mut self) -> Result<f64, Error> {
        let result: models::AudioDurationResult =
            self.sb.exec(json!({ "op": "Generator.audioDuration" }))?;
        Ok(result.audio_duration)
    }

    /// Return the currently selected beatmap, or null when none is loaded.
    pub fn beatmap(&mut self) -> Result<Option<models::Beatmap>, Error> {
        self.sb.exec(json!({ "op": "Generator.beatmap" }))
    }

    /// Snapshot the current storyboard so later changes can be rolled back.
    pub fn begin_transaction(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self
            .sb
            .exec(json!({ "op": "Generator.beginTransaction" }))?;
        Ok(())
    }

    /// Accept the most recent transaction snapshot and keep its changes.
    pub fn commit_transaction(&mut self) -> Result<bool, Error> {
        let result: models::BoolResult = self
            .sb
            .exec(json!({ "op": "Generator.commitTransaction" }))?;
        Ok(result.value)
    }

    /// Return the control point active in the loaded beatmap at a time.
    pub fn control_point_at(
        &mut self,
        options: impl Into<TimeOptions>,
    ) -> Result<Option<models::ControlPoint>, Error> {
        let options: TimeOptions = options.into();
        self.sb
            .exec(json!({ "op": "Generator.controlPointAt", "time": options.time }))
    }

    /// Create an audio client bound to this generator's runtime.
    pub fn create_audio(&mut self) -> Result<Audio<'_>, Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Generator.createAudio" }))?;
        Ok(Audio {
            sb: Some(&mut self.sb),
        })
    }

    /// Create an anonymous nested child group beneath a layer selected like getLayer.
    pub fn create_group(
        &mut self,
        options: impl Into<LayerHandleOptions>,
    ) -> Result<Group<'_>, Error> {
        let options: LayerHandleOptions = options.into();
        let mut request = json!({ "op": "Generator.createGroup" });
        if let Some(name) = options.name {
            request["name"] = json!(name);
        }
        if let Some(index) = options.index {
            request["index"] = json!(index);
        }
        if let Some(osb_layer) = options.osb_layer {
            request["osbLayer"] = json!(osb_layer);
        }
        let result: models::LayerHandle = self.sb.exec(request)?;
        Ok(Group {
            sb: &mut self.sb,
            handle: result,
        })
    }

    /// Find a generator or world camera by index or name.
    pub fn get_camera(
        &mut self,
        key: impl crate::IntoObjectLookup,
    ) -> Result<models::SceneCameraValue, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getCamera" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Find a 2D generator or world camera by index or name.
    pub fn get_camera2d(
        &mut self,
        key: impl crate::IntoObjectLookup,
    ) -> Result<models::Camera2d, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getCamera2d" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Find a 3D generator or world camera by index or name.
    pub fn get_camera3d(
        &mut self,
        key: impl crate::IntoObjectLookup,
    ) -> Result<models::Camera3d, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getCamera3d" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Find a storyboard group by index or name.
    pub fn get_group(&mut self, key: impl crate::IntoObjectLookup) -> Result<Group<'_>, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getGroup" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        let handle: models::LayerHandle = self.sb.exec(request)?;
        Ok(Group {
            sb: &mut self.sb,
            handle,
        })
    }

    /// Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
    pub fn get_layer(
        &mut self,
        options: impl Into<LayerHandleOptions>,
    ) -> Result<Layer<'_>, Error> {
        let options: LayerHandleOptions = options.into();
        let mut request = json!({ "op": "Generator.getLayer" });
        if let Some(name) = options.name {
            request["name"] = json!(name);
        }
        if let Some(index) = options.index {
            request["index"] = json!(index);
        }
        if let Some(osb_layer) = options.osb_layer {
            request["osbLayer"] = json!(osb_layer);
        }
        let result: models::LayerHandle = self.sb.exec(request)?;
        Ok(Layer {
            sb: &mut self.sb,
            handle: result,
        })
    }

    /// Find a generator or scene node by index or name.
    pub fn get_node(&mut self, key: impl crate::IntoObjectLookup) -> Result<models::Node3d, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getNode" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Find a generator or 2D scene node by index or name.
    pub fn get_node2d(
        &mut self,
        key: impl crate::IntoObjectLookup,
    ) -> Result<models::Node2d, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getNode2d" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Find a generator or 3D scene node by index or name.
    pub fn get_node3d(
        &mut self,
        key: impl crate::IntoObjectLookup,
    ) -> Result<models::Node3d, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getNode3d" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Find a generator scene by index or name.
    pub fn get_scene(&mut self, key: impl crate::IntoObjectLookup) -> Result<models::Scene, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getScene" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Find the generator runtime's world by index or name.
    pub fn get_world(&mut self, key: impl crate::IntoObjectLookup) -> Result<models::World, Error> {
        let lookup = key.into_object_lookup();
        let mut request = json!({ "op": "Generator.getWorld" });
        match lookup {
            crate::ObjectLookup::Index(index) => request["index"] = json!(index),
            crate::ObjectLookup::Name(name) => request["name"] = json!(name),
        }
        self.sb.exec(request)
    }

    /// Import .osb storyboard text into the active storyboard and return its sprite count.
    pub fn import_osb(&mut self, options: impl Into<TextRequestOptions>) -> Result<i32, Error> {
        let options: TextRequestOptions = options.into();
        let result: models::ImportOsbResult = self
            .sb
            .exec(json!({ "op": "Generator.importOsb", "text": options.text }))?;
        Ok(result.sprite_count)
    }

    /// Parse .osu text and make it the active beatmap.
    pub fn load_beatmap(
        &mut self,
        options: impl Into<TextRequestOptions>,
    ) -> Result<models::LoadBeatmapResult, Error> {
        let options: TextRequestOptions = options.into();
        self.sb
            .exec(json!({ "op": "Generator.loadBeatmap", "text": options.text }))
    }

    /// Return a deterministic random number in the requested range.
    pub fn random(&mut self, options: impl Into<RandomOptions>) -> Result<f64, Error> {
        let options: RandomOptions = options.into();
        let result: models::RandomResult = self
            .sb
            .exec(json!({ "op": "Generator.random", "max": options.max, "min": options.min }))?;
        Ok(result.value)
    }

    /// Restore the storyboard to the most recent transaction snapshot.
    pub fn rollback_transaction(&mut self) -> Result<bool, Error> {
        let result: models::BoolResult = self
            .sb
            .exec(json!({ "op": "Generator.rollbackTransaction" }))?;
        Ok(result.value)
    }

    /// Return the number of sprites in the generated storyboard.
    pub fn sprite_count(&mut self) -> Result<i32, Error> {
        let result: models::SpriteCountResult =
            self.sb.exec(json!({ "op": "Generator.spriteCount" }))?;
        Ok(result.sprite_count)
    }

    /// Return the current storyboard model built by the generator.
    pub fn storyboard(&mut self) -> Result<models::Storyboard, Error> {
        self.sb.exec(json!({ "op": "Generator.storyboard" }))
    }

    /// Return the red timing point active in the loaded beatmap at a time.
    pub fn timing_point_at(
        &mut self,
        options: impl Into<TimeOptions>,
    ) -> Result<models::ControlPoint, Error> {
        let options: TimeOptions = options.into();
        self.sb
            .exec(json!({ "op": "Generator.timingPointAt", "time": options.time }))
    }
}

impl crate::Disposable for Generator {
    fn dispose(self) {
        let _ = self;
    }
}

impl Drop for Generator {
    fn drop(&mut self) {
        let _ = &mut self.sb;
    }
}

/// The osb_client `Layer` client bound to a live runtime.
pub struct Layer<'a> {
    sb: &'a mut crate::Runtime,
    handle: models::LayerHandle,
}

impl<'a> Layer<'a> {
    /// The layer's handle.
    pub fn handle(&self) -> models::LayerHandle {
        self.handle.clone()
    }

    /// Record a depth index on the layer or group for ordering diagnostics and exports.
    pub fn add_index(&mut self, options: impl Into<GroupAddIndexOptions>) -> Result<(), Error> {
        let options: GroupAddIndexOptions = options.into();
        let _: models::OkResult = self.sb.exec(
            json!({ "op": "Layer.addIndex", "layer": self.handle.layer, "index": options.index }),
        )?;
        Ok(())
    }

    /// Move the layer or group to a different standard osu! layer.
    pub fn change_position(
        &mut self,
        options: impl Into<GroupChangePositionOptions>,
    ) -> Result<(), Error> {
        let options: GroupChangePositionOptions = options.into();
        let _: models::OkResult = self.sb.exec(json!({ "op": "Layer.changePosition", "layer": self.handle.layer, "osbLayer": options.osb_layer }))?;
        Ok(())
    }

    /// Create an animation sprite on a layer or group and return its layer/sprite handle.
    pub fn create_animation(
        &mut self,
        options: impl Into<CreateAnimationOptions>,
    ) -> Result<Animation<'_>, Error> {
        let options: CreateAnimationOptions = options.into();
        let handle: models::Handle = self.sb.exec(json!({
            "op": "Layer.createAnimation",
            "layerHandle": self.handle.layer,
            "path": options.path,
            "frames": options.frames,
            "frameDelay": options.frame_delay,
            "loopType": options.loop_type,
            "origin": options.origin,
            "position": options.position,
        }))?;
        Ok(Animation {
            sprite: Sprite {
                sb: &mut *self.sb,
                handle,
            },
        })
    }

    /// Create a nested child group under this layer or group and return its handle.
    pub fn create_group(&mut self) -> Result<Group<'_>, Error> {
        let handle: models::LayerHandle = self
            .sb
            .exec(json!({ "op": "Layer.createGroup", "layer": self.handle.layer }))?;
        Ok(Group {
            sb: &mut *self.sb,
            handle,
        })
    }

    /// Create a sound sample on a layer or group and return its layer/sample handle.
    pub fn create_sample(
        &mut self,
        options: impl Into<CreateSampleOptions>,
    ) -> Result<Sample<'_>, Error> {
        let options: CreateSampleOptions = options.into();
        let mut request = json!({
            "op": "Layer.createSample",
            "layerHandle": self.handle.layer,
            "path": options.path,
            "time": options.time,
            "volume": options.volume.unwrap_or(100.0),
        });
        if let Some(layer) = options.layer {
            request["layer"] = json!(layer);
        }
        let handle: models::SampleHandle = self.sb.exec(request)?;
        Ok(Sample {
            sb: &mut *self.sb,
            layer: handle.layer,
            sample: handle.sample,
        })
    }

    /// Create a sprite on a layer or group and return its layer/sprite handle.
    pub fn create_sprite(
        &mut self,
        options: impl Into<CreateSpriteOptions>,
    ) -> Result<Sprite<'_>, Error> {
        let options: CreateSpriteOptions = options.into();
        let mut request = json!({
            "op": "Layer.createSprite",
            "layerHandle": self.handle.layer,
            "path": options.path,
            "origin": options.origin,
        });
        if let Some(position) = options.position {
            request["position"] = json!(position);
        }
        if let Some(layer) = options.layer {
            request["layer"] = json!(layer);
        }
        let handle: models::Handle = self.sb.exec(request)?;
        Ok(Sprite {
            sb: &mut *self.sb,
            handle,
        })
    }

    /// Discard the layer or group and its contents from the storyboard, returning the top-level layer count.
    pub fn discard(&mut self) -> Result<i32, Error> {
        let result: models::GroupDiscardResult = self
            .sb
            .exec(json!({ "op": "Layer.discard", "layer": self.handle.layer }))?;
        Ok(result.layer_count)
    }

    /// Exclude a sprite from storyboard output and report whether it existed.
    pub fn discard_sprite(&mut self, sprite: i32) -> Result<bool, Error> {
        let result: models::BoolResult = self.sb.exec(
            json!({ "op": "Layer.discardSprite", "layer": self.handle.layer, "sprite": sprite }),
        )?;
        Ok(result.value)
    }

    /// Flush zero-duration sprites from the layer or group and return the removed count.
    pub fn flush(&mut self) -> Result<i32, Error> {
        let result: models::GroupFlushResult = self
            .sb
            .exec(json!({ "op": "Layer.flush", "layer": self.handle.layer }))?;
        Ok(result.removed)
    }

    /// Return the layer or group's recorded depth indexes with their lowest and highest bounds.
    pub fn indexes(&mut self) -> Result<models::GroupIndexesResult, Error> {
        self.sb
            .exec(json!({ "op": "Layer.indexes", "layer": self.handle.layer }))
    }

    /// Move the layer or group first among its siblings so it draws below them.
    pub fn move_to_bottom(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self
            .sb
            .exec(json!({ "op": "Layer.moveToBottom", "layer": self.handle.layer }))?;
        Ok(())
    }

    /// Move the layer or group last among its siblings so it draws above them.
    pub fn move_to_top(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self
            .sb
            .exec(json!({ "op": "Layer.moveToTop", "layer": self.handle.layer }))?;
        Ok(())
    }

    /// Set whether the layer or group emits its children in reverse depth order.
    pub fn reverse_depth(
        &mut self,
        options: impl Into<GroupReverseDepthOptions>,
    ) -> Result<(), Error> {
        let options: GroupReverseDepthOptions = options.into();
        let _: models::OkResult = self.sb.exec(json!({ "op": "Layer.reverseDepth", "layer": self.handle.layer, "value": options.value }))?;
        Ok(())
    }
}

impl crate::Disposable for Layer<'_> {
    fn dispose(self) {
        let _ = self;
    }
}

/// The osb_client `Group` client bound to a live runtime.
pub struct Group<'a> {
    sb: &'a mut crate::Runtime,
    handle: models::LayerHandle,
}

impl<'a> Group<'a> {
    /// The group's handle.
    pub fn handle(&self) -> models::LayerHandle {
        self.handle.clone()
    }

    /// Record a depth index on the group for ordering diagnostics and exports.
    pub fn add_index(&mut self, options: impl Into<GroupAddIndexOptions>) -> Result<(), Error> {
        let options: GroupAddIndexOptions = options.into();
        let _: models::OkResult = self.sb.exec(
            json!({ "op": "Group.addIndex", "layer": self.handle.layer, "index": options.index }),
        )?;
        Ok(())
    }

    /// Move the group to a different standard osu! layer.
    pub fn change_position(
        &mut self,
        options: impl Into<GroupChangePositionOptions>,
    ) -> Result<(), Error> {
        let options: GroupChangePositionOptions = options.into();
        let _: models::OkResult = self.sb.exec(json!({ "op": "Group.changePosition", "layer": self.handle.layer, "osbLayer": options.osb_layer }))?;
        Ok(())
    }

    /// Remove all transform commands from the group and report whether any were cleared.
    pub fn clear_all_commands(
        &mut self,
        options: impl Into<GroupClearOptions>,
    ) -> Result<bool, Error> {
        let options: GroupClearOptions = options.into();
        let mut request = json!({ "op": "Group.clearAllCommands", "layer": self.handle.layer });
        if let Some(from_time) = options.from_time {
            request["fromTime"] = json!(from_time);
        }
        if let Some(to_time) = options.to_time {
            request["toTime"] = json!(to_time);
        }
        if let Some(clean_cut) = options.clean_cut {
            request["cleanCut"] = json!(clean_cut);
        }
        let result: models::BoolResult = self.sb.exec(request)?;
        Ok(result.value)
    }

    /// Clear group transform commands matching a kind or time range.
    pub fn clear_commands(
        &mut self,
        options: impl Into<GroupClearCommandsOptions>,
    ) -> Result<bool, Error> {
        let options: GroupClearCommandsOptions = options.into();
        let mut request = json!({ "op": "Group.clearCommands", "layer": self.handle.layer, "kind": options.kind });
        if let Some(from_time) = options.from_time {
            request["fromTime"] = json!(from_time);
        }
        if let Some(to_time) = options.to_time {
            request["toTime"] = json!(to_time);
        }
        if let Some(clean_cut) = options.clean_cut {
            request["cleanCut"] = json!(clean_cut);
        }
        let result: models::BoolResult = self.sb.exec(request)?;
        Ok(result.value)
    }

    /// Append a transform command to the group that applies vector math to all descendant sprites.
    pub fn command(&mut self, options: impl Into<GroupCommandOptions>) -> Result<(), Error> {
        let options: GroupCommandOptions = options.into();
        let mut request = json!({
            "op": "Group.command",
            "layer": self.handle.layer,
            "kind": options.kind,
            "startTime": options.start_time,
            "endTime": options.end_time,
            "easing": options.easing,
        });
        if let Some(start) = options.start {
            request["start"] = json!(start);
        }
        if let Some(end) = options.end {
            request["end"] = json!(end);
        }
        if let Some(parameter) = options.parameter {
            request["parameter"] = json!(parameter);
        }
        if let Some(cubic_bezier) = options.cubic_bezier {
            request["cubicBezier"] = json!(cubic_bezier);
        }
        let _: models::OkResult = self.sb.exec(request)?;
        Ok(())
    }

    /// Return command counts, costs, bounds and diagnostics for the group transform.
    pub fn command_stats(&mut self) -> Result<models::SpriteCommandStats, Error> {
        self.sb
            .exec(json!({ "op": "Group.commandStats", "layer": self.handle.layer }))
    }

    /// Return the group's transform commands, loops and triggers.
    pub fn commands(&mut self) -> Result<models::SpriteCommandsResult, Error> {
        self.sb
            .exec(json!({ "op": "Group.commands", "layer": self.handle.layer }))
    }

    /// Create an animation sprite inside this group and return its layer/sprite handle.
    pub fn create_animation(
        &mut self,
        options: impl Into<CreateAnimationOptions>,
    ) -> Result<Animation<'_>, Error> {
        let options: CreateAnimationOptions = options.into();
        let handle: models::Handle = self.sb.exec(json!({
            "op": "Group.createAnimation",
            "layerHandle": self.handle.layer,
            "path": options.path,
            "frames": options.frames,
            "frameDelay": options.frame_delay,
            "loopType": options.loop_type,
            "origin": options.origin,
            "position": options.position,
        }))?;
        Ok(Animation {
            sprite: Sprite {
                sb: &mut *self.sb,
                handle,
            },
        })
    }

    /// Create a nested child group inside this group and return its handle.
    pub fn create_group(&mut self) -> Result<Group<'_>, Error> {
        let handle: models::LayerHandle = self
            .sb
            .exec(json!({ "op": "Group.createGroup", "layer": self.handle.layer }))?;
        Ok(Group {
            sb: &mut *self.sb,
            handle,
        })
    }

    /// Create a sound sample inside this group and return its layer/sample handle.
    pub fn create_sample(
        &mut self,
        options: impl Into<CreateSampleOptions>,
    ) -> Result<Sample<'_>, Error> {
        let options: CreateSampleOptions = options.into();
        let handle: models::SampleHandle = self.sb.exec(json!({
            "op": "Group.createSample",
            "layerHandle": self.handle.layer,
            "path": options.path,
            "time": options.time,
            "volume": options.volume.unwrap_or(100.0),
        }))?;
        Ok(Sample {
            sb: &mut *self.sb,
            layer: handle.layer,
            sample: handle.sample,
        })
    }

    /// Create a sprite inside this group and return its layer/sprite handle.
    pub fn create_sprite(
        &mut self,
        options: impl Into<CreateSpriteOptions>,
    ) -> Result<Sprite<'_>, Error> {
        let options: CreateSpriteOptions = options.into();
        let mut request = json!({
            "op": "Group.createSprite",
            "layerHandle": self.handle.layer,
            "path": options.path,
            "origin": options.origin,
        });
        if let Some(position) = options.position {
            request["position"] = json!(position);
        }
        let handle: models::Handle = self.sb.exec(request)?;
        Ok(Sprite {
            sb: &mut *self.sb,
            handle,
        })
    }

    /// Discard the group and its contents from the storyboard, returning the top-level layer count.
    pub fn discard(&mut self) -> Result<i32, Error> {
        let result: models::GroupDiscardResult = self
            .sb
            .exec(json!({ "op": "Group.discard", "layer": self.handle.layer }))?;
        Ok(result.layer_count)
    }

    /// Exclude a direct child sprite of the group from output and report whether it existed.
    pub fn discard_sprite(&mut self, sprite: i32) -> Result<bool, Error> {
        let result: models::BoolResult = self.sb.exec(
            json!({ "op": "Group.discardSprite", "layer": self.handle.layer, "sprite": sprite }),
        )?;
        Ok(result.value)
    }

    /// Flush zero-duration sprites from the group and return the removed count.
    pub fn flush(&mut self) -> Result<i32, Error> {
        let result: models::GroupFlushResult = self
            .sb
            .exec(json!({ "op": "Group.flush", "layer": self.handle.layer }))?;
        Ok(result.removed)
    }

    /// Check whether the group's sampled bounds intersect the screen at a time.
    pub fn in_screen_bounds(
        &mut self,
        options: impl Into<GroupBoundsOptions>,
    ) -> Result<bool, Error> {
        let options: GroupBoundsOptions = options.into();
        let mut request = json!({
            "op": "Group.inScreenBounds",
            "layer": self.handle.layer,
            "time": options.time,
            "size": options.size,
        });
        if let Some(bounds) = options.bounds {
            request["bounds"] = json!(bounds);
        }
        if let Some(origin_offset) = options.origin_offset {
            request["originOffset"] = json!(origin_offset);
        }
        let result: models::BoolResult = self.sb.exec(request)?;
        Ok(result.value)
    }

    /// Return the group's recorded depth indexes with their lowest and highest bounds.
    pub fn indexes(&mut self) -> Result<models::GroupIndexesResult, Error> {
        self.sb
            .exec(json!({ "op": "Group.indexes", "layer": self.handle.layer }))
    }

    /// Return whether any group transform command is active at the requested time.
    pub fn is_active(&mut self, options: impl Into<GroupTimeOptions>) -> Result<bool, Error> {
        let options: GroupTimeOptions = options.into();
        let result: models::BoolResult = self.sb.exec(
            json!({ "op": "Group.isActive", "layer": self.handle.layer, "time": options.time }),
        )?;
        Ok(result.value)
    }

    /// Move the group first among its siblings so it draws below them.
    pub fn move_to_bottom(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self
            .sb
            .exec(json!({ "op": "Group.moveToBottom", "layer": self.handle.layer }))?;
        Ok(())
    }

    /// Move the group last among its siblings so it draws above them.
    pub fn move_to_top(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self
            .sb
            .exec(json!({ "op": "Group.moveToTop", "layer": self.handle.layer }))?;
        Ok(())
    }

    /// Set whether the group's children are emitted in reverse depth order.
    pub fn reverse_depth(
        &mut self,
        options: impl Into<GroupReverseDepthOptions>,
    ) -> Result<(), Error> {
        let options: GroupReverseDepthOptions = options.into();
        let _: models::OkResult = self.sb.exec(json!({ "op": "Group.reverseDepth", "layer": self.handle.layer, "value": options.value }))?;
        Ok(())
    }

    /// Return the sound samples directly attached to this group.
    pub fn samples(&mut self) -> Result<models::SamplesResult, Error> {
        self.sb
            .exec(json!({ "op": "Group.samples", "layer": self.handle.layer }))
    }

    /// Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
    pub fn set_initial_state(
        &mut self,
        options: impl Into<GroupInitialStateOptions>,
    ) -> Result<models::SpriteState, Error> {
        let options: GroupInitialStateOptions = options.into();
        let mut request = json!({ "op": "Group.setInitialState", "layer": self.handle.layer });
        if let Some(position) = options.position {
            request["position"] = json!(position);
        }
        if let Some(scale) = options.scale {
            request["scale"] = json!(scale);
        }
        if let Some(rotation) = options.rotation {
            request["rotation"] = json!(rotation);
        }
        if let Some(opacity) = options.opacity {
            request["opacity"] = json!(opacity);
        }
        if let Some(color) = options.color {
            request["color"] = json!(color);
        }
        if let Some(anchor) = options.anchor {
            request["anchor"] = json!(anchor);
        }
        if let Some(additive) = options.additive {
            request["additive"] = json!(additive);
        }
        if let Some(flip_h) = options.flip_h {
            request["flipH"] = json!(flip_h);
        }
        if let Some(flip_v) = options.flip_v {
            request["flipV"] = json!(flip_v);
        }
        self.sb.exec(request)
    }

    /// Return the sprites directly attached to this group.
    pub fn sprites(&mut self) -> Result<models::SpritesResult, Error> {
        self.sb
            .exec(json!({ "op": "Group.sprites", "layer": self.handle.layer }))
    }

    /// Sample the group's transform state at a time.
    pub fn state_at(
        &mut self,
        options: impl Into<GroupTimeOptions>,
    ) -> Result<models::SpriteState, Error> {
        let options: GroupTimeOptions = options.into();
        self.sb.exec(
            json!({ "op": "Group.stateAt", "layer": self.handle.layer, "time": options.time }),
        )
    }

    /// Return the group's transform command time span.
    pub fn time_range(&mut self) -> Result<models::TimeRangeResult, Error> {
        self.sb
            .exec(json!({ "op": "Group.timeRange", "layer": self.handle.layer }))
    }
}

impl crate::Disposable for Group<'_> {
    fn dispose(self) {
        let _ = self;
    }
}

/// The osb_client `Sprite` client bound to a live runtime.
pub struct Sprite<'a> {
    sb: &'a mut crate::Runtime,
    handle: models::Handle,
}

impl<'a> Sprite<'a> {
    /// The sprite's layer handle.
    pub fn layer(&self) -> i32 {
        self.handle.layer
    }

    /// The sprite's index within its layer.
    pub fn sprite(&self) -> i32 {
        self.handle.sprite
    }

    /// Append a typed sprite command such as move, scale, fade or parameter.
    pub fn command(&mut self, options: impl Into<CommandOptions>) -> Result<(), Error> {
        let options: CommandOptions = options.into();
        let mut request = json!({
            "op": "Sprite.command",
            "kind": options.kind,
            "layer": self.handle.layer,
            "sprite": self.handle.sprite,
            "startTime": options.start_time,
            "endTime": options.end_time,
            "easing": options.easing,
        });
        if let Some(start) = options.start {
            request["start"] = json!(start);
        }
        if let Some(end) = options.end {
            request["end"] = json!(end);
        }
        if let Some(parameter) = options.parameter {
            request["parameter"] = json!(parameter);
        }
        let _: models::OkResult = self.sb.exec(request)?;
        Ok(())
    }

    /// Close the most recent loop or trigger command group on the sprite.
    pub fn end_group(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Sprite.endGroup", "layer": self.handle.layer, "sprite": self.handle.sprite }))?;
        Ok(())
    }

    /// Return the sprite's identifier, texture, origin and initial state.
    pub fn info(&mut self) -> Result<models::SpriteInfo, Error> {
        self.sb.exec(json!({ "op": "Sprite.info", "layer": self.handle.layer, "sprite": self.handle.sprite }))
    }

    /// Start a loop command group on the sprite with a count and start time.
    pub fn start_loop_group(
        &mut self,
        options: impl Into<StartLoopGroupOptions>,
    ) -> Result<(), Error> {
        let options: StartLoopGroupOptions = options.into();
        let _: models::OkResult = self.sb.exec(json!({ "op": "Sprite.startLoopGroup", "layer": self.handle.layer, "sprite": self.handle.sprite, "startTime": options.start_time, "count": options.count }))?;
        Ok(())
    }

    /// Start a trigger command group on the sprite with a name, time span and group id.
    pub fn start_trigger_group(
        &mut self,
        options: impl Into<StartTriggerGroupOptions>,
    ) -> Result<(), Error> {
        let options: StartTriggerGroupOptions = options.into();
        let _: models::OkResult = self.sb.exec(json!({ "op": "Sprite.startTriggerGroup", "layer": self.handle.layer, "sprite": self.handle.sprite, "name": options.name, "startTime": options.start_time, "endTime": options.end_time, "group": options.group }))?;
        Ok(())
    }

    /// Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
    pub fn state_at(
        &mut self,
        options: impl Into<SpriteTimeOptions>,
    ) -> Result<models::SpriteState, Error> {
        let options: SpriteTimeOptions = options.into();
        self.sb.exec(json!({ "op": "Sprite.stateAt", "layer": self.handle.layer, "sprite": self.handle.sprite, "time": options.time }))
    }
}

impl crate::Disposable for Sprite<'_> {
    fn dispose(self) {
        let _ = self;
    }
}

/// The osb_client `Animation` client bound to a live runtime.
pub struct Animation<'a> {
    sprite: Sprite<'a>,
}

impl<'a> Animation<'a> {
    /// The animation's layer handle.
    pub fn layer(&self) -> i32 {
        self.sprite.layer()
    }

    /// The animation's index within its layer.
    pub fn sprite(&self) -> i32 {
        self.sprite.sprite()
    }

    /// Return the effective end time of the animation sprite in milliseconds.
    pub fn end_time(&mut self) -> Result<f64, Error> {
        let result: models::ScalarResult = self.sprite.sb.exec(json!({ "op": "Animation.endTime", "layer": self.sprite.handle.layer, "sprite": self.sprite.handle.sprite }))?;
        Ok(result.value)
    }

    /// Return the frame index active at the requested time.
    pub fn frame_at(
        &mut self,
        options: impl Into<SpriteTimeOptions>,
    ) -> Result<models::FrameIndexResult, Error> {
        let options: SpriteTimeOptions = options.into();
        self.sprite.sb.exec(json!({ "op": "Animation.frameAt", "layer": self.sprite.handle.layer, "sprite": self.sprite.handle.sprite, "time": options.time }))
    }

    /// Return the animation sprite's initial state and frame metadata.
    pub fn info(&mut self) -> Result<models::SpriteInfo, Error> {
        self.sprite.sb.exec(json!({ "op": "Animation.info", "layer": self.sprite.handle.layer, "sprite": self.sprite.handle.sprite }))
    }

    /// Return the duration of one complete animation loop in milliseconds.
    pub fn loop_duration(&mut self) -> Result<f64, Error> {
        let result: models::ScalarResult = self.sprite.sb.exec(json!({ "op": "Animation.loopDuration", "layer": self.sprite.handle.layer, "sprite": self.sprite.handle.sprite }))?;
        Ok(result.value)
    }

    /// Return the frame-numbered texture path active at the requested time.
    pub fn texture_path_at(
        &mut self,
        options: impl Into<SpriteTimeOptions>,
    ) -> Result<String, Error> {
        let options: SpriteTimeOptions = options.into();
        let result: models::StringResult = self.sprite.sb.exec(json!({ "op": "Animation.texturePathAt", "layer": self.sprite.handle.layer, "sprite": self.sprite.handle.sprite, "time": options.time }))?;
        Ok(result.value)
    }
}

impl<'a> std::ops::Deref for Animation<'a> {
    type Target = Sprite<'a>;
    fn deref(&self) -> &Self::Target {
        &self.sprite
    }
}

impl<'a> std::ops::DerefMut for Animation<'a> {
    fn deref_mut(&mut self) -> &mut Self::Target {
        &mut self.sprite
    }
}

impl crate::Disposable for Animation<'_> {
    fn dispose(self) {
        let _ = self;
    }
}

/// The osb_client `Sample` client bound to a live runtime.
pub struct Sample<'a> {
    sb: &'a mut crate::Runtime,
    layer: i32,
    sample: i32,
}

impl<'a> Sample<'a> {
    /// The sample's layer handle.
    pub fn layer(&self) -> i32 {
        self.layer
    }

    /// The sample's index within its layer.
    pub fn sample(&self) -> i32 {
        self.sample
    }

    /// Create a sound sample on a target layer and return its handle.
    pub fn create(&mut self, options: impl Into<CreateSampleOptions>) -> Result<Sample<'_>, Error> {
        let options: CreateSampleOptions = options.into();
        let mut request = json!({ "op": "Sample.create", "path": options.path, "time": options.time, "volume": options.volume.unwrap_or(100.0) });
        if let Some(layer) = options.layer {
            request["layer"] = json!(layer);
        }
        let handle: models::SampleHandle = self.sb.exec(request)?;
        Ok(Sample {
            sb: &mut *self.sb,
            layer: handle.layer,
            sample: handle.sample,
        })
    }

    /// Return a sample's path, time, volume and exclusion state.
    pub fn info(&mut self) -> Result<models::SampleInfo, Error> {
        self.sb
            .exec(json!({ "op": "Sample.info", "layer": self.layer, "sample": self.sample }))
    }

    /// Set whether a sample is excluded from storyboard output.
    pub fn set_exclude(&mut self, options: impl Into<SampleExcludeOptions>) -> Result<(), Error> {
        let options: SampleExcludeOptions = options.into();
        let _: models::OkResult = self.sb.exec(json!({ "op": "Sample.setExclude", "layer": self.layer, "sample": self.sample, "exclude": options.exclude }))?;
        Ok(())
    }

    /// Write a sample as its .osb line with optional export settings.
    pub fn write_osb(
        &mut self,
        options: impl Into<SampleWriteOsbOptions>,
    ) -> Result<String, Error> {
        let options: SampleWriteOsbOptions = options.into();
        let _ = &options;
        let result: models::StringResult = self
            .sb
            .exec(json!({ "op": "Sample.writeOsb", "layer": self.layer, "sample": self.sample }))?;
        Ok(result.value)
    }
}

impl crate::Disposable for Sample<'_> {
    fn dispose(self) {
        let _ = self;
    }
}

struct StoryboardRuntimeGuard {
    runtime: Option<Generator>,
    dispose: bool,
}

impl Drop for StoryboardRuntimeGuard {
    fn drop(&mut self) {
        if let Some(runtime) = self.runtime.take() {
            if self.dispose {
                drop(runtime);
            } else {
                std::mem::forget(runtime);
            }
        }
    }
}

/// Creates an osb_client generator, runs `callback` with it and drops the runtime
/// afterwards, including when the callback returns an error or panics.
pub fn create_storyboard<T, E, F>(callback: F) -> Result<T, E>
where
    E: From<Error>,
    F: FnOnce(&mut Generator) -> Result<T, E>,
{
    create_storyboard_with(crate::StoryboardOptions::default(), callback)
}

/// Creates an osb_client generator with `options`, runs `callback` with it and
/// drops the runtime afterwards unless `options.dispose` is false, including
/// when the callback returns an error or panics. Accepts `StoryboardOptions`, a
/// width, or a `(width, height)` tuple.
pub fn create_storyboard_with<T, E, F>(
    options: impl Into<crate::StoryboardOptions>,
    callback: F,
) -> Result<T, E>
where
    E: From<Error>,
    F: FnOnce(&mut Generator) -> Result<T, E>,
{
    let options = options.into();
    let mut guard = StoryboardRuntimeGuard {
        runtime: Some(Generator::new(GeneratorOptions::from(options.context))),
        dispose: options.dispose,
    };
    callback(guard.runtime.as_mut().expect("osb_client generator"))
}

fn helper(op: &str, options: HelperOptions) -> Result<Value, Error> {
    let result: models::HelperResult = crate::client::call(json!({
        "op": op,
        "name": options.name,
        "input": options.input.unwrap_or(Value::Object(Default::default())),
    }))?;
    Ok(result.value.unwrap_or(Value::Null))
}

fn helper_command_list(
    op: &str,
    options: HelperOptions,
) -> Result<Vec<models::StoryboardCommand>, Error> {
    let result: models::CommandListResult = crate::client::call(json!({
        "op": op,
        "name": options.name,
        "input": options.input.unwrap_or(Value::Object(Default::default())),
    }))?;
    Ok(result.value)
}

/// The composed stateless osb_client, mirroring the other SDKs' entry points.
pub struct Client {
    pub beatmap: Beatmap,
    pub camera2d: Camera2d,
    pub camera3d: Camera3d,
    pub color: Color,
    pub command: Command,
    pub control_point: ControlPoint,
    pub core: Core,
    pub curve: Curve,
    pub diagnostics: Diagnostics,
    pub easing: Easing,
    pub helpers: Helpers,
    pub io: IO,
    pub image: Image,
    pub image_gen: ImageGen,
    pub keyframe: Keyframe,
    pub line2d: Line2d,
    pub line3d: Line3d,
    pub r#loop: Loop,
    pub math: Math,
    pub media: Media,
    pub mesh2d: Mesh2d,
    pub mesh3d: Mesh3d,
    pub node2d: Node2d,
    pub node3d: Node3d,
    pub object2d: Object2d,
    pub object3d: Object3d,
    pub optimize: Optimize,
    pub orientation: Orientation,
    pub origin: Origin,
    pub osu_playfield: OsuPlayfield,
    pub parsing: Parsing,
    pub procedural: Procedural,
    pub scene2d: Scene2d,
    pub scene3d: Scene3d,
    pub sprite2d: Sprite2d,
    pub sprite3d: Sprite3d,
    pub storyboard_field: StoryboardField,
    pub subdivision: Subdivision,
    pub text: Text,
    pub timeline: Timeline,
    pub timeline_context: TimelineContext,
    pub triangle2d: Triangle2d,
    pub triangle3d: Triangle3d,
    pub world: World,
}

impl Default for Client {
    fn default() -> Self {
        Self::new()
    }
}

impl Client {
    pub fn new() -> Self {
        Client {
            beatmap: Beatmap,
            camera2d: Camera2d,
            camera3d: Camera3d,
            color: Color,
            command: Command,
            control_point: ControlPoint,
            core: Core,
            curve: Curve,
            diagnostics: Diagnostics,
            easing: Easing,
            helpers: Helpers,
            io: IO,
            image: Image,
            image_gen: ImageGen,
            keyframe: Keyframe,
            line2d: Line2d,
            line3d: Line3d,
            r#loop: Loop,
            math: Math,
            media: Media,
            mesh2d: Mesh2d,
            mesh3d: Mesh3d,
            node2d: Node2d,
            node3d: Node3d,
            object2d: Object2d,
            object3d: Object3d,
            optimize: Optimize,
            orientation: Orientation,
            origin: Origin,
            osu_playfield: OsuPlayfield,
            parsing: Parsing,
            procedural: Procedural,
            scene2d: Scene2d,
            scene3d: Scene3d,
            sprite2d: Sprite2d,
            sprite3d: Sprite3d,
            storyboard_field: StoryboardField,
            subdivision: Subdivision,
            text: Text,
            timeline: Timeline,
            timeline_context: TimelineContext,
            triangle2d: Triangle2d,
            triangle3d: Triangle3d,
            world: World,
        }
    }
}
