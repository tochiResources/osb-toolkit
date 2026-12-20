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
    /// <param name="color">The input color.</param>
    /// <param name="degrees">The hue rotation in degrees.</param>
    /// <returns>The color with its HSL hue rotated</returns>
    public static Model.Color4 AdjustHue(Model.Color4 color, double degrees) =>
        AdjustHue(new ColorAdjustHueOptions { Color = color, Degrees = degrees });

    /// <summary>
    /// Rotate a color's HSL hue by the given angle in degrees.
    /// </summary>
    /// <param name="options">Rotate a color's HSL hue by the given angle in degrees.</param>
    /// <returns>The color with its HSL hue rotated</returns>
    public static Model.Color4 AdjustHue(ColorAdjustHueOptions options) => Api.AdjustHue(new Model.ColorAdjustHueRequest(color: options.Color, degrees: options.Degrees)).Value;

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="op">The named color operation.</param>
    /// <returns>The color after applying the named operation</returns>
    public static Model.Color4 Apply(Model.Color4 color, Model.ColorApplyOp op) =>
        Apply(new ColorApplyOptions { Color = color, Op = op });

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="op">The named color operation.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color after applying the named operation</returns>
    public static Model.Color4 Apply(Model.Color4 color, Model.ColorApplyOp op, ColorApplyOptions options)
    {
        options.Color = color;
        options.Op = op;
        return Apply(options);
    }

    /// <summary>
    /// Apply a named color operation to a single color.
    /// </summary>
    /// <param name="options">Apply a named color operation to a single color.</param>
    /// <returns>The color after applying the named operation</returns>
    public static Model.Color4 Apply(ColorApplyOptions options) => Api.Apply(new Model.ColorApplyRequest(alpha: options.Alpha, amount: options.Amount, color: options.Color, component: options.Component, degrees: options.Degrees, op: options.Op, other: options.Other, space: options.Space, value: options.Value, weight: options.Weight)).Value;

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="channel">The color keyframe channel.</param>
    /// <param name="op">The named color operation.</param>
    /// <returns>The color channel after applying the named operation to every keyframe</returns>
    public static Model.Channel2d ApplyChannel(Model.Channel2d channel, Model.ColorApplyOp op) =>
        ApplyChannel(new ColorApplyChannelOptions { Channel = channel, Op = op });

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="channel">The color keyframe channel.</param>
    /// <param name="op">The named color operation.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color channel after applying the named operation to every keyframe</returns>
    public static Model.Channel2d ApplyChannel(Model.Channel2d channel, Model.ColorApplyOp op, ColorApplyChannelOptions options)
    {
        options.Channel = channel;
        options.Op = op;
        return ApplyChannel(options);
    }

    /// <summary>
    /// Apply a named color operation to every keyframe in a color channel.
    /// </summary>
    /// <param name="options">Apply a named color operation to every keyframe in a color channel.</param>
    /// <returns>The color channel after applying the named operation to every keyframe</returns>
    public static Model.Channel2d ApplyChannel(ColorApplyChannelOptions options) => Api.ApplyChannel(new Model.ColorApplyChannelRequest(alpha: options.Alpha, amount: options.Amount, channel: options.Channel, component: options.Component, degrees: options.Degrees, op: options.Op, other: options.Other, space: options.Space, value: options.Value, weight: options.Weight)).Value;

    /// <summary>
    /// Dispatch a raw color helper by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The color, color channel, or component tuple returned by the invoked color helper</returns>
    public static object Call(string name) =>
        Call(new HelperOptions { Name = name });

    /// <summary>
    /// Dispatch a raw color helper by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The color, color channel, or component tuple returned by the invoked color helper</returns>
    public static object Call(string name, object input) =>
        Call(new HelperOptions { Name = name, Input = input });

    /// <summary>
    /// Dispatch a raw color helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The color, color channel, or component tuple returned by the invoked color helper</returns>
    public static object Call(HelperOptions options) => Api.Call(new Model.HelperRequest(input: options.Input, name: options.Name)).Value;

    /// <summary>
    /// Return the color with its HSL hue rotated by 180 degrees.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <returns>The complementary color, 180 degrees around the hue wheel</returns>
    public static Model.Color4 Complement(Model.Color4 color) =>
        Complement(new ColorComplementOptions { Color = color });

    /// <summary>
    /// Return the color with its HSL hue rotated by 180 degrees.
    /// </summary>
    /// <param name="options">Return the color with its HSL hue rotated by 180 degrees.</param>
    /// <returns>The complementary color, 180 degrees around the hue wheel</returns>
    public static Model.Color4 Complement(ColorComplementOptions options) => Api.Complement(new Model.ColorComplementRequest(color: options.Color)).Value;

    /// <summary>
    /// Reduce a color's HSL lightness by the given amount.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="amount">The operation amount.</param>
    /// <returns>The color with its HSL lightness reduced</returns>
    public static Model.Color4 Darken(Model.Color4 color, double amount) =>
        Darken(new ColorDarkenOptions { Color = color, Amount = amount });

    /// <summary>
    /// Reduce a color's HSL lightness by the given amount.
    /// </summary>
    /// <param name="options">Reduce a color's HSL lightness by the given amount.</param>
    /// <returns>The color with its HSL lightness reduced</returns>
    public static Model.Color4 Darken(ColorDarkenOptions options) => Api.Darken(new Model.ColorDarkenRequest(amount: options.Amount, color: options.Color)).Value;

    /// <summary>
    /// Reduce a color's HSL saturation by the given amount.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="amount">The operation amount.</param>
    /// <returns>The color with its HSL saturation reduced</returns>
    public static Model.Color4 Desaturate(Model.Color4 color, double amount) =>
        Desaturate(new ColorDesaturateOptions { Color = color, Amount = amount });

    /// <summary>
    /// Reduce a color's HSL saturation by the given amount.
    /// </summary>
    /// <param name="options">Reduce a color's HSL saturation by the given amount.</param>
    /// <returns>The color with its HSL saturation reduced</returns>
    public static Model.Color4 Desaturate(ColorDesaturateOptions options) => Api.Desaturate(new Model.ColorDesaturateRequest(amount: options.Amount, color: options.Color)).Value;

    /// <summary>
    /// Set a color's alpha channel to the given alpha value.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="alpha">The target alpha.</param>
    /// <returns>The color with alpha set to the requested value</returns>
    public static Model.Color4 Fade(Model.Color4 color, double alpha) =>
        Fade(new ColorFadeOptions { Color = color, Alpha = alpha });

    /// <summary>
    /// Set a color's alpha channel to the given alpha value.
    /// </summary>
    /// <param name="options">Set a color's alpha channel to the given alpha value.</param>
    /// <returns>The color with alpha set to the requested value</returns>
    public static Model.Color4 Fade(ColorFadeOptions options) => Api.Fade(new Model.ColorFadeRequest(alpha: options.Alpha, color: options.Color)).Value;

    /// <summary>
    /// Raise a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="amount">The operation amount.</param>
    /// <returns>The color with raised alpha</returns>
    public static Model.Color4 FadeIn(Model.Color4 color, double amount) =>
        FadeIn(new ColorFadeInOptions { Color = color, Amount = amount });

    /// <summary>
    /// Raise a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">Raise a color's alpha channel by the given amount.</param>
    /// <returns>The color with raised alpha</returns>
    public static Model.Color4 FadeIn(ColorFadeInOptions options) => Api.FadeIn(new Model.ColorFadeInRequest(amount: options.Amount, color: options.Color)).Value;

    /// <summary>
    /// Lower a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="amount">The operation amount.</param>
    /// <returns>The color with lowered alpha</returns>
    public static Model.Color4 FadeOut(Model.Color4 color, double amount) =>
        FadeOut(new ColorFadeOutOptions { Color = color, Amount = amount });

    /// <summary>
    /// Lower a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">Lower a color's alpha channel by the given amount.</param>
    /// <returns>The color with lowered alpha</returns>
    public static Model.Color4 FadeOut(ColorFadeOutOptions options) => Api.FadeOut(new Model.ColorFadeOutRequest(amount: options.Amount, color: options.Color)).Value;

    /// <summary>
    /// Build a color from hue/saturation/brightness/alpha components.
    /// </summary>
    /// <param name="hue">The hue in turns.</param>
    /// <param name="saturation">The saturation.</param>
    /// <param name="brightness">The brightness.</param>
    /// <param name="alpha">The alpha.</param>
    /// <returns>Build a color from hue/saturation/brightness/alpha components.</returns>
    public static Model.Color4 FromHsb(double hue, double saturation, double brightness, double alpha) =>
        FromHsb(new ColorFromHsbOptions { Hue = hue, Saturation = saturation, Brightness = brightness, Alpha = alpha });

    /// <summary>
    /// Build a color from hue/saturation/brightness/alpha components.
    /// </summary>
    /// <param name="options">Build a color from hue/saturation/brightness/alpha components.</param>
    /// <returns>Build a color from hue/saturation/brightness/alpha components.</returns>
    public static Model.Color4 FromHsb(ColorFromHsbOptions options) => Api.FromHsb(new Model.ColorFromHsbRequest(alpha: options.Alpha, brightness: options.Brightness, hue: options.Hue, saturation: options.Saturation)).Value;

    /// <summary>
    /// Build a color from an HSL vector `[h, s, l, a]`.
    /// </summary>
    /// <param name="hsl">The hue/saturation/lightness/alpha vector.</param>
    /// <returns>Build a color from an HSL vector `[h, s, l, a]`.</returns>
    public static Model.Color4 FromHsl(Model.Vector4 hsl) =>
        FromHsl(new ColorFromHslOptions { Hsl = hsl });

    /// <summary>
    /// Build a color from an HSL vector `[h, s, l, a]`.
    /// </summary>
    /// <param name="options">Build a color from an HSL vector `[h, s, l, a]`.</param>
    /// <returns>Build a color from an HSL vector `[h, s, l, a]`.</returns>
    public static Model.Color4 FromHsl(ColorFromHslOptions options) => Api.FromHsl(new Model.ColorFromHslRequest(hsl: options.Hsl)).Value;

    /// <summary>
    /// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
    /// </summary>
    /// <param name="value">The color components in the source space.</param>
    /// <returns>The color converted from the requested color space</returns>
    public static Model.Color4 FromSpace(Model.Vector4 value) =>
        FromSpace(new ColorFromSpaceOptions { Value = value });

    /// <summary>
    /// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
    /// </summary>
    /// <param name="value">The color components in the source space.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color converted from the requested color space</returns>
    public static Model.Color4 FromSpace(Model.Vector4 value, ColorFromSpaceOptions options)
    {
        options.Value = value;
        return FromSpace(options);
    }

    /// <summary>
    /// Convert an (x, y, z, w) tuple from the chosen color space back to a color.
    /// </summary>
    /// <param name="options">Convert an (x, y, z, w) tuple from the chosen color space back to a color.</param>
    /// <returns>The color converted from the requested color space</returns>
    public static Model.Color4 FromSpace(ColorFromSpaceOptions options) => Api.FromSpace(new Model.ColorFromSpaceRequest(space: options.Space, value: options.Value)).Value;

    /// <summary>
    /// Sample a multi-stop gradient at a normalized time in the chosen color space.
    /// </summary>
    /// <param name="stops">The gradient stops.</param>
    /// <param name="t">The sample time.</param>
    /// <returns>The color sampled from the gradient at the requested time</returns>
    public static Model.Color4 Gradient(List<Model.ColorStop> stops, double t) =>
        Gradient(new ColorGradientOptions { Stops = stops, T = t });

    /// <summary>
    /// Sample a multi-stop gradient at a normalized time in the chosen color space.
    /// </summary>
    /// <param name="stops">The gradient stops.</param>
    /// <param name="t">The sample time.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color sampled from the gradient at the requested time</returns>
    public static Model.Color4 Gradient(List<Model.ColorStop> stops, double t, ColorGradientOptions options)
    {
        options.Stops = stops;
        options.T = t;
        return Gradient(options);
    }

    /// <summary>
    /// Sample a multi-stop gradient at a normalized time in the chosen color space.
    /// </summary>
    /// <param name="options">Sample a multi-stop gradient at a normalized time in the chosen color space.</param>
    /// <returns>The color sampled from the gradient at the requested time</returns>
    public static Model.Color4 Gradient(ColorGradientOptions options) => Api.Gradient(new Model.ColorGradientRequest(repeat: options.Repeat, space: options.Space, stops: options.Stops, t: options.T)).Value;

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="stops">The gradient stops.</param>
    /// <returns>The color channel sampled from the gradient over the requested range</returns>
    public static Model.Channel2d GradientChannel(List<Model.ColorStop> stops) =>
        GradientChannel(new ColorGradientChannelOptions { Stops = stops });

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="stops">The gradient stops.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color channel sampled from the gradient over the requested range</returns>
    public static Model.Channel2d GradientChannel(List<Model.ColorStop> stops, ColorGradientChannelOptions options)
    {
        options.Stops = stops;
        return GradientChannel(options);
    }

    /// <summary>
    /// Build a color keyframe channel by sampling a gradient across a time range.
    /// </summary>
    /// <param name="options">Build a color keyframe channel by sampling a gradient across a time range.</param>
    /// <returns>The color channel sampled from the gradient over the requested range</returns>
    public static Model.Channel2d GradientChannel(ColorGradientChannelOptions options) => Api.GradientChannel(new Model.ColorGradientChannelRequest(count: options.Count, end: options.End, repeat: options.Repeat, space: options.Space, start: options.Start, stops: options.Stops)).Value;

    /// <summary>
    /// Drop HSL saturation to zero while preserving lightness and alpha.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <returns>The color with HSL saturation removed</returns>
    public static Model.Color4 Grayscale(Model.Color4 color) =>
        Grayscale(new ColorGrayscaleOptions { Color = color });

    /// <summary>
    /// Drop HSL saturation to zero while preserving lightness and alpha.
    /// </summary>
    /// <param name="options">Drop HSL saturation to zero while preserving lightness and alpha.</param>
    /// <returns>The color with HSL saturation removed</returns>
    public static Model.Color4 Grayscale(ColorGrayscaleOptions options) => Api.Grayscale(new Model.ColorGrayscaleRequest(color: options.Color)).Value;

    /// <summary>
    /// Invert RGB channels while keeping alpha unchanged.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <returns>The color with RGB channels inverted</returns>
    public static Model.Color4 Invert(Model.Color4 color) =>
        Invert(new ColorInvertOptions { Color = color });

    /// <summary>
    /// Invert RGB channels while keeping alpha unchanged.
    /// </summary>
    /// <param name="options">Invert RGB channels while keeping alpha unchanged.</param>
    /// <returns>The color with RGB channels inverted</returns>
    public static Model.Color4 Invert(ColorInvertOptions options) => Api.Invert(new Model.ColorInvertRequest(color: options.Color)).Value;

    /// <summary>
    /// Linearly interpolate between two colors.
    /// </summary>
    /// <param name="a">The color at `t = 0`.</param>
    /// <param name="b">The color at `t = 1`.</param>
    /// <param name="t">The interpolation factor.</param>
    /// <returns>Linearly interpolate between two colors.</returns>
    public static Model.Color4 Lerp(Model.Color4 a, Model.Color4 b, double t) =>
        Lerp(new ColorLerpOptions { A = a, B = b, T = t });

    /// <summary>
    /// Linearly interpolate between two colors.
    /// </summary>
    /// <param name="options">Linearly interpolate between two colors.</param>
    /// <returns>Linearly interpolate between two colors.</returns>
    public static Model.Color4 Lerp(ColorLerpOptions options) => Api.Lerp(new Model.ColorLerpRequest(a: options.A, b: options.B, t: options.T)).Value;

    /// <summary>
    /// Raise a color's HSL lightness by the given amount.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="amount">The operation amount.</param>
    /// <returns>The color with its HSL lightness raised</returns>
    public static Model.Color4 Lighten(Model.Color4 color, double amount) =>
        Lighten(new ColorLightenOptions { Color = color, Amount = amount });

    /// <summary>
    /// Raise a color's HSL lightness by the given amount.
    /// </summary>
    /// <param name="options">Raise a color's HSL lightness by the given amount.</param>
    /// <returns>The color with its HSL lightness raised</returns>
    public static Model.Color4 Lighten(ColorLightenOptions options) => Api.Lighten(new Model.ColorLightenRequest(amount: options.Amount, color: options.Color)).Value;

    /// <summary>
    /// Blend two colors using a weighted mix that accounts for alpha.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="other">The second color.</param>
    /// <returns>The blended color</returns>
    public static Model.Color4 Mix(Model.Color4 color, Model.Color4 other) =>
        Mix(new ColorMixOptions { Color = color, Other = other });

    /// <summary>
    /// Blend two colors using a weighted mix that accounts for alpha.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="other">The second color.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The blended color</returns>
    public static Model.Color4 Mix(Model.Color4 color, Model.Color4 other, ColorMixOptions options)
    {
        options.Color = color;
        options.Other = other;
        return Mix(options);
    }

    /// <summary>
    /// Blend two colors using a weighted mix that accounts for alpha.
    /// </summary>
    /// <param name="options">Blend two colors using a weighted mix that accounts for alpha.</param>
    /// <returns>The blended color</returns>
    public static Model.Color4 Mix(ColorMixOptions options) => Api.Mix(new Model.ColorMixRequest(color: options.Color, other: options.Other, space: options.Space, weight: options.Weight)).Value;

    /// <summary>
    /// Multiply a color RGB channels by a factor, preserving alpha.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="factor">The RGB multiplier.</param>
    /// <returns>Multiply a color RGB channels by a factor, preserving alpha.</returns>
    public static Model.Color4 MultiplyRgb(Model.Color4 color, double factor) =>
        MultiplyRgb(new ColorMultiplyRgbOptions { Color = color, Factor = factor });

    /// <summary>
    /// Multiply a color RGB channels by a factor, preserving alpha.
    /// </summary>
    /// <param name="options">Multiply a color RGB channels by a factor, preserving alpha.</param>
    /// <returns>Multiply a color RGB channels by a factor, preserving alpha.</returns>
    public static Model.Color4 MultiplyRgb(ColorMultiplyRgbOptions options) => Api.MultiplyRgb(new Model.ColorMultiplyRgbRequest(color: options.Color, factor: options.Factor)).Value;

    /// <summary>
    /// Return a named color from the OpenTK palette.
    /// </summary>
    /// <param name="name">The palette color name.</param>
    /// <returns>Return a named color from the OpenTK palette.</returns>
    public static Model.Color4 Named(Model.ColorName name) =>
        Named(new ColorNamedOptions { Name = name });

    /// <summary>
    /// Return a named color from the OpenTK palette.
    /// </summary>
    /// <param name="options">Return a named color from the OpenTK palette.</param>
    /// <returns>Return a named color from the OpenTK palette.</returns>
    public static Model.Color4 Named(ColorNamedOptions options) => Api.Named(new Model.ColorNamedRequest(name: options.Name)).Value;

    /// <summary>
    /// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="delta">The per-component delta.</param>
    /// <returns>The color with the component delta applied</returns>
    public static Model.Color4 Offset(Model.Color4 color, Model.Vector4 delta) =>
        Offset(new ColorOffsetOptions { Color = color, Delta = delta });

    /// <summary>
    /// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="delta">The per-component delta.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color with the component delta applied</returns>
    public static Model.Color4 Offset(Model.Color4 color, Model.Vector4 delta, ColorOffsetOptions options)
    {
        options.Color = color;
        options.Delta = delta;
        return Offset(options);
    }

    /// <summary>
    /// Add a per-component (x, y, z, w) delta to a color in the chosen color space.
    /// </summary>
    /// <param name="options">Add a per-component (x, y, z, w) delta to a color in the chosen color space.</param>
    /// <returns>The color with the component delta applied</returns>
    public static Model.Color4 Offset(ColorOffsetOptions options) => Api.Offset(new Model.ColorOffsetRequest(color: options.Color, delta: options.Delta, space: options.Space)).Value;

    /// <summary>
    /// Offset every keyframe in a color channel by a per-component delta.
    /// </summary>
    /// <param name="channel">The color keyframe channel.</param>
    /// <param name="delta">The per-component delta.</param>
    /// <returns>The color channel with the delta applied to every keyframe</returns>
    public static Model.Channel2d OffsetChannel(Model.Channel2d channel, Model.Vector4 delta) =>
        OffsetChannel(new ColorOffsetChannelOptions { Channel = channel, Delta = delta });

    /// <summary>
    /// Offset every keyframe in a color channel by a per-component delta.
    /// </summary>
    /// <param name="channel">The color keyframe channel.</param>
    /// <param name="delta">The per-component delta.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color channel with the delta applied to every keyframe</returns>
    public static Model.Channel2d OffsetChannel(Model.Channel2d channel, Model.Vector4 delta, ColorOffsetChannelOptions options)
    {
        options.Channel = channel;
        options.Delta = delta;
        return OffsetChannel(options);
    }

    /// <summary>
    /// Offset every keyframe in a color channel by a per-component delta.
    /// </summary>
    /// <param name="options">Offset every keyframe in a color channel by a per-component delta.</param>
    /// <returns>The color channel with the delta applied to every keyframe</returns>
    public static Model.Channel2d OffsetChannel(ColorOffsetChannelOptions options) => Api.OffsetChannel(new Model.ColorOffsetChannelRequest(channel: options.Channel, delta: options.Delta, space: options.Space)).Value;

    /// <summary>
    /// Increase a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="amount">The operation amount.</param>
    /// <returns>The color with increased alpha</returns>
    public static Model.Color4 Opacify(Model.Color4 color, double amount) =>
        Opacify(new ColorOpacifyOptions { Color = color, Amount = amount });

    /// <summary>
    /// Increase a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">Increase a color's alpha channel by the given amount.</param>
    /// <returns>The color with increased alpha</returns>
    public static Model.Color4 Opacify(ColorOpacifyOptions options) => Api.Opacify(new Model.ColorOpacifyRequest(amount: options.Amount, color: options.Color)).Value;

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <returns>The color with seeded jitter applied</returns>
    public static Model.Color4 Randomize(Model.Color4 color) =>
        Randomize(new ColorRandomizeOptions { Color = color });

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color with seeded jitter applied</returns>
    public static Model.Color4 Randomize(Model.Color4 color, ColorRandomizeOptions options)
    {
        options.Color = color;
        return Randomize(options);
    }

    /// <summary>
    /// Jitter a color's components within seeded per-component ranges in the chosen space.
    /// </summary>
    /// <param name="options">Jitter a color's components within seeded per-component ranges in the chosen space.</param>
    /// <returns>The color with seeded jitter applied</returns>
    public static Model.Color4 Randomize(ColorRandomizeOptions options) => Api.Randomize(new Model.ColorRandomizeRequest(color: options.Color, max: options.Max, min: options.Min, seed: options.Seed, space: options.Space)).Value;

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="channel">The color keyframe channel.</param>
    /// <returns>The color channel with seeded jitter applied to every keyframe</returns>
    public static Model.Channel2d RandomizeChannel(Model.Channel2d channel) =>
        RandomizeChannel(new ColorRandomizeChannelOptions { Channel = channel });

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="channel">The color keyframe channel.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color channel with seeded jitter applied to every keyframe</returns>
    public static Model.Channel2d RandomizeChannel(Model.Channel2d channel, ColorRandomizeChannelOptions options)
    {
        options.Channel = channel;
        return RandomizeChannel(options);
    }

    /// <summary>
    /// Jitter every keyframe of a color channel within seeded per-component ranges.
    /// </summary>
    /// <param name="options">Jitter every keyframe of a color channel within seeded per-component ranges.</param>
    /// <returns>The color channel with seeded jitter applied to every keyframe</returns>
    public static Model.Channel2d RandomizeChannel(ColorRandomizeChannelOptions options) => Api.RandomizeChannel(new Model.ColorRandomizeChannelRequest(channel: options.Channel, max: options.Max, min: options.Min, seed: options.Seed, space: options.Space)).Value;

    /// <summary>
    /// Rotate a color's HSL hue by the given angle in degrees.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="degrees">The hue rotation in degrees.</param>
    /// <returns>The color with its HSL hue rotated</returns>
    public static Model.Color4 RotateHue(Model.Color4 color, double degrees) =>
        RotateHue(new ColorRotateHueOptions { Color = color, Degrees = degrees });

    /// <summary>
    /// Rotate a color's HSL hue by the given angle in degrees.
    /// </summary>
    /// <param name="options">Rotate a color's HSL hue by the given angle in degrees.</param>
    /// <returns>The color with its HSL hue rotated</returns>
    public static Model.Color4 RotateHue(ColorRotateHueOptions options) => Api.RotateHue(new Model.ColorRotateHueRequest(color: options.Color, degrees: options.Degrees)).Value;

    /// <summary>
    /// Raise a color's HSL saturation by the given amount.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="amount">The operation amount.</param>
    /// <returns>The color with its HSL saturation raised</returns>
    public static Model.Color4 Saturate(Model.Color4 color, double amount) =>
        Saturate(new ColorSaturateOptions { Color = color, Amount = amount });

    /// <summary>
    /// Raise a color's HSL saturation by the given amount.
    /// </summary>
    /// <param name="options">Raise a color's HSL saturation by the given amount.</param>
    /// <returns>The color with its HSL saturation raised</returns>
    public static Model.Color4 Saturate(ColorSaturateOptions options) => Api.Saturate(new Model.ColorSaturateRequest(amount: options.Amount, color: options.Color)).Value;

    /// <summary>
    /// Multiply a color's components by a per-component factor in the chosen color space.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="factor">The per-component factor.</param>
    /// <returns>The color with the component factors applied</returns>
    public static Model.Color4 Scale(Model.Color4 color, Model.Vector4 factor) =>
        Scale(new ColorScaleOptions { Color = color, Factor = factor });

    /// <summary>
    /// Multiply a color's components by a per-component factor in the chosen color space.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="factor">The per-component factor.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color with the component factors applied</returns>
    public static Model.Color4 Scale(Model.Color4 color, Model.Vector4 factor, ColorScaleOptions options)
    {
        options.Color = color;
        options.Factor = factor;
        return Scale(options);
    }

    /// <summary>
    /// Multiply a color's components by a per-component factor in the chosen color space.
    /// </summary>
    /// <param name="options">Multiply a color's components by a per-component factor in the chosen color space.</param>
    /// <returns>The color with the component factors applied</returns>
    public static Model.Color4 Scale(ColorScaleOptions options) => Api.Scale(new Model.ColorScaleRequest(color: options.Color, factor: options.Factor, space: options.Space)).Value;

    /// <summary>
    /// Multiply every keyframe of a color channel by a per-component factor.
    /// </summary>
    /// <param name="channel">The color keyframe channel.</param>
    /// <param name="factor">The per-component factor.</param>
    /// <returns>The color channel with the factors applied to every keyframe</returns>
    public static Model.Channel2d ScaleChannel(Model.Channel2d channel, Model.Vector4 factor) =>
        ScaleChannel(new ColorScaleChannelOptions { Channel = channel, Factor = factor });

    /// <summary>
    /// Multiply every keyframe of a color channel by a per-component factor.
    /// </summary>
    /// <param name="channel">The color keyframe channel.</param>
    /// <param name="factor">The per-component factor.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color channel with the factors applied to every keyframe</returns>
    public static Model.Channel2d ScaleChannel(Model.Channel2d channel, Model.Vector4 factor, ColorScaleChannelOptions options)
    {
        options.Channel = channel;
        options.Factor = factor;
        return ScaleChannel(options);
    }

    /// <summary>
    /// Multiply every keyframe of a color channel by a per-component factor.
    /// </summary>
    /// <param name="options">Multiply every keyframe of a color channel by a per-component factor.</param>
    /// <returns>The color channel with the factors applied to every keyframe</returns>
    public static Model.Channel2d ScaleChannel(ColorScaleChannelOptions options) => Api.ScaleChannel(new Model.ColorScaleChannelRequest(channel: options.Channel, factor: options.Factor, space: options.Space)).Value;

    /// <summary>
    /// Replace one component of a color in the chosen color space.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="component">The component index.</param>
    /// <param name="value">The new component value.</param>
    /// <returns>The color with the selected component replaced</returns>
    public static Model.Color4 SetComponent(Model.Color4 color, int component, double value) =>
        SetComponent(new ColorSetComponentOptions { Color = color, Component = component, Value = value });

    /// <summary>
    /// Replace one component of a color in the chosen color space.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="component">The component index.</param>
    /// <param name="value">The new component value.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color with the selected component replaced</returns>
    public static Model.Color4 SetComponent(Model.Color4 color, int component, double value, ColorSetComponentOptions options)
    {
        options.Color = color;
        options.Component = component;
        options.Value = value;
        return SetComponent(options);
    }

    /// <summary>
    /// Replace one component of a color in the chosen color space.
    /// </summary>
    /// <param name="options">Replace one component of a color in the chosen color space.</param>
    /// <returns>The color with the selected component replaced</returns>
    public static Model.Color4 SetComponent(ColorSetComponentOptions options) => Api.SetComponent(new Model.ColorSetComponentRequest(color: options.Color, component: options.Component, space: options.Space, value: options.Value)).Value;

    /// <summary>
    /// Mix a color toward black by the given weight.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <returns>The color mixed toward black</returns>
    public static Model.Color4 Shade(Model.Color4 color) =>
        Shade(new ColorShadeOptions { Color = color });

    /// <summary>
    /// Mix a color toward black by the given weight.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color mixed toward black</returns>
    public static Model.Color4 Shade(Model.Color4 color, ColorShadeOptions options)
    {
        options.Color = color;
        return Shade(options);
    }

    /// <summary>
    /// Mix a color toward black by the given weight.
    /// </summary>
    /// <param name="options">Mix a color toward black by the given weight.</param>
    /// <returns>The color mixed toward black</returns>
    public static Model.Color4 Shade(ColorShadeOptions options) => Api.Shade(new Model.ColorShadeRequest(color: options.Color, space: options.Space, weight: options.Weight)).Value;

    /// <summary>
    /// Mix a color toward white by the given weight.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <returns>The color mixed toward white</returns>
    public static Model.Color4 Tint(Model.Color4 color) =>
        Tint(new ColorTintOptions { Color = color });

    /// <summary>
    /// Mix a color toward white by the given weight.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color mixed toward white</returns>
    public static Model.Color4 Tint(Model.Color4 color, ColorTintOptions options)
    {
        options.Color = color;
        return Tint(options);
    }

    /// <summary>
    /// Mix a color toward white by the given weight.
    /// </summary>
    /// <param name="options">Mix a color toward white by the given weight.</param>
    /// <returns>The color mixed toward white</returns>
    public static Model.Color4 Tint(ColorTintOptions options) => Api.Tint(new Model.ColorTintRequest(color: options.Color, space: options.Space, weight: options.Weight)).Value;

    /// <summary>
    /// Convert a color to its HSL vector `[h, s, l, a]`.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <returns>Convert a color to its HSL vector `[h, s, l, a]`.</returns>
    public static Model.Vector4 ToHsl(Model.Color4 color) =>
        ToHsl(new ColorToHslOptions { Color = color });

    /// <summary>
    /// Convert a color to its HSL vector `[h, s, l, a]`.
    /// </summary>
    /// <param name="options">Convert a color to its HSL vector `[h, s, l, a]`.</param>
    /// <returns>Convert a color to its HSL vector `[h, s, l, a]`.</returns>
    public static Model.Vector4 ToHsl(ColorToHslOptions options) => Api.ToHsl(new Model.ColorToHslRequest(color: options.Color)).Value;

    /// <summary>
    /// Convert a color to 8-bit RGBA channels.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <returns>Convert a color to 8-bit RGBA channels.</returns>
    public static Model.RgbaColor ToRgba8(Model.Color4 color) =>
        ToRgba8(new ColorToRgba8Options { Color = color });

    /// <summary>
    /// Convert a color to 8-bit RGBA channels.
    /// </summary>
    /// <param name="options">Convert a color to 8-bit RGBA channels.</param>
    /// <returns>Convert a color to 8-bit RGBA channels.</returns>
    public static Model.RgbaColor ToRgba8(ColorToRgba8Options options) => Api.ToRgba8(new Model.ColorToRgba8Request(color: options.Color)).Value;

    /// <summary>
    /// Convert a color to an (x, y, z, w) tuple in the chosen color space.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <returns>The color components in the requested color space</returns>
    public static List<double> ToSpace(Model.Color4 color) =>
        ToSpace(new ColorToSpaceOptions { Color = color });

    /// <summary>
    /// Convert a color to an (x, y, z, w) tuple in the chosen color space.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The color components in the requested color space</returns>
    public static List<double> ToSpace(Model.Color4 color, ColorToSpaceOptions options)
    {
        options.Color = color;
        return ToSpace(options);
    }

    /// <summary>
    /// Convert a color to an (x, y, z, w) tuple in the chosen color space.
    /// </summary>
    /// <param name="options">Convert a color to an (x, y, z, w) tuple in the chosen color space.</param>
    /// <returns>The color components in the requested color space</returns>
    public static List<double> ToSpace(ColorToSpaceOptions options) => Api.ToSpace(new Model.ColorToSpaceRequest(color: options.Color, space: options.Space)).Value;

    /// <summary>
    /// Decrease a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="amount">The operation amount.</param>
    /// <returns>The color with decreased alpha</returns>
    public static Model.Color4 Transparentize(Model.Color4 color, double amount) =>
        Transparentize(new ColorTransparentizeOptions { Color = color, Amount = amount });

    /// <summary>
    /// Decrease a color's alpha channel by the given amount.
    /// </summary>
    /// <param name="options">Decrease a color's alpha channel by the given amount.</param>
    /// <returns>The color with decreased alpha</returns>
    public static Model.Color4 Transparentize(ColorTransparentizeOptions options) => Api.Transparentize(new Model.ColorTransparentizeRequest(amount: options.Amount, color: options.Color)).Value;

    /// <summary>
    /// Return a color with its alpha channel set to the given value.
    /// </summary>
    /// <param name="color">The input color.</param>
    /// <param name="alpha">The target alpha.</param>
    /// <returns>The color with alpha set to the requested value</returns>
    public static Model.Color4 WithAlpha(Model.Color4 color, double alpha) =>
        WithAlpha(new ColorWithAlphaOptions { Color = color, Alpha = alpha });

    /// <summary>
    /// Return a color with its alpha channel set to the given value.
    /// </summary>
    /// <param name="options">Return a color with its alpha channel set to the given value.</param>
    /// <returns>The color with alpha set to the requested value</returns>
    public static Model.Color4 WithAlpha(ColorWithAlphaOptions options) => Api.WithAlpha(new Model.ColorWithAlphaRequest(alpha: options.Alpha, color: options.Color)).Value;
}
