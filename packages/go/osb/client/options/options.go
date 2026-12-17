package options

import (
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
)

// Update a 2D animation sprite's state, flags and texture.
type Animation2dConfigureOptions struct {
	// Whether the sprite starts additive.
	Additive *bool
	// The initial anchor offset.
	Anchor *osb.Vector2
	// The initial tint color.
	Color *osb.Color4
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// Whether the object starts horizontally flipped.
	FlipH *bool
	// Whether the object starts vertically flipped.
	FlipV *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
	// The initial opacity in `0..=1`.
	Opacity *float64
	// The sprite anchor origin.
	Origin *osb.OsbOrigin
	// The initial position.
	Position *osb.Vector2
	// The initial rotation in radians.
	Rotation *float64
	// The initial scale.
	Scale *osb.Vector2
	// The sprite texture path.
	TexturePath *string
}

// Update a 3D animation sprite's state, flags and texture.
type Animation3dConfigureOptions struct {
	// Whether the sprite starts additive.
	Additive *bool
	// The initial tint color.
	Color *osb.Color4
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// The object dimensions.
	Dimensions *osb.Vector3
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
	// The initial opacity in `0..=1`.
	Opacity *float64
	// The orientation quaternion.
	Orientation *osb.Vector4
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The local pivot.
	Pivot *osb.Vector3
	// The initial position.
	Position *osb.Vector3
	// The initial rotation.
	Rotation *osb.Vector3
	// The independent X rotation.
	RotationX *float64
	// The independent Y rotation.
	RotationY *float64
	// The independent Z rotation.
	RotationZ *float64
	// The initial scale.
	Scale *osb.Vector3
	// The child ordering strategy.
	Sorter *osb.SorterType
	// The sort key used by index sorters.
	SortIndex *float64
	// The texture path.
	TexturePath *string
	// The painter's-algorithm depth.
	ZDepth *float64
}

// An easing evaluation request.
type ApplyEasingOptions struct {
	// The easing function.
	Easing osb.OsbEasing
	// The normalized time in `0.0..=1.0`.
	T float64
}

// NewApplyEasingOptions creates ApplyEasingOptions with its required fields populated.
func NewApplyEasingOptions(easing osb.OsbEasing, t float64) ApplyEasingOptions {
	return ApplyEasingOptions{Easing: easing, T: t}
}

// A circular-arc sampling request.
type ArcOptions struct {
	// The arc centre.
	Center osb.Vector2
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
func NewArcOptions(center osb.Vector2, radius float64, startAngle float64, sweepAngle float64) ArcOptions {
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

// A beatmap update request.
type BeatmapConfigureOptions struct {
	// The map artist.
	Artist *string
	// The audio filename.
	AudioFilename *string
	// The map creator.
	Creator *string
	// The map title.
	Title *string
	// The difficulty name.
	Version *string
}

// A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).
type BeatmapCreateOptions struct {
	// Approach rate.
	ApproachRate *float64
	// The map artist.
	Artist *string
	// The audio filename.
	AudioFilename *string
	// The mapset background filename.
	BackgroundPath *string
	// Editor bookmark timestamps.
	Bookmarks []float64
	// Break intervals.
	Breaks []osb.BeatmapBreak
	// Circle size.
	CircleSize *float64
	// Combo colors.
	ComboColors []osb.Color4
	// The map creator.
	Creator *string
	// The `.osu` format version.
	FormatVersion *int32
	// Hit objects.
	HitObjects []osb.HitObject
	// HP drain rate.
	HpDrainRate *float64
	// The beatmap id.
	Id *int64
	// The ruleset mode.
	Mode *int32
	// Overall difficulty.
	OverallDifficulty *float64
	// Slider velocity multiplier.
	SliderMultiplier *float64
	// Slider tick rate.
	SliderTickRate *float64
	// Stack leniency.
	StackLeniency *float64
	// Timing points.
	TimingPoints []osb.ControlPoint
	// The map title.
	Title *string
	// The difficulty name.
	Version *string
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
	// The query time in milliseconds.
	Time float64
}

// NewBeatmapTimeOptions creates BeatmapTimeOptions with its required fields populated.
func NewBeatmapTimeOptions(time float64) BeatmapTimeOptions {
	return BeatmapTimeOptions{Time: time}
}

// A polygon boolean request.
type BooleanOptions struct {
	// The clip polygon.
	Clip []osb.Vector2
	// The operation to apply.
	Operation osb.BooleanOperation
	// The subject polygon.
	Subject []osb.Vector2
}

// NewBooleanOptions creates BooleanOptions with its required fields populated.
func NewBooleanOptions(clip []osb.Vector2, operation osb.BooleanOperation, subject []osb.Vector2) BooleanOptions {
	return BooleanOptions{Clip: clip, Operation: operation, Subject: subject}
}

// Update a 2D camera node's state and flags.
type Camera2dConfigureOptions struct {
	// The initial anchor offset.
	Anchor *osb.Vector2
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// Whether the object starts horizontally flipped.
	FlipH *bool
	// Whether the object starts vertically flipped.
	FlipV *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
	// The initial opacity in `0..=1`.
	Opacity *float64
	// The sprite anchor origin.
	Origin *osb.OsbOrigin
	// The initial position.
	Position *osb.Vector2
	// The initial rotation in radians.
	Rotation *float64
	// The initial scale.
	Scale *osb.Vector2
}

// A 2D camera distance query for DOF/LOD sampling.
type Camera2dDistanceOptions struct {
	// The distance in world units.
	Distance float64
}

// NewCamera2dDistanceOptions creates Camera2dDistanceOptions with its required fields populated.
func NewCamera2dDistanceOptions(distance float64) Camera2dDistanceOptions {
	return Camera2dDistanceOptions{Distance: distance}
}

// A request to sample a 2D camera.
type Camera2dStateOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewCamera2dStateOptions creates Camera2dStateOptions with its required fields populated.
func NewCamera2dStateOptions(time float64) Camera2dStateOptions {
	return Camera2dStateOptions{Time: time}
}

// A 2D camera time request.
type Camera2dTimeOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewCamera2dTimeOptions creates Camera2dTimeOptions with its required fields populated.
func NewCamera2dTimeOptions(time float64) Camera2dTimeOptions {
	return Camera2dTimeOptions{Time: time}
}

// Update a 3D camera node's state and flags.
type Camera3dConfigureOptions struct {
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// The object dimensions.
	Dimensions *osb.Vector3
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
	// The initial opacity in `0..=1`.
	Opacity *float64
	// The orientation quaternion.
	Orientation *osb.Vector4
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The local pivot.
	Pivot *osb.Vector3
	// The initial position.
	Position *osb.Vector3
	// The initial rotation.
	Rotation *osb.Vector3
	// The independent X rotation.
	RotationX *float64
	// The independent Y rotation.
	RotationY *float64
	// The independent Z rotation.
	RotationZ *float64
	// The initial scale.
	Scale *osb.Vector3
	// The child ordering strategy.
	Sorter *osb.SorterType
	// The sort key used by index sorters.
	SortIndex *float64
	// The texture path.
	TexturePath *string
	// The painter's-algorithm depth.
	ZDepth *float64
}

// Create an empty 3D camera value of the requested kind.
type Camera3dCreateOptions struct {
	// The camera projection (default perspective).
	Kind *osb.Camera3dKind
}

// A 3D camera distance query for DOF/LOD sampling.
type Camera3dDistanceOptions struct {
	// The distance in world units.
	Distance float64
}

// NewCamera3dDistanceOptions creates Camera3dDistanceOptions with its required fields populated.
func NewCamera3dDistanceOptions(distance float64) Camera3dDistanceOptions {
	return Camera3dDistanceOptions{Distance: distance}
}

// Linearize a normalized device depth value through the camera's clip planes.
type Camera3dLinearizeZOptions struct {
	// The sampled camera state.
	Camera osb.Camera3dState
	// The normalized device depth.
	Z float64
}

// NewCamera3dLinearizeZOptions creates Camera3dLinearizeZOptions with its required fields populated.
func NewCamera3dLinearizeZOptions(camera osb.Camera3dState, z float64) Camera3dLinearizeZOptions {
	return Camera3dLinearizeZOptions{Camera: camera, Z: z}
}

// Evaluate the camera's near/far distance fade opacity at a depth.
type Camera3dOpacityAtOptions struct {
	// The sampled camera state.
	Camera osb.Camera3dState
	// The projected `w` distance.
	Distance float64
}

// NewCamera3dOpacityAtOptions creates Camera3dOpacityAtOptions with its required fields populated.
func NewCamera3dOpacityAtOptions(camera osb.Camera3dState, distance float64) Camera3dOpacityAtOptions {
	return Camera3dOpacityAtOptions{Camera: camera, Distance: distance}
}

// A request to sample a 3D camera.
type Camera3dStateOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewCamera3dStateOptions creates Camera3dStateOptions with its required fields populated.
func NewCamera3dStateOptions(time float64) Camera3dStateOptions {
	return Camera3dStateOptions{Time: time}
}

// A 3D camera time request.
type Camera3dTimeOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewCamera3dTimeOptions creates Camera3dTimeOptions with its required fields populated.
func NewCamera3dTimeOptions(time float64) Camera3dTimeOptions {
	return Camera3dTimeOptions{Time: time}
}

// Project a 3D point through the camera into screen-space x, y, depth and w.
type Camera3dToScreenSpaceOptions struct {
	// The sampled camera state.
	Camera osb.Camera3dState
	// The world-space point to project.
	Point osb.Vector3
	// The world-view-projection transform.
	Transform osb.Matrix4
}

// NewCamera3dToScreenSpaceOptions creates Camera3dToScreenSpaceOptions with its required fields populated.
func NewCamera3dToScreenSpaceOptions(camera osb.Camera3dState, point osb.Vector3, transform osb.Matrix4) Camera3dToScreenSpaceOptions {
	return Camera3dToScreenSpaceOptions{Camera: camera, Point: point, Transform: transform}
}

// Rotate a color's HSL hue by the given angle in degrees.
type ColorAdjustHueOptions struct {
	// The input color.
	Color osb.Color4
	// The hue rotation in degrees.
	Degrees float64
}

// NewColorAdjustHueOptions creates ColorAdjustHueOptions with its required fields populated.
func NewColorAdjustHueOptions(color osb.Color4, degrees float64) ColorAdjustHueOptions {
	return ColorAdjustHueOptions{Color: color, Degrees: degrees}
}

// Apply a named color operation to every keyframe in a color channel.
type ColorApplyChannelOptions struct {
	// The target alpha.
	Alpha *float64
	// The operation amount.
	Amount *float64
	// The color keyframe channel.
	Channel osb.Channel2d
	// The component index.
	Component *int32
	// The hue rotation in degrees.
	Degrees *float64
	// The named color operation.
	Op osb.ColorApplyOp
	// The second color for `mix`.
	Other *osb.Color4
	// The color space.
	Space *osb.ColorSpace
	// The numeric component operand applied to each channel keyframe.
	Value *float64
	// The mixing weight.
	Weight *float64
}

// NewColorApplyChannelOptions creates ColorApplyChannelOptions with its required fields populated.
func NewColorApplyChannelOptions(channel osb.Channel2d, op osb.ColorApplyOp) ColorApplyChannelOptions {
	return ColorApplyChannelOptions{Channel: channel, Op: op}
}

// Apply a named color operation to a single color.
type ColorApplyOptions struct {
	// The target alpha.
	Alpha *float64
	// The operation amount.
	Amount *float64
	// The input color.
	Color osb.Color4
	// The component index.
	Component *int32
	// The hue rotation in degrees.
	Degrees *float64
	// The named color operation.
	Op osb.ColorApplyOp
	// The second color for `mix`.
	Other *osb.Color4
	// The color space.
	Space *osb.ColorSpace
	// The numeric component operand for the color operation.
	Value *float64
	// The mixing weight.
	Weight *float64
}

// NewColorApplyOptions creates ColorApplyOptions with its required fields populated.
func NewColorApplyOptions(color osb.Color4, op osb.ColorApplyOp) ColorApplyOptions {
	return ColorApplyOptions{Color: color, Op: op}
}

// Return the color with its HSL hue rotated by 180 degrees.
type ColorComplementOptions struct {
	// The input color.
	Color osb.Color4
}

// NewColorComplementOptions creates ColorComplementOptions with its required fields populated.
func NewColorComplementOptions(color osb.Color4) ColorComplementOptions {
	return ColorComplementOptions{Color: color}
}

// Reduce a color's HSL lightness by the given amount.
type ColorDarkenOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorDarkenOptions creates ColorDarkenOptions with its required fields populated.
func NewColorDarkenOptions(amount float64, color osb.Color4) ColorDarkenOptions {
	return ColorDarkenOptions{Amount: amount, Color: color}
}

// Reduce a color's HSL saturation by the given amount.
type ColorDesaturateOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorDesaturateOptions creates ColorDesaturateOptions with its required fields populated.
func NewColorDesaturateOptions(amount float64, color osb.Color4) ColorDesaturateOptions {
	return ColorDesaturateOptions{Amount: amount, Color: color}
}

// Raise a color's alpha channel by the given amount.
type ColorFadeInOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorFadeInOptions creates ColorFadeInOptions with its required fields populated.
func NewColorFadeInOptions(amount float64, color osb.Color4) ColorFadeInOptions {
	return ColorFadeInOptions{Amount: amount, Color: color}
}

// Lower a color's alpha channel by the given amount.
type ColorFadeOutOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorFadeOutOptions creates ColorFadeOutOptions with its required fields populated.
func NewColorFadeOutOptions(amount float64, color osb.Color4) ColorFadeOutOptions {
	return ColorFadeOutOptions{Amount: amount, Color: color}
}

// Set a color's alpha channel to the given alpha value.
type ColorFadeOptions struct {
	// The target alpha.
	Alpha float64
	// The input color.
	Color osb.Color4
}

// NewColorFadeOptions creates ColorFadeOptions with its required fields populated.
func NewColorFadeOptions(alpha float64, color osb.Color4) ColorFadeOptions {
	return ColorFadeOptions{Alpha: alpha, Color: color}
}

// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
type ColorFromSpaceOptions struct {
	// The color space (default `rgb`).
	Space *osb.ColorSpace
	// The color components in the source space.
	Value osb.Vector4
}

// NewColorFromSpaceOptions creates ColorFromSpaceOptions with its required fields populated.
func NewColorFromSpaceOptions(value osb.Vector4) ColorFromSpaceOptions {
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
	Space *osb.ColorSpace
	// The range start.
	Start *float64
	// The gradient stops.
	Stops []osb.ColorStop
}

// NewColorGradientChannelOptions creates ColorGradientChannelOptions with its required fields populated.
func NewColorGradientChannelOptions(stops []osb.ColorStop) ColorGradientChannelOptions {
	return ColorGradientChannelOptions{Stops: stops}
}

// Sample a multi-stop gradient at a normalized time in the chosen color space.
type ColorGradientOptions struct {
	// Whether the gradient repeats.
	Repeat *bool
	// The color space (default `rgb`).
	Space *osb.ColorSpace
	// The gradient stops.
	Stops []osb.ColorStop
	// The sample time.
	T float64
}

// NewColorGradientOptions creates ColorGradientOptions with its required fields populated.
func NewColorGradientOptions(stops []osb.ColorStop, t float64) ColorGradientOptions {
	return ColorGradientOptions{Stops: stops, T: t}
}

// Drop HSL saturation to zero while preserving lightness and alpha.
type ColorGrayscaleOptions struct {
	// The input color.
	Color osb.Color4
}

// NewColorGrayscaleOptions creates ColorGrayscaleOptions with its required fields populated.
func NewColorGrayscaleOptions(color osb.Color4) ColorGrayscaleOptions {
	return ColorGrayscaleOptions{Color: color}
}

// Invert RGB channels while keeping alpha unchanged.
type ColorInvertOptions struct {
	// The input color.
	Color osb.Color4
}

// NewColorInvertOptions creates ColorInvertOptions with its required fields populated.
func NewColorInvertOptions(color osb.Color4) ColorInvertOptions {
	return ColorInvertOptions{Color: color}
}

// Raise a color's HSL lightness by the given amount.
type ColorLightenOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorLightenOptions creates ColorLightenOptions with its required fields populated.
func NewColorLightenOptions(amount float64, color osb.Color4) ColorLightenOptions {
	return ColorLightenOptions{Amount: amount, Color: color}
}

// Blend two colors using a weighted mix that accounts for alpha.
type ColorMixOptions struct {
	// The input color.
	Color osb.Color4
	// The second color.
	Other osb.Color4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
	// The mixing weight (default `0.5`).
	Weight *float64
}

// NewColorMixOptions creates ColorMixOptions with its required fields populated.
func NewColorMixOptions(color osb.Color4, other osb.Color4) ColorMixOptions {
	return ColorMixOptions{Color: color, Other: other}
}

// Offset every keyframe in a color channel by a per-component delta.
type ColorOffsetChannelOptions struct {
	// The color keyframe channel.
	Channel osb.Channel2d
	// The per-component delta.
	Delta osb.Vector4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
}

// NewColorOffsetChannelOptions creates ColorOffsetChannelOptions with its required fields populated.
func NewColorOffsetChannelOptions(channel osb.Channel2d, delta osb.Vector4) ColorOffsetChannelOptions {
	return ColorOffsetChannelOptions{Channel: channel, Delta: delta}
}

// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
type ColorOffsetOptions struct {
	// The input color.
	Color osb.Color4
	// The per-component delta.
	Delta osb.Vector4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
}

// NewColorOffsetOptions creates ColorOffsetOptions with its required fields populated.
func NewColorOffsetOptions(color osb.Color4, delta osb.Vector4) ColorOffsetOptions {
	return ColorOffsetOptions{Color: color, Delta: delta}
}

// Increase a color's alpha channel by the given amount.
type ColorOpacifyOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorOpacifyOptions creates ColorOpacifyOptions with its required fields populated.
func NewColorOpacifyOptions(amount float64, color osb.Color4) ColorOpacifyOptions {
	return ColorOpacifyOptions{Amount: amount, Color: color}
}

// Jitter every keyframe of a color channel within seeded per-component ranges.
type ColorRandomizeChannelOptions struct {
	// The color keyframe channel.
	Channel osb.Channel2d
	// The maximum component offset.
	Max *osb.Vector4
	// The minimum component offset.
	Min *osb.Vector4
	// The deterministic randomization seed.
	Seed *int64
	// The color space (default `rgb`).
	Space *osb.ColorSpace
}

// NewColorRandomizeChannelOptions creates ColorRandomizeChannelOptions with its required fields populated.
func NewColorRandomizeChannelOptions(channel osb.Channel2d) ColorRandomizeChannelOptions {
	return ColorRandomizeChannelOptions{Channel: channel}
}

// Jitter a color's components within seeded per-component ranges in the chosen space.
type ColorRandomizeOptions struct {
	// The input color.
	Color osb.Color4
	// The maximum component offset.
	Max *osb.Vector4
	// The minimum component offset.
	Min *osb.Vector4
	// The deterministic randomization seed.
	Seed *int64
	// The color space (default `rgb`).
	Space *osb.ColorSpace
}

// NewColorRandomizeOptions creates ColorRandomizeOptions with its required fields populated.
func NewColorRandomizeOptions(color osb.Color4) ColorRandomizeOptions {
	return ColorRandomizeOptions{Color: color}
}

// Rotate a color's HSL hue by the given angle in degrees.
type ColorRotateHueOptions struct {
	// The input color.
	Color osb.Color4
	// The hue rotation in degrees.
	Degrees float64
}

// NewColorRotateHueOptions creates ColorRotateHueOptions with its required fields populated.
func NewColorRotateHueOptions(color osb.Color4, degrees float64) ColorRotateHueOptions {
	return ColorRotateHueOptions{Color: color, Degrees: degrees}
}

// Raise a color's HSL saturation by the given amount.
type ColorSaturateOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorSaturateOptions creates ColorSaturateOptions with its required fields populated.
func NewColorSaturateOptions(amount float64, color osb.Color4) ColorSaturateOptions {
	return ColorSaturateOptions{Amount: amount, Color: color}
}

// Multiply every keyframe of a color channel by a per-component factor.
type ColorScaleChannelOptions struct {
	// The color keyframe channel.
	Channel osb.Channel2d
	// The per-component factor.
	Factor osb.Vector4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
}

// NewColorScaleChannelOptions creates ColorScaleChannelOptions with its required fields populated.
func NewColorScaleChannelOptions(channel osb.Channel2d, factor osb.Vector4) ColorScaleChannelOptions {
	return ColorScaleChannelOptions{Channel: channel, Factor: factor}
}

// Multiply a color's components by a per-component factor in the chosen color space.
type ColorScaleOptions struct {
	// The input color.
	Color osb.Color4
	// The per-component factor.
	Factor osb.Vector4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
}

// NewColorScaleOptions creates ColorScaleOptions with its required fields populated.
func NewColorScaleOptions(color osb.Color4, factor osb.Vector4) ColorScaleOptions {
	return ColorScaleOptions{Color: color, Factor: factor}
}

// Replace one component of a color in the chosen color space.
type ColorSetComponentOptions struct {
	// The input color.
	Color osb.Color4
	// The component index.
	Component int32
	// The color space (default `rgb`).
	Space *osb.ColorSpace
	// The new component value.
	Value float64
}

// NewColorSetComponentOptions creates ColorSetComponentOptions with its required fields populated.
func NewColorSetComponentOptions(color osb.Color4, component int32, value float64) ColorSetComponentOptions {
	return ColorSetComponentOptions{Color: color, Component: component, Value: value}
}

// Mix a color toward black by the given weight.
type ColorShadeOptions struct {
	// The input color.
	Color osb.Color4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
	// The shade weight (default `0.5`).
	Weight *float64
}

// NewColorShadeOptions creates ColorShadeOptions with its required fields populated.
func NewColorShadeOptions(color osb.Color4) ColorShadeOptions {
	return ColorShadeOptions{Color: color}
}

// Mix a color toward white by the given weight.
type ColorTintOptions struct {
	// The input color.
	Color osb.Color4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
	// The tint weight (default `0.5`).
	Weight *float64
}

// NewColorTintOptions creates ColorTintOptions with its required fields populated.
func NewColorTintOptions(color osb.Color4) ColorTintOptions {
	return ColorTintOptions{Color: color}
}

// Convert a color to an (x, y, z, w) tuple in the chosen color space.
type ColorToSpaceOptions struct {
	// The input color.
	Color osb.Color4
	// The color space (default `rgb`).
	Space *osb.ColorSpace
}

// NewColorToSpaceOptions creates ColorToSpaceOptions with its required fields populated.
func NewColorToSpaceOptions(color osb.Color4) ColorToSpaceOptions {
	return ColorToSpaceOptions{Color: color}
}

// Decrease a color's alpha channel by the given amount.
type ColorTransparentizeOptions struct {
	// The operation amount.
	Amount float64
	// The input color.
	Color osb.Color4
}

// NewColorTransparentizeOptions creates ColorTransparentizeOptions with its required fields populated.
func NewColorTransparentizeOptions(amount float64, color osb.Color4) ColorTransparentizeOptions {
	return ColorTransparentizeOptions{Amount: amount, Color: color}
}

// Return a color with its alpha channel set to the given value.
type ColorWithAlphaOptions struct {
	// The target alpha.
	Alpha float64
	// The input color.
	Color osb.Color4
}

// NewColorWithAlphaOptions creates ColorWithAlphaOptions with its required fields populated.
func NewColorWithAlphaOptions(alpha float64, color osb.Color4) ColorWithAlphaOptions {
	return ColorWithAlphaOptions{Alpha: alpha, Color: color}
}

// Snap command times to a beat grid and quantize scalar values to a step.
type CommandAlignCommandsOptions struct {
	// The beat duration.
	Beat *float64
	// The input commands.
	Commands []osb.StoryboardCommand
	// The alignment offset.
	Offset *float64
	// The alignment subdivision.
	Subdivision *int32
	// The value quantization step.
	ValueStep *float64
}

// NewCommandAlignCommandsOptions creates CommandAlignCommandsOptions with its required fields populated.
func NewCommandAlignCommandsOptions(commands []osb.StoryboardCommand) CommandAlignCommandsOptions {
	return CommandAlignCommandsOptions{Commands: commands}
}

// Re-ease command spans using a cubic-bezier control curve.
type CommandApplyBezierOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The command kind.
	Kind osb.StoryboardCommandKind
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
func NewCommandApplyBezierOptions(commands []osb.StoryboardCommand, kind osb.StoryboardCommandKind, x1 float64, x2 float64, y1 float64, y2 float64) CommandApplyBezierOptions {
	return CommandApplyBezierOptions{Commands: commands, Kind: kind, X1: x1, X2: x2, Y1: y1, Y2: y2}
}

// Re-ease command spans using the requested easing function.
type CommandApplyEasingOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The easing function.
	Easing osb.EasingValue
	// The command kind.
	Kind osb.StoryboardCommandKind
	// The sample count.
	Samples *int32
}

// NewCommandApplyEasingOptions creates CommandApplyEasingOptions with its required fields populated.
func NewCommandApplyEasingOptions(commands []osb.StoryboardCommand, easing osb.EasingValue, kind osb.StoryboardCommandKind) CommandApplyEasingOptions {
	return CommandApplyEasingOptions{Commands: commands, Easing: easing, Kind: kind}
}

// Clone a command set several times, shifting each copy by an offset in milliseconds.
type CommandDuplicateCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The duplication count.
	Count *int32
	// The duplication time offset.
	Offset *float64
}

