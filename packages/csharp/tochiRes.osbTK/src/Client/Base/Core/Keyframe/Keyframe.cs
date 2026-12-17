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
    /// <param name="Beat">The alignment beat duration.</param>
    /// <returns>The aligned keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue AlignKeyframes(double? Beat) =>
        AlignKeyframes(new KeyframeAlignKeyframesOptions { Beat = Beat });

    /// <summary>
    /// Snap keyframe times to a beat grid with optional offset and subdivision.
    /// </summary>
    /// <param name="Beat">The alignment beat duration.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <returns>The aligned keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue AlignKeyframes(double? Beat, Model.Channel2d Channel) =>
        AlignKeyframes(new KeyframeAlignKeyframesOptions { Beat = Beat, Channel = Channel });

    /// <summary>
    /// Snap keyframe times to a beat grid with optional offset and subdivision.
    /// </summary>
    /// <param name="Beat">The alignment beat duration.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <returns>The aligned keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue AlignKeyframes(double? Beat, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands) =>
        AlignKeyframes(new KeyframeAlignKeyframesOptions { Beat = Beat, Channel = Channel, Commands = Commands });

    /// <summary>
    /// Snap keyframe times to a beat grid with optional offset and subdivision.
    /// </summary>
    /// <param name="Beat">The alignment beat duration.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <returns>The aligned keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue AlignKeyframes(double? Beat, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind) =>
        AlignKeyframes(new KeyframeAlignKeyframesOptions { Beat = Beat, Channel = Channel, Commands = Commands, Kind = Kind });

    /// <summary>
    /// Snap keyframe times to a beat grid with optional offset and subdivision.
    /// </summary>
    /// <param name="Beat">The alignment beat duration.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="Offset">The alignment offset.</param>
    /// <returns>The aligned keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue AlignKeyframes(double? Beat, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind, double? Offset) =>
        AlignKeyframes(new KeyframeAlignKeyframesOptions { Beat = Beat, Channel = Channel, Commands = Commands, Kind = Kind, Offset = Offset });

    /// <summary>
    /// Snap keyframe times to a beat grid with optional offset and subdivision.
    /// </summary>
    /// <param name="Beat">The alignment beat duration.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="Offset">The alignment offset.</param>
    /// <param name="Subdivision">The alignment subdivision.</param>
    /// <returns>The aligned keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue AlignKeyframes(double? Beat, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind, double? Offset, int? Subdivision) =>
        AlignKeyframes(new KeyframeAlignKeyframesOptions { Beat = Beat, Channel = Channel, Commands = Commands, Kind = Kind, Offset = Offset, Subdivision = Subdivision });

    /// <summary>
    /// Snap keyframe times to a beat grid with optional offset and subdivision.
    /// </summary>
    /// <param name="options">Snap keyframe times to a beat grid with optional offset and subdivision.</param>
    /// <returns>The aligned keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue AlignKeyframes(KeyframeAlignKeyframesOptions options) => Api.AlignKeyframes(new Model.KeyframeAlignKeyframesRequest(options.Beat, options.Channel, options.Commands, options.Kind, options.Offset, options.Subdivision)).Value;

    /// <summary>
    /// Dispatch a raw keyframe helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper</returns>
    public static object Call(string Name) =>
        Call(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a raw keyframe helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper</returns>
    public static object Call(string Name, object Input) =>
        Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a raw keyframe helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper</returns>
    public static object Call(HelperOptions options) => Api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <returns>The re-eased keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue EaseKeyframes(Model.EasingValue Easing) =>
        EaseKeyframes(new KeyframeEaseKeyframesOptions { Easing = Easing });

    /// <summary>
    /// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <returns>The re-eased keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue EaseKeyframes(Model.EasingValue Easing, Model.Channel2d Channel) =>
        EaseKeyframes(new KeyframeEaseKeyframesOptions { Easing = Easing, Channel = Channel });

    /// <summary>
    /// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <returns>The re-eased keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue EaseKeyframes(Model.EasingValue Easing, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands) =>
        EaseKeyframes(new KeyframeEaseKeyframesOptions { Easing = Easing, Channel = Channel, Commands = Commands });

    /// <summary>
    /// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <returns>The re-eased keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue EaseKeyframes(Model.EasingValue Easing, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind) =>
        EaseKeyframes(new KeyframeEaseKeyframesOptions { Easing = Easing, Channel = Channel, Commands = Commands, Kind = Kind });

    /// <summary>
    /// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
    /// </summary>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="Samples">The sample count.</param>
    /// <returns>The re-eased keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue EaseKeyframes(Model.EasingValue Easing, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind, int? Samples) =>
        EaseKeyframes(new KeyframeEaseKeyframesOptions { Easing = Easing, Channel = Channel, Commands = Commands, Kind = Kind, Samples = Samples });

    /// <summary>
    /// Re-ease keyframe spans by inserting intermediate samples for the requested easing.
    /// </summary>
    /// <param name="options">Re-ease keyframe spans by inserting intermediate samples for the requested easing.</param>
    /// <returns>The re-eased keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue EaseKeyframes(KeyframeEaseKeyframesOptions options) => Api.EaseKeyframes(new Model.KeyframeEaseKeyframesRequest(options.Channel, options.Commands, options.Easing, options.Kind, options.Samples)).Value;

    /// <summary>
    /// Collapse a keyframe channel to a constant value using the chosen mode.
    /// </summary>
    /// <returns>The flattened keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Flatten() =>
        Flatten(new KeyframeFlattenOptions {  });

    /// <summary>
    /// Collapse a keyframe channel to a constant value using the chosen mode.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <returns>The flattened keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Flatten(Model.ChannelAxis? Axis) =>
        Flatten(new KeyframeFlattenOptions { Axis = Axis });

    /// <summary>
    /// Collapse a keyframe channel to a constant value using the chosen mode.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <returns>The flattened keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Flatten(Model.ChannelAxis? Axis, Model.Channel2d Channel) =>
        Flatten(new KeyframeFlattenOptions { Axis = Axis, Channel = Channel });

    /// <summary>
    /// Collapse a keyframe channel to a constant value using the chosen mode.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <returns>The flattened keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Flatten(Model.ChannelAxis? Axis, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands) =>
        Flatten(new KeyframeFlattenOptions { Axis = Axis, Channel = Channel, Commands = Commands });

    /// <summary>
    /// Collapse a keyframe channel to a constant value using the chosen mode.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <returns>The flattened keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Flatten(Model.ChannelAxis? Axis, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind) =>
        Flatten(new KeyframeFlattenOptions { Axis = Axis, Channel = Channel, Commands = Commands, Kind = Kind });

    /// <summary>
    /// Collapse a keyframe channel to a constant value using the chosen mode.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="Mode">The flatten mode.</param>
    /// <returns>The flattened keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Flatten(Model.ChannelAxis? Axis, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind, Model.FlattenMode? Mode) =>
        Flatten(new KeyframeFlattenOptions { Axis = Axis, Channel = Channel, Commands = Commands, Kind = Kind, Mode = Mode });

    /// <summary>
    /// Collapse a keyframe channel to a constant value using the chosen mode.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="Mode">The flatten mode.</param>
    /// <param name="Value">The constant value when `mode` is `value`.</param>
    /// <returns>The flattened keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Flatten(Model.ChannelAxis? Axis, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind, Model.FlattenMode? Mode, double? Value) =>
        Flatten(new KeyframeFlattenOptions { Axis = Axis, Channel = Channel, Commands = Commands, Kind = Kind, Mode = Mode, Value = Value });

    /// <summary>
    /// Collapse a keyframe channel to a constant value using the chosen mode.
    /// </summary>
    /// <param name="options">Collapse a keyframe channel to a constant value using the chosen mode.</param>
    /// <returns>The flattened keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Flatten(KeyframeFlattenOptions options) => Api.Flatten(new Model.KeyframeFlattenRequest(options.Axis, options.Channel, options.Commands, options.Kind, options.Mode, options.Value)).Value;

    /// <summary>
    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    /// </summary>
    /// <returns>The looped keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue LoopKeyframes() =>
        LoopKeyframes(new KeyframeLoopKeyframesOptions {  });

    /// <summary>
    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <returns>The looped keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue LoopKeyframes(Model.Channel2d Channel) =>
        LoopKeyframes(new KeyframeLoopKeyframesOptions { Channel = Channel });

    /// <summary>
    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <returns>The looped keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue LoopKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands) =>
        LoopKeyframes(new KeyframeLoopKeyframesOptions { Channel = Channel, Commands = Commands });

    /// <summary>
    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Count">The repeat count.</param>
    /// <returns>The looped keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue LoopKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Count) =>
        LoopKeyframes(new KeyframeLoopKeyframesOptions { Channel = Channel, Commands = Commands, Count = Count });

    /// <summary>
    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Count">The repeat count.</param>
    /// <param name="End">The range end time.</param>
    /// <returns>The looped keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue LoopKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Count, double? End) =>
        LoopKeyframes(new KeyframeLoopKeyframesOptions { Channel = Channel, Commands = Commands, Count = Count, End = End });

    /// <summary>
    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Count">The repeat count.</param>
    /// <param name="End">The range end time.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <returns>The looped keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue LoopKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Count, double? End, Model.StoryboardCommandKind? Kind) =>
        LoopKeyframes(new KeyframeLoopKeyframesOptions { Channel = Channel, Commands = Commands, Count = Count, End = End, Kind = Kind });

    /// <summary>
    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Count">The repeat count.</param>
    /// <param name="End">The range end time.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="PingPong">Whether repeats ping-pong.</param>
    /// <returns>The looped keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue LoopKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Count, double? End, Model.StoryboardCommandKind? Kind, bool? PingPong) =>
        LoopKeyframes(new KeyframeLoopKeyframesOptions { Channel = Channel, Commands = Commands, Count = Count, End = End, Kind = Kind, PingPong = PingPong });

    /// <summary>
    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Count">The repeat count.</param>
    /// <param name="End">The range end time.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="PingPong">Whether repeats ping-pong.</param>
    /// <param name="Start">The range start time.</param>
    /// <returns>The looped keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue LoopKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Count, double? End, Model.StoryboardCommandKind? Kind, bool? PingPong, double? Start) =>
        LoopKeyframes(new KeyframeLoopKeyframesOptions { Channel = Channel, Commands = Commands, Count = Count, End = End, Kind = Kind, PingPong = PingPong, Start = Start });

    /// <summary>
    /// Repeat a keyframe channel several times, optionally ping-ponging copies.
    /// </summary>
    /// <param name="options">Repeat a keyframe channel several times, optionally ping-ponging copies.</param>
    /// <returns>The looped keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue LoopKeyframes(KeyframeLoopKeyframesOptions options) => Api.LoopKeyframes(new Model.KeyframeLoopKeyframesRequest(options.Channel, options.Commands, options.Count, options.End, options.Kind, options.PingPong, options.Start)).Value;

    /// <summary>
    /// Blend a second keyframe channel into the first by the requested amount.
    /// </summary>
    /// <param name="Other">The second keyframe channel.</param>
    /// <returns>The merged keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue MergeKeyframes(Model.Channel2d Other) =>
        MergeKeyframes(new KeyframeMergeKeyframesOptions { Other = Other });

    /// <summary>
    /// Blend a second keyframe channel into the first by the requested amount.
    /// </summary>
    /// <param name="Other">The second keyframe channel.</param>
    /// <param name="Amount">The merge amount.</param>
    /// <returns>The merged keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue MergeKeyframes(Model.Channel2d Other, double? Amount) =>
        MergeKeyframes(new KeyframeMergeKeyframesOptions { Other = Other, Amount = Amount });

    /// <summary>
    /// Blend a second keyframe channel into the first by the requested amount.
    /// </summary>
    /// <param name="Other">The second keyframe channel.</param>
    /// <param name="Amount">The merge amount.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <returns>The merged keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue MergeKeyframes(Model.Channel2d Other, double? Amount, Model.Channel2d Channel) =>
        MergeKeyframes(new KeyframeMergeKeyframesOptions { Other = Other, Amount = Amount, Channel = Channel });

    /// <summary>
    /// Blend a second keyframe channel into the first by the requested amount.
    /// </summary>
    /// <param name="Other">The second keyframe channel.</param>
    /// <param name="Amount">The merge amount.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <returns>The merged keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue MergeKeyframes(Model.Channel2d Other, double? Amount, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands) =>
        MergeKeyframes(new KeyframeMergeKeyframesOptions { Other = Other, Amount = Amount, Channel = Channel, Commands = Commands });

    /// <summary>
    /// Blend a second keyframe channel into the first by the requested amount.
    /// </summary>
    /// <param name="Other">The second keyframe channel.</param>
    /// <param name="Amount">The merge amount.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <returns>The merged keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue MergeKeyframes(Model.Channel2d Other, double? Amount, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind) =>
        MergeKeyframes(new KeyframeMergeKeyframesOptions { Other = Other, Amount = Amount, Channel = Channel, Commands = Commands, Kind = Kind });

    /// <summary>
    /// Blend a second keyframe channel into the first by the requested amount.
    /// </summary>
    /// <param name="options">Blend a second keyframe channel into the first by the requested amount.</param>
    /// <returns>The merged keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue MergeKeyframes(KeyframeMergeKeyframesOptions options) => Api.MergeKeyframes(new Model.KeyframeMergeKeyframesRequest(options.Amount, options.Channel, options.Commands, options.Kind, options.Other)).Value;

    /// <summary>
    /// Reflect keyframe values about a pivot value.
    /// </summary>
    /// <returns>The mirrored keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Mirror() =>
        Mirror(new KeyframeMirrorOptions {  });

    /// <summary>
    /// Reflect keyframe values about a pivot value.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <returns>The mirrored keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Mirror(Model.ChannelAxis? Axis) =>
        Mirror(new KeyframeMirrorOptions { Axis = Axis });

    /// <summary>
    /// Reflect keyframe values about a pivot value.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <returns>The mirrored keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Mirror(Model.ChannelAxis? Axis, Model.Channel2d Channel) =>
        Mirror(new KeyframeMirrorOptions { Axis = Axis, Channel = Channel });

    /// <summary>
    /// Reflect keyframe values about a pivot value.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <returns>The mirrored keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Mirror(Model.ChannelAxis? Axis, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands) =>
        Mirror(new KeyframeMirrorOptions { Axis = Axis, Channel = Channel, Commands = Commands });

    /// <summary>
    /// Reflect keyframe values about a pivot value.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <returns>The mirrored keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Mirror(Model.ChannelAxis? Axis, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind) =>
        Mirror(new KeyframeMirrorOptions { Axis = Axis, Channel = Channel, Commands = Commands, Kind = Kind });

    /// <summary>
    /// Reflect keyframe values about a pivot value.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="Pivot">The mirror pivot value.</param>
    /// <returns>The mirrored keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Mirror(Model.ChannelAxis? Axis, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind, double? Pivot) =>
        Mirror(new KeyframeMirrorOptions { Axis = Axis, Channel = Channel, Commands = Commands, Kind = Kind, Pivot = Pivot });

    /// <summary>
    /// Reflect keyframe values about a pivot value.
    /// </summary>
    /// <param name="options">Reflect keyframe values about a pivot value.</param>
    /// <returns>The mirrored keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Mirror(KeyframeMirrorOptions options) => Api.Mirror(new Model.KeyframeMirrorRequest(options.Axis, options.Channel, options.Commands, options.Kind, options.Pivot)).Value;

    /// <summary>
    /// Offset keyframe values by a scalar delta or a delta channel.
    /// </summary>
    /// <returns>The offset keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue OffsetKeyframes() =>
        OffsetKeyframes(new KeyframeOffsetKeyframesOptions {  });

    /// <summary>
    /// Offset keyframe values by a scalar delta or a delta channel.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <returns>The offset keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue OffsetKeyframes(Model.Channel2d Channel) =>
        OffsetKeyframes(new KeyframeOffsetKeyframesOptions { Channel = Channel });

    /// <summary>
    /// Offset keyframe values by a scalar delta or a delta channel.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <returns>The offset keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue OffsetKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands) =>
        OffsetKeyframes(new KeyframeOffsetKeyframesOptions { Channel = Channel, Commands = Commands });

    /// <summary>
    /// Offset keyframe values by a scalar delta or a delta channel.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Delta">The offset delta.</param>
    /// <returns>The offset keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue OffsetKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, double? Delta) =>
        OffsetKeyframes(new KeyframeOffsetKeyframesOptions { Channel = Channel, Commands = Commands, Delta = Delta });

    /// <summary>
    /// Offset keyframe values by a scalar delta or a delta channel.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Delta">The offset delta.</param>
    /// <param name="DeltaChannel">A delta channel for offsetting.</param>
    /// <returns>The offset keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue OffsetKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, double? Delta, Model.Channel2d DeltaChannel) =>
        OffsetKeyframes(new KeyframeOffsetKeyframesOptions { Channel = Channel, Commands = Commands, Delta = Delta, DeltaChannel = DeltaChannel });

    /// <summary>
    /// Offset keyframe values by a scalar delta or a delta channel.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Delta">The offset delta.</param>
    /// <param name="DeltaChannel">A delta channel for offsetting.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <returns>The offset keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue OffsetKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, double? Delta, Model.Channel2d DeltaChannel, Model.StoryboardCommandKind? Kind) =>
        OffsetKeyframes(new KeyframeOffsetKeyframesOptions { Channel = Channel, Commands = Commands, Delta = Delta, DeltaChannel = DeltaChannel, Kind = Kind });

    /// <summary>
    /// Offset keyframe values by a scalar delta or a delta channel.
    /// </summary>
    /// <param name="options">Offset keyframe values by a scalar delta or a delta channel.</param>
    /// <returns>The offset keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue OffsetKeyframes(KeyframeOffsetKeyframesOptions options) => Api.OffsetKeyframes(new Model.KeyframeOffsetKeyframesRequest(options.Channel, options.Commands, options.Delta, options.DeltaChannel, options.Kind)).Value;

    /// <summary>
    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    /// </summary>
    /// <returns>The generated pulse channel</returns>
    public static Model.Channel2d Pulse() =>
        Pulse(new KeyframePulseOptions {  });

    /// <summary>
    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    /// </summary>
    /// <param name="Amplitude">The pulse amplitude.</param>
    /// <returns>The generated pulse channel</returns>
    public static Model.Channel2d Pulse(double? Amplitude) =>
        Pulse(new KeyframePulseOptions { Amplitude = Amplitude });

    /// <summary>
    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    /// </summary>
    /// <param name="Amplitude">The pulse amplitude.</param>
    /// <param name="Base">The pulse base value.</param>
    /// <returns>The generated pulse channel</returns>
    public static Model.Channel2d Pulse(double? Amplitude, double? Base) =>
        Pulse(new KeyframePulseOptions { Amplitude = Amplitude, Base = Base });

    /// <summary>
    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    /// </summary>
    /// <param name="Amplitude">The pulse amplitude.</param>
    /// <param name="Base">The pulse base value.</param>
    /// <param name="Duration">The pulse duration.</param>
    /// <returns>The generated pulse channel</returns>
    public static Model.Channel2d Pulse(double? Amplitude, double? Base, double? Duration) =>
        Pulse(new KeyframePulseOptions { Amplitude = Amplitude, Base = Base, Duration = Duration });

    /// <summary>
    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    /// </summary>
    /// <param name="Amplitude">The pulse amplitude.</param>
    /// <param name="Base">The pulse base value.</param>
    /// <param name="Duration">The pulse duration.</param>
    /// <param name="Frequency">The pulse frequency.</param>
    /// <returns>The generated pulse channel</returns>
    public static Model.Channel2d Pulse(double? Amplitude, double? Base, double? Duration, double? Frequency) =>
        Pulse(new KeyframePulseOptions { Amplitude = Amplitude, Base = Base, Duration = Duration, Frequency = Frequency });

    /// <summary>
    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    /// </summary>
    /// <param name="Amplitude">The pulse amplitude.</param>
    /// <param name="Base">The pulse base value.</param>
    /// <param name="Duration">The pulse duration.</param>
    /// <param name="Frequency">The pulse frequency.</param>
    /// <param name="Phase">The pulse phase.</param>
    /// <returns>The generated pulse channel</returns>
    public static Model.Channel2d Pulse(double? Amplitude, double? Base, double? Duration, double? Frequency, double? Phase) =>
        Pulse(new KeyframePulseOptions { Amplitude = Amplitude, Base = Base, Duration = Duration, Frequency = Frequency, Phase = Phase });

    /// <summary>
    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    /// </summary>
    /// <param name="Amplitude">The pulse amplitude.</param>
    /// <param name="Base">The pulse base value.</param>
    /// <param name="Duration">The pulse duration.</param>
    /// <param name="Frequency">The pulse frequency.</param>
    /// <param name="Phase">The pulse phase.</param>
    /// <param name="Step">The sample step.</param>
    /// <returns>The generated pulse channel</returns>
    public static Model.Channel2d Pulse(double? Amplitude, double? Base, double? Duration, double? Frequency, double? Phase, double? Step) =>
        Pulse(new KeyframePulseOptions { Amplitude = Amplitude, Base = Base, Duration = Duration, Frequency = Frequency, Phase = Phase, Step = Step });

    /// <summary>
    /// Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
    /// </summary>
    /// <param name="options">Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.</param>
    /// <returns>The generated pulse channel</returns>
    public static Model.Channel2d Pulse(KeyframePulseOptions options) => Api.Pulse(new Model.KeyframePulseRequest(options.Amplitude, options.Base, options.Duration, options.Frequency, options.Phase, options.Step)).Value;

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <returns>The randomized keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Randomize() =>
        Randomize(new KeyframeRandomizeOptions {  });

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <returns>The randomized keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Randomize(Model.ChannelAxis? Axis) =>
        Randomize(new KeyframeRandomizeOptions { Axis = Axis });

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <returns>The randomized keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Randomize(Model.ChannelAxis? Axis, Model.Channel2d Channel) =>
        Randomize(new KeyframeRandomizeOptions { Axis = Axis, Channel = Channel });

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <returns>The randomized keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Randomize(Model.ChannelAxis? Axis, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands) =>
        Randomize(new KeyframeRandomizeOptions { Axis = Axis, Channel = Channel, Commands = Commands });

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <returns>The randomized keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Randomize(Model.ChannelAxis? Axis, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind) =>
        Randomize(new KeyframeRandomizeOptions { Axis = Axis, Channel = Channel, Commands = Commands, Kind = Kind });

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="Max">The randomization maximum.</param>
    /// <returns>The randomized keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Randomize(Model.ChannelAxis? Axis, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind, double? Max) =>
        Randomize(new KeyframeRandomizeOptions { Axis = Axis, Channel = Channel, Commands = Commands, Kind = Kind, Max = Max });

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="Max">The randomization maximum.</param>
    /// <param name="Min">The randomization minimum.</param>
    /// <returns>The randomized keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Randomize(Model.ChannelAxis? Axis, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind, double? Max, double? Min) =>
        Randomize(new KeyframeRandomizeOptions { Axis = Axis, Channel = Channel, Commands = Commands, Kind = Kind, Max = Max, Min = Min });

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="Max">The randomization maximum.</param>
    /// <param name="Min">The randomization minimum.</param>
    /// <param name="Seed">The deterministic randomization seed.</param>
    /// <returns>The randomized keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Randomize(Model.ChannelAxis? Axis, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind, double? Max, double? Min, int? Seed) =>
        Randomize(new KeyframeRandomizeOptions { Axis = Axis, Channel = Channel, Commands = Commands, Kind = Kind, Max = Max, Min = Min, Seed = Seed });

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <param name="Axis">The channel axis.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="Max">The randomization maximum.</param>
    /// <param name="Min">The randomization minimum.</param>
    /// <param name="Seed">The deterministic randomization seed.</param>
    /// <param name="Step">The sample step.</param>
    /// <returns>The randomized keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Randomize(Model.ChannelAxis? Axis, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind, double? Max, double? Min, int? Seed, double? Step) =>
        Randomize(new KeyframeRandomizeOptions { Axis = Axis, Channel = Channel, Commands = Commands, Kind = Kind, Max = Max, Min = Min, Seed = Seed, Step = Step });

    /// <summary>
    /// Add seeded jitter to keyframe values within the requested range and step.
    /// </summary>
    /// <param name="options">Add seeded jitter to keyframe values within the requested range and step.</param>
    /// <returns>The randomized keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue Randomize(KeyframeRandomizeOptions options) => Api.Randomize(new Model.KeyframeRandomizeRequest(options.Axis, options.Channel, options.Commands, options.Kind, options.Max, options.Min, options.Seed, options.Step)).Value;

    /// <summary>
    /// Repeat a keyframe channel several times across a time span.
    /// </summary>
    /// <returns>The repeated keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue RepeatKeyframes() =>
        RepeatKeyframes(new KeyframeRepeatKeyframesOptions {  });

    /// <summary>
    /// Repeat a keyframe channel several times across a time span.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <returns>The repeated keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue RepeatKeyframes(Model.Channel2d Channel) =>
        RepeatKeyframes(new KeyframeRepeatKeyframesOptions { Channel = Channel });

    /// <summary>
    /// Repeat a keyframe channel several times across a time span.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <returns>The repeated keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue RepeatKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands) =>
        RepeatKeyframes(new KeyframeRepeatKeyframesOptions { Channel = Channel, Commands = Commands });

    /// <summary>
    /// Repeat a keyframe channel several times across a time span.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Count">The repeat count.</param>
    /// <returns>The repeated keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue RepeatKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Count) =>
        RepeatKeyframes(new KeyframeRepeatKeyframesOptions { Channel = Channel, Commands = Commands, Count = Count });

    /// <summary>
    /// Repeat a keyframe channel several times across a time span.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Count">The repeat count.</param>
    /// <param name="End">The range end time.</param>
    /// <returns>The repeated keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue RepeatKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Count, double? End) =>
        RepeatKeyframes(new KeyframeRepeatKeyframesOptions { Channel = Channel, Commands = Commands, Count = Count, End = End });

    /// <summary>
    /// Repeat a keyframe channel several times across a time span.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Count">The repeat count.</param>
    /// <param name="End">The range end time.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <returns>The repeated keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue RepeatKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Count, double? End, Model.StoryboardCommandKind? Kind) =>
        RepeatKeyframes(new KeyframeRepeatKeyframesOptions { Channel = Channel, Commands = Commands, Count = Count, End = End, Kind = Kind });

    /// <summary>
    /// Repeat a keyframe channel several times across a time span.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Count">The repeat count.</param>
    /// <param name="End">The range end time.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="PingPong">Whether repeats ping-pong.</param>
    /// <returns>The repeated keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue RepeatKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Count, double? End, Model.StoryboardCommandKind? Kind, bool? PingPong) =>
        RepeatKeyframes(new KeyframeRepeatKeyframesOptions { Channel = Channel, Commands = Commands, Count = Count, End = End, Kind = Kind, PingPong = PingPong });

    /// <summary>
    /// Repeat a keyframe channel several times across a time span.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Count">The repeat count.</param>
    /// <param name="End">The range end time.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="PingPong">Whether repeats ping-pong.</param>
    /// <param name="Start">The range start time.</param>
    /// <returns>The repeated keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue RepeatKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Count, double? End, Model.StoryboardCommandKind? Kind, bool? PingPong, double? Start) =>
        RepeatKeyframes(new KeyframeRepeatKeyframesOptions { Channel = Channel, Commands = Commands, Count = Count, End = End, Kind = Kind, PingPong = PingPong, Start = Start });

    /// <summary>
    /// Repeat a keyframe channel several times across a time span.
    /// </summary>
    /// <param name="options">Repeat a keyframe channel several times across a time span.</param>
    /// <returns>The repeated keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue RepeatKeyframes(KeyframeRepeatKeyframesOptions options) => Api.RepeatKeyframes(new Model.KeyframeRepeatKeyframesRequest(options.Channel, options.Commands, options.Count, options.End, options.Kind, options.PingPong, options.Start)).Value;

    /// <summary>
    /// Resample a keyframe channel to a fixed time step or sample count.
    /// </summary>
    /// <returns>The resampled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ResampleKeyframes() =>
        ResampleKeyframes(new KeyframeResampleKeyframesOptions {  });

    /// <summary>
    /// Resample a keyframe channel to a fixed time step or sample count.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <returns>The resampled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ResampleKeyframes(Model.Channel2d Channel) =>
        ResampleKeyframes(new KeyframeResampleKeyframesOptions { Channel = Channel });

    /// <summary>
    /// Resample a keyframe channel to a fixed time step or sample count.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <returns>The resampled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ResampleKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands) =>
        ResampleKeyframes(new KeyframeResampleKeyframesOptions { Channel = Channel, Commands = Commands });

    /// <summary>
    /// Resample a keyframe channel to a fixed time step or sample count.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Count">The sample count.</param>
    /// <returns>The resampled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ResampleKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Count) =>
        ResampleKeyframes(new KeyframeResampleKeyframesOptions { Channel = Channel, Commands = Commands, Count = Count });

    /// <summary>
    /// Resample a keyframe channel to a fixed time step or sample count.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Count">The sample count.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <returns>The resampled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ResampleKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Count, Model.StoryboardCommandKind? Kind) =>
        ResampleKeyframes(new KeyframeResampleKeyframesOptions { Channel = Channel, Commands = Commands, Count = Count, Kind = Kind });

    /// <summary>
    /// Resample a keyframe channel to a fixed time step or sample count.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Count">The sample count.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="Step">The sample step.</param>
    /// <returns>The resampled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ResampleKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Count, Model.StoryboardCommandKind? Kind, double? Step) =>
        ResampleKeyframes(new KeyframeResampleKeyframesOptions { Channel = Channel, Commands = Commands, Count = Count, Kind = Kind, Step = Step });

    /// <summary>
    /// Resample a keyframe channel to a fixed time step or sample count.
    /// </summary>
    /// <param name="options">Resample a keyframe channel to a fixed time step or sample count.</param>
    /// <returns>The resampled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ResampleKeyframes(KeyframeResampleKeyframesOptions options) => Api.ResampleKeyframes(new Model.KeyframeResampleKeyframesRequest(options.Channel, options.Commands, options.Count, options.Kind, options.Step)).Value;

    /// <summary>
    /// Reverse keyframe timing within a time range while preserving values.
    /// </summary>
    /// <returns>The reversed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ReverseKeyframes() =>
        ReverseKeyframes(new KeyframeReverseKeyframesOptions {  });

    /// <summary>
    /// Reverse keyframe timing within a time range while preserving values.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <returns>The reversed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ReverseKeyframes(Model.Channel2d Channel) =>
        ReverseKeyframes(new KeyframeReverseKeyframesOptions { Channel = Channel });

    /// <summary>
    /// Reverse keyframe timing within a time range while preserving values.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <returns>The reversed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ReverseKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands) =>
        ReverseKeyframes(new KeyframeReverseKeyframesOptions { Channel = Channel, Commands = Commands });

    /// <summary>
    /// Reverse keyframe timing within a time range while preserving values.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="End">The range end time.</param>
    /// <returns>The reversed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ReverseKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, double? End) =>
        ReverseKeyframes(new KeyframeReverseKeyframesOptions { Channel = Channel, Commands = Commands, End = End });

    /// <summary>
    /// Reverse keyframe timing within a time range while preserving values.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="End">The range end time.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <returns>The reversed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ReverseKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, double? End, Model.StoryboardCommandKind? Kind) =>
        ReverseKeyframes(new KeyframeReverseKeyframesOptions { Channel = Channel, Commands = Commands, End = End, Kind = Kind });

    /// <summary>
    /// Reverse keyframe timing within a time range while preserving values.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="End">The range end time.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="Start">The range start time.</param>
    /// <returns>The reversed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ReverseKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, double? End, Model.StoryboardCommandKind? Kind, double? Start) =>
        ReverseKeyframes(new KeyframeReverseKeyframesOptions { Channel = Channel, Commands = Commands, End = End, Kind = Kind, Start = Start });

    /// <summary>
    /// Reverse keyframe timing within a time range while preserving values.
    /// </summary>
    /// <param name="options">Reverse keyframe timing within a time range while preserving values.</param>
    /// <returns>The reversed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ReverseKeyframes(KeyframeReverseKeyframesOptions options) => Api.ReverseKeyframes(new Model.KeyframeReverseKeyframesRequest(options.Channel, options.Commands, options.End, options.Kind, options.Start)).Value;

    /// <summary>
    /// Multiply keyframe values by a scaling factor.
    /// </summary>
    /// <param name="Factor">The scaling factor.</param>
    /// <returns>The scaled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ScaleKeyframes(double Factor) =>
        ScaleKeyframes(new KeyframeScaleKeyframesOptions { Factor = Factor });

    /// <summary>
    /// Multiply keyframe values by a scaling factor.
    /// </summary>
    /// <param name="Factor">The scaling factor.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <returns>The scaled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ScaleKeyframes(double Factor, Model.Channel2d Channel) =>
        ScaleKeyframes(new KeyframeScaleKeyframesOptions { Factor = Factor, Channel = Channel });

    /// <summary>
    /// Multiply keyframe values by a scaling factor.
    /// </summary>
    /// <param name="Factor">The scaling factor.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <returns>The scaled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ScaleKeyframes(double Factor, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands) =>
        ScaleKeyframes(new KeyframeScaleKeyframesOptions { Factor = Factor, Channel = Channel, Commands = Commands });

    /// <summary>
    /// Multiply keyframe values by a scaling factor.
    /// </summary>
    /// <param name="Factor">The scaling factor.</param>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <returns>The scaled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ScaleKeyframes(double Factor, Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind) =>
        ScaleKeyframes(new KeyframeScaleKeyframesOptions { Factor = Factor, Channel = Channel, Commands = Commands, Kind = Kind });

    /// <summary>
    /// Multiply keyframe values by a scaling factor.
    /// </summary>
    /// <param name="options">Multiply keyframe values by a scaling factor.</param>
    /// <returns>The scaled keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue ScaleKeyframes(KeyframeScaleKeyframesOptions options) => Api.ScaleKeyframes(new Model.KeyframeScaleKeyframesRequest(options.Channel, options.Commands, options.Factor, options.Kind)).Value;

    /// <summary>
    /// Generate seeded scattered 3D points around a center with a spread.
    /// </summary>
    /// <returns>The seeded scattered 3D points</returns>
    public static List<Model.Vector3> Scatter() =>
        Scatter(new KeyframeScatterOptions {  });

    /// <summary>
    /// Generate seeded scattered 3D points around a center with a spread.
    /// </summary>
    /// <param name="Count">The point count.</param>
    /// <returns>The seeded scattered 3D points</returns>
    public static List<Model.Vector3> Scatter(int? Count) =>
        Scatter(new KeyframeScatterOptions { Count = Count });

    /// <summary>
    /// Generate seeded scattered 3D points around a center with a spread.
    /// </summary>
    /// <param name="Count">The point count.</param>
    /// <param name="Max">The maximum corner.</param>
    /// <returns>The seeded scattered 3D points</returns>
    public static List<Model.Vector3> Scatter(int? Count, Model.Vector4 Max) =>
        Scatter(new KeyframeScatterOptions { Count = Count, Max = Max });

    /// <summary>
    /// Generate seeded scattered 3D points around a center with a spread.
    /// </summary>
    /// <param name="Count">The point count.</param>
    /// <param name="Max">The maximum corner.</param>
    /// <param name="Min">The minimum corner.</param>
    /// <returns>The seeded scattered 3D points</returns>
    public static List<Model.Vector3> Scatter(int? Count, Model.Vector4 Max, Model.Vector4 Min) =>
        Scatter(new KeyframeScatterOptions { Count = Count, Max = Max, Min = Min });

    /// <summary>
    /// Generate seeded scattered 3D points around a center with a spread.
    /// </summary>
    /// <param name="Count">The point count.</param>
    /// <param name="Max">The maximum corner.</param>
    /// <param name="Min">The minimum corner.</param>
    /// <param name="Seed">The deterministic randomization seed.</param>
    /// <returns>The seeded scattered 3D points</returns>
    public static List<Model.Vector3> Scatter(int? Count, Model.Vector4 Max, Model.Vector4 Min, int? Seed) =>
        Scatter(new KeyframeScatterOptions { Count = Count, Max = Max, Min = Min, Seed = Seed });

    /// <summary>
    /// Generate seeded scattered 3D points around a center with a spread.
    /// </summary>
    /// <param name="Count">The point count.</param>
    /// <param name="Max">The maximum corner.</param>
    /// <param name="Min">The minimum corner.</param>
    /// <param name="Seed">The deterministic randomization seed.</param>
    /// <param name="Spread">The scatter spread.</param>
    /// <returns>The seeded scattered 3D points</returns>
    public static List<Model.Vector3> Scatter(int? Count, Model.Vector4 Max, Model.Vector4 Min, int? Seed, double? Spread) =>
        Scatter(new KeyframeScatterOptions { Count = Count, Max = Max, Min = Min, Seed = Seed, Spread = Spread });

    /// <summary>
    /// Generate seeded scattered 3D points around a center with a spread.
    /// </summary>
    /// <param name="options">Generate seeded scattered 3D points around a center with a spread.</param>
    /// <returns>The seeded scattered 3D points</returns>
    public static List<Model.Vector3> Scatter(KeyframeScatterOptions options) => Api.Scatter(new Model.KeyframeScatterRequest(options.Count, options.Max, options.Min, options.Seed, options.Spread)).Value;

    /// <summary>
    /// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
    /// </summary>
    /// <returns>The simplified keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SimplifyKeyframes() =>
        SimplifyKeyframes(new KeyframeSimplifyKeyframesOptions {  });

    /// <summary>
    /// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <returns>The simplified keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SimplifyKeyframes(Model.Channel2d Channel) =>
        SimplifyKeyframes(new KeyframeSimplifyKeyframesOptions { Channel = Channel });

    /// <summary>
    /// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <returns>The simplified keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SimplifyKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands) =>
        SimplifyKeyframes(new KeyframeSimplifyKeyframesOptions { Channel = Channel, Commands = Commands });

    /// <summary>
    /// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Decimals">The decimal precision.</param>
    /// <returns>The simplified keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SimplifyKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Decimals) =>
        SimplifyKeyframes(new KeyframeSimplifyKeyframesOptions { Channel = Channel, Commands = Commands, Decimals = Decimals });

    /// <summary>
    /// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Decimals">The decimal precision.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <returns>The simplified keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SimplifyKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Decimals, Model.StoryboardCommandKind? Kind) =>
        SimplifyKeyframes(new KeyframeSimplifyKeyframesOptions { Channel = Channel, Commands = Commands, Decimals = Decimals, Kind = Kind });

    /// <summary>
    /// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Decimals">The decimal precision.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="Tolerance">The simplification tolerance.</param>
    /// <returns>The simplified keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SimplifyKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, int? Decimals, Model.StoryboardCommandKind? Kind, double? Tolerance) =>
        SimplifyKeyframes(new KeyframeSimplifyKeyframesOptions { Channel = Channel, Commands = Commands, Decimals = Decimals, Kind = Kind, Tolerance = Tolerance });

    /// <summary>
    /// Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
    /// </summary>
    /// <param name="options">Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.</param>
    /// <returns>The simplified keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SimplifyKeyframes(KeyframeSimplifyKeyframesOptions options) => Api.SimplifyKeyframes(new Model.KeyframeSimplifyKeyframesRequest(options.Channel, options.Commands, options.Decimals, options.Kind, options.Tolerance)).Value;

    /// <summary>
    /// Smooth keyframe values with a moving-average window.
    /// </summary>
    /// <returns>The smoothed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SmoothKeyframes() =>
        SmoothKeyframes(new KeyframeSmoothKeyframesOptions {  });

    /// <summary>
    /// Smooth keyframe values with a moving-average window.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <returns>The smoothed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SmoothKeyframes(Model.Channel2d Channel) =>
        SmoothKeyframes(new KeyframeSmoothKeyframesOptions { Channel = Channel });

    /// <summary>
    /// Smooth keyframe values with a moving-average window.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <returns>The smoothed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SmoothKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands) =>
        SmoothKeyframes(new KeyframeSmoothKeyframesOptions { Channel = Channel, Commands = Commands });

    /// <summary>
    /// Smooth keyframe values with a moving-average window.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <returns>The smoothed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SmoothKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind) =>
        SmoothKeyframes(new KeyframeSmoothKeyframesOptions { Channel = Channel, Commands = Commands, Kind = Kind });

    /// <summary>
    /// Smooth keyframe values with a moving-average window.
    /// </summary>
    /// <param name="Channel">The keyframe channel to transform.</param>
    /// <param name="Commands">A command list to transform through its keyframe channel.</param>
    /// <param name="Kind">The command kind for command-based transforms.</param>
    /// <param name="Window">The smoothing window size.</param>
    /// <returns>The smoothed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SmoothKeyframes(Model.Channel2d Channel, List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind, int? Window) =>
        SmoothKeyframes(new KeyframeSmoothKeyframesOptions { Channel = Channel, Commands = Commands, Kind = Kind, Window = Window });

    /// <summary>
    /// Smooth keyframe values with a moving-average window.
    /// </summary>
    /// <param name="options">Smooth keyframe values with a moving-average window.</param>
    /// <returns>The smoothed keyframe channel or command list</returns>
    public static Model.KeyframeTransformValue SmoothKeyframes(KeyframeSmoothKeyframesOptions options) => Api.SmoothKeyframes(new Model.KeyframeSmoothKeyframesRequest(options.Channel, options.Commands, options.Kind, options.Window)).Value;

    /// <summary>
    /// Return the stagger offset for an element index and step.
    /// </summary>
    /// <param name="Index">The stagger index.</param>
    /// <param name="Step">The stagger step.</param>
    /// <returns>The stagger offset in milliseconds</returns>
    public static double Stagger(int Index, double Step) =>
        Stagger(new KeyframeStaggerOptions { Index = Index, Step = Step });

    /// <summary>
    /// Return the stagger offset for an element index and step.
    /// </summary>
    /// <param name="options">Return the stagger offset for an element index and step.</param>
    /// <returns>The stagger offset in milliseconds</returns>
    public static double Stagger(KeyframeStaggerOptions options) => Api.Stagger(new Model.KeyframeStaggerRequest(options.Index, options.Step)).Value;
}
