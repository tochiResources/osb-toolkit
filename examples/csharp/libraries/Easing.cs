// Easing helper client: amplification, blending, remapping, sampling and generic call.

using Newtonsoft.Json.Linq;

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

using EasingValue = tochiRes.osbTK.Model.Easing;

namespace OsbExamples.Libraries;

public static class Easing
{
    public static void Main()
    {
        var results = new
        {
            amplify = osb.EasingHelpers.AmplifyEasing(
                new EasingHelperOptions { Easing = EasingValue.InQuad, T = 0.5, Amount = 2 }
            ),
            amplifyBezier = osb.EasingHelpers.AmplifyBezier(
                new EasingHelperOptions
                {
                    X1 = 0.42,
                    Y1 = 0,
                    X2 = 0.58,
                    Y2 = 1,
                    T = 0.5,
                    Amount = 2,
                }
            ),
            bezier = osb.EasingHelpers.BezierValue(
                new EasingHelperOptions
                {
                    X1 = 0.42,
                    Y1 = 0,
                    X2 = 0.58,
                    Y2 = 1,
                    T = 0.5,
                }
            ),
            blend = osb.EasingHelpers.BlendEasing(
                new EasingHelperOptions
                {
                    A = EasingValue.InQuad,
                    B = EasingValue.OutQuad,
                    T = 0.5,
                    Amount = 0.5,
                }
            ),
            call = osb.EasingHelpers.Call(
                "easing.reverseEasing",
                new JObject
                {
                    ["easing"] = JToken.FromObject(EasingValue.InQuad),
                    ["t"] = 0.5,
                }
            ),
            compose = osb.EasingHelpers.ComposeEasing(
                new EasingHelperOptions
                {
                    Outer = EasingValue.OutQuad,
                    Inner = EasingValue.InQuad,
                    T = 0.5,
                }
            ),
            mirror = osb.EasingHelpers.MirrorEasing(
                new EasingHelperOptions { Easing = EasingValue.InQuad, T = 0.25 }
            ),
            pingPong = osb.EasingHelpers.PingPongEasing(
                new EasingHelperOptions { Easing = EasingValue.InQuad, T = 0.75 }
            ),
            remap = osb.EasingHelpers.RemapEasing(
                new EasingHelperOptions
                {
                    Segments =
                    [
                        new EasingSegmentInput(
                            start: 0,
                            end: 0.5,
                            from: 0,
                            to: 0.5,
                            easing: EasingValue.InQuad
                        ),
                        new EasingSegmentInput(
                            start: 0.5,
                            end: 1,
                            from: 0.5,
                            to: 1,
                            easing: EasingValue.OutQuad
                        ),
                    ],
                    T = 0.5,
                }
            ),
            repeat = osb.EasingHelpers.RepeatEasing(
                new EasingHelperOptions
                {
                    Easing = EasingValue.InQuad,
                    T = 1.25,
                    Count = 2,
                }
            ),
            reverse = osb.EasingHelpers.ReverseEasing(
                new EasingHelperOptions { Easing = EasingValue.InQuad, T = 0.25 }
            ),
            sample = osb.EasingHelpers.SampleEasing(
                new EasingHelperOptions { Easing = EasingValue.InQuad, Count = 5 }
            ),
            sampleBezier = osb.EasingHelpers.SampleBezier(
                new EasingHelperOptions
                {
                    X1 = 0.42,
                    Y1 = 0,
                    X2 = 0.58,
                    Y2 = 1,
                    Count = 5,
                }
            ),
            stagger = osb.EasingHelpers.StaggerEasing(
                new EasingHelperOptions { Index = 3, Step = 100 }
            ),
            stretch = osb.EasingHelpers.StretchEasing(
                new EasingHelperOptions
                {
                    Easing = EasingValue.InQuad,
                    T = 50,
                    From = 0,
                    To = 100,
                }
            ),
        };

        ExampleHelpers.Print(results);
    }
}