// NewCommandDuplicateCommandsOptions creates CommandDuplicateCommandsOptions with its required fields populated.
func NewCommandDuplicateCommandsOptions(commands []osb.StoryboardCommand) CommandDuplicateCommandsOptions {
	return CommandDuplicateCommandsOptions{Commands: commands}
}

// Keep only commands matching the kind or time range.
type CommandFilterCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The range end.
	End *float64
	// A command kind filter.
	Kind *osb.StoryboardCommandKind
	// The range start.
	Start *float64
}

// NewCommandFilterCommandsOptions creates CommandFilterCommandsOptions with its required fields populated.
func NewCommandFilterCommandsOptions(commands []osb.StoryboardCommand) CommandFilterCommandsOptions {
	return CommandFilterCommandsOptions{Commands: commands}
}

// Collapse commands to a single constant span using the chosen flatten mode.
type CommandFlattenCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// A command kind filter.
	Kind *osb.StoryboardCommandKind
	// The flatten mode.
	Mode *osb.FlattenMode
	// The constant value when `mode` is `value`.
	Value *float64
}

// NewCommandFlattenCommandsOptions creates CommandFlattenCommandsOptions with its required fields populated.
func NewCommandFlattenCommandsOptions(commands []osb.StoryboardCommand) CommandFlattenCommandsOptions {
	return CommandFlattenCommandsOptions{Commands: commands}
}

// Map scalar command values through a scale and offset transform.
type CommandMapCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The value offset.
	ValueOffset *float64
	// The value scale.
	ValueScale *float64
}

// NewCommandMapCommandsOptions creates CommandMapCommandsOptions with its required fields populated.
func NewCommandMapCommandsOptions(commands []osb.StoryboardCommand) CommandMapCommandsOptions {
	return CommandMapCommandsOptions{Commands: commands}
}

// Merge adjacent continuous commands of the same kind within a tolerance.
type CommandMergeCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The merge tolerance.
	Tolerance *float64
}

// NewCommandMergeCommandsOptions creates CommandMergeCommandsOptions with its required fields populated.
func NewCommandMergeCommandsOptions(commands []osb.StoryboardCommand) CommandMergeCommandsOptions {
	return CommandMergeCommandsOptions{Commands: commands}
}

// Round command times and scalar values to the requested steps.
type CommandQuantizeCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The time quantization step.
	TimeStep *float64
	// The value quantization step.
	ValueStep *float64
}

// NewCommandQuantizeCommandsOptions creates CommandQuantizeCommandsOptions with its required fields populated.
func NewCommandQuantizeCommandsOptions(commands []osb.StoryboardCommand) CommandQuantizeCommandsOptions {
	return CommandQuantizeCommandsOptions{Commands: commands}
}

// Add seeded jitter to command endpoint values within a range.
type CommandRandomizeCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The randomization maximum.
	Max *float64
	// The randomization minimum.
	Min *float64
	// The deterministic randomization seed.
	Seed *int64
}

// NewCommandRandomizeCommandsOptions creates CommandRandomizeCommandsOptions with its required fields populated.
func NewCommandRandomizeCommandsOptions(commands []osb.StoryboardCommand) CommandRandomizeCommandsOptions {
	return CommandRandomizeCommandsOptions{Commands: commands}
}

// Remove commands matching the kind or time range.
type CommandRemoveCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The range end.
	End *float64
	// A command kind filter.
	Kind *osb.StoryboardCommandKind
	// The range start.
	Start *float64
}

// NewCommandRemoveCommandsOptions creates CommandRemoveCommandsOptions with its required fields populated.
func NewCommandRemoveCommandsOptions(commands []osb.StoryboardCommand) CommandRemoveCommandsOptions {
	return CommandRemoveCommandsOptions{Commands: commands}
}

// A sprite command with typed endpoint values.
type CommandOptions struct {
	// The easing function or custom cubic-bezier curve.
	Easing *osb.EasingValue
	// The typed end value (scalar, point, color or parameter).
	End *osb.CommandValue
	// The command end time in milliseconds.
	EndTime float64
	// The command kind.
	Kind osb.CommandRequestKind
	// The parameter kind for a `parameter` command.
	Parameter *osb.ParameterType
	// The typed start value (scalar, point, color or parameter).
	Start *osb.CommandValue
	// The command start time in milliseconds.
	StartTime float64
}

// NewCommandOptions creates CommandOptions with its required fields populated.
func NewCommandOptions(kind osb.CommandRequestKind, startTime float64, endTime float64) CommandOptions {
	return CommandOptions{Kind: kind, StartTime: startTime, EndTime: endTime}
}

// Reverse command order and values in time about a span.
type CommandReverseCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The range end.
	End float64
	// The range start.
	Start float64
}

// NewCommandReverseCommandsOptions creates CommandReverseCommandsOptions with its required fields populated.
func NewCommandReverseCommandsOptions(commands []osb.StoryboardCommand, end float64, start float64) CommandReverseCommandsOptions {
	return CommandReverseCommandsOptions{Commands: commands, End: end, Start: start}
}

// Scale command times about an anchor by a factor.
type CommandScaleCommandsOptions struct {
	// The scaling anchor time.
	Anchor *float64
	// The input commands.
	Commands []osb.StoryboardCommand
	// The scaling factor.
	Factor float64
}

// NewCommandScaleCommandsOptions creates CommandScaleCommandsOptions with its required fields populated.
func NewCommandScaleCommandsOptions(commands []osb.StoryboardCommand, factor float64) CommandScaleCommandsOptions {
	return CommandScaleCommandsOptions{Commands: commands, Factor: factor}
}

// Select commands matching a kind and/or time range without mutating the input.
type CommandSelectCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The range end.
	End *float64
	// A command kind filter.
	Kind *osb.StoryboardCommandKind
	// The range start.
	Start *float64
}

// NewCommandSelectCommandsOptions creates CommandSelectCommandsOptions with its required fields populated.
func NewCommandSelectCommandsOptions(commands []osb.StoryboardCommand) CommandSelectCommandsOptions {
	return CommandSelectCommandsOptions{Commands: commands}
}

// Set the easing function on every command in the set.
type CommandSetEasingOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The easing function.
	Easing osb.EasingValue
}

// NewCommandSetEasingOptions creates CommandSetEasingOptions with its required fields populated.
func NewCommandSetEasingOptions(commands []osb.StoryboardCommand, easing osb.EasingValue) CommandSetEasingOptions {
	return CommandSetEasingOptions{Commands: commands, Easing: easing}
}

// Shift every command's start and end time by a delta in milliseconds.
type CommandShiftCommandsOptions struct {
	// The input commands.
	Commands []osb.StoryboardCommand
	// The shift delta.
	Delta float64
}

// NewCommandShiftCommandsOptions creates CommandShiftCommandsOptions with its required fields populated.
func NewCommandShiftCommandsOptions(commands []osb.StoryboardCommand, delta float64) CommandShiftCommandsOptions {
	return CommandShiftCommandsOptions{Commands: commands, Delta: delta}
}

// Split commands spanning a time into two linear pieces.
type CommandSplitCommandsOptions struct {
	// The split time.
	At float64
	// The input commands.
	Commands []osb.StoryboardCommand
}

// NewCommandSplitCommandsOptions creates CommandSplitCommandsOptions with its required fields populated.
func NewCommandSplitCommandsOptions(at float64, commands []osb.StoryboardCommand) CommandSplitCommandsOptions {
	return CommandSplitCommandsOptions{At: at, Commands: commands}
}

// A control-point update request.
type ControlPointConfigureOptions struct {
	// Whether kiai time is active.
	IsKiai *bool
	// The point's start time in milliseconds.
	Time *float64
	// The default sample volume.
	Volume *float64
}

// A `ControlPoint` create request.
type ControlPointCreateOptions struct {
	// Beat duration in milliseconds.
	BeatDuration *float64
	// Beats per measure.
	BeatPerMeasure *int32
	// The custom sample-set index.
	CustomSampleSet *int32
	// The osu! effect flags bitfield.
	EffectFlags *int32
	// Whether kiai time is active.
	IsKiai *bool
	// Whether the first bar line is omitted.
	OmitFirstBarLine *bool
	// The sample set.
	SampleSet *osb.SampleSet
	// Slider velocity multiplier.
	SpeedMultiplier *float64
	// The point's start time in milliseconds.
	Time *float64
	// Whether this is a red line.
	TimingChange *bool
	// The default sample volume.
	Volume *float64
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
	LoopType osb.OsbLoopType
	// The sprite anchor origin.
	Origin osb.OsbOrigin
	// The texture path (relative to the mapset).
	Path string
	// The initial position.
	Position osb.Vector2
}

// NewCreateAnimationOptions creates CreateAnimationOptions with its required fields populated.
func NewCreateAnimationOptions(path string, frames int32, frameDelay float64, loopType osb.OsbLoopType, origin osb.OsbOrigin, position osb.Vector2) CreateAnimationOptions {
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
	Origin osb.OsbOrigin
	// The texture path (relative to the mapset).
	Path string
	// The initial position; omitted means the sprite's default.
	Position *osb.Vector2
}

// NewCreateSpriteOptions creates CreateSpriteOptions with its required fields populated.
func NewCreateSpriteOptions(path string, origin osb.OsbOrigin) CreateSpriteOptions {
	return CreateSpriteOptions{Path: path, Origin: origin}
}

// A curve hit-test request.
type CurveDistanceOptions struct {
	// The curve.
	Curve osb.CurveSpec
	// The query point.
	Point osb.Vector2
}

// NewCurveDistanceOptions creates CurveDistanceOptions with its required fields populated.
func NewCurveDistanceOptions(curve osb.CurveSpec, point osb.Vector2) CurveDistanceOptions {
	return CurveDistanceOptions{Curve: curve, Point: point}
}

// A curve offset request.
type CurveOffsetOptions struct {
	// The curve.
	Curve osb.CurveSpec
	// The signed offset along the curve's local normal.
	Distance float64
}

// NewCurveOffsetOptions creates CurveOffsetOptions with its required fields populated.
func NewCurveOffsetOptions(curve osb.CurveSpec, distance float64) CurveOffsetOptions {
	return CurveOffsetOptions{Curve: curve, Distance: distance}
}

// A curve query at a parametric or arc-length position.
type CurvePointOptions struct {
	// Sample by arc length instead of the raw parameter (default `false`).
	ByArcLength *bool
	// The curve.
	Curve osb.CurveSpec
	// The position in `0.0..=1.0`.
	T float64
}

// NewCurvePointOptions creates CurvePointOptions with its required fields populated.
func NewCurvePointOptions(curve osb.CurveSpec, t float64) CurvePointOptions {
	return CurvePointOptions{Curve: curve, T: t}
}

// A curve query.
type CurveOptions struct {
	// The curve.
	Curve osb.CurveSpec
}

// NewCurveOptions creates CurveOptions with its required fields populated.
func NewCurveOptions(curve osb.CurveSpec) CurveOptions {
	return CurveOptions{Curve: curve}
}

// A curve sampling request.
type CurveSampleOptions struct {
	// Sample by arc length instead of the raw parameter (default `false`).
	ByArcLength *bool
	// The number of points to sample.
	Count int32
	// The curve.
	Curve osb.CurveSpec
}

// NewCurveSampleOptions creates CurveSampleOptions with its required fields populated.
func NewCurveSampleOptions(count int32, curve osb.CurveSpec) CurveSampleOptions {
	return CurveSampleOptions{Count: count, Curve: curve}
}

// A diagnostics request for the beatmap model.
type DiagnoseBeatmapOptions struct {
	// The beatmap model.
	Beatmap osb.Beatmap
}

// NewDiagnoseBeatmapOptions creates DiagnoseBeatmapOptions with its required fields populated.
func NewDiagnoseBeatmapOptions(beatmap osb.Beatmap) DiagnoseBeatmapOptions {
	return DiagnoseBeatmapOptions{Beatmap: beatmap}
}

// A diagnostics request for the storyboard model.
type DiagnoseStoryboardOptions struct {
	// The storyboard model.
	Storyboard osb.Storyboard
}

// NewDiagnoseStoryboardOptions creates DiagnoseStoryboardOptions with its required fields populated.
func NewDiagnoseStoryboardOptions(storyboard osb.Storyboard) DiagnoseStoryboardOptions {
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
	Easing osb.OsbEasing
	// The normalized time.
	T float64
}

// NewEasingAmplifyEasingOptions creates EasingAmplifyEasingOptions with its required fields populated.
func NewEasingAmplifyEasingOptions(amount float64, easing osb.OsbEasing, t float64) EasingAmplifyEasingOptions {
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
	A osb.OsbEasing
	// The blend amount (default `0.5`).
	Amount *float64
	// The second easing.
	B osb.OsbEasing
	// The normalized time.
	T float64
}

// NewEasingBlendEasingOptions creates EasingBlendEasingOptions with its required fields populated.
func NewEasingBlendEasingOptions(a osb.OsbEasing, b osb.OsbEasing, t float64) EasingBlendEasingOptions {
	return EasingBlendEasingOptions{A: a, B: b, T: t}
}

// Compose two easing functions as outer(inner(t)).
type EasingComposeEasingOptions struct {
	// The inner easing.
	Inner osb.OsbEasing
	// The outer easing.
	Outer osb.OsbEasing
	// The normalized time.
	T float64
}

// NewEasingComposeEasingOptions creates EasingComposeEasingOptions with its required fields populated.
func NewEasingComposeEasingOptions(inner osb.OsbEasing, outer osb.OsbEasing, t float64) EasingComposeEasingOptions {
	return EasingComposeEasingOptions{Inner: inner, Outer: outer, T: t}
}

// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
type EasingMirrorEasingOptions struct {
	// The easing function.
	Easing osb.OsbEasing
	// The normalized time.
	T float64
}

// NewEasingMirrorEasingOptions creates EasingMirrorEasingOptions with its required fields populated.
func NewEasingMirrorEasingOptions(easing osb.OsbEasing, t float64) EasingMirrorEasingOptions {
	return EasingMirrorEasingOptions{Easing: easing, T: t}
}

// Run an easing forward over the first half and backward over the second.
type EasingPingPongEasingOptions struct {
	// The easing function.
	Easing osb.OsbEasing
	// The normalized time.
	T float64
}

// NewEasingPingPongEasingOptions creates EasingPingPongEasingOptions with its required fields populated.
func NewEasingPingPongEasingOptions(easing osb.OsbEasing, t float64) EasingPingPongEasingOptions {
	return EasingPingPongEasingOptions{Easing: easing, T: t}
}

// Evaluate a piecewise easing remap defined by segments.
type EasingRemapEasingOptions struct {
	// The piecewise remap segments.
	Segments []osb.EasingSegment
	// The normalized time.
	T float64
}

// NewEasingRemapEasingOptions creates EasingRemapEasingOptions with its required fields populated.
func NewEasingRemapEasingOptions(segments []osb.EasingSegment, t float64) EasingRemapEasingOptions {
	return EasingRemapEasingOptions{Segments: segments, T: t}
}

// Tile an easing function a number of times across normalized time.
type EasingRepeatEasingOptions struct {
	// The repeat count (default `2`).
	Count *int32
	// The easing function.
	Easing osb.OsbEasing
	// The normalized time.
	T float64
}

// NewEasingRepeatEasingOptions creates EasingRepeatEasingOptions with its required fields populated.
func NewEasingRepeatEasingOptions(easing osb.OsbEasing, t float64) EasingRepeatEasingOptions {
	return EasingRepeatEasingOptions{Easing: easing, T: t}
}

// Time-reverse an easing function while keeping the endpoints fixed.
type EasingReverseEasingOptions struct {
	// The easing function.
	Easing osb.OsbEasing
	// The normalized time.
	T float64
}

// NewEasingReverseEasingOptions creates EasingReverseEasingOptions with its required fields populated.
func NewEasingReverseEasingOptions(easing osb.OsbEasing, t float64) EasingReverseEasingOptions {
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
	Easing osb.OsbEasing
}

// NewEasingSampleEasingOptions creates EasingSampleEasingOptions with its required fields populated.
func NewEasingSampleEasingOptions(easing osb.OsbEasing) EasingSampleEasingOptions {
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
	Easing osb.OsbEasing
	// The remap range start.
	From float64
	// The normalized time.
	T float64
	// The remap range end.
	To float64
}

// NewEasingStretchEasingOptions creates EasingStretchEasingOptions with its required fields populated.
func NewEasingStretchEasingOptions(easing osb.OsbEasing, from float64, t float64, to float64) EasingStretchEasingOptions {
	return EasingStretchEasingOptions{Easing: easing, From: from, T: t, To: to}
}

// A named-or-custom easing evaluation request.
type EasingValueOptions struct {
	// The easing function or custom cubic-bezier curve.
	Easing *osb.EasingValue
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
	Center osb.Vector2
	// The number of points (default `64`).
	Count *int32
	// The horizontal radius.
	RadiusX float64
	// The vertical radius.
	RadiusY float64
}

// NewEllipseOptions creates EllipseOptions with its required fields populated.
func NewEllipseOptions(center osb.Vector2, radiusX float64, radiusY float64) EllipseOptions {
	return EllipseOptions{Center: center, RadiusX: radiusX, RadiusY: radiusY}
}

// An image-sequence encoding request (frames -> video).
type EncodeVideoOptions struct {
	// The video codec (default `libx264`).
	Codec *osb.VideoCodec
	// The constant-rate-factor quality (`0`-`51`; lower is better).
	Crf *int32
	// The frame rate.
	Fps float64
	// The input filename pattern (e.g. `frames/frame_%04d.png`).
	InputPattern string
	// The output video path.
	Output string
	// The output pixel format (default `yuv420p`).
	PixelFormat *osb.PixelFormat
}

// NewEncodeVideoOptions creates EncodeVideoOptions with its required fields populated.
func NewEncodeVideoOptions(inputPattern string, output string, fps float64) EncodeVideoOptions {
	return EncodeVideoOptions{InputPattern: inputPattern, Output: output, Fps: fps}
}

// A direct `.osb` export request from raw text.
type ExportOsbOptions struct {
	// Optional writer/export settings.
	ExportSettings *osb.ExportSettings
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
	Beatmap osb.Beatmap
}

// NewExportOsuOptions creates ExportOsuOptions with its required fields populated.
func NewExportOsuOptions(beatmap osb.Beatmap) ExportOsuOptions {
	return ExportOsuOptions{Beatmap: beatmap}
}

// A direct `.osb` export request from a storyboard model.
type ExportStoryboardOptions struct {
	// Optional writer/export settings.
	ExportSettings *osb.ExportSettings
	// The storyboard model to export.
	Storyboard osb.Storyboard
}

// NewExportStoryboardOptions creates ExportStoryboardOptions with its required fields populated.
func NewExportStoryboardOptions(storyboard osb.Storyboard) ExportStoryboardOptions {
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
	PixelFormat *osb.PixelFormat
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
	Easing *osb.OsbEasing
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
	Points []osb.Vector2
	// The maximum allowed deviation.
	Tolerance float64
}

// NewFitOptions creates FitOptions with its required fields populated.
func NewFitOptions(points []osb.Vector2, tolerance float64) FitOptions {
	return FitOptions{Points: points, Tolerance: tolerance}
}

// A generator runtime difficulty assignment request.
type GeneratorAssignDifficultyOptions struct {
	// The `.osu` beatmap difficulty to assign.
	Beatmap osb.Beatmap
	// The target mapset name (defaults to the active mapset).
	Mapset *string
	// Whether to activate the difficulty (default `true`).
	Select *bool
	// The target timeline index (defaults to the active timeline).
	Timeline *int32
}

// NewGeneratorAssignDifficultyOptions creates GeneratorAssignDifficultyOptions with its required fields populated.
func NewGeneratorAssignDifficultyOptions(beatmap osb.Beatmap) GeneratorAssignDifficultyOptions {
	return GeneratorAssignDifficultyOptions{Beatmap: beatmap}
}

// A generator runtime mapset assignment request.
type GeneratorAssignMapsetOptions struct {
	// The mapset to assign.
	Mapset osb.Mapset
	// Whether to activate the mapset (default `true`).
	Select *bool
	// The target timeline index (defaults to the active timeline).
	Timeline *int32
}

// NewGeneratorAssignMapsetOptions creates GeneratorAssignMapsetOptions with its required fields populated.
func NewGeneratorAssignMapsetOptions(mapset osb.Mapset) GeneratorAssignMapsetOptions {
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
	Kind *osb.Camera3dKind
	// An optional camera name for generator lookups.
	Name *string
}

// Configure generator context paths and metadata.
type GeneratorContextOptions struct {
	// The script base identifier.
	BaseName *string
	// The filesystem context (`native` or `memory`; default `native`).
	Filesystem *osb.FilesystemContext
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
	Easing *osb.OsbEasing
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
	Origin osb.OsbOrigin
	// The sprite width.
	Width float64
}

// NewGetOriginVectorOptions creates GetOriginVectorOptions with its required fields populated.
func NewGetOriginVectorOptions(origin osb.OsbOrigin, width float64, height float64) GetOriginVectorOptions {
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
	Bounds *osb.Box2
	// An additional origin offset in texture pixels.
	OriginOffset *osb.Vector2
	// The group bitmap size in pixels.
	Size osb.Vector2
	// The sample time in milliseconds.
	Time float64
}

// NewGroupBoundsOptions creates GroupBoundsOptions with its required fields populated.
func NewGroupBoundsOptions(size osb.Vector2, time float64) GroupBoundsOptions {
	return GroupBoundsOptions{Size: size, Time: time}
}

// Move a group to another osu! layer (`ChangePosition`).
type GroupChangePositionOptions struct {
	// The destination osu! layer.
	OsbLayer osb.OsbLayer
}

// NewGroupChangePositionOptions creates GroupChangePositionOptions with its required fields populated.
func NewGroupChangePositionOptions(osbLayer osb.OsbLayer) GroupChangePositionOptions {
	return GroupChangePositionOptions{OsbLayer: osbLayer}
}

// Clear commands of one kind on a group, optionally within a time range.
type GroupClearCommandsOptions struct {
	// Split/trim overlapping commands at the cut boundaries (default `true`).
	CleanCut *bool
	// The range start in milliseconds (unbounded when omitted).
	FromTime *float64
	// The command kind to clear.
	Kind osb.StoryboardCommandKind
	// The range end in milliseconds (unbounded when omitted).
	ToTime *float64
}

// NewGroupClearCommandsOptions creates GroupClearCommandsOptions with its required fields populated.
func NewGroupClearCommandsOptions(kind osb.StoryboardCommandKind) GroupClearCommandsOptions {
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
	// The easing function or custom cubic-bezier curve.
	Easing *osb.EasingValue
	// The typed end value (scalar, point, color or parameter).
	End *osb.CommandValue
	// The command end time in milliseconds.
	EndTime float64
	// The command kind.
	Kind osb.CommandRequestKind
	// The parameter kind for a `parameter` command.
	Parameter *osb.ParameterType
	// The typed start value (scalar, point, color or parameter).
	Start *osb.CommandValue
	// The command start time in milliseconds.
	StartTime float64
}

// NewGroupCommandOptions creates GroupCommandOptions with its required fields populated.
func NewGroupCommandOptions(kind osb.CommandRequestKind, startTime float64, endTime float64) GroupCommandOptions {
	return GroupCommandOptions{Kind: kind, StartTime: startTime, EndTime: endTime}
}

// Update a group's initial transform state.
type GroupInitialStateOptions struct {
	// The new initial additive flag.
	Additive *bool
	// The new initial origin anchor offset.
	Anchor *osb.Vector2
	// The new initial color tint.
	Color *osb.Color4
	// The new initial horizontal-flip flag.
	FlipH *bool
	// The new initial vertical-flip flag.
	FlipV *bool
	// The new initial opacity in `0..=1`.
	Opacity *float64
	// The new initial position.
	Position *osb.Vector2
	// The new initial rotation in radians.
	Rotation *float64
	// The new initial scale.
	Scale *osb.Vector2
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
	Options osb.ImageOptions
	// The output file path (its extension selects the format).
	Output string
	// The input file path.
	Path string
}

// NewImageProcessOptions creates ImageProcessOptions with its required fields populated.
func NewImageProcessOptions(options osb.ImageOptions, output string, path string) ImageProcessOptions {
	return ImageProcessOptions{Options: options, Output: output, Path: path}
}

// Whether a rotated sprite's bounding box intersects the widescreen
// storyboard area.
type InScreenBoundsOptions struct {
	// The anchor offset (from `GetOriginVector`).
	Origin osb.Vector2
	// The sprite centre position.
	Position osb.Vector2
	// The rotation in radians.
	Rotation float64
	// The sprite size.
	Size osb.Vector2
}

// NewInScreenBoundsOptions creates InScreenBoundsOptions with its required fields populated.
func NewInScreenBoundsOptions(position osb.Vector2, size osb.Vector2, rotation float64, origin osb.Vector2) InScreenBoundsOptions {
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
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The alignment offset.
	Offset *float64
	// The alignment subdivision.
	Subdivision *int32
}

// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
type KeyframeEaseKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The easing function.
	Easing osb.EasingValue
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The sample count.
	Samples *int32
}

// NewKeyframeEaseKeyframesOptions creates KeyframeEaseKeyframesOptions with its required fields populated.
func NewKeyframeEaseKeyframesOptions(easing osb.EasingValue) KeyframeEaseKeyframesOptions {
	return KeyframeEaseKeyframesOptions{Easing: easing}
}

// Collapse a keyframe channel to a constant value using the chosen mode.
type KeyframeFlattenOptions struct {
	// The channel axis.
	Axis *osb.ChannelAxis
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The flatten mode.
	Mode *osb.FlattenMode
	// The constant value when `mode` is `value`.
	Value *float64
}

// Repeat a keyframe channel several times, optionally ping-ponging copies.
type KeyframeLoopKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The repeat count.
	Count *int32
	// The range end time.
	End *float64
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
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
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The second keyframe channel.
	Other osb.Channel2d
}

// NewKeyframeMergeKeyframesOptions creates KeyframeMergeKeyframesOptions with its required fields populated.
func NewKeyframeMergeKeyframesOptions(other osb.Channel2d) KeyframeMergeKeyframesOptions {
	return KeyframeMergeKeyframesOptions{Other: other}
}

// Reflect keyframe values about a pivot value.
type KeyframeMirrorOptions struct {
	// The channel axis.
	Axis *osb.ChannelAxis
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The mirror pivot value.
	Pivot *float64
}

// Offset keyframe values by a scalar delta or a delta channel.
type KeyframeOffsetKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The offset delta.
	Delta *float64
	// A delta channel for offsetting.
	DeltaChannel *osb.Channel2d
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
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
	Axis *osb.ChannelAxis
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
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
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The repeat count.
	Count *int32
	// The range end time.
	End *float64
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// Whether repeats ping-pong.
	PingPong *bool
	// The range start time.
	Start *float64
}

// Resample a keyframe channel to a fixed time step or sample count.
type KeyframeResampleKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The sample count.
	Count *int32
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The sample step.
	Step *float64
}

// Reverse keyframe timing within a time range while preserving values.
type KeyframeReverseKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The range end time.
	End *float64
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The range start time.
	Start *float64
}

// Multiply keyframe values by a scaling factor.
type KeyframeScaleKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The scaling factor.
	Factor float64
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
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
	Max *osb.Vector4
	// The minimum corner.
	Min *osb.Vector4
	// The deterministic randomization seed.
	Seed *int64
	// The scatter spread.
	Spread *float64
}

// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
type KeyframeSimplifyKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The decimal precision.
	Decimals *int32
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
	// The simplification tolerance.
	Tolerance *float64
}

// Smooth keyframe values with a moving-average window.
type KeyframeSmoothKeyframesOptions struct {
	// The keyframe channel to transform.
	Channel *osb.Channel2d
	// A command list to transform through its keyframe channel.
	Commands []osb.StoryboardCommand
	// The command kind for command-based transforms.
	Kind *osb.StoryboardCommandKind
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
	OsbLayer *osb.OsbLayer
}

// Update a 2D line's state, flags and geometry.
type Line2dConfigureOptions struct {
	// Whether the sprite starts additive.
	Additive *bool
	// The initial anchor offset.
	Anchor *osb.Vector2
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The initial tint color.
	Color *osb.Color4
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// The line end channel.
	End *osb.Channel2d
	// Whether the object is excluded from output.
	Exclude *bool
	// Whether the object starts horizontally flipped.
	FlipH *bool
	// Whether the object starts vertically flipped.
	FlipV *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
	// The initial opacity in `0..=1`.
	Opacity *float64
	// The sprite anchor origin.
	Origin *osb.OsbOrigin
	// The initial position.
	Position *osb.Vector2
	// The initial rotation in radians.
	Rotation *float64
	// The initial scale.
	Scale *osb.Vector2
	// The line start channel.
	Start *osb.Channel2d
	// The sprite texture path.
	TexturePath *string
	// The line thickness channel.
	Thickness *osb.Channel2d
}

// Create a 2D line node referencing a line texture with optional origin and bitmap size.
type Line2dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// An optional line node name for generator lookups.
	Name *string
	// The line anchor origin.
	Origin *osb.OsbOrigin
	// The line texture path.
	TexturePath string
}

// NewLine2dCreateOptions creates Line2dCreateOptions with its required fields populated.
func NewLine2dCreateOptions(texturePath string) Line2dCreateOptions {
	return Line2dCreateOptions{TexturePath: texturePath}
}

// Update a 3D line's state, flags and geometry.
type Line3dConfigureOptions struct {
	// Whether the sprite starts additive.
	Additive *bool
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The extended-line cap overlap.
	CapOverlap *float64
	// The optional extended-line cap sprite.
	CapSprite *string
	// The initial tint color.
	Color *osb.Color4
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// The object dimensions.
	Dimensions *osb.Vector3
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// The extended-line edge overlap.
	EdgeOverlap *float64
	// The optional extended-line edge sprite.
	EdgeSprite *string
	// Whether the extended-line end cap is enabled.
	EnableEndCap *bool
	// Whether the extended-line start cap is enabled.
	EnableStartCap *bool
	// The line end keyframes.
	End []osb.Keyframe3
	// Extended-line end thickness keyframes.
	EndThickness []osb.Keyframe1
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
	// The initial opacity in `0..=1`.
	Opacity *float64
	// The orientation quaternion.
	Orientation *osb.Vector4
	// Whether extended-line caps rotate with the line direction.
	OrientedCaps *bool
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The local pivot.
	Pivot *osb.Vector3
	// The initial position.
	Position *osb.Vector3
	// The initial rotation.
	Rotation *osb.Vector3
	// The independent X rotation.
	RotationX *float64
	// The independent Y rotation.
	RotationY *float64
	// The independent Z rotation.
	RotationZ *float64
	// The initial scale.
	Scale *osb.Vector3
	// The child ordering strategy.
	Sorter *osb.SorterType
	// The sort key used by index sorters.
	SortIndex *float64
	// The line start keyframes.
	Start []osb.Keyframe3
	// Extended-line start thickness keyframes.
	StartThickness []osb.Keyframe1
	// The texture path.
	TexturePath *string
	// The line thickness keyframes.
	Thickness []osb.Keyframe1
	// The painter's-algorithm depth.
	ZDepth *float64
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
	A1 osb.Vector2
	// The first segment's end.
	A2 osb.Vector2
	// The second segment's start.
	B1 osb.Vector2
	// The second segment's end.
	B2 osb.Vector2
}

// NewLineIntersectOptions creates LineIntersectOptions with its required fields populated.
func NewLineIntersectOptions(a1 osb.Vector2, a2 osb.Vector2, b1 osb.Vector2, b2 osb.Vector2) LineIntersectOptions {
	return LineIntersectOptions{A1: a1, A2: a2, B1: b1, B2: b2}
}

// Detect a repeating loop period in a channel or sample sequence.
type LoopDetectOptions struct {
	// Maximum candidate period.
	MaxPeriod float64
	// Minimum candidate period.
	MinPeriod float64
	// The sampled signal.
	Samples []osb.LoopSample
	// Maximum allowed mismatch.
	Tolerance float64
}

// NewLoopDetectOptions creates LoopDetectOptions with its required fields populated.
func NewLoopDetectOptions(maxPeriod float64, minPeriod float64, samples []osb.LoopSample, tolerance float64) LoopDetectOptions {
	return LoopDetectOptions{MaxPeriod: maxPeriod, MinPeriod: minPeriod, Samples: samples, Tolerance: tolerance}
}

// Return the absolute value.
type MathAbsOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathAbsOptions creates MathAbsOptions with its required fields populated.
func NewMathAbsOptions(value float64) MathAbsOptions {
	return MathAbsOptions{Value: value}
}

// Return the arccosine in radians.
type MathAcosOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathAcosOptions creates MathAcosOptions with its required fields populated.
func NewMathAcosOptions(value float64) MathAcosOptions {
	return MathAcosOptions{Value: value}
}

// Return the arcsine in radians.
type MathAsinOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathAsinOptions creates MathAsinOptions with its required fields populated.
func NewMathAsinOptions(value float64) MathAsinOptions {
	return MathAsinOptions{Value: value}
}

