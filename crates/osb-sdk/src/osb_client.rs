//! The osb_client high-level Rust clients: one class per contract tag with
//! `<X>Options` inputs, mirroring the generated osb_client clients in the other SDKs.
//!
//! The stateless classes wrap `crate::Client`; the superset [`Generator`] owns a
//! live runtime and exposes the handle-bound `Layer`, `Group`, `Sprite`,
//! `Animation` and `Sample` clients.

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
    /// The parameter kind for a `parameter` command.
    pub parameter: Option<models::ParameterType>,
    /// An optional CSS-style cubic-bezier custom easing.
    pub cubic_bezier: Option<models::CubicBezierEasing>,
    /// A typed end value (preferred over the legacy raw `end` field).
    pub end_value: Option<models::CommandValue>,
    /// A typed start value (preferred over the legacy raw `start` field).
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
    /// The initial position; omitted means the sprite's default.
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
    /// A named easing (used when `cubicBezier` is absent).
    pub easing: Option<models::Easing>,
    /// A CSS-style cubic-bezier easing.
    pub cubic_bezier: Option<models::CubicBezierEasing>,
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
    /// The easing applied across the bins.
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

/// Create an anonymous nested child group beneath the specified parent layer or group.
#[derive(Clone, Debug)]
pub struct GeneratorGroupOptions {
    /// The parent layer or group handle.
    pub parent: models::LayerHandle,
}

