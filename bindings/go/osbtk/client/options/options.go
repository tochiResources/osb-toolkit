package options

import (
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// An easing evaluation request.
type ApplyEasingOptions struct {
	// The easing function.
	Easing osbtk.Easing
	// The normalized time in `0.0..=1.0`.
	T float64
}

// A circular-arc sampling request.
type ArcOptions struct {
	// The arc centre.
	Center osbtk.Vector2
	// The number of points (default `64`).
	Count *int32
	// The radius.
	Radius float64
	// The start angle in degrees.
	StartAngle float64
	// The sweep angle in degrees.
	SweepAngle float64
}

// A sprite-atlas packing request.
type AtlasOptions struct {
	// The maximum atlas width in pixels.
	MaxWidth int32
	// The atlas output path.
	Output string
	// The padding between frames in pixels (default `0`).
	Padding *int32
	// The frame image paths.
	Paths []string
}

// A request naming a beatmap difficulty.
type BeatmapNameOptions struct {
	// The beatmap difficulty name (`version`).
	Name string
}

// A timing query against a beatmap model.
type BeatmapTimeOptions struct {
	// The beatmap model whose timing is queried.
	Beatmap osbtk.Beatmap
	// The query time in milliseconds.
	Time float64
}

// A request that carries a beatmap model for property inspection.
type BeatmapValueOptions struct {
	// The beatmap model.
	Beatmap osbtk.Beatmap
}

// A polygon boolean request.
type BooleanOptions struct {
	// The clip polygon.
	Clip []osbtk.Vector2
	// The operation to apply.
	Operation osbtk.BooleanOperation
	// The subject polygon.
	Subject []osbtk.Vector2
}

// A request to sample a 2D camera.
type Camera2dStateOptions struct {
	// The camera to sample.
	Camera osbtk.Camera2d
	// The sample time in milliseconds.
	Time float64
}

// Create an empty 3D camera value of the requested kind.
type Camera3dCreateOptions struct {
	// The camera projection (default perspective).
	Kind *osbtk.Camera3dKind
}

// Linearize a normalized device depth value through the camera's clip planes.
type Camera3dLinearizeZOptions struct {
	// The sampled camera state.
	Camera osbtk.Camera3dState
	// The normalized device depth.
	Z float64
}

// Evaluate the camera's near/far distance fade opacity at a depth.
type Camera3dOpacityAtOptions struct {
	// The sampled camera state.
	Camera osbtk.Camera3dState
	// The projected `w` distance.
	Distance float64
}

// A request to sample a 3D camera.
type Camera3dStateOptions struct {
	// The camera to sample.
	Camera osbtk.Camera3d
	// The sample time in milliseconds.
	Time float64
}

// Project a 3D point through the camera into screen-space x, y, depth and w.
type Camera3dToScreenSpaceOptions struct {
	// The sampled camera state.
	Camera osbtk.Camera3dState
	// The world-space point to project.
	Point osbtk.Vector3
	// The world-view-projection transform.
	Transform osbtk.Matrix4
}

// Rotate a color's HSL hue by the given angle in degrees.
type ColorAdjustHueOptions struct {
	// The input color.
	Color osbtk.Color4
	// The hue rotation in degrees.
	Degrees float64
}

// Apply a named color operation to every keyframe in a color channel.
type ColorApplyChannelOptions struct {
	// The target alpha.
	Alpha *float64
	// The operation amount.
	Amount *float64
	// The color keyframe channel.
	Channel osbtk.Channel2d
	// The component index.
	Component *int32
	// The hue rotation in degrees.
	Degrees *float64
	// The named color operation.
	Op string
	// The second color for `mix`.
	Other *osbtk.Color4
	// The color space.
	Space *string
	// The numeric component operand applied to each channel keyframe.
	Value *float64
	// The mixing weight.
	Weight *float64
}

// Apply a named color operation to a single color.
type ColorApplyOptions struct {
	// The target alpha.
	Alpha *float64
	// The operation amount.
	Amount *float64
	// The input color.
	Color osbtk.Color4
	// The component index.
	Component *int32
	// The hue rotation in degrees.
	Degrees *float64
	// The named color operation.
	Op string
	// The second color for `mix`.
	Other *osbtk.Color4
	// The color space.
	Space *string
	// The numeric component operand for the color operation.
	Value *float64
	// The mixing weight.
	Weight *float64
}

// Return the color with its HSL hue rotated by 180 degrees.
type ColorComplementOptions struct {
	// The input color.
	Color osbtk.Color4
}

// Reduce a color's HSL lightness by the given amount.
type ColorDarkenOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// Reduce a color's HSL saturation by the given amount.
type ColorDesaturateOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// Raise a color's alpha channel by the given amount.
type ColorFadeInOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// Lower a color's alpha channel by the given amount.
type ColorFadeOutOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// Set a color's alpha channel to the given alpha value.
type ColorFadeOptions struct {
	// The target alpha.
	Alpha float64
	// The input color.
	Color osbtk.Color4
}

// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
type ColorFromSpaceOptions struct {
	// The color space (default `rgb`).
	Space *string
	// The color components in the source space.
	Value []float64
}

// Build a color keyframe channel by sampling a gradient across a time range.
type ColorGradientChannelOptions struct {
	// The sample count (default `16`).
	Count *int32
	// The range end.
	End *float64
	// Whether the gradient repeats.
	Repeat *bool
	// The color space (default `rgb`).
	Space *string
	// The range start.
	Start *float64
	// The gradient stops.
	Stops []osbtk.ColorStop
}

// Sample a multi-stop gradient at a normalized time in the chosen color space.
type ColorGradientOptions struct {
	// Whether the gradient repeats.
	Repeat *bool
	// The color space (default `rgb`).
	Space *string
	// The gradient stops.
	Stops []osbtk.ColorStop
	// The sample time.
	T float64
}

// Drop HSL saturation to zero while preserving lightness and alpha.
type ColorGrayscaleOptions struct {
	// The input color.
	Color osbtk.Color4
}

// Invert RGB channels while keeping alpha unchanged.
type ColorInvertOptions struct {
	// The input color.
	Color osbtk.Color4
}

// Raise a color's HSL lightness by the given amount.
type ColorLightenOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// Blend two colors using a weighted mix that accounts for alpha.
type ColorMixOptions struct {
	// The input color.
	Color osbtk.Color4
	// The second color.
	Other osbtk.Color4
	// The color space (default `rgb`).
	Space *string
	// The mixing weight (default `0.5`).
	Weight *float64
}

// Offset every keyframe in a color channel by a per-component delta.
type ColorOffsetChannelOptions struct {
	// The color keyframe channel.
	Channel osbtk.Channel2d
	// The per-component delta.
	Delta []float64
	// The color space (default `rgb`).
	Space *string
}

// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
type ColorOffsetOptions struct {
	// The input color.
	Color osbtk.Color4
	// The per-component delta.
	Delta []float64
	// The color space (default `rgb`).
	Space *string
}

// Increase a color's alpha channel by the given amount.
type ColorOpacifyOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// Jitter every keyframe of a color channel within seeded per-component ranges.
type ColorRandomizeChannelOptions struct {
	// The color keyframe channel.
	Channel osbtk.Channel2d
	// The maximum component offset.
	Max []float64
	// The minimum component offset.
	Min []float64
	// The deterministic randomization seed.
	Seed *int64
	// The color space (default `rgb`).
	Space *string
}

// Jitter a color's components within seeded per-component ranges in the chosen space.
type ColorRandomizeOptions struct {
	// The input color.
	Color osbtk.Color4
	// The maximum component offset.
	Max []float64
	// The minimum component offset.
	Min []float64
	// The deterministic randomization seed.
	Seed *int64
	// The color space (default `rgb`).
	Space *string
}

// Rotate a color's HSL hue by the given angle in degrees.
type ColorRotateHueOptions struct {
	// The input color.
	Color osbtk.Color4
	// The hue rotation in degrees.
	Degrees float64
}

// Raise a color's HSL saturation by the given amount.
type ColorSaturateOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// Multiply every keyframe of a color channel by a per-component factor.
type ColorScaleChannelOptions struct {
	// The color keyframe channel.
	Channel osbtk.Channel2d
	// The per-component factor.
	Factor []float64
	// The color space (default `rgb`).
	Space *string
}

// Multiply a color's components by a per-component factor in the chosen color space.
type ColorScaleOptions struct {
	// The input color.
	Color osbtk.Color4
	// The per-component factor.
	Factor []float64
	// The color space (default `rgb`).
	Space *string
}

// Replace one component of a color in the chosen color space.
type ColorSetComponentOptions struct {
	// The input color.
	Color osbtk.Color4
	// The component index.
	Component int32
	// The color space (default `rgb`).
	Space *string
	// The new component value.
	Value float64
}

// Mix a color toward black by the given weight.
type ColorShadeOptions struct {
	// The input color.
	Color osbtk.Color4
	// The color space (default `rgb`).
	Space *string
	// The shade weight (default `0.5`).
	Weight *float64
}

// Mix a color toward white by the given weight.
type ColorTintOptions struct {
	// The input color.
	Color osbtk.Color4
	// The color space (default `rgb`).
	Space *string
	// The tint weight (default `0.5`).
	Weight *float64
}

// Convert a color to an (x, y, z, w) tuple in the chosen color space.
type ColorToSpaceOptions struct {
	// The input color.
	Color osbtk.Color4
	// The color space (default `rgb`).
	Space *string
}

// Decrease a color's alpha channel by the given amount.
type ColorTransparentizeOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// Return a color with its alpha channel set to the given value.
type ColorWithAlphaOptions struct {
	// The target alpha.
	Alpha float64
	// The input color.
	Color osbtk.Color4
}

// Snap command times to a beat grid and quantize scalar values to a step.
type CommandAlignCommandsOptions struct {
	// The beat duration.
	Beat *float64
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The alignment offset.
	Offset *float64
	// The alignment subdivision.
	Subdivision *int32
	// The value quantization step.
	ValueStep *float64
}

// Re-ease command spans using a cubic-bezier control curve.
type CommandApplyBezierOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The command kind.
	Kind osbtk.StoryboardCommandKind
	// The sample count.
	Samples *int32
	// The cubic-bezier x1 control point.
	X1 float64
	// The cubic-bezier x2 control point.
	X2 float64
	// The cubic-bezier y1 control point.
	Y1 float64
	// The cubic-bezier y2 control point.
	Y2 float64
}

