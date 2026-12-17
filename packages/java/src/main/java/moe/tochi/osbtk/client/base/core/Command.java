package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.CommandAPI;
import moe.tochi.osbtk.model.CommandAlignCommandsRequest;
import moe.tochi.osbtk.model.CommandApplyBezierRequest;
import moe.tochi.osbtk.model.CommandApplyEasingRequest;
import moe.tochi.osbtk.model.CommandDuplicateCommandsRequest;
import moe.tochi.osbtk.model.CommandFilterCommandsRequest;
import moe.tochi.osbtk.model.CommandFlattenCommandsRequest;
import moe.tochi.osbtk.model.CommandMapCommandsRequest;
import moe.tochi.osbtk.model.CommandMergeCommandsRequest;
import moe.tochi.osbtk.model.CommandQuantizeCommandsRequest;
import moe.tochi.osbtk.model.CommandRandomizeCommandsRequest;
import moe.tochi.osbtk.model.CommandRemoveCommandsRequest;
import moe.tochi.osbtk.model.CommandReverseCommandsRequest;
import moe.tochi.osbtk.model.CommandScaleCommandsRequest;
import moe.tochi.osbtk.model.CommandSelectCommandsRequest;
import moe.tochi.osbtk.model.CommandSetEasingRequest;
import moe.tochi.osbtk.model.CommandShiftCommandsRequest;
import moe.tochi.osbtk.model.CommandSplitCommandsRequest;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.FlattenMode;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import moe.tochi.osbtk.client.CommandAlignCommandsOptions;
import moe.tochi.osbtk.client.CommandApplyBezierOptions;
import moe.tochi.osbtk.client.CommandApplyEasingOptions;
import moe.tochi.osbtk.client.CommandDuplicateCommandsOptions;
import moe.tochi.osbtk.client.CommandFilterCommandsOptions;
import moe.tochi.osbtk.client.CommandFlattenCommandsOptions;
import moe.tochi.osbtk.client.CommandMapCommandsOptions;
import moe.tochi.osbtk.client.CommandMergeCommandsOptions;
import moe.tochi.osbtk.client.CommandQuantizeCommandsOptions;
import moe.tochi.osbtk.client.CommandRandomizeCommandsOptions;
import moe.tochi.osbtk.client.CommandRemoveCommandsOptions;
import moe.tochi.osbtk.client.CommandReverseCommandsOptions;
import moe.tochi.osbtk.client.CommandScaleCommandsOptions;
import moe.tochi.osbtk.client.CommandSelectCommandsOptions;
import moe.tochi.osbtk.client.CommandSetEasingOptions;
import moe.tochi.osbtk.client.CommandShiftCommandsOptions;
import moe.tochi.osbtk.client.CommandSplitCommandsOptions;
import moe.tochi.osbtk.client.HelperOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Command` base client.
 */
public abstract class Command {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     *
     * @return The command list aligned to the beat grid and value step
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> alignCommands(List<StoryboardCommand> commands) throws ApiException {
        return alignCommands(CommandAlignCommandsOptions.builder().commands(commands).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param beat The beat duration.
     *
     * @return The command list aligned to the beat grid and value step
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> alignCommands(List<StoryboardCommand> commands, Double beat) throws ApiException {
        return alignCommands(CommandAlignCommandsOptions.builder().commands(commands).beat(beat).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param beat The beat duration.
     * @param offset The alignment offset.
     *
     * @return The command list aligned to the beat grid and value step
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> alignCommands(List<StoryboardCommand> commands, Double beat, Double offset) throws ApiException {
        return alignCommands(CommandAlignCommandsOptions.builder().commands(commands).beat(beat).offset(offset).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param beat The beat duration.
     * @param offset The alignment offset.
     * @param subdivision The alignment subdivision.
     *
     * @return The command list aligned to the beat grid and value step
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> alignCommands(List<StoryboardCommand> commands, Double beat, Double offset, Integer subdivision) throws ApiException {
        return alignCommands(CommandAlignCommandsOptions.builder().commands(commands).beat(beat).offset(offset).subdivision(subdivision).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param commands The input commands.
     * @param beat The beat duration.
     * @param offset The alignment offset.
     * @param subdivision The alignment subdivision.
     * @param valueStep The value quantization step.
     *
     * @return The command list aligned to the beat grid and value step
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> alignCommands(List<StoryboardCommand> commands, Double beat, Double offset, Integer subdivision, Double valueStep) throws ApiException {
        return alignCommands(CommandAlignCommandsOptions.builder().commands(commands).beat(beat).offset(offset).subdivision(subdivision).valueStep(valueStep).build());
    }

    /**
     * Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @param options Snap command times to a beat grid and quantize scalar values to a step.
     *
     * @return The command list aligned to the beat grid and value step
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> alignCommands(CommandAlignCommandsOptions options) throws ApiException {
        return new CommandAPI(configuration()).alignCommands(new CommandAlignCommandsRequest()
            .beat(options.beat)
            .commands(options.commands)
            .offset(options.offset)
            .subdivision(options.subdivision)
            .valueStep(options.valueStep)).getValue();
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param kind The command kind.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The command list re-eased with the cubic-bezier curve
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyBezier(List<StoryboardCommand> commands, StoryboardCommandKind kind, Double x1, Double x2, Double y1, Double y2) throws ApiException {
        return applyBezier(CommandApplyBezierOptions.builder().commands(commands).kind(kind).x1(x1).x2(x2).y1(y1).y2(y2).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param kind The command kind.
     * @param x1 The cubic-bezier x1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param samples The sample count.
     *
     * @return The command list re-eased with the cubic-bezier curve
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyBezier(List<StoryboardCommand> commands, StoryboardCommandKind kind, Double x1, Double x2, Double y1, Double y2, Integer samples) throws ApiException {
        return applyBezier(CommandApplyBezierOptions.builder().commands(commands).kind(kind).x1(x1).x2(x2).y1(y1).y2(y2).samples(samples).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param options Re-ease command spans using a cubic-bezier control curve.
     *
     * @return The command list re-eased with the cubic-bezier curve
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyBezier(CommandApplyBezierOptions options) throws ApiException {
        return new CommandAPI(configuration()).applyBezier(new CommandApplyBezierRequest()
            .commands(options.commands)
            .kind(options.kind)
            .samples(options.samples)
            .x1(options.x1)
            .x2(options.x2)
            .y1(options.y1)
            .y2(options.y2)).getValue();
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     * @param kind The command kind.
     *
     * @return The command list re-eased across the requested spans
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyEasing(List<StoryboardCommand> commands, moe.tochi.osbtk.model.OsbEasing easing, StoryboardCommandKind kind) throws ApiException {
        return applyEasing(CommandApplyEasingOptions.builder().commands(commands).easing(easing).kind(kind).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     * @param kind The command kind.
     *
     * @return The command list re-eased across the requested spans
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyEasing(List<StoryboardCommand> commands, moe.tochi.osbtk.model.CubicBezierEasing easing, StoryboardCommandKind kind) throws ApiException {
        return applyEasing(CommandApplyEasingOptions.builder().commands(commands).easing(easing).kind(kind).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     * @param kind The command kind.
     *
     * @return The command list re-eased across the requested spans
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyEasing(List<StoryboardCommand> commands, moe.tochi.osbtk.model.Easing easing, StoryboardCommandKind kind) throws ApiException {
        return applyEasing(CommandApplyEasingOptions.builder().commands(commands).easing(easing).kind(kind).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     * @param kind The command kind.
     * @param samples The sample count.
     *
     * @return The command list re-eased across the requested spans
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyEasing(List<StoryboardCommand> commands, moe.tochi.osbtk.model.OsbEasing easing, StoryboardCommandKind kind, Integer samples) throws ApiException {
        return applyEasing(CommandApplyEasingOptions.builder().commands(commands).easing(easing).kind(kind).samples(samples).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     * @param kind The command kind.
     * @param samples The sample count.
     *
     * @return The command list re-eased across the requested spans
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyEasing(List<StoryboardCommand> commands, moe.tochi.osbtk.model.CubicBezierEasing easing, StoryboardCommandKind kind, Integer samples) throws ApiException {
        return applyEasing(CommandApplyEasingOptions.builder().commands(commands).easing(easing).kind(kind).samples(samples).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     * @param kind The command kind.
     * @param samples The sample count.
     *
     * @return The command list re-eased across the requested spans
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyEasing(List<StoryboardCommand> commands, moe.tochi.osbtk.model.Easing easing, StoryboardCommandKind kind, Integer samples) throws ApiException {
        return applyEasing(CommandApplyEasingOptions.builder().commands(commands).easing(easing).kind(kind).samples(samples).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param options Re-ease command spans using the requested easing function.
     *
     * @return The command list re-eased across the requested spans
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyEasing(CommandApplyEasingOptions options) throws ApiException {
        return new CommandAPI(configuration()).applyEasing(new CommandApplyEasingRequest()
            .commands(options.commands)
            .easing(options.easing)
            .kind(options.kind)
            .samples(options.samples)).getValue();
    }

    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The transformed command list
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The transformed command list
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * Dispatch a raw storyboard command helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The transformed command list
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> call(HelperOptions options) throws ApiException {
        return new CommandAPI(configuration()).call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     *
     * @return The command list with duplicated copies appended
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> duplicateCommands(List<StoryboardCommand> commands) throws ApiException {
        return duplicateCommands(CommandDuplicateCommandsOptions.builder().commands(commands).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param count The duplication count.
     *
     * @return The command list with duplicated copies appended
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> duplicateCommands(List<StoryboardCommand> commands, Integer count) throws ApiException {
        return duplicateCommands(CommandDuplicateCommandsOptions.builder().commands(commands).count(count).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param commands The input commands.
     * @param count The duplication count.
     * @param offset The duplication time offset.
     *
     * @return The command list with duplicated copies appended
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> duplicateCommands(List<StoryboardCommand> commands, Integer count, Double offset) throws ApiException {
        return duplicateCommands(CommandDuplicateCommandsOptions.builder().commands(commands).count(count).offset(offset).build());
    }

    /**
     * Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @param options Clone a command set several times, shifting each copy by an offset in milliseconds.
     *
     * @return The command list with duplicated copies appended
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> duplicateCommands(CommandDuplicateCommandsOptions options) throws ApiException {
        return new CommandAPI(configuration()).duplicateCommands(new CommandDuplicateCommandsRequest()
            .commands(options.commands)
            .count(options.count)
            .offset(options.offset)).getValue();
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     *
     * @return The command list after filtering matches
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> filterCommands(List<StoryboardCommand> commands) throws ApiException {
        return filterCommands(CommandFilterCommandsOptions.builder().commands(commands).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     *
     * @return The command list after filtering matches
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> filterCommands(List<StoryboardCommand> commands, Double end) throws ApiException {
        return filterCommands(CommandFilterCommandsOptions.builder().commands(commands).end(end).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind A command kind filter.
     *
     * @return The command list after filtering matches
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> filterCommands(List<StoryboardCommand> commands, Double end, StoryboardCommandKind kind) throws ApiException {
        return filterCommands(CommandFilterCommandsOptions.builder().commands(commands).end(end).kind(kind).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind A command kind filter.
     * @param start The range start.
     *
     * @return The command list after filtering matches
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> filterCommands(List<StoryboardCommand> commands, Double end, StoryboardCommandKind kind, Double start) throws ApiException {
        return filterCommands(CommandFilterCommandsOptions.builder().commands(commands).end(end).kind(kind).start(start).build());
    }

    /**
     * Keep only commands matching the kind or time range.
     *
     * @param options Keep only commands matching the kind or time range.
     *
     * @return The command list after filtering matches
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> filterCommands(CommandFilterCommandsOptions options) throws ApiException {
        return new CommandAPI(configuration()).filterCommands(new CommandFilterCommandsRequest()
            .commands(options.commands)
            .end(options.end)
            .kind(options.kind)
            .start(options.start)).getValue();
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     *
     * @return The commands flattened to a constant value or mode
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> flattenCommands(List<StoryboardCommand> commands) throws ApiException {
        return flattenCommands(CommandFlattenCommandsOptions.builder().commands(commands).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param kind A command kind filter.
     *
     * @return The commands flattened to a constant value or mode
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> flattenCommands(List<StoryboardCommand> commands, StoryboardCommandKind kind) throws ApiException {
        return flattenCommands(CommandFlattenCommandsOptions.builder().commands(commands).kind(kind).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param kind A command kind filter.
     * @param mode The flatten mode.
     *
     * @return The commands flattened to a constant value or mode
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> flattenCommands(List<StoryboardCommand> commands, StoryboardCommandKind kind, FlattenMode mode) throws ApiException {
        return flattenCommands(CommandFlattenCommandsOptions.builder().commands(commands).kind(kind).mode(mode).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param commands The input commands.
     * @param kind A command kind filter.
     * @param mode The flatten mode.
     * @param value The constant value when `mode` is `value`.
     *
     * @return The commands flattened to a constant value or mode
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> flattenCommands(List<StoryboardCommand> commands, StoryboardCommandKind kind, FlattenMode mode, Double value) throws ApiException {
        return flattenCommands(CommandFlattenCommandsOptions.builder().commands(commands).kind(kind).mode(mode).value(value).build());
    }

    /**
     * Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @param options Collapse commands to a single constant span using the chosen flatten mode.
     *
     * @return The commands flattened to a constant value or mode
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> flattenCommands(CommandFlattenCommandsOptions options) throws ApiException {
        return new CommandAPI(configuration()).flattenCommands(new CommandFlattenCommandsRequest()
            .commands(options.commands)
            .kind(options.kind)
            .mode(options.mode)
            .value(options.value)).getValue();
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     *
     * @return The command list with scalar values mapped
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> mapCommands(List<StoryboardCommand> commands) throws ApiException {
        return mapCommands(CommandMapCommandsOptions.builder().commands(commands).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param valueOffset The value offset.
     *
     * @return The command list with scalar values mapped
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> mapCommands(List<StoryboardCommand> commands, Double valueOffset) throws ApiException {
        return mapCommands(CommandMapCommandsOptions.builder().commands(commands).valueOffset(valueOffset).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param commands The input commands.
     * @param valueOffset The value offset.
     * @param valueScale The value scale.
     *
     * @return The command list with scalar values mapped
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> mapCommands(List<StoryboardCommand> commands, Double valueOffset, Double valueScale) throws ApiException {
        return mapCommands(CommandMapCommandsOptions.builder().commands(commands).valueOffset(valueOffset).valueScale(valueScale).build());
    }

    /**
     * Map scalar command values through a scale and offset transform.
     *
     * @param options Map scalar command values through a scale and offset transform.
     *
     * @return The command list with scalar values mapped
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> mapCommands(CommandMapCommandsOptions options) throws ApiException {
        return new CommandAPI(configuration()).mapCommands(new CommandMapCommandsRequest()
            .commands(options.commands)
            .valueOffset(options.valueOffset)
            .valueScale(options.valueScale)).getValue();
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     *
     * @return The command list with adjacent compatible commands merged
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> mergeCommands(List<StoryboardCommand> commands) throws ApiException {
        return mergeCommands(CommandMergeCommandsOptions.builder().commands(commands).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param commands The input commands.
     * @param tolerance The merge tolerance.
     *
     * @return The command list with adjacent compatible commands merged
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> mergeCommands(List<StoryboardCommand> commands, Double tolerance) throws ApiException {
        return mergeCommands(CommandMergeCommandsOptions.builder().commands(commands).tolerance(tolerance).build());
    }

    /**
     * Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @param options Merge adjacent continuous commands of the same kind within a tolerance.
     *
     * @return The command list with adjacent compatible commands merged
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> mergeCommands(CommandMergeCommandsOptions options) throws ApiException {
        return new CommandAPI(configuration()).mergeCommands(new CommandMergeCommandsRequest()
            .commands(options.commands)
            .tolerance(options.tolerance)).getValue();
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     *
     * @return The command list quantized in time and value
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> quantizeCommands(List<StoryboardCommand> commands) throws ApiException {
        return quantizeCommands(CommandQuantizeCommandsOptions.builder().commands(commands).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param timeStep The time quantization step.
     *
     * @return The command list quantized in time and value
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> quantizeCommands(List<StoryboardCommand> commands, Double timeStep) throws ApiException {
        return quantizeCommands(CommandQuantizeCommandsOptions.builder().commands(commands).timeStep(timeStep).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param commands The input commands.
     * @param timeStep The time quantization step.
     * @param valueStep The value quantization step.
     *
     * @return The command list quantized in time and value
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> quantizeCommands(List<StoryboardCommand> commands, Double timeStep, Double valueStep) throws ApiException {
        return quantizeCommands(CommandQuantizeCommandsOptions.builder().commands(commands).timeStep(timeStep).valueStep(valueStep).build());
    }

    /**
     * Round command times and scalar values to the requested steps.
     *
     * @param options Round command times and scalar values to the requested steps.
     *
     * @return The command list quantized in time and value
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> quantizeCommands(CommandQuantizeCommandsOptions options) throws ApiException {
        return new CommandAPI(configuration()).quantizeCommands(new CommandQuantizeCommandsRequest()
            .commands(options.commands)
            .timeStep(options.timeStep)
            .valueStep(options.valueStep)).getValue();
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     *
     * @return The command list with seeded value jitter applied
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> randomizeCommands(List<StoryboardCommand> commands) throws ApiException {
        return randomizeCommands(CommandRandomizeCommandsOptions.builder().commands(commands).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param max The randomization maximum.
     *
     * @return The command list with seeded value jitter applied
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> randomizeCommands(List<StoryboardCommand> commands, Double max) throws ApiException {
        return randomizeCommands(CommandRandomizeCommandsOptions.builder().commands(commands).max(max).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The command list with seeded value jitter applied
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> randomizeCommands(List<StoryboardCommand> commands, Double max, Double min) throws ApiException {
        return randomizeCommands(CommandRandomizeCommandsOptions.builder().commands(commands).max(max).min(min).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param commands The input commands.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param seed The deterministic randomization seed.
     *
     * @return The command list with seeded value jitter applied
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> randomizeCommands(List<StoryboardCommand> commands, Double max, Double min, Long seed) throws ApiException {
        return randomizeCommands(CommandRandomizeCommandsOptions.builder().commands(commands).max(max).min(min).seed(seed).build());
    }

    /**
     * Add seeded jitter to command endpoint values within a range.
     *
     * @param options Add seeded jitter to command endpoint values within a range.
     *
     * @return The command list with seeded value jitter applied
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> randomizeCommands(CommandRandomizeCommandsOptions options) throws ApiException {
        return new CommandAPI(configuration()).randomizeCommands(new CommandRandomizeCommandsRequest()
            .commands(options.commands)
            .max(options.max)
            .min(options.min)
            .seed(options.seed)).getValue();
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     *
     * @return The command list with matching commands removed
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> removeCommands(List<StoryboardCommand> commands) throws ApiException {
        return removeCommands(CommandRemoveCommandsOptions.builder().commands(commands).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     *
     * @return The command list with matching commands removed
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> removeCommands(List<StoryboardCommand> commands, Double end) throws ApiException {
        return removeCommands(CommandRemoveCommandsOptions.builder().commands(commands).end(end).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind A command kind filter.
     *
     * @return The command list with matching commands removed
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> removeCommands(List<StoryboardCommand> commands, Double end, StoryboardCommandKind kind) throws ApiException {
        return removeCommands(CommandRemoveCommandsOptions.builder().commands(commands).end(end).kind(kind).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind A command kind filter.
     * @param start The range start.
     *
     * @return The command list with matching commands removed
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> removeCommands(List<StoryboardCommand> commands, Double end, StoryboardCommandKind kind, Double start) throws ApiException {
        return removeCommands(CommandRemoveCommandsOptions.builder().commands(commands).end(end).kind(kind).start(start).build());
    }

    /**
     * Remove commands matching the kind or time range.
     *
     * @param options Remove commands matching the kind or time range.
     *
     * @return The command list with matching commands removed
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> removeCommands(CommandRemoveCommandsOptions options) throws ApiException {
        return new CommandAPI(configuration()).removeCommands(new CommandRemoveCommandsRequest()
            .commands(options.commands)
            .end(options.end)
            .kind(options.kind)
            .start(options.start)).getValue();
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param start The range start.
     *
     * @return The reversed command list
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> reverseCommands(List<StoryboardCommand> commands, Double end, Double start) throws ApiException {
        return reverseCommands(CommandReverseCommandsOptions.builder().commands(commands).end(end).start(start).build());
    }

    /**
     * Reverse command order and values in time about a span.
     *
     * @param options Reverse command order and values in time about a span.
     *
     * @return The reversed command list
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> reverseCommands(CommandReverseCommandsOptions options) throws ApiException {
        return new CommandAPI(configuration()).reverseCommands(new CommandReverseCommandsRequest()
            .commands(options.commands)
            .end(options.end)
            .start(options.start)).getValue();
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param factor The scaling factor.
     *
     * @return The commands with times scaled around the anchor
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> scaleCommands(List<StoryboardCommand> commands, Double factor) throws ApiException {
        return scaleCommands(CommandScaleCommandsOptions.builder().commands(commands).factor(factor).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param commands The input commands.
     * @param factor The scaling factor.
     * @param anchor The scaling anchor time.
     *
     * @return The commands with times scaled around the anchor
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> scaleCommands(List<StoryboardCommand> commands, Double factor, Double anchor) throws ApiException {
        return scaleCommands(CommandScaleCommandsOptions.builder().commands(commands).factor(factor).anchor(anchor).build());
    }

    /**
     * Scale command times about an anchor by a factor.
     *
     * @param options Scale command times about an anchor by a factor.
     *
     * @return The commands with times scaled around the anchor
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> scaleCommands(CommandScaleCommandsOptions options) throws ApiException {
        return new CommandAPI(configuration()).scaleCommands(new CommandScaleCommandsRequest()
            .anchor(options.anchor)
            .commands(options.commands)
            .factor(options.factor)).getValue();
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     *
     * @return The commands matching the kind and time filter
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> selectCommands(List<StoryboardCommand> commands) throws ApiException {
        return selectCommands(CommandSelectCommandsOptions.builder().commands(commands).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param end The range end.
     *
     * @return The commands matching the kind and time filter
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> selectCommands(List<StoryboardCommand> commands, Double end) throws ApiException {
        return selectCommands(CommandSelectCommandsOptions.builder().commands(commands).end(end).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind A command kind filter.
     *
     * @return The commands matching the kind and time filter
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> selectCommands(List<StoryboardCommand> commands, Double end, StoryboardCommandKind kind) throws ApiException {
        return selectCommands(CommandSelectCommandsOptions.builder().commands(commands).end(end).kind(kind).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param commands The input commands.
     * @param end The range end.
     * @param kind A command kind filter.
     * @param start The range start.
     *
     * @return The commands matching the kind and time filter
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> selectCommands(List<StoryboardCommand> commands, Double end, StoryboardCommandKind kind, Double start) throws ApiException {
        return selectCommands(CommandSelectCommandsOptions.builder().commands(commands).end(end).kind(kind).start(start).build());
    }

    /**
     * Select commands matching a kind and/or time range without mutating the input.
     *
     * @param options Select commands matching a kind and/or time range without mutating the input.
     *
     * @return The commands matching the kind and time filter
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> selectCommands(CommandSelectCommandsOptions options) throws ApiException {
        return new CommandAPI(configuration()).selectCommands(new CommandSelectCommandsRequest()
            .commands(options.commands)
            .end(options.end)
            .kind(options.kind)
            .start(options.start)).getValue();
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     *
     * @return The command list with the easing updated
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> setEasing(List<StoryboardCommand> commands, moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        return setEasing(CommandSetEasingOptions.builder().commands(commands).easing(easing).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     *
     * @return The command list with the easing updated
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> setEasing(List<StoryboardCommand> commands, moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        return setEasing(CommandSetEasingOptions.builder().commands(commands).easing(easing).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param commands The input commands.
     * @param easing The easing function.
     *
     * @return The command list with the easing updated
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> setEasing(List<StoryboardCommand> commands, moe.tochi.osbtk.model.Easing easing) throws ApiException {
        return setEasing(CommandSetEasingOptions.builder().commands(commands).easing(easing).build());
    }

    /**
     * Set the easing function on every command in the set.
     *
     * @param options Set the easing function on every command in the set.
     *
     * @return The command list with the easing updated
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> setEasing(CommandSetEasingOptions options) throws ApiException {
        return new CommandAPI(configuration()).setEasing(new CommandSetEasingRequest()
            .commands(options.commands)
            .easing(options.easing)).getValue();
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param commands The input commands.
     * @param delta The shift delta.
     *
     * @return The commands with start and end times shifted
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> shiftCommands(List<StoryboardCommand> commands, Double delta) throws ApiException {
        return shiftCommands(CommandShiftCommandsOptions.builder().commands(commands).delta(delta).build());
    }

    /**
     * Shift every command's start and end time by a delta in milliseconds.
     *
     * @param options Shift every command's start and end time by a delta in milliseconds.
     *
     * @return The commands with start and end times shifted
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> shiftCommands(CommandShiftCommandsOptions options) throws ApiException {
        return new CommandAPI(configuration()).shiftCommands(new CommandShiftCommandsRequest()
            .commands(options.commands)
            .delta(options.delta)).getValue();
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param at The split time.
     * @param commands The input commands.
     *
     * @return The command list split at the requested time
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> splitCommands(Double at, List<StoryboardCommand> commands) throws ApiException {
        return splitCommands(CommandSplitCommandsOptions.builder().at(at).commands(commands).build());
    }

    /**
     * Split commands spanning a time into two linear pieces.
     *
     * @param options Split commands spanning a time into two linear pieces.
     *
     * @return The command list split at the requested time
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> splitCommands(CommandSplitCommandsOptions options) throws ApiException {
        return new CommandAPI(configuration()).splitCommands(new CommandSplitCommandsRequest()
            .at(options.at)
            .commands(options.commands)).getValue();
    }
}
