//! The osb_client high-level Rust clients: one class per contract tag with
//! `<X>Options` inputs, mirroring the generated osb_client clients in the other SDKs.
//!
//! The stateless classes wrap `crate::Client`; [`Runtime`] owns a live
//! [`crate::Runtime`] and exposes the handle-bound `Generator`, `Layer` and
//! `Sprite` clients.

use serde_json::{json, Value};

use crate::error::Error;
use crate::models;

/// An easing evaluation request.
#[derive(Clone, Debug)]
pub struct ApplyEasingOptions {
    /// The easing function.
    pub easing: models::Easing,
    /// The normalized time in `0.0..=1.0`.
    pub t: f64,
}

/// A circular-arc sampling request.
#[derive(Clone, Debug)]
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
    pub count: Option<i32>,
}

/// A sprite-atlas packing request.
#[derive(Clone, Debug)]
pub struct AtlasOptions {
    /// The maximum atlas width in pixels.
    pub max_width: i32,
    /// The atlas output path.
    pub output: String,
    /// The frame image paths.
    pub paths: Vec<String>,
    /// The padding between frames in pixels (default `0`).
    pub padding: Option<i32>,
}

/// A polygon boolean request.
#[derive(Clone, Debug)]
pub struct BooleanOptions {
    /// The clip polygon.
    pub clip: Vec<models::Vector2>,
    /// The operation to apply.
    pub operation: models::BooleanOperation,
    /// The subject polygon.
    pub subject: Vec<models::Vector2>,
}

/// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
#[derive(Clone, Debug)]
pub struct CommandOptions {
    /// The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
    pub kind: String,
    /// The command start time in milliseconds.
    pub start_time: f64,
    /// The command end time in milliseconds.
    pub end_time: f64,
    /// The easing function.
    pub easing: models::Easing,
    /// The start value (scalar, point or color).
    pub start: Option<serde_json::Value>,
    /// The end value (scalar, point or color).
    pub end: Option<serde_json::Value>,
    /// The `parameter` value.
    pub parameter: Option<models::ParameterType>,
    /// An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.
    pub cubic_bezier: Option<Vec<f64>>,
    /// The `endValue` value.
    pub end_value: Option<models::CommandValue>,
    /// The `startValue` value.
    pub start_value: Option<models::CommandValue>,
}

/// Create an animation sprite.
#[derive(Clone, Debug)]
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
    /// The target layer name (omitted when `layerHandle` is set).
    pub layer: Option<String>,
}

/// Create a sound sample on a layer.
#[derive(Clone, Debug)]
pub struct CreateSampleOptions {
    /// The sample path (relative to the mapset).
    pub path: String,
    /// The sample time in milliseconds.
    pub time: f64,
    /// The sample volume (`0..=100`).
    pub volume: Option<f64>,
    /// The target layer name (omitted when `layerHandle` is set).
    pub layer: Option<String>,
}

/// Create a sprite.
#[derive(Clone, Debug)]
pub struct CreateSpriteOptions {
    /// The texture path (relative to the mapset).
    pub path: String,
    /// The sprite anchor origin.
    pub origin: models::OsbOrigin,
    /// The `position` value.
    pub position: Option<models::Vector2>,
    /// The target layer name (omitted when `layerHandle` is set).
    pub layer: Option<String>,
}

/// A curve hit-test request.
#[derive(Clone, Debug)]
pub struct CurveDistanceOptions {
    /// The curve.
    pub curve: models::CurveSpec,
    /// The query point.
    pub point: models::Vector2,
}

/// A curve offset request.
#[derive(Clone, Debug)]
pub struct CurveOffsetOptions {
    /// The curve.
    pub curve: models::CurveSpec,
    /// The signed offset along the curve's local normal.
    pub distance: f64,
}

/// A curve query.
#[derive(Clone, Debug)]
pub struct CurveOptions {
    /// The curve.
    pub curve: models::CurveSpec,
}

/// A curve query at a parametric or arc-length position.
#[derive(Clone, Debug)]
pub struct CurvePointOptions {
    /// The curve.
    pub curve: models::CurveSpec,
    /// The position in `0.0..=1.0`.
    pub t: f64,
    /// Sample by arc length instead of the raw parameter (default `false`).
    pub by_arc_length: Option<bool>,
}

/// A curve sampling request.
#[derive(Clone, Debug)]
pub struct CurveSampleOptions {
    /// The number of points to sample.
    pub count: i32,
    /// The curve.
    pub curve: models::CurveSpec,
    /// Sample by arc length instead of the raw parameter (default `false`).
    pub by_arc_length: Option<bool>,
}

/// A named-or-custom easing evaluation request.
#[derive(Clone, Debug)]
pub struct EasingValueOptions {
    /// The normalized time in `0.0..=1.0`.
    pub t: f64,
    /// The `easing` value.
    pub easing: Option<models::Easing>,
    /// A CSS-style cubic-bezier's control points `[x1, y1, x2, y2]`.
    pub cubic_bezier: Option<Vec<f64>>,
}

/// An ellipse sampling request.
#[derive(Clone, Debug)]
pub struct EllipseOptions {
    /// The ellipse centre.
    pub center: models::Vector2,
    /// The horizontal radius.
    pub radius_x: f64,
    /// The vertical radius.
    pub radius_y: f64,
    /// The number of points (default `64`).
    pub count: Option<i32>,
}

/// An image-sequence encoding request (frames -> video).
#[derive(Clone, Debug)]
pub struct EncodeVideoOptions {
    /// The input filename pattern (e.g. `frames/frame_%04d.png`).
    pub input_pattern: String,
    /// The output video path.
    pub output: String,
    /// The frame rate.
    pub fps: f64,
    /// The video codec (default `libx264`).
    pub codec: Option<String>,
    /// The constant-rate-factor quality (`0`-`51`; lower is better).
    pub crf: Option<i32>,
    /// The output pixel format (default `yuv420p`).
    pub pixel_format: Option<String>,
}

