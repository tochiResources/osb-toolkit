// Color helper client: adjustments, mixing, gradients, spaces and channels.

using Newtonsoft.Json.Linq;

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

namespace OsbExamples.Libraries;

public static class Color
{
    public static void Main()
    {
        Channel2d channel = ExampleHelpers.ColorChannel();
        List<ColorStopInput> stops =
        [
            new(offset: 0, color: new Color4(a: 1, b: 0, g: 0, r: 0)),
            new(offset: 1, color: new Color4(a: 1, b: 1, g: 1, r: 1)),
        ];
        Color4 rgb = ExampleHelpers.Rgb;
        Color4 blue = new(a: 1, b: 1, g: 0, r: 0);
        var results = new
        {
            adjustHue = osb.Color.AdjustHue(new ColorAdjustHueOptions { Color = rgb, Degrees = 120 }),
            apply = ExampleHelpers.Attempt(
                "Color.apply",
                () => osb.Color.Apply(new ColorApplyOptions { Color = rgb, Op = "lighten", Amount = 0.2 })
            ),
            applyChannel = ExampleHelpers.Attempt(
                "Color.applyChannel",
                () =>
                    osb.Color.ApplyChannel(
                        new ColorApplyChannelOptions { Channel = channel, Op = "lighten", Amount = 0.2 }
                    )
            ),
            call = osb.Color.Call(
                "color.grayscale",
                new JObject { ["color"] = JToken.FromObject(rgb) }
            ),
            complement = osb.Color.Complement(new ColorComplementOptions { Color = rgb }),
            darken = osb.Color.Darken(new ColorDarkenOptions { Color = rgb, Amount = 0.2 }),
            desaturate = osb.Color.Desaturate(new ColorDesaturateOptions { Color = rgb, Amount = 0.2 }),
            fade = osb.Color.Fade(new ColorFadeOptions { Color = rgb, Alpha = 0.2 }),
            fadeIn = osb.Color.FadeIn(new ColorFadeInOptions { Color = rgb, Amount = 0.2 }),
            fadeOut = osb.Color.FadeOut(new ColorFadeOutOptions { Color = rgb, Amount = 0.2 }),
            fromSpace = osb.Color.FromSpace(
                new ColorFromSpaceOptions { Value = new List<double> { 1.0, 0, 0, 1 }, Space = "rgb" }
            ),
            gradient = osb.Color.Gradient(
                new ColorGradientOptions { Stops = stops, T = 0.5, Space = "rgb" }
            ),
            gradientChannel = osb.Color.GradientChannel(
                new ColorGradientChannelOptions
                {
                    Stops = stops,
                    Count = 5,
                    Start = 0,
                    End = 100,
                }
            ),
            grayscale = osb.Color.Grayscale(new ColorGrayscaleOptions { Color = rgb }),
            invert = osb.Color.Invert(new ColorInvertOptions { Color = rgb }),
            lighten = osb.Color.Lighten(new ColorLightenOptions { Color = rgb, Amount = 0.2 }),
            mix = osb.Color.Mix(new ColorMixOptions { Color = rgb, Other = blue, Weight = 0.5 }),
            offset = osb.Color.Offset(
                new ColorOffsetOptions { Color = rgb, Space = "rgb", Delta = new List<double> { 0.1, 0.0, 0.0, 0.0 } }
            ),
            offsetChannel = osb.Color.OffsetChannel(
                new ColorOffsetChannelOptions
                {
                    Channel = channel,
                    Space = "rgb",
                    Delta = new List<double> { 0.1, 0.0, 0.0, 0.0 },
                }
            ),
            opacify = osb.Color.Opacify(new ColorOpacifyOptions { Color = rgb, Amount = 0.2 }),
            randomize = osb.Color.Randomize(
                new ColorRandomizeOptions
                {
                    Color = rgb,
                    Seed = 1,
                    Min = new List<double> { 0.0, 0.0, 0.0, 0.0 },
                    Max = new List<double> { 1.0, 1.0, 1.0, 1.0 },
                }
            ),
            randomizeChannel = osb.Color.RandomizeChannel(
                new ColorRandomizeChannelOptions
                {
                    Channel = channel,
                    Seed = 1,
                    Min = new List<double> { 0.0, 0.0, 0.0, 0.0 },
                    Max = new List<double> { 1.0, 1.0, 1.0, 1.0 },
                }
            ),
            rotateHue = osb.Color.RotateHue(new ColorRotateHueOptions { Color = rgb, Degrees = 45 }),
            saturate = osb.Color.Saturate(new ColorSaturateOptions { Color = rgb, Amount = 0.2 }),
            scale = osb.Color.Scale(
                new ColorScaleOptions { Color = rgb, Space = "rgb", Factor = new List<double> { 1.1, 1.0, 1.0, 1.0 } }
            ),
            scaleChannel = osb.Color.ScaleChannel(
                new ColorScaleChannelOptions
                {
                    Channel = channel,
                    Space = "rgb",
                    Factor = new List<double> { 1.1, 1.0, 1.0, 1.0 },
                }
            ),
            setComponent = osb.Color.SetComponent(
                new ColorSetComponentOptions { Color = rgb, Component = 0, Value = 0.5 }
            ),
            shade = osb.Color.Shade(new ColorShadeOptions { Color = rgb, Weight = 0.5 }),
            tint = osb.Color.Tint(new ColorTintOptions { Color = rgb, Weight = 0.5 }),
            toSpace = osb.Color.ToSpace(new ColorToSpaceOptions { Color = rgb, Space = "hsl" }),
            transparentize = osb.Color.Transparentize(new ColorTransparentizeOptions { Color = rgb, Amount = 0.2 }),
            withAlpha = osb.Color.WithAlpha(new ColorWithAlphaOptions { Color = rgb, Alpha = 0.5 }),
        };

        ExampleHelpers.Print(results);
    }
}
