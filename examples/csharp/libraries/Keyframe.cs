// Keyframe helper client: constructors, channel transforms and generic call.

using Newtonsoft.Json.Linq;

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

using EasingValue = tochiRes.osbTK.Model.Easing;

namespace OsbExamples.Libraries;

public static class Keyframe
{
    public static void Main()
    {
        JObject channel = JObject.Parse(ExampleHelpers.ChannelJson);
        var results = new
        {
            align = osb.Keyframe.AlignKeyframes(
                new KeyframeOptions { Channel = channel, Beat = 250 }
            ),
            ease = osb.Keyframe.EaseKeyframes(
                new KeyframeOptions { Channel = channel, Easing = EasingValue.OutQuad }
            ),
            flatten = osb.Keyframe.Flatten(
                new KeyframeOptions { Channel = channel, Mode = "mean" }
            ),
            loop = osb.Keyframe.LoopKeyframes(
                new KeyframeOptions { Channel = channel, Count = 2 }
            ),
            merge = osb.Keyframe.MergeKeyframes(
                new KeyframeOptions { Channel = channel, Other = channel }
            ),
            mirror = osb.Keyframe.Mirror(new KeyframeOptions { Channel = channel, Pivot = 100 }),
            offset = osb.Keyframe.OffsetKeyframes(
                new KeyframeOptions { Channel = channel, Delta = 10 }
            ),
            pulse = osb.Keyframe.Pulse(
                new KeyframeOptions { Channel = channel, Amplitude = 10, Frequency = 2 }
            ),
            randomize = osb.Keyframe.Randomize(
                new KeyframeOptions
                {
                    Channel = channel,
                    Seed = 1,
                    Min = new[] { 0.0 },
                    Max = new[] { 10.0 },
                }
            ),
            repeat = osb.Keyframe.RepeatKeyframes(
                new KeyframeOptions { Channel = channel, Count = 2 }
            ),
            resample = osb.Keyframe.ResampleKeyframes(
                new KeyframeOptions { Channel = channel, Count = 5 }
            ),
            reverse = osb.Keyframe.ReverseKeyframes(new KeyframeOptions { Channel = channel }),
            scale = osb.Keyframe.ScaleKeyframes(
                new KeyframeOptions { Channel = channel, Factor = 2 }
            ),
            scatter = osb.Keyframe.Scatter(new KeyframeOptions { Seed = 1, Count = 5 }),
            simplify = osb.Keyframe.SimplifyKeyframes(
                new KeyframeOptions { Channel = channel, Tolerance = 0.5 }
            ),
            smooth = osb.Keyframe.SmoothKeyframes(
                new KeyframeOptions { Channel = channel, Window = 3 }
            ),
            stagger = osb.Keyframe.Stagger(new KeyframeOptions { Index = 3, Step = 100 }),
            call = osb.Keyframe.Call(
                "keyframe.scaleKeyframes",
                new JObject { ["channel"] = channel, ["factor"] = 2 }
            ),
        };

        ExampleHelpers.Print(results);
    }
}
