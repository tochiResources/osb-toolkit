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
    /// The Color.adjustHue helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.adjustHue helper result</returns>
    public object AdjustHue(ColorOptions options) => api.AdjustHue(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.apply helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.apply helper result</returns>
    public object Apply(ColorOptions options) => api.Apply(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.applyChannel helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.applyChannel helper result</returns>
    public object ApplyChannel(ColorOptions options) => api.ApplyChannel(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The color helper result
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The color helper result</returns>
    public object Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// The color helper result
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The color helper result</returns>
    public object Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// The color helper result
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The color helper result</returns>
    public object Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// The Color.complement helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.complement helper result</returns>
    public object Complement(ColorOptions options) => api.Complement(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.darken helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.darken helper result</returns>
    public object Darken(ColorOptions options) => api.Darken(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.desaturate helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.desaturate helper result</returns>
    public object Desaturate(ColorOptions options) => api.Desaturate(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.fade helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.fade helper result</returns>
    public object Fade(ColorOptions options) => api.Fade(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.fadeIn helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.fadeIn helper result</returns>
    public object FadeIn(ColorOptions options) => api.FadeIn(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.fadeOut helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.fadeOut helper result</returns>
    public object FadeOut(ColorOptions options) => api.FadeOut(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.fromSpace helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.fromSpace helper result</returns>
    public object FromSpace(ColorOptions options) => api.FromSpace(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.gradient helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.gradient helper result</returns>
    public object Gradient(ColorOptions options) => api.Gradient(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.gradientChannel helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.gradientChannel helper result</returns>
    public object GradientChannel(ColorOptions options) => api.GradientChannel(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.grayscale helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.grayscale helper result</returns>
    public object Grayscale(ColorOptions options) => api.Grayscale(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.invert helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.invert helper result</returns>
    public object Invert(ColorOptions options) => api.Invert(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.lighten helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.lighten helper result</returns>
    public object Lighten(ColorOptions options) => api.Lighten(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.mix helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.mix helper result</returns>
    public object Mix(ColorOptions options) => api.Mix(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.offset helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.offset helper result</returns>
    public object Offset(ColorOptions options) => api.Offset(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.offsetChannel helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.offsetChannel helper result</returns>
    public object OffsetChannel(ColorOptions options) => api.OffsetChannel(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.opacify helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.opacify helper result</returns>
    public object Opacify(ColorOptions options) => api.Opacify(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.randomize helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.randomize helper result</returns>
    public object Randomize(ColorOptions options) => api.Randomize(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.randomizeChannel helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.randomizeChannel helper result</returns>
    public object RandomizeChannel(ColorOptions options) => api.RandomizeChannel(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.rotateHue helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.rotateHue helper result</returns>
    public object RotateHue(ColorOptions options) => api.RotateHue(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.saturate helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.saturate helper result</returns>
    public object Saturate(ColorOptions options) => api.Saturate(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.scale helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.scale helper result</returns>
    public object Scale(ColorOptions options) => api.Scale(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.scaleChannel helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.scaleChannel helper result</returns>
    public object ScaleChannel(ColorOptions options) => api.ScaleChannel(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.setComponent helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.setComponent helper result</returns>
    public object SetComponent(ColorOptions options) => api.SetComponent(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.shade helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.shade helper result</returns>
    public object Shade(ColorOptions options) => api.Shade(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.tint helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.tint helper result</returns>
    public object Tint(ColorOptions options) => api.Tint(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.toSpace helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.toSpace helper result</returns>
    public object ToSpace(ColorOptions options) => api.ToSpace(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.transparentize helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.transparentize helper result</returns>
    public object Transparentize(ColorOptions options) => api.Transparentize(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;

    /// <summary>
    /// The Color.withAlpha helper result
    /// </summary>
    /// <param name="options">A color helper's typed input.</param>
    /// <returns>The Color.withAlpha helper result</returns>
    public object WithAlpha(ColorOptions options) => api.WithAlpha(new Model.ColorRequest(options.Alpha, options.Amount, options.Channel, options.Color, options.Component, options.Count, options.Degrees, options.Delta, options.End, options.Factor, options.Max, options.Min, options.Op, options.Other, options.Repeat, options.Seed, options.Space, options.Start, options.Stops, options.T, options.Value, options.Weight)).Value;
}