// Re-ease command spans using the requested easing function.
type CommandApplyEasingOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The easing function.
	Easing osbtk.Easing
	// The command kind.
	Kind osbtk.StoryboardCommandKind
	// The sample count.
	Samples *int32
}

// Clone a command set several times, shifting each copy by an offset in milliseconds.
type CommandDuplicateCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The duplication count.
	Count *int32
	// The duplication time offset.
	Offset *float64
}

// Keep only commands matching the kind or time range.
type CommandFilterCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The range end.
	End *float64
	// A command kind filter.
	Kind *osbtk.StoryboardCommandKind
	// The range start.
	Start *float64
}

// Collapse commands to a single constant span using the chosen flatten mode.
type CommandFlattenCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// A command kind filter.
	Kind *osbtk.StoryboardCommandKind
	// The flatten mode.
	Mode *string
	// The constant value when `mode` is `value`.
	Value *float64
}

// Map scalar command values through a scale and offset transform.
type CommandMapCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The value offset.
	ValueOffset *float64
	// The value scale.
	ValueScale *float64
}

// Merge adjacent continuous commands of the same kind within a tolerance.
type CommandMergeCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The merge tolerance.
	Tolerance *float64
}

// Round command times and scalar values to the requested steps.
type CommandQuantizeCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The time quantization step.
	TimeStep *float64
	// The value quantization step.
	ValueStep *float64
}

// Add seeded jitter to command endpoint values within a range.
type CommandRandomizeCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The randomization maximum.
	Max *float64
	// The randomization minimum.
	Min *float64
	// The deterministic randomization seed.
	Seed *int64
}

// Remove commands matching the kind or time range.
type CommandRemoveCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The range end.
	End *float64
	// A command kind filter.
	Kind *osbtk.StoryboardCommandKind
	// The range start.
	Start *float64
}

// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4`
// depending on `kind`.
type CommandOptions struct {
	// An optional CSS-style cubic-bezier custom easing.
	CubicBezier *osbtk.CubicBezierEasing
	// The easing function.
	Easing osbtk.Easing
	// The end value (scalar, point or color).
	End map[string]interface{}
	// The command end time in milliseconds.
	EndTime float64
	// A typed end value (preferred over the legacy raw `end` field).
	EndValue *osbtk.CommandValue
	// The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`,
	// `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`,
	// `flipV`, `additive`).
	Kind string
	// The parameter kind for a `parameter` command.
	Parameter *osbtk.ParameterType
	// The start value (scalar, point or color).
	Start map[string]interface{}
	// The command start time in milliseconds.
	StartTime float64
	// A typed start value (preferred over the legacy raw `start` field).
	StartValue *osbtk.CommandValue
}

// Reverse command order and values in time about a span.
type CommandReverseCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The range end.
	End float64
	// The range start.
	Start float64
}

// Scale command times about an anchor by a factor.
type CommandScaleCommandsOptions struct {
	// The scaling anchor time.
	Anchor *float64
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The scaling factor.
	Factor float64
}

// Select commands matching a kind and/or time range without mutating the input.
type CommandSelectCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The range end.
	End *float64
	// A command kind filter.
	Kind *osbtk.StoryboardCommandKind
	// The range start.
	Start *float64
}

// Set the easing function on every command in the set.
type CommandSetEasingOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The easing function.
	Easing osbtk.Easing
}

// Shift every command's start and end time by a delta in milliseconds.
type CommandShiftCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The shift delta.
	Delta float64
}

// Split commands spanning a time into two linear pieces.
type CommandSplitCommandsOptions struct {
	// The split time.
	At float64
	// The input commands.
	Commands []osbtk.StoryboardCommand
}

// A property query against a control point.
type ControlPointValueOptions struct {
	// The control point whose properties are queried.
	ControlPoint osbtk.ControlPoint
}

// Create an animation sprite.
type CreateAnimationOptions struct {
	// Delay between frames, in milliseconds.
	FrameDelay float64
	// The number of frames.
	Frames int32
	// The target layer name.
	Layer *string
	// How the animation loops.
	LoopType osbtk.OsbLoopType
	// The sprite anchor origin.
	Origin osbtk.OsbOrigin
	// The texture path (relative to the mapset).
	Path string
	// The initial position.
	Position osbtk.Vector2
}

// Create a sound sample on a layer.
type CreateSampleOptions struct {
	// The target layer name.
	Layer *string
	// The sample path (relative to the mapset).
	Path string
	// The sample time in milliseconds.
	Time float64
	// The sample volume (`0..=100`).
	Volume *float64
}

// Create a sprite.
type CreateSpriteOptions struct {
	// The target layer name.
	Layer *string
	// The sprite anchor origin.
	Origin osbtk.OsbOrigin
	// The texture path (relative to the mapset).
	Path string
	// The initial position; omitted means the sprite's default.
	Position *osbtk.Vector2
}

// A curve hit-test request.
type CurveDistanceOptions struct {
	// The curve.
	Curve osbtk.CurveSpec
	// The query point.
	Point osbtk.Vector2
}

// A curve offset request.
type CurveOffsetOptions struct {
	// The curve.
	Curve osbtk.CurveSpec
	// The signed offset along the curve's local normal.
	Distance float64
}

// A curve query at a parametric or arc-length position.
type CurvePointOptions struct {
	// Sample by arc length instead of the raw parameter (default `false`).
	ByArcLength *bool
	// The curve.
	Curve osbtk.CurveSpec
	// The position in `0.0..=1.0`.
	T float64
}

