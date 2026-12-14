#nullable disable
using System.Collections.Generic;
using tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client;

/// <summary>
/// An easing evaluation request.
/// </summary>
public sealed class ApplyEasingOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public Easing Easing { get; set; }

    /// <summary>
    /// The normalized time in `0.0..=1.0`.
    /// </summary>
    public double T { get; set; }
}

/// <summary>
/// A circular-arc sampling request.
/// </summary>
public sealed class ArcOptions
{
    /// <summary>
    /// The arc centre.
    /// </summary>
    public Vector2 Center { get; set; }

    /// <summary>
    /// The number of points (default `64`).
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The radius.
    /// </summary>
    public double Radius { get; set; }

    /// <summary>
    /// The start angle in degrees.
    /// </summary>
    public double StartAngle { get; set; }

    /// <summary>
    /// The sweep angle in degrees.
    /// </summary>
    public double SweepAngle { get; set; }
}

/// <summary>
/// A sprite-atlas packing request.
/// </summary>
public sealed class AtlasOptions
{
    /// <summary>
    /// The maximum atlas width in pixels.
    /// </summary>
    public int MaxWidth { get; set; }

    /// <summary>
    /// The atlas output path.
    /// </summary>
    public string Output { get; set; }

    /// <summary>
    /// The padding between frames in pixels (default `0`).
    /// </summary>
    public int? Padding { get; set; }

    /// <summary>
    /// The frame image paths.
    /// </summary>
    public List<string> Paths { get; set; }
}

/// <summary>
/// A request naming a beatmap difficulty.
/// </summary>
public sealed class BeatmapNameOptions
{
    /// <summary>
    /// The beatmap difficulty name (`version`).
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// A `Beatmap.*` value query.
/// </summary>
public sealed class BeatmapTimeOptions
{
    /// <summary>
    /// The beatmap value.
    /// </summary>
    public Beatmap Beatmap { get; set; }

    /// <summary>
    /// The query time in milliseconds.
    /// </summary>
    public double Time { get; set; }
}

/// <summary>
/// A value request carrying a beatmap.
/// </summary>
public sealed class BeatmapValueOptions
{
    /// <summary>
    /// The beatmap model.
    /// </summary>
    public Beatmap Beatmap { get; set; }
}

/// <summary>
/// A polygon boolean request.
/// </summary>
public sealed class BooleanOptions
{
    /// <summary>
    /// The clip polygon.
    /// </summary>
    public List<Vector2> Clip { get; set; }

    /// <summary>
    /// The operation to apply.
    /// </summary>
    public BooleanOperation Operation { get; set; }

    /// <summary>
    /// The subject polygon.
    /// </summary>
    public List<Vector2> Subject { get; set; }
}

/// <summary>
/// A request to sample a 2D camera.
/// </summary>
public sealed class Camera2dStateOptions
{
    /// <summary>
    /// The camera to sample.
    /// </summary>
    public Camera2dInput Camera { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }
}

/// <summary>
/// A `Camera3d.create` request.
/// </summary>
public sealed class Camera3dCreateOptions
{
    /// <summary>
    /// The camera projection (default perspective).
    /// </summary>
    public Camera3dKind? Kind { get; set; }
}

/// <summary>
/// A request to sample a 3D camera.
/// </summary>
public sealed class Camera3dStateOptions
{
    /// <summary>
    /// The camera to sample.
    /// </summary>
    public Camera3dInput Camera { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }
}

/// <summary>
/// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4`
/// depending on `kind`.
/// </summary>
public sealed class CommandOptions
{
    /// <summary>
    /// An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.
    /// </summary>
    public List<double> CubicBezier { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public Easing Easing { get; set; }

    /// <summary>
    /// The end value (scalar, point or color).
    /// </summary>
    public object End { get; set; }

    /// <summary>
    /// The command end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// A typed end value (preferred over the legacy raw `end` field).
    /// </summary>
    public CommandValue EndValue { get; set; }

    /// <summary>
    /// The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`,
    /// `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`,
    /// `flipV`, `additive`).
    /// </summary>
    public string Kind { get; set; }

    /// <summary>
    /// The parameter kind for a `parameter` command.
    /// </summary>
    public ParameterType? Parameter { get; set; }

    /// <summary>
    /// The start value (scalar, point or color).
    /// </summary>
    public object Start { get; set; }

    /// <summary>
    /// The command start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }

    /// <summary>
    /// A typed start value (preferred over the legacy raw `start` field).
    /// </summary>
    public CommandValue StartValue { get; set; }
}

/// <summary>
/// A `ControlPoint.*` value query.
/// </summary>
public sealed class ControlPointValueOptions
{
    /// <summary>
    /// The control point value.
    /// </summary>
    public ControlPoint ControlPoint { get; set; }
}

/// <summary>
/// Create an animation sprite.
/// </summary>
public sealed class CreateAnimationOptions
{
    /// <summary>
    /// Delay between frames, in milliseconds.
    /// </summary>
    public double FrameDelay { get; set; }

    /// <summary>
    /// The number of frames.
    /// </summary>
    public int Frames { get; set; }

    /// <summary>
    /// The target layer name (omitted when `layerHandle` is set).
    /// </summary>
    public string Layer { get; set; }

    /// <summary>
    /// How the animation loops.
    /// </summary>
    public OsbLoopType LoopType { get; set; }

    /// <summary>
    /// The sprite anchor origin.
    /// </summary>
    public OsbOrigin Origin { get; set; }