// Return the four-quadrant arctangent of `y / x`.
type MathAtan2Options struct {
	// The denominator (X coordinate).
	X float64
	// The numerator (Y coordinate).
	Y float64
}

// NewMathAtan2Options creates MathAtan2Options with its required fields populated.
func NewMathAtan2Options(y float64, x float64) MathAtan2Options {
	return MathAtan2Options{Y: y, X: x}
}

// Return the arctangent in radians.
type MathAtanOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathAtanOptions creates MathAtanOptions with its required fields populated.
func NewMathAtanOptions(value float64) MathAtanOptions {
	return MathAtanOptions{Value: value}
}

// Return the center point of a 2D bounding box.
type MathBoxCenterOptions struct {
	// The input box.
	Value osb.Box2
}

// NewMathBoxCenterOptions creates MathBoxCenterOptions with its required fields populated.
func NewMathBoxCenterOptions(value osb.Box2) MathBoxCenterOptions {
	return MathBoxCenterOptions{Value: value}
}

// Return whether a point lies inside or on a 2D bounding box.
type MathBoxContainsOptions struct {
	// The point to test.
	Point osb.Vector2
	// The input box.
	Value osb.Box2
}

// NewMathBoxContainsOptions creates MathBoxContainsOptions with its required fields populated.
func NewMathBoxContainsOptions(point osb.Vector2, value osb.Box2) MathBoxContainsOptions {
	return MathBoxContainsOptions{Point: point, Value: value}
}

// Build a 2D bounding box from its center and size.
type MathBoxFromCenterSizeOptions struct {
	// The box center.
	Center osb.Vector2
	// The box width and height.
	Size osb.Vector2
}

// NewMathBoxFromCenterSizeOptions creates MathBoxFromCenterSizeOptions with its required fields populated.
func NewMathBoxFromCenterSizeOptions(center osb.Vector2, size osb.Vector2) MathBoxFromCenterSizeOptions {
	return MathBoxFromCenterSizeOptions{Center: center, Size: size}
}

// Return the width and height of a 2D bounding box as a vector.
type MathBoxSizeOptions struct {
	// The input box.
	Value osb.Box2
}

// NewMathBoxSizeOptions creates MathBoxSizeOptions with its required fields populated.
func NewMathBoxSizeOptions(value osb.Box2) MathBoxSizeOptions {
	return MathBoxSizeOptions{Value: value}
}

// Round up to the nearest integer.
type MathCeilOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathCeilOptions creates MathCeilOptions with its required fields populated.
func NewMathCeilOptions(value float64) MathCeilOptions {
	return MathCeilOptions{Value: value}
}

// Clamp a value to the interval `0.0..=1.0`.
type MathClamp01Options struct {
	// The value to clamp.
	Value float64
}

// NewMathClamp01Options creates MathClamp01Options with its required fields populated.
func NewMathClamp01Options(value float64) MathClamp01Options {
	return MathClamp01Options{Value: value}
}

// Clamp a value to the inclusive range `min..=max`.
type MathClampOptions struct {
	// The upper bound.
	Max float64
	// The lower bound.
	Min float64
	// The value to clamp.
	Value float64
}

// NewMathClampOptions creates MathClampOptions with its required fields populated.
func NewMathClampOptions(value float64, min float64, max float64) MathClampOptions {
	return MathClampOptions{Value: value, Min: min, Max: max}
}

// Build a color from hue/saturation/brightness/alpha components.
type MathColorFromHsbOptions struct {
	// The alpha.
	Alpha float64
	// The brightness.
	Brightness float64
	// The hue in turns.
	Hue float64
	// The saturation.
	Saturation float64
}

// NewMathColorFromHsbOptions creates MathColorFromHsbOptions with its required fields populated.
func NewMathColorFromHsbOptions(hue float64, saturation float64, brightness float64, alpha float64) MathColorFromHsbOptions {
	return MathColorFromHsbOptions{Hue: hue, Saturation: saturation, Brightness: brightness, Alpha: alpha}
}

// Build a color from an HSL vector `[h, s, l, a]`.
type MathColorFromHslOptions struct {
	// The hue/saturation/lightness/alpha vector.
	Hsl osb.Vector4
}

// NewMathColorFromHslOptions creates MathColorFromHslOptions with its required fields populated.
func NewMathColorFromHslOptions(hsl osb.Vector4) MathColorFromHslOptions {
	return MathColorFromHslOptions{Hsl: hsl}
}

// Linearly interpolate between two colors.
type MathColorLerpOptions struct {
	// The color at `t = 0`.
	A osb.Color4
	// The color at `t = 1`.
	B osb.Color4
	// The interpolation factor.
	T float64
}

// NewMathColorLerpOptions creates MathColorLerpOptions with its required fields populated.
func NewMathColorLerpOptions(a osb.Color4, b osb.Color4, t float64) MathColorLerpOptions {
	return MathColorLerpOptions{A: a, B: b, T: t}
}

// Multiply a color RGB channels by a factor, preserving alpha.
type MathColorMultiplyRgbOptions struct {
	// The input color.
	Color osb.Color4
	// The RGB multiplier.
	Factor float64
}

// NewMathColorMultiplyRgbOptions creates MathColorMultiplyRgbOptions with its required fields populated.
func NewMathColorMultiplyRgbOptions(color osb.Color4, factor float64) MathColorMultiplyRgbOptions {
	return MathColorMultiplyRgbOptions{Color: color, Factor: factor}
}

// Return a named color from the OpenTK palette.
type MathColorNamedOptions struct {
	// The palette color name.
	Name osb.ColorName
}

// NewMathColorNamedOptions creates MathColorNamedOptions with its required fields populated.
func NewMathColorNamedOptions(name osb.ColorName) MathColorNamedOptions {
	return MathColorNamedOptions{Name: name}
}

// Convert a color to its HSL vector `[h, s, l, a]`.
type MathColorToHslOptions struct {
	// The input color.
	Color osb.Color4
}

// NewMathColorToHslOptions creates MathColorToHslOptions with its required fields populated.
func NewMathColorToHslOptions(color osb.Color4) MathColorToHslOptions {
	return MathColorToHslOptions{Color: color}
}

// Convert a color to 8-bit RGBA channels.
type MathColorToRgba8Options struct {
	// The input color.
	Color osb.Color4
}

// NewMathColorToRgba8Options creates MathColorToRgba8Options with its required fields populated.
func NewMathColorToRgba8Options(color osb.Color4) MathColorToRgba8Options {
	return MathColorToRgba8Options{Color: color}
}

// Return the cosine of an angle in radians.
type MathCosOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathCosOptions creates MathCosOptions with its required fields populated.
func NewMathCosOptions(value float64) MathCosOptions {
	return MathCosOptions{Value: value}
}

// Convert radians to degrees.
type MathDegreesOptions struct {
	// The angle in radians.
	Radians float64
}

// NewMathDegreesOptions creates MathDegreesOptions with its required fields populated.
func NewMathDegreesOptions(radians float64) MathDegreesOptions {
	return MathDegreesOptions{Radians: radians}
}

// Return `e` raised to the value.
type MathExpOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathExpOptions creates MathExpOptions with its required fields populated.
func NewMathExpOptions(value float64) MathExpOptions {
	return MathExpOptions{Value: value}
}

// Round down to the nearest integer.
type MathFloorOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathFloorOptions creates MathFloorOptions with its required fields populated.
func NewMathFloorOptions(value float64) MathFloorOptions {
	return MathFloorOptions{Value: value}
}

// Return the Euclidean distance from the origin to the point `(a, b)`.
type MathHypotOptions struct {
	// The first leg.
	A float64
	// The second leg.
	B float64
}

// NewMathHypotOptions creates MathHypotOptions with its required fields populated.
func NewMathHypotOptions(a float64, b float64) MathHypotOptions {
	return MathHypotOptions{A: a, B: b}
}

// Linearly interpolate between two scalars by `t`.
type MathLerpOptions struct {
	// The value at `t = 0`.
	A float64
	// The value at `t = 1`.
	B float64
	// The interpolation factor.
	T float64
}

// NewMathLerpOptions creates MathLerpOptions with its required fields populated.
func NewMathLerpOptions(a float64, b float64, t float64) MathLerpOptions {
	return MathLerpOptions{A: a, B: b, T: t}
}

// Return the base-10 logarithm.
type MathLog10Options struct {
	// The scalar operand.
	Value float64
}

// NewMathLog10Options creates MathLog10Options with its required fields populated.
func NewMathLog10Options(value float64) MathLog10Options {
	return MathLog10Options{Value: value}
}

// Return the base-2 logarithm.
type MathLog2Options struct {
	// The scalar operand.
	Value float64
}

// NewMathLog2Options creates MathLog2Options with its required fields populated.
func NewMathLog2Options(value float64) MathLog2Options {
	return MathLog2Options{Value: value}
}

// Return the natural logarithm.
type MathLogOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathLogOptions creates MathLogOptions with its required fields populated.
func NewMathLogOptions(value float64) MathLogOptions {
	return MathLogOptions{Value: value}
}

// Remap a value from one range to another.
type MathMapRangeOptions struct {
	// The input range end.
	InMax float64
	// The input range start.
	InMin float64
	// The output value at `inMax`.
	OutMax float64
	// The output value at `inMin`.
	OutMin float64
	// The value to remap.
	Value float64
}

// NewMathMapRangeOptions creates MathMapRangeOptions with its required fields populated.
func NewMathMapRangeOptions(value float64, inMin float64, inMax float64, outMin float64, outMax float64) MathMapRangeOptions {
	return MathMapRangeOptions{Value: value, InMin: inMin, InMax: inMax, OutMin: outMin, OutMax: outMax}
}

// Compute the determinant of a 4x4 matrix.
type MathMatrixDeterminantOptions struct {
	// The input matrix.
	Value osb.Matrix4
}

// NewMathMatrixDeterminantOptions creates MathMatrixDeterminantOptions with its required fields populated.
func NewMathMatrixDeterminantOptions(value osb.Matrix4) MathMatrixDeterminantOptions {
	return MathMatrixDeterminantOptions{Value: value}
}

// Build a rotation matrix from intrinsic XYZ Euler angles (radians).
type MathMatrixFromEulerOptions struct {
	// The X rotation in radians.
	X float64
	// The Y rotation in radians.
	Y float64
	// The Z rotation in radians.
	Z float64
}

// NewMathMatrixFromEulerOptions creates MathMatrixFromEulerOptions with its required fields populated.
func NewMathMatrixFromEulerOptions(x float64, y float64, z float64) MathMatrixFromEulerOptions {
	return MathMatrixFromEulerOptions{X: x, Y: y, Z: z}
}

// Convert a quaternion to a rotation matrix.
type MathMatrixFromQuaternionOptions struct {
	// The quaternion to convert.
	Quaternion osb.Quaternion
}

// NewMathMatrixFromQuaternionOptions creates MathMatrixFromQuaternionOptions with its required fields populated.
func NewMathMatrixFromQuaternionOptions(quaternion osb.Quaternion) MathMatrixFromQuaternionOptions {
	return MathMatrixFromQuaternionOptions{Quaternion: quaternion}
}

// Build a right-handed look-at view matrix.
type MathMatrixLookAtOptions struct {
	// The eye position.
	Eye osb.Vector3
	// The look-at target.
	Target osb.Vector3
	// The up vector.
	Up osb.Vector3
}

// NewMathMatrixLookAtOptions creates MathMatrixLookAtOptions with its required fields populated.
func NewMathMatrixLookAtOptions(eye osb.Vector3, target osb.Vector3, up osb.Vector3) MathMatrixLookAtOptions {
	return MathMatrixLookAtOptions{Eye: eye, Target: target, Up: up}
}

// Multiply two 4x4 matrices.
type MathMatrixMultiplyOptions struct {
	// The left matrix.
	A osb.Matrix4
	// The right matrix.
	B osb.Matrix4
}

// NewMathMatrixMultiplyOptions creates MathMatrixMultiplyOptions with its required fields populated.
func NewMathMatrixMultiplyOptions(a osb.Matrix4, b osb.Matrix4) MathMatrixMultiplyOptions {
	return MathMatrixMultiplyOptions{A: a, B: b}
}

// Build a right-handed orthographic projection matrix.
type MathMatrixOrthographicOptions struct {
	// The bottom clip plane.
	Bottom float64
	// The far clip distance.
	Far float64
	// The left clip plane.
	Left float64
	// The near clip distance.
	Near float64
	// The right clip plane.
	Right float64
	// The top clip plane.
	Top float64
}

// NewMathMatrixOrthographicOptions creates MathMatrixOrthographicOptions with its required fields populated.
func NewMathMatrixOrthographicOptions(left float64, right float64, bottom float64, top float64, near float64, far float64) MathMatrixOrthographicOptions {
	return MathMatrixOrthographicOptions{Left: left, Right: right, Bottom: bottom, Top: top, Near: near, Far: far}
}

// Build a right-handed perspective projection matrix.
type MathMatrixPerspectiveOptions struct {
	// The aspect ratio (width / height).
	Aspect float64
	// The far clip distance.
	Far float64
	// The vertical field of view in radians.
	FovY float64
	// The near clip distance.
	Near float64
}

// NewMathMatrixPerspectiveOptions creates MathMatrixPerspectiveOptions with its required fields populated.
func NewMathMatrixPerspectiveOptions(fovY float64, aspect float64, near float64, far float64) MathMatrixPerspectiveOptions {
	return MathMatrixPerspectiveOptions{FovY: fovY, Aspect: aspect, Near: near, Far: far}
}

// Build a rotation matrix around the X axis (radians).
type MathMatrixRotationXOptions struct {
	// The rotation angle in radians.
	Angle float64
}

// NewMathMatrixRotationXOptions creates MathMatrixRotationXOptions with its required fields populated.
func NewMathMatrixRotationXOptions(angle float64) MathMatrixRotationXOptions {
	return MathMatrixRotationXOptions{Angle: angle}
}

// Build a rotation matrix around the Y axis (radians).
type MathMatrixRotationYOptions struct {
	// The rotation angle in radians.
	Angle float64
}

// NewMathMatrixRotationYOptions creates MathMatrixRotationYOptions with its required fields populated.
func NewMathMatrixRotationYOptions(angle float64) MathMatrixRotationYOptions {
	return MathMatrixRotationYOptions{Angle: angle}
}

// Build a rotation matrix around the Z axis (radians).
type MathMatrixRotationZOptions struct {
	// The rotation angle in radians.
	Angle float64
}

// NewMathMatrixRotationZOptions creates MathMatrixRotationZOptions with its required fields populated.
func NewMathMatrixRotationZOptions(angle float64) MathMatrixRotationZOptions {
	return MathMatrixRotationZOptions{Angle: angle}
}

// Build a scale matrix.
type MathMatrixScaleOptions struct {
	// The per-axis scale.
	Scale osb.Vector3
}

// NewMathMatrixScaleOptions creates MathMatrixScaleOptions with its required fields populated.
func NewMathMatrixScaleOptions(scale osb.Vector3) MathMatrixScaleOptions {
	return MathMatrixScaleOptions{Scale: scale}
}

// Project a 3D point through a 4x4 matrix.
type MathMatrixTransformPointOptions struct {
	// The transform matrix.
	Matrix osb.Matrix4
	// The point to transform.
	Point osb.Vector3
}

// NewMathMatrixTransformPointOptions creates MathMatrixTransformPointOptions with its required fields populated.
func NewMathMatrixTransformPointOptions(matrix osb.Matrix4, point osb.Vector3) MathMatrixTransformPointOptions {
	return MathMatrixTransformPointOptions{Matrix: matrix, Point: point}
}

// Transform a 4D vector by a 4x4 matrix.
type MathMatrixTransformVectorOptions struct {
	// The transform matrix.
	Matrix osb.Matrix4
	// The vector to transform.
	Vector osb.Vector4
}

// NewMathMatrixTransformVectorOptions creates MathMatrixTransformVectorOptions with its required fields populated.
func NewMathMatrixTransformVectorOptions(matrix osb.Matrix4, vector osb.Vector4) MathMatrixTransformVectorOptions {
	return MathMatrixTransformVectorOptions{Matrix: matrix, Vector: vector}
}

// Build a translation matrix.
type MathMatrixTranslationOptions struct {
	// The translation vector.
	Translation osb.Vector3
}

// NewMathMatrixTranslationOptions creates MathMatrixTranslationOptions with its required fields populated.
func NewMathMatrixTranslationOptions(translation osb.Vector3) MathMatrixTranslationOptions {
	return MathMatrixTranslationOptions{Translation: translation}
}

// Transpose a 4x4 matrix.
type MathMatrixTransposeOptions struct {
	// The matrix to transpose.
	Value osb.Matrix4
}

// NewMathMatrixTransposeOptions creates MathMatrixTransposeOptions with its required fields populated.
func NewMathMatrixTransposeOptions(value osb.Matrix4) MathMatrixTransposeOptions {
	return MathMatrixTransposeOptions{Value: value}
}

// Return the larger of two scalars.
type MathMaxOptions struct {
	// The first scalar operand.
	A float64
	// The second scalar operand.
	B float64
}

// NewMathMaxOptions creates MathMaxOptions with its required fields populated.
func NewMathMaxOptions(a float64, b float64) MathMaxOptions {
	return MathMaxOptions{A: a, B: b}
}

// Return the smaller of two scalars.
type MathMinOptions struct {
	// The first scalar operand.
	A float64
	// The second scalar operand.
	B float64
}

// NewMathMinOptions creates MathMinOptions with its required fields populated.
func NewMathMinOptions(a float64, b float64) MathMinOptions {
	return MathMinOptions{A: a, B: b}
}

// Raise `a` to the power `b`.
type MathPowOptions struct {
	// The base.
	A float64
	// The exponent.
	B float64
}

// NewMathPowOptions creates MathPowOptions with its required fields populated.
func NewMathPowOptions(a float64, b float64) MathPowOptions {
	return MathPowOptions{A: a, B: b}
}

// Return the conjugate of a quaternion.
type MathQuaternionConjugateOptions struct {
	// The input quaternion.
	Quaternion osb.Quaternion
}

// NewMathQuaternionConjugateOptions creates MathQuaternionConjugateOptions with its required fields populated.
func NewMathQuaternionConjugateOptions(quaternion osb.Quaternion) MathQuaternionConjugateOptions {
	return MathQuaternionConjugateOptions{Quaternion: quaternion}
}

// Compute the dot product of two quaternions.
type MathQuaternionDotOptions struct {
	// The first quaternion.
	A osb.Quaternion
	// The second quaternion.
	B osb.Quaternion
}

// NewMathQuaternionDotOptions creates MathQuaternionDotOptions with its required fields populated.
func NewMathQuaternionDotOptions(a osb.Quaternion, b osb.Quaternion) MathQuaternionDotOptions {
	return MathQuaternionDotOptions{A: a, B: b}
}

// Build a quaternion from an axis and an angle (radians).
type MathQuaternionFromAxisAngleOptions struct {
	// The rotation angle in radians.
	Angle float64
	// The rotation axis.
	Axis osb.Vector3
}

// NewMathQuaternionFromAxisAngleOptions creates MathQuaternionFromAxisAngleOptions with its required fields populated.
func NewMathQuaternionFromAxisAngleOptions(axis osb.Vector3, angle float64) MathQuaternionFromAxisAngleOptions {
	return MathQuaternionFromAxisAngleOptions{Axis: axis, Angle: angle}
}

// Build a quaternion from intrinsic XYZ Euler angles (radians).
type MathQuaternionFromEulerOptions struct {
	// The X rotation in radians.
	X float64
	// The Y rotation in radians.
	Y float64
	// The Z rotation in radians.
	Z float64
}

