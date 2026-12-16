#nullable disable
using System;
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
/// A timing query against a beatmap model.
/// </summary>
public sealed class BeatmapTimeOptions
{
    /// <summary>
    /// The beatmap model whose timing is queried.
    /// </summary>
    public Beatmap Beatmap { get; set; }

    /// <summary>
    /// The query time in milliseconds.
    /// </summary>
    public double Time { get; set; }
}

/// <summary>
/// A request that carries a beatmap model for property inspection.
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
    public Camera2d Camera { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }
}

/// <summary>
/// Create an empty 3D camera value of the requested kind.
/// </summary>
public sealed class Camera3dCreateOptions
{
    /// <summary>
    /// The camera projection (default perspective).
    /// </summary>
    public Camera3dKind? Kind { get; set; }
}

/// <summary>
/// Linearize a normalized device depth value through the camera's clip planes.
/// </summary>
public sealed class Camera3dLinearizeZOptions
{
    /// <summary>
    /// The sampled camera state.
    /// </summary>
    public Camera3dState Camera { get; set; }

    /// <summary>
    /// The normalized device depth.
    /// </summary>
    public double Z { get; set; }
}

/// <summary>
/// Evaluate the camera's near/far distance fade opacity at a depth.
/// </summary>
public sealed class Camera3dOpacityAtOptions
{
    /// <summary>
    /// The sampled camera state.
    /// </summary>
    public Camera3dState Camera { get; set; }

    /// <summary>
    /// The projected `w` distance.
    /// </summary>
    public double Distance { get; set; }
}

/// <summary>
/// A request to sample a 3D camera.
/// </summary>
public sealed class Camera3dStateOptions
{
    /// <summary>
    /// The camera to sample.
    /// </summary>
    public Camera3d Camera { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }
}

/// <summary>
/// Project a 3D point through the camera into screen-space x, y, depth and w.
/// </summary>
public sealed class Camera3dToScreenSpaceOptions
{
    /// <summary>
    /// The sampled camera state.
    /// </summary>
    public Camera3dState Camera { get; set; }

    /// <summary>
    /// The world-space point to project.
    /// </summary>
    public Vector3 Point { get; set; }

    /// <summary>
    /// The world-view-projection transform.
    /// </summary>
    public Matrix4 Transform { get; set; }
}

/// <summary>
/// Rotate a color's HSL hue by the given angle in degrees.
/// </summary>
public sealed class ColorAdjustHueOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The hue rotation in degrees.
    /// </summary>
    public double Degrees { get; set; }
}

/// <summary>
/// Apply a named color operation to every keyframe in a color channel.
/// </summary>
public sealed class ColorApplyChannelOptions
{
    /// <summary>
    /// The target alpha.
    /// </summary>
    public double? Alpha { get; set; }

    /// <summary>
    /// The operation amount.
    /// </summary>
    public double? Amount { get; set; }

    /// <summary>
    /// The color keyframe channel.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// The component index.
    /// </summary>
    public int? Component { get; set; }

    /// <summary>
    /// The hue rotation in degrees.
    /// </summary>
    public double? Degrees { get; set; }

    /// <summary>
    /// The named color operation.
    /// </summary>
    public string Op { get; set; }

    /// <summary>
    /// The second color for `mix`.
    /// </summary>
    public Color4 Other { get; set; }

    /// <summary>
    /// The color space.
    /// </summary>
    public string Space { get; set; }

    /// <summary>
    /// The numeric component operand applied to each channel keyframe.
    /// </summary>
    public double? Value { get; set; }

    /// <summary>
    /// The mixing weight.
    /// </summary>
    public double? Weight { get; set; }
}

/// <summary>
/// Apply a named color operation to a single color.
/// </summary>
public sealed class ColorApplyOptions
{
    /// <summary>
    /// The target alpha.
    /// </summary>
    public double? Alpha { get; set; }

    /// <summary>
    /// The operation amount.
    /// </summary>
    public double? Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The component index.
    /// </summary>
    public int? Component { get; set; }

    /// <summary>
    /// The hue rotation in degrees.
    /// </summary>
    public double? Degrees { get; set; }

    /// <summary>
    /// The named color operation.
    /// </summary>
    public string Op { get; set; }

    /// <summary>
    /// The second color for `mix`.
    /// </summary>
    public Color4 Other { get; set; }

    /// <summary>
    /// The color space.
    /// </summary>
    public string Space { get; set; }

    /// <summary>
    /// The numeric component operand for the color operation.
    /// </summary>
    public double? Value { get; set; }

    /// <summary>
    /// The mixing weight.
    /// </summary>
    public double? Weight { get; set; }
}

/// <summary>
/// Return the color with its HSL hue rotated by 180 degrees.
/// </summary>
public sealed class ColorComplementOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }
}

/// <summary>
/// Reduce a color's HSL lightness by the given amount.
/// </summary>
public sealed class ColorDarkenOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }
}

/// <summary>
/// Reduce a color's HSL saturation by the given amount.
/// </summary>
public sealed class ColorDesaturateOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }
}

/// <summary>
/// Raise a color's alpha channel by the given amount.
/// </summary>
public sealed class ColorFadeInOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }
}

/// <summary>
/// Lower a color's alpha channel by the given amount.
/// </summary>
public sealed class ColorFadeOutOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }
}

/// <summary>
/// Set a color's alpha channel to the given alpha value.
/// </summary>
public sealed class ColorFadeOptions
{
    /// <summary>
    /// The target alpha.
    /// </summary>
    public double Alpha { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }
}

/// <summary>
/// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
/// </summary>
public sealed class ColorFromSpaceOptions
{
    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public string Space { get; set; }

    /// <summary>
    /// The color components in the source space.
    /// </summary>
    public List<double> Value { get; set; }
}

/// <summary>
/// Build a color keyframe channel by sampling a gradient across a time range.
/// </summary>
public sealed class ColorGradientChannelOptions
{
    /// <summary>
    /// The sample count (default `16`).
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The range end.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// Whether the gradient repeats.
    /// </summary>
    public bool? Repeat { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public string Space { get; set; }

    /// <summary>
    /// The range start.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// The gradient stops.
    /// </summary>
    public List<ColorStop> Stops { get; set; }
}

/// <summary>
/// Sample a multi-stop gradient at a normalized time in the chosen color space.
/// </summary>
public sealed class ColorGradientOptions
{
    /// <summary>
    /// Whether the gradient repeats.
    /// </summary>
    public bool? Repeat { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public string Space { get; set; }

    /// <summary>
    /// The gradient stops.
    /// </summary>
    public List<ColorStop> Stops { get; set; }

    /// <summary>
    /// The sample time.
    /// </summary>
    public double T { get; set; }
}

/// <summary>
/// Drop HSL saturation to zero while preserving lightness and alpha.
/// </summary>
public sealed class ColorGrayscaleOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }
}

/// <summary>
/// Invert RGB channels while keeping alpha unchanged.
/// </summary>
public sealed class ColorInvertOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }
}

/// <summary>
/// Raise a color's HSL lightness by the given amount.
/// </summary>
public sealed class ColorLightenOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }
}

/// <summary>
/// Blend two colors using a weighted mix that accounts for alpha.
/// </summary>
public sealed class ColorMixOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The second color.
    /// </summary>
    public Color4 Other { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public string Space { get; set; }

    /// <summary>
    /// The mixing weight (default `0.5`).
    /// </summary>
    public double? Weight { get; set; }
}

/// <summary>
/// Offset every keyframe in a color channel by a per-component delta.
/// </summary>
public sealed class ColorOffsetChannelOptions
{
    /// <summary>
    /// The color keyframe channel.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// The per-component delta.
    /// </summary>
    public List<double> Delta { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public string Space { get; set; }
}

/// <summary>
/// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
/// </summary>
public sealed class ColorOffsetOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The per-component delta.
    /// </summary>
    public List<double> Delta { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public string Space { get; set; }
}

/// <summary>
/// Increase a color's alpha channel by the given amount.
/// </summary>
public sealed class ColorOpacifyOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }
}

