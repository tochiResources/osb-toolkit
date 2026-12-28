// Color helper client: adjustments, mixing, gradients, spaces and channels.

using Newtonsoft.Json.Linq;

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

namespace OsbExamples.Libraries;

public static class Color
{
    public static void Main()
    {
        Channel2d channel = new(
            [
                new ChannelKeyframe(time: 0, value: [1, 0, 0, 1]),
                new ChannelKeyframe(time: 100, value: [0, 0, 1, 1]),
            ]
        );

        List<ColorStop> stops =
        [
            new(offset: 0, color: new Color4(a: 1, b: 0, g: 0, r: 0)),
            new(offset: 1, color: new Color4(a: 1, b: 1, g: 1, r: 1)),
        ];

        Color4 rgb = ExampleHelpers.Rgb;
        Color4 blue = new(a: 1, b: 1, g: 0, r: 0);
        static Vector4 Vec(double x, double y, double z, double w) => new(w: w, x: x, y: y, z: z);
        var results = new
        {
            // Hue: `adjustHue` and `rotateHue` turn the color around the color wheel by degrees.
            adjustHue = tochiRes.osbTK.Client.Core.Color.AdjustHue(
                new ColorAdjustHueOptions { Color = rgb, Degrees = 120 }
            ),

            apply = ExampleHelpers.Attempt(
                "Color.apply",
                () => tochiRes.osbTK.Client.Core.Color.Apply(
                    new ColorApplyOptions { Color = rgb, Op = ColorApplyOp.Lighten, Amount = 0.2 }
                )
            ),

            applyChannel = ExampleHelpers.Attempt(
                "Color.applyChannel",
                () =>
                    tochiRes.osbTK.Client.Core.Color.ApplyChannel(
                        new ColorApplyChannelOptions
                        {
                            Channel = channel,
                            Op = ColorApplyOp.Lighten,
                            Amount = 0.2,
                        }
                    )
            ),

            call = tochiRes.osbTK.Client.Core.Color.Call(
                "color.grayscale",
                new JObject { ["color"] = JToken.FromObject(rgb) }
            ),

            // `complement`, `grayscale` and `invert` need only the color.
            complement = tochiRes.osbTK.Client.Core.Color.Complement(
                new ColorComplementOptions { Color = rgb }
            ),

            // `lighten`, `darken`, `saturate` and `desaturate` move one HSL component by an amount
            // from 0 to 1.
            darken = tochiRes.osbTK.Client.Core.Color.Darken(
                new ColorDarkenOptions { Color = rgb, Amount = 0.2 }
            ),

            desaturate = tochiRes.osbTK.Client.Core.Color.Desaturate(
                new ColorDesaturateOptions { Color = rgb, Amount = 0.2 }
            ),

            fade = tochiRes.osbTK.Client.Core.Color.Fade(
                new ColorFadeOptions { Color = rgb, Alpha = 0.2 }
            ),

            // Alpha: `fade` and `withAlpha` set it, `fadeIn`/`opacify` raise it and
            // `fadeOut`/`transparentize` lower it.
            fadeIn = tochiRes.osbTK.Client.Core.Color.FadeIn(
                new ColorFadeInOptions { Color = rgb, Amount = 0.2 }
            ),

            fadeOut = tochiRes.osbTK.Client.Core.Color.FadeOut(
                new ColorFadeOutOptions { Color = rgb, Amount = 0.2 }
            ),

            // Color spaces: `toSpace` converts to HSL or another space and `fromSpace` back, the
            // components held in x, y, z and w.
            fromSpace = tochiRes.osbTK.Client.Core.Color.FromSpace(
                new ColorFromSpaceOptions { Value = Vec(1, 0, 0, 1), Space = ColorSpace.Rgb }
            ),

            // A gradient samples its color stops at a position from 0 to 1; `gradientChannel` bakes
            // it into keyframes over a time range.
            gradient = tochiRes.osbTK.Client.Core.Color.Gradient(
                new ColorGradientOptions { Stops = stops, T = 0.5, Space = ColorSpace.Rgb }
            ),

            gradientChannel = tochiRes.osbTK.Client.Core.Color.GradientChannel(
                new ColorGradientChannelOptions
                {
                    Stops = stops,
                    Count = 5,
                    Start = 0,
                    End = 100,
                }
            ),

            grayscale = tochiRes.osbTK.Client.Core.Color.Grayscale(
                new ColorGrayscaleOptions { Color = rgb }
            ),

            invert = tochiRes.osbTK.Client.Core.Color.Invert(
                new ColorInvertOptions { Color = rgb }
            ),

            lighten = tochiRes.osbTK.Client.Core.Color.Lighten(
                new ColorLightenOptions { Color = rgb, Amount = 0.2 }
            ),

            // `mix` blends toward another color by a weight; `shade` and `tint` blend toward black
            // and white.
            mix = tochiRes.osbTK.Client.Core.Color.Mix(
                new ColorMixOptions { Color = rgb, Other = blue, Weight = 0.5 }
            ),

            // `offset` adds to and `scale` multiplies the components in the given space; the
            // `...Channel` forms change every keyframe of a color channel.
            offset = tochiRes.osbTK.Client.Core.Color.Offset(
                new ColorOffsetOptions
                {
                    Color = rgb,
                    Space = ColorSpace.Rgb,
                    Delta = Vec(0.1, 0, 0, 0),
                }
            ),

            offsetChannel = tochiRes.osbTK.Client.Core.Color.OffsetChannel(
                new ColorOffsetChannelOptions
                {
                    Channel = channel,
                    Space = ColorSpace.Rgb,
                    Delta = Vec(0.1, 0, 0, 0),
                }
            ),

            opacify = tochiRes.osbTK.Client.Core.Color.Opacify(
                new ColorOpacifyOptions { Color = rgb, Amount = 0.2 }
            ),

            // `randomize` picks each component between min and max from a seed, so the same seed
            // gives the same color.
            randomize = tochiRes.osbTK.Client.Core.Color.Randomize(
                new ColorRandomizeOptions
                {
                    Color = rgb,
                    Seed = 1,
                    Min = Vec(0, 0, 0, 0),
                    Max = Vec(1, 1, 1, 1),
                }
            ),

            randomizeChannel = tochiRes.osbTK.Client.Core.Color.RandomizeChannel(
                new ColorRandomizeChannelOptions
                {
                    Channel = channel,
                    Seed = 1,
                    Min = Vec(0, 0, 0, 0),
                    Max = Vec(1, 1, 1, 1),
                }
            ),

            rotateHue = tochiRes.osbTK.Client.Core.Color.RotateHue(
                new ColorRotateHueOptions { Color = rgb, Degrees = 45 }
            ),

            saturate = tochiRes.osbTK.Client.Core.Color.Saturate(
                new ColorSaturateOptions { Color = rgb, Amount = 0.2 }
            ),

            scale = tochiRes.osbTK.Client.Core.Color.Scale(
                new ColorScaleOptions
                {
                    Color = rgb,
                    Space = ColorSpace.Rgb,
                    Factor = Vec(1.1, 1, 1, 1),
                }
            ),

            scaleChannel = tochiRes.osbTK.Client.Core.Color.ScaleChannel(
                new ColorScaleChannelOptions
                {
                    Channel = channel,
                    Space = ColorSpace.Rgb,
                    Factor = Vec(1.1, 1, 1, 1),
                }
            ),

            // `setComponent` replaces one component by index (0 = red).
            setComponent = tochiRes.osbTK.Client.Core.Color.SetComponent(
                new ColorSetComponentOptions { Color = rgb, Component = 0, Value = 0.5 }
            ),

            shade = tochiRes.osbTK.Client.Core.Color.Shade(
                new ColorShadeOptions { Color = rgb, Weight = 0.5 }
            ),

            tint = tochiRes.osbTK.Client.Core.Color.Tint(
                new ColorTintOptions { Color = rgb, Weight = 0.5 }
            ),

            toSpace = tochiRes.osbTK.Client.Core.Color.ToSpace(
                new ColorToSpaceOptions { Color = rgb, Space = ColorSpace.Hsl }
            ),

            transparentize = tochiRes.osbTK.Client.Core.Color.Transparentize(
                new ColorTransparentizeOptions { Color = rgb, Amount = 0.2 }
            ),

            withAlpha = tochiRes.osbTK.Client.Core.Color.WithAlpha(
                new ColorWithAlphaOptions { Color = rgb, Alpha = 0.5 }
            ),
        };

        ExampleHelpers.Print(results);
    }
}