/// A request to export a beatmap as `.osu` text.
#[derive(Clone, Debug)]
pub struct ExportOsuOptions {
    /// The beatmap to serialize.
    pub beatmap: models::Beatmap,
}

/// An audio-extraction request (media -> audio file).
#[derive(Clone, Debug)]
pub struct ExtractAudioOptions {
    /// The input media path.
    pub input: String,
    /// The output audio path (its extension selects the format).
    pub output: String,
}

/// A frame-extraction request (video -> image sequence).
#[derive(Clone, Debug)]
pub struct ExtractFramesOptions {
    /// The input media path.
    pub input: String,
    /// The directory to write frames into.
    pub output_dir: String,
    /// The maximum number of frames to extract.
    pub count: Option<i32>,
    /// The end time in seconds (exclusive).
    pub end: Option<f64>,
    /// The sampling rate (frames per second); defaults to the source rate.
    pub fps: Option<f64>,
    /// Scale frames to this height.
    pub height: Option<i32>,
    /// The output pixel format (default `png` for frames).
    pub pixel_format: Option<String>,
    /// The start time in seconds.
    pub start: Option<f64>,
    /// Scale frames to this width.
    pub width: Option<i32>,
}

/// Query the FFT frequency for an audio path or custom override.
#[derive(Clone, Debug)]
pub struct FftFrequencyOptions {
    /// A positive custom frequency override in hertz.
    pub custom_frequency: Option<f64>,
    /// Optional audio path (relative to the mapset root) to inspect.
    pub path: Option<String>,
}

/// An FFT request against a `.wav` file.
#[derive(Clone, Debug)]
pub struct FftOptions {
    /// Path to the audio file.
    pub path: String,
    /// A normalization cut-off fraction in `0..=1`.
    pub cutoff: Option<f64>,
    /// The `easing` value.
    pub easing: Option<models::Easing>,
    /// Number of raw FFT floating-point values (default 1024).
    pub floating_point_values: Option<i32>,
    /// A frequency cut-off in hertz.
    pub frequency_cutoff: Option<f64>,
    /// Output length multiplier (source default 10 for advanced sampling).
    pub length_multiplier: Option<i32>,
    /// Number of frequency bins.
    pub magnitudes: Option<i32>,
    /// Whether to duplicate each bin into separate channel values.
    pub split_channels: Option<bool>,
    /// Spectrum stretch factor (1.0 by default).
    pub stretch: Option<f64>,
    /// Sample time in milliseconds.
    pub time: Option<f64>,
}

/// A curve-fitting request: approximate a polyline with cubic Béziers.
#[derive(Clone, Debug)]
pub struct FitOptions {
    /// The points to fit.
    pub points: Vec<models::Vector2>,
    /// The maximum allowed deviation.
    pub tolerance: f64,
}

/// An FFT request against the runtime's loaded audio.
#[derive(Clone, Debug)]
pub struct GetFftOptions {
    /// Sample time in milliseconds.
    pub time: f64,
    /// Number of frequency bins.
    pub magnitudes: i32,
    /// A normalization cut-off fraction in `0..=1`.
    pub cutoff: Option<f64>,
    /// The `easing` value.
    pub easing: Option<models::Easing>,
    /// Number of raw FFT floating-point values (default 1024).
    pub floating_point_values: Option<i32>,
    /// A frequency cut-off in hertz (enables advanced spectrum sampling).
    pub frequency_cutoff: Option<f64>,
    /// Output length multiplier (source default 10 for advanced sampling).
    pub length_multiplier: Option<i32>,
    /// Optional audio path (relative to the mapset root) to sample instead of the loaded audio.
    pub path: Option<String>,
    /// Whether to duplicate each bin into separate channel values.
    pub split_channels: Option<bool>,
    /// Spectrum stretch factor (1.0 by default).
    pub stretch: Option<f64>,
}

/// The anchor offset for an origin.
#[derive(Clone, Debug)]
pub struct GetOriginVectorOptions {
    /// The sprite anchor origin.
    pub origin: models::OsbOrigin,
    /// The sprite width.
    pub width: f64,
    /// The sprite height.
    pub height: f64,
}

/// A motion-graphics helper call: a helper `name` plus its input.
#[derive(Clone, Debug)]
pub struct HelperOptions {
    /// The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
    pub name: String,
    /// The helper's input (a keyframe channel, a command list, or its parameters).
    pub input: Option<serde_json::Value>,
}

/// An image processing request: read `path`, apply `options`, write `output`.
#[derive(Clone, Debug)]
pub struct ImageProcessOptions {
    /// The processing options.
    pub options: models::ImageOptions,
    /// The output file path (its extension selects the format).
    pub output: String,
    /// The input file path.
    pub path: String,
}

/// Whether a rotated sprite's bounding box intersects the widescreen storyboard area.
#[derive(Clone, Debug)]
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

/// Resolve (or create) a layer by name.
#[derive(Clone, Debug)]
pub struct LayerHandleOptions {
    /// The layer name.
    pub name: String,
}

/// A `Line2d.create` request.
#[derive(Clone, Debug)]
pub struct Line2dCreateOptions {
    /// The line texture path.
    pub texture_path: String,
    /// The texture size used for scale conversion.
    pub bitmap_size: Option<Vec<f64>>,
    /// The `origin` value.
    pub origin: Option<models::OsbOrigin>,
}

/// A line-segment intersection request.
#[derive(Clone, Debug)]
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

/// A `Mesh2d.create` request.
#[derive(Clone, Debug)]
pub struct Mesh2dCreateOptions {
    /// The texture size used for scale conversion.
    pub bitmap_size: Option<Vec<f64>>,
    /// A label for debugging.
    pub name: Option<String>,
    /// The `origin` value.
    pub origin: Option<models::OsbOrigin>,
    /// The default texture path.
    pub texture_path: Option<String>,
}

/// A `Node3d.create` request: an empty group node.
#[derive(Clone, Debug)]
pub struct Node3dCreateOptions {
    /// The `layer` value.
    pub layer: Option<models::OsbLayer>,
    /// A label for debugging.
    pub name: Option<String>,
}