    /// <summary>
    /// The texture path (relative to the mapset).
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// The initial position.
    /// </summary>
    public Vector2 Position { get; set; }
}

/// <summary>
/// Create a sound sample on a layer.
/// </summary>
public sealed class CreateSampleOptions
{
    /// <summary>
    /// The target layer name (omitted when `layerHandle` is set).
    /// </summary>
    public string Layer { get; set; }

    /// <summary>
    /// The sample path (relative to the mapset).
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }

    /// <summary>
    /// The sample volume (`0..=100`).
    /// </summary>
    public double? Volume { get; set; }
}

/// <summary>
/// Create a sprite.
/// </summary>
public sealed class CreateSpriteOptions
{
    /// <summary>
    /// The target layer name (omitted when `layerHandle` is set).
    /// </summary>
    public string Layer { get; set; }

    /// <summary>
    /// The sprite anchor origin.
    /// </summary>
    public OsbOrigin Origin { get; set; }

    /// <summary>
    /// The texture path (relative to the mapset).
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// The initial position; omitted means the sprite's default.
    /// </summary>
    public Vector2 Position { get; set; }
}

/// <summary>
/// A curve hit-test request.
/// </summary>
public sealed class CurveDistanceOptions
{
    /// <summary>
    /// The curve.
    /// </summary>
    public CurveSpec Curve { get; set; }

    /// <summary>
    /// The query point.
    /// </summary>
    public Vector2 Point { get; set; }
}

/// <summary>
/// A curve offset request.
/// </summary>
public sealed class CurveOffsetOptions
{
    /// <summary>
    /// The curve.
    /// </summary>
    public CurveSpec Curve { get; set; }

    /// <summary>
    /// The signed offset along the curve's local normal.
    /// </summary>
    public double Distance { get; set; }
}

/// <summary>
/// A curve query at a parametric or arc-length position.
/// </summary>
public sealed class CurvePointOptions
{
    /// <summary>
    /// Sample by arc length instead of the raw parameter (default `false`).
    /// </summary>
    public bool? ByArcLength { get; set; }

    /// <summary>
    /// The curve.
    /// </summary>
    public CurveSpec Curve { get; set; }

    /// <summary>
    /// The position in `0.0..=1.0`.
    /// </summary>
    public double T { get; set; }
}

/// <summary>
/// A curve query.
/// </summary>
public sealed class CurveOptions
{
    /// <summary>
    /// The curve.
    /// </summary>
    public CurveSpec Curve { get; set; }
}

/// <summary>
/// A curve sampling request.
/// </summary>
public sealed class CurveSampleOptions
{
    /// <summary>
    /// Sample by arc length instead of the raw parameter (default `false`).
    /// </summary>
    public bool? ByArcLength { get; set; }

    /// <summary>
    /// The number of points to sample.
    /// </summary>
    public int Count { get; set; }

    /// <summary>
    /// The curve.
    /// </summary>
    public CurveSpec Curve { get; set; }
}

/// <summary>
/// A diagnostics request for the beatmap model.
/// </summary>
public sealed class DiagnoseBeatmapOptions
{
    /// <summary>
    /// The beatmap model.
    /// </summary>
    public Beatmap Beatmap { get; set; }
}

/// <summary>
/// A diagnostics request for the storyboard model.
/// </summary>
public sealed class DiagnoseStoryboardOptions
{
    /// <summary>
    /// The storyboard model.
    /// </summary>
    public Storyboard Storyboard { get; set; }
}

/// <summary>
/// A `Beatmap.difficultyRange` request.
/// </summary>
public sealed class DifficultyRangeOptions
{
    /// <summary>
    /// The difficulty setting value in `0..=10`.
    /// </summary>
    public double Difficulty { get; set; }

    /// <summary>
    /// The output value at difficulty `10`.
    /// </summary>
    public double Max { get; set; }

    /// <summary>
    /// The output value at difficulty `5`.
    /// </summary>
    public double Mid { get; set; }

    /// <summary>
    /// The output value at difficulty `0`.
    /// </summary>
    public double Min { get; set; }
}

/// <summary>
/// A named-or-custom easing evaluation request.
/// </summary>
public sealed class EasingValueOptions
{
    /// <summary>
    /// A CSS-style cubic-bezier's control points `[x1, y1, x2, y2]`.
    /// </summary>
    public List<double> CubicBezier { get; set; }

    /// <summary>
    /// A named easing (used when `cubicBezier` is absent).
    /// </summary>
    public Easing? Easing { get; set; }

    /// <summary>
    /// The normalized time in `0.0..=1.0`.
    /// </summary>
    public double T { get; set; }
}

/// <summary>
/// An ellipse sampling request.
/// </summary>
public sealed class EllipseOptions
{
    /// <summary>
    /// The ellipse centre.
    /// </summary>
    public Vector2 Center { get; set; }

    /// <summary>
    /// The number of points (default `64`).
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The horizontal radius.
    /// </summary>
    public double RadiusX { get; set; }

    /// <summary>
    /// The vertical radius.
    /// </summary>
    public double RadiusY { get; set; }
}

/// <summary>
/// An image-sequence encoding request (frames -&gt; video).
/// </summary>
public sealed class EncodeVideoOptions
{
    /// <summary>
    /// The video codec (default `libx264`).
    /// </summary>
    public string Codec { get; set; }

    /// <summary>
    /// The constant-rate-factor quality (`0`-`51`; lower is better).
    /// </summary>
    public int? Crf { get; set; }

    /// <summary>
    /// The frame rate.
    /// </summary>
    public double Fps { get; set; }