// NewMathQuaternionFromEulerOptions creates MathQuaternionFromEulerOptions with its required fields populated.
func NewMathQuaternionFromEulerOptions(x float64, y float64, z float64) MathQuaternionFromEulerOptions {
	return MathQuaternionFromEulerOptions{X: x, Y: y, Z: z}
}

// Return the length of a quaternion.
type MathQuaternionLengthOptions struct {
	// The input quaternion.
	Quaternion osb.Quaternion
}

// NewMathQuaternionLengthOptions creates MathQuaternionLengthOptions with its required fields populated.
func NewMathQuaternionLengthOptions(quaternion osb.Quaternion) MathQuaternionLengthOptions {
	return MathQuaternionLengthOptions{Quaternion: quaternion}
}

// Multiply two quaternions.
type MathQuaternionMultiplyOptions struct {
	// The left quaternion.
	A osb.Quaternion
	// The right quaternion.
	B osb.Quaternion
}

// NewMathQuaternionMultiplyOptions creates MathQuaternionMultiplyOptions with its required fields populated.
func NewMathQuaternionMultiplyOptions(a osb.Quaternion, b osb.Quaternion) MathQuaternionMultiplyOptions {
	return MathQuaternionMultiplyOptions{A: a, B: b}
}

// Normalize a quaternion to unit length.
type MathQuaternionNormalizeOptions struct {
	// The quaternion to normalize.
	Quaternion osb.Quaternion
}

// NewMathQuaternionNormalizeOptions creates MathQuaternionNormalizeOptions with its required fields populated.
func NewMathQuaternionNormalizeOptions(quaternion osb.Quaternion) MathQuaternionNormalizeOptions {
	return MathQuaternionNormalizeOptions{Quaternion: quaternion}
}

// Rotate a 3D vector by a quaternion.
type MathQuaternionRotateVectorOptions struct {
	// The rotation quaternion.
	Quaternion osb.Quaternion
	// The vector to rotate.
	Vector osb.Vector3
}

// NewMathQuaternionRotateVectorOptions creates MathQuaternionRotateVectorOptions with its required fields populated.
func NewMathQuaternionRotateVectorOptions(quaternion osb.Quaternion, vector osb.Vector3) MathQuaternionRotateVectorOptions {
	return MathQuaternionRotateVectorOptions{Quaternion: quaternion, Vector: vector}
}

// Spherically interpolate between two quaternions.
type MathQuaternionSlerpOptions struct {
	// The quaternion at `t = 0`.
	A osb.Quaternion
	// The quaternion at `t = 1`.
	B osb.Quaternion
	// The interpolation factor.
	T float64
}

// NewMathQuaternionSlerpOptions creates MathQuaternionSlerpOptions with its required fields populated.
func NewMathQuaternionSlerpOptions(a osb.Quaternion, b osb.Quaternion, t float64) MathQuaternionSlerpOptions {
	return MathQuaternionSlerpOptions{A: a, B: b, T: t}
}

// Convert a quaternion to a rotation matrix.
type MathQuaternionToMatrixOptions struct {
	// The quaternion to convert.
	Quaternion osb.Quaternion
}

// NewMathQuaternionToMatrixOptions creates MathQuaternionToMatrixOptions with its required fields populated.
func NewMathQuaternionToMatrixOptions(quaternion osb.Quaternion) MathQuaternionToMatrixOptions {
	return MathQuaternionToMatrixOptions{Quaternion: quaternion}
}

// Convert degrees to radians.
type MathRadiansOptions struct {
	// The angle in degrees.
	Degrees float64
}

// NewMathRadiansOptions creates MathRadiansOptions with its required fields populated.
func NewMathRadiansOptions(degrees float64) MathRadiansOptions {
	return MathRadiansOptions{Degrees: degrees}
}

// Round to the nearest integer.
type MathRoundOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathRoundOptions creates MathRoundOptions with its required fields populated.
func NewMathRoundOptions(value float64) MathRoundOptions {
	return MathRoundOptions{Value: value}
}

// Round a value to the requested number of decimal digits.
type MathRoundToOptions struct {
	// The number of decimal places.
	Digits int32
	// The value to round.
	Value float64
}

// NewMathRoundToOptions creates MathRoundToOptions with its required fields populated.
func NewMathRoundToOptions(value float64, digits int32) MathRoundToOptions {
	return MathRoundToOptions{Value: value, Digits: digits}
}

// Return the sign of a value (`-1`, `0` or `1`).
type MathSignOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathSignOptions creates MathSignOptions with its required fields populated.
func NewMathSignOptions(value float64) MathSignOptions {
	return MathSignOptions{Value: value}
}

// Return the sine of an angle in radians.
type MathSinOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathSinOptions creates MathSinOptions with its required fields populated.
func NewMathSinOptions(value float64) MathSinOptions {
	return MathSinOptions{Value: value}
}

// Evaluate a smooth Hermite interpolation between two edges.
type MathSmoothstepOptions struct {
	// The lower edge.
	Edge0 float64
	// The upper edge.
	Edge1 float64
	// The sample point.
	X float64
}

// NewMathSmoothstepOptions creates MathSmoothstepOptions with its required fields populated.
func NewMathSmoothstepOptions(edge0 float64, edge1 float64, x float64) MathSmoothstepOptions {
	return MathSmoothstepOptions{Edge0: edge0, Edge1: edge1, X: x}
}

// Return the square root.
type MathSqrtOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathSqrtOptions creates MathSqrtOptions with its required fields populated.
func NewMathSqrtOptions(value float64) MathSqrtOptions {
	return MathSqrtOptions{Value: value}
}

// Return the tangent of an angle in radians.
type MathTanOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathTanOptions creates MathTanOptions with its required fields populated.
func NewMathTanOptions(value float64) MathTanOptions {
	return MathTanOptions{Value: value}
}

// Truncate toward zero.
type MathTruncOptions struct {
	// The scalar operand.
	Value float64
}

// NewMathTruncOptions creates MathTruncOptions with its required fields populated.
func NewMathTruncOptions(value float64) MathTruncOptions {
	return MathTruncOptions{Value: value}
}

// Add two 2D vectors.
type MathVec2AddOptions struct {
	// The first 2D vector.
	A osb.Vector2
	// The second 2D vector.
	B osb.Vector2
}

// NewMathVec2AddOptions creates MathVec2AddOptions with its required fields populated.
func NewMathVec2AddOptions(a osb.Vector2, b osb.Vector2) MathVec2AddOptions {
	return MathVec2AddOptions{A: a, B: b}
}

// Return the distance between two 2D vectors.
type MathVec2DistanceOptions struct {
	// The first 2D vector.
	A osb.Vector2
	// The second 2D vector.
	B osb.Vector2
}

// NewMathVec2DistanceOptions creates MathVec2DistanceOptions with its required fields populated.
func NewMathVec2DistanceOptions(a osb.Vector2, b osb.Vector2) MathVec2DistanceOptions {
	return MathVec2DistanceOptions{A: a, B: b}
}

// Compute the dot product of two 2D vectors.
type MathVec2DotOptions struct {
	// The first 2D vector.
	A osb.Vector2
	// The second 2D vector.
	B osb.Vector2
}

// NewMathVec2DotOptions creates MathVec2DotOptions with its required fields populated.
func NewMathVec2DotOptions(a osb.Vector2, b osb.Vector2) MathVec2DotOptions {
	return MathVec2DotOptions{A: a, B: b}
}

// Return the length of a 2D vector.
type MathVec2LengthOptions struct {
	// The input vector.
	Value osb.Vector2
}

// NewMathVec2LengthOptions creates MathVec2LengthOptions with its required fields populated.
func NewMathVec2LengthOptions(value osb.Vector2) MathVec2LengthOptions {
	return MathVec2LengthOptions{Value: value}
}

// Return the squared length of a 2D vector.
type MathVec2LengthSquaredOptions struct {
	// The input vector.
	Value osb.Vector2
}

// NewMathVec2LengthSquaredOptions creates MathVec2LengthSquaredOptions with its required fields populated.
func NewMathVec2LengthSquaredOptions(value osb.Vector2) MathVec2LengthSquaredOptions {
	return MathVec2LengthSquaredOptions{Value: value}
}

// Linearly interpolate between two 2D vectors.
type MathVec2LerpOptions struct {
	// The vector at `t = 0`.
	A osb.Vector2
	// The vector at `t = 1`.
	B osb.Vector2
	// The interpolation factor.
	T float64
}

// NewMathVec2LerpOptions creates MathVec2LerpOptions with its required fields populated.
func NewMathVec2LerpOptions(a osb.Vector2, b osb.Vector2, t float64) MathVec2LerpOptions {
	return MathVec2LerpOptions{A: a, B: b, T: t}
}

// Return the component-wise maximum of two 2D vectors.
type MathVec2MaxOptions struct {
	// The first 2D vector.
	A osb.Vector2
	// The second 2D vector.
	B osb.Vector2
}

// NewMathVec2MaxOptions creates MathVec2MaxOptions with its required fields populated.
func NewMathVec2MaxOptions(a osb.Vector2, b osb.Vector2) MathVec2MaxOptions {
	return MathVec2MaxOptions{A: a, B: b}
}

// Return the component-wise minimum of two 2D vectors.
type MathVec2MinOptions struct {
	// The first 2D vector.
	A osb.Vector2
	// The second 2D vector.
	B osb.Vector2
}

// NewMathVec2MinOptions creates MathVec2MinOptions with its required fields populated.
func NewMathVec2MinOptions(a osb.Vector2, b osb.Vector2) MathVec2MinOptions {
	return MathVec2MinOptions{A: a, B: b}
}

// Multiply two 2D vectors component-wise.
type MathVec2MultiplyOptions struct {
	// The first 2D vector.
	A osb.Vector2
	// The second 2D vector.
	B osb.Vector2
}

// NewMathVec2MultiplyOptions creates MathVec2MultiplyOptions with its required fields populated.
func NewMathVec2MultiplyOptions(a osb.Vector2, b osb.Vector2) MathVec2MultiplyOptions {
	return MathVec2MultiplyOptions{A: a, B: b}
}

// Negate a 2D vector.
type MathVec2NegateOptions struct {
	// The vector to negate.
	Value osb.Vector2
}

// NewMathVec2NegateOptions creates MathVec2NegateOptions with its required fields populated.
func NewMathVec2NegateOptions(value osb.Vector2) MathVec2NegateOptions {
	return MathVec2NegateOptions{Value: value}
}

// Normalize a 2D vector to unit length.
type MathVec2NormalizeOptions struct {
	// The vector to normalize.
	Value osb.Vector2
}

// NewMathVec2NormalizeOptions creates MathVec2NormalizeOptions with its required fields populated.
func NewMathVec2NormalizeOptions(value osb.Vector2) MathVec2NormalizeOptions {
	return MathVec2NormalizeOptions{Value: value}
}

// Return a 2D vector rotated 90 degrees counter-clockwise.
type MathVec2PerpendicularOptions struct {
	// The input vector.
	Value osb.Vector2
}

// NewMathVec2PerpendicularOptions creates MathVec2PerpendicularOptions with its required fields populated.
func NewMathVec2PerpendicularOptions(value osb.Vector2) MathVec2PerpendicularOptions {
	return MathVec2PerpendicularOptions{Value: value}
}

// Reflect a 2D vector about a normal.
type MathVec2ReflectOptions struct {
	// The reflection normal.
	Normal osb.Vector2
	// The vector to reflect.
	Vector osb.Vector2
}

// NewMathVec2ReflectOptions creates MathVec2ReflectOptions with its required fields populated.
func NewMathVec2ReflectOptions(vector osb.Vector2, normal osb.Vector2) MathVec2ReflectOptions {
	return MathVec2ReflectOptions{Vector: vector, Normal: normal}
}

// Scale a 2D vector by a scalar.
type MathVec2ScaleOptions struct {
	// The scale factor.
	Factor float64
	// The vector to scale.
	Value osb.Vector2
}

// NewMathVec2ScaleOptions creates MathVec2ScaleOptions with its required fields populated.
func NewMathVec2ScaleOptions(value osb.Vector2, factor float64) MathVec2ScaleOptions {
	return MathVec2ScaleOptions{Value: value, Factor: factor}
}

// Subtract two 2D vectors.
type MathVec2SubtractOptions struct {
	// The first 2D vector.
	A osb.Vector2
	// The second 2D vector.
	B osb.Vector2
}

// NewMathVec2SubtractOptions creates MathVec2SubtractOptions with its required fields populated.
func NewMathVec2SubtractOptions(a osb.Vector2, b osb.Vector2) MathVec2SubtractOptions {
	return MathVec2SubtractOptions{A: a, B: b}
}

// Add two 3D vectors.
type MathVec3AddOptions struct {
	// The first 3D vector.
	A osb.Vector3
	// The second 3D vector.
	B osb.Vector3
}

// NewMathVec3AddOptions creates MathVec3AddOptions with its required fields populated.
func NewMathVec3AddOptions(a osb.Vector3, b osb.Vector3) MathVec3AddOptions {
	return MathVec3AddOptions{A: a, B: b}
}

// Compute the cross product of two 3D vectors.
type MathVec3CrossOptions struct {
	// The first 3D vector.
	A osb.Vector3
	// The second 3D vector.
	B osb.Vector3
}

// NewMathVec3CrossOptions creates MathVec3CrossOptions with its required fields populated.
func NewMathVec3CrossOptions(a osb.Vector3, b osb.Vector3) MathVec3CrossOptions {
	return MathVec3CrossOptions{A: a, B: b}
}

// Compute the dot product of two 3D vectors.
type MathVec3DotOptions struct {
	// The first 3D vector.
	A osb.Vector3
	// The second 3D vector.
	B osb.Vector3
}

// NewMathVec3DotOptions creates MathVec3DotOptions with its required fields populated.
func NewMathVec3DotOptions(a osb.Vector3, b osb.Vector3) MathVec3DotOptions {
	return MathVec3DotOptions{A: a, B: b}
}

// Return the length of a 3D vector.
type MathVec3LengthOptions struct {
	// The input vector.
	Value osb.Vector3
}

// NewMathVec3LengthOptions creates MathVec3LengthOptions with its required fields populated.
func NewMathVec3LengthOptions(value osb.Vector3) MathVec3LengthOptions {
	return MathVec3LengthOptions{Value: value}
}

// Linearly interpolate between two 3D vectors.
type MathVec3LerpOptions struct {
	// The vector at `t = 0`.
	A osb.Vector3
	// The vector at `t = 1`.
	B osb.Vector3
	// The interpolation factor.
	T float64
}

// NewMathVec3LerpOptions creates MathVec3LerpOptions with its required fields populated.
func NewMathVec3LerpOptions(a osb.Vector3, b osb.Vector3, t float64) MathVec3LerpOptions {
	return MathVec3LerpOptions{A: a, B: b, T: t}
}

// Multiply two 3D vectors component-wise.
type MathVec3MultiplyOptions struct {
	// The first 3D vector.
	A osb.Vector3
	// The second 3D vector.
	B osb.Vector3
}

// NewMathVec3MultiplyOptions creates MathVec3MultiplyOptions with its required fields populated.
func NewMathVec3MultiplyOptions(a osb.Vector3, b osb.Vector3) MathVec3MultiplyOptions {
	return MathVec3MultiplyOptions{A: a, B: b}
}

// Negate a 3D vector.
type MathVec3NegateOptions struct {
	// The vector to negate.
	Value osb.Vector3
}

// NewMathVec3NegateOptions creates MathVec3NegateOptions with its required fields populated.
func NewMathVec3NegateOptions(value osb.Vector3) MathVec3NegateOptions {
	return MathVec3NegateOptions{Value: value}
}

// Normalize a 3D vector to unit length.
type MathVec3NormalizeOptions struct {
	// The vector to normalize.
	Value osb.Vector3
}

// NewMathVec3NormalizeOptions creates MathVec3NormalizeOptions with its required fields populated.
func NewMathVec3NormalizeOptions(value osb.Vector3) MathVec3NormalizeOptions {
	return MathVec3NormalizeOptions{Value: value}
}

// Scale a 3D vector by a scalar.
type MathVec3ScaleOptions struct {
	// The scale factor.
	Factor float64
	// The vector to scale.
	Value osb.Vector3
}

// NewMathVec3ScaleOptions creates MathVec3ScaleOptions with its required fields populated.
func NewMathVec3ScaleOptions(value osb.Vector3, factor float64) MathVec3ScaleOptions {
	return MathVec3ScaleOptions{Value: value, Factor: factor}
}

// Subtract two 3D vectors.
type MathVec3SubtractOptions struct {
	// The first 3D vector.
	A osb.Vector3
	// The second 3D vector.
	B osb.Vector3
}

// NewMathVec3SubtractOptions creates MathVec3SubtractOptions with its required fields populated.
func NewMathVec3SubtractOptions(a osb.Vector3, b osb.Vector3) MathVec3SubtractOptions {
	return MathVec3SubtractOptions{A: a, B: b}
}

// Return the XY components of a 3D vector.
type MathVec3XyOptions struct {
	// The input vector.
	Value osb.Vector3
}

// NewMathVec3XyOptions creates MathVec3XyOptions with its required fields populated.
func NewMathVec3XyOptions(value osb.Vector3) MathVec3XyOptions {
	return MathVec3XyOptions{Value: value}
}

// Add two 4D vectors.
type MathVec4AddOptions struct {
	// The first 4D vector.
	A osb.Vector4
	// The second 4D vector.
	B osb.Vector4
}

// NewMathVec4AddOptions creates MathVec4AddOptions with its required fields populated.
func NewMathVec4AddOptions(a osb.Vector4, b osb.Vector4) MathVec4AddOptions {
	return MathVec4AddOptions{A: a, B: b}
}

// Compute the dot product of two 4D vectors.
type MathVec4DotOptions struct {
	// The first 4D vector.
	A osb.Vector4
	// The second 4D vector.
	B osb.Vector4
}

// NewMathVec4DotOptions creates MathVec4DotOptions with its required fields populated.
func NewMathVec4DotOptions(a osb.Vector4, b osb.Vector4) MathVec4DotOptions {
	return MathVec4DotOptions{A: a, B: b}
}

// Return the length of a 4D vector.
type MathVec4LengthOptions struct {
	// The input vector.
	Value osb.Vector4
}

// NewMathVec4LengthOptions creates MathVec4LengthOptions with its required fields populated.
func NewMathVec4LengthOptions(value osb.Vector4) MathVec4LengthOptions {
	return MathVec4LengthOptions{Value: value}
}

// Normalize a 4D vector to unit length.
type MathVec4NormalizeOptions struct {
	// The vector to normalize.
	Value osb.Vector4
}

// NewMathVec4NormalizeOptions creates MathVec4NormalizeOptions with its required fields populated.
func NewMathVec4NormalizeOptions(value osb.Vector4) MathVec4NormalizeOptions {
	return MathVec4NormalizeOptions{Value: value}
}

// Scale a 4D vector by a scalar.
type MathVec4ScaleOptions struct {
	// The scale factor.
	Factor float64
	// The vector to scale.
	Value osb.Vector4
}

// NewMathVec4ScaleOptions creates MathVec4ScaleOptions with its required fields populated.
func NewMathVec4ScaleOptions(value osb.Vector4, factor float64) MathVec4ScaleOptions {
	return MathVec4ScaleOptions{Value: value, Factor: factor}
}

// Subtract two 4D vectors.
type MathVec4SubtractOptions struct {
	// The first 4D vector.
	A osb.Vector4
	// The second 4D vector.
	B osb.Vector4
}