/// <summary>
/// Jitter every keyframe of a color channel within seeded per-component ranges.
/// </summary>
public sealed class ColorRandomizeChannelOptions
{
    /// <summary>
    /// The color keyframe channel.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// The maximum component offset.
    /// </summary>
    public List<double> Max { get; set; }

    /// <summary>
    /// The minimum component offset.
    /// </summary>
    public List<double> Min { get; set; }

    /// <summary>
    /// The deterministic randomization seed.
    /// </summary>
    public int? Seed { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public string Space { get; set; }
}

/// <summary>
/// Jitter a color's components within seeded per-component ranges in the chosen space.
/// </summary>
public sealed class ColorRandomizeOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The maximum component offset.
    /// </summary>
    public List<double> Max { get; set; }

    /// <summary>
    /// The minimum component offset.
    /// </summary>
    public List<double> Min { get; set; }

    /// <summary>
    /// The deterministic randomization seed.
    /// </summary>
    public int? Seed { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public string Space { get; set; }
}

/// <summary>
/// Rotate a color's HSL hue by the given angle in degrees.
/// </summary>
public sealed class ColorRotateHueOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The hue rotation in degrees.
    /// </summary>
    public double Degrees { get; set; }
}

/// <summary>
/// Raise a color's HSL saturation by the given amount.
/// </summary>
public sealed class ColorSaturateOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }
}

/// <summary>
/// Multiply every keyframe of a color channel by a per-component factor.
/// </summary>
public sealed class ColorScaleChannelOptions
{
    /// <summary>
    /// The color keyframe channel.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// The per-component factor.
    /// </summary>
    public List<double> Factor { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public string Space { get; set; }
}

/// <summary>
/// Multiply a color's components by a per-component factor in the chosen color space.
/// </summary>
public sealed class ColorScaleOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The per-component factor.
    /// </summary>
    public List<double> Factor { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public string Space { get; set; }
}

/// <summary>
/// Replace one component of a color in the chosen color space.
/// </summary>
public sealed class ColorSetComponentOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The component index.
    /// </summary>
    public int Component { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public string Space { get; set; }

    /// <summary>
    /// The new component value.
    /// </summary>
    public double Value { get; set; }
}

/// <summary>
/// Mix a color toward black by the given weight.
/// </summary>
public sealed class ColorShadeOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public string Space { get; set; }

    /// <summary>
    /// The shade weight (default `0.5`).
    /// </summary>
    public double? Weight { get; set; }
}

/// <summary>
/// Mix a color toward white by the given weight.
/// </summary>
public sealed class ColorTintOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public string Space { get; set; }

    /// <summary>
    /// The tint weight (default `0.5`).
    /// </summary>
    public double? Weight { get; set; }
}

/// <summary>
/// Convert a color to an (x, y, z, w) tuple in the chosen color space.
/// </summary>
public sealed class ColorToSpaceOptions
{
    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The color space (default `rgb`).
    /// </summary>
    public string Space { get; set; }
}

/// <summary>
/// Decrease a color's alpha channel by the given amount.
/// </summary>
public sealed class ColorTransparentizeOptions
{
    /// <summary>
    /// The operation amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }
}

/// <summary>
/// Return a color with its alpha channel set to the given value.
/// </summary>
public sealed class ColorWithAlphaOptions
{
    /// <summary>
    /// The target alpha.
    /// </summary>
    public double Alpha { get; set; }

    /// <summary>
    /// The input color.
    /// </summary>
    public Color4 Color { get; set; }
}

/// <summary>
/// Snap command times to a beat grid and quantize scalar values to a step.
/// </summary>
public sealed class CommandAlignCommandsOptions
{
    /// <summary>
    /// The beat duration.
    /// </summary>
    public double? Beat { get; set; }

    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The alignment offset.
    /// </summary>
    public double? Offset { get; set; }

    /// <summary>
    /// The alignment subdivision.
    /// </summary>
    public int? Subdivision { get; set; }

    /// <summary>
    /// The value quantization step.
    /// </summary>
    public double? ValueStep { get; set; }
}

/// <summary>
/// Re-ease command spans using a cubic-bezier control curve.
/// </summary>
public sealed class CommandApplyBezierOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The command kind.
    /// </summary>
    public StoryboardCommandKind Kind { get; set; }

    /// <summary>
    /// The sample count.
    /// </summary>
    public int? Samples { get; set; }

    /// <summary>
    /// The cubic-bezier x1 control point.
    /// </summary>
    public double X1 { get; set; }

    /// <summary>
    /// The cubic-bezier x2 control point.
    /// </summary>
    public double X2 { get; set; }

    /// <summary>
    /// The cubic-bezier y1 control point.
    /// </summary>
    public double Y1 { get; set; }

    /// <summary>
    /// The cubic-bezier y2 control point.
    /// </summary>
    public double Y2 { get; set; }
}

/// <summary>
/// Re-ease command spans using the requested easing function.
/// </summary>
public sealed class CommandApplyEasingOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public Easing Easing { get; set; }

    /// <summary>
    /// The command kind.
    /// </summary>
    public StoryboardCommandKind Kind { get; set; }

    /// <summary>
    /// The sample count.
    /// </summary>
    public int? Samples { get; set; }
}

/// <summary>
/// Clone a command set several times, shifting each copy by an offset in milliseconds.
/// </summary>
public sealed class CommandDuplicateCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The duplication count.
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The duplication time offset.
    /// </summary>
    public double? Offset { get; set; }
}

/// <summary>
/// Keep only commands matching the kind or time range.
/// </summary>
public sealed class CommandFilterCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The range end.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// A command kind filter.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The range start.
    /// </summary>
    public double? Start { get; set; }
}

/// <summary>
/// Collapse commands to a single constant span using the chosen flatten mode.
/// </summary>
public sealed class CommandFlattenCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// A command kind filter.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The flatten mode.
    /// </summary>
    public string Mode { get; set; }

    /// <summary>
    /// The constant value when `mode` is `value`.
    /// </summary>
    public double? Value { get; set; }
}

/// <summary>
/// Map scalar command values through a scale and offset transform.
/// </summary>
public sealed class CommandMapCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The value offset.
    /// </summary>
    public double? ValueOffset { get; set; }

    /// <summary>
    /// The value scale.
    /// </summary>
    public double? ValueScale { get; set; }
}

/// <summary>
/// Merge adjacent continuous commands of the same kind within a tolerance.
/// </summary>
public sealed class CommandMergeCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The merge tolerance.
    /// </summary>
    public double? Tolerance { get; set; }
}

/// <summary>
/// Round command times and scalar values to the requested steps.
/// </summary>
public sealed class CommandQuantizeCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The time quantization step.
    /// </summary>
    public double? TimeStep { get; set; }

    /// <summary>
    /// The value quantization step.
    /// </summary>
    public double? ValueStep { get; set; }
}

/// <summary>
/// Add seeded jitter to command endpoint values within a range.
/// </summary>
public sealed class CommandRandomizeCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The randomization maximum.
    /// </summary>
    public double? Max { get; set; }

    /// <summary>
    /// The randomization minimum.
    /// </summary>
    public double? Min { get; set; }

    /// <summary>
    /// The deterministic randomization seed.
    /// </summary>
    public int? Seed { get; set; }
}

/// <summary>
/// Remove commands matching the kind or time range.
/// </summary>
public sealed class CommandRemoveCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The range end.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// A command kind filter.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The range start.
    /// </summary>
    public double? Start { get; set; }
}

/// <summary>
/// A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4`
/// depending on `kind`.
/// </summary>
public sealed class CommandOptions
{
    /// <summary>
    /// An optional CSS-style cubic-bezier custom easing.
    /// </summary>
    public CubicBezierEasing CubicBezier { get; set; }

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
/// Reverse command order and values in time about a span.
/// </summary>
public sealed class CommandReverseCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The range end.
    /// </summary>
    public double End { get; set; }

    /// <summary>
    /// The range start.
    /// </summary>
    public double Start { get; set; }
}

