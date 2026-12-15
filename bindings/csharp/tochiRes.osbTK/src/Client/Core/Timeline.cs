#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Timeline` client.
/// </summary>
public sealed class Timeline
{
    private readonly TimelineAPI api;

    /// <summary>
    /// Creates a new `Timeline` client.
    /// </summary>
    public Timeline(TimelineAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Timeline` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Timeline;

    /// <summary>
    /// Add a keyframe channel clip to a timeline at a start time.
    /// </summary>
    /// <param name="Channel">The channel to add as a clip.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.add helper result</returns>
    public Model.TimelineTree Add(Model.Channel2d Channel, Model.TimelineTree Timeline) =>
        this.Add(new TimelineAddOptions { Channel = Channel, Timeline = Timeline });

    /// <summary>
    /// Add a keyframe channel clip to a timeline at a start time.
    /// </summary>
    /// <param name="Channel">The channel to add as a clip.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="Start">The clip start time.</param>
    /// <returns>The Timeline.add helper result</returns>
    public Model.TimelineTree Add(Model.Channel2d Channel, Model.TimelineTree Timeline, double? Start) =>
        this.Add(new TimelineAddOptions { Channel = Channel, Timeline = Timeline, Start = Start });

    /// <summary>
    /// Add a keyframe channel clip to a timeline at a start time.
    /// </summary>
    /// <param name="options">A `Timeline.add` request.</param>
    /// <returns>The Timeline.add helper result</returns>
    public Model.TimelineTree Add(TimelineAddOptions options) => api.Add(new Model.TimelineAddRequest(options.Channel, options.Start, options.Timeline)).Value;

    /// <summary>
    /// Return every clip in a timeline tree in shared time coordinates.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.allClips helper result</returns>
    public List<Model.TimelineClipItem> AllClips(Model.TimelineTree Timeline) =>
        this.AllClips(new TimelineAllClipsOptions { Timeline = Timeline });

    /// <summary>
    /// Return every clip in a timeline tree in shared time coordinates.
    /// </summary>
    /// <param name="options">A `Timeline.allClips` request.</param>
    /// <returns>The Timeline.allClips helper result</returns>
    public List<Model.TimelineClipItem> AllClips(TimelineAllClipsOptions options) => api.AllClips(new Model.TimelineAllClipsRequest(options.Timeline)).Value;

    /// <summary>
    /// Dispatch a raw timeline helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The timeline helper result</returns>
    public object Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a raw timeline helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The timeline helper result</returns>
    public object Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a raw timeline helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The timeline helper result</returns>
    public object Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Return the number of direct child timelines.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.childCount helper result</returns>
    public double ChildCount(Model.TimelineTree Timeline) =>
        this.ChildCount(new TimelineChildCountOptions { Timeline = Timeline });

    /// <summary>
    /// Return the number of direct child timelines.
    /// </summary>
    /// <param name="options">A `Timeline.childCount` request.</param>
    /// <returns>The Timeline.childCount helper result</returns>
    public double ChildCount(TimelineChildCountOptions options) => api.ChildCount(new Model.TimelineChildCountRequest(options.Timeline)).Value;

    /// <summary>
    /// Return the total number of clips across a timeline tree.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.clipCount helper result</returns>
    public double ClipCount(Model.TimelineTree Timeline) =>
        this.ClipCount(new TimelineClipCountOptions { Timeline = Timeline });

    /// <summary>
    /// Return the total number of clips across a timeline tree.
    /// </summary>
    /// <param name="options">A `Timeline.clipCount` request.</param>
    /// <returns>The Timeline.clipCount helper result</returns>
    public double ClipCount(TimelineClipCountOptions options) => api.ClipCount(new Model.TimelineClipCountRequest(options.Timeline)).Value;

    /// <summary>
    /// Return a timeline tree's latest clip end time.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.duration helper result</returns>
    public double Duration(Model.TimelineTree Timeline) =>
        this.Duration(new TimelineDurationOptions { Timeline = Timeline });

    /// <summary>
    /// Return a timeline tree's latest clip end time.
    /// </summary>
    /// <param name="options">A `Timeline.duration` request.</param>
    /// <returns>The Timeline.duration helper result</returns>
    public double Duration(TimelineDurationOptions options) => api.Duration(new Model.TimelineDurationRequest(options.Timeline)).Value;

    /// <summary>
    /// Flatten a timeline tree and resolve every clip to absolute time.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.flush helper result</returns>
    public Model.TimelineTree Flush(Model.TimelineTree Timeline) =>
        this.Flush(new TimelineFlushOptions { Timeline = Timeline });

    /// <summary>
    /// Flatten a timeline tree and resolve every clip to absolute time.
    /// </summary>
    /// <param name="options">A `Timeline.flush` request.</param>
    /// <returns>The Timeline.flush helper result</returns>
    public Model.TimelineTree Flush(TimelineFlushOptions options) => api.Flush(new Model.TimelineFlushRequest(options.Timeline)).Value;

    /// <summary>
    /// Add a child timeline group and return the updated timeline.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.group helper result</returns>
    public Model.TimelineTree Group(Model.TimelineTree Timeline) =>
        this.Group(new TimelineGroupOptions { Timeline = Timeline });

    /// <summary>
    /// Add a child timeline group and return the updated timeline.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="Child">The `child` value.</param>
    /// <returns>The Timeline.group helper result</returns>
    public Model.TimelineTree Group(Model.TimelineTree Timeline, Model.TimelineTree Child) =>
        this.Group(new TimelineGroupOptions { Timeline = Timeline, Child = Child });

    /// <summary>
    /// Add a child timeline group and return the updated timeline.
    /// </summary>
    /// <param name="options">A `Timeline.group` request.</param>
    /// <returns>The Timeline.group helper result</returns>
    public Model.TimelineTree Group(TimelineGroupOptions options) => api.Group(new Model.TimelineGroupRequest(options.Child, options.Timeline)).Value;

    /// <summary>
    /// Overlay another timeline's clips and children onto a timeline.
    /// </summary>
    /// <param name="Other">The other timeline.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.merge helper result</returns>
    public Model.TimelineTree Merge(Model.TimelineTree Other, Model.TimelineTree Timeline) =>
        this.Merge(new TimelineMergeOptions { Other = Other, Timeline = Timeline });

    /// <summary>
    /// Overlay another timeline's clips and children onto a timeline.
    /// </summary>
    /// <param name="options">A `Timeline.merge` request.</param>
    /// <returns>The Timeline.merge helper result</returns>
    public Model.TimelineTree Merge(TimelineMergeOptions options) => api.Merge(new Model.TimelineMergeRequest(options.Other, options.Timeline)).Value;

    /// <summary>
    /// Create an empty timeline model.
    /// </summary>
    /// <returns>The Timeline.new helper result</returns>
    public Model.TimelineTree New() => api.CallNew(new { }).Value;

    /// <summary>
    /// Tile a timeline several times, optionally ping-ponging alternate copies.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.repeat helper result</returns>
    public Model.TimelineTree Repeat(Model.TimelineTree Timeline) =>
        this.Repeat(new TimelineRepeatOptions { Timeline = Timeline });

    /// <summary>
    /// Tile a timeline several times, optionally ping-ponging alternate copies.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="Count">The repeat count.</param>
    /// <returns>The Timeline.repeat helper result</returns>
    public Model.TimelineTree Repeat(Model.TimelineTree Timeline, int? Count) =>
        this.Repeat(new TimelineRepeatOptions { Timeline = Timeline, Count = Count });

    /// <summary>
    /// Tile a timeline several times, optionally ping-ponging alternate copies.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="Count">The repeat count.</param>
    /// <param name="PingPong">Whether alternating copies ping-pong.</param>
    /// <returns>The Timeline.repeat helper result</returns>
    public Model.TimelineTree Repeat(Model.TimelineTree Timeline, int? Count, bool? PingPong) =>
        this.Repeat(new TimelineRepeatOptions { Timeline = Timeline, Count = Count, PingPong = PingPong });

    /// <summary>
    /// Tile a timeline several times, optionally ping-ponging alternate copies.
    /// </summary>
    /// <param name="options">A `Timeline.repeat` request.</param>
    /// <returns>The Timeline.repeat helper result</returns>
    public Model.TimelineTree Repeat(TimelineRepeatOptions options) => api.Repeat(new Model.TimelineRepeatRequest(options.Count, options.PingPong, options.Timeline)).Value;

    /// <summary>
    /// Reverse a timeline in time about a start and end time.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.reverse helper result</returns>
    public Model.TimelineTree Reverse(Model.TimelineTree Timeline) =>
        this.Reverse(new TimelineReverseOptions { Timeline = Timeline });

    /// <summary>
    /// Reverse a timeline in time about a start and end time.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="End">The range end.</param>
    /// <returns>The Timeline.reverse helper result</returns>
    public Model.TimelineTree Reverse(Model.TimelineTree Timeline, double? End) =>
        this.Reverse(new TimelineReverseOptions { Timeline = Timeline, End = End });

    /// <summary>
    /// Reverse a timeline in time about a start and end time.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="End">The range end.</param>
    /// <param name="Start">The range start.</param>
    /// <returns>The Timeline.reverse helper result</returns>
    public Model.TimelineTree Reverse(Model.TimelineTree Timeline, double? End, double? Start) =>
        this.Reverse(new TimelineReverseOptions { Timeline = Timeline, End = End, Start = Start });

    /// <summary>
    /// Reverse a timeline in time about a start and end time.
    /// </summary>
    /// <param name="options">A `Timeline.reverse` request.</param>
    /// <returns>The Timeline.reverse helper result</returns>
    public Model.TimelineTree Reverse(TimelineReverseOptions options) => api.Reverse(new Model.TimelineReverseRequest(options.End, options.Start, options.Timeline)).Value;

    /// <summary>
    /// Scale a timeline in time about an anchor by a factor.
    /// </summary>
    /// <param name="Factor">The scaling factor.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.scale helper result</returns>
    public Model.TimelineTree Scale(double Factor, Model.TimelineTree Timeline) =>
        this.Scale(new TimelineScaleOptions { Factor = Factor, Timeline = Timeline });

    /// <summary>
    /// Scale a timeline in time about an anchor by a factor.
    /// </summary>
    /// <param name="Factor">The scaling factor.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="Anchor">The scaling anchor time.</param>
    /// <returns>The Timeline.scale helper result</returns>
    public Model.TimelineTree Scale(double Factor, Model.TimelineTree Timeline, double? Anchor) =>
        this.Scale(new TimelineScaleOptions { Factor = Factor, Timeline = Timeline, Anchor = Anchor });

    /// <summary>
    /// Scale a timeline in time about an anchor by a factor.
    /// </summary>
    /// <param name="options">A `Timeline.scale` request.</param>
    /// <returns>The Timeline.scale helper result</returns>
    public Model.TimelineTree Scale(TimelineScaleOptions options) => api.Scale(new Model.TimelineScaleRequest(options.Anchor, options.Factor, options.Timeline)).Value;

    /// <summary>
    /// Shift a timeline and its children by a delta in milliseconds.
    /// </summary>
    /// <param name="Delta">The shift delta.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.shift helper result</returns>
    public Model.TimelineTree Shift(double Delta, Model.TimelineTree Timeline) =>
        this.Shift(new TimelineShiftOptions { Delta = Delta, Timeline = Timeline });

    /// <summary>
    /// Shift a timeline and its children by a delta in milliseconds.
    /// </summary>
    /// <param name="options">A `Timeline.shift` request.</param>
    /// <returns>The Timeline.shift helper result</returns>
    public Model.TimelineTree Shift(TimelineShiftOptions options) => api.Shift(new Model.TimelineShiftRequest(options.Delta, options.Timeline)).Value;

    /// <summary>
    /// Extract a sub-timeline over a time range and rebase it to zero.
    /// </summary>
    /// <param name="Start">The slice start.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.slice helper result</returns>
    public Model.TimelineTree Slice(double Start, Model.TimelineTree Timeline) =>
        this.Slice(new TimelineSliceOptions { Start = Start, Timeline = Timeline });

    /// <summary>
    /// Extract a sub-timeline over a time range and rebase it to zero.
    /// </summary>
    /// <param name="Start">The slice start.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="End">The slice end.</param>
    /// <returns>The Timeline.slice helper result</returns>
    public Model.TimelineTree Slice(double Start, Model.TimelineTree Timeline, double? End) =>
        this.Slice(new TimelineSliceOptions { Start = Start, Timeline = Timeline, End = End });

    /// <summary>
    /// Extract a sub-timeline over a time range and rebase it to zero.
    /// </summary>
    /// <param name="options">A `Timeline.slice` request.</param>
    /// <returns>The Timeline.slice helper result</returns>
    public Model.TimelineTree Slice(TimelineSliceOptions options) => api.Slice(new Model.TimelineSliceRequest(options.End, options.Start, options.Timeline)).Value;

    /// <summary>
    /// Offset each clip in a timeline by an index times a step.
    /// </summary>
    /// <param name="Step">The stagger step.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.stagger helper result</returns>
    public Model.TimelineTree Stagger(double Step, Model.TimelineTree Timeline) =>
        this.Stagger(new TimelineStaggerOptions { Step = Step, Timeline = Timeline });

    /// <summary>
    /// Offset each clip in a timeline by an index times a step.
    /// </summary>
    /// <param name="options">A `Timeline.stagger` request.</param>
    /// <returns>The Timeline.stagger helper result</returns>
    public Model.TimelineTree Stagger(TimelineStaggerOptions options) => api.Stagger(new Model.TimelineStaggerRequest(options.Step, options.Timeline)).Value;

    /// <summary>
    /// Return a timeline's occupied start and end time, or null when empty.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The Timeline.timeRange helper result</returns>
    public Model.TimeRangeResult TimeRange(Model.TimelineTree Timeline) =>
        this.TimeRange(new TimelineTimeRangeOptions { Timeline = Timeline });

    /// <summary>
    /// Return a timeline's occupied start and end time, or null when empty.
    /// </summary>
    /// <param name="options">A `Timeline.timeRange` request.</param>
    /// <returns>The Timeline.timeRange helper result</returns>
    public Model.TimeRangeResult TimeRange(TimelineTimeRangeOptions options) => api.TimeRange(new Model.TimelineTimeRangeRequest(options.Timeline)).Value;
}
