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
    /// The Easing.amplifyBezier helper result
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.amplifyBezier helper result</returns>
    public object AmplifyBezier(EasingHelperOptions options) => api.AmplifyBezier(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// The Easing.amplifyEasing helper result
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.amplifyEasing helper result</returns>
    public object AmplifyEasing(EasingHelperOptions options) => api.AmplifyEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// The Easing.bezierValue helper result
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.bezierValue helper result</returns>
    public object BezierValue(EasingHelperOptions options) => api.BezierValue(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// The Easing.blendEasing helper result
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.blendEasing helper result</returns>
    public object BlendEasing(EasingHelperOptions options) => api.BlendEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// The easing helper result
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The easing helper result</returns>
    public object Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// The easing helper result
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The easing helper result</returns>
    public object Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// The easing helper result
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The easing helper result</returns>
    public object Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// The Easing.composeEasing helper result
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.composeEasing helper result</returns>
    public object ComposeEasing(EasingHelperOptions options) => api.ComposeEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// The Easing.mirrorEasing helper result
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.mirrorEasing helper result</returns>
    public object MirrorEasing(EasingHelperOptions options) => api.MirrorEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// The Easing.pingPongEasing helper result
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.pingPongEasing helper result</returns>
    public object PingPongEasing(EasingHelperOptions options) => api.PingPongEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// The Easing.remapEasing helper result
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.remapEasing helper result</returns>
    public object RemapEasing(EasingHelperOptions options) => api.RemapEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// The Easing.repeatEasing helper result
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.repeatEasing helper result</returns>
    public object RepeatEasing(EasingHelperOptions options) => api.RepeatEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// The Easing.reverseEasing helper result
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.reverseEasing helper result</returns>
    public object ReverseEasing(EasingHelperOptions options) => api.ReverseEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// The Easing.sampleBezier helper result
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.sampleBezier helper result</returns>
    public object SampleBezier(EasingHelperOptions options) => api.SampleBezier(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// The Easing.sampleEasing helper result
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.sampleEasing helper result</returns>
    public object SampleEasing(EasingHelperOptions options) => api.SampleEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// The Easing.staggerEasing helper result
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.staggerEasing helper result</returns>
    public object StaggerEasing(EasingHelperOptions options) => api.StaggerEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// The Easing.stretchEasing helper result
    /// </summary>
    /// <param name="options">An easing helper's typed input.</param>
    /// <returns>The Easing.stretchEasing helper result</returns>
    public object StretchEasing(EasingHelperOptions options) => api.StretchEasing(new Model.EasingHelperRequest(options.A, options.Amount, options.B, options.Count, options.Easing, options.From, options.Index, options.Inner, options.Outer, options.Segments, options.Step, options.T, options.To, options.X1, options.X2, options.Y1, options.Y2)).Value;
}