/// An `.osb` optimization request.
#[derive(Clone, Debug)]
pub struct OptimizeOptions {
    /// The optimization options.
    pub options: models::OptimizeOptionsInput,
    /// The `.osb` storyboard text.
    pub text: String,
    /// The `exportSettings` value.
    pub export_settings: Option<models::ExportSettingsInput>,
}

/// An `.osu` optimization request.
#[derive(Clone, Debug)]
pub struct OptimizeOsuOptions {
    /// The `.osu` beatmap text.
    pub text: String,
}

/// A live-model optimization/export request.
#[derive(Clone, Debug)]
pub struct OptimizeStoryboardOptions {
    /// The optimization options.
    pub options: models::OptimizeOptionsInput,
    /// The storyboard model (`Generator.storyboard` shape).
    pub storyboard: models::Storyboard,
    /// The `exportSettings` value.
    pub export_settings: Option<models::ExportSettingsInput>,
}

/// An `.osz` export request.
#[derive(Clone, Debug)]
pub struct OszExportOptions {
    /// The files to pack (they are stored under their base names).
    pub files: Vec<String>,
    /// The output `.osz` path.
    pub output: String,
}

/// An `.osz` import request.
#[derive(Clone, Debug)]
pub struct OszImportOptions {
    /// The directory to extract into.
    pub output_dir: String,
    /// The `.osz` path.
    pub path: String,
}

/// A request carrying a single file path.
#[derive(Clone, Debug)]
pub struct PathOptions {
    /// The input file path.
    pub path: String,
}

/// A deterministic random request.
#[derive(Clone, Debug)]
pub struct RandomOptions {
    /// The exclusive upper bound.
    pub max: f64,
    /// The inclusive lower bound.
    pub min: f64,
}

/// A shape-rendering request: a canvas, a background and a shape list.
#[derive(Clone, Debug)]
pub struct RenderShapesOptions {
    /// The canvas width in pixels.
    pub width: i32,
    /// The canvas height in pixels.
    pub height: i32,
    /// The shapes to draw, in order.
    pub shapes: Vec<models::Shape>,
    /// The output file path (its extension selects the format).
    pub output: String,
    /// The `background` value.
    pub background: Option<models::RgbaColor>,
    /// Render at `n`x and downsample for anti-aliasing (default `1`).
    pub supersample: Option<i32>,
}

/// A `Scene2d.addChild` request: append a node to a scene's root.
#[derive(Clone, Debug)]
pub struct Scene2dAddChildOptions {
    /// The node to append.
    pub child: models::Node2dInput,
    /// The scene to update.
    pub scene: models::Scene2dInput,
}

/// A `Scene2d.createNode` request: an empty group node.
#[derive(Clone, Debug)]
pub struct Scene2dCreateNodeOptions {
    /// The `layer` value.
    pub layer: Option<models::OsbLayer>,
    /// A label for debugging.
    pub name: Option<String>,
}

/// A `Scene2d.createSprite` request: a sprite leaf.
#[derive(Clone, Debug)]
pub struct Scene2dCreateSpriteOptions {
    /// The sprite anchor origin.
    pub origin: models::OsbOrigin,
    /// The texture path (relative to the mapset).
    pub texture_path: String,
    /// Whether the sprite composites additively.
    pub additive: Option<bool>,
}

/// A `Scene2d.generate` request: a plain 2D scene.
#[derive(Clone, Debug)]
pub struct Scene2dGenerateOptions {
    /// The 2D scene.
    pub input: models::Scene2dInput,
}

/// A `Scene2d.timeRange` request: read a scene's keyframed span.
#[derive(Clone, Debug)]
pub struct Scene2dTimeRangeOptions {
    /// The scene to inspect.
    pub scene: models::Scene2dInput,
}

/// A `Scene3d.addChild` request: append a node to a scene's root list.
#[derive(Clone, Debug)]
pub struct Scene3dAddChildOptions {
    /// The node to append.
    pub child: models::Node3dInput,
    /// The scene to update.
    pub scene: models::Scene3dInput,
}

/// A `Scene3d.createSprite` request: a sprite node.
#[derive(Clone, Debug)]
pub struct Scene3dCreateSpriteOptions {
    /// The sprite texture path.
    pub texture_path: String,
    /// Whether the sprite composites additively.
    pub additive: Option<bool>,
    /// The sprite anchor origin id (`0..8`).
    pub origin: Option<i32>,
}

/// A `Scene3d.generate` request: a plain 3D scene.
#[derive(Clone, Debug)]
pub struct Scene3dGenerateOptions {
    /// The 3D scene.
    pub input: models::Scene3dInput,
}

/// A `Scene3d.timeRange` request: read a scene's keyframed span.
#[derive(Clone, Debug)]
pub struct Scene3dTimeRangeOptions {
    /// The scene to inspect.
    pub scene: models::Scene3dInput,
}

/// Record a depth index on a segment.
#[derive(Clone, Debug)]
pub struct SegmentAddIndexOptions {
    /// The index to record.
    pub index: f64,
}

/// Move a segment to another osu! layer (`ChangePosition`).
#[derive(Clone, Debug)]
pub struct SegmentChangePositionOptions {
    /// The destination osu! layer.
    pub osb_layer: models::OsbLayer,
}

/// Set a segment's reverse-depth flag.
#[derive(Clone, Debug)]
pub struct SegmentReverseDepthOptions {
    /// Whether children are emitted in reverse order.
    pub value: bool,
}

/// A Douglas-Peucker simplification request.
#[derive(Clone, Debug)]
pub struct SimplifyOptions {
    /// The polyline to simplify.
    pub points: Vec<models::Vector2>,
    /// The maximum deviation to allow.
    pub tolerance: f64,
}

/// A sprite handle pair plus a sample time.
#[derive(Clone, Debug)]
pub struct SpriteTimeOptions {
    /// The sample time in milliseconds.
    pub time: f64,
}

/// Start a loop group.
#[derive(Clone, Debug)]
pub struct StartLoopGroupOptions {
    /// The loop start time in milliseconds.
    pub start_time: f64,
    /// The number of iterations.
    pub count: f64,
}