// A curve query.
type CurveOptions struct {
	// The curve.
	Curve osbtk.CurveSpec
}

// A curve sampling request.
type CurveSampleOptions struct {
	// Sample by arc length instead of the raw parameter (default `false`).
	ByArcLength *bool
	// The number of points to sample.
	Count int32
	// The curve.
	Curve osbtk.CurveSpec
}

// A diagnostics request for the beatmap model.
type DiagnoseBeatmapOptions struct {
	// The beatmap model.
	Beatmap osbtk.Beatmap
}

// A diagnostics request for the storyboard model.
type DiagnoseStoryboardOptions struct {
	// The storyboard model.
	Storyboard osbtk.Storyboard
}

// Scale a difficulty setting between min, mid and max across difficulty 0..10.
type DifficultyRangeOptions struct {
	// The difficulty setting value in `0..=10`.
	Difficulty float64
	// The output value at difficulty `10`.
	Max float64
	// The output value at difficulty `5`.
	Mid float64
	// The output value at difficulty `0`.
	Min float64
}

// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
type EasingAmplifyBezierOptions struct {
	// The amplification amount (default `2`).
	Amount *float64
	// The normalized time.
	T float64
	// The cubic-bezier x1 control point.
	X1 float64
	// The cubic-bezier x2 control point.
	X2 float64
	// The cubic-bezier y1 control point.
	Y1 float64
	// The cubic-bezier y2 control point.
	Y2 float64
}

// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
type EasingAmplifyEasingOptions struct {
	// The amplification amount.
	Amount float64
	// The easing function.
	Easing osbtk.Easing
	// The normalized time.
	T float64
}

// Evaluate a cubic-bezier easing curve at normalized time t.
type EasingBezierValueOptions struct {
	// The normalized time.
	T float64
	// The cubic-bezier x1 control point.
	X1 float64
	// The cubic-bezier x2 control point.
	X2 float64
	// The cubic-bezier y1 control point.
	Y1 float64
	// The cubic-bezier y2 control point.
	Y2 float64
}

// Blend the outputs of two easing functions by an amount in 0..1.
type EasingBlendEasingOptions struct {
	// The first easing.
	A osbtk.Easing
	// The blend amount (default `0.5`).
	Amount *float64
	// The second easing.
	B osbtk.Easing
	// The normalized time.
	T float64
}

// Compose two easing functions as outer(inner(t)).
type EasingComposeEasingOptions struct {
	// The inner easing.
	Inner osbtk.Easing
	// The outer easing.
	Outer osbtk.Easing
	// The normalized time.
	T float64
}

// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
type EasingMirrorEasingOptions struct {
	// The easing function.
	Easing osbtk.Easing
	// The normalized time.
	T float64
}

// Run an easing forward over the first half and backward over the second.
type EasingPingPongEasingOptions struct {
	// The easing function.
	Easing osbtk.Easing
	// The normalized time.
	T float64
}

// Evaluate a piecewise easing remap defined by segments.
type EasingRemapEasingOptions struct {
	// The piecewise remap segments.
	Segments []osbtk.EasingSegment
	// The normalized time.
	T float64
}

// Tile an easing function a number of times across normalized time.
type EasingRepeatEasingOptions struct {
	// The repeat count (default `2`).
	Count *int32
	// The easing function.
	Easing osbtk.Easing
	// The normalized time.
	T float64
}

// Time-reverse an easing function while keeping the endpoints fixed.
type EasingReverseEasingOptions struct {
	// The easing function.
	Easing osbtk.Easing
	// The normalized time.
	T float64
}

// Sample a cubic-bezier easing curve into a list of values.
type EasingSampleBezierOptions struct {
	// The sample count (default `8`).
	Count *int32
	// The cubic-bezier x1 control point.
	X1 float64
	// The cubic-bezier x2 control point.
	X2 float64
	// The cubic-bezier y1 control point.
	Y1 float64
	// The cubic-bezier y2 control point.
	Y2 float64
}

// Sample a named easing function into a list of evenly spaced values.
type EasingSampleEasingOptions struct {
	// The sample count (default `8`).
	Count *int32
	// The easing function.
	Easing osbtk.Easing
}

// Return the stagger offset for an element index and step.
type EasingStaggerEasingOptions struct {
	// The stagger index.
	Index int32
	// The stagger step.
	Step float64
}

// Evaluate an easing over a subrange by remapping normalized time before applying it.
type EasingStretchEasingOptions struct {
	// The easing function.
	Easing osbtk.Easing
	// The remap range start.
	From float64
	// The normalized time.
	T float64
	// The remap range end.
	To float64
}

// A named-or-custom easing evaluation request.
type EasingValueOptions struct {
	// A CSS-style cubic-bezier easing.
	CubicBezier *osbtk.CubicBezierEasing
	// A named easing (used when `cubicBezier` is absent).
	Easing *osbtk.Easing
	// The normalized time in `0.0..=1.0`.
	T float64
}

// An ellipse sampling request.
type EllipseOptions struct {
	// The ellipse centre.
	Center osbtk.Vector2
	// The number of points (default `64`).
	Count *int32
	// The horizontal radius.
	RadiusX float64
	// The vertical radius.
	RadiusY float64
}

// An image-sequence encoding request (frames -> video).
type EncodeVideoOptions struct {
	// The video codec (default `libx264`).
	Codec *string
	// The constant-rate-factor quality (`0`-`51`; lower is better).
	Crf *int32
	// The frame rate.
	Fps float64
	// The input filename pattern (e.g. `frames/frame_%04d.png`).
	InputPattern string
	// The output video path.
	Output string
	// The output pixel format (default `yuv420p`).
	PixelFormat *string
}

// A direct `.osb` export request from raw text.
type ExportOsbOptions struct {
	// Optional writer/export settings.
	ExportSettings *osbtk.ExportSettings
	// The `.osb` storyboard text to re-export.
	Text string
}

// A request to export a beatmap as `.osu` text.
type ExportOsuOptions struct {
	// The beatmap to serialize.
	Beatmap osbtk.Beatmap
}

// A direct `.osb` export request from a storyboard model.
type ExportStoryboardOptions struct {
	// Optional writer/export settings.
	ExportSettings *osbtk.ExportSettings
	// The storyboard model to export.
	Storyboard osbtk.Storyboard
}

// An audio-extraction request (media -> audio file).
type ExtractAudioOptions struct {
	// The input media path.
	Input string
	// The output audio path (its extension selects the format).
	Output string
}

// A frame-extraction request (video -> image sequence).
type ExtractFramesOptions struct {
	// The maximum number of frames to extract.
	Count *int32
	// The end time in seconds (exclusive).
	End *float64
	// The sampling rate (frames per second); defaults to the source rate.
	Fps *float64
	// Scale frames to this height.
	Height *int32
	// The input media path.
	Input string
	// The directory to write frames into.
	OutputDir string
	// The output pixel format (default `png` for frames).
	PixelFormat *string
	// The start time in seconds.
	Start *float64
	// Scale frames to this width.
	Width *int32
}

// Query the FFT frequency for an audio path or custom override.
type FftFrequencyOptions struct {
	// A positive custom frequency override in hertz.
	CustomFrequency *float64
	// Optional audio path (relative to the mapset root) to inspect.
	Path *string
}

// An FFT request against a `.wav` file.
type FftOptions struct {
	// A normalization cut-off fraction in `0..=1`.
	Cutoff *float64
	// The easing applied across the bins.
	Easing *osbtk.Easing
	// Number of raw FFT floating-point values (default 1024).
	FloatingPointValues *int32
	// A frequency cut-off in hertz.
	FrequencyCutoff *float64
	// Output length multiplier (source default 10 for advanced sampling).
	LengthMultiplier *int32
	// Number of frequency bins.
	Magnitudes *int32
	// Path to the audio file.
	Path string
	// Whether to duplicate each bin into separate channel values.
	SplitChannels *bool
	// Spectrum stretch factor (1.0 by default).
	Stretch *float64
	// Sample time in milliseconds.
	Time *float64
}