// NewMathVec4SubtractOptions creates MathVec4SubtractOptions with its required fields populated.
func NewMathVec4SubtractOptions(a osb.Vector4, b osb.Vector4) MathVec4SubtractOptions {
	return MathVec4SubtractOptions{A: a, B: b}
}

// Update a 2D mesh's state, flags and geometry.
type Mesh2dConfigureOptions struct {
	// Whether the sprite starts additive.
	Additive *bool
	// The initial anchor offset.
	Anchor *osb.Vector2
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The initial tint color.
	Color *osb.Color4
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// The mesh faces.
	Faces []osb.MeshFace
	// Whether the object starts horizontally flipped.
	FlipH *bool
	// Whether the object starts vertically flipped.
	FlipV *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Material name to sprite path.
	Materials map[string]string
	// A label for debugging.
	Name *string
	// The initial opacity in `0..=1`.
	Opacity *float64
	// The sprite anchor origin.
	Origin *osb.OsbOrigin
	// The mesh point channels.
	Points []osb.Channel2d
	// The initial position.
	Position *osb.Vector2
	// The initial rotation in radians.
	Rotation *float64
	// The initial scale.
	Scale *osb.Vector2
	// The sprite texture path.
	TexturePath *string
	// The mesh vertices.
	Vertices []osb.Vector2
}

// Create a 2D mesh node with optional texture, origin and bitmap size.
type Mesh2dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// A label for debugging.
	Name *string
	// The texture anchor origin.
	Origin *osb.OsbOrigin
	// The default texture path.
	TexturePath *string
}

// A request to reflect a 2D mesh state across its local axes.
type Mesh2dRotationFlipOptions struct {
	// Whether to negate the rotation.
	Flip *bool
	// The state to update.
	State osb.Object2dState
}

// NewMesh2dRotationFlipOptions creates Mesh2dRotationFlipOptions with its required fields populated.
func NewMesh2dRotationFlipOptions(state osb.Object2dState) Mesh2dRotationFlipOptions {
	return Mesh2dRotationFlipOptions{State: state}
}

// Update a 3D mesh's state, flags and geometry.
type Mesh3dConfigureOptions struct {
	// Whether the sprite starts additive.
	Additive *bool
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The initial tint color.
	Color *osb.Color4
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// The object dimensions.
	Dimensions *osb.Vector3
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// The mesh faces.
	Faces []osb.MeshFace
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// Material name to sprite path.
	Materials map[string]string
	// A label for debugging.
	Name *string
	// The initial opacity in `0..=1`.
	Opacity *float64
	// The orientation quaternion.
	Orientation *osb.Vector4
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The local pivot.
	Pivot *osb.Vector3
	// The mesh point channels.
	Points [][]osb.Keyframe3
	// The initial position.
	Position *osb.Vector3
	// The initial rotation.
	Rotation *osb.Vector3
	// The independent X rotation.
	RotationX *float64
	// The independent Y rotation.
	RotationY *float64
	// The independent Z rotation.
	RotationZ *float64
	// The initial scale.
	Scale *osb.Vector3
	// The child ordering strategy.
	Sorter *osb.SorterType
	// The sort key used by index sorters.
	SortIndex *float64
	// The texture path.
	TexturePath *string
	// The mesh vertices.
	Vertices []osb.Vector3
	// The painter's-algorithm depth.
	ZDepth *float64
}

// Create a 3D mesh node with optional name, texture, origin and bitmap size.
type Mesh3dCreateOptions struct {
	// A label for debugging.
	Name *string
}

// A request to reflect a 3D mesh state across its local axes.
type Mesh3dRotationFlipOptions struct {
	// Whether to negate the rotation.
	Flip *bool
	// The state to update.
	State osb.Object3dState
}

// NewMesh3dRotationFlipOptions creates Mesh3dRotationFlipOptions with its required fields populated.
func NewMesh3dRotationFlipOptions(state osb.Object3dState) Mesh3dRotationFlipOptions {
	return Mesh3dRotationFlipOptions{State: state}
}

// Append a child node, sprite or sprite group to a 2D group node and return
// the updated node.
type Node2dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osb.Node2dChild
	// The node to update.
	Node osb.Node2d
}

// NewNode2dAddChildOptions creates Node2dAddChildOptions with its required fields populated.
func NewNode2dAddChildOptions(child osb.Node2dChild, node osb.Node2d) Node2dAddChildOptions {
	return Node2dAddChildOptions{Child: child, Node: node}
}

// Append several child nodes, sprites and sprite groups to a 2D group node and
// return the updated node.
type Node2dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osb.Node2dChild
	// The node to update.
	Node osb.Node2d
}

// NewNode2dAddChildrenOptions creates Node2dAddChildrenOptions with its required fields populated.
func NewNode2dAddChildrenOptions(children []osb.Node2dChild, node osb.Node2d) Node2dAddChildrenOptions {
	return Node2dAddChildrenOptions{Children: children, Node: node}
}

// A node screen-bounds query.
type Node2dBoundsOptions struct {
	// A custom bounds rectangle.
	Bounds *osb.Box2
	// An additional origin offset.
	OriginOffset *osb.Vector2
	// The sprite size including depth.
	Size osb.Vector3
	// The sample time in milliseconds.
	Time float64
}

// NewNode2dBoundsOptions creates Node2dBoundsOptions with its required fields populated.
func NewNode2dBoundsOptions(size osb.Vector3, time float64) Node2dBoundsOptions {
	return Node2dBoundsOptions{Size: size, Time: time}
}

// A node command-clear request.
type Node2dClearOptions struct {
	// Whether overlapping commands are trimmed.
	CleanCut *bool
	// The range start in milliseconds.
	FromTime *float64
	// The optional command kind to clear.
	Kind *osb.StoryboardCommandKind
	// The range end in milliseconds.
	ToTime *float64
}

// A 2D node command request (also used by scene-embedded nodes).
type Node2dCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The command's end value payload.
	End *osb.CommandValue
	// The command end time in milliseconds.
	EndTime *float64
	// The command kind.
	Kind *osb.StoryboardCommandKind
	// The parameter kind for a parameter command.
	Parameter *osb.ParameterType
	// The command's start value payload.
	Start *osb.CommandValue
	// The command start time in milliseconds.
	StartTime *float64
}

// Update a 2D node's state and flags.
type Node2dConfigureOptions struct {
	// The initial anchor offset.
	Anchor *osb.Vector2
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// Whether the object starts horizontally flipped.
	FlipH *bool
	// Whether the object starts vertically flipped.
	FlipV *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
	// The initial opacity in `0..=1`.
	Opacity *float64
	// The sprite anchor origin.
	Origin *osb.OsbOrigin
	// The initial position.
	Position *osb.Vector2
	// The initial rotation in radians.
	Rotation *float64
	// The initial scale.
	Scale *osb.Vector2
}

// Create an empty 2D group node with an optional name and layer.
type Node2dCreateOptions struct {
	// The target layer: an osu! layer assignment or a storyboard layer handle.
	Layer *osb.OsbLayer
	// A label for debugging.
	Name *string
}

// A node loop-group start request.
type Node2dLoopOptions struct {
	// The number of iterations.
	Count *float64
	// The loop start time in milliseconds.
	StartTime *float64
}

// A node name update request.
type Node2dNameOptions struct {
	// The new display name.
	Name *string
}

// An orientation command request for a 2D node using quaternion interpolation.
type Node2dOrientationOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending orientation quaternion.
	End *osb.Vector4
	// The command end time in milliseconds.
	EndTime *float64
	// The axes locked during quaternion interpolation.
	LockedAxes []osb.ChannelAxis
	// The starting orientation quaternion.
	Start *osb.Vector4
	// The command start time in milliseconds.
	StartTime *float64
}

// A parameter command request for a 2D node.
type Node2dParameterCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending scalar amount.
	End *float64
	// The command end time in milliseconds.
	EndTime *float64
	// The parameter kind.
	Parameter *osb.ParameterType
	// The starting scalar amount.
	Start *float64
	// The command start time in milliseconds.
	StartTime *float64
}

// A scalar command request for a 2D node.
type Node2dScalarCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending scalar value.
	End *float64
	// The command end time in milliseconds.
	EndTime *float64
	// The starting scalar value.
	Start *float64
	// The command start time in milliseconds.
	StartTime *float64
}

// Return the 2D node subtree's keyframed time span.
type Node2dTimeRangeOptions struct {
	// The node to inspect.
	Node osb.Node2d
}

// NewNode2dTimeRangeOptions creates Node2dTimeRangeOptions with its required fields populated.
func NewNode2dTimeRangeOptions(node osb.Node2d) Node2dTimeRangeOptions {
	return Node2dTimeRangeOptions{Node: node}
}

// A node trigger-group start request.
type Node2dTriggerOptions struct {
	// The trigger end time in milliseconds.
	EndTime *float64
	// The trigger group index.
	Group *int32
	// The trigger name.
	Name *string
	// The trigger start time in milliseconds.
	StartTime *float64
}

// A vector command request for a 2D node.
type Node2dVectorCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending vector value.
	End *osb.Vector2
	// The command end time in milliseconds.
	EndTime *float64
	// The starting vector value.
	Start *osb.Vector2
	// The command start time in milliseconds.
	StartTime *float64
}

// Append a child node, sprite or sprite group to a 3D group node and return
// the updated node.
type Node3dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osb.Node3dChild
	// The node to update.
	Node osb.Node3d
}

// NewNode3dAddChildOptions creates Node3dAddChildOptions with its required fields populated.
func NewNode3dAddChildOptions(child osb.Node3dChild, node osb.Node3d) Node3dAddChildOptions {
	return Node3dAddChildOptions{Child: child, Node: node}
}

// Append several child nodes, sprites and sprite groups to a 3D group node and
// return the updated node.
type Node3dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osb.Node3dChild
	// The node to update.
	Node osb.Node3d
}

// NewNode3dAddChildrenOptions creates Node3dAddChildrenOptions with its required fields populated.
func NewNode3dAddChildrenOptions(children []osb.Node3dChild, node osb.Node3d) Node3dAddChildrenOptions {
	return Node3dAddChildrenOptions{Children: children, Node: node}
}

// A node screen-bounds query in 3D.
type Node3dBoundsOptions struct {
	// A custom bounds rectangle.
	Bounds *osb.Box2
	// An additional origin offset.
	OriginOffset *osb.Vector2
	// The sprite size including depth.
	Size osb.Vector3
	// The sample time in milliseconds.
	Time float64
}

// NewNode3dBoundsOptions creates Node3dBoundsOptions with its required fields populated.
func NewNode3dBoundsOptions(size osb.Vector3, time float64) Node3dBoundsOptions {
	return Node3dBoundsOptions{Size: size, Time: time}
}

// A 3D node command-clear request.
type Node3dClearOptions struct {
	// Whether overlapping commands are trimmed.
	CleanCut *bool
	// The range start in milliseconds.
	FromTime *float64
	// The optional command kind to clear.
	Kind *osb.StoryboardCommandKind
	// The range end in milliseconds.
	ToTime *float64
}

// A 3D node command request.
type Node3dCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The command's end value payload.
	End *osb.CommandValue
	// The command end time in milliseconds.
	EndTime *float64
	// The command kind.
	Kind *osb.StoryboardCommandKind
	// The parameter kind for a parameter command.
	Parameter *osb.ParameterType
	// The command's start value payload.
	Start *osb.CommandValue
	// The command start time in milliseconds.
	StartTime *float64
}

// Update a 3D node's state and flags.
type Node3dConfigureOptions struct {
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// The object dimensions.
	Dimensions *osb.Vector3
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
	// The initial opacity in `0..=1`.
	Opacity *float64
	// The orientation quaternion.
	Orientation *osb.Vector4
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The local pivot.
	Pivot *osb.Vector3
	// The initial position.
	Position *osb.Vector3
	// The initial rotation.
	Rotation *osb.Vector3
	// The independent X rotation.
	RotationX *float64
	// The independent Y rotation.
	RotationY *float64
	// The independent Z rotation.
	RotationZ *float64
	// The initial scale.
	Scale *osb.Vector3
	// The child ordering strategy.
	Sorter *osb.SorterType
	// The sort key used by index sorters.
	SortIndex *float64
	// The texture path.
	TexturePath *string
	// The painter's-algorithm depth.
	ZDepth *float64
}

// A `Node3d.create` request: an empty group node.
type Node3dCreateOptions struct {
	// The target layer: an osu! layer assignment or a storyboard layer handle.
	Layer *osb.OsbLayer
	// A label for debugging.
	Name *string
}

// A 3D node loop-group start request.
type Node3dLoopOptions struct {
	// The number of iterations.
	Count *float64
	// The loop start time in milliseconds.
	StartTime *float64
}

// A 3D node name update request.
type Node3dNameOptions struct {
	// The new display name.
	Name *string
}

// An orientation command request for a 3D node using quaternion interpolation.
type Node3dOrientationOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending orientation quaternion.
	End *osb.Vector4
	// The command end time in milliseconds.
	EndTime *float64
	// The axes locked during quaternion interpolation.
	LockedAxes []osb.ChannelAxis
	// The starting orientation quaternion.
	Start *osb.Vector4
	// The command start time in milliseconds.
	StartTime *float64
}

// A parameter command request for a 3D node.
type Node3dParameterCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending scalar amount.
	End *float64
	// The command end time in milliseconds.
	EndTime *float64
	// The parameter kind.
	Parameter *osb.ParameterType
	// The starting scalar amount.
	Start *float64
	// The command start time in milliseconds.
	StartTime *float64
}

// A scalar command request for a 3D node.
type Node3dScalarCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending scalar value.
	End *float64
	// The command end time in milliseconds.
	EndTime *float64
	// The starting scalar value.
	Start *float64
	// The command start time in milliseconds.
	StartTime *float64
}

// Return the 3D node subtree's keyframed time span.
type Node3dTimeRangeOptions struct {
	// The node to inspect.
	Node osb.Node3d
}

// NewNode3dTimeRangeOptions creates Node3dTimeRangeOptions with its required fields populated.
func NewNode3dTimeRangeOptions(node osb.Node3d) Node3dTimeRangeOptions {
	return Node3dTimeRangeOptions{Node: node}
}

// A 3D node trigger-group start request.
type Node3dTriggerOptions struct {
	// The trigger end time in milliseconds.
	EndTime *float64
	// The trigger group index.
	Group *int32
	// The trigger name.
	Name *string
	// The trigger start time in milliseconds.
	StartTime *float64
}

// A vector command request for a 3D node.
type Node3dVectorCommandOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The ending vector value.
	End *osb.Vector3
	// The command end time in milliseconds.
	EndTime *float64
	// The starting vector value.
	Start *osb.Vector3
	// The command start time in milliseconds.
	StartTime *float64
}

// Append a child to a 2D object.
type Object2dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osb.Node2dChild
}

// NewObject2dAddChildOptions creates Object2dAddChildOptions with its required fields populated.
func NewObject2dAddChildOptions(child osb.Node2dChild) Object2dAddChildOptions {
	return Object2dAddChildOptions{Child: child}
}

// Append several children to a 2D object.
type Object2dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osb.Node2dChild
}

// NewObject2dAddChildrenOptions creates Object2dAddChildrenOptions with its required fields populated.
func NewObject2dAddChildrenOptions(children []osb.Node2dChild) Object2dAddChildrenOptions {
	return Object2dAddChildrenOptions{Children: children}
}

// An additive-blend mutation request for a 2D sprite.
type Object2dAdditiveOptions struct {
	// Whether additive blending is enabled.
	Additive *bool
	// The easing function.
	Easing *osb.EasingValue
	// The command end time in milliseconds.
	EndTime *float64
	// The command start time in milliseconds.
	StartTime *float64
}

// A 2D object color mutation request.
type Object2dColorOptions struct {
	// A constant color value.
	Color *osb.Color4
	// The easing function.
	Easing *osb.EasingValue
	// The color at the end.
	End *osb.Color4
	// The command end time in milliseconds.
	EndTime *float64
	// The color at the start.
	Start *osb.Color4
	// The command start time in milliseconds.
	StartTime *float64
}

// Update a 2D object's initial state and flags.
type Object2dConfigureOptions struct {
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
}

// A 2D object exclusion mutation request.
type Object2dExcludeOptions struct {
	// Whether the object is excluded from output.
	Exclude bool
}

// NewObject2dExcludeOptions creates Object2dExcludeOptions with its required fields populated.
func NewObject2dExcludeOptions(exclude bool) Object2dExcludeOptions {
	return Object2dExcludeOptions{Exclude: exclude}
}

// A 2D object fade-opacity mutation request.
type Object2dFadeOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The opacity at the end.
	End *float64
	// The command end time in milliseconds.
	EndTime *float64
	// A constant opacity value.
	Opacity *float64
	// The opacity at the start.
	Start *float64
	// The command start time in milliseconds.
	StartTime *float64
}

// Remove a child from a 2D object by index.
type Object2dRemoveChildOptions struct {
	// The zero-based child index.
	Index int32
}

// NewObject2dRemoveChildOptions creates Object2dRemoveChildOptions with its required fields populated.
func NewObject2dRemoveChildOptions(index int32) Object2dRemoveChildOptions {
	return Object2dRemoveChildOptions{Index: index}
}

// Remove several children from a 2D object by index.
type Object2dRemoveChildrenOptions struct {
	// The zero-based child indexes.
	Indexes []int32
}

// NewObject2dRemoveChildrenOptions creates Object2dRemoveChildrenOptions with its required fields populated.
func NewObject2dRemoveChildrenOptions(indexes []int32) Object2dRemoveChildrenOptions {
	return Object2dRemoveChildrenOptions{Indexes: indexes}
}

// A request to sample a 2D node.
type Object2dStateOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewObject2dStateOptions creates Object2dStateOptions with its required fields populated.
func NewObject2dStateOptions(time float64) Object2dStateOptions {
	return Object2dStateOptions{Time: time}
}

// An active-state query for a 2D object.
type Object2dTimeOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewObject2dTimeOptions creates Object2dTimeOptions with its required fields populated.
func NewObject2dTimeOptions(time float64) Object2dTimeOptions {
	return Object2dTimeOptions{Time: time}
}

// A `.osb` write request for a 2D object.
type Object2dWriteOsbOptions struct {
	// Optional writer/export settings.
	ExportSettings *osb.ExportSettings
}

// Append a child to a 3D object.
type Object3dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osb.Node3dChild
}

// NewObject3dAddChildOptions creates Object3dAddChildOptions with its required fields populated.
func NewObject3dAddChildOptions(child osb.Node3dChild) Object3dAddChildOptions {
	return Object3dAddChildOptions{Child: child}
}

// Append several children to a 3D object.
type Object3dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osb.Node3dChild
}

// NewObject3dAddChildrenOptions creates Object3dAddChildrenOptions with its required fields populated.
func NewObject3dAddChildrenOptions(children []osb.Node3dChild) Object3dAddChildrenOptions {
	return Object3dAddChildrenOptions{Children: children}
}

// An additive-blend mutation request for a 3D sprite.
type Object3dAdditiveOptions struct {
	// Whether additive blending is enabled.
	Additive *bool
	// The easing function.
	Easing *osb.EasingValue
	// The command end time in milliseconds.
	EndTime *float64
	// The command start time in milliseconds.
	StartTime *float64
}

// A 3D object color mutation request.
type Object3dColorOptions struct {
	// A constant color value.
	Color *osb.Color4
	// The easing function.
	Easing *osb.EasingValue
	// The color at the end.
	End *osb.Color4
	// The command end time in milliseconds.
	EndTime *float64
	// The color at the start.
	Start *osb.Color4
	// The command start time in milliseconds.
	StartTime *float64
}