    /// <summary>
    /// The input filename pattern (e.g. `frames/frame_%04d.png`).
    /// </summary>
    public string InputPattern { get; set; }

    /// <summary>
    /// The output video path.
    /// </summary>
    public string Output { get; set; }

    /// <summary>
    /// The output pixel format (default `yuv420p`).
    /// </summary>
    public string PixelFormat { get; set; }
}

/// <summary>
/// A request to export a beatmap as `.osu` text.
/// </summary>
public sealed class ExportOsuOptions
{
    /// <summary>
    /// The beatmap to serialize.
    /// </summary>
    public Beatmap Beatmap { get; set; }
}

/// <summary>
/// An audio-extraction request (media -&gt; audio file).
/// </summary>
public sealed class ExtractAudioOptions
{
    /// <summary>
    /// The input media path.
    /// </summary>
    public string Input { get; set; }

    /// <summary>
    /// The output audio path (its extension selects the format).
    /// </summary>
    public string Output { get; set; }
}

/// <summary>
/// A frame-extraction request (video -&gt; image sequence).
/// </summary>
public sealed class ExtractFramesOptions
{
    /// <summary>
    /// The maximum number of frames to extract.
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The end time in seconds (exclusive).
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The sampling rate (frames per second); defaults to the source rate.
    /// </summary>
    public double? Fps { get; set; }

    /// <summary>
    /// Scale frames to this height.
    /// </summary>
    public int? Height { get; set; }

    /// <summary>
    /// The input media path.
    /// </summary>
    public string Input { get; set; }

    /// <summary>
    /// The directory to write frames into.
    /// </summary>
    public string OutputDir { get; set; }

    /// <summary>
    /// The output pixel format (default `png` for frames).
    /// </summary>
    public string PixelFormat { get; set; }

    /// <summary>
    /// The start time in seconds.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// Scale frames to this width.
    /// </summary>
    public int? Width { get; set; }
}

/// <summary>
/// Query the FFT frequency for an audio path or custom override.
/// </summary>
public sealed class FftFrequencyOptions
{
    /// <summary>
    /// A positive custom frequency override in hertz.
    /// </summary>
    public double? CustomFrequency { get; set; }

    /// <summary>
    /// Optional audio path (relative to the mapset root) to inspect.
    /// </summary>
    public string Path { get; set; }
}

/// <summary>
/// An FFT request against a `.wav` file.
/// </summary>
public sealed class FftOptions
{
    /// <summary>
    /// A normalization cut-off fraction in `0..=1`.
    /// </summary>
    public double? Cutoff { get; set; }

    /// <summary>
    /// The easing applied across the bins.
    /// </summary>
    public Easing? Easing { get; set; }

    /// <summary>
    /// Number of raw FFT floating-point values (default 1024).
    /// </summary>
    public int? FloatingPointValues { get; set; }

    /// <summary>
    /// A frequency cut-off in hertz.
    /// </summary>
    public double? FrequencyCutoff { get; set; }

    /// <summary>
    /// Output length multiplier (source default 10 for advanced sampling).
    /// </summary>
    public int? LengthMultiplier { get; set; }

    /// <summary>
    /// Number of frequency bins.
    /// </summary>
    public int? Magnitudes { get; set; }

    /// <summary>
    /// Path to the audio file.
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// Whether to duplicate each bin into separate channel values.
    /// </summary>
    public bool? SplitChannels { get; set; }

    /// <summary>
    /// Spectrum stretch factor (1.0 by default).
    /// </summary>
    public double? Stretch { get; set; }

    /// <summary>
    /// Sample time in milliseconds.
    /// </summary>
    public double? Time { get; set; }
}

/// <summary>
/// A curve-fitting request: approximate a polyline with cubic Béziers.
/// </summary>
public sealed class FitOptions
{
    /// <summary>
    /// The points to fit.
    /// </summary>
    public List<Vector2> Points { get; set; }

    /// <summary>
    /// The maximum allowed deviation.
    /// </summary>
    public double Tolerance { get; set; }
}

/// <summary>
/// A `Generator.createCamera` request.
/// </summary>
public sealed class GeneratorCameraCreateOptions
{
    /// <summary>
    /// The scene dimension.
    /// </summary>
    public SceneKind Dimension { get; set; }

    /// <summary>
    /// The 3D projection kind (ignored for 2D cameras).
    /// </summary>
    public Camera3dKind? Kind { get; set; }
}

/// <summary>
/// Configure generator context paths and metadata.
/// </summary>
public sealed class GeneratorContextOptions
{
    /// <summary>
    /// The script base identifier.
    /// </summary>
    public string BaseName { get; set; }

    /// <summary>
    /// The mapset root directory.
    /// </summary>
    public string MapsetPath { get; set; }

    /// <summary>
    /// Whether the effect is marked multithreaded.
    /// </summary>
    public bool? Multithreaded { get; set; }

    /// <summary>
    /// The script name.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The project root directory.
    /// </summary>
    public string ProjectPath { get; set; }

    /// <summary>
    /// Optionally reseed the deterministic RNG.
    /// </summary>
    public int? RandomSeed { get; set; }

    /// <summary>
    /// The storyboard folder name.
    /// </summary>
    public string StoryboardFolder { get; set; }
}

/// <summary>
/// A `Generator.createNode` request.
/// </summary>
public sealed class GeneratorNodeCreateOptions
{
    /// <summary>
    /// The scene dimension.
    /// </summary>
    public SceneKind Dimension { get; set; }