// A curve-fitting request: approximate a polyline with cubic Béziers.
type FitOptions struct {
	// The points to fit.
	Points []osbtk.Vector2
	// The maximum allowed deviation.
	Tolerance float64
}

// A generator runtime difficulty assignment request.
type GeneratorAssignDifficultyOptions struct {
	// The `.osu` beatmap difficulty to assign.
	Beatmap osbtk.Beatmap
	// The target mapset name (defaults to the active mapset).
	Mapset *string
	// Whether to activate the difficulty (default `true`).
	Select *bool
	// The target timeline index (defaults to the active timeline).
	Timeline *int32
}

// A generator runtime mapset assignment request.
type GeneratorAssignMapsetOptions struct {
	// The mapset to assign.
	Mapset osbtk.Mapset
	// Whether to activate the mapset (default `true`).
	Select *bool
	// The target timeline index (defaults to the active timeline).
	Timeline *int32
}

// Create a 2D camera value for a generator runtime.
type GeneratorCamera2dCreateOptions struct {
	// An optional camera selection index.
	Index *int64
	// An optional camera name for generator lookups.
	Name *string
}

// Create a 3D camera value for a generator runtime.
type GeneratorCamera3dCreateOptions struct {
	// An optional camera selection index.
	Index *int64
	// The 3D projection kind (default perspective).
	Kind *osbtk.Camera3dKind
	// An optional camera name for generator lookups.
	Name *string
}

// Configure generator context paths and metadata.
type GeneratorContextOptions struct {
	// The script base identifier.
	BaseName *string
	// The filesystem context (`native` or `memory`; default `native`).
	Filesystem *string
	// The storyboard height in pixels (default `480`).
	Height *float64
	// The mapset root directory.
	MapsetPath *string
	// Whether the effect is marked multithreaded.
	Multithreaded *bool
	// The script name.
	Name *string
	// The project root directory.
	ProjectPath *string
	// Optionally reseed the deterministic RNG.
	RandomSeed *int64
	// The storyboard folder name.
	StoryboardFolder *string
	// The storyboard width in pixels (default `640`).
	Width *float64
}

// A generator runtime difficulty selection request.
type GeneratorSelectDifficultyOptions struct {
	// The difficulty name (`.osu` `version`) to activate.
	Difficulty string
	// The mapset name (defaults to the active mapset).
	Mapset *string
	// The target timeline index (defaults to the active timeline).
	Timeline *int32
}

// A generator runtime mapset selection request.
type GeneratorSelectMapsetOptions struct {
	// The mapset name to activate.
	Name string
	// The target timeline index (defaults to the active timeline).
	Timeline *int32
}

// Wire request for `Generator.createTimeline` with its payload fields.
type GeneratorTimelineCreateOptions struct {
	// The timeline's selection index.
	Index *int64
	// An optional label for the timeline.
	Name *string
}

// A generator runtime timeline context info query.
type GeneratorTimelineInfoOptions struct {
	// The time in milliseconds used for the BPM sample (default `0`).
	Time *float64
	// The target timeline index (defaults to the active timeline).
	Timeline *int32
}

// A generator runtime timeline reference/selection request.
type GeneratorTimelineSelectOptions struct {
	// The timeline index to select (by list position when `name` is absent).
	Index *int32
	// The timeline name to select.
	Name *string
}

// An FFT request against the runtime's loaded audio.
type GetFftOptions struct {
	// A normalization cut-off fraction in `0..=1`.
	Cutoff *float64
	// The easing applied across the bins.
	Easing *osbtk.Easing
	// Number of raw FFT floating-point values (default 1024).
	FloatingPointValues *int32
	// A frequency cut-off in hertz (enables advanced spectrum sampling).
	FrequencyCutoff *float64
	// Output length multiplier (source default 10 for advanced sampling).
	LengthMultiplier *int32
	// Number of frequency bins.
	Magnitudes int32
	// Optional audio path (relative to the mapset root) to sample instead of
	// the loaded audio.
	Path *string
	// Whether to duplicate each bin into separate channel values.
	SplitChannels *bool
	// Spectrum stretch factor (1.0 by default).
	Stretch *float64
	// Sample time in milliseconds.
	Time float64
}

// The anchor offset for an origin.
type GetOriginVectorOptions struct {
	// The sprite height.
	Height float64
	// The sprite anchor origin.
	Origin osbtk.OsbOrigin
	// The sprite width.
	Width float64
}

// Record a depth index on a group.
type GroupAddIndexOptions struct {
	// The index to record.
	Index float64
}

// Check whether a group's sampled bounds intersect the screen.
type GroupBoundsOptions struct {
	// A custom storyboard bounds rectangle (defaults to the widescreen area).
	Bounds *osbtk.Box2
	// An additional origin offset in texture pixels.
	OriginOffset *osbtk.Vector2
	// The group bitmap size in pixels.
	Size osbtk.Vector2
	// The sample time in milliseconds.
	Time float64
}

// Move a group to another osu! layer (`ChangePosition`).
type GroupChangePositionOptions struct {
	// The destination osu! layer.
	OsbLayer osbtk.OsbLayer
}

// Clear commands of one kind on a group, optionally within a time range.
type GroupClearCommandsOptions struct {
	// Split/trim overlapping commands at the cut boundaries (default `true`).
	CleanCut *bool
	// The range start in milliseconds (unbounded when omitted).
	FromTime *float64
	// The command kind to clear.
	Kind osbtk.StoryboardCommandKind
	// The range end in milliseconds (unbounded when omitted).
	ToTime *float64
}

// Clear all commands on a group, optionally within a time range.
type GroupClearOptions struct {
	// Split/trim overlapping commands at the cut boundaries (default `true`).
	CleanCut *bool
	// The range start in milliseconds (unbounded when omitted).
	FromTime *float64
	// The range end in milliseconds (unbounded when omitted).
	ToTime *float64
}

// Append a transform command to a group.
type GroupCommandOptions struct {
	// An optional CSS-style cubic-bezier custom easing.
	CubicBezier *osbtk.CubicBezierEasing
	// The easing function.
	Easing osbtk.Easing
	// The end value (scalar, point or color).
	End map[string]interface{}
	// The command end time in milliseconds.
	EndTime float64
	// A typed end value (preferred over the legacy raw `end` field).
	EndValue *osbtk.CommandValue
	// The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`,
	// `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`,
	// `flipV`, `additive`).
	Kind string
	// The parameter kind for a `parameter` command.
	Parameter *osbtk.ParameterType
	// The start value (scalar, point or color).
	Start map[string]interface{}
	// The command start time in milliseconds.
	StartTime float64
	// A typed start value (preferred over the legacy raw `start` field).
	StartValue *osbtk.CommandValue
}

// Update a group's initial transform state.
type GroupInitialStateOptions struct {
	// The new initial additive flag.
	Additive *bool
	// The new initial origin anchor offset.
	Anchor *osbtk.Vector2
	// The new initial color tint.
	Color *osbtk.Color4
	// The new initial horizontal-flip flag.
	FlipH *bool
	// The new initial vertical-flip flag.
	FlipV *bool
	// The new initial opacity in `0..=1`.
	Opacity *float64
	// The new initial position.
	Position *osbtk.Vector2
	// The new initial rotation in radians.
	Rotation *float64
	// The new initial scale.
	Scale *osbtk.Vector2
}

// Set a group's reverse-depth flag.
type GroupReverseDepthOptions struct {
	// Whether children are emitted in reverse order.
	Value bool
}

// Sample a group's transform at a time.
type GroupTimeOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// A motion-graphics helper call: a helper `name` plus its input.
type HelperOptions struct {
	// The helper's input (a keyframe channel, a command list, or its parameters).
	Input interface{}
	// The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
	Name string
}

// An image processing request: read `path`, apply `options`, write `output`.
type ImageProcessOptions struct {
	// The processing options.
	Options osbtk.ImageOptions
	// The output file path (its extension selects the format).
	Output string
	// The input file path.
	Path string
}

