#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Color` client.
/// </summary>
public sealed class Color
{
    private readonly ColorAPI api;

    /// <summary>
    /// Creates a new `Color` client.
    /// </summary>
    public Color(ColorAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Color` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Color;

    /// <summary>
    /// Rotate a color's HSL hue by the given angle in degrees.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.adjustHue helper result</returns>
    public object AdjustHue(ColorOptions options) => api.AdjustHue(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.apply helper result</returns>
    public object Apply(ColorOptions options) => api.Apply(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.applyChannel helper result</returns>
    public object ApplyChannel(ColorOptions options) => api.ApplyChannel(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Dispatch a raw color helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The color helper result</returns>
    public object Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a raw color helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The color helper result</returns>
    public object Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a raw color helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The color helper result</returns>
    public object Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Return the color with its HSL hue rotated by 180 degrees.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.complement helper result</returns>
    public object Complement(ColorOptions options) => api.Complement(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Reduce a color's HSL lightness by the given amount.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.darken helper result</returns>
    public object Darken(ColorOptions options) => api.Darken(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Reduce a color's HSL saturation by the given amount.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.desaturate helper result</returns>
    public object Desaturate(ColorOptions options) => api.Desaturate(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Set a color's alpha channel to the given alpha value.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.fade helper result</returns>
    public object Fade(ColorOptions options) => api.Fade(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Raise a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.fadeIn helper result</returns>
    public object FadeIn(ColorOptions options) => api.FadeIn(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Lower a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.fadeOut helper result</returns>
    public object FadeOut(ColorOptions options) => api.FadeOut(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.fromSpace helper result</returns>
    public object FromSpace(ColorOptions options) => api.FromSpace(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Sample a multi-stop gradient at a normalized time in the chosen color space.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.gradient helper result</returns>
    public object Gradient(ColorOptions options) => api.Gradient(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.gradientChannel helper result</returns>
    public object GradientChannel(ColorOptions options) => api.GradientChannel(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Drop HSL saturation to zero while preserving lightness and alpha.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.grayscale helper result</returns>
    public object Grayscale(ColorOptions options) => api.Grayscale(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Invert RGB channels while keeping alpha unchanged.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.invert helper result</returns>
    public object Invert(ColorOptions options) => api.Invert(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Raise a color's HSL lightness by the given amount.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.lighten helper result</returns>
    public object Lighten(ColorOptions options) => api.Lighten(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Blend two colors using a weighted mix that accounts for alpha.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.mix helper result</returns>
    public object Mix(ColorOptions options) => api.Mix(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.offset helper result</returns>
    public object Offset(ColorOptions options) => api.Offset(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Offset every keyframe in a color channel by a per-component delta.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.offsetChannel helper result</returns>
    public object OffsetChannel(ColorOptions options) => api.OffsetChannel(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Increase a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.opacify helper result</returns>
    public object Opacify(ColorOptions options) => api.Opacify(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.randomize helper result</returns>
    public object Randomize(ColorOptions options) => api.Randomize(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.randomizeChannel helper result</returns>
    public object RandomizeChannel(ColorOptions options) => api.RandomizeChannel(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Rotate a color's HSL hue by the given angle in degrees.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.rotateHue helper result</returns>
    public object RotateHue(ColorOptions options) => api.RotateHue(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Raise a color's HSL saturation by the given amount.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.saturate helper result</returns>
    public object Saturate(ColorOptions options) => api.Saturate(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Multiply a color's components by a per-component factor in the chosen color space.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.scale helper result</returns>
    public object Scale(ColorOptions options) => api.Scale(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Multiply every keyframe of a color channel by a per-component factor.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.scaleChannel helper result</returns>
    public object ScaleChannel(ColorOptions options) => api.ScaleChannel(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Replace one component of a color in the chosen color space.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.setComponent helper result</returns>
    public object SetComponent(ColorOptions options) => api.SetComponent(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Mix a color toward black by the given weight.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.shade helper result</returns>
    public object Shade(ColorOptions options) => api.Shade(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Mix a color toward white by the given weight.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.tint helper result</returns>
    public object Tint(ColorOptions options) => api.Tint(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Convert a color to an (x, y, z, w) tuple in the chosen color space.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.toSpace helper result</returns>
    public object ToSpace(ColorOptions options) => api.ToSpace(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Decrease a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.transparentize helper result</returns>
    public object Transparentize(ColorOptions options) => api.Transparentize(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// Return a color with its alpha channel set to the given value.
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.withAlpha helper result</returns>
    public object WithAlpha(ColorOptions options) => api.WithAlpha(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;
}
