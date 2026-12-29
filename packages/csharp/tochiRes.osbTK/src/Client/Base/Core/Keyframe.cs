#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract stateless OsbClient `Keyframe` base client.
/// </summary>
public abstract class Keyframe
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Keyframe` API client bound to the stateless native bridge.</summary>
    protected static KeyframeAPI Api =>
        new KeyframeAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Snap keyframe times to a beat grid with optional offset and subdivision.
    /// </summary>
    /// <returns>The aligned keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue AlignKeyframes() =>
        AlignKeyframes(new KeyframeAlignKeyframesOptions {  });

    /// <summary>
    /// Snap keyframe times to a beat grid with optional offset and subdivision.
    /// </summary>
    /// <param name="beat">The alignment beat duration.</param>
    /// <returns>The aligned keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue AlignKeyframes(double? beat) =>
        AlignKeyframes(new KeyframeAlignKeyframesOptions { Beat = beat });

    /// <summary>
    /// Snap keyframe times to a beat grid with optional offset and subdivision.
    /// </summary>
    /// <param name="beat">The alignment beat duration.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The aligned keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue AlignKeyframes(double? beat, KeyframeAlignKeyframesOptions options)
    {
        options.Beat = beat;
        return AlignKeyframes(options);
    }

    /// <summary>
    /// Snap keyframe times to a beat grid with optional offset and subdivision.
    /// </summary>
    /// <param name="options">Snap keyframe times to a beat grid with optional offset and subdivision.</param>
    /// <returns>The aligned keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue AlignKeyframes(KeyframeAlignKeyframesOptions options) => Api.AlignKeyframes(new Model.KeyframeAlignKeyframesRequest(beat: options.Beat, channel: options.Channel, commands: options.Commands, kind: options.Kind, offset: options.Offset, subdivision: options.Subdivision)).Value;

    /// <summary>
    /// Dispatch a raw keyframe helper by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper</returns>
    public static object Call(string name) =>
        Call(new HelperOptions { Name = name });

    /// <summary>
    /// Dispatch a raw keyframe helper by name.
    /// </summary>
    /// <param name="name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper</returns>
    public static object Call(string name, object input) =>
        Call(new HelperOptions { Name = name, Input = input });

    /// <summary>
    /// Dispatch a raw keyframe helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper</returns>
    public static object Call(HelperOptions options) => Api.Call(new Model.HelperRequest(input: options.Input, name: options.Name)).Value;

    /// <summary>
    /// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <returns>The re-eased keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue EaseKeyframes(Model.EasingValue easing) =>
        EaseKeyframes(new KeyframeEaseKeyframesOptions { Easing = easing });

    /// <summary>
    /// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
    /// </summary>
    /// <param name="easing">The easing function.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The re-eased keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue EaseKeyframes(Model.EasingValue easing, KeyframeEaseKeyframesOptions options)
    {
        options.Easing = easing;
        return EaseKeyframes(options);
    }

    /// <summary>
    /// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
    /// </summary>
    /// <param name="options">Re-ease keyframe spans by inserting intermediate samples for the requested easing.</param>
    /// <returns>The re-eased keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue EaseKeyframes(KeyframeEaseKeyframesOptions options) => Api.EaseKeyframes(new Model.KeyframeEaseKeyframesRequest(channel: options.Channel, commands: options.Commands, easing: options.Easing, kind: options.Kind, samples: options.Samples)).Value;

    /// <summary>
    /// Collapse a keyframe channel to a constant value using the chosen mode.
    /// </summary>
    /// <returns>The flattened keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Flatten() =>
        Flatten(new KeyframeFlattenOptions {  });

    /// <summary>
    /// Collapse a keyframe channel to a constant value using the chosen mode.
    /// </summary>
    /// <param name="axis">The channel axis.</param>
    /// <returns>The flattened keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Flatten(Model.ChannelAxis? axis) =>
        Flatten(new KeyframeFlattenOptions { Axis = axis });

    /// <summary>
    /// Collapse a keyframe channel to a constant value using the chosen mode.
    /// </summary>
    /// <param name="axis">The channel axis.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The flattened keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Flatten(Model.ChannelAxis? axis, KeyframeFlattenOptions options)
    {
        options.Axis = axis;
        return Flatten(options);
    }

    /// <summary>
    /// Collapse a keyframe channel to a constant value using the chosen mode.
    /// </summary>
    /// <param name="options">Collapse a keyframe channel to a constant value using the chosen mode.</param>
    /// <returns>The flattened keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Flatten(KeyframeFlattenOptions options) => Api.Flatten(new Model.KeyframeFlattenRequest(axis: options.Axis, channel: options.Channel, commands: options.Commands, kind: options.Kind, mode: options.Mode, value: options.Value)).Value;

    /// <summary>
    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    /// </summary>
    /// <returns>The looped keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue LoopKeyframes() =>
        LoopKeyframes(new KeyframeLoopKeyframesOptions {  });

    /// <summary>
    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    /// </summary>
    /// <param name="channel">The keyframe channel to transform.</param>
    /// <returns>The looped keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue LoopKeyframes(Model.Channel2d channel) =>
        LoopKeyframes(new KeyframeLoopKeyframesOptions { Channel = channel });

    /// <summary>
    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    /// </summary>
    /// <param name="channel">The keyframe channel to transform.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The looped keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue LoopKeyframes(Model.Channel2d channel, KeyframeLoopKeyframesOptions options)
    {
        options.Channel = channel;
        return LoopKeyframes(options);
    }

    /// <summary>
    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    /// </summary>
    /// <param name="options">Repeat a keyframe channel several times, optionally ping-ponging copies.</param>
    /// <returns>The looped keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue LoopKeyframes(KeyframeLoopKeyframesOptions options) => Api.LoopKeyframes(new Model.KeyframeLoopKeyframesRequest(channel: options.Channel, commands: options.Commands, count: options.Count, end: options.End, kind: options.Kind, pingPong: options.PingPong, start: options.Start)).Value;

    /// <summary>
    /// Blend a second keyframe channel into the first by the requested amount.
    /// </summary>
    /// <param name="other">The second keyframe channel.</param>
    /// <returns>The merged keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue MergeKeyframes(Model.Channel2d other) =>
        MergeKeyframes(new KeyframeMergeKeyframesOptions { Other = other });

    /// <summary>
    /// Blend a second keyframe channel into the first by the requested amount.
    /// </summary>
    /// <param name="other">The second keyframe channel.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The merged keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue MergeKeyframes(Model.Channel2d other, KeyframeMergeKeyframesOptions options)
    {
        options.Other = other;
        return MergeKeyframes(options);
    }

    /// <summary>
    /// Blend a second keyframe channel into the first by the requested amount.
    /// </summary>
    /// <param name="options">Blend a second keyframe channel into the first by the requested amount.</param>
    /// <returns>The merged keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue MergeKeyframes(KeyframeMergeKeyframesOptions options) => Api.MergeKeyframes(new Model.KeyframeMergeKeyframesRequest(amount: options.Amount, channel: options.Channel, commands: options.Commands, kind: options.Kind, other: options.Other)).Value;

    /// <summary>
    /// Reflect keyframe values about a pivot value.
    /// </summary>
    /// <returns>The mirrored keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Mirror() =>
        Mirror(new KeyframeMirrorOptions {  });

    /// <summary>
    /// Reflect keyframe values about a pivot value.
    /// </summary>
    /// <param name="axis">The channel axis.</param>
    /// <returns>The mirrored keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Mirror(Model.ChannelAxis? axis) =>
        Mirror(new KeyframeMirrorOptions { Axis = axis });

    /// <summary>
    /// Reflect keyframe values about a pivot value.
    /// </summary>
    /// <param name="axis">The channel axis.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The mirrored keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Mirror(Model.ChannelAxis? axis, KeyframeMirrorOptions options)
    {
        options.Axis = axis;
        return Mirror(options);
    }

    /// <summary>
    /// Reflect keyframe values about a pivot value.
    /// </summary>
    /// <param name="options">Reflect keyframe values about a pivot value.</param>
    /// <returns>The mirrored keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Mirror(KeyframeMirrorOptions options) => Api.Mirror(new Model.KeyframeMirrorRequest(axis: options.Axis, channel: options.Channel, commands: options.Commands, kind: options.Kind, pivot: options.Pivot)).Value;

    /// <summary>
    /// Offset keyframe values by a scalar delta or a delta channel.
    /// </summary>
    /// <returns>The offset keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue OffsetKeyframes() =>
        OffsetKeyframes(new KeyframeOffsetKeyframesOptions {  });

    /// <summary>
    /// Offset keyframe values by a scalar delta or a delta channel.
    /// </summary>
    /// <param name="channel">The keyframe channel to transform.</param>
    /// <returns>The offset keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue OffsetKeyframes(Model.Channel2d channel) =>
        OffsetKeyframes(new KeyframeOffsetKeyframesOptions { Channel = channel });

    /// <summary>
    /// Offset keyframe values by a scalar delta or a delta channel.
    /// </summary>
    /// <param name="channel">The keyframe channel to transform.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The offset keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue OffsetKeyframes(Model.Channel2d channel, KeyframeOffsetKeyframesOptions options)
    {
        options.Channel = channel;
        return OffsetKeyframes(options);
    }

    /// <summary>
    /// Offset keyframe values by a scalar delta or a delta channel.
    /// </summary>
    /// <param name="options">Offset keyframe values by a scalar delta or a delta channel.</param>
    /// <returns>The offset keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue OffsetKeyframes(KeyframeOffsetKeyframesOptions options) => Api.OffsetKeyframes(new Model.KeyframeOffsetKeyframesRequest(channel: options.Channel, commands: options.Commands, delta: options.Delta, deltaChannel: options.DeltaChannel, kind: options.Kind)).Value;

    /// <summary>
    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    /// </summary>
    /// <returns>The generated pulse channel</returns>
    public static Model.Channel2d Pulse() =>
        Pulse(new KeyframePulseOptions {  });

    /// <summary>
    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    /// </summary>
    /// <param name="amplitude">The pulse amplitude.</param>
    /// <returns>The generated pulse channel</returns>
    public static Model.Channel2d Pulse(double? amplitude) =>
        Pulse(new KeyframePulseOptions { Amplitude = amplitude });

    /// <summary>
    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    /// </summary>
    /// <param name="amplitude">The pulse amplitude.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The generated pulse channel</returns>
    public static Model.Channel2d Pulse(double? amplitude, KeyframePulseOptions options)
    {
        options.Amplitude = amplitude;
        return Pulse(options);
    }

    /// <summary>
    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    /// </summary>
    /// <param name="options">Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.</param>
    /// <returns>The generated pulse channel</returns>
    public static Model.Channel2d Pulse(KeyframePulseOptions options) => Api.Pulse(new Model.KeyframePulseRequest(amplitude: options.Amplitude, varBase: options.Base, duration: options.Duration, frequency: options.Frequency, phase: options.Phase, step: options.Step)).Value;

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <returns>The randomized keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Randomize() =>
        Randomize(new KeyframeRandomizeOptions {  });

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <param name="axis">The channel axis.</param>
    /// <returns>The randomized keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Randomize(Model.ChannelAxis? axis) =>
        Randomize(new KeyframeRandomizeOptions { Axis = axis });

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <param name="axis">The channel axis.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The randomized keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Randomize(Model.ChannelAxis? axis, KeyframeRandomizeOptions options)
    {
        options.Axis = axis;
        return Randomize(options);
    }

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <param name="options">Add seeded jitter to keyframe values within the requested range and step.</param>
    /// <returns>The randomized keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Randomize(KeyframeRandomizeOptions options) => Api.Randomize(new Model.KeyframeRandomizeRequest(axis: options.Axis, channel: options.Channel, commands: options.Commands, kind: options.Kind, max: options.Max, min: options.Min, seed: options.Seed, step: options.Step)).Value;

    /// <summary>
    /// Repeat a keyframe channel several times across a time span.
    /// </summary>
    /// <returns>The repeated keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue RepeatKeyframes() =>
        RepeatKeyframes(new KeyframeRepeatKeyframesOptions {  });

    /// <summary>
    /// Repeat a keyframe channel several times across a time span.
    /// </summary>
    /// <param name="channel">The keyframe channel to transform.</param>
    /// <returns>The repeated keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue RepeatKeyframes(Model.Channel2d channel) =>
        RepeatKeyframes(new KeyframeRepeatKeyframesOptions { Channel = channel });

    /// <summary>
    /// Repeat a keyframe channel several times across a time span.
    /// </summary>
    /// <param name="channel">The keyframe channel to transform.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The repeated keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue RepeatKeyframes(Model.Channel2d channel, KeyframeRepeatKeyframesOptions options)
    {
        options.Channel = channel;
        return RepeatKeyframes(options);
    }

    /// <summary>
    /// Repeat a keyframe channel several times across a time span.
    /// </summary>
    /// <param name="options">Repeat a keyframe channel several times across a time span.</param>
    /// <returns>The repeated keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue RepeatKeyframes(KeyframeRepeatKeyframesOptions options) => Api.RepeatKeyframes(new Model.KeyframeRepeatKeyframesRequest(channel: options.Channel, commands: options.Commands, count: options.Count, end: options.End, kind: options.Kind, pingPong: options.PingPong, start: options.Start)).Value;

    /// <summary>
    /// Resample a keyframe channel to a fixed time step or sample count.
    /// </summary>
    /// <returns>The resampled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ResampleKeyframes() =>
        ResampleKeyframes(new KeyframeResampleKeyframesOptions {  });

    /// <summary>
    /// Resample a keyframe channel to a fixed time step or sample count.
    /// </summary>
    /// <param name="channel">The keyframe channel to transform.</param>
    /// <returns>The resampled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ResampleKeyframes(Model.Channel2d channel) =>
        ResampleKeyframes(new KeyframeResampleKeyframesOptions { Channel = channel });

    /// <summary>
    /// Resample a keyframe channel to a fixed time step or sample count.
    /// </summary>
    /// <param name="channel">The keyframe channel to transform.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The resampled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ResampleKeyframes(Model.Channel2d channel, KeyframeResampleKeyframesOptions options)
    {
        options.Channel = channel;
        return ResampleKeyframes(options);
    }

    /// <summary>
    /// Resample a keyframe channel to a fixed time step or sample count.
    /// </summary>
    /// <param name="options">Resample a keyframe channel to a fixed time step or sample count.</param>
    /// <returns>The resampled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ResampleKeyframes(KeyframeResampleKeyframesOptions options) => Api.ResampleKeyframes(new Model.KeyframeResampleKeyframesRequest(channel: options.Channel, commands: options.Commands, count: options.Count, kind: options.Kind, step: options.Step)).Value;

    /// <summary>
    /// Reverse keyframe timing within a time range while preserving values.
    /// </summary>
    /// <returns>The reversed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ReverseKeyframes() =>
        ReverseKeyframes(new KeyframeReverseKeyframesOptions {  });

    /// <summary>
    /// Reverse keyframe timing within a time range while preserving values.
    /// </summary>
    /// <param name="channel">The keyframe channel to transform.</param>
    /// <returns>The reversed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ReverseKeyframes(Model.Channel2d channel) =>
        ReverseKeyframes(new KeyframeReverseKeyframesOptions { Channel = channel });

    /// <summary>
    /// Reverse keyframe timing within a time range while preserving values.
    /// </summary>
    /// <param name="channel">The keyframe channel to transform.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The reversed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ReverseKeyframes(Model.Channel2d channel, KeyframeReverseKeyframesOptions options)
    {
        options.Channel = channel;
        return ReverseKeyframes(options);
    }

    /// <summary>
    /// Reverse keyframe timing within a time range while preserving values.
    /// </summary>
    /// <param name="options">Reverse keyframe timing within a time range while preserving values.</param>
    /// <returns>The reversed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ReverseKeyframes(KeyframeReverseKeyframesOptions options) => Api.ReverseKeyframes(new Model.KeyframeReverseKeyframesRequest(channel: options.Channel, commands: options.Commands, end: options.End, kind: options.Kind, start: options.Start)).Value;

    /// <summary>
    /// Multiply keyframe values by a scaling factor.
    /// </summary>
    /// <param name="factor">The scaling factor.</param>
    /// <returns>The scaled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ScaleKeyframes(double factor) =>
        ScaleKeyframes(new KeyframeScaleKeyframesOptions { Factor = factor });

    /// <summary>
    /// Multiply keyframe values by a scaling factor.
    /// </summary>
    /// <param name="factor">The scaling factor.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The scaled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ScaleKeyframes(double factor, KeyframeScaleKeyframesOptions options)
    {
        options.Factor = factor;
        return ScaleKeyframes(options);
    }

    /// <summary>
    /// Multiply keyframe values by a scaling factor.
    /// </summary>
    /// <param name="options">Multiply keyframe values by a scaling factor.</param>
    /// <returns>The scaled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ScaleKeyframes(KeyframeScaleKeyframesOptions options) => Api.ScaleKeyframes(new Model.KeyframeScaleKeyframesRequest(channel: options.Channel, commands: options.Commands, factor: options.Factor, kind: options.Kind)).Value;

    /// <summary>
    /// Generate seeded scattered 3D points around a center with a spread.
    /// </summary>
    /// <returns>The seeded scattered 3D points</returns>
    public static List<Model.Vector3> Scatter() =>
        Scatter(new KeyframeScatterOptions {  });

    /// <summary>
    /// Generate seeded scattered 3D points around a center with a spread.
    /// </summary>
    /// <param name="count">The point count.</param>
    /// <returns>The seeded scattered 3D points</returns>
    public static List<Model.Vector3> Scatter(int? count) =>
        Scatter(new KeyframeScatterOptions { Count = count });

    /// <summary>
    /// Generate seeded scattered 3D points around a center with a spread.
    /// </summary>
    /// <param name="count">The point count.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The seeded scattered 3D points</returns>
    public static List<Model.Vector3> Scatter(int? count, KeyframeScatterOptions options)
    {
        options.Count = count;
        return Scatter(options);
    }

    /// <summary>
    /// Generate seeded scattered 3D points around a center with a spread.
    /// </summary>
    /// <param name="options">Generate seeded scattered 3D points around a center with a spread.</param>
    /// <returns>The seeded scattered 3D points</returns>
    public static List<Model.Vector3> Scatter(KeyframeScatterOptions options) => Api.Scatter(new Model.KeyframeScatterRequest(count: options.Count, max: options.Max, min: options.Min, seed: options.Seed, spread: options.Spread)).Value;

    /// <summary>
    /// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
    /// </summary>
    /// <returns>The simplified keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SimplifyKeyframes() =>
        SimplifyKeyframes(new KeyframeSimplifyKeyframesOptions {  });

    /// <summary>
    /// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
    /// </summary>
    /// <param name="channel">The keyframe channel to transform.</param>
    /// <returns>The simplified keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SimplifyKeyframes(Model.Channel2d channel) =>
        SimplifyKeyframes(new KeyframeSimplifyKeyframesOptions { Channel = channel });

    /// <summary>
    /// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
    /// </summary>
    /// <param name="channel">The keyframe channel to transform.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The simplified keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SimplifyKeyframes(Model.Channel2d channel, KeyframeSimplifyKeyframesOptions options)
    {
        options.Channel = channel;
        return SimplifyKeyframes(options);
    }

    /// <summary>
    /// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
    /// </summary>
    /// <param name="options">Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.</param>
    /// <returns>The simplified keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SimplifyKeyframes(KeyframeSimplifyKeyframesOptions options) => Api.SimplifyKeyframes(new Model.KeyframeSimplifyKeyframesRequest(channel: options.Channel, commands: options.Commands, decimals: options.Decimals, kind: options.Kind, tolerance: options.Tolerance)).Value;

    /// <summary>
    /// Smooth keyframe values with a moving-average window.
    /// </summary>
    /// <returns>The smoothed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SmoothKeyframes() =>
        SmoothKeyframes(new KeyframeSmoothKeyframesOptions {  });

    /// <summary>
    /// Smooth keyframe values with a moving-average window.
    /// </summary>
    /// <param name="channel">The keyframe channel to transform.</param>
    /// <returns>The smoothed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SmoothKeyframes(Model.Channel2d channel) =>
        SmoothKeyframes(new KeyframeSmoothKeyframesOptions { Channel = channel });

    /// <summary>
    /// Smooth keyframe values with a moving-average window.
    /// </summary>
    /// <param name="channel">The keyframe channel to transform.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The smoothed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SmoothKeyframes(Model.Channel2d channel, KeyframeSmoothKeyframesOptions options)
    {
        options.Channel = channel;
        return SmoothKeyframes(options);
    }

    /// <summary>
    /// Smooth keyframe values with a moving-average window.
    /// </summary>
    /// <param name="options">Smooth keyframe values with a moving-average window.</param>
    /// <returns>The smoothed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SmoothKeyframes(KeyframeSmoothKeyframesOptions options) => Api.SmoothKeyframes(new Model.KeyframeSmoothKeyframesRequest(channel: options.Channel, commands: options.Commands, kind: options.Kind, window: options.Window)).Value;

    /// <summary>
    /// Return the stagger offset for an element index and step.
    /// </summary>
    /// <param name="index">The stagger index.</param>
    /// <param name="step">The stagger step.</param>
    /// <returns>The stagger offset in milliseconds</returns>
    public static double Stagger(int index, double step) =>
        Stagger(new KeyframeStaggerOptions { Index = index, Step = step });

    /// <summary>
    /// Return the stagger offset for an element index and step.
    /// </summary>
    /// <param name="options">Return the stagger offset for an element index and step.</param>
    /// <returns>The stagger offset in milliseconds</returns>
    public static double Stagger(KeyframeStaggerOptions options) => Api.Stagger(new Model.KeyframeStaggerRequest(index: options.Index, step: options.Step)).Value;
}
