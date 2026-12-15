#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Core;

/// <summary>
/// The abstract OsbClient `Command` base client.
/// </summary>
public abstract class Command : IDisposable
{
    private readonly CommandAPI api;

    /// <summary>
    /// Creates a new abstract `Command` base client.
    /// </summary>
    protected Command(CommandAPI api)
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
    /// Snap command times to a beat grid and quantize scalar values to a step.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <returns>The command list aligned to the beat grid and value step</returns>
    public List<Model.StoryboardCommand> AlignCommands(List<Model.StoryboardCommand> Commands) =>
        this.AlignCommands(new CommandAlignCommandsOptions { Commands = Commands });

    /// <summary>
    /// Snap command times to a beat grid and quantize scalar values to a step.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Beat">The beat duration.</param>
    /// <returns>The command list aligned to the beat grid and value step</returns>
    public List<Model.StoryboardCommand> AlignCommands(List<Model.StoryboardCommand> Commands, double? Beat) =>
        this.AlignCommands(new CommandAlignCommandsOptions { Commands = Commands, Beat = Beat });

    /// <summary>
    /// Snap command times to a beat grid and quantize scalar values to a step.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Beat">The beat duration.</param>
    /// <param name="Offset">The alignment offset.</param>
    /// <returns>The command list aligned to the beat grid and value step</returns>
    public List<Model.StoryboardCommand> AlignCommands(List<Model.StoryboardCommand> Commands, double? Beat, double? Offset) =>
        this.AlignCommands(new CommandAlignCommandsOptions { Commands = Commands, Beat = Beat, Offset = Offset });

    /// <summary>
    /// Snap command times to a beat grid and quantize scalar values to a step.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Beat">The beat duration.</param>
    /// <param name="Offset">The alignment offset.</param>
    /// <param name="Subdivision">The alignment subdivision.</param>
    /// <returns>The command list aligned to the beat grid and value step</returns>
    public List<Model.StoryboardCommand> AlignCommands(List<Model.StoryboardCommand> Commands, double? Beat, double? Offset, int? Subdivision) =>
        this.AlignCommands(new CommandAlignCommandsOptions { Commands = Commands, Beat = Beat, Offset = Offset, Subdivision = Subdivision });

    /// <summary>
    /// Snap command times to a beat grid and quantize scalar values to a step.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Beat">The beat duration.</param>
    /// <param name="Offset">The alignment offset.</param>
    /// <param name="Subdivision">The alignment subdivision.</param>
    /// <param name="ValueStep">The value quantization step.</param>
    /// <returns>The command list aligned to the beat grid and value step</returns>
    public List<Model.StoryboardCommand> AlignCommands(List<Model.StoryboardCommand> Commands, double? Beat, double? Offset, int? Subdivision, double? ValueStep) =>
        this.AlignCommands(new CommandAlignCommandsOptions { Commands = Commands, Beat = Beat, Offset = Offset, Subdivision = Subdivision, ValueStep = ValueStep });

    /// <summary>
    /// Snap command times to a beat grid and quantize scalar values to a step.
    /// </summary>
    /// <param name="options">Snap command times to a beat grid and quantize scalar values to a step.</param>
    /// <returns>The command list aligned to the beat grid and value step</returns>
    public List<Model.StoryboardCommand> AlignCommands(CommandAlignCommandsOptions options) => api.AlignCommands(new Model.CommandAlignCommandsRequest(options.Beat, options.Commands, options.Offset, options.Subdivision, options.ValueStep)).Value;

    /// <summary>
    /// Re-ease command spans using a cubic-bezier control curve.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Kind">The command kind.</param>
    /// <param name="X1">The cubic-bezier x1 control point.</param>
    /// <param name="X2">The cubic-bezier x2 control point.</param>
    /// <param name="Y1">The cubic-bezier y1 control point.</param>
    /// <param name="Y2">The cubic-bezier y2 control point.</param>
    /// <returns>The command list re-eased with the cubic-bezier curve</returns>
    public List<Model.StoryboardCommand> ApplyBezier(List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind Kind, double X1, double X2, double Y1, double Y2) =>
        this.ApplyBezier(new CommandApplyBezierOptions { Commands = Commands, Kind = Kind, X1 = X1, X2 = X2, Y1 = Y1, Y2 = Y2 });