    /// <summary>
    /// The osu! layer.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// A `Generator.createSegment` request.
/// </summary>
public sealed class GeneratorSegmentOptions
{
    /// <summary>
    /// The parent layer handle.
    /// </summary>
    public LayerHandle Parent { get; set; }
}

/// <summary>
/// A `Generator.createSprite` request.
/// </summary>
public sealed class GeneratorSpriteCreateOptions
{
    /// <summary>
    /// Whether the sprite composites additively.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The scene dimension.
    /// </summary>
    public SceneKind Dimension { get; set; }

    /// <summary>
    /// The 2D anchor origin (used for `scene2d`).
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The 3D anchor origin id (used for `scene3d`).
    /// </summary>
    public int? Origin3d { get; set; }

    /// <summary>
    /// The sprite texture path.
    /// </summary>
    public string TexturePath { get; set; }
}

/// <summary>
/// An FFT request against the runtime's loaded audio.
/// </summary>
public sealed class GetFftOptions
{
    /// <summary>
    /// A normalization cut-off fraction in `0..=1`.
    /// </summary>
    public double? Cutoff { get; set; }

    /// <summary>
    /// The easing applied across the bins.
    /// </summary>
    public Easing? Easing { get; set; }

    /// <summary>
    /// Number of raw FFT floating-point values (default 1024).
    /// </summary>
    public int? FloatingPointValues { get; set; }

    /// <summary>
    /// A frequency cut-off in hertz (enables advanced spectrum sampling).
    /// </summary>
    public double? FrequencyCutoff { get; set; }

    /// <summary>
    /// Output length multiplier (source default 10 for advanced sampling).
    /// </summary>
    public int? LengthMultiplier { get; set; }

    /// <summary>
    /// Number of frequency bins.
    /// </summary>
    public int Magnitudes { get; set; }

    /// <summary>
    /// Optional audio path (relative to the mapset root) to sample instead of
    /// the loaded audio.
    /// </summary>
    public string Path { get; set; }

    /// <summary>
    /// Whether to duplicate each bin into separate channel values.
    /// </summary>
    public bool? SplitChannels { get; set; }

    /// <summary>
    /// Spectrum stretch factor (1.0 by default).
    /// </summary>
    public double? Stretch { get; set; }

    /// <summary>
    /// Sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }
}

/// <summary>
/// The anchor offset for an origin.
/// </summary>
public sealed class GetOriginVectorOptions
{
    /// <summary>
    /// The sprite height.
    /// </summary>
    public double Height { get; set; }

    /// <summary>
    /// The sprite anchor origin.
    /// </summary>
    public OsbOrigin Origin { get; set; }

    /// <summary>
    /// The sprite width.
    /// </summary>
    public double Width { get; set; }
}

/// <summary>
/// A motion-graphics helper call: a helper `name` plus its input.
/// </summary>
public sealed class HelperOptions
{
    /// <summary>
    /// The helper's input (a keyframe channel, a command list, or its parameters).
    /// </summary>
    public object Input { get; set; }

    /// <summary>
    /// The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// An image processing request: read `path`, apply `options`, write `output`.
/// </summary>
public sealed class ImageProcessOptions
{
    /// <summary>
    /// The processing options.
    /// </summary>
    public ImageOptions Options { get; set; }

    /// <summary>
    /// The output file path (its extension selects the format).
    /// </summary>
    public string Output { get; set; }

    /// <summary>
    /// The input file path.
    /// </summary>
    public string Path { get; set; }
}

/// <summary>
/// Whether a rotated sprite's bounding box intersects the widescreen
/// storyboard area.
/// </summary>
public sealed class InScreenBoundsOptions
{
    /// <summary>
    /// The anchor offset (from `GetOriginVector`).
    /// </summary>
    public Vector2 Origin { get; set; }

    /// <summary>
    /// The sprite centre position.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// The rotation in radians.
    /// </summary>
    public double Rotation { get; set; }

    /// <summary>
    /// The sprite size.
    /// </summary>
    public Vector2 Size { get; set; }
}

/// <summary>
/// Resolve (or create) a layer by name.
/// </summary>
public sealed class LayerHandleOptions
{
    /// <summary>
    /// The layer name.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// A `Line2d.create` request.
/// </summary>
public sealed class Line2dCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// The line anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The line texture path.
    /// </summary>
    public string TexturePath { get; set; }
}

/// <summary>
/// A `Line3d.create` request.
/// </summary>
public sealed class Line3dCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// The line anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The line texture path.
    /// </summary>
    public string TexturePath { get; set; }
}

/// <summary>
/// A line-segment intersection request.
/// </summary>
public sealed class LineIntersectOptions
{
    /// <summary>
    /// The first segment's start.
    /// </summary>
    public Vector2 A1 { get; set; }

    /// <summary>
    /// The first segment's end.
    /// </summary>
    public Vector2 A2 { get; set; }

    /// <summary>
    /// The second segment's start.
    /// </summary>
    public Vector2 B1 { get; set; }

    /// <summary>
    /// The second segment's end.
    /// </summary>
    public Vector2 B2 { get; set; }
}

/// <summary>
/// A `Loop.detect` request.
/// </summary>
public sealed class LoopDetectOptions
{
    /// <summary>
    /// Maximum candidate period.
    /// </summary>
    public double MaxPeriod { get; set; }

    /// <summary>
    /// Minimum candidate period.
    /// </summary>
    public double MinPeriod { get; set; }

    /// <summary>
    /// The sampled signal.
    /// </summary>
    public List<LoopSampleInput> Samples { get; set; }