// Whether a rotated sprite's bounding box intersects the widescreen
// storyboard area.
type InScreenBoundsOptions struct {
	// The anchor offset (from `GetOriginVector`).
	Origin osbtk.Vector2
	// The sprite centre position.
	Position osbtk.Vector2
	// The rotation in radians.
	Rotation float64
	// The sprite size.
	Size osbtk.Vector2
}

// A request to copy or rename a path.
type IoTransferOptions struct {
	// The source path.
	From string
	// The destination path.
	To string
}

// A request to write raw bytes to a file.
type IoWriteOptions struct {
	// The bytes to write.
	Content []int32
	// The destination file path.
	Path string
}

// A request to write UTF-8 text to a file.
type IoWriteTextOptions struct {
	// The UTF-8 text to write.
	Content string
	// The destination file path.
	Path string
}

// Snap keyframe times to a beat grid with optional offset and subdivision.
type KeyframeAlignKeyframesOptions struct {
	// The alignment beat duration.
	Beat *float64
	// The keyframe channel to transform.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osbtk.StoryboardCommandKind
	// The alignment offset.
	Offset *float64
	// The alignment subdivision.
	Subdivision *int32
}

// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
type KeyframeEaseKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The easing function.
	Easing osbtk.Easing
	// The command kind for command-based transforms.
	Kind *osbtk.StoryboardCommandKind
	// The sample count.
	Samples *int32
}

// Collapse a keyframe channel to a constant value using the chosen mode.
type KeyframeFlattenOptions struct {
	// The channel axis.
	Axis *string
	// The keyframe channel to transform.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osbtk.StoryboardCommandKind
	// The flatten mode.
	Mode *string
	// The constant value when `mode` is `value`.
	Value *float64
}

// Repeat a keyframe channel several times, optionally ping-ponging copies.
type KeyframeLoopKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The repeat count.
	Count *int32
	// The range end time.
	End *float64
	// The command kind for command-based transforms.
	Kind *osbtk.StoryboardCommandKind
	// Whether repeats ping-pong.
	PingPong *bool
	// The range start time.
	Start *float64
}

// Blend a second keyframe channel into the first by the requested amount.
type KeyframeMergeKeyframesOptions struct {
	// The merge amount.
	Amount *float64
	// The keyframe channel to transform.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osbtk.StoryboardCommandKind
	// The second keyframe channel.
	Other osbtk.Channel2d
}

// Reflect keyframe values about a pivot value.
type KeyframeMirrorOptions struct {
	// The channel axis.
	Axis *string
	// The keyframe channel to transform.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osbtk.StoryboardCommandKind
	// The mirror pivot value.
	Pivot *float64
}

// Offset keyframe values by a scalar delta or a delta channel.
type KeyframeOffsetKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The offset delta.
	Delta *float64
	// A delta channel for offsetting.
	DeltaChannel *osbtk.Channel2d
	// The command kind for command-based transforms.
	Kind *osbtk.StoryboardCommandKind
}

// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
type KeyframePulseOptions struct {
	// The pulse amplitude.
	Amplitude *float64
	// The pulse base value.
	Base *float64
	// The pulse duration.
	Duration *float64
	// The pulse frequency.
	Frequency *float64
	// The pulse phase.
	Phase *float64
	// The sample step.
	Step *float64
}

// Add seeded jitter to keyframe values within the requested range and step.
type KeyframeRandomizeOptions struct {
	// The channel axis.
	Axis *string
	// The keyframe channel to transform.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osbtk.StoryboardCommandKind
	// The randomization maximum.
	Max *float64
	// The randomization minimum.
	Min *float64
	// The deterministic randomization seed.
	Seed *int64
	// The sample step.
	Step *float64
}

// Repeat a keyframe channel several times across a time span.
type KeyframeRepeatKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The repeat count.
	Count *int32
	// The range end time.
	End *float64
	// The command kind for command-based transforms.
	Kind *osbtk.StoryboardCommandKind
	// Whether repeats ping-pong.
	PingPong *bool
	// The range start time.
	Start *float64
}

// Resample a keyframe channel to a fixed time step or sample count.
type KeyframeResampleKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The sample count.
	Count *int32
	// The command kind for command-based transforms.
	Kind *osbtk.StoryboardCommandKind
	// The sample step.
	Step *float64
}

// Reverse keyframe timing within a time range while preserving values.
type KeyframeReverseKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The range end time.
	End *float64
	// The command kind for command-based transforms.
	Kind *osbtk.StoryboardCommandKind
	// The range start time.
	Start *float64
}

// Multiply keyframe values by a scaling factor.
type KeyframeScaleKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The scaling factor.
	Factor float64
	// The command kind for command-based transforms.
	Kind *osbtk.StoryboardCommandKind
}

// Generate seeded scattered 3D points around a center with a spread.
type KeyframeScatterOptions struct {
	// The point count.
	Count *int32
	// The maximum corner.
	Max []float64
	// The minimum corner.
	Min []float64
	// The deterministic randomization seed.
	Seed *int64
	// The scatter spread.
	Spread *float64
}

// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
type KeyframeSimplifyKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The decimal precision.
	Decimals *int32
	// The command kind for command-based transforms.
	Kind *osbtk.StoryboardCommandKind
	// The simplification tolerance.
	Tolerance *float64
}

// Smooth keyframe values with a moving-average window.
type KeyframeSmoothKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osbtk.StoryboardCommandKind
	// The smoothing window size.
	Window *int32
}

// Return the stagger offset for an element index and step.
type KeyframeStaggerOptions struct {
	// The stagger index.
	Index int32
	// The stagger step.
	Step float64
}

// Resolve or create a layer by name or index.
type LayerHandleOptions struct {
	// The layer index to look up, optionally constrained by `osbLayer`.
	Index *int32
	// The layer name. When supplied without an index, the layer is created on
	// first use.
	Name *string
	// The standard osu! layer to assign when creating a custom layer, or to
	// constrain an index lookup to layers on that osu! layer. When omitted,
	// standard layer names keep their matching layer and custom names default
	// to `Foreground`.
	OsbLayer *osbtk.OsbLayer
}

// Create a 2D line node referencing a line texture with optional origin and bitmap size.
type Line2dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// An optional line node name for generator lookups.
	Name *string
	// The line anchor origin.
	Origin *osbtk.OsbOrigin
	// The line texture path.
	TexturePath string
}

// Create a 3D line node referencing a line texture with optional origin and bitmap size.
type Line3dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// An optional line node name for generator lookups.
	Name *string
	// The line anchor origin id (`0..8`).
	Origin *int32
	// The line texture path.
	TexturePath string
}

// A `Line3d.createEx` request (extended line with separate start/end thickness).
type Line3dExCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// Cap overlap distance.
	CapOverlap *float64
	// Optional cap texture path.
	CapSprite *string
	// Minimum visible edge height.
	EdgeOverlap *float64
	// Optional edge texture path.
	EdgeSprite *string
	// Whether the end cap is enabled.
	EnableEndCap *bool
	// Whether the start cap is enabled.
	EnableStartCap *bool
	// Initial end thickness multiplier.
	EndThickness *float64
	// Whether caps rotate with the line direction.
	OrientedCaps *bool
	// The line anchor origin id (`0..8`).
	Origin *int32
	// Initial start thickness multiplier.
	StartThickness *float64
	// The body texture path.
	TexturePath string
}

// A line-segment intersection request.
type LineIntersectOptions struct {
	// The first segment's start.
	A1 osbtk.Vector2
	// The first segment's end.
	A2 osbtk.Vector2
	// The second segment's start.
	B1 osbtk.Vector2
	// The second segment's end.
	B2 osbtk.Vector2
}

// Detect a repeating loop period in a channel or sample sequence.
type LoopDetectOptions struct {
	// Maximum candidate period.
	MaxPeriod float64
	// Minimum candidate period.
	MinPeriod float64
	// The sampled signal.
	Samples []osbtk.LoopSample
	// Maximum allowed mismatch.
	Tolerance float64
}

