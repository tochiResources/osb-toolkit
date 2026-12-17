#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Easing` base client.
/// </summary>
public abstract class Easing
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Easing` API client bound to the stateless native bridge.</summary>
    protected static EasingAPI Api =>
        new EasingAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
    /// </summary>
    /// <param name="T">The normalized time.</param>
    /// <param name="X1">The cubic-bezier x1 control point.</param>
    /// <param name="X2">The cubic-bezier x2 control point.</param>
    /// <param name="Y1">The cubic-bezier y1 control point.</param>
    /// <param name="Y2">The cubic-bezier y2 control point.</param>
    /// <returns>The amplified cubic-bezier easing value at `t`</returns>
    public static double AmplifyBezier(double T, double X1, double X2, double Y1, double Y2) =>
        AmplifyBezier(new EasingAmplifyBezierOptions { T = T, X1 = X1, X2 = X2, Y1 = Y1, Y2 = Y2 });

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
    public static double AmplifyBezier(double T, double X1, double X2, double Y1, double Y2, double? Amount) =>
        AmplifyBezier(new EasingAmplifyBezierOptions { T = T, X1 = X1, X2 = X2, Y1 = Y1, Y2 = Y2, Amount = Amount });

    /// <summary>
    /// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
    /// </summary>
    /// <param name="options">Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.</param>
    /// <returns>The amplified cubic-bezier easing value at `t`</returns>
    public static double AmplifyBezier(EasingAmplifyBezierOptions options) => Api.AmplifyBezier(new Model.EasingAmplifyBezierRequest(options.Amount, options.T, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
    /// </summary>
    /// <param name="Amount">The amplification amount.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The amplified easing value</returns>
    public static double AmplifyEasing(double Amount, Model.Easing Easing, double T) =>
        AmplifyEasing(new EasingAmplifyEasingOptions { Amount = Amount, Easing = Easing, T = T });

    /// <summary>
    /// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
    /// </summary>
    /// <param name="options">Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.</param>
    /// <returns>The amplified easing value</returns>
    public static double AmplifyEasing(EasingAmplifyEasingOptions options) => Api.AmplifyEasing(new Model.EasingAmplifyEasingRequest(options.Amount, options.Easing, options.T)).Value;

    /// <summary>
    /// Evaluate a named easing function at a normalized time in 0..1.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time in `0.0..=1.0`.</param>
    /// <returns>The eased value at `t`</returns>
    public static double ApplyEasing(Model.Easing Easing, double T) =>
        ApplyEasing(new ApplyEasingOptions { Easing = Easing, T = T });

    /// <summary>
    /// Evaluate a named easing function at a normalized time in 0..1.
    /// </summary>
    /// <param name="options">An easing evaluation request.</param>
    /// <returns>The eased value at `t`</returns>
    public static double ApplyEasing(ApplyEasingOptions options) => Api.ApplyEasing(new Model.ApplyEasingRequest(options.Easing, options.T)).Value;

    /// <summary>
    /// Evaluate a cubic-bezier easing curve at normalized time t.
    /// </summary>
    /// <param name="T">The normalized time.</param>
    /// <param name="X1">The cubic-bezier x1 control point.</param>
    /// <param name="X2">The cubic-bezier x2 control point.</param>
    /// <param name="Y1">The cubic-bezier y1 control point.</param>
    /// <param name="Y2">The cubic-bezier y2 control point.</param>
    /// <returns>The cubic-bezier easing value at `t`</returns>
    public static double BezierValue(double T, double X1, double X2, double Y1, double Y2) =>
        BezierValue(new EasingBezierValueOptions { T = T, X1 = X1, X2 = X2, Y1 = Y1, Y2 = Y2 });

    /// <summary>
    /// Evaluate a cubic-bezier easing curve at normalized time t.
    /// </summary>
    /// <param name="options">Evaluate a cubic-bezier easing curve at normalized time t.</param>
    /// <returns>The cubic-bezier easing value at `t`</returns>
    public static double BezierValue(EasingBezierValueOptions options) => Api.BezierValue(new Model.EasingBezierValueRequest(options.T, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Blend the outputs of two easing functions by an amount in 0..1.
    /// </summary>
    /// <param name="A">The first easing.</param>
    /// <param name="B">The second easing.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The blended easing value</returns>
    public static double BlendEasing(Model.Easing A, Model.Easing B, double T) =>
        BlendEasing(new EasingBlendEasingOptions { A = A, B = B, T = T });

    /// <summary>
    /// Blend the outputs of two easing functions by an amount in 0..1.
    /// </summary>
    /// <param name="A">The first easing.</param>
    /// <param name="B">The second easing.</param>
    /// <param name="T">The normalized time.</param>
    /// <param name="Amount">The blend amount (default `0.5`).</param>
    /// <returns>The blended easing value</returns>
    public static double BlendEasing(Model.Easing A, Model.Easing B, double T, double? Amount) =>
        BlendEasing(new EasingBlendEasingOptions { A = A, B = B, T = T, Amount = Amount });

    /// <summary>
    /// Blend the outputs of two easing functions by an amount in 0..1.
    /// </summary>
    /// <param name="options">Blend the outputs of two easing functions by an amount in 0..1.</param>
    /// <returns>The blended easing value</returns>
    public static double BlendEasing(EasingBlendEasingOptions options) => Api.BlendEasing(new Model.EasingBlendEasingRequest(options.A, options.Amount, options.B, options.T)).Value;

    /// <summary>
    /// Dispatch a raw easing helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The scalar easing value or sample list returned by the invoked easing helper</returns>
    public static object Call(string Name) =>
        Call(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a raw easing helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The scalar easing value or sample list returned by the invoked easing helper</returns>
    public static object Call(string Name, object Input) =>
        Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a raw easing helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The scalar easing value or sample list returned by the invoked easing helper</returns>
    public static object Call(HelperOptions options) => Api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Compose two easing functions as outer(inner(t)).
    /// </summary>
    /// <param name="Inner">The inner easing.</param>
    /// <param name="Outer">The outer easing.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The composed easing value</returns>
    public static double ComposeEasing(Model.Easing Inner, Model.Easing Outer, double T) =>
        ComposeEasing(new EasingComposeEasingOptions { Inner = Inner, Outer = Outer, T = T });

    /// <summary>
    /// Compose two easing functions as outer(inner(t)).
    /// </summary>
    /// <param name="options">Compose two easing functions as outer(inner(t)).</param>
    /// <returns>The composed easing value</returns>
    public static double ComposeEasing(EasingComposeEasingOptions options) => Api.ComposeEasing(new Model.EasingComposeEasingRequest(options.Inner, options.Outer, options.T)).Value;

    /// <summary>
    /// Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
    /// </summary>
    /// <param name="T">The normalized time in `0.0..=1.0`.</param>
    /// <returns>The eased value at `t` for the named or cubic-bezier easing</returns>
    public static double EasingValue(double T) =>
        EasingValue(new EasingValueOptions { T = T });

    /// <summary>
    /// Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
    /// </summary>
    /// <param name="T">The normalized time in `0.0..=1.0`.</param>
    /// <param name="Easing">A named easing (used when `cubicBezier` is absent).</param>
    /// <returns>The eased value at `t` for the named or cubic-bezier easing</returns>
    public static double EasingValue(double T, Model.Easing? Easing) =>
        EasingValue(new EasingValueOptions { T = T, Easing = Easing });

    /// <summary>
    /// Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
    /// </summary>
    /// <param name="T">The normalized time in `0.0..=1.0`.</param>
    /// <param name="Easing">A named easing (used when `cubicBezier` is absent).</param>
    /// <param name="CubicBezier">A CSS-style cubic-bezier easing.</param>
    /// <returns>The eased value at `t` for the named or cubic-bezier easing</returns>
    public static double EasingValue(double T, Model.Easing? Easing, Model.CubicBezierEasing CubicBezier) =>
        EasingValue(new EasingValueOptions { T = T, Easing = Easing, CubicBezier = CubicBezier });

    /// <summary>
    /// Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
    /// </summary>
    /// <param name="options">A named-or-custom easing evaluation request.</param>
    /// <returns>The eased value at `t` for the named or cubic-bezier easing</returns>
    public static double EasingValue(EasingValueOptions options) => Api.EasingValue(new Model.EasingValueRequest(options.CubicBezier, options.Easing, options.T)).Value;

    /// <summary>
    /// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The mirrored easing value</returns>
    public static double MirrorEasing(Model.Easing Easing, double T) =>
        MirrorEasing(new EasingMirrorEasingOptions { Easing = Easing, T = T });

    /// <summary>
    /// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
    /// </summary>
    /// <param name="options">Mirror an easing about t = 0.5 while keeping the endpoints fixed.</param>
    /// <returns>The mirrored easing value</returns>
    public static double MirrorEasing(EasingMirrorEasingOptions options) => Api.MirrorEasing(new Model.EasingMirrorEasingRequest(options.Easing, options.T)).Value;

    /// <summary>
    /// Run an easing forward over the first half and backward over the second.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The ping-ponged easing value</returns>
    public static double PingPongEasing(Model.Easing Easing, double T) =>
        PingPongEasing(new EasingPingPongEasingOptions { Easing = Easing, T = T });

    /// <summary>
    /// Run an easing forward over the first half and backward over the second.
    /// </summary>
    /// <param name="options">Run an easing forward over the first half and backward over the second.</param>
    /// <returns>The ping-ponged easing value</returns>
    public static double PingPongEasing(EasingPingPongEasingOptions options) => Api.PingPongEasing(new Model.EasingPingPongEasingRequest(options.Easing, options.T)).Value;

    /// <summary>
    /// Evaluate a piecewise easing remap defined by segments.
    /// </summary>
    /// <param name="Segments">The piecewise remap segments.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The remapped easing value</returns>
    public static double RemapEasing(List<Model.EasingSegment> Segments, double T) =>
        RemapEasing(new EasingRemapEasingOptions { Segments = Segments, T = T });

    /// <summary>
    /// Evaluate a piecewise easing remap defined by segments.
    /// </summary>
    /// <param name="options">Evaluate a piecewise easing remap defined by segments.</param>
    /// <returns>The remapped easing value</returns>
    public static double RemapEasing(EasingRemapEasingOptions options) => Api.RemapEasing(new Model.EasingRemapEasingRequest(options.Segments, options.T)).Value;

    /// <summary>
    /// Tile an easing function a number of times across normalized time.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The repeated easing value</returns>
    public static double RepeatEasing(Model.Easing Easing, double T) =>
        RepeatEasing(new EasingRepeatEasingOptions { Easing = Easing, T = T });

    /// <summary>
    /// Tile an easing function a number of times across normalized time.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time.</param>
    /// <param name="Count">The repeat count (default `2`).</param>
    /// <returns>The repeated easing value</returns>
    public static double RepeatEasing(Model.Easing Easing, double T, int? Count) =>
        RepeatEasing(new EasingRepeatEasingOptions { Easing = Easing, T = T, Count = Count });

    /// <summary>
    /// Tile an easing function a number of times across normalized time.
    /// </summary>
    /// <param name="options">Tile an easing function a number of times across normalized time.</param>
    /// <returns>The repeated easing value</returns>
    public static double RepeatEasing(EasingRepeatEasingOptions options) => Api.RepeatEasing(new Model.EasingRepeatEasingRequest(options.Count, options.Easing, options.T)).Value;

    /// <summary>
    /// Time-reverse an easing function while keeping the endpoints fixed.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="T">The normalized time.</param>
    /// <returns>The time-reversed easing value</returns>
    public static double ReverseEasing(Model.Easing Easing, double T) =>
        ReverseEasing(new EasingReverseEasingOptions { Easing = Easing, T = T });

    /// <summary>
    /// Time-reverse an easing function while keeping the endpoints fixed.
    /// </summary>
    /// <param name="options">Time-reverse an easing function while keeping the endpoints fixed.</param>
    /// <returns>The time-reversed easing value</returns>
    public static double ReverseEasing(EasingReverseEasingOptions options) => Api.ReverseEasing(new Model.EasingReverseEasingRequest(options.Easing, options.T)).Value;

    /// <summary>
    /// Sample a cubic-bezier easing curve into a list of values.
    /// </summary>
    /// <param name="X1">The cubic-bezier x1 control point.</param>
    /// <param name="X2">The cubic-bezier x2 control point.</param>
    /// <param name="Y1">The cubic-bezier y1 control point.</param>
    /// <param name="Y2">The cubic-bezier y2 control point.</param>
    /// <returns>The evenly spaced cubic-bezier samples</returns>
    public static List<double> SampleBezier(double X1, double X2, double Y1, double Y2) =>
        SampleBezier(new EasingSampleBezierOptions { X1 = X1, X2 = X2, Y1 = Y1, Y2 = Y2 });

    /// <summary>
    /// Sample a cubic-bezier easing curve into a list of values.
    /// </summary>
    /// <param name="X1">The cubic-bezier x1 control point.</param>
    /// <param name="X2">The cubic-bezier x2 control point.</param>
    /// <param name="Y1">The cubic-bezier y1 control point.</param>
    /// <param name="Y2">The cubic-bezier y2 control point.</param>
    /// <param name="Count">The sample count (default `8`).</param>
    /// <returns>The evenly spaced cubic-bezier samples</returns>
    public static List<double> SampleBezier(double X1, double X2, double Y1, double Y2, int? Count) =>
        SampleBezier(new EasingSampleBezierOptions { X1 = X1, X2 = X2, Y1 = Y1, Y2 = Y2, Count = Count });

    /// <summary>
    /// Sample a cubic-bezier easing curve into a list of values.
    /// </summary>
    /// <param name="options">Sample a cubic-bezier easing curve into a list of values.</param>
    /// <returns>The evenly spaced cubic-bezier samples</returns>
    public static List<double> SampleBezier(EasingSampleBezierOptions options) => Api.SampleBezier(new Model.EasingSampleBezierRequest(options.Count, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Sample a named easing function into a list of evenly spaced values.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <returns>The evenly spaced easing samples</returns>
    public static List<double> SampleEasing(Model.Easing Easing) =>
        SampleEasing(new EasingSampleEasingOptions { Easing = Easing });

    /// <summary>
    /// Sample a named easing function into a list of evenly spaced values.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Count">The sample count (default `8`).</param>
    /// <returns>The evenly spaced easing samples</returns>
    public static List<double> SampleEasing(Model.Easing Easing, int? Count) =>
        SampleEasing(new EasingSampleEasingOptions { Easing = Easing, Count = Count });

    /// <summary>
    /// Sample a named easing function into a list of evenly spaced values.
    /// </summary>
    /// <param name="options">Sample a named easing function into a list of evenly spaced values.</param>
    /// <returns>The evenly spaced easing samples</returns>
    public static List<double> SampleEasing(EasingSampleEasingOptions options) => Api.SampleEasing(new Model.EasingSampleEasingRequest(options.Count, options.Easing)).Value;

    /// <summary>
    /// Return the stagger offset for an element index and step.
    /// </summary>
    /// <param name="Index">The stagger index.</param>
    /// <param name="Step">The stagger step.</param>
    /// <returns>The stagger offset in milliseconds</returns>
    public static double StaggerEasing(int Index, double Step) =>
        StaggerEasing(new EasingStaggerEasingOptions { Index = Index, Step = Step });

    /// <summary>
    /// Return the stagger offset for an element index and step.
    /// </summary>
    /// <param name="options">Return the stagger offset for an element index and step.</param>
    /// <returns>The stagger offset in milliseconds</returns>
    public static double StaggerEasing(EasingStaggerEasingOptions options) => Api.StaggerEasing(new Model.EasingStaggerEasingRequest(options.Index, options.Step)).Value;

    /// <summary>
    /// Evaluate an easing over a subrange by remapping normalized time before applying it.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="From">The remap range start.</param>
    /// <param name="T">The normalized time.</param>
    /// <param name="To">The remap range end.</param>
    /// <returns>The eased value over the remapped subrange</returns>
    public static double StretchEasing(Model.Easing Easing, double From, double T, double To) =>
        StretchEasing(new EasingStretchEasingOptions { Easing = Easing, From = From, T = T, To = To });

    /// <summary>
    /// Evaluate an easing over a subrange by remapping normalized time before applying it.
    /// </summary>
    /// <param name="options">Evaluate an easing over a subrange by remapping normalized time before applying it.</param>
    /// <returns>The eased value over the remapped subrange</returns>
    public static double StretchEasing(EasingStretchEasingOptions options) => Api.StretchEasing(new Model.EasingStretchEasingRequest(options.Easing, options.From, options.T, options.To)).Value;
}