    /// <summary>
    /// Maximum allowed mismatch.
    /// </summary>
    public double Tolerance { get; set; }
}

/// <summary>
/// A stateless math operation: a function name plus its positional arguments.
/// </summary>
public sealed class MathOptions
{
    /// <summary>
    /// The positional arguments (numbers, vectors, matrices, quaternions, ...).
    /// </summary>
    public List<object> Args { get; set; }

    /// <summary>
    /// The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// A `Mesh2d.create` request.
/// </summary>
public sealed class Mesh2dCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The texture anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The default texture path.
    /// </summary>
    public string TexturePath { get; set; }
}

/// <summary>
/// A `Mesh3d.create` request.
/// </summary>
public sealed class Mesh3dCreateOptions
{
    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// A `Node2d.addChild` request.
/// </summary>
public sealed class Node2dAddChildOptions
{
    /// <summary>
    /// The child to append.
    /// </summary>
    public Node2dInput Child { get; set; }

    /// <summary>
    /// The node to update.
    /// </summary>
    public Node2dInput Node { get; set; }
}

/// <summary>
/// A `Node2d.create` request.
/// </summary>
public sealed class Node2dCreateOptions
{
    /// <summary>
    /// The osu! layer this node writes to.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// A `Node2d.timeRange` request.
/// </summary>
public sealed class Node2dTimeRangeOptions
{
    /// <summary>
    /// The node to inspect.
    /// </summary>
    public Node2dInput Node { get; set; }
}

/// <summary>
/// A `Node3d.addChild` request.
/// </summary>
public sealed class Node3dAddChildOptions
{
    /// <summary>
    /// The child to append.
    /// </summary>
    public Node3dInput Child { get; set; }

    /// <summary>
    /// The node to update.
    /// </summary>
    public Node3dInput Node { get; set; }
}

/// <summary>
/// A `Node3d.create` request: an empty group node.
/// </summary>
public sealed class Node3dCreateOptions
{
    /// <summary>
    /// The osu! layer this node writes to.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// A `Node3d.timeRange` request.
/// </summary>
public sealed class Node3dTimeRangeOptions
{
    /// <summary>
    /// The node to inspect.
    /// </summary>
    public Node3dInput Node { get; set; }
}

/// <summary>
/// A request to sample a 2D node.
/// </summary>
public sealed class Object2dStateOptions
{
    /// <summary>
    /// The node to sample.
    /// </summary>
    public Node2dInput Node { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }
}

/// <summary>
/// A request to sample a 3D node.
/// </summary>
public sealed class Object3dStateOptions
{
    /// <summary>
    /// The node to sample.
    /// </summary>
    public Node3dInput Node { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }
}

/// <summary>
/// An `.osu` optimization request.
/// </summary>
public sealed class OptimizeOsuOptions
{
    /// <summary>
    /// The `.osu` beatmap text.
    /// </summary>
    public string Text { get; set; }
}

/// <summary>
/// An `.osb` optimization request.
/// </summary>
public sealed class OptimizeOptions
{
    /// <summary>
    /// The optimization options.
    /// </summary>
    public OptimizeOptionsInput Options { get; set; }

    /// <summary>
    /// The `.osb` storyboard text.
    /// </summary>
    public string Text { get; set; }
}

/// <summary>
/// A live-model optimization/export request.
/// </summary>
public sealed class OptimizeStoryboardOptions
{
    /// <summary>
    /// The optimization options.
    /// </summary>
    public OptimizeOptionsInput Options { get; set; }

    /// <summary>
    /// The storyboard model (`Generator.storyboard` shape).
    /// </summary>
    public Storyboard Storyboard { get; set; }
}

/// <summary>
/// An `Orientation.resolve` request.
/// </summary>
public sealed class OrientationResolveOptions
{
    /// <summary>
    /// The projected sprite context.
    /// </summary>
    public ProjectionContextInput Context { get; set; }

    /// <summary>
    /// The orientation algorithm.
    /// </summary>
    public SpriteOrientationInput Orientation { get; set; }
}

/// <summary>
/// An `.osz` export request.
/// </summary>
public sealed class OszExportOptions
{
    /// <summary>
    /// The files to pack (they are stored under their base names).
    /// </summary>
    public List<string> Files { get; set; }

    /// <summary>
    /// The output `.osz` path.
    /// </summary>
    public string Output { get; set; }
}

/// <summary>
/// An `.osz` import request.
/// </summary>
public sealed class OszImportOptions
{
    /// <summary>
    /// The directory to extract into.
    /// </summary>
    public string OutputDir { get; set; }

    /// <summary>
    /// The `.osz` path.
    /// </summary>
    public string Path { get; set; }
}

/// <summary>
/// A binary STL/GLB parsing request.
/// </summary>
public sealed class ParseBytesOptions
{
    /// <summary>
    /// The file bytes.
    /// </summary>
    public List<int> Bytes { get; set; }

    /// <summary>
    /// Parsing/material options.
    /// </summary>
    public ObjParseOptionsInput ParseOptions { get; set; }
}

/// <summary>
/// A text-based OBJ parsing request.
/// </summary>
public sealed class ParseObjOptions
{
    /// <summary>
    /// Parsing/material options.
    /// </summary>
    public ObjParseOptionsInput ParseOptions { get; set; }