// A stateless math operation: a function name plus its positional arguments.
type MathOptions struct {
	// The positional arguments (numbers, vectors, matrices, quaternions, ...).
	Args []interface{}
	// The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
	Name string
}

// Create a 2D mesh node with optional texture, origin and bitmap size.
type Mesh2dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// A label for debugging.
	Name *string
	// The texture anchor origin.
	Origin *osbtk.OsbOrigin
	// The default texture path.
	TexturePath *string
}

// Create a 3D mesh node with optional name, texture, origin and bitmap size.
type Mesh3dCreateOptions struct {
	// A label for debugging.
	Name *string
}

// Append a child node to a 2D group node and return the updated node.
type Node2dAddChildOptions struct {
	// The child to append.
	Child osbtk.Node2d
	// The node to update.
	Node osbtk.Node2d
}

// Create an empty 2D group node with an optional name and layer.
type Node2dCreateOptions struct {
	// The target layer: an osu! layer assignment or a storyboard layer handle.
	Layer *osbtk.OsbLayer
	// A label for debugging.
	Name *string
}

// Return the 2D node subtree's keyframed time span.
type Node2dTimeRangeOptions struct {
	// The node to inspect.
	Node osbtk.Node2d
}

// Append a child node to a 3D group node and return the updated node.
type Node3dAddChildOptions struct {
	// The child to append.
	Child osbtk.Node3d
	// The node to update.
	Node osbtk.Node3d
}

// A `Node3d.create` request: an empty group node.
type Node3dCreateOptions struct {
	// The target layer: an osu! layer assignment or a storyboard layer handle.
	Layer *osbtk.OsbLayer
	// A label for debugging.
	Name *string
}

// Return the 3D node subtree's keyframed time span.
type Node3dTimeRangeOptions struct {
	// The node to inspect.
	Node osbtk.Node3d
}

// A request to sample a 2D node.
type Object2dStateOptions struct {
	// The node to sample.
	Node osbtk.Node2d
	// The sample time in milliseconds.
	Time float64
}

// An `Object3d.rotationFlip` request: optionally negates a state's rotation.
type Object3dRotationFlipOptions struct {
	// Whether to negate the rotation.
	Flip *bool
	// The state to update.
	State osbtk.Object3dState
}

// A request to sample a 3D node.
type Object3dStateOptions struct {
	// The node to sample.
	Node osbtk.Node3d
	// The sample time in milliseconds.
	Time float64
}

// An `.osu` optimization request.
type OptimizeOsuOptions struct {
	// The `.osu` beatmap text.
	Text string
}

// An `.osb` optimization request.
type OptimizeRequestOptions struct {
	// Optional writer/export settings for the optimized `.osb` text.
	ExportSettings *osbtk.ExportSettings
	// The optimization options.
	Options osbtk.OptimizeOptions
	// The `.osb` storyboard text.
	Text string
}

// A live-model optimization/export request.
type OptimizeStoryboardOptions struct {
	// Optional writer/export settings for the optimized `.osb` text.
	ExportSettings *osbtk.ExportSettings
	// The optimization options.
	Options osbtk.OptimizeOptions
	// The storyboard model (`Generator.storyboard` shape).
	Storyboard osbtk.Storyboard
}

// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
type OrientationResolveOptions struct {
	// The projected sprite context.
	Context osbtk.ProjectionContext
	// The orientation algorithm.
	Orientation osbtk.SpriteOrientation
}

// Return an anchor origin's offset vector for an image size.
type OriginGetOriginVectorOptions struct {
	// The image height.
	Height float64
	// The anchor origin.
	Origin osbtk.OsbOrigin
	// The image width.
	Width float64
}

// Check whether a rotated sprite's bounds intersect the screen.
type OriginInScreenBoundsOptions struct {
	// The resolved origin offset.
	Origin osbtk.Vector2
	// The sprite centre.
	Position osbtk.Vector2
	// The rotation in radians.
	Rotation float64
	// The sprite size.
	Size osbtk.Vector2
}

// Resolve a 3D anchor point relative to an image size and origin.
type OriginResolveAnchor3dOptions struct {
	// The anchor offset in texture pixels.
	Anchor osbtk.Vector3
	// The image height.
	Height float64
	// The anchor origin.
	Origin osbtk.OsbOrigin
	// The image width.
	Width float64
}

// Resolve a 2D anchor point relative to an image size and origin.
type OriginResolveAnchorOptions struct {
	// The anchor offset in texture pixels.
	Anchor osbtk.Vector2
	// The image height.
	Height float64
	// The anchor origin.
	Origin osbtk.OsbOrigin
	// The image width.
	Width float64
}

// An `.osz` export request.
type OszExportOptions struct {
	// The files to pack (they are stored under their base names).
	Files []string
	// The output `.osz` path.
	Output string
}

// An `.osz` import request.
type OszImportOptions struct {
	// The directory to extract into.
	OutputDir string
	// The `.osz` path.
	Path string
}

// A binary STL/GLB parsing request.
type ParseBytesOptions struct {
	// The file bytes.
	Bytes []int32
	// Parsing/material options.
	ParseOptions *osbtk.ObjParseOptions
}

// A text-based OBJ parsing request.
type ParseObjOptions struct {
	// Parsing/material options.
	ParseOptions *osbtk.ObjParseOptions
	// The OBJ text.
	Text string
}

// A request carrying a single file path.
type PathOptions struct {
	// The input file path.
	Path string
}

// An integer random request (`min..max` with an exclusive upper bound).
type RandomIntOptions struct {
	// The exclusive upper bound.
	Max int64
	// The inclusive lower bound.
	Min int64
}

// A deterministic random request.
type RandomOptions struct {
	// The exclusive upper bound.
	Max float64
	// The inclusive lower bound.
	Min float64
}

// Set the deterministic RNG seed.
type RandomSeedOptions struct {
	// The new RNG seed.
	Seed int64
}

// A shape-rendering request: a canvas, a background and a shape list.
type RenderShapesOptions struct {
	// The background colour (default transparent).
	Background *osbtk.RgbaColor
	// The canvas height in pixels.
	Height int32
	// The output file path (its extension selects the format).
	Output string
	// The shapes to draw, in order.
	Shapes []osbtk.Shape
	// Render at `n`x and downsample for anti-aliasing (default `1`).
	Supersample *int32
	// The canvas width in pixels.
	Width int32
}

// Set a sample's excluded flag.
type SampleExcludeOptions struct {
	// Whether the sample is excluded from output.
	Exclude bool
}

// Write one sample to its `.osb` text line with writer settings.
type SampleWriteOsbOptions struct {
	// Optional writer/export settings.
	ExportSettings *osbtk.ExportSettings
}

// Wire request for `Scene2d.activeCamera` with its payload fields.
type Scene2dActiveCameraOptions struct {
	// The scene to inspect.
	Scene osbtk.Scene2d
	// The query time in milliseconds (any time when omitted).
	Time *float64
}

// Wire request for `Scene2d.addCamera` with its payload fields.
type Scene2dAddCameraOptions struct {
	// The camera to add.
	Camera osbtk.Camera2d
	// The scene to update.
	Scene osbtk.Scene2d
}

// A `Scene2d.addChild` request: append a node to a scene's root.
type Scene2dAddChildOptions struct {
	// The node to append.
	Child osbtk.Node2d
	// The scene to update.
	Scene osbtk.Scene2d
}

// Wire request for `Scene2d.addTimeline` with its payload fields.
type Scene2dAddTimelineOptions struct {
	// The scene to update.
	Scene osbtk.Scene2d
	// The timeline to add.
	Timeline osbtk.TimelineContext
}

// A `Scene2d.createNode` request: an empty group node.
type Scene2dCreateNodeOptions struct {
	// The target layer: an osu! layer assignment or a storyboard layer handle.
	Layer *osbtk.OsbLayer
	// A label for debugging.
	Name *string
}

// A `Scene2d.generate` request: a plain 2D scene.
type Scene2dGenerateOptions struct {
	// The 2D scene.
	Input osbtk.Scene2d
}

