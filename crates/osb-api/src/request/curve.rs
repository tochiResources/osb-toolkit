#[allow(unused_imports)]
use super::*;

/// A curve query.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct CurveRequest {
    /// The curve.
    pub curve: CurveSpec,
}

/// A curve query at a parametric or arc-length position.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CurvePointRequest {
    /// The curve.
    pub curve: CurveSpec,
    /// The position in `0.0..=1.0`.
    pub t: f64,
    /// Sample by arc length instead of the raw parameter (default `false`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub by_arc_length: Option<bool>,
}

/// A curve sampling request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct CurveSampleRequest {
    /// The curve.
    pub curve: CurveSpec,
    /// The number of points to sample.
    pub count: usize,
    /// Sample by arc length instead of the raw parameter (default `false`).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub by_arc_length: Option<bool>,
}

/// A Douglas-Peucker simplification request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct SimplifyRequest {
    /// The polyline to simplify.
    pub points: Vec<Vector2>,
    /// The maximum deviation to allow.
    pub tolerance: f64,
}

/// A curve offset request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct CurveOffsetRequest {
    /// The curve.
    pub curve: CurveSpec,
    /// The signed offset along the curve's local normal.
    pub distance: f64,
}

/// A curve hit-test request.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
pub struct CurveDistanceRequest {
    /// The curve.
    pub curve: CurveSpec,
    /// The query point.
    pub point: Vector2,
}

/// An FFT request against the runtime's loaded audio.
#[derive(Debug, Clone, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct GetFftRequest {
    /// Sample time in milliseconds.
    pub time: f64,
    /// Number of frequency bins.
    pub magnitudes: usize,
    /// The easing applied across the bins.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub easing: Option<OsbEasing>,
    /// A normalization cut-off fraction in `0..=1`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub cutoff: Option<f64>,
    /// Optional audio path (relative to the mapset root) to sample instead of
    /// the loaded audio.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub path: Option<String>,
    /// Whether to duplicate each bin into separate channel values.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub split_channels: Option<bool>,
    /// Spectrum stretch factor (1.0 by default).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub stretch: Option<f64>,
    /// Number of raw FFT floating-point values (default 1024).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub floating_point_values: Option<usize>,
    /// Output length multiplier (source default 10 for advanced sampling).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub length_multiplier: Option<usize>,
    /// A frequency cut-off in hertz (enables advanced spectrum sampling).
    #[serde(skip_serializing_if = "Option::is_none")]
    pub frequency_cutoff: Option<f64>,
}

/// The anchor offset for an origin.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct GetOriginVectorRequest {
    /// The sprite anchor origin.
    pub origin: OsbOrigin,
    /// The sprite width.
    pub width: f64,
    /// The sprite height.
    pub height: f64,
}

/// Whether a rotated sprite's bounding box intersects the widescreen
/// storyboard area.
#[derive(Debug, Clone, Copy, Serialize, Deserialize, ToSchema)]
pub struct InScreenBoundsRequest {
    /// The sprite centre position.
    pub position: Vector2,
    /// The sprite size.
    pub size: Vector2,
    /// The rotation in radians.
    pub rotation: f64,
    /// The anchor offset (from `GetOriginVector`).
    pub origin: Vector2,
}

/// A request to switch a sprite to another texture at a time with a hard cut.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteSwitchTextureRequest {
    /// The layer index the sprite lives on.
    pub layer: usize,
    /// The sprite index within its layer.
    pub sprite: usize,
    /// The switch time in milliseconds.
    pub time: f64,
    /// The new texture path (relative to the mapset).
    pub texture_path: String,
    /// How long the old sprite keeps drawing after `time`, in milliseconds.
    #[serde(default)]
    pub overlap: f64,
}

/// Set a sprite's (or animation's) static configuration: name, export flags and
/// After Effects-style in/out points. Output clips the commands to the points:
/// commands crossing a point are split there and the state at the in point is
/// held, like a texture switch, so motion stays continuous.
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SpriteConfigureRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sprite handle.
    pub sprite: usize,
    /// The sprite's name.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub name: Option<String>,
    /// Whether the sprite is excluded from output.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub exclude: Option<bool>,
    /// The command split threshold for `.osb` export.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub command_split_threshold: Option<f64>,
    /// The in/out point pairs the object is active in, replacing the current
    /// ones (an empty list clears them). Either point of a pair may be left
    /// open: it then runs to the first or last command. Pairs are resolved into
    /// ordered, merged timespans.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub active_spans: Option<Vec<ActiveSpan>>,
}

/// Set a sample's static configuration: export flag and in/out points (a
/// sample playing outside them is dropped from output).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct SampleConfigureRequest {
    /// The layer handle.
    pub layer: usize,
    /// The sample handle.
    pub sample: usize,
    /// Whether the sample is excluded from output.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub exclude: Option<bool>,
    /// The in/out point pairs the object is active in, replacing the current
    /// ones (an empty list clears them). Either point of a pair may be left
    /// open: it then runs to the first or last command. Pairs are resolved into
    /// ordered, merged timespans.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub active_spans: Option<Vec<ActiveSpan>>,
}

/// Set a layer's or group's static configuration: reverse depth and in/out
/// points applied to every sprite and sample in it (intersected with their own).
#[derive(Debug, Clone, PartialEq, Serialize, Deserialize, ToSchema)]
#[serde(rename_all = "camelCase")]
pub struct LayerConfigureRequest {
    /// The layer or group handle.
    pub layer: usize,
    /// Whether children are emitted in reverse order.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub reverse_depth: Option<bool>,
    /// The in/out point pairs the object is active in, replacing the current
    /// ones (an empty list clears them). Either point of a pair may be left
    /// open: it then runs to the first or last command. Pairs are resolved into
    /// ordered, merged timespans.
    #[serde(default, skip_serializing_if = "Option::is_none")]
    pub active_spans: Option<Vec<ActiveSpan>>,
}