    /// <summary>
    /// The OBJ text.
    /// </summary>
    public string Text { get; set; }
}

/// <summary>
/// A request carrying a single file path.
/// </summary>
public sealed class PathOptions
{
    /// <summary>
    /// The input file path.
    /// </summary>
    public string Path { get; set; }
}

/// <summary>
/// An integer random request (`min..max` with an exclusive upper bound).
/// </summary>
public sealed class RandomIntOptions
{
    /// <summary>
    /// The exclusive upper bound.
    /// </summary>
    public int Max { get; set; }

    /// <summary>
    /// The inclusive lower bound.
    /// </summary>
    public int Min { get; set; }
}

/// <summary>
/// A deterministic random request.
/// </summary>
public sealed class RandomOptions
{
    /// <summary>
    /// The exclusive upper bound.
    /// </summary>
    public double Max { get; set; }

    /// <summary>
    /// The inclusive lower bound.
    /// </summary>
    public double Min { get; set; }
}

/// <summary>
/// Set the deterministic RNG seed.
/// </summary>
public sealed class RandomSeedOptions
{
    /// <summary>
    /// The new RNG seed.
    /// </summary>
    public int Seed { get; set; }
}

/// <summary>
/// A shape-rendering request: a canvas, a background and a shape list.
/// </summary>
public sealed class RenderShapesOptions
{
    /// <summary>
    /// The background colour (default transparent).
    /// </summary>
    public RgbaColor Background { get; set; }

    /// <summary>
    /// The canvas height in pixels.
    /// </summary>
    public int Height { get; set; }

    /// <summary>
    /// The output file path (its extension selects the format).
    /// </summary>
    public string Output { get; set; }

    /// <summary>
    /// The shapes to draw, in order.
    /// </summary>
    public List<Shape> Shapes { get; set; }

    /// <summary>
    /// Render at `n`x and downsample for anti-aliasing (default `1`).
    /// </summary>
    public int? Supersample { get; set; }

    /// <summary>
    /// The canvas width in pixels.
    /// </summary>
    public int Width { get; set; }
}

/// <summary>
/// Set a sample's excluded flag.
/// </summary>
public sealed class SampleExcludeOptions
{
    /// <summary>
    /// Whether the sample is excluded from output.
    /// </summary>
    public bool Exclude { get; set; }
}

/// <summary>
/// A `Scene2d.addChild` request: append a node to a scene's root.
/// </summary>
public sealed class Scene2dAddChildOptions
{
    /// <summary>
    /// The node to append.
    /// </summary>
    public Node2dInput Child { get; set; }

    /// <summary>
    /// The scene to update.
    /// </summary>
    public Scene2dInput Scene { get; set; }
}

/// <summary>
/// A `Scene2d.createNode` request: an empty group node.
/// </summary>
public sealed class Scene2dCreateNodeOptions
{
    /// <summary>
    /// The osu! layer this node writes to.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// A `Scene2d.createSprite` request: a sprite leaf.
/// </summary>
public sealed class Scene2dCreateSpriteOptions
{
    /// <summary>
    /// Whether the sprite composites additively.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The sprite anchor origin.
    /// </summary>
    public OsbOrigin Origin { get; set; }

    /// <summary>
    /// The texture path (relative to the mapset).
    /// </summary>
    public string TexturePath { get; set; }
}

/// <summary>
/// A `Scene2d.generate` request: a plain 2D scene.
/// </summary>
public sealed class Scene2dGenerateOptions
{
    /// <summary>
    /// The 2D scene.
    /// </summary>
    public Scene2dInput Input { get; set; }
}

/// <summary>
/// A `Scene2d.timeRange` request: read a scene's keyframed span.
/// </summary>
public sealed class Scene2dTimeRangeOptions
{
    /// <summary>
    /// The scene to inspect.
    /// </summary>
    public Scene2dInput Scene { get; set; }
}

/// <summary>
/// A `Scene3d.addChild` request: append a node to a scene's root list.
/// </summary>
public sealed class Scene3dAddChildOptions
{
    /// <summary>
    /// The node to append.
    /// </summary>
    public Node3dInput Child { get; set; }

    /// <summary>
    /// The scene to update.
    /// </summary>
    public Scene3dInput Scene { get; set; }
}

/// <summary>
/// A `Scene3d.createSprite` request: a sprite node.
/// </summary>
public sealed class Scene3dCreateSpriteOptions
{
    /// <summary>
    /// Whether the sprite composites additively.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The sprite anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The sprite texture path.
    /// </summary>
    public string TexturePath { get; set; }
}

/// <summary>
/// A `Scene3d.generate` request: a plain 3D scene.
/// </summary>
public sealed class Scene3dGenerateOptions
{
    /// <summary>
    /// The 3D scene.
    /// </summary>
    public Scene3dInput Input { get; set; }
}

/// <summary>
/// A `Scene3d.timeRange` request: read a scene's keyframed span.
/// </summary>
public sealed class Scene3dTimeRangeOptions
{
    /// <summary>
    /// The scene to inspect.
    /// </summary>
    public Scene3dInput Scene { get; set; }
}

/// <summary>
/// A `Generator.createScene` request: the scene dimension.
/// </summary>
public sealed class SceneCreateOptions
{
    /// <summary>
    /// The dimension of the empty scene.
    /// </summary>
    public SceneKind Kind { get; set; }
}

/// <summary>
/// A `Generator.generateScene` request: the scene to bake.
/// </summary>
public sealed class SceneGenerateOptions
{
    /// <summary>
    /// The 2D or 3D scene.
    /// </summary>
    public SceneInput Scene { get; set; }
}

/// <summary>
/// Record a depth index on a segment.
/// </summary>
public sealed class SegmentAddIndexOptions
{
    /// <summary>
    /// The index to record.
    /// </summary>
    public double Index { get; set; }
}

/// <summary>
/// Move a segment to another osu! layer (`ChangePosition`).
/// </summary>
public sealed class SegmentChangePositionOptions
{
    /// <summary>
    /// The destination osu! layer.
    /// </summary>
    public OsbLayer OsbLayer { get; set; }
}

/// <summary>
/// Set a segment's reverse-depth flag.
/// </summary>
public sealed class SegmentReverseDepthOptions
{
    /// <summary>
    /// Whether children are emitted in reverse order.
    /// </summary>
    public bool Value { get; set; }
}

/// <summary>
/// A Douglas-Peucker simplification request.
/// </summary>
public sealed class SimplifyOptions
{
    /// <summary>
    /// The polyline to simplify.
    /// </summary>
    public List<Vector2> Points { get; set; }