// Update a 3D object's initial state and flags.
type Object3dConfigureOptions struct {
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
}

// A 3D object exclusion mutation request.
type Object3dExcludeOptions struct {
	// Whether the object is excluded from output.
	Exclude bool
}

// NewObject3dExcludeOptions creates Object3dExcludeOptions with its required fields populated.
func NewObject3dExcludeOptions(exclude bool) Object3dExcludeOptions {
	return Object3dExcludeOptions{Exclude: exclude}
}

// A 3D object fade-opacity mutation request.
type Object3dFadeOptions struct {
	// The easing function.
	Easing *osb.EasingValue
	// The opacity at the end.
	End *float64
	// The command end time in milliseconds.
	EndTime *float64
	// A constant opacity value.
	Opacity *float64
	// The opacity at the start.
	Start *float64
	// The command start time in milliseconds.
	StartTime *float64
}

// Remove a child from a 3D object by index.
type Object3dRemoveChildOptions struct {
	// The zero-based child index.
	Index int32
}

// NewObject3dRemoveChildOptions creates Object3dRemoveChildOptions with its required fields populated.
func NewObject3dRemoveChildOptions(index int32) Object3dRemoveChildOptions {
	return Object3dRemoveChildOptions{Index: index}
}

// Remove several children from a 3D object by index.
type Object3dRemoveChildrenOptions struct {
	// The zero-based child indexes.
	Indexes []int32
}

// NewObject3dRemoveChildrenOptions creates Object3dRemoveChildrenOptions with its required fields populated.
func NewObject3dRemoveChildrenOptions(indexes []int32) Object3dRemoveChildrenOptions {
	return Object3dRemoveChildrenOptions{Indexes: indexes}
}

// An `Object3d.rotationFlip` request: optionally negates a state's rotation.
type Object3dRotationFlipOptions struct {
	// Whether to negate the rotation.
	Flip *bool
	// The state to update.
	State osb.Object3dState
}

// NewObject3dRotationFlipOptions creates Object3dRotationFlipOptions with its required fields populated.
func NewObject3dRotationFlipOptions(state osb.Object3dState) Object3dRotationFlipOptions {
	return Object3dRotationFlipOptions{State: state}
}

// A request to sample a 3D node.
type Object3dStateOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewObject3dStateOptions creates Object3dStateOptions with its required fields populated.
func NewObject3dStateOptions(time float64) Object3dStateOptions {
	return Object3dStateOptions{Time: time}
}

// An active-state query for a 3D object.
type Object3dTimeOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewObject3dTimeOptions creates Object3dTimeOptions with its required fields populated.
func NewObject3dTimeOptions(time float64) Object3dTimeOptions {
	return Object3dTimeOptions{Time: time}
}

// A `.osb` write request for a 3D object.
type Object3dWriteOsbOptions struct {
	// Optional writer/export settings.
	ExportSettings *osb.ExportSettings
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
	ExportSettings *osb.ExportSettings
	// The optimization options.
	Options osb.OptimizeOptions
	// The `.osb` storyboard text.
	Text string
}

// NewOptimizeRequestOptions creates OptimizeRequestOptions with its required fields populated.
func NewOptimizeRequestOptions(options osb.OptimizeOptions, text string) OptimizeRequestOptions {
	return OptimizeRequestOptions{Options: options, Text: text}
}

// A live-model optimization/export request.
type OptimizeStoryboardOptions struct {
	// Optional writer/export settings for the optimized `.osb` text.
	ExportSettings *osb.ExportSettings
	// The optimization options.
	Options osb.OptimizeOptions
	// The storyboard model (`Generator.storyboard` shape).
	Storyboard osb.Storyboard
}

// NewOptimizeStoryboardOptions creates OptimizeStoryboardOptions with its required fields populated.
func NewOptimizeStoryboardOptions(options osb.OptimizeOptions, storyboard osb.Storyboard) OptimizeStoryboardOptions {
	return OptimizeStoryboardOptions{Options: options, Storyboard: storyboard}
}

// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
type OrientationResolveOptions struct {
	// The projected sprite context.
	Context osb.ProjectionContext
	// The orientation algorithm.
	Orientation osb.SpriteOrientation
}

// NewOrientationResolveOptions creates OrientationResolveOptions with its required fields populated.
func NewOrientationResolveOptions(context osb.ProjectionContext, orientation osb.SpriteOrientation) OrientationResolveOptions {
	return OrientationResolveOptions{Context: context, Orientation: orientation}
}

// Return an anchor origin's offset vector for an image size.
type OriginGetOriginVectorOptions struct {
	// The image height.
	Height float64
	// The anchor origin.
	Origin osb.OsbOrigin
	// The image width.
	Width float64
}

// NewOriginGetOriginVectorOptions creates OriginGetOriginVectorOptions with its required fields populated.
func NewOriginGetOriginVectorOptions(height float64, origin osb.OsbOrigin, width float64) OriginGetOriginVectorOptions {
	return OriginGetOriginVectorOptions{Height: height, Origin: origin, Width: width}
}

// Check whether a rotated sprite's bounds intersect the screen.
type OriginInScreenBoundsOptions struct {
	// The resolved origin offset.
	Origin osb.Vector2
	// The sprite centre.
	Position osb.Vector2
	// The rotation in radians.
	Rotation float64
	// The sprite size.
	Size osb.Vector2
}

// NewOriginInScreenBoundsOptions creates OriginInScreenBoundsOptions with its required fields populated.
func NewOriginInScreenBoundsOptions(origin osb.Vector2, position osb.Vector2, rotation float64, size osb.Vector2) OriginInScreenBoundsOptions {
	return OriginInScreenBoundsOptions{Origin: origin, Position: position, Rotation: rotation, Size: size}
}

// Resolve a 3D anchor point relative to an image size and origin.
type OriginResolveAnchor3dOptions struct {
	// The anchor offset in texture pixels.
	Anchor osb.Vector3
	// The image height.
	Height float64
	// The anchor origin.
	Origin osb.OsbOrigin
	// The image width.
	Width float64
}

// NewOriginResolveAnchor3dOptions creates OriginResolveAnchor3dOptions with its required fields populated.
func NewOriginResolveAnchor3dOptions(anchor osb.Vector3, height float64, origin osb.OsbOrigin, width float64) OriginResolveAnchor3dOptions {
	return OriginResolveAnchor3dOptions{Anchor: anchor, Height: height, Origin: origin, Width: width}
}

// Resolve a 2D anchor point relative to an image size and origin.
type OriginResolveAnchorOptions struct {
	// The anchor offset in texture pixels.
	Anchor osb.Vector2
	// The image height.
	Height float64
	// The anchor origin.
	Origin osb.OsbOrigin
	// The image width.
	Width float64
}

// NewOriginResolveAnchorOptions creates OriginResolveAnchorOptions with its required fields populated.
func NewOriginResolveAnchorOptions(anchor osb.Vector2, height float64, origin osb.OsbOrigin, width float64) OriginResolveAnchorOptions {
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

// A request for the current object's parent in a tree.
type ParentOptions struct {
	// The root scene, when resolving a scene child parent.
	Scene *osb.Scene2d
	// The root 3D scene, when resolving a scene child parent.
	Scene3d *osb.Scene3d
}

// A binary STL/GLB parsing request.
type ParseBytesOptions struct {
	// The file bytes.
	Bytes []int32
	// Parsing/material options.
	ParseOptions *osb.ObjParseOptions
}

// NewParseBytesOptions creates ParseBytesOptions with its required fields populated.
func NewParseBytesOptions(bytes []int32) ParseBytesOptions {
	return ParseBytesOptions{Bytes: bytes}
}

// A text-based OBJ parsing request.
type ParseObjOptions struct {
	// Parsing/material options.
	ParseOptions *osb.ObjParseOptions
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
	Background *osb.RgbaColor
	// The canvas height in pixels.
	Height int32
	// The output file path (its extension selects the format).
	Output string
	// The shapes to draw, in order.
	Shapes []osb.Shape
	// Render at `n`x and downsample for anti-aliasing (default `1`).
	Supersample *int32
	// The canvas width in pixels.
	Width int32
}

// NewRenderShapesOptions creates RenderShapesOptions with its required fields populated.
func NewRenderShapesOptions(width int32, height int32, shapes []osb.Shape, output string) RenderShapesOptions {
	return RenderShapesOptions{Width: width, Height: height, Shapes: shapes, Output: output}
}

// A generic object lookup request against a scene or the generator runtime.
type RuntimeObjectLookupOptions struct {
	// The object index to look up.
	Index *int32
	// The object name to look up.
	Name *string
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
	ExportSettings *osb.ExportSettings
}

// A `Scene2d.addChild` request: append a child node, sprite or group to a
// scene's root.
type Scene2dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osb.Node2dChild
	// The scene to update.
	Scene osb.Scene2d
}

// NewScene2dAddChildOptions creates Scene2dAddChildOptions with its required fields populated.
func NewScene2dAddChildOptions(child osb.Node2dChild, scene osb.Scene2d) Scene2dAddChildOptions {
	return Scene2dAddChildOptions{Child: child, Scene: scene}
}

// A `Scene2d.addChildren` request: append several children to a scene's root.
type Scene2dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osb.Node2dChild
	// The scene to update.
	Scene osb.Scene2d
}

// NewScene2dAddChildrenOptions creates Scene2dAddChildrenOptions with its required fields populated.
func NewScene2dAddChildrenOptions(children []osb.Node2dChild, scene osb.Scene2d) Scene2dAddChildrenOptions {
	return Scene2dAddChildrenOptions{Children: children, Scene: scene}
}

// Wire request for `Scene2d.addTimeline` with its payload fields.
type Scene2dAddTimelineOptions struct {
	// The timeline to add.
	Timeline osb.TimelineContext
}

// NewScene2dAddTimelineOptions creates Scene2dAddTimelineOptions with its required fields populated.
func NewScene2dAddTimelineOptions(timeline osb.TimelineContext) Scene2dAddTimelineOptions {
	return Scene2dAddTimelineOptions{Timeline: timeline}
}

// Update a 2D scene's state and flags.
type Scene2dConfigureOptions struct {
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
}

// A `Scene2d.createNode` request: an empty group node.
type Scene2dCreateNodeOptions struct {
	// The target layer: an osu! layer assignment or a storyboard layer handle.
	Layer *osb.OsbLayer
	// A label for debugging.
	Name *string
}

// A `Scene2d.generate` request: a plain 2D scene.
type Scene2dGenerateOptions struct {
	// The 2D scene.
	Input osb.Scene2d
}

// NewScene2dGenerateOptions creates Scene2dGenerateOptions with its required fields populated.
func NewScene2dGenerateOptions(input osb.Scene2d) Scene2dGenerateOptions {
	return Scene2dGenerateOptions{Input: input}
}

// A 2D scene sampling request.
type Scene2dStateOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewScene2dStateOptions creates Scene2dStateOptions with its required fields populated.
func NewScene2dStateOptions(time float64) Scene2dStateOptions {
	return Scene2dStateOptions{Time: time}
}

// A `Scene2d.timeRange` request: read a scene's keyframed span.
type Scene2dTimeRangeOptions struct {
	// The scene to inspect.
	Scene osb.Scene2d
}

// NewScene2dTimeRangeOptions creates Scene2dTimeRangeOptions with its required fields populated.
func NewScene2dTimeRangeOptions(scene osb.Scene2d) Scene2dTimeRangeOptions {
	return Scene2dTimeRangeOptions{Scene: scene}
}

// A `Scene3d.addChild` request: append a child node, sprite or group to a
// scene's root list.
type Scene3dAddChildOptions struct {
	// The child node, storyboard sprite or storyboard layer/group to append.
	Child osb.Node3dChild
	// The scene to update.
	Scene osb.Scene3d
}

// NewScene3dAddChildOptions creates Scene3dAddChildOptions with its required fields populated.
func NewScene3dAddChildOptions(child osb.Node3dChild, scene osb.Scene3d) Scene3dAddChildOptions {
	return Scene3dAddChildOptions{Child: child, Scene: scene}
}

// A `Scene3d.addChildren` request: append several children to a scene's root list.
type Scene3dAddChildrenOptions struct {
	// The child nodes, storyboard sprites and storyboard layers/groups to append.
	Children []osb.Node3dChild
	// The scene to update.
	Scene osb.Scene3d
}

// NewScene3dAddChildrenOptions creates Scene3dAddChildrenOptions with its required fields populated.
func NewScene3dAddChildrenOptions(children []osb.Node3dChild, scene osb.Scene3d) Scene3dAddChildrenOptions {
	return Scene3dAddChildrenOptions{Children: children, Scene: scene}
}

// Wire request for `Scene3d.addTimeline` with its payload fields.
type Scene3dAddTimelineOptions struct {
	// The timeline to add.
	Timeline osb.TimelineContext
}

// NewScene3dAddTimelineOptions creates Scene3dAddTimelineOptions with its required fields populated.
func NewScene3dAddTimelineOptions(timeline osb.TimelineContext) Scene3dAddTimelineOptions {
	return Scene3dAddTimelineOptions{Timeline: timeline}
}

// Update a 3D scene's state and flags.
type Scene3dConfigureOptions struct {
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
}

// A `Scene3d.generate` request: a plain 3D scene.
type Scene3dGenerateOptions struct {
	// The 3D scene.
	Input osb.Scene3d
}

// NewScene3dGenerateOptions creates Scene3dGenerateOptions with its required fields populated.
func NewScene3dGenerateOptions(input osb.Scene3d) Scene3dGenerateOptions {
	return Scene3dGenerateOptions{Input: input}
}

// A 3D scene sampling request.
type Scene3dStateOptions struct {
	// The sample time in milliseconds.
	Time float64
}

// NewScene3dStateOptions creates Scene3dStateOptions with its required fields populated.
func NewScene3dStateOptions(time float64) Scene3dStateOptions {
	return Scene3dStateOptions{Time: time}
}

// A `Scene3d.timeRange` request: read a scene's keyframed span.
type Scene3dTimeRangeOptions struct {
	// The scene to inspect.
	Scene osb.Scene3d
}

// NewScene3dTimeRangeOptions creates Scene3dTimeRangeOptions with its required fields populated.
func NewScene3dTimeRangeOptions(scene osb.Scene3d) Scene3dTimeRangeOptions {
	return Scene3dTimeRangeOptions{Scene: scene}
}

// A 3D scene camera factory request.
type SceneCamera3dCreateOptions struct {
	// An optional camera selection index.
	Index *int64
	// The 3D projection kind.
	Kind *osb.Camera3dKind
	// An optional camera name.
	Name *string
}

// A 2D scene camera factory request.
type SceneCameraCreateOptions struct {
	// An optional camera selection index.
	Index *int64
	// An optional camera name.
	Name *string
}

// A scene camera lookup request.
type SceneCameraLookupOptions struct {
	// The camera index to look up.
	Index *int32
	// The camera name to look up.
	Name *string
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
	Scene osb.Scene
}

// NewSceneGenerateOptions creates SceneGenerateOptions with its required fields populated.
func NewSceneGenerateOptions(scene osb.Scene) SceneGenerateOptions {
	return SceneGenerateOptions{Scene: scene}
}

// A scene object factory request with a target scene.
type SceneTargetOptions struct {
	// An optional layer.
	Layer *osb.OsbLayer
	// An optional object name.
	Name *string
	// The target scene.
	Scene *osb.Scene2d
	// The target 3D scene.
	Scene3d *osb.Scene3d
}

// A Douglas-Peucker simplification request.
type SimplifyOptions struct {
	// The polyline to simplify.
	Points []osb.Vector2
	// The maximum deviation to allow.
	Tolerance float64
}

// NewSimplifyOptions creates SimplifyOptions with its required fields populated.
func NewSimplifyOptions(points []osb.Vector2, tolerance float64) SimplifyOptions {
	return SimplifyOptions{Points: points, Tolerance: tolerance}
}

// Update a 2D sprite's state, flags and texture.
type Sprite2dConfigureOptions struct {
	// Whether the sprite starts additive.
	Additive *bool
	// The initial anchor offset.
	Anchor *osb.Vector2
	// The initial tint color.
	Color *osb.Color4
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// Whether the object starts horizontally flipped.
	FlipH *bool
	// Whether the object starts vertically flipped.
	FlipV *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
	// The initial opacity in `0..=1`.
	Opacity *float64
	// The sprite anchor origin.
	Origin *osb.OsbOrigin
	// The initial position.
	Position *osb.Vector2
	// The initial rotation in radians.
	Rotation *float64
	// The initial scale.
	Scale *osb.Vector2
	// The sprite texture path.
	TexturePath *string
}

// Create a 2D sprite node value.
type Sprite2dCreateOptions struct {
	// Whether the sprite composites additively.
	Additive *bool
	// Optional animation frame delay in milliseconds.
	FrameDelay *float64
	// Optional animation frame count.
	Frames *int32
	// Optional animation loop mode.
	LoopType *osb.OsbLoopType
	// An optional sprite node name for generator lookups.
	Name *string
	// The 2D anchor origin.
	Origin *osb.OsbOrigin
	// The sprite texture path.
	TexturePath string
}

// NewSprite2dCreateOptions creates Sprite2dCreateOptions with its required fields populated.
func NewSprite2dCreateOptions(texturePath string) Sprite2dCreateOptions {
	return Sprite2dCreateOptions{TexturePath: texturePath}
}

// Update a 3D sprite's state, flags and texture.
type Sprite3dConfigureOptions struct {
	// Whether the sprite starts additive.
	Additive *bool
	// The initial tint color.
	Color *osb.Color4
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// The object dimensions.
	Dimensions *osb.Vector3
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
	// The initial opacity in `0..=1`.
	Opacity *float64
	// The orientation quaternion.
	Orientation *osb.Vector4
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The local pivot.
	Pivot *osb.Vector3
	// The initial position.
	Position *osb.Vector3
	// The initial rotation.
	Rotation *osb.Vector3
	// The independent X rotation.
	RotationX *float64
	// The independent Y rotation.
	RotationY *float64
	// The independent Z rotation.
	RotationZ *float64
	// The initial scale.
	Scale *osb.Vector3
	// The child ordering strategy.
	Sorter *osb.SorterType
	// The sort key used by index sorters.
	SortIndex *float64
	// The texture path.
	TexturePath *string
	// The painter's-algorithm depth.
	ZDepth *float64
}

// Create a 3D sprite node value.
type Sprite3dCreateOptions struct {
	// Whether the sprite composites additively.
	Additive *bool
	// Optional animation frame delay in milliseconds.
	FrameDelay *float64
	// Optional animation frame count.
	Frames *int32
	// Optional animation loop mode.
	LoopType *osb.OsbLoopType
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
	Bounds *osb.Box2
	// An additional origin offset in texture pixels.
	OriginOffset *osb.Vector2
	// The sprite's bitmap size in pixels.
	Size osb.Vector2
	// The sample time in milliseconds.
	Time float64
}

// NewSpriteBoundsOptions creates SpriteBoundsOptions with its required fields populated.
func NewSpriteBoundsOptions(size osb.Vector2, time float64) SpriteBoundsOptions {
	return SpriteBoundsOptions{Size: size, Time: time}
}

// Clear commands of one kind on a sprite, optionally within a time range.
type SpriteClearCommandsOptions struct {
	// Split/trim overlapping commands at the cut boundaries (default `true`).
	CleanCut *bool
	// The range start in milliseconds (unbounded when omitted).
	FromTime *float64
	// The command kind to clear.
	Kind osb.StoryboardCommandKind
	// The range end in milliseconds (unbounded when omitted).
	ToTime *float64
}