/// Locate a generator layer, sprite, node, scene or camera by index or name.
#[derive(Clone, Debug)]
pub struct GeneratorObjectOptions {
    /// The object index to look up.
    pub index: Option<i32>,
    /// The object name to look up. Objects without a name never match.
    pub name: Option<String>,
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
    /// The easing applied across the bins.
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

/// Record a depth index on a group.
#[derive(Clone, Debug)]
pub struct GroupAddIndexOptions {
    /// The index to record.
    pub index: f64,
}

/// Check whether a group's sampled bounds intersect the screen.
#[derive(Clone, Debug)]
pub struct GroupBoundsOptions {
    /// The group bitmap size in pixels.
    pub size: models::Vector2,
    /// The sample time in milliseconds.
    pub time: f64,
    /// A custom storyboard bounds rectangle (defaults to the widescreen area).
    pub bounds: Option<models::Box2>,
    /// An additional origin offset in texture pixels.
    pub origin_offset: Option<models::Vector2>,
}

/// Move a group to another osu! layer (`ChangePosition`).
#[derive(Clone, Debug)]
pub struct GroupChangePositionOptions {
    /// The destination osu! layer.
    pub osb_layer: models::OsbLayer,
}

/// Clear commands of one kind on a group, optionally within a time range.
#[derive(Clone, Debug)]
pub struct GroupClearCommandsOptions {
    /// The command kind to clear.
    pub kind: models::StoryboardCommandKind,
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    pub clean_cut: Option<bool>,
    /// The range start in milliseconds (unbounded when omitted).
    pub from_time: Option<f64>,
    /// The range end in milliseconds (unbounded when omitted).
    pub to_time: Option<f64>,
}

/// Clear all commands on a group, optionally within a time range.
#[derive(Clone, Debug)]
pub struct GroupClearOptions {
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    pub clean_cut: Option<bool>,
    /// The range start in milliseconds (unbounded when omitted).
    pub from_time: Option<f64>,
    /// The range end in milliseconds (unbounded when omitted).
    pub to_time: Option<f64>,
}

/// Append a transform command to a group.
#[derive(Clone, Debug)]
pub struct GroupCommandOptions {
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
    /// The parameter kind for a `parameter` command.
    pub parameter: Option<models::ParameterType>,
    /// An optional CSS-style cubic-bezier custom easing.
    pub cubic_bezier: Option<models::CubicBezierEasing>,
    /// A typed end value (preferred over the legacy raw `end` field).
    pub end_value: Option<models::CommandValue>,
    /// A typed start value (preferred over the legacy raw `start` field).
    pub start_value: Option<models::CommandValue>,
}

/// Update a group's initial transform state.
#[derive(Clone, Debug)]
pub struct GroupInitialStateOptions {
    /// The new initial additive flag.
    pub additive: Option<bool>,
    /// The new initial origin anchor offset.
    pub anchor: Option<models::Vector2>,
    /// The new initial color tint.
    pub color: Option<models::Color4>,
    /// The new initial horizontal-flip flag.
    pub flip_h: Option<bool>,
    /// The new initial vertical-flip flag.
    pub flip_v: Option<bool>,
    /// The new initial opacity in `0..=1`.
    pub opacity: Option<f64>,
    /// The new initial position.
    pub position: Option<models::Vector2>,
    /// The new initial rotation in radians.
    pub rotation: Option<f64>,
    /// The new initial scale.
    pub scale: Option<models::Vector2>,
}

/// Set a group's reverse-depth flag.
#[derive(Clone, Debug)]
pub struct GroupReverseDepthOptions {
    /// Whether children are emitted in reverse order.
    pub value: bool,
}

/// Sample a group's transform at a time.
#[derive(Clone, Debug)]
pub struct GroupTimeOptions {
    /// The sample time in milliseconds.
    pub time: f64,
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

/// Resolve or create a layer by name or index.
#[derive(Clone, Debug)]
pub struct LayerHandleOptions {
    /// The layer name. When supplied without an index, the layer is created on first use.
    pub name: Option<String>,
    /// The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`.
    pub osb_layer: Option<models::OsbLayer>,
    /// The layer index to look up, optionally constrained by `osbLayer`.
    pub index: Option<i32>,
}

/// Create a 2D line node referencing a line texture with optional origin and bitmap size.
#[derive(Clone, Debug)]
pub struct Line2dCreateOptions {
    /// The line texture path.
    pub texture_path: String,
    /// The texture size used for scale conversion.
    pub bitmap_size: Option<Vec<f64>>,
    /// The line anchor origin.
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

/// Create a 2D mesh node with optional texture, origin and bitmap size.
#[derive(Clone, Debug)]
pub struct Mesh2dCreateOptions {
    /// The texture size used for scale conversion.
    pub bitmap_size: Option<Vec<f64>>,
    /// A label for debugging.
    pub name: Option<String>,
    /// The texture anchor origin.
    pub origin: Option<models::OsbOrigin>,
    /// The default texture path.
    pub texture_path: Option<String>,
}

/// A `Node3d.create` request: an empty group node.
#[derive(Clone, Debug)]
pub struct Node3dCreateOptions {
    /// The osu! layer this node writes to.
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
    /// Optional writer/export settings for the optimized `.osb` text.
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
    /// Optional writer/export settings for the optimized `.osb` text.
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
    /// The background colour (default transparent).
    pub background: Option<models::RgbaColor>,
    /// Render at `n`x and downsample for anti-aliasing (default `1`).
    pub supersample: Option<i32>,
}

/// Set a sample's excluded flag.
#[derive(Clone, Debug)]
pub struct SampleExcludeOptions {
    /// Whether the sample is excluded from output.
    pub exclude: bool,
}

/// Write one sample to its `.osb` text line with writer settings.
#[derive(Clone, Debug)]
pub struct SampleWriteOsbOptions {
    /// Optional writer/export settings.
    pub export_settings: Option<models::ExportSettingsInput>,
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
    /// The osu! layer this node writes to.
    pub layer: Option<models::OsbLayer>,
    /// A label for debugging.
    pub name: Option<String>,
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

/// Create a 2D triangle node with optional texture, origin and bitmap size.
#[derive(Clone, Debug)]
pub struct Triangle2dCreateOptions {
    /// The triangle texture path.
    pub texture_path: String,
    /// The texture size used for scale conversion.
    pub bitmap_size: Option<Vec<f64>>,
    /// The triangle anchor origin.
    pub origin: Option<models::OsbOrigin>,
}

/// The stateless osb_client `Core` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Core;

impl Core {
    /// Evaluate a named easing function at a normalized time in 0..1.
    pub fn apply_easing(options: ApplyEasingOptions) -> Result<f64, Error> {
        crate::Client::apply_easing(options.easing, options.t)
    }

    /// Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
    pub fn easing_value(options: EasingValueOptions) -> Result<f64, Error> {
        crate::Client::easing_value(options.t, options.easing, options.cubic_bezier)
    }

