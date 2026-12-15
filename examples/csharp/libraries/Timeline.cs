// Timeline helper client: composition, slicing, transforms and generic call.

using Newtonsoft.Json.Linq;

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

namespace OsbExamples.Libraries;

public static class Timeline
{
    public static void Main()
    {
        Channel2d channel = ExampleHelpers.Channel();
        TimelineTree timeline = ExampleHelpers.Timeline();
        var results = new
        {
            add = tochiRes.osbTK.Client.Core.Timeline.Add(
                new TimelineAddOptions { Timeline = timeline, Channel = channel, Start = 500 }
            ),
            allClips = tochiRes.osbTK.Client.Core.Timeline.AllClips(new TimelineAllClipsOptions { Timeline = timeline }),
            childCount = tochiRes.osbTK.Client.Core.Timeline.ChildCount(new TimelineChildCountOptions { Timeline = timeline }),
            clipCount = tochiRes.osbTK.Client.Core.Timeline.ClipCount(new TimelineClipCountOptions { Timeline = timeline }),
            duration = tochiRes.osbTK.Client.Core.Timeline.Duration(new TimelineDurationOptions { Timeline = timeline }),
            flush = tochiRes.osbTK.Client.Core.Timeline.Flush(new TimelineFlushOptions { Timeline = timeline }),
            group = tochiRes.osbTK.Client.Core.Timeline.Group(new TimelineGroupOptions { Timeline = timeline, Child = timeline }),
            merge = tochiRes.osbTK.Client.Core.Timeline.Merge(new TimelineMergeOptions { Timeline = timeline, Other = timeline }),
            create = tochiRes.osbTK.Client.Core.Timeline.New(),
            repeat = tochiRes.osbTK.Client.Core.Timeline.Repeat(new TimelineRepeatOptions { Timeline = timeline, Count = 2 }),
            reverse = tochiRes.osbTK.Client.Core.Timeline.Reverse(new TimelineReverseOptions { Timeline = timeline }),
            scale = tochiRes.osbTK.Client.Core.Timeline.Scale(new TimelineScaleOptions { Timeline = timeline, Factor = 2 }),
            shift = tochiRes.osbTK.Client.Core.Timeline.Shift(new TimelineShiftOptions { Timeline = timeline, Delta = 100 }),
            slice = tochiRes.osbTK.Client.Core.Timeline.Slice(
                new TimelineSliceOptions { Timeline = timeline, Start = 0, End = 100 }
            ),
            stagger = tochiRes.osbTK.Client.Core.Timeline.Stagger(
                new TimelineStaggerOptions { Timeline = timeline, Step = 100 }
            ),
            timeRange = tochiRes.osbTK.Client.Core.Timeline.TimeRange(new TimelineTimeRangeOptions { Timeline = timeline }),
            call = tochiRes.osbTK.Client.Core.Timeline.Call(
                "timeline.durationOf",
                new JObject { ["timeline"] = JToken.FromObject(timeline) }
            ),
        };

        ExampleHelpers.Print(results);
    }
}
