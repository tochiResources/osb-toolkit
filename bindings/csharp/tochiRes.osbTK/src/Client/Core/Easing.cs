#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Easing` client.
/// </summary>
public sealed class Easing
{
    private readonly EasingAPI api;

    /// <summary>
    /// Creates a new `Easing` client.
    /// </summary>
    public Easing(EasingAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Easing` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Easing;

    /// <summary>
    /// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.amplifyBezier helper result</returns>
    public object AmplifyBezier(EasingHelperOptions options) => api.AmplifyBezier(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.amplifyEasing helper result</returns>
    public object AmplifyEasing(EasingHelperOptions options) => api.AmplifyEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Evaluate a cubic-bezier easing curve at normalized time t.
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.bezierValue helper result</returns>
    public object BezierValue(EasingHelperOptions options) => api.BezierValue(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Blend the outputs of two easing functions by an amount in 0..1.
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.blendEasing helper result</returns>
    public object BlendEasing(EasingHelperOptions options) => api.BlendEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Dispatch a raw easing helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The easing helper result</returns>
    public object Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a raw easing helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The easing helper result</returns>
    public object Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a raw easing helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The easing helper result</returns>
    public object Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Compose two easing functions as outer(inner(t)).
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.composeEasing helper result</returns>
    public object ComposeEasing(EasingHelperOptions options) => api.ComposeEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.mirrorEasing helper result</returns>
    public object MirrorEasing(EasingHelperOptions options) => api.MirrorEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Run an easing forward over the first half and backward over the second.
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.pingPongEasing helper result</returns>
    public object PingPongEasing(EasingHelperOptions options) => api.PingPongEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Evaluate a piecewise easing remap defined by segments.
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.remapEasing helper result</returns>
    public object RemapEasing(EasingHelperOptions options) => api.RemapEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Tile an easing function a number of times across normalized time.
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.repeatEasing helper result</returns>
    public object RepeatEasing(EasingHelperOptions options) => api.RepeatEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Time-reverse an easing function while keeping the endpoints fixed.
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.reverseEasing helper result</returns>
    public object ReverseEasing(EasingHelperOptions options) => api.ReverseEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Sample a cubic-bezier easing curve into a list of values.
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.sampleBezier helper result</returns>
    public object SampleBezier(EasingHelperOptions options) => api.SampleBezier(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Sample a named easing function into a list of evenly spaced values.
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.sampleEasing helper result</returns>
    public object SampleEasing(EasingHelperOptions options) => api.SampleEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Return the stagger offset for an element index and step.
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.staggerEasing helper result</returns>
    public object StaggerEasing(EasingHelperOptions options) => api.StaggerEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Evaluate an easing over a subrange by remapping normalized time before applying it.
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.stretchEasing helper result</returns>
    public object StretchEasing(EasingHelperOptions options) => api.StretchEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;
}