/// Start a trigger group.
#[derive(Clone, Debug)]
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

/// A storyboard-to-video export request.
#[derive(Clone, Debug)]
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
    pub audio_path: Option<String>,
    /// The constant-rate-factor quality (`0`-`51`; lower is better).
    pub crf: Option<i32>,
    /// The end time in seconds (defaults to the storyboard's duration).
    pub end: Option<f64>,
    /// The frame rate (default `60`).
    pub fps: Option<f64>,
    /// The output pixel format (default `yuv420p`).
    pub pixel_format: Option<String>,
    /// The storyboard playfield width (default `640`).
    pub resolution_x: Option<f64>,
    /// The storyboard playfield height (default `480`).
    pub resolution_y: Option<f64>,
    /// The start time in seconds.
    pub start: Option<f64>,
}

/// A polyline stroking request.
#[derive(Clone, Debug)]
pub struct StrokeOptions {
    /// The centreline points.
    pub points: Vec<models::Vector2>,
    /// The total stroke width.
    pub width: f64,
    /// Whether the centreline is closed (default `false`).
    pub closed: Option<bool>,
}

/// A request carrying a block of text (an effect script, `.osu` or `.osb`).
#[derive(Clone, Debug)]
pub struct TextOptions {
    /// The text payload.
    pub text: String,
}

/// A time query.
#[derive(Clone, Debug)]
pub struct TimeOptions {
    /// The time in milliseconds.
    pub time: f64,
}

/// A `Triangle2d.create` request.
#[derive(Clone, Debug)]
pub struct Triangle2dCreateOptions {
    /// The triangle texture path.
    pub texture_path: String,
    /// The texture size used for scale conversion.
    pub bitmap_size: Option<Vec<f64>>,
    /// The `origin` value.
    pub origin: Option<models::OsbOrigin>,
}

/// The osb_client `Core` client.
pub struct Core;

impl Core {
    /// The eased value
    pub fn apply_easing(&self, options: ApplyEasingOptions) -> Result<f64, Error> {
        crate::Client::apply_easing(options.easing, options.t)
    }

    /// The eased value (named easing or cubic-bezier)
    pub fn easing_value(&self, options: EasingValueOptions) -> Result<f64, Error> {
        crate::Client::easing_value(options.t, options.easing, options.cubic_bezier)
    }

    /// The anchor offset for the origin
    pub fn get_origin_vector(
        &self,
        options: GetOriginVectorOptions,
    ) -> Result<models::Vector2, Error> {
        crate::Client::get_origin_vector(options.origin, options.width, options.height)
    }

    /// Whether the sprite's bounds intersect the screen
    pub fn in_screen_bounds(&self, options: InScreenBoundsOptions) -> Result<bool, Error> {
        crate::Client::in_screen_bounds(
            options.position,
            options.size,
            options.rotation,
            options.origin,
        )
    }

    /// The runtime version
    pub fn version(&self) -> Result<String, Error> {
        crate::Client::version()
    }
}

/// The osb_client `Curve` client.
pub struct Curve;

impl Curve {
    /// Points along a circular arc
    pub fn arc(&self, options: ArcOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_arc(
            options.center,
            options.radius,
            options.start_angle,
            options.sweep_angle,
            options.count.unwrap_or(64).max(0) as usize,
        )
    }

    /// The resulting contours
    pub fn boolean(&self, options: BooleanOptions) -> Result<models::ContourListResult, Error> {
        crate::Client::curve_boolean(options.subject, options.clip, options.operation)
    }

    /// The curve's axis-aligned bounding box
    pub fn bounding_box(&self, options: CurveOptions) -> Result<models::Box2, Error> {
        crate::Client::curve_bounding_box(options.curve)
    }

    /// The curvature at `t`
    pub fn curvature(&self, options: CurvePointOptions) -> Result<f64, Error> {
        crate::Client::curve_curvature(options.curve, options.t)
    }

    /// The distance from a point to the curve
    pub fn distance_to(&self, options: CurveDistanceOptions) -> Result<f64, Error> {
        crate::Client::curve_distance_to(options.curve, options.point)
    }

    /// Points around an ellipse
    pub fn ellipse(&self, options: EllipseOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_ellipse(
            options.center,
            options.radius_x,
            options.radius_y,
            options.count.unwrap_or(64).max(0) as usize,
        )
    }

    /// The fitted cubic Bézier segments
    pub fn fit(&self, options: FitOptions) -> Result<models::FitResult, Error> {
        crate::Client::curve_fit(options.points, options.tolerance)
    }

    /// The curve's arc length
    pub fn length(&self, options: CurveOptions) -> Result<f64, Error> {
        crate::Client::curve_length(options.curve)
    }

    /// The intersection point, or null
    pub fn line_intersect(
        &self,
        options: LineIntersectOptions,
    ) -> Result<models::OptionalPointResult, Error> {
        crate::Client::line_intersect(options.a1, options.a2, options.b1, options.b2)
    }

    /// The unit normal at `t`
    pub fn normal(&self, options: CurvePointOptions) -> Result<models::Vector2, Error> {
        crate::Client::curve_normal(options.curve, options.t)
    }

    /// The polyline offset along the curve's normal
    pub fn offset(&self, options: CurveOffsetOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_offset(options.curve, options.distance)
    }

    /// The point at `t`, parametrically or by arc length
    pub fn point(&self, options: CurvePointOptions) -> Result<models::Vector2, Error> {
        crate::Client::curve_point(
            options.curve,
            options.t,
            options.by_arc_length.unwrap_or(false),
        )
    }

    /// `count` points along the curve
    pub fn sample(&self, options: CurveSampleOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_sample(
            options.curve,
            options.count as usize,
            options.by_arc_length.unwrap_or(false),
        )
    }

    /// The closed stroke outline
    pub fn stroke(&self, options: StrokeOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_stroke(
            options.points,
            options.width,
            options.closed.unwrap_or(false),
        )
    }

