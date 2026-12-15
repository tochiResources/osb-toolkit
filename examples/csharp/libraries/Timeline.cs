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
            add = osb.Timeline.Add(
                new TimelineAddOptions { Timeline = timeline, Channel = channel, Start = 500 }
            ),
            allClips = osb.Timeline.AllClips(new TimelineAllClipsOptions { Timeline = timeline }),
            childCount = osb.Timeline.ChildCount(new TimelineChildCountOptions { Timeline = timeline }),
            clipCount = osb.Timeline.ClipCount(new TimelineClipCountOptions { Timeline = timeline }),
            duration = osb.Timeline.Duration(new TimelineDurationOptions { Timeline = timeline }),
            flush = osb.Timeline.Flush(new TimelineFlushOptions { Timeline = timeline }),
            group = osb.Timeline.Group(new TimelineGroupOptions { Timeline = timeline, Child = timeline }),
            merge = osb.Timeline.Merge(new TimelineMergeOptions { Timeline = timeline, Other = timeline }),
            create = osb.Timeline.New(),
            repeat = osb.Timeline.Repeat(new TimelineRepeatOptions { Timeline = timeline, Count = 2 }),
            reverse = osb.Timeline.Reverse(new TimelineReverseOptions { Timeline = timeline }),
            scale = osb.Timeline.Scale(new TimelineScaleOptions { Timeline = timeline, Factor = 2 }),
            shift = osb.Timeline.Shift(new TimelineShiftOptions { Timeline = timeline, Delta = 100 }),
            slice = osb.Timeline.Slice(
                new TimelineSliceOptions { Timeline = timeline, Start = 0, End = 100 }
            ),
            stagger = osb.Timeline.Stagger(
                new TimelineStaggerOptions { Timeline = timeline, Step = 100 }
            ),
            timeRange = osb.Timeline.TimeRange(new TimelineTimeRangeOptions { Timeline = timeline }),
            call = osb.Timeline.Call(
                "timeline.durationOf",
                new JObject { ["timeline"] = JToken.FromObject(timeline) }
            ),
        };

        ExampleHelpers.Print(results);
    }
}
