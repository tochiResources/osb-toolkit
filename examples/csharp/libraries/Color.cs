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
        JObject channel = JObject.Parse(
            """
            {"keys":[{"time":0,"value":[1,0,0,1]},{"time":100,"value":[0,0,1,1]}]}
            """
        );
        List<ColorStopInput> stops =
        [
            new(offset: 0, color: new Color4(a: 1, b: 0, g: 0, r: 0)),
            new(offset: 1, color: new Color4(a: 1, b: 1, g: 1, r: 1)),
        ];
        Color4 rgb = ExampleHelpers.Rgb;
        Color4 blue = new(a: 1, b: 1, g: 0, r: 0);
        var results = new
        {
            adjustHue = osb.Color.AdjustHue(new ColorOptions { Color = rgb, Degrees = 120 }),
            apply = ExampleHelpers.Attempt(
                "Color.apply",
                () => osb.Color.Apply(new ColorOptions { Color = rgb, Op = "lighten", Amount = 0.2 })
            ),
            applyChannel = ExampleHelpers.Attempt(
                "Color.applyChannel",
                () =>
                    osb.Color.ApplyChannel(
                        new ColorOptions { Channel = channel, Op = "lighten", Amount = 0.2 }
                    )
            ),
            call = osb.Color.Call(
                "color.grayscale",
                new JObject { ["color"] = JToken.FromObject(rgb) }
            ),
            complement = osb.Color.Complement(new ColorOptions { Color = rgb }),
            darken = osb.Color.Darken(new ColorOptions { Color = rgb, Amount = 0.2 }),
            desaturate = osb.Color.Desaturate(new ColorOptions { Color = rgb, Amount = 0.2 }),
            fade = osb.Color.Fade(new ColorOptions { Color = rgb, Amount = 0.2 }),
            fadeIn = osb.Color.FadeIn(new ColorOptions { Color = rgb, Amount = 0.2 }),
            fadeOut = osb.Color.FadeOut(new ColorOptions { Color = rgb, Amount = 0.2 }),
            fromSpace = osb.Color.FromSpace(
                new ColorOptions { Value = new[] { 1.0, 0, 0, 1 }, Space = "rgb" }
            ),
            gradient = osb.Color.Gradient(
                new ColorOptions { Stops = stops, T = 0.5, Space = "rgb" }
            ),
            gradientChannel = osb.Color.GradientChannel(
                new ColorOptions
                {
                    Stops = stops,
                    Count = 5,
                    Start = 0,
                    End = 100,
                }
            ),
            grayscale = osb.Color.Grayscale(new ColorOptions { Color = rgb }),
            invert = osb.Color.Invert(new ColorOptions { Color = rgb }),
            lighten = osb.Color.Lighten(new ColorOptions { Color = rgb, Amount = 0.2 }),
            mix = osb.Color.Mix(new ColorOptions { Color = rgb, Other = blue, Weight = 0.5 }),
            offset = osb.Color.Offset(
                new ColorOptions { Color = rgb, Space = "rgb", Delta = new[] { 0.1, 0.0, 0.0, 0.0 } }
            ),
            offsetChannel = osb.Color.OffsetChannel(
                new ColorOptions
                {
                    Channel = channel,
                    Space = "rgb",
                    Delta = new[] { 0.1, 0.0, 0.0, 0.0 },
                }
            ),
            opacify = osb.Color.Opacify(new ColorOptions { Color = rgb, Amount = 0.2 }),
            randomize = osb.Color.Randomize(
                new ColorOptions
                {
                    Color = rgb,
                    Seed = 1,
                    Min = new[] { 0.0, 0.0, 0.0, 0.0 },
                    Max = new[] { 1.0, 1.0, 1.0, 1.0 },
                }
            ),
            randomizeChannel = osb.Color.RandomizeChannel(
                new ColorOptions
                {
                    Channel = channel,
                    Seed = 1,
                    Min = new[] { 0.0, 0.0, 0.0, 0.0 },
                    Max = new[] { 1.0, 1.0, 1.0, 1.0 },
                }
            ),
            rotateHue = osb.Color.RotateHue(new ColorOptions { Color = rgb, Degrees = 45 }),
            saturate = osb.Color.Saturate(new ColorOptions { Color = rgb, Amount = 0.2 }),
            scale = osb.Color.Scale(
                new ColorOptions { Color = rgb, Space = "rgb", Factor = new[] { 1.1, 1.0, 1.0, 1.0 } }
            ),
            scaleChannel = osb.Color.ScaleChannel(
                new ColorOptions
                {
                    Channel = channel,
                    Space = "rgb",
                    Factor = new[] { 1.1, 1.0, 1.0, 1.0 },
                }
            ),
            setComponent = osb.Color.SetComponent(
                new ColorOptions { Color = rgb, Component = 0, Value = 0.5 }
            ),
            shade = osb.Color.Shade(new ColorOptions { Color = rgb, Weight = 0.5 }),
            tint = osb.Color.Tint(new ColorOptions { Color = rgb, Weight = 0.5 }),
            toSpace = osb.Color.ToSpace(new ColorOptions { Color = rgb, Space = "hsl" }),
            transparentize = osb.Color.Transparentize(new ColorOptions { Color = rgb, Amount = 0.2 }),
            withAlpha = osb.Color.WithAlpha(new ColorOptions { Color = rgb, Alpha = 0.5 }),
        };

        ExampleHelpers.Print(results);
    }
}