    /// <summary>
    /// Re-ease command spans using a cubic-bezier control curve.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Kind">The command kind.</param>
    /// <param name="X1">The cubic-bezier x1 control point.</param>
    /// <param name="X2">The cubic-bezier x2 control point.</param>
    /// <param name="Y1">The cubic-bezier y1 control point.</param>
    /// <param name="Y2">The cubic-bezier y2 control point.</param>
    /// <param name="Samples">The sample count.</param>
    /// <returns>The command list re-eased with the cubic-bezier curve</returns>
    public List<Model.StoryboardCommand> ApplyBezier(List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind Kind, double X1, double X2, double Y1, double Y2, int? Samples) =>
        this.ApplyBezier(new CommandApplyBezierOptions { Commands = Commands, Kind = Kind, X1 = X1, X2 = X2, Y1 = Y1, Y2 = Y2, Samples = Samples });

    /// <summary>
    /// Re-ease command spans using a cubic-bezier control curve.
    /// </summary>
    /// <param name="options">Re-ease command spans using a cubic-bezier control curve.</param>
    /// <returns>The command list re-eased with the cubic-bezier curve</returns>
    public List<Model.StoryboardCommand> ApplyBezier(CommandApplyBezierOptions options) => api.ApplyBezier(new Model.CommandApplyBezierRequest(options.Commands, options.Kind, options.Samples, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Re-ease command spans using the requested easing function.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Kind">The command kind.</param>
    /// <returns>The command list re-eased across the requested spans</returns>
    public List<Model.StoryboardCommand> ApplyEasing(List<Model.StoryboardCommand> Commands, Model.Easing Easing, Model.StoryboardCommandKind Kind) =>
        this.ApplyEasing(new CommandApplyEasingOptions { Commands = Commands, Easing = Easing, Kind = Kind });

    /// <summary>
    /// Re-ease command spans using the requested easing function.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Easing">The easing function.</param>
    /// <param name="Kind">The command kind.</param>
    /// <param name="Samples">The sample count.</param>
    /// <returns>The command list re-eased across the requested spans</returns>
    public List<Model.StoryboardCommand> ApplyEasing(List<Model.StoryboardCommand> Commands, Model.Easing Easing, Model.StoryboardCommandKind Kind, int? Samples) =>
        this.ApplyEasing(new CommandApplyEasingOptions { Commands = Commands, Easing = Easing, Kind = Kind, Samples = Samples });

    /// <summary>
    /// Re-ease command spans using the requested easing function.
    /// </summary>
    /// <param name="options">Re-ease command spans using the requested easing function.</param>
    /// <returns>The command list re-eased across the requested spans</returns>
    public List<Model.StoryboardCommand> ApplyEasing(CommandApplyEasingOptions options) => api.ApplyEasing(new Model.CommandApplyEasingRequest(options.Commands, options.Easing, options.Kind, options.Samples)).Value;

    /// <summary>
    /// Dispatch a raw storyboard command helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The transformed command list</returns>
    public List<Model.StoryboardCommand> Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a raw storyboard command helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The transformed command list</returns>
    public List<Model.StoryboardCommand> Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a raw storyboard command helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The transformed command list</returns>
    public List<Model.StoryboardCommand> Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Clone a command set several times, shifting each copy by an offset in milliseconds.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <returns>The command list with duplicated copies appended</returns>
    public List<Model.StoryboardCommand> DuplicateCommands(List<Model.StoryboardCommand> Commands) =>
        this.DuplicateCommands(new CommandDuplicateCommandsOptions { Commands = Commands });

    /// <summary>
    /// Clone a command set several times, shifting each copy by an offset in milliseconds.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Count">The duplication count.</param>
    /// <returns>The command list with duplicated copies appended</returns>
    public List<Model.StoryboardCommand> DuplicateCommands(List<Model.StoryboardCommand> Commands, int? Count) =>
        this.DuplicateCommands(new CommandDuplicateCommandsOptions { Commands = Commands, Count = Count });

    /// <summary>
    /// Clone a command set several times, shifting each copy by an offset in milliseconds.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Count">The duplication count.</param>
    /// <param name="Offset">The duplication time offset.</param>
    /// <returns>The command list with duplicated copies appended</returns>
    public List<Model.StoryboardCommand> DuplicateCommands(List<Model.StoryboardCommand> Commands, int? Count, double? Offset) =>
        this.DuplicateCommands(new CommandDuplicateCommandsOptions { Commands = Commands, Count = Count, Offset = Offset });

    /// <summary>
    /// Clone a command set several times, shifting each copy by an offset in milliseconds.
    /// </summary>
    /// <param name="options">Clone a command set several times, shifting each copy by an offset in milliseconds.</param>
    /// <returns>The command list with duplicated copies appended</returns>
    public List<Model.StoryboardCommand> DuplicateCommands(CommandDuplicateCommandsOptions options) => api.DuplicateCommands(new Model.CommandDuplicateCommandsRequest(options.Commands, options.Count, options.Offset)).Value;

    /// <summary>
    /// Keep only commands matching the kind or time range.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <returns>The command list after filtering matches</returns>
    public List<Model.StoryboardCommand> FilterCommands(List<Model.StoryboardCommand> Commands) =>
        this.FilterCommands(new CommandFilterCommandsOptions { Commands = Commands });

    /// <summary>
    /// Keep only commands matching the kind or time range.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="End">The range end.</param>
    /// <returns>The command list after filtering matches</returns>
    public List<Model.StoryboardCommand> FilterCommands(List<Model.StoryboardCommand> Commands, double? End) =>
        this.FilterCommands(new CommandFilterCommandsOptions { Commands = Commands, End = End });

    /// <summary>
    /// Keep only commands matching the kind or time range.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="End">The range end.</param>
    /// <param name="Kind">A command kind filter.</param>
    /// <returns>The command list after filtering matches</returns>
    public List<Model.StoryboardCommand> FilterCommands(List<Model.StoryboardCommand> Commands, double? End, Model.StoryboardCommandKind? Kind) =>
        this.FilterCommands(new CommandFilterCommandsOptions { Commands = Commands, End = End, Kind = Kind });

    /// <summary>
    /// Keep only commands matching the kind or time range.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="End">The range end.</param>
    /// <param name="Kind">A command kind filter.</param>
    /// <param name="Start">The range start.</param>
    /// <returns>The command list after filtering matches</returns>
    public List<Model.StoryboardCommand> FilterCommands(List<Model.StoryboardCommand> Commands, double? End, Model.StoryboardCommandKind? Kind, double? Start) =>
        this.FilterCommands(new CommandFilterCommandsOptions { Commands = Commands, End = End, Kind = Kind, Start = Start });

    /// <summary>
    /// Keep only commands matching the kind or time range.
    /// </summary>
    /// <param name="options">Keep only commands matching the kind or time range.</param>
    /// <returns>The command list after filtering matches</returns>
    public List<Model.StoryboardCommand> FilterCommands(CommandFilterCommandsOptions options) => api.FilterCommands(new Model.CommandFilterCommandsRequest(options.Commands, options.End, options.Kind, options.Start)).Value;

    /// <summary>
    /// Collapse commands to a single constant span using the chosen flatten mode.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <returns>The commands flattened to a constant value or mode</returns>
    public List<Model.StoryboardCommand> FlattenCommands(List<Model.StoryboardCommand> Commands) =>
        this.FlattenCommands(new CommandFlattenCommandsOptions { Commands = Commands });

    /// <summary>
    /// Collapse commands to a single constant span using the chosen flatten mode.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Kind">A command kind filter.</param>
    /// <returns>The commands flattened to a constant value or mode</returns>
    public List<Model.StoryboardCommand> FlattenCommands(List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind) =>
        this.FlattenCommands(new CommandFlattenCommandsOptions { Commands = Commands, Kind = Kind });

    /// <summary>
    /// Collapse commands to a single constant span using the chosen flatten mode.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Kind">A command kind filter.</param>
    /// <param name="Mode">The flatten mode.</param>
    /// <returns>The commands flattened to a constant value or mode</returns>
    public List<Model.StoryboardCommand> FlattenCommands(List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind, string Mode) =>
        this.FlattenCommands(new CommandFlattenCommandsOptions { Commands = Commands, Kind = Kind, Mode = Mode });

    /// <summary>
    /// Collapse commands to a single constant span using the chosen flatten mode.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Kind">A command kind filter.</param>
    /// <param name="Mode">The flatten mode.</param>
    /// <param name="Value">The constant value when `mode` is `value`.</param>
    /// <returns>The commands flattened to a constant value or mode</returns>
    public List<Model.StoryboardCommand> FlattenCommands(List<Model.StoryboardCommand> Commands, Model.StoryboardCommandKind? Kind, string Mode, double? Value) =>
        this.FlattenCommands(new CommandFlattenCommandsOptions { Commands = Commands, Kind = Kind, Mode = Mode, Value = Value });

    /// <summary>
    /// Collapse commands to a single constant span using the chosen flatten mode.
    /// </summary>
    /// <param name="options">Collapse commands to a single constant span using the chosen flatten mode.</param>
    /// <returns>The commands flattened to a constant value or mode</returns>
    public List<Model.StoryboardCommand> FlattenCommands(CommandFlattenCommandsOptions options) => api.FlattenCommands(new Model.CommandFlattenCommandsRequest(options.Commands, options.Kind, options.Mode, options.Value)).Value;

    /// <summary>
    /// Map scalar command values through a scale and offset transform.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <returns>The command list with scalar values mapped</returns>
    public List<Model.StoryboardCommand> MapCommands(List<Model.StoryboardCommand> Commands) =>
        this.MapCommands(new CommandMapCommandsOptions { Commands = Commands });

    /// <summary>
    /// Map scalar command values through a scale and offset transform.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="ValueOffset">The value offset.</param>
    /// <returns>The command list with scalar values mapped</returns>
    public List<Model.StoryboardCommand> MapCommands(List<Model.StoryboardCommand> Commands, double? ValueOffset) =>
        this.MapCommands(new CommandMapCommandsOptions { Commands = Commands, ValueOffset = ValueOffset });

    /// <summary>
    /// Map scalar command values through a scale and offset transform.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="ValueOffset">The value offset.</param>
    /// <param name="ValueScale">The value scale.</param>
    /// <returns>The command list with scalar values mapped</returns>
    public List<Model.StoryboardCommand> MapCommands(List<Model.StoryboardCommand> Commands, double? ValueOffset, double? ValueScale) =>
        this.MapCommands(new CommandMapCommandsOptions { Commands = Commands, ValueOffset = ValueOffset, ValueScale = ValueScale });

    /// <summary>
    /// Map scalar command values through a scale and offset transform.
    /// </summary>
    /// <param name="options">Map scalar command values through a scale and offset transform.</param>
    /// <returns>The command list with scalar values mapped</returns>
    public List<Model.StoryboardCommand> MapCommands(CommandMapCommandsOptions options) => api.MapCommands(new Model.CommandMapCommandsRequest(options.Commands, options.ValueOffset, options.ValueScale)).Value;

    /// <summary>
    /// Merge adjacent continuous commands of the same kind within a tolerance.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <returns>The command list with adjacent compatible commands merged</returns>
    public List<Model.StoryboardCommand> MergeCommands(List<Model.StoryboardCommand> Commands) =>
        this.MergeCommands(new CommandMergeCommandsOptions { Commands = Commands });

    /// <summary>
    /// Merge adjacent continuous commands of the same kind within a tolerance.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Tolerance">The merge tolerance.</param>
    /// <returns>The command list with adjacent compatible commands merged</returns>
    public List<Model.StoryboardCommand> MergeCommands(List<Model.StoryboardCommand> Commands, double? Tolerance) =>
        this.MergeCommands(new CommandMergeCommandsOptions { Commands = Commands, Tolerance = Tolerance });

    /// <summary>
    /// Merge adjacent continuous commands of the same kind within a tolerance.
    /// </summary>
    /// <param name="options">Merge adjacent continuous commands of the same kind within a tolerance.</param>
    /// <returns>The command list with adjacent compatible commands merged</returns>
    public List<Model.StoryboardCommand> MergeCommands(CommandMergeCommandsOptions options) => api.MergeCommands(new Model.CommandMergeCommandsRequest(options.Commands, options.Tolerance)).Value;

    /// <summary>
    /// Round command times and scalar values to the requested steps.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <returns>The command list quantized in time and value</returns>
    public List<Model.StoryboardCommand> QuantizeCommands(List<Model.StoryboardCommand> Commands) =>
        this.QuantizeCommands(new CommandQuantizeCommandsOptions { Commands = Commands });

    /// <summary>
    /// Round command times and scalar values to the requested steps.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="TimeStep">The time quantization step.</param>
    /// <returns>The command list quantized in time and value</returns>
    public List<Model.StoryboardCommand> QuantizeCommands(List<Model.StoryboardCommand> Commands, double? TimeStep) =>
        this.QuantizeCommands(new CommandQuantizeCommandsOptions { Commands = Commands, TimeStep = TimeStep });

    /// <summary>
    /// Round command times and scalar values to the requested steps.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="TimeStep">The time quantization step.</param>
    /// <param name="ValueStep">The value quantization step.</param>
    /// <returns>The command list quantized in time and value</returns>
    public List<Model.StoryboardCommand> QuantizeCommands(List<Model.StoryboardCommand> Commands, double? TimeStep, double? ValueStep) =>
        this.QuantizeCommands(new CommandQuantizeCommandsOptions { Commands = Commands, TimeStep = TimeStep, ValueStep = ValueStep });

    /// <summary>
    /// Round command times and scalar values to the requested steps.
    /// </summary>
    /// <param name="options">Round command times and scalar values to the requested steps.</param>
    /// <returns>The command list quantized in time and value</returns>
    public List<Model.StoryboardCommand> QuantizeCommands(CommandQuantizeCommandsOptions options) => api.QuantizeCommands(new Model.CommandQuantizeCommandsRequest(options.Commands, options.TimeStep, options.ValueStep)).Value;

    /// <summary>
    /// Add seeded jitter to command endpoint values within a range.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <returns>The command list with seeded value jitter applied</returns>
    public List<Model.StoryboardCommand> RandomizeCommands(List<Model.StoryboardCommand> Commands) =>
        this.RandomizeCommands(new CommandRandomizeCommandsOptions { Commands = Commands });

    /// <summary>
    /// Add seeded jitter to command endpoint values within a range.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Max">The randomization maximum.</param>
    /// <returns>The command list with seeded value jitter applied</returns>
    public List<Model.StoryboardCommand> RandomizeCommands(List<Model.StoryboardCommand> Commands, double? Max) =>
        this.RandomizeCommands(new CommandRandomizeCommandsOptions { Commands = Commands, Max = Max });

    /// <summary>
    /// Add seeded jitter to command endpoint values within a range.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Max">The randomization maximum.</param>
    /// <param name="Min">The randomization minimum.</param>
    /// <returns>The command list with seeded value jitter applied</returns>
    public List<Model.StoryboardCommand> RandomizeCommands(List<Model.StoryboardCommand> Commands, double? Max, double? Min) =>
        this.RandomizeCommands(new CommandRandomizeCommandsOptions { Commands = Commands, Max = Max, Min = Min });

    /// <summary>
    /// Add seeded jitter to command endpoint values within a range.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Max">The randomization maximum.</param>
    /// <param name="Min">The randomization minimum.</param>
    /// <param name="Seed">The deterministic randomization seed.</param>
    /// <returns>The command list with seeded value jitter applied</returns>
    public List<Model.StoryboardCommand> RandomizeCommands(List<Model.StoryboardCommand> Commands, double? Max, double? Min, int? Seed) =>
        this.RandomizeCommands(new CommandRandomizeCommandsOptions { Commands = Commands, Max = Max, Min = Min, Seed = Seed });

    /// <summary>
    /// Add seeded jitter to command endpoint values within a range.
    /// </summary>
    /// <param name="options">Add seeded jitter to command endpoint values within a range.</param>
    /// <returns>The command list with seeded value jitter applied</returns>
    public List<Model.StoryboardCommand> RandomizeCommands(CommandRandomizeCommandsOptions options) => api.RandomizeCommands(new Model.CommandRandomizeCommandsRequest(options.Commands, options.Max, options.Min, options.Seed)).Value;

    /// <summary>
    /// Remove commands matching the kind or time range.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <returns>The command list with matching commands removed</returns>
    public List<Model.StoryboardCommand> RemoveCommands(List<Model.StoryboardCommand> Commands) =>
        this.RemoveCommands(new CommandRemoveCommandsOptions { Commands = Commands });

    /// <summary>
    /// Remove commands matching the kind or time range.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="End">The range end.</param>
    /// <returns>The command list with matching commands removed</returns>
    public List<Model.StoryboardCommand> RemoveCommands(List<Model.StoryboardCommand> Commands, double? End) =>
        this.RemoveCommands(new CommandRemoveCommandsOptions { Commands = Commands, End = End });

    /// <summary>
    /// Remove commands matching the kind or time range.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="End">The range end.</param>
    /// <param name="Kind">A command kind filter.</param>
    /// <returns>The command list with matching commands removed</returns>
    public List<Model.StoryboardCommand> RemoveCommands(List<Model.StoryboardCommand> Commands, double? End, Model.StoryboardCommandKind? Kind) =>
        this.RemoveCommands(new CommandRemoveCommandsOptions { Commands = Commands, End = End, Kind = Kind });

    /// <summary>
    /// Remove commands matching the kind or time range.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="End">The range end.</param>
    /// <param name="Kind">A command kind filter.</param>
    /// <param name="Start">The range start.</param>
    /// <returns>The command list with matching commands removed</returns>
    public List<Model.StoryboardCommand> RemoveCommands(List<Model.StoryboardCommand> Commands, double? End, Model.StoryboardCommandKind? Kind, double? Start) =>
        this.RemoveCommands(new CommandRemoveCommandsOptions { Commands = Commands, End = End, Kind = Kind, Start = Start });

    /// <summary>
    /// Remove commands matching the kind or time range.
    /// </summary>
    /// <param name="options">Remove commands matching the kind or time range.</param>
    /// <returns>The command list with matching commands removed</returns>
    public List<Model.StoryboardCommand> RemoveCommands(CommandRemoveCommandsOptions options) => api.RemoveCommands(new Model.CommandRemoveCommandsRequest(options.Commands, options.End, options.Kind, options.Start)).Value;

    /// <summary>
    /// Reverse command order and values in time about a span.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="End">The range end.</param>
    /// <param name="Start">The range start.</param>
    /// <returns>The reversed command list</returns>
    public List<Model.StoryboardCommand> ReverseCommands(List<Model.StoryboardCommand> Commands, double End, double Start) =>
        this.ReverseCommands(new CommandReverseCommandsOptions { Commands = Commands, End = End, Start = Start });

    /// <summary>
    /// Reverse command order and values in time about a span.
    /// </summary>
    /// <param name="options">Reverse command order and values in time about a span.</param>
    /// <returns>The reversed command list</returns>
    public List<Model.StoryboardCommand> ReverseCommands(CommandReverseCommandsOptions options) => api.ReverseCommands(new Model.CommandReverseCommandsRequest(options.Commands, options.End, options.Start)).Value;

    /// <summary>
    /// Scale command times about an anchor by a factor.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Factor">The scaling factor.</param>
    /// <returns>The commands with times scaled around the anchor</returns>
    public List<Model.StoryboardCommand> ScaleCommands(List<Model.StoryboardCommand> Commands, double Factor) =>
        this.ScaleCommands(new CommandScaleCommandsOptions { Commands = Commands, Factor = Factor });

    /// <summary>
    /// Scale command times about an anchor by a factor.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Factor">The scaling factor.</param>
    /// <param name="Anchor">The scaling anchor time.</param>
    /// <returns>The commands with times scaled around the anchor</returns>
    public List<Model.StoryboardCommand> ScaleCommands(List<Model.StoryboardCommand> Commands, double Factor, double? Anchor) =>
        this.ScaleCommands(new CommandScaleCommandsOptions { Commands = Commands, Factor = Factor, Anchor = Anchor });

    /// <summary>
    /// Scale command times about an anchor by a factor.
    /// </summary>
    /// <param name="options">Scale command times about an anchor by a factor.</param>
    /// <returns>The commands with times scaled around the anchor</returns>
    public List<Model.StoryboardCommand> ScaleCommands(CommandScaleCommandsOptions options) => api.ScaleCommands(new Model.CommandScaleCommandsRequest(options.Anchor, options.Commands, options.Factor)).Value;

    /// <summary>
    /// Select commands matching a kind and/or time range without mutating the input.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <returns>The commands matching the kind and time filter</returns>
    public List<Model.StoryboardCommand> SelectCommands(List<Model.StoryboardCommand> Commands) =>
        this.SelectCommands(new CommandSelectCommandsOptions { Commands = Commands });

    /// <summary>
    /// Select commands matching a kind and/or time range without mutating the input.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="End">The range end.</param>
    /// <returns>The commands matching the kind and time filter</returns>
    public List<Model.StoryboardCommand> SelectCommands(List<Model.StoryboardCommand> Commands, double? End) =>
        this.SelectCommands(new CommandSelectCommandsOptions { Commands = Commands, End = End });

    /// <summary>
    /// Select commands matching a kind and/or time range without mutating the input.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="End">The range end.</param>
    /// <param name="Kind">A command kind filter.</param>
    /// <returns>The commands matching the kind and time filter</returns>
    public List<Model.StoryboardCommand> SelectCommands(List<Model.StoryboardCommand> Commands, double? End, Model.StoryboardCommandKind? Kind) =>
        this.SelectCommands(new CommandSelectCommandsOptions { Commands = Commands, End = End, Kind = Kind });

    /// <summary>
    /// Select commands matching a kind and/or time range without mutating the input.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="End">The range end.</param>
    /// <param name="Kind">A command kind filter.</param>
    /// <param name="Start">The range start.</param>
    /// <returns>The commands matching the kind and time filter</returns>
    public List<Model.StoryboardCommand> SelectCommands(List<Model.StoryboardCommand> Commands, double? End, Model.StoryboardCommandKind? Kind, double? Start) =>
        this.SelectCommands(new CommandSelectCommandsOptions { Commands = Commands, End = End, Kind = Kind, Start = Start });

    /// <summary>
    /// Select commands matching a kind and/or time range without mutating the input.
    /// </summary>
    /// <param name="options">Select commands matching a kind and/or time range without mutating the input.</param>
    /// <returns>The commands matching the kind and time filter</returns>
    public List<Model.StoryboardCommand> SelectCommands(CommandSelectCommandsOptions options) => api.SelectCommands(new Model.CommandSelectCommandsRequest(options.Commands, options.End, options.Kind, options.Start)).Value;

    /// <summary>
    /// Set the easing function on every command in the set.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Easing">The easing function.</param>
    /// <returns>The command list with the easing updated</returns>
    public List<Model.StoryboardCommand> SetEasing(List<Model.StoryboardCommand> Commands, Model.Easing Easing) =>
        this.SetEasing(new CommandSetEasingOptions { Commands = Commands, Easing = Easing });

    /// <summary>
    /// Set the easing function on every command in the set.
    /// </summary>
    /// <param name="options">Set the easing function on every command in the set.</param>
    /// <returns>The command list with the easing updated</returns>
    public List<Model.StoryboardCommand> SetEasing(CommandSetEasingOptions options) => api.SetEasing(new Model.CommandSetEasingRequest(options.Commands, options.Easing)).Value;

    /// <summary>
    /// Shift every command's start and end time by a delta in milliseconds.
    /// </summary>
    /// <param name="Commands">The input commands.</param>
    /// <param name="Delta">The shift delta.</param>
    /// <returns>The commands with start and end times shifted</returns>
    public List<Model.StoryboardCommand> ShiftCommands(List<Model.StoryboardCommand> Commands, double Delta) =>
        this.ShiftCommands(new CommandShiftCommandsOptions { Commands = Commands, Delta = Delta });

    /// <summary>
    /// Shift every command's start and end time by a delta in milliseconds.
    /// </summary>
    /// <param name="options">Shift every command's start and end time by a delta in milliseconds.</param>
    /// <returns>The commands with start and end times shifted</returns>
    public List<Model.StoryboardCommand> ShiftCommands(CommandShiftCommandsOptions options) => api.ShiftCommands(new Model.CommandShiftCommandsRequest(options.Commands, options.Delta)).Value;

    /// <summary>
    /// Split commands spanning a time into two linear pieces.
    /// </summary>
    /// <param name="At">The split time.</param>
    /// <param name="Commands">The input commands.</param>
    /// <returns>The command list split at the requested time</returns>
    public List<Model.StoryboardCommand> SplitCommands(double At, List<Model.StoryboardCommand> Commands) =>
        this.SplitCommands(new CommandSplitCommandsOptions { At = At, Commands = Commands });

    /// <summary>
    /// Split commands spanning a time into two linear pieces.
    /// </summary>
    /// <param name="options">Split commands spanning a time into two linear pieces.</param>
    /// <returns>The command list split at the requested time</returns>
    public List<Model.StoryboardCommand> SplitCommands(CommandSplitCommandsOptions options) => api.SplitCommands(new Model.CommandSplitCommandsRequest(options.At, options.Commands)).Value;
}
