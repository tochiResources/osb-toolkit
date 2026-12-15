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

// A `Beatmap.*` value query.
type BeatmapTimeOptions struct {
	// The beatmap value.
	Beatmap osbtk.Beatmap
	// The query time in milliseconds.
	Time float64
}

// A value request carrying a beatmap.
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
	Camera osbtk.Camera2dInput
	// The sample time in milliseconds.
	Time float64
}

// A `Camera3d.create` request.
type Camera3dCreateOptions struct {
	// The `kind` value.
	Kind *osbtk.Camera3dKind
}

// A `Camera3d.linearizeZ` request.
type Camera3dLinearizeZOptions struct {
	// The sampled camera state.
	Camera osbtk.Camera3dState
	// The normalized device depth.
	Z float64
}

// A `Camera3d.opacityAt` request.
type Camera3dOpacityAtOptions struct {
	// The sampled camera state.
	Camera osbtk.Camera3dState
	// The projected `w` distance.
	Distance float64
}

// A request to sample a 3D camera.
type Camera3dStateOptions struct {
	// The camera to sample.
	Camera osbtk.Camera3dInput
	// The sample time in milliseconds.
	Time float64
}

// A `Camera3d.toScreenSpace` request.
type Camera3dToScreenSpaceOptions struct {
	// The sampled camera state.
	Camera osbtk.Camera3dState
	// The world-space point to project.
	Point osbtk.Vector3
	// The world-view-projection transform.
	Transform osbtk.Matrix4
}

// A `Color.adjustHue` request.
type ColorAdjustHueOptions struct {
	// The input color.
	Color osbtk.Color4
	// The hue rotation in degrees.
	Degrees float64
}

// A `Color.applyChannel` request.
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
	// The `other` value.
	Other *osbtk.Color4
	// The color space.
	Space *string
	// The component value.
	Value *float64
	// The mixing weight.
	Weight *float64
}

// A `Color.apply` request.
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
	// The `other` value.
	Other *osbtk.Color4
	// The color space.
	Space *string
	// The component value.
	Value *float64
	// The mixing weight.
	Weight *float64
}

// A `Color.complement` request.
type ColorComplementOptions struct {
	// The input color.
	Color osbtk.Color4
}

// A `Color.darken` request.
type ColorDarkenOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// A `Color.desaturate` request.
type ColorDesaturateOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// A `Color.fadeIn` request.
type ColorFadeInOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// A `Color.fadeOut` request.
type ColorFadeOutOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// A `Color.fade` request.
type ColorFadeOptions struct {
	// The target alpha.
	Alpha float64
	// The input color.
	Color osbtk.Color4
}

// A `Color.fromSpace` request.
type ColorFromSpaceOptions struct {
	// The color space (default `rgb`).
	Space *string
	// The color components in the source space.
	Value []float64
}

// A `Color.gradientChannel` request.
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
	Stops []osbtk.ColorStopInput
}

// A `Color.gradient` request.
type ColorGradientOptions struct {
	// Whether the gradient repeats.
	Repeat *bool
	// The color space (default `rgb`).
	Space *string
	// The gradient stops.
	Stops []osbtk.ColorStopInput
	// The sample time.
	T float64
}

// A `Color.grayscale` request.
type ColorGrayscaleOptions struct {
	// The input color.
	Color osbtk.Color4
}

// A `Color.invert` request.
type ColorInvertOptions struct {
	// The input color.
	Color osbtk.Color4
}

// A `Color.lighten` request.
type ColorLightenOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// A `Color.mix` request.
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

// A `Color.offsetChannel` request.
type ColorOffsetChannelOptions struct {
	// The color keyframe channel.
	Channel osbtk.Channel2d
	// The per-component delta.
	Delta []float64
	// The color space (default `rgb`).
	Space *string
}

// A `Color.offset` request.
type ColorOffsetOptions struct {
	// The input color.
	Color osbtk.Color4
	// The per-component delta.
	Delta []float64
	// The color space (default `rgb`).
	Space *string
}

// A `Color.opacify` request.
type ColorOpacifyOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// A `Color.randomizeChannel` request.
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