    /// Return the anchor offset vector for an osu! origin at the given image size.
    pub fn get_origin_vector(options: GetOriginVectorOptions) -> Result<models::Vector2, Error> {
        crate::Client::get_origin_vector(options.origin, options.width, options.height)
    }

    /// Check whether a rotated sprite's bounds intersect the screen.
    pub fn in_screen_bounds(options: InScreenBoundsOptions) -> Result<bool, Error> {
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
    pub fn arc(options: ArcOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_arc(
            options.center,
            options.radius,
            options.start_angle,
            options.sweep_angle,
            options.count.unwrap_or(64).max(0) as usize,
        )
    }

    /// Combine two closed contours with a boolean polygon operation.
    pub fn boolean(options: BooleanOptions) -> Result<models::ContourListResult, Error> {
        crate::Client::curve_boolean(options.subject, options.clip, options.operation)
    }

    /// Return the axis-aligned bounding box of a curve or polyline.
    pub fn bounding_box(options: CurveOptions) -> Result<models::Box2, Error> {
        crate::Client::curve_bounding_box(options.curve)
    }

    /// Return the signed curvature of the curve at parameter t.
    pub fn curvature(options: CurvePointOptions) -> Result<f64, Error> {
        crate::Client::curve_curvature(options.curve, options.t)
    }

    /// Return the shortest distance from a point to the curve.
    pub fn distance_to(options: CurveDistanceOptions) -> Result<f64, Error> {
        crate::Client::curve_distance_to(options.curve, options.point)
    }

    /// Sample points around an ellipse defined by center and radii.
    pub fn ellipse(options: EllipseOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_ellipse(
            options.center,
            options.radius_x,
            options.radius_y,
            options.count.unwrap_or(64).max(0) as usize,
        )
    }

    /// Fit cubic Bezier segments to a polyline within a tolerance.
    pub fn fit(options: FitOptions) -> Result<models::FitResult, Error> {
        crate::Client::curve_fit(options.points, options.tolerance)
    }

    /// Return the arc length of the curve.
    pub fn length(options: CurveOptions) -> Result<f64, Error> {
        crate::Client::curve_length(options.curve)
    }

    /// Return the intersection of two line segments, or null when they do not cross.
    pub fn line_intersect(
        options: LineIntersectOptions,
    ) -> Result<models::OptionalPointResult, Error> {
        crate::Client::line_intersect(options.a1, options.a2, options.b1, options.b2)
    }

    /// Return the unit normal vector at parameter t.
    pub fn normal(options: CurvePointOptions) -> Result<models::Vector2, Error> {
        crate::Client::curve_normal(options.curve, options.t)
    }

    /// Offset a curve along its normal by a distance.
    pub fn offset(options: CurveOffsetOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_offset(options.curve, options.distance)
    }

    /// Evaluate the curve at t parametrically or by arc length.
    pub fn point(options: CurvePointOptions) -> Result<models::Vector2, Error> {
        crate::Client::curve_point(
            options.curve,
            options.t,
            options.by_arc_length.unwrap_or(false),
        )
    }

    /// Sample evenly spaced points along the curve.
    pub fn sample(options: CurveSampleOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_sample(
            options.curve,
            options.count as usize,
            options.by_arc_length.unwrap_or(false),
        )
    }

    /// Build the closed outline of a stroked polyline with the given width.
    pub fn stroke(options: StrokeOptions) -> Result<models::PointListResult, Error> {
        crate::Client::curve_stroke(
            options.points,
            options.width,
            options.closed.unwrap_or(false),
        )
    }

    /// Return the unit tangent vector at parameter t.
    pub fn tangent(options: CurvePointOptions) -> Result<models::Vector2, Error> {
        crate::Client::curve_tangent(options.curve, options.t)
    }
}

/// The stateless osb_client `Parsing` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Parsing;

impl Parsing {
    /// Serialize a beatmap model back to .osu text.
    pub fn export_osu(options: ExportOsuOptions) -> Result<models::ExportOsuResult, Error> {
        crate::Client::export_osu(options.beatmap)
    }

    /// Pack the listed files into an .osz archive and return its manifest.
    pub fn export_osz(options: OszExportOptions) -> Result<models::OszManifest, Error> {
        crate::Client::export_osz(&options.output, options.files)
    }