    /// <summary>
    /// The maximum deviation to allow.
    /// </summary>
    public double Tolerance { get; set; }
}

/// <summary>
/// A `Sprite3d.create` request.
/// </summary>
public sealed class Sprite3dCreateOptions
{
    /// <summary>
    /// Whether the sprite composites additively.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The sprite anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The sprite texture path.
    /// </summary>
    public string TexturePath { get; set; }
}

/// <summary>
/// An instance screen-bounds query.
/// </summary>
public sealed class SpriteBoundsOptions
{
    /// <summary>
    /// A custom storyboard bounds rectangle (defaults to the widescreen area).
    /// </summary>
    public Box2 Bounds { get; set; }

    /// <summary>
    /// An additional origin offset in texture pixels.
    /// </summary>
    public Vector2 OriginOffset { get; set; }

    /// <summary>
    /// The sprite's bitmap size in pixels.
    /// </summary>
    public Vector2 Size { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }
}

/// <summary>
/// Clear commands of one kind on a sprite, optionally within a time range.
/// </summary>
public sealed class SpriteClearCommandsOptions
{
    /// <summary>
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    /// </summary>
    public bool? CleanCut { get; set; }

    /// <summary>
    /// The range start in milliseconds (unbounded when omitted).
    /// </summary>
    public double? FromTime { get; set; }

    /// <summary>
    /// The command kind to clear.
    /// </summary>
    public StoryboardCommandKind Kind { get; set; }

    /// <summary>
    /// The range end in milliseconds (unbounded when omitted).
    /// </summary>
    public double? ToTime { get; set; }
}

/// <summary>
/// Clear all commands on a sprite, optionally within a time range.
/// </summary>
public sealed class SpriteClearOptions
{
    /// <summary>
    /// Split/trim overlapping commands at the cut boundaries (default `true`).
    /// </summary>
    public bool? CleanCut { get; set; }

    /// <summary>
    /// The range start in milliseconds (unbounded when omitted).
    /// </summary>
    public double? FromTime { get; set; }

    /// <summary>
    /// The range end in milliseconds (unbounded when omitted).
    /// </summary>
    public double? ToTime { get; set; }
}

/// <summary>
/// Set a sprite's excluded flag.
/// </summary>
public sealed class SpriteExcludeOptions
{
    /// <summary>
    /// Whether the sprite is excluded from output.
    /// </summary>
    public bool Exclude { get; set; }
}

/// <summary>
/// A `Procedural.generate` request.
/// </summary>
public sealed class SpriteGenerateOptions
{
    /// <summary>
    /// The sprite anchor in local `0..1` space.
    /// </summary>
    public List<double> Anchor { get; set; }

    /// <summary>
    /// The source bitmap size.
    /// </summary>
    public Vector2 BitmapSize { get; set; }

    /// <summary>
    /// The projected sprite context.
    /// </summary>
    public ProjectionContextInput Context { get; set; }

    /// <summary>
    /// The output directory.
    /// </summary>
    public string OutDir { get; set; }

    /// <summary>
    /// The subdivision strategy.
    /// </summary>
    public SpriteProjectionInput Projection { get; set; }

    /// <summary>
    /// The source sprite path.
    /// </summary>
    public string SourcePath { get; set; }
}

/// <summary>
/// Update a sprite's initial state, name or exclusion flag.
/// </summary>
public sealed class SpriteInitialStateOptions
{
    /// <summary>
    /// The new initial additive flag.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The new initial color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The new command split threshold.
    /// </summary>
    public double? CommandSplitThreshold { get; set; }

    /// <summary>
    /// The new excluded flag.
    /// </summary>
    public bool? Exclude { get; set; }

    /// <summary>
    /// The new initial horizontal-flip flag.
    /// </summary>
    public bool? FlipH { get; set; }

    /// <summary>
    /// The new initial vertical-flip flag.
    /// </summary>
    public bool? FlipV { get; set; }

    /// <summary>
    /// The new sprite name.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The new initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

    /// <summary>
    /// The new anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The new initial position.
    /// </summary>
    public Vector2 Position { get; set; }

    /// <summary>
    /// The new initial rotation in radians.
    /// </summary>
    public double? Rotation { get; set; }

    /// <summary>
    /// The new initial scale.
    /// </summary>
    public Vector2 Scale { get; set; }

    /// <summary>
    /// The new texture path.
    /// </summary>
    public string TexturePath { get; set; }
}

/// <summary>
/// Set a sprite's name.
/// </summary>
public sealed class SpriteNameOptions
{
    /// <summary>
    /// The new sprite name.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// A sprite handle pair plus a sample time.
/// </summary>
public sealed class SpriteTimeOptions
{
    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }
}

/// <summary>
/// Start a loop group.
/// </summary>
public sealed class StartLoopGroupOptions
{
    /// <summary>
    /// The number of iterations.
    /// </summary>
    public double Count { get; set; }