// A `Color.randomize` request.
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

// A `Color.rotateHue` request.
type ColorRotateHueOptions struct {
	// The input color.
	Color osbtk.Color4
	// The hue rotation in degrees.
	Degrees float64
}

// A `Color.saturate` request.
type ColorSaturateOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// A `Color.scaleChannel` request.
type ColorScaleChannelOptions struct {
	// The color keyframe channel.
	Channel osbtk.Channel2d
	// The per-component factor.
	Factor []float64
	// The color space (default `rgb`).
	Space *string
}

// A `Color.scale` request.
type ColorScaleOptions struct {
	// The input color.
	Color osbtk.Color4
	// The per-component factor.
	Factor []float64
	// The color space (default `rgb`).
	Space *string
}

// A `Color.setComponent` request.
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

// A `Color.shade` request.
type ColorShadeOptions struct {
	// The input color.
	Color osbtk.Color4
	// The color space (default `rgb`).
	Space *string
	// The shade weight (default `0.5`).
	Weight *float64
}

// A `Color.tint` request.
type ColorTintOptions struct {
	// The input color.
	Color osbtk.Color4
	// The color space (default `rgb`).
	Space *string
	// The tint weight (default `0.5`).
	Weight *float64
}

// A `Color.toSpace` request.
type ColorToSpaceOptions struct {
	// The input color.
	Color osbtk.Color4
	// The color space (default `rgb`).
	Space *string
}

// A `Color.transparentize` request.
type ColorTransparentizeOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// A `Color.withAlpha` request.
type ColorWithAlphaOptions struct {
	// The target alpha.
	Alpha float64
	// The input color.
	Color osbtk.Color4
}

// A `Command.alignCommands` request.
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

// A `Command.applyBezier` request.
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

// A `Command.applyEasing` request.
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

// A `Command.duplicateCommands` request.
type CommandDuplicateCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The duplication count.
	Count *int32
	// The duplication time offset.
	Offset *float64
}

// A `Command.filterCommands` request.
type CommandFilterCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The range end.
	End *float64
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// The range start.
	Start *float64
}

// A `Command.flattenCommands` request.
type CommandFlattenCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// The flatten mode.
	Mode *string
	// The constant value when `mode` is `value`.
	Value *float64
}

// A `Command.mapCommands` request.
type CommandMapCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The value offset.
	ValueOffset *float64
	// The value scale.
	ValueScale *float64
}

// A `Command.mergeCommands` request.
type CommandMergeCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The merge tolerance.
	Tolerance *float64
}

// A `Command.quantizeCommands` request.
type CommandQuantizeCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The time quantization step.
	TimeStep *float64
	// The value quantization step.
	ValueStep *float64
}

// A `Command.randomizeCommands` request.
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

// A `Command.removeCommands` request.
type CommandRemoveCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The range end.
	End *float64
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// The range start.
	Start *float64
}

// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4`
// depending on `kind`.
type CommandOptions struct {
	// The `cubicBezier` value.
	CubicBezier *osbtk.CubicBezierEasing
	// The easing function.
	Easing osbtk.Easing
	// The end value (scalar, point or color).
	End map[string]interface{}
	// The command end time in milliseconds.
	EndTime float64
	// The `endValue` value.
	EndValue *osbtk.CommandValue
	// The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`,
	// `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`,
	// `flipV`, `additive`).
	Kind string
	// The `parameter` value.
	Parameter *osbtk.ParameterType
	// The start value (scalar, point or color).
	Start map[string]interface{}
	// The command start time in milliseconds.
	StartTime float64
	// The `startValue` value.
	StartValue *osbtk.CommandValue
}

// A `Command.reverseCommands` request.
type CommandReverseCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The range end.
	End float64
	// The range start.
	Start float64
}

// A `Command.scaleCommands` request.
type CommandScaleCommandsOptions struct {
	// The scaling anchor time.
	Anchor *float64
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The scaling factor.
	Factor float64
}

// A `Command.selectCommands` request.
type CommandSelectCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The range end.
	End *float64
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// The range start.
	Start *float64
}

// A `Command.setEasing` request.
type CommandSetEasingOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The easing function.
	Easing osbtk.Easing
}