/// <summary>
/// Scale command times about an anchor by a factor.
/// </summary>
public sealed class CommandScaleCommandsOptions
{
    /// <summary>
    /// The scaling anchor time.
    /// </summary>
    public double? Anchor { get; set; }

    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The scaling factor.
    /// </summary>
    public double Factor { get; set; }
}

/// <summary>
/// Select commands matching a kind and/or time range without mutating the input.
/// </summary>
public sealed class CommandSelectCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The range end.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// A command kind filter.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The range start.
    /// </summary>
    public double? Start { get; set; }
}

/// <summary>
/// Set the easing function on every command in the set.
/// </summary>
public sealed class CommandSetEasingOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public Easing Easing { get; set; }
}

/// <summary>
/// Shift every command's start and end time by a delta in milliseconds.
/// </summary>
public sealed class CommandShiftCommandsOptions
{
    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The shift delta.
    /// </summary>
    public double Delta { get; set; }
}

/// <summary>
/// Split commands spanning a time into two linear pieces.
/// </summary>
public sealed class CommandSplitCommandsOptions
{
    /// <summary>
    /// The split time.
    /// </summary>
    public double At { get; set; }

    /// <summary>
    /// The input commands.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }
}

/// <summary>
/// A property query against a control point.
/// </summary>
public sealed class ControlPointValueOptions
{
    /// <summary>
    /// The control point whose properties are queried.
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
    /// The target layer name.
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
    /// The target layer name.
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
    /// The target layer name.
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
/// Scale a difficulty setting between min, mid and max across difficulty 0..10.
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
/// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
/// </summary>
public sealed class EasingAmplifyBezierOptions
{
    /// <summary>
    /// The amplification amount (default `2`).
    /// </summary>
    public double? Amount { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// The cubic-bezier x1 control point.
    /// </summary>
    public double X1 { get; set; }

    /// <summary>
    /// The cubic-bezier x2 control point.
    /// </summary>
    public double X2 { get; set; }

    /// <summary>
    /// The cubic-bezier y1 control point.
    /// </summary>
    public double Y1 { get; set; }

    /// <summary>
    /// The cubic-bezier y2 control point.
    /// </summary>
    public double Y2 { get; set; }
}

/// <summary>
/// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
/// </summary>
public sealed class EasingAmplifyEasingOptions
{
    /// <summary>
    /// The amplification amount.
    /// </summary>
    public double Amount { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public Easing Easing { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }
}

/// <summary>
/// Evaluate a cubic-bezier easing curve at normalized time t.
/// </summary>
public sealed class EasingBezierValueOptions
{
    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// The cubic-bezier x1 control point.
    /// </summary>
    public double X1 { get; set; }

    /// <summary>
    /// The cubic-bezier x2 control point.
    /// </summary>
    public double X2 { get; set; }

    /// <summary>
    /// The cubic-bezier y1 control point.
    /// </summary>
    public double Y1 { get; set; }

    /// <summary>
    /// The cubic-bezier y2 control point.
    /// </summary>
    public double Y2 { get; set; }
}

/// <summary>
/// Blend the outputs of two easing functions by an amount in 0..1.
/// </summary>
public sealed class EasingBlendEasingOptions
{
    /// <summary>
    /// The first easing.
    /// </summary>
    public Easing A { get; set; }

    /// <summary>
    /// The blend amount (default `0.5`).
    /// </summary>
    public double? Amount { get; set; }

    /// <summary>
    /// The second easing.
    /// </summary>
    public Easing B { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }
}

/// <summary>
/// Compose two easing functions as outer(inner(t)).
/// </summary>
public sealed class EasingComposeEasingOptions
{
    /// <summary>
    /// The inner easing.
    /// </summary>
    public Easing Inner { get; set; }

    /// <summary>
    /// The outer easing.
    /// </summary>
    public Easing Outer { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }
}

/// <summary>
/// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
/// </summary>
public sealed class EasingMirrorEasingOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public Easing Easing { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }
}

/// <summary>
/// Run an easing forward over the first half and backward over the second.
/// </summary>
public sealed class EasingPingPongEasingOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public Easing Easing { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }
}

/// <summary>
/// Evaluate a piecewise easing remap defined by segments.
/// </summary>
public sealed class EasingRemapEasingOptions
{
    /// <summary>
    /// The piecewise remap segments.
    /// </summary>
    public List<EasingSegment> Segments { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }
}

/// <summary>
/// Tile an easing function a number of times across normalized time.
/// </summary>
public sealed class EasingRepeatEasingOptions
{
    /// <summary>
    /// The repeat count (default `2`).
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public Easing Easing { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }
}

/// <summary>
/// Time-reverse an easing function while keeping the endpoints fixed.
/// </summary>
public sealed class EasingReverseEasingOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public Easing Easing { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }
}

/// <summary>
/// Sample a cubic-bezier easing curve into a list of values.
/// </summary>
public sealed class EasingSampleBezierOptions
{
    /// <summary>
    /// The sample count (default `8`).
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The cubic-bezier x1 control point.
    /// </summary>
    public double X1 { get; set; }

    /// <summary>
    /// The cubic-bezier x2 control point.
    /// </summary>
    public double X2 { get; set; }

    /// <summary>
    /// The cubic-bezier y1 control point.
    /// </summary>
    public double Y1 { get; set; }

    /// <summary>
    /// The cubic-bezier y2 control point.
    /// </summary>
    public double Y2 { get; set; }
}

/// <summary>
/// Sample a named easing function into a list of evenly spaced values.
/// </summary>
public sealed class EasingSampleEasingOptions
{
    /// <summary>
    /// The sample count (default `8`).
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public Easing Easing { get; set; }
}

/// <summary>
/// Return the stagger offset for an element index and step.
/// </summary>
public sealed class EasingStaggerEasingOptions
{
    /// <summary>
    /// The stagger index.
    /// </summary>
    public int Index { get; set; }

    /// <summary>
    /// The stagger step.
    /// </summary>
    public double Step { get; set; }
}

/// <summary>
/// Evaluate an easing over a subrange by remapping normalized time before applying it.
/// </summary>
public sealed class EasingStretchEasingOptions
{
    /// <summary>
    /// The easing function.
    /// </summary>
    public Easing Easing { get; set; }

    /// <summary>
    /// The remap range start.
    /// </summary>
    public double From { get; set; }

    /// <summary>
    /// The normalized time.
    /// </summary>
    public double T { get; set; }

    /// <summary>
    /// The remap range end.
    /// </summary>
    public double To { get; set; }
}

/// <summary>
/// A named-or-custom easing evaluation request.
/// </summary>
public sealed class EasingValueOptions
{
    /// <summary>
    /// A CSS-style cubic-bezier easing.
    /// </summary>
    public CubicBezierEasing CubicBezier { get; set; }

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
/// A direct `.osb` export request from raw text.
/// </summary>
public sealed class ExportOsbOptions
{
    /// <summary>
    /// Optional writer/export settings.
    /// </summary>
    public ExportSettings ExportSettings { get; set; }

    /// <summary>
    /// The `.osb` storyboard text to re-export.
    /// </summary>
    public string Text { get; set; }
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
/// A direct `.osb` export request from a storyboard model.
/// </summary>
public sealed class ExportStoryboardOptions
{
    /// <summary>
    /// Optional writer/export settings.
    /// </summary>
    public ExportSettings ExportSettings { get; set; }

    /// <summary>
    /// The storyboard model to export.
    /// </summary>
    public Storyboard Storyboard { get; set; }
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
/// A generator runtime difficulty assignment request.
/// </summary>
public sealed class GeneratorAssignDifficultyOptions
{
    /// <summary>
    /// The `.osu` beatmap difficulty to assign.
    /// </summary>
    public Beatmap Beatmap { get; set; }

    /// <summary>
    /// The target mapset name (defaults to the active mapset).
    /// </summary>
    public string Mapset { get; set; }

    /// <summary>
    /// Whether to activate the difficulty (default `true`).
    /// </summary>
    public bool? Select { get; set; }