    /// The unit tangent at `t`
    pub fn tangent(&self, options: CurvePointOptions) -> Result<models::Vector2, Error> {
        crate::Client::curve_tangent(options.curve, options.t)
    }
}

/// The osb_client `Parsing` client.
pub struct Parsing;

impl Parsing {
    /// The serialized .osu text
    pub fn export_osu(&self, options: ExportOsuOptions) -> Result<models::ExportOsuResult, Error> {
        crate::Client::export_osu(options.beatmap)
    }

    /// The written archive manifest
    pub fn export_osz(&self, options: OszExportOptions) -> Result<models::OszManifest, Error> {
        crate::Client::export_osz(&options.output, options.files)
    }

    /// The extracted archive manifest
    pub fn import_osz(&self, options: OszImportOptions) -> Result<models::OszManifest, Error> {
        crate::Client::import_osz(&options.path, &options.output_dir)
    }

    /// The storyboard summary
    pub fn parse_osb(&self, options: TextOptions) -> Result<models::ParseOsbResult, Error> {
        crate::Client::parse_osb(&options.text)
    }

    /// The parsed beatmap
    pub fn parse_osu(&self, options: TextOptions) -> Result<models::Beatmap, Error> {
        crate::Client::parse_beatmap(&options.text)
    }

    /// The simplified polyline
    pub fn simplify(&self, options: SimplifyOptions) -> Result<models::PointListResult, Error> {
        crate::Client::simplify(options.points, options.tolerance)
    }
}

/// The osb_client `Diagnostics` client.
pub struct Diagnostics;

impl Diagnostics {
    /// Diagnostics for an `.osb` storyboard
    pub fn diagnose_osb(&self, options: TextOptions) -> Result<models::DiagnosticReport, Error> {
        crate::Client::diagnose_osb(&options.text)
    }

    /// Diagnostics for an `.osu` beatmap
    pub fn diagnose_osu(&self, options: TextOptions) -> Result<models::DiagnosticReport, Error> {
        crate::Client::diagnose_osu(&options.text)
    }
}

/// The osb_client `Helpers` client.
pub struct Helpers;

impl Helpers {
    /// The shared motion-graphics helper's result
    pub fn call(&self, options: HelperOptions) -> Result<serde_json::Value, Error> {
        helper("Helpers.call", options)
    }

    /// The helper's result (a command list or scalar)
    pub fn commands(&self, options: HelperOptions) -> Result<serde_json::Value, Error> {
        helper("Helpers.commands", options)
    }

    /// The helper's result (a keyframe channel or vectors)
    pub fn keyframes(&self, options: HelperOptions) -> Result<serde_json::Value, Error> {
        helper("Helpers.keyframes", options)
    }
}

/// The osb_client `Image` client.
pub struct Image;

impl Image {
    /// The image's metadata
    pub fn info(&self, options: PathOptions) -> Result<models::ImageInfo, Error> {
        crate::Client::image_info(&options.path)
    }

    /// The processed image's metadata
    pub fn process(&self, options: ImageProcessOptions) -> Result<models::ImageInfo, Error> {
        crate::Client::image_process(&options.path, &options.output, options.options)
    }
}

/// The osb_client `ImageGen` client.
pub struct ImageGen;

impl ImageGen {
    /// The packed atlas
    pub fn pack_atlas(&self, options: AtlasOptions) -> Result<models::AtlasResult, Error> {
        crate::Client::pack_atlas(models::AtlasRequest {
            max_width: options.max_width,
            output: options.output,
            padding: options.padding.map(Some),
            paths: options.paths,
        })
    }

