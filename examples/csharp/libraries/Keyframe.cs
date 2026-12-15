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
        Channel2d channel = ExampleHelpers.Channel();
        var results = new
        {
            align = osb.Keyframe.AlignKeyframes(
                new KeyframeAlignKeyframesOptions { Channel = channel, Beat = 250 }
            ),
            ease = osb.Keyframe.EaseKeyframes(
                new KeyframeEaseKeyframesOptions { Channel = channel, Easing = EasingValue.OutQuad }
            ),
            flatten = osb.Keyframe.Flatten(
                new KeyframeFlattenOptions { Channel = channel, Mode = "mean" }
            ),
            loop = osb.Keyframe.LoopKeyframes(
                new KeyframeLoopKeyframesOptions { Channel = channel, Count = 2 }
            ),
            merge = osb.Keyframe.MergeKeyframes(
                new KeyframeMergeKeyframesOptions { Channel = channel, Other = channel }
            ),
            mirror = osb.Keyframe.Mirror(new KeyframeMirrorOptions { Channel = channel, Pivot = 100 }),
            offset = osb.Keyframe.OffsetKeyframes(
                new KeyframeOffsetKeyframesOptions { Channel = channel, Delta = 10 }
            ),
            pulse = osb.Keyframe.Pulse(
                new KeyframePulseOptions { Amplitude = 10, Frequency = 2 }
            ),
            randomize = osb.Keyframe.Randomize(
                new KeyframeRandomizeOptions
                {
                    Channel = channel,
                    Seed = 1,
                    Min = 0.0,
                    Max = 10.0,
                }
            ),
            repeat = osb.Keyframe.RepeatKeyframes(
                new KeyframeRepeatKeyframesOptions { Channel = channel, Count = 2 }
            ),
            resample = osb.Keyframe.ResampleKeyframes(
                new KeyframeResampleKeyframesOptions { Channel = channel, Count = 5 }
            ),
            reverse = osb.Keyframe.ReverseKeyframes(new KeyframeReverseKeyframesOptions { Channel = channel }),
            scale = osb.Keyframe.ScaleKeyframes(
                new KeyframeScaleKeyframesOptions { Channel = channel, Factor = 2 }
            ),
            scatter = osb.Keyframe.Scatter(new KeyframeScatterOptions { Seed = 1, Count = 5 }),
            simplify = osb.Keyframe.SimplifyKeyframes(
                new KeyframeSimplifyKeyframesOptions { Channel = channel, Tolerance = 0.5 }
            ),
            smooth = osb.Keyframe.SmoothKeyframes(
                new KeyframeSmoothKeyframesOptions { Channel = channel, Window = 3 }
            ),
            stagger = osb.Keyframe.Stagger(new KeyframeStaggerOptions { Index = 3, Step = 100 }),
            call = osb.Keyframe.Call(
                "keyframe.scaleKeyframes",
                new JObject { ["channel"] = JToken.FromObject(channel), ["factor"] = 2 }
            ),
        };

        ExampleHelpers.Print(results);
    }
}
