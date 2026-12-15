#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The clean `Keyframe` client.
/// </summary>
public sealed class Keyframe
{
    private readonly KeyframeAPI api;

    public Keyframe(KeyframeAPI api)
    {
        this.api = api;
    }

    public static bool InstanceOf(object value) => value is Keyframe;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.alignKeyframes helper result</returns>
    public object AlignKeyframes(KeyframeOptions options) => api.AlignKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A motion-graphics helper call: a helper `name` plus its input.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The keyframe helper result</returns>
    public object Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// A motion-graphics helper call: a helper `name` plus its input.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The keyframe helper result</returns>
    public object Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// A motion-graphics helper call: a helper `name` plus its input.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The keyframe helper result</returns>
    public object Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.easeKeyframes helper result</returns>
    public object EaseKeyframes(KeyframeOptions options) => api.EaseKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.flatten helper result</returns>
    public object Flatten(KeyframeOptions options) => api.Flatten(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.loopKeyframes helper result</returns>
    public object LoopKeyframes(KeyframeOptions options) => api.LoopKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.mergeKeyframes helper result</returns>
    public object MergeKeyframes(KeyframeOptions options) => api.MergeKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.mirror helper result</returns>
    public object Mirror(KeyframeOptions options) => api.Mirror(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.offsetKeyframes helper result</returns>
    public object OffsetKeyframes(KeyframeOptions options) => api.OffsetKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.pulse helper result</returns>
    public object Pulse(KeyframeOptions options) => api.Pulse(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.randomize helper result</returns>
    public object Randomize(KeyframeOptions options) => api.Randomize(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.repeatKeyframes helper result</returns>
    public object RepeatKeyframes(KeyframeOptions options) => api.RepeatKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.resampleKeyframes helper result</returns>
    public object ResampleKeyframes(KeyframeOptions options) => api.ResampleKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.reverseKeyframes helper result</returns>
    public object ReverseKeyframes(KeyframeOptions options) => api.ReverseKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.scaleKeyframes helper result</returns>
    public object ScaleKeyframes(KeyframeOptions options) => api.ScaleKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.scatter helper result</returns>
    public object Scatter(KeyframeOptions options) => api.Scatter(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.simplifyKeyframes helper result</returns>
    public object SimplifyKeyframes(KeyframeOptions options) => api.SimplifyKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.smoothKeyframes helper result</returns>
    public object SmoothKeyframes(KeyframeOptions options) => api.SmoothKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// A keyframe helper's typed input (channel/command transforms and constructors).
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.stagger helper result</returns>
    public object Stagger(KeyframeOptions options) => api.Stagger(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;
}