    /// The rendered image's metadata
    pub fn render_shapes(&self, options: RenderShapesOptions) -> Result<models::ImageInfo, Error> {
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

/// The osb_client `Media` client.
pub struct Media;

impl Media {
    /// The encoded video's metadata
    pub fn encode_video(&self, options: EncodeVideoOptions) -> Result<models::MediaInfo, Error> {
        crate::Client::encode_video(models::EncodeVideoRequest {
            codec: options.codec.map(Some),
            crf: options.crf.map(Some),
            fps: options.fps,
            input_pattern: options.input_pattern,
            output: options.output,
            pixel_format: options.pixel_format.map(Some),
        })
    }

    /// The exported video's metadata
    pub fn export_storyboard(
        &self,
        options: StoryboardVideoOptions,
    ) -> Result<models::MediaInfo, Error> {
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

    /// Acknowledged
    pub fn extract_audio(&self, options: ExtractAudioOptions) -> Result<(), Error> {
        crate::Client::extract_audio(&options.input, &options.output)
    }

    /// The extracted frame count
    pub fn extract_frames(
        &self,
        options: ExtractFramesOptions,
    ) -> Result<models::FrameResult, Error> {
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

    /// The media metadata
    pub fn info(&self, options: PathOptions) -> Result<models::MediaInfo, Error> {
        crate::Client::media_info(&options.path)
    }
}

/// The osb_client `Optimize` client.
pub struct Optimize;

impl Optimize {
    /// The optimized `.osb` text and stats
    pub fn optimize_osb(&self, options: OptimizeOptions) -> Result<models::OptimizeResult, Error> {
        crate::Client::optimize_osb(&options.text, options.options)
    }

    /// The optimized `.osu` text and stats
    pub fn optimize_osu(
        &self,
        options: OptimizeOsuOptions,
    ) -> Result<models::OptimizeOsuResult, Error> {
        crate::Client::optimize_osu(&options.text)
    }

    /// The optimized `.osb` text and stats
    pub fn optimize_storyboard(
        &self,
        options: OptimizeStoryboardOptions,
    ) -> Result<models::OptimizeResult, Error> {
        crate::Client::optimize_storyboard(options.storyboard, options.options)
    }
}

/// The osb_client `Scene2d` client.
pub struct Scene2d;

impl Scene2d {
    /// The updated scene
    pub fn add_child(
        &self,
        options: Scene2dAddChildOptions,
    ) -> Result<models::Scene2dInput, Error> {
        crate::Client::scene2d_add_child(models::Scene2dAddChildRequest {
            child: Box::new(options.child),
            scene: Box::new(options.scene),
        })
    }

    /// A new group node
    pub fn create_node(
        &self,
        options: Scene2dCreateNodeOptions,
    ) -> Result<models::Node2dInput, Error> {
        crate::Client::scene2d_create_node(models::Scene2dCreateNodeRequest {
            layer: Some(options.layer),
            name: Some(options.name),
        })
    }

    /// A new sprite node
    pub fn create_sprite(
        &self,
        options: Scene2dCreateSpriteOptions,
    ) -> Result<models::Node2dInput, Error> {
        crate::Client::scene2d_create_sprite(models::Scene2dCreateSpriteRequest {
            additive: Some(options.additive),
            origin: options.origin,
            texture_path: options.texture_path,
        })
    }

    /// The baked 2D storyboard
    pub fn generate(&self, options: Scene2dGenerateOptions) -> Result<models::Storyboard, Error> {
        crate::Client::generate_scene2d(options.input)
    }

    /// The scene's keyframed span
    pub fn time_range(
        &self,
        options: Scene2dTimeRangeOptions,
    ) -> Result<models::Scene2dTimeRangeResult, Error> {
        crate::Client::scene2d_time_range(models::Scene2dTimeRangeRequest {
            scene: Box::new(options.scene),
        })
    }
}

/// The osb_client `Scene3d` client.
pub struct Scene3d;

impl Scene3d {
    /// The updated scene
    pub fn add_child(
        &self,
        options: Scene3dAddChildOptions,
    ) -> Result<models::Scene3dInput, Error> {
        crate::Client::scene3d_add_child(models::Scene3dAddChildRequest {
            child: Box::new(options.child),
            scene: Box::new(options.scene),
        })
    }

    /// A new 3D node
    pub fn create_node(&self, options: Node3dCreateOptions) -> Result<models::Node3dInput, Error> {
        crate::Client::scene3d_create_node(models::Node3dCreateRequest {
            layer: options.layer.map(Some),
            name: options.name.map(Some),
        })
    }

    /// A new 3D sprite node
    pub fn create_sprite(
        &self,
        options: Scene3dCreateSpriteOptions,
    ) -> Result<models::Node3dInput, Error> {
        crate::Client::scene3d_create_sprite(models::Scene3dCreateSpriteRequest {
            additive: Some(options.additive),
            origin: Some(options.origin),
            texture_path: options.texture_path,
        })
    }

    /// Baked command spans
    pub fn generate(
        &self,
        options: Scene3dGenerateOptions,
    ) -> Result<models::BakedStoryboard, Error> {
        crate::Client::generate_scene3d(options.input)
    }

    /// The scene's keyframed span
    pub fn time_range(
        &self,
        options: Scene3dTimeRangeOptions,
    ) -> Result<models::Scene3dTimeRangeResult, Error> {
        crate::Client::scene3d_time_range(models::Scene3dTimeRangeRequest {
            scene: Box::new(options.scene),
        })
    }
}

/// The osb_client `Line2d` client.
pub struct Line2d;

impl Line2d {
    /// A new 2D line node
    pub fn create(&self, options: Line2dCreateOptions) -> Result<models::Node2dInput, Error> {
        crate::Client::line2d_create(models::Line2dCreateRequest {
            texture_path: options.texture_path,
            origin: options.origin.map(Some),
            bitmap_size: options.bitmap_size.map(Some),
        })
    }
}

/// The osb_client `Triangle2d` client.
pub struct Triangle2d;

impl Triangle2d {
    /// A new 2D triangle node
    pub fn create(&self, options: Triangle2dCreateOptions) -> Result<models::Node2dInput, Error> {
        crate::Client::triangle2d_create(models::Triangle2dCreateRequest {
            texture_path: options.texture_path,
            origin: options.origin.map(Some),
            bitmap_size: options.bitmap_size.map(Some),
        })
    }
}

/// The osb_client `Mesh2d` client.
pub struct Mesh2d;

impl Mesh2d {
    /// A new 2D mesh node
    pub fn create(&self, options: Mesh2dCreateOptions) -> Result<models::Node2dInput, Error> {
        crate::Client::mesh2d_create(models::Mesh2dCreateRequest {
            name: options.name.map(Some),
            texture_path: options.texture_path.map(Some),
            origin: options.origin.map(Some),
            bitmap_size: options.bitmap_size.map(Some),
        })
    }
}

/// The osb_client `Audio` client. `fft` is stateless; `get_fft` and
/// `audio_duration` need a live runtime.
pub struct Audio<'a> {
    runtime: Option<&'a mut crate::Runtime>,
}

impl<'a> Audio<'a> {
    /// The loaded audio duration
    pub fn audio_duration(&mut self) -> Result<f64, Error> {
        let runtime = self
            .runtime
            .as_mut()
            .ok_or_else(|| Error::Bridge("Audio.audioDuration needs a runtime".to_string()))?;
        let result: models::AudioDurationResult = runtime.exec(json!({
            "op": "Audio.audioDuration"
        }))?;
        Ok(result.audio_duration)
    }

    /// The FFT magnitudes
    pub fn fft(&self, options: FftOptions) -> Result<models::FftResult, Error> {
        crate::Client::fft(
            &options.path,
            options.time.unwrap_or(0.0),
            options.magnitudes.unwrap_or(64).max(0) as usize,
        )
    }

    /// The FFT magnitudes
    pub fn get_fft(&mut self, options: GetFftOptions) -> Result<models::FftResult, Error> {
        let runtime = self
            .runtime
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
        runtime.exec(request)
    }

    /// The FFT frequency in hertz
    pub fn get_fft_frequency(&mut self, options: FftFrequencyOptions) -> Result<f64, Error> {
        let runtime = self
            .runtime
            .as_mut()
            .ok_or_else(|| Error::Bridge("Audio.getFftFrequency needs a runtime".to_string()))?;
        let mut request = json!({ "op": "Audio.getFftFrequency" });
        if let Some(path) = options.path {
            request["path"] = json!(path);
        }
        if let Some(custom) = options.custom_frequency {
            request["customFrequency"] = json!(custom);
        }
        let result: models::ScalarResult = runtime.exec(request)?;
        Ok(result.value)
    }
}

/// The osb_client `Generator` client bound to a live runtime.
pub struct Generator<'a> {
    runtime: &'a mut crate::Runtime,
}

impl<'a> Generator<'a> {
    /// The loaded beatmap, or null
    pub fn beatmap(&mut self) -> Result<Option<models::Beatmap>, Error> {
        self.runtime.exec(json!({ "op": "Generator.beatmap" }))
    }

    /// The active control point, or null
    pub fn control_point_at(
        &mut self,
        options: TimeOptions,
    ) -> Result<Option<models::ControlPoint>, Error> {
        self.runtime
            .exec(json!({ "op": "Generator.controlPointAt", "time": options.time }))
    }

    /// The sprite count after import
    pub fn import_osb(&mut self, options: TextOptions) -> Result<i32, Error> {
        let result: models::ImportOsbResult = self
            .runtime
            .exec(json!({ "op": "Generator.importOsb", "text": options.text }))?;
        Ok(result.sprite_count)
    }

    /// The layer handle
    pub fn layer_handle(&mut self, options: LayerHandleOptions) -> Result<i32, Error> {
        let result: models::LayerHandle = self
            .runtime
            .exec(json!({ "op": "Generator.layerHandle", "name": options.name }))?;
        Ok(result.layer)
    }

    /// A summary of the loaded beatmap
    pub fn load_beatmap(
        &mut self,
        options: TextOptions,
    ) -> Result<models::LoadBeatmapResult, Error> {
        self.runtime
            .exec(json!({ "op": "Generator.loadBeatmap", "text": options.text }))
    }

    /// A deterministic random value
    pub fn random(&mut self, options: RandomOptions) -> Result<f64, Error> {
        let result: models::RandomResult = self
            .runtime
            .exec(json!({ "op": "Generator.random", "max": options.max, "min": options.min }))?;
        Ok(result.value)
    }

    /// The storyboard sprite count
    pub fn sprite_count(&mut self) -> Result<i32, Error> {
        let result: models::SpriteCountResult = self
            .runtime
            .exec(json!({ "op": "Generator.spriteCount" }))?;
        Ok(result.sprite_count)
    }

    /// The built storyboard model
    pub fn storyboard(&mut self) -> Result<models::Storyboard, Error> {
        self.runtime.exec(json!({ "op": "Generator.storyboard" }))
    }

    /// The active red timing point
    pub fn timing_point_at(&mut self, options: TimeOptions) -> Result<models::ControlPoint, Error> {
        self.runtime
            .exec(json!({ "op": "Generator.timingPointAt", "time": options.time }))
    }
}

/// The osb_client `Layer` client bound to a live runtime.
pub struct Layer<'a> {
    runtime: &'a mut crate::Runtime,
    handle: models::LayerHandle,
}

impl<'a> Layer<'a> {
    /// The segment's handle.
    pub fn handle(&self) -> models::LayerHandle {
        self.handle.clone()
    }