    /// <summary>
    /// The target timeline index (defaults to the active timeline).
    /// </summary>
    public int? Timeline { get; set; }
}

/// <summary>
/// A generator runtime mapset assignment request.
/// </summary>
public sealed class GeneratorAssignMapsetOptions
{
    /// <summary>
    /// The mapset to assign.
    /// </summary>
    public Mapset Mapset { get; set; }

    /// <summary>
    /// Whether to activate the mapset (default `true`).
    /// </summary>
    public bool? Select { get; set; }

    /// <summary>
    /// The target timeline index (defaults to the active timeline).
    /// </summary>
    public int? Timeline { get; set; }
}

/// <summary>
/// Create a 2D camera value for a generator runtime.
/// </summary>
public sealed class GeneratorCamera2dCreateOptions
{
    /// <summary>
    /// An optional camera selection index.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// An optional camera name for generator lookups.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// Create a 3D camera value for a generator runtime.
/// </summary>
public sealed class GeneratorCamera3dCreateOptions
{
    /// <summary>
    /// An optional camera selection index.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// The 3D projection kind (default perspective).
    /// </summary>
    public Camera3dKind? Kind { get; set; }

    /// <summary>
    /// An optional camera name for generator lookups.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// Configure generator context paths and metadata.
/// </summary>
public class GeneratorContextOptions
{
    /// <summary>
    /// The script base identifier.
    /// </summary>
    public string BaseName { get; set; }

    /// <summary>
    /// The filesystem context (`native` or `memory`; default `native`).
    /// </summary>
    public string Filesystem { get; set; }

    /// <summary>
    /// The storyboard height in pixels (default `480`).
    /// </summary>
    public double? Height { get; set; }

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

    /// <summary>
    /// The storyboard width in pixels (default `640`).
    /// </summary>
    public double? Width { get; set; }
}

/// <summary>
/// A generator runtime difficulty selection request.
/// </summary>
public sealed class GeneratorSelectDifficultyOptions
{
    /// <summary>
    /// The difficulty name (`.osu` `version`) to activate.
    /// </summary>
    public string Difficulty { get; set; }

    /// <summary>
    /// The mapset name (defaults to the active mapset).
    /// </summary>
    public string Mapset { get; set; }

    /// <summary>
    /// The target timeline index (defaults to the active timeline).
    /// </summary>
    public int? Timeline { get; set; }
}

/// <summary>
/// A generator runtime mapset selection request.
/// </summary>
public sealed class GeneratorSelectMapsetOptions
{
    /// <summary>
    /// The mapset name to activate.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The target timeline index (defaults to the active timeline).
    /// </summary>
    public int? Timeline { get; set; }
}

/// <summary>
/// Wire request for `Generator.createTimeline` with its payload fields.
/// </summary>
public sealed class GeneratorTimelineCreateOptions
{
    /// <summary>
    /// The timeline's selection index.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// An optional label for the timeline.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// A generator runtime timeline context info query.
/// </summary>
public sealed class GeneratorTimelineInfoOptions
{
    /// <summary>
    /// The time in milliseconds used for the BPM sample (default `0`).
    /// </summary>
    public double? Time { get; set; }

    /// <summary>
    /// The target timeline index (defaults to the active timeline).
    /// </summary>
    public int? Timeline { get; set; }
}

/// <summary>
/// A generator runtime timeline reference/selection request.
/// </summary>
public sealed class GeneratorTimelineSelectOptions
{
    /// <summary>
    /// The timeline index to select (by list position when `name` is absent).
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// The timeline name to select.
    /// </summary>
    public string Name { get; set; }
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
/// Record a depth index on a group.
/// </summary>
public sealed class GroupAddIndexOptions
{
    /// <summary>
    /// The index to record.
    /// </summary>
    public double Index { get; set; }
}

/// <summary>
/// Check whether a group's sampled bounds intersect the screen.
/// </summary>
public sealed class GroupBoundsOptions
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
    /// The group bitmap size in pixels.
    /// </summary>
    public Vector2 Size { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }
}

/// <summary>
/// Move a group to another osu! layer (`ChangePosition`).
/// </summary>
public sealed class GroupChangePositionOptions
{
    /// <summary>
    /// The destination osu! layer.
    /// </summary>
    public OsbLayer OsbLayer { get; set; }
}

/// <summary>
/// Clear commands of one kind on a group, optionally within a time range.
/// </summary>
public sealed class GroupClearCommandsOptions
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
/// Clear all commands on a group, optionally within a time range.
/// </summary>
public sealed class GroupClearOptions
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
/// Append a transform command to a group.
/// </summary>
public sealed class GroupCommandOptions
{
    /// <summary>
    /// An optional CSS-style cubic-bezier custom easing.
    /// </summary>
    public CubicBezierEasing CubicBezier { get; set; }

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
/// Update a group's initial transform state.
/// </summary>
public sealed class GroupInitialStateOptions
{
    /// <summary>
    /// The new initial additive flag.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// The new initial origin anchor offset.
    /// </summary>
    public Vector2 Anchor { get; set; }

    /// <summary>
    /// The new initial color tint.
    /// </summary>
    public Color4 Color { get; set; }

    /// <summary>
    /// The new initial horizontal-flip flag.
    /// </summary>
    public bool? FlipH { get; set; }

    /// <summary>
    /// The new initial vertical-flip flag.
    /// </summary>
    public bool? FlipV { get; set; }

    /// <summary>
    /// The new initial opacity in `0..=1`.
    /// </summary>
    public double? Opacity { get; set; }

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
}

/// <summary>
/// Set a group's reverse-depth flag.
/// </summary>
public sealed class GroupReverseDepthOptions
{
    /// <summary>
    /// Whether children are emitted in reverse order.
    /// </summary>
    public bool Value { get; set; }
}

/// <summary>
/// Sample a group's transform at a time.
/// </summary>
public sealed class GroupTimeOptions
{
    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }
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
/// A request to copy or rename a path.
/// </summary>
public sealed class IoTransferOptions
{
    /// <summary>
    /// The source path.
    /// </summary>
    public string From { get; set; }

    /// <summary>
    /// The destination path.
    /// </summary>
    public string To { get; set; }
}

/// <summary>
/// A request to write raw bytes to a file.
/// </summary>
public sealed class IoWriteOptions
{
    /// <summary>
    /// The bytes to write.
    /// </summary>
    public List<int> Content { get; set; }

    /// <summary>
    /// The destination file path.
    /// </summary>
    public string Path { get; set; }
}

/// <summary>
/// A request to write UTF-8 text to a file.
/// </summary>
public sealed class IoWriteTextOptions
{
    /// <summary>
    /// The UTF-8 text to write.
    /// </summary>
    public string Content { get; set; }

    /// <summary>
    /// The destination file path.
    /// </summary>
    public string Path { get; set; }
}

/// <summary>
/// Snap keyframe times to a beat grid with optional offset and subdivision.
/// </summary>
public sealed class KeyframeAlignKeyframesOptions
{
    /// <summary>
    /// The alignment beat duration.
    /// </summary>
    public double? Beat { get; set; }

    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The alignment offset.
    /// </summary>
    public double? Offset { get; set; }

    /// <summary>
    /// The alignment subdivision.
    /// </summary>
    public int? Subdivision { get; set; }
}

/// <summary>
/// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
/// </summary>
public sealed class KeyframeEaseKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The easing function.
    /// </summary>
    public Easing Easing { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The sample count.
    /// </summary>
    public int? Samples { get; set; }
}

/// <summary>
/// Collapse a keyframe channel to a constant value using the chosen mode.
/// </summary>
public sealed class KeyframeFlattenOptions
{
    /// <summary>
    /// The channel axis.
    /// </summary>
    public string Axis { get; set; }

    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The flatten mode.
    /// </summary>
    public string Mode { get; set; }

    /// <summary>
    /// The constant value when `mode` is `value`.
    /// </summary>
    public double? Value { get; set; }
}

/// <summary>
/// Repeat a keyframe channel several times, optionally ping-ponging copies.
/// </summary>
public sealed class KeyframeLoopKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The repeat count.
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The range end time.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// Whether repeats ping-pong.
    /// </summary>
    public bool? PingPong { get; set; }

