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
    /// <param name="timeline">The timeline tree.</param>
    /// <param name="channel">The channel to add as a clip.</param>
    /// <returns>The timeline with the clip added</returns>
    public static Model.TimelineTree Add(Model.TimelineTree timeline, Model.Channel2d channel) =>
        Add(new TimelineAddOptions { Timeline = timeline, Channel = channel });

    /// <summary>
    /// Add a keyframe channel clip to a timeline at a start time.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <param name="channel">The channel to add as a clip.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The timeline with the clip added</returns>
    public static Model.TimelineTree Add(Model.TimelineTree timeline, Model.Channel2d channel, TimelineAddOptions options)
    {
        options.Timeline = timeline;
        options.Channel = channel;
        return Add(options);
    }

    /// <summary>
    /// Add a keyframe channel clip to a timeline at a start time.
    /// </summary>
    /// <param name="options">Add a keyframe channel clip to a timeline at a start time.</param>
    /// <returns>The timeline with the clip added</returns>
    public static Model.TimelineTree Add(TimelineAddOptions options) => Api.Add(new Model.TimelineAddRequest(channel: options.Channel, start: options.Start, timeline: options.Timeline)).Value;

    /// <summary>
    /// Return every clip in a timeline tree in shared time coordinates.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <returns>Every timeline clip in shared time coordinates</returns>
    public static List<Model.TimelineClipItem> AllClips(Model.TimelineTree timeline) =>
        AllClips(new TimelineAllClipsOptions { Timeline = timeline });

    /// <summary>
    /// Return every clip in a timeline tree in shared time coordinates.
    /// </summary>
    /// <param name="options">Return every clip in a timeline tree in shared time coordinates.</param>
    /// <returns>Every timeline clip in shared time coordinates</returns>
    public static List<Model.TimelineClipItem> AllClips(TimelineAllClipsOptions options) => Api.AllClips(new Model.TimelineAllClipsRequest(timeline: options.Timeline)).Value;

    /// <summary>
    /// Dispatch a raw timeline helper by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The timeline tree, duration, time range, or clip list returned by the invoked timeline helper</returns>
    public static object Call(string name) =>
        Call(new HelperOptions { Name = name });

    /// <summary>
    /// Dispatch a raw timeline helper by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The timeline tree, duration, time range, or clip list returned by the invoked timeline helper</returns>
    public static object Call(string name, object input) =>
        Call(new HelperOptions { Name = name, Input = input });

    /// <summary>
    /// Dispatch a raw timeline helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The timeline tree, duration, time range, or clip list returned by the invoked timeline helper</returns>
    public static object Call(HelperOptions options) => Api.Call(new Model.HelperRequest(input: options.Input, name: options.Name)).Value;

    /// <summary>
    /// Return the number of direct child timelines.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <returns>The number of direct child timelines</returns>
    public static double ChildCount(Model.TimelineTree timeline) =>
        ChildCount(new TimelineChildCountOptions { Timeline = timeline });

    /// <summary>
    /// Return the number of direct child timelines.
    /// </summary>
    /// <param name="options">Return the number of direct child timelines.</param>
    /// <returns>The number of direct child timelines</returns>
    public static double ChildCount(TimelineChildCountOptions options) => Api.ChildCount(new Model.TimelineChildCountRequest(timeline: options.Timeline)).Value;

    /// <summary>
    /// Return the total number of clips across a timeline tree.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <returns>The total number of clips in the timeline tree</returns>
    public static double ClipCount(Model.TimelineTree timeline) =>
        ClipCount(new TimelineClipCountOptions { Timeline = timeline });

    /// <summary>
    /// Return the total number of clips across a timeline tree.
    /// </summary>
    /// <param name="options">Return the total number of clips across a timeline tree.</param>
    /// <returns>The total number of clips in the timeline tree</returns>
    public static double ClipCount(TimelineClipCountOptions options) => Api.ClipCount(new Model.TimelineClipCountRequest(timeline: options.Timeline)).Value;

    /// <summary>
    /// Return a timeline tree's latest clip end time.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <returns>The latest clip end time in milliseconds</returns>
    public static double Duration(Model.TimelineTree timeline) =>
        Duration(new TimelineDurationOptions { Timeline = timeline });

    /// <summary>
    /// Return a timeline tree's latest clip end time.
    /// </summary>
    /// <param name="options">Return a timeline tree's latest clip end time.</param>
    /// <returns>The latest clip end time in milliseconds</returns>
    public static double Duration(TimelineDurationOptions options) => Api.Duration(new Model.TimelineDurationRequest(timeline: options.Timeline)).Value;

    /// <summary>
    /// Flatten a timeline tree and resolve every clip to absolute time.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <returns>The flattened timeline tree with absolute clip times</returns>
    public static Model.TimelineTree Flush(Model.TimelineTree timeline) =>
        Flush(new TimelineFlushOptions { Timeline = timeline });

    /// <summary>
    /// Flatten a timeline tree and resolve every clip to absolute time.
    /// </summary>
    /// <param name="options">Flatten a timeline tree and resolve every clip to absolute time.</param>
    /// <returns>The flattened timeline tree with absolute clip times</returns>
    public static Model.TimelineTree Flush(TimelineFlushOptions options) => Api.Flush(new Model.TimelineFlushRequest(timeline: options.Timeline)).Value;

    /// <summary>
    /// Add a child timeline group and return the updated timeline.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <returns>The timeline with the child group added</returns>
    public static Model.TimelineTree Group(Model.TimelineTree timeline) =>
        Group(new TimelineGroupOptions { Timeline = timeline });

    /// <summary>
    /// Add a child timeline group and return the updated timeline.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The timeline with the child group added</returns>
    public static Model.TimelineTree Group(Model.TimelineTree timeline, TimelineGroupOptions options)
    {
        options.Timeline = timeline;
        return Group(options);
    }

    /// <summary>
    /// Add a child timeline group and return the updated timeline.
    /// </summary>
    /// <param name="options">Add a child timeline group and return the updated timeline.</param>
    /// <returns>The timeline with the child group added</returns>
    public static Model.TimelineTree Group(TimelineGroupOptions options) => Api.Group(new Model.TimelineGroupRequest(child: options.Child, timeline: options.Timeline)).Value;

    /// <summary>
    /// Overlay another timeline's clips and children onto a timeline.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <param name="other">The other timeline.</param>
    /// <returns>The timeline with the other tree overlaid</returns>
    public static Model.TimelineTree Merge(Model.TimelineTree timeline, Model.TimelineTree other) =>
        Merge(new TimelineMergeOptions { Timeline = timeline, Other = other });

    /// <summary>
    /// Overlay another timeline's clips and children onto a timeline.
    /// </summary>
    /// <param name="options">Overlay another timeline's clips and children onto a timeline.</param>
    /// <returns>The timeline with the other tree overlaid</returns>
    public static Model.TimelineTree Merge(TimelineMergeOptions options) => Api.Merge(new Model.TimelineMergeRequest(other: options.Other, timeline: options.Timeline)).Value;

    /// <summary>
    /// Create an empty timeline model.
    /// </summary>
    /// <returns>An empty timeline tree</returns>
    public static Model.TimelineTree New() => Api.CallNew(new { }).Value;

    /// <summary>
    /// Tile a timeline several times, optionally ping-ponging alternate copies.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <returns>The repeated timeline tree</returns>
    public static Model.TimelineTree Repeat(Model.TimelineTree timeline) =>
        Repeat(new TimelineRepeatOptions { Timeline = timeline });

    /// <summary>
    /// Tile a timeline several times, optionally ping-ponging alternate copies.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The repeated timeline tree</returns>
    public static Model.TimelineTree Repeat(Model.TimelineTree timeline, TimelineRepeatOptions options)
    {
        options.Timeline = timeline;
        return Repeat(options);
    }

    /// <summary>
    /// Tile a timeline several times, optionally ping-ponging alternate copies.
    /// </summary>
    /// <param name="options">Tile a timeline several times, optionally ping-ponging alternate copies.</param>
    /// <returns>The repeated timeline tree</returns>
    public static Model.TimelineTree Repeat(TimelineRepeatOptions options) => Api.Repeat(new Model.TimelineRepeatRequest(count: options.Count, pingPong: options.PingPong, timeline: options.Timeline)).Value;

    /// <summary>
    /// Reverse a timeline in time about a start and end time.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <returns>The time-reversed timeline tree</returns>
    public static Model.TimelineTree Reverse(Model.TimelineTree timeline) =>
        Reverse(new TimelineReverseOptions { Timeline = timeline });

    /// <summary>
    /// Reverse a timeline in time about a start and end time.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The time-reversed timeline tree</returns>
    public static Model.TimelineTree Reverse(Model.TimelineTree timeline, TimelineReverseOptions options)
    {
        options.Timeline = timeline;
        return Reverse(options);
    }

    /// <summary>
    /// Reverse a timeline in time about a start and end time.
    /// </summary>
    /// <param name="options">Reverse a timeline in time about a start and end time.</param>
    /// <returns>The time-reversed timeline tree</returns>
    public static Model.TimelineTree Reverse(TimelineReverseOptions options) => Api.Reverse(new Model.TimelineReverseRequest(end: options.End, start: options.Start, timeline: options.Timeline)).Value;

    /// <summary>
    /// Scale a timeline in time about an anchor by a factor.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <param name="factor">The scaling factor.</param>
    /// <returns>The time-scaled timeline tree</returns>
    public static Model.TimelineTree Scale(Model.TimelineTree timeline, double factor) =>
        Scale(new TimelineScaleOptions { Timeline = timeline, Factor = factor });

    /// <summary>
    /// Scale a timeline in time about an anchor by a factor.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <param name="factor">The scaling factor.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The time-scaled timeline tree</returns>
    public static Model.TimelineTree Scale(Model.TimelineTree timeline, double factor, TimelineScaleOptions options)
    {
        options.Timeline = timeline;
        options.Factor = factor;
        return Scale(options);
    }

    /// <summary>
    /// Scale a timeline in time about an anchor by a factor.
    /// </summary>
    /// <param name="options">Scale a timeline in time about an anchor by a factor.</param>
    /// <returns>The time-scaled timeline tree</returns>
    public static Model.TimelineTree Scale(TimelineScaleOptions options) => Api.Scale(new Model.TimelineScaleRequest(anchor: options.Anchor, factor: options.Factor, timeline: options.Timeline)).Value;

    /// <summary>
    /// Shift a timeline and its children by a delta in milliseconds.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <param name="delta">The shift delta.</param>
    /// <returns>The shifted timeline tree</returns>
    public static Model.TimelineTree Shift(Model.TimelineTree timeline, double delta) =>
        Shift(new TimelineShiftOptions { Timeline = timeline, Delta = delta });

    /// <summary>
    /// Shift a timeline and its children by a delta in milliseconds.
    /// </summary>
    /// <param name="options">Shift a timeline and its children by a delta in milliseconds.</param>
    /// <returns>The shifted timeline tree</returns>
    public static Model.TimelineTree Shift(TimelineShiftOptions options) => Api.Shift(new Model.TimelineShiftRequest(delta: options.Delta, timeline: options.Timeline)).Value;

    /// <summary>
    /// Extract a sub-timeline over a time range and rebase it to zero.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <param name="start">The slice start.</param>
    /// <returns>The sliced sub-timeline rebased to zero</returns>
    public static Model.TimelineTree Slice(Model.TimelineTree timeline, double start) =>
        Slice(new TimelineSliceOptions { Timeline = timeline, Start = start });

    /// <summary>
    /// Extract a sub-timeline over a time range and rebase it to zero.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <param name="start">The slice start.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The sliced sub-timeline rebased to zero</returns>
    public static Model.TimelineTree Slice(Model.TimelineTree timeline, double start, TimelineSliceOptions options)
    {
        options.Timeline = timeline;
        options.Start = start;
        return Slice(options);
    }

    /// <summary>
    /// Extract a sub-timeline over a time range and rebase it to zero.
    /// </summary>
    /// <param name="options">Extract a sub-timeline over a time range and rebase it to zero.</param>
    /// <returns>The sliced sub-timeline rebased to zero</returns>
    public static Model.TimelineTree Slice(TimelineSliceOptions options) => Api.Slice(new Model.TimelineSliceRequest(end: options.End, start: options.Start, timeline: options.Timeline)).Value;

    /// <summary>
    /// Offset each clip in a timeline by an index times a step.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <param name="step">The stagger step.</param>
    /// <returns>The staggered timeline tree</returns>
    public static Model.TimelineTree Stagger(Model.TimelineTree timeline, double step) =>
        Stagger(new TimelineStaggerOptions { Timeline = timeline, Step = step });

    /// <summary>
    /// Offset each clip in a timeline by an index times a step.
    /// </summary>
    /// <param name="options">Offset each clip in a timeline by an index times a step.</param>
    /// <returns>The staggered timeline tree</returns>
    public static Model.TimelineTree Stagger(TimelineStaggerOptions options) => Api.Stagger(new Model.TimelineStaggerRequest(step: options.Step, timeline: options.Timeline)).Value;

    /// <summary>
    /// Return a timeline's occupied start and end time, or null when empty.
    /// </summary>
    /// <param name="timeline">The timeline tree.</param>
    /// <returns>The occupied start and end time, or `null` when empty</returns>
    public static Model.TimeRangeResult TimeRange(Model.TimelineTree timeline) =>
        TimeRange(new TimelineTimeRangeOptions { Timeline = timeline });

    /// <summary>
    /// Return a timeline's occupied start and end time, or null when empty.
    /// </summary>
    /// <param name="options">Return a timeline's occupied start and end time, or null when empty.</param>
    /// <returns>The occupied start and end time, or `null` when empty</returns>
    public static Model.TimeRangeResult TimeRange(TimelineTimeRangeOptions options) => Api.TimeRange(new Model.TimelineTimeRangeRequest(timeline: options.Timeline)).Value;
}