    /// Acknowledged
    pub fn add_index(&mut self, options: SegmentAddIndexOptions) -> Result<(), Error> {
        let _: models::OkResult = self.runtime.exec(
            json!({ "op": "Layer.addIndex", "layer": self.handle.layer, "index": options.index }),
        )?;
        Ok(())
    }

    /// Acknowledged
    pub fn change_position(&mut self, options: SegmentChangePositionOptions) -> Result<(), Error> {
        let _: models::OkResult = self.runtime.exec(json!({ "op": "Layer.changePosition", "layer": self.handle.layer, "osbLayer": options.osb_layer }))?;
        Ok(())
    }

    /// The number of sprites removed
    pub fn clean(&mut self) -> Result<i32, Error> {
        let result: models::SegmentCleanResult = self
            .runtime
            .exec(json!({ "op": "Layer.clean", "layer": self.handle.layer }))?;
        Ok(result.removed)
    }

    /// The new animation handle
    pub fn create_animation(
        &mut self,
        options: CreateAnimationOptions,
    ) -> Result<Sprite<'_>, Error> {
        let handle: models::Handle = self.runtime.exec(json!({
            "op": "Layer.createAnimation",
            "layerHandle": self.handle.layer,
            "path": options.path,
            "frames": options.frames,
            "frameDelay": options.frame_delay,
            "loopType": options.loop_type,
            "origin": options.origin,
            "position": options.position,
        }))?;
        Ok(Sprite {
            runtime: &mut *self.runtime,
            handle,
        })
    }

    /// The new sample handle
    pub fn create_sample(&mut self, options: CreateSampleOptions) -> Result<(), Error> {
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
        let _handle: models::SampleHandle = self.runtime.exec(request)?;
        Ok(())
    }

    /// The new segment handle
    pub fn create_segment(&mut self) -> Result<Layer<'_>, Error> {
        let handle: models::LayerHandle = self
            .runtime
            .exec(json!({ "op": "Layer.createSegment", "layer": self.handle.layer }))?;
        Ok(Layer {
            runtime: &mut *self.runtime,
            handle,
        })
    }

    /// The new sprite handle
    pub fn create_sprite(&mut self, options: CreateSpriteOptions) -> Result<Sprite<'_>, Error> {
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
        let handle: models::Handle = self.runtime.exec(request)?;
        Ok(Sprite {
            runtime: &mut *self.runtime,
            handle,
        })
    }

    /// The remaining top-level layer count
    pub fn discard(&mut self) -> Result<i32, Error> {
        let result: models::SegmentDiscardResult = self
            .runtime
            .exec(json!({ "op": "Layer.discard", "layer": self.handle.layer }))?;
        Ok(result.layer_count)
    }

    /// Whether the sprite was discarded
    pub fn discard_sprite(&mut self, sprite: i32) -> Result<bool, Error> {
        let result: models::BoolResult = self.runtime.exec(
            json!({ "op": "Layer.discardSprite", "layer": self.handle.layer, "sprite": sprite }),
        )?;
        Ok(result.value)
    }

    /// The segment's indexes and bounds
    pub fn indexes(&mut self) -> Result<models::SegmentIndexesResult, Error> {
        self.runtime
            .exec(json!({ "op": "Layer.indexes", "layer": self.handle.layer }))
    }

    /// Acknowledged
    pub fn move_to_bottom(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self
            .runtime
            .exec(json!({ "op": "Layer.moveToBottom", "layer": self.handle.layer }))?;
        Ok(())
    }

    /// Acknowledged
    pub fn move_to_top(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self
            .runtime
            .exec(json!({ "op": "Layer.moveToTop", "layer": self.handle.layer }))?;
        Ok(())
    }

    /// Acknowledged
    pub fn reverse_depth(&mut self, options: SegmentReverseDepthOptions) -> Result<(), Error> {
        let _: models::OkResult = self.runtime.exec(json!({ "op": "Layer.reverseDepth", "layer": self.handle.layer, "value": options.value }))?;
        Ok(())
    }
}

