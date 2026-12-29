// Easing helper client: amplification, blending, remapping, sampling and generic call.

using Newtonsoft.Json.Linq;

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

namespace OsbExamples.Libraries;

public static class Easing
{
    public static void Main()
    {
        var results = new
        {
            // Every helper evaluates an easing at progress `t` (0 to 1) and returns the eased
            // value. `amplify` exaggerates the curve by an amount.
            amplify = tochiRes.osbTK.Client.Core.Easing.AmplifyEasing(
                new EasingAmplifyEasingOptions { Easing = OsbEasing.InQuad, T = 0.5, Amount = 2 }
            ),

            amplifyBezier = tochiRes.osbTK.Client.Core.Easing.AmplifyBezier(
                new EasingAmplifyBezierOptions
                {
                    X1 = 0.42,
                    Y1 = 0,
                    X2 = 0.58,
                    Y2 = 1,
                    T = 0.5,
                    Amount = 2,
                }
            ),

            // Cubic bezier easing from its two control points (x1, y1, x2, y2), like CSS
            // `cubic-bezier`.
            bezier = tochiRes.osbTK.Client.Core.Easing.BezierValue(
                new EasingBezierValueOptions
                {
                    X1 = 0.42,
                    Y1 = 0,
                    X2 = 0.58,
                    Y2 = 1,
                    T = 0.5,
                }
            ),

            // `blendEasing` mixes two easings by an amount; `composeEasing` feeds the inner
            // easing's result into the outer one.
            blend = tochiRes.osbTK.Client.Core.Easing.BlendEasing(
                new EasingBlendEasingOptions
                {
                    A = OsbEasing.InQuad,
                    B = OsbEasing.OutQuad,
                    T = 0.5,
                    Amount = 0.5,
                }
            ),

            call = tochiRes.osbTK.Client.Core.Easing.Call(
                "easing.reverseEasing",
                new JObject
                {
                    ["easing"] = JToken.FromObject(OsbEasing.InQuad),
                    ["t"] = 0.5,
                }
            ),

            compose = tochiRes.osbTK.Client.Core.Easing.ComposeEasing(
                new EasingComposeEasingOptions
                {
                    Outer = OsbEasing.OutQuad,
                    Inner = OsbEasing.InQuad,
                    T = 0.5,
                }
            ),

            // `mirrorEasing` plays the easing forward then back; `pingPongEasing` keeps bouncing
            // past t = 1; `repeatEasing` restarts it `count` times.
            mirror = tochiRes.osbTK.Client.Core.Easing.MirrorEasing(
                new EasingMirrorEasingOptions { Easing = OsbEasing.InQuad, T = 0.25 }
            ),

            pingPong = tochiRes.osbTK.Client.Core.Easing.PingPongEasing(
                new EasingPingPongEasingOptions { Easing = OsbEasing.InQuad, T = 0.75 }
            ),

            // `remapEasing` builds one curve from segments, each mapping a slice of progress to a
            // value range with its own easing.
            remap = tochiRes.osbTK.Client.Core.Easing.RemapEasing(
                new EasingRemapEasingOptions
                {
                    Segments =
                    [
                        new EasingSegment(
                            start: 0,
                            end: 0.5,
                            from: 0,
                            to: 0.5,
                            easing: OsbEasing.InQuad
                        ),

                        new EasingSegment(
                            start: 0.5,
                            end: 1,
                            from: 0.5,
                            to: 1,
                            easing: OsbEasing.OutQuad
                        ),
                    ],

                    T = 0.5,
                }
            ),

            repeat = tochiRes.osbTK.Client.Core.Easing.RepeatEasing(
                new EasingRepeatEasingOptions
                {
                    Easing = OsbEasing.InQuad,
                    T = 1.25,
                    Count = 2,
                }
            ),

            reverse = tochiRes.osbTK.Client.Core.Easing.ReverseEasing(
                new EasingReverseEasingOptions { Easing = OsbEasing.InQuad, T = 0.25 }
            ),

            // `sampleEasing` and `sampleBezier` return `count` evenly spaced values of the curve.
            sample = tochiRes.osbTK.Client.Core.Easing.SampleEasing(
                new EasingSampleEasingOptions { Easing = OsbEasing.InQuad, Count = 5 }
            ),

            sampleBezier = tochiRes.osbTK.Client.Core.Easing.SampleBezier(
                new EasingSampleBezierOptions
                {
                    X1 = 0.42,
                    Y1 = 0,
                    X2 = 0.58,
                    Y2 = 1,
                    Count = 5,
                }
            ),

            // `staggerEasing` gives the delay of item `index` when items start `step` ms apart;
            // `stretchEasing` evaluates the easing over a from..to range instead of 0..1.
            stagger = tochiRes.osbTK.Client.Core.Easing.StaggerEasing(
                new EasingStaggerEasingOptions { Index = 3, Step = 100 }
            ),

            stretch = tochiRes.osbTK.Client.Core.Easing.StretchEasing(
                new EasingStretchEasingOptions
                {
                    Easing = OsbEasing.InQuad,
                    T = 50,
                    From = 0,
                    To = 100,
                }
            ),
        };

        ExampleHelpers.Print(results);
    }
}
