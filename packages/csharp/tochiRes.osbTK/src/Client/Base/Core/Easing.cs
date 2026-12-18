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
    /// <param name="x1">The cubic-bezier x1 control point.</param>
    /// <param name="y1">The cubic-bezier y1 control point.</param>
    /// <param name="x2">The cubic-bezier x2 control point.</param>
    /// <param name="y2">The cubic-bezier y2 control point.</param>
    /// <param name="t">The normalized time.</param>
    /// <returns>The amplified cubic-bezier easing value at `t`</returns>
    public static double AmplifyBezier(double x1, double y1, double x2, double y2, double t) =>
        AmplifyBezier(new EasingAmplifyBezierOptions { X1 = x1, Y1 = y1, X2 = x2, Y2 = y2, T = t });

    /// <summary>
    /// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
    /// </summary>
    /// <param name="x1">The cubic-bezier x1 control point.</param>
    /// <param name="y1">The cubic-bezier y1 control point.</param>
    /// <param name="x2">The cubic-bezier x2 control point.</param>
    /// <param name="y2">The cubic-bezier y2 control point.</param>
    /// <param name="t">The normalized time.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The amplified cubic-bezier easing value at `t`</returns>
    public static double AmplifyBezier(double x1, double y1, double x2, double y2, double t, EasingAmplifyBezierOptions options)
    {
        options.X1 = x1;
        options.Y1 = y1;
        options.X2 = x2;
        options.Y2 = y2;
        options.T = t;
        return AmplifyBezier(options);
    }

    /// <summary>
    /// Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
    /// </summary>
    /// <param name="options">Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.</param>
    /// <returns>The amplified cubic-bezier easing value at `t`</returns>
    public static double AmplifyBezier(EasingAmplifyBezierOptions options) => Api.AmplifyBezier(new Model.EasingAmplifyBezierRequest(amount: options.Amount, t: options.T, x1: options.X1, x2: options.X2, y1: options.Y1, y2: options.Y2)).Value;

    /// <summary>
    /// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="t">The normalized time.</param>
    /// <param name="amount">The amplification amount.</param>
    /// <returns>The amplified easing value</returns>
    public static double AmplifyEasing(Model.OsbEasing easing, double t, double amount) =>
        AmplifyEasing(new EasingAmplifyEasingOptions { Easing = easing, T = t, Amount = amount });

    /// <summary>
    /// Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
    /// </summary>
    /// <param name="options">Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.</param>
    /// <returns>The amplified easing value</returns>
    public static double AmplifyEasing(EasingAmplifyEasingOptions options) => Api.AmplifyEasing(new Model.EasingAmplifyEasingRequest(amount: options.Amount, easing: options.Easing, t: options.T)).Value;

    /// <summary>
    /// Evaluate a named easing function at a normalized time in 0..1.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="t">The normalized time in `0.0..=1.0`.</param>
    /// <returns>The eased value at `t`</returns>
    public static double ApplyEasing(Model.OsbEasing easing, double t) =>
        ApplyEasing(new ApplyEasingOptions { Easing = easing, T = t });

    /// <summary>
    /// Evaluate a named easing function at a normalized time in 0..1.
    /// </summary>
    /// <param name="options">An easing evaluation request.</param>
    /// <returns>The eased value at `t`</returns>
    public static double ApplyEasing(ApplyEasingOptions options) => Api.ApplyEasing(new Model.ApplyEasingRequest(easing: options.Easing, t: options.T)).Value;

    /// <summary>
    /// Evaluate a cubic-bezier easing curve at normalized time t.
    /// </summary>
    /// <param name="x1">The cubic-bezier x1 control point.</param>
    /// <param name="y1">The cubic-bezier y1 control point.</param>
    /// <param name="x2">The cubic-bezier x2 control point.</param>
    /// <param name="y2">The cubic-bezier y2 control point.</param>
    /// <param name="t">The normalized time.</param>
    /// <returns>The cubic-bezier easing value at `t`</returns>
    public static double BezierValue(double x1, double y1, double x2, double y2, double t) =>
        BezierValue(new EasingBezierValueOptions { X1 = x1, Y1 = y1, X2 = x2, Y2 = y2, T = t });

    /// <summary>
    /// Evaluate a cubic-bezier easing curve at normalized time t.
    /// </summary>
    /// <param name="options">Evaluate a cubic-bezier easing curve at normalized time t.</param>
    /// <returns>The cubic-bezier easing value at `t`</returns>
    public static double BezierValue(EasingBezierValueOptions options) => Api.BezierValue(new Model.EasingBezierValueRequest(t: options.T, x1: options.X1, x2: options.X2, y1: options.Y1, y2: options.Y2)).Value;

    /// <summary>
    /// Blend the outputs of two easing functions by an amount in 0..1.
    /// </summary>
    /// <param name="a">The first easing.</param>
    /// <param name="b">The second easing.</param>
    /// <param name="t">The normalized time.</param>
    /// <returns>The blended easing value</returns>
    public static double BlendEasing(Model.OsbEasing a, Model.OsbEasing b, double t) =>
        BlendEasing(new EasingBlendEasingOptions { A = a, B = b, T = t });

    /// <summary>
    /// Blend the outputs of two easing functions by an amount in 0..1.
    /// </summary>
    /// <param name="a">The first easing.</param>
    /// <param name="b">The second easing.</param>
    /// <param name="t">The normalized time.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The blended easing value</returns>
    public static double BlendEasing(Model.OsbEasing a, Model.OsbEasing b, double t, EasingBlendEasingOptions options)
    {
        options.A = a;
        options.B = b;
        options.T = t;
        return BlendEasing(options);
    }

    /// <summary>
    /// Blend the outputs of two easing functions by an amount in 0..1.
    /// </summary>
    /// <param name="options">Blend the outputs of two easing functions by an amount in 0..1.</param>
    /// <returns>The blended easing value</returns>
    public static double BlendEasing(EasingBlendEasingOptions options) => Api.BlendEasing(new Model.EasingBlendEasingRequest(a: options.A, amount: options.Amount, b: options.B, t: options.T)).Value;

    /// <summary>
    /// Dispatch a raw easing helper by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The scalar easing value or sample list returned by the invoked easing helper</returns>
    public static object Call(string name) =>
        Call(new HelperOptions { Name = name });

    /// <summary>
    /// Dispatch a raw easing helper by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The scalar easing value or sample list returned by the invoked easing helper</returns>
    public static object Call(string name, object input) =>
        Call(new HelperOptions { Name = name, Input = input });

    /// <summary>
    /// Dispatch a raw easing helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The scalar easing value or sample list returned by the invoked easing helper</returns>
    public static object Call(HelperOptions options) => Api.Call(new Model.HelperRequest(input: options.Input, name: options.Name)).Value;

    /// <summary>
    /// Compose two easing functions as outer(inner(t)).
    /// </summary>
    /// <param name="outer">The outer easing.</param>
    /// <param name="inner">The inner easing.</param>
    /// <param name="t">The normalized time.</param>
    /// <returns>The composed easing value</returns>
    public static double ComposeEasing(Model.OsbEasing outer, Model.OsbEasing inner, double t) =>
        ComposeEasing(new EasingComposeEasingOptions { Outer = outer, Inner = inner, T = t });

    /// <summary>
    /// Compose two easing functions as outer(inner(t)).
    /// </summary>
    /// <param name="options">Compose two easing functions as outer(inner(t)).</param>
    /// <returns>The composed easing value</returns>
    public static double ComposeEasing(EasingComposeEasingOptions options) => Api.ComposeEasing(new Model.EasingComposeEasingRequest(inner: options.Inner, outer: options.Outer, t: options.T)).Value;

    /// <summary>
    /// Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
    /// </summary>
    /// <param name="t">The normalized time in `0.0..=1.0`.</param>
    /// <returns>The eased value at `t` for the named or cubic-bezier easing</returns>
    public static double EasingValue(double t) =>
        EasingValue(new EasingValueOptions { T = t });

    /// <summary>
    /// Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
    /// </summary>
    /// <param name="t">The normalized time in `0.0..=1.0`.</param>
    /// <param name="easing">The easing function or custom cubic-bezier curve.</param>
    /// <returns>The eased value at `t` for the named or cubic-bezier easing</returns>
    public static double EasingValue(double t, Model.EasingValue easing) =>
        EasingValue(new EasingValueOptions { T = t, Easing = easing });

    /// <summary>
    /// Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
    /// </summary>
    /// <param name="options">A named-or-custom easing evaluation request.</param>
    /// <returns>The eased value at `t` for the named or cubic-bezier easing</returns>
    public static double EasingValue(EasingValueOptions options) => Api.EasingValue(new Model.EasingValueRequest(easing: options.Easing, t: options.T)).Value;

    /// <summary>
    /// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="t">The normalized time.</param>
    /// <returns>The mirrored easing value</returns>
    public static double MirrorEasing(Model.OsbEasing easing, double t) =>
        MirrorEasing(new EasingMirrorEasingOptions { Easing = easing, T = t });

    /// <summary>
    /// Mirror an easing about t = 0.5 while keeping the endpoints fixed.
    /// </summary>
    /// <param name="options">Mirror an easing about t = 0.5 while keeping the endpoints fixed.</param>
    /// <returns>The mirrored easing value</returns>
    public static double MirrorEasing(EasingMirrorEasingOptions options) => Api.MirrorEasing(new Model.EasingMirrorEasingRequest(easing: options.Easing, t: options.T)).Value;

    /// <summary>
    /// Run an easing forward over the first half and backward over the second.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="t">The normalized time.</param>
    /// <returns>The ping-ponged easing value</returns>
    public static double PingPongEasing(Model.OsbEasing easing, double t) =>
        PingPongEasing(new EasingPingPongEasingOptions { Easing = easing, T = t });

    /// <summary>
    /// Run an easing forward over the first half and backward over the second.
    /// </summary>
    /// <param name="options">Run an easing forward over the first half and backward over the second.</param>
    /// <returns>The ping-ponged easing value</returns>
    public static double PingPongEasing(EasingPingPongEasingOptions options) => Api.PingPongEasing(new Model.EasingPingPongEasingRequest(easing: options.Easing, t: options.T)).Value;

    /// <summary>
    /// Evaluate a piecewise easing remap defined by segments.
    /// </summary>
    /// <param name="segments">The piecewise remap segments.</param>
    /// <param name="t">The normalized time.</param>
    /// <returns>The remapped easing value</returns>
    public static double RemapEasing(List<Model.EasingSegment> segments, double t) =>
        RemapEasing(new EasingRemapEasingOptions { Segments = segments, T = t });

    /// <summary>
    /// Evaluate a piecewise easing remap defined by segments.
    /// </summary>
    /// <param name="options">Evaluate a piecewise easing remap defined by segments.</param>
    /// <returns>The remapped easing value</returns>
    public static double RemapEasing(EasingRemapEasingOptions options) => Api.RemapEasing(new Model.EasingRemapEasingRequest(segments: options.Segments, t: options.T)).Value;

    /// <summary>
    /// Tile an easing function a number of times across normalized time.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="t">The normalized time.</param>
    /// <returns>The repeated easing value</returns>
    public static double RepeatEasing(Model.OsbEasing easing, double t) =>
        RepeatEasing(new EasingRepeatEasingOptions { Easing = easing, T = t });

    /// <summary>
    /// Tile an easing function a number of times across normalized time.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="t">The normalized time.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The repeated easing value</returns>
    public static double RepeatEasing(Model.OsbEasing easing, double t, EasingRepeatEasingOptions options)
    {
        options.Easing = easing;
        options.T = t;
        return RepeatEasing(options);
    }

    /// <summary>
    /// Tile an easing function a number of times across normalized time.
    /// </summary>
    /// <param name="options">Tile an easing function a number of times across normalized time.</param>
    /// <returns>The repeated easing value</returns>
    public static double RepeatEasing(EasingRepeatEasingOptions options) => Api.RepeatEasing(new Model.EasingRepeatEasingRequest(count: options.Count, easing: options.Easing, t: options.T)).Value;

    /// <summary>
    /// Time-reverse an easing function while keeping the endpoints fixed.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="t">The normalized time.</param>
    /// <returns>The time-reversed easing value</returns>
    public static double ReverseEasing(Model.OsbEasing easing, double t) =>
        ReverseEasing(new EasingReverseEasingOptions { Easing = easing, T = t });

    /// <summary>
    /// Time-reverse an easing function while keeping the endpoints fixed.
    /// </summary>
    /// <param name="options">Time-reverse an easing function while keeping the endpoints fixed.</param>
    /// <returns>The time-reversed easing value</returns>
    public static double ReverseEasing(EasingReverseEasingOptions options) => Api.ReverseEasing(new Model.EasingReverseEasingRequest(easing: options.Easing, t: options.T)).Value;

    /// <summary>
    /// Sample a cubic-bezier easing curve into a list of values.
    /// </summary>
    /// <param name="x1">The cubic-bezier x1 control point.</param>
    /// <param name="y1">The cubic-bezier y1 control point.</param>
    /// <param name="x2">The cubic-bezier x2 control point.</param>
    /// <param name="y2">The cubic-bezier y2 control point.</param>
    /// <returns>The evenly spaced cubic-bezier samples</returns>
    public static List<double> SampleBezier(double x1, double y1, double x2, double y2) =>
        SampleBezier(new EasingSampleBezierOptions { X1 = x1, Y1 = y1, X2 = x2, Y2 = y2 });

    /// <summary>
    /// Sample a cubic-bezier easing curve into a list of values.
    /// </summary>
    /// <param name="x1">The cubic-bezier x1 control point.</param>
    /// <param name="y1">The cubic-bezier y1 control point.</param>
    /// <param name="x2">The cubic-bezier x2 control point.</param>
    /// <param name="y2">The cubic-bezier y2 control point.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The evenly spaced cubic-bezier samples</returns>
    public static List<double> SampleBezier(double x1, double y1, double x2, double y2, EasingSampleBezierOptions options)
    {
        options.X1 = x1;
        options.Y1 = y1;
        options.X2 = x2;
        options.Y2 = y2;
        return SampleBezier(options);
    }

    /// <summary>
    /// Sample a cubic-bezier easing curve into a list of values.
    /// </summary>
    /// <param name="options">Sample a cubic-bezier easing curve into a list of values.</param>
    /// <returns>The evenly spaced cubic-bezier samples</returns>
    public static List<double> SampleBezier(EasingSampleBezierOptions options) => Api.SampleBezier(new Model.EasingSampleBezierRequest(count: options.Count, x1: options.X1, x2: options.X2, y1: options.Y1, y2: options.Y2)).Value;

    /// <summary>
    /// Sample a named easing function into a list of evenly spaced values.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <returns>The evenly spaced easing samples</returns>
    public static List<double> SampleEasing(Model.OsbEasing easing) =>
        SampleEasing(new EasingSampleEasingOptions { Easing = easing });

    /// <summary>
    /// Sample a named easing function into a list of evenly spaced values.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The evenly spaced easing samples</returns>
    public static List<double> SampleEasing(Model.OsbEasing easing, EasingSampleEasingOptions options)
    {
        options.Easing = easing;
        return SampleEasing(options);
    }

    /// <summary>
    /// Sample a named easing function into a list of evenly spaced values.
    /// </summary>
    /// <param name="options">Sample a named easing function into a list of evenly spaced values.</param>
    /// <returns>The evenly spaced easing samples</returns>
    public static List<double> SampleEasing(EasingSampleEasingOptions options) => Api.SampleEasing(new Model.EasingSampleEasingRequest(count: options.Count, easing: options.Easing)).Value;

    /// <summary>
    /// Return the stagger offset for an element index and step.
    /// </summary>
    /// <param name="index">The stagger index.</param>
    /// <param name="step">The stagger step.</param>
    /// <returns>The stagger offset in milliseconds</returns>
    public static double StaggerEasing(int index, double step) =>
        StaggerEasing(new EasingStaggerEasingOptions { Index = index, Step = step });

    /// <summary>
    /// Return the stagger offset for an element index and step.
    /// </summary>
    /// <param name="options">Return the stagger offset for an element index and step.</param>
    /// <returns>The stagger offset in milliseconds</returns>
    public static double StaggerEasing(EasingStaggerEasingOptions options) => Api.StaggerEasing(new Model.EasingStaggerEasingRequest(index: options.Index, step: options.Step)).Value;

    /// <summary>
    /// Evaluate an easing over a subrange by remapping normalized time before applying it.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="t">The normalized time.</param>
    /// <param name="from">The remap range start.</param>
    /// <param name="to">The remap range end.</param>
    /// <returns>The eased value over the remapped subrange</returns>
    public static double StretchEasing(Model.OsbEasing easing, double t, double from, double to) =>
        StretchEasing(new EasingStretchEasingOptions { Easing = easing, T = t, From = from, To = to });

    /// <summary>
    /// Evaluate an easing over a subrange by remapping normalized time before applying it.
    /// </summary>
    /// <param name="options">Evaluate an easing over a subrange by remapping normalized time before applying it.</param>
    /// <returns>The eased value over the remapped subrange</returns>
    public static double StretchEasing(EasingStretchEasingOptions options) => Api.StretchEasing(new Model.EasingStretchEasingRequest(easing: options.Easing, from: options.From, t: options.T, to: options.To)).Value;
}
