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

// NewApplyEasingOptions creates ApplyEasingOptions with its required fields populated.
func NewApplyEasingOptions(easing osbtk.Easing, t float64) ApplyEasingOptions {
	return ApplyEasingOptions{Easing: easing, T: t}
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

// NewArcOptions creates ArcOptions with its required fields populated.
func NewArcOptions(center osbtk.Vector2, radius float64, startAngle float64, sweepAngle float64) ArcOptions {
	return ArcOptions{Center: center, Radius: radius, StartAngle: startAngle, SweepAngle: sweepAngle}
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

// NewAtlasOptions creates AtlasOptions with its required fields populated.
func NewAtlasOptions(maxWidth int32, output string, paths []string) AtlasOptions {
	return AtlasOptions{MaxWidth: maxWidth, Output: output, Paths: paths}
}

// A request naming a beatmap difficulty.
type BeatmapNameOptions struct {
	// The beatmap difficulty name (`version`).
	Name string
}

// NewBeatmapNameOptions creates BeatmapNameOptions with its required fields populated.
func NewBeatmapNameOptions(name string) BeatmapNameOptions {
	return BeatmapNameOptions{Name: name}
}

// A timing query against a beatmap model.
type BeatmapTimeOptions struct {
	// The beatmap model whose timing is queried.
	Beatmap osbtk.Beatmap
	// The query time in milliseconds.
	Time float64
}

// NewBeatmapTimeOptions creates BeatmapTimeOptions with its required fields populated.
func NewBeatmapTimeOptions(beatmap osbtk.Beatmap, time float64) BeatmapTimeOptions {
	return BeatmapTimeOptions{Beatmap: beatmap, Time: time}
}

// A request that carries a beatmap model for property inspection.
type BeatmapValueOptions struct {
	// The beatmap model.
	Beatmap osbtk.Beatmap
}

// NewBeatmapValueOptions creates BeatmapValueOptions with its required fields populated.
func NewBeatmapValueOptions(beatmap osbtk.Beatmap) BeatmapValueOptions {
	return BeatmapValueOptions{Beatmap: beatmap}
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

// NewBooleanOptions creates BooleanOptions with its required fields populated.
func NewBooleanOptions(clip []osbtk.Vector2, operation osbtk.BooleanOperation, subject []osbtk.Vector2) BooleanOptions {
	return BooleanOptions{Clip: clip, Operation: operation, Subject: subject}
}

// A request to sample a 2D camera.
type Camera2dStateOptions struct {
	// The camera to sample.
	Camera osbtk.Camera2d
	// The sample time in milliseconds.
	Time float64
}

// NewCamera2dStateOptions creates Camera2dStateOptions with its required fields populated.
func NewCamera2dStateOptions(camera osbtk.Camera2d, time float64) Camera2dStateOptions {
	return Camera2dStateOptions{Camera: camera, Time: time}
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

// NewCamera3dLinearizeZOptions creates Camera3dLinearizeZOptions with its required fields populated.
func NewCamera3dLinearizeZOptions(camera osbtk.Camera3dState, z float64) Camera3dLinearizeZOptions {
	return Camera3dLinearizeZOptions{Camera: camera, Z: z}
}

// Evaluate the camera's near/far distance fade opacity at a depth.
type Camera3dOpacityAtOptions struct {
	// The sampled camera state.
	Camera osbtk.Camera3dState
	// The projected `w` distance.
	Distance float64
}

// NewCamera3dOpacityAtOptions creates Camera3dOpacityAtOptions with its required fields populated.
func NewCamera3dOpacityAtOptions(camera osbtk.Camera3dState, distance float64) Camera3dOpacityAtOptions {
	return Camera3dOpacityAtOptions{Camera: camera, Distance: distance}
}

// A request to sample a 3D camera.
type Camera3dStateOptions struct {
	// The camera to sample.
	Camera osbtk.Camera3d
	// The sample time in milliseconds.
	Time float64
}

// NewCamera3dStateOptions creates Camera3dStateOptions with its required fields populated.
func NewCamera3dStateOptions(camera osbtk.Camera3d, time float64) Camera3dStateOptions {
	return Camera3dStateOptions{Camera: camera, Time: time}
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

// NewCamera3dToScreenSpaceOptions creates Camera3dToScreenSpaceOptions with its required fields populated.
func NewCamera3dToScreenSpaceOptions(camera osbtk.Camera3dState, point osbtk.Vector3, transform osbtk.Matrix4) Camera3dToScreenSpaceOptions {
	return Camera3dToScreenSpaceOptions{Camera: camera, Point: point, Transform: transform}
}

// Rotate a color's HSL hue by the given angle in degrees.
type ColorAdjustHueOptions struct {
	// The input color.
	Color osbtk.Color4
	// The hue rotation in degrees.
	Degrees float64
}

// NewColorAdjustHueOptions creates ColorAdjustHueOptions with its required fields populated.
func NewColorAdjustHueOptions(color osbtk.Color4, degrees float64) ColorAdjustHueOptions {
	return ColorAdjustHueOptions{Color: color, Degrees: degrees}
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

// NewColorApplyChannelOptions creates ColorApplyChannelOptions with its required fields populated.
func NewColorApplyChannelOptions(channel osbtk.Channel2d, op string) ColorApplyChannelOptions {
	return ColorApplyChannelOptions{Channel: channel, Op: op}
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

// NewColorApplyOptions creates ColorApplyOptions with its required fields populated.
func NewColorApplyOptions(color osbtk.Color4, op string) ColorApplyOptions {
	return ColorApplyOptions{Color: color, Op: op}
}

// Return the color with its HSL hue rotated by 180 degrees.
type ColorComplementOptions struct {
	// The input color.
	Color osbtk.Color4
}

// NewColorComplementOptions creates ColorComplementOptions with its required fields populated.
func NewColorComplementOptions(color osbtk.Color4) ColorComplementOptions {
	return ColorComplementOptions{Color: color}
}

// Reduce a color's HSL lightness by the given amount.
type ColorDarkenOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// NewColorDarkenOptions creates ColorDarkenOptions with its required fields populated.
func NewColorDarkenOptions(amount float64, color osbtk.Color4) ColorDarkenOptions {
	return ColorDarkenOptions{Amount: amount, Color: color}
}

// Reduce a color's HSL saturation by the given amount.
type ColorDesaturateOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// NewColorDesaturateOptions creates ColorDesaturateOptions with its required fields populated.
func NewColorDesaturateOptions(amount float64, color osbtk.Color4) ColorDesaturateOptions {
	return ColorDesaturateOptions{Amount: amount, Color: color}
}

// Raise a color's alpha channel by the given amount.
type ColorFadeInOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// NewColorFadeInOptions creates ColorFadeInOptions with its required fields populated.
func NewColorFadeInOptions(amount float64, color osbtk.Color4) ColorFadeInOptions {
	return ColorFadeInOptions{Amount: amount, Color: color}
}

// Lower a color's alpha channel by the given amount.
type ColorFadeOutOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// NewColorFadeOutOptions creates ColorFadeOutOptions with its required fields populated.
func NewColorFadeOutOptions(amount float64, color osbtk.Color4) ColorFadeOutOptions {
	return ColorFadeOutOptions{Amount: amount, Color: color}
}

// Set a color's alpha channel to the given alpha value.
type ColorFadeOptions struct {
	// The target alpha.
	Alpha float64
	// The input color.
	Color osbtk.Color4
}

// NewColorFadeOptions creates ColorFadeOptions with its required fields populated.
func NewColorFadeOptions(alpha float64, color osbtk.Color4) ColorFadeOptions {
	return ColorFadeOptions{Alpha: alpha, Color: color}
}

// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
type ColorFromSpaceOptions struct {
	// The color space (default `rgb`).
	Space *string
	// The color components in the source space.
	Value []float64
}

// NewColorFromSpaceOptions creates ColorFromSpaceOptions with its required fields populated.
func NewColorFromSpaceOptions(value []float64) ColorFromSpaceOptions {
	return ColorFromSpaceOptions{Value: value}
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

// NewColorGradientChannelOptions creates ColorGradientChannelOptions with its required fields populated.
func NewColorGradientChannelOptions(stops []osbtk.ColorStop) ColorGradientChannelOptions {
	return ColorGradientChannelOptions{Stops: stops}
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

// NewColorGradientOptions creates ColorGradientOptions with its required fields populated.
func NewColorGradientOptions(stops []osbtk.ColorStop, t float64) ColorGradientOptions {
	return ColorGradientOptions{Stops: stops, T: t}
}

// Drop HSL saturation to zero while preserving lightness and alpha.
type ColorGrayscaleOptions struct {
	// The input color.
	Color osbtk.Color4
}

// NewColorGrayscaleOptions creates ColorGrayscaleOptions with its required fields populated.
func NewColorGrayscaleOptions(color osbtk.Color4) ColorGrayscaleOptions {
	return ColorGrayscaleOptions{Color: color}
}

// Invert RGB channels while keeping alpha unchanged.
type ColorInvertOptions struct {
	// The input color.
	Color osbtk.Color4
}

// NewColorInvertOptions creates ColorInvertOptions with its required fields populated.
func NewColorInvertOptions(color osbtk.Color4) ColorInvertOptions {
	return ColorInvertOptions{Color: color}
}

// Raise a color's HSL lightness by the given amount.
type ColorLightenOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// NewColorLightenOptions creates ColorLightenOptions with its required fields populated.
func NewColorLightenOptions(amount float64, color osbtk.Color4) ColorLightenOptions {
	return ColorLightenOptions{Amount: amount, Color: color}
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

// NewColorMixOptions creates ColorMixOptions with its required fields populated.
func NewColorMixOptions(color osbtk.Color4, other osbtk.Color4) ColorMixOptions {
	return ColorMixOptions{Color: color, Other: other}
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

// NewColorOffsetChannelOptions creates ColorOffsetChannelOptions with its required fields populated.
func NewColorOffsetChannelOptions(channel osbtk.Channel2d, delta []float64) ColorOffsetChannelOptions {
	return ColorOffsetChannelOptions{Channel: channel, Delta: delta}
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

// NewColorOffsetOptions creates ColorOffsetOptions with its required fields populated.
func NewColorOffsetOptions(color osbtk.Color4, delta []float64) ColorOffsetOptions {
	return ColorOffsetOptions{Color: color, Delta: delta}
}

// Increase a color's alpha channel by the given amount.
type ColorOpacifyOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// NewColorOpacifyOptions creates ColorOpacifyOptions with its required fields populated.
func NewColorOpacifyOptions(amount float64, color osbtk.Color4) ColorOpacifyOptions {
	return ColorOpacifyOptions{Amount: amount, Color: color}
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

// NewColorRandomizeChannelOptions creates ColorRandomizeChannelOptions with its required fields populated.
func NewColorRandomizeChannelOptions(channel osbtk.Channel2d) ColorRandomizeChannelOptions {
	return ColorRandomizeChannelOptions{Channel: channel}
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

// NewColorRandomizeOptions creates ColorRandomizeOptions with its required fields populated.
func NewColorRandomizeOptions(color osbtk.Color4) ColorRandomizeOptions {
	return ColorRandomizeOptions{Color: color}
}

// Rotate a color's HSL hue by the given angle in degrees.
type ColorRotateHueOptions struct {
	// The input color.
	Color osbtk.Color4
	// The hue rotation in degrees.
	Degrees float64
}

// NewColorRotateHueOptions creates ColorRotateHueOptions with its required fields populated.
func NewColorRotateHueOptions(color osbtk.Color4, degrees float64) ColorRotateHueOptions {
	return ColorRotateHueOptions{Color: color, Degrees: degrees}
}

// Raise a color's HSL saturation by the given amount.
type ColorSaturateOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// NewColorSaturateOptions creates ColorSaturateOptions with its required fields populated.
func NewColorSaturateOptions(amount float64, color osbtk.Color4) ColorSaturateOptions {
	return ColorSaturateOptions{Amount: amount, Color: color}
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

// NewColorScaleChannelOptions creates ColorScaleChannelOptions with its required fields populated.
func NewColorScaleChannelOptions(channel osbtk.Channel2d, factor []float64) ColorScaleChannelOptions {
	return ColorScaleChannelOptions{Channel: channel, Factor: factor}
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

// NewColorScaleOptions creates ColorScaleOptions with its required fields populated.
func NewColorScaleOptions(color osbtk.Color4, factor []float64) ColorScaleOptions {
	return ColorScaleOptions{Color: color, Factor: factor}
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

// NewColorSetComponentOptions creates ColorSetComponentOptions with its required fields populated.
func NewColorSetComponentOptions(color osbtk.Color4, component int32, value float64) ColorSetComponentOptions {
	return ColorSetComponentOptions{Color: color, Component: component, Value: value}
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

// NewColorShadeOptions creates ColorShadeOptions with its required fields populated.
func NewColorShadeOptions(color osbtk.Color4) ColorShadeOptions {
	return ColorShadeOptions{Color: color}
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

// NewColorTintOptions creates ColorTintOptions with its required fields populated.
func NewColorTintOptions(color osbtk.Color4) ColorTintOptions {
	return ColorTintOptions{Color: color}
}

// Convert a color to an (x, y, z, w) tuple in the chosen color space.
type ColorToSpaceOptions struct {
	// The input color.
	Color osbtk.Color4
	// The color space (default `rgb`).
	Space *string
}

// NewColorToSpaceOptions creates ColorToSpaceOptions with its required fields populated.
func NewColorToSpaceOptions(color osbtk.Color4) ColorToSpaceOptions {
	return ColorToSpaceOptions{Color: color}
}

// Decrease a color's alpha channel by the given amount.
type ColorTransparentizeOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osbtk.Color4
}

// NewColorTransparentizeOptions creates ColorTransparentizeOptions with its required fields populated.
func NewColorTransparentizeOptions(amount float64, color osbtk.Color4) ColorTransparentizeOptions {
	return ColorTransparentizeOptions{Amount: amount, Color: color}
}

// Return a color with its alpha channel set to the given value.
type ColorWithAlphaOptions struct {
	// The target alpha.
	Alpha float64
	// The input color.
	Color osbtk.Color4
}

// NewColorWithAlphaOptions creates ColorWithAlphaOptions with its required fields populated.
func NewColorWithAlphaOptions(alpha float64, color osbtk.Color4) ColorWithAlphaOptions {
	return ColorWithAlphaOptions{Alpha: alpha, Color: color}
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

// NewCommandAlignCommandsOptions creates CommandAlignCommandsOptions with its required fields populated.
func NewCommandAlignCommandsOptions(commands []osbtk.StoryboardCommand) CommandAlignCommandsOptions {
	return CommandAlignCommandsOptions{Commands: commands}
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

// NewCommandApplyBezierOptions creates CommandApplyBezierOptions with its required fields populated.
func NewCommandApplyBezierOptions(commands []osbtk.StoryboardCommand, kind osbtk.StoryboardCommandKind, x1 float64, x2 float64, y1 float64, y2 float64) CommandApplyBezierOptions {
	return CommandApplyBezierOptions{Commands: commands, Kind: kind, X1: x1, X2: x2, Y1: y1, Y2: y2}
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

// NewCommandApplyEasingOptions creates CommandApplyEasingOptions with its required fields populated.
func NewCommandApplyEasingOptions(commands []osbtk.StoryboardCommand, easing osbtk.Easing, kind osbtk.StoryboardCommandKind) CommandApplyEasingOptions {
	return CommandApplyEasingOptions{Commands: commands, Easing: easing, Kind: kind}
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

// NewCommandDuplicateCommandsOptions creates CommandDuplicateCommandsOptions with its required fields populated.
func NewCommandDuplicateCommandsOptions(commands []osbtk.StoryboardCommand) CommandDuplicateCommandsOptions {
	return CommandDuplicateCommandsOptions{Commands: commands}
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

// NewCommandFilterCommandsOptions creates CommandFilterCommandsOptions with its required fields populated.
func NewCommandFilterCommandsOptions(commands []osbtk.StoryboardCommand) CommandFilterCommandsOptions {
	return CommandFilterCommandsOptions{Commands: commands}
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

// NewCommandFlattenCommandsOptions creates CommandFlattenCommandsOptions with its required fields populated.
func NewCommandFlattenCommandsOptions(commands []osbtk.StoryboardCommand) CommandFlattenCommandsOptions {
	return CommandFlattenCommandsOptions{Commands: commands}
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

// NewCommandMapCommandsOptions creates CommandMapCommandsOptions with its required fields populated.
func NewCommandMapCommandsOptions(commands []osbtk.StoryboardCommand) CommandMapCommandsOptions {
	return CommandMapCommandsOptions{Commands: commands}
}

// Merge adjacent continuous commands of the same kind within a tolerance.
type CommandMergeCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The merge tolerance.
	Tolerance *float64
}

// NewCommandMergeCommandsOptions creates CommandMergeCommandsOptions with its required fields populated.
func NewCommandMergeCommandsOptions(commands []osbtk.StoryboardCommand) CommandMergeCommandsOptions {
	return CommandMergeCommandsOptions{Commands: commands}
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

// NewCommandQuantizeCommandsOptions creates CommandQuantizeCommandsOptions with its required fields populated.
func NewCommandQuantizeCommandsOptions(commands []osbtk.StoryboardCommand) CommandQuantizeCommandsOptions {
	return CommandQuantizeCommandsOptions{Commands: commands}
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

// NewCommandRandomizeCommandsOptions creates CommandRandomizeCommandsOptions with its required fields populated.
func NewCommandRandomizeCommandsOptions(commands []osbtk.StoryboardCommand) CommandRandomizeCommandsOptions {
	return CommandRandomizeCommandsOptions{Commands: commands}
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

// NewCommandRemoveCommandsOptions creates CommandRemoveCommandsOptions with its required fields populated.
func NewCommandRemoveCommandsOptions(commands []osbtk.StoryboardCommand) CommandRemoveCommandsOptions {
	return CommandRemoveCommandsOptions{Commands: commands}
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

// NewCommandOptions creates CommandOptions with its required fields populated.
func NewCommandOptions(kind string, startTime float64, endTime float64, easing osbtk.Easing) CommandOptions {
	return CommandOptions{Kind: kind, StartTime: startTime, EndTime: endTime, Easing: easing}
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

// NewCommandReverseCommandsOptions creates CommandReverseCommandsOptions with its required fields populated.
func NewCommandReverseCommandsOptions(commands []osbtk.StoryboardCommand, end float64, start float64) CommandReverseCommandsOptions {
	return CommandReverseCommandsOptions{Commands: commands, End: end, Start: start}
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

// NewCommandScaleCommandsOptions creates CommandScaleCommandsOptions with its required fields populated.
func NewCommandScaleCommandsOptions(commands []osbtk.StoryboardCommand, factor float64) CommandScaleCommandsOptions {
	return CommandScaleCommandsOptions{Commands: commands, Factor: factor}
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

// NewCommandSelectCommandsOptions creates CommandSelectCommandsOptions with its required fields populated.
func NewCommandSelectCommandsOptions(commands []osbtk.StoryboardCommand) CommandSelectCommandsOptions {
	return CommandSelectCommandsOptions{Commands: commands}
}

// Set the easing function on every command in the set.
type CommandSetEasingOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The easing function.
	Easing osbtk.Easing
}

// NewCommandSetEasingOptions creates CommandSetEasingOptions with its required fields populated.
func NewCommandSetEasingOptions(commands []osbtk.StoryboardCommand, easing osbtk.Easing) CommandSetEasingOptions {
	return CommandSetEasingOptions{Commands: commands, Easing: easing}
}

// Shift every command's start and end time by a delta in milliseconds.
type CommandShiftCommandsOptions struct {
	// The input commands.
	Commands []osbtk.StoryboardCommand
	// The shift delta.
	Delta float64
}

// NewCommandShiftCommandsOptions creates CommandShiftCommandsOptions with its required fields populated.
func NewCommandShiftCommandsOptions(commands []osbtk.StoryboardCommand, delta float64) CommandShiftCommandsOptions {
	return CommandShiftCommandsOptions{Commands: commands, Delta: delta}
}

// Split commands spanning a time into two linear pieces.
type CommandSplitCommandsOptions struct {
	// The split time.
	At float64
	// The input commands.
	Commands []osbtk.StoryboardCommand
}

// NewCommandSplitCommandsOptions creates CommandSplitCommandsOptions with its required fields populated.
func NewCommandSplitCommandsOptions(at float64, commands []osbtk.StoryboardCommand) CommandSplitCommandsOptions {
	return CommandSplitCommandsOptions{At: at, Commands: commands}
}

// A property query against a control point.
type ControlPointValueOptions struct {
	// The control point whose properties are queried.
	ControlPoint osbtk.ControlPoint
}

// NewControlPointValueOptions creates ControlPointValueOptions with its required fields populated.
func NewControlPointValueOptions(controlPoint osbtk.ControlPoint) ControlPointValueOptions {
	return ControlPointValueOptions{ControlPoint: controlPoint}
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

// NewCreateAnimationOptions creates CreateAnimationOptions with its required fields populated.
func NewCreateAnimationOptions(path string, frames int32, frameDelay float64, loopType osbtk.OsbLoopType, origin osbtk.OsbOrigin, position osbtk.Vector2) CreateAnimationOptions {
	return CreateAnimationOptions{Path: path, Frames: frames, FrameDelay: frameDelay, LoopType: loopType, Origin: origin, Position: position}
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

// NewCreateSampleOptions creates CreateSampleOptions with its required fields populated.
func NewCreateSampleOptions(path string, time float64) CreateSampleOptions {
	return CreateSampleOptions{Path: path, Time: time}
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

// NewCreateSpriteOptions creates CreateSpriteOptions with its required fields populated.
func NewCreateSpriteOptions(path string, origin osbtk.OsbOrigin) CreateSpriteOptions {
	return CreateSpriteOptions{Path: path, Origin: origin}
}

// A curve hit-test request.
type CurveDistanceOptions struct {
	// The curve.
	Curve osbtk.CurveSpec
	// The query point.
	Point osbtk.Vector2
}

// NewCurveDistanceOptions creates CurveDistanceOptions with its required fields populated.
func NewCurveDistanceOptions(curve osbtk.CurveSpec, point osbtk.Vector2) CurveDistanceOptions {
	return CurveDistanceOptions{Curve: curve, Point: point}
}

// A curve offset request.
type CurveOffsetOptions struct {
	// The curve.
	Curve osbtk.CurveSpec
	// The signed offset along the curve's local normal.
	Distance float64
}

// NewCurveOffsetOptions creates CurveOffsetOptions with its required fields populated.
func NewCurveOffsetOptions(curve osbtk.CurveSpec, distance float64) CurveOffsetOptions {
	return CurveOffsetOptions{Curve: curve, Distance: distance}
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

// NewCurvePointOptions creates CurvePointOptions with its required fields populated.
func NewCurvePointOptions(curve osbtk.CurveSpec, t float64) CurvePointOptions {
	return CurvePointOptions{Curve: curve, T: t}
}

// A curve query.
type CurveOptions struct {
	// The curve.
	Curve osbtk.CurveSpec
}

// NewCurveOptions creates CurveOptions with its required fields populated.
func NewCurveOptions(curve osbtk.CurveSpec) CurveOptions {
	return CurveOptions{Curve: curve}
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

// NewCurveSampleOptions creates CurveSampleOptions with its required fields populated.
func NewCurveSampleOptions(count int32, curve osbtk.CurveSpec) CurveSampleOptions {
	return CurveSampleOptions{Count: count, Curve: curve}
}

// A diagnostics request for the beatmap model.
type DiagnoseBeatmapOptions struct {
	// The beatmap model.
	Beatmap osbtk.Beatmap
}

// NewDiagnoseBeatmapOptions creates DiagnoseBeatmapOptions with its required fields populated.
func NewDiagnoseBeatmapOptions(beatmap osbtk.Beatmap) DiagnoseBeatmapOptions {
	return DiagnoseBeatmapOptions{Beatmap: beatmap}
}

// A diagnostics request for the storyboard model.
type DiagnoseStoryboardOptions struct {
	// The storyboard model.
	Storyboard osbtk.Storyboard
}

// NewDiagnoseStoryboardOptions creates DiagnoseStoryboardOptions with its required fields populated.
func NewDiagnoseStoryboardOptions(storyboard osbtk.Storyboard) DiagnoseStoryboardOptions {
	return DiagnoseStoryboardOptions{Storyboard: storyboard}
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

// NewDifficultyRangeOptions creates DifficultyRangeOptions with its required fields populated.
func NewDifficultyRangeOptions(difficulty float64, max float64, mid float64, min float64) DifficultyRangeOptions {
	return DifficultyRangeOptions{Difficulty: difficulty, Max: max, Mid: mid, Min: min}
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

// NewEasingAmplifyBezierOptions creates EasingAmplifyBezierOptions with its required fields populated.
func NewEasingAmplifyBezierOptions(t float64, x1 float64, x2 float64, y1 float64, y2 float64) EasingAmplifyBezierOptions {
	return EasingAmplifyBezierOptions{T: t, X1: x1, X2: x2, Y1: y1, Y2: y2}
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

// NewEasingAmplifyEasingOptions creates EasingAmplifyEasingOptions with its required fields populated.
func NewEasingAmplifyEasingOptions(amount float64, easing osbtk.Easing, t float64) EasingAmplifyEasingOptions {
	return EasingAmplifyEasingOptions{Amount: amount, Easing: easing, T: t}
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

// NewEasingBezierValueOptions creates EasingBezierValueOptions with its required fields populated.
func NewEasingBezierValueOptions(t float64, x1 float64, x2 float64, y1 float64, y2 float64) EasingBezierValueOptions {
	return EasingBezierValueOptions{T: t, X1: x1, X2: x2, Y1: y1, Y2: y2}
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

// NewEasingBlendEasingOptions creates EasingBlendEasingOptions with its required fields populated.
func NewEasingBlendEasingOptions(a osbtk.Easing, b osbtk.Easing, t float64) EasingBlendEasingOptions {
	return EasingBlendEasingOptions{A: a, B: b, T: t}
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

// NewEasingComposeEasingOptions creates EasingComposeEasingOptions with its required fields populated.
func NewEasingComposeEasingOptions(inner osbtk.Easing, outer osbtk.Easing, t float64) EasingComposeEasingOptions {
	return EasingComposeEasingOptions{Inner: inner, Outer: outer, T: t}
}

// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
type EasingMirrorEasingOptions struct {
	// The easing function.
	Easing osbtk.Easing
	// The normalized time.
	T float64
}

// NewEasingMirrorEasingOptions creates EasingMirrorEasingOptions with its required fields populated.
func NewEasingMirrorEasingOptions(easing osbtk.Easing, t float64) EasingMirrorEasingOptions {
	return EasingMirrorEasingOptions{Easing: easing, T: t}
}

// Run an easing forward over the first half and backward over the second.
type EasingPingPongEasingOptions struct {
	// The easing function.
	Easing osbtk.Easing
	// The normalized time.
	T float64
}

// NewEasingPingPongEasingOptions creates EasingPingPongEasingOptions with its required fields populated.
func NewEasingPingPongEasingOptions(easing osbtk.Easing, t float64) EasingPingPongEasingOptions {
	return EasingPingPongEasingOptions{Easing: easing, T: t}
}

// Evaluate a piecewise easing remap defined by segments.
type EasingRemapEasingOptions struct {
	// The piecewise remap segments.
	Segments []osbtk.EasingSegment
	// The normalized time.
	T float64
}

// NewEasingRemapEasingOptions creates EasingRemapEasingOptions with its required fields populated.
func NewEasingRemapEasingOptions(segments []osbtk.EasingSegment, t float64) EasingRemapEasingOptions {
	return EasingRemapEasingOptions{Segments: segments, T: t}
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

// NewEasingRepeatEasingOptions creates EasingRepeatEasingOptions with its required fields populated.
func NewEasingRepeatEasingOptions(easing osbtk.Easing, t float64) EasingRepeatEasingOptions {
	return EasingRepeatEasingOptions{Easing: easing, T: t}
}

// Time-reverse an easing function while keeping the endpoints fixed.
type EasingReverseEasingOptions struct {
	// The easing function.
	Easing osbtk.Easing
	// The normalized time.
	T float64
}

// NewEasingReverseEasingOptions creates EasingReverseEasingOptions with its required fields populated.
func NewEasingReverseEasingOptions(easing osbtk.Easing, t float64) EasingReverseEasingOptions {
	return EasingReverseEasingOptions{Easing: easing, T: t}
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

// NewEasingSampleBezierOptions creates EasingSampleBezierOptions with its required fields populated.
func NewEasingSampleBezierOptions(x1 float64, x2 float64, y1 float64, y2 float64) EasingSampleBezierOptions {
	return EasingSampleBezierOptions{X1: x1, X2: x2, Y1: y1, Y2: y2}
}

// Sample a named easing function into a list of evenly spaced values.
type EasingSampleEasingOptions struct {
	// The sample count (default `8`).
	Count *int32
	// The easing function.
	Easing osbtk.Easing
}

// NewEasingSampleEasingOptions creates EasingSampleEasingOptions with its required fields populated.
func NewEasingSampleEasingOptions(easing osbtk.Easing) EasingSampleEasingOptions {
	return EasingSampleEasingOptions{Easing: easing}
}

// Return the stagger offset for an element index and step.
type EasingStaggerEasingOptions struct {
	// The stagger index.
	Index int32
	// The stagger step.
	Step float64
}

// NewEasingStaggerEasingOptions creates EasingStaggerEasingOptions with its required fields populated.
func NewEasingStaggerEasingOptions(index int32, step float64) EasingStaggerEasingOptions {
	return EasingStaggerEasingOptions{Index: index, Step: step}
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

// NewEasingStretchEasingOptions creates EasingStretchEasingOptions with its required fields populated.
func NewEasingStretchEasingOptions(easing osbtk.Easing, from float64, t float64, to float64) EasingStretchEasingOptions {
	return EasingStretchEasingOptions{Easing: easing, From: from, T: t, To: to}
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

// NewEasingValueOptions creates EasingValueOptions with its required fields populated.
func NewEasingValueOptions(t float64) EasingValueOptions {
	return EasingValueOptions{T: t}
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

// NewEllipseOptions creates EllipseOptions with its required fields populated.
func NewEllipseOptions(center osbtk.Vector2, radiusX float64, radiusY float64) EllipseOptions {
	return EllipseOptions{Center: center, RadiusX: radiusX, RadiusY: radiusY}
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

// NewEncodeVideoOptions creates EncodeVideoOptions with its required fields populated.
func NewEncodeVideoOptions(inputPattern string, output string, fps float64) EncodeVideoOptions {
	return EncodeVideoOptions{InputPattern: inputPattern, Output: output, Fps: fps}
}

// A direct `.osb` export request from raw text.
type ExportOsbOptions struct {
	// Optional writer/export settings.
	ExportSettings *osbtk.ExportSettings
	// The `.osb` storyboard text to re-export.
	Text string
}

// NewExportOsbOptions creates ExportOsbOptions with its required fields populated.
func NewExportOsbOptions(text string) ExportOsbOptions {
	return ExportOsbOptions{Text: text}
}

// A request to export a beatmap as `.osu` text.
type ExportOsuOptions struct {
	// The beatmap to serialize.
	Beatmap osbtk.Beatmap
}

// NewExportOsuOptions creates ExportOsuOptions with its required fields populated.
func NewExportOsuOptions(beatmap osbtk.Beatmap) ExportOsuOptions {
	return ExportOsuOptions{Beatmap: beatmap}
}

// A direct `.osb` export request from a storyboard model.
type ExportStoryboardOptions struct {
	// Optional writer/export settings.
	ExportSettings *osbtk.ExportSettings
	// The storyboard model to export.
	Storyboard osbtk.Storyboard
}

// NewExportStoryboardOptions creates ExportStoryboardOptions with its required fields populated.
func NewExportStoryboardOptions(storyboard osbtk.Storyboard) ExportStoryboardOptions {
	return ExportStoryboardOptions{Storyboard: storyboard}
}

// An audio-extraction request (media -> audio file).
type ExtractAudioOptions struct {
	// The input media path.
	Input string
	// The output audio path (its extension selects the format).
	Output string
}

// NewExtractAudioOptions creates ExtractAudioOptions with its required fields populated.
func NewExtractAudioOptions(input string, output string) ExtractAudioOptions {
	return ExtractAudioOptions{Input: input, Output: output}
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

// NewExtractFramesOptions creates ExtractFramesOptions with its required fields populated.
func NewExtractFramesOptions(input string, outputDir string) ExtractFramesOptions {
	return ExtractFramesOptions{Input: input, OutputDir: outputDir}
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

// NewFftOptions creates FftOptions with its required fields populated.
func NewFftOptions(path string) FftOptions {
	return FftOptions{Path: path}
}

// A curve-fitting request: approximate a polyline with cubic Béziers.
type FitOptions struct {
	// The points to fit.
	Points []osbtk.Vector2
	// The maximum allowed deviation.
	Tolerance float64
}

// NewFitOptions creates FitOptions with its required fields populated.
func NewFitOptions(points []osbtk.Vector2, tolerance float64) FitOptions {
	return FitOptions{Points: points, Tolerance: tolerance}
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

// NewGeneratorAssignDifficultyOptions creates GeneratorAssignDifficultyOptions with its required fields populated.
func NewGeneratorAssignDifficultyOptions(beatmap osbtk.Beatmap) GeneratorAssignDifficultyOptions {
	return GeneratorAssignDifficultyOptions{Beatmap: beatmap}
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

// NewGeneratorAssignMapsetOptions creates GeneratorAssignMapsetOptions with its required fields populated.
func NewGeneratorAssignMapsetOptions(mapset osbtk.Mapset) GeneratorAssignMapsetOptions {
	return GeneratorAssignMapsetOptions{Mapset: mapset}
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

// NewGeneratorSelectDifficultyOptions creates GeneratorSelectDifficultyOptions with its required fields populated.
func NewGeneratorSelectDifficultyOptions(difficulty string) GeneratorSelectDifficultyOptions {
	return GeneratorSelectDifficultyOptions{Difficulty: difficulty}
}

// A generator runtime mapset selection request.
type GeneratorSelectMapsetOptions struct {
	// The mapset name to activate.
	Name string
	// The target timeline index (defaults to the active timeline).
	Timeline *int32
}

// NewGeneratorSelectMapsetOptions creates GeneratorSelectMapsetOptions with its required fields populated.
func NewGeneratorSelectMapsetOptions(name string) GeneratorSelectMapsetOptions {
	return GeneratorSelectMapsetOptions{Name: name}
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

// NewGetFftOptions creates GetFftOptions with its required fields populated.
func NewGetFftOptions(time float64, magnitudes int32) GetFftOptions {
	return GetFftOptions{Time: time, Magnitudes: magnitudes}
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

// NewGetOriginVectorOptions creates GetOriginVectorOptions with its required fields populated.
func NewGetOriginVectorOptions(origin osbtk.OsbOrigin, width float64, height float64) GetOriginVectorOptions {
	return GetOriginVectorOptions{Origin: origin, Width: width, Height: height}
}

// Record a depth index on a group.
type GroupAddIndexOptions struct {
	// The index to record.
	Index float64
}

// NewGroupAddIndexOptions creates GroupAddIndexOptions with its required fields populated.
func NewGroupAddIndexOptions(index float64) GroupAddIndexOptions {
	return GroupAddIndexOptions{Index: index}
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

// NewGroupBoundsOptions creates GroupBoundsOptions with its required fields populated.
func NewGroupBoundsOptions(size osbtk.Vector2, time float64) GroupBoundsOptions {
	return GroupBoundsOptions{Size: size, Time: time}
}

// Move a group to another osu! layer (`ChangePosition`).
type GroupChangePositionOptions struct {
	// The destination osu! layer.
	OsbLayer osbtk.OsbLayer
}

// NewGroupChangePositionOptions creates GroupChangePositionOptions with its required fields populated.
func NewGroupChangePositionOptions(osbLayer osbtk.OsbLayer) GroupChangePositionOptions {
	return GroupChangePositionOptions{OsbLayer: osbLayer}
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

// NewGroupClearCommandsOptions creates GroupClearCommandsOptions with its required fields populated.
func NewGroupClearCommandsOptions(kind osbtk.StoryboardCommandKind) GroupClearCommandsOptions {
	return GroupClearCommandsOptions{Kind: kind}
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

// NewGroupCommandOptions creates GroupCommandOptions with its required fields populated.
func NewGroupCommandOptions(kind string, startTime float64, endTime float64, easing osbtk.Easing) GroupCommandOptions {
	return GroupCommandOptions{Kind: kind, StartTime: startTime, EndTime: endTime, Easing: easing}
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

// NewGroupReverseDepthOptions creates GroupReverseDepthOptions with its required fields populated.
func NewGroupReverseDepthOptions(value bool) GroupReverseDepthOptions {
	return GroupReverseDepthOptions{Value: value}
}

// Sample a group's transform at a time.
type GroupTimeOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewGroupTimeOptions creates GroupTimeOptions with its required fields populated.
func NewGroupTimeOptions(time float64) GroupTimeOptions {
	return GroupTimeOptions{Time: time}
}

// A motion-graphics helper call: a helper `name` plus its input.
type HelperOptions struct {
	// The helper's input (a keyframe channel, a command list, or its parameters).
	Input interface{}
	// The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
	Name string
}

// NewHelperOptions creates HelperOptions with its required fields populated.
func NewHelperOptions(name string) HelperOptions {
	return HelperOptions{Name: name}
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

// NewImageProcessOptions creates ImageProcessOptions with its required fields populated.
func NewImageProcessOptions(options osbtk.ImageOptions, output string, path string) ImageProcessOptions {
	return ImageProcessOptions{Options: options, Output: output, Path: path}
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

// NewInScreenBoundsOptions creates InScreenBoundsOptions with its required fields populated.
func NewInScreenBoundsOptions(position osbtk.Vector2, size osbtk.Vector2, rotation float64, origin osbtk.Vector2) InScreenBoundsOptions {
	return InScreenBoundsOptions{Position: position, Size: size, Rotation: rotation, Origin: origin}
}

// A request to copy or rename a path.
type IoTransferOptions struct {
	// The source path.
	From string
	// The destination path.
	To string
}

// NewIoTransferOptions creates IoTransferOptions with its required fields populated.
func NewIoTransferOptions(from string, to string) IoTransferOptions {
	return IoTransferOptions{From: from, To: to}
}

// A request to write raw bytes to a file.
type IoWriteOptions struct {
	// The bytes to write.
	Content []int32
	// The destination file path.
	Path string
}

// NewIoWriteOptions creates IoWriteOptions with its required fields populated.
func NewIoWriteOptions(content []int32, path string) IoWriteOptions {
	return IoWriteOptions{Content: content, Path: path}
}

// A request to write UTF-8 text to a file.
type IoWriteTextOptions struct {
	// The UTF-8 text to write.
	Content string
	// The destination file path.
	Path string
}

// NewIoWriteTextOptions creates IoWriteTextOptions with its required fields populated.
func NewIoWriteTextOptions(content string, path string) IoWriteTextOptions {
	return IoWriteTextOptions{Content: content, Path: path}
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

// NewKeyframeEaseKeyframesOptions creates KeyframeEaseKeyframesOptions with its required fields populated.
func NewKeyframeEaseKeyframesOptions(easing osbtk.Easing) KeyframeEaseKeyframesOptions {
	return KeyframeEaseKeyframesOptions{Easing: easing}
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

// NewKeyframeMergeKeyframesOptions creates KeyframeMergeKeyframesOptions with its required fields populated.
func NewKeyframeMergeKeyframesOptions(other osbtk.Channel2d) KeyframeMergeKeyframesOptions {
	return KeyframeMergeKeyframesOptions{Other: other}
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

// NewKeyframeScaleKeyframesOptions creates KeyframeScaleKeyframesOptions with its required fields populated.
func NewKeyframeScaleKeyframesOptions(factor float64) KeyframeScaleKeyframesOptions {
	return KeyframeScaleKeyframesOptions{Factor: factor}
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

// NewKeyframeStaggerOptions creates KeyframeStaggerOptions with its required fields populated.
func NewKeyframeStaggerOptions(index int32, step float64) KeyframeStaggerOptions {
	return KeyframeStaggerOptions{Index: index, Step: step}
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

// NewLine2dCreateOptions creates Line2dCreateOptions with its required fields populated.
func NewLine2dCreateOptions(texturePath string) Line2dCreateOptions {
	return Line2dCreateOptions{TexturePath: texturePath}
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

// NewLine3dCreateOptions creates Line3dCreateOptions with its required fields populated.
func NewLine3dCreateOptions(texturePath string) Line3dCreateOptions {
	return Line3dCreateOptions{TexturePath: texturePath}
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

// NewLine3dExCreateOptions creates Line3dExCreateOptions with its required fields populated.
func NewLine3dExCreateOptions(texturePath string) Line3dExCreateOptions {
	return Line3dExCreateOptions{TexturePath: texturePath}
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

// NewLineIntersectOptions creates LineIntersectOptions with its required fields populated.
func NewLineIntersectOptions(a1 osbtk.Vector2, a2 osbtk.Vector2, b1 osbtk.Vector2, b2 osbtk.Vector2) LineIntersectOptions {
	return LineIntersectOptions{A1: a1, A2: a2, B1: b1, B2: b2}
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

// NewLoopDetectOptions creates LoopDetectOptions with its required fields populated.
func NewLoopDetectOptions(maxPeriod float64, minPeriod float64, samples []osbtk.LoopSample, tolerance float64) LoopDetectOptions {
	return LoopDetectOptions{MaxPeriod: maxPeriod, MinPeriod: minPeriod, Samples: samples, Tolerance: tolerance}
}

// A stateless math operation: a function name plus its positional arguments.
type MathOptions struct {
	// The positional arguments (numbers, vectors, matrices, quaternions, ...).
	Args []interface{}
	// The function name, e.g. `vector.add`, `matrix.multiply`, `curve.length`.
	Name string
}

// NewMathOptions creates MathOptions with its required fields populated.
func NewMathOptions(name string) MathOptions {
	return MathOptions{Name: name}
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

// Append a child node, sprite or sprite group to a 2D group node and return
// the updated node.
type Node2dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osbtk.Node2dChild
	// The node to update.
	Node osbtk.Node2d
}

// NewNode2dAddChildOptions creates Node2dAddChildOptions with its required fields populated.
func NewNode2dAddChildOptions(child osbtk.Node2dChild, node osbtk.Node2d) Node2dAddChildOptions {
	return Node2dAddChildOptions{Child: child, Node: node}
}

// Append several child nodes, sprites and sprite groups to a 2D group node and
// return the updated node.
type Node2dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osbtk.Node2dChild
	// The node to update.
	Node osbtk.Node2d
}

// NewNode2dAddChildrenOptions creates Node2dAddChildrenOptions with its required fields populated.
func NewNode2dAddChildrenOptions(children []osbtk.Node2dChild, node osbtk.Node2d) Node2dAddChildrenOptions {
	return Node2dAddChildrenOptions{Children: children, Node: node}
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

// NewNode2dTimeRangeOptions creates Node2dTimeRangeOptions with its required fields populated.
func NewNode2dTimeRangeOptions(node osbtk.Node2d) Node2dTimeRangeOptions {
	return Node2dTimeRangeOptions{Node: node}
}

// Append a child node, sprite or sprite group to a 3D group node and return
// the updated node.
type Node3dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osbtk.Node3dChild
	// The node to update.
	Node osbtk.Node3d
}

// NewNode3dAddChildOptions creates Node3dAddChildOptions with its required fields populated.
func NewNode3dAddChildOptions(child osbtk.Node3dChild, node osbtk.Node3d) Node3dAddChildOptions {
	return Node3dAddChildOptions{Child: child, Node: node}
}

// Append several child nodes, sprites and sprite groups to a 3D group node and
// return the updated node.
type Node3dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osbtk.Node3dChild
	// The node to update.
	Node osbtk.Node3d
}

// NewNode3dAddChildrenOptions creates Node3dAddChildrenOptions with its required fields populated.
func NewNode3dAddChildrenOptions(children []osbtk.Node3dChild, node osbtk.Node3d) Node3dAddChildrenOptions {
	return Node3dAddChildrenOptions{Children: children, Node: node}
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

// NewNode3dTimeRangeOptions creates Node3dTimeRangeOptions with its required fields populated.
func NewNode3dTimeRangeOptions(node osbtk.Node3d) Node3dTimeRangeOptions {
	return Node3dTimeRangeOptions{Node: node}
}

// A request to sample a 2D node.
type Object2dStateOptions struct {
	// The node to sample.
	Node osbtk.Node2d
	// The sample time in milliseconds.
	Time float64
}

// NewObject2dStateOptions creates Object2dStateOptions with its required fields populated.
func NewObject2dStateOptions(node osbtk.Node2d, time float64) Object2dStateOptions {
	return Object2dStateOptions{Node: node, Time: time}
}

// An `Object3d.rotationFlip` request: optionally negates a state's rotation.
type Object3dRotationFlipOptions struct {
	// Whether to negate the rotation.
	Flip *bool
	// The state to update.
	State osbtk.Object3dState
}

// NewObject3dRotationFlipOptions creates Object3dRotationFlipOptions with its required fields populated.
func NewObject3dRotationFlipOptions(state osbtk.Object3dState) Object3dRotationFlipOptions {
	return Object3dRotationFlipOptions{State: state}
}

// A request to sample a 3D node.
type Object3dStateOptions struct {
	// The node to sample.
	Node osbtk.Node3d
	// The sample time in milliseconds.
	Time float64
}

// NewObject3dStateOptions creates Object3dStateOptions with its required fields populated.
func NewObject3dStateOptions(node osbtk.Node3d, time float64) Object3dStateOptions {
	return Object3dStateOptions{Node: node, Time: time}
}

// An `.osu` optimization request.
type OptimizeOsuOptions struct {
	// The `.osu` beatmap text.
	Text string
}

// NewOptimizeOsuOptions creates OptimizeOsuOptions with its required fields populated.
func NewOptimizeOsuOptions(text string) OptimizeOsuOptions {
	return OptimizeOsuOptions{Text: text}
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

// NewOptimizeRequestOptions creates OptimizeRequestOptions with its required fields populated.
func NewOptimizeRequestOptions(options osbtk.OptimizeOptions, text string) OptimizeRequestOptions {
	return OptimizeRequestOptions{Options: options, Text: text}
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

// NewOptimizeStoryboardOptions creates OptimizeStoryboardOptions with its required fields populated.
func NewOptimizeStoryboardOptions(options osbtk.OptimizeOptions, storyboard osbtk.Storyboard) OptimizeStoryboardOptions {
	return OptimizeStoryboardOptions{Options: options, Storyboard: storyboard}
}

// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
type OrientationResolveOptions struct {
	// The projected sprite context.
	Context osbtk.ProjectionContext
	// The orientation algorithm.
	Orientation osbtk.SpriteOrientation
}

// NewOrientationResolveOptions creates OrientationResolveOptions with its required fields populated.
func NewOrientationResolveOptions(context osbtk.ProjectionContext, orientation osbtk.SpriteOrientation) OrientationResolveOptions {
	return OrientationResolveOptions{Context: context, Orientation: orientation}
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

// NewOriginGetOriginVectorOptions creates OriginGetOriginVectorOptions with its required fields populated.
func NewOriginGetOriginVectorOptions(height float64, origin osbtk.OsbOrigin, width float64) OriginGetOriginVectorOptions {
	return OriginGetOriginVectorOptions{Height: height, Origin: origin, Width: width}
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

// NewOriginInScreenBoundsOptions creates OriginInScreenBoundsOptions with its required fields populated.
func NewOriginInScreenBoundsOptions(origin osbtk.Vector2, position osbtk.Vector2, rotation float64, size osbtk.Vector2) OriginInScreenBoundsOptions {
	return OriginInScreenBoundsOptions{Origin: origin, Position: position, Rotation: rotation, Size: size}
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

// NewOriginResolveAnchor3dOptions creates OriginResolveAnchor3dOptions with its required fields populated.
func NewOriginResolveAnchor3dOptions(anchor osbtk.Vector3, height float64, origin osbtk.OsbOrigin, width float64) OriginResolveAnchor3dOptions {
	return OriginResolveAnchor3dOptions{Anchor: anchor, Height: height, Origin: origin, Width: width}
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

// NewOriginResolveAnchorOptions creates OriginResolveAnchorOptions with its required fields populated.
func NewOriginResolveAnchorOptions(anchor osbtk.Vector2, height float64, origin osbtk.OsbOrigin, width float64) OriginResolveAnchorOptions {
	return OriginResolveAnchorOptions{Anchor: anchor, Height: height, Origin: origin, Width: width}
}

// An `.osz` export request.
type OszExportOptions struct {
	// The files to pack (they are stored under their base names).
	Files []string
	// The output `.osz` path.
	Output string
}

// NewOszExportOptions creates OszExportOptions with its required fields populated.
func NewOszExportOptions(files []string, output string) OszExportOptions {
	return OszExportOptions{Files: files, Output: output}
}

// An `.osz` import request.
type OszImportOptions struct {
	// The directory to extract into.
	OutputDir string
	// The `.osz` path.
	Path string
}

// NewOszImportOptions creates OszImportOptions with its required fields populated.
func NewOszImportOptions(outputDir string, path string) OszImportOptions {
	return OszImportOptions{OutputDir: outputDir, Path: path}
}

// A binary STL/GLB parsing request.
type ParseBytesOptions struct {
	// The file bytes.
	Bytes []int32
	// Parsing/material options.
	ParseOptions *osbtk.ObjParseOptions
}

// NewParseBytesOptions creates ParseBytesOptions with its required fields populated.
func NewParseBytesOptions(bytes []int32) ParseBytesOptions {
	return ParseBytesOptions{Bytes: bytes}
}

// A text-based OBJ parsing request.
type ParseObjOptions struct {
	// Parsing/material options.
	ParseOptions *osbtk.ObjParseOptions
	// The OBJ text.
	Text string
}

// NewParseObjOptions creates ParseObjOptions with its required fields populated.
func NewParseObjOptions(text string) ParseObjOptions {
	return ParseObjOptions{Text: text}
}

// A request carrying a single file path.
type PathOptions struct {
	// The input file path.
	Path string
}

// NewPathOptions creates PathOptions with its required fields populated.
func NewPathOptions(path string) PathOptions {
	return PathOptions{Path: path}
}

// An integer random request (`min..max` with an exclusive upper bound).
type RandomIntOptions struct {
	// The exclusive upper bound.
	Max int64
	// The inclusive lower bound.
	Min int64
}

// NewRandomIntOptions creates RandomIntOptions with its required fields populated.
func NewRandomIntOptions(max int64, min int64) RandomIntOptions {
	return RandomIntOptions{Max: max, Min: min}
}

// A deterministic random request.
type RandomOptions struct {
	// The exclusive upper bound.
	Max float64
	// The inclusive lower bound.
	Min float64
}

// NewRandomOptions creates RandomOptions with its required fields populated.
func NewRandomOptions(max float64, min float64) RandomOptions {
	return RandomOptions{Max: max, Min: min}
}

// Set the deterministic RNG seed.
type RandomSeedOptions struct {
	// The new RNG seed.
	Seed int64
}

// NewRandomSeedOptions creates RandomSeedOptions with its required fields populated.
func NewRandomSeedOptions(seed int64) RandomSeedOptions {
	return RandomSeedOptions{Seed: seed}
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

// NewRenderShapesOptions creates RenderShapesOptions with its required fields populated.
func NewRenderShapesOptions(width int32, height int32, shapes []osbtk.Shape, output string) RenderShapesOptions {
	return RenderShapesOptions{Width: width, Height: height, Shapes: shapes, Output: output}
}

// Set a sample's excluded flag.
type SampleExcludeOptions struct {
	// Whether the sample is excluded from output.
	Exclude bool
}

// NewSampleExcludeOptions creates SampleExcludeOptions with its required fields populated.
func NewSampleExcludeOptions(exclude bool) SampleExcludeOptions {
	return SampleExcludeOptions{Exclude: exclude}
}

// Write one sample to its `.osb` text line with writer settings.
type SampleWriteOsbOptions struct {
	// Optional writer/export settings.
	ExportSettings *osbtk.ExportSettings
}

// A `Scene2d.addChild` request: append a child node, sprite or group to a
// scene's root.
type Scene2dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osbtk.Node2dChild
	// The scene to update.
	Scene osbtk.Scene2d
}

// NewScene2dAddChildOptions creates Scene2dAddChildOptions with its required fields populated.
func NewScene2dAddChildOptions(child osbtk.Node2dChild, scene osbtk.Scene2d) Scene2dAddChildOptions {
	return Scene2dAddChildOptions{Child: child, Scene: scene}
}

// A `Scene2d.addChildren` request: append several children to a scene's root.
type Scene2dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osbtk.Node2dChild
	// The scene to update.
	Scene osbtk.Scene2d
}

// NewScene2dAddChildrenOptions creates Scene2dAddChildrenOptions with its required fields populated.
func NewScene2dAddChildrenOptions(children []osbtk.Node2dChild, scene osbtk.Scene2d) Scene2dAddChildrenOptions {
	return Scene2dAddChildrenOptions{Children: children, Scene: scene}
}

// Wire request for `Scene2d.addTimeline` with its payload fields.
type Scene2dAddTimelineOptions struct {
	// The scene to update.
	Scene osbtk.Scene2d
	// The timeline to add.
	Timeline osbtk.TimelineContext
}

// NewScene2dAddTimelineOptions creates Scene2dAddTimelineOptions with its required fields populated.
func NewScene2dAddTimelineOptions(scene osbtk.Scene2d, timeline osbtk.TimelineContext) Scene2dAddTimelineOptions {
	return Scene2dAddTimelineOptions{Scene: scene, Timeline: timeline}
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

// NewScene2dGenerateOptions creates Scene2dGenerateOptions with its required fields populated.
func NewScene2dGenerateOptions(input osbtk.Scene2d) Scene2dGenerateOptions {
	return Scene2dGenerateOptions{Input: input}
}

// A `Scene2d.timeRange` request: read a scene's keyframed span.
type Scene2dTimeRangeOptions struct {
	// The scene to inspect.
	Scene osbtk.Scene2d
}

// NewScene2dTimeRangeOptions creates Scene2dTimeRangeOptions with its required fields populated.
func NewScene2dTimeRangeOptions(scene osbtk.Scene2d) Scene2dTimeRangeOptions {
	return Scene2dTimeRangeOptions{Scene: scene}
}

// A `Scene3d.addChild` request: append a child node, sprite or group to a
// scene's root list.
type Scene3dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osbtk.Node3dChild
	// The scene to update.
	Scene osbtk.Scene3d
}

// NewScene3dAddChildOptions creates Scene3dAddChildOptions with its required fields populated.
func NewScene3dAddChildOptions(child osbtk.Node3dChild, scene osbtk.Scene3d) Scene3dAddChildOptions {
	return Scene3dAddChildOptions{Child: child, Scene: scene}
}

// A `Scene3d.addChildren` request: append several children to a scene's root list.
type Scene3dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osbtk.Node3dChild
	// The scene to update.
	Scene osbtk.Scene3d
}

// NewScene3dAddChildrenOptions creates Scene3dAddChildrenOptions with its required fields populated.
func NewScene3dAddChildrenOptions(children []osbtk.Node3dChild, scene osbtk.Scene3d) Scene3dAddChildrenOptions {
	return Scene3dAddChildrenOptions{Children: children, Scene: scene}
}

// Wire request for `Scene3d.addTimeline` with its payload fields.
type Scene3dAddTimelineOptions struct {
	// The scene to update.
	Scene osbtk.Scene3d
	// The timeline to add.
	Timeline osbtk.TimelineContext
}

// NewScene3dAddTimelineOptions creates Scene3dAddTimelineOptions with its required fields populated.
func NewScene3dAddTimelineOptions(scene osbtk.Scene3d, timeline osbtk.TimelineContext) Scene3dAddTimelineOptions {
	return Scene3dAddTimelineOptions{Scene: scene, Timeline: timeline}
}

// A `Scene3d.generate` request: a plain 3D scene.
type Scene3dGenerateOptions struct {
	// The 3D scene.
	Input osbtk.Scene3d
}

// NewScene3dGenerateOptions creates Scene3dGenerateOptions with its required fields populated.
func NewScene3dGenerateOptions(input osbtk.Scene3d) Scene3dGenerateOptions {
	return Scene3dGenerateOptions{Input: input}
}

// A `Scene3d.timeRange` request: read a scene's keyframed span.
type Scene3dTimeRangeOptions struct {
	// The scene to inspect.
	Scene osbtk.Scene3d
}

// NewScene3dTimeRangeOptions creates Scene3dTimeRangeOptions with its required fields populated.
func NewScene3dTimeRangeOptions(scene osbtk.Scene3d) Scene3dTimeRangeOptions {
	return Scene3dTimeRangeOptions{Scene: scene}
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

// NewSceneGenerateOptions creates SceneGenerateOptions with its required fields populated.
func NewSceneGenerateOptions(scene osbtk.Scene) SceneGenerateOptions {
	return SceneGenerateOptions{Scene: scene}
}

// A Douglas-Peucker simplification request.
type SimplifyOptions struct {
	// The polyline to simplify.
	Points []osbtk.Vector2
	// The maximum deviation to allow.
	Tolerance float64
}

// NewSimplifyOptions creates SimplifyOptions with its required fields populated.
func NewSimplifyOptions(points []osbtk.Vector2, tolerance float64) SimplifyOptions {
	return SimplifyOptions{Points: points, Tolerance: tolerance}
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

// NewSprite2dCreateOptions creates Sprite2dCreateOptions with its required fields populated.
func NewSprite2dCreateOptions(texturePath string) Sprite2dCreateOptions {
	return Sprite2dCreateOptions{TexturePath: texturePath}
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

// NewSprite3dCreateOptions creates Sprite3dCreateOptions with its required fields populated.
func NewSprite3dCreateOptions(texturePath string) Sprite3dCreateOptions {
	return Sprite3dCreateOptions{TexturePath: texturePath}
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

// NewSpriteBoundsOptions creates SpriteBoundsOptions with its required fields populated.
func NewSpriteBoundsOptions(size osbtk.Vector2, time float64) SpriteBoundsOptions {
	return SpriteBoundsOptions{Size: size, Time: time}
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

// NewSpriteClearCommandsOptions creates SpriteClearCommandsOptions with its required fields populated.
func NewSpriteClearCommandsOptions(kind osbtk.StoryboardCommandKind) SpriteClearCommandsOptions {
	return SpriteClearCommandsOptions{Kind: kind}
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

// NewSpriteExcludeOptions creates SpriteExcludeOptions with its required fields populated.
func NewSpriteExcludeOptions(exclude bool) SpriteExcludeOptions {
	return SpriteExcludeOptions{Exclude: exclude}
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

// NewSpriteGenerateOptions creates SpriteGenerateOptions with its required fields populated.
func NewSpriteGenerateOptions(anchor []float64, bitmapSize osbtk.Vector2, context osbtk.ProjectionContext, outDir string, projection osbtk.SpriteProjection, sourcePath string) SpriteGenerateOptions {
	return SpriteGenerateOptions{Anchor: anchor, BitmapSize: bitmapSize, Context: context, OutDir: outDir, Projection: projection, SourcePath: sourcePath}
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

// NewSpriteNameOptions creates SpriteNameOptions with its required fields populated.
func NewSpriteNameOptions(name string) SpriteNameOptions {
	return SpriteNameOptions{Name: name}
}

// A sprite handle pair plus a sample time.
type SpriteTimeOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewSpriteTimeOptions creates SpriteTimeOptions with its required fields populated.
func NewSpriteTimeOptions(time float64) SpriteTimeOptions {
	return SpriteTimeOptions{Time: time}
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

// NewStartLoopGroupOptions creates StartLoopGroupOptions with its required fields populated.
func NewStartLoopGroupOptions(startTime float64, count float64) StartLoopGroupOptions {
	return StartLoopGroupOptions{StartTime: startTime, Count: count}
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

// NewStartTriggerGroupOptions creates StartTriggerGroupOptions with its required fields populated.
func NewStartTriggerGroupOptions(name string, startTime float64, endTime float64, group int32) StartTriggerGroupOptions {
	return StartTriggerGroupOptions{Name: name, StartTime: startTime, EndTime: endTime, Group: group}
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

// NewStoryboardVideoOptions creates StoryboardVideoOptions with its required fields populated.
func NewStoryboardVideoOptions(height int32, output string, resourceDir string, text string, width int32) StoryboardVideoOptions {
	return StoryboardVideoOptions{Height: height, Output: output, ResourceDir: resourceDir, Text: text, Width: width}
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

// NewStrokeOptions creates StrokeOptions with its required fields populated.
func NewStrokeOptions(points []osbtk.Vector2, width float64) StrokeOptions {
	return StrokeOptions{Points: points, Width: width}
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

// NewSubdivisionOptions creates SubdivisionOptions with its required fields populated.
func NewSubdivisionOptions(anchor []float64, bitmapSize osbtk.Vector2, context osbtk.ProjectionContext, projection osbtk.SpriteProjection) SubdivisionOptions {
	return SubdivisionOptions{Anchor: anchor, BitmapSize: bitmapSize, Context: context, Projection: projection}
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

// NewTextLayoutOptions creates TextLayoutOptions with its required fields populated.
func NewTextLayoutOptions(atlas osbtk.GlyphAtlas, text string) TextLayoutOptions {
	return TextLayoutOptions{Atlas: atlas, Text: text}
}

// A request carrying a block of text (an effect script, `.osu` or `.osb`).
type TextRequestOptions struct {
	// The text payload.
	Text string
}

// NewTextRequestOptions creates TextRequestOptions with its required fields populated.
func NewTextRequestOptions(text string) TextRequestOptions {
	return TextRequestOptions{Text: text}
}

// A time query.
type TimeOptions struct {
	// The time in milliseconds.
	Time float64
}

// NewTimeOptions creates TimeOptions with its required fields populated.
func NewTimeOptions(time float64) TimeOptions {
	return TimeOptions{Time: time}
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

// NewTimelineAddOptions creates TimelineAddOptions with its required fields populated.
func NewTimelineAddOptions(channel osbtk.Channel2d, timeline osbtk.TimelineTree) TimelineAddOptions {
	return TimelineAddOptions{Channel: channel, Timeline: timeline}
}

// Return every clip in a timeline tree in shared time coordinates.
type TimelineAllClipsOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// NewTimelineAllClipsOptions creates TimelineAllClipsOptions with its required fields populated.
func NewTimelineAllClipsOptions(timeline osbtk.TimelineTree) TimelineAllClipsOptions {
	return TimelineAllClipsOptions{Timeline: timeline}
}

// Return the number of direct child timelines.
type TimelineChildCountOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// NewTimelineChildCountOptions creates TimelineChildCountOptions with its required fields populated.
func NewTimelineChildCountOptions(timeline osbtk.TimelineTree) TimelineChildCountOptions {
	return TimelineChildCountOptions{Timeline: timeline}
}

// Return the total number of clips across a timeline tree.
type TimelineClipCountOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// NewTimelineClipCountOptions creates TimelineClipCountOptions with its required fields populated.
func NewTimelineClipCountOptions(timeline osbtk.TimelineTree) TimelineClipCountOptions {
	return TimelineClipCountOptions{Timeline: timeline}
}

// Wire request for `TimelineContext.addScene` with its payload fields.
type TimelineContextAddSceneOptions struct {
	// The scene to add.
	Scene osbtk.Scene
	// The timeline to update.
	Timeline osbtk.TimelineContext
}

// NewTimelineContextAddSceneOptions creates TimelineContextAddSceneOptions with its required fields populated.
func NewTimelineContextAddSceneOptions(scene osbtk.Scene, timeline osbtk.TimelineContext) TimelineContextAddSceneOptions {
	return TimelineContextAddSceneOptions{Scene: scene, Timeline: timeline}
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

// NewTimelineContextAssignDifficultyOptions creates TimelineContextAssignDifficultyOptions with its required fields populated.
func NewTimelineContextAssignDifficultyOptions(beatmap osbtk.Beatmap, timeline osbtk.TimelineContext) TimelineContextAssignDifficultyOptions {
	return TimelineContextAssignDifficultyOptions{Beatmap: beatmap, Timeline: timeline}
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

// NewTimelineContextAssignMapsetOptions creates TimelineContextAssignMapsetOptions with its required fields populated.
func NewTimelineContextAssignMapsetOptions(mapset osbtk.Mapset, timeline osbtk.TimelineContext) TimelineContextAssignMapsetOptions {
	return TimelineContextAssignMapsetOptions{Mapset: mapset, Timeline: timeline}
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

// NewTimelineContextOptions creates TimelineContextOptions with its required fields populated.
func NewTimelineContextOptions(timeline osbtk.TimelineContext) TimelineContextOptions {
	return TimelineContextOptions{Timeline: timeline}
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

// NewTimelineContextSelectDifficultyOptions creates TimelineContextSelectDifficultyOptions with its required fields populated.
func NewTimelineContextSelectDifficultyOptions(difficulty string, timeline osbtk.TimelineContext) TimelineContextSelectDifficultyOptions {
	return TimelineContextSelectDifficultyOptions{Difficulty: difficulty, Timeline: timeline}
}

// Wire request for `TimelineContext.selectMapset` with its payload fields.
type TimelineContextSelectMapsetOptions struct {
	// The mapset name to activate.
	Name string
	// The timeline to update.
	Timeline osbtk.TimelineContext
}

// NewTimelineContextSelectMapsetOptions creates TimelineContextSelectMapsetOptions with its required fields populated.
func NewTimelineContextSelectMapsetOptions(name string, timeline osbtk.TimelineContext) TimelineContextSelectMapsetOptions {
	return TimelineContextSelectMapsetOptions{Name: name, Timeline: timeline}
}

// A timeline context info query at a time.
type TimelineContextTimeOptions struct {
	// The time in milliseconds used for the BPM sample (default `0`).
	Time *float64
	// The timeline to inspect.
	Timeline osbtk.TimelineContext
}

// NewTimelineContextTimeOptions creates TimelineContextTimeOptions with its required fields populated.
func NewTimelineContextTimeOptions(timeline osbtk.TimelineContext) TimelineContextTimeOptions {
	return TimelineContextTimeOptions{Timeline: timeline}
}

// Return a timeline tree's latest clip end time.
type TimelineDurationOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// NewTimelineDurationOptions creates TimelineDurationOptions with its required fields populated.
func NewTimelineDurationOptions(timeline osbtk.TimelineTree) TimelineDurationOptions {
	return TimelineDurationOptions{Timeline: timeline}
}

// Flatten a timeline tree and resolve every clip to absolute time.
type TimelineFlushOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// NewTimelineFlushOptions creates TimelineFlushOptions with its required fields populated.
func NewTimelineFlushOptions(timeline osbtk.TimelineTree) TimelineFlushOptions {
	return TimelineFlushOptions{Timeline: timeline}
}

// Add a child timeline group and return the updated timeline.
type TimelineGroupOptions struct {
	// The child timeline to group.
	Child *osbtk.TimelineTree
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// NewTimelineGroupOptions creates TimelineGroupOptions with its required fields populated.
func NewTimelineGroupOptions(timeline osbtk.TimelineTree) TimelineGroupOptions {
	return TimelineGroupOptions{Timeline: timeline}
}

// Overlay another timeline's clips and children onto a timeline.
type TimelineMergeOptions struct {
	// The other timeline.
	Other osbtk.TimelineTree
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// NewTimelineMergeOptions creates TimelineMergeOptions with its required fields populated.
func NewTimelineMergeOptions(other osbtk.TimelineTree, timeline osbtk.TimelineTree) TimelineMergeOptions {
	return TimelineMergeOptions{Other: other, Timeline: timeline}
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

// NewTimelineRepeatOptions creates TimelineRepeatOptions with its required fields populated.
func NewTimelineRepeatOptions(timeline osbtk.TimelineTree) TimelineRepeatOptions {
	return TimelineRepeatOptions{Timeline: timeline}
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

// NewTimelineReverseOptions creates TimelineReverseOptions with its required fields populated.
func NewTimelineReverseOptions(timeline osbtk.TimelineTree) TimelineReverseOptions {
	return TimelineReverseOptions{Timeline: timeline}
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

// NewTimelineScaleOptions creates TimelineScaleOptions with its required fields populated.
func NewTimelineScaleOptions(factor float64, timeline osbtk.TimelineTree) TimelineScaleOptions {
	return TimelineScaleOptions{Factor: factor, Timeline: timeline}
}

// Shift a timeline and its children by a delta in milliseconds.
type TimelineShiftOptions struct {
	// The shift delta.
	Delta float64
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// NewTimelineShiftOptions creates TimelineShiftOptions with its required fields populated.
func NewTimelineShiftOptions(delta float64, timeline osbtk.TimelineTree) TimelineShiftOptions {
	return TimelineShiftOptions{Delta: delta, Timeline: timeline}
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

// NewTimelineSliceOptions creates TimelineSliceOptions with its required fields populated.
func NewTimelineSliceOptions(start float64, timeline osbtk.TimelineTree) TimelineSliceOptions {
	return TimelineSliceOptions{Start: start, Timeline: timeline}
}

// Offset each clip in a timeline by an index times a step.
type TimelineStaggerOptions struct {
	// The stagger step.
	Step float64
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// NewTimelineStaggerOptions creates TimelineStaggerOptions with its required fields populated.
func NewTimelineStaggerOptions(step float64, timeline osbtk.TimelineTree) TimelineStaggerOptions {
	return TimelineStaggerOptions{Step: step, Timeline: timeline}
}

// Return a timeline's occupied start and end time, or null when empty.
type TimelineTimeRangeOptions struct {
	// The timeline tree.
	Timeline osbtk.TimelineTree
}

// NewTimelineTimeRangeOptions creates TimelineTimeRangeOptions with its required fields populated.
func NewTimelineTimeRangeOptions(timeline osbtk.TimelineTree) TimelineTimeRangeOptions {
	return TimelineTimeRangeOptions{Timeline: timeline}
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

// NewTimingTickOptions creates TimingTickOptions with its required fields populated.
func NewTimingTickOptions(beatmap osbtk.Beatmap, endTime float64, snapDivisor int32, startTime float64) TimingTickOptions {
	return TimingTickOptions{Beatmap: beatmap, EndTime: endTime, SnapDivisor: snapDivisor, StartTime: startTime}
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

// NewTimingTickSpanOptions creates TimingTickSpanOptions with its required fields populated.
func NewTimingTickSpanOptions(endTime float64, snapDivisor int32, startTime float64) TimingTickSpanOptions {
	return TimingTickSpanOptions{EndTime: endTime, SnapDivisor: snapDivisor, StartTime: startTime}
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

// NewTriangle2dCreateOptions creates Triangle2dCreateOptions with its required fields populated.
func NewTriangle2dCreateOptions(texturePath string) Triangle2dCreateOptions {
	return Triangle2dCreateOptions{TexturePath: texturePath}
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

// NewTriangle3dCreateOptions creates Triangle3dCreateOptions with its required fields populated.
func NewTriangle3dCreateOptions(texturePath string) Triangle3dCreateOptions {
	return Triangle3dCreateOptions{TexturePath: texturePath}
}

// Wire request for `World.addCamera` with its payload fields.
type WorldAddCameraOptions struct {
	// The camera to add.
	Camera osbtk.SceneCameraValue
	// The world to update.
	World osbtk.World
}

// NewWorldAddCameraOptions creates WorldAddCameraOptions with its required fields populated.
func NewWorldAddCameraOptions(camera osbtk.SceneCameraValue, world osbtk.World) WorldAddCameraOptions {
	return WorldAddCameraOptions{Camera: camera, World: world}
}

// Wire request for `World.addScene` with its payload fields.
type WorldAddSceneOptions struct {
	// The scene to add.
	Scene osbtk.Scene
	// The world to update.
	World osbtk.World
}

// NewWorldAddSceneOptions creates WorldAddSceneOptions with its required fields populated.
func NewWorldAddSceneOptions(scene osbtk.Scene, world osbtk.World) WorldAddSceneOptions {
	return WorldAddSceneOptions{Scene: scene, World: world}
}

// Wire request for `World.addTimeline` with its payload fields.
type WorldAddTimelineOptions struct {
	// The timeline to add.
	Timeline osbtk.TimelineContext
	// The world to update.
	World osbtk.World
}

// NewWorldAddTimelineOptions creates WorldAddTimelineOptions with its required fields populated.
func NewWorldAddTimelineOptions(timeline osbtk.TimelineContext, world osbtk.World) WorldAddTimelineOptions {
	return WorldAddTimelineOptions{Timeline: timeline, World: world}
}

// Wire request for `World.create` / `Generator.createWorld` with its payload fields.
type WorldCreateOptions struct {
	// Top-level nodes hosted by the world; they inherit the world node transform.
	Children []osbtk.Node3d
	// World-root tint keyframes applied to elements in the world.
	Color []osbtk.Keyframe4
	// Optionally create an initial empty scene of this dimension in the world.
	Kind *osbtk.DimensionKind
	// An optional label for the world.
	Name *string
	// World-root opacity keyframes applied to elements in the world.
	Opacity []osbtk.Keyframe1
	// World-root pivot keyframes applied to elements in the world.
	Pivot []osbtk.Keyframe3
	// World-root position keyframes applied to elements in the world.
	Position []osbtk.Keyframe3
	// World-root Euler rotation keyframes in radians applied to elements in the world.
	Rotation []osbtk.Keyframe3
	// World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
	RotationQuaternion []osbtk.Keyframe4
	// World-root X-axis rotation keyframes applied to elements in the world.
	RotationX []osbtk.Keyframe1
	// World-root Y-axis rotation keyframes applied to elements in the world.
	RotationY []osbtk.Keyframe1
	// World-root Z-axis rotation keyframes applied to elements in the world.
	RotationZ []osbtk.Keyframe1
	// World-root scale keyframes applied to elements in the world.
	Scale []osbtk.Keyframe3
	// The world space configuration.
	Space *osbtk.WorldSpace
	// The world node's per-field transform timeline applied to elements in the world.
	Timeline *osbtk.TransformTimeline3d
	// World-root depth-offset keyframes applied to elements in the world.
	ZDepth []osbtk.Keyframe1
}

// A world distance query (LOD/DOF).
type WorldDistanceOptions struct {
	// The distance in world units.
	Distance float64
	// The world to inspect.
	World osbtk.World
}

// NewWorldDistanceOptions creates WorldDistanceOptions with its required fields populated.
func NewWorldDistanceOptions(distance float64, world osbtk.World) WorldDistanceOptions {
	return WorldDistanceOptions{Distance: distance, World: world}
}

// Wire request for `World.generate` with its payload fields.
type WorldGenerateOptions struct {
	// The bake options.
	Options *osbtk.BakeOptions
	// The world to bake.
	World osbtk.World
}

// NewWorldGenerateOptions creates WorldGenerateOptions with its required fields populated.
func NewWorldGenerateOptions(world osbtk.World) WorldGenerateOptions {
	return WorldGenerateOptions{World: world}
}

// A world inspection request.
type WorldOptions struct {
	// The world to inspect.
	World osbtk.World
}

// NewWorldOptions creates WorldOptions with its required fields populated.
func NewWorldOptions(world osbtk.World) WorldOptions {
	return WorldOptions{World: world}
}

// A world active-selection query at a time.
type WorldTimeOptions struct {
	// The query time in milliseconds (any time when omitted).
	Time *float64
	// The world to inspect.
	World osbtk.World
}

// NewWorldTimeOptions creates WorldTimeOptions with its required fields populated.
func NewWorldTimeOptions(world osbtk.World) WorldTimeOptions {
	return WorldTimeOptions{World: world}
}

// Global options for a Generator runtime.
type GeneratorOptions struct {
	GeneratorContextOptions
	// The client configuration used to execute generated API requests.
	Configuration *osbtk.Configuration
}

// NewGeneratorOptions returns generator options with the given storyboard resolution.
func NewGeneratorOptions(width, height float64) GeneratorOptions {
	return GeneratorOptions{GeneratorContextOptions: GeneratorContextOptions{Width: &width, Height: &height}}
}

// Global options for a scoped storyboard runtime.
type StoryboardOptions struct {
	GeneratorContextOptions
	// Whether to close the runtime after the callback completes (default true).
	Dispose *bool
}

// NewStoryboardOptions returns storyboard options with the given storyboard resolution.
func NewStoryboardOptions(width, height float64) StoryboardOptions {
	return StoryboardOptions{GeneratorContextOptions: GeneratorContextOptions{Width: &width, Height: &height}}
}

// DefaultStoryboardOptions returns storyboard options with the default 640x480 resolution.
func DefaultStoryboardOptions() StoryboardOptions {
	width, height := 640.0, 480.0
	return StoryboardOptions{GeneratorContextOptions: GeneratorContextOptions{Width: &width, Height: &height}}
}
