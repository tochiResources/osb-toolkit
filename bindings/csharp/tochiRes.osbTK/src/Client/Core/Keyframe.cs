#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Keyframe` client.
/// </summary>
public sealed class Keyframe
{
    private readonly KeyframeAPI api;

    /// <summary>
    /// Creates a new `Keyframe` client.
    /// </summary>
    public Keyframe(KeyframeAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Keyframe` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Keyframe;

    /// <summary>
    /// Snap keyframe times to a beat grid with optional offset and subdivision.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.alignKeyframes helper result</returns>
    public object AlignKeyframes(KeyframeOptions options) => api.AlignKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Dispatch a raw keyframe helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The keyframe helper result</returns>
    public object Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a raw keyframe helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The keyframe helper result</returns>
    public object Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a raw keyframe helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The keyframe helper result</returns>
    public object Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.easeKeyframes helper result</returns>
    public object EaseKeyframes(KeyframeOptions options) => api.EaseKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Collapse a keyframe channel to a constant value using the chosen mode.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.flatten helper result</returns>
    public object Flatten(KeyframeOptions options) => api.Flatten(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.loopKeyframes helper result</returns>
    public object LoopKeyframes(KeyframeOptions options) => api.LoopKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Blend a second keyframe channel into the first by the requested amount.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.mergeKeyframes helper result</returns>
    public object MergeKeyframes(KeyframeOptions options) => api.MergeKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Reflect keyframe values about a pivot value.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.mirror helper result</returns>
    public object Mirror(KeyframeOptions options) => api.Mirror(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Offset keyframe values by a scalar delta or a delta channel.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.offsetKeyframes helper result</returns>
    public object OffsetKeyframes(KeyframeOptions options) => api.OffsetKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.pulse helper result</returns>
    public object Pulse(KeyframeOptions options) => api.Pulse(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.randomize helper result</returns>
    public object Randomize(KeyframeOptions options) => api.Randomize(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Repeat a keyframe channel several times across a time span.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.repeatKeyframes helper result</returns>
    public object RepeatKeyframes(KeyframeOptions options) => api.RepeatKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Resample a keyframe channel to a fixed time step or sample count.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.resampleKeyframes helper result</returns>
    public object ResampleKeyframes(KeyframeOptions options) => api.ResampleKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Reverse keyframe timing within a time range while preserving values.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.reverseKeyframes helper result</returns>
    public object ReverseKeyframes(KeyframeOptions options) => api.ReverseKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Multiply keyframe values by a scaling factor.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.scaleKeyframes helper result</returns>
    public object ScaleKeyframes(KeyframeOptions options) => api.ScaleKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Generate seeded scattered 3D points around a center with a spread.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.scatter helper result</returns>
    public object Scatter(KeyframeOptions options) => api.Scatter(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.simplifyKeyframes helper result</returns>
    public object SimplifyKeyframes(KeyframeOptions options) => api.SimplifyKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Smooth keyframe values with a moving-average window.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.smoothKeyframes helper result</returns>
    public object SmoothKeyframes(KeyframeOptions options) => api.SmoothKeyframes(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;

    /// <summary>
    /// Return the stagger offset for an element index and step.
    /// </summary>
    /// <param name="options">A keyframe helper's typed input (channel/command transforms and constructors).</param>
    /// <returns>The Keyframe.stagger helper result</returns>
    public object Stagger(KeyframeOptions options) => api.Stagger(new Model.KeyframeRequest(options.Amount, options.Amplitude, options.Axis, options.Base, options.Beat, options.Channel, options.Commands, options.Count, options.Decimals, options.Delta, options.DeltaChannel, options.Duration, options.Easing, options.End, options.Factor, options.Frequency, options.Index, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Other, options.Phase, options.PingPong, options.Pivot, options.Samples, options.Seed, options.Spread, options.Start, options.Step, options.Subdivision, options.Tolerance, options.Value, options.Window)).Value;
}
