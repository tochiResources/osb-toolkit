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
    /// The Timeline.add helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.add helper result</returns>
    public object Add(TimelineOptions options) => api.Add(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The Timeline.allClips helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.allClips helper result</returns>
    public object AllClips(TimelineOptions options) => api.AllClips(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The timeline helper result
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The timeline helper result</returns>
    public object Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// The timeline helper result
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The timeline helper result</returns>
    public object Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// The timeline helper result
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The timeline helper result</returns>
    public object Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// The Timeline.childCount helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.childCount helper result</returns>
    public object ChildCount(TimelineOptions options) => api.ChildCount(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The Timeline.clipCount helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.clipCount helper result</returns>
    public object ClipCount(TimelineOptions options) => api.ClipCount(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The Timeline.duration helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.duration helper result</returns>
    public object Duration(TimelineOptions options) => api.Duration(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The Timeline.flush helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.flush helper result</returns>
    public object Flush(TimelineOptions options) => api.Flush(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The Timeline.group helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.group helper result</returns>
    public object Group(TimelineOptions options) => api.Group(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The Timeline.merge helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.merge helper result</returns>
    public object Merge(TimelineOptions options) => api.Merge(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The Timeline.new helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.new helper result</returns>
    public object New(TimelineOptions options) => api.CallNew(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The Timeline.repeat helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.repeat helper result</returns>
    public object Repeat(TimelineOptions options) => api.Repeat(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The Timeline.reverse helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.reverse helper result</returns>
    public object Reverse(TimelineOptions options) => api.Reverse(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The Timeline.scale helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.scale helper result</returns>
    public object Scale(TimelineOptions options) => api.Scale(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The Timeline.shift helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.shift helper result</returns>
    public object Shift(TimelineOptions options) => api.Shift(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The Timeline.slice helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.slice helper result</returns>
    public object Slice(TimelineOptions options) => api.Slice(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The Timeline.stagger helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.stagger helper result</returns>
    public object Stagger(TimelineOptions options) => api.Stagger(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;

    /// <summary>
    /// The Timeline.timeRange helper result
    /// </summary>
    /// <param name="options">A timeline helper's typed input.</param>
    /// <returns>The Timeline.timeRange helper result</returns>
    public object TimeRange(TimelineOptions options) => api.TimeRange(new Model.TimelineRequest(options.Anchor, options.Channel, options.Child, options.Count, options.Delta, options.End, options.Factor, options.Other, options.PingPong, options.Start, options.Step, options.Timeline)).Value;
}
