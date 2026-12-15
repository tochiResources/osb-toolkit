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
        JObject channel = JObject.Parse(ExampleHelpers.ChannelJson);
        JObject timeline = JObject.Parse(ExampleHelpers.TimelineJson);
        var results = new
        {
            add = osb.Timeline.Add(
                new TimelineOptions { Timeline = timeline, Channel = channel, Start = 500 }
            ),
            allClips = osb.Timeline.AllClips(new TimelineOptions { Timeline = timeline }),
            childCount = osb.Timeline.ChildCount(new TimelineOptions { Timeline = timeline }),
            clipCount = osb.Timeline.ClipCount(new TimelineOptions { Timeline = timeline }),
            duration = osb.Timeline.Duration(new TimelineOptions { Timeline = timeline }),
            flush = osb.Timeline.Flush(new TimelineOptions { Timeline = timeline }),
            group = osb.Timeline.Group(new TimelineOptions { Child = timeline }),
            merge = osb.Timeline.Merge(new TimelineOptions { Timeline = timeline, Other = timeline }),
            create = osb.Timeline.New(new TimelineOptions { Channel = channel }),
            repeat = osb.Timeline.Repeat(new TimelineOptions { Timeline = timeline, Count = 2 }),
            reverse = osb.Timeline.Reverse(new TimelineOptions { Timeline = timeline }),
            scale = osb.Timeline.Scale(new TimelineOptions { Timeline = timeline, Factor = 2 }),
            shift = osb.Timeline.Shift(new TimelineOptions { Timeline = timeline, Delta = 100 }),
            slice = osb.Timeline.Slice(
                new TimelineOptions { Timeline = timeline, Start = 0, End = 100 }
            ),
            stagger = osb.Timeline.Stagger(
                new TimelineOptions { Timeline = timeline, Start = 0, Step = 100, Count = 3 }
            ),
            timeRange = osb.Timeline.TimeRange(new TimelineOptions { Timeline = timeline }),
            call = osb.Timeline.Call(
                "timeline.durationOf",
                new JObject { ["timeline"] = timeline }
            ),
        };

        ExampleHelpers.Print(results);
    }
}
