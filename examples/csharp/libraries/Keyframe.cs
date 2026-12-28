// Keyframe helper client: constructors, channel transforms and generic call.

using Newtonsoft.Json.Linq;

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

namespace OsbExamples.Libraries;

public static class Keyframe
{
    public static void Main()
    {
        Channel2d channel = new(
            [
                new ChannelKeyframe(time: 0, value: [0, 0]),
                new ChannelKeyframe(time: 1000, value: [100, 50]),
            ]
        );

        var results = new
        {
            // A channel is a list of timed values. `alignKeyframes` snaps the times to a beat
            // length; `easeKeyframes` sets the easing between them.
            align = tochiRes.osbTK.Client.Core.Keyframe.AlignKeyframes(
                new KeyframeAlignKeyframesOptions { Channel = channel, Beat = 250 }
            ),

            ease = tochiRes.osbTK.Client.Core.Keyframe.EaseKeyframes(
                new KeyframeEaseKeyframesOptions { Channel = channel, Easing = OsbEasing.OutQuad }
            ),

            // `flatten` collapses the values to one (here their mean).
            flatten = tochiRes.osbTK.Client.Core.Keyframe.Flatten(
                new KeyframeFlattenOptions { Channel = channel, Mode = FlattenMode.Mean }
            ),

            // `loopKeyframes` and `repeatKeyframes` play the channel `count` times;
            // `mergeKeyframes` joins two channels; `mirror` reflects the times around a pivot.
            loop = tochiRes.osbTK.Client.Core.Keyframe.LoopKeyframes(
                new KeyframeLoopKeyframesOptions { Channel = channel, Count = 2 }
            ),

            merge = tochiRes.osbTK.Client.Core.Keyframe.MergeKeyframes(
                new KeyframeMergeKeyframesOptions { Channel = channel, Other = channel }
            ),

            mirror = tochiRes.osbTK.Client.Core.Keyframe.Mirror(
                new KeyframeMirrorOptions { Channel = channel, Pivot = 100 }
            ),

            offset = tochiRes.osbTK.Client.Core.Keyframe.OffsetKeyframes(
                new KeyframeOffsetKeyframesOptions { Channel = channel, Delta = 10 }
            ),

            // Generators: `pulse` builds a wave from an amplitude and frequency; `scatter` and
            // `stagger` build seeded or evenly delayed values.
            pulse = tochiRes.osbTK.Client.Core.Keyframe.Pulse(
                new KeyframePulseOptions { Amplitude = 10, Frequency = 2 }
            ),

            // `randomize` replaces the values with seeded random ones between min and max.
            randomize = tochiRes.osbTK.Client.Core.Keyframe.Randomize(
                new KeyframeRandomizeOptions
                {
                    Channel = channel,
                    Seed = 1,
                    Min = 0.0,
                    Max = 10.0,
                }
            ),

            repeat = tochiRes.osbTK.Client.Core.Keyframe.RepeatKeyframes(
                new KeyframeRepeatKeyframesOptions { Channel = channel, Count = 2 }
            ),

            // `resampleKeyframes` evaluates the channel at `count` even times; `simplifyKeyframes`
            // drops keys the curve does not need within a tolerance; `smoothKeyframes` averages
            // over a window.
            resample = tochiRes.osbTK.Client.Core.Keyframe.ResampleKeyframes(
                new KeyframeResampleKeyframesOptions { Channel = channel, Count = 5 }
            ),

            reverse = tochiRes.osbTK.Client.Core.Keyframe.ReverseKeyframes(
                new KeyframeReverseKeyframesOptions { Channel = channel }
            ),

            scale = tochiRes.osbTK.Client.Core.Keyframe.ScaleKeyframes(
                new KeyframeScaleKeyframesOptions { Channel = channel, Factor = 2 }
            ),

            scatter = tochiRes.osbTK.Client.Core.Keyframe.Scatter(
                new KeyframeScatterOptions { Seed = 1, Count = 5 }
            ),

            simplify = tochiRes.osbTK.Client.Core.Keyframe.SimplifyKeyframes(
                new KeyframeSimplifyKeyframesOptions { Channel = channel, Tolerance = 0.5 }
            ),

            smooth = tochiRes.osbTK.Client.Core.Keyframe.SmoothKeyframes(
                new KeyframeSmoothKeyframesOptions { Channel = channel, Window = 3 }
            ),

            stagger = tochiRes.osbTK.Client.Core.Keyframe.Stagger(
                new KeyframeStaggerOptions { Index = 3, Step = 100 }
            ),

            call = tochiRes.osbTK.Client.Core.Keyframe.Call(
                "keyframe.scaleKeyframes",
                new JObject { ["channel"] = JToken.FromObject(channel), ["factor"] = 2 }
            ),
        };

        ExampleHelpers.Print(results);
    }
}