    /// <summary>
    /// The range start time.
    /// </summary>
    public double? Start { get; set; }
}

/// <summary>
/// Blend a second keyframe channel into the first by the requested amount.
/// </summary>
public sealed class KeyframeMergeKeyframesOptions
{
    /// <summary>
    /// The merge amount.
    /// </summary>
    public double? Amount { get; set; }

    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The second keyframe channel.
    /// </summary>
    public Channel2d Other { get; set; }
}

/// <summary>
/// Reflect keyframe values about a pivot value.
/// </summary>
public sealed class KeyframeMirrorOptions
{
    /// <summary>
    /// The channel axis.
    /// </summary>
    public string Axis { get; set; }

    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The mirror pivot value.
    /// </summary>
    public double? Pivot { get; set; }
}

/// <summary>
/// Offset keyframe values by a scalar delta or a delta channel.
/// </summary>
public sealed class KeyframeOffsetKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The offset delta.
    /// </summary>
    public double? Delta { get; set; }

    /// <summary>
    /// A delta channel for offsetting.
    /// </summary>
    public Channel2d DeltaChannel { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }
}

/// <summary>
/// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
/// </summary>
public sealed class KeyframePulseOptions
{
    /// <summary>
    /// The pulse amplitude.
    /// </summary>
    public double? Amplitude { get; set; }

    /// <summary>
    /// The pulse base value.
    /// </summary>
    public double? Base { get; set; }

    /// <summary>
    /// The pulse duration.
    /// </summary>
    public double? Duration { get; set; }

    /// <summary>
    /// The pulse frequency.
    /// </summary>
    public double? Frequency { get; set; }

    /// <summary>
    /// The pulse phase.
    /// </summary>
    public double? Phase { get; set; }

    /// <summary>
    /// The sample step.
    /// </summary>
    public double? Step { get; set; }
}

/// <summary>
/// Add seeded jitter to keyframe values within the requested range and step.
/// </summary>
public sealed class KeyframeRandomizeOptions
{
    /// <summary>
    /// The channel axis.
    /// </summary>
    public string Axis { get; set; }

    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The randomization maximum.
    /// </summary>
    public double? Max { get; set; }

    /// <summary>
    /// The randomization minimum.
    /// </summary>
    public double? Min { get; set; }

    /// <summary>
    /// The deterministic randomization seed.
    /// </summary>
    public int? Seed { get; set; }

    /// <summary>
    /// The sample step.
    /// </summary>
    public double? Step { get; set; }
}

/// <summary>
/// Repeat a keyframe channel several times across a time span.
/// </summary>
public sealed class KeyframeRepeatKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The repeat count.
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The range end time.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// Whether repeats ping-pong.
    /// </summary>
    public bool? PingPong { get; set; }

    /// <summary>
    /// The range start time.
    /// </summary>
    public double? Start { get; set; }
}

/// <summary>
/// Resample a keyframe channel to a fixed time step or sample count.
/// </summary>
public sealed class KeyframeResampleKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The sample count.
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The sample step.
    /// </summary>
    public double? Step { get; set; }
}

/// <summary>
/// Reverse keyframe timing within a time range while preserving values.
/// </summary>
public sealed class KeyframeReverseKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The range end time.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The range start time.
    /// </summary>
    public double? Start { get; set; }
}

/// <summary>
/// Multiply keyframe values by a scaling factor.
/// </summary>
public sealed class KeyframeScaleKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The scaling factor.
    /// </summary>
    public double Factor { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }
}

/// <summary>
/// Generate seeded scattered 3D points around a center with a spread.
/// </summary>
public sealed class KeyframeScatterOptions
{
    /// <summary>
    /// The point count.
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// The maximum corner.
    /// </summary>
    public List<double> Max { get; set; }

    /// <summary>
    /// The minimum corner.
    /// </summary>
    public List<double> Min { get; set; }

    /// <summary>
    /// The deterministic randomization seed.
    /// </summary>
    public int? Seed { get; set; }

    /// <summary>
    /// The scatter spread.
    /// </summary>
    public double? Spread { get; set; }
}

/// <summary>
/// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
/// </summary>
public sealed class KeyframeSimplifyKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The decimal precision.
    /// </summary>
    public int? Decimals { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The simplification tolerance.
    /// </summary>
    public double? Tolerance { get; set; }
}

/// <summary>
/// Smooth keyframe values with a moving-average window.
/// </summary>
public sealed class KeyframeSmoothKeyframesOptions
{
    /// <summary>
    /// The keyframe channel to transform.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// A command list to transform through its keyframe channel.
    /// </summary>
    public List<StoryboardCommand> Commands { get; set; }

    /// <summary>
    /// The command kind for command-based transforms.
    /// </summary>
    public StoryboardCommandKind? Kind { get; set; }

    /// <summary>
    /// The smoothing window size.
    /// </summary>
    public int? Window { get; set; }
}

/// <summary>
/// Return the stagger offset for an element index and step.
/// </summary>
public sealed class KeyframeStaggerOptions
{
    /// <summary>
    /// The stagger index.
    /// </summary>
    public int Index { get; set; }

    /// <summary>
    /// The stagger step.
    /// </summary>
    public double Step { get; set; }
}

/// <summary>
/// Resolve or create a layer by name or index.
/// </summary>
public sealed class LayerHandleOptions
{
    /// <summary>
    /// The layer index to look up, optionally constrained by `osbLayer`.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// The layer name. When supplied without an index, the layer is created on
    /// first use.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The standard osu! layer to assign when creating a custom layer, or to
    /// constrain an index lookup to layers on that osu! layer. When omitted,
    /// standard layer names keep their matching layer and custom names default
    /// to `Foreground`.
    /// </summary>
    public OsbLayer? OsbLayer { get; set; }
}

/// <summary>
/// Create a 2D line node referencing a line texture with optional origin and bitmap size.
/// </summary>
public sealed class Line2dCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// An optional line node name for generator lookups.
    /// </summary>
    public string Name { get; set; }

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
/// Create a 3D line node referencing a line texture with optional origin and bitmap size.
/// </summary>
public sealed class Line3dCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// An optional line node name for generator lookups.
    /// </summary>
    public string Name { get; set; }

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
/// A `Line3d.createEx` request (extended line with separate start/end thickness).
/// </summary>
public sealed class Line3dExCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// Cap overlap distance.
    /// </summary>
    public double? CapOverlap { get; set; }

    /// <summary>
    /// Optional cap texture path.
    /// </summary>
    public string CapSprite { get; set; }

    /// <summary>
    /// Minimum visible edge height.
    /// </summary>
    public double? EdgeOverlap { get; set; }

    /// <summary>
    /// Optional edge texture path.
    /// </summary>
    public string EdgeSprite { get; set; }

    /// <summary>
    /// Whether the end cap is enabled.
    /// </summary>
    public bool? EnableEndCap { get; set; }

    /// <summary>
    /// Whether the start cap is enabled.
    /// </summary>
    public bool? EnableStartCap { get; set; }

    /// <summary>
    /// Initial end thickness multiplier.
    /// </summary>
    public double? EndThickness { get; set; }

    /// <summary>
    /// Whether caps rotate with the line direction.
    /// </summary>
    public bool? OrientedCaps { get; set; }

    /// <summary>
    /// The line anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// Initial start thickness multiplier.
    /// </summary>
    public double? StartThickness { get; set; }

    /// <summary>
    /// The body texture path.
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
/// Detect a repeating loop period in a channel or sample sequence.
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
    public List<LoopSample> Samples { get; set; }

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
/// Create a 2D mesh node with optional texture, origin and bitmap size.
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
/// Create a 3D mesh node with optional name, texture, origin and bitmap size.
/// </summary>
public sealed class Mesh3dCreateOptions
{
    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// Append a child node to a 2D group node and return the updated node.
/// </summary>
public sealed class Node2dAddChildOptions
{
    /// <summary>
    /// The child to append.
    /// </summary>
    public Node2d Child { get; set; }