    /// <summary>
    /// The loop start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }
}

/// <summary>
/// Start a trigger group.
/// </summary>
public sealed class StartTriggerGroupOptions
{
    /// <summary>
    /// The trigger end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The trigger group index.
    /// </summary>
    public int Group { get; set; }

    /// <summary>
    /// The trigger name (matches a hit object).
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The trigger start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }
}

/// <summary>
/// A storyboard-to-video export request.
/// </summary>
public sealed class StoryboardVideoOptions
{
    /// <summary>
    /// An optional audio track to mux.
    /// </summary>
    public string AudioPath { get; set; }

    /// <summary>
    /// The constant-rate-factor quality (`0`-`51`; lower is better).
    /// </summary>
    public int? Crf { get; set; }

    /// <summary>
    /// The end time in seconds (defaults to the storyboard's duration).
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The frame rate (default `60`).
    /// </summary>
    public double? Fps { get; set; }

    /// <summary>
    /// The output height in pixels.
    /// </summary>
    public int Height { get; set; }

    /// <summary>
    /// The output video path.
    /// </summary>
    public string Output { get; set; }

    /// <summary>
    /// The output pixel format (default `yuv420p`).
    /// </summary>
    public string PixelFormat { get; set; }

    /// <summary>
    /// The storyboard playfield width (default `640`).
    /// </summary>
    public double? ResolutionX { get; set; }

    /// <summary>
    /// The storyboard playfield height (default `480`).
    /// </summary>
    public double? ResolutionY { get; set; }

    /// <summary>
    /// The directory textures are resolved against.
    /// </summary>
    public string ResourceDir { get; set; }

    /// <summary>
    /// The start time in seconds.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// The `.osb` storyboard text.
    /// </summary>
    public string Text { get; set; }

    /// <summary>
    /// The output width in pixels.
    /// </summary>
    public int Width { get; set; }
}

/// <summary>
/// A polyline stroking request.
/// </summary>
public sealed class StrokeOptions
{
    /// <summary>
    /// Whether the centreline is closed (default `false`).
    /// </summary>
    public bool? Closed { get; set; }

    /// <summary>
    /// The centreline points.
    /// </summary>
    public List<Vector2> Points { get; set; }

    /// <summary>
    /// The total stroke width.
    /// </summary>
    public double Width { get; set; }
}

/// <summary>
/// A `Subdivision.sprite` request.
/// </summary>
public sealed class SubdivisionOptions
{
    /// <summary>
    /// The sprite anchor in local `0..1` space.
    /// </summary>
    public List<double> Anchor { get; set; }

    /// <summary>
    /// The source bitmap size.
    /// </summary>
    public Vector2 BitmapSize { get; set; }

    /// <summary>
    /// The projected sprite context.
    /// </summary>
    public ProjectionContextInput Context { get; set; }

    /// <summary>
    /// The subdivision strategy.
    /// </summary>
    public SpriteProjectionInput Projection { get; set; }
}

/// <summary>
/// A text layout/plane request.
/// </summary>
public sealed class TextLayoutOptions
{
    /// <summary>
    /// The glyph atlas.
    /// </summary>
    public GlyphAtlasInput Atlas { get; set; }

    /// <summary>
    /// The layout options.
    /// </summary>
    public TextOptionsInput LayoutOptions { get; set; }

    /// <summary>
    /// The text.
    /// </summary>
    public string Text { get; set; }
}

/// <summary>
/// A request carrying a block of text (an effect script, `.osu` or `.osb`).
/// </summary>
public sealed class TextOptions
{
    /// <summary>
    /// The text payload.
    /// </summary>
    public string Text { get; set; }
}

/// <summary>
/// A time query.
/// </summary>
public sealed class TimeOptions
{
    /// <summary>
    /// The time in milliseconds.
    /// </summary>
    public double Time { get; set; }
}

/// <summary>
/// A stateless `Beatmap.timingTicks` request.
/// </summary>
public sealed class TimingTickOptions
{
    /// <summary>
    /// The beatmap model.
    /// </summary>
    public Beatmap Beatmap { get; set; }

    /// <summary>
    /// The range end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The subdivision count per beat (for example `4` for quarter beats).
    /// </summary>
    public int SnapDivisor { get; set; }

    /// <summary>
    /// The range start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }
}

/// <summary>
/// A runtime `Generator.timingTicks` request against the active beatmap.
/// </summary>
public sealed class TimingTickSpanOptions
{
    /// <summary>
    /// The range end time in milliseconds.
    /// </summary>
    public double EndTime { get; set; }

    /// <summary>
    /// The subdivision count per beat (for example `4` for quarter beats).
    /// </summary>
    public int SnapDivisor { get; set; }

    /// <summary>
    /// The range start time in milliseconds.
    /// </summary>
    public double StartTime { get; set; }
}

/// <summary>
/// A `Triangle2d.create` request.
/// </summary>
public sealed class Triangle2dCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// The triangle anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The triangle texture path.
    /// </summary>
    public string TexturePath { get; set; }
}

/// <summary>
/// A `Triangle3d.create` request.
/// </summary>
public sealed class Triangle3dCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// The triangle anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The triangle texture path.
    /// </summary>
    public string TexturePath { get; set; }
}