// NewSpriteClearCommandsOptions creates SpriteClearCommandsOptions with its required fields populated.
func NewSpriteClearCommandsOptions(kind osb.StoryboardCommandKind) SpriteClearCommandsOptions {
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
	BitmapSize osb.Vector2
	// The projected sprite context.
	Context osb.ProjectionContext
	// The output directory.
	OutDir string
	// The subdivision strategy.
	Projection osb.SpriteProjection
	// The source sprite path.
	SourcePath string
}

// NewSpriteGenerateOptions creates SpriteGenerateOptions with its required fields populated.
func NewSpriteGenerateOptions(anchor []float64, bitmapSize osb.Vector2, context osb.ProjectionContext, outDir string, projection osb.SpriteProjection, sourcePath string) SpriteGenerateOptions {
	return SpriteGenerateOptions{Anchor: anchor, BitmapSize: bitmapSize, Context: context, OutDir: outDir, Projection: projection, SourcePath: sourcePath}
}

// Update a sprite's initial state, name or exclusion flag.
type SpriteInitialStateOptions struct {
	// The new initial additive flag.
	Additive *bool
	// The new initial color.
	Color *osb.Color4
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
	Origin *osb.OsbOrigin
	// The new initial position.
	Position *osb.Vector2
	// The new initial rotation in radians.
	Rotation *float64
	// The new initial scale.
	Scale *osb.Vector2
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
	ExportSettings *osb.ExportSettings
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
	PixelFormat *osb.PixelFormat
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
	Points []osb.Vector2
	// The total stroke width.
	Width float64
}

// NewStrokeOptions creates StrokeOptions with its required fields populated.
func NewStrokeOptions(points []osb.Vector2, width float64) StrokeOptions {
	return StrokeOptions{Points: points, Width: width}
}

// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
type SubdivisionOptions struct {
	// The sprite anchor in local `0..1` space.
	Anchor []float64
	// The source bitmap size.
	BitmapSize osb.Vector2
	// The projected sprite context.
	Context osb.ProjectionContext
	// The subdivision strategy.
	Projection osb.SpriteProjection
}

// NewSubdivisionOptions creates SubdivisionOptions with its required fields populated.
func NewSubdivisionOptions(anchor []float64, bitmapSize osb.Vector2, context osb.ProjectionContext, projection osb.SpriteProjection) SubdivisionOptions {
	return SubdivisionOptions{Anchor: anchor, BitmapSize: bitmapSize, Context: context, Projection: projection}
}

// A text layout/plane request.
type TextLayoutOptions struct {
	// The glyph atlas.
	Atlas osb.GlyphAtlas
	// The layout options.
	LayoutOptions *osb.TextOptions
	// The text.
	Text string
}

// NewTextLayoutOptions creates TextLayoutOptions with its required fields populated.
func NewTextLayoutOptions(atlas osb.GlyphAtlas, text string) TextLayoutOptions {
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
	Channel osb.Channel2d
	// The clip start time.
	Start *float64
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineAddOptions creates TimelineAddOptions with its required fields populated.
func NewTimelineAddOptions(channel osb.Channel2d, timeline osb.TimelineTree) TimelineAddOptions {
	return TimelineAddOptions{Channel: channel, Timeline: timeline}
}

// Return every clip in a timeline tree in shared time coordinates.
type TimelineAllClipsOptions struct {
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineAllClipsOptions creates TimelineAllClipsOptions with its required fields populated.
func NewTimelineAllClipsOptions(timeline osb.TimelineTree) TimelineAllClipsOptions {
	return TimelineAllClipsOptions{Timeline: timeline}
}

// Return the number of direct child timelines.
type TimelineChildCountOptions struct {
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineChildCountOptions creates TimelineChildCountOptions with its required fields populated.
func NewTimelineChildCountOptions(timeline osb.TimelineTree) TimelineChildCountOptions {
	return TimelineChildCountOptions{Timeline: timeline}
}

// Return the total number of clips across a timeline tree.
type TimelineClipCountOptions struct {
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineClipCountOptions creates TimelineClipCountOptions with its required fields populated.
func NewTimelineClipCountOptions(timeline osb.TimelineTree) TimelineClipCountOptions {
	return TimelineClipCountOptions{Timeline: timeline}
}

// Wire request for `TimelineContext.addScene` with its payload fields.
type TimelineContextAddSceneOptions struct {
	// The scene to add.
	Scene osb.Scene
	// The timeline to update.
	Timeline osb.TimelineContext
}

// NewTimelineContextAddSceneOptions creates TimelineContextAddSceneOptions with its required fields populated.
func NewTimelineContextAddSceneOptions(scene osb.Scene, timeline osb.TimelineContext) TimelineContextAddSceneOptions {
	return TimelineContextAddSceneOptions{Scene: scene, Timeline: timeline}
}

// Wire request for `TimelineContext.assignDifficulty` with its payload fields.
type TimelineContextAssignDifficultyOptions struct {
	// The `.osu` beatmap to assign as a difficulty.
	Beatmap osb.Beatmap
	// The target mapset name (defaults to the active mapset).
	Mapset *string
	// Whether to select the newly assigned difficulty (default `true`).
	Select *bool
	// The timeline to update.
	Timeline osb.TimelineContext
}

// NewTimelineContextAssignDifficultyOptions creates TimelineContextAssignDifficultyOptions with its required fields populated.
func NewTimelineContextAssignDifficultyOptions(beatmap osb.Beatmap, timeline osb.TimelineContext) TimelineContextAssignDifficultyOptions {
	return TimelineContextAssignDifficultyOptions{Beatmap: beatmap, Timeline: timeline}
}

// Wire request for `TimelineContext.assignMapset` with its payload fields.
type TimelineContextAssignMapsetOptions struct {
	// The mapset to assign (replaces a same-named mapset).
	Mapset osb.Mapset
	// Whether to select the newly assigned mapset (default `true`).
	Select *bool
	// The timeline to update.
	Timeline osb.TimelineContext
}

// NewTimelineContextAssignMapsetOptions creates TimelineContextAssignMapsetOptions with its required fields populated.
func NewTimelineContextAssignMapsetOptions(mapset osb.Mapset, timeline osb.TimelineContext) TimelineContextAssignMapsetOptions {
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
	Timeline osb.TimelineContext
}

// NewTimelineContextOptions creates TimelineContextOptions with its required fields populated.
func NewTimelineContextOptions(timeline osb.TimelineContext) TimelineContextOptions {
	return TimelineContextOptions{Timeline: timeline}
}

// Wire request for `TimelineContext.selectDifficulty` with its payload fields.
type TimelineContextSelectDifficultyOptions struct {
	// The difficulty name (`.osu` `version`) to activate.
	Difficulty string
	// The mapset name (defaults to the active mapset).
	Mapset *string
	// The timeline to update.
	Timeline osb.TimelineContext
}

// NewTimelineContextSelectDifficultyOptions creates TimelineContextSelectDifficultyOptions with its required fields populated.
func NewTimelineContextSelectDifficultyOptions(difficulty string, timeline osb.TimelineContext) TimelineContextSelectDifficultyOptions {
	return TimelineContextSelectDifficultyOptions{Difficulty: difficulty, Timeline: timeline}
}

// Wire request for `TimelineContext.selectMapset` with its payload fields.
type TimelineContextSelectMapsetOptions struct {
	// The mapset name to activate.
	Name string
	// The timeline to update.
	Timeline osb.TimelineContext
}

// NewTimelineContextSelectMapsetOptions creates TimelineContextSelectMapsetOptions with its required fields populated.
func NewTimelineContextSelectMapsetOptions(name string, timeline osb.TimelineContext) TimelineContextSelectMapsetOptions {
	return TimelineContextSelectMapsetOptions{Name: name, Timeline: timeline}
}

// A timeline context info query at a time.
type TimelineContextTimeOptions struct {
	// The time in milliseconds used for the BPM sample (default `0`).
	Time *float64
	// The timeline to inspect.
	Timeline osb.TimelineContext
}

// NewTimelineContextTimeOptions creates TimelineContextTimeOptions with its required fields populated.
func NewTimelineContextTimeOptions(timeline osb.TimelineContext) TimelineContextTimeOptions {
	return TimelineContextTimeOptions{Timeline: timeline}
}

// Return a timeline tree's latest clip end time.
type TimelineDurationOptions struct {
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineDurationOptions creates TimelineDurationOptions with its required fields populated.
func NewTimelineDurationOptions(timeline osb.TimelineTree) TimelineDurationOptions {
	return TimelineDurationOptions{Timeline: timeline}
}

// Flatten a timeline tree and resolve every clip to absolute time.
type TimelineFlushOptions struct {
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineFlushOptions creates TimelineFlushOptions with its required fields populated.
func NewTimelineFlushOptions(timeline osb.TimelineTree) TimelineFlushOptions {
	return TimelineFlushOptions{Timeline: timeline}
}

// Add a child timeline group and return the updated timeline.
type TimelineGroupOptions struct {
	// The child timeline to group.
	Child *osb.TimelineTree
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineGroupOptions creates TimelineGroupOptions with its required fields populated.
func NewTimelineGroupOptions(timeline osb.TimelineTree) TimelineGroupOptions {
	return TimelineGroupOptions{Timeline: timeline}
}

// Overlay another timeline's clips and children onto a timeline.
type TimelineMergeOptions struct {
	// The other timeline.
	Other osb.TimelineTree
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineMergeOptions creates TimelineMergeOptions with its required fields populated.
func NewTimelineMergeOptions(other osb.TimelineTree, timeline osb.TimelineTree) TimelineMergeOptions {
	return TimelineMergeOptions{Other: other, Timeline: timeline}
}

// Tile a timeline several times, optionally ping-ponging alternate copies.
type TimelineRepeatOptions struct {
	// The repeat count.
	Count *int32
	// Whether alternating copies ping-pong.
	PingPong *bool
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineRepeatOptions creates TimelineRepeatOptions with its required fields populated.
func NewTimelineRepeatOptions(timeline osb.TimelineTree) TimelineRepeatOptions {
	return TimelineRepeatOptions{Timeline: timeline}
}

// Reverse a timeline in time about a start and end time.
type TimelineReverseOptions struct {
	// The range end.
	End *float64
	// The range start.
	Start *float64
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineReverseOptions creates TimelineReverseOptions with its required fields populated.
func NewTimelineReverseOptions(timeline osb.TimelineTree) TimelineReverseOptions {
	return TimelineReverseOptions{Timeline: timeline}
}

// Scale a timeline in time about an anchor by a factor.
type TimelineScaleOptions struct {
	// The scaling anchor time.
	Anchor *float64
	// The scaling factor.
	Factor float64
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineScaleOptions creates TimelineScaleOptions with its required fields populated.
func NewTimelineScaleOptions(factor float64, timeline osb.TimelineTree) TimelineScaleOptions {
	return TimelineScaleOptions{Factor: factor, Timeline: timeline}
}

// Shift a timeline and its children by a delta in milliseconds.
type TimelineShiftOptions struct {
	// The shift delta.
	Delta float64
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineShiftOptions creates TimelineShiftOptions with its required fields populated.
func NewTimelineShiftOptions(delta float64, timeline osb.TimelineTree) TimelineShiftOptions {
	return TimelineShiftOptions{Delta: delta, Timeline: timeline}
}

// Extract a sub-timeline over a time range and rebase it to zero.
type TimelineSliceOptions struct {
	// The slice end.
	End *float64
	// The slice start.
	Start float64
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineSliceOptions creates TimelineSliceOptions with its required fields populated.
func NewTimelineSliceOptions(start float64, timeline osb.TimelineTree) TimelineSliceOptions {
	return TimelineSliceOptions{Start: start, Timeline: timeline}
}

// Offset each clip in a timeline by an index times a step.
type TimelineStaggerOptions struct {
	// The stagger step.
	Step float64
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineStaggerOptions creates TimelineStaggerOptions with its required fields populated.
func NewTimelineStaggerOptions(step float64, timeline osb.TimelineTree) TimelineStaggerOptions {
	return TimelineStaggerOptions{Step: step, Timeline: timeline}
}

// Return a timeline's occupied start and end time, or null when empty.
type TimelineTimeRangeOptions struct {
	// The timeline tree.
	Timeline osb.TimelineTree
}

// NewTimelineTimeRangeOptions creates TimelineTimeRangeOptions with its required fields populated.
func NewTimelineTimeRangeOptions(timeline osb.TimelineTree) TimelineTimeRangeOptions {
	return TimelineTimeRangeOptions{Timeline: timeline}
}

// A stateless `Beatmap.timingTicks` request.
type TimingTickOptions struct {
	// The range end time in milliseconds.
	EndTime float64
	// The subdivision count per beat (for example `4` for quarter beats).
	SnapDivisor int32
	// The range start time in milliseconds.
	StartTime float64
}

// NewTimingTickOptions creates TimingTickOptions with its required fields populated.
func NewTimingTickOptions(endTime float64, snapDivisor int32, startTime float64) TimingTickOptions {
	return TimingTickOptions{EndTime: endTime, SnapDivisor: snapDivisor, StartTime: startTime}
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

// Update a 2D triangle's state, flags and geometry.
type Triangle2dConfigureOptions struct {
	// Whether the sprite starts additive.
	Additive *bool
	// The initial anchor offset.
	Anchor *osb.Vector2
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The initial tint color.
	Color *osb.Color4
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// Whether the object starts horizontally flipped.
	FlipH *bool
	// Whether the object starts vertically flipped.
	FlipV *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
	// The initial opacity in `0..=1`.
	Opacity *float64
	// The sprite anchor origin.
	Origin *osb.OsbOrigin
	// The triangle point channels.
	Points []osb.Channel2d
	// The initial position.
	Position *osb.Vector2
	// The initial rotation in radians.
	Rotation *float64
	// The initial scale.
	Scale *osb.Vector2
	// The sprite texture path.
	TexturePath *string
}

// Create a 2D triangle node with optional texture, origin and bitmap size.
type Triangle2dCreateOptions struct {
	// The texture size used for scale conversion.
	BitmapSize []float64
	// An optional triangle node name for generator lookups.
	Name *string
	// The triangle anchor origin.
	Origin *osb.OsbOrigin
	// The triangle texture path.
	TexturePath string
}

// NewTriangle2dCreateOptions creates Triangle2dCreateOptions with its required fields populated.
func NewTriangle2dCreateOptions(texturePath string) Triangle2dCreateOptions {
	return Triangle2dCreateOptions{TexturePath: texturePath}
}

// Update a 3D triangle's state, flags and geometry.
type Triangle3dConfigureOptions struct {
	// Whether the sprite starts additive.
	Additive *bool
	// The texture size used for scale conversion.
	BitmapSize []float64
	// The initial tint color.
	Color *osb.Color4
	// The command split threshold for `.osb` export.
	CommandSplitThreshold *float64
	// The object dimensions.
	Dimensions *osb.Vector3
	// Whether depth-of-field processing is disabled.
	DofDisabled *bool
	// The active depth-of-field level.
	DofLevel *int32
	// Whether the object is excluded from output.
	Exclude *bool
	// The osu! layer assignment.
	Layer *osb.OsbLayer
	// Whether level-of-detail processing is disabled.
	LodDisabled *bool
	// The active level-of-detail level.
	LodLevel *int32
	// A label for debugging.
	Name *string
	// The initial opacity in `0..=1`.
	Opacity *float64
	// The orientation quaternion.
	Orientation *osb.Vector4
	// The sprite anchor origin id (`0..8`).
	Origin *int32
	// The local pivot.
	Pivot *osb.Vector3
	// The triangle point channels.
	Points [][]osb.Keyframe3
	// The initial position.
	Position *osb.Vector3
	// The initial rotation.
	Rotation *osb.Vector3
	// The independent X rotation.
	RotationX *float64
	// The independent Y rotation.
	RotationY *float64
	// The independent Z rotation.
	RotationZ *float64
	// The initial scale.
	Scale *osb.Vector3
	// The child ordering strategy.
	Sorter *osb.SorterType
	// The sort key used by index sorters.
	SortIndex *float64
	// The texture path.
	TexturePath *string
	// The painter's-algorithm depth.
	ZDepth *float64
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
	Camera osb.SceneCameraValue
}

// NewWorldAddCameraOptions creates WorldAddCameraOptions with its required fields populated.
func NewWorldAddCameraOptions(camera osb.SceneCameraValue) WorldAddCameraOptions {
	return WorldAddCameraOptions{Camera: camera}
}

// Wire request for `World.addScene` with its payload fields.
type WorldAddSceneOptions struct {
	// The scene to add.
	Scene osb.Scene
}

// NewWorldAddSceneOptions creates WorldAddSceneOptions with its required fields populated.
func NewWorldAddSceneOptions(scene osb.Scene) WorldAddSceneOptions {
	return WorldAddSceneOptions{Scene: scene}
}

// Wire request for `World.addTimeline` with its payload fields.
type WorldAddTimelineOptions struct {
	// The timeline to add.
	Timeline osb.TimelineContext
}

// NewWorldAddTimelineOptions creates WorldAddTimelineOptions with its required fields populated.
func NewWorldAddTimelineOptions(timeline osb.TimelineContext) WorldAddTimelineOptions {
	return WorldAddTimelineOptions{Timeline: timeline}
}

// Wire request for `World.create` / `Generator.createWorld` with its payload fields.
type WorldCreateOptions struct {
	// Top-level nodes hosted by the world; they inherit the world node transform.
	Children []osb.Node3d
	// World-root tint keyframes applied to elements in the world.
	Color []osb.Keyframe4
	// Optionally create an initial empty scene of this dimension in the world.
	Kind *osb.DimensionKind
	// An optional label for the world.
	Name *string
	// World-root opacity keyframes applied to elements in the world.
	Opacity []osb.Keyframe1
	// World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world.
	Orientation []osb.Keyframe4
	// World-root pivot keyframes applied to elements in the world.
	Pivot []osb.Keyframe3
	// World-root position keyframes applied to elements in the world.
	Position []osb.Keyframe3
	// World-root Euler rotation keyframes in radians applied to elements in the world.
	Rotation []osb.Keyframe3
	// World-root X-axis rotation keyframes applied to elements in the world.
	RotationX []osb.Keyframe1
	// World-root Y-axis rotation keyframes applied to elements in the world.
	RotationY []osb.Keyframe1
	// World-root Z-axis rotation keyframes applied to elements in the world.
	RotationZ []osb.Keyframe1
	// World-root scale keyframes applied to elements in the world.
	Scale []osb.Keyframe3
	// The world space configuration.
	Space *osb.WorldSpace
	// The world node's per-field transform timeline applied to elements in the world.
	Timeline *osb.TransformTimeline3d
	// World-root depth-offset keyframes applied to elements in the world.
	ZDepth []osb.Keyframe1
}

// A world distance query (LOD/DOF).
type WorldDistanceOptions struct {
	// The distance in world units.
	Distance float64
}

// NewWorldDistanceOptions creates WorldDistanceOptions with its required fields populated.
func NewWorldDistanceOptions(distance float64) WorldDistanceOptions {
	return WorldDistanceOptions{Distance: distance}
}

// Wire request for `World.generate` with its payload fields.
type WorldGenerateOptions struct {
	// The bake options.
	Options *osb.BakeOptions
}

// A world active-selection query at a time.
type WorldTimeOptions struct {
	// The query time in milliseconds (any time when omitted).
	Time *float64
}

// Global options for a Generator runtime.
type GeneratorOptions struct {
	GeneratorContextOptions
	// The client configuration used to execute generated API requests.
	Configuration *osb.Configuration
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