    /// <summary>
    /// The node to update.
    /// </summary>
    public Node2d Node { get; set; }
}

/// <summary>
/// Create an empty 2D group node with an optional name and layer.
/// </summary>
public sealed class Node2dCreateOptions
{
    /// <summary>
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// Return the 2D node subtree's keyframed time span.
/// </summary>
public sealed class Node2dTimeRangeOptions
{
    /// <summary>
    /// The node to inspect.
    /// </summary>
    public Node2d Node { get; set; }
}

/// <summary>
/// Append a child node to a 3D group node and return the updated node.
/// </summary>
public sealed class Node3dAddChildOptions
{
    /// <summary>
    /// The child to append.
    /// </summary>
    public Node3d Child { get; set; }

    /// <summary>
    /// The node to update.
    /// </summary>
    public Node3d Node { get; set; }
}

/// <summary>
/// A `Node3d.create` request: an empty group node.
/// </summary>
public sealed class Node3dCreateOptions
{
    /// <summary>
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// Return the 3D node subtree's keyframed time span.
/// </summary>
public sealed class Node3dTimeRangeOptions
{
    /// <summary>
    /// The node to inspect.
    /// </summary>
    public Node3d Node { get; set; }
}

/// <summary>
/// A request to sample a 2D node.
/// </summary>
public sealed class Object2dStateOptions
{
    /// <summary>
    /// The node to sample.
    /// </summary>
    public Node2d Node { get; set; }

    /// <summary>
    /// The sample time in milliseconds.
    /// </summary>
    public double Time { get; set; }
}

/// <summary>
/// An `Object3d.rotationFlip` request: optionally negates a state's rotation.
/// </summary>
public sealed class Object3dRotationFlipOptions
{
    /// <summary>
    /// Whether to negate the rotation.
    /// </summary>
    public bool? Flip { get; set; }

    /// <summary>
    /// The state to update.
    /// </summary>
    public Object3dState State { get; set; }
}

/// <summary>
/// A request to sample a 3D node.
/// </summary>
public sealed class Object3dStateOptions
{
    /// <summary>
    /// The node to sample.
    /// </summary>
    public Node3d Node { get; set; }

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
public sealed class OptimizeRequestOptions
{
    /// <summary>
    /// Optional writer/export settings for the optimized `.osb` text.
    /// </summary>
    public ExportSettings ExportSettings { get; set; }

    /// <summary>
    /// The optimization options.
    /// </summary>
    public OptimizeOptions Options { get; set; }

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
    /// Optional writer/export settings for the optimized `.osb` text.
    /// </summary>
    public ExportSettings ExportSettings { get; set; }

    /// <summary>
    /// The optimization options.
    /// </summary>
    public OptimizeOptions Options { get; set; }

    /// <summary>
    /// The storyboard model (`Generator.storyboard` shape).
    /// </summary>
    public Storyboard Storyboard { get; set; }
}

/// <summary>
/// Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
/// </summary>
public sealed class OrientationResolveOptions
{
    /// <summary>
    /// The projected sprite context.
    /// </summary>
    public ProjectionContext Context { get; set; }

    /// <summary>
    /// The orientation algorithm.
    /// </summary>
    public SpriteOrientation Orientation { get; set; }
}

/// <summary>
/// Return an anchor origin's offset vector for an image size.
/// </summary>
public sealed class OriginGetOriginVectorOptions
{
    /// <summary>
    /// The image height.
    /// </summary>
    public double Height { get; set; }

    /// <summary>
    /// The anchor origin.
    /// </summary>
    public OsbOrigin Origin { get; set; }

    /// <summary>
    /// The image width.
    /// </summary>
    public double Width { get; set; }
}

/// <summary>
/// Check whether a rotated sprite's bounds intersect the screen.
/// </summary>
public sealed class OriginInScreenBoundsOptions
{
    /// <summary>
    /// The resolved origin offset.
    /// </summary>
    public Vector2 Origin { get; set; }

    /// <summary>
    /// The sprite centre.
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
/// Resolve a 3D anchor point relative to an image size and origin.
/// </summary>
public sealed class OriginResolveAnchor3dOptions
{
    /// <summary>
    /// The anchor offset in texture pixels.
    /// </summary>
    public Vector3 Anchor { get; set; }

    /// <summary>
    /// The image height.
    /// </summary>
    public double Height { get; set; }

    /// <summary>
    /// The anchor origin.
    /// </summary>
    public OsbOrigin Origin { get; set; }

    /// <summary>
    /// The image width.
    /// </summary>
    public double Width { get; set; }
}

/// <summary>
/// Resolve a 2D anchor point relative to an image size and origin.
/// </summary>
public sealed class OriginResolveAnchorOptions
{
    /// <summary>
    /// The anchor offset in texture pixels.
    /// </summary>
    public Vector2 Anchor { get; set; }

    /// <summary>
    /// The image height.
    /// </summary>
    public double Height { get; set; }

    /// <summary>
    /// The anchor origin.
    /// </summary>
    public OsbOrigin Origin { get; set; }

    /// <summary>
    /// The image width.
    /// </summary>
    public double Width { get; set; }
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
    public ObjParseOptions ParseOptions { get; set; }
}

/// <summary>
/// A text-based OBJ parsing request.
/// </summary>
public sealed class ParseObjOptions
{
    /// <summary>
    /// Parsing/material options.
    /// </summary>
    public ObjParseOptions ParseOptions { get; set; }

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
/// Write one sample to its `.osb` text line with writer settings.
/// </summary>
public sealed class SampleWriteOsbOptions
{
    /// <summary>
    /// Optional writer/export settings.
    /// </summary>
    public ExportSettings ExportSettings { get; set; }
}

/// <summary>
/// Wire request for `Scene2d.activeCamera` with its payload fields.
/// </summary>
public sealed class Scene2dActiveCameraOptions
{
    /// <summary>
    /// The scene to inspect.
    /// </summary>
    public Scene2d Scene { get; set; }

    /// <summary>
    /// The query time in milliseconds (any time when omitted).
    /// </summary>
    public double? Time { get; set; }
}

/// <summary>
/// Wire request for `Scene2d.addCamera` with its payload fields.
/// </summary>
public sealed class Scene2dAddCameraOptions
{
    /// <summary>
    /// The camera to add.
    /// </summary>
    public Camera2d Camera { get; set; }

    /// <summary>
    /// The scene to update.
    /// </summary>
    public Scene2d Scene { get; set; }
}

/// <summary>
/// A `Scene2d.addChild` request: append a node to a scene's root.
/// </summary>
public sealed class Scene2dAddChildOptions
{
    /// <summary>
    /// The node to append.
    /// </summary>
    public Node2d Child { get; set; }

    /// <summary>
    /// The scene to update.
    /// </summary>
    public Scene2d Scene { get; set; }
}

/// <summary>
/// Wire request for `Scene2d.addTimeline` with its payload fields.
/// </summary>
public sealed class Scene2dAddTimelineOptions
{
    /// <summary>
    /// The scene to update.
    /// </summary>
    public Scene2d Scene { get; set; }

    /// <summary>
    /// The timeline to add.
    /// </summary>
    public TimelineContext Timeline { get; set; }
}

/// <summary>
/// A `Scene2d.createNode` request: an empty group node.
/// </summary>
public sealed class Scene2dCreateNodeOptions
{
    /// <summary>
    /// The target layer: an osu! layer assignment or a storyboard layer handle.
    /// </summary>
    public OsbLayer? Layer { get; set; }

    /// <summary>
    /// A label for debugging.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// A `Scene2d.generate` request: a plain 2D scene.
/// </summary>
public sealed class Scene2dGenerateOptions
{
    /// <summary>
    /// The 2D scene.
    /// </summary>
    public Scene2d Input { get; set; }
}

/// <summary>
/// A `Scene2d.timeRange` request: read a scene's keyframed span.
/// </summary>
public sealed class Scene2dTimeRangeOptions
{
    /// <summary>
    /// The scene to inspect.
    /// </summary>
    public Scene2d Scene { get; set; }
}

/// <summary>
/// Wire request for `Scene3d.activeCamera` with its payload fields.
/// </summary>
public sealed class Scene3dActiveCameraOptions
{
    /// <summary>
    /// The scene to inspect.
    /// </summary>
    public Scene3d Scene { get; set; }