    /// Extract an .osz archive into a directory and return its manifest.
    pub fn import_osz(options: OszImportOptions) -> Result<models::OszManifest, Error> {
        crate::Client::import_osz(&options.path, &options.output_dir)
    }

    /// Parse .osb storyboard text into a sprite-count summary.
    pub fn parse_osb(options: TextOptions) -> Result<models::ParseOsbResult, Error> {
        crate::Client::parse_osb(&options.text)
    }

    /// Parse .osu beatmap text into the typed beatmap model.
    pub fn parse_osu(options: TextOptions) -> Result<models::Beatmap, Error> {
        crate::Client::parse_beatmap(&options.text)
    }

    /// Simplify a polyline with Douglas-Peucker tolerance.
    pub fn simplify(options: SimplifyOptions) -> Result<models::PointListResult, Error> {
        crate::Client::simplify(options.points, options.tolerance)
    }
}

/// The stateless osb_client `Diagnostics` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Diagnostics;

impl Diagnostics {
    /// Diagnose .osb storyboard text for parse and authoring issues.
    pub fn diagnose_osb(options: TextOptions) -> Result<models::DiagnosticReport, Error> {
        crate::Client::diagnose_osb(&options.text)
    }

    /// Diagnose .osu beatmap text for timing and structure issues.
    pub fn diagnose_osu(options: TextOptions) -> Result<models::DiagnosticReport, Error> {
        crate::Client::diagnose_osu(&options.text)
    }
}

/// The stateless osb_client `Helpers` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Helpers;

impl Helpers {
    /// Dispatch a shared motion-graphics helper by name with a raw input object.
    pub fn call(options: HelperOptions) -> Result<serde_json::Value, Error> {
        helper("Helpers.call", options)
    }

    /// Dispatch a storyboard command helper such as select, shift or merge by name.
    pub fn commands(options: HelperOptions) -> Result<Vec<models::StoryboardCommand>, Error> {
        helper_command_list("Helpers.commands", options)
    }

    /// Dispatch a keyframe channel helper such as flatten, scale or align by name.
    pub fn keyframes(options: HelperOptions) -> Result<serde_json::Value, Error> {
        helper("Helpers.keyframes", options)
    }
}

/// The stateless osb_client `Image` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Image;

impl Image {
    /// Read an image's dimensions and format metadata from a file path.
    pub fn info(options: PathOptions) -> Result<models::ImageInfo, Error> {
        crate::Client::image_info(&options.path)
    }

    /// Apply image filters, transforms and effects and write the result to an output path.
    pub fn process(options: ImageProcessOptions) -> Result<models::ImageInfo, Error> {
        crate::Client::image_process(&options.path, &options.output, options.options)
    }
}

/// The stateless osb_client `ImageGen` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct ImageGen;

impl ImageGen {
    /// Pack frame images into a sprite atlas and return its frames and output metadata.
    pub fn pack_atlas(options: AtlasOptions) -> Result<models::AtlasResult, Error> {
        crate::Client::pack_atlas(models::AtlasRequest {
            max_width: options.max_width,
            output: options.output,
            padding: options.padding.map(Some),
            paths: options.paths,
        })
    }

