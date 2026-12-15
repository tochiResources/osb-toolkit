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
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.add helper result</returns>
    public object Add(TimelineOptions options) => api.Add(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// Return every clip in a timeline tree in shared time coordinates.
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.allClips helper result</returns>
    public object AllClips(TimelineOptions options) => api.AllClips(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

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
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.childCount helper result</returns>
    public object ChildCount(TimelineOptions options) => api.ChildCount(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// Return the total number of clips across a timeline tree.
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.clipCount helper result</returns>
    public object ClipCount(TimelineOptions options) => api.ClipCount(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// Return a timeline tree's latest clip end time.
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.duration helper result</returns>
    public object Duration(TimelineOptions options) => api.Duration(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// Flatten a timeline tree and resolve every clip to absolute time.
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.flush helper result</returns>
    public object Flush(TimelineOptions options) => api.Flush(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// Add a child timeline group and return the updated timeline.
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.group helper result</returns>
    public object Group(TimelineOptions options) => api.Group(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// Overlay another timeline's clips and children onto a timeline.
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.merge helper result</returns>
    public object Merge(TimelineOptions options) => api.Merge(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// Create an empty timeline model.
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.new helper result</returns>
    public object New(TimelineOptions options) => api.CallNew(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// Tile a timeline several times, optionally ping-ponging alternate copies.
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.repeat helper result</returns>
    public object Repeat(TimelineOptions options) => api.Repeat(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// Reverse a timeline in time about a start and end time.
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.reverse helper result</returns>
    public object Reverse(TimelineOptions options) => api.Reverse(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// Scale a timeline in time about an anchor by a factor.
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.scale helper result</returns>
    public object Scale(TimelineOptions options) => api.Scale(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// Shift a timeline and its children by a delta in milliseconds.
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.shift helper result</returns>
    public object Shift(TimelineOptions options) => api.Shift(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// Extract a sub-timeline over a time range and rebase it to zero.
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.slice helper result</returns>
    public object Slice(TimelineOptions options) => api.Slice(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// Offset each clip in a timeline by an index times a step.
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.stagger helper result</returns>
    public object Stagger(TimelineOptions options) => api.Stagger(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// Return a timeline's occupied start and end time, or null when empty.
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.timeRange helper result</returns>
    public object TimeRange(TimelineOptions options) => api.TimeRange(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;
}