/// The osb_client `Sprite` client bound to a live runtime.
pub struct Sprite<'a> {
    runtime: &'a mut crate::Runtime,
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

    /// Acknowledged
    pub fn command(&mut self, options: CommandOptions) -> Result<(), Error> {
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
            request["start"] = start;
        }
        if let Some(end) = options.end {
            request["end"] = end;
        }
        if let Some(parameter) = options.parameter {
            request["parameter"] = json!(parameter);
        }
        let _: models::OkResult = self.runtime.exec(request)?;
        Ok(())
    }

    /// Acknowledged
    pub fn end_group(&mut self) -> Result<(), Error> {
        let _: models::OkResult = self.runtime.exec(json!({ "op": "Sprite.endGroup", "layer": self.handle.layer, "sprite": self.handle.sprite }))?;
        Ok(())
    }

    /// The sprite's initial state
    pub fn info(&mut self) -> Result<models::SpriteInfo, Error> {
        self.runtime.exec(json!({ "op": "Sprite.info", "layer": self.handle.layer, "sprite": self.handle.sprite }))
    }

    /// Acknowledged
    pub fn start_loop_group(&mut self, options: StartLoopGroupOptions) -> Result<(), Error> {
        let _: models::OkResult = self.runtime.exec(json!({ "op": "Sprite.startLoopGroup", "layer": self.handle.layer, "sprite": self.handle.sprite, "startTime": options.start_time, "count": options.count }))?;
        Ok(())
    }

    /// Acknowledged
    pub fn start_trigger_group(&mut self, options: StartTriggerGroupOptions) -> Result<(), Error> {
        let _: models::OkResult = self.runtime.exec(json!({ "op": "Sprite.startTriggerGroup", "layer": self.handle.layer, "sprite": self.handle.sprite, "name": options.name, "startTime": options.start_time, "endTime": options.end_time, "group": options.group }))?;
        Ok(())
    }

    /// The sampled sprite state
    pub fn state_at(&mut self, options: SpriteTimeOptions) -> Result<models::SpriteState, Error> {
        self.runtime.exec(json!({ "op": "Sprite.stateAt", "layer": self.handle.layer, "sprite": self.handle.sprite, "time": options.time }))
    }
}

/// A live storyboard runtime: the osb_client entry point for the handle-bound clients.
pub struct Runtime {
    inner: crate::Runtime,
}

impl Default for Runtime {
    fn default() -> Self {
        Self::new(640.0, 480.0)
    }
}

impl Runtime {
    /// Creates a runtime of the given storyboard resolution.
    pub fn new(width: f64, height: f64) -> Self {
        Runtime {
            inner: crate::Runtime::new(width as f32, height as f32),
        }
    }

    /// The osb_client generator client bound to this runtime.
    pub fn generator(&mut self) -> Generator<'_> {
        Generator {
            runtime: &mut self.inner,
        }
    }

    /// The osb_client audio client bound to this runtime.
    pub fn audio(&mut self) -> Audio<'_> {
        Audio {
            runtime: Some(&mut self.inner),
        }
    }

    /// Resolves (or creates) a layer by name and binds its handle.
    pub fn layer(&mut self, name: &str) -> Result<Layer<'_>, Error> {
        let handle = self.inner.layer_handle(name)?;
        Ok(Layer {
            runtime: &mut self.inner,
            handle,
        })
    }

    /// Binds an existing layer/sprite pair.
    pub fn sprite(&mut self, layer: i32, sprite: i32) -> Sprite<'_> {
        Sprite {
            runtime: &mut self.inner,
            handle: models::Handle { layer, sprite },
        }
    }
}

fn helper(op: &str, options: HelperOptions) -> Result<Value, Error> {
    let result: models::HelperResult = crate::client::call(json!({
        "op": op,
        "name": options.name,
        "input": options.input.unwrap_or(Value::Object(Default::default())),
    }))?;
    Ok(result.value.unwrap_or(Value::Null))
}

/// The composed stateless osb_client, mirroring the other SDKs' entry points.
pub struct Client {
    pub audio: Audio<'static>,
    pub core: Core,
    pub curve: Curve,
    pub parsing: Parsing,
    pub diagnostics: Diagnostics,
    pub helpers: Helpers,
    pub image: Image,
    pub image_gen: ImageGen,
    pub media: Media,
    pub optimize: Optimize,
    pub scene2d: Scene2d,
    pub scene3d: Scene3d,
    pub line2d: Line2d,
    pub triangle2d: Triangle2d,
    pub mesh2d: Mesh2d,
}

impl Default for Client {
    fn default() -> Self {
        Self::new()
    }
}

impl Client {
    pub fn new() -> Self {
        Client {
            audio: Audio { runtime: None },
            core: Core,
            curve: Curve,
            parsing: Parsing,
            diagnostics: Diagnostics,
            helpers: Helpers,
            image: Image,
            image_gen: ImageGen,
            media: Media,
            optimize: Optimize,
            scene2d: Scene2d,
            scene3d: Scene3d,
            line2d: Line2d,
            triangle2d: Triangle2d,
            mesh2d: Mesh2d,
        }
    }
}