    /// Render vector shapes into an image and return its dimensions and metadata.
    pub fn render_shapes(options: RenderShapesOptions) -> Result<models::ImageInfo, Error> {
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

/// The stateless osb_client `Media` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Media;

impl Media {
    /// Encode an image sequence into a video file and return its media metadata.
    pub fn encode_video(options: EncodeVideoOptions) -> Result<models::MediaInfo, Error> {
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
    pub fn export_storyboard(options: StoryboardVideoOptions) -> Result<models::MediaInfo, Error> {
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
    pub fn extract_audio(options: ExtractAudioOptions) -> Result<(), Error> {
        crate::Client::extract_audio(&options.input, &options.output)
    }

    /// Extract image frames from a video file and return the frame count.
    pub fn extract_frames(options: ExtractFramesOptions) -> Result<models::FrameResult, Error> {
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
    pub fn info(options: PathOptions) -> Result<models::MediaInfo, Error> {
        crate::Client::media_info(&options.path)
    }
}

/// The stateless osb_client `Optimize` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Optimize;

impl Optimize {
    /// Optimize .osb storyboard text and return the rewritten text with statistics.
    pub fn optimize_osb(options: OptimizeOptions) -> Result<models::OptimizeResult, Error> {
        crate::Client::optimize_osb(&options.text, options.options)
    }

    /// Remove duplicate or unnecessary timing points from .osu text and return statistics.
    pub fn optimize_osu(options: OptimizeOsuOptions) -> Result<models::OptimizeOsuResult, Error> {
        crate::Client::optimize_osu(&options.text)
    }

    /// Optimize a storyboard model and return the rewritten .osb text with statistics.
    pub fn optimize_storyboard(
        options: OptimizeStoryboardOptions,
    ) -> Result<models::OptimizeResult, Error> {
        crate::Client::optimize_storyboard(options.storyboard, options.options)
    }
}

/// The stateless osb_client `Scene2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Scene2d;

impl Scene2d {
    /// Append a child node to a 2D scene and return the updated scene.
    pub fn add_child(options: Scene2dAddChildOptions) -> Result<models::Scene2dInput, Error> {
        crate::Client::scene2d_add_child(models::Scene2dAddChildRequest {
            child: Box::new(options.child),
            scene: Box::new(options.scene),
        })
    }

    /// Create a 2D group node for a scene with an optional layer and name.
    pub fn create_node(options: Scene2dCreateNodeOptions) -> Result<models::Node2dInput, Error> {
        crate::Client::scene2d_create_node(models::Scene2dCreateNodeRequest {
            layer: Some(options.layer),
            name: Some(options.name),
        })
    }

    /// Bake a 2D scene of animated nodes into a storyboard model.
    pub fn generate(options: Scene2dGenerateOptions) -> Result<models::Storyboard, Error> {
        crate::Client::generate_scene2d(options.input)
    }

    /// Return the 2D scene's keyframed time span.
    pub fn time_range(
        options: Scene2dTimeRangeOptions,
    ) -> Result<models::Scene2dTimeRangeResult, Error> {
        crate::Client::scene2d_time_range(models::Scene2dTimeRangeRequest {
            scene: Box::new(options.scene),
        })
    }
}

/// The stateless osb_client `Scene3d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Scene3d;

impl Scene3d {
    /// Append a child node to a 3D scene and return the updated scene.
    pub fn add_child(options: Scene3dAddChildOptions) -> Result<models::Scene3dInput, Error> {
        crate::Client::scene3d_add_child(models::Scene3dAddChildRequest {
            child: Box::new(options.child),
            scene: Box::new(options.scene),
        })
    }

    /// Create an empty 3D group node for a scene with optional layer and name.
    pub fn create_node(options: Node3dCreateOptions) -> Result<models::Node3dInput, Error> {
        crate::Client::scene3d_create_node(models::Node3dCreateRequest {
            layer: options.layer.map(Some),
            name: options.name.map(Some),
        })
    }

    /// Bake a 3D scene into a storyboard model with resolved command spans.
    pub fn generate(options: Scene3dGenerateOptions) -> Result<models::BakedStoryboard, Error> {
        crate::Client::generate_scene3d(options.input)
    }

    /// Return the 3D scene's keyframed time span.
    pub fn time_range(
        options: Scene3dTimeRangeOptions,
    ) -> Result<models::Scene3dTimeRangeResult, Error> {
        crate::Client::scene3d_time_range(models::Scene3dTimeRangeRequest {
            scene: Box::new(options.scene),
        })
    }
}

/// The stateless osb_client `Line2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Line2d;

impl Line2d {
    /// Create a 2D line node referencing a line texture with optional origin and bitmap size.
    pub fn create(options: Line2dCreateOptions) -> Result<models::Node2dInput, Error> {
        crate::Client::line2d_create(models::Line2dCreateRequest {
            texture_path: options.texture_path,
            origin: options.origin.map(Some),
            bitmap_size: options.bitmap_size.map(Some),
        })
    }
}

/// The stateless osb_client `Triangle2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Triangle2d;

impl Triangle2d {
    /// Create a 2D triangle node with optional texture, origin and bitmap size.
    pub fn create(options: Triangle2dCreateOptions) -> Result<models::Node2dInput, Error> {
        crate::Client::triangle2d_create(models::Triangle2dCreateRequest {
            texture_path: options.texture_path,
            origin: options.origin.map(Some),
            bitmap_size: options.bitmap_size.map(Some),
        })
    }
}

/// The stateless osb_client `Mesh2d` client. Call its associated functions directly; it has no instance state and does not need disposal.
pub struct Mesh2d;

impl Mesh2d {
    /// Create a 2D mesh node with optional texture, origin and bitmap size.
    pub fn create(options: Mesh2dCreateOptions) -> Result<models::Node2dInput, Error> {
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
    pub fn fft(&self, options: FftOptions) -> Result<models::FftResult, Error> {
        crate::Client::fft(
            &options.path,
            options.time.unwrap_or(0.0),
            options.magnitudes.unwrap_or(64).max(0) as usize,
        )
    }

    /// Sample FFT magnitudes from the runtime's loaded audio with optional cutoff and advanced options.
    pub fn get_fft(&mut self, options: GetFftOptions) -> Result<models::FftResult, Error> {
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
    pub fn get_fft_frequency(&mut self, options: FftFrequencyOptions) -> Result<f64, Error> {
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
        Self::new(640.0, 480.0)
    }
}

impl Generator {
    /// Creates a generator runtime with the given storyboard resolution.
    pub fn new(width: f64, height: f64) -> Self {
        Generator {
            sb: crate::Runtime::new(width as f32, height as f32),
        }
    }

    /// Creates the audio client bound to this generator's live runtime.
    pub fn create_audio(&mut self) -> Audio<'_> {
        Audio {
            sb: Some(&mut self.sb),
        }
    }

    /// The audio client bound to this generator's live runtime.
    pub fn audio(&mut self) -> Audio<'_> {
        self.create_audio()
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
        options: TimeOptions,
    ) -> Result<Option<models::ControlPoint>, Error> {
        self.sb
            .exec(json!({ "op": "Generator.controlPointAt", "time": options.time }))
    }

    /// Create an anonymous nested child group beneath the specified parent layer or group.
    pub fn create_group(&mut self, options: GeneratorGroupOptions) -> Result<Group<'_>, Error> {
        let result: models::LayerHandle = self
            .sb
            .exec(json!({ "op": "Generator.createGroup", "parent": options.parent }))?;
        Ok(Group {
            sb: &mut self.sb,
            handle: result,
        })
    }

    /// Find a generator or scene camera by index or name.
    pub fn get_camera(
        &mut self,
        options: GeneratorObjectOptions,
    ) -> Result<models::SceneCameraValue, Error> {
        let mut request = json!({ "op": "Generator.getCamera" });
        if let Some(index) = options.index {
            request["index"] = json!(index);
        }
        if let Some(name) = options.name {
            request["name"] = json!(name);
        }
        self.sb.exec(request)
    }

    /// Resolve a layer by name (creating a custom layer on first use with an optional osu! layer assignment) or by index, optionally constrained to an osu! layer.
    pub fn get_layer(&mut self, options: LayerHandleOptions) -> Result<Layer<'_>, Error> {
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

    /// Find a created or scene-contained line node by index or name.
    pub fn get_line(
        &mut self,
        options: GeneratorObjectOptions,
    ) -> Result<models::Node3dInput, Error> {
        let mut request = json!({ "op": "Generator.getLine" });
        if let Some(index) = options.index {
            request["index"] = json!(index);
        }
        if let Some(name) = options.name {
            request["name"] = json!(name);
        }
        self.sb.exec(request)
    }

    /// Find a created or scene-contained mesh node by index or name.
    pub fn get_mesh(
        &mut self,
        options: GeneratorObjectOptions,
    ) -> Result<models::Node3dInput, Error> {
        let mut request = json!({ "op": "Generator.getMesh" });
        if let Some(index) = options.index {
            request["index"] = json!(index);
        }
        if let Some(name) = options.name {
            request["name"] = json!(name);
        }
        self.sb.exec(request)
    }

    /// Find a generator scene by index or name.
    pub fn get_scene(
        &mut self,
        options: GeneratorObjectOptions,
    ) -> Result<models::SceneInput, Error> {
        let mut request = json!({ "op": "Generator.getScene" });
        if let Some(index) = options.index {
            request["index"] = json!(index);
        }
        if let Some(name) = options.name {
            request["name"] = json!(name);
        }
        self.sb.exec(request)
    }

    /// Find a storyboard sprite by global index or name across all layers.
    pub fn get_sprite(&mut self, options: GeneratorObjectOptions) -> Result<Sprite<'_>, Error> {
        let mut request = json!({ "op": "Generator.getSprite" });
        if let Some(index) = options.index {
            request["index"] = json!(index);
        }
        if let Some(name) = options.name {
            request["name"] = json!(name);
        }
        let handle: models::Handle = self.sb.exec(request)?;
        Ok(Sprite {
            sb: &mut self.sb,
            handle,
        })
    }

    /// Find a created or scene-contained triangle node by index or name.
    pub fn get_triangle(
        &mut self,
        options: GeneratorObjectOptions,
    ) -> Result<models::Node3dInput, Error> {
        let mut request = json!({ "op": "Generator.getTriangle" });
        if let Some(index) = options.index {
            request["index"] = json!(index);
        }
        if let Some(name) = options.name {
            request["name"] = json!(name);
        }
        self.sb.exec(request)
    }

    /// Import .osb storyboard text into the active storyboard and return its sprite count.
    pub fn import_osb(&mut self, options: TextOptions) -> Result<i32, Error> {
        let result: models::ImportOsbResult = self
            .sb
            .exec(json!({ "op": "Generator.importOsb", "text": options.text }))?;
        Ok(result.sprite_count)
    }

    /// Parse .osu text and make it the active beatmap.
    pub fn load_beatmap(
        &mut self,
        options: TextOptions,
    ) -> Result<models::LoadBeatmapResult, Error> {
        self.sb
            .exec(json!({ "op": "Generator.loadBeatmap", "text": options.text }))
    }

    /// Return a deterministic random number in the requested range.
    pub fn random(&mut self, options: RandomOptions) -> Result<f64, Error> {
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
    pub fn timing_point_at(&mut self, options: TimeOptions) -> Result<models::ControlPoint, Error> {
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
    pub fn add_index(&mut self, options: GroupAddIndexOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(
            json!({ "op": "Layer.addIndex", "layer": self.handle.layer, "index": options.index }),
        )?;
        Ok(())
    }

    /// Move the layer or group to a different standard osu! layer.
    pub fn change_position(&mut self, options: GroupChangePositionOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Layer.changePosition", "layer": self.handle.layer, "osbLayer": options.osb_layer }))?;
        Ok(())
    }

    /// Create an animation sprite on a layer or group and return its layer/sprite handle.
    pub fn create_animation(
        &mut self,
        options: CreateAnimationOptions,
    ) -> Result<Animation<'_>, Error> {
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
            sb: &mut *self.sb,
            handle,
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
    pub fn create_sample(&mut self, options: CreateSampleOptions) -> Result<Sample<'_>, Error> {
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
    pub fn reverse_depth(&mut self, options: GroupReverseDepthOptions) -> Result<(), Error> {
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
    pub fn add_index(&mut self, options: GroupAddIndexOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(
            json!({ "op": "Group.addIndex", "layer": self.handle.layer, "index": options.index }),
        )?;
        Ok(())
    }

    /// Move the group to a different standard osu! layer.
    pub fn change_position(&mut self, options: GroupChangePositionOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Group.changePosition", "layer": self.handle.layer, "osbLayer": options.osb_layer }))?;
        Ok(())
    }

    /// Remove all transform commands from the group and report whether any were cleared.
    pub fn clear_all_commands(&mut self, options: GroupClearOptions) -> Result<bool, Error> {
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
    pub fn clear_commands(&mut self, options: GroupClearCommandsOptions) -> Result<bool, Error> {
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
    pub fn command(&mut self, options: GroupCommandOptions) -> Result<(), Error> {
        let mut request = json!({
            "op": "Group.command",
            "layer": self.handle.layer,
            "kind": options.kind,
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
        options: CreateAnimationOptions,
    ) -> Result<Animation<'_>, Error> {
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
            sb: &mut *self.sb,
            handle,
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
    pub fn create_sample(&mut self, options: CreateSampleOptions) -> Result<Sample<'_>, Error> {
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
    pub fn create_sprite(&mut self, options: CreateSpriteOptions) -> Result<Sprite<'_>, Error> {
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
    pub fn in_screen_bounds(&mut self, options: GroupBoundsOptions) -> Result<bool, Error> {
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
    pub fn is_active(&mut self, options: GroupTimeOptions) -> Result<bool, Error> {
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
    pub fn reverse_depth(&mut self, options: GroupReverseDepthOptions) -> Result<(), Error> {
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
        options: GroupInitialStateOptions,
    ) -> Result<models::SpriteState, Error> {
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
    pub fn state_at(&mut self, options: GroupTimeOptions) -> Result<models::SpriteState, Error> {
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
    pub fn start_loop_group(&mut self, options: StartLoopGroupOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Sprite.startLoopGroup", "layer": self.handle.layer, "sprite": self.handle.sprite, "startTime": options.start_time, "count": options.count }))?;
        Ok(())
    }

    /// Start a trigger command group on the sprite with a name, time span and group id.
    pub fn start_trigger_group(&mut self, options: StartTriggerGroupOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Sprite.startTriggerGroup", "layer": self.handle.layer, "sprite": self.handle.sprite, "name": options.name, "startTime": options.start_time, "endTime": options.end_time, "group": options.group }))?;
        Ok(())
    }

    /// Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
    pub fn state_at(&mut self, options: SpriteTimeOptions) -> Result<models::SpriteState, Error> {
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
    sb: &'a mut crate::Runtime,
    handle: models::Handle,
}

impl<'a> Animation<'a> {
    /// The animation's layer handle.
    pub fn layer(&self) -> i32 {
        self.handle.layer
    }

    /// The animation's index within its layer.
    pub fn sprite(&self) -> i32 {
        self.handle.sprite
    }

    /// Return the effective end time of the animation sprite in milliseconds.
    pub fn end_time(&mut self) -> Result<f64, Error> {
        let result: models::ScalarResult = self.sb.exec(json!({ "op": "Animation.endTime", "layer": self.handle.layer, "sprite": self.handle.sprite }))?;
        Ok(result.value)
    }

    /// Return the frame index active at the requested time.
    pub fn frame_at(
        &mut self,
        options: SpriteTimeOptions,
    ) -> Result<models::FrameIndexResult, Error> {
        self.sb.exec(json!({ "op": "Animation.frameAt", "layer": self.handle.layer, "sprite": self.handle.sprite, "time": options.time }))
    }

    /// Return the animation sprite's initial state and frame metadata.
    pub fn info(&mut self) -> Result<models::SpriteInfo, Error> {
        self.sb.exec(json!({ "op": "Animation.info", "layer": self.handle.layer, "sprite": self.handle.sprite }))
    }

    /// Return the duration of one complete animation loop in milliseconds.
    pub fn loop_duration(&mut self) -> Result<f64, Error> {
        let result: models::ScalarResult = self.sb.exec(json!({ "op": "Animation.loopDuration", "layer": self.handle.layer, "sprite": self.handle.sprite }))?;
        Ok(result.value)
    }

    /// Return the frame-numbered texture path active at the requested time.
    pub fn texture_path_at(&mut self, options: SpriteTimeOptions) -> Result<String, Error> {
        let result: models::StringResult = self.sb.exec(json!({ "op": "Animation.texturePathAt", "layer": self.handle.layer, "sprite": self.handle.sprite, "time": options.time }))?;
        Ok(result.value)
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
    pub fn create(&mut self, options: CreateSampleOptions) -> Result<Sample<'_>, Error> {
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
    pub fn set_exclude(&mut self, options: SampleExcludeOptions) -> Result<(), Error> {
        let _: models::OkResult = self.sb.exec(json!({ "op": "Sample.setExclude", "layer": self.layer, "sample": self.sample, "exclude": options.exclude }))?;
        Ok(())
    }

    /// Write a sample as its .osb line with optional export settings.
    pub fn write_osb(&mut self, options: SampleWriteOsbOptions) -> Result<String, Error> {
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
/// when the callback returns an error or panics.
pub fn create_storyboard_with<T, E, F>(
    options: crate::StoryboardOptions,
    callback: F,
) -> Result<T, E>
where
    E: From<Error>,
    F: FnOnce(&mut Generator) -> Result<T, E>,
{
    let mut guard = StoryboardRuntimeGuard {
        runtime: Some(Generator::new(options.width, options.height)),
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
            audio: Audio { sb: None },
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
