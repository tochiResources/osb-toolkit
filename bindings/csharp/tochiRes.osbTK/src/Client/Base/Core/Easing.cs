#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract OsbClient `Easing` base client.
/// </summary>
public abstract class Easing : IDisposable
{
    private readonly EasingAPI api;

    /// <summary>
    /// Creates a new abstract `Easing` base client.
    /// </summary>
    protected Easing(EasingAPI api)
    {
        this.api = api;
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; private set; }

    /// <summary>
    /// Whether <see cref="Dispose"/> has released this client's native bridge.
    /// </summary>
    public bool IsDisposed { get; private set; }

    /// <summary>
    /// Registers the bridge session owned by this client.
    /// </summary>
    protected void InitializeClient(Configuration configuration, IDisposable lifetime)
    {
        ClientConfiguration = configuration;
        _clientLifetime = lifetime;
    }

    /// <summary>
    /// Releases the client's native bridge.
    /// </summary>
    public void Dispose()
    {
        if (IsDisposed)
        {
            return;
        }
        IsDisposed = true;
        _clientLifetime?.Dispose();
        _clientLifetime = null!;
        GC.SuppressFinalize(this);
    }

    /// <summary>
    /// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
    /// </summary>
    /// <param name="T">The normalized time.</param>
    /// <param name="X1">The cubic-bezier x1 control point.</param>
    /// <param name="X2">The cubic-bezier x2 control point.</param>
    /// <param name="Y1">The cubic-bezier y1 control point.</param>
    /// <param name="Y2">The cubic-bezier y2 control point.</param>
    /// <returns>The amplified cubic-bezier easing value at `t`</returns>
    public double AmplifyBezier(double T, double X1, double X2, double Y1, double Y2) =>
        this.AmplifyBezier(new EasingAmplifyBezierOptions { T = T, X1 = X1, X2 = X2, Y1 = Y1, Y2 = Y2 });

    /// <summary>
    /// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
    /// </summary>
    /// <param name="T">The normalized time.</param>
    /// <param name="X1">The cubic-bezier x1 control point.</param>
    /// <param name="X2">The cubic-bezier x2 control point.</param>
    /// <param name="Y1">The cubic-bezier y1 control point.</param>
    /// <param name="Y2">The cubic-bezier y2 control point.</param>
    /// <param name="Amount">The amplification amount (default `2`).</param>
    /// <returns>The amplified cubic-bezier easing value at `t`</returns>
    public double AmplifyBezier(double T, double X1, double X2, double Y1, double Y2, double? Amount) =>
        this.AmplifyBezier(new EasingAmplifyBezierOptions { T = T, X1 = X1, X2 = X2, Y1 = Y1, Y2 = Y2, Amount = Amount });

