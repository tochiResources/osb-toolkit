#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Timeline` base client.
/// </summary>
public abstract class Timeline
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Timeline` API client bound to the stateless native bridge.</summary>
    protected static TimelineAPI Api =>
        new TimelineAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Add a keyframe channel clip to a timeline at a start time.
    /// </summary>
    /// <param name="Channel">The channel to add as a clip.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The timeline with the clip added</returns>
    public static Model.TimelineTree Add(Model.Channel2d Channel, Model.TimelineTree Timeline) =>
        Add(new TimelineAddOptions { Channel = Channel, Timeline = Timeline });

    /// <summary>
    /// Add a keyframe channel clip to a timeline at a start time.
    /// </summary>
    /// <param name="Channel">The channel to add as a clip.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="Start">The clip start time.</param>
    /// <returns>The timeline with the clip added</returns>
    public static Model.TimelineTree Add(Model.Channel2d Channel, Model.TimelineTree Timeline, double? Start) =>
        Add(new TimelineAddOptions { Channel = Channel, Timeline = Timeline, Start = Start });

    /// <summary>
    /// Add a keyframe channel clip to a timeline at a start time.
    /// </summary>
    /// <param name="options">Add a keyframe channel clip to a timeline at a start time.</param>
    /// <returns>The timeline with the clip added</returns>
    public static Model.TimelineTree Add(TimelineAddOptions options) => Api.Add(new Model.TimelineAddRequest(options.Channel, options.Start, options.Timeline)).Value;

    /// <summary>
    /// Return every clip in a timeline tree in shared time coordinates.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>Every timeline clip in shared time coordinates</returns>
    public static List<Model.TimelineClipItem> AllClips(Model.TimelineTree Timeline) =>
        AllClips(new TimelineAllClipsOptions { Timeline = Timeline });

    /// <summary>
    /// Return every clip in a timeline tree in shared time coordinates.
    /// </summary>
    /// <param name="options">Return every clip in a timeline tree in shared time coordinates.</param>
    /// <returns>Every timeline clip in shared time coordinates</returns>
    public static List<Model.TimelineClipItem> AllClips(TimelineAllClipsOptions options) => Api.AllClips(new Model.TimelineAllClipsRequest(options.Timeline)).Value;

    /// <summary>
    /// Dispatch a raw timeline helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The timeline tree, duration, time range, or clip list returned by the invoked timeline helper</returns>
    public static object Call(string Name) =>
        Call(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a raw timeline helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The timeline tree, duration, time range, or clip list returned by the invoked timeline helper</returns>
    public static object Call(string Name, object Input) =>
        Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a raw timeline helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The timeline tree, duration, time range, or clip list returned by the invoked timeline helper</returns>
    public static object Call(HelperOptions options) => Api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Return the number of direct child timelines.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The number of direct child timelines</returns>
    public static double ChildCount(Model.TimelineTree Timeline) =>
        ChildCount(new TimelineChildCountOptions { Timeline = Timeline });

    /// <summary>
    /// Return the number of direct child timelines.
    /// </summary>
    /// <param name="options">Return the number of direct child timelines.</param>
    /// <returns>The number of direct child timelines</returns>
    public static double ChildCount(TimelineChildCountOptions options) => Api.ChildCount(new Model.TimelineChildCountRequest(options.Timeline)).Value;

    /// <summary>
    /// Return the total number of clips across a timeline tree.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The total number of clips in the timeline tree</returns>
    public static double ClipCount(Model.TimelineTree Timeline) =>
        ClipCount(new TimelineClipCountOptions { Timeline = Timeline });

    /// <summary>
    /// Return the total number of clips across a timeline tree.
    /// </summary>
    /// <param name="options">Return the total number of clips across a timeline tree.</param>
    /// <returns>The total number of clips in the timeline tree</returns>
    public static double ClipCount(TimelineClipCountOptions options) => Api.ClipCount(new Model.TimelineClipCountRequest(options.Timeline)).Value;

    /// <summary>
    /// Return a timeline tree's latest clip end time.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The latest clip end time in milliseconds</returns>
    public static double Duration(Model.TimelineTree Timeline) =>
        Duration(new TimelineDurationOptions { Timeline = Timeline });

    /// <summary>
    /// Return a timeline tree's latest clip end time.
    /// </summary>
    /// <param name="options">Return a timeline tree's latest clip end time.</param>
    /// <returns>The latest clip end time in milliseconds</returns>
    public static double Duration(TimelineDurationOptions options) => Api.Duration(new Model.TimelineDurationRequest(options.Timeline)).Value;

    /// <summary>
    /// Flatten a timeline tree and resolve every clip to absolute time.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The flattened timeline tree with absolute clip times</returns>
    public static Model.TimelineTree Flush(Model.TimelineTree Timeline) =>
        Flush(new TimelineFlushOptions { Timeline = Timeline });

    /// <summary>
    /// Flatten a timeline tree and resolve every clip to absolute time.
    /// </summary>
    /// <param name="options">Flatten a timeline tree and resolve every clip to absolute time.</param>
    /// <returns>The flattened timeline tree with absolute clip times</returns>
    public static Model.TimelineTree Flush(TimelineFlushOptions options) => Api.Flush(new Model.TimelineFlushRequest(options.Timeline)).Value;

    /// <summary>
    /// Add a child timeline group and return the updated timeline.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The timeline with the child group added</returns>
    public static Model.TimelineTree Group(Model.TimelineTree Timeline) =>
        Group(new TimelineGroupOptions { Timeline = Timeline });

    /// <summary>
    /// Add a child timeline group and return the updated timeline.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="Child">The child timeline to group.</param>
    /// <returns>The timeline with the child group added</returns>
    public static Model.TimelineTree Group(Model.TimelineTree Timeline, Model.TimelineTree Child) =>
        Group(new TimelineGroupOptions { Timeline = Timeline, Child = Child });

    /// <summary>
    /// Add a child timeline group and return the updated timeline.
    /// </summary>
    /// <param name="options">Add a child timeline group and return the updated timeline.</param>
    /// <returns>The timeline with the child group added</returns>
    public static Model.TimelineTree Group(TimelineGroupOptions options) => Api.Group(new Model.TimelineGroupRequest(options.Child, options.Timeline)).Value;

    /// <summary>
    /// Overlay another timeline's clips and children onto a timeline.
    /// </summary>
    /// <param name="Other">The other timeline.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The timeline with the other tree overlaid</returns>
    public static Model.TimelineTree Merge(Model.TimelineTree Other, Model.TimelineTree Timeline) =>
        Merge(new TimelineMergeOptions { Other = Other, Timeline = Timeline });

    /// <summary>
    /// Overlay another timeline's clips and children onto a timeline.
    /// </summary>
    /// <param name="options">Overlay another timeline's clips and children onto a timeline.</param>
    /// <returns>The timeline with the other tree overlaid</returns>
    public static Model.TimelineTree Merge(TimelineMergeOptions options) => Api.Merge(new Model.TimelineMergeRequest(options.Other, options.Timeline)).Value;

    /// <summary>
    /// Create an empty timeline model.
    /// </summary>
    /// <returns>An empty timeline tree</returns>
    public static Model.TimelineTree New() => Api.CallNew(new { }).Value;

    /// <summary>
    /// Tile a timeline several times, optionally ping-ponging alternate copies.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The repeated timeline tree</returns>
    public static Model.TimelineTree Repeat(Model.TimelineTree Timeline) =>
        Repeat(new TimelineRepeatOptions { Timeline = Timeline });

    /// <summary>
    /// Tile a timeline several times, optionally ping-ponging alternate copies.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="Count">The repeat count.</param>
    /// <returns>The repeated timeline tree</returns>
    public static Model.TimelineTree Repeat(Model.TimelineTree Timeline, int? Count) =>
        Repeat(new TimelineRepeatOptions { Timeline = Timeline, Count = Count });

    /// <summary>
    /// Tile a timeline several times, optionally ping-ponging alternate copies.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="Count">The repeat count.</param>
    /// <param name="PingPong">Whether alternating copies ping-pong.</param>
    /// <returns>The repeated timeline tree</returns>
    public static Model.TimelineTree Repeat(Model.TimelineTree Timeline, int? Count, bool? PingPong) =>
        Repeat(new TimelineRepeatOptions { Timeline = Timeline, Count = Count, PingPong = PingPong });

    /// <summary>
    /// Tile a timeline several times, optionally ping-ponging alternate copies.
    /// </summary>
    /// <param name="options">Tile a timeline several times, optionally ping-ponging alternate copies.</param>
    /// <returns>The repeated timeline tree</returns>
    public static Model.TimelineTree Repeat(TimelineRepeatOptions options) => Api.Repeat(new Model.TimelineRepeatRequest(options.Count, options.PingPong, options.Timeline)).Value;

    /// <summary>
    /// Reverse a timeline in time about a start and end time.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The time-reversed timeline tree</returns>
    public static Model.TimelineTree Reverse(Model.TimelineTree Timeline) =>
        Reverse(new TimelineReverseOptions { Timeline = Timeline });

    /// <summary>
    /// Reverse a timeline in time about a start and end time.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="End">The range end.</param>
    /// <returns>The time-reversed timeline tree</returns>
    public static Model.TimelineTree Reverse(Model.TimelineTree Timeline, double? End) =>
        Reverse(new TimelineReverseOptions { Timeline = Timeline, End = End });

    /// <summary>
    /// Reverse a timeline in time about a start and end time.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="End">The range end.</param>
    /// <param name="Start">The range start.</param>
    /// <returns>The time-reversed timeline tree</returns>
    public static Model.TimelineTree Reverse(Model.TimelineTree Timeline, double? End, double? Start) =>
        Reverse(new TimelineReverseOptions { Timeline = Timeline, End = End, Start = Start });

    /// <summary>
    /// Reverse a timeline in time about a start and end time.
    /// </summary>
    /// <param name="options">Reverse a timeline in time about a start and end time.</param>
    /// <returns>The time-reversed timeline tree</returns>
    public static Model.TimelineTree Reverse(TimelineReverseOptions options) => Api.Reverse(new Model.TimelineReverseRequest(options.End, options.Start, options.Timeline)).Value;

    /// <summary>
    /// Scale a timeline in time about an anchor by a factor.
    /// </summary>
    /// <param name="Factor">The scaling factor.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The time-scaled timeline tree</returns>
    public static Model.TimelineTree Scale(double Factor, Model.TimelineTree Timeline) =>
        Scale(new TimelineScaleOptions { Factor = Factor, Timeline = Timeline });

    /// <summary>
    /// Scale a timeline in time about an anchor by a factor.
    /// </summary>
    /// <param name="Factor">The scaling factor.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="Anchor">The scaling anchor time.</param>
    /// <returns>The time-scaled timeline tree</returns>
    public static Model.TimelineTree Scale(double Factor, Model.TimelineTree Timeline, double? Anchor) =>
        Scale(new TimelineScaleOptions { Factor = Factor, Timeline = Timeline, Anchor = Anchor });

    /// <summary>
    /// Scale a timeline in time about an anchor by a factor.
    /// </summary>
    /// <param name="options">Scale a timeline in time about an anchor by a factor.</param>
    /// <returns>The time-scaled timeline tree</returns>
    public static Model.TimelineTree Scale(TimelineScaleOptions options) => Api.Scale(new Model.TimelineScaleRequest(options.Anchor, options.Factor, options.Timeline)).Value;

    /// <summary>
    /// Shift a timeline and its children by a delta in milliseconds.
    /// </summary>
    /// <param name="Delta">The shift delta.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The shifted timeline tree</returns>
    public static Model.TimelineTree Shift(double Delta, Model.TimelineTree Timeline) =>
        Shift(new TimelineShiftOptions { Delta = Delta, Timeline = Timeline });

    /// <summary>
    /// Shift a timeline and its children by a delta in milliseconds.
    /// </summary>
    /// <param name="options">Shift a timeline and its children by a delta in milliseconds.</param>
    /// <returns>The shifted timeline tree</returns>
    public static Model.TimelineTree Shift(TimelineShiftOptions options) => Api.Shift(new Model.TimelineShiftRequest(options.Delta, options.Timeline)).Value;

    /// <summary>
    /// Extract a sub-timeline over a time range and rebase it to zero.
    /// </summary>
    /// <param name="Start">The slice start.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The sliced sub-timeline rebased to zero</returns>
    public static Model.TimelineTree Slice(double Start, Model.TimelineTree Timeline) =>
        Slice(new TimelineSliceOptions { Start = Start, Timeline = Timeline });

    /// <summary>
    /// Extract a sub-timeline over a time range and rebase it to zero.
    /// </summary>
    /// <param name="Start">The slice start.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <param name="End">The slice end.</param>
    /// <returns>The sliced sub-timeline rebased to zero</returns>
    public static Model.TimelineTree Slice(double Start, Model.TimelineTree Timeline, double? End) =>
        Slice(new TimelineSliceOptions { Start = Start, Timeline = Timeline, End = End });

    /// <summary>
    /// Extract a sub-timeline over a time range and rebase it to zero.
    /// </summary>
    /// <param name="options">Extract a sub-timeline over a time range and rebase it to zero.</param>
    /// <returns>The sliced sub-timeline rebased to zero</returns>
    public static Model.TimelineTree Slice(TimelineSliceOptions options) => Api.Slice(new Model.TimelineSliceRequest(options.End, options.Start, options.Timeline)).Value;

    /// <summary>
    /// Offset each clip in a timeline by an index times a step.
    /// </summary>
    /// <param name="Step">The stagger step.</param>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The staggered timeline tree</returns>
    public static Model.TimelineTree Stagger(double Step, Model.TimelineTree Timeline) =>
        Stagger(new TimelineStaggerOptions { Step = Step, Timeline = Timeline });

    /// <summary>
    /// Offset each clip in a timeline by an index times a step.
    /// </summary>
    /// <param name="options">Offset each clip in a timeline by an index times a step.</param>
    /// <returns>The staggered timeline tree</returns>
    public static Model.TimelineTree Stagger(TimelineStaggerOptions options) => Api.Stagger(new Model.TimelineStaggerRequest(options.Step, options.Timeline)).Value;

    /// <summary>
    /// Return a timeline's occupied start and end time, or null when empty.
    /// </summary>
    /// <param name="Timeline">The timeline tree.</param>
    /// <returns>The occupied start and end time, or `null` when empty</returns>
    public static Model.TimeRangeResult TimeRange(Model.TimelineTree Timeline) =>
        TimeRange(new TimelineTimeRangeOptions { Timeline = Timeline });

    /// <summary>
    /// Return a timeline's occupied start and end time, or null when empty.
    /// </summary>
    /// <param name="options">Return a timeline's occupied start and end time, or null when empty.</param>
    /// <returns>The occupied start and end time, or `null` when empty</returns>
    public static Model.TimeRangeResult TimeRange(TimelineTimeRangeOptions options) => Api.TimeRange(new Model.TimelineTimeRangeRequest(options.Timeline)).Value;
}