    /// <summary>
    /// The query time in milliseconds (any time when omitted).
    /// </summary>
    public double? Time { get; set; }
}

/// <summary>
/// Wire request for `Scene3d.addCamera` with its payload fields.
/// </summary>
public sealed class Scene3dAddCameraOptions
{
    /// <summary>
    /// The camera to add.
    /// </summary>
    public Camera3d Camera { get; set; }

    /// <summary>
    /// The scene to update.
    /// </summary>
    public Scene3d Scene { get; set; }
}

/// <summary>
/// A `Scene3d.addChild` request: append a node to a scene's root list.
/// </summary>
public sealed class Scene3dAddChildOptions
{
    /// <summary>
    /// The node to append.
    /// </summary>
    public Node3d Child { get; set; }

    /// <summary>
    /// The scene to update.
    /// </summary>
    public Scene3d Scene { get; set; }
}

/// <summary>
/// Wire request for `Scene3d.addTimeline` with its payload fields.
/// </summary>
public sealed class Scene3dAddTimelineOptions
{
    /// <summary>
    /// The scene to update.
    /// </summary>
    public Scene3d Scene { get; set; }

    /// <summary>
    /// The timeline to add.
    /// </summary>
    public TimelineContext Timeline { get; set; }
}

/// <summary>
/// A `Scene3d.generate` request: a plain 3D scene.
/// </summary>
public sealed class Scene3dGenerateOptions
{
    /// <summary>
    /// The 3D scene.
    /// </summary>
    public Scene3d Input { get; set; }
}

/// <summary>
/// A `Scene3d.timeRange` request: read a scene's keyframed span.
/// </summary>
public sealed class Scene3dTimeRangeOptions
{
    /// <summary>
    /// The scene to inspect.
    /// </summary>
    public Scene3d Scene { get; set; }
}

/// <summary>
/// A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.
/// </summary>
public sealed class SceneCreateOptions
{
    /// <summary>
    /// An optional scene selection index.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// An optional scene name for generator lookups.
    /// </summary>
    public string Name { get; set; }
}

/// <summary>
/// A `Generator.generateScene` request: the scene to bake.
/// </summary>
public sealed class SceneGenerateOptions
{
    /// <summary>
    /// The 2D or 3D scene.
    /// </summary>
    public Scene Scene { get; set; }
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
/// Create a 2D sprite node value.
/// </summary>
public sealed class Sprite2dCreateOptions
{
    /// <summary>
    /// Whether the sprite composites additively.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// An optional sprite node name for generator lookups.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The 2D anchor origin.
    /// </summary>
    public OsbOrigin? Origin { get; set; }

    /// <summary>
    /// The sprite texture path.
    /// </summary>
    public string TexturePath { get; set; }
}

/// <summary>
/// Create a 3D sprite node value.
/// </summary>
public sealed class Sprite3dCreateOptions
{
    /// <summary>
    /// Whether the sprite composites additively.
    /// </summary>
    public bool? Additive { get; set; }

    /// <summary>
    /// An optional sprite node name for generator lookups.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The 3D anchor origin id (`0..8`).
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
/// Generate procedural sprite resources and return the manifest of written files.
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
    public ProjectionContext Context { get; set; }

    /// <summary>
    /// The output directory.
    /// </summary>
    public string OutDir { get; set; }

    /// <summary>
    /// The subdivision strategy.
    /// </summary>
    public SpriteProjection Projection { get; set; }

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
/// Write one sprite to its `.osb` text form with writer settings.
/// </summary>
public sealed class SpriteWriteOsbOptions
{
    /// <summary>
    /// Optional writer/export settings.
    /// </summary>
    public ExportSettings ExportSettings { get; set; }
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
/// Subdivide a sprite into cells across a grid for rendering or spatial indexing.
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
    public ProjectionContext Context { get; set; }

    /// <summary>
    /// The subdivision strategy.
    /// </summary>
    public SpriteProjection Projection { get; set; }
}

/// <summary>
/// A text layout/plane request.
/// </summary>
public sealed class TextLayoutOptions
{
    /// <summary>
    /// The glyph atlas.
    /// </summary>
    public GlyphAtlas Atlas { get; set; }

    /// <summary>
    /// The layout options.
    /// </summary>
    public TextOptions LayoutOptions { get; set; }

    /// <summary>
    /// The text.
    /// </summary>
    public string Text { get; set; }
}

/// <summary>
/// A request carrying a block of text (an effect script, `.osu` or `.osb`).
/// </summary>
public sealed class TextRequestOptions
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
/// Add a keyframe channel clip to a timeline at a start time.
/// </summary>
public sealed class TimelineAddOptions
{
    /// <summary>
    /// The channel to add as a clip.
    /// </summary>
    public Channel2d Channel { get; set; }

    /// <summary>
    /// The clip start time.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
}

/// <summary>
/// Return every clip in a timeline tree in shared time coordinates.
/// </summary>
public sealed class TimelineAllClipsOptions
{
    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
}

/// <summary>
/// Return the number of direct child timelines.
/// </summary>
public sealed class TimelineChildCountOptions
{
    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
}

/// <summary>
/// Return the total number of clips across a timeline tree.
/// </summary>
public sealed class TimelineClipCountOptions
{
    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
}

/// <summary>
/// Wire request for `TimelineContext.addCamera` with its payload fields.
/// </summary>
public sealed class TimelineContextAddCameraOptions
{
    /// <summary>
    /// The camera to add.
    /// </summary>
    public SceneCameraValue Camera { get; set; }

    /// <summary>
    /// The timeline to update.
    /// </summary>
    public TimelineContext Timeline { get; set; }
}

/// <summary>
/// Wire request for `TimelineContext.addScene` with its payload fields.
/// </summary>
public sealed class TimelineContextAddSceneOptions
{
    /// <summary>
    /// The scene to add.
    /// </summary>
    public Scene Scene { get; set; }

    /// <summary>
    /// The timeline to update.
    /// </summary>
    public TimelineContext Timeline { get; set; }
}

/// <summary>
/// Wire request for `TimelineContext.assignDifficulty` with its payload fields.
/// </summary>
public sealed class TimelineContextAssignDifficultyOptions
{
    /// <summary>
    /// The `.osu` beatmap to assign as a difficulty.
    /// </summary>
    public Beatmap Beatmap { get; set; }

    /// <summary>
    /// The target mapset name (defaults to the active mapset).
    /// </summary>
    public string Mapset { get; set; }

    /// <summary>
    /// Whether to select the newly assigned difficulty (default `true`).
    /// </summary>
    public bool? Select { get; set; }

    /// <summary>
    /// The timeline to update.
    /// </summary>
    public TimelineContext Timeline { get; set; }
}

/// <summary>
/// Wire request for `TimelineContext.assignMapset` with its payload fields.
/// </summary>
public sealed class TimelineContextAssignMapsetOptions
{
    /// <summary>
    /// The mapset to assign (replaces a same-named mapset).
    /// </summary>
    public Mapset Mapset { get; set; }

    /// <summary>
    /// Whether to select the newly assigned mapset (default `true`).
    /// </summary>
    public bool? Select { get; set; }

    /// <summary>
    /// The timeline to update.
    /// </summary>
    public TimelineContext Timeline { get; set; }
}

/// <summary>
/// Wire request for `TimelineContext.create` with its payload fields.
/// </summary>
public sealed class TimelineContextCreateOptions
{
    /// <summary>
    /// The timeline's end time in milliseconds.
    /// </summary>
    public double? EndTime { get; set; }

    /// <summary>
    /// The timeline's selection index.
    /// </summary>
    public int? Index { get; set; }

