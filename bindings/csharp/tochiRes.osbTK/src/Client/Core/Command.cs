#nullable disable
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;

namespace tochiRes.osbTK.Client.Core;

/// <summary>
/// The OsbClient `Command` client.
/// </summary>
public sealed class Command
{
    private readonly CommandAPI api;

    /// <summary>
    /// Creates a new `Command` client.
    /// </summary>
    public Command(CommandAPI api)
    {
        this.api = api;
    }

    /// <summary>
    /// Returns whether `value` is a `Command` instance.
    /// </summary>
    public static bool InstanceOf(object value) => value is Command;

    /// <summary>
    /// Snap command times to a beat grid and quantize scalar values to a step.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.alignCommands helper result</returns>
    public object AlignCommands(CommandHelperOptions options) => api.AlignCommands(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Re-ease command spans using a cubic-bezier control curve.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.applyBezier helper result</returns>
    public object ApplyBezier(CommandHelperOptions options) => api.ApplyBezier(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Re-ease command spans using the requested easing function.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.applyEasing helper result</returns>
    public object ApplyEasing(CommandHelperOptions options) => api.ApplyEasing(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Dispatch a raw storyboard command helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <returns>The command helper result</returns>
    public object Call(string Name) =>
        this.Call(new HelperOptions { Name = Name });

    /// <summary>
    /// Dispatch a raw storyboard command helper by name.
    /// </summary>
    /// <param name="Name">The helper name, e.g. `flatten`, `orbit`, `selectCommands`.</param>
    /// <param name="Input">The helper's input (a keyframe channel, a command list, or its parameters).</param>
    /// <returns>The command helper result</returns>
    public object Call(string Name, object Input) =>
        this.Call(new HelperOptions { Name = Name, Input = Input });

    /// <summary>
    /// Dispatch a raw storyboard command helper by name.
    /// </summary>
    /// <param name="options">A motion-graphics helper call: a helper `name` plus its input.</param>
    /// <returns>The command helper result</returns>
    public object Call(HelperOptions options) => api.Call(new Model.HelperRequest(options.Input, options.Name)).Value;

    /// <summary>
    /// Clone a command set several times, shifting each copy by an offset in milliseconds.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.duplicateCommands helper result</returns>
    public object DuplicateCommands(CommandHelperOptions options) => api.DuplicateCommands(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Keep only commands matching the kind or time range.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.filterCommands helper result</returns>
    public object FilterCommands(CommandHelperOptions options) => api.FilterCommands(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Collapse commands to a single constant span using the chosen flatten mode.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.flattenCommands helper result</returns>
    public object FlattenCommands(CommandHelperOptions options) => api.FlattenCommands(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Map scalar command values through a scale and offset transform.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.mapCommands helper result</returns>
    public object MapCommands(CommandHelperOptions options) => api.MapCommands(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Merge adjacent continuous commands of the same kind within a tolerance.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.mergeCommands helper result</returns>
    public object MergeCommands(CommandHelperOptions options) => api.MergeCommands(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Round command times and scalar values to the requested steps.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.quantizeCommands helper result</returns>
    public object QuantizeCommands(CommandHelperOptions options) => api.QuantizeCommands(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Add seeded jitter to command endpoint values within a range.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.randomizeCommands helper result</returns>
    public object RandomizeCommands(CommandHelperOptions options) => api.RandomizeCommands(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Remove commands matching the kind or time range.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.removeCommands helper result</returns>
    public object RemoveCommands(CommandHelperOptions options) => api.RemoveCommands(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Reverse command order and values in time about a span.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.reverseCommands helper result</returns>
    public object ReverseCommands(CommandHelperOptions options) => api.ReverseCommands(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Scale command times about an anchor by a factor.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.scaleCommands helper result</returns>
    public object ScaleCommands(CommandHelperOptions options) => api.ScaleCommands(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Select commands matching a kind and/or time range without mutating the input.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.selectCommands helper result</returns>
    public object SelectCommands(CommandHelperOptions options) => api.SelectCommands(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Set the easing function on every command in the set.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.setEasing helper result</returns>
    public object SetEasing(CommandHelperOptions options) => api.SetEasing(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Shift every command's start and end time by a delta in milliseconds.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.shiftCommands helper result</returns>
    public object ShiftCommands(CommandHelperOptions options) => api.ShiftCommands(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;

    /// <summary>
    /// Split commands spanning a time into two linear pieces.
    /// </summary>
    /// <param name="options">A 2D command helper's typed input.</param>
    /// <returns>The Command.splitCommands helper result</returns>
    public object SplitCommands(CommandHelperOptions options) => api.SplitCommands(new Model.CommandHelperRequest(options.Anchor, options.At, options.Beat, options.Commands, options.Count, options.Delta, options.Easing, options.End, options.Factor, options.Kind, options.Max, options.Min, options.Mode, options.Offset, options.Samples, options.Seed, options.Start, options.Subdivision, options.TimeStep, options.Tolerance, options.ValueOffset, options.ValueScale, options.ValueStep, options.X1, options.X2, options.Y1, options.Y2)).Value;
}
