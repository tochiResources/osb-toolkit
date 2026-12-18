package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.CommandAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.CommandAlignCommandsRequest;
import moe.tochi.osbtk.model.CommandApplyBezierRequest;
import moe.tochi.osbtk.model.CommandApplyEasingRequest;
import moe.tochi.osbtk.model.CommandColorCreateRequest;
import moe.tochi.osbtk.model.CommandCreateRequest;
import moe.tochi.osbtk.model.CommandDuplicateCommandsRequest;
import moe.tochi.osbtk.model.CommandFilterCommandsRequest;
import moe.tochi.osbtk.model.CommandFlattenCommandsRequest;
import moe.tochi.osbtk.model.CommandMapCommandsRequest;
import moe.tochi.osbtk.model.CommandMergeCommandsRequest;
import moe.tochi.osbtk.model.CommandParameterCreateRequest;
import moe.tochi.osbtk.model.CommandQuantizeCommandsRequest;
import moe.tochi.osbtk.model.CommandRandomizeCommandsRequest;
import moe.tochi.osbtk.model.CommandRemoveCommandsRequest;
import moe.tochi.osbtk.model.CommandReverseCommandsRequest;
import moe.tochi.osbtk.model.CommandScalarCreateRequest;
import moe.tochi.osbtk.model.CommandScaleCommandsRequest;
import moe.tochi.osbtk.model.CommandSelectCommandsRequest;
import moe.tochi.osbtk.model.CommandSetEasingRequest;
import moe.tochi.osbtk.model.CommandShiftCommandsRequest;
import moe.tochi.osbtk.model.CommandSplitCommandsRequest;
import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.CommandVectorCreateRequest;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.FlattenMode;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.model.ParameterType;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.CommandAlignCommandsOptions;
import moe.tochi.osbtk.client.CommandApplyBezierOptions;
import moe.tochi.osbtk.client.CommandApplyEasingOptions;
import moe.tochi.osbtk.client.CommandColorCreateOptions;
import moe.tochi.osbtk.client.CommandCreateOptions;
import moe.tochi.osbtk.client.CommandDuplicateCommandsOptions;
import moe.tochi.osbtk.client.CommandFilterCommandsOptions;
import moe.tochi.osbtk.client.CommandFlattenCommandsOptions;
import moe.tochi.osbtk.client.CommandMapCommandsOptions;
import moe.tochi.osbtk.client.CommandMergeCommandsOptions;
import moe.tochi.osbtk.client.CommandParameterCreateOptions;
import moe.tochi.osbtk.client.CommandQuantizeCommandsOptions;
import moe.tochi.osbtk.client.CommandRandomizeCommandsOptions;
import moe.tochi.osbtk.client.CommandRemoveCommandsOptions;
import moe.tochi.osbtk.client.CommandReverseCommandsOptions;
import moe.tochi.osbtk.client.CommandScalarCreateOptions;
import moe.tochi.osbtk.client.CommandScaleCommandsOptions;
import moe.tochi.osbtk.client.CommandSelectCommandsOptions;
import moe.tochi.osbtk.client.CommandSetEasingOptions;
import moe.tochi.osbtk.client.CommandShiftCommandsOptions;
import moe.tochi.osbtk.client.CommandSplitCommandsOptions;
import moe.tochi.osbtk.client.CommandVectorCreateOptions;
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The command list aligned to the beat grid and value step
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> alignCommands(List<StoryboardCommand> commands, CommandAlignCommandsOptions.Builder options) throws ApiException {
        return alignCommands(options.commands(commands).build());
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
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     *
     * @return The command list re-eased with the cubic-bezier curve
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyBezier(List<StoryboardCommand> commands, StoryboardCommandKind kind, Double x1, Double y1, Double x2, Double y2) throws ApiException {
        return applyBezier(CommandApplyBezierOptions.builder().commands(commands).kind(kind).x1(x1).y1(y1).x2(x2).y2(y2).build());
    }

    /**
     * Re-ease command spans using a cubic-bezier control curve.
     *
     * @param commands The input commands.
     * @param kind The command kind.
     * @param x1 The cubic-bezier x1 control point.
     * @param y1 The cubic-bezier y1 control point.
     * @param x2 The cubic-bezier x2 control point.
     * @param y2 The cubic-bezier y2 control point.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The command list re-eased with the cubic-bezier curve
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyBezier(List<StoryboardCommand> commands, StoryboardCommandKind kind, Double x1, Double y1, Double x2, Double y2, CommandApplyBezierOptions.Builder options) throws ApiException {
        return applyBezier(options.commands(commands).kind(kind).x1(x1).y1(y1).x2(x2).y2(y2).build());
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
     * @param kind The command kind.
     * @param easing The easing function.
     *
     * @return The command list re-eased across the requested spans
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyEasing(List<StoryboardCommand> commands, StoryboardCommandKind kind, moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        return applyEasing(CommandApplyEasingOptions.builder().commands(commands).kind(kind).easing(easing).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param kind The command kind.
     * @param easing The easing function.
     *
     * @return The command list re-eased across the requested spans
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyEasing(List<StoryboardCommand> commands, StoryboardCommandKind kind, moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        return applyEasing(CommandApplyEasingOptions.builder().commands(commands).kind(kind).easing(easing).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param kind The command kind.
     * @param easing The easing function.
     *
     * @return The command list re-eased across the requested spans
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyEasing(List<StoryboardCommand> commands, StoryboardCommandKind kind, moe.tochi.osbtk.model.Easing easing) throws ApiException {
        return applyEasing(CommandApplyEasingOptions.builder().commands(commands).kind(kind).easing(easing).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param kind The command kind.
     * @param easing The easing function.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The command list re-eased across the requested spans
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyEasing(List<StoryboardCommand> commands, StoryboardCommandKind kind, moe.tochi.osbtk.model.OsbEasing easing, CommandApplyEasingOptions.Builder options) throws ApiException {
        return applyEasing(options.commands(commands).kind(kind).easing(easing).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param kind The command kind.
     * @param easing The easing function.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The command list re-eased across the requested spans
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyEasing(List<StoryboardCommand> commands, StoryboardCommandKind kind, moe.tochi.osbtk.model.CubicBezierEasing easing, CommandApplyEasingOptions.Builder options) throws ApiException {
        return applyEasing(options.commands(commands).kind(kind).easing(easing).build());
    }

    /**
     * Re-ease command spans using the requested easing function.
     *
     * @param commands The input commands.
     * @param kind The command kind.
     * @param easing The easing function.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The command list re-eased across the requested spans
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> applyEasing(List<StoryboardCommand> commands, StoryboardCommandKind kind, moe.tochi.osbtk.model.Easing easing, CommandApplyEasingOptions.Builder options) throws ApiException {
        return applyEasing(options.commands(commands).kind(kind).easing(easing).build());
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
     * Build an `anchor` command from start and end anchor offsets.
     *
     * @param time The command start time in milliseconds.
     * @param anchor The start field of CommandVectorCreateRequest.
     *
     * @return The new `anchor` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createAnchor(Double time, Vector2 anchor) throws ApiException {
        return createAnchor(CommandVectorCreateOptions.builder().startTime(time).endTime(time).start(anchor).end(anchor).build());
    }

    /**
     * Build an `anchor` command from start and end anchor offsets.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startAnchor The start field of CommandVectorCreateRequest.
     * @param endAnchor The end field of CommandVectorCreateRequest.
     *
     * @return The new `anchor` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createAnchor(Double startTime, Double endTime, Vector2 startAnchor, Vector2 endAnchor) throws ApiException {
        return createAnchor(CommandVectorCreateOptions.builder().startTime(startTime).endTime(endTime).start(startAnchor).end(endAnchor).build());
    }

    /**
     * Build an `anchor` command from start and end anchor offsets.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startAnchor The start field of CommandVectorCreateRequest.
     * @param endAnchor The end field of CommandVectorCreateRequest.
     *
     * @return The new `anchor` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createAnchor(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector2 startAnchor, Vector2 endAnchor) throws ApiException {
        return createAnchor(CommandVectorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchor).end(endAnchor).build());
    }

    /**
     * Build an `anchor` command from start and end anchor offsets.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startAnchor The start field of CommandVectorCreateRequest.
     * @param endAnchor The end field of CommandVectorCreateRequest.
     *
     * @return The new `anchor` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createAnchor(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector2 startAnchor, Vector2 endAnchor) throws ApiException {
        return createAnchor(CommandVectorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchor).end(endAnchor).build());
    }

    /**
     * Build an `anchor` command from start and end anchor offsets.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startAnchor The start field of CommandVectorCreateRequest.
     * @param endAnchor The end field of CommandVectorCreateRequest.
     *
     * @return The new `anchor` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createAnchor(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector2 startAnchor, Vector2 endAnchor) throws ApiException {
        return createAnchor(CommandVectorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startAnchor).end(endAnchor).build());
    }

    /**
     * Build an `anchor` command from start and end anchor offsets.
     *
     * @param options A request to build a vector command (move, scaleVec, anchor).
     *
     * @return The new `anchor` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createAnchor(CommandVectorCreateOptions options) throws ApiException {
        return new CommandAPI(configuration()).createAnchor(new CommandVectorCreateRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Build a `color` command from start and end RGB colors.
     *
     * @param time The command start time in milliseconds.
     * @param color The start field of CommandColorCreateRequest.
     *
     * @return The new `color` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createColor(Double time, Color4 color) throws ApiException {
        return createColor(CommandColorCreateOptions.builder().startTime(time).endTime(time).start(color).end(color).build());
    }

    /**
     * Build a `color` command from start and end RGB colors.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startColor The start field of CommandColorCreateRequest.
     * @param endColor The end field of CommandColorCreateRequest.
     *
     * @return The new `color` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createColor(Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        return createColor(CommandColorCreateOptions.builder().startTime(startTime).endTime(endTime).start(startColor).end(endColor).build());
    }

    /**
     * Build a `color` command from start and end RGB colors.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startColor The start field of CommandColorCreateRequest.
     * @param endColor The end field of CommandColorCreateRequest.
     *
     * @return The new `color` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createColor(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        return createColor(CommandColorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startColor).end(endColor).build());
    }

    /**
     * Build a `color` command from start and end RGB colors.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startColor The start field of CommandColorCreateRequest.
     * @param endColor The end field of CommandColorCreateRequest.
     *
     * @return The new `color` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createColor(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        return createColor(CommandColorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startColor).end(endColor).build());
    }

    /**
     * Build a `color` command from start and end RGB colors.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startColor The start field of CommandColorCreateRequest.
     * @param endColor The end field of CommandColorCreateRequest.
     *
     * @return The new `color` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createColor(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        return createColor(CommandColorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startColor).end(endColor).build());
    }

    /**
     * Build a `color` command from start and end RGB colors.
     *
     * @param options A request to build a color command (color, colorHsb).
     *
     * @return The new `color` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createColor(CommandColorCreateOptions options) throws ApiException {
        return new CommandAPI(configuration()).createColor(new CommandColorCreateRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Build a `colorHsb` command from start and end HSB colors.
     *
     * @param time The command start time in milliseconds.
     * @param color The start field of CommandColorCreateRequest.
     *
     * @return The new `colorHsb` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createColorHsb(Double time, Color4 color) throws ApiException {
        return createColorHsb(CommandColorCreateOptions.builder().startTime(time).endTime(time).start(color).end(color).build());
    }

    /**
     * Build a `colorHsb` command from start and end HSB colors.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startColor The start field of CommandColorCreateRequest.
     * @param endColor The end field of CommandColorCreateRequest.
     *
     * @return The new `colorHsb` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createColorHsb(Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        return createColorHsb(CommandColorCreateOptions.builder().startTime(startTime).endTime(endTime).start(startColor).end(endColor).build());
    }

    /**
     * Build a `colorHsb` command from start and end HSB colors.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startColor The start field of CommandColorCreateRequest.
     * @param endColor The end field of CommandColorCreateRequest.
     *
     * @return The new `colorHsb` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createColorHsb(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        return createColorHsb(CommandColorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startColor).end(endColor).build());
    }

    /**
     * Build a `colorHsb` command from start and end HSB colors.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startColor The start field of CommandColorCreateRequest.
     * @param endColor The end field of CommandColorCreateRequest.
     *
     * @return The new `colorHsb` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createColorHsb(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        return createColorHsb(CommandColorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startColor).end(endColor).build());
    }

    /**
     * Build a `colorHsb` command from start and end HSB colors.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startColor The start field of CommandColorCreateRequest.
     * @param endColor The end field of CommandColorCreateRequest.
     *
     * @return The new `colorHsb` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createColorHsb(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Color4 startColor, Color4 endColor) throws ApiException {
        return createColorHsb(CommandColorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startColor).end(endColor).build());
    }

    /**
     * Build a `colorHsb` command from start and end HSB colors.
     *
     * @param options A request to build a color command (color, colorHsb).
     *
     * @return The new `colorHsb` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createColorHsb(CommandColorCreateOptions options) throws ApiException {
        return new CommandAPI(configuration()).createColorHsb(new CommandColorCreateRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Build a storyboard command of any kind from typed start and end values.
     *
     * @param kind The command kind.
     * @param time The command start time in milliseconds.
     * @param value The value at the start time.
     *
     * @return The new command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createCommand(StoryboardCommandKind kind, Double time, CommandValue value) throws ApiException {
        return createCommand(CommandCreateOptions.builder().kind(kind).startTime(time).endTime(time).start(value).end(value).build());
    }

    /**
     * Build a storyboard command of any kind from typed start and end values.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startValue The value at the start time.
     * @param endValue The value at the end time; defaults to `start`.
     *
     * @return The new command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createCommand(StoryboardCommandKind kind, Double startTime, Double endTime, CommandValue startValue, CommandValue endValue) throws ApiException {
        return createCommand(CommandCreateOptions.builder().kind(kind).startTime(startTime).endTime(endTime).start(startValue).end(endValue).build());
    }

    /**
     * Build a storyboard command of any kind from typed start and end values.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startValue The value at the start time.
     * @param endValue The value at the end time; defaults to `start`.
     *
     * @return The new command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createCommand(StoryboardCommandKind kind, moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, CommandValue startValue, CommandValue endValue) throws ApiException {
        return createCommand(CommandCreateOptions.builder().kind(kind).easing(easing).startTime(startTime).endTime(endTime).start(startValue).end(endValue).build());
    }

    /**
     * Build a storyboard command of any kind from typed start and end values.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startValue The value at the start time.
     * @param endValue The value at the end time; defaults to `start`.
     *
     * @return The new command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createCommand(StoryboardCommandKind kind, moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, CommandValue startValue, CommandValue endValue) throws ApiException {
        return createCommand(CommandCreateOptions.builder().kind(kind).easing(easing).startTime(startTime).endTime(endTime).start(startValue).end(endValue).build());
    }

    /**
     * Build a storyboard command of any kind from typed start and end values.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startValue The value at the start time.
     * @param endValue The value at the end time; defaults to `start`.
     *
     * @return The new command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createCommand(StoryboardCommandKind kind, moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, CommandValue startValue, CommandValue endValue) throws ApiException {
        return createCommand(CommandCreateOptions.builder().kind(kind).easing(easing).startTime(startTime).endTime(endTime).start(startValue).end(endValue).build());
    }

    /**
     * Build a storyboard command of any kind from typed start and end values.
     *
     * @param options A request to build a command of any kind from typed endpoint values.
     *
     * @return The new command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createCommand(CommandCreateOptions options) throws ApiException {
        return new CommandAPI(configuration()).createCommand(new CommandCreateRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .kind(options.kind)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Build a `fade` command from start and end opacities.
     *
     * @param time The command start time in milliseconds.
     * @param fade The start field of CommandScalarCreateRequest.
     *
     * @return The new `fade` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createFade(Double time, Double fade) throws ApiException {
        return createFade(CommandScalarCreateOptions.builder().startTime(time).endTime(time).start(fade).end(fade).build());
    }

    /**
     * Build a `fade` command from start and end opacities.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startFade The start field of CommandScalarCreateRequest.
     * @param endFade The end field of CommandScalarCreateRequest.
     *
     * @return The new `fade` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createFade(Double startTime, Double endTime, Double startFade, Double endFade) throws ApiException {
        return createFade(CommandScalarCreateOptions.builder().startTime(startTime).endTime(endTime).start(startFade).end(endFade).build());
    }

    /**
     * Build a `fade` command from start and end opacities.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startFade The start field of CommandScalarCreateRequest.
     * @param endFade The end field of CommandScalarCreateRequest.
     *
     * @return The new `fade` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createFade(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startFade, Double endFade) throws ApiException {
        return createFade(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startFade).end(endFade).build());
    }

    /**
     * Build a `fade` command from start and end opacities.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startFade The start field of CommandScalarCreateRequest.
     * @param endFade The end field of CommandScalarCreateRequest.
     *
     * @return The new `fade` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createFade(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startFade, Double endFade) throws ApiException {
        return createFade(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startFade).end(endFade).build());
    }

    /**
     * Build a `fade` command from start and end opacities.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startFade The start field of CommandScalarCreateRequest.
     * @param endFade The end field of CommandScalarCreateRequest.
     *
     * @return The new `fade` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createFade(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startFade, Double endFade) throws ApiException {
        return createFade(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startFade).end(endFade).build());
    }

    /**
     * Build a `fade` command from start and end opacities.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @return The new `fade` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createFade(CommandScalarCreateOptions options) throws ApiException {
        return new CommandAPI(configuration()).createFade(new CommandScalarCreateRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Build a `move` command from start and end positions.
     *
     * @param time The command start time in milliseconds.
     * @param position The start field of CommandVectorCreateRequest.
     *
     * @return The new `move` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMove(Double time, Vector2 position) throws ApiException {
        return createMove(CommandVectorCreateOptions.builder().startTime(time).endTime(time).start(position).end(position).build());
    }

    /**
     * Build a `move` command from start and end positions.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startPosition The start field of CommandVectorCreateRequest.
     * @param endPosition The end field of CommandVectorCreateRequest.
     *
     * @return The new `move` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMove(Double startTime, Double endTime, Vector2 startPosition, Vector2 endPosition) throws ApiException {
        return createMove(CommandVectorCreateOptions.builder().startTime(startTime).endTime(endTime).start(startPosition).end(endPosition).build());
    }

    /**
     * Build a `move` command from start and end positions.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startPosition The start field of CommandVectorCreateRequest.
     * @param endPosition The end field of CommandVectorCreateRequest.
     *
     * @return The new `move` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMove(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector2 startPosition, Vector2 endPosition) throws ApiException {
        return createMove(CommandVectorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startPosition).end(endPosition).build());
    }

    /**
     * Build a `move` command from start and end positions.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startPosition The start field of CommandVectorCreateRequest.
     * @param endPosition The end field of CommandVectorCreateRequest.
     *
     * @return The new `move` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMove(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector2 startPosition, Vector2 endPosition) throws ApiException {
        return createMove(CommandVectorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startPosition).end(endPosition).build());
    }

    /**
     * Build a `move` command from start and end positions.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startPosition The start field of CommandVectorCreateRequest.
     * @param endPosition The end field of CommandVectorCreateRequest.
     *
     * @return The new `move` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMove(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector2 startPosition, Vector2 endPosition) throws ApiException {
        return createMove(CommandVectorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startPosition).end(endPosition).build());
    }

    /**
     * Build a `move` command from start and end positions.
     *
     * @param options A request to build a vector command (move, scaleVec, anchor).
     *
     * @return The new `move` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMove(CommandVectorCreateOptions options) throws ApiException {
        return new CommandAPI(configuration()).createMove(new CommandVectorCreateRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Build a `moveX` command from start and end X positions.
     *
     * @param time The command start time in milliseconds.
     * @param x The start field of CommandScalarCreateRequest.
     *
     * @return The new `moveX` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMoveX(Double time, Double x) throws ApiException {
        return createMoveX(CommandScalarCreateOptions.builder().startTime(time).endTime(time).start(x).end(x).build());
    }

    /**
     * Build a `moveX` command from start and end X positions.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startX The start field of CommandScalarCreateRequest.
     * @param endX The end field of CommandScalarCreateRequest.
     *
     * @return The new `moveX` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMoveX(Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        return createMoveX(CommandScalarCreateOptions.builder().startTime(startTime).endTime(endTime).start(startX).end(endX).build());
    }

    /**
     * Build a `moveX` command from start and end X positions.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startX The start field of CommandScalarCreateRequest.
     * @param endX The end field of CommandScalarCreateRequest.
     *
     * @return The new `moveX` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMoveX(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        return createMoveX(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startX).end(endX).build());
    }

    /**
     * Build a `moveX` command from start and end X positions.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startX The start field of CommandScalarCreateRequest.
     * @param endX The end field of CommandScalarCreateRequest.
     *
     * @return The new `moveX` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMoveX(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        return createMoveX(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startX).end(endX).build());
    }

    /**
     * Build a `moveX` command from start and end X positions.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startX The start field of CommandScalarCreateRequest.
     * @param endX The end field of CommandScalarCreateRequest.
     *
     * @return The new `moveX` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMoveX(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startX, Double endX) throws ApiException {
        return createMoveX(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startX).end(endX).build());
    }

    /**
     * Build a `moveX` command from start and end X positions.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @return The new `moveX` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMoveX(CommandScalarCreateOptions options) throws ApiException {
        return new CommandAPI(configuration()).createMoveX(new CommandScalarCreateRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Build a `moveY` command from start and end Y positions.
     *
     * @param time The command start time in milliseconds.
     * @param y The start field of CommandScalarCreateRequest.
     *
     * @return The new `moveY` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMoveY(Double time, Double y) throws ApiException {
        return createMoveY(CommandScalarCreateOptions.builder().startTime(time).endTime(time).start(y).end(y).build());
    }

    /**
     * Build a `moveY` command from start and end Y positions.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startY The start field of CommandScalarCreateRequest.
     * @param endY The end field of CommandScalarCreateRequest.
     *
     * @return The new `moveY` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMoveY(Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        return createMoveY(CommandScalarCreateOptions.builder().startTime(startTime).endTime(endTime).start(startY).end(endY).build());
    }

    /**
     * Build a `moveY` command from start and end Y positions.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startY The start field of CommandScalarCreateRequest.
     * @param endY The end field of CommandScalarCreateRequest.
     *
     * @return The new `moveY` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMoveY(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        return createMoveY(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startY).end(endY).build());
    }

    /**
     * Build a `moveY` command from start and end Y positions.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startY The start field of CommandScalarCreateRequest.
     * @param endY The end field of CommandScalarCreateRequest.
     *
     * @return The new `moveY` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMoveY(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        return createMoveY(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startY).end(endY).build());
    }

    /**
     * Build a `moveY` command from start and end Y positions.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startY The start field of CommandScalarCreateRequest.
     * @param endY The end field of CommandScalarCreateRequest.
     *
     * @return The new `moveY` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMoveY(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startY, Double endY) throws ApiException {
        return createMoveY(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startY).end(endY).build());
    }

    /**
     * Build a `moveY` command from start and end Y positions.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @return The new `moveY` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createMoveY(CommandScalarCreateOptions options) throws ApiException {
        return new CommandAPI(configuration()).createMoveY(new CommandScalarCreateRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Build a `parameter` command (additive, flipH or flipV) over a time range.
     *
     * @param time The command start time in milliseconds.
     * @param parameter The parameter to apply.
     *
     * @return The new parameter command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createParameter(Double time, ParameterType parameter) throws ApiException {
        return createParameter(CommandParameterCreateOptions.builder().startTime(time).endTime(time).parameter(parameter).build());
    }

    /**
     * Build a `parameter` command (additive, flipH or flipV) over a time range.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param parameter The parameter to apply.
     *
     * @return The new parameter command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createParameter(Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        return createParameter(CommandParameterCreateOptions.builder().startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Build a `parameter` command (additive, flipH or flipV) over a time range.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param parameter The parameter to apply.
     *
     * @return The new parameter command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createParameter(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        return createParameter(CommandParameterCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Build a `parameter` command (additive, flipH or flipV) over a time range.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param parameter The parameter to apply.
     *
     * @return The new parameter command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createParameter(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        return createParameter(CommandParameterCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Build a `parameter` command (additive, flipH or flipV) over a time range.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param parameter The parameter to apply.
     *
     * @return The new parameter command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createParameter(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, ParameterType parameter) throws ApiException {
        return createParameter(CommandParameterCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).parameter(parameter).build());
    }

    /**
     * Build a `parameter` command (additive, flipH or flipV) over a time range.
     *
     * @param options A request to build a parameter command (additive, flipH, flipV).
     *
     * @return The new parameter command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createParameter(CommandParameterCreateOptions options) throws ApiException {
        return new CommandAPI(configuration()).createParameter(new CommandParameterCreateRequest()
            .easing(options.easing)
            .endTime(options.endTime)
            .parameter(options.parameter)
            .startTime(options.startTime));
    }

    /**
     * Build a `rotate` command from start and end rotations in radians.
     *
     * @param time The command start time in milliseconds.
     * @param rotation The start field of CommandScalarCreateRequest.
     *
     * @return The new `rotate` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createRotate(Double time, Double rotation) throws ApiException {
        return createRotate(CommandScalarCreateOptions.builder().startTime(time).endTime(time).start(rotation).end(rotation).build());
    }

    /**
     * Build a `rotate` command from start and end rotations in radians.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startRotation The start field of CommandScalarCreateRequest.
     * @param endRotation The end field of CommandScalarCreateRequest.
     *
     * @return The new `rotate` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createRotate(Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        return createRotate(CommandScalarCreateOptions.builder().startTime(startTime).endTime(endTime).start(startRotation).end(endRotation).build());
    }

    /**
     * Build a `rotate` command from start and end rotations in radians.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startRotation The start field of CommandScalarCreateRequest.
     * @param endRotation The end field of CommandScalarCreateRequest.
     *
     * @return The new `rotate` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createRotate(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        return createRotate(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotation).end(endRotation).build());
    }

    /**
     * Build a `rotate` command from start and end rotations in radians.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startRotation The start field of CommandScalarCreateRequest.
     * @param endRotation The end field of CommandScalarCreateRequest.
     *
     * @return The new `rotate` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createRotate(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        return createRotate(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotation).end(endRotation).build());
    }

    /**
     * Build a `rotate` command from start and end rotations in radians.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startRotation The start field of CommandScalarCreateRequest.
     * @param endRotation The end field of CommandScalarCreateRequest.
     *
     * @return The new `rotate` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createRotate(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startRotation, Double endRotation) throws ApiException {
        return createRotate(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startRotation).end(endRotation).build());
    }

    /**
     * Build a `rotate` command from start and end rotations in radians.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @return The new `rotate` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createRotate(CommandScalarCreateOptions options) throws ApiException {
        return new CommandAPI(configuration()).createRotate(new CommandScalarCreateRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Build a uniform `scale` command from start and end scales.
     *
     * @param time The command start time in milliseconds.
     * @param scale The start field of CommandScalarCreateRequest.
     *
     * @return The new `scale` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createScale(Double time, Double scale) throws ApiException {
        return createScale(CommandScalarCreateOptions.builder().startTime(time).endTime(time).start(scale).end(scale).build());
    }

    /**
     * Build a uniform `scale` command from start and end scales.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startScale The start field of CommandScalarCreateRequest.
     * @param endScale The end field of CommandScalarCreateRequest.
     *
     * @return The new `scale` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createScale(Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        return createScale(CommandScalarCreateOptions.builder().startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Build a uniform `scale` command from start and end scales.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startScale The start field of CommandScalarCreateRequest.
     * @param endScale The end field of CommandScalarCreateRequest.
     *
     * @return The new `scale` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createScale(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        return createScale(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Build a uniform `scale` command from start and end scales.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startScale The start field of CommandScalarCreateRequest.
     * @param endScale The end field of CommandScalarCreateRequest.
     *
     * @return The new `scale` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createScale(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        return createScale(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Build a uniform `scale` command from start and end scales.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startScale The start field of CommandScalarCreateRequest.
     * @param endScale The end field of CommandScalarCreateRequest.
     *
     * @return The new `scale` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createScale(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Double startScale, Double endScale) throws ApiException {
        return createScale(CommandScalarCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Build a uniform `scale` command from start and end scales.
     *
     * @param options A request to build a scalar command (moveX, moveY, scale, rotate, fade).
     *
     * @return The new `scale` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createScale(CommandScalarCreateOptions options) throws ApiException {
        return new CommandAPI(configuration()).createScale(new CommandScalarCreateRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .start(options.start)
            .startTime(options.startTime));
    }

    /**
     * Build a `scaleVec` command from start and end per-axis scales.
     *
     * @param time The command start time in milliseconds.
     * @param scale The start field of CommandVectorCreateRequest.
     *
     * @return The new `scaleVec` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createScaleVec(Double time, Vector2 scale) throws ApiException {
        return createScaleVec(CommandVectorCreateOptions.builder().startTime(time).endTime(time).start(scale).end(scale).build());
    }

    /**
     * Build a `scaleVec` command from start and end per-axis scales.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startScale The start field of CommandVectorCreateRequest.
     * @param endScale The end field of CommandVectorCreateRequest.
     *
     * @return The new `scaleVec` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createScaleVec(Double startTime, Double endTime, Vector2 startScale, Vector2 endScale) throws ApiException {
        return createScaleVec(CommandVectorCreateOptions.builder().startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Build a `scaleVec` command from start and end per-axis scales.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startScale The start field of CommandVectorCreateRequest.
     * @param endScale The end field of CommandVectorCreateRequest.
     *
     * @return The new `scaleVec` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createScaleVec(moe.tochi.osbtk.model.OsbEasing easing, Double startTime, Double endTime, Vector2 startScale, Vector2 endScale) throws ApiException {
        return createScaleVec(CommandVectorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Build a `scaleVec` command from start and end per-axis scales.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startScale The start field of CommandVectorCreateRequest.
     * @param endScale The end field of CommandVectorCreateRequest.
     *
     * @return The new `scaleVec` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createScaleVec(moe.tochi.osbtk.model.CubicBezierEasing easing, Double startTime, Double endTime, Vector2 startScale, Vector2 endScale) throws ApiException {
        return createScaleVec(CommandVectorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Build a `scaleVec` command from start and end per-axis scales.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds; defaults to `startTime`.
     * @param startScale The start field of CommandVectorCreateRequest.
     * @param endScale The end field of CommandVectorCreateRequest.
     *
     * @return The new `scaleVec` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createScaleVec(moe.tochi.osbtk.model.Easing easing, Double startTime, Double endTime, Vector2 startScale, Vector2 endScale) throws ApiException {
        return createScaleVec(CommandVectorCreateOptions.builder().easing(easing).startTime(startTime).endTime(endTime).start(startScale).end(endScale).build());
    }

    /**
     * Build a `scaleVec` command from start and end per-axis scales.
     *
     * @param options A request to build a vector command (move, scaleVec, anchor).
     *
     * @return The new `scaleVec` command
     */
    public static moe.tochi.osbtk.model.StoryboardCommand createScaleVec(CommandVectorCreateOptions options) throws ApiException {
        return new CommandAPI(configuration()).createScaleVec(new CommandVectorCreateRequest()
            .easing(options.easing)
            .end(options.end)
            .endTime(options.endTime)
            .start(options.start)
            .startTime(options.startTime));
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The command list with duplicated copies appended
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> duplicateCommands(List<StoryboardCommand> commands, CommandDuplicateCommandsOptions.Builder options) throws ApiException {
        return duplicateCommands(options.commands(commands).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The command list after filtering matches
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> filterCommands(List<StoryboardCommand> commands, CommandFilterCommandsOptions.Builder options) throws ApiException {
        return filterCommands(options.commands(commands).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The commands flattened to a constant value or mode
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> flattenCommands(List<StoryboardCommand> commands, CommandFlattenCommandsOptions.Builder options) throws ApiException {
        return flattenCommands(options.commands(commands).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The command list with scalar values mapped
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> mapCommands(List<StoryboardCommand> commands, CommandMapCommandsOptions.Builder options) throws ApiException {
        return mapCommands(options.commands(commands).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The command list with adjacent compatible commands merged
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> mergeCommands(List<StoryboardCommand> commands, CommandMergeCommandsOptions.Builder options) throws ApiException {
        return mergeCommands(options.commands(commands).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The command list quantized in time and value
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> quantizeCommands(List<StoryboardCommand> commands, CommandQuantizeCommandsOptions.Builder options) throws ApiException {
        return quantizeCommands(options.commands(commands).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The command list with seeded value jitter applied
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> randomizeCommands(List<StoryboardCommand> commands, CommandRandomizeCommandsOptions.Builder options) throws ApiException {
        return randomizeCommands(options.commands(commands).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The command list with matching commands removed
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> removeCommands(List<StoryboardCommand> commands, CommandRemoveCommandsOptions.Builder options) throws ApiException {
        return removeCommands(options.commands(commands).build());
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
     * @param start The range start.
     * @param end The range end.
     *
     * @return The reversed command list
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> reverseCommands(List<StoryboardCommand> commands, Double start, Double end) throws ApiException {
        return reverseCommands(CommandReverseCommandsOptions.builder().commands(commands).start(start).end(end).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The commands with times scaled around the anchor
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> scaleCommands(List<StoryboardCommand> commands, Double factor, CommandScaleCommandsOptions.Builder options) throws ApiException {
        return scaleCommands(options.commands(commands).factor(factor).build());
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
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The commands matching the kind and time filter
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> selectCommands(List<StoryboardCommand> commands, CommandSelectCommandsOptions.Builder options) throws ApiException {
        return selectCommands(options.commands(commands).build());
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
     * @param commands The input commands.
     * @param at The split time.
     *
     * @return The command list split at the requested time
     */
    public static List<moe.tochi.osbtk.model.StoryboardCommand> splitCommands(List<StoryboardCommand> commands, Double at) throws ApiException {
        return splitCommands(CommandSplitCommandsOptions.builder().commands(commands).at(at).build());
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
