#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Color` base client.
/// </summary>
public abstract class Color
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Color` API client bound to the stateless native bridge.</summary>
    protected static ColorAPI Api =>
        new ColorAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Rotate a color's HSL hue by the given angle in degrees.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <returns>The color with its HSL hue rotated</returns>
    public static Model.Color4 AdjustHue(Model.Color4 Color, double Degrees) =>
        AdjustHue(new ColorAdjustHueOptions { Color = Color, Degrees = Degrees });

    /// <summary>
    /// Rotate a color's HSL hue by the given angle in degrees.
    /// </summary>
    /// <param name="options">Rotate a color's HSL hue by the given angle in degrees.</param>
    /// <returns>The color with its HSL hue rotated</returns>
    public static Model.Color4 AdjustHue(ColorAdjustHueOptions options) => Api.AdjustHue(new Model.ColorAdjustHueRequest(options.Color, options.Degrees)).Value;

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <returns>The color after applying the named operation</returns>
    public static Model.Color4 Apply(Model.Color4 Color, Model.ColorApplyOp Op) =>
        Apply(new ColorApplyOptions { Color = Color, Op = Op });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <returns>The color after applying the named operation</returns>
    public static Model.Color4 Apply(Model.Color4 Color, Model.ColorApplyOp Op, double? Alpha) =>
        Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <returns>The color after applying the named operation</returns>
    public static Model.Color4 Apply(Model.Color4 Color, Model.ColorApplyOp Op, double? Alpha, double? Amount) =>
        Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha, Amount = Amount });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <returns>The color after applying the named operation</returns>
    public static Model.Color4 Apply(Model.Color4 Color, Model.ColorApplyOp Op, double? Alpha, double? Amount, int? Component) =>
        Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <returns>The color after applying the named operation</returns>
    public static Model.Color4 Apply(Model.Color4 Color, Model.ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees) =>
        Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The second color for `mix`.</param>
    /// <returns>The color after applying the named operation</returns>
    public static Model.Color4 Apply(Model.Color4 Color, Model.ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other) =>
        Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The second color for `mix`.</param>
    /// <param name="Space">The color space.</param>
    /// <returns>The color after applying the named operation</returns>
    public static Model.Color4 Apply(Model.Color4 Color, Model.ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other, Model.ColorSpace? Space) =>
        Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other, Space = Space });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The second color for `mix`.</param>
    /// <param name="Space">The color space.</param>
    /// <param name="Value">The numeric component operand for the color operation.</param>
    /// <returns>The color after applying the named operation</returns>
    public static Model.Color4 Apply(Model.Color4 Color, Model.ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other, Model.ColorSpace? Space, double? Value) =>
        Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other, Space = Space, Value = Value });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The second color for `mix`.</param>
    /// <param name="Space">The color space.</param>
    /// <param name="Value">The numeric component operand for the color operation.</param>
    /// <param name="Weight">The mixing weight.</param>
    /// <returns>The color after applying the named operation</returns>
    public static Model.Color4 Apply(Model.Color4 Color, Model.ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other, Model.ColorSpace? Space, double? Value, double? Weight) =>
        Apply(new ColorApplyOptions { Color = Color, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other, Space = Space, Value = Value, Weight = Weight });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="options">Apply a named color operation to a single color.</param>
    /// <returns>The color after applying the named operation</returns>
    public static Model.Color4 Apply(ColorApplyOptions options) => Api.Apply(new Model.ColorApplyRequest(options.Alpha, options.Amount, options.Color, options.Component, options.Degrees, options.Op, options.Other, options.Space, options.Value, options.Weight)).Value;

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <returns>The color channel after applying the named operation to every keyframe</returns>
    public static Model.Channel2d ApplyChannel(Model.Channel2d Channel, Model.ColorApplyOp Op) =>
        ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <returns>The color channel after applying the named operation to every keyframe</returns>
    public static Model.Channel2d ApplyChannel(Model.Channel2d Channel, Model.ColorApplyOp Op, double? Alpha) =>
        ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <returns>The color channel after applying the named operation to every keyframe</returns>
    public static Model.Channel2d ApplyChannel(Model.Channel2d Channel, Model.ColorApplyOp Op, double? Alpha, double? Amount) =>
        ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha, Amount = Amount });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <returns>The color channel after applying the named operation to every keyframe</returns>
    public static Model.Channel2d ApplyChannel(Model.Channel2d Channel, Model.ColorApplyOp Op, double? Alpha, double? Amount, int? Component) =>
        ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <returns>The color channel after applying the named operation to every keyframe</returns>
    public static Model.Channel2d ApplyChannel(Model.Channel2d Channel, Model.ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees) =>
        ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The second color for `mix`.</param>
    /// <returns>The color channel after applying the named operation to every keyframe</returns>
    public static Model.Channel2d ApplyChannel(Model.Channel2d Channel, Model.ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other) =>
        ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The second color for `mix`.</param>
    /// <param name="Space">The color space.</param>
    /// <returns>The color channel after applying the named operation to every keyframe</returns>
    public static Model.Channel2d ApplyChannel(Model.Channel2d Channel, Model.ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other, Model.ColorSpace? Space) =>
        ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other, Space = Space });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The second color for `mix`.</param>
    /// <param name="Space">The color space.</param>
    /// <param name="Value">The numeric component operand applied to each channel keyframe.</param>
    /// <returns>The color channel after applying the named operation to every keyframe</returns>
    public static Model.Channel2d ApplyChannel(Model.Channel2d Channel, Model.ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other, Model.ColorSpace? Space, double? Value) =>
        ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other, Space = Space, Value = Value });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Op">The named color operation.</param>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <param name="Other">The second color for `mix`.</param>
    /// <param name="Space">The color space.</param>
    /// <param name="Value">The numeric component operand applied to each channel keyframe.</param>
    /// <param name="Weight">The mixing weight.</param>
    /// <returns>The color channel after applying the named operation to every keyframe</returns>
    public static Model.Channel2d ApplyChannel(Model.Channel2d Channel, Model.ColorApplyOp Op, double? Alpha, double? Amount, int? Component, double? Degrees, Model.Color4 Other, Model.ColorSpace? Space, double? Value, double? Weight) =>
        ApplyChannel(new ColorApplyChannelOptions { Channel = Channel, Op = Op, Alpha = Alpha, Amount = Amount, Component = Component, Degrees = Degrees, Other = Other, Space = Space, Value = Value, Weight = Weight });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="options">Apply a named color operation to every keyframe in a color channel.</param>
    /// <returns>The color channel after applying the named operation to every keyframe</returns>
    public static Model.Channel2d ApplyChannel(ColorApplyChannelOptions options) => Api.ApplyChannel(new Model.ColorApplyChannelRequest(options.Alpha, options.Amount, options.Channel, options.Component, options.Degrees, options.Op, options.Other, options.Space, options.Value, options.Weight)).Value;

    /// <summary>
    /// Dispatch a raw color helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The color, color channel, or component tuple returned by the invoked color helper</returns>
    public static object Call(string Name) =>
        Call(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a raw color helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The color, color channel, or component tuple returned by the invoked color helper</returns>
    public static object Call(string Name, object Input) =>
        Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a raw color helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The color, color channel, or component tuple returned by the invoked color helper</returns>
    public static object Call(HelperOptions options) => Api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Return the color with its HSL hue rotated by 180 degrees.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>The complementary color, 180 degrees around the hue wheel</returns>
    public static Model.Color4 Complement(Model.Color4 Color) =>
        Complement(new ColorComplementOptions { Color = Color });

    /// <summary>
    /// Return the color with its HSL hue rotated by 180 degrees.
    /// </summary>
    /// <param name="options">Return the color with its HSL hue rotated by 180 degrees.</param>
    /// <returns>The complementary color, 180 degrees around the hue wheel</returns>
    public static Model.Color4 Complement(ColorComplementOptions options) => Api.Complement(new Model.ColorComplementRequest(options.Color)).Value;

    /// <summary>
    /// Reduce a color's HSL lightness by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The color with its HSL lightness reduced</returns>
    public static Model.Color4 Darken(double Amount, Model.Color4 Color) =>
        Darken(new ColorDarkenOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Reduce a color's HSL lightness by the given amount.
    /// </summary>
    /// <param name="options">Reduce a color's HSL lightness by the given amount.</param>
    /// <returns>The color with its HSL lightness reduced</returns>
    public static Model.Color4 Darken(ColorDarkenOptions options) => Api.Darken(new Model.ColorDarkenRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Reduce a color's HSL saturation by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The color with its HSL saturation reduced</returns>
    public static Model.Color4 Desaturate(double Amount, Model.Color4 Color) =>
        Desaturate(new ColorDesaturateOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Reduce a color's HSL saturation by the given amount.
    /// </summary>
    /// <param name="options">Reduce a color's HSL saturation by the given amount.</param>
    /// <returns>The color with its HSL saturation reduced</returns>
    public static Model.Color4 Desaturate(ColorDesaturateOptions options) => Api.Desaturate(new Model.ColorDesaturateRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Set a color's alpha channel to the given alpha value.
    /// </summary>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The color with alpha set to the requested value</returns>
    public static Model.Color4 Fade(double Alpha, Model.Color4 Color) =>
        Fade(new ColorFadeOptions { Alpha = Alpha, Color = Color });

    /// <summary>
    /// Set a color's alpha channel to the given alpha value.
    /// </summary>
    /// <param name="options">Set a color's alpha channel to the given alpha value.</param>
    /// <returns>The color with alpha set to the requested value</returns>
    public static Model.Color4 Fade(ColorFadeOptions options) => Api.Fade(new Model.ColorFadeRequest(options.Alpha, options.Color)).Value;

    /// <summary>
    /// Raise a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The color with raised alpha</returns>
    public static Model.Color4 FadeIn(double Amount, Model.Color4 Color) =>
        FadeIn(new ColorFadeInOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Raise a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">Raise a color's alpha channel by the given amount.</param>
    /// <returns>The color with raised alpha</returns>
    public static Model.Color4 FadeIn(ColorFadeInOptions options) => Api.FadeIn(new Model.ColorFadeInRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Lower a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The color with lowered alpha</returns>
    public static Model.Color4 FadeOut(double Amount, Model.Color4 Color) =>
        FadeOut(new ColorFadeOutOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Lower a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">Lower a color's alpha channel by the given amount.</param>
    /// <returns>The color with lowered alpha</returns>
    public static Model.Color4 FadeOut(ColorFadeOutOptions options) => Api.FadeOut(new Model.ColorFadeOutRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
    /// </summary>
    /// <param name="Value">The color components in the source space.</param>
    /// <returns>The color converted from the requested color space</returns>
    public static Model.Color4 FromSpace(Model.Vector4 Value) =>
        FromSpace(new ColorFromSpaceOptions { Value = Value });

    /// <summary>
    /// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
    /// </summary>
    /// <param name="Value">The color components in the source space.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The color converted from the requested color space</returns>
    public static Model.Color4 FromSpace(Model.Vector4 Value, Model.ColorSpace? Space) =>
        FromSpace(new ColorFromSpaceOptions { Value = Value, Space = Space });

    /// <summary>
    /// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
    /// </summary>
    /// <param name="options">Convert an (x, y, z, w) tuple from the chosen color space back to a color.</param>
    /// <returns>The color converted from the requested color space</returns>
    public static Model.Color4 FromSpace(ColorFromSpaceOptions options) => Api.FromSpace(new Model.ColorFromSpaceRequest(options.Space, options.Value)).Value;

    /// <summary>
    /// Sample a multi-stop gradient at a normalized time in the chosen color space.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="T">The sample time.</param>
    /// <returns>The color sampled from the gradient at the requested time</returns>
    public static Model.Color4 Gradient(List<Model.ColorStop> Stops, double T) =>
        Gradient(new ColorGradientOptions { Stops = Stops, T = T });

    /// <summary>
    /// Sample a multi-stop gradient at a normalized time in the chosen color space.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="T">The sample time.</param>
    /// <param name="Repeat">Whether the gradient repeats.</param>
    /// <returns>The color sampled from the gradient at the requested time</returns>
    public static Model.Color4 Gradient(List<Model.ColorStop> Stops, double T, bool? Repeat) =>
        Gradient(new ColorGradientOptions { Stops = Stops, T = T, Repeat = Repeat });

    /// <summary>
    /// Sample a multi-stop gradient at a normalized time in the chosen color space.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="T">The sample time.</param>
    /// <param name="Repeat">Whether the gradient repeats.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The color sampled from the gradient at the requested time</returns>
    public static Model.Color4 Gradient(List<Model.ColorStop> Stops, double T, bool? Repeat, Model.ColorSpace? Space) =>
        Gradient(new ColorGradientOptions { Stops = Stops, T = T, Repeat = Repeat, Space = Space });

    /// <summary>
    /// Sample a multi-stop gradient at a normalized time in the chosen color space.
    /// </summary>
    /// <param name="options">Sample a multi-stop gradient at a normalized time in the chosen color space.</param>
    /// <returns>The color sampled from the gradient at the requested time</returns>
    public static Model.Color4 Gradient(ColorGradientOptions options) => Api.Gradient(new Model.ColorGradientRequest(options.Repeat, options.Space, options.Stops, options.T)).Value;

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <returns>The color channel sampled from the gradient over the requested range</returns>
    public static Model.Channel2d GradientChannel(List<Model.ColorStop> Stops) =>
        GradientChannel(new ColorGradientChannelOptions { Stops = Stops });

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="Count">The sample count (default `16`).</param>
    /// <returns>The color channel sampled from the gradient over the requested range</returns>
    public static Model.Channel2d GradientChannel(List<Model.ColorStop> Stops, int? Count) =>
        GradientChannel(new ColorGradientChannelOptions { Stops = Stops, Count = Count });

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="Count">The sample count (default `16`).</param>
    /// <param name="End">The range end.</param>
    /// <returns>The color channel sampled from the gradient over the requested range</returns>
    public static Model.Channel2d GradientChannel(List<Model.ColorStop> Stops, int? Count, double? End) =>
        GradientChannel(new ColorGradientChannelOptions { Stops = Stops, Count = Count, End = End });

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="Count">The sample count (default `16`).</param>
    /// <param name="End">The range end.</param>
    /// <param name="Repeat">Whether the gradient repeats.</param>
    /// <returns>The color channel sampled from the gradient over the requested range</returns>
    public static Model.Channel2d GradientChannel(List<Model.ColorStop> Stops, int? Count, double? End, bool? Repeat) =>
        GradientChannel(new ColorGradientChannelOptions { Stops = Stops, Count = Count, End = End, Repeat = Repeat });

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="Count">The sample count (default `16`).</param>
    /// <param name="End">The range end.</param>
    /// <param name="Repeat">Whether the gradient repeats.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The color channel sampled from the gradient over the requested range</returns>
    public static Model.Channel2d GradientChannel(List<Model.ColorStop> Stops, int? Count, double? End, bool? Repeat, Model.ColorSpace? Space) =>
        GradientChannel(new ColorGradientChannelOptions { Stops = Stops, Count = Count, End = End, Repeat = Repeat, Space = Space });

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="Stops">The gradient stops.</param>
    /// <param name="Count">The sample count (default `16`).</param>
    /// <param name="End">The range end.</param>
    /// <param name="Repeat">Whether the gradient repeats.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <param name="Start">The range start.</param>
    /// <returns>The color channel sampled from the gradient over the requested range</returns>
    public static Model.Channel2d GradientChannel(List<Model.ColorStop> Stops, int? Count, double? End, bool? Repeat, Model.ColorSpace? Space, double? Start) =>
        GradientChannel(new ColorGradientChannelOptions { Stops = Stops, Count = Count, End = End, Repeat = Repeat, Space = Space, Start = Start });

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="options">Build a color keyframe channel by sampling a gradient across a time range.</param>
    /// <returns>The color channel sampled from the gradient over the requested range</returns>
    public static Model.Channel2d GradientChannel(ColorGradientChannelOptions options) => Api.GradientChannel(new Model.ColorGradientChannelRequest(options.Count, options.End, options.Repeat, options.Space, options.Start, options.Stops)).Value;

    /// <summary>
    /// Drop HSL saturation to zero while preserving lightness and alpha.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>The color with HSL saturation removed</returns>
    public static Model.Color4 Grayscale(Model.Color4 Color) =>
        Grayscale(new ColorGrayscaleOptions { Color = Color });

    /// <summary>
    /// Drop HSL saturation to zero while preserving lightness and alpha.
    /// </summary>
    /// <param name="options">Drop HSL saturation to zero while preserving lightness and alpha.</param>
    /// <returns>The color with HSL saturation removed</returns>
    public static Model.Color4 Grayscale(ColorGrayscaleOptions options) => Api.Grayscale(new Model.ColorGrayscaleRequest(options.Color)).Value;

    /// <summary>
    /// Invert RGB channels while keeping alpha unchanged.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>The color with RGB channels inverted</returns>
    public static Model.Color4 Invert(Model.Color4 Color) =>
        Invert(new ColorInvertOptions { Color = Color });

    /// <summary>
    /// Invert RGB channels while keeping alpha unchanged.
    /// </summary>
    /// <param name="options">Invert RGB channels while keeping alpha unchanged.</param>
    /// <returns>The color with RGB channels inverted</returns>
    public static Model.Color4 Invert(ColorInvertOptions options) => Api.Invert(new Model.ColorInvertRequest(options.Color)).Value;

    /// <summary>
    /// Raise a color's HSL lightness by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The color with its HSL lightness raised</returns>
    public static Model.Color4 Lighten(double Amount, Model.Color4 Color) =>
        Lighten(new ColorLightenOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Raise a color's HSL lightness by the given amount.
    /// </summary>
    /// <param name="options">Raise a color's HSL lightness by the given amount.</param>
    /// <returns>The color with its HSL lightness raised</returns>
    public static Model.Color4 Lighten(ColorLightenOptions options) => Api.Lighten(new Model.ColorLightenRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Blend two colors using a weighted mix that accounts for alpha.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Other">The second color.</param>
    /// <returns>The blended color</returns>
    public static Model.Color4 Mix(Model.Color4 Color, Model.Color4 Other) =>
        Mix(new ColorMixOptions { Color = Color, Other = Other });

    /// <summary>
    /// Blend two colors using a weighted mix that accounts for alpha.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Other">The second color.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The blended color</returns>
    public static Model.Color4 Mix(Model.Color4 Color, Model.Color4 Other, Model.ColorSpace? Space) =>
        Mix(new ColorMixOptions { Color = Color, Other = Other, Space = Space });

    /// <summary>
    /// Blend two colors using a weighted mix that accounts for alpha.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Other">The second color.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <param name="Weight">The mixing weight (default `0.5`).</param>
    /// <returns>The blended color</returns>
    public static Model.Color4 Mix(Model.Color4 Color, Model.Color4 Other, Model.ColorSpace? Space, double? Weight) =>
        Mix(new ColorMixOptions { Color = Color, Other = Other, Space = Space, Weight = Weight });

    /// <summary>
    /// Blend two colors using a weighted mix that accounts for alpha.
    /// </summary>
    /// <param name="options">Blend two colors using a weighted mix that accounts for alpha.</param>
    /// <returns>The blended color</returns>
    public static Model.Color4 Mix(ColorMixOptions options) => Api.Mix(new Model.ColorMixRequest(options.Color, options.Other, options.Space, options.Weight)).Value;

    /// <summary>
    /// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Delta">The per-component delta.</param>
    /// <returns>The color with the component delta applied</returns>
    public static Model.Color4 Offset(Model.Color4 Color, Model.Vector4 Delta) =>
        Offset(new ColorOffsetOptions { Color = Color, Delta = Delta });

    /// <summary>
    /// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Delta">The per-component delta.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The color with the component delta applied</returns>
    public static Model.Color4 Offset(Model.Color4 Color, Model.Vector4 Delta, Model.ColorSpace? Space) =>
        Offset(new ColorOffsetOptions { Color = Color, Delta = Delta, Space = Space });

    /// <summary>
    /// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
    /// </summary>
    /// <param name="options">Add a per-component (x, y, z, w) delta to a color in the chosen color space.</param>
    /// <returns>The color with the component delta applied</returns>
    public static Model.Color4 Offset(ColorOffsetOptions options) => Api.Offset(new Model.ColorOffsetRequest(options.Color, options.Delta, options.Space)).Value;

    /// <summary>
    /// Offset every keyframe in a color channel by a per-component delta.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Delta">The per-component delta.</param>
    /// <returns>The color channel with the delta applied to every keyframe</returns>
    public static Model.Channel2d OffsetChannel(Model.Channel2d Channel, Model.Vector4 Delta) =>
        OffsetChannel(new ColorOffsetChannelOptions { Channel = Channel, Delta = Delta });

    /// <summary>
    /// Offset every keyframe in a color channel by a per-component delta.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Delta">The per-component delta.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The color channel with the delta applied to every keyframe</returns>
    public static Model.Channel2d OffsetChannel(Model.Channel2d Channel, Model.Vector4 Delta, Model.ColorSpace? Space) =>
        OffsetChannel(new ColorOffsetChannelOptions { Channel = Channel, Delta = Delta, Space = Space });

    /// <summary>
    /// Offset every keyframe in a color channel by a per-component delta.
    /// </summary>
    /// <param name="options">Offset every keyframe in a color channel by a per-component delta.</param>
    /// <returns>The color channel with the delta applied to every keyframe</returns>
    public static Model.Channel2d OffsetChannel(ColorOffsetChannelOptions options) => Api.OffsetChannel(new Model.ColorOffsetChannelRequest(options.Channel, options.Delta, options.Space)).Value;

    /// <summary>
    /// Increase a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The color with increased alpha</returns>
    public static Model.Color4 Opacify(double Amount, Model.Color4 Color) =>
        Opacify(new ColorOpacifyOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Increase a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">Increase a color's alpha channel by the given amount.</param>
    /// <returns>The color with increased alpha</returns>
    public static Model.Color4 Opacify(ColorOpacifyOptions options) => Api.Opacify(new Model.ColorOpacifyRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>The color with seeded jitter applied</returns>
    public static Model.Color4 Randomize(Model.Color4 Color) =>
        Randomize(new ColorRandomizeOptions { Color = Color });

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <returns>The color with seeded jitter applied</returns>
    public static Model.Color4 Randomize(Model.Color4 Color, Model.Vector4 Max) =>
        Randomize(new ColorRandomizeOptions { Color = Color, Max = Max });

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <param name="Min">The minimum component offset.</param>
    /// <returns>The color with seeded jitter applied</returns>
    public static Model.Color4 Randomize(Model.Color4 Color, Model.Vector4 Max, Model.Vector4 Min) =>
        Randomize(new ColorRandomizeOptions { Color = Color, Max = Max, Min = Min });

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <param name="Min">The minimum component offset.</param>
    /// <param name="Seed">The deterministic randomization seed.</param>
    /// <returns>The color with seeded jitter applied</returns>
    public static Model.Color4 Randomize(Model.Color4 Color, Model.Vector4 Max, Model.Vector4 Min, int? Seed) =>
        Randomize(new ColorRandomizeOptions { Color = Color, Max = Max, Min = Min, Seed = Seed });

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <param name="Min">The minimum component offset.</param>
    /// <param name="Seed">The deterministic randomization seed.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The color with seeded jitter applied</returns>
    public static Model.Color4 Randomize(Model.Color4 Color, Model.Vector4 Max, Model.Vector4 Min, int? Seed, Model.ColorSpace? Space) =>
        Randomize(new ColorRandomizeOptions { Color = Color, Max = Max, Min = Min, Seed = Seed, Space = Space });

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="options">Jitter a color's components within seeded per-component ranges in the chosen space.</param>
    /// <returns>The color with seeded jitter applied</returns>
    public static Model.Color4 Randomize(ColorRandomizeOptions options) => Api.Randomize(new Model.ColorRandomizeRequest(options.Color, options.Max, options.Min, options.Seed, options.Space)).Value;

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <returns>The color channel with seeded jitter applied to every keyframe</returns>
    public static Model.Channel2d RandomizeChannel(Model.Channel2d Channel) =>
        RandomizeChannel(new ColorRandomizeChannelOptions { Channel = Channel });

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <returns>The color channel with seeded jitter applied to every keyframe</returns>
    public static Model.Channel2d RandomizeChannel(Model.Channel2d Channel, Model.Vector4 Max) =>
        RandomizeChannel(new ColorRandomizeChannelOptions { Channel = Channel, Max = Max });

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <param name="Min">The minimum component offset.</param>
    /// <returns>The color channel with seeded jitter applied to every keyframe</returns>
    public static Model.Channel2d RandomizeChannel(Model.Channel2d Channel, Model.Vector4 Max, Model.Vector4 Min) =>
        RandomizeChannel(new ColorRandomizeChannelOptions { Channel = Channel, Max = Max, Min = Min });

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <param name="Min">The minimum component offset.</param>
    /// <param name="Seed">The deterministic randomization seed.</param>
    /// <returns>The color channel with seeded jitter applied to every keyframe</returns>
    public static Model.Channel2d RandomizeChannel(Model.Channel2d Channel, Model.Vector4 Max, Model.Vector4 Min, int? Seed) =>
        RandomizeChannel(new ColorRandomizeChannelOptions { Channel = Channel, Max = Max, Min = Min, Seed = Seed });

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Max">The maximum component offset.</param>
    /// <param name="Min">The minimum component offset.</param>
    /// <param name="Seed">The deterministic randomization seed.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The color channel with seeded jitter applied to every keyframe</returns>
    public static Model.Channel2d RandomizeChannel(Model.Channel2d Channel, Model.Vector4 Max, Model.Vector4 Min, int? Seed, Model.ColorSpace? Space) =>
        RandomizeChannel(new ColorRandomizeChannelOptions { Channel = Channel, Max = Max, Min = Min, Seed = Seed, Space = Space });

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="options">Jitter every keyframe of a color channel within seeded per-component ranges.</param>
    /// <returns>The color channel with seeded jitter applied to every keyframe</returns>
    public static Model.Channel2d RandomizeChannel(ColorRandomizeChannelOptions options) => Api.RandomizeChannel(new Model.ColorRandomizeChannelRequest(options.Channel, options.Max, options.Min, options.Seed, options.Space)).Value;

    /// <summary>
    /// Rotate a color's HSL hue by the given angle in degrees.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Degrees">The hue rotation in degrees.</param>
    /// <returns>The color with its HSL hue rotated</returns>
    public static Model.Color4 RotateHue(Model.Color4 Color, double Degrees) =>
        RotateHue(new ColorRotateHueOptions { Color = Color, Degrees = Degrees });

    /// <summary>
    /// Rotate a color's HSL hue by the given angle in degrees.
    /// </summary>
    /// <param name="options">Rotate a color's HSL hue by the given angle in degrees.</param>
    /// <returns>The color with its HSL hue rotated</returns>
    public static Model.Color4 RotateHue(ColorRotateHueOptions options) => Api.RotateHue(new Model.ColorRotateHueRequest(options.Color, options.Degrees)).Value;

    /// <summary>
    /// Raise a color's HSL saturation by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The color with its HSL saturation raised</returns>
    public static Model.Color4 Saturate(double Amount, Model.Color4 Color) =>
        Saturate(new ColorSaturateOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Raise a color's HSL saturation by the given amount.
    /// </summary>
    /// <param name="options">Raise a color's HSL saturation by the given amount.</param>
    /// <returns>The color with its HSL saturation raised</returns>
    public static Model.Color4 Saturate(ColorSaturateOptions options) => Api.Saturate(new Model.ColorSaturateRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Multiply a color's components by a per-component factor in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Factor">The per-component factor.</param>
    /// <returns>The color with the component factors applied</returns>
    public static Model.Color4 Scale(Model.Color4 Color, Model.Vector4 Factor) =>
        Scale(new ColorScaleOptions { Color = Color, Factor = Factor });

    /// <summary>
    /// Multiply a color's components by a per-component factor in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Factor">The per-component factor.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The color with the component factors applied</returns>
    public static Model.Color4 Scale(Model.Color4 Color, Model.Vector4 Factor, Model.ColorSpace? Space) =>
        Scale(new ColorScaleOptions { Color = Color, Factor = Factor, Space = Space });

    /// <summary>
    /// Multiply a color's components by a per-component factor in the chosen color space.
    /// </summary>
    /// <param name="options">Multiply a color's components by a per-component factor in the chosen color space.</param>
    /// <returns>The color with the component factors applied</returns>
    public static Model.Color4 Scale(ColorScaleOptions options) => Api.Scale(new Model.ColorScaleRequest(options.Color, options.Factor, options.Space)).Value;

    /// <summary>
    /// Multiply every keyframe of a color channel by a per-component factor.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Factor">The per-component factor.</param>
    /// <returns>The color channel with the factors applied to every keyframe</returns>
    public static Model.Channel2d ScaleChannel(Model.Channel2d Channel, Model.Vector4 Factor) =>
        ScaleChannel(new ColorScaleChannelOptions { Channel = Channel, Factor = Factor });

    /// <summary>
    /// Multiply every keyframe of a color channel by a per-component factor.
    /// </summary>
    /// <param name="Channel">The color keyframe channel.</param>
    /// <param name="Factor">The per-component factor.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The color channel with the factors applied to every keyframe</returns>
    public static Model.Channel2d ScaleChannel(Model.Channel2d Channel, Model.Vector4 Factor, Model.ColorSpace? Space) =>
        ScaleChannel(new ColorScaleChannelOptions { Channel = Channel, Factor = Factor, Space = Space });

    /// <summary>
    /// Multiply every keyframe of a color channel by a per-component factor.
    /// </summary>
    /// <param name="options">Multiply every keyframe of a color channel by a per-component factor.</param>
    /// <returns>The color channel with the factors applied to every keyframe</returns>
    public static Model.Channel2d ScaleChannel(ColorScaleChannelOptions options) => Api.ScaleChannel(new Model.ColorScaleChannelRequest(options.Channel, options.Factor, options.Space)).Value;

    /// <summary>
    /// Replace one component of a color in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Value">The new component value.</param>
    /// <returns>The color with the selected component replaced</returns>
    public static Model.Color4 SetComponent(Model.Color4 Color, int Component, double Value) =>
        SetComponent(new ColorSetComponentOptions { Color = Color, Component = Component, Value = Value });

    /// <summary>
    /// Replace one component of a color in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Component">The component index.</param>
    /// <param name="Value">The new component value.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The color with the selected component replaced</returns>
    public static Model.Color4 SetComponent(Model.Color4 Color, int Component, double Value, Model.ColorSpace? Space) =>
        SetComponent(new ColorSetComponentOptions { Color = Color, Component = Component, Value = Value, Space = Space });

    /// <summary>
    /// Replace one component of a color in the chosen color space.
    /// </summary>
    /// <param name="options">Replace one component of a color in the chosen color space.</param>
    /// <returns>The color with the selected component replaced</returns>
    public static Model.Color4 SetComponent(ColorSetComponentOptions options) => Api.SetComponent(new Model.ColorSetComponentRequest(options.Color, options.Component, options.Space, options.Value)).Value;

    /// <summary>
    /// Mix a color toward black by the given weight.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>The color mixed toward black</returns>
    public static Model.Color4 Shade(Model.Color4 Color) =>
        Shade(new ColorShadeOptions { Color = Color });

    /// <summary>
    /// Mix a color toward black by the given weight.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The color mixed toward black</returns>
    public static Model.Color4 Shade(Model.Color4 Color, Model.ColorSpace? Space) =>
        Shade(new ColorShadeOptions { Color = Color, Space = Space });

    /// <summary>
    /// Mix a color toward black by the given weight.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <param name="Weight">The shade weight (default `0.5`).</param>
    /// <returns>The color mixed toward black</returns>
    public static Model.Color4 Shade(Model.Color4 Color, Model.ColorSpace? Space, double? Weight) =>
        Shade(new ColorShadeOptions { Color = Color, Space = Space, Weight = Weight });

    /// <summary>
    /// Mix a color toward black by the given weight.
    /// </summary>
    /// <param name="options">Mix a color toward black by the given weight.</param>
    /// <returns>The color mixed toward black</returns>
    public static Model.Color4 Shade(ColorShadeOptions options) => Api.Shade(new Model.ColorShadeRequest(options.Color, options.Space, options.Weight)).Value;

    /// <summary>
    /// Mix a color toward white by the given weight.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>The color mixed toward white</returns>
    public static Model.Color4 Tint(Model.Color4 Color) =>
        Tint(new ColorTintOptions { Color = Color });

    /// <summary>
    /// Mix a color toward white by the given weight.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The color mixed toward white</returns>
    public static Model.Color4 Tint(Model.Color4 Color, Model.ColorSpace? Space) =>
        Tint(new ColorTintOptions { Color = Color, Space = Space });

    /// <summary>
    /// Mix a color toward white by the given weight.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <param name="Weight">The tint weight (default `0.5`).</param>
    /// <returns>The color mixed toward white</returns>
    public static Model.Color4 Tint(Model.Color4 Color, Model.ColorSpace? Space, double? Weight) =>
        Tint(new ColorTintOptions { Color = Color, Space = Space, Weight = Weight });

    /// <summary>
    /// Mix a color toward white by the given weight.
    /// </summary>
    /// <param name="options">Mix a color toward white by the given weight.</param>
    /// <returns>The color mixed toward white</returns>
    public static Model.Color4 Tint(ColorTintOptions options) => Api.Tint(new Model.ColorTintRequest(options.Color, options.Space, options.Weight)).Value;

    /// <summary>
    /// Convert a color to an (x, y, z, w) tuple in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <returns>The color components in the requested color space</returns>
    public static List<double> ToSpace(Model.Color4 Color) =>
        ToSpace(new ColorToSpaceOptions { Color = Color });

    /// <summary>
    /// Convert a color to an (x, y, z, w) tuple in the chosen color space.
    /// </summary>
    /// <param name="Color">The input color.</param>
    /// <param name="Space">The color space (default `rgb`).</param>
    /// <returns>The color components in the requested color space</returns>
    public static List<double> ToSpace(Model.Color4 Color, Model.ColorSpace? Space) =>
        ToSpace(new ColorToSpaceOptions { Color = Color, Space = Space });

    /// <summary>
    /// Convert a color to an (x, y, z, w) tuple in the chosen color space.
    /// </summary>
    /// <param name="options">Convert a color to an (x, y, z, w) tuple in the chosen color space.</param>
    /// <returns>The color components in the requested color space</returns>
    public static List<double> ToSpace(ColorToSpaceOptions options) => Api.ToSpace(new Model.ColorToSpaceRequest(options.Color, options.Space)).Value;

    /// <summary>
    /// Decrease a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="Amount">The operation amount.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The color with decreased alpha</returns>
    public static Model.Color4 Transparentize(double Amount, Model.Color4 Color) =>
        Transparentize(new ColorTransparentizeOptions { Amount = Amount, Color = Color });

    /// <summary>
    /// Decrease a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">Decrease a color's alpha channel by the given amount.</param>
    /// <returns>The color with decreased alpha</returns>
    public static Model.Color4 Transparentize(ColorTransparentizeOptions options) => Api.Transparentize(new Model.ColorTransparentizeRequest(options.Amount, options.Color)).Value;

    /// <summary>
    /// Return a color with its alpha channel set to the given value.
    /// </summary>
    /// <param name="Alpha">The target alpha.</param>
    /// <param name="Color">The input color.</param>
    /// <returns>The color with alpha set to the requested value</returns>
    public static Model.Color4 WithAlpha(double Alpha, Model.Color4 Color) =>
        WithAlpha(new ColorWithAlphaOptions { Alpha = Alpha, Color = Color });

    /// <summary>
    /// Return a color with its alpha channel set to the given value.
    /// </summary>
    /// <param name="options">Return a color with its alpha channel set to the given value.</param>
    /// <returns>The color with alpha set to the requested value</returns>
    public static Model.Color4 WithAlpha(ColorWithAlphaOptions options) => Api.WithAlpha(new Model.ColorWithAlphaRequest(options.Alpha, options.Color)).Value;
}