// A `Scene2d.timeRange` request: read a scene's keyframed span.
type Scene2dTimeRangeOptions struct {
	// The scene to inspect.
	Scene osbtk.Scene2d
}

// Wire request for `Scene3d.activeCamera` with its payload fields.
type Scene3dActiveCameraOptions struct {
	// The scene to inspect.
	Scene osbtk.Scene3d
	// The query time in milliseconds (any time when omitted).
	Time *float64
}

// Wire request for `Scene3d.addCamera` with its payload fields.
type Scene3dAddCameraOptions struct {
	// The camera to add.
	Camera osbtk.Camera3d
	// The scene to update.
	Scene osbtk.Scene3d
}

// A `Scene3d.addChild` request: append a node to a scene's root list.
type Scene3dAddChildOptions struct {
	// The node to append.
	Child osbtk.Node3d
	// The scene to update.
	Scene osbtk.Scene3d
}

// Wire request for `Scene3d.addTimeline` with its payload fields.
type Scene3dAddTimelineOptions struct {
	// The scene to update.
	Scene osbtk.Scene3d
	// The timeline to add.
	Timeline osbtk.TimelineContext
}

// A `Scene3d.generate` request: a plain 3D scene.
type Scene3dGenerateOptions struct {
	// The 3D scene.
	Input osbtk.Scene3d
}

// A `Scene3d.timeRange` request: read a scene's keyframed span.
type Scene3dTimeRangeOptions struct {
	// The scene to inspect.
	Scene osbtk.Scene3d
}

// A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
type SceneCreateOptions struct {
	// An optional scene selection index.
	Index *int64
	// An optional scene name for generator lookups.
	Name *string
}

// A `Generator.generateScene` request: the scene to bake.
type SceneGenerateOptions struct {
	// The 2D or 3D scene.
	Scene osbtk.Scene
}

// A Douglas-Peucker simplification request.
type SimplifyOptions struct {
	// The polyline to simplify.
	Points []osbtk.Vector2
	// The maximum deviation to allow.
	Tolerance float64
}

// Create a 2D sprite node value.
type Sprite2dCreateOptions struct {
	// Whether the sprite composites additively.
	Additive *bool
	// An optional sprite node name for generator lookups.
	Name *string
	// The 2D anchor origin.
	Origin *osbtk.OsbOrigin
	// The sprite texture path.
	TexturePath string
}

// Create a 3D sprite node value.
type Sprite3dCreateOptions struct {
	// Whether the sprite composites additively.
	Additive *bool
	// An optional sprite node name for generator lookups.
	Name *string
	// The 3D anchor origin id (`0..8`).
	Origin *int32
	// The sprite texture path.
	TexturePath string
}

// An instance screen-bounds query.
type SpriteBoundsOptions struct {
	// A custom storyboard bounds rectangle (defaults to the widescreen area).
	Bounds *osbtk.Box2
	// An additional origin offset in texture pixels.
	OriginOffset *osbtk.Vector2
	// The sprite's bitmap size in pixels.
	Size osbtk.Vector2
	// The sample time in milliseconds.
	Time float64
}

// Clear commands of one kind on a sprite, optionally within a time range.
type SpriteClearCommandsOptions struct {
	// Split/trim overlapping commands at the cut boundaries (default `true`).
	CleanCut *bool
	// The range start in milliseconds (unbounded when omitted).
	FromTime *float64
	// The command kind to clear.
	Kind osbtk.StoryboardCommandKind
	// The range end in milliseconds (unbounded when omitted).
	ToTime *float64
}

// Clear all commands on a sprite, optionally within a time range.
type SpriteClearOptions struct {
	// Split/trim overlapping commands at the cut boundaries (default `true`).
	CleanCut *bool
	// The range start in milliseconds (unbounded when omitted).
	FromTime *float64
	// The range end in milliseconds (unbounded when omitted).
	ToTime *float64
}

// Set a sprite's excluded flag.
type SpriteExcludeOptions struct {
	// Whether the sprite is excluded from output.
	Exclude bool
}

// Generate procedural sprite resources and return the manifest of written files.
type SpriteGenerateOptions struct {
	// The sprite anchor in local `0..1` space.
	Anchor []float64
	// The source bitmap size.
	BitmapSize osbtk.Vector2
	// The projected sprite context.
	Context osbtk.ProjectionContext
	// The output directory.
	OutDir string
	// The subdivision strategy.
	Projection osbtk.SpriteProjection
	// The source sprite path.
	SourcePath string
}

// Update a sprite's initial state, name or exclusion flag.
type SpriteInitialStateOptions struct {
	// The new initial additive flag.
	Additive *bool
	// The new initial color.
	Color *osbtk.Color4
	// The new command split threshold.
	CommandSplitThreshold *float64
	// The new excluded flag.
	Exclude *bool
	// The new initial horizontal-flip flag.
	FlipH *bool
	// The new initial vertical-flip flag.
	FlipV *bool
	// The new sprite name.
	Name *string
	// The new initial opacity in `0..=1`.
	Opacity *float64
	// The new anchor origin.
	Origin *osbtk.OsbOrigin
	// The new initial position.
	Position *osbtk.Vector2
	// The new initial rotation in radians.
	Rotation *float64
	// The new initial scale.
	Scale *osbtk.Vector2
	// The new texture path.
	TexturePath *string
}

// Set a sprite's name.
type SpriteNameOptions struct {
	// The new sprite name.
	Name string
}

// A sprite handle pair plus a sample time.
type SpriteTimeOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// Write one sprite to its `.osb` text form with writer settings.
type SpriteWriteOsbOptions struct {
	// Optional writer/export settings.
	ExportSettings *osbtk.ExportSettings
}

// Start a loop group.
type StartLoopGroupOptions struct {
	// The number of iterations.
	Count float64
	// The loop start time in milliseconds.
	StartTime float64
}

// Start a trigger group.
type StartTriggerGroupOptions struct {
	// The trigger end time in milliseconds.
	EndTime float64
	// The trigger group index.
	Group int32
	// The trigger name (matches a hit object).
	Name string
	// The trigger start time in milliseconds.
	StartTime float64
}

// A storyboard-to-video export request.
type StoryboardVideoOptions struct {
	// An optional audio track to mux.
	AudioPath *string
	// The constant-rate-factor quality (`0`-`51`; lower is better).
	Crf *int32
	// The end time in seconds (defaults to the storyboard's duration).
	End *float64
	// The frame rate (default `60`).
	Fps *float64
	// The output height in pixels.
	Height int32
	// The output video path.
	Output string
	// The output pixel format (default `yuv420p`).
	PixelFormat *string
	// The storyboard playfield width (default `640`).
	ResolutionX *float64
	// The storyboard playfield height (default `480`).
	ResolutionY *float64
	// The directory textures are resolved against.
	ResourceDir string
	// The start time in seconds.
	Start *float64
	// The `.osb` storyboard text.
	Text string
	// The output width in pixels.
	Width int32
}

// A polyline stroking request.
type StrokeOptions struct {
	// Whether the centreline is closed (default `false`).
	Closed *bool
	// The centreline points.
	Points []osbtk.Vector2
	// The total stroke width.
	Width float64
}

// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
type SubdivisionOptions struct {
	// The sprite anchor in local `0..1` space.
	Anchor []float64
	// The source bitmap size.
	BitmapSize osbtk.Vector2
	// The projected sprite context.
	Context osbtk.ProjectionContext
	// The subdivision strategy.
	Projection osbtk.SpriteProjection
}

// A text layout/plane request.
type TextLayoutOptions struct {
	// The glyph atlas.
	Atlas osbtk.GlyphAtlas
	// The layout options.
	LayoutOptions *osbtk.TextOptions
	// The text.
	Text string
}

// A request carrying a block of text (an effect script, `.osu` or `.osb`).
type TextRequestOptions struct {
	// The text payload.
	Text string
}

// A time query.
type TimeOptions struct {
	// The time in milliseconds.
	Time float64
}

