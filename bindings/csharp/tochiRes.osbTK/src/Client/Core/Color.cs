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
    /// <param name="Color">The input color.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <returns>The Color.adjustHue helper result</returns>
    public Model.Color4 AdjustHue(Model.Color4 Color, double Degrees) =>
        this.AdjustHue(new ColorAdjustHueOptions { Color = Color, Degrees = Degrees });

    /// <summary>
    /// Rotate a color's HSL hue by the given angle in degrees.
    /// </summary>
    /// <param name="options">A `Color.adjustHue` request.</param>
    /// <returns>The Color.adjustHue helper result</returns>
    public Model.Color4 AdjustHue(ColorAdjustHueOptions options) => api.AdjustHue(new Model.ColorAdjustHueRequest(options.Color, options.Degrees)).Value;

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <returns>The Color.apply helper result</returns>
    public Model.Color4 Apply(Model.Color4 Color, string Op) =>
        this.Apply(new ColorApplyOptions { Color = Color, Op = Op });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <returns>The Color.apply helper result</returns>
    public Model.Color4 Apply(Model.Color4 Color, string Op, double? Alpha) =>
        this.Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <returns>The Color.apply helper result</returns>
    public Model.Color4 Apply(Model.Color4 Color, string Op, double? Alpha, double? Amount) =>
        this.Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha, Amount = Amount });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <returns>The Color.apply helper result</returns>
    public Model.Color4 Apply(Model.Color4 Color, string Op, double? Alpha, double? Amount, int? Component) =>
        this.Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <returns>The Color.apply helper result</returns>
    public Model.Color4 Apply(Model.Color4 Color, string Op, double? Alpha, double? Amount, int? Component, double? Degrees) =>
        this.Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The `other` value.</param>
    /// <returns>The Color.apply helper result</returns>
    public Model.Color4 Apply(Model.Color4 Color, string Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other) =>
        this.Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The `other` value.</param>
    /// <param name="Space">The color space.</param>
    /// <returns>The Color.apply helper result</returns>
    public Model.Color4 Apply(Model.Color4 Color, string Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other, string Space) =>
        this.Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other, Space = Space });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The `other` value.</param>
    /// <param name="Space">The color space.</param>
    /// <param name="Value">The component value.</param>
    /// <returns>The Color.apply helper result</returns>
    public Model.Color4 Apply(Model.Color4 Color, string Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other, string Space, double? Value) =>
        this.Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other, Space = Space, Value = Value });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The `other` value.</param>
    /// <param name="Space">The color space.</param>
    /// <param name="Value">The component value.</param>
    /// <param name="Weight">The mixing weight.</param>
    /// <returns>The Color.apply helper result</returns>
    public Model.Color4 Apply(Model.Color4 Color, string Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other, string Space, double? Value, double? Weight) =>
        this.Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other, Space = Space, Value = Value, Weight = Weight });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="options">A `Color.apply` request.</param>
    /// <returns>The Color.apply helper result</returns>
    public Model.Color4 Apply(ColorApplyOptions options) => api.Apply(new Model.ColorApplyRequest(options.Alpha, options.Amount, options.Color, options.Component, options.Degrees, options.Op, options.Other, options.Space, options.Value, options.Weight)).Value;

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <returns>The Color.applyChannel helper result</returns>
    public Model.Channel2d ApplyChannel(Model.Channel2d Channel, string Op) =>
        this.ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <returns>The Color.applyChannel helper result</returns>
    public Model.Channel2d ApplyChannel(Model.Channel2d Channel, string Op, double? Alpha) =>
        this.ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <returns>The Color.applyChannel helper result</returns>
    public Model.Channel2d ApplyChannel(Model.Channel2d Channel, string Op, double? Alpha, double? Amount) =>
        this.ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha, Amount = Amount });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <returns>The Color.applyChannel helper result</returns>
    public Model.Channel2d ApplyChannel(Model.Channel2d Channel, string Op, double? Alpha, double? Amount, int? Component) =>
        this.ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <returns>The Color.applyChannel helper result</returns>
    public Model.Channel2d ApplyChannel(Model.Channel2d Channel, string Op, double? Alpha, double? Amount, int? Component, double? Degrees) =>
        this.ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The `other` value.</param>
    /// <returns>The Color.applyChannel helper result</returns>
    public Model.Channel2d ApplyChannel(Model.Channel2d Channel, string Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other) =>
        this.ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The `other` value.</param>
    /// <param name="Space">The color space.</param>
    /// <returns>The Color.applyChannel helper result</returns>
    public Model.Channel2d ApplyChannel(Model.Channel2d Channel, string Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other, string Space) =>
        this.ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other, Space = Space });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The `other` value.</param>
    /// <param name="Space">The color space.</param>
    /// <param name="Value">The component value.</param>
    /// <returns>The Color.applyChannel helper result</returns>
    public Model.Channel2d ApplyChannel(Model.Channel2d Channel, string Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other, string Space, double? Value) =>
        this.ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other, Space = Space, Value = Value });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The `other` value.</param>
    /// <param name="Space">The color space.</param>
    /// <param name="Value">The component value.</param>
    /// <param name="Weight">The mixing weight.</param>
    /// <returns>The Color.applyChannel helper result</returns>
    public Model.Channel2d ApplyChannel(Model.Channel2d Channel, string Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other, string Space, double? Value, double? Weight) =>
        this.ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other, Space = Space, Value = Value, Weight = Weight });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="options">A `Color.applyChannel` request.</param>
    /// <returns>The Color.applyChannel helper result</returns>
    public Model.Channel2d ApplyChannel(ColorApplyChannelOptions options) => api.ApplyChannel(new Model.ColorApplyChannelRequest(options.Alpha, options.Amount, options.Channel, options.Component, options.Degrees, options.Op, options.Other, options.Space, options.Value, options.Weight)).Value;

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
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.complement helper result</returns>
    public Model.Color4 Complement(Model.Color4 Color) =>
        this.Complement(new ColorComplementOptions { Color = Color });

    /// <summary>
    /// Return the color with its HSL hue rotated by 180 degrees.
    /// </summary>
    /// <param name="options">A `Color.complement` request.</param>
    /// <returns>The Color.complement helper result</returns>
    public Model.Color4 Complement(ColorComplementOptions options) => api.Complement(new Model.ColorComplementRequest(options.Color)).Value;

    /// <summary>
    /// Reduce a color's HSL lightness by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.darken helper result</returns>
    public Model.Color4 Darken(double Amount, Model.Color4 Color) =>
        this.Darken(new ColorDarkenOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Reduce a color's HSL lightness by the given amount.
    /// </summary>
    /// <param name="options">A `Color.darken` request.</param>
    /// <returns>The Color.darken helper result</returns>
    public Model.Color4 Darken(ColorDarkenOptions options) => api.Darken(new Model.ColorDarkenRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Reduce a color's HSL saturation by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.desaturate helper result</returns>
    public Model.Color4 Desaturate(double Amount, Model.Color4 Color) =>
        this.Desaturate(new ColorDesaturateOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Reduce a color's HSL saturation by the given amount.
    /// </summary>
    /// <param name="options">A `Color.desaturate` request.</param>
    /// <returns>The Color.desaturate helper result</returns>
    public Model.Color4 Desaturate(ColorDesaturateOptions options) => api.Desaturate(new Model.ColorDesaturateRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Set a color's alpha channel to the given alpha value.
    /// </summary>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.fade helper result</returns>
    public Model.Color4 Fade(double Alpha, Model.Color4 Color) =>
        this.Fade(new ColorFadeOptions { Alpha = Alpha, Color = Color });

    /// <summary>
    /// Set a color's alpha channel to the given alpha value.
    /// </summary>
    /// <param name="options">A `Color.fade` request.</param>
    /// <returns>The Color.fade helper result</returns>
    public Model.Color4 Fade(ColorFadeOptions options) => api.Fade(new Model.ColorFadeRequest(options.Alpha, options.Color)).Value;

    /// <summary>
    /// Raise a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.fadeIn helper result</returns>
    public Model.Color4 FadeIn(double Amount, Model.Color4 Color) =>
        this.FadeIn(new ColorFadeInOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Raise a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">A `Color.fadeIn` request.</param>
    /// <returns>The Color.fadeIn helper result</returns>
    public Model.Color4 FadeIn(ColorFadeInOptions options) => api.FadeIn(new Model.ColorFadeInRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Lower a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.fadeOut helper result</returns>
    public Model.Color4 FadeOut(double Amount, Model.Color4 Color) =>
        this.FadeOut(new ColorFadeOutOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Lower a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">A `Color.fadeOut` request.</param>
    /// <returns>The Color.fadeOut helper result</returns>
    public Model.Color4 FadeOut(ColorFadeOutOptions options) => api.FadeOut(new Model.ColorFadeOutRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
    /// </summary>
    /// <param name="Value">The color components in the source space.</param>
    /// <returns>The Color.fromSpace helper result</returns>
    public Model.Color4 FromSpace(List<double> Value) =>
        this.FromSpace(new ColorFromSpaceOptions { Value = Value });

    /// <summary>
    /// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
    /// </summary>
    /// <param name="Value">The color components in the source space.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The Color.fromSpace helper result</returns>
    public Model.Color4 FromSpace(List<double> Value, string Space) =>
        this.FromSpace(new ColorFromSpaceOptions { Value = Value, Space = Space });

    /// <summary>
    /// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
    /// </summary>
    /// <param name="options">A `Color.fromSpace` request.</param>
    /// <returns>The Color.fromSpace helper result</returns>
    public Model.Color4 FromSpace(ColorFromSpaceOptions options) => api.FromSpace(new Model.ColorFromSpaceRequest(options.Space, options.Value)).Value;

    /// <summary>
    /// Sample a multi-stop gradient at a normalized time in the chosen color space.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="T">The sample time.</param>
    /// <returns>The Color.gradient helper result</returns>
    public Model.Color4 Gradient(List<Model.ColorStopInput> Stops, double T) =>
        this.Gradient(new ColorGradientOptions { Stops = Stops, T = T });

    /// <summary>
    /// Sample a multi-stop gradient at a normalized time in the chosen color space.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="T">The sample time.</param>
    /// <param name="Repeat">Whether the gradient repeats.</param>
    /// <returns>The Color.gradient helper result</returns>
    public Model.Color4 Gradient(List<Model.ColorStopInput> Stops, double T, bool? Repeat) =>
        this.Gradient(new ColorGradientOptions { Stops = Stops, T = T, Repeat = Repeat });

    /// <summary>
    /// Sample a multi-stop gradient at a normalized time in the chosen color space.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="T">The sample time.</param>
    /// <param name="Repeat">Whether the gradient repeats.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The Color.gradient helper result</returns>
    public Model.Color4 Gradient(List<Model.ColorStopInput> Stops, double T, bool? Repeat, string Space) =>
        this.Gradient(new ColorGradientOptions { Stops = Stops, T = T, Repeat = Repeat, Space = Space });

    /// <summary>
    /// Sample a multi-stop gradient at a normalized time in the chosen color space.
    /// </summary>
    /// <param name="options">A `Color.gradient` request.</param>
    /// <returns>The Color.gradient helper result</returns>
    public Model.Color4 Gradient(ColorGradientOptions options) => api.Gradient(new Model.ColorGradientRequest(options.Repeat, options.Space, options.Stops, options.T)).Value;

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <returns>The Color.gradientChannel helper result</returns>
    public Model.Channel2d GradientChannel(List<Model.ColorStopInput> Stops) =>
        this.GradientChannel(new ColorGradientChannelOptions { Stops = Stops });

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="Count">The sample count (default `16`).</param>
    /// <returns>The Color.gradientChannel helper result</returns>
    public Model.Channel2d GradientChannel(List<Model.ColorStopInput> Stops, int? Count) =>
        this.GradientChannel(new ColorGradientChannelOptions { Stops = Stops, Count = Count });

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="Count">The sample count (default `16`).</param>
    /// <param name="End">The range end.</param>
    /// <returns>The Color.gradientChannel helper result</returns>
    public Model.Channel2d GradientChannel(List<Model.ColorStopInput> Stops, int? Count, double? End) =>
        this.GradientChannel(new ColorGradientChannelOptions { Stops = Stops, Count = Count, End = End });

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="Count">The sample count (default `16`).</param>
    /// <param name="End">The range end.</param>
    /// <param name="Repeat">Whether the gradient repeats.</param>
    /// <returns>The Color.gradientChannel helper result</returns>
    public Model.Channel2d GradientChannel(List<Model.ColorStopInput> Stops, int? Count, double? End, bool? Repeat) =>
        this.GradientChannel(new ColorGradientChannelOptions { Stops = Stops, Count = Count, End = End, Repeat = Repeat });

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="Count">The sample count (default `16`).</param>
    /// <param name="End">The range end.</param>
    /// <param name="Repeat">Whether the gradient repeats.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The Color.gradientChannel helper result</returns>
    public Model.Channel2d GradientChannel(List<Model.ColorStopInput> Stops, int? Count, double? End, bool? Repeat, string Space) =>
        this.GradientChannel(new ColorGradientChannelOptions { Stops = Stops, Count = Count, End = End, Repeat = Repeat, Space = Space });

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="Count">The sample count (default `16`).</param>
    /// <param name="End">The range end.</param>
    /// <param name="Repeat">Whether the gradient repeats.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <param name="Start">The range start.</param>
    /// <returns>The Color.gradientChannel helper result</returns>
    public Model.Channel2d GradientChannel(List<Model.ColorStopInput> Stops, int? Count, double? End, bool? Repeat, string Space, double? Start) =>
        this.GradientChannel(new ColorGradientChannelOptions { Stops = Stops, Count = Count, End = End, Repeat = Repeat, Space = Space, Start = Start });

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="options">A `Color.gradientChannel` request.</param>
    /// <returns>The Color.gradientChannel helper result</returns>
    public Model.Channel2d GradientChannel(ColorGradientChannelOptions options) => api.GradientChannel(new Model.ColorGradientChannelRequest(options.Count, options.End, options.Repeat, options.Space, options.Start, options.Stops)).Value;

    /// <summary>
    /// Drop HSL saturation to zero while preserving lightness and alpha.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.grayscale helper result</returns>
    public Model.Color4 Grayscale(Model.Color4 Color) =>
        this.Grayscale(new ColorGrayscaleOptions { Color = Color });

    /// <summary>
    /// Drop HSL saturation to zero while preserving lightness and alpha.
    /// </summary>
    /// <param name="options">A `Color.grayscale` request.</param>
    /// <returns>The Color.grayscale helper result</returns>
    public Model.Color4 Grayscale(ColorGrayscaleOptions options) => api.Grayscale(new Model.ColorGrayscaleRequest(options.Color)).Value;

    /// <summary>
    /// Invert RGB channels while keeping alpha unchanged.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.invert helper result</returns>
    public Model.Color4 Invert(Model.Color4 Color) =>
        this.Invert(new ColorInvertOptions { Color = Color });

    /// <summary>
    /// Invert RGB channels while keeping alpha unchanged.
    /// </summary>
    /// <param name="options">A `Color.invert` request.</param>
    /// <returns>The Color.invert helper result</returns>
    public Model.Color4 Invert(ColorInvertOptions options) => api.Invert(new Model.ColorInvertRequest(options.Color)).Value;

    /// <summary>
    /// Raise a color's HSL lightness by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.lighten helper result</returns>
    public Model.Color4 Lighten(double Amount, Model.Color4 Color) =>
        this.Lighten(new ColorLightenOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Raise a color's HSL lightness by the given amount.
    /// </summary>
    /// <param name="options">A `Color.lighten` request.</param>
    /// <returns>The Color.lighten helper result</returns>
    public Model.Color4 Lighten(ColorLightenOptions options) => api.Lighten(new Model.ColorLightenRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Blend two colors using a weighted mix that accounts for alpha.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Other">The second color.</param>
    /// <returns>The Color.mix helper result</returns>
    public Model.Color4 Mix(Model.Color4 Color, Model.Color4 Other) =>
        this.Mix(new ColorMixOptions { Color = Color, Other = Other });

    /// <summary>
    /// Blend two colors using a weighted mix that accounts for alpha.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Other">The second color.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The Color.mix helper result</returns>
    public Model.Color4 Mix(Model.Color4 Color, Model.Color4 Other, string Space) =>
        this.Mix(new ColorMixOptions { Color = Color, Other = Other, Space = Space });

    /// <summary>
    /// Blend two colors using a weighted mix that accounts for alpha.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Other">The second color.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <param name="Weight">The mixing weight (default `0.5`).</param>
    /// <returns>The Color.mix helper result</returns>
    public Model.Color4 Mix(Model.Color4 Color, Model.Color4 Other, string Space, double? Weight) =>
        this.Mix(new ColorMixOptions { Color = Color, Other = Other, Space = Space, Weight = Weight });

    /// <summary>
    /// Blend two colors using a weighted mix that accounts for alpha.
    /// </summary>
    /// <param name="options">A `Color.mix` request.</param>
    /// <returns>The Color.mix helper result</returns>
    public Model.Color4 Mix(ColorMixOptions options) => api.Mix(new Model.ColorMixRequest(options.Color, options.Other, options.Space, options.Weight)).Value;

    /// <summary>
    /// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Delta">The per-component delta.</param>
    /// <returns>The Color.offset helper result</returns>
    public Model.Color4 Offset(Model.Color4 Color, List<double> Delta) =>
        this.Offset(new ColorOffsetOptions { Color = Color, Delta = Delta });

    /// <summary>
    /// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Delta">The per-component delta.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The Color.offset helper result</returns>
    public Model.Color4 Offset(Model.Color4 Color, List<double> Delta, string Space) =>
        this.Offset(new ColorOffsetOptions { Color = Color, Delta = Delta, Space = Space });

    /// <summary>
    /// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
    /// </summary>
    /// <param name="options">A `Color.offset` request.</param>
    /// <returns>The Color.offset helper result</returns>
    public Model.Color4 Offset(ColorOffsetOptions options) => api.Offset(new Model.ColorOffsetRequest(options.Color, options.Delta, options.Space)).Value;

    /// <summary>
    /// Offset every keyframe in a color channel by a per-component delta.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Delta">The per-component delta.</param>
    /// <returns>The Color.offsetChannel helper result</returns>
    public Model.Channel2d OffsetChannel(Model.Channel2d Channel, List<double> Delta) =>
        this.OffsetChannel(new ColorOffsetChannelOptions { Channel = Channel, Delta = Delta });

    /// <summary>
    /// Offset every keyframe in a color channel by a per-component delta.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Delta">The per-component delta.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The Color.offsetChannel helper result</returns>
    public Model.Channel2d OffsetChannel(Model.Channel2d Channel, List<double> Delta, string Space) =>
        this.OffsetChannel(new ColorOffsetChannelOptions { Channel = Channel, Delta = Delta, Space = Space });

    /// <summary>
    /// Offset every keyframe in a color channel by a per-component delta.
    /// </summary>
    /// <param name="options">A `Color.offsetChannel` request.</param>
    /// <returns>The Color.offsetChannel helper result</returns>
    public Model.Channel2d OffsetChannel(ColorOffsetChannelOptions options) => api.OffsetChannel(new Model.ColorOffsetChannelRequest(options.Channel, options.Delta, options.Space)).Value;

    /// <summary>
    /// Increase a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.opacify helper result</returns>
    public Model.Color4 Opacify(double Amount, Model.Color4 Color) =>
        this.Opacify(new ColorOpacifyOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Increase a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">A `Color.opacify` request.</param>
    /// <returns>The Color.opacify helper result</returns>
    public Model.Color4 Opacify(ColorOpacifyOptions options) => api.Opacify(new Model.ColorOpacifyRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.randomize helper result</returns>
    public Model.Color4 Randomize(Model.Color4 Color) =>
        this.Randomize(new ColorRandomizeOptions { Color = Color });

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <returns>The Color.randomize helper result</returns>
    public Model.Color4 Randomize(Model.Color4 Color, List<double> Max) =>
        this.Randomize(new ColorRandomizeOptions { Color = Color, Max = Max });

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <param name="Min">The minimum component offset.</param>
    /// <returns>The Color.randomize helper result</returns>
    public Model.Color4 Randomize(Model.Color4 Color, List<double> Max, List<double> Min) =>
        this.Randomize(new ColorRandomizeOptions { Color = Color, Max = Max, Min = Min });

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <param name="Min">The minimum component offset.</param>
    /// <param name="Seed">The deterministic randomization seed.</param>
    /// <returns>The Color.randomize helper result</returns>
    public Model.Color4 Randomize(Model.Color4 Color, List<double> Max, List<double> Min, int? Seed) =>
        this.Randomize(new ColorRandomizeOptions { Color = Color, Max = Max, Min = Min, Seed = Seed });

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <param name="Min">The minimum component offset.</param>
    /// <param name="Seed">The deterministic randomization seed.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The Color.randomize helper result</returns>
    public Model.Color4 Randomize(Model.Color4 Color, List<double> Max, List<double> Min, int? Seed, string Space) =>
        this.Randomize(new ColorRandomizeOptions { Color = Color, Max = Max, Min = Min, Seed = Seed, Space = Space });

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="options">A `Color.randomize` request.</param>
    /// <returns>The Color.randomize helper result</returns>
    public Model.Color4 Randomize(ColorRandomizeOptions options) => api.Randomize(new Model.ColorRandomizeRequest(options.Color, options.Max, options.Min, options.Seed, options.Space)).Value;

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <returns>The Color.randomizeChannel helper result</returns>
    public Model.Channel2d RandomizeChannel(Model.Channel2d Channel) =>
        this.RandomizeChannel(new ColorRandomizeChannelOptions { Channel = Channel });

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <returns>The Color.randomizeChannel helper result</returns>
    public Model.Channel2d RandomizeChannel(Model.Channel2d Channel, List<double> Max) =>
        this.RandomizeChannel(new ColorRandomizeChannelOptions { Channel = Channel, Max = Max });

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <param name="Min">The minimum component offset.</param>
    /// <returns>The Color.randomizeChannel helper result</returns>
    public Model.Channel2d RandomizeChannel(Model.Channel2d Channel, List<double> Max, List<double> Min) =>
        this.RandomizeChannel(new ColorRandomizeChannelOptions { Channel = Channel, Max = Max, Min = Min });

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <param name="Min">The minimum component offset.</param>
    /// <param name="Seed">The deterministic randomization seed.</param>
    /// <returns>The Color.randomizeChannel helper result</returns>
    public Model.Channel2d RandomizeChannel(Model.Channel2d Channel, List<double> Max, List<double> Min, int? Seed) =>
        this.RandomizeChannel(new ColorRandomizeChannelOptions { Channel = Channel, Max = Max, Min = Min, Seed = Seed });

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <param name="Min">The minimum component offset.</param>
    /// <param name="Seed">The deterministic randomization seed.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The Color.randomizeChannel helper result</returns>
    public Model.Channel2d RandomizeChannel(Model.Channel2d Channel, List<double> Max, List<double> Min, int? Seed, string Space) =>
        this.RandomizeChannel(new ColorRandomizeChannelOptions { Channel = Channel, Max = Max, Min = Min, Seed = Seed, Space = Space });

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="options">A `Color.randomizeChannel` request.</param>
    /// <returns>The Color.randomizeChannel helper result</returns>
    public Model.Channel2d RandomizeChannel(ColorRandomizeChannelOptions options) => api.RandomizeChannel(new Model.ColorRandomizeChannelRequest(options.Channel, options.Max, options.Min, options.Seed, options.Space)).Value;

    /// <summary>
    /// Rotate a color's HSL hue by the given angle in degrees.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <returns>The Color.rotateHue helper result</returns>
    public Model.Color4 RotateHue(Model.Color4 Color, double Degrees) =>
        this.RotateHue(new ColorRotateHueOptions { Color = Color, Degrees = Degrees });

    /// <summary>
    /// Rotate a color's HSL hue by the given angle in degrees.
    /// </summary>
    /// <param name="options">A `Color.rotateHue` request.</param>
    /// <returns>The Color.rotateHue helper result</returns>
    public Model.Color4 RotateHue(ColorRotateHueOptions options) => api.RotateHue(new Model.ColorRotateHueRequest(options.Color, options.Degrees)).Value;

    /// <summary>
    /// Raise a color's HSL saturation by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.saturate helper result</returns>
    public Model.Color4 Saturate(double Amount, Model.Color4 Color) =>
        this.Saturate(new ColorSaturateOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Raise a color's HSL saturation by the given amount.
    /// </summary>
    /// <param name="options">A `Color.saturate` request.</param>
    /// <returns>The Color.saturate helper result</returns>
    public Model.Color4 Saturate(ColorSaturateOptions options) => api.Saturate(new Model.ColorSaturateRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Multiply a color's components by a per-component factor in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Factor">The per-component factor.</param>
    /// <returns>The Color.scale helper result</returns>
    public Model.Color4 Scale(Model.Color4 Color, List<double> Factor) =>
        this.Scale(new ColorScaleOptions { Color = Color, Factor = Factor });

    /// <summary>
    /// Multiply a color's components by a per-component factor in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Factor">The per-component factor.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The Color.scale helper result</returns>
    public Model.Color4 Scale(Model.Color4 Color, List<double> Factor, string Space) =>
        this.Scale(new ColorScaleOptions { Color = Color, Factor = Factor, Space = Space });

    /// <summary>
    /// Multiply a color's components by a per-component factor in the chosen color space.
    /// </summary>
    /// <param name="options">A `Color.scale` request.</param>
    /// <returns>The Color.scale helper result</returns>
    public Model.Color4 Scale(ColorScaleOptions options) => api.Scale(new Model.ColorScaleRequest(options.Color, options.Factor, options.Space)).Value;

    /// <summary>
    /// Multiply every keyframe of a color channel by a per-component factor.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Factor">The per-component factor.</param>
    /// <returns>The Color.scaleChannel helper result</returns>
    public Model.Channel2d ScaleChannel(Model.Channel2d Channel, List<double> Factor) =>
        this.ScaleChannel(new ColorScaleChannelOptions { Channel = Channel, Factor = Factor });

    /// <summary>
    /// Multiply every keyframe of a color channel by a per-component factor.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Factor">The per-component factor.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The Color.scaleChannel helper result</returns>
    public Model.Channel2d ScaleChannel(Model.Channel2d Channel, List<double> Factor, string Space) =>
        this.ScaleChannel(new ColorScaleChannelOptions { Channel = Channel, Factor = Factor, Space = Space });

    /// <summary>
    /// Multiply every keyframe of a color channel by a per-component factor.
    /// </summary>
    /// <param name="options">A `Color.scaleChannel` request.</param>
    /// <returns>The Color.scaleChannel helper result</returns>
    public Model.Channel2d ScaleChannel(ColorScaleChannelOptions options) => api.ScaleChannel(new Model.ColorScaleChannelRequest(options.Channel, options.Factor, options.Space)).Value;

    /// <summary>
    /// Replace one component of a color in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Value">The new component value.</param>
    /// <returns>The Color.setComponent helper result</returns>
    public Model.Color4 SetComponent(Model.Color4 Color, int Component, double Value) =>
        this.SetComponent(new ColorSetComponentOptions { Color = Color, Component = Component, Value = Value });

    /// <summary>
    /// Replace one component of a color in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Value">The new component value.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The Color.setComponent helper result</returns>
    public Model.Color4 SetComponent(Model.Color4 Color, int Component, double Value, string Space) =>
        this.SetComponent(new ColorSetComponentOptions { Color = Color, Component = Component, Value = Value, Space = Space });

    /// <summary>
    /// Replace one component of a color in the chosen color space.
    /// </summary>
    /// <param name="options">A `Color.setComponent` request.</param>
    /// <returns>The Color.setComponent helper result</returns>
    public Model.Color4 SetComponent(ColorSetComponentOptions options) => api.SetComponent(new Model.ColorSetComponentRequest(options.Color, options.Component, options.Space, options.Value)).Value;

    /// <summary>
    /// Mix a color toward black by the given weight.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.shade helper result</returns>
    public Model.Color4 Shade(Model.Color4 Color) =>
        this.Shade(new ColorShadeOptions { Color = Color });

    /// <summary>
    /// Mix a color toward black by the given weight.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The Color.shade helper result</returns>
    public Model.Color4 Shade(Model.Color4 Color, string Space) =>
        this.Shade(new ColorShadeOptions { Color = Color, Space = Space });

    /// <summary>
    /// Mix a color toward black by the given weight.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <param name="Weight">The shade weight (default `0.5`).</param>
    /// <returns>The Color.shade helper result</returns>
    public Model.Color4 Shade(Model.Color4 Color, string Space, double? Weight) =>
        this.Shade(new ColorShadeOptions { Color = Color, Space = Space, Weight = Weight });

    /// <summary>
    /// Mix a color toward black by the given weight.
    /// </summary>
    /// <param name="options">A `Color.shade` request.</param>
    /// <returns>The Color.shade helper result</returns>
    public Model.Color4 Shade(ColorShadeOptions options) => api.Shade(new Model.ColorShadeRequest(options.Color, options.Space, options.Weight)).Value;

    /// <summary>
    /// Mix a color toward white by the given weight.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.tint helper result</returns>
    public Model.Color4 Tint(Model.Color4 Color) =>
        this.Tint(new ColorTintOptions { Color = Color });

    /// <summary>
    /// Mix a color toward white by the given weight.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The Color.tint helper result</returns>
    public Model.Color4 Tint(Model.Color4 Color, string Space) =>
        this.Tint(new ColorTintOptions { Color = Color, Space = Space });

    /// <summary>
    /// Mix a color toward white by the given weight.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <param name="Weight">The tint weight (default `0.5`).</param>
    /// <returns>The Color.tint helper result</returns>
    public Model.Color4 Tint(Model.Color4 Color, string Space, double? Weight) =>
        this.Tint(new ColorTintOptions { Color = Color, Space = Space, Weight = Weight });

    /// <summary>
    /// Mix a color toward white by the given weight.
    /// </summary>
    /// <param name="options">A `Color.tint` request.</param>
    /// <returns>The Color.tint helper result</returns>
    public Model.Color4 Tint(ColorTintOptions options) => api.Tint(new Model.ColorTintRequest(options.Color, options.Space, options.Weight)).Value;

    /// <summary>
    /// Convert a color to an (x, y, z, w) tuple in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.toSpace helper result</returns>
    public List<double> ToSpace(Model.Color4 Color) =>
        this.ToSpace(new ColorToSpaceOptions { Color = Color });

    /// <summary>
    /// Convert a color to an (x, y, z, w) tuple in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The Color.toSpace helper result</returns>
    public List<double> ToSpace(Model.Color4 Color, string Space) =>
        this.ToSpace(new ColorToSpaceOptions { Color = Color, Space = Space });

    /// <summary>
    /// Convert a color to an (x, y, z, w) tuple in the chosen color space.
    /// </summary>
    /// <param name="options">A `Color.toSpace` request.</param>
    /// <returns>The Color.toSpace helper result</returns>
    public List<double> ToSpace(ColorToSpaceOptions options) => api.ToSpace(new Model.ColorToSpaceRequest(options.Color, options.Space)).Value;

    /// <summary>
    /// Decrease a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.transparentize helper result</returns>
    public Model.Color4 Transparentize(double Amount, Model.Color4 Color) =>
        this.Transparentize(new ColorTransparentizeOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Decrease a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">A `Color.transparentize` request.</param>
    /// <returns>The Color.transparentize helper result</returns>
    public Model.Color4 Transparentize(ColorTransparentizeOptions options) => api.Transparentize(new Model.ColorTransparentizeRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Return a color with its alpha channel set to the given value.
    /// </summary>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The Color.withAlpha helper result</returns>
    public Model.Color4 WithAlpha(double Alpha, Model.Color4 Color) =>
        this.WithAlpha(new ColorWithAlphaOptions { Alpha = Alpha, Color = Color });

    /// <summary>
    /// Return a color with its alpha channel set to the given value.
    /// </summary>
    /// <param name="options">A `Color.withAlpha` request.</param>
    /// <returns>The Color.withAlpha helper result</returns>
    public Model.Color4 WithAlpha(ColorWithAlphaOptions options) => api.WithAlpha(new Model.ColorWithAlphaRequest(options.Alpha, options.Color)).Value;
}