// A `Command.shiftCommands` request.
type CommandShiftCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The shift delta.
	Delta float64
}

// A `Command.splitCommands` request.
type CommandSplitCommandsOptions struct {
	// The split time.
	At float64
	// The input commands.
	Commands []osbtk.StoryboardCommand
}

// A `ControlPoint.*` value query.
type ControlPointValueOptions struct {
	// The control point value.
	ControlPoint osbtk.ControlPoint
}

// Create an animation sprite.
type CreateAnimationOptions struct {
	// Delay between frames, in milliseconds.
	FrameDelay float64
	// The number of frames.
	Frames int32
	// The target layer name (omitted when `layerHandle` is set).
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
	// The target layer name (omitted when `layerHandle` is set).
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
	// The target layer name (omitted when `layerHandle` is set).
	Layer *string
	// The sprite anchor origin.
	Origin osbtk.OsbOrigin
	// The texture path (relative to the mapset).
	Path string
	// The `position` value.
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

// A `Beatmap.difficultyRange` request.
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

// A `Easing.amplifyBezier` request.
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

// A `Easing.amplifyEasing` request.
type EasingAmplifyEasingOptions struct {
	// The amplification amount.
	Amount float64
	// The easing function.
	Easing osbtk.Easing
	// The normalized time.
	T float64
}

// A `Easing.bezierValue` request.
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

// A `Easing.blendEasing` request.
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

// A `Easing.composeEasing` request.
type EasingComposeEasingOptions struct {
	// The inner easing.
	Inner osbtk.Easing
	// The outer easing.
	Outer osbtk.Easing
	// The normalized time.
	T float64
}

// A `Easing.mirrorEasing` request.
type EasingMirrorEasingOptions struct {
	// The easing function.
	Easing osbtk.Easing
	// The normalized time.
	T float64
}

// A `Easing.pingPongEasing` request.
type EasingPingPongEasingOptions struct {
	// The easing function.
	Easing osbtk.Easing
	// The normalized time.
	T float64
}

// A `Easing.remapEasing` request.
type EasingRemapEasingOptions struct {
	// The piecewise remap segments.
	Segments []osbtk.EasingSegmentInput
	// The normalized time.
	T float64
}

// A `Easing.repeatEasing` request.
type EasingRepeatEasingOptions struct {
	// The repeat count (default `2`).
	Count *int32
	// The easing function.
	Easing osbtk.Easing
	// The normalized time.
	T float64
}

// A `Easing.reverseEasing` request.
type EasingReverseEasingOptions struct {
	// The easing function.
	Easing osbtk.Easing
	// The normalized time.
	T float64
}

// A `Easing.sampleBezier` request.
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

// A `Easing.sampleEasing` request.
type EasingSampleEasingOptions struct {
	// The sample count (default `8`).
	Count *int32
	// The easing function.
	Easing osbtk.Easing
}

// A `Easing.staggerEasing` request.
type EasingStaggerEasingOptions struct {
	// The stagger index.
	Index int32
	// The stagger step.
	Step float64
}

// A `Easing.stretchEasing` request.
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
	// The `cubicBezier` value.
	CubicBezier *osbtk.CubicBezierEasing
	// The `easing` value.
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
	// The `exportSettings` value.
	ExportSettings *osbtk.ExportSettingsInput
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
	// The `exportSettings` value.
	ExportSettings *osbtk.ExportSettingsInput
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
	// The `easing` value.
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

// A `Generator.createCamera` request.
type GeneratorCameraCreateOptions struct {
	// The scene dimension.
	Dimension osbtk.SceneKind
	// The `kind` value.
	Kind *osbtk.Camera3dKind
}

// Configure generator context paths and metadata.
type GeneratorContextOptions struct {
	// The script base identifier.
	BaseName *string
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
}

// A `Generator.createGroup` request.
type GeneratorGroupOptions struct {
	// The parent layer or group handle.
	Parent osbtk.LayerHandle
}

// A `Generator.createNode` request.
type GeneratorNodeCreateOptions struct {
	// The scene dimension.
	Dimension osbtk.SceneKind
	// The `layer` value.
	Layer *osbtk.OsbLayer
	// A label for debugging.
	Name *string
}

// A `Generator.createSprite` request.
type GeneratorSpriteCreateOptions struct {
	// Whether the sprite composites additively.
	Additive *bool
	// The scene dimension.
	Dimension osbtk.SceneKind
	// The `origin` value.
	Origin *osbtk.OsbOrigin
	// The 3D anchor origin id (used for `scene3d`).
	Origin3d *int32
	// The sprite texture path.
	TexturePath string
}

// An FFT request against the runtime's loaded audio.
type GetFftOptions struct {
	// A normalization cut-off fraction in `0..=1`.
	Cutoff *float64
	// The `easing` value.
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
	// The `bounds` value.
	Bounds *osbtk.Box2
	// The `originOffset` value.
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
	// The `cubicBezier` value.
	CubicBezier *osbtk.CubicBezierEasing
	// The easing function.
	Easing osbtk.Easing
	// The end value (scalar, point or color).
	End map[string]interface{}
	// The command end time in milliseconds.
	EndTime float64
	// The `endValue` value.
	EndValue *osbtk.CommandValue
	// The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`,
	// `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`,
	// `flipV`, `additive`).
	Kind string
	// The `parameter` value.
	Parameter *osbtk.ParameterType
	// The start value (scalar, point or color).
	Start map[string]interface{}
	// The command start time in milliseconds.
	StartTime float64
	// The `startValue` value.
	StartValue *osbtk.CommandValue
}

// Update a group's initial transform state.
type GroupInitialStateOptions struct {
	// The new initial additive flag.
	Additive *bool
	// The `anchor` value.
	Anchor *osbtk.Vector2
	// The `color` value.
	Color *osbtk.Color4
	// The new initial horizontal-flip flag.
	FlipH *bool
	// The new initial vertical-flip flag.
	FlipV *bool
	// The new initial opacity in `0..=1`.
	Opacity *float64
	// The `position` value.
	Position *osbtk.Vector2
	// The new initial rotation in radians.
	Rotation *float64
	// The `scale` value.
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

// A `Keyframe.alignKeyframes` request.
type KeyframeAlignKeyframesOptions struct {
	// The alignment beat duration.
	Beat *float64
	// The `channel` value.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// The alignment offset.
	Offset *float64
	// The alignment subdivision.
	Subdivision *int32
}

// A `Keyframe.easeKeyframes` request.
type KeyframeEaseKeyframesOptions struct {
	// The `channel` value.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The easing function.
	Easing osbtk.Easing
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// The sample count.
	Samples *int32
}

// A `Keyframe.flatten` request.
type KeyframeFlattenOptions struct {
	// The channel axis.
	Axis *string
	// The `channel` value.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// The flatten mode.
	Mode *string
	// The constant value when `mode` is `value`.
	Value *float64
}

// A `Keyframe.loopKeyframes` request.
type KeyframeLoopKeyframesOptions struct {
	// The `channel` value.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The repeat count.
	Count *int32
	// The range end time.
	End *float64
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// Whether repeats ping-pong.
	PingPong *bool
	// The range start time.
	Start *float64
}

// A `Keyframe.mergeKeyframes` request.
type KeyframeMergeKeyframesOptions struct {
	// The merge amount.
	Amount *float64
	// The `channel` value.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// The second keyframe channel.
	Other osbtk.Channel2d
}

// A `Keyframe.mirror` request.
type KeyframeMirrorOptions struct {
	// The channel axis.
	Axis *string
	// The `channel` value.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// The mirror pivot value.
	Pivot *float64
}

// A `Keyframe.offsetKeyframes` request.
type KeyframeOffsetKeyframesOptions struct {
	// The `channel` value.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The offset delta.
	Delta *float64
	// The `deltaChannel` value.
	DeltaChannel *osbtk.Channel2d
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
}

// A `Keyframe.pulse` request.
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

// A `Keyframe.randomize` request.
type KeyframeRandomizeOptions struct {
	// The channel axis.
	Axis *string
	// The `channel` value.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The `kind` value.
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

// A `Keyframe.repeatKeyframes` request.
type KeyframeRepeatKeyframesOptions struct {
	// The `channel` value.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The repeat count.
	Count *int32
	// The range end time.
	End *float64
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// Whether repeats ping-pong.
	PingPong *bool
	// The range start time.
	Start *float64
}

// A `Keyframe.resampleKeyframes` request.
type KeyframeResampleKeyframesOptions struct {
	// The `channel` value.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The sample count.
	Count *int32
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// The sample step.
	Step *float64
}

// A `Keyframe.reverseKeyframes` request.
type KeyframeReverseKeyframesOptions struct {
	// The `channel` value.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The range end time.
	End *float64
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// The range start time.
	Start *float64
}

// A `Keyframe.scaleKeyframes` request.
type KeyframeScaleKeyframesOptions struct {
	// The `channel` value.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The scaling factor.
	Factor float64
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
}

// A `Keyframe.scatter` request.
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

// A `Keyframe.simplifyKeyframes` request.
type KeyframeSimplifyKeyframesOptions struct {
	// The `channel` value.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The decimal precision.
	Decimals *int32
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// The simplification tolerance.
	Tolerance *float64
}

// A `Keyframe.smoothKeyframes` request.
type KeyframeSmoothKeyframesOptions struct {
	// The `channel` value.
	Channel *osbtk.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osbtk.StoryboardCommand
	// The `kind` value.
	Kind *osbtk.StoryboardCommandKind
	// The smoothing window size.
	Window *int32
}

// A `Keyframe.stagger` request.
type KeyframeStaggerOptions struct {
	// The stagger index.
	Index int32
	// The stagger step.
	Step float64
}

// Create or resolve a layer by name.
type LayerHandleOptions struct {
	// The layer name.
	Name string
	// The `osbLayer` value.
	OsbLayer *osbtk.OsbLayer
}

// A `Line2d.create` request.
type Line2dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The `origin` value.
	Origin *osbtk.OsbOrigin
	// The line texture path.
	TexturePath string
}

// A `Line3d.create` request.
type Line3dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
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

// A `Loop.detect` request.
type LoopDetectOptions struct {
	// Maximum candidate period.
	MaxPeriod float64
	// Minimum candidate period.
	MinPeriod float64
	// The sampled signal.
	Samples []osbtk.LoopSampleInput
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

// A `Mesh2d.create` request.
type Mesh2dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// A label for debugging.
	Name *string
	// The `origin` value.
	Origin *osbtk.OsbOrigin
	// The default texture path.
	TexturePath *string
}

// A `Mesh3d.create` request.
type Mesh3dCreateOptions struct {
	// A label for debugging.
	Name *string
}

// A `Node2d.addChild` request.
type Node2dAddChildOptions struct {
	// The child to append.
	Child osbtk.Node2dInput
	// The node to update.
	Node osbtk.Node2dInput
}

// A `Node2d.create` request.
type Node2dCreateOptions struct {
	// The `layer` value.
	Layer *osbtk.OsbLayer
	// A label for debugging.
	Name *string
}

// A `Node2d.timeRange` request.
type Node2dTimeRangeOptions struct {
	// The node to inspect.
	Node osbtk.Node2dInput
}

// A `Node3d.addChild` request.
type Node3dAddChildOptions struct {
	// The child to append.
	Child osbtk.Node3dInput
	// The node to update.
	Node osbtk.Node3dInput
}

// A `Node3d.create` request: an empty group node.
type Node3dCreateOptions struct {
	// The `layer` value.
	Layer *osbtk.OsbLayer
	// A label for debugging.
	Name *string
}

// A `Node3d.timeRange` request.
type Node3dTimeRangeOptions struct {
	// The node to inspect.
	Node osbtk.Node3dInput
}

// A request to sample a 2D node.
type Object2dStateOptions struct {
	// The node to sample.
	Node osbtk.Node2dInput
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
	Node osbtk.Node3dInput
	// The sample time in milliseconds.
	Time float64
}

// An `.osu` optimization request.
type OptimizeOsuOptions struct {
	// The `.osu` beatmap text.
	Text string
}

// An `.osb` optimization request.
type OptimizeOptions struct {
	// The `exportSettings` value.
	ExportSettings *osbtk.ExportSettingsInput
	// The optimization options.
	Options osbtk.OptimizeOptionsInput
	// The `.osb` storyboard text.
	Text string
}

// A live-model optimization/export request.
type OptimizeStoryboardOptions struct {
	// The `exportSettings` value.
	ExportSettings *osbtk.ExportSettingsInput
	// The optimization options.
	Options osbtk.OptimizeOptionsInput
	// The storyboard model (`Generator.storyboard` shape).
	Storyboard osbtk.Storyboard
}

// An `Orientation.resolve` request.
type OrientationResolveOptions struct {
	// The projected sprite context.
	Context osbtk.ProjectionContextInput
	// The orientation algorithm.
	Orientation osbtk.SpriteOrientationInput
}

// An `Origin.getOriginVector` request.
type OriginGetOriginVectorOptions struct {
	// The image height.
	Height float64
	// The anchor origin.
	Origin osbtk.OsbOrigin
	// The image width.
	Width float64
}

// An `Origin.inScreenBounds` request.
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

// An `Origin.resolveAnchor3d` request.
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

// An `Origin.resolveAnchor` request.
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
	ParseOptions *osbtk.ObjParseOptionsInput
}

// A text-based OBJ parsing request.
type ParseObjOptions struct {
	// Parsing/material options.
	ParseOptions *osbtk.ObjParseOptionsInput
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
	// The `background` value.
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
	// The `exportSettings` value.
	ExportSettings *osbtk.ExportSettingsInput
}

// A `Scene2d.addChild` request: append a node to a scene's root.
type Scene2dAddChildOptions struct {
	// The node to append.
	Child osbtk.Node2dInput
	// The scene to update.
	Scene osbtk.Scene2dInput
}

// A `Scene2d.createNode` request: an empty group node.
type Scene2dCreateNodeOptions struct {
	// The `layer` value.
	Layer *osbtk.OsbLayer
	// A label for debugging.
	Name *string
}

// A `Scene2d.createSprite` request: a sprite leaf.
type Scene2dCreateSpriteOptions struct {
	// Whether the sprite composites additively.
	Additive *bool
	// The sprite anchor origin.
	Origin osbtk.OsbOrigin
	// The texture path (relative to the mapset).
	TexturePath string
}

// A `Scene2d.generate` request: a plain 2D scene.
type Scene2dGenerateOptions struct {
	// The 2D scene.
	Input osbtk.Scene2dInput
}

// A `Scene2d.timeRange` request: read a scene's keyframed span.
type Scene2dTimeRangeOptions struct {
	// The scene to inspect.
	Scene osbtk.Scene2dInput
}

// A `Scene3d.addChild` request: append a node to a scene's root list.
type Scene3dAddChildOptions struct {
	// The node to append.
	Child osbtk.Node3dInput
	// The scene to update.
	Scene osbtk.Scene3dInput
}

// A `Scene3d.createSprite` request: a sprite node.
type Scene3dCreateSpriteOptions struct {
	// Whether the sprite composites additively.
	Additive *bool
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The sprite texture path.
	TexturePath string
}

// A `Scene3d.generate` request: a plain 3D scene.
type Scene3dGenerateOptions struct {
	// The 3D scene.
	Input osbtk.Scene3dInput
}

// A `Scene3d.timeRange` request: read a scene's keyframed span.
type Scene3dTimeRangeOptions struct {
	// The scene to inspect.
	Scene osbtk.Scene3dInput
}

// A `Generator.createScene` request: the scene dimension.
type SceneCreateOptions struct {
	// The dimension of the empty scene.
	Kind osbtk.SceneKind
}

// A `Generator.generateScene` request: the scene to bake.
type SceneGenerateOptions struct {
	// The 2D or 3D scene.
	Scene osbtk.SceneInput
}

// A Douglas-Peucker simplification request.
type SimplifyOptions struct {
	// The polyline to simplify.
	Points []osbtk.Vector2
	// The maximum deviation to allow.
	Tolerance float64
}

// A `Sprite3d.create` request.
type Sprite3dCreateOptions struct {
	// Whether the sprite composites additively.
	Additive *bool
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The sprite texture path.
	TexturePath string
}

// An instance screen-bounds query.
type SpriteBoundsOptions struct {
	// The `bounds` value.
	Bounds *osbtk.Box2
	// The `originOffset` value.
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

// A `Procedural.generate` request.
type SpriteGenerateOptions struct {
	// The sprite anchor in local `0..1` space.
	Anchor []float64
	// The source bitmap size.
	BitmapSize osbtk.Vector2
	// The projected sprite context.
	Context osbtk.ProjectionContextInput
	// The output directory.
	OutDir string
	// The subdivision strategy.
	Projection osbtk.SpriteProjectionInput
	// The source sprite path.
	SourcePath string
}

// Update a sprite's initial state, name or exclusion flag.
type SpriteInitialStateOptions struct {
	// The new initial additive flag.
	Additive *bool
	// The `color` value.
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
	// The `origin` value.
	Origin *osbtk.OsbOrigin
	// The `position` value.
	Position *osbtk.Vector2
	// The new initial rotation in radians.
	Rotation *float64
	// The `scale` value.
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
	// The `exportSettings` value.
	ExportSettings *osbtk.ExportSettingsInput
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

// A `Subdivision.sprite` request.
type SubdivisionOptions struct {
	// The sprite anchor in local `0..1` space.
	Anchor []float64
	// The source bitmap size.
	BitmapSize osbtk.Vector2
	// The projected sprite context.
	Context osbtk.ProjectionContextInput
	// The subdivision strategy.
	Projection osbtk.SpriteProjectionInput
}

// A text layout/plane request.
type TextLayoutOptions struct {
	// The glyph atlas.
	Atlas osbtk.GlyphAtlasInput
	// The layout options.
	LayoutOptions *osbtk.TextOptionsInput
	// The text.
	Text string
}

// A request carrying a block of text (an effect script, `.osu` or `.osb`).
type TextOptions struct {
	// The text payload.
	Text string
}

// A time query.
type TimeOptions struct {
	// The time in milliseconds.
	Time float64
}

// A `Timeline.add` request.
type TimelineAddOptions struct {
	// The channel to add as a clip.
	Channel osbtk.Channel2d
	// The clip start time.
	Start *float64
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A `Timeline.allClips` request.
type TimelineAllClipsOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A `Timeline.childCount` request.
type TimelineChildCountOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A `Timeline.clipCount` request.
type TimelineClipCountOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A `Timeline.duration` request.
type TimelineDurationOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A `Timeline.flush` request.
type TimelineFlushOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A `Timeline.group` request.
type TimelineGroupOptions struct {
	// The `child` value.
	Child *osbtk.TimelineTree
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A `Timeline.merge` request.
type TimelineMergeOptions struct {
	// The other timeline.
	Other osbtk.TimelineTree
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A `Timeline.repeat` request.
type TimelineRepeatOptions struct {
	// The repeat count.
	Count *int32
	// Whether alternating copies ping-pong.
	PingPong *bool
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A `Timeline.reverse` request.
type TimelineReverseOptions struct {
	// The range end.
	End *float64
	// The range start.
	Start *float64
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A `Timeline.scale` request.
type TimelineScaleOptions struct {
	// The scaling anchor time.
	Anchor *float64
	// The scaling factor.
	Factor float64
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A `Timeline.shift` request.
type TimelineShiftOptions struct {
	// The shift delta.
	Delta float64
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A `Timeline.slice` request.
type TimelineSliceOptions struct {
	// The slice end.
	End *float64
	// The slice start.
	Start float64
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A `Timeline.stagger` request.
type TimelineStaggerOptions struct {
	// The stagger step.
	Step float64
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// A `Timeline.timeRange` request.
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

// A `Triangle2d.create` request.
type Triangle2dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The `origin` value.
	Origin *osbtk.OsbOrigin
	// The triangle texture path.
	TexturePath string
}

// A `Triangle3d.create` request.
type Triangle3dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The triangle anchor origin id (`0..8`).
	Origin *int32
	// The triangle texture path.
	TexturePath string
}