// Add a keyframe channel clip to a timeline at a start time.
type TimelineAddOptions struct {
	// The channel to add as a clip.
	Channel osbtk.Channel2d
	// The clip start time.
	Start *float64
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// Return every clip in a timeline tree in shared time coordinates.
type TimelineAllClipsOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// Return the number of direct child timelines.
type TimelineChildCountOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// Return the total number of clips across a timeline tree.
type TimelineClipCountOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// Wire request for `TimelineContext.addCamera` with its payload fields.
type TimelineContextAddCameraOptions struct {
	// The camera to add.
	Camera osbtk.SceneCameraValue
	// The timeline to update.
	Timeline osbtk.TimelineContext
}

// Wire request for `TimelineContext.addScene` with its payload fields.
type TimelineContextAddSceneOptions struct {
	// The scene to add.
	Scene osbtk.Scene
	// The timeline to update.
	Timeline osbtk.TimelineContext
}

// Wire request for `TimelineContext.assignDifficulty` with its payload fields.
type TimelineContextAssignDifficultyOptions struct {
	// The `.osu` beatmap to assign as a difficulty.
	Beatmap osbtk.Beatmap
	// The target mapset name (defaults to the active mapset).
	Mapset *string
	// Whether to select the newly assigned difficulty (default `true`).
	Select *bool
	// The timeline to update.
	Timeline osbtk.TimelineContext
}

// Wire request for `TimelineContext.assignMapset` with its payload fields.
type TimelineContextAssignMapsetOptions struct {
	// The mapset to assign (replaces a same-named mapset).
	Mapset osbtk.Mapset
	// Whether to select the newly assigned mapset (default `true`).
	Select *bool
	// The timeline to update.
	Timeline osbtk.TimelineContext
}

// Wire request for `TimelineContext.create` with its payload fields.
type TimelineContextCreateOptions struct {
	// The timeline's end time in milliseconds.
	EndTime *float64
	// The timeline's selection index.
	Index *int64
	// An optional label for the timeline.
	Name *string
	// The timeline's start time in milliseconds.
	StartTime *float64
}

// A timeline inspection request.
type TimelineContextOptions struct {
	// The timeline to inspect.
	Timeline osbtk.TimelineContext
}

// Wire request for `TimelineContext.selectDifficulty` with its payload fields.
type TimelineContextSelectDifficultyOptions struct {
	// The difficulty name (`.osu` `version`) to activate.
	Difficulty string
	// The mapset name (defaults to the active mapset).
	Mapset *string
	// The timeline to update.
	Timeline osbtk.TimelineContext
}

// Wire request for `TimelineContext.selectMapset` with its payload fields.
type TimelineContextSelectMapsetOptions struct {
	// The mapset name to activate.
	Name string
	// The timeline to update.
	Timeline osbtk.TimelineContext
}

// A timeline context info query at a time.
type TimelineContextTimeOptions struct {
	// The time in milliseconds used for the BPM sample (default `0`).
	Time *float64
	// The timeline to inspect.
	Timeline osbtk.TimelineContext
}

// Return a timeline tree's latest clip end time.
type TimelineDurationOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// Flatten a timeline tree and resolve every clip to absolute time.
type TimelineFlushOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// Add a child timeline group and return the updated timeline.
type TimelineGroupOptions struct {
	// The child timeline to group.
	Child *osbtk.TimelineTree
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// Overlay another timeline's clips and children onto a timeline.
type TimelineMergeOptions struct {
	// The other timeline.
	Other osbtk.TimelineTree
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// Tile a timeline several times, optionally ping-ponging alternate copies.
type TimelineRepeatOptions struct {
	// The repeat count.
	Count *int32
	// Whether alternating copies ping-pong.
	PingPong *bool
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// Reverse a timeline in time about a start and end time.
type TimelineReverseOptions struct {
	// The range end.
	End *float64
	// The range start.
	Start *float64
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// Scale a timeline in time about an anchor by a factor.
type TimelineScaleOptions struct {
	// The scaling anchor time.
	Anchor *float64
	// The scaling factor.
	Factor float64
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// Shift a timeline and its children by a delta in milliseconds.
type TimelineShiftOptions struct {
	// The shift delta.
	Delta float64
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// Extract a sub-timeline over a time range and rebase it to zero.
type TimelineSliceOptions struct {
	// The slice end.
	End *float64
	// The slice start.
	Start float64
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// Offset each clip in a timeline by an index times a step.
type TimelineStaggerOptions struct {
	// The stagger step.
	Step float64
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// Return a timeline's occupied start and end time, or null when empty.
type TimelineTimeRangeOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A stateless `Beatmap.timingTicks` request.
type TimingTickOptions struct {
	// The beatmap model.
	Beatmap osbtk.Beatmap
	// The range end time in milliseconds.
	EndTime float64
	// The subdivision count per beat (for example `4` for quarter beats).
	SnapDivisor int32
	// The range start time in milliseconds.
	StartTime float64
}

// A runtime `Generator.timingTicks` request against the active beatmap.
type TimingTickSpanOptions struct {
	// The range end time in milliseconds.
	EndTime float64
	// The subdivision count per beat (for example `4` for quarter beats).
	SnapDivisor int32
	// The range start time in milliseconds.
	StartTime float64
}

// Create a 2D triangle node with optional texture, origin and bitmap size.
type Triangle2dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// An optional triangle node name for generator lookups.
	Name *string
	// The triangle anchor origin.
	Origin *osbtk.OsbOrigin
	// The triangle texture path.
	TexturePath string
}

// Create a 3D triangle node with optional texture, origin and bitmap size.
type Triangle3dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// An optional triangle node name for generator lookups.
	Name *string
	// The triangle anchor origin id (`0..8`).
	Origin *int32
	// The triangle texture path.
	TexturePath string
}

// Wire request for `World.addCamera` with its payload fields.
type WorldAddCameraOptions struct {
	// The camera to add.
	Camera osbtk.SceneCameraValue
	// The world to update.
	World osbtk.World
}

// Wire request for `World.addScene` with its payload fields.
type WorldAddSceneOptions struct {
	// The scene to add.
	Scene osbtk.Scene
	// The world to update.
	World osbtk.World
}

// Wire request for `World.addTimeline` with its payload fields.
type WorldAddTimelineOptions struct {
	// The timeline to add.
	Timeline osbtk.TimelineContext
	// The world to update.
	World osbtk.World
}

// Wire request for `World.create` / `Generator.createWorld` with its payload fields.
type WorldCreateOptions struct {
	// Optionally create an initial empty scene of this dimension in the world.
	Kind *osbtk.DimensionKind
	// An optional label for the world.
	Name *string
	// The world space configuration.
	Space *osbtk.WorldSpace
}

// A world distance query (LOD/DOF).
type WorldDistanceOptions struct {
	// The distance in world units.
	Distance float64
	// The world to inspect.
	World osbtk.World
}

// Wire request for `World.generate` with its payload fields.
type WorldGenerateOptions struct {
	// The bake options.
	Options *osbtk.BakeOptions
	// The world to bake.
	World osbtk.World
}

// A world inspection request.
type WorldOptions struct {
	// The world to inspect.
	World osbtk.World
}

// A world active-selection query at a time.
type WorldTimeOptions struct {
	// The query time in milliseconds (any time when omitted).
	Time *float64
	// The world to inspect.
	World osbtk.World
}

// Global options for a Generator runtime.
type GeneratorOptions struct {
	GeneratorContextOptions
	// The client configuration used to execute generated API requests.
	Configuration *osbtk.Configuration
}

// Global options for a scoped storyboard runtime.
type StoryboardOptions struct {
	GeneratorContextOptions
	// Whether to close the runtime after the callback completes (default true).
	Dispose *bool
}

// DefaultStoryboardOptions returns storyboard options with the default 640x480 resolution.
func DefaultStoryboardOptions() StoryboardOptions {
	width, height := 640.0, 480.0
	return StoryboardOptions{GeneratorContextOptions: GeneratorContextOptions{Width: &width, Height: &height}}
}