    /// <summary>
    /// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
    /// </summary>
    /// <param name="options">Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.</param>
    /// <returns>The amplified cubic-bezier easing value at `t`</returns>
    public double AmplifyBezier(EasingAmplifyBezierOptions options) => api.AmplifyBezier(new Model.EasingAmplifyBezierRequest(options.Amount, options.T, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
    /// </summary>
    /// <param name="Amount">The amplification amount.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The amplified easing value</returns>
    public double AmplifyEasing(double Amount, Model.Easing Easing, double T) =>
        this.AmplifyEasing(new EasingAmplifyEasingOptions { Amount = Amount, Easing = Easing, T = T });

    /// <summary>
    /// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
    /// </summary>
    /// <param name="options">Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.</param>
    /// <returns>The amplified easing value</returns>
    public double AmplifyEasing(EasingAmplifyEasingOptions options) => api.AmplifyEasing(new Model.EasingAmplifyEasingRequest(options.Amount, options.Easing, options.T)).Value;

    /// <summary>
    /// Evaluate a cubic-bezier easing curve at normalized time t.
    /// </summary>
    /// <param name="T">The normalized time.</param>
    /// <param name="X1">The cubic-bezier x1 control point.</param>
    /// <param name="X2">The cubic-bezier x2 control point.</param>
    /// <param name="Y1">The cubic-bezier y1 control point.</param>
    /// <param name="Y2">The cubic-bezier y2 control point.</param>
    /// <returns>The cubic-bezier easing value at `t`</returns>
    public double BezierValue(double T, double X1, double X2, double Y1, double Y2) =>
        this.BezierValue(new EasingBezierValueOptions { T = T, X1 = X1, X2 = X2, Y1 = Y1, Y2 = Y2 });

    /// <summary>
    /// Evaluate a cubic-bezier easing curve at normalized time t.
    /// </summary>
    /// <param name="options">Evaluate a cubic-bezier easing curve at normalized time t.</param>
    /// <returns>The cubic-bezier easing value at `t`</returns>
    public double BezierValue(EasingBezierValueOptions options) => api.BezierValue(new Model.EasingBezierValueRequest(options.T, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Blend the outputs of two easing functions by an amount in 0..1.
    /// </summary>
    /// <param name="A">The first easing.</param>
    /// <param name="B">The second easing.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The blended easing value</returns>
    public double BlendEasing(Model.Easing A, Model.Easing B, double T) =>
        this.BlendEasing(new EasingBlendEasingOptions { A = A, B = B, T = T });

    /// <summary>
    /// Blend the outputs of two easing functions by an amount in 0..1.
    /// </summary>
    /// <param name="A">The first easing.</param>
    /// <param name="B">The second easing.</param>
    /// <param name="T">The normalized time.</param>
    /// <param name="Amount">The blend amount (default `0.5`).</param>
    /// <returns>The blended easing value</returns>
    public double BlendEasing(Model.Easing A, Model.Easing B, double T, double? Amount) =>
        this.BlendEasing(new EasingBlendEasingOptions { A = A, B = B, T = T, Amount = Amount });

    /// <summary>
    /// Blend the outputs of two easing functions by an amount in 0..1.
    /// </summary>
    /// <param name="options">Blend the outputs of two easing functions by an amount in 0..1.</param>
    /// <returns>The blended easing value</returns>
    public double BlendEasing(EasingBlendEasingOptions options) => api.BlendEasing(new Model.EasingBlendEasingRequest(options.A, options.Amount, options.B, options.T)).Value;

    /// <summary>
    /// Dispatch a raw easing helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The scalar easing value or sample list returned by the invoked easing helper</returns>
    public object Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a raw easing helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The scalar easing value or sample list returned by the invoked easing helper</returns>
    public object Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a raw easing helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The scalar easing value or sample list returned by the invoked easing helper</returns>
    public object Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Compose two easing functions as outer(inner(t)).
    /// </summary>
    /// <param name="Inner">The inner easing.</param>
    /// <param name="Outer">The outer easing.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The composed easing value</returns>
    public double ComposeEasing(Model.Easing Inner, Model.Easing Outer, double T) =>
        this.ComposeEasing(new EasingComposeEasingOptions { Inner = Inner, Outer = Outer, T = T });

    /// <summary>
    /// Compose two easing functions as outer(inner(t)).
    /// </summary>
    /// <param name="options">Compose two easing functions as outer(inner(t)).</param>
    /// <returns>The composed easing value</returns>
    public double ComposeEasing(EasingComposeEasingOptions options) => api.ComposeEasing(new Model.EasingComposeEasingRequest(options.Inner, options.Outer, options.T)).Value;

    /// <summary>
    /// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The mirrored easing value</returns>
    public double MirrorEasing(Model.Easing Easing, double T) =>
        this.MirrorEasing(new EasingMirrorEasingOptions { Easing = Easing, T = T });

    /// <summary>
    /// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
    /// </summary>
    /// <param name="options">Mirror an easing about t = 0.5 while keeping the endpoints fixed.</param>
    /// <returns>The mirrored easing value</returns>
    public double MirrorEasing(EasingMirrorEasingOptions options) => api.MirrorEasing(new Model.EasingMirrorEasingRequest(options.Easing, options.T)).Value;

    /// <summary>
    /// Run an easing forward over the first half and backward over the second.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The ping-ponged easing value</returns>
    public double PingPongEasing(Model.Easing Easing, double T) =>
        this.PingPongEasing(new EasingPingPongEasingOptions { Easing = Easing, T = T });

    /// <summary>
    /// Run an easing forward over the first half and backward over the second.
    /// </summary>
    /// <param name="options">Run an easing forward over the first half and backward over the second.</param>
    /// <returns>The ping-ponged easing value</returns>
    public double PingPongEasing(EasingPingPongEasingOptions options) => api.PingPongEasing(new Model.EasingPingPongEasingRequest(options.Easing, options.T)).Value;

    /// <summary>
    /// Evaluate a piecewise easing remap defined by segments.
    /// </summary>
    /// <param name="Segments">The piecewise remap segments.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The remapped easing value</returns>
    public double RemapEasing(List<Model.EasingSegmentInput> Segments, double T) =>
        this.RemapEasing(new EasingRemapEasingOptions { Segments = Segments, T = T });

    /// <summary>
    /// Evaluate a piecewise easing remap defined by segments.
    /// </summary>
    /// <param name="options">Evaluate a piecewise easing remap defined by segments.</param>
    /// <returns>The remapped easing value</returns>
    public double RemapEasing(EasingRemapEasingOptions options) => api.RemapEasing(new Model.EasingRemapEasingRequest(options.Segments, options.T)).Value;

    /// <summary>
    /// Tile an easing function a number of times across normalized time.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The repeated easing value</returns>
    public double RepeatEasing(Model.Easing Easing, double T) =>
        this.RepeatEasing(new EasingRepeatEasingOptions { Easing = Easing, T = T });

    /// <summary>
    /// Tile an easing function a number of times across normalized time.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time.</param>
    /// <param name="Count">The repeat count (default `2`).</param>
    /// <returns>The repeated easing value</returns>
    public double RepeatEasing(Model.Easing Easing, double T, int? Count) =>
        this.RepeatEasing(new EasingRepeatEasingOptions { Easing = Easing, T = T, Count = Count });

    /// <summary>
    /// Tile an easing function a number of times across normalized time.
    /// </summary>
    /// <param name="options">Tile an easing function a number of times across normalized time.</param>
    /// <returns>The repeated easing value</returns>
    public double RepeatEasing(EasingRepeatEasingOptions options) => api.RepeatEasing(new Model.EasingRepeatEasingRequest(options.Count, options.Easing, options.T)).Value;

    /// <summary>
    /// Time-reverse an easing function while keeping the endpoints fixed.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The time-reversed easing value</returns>
    public double ReverseEasing(Model.Easing Easing, double T) =>
        this.ReverseEasing(new EasingReverseEasingOptions { Easing = Easing, T = T });

    /// <summary>
    /// Time-reverse an easing function while keeping the endpoints fixed.
    /// </summary>
    /// <param name="options">Time-reverse an easing function while keeping the endpoints fixed.</param>
    /// <returns>The time-reversed easing value</returns>
    public double ReverseEasing(EasingReverseEasingOptions options) => api.ReverseEasing(new Model.EasingReverseEasingRequest(options.Easing, options.T)).Value;

    /// <summary>
    /// Sample a cubic-bezier easing curve into a list of values.
    /// </summary>
    /// <param name="X1">The cubic-bezier x1 control point.</param>
    /// <param name="X2">The cubic-bezier x2 control point.</param>
    /// <param name="Y1">The cubic-bezier y1 control point.</param>
    /// <param name="Y2">The cubic-bezier y2 control point.</param>
    /// <returns>The evenly spaced cubic-bezier samples</returns>
    public List<double> SampleBezier(double X1, double X2, double Y1, double Y2) =>
        this.SampleBezier(new EasingSampleBezierOptions { X1 = X1, X2 = X2, Y1 = Y1, Y2 = Y2 });

    /// <summary>
    /// Sample a cubic-bezier easing curve into a list of values.
    /// </summary>
    /// <param name="X1">The cubic-bezier x1 control point.</param>
    /// <param name="X2">The cubic-bezier x2 control point.</param>
    /// <param name="Y1">The cubic-bezier y1 control point.</param>
    /// <param name="Y2">The cubic-bezier y2 control point.</param>
    /// <param name="Count">The sample count (default `8`).</param>
    /// <returns>The evenly spaced cubic-bezier samples</returns>
    public List<double> SampleBezier(double X1, double X2, double Y1, double Y2, int? Count) =>
        this.SampleBezier(new EasingSampleBezierOptions { X1 = X1, X2 = X2, Y1 = Y1, Y2 = Y2, Count = Count });

    /// <summary>
    /// Sample a cubic-bezier easing curve into a list of values.
    /// </summary>
    /// <param name="options">Sample a cubic-bezier easing curve into a list of values.</param>
    /// <returns>The evenly spaced cubic-bezier samples</returns>
    public List<double> SampleBezier(EasingSampleBezierOptions options) => api.SampleBezier(new Model.EasingSampleBezierRequest(options.Count, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Sample a named easing function into a list of evenly spaced values.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <returns>The evenly spaced easing samples</returns>
    public List<double> SampleEasing(Model.Easing Easing) =>
        this.SampleEasing(new EasingSampleEasingOptions { Easing = Easing });

    /// <summary>
    /// Sample a named easing function into a list of evenly spaced values.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Count">The sample count (default `8`).</param>
    /// <returns>The evenly spaced easing samples</returns>
    public List<double> SampleEasing(Model.Easing Easing, int? Count) =>
        this.SampleEasing(new EasingSampleEasingOptions { Easing = Easing, Count = Count });

    /// <summary>
    /// Sample a named easing function into a list of evenly spaced values.
    /// </summary>
    /// <param name="options">Sample a named easing function into a list of evenly spaced values.</param>
    /// <returns>The evenly spaced easing samples</returns>
    public List<double> SampleEasing(EasingSampleEasingOptions options) => api.SampleEasing(new Model.EasingSampleEasingRequest(options.Count, options.Easing)).Value;

    /// <summary>
    /// Return the stagger offset for an element index and step.
    /// </summary>
    /// <param name="Index">The stagger index.</param>
    /// <param name="Step">The stagger step.</param>
    /// <returns>The stagger offset in milliseconds</returns>
    public double StaggerEasing(int Index, double Step) =>
        this.StaggerEasing(new EasingStaggerEasingOptions { Index = Index, Step = Step });

    /// <summary>
    /// Return the stagger offset for an element index and step.
    /// </summary>
    /// <param name="options">Return the stagger offset for an element index and step.</param>
    /// <returns>The stagger offset in milliseconds</returns>
    public double StaggerEasing(EasingStaggerEasingOptions options) => api.StaggerEasing(new Model.EasingStaggerEasingRequest(options.Index, options.Step)).Value;

    /// <summary>
    /// Evaluate an easing over a subrange by remapping normalized time before applying it.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="From">The remap range start.</param>
    /// <param name="T">The normalized time.</param>
    /// <param name="To">The remap range end.</param>
    /// <returns>The eased value over the remapped subrange</returns>
    public double StretchEasing(Model.Easing Easing, double From, double T, double To) =>
        this.StretchEasing(new EasingStretchEasingOptions { Easing = Easing, From = From, T = T, To = To });

    /// <summary>
    /// Evaluate an easing over a subrange by remapping normalized time before applying it.
    /// </summary>
    /// <param name="options">Evaluate an easing over a subrange by remapping normalized time before applying it.</param>
    /// <returns>The eased value over the remapped subrange</returns>
    public double StretchEasing(EasingStretchEasingOptions options) => api.StretchEasing(new Model.EasingStretchEasingRequest(options.Easing, options.From, options.T, options.To)).Value;
}