    /// <summary>
    /// An optional label for the timeline.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The timeline's start time in milliseconds.
    /// </summary>
    public double? StartTime { get; set; }
}

/// <summary>
/// A timeline inspection request.
/// </summary>
public sealed class TimelineContextOptions
{
    /// <summary>
    /// The timeline to inspect.
    /// </summary>
    public TimelineContext Timeline { get; set; }
}

/// <summary>
/// Wire request for `TimelineContext.selectDifficulty` with its payload fields.
/// </summary>
public sealed class TimelineContextSelectDifficultyOptions
{
    /// <summary>
    /// The difficulty name (`.osu` `version`) to activate.
    /// </summary>
    public string Difficulty { get; set; }

    /// <summary>
    /// The mapset name (defaults to the active mapset).
    /// </summary>
    public string Mapset { get; set; }

    /// <summary>
    /// The timeline to update.
    /// </summary>
    public TimelineContext Timeline { get; set; }
}

/// <summary>
/// Wire request for `TimelineContext.selectMapset` with its payload fields.
/// </summary>
public sealed class TimelineContextSelectMapsetOptions
{
    /// <summary>
    /// The mapset name to activate.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The timeline to update.
    /// </summary>
    public TimelineContext Timeline { get; set; }
}

/// <summary>
/// A timeline context info query at a time.
/// </summary>
public sealed class TimelineContextTimeOptions
{
    /// <summary>
    /// The time in milliseconds used for the BPM sample (default `0`).
    /// </summary>
    public double? Time { get; set; }

    /// <summary>
    /// The timeline to inspect.
    /// </summary>
    public TimelineContext Timeline { get; set; }
}

/// <summary>
/// Return a timeline tree's latest clip end time.
/// </summary>
public sealed class TimelineDurationOptions
{
    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
}

/// <summary>
/// Flatten a timeline tree and resolve every clip to absolute time.
/// </summary>
public sealed class TimelineFlushOptions
{
    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
}

/// <summary>
/// Add a child timeline group and return the updated timeline.
/// </summary>
public sealed class TimelineGroupOptions
{
    /// <summary>
    /// The child timeline to group.
    /// </summary>
    public TimelineTree Child { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
}

/// <summary>
/// Overlay another timeline's clips and children onto a timeline.
/// </summary>
public sealed class TimelineMergeOptions
{
    /// <summary>
    /// The other timeline.
    /// </summary>
    public TimelineTree Other { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
}

/// <summary>
/// Tile a timeline several times, optionally ping-ponging alternate copies.
/// </summary>
public sealed class TimelineRepeatOptions
{
    /// <summary>
    /// The repeat count.
    /// </summary>
    public int? Count { get; set; }

    /// <summary>
    /// Whether alternating copies ping-pong.
    /// </summary>
    public bool? PingPong { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
}

/// <summary>
/// Reverse a timeline in time about a start and end time.
/// </summary>
public sealed class TimelineReverseOptions
{
    /// <summary>
    /// The range end.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The range start.
    /// </summary>
    public double? Start { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
}

/// <summary>
/// Scale a timeline in time about an anchor by a factor.
/// </summary>
public sealed class TimelineScaleOptions
{
    /// <summary>
    /// The scaling anchor time.
    /// </summary>
    public double? Anchor { get; set; }

    /// <summary>
    /// The scaling factor.
    /// </summary>
    public double Factor { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
}

/// <summary>
/// Shift a timeline and its children by a delta in milliseconds.
/// </summary>
public sealed class TimelineShiftOptions
{
    /// <summary>
    /// The shift delta.
    /// </summary>
    public double Delta { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
}

/// <summary>
/// Extract a sub-timeline over a time range and rebase it to zero.
/// </summary>
public sealed class TimelineSliceOptions
{
    /// <summary>
    /// The slice end.
    /// </summary>
    public double? End { get; set; }

    /// <summary>
    /// The slice start.
    /// </summary>
    public double Start { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
}

/// <summary>
/// Offset each clip in a timeline by an index times a step.
/// </summary>
public sealed class TimelineStaggerOptions
{
    /// <summary>
    /// The stagger step.
    /// </summary>
    public double Step { get; set; }

    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
}

/// <summary>
/// Return a timeline's occupied start and end time, or null when empty.
/// </summary>
public sealed class TimelineTimeRangeOptions
{
    /// <summary>
    /// The timeline tree.
    /// </summary>
    public TimelineTree Timeline { get; set; }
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
/// Create a 2D triangle node with optional texture, origin and bitmap size.
/// </summary>
public sealed class Triangle2dCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// An optional triangle node name for generator lookups.
    /// </summary>
    public string Name { get; set; }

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
/// Create a 3D triangle node with optional texture, origin and bitmap size.
/// </summary>
public sealed class Triangle3dCreateOptions
{
    /// <summary>
    /// The texture size used for scale conversion.
    /// </summary>
    public List<double> BitmapSize { get; set; }

    /// <summary>
    /// An optional triangle node name for generator lookups.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The triangle anchor origin id (`0..8`).
    /// </summary>
    public int? Origin { get; set; }

    /// <summary>
    /// The triangle texture path.
    /// </summary>
    public string TexturePath { get; set; }
}

/// <summary>
/// Wire request for `World.addCamera` with its payload fields.
/// </summary>
public sealed class WorldAddCameraOptions
{
    /// <summary>
    /// The camera to add.
    /// </summary>
    public SceneCameraValue Camera { get; set; }

    /// <summary>
    /// The world to update.
    /// </summary>
    public World World { get; set; }
}

/// <summary>
/// Wire request for `World.addScene` with its payload fields.
/// </summary>
public sealed class WorldAddSceneOptions
{
    /// <summary>
    /// The scene to add.
    /// </summary>
    public Scene Scene { get; set; }

    /// <summary>
    /// The world to update.
    /// </summary>
    public World World { get; set; }
}

/// <summary>
/// Wire request for `World.addTimeline` with its payload fields.
/// </summary>
public sealed class WorldAddTimelineOptions
{
    /// <summary>
    /// The timeline to add.
    /// </summary>
    public TimelineContext Timeline { get; set; }

    /// <summary>
    /// The world to update.
    /// </summary>
    public World World { get; set; }
}

/// <summary>
/// Wire request for `World.create` / `Generator.createWorld` with its payload fields.
/// </summary>
public sealed class WorldCreateOptions
{
    /// <summary>
    /// Optionally create an initial empty scene of this dimension in the world.
    /// </summary>
    public DimensionKind? Kind { get; set; }

    /// <summary>
    /// An optional label for the world.
    /// </summary>
    public string Name { get; set; }

    /// <summary>
    /// The world space configuration.
    /// </summary>
    public WorldSpace Space { get; set; }
}

/// <summary>
/// A world distance query (LOD/DOF).
/// </summary>
public sealed class WorldDistanceOptions
{
    /// <summary>
    /// The distance in world units.
    /// </summary>
    public double Distance { get; set; }

    /// <summary>
    /// The world to inspect.
    /// </summary>
    public World World { get; set; }
}

/// <summary>
/// Wire request for `World.generate` with its payload fields.
/// </summary>
public sealed class WorldGenerateOptions
{
    /// <summary>
    /// The bake options.
    /// </summary>
    public BakeOptions Options { get; set; }

    /// <summary>
    /// The world to bake.
    /// </summary>
    public World World { get; set; }
}

/// <summary>
/// A world inspection request.
/// </summary>
public sealed class WorldOptions
{
    /// <summary>
    /// The world to inspect.
    /// </summary>
    public World World { get; set; }
}

/// <summary>
/// A world active-selection query at a time.
/// </summary>
public sealed class WorldTimeOptions
{
    /// <summary>
    /// The query time in milliseconds (any time when omitted).
    /// </summary>
    public double? Time { get; set; }

    /// <summary>
    /// The world to inspect.
    /// </summary>
    public World World { get; set; }
}

/// <summary>
/// Global options for a Generator runtime.
/// </summary>
public sealed class GeneratorOptions : GeneratorContextOptions
{
    /// <summary>The client configuration used to execute generated API requests.</summary>
    public Configuration Configuration { get; set; }
}
